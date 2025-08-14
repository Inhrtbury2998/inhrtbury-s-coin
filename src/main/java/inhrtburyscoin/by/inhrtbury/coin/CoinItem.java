package inhrtburyscoin.by.inhrtbury.coin;

import inhrtburyscoin.by.inhrtbury.util.CoinPlacementHelper;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.BlockHitResult;

public class CoinItem extends Item {
    private final CoinType coinType;
    private final int value;
    private final Block correspondingBlock; // 对应的方块

    public CoinItem(Properties properties, CoinType coinType, int value, Block correspondingBlock) {
        super(properties);
        this.coinType = coinType;
        this.value = value;
        this.correspondingBlock = correspondingBlock;
    }

    public CoinType getCoinType() {
        return coinType;
    }

    public int getValue() {
        return value;
    }

    public Block getCorrespondingBlock() {
        return correspondingBlock;
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        // 1. 修复 getHitResult() 访问权限问题：通过 context 重建 BlockHitResult
        BlockHitResult hitResult = new BlockHitResult(
                context.getClickLocation(), // 点击位置
                context.getClickedFace(),   // 点击的方块面
                context.getClickedPos(),    // 点击的方块坐标
                false                       // 是否在方块内部
        );

        // 2. 修复 player 可能为 null 的问题：添加 null 检查
        Player player = context.getPlayer();
        if (player == null) {
            return InteractionResult.PASS; // 无玩家时不处理
        }

        InteractionResult result = CoinPlacementHelper.tryPlaceCoin(
                context.getItemInHand(),
                context.getLevel(),
                context.getClickedPos(),
                player,
                context.getHand(),
                hitResult,
                this.correspondingBlock
        );

        return result != InteractionResult.PASS ? result : super.useOn(context);
    }
}