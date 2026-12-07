package com.heytap.sports.recommend.ui;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.panel.COUIPanelFragment;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.sports.recommend.R$drawable;
import com.heytap.sports.recommend.R$id;
import com.heytap.sports.recommend.R$menu;
import com.heytap.sports.recommend.R$string;
import com.heytap.sports.recommend.R$style;
import com.heytap.sports.recommend.ui.GuidePanelFragment;
import com.heytap.sports.recommend.viewmodel.GuideVM;
import com.oplus.aiunit.vision.iq3;
import com.oplus.aiunit.vision.w0h;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\fR\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/heytap/sports/recommend/ui/GuidePanelFragment;", "Lcom/coui/appcompat/panel/COUIPanelFragment;", "Lkotlin/Function1;", "", "", "mCallback", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/view/View;", "panelView", "initView", "(Landroid/view/View;)V", "Lkotlin/jvm/functions/Function1;", "Lcom/heytap/sports/recommend/viewmodel/GuideVM;", "mViewModel", "Lcom/heytap/sports/recommend/viewmodel/GuideVM;", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGuidePanelFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GuidePanelFragment.kt\ncom/heytap/sports/recommend/ui/GuidePanelFragment\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,87:1\n1225#2,6:88\n1225#2,6:94\n1225#2,6:135\n68#3,6:100\n74#3:134\n78#3:145\n78#4,11:106\n91#4:144\n456#5,8:117\n464#5,3:131\n467#5,3:141\n3737#6,6:125\n*S KotlinDebug\n*F\n+ 1 GuidePanelFragment.kt\ncom/heytap/sports/recommend/ui/GuidePanelFragment\n*L\n38#1:88,6\n39#1:94,6\n52#1:135,6\n40#1:100,6\n40#1:134\n40#1:145\n40#1:106,11\n40#1:144\n40#1:117,8\n40#1:131,3\n40#1:141,3\n40#1:125,6\n*E\n"})
/* loaded from: classes7.dex */
public final class GuidePanelFragment extends COUIPanelFragment {

    @NotNull
    private static final String TAG = "GuidePanelFragment";

    @NotNull
    private final Function1<Integer, Unit> mCallback;
    private GuideVM mViewModel;
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public GuidePanelFragment(@NotNull Function1<? super Integer, Unit> mCallback) {
        Intrinsics.checkNotNullParameter(mCallback, "mCallback");
        this.mCallback = mCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initView$lambda$10$lambda$9$lambda$8(GuidePanelFragment guidePanelFragment, MenuItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        guidePanelFragment.mCallback.invoke(1);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit initView$lambda$6$lambda$5(final GuidePanelFragment guidePanelFragment, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-953188259, i, -1, "com.heytap.sports.recommend.ui.GuidePanelFragment.initView.<anonymous>.<anonymous> (GuidePanelFragment.kt:37)");
            }
            Object objRememberedValue = composer.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            GuideVM guideVM = null;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(GuideIndex.GUIDE_1, null, 2, null);
                composer.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            Object objRememberedValue2 = composer.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                composer.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState2 = (MutableState) objRememberedValue2;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(iq3.i(companion2), 0.0f, 1, null);
            composer.startReplaceableGroup(733328855);
            Alignment.Companion companion3 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion3.getTopStart(), false, composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierFillMaxHeight$default);
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composer);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion4.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion4.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            composer.startMovableGroup(17823964, mutableState2.getValue());
            GuideVM guideVM2 = guidePanelFragment.mViewModel;
            if (guideVM2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                guideVM2 = null;
            }
            a.s(mutableState, guideVM2.r(), mutableState2, composer, TemplateImageItem.DEFAULT_WIDTH, 0);
            Modifier modifierAlign = boxScopeInstance.align(companion2, companion3.getBottomCenter());
            GuideVM guideVM3 = guidePanelFragment.mViewModel;
            if (guideVM3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            } else {
                guideVM = guideVM3;
            }
            List<List<SelectItemDetail>> value = guideVM.r().getValue();
            boolean zChangedInstance = composer.changedInstance(guidePanelFragment);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.vk8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return GuidePanelFragment.initView$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            a.l(modifierAlign, mutableState, value, (Function0) objRememberedValue3, composer, 48, 0);
            composer.endMovableGroup();
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2(GuidePanelFragment guidePanelFragment) {
        GuideVM guideVM = guidePanelFragment.mViewModel;
        GuideVM guideVM2 = null;
        if (guideVM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            guideVM = null;
        }
        GuideVM guideVM3 = guidePanelFragment.mViewModel;
        if (guideVM3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
        } else {
            guideVM2 = guideVM3;
        }
        guideVM.u(guideVM2.r().getValue());
        guidePanelFragment.mCallback.invoke(0);
        return Unit.INSTANCE;
    }

    @Override // com.coui.appcompat.panel.COUIPanelFragment
    public void initView(@Nullable View panelView) {
        super.initView(panelView);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.mViewModel = (GuideVM) new ViewModelProvider(fragmentActivityRequireActivity).get(GuideVM.class);
        if (panelView != null) {
            panelView.setBackgroundResource(R$drawable.recommend_main_bg);
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-953188259, true, new Function2() { // from class: com.oplus.aiunit.vision.tk8
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return GuidePanelFragment.initView$lambda$6$lambda$5(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
        View contentView = getContentView();
        ViewGroup viewGroup = contentView instanceof ViewGroup ? (ViewGroup) contentView : null;
        if (viewGroup != null) {
            viewGroup.addView(composeView);
        }
        getToolbar().setVisibility(0);
        getToolbar().setTitle(w0h.j(R$string.recommend_recommend_title));
        getToolbar().setIsTitleCenterStyle(true);
        COUIToolbar toolbar = getToolbar();
        toolbar.getContext().getTheme().applyStyle(R$style.recommend_menu_action_text_style, true);
        toolbar.inflateMenu(R$menu.recommend_menu_panel_detail);
        MenuItem menuItemFindItem = toolbar.getMenu().findItem(R$id.recommend_info);
        menuItemFindItem.setEnabled(false);
        menuItemFindItem.setTitle("");
        toolbar.getMenu().findItem(R$id.recommend_cancel).setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.oplus.aiunit.vision.uk8
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return GuidePanelFragment.initView$lambda$10$lambda$9$lambda$8(this.i, menuItem);
            }
        });
    }
}
