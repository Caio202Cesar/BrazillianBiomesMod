package com.brbiomesmod.features.TreeDecorators;

import com.brbiomesmod.BrazillianBiomesMod;
import net.minecraft.world.gen.treedecorator.TreeDecoratorType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class ModTreeDecorators {
    public static final DeferredRegister<TreeDecoratorType<?>> TREE_DECORATORS =
            DeferredRegister.create(ForgeRegistries.TREE_DECORATOR_TYPES, BrazillianBiomesMod.MOD_ID);

    //Passion vines
    public static final RegistryObject<TreeDecoratorType<PassionFruitVineDecorator>> PASSIONVINE_DECORATOR =
            TREE_DECORATORS.register("passionvine_decorator",
                    () -> new TreeDecoratorType<>(PassionFruitVineDecorator.CODEC));

    public static final RegistryObject<TreeDecoratorType<PurplePassionFruitVineDecorator>> PURPLE_PASSIONVINE_DECORATOR =
            TREE_DECORATORS.register("passionvine_purple_decorator",
                    () -> new TreeDecoratorType<>(PurplePassionFruitVineDecorator.CODEC));

    public static final RegistryObject<TreeDecoratorType<CaatingaPassionFruitVineDecorator>> CAATINGA_PASSIONVINE_DECORATOR =
            TREE_DECORATORS.register("caatinga_passionvine_decorator",
                    () -> new TreeDecoratorType<>(CaatingaPassionFruitVineDecorator.CODEC));



    public static final RegistryObject<TreeDecoratorType<DutchmanPipeVineDecorator>> DUTCHMAN_PIPE_VINE_DECORATOR =
            TREE_DECORATORS.register("dutchman_pipe_vine_decorator",
                    () -> new TreeDecoratorType<>(DutchmanPipeVineDecorator.CODEC));

    public static final RegistryObject<TreeDecoratorType<AcaiTreeDecorator>> ACAI =
            TREE_DECORATORS.register("acai_decorator", () -> new TreeDecoratorType<>(AcaiTreeDecorator.field_236866_a_));


    public static void register(IEventBus eventBus) {
        TREE_DECORATORS.register(eventBus);
    }
}


