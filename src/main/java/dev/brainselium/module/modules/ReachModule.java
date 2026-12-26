package dev.brainselium.module.modules;

import dev.brainselium.module.Category;
import dev.brainselium.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;

public class ReachModule extends Module {
    private double range = 6.0;
    private double applied;
    private ClientPlayerEntity appliedTo;

    public ReachModule() {
        super("Reach", Category.MISC);
    }

    @Override
    public boolean isAdminOnly() {
        return true;
    }

    @Override
    public String getLabel() {
        return "Reach " + range;
    }

    @Override
    public void onRightClick() {
        range = range >= 6.0 ? 4.5 : range + 0.5;
    }

    @Override
    public void onTick() {
        ClientPlayerEntity player = MinecraftClient.getInstance().player;
        if (player != appliedTo || range != applied) {
            send("block_interaction_range base set " + range);
            send("entity_interaction_range base set " + range);
            appliedTo = player;
            applied = range;
        }
    }

    @Override
    public void onDisable() {
        if (appliedTo != null && MinecraftClient.getInstance().player != null) {
            send("block_interaction_range base reset");
            send("entity_interaction_range base reset");
        }
        appliedTo = null;
    }

    private void send(String change) {
        MinecraftClient.getInstance().player.networkHandler.sendChatCommand("attribute @s minecraft:" + change);
    }
}
