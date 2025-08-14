package inhrtburyscoin.by.inhrtbury.util;

import inhrtburyscoin.by.inhrtbury.coin.CoinItem;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

public class CoinPlacementHelper {

    public static InteractionResult tryPlaceCoin(
            ItemStack stack,
            Level level,
            BlockPos clickedPos,
            Player player,
            InteractionHand hand,
            BlockHitResult hit,
            Block correspondingBlock
    ) {
        // 检查是否是硬币物品
        if (!(stack.getItem() instanceof CoinItem)) {
            return InteractionResult.PASS;
        }

        // 检查是否按下Shift键
        if (!player.isShiftKeyDown()) {
            return InteractionResult.PASS;
        }

        // 获取被点击的方块状态
        BlockState state = level.getBlockState(clickedPos);

        // 修改点：检查方块的上表面是否完整（solid）且点击的是上表面
        if (state.isFaceSturdy(level, clickedPos, Direction.UP) && hit.getDirection() == Direction.UP) {
            // 计算放置位置（方块上表面）
            BlockPos placePos = clickedPos.above();

            // 检查放置位置是否为空
            if (level.isEmptyBlock(placePos)) {
                // 放置方块
                level.setBlockAndUpdate(placePos, correspondingBlock.defaultBlockState());

                // 减少物品数量（创造模式不消耗）
                if (!player.getAbilities().instabuild) {
                    stack.shrink(1);
                }

                // 播放放置音效
                level.playSound(
                        player,
                        placePos,
                        correspondingBlock.getSoundType(correspondingBlock.defaultBlockState()).getPlaceSound(),
                        net.minecraft.sounds.SoundSource.BLOCKS,
                        1.0F,
                        1.0F
                );
                return InteractionResult.SUCCESS;
            }
        }

        return InteractionResult.PASS;
    }
}