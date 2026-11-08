package com.Woshi68.TianjingFumie.potion;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import com.Woshi68.TianjingFumie.effect.ModEffects;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.brewing.BrewingRecipeRegistry;
import net.minecraftforge.common.brewing.IBrewingRecipe;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModPotions {
    public static final int CREATIVE_FLIGHT_COLOR = 0xD93636;
    public static final int LONG_CREATIVE_FLIGHT_COLOR = 0xD99B32;
    private static final Ingredient FEATHER_INGREDIENT = Ingredient.of(Items.FEATHER);

    public static final DeferredRegister<Potion> POTIONS
            = DeferredRegister.create(ForgeRegistries.POTIONS, TianjingFumieMod.MOD_ID);

    public static final RegistryObject<Potion> CREATIVE_FLIGHT_POTION = POTIONS.register("creative_flight",
            () -> new Potion(new MobEffectInstance(ModEffects.CREATIVE_FLIGHT.get(), 3600, 0)));

    public static final RegistryObject<Potion> LONG_CREATIVE_FLIGHT_POTION = POTIONS.register("long_creative_flight",
            () -> new Potion(new MobEffectInstance(ModEffects.REFINED_CREATIVE_FLIGHT.get(), 9600, 0)));

    public static ItemStack createPotionStack(Potion potion, int color) {
        ItemStack stack = PotionUtils.setPotion(new ItemStack(Items.POTION), potion);
        stack.getOrCreateTag().putInt("CustomPotionColor", color);
        return stack;
    }

    public static void registerBrewingRecipes() {
        BrewingRecipeRegistry.addRecipe(new IBrewingRecipe() {
            @Override
            public boolean isInput(ItemStack input) {
                return input.is(Items.POTION) && PotionUtils.getPotion(input) == Potions.AWKWARD;
            }

            @Override
            public boolean isIngredient(ItemStack ingredient) {
                return FEATHER_INGREDIENT.test(ingredient);
            }

            @Override
            public ItemStack getOutput(ItemStack input, ItemStack ingredient) {
                return isInput(input) && isIngredient(ingredient)
                        ? createPotionStack(CREATIVE_FLIGHT_POTION.get(), CREATIVE_FLIGHT_COLOR)
                        : ItemStack.EMPTY;
            }
        });
    }
}
