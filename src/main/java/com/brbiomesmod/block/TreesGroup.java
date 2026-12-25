package com.brbiomesmod.block;

import com.brbiomesmod.BrazillianBiomesMod;
import com.brbiomesmod.block.Custom.Cactuses.MandacaruCactusBlock;
import com.brbiomesmod.block.Custom.Cactuses.MandacaruCactusFloweringBlock;
import com.brbiomesmod.block.Custom.Fruiting.AcaiBunchBlock;
import com.brbiomesmod.block.Custom.Fruiting.BuritiBunchBlock;
import com.brbiomesmod.block.Custom.Fruiting.MandacaruFruit;
import com.brbiomesmod.block.Custom.Fruiting.PindoBunchBlock;
import com.brbiomesmod.block.Custom.Leaves.*;
import com.brbiomesmod.block.Custom.Log.*;
import com.brbiomesmod.block.Custom.Saplings.*;
import com.brbiomesmod.item.ModItemGroup;
import com.brbiomesmod.item.ModItems;
import com.caiocesarmods.caiocesarbiomes.block.TreeBlocks;
import com.caiocesarmods.caioclimates.Climate.HardinessZones.HardinessZones;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeat;
import com.caiocesarmods.caioclimates.block.ModBlocks;
import com.caiocesarmods.caioclimates.block.SeasonalLeaves.TropicalSubtropicalDeciduousBranches;
import com.caiocesarmods.caioclimates.block.SeasonalLeaves.TropicalSubtropicalDeciduousLeaves;
import net.minecraft.block.*;
import net.minecraft.block.material.Material;
import net.minecraft.block.material.MaterialColor;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraftforge.common.ToolType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class TreesGroup {
    public static List<Block> blocksList = new ArrayList<>();

    public static final DeferredRegister<Block> BLOCKS
            = DeferredRegister.create(ForgeRegistries.BLOCKS, BrazillianBiomesMod.MOD_ID);



    /// Cactuses
    //Mandacaru
    public static final RegistryObject<Block> MANDACARU_CACTUS = registerBlock("mandacaru_cactus",
            () -> new MandacaruCactusBlock(AbstractBlock.Properties.create(Material.PLANTS, MaterialColor.PURPLE)
                    .hardnessAndResistance(0.4F).sound(SoundType.WOOD).notSolid()));
    public static final RegistryObject<Block> MANDACARU_CACTUS_FLOWERING = registerBlock("mandacaru_cactus_flowering",
            () -> new MandacaruCactusFloweringBlock((MandacaruCactusBlock)MANDACARU_CACTUS.get(),
                    AbstractBlock.Properties.create(Material.PLANTS, MaterialColor.PURPLE).tickRandomly().hardnessAndResistance(0.4F)
                            .sound(SoundType.WOOD).notSolid()));
    public static final RegistryObject<Block> MANDACARU_FRUIT = registerBlock("mandacaru_fruit",
            MandacaruFruit::new);

    /// Cashew
    public static final RegistryObject<Block> CASHEW_LEAVES = registerBlock("cashew_leaves",
            () -> new CashewLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.CASHEW_FRUITING_LEAVES));
    public static final RegistryObject<Block> CASHEW_FRUITING_LEAVES = registerBlock("cashew_fruiting_leaves",
            () -> new CashewFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.CASHEW_LEAVES));
    public static final RegistryObject<Block> CASHEW_SAPLING = registerBlock("cashew_sapling",
            CashewSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_CASHEW_SAPLING = BLOCKS.register("potted_cashew_sapling",
            () -> new FlowerPotBlock(TreesGroup.CASHEW_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));


    /// Silk Floss
    //White Silk Floss
    public static final RegistryObject<Block> WHITE_SILK_FLOSS_LEAVES = registerBlock("silk_floss_white_leaves",
            () -> new WhiteSilkFlossLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.WHITE_SILK_FLOSS_BRANCHES));
    public static final RegistryObject<Block> WHITE_SILK_FLOSS_BRANCHES = registerBlock("silk_floss_white_branches",
            () -> new WhiteSilkFlossDriedBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.WHITE_SILK_FLOSS_FLOWERING_LEAVES));
    public static final RegistryObject<Block> WHITE_SILK_FLOSS_FLOWERING_LEAVES = registerBlock("silk_floss_white_flowering_leaves",
            () -> new WhiteSilkFlossFloweringLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.WHITE_SILK_FLOSS_FRUITING_LEAVES));
    public static final RegistryObject<Block> WHITE_SILK_FLOSS_FRUITING_LEAVES = registerBlock("silk_floss_white_fruiting_leaves",
            () -> new WhiteSilkFlossFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.WHITE_SILK_FLOSS_LEAVES));
    public static final RegistryObject<Block> WHITE_SILK_FLOSS_SAPLING = registerBlock("silk_floss_white_sapling",
            WhiteSilkFlossSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_WHITE_SILK_FLOSS_SAPLING = BLOCKS.register("potted_silk_floss_white_sapling",
            () -> new FlowerPotBlock(TreesGroup.WHITE_SILK_FLOSS_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance()));
    //Pink Silk Floss
    public static final RegistryObject<Block> PINK_SILK_FLOSS_LEAVES = registerBlock("silk_floss_pink_leaves",
            () -> new PinkSilkFlossLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE)));
    public static final RegistryObject<Block> PINK_SILK_FLOSS_FLOWERING_LEAVES = registerBlock("silk_floss_pink_flowering_leaves",
            () -> new PinkSilkFlossFloweringLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE)));
    public static final RegistryObject<Block> PINK_SILK_FLOSS_FRUITING_LEAVES = registerBlock("silk_floss_pink_fruiting_leaves",
            () -> new PinkSilkFlossFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE)));
    public static final RegistryObject<Block> PINK_SILK_FLOSS_BRANCHES = registerBlock("silk_floss_pink_branches",
            () -> new PinkSilkFlossDriedBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE)));
    public static final RegistryObject<Block> PINK_SILK_FLOSS_SAPLING = registerBlock("silk_floss_pink_sapling",
            PinkSilkFlossSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_PINK_SILK_FLOSS_SAPLING = BLOCKS.register("potted_silk_floss_pink_sapling",
            () -> new FlowerPotBlock(TreesGroup.PINK_SILK_FLOSS_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance()));


    /// Kapok
    public static final RegistryObject<Block> KAPOK_LEAVES = registerBlock("kapok_leaves",
            () -> new KapokLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE)));
    public static final RegistryObject<Block> KAPOK_FRUITING_LEAVES = registerBlock("kapok_fruiting_leaves",
            () -> new KapokFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.KAPOK_BRANCHES));
    public static final RegistryObject<Block> KAPOK_BRANCHES = registerBlock("kapok_branches",
            () -> new KapokDriedBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.KAPOK_LEAVES));
    public static final RegistryObject<Block> KAPOK_SAPLING = registerBlock("kapok_sapling",
            KapokSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_KAPOK_SAPLING = BLOCKS.register("potted_kapok_sapling",
            () -> new FlowerPotBlock(TreesGroup.KAPOK_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));


    /// Pink Peroba
    public static final RegistryObject<Block> PINK_PEROBA_LEAVES = registerBlock("pink_peroba_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> PINK_PEROBA_SAPLING = registerBlock("pink_peroba_sapling",
            PinkPerobaSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_PINK_PEROBA_SAPLING = BLOCKS.register("potted_pink_peroba_sapling",
            () -> new FlowerPotBlock(TreesGroup.PINK_PEROBA_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));


    /// Jequitiba
    public static final RegistryObject<Block> WHITE_JEQUITIBA_LEAVES = registerBlock("white_jequitiba_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> WHITE_JEQUITIBA_SAPLING = registerBlock("white_jequitiba_sapling",
            JequitibaSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_WHITE_JEQUITIBA_SAPLING = BLOCKS.register("potted_white_jequitiba_sapling",
            () -> new FlowerPotBlock(TreesGroup.WHITE_JEQUITIBA_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    public static final RegistryObject<Block> PINK_JEQUITIBA_LEAVES = registerBlock("pink_jequitiba_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> PINK_JEQUITIBA_SAPLING = registerBlock("pink_jequitiba_sapling",
            JequitibaSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_PINK_JEQUITIBA_SAPLING = BLOCKS.register("potted_pink_jequitiba_sapling",
            () -> new FlowerPotBlock(TreesGroup.PINK_JEQUITIBA_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));


    /// Ipe
    //Yellow
    public static final RegistryObject<Block> YELLOW_IPE_LEAVES = registerBlock("yellow_ipe_leaves",
            () -> new YellowIpeLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.YELLOW_IPE_BRANCHES));
    public static final RegistryObject<Block> YELLOW_IPE_BRANCHES = registerBlock("yellow_ipe_branches",
            () -> new YellowIpeFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE)));
    public static final RegistryObject<Block> YELLOW_IPE_BLOSSOM = registerBlock("yellow_ipe_blossom",
            () -> new YellowIpeBlossom(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.YELLOW_IPE_LEAVES));
    public static final RegistryObject<Block> YELLOW_IPE_SAPLING = registerBlock("yellow_ipe_sapling",
            YellowIpeSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_YELLOW_IPE_SAPLING = BLOCKS.register("potted_yellow_ipe_sapling",
            () -> new FlowerPotBlock(TreesGroup.YELLOW_IPE_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));
    //Highland Yellow
    public static final RegistryObject<Block> HIGHLAND_YELLOW_IPE_LEAVES = registerBlock("highland_yellow_ipe_leaves",
            () -> new YellowIpeLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.HIGHLAND_YELLOW_IPE_BRANCHES));
    public static final RegistryObject<Block> HIGHLAND_YELLOW_IPE_BRANCHES = registerBlock("highland_yellow_ipe_branches",
            () -> new YellowIpeFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE)));
    public static final RegistryObject<Block> HIGHLAND_YELLOW_IPE_BLOSSOM = registerBlock("highland_yellow_ipe_blossom",
            () -> new YellowIpeBlossom(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.HIGHLAND_YELLOW_IPE_LEAVES));
    //Purple
    public static final RegistryObject<Block> PURPLE_IPE_LEAVES = registerBlock("purple_ipe_leaves",
            () -> new PurpleIpeLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.PURPLE_IPE_FALL_LEAVES));
    public static final RegistryObject<Block> PURPLE_IPE_FALL_LEAVES = registerBlock("purple_ipe_fall_leaves",
            () -> new PurpleIpeFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE)));
    public static final RegistryObject<Block> PURPLE_IPE_BLOSSOM = registerBlock("purple_ipe_blossom",
            () -> new PurpleIpeBlossom(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.PURPLE_IPE_BRANCHES));
    public static final RegistryObject<Block> PURPLE_IPE_BRANCHES = registerBlock("purple_ipe_branches",
            () -> new PurpleIpeFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE)));
    public static final RegistryObject<Block> PURPLE_IPE_SAPLING = registerBlock("purple_ipe_sapling",
            PurpleIpeSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_PURPLE_IPE_SAPLING = BLOCKS.register("potted_purple_ipe_sapling",
            () -> new FlowerPotBlock(TreesGroup.PURPLE_IPE_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));
    //Apricot
    public static final RegistryObject<Block> APRICOT_IPE_LEAVES = registerBlock("apricot_ipe_leaves",
            () -> new ApricotIpeLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.APRICOT_IPE_BRANCHES));
    public static final RegistryObject<Block> APRICOT_IPE_BRANCHES = registerBlock("apricot_ipe_branches",
            () -> new ApricotIpeFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE)));
    public static final RegistryObject<Block> APRICOT_IPE_BLOSSOM = registerBlock("apricot_ipe_blossom",
            () -> new ApricotIpeBlossom(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.APRICOT_IPE_LEAVES));
    public static final RegistryObject<Block> APRICOT_IPE_SAPLING = registerBlock("apricot_ipe_sapling",
            ApricotIpeSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_APRICOT_IPE_SAPLING = BLOCKS.register("potted_apricot_ipe_sapling",
            () -> new FlowerPotBlock(TreesGroup.APRICOT_IPE_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));
    //Pink
    public static final RegistryObject<Block> PINK_IPE_LEAVES = registerBlock("pink_ipe_leaves",
            () -> new PinkIpeLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.PINK_IPE_BRANCHES));
    public static final RegistryObject<Block> PINK_IPE_BRANCHES = registerBlock("pink_ipe_branches",
            () -> new PinkIpeFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE)));
    public static final RegistryObject<Block> PINK_IPE_BLOSSOM = registerBlock("pink_ipe_blossom",
            () -> new PinkIpeBlossom(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.PINK_IPE_LEAVES));
    public static final RegistryObject<Block> PINK_IPE_SAPLING = registerBlock("pink_ipe_sapling",
            PinkIpeSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_PINK_IPE_SAPLING = BLOCKS.register("potted_pink_ipe_sapling",
            () -> new FlowerPotBlock(TreesGroup.PINK_IPE_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));
    //White
    public static final RegistryObject<Block> WHITE_IPE_LEAVES = registerBlock("white_ipe_leaves",
            () -> new WhiteIpeLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.WHITE_IPE_BRANCHES));
    public static final RegistryObject<Block> WHITE_IPE_BRANCHES = registerBlock("white_ipe_branches",
            () -> new WhiteIpeFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE)));
    public static final RegistryObject<Block> WHITE_IPE_BLOSSOM = registerBlock("white_ipe_blossom",
            () -> new WhiteIpeBlossom(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.WHITE_IPE_LEAVES));
    public static final RegistryObject<Block> WHITE_IPE_SAPLING = registerBlock("white_ipe_sapling",
            WhiteIpeSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_WHITE_IPE_SAPLING = BLOCKS.register("potted_white_ipe_sapling",
            () -> new FlowerPotBlock(TreesGroup.WHITE_IPE_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));


    /// Manaca da Serra
    public static final RegistryObject<Block> MANACA_DA_SERRA_LEAVES = registerBlock("manaca_da_serra_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> MANACA_DA_SERRA_SAPLING = registerBlock("manaca_da_serra_sapling",
            ManacaSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_MANACA_DA_SERRA_SAPLING = BLOCKS.register("potted_manaca_da_serra_sapling",
            () -> new FlowerPotBlock(TreesGroup.MANACA_DA_SERRA_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));


    /// Catingueira
    public static final RegistryObject<Block> CATINGUEIRA_LEAVES = registerBlock("catingueira_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> CATINGUEIRA_SAPLING = registerBlock("catingueira_sapling",
            ManacaSapling::new);


    /// Brazillian Rosewood
    public static final RegistryObject<Block> BRAZILLIAN_ROSEWOOD_LEAVES = registerBlock("brazillian_rosewood_leaves",
            () -> new BrazillianRosewoodLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.BRAZILLIAN_ROSEWOOD_BRANCHES));
    public static final RegistryObject<Block> BRAZILLIAN_ROSEWOOD_BRANCHES = registerBlock("brazillian_rosewood_branches",
            () -> new BrazillianRosewoodDriedBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.BRAZILLIAN_ROSEWOOD_BLOSSOM));
    public static final RegistryObject<Block> BRAZILLIAN_ROSEWOOD_BLOSSOM = registerBlock("brazillian_rosewood_flowering_leaves",
            () -> new BrazillianRosewoodBlossom(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.BRAZILLIAN_ROSEWOOD_FRUITING_LEAVES));
    public static final RegistryObject<Block> BRAZILLIAN_ROSEWOOD_FRUITING_LEAVES = registerBlock("brazillian_rosewood_fruiting_leaves",
            () -> new BrazillianRosewoodFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.BRAZILLIAN_ROSEWOOD_LEAVES));
    public static final RegistryObject<Block> BRAZILLIAN_ROSEWOOD_SAPLING = registerBlock("brazillian_rosewood_sapling",
            BrazillianRosewoodSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_BRAZILLIAN_ROSEWOOD_SAPLING = BLOCKS.register("potted_brazillian_rosewood_sapling",
            () -> new FlowerPotBlock(TreesGroup.BRAZILLIAN_ROSEWOOD_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));


    /// Cecropia
    public static final RegistryObject<Block> CECROPIA_SILVER_LEAVES = registerBlock("cecropia_silver_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> CECROPIA_SILVER_SAPLING = registerBlock("cecropia_silver_sapling",
            SilverCecropiaSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_CECROPIA_SILVER_SAPLING = BLOCKS.register("potted_cecropia_silver_sapling",
            () -> new FlowerPotBlock(TreesGroup.CECROPIA_SILVER_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));
    public static final RegistryObject<Block> CECROPIA_LEAVES = registerBlock("cecropia_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> CECROPIA_SAPLING = registerBlock("cecropia_sapling",
            CecropiaSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_CECROPIA_SAPLING = BLOCKS.register("potted_cecropia_sapling",
            () -> new FlowerPotBlock(TreesGroup.CECROPIA_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));


    /// Imbuia
    public static final RegistryObject<Block> IMBUIA_LEAVES = registerBlock("imbuia_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> IMBUIA_SAPLING = registerBlock("imbuia_sapling",
            ImbuiaSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_IMBUIA_SAPLING = BLOCKS.register("potted_imbuia_sapling",
            () -> new FlowerPotBlock(TreesGroup.IMBUIA_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));


    public static final RegistryObject<Block> YERBA_MATE_LEAVES = registerBlock("yerba_mate_leaves",
            YerbaMateLeaves::new);
    public static final RegistryObject<Block> YERBA_MATE_SAPLING = registerBlock("yerba_mate_sapling",
            YerbaMateSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_YERBA_MATE_SAPLING = BLOCKS.register("potted_yerba_mate_sapling",
            () -> new FlowerPotBlock(TreesGroup.YERBA_MATE_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));



    public static final RegistryObject<Block> CARNAUBA_LEAVES = registerBlock("carnauba_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> CARNAUBA_SAPLING = registerBlock("carnauba_sapling",
            CarnaubaSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_CARNAUBA_SAPLING = BLOCKS.register("potted_carnauba_sapling",
            () -> new FlowerPotBlock(TreesGroup.CARNAUBA_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance()));



    public static final RegistryObject<Block> UMBU_LEAVES = registerBlock("umbu_leaves",
            () -> new UmbuLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE)));
    public static final RegistryObject<Block> UMBU_BRANCHES = registerBlock("umbu_branches",
            () -> new UmbuDriedBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.UMBU_BLOSSOM));
    public static final RegistryObject<Block> UMBU_BLOSSOM = registerBlock("umbu_blossom",
            () -> new UmbuDriedBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.UMBU_FRUITING_LEAVES));
    public static final RegistryObject<Block> UMBU_FRUITING_LEAVES = registerBlock("umbu_fruiting_leaves",
            () -> new UmbuFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.UMBU_LEAVES));
    public static final RegistryObject<Block> UMBU_SAPLING = registerBlock("umbu_sapling",
            UmbuSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_UMBU_SAPLING = BLOCKS.register("potted_umbu_sapling",
            () -> new FlowerPotBlock(TreesGroup.UMBU_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance()));



    public static final RegistryObject<Block> XAXIM_LEAVES = registerBlock("xaxim_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> XAXIM_SAPLING = registerBlock("xaxim_sapling",
            XaximSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_XAXIM_SAPLING = BLOCKS.register("potted_xaxim_sapling",
            () -> new FlowerPotBlock(TreesGroup.XAXIM_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance()));



    public static final RegistryObject<Block> SAPUCAIA_LEAVES = registerBlock("sapucaia_leaves",
            () -> new SapucaiaLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE)));
    public static final RegistryObject<Block> SAPUCAIA_BRANCHES = registerBlock("sapucaia_branches",
            () -> new SapucaiaDriedBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.SAPUCAIA_FLOWERING_LEAVES));
    public static final RegistryObject<Block> SAPUCAIA_FLOWERING_LEAVES = registerBlock("sapucaia_flowering_leaves",
            () -> new SapucaiaFloweringLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.SAPUCAIA_LEAVES));
    public static final RegistryObject<Block> SAPUCAIA_FRUITING_LEAVES = registerBlock("sapucaia_fruiting_leaves",
            () -> new SapucaiaFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE)));
    public static final RegistryObject<Block> SAPUCAIA_SAPLING = registerBlock("sapucaia_sapling",
            SapucaiaSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_SAPUCAIA_SAPLING = BLOCKS.register("potted_sapucaia_sapling",
            () -> new FlowerPotBlock(TreesGroup.SAPUCAIA_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));








    public static final RegistryObject<Block> QUEEN_PALM_LEAVES = registerBlock("queen_palm_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> QUEEN_PALM_SAPLING = registerBlock("queen_palm_sapling",
            QueenPalmSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_QUEEN_PALM_SAPLING = BLOCKS.register("potted_queen_palm_sapling",
            () -> new FlowerPotBlock(TreesGroup.QUEEN_PALM_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));


    public static final RegistryObject<Block> COCOA_LEAVES = registerBlock("cocoa_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> COCOA_SAPLING = registerBlock("cocoa_sapling",
            CocoaSapling::new);


    public static final RegistryObject<Block> JABUTICABA_LEAVES = registerBlock("jabuticaba_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> JABUTICABA_SAPLING = registerBlock("jabuticaba_sapling",
            JabuticabaSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_JABUTICABA_SAPLING = BLOCKS.register("potted_jabuticaba_sapling",
            () -> new FlowerPotBlock(TreesGroup.JABUTICABA_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));



    public static final RegistryObject<Block> BRAZILWOOD_LEAVES = registerBlock("brazilwood_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> BRAZILWOOD_SAPLING = registerBlock("brazilwood_sapling",
            BrazilwoodSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_BRAZILWOOD_SAPLING = BLOCKS.register("potted_brazilwood_sapling",
            () -> new FlowerPotBlock(TreesGroup.BRAZILWOOD_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));



    public static final RegistryObject<Block> ACAI_LEAVES = registerBlock("acai_leaves",
            () -> new AcaiLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2f).tickRandomly()
                    .notSolid().sound(SoundType.PLANT)));
    public static final RegistryObject<Block> ACAI_SAPLING = registerBlock("acai_sapling",
            AcaiSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_ACAI_SAPLING = BLOCKS.register("potted_acai_sapling",
            () -> new FlowerPotBlock(TreesGroup.ACAI_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance()));
    public static final RegistryObject<Block> JUSSARA_LEAVES = registerBlock("jussara_leaves",
            () -> new AcaiLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2f).tickRandomly()
                    .notSolid().sound(SoundType.PLANT)));
    public static final RegistryObject<Block> JUSSARA_SAPLING = registerBlock("jussara_sapling",
            JussaraSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_JUSSARA_SAPLING = BLOCKS.register("potted_jussara_sapling",
            () -> new FlowerPotBlock(TreesGroup.JUSSARA_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance()));
    public static final RegistryObject<Block> ACAI_BUNCH = registerBlock("acai_bunch",
            AcaiBunchBlock::new);



    public static final RegistryObject<Block> BLACK_SUCUPIRA_LEAVES = registerBlock("black_sucupira_leaves",
            () -> new BlackSucupiraLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.BLACK_SUCUPIRA_BLOSSOM));
    public static final RegistryObject<Block> BLACK_SUCUPIRA_BLOSSOM = registerBlock("black_sucupira_blossom",
            () -> new BlackSucupiraBlossom(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.BLACK_SUCUPIRA_FRUITING_LEAVES));
    public static final RegistryObject<Block> BLACK_SUCUPIRA_FRUITING_LEAVES = registerBlock("black_sucupira_fruiting_leaves",
            () -> new BlackSucupiraFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.BLACK_SUCUPIRA_LEAVES));
    public static final RegistryObject<Block> BLACK_SUCUPIRA_SAPLING = registerBlock("black_sucupira_sapling",
            BlackSucupiraSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_BLACK_SUCUPIRA_SAPLING = BLOCKS.register("potted_black_sucupira_sapling",
            () -> new FlowerPotBlock(TreesGroup.BLACK_SUCUPIRA_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance()));



    public static final RegistryObject<Block> WOLF_APPLE_LEAVES = registerBlock("wolf_apple_leaves",
            () -> new WolfAppleLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE)));
    public static final RegistryObject<Block> WOLF_APPLE_FLOWERING_LEAVES = registerBlock("wolf_apple_flowering_leaves",
            () -> new WolfAppleFloweringLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE)));
    public static final RegistryObject<Block> WOLF_APPLE_FRUITING_LEAVES = registerBlock("wolf_apple_fruiting_leaves",
            () -> new WolfAppleFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE)));
    public static final RegistryObject<Block> WOLF_APPLE_BRANCHES = registerBlock("wolf_apple_branches",
            () -> new WolfAppleDriedBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE)));
    public static final RegistryObject<Block> WOLF_APPLE_FLOWERING_BRANCHES = registerBlock("wolf_apple_flowering_branches",
            () -> new WolfAppleFloweringDriedBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE)));
    public static final RegistryObject<Block> WOLF_APPLE_FRUITING_BRANCHES = registerBlock("wolf_apple_fruiting_branches",
            () -> new WolfAppleFruitingDriedBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE)));
    public static final RegistryObject<Block> WOLF_APPLE_SAPLING = registerBlock("wolf_apple_sapling",
            WolfAppleSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_WOLF_APPLE_SAPLING = BLOCKS.register("potted_wolf_apple_sapling",
            () -> new FlowerPotBlock(TreesGroup.WOLF_APPLE_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance()));



    public static final RegistryObject<Block> BLACK_JUREMA_LEAVES = registerBlock("black_jurema_leaves",
            () -> new BlackJuremaLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.BLACK_JUREMA_BRANCHES));
    public static final RegistryObject<Block> BLACK_JUREMA_BRANCHES = registerBlock("black_jurema_branches",
            () -> new BlackJuremaDriedBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.BLACK_JUREMA_LEAVES));
    public static final RegistryObject<Block> BLACK_JUREMA_SAPLING = registerBlock("black_jurema_sapling",
            BlackJuremaSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_BLACK_JUREMA_SAPLING = BLOCKS.register("potted_black_jurema_sapling",
            () -> new FlowerPotBlock(TreesGroup.BLACK_JUREMA_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance()));



    public static final RegistryObject<Block> ALGARROBILLO_LEAVES = registerBlock("algarrobillo_leaves",
            () -> new TropicalSubtropicalDeciduousLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    TreesGroup.ALGARROBILLO_BRANCHES,
                    ModBlocks.SCORCHED_SMALL_BROAD_LEAVES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 9));
    public static final RegistryObject<Block> ALGARROBILLO_BRANCHES = registerBlock("algarrobillo_branches",
            () -> new TropicalSubtropicalDeciduousBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    TreesGroup.ALGARROBILLO_LEAVES,
                    ModBlocks.DEAD_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 9));
    public static final RegistryObject<Block> ALGARROBILLO_SAPLING = registerBlock("algarrobillo_sapling",
            AlgarrobilloSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_ALGARROBILLO_SAPLING = BLOCKS.register("potted_algarrobillo_sapling",
            () -> new FlowerPotBlock(TreesGroup.ALGARROBILLO_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));



    public static final RegistryObject<Block> CAVEN_THORN_LEAVES = registerBlock("caven_thorn_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> CAVEN_THORN_SAPLING = registerBlock("caven_thorn_sapling",
            CavenThornSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_CAVEN_THORN_SAPLING = BLOCKS.register("potted_caven_thorn_sapling",
            () -> new FlowerPotBlock(TreesGroup.CAVEN_THORN_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));



    public static final RegistryObject<Block> BABASSU_LEAVES = registerBlock("babassu_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> BABASSU_SAPLING = registerBlock("babassu_sapling",
            BabassuSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_BABASSU_SAPLING = BLOCKS.register("potted_babassu_sapling",
            () -> new FlowerPotBlock(TreesGroup.BABASSU_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));



    public static final RegistryObject<Block> COCKSPUR_CORAL_LEAVES = registerBlock("cockspur_coral_leaves",
            () -> new CockspurCoralLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.COCKSPUR_CORAL_BRANCHES));
    public static final RegistryObject<Block> COCKSPUR_CORAL_BRANCHES = registerBlock("cockspur_coral_branches",
            () -> new CockspurCoralWinterBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.COCKSPUR_CORAL_LEAVES));
    public static final RegistryObject<Block> COCKSPUR_CORAL_SAPLING = registerBlock("cockspur_coral_sapling",
            CockspurCoralSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_COCKSPUR_CORAL_SAPLING = BLOCKS.register("potted_cockspur_coral_sapling",
            () -> new FlowerPotBlock(TreesGroup.COCKSPUR_CORAL_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));


    public static final RegistryObject<Block> SCHINUS_LOG = registerBlock("schinus_log",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_SCHINUS_LOG = registerBlock("stripped_schinus_log",
            ModLogs::new);

    public static final RegistryObject<Block> BRAZILLIAN_PEPPER_LEAVES = registerBlock("brazillian_pepper_leaves",
            () -> new BrazillianPepperLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.BRAZILLIAN_PEPPER_FRUITING_LEAVES));
    public static final RegistryObject<Block> BRAZILLIAN_PEPPER_FRUITING_LEAVES = registerBlock("brazillian_pepper_fruiting_leaves",
            () -> new BrazillianPepperFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.BRAZILLIAN_PEPPER_LEAVES));
    public static final RegistryObject<Block> BRAZILLIAN_PEPPER_SAPLING = registerBlock("brazillian_pepper_sapling",
            BrazillianPepperSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_BRAZILLIAN_PEPPER_SAPLING = BLOCKS.register("potted_brazillian_pepper_sapling",
            () -> new FlowerPotBlock(TreesGroup.BRAZILLIAN_PEPPER_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    public static final RegistryObject<Block> PERUVIAN_PEPPER_LEAVES = registerBlock("peruvian_pepper_leaves",
            PinkPeeperLeaves::new);
    public static final RegistryObject<Block> PERUVIAN_PEPPER_SAPLING = registerBlock("peruvian_pepper_sapling",
            PeruvianPepperSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_PERUVIAN_PEPPER_SAPLING = BLOCKS.register("potted_peruvian_pepper_sapling",
            () -> new FlowerPotBlock(TreesGroup.PERUVIAN_PEPPER_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));
    public static final RegistryObject<Block> SILVER_PEPPER_LEAVES = registerBlock("silver_pepper_leaves",
            PinkPeeperLeaves::new);
    public static final RegistryObject<Block> SILVER_PEPPER_SAPLING = registerBlock("silver_pepper_sapling",
            SilverPepperSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_SILVER_PEPPER_SAPLING = BLOCKS.register("potted_silver_pepper_sapling",
            () -> new FlowerPotBlock(TreesGroup.SILVER_PEPPER_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));



    public static final RegistryObject<Block> JUA_LEAVES = registerBlock("jua_leaves",
            () -> new JuaLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.JUA_FRUITING_LEAVES));
    public static final RegistryObject<Block> JUA_FRUITING_LEAVES = registerBlock("jua_fruiting_leaves",
            () -> new JuaFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.JUA_LEAVES));
    public static final RegistryObject<Block> JUA_SAPLING = registerBlock("jua_sapling",
            JuaSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_JUA_SAPLING = BLOCKS.register("potted_jua_sapling",
            () -> new FlowerPotBlock(TreesGroup.JUA_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance()));


    public static final RegistryObject<Block> MANGABA_LOG = registerBlock("mangaba_log",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_MANGABA_LOG = registerBlock("stripped_mangaba_log",
            ModLogs::new);

    public static final RegistryObject<Block> MANGABA_LEAVES = registerBlock("mangaba_leaves",
            () -> new MangabaLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE)));
    public static final RegistryObject<Block> MANGABA_FLOWERING_LEAVES = registerBlock("mangaba_flowering_leaves",
            () -> new MangabaFloweringLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.MANGABA_FRUITING_LEAVES));
    public static final RegistryObject<Block> MANGABA_FRUITING_LEAVES = registerBlock("mangaba_fruiting_leaves",
            () -> new MangabaFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.MANGABA_LEAVES));
    public static final RegistryObject<Block> MANGABA_BRANCHES = registerBlock("mangaba_branches",
            () -> new MangabaDriedBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.MANGABA_LEAVES));
    public static final RegistryObject<Block> MANGABA_SAPLING = registerBlock("mangaba_sapling",
            MangabaSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_MANGABA_SAPLING = BLOCKS.register("potted_mangaba_sapling",
            () -> new FlowerPotBlock(TreesGroup.MANGABA_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));



    public static final RegistryObject<Block> MONKEY_CAJARANA_YOUNG_LEAVES = registerBlock("monkey_cajarana_young_leaves",
            () -> new MonkeyCajaranaYoungLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.MONKEY_CAJARANA_FLOWERING_LEAVES));
    public static final RegistryObject<Block> MONKEY_CAJARANA_FLOWERING_LEAVES = registerBlock("monkey_cajarana_flowering_leaves",
            () -> new MonkeyCajaranaYoungLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.MONKEY_CAJARANA_FRUITING_LEAVES));
    public static final RegistryObject<Block> MONKEY_CAJARANA_FRUITING_LEAVES = registerBlock("monkey_cajarana_fruiting_leaves",
            () -> new MonkeyCajaranaFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.MONKEY_CAJARANA_LEAVES));
    public static final RegistryObject<Block> MONKEY_CAJARANA_LEAVES = registerBlock("monkey_cajarana_leaves",
            () -> new MonkeyCajaranaLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE)));
    public static final RegistryObject<Block> MONKEY_CAJARANA_BRANCHES = registerBlock("monkey_cajarana_branches",
            () -> new MonkeyCajaranaDriedBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.MONKEY_CAJARANA_YOUNG_LEAVES));

    public static final RegistryObject<Block> MONKEY_CAJARANA_SAPLING = registerBlock("monkey_cajarana_sapling",
            MonkeyCajaranaSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_MONKEY_CAJARANA_SAPLING = BLOCKS.register("potted_monkey_cajarana_sapling",
            () -> new FlowerPotBlock(TreesGroup.MONKEY_CAJARANA_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));


    //Can be deciduous in drier areas.
    public static final RegistryObject<Block> BALSA_LOG = registerBlock("balsa_log",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_BALSA_LOG = registerBlock("stripped_balsa_log",
            ModLogs::new);

    public static final RegistryObject<Block> BALSA_LEAVES = registerBlock("balsa_leaves",
            () -> new BalsaLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.BALSA_BRANCHES));
    public static final RegistryObject<Block> BALSA_BRANCHES = registerBlock("balsa_branches",
            () -> new BalsaDriedBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.BALSA_LEAVES));
    public static final RegistryObject<Block> BALSA_SAPLING = registerBlock("balsa_sapling",
            BalsaSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_BALSA_SAPLING = BLOCKS.register("potted_balsa_sapling",
            () -> new FlowerPotBlock(TreesGroup.BALSA_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));


    public static final RegistryObject<Block> LOPHANTERA_LOG = registerBlock("lophantera_log",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_LOPHANTERA_LOG = registerBlock("stripped_lophantera_log",
            ModLogs::new);

    public static final RegistryObject<Block> LOPHANTERA_LEAVES = registerBlock("lophantera_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> LOPHANTERA_SAPLING = registerBlock("lophantera_sapling",
            LophanteraSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_LOPHANTERA_SAPLING = BLOCKS.register("potted_lophantera_sapling",
            () -> new FlowerPotBlock(TreesGroup.LOPHANTERA_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));


    public static final RegistryObject<Block> CUPUACU_LEAVES = registerBlock("cupuacu_leaves",
            () -> new CupuacuLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.CUPUACU_FLOWERING_LEAVES));
    public static final RegistryObject<Block> CUPUACU_FLOWERING_LEAVES = registerBlock("cupuacu_flowering_leaves",
            () -> new CupuacuFloweringLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.CUPUACU_FRUITING_LEAVES));
    public static final RegistryObject<Block> CUPUACU_FRUITING_LEAVES = registerBlock("cupuacu_fruiting_leaves",
            () -> new CupuacuFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.CUPUACU_LEAVES));
    public static final RegistryObject<Block> CUPUACU_SAPLING = registerBlock("cupuacu_sapling",
            CupuacuSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_CUPUACU_SAPLING = BLOCKS.register("potted_cupuacu_sapling",
            () -> new FlowerPotBlock(TreesGroup.CUPUACU_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));


    public static final RegistryObject<Block> GUARANA_LEAVES = registerBlock("guarana_leaves",
            () -> new GuaranaLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.GUARANA_FRUITING_LEAVES));
    public static final RegistryObject<Block> GUARANA_FRUITING_LEAVES = registerBlock("guarana_fruiting_leaves",
            () -> new GuaranaFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.GUARANA_LEAVES));
    public static final RegistryObject<Block> GUARANA_SAPLING = registerBlock("guarana_sapling",
            GuaranaSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_GUARANA_SAPLING = BLOCKS.register("potted_guarana_sapling",
            () -> new FlowerPotBlock(TreesGroup.GUARANA_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));


    public static final RegistryObject<Block> BRAZILNUT_LOG = registerBlock("brazilnut_log",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_BRAZILNUT_LOG = registerBlock("stripped_brazilnut_log",
            ModLogs::new);

    public static final RegistryObject<Block> BRAZILNUT_LEAVES = registerBlock("brazilnut_leaves",
            () -> new BrazilnutLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE))); //leaf sheed in dry season, fruiting in wet season
    public static final RegistryObject<Block> BRAZILNUT_BRANCHES = registerBlock("brazilnut_branches",
            () -> new BrazilnutDriedBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.BRAZILNUT_LEAVES));
    public static final RegistryObject<Block> BRAZILNUT_FRUITING_LEAVES = registerBlock("brazilnut_fruiting_leaves",
            () -> new BrazilnutFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.BRAZILNUT_LEAVES));
    public static final RegistryObject<Block> BRAZILNUT_SAPLING = registerBlock("brazilnut_sapling",
            BrazilnutSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_BRAZILNUT_SAPLING = BLOCKS.register("potted_brazilnut_sapling",
            () -> new FlowerPotBlock(TreesGroup.BRAZILNUT_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));



    public static final RegistryObject<Block> SHARINGA_LEAVES = registerBlock("sharinga_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> SHARINGA_SAPLING = registerBlock("sharinga_sapling",
            SharingaSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_SHARINGA_SAPLING = BLOCKS.register("potted_sharinga_sapling",
            () -> new FlowerPotBlock(TreesGroup.SHARINGA_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));


    public static final RegistryObject<Block> BACURI_LOG = registerBlock("bacuri_log",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_BACURI_LOG = registerBlock("stripped_bacuri_log",
            ModLogs::new);

    public static final RegistryObject<Block> BACURI_LEAVES = registerBlock("bacuri_leaves",
            () -> new BacuriLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE)));
    public static final RegistryObject<Block> BACURI_BRANCHES = registerBlock("bacuri_branches",
            () -> new BacuriDriedBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.BACURI_LEAVES));
    public static final RegistryObject<Block> BACURI_FLOWERING_BRANCHES = registerBlock("bacuri_flowering_branches",
            () -> new BacuriFloweringDriedBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.BACURI_FRUITING_LEAVES));
    public static final RegistryObject<Block> BACURI_FLOWERING_LEAVES = registerBlock("bacuri_flowering_leaves",
            () -> new BacuriFloweringLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.BACURI_LEAVES));
    public static final RegistryObject<Block> BACURI_FRUITING_LEAVES = registerBlock("bacuri_fruiting_leaves",
            () -> new BacuriFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.BACURI_LEAVES));
    public static final RegistryObject<Block> BACURI_SAPLING = registerBlock("bacuri_sapling",
            BacuriSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_BACURI_SAPLING = BLOCKS.register("potted_bacuri_sapling",
            () -> new FlowerPotBlock(TreesGroup.BACURI_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));


    public static final RegistryObject<Block> CAMU_CAMU_LEAVES = registerBlock("camu_camu_leaves",
            () -> new CamuCamuLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.CAMU_CAMU_FLOWERING_LEAVES));
    public static final RegistryObject<Block> CAMU_CAMU_FLOWERING_LEAVES = registerBlock("camu_camu_flowering_leaves",
            () -> new CamuCamuFloweringLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.CAMU_CAMU_FRUITING_LEAVES));
    public static final RegistryObject<Block> CAMU_CAMU_FRUITING_LEAVES = registerBlock("camu_camu_fruiting_leaves",
            () -> new CamuCamuFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.CAMU_CAMU_LEAVES));
    public static final RegistryObject<Block> CAMU_CAMU_SAPLING = registerBlock("camu_camu_sapling",
            CamuCamuSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_CAMU_CAMU_SAPLING = BLOCKS.register("potted_camu_camu_sapling",
            () -> new FlowerPotBlock(TreesGroup.CAMU_CAMU_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));


    public static final RegistryObject<Block> SOMBREIRO_LEAVES = registerBlock("sombreiro_leaves",
            () -> new SombreiroLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.SOMBREIRO_BRANCHES));
    public static final RegistryObject<Block> SOMBREIRO_BRANCHES = registerBlock("sombreiro_branches",
            () -> new SombreiroDriedBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.SOMBREIRO_LEAVES));
    public static final RegistryObject<Block> SOMBREIRO_SAPLING = registerBlock("sombreiro_sapling",
            SombreiroSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_SOMBREIRO_SAPLING = BLOCKS.register("potted_sombreiro_sapling",
            () -> new FlowerPotBlock(TreesGroup.SOMBREIRO_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));


    public static final RegistryObject<Block> PURPLEHEART_LOG = registerBlock("purpleheart_log",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_PURPLEHEART_LOG = registerBlock("stripped_purpleheart_log",
            ModLogs::new);

    public static final RegistryObject<Block> PURPLEHEART_LEAVES = registerBlock("purpleheart_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> PURPLEHEART_SAPLING = registerBlock("purpleheart_sapling",
            PurpleheartSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_PURPLEHEART_SAPLING = BLOCKS.register("potted_purpleheart_sapling",
            () -> new FlowerPotBlock(TreesGroup.PURPLEHEART_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));



    public static final RegistryObject<Block> JENIPAPO_LEAVES = registerBlock("jenipapo_leaves",
            () -> new JenipapoLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE)));
    public static final RegistryObject<Block> JENIPAPO_BRANCHES = registerBlock("jenipapo_branches",
            () -> new JenipapoDriedBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.JENIPAPO_LEAVES));
    public static final RegistryObject<Block> JENIPAPO_FLOWERING_LEAVES = registerBlock("jenipapo_flowering_leaves",
            () -> new JenipapoFloweringLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.JENIPAPO_FRUITING_LEAVES));
    public static final RegistryObject<Block> JENIPAPO_FRUITING_LEAVES = registerBlock("jenipapo_fruiting_leaves",
            () -> new JenipapoFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE)));
    public static final RegistryObject<Block> JENIPAPO_FRUITING_BRANCHES = registerBlock("jenipapo_fruiting_branches",
            () -> new JenipapoFruitingDriedBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.JENIPAPO_LEAVES));
    public static final RegistryObject<Block> JENIPAPO_SAPLING = registerBlock("jenipapo_sapling",
            JenipapoSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_JENIPAPO_SAPLING = BLOCKS.register("potted_jenipapo_sapling",
            () -> new FlowerPotBlock(TreesGroup.JENIPAPO_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));


    public static final RegistryObject<Block> GUAPURUVU_LOG = registerBlock("guapuruvu_log",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_GUAPURUVU_LOG = registerBlock("stripped_guapuruvu_log",
            ModLogs::new);

    public static final RegistryObject<Block> GUAPURUVU_LEAVES = registerBlock("guapuruvu_leaves",
            () -> new GuapuruvuLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.GUAPURUVU_BRANCHES));
    public static final RegistryObject<Block> GUAPURUVU_BRANCHES = registerBlock("guapuruvu_branches",
            () -> new GuapuruvuDriedBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.GUAPURUVU_BLOSSOM));
    public static final RegistryObject<Block> GUAPURUVU_BLOSSOM = registerBlock("guapuruvu_blossom",
            () -> new GuapuruvuBlossom(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.GUAPURUVU_LEAVES));
    public static final RegistryObject<Block> GUAPURUVU_SAPLING = registerBlock("guapuruvu_sapling",
            GuapuruvuSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_GUAPURUVU_SAPLING = BLOCKS.register("potted_guapuruvu_sapling",
            () -> new FlowerPotBlock(TreesGroup.GUAPURUVU_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));


    public static final RegistryObject<Block> YELLOW_MOMBIN_LEAVES = registerBlock("yellow_mombin_leaves",
            () -> new YellowMombinLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE)));
    public static final RegistryObject<Block> YELLOW_MOMBIN_FLOWERING_LEAVES = registerBlock("yellow_mombin_flowering_leaves",
            () -> new YellowMombinFloweringLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.YELLOW_MOMBIN_FRUITING_LEAVES));
    public static final RegistryObject<Block> YELLOW_MOMBIN_FRUITING_LEAVES = registerBlock("yellow_mombin_fruiting_leaves",
            () -> new YellowMombinFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.YELLOW_MOMBIN_LEAVES));
    public static final RegistryObject<Block> YELLOW_MOMBIN_BRANCHES = registerBlock("yellow_mombin_branches",
            () -> new YellowMombinDriedBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.YELLOW_MOMBIN_LEAVES));
    public static final RegistryObject<Block> YELLOW_MOMBIN_SAPLING = registerBlock("yellow_mombin_sapling",
            YellowMombinSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_YELLOW_MOMBIN_SAPLING = BLOCKS.register("potted_yellow_mombin_sapling",
            () -> new FlowerPotBlock(TreesGroup.YELLOW_MOMBIN_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));


    public static final RegistryObject<Block> PEQUI_LOG = registerBlock("pequi_log",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_PEQUI_LOG = registerBlock("stripped_pequi_log",
            ModLogs::new);

    public static final RegistryObject<Block> PEQUI_LEAVES = registerBlock("pequi_leaves",
            () -> new PequiLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.PEQUI_BRANCHES));
    public static final RegistryObject<Block> PEQUI_BRANCHES = registerBlock("pequi_branches",
            () -> new PequiDriedBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.PEQUI_FLOWERING_LEAVES));
    public static final RegistryObject<Block> PEQUI_FLOWERING_LEAVES = registerBlock("pequi_flowering_leaves",
            () -> new PequiFloweringLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.PEQUI_FRUITING_LEAVES));
    public static final RegistryObject<Block> PEQUI_FRUITING_LEAVES = registerBlock("pequi_fruiting_leaves",
            () -> new PequiFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.PEQUI_LEAVES));
    public static final RegistryObject<Block> PEQUI_SAPLING = registerBlock("pequi_sapling",
            PequiSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_PEQUI_SAPLING = BLOCKS.register("potted_pequi_sapling",
            () -> new FlowerPotBlock(TreesGroup.PEQUI_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));


    public static final RegistryObject<Block> BURITI_LOG = registerBlock("buriti_log",
            ModLogs::new);
    public static final RegistryObject<Block> BURITI_LEAVES = registerBlock("buriti_leaves",
            () -> new BuritiLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2f).tickRandomly()
                    .notSolid().sound(SoundType.PLANT)));
    public static final RegistryObject<Block> BURITI_SAPLING = registerBlock("buriti_sapling",
            BuritiSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_BURITI_SAPLING = BLOCKS.register("potted_buriti_sapling",
            () -> new FlowerPotBlock(TreesGroup.BURITI_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance()));
    public static final RegistryObject<Block> BURITI_BUNCH = registerBlock("buriti_bunch",
            BuritiBunchBlock::new);


    public static final RegistryObject<Block> JELLY_PALM_LOG = registerBlock("jelly_palm_log",
            ModLogs::new);
    public static final RegistryObject<Block> JELLY_PALM_LEAVES = registerBlock("jelly_palm_leaves",
            () -> new ButiaLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2f).tickRandomly()
                    .notSolid().sound(SoundType.PLANT)));
    public static final RegistryObject<Block> JELLY_PALM_SAPLING = registerBlock("jelly_palm_sapling",
            JellyPalmSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_JELLY_PALM_SAPLING = BLOCKS.register("potted_jelly_palm_sapling",
            () -> new FlowerPotBlock(TreesGroup.JELLY_PALM_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance()));
    public static final RegistryObject<Block> PINDO_BUNCH = registerBlock("pindo_bunch",
            PindoBunchBlock::new);

    //Varzea Plant


    public static final RegistryObject<Block> SANDBOX_TREE_LEAVES = registerBlock("sandbox_tree_leaves",
            () -> new SandboxTreeLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.SANDBOX_TREE_BRANCHES));
    public static final RegistryObject<Block> SANDBOX_TREE_BRANCHES = registerBlock("sandbox_tree_branches",
            () -> new SandboxTreeDriedBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.SANDBOX_TREE_LEAVES));
    public static final RegistryObject<Block> SANDBOX_TREE_SAPLING = registerBlock("sandbox_tree_sapling",
            SandboxTreeSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_SANDBOX_TREE_SAPLING = BLOCKS.register("potted_sandbox_tree_sapling",
            () -> new FlowerPotBlock(TreesGroup.SANDBOX_TREE_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));


    /*public static final RegistryObject<Block> CANNONBALL_TREE_LOG = registerBlock("cannonball_tree_log",
            ModLogs::new);
    public static final RegistryObject<Block> CANNONBALL_TREE_LEAVES = registerBlock("cannonball_tree_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> CANNONBALL_TREE_BRANCHES = registerBlock("cannonball_tree_branches",
            ModLeaves::new);
    public static final RegistryObject<Block> CANNONBALL_TREE_TRUNK_BRANCHES = registerBlock("cannonball_tree_trunk_branches",
            CannonballTreeTrunkBranches::new);
    public static final RegistryObject<Block> CANNONBALL_TREE_FLOWERING_TRUNK_BRANCHES = registerBlock("cannonball_tree_flowering_trunk_branches",
            CannonballTreeFloweringTrunkBranches::new);
    public static final RegistryObject<Block> CANNONBALL_TREE_FRUITING_TRUNK_BRANCHES = registerBlock("cannonball_tree_fruiting_trunk_branches",
            CannonballTreeFruitingTrunkBranches::new);
    public static final RegistryObject<Block> CANNONBALL_TREE_SAPLING = registerBlock("cannonball_tree_sapling",
            CannonballTreeSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_CANNONBALL_TREE_SAPLING = BLOCKS.register("potted_cannonball_tree_sapling",
            () -> new FlowerPotBlock(TreesGroup.CANNONBALL_TREE_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));


    public static final RegistryObject<Block> PAU_ROSA_LOG = registerBlock("pau_rosa_log",
            ModLogs::new);
    public static final RegistryObject<Block> PAU_ROSA_LEAVES = registerBlock("pau_rosa_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> PAU_ROSA_BLOSSOM = registerBlock("pau_rosa_blossom",
            ModLeaves::new);
    public static final RegistryObject<Block> PAU_ROSA_SAPLING = registerBlock("pau_rosa_sapling",
            PauRosaSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_PAU_ROSA_SAPLING = BLOCKS.register("potted_pau_rosa_sapling",
            () -> new FlowerPotBlock(TreesGroup.PAU_ROSA_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));*/


    public static final RegistryObject<Block> HUMBOLDT_WILLOW_LEAVES = registerBlock("humboldt_willow_leaves",
            () -> new HumboldtWillowLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.HUMBOLDT_WILLOW_FALL_LEAVES));
    public static final RegistryObject<Block> HUMBOLDT_WILLOW_FALL_LEAVES = registerBlock("humboldt_willow_fall_leaves",
            () -> new HumboldtWillowFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.HUMBOLDT_WILLOW_BRANCHES));
    public static final RegistryObject<Block> HUMBOLDT_WILLOW_BRANCHES = registerBlock("humboldt_willow_branches",
            () -> new HumboldtWillowBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.HUMBOLDT_WILLOW_LEAVES));
    public static final RegistryObject<Block> HUMBOLDT_WILLOW_SAPLING = registerBlock("humboldt_willow_sapling",
            HumboldtWillowSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_HUMBOLDT_WILLOW_SAPLING = BLOCKS.register("potted_humboldt_willow_sapling",
            () -> new FlowerPotBlock(TreesGroup.HUMBOLDT_WILLOW_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));



    public static final RegistryObject<Block> OITICICA_LEAVES = registerBlock("oiticica_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> OITICICA_SAPLING = registerBlock("oiticica_sapling",
            OiticicaSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_OITICICA_SAPLING = BLOCKS.register("potted_oiticica_sapling",
            () -> new FlowerPotBlock(TreesGroup.OITICICA_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance()));
    public static final RegistryObject<Block> OITI_LEAVES = registerBlock("oiti_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> OITI_SAPLING = registerBlock("oiti_sapling",
            OitiSapling::new);

    public static final RegistryObject<Block> BRAZILLIAN_TIGERWOOD_LOG = registerBlock("brazillian_tigerwood_log",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_BRAZILLIAN_TIGERWOOD_LOG = registerBlock("stripped_brazillian_tigerwood_log",
            ModLogs::new);
    public static final RegistryObject<Block> BRAZILLIAN_TIGERWOOD_LEAVES = registerBlock("brazillian_tigerwood_leaves",
            () -> new BrazillianTigerwoodLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.BRAZILLIAN_TIGERWOOD_FALL_LEAVES));
    public static final RegistryObject<Block> BRAZILLIAN_TIGERWOOD_FALL_LEAVES = registerBlock("brazillian_tigerwood_fall_leaves",
            () -> new BrazillianTigerwoodFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.BRAZILLIAN_TIGERWOOD_BRANCHES));
    public static final RegistryObject<Block> BRAZILLIAN_TIGERWOOD_BRANCHES = registerBlock("brazillian_tigerwood_branches",
            () -> new BrazillianTigerwoodBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.BRAZILLIAN_TIGERWOOD_LEAVES));
    public static final RegistryObject<Block> BRAZILLIAN_TIGERWOOD_SAPLING = registerBlock("brazillian_tigerwood_sapling",
            BrazillianTigerwoodSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_BRAZILLIAN_TIGERWOOD_SAPLING = BLOCKS.register("potted_brazillian_tigerwood_sapling",
            () -> new FlowerPotBlock(TreesGroup.BRAZILLIAN_TIGERWOOD_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));


    public static final RegistryObject<Block> PODOCARPUS_LAMBERTII_LEAVES = registerBlock("podocarpus_lambertii_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> PODOCARPUS_LAMBERTII_SAPLING = registerBlock("podocarpus_lambertii_sapling",
            PodocarpusLambertiiSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_PODOCARPUS_LAMBERTII_SAPLING = BLOCKS.register("potted_podocarpus_lambertii_sapling",
            () -> new FlowerPotBlock(TreesGroup.PODOCARPUS_LAMBERTII_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance()));


    public static final RegistryObject<Block> FICUS_CESTRIFOLIA_LEAVES = registerBlock("ficus_cestrifolia_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> FICUS_CESTRIFOLIA_SAPLING = registerBlock("ficus_cestrifolia_sapling",
            FicusCestrifoliaSapling::new);


    public static final RegistryObject<Block> BRAZILLIAN_SASSAFRAS_LEAVES = registerBlock("brazillian_sassafras_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> BRAZILLIAN_SASSAFRAS_SAPLING = registerBlock("brazillian_sassafras_sapling",
            BrazillianSassafrasSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_BRAZILLIAN_SASSAFRAS_SAPLING = BLOCKS.register("potted_brazillian_sassafras_sapling",
            () -> new FlowerPotBlock(TreesGroup.BRAZILLIAN_SASSAFRAS_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));


    public static final RegistryObject<Block> NECTANDRA_MEGAPOTAMICA_LEAVES = registerBlock("nectandra_megapotamica_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> NECTANDRA_MEGAPOTAMICA_SAPLING = registerBlock("nectandra_megapotamica_sapling",
            FicusCestrifoliaSapling::new);

    public static final RegistryObject<Block> LAUREL_GUAIKA_LEAVES = registerBlock("laurel_guaika_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> LAUREL_GUAIKA_SAPLING = registerBlock("laurel_guaika_sapling",
            FicusCestrifoliaSapling::new);

    public static final RegistryObject<Block> CANELA_PRETA_LEAVES = registerBlock("canela_preta_leaves",
            ModLeaves::new); //Serra do Mar
    public static final RegistryObject<Block> CANELA_PRETA_SAPLING = registerBlock("canela_preta_sapling",
            FicusCestrifoliaSapling::new);


    ///Myrtaceae
    //Pitanga
    public static final RegistryObject<Block> PITANGA_LEAVES = registerBlock("pitanga_leaves",
            () -> new PitangaLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    TreesGroup.PITANGA_FLOWERING_LEAVES,
                    TreesGroup.PITANGA_WINTER_LEAVES,
                    ModBlocks.SCORCHED_SMALL_BROAD_LEAVES));
    public static final RegistryObject<Block> PITANGA_FLOWERING_LEAVES = registerBlock("pitanga_flowering_leaves",
            () -> new PitangaFloweringLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    TreesGroup.PITANGA_FRUITING_LEAVES,
                    TreesGroup.PITANGA_WINTER_FLOWERING_LEAVES,
                    ModBlocks.SCORCHED_SMALL_BROAD_LEAVES));
    public static final RegistryObject<Block> PITANGA_FRUITING_LEAVES = registerBlock("pitanga_fruiting_leaves",
            () -> new PitangaFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    TreesGroup.PITANGA_LEAVES,
                    ModBlocks.SCORCHED_SMALL_BROAD_LEAVES));
    public static final RegistryObject<Block> PITANGA_WINTER_LEAVES = registerBlock("pitanga_winter_leaves",
            () -> new PitangaWinterLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    TreesGroup.PITANGA_LEAVES,
                    TreesGroup.PITANGA_WINTER_FLOWERING_LEAVES,
                    ModBlocks.SCORCHED_SMALL_BROAD_LEAVES));
    public static final RegistryObject<Block> PITANGA_WINTER_FLOWERING_LEAVES = registerBlock("pitanga_winter_flowering_leaves",
            () -> new PitangaWinterFloweringLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                            .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    TreesGroup.PITANGA_FLOWERING_LEAVES,
                    ModBlocks.SCORCHED_SMALL_BROAD_LEAVES));
    //Black pitanga
    public static final RegistryObject<Block> BLACK_PITANGA_LEAVES = registerBlock("pitanga_black_leaves",
            () -> new PitangaLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    TreesGroup.BLACK_PITANGA_FLOWERING_LEAVES,
                    TreesGroup.BLACK_PITANGA_WINTER_LEAVES,
                    ModBlocks.SCORCHED_SMALL_BROAD_LEAVES));
    public static final RegistryObject<Block> BLACK_PITANGA_FLOWERING_LEAVES = registerBlock("pitanga_black_flowering_leaves",
            () -> new PitangaFloweringLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    TreesGroup.BLACK_PITANGA_FRUITING_LEAVES,
                    TreesGroup.BLACK_PITANGA_WINTER_FLOWERING_LEAVES,
                    ModBlocks.SCORCHED_SMALL_BROAD_LEAVES));
    public static final RegistryObject<Block> BLACK_PITANGA_FRUITING_LEAVES = registerBlock("pitanga_black_fruiting_leaves",
            () -> new PitangaFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    TreesGroup.BLACK_PITANGA_LEAVES,
                    ModBlocks.SCORCHED_SMALL_BROAD_LEAVES));
    public static final RegistryObject<Block> BLACK_PITANGA_WINTER_LEAVES = registerBlock("pitanga_black_winter_leaves",
            () -> new PitangaWinterLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    TreesGroup.BLACK_PITANGA_LEAVES,
                    TreesGroup.BLACK_PITANGA_WINTER_FLOWERING_LEAVES,
                    ModBlocks.SCORCHED_SMALL_BROAD_LEAVES));
    public static final RegistryObject<Block> BLACK_PITANGA_WINTER_FLOWERING_LEAVES = registerBlock("pitanga_black_winter_flowering_leaves",
            () -> new PitangaWinterFloweringLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    TreesGroup.BLACK_PITANGA_FLOWERING_LEAVES,
                    ModBlocks.SCORCHED_SMALL_BROAD_LEAVES));

    public static final RegistryObject<Block> PITANGA_SAPLING = registerBlock("pitanga_sapling",
            PitangaSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_PITANGA_SAPLING = BLOCKS.register("potted_pitanga_sapling",
            () -> new FlowerPotBlock(TreesGroup.PITANGA_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    
    public static final RegistryObject<Block> RIO_GRANDE_CHERRY_LEAVES = registerBlock("rio_grande_cherry_leaves",
            () -> new RioGrandeCherryLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.RIO_GRANDE_CHERRY_FLOWERING_LEAVES));
    public static final RegistryObject<Block> RIO_GRANDE_CHERRY_FLOWERING_LEAVES = registerBlock("rio_grande_cherry_flowering_leaves",
            () -> new RioGrandeCherryFloweringLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.RIO_GRANDE_CHERRY_FRUITING_LEAVES));
    public static final RegistryObject<Block> RIO_GRANDE_CHERRY_FRUITING_LEAVES = registerBlock("rio_grande_cherry_fruiting_leaves",
            () -> new RioGrandeCherryFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.RIO_GRANDE_CHERRY_LEAVES));
    public static final RegistryObject<Block> RIO_GRANDE_CHERRY_SAPLING = registerBlock("rio_grande_cherry_sapling",
            RioGrandeCherrySapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_RIO_GRANDE_CHERRY_SAPLING = BLOCKS.register("potted_rio_grande_cherry_sapling",
            () -> new FlowerPotBlock(TreesGroup.RIO_GRANDE_CHERRY_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));


    /*
    public static final RegistryObject<Block> GRUMIXAMA_LEAVES = registerBlock("grumixama_leaves",
            () -> new GrumixamaLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.GRUMIXAMA_FLOWERING_LEAVES));
    public static final RegistryObject<Block> GRUMIXAMA_FLOWERING_LEAVES = registerBlock("grumixama_flowering_leaves",
            () -> new GrumixamaFloweringLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.GRUMIXAMA_FRUITING_LEAVES));
    public static final RegistryObject<Block> GRUMIXAMA_FRUITING_LEAVES = registerBlock("grumixama_fruiting_leaves",
            () -> new GrumixamaFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.GRUMIXAMA_LEAVES));
    public static final RegistryObject<Block> GRUMIXAMA_SAPLING = registerBlock("grumixama_sapling",
            GrumixamaSapling::new);


    public static final RegistryObject<Block> GUABIROBA_LEAVES = registerBlock("guabiroba_leaves",
            () -> new GuabirobaLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.GUABIROBA_FLOWERING_LEAVES));
    public static final RegistryObject<Block> GUABIROBA_FLOWERING_LEAVES = registerBlock("guabiroba_flowering_leaves",
            () -> new GuabirobaFloweringLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.GUABIROBA_FRUITING_LEAVES));
    public static final RegistryObject<Block> GUABIROBA_FRUITING_LEAVES = registerBlock("guabiroba_fruiting_leaves",
            () -> new GuabirobaFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.GUABIROBA_LEAVES));
    public static final RegistryObject<Block> GUABIROBA_SAPLING = registerBlock("guabiroba_sapling",
            GuabirobaSapling::new);


    public static final RegistryObject<Block> STRAWBERRY_GUAVA_LEAVES = registerBlock("strawberry_guava_leaves",
            () -> new StrawberryGuavaLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.STRAWBERRY_GUAVA_FLOWERING_LEAVES));
    public static final RegistryObject<Block> STRAWBERRY_GUAVA_FLOWERING_LEAVES = registerBlock("strawberry_guava_flowering_leaves",
            () -> new StrawberryGuavaFloweringLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.STRAWBERRY_GUAVA_FRUITING_LEAVES));
    public static final RegistryObject<Block> STRAWBERRY_GUAVA_FRUITING_LEAVES = registerBlock("strawberry_guava_fruiting_leaves",
            () -> new StrawberryGuavaFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.STRAWBERRY_GUAVA_LEAVES));
    public static final RegistryObject<Block> STRAWBERRY_GUAVA_SAPLING = registerBlock("strawberry_guava_sapling",
            StrawberryGuavaSapling::new);
*/

    public static final RegistryObject<Block> CAGAITA_LEAVES = registerBlock("cagaita_leaves",
            () -> new CagaitaLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.CAGAITA_BRANCHES));
    public static final RegistryObject<Block> CAGAITA_BRANCHES = registerBlock("cagaita_branches",
            () -> new CagaitaDriedBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.CAGAITA_BUDDING_LEAVES));
    public static final RegistryObject<Block> CAGAITA_BUDDING_LEAVES = registerBlock("cagaita_budding_leaves",
            () -> new CagaitaBuddingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.CAGAITA_FLOWERING_LEAVES));
    public static final RegistryObject<Block> CAGAITA_FLOWERING_LEAVES = registerBlock("cagaita_flowering_leaves",
            () -> new CagaitaFloweringLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.CAGAITA_FRUITING_LEAVES));
    public static final RegistryObject<Block> CAGAITA_FRUITING_LEAVES = registerBlock("cagaita_fruiting_leaves",
            () -> new CagaitaFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.CAGAITA_LEAVES));
    public static final RegistryObject<Block> CAGAITA_SAPLING = registerBlock("cagaita_sapling",
            CagaitaSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_CAGAITA_SAPLING = BLOCKS.register("potted_cagaita_sapling",
            () -> new FlowerPotBlock(TreesGroup.CAGAITA_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance()));


    public static final RegistryObject<Block> CAMBUCI_LEAVES = registerBlock("cambuci_leaves",
            () -> new CambuciLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.CAMBUCI_FLOWERING_LEAVES));
    public static final RegistryObject<Block> CAMBUCI_FLOWERING_LEAVES = registerBlock("cambuci_flowering_leaves",
            () -> new CambuciFloweringLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.CAMBUCI_FRUITING_LEAVES));
    public static final RegistryObject<Block> CAMBUCI_FRUITING_LEAVES = registerBlock("cambuci_fruiting_leaves",
            () -> new CambuciFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.CAMBUCI_LEAVES));
    public static final RegistryObject<Block> CAMBUCI_SAPLING = registerBlock("cambuci_sapling",
            CambuciSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_CAMBUCI_SAPLING = BLOCKS.register("potted_cambuci_sapling",
            () -> new FlowerPotBlock(TreesGroup.CAMBUCI_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));


    public static final RegistryObject<Block> FEIJOA_LEAVES = registerBlock("feijoa_leaves",
            () -> new FeijoaLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.FEIJOA_FLOWERING_LEAVES));
    public static final RegistryObject<Block> FEIJOA_FLOWERING_LEAVES = registerBlock("feijoa_flowering_leaves",
            () -> new FeijoaFloweringLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE)));
    public static final RegistryObject<Block> FEIJOA_FRUITING_LEAVES = registerBlock("feijoa_fruiting_leaves",
            () -> new FeijoaFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.FEIJOA_LEAVES));
    public static final RegistryObject<Block> FEIJOA_SAPLING = registerBlock("feijoa_sapling",
            FeijoaSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_FEIJOA_SAPLING = BLOCKS.register("potted_feijoa_sapling",
            () -> new FlowerPotBlock(TreesGroup.FEIJOA_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));


    /// Parana Pine
    public static final RegistryObject<Block> PARANA_PINE_LEAVES = registerBlock("parana_pine_leaves",
            () -> new ParanaPineLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    TreesGroup.PARANA_PINE_FRUITING_LEAVES,
                    null,
                    ModBlocks.SCORCHED_CONIFER_LEAVES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 8,
                    SummerHeat.COOLER, SummerHeat.HOT, false));
    public static final RegistryObject<Block> PARANA_PINE_FRUITING_LEAVES = registerBlock("parana_pine_fruiting_leaves",
            () -> new ParanaPineLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    TreesGroup.PARANA_PINE_LEAVES,
                    ModItems.PARANA_PINE_CONE,
                    ModBlocks.SCORCHED_CONIFER_LEAVES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 8,
                    SummerHeat.COOLER, SummerHeat.HOT, false));
    public static final RegistryObject<Block> PARANA_PINE_SAPLING = registerBlock("parana_pine_sapling",
            ParanaPineSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_PARANA_PINE_SAPLING = BLOCKS.register("potted_parana_pine_sapling",
            () -> new FlowerPotBlock(TreesGroup.PARANA_PINE_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    /// Bracatinga
    public static final RegistryObject<Block> BRACATINGA_BLOSSOM = registerBlock("bracatinga_blossom",
            () -> new BracatingaBlossom(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.BRACATINGA_LEAVES));
    public static final RegistryObject<Block> BRACATINGA_LEAVES = registerBlock("bracatinga_leaves",
            () -> new BracatingaLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreesGroup.BRACATINGA_BLOSSOM));
    public static final RegistryObject<Block> BRACATINGA_SAPLING = registerBlock("bracatinga_sapling",
            BracatingaSapling::new);


    ///Açoita-cavalo
    public static final RegistryObject<Block> ACOITA_CAVALO_LEAVES = registerBlock("acoita_cavalo_leaves",
            () -> new TropicalSubtropicalDeciduousLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    TreesGroup.ACOITA_CAVALO_BRANCHES,
                    ModBlocks.SCORCHED_LARGE_BROAD_LEAVES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 9));
    public static final RegistryObject<Block> ACOITA_CAVALO_BRANCHES = registerBlock("acoita_cavalo_branches",
            () -> new TropicalSubtropicalDeciduousBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    TreesGroup.ACOITA_CAVALO_LEAVES,
                    ModBlocks.DEAD_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 9));
    public static final RegistryObject<Block> ACOITA_CAVALO_SAPLING = registerBlock("acoita_cavalo_sapling",
            AcoitaCavaloSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_ACOITA_CAVALO_SAPLING = BLOCKS.register("potted_acoita_cavalo_sapling",
            () -> new FlowerPotBlock(TreesGroup.ACOITA_CAVALO_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));


    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, RegistryObject<T> block) {
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(),
                new Item.Properties().group(ModItemGroup.TREE_GROUP)));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
