package com.vnator.gtfrivolous.common.data.recipe;

import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gregtechceu.gtceu.common.data.GTMaterials;
import com.gregtechceu.gtceu.common.data.GTRecipeTypes;
import com.gregtechceu.gtceu.data.recipe.CustomTags;

import net.minecraft.data.recipes.FinishedRecipe;

import com.vnator.gtfrivolous.FrivolousItems;

import java.util.function.Consumer;

public class CircuitAssemblerRecipes {

    public static void init(Consumer<FinishedRecipe> provider) {
        GTRecipeTypes.CIRCUIT_ASSEMBLER_RECIPES.recipeBuilder("lv_botanic_circuit")
                .inputItems(FrivolousItems.LIVINGWOOD_PRINTED_CIRCUIT_BOARD)
                .inputItems(CustomTags.RESISTORS, 2)
                .inputItems(FrivolousItems.MANAGLASS_VACUUM_TUBE, 2)
                .inputItems(TagPrefix.wireGtSingle, GTMaterials.RedAlloy, 2)
                .outputItems(FrivolousItems.LV_BOTANIC_CIRCUIT, 2)
                .EUt(16)
                .duration(200)
                .save(provider);
    }
}
