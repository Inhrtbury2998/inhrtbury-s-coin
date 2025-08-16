package inhrtburyscoin.by.inhrtbury.block;

import inhrtburyscoin.by.inhrtbury.coin.CoinType;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraftforge.registries.ForgeRegistries;
import org.jetbrains.annotations.NotNull;

public class CoinBlock extends Block {
    // 不同数量硬币的碰撞箱高度（单位：方块比例，16像素=1方块）
    private static final float SINGLE_HEIGHT = 1.0f / 16.0f;
    private static final float FIVE_HEIGHT = 1.0f / 16.0f;
    private static final float TEN_HEIGHT = 2.0f / 16.0f;
    private static final float FIFTY_HEIGHT = 10.0f / 16.0f;

    private final VoxelShape shape;
    private final CoinType coinType;
    private final int value;

    public CoinBlock(Properties properties, int value, CoinType coinType) {
        super(properties);
        this.coinType = coinType;
        this.value = value;
        // 根据硬币数量设置碰撞箱
        switch (value) {
            case 5:
                shape = Shapes.box(0, 0, 0, 1, FIVE_HEIGHT, 1);
                break;
            case 10:
                shape = Shapes.box(0, 0, 0, 1, TEN_HEIGHT, 1);
                break;
            case 50:
                shape = Shapes.box(0, 0, 0, 1, FIFTY_HEIGHT, 1);
                break;
            default: // 1个硬币
                shape = Shapes.box(0, 0, 0, 1, SINGLE_HEIGHT, 1);
        }
    }

    @Override
    public @NotNull VoxelShape getShape(@NotNull BlockState state,
                                        @NotNull BlockGetter level,
                                        @NotNull BlockPos pos,
                                        @NotNull CollisionContext context) {
        return shape;
    }
    // 重写：中键点击时返回对应的硬币物品
    @Override
    public @NotNull ItemStack getCloneItemStack(@NotNull BlockGetter level,
                                                @NotNull BlockPos pos,
                                                @NotNull BlockState state) {
        String itemName = switch (coinType) {
            case COPPER -> switch (value) {
                case 5 -> "five_copper_coins";
                case 10 -> "ten_copper_coins";
                case 50 -> "fifty_copper_coins";
                default -> "copper_coin";
            };
            case GOLD -> switch (value) {
                case 5 -> "five_gold_coins";
                case 10 -> "ten_gold_coins";
                case 50 -> "fifty_gold_coins";
                default -> "gold_coin";
            };
            case DIAMOND -> switch (value) {
                case 5 -> "five_diamond_coins";
                case 10 -> "ten_diamond_coins";
                case 50 -> "fifty_diamond_coins";
                default -> "diamond_coin";
            };
        };
        // 从注册表中获取对应物品
        ResourceLocation itemLocation = ResourceLocation.parse("inhrtburyscoin:" + itemName);
        Item coinItem = ForgeRegistries.ITEMS.getValue(itemLocation);

        if (coinItem != null) {
            return new ItemStack(coinItem);
        } else {
            // 找不到物品时返回空气，避免崩溃
            return ItemStack.EMPTY;
        }
    }
}