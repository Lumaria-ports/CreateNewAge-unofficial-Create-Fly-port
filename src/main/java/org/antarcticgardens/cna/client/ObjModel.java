package org.antarcticgardens.cna.client;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.mojang.blaze3d.platform.Transparency;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.fabric.api.client.model.loading.v1.UnbakedModelDeserializer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.builders.UVPair;
import net.minecraft.client.renderer.block.dispatch.ModelState;
import net.minecraft.client.resources.model.ModelBaker;
import net.minecraft.client.resources.model.ModelDebugName;
import net.minecraft.client.resources.model.UnbakedModel;
import net.minecraft.client.resources.model.cuboid.CuboidModel;
import net.minecraft.client.resources.model.cuboid.ItemTransforms;
import net.minecraft.client.resources.model.geometry.BakedQuad;
import net.minecraft.client.resources.model.geometry.QuadCollection;
import net.minecraft.client.resources.model.geometry.UnbakedGeometry;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.client.resources.model.sprite.TextureSlots;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import org.antarcticgardens.cna.registry.CNARegistry;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector3fc;

/**
 * A minimal Wavefront OBJ block model (quads only, one texture slot "0", V axis flipped), for the
 * one mesh NeoForge's loader used to read. Used through {@code "fabric:type": "create_new_age:obj"}.
 */
final class ObjModel {
    private record Vertex(Vector3fc position, float u, float v) {
    }

    static void register() {
        UnbakedModelDeserializer.register(CNARegistry.id("obj"), ObjModel::read);
    }

    private static UnbakedModel read(JsonObject json, JsonDeserializationContext context) {
        JsonObject plain = json.deepCopy();
        plain.remove("fabric:type");
        plain.remove("model");
        CuboidModel base = context.deserialize(plain, CuboidModel.class);
        List<Vertex[]> faces = load(Identifier.parse(json.get("model").getAsString()));
        UnbakedGeometry geometry = (textures, baker, state, name) -> bake(faces, textures, baker, state, name);
        return new UnbakedModel() {
            @Override
            public Boolean ambientOcclusion() {
                return base.ambientOcclusion();
            }

            @Override
            public GuiLight guiLight() {
                return base.guiLight();
            }

            @Override
            public ItemTransforms transforms() {
                return base.transforms();
            }

            @Override
            public TextureSlots.Data textureSlots() {
                return base.textureSlots();
            }

            @Override
            public UnbakedGeometry geometry() {
                return geometry;
            }

            @Override
            public Identifier parent() {
                return base.parent();
            }
        };
    }

    private static List<Vertex[]> load(Identifier file) {
        List<Vector3f> positions = new ArrayList<>();
        List<float[]> uvs = new ArrayList<>();
        List<Vertex[]> faces = new ArrayList<>();
        try (BufferedReader reader = Minecraft.getInstance().getResourceManager().getResourceOrThrow(file).openAsReader()) {
            for (String line = reader.readLine(); line != null; line = reader.readLine()) {
                String[] parts = line.trim().split("\\s+");
                switch (parts[0]) {
                    case "v" -> positions.add(new Vector3f(
                            Float.parseFloat(parts[1]), Float.parseFloat(parts[2]), Float.parseFloat(parts[3])));
                    case "vt" -> uvs.add(new float[]{Float.parseFloat(parts[1]), 1 - Float.parseFloat(parts[2])});
                    case "f" -> {
                        Vertex[] face = new Vertex[4];
                        for (int i = 0; i < 4; i++) {
                            // triangles repeat their last corner
                            String[] index = parts[Math.min(i + 1, parts.length - 1)].split("/");
                            float[] uv = uvs.get(Integer.parseInt(index[1]) - 1);
                            face[i] = new Vertex(positions.get(Integer.parseInt(index[0]) - 1), uv[0], uv[1]);
                        }
                        faces.add(face);
                    }
                    default -> {
                    }
                }
            }
        } catch (IOException e) {
            throw new UncheckedIOException("Could not read " + file, e);
        }
        return faces;
    }

    private static QuadCollection bake(List<Vertex[]> faces, TextureSlots textures, ModelBaker baker,
                                       ModelState state, ModelDebugName name) {
        Material.Baked material = baker.materials().resolveSlot(textures, "0", name);
        Matrix4fc rotation = state.transformation().getMatrix();
        QuadCollection.Builder quads = new QuadCollection.Builder();
        for (Vertex[] face : faces) {
            Vector3f[] corners = new Vector3f[4];
            long[] uv = new long[4];
            for (int i = 0; i < 4; i++) {
                corners[i] = rotation.transformPosition(new Vector3f(face[i].position).sub(0.5f, 0.5f, 0.5f))
                        .add(0.5f, 0.5f, 0.5f);
                uv[i] = UVPair.pack(material.sprite().getU(face[i].u), material.sprite().getV(face[i].v));
            }
            Vector3f normal = new Vector3f(corners[2]).sub(corners[0])
                    .cross(new Vector3f(corners[3]).sub(corners[1]));
            Direction direction = Direction.getApproximateNearest(normal.x, normal.y, normal.z);
            quads.addUnculledFace(new BakedQuad(corners[0], corners[1], corners[2], corners[3],
                    uv[0], uv[1], uv[2], uv[3], direction,
                    BakedQuad.MaterialInfo.of(material, Transparency.NONE, -1, direction, 0)));
        }
        return quads.build();
    }
}
