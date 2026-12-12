package org.antarcticgardens.cna.content.motor.extension;

import com.zurrtum.create.foundation.blockEntity.SmartBlockEntity;
import com.zurrtum.create.foundation.blockEntity.behaviour.ValueSettings;
import com.zurrtum.create.foundation.blockEntity.behaviour.scrollValue.ServerScrollValueBehaviour;
import net.minecraft.world.entity.player.Player;

/** Percentage dial that moves in steps of the extension's scroll step. */
public class ServerStressMultiplierBehaviour extends ServerScrollValueBehaviour {
    public int step = 1;

    public ServerStressMultiplierBehaviour(SmartBlockEntity be) {
        super(be);
    }

    @Override
    public void setValueSettings(Player player, ValueSettings valueSetting, boolean ctrlHeld) {
        if (!valueSetting.equals(getValueSettings())) {
            playFeedbackSound(this);
        }
        setValue(Math.max(1, valueSetting.value()) * step);
    }

    @Override
    public ValueSettings getValueSettings() {
        return new ValueSettings(0, value / step);
    }

    @Override
    public String getClipboardKey() {
        return "Stress Multiplier";
    }

    public void betweenValidated(int min, int max) {
        between(min, max);
        value = Math.clamp(value, min, max);
    }
}
