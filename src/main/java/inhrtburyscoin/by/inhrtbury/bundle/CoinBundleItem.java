package inhrtburyscoin.by.inhrtbury.bundle;

import inhrtburyscoin.by.inhrtbury.ItemsRegistry;
import inhrtburyscoin.by.inhrtbury.coin.CoinType;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import java.util.function.Supplier;

public abstract class CoinBundleItem extends BundleItem {
    private static final int WITHDRAW_AMOUNT = 1000;
    private final CoinType coinType;
    private final int barColor;
    private final Supplier<Item> fiftyCoinSupplier;
    private final Supplier<Item> tenCoinSupplier;
    private final Supplier<Item> fiveCoinSupplier;
    private final Supplier<Item> singleCoinSupplier;

    public CoinBundleItem(Properties properties,
                          CoinType coinType,
                          int barColor,
                          Supplier<Item> fiftyCoinSupplier,
                          Supplier<Item> tenCoinSupplier,
                          Supplier<Item> fiveCoinSupplier,
                          Supplier<Item> singleCoinSupplier) {
        super(properties);
        this.coinType = coinType;
        this.barColor = barColor;
        this.fiftyCoinSupplier = fiftyCoinSupplier;
        this.tenCoinSupplier = tenCoinSupplier;
        this.fiveCoinSupplier = fiveCoinSupplier;
        this.singleCoinSupplier = singleCoinSupplier;
    }

    @Override
    public boolean isBarVisible(@NotNull ItemStack stack) {
        return true;
    }

    @Override
    public int getBarWidth(@NotNull ItemStack stack) {
        int stored = getStoredCoins(stack);
        float ratio = stored / (float) MAX_COINS;
        return Math.round(13.0F * ratio);
    }

    @Override
    public int getBarColor(@NotNull ItemStack stack) {
        return barColor;
    }

    @Override
    protected InteractionResultHolder<ItemStack> depositCoins(Player player, ItemStack bundle) {
        int stored = getStoredCoins(bundle);
        int availableSpace = MAX_COINS - stored;

        if (availableSpace <= 0) {
            player.displayClientMessage(Component.translatable("bundle.inhrtburyscoin.full"), true);
            return InteractionResultHolder.fail(bundle);
        }

        int coinsInInventory = getCoinsInInventory(player, coinType);
        if (coinsInInventory <= 0) {
            player.displayClientMessage(Component.translatable("bundle.inhrtburyscoin.no_coins"), true);
            return InteractionResultHolder.fail(bundle);
        }

        int toDeposit = Math.min(availableSpace, coinsInInventory);
        removeCoinsFromInventory(player, toDeposit, coinType);
        setStoredCoins(bundle, stored + toDeposit);

        player.displayClientMessage(
                Component.translatable("bundle.inhrtburyscoin.deposited", toDeposit),
                true
        );
        return InteractionResultHolder.success(bundle);
    }

    private void handleCoins(Player player, int amount, int coinValue, Supplier<Item> coinSupplier) {
        if (amount < coinValue) return;

        int count = amount / coinValue;
        Item coinItem = coinSupplier.get();
        ItemStack stack = new ItemStack(coinItem, count);

        if (!player.addItem(stack)) {
            player.drop(stack, false);
        }
    }

    @Override
    protected InteractionResultHolder<ItemStack> withdrawCoins(Player player, ItemStack bundle) {
        int stored = getStoredCoins(bundle);
        if (stored <= 0) {
            player.displayClientMessage(Component.translatable("bundle.inhrtburyscoin.empty"), true);
            return InteractionResultHolder.fail(bundle);
        }

        int toWithdraw = Math.min(stored, WITHDRAW_AMOUNT);
        setStoredCoins(bundle, stored - toWithdraw);
        int remaining = toWithdraw;

        // 优先使用大面额硬币
        handleCoins(player, remaining, 50, fiftyCoinSupplier);
        remaining %= 50;

        if (remaining >= 10) {
            handleCoins(player, remaining, 10, tenCoinSupplier);
            remaining %= 10;
        }

        if (remaining >= 5) {
            handleCoins(player, remaining, 5, fiveCoinSupplier);
            remaining %= 5;
        }

        if (remaining > 0) {
            handleCoins(player, remaining, 1, singleCoinSupplier);
        }

        player.displayClientMessage(
                Component.translatable("bundle.inhrtburyscoin.withdrawn", toWithdraw),
                true
        );
        return InteractionResultHolder.success(bundle);
    }
}