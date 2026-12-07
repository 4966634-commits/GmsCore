package com.oplus.aiunit.vision;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.heytap.sports.home.SportsHomeViewModel;
import com.heytap.sports.home.compose.SportsHomeExerciseLoad;
import com.heytap.sports.home.compose.SportsHomeExerciseLoadComposeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportsHomeAllFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportsHomeAllFragment.kt\ncom/heytap/sports/home/frag/ComposableSingletons$SportsHomeAllFragmentKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,253:1\n154#2:254\n154#2:336\n87#3,6:255\n93#3:289\n97#3:341\n78#4,11:261\n78#4,11:296\n91#4:334\n91#4:340\n456#5,8:272\n464#5,3:286\n456#5,8:307\n464#5,3:321\n467#5,3:331\n467#5,3:337\n3737#6,6:280\n3737#6,6:315\n68#7,6:290\n74#7:324\n78#7:335\n1225#8,6:325\n*S KotlinDebug\n*F\n+ 1 SportsHomeAllFragment.kt\ncom/heytap/sports/home/frag/ComposableSingletons$SportsHomeAllFragmentKt\n*L\n228#1:254\n236#1:336\n225#1:255,6\n225#1:289\n225#1:341\n225#1:261,11\n230#1:296,11\n230#1:334\n225#1:340\n225#1:272,8\n225#1:286,3\n230#1:307,8\n230#1:321,3\n230#1:331,3\n225#1:337,3\n225#1:280,6\n230#1:315,6\n230#1:290,6\n230#1:324\n230#1:335\n231#1:325,6\n*E\n"})
/* loaded from: classes7.dex */
public final class xo3 {

    @NotNull
    public static final xo3 a = new xo3();

    @NotNull
    public static Function3<SportsHomeViewModel, Composer, Integer, Unit> b = ComposableLambdaKt.composableLambdaInstance(53890588, false, new Function3() { // from class: com.oplus.aiunit.vision.uo3
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return xo3.h((SportsHomeViewModel) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    @NotNull
    public static Function3<SportsHomeViewModel, Composer, Integer, Unit> c = ComposableLambdaKt.composableLambdaInstance(1452844190, false, new Function3() { // from class: com.oplus.aiunit.vision.vo3
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return xo3.f((SportsHomeViewModel) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit f(final SportsHomeViewModel vm, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1452844190, i, -1, "com.heytap.sports.home.frag.ComposableSingletons$SportsHomeAllFragmentKt.lambda$1452844190.<anonymous> (SportsHomeAllFragment.kt:224)");
        }
        Modifier.Companion companion = Modifier.INSTANCE;
        float f = 12;
        Modifier modifierM555paddingVpY3zN4 = PaddingKt.m555paddingVpY3zN4(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), Dp.m4370constructorimpl(16), Dp.m4370constructorimpl(f));
        composer.startReplaceableGroup(693286680);
        Arrangement.Horizontal start = Arrangement.INSTANCE.getStart();
        Alignment.Companion companion2 = Alignment.INSTANCE;
        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(start, companion2.getTop(), composer, 0);
        composer.startReplaceableGroup(-1323940314);
        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
        ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
        Function0<ComposeUiNode> constructor = companion3.getConstructor();
        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM555paddingVpY3zN4);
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
        Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion3.getSetMeasurePolicy());
        Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
        if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
            composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
            composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
        }
        function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
        composer.startReplaceableGroup(2058660585);
        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
        Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null);
        composer.startReplaceableGroup(733328855);
        MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composer, 0);
        composer.startReplaceableGroup(-1323940314);
        int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
        CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
        Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierWeight$default);
        if (composer.getApplier() == null) {
            ComposablesKt.invalidApplier();
        }
        composer.startReusableNode();
        if (composer.getInserting()) {
            composer.createNode(constructor2);
        } else {
            composer.useNode();
        }
        Composer composerM1583constructorimpl2 = Updater.m1583constructorimpl(composer);
        Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRememberBoxMeasurePolicy, companion3.getSetMeasurePolicy());
        Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
        if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
            composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
            composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
        }
        function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
        composer.startReplaceableGroup(2058660585);
        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
        MutableState<SportsHomeExerciseLoad> mutableStateF = vm.F();
        boolean zChangedInstance = composer.changedInstance(vm);
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.wo3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return xo3.g(vm);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        SportsHomeExerciseLoadComposeKt.t(mutableStateF, (Function0) objRememberedValue, composer, 0);
        composer.endReplaceableGroup();
        composer.endNode();
        composer.endReplaceableGroup();
        composer.endReplaceableGroup();
        SpacerKt.Spacer(SizeKt.m608width3ABfNKs(companion, Dp.m4370constructorimpl(f)), composer, 6);
        SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null), composer, 0);
        composer.endReplaceableGroup();
        composer.endNode();
        composer.endReplaceableGroup();
        composer.endReplaceableGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    public static final Unit g(SportsHomeViewModel sportsHomeViewModel) {
        p1l.h(true);
        sportsHomeViewModel.J0();
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit h(SportsHomeViewModel vm, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(53890588, i, -1, "com.heytap.sports.home.frag.ComposableSingletons$SportsHomeAllFragmentKt.lambda$53890588.<anonymous> (SportsHomeAllFragment.kt:207)");
        }
        com.heytap.sports.home.compose.a.e(vm.G(), composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final Function3<SportsHomeViewModel, Composer, Integer, Unit> d() {
        return c;
    }

    @NotNull
    public final Function3<SportsHomeViewModel, Composer, Integer, Unit> e() {
        return b;
    }
}
