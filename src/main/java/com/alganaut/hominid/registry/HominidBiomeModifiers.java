package com.alganaut.hominid.registry;

import com.alganaut.hominid.Config;
import com.alganaut.hominid.Hominid;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.BiomeModifiers;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.List;

public class HominidBiomeModifiers {
    public static final ResourceKey<BiomeModifier> SPAWN_MELLIFIED = registerKey("spawn_mellified");
    public static final ResourceKey<BiomeModifier> SPAWN_INCENDIARY = registerKey("spawn_incendiary");
    public static final ResourceKey<BiomeModifier> SPAWN_FAMISHED = registerKey("spawn_famished");
    public static final ResourceKey<BiomeModifier> SPAWN_FOSSILIZED = registerKey("spawn_fossilized");
    public static final ResourceKey<BiomeModifier> SPAWN_VAMPIRE = registerKey("spawn_vampire");

    // todo remove biome modifiers from datagen and instead add them manually.
    // todo [generated, unverified] runs at datagen time only, so the config enabled toggles never change spawns in a real game. gate spawning at runtime instead
    public static void bootstrap(BootstrapContext<BiomeModifier> context) {
        var biomes = context.lookup(Registries.BIOME);
        if (Config.Common.MELLIFIED.get()) {
            context.register(SPAWN_MELLIFIED, new BiomeModifiers.AddSpawnsBiomeModifier(
                    HolderSet.direct(biomes.getOrThrow(Biomes.FLOWER_FOREST), biomes.getOrThrow(Biomes.MEADOW), biomes.getOrThrow(Biomes.CHERRY_GROVE), biomes.getOrThrow(Biomes.BIRCH_FOREST), biomes.getOrThrow(Biomes.OLD_GROWTH_BIRCH_FOREST)),
                    List.of(new MobSpawnSettings.SpawnerData(HominidEntityCreator.MELLIFIED.get(), 100, 1, 3))));
        }
        if (Config.Common.INCENDIARY.get()) {
            context.register(SPAWN_INCENDIARY, new BiomeModifiers.AddSpawnsBiomeModifier(
                    HolderSet.direct(biomes.getOrThrow(Biomes.TAIGA), biomes.getOrThrow(Biomes.SNOWY_TAIGA), biomes.getOrThrow(Biomes.OLD_GROWTH_SPRUCE_TAIGA), biomes.getOrThrow(Biomes.OLD_GROWTH_PINE_TAIGA), biomes.getOrThrow(Biomes.WINDSWEPT_HILLS), biomes.getOrThrow(Biomes.GROVE)),
                    List.of(new MobSpawnSettings.SpawnerData(HominidEntityCreator.INCENDIARY.get(), 100, 1, 3))));
        }
        if (Config.Common.FAMISHED.get()) {
            context.register(SPAWN_FAMISHED, new BiomeModifiers.AddSpawnsBiomeModifier(
                    HolderSet.direct(biomes.getOrThrow(Biomes.DRIPSTONE_CAVES), biomes.getOrThrow(Biomes.STONY_PEAKS), biomes.getOrThrow(Biomes.JAGGED_PEAKS), biomes.getOrThrow(Biomes.FROZEN_PEAKS), biomes.getOrThrow(Biomes.SNOWY_SLOPES), biomes.getOrThrow(Biomes.DESERT), biomes.getOrThrow(Biomes.BADLANDS), biomes.getOrThrow(Biomes.SNOWY_PLAINS), biomes.getOrThrow(Biomes.ICE_SPIKES), biomes.getOrThrow(Biomes.WINDSWEPT_GRAVELLY_HILLS), biomes.getOrThrow(Biomes.WINDSWEPT_HILLS)),
                    List.of(new MobSpawnSettings.SpawnerData(HominidEntityCreator.FAMISHED.get(), 75, 1, 6))));
        }
        if (Config.Common.FOSSILIZED.get()) {
            context.register(SPAWN_FOSSILIZED, new BiomeModifiers.AddSpawnsBiomeModifier(
                    HolderSet.direct(biomes.getOrThrow(Biomes.DRIPSTONE_CAVES), biomes.getOrThrow(Biomes.LUSH_CAVES)),
                    List.of(new MobSpawnSettings.SpawnerData(HominidEntityCreator.FOSSILIZED.get(), 25, 1, 1))));
        }
        if (Config.Common.VAMPIRE.get()) {
            context.register(SPAWN_VAMPIRE, new BiomeModifiers.AddSpawnsBiomeModifier(
                    HolderSet.direct(biomes.getOrThrow(Biomes.DARK_FOREST)),
                    List.of(new MobSpawnSettings.SpawnerData(HominidEntityCreator.VAMPIRE.get(), 25, 1, 1))));
        }
    }

    private static ResourceKey<BiomeModifier> registerKey(String name) {
        return ResourceKey.create(NeoForgeRegistries.Keys.BIOME_MODIFIERS, ResourceLocation.fromNamespaceAndPath(Hominid.MODID, name));
    }
}
