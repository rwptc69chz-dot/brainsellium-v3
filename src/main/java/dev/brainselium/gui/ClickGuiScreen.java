package dev.brainselium.gui;

import dev.brainselium.BrainseliumClient;
import dev.brainselium.module.Category;
import dev.brainselium.module.Module;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class ClickGuiScreen extends Screen {
    private static final int WIDTH = 90;
    private static final int ROW = 16;
    private static final Set<Category> collapsed = new HashSet<>();

    public ClickGuiScreen() {
        super(Text.literal("ClickGUI"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        int x = 20;
        for (Category category : Category.values()) {
            drawRow(context, x, 20, category.getDisplayName(), 0xFF5E35B1);
            if (!collapsed.contains(category)) {
                int y = 20 + ROW;
                for (Module module : BrainseliumClient.modules.getModules(category)) {
                    drawRow(context, x, y, module.getLabel(), module.isEnabled() ? 0xFF7E57C2 : 0xCC202020);
                    y += ROW;
                }
            }
            x += WIDTH + 10;
        }
    }

    private void drawRow(DrawContext context, int x, int y, String label, int color) {
        context.fill(x, y, x + WIDTH, y + ROW, color);
        context.drawTextWithShadow(textRenderer, label, x + 5, y + 4, 0xFFFFFFFF);
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        int x = 20;
        for (Category category : Category.values()) {
            if (click.x() >= x && click.x() < x + WIDTH && click.y() >= 20) {
                int row = (int) ((click.y() - 20) / ROW);
                if (row == 0) {
                    if (!collapsed.remove(category)) {
                        collapsed.add(category);
                    }
                    return true;
                }
                List<Module> list = BrainseliumClient.modules.getModules(category);
                if (!collapsed.contains(category) && row <= list.size()) {
                    if (click.button() == 1) {
                        list.get(row - 1).onRightClick();
                    } else {
                        list.get(row - 1).toggle();
                    }
                    return true;
                }
            }
            x += WIDTH + 10;
        }
        return super.mouseClicked(click, doubled);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
