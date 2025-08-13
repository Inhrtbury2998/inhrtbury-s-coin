package inhrtburyscoin.by.inhrtbury.bundle;

import inhrtburyscoin.by.inhrtbury.InhrtburysCoinMod;
import inhrtburyscoin.by.inhrtbury.ItemsRegistry;
import inhrtburyscoin.by.inhrtbury.coin.CoinType;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.function.Supplier;


public class GoldCoinBundleItem extends BundleItem {
    private static final int WITHDRAW_AMOUNT = 1000;

    public GoldCoinBundleItem(Properties properties) {
        super(properties);
    }
    @Override
    public boolean isBarVisible(@NotNull ItemStack stack) {
        // 总是显示耐久条（库存指示器）
        return true;
    }

    @Override
    public int getBarWidth(@NotNull ItemStack stack) {
        // 计算耐久条宽度（基于库存量）
        int stored = getStoredCoins(stack);
        float ratio = stored / (float) MAX_COINS;
        return Math.round(13.0F * ratio);
    }

    @Override
    public int getBarColor(@NotNull ItemStack stack) {
        // 使用金色耐久条
        return 0xFFD700; // 金色
    }

    @Override
    protected InteractionResultHolder<ItemStack> depositCoins(Player player, ItemStack bundle) {
        int stored = getStoredCoins(bundle);
        int availableSpace = MAX_COINS - stored;

        if (availableSpace <= 0) {
            player.displayClientMessage(Component.translatable("bundle.inhrtburyscoin.full"), true);
            return InteractionResultHolder.fail(bundle);
        }

        int coinsInInventory = getCoinsInInventory(player, CoinType.GOLD);
        if (coinsInInventory <= 0) {
            player.displayClientMessage(Component.translatable("bundle.inhrtburyscoin.no_coins"), true);
            return InteractionResultHolder.fail(bundle);
        }

        int toDeposit = Math.min(availableSpace, Math.min(coinsInInventory, MAX_COINS));
        removeCoinsFromInventory(player, toDeposit, CoinType.GOLD);
        setStoredCoins(bundle, stored + toDeposit);
        InhrtburysCoinMod.LOGGER.info("toDeposit:" + toDeposit);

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

        // 优先使用大面额硬币
        int remaining = toWithdraw;

        // 50金币硬币
        handleCoins(player, remaining, 50, ItemsRegistry.FIFTY_GOLD_COINS);
        remaining %= 50;

        if (remaining >= 10) {
            handleCoins(player, remaining, 10, ItemsRegistry.TEN_GOLD_COINS);
            remaining %= 10;
        }

        if (remaining >= 5) {
            handleCoins(player, remaining, 5, ItemsRegistry.FIVE_GOLD_COINS);
            remaining %= 5;
        }

        if (remaining > 0) {
            handleCoins(player, remaining, 1, ItemsRegistry.GOLD_COIN);
        }

        player.displayClientMessage(
                Component.translatable("bundle.inhrtburyscoin.withdrawn", toWithdraw),
                true
        );

        return InteractionResultHolder.success(bundle);
    }
}
