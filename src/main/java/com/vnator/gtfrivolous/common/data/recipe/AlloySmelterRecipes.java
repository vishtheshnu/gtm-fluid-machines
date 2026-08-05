package com.vnator.gtfrivolous.common.data.recipe;

import com.gregtechceu.gtceu.common.data.GTItems;
import com.gregtechceu.gtceu.common.data.GTRecipeTypes;

import net.minecraft.data.recipes.FinishedRecipe;

import com.vnator.gtfrivolous.FrivolousItems;
import vazkii.botania.common.block.BotaniaBlocks;

import java.util.function.Consumer;

public class AlloySmelterRecipes {

    public static void init(Consumer<FinishedRecipe> provider) {
        GTRecipeTypes.ALLOY_SMELTER_RECIPES.recipeBuilder("managlass_tube")
                .inputItems(BotaniaBlocks.manaGlass.asItem())
                .notConsumable(GTItems.SHAPE_MOLD_BALL)
                .outputItems(FrivolousItems.MANAGLASS_TUBE)
                .EUt(16)
                .duration(80)
                .save(provider);
    }
}
