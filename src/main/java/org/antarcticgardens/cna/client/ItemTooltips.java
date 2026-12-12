package org.antarcticgardens.cna.client;

import com.zurrtum.create.client.foundation.utility.CreateLang;
import java.util.List;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import org.antarcticgardens.cna.CreateNewAge;
import org.antarcticgardens.cna.config.CNAConfig;
import org.antarcticgardens.cna.content.electricity.generation.magnet.ImplementedMagnetBlock;
import org.antarcticgardens.cna.content.electricity.light.StreetLightBlock;
import org.antarcticgardens.cna.content.electricity.wire.ElectricWireItem;
import org.antarcticgardens.cna.content.energising.EnergiserBlock;
import org.antarcticgardens.cna.content.heat.plate.SolarHeatingPlateBlock;
import org.antarcticgardens.cna.content.motor.MotorBlock;
import org.antarcticgardens.cna.content.motor.extension.MotorExtensionBlock;
import org.antarcticgardens.cna.util.StringFormatUtil;

/** The stat lines under this mod's items. */
final class ItemTooltips {
    static void register() {
        ItemTooltipCallback.EVENT.register((stack, context, type, lines) -> {
            if (BuiltInRegistries.ITEM.getKey(stack.getItem()).getNamespace().equals(CreateNewAge.MOD_ID)) {
                add(stack, lines);
            }
        });
    }

    private static void heading(List<Component> lines, String key) {
        lines.add(CreateLang.translate("tooltip.create_new_age." + key).style(ChatFormatting.GRAY).component());
    }

    private static void value(List<Component> lines, String key, Object... args) {
        lines.add(CreateLang.text(" ").translate("tooltip.create_new_age." + key, args)
                .style(ChatFormatting.AQUA).component());
    }

    private static void add(ItemStack stack, List<Component> lines) {
        if (stack.getItem() instanceof ElectricWireItem wire) {
            heading(lines, "transfers");
            value(lines, "energy_per_tick", String.format("%,d", wire.getWireType().getConductivity()));
            return;
        }
        if (!(stack.getItem() instanceof BlockItem item)) {
            return;
        }
        Block block = item.getBlock();
        if (block instanceof ImplementedMagnetBlock magnet) {
            heading(lines, "magnetic_force");
            lines.add(CreateLang.text(" " + (int) magnet.getStrength()).style(ChatFormatting.AQUA).component());
        } else if (block instanceof StreetLightBlock) {
            heading(lines, "speed");
            lines.add(CreateLang.text(" ")
                    .translate("tooltip.create_new_age.energy_per_tick",
                            StringFormatUtil.formatLong(CNAConfig.getServer().streetLightLevelExtraction.get()))
                    .style(ChatFormatting.AQUA)
                    .add(CreateLang.text(" ").translate("tooltip.create_new_age.per_light_level")
                            .style(ChatFormatting.GRAY))
                    .component());
            heading(lines, "stores");
            value(lines, "energy", StringFormatUtil.formatLong(CNAConfig.getServer().streetLightCapacity.get()));
        } else if (block instanceof EnergiserBlock energiser) {
            heading(lines, "speed");
            lines.add(CreateLang.text(" ")
                    .translate("tooltip.create_new_age.energy_per_tick",
                            StringFormatUtil.formatLong(EnergiserBlock.getStrength(energiser.getTier())))
                    .style(ChatFormatting.AQUA)
                    .add(CreateLang.text(" ").translate("tooltip.create_new_age.per_rpm", 10)
                            .style(ChatFormatting.GRAY))
                    .component());
            heading(lines, "stores");
            value(lines, "energy", StringFormatUtil.formatLong(EnergiserBlock.getCapacity(energiser.getTier())));
        } else if (block instanceof SolarHeatingPlateBlock plate) {
            heading(lines, "generates");
            value(lines, "temperature.ps", plate.getStrength() * CNAConfig.getServer().solarPanelHeatMultiplier.get());
        } else if (block instanceof MotorBlock motor) {
            var variant = motor.getVariant();
            heading(lines, "generates");
            lines.add(CreateLang.text(" ")
                    .add(CreateLang.number(variant.getStress() * CNAConfig.getServer().motorSUMultiplier.get())
                            .text(" ").translate("generic.unit.stress").style(ChatFormatting.AQUA))
                    .component());
            heading(lines, "stores");
            value(lines, "energy", StringFormatUtil.formatLong(variant.getMaxCapacity()));
            heading(lines, "max_speed");
            value(lines, "rpm", variant.getSpeed());
        } else if (block instanceof MotorExtensionBlock extension) {
            var variant = extension.getVariant();
            lines.add(Component.translatable("tooltip.create_new_age.motor_extension").withStyle(ChatFormatting.DARK_GRAY));
            heading(lines, "stress_limit_multiplier");
            lines.add(CreateLang.text(" ")
                    .add(CreateLang.number((int) (variant.getMultiplier() * 100)).text("%").style(ChatFormatting.AQUA))
                    .component());
            heading(lines, "additional_capacity");
            lines.add(CreateLang.text(" ")
                    .add(CreateLang.number(variant.getExtraCapacity()).text("⚡").style(ChatFormatting.AQUA))
                    .component());
        }
    }
}
