package inhrtburyscoin.by.inhrtbury.bundle;

import inhrtburyscoin.by.inhrtbury.ItemsRegistry;
import inhrtburyscoin.by.inhrtbury.coin.CoinType;

public class DiamondCoinBundleItem extends CoinBundleItem {
    public DiamondCoinBundleItem(Properties properties) {
        super(properties,
                CoinType.DIAMOND,
                0x00BFFF, // 钻石蓝
                ItemsRegistry.FIFTY_DIAMOND_COINS,
                ItemsRegistry.TEN_DIAMOND_COINS,
                ItemsRegistry.FIVE_DIAMOND_COINS,
                ItemsRegistry.DIAMOND_COIN);
    }
}