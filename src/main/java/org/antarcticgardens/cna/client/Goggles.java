package org.antarcticgardens.cna.client;

import com.zurrtum.create.client.api.goggles.IHaveGoggleInformation;
import com.zurrtum.create.client.foundation.blockEntity.behaviour.tooltip.GeneratingKineticTooltipBehaviour;
import com.zurrtum.create.client.foundation.blockEntity.behaviour.tooltip.KineticTooltipBehaviour;
import com.zurrtum.create.client.foundation.blockEntity.behaviour.tooltip.TooltipBehaviour;
import com.zurrtum.create.client.foundation.utility.CreateLang;
import com.zurrtum.create.content.kinetics.base.KineticBlockEntity;
import com.zurrtum.create.foundation.blockEntity.SmartBlockEntity;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.antarcticgardens.cna.config.CNAConfig;
import org.antarcticgardens.cna.content.electricity.connector.ElectricalConnectorBlock;
import org.antarcticgardens.cna.content.electricity.connector.ElectricalConnectorBlockEntity;
import org.antarcticgardens.cna.content.electricity.generation.brushes.CarbonBrushesBlockEntity;
import org.antarcticgardens.cna.content.electricity.generation.coil.GeneratorCoilBlockEntity;
import org.antarcticgardens.cna.content.electricity.light.StreetLightBlockEntity;
import org.antarcticgardens.cna.content.energising.EnergiserBlockEntity;
import org.antarcticgardens.cna.content.heat.HeatBlockEntity;
import org.antarcticgardens.cna.content.heat.heater.HeaterBlock;
import org.antarcticgardens.cna.content.heat.heater.HeaterBlockEntity;
import org.antarcticgardens.cna.content.heat.pipe.HeatPipeBlockEntity;
import org.antarcticgardens.cna.content.heat.plate.SolarHeatingPlateBlockEntity;
import org.antarcticgardens.cna.content.heat.pump.HeatPumpBlockEntity;
import org.antarcticgardens.cna.content.heat.stirling.StirlingEngineBlockEntity;
import org.antarcticgardens.cna.content.motor.MotorBlockEntity;
import org.antarcticgardens.cna.content.nuclear.reactor.rod.ReactorRodBlockEntity;
import org.antarcticgardens.cna.content.nuclear.reactor.vent.ReactorHeatVentBlockEntity;
import org.antarcticgardens.cna.util.StringFormatUtil;

/** Goggle overlay text for each block entity. */
public final class Goggles {
    @FunctionalInterface
    public interface Text<T> {
        boolean add(T be, List<Component> tooltip);
    }

    public static class Plain<T extends SmartBlockEntity> extends TooltipBehaviour<T> implements IHaveGoggleInformation {
        private final Text<T> text;

        public Plain(T be, Text<T> text) {
            super(be);
            this.text = text;
        }

        @Override
        public boolean addToGoggleTooltip(List<Component> tooltip, boolean isPlayerSneaking) {
            return text.add(blockEntity, tooltip);
        }
    }

    public static class Kinetic<T extends KineticBlockEntity> extends KineticTooltipBehaviour<T> {
        private final Text<T> text;

        public Kinetic(T be, Text<T> text) {
            super(be);
            this.text = text;
        }

        @Override
        public boolean addToGoggleTooltip(List<Component> tooltip, boolean isPlayerSneaking) {
            boolean added = text.add(blockEntity, tooltip);
            return super.addToGoggleTooltip(tooltip, isPlayerSneaking) || added;
        }
    }

    public static class Generating<T extends KineticBlockEntity> extends GeneratingKineticTooltipBehaviour<T> {
        private final Text<T> text;

        public Generating(T be, Text<T> text) {
            super(be);
            this.text = text;
        }

        @Override
        public boolean addToGoggleTooltip(List<Component> tooltip, boolean isPlayerSneaking) {
            boolean added = text.add(blockEntity, tooltip);
            return super.addToGoggleTooltip(tooltip, isPlayerSneaking) || added;
        }
    }

    private static void line(List<Component> tooltip, ChatFormatting color, int indent, String key, Object... args) {
        CreateLang.translate(key, args).style(color).forGoggles(tooltip, indent);
    }

