package inhrtburyscoin.by.inhrtbury.bundle;

import inhrtburyscoin.by.inhrtbury.ItemsRegistry;
import inhrtburyscoin.by.inhrtbury.coin.CoinType;

public class CopperCoinBundleItem extends CoinBundleItem {
    public CopperCoinBundleItem(Properties properties) {
        super(properties,
                CoinType.COPPER,
                0xFFA500, // 铜橙色
                ItemsRegistry.FIFTY_COPPER_COINS,
                ItemsRegistry.TEN_COPPER_COINS,
                ItemsRegistry.FIVE_COPPER_COINS,
                ItemsRegistry.COPPER_COIN);
    }
}