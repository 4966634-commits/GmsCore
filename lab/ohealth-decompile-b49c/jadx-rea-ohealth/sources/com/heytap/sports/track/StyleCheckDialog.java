package com.heytap.sports.track;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.coui.appcompat.picker.COUINumberPicker;
import com.coui.appcompat.preference.COUICheckedLinearLayout;
import com.coui.appcompat.progressbar.COUICompProgressIndicator;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.sporthealth.blib.adapter.face.OnViewClickListener;
import com.heytap.sporthealth.blib.adapter.vb.JViewBean;
import com.heytap.sporthealth.blib.helper.ViewDsl;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.R$menu;
import com.heytap.sports.R$string;
import com.heytap.sports.track.StyleCheckDialog;
import com.heytap.sports.track.data.TraceStyle;
import com.oplus.aiunit.vision.MapStyle;
import com.oplus.aiunit.vision.StyleData;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.w0h;
import com.support.panel.R$style;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J_\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\r0\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/heytap/sports/track/StyleCheckDialog;", "Lcom/heytap/sporthealth/blib/helper/ViewDsl;", "<init>", "()V", "Landroidx/appcompat/app/AppCompatActivity;", "context", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/oplus/aiunit/vision/isl;", "stateFlow", "", "showTrace", "Lkotlin/Function1;", "Lcom/heytap/sporthealth/blib/adapter/vb/JViewBean;", "", "onCheckedStyle", "", "onClick", DBHealthReviewPlan.TITLE, "d", "(Landroidx/appcompat/app/AppCompatActivity;Lkotlinx/coroutines/flow/StateFlow;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;I)V", "Landroid/app/Dialog;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/app/Dialog;", "customDialog", "j", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class StyleCheckDialog implements ViewDsl {
    public static final int k = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public Dialog customDialog;

    public static /* synthetic */ void e(StyleCheckDialog styleCheckDialog, AppCompatActivity appCompatActivity, StateFlow stateFlow, boolean z, Function1 function1, Function1 function12, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = true;
        }
        boolean z2 = z;
        if ((i2 & 32) != 0) {
            i = R$string.sports_choose_map_style;
        }
        styleCheckDialog.d(appCompatActivity, stateFlow, z2, function1, function12, i);
    }

    public static final boolean f(Function1 function1, StyleCheckDialog styleCheckDialog, RecyclerView recyclerView, boolean z, RecyclerView recyclerView2, MenuItem it) {
        RecyclerView.Adapter adapter;
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(2);
        Dialog dialog = styleCheckDialog.customDialog;
        Intrinsics.checkNotNull(dialog);
        dialog.dismiss();
        RecyclerView.Adapter adapter2 = recyclerView.getAdapter();
        if (adapter2 != null) {
            adapter2.notifyDataSetChanged();
        }
        if (!z || (adapter = recyclerView2.getAdapter()) == null) {
            return true;
        }
        adapter.notifyDataSetChanged();
        return true;
    }

    public static final boolean g(Function1 function1, StyleCheckDialog styleCheckDialog, MenuItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(1);
        Dialog dialog = styleCheckDialog.customDialog;
        Intrinsics.checkNotNull(dialog);
        dialog.dismiss();
        return true;
    }

    public static final void h(Function1 function1, RecyclerView recyclerView, RecyclerView recyclerView2, View view, JViewBean jViewBean) {
        RecyclerView.Adapter adapter;
        if (jViewBean instanceof MapStyle) {
            pqc.a().a("moduleid", 2).a("position1", 1).a("element", ((MapStyle) jViewBean).getName()).b();
            function1.invoke(jViewBean);
            adapter = recyclerView.getAdapter();
        } else if (jViewBean instanceof TraceStyle) {
            pqc.a().a("moduleid", 2).a("position1", 2).a("element", ((TraceStyle) jViewBean).getName()).b();
            function1.invoke(jViewBean);
            adapter = recyclerView2.getAdapter();
        } else {
            adapter = null;
        }
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends View> void background(@NotNull T t, @NotNull GradientDrawable.Orientation orientation, @ColorInt @NotNull int[] iArr, @NotNull Function1<? super GradientDrawable, Unit> function1) {
        super.background(t, orientation, iArr, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @SuppressLint({"AutoDispose", "CheckResult"})
    public void bottomButton(@NotNull FrameLayout frameLayout, @NotNull LiveData<String> liveData, @Nullable LiveData<Boolean> liveData2, @Nullable LiveData<Boolean> liveData3, @NotNull Function0<Unit> function0) {
        super.bottomButton(frameLayout, liveData, liveData2, liveData3, function0);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public <T extends ViewGroup> FrameLayout box(@NotNull T t, int i, int i2, @NotNull Function1<? super FrameLayout, Unit> function1) {
        return super.box(t, i, i2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void button(@NotNull T t, @NotNull Function1<? super COUIButton, Unit> function1) {
        super.button(t, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public <T extends ViewGroup> COUICheckBox checkBox(@NotNull T t, int i, @NotNull Function1<? super COUICheckBox, Unit> function1) {
        return super.checkBox(t, i, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void column(@NotNull T t, int i, int i2, @NotNull Function1<? super COUICheckedLinearLayout, Unit> function1) {
        super.column(t, i, i2, function1);
    }

    public final void d(@NotNull AppCompatActivity context, @NotNull StateFlow<StyleData> stateFlow, final boolean showTrace, @NotNull final Function1<? super JViewBean, Unit> onCheckedStyle, @NotNull final Function1<? super Integer, Unit> onClick, int title) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stateFlow, "stateFlow");
        Intrinsics.checkNotNullParameter(onCheckedStyle, "onCheckedStyle");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Dialog dialog = this.customDialog;
        if (dialog != null) {
            if (dialog != null) {
                dialog.show();
                return;
            }
            return;
        }
        View viewInflate = context.getLayoutInflater().inflate(R$layout.track_ani_personalise_config, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R$id.tv_map_title);
        final RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R$id.custom_style_map);
        TextView textView2 = (TextView) viewInflate.findViewById(R$id.tv_trace_title);
        final RecyclerView recyclerView2 = (RecyclerView) viewInflate.findViewById(R$id.custom_style_trace);
        ViewDsl.x7(this, recyclerView2, w0h.b(24.0f), 0, 0, 0, 14, null);
        if (!showTrace) {
            textView.setVisibility(8);
            textView2.setVisibility(8);
            recyclerView2.setVisibility(8);
        }
        COUIToolbar cOUIToolbar = (COUIToolbar) viewInflate.findViewById(R$id.pannel_toolbar);
        cOUIToolbar.setTitle(title);
        cOUIToolbar.setIsTitleCenterStyle(true);
        cOUIToolbar.inflateMenu(R$menu.sports_custom_track_pannel_toolbar);
        cOUIToolbar.setNavigationIcon((Drawable) null);
        cOUIToolbar.getMenu().findItem(R$id.cancel).setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.oplus.aiunit.vision.xrl
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return StyleCheckDialog.f(onClick, this, recyclerView, showTrace, recyclerView2, menuItem);
            }
        });
        cOUIToolbar.getMenu().findItem(R$id.save).setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.oplus.aiunit.vision.yrl
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return StyleCheckDialog.g(onClick, this, menuItem);
            }
        });
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(context), null, null, new StyleCheckDialog$show$2(stateFlow, recyclerView, context, new OnViewClickListener() { // from class: com.oplus.aiunit.vision.zrl
            @Override // com.heytap.sporthealth.blib.adapter.face.OnViewClickListener
            public final void onItemClicked(View view, Object obj) {
                StyleCheckDialog.h(onCheckedStyle, recyclerView, recyclerView2, view, (JViewBean) obj);
            }
        }, showTrace, recyclerView2, null), 3, null);
        COUIBottomSheetDialog cOUIBottomSheetDialog = new COUIBottomSheetDialog(context, R$style.DefaultBottomSheetDialog);
        cOUIBottomSheetDialog.setContentView(viewInflate);
        cOUIBottomSheetDialog.hideDragView();
        Window window = cOUIBottomSheetDialog.getWindow();
        Intrinsics.checkNotNull(window);
        window.clearFlags(2);
        this.customDialog = cOUIBottomSheetDialog;
        cOUIBottomSheetDialog.getBehavior().setDraggable(false);
        cOUIBottomSheetDialog.setCanceledOnTouchOutside(false);
        cOUIBottomSheetDialog.setCancelable(false);
        cOUIBottomSheetDialog.show();
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public FrameLayout.LayoutParams frameLayoutParam(@NotNull View view, int i, int i2, @NotNull Function1<? super FrameLayout.LayoutParams, Unit> function1) {
        return super.frameLayoutParam(view, i, i2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public LinearLayout.LayoutParams linearParam(@NotNull View view, int i, int i2, @NotNull Function1<? super LinearLayout.LayoutParams, Unit> function1) {
        return super.linearParam(view, i, i2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void linearlayout(@NotNull T t, int i, int i2, float f, @NotNull Function1<? super LinearLayout, Unit> function1) {
        super.linearlayout(t, i, i2, f, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void loading(@NotNull T t, int i, @NotNull Function1<? super COUICompProgressIndicator, Unit> function1) {
        super.loading(t, i, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends View> void pading(@NotNull T t, int i, int i2) {
        super.pading(t, i, i2);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void preferenceSummaryStyle(@NotNull TextView textView, @Nullable Float f) {
        super.preferenceSummaryStyle(textView, f);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void preferenceTitleStyle(@NotNull TextView textView, @Nullable Float f) {
        super.preferenceTitleStyle(textView, f);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void row(@NotNull T t, int i, int i2, @NotNull Function1<? super COUICheckedLinearLayout, Unit> function1) {
        super.row(t, i, i2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void showCOUIAlertDialog(@NotNull Activity activity, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Function1<? super COUIAlertDialogBuilder, Unit> function1) throws Resources.NotFoundException {
        super.showCOUIAlertDialog(activity, str, str2, str3, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void spacer(@NotNull T t, int i, int i2, int i3, @Nullable ViewGroup.LayoutParams layoutParams) {
        super.spacer(t, i, i2, i3, layoutParams);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public int themeBgColor(@NotNull Context context) {
        return super.themeBgColor(context);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public Function1<COUIAlertDialogBuilder, Unit> timeLimitPickerCreater(@NotNull Function0<Pair<Integer, Integer>> function0, int i, @Nullable Function0<Pair<Integer, Integer>> function02, @Nullable Function0<Pair<Integer, Integer>> function03, @NotNull CharSequence charSequence, @NotNull Function1<? super String, Unit> function1, @NotNull Function1<? super String, Unit> function12) {
        return super.timeLimitPickerCreater(function0, i, function02, function03, charSequence, function1, function12);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public Function1<COUIAlertDialogBuilder, Unit> valuePickerCreater(@NotNull Function1<? super COUINumberPicker, Unit> function1, @NotNull CharSequence charSequence, @NotNull Function1<Object, Unit> function12, @NotNull Function1<Object, Unit> function13) {
        return super.valuePickerCreater(function1, charSequence, function12, function13);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public View view(@NotNull ViewGroup viewGroup, int i, int i2, @NotNull Function0<? extends View> function0) {
        return super.view(viewGroup, i, i2, function0);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends View> void pading(@NotNull T t, int i, int i2, int i3, int i4) {
        super.pading(t, i, i2, i3, i4);
    }
}
