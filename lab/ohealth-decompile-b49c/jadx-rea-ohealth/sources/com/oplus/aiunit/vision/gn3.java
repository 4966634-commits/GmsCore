package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.format.DateUtils;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.IntrinsicKt;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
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
import androidx.media3.exoplayer.RendererCapabilities;
import com.oplus.aiunit.core.ConfigPackage;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExerciseLoadSummaryCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExerciseLoadSummaryCard.kt\ncom/heytap/sports/record/load/cards/ComposableSingletons$ExerciseLoadSummaryCardKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,262:1\n154#2:263\n154#2:264\n164#2:265\n154#2:301\n154#2:338\n154#2:339\n154#2:350\n154#2:351\n154#2:352\n154#2:388\n164#2:389\n74#3,6:266\n80#3:300\n84#3:349\n78#4,11:272\n78#4,11:308\n91#4:343\n91#4:348\n78#4,11:359\n91#4:393\n456#5,8:283\n464#5,3:297\n456#5,8:319\n464#5,3:333\n467#5,3:340\n467#5,3:345\n456#5,8:370\n464#5,3:384\n467#5,3:390\n3737#6,6:291\n3737#6,6:327\n3737#6,6:378\n87#7,6:302\n93#7:336\n97#7:344\n87#7,6:353\n93#7:387\n97#7:394\n77#8:337\n*S KotlinDebug\n*F\n+ 1 ExerciseLoadSummaryCard.kt\ncom/heytap/sports/record/load/cards/ComposableSingletons$ExerciseLoadSummaryCardKt\n*L\n56#1:263\n61#1:264\n62#1:265\n76#1:301\n98#1:338\n99#1:339\n109#1:350\n113#1:351\n115#1:352\n124#1:388\n125#1:389\n67#1:266,6\n67#1:300\n67#1:349\n67#1:272,11\n75#1:308,11\n75#1:343\n67#1:348\n107#1:359,11\n107#1:393\n67#1:283,8\n67#1:297,3\n75#1:319,8\n75#1:333,3\n75#1:340,3\n67#1:345,3\n107#1:370,8\n107#1:384,3\n107#1:390,3\n67#1:291,6\n75#1:327,6\n107#1:378,6\n75#1:302,6\n75#1:336\n75#1:344\n107#1:353,6\n107#1:387\n107#1:394\n89#1:337\n*E\n"})
/* loaded from: classes7.dex */
public final class gn3 {

    @NotNull
    public static final gn3 a = new gn3();

