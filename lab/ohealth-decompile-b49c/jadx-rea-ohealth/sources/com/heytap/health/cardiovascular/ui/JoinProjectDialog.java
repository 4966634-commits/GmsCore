package com.heytap.health.cardiovascular.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.panel.COUIPanelFragment;
import com.heytap.health.cardiovascular.R$id;
import com.heytap.health.cardiovascular.R$layout;
import com.heytap.health.cardiovascular.R$string;
import com.heytap.health.cardiovascular.ui.JoinProjectDialog;
import com.heytap.health.devicemanager.util.DeviceUtilsKt;
import com.heytap.health.health_base.R$color;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.gy2;
import com.oplus.aiunit.vision.lo4;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u0010²\u0006\f\u0010\u000f\u001a\u00020\u000e8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/heytap/health/cardiovascular/ui/JoinProjectDialog;", "Lcom/coui/appcompat/panel/COUIPanelFragment;", "<init>", "()V", "Landroid/view/View;", "panelView", "", "initView", "(Landroid/view/View;)V", "Lkotlin/Function0;", "callBack", "AgreementPage", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "", "isScrolledToBottom", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nJoinProjectDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JoinProjectDialog.kt\ncom/heytap/health/cardiovascular/ui/JoinProjectDialog\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,152:1\n154#2:153\n154#2:154\n154#2:202\n154#2:203\n68#3,6:155\n74#3:189\n69#3,5:204\n74#3:237\n78#3:242\n78#3:247\n78#4,11:161\n78#4,11:209\n91#4:241\n91#4:246\n456#5,8:172\n464#5,3:186\n456#5,8:220\n464#5,3:234\n467#5,3:238\n467#5,3:243\n3737#6,6:180\n3737#6,6:228\n1225#7,6:190\n1225#7,6:196\n1225#7,6:248\n81#8:254\n*S KotlinDebug\n*F\n+ 1 JoinProjectDialog.kt\ncom/heytap/health/cardiovascular/ui/JoinProjectDialog\n*L\n86#1:153\n88#1:154\n120#1:202\n131#1:203\n85#1:155,6\n85#1:189\n128#1:204,5\n128#1:237\n128#1:242\n85#1:247\n85#1:161,11\n128#1:209,11\n128#1:241\n85#1:246\n85#1:172,8\n85#1:186,3\n128#1:220,8\n128#1:234,3\n128#1:238,3\n85#1:243,3\n85#1:180,6\n128#1:228,6\n92#1:190,6\n98#1:196,6\n69#1:248,6\n92#1:254\n*E\n"})
/* loaded from: classes8.dex */
public final class JoinProjectDialog extends COUIPanelFragment {
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/heytap/health/cardiovascular/ui/JoinProjectDialog$a;", "", "", "h9", "()V", "Z1", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void Z1();

