package com.brbiomesmod.block.Custom.Leaves;

import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeat;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeatHelper;
import com.caiocesarmods.caioclimates.Seasons.Season;import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.LeavesBlock;
import net.minecraft.entity.item.ItemEntity;
import net.minecraft.item.Item;
import net.minecraft.util.Direction;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockReader;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.server.ServerWorld;
import net.minecraftforge.common.IForgeShearable;

import java.util.Random;
import java.util.function.BiPredicate;
import java.util.function.Supplier;

public class ParanaPineLeaves extends LeavesBlock implements IForgeShearable {
    private final Supplier<Block> fruitingStage;
    private final Supplier<Block> normalStage;
    private final Supplier<Item> fruitItem;
    private final Supplier<Block> leafBurning;
    private final BiPredicate<ServerWorld, BlockPos> winterDamageZone;
    private final SummerHeat minSummerHeat;
    private final SummerHeat maxSummerHeat;
    private final boolean doesDropFruit;

    public ParanaPineLeaves(Properties properties,
                            Supplier<Block> fruitingStage, Supplier<Block> normalStage,
                            Supplier<Item> fruitItem,
                            Supplier<Block> leafBurning,
                            BiPredicate<ServerWorld, BlockPos> winterDamageZone,
                            SummerHeat minSummerHeat, SummerHeat maxSummerHeat,
                            boolean doesDropFruit) {
        super(properties);
        this.fruitingStage = fruitingStage;
        this.normalStage = normalStage;
        this.fruitItem = fruitItem;
        this.leafBurning = leafBurning;
        this.winterDamageZone = winterDamageZone;
        this.minSummerHeat = minSummerHeat;
        this.maxSummerHeat = maxSummerHeat;
        this.doesDropFruit = doesDropFruit;

    }


    public boolean ticksRandomly(BlockState state) {
        return true;
    }

    private boolean doesWinterCauseFrostDamage(ServerWorld world, BlockPos pos) {
        return winterDamageZone.test(world, pos);
    }

    private boolean doesSummerCauseScorching(ServerWorld world, BlockPos pos) {
        SummerHeat heat = SummerHeat.fromTemperature(SummerHeatHelper.get(world, pos));

        return maxSummerHeat != null && heat.ordinal() > maxSummerHeat.ordinal();
    }

    private boolean isSummerColdBurning(World world, BlockPos pos) {
        SummerHeat heat = SummerHeat.fromTemperature(SummerHeatHelper.get(world, pos));

        return minSummerHeat != null && heat.ordinal() < minSummerHeat.ordinal();

    }

    @Override
    public void randomTick(BlockState state, ServerWorld worldIn, BlockPos pos, Random random) {
        String currentSeason = Season.getSeason(worldIn.getDayTime());

        Biome biome = worldIn.getBiome(pos);

        int distance = state.get(LeavesBlock.DISTANCE);
        boolean persistent = state.get(LeavesBlock.PERSISTENT);

        if (normalStage == state && fruitingStage != null && random.nextInt(250) == 0) {

            BlockState newState = fruitingStage.get().getDefaultState()
                    .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

            worldIn.setBlockState(pos, newState, 2);
        }


        if (fruitingStage == state && normalStage != null && random.nextInt(250) == 0) {

            BlockState newState = normalStage.get().getDefaultState()
                    .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

            worldIn.setBlockState(pos, newState, 2);
            if (doesDropFruit && fruitItem != null) {
                Item item = fruitItem.get();

                ItemEntity itemEntity = new ItemEntity(
                        worldIn,
                        pos.getX() + 0.5,
                        pos.getY() + 1,
                        pos.getZ() + 0.5,
                        item.getDefaultInstance()
                );

                worldIn.addEntity(itemEntity);
            }
        }

        boolean nether = biome.getCategory() == Biome.Category.NETHER;

        if (leafBurning != null) {
            //frost burn
            if ((("WINTER".equals(currentSeason) && doesWinterCauseFrostDamage(worldIn, pos))
                    || ((isSummerColdBurning(worldIn, pos)))) && random.nextInt(15) == 0) {

                BlockState newState = leafBurning.get().getDefaultState()
                        .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);
                worldIn.setBlockState(pos, newState, 2);
            }

            //heat burn/scorching
            else if ((nether && (random.nextInt(2) == 0))) {

                BlockState newState = leafBurning.get().getDefaultState()
                        .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);
                worldIn.setBlockState(pos, newState, 2);
            }

            if ("SUMMER".equals(currentSeason) && doesSummerCauseScorching(worldIn, pos) && (random.nextInt(15) == 0)) {

                BlockState newState = leafBurning.get().getDefaultState()
                        .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);
                worldIn.setBlockState(pos, newState, 2);
            }
        }

    }

    public int getFlammability(BlockState state, IBlockReader world, BlockPos pos, Direction face) {
        return 90;
    }

    public int getFireSpreadSpeed(BlockState state, IBlockReader world, BlockPos pos, Direction face) {
        return 100;
    }
}
