package com.lazybones.mahjong.client.jei;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.registration.IAdvancedRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.resources.ResourceLocation;

/**
 * JEI 入口。整个包只在 JEI 存在时才被加载，主模组不依赖 JEI。
 */
@JeiPlugin
public class MahjongJeiPlugin implements IModPlugin {

    public static final RecipeType<MahjongPatterns.Pattern> PATTERN_TYPE =
            RecipeType.create("mahjong", "pattern", MahjongPatterns.Pattern.class);

    @Override
    public ResourceLocation getPluginUid() {
        return new ResourceLocation("mahjong", "jei_plugin");
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        registration.addRecipeCategories(
                new MahjongPatternCategory(registration.getJeiHelpers().getGuiHelper()));
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        registration.addRecipes(PATTERN_TYPE, MahjongPatterns.all());
    }

    @Override
    public void registerAdvanced(IAdvancedRegistration registration) {
        registration.addRecipeManagerPlugin(new MahjongRecipeManagerPlugin());
    }
}