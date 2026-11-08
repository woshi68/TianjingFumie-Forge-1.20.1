package com.Woshi68.TianjingFumie.recipe;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import com.Woshi68.TianjingFumie.recipe.DistantAnchorJellyRecipe;
import com.Woshi68.TianjingFumie.potion.FlightPotionUpgradeRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SimpleCraftingRecipeSerializer;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModRecipeSerializers {
    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS =
            DeferredRegister.create(ForgeRegistries.RECIPE_SERIALIZERS, TianjingFumieMod.MOD_ID);

    public static final RegistryObject<RecipeSerializer<?>> FLIGHT_POTION_UPGRADE =
            SERIALIZERS.register("flight_potion_upgrade",
                    () -> new SimpleCraftingRecipeSerializer<>(FlightPotionUpgradeRecipe::new));
    public static final RegistryObject<RecipeSerializer<?>> DISTANT_ANCHOR_JELLY =
            SERIALIZERS.register("distant_anchor_jelly",
                    () -> new SimpleCraftingRecipeSerializer<>(DistantAnchorJellyRecipe::new));
}
