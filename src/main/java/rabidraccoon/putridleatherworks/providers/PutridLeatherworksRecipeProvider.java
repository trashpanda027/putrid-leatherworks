package rabidraccoon.putridleatherworks.providers;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import rabidraccoon.putridleatherworks.PutridLeatherworks;

import java.util.concurrent.CompletableFuture;

public class PutridLeatherworksRecipeProvider extends FabricRecipeProvider {
    public PutridLeatherworksRecipeProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void buildRecipes(RecipeOutput exporter) {
        SimpleCookingRecipeBuilder.smoking(
                Ingredient.of(Items.ROTTEN_FLESH),
                RecipeCategory.MISC,
                Items.LEATHER,
                0.35f,
                100
        )
                .unlockedBy("has_rotten_flesh", has(Items.ROTTEN_FLESH))
                .save(exporter, ResourceLocation.fromNamespaceAndPath(PutridLeatherworks.MOD_ID, "leather_from_smoking_rotten_flesh"));
    }

    @Override
    public String getName() {
        return "PutridLeatherworksRecipeProvider";
    }
}
