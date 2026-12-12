package org.antarcticgardens.cna.config;


public class ServerConfig {
    public final ConfigBuilder.Value<Double> suToEnergy;
    public final ConfigBuilder.Value<Integer> maxRodsInDirection;
    public final ConfigBuilder.Value<Integer> maxCoils;
    public final ConfigBuilder.Value<Double> conductivityMultiplier;
    public final ConfigBuilder.Value<Integer> maxPathfindingDepth;
    public final ConfigBuilder.Value<Double> energiserSpeedMultiplier;
    public final ConfigBuilder.Value<Double> passiveHeatSourceMultiplier;
    public final ConfigBuilder.Value<Double> passivePipeHeatLoss;
    public final ConfigBuilder.Value<Double> heaterRequiredHeatMultiplier;
    public final ConfigBuilder.Value<Double> overheatingMultiplier;
    public final ConfigBuilder.Value<Double> nuclearReactorRodHeat;
    public final ConfigBuilder.Value<Double> nuclearReactorRodHeatLoss;
    public final ConfigBuilder.Value<Double> solarPanelHeatMultiplier;
    public final ConfigBuilder.Value<Integer> maxWireLength;

    public final ConfigBuilder.Value<Double> motorSUMultiplier;
    public final ConfigBuilder.Value<Integer> basicMotorCapacity;
    public final ConfigBuilder.Value<Double> basicMotorStress;
    public final ConfigBuilder.Value<Double> basicMotorSpeed;
    public final ConfigBuilder.Value<Integer> advancedMotorCapacity;
    public final ConfigBuilder.Value<Double> advancedMotorStress;
    public final ConfigBuilder.Value<Double> advancedMotorSpeed;
    public final ConfigBuilder.Value<Integer> reinforcedMotorCapacity;
    public final ConfigBuilder.Value<Double> reinforcedMotorStress;
    public final ConfigBuilder.Value<Double> reinforcedMotorSpeed;
    public final ConfigBuilder.Value<Double> basicMotorExtensionMultiplier;
    public final ConfigBuilder.Value<Integer> basicMotorExtensionExtraCapacity;
    public final ConfigBuilder.Value<Integer> basicMotorExtensionScrollStep;
    public final ConfigBuilder.Value<Double> advancedMotorExtensionMultiplier;
    public final ConfigBuilder.Value<Integer> advancedMotorExtensionExtraCapacity;
    public final ConfigBuilder.Value<Integer> advancedMotorExtensionScrollStep;
    public final ConfigBuilder.Value<Double> radiationDamageExplosionScale;
    public final ConfigBuilder.Value<Double> reactorOverheatExplosionMultiplier;
    public final ConfigBuilder.Value<Boolean> radiationDamageExplosionFire;
    public final ConfigBuilder.Value<Boolean> geigerCounterSounds;
    public final ConfigBuilder.Value<Boolean> nauseaInducingRadiation;
    public final ConfigBuilder.Value<Integer> streetLightLevelExtraction;
    public final ConfigBuilder.Value<Integer> streetLightCapacity;

