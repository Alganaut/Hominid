package com.alganaut.hominid.registry.item;

import com.alganaut.hominid.registry.HominidEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;

public class HominidFoodItems {
    public static final FoodProperties FAMISHED_STOMACH = new FoodProperties.Builder().nutrition(2).saturationModifier(0.2f)
            .effect(() -> new MobEffectInstance(HominidEffects.enduranceEffect, 2400, 0), 1f)
            .effect(() -> new MobEffectInstance(MobEffects.CONFUSION, 200, 0), 1f).build();
    public static final FoodProperties VAMPIRE_HEART = new FoodProperties.Builder().nutrition(2).saturationModifier(0.2f)
            .effect(() -> new MobEffectInstance(MobEffects.CONFUSION, 200, 0), 1f).build();;
}
