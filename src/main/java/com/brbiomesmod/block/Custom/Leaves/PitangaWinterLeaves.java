package com.brbiomesmod.block.Custom.Leaves;

import com.caiocesarmods.caioclimates.Seasons.Season;import com.brbiomesmod.block.TreesGroup;
import com.caiocesarmods.caioclimates.Seasons.SeasonalPhase;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.LeavesBlock;
import net.minecraft.util.Direction;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockReader;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.server.ServerWorld;
import net.minecraftforge.common.IForgeShearable;

import java.util.Random;
import java.util.function.Supplier;

public class PitangaWinterLeaves extends LeavesBlock implements IForgeShearable {
    private final Supplier<Block> floweringStage;
    private final Supplier<Block> greenStage;
    private final Supplier<Block> frostDamage;

    public PitangaWinterLeaves(Properties properties,
                               Supplier<Block> floweringStage,
                               Supplier<Block> greenStage,
                               Supplier<Block> frostDamage) {
        super(properties);
        this.floweringStage = floweringStage;
        this.greenStage = greenStage;
        this.frostDamage = frostDamage;
    }


    public boolean ticksRandomly(BlockState state) {
        return true;
    }

    /**
     * Performs a random tick on a block.
     *
     * @param state
     * @param worldIn
     * @param pos
     * @param random
     */
    @Override
    public void randomTick(BlockState state, ServerWorld worldIn, BlockPos pos, Random random) {
        String currentSeason = Season.getSeason(worldIn.getDayTime());
        String currentPhase = SeasonalPhase.getPhase(worldIn.getDayTime());

        Biome biome = worldIn.getBiome(pos);
        float temp = biome.getTemperature(pos);

        int distance = state.get(LeavesBlock.DISTANCE);
        boolean persistent = state.get(LeavesBlock.PERSISTENT);

        if (greenStage != null && random.nextInt(5) == 0) {
            //If biome is warmer (> 0.85 MC temp - Hardiness zone 10) AND it's WINTER, change to average leaves
            if (temp > 0.85F && "WINTER".equals(currentSeason)) {

                BlockState newState = greenStage.get().getDefaultState()
                        .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                worldIn.setBlockState(pos, newState, 2);
            }

            else if ("SPRING".equals(currentSeason) || "SUMMER".equals(currentSeason) || "FALL".equals(currentSeason)) {

                BlockState newState = greenStage.get().getDefaultState()
                        .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                worldIn.setBlockState(pos, newState, 2);
            }
        }

        //Flowering
        if (floweringStage != null && "LATE_WINTER".equals(currentPhase) && random.nextInt(55) == 0) {

            BlockState newState = floweringStage.get().getDefaultState()
                    .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

            worldIn.setBlockState(pos, newState, 2);
        }

        //Frost Damage
        if (temp < 0.8F && "WINTER".equals(currentSeason) && frostDamage != null && random.nextInt(25) == 0) {

            BlockState newState = frostDamage.get().getDefaultState()
                    .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

            worldIn.setBlockState(pos, newState, 2);
        }
    }

    public int getFlammability(BlockState state, IBlockReader world, BlockPos pos, Direction face) {
        return 90;
    }

    public int getFireSpreadSpeed(BlockState state, IBlockReader world, BlockPos pos, Direction face) {
        return 100;
    }
}
