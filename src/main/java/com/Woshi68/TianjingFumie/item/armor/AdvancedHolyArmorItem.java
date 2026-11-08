package com.Woshi68.TianjingFumie.item.armor;

import com.Woshi68.TianjingFumie.util.PlayerSealData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ItemStack;
import com.google.common.collect.LinkedHashMultimap;
import com.google.common.collect.Multimap;
import java.util.UUID;

public class AdvancedHolyArmorItem extends ArmorItem {
    private static final UUID[] HEALTH_MODIFIERS = {
            UUID.fromString("11111111-2222-3333-4444-123456789020"),
            UUID.fromString("11111111-2222-3333-4444-123456789021"),
            UUID.fromString("11111111-2222-3333-4444-123456789022"),
            UUID.fromString("11111111-2222-3333-4444-123456789023")
    };

    public AdvancedHolyArmorItem(ArmorMaterial material, Type type, Properties props) {
        super(material, type, props);
    }

    @Override
    public Multimap<Attribute, AttributeModifier> getDefaultAttributeModifiers(EquipmentSlot slot) {
        Multimap<Attribute, AttributeModifier> modifiers = LinkedHashMultimap.create(super.getDefaultAttributeModifiers(slot));
        if (slot.getType() == EquipmentSlot.Type.ARMOR && this.getType().getSlot() == slot) {
            modifiers.put(Attributes.MAX_HEALTH, new AttributeModifier(
                    HEALTH_MODIFIERS[slot.getIndex()], "advanced_holy_hp", 1.5D, AttributeModifier.Operation.ADDITION));
        }
        return modifiers;
    }

    @Override
    public boolean makesPiglinsNeutral(ItemStack stack, LivingEntity wearer) {
        return true;
    }

    @Override
    public boolean canEquip(ItemStack stack, EquipmentSlot slot, Entity entity) {
        if (!(entity instanceof Player player)) {
            return super.canEquip(stack, slot, entity);
        }
        if (PlayerSealData.getSealLayer(player) < PlayerSealData.getRequiredSeal(stack)) {
            return false;
        }
        return super.canEquip(stack, slot, entity);
    }

}
