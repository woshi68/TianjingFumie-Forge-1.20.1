package com.Woshi68.TianjingFumie;

import com.Woshi68.TianjingFumie.block.ModBlocks;
import com.Woshi68.TianjingFumie.command.PollutionCommand;
import com.Woshi68.TianjingFumie.effect.ModEffects;
import com.Woshi68.TianjingFumie.enchantment.ModEnchants;
import com.Woshi68.TianjingFumie.entity.ModBlockEntities;
import com.Woshi68.TianjingFumie.entity.ModEntities;
import com.Woshi68.TianjingFumie.item.ModCreativeTabs;
import com.Woshi68.TianjingFumie.item.ModItems;
import com.Woshi68.TianjingFumie.network.PacketHandler;
import com.Woshi68.TianjingFumie.network.PollutionTierSyncPacket;
import com.Woshi68.TianjingFumie.particle.ModParticles;
import com.Woshi68.TianjingFumie.potion.ModPotions;
import com.Woshi68.TianjingFumie.recipe.ModRecipeSerializers;
import com.Woshi68.TianjingFumie.sound.ModSounds;
import com.Woshi68.TianjingFumie.util.PlayerSealData;
import com.Woshi68.TianjingFumie.world.ModDimensions;
import com.Woshi68.TianjingFumie.world.pollution.PollutionTier;
import com.Woshi68.TianjingFumie.world.pollution.WorldPollutionData;
import com.Woshi68.TianjingFumie.worldgen.ModStructures;
import com.Woshi68.TianjingFumie.worldgen.tree.ModFeatures;
import com.mojang.logging.LogUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSources;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.ForgeRegistries;
import org.slf4j.Logger;

@Mod(TianjingFumieMod.MOD_ID)
public class TianjingFumieMod {
    public static final String MOD_ID = "tianjingfumie_mod";
    public static final Logger LOGGER = LogUtils.getLogger();

    public TianjingFumieMod(FMLJavaModLoadingContext context) {
        IEventBus modEventBus = context.getModEventBus();

        modEventBus.addListener(this::commonSetup);
        modEventBus.addListener(this::clientSetup);
        ModItems.register(modEventBus);
        ModEffects.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModBlockEntities.register(modEventBus);
        ModParticles.PARTICLES.register(modEventBus);
        ModSounds.register(modEventBus);
        modEventBus.addListener(ModEntities::registerAttributes);
        ModEntities.register(modEventBus);
        ModEnchants.ENCHANTMENTS.register(modEventBus);
        ModDimensions.register(modEventBus);
        ModCreativeTabs.register(modEventBus);
        ModFeatures.register(modEventBus);
        ModStructures.register(modEventBus);
        ModPotions.POTIONS.register(modEventBus);
        ModRecipeSerializers.SERIALIZERS.register(modEventBus);

        PacketHandler.registerPackets();

        modEventBus.register(com.Woshi68.TianjingFumie.client.ModParticleClientSetup.class);

        MinecraftForge.EVENT_BUS.register(this);

        context.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    @SubscribeEvent
    public void registerCommands(RegisterCommandsEvent event) {
        PollutionCommand.register(event.getDispatcher());
    }

    @SubscribeEvent
    public void playerArmorTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        if (event.player.level().isClientSide()) return;
        if (!(event.player instanceof ServerPlayer sp)) return;

        CompoundTag tag = sp.getPersistentData();

        boolean h = sp.getInventory().getArmor(3).is(ModItems.BASIC_HOLY_HELMET.get());
        boolean c = sp.getInventory().getArmor(2).is(ModItems.BASIC_HOLY_CHESTPLATE.get());
        boolean l = sp.getInventory().getArmor(1).is(ModItems.BASIC_HOLY_LEGGINGS.get());
        boolean b = sp.getInventory().getArmor(0).is(ModItems.BASIC_HOLY_BOOTS.get());
        if (h && c && l && b && !tag.getBoolean("has_base_armor_adv")) {
            PlayerSealData.grantAdvancement(sp, "craft_base_armor_set", "basic_armor_trigger");
            tag.putBoolean("has_base_armor_adv", true);
        }

        boolean sh = sp.getInventory().getArmor(3).is(ModItems.HOLY_IMPERIAL_RED_AND_GOLD_HELMET.get());
        boolean sc = sp.getInventory().getArmor(2).is(ModItems.HOLY_IMPERIAL_GOLDEN_CHESTPLATE.get());
        boolean sl = sp.getInventory().getArmor(1).is(ModItems.HOLY_DEMON_SUBDUING_LEGGINGS.get());
        boolean sb = sp.getInventory().getArmor(0).is(ModItems.HOLY_DIVINE_SKY_CLOUD_WALKING_BOOTS.get());
        if (sh && sc && sl && sb && !tag.getBoolean("has_sublime_armor_adv")) {
            PlayerSealData.grantAdvancement(sp, "craft_sublime_armor", "sublime_armor_trigger");
            tag.putBoolean("has_sublime_armor_adv", true);
        }

        boolean ph = sp.getInventory().getArmor(3).is(ModItems.PRIMARY_HOLY_HELMET.get());
        boolean pc = sp.getInventory().getArmor(2).is(ModItems.PRIMARY_HOLY_CHESTPLATE.get());
        boolean pl = sp.getInventory().getArmor(1).is(ModItems.PRIMARY_HOLY_LEGGINGS.get());
        boolean pb = sp.getInventory().getArmor(0).is(ModItems.PRIMARY_HOLY_BOOTS.get());
        if (ph && pc && pl && pb && !tag.getBoolean("has_primary_armor_adv")) {
            PlayerSealData.grantAdvancement(sp, "craft_primary_armor", "primary_armor_trigger");
            tag.putBoolean("has_primary_armor_adv", true);
        }

        boolean ah = sp.getInventory().getArmor(3).is(ModItems.ADVANCED_HOLY_HELMET.get());
        boolean ac = sp.getInventory().getArmor(2).is(ModItems.ADVANCED_HOLY_CHESTPLATE.get());
        boolean al = sp.getInventory().getArmor(1).is(ModItems.ADVANCED_HOLY_LEGGINGS.get());
        boolean ab = sp.getInventory().getArmor(0).is(ModItems.ADVANCED_HOLY_BOOTS.get());
        if (ah && ac && al && ab && !tag.getBoolean("has_advanced_armor_adv")) {
            PlayerSealData.grantAdvancement(sp, "craft_advanced_armor", "advanced_armor_trigger");
            tag.putBoolean("has_advanced_armor_adv", true);
        }

    }

    @SubscribeEvent
    public void onDimensionChange(PlayerEvent.PlayerChangedDimensionEvent event) {
        if (event.getEntity().level().isClientSide()) return;
        if (event.getEntity() instanceof ServerPlayer sp) {
            String dimPath = sp.level().dimension().location().getPath();
            if (dimPath.equals("heaven_world")) {
                PlayerSealData.grantAdvancement(sp, "enter_heaven", "enter_heaven_trigger");
            }
        }
    }



    @SubscribeEvent
    public void worldTick(TickEvent.LevelTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        var level = event.level;
        if (level.isClientSide()) return;
        WorldPollutionData pollutionData = WorldPollutionData.get(level);
        if (pollutionData == null) return;
        if (level.dimension() == Level.OVERWORLD) {
            PollutionTier tier = pollutionData.getPollutionTier();
            if (level.getGameTime() % 20 == 0) {
                for (Player player : level.players()) {
                    PacketHandler.sendToPlayer((ServerPlayer) player, new PollutionTierSyncPacket(tier));
                }
            }
            triggerGlobalPollutionEffect(level, tier);
            spawnPollutionMob(level, tier);
        }
    }

    @SuppressWarnings("removal")
    public void clientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            net.minecraft.client.renderer.ItemBlockRenderTypes.setRenderLayer(ModBlocks.HEAVEN_PORTAL.get(), net.minecraft.client.renderer.RenderType.cutoutMipped());
            MinecraftForge.EVENT_BUS.register(new com.Woshi68.TianjingFumie.client.ClientOverlayEvents());
            MinecraftForge.EVENT_BUS.register(new com.Woshi68.TianjingFumie.client.BossHudRender());
        });
    }

    private void triggerGlobalPollutionEffect(Level level, PollutionTier tier) {
        RandomSource rand = RandomSource.create();
        DamageSources damageSources = level.damageSources();
        for (Player player : level.players()) {
            if (tier == PollutionTier.LIGHT) {
                if (level.getGameTime() % 400 == 0) {
                    player.playSound(SoundEvents.AMBIENT_CAVE.value(), 0.7F, 0.7F);
                }
            }
            if (tier == PollutionTier.MEDIUM) {
                if (level.getGameTime() % 1200 == 0) {
                    player.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 200, 0, false, false));
                }
            }
            if (tier == PollutionTier.DISASTER) {
                if (level.getGameTime() % 40 == 0) {
                    player.hurt(damageSources.magic(), 0.08F);
                }
            }
        }
    }

    private void spawnPollutionMob(Level level, PollutionTier tier) {
        int interval;
        int localCap;
        switch (tier) {
            case MEDIUM -> {
                interval = 1200;
                localCap = 2;
            }
            case HEAVY -> {
                interval = 800;
                localCap = 4;
            }
            case DISASTER -> {
                interval = 600;
                localCap = 6;
            }
            default -> {
                return;
            }
        }

        if (level.getGameTime() % interval != 0) {
            return;
        }

        var eligiblePlayers = level.players().stream()
                .filter(player -> player.isAlive() && !player.isSpectator())
                .filter(player -> level.getEntitiesOfClass(Mob.class,
                        player.getBoundingBox().inflate(48.0D),
                        mob -> mob.isAlive() && mob.getTags().contains("tianjing_minion")).size() < localCap)
                .toList();
        if (eligiblePlayers.isEmpty()) {
            return;
        }

        Player player = eligiblePlayers.get(level.random.nextInt(eligiblePlayers.size()));
        int x = player.blockPosition().getX() + level.random.nextInt(17) - 8;
        int z = player.blockPosition().getZ() + level.random.nextInt(17) - 8;
        int y = level.getHeight(Heightmap.Types.MOTION_BLOCKING, x, z);

        Mob summoned = switch (tier) {
            case MEDIUM -> ModEntities.POLLUTER.get().create(level);
            case HEAVY -> ModEntities.TURID_SPIRIT.get().create(level);
            case DISASTER -> level.random.nextBoolean()
                    ? ModEntities.PROTECTOR.get().create(level)
                    : ModEntities.POLLUTER.get().create(level);
            default -> null;
        };
        if (summoned == null) {
            return;
        }

        summoned.moveTo(x + 0.5D, y, z + 0.5D, level.random.nextFloat() * 360.0F, 0.0F);
        level.addFreshEntity(summoned);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        event.enqueueWork(ModPotions::registerBrewingRecipes);
        LOGGER.info("HELLO FROM COMMON SETUP");
        if (Config.logDirtBlock)
            LOGGER.info("DIRT BLOCK >> {}", ForgeRegistries.BLOCKS.getKey(Blocks.DIRT));
        LOGGER.info(Config.magicNumberIntroduction + Config.magicNumber);
        Config.items.forEach((item) -> LOGGER.info("ITEM >> {}", item.toString()));
    }
}
