package com.lazybones.mahjong.client.jei;

import com.lazybones.mahjong.item.ModItems;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;

/**
 * 牌型图鉴的一页：上方画出需要的牌（带张数），下方写凑法与效果。
 */
public class MahjongPatternCategory implements IRecipeCategory<MahjongPatterns.Pattern> {

    private static final int WIDTH = 156;
    private static final int HEIGHT = 122;
    private static final int COLS = 7;
    private static final int CELL = 18;

    private final IDrawable background;
    private final IDrawable icon;

    public MahjongPatternCategory(IGuiHelper helper) {
        this.background = helper.createBlankDrawable(WIDTH, HEIGHT);
        this.icon = helper.createDrawableItemStack(new ItemStack(ModItems.TIAO_1.get()));
    }

    @Override
    public RecipeType<MahjongPatterns.Pattern> getRecipeType() {
        return MahjongJeiPlugin.PATTERN_TYPE;
    }

    @Override
    public Component getTitle() {
        // 直接返回字面量：JEI 注册 category 的时机可能早于语言资源加载，
        // 用 translatable 会被解析成原始键显示出来。
        return Component.literal("麻将牌型图鉴");
    }

    @Override
    public IDrawable getBackground() {
        return background;
    }

    @Override
    public IDrawable getIcon() {
        return icon;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, MahjongPatterns.Pattern recipe, IFocusGroup focuses) {
        List<ItemStack> stacks = recipe.display();
        for (int i = 0; i < stacks.size(); i++) {
            ItemStack stack = stacks.get(i);
            builder.addSlot(RecipeIngredientRole.RENDER_ONLY, 4 + (i % COLS) * CELL, 2 + (i / COLS) * CELL)
                    .addItemStack(new ItemStack(stack.getItem(), stack.getCount()));
        }
    }

    @Override
    public void draw(MahjongPatterns.Pattern recipe, IRecipeSlotsView slotsView, GuiGraphics gui,
                     double mouseX, double mouseY) {
        Font font = Minecraft.getInstance().font;
        int y = 44;

        String prefix = recipe.kind() == MahjongPatterns.Kind.SET ? "【套装】" : "【番种】";
        gui.drawString(font, prefix + recipe.name(), 4, y, 0x8B2E00, false);
        y += 11;

        gui.drawString(font, "共 " + recipe.totalTiles() + " 张", 4, y, 0x555555, false);
        y += 10;

        for (String line : wrap(recipe.composition(), WIDTH - 8, font)) {
            gui.drawString(font, line, 4, y, 0x222222, false);
            y += 9;
        }

        y += 2;
        for (String line : wrap("效果：" + recipe.effect(), WIDTH - 8, font)) {
            gui.drawString(font, line, 4, y, 0x1F6B1F, false);
            y += 9;
        }
    }

    @Override
    public ResourceLocation getRegistryName(MahjongPatterns.Pattern recipe) {
        return new ResourceLocation("mahjong", recipe.id());
    }

    /** 按像素宽度折行，中文按全角计算由 font.width 处理 */
    private static List<String> wrap(String text, int maxWidth, Font font) {
        List<String> lines = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == '\n') {
                lines.add(current.toString());
                current.setLength(0);
                continue;
            }
            if (current.length() > 0 && font.width(current.toString() + c) > maxWidth) {
                lines.add(current.toString());
                current.setLength(0);
            }
            current.append(c);
        }
        if (current.length() > 0) lines.add(current.toString());
        return lines;
    }
}