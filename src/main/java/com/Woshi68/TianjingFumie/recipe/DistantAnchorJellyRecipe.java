package com.Woshi68.TianjingFumie.recipe;

import com.Woshi68.TianjingFumie.item.ModItems;
import net.minecraft.core.NonNullList;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;

public class DistantAnchorJellyRecipe extends CustomRecipe {
    public DistantAnchorJellyRecipe(ResourceLocation id, CraftingBookCategory category) {
        super(id, category);
    }

    @Override
    public boolean matches(CraftingContainer container, Level level) {
        int pearls = 0;
        int sugar = 0;
        int milkBuckets = 0;
        int occupiedSlots = 0;

        for (int slot = 0; slot < container.getContainerSize(); slot++) {
            ItemStack stack = container.getItem(slot);
            if (stack.isEmpty()) {
                continue;
            }
            occupiedSlots++;
            if (stack.is(Items.ENDER_PEARL)) {
                pearls += stack.getCount();
            } else if (stack.is(Items.SUGAR)) {
                sugar += stack.getCount();
            } else if (stack.is(Items.MILK_BUCKET)) {
                milkBuckets += stack.getCount();
            } else {
                return false;
            }
        }

        return occupiedSlots == 4 && pearls == 2 && sugar == 1 && milkBuckets == 1;
    }

    @Override
    public ItemStack assemble(CraftingContainer container, RegistryAccess registryAccess) {
        return new ItemStack(ModItems.DISTANT_ANCHOR_JELLY.get());
    }

    @Override
    public NonNullList<ItemStack> getRemainingItems(CraftingContainer container) {
        return NonNullList.withSize(container.getContainerSize(), ItemStack.EMPTY);
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return width * height >= 4;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ModRecipeSerializers.DISTANT_ANCHOR_JELLY.get();
    }
}
