package inhrtburyscoin.by.inhrtbury;

import inhrtburyscoin.by.inhrtbury.block.CoinBlock;
import inhrtburyscoin.by.inhrtbury.coin.CoinType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class BlocksRegistry {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, InhrtburysCoinMod.MODID);

    // 金硬币方块
    public static final RegistryObject<Block> GOLD_COIN_BLOCK = BLOCKS.register("gold_coin_block",
            () -> new CoinBlock(BlockBehaviour.Properties.of().noOcclusion().strength(0.1f), 1, CoinType.GOLD));
    public static final RegistryObject<Block> FIVE_GOLD_COINS_BLOCK = BLOCKS.register("five_gold_coins_block",
            () -> new CoinBlock(BlockBehaviour.Properties.of().noOcclusion().strength(0.1f), 5, CoinType.GOLD));
    public static final RegistryObject<Block> TEN_GOLD_COINS_BLOCK = BLOCKS.register("ten_gold_coins_block",
            () -> new CoinBlock(BlockBehaviour.Properties.of().noOcclusion().strength(0.1f), 10, CoinType.GOLD));
    public static final RegistryObject<Block> FIFTY_GOLD_COINS_BLOCK = BLOCKS.register("fifty_gold_coins_block",
            () -> new CoinBlock(BlockBehaviour.Properties.of().noOcclusion().strength(0.1f), 50, CoinType.GOLD));

    // 铜硬币方块
    public static final RegistryObject<Block> COPPER_COIN_BLOCK = BLOCKS.register("copper_coin_block",
            () -> new CoinBlock(BlockBehaviour.Properties.of().noOcclusion().strength(0.1f), 1, CoinType.COPPER));
    public static final RegistryObject<Block> FIVE_COPPER_COINS_BLOCK = BLOCKS.register("five_copper_coins_block",
            () -> new CoinBlock(BlockBehaviour.Properties.of().noOcclusion().strength(0.1f), 5, CoinType.COPPER));
    public static final RegistryObject<Block> TEN_COPPER_COINS_BLOCK = BLOCKS.register("ten_copper_coins_block",
            () -> new CoinBlock(BlockBehaviour.Properties.of().noOcclusion().strength(0.1f), 10, CoinType.COPPER));
    public static final RegistryObject<Block> FIFTY_COPPER_COINS_BLOCK = BLOCKS.register("fifty_copper_coins_block",
            () -> new CoinBlock(BlockBehaviour.Properties.of().noOcclusion().strength(0.1f), 50, CoinType.COPPER));

    // 钻石硬币方块
    public static final RegistryObject<Block> DIAMOND_COIN_BLOCK = BLOCKS.register("diamond_coin_block",
            () -> new CoinBlock(BlockBehaviour.Properties.of().noOcclusion().strength(0.1f), 1, CoinType.DIAMOND));
    public static final RegistryObject<Block> FIVE_DIAMOND_COINS_BLOCK = BLOCKS.register("five_diamond_coins_block",
            () -> new CoinBlock(BlockBehaviour.Properties.of().noOcclusion().strength(0.1f), 5, CoinType.DIAMOND));
    public static final RegistryObject<Block> TEN_DIAMOND_COINS_BLOCK = BLOCKS.register("ten_diamond_coins_block",
            () -> new CoinBlock(BlockBehaviour.Properties.of().noOcclusion().strength(0.1f), 10, CoinType.DIAMOND));
    public static final RegistryObject<Block> FIFTY_DIAMOND_COINS_BLOCK = BLOCKS.register("fifty_diamond_coins_block",
            () -> new CoinBlock(BlockBehaviour.Properties.of().noOcclusion().strength(0.1f), 50, CoinType.DIAMOND));
}
