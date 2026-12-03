package com.ixce.gradientglass.mixin;

import com.mojang.serialization.MapCodec;
import net.minecraft.client.renderer.texture.atlas.SpriteSource;
import net.minecraft.client.renderer.texture.atlas.SpriteSources;
//? if >=1.21.4 {
//? if >=1.21.11 {
/*import net.minecraft.resources.Identifier;
*///?} else {
import net.minecraft.resources.ResourceLocation;
//?}
import net.minecraft.util.ExtraCodecs;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
//?} else {
/*import net.minecraft.client.renderer.texture.atlas.SpriteSourceType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import net.minecraft.resources.ResourceLocation;
import com.google.common.collect.BiMap;
*///?}

@Mixin(SpriteSources.class)
public interface SpriteSourcesAccessor {
    //? if >=1.21.4 {
    @Accessor("ID_MAPPER")
    //? if >=1.21.11 {
    /*static ExtraCodecs.LateBoundIdMapper<Identifier, MapCodec<? extends SpriteSource>> gradientglass$idMapper() {
    *///?} else {
    static ExtraCodecs.LateBoundIdMapper<ResourceLocation, MapCodec<? extends SpriteSource>> gradientglass$idMapper() {
    //?}
        throw new AssertionError();
    }
    //?} else {
    /*@Accessor("TYPES")
    static BiMap<ResourceLocation, SpriteSourceType> gradientglass$types() {
        throw new AssertionError();
    }
    *///?}
}
