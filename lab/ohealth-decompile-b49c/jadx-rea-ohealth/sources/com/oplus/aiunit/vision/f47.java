package com.oplus.aiunit.vision;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.IntrinsicKt;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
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
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalAchievement;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u000e\u0010\tR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/f47;", "Lcom/oplus/aiunit/vision/qc9;", "<init>", "()V", "", TtmlNode.TAG_P, "()I", "", CmcdData.STREAMING_FORMAT_HLS, "(Landroidx/compose/runtime/Composer;I)V", DBPhysicalMentalAchievement.LEVEL, "Landroidx/compose/ui/graphics/Color;", "z", "(I)J", "x", "", "b", "Ljava/util/List;", "lvTitles", "c", "lvContents", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExerciseIntensityHelpPageCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExerciseIntensityHelpPageCompose.kt\ncom/heytap/sports/record/details/widget/ExerciseIntensityHelpPageCompose\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,161:1\n154#2:162\n154#2:169\n154#2:205\n154#2:241\n154#2:242\n154#2:282\n154#2:283\n154#2:284\n154#2:285\n154#2:376\n154#2:377\n154#2:378\n1225#3,6:163\n74#4,6:170\n80#4:204\n73#4,7:320\n80#4:355\n84#4:360\n84#4:375\n78#5,11:176\n78#5,11:212\n78#5,11:248\n91#5:280\n78#5,11:291\n78#5,11:327\n91#5:359\n91#5:364\n91#5:369\n91#5:374\n456#6,8:187\n464#6,3:201\n456#6,8:223\n464#6,3:237\n456#6,8:259\n464#6,3:273\n467#6,3:277\n456#6,8:302\n464#6,3:316\n456#6,8:338\n464#6,3:352\n467#6,3:356\n467#6,3:361\n467#6,3:366\n467#6,3:371\n3737#7,6:195\n3737#7,6:231\n3737#7,6:267\n3737#7,6:310\n3737#7,6:346\n87#8,6:206\n93#8:240\n97#8:370\n69#9,5:243\n74#9:276\n78#9:281\n69#9,5:286\n74#9:319\n78#9:365\n*S KotlinDebug\n*F\n+ 1 ExerciseIntensityHelpPageCompose.kt\ncom/heytap/sports/record/details/widget/ExerciseIntensityHelpPageCompose\n*L\n70#1:162\n100#1:169\n107#1:205\n113#1:241\n115#1:242\n125#1:282\n130#1:283\n132#1:284\n133#1:285\n77#1:376\n82#1:377\n87#1:378\n72#1:163,6\n97#1:170,6\n97#1:204\n136#1:320,7\n136#1:355\n136#1:360\n97#1:375\n97#1:176,11\n103#1:212,11\n109#1:248,11\n109#1:280\n126#1:291,11\n136#1:327,11\n136#1:359\n126#1:364\n103#1:369\n97#1:374\n97#1:187,8\n97#1:201,3\n103#1:223,8\n103#1:237,3\n109#1:259,8\n109#1:273,3\n109#1:277,3\n126#1:302,8\n126#1:316,3\n136#1:338,8\n136#1:352,3\n136#1:356,3\n126#1:361,3\n103#1:366,3\n97#1:371,3\n97#1:195,6\n103#1:231,6\n109#1:267,6\n126#1:310,6\n136#1:346,6\n103#1:206,6\n103#1:240\n103#1:370\n109#1:243,5\n109#1:276\n109#1:281\n126#1:286,5\n126#1:319\n126#1:365\n*E\n"})
/* loaded from: classes7.dex */
public final class f47 extends qc9 {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<Integer> lvTitles = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(com.heytap.sports.R$string.sports_exercise_intensity_lv_title0), Integer.valueOf(com.heytap.sports.R$string.sports_exercise_intensity_lv_title1), Integer.valueOf(com.heytap.sports.R$string.sports_exercise_intensity_lv_title2), Integer.valueOf(com.heytap.sports.R$string.sports_exercise_intensity_lv_title3), Integer.valueOf(com.heytap.sports.R$string.sports_exercise_intensity_lv_title4), Integer.valueOf(com.heytap.sports.R$string.sports_exercise_intensity_lv_title5), Integer.valueOf(com.heytap.sports.R$string.sports_exercise_intensity_lv_title6), Integer.valueOf(com.heytap.sports.R$string.sports_exercise_intensity_lv_title7), Integer.valueOf(com.heytap.sports.R$string.sports_exercise_intensity_lv_title8), Integer.valueOf(com.heytap.sports.R$string.sports_exercise_intensity_lv_title9), Integer.valueOf(com.heytap.sports.R$string.sports_exercise_intensity_lv_title10)});

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final List<Integer> lvContents = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(com.heytap.sports.R$string.sports_exercise_intensity_lv_content0), Integer.valueOf(com.heytap.sports.R$string.sports_exercise_intensity_lv_content1), Integer.valueOf(com.heytap.sports.R$string.sports_exercise_intensity_lv_content2), Integer.valueOf(com.heytap.sports.R$string.sports_exercise_intensity_lv_content3), Integer.valueOf(com.heytap.sports.R$string.sports_exercise_intensity_lv_content4), Integer.valueOf(com.heytap.sports.R$string.sports_exercise_intensity_lv_content5), Integer.valueOf(com.heytap.sports.R$string.sports_exercise_intensity_lv_content6), Integer.valueOf(com.heytap.sports.R$string.sports_exercise_intensity_lv_content7), Integer.valueOf(com.heytap.sports.R$string.sports_exercise_intensity_lv_content8), Integer.valueOf(com.heytap.sports.R$string.sports_exercise_intensity_lv_content9), Integer.valueOf(com.heytap.sports.R$string.sports_exercise_intensity_lv_content10)});

    public static final Unit u(final f47 f47Var, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1106456075, true, new Function3() { // from class: com.oplus.aiunit.vision.d47
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return f47.v(this.i, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, cn3.a.b(), 3, null);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit v(f47 f47Var, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1106456075, i, -1, "com.heytap.sports.record.details.widget.ExerciseIntensityHelpPageCompose.LayoutContent.<anonymous>.<anonymous>.<anonymous> (ExerciseIntensityHelpPageCompose.kt:73)");
            }
            String strStringResource = StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_exercise_intensity_instruction_title1, composer, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            float f = 30;
            f47Var.i(true, strStringResource, PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(f), 0.0f, 0.0f, 13, null), composer, TemplateImageItem.DEFAULT_WIDTH);
            f47Var.i(false, StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_exercise_intensity_instruction_content1, composer, 0), PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(5), 0.0f, 0.0f, 13, null), composer, TemplateImageItem.DEFAULT_WIDTH);
            f47Var.i(true, StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_exercise_intensity_instruction_title2, composer, 0), PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(f), 0.0f, 0.0f, 13, null), composer, TemplateImageItem.DEFAULT_WIDTH);
            f47Var.x(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit w(f47 f47Var, int i, Composer composer, int i2) {
        f47Var.h(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit y(f47 f47Var, int i, Composer composer, int i2) {
        f47Var.x(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.qc9
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public void h(@Nullable Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1249187231);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1249187231, i2, -1, "com.heytap.sports.record.details.widget.ExerciseIntensityHelpPageCompose.LayoutContent (ExerciseIntensityHelpPageCompose.kt:65)");
            }
            float f = 24;
            Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), Dp.m4370constructorimpl(f), 0.0f, Dp.m4370constructorimpl(f), 0.0f, 10, null), 0.0f, 1, null);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.b47
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return f47.u(this.i, (LazyListScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            LazyDslKt.LazyColumn(modifierFillMaxHeight$default, null, null, false, null, null, null, false, (Function1) objRememberedValue, composerStartRestartGroup, 6, 254);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.c47
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return f47.w(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // com.oplus.aiunit.vision.qc9
    public int p() {
        return com.heytap.sports.R$string.sports_exercise_intensity_card_title;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void x(Composer composer, final int i) {
        int i2;
        Composer composer2;
        int i3 = 1;
        Composer composerStartRestartGroup = composer.startRestartGroup(1037653624);
        int i4 = 4;
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1037653624, i2, -1, "com.heytap.sports.record.details.widget.ExerciseIntensityHelpPageCompose.LevelTable (ExerciseIntensityHelpPageCompose.kt:95)");
            }
            float f = 0.0f;
            Object obj = null;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            int i5 = 0;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            int i6 = -1323940314;
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            int i7 = 2058660585;
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(-449256845);
            int i8 = 0;
            while (i8 < 11) {
                Modifier.Companion companion2 = Modifier.INSTANCE;
                Modifier modifierM558paddingqDBjuR0$default2 = PaddingKt.m558paddingqDBjuR0$default(IntrinsicKt.height(SizeKt.fillMaxWidth$default(companion2, f, i3, obj), IntrinsicSize.Min), 0.0f, Dp.m4370constructorimpl((i8 == i4 || i8 == 7 || i8 == 9) ? 5 : i5), 0.0f, 0.0f, 13, null);
                composerStartRestartGroup.startReplaceableGroup(693286680);
                Arrangement arrangement = Arrangement.INSTANCE;
                Arrangement.Horizontal start = arrangement.getStart();
                Alignment.Companion companion3 = Alignment.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(start, companion3.getTop(), composerStartRestartGroup, i5);
                composerStartRestartGroup.startReplaceableGroup(i6);
                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, i5);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor2 = companion4.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default2);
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
                boolean z = i5;
                Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy, companion4.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion4.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion4.getSetCompositeKeyHash();
                if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, Integer.valueOf(z ? 1 : 0));
                composerStartRestartGroup.startReplaceableGroup(i7);
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                float f2 = i3;
                Modifier modifierM554padding3ABfNKs = PaddingKt.m554padding3ABfNKs(BackgroundKt.m202backgroundbw27NRU$default(PaddingKt.m554padding3ABfNKs(SizeKt.fillMaxHeight$default(RowScope.weight$default(rowScopeInstance, companion2, 58.0f, false, 2, null), f, i3, obj), Dp.m4370constructorimpl(f2)), z(i8), null, 2, null), Dp.m4370constructorimpl(9));
                Alignment center = companion3.getCenter();
                composerStartRestartGroup.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(center, z, composerStartRestartGroup, 6);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, z ? 1 : 0);
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor3 = companion4.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierM554padding3ABfNKs);
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor3);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM1583constructorimpl3 = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRememberBoxMeasurePolicy, companion4.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion4.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion4.getSetCompositeKeyHash();
                if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(i7);
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                String strValueOf = i8 == 0 ? "<1" : String.valueOf(i8);
                FontWeight.Companion companion5 = FontWeight.INSTANCE;
                FontWeight w400 = companion5.getW400();
                int i9 = i8;
                long sp = TextUnitKt.getSp(14);
                int i10 = com.heytap.sports.R$color.sports_record_instruction_title;
                Composer composer3 = composerStartRestartGroup;
                TextKt.m1514Text4IGK_g(strValueOf, (Modifier) null, ColorResources_androidKt.colorResource(i10, composerStartRestartGroup, 0), sp, (FontStyle) null, w400, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 199680, 0, 131026);
                composer3.endReplaceableGroup();
                composer3.endNode();
                composer3.endReplaceableGroup();
                composer3.endReplaceableGroup();
                BoxKt.Box(SizeKt.m608width3ABfNKs(companion2, Dp.m4370constructorimpl(2)), composer3, 6);
                Modifier modifierM558paddingqDBjuR0$default3 = PaddingKt.m558paddingqDBjuR0$default(PaddingKt.m556paddingVpY3zN4$default(BackgroundKt.m202backgroundbw27NRU$default(PaddingKt.m554padding3ABfNKs(SizeKt.fillMaxHeight$default(RowScope.weight$default(rowScopeInstance, companion2, 252.0f, false, 2, null), 0.0f, 1, null), Dp.m4370constructorimpl(f2)), z(i9), null, 2, null), 0.0f, Dp.m4370constructorimpl(10), 1, null), Dp.m4370constructorimpl(30), 0.0f, 0.0f, 0.0f, 14, null);
                Alignment centerStart = companion3.getCenterStart();
                composer3.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(centerStart, false, composer3, 6);
                composer3.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                CompositionLocalMap currentCompositionLocalMap4 = composer3.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor4 = companion4.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default3);
                if (composer3.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    composer3.createNode(constructor4);
                } else {
                    composer3.useNode();
                }
                Composer composerM1583constructorimpl4 = Updater.m1583constructorimpl(composer3);
                Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyRememberBoxMeasurePolicy2, companion4.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap4, companion4.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = companion4.getSetCompositeKeyHash();
                if (composerM1583constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                    composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                    composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                }
                function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer3)), composer3, 0);
                composer3.startReplaceableGroup(2058660585);
                composer3.startReplaceableGroup(-483455358);
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion3.getStart(), composer3, 0);
                composer3.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                CompositionLocalMap currentCompositionLocalMap5 = composer3.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor5 = companion4.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf5 = LayoutKt.modifierMaterializerOf(companion2);
                if (composer3.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    composer3.createNode(constructor5);
                } else {
                    composer3.useNode();
                }
                Composer composerM1583constructorimpl5 = Updater.m1583constructorimpl(composer3);
                Updater.m1590setimpl(composerM1583constructorimpl5, measurePolicyColumnMeasurePolicy2, companion4.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl5, currentCompositionLocalMap5, companion4.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = companion4.getSetCompositeKeyHash();
                if (composerM1583constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                    composerM1583constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                    composerM1583constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                }
                function3ModifierMaterializerOf5.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer3)), composer3, 0);
                composer3.startReplaceableGroup(2058660585);
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(this.lvTitles.get(i9).intValue(), composer3, 0), (Modifier) null, ColorResources_androidKt.colorResource(i10, composer3, 0), TextUnitKt.getSp(14), (FontStyle) null, companion5.getW400(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 199680, 0, 131026);
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(this.lvContents.get(i9).intValue(), composer3, 0), (Modifier) null, ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_record_instruction_content, composer3, 0), TextUnitKt.getSp(12), (FontStyle) null, companion5.getW400(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 199680, 0, 131026);
                composer3.endReplaceableGroup();
                composer3.endNode();
                composer3.endReplaceableGroup();
                composer3.endReplaceableGroup();
                composer3.endReplaceableGroup();
                composer3.endNode();
                composer3.endReplaceableGroup();
                composer3.endReplaceableGroup();
                composer3.endReplaceableGroup();
                composer3.endNode();
                composer3.endReplaceableGroup();
                composer3.endReplaceableGroup();
                i8 = i9 + 1;
                i5 = 0;
                composerStartRestartGroup = composer3;
                i3 = 1;
                i4 = 4;
                f = 0.0f;
                obj = null;
                i6 = -1323940314;
                i7 = 2058660585;
            }
            composer2 = composerStartRestartGroup;
            composer2.endReplaceGroup();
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.e47
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return f47.y(this.i, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    public final long z(int level) {
        return (level < 0 || level >= 4) ? (4 > level || level >= 7) ? (7 > level || level >= 9) ? ColorKt.Color(652950319) : ColorKt.Color(654276352) : ColorKt.Color(654291456) : ColorKt.Color(637582611);
    }
}
