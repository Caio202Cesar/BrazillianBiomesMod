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

public class PitangaLeaves extends LeavesBlock implements IForgeShearable {
    private final Supplier<Block> floweringStage;
    private final Supplier<Block> coolerWinterStage;
    private final Supplier<Block> frostDamage;

    public PitangaLeaves(Properties properties,
                         Supplier<Block> floweringStage,
                         Supplier<Block> coolerWinterStage,
                         Supplier<Block> frostDamage) {

         super(properties);
         this.floweringStage = floweringStage;
         this.coolerWinterStage = coolerWinterStage;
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

        /// Flowering patterns
        //General (late winter to spring)
        if (floweringStage != null) {
            if ("LATE_WINTER".equals(currentPhase) && random.nextInt(55) == 0) {

                BlockState newState = floweringStage.get().getDefaultState()
                        .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                worldIn.setBlockState(pos, newState, 2);
            }

            else if ("SPRING".equals(currentSeason) && random.nextInt(15) == 0) {
                BlockState newState = floweringStage.get().getDefaultState()
                        .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                worldIn.setBlockState(pos, newState, 2);
            }

            //Tropical climates's secondary blooms in late summer/early fall
            else if (temp > 0.9F) {
                if (biome.getPrecipitation() == Biome.RainType.NONE) {
                    if ("LATE_SUMMER".equals(currentPhase) || "EARLY_FALL".equals(currentPhase)) {
                        BlockState newState = floweringStage.get().getDefaultState()
                                .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                        worldIn.setBlockState(pos, newState, 2);
                    }
                } else {

                    BlockState newState = floweringStage.get().getDefaultState()
                            .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                    worldIn.setBlockState(pos, newState, 2);
                }
            }
        }

        /// Winter behavior in temperate biomes
        if ("WINTER".equals(currentSeason) && random.nextInt(25) == 0 ) {
            //Zone 9 winter -> leaves goes red
            if (temp < 0.84F && coolerWinterStage != null) {

                BlockState newState = coolerWinterStage.get().getDefaultState()
                        .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                worldIn.setBlockState(pos, newState, 2);
            }

            //Zone 8 to bellow -> frost damage
            else if (temp <= 0.79F && frostDamage != null) {

                BlockState newState = frostDamage.get().getDefaultState()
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
