package dev.brainselium.module.modules;

import dev.brainselium.BrainseliumClient;
import dev.brainselium.module.Category;
import dev.brainselium.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public class WatermarkModule extends Module {

    public WatermarkModule() {
        super("Watermark", Category.RENDER);
        setEnabled(true);
    }

    @Override
    public void renderHud(DrawContext context) {
        context.drawTextWithShadow(MinecraftClient.getInstance().textRenderer,
                BrainseliumClient.NAME + " " + BrainseliumClient.VERSION, 4, 4, 0xFFB388FF);
    }
}
