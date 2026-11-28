package com.alganaut.hominid.entity.vampire;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.goal.Goal;


class BurnInSunGoal extends Goal {
    private final Vampire entity;
    // todo never reset, so after leaving sun early the next burn skips the sunTimer == 0 fire/dieAndPerish step. reset in start()
    private int sunTimer = 0;
    private static final int SUN_VANISH_TIME = 20;

    public BurnInSunGoal(Vampire entity) {
        this.entity = entity;
    }

    // todo [generated, unverified] ignores rain, unlike vanilla isSunBurnTick, so vampires die in daytime rain. the discard also skips drops, xp and the death event. check if intended
    @Override
    public boolean canUse() {
        return entity.level().isDay() && isInDirectSunlight();
    }

    @Override
    public void start() {
        entity.setBurningInSun(true);
    }

    @Override
    public void stop() {
        entity.setBurningInSun(false);
    }

    @Override
    public void tick() {
        if (!isInDirectSunlight()) {
            return;
        }

        if (sunTimer == 0) {
            entity.setRemainingFireTicks(100);
            triggerEvent();
        }

        if (sunTimer < SUN_VANISH_TIME) {
            sunTimer++;
        } else {
            this.entity.remove(Entity.RemovalReason.DISCARDED);
        }
    }

    private boolean isInDirectSunlight() {
        return entity.level().canSeeSky(entity.blockPosition());
    }

    private void triggerEvent() {
        entity.dieAndPerish();
    }

    @Override
    public boolean canContinueToUse() {
        return canUse();
    }
}
