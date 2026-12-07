package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.sports.R$menu;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JK\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/of4;", "", "<init>", "()V", "Landroidx/appcompat/app/AppCompatActivity;", "context", "Lkotlin/Function2;", "Lcom/coui/appcompat/toolbar/COUIToolbar;", "Landroidx/recyclerview/widget/RecyclerView;", "", "onCreate", "Lkotlin/Function0;", "onSave", "onCancel", "c", "(Landroidx/appcompat/app/AppCompatActivity;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class of4 {
    public static final boolean d(Function0 function0, COUIBottomSheetDialog cOUIBottomSheetDialog, MenuItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function0.invoke();
        cOUIBottomSheetDialog.dismiss();
        return true;
    }

    public static final boolean e(Function0 function0, COUIBottomSheetDialog cOUIBottomSheetDialog, MenuItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function0.invoke();
        cOUIBottomSheetDialog.dismiss();
        return true;
    }

    public final void c(@NotNull AppCompatActivity context, @NotNull Function2<? super COUIToolbar, ? super RecyclerView, Unit> onCreate, @NotNull final Function0<Unit> onSave, @NotNull final Function0<Unit> onCancel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onCreate, "onCreate");
        Intrinsics.checkNotNullParameter(onSave, "onSave");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        final COUIBottomSheetDialog cOUIBottomSheetDialog = new COUIBottomSheetDialog(context, com.support.panel.R$style.DefaultBottomSheetDialog);
        View viewInflate = context.getLayoutInflater().inflate(com.heytap.sports.R$layout.track_style_dialog_container, (ViewGroup) null);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(com.heytap.sports.R$id.custom_style_recv_content);
        COUIToolbar cOUIToolbar = (COUIToolbar) viewInflate.findViewById(com.heytap.sports.R$id.pannel_toolbar);
        cOUIToolbar.setIsTitleCenterStyle(true);
        cOUIToolbar.inflateMenu(R$menu.sports_custom_track_pannel_toolbar);
        cOUIToolbar.setNavigationIcon((Drawable) null);
        cOUIToolbar.getMenu().findItem(com.heytap.sports.R$id.cancel).setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.oplus.aiunit.vision.mf4
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return of4.d(onCancel, cOUIBottomSheetDialog, menuItem);
            }
        });
        cOUIToolbar.getMenu().findItem(com.heytap.sports.R$id.save).setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.oplus.aiunit.vision.nf4
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return of4.e(onSave, cOUIBottomSheetDialog, menuItem);
            }
        });
        Intrinsics.checkNotNull(cOUIToolbar);
        Intrinsics.checkNotNull(recyclerView);
        onCreate.invoke(cOUIToolbar, recyclerView);
        cOUIBottomSheetDialog.setContentView(viewInflate);
        cOUIBottomSheetDialog.hideDragView();
        Window window = cOUIBottomSheetDialog.getWindow();
        Intrinsics.checkNotNull(window);
        window.clearFlags(2);
        cOUIBottomSheetDialog.getBehavior().setDraggable(false);
        cOUIBottomSheetDialog.setCanceledOnTouchOutside(false);
        cOUIBottomSheetDialog.setCancelable(false);
        cOUIBottomSheetDialog.show();
    }
}
