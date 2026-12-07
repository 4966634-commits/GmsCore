package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.coui.appcompat.panel.COUIPanelBarView;
import com.coui.appcompat.panel.COUIPanelFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0001*\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001d\u0010\n\u001a\u00020\t*\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b\"\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/coui/appcompat/panel/COUIPanelFragment;", "", "b", "(Lcom/coui/appcompat/panel/COUIPanelFragment;)V", "Landroid/view/View;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/view/View;)V", "Landroid/content/res/Configuration;", "previous", "", "c", "(Landroid/content/res/Configuration;Landroid/content/res/Configuration;)Z", "", "I", "MEDIA_PANEL_BAR_COLOR", "watchface_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class rrb {
    public static final int a = Color.parseColor("#CCBDBDBD");

    public static final void a(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        COUIPanelBarView cOUIPanelBarView = (COUIPanelBarView) view.findViewById(com.heytap.health.watch.watchface.R$id.watch_face_media_panel_bar);
        if (cOUIPanelBarView != null) {
            cOUIPanelBarView.setBarColor(a);
        }
    }

    public static final void b(@NotNull COUIPanelFragment cOUIPanelFragment) {
        Intrinsics.checkNotNullParameter(cOUIPanelFragment, "<this>");
        Context context = cOUIPanelFragment.getContext();
        if (context == null) {
            return;
        }
        Fragment parentFragment = cOUIPanelFragment.getParentFragment();
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = parentFragment instanceof COUIBottomSheetDialogFragment ? (COUIBottomSheetDialogFragment) parentFragment : null;
        KeyEvent.Callback dialog = cOUIBottomSheetDialogFragment != null ? cOUIBottomSheetDialogFragment.getDialog() : null;
        COUIBottomSheetDialog cOUIBottomSheetDialog = dialog instanceof COUIBottomSheetDialog ? (COUIBottomSheetDialog) dialog : null;
        if (cOUIBottomSheetDialog != null) {
            cOUIBottomSheetDialog.setPanelBackgroundTintColor(zb2.a(context, com.support.appcompat.R$attr.couiColorSurfaceWithCard));
        }
    }

    public static final boolean c(@NotNull Configuration configuration, @Nullable Configuration configuration2) {
        Intrinsics.checkNotNullParameter(configuration, "<this>");
        return configuration2 == null || (configuration2.uiMode & 48) != (configuration.uiMode & 48);
    }
}
