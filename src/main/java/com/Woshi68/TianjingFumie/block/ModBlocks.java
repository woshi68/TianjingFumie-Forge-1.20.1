package com.Woshi68.TianjingFumie.block;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import com.Woshi68.TianjingFumie.block.custom.*;
import com.Woshi68.TianjingFumie.item.ModItems;
import com.Woshi68.TianjingFumie.worldgen.tree.CorruptHolyTreeGrower;
import com.Woshi68.TianjingFumie.worldgen.tree.HolyTreeGrower;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.function.Supplier;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.state.BlockState;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, TianjingFumieMod.MOD_ID);

    public static final RegistryObject<Block> CLOUD =
            registerBlock("cloud_block", () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.SNOW)
                    .noLootTable()
                    .requiresCorrectToolForDrops()
                    .strength(0.5F,0.5F)
                    .sound(SoundType.SNOW)){
                public boolean isFaceSturdy(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return direction == Direction.UP;
                }
                public boolean canSustainPlant(BlockState state, BlockGetter level, BlockPos pos, Direction direction, Block plant) {
                    return plant instanceof SaplingBlock;
                }
            });

    public static final RegistryObject<Block> CORRUPT_CLOUD_BLOCK =
            registerBlock("corrupt_cloud_block", () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLUE)
                    .requiresCorrectToolForDrops()
                    .strength(0.5F,0.5F)
                    .sound(SoundType.SNOW)
                    .noLootTable()));

    public static final RegistryObject<Block> HOLY_LEAVES =
            registerBlock("holy_leaves", () -> new ModLeavesBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LEAVES)));

    public static final RegistryObject<Block> HOLY_LOG =
            registerBlock("holy_log", () -> new ModRotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LOG)));

    public static final RegistryObject<Block> HOLY_SAPLING =
            registerBlock("holy_sapling", () -> new SaplingBlock(new HolyTreeGrower(),BlockBehaviour.Properties.copy(Blocks.OAK_SAPLING)));

    public static final RegistryObject<Block> HOLY_PLANKS =
            registerBlock("holy_planks", () -> new ModPlanksBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS)));

    public static final RegistryObject<Block> CORRUPT_HOLY_LOG =
            registerBlock("corrupt_holy_log", () -> new ModRotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LOG)));

    public static final RegistryObject<Block> CORRUPT_HOLY_LEAVES =
            registerBlock("corrupt_holy_leaves", () -> new ModLeavesBlock(Block.Properties.copy(Blocks.OAK_LEAVES)));

    public static final RegistryObject<Block> CORRUPT_HOLY_SAPLING =
            registerBlock("corrupt_holy_sapling", () -> new SaplingBlock(new CorruptHolyTreeGrower(),BlockBehaviour.Properties.copy(Blocks.OAK_SAPLING)));

    public static final RegistryObject<Block> CORRUPT_HOLY_PLANKS =
            registerBlock("corrupt_holy_planks", () -> new ModPlanksBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS)));

    public static final RegistryObject<Block> CORRUPT_DIRT =
            registerBlock("corrupt_dirt", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PURPLE).strength(0.5F,3F)));
    public static final RegistryObject<Block> HEAVEN_REALM_FRAGMENT_ORE =
            registerBlock("heaven_realm_fragment_ore", () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(5.0F, 3.0F)));

    public static final RegistryObject<Block> HEAVEN_PORTAL =
            BLOCKS.register("heaven_portal", () -> new HeavenPortalBlock(BlockBehaviour.Properties.of()
                    .noOcclusion()
                    .lightLevel(state -> 12)
                    .destroyTime(-1)
                    .sound(SoundType.GLASS)
                    .noLootTable()));

    public static final RegistryObject<Block> PORTAL_BASE_OFF =
            registerBlock("portal_base_off", () -> new PortalBaseOffBlock(Block.Properties.of()
                    .strength(2.5F)
                    .noOcclusion()
                    .lightLevel(state -> 6)));

    public static final RegistryObject<Block> PORTAL_BASE_ON =
            registerBlock("portal_base_on", () -> new PortalBaseOnBlock(Block.Properties.of()
                    .strength(-1.0F, 3600000F)
                    .noOcclusion()
                    .lightLevel(state -> 10)
                    .noLootTable()));

    public static final RegistryObject<Block> HEAVEN_ALTAR =
            registerBlock("heaven_altar", () -> new HeavenAltarBlock(Block.Properties.of()
                    .strength(2.0F)
                    .requiresCorrectToolForDrops()));

    public static final RegistryObject<Block> PRIEST_RITUAL =
            registerBlock("priest_ritual", () -> new PriestRitualBlock(Block.Properties.of()
                    .strength(8.0F, 1200.0F)
                    .requiresCorrectToolForDrops()
                    .noLootTable()));

    public static final RegistryObject<Block> POLLUTION_CORE =
            registerBlock("pollution_core",()->new RadiationCoreBlock(BlockBehaviour.Properties.of().strength(2F,2F)));

    public static final RegistryObject<RadiationPollutionSourceBlock> RADIATION_POLLUTION_SOURCE =
            registerBlock("radiation_pollution_source",
                    () -> new RadiationPollutionSourceBlock(Block.Properties.of().strength(4.0F))
            );

    public static final RegistryObject<Block> RITE_VAULT = BLOCKS.register("rite_vault",
            () -> new RiteVaultBlock(Block.Properties.of()
                    .strength(-1F, 999F)
                    .requiresCorrectToolForDrops()
                    .noLootTable()));
    static {
        ModItems.ITEMS.register("rite_vault", () -> new BlockItem(RITE_VAULT.get(), new Item.Properties()));
    }


    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> blockSupplier) {
        RegistryObject<T> blockReg = BLOCKS.register(name, blockSupplier);


        ModItems.ITEMS.register(name, () -> new BlockItem(blockReg.get(), new Item.Properties()) {
            @Override
            public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltips, TooltipFlag flag) {
                super.appendHoverText(stack, level, tooltips, flag);
                if (blockReg == PORTAL_BASE_OFF) {
                    tooltips.add(Component.translatable("tooltip.tianjingfumie_mod.portal_base.1").withStyle(ChatFormatting.GRAY));
                    tooltips.add(Component.translatable("tooltip.tianjingfumie_mod.portal_base.2").withStyle(ChatFormatting.GRAY));
                }
            }
        });

        return blockReg;
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
