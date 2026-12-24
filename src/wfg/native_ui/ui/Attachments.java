package wfg.native_ui.ui;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.CoreUIAPI;
import com.fs.starfarer.api.campaign.InteractionDialogAPI;
import com.fs.starfarer.api.ui.UIPanelAPI;
import com.fs.starfarer.campaign.CampaignState;
import com.fs.starfarer.combat.CombatState;
import com.fs.starfarer.title.TitleScreenState;
import com.fs.state.AppDriver;
import com.fs.state.AppState;

import rolflectionlib.util.RolfLectionUtil;

/**
 * Utility class providing access points to UI elements across different game contexts:
 * campaign, title, and combat. Allows retrieving core panels, tab panels,
 * dialogs, and overlays depending on the current mode. Is not null-safe.
 */
public final class Attachments {
    private Attachments() {};

    private static final Object getTutorialOverlayMethod = RolfLectionUtil.getMethod(
        "getTutorialOverlay", CombatState.class
    );
    private static final Object getCampaignCoreMethod = RolfLectionUtil.getMethod(
        "getCore", CampaignState.class
    );
    private static final Class<?> coreUIclass = RolfLectionUtil.getReturnType(getCampaignCoreMethod);
    private static final Object getCoreUIcurrentTabMethod = RolfLectionUtil.getMethod(
        "getCurrentTab", coreUIclass
    );

    /** Must be interacting with an entity. */
    public static final InteractionDialogAPI getInteractionDialog() {
        return Global.getSector().getCampaignUI().getCurrentInteractionDialog();
    }

    /** Works in campaign mode. */
    public static final CoreUIAPI getCoreUI() {
        return Global.getSector().getCampaignUI().getCore2();
    }

    /**
     * Returns the panel for the current tab (FLEET, CHARACTER, COMMAND etc.) in the campaign screen.
     * Must be in campaign mode.
     */
    public static final UIPanelAPI getCurrentTab() {
        return (UIPanelAPI) RolfLectionUtil.invokeMethodDirectly(
            getCoreUIcurrentTabMethod, getCoreUI());
    }

    /** Must be in combat mode. */
    public static final UIPanelAPI getTutorialOverlay() {
        return (UIPanelAPI) RolfLectionUtil.invokeMethodDirectly(
            getTutorialOverlayMethod, getCombatState());
    }


    public static final CampaignState getCampaignState() {return ((CampaignState)getAppState()); }
    public static final CombatState getCombatState() { return ((CombatState)getAppState()); }
    public static final TitleScreenState getTitleState() { return ((TitleScreenState)getAppState()); }

    private static final AppState getAppState() { return AppDriver.getInstance().getCurrentState(); }
}