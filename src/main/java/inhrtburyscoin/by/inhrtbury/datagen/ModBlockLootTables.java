package inhrtburyscoin.by.inhrtbury.datagen;

import inhrtburyscoin.by.inhrtbury.BlocksRegistry;
import inhrtburyscoin.by.inhrtbury.ItemsRegistry;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.RegistryObject;
import org.jetbrains.annotations.NotNull;

import java.util.Set;

public class ModBlockLootTables extends BlockLootSubProvider {
    public ModBlockLootTables() {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags());
    }

    @Override
    protected void generate() {
        // 金硬币方块掉落
        dropSelf(BlocksRegistry.GOLD_COIN_BLOCK.get(), ItemsRegistry.GOLD_COIN.get());
        dropSelf(BlocksRegistry.FIVE_GOLD_COINS_BLOCK.get(), ItemsRegistry.FIVE_GOLD_COINS.get());
        dropSelf(BlocksRegistry.TEN_GOLD_COINS_BLOCK.get(), ItemsRegistry.TEN_GOLD_COINS.get());
        dropSelf(BlocksRegistry.FIFTY_GOLD_COINS_BLOCK.get(), ItemsRegistry.FIFTY_GOLD_COINS.get());

        // 铜硬币方块掉落
        dropSelf(BlocksRegistry.COPPER_COIN_BLOCK.get(), ItemsRegistry.COPPER_COIN.get());
        dropSelf(BlocksRegistry.FIVE_COPPER_COINS_BLOCK.get(), ItemsRegistry.FIVE_COPPER_COINS.get());
        dropSelf(BlocksRegistry.TEN_COPPER_COINS_BLOCK.get(), ItemsRegistry.TEN_COPPER_COINS.get());
        dropSelf(BlocksRegistry.FIFTY_COPPER_COINS_BLOCK.get(), ItemsRegistry.FIFTY_COPPER_COINS.get());

        // 钻石硬币方块掉落
        dropSelf(BlocksRegistry.DIAMOND_COIN_BLOCK.get(), ItemsRegistry.DIAMOND_COIN.get());
        dropSelf(BlocksRegistry.FIVE_DIAMOND_COINS_BLOCK.get(), ItemsRegistry.FIVE_DIAMOND_COINS.get());
        dropSelf(BlocksRegistry.TEN_DIAMOND_COINS_BLOCK.get(), ItemsRegistry.TEN_DIAMOND_COINS.get());
        dropSelf(BlocksRegistry.FIFTY_DIAMOND_COINS_BLOCK.get(), ItemsRegistry.FIFTY_DIAMOND_COINS.get());
    }

    // 自定义掉落方法：方块被破坏时掉落对应的硬币物品
    private void dropSelf(Block block, Item dropItem) {
        this.add(block, this.createSingleItemTable(dropItem));
    }

    @Override
    protected @NotNull Iterable<Block> getKnownBlocks() {
        // 返回所有需要生成战利品表的方块
        return BlocksRegistry.BLOCKS.getEntries().stream()
                .map(RegistryObject::get)
                .toList();
    }
}