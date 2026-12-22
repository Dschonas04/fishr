// Autor: Dschonas04 (https://github.com/Dschonas04): Fishr, Weiterführung von Atzen (jojiuchiha03)

package io.github.dschonas04.fishr.block;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * Köderreuse (nach der Elritzenfalle aus You Need Bait): Ins Wasser gestellt, füllt sie sich
 * langsam mit Köderfischen, in Flüssen, Seen und Sümpfen auch mit Blutegeln. Rechtsklick leert sie.
 */
public final class BaitTrapBlock extends WaterloggedEntityBlock {
    private static final VoxelShape SHAPE = Block.box(3, 0, 1, 13, 8, 15);

    public BaitTrapBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected VoxelShape getShape(
            BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new BaitTrapBlockEntity(pos, state);
    }

    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(
            Level level, BlockState state, BlockEntityType<T> type) {
        return level.isClientSide()
                ? null
                : createTickerHelper(type, FishrBlocks.BAIT_TRAP_ENTITY, BaitTrapBlockEntity::tick);
    }

    @Override
    protected InteractionResult useWithoutItem(
            BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!(level.getBlockEntity(pos) instanceof BaitTrapBlockEntity trap))
            return InteractionResult.PASS;
        if (player instanceof ServerPlayer serverPlayer) trap.empty(serverPlayer);
        return InteractionResult.SUCCESS;
    }
}
