package dev.brainselium.module;

import dev.brainselium.module.modules.FullbrightModule;
import dev.brainselium.module.modules.ReachModule;
import dev.brainselium.module.modules.EspModule;
import dev.brainselium.module.modules.StorageEspModule;
import dev.brainselium.module.modules.SprintModule;
import dev.brainselium.module.modules.WatermarkModule;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public class ModuleManager {
    private final List<Module> modules = new ArrayList<>();

    public ModuleManager() {
        modules.add(new SprintModule());
        modules.add(new FullbrightModule());
        modules.add(new ReachModule());
        modules.add(new EspModule());
        modules.add(new StorageEspModule());
        modules.add(new WatermarkModule());
    }

    public List<Module> getModules() {
        return modules;
    }

    public List<Module> getModules(Category category) {
        List<Module> filtered = new ArrayList<>();
        for (Module module : modules) {
            if (module.getCategory() == category) {
                filtered.add(module);
            }
        }
        return filtered;
    }

    public void onTick() {
        if (MinecraftClient.getInstance().player == null) {
            return;
        }
        for (Module module : modules) {
            if (isActive(module)) {
                module.onTick();
            }
        }
    }

    private boolean isActive(Module module) {
        return module.isEnabled()
                && (!module.isAdminOnly() || isAdmin());
    }

    // The server only sends admin commands to players who are allowed to use them.
    private boolean isAdmin() {
        MinecraftClient client = MinecraftClient.getInstance();
        return client.player != null
                && client.player.networkHandler.getCommandDispatcher().getRoot().getChild("attribute") != null;
    }

    public void renderWorld() {
        if (MinecraftClient.getInstance().world == null) {
            return;
        }
        for (Module module : modules) {
            if (isActive(module)) {
                module.renderWorld();
            }
        }
    }

    public void renderHud(DrawContext context) {
        for (Module module : modules) {
            if (module.isEnabled()) {
                module.renderHud(context);
            }
        }
    }
}
