package com.alganaut.hominid.registry.misc;

import com.alganaut.hominid.Hominid;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.biome.Biome;

public class HominidTags {

    public static class EntityTypes {

        public static final TagKey<EntityType<?>> BELLMAN_SPAWNABLE = createTag("bellman_spawnable");

        private static TagKey<EntityType<?>> createTag(String name) {
            return TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(Hominid.MODID, name));
        }
    }

    public static class Biomes {

        public static final TagKey<Biome> HAS_OVERWORLD_MONSTERS = createBiomeTag("has_overworld_monsters");

        private static TagKey<Biome> createBiomeTag(String name) {
            return TagKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath(Hominid.MODID, name));
        }
    }
}