package com.heytap.sports.recommend.ui;

import android.content.Context;
import android.content.res.Resources;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.coui.appcompat.panel.COUIPanelFragment;
import com.coui.appcompat.scrollview.COUINestedScrollView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.sports.recommend.R$id;
import com.heytap.sports.recommend.R$layout;
import com.heytap.sports.recommend.R$menu;
import com.heytap.sports.recommend.R$string;
import com.heytap.sports.recommend.R$style;
import com.heytap.sports.recommend.ui.RecommendDataPanelFragment;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0006H\u0004J\u001e\u0010\u0015\u001a\u00020\u00062\u0011\u0010\u0016\u001a\r\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\r¢\u0006\u0002\u0010\u0017J\u000e\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0010R\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u0016\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\f\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\b\rX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000eR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/heytap/sports/recommend/ui/RecommendDataPanelFragment;", "Lcom/coui/appcompat/panel/COUIPanelFragment;", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "", "detailClickListener", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;)V", "Ljava/lang/Integer;", "mComposeView", "Landroidx/compose/ui/platform/ComposeView;", "mComposeBlock", "Landroidx/compose/runtime/Composable;", "Lkotlin/jvm/functions/Function2;", "mTitle", "", "initView", "panelView", "Landroid/view/View;", "dismissPanel", "setComposeContent", "block", "(Lkotlin/jvm/functions/Function2;)V", "setTitle", DBHealthReviewPlan.TITLE, "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class RecommendDataPanelFragment extends COUIPanelFragment {
    public static final int $stable = 8;

    @Nullable
    private final Integer backgroundColor;

    @Nullable
    private final Function0<Unit> detailClickListener;

    @Nullable
    private Function2<? super Composer, ? super Integer, Unit> mComposeBlock;

    @Nullable
    private ComposeView mComposeView;

    @Nullable
    private String mTitle;

    /* JADX WARN: Multi-variable type inference failed */
    public RecommendDataPanelFragment() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Composable
    public static final Unit initView$lambda$0(RecommendDataPanelFragment recommendDataPanelFragment, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1258108217, i, -1, "com.heytap.sports.recommend.ui.RecommendDataPanelFragment.initView.<anonymous> (RecommendDataPanelFragment.kt:47)");
            }
            Function2<? super Composer, ? super Integer, Unit> function2 = recommendDataPanelFragment.mComposeBlock;
            if (function2 == null) {
                composer.startReplaceGroup(1877728562);
            } else {
                composer.startReplaceGroup(2138781871);
                function2.invoke(composer, 0);
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initView$lambda$2$lambda$1(RecommendDataPanelFragment recommendDataPanelFragment, MenuItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        recommendDataPanelFragment.dismissPanel();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initView$lambda$3(RecommendDataPanelFragment recommendDataPanelFragment, MenuItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        recommendDataPanelFragment.detailClickListener.invoke();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initView$lambda$6(COUIToolbar cOUIToolbar, int i) {
        View titleView = cOUIToolbar.getTitleView();
        if (titleView == null) {
            return true;
        }
        ViewGroup.LayoutParams layoutParams = titleView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        int iCoerceAtLeast = RangesKt.coerceAtLeast(titleView.getMeasuredHeight() + cOUIToolbar.getPaddingTop() + cOUIToolbar.getPaddingBottom() + cOUIToolbar.getTitleMarginTop() + cOUIToolbar.getTitleMarginBottom() + (marginLayoutParams != null ? marginLayoutParams.topMargin : 0) + (marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0), i);
        if (cOUIToolbar.getMinimumHeight() == iCoerceAtLeast) {
            return true;
        }
        cOUIToolbar.setMinimumHeight(iCoerceAtLeast);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$7(COUIToolbar cOUIToolbar, ViewTreeObserver.OnPreDrawListener onPreDrawListener, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_DESTROY) {
            ViewTreeObserver viewTreeObserver = cOUIToolbar.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            }
        }
    }

    public final void dismissPanel() {
        Fragment parentFragment = getParentFragment();
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = parentFragment instanceof COUIBottomSheetDialogFragment ? (COUIBottomSheetDialogFragment) parentFragment : null;
        if (cOUIBottomSheetDialogFragment != null) {
            cOUIBottomSheetDialogFragment.dismiss();
        }
    }

    @Override // com.coui.appcompat.panel.COUIPanelFragment
    public void initView(@Nullable View panelView) {
        Resources.Theme theme;
        super.initView(panelView);
        Integer num = this.backgroundColor;
        if (num != null && panelView != null) {
            panelView.setBackgroundColor(num.intValue());
        }
        COUINestedScrollView cOUINestedScrollView = (COUINestedScrollView) getLayoutInflater().inflate(R$layout.recommend_bottom_sheet_dialog_container, (ViewGroup) null, false);
        View contentView = getContentView();
        ViewGroup viewGroup = contentView instanceof ViewGroup ? (ViewGroup) contentView : null;
        if (viewGroup != null) {
            viewGroup.addView(cOUINestedScrollView);
        }
        Intrinsics.checkNotNull(cOUINestedScrollView);
        ComposeView composeView = (ComposeView) cOUINestedScrollView.findViewById(R$id.panel_content_compose);
        this.mComposeView = composeView;
        if (composeView != null) {
            composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-1258108217, true, new Function2() { // from class: com.oplus.aiunit.vision.yrf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RecommendDataPanelFragment.initView$lambda$0(this.i, (Composer) obj, ((Integer) obj2).intValue());
                }
            }));
        }
        if (this.mTitle != null) {
            getToolbar().setVisibility(0);
            getToolbar().setTitle(this.mTitle);
            getToolbar().setIsTitleCenterStyle(true);
            Context context = getContext();
            if (context != null && (theme = context.getTheme()) != null) {
                theme.applyStyle(R$style.recommend_menu_action_text_style, true);
            }
            getToolbar().inflateMenu(R$menu.recommend_menu_panel_detail);
            getToolbar().invalidateMenu();
            getToolbar().getMenu().findItem(R$id.recommend_cancel).setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.oplus.aiunit.vision.zrf
                @Override // android.view.MenuItem.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    return RecommendDataPanelFragment.initView$lambda$2$lambda$1(this.i, menuItem);
                }
            });
            MenuItem menuItemFindItem = getToolbar().getMenu().findItem(R$id.recommend_info);
            if (this.detailClickListener != null) {
                menuItemFindItem.setEnabled(true);
                menuItemFindItem.setTitle(R$string.recommend_panel_menu_info);
                menuItemFindItem.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.oplus.aiunit.vision.asf
                    @Override // android.view.MenuItem.OnMenuItemClickListener
                    public final boolean onMenuItemClick(MenuItem menuItem) {
                        return RecommendDataPanelFragment.initView$lambda$3(this.i, menuItem);
                    }
                });
            } else {
                menuItemFindItem.setEnabled(false);
                menuItemFindItem.setTitle("");
            }
            View titleView = getToolbar().getTitleView();
            TextView textView = titleView instanceof TextView ? (TextView) titleView : null;
            if (textView != null) {
                textView.setSingleLine(false);
                textView.setMaxLines(Integer.MAX_VALUE);
                textView.setEllipsize(null);
                textView.setBreakStrategy(1);
                textView.setHyphenationFrequency(2);
                textView.setTextLocales(textView.getResources().getConfiguration().getLocales());
            }
            COUIToolbar toolbar = getToolbar();
            ViewGroup.LayoutParams layoutParams = getToolbar().getLayoutParams();
            layoutParams.height = -2;
            toolbar.setLayoutParams(layoutParams);
            final COUIToolbar toolbar2 = getToolbar();
            final int minimumHeight = toolbar2.getMinimumHeight();
            final ViewTreeObserver.OnPreDrawListener onPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: com.oplus.aiunit.vision.bsf
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    return RecommendDataPanelFragment.initView$lambda$6(toolbar2, minimumHeight);
                }
            };
            toolbar2.getViewTreeObserver().addOnPreDrawListener(onPreDrawListener);
            getViewLifecycleOwner().getLifecycle().addObserver(new LifecycleEventObserver() { // from class: com.oplus.aiunit.vision.csf
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    RecommendDataPanelFragment.initView$lambda$7(toolbar2, onPreDrawListener, lifecycleOwner, event);
                }
            });
        }
    }

    public final void setComposeContent(@NotNull Function2<? super Composer, ? super Integer, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.mComposeBlock = block;
    }

    public final void setTitle(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.mTitle = title;
    }

    public RecommendDataPanelFragment(@Nullable Integer num, @Nullable Function0<Unit> function0) {
        this.backgroundColor = num;
        this.detailClickListener = function0;
    }

    public /* synthetic */ RecommendDataPanelFragment(Integer num, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : function0);
    }
}
