package wfg.native_ui.ui.event;

import java.util.ArrayList;

import com.fs.starfarer.api.ui.UIComponentAPI;

public final class UIEventBus {
    private UIEventBus() {}

    private static final ArrayList<UILifecycleListener> sListeners = new ArrayList<>();

    public static final void addListener(final UILifecycleListener l) {
        if (!sListeners.contains(l)) sListeners.add(l);
    }

    public static final void removeListener(final UILifecycleListener l) {
        sListeners.remove(l);
    }

    public static final void fireAttached(final UIComponentAPI panel) {
        final String id = extractId(panel);
        sListeners.forEach(l -> l.panelAttached(panel, id));
    }

    public static final void fireDetached(final UIComponentAPI panel) {
        final String id = extractId(panel);
        sListeners.forEach(l -> l.panelDetached(panel, id));
    }

    public static final void fireRefreshed(final UIComponentAPI panel) {
        final String id = extractId(panel);
        sListeners.forEach(l -> l.panelRefreshed(panel, id));
    }

    private static final String extractId(final UIComponentAPI panel) {
        if (panel instanceof IdentifiedPanel ip) {
            return ip.getPanelId();
        }
        return null;
    }
}