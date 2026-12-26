package dev.brainselium.module.modules;

import dev.brainselium.module.Category;
import dev.brainselium.module.Module;
import net.minecraft.block.entity.BarrelBlockEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.block.entity.EnderChestBlockEntity;
import net.minecraft.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.DrawStyle;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.debug.gizmo.GizmoDrawing;

public class StorageEspModule extends Module {
    private static final int RADIUS = 4;

    public StorageEspModule() {
        super("Storage ESP", Category.RENDER);
    }

    @Override
    public boolean isAdminOnly() {
        return true;
    }

    @Override
    public void renderWorld() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) {
            return;
        }
        ChunkPos center = client.player.getChunkPos();
        for (int x = center.x - RADIUS; x <= center.x + RADIUS; x++) {
            for (int z = center.z - RADIUS; z <= center.z + RADIUS; z++) {
                for (BlockEntity entity : client.world.getChunk(x, z).getBlockEntities().values()) {
                    draw(entity);
                }
            }
        }
    }

    private void draw(BlockEntity entity) {
        int color;
        if (entity instanceof ChestBlockEntity) {
            color = 0xFFAA00;
        } else if (entity instanceof BarrelBlockEntity) {
            color = 0xAA7744;
        } else if (entity instanceof EnderChestBlockEntity) {
            color = 0xAA00FF;
        } else if (entity instanceof ShulkerBoxBlockEntity) {
            color = 0xFF55FF;
        } else {
            return;
        }
        GizmoDrawing.box(entity.getPos(), DrawStyle.filledAndStroked(0xFF000000 | color, 2.0f, 0x40000000 | color))
                .ignoreOcclusion();
    }
}
