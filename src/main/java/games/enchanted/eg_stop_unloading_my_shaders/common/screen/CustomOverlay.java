package games.enchanted.eg_stop_unloading_my_shaders.common.screen;

import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.input.MouseButtonEvent;

public abstract class CustomOverlay implements Renderable {
    boolean onScroll(double mouseX, double mouseY, double scrollX, double scrollY) {
        return false;
    }

    boolean onClick(MouseButtonEvent mouseButtonEvent) {
        return false;
    }

    public void tick() {}
}
