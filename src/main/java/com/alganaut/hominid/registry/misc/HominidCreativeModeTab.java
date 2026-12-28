package com.alganaut.hominid.registry.misc;

import com.alganaut.hominid.Hominid;
import com.alganaut.hominid.registry.HominidBlocks;
import com.alganaut.hominid.registry.item.HominidItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.decoration.Painting;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.SpawnEggItem;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class HominidCreativeModeTab {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Hominid.MODID);

    static {
        CREATIVE_MODE_TAB.register("hominid_tab",
                () -> CreativeModeTab.builder()
                        .icon(() -> new ItemStack(HominidItems.FAMISHED_STOMACH.get()))
                        .title(Component.translatable("creativetab.hominid.hominid"))
                        .displayItems((params, output) -> {
                            output.accept(Items.ZOMBIE_SPAWN_EGG);
                            output.accept(HominidItems.JUGGERNAUT_SPAWN_EGG);
                            //output.accept(HominidItems.BELLMAN_SPAWN_EGG);
                            output.accept(Items.DROWNED_SPAWN_EGG);
                            output.accept(Items.HUSK_SPAWN_EGG);
                            //output.accept(HominidItems.INCENDIARY_SPAWN_EGG);
                            //output.accept(HominidItems.FAMISHED_SPAWN_EGG);
                            //output.accept(HominidItems.MELLIFIED_SPAWN_EGG);
                            output.accept(HominidItems.VAMPIRE_SPAWN_EGG);
                            output.accept(Items.SKELETON_SPAWN_EGG);
                            output.accept(Items.STRAY_SPAWN_EGG);
                            output.accept(Items.BOGGED_SPAWN_EGG);
                            //output.accept(HominidItems.FOSSILIZED_SPAWN_EGG);

                            output.accept(Items.ROTTEN_FLESH);
                            //output.accept(HominidItems.FAMISHED_STOMACH);
                            output.accept(HominidItems.VAMPIRE_HEART);

                            //output.accept(HominidBlocks.FOSSILIZED_STONE);
                            //output.accept(HominidBlocks.FOSSILIZED_STONE_SLAB);
                            //output.accept(HominidBlocks.FOSSILIZED_STONE_STAIRS);
                            //output.accept(HominidBlocks.FOSSILIZED_STONE_WALL);
                            //output.accept(HominidBlocks.POLISHED_FOSSILIZED_STONE);
                            //output.accept(HominidBlocks.POLISHED_FOSSILIZED_STONE_SLAB);
                            //output.accept(HominidBlocks.POLISHED_FOSSILIZED_STONE_STAIRS);
                            //output.accept(HominidBlocks.POLISHED_FOSSILIZED_STONE_WALL);
                            //output.accept(HominidBlocks.FOSSILIZED_STONE_PILLAR);
                            //output.accept(HominidBlocks.FOSSILIZED_STONE_BRICKS);
                            //output.accept(HominidBlocks.CRACKED_FOSSILIZED_STONE_BRICKS);
                            //output.accept(HominidBlocks.CHISELED_FOSSILIZED_STONE_BRICKS);
                            //output.accept(HominidBlocks.FOSSILIZED_STONE_BRICK_SLAB);
                            //output.accept(HominidBlocks.FOSSILIZED_STONE_BRICK_STAIRS);
                            //output.accept(HominidBlocks.FOSSILIZED_STONE_BRICK_WALL);

                            //output.accept(HominidItems.REMAINS_SMITHING_TEMPLATE);
                            output.accept(HominidItems.MUSIC_DISC_HEMATOMA);

                            output.accept(Items.ZOMBIE_HEAD);
                            output.accept(Items.SKELETON_SKULL);
                        })
                        .build());
    }

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }
}