    public ServerConfig(ConfigBuilder builder) {
        suToEnergy = builder
                .comment(
                        "Responsible for how much energy is generated per 1 stress unit in a tick",
                        "Default value is supposed to be compatible with default configuration of Create: Crafts and Additions"
                ).defineInRange("suToEnergy", 0.029296875, 0, Double.MAX_VALUE);

        maxCoils = builder
                .comment("How many coils can the carbon brushes collect energy from")
                .defineInRange("maxCoils", 8, 0, Integer.MAX_VALUE);

        conductivityMultiplier = builder
                .comment("Multiplier of wire conductivity")
                .defineInRange("conductivityMultiplier", 1.0, 0, Double.MAX_VALUE);

        maxPathfindingDepth = builder
                .comment("Maximum depth of network pathfinding")
                .defineInRange("maxPathfindingDepth", 24, 1, Integer.MAX_VALUE);

        energiserSpeedMultiplier = builder
                .comment("Multiplier of energising speed")
                .defineInRange("energiserSpeedMultiplier", 1.0, 0, Double.MAX_VALUE);

        overheatingMultiplier = builder
                .comment("Multiplier for the temperature at which components overheat. Set to -1 to disable overheating.")
                .defineInRange("overheatingMultiplier", 1.0, -1, Double.MAX_VALUE);

        passiveHeatSourceMultiplier = builder
                .comment("Multiplier for how much heat pipes obtain from passive heat sources like Lava or even Boilers.")
                .defineInRange("passiveHeatSourceMultiplier", 1.0, 0, Double.MAX_VALUE);

        passivePipeHeatLoss = builder
                .comment("How much heat do pipes lose per second.")
                .defineInRange("passivePipeHeatLoss", 1.0, 0, Double.MAX_VALUE);

        heaterRequiredHeatMultiplier = builder
                .comment("Multiplier for how much heat a boiler needs.")
                .defineInRange("boilerRequiredHeatMultiplier", 1.0, 0, Double.MAX_VALUE);

        solarPanelHeatMultiplier = builder
                .comment("Multiplier for how much heat solar panels output.")
                .defineInRange("solarPanelHeatMultiplier", 1.0, 0, Double.MAX_VALUE);

        maxWireLength = builder
                .comment("Maximum wire length")
                .defineInRange("maxWireLength", 16, 1, Integer.MAX_VALUE);

        streetLightCapacity = builder
                .comment("Internal energy capacity of a street light")
                .defineInRange("streetLightCapacity", 10000, 0, Integer.MAX_VALUE);

        streetLightLevelExtraction = builder
                .comment("How much extracted per tick multiplied by current light level")
                .defineInRange("streetLightLevelExtraction", 1, 0, Integer.MAX_VALUE);

        builder.push("Motors");

        motorSUMultiplier = builder
                .comment("Maximum motor SU multiplier")
                .defineInRange("motorSuMultiplier", 1.0, 0.0, Double.MAX_VALUE);

        basicMotorCapacity = builder
            .comment("Internal energy capacity of a basic motor")
            .defineInRange("basicMotorCapacity", 16000, 1, Integer.MAX_VALUE);

        advancedMotorCapacity = builder
            .comment("Internal energy capacity of an advanced motor")
            .defineInRange("advancedMotorCapacity", 64000, 1, Integer.MAX_VALUE);

        reinforcedMotorCapacity = builder
            .comment("Internal energy capacity of a reinforced motor")
            .defineInRange("reinforcedMotorCapacity", 128000, 1, Integer.MAX_VALUE);

        basicMotorSpeed = builder
            .comment("Top Speed of a basic motor")
            .defineInRange("basicMotorSpeed", 128, 1, Double.MAX_VALUE);

        advancedMotorSpeed = builder
            .comment("Top Speed of an advanced motor")
            .defineInRange("advancedMotorSpeed", 256, 1, Double.MAX_VALUE);

        reinforcedMotorSpeed = builder
            .comment("Top Speed of a reinforced motor")
            .defineInRange("reinforcedMotorSpeed", 256, 1, Double.MAX_VALUE);

        basicMotorStress = builder
            .comment("Generated SU of a basic motor")
            .defineInRange("basicMotorStress", 512, 1, Double.MAX_VALUE);

        advancedMotorStress = builder
            .comment("Generated SU of an advanced motor")
            .defineInRange("advancedMotorStress", 2048, 1, Double.MAX_VALUE);

        reinforcedMotorStress = builder
            .comment("Generated SU of a reinforced motor")
            .defineInRange("reinforcedMotorStress", 8192, 1, Double.MAX_VALUE);

        builder.pop().push("Motor Extensions");

        basicMotorExtensionMultiplier = builder
            .comment("Power Multiplier of a basic motor extension")
            .defineInRange("basicMotorExtensionMultiplier", 2.0, 1.0, Double.MAX_VALUE);

        advancedMotorExtensionMultiplier = builder
            .comment("Power Multiplier of a basic motor extension")
            .defineInRange("advancedMotorExtensionMultiplier", 8.0, 1.0, Double.MAX_VALUE);

        basicMotorExtensionExtraCapacity = builder
            .comment("Extra energy capacity of a basic motor extension")
            .defineInRange("basicMotorExtensionExtraCapacity", 64000, 1, Integer.MAX_VALUE);

        advancedMotorExtensionExtraCapacity = builder
            .comment("Extra energy capacity of an advanced motor extension")
            .defineInRange("advancedMotorExtensionExtraCapacity", 256000, 1, Integer.MAX_VALUE);

        basicMotorExtensionScrollStep = builder
            .comment("Basic motor extension scroll step")
            .defineInRange("basicMotorExtensionScrollStep", 1, 1, Integer.MAX_VALUE);

        advancedMotorExtensionScrollStep = builder
            .comment("Advanced motor extension scroll step")
            .defineInRange("advancedMotorExtensionScrollStep", 8, 1, Integer.MAX_VALUE);
        
        builder.pop().push("Reactor");

        maxRodsInDirection = builder
                .comment("How many reactor rods can a fuel inserter or a heat vent have in a single direction")
                .defineInRange("maxRodsInDirection", 32, 0, Integer.MAX_VALUE);

        radiationDamageExplosionScale = builder
                .comment("How strong the explosion is on destruction of a charged reactor rod")
                .defineInRange("radiationDamageExplosionScale", 2.0, 0, Double.MAX_VALUE);

        radiationDamageExplosionFire = builder
                .comment("Whether the explosion of a charged reactor rod should should cause fire")
                .define("radiationDamageExplosionFire", true);

        reactorOverheatExplosionMultiplier = builder
                .comment("The multiplier of the explosion caused when reactor rods overheat")
                .defineInRange("reactorOverheatExplosionMultiplier", 0.9, 0, Double.MAX_VALUE);

        geigerCounterSounds = builder
                .comment("Whether radiation poisoning should play a distinct geiger counter sound")
                .define("geigerCounterSounds", true);

        nauseaInducingRadiation = builder
                .comment("Whether radiation poisoning should cause nausea")
                .define("nauseaInducingRadiation", true);

        nuclearReactorRodHeat = builder
                .comment("How much heat per tick a nuclear reactor rod generate.")
                .defineInRange("ReactorRodHeat", 30.0, 0, Double.MAX_VALUE);

        nuclearReactorRodHeatLoss = builder
                .comment("How much heat per tick a nuclear reactor rod loses above the 16000*overheatingMultiplier.")
                .defineInRange("ReactorRodHeatLoss", 25.0, 0, Double.MAX_VALUE);

        builder.pop();
    }
}
