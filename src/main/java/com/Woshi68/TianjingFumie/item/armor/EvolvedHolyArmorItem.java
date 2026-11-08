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

public class EvolvedHolyArmorItem extends ArmorItem {
    private static final UUID[] HEALTH_MODIFIERS = {
            UUID.fromString("77777777-aaaa-4444-8888-12345678abda"),
            UUID.fromString("77777777-aaaa-4444-8888-12345678abdb"),
            UUID.fromString("77777777-aaaa-4444-8888-12345678abdc"),
            UUID.fromString("77777777-aaaa-4444-8888-12345678abdd")
    };
    private static final UUID[] SPEED_MODIFIERS = {
            UUID.fromString("77777777-aaaa-4444-8888-12345678abde"),
            UUID.fromString("77777777-aaaa-4444-8888-12345678abdf"),
            UUID.fromString("77777777-aaaa-4444-8888-12345678abe0"),
            UUID.fromString("77777777-aaaa-4444-8888-12345678abe1")
    };

    public EvolvedHolyArmorItem(ArmorMaterial material, Type type, Properties props) {
        super(material, type, props);
    }

    @Override
    public Multimap<Attribute, AttributeModifier> getDefaultAttributeModifiers(EquipmentSlot slot) {
        Multimap<Attribute, AttributeModifier> map = LinkedHashMultimap.create(super.getDefaultAttributeModifiers(slot));
        if (slot.getType() == EquipmentSlot.Type.ARMOR && this.getType().getSlot() == slot) {
            map.put(Attributes.MAX_HEALTH, new AttributeModifier(HEALTH_MODIFIERS[slot.getIndex()],
                    "heaven_armor_hp_bonus", 10.0D, AttributeModifier.Operation.ADDITION));
            map.put(Attributes.MOVEMENT_SPEED,
                    new AttributeModifier(SPEED_MODIFIERS[slot.getIndex()], "heaven_armor_speed_bonus",
                            0.02D, AttributeModifier.Operation.ADDITION));
        }
        return map;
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