    private static <T extends BlockEntity & HeatBlockEntity> void heat(T be, List<Component> tooltip) {
        float max = be.maxHeat() * CNAConfig.getServer().overheatingMultiplier.get().floatValue();
        ChatFormatting color = ChatFormatting.AQUA;
        if (max >= 0) {
            float heat = be.getHeat();
            color = heat >= max ? ChatFormatting.DARK_RED
                    : heat >= max * 0.9 ? ChatFormatting.RED
                    : heat >= max * 0.75 ? ChatFormatting.GOLD
                    : heat >= max * 0.65 ? ChatFormatting.YELLOW
                    : ChatFormatting.AQUA;
        }
        CreateLang.translate("tooltip.create_new_age.temperature", StringFormatUtil.formatFloat(be.getHeat()))
                .style(color)
                .add(CreateLang.text(" / ")
                        .add(CreateLang.translate("tooltip.create_new_age.temperature",
                                max > 0 ? StringFormatUtil.formatFloat(max) : "∞"))
                        .style(ChatFormatting.DARK_GRAY))
                .forGoggles(tooltip, 1);
        float[] tiers = be.getHeatTiers();
        if (tiers == null) {
            return;
        }
        float multiplier = (float) be.getHeatTierMultiplier();
        float tierHeat = be.getTierHeat();
        for (int i = 0; i < tiers.length; i++) {
            float tier = tiers[i] * multiplier;
            float next = i + 1 < tiers.length ? tiers[i + 1] * multiplier : Float.MAX_VALUE;
            boolean current = tier <= tierHeat && next > tierHeat;
            CreateLang.text(current ? "> " : "")
                    .add(CreateLang.translate("tooltip.create_new_age.temperature", StringFormatUtil.formatFloat(tier)))
                    .style(current ? ChatFormatting.GRAY : ChatFormatting.DARK_GRAY)
                    .forGoggles(tooltip, current ? 0 : 2);
        }
    }

    private static void perSecond(List<Component> tooltip, String heading, float value) {
        line(tooltip, ChatFormatting.GRAY, 1, heading);
        line(tooltip, ChatFormatting.AQUA, 2, "tooltip.create_new_age.temperature.ps", StringFormatUtil.formatFloat(value));
    }

    public static boolean connector(ElectricalConnectorBlockEntity be, List<Component> tooltip) {
        line(tooltip, ChatFormatting.WHITE, 0, "tooltip.create_new_age.connector_info");
        line(tooltip, ChatFormatting.GRAY, 0, "tooltip.create_new_age.mode");
        var mode = be.getBlockState().getValue(ElectricalConnectorBlock.MODE);
        line(tooltip, ChatFormatting.AQUA, 1, "tooltip.create_new_age.connector_mode." + mode.getSerializedName());
        return true;
    }

    public static boolean brushes(CarbonBrushesBlockEntity be, List<Component> tooltip) {
        line(tooltip, ChatFormatting.WHITE, 0, "tooltip.create_new_age.energy_stats");
        line(tooltip, ChatFormatting.GRAY, 0, "tooltip.create_new_age.energy_output");
        line(tooltip, ChatFormatting.AQUA, 1, "tooltip.create_new_age.energy_per_tick",
                StringFormatUtil.formatLong(be.lastOutput));
        return true;
    }

    public static boolean coil(GeneratorCoilBlockEntity be, List<Component> tooltip) {
        float applied = be.getStressApplied();
        line(tooltip, ChatFormatting.GRAY, 1, "tooltip.create_new_age.efficiency");
        line(tooltip, ChatFormatting.AQUA, 2, "tooltip.create_new_age.percent",
                StringFormatUtil.formatPercentFloat((applied - be.plainStress) / applied));
        return true;
    }

    public static boolean streetLight(StreetLightBlockEntity be, List<Component> tooltip) {
        line(tooltip, ChatFormatting.GRAY, 0, "tooltip.create_new_age.energy_stored");
        line(tooltip, ChatFormatting.AQUA, 1, "tooltip.create_new_age.energy_storage",
                StringFormatUtil.formatLong(be.getStoredEnergy()), StringFormatUtil.formatLong(be.getEnergyCapacity()));
        return true;
    }

    public static boolean energiser(EnergiserBlockEntity be, List<Component> tooltip) {
        var storage = be.getEnergyStorage();
        line(tooltip, ChatFormatting.WHITE, 0, "tooltip.create_new_age.energy_stats");
        line(tooltip, ChatFormatting.GRAY, 0, "tooltip.create_new_age.energy_stored");
        line(tooltip, ChatFormatting.AQUA, 1, "tooltip.create_new_age.energy_storage",
                StringFormatUtil.formatLong(storage.getStoredEnergy()), StringFormatUtil.formatLong(storage.getCapacity()));
        if (be.lastCharged != -1) {
            line(tooltip, ChatFormatting.GRAY, 0, "tooltip.create_new_age.energy_usage");
            line(tooltip, ChatFormatting.AQUA, 1, "tooltip.create_new_age.energy_per_tick",
                    StringFormatUtil.formatLong(be.lastCharged));
        }
        return true;
    }

    public static boolean motor(MotorBlockEntity be, List<Component> tooltip) {
        line(tooltip, ChatFormatting.GRAY, 0, "tooltip.create_new_age.energy_stored");
        line(tooltip, ChatFormatting.AQUA, 1, "tooltip.create_new_age.energy_storage",
                StringFormatUtil.formatLong(be.getStoredEnergy()), StringFormatUtil.formatLong(be.getEnergyCapacity()));
        line(tooltip, ChatFormatting.GRAY, 0, "tooltip.create_new_age.using");
        line(tooltip, ChatFormatting.AQUA, 1, "tooltip.create_new_age.energy_per_tick",
                StringFormatUtil.formatLong(be.getEnergyUse()));
        return true;
    }

    public static boolean stirling(StirlingEngineBlockEntity be, List<Component> tooltip) {
        heat(be, tooltip);
        perSecond(tooltip, "tooltip.create_new_age.using", be.speed * 3.125f);
        return true;
    }

    public static boolean heater(HeaterBlockEntity be, List<Component> tooltip) {
        heat(be, tooltip);
        double unit = switch (be.getBlockState().getValue(HeaterBlock.STRENGTH)) {
            case NONE -> 0;
            case SMOULDERING -> 50;
            case FADING -> 100;
            case KINDLED -> 400;
            case SEETHING -> 500;
        };
        perSecond(tooltip, "tooltip.create_new_age.releasing",
                (float) (unit * CNAConfig.getServer().heaterRequiredHeatMultiplier.get()));
        return true;
    }

    public static boolean pipe(HeatPipeBlockEntity be, List<Component> tooltip) {
        heat(be, tooltip);
        if (be.generating > 0.05) {
            perSecond(tooltip, "tooltip.create_new_age.generating", be.generating);
        }
        return true;
    }

    public static boolean solar(SolarHeatingPlateBlockEntity be, List<Component> tooltip) {
        heat(be, tooltip);
        perSecond(tooltip, "tooltip.create_new_age.generating", be.getLastGenerated());
        return true;
    }

    public static boolean pump(HeatPumpBlockEntity be, List<Component> tooltip) {
        perSecond(tooltip, "tooltip.create_new_age.pump", be.lastPump);
        return true;
    }

    public static boolean rod(ReactorRodBlockEntity be, List<Component> tooltip) {
        heat(be, tooltip);
        perSecond(tooltip, "tooltip.create_new_age.generating", (float) (be.last * 20));
        line(tooltip, ChatFormatting.GRAY, 1, "tooltip.create_new_age.fuel_ticks_left");
        CreateLang.text(StringFormatUtil.formatFloat(be.fuel)).style(ChatFormatting.AQUA).forGoggles(tooltip, 2);
        return true;
    }

    public static boolean vent(ReactorHeatVentBlockEntity be, List<Component> tooltip) {
        heat(be, tooltip);
        line(tooltip, ChatFormatting.GRAY, 1, "tooltip.create_new_age.extracting");
        line(tooltip, ChatFormatting.AQUA, 2, "tooltip.create_new_age.temperature",
                StringFormatUtil.formatFloat(be.extract));
        return true;
    }

    private Goggles() {
    }
}