    @NotNull
    public static Function3<Integer, Composer, Integer, Unit> b = ComposableLambdaKt.composableLambdaInstance(-414772587, false, new Function3() { // from class: com.oplus.aiunit.vision.dn3
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return gn3.i(((Integer) obj).intValue(), (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    @NotNull
    public static Function6<String, String, Long, Modifier, Composer, Integer, Unit> c = ComposableLambdaKt.composableLambdaInstance(1210801781, false, new Function6() { // from class: com.oplus.aiunit.vision.en3
        @Override // kotlin.jvm.functions.Function6
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
            return gn3.g((String) obj, (String) obj2, ((Long) obj3).longValue(), (Modifier) obj4, (Composer) obj5, ((Integer) obj6).intValue());
        }
    });

    @NotNull
    public static Function5<Modifier, Integer, Function4<? super RowScope, ? super Integer, ? super Composer, ? super Integer, Unit>, Composer, Integer, Unit> d = ComposableLambdaKt.composableLambdaInstance(-1523472983, false, new Function5() { // from class: com.oplus.aiunit.vision.fn3
        @Override // kotlin.jvm.functions.Function5
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            return gn3.h((Modifier) obj, ((Integer) obj2).intValue(), (Function4) obj3, (Composer) obj4, ((Integer) obj5).intValue());
        }
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit g(String label, String str, long j, Modifier modifier, Composer composer, int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(str, "str");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        if ((i & 6) == 0) {
            i2 = (composer.changed(label) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composer.changed(str) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composer.changed(j) ? 256 : 128;
        }
        if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
            i2 |= composer.changed(modifier) ? 2048 : 1024;
        }
        int i3 = i2;
        if ((i3 & 9363) == 9362 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1210801781, i3, -1, "com.heytap.sports.record.load.cards.ComposableSingletons$ExerciseLoadSummaryCardKt.lambda$1210801781.<anonymous> (ExerciseLoadSummaryCard.kt:66)");
            }
            composer.startReplaceableGroup(-483455358);
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Vertical top = arrangement.getTop();
            Alignment.Companion companion = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion.getStart(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifier);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            long sp = TextUnitKt.getSp(14);
            FontWeight.Companion companion3 = FontWeight.INSTANCE;
            FontWeight w400 = companion3.getW400();
            FontFamily fontFamilyE = wyk.e(0, 1, null);
            int i4 = com.heytap.sports.R$color.sports_exercise_load_cart_label;
            TextKt.m1514Text4IGK_g(label, (Modifier) null, ColorResources_androidKt.colorResource(i4, composer, 0), sp, (FontStyle) null, w400, fontFamilyE, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, (i3 & 14) | 199680, 0, 130962);
            Modifier.Companion companion4 = Modifier.INSTANCE;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(companion4, 0.0f, Dp.m4370constructorimpl(5), 0.0f, 0.0f, 13, null);
            Alignment.Vertical bottom = companion.getBottom();
            composer.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), bottom, composer, 48);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            TextKt.m1514Text4IGK_g(str, (Modifier) null, ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_exercise_load_card_title, composer, 0), TextUnitKt.getSp(20), (FontStyle) null, companion3.getW700(), wyk.a(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, ((i3 >> 3) & 14) | 199680, 0, 130962);
            if (j != 0) {
                composer.startReplaceGroup(-1605814062);
                String dateTime = DateUtils.formatDateTime((Context) composer.consume(AndroidCompositionLocals_androidKt.getLocalContext()), j, 24);
                Intrinsics.checkNotNullExpressionValue(dateTime, "formatDateTime(...)");
                TextKt.m1514Text4IGK_g(dateTime, OffsetKt.m515offsetVpY3zN4$default(PaddingKt.m558paddingqDBjuR0$default(companion4, Dp.m4370constructorimpl(4), 0.0f, 0.0f, 0.0f, 14, null), 0.0f, Dp.m4370constructorimpl(-2), 1, null), ColorResources_androidKt.colorResource(i4, composer, 0), TextUnitKt.getSp(12), (FontStyle) null, companion3.getW400(), wyk.e(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 199728, 0, 130960);
                composer2 = composer;
            } else {
                composer2 = composer;
                composer2.startReplaceGroup(-1609207353);
            }
            composer2.endReplaceGroup();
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
        return Unit.INSTANCE;
    }

    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    public static final Unit h(Modifier modifier, int i, Function4 item, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(item, "item");
        int i3 = (i2 & 6) == 0 ? (composer.changed(modifier) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i3 |= composer.changed(i) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composer.changedInstance(item) ? 256 : 128;
        }
        if ((i3 & 1171) == 1170 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1523472983, i3, -1, "com.heytap.sports.record.load.cards.ComposableSingletons$ExerciseLoadSummaryCardKt.lambda$-1523472983.<anonymous> (ExerciseLoadSummaryCard.kt:106)");
            }
            Modifier modifierHeight = IntrinsicKt.height(PaddingKt.m554padding3ABfNKs(BackgroundKt.m201backgroundbw27NRU(SizeKt.fillMaxWidth$default(PaddingKt.m556paddingVpY3zN4$default(modifier, Dp.m4370constructorimpl(16), 0.0f, 2, null), 0.0f, 1, null), ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_exercise_load_summary_row, composer, 0), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(14))), Dp.m4370constructorimpl(12)), IntrinsicSize.Min);
            composer.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierHeight);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            composer.startReplaceGroup(-1966303240);
            for (int i4 = 0; i4 < i; i4++) {
                item.invoke(rowScopeInstance, Integer.valueOf(i4), composer, Integer.valueOf((i3 & 896) | 6));
                if (i4 != i - 1) {
                    composer.startReplaceGroup(-825767557);
                    BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.m608width3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m4370constructorimpl(7), 0.0f, Dp.m4370constructorimpl(2), 5, null), Dp.m4370constructorimpl((float) 0.5d)), ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_exercise_load_card_line, composer, 0), null, 2, null), composer, 0);
                } else {
                    composer.startReplaceGroup(-830615275);
                }
                composer.endReplaceGroup();
            }
            composer.endReplaceGroup();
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

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit i(int i, Composer composer, int i2) {
        int i3;
        if ((i2 & 6) == 0) {
            i3 = i2 | (composer.changed(i) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i3 & 19) == 18 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-414772587, i3, -1, "com.heytap.sports.record.load.cards.ComposableSingletons$ExerciseLoadSummaryCardKt.lambda$-414772587.<anonymous> (ExerciseLoadSummaryCard.kt:49)");
            }
            String strStringResource = StringResources_androidKt.stringResource(i, composer, i3 & 14);
            long sp = TextUnitKt.getSp(14);
            FontFamily fontFamilyC = wyk.c(0, 1, null);
            FontWeight w500 = FontWeight.INSTANCE.getW500();
            long jColorResource = ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_exercise_load_card_title, composer, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            float f = 16;
            TextKt.m1514Text4IGK_g(strStringResource, PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(10), Dp.m4370constructorimpl(f), 0.0f, 8, null), jColorResource, sp, (FontStyle) null, w500, fontFamilyC, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 199728, 0, 130960);
            BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.m589height3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(11), Dp.m4370constructorimpl(f), 0.0f, 8, null), Dp.m4370constructorimpl((float) 0.33d)), ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_exercise_load_card_line, composer, 0), null, 2, null), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final Function5<Modifier, Integer, Function4<? super RowScope, ? super Integer, ? super Composer, ? super Integer, Unit>, Composer, Integer, Unit> d() {
        return d;
    }

    @NotNull
    public final Function3<Integer, Composer, Integer, Unit> e() {
        return b;
    }

    @NotNull
    public final Function6<String, String, Long, Modifier, Composer, Integer, Unit> f() {
        return c;
    }
}
