package com.heytap.health.base.ui.dialog;

import android.view.KeyEvent;
import android.view.MenuItem;
import androidx.fragment.app.Fragment;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.coui.appcompat.panel.COUIPanelFragment;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.R$id;
import com.heytap.health.base.R$menu;
import com.heytap.health.base.R$style;
import com.heytap.health.base.ui.dialog.HealthToolbarPanelFragment;
import com.oplus.aiunit.vision.zb2;
import com.support.appcompat.R$attr;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\b\u0010\b\u001a\u00020\u0005H\u0004J\u0017\u0010\t\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/heytap/health/base/ui/dialog/HealthToolbarPanelFragment;", "Lcom/coui/appcompat/panel/COUIPanelFragment;", "<init>", "()V", "setTitle", "", DBHealthReviewPlan.TITLE, "", "dismissPanel", "onShow", "isShowOnFirstPanel", "", "(Ljava/lang/Boolean;)V", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public class HealthToolbarPanelFragment extends COUIPanelFragment {
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setTitle$lambda$2$lambda$1$lambda$0(HealthToolbarPanelFragment healthToolbarPanelFragment, MenuItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        healthToolbarPanelFragment.dismissPanel();
        return true;
    }

    public final void dismissPanel() {
        Fragment parentFragment = getParentFragment();
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = parentFragment instanceof COUIBottomSheetDialogFragment ? (COUIBottomSheetDialogFragment) parentFragment : null;
        if (cOUIBottomSheetDialogFragment != null) {
            cOUIBottomSheetDialogFragment.dismiss();
        }
    }

    @Override // com.coui.appcompat.panel.COUIPanelFragment
    public void onShow(@Nullable Boolean isShowOnFirstPanel) {
        super.onShow(isShowOnFirstPanel);
        Fragment parentFragment = getParentFragment();
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = parentFragment instanceof COUIBottomSheetDialogFragment ? (COUIBottomSheetDialogFragment) parentFragment : null;
        KeyEvent.Callback dialog = cOUIBottomSheetDialogFragment != null ? cOUIBottomSheetDialogFragment.getDialog() : null;
        COUIBottomSheetDialog cOUIBottomSheetDialog = dialog instanceof COUIBottomSheetDialog ? (COUIBottomSheetDialog) dialog : null;
        if (cOUIBottomSheetDialog != null) {
            cOUIBottomSheetDialog.setPanelBackgroundTintColor(zb2.a(getContext(), R$attr.couiColorSurfaceWithCard));
        }
    }

    public final void setTitle(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        COUIToolbar toolbar = getToolbar();
        toolbar.setVisibility(0);
        toolbar.setTitle(title);
        toolbar.setIsTitleCenterStyle(true);
        toolbar.getContext().getTheme().applyStyle(R$style.lib_base_menu_action_text_style, true);
        toolbar.inflateMenu(R$menu.lib_base_menu_panel_cancel);
        toolbar.getMenu().findItem(R$id.cancel).setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.oplus.aiunit.vision.m09
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return HealthToolbarPanelFragment.setTitle$lambda$2$lambda$1$lambda$0(this.i, menuItem);
            }
        });
        setToolbar(toolbar);
    }
}
