package inhrtburyscoin.by.inhrtbury.bundle;

import inhrtburyscoin.by.inhrtbury.ItemsRegistry;
import inhrtburyscoin.by.inhrtbury.coin.CoinType;

public class GoldCoinBundleItem extends CoinBundleItem {
    public GoldCoinBundleItem(Properties properties) {
        super(properties,
                CoinType.GOLD,
                0xFFD700, // 金色
                ItemsRegistry.FIFTY_GOLD_COINS,
                ItemsRegistry.TEN_GOLD_COINS,
                ItemsRegistry.FIVE_GOLD_COINS,
                ItemsRegistry.GOLD_COIN);
    }
}