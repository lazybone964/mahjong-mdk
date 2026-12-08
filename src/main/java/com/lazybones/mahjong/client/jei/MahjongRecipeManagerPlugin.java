package com.lazybones.mahjong.client.jei;

import com.lazybones.mahjong.item.custom.MahjongTrinketItem;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.recipe.IFocus;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.advanced.IRecipeManagerPlugin;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * 让 JEI 的 U（用途）认得麻将牌：
 * 在任意一张麻将牌上按 U，列出这张牌能参与的番种；
 * 通用型番种（平胡、清一色等）对任何牌都返回，相当于一个完整图鉴。
 */
public class MahjongRecipeManagerPlugin implements IRecipeManagerPlugin {

    @Override
    public <V> List<RecipeType<?>> getRecipeTypes(IFocus<V> focus) {
        if (tileId(focus) == null) return List.of();
        return List.of(MahjongJeiPlugin.PATTERN_TYPE);
    }

    @SuppressWarnings("unchecked")
    @Override
    public <T, V> List<T> getRecipes(IRecipeCategory<T> category, IFocus<V> focus) {
        if (!category.getRecipeType().getUid().equals(MahjongJeiPlugin.PATTERN_TYPE.getUid())) {
            return List.of();
        }
        // U 是“作为输入”，R 是“产出”，只在 U 上响应
        if (focus.getRole() != RecipeIngredientRole.INPUT) return List.of();

        String id = tileId(focus);
        if (id == null) return List.of();

        List<T> out = new ArrayList<>();
        for (MahjongPatterns.Pattern pattern : MahjongPatterns.all()) {
            if (pattern.generic() || pattern.tileIds().contains(id)) {
                out.add((T) pattern);
            }
        }
        return out;
    }

    @Override
    public <T> List<T> getRecipes(IRecipeCategory<T> category) {
        // 返回空表示不覆盖 JEI 自己的默认列表
        return List.of();
    }

    private static <V> String tileId(IFocus<V> focus) {
        Optional<IFocus<ItemStack>> cast = focus.checkedCast(VanillaTypes.ITEM_STACK);
        if (cast.isEmpty()) return null;
        ItemStack stack = cast.get().getTypedValue().getIngredient();
        if (stack.getItem() instanceof MahjongTrinketItem trinket) {
            return trinket.tileId;
        }
        return null;
    }
}