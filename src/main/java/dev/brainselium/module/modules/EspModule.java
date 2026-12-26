package dev.brainselium.module.modules;

import dev.brainselium.module.Category;
import dev.brainselium.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.DrawStyle;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.debug.gizmo.GizmoDrawing;

public class EspModule extends Module {

    public EspModule() {
        super("ESP", Category.RENDER);
    }

    @Override
    public boolean isAdminOnly() {
        return true;
    }

    @Override
    public void renderWorld() {
        MinecraftClient client = MinecraftClient.getInstance();
        float progress = client.getRenderTickCounter().getTickProgress(false);
        for (Entity entity : client.world.getEntities()) {
            if (entity instanceof LivingEntity && entity != client.player) {
                Vec3d offset = entity.getLerpedPos(progress).subtract(entity.getEntityPos());
                Box box = entity.getBoundingBox().offset(offset);
                GizmoDrawing.box(box, DrawStyle.filledAndStroked(0xFFFF5555, 2.0f, 0x40FF5555))
                        .ignoreOcclusion();
            }
        }
    }
}
