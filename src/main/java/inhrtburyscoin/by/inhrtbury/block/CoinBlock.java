package inhrtburyscoin.by.inhrtbury.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;

public class CoinBlock extends Block {
    // 不同数量硬币的碰撞箱高度（单位：方块比例，16像素=1方块）
    private static final float SINGLE_HEIGHT = 1.0f / 16.0f;
    private static final float FIVE_HEIGHT = 1.0f / 16.0f;
    private static final float TEN_HEIGHT = 2.0f / 16.0f;
    private static final float FIFTY_HEIGHT = 10.0f / 16.0f;

    private final VoxelShape shape;

    public CoinBlock(Properties properties, int value) {
        super(properties);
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
}