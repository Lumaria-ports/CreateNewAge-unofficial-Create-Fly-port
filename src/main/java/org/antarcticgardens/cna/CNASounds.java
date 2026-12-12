package org.antarcticgardens.cna;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;
import org.antarcticgardens.cna.registry.CNARegistry;

public class CNASounds {
    public static final SoundEvent GEIGER_COUNTER = Registry.register(
            BuiltInRegistries.SOUND_EVENT, CNARegistry.id("geiger_counter"),
            SoundEvent.createVariableRangeEvent(CNARegistry.id("geiger_counter")));

    public static void load() {
    }
}
