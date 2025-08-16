package inhrtburyscoin.by.inhrtbury.datagen;

import inhrtburyscoin.by.inhrtbury.ItemsRegistry;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.RegistryObject;
import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;

public class ModRecipeProvider extends RecipeProvider {

    public ModRecipeProvider(PackOutput output) {
        super(output);
    }

    @Override
    protected void buildRecipes(@NotNull Consumer<FinishedRecipe> writer) {
        // 金币合成配方
        createCoinRecipes(writer,
                "gold",
                ItemsRegistry.GOLD_COIN,
                ItemsRegistry.FIVE_GOLD_COINS,
                ItemsRegistry.TEN_GOLD_COINS,
                ItemsRegistry.FIFTY_GOLD_COINS);

        // 铜币合成配方
        createCoinRecipes(writer,
                "copper",
                ItemsRegistry.COPPER_COIN,
                ItemsRegistry.FIVE_COPPER_COINS,
                ItemsRegistry.TEN_COPPER_COINS,
                ItemsRegistry.FIFTY_COPPER_COINS);

        // 钻石币合成配方
        createCoinRecipes(writer,
                "diamond",
                ItemsRegistry.DIAMOND_COIN,
                ItemsRegistry.FIVE_DIAMOND_COINS,
                ItemsRegistry.TEN_DIAMOND_COINS,
                ItemsRegistry.FIFTY_DIAMOND_COINS);
    }

    /**
     * 通用硬币合成配方生成方法
     * @param writer 配方写入器
     * @param type 硬币类型（用于生成唯一配方ID）
     * @param single 单个硬币
     * @param five 五个硬币
     * @param ten 十个硬币
     * @param fifty 五十个硬币
     */
    private void createCoinRecipes(Consumer<FinishedRecipe> writer,
                                   String type,
                                   RegistryObject<Item> single,
                                   RegistryObject<Item> five,
                                   RegistryObject<Item> ten,
                                   RegistryObject<Item> fifty) {

        // 确保RegistryObject已正确引用
        Item singleItem = single.get();
        Item fiveItem = five.get();
        Item tenItem = ten.get();
        Item fiftyItem = fifty.get();

        // 5个单个硬币合成1个五个硬币
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, fiveItem)
                .requires(singleItem, 5)
                .unlockedBy("has_single", has(singleItem))
                .save(writer, "five_" + type + "_coins_from_single");

        // 1个五个硬币分解为5个单个硬币
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, singleItem, 5)
                .requires(fiveItem)
                .unlockedBy("has_five", has(fiveItem))
                .save(writer, type + "_coins_from_five");

        // 2个五个硬币合成1个十个硬币
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, tenItem)
                .requires(fiveItem, 2)
                .unlockedBy("has_five", has(fiveItem))
                .save(writer, "ten_" + type + "_coins_from_five");

        // 1个十个硬币分解为2个五个硬币
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, fiveItem, 2)
                .requires(tenItem)
                .unlockedBy("has_ten", has(tenItem))
                .save(writer, "five_" + type + "_coins_from_ten");

        // 5个十个硬币合成1个五十个硬币
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, fiftyItem)
                .requires(tenItem, 5)
                .unlockedBy("has_ten", has(tenItem))
                .save(writer, "fifty_" + type + "_coins_from_ten");

        // 1个五十个硬币分解为5个十个硬币
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, tenItem, 5)
                .requires(fiftyItem)
                .unlockedBy("has_fifty", has(fiftyItem))
                .save(writer, "ten_" + type + "_coins_from_fifty");
    }
}
