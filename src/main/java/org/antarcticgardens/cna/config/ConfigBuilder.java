package org.antarcticgardens.cna.config;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import org.antarcticgardens.cna.CreateNewAge;

/** A small JSON stand-in for NeoForge's config spec: the same calls, one file per config class. */
public class ConfigBuilder {
    public static class Value<T> {
        private final String key;
        private final T fallback;
        private final Function<Number, T> convert;
        private T value;

        private Value(String key, T fallback, Function<Number, T> convert) {
            this.key = key;
            this.fallback = fallback;
            this.convert = convert;
            this.value = fallback;
        }

        public T get() {
            return value;
        }
    }

    private final List<Value<?>> values = new ArrayList<>();
    private String section = "";

    public ConfigBuilder comment(String... lines) {
        return this;
    }

    public ConfigBuilder push(String name) {
        section = name + ".";
        return this;
    }

    public ConfigBuilder pop() {
        section = "";
        return this;
    }

    public Value<Integer> defineInRange(String name, int fallback, int min, int max) {
        return add(new Value<>(section + name, fallback, n -> Math.clamp(n.intValue(), min, max)));
    }

    public Value<Double> defineInRange(String name, double fallback, double min, double max) {
        return add(new Value<>(section + name, fallback, n -> Math.clamp(n.doubleValue(), min, max)));
    }

    public Value<Boolean> define(String name, boolean fallback) {
        return add(new Value<>(section + name, fallback, null));
    }

    private <T> Value<T> add(Value<T> value) {
        values.add(value);
        return value;
    }

    /** Reads the file, keeping defaults for anything missing, then writes it back complete. */
    public void load(Path file) {
        JsonObject json = new JsonObject();
        try {
            if (Files.exists(file)) {
                json = JsonParser.parseString(Files.readString(file)).getAsJsonObject();
            }
            for (Value<?> value : values) {
                read(value, json);
            }
            Files.createDirectories(file.getParent());
            Files.writeString(file, new GsonBuilder().setPrettyPrinting().create().toJson(json));
        } catch (IOException | RuntimeException e) {
            CreateNewAge.LOGGER.error("Could not load config {}", file, e);
        }
    }

    @SuppressWarnings("unchecked")
    private <T> void read(Value<T> value, JsonObject json) {
        if (json.has(value.key)) {
            value.value = value.convert == null
                    ? (T) (Boolean) json.get(value.key).getAsBoolean()
                    : value.convert.apply(json.get(value.key).getAsNumber());
        } else if (value.fallback instanceof Boolean flag) {
            json.addProperty(value.key, flag);
        } else {
            json.addProperty(value.key, (Number) value.fallback);
        }
    }
}
