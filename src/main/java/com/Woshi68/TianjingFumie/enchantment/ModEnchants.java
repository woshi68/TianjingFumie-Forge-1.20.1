package com.Woshi68.TianjingFumie.enchantment;

import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEnchants {
    public static final String MOD_ID = "tianjingfumie_mod";
    public static final DeferredRegister<Enchantment> ENCHANTMENTS =

            DeferredRegister.create(ForgeRegistries.ENCHANTMENTS, MOD_ID);

    public static final RegistryObject<Enchantment> HEAVEN_PROTECTION =
            ENCHANTMENTS.register("heaven_protection", HeavenProtectionEnchant::new);
    public static final RegistryObject<Enchantment> HEAVEN_ATTACK =
            ENCHANTMENTS.register("heaven_attack", HeavenAttackEnchant::new);
    public static final RegistryObject<Enchantment> FLESH_WEAPON = ENCHANTMENTS.register("flesh_weapon",
            FleshWeaponEnchant::new);
    public static final RegistryObject<Enchantment> FLESH_ARMOR = ENCHANTMENTS.register("flesh_armor",
            FleshArmorEnchant::new);
}