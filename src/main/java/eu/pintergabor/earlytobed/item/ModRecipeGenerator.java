package eu.pintergabor.earlytobed.item;

import org.jetbrains.annotations.Contract;
import org.jspecify.annotations.NonNull;

import net.minecraft.advancements.Advancement;
import net.minecraft.core.registries.MultiRegistryBootstrap;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.crafting.Recipe;


public final class ModRecipeGenerator extends RecipeProvider {

	public ModRecipeGenerator(
		final BootstrapContext<Recipe<?>> recipes,
		final BootstrapContext<Advancement> advancements
	) {
		super(recipes, advancements);
	}

	@Contract(value = " -> new", pure = true)
	public static @NonNull MultiRegistryBootstrap create() {
		return RecipeProvider.asBootstrap(ModRecipeGenerator::new);
	}

	/**
	 * Generate recipes.
	 */
	@Override
	public void buildRecipes() {
		shaped(RecipeCategory.TOOLS, ModItems.WOODEN_BUCKET_ITEM)
			.pattern("   ")
			.pattern("W W")
			.pattern(" W ")
			.define('W', ItemTags.LOGS)
			.unlockedBy("has_" + ItemTags.LOGS, has(ItemTags.LOGS))
			.save(output);
		shaped(RecipeCategory.TOOLS, ModItems.WOODEN_SHEARS_ITEM)
			.pattern("   ")
			.pattern(" W ")
			.pattern("W  ")
			.define('W', ItemTags.LOGS)
			.unlockedBy("has_" + ItemTags.LOGS, has(ItemTags.LOGS))
			.save(output);
	}
}