        void h9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean AgreementPage$lambda$12$lambda$8$lambda$7(ScrollState scrollState) {
        return scrollState.getValue() >= scrollState.getMaxValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean AgreementPage$lambda$12$lambda$9(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AgreementPage$lambda$13(JoinProjectDialog joinProjectDialog, Function0 function0, int i, Composer composer, int i2) {
        joinProjectDialog.AgreementPage(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit initView$lambda$4$lambda$3(FragmentActivity fragmentActivity, final JoinProjectDialog joinProjectDialog, final COUIButton cOUIButton, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(176681927, i, -1, "com.heytap.health.cardiovascular.ui.JoinProjectDialog.initView.<anonymous>.<anonymous> (JoinProjectDialog.kt:67)");
            }
            CompositionLocalKt.CompositionLocalProvider(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner().provides(fragmentActivity), ComposableLambdaKt.rememberComposableLambda(1922390151, true, new Function2() { // from class: com.oplus.aiunit.vision.wha
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return JoinProjectDialog.initView$lambda$4$lambda$3$lambda$2(this.i, cOUIButton, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, ProvidedValue.$stable | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit initView$lambda$4$lambda$3$lambda$2(JoinProjectDialog joinProjectDialog, final COUIButton cOUIButton, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1922390151, i, -1, "com.heytap.health.cardiovascular.ui.JoinProjectDialog.initView.<anonymous>.<anonymous>.<anonymous> (JoinProjectDialog.kt:68)");
            }
            boolean zChangedInstance = composer.changedInstance(cOUIButton);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.zha
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return JoinProjectDialog.initView$lambda$4$lambda$3$lambda$2$lambda$1$lambda$0(cOUIButton);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            joinProjectDialog.AgreementPage((Function0) objRememberedValue, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$4$lambda$3$lambda$2$lambda$1$lambda$0(COUIButton cOUIButton) {
        cOUIButton.setEnabled(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$5(FragmentActivity fragmentActivity, View view) {
        a aVar = fragmentActivity instanceof a ? (a) fragmentActivity : null;
        if (aVar != null) {
            aVar.h9();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$6(FragmentActivity fragmentActivity, View view) {
        a aVar = fragmentActivity instanceof a ? (a) fragmentActivity : null;
        if (aVar != null) {
            aVar.Z1();
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void AgreementPage(@NotNull final Function0<Unit> callBack, @Nullable Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(1321025576);
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changedInstance(callBack) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1321025576, i2, -1, "com.heytap.health.cardiovascular.ui.JoinProjectDialog.AgreementPage (JoinProjectDialog.kt:83)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM556paddingVpY3zN4$default = PaddingKt.m556paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(248)), 0.0f, 1, null), Dp.m4370constructorimpl(24), 0.0f, 2, null);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM556paddingVpY3zN4$default);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            final ScrollState scrollStateRememberScrollState = ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion4 = Composer.INSTANCE;
            if (objRememberedValue == companion4.getEmpty()) {
                objRememberedValue = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.oplus.aiunit.vision.xha
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(JoinProjectDialog.AgreementPage$lambda$12$lambda$8$lambda$7(scrollStateRememberScrollState));
                    }
                });
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            State state = (State) objRememberedValue;
            Boolean boolValueOf = Boolean.valueOf(AgreementPage$lambda$12$lambda$9(state));
            boolean z = (i2 & 14) == 4;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue2 == companion4.getEmpty()) {
                objRememberedValue2 = new JoinProjectDialog$AgreementPage$1$1$1(callBack, state, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue2, composerStartRestartGroup, 0);
            long jColorResource = ColorResources_androidKt.colorResource(R$color.health_base_white, composerStartRestartGroup, 0);
            int i3 = DeviceUtilsKt.i(gy2.b(lo4.managerApi.getCurrActiveMac())).j4() ? R$string.health_cardiovascular_prepare_join_project_dialog_content_oneplus_v2 : R$string.health_cardiovascular_prepare_join_project_dialog_content_v3;
            float f = 68;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(boxScopeInstance.align(companion, companion2.getCenter()), 0.0f, 1, null), scrollStateRememberScrollState, true, null, false, 12, null), 0.0f, Dp.m4370constructorimpl(12), 0.0f, Dp.m4370constructorimpl(f), 5, null);
            String strStringResource = StringResources_androidKt.stringResource(i3, composerStartRestartGroup, 0);
            long sp = TextUnitKt.getSp(14);
            int i4 = R$color.health_base_black_55alpha;
            TextKt.m1514Text4IGK_g(strStringResource, modifierM558paddingqDBjuR0$default, ColorResources_androidKt.colorResource(i4, composerStartRestartGroup, 0), sp, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 0, 131056);
            Modifier modifierBackground$default = BackgroundKt.background$default(SizeKt.fillMaxWidth$default(SizeKt.m589height3ABfNKs(boxScopeInstance.align(companion, companion2.getBottomCenter()), Dp.m4370constructorimpl(f)), 0.0f, 1, null), Brush.Companion.m2016verticalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(Color.INSTANCE.m2094getTransparent0d7_KjU()), Color.m2049boximpl(jColorResource)}), 0.0f, 0.0f, 0, 14, (Object) null), null, 0.0f, 6, null);
            Alignment bottomCenter = companion2.getBottomCenter();
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(bottomCenter, false, composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierBackground$default);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRememberBoxMeasurePolicy2, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.health_cardiovascular_prepare_join_project_dialog_read_all, composerStartRestartGroup, 0), (Modifier) companion, ColorResources_androidKt.colorResource(i4, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 3120, 0, 131056);
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.yha
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return JoinProjectDialog.AgreementPage$lambda$13(this.i, callBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // com.coui.appcompat.panel.COUIPanelFragment
    public void initView(@Nullable View panelView) {
        final FragmentActivity activity;
        super.initView(panelView);
        if (panelView == null || (activity = getActivity()) == null) {
            return;
        }
        View viewInflate = View.inflate(activity, R$layout.health_cardiovascular_dialog_join_project, null);
        View contentView = getContentView();
        ViewGroup viewGroup = contentView instanceof ViewGroup ? (ViewGroup) contentView : null;
        if (viewGroup != null) {
            viewGroup.addView(viewInflate);
        }
        final COUIButton cOUIButton = (COUIButton) viewInflate.findViewById(R$id.btn_agree);
        TextView textView = (TextView) viewInflate.findViewById(R$id.btn_no_agree);
        ComposeView composeView = (ComposeView) viewInflate.findViewById(R$id.compose_content);
        composeView.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(176681927, true, new Function2() { // from class: com.oplus.aiunit.vision.tha
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return JoinProjectDialog.initView$lambda$4$lambda$3(activity, this, cOUIButton, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
        cOUIButton.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.uha
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                JoinProjectDialog.initView$lambda$5(activity, view);
            }
        });
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.vha
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                JoinProjectDialog.initView$lambda$6(activity, view);
            }
        });
    }
}
