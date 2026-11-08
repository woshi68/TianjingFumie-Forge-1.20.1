package com.Woshi68.TianjingFumie.potion;

import com.Woshi68.TianjingFumie.recipe.ModRecipeSerializers;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;

public class FlightPotionUpgradeRecipe extends CustomRecipe {
    public FlightPotionUpgradeRecipe(ResourceLocation id, CraftingBookCategory category) {
        super(id, category);
    }

    @Override
    public boolean matches(CraftingContainer container, Level level) {
        if (container.getWidth() != 3 || container.getHeight() != 3) {
            return false;
        }

        ItemStack center = container.getItem(4);
        if (!center.is(Items.POTION)
                || PotionUtils.getPotion(center) != ModPotions.CREATIVE_FLIGHT_POTION.get()) {
            return false;
        }

        for (int slot = 0; slot < container.getContainerSize(); slot++) {
            if (slot != 4 && !container.getItem(slot).is(Items.GOLD_NUGGET)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public ItemStack assemble(CraftingContainer container, RegistryAccess registryAccess) {
        return ModPotions.createPotionStack(
                ModPotions.LONG_CREATIVE_FLIGHT_POTION.get(),
                ModPotions.LONG_CREATIVE_FLIGHT_COLOR);
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return width == 3 && height == 3;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ModRecipeSerializers.FLIGHT_POTION_UPGRADE.get();
    }
}
