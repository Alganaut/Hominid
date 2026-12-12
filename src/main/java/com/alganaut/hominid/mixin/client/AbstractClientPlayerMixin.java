package com.alganaut.hominid.mixin.client;

import com.alganaut.hominid.Hominid;
import com.alganaut.hominid.registry.HominidAttachmentAttachmentTypes;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.authlib.GameProfile;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.resources.PlayerSkin;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

// We keep our own priority low so other mods, for example item based cape mods, still can override our cape.
@Mixin(value = AbstractClientPlayer.class, priority = 900)
public abstract class AbstractClientPlayerMixin extends Player {

    @Unique
    private static final ResourceLocation CONTRIBUTOR_CAPE_LOCATION = ResourceLocation.fromNamespaceAndPath(Hominid.MODID, "textures/entity/capes/contributor.png");

    // Boilerplate. the constructor does nothing but is needed for the code to compile.
    public AbstractClientPlayerMixin(Level level, BlockPos pos, float yRot, GameProfile gameProfile) {
        super(level, pos, yRot, gameProfile);
    }

    @WrapMethod(method = "getSkin()Lnet/minecraft/client/resources/PlayerSkin;")
    private PlayerSkin getSkin(Operation<PlayerSkin> original) {
        PlayerSkin skin = original.call();

        // Override the cape texture
        if (this.hasData(HominidAttachmentAttachmentTypes.HAS_CONTRIBUTOR_CAPE) && this.getData(HominidAttachmentAttachmentTypes.HAS_CONTRIBUTOR_CAPE)) {
            return new PlayerSkin(skin.texture(), skin.textureUrl(), CONTRIBUTOR_CAPE_LOCATION, skin.elytraTexture(), skin.model(), skin.secure());
        }
        return skin;
    }
}
