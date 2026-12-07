package com.heytap.sports.record.details.running.pager;

import android.content.Context;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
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
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.core.widget.charts.data.HealthCandleEntry;
import com.heytap.health.sport.SportChartDataUtils;
import com.heytap.sports.R$color;
import com.heytap.sports.R$drawable;
import com.heytap.sports.R$plurals;
import com.heytap.sports.R$string;
import com.heytap.sports.record.details.bean.RunningPostureVideoEntity;
import com.heytap.sports.record.details.cards.SportCardComposeKt;
import com.heytap.sports.record.details.running.card.EvaluationCriteriaTableCardKt;
import com.heytap.sports.record.details.running.pager.TouchdownTimePageKt;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.adh;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.dek;
import com.oplus.aiunit.vision.eq3;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.q5a;
import com.oplus.aiunit.vision.vch;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.xre;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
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

@Metadata(d1 = {"\u0000:\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\u001a{\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00052\u0012\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00060\u00052\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00100\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a+\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00022\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00100\u000fH\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a;\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a%\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00022\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0005H\u0003¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"", "duration", "", "avgStance", "stanceTimeEvaluate", "Landroidx/compose/runtime/MutableState;", "", "Lcom/heytap/health/core/widget/charts/data/HealthCandleEntry;", "chartList", "", "avgRunningSpeed", "Lcom/heytap/sports/record/details/bean/RunningPostureVideoEntity;", "videoEntityState", "", "isPreview", "Lkotlin/Function1;", "", "toInstruction", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(JIILandroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "w", "(ILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "q", "(JILandroidx/compose/runtime/MutableState;ZLandroidx/compose/runtime/Composer;I)V", "value", "D", "(F)F", CmcdData.OBJECT_TYPE_MANIFEST, "(ILandroidx/compose/runtime/MutableState;Landroidx/compose/runtime/Composer;I)V", "sport_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTouchdownTimePage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TouchdownTimePage.kt\ncom/heytap/sports/record/details/running/pager/TouchdownTimePageKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 10 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 11 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,291:1\n74#2,6:292\n80#2:326\n84#2:331\n74#2,6:333\n80#2:367\n84#2:428\n78#3,11:298\n91#3:330\n78#3,11:339\n78#3,11:380\n91#3:413\n91#3:427\n78#3,11:443\n91#3:475\n78#3,11:490\n91#3:522\n78#3,11:530\n91#3:562\n78#3,11:589\n91#3:621\n78#3,11:630\n91#3:662\n456#4,8:309\n464#4,3:323\n467#4,3:327\n456#4,8:350\n464#4,3:364\n456#4,8:391\n464#4,3:405\n467#4,3:410\n467#4,3:424\n456#4,8:454\n464#4,3:468\n467#4,3:472\n456#4,8:501\n464#4,3:515\n467#4,3:519\n456#4,8:541\n464#4,3:555\n467#4,3:559\n456#4,8:600\n464#4,3:614\n467#4,3:618\n456#4,8:641\n464#4,3:655\n467#4,3:659\n3737#5,6:317\n3737#5,6:358\n3737#5,6:399\n3737#5,6:462\n3737#5,6:509\n3737#5,6:549\n3737#5,6:608\n3737#5,6:649\n77#6:332\n1225#7,6:368\n1225#7,6:417\n1225#7,6:429\n1225#7,6:477\n1225#7,6:564\n1225#7,6:570\n1225#7,6:576\n87#8,6:374\n93#8:408\n97#8:414\n87#8,6:524\n93#8:558\n97#8:563\n154#9:409\n154#9:415\n154#9:416\n154#9:423\n154#9:436\n154#9:483\n154#9:582\n154#9:623\n1#10:435\n68#11,6:437\n74#11:471\n78#11:476\n68#11,6:484\n74#11:518\n78#11:523\n68#11,6:583\n74#11:617\n78#11:622\n68#11,6:624\n74#11:658\n78#11:663\n*S KotlinDebug\n*F\n+ 1 TouchdownTimePage.kt\ncom/heytap/sports/record/details/running/pager/TouchdownTimePageKt\n*L\n75#1:292,6\n75#1:326\n75#1:331\n108#1:333,6\n108#1:367\n108#1:428\n75#1:298,11\n75#1:330\n108#1:339,11\n109#1:380,11\n109#1:413\n108#1:427\n164#1:443,11\n164#1:475\n256#1:490,11\n256#1:522\n173#1:530,11\n173#1:562\n265#1:589,11\n265#1:621\n277#1:630,11\n277#1:662\n75#1:309,8\n75#1:323,3\n75#1:327,3\n108#1:350,8\n108#1:364,3\n109#1:391,8\n109#1:405,3\n109#1:410,3\n108#1:424,3\n164#1:454,8\n164#1:468,3\n164#1:472,3\n256#1:501,8\n256#1:515,3\n256#1:519,3\n173#1:541,8\n173#1:555,3\n173#1:559,3\n265#1:600,8\n265#1:614,3\n265#1:618,3\n277#1:641,8\n277#1:655,3\n277#1:659,3\n75#1:317,6\n108#1:358,6\n109#1:399,6\n164#1:462,6\n256#1:509,6\n173#1:549,6\n265#1:608,6\n277#1:649,6\n108#1:332\n111#1:368,6\n139#1:417,6\n161#1:429,6\n237#1:477,6\n211#1:564,6\n212#1:570,6\n219#1:576,6\n109#1:374,6\n109#1:408\n109#1:414\n173#1:524,6\n173#1:558\n173#1:563\n114#1:409\n118#1:415\n143#1:416\n149#1:423\n168#1:436\n260#1:483\n267#1:582\n279#1:623\n164#1:437,6\n164#1:471\n164#1:476\n256#1:484,6\n256#1:518\n256#1:523\n265#1:583,6\n265#1:617\n265#1:622\n277#1:624,6\n277#1:658\n277#1:663\n*E\n"})
/* loaded from: classes7.dex */
public final class TouchdownTimePageKt {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Function1<Integer, Color> {
        public static final a i = new a();

        public final long a(int i2) {
            return adh.a.e(5 - i2);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Color invoke(Integer num) {
            return Color.m2049boximpl(a(num.intValue()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A(final long j, final int i, final int i2, @NotNull final MutableState<List<HealthCandleEntry>> chartList, @NotNull final MutableState<Float> avgRunningSpeed, @NotNull final MutableState<List<RunningPostureVideoEntity>> videoEntityState, boolean z, @NotNull final Function1<? super Integer, Unit> toInstruction, @Nullable Composer composer, final int i3, final int i4) {
        long j2;
        int i5;
        int i6;
        boolean z2;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(chartList, "chartList");
        Intrinsics.checkNotNullParameter(avgRunningSpeed, "avgRunningSpeed");
        Intrinsics.checkNotNullParameter(videoEntityState, "videoEntityState");
        Intrinsics.checkNotNullParameter(toInstruction, "toInstruction");
        Composer composerStartRestartGroup = composer.startRestartGroup(-2096679484);
        if ((i3 & 6) == 0) {
            j2 = j;
            i5 = (composerStartRestartGroup.changed(j2) ? 4 : 2) | i3;
        } else {
            j2 = j;
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i6 = i;
            i5 |= composerStartRestartGroup.changed(i6) ? 32 : 16;
        } else {
            i6 = i;
        }
        if ((i3 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= composerStartRestartGroup.changed(i2) ? 256 : 128;
        }
        if ((i3 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i5 |= composerStartRestartGroup.changed(chartList) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= composerStartRestartGroup.changed(avgRunningSpeed) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i5 |= composerStartRestartGroup.changed(videoEntityState) ? 131072 : 65536;
        }
        int i7 = i4 & 64;
        if (i7 == 0) {
            if ((1572864 & i3) == 0) {
                z2 = z;
                i5 |= composerStartRestartGroup.changed(z2) ? 1048576 : 524288;
            }
            if ((12582912 & i3) == 0) {
                i5 |= composerStartRestartGroup.changedInstance(toInstruction) ? 8388608 : 4194304;
            }
            if ((4793491 & i5) == 4793490 || !composerStartRestartGroup.getSkipping()) {
                if (i7 != 0) {
                    z2 = false;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-2096679484, i5, -1, "com.heytap.sports.record.details.running.pager.TouchdownTimePage (TouchdownTimePage.kt:73)");
                }
                Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null);
                composerStartRestartGroup.startReplaceableGroup(-483455358);
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composerStartRestartGroup, 48);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor = companion.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierVerticalScroll$default);
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.useNode();
                } else {
                    composerStartRestartGroup.createNode(constructor);
                }
                composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i8 = i5 >> 6;
                int i9 = i8 & 14;
                w(i2, toInstruction, composerStartRestartGroup, ((i5 >> 18) & 112) | i9);
                int i10 = i5 >> 9;
                q(j2, i6, chartList, z2, composerStartRestartGroup, (i5 & 126) | ((i5 >> 3) & 896) | (i10 & 7168));
                m(i2, avgRunningSpeed, composerStartRestartGroup, i9 | (i10 & 112));
                q5a.d(StringResources_androidKt.stringResource(R$string.sports_table_touchdown_time_training, composerStartRestartGroup, 0), StringResources_androidKt.stringResource(R$string.sports_table_touchdown_time_training_explanation, composerStartRestartGroup, 0), 2, videoEntityState, false, composerStartRestartGroup, (i8 & 7168) | RendererCapabilities.DECODER_SUPPORT_MASK, 16);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            final boolean z3 = z2;
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.vkn
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TouchdownTimePageKt.B(j, i, i2, chartList, avgRunningSpeed, videoEntityState, z3, toInstruction, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i5 |= 1572864;
        z2 = z;
        if ((12582912 & i3) == 0) {
        }
        if ((4793491 & i5) == 4793490) {
            if (i7 != 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            Alignment.Horizontal centerHorizontally2 = Alignment.INSTANCE.getCenterHorizontally();
            Modifier modifierVerticalScroll$default2 = ScrollKt.verticalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally2, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor2 = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierVerticalScroll$default2);
            if (composerStartRestartGroup.getApplier() == null) {
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
            }
            composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy2, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap2, companion2.getSetResolvedCompositionLocals());
            setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (!composerM1583constructorimpl.getInserting()) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                int i82 = i5 >> 6;
                int i92 = i82 & 14;
                w(i2, toInstruction, composerStartRestartGroup, ((i5 >> 18) & 112) | i92);
                int i102 = i5 >> 9;
                q(j2, i6, chartList, z2, composerStartRestartGroup, (i5 & 126) | ((i5 >> 3) & 896) | (i102 & 7168));
                m(i2, avgRunningSpeed, composerStartRestartGroup, i92 | (i102 & 112));
                q5a.d(StringResources_androidKt.stringResource(R$string.sports_table_touchdown_time_training, composerStartRestartGroup, 0), StringResources_androidKt.stringResource(R$string.sports_table_touchdown_time_training_explanation, composerStartRestartGroup, 0), 2, videoEntityState, false, composerStartRestartGroup, (i82 & 7168) | RendererCapabilities.DECODER_SUPPORT_MASK, 16);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
        }
        final boolean z32 = z2;
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final Unit B(long j, int i, int i2, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, boolean z, Function1 function1, int i3, int i4, Composer composer, int i5) {
        A(j, i, i2, mutableState, mutableState2, mutableState3, z, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
        return Unit.INSTANCE;
    }

    public static final float D(float f) {
        if (f < 100.0f) {
            return 100.0f;
        }
        if (f > 600.0f) {
            return 600.0f;
        }
        return f;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void m(final int i, final MutableState<Float> mutableState, Composer composer, final int i2) {
        int i3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Composer composerStartRestartGroup = composer.startRestartGroup(136366182);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(mutableState) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(136366182, i3, -1, "com.heytap.sports.record.details.running.pager.EvaluationCriteria (TouchdownTimePage.kt:235)");
            }
            if (composerStartRestartGroup.rememberedValue() == Composer.INSTANCE.getEmpty()) {
                composerStartRestartGroup.updateRememberedValue(mutableState);
            }
            if (i <= 0) {
                f2b.o("TouchdownTimePage", "EvaluationCriteria is invalid");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    function2 = new Function2() { // from class: com.oplus.aiunit.vision.eln
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TouchdownTimePageKt.n(i, mutableState, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                    scopeUpdateScopeEndRestartGroup.updateScope(function2);
                }
                return;
            }
            adh adhVar = adh.a;
            int iA = adhVar.a((int) mutableState.getValue().floatValue());
            final List listMutableListOf = CollectionsKt.mutableListOf(w0h.j(R$string.sports_running_posture_touchdown_time_grade_evaluation_excellent), w0h.j(R$string.sports_running_posture_touchdown_time_grade_evaluation_good), w0h.j(R$string.sports_running_posture_touchdown_time_grade_evaluation_average), w0h.j(R$string.sports_running_posture_touchdown_time_grade_evaluation_bad), w0h.j(R$string.sports_running_posture_touchdown_time_grade_evaluation_poor));
            final ArrayList arrayList = new ArrayList(adhVar.l(i, iA));
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, 3, null), 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, 0);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            SportCardComposeKt.Z(ComposableLambdaKt.rememberComposableLambda(1716561755, true, new Function3() { // from class: com.oplus.aiunit.vision.fln
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return TouchdownTimePageKt.o(listMutableListOf, arrayList, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 6);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.oplus.aiunit.vision.gln
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TouchdownTimePageKt.p(i, mutableState, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    public static final Unit n(int i, MutableState mutableState, int i2, Composer composer, int i3) {
        m(i, mutableState, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit o(List list, ArrayList arrayList, ColumnScope LayoutCardRootColumn, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(LayoutCardRootColumn, "$this$LayoutCardRootColumn");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1716561755, i, -1, "com.heytap.sports.record.details.running.pager.EvaluationCriteria.<anonymous>.<anonymous> (TouchdownTimePage.kt:262)");
            }
            SportCardComposeKt.h0(R$string.sports_running_posture_touchdown_time_evaluation_criteria_title, null, composer, 0, 2);
            EvaluationCriteriaTableCardKt.h(list, arrayList, composer, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            float f = 16;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(SizeKt.m594requiredHeightInVpY3zN4$default(PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(f), 0.0f, Dp.m4370constructorimpl(f), 0.0f, 10, null), 0.0f, 0.0f, 3, null), 0.0f, 1, null);
            composer.startReplaceableGroup(733328855);
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            String strJ = w0h.j(R$string.sports_running_posture_touchdown_time_evaluation_criteria_tip_title);
            long sp = TextUnitKt.getSp(10);
            int i2 = R$color.sports_record_card_level_text;
            TextKt.m1514Text4IGK_g(strJ, (Modifier) null, ColorResources_androidKt.colorResource(i2, composer, 0), sp, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, ConfigPackage.FRAME_SIZE_4, 0, 131058);
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(SizeKt.m594requiredHeightInVpY3zN4$default(PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(f), 0.0f, Dp.m4370constructorimpl(f), 0.0f, 10, null), 0.0f, 0.0f, 3, null), 0.0f, 1, null);
            composer.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default2);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRememberBoxMeasurePolicy2, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            TextKt.m1514Text4IGK_g(w0h.j(R$string.sports_running_posture_touchdown_time_evaluation_criteria_tip_desc), (Modifier) null, ColorResources_androidKt.colorResource(i2, composer, 0), TextUnitKt.getSp(10), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, ConfigPackage.FRAME_SIZE_4, 0, 131058);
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

    public static final Unit p(int i, MutableState mutableState, int i2, Composer composer, int i3) {
        m(i, mutableState, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void q(final long j, final int i, final MutableState<List<HealthCandleEntry>> mutableState, final boolean z, Composer composer, final int i2) {
        final long j2;
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-672361567);
        if ((i2 & 6) == 0) {
            j2 = j;
            i3 = (composerStartRestartGroup.changed(j2) ? 4 : 2) | i2;
        } else {
            j2 = j;
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(i) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changed(mutableState) ? 256 : 128;
        }
        if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-672361567, i3, -1, "com.heytap.sports.record.details.running.pager.LayoutChartCard (TouchdownTimePage.kt:159)");
            }
            if (composerStartRestartGroup.rememberedValue() == Composer.INSTANCE.getEmpty()) {
                composerStartRestartGroup.updateRememberedValue(mutableState);
            }
            if (mutableState.getValue().isEmpty() || i < 0) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.bln
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TouchdownTimePageKt.r(j, i, mutableState, z, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Iterator<T> it = mutableState.getValue().iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            float low = ((HealthCandleEntry) it.next()).getLow();
            while (it.hasNext()) {
                low = Math.min(low, ((HealthCandleEntry) it.next()).getLow());
            }
            final float fD = D(low);
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, 3, null), 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, 0);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            SportCardComposeKt.Z(ComposableLambdaKt.rememberComposableLambda(1497236566, true, new Function3() { // from class: com.oplus.aiunit.vision.cln
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return TouchdownTimePageKt.s(j2, z, mutableState, i, fD, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 6);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.dln
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TouchdownTimePageKt.v(j, i, mutableState, z, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit r(long j, int i, MutableState mutableState, boolean z, int i2, Composer composer, int i3) {
        q(j, i, mutableState, z, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit s(long j, boolean z, MutableState mutableState, int i, float f, ColumnScope LayoutCardRootColumn, Composer composer, int i2) {
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(LayoutCardRootColumn, "$this$LayoutCardRootColumn");
        if ((i2 & 17) == 16 && composer2.getSkipping()) {
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1497236566, i2, -1, "com.heytap.sports.record.details.running.pager.LayoutChartCard.<anonymous>.<anonymous> (TouchdownTimePage.kt:170)");
            }
            SportCardComposeKt.h0(R$string.sports_running_posture_touchdown_time, null, composer2, 0, 2);
            Modifier modifierWrapContentHeight$default = SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, 3, null);
            composer2.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer2, 0);
            composer2.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierWrapContentHeight$default);
            if (composer2.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor);
            } else {
                composer2.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composer2);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
            composer2.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            String strStringResource = StringResources_androidKt.stringResource(R$string.sports_running_posture_avg_touchdown_time, composer2, 0);
            String strH = c3d.h(i);
            int i3 = R$plurals.sports_unit_ms;
            SportCardComposeKt.O(rowScopeInstance, strStringResource, strH, eq3.c(i3, i, new Object[]{""}, composer2, 0), null, composer2, 6, 8);
            int i4 = (int) f;
            SportCardComposeKt.O(rowScopeInstance, StringResources_androidKt.stringResource(R$string.sports_running_posture_min_touchdown_time, composer2, 0), c3d.h(i4), eq3.c(i3, i4, new Object[]{""}, composer2, 0), null, composer2, 6, 8);
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            float fU = SportChartDataUtils.a.u(j);
            if (z) {
                composer2.startReplaceGroup(932227724);
            } else {
                composer2.startReplaceGroup(30342681);
                float f2 = fU * 60.0f * 1000;
                List mutableList = CollectionsKt.toMutableList((Collection) mutableState.getValue());
                Object objRememberedValue = composer2.rememberedValue();
                Composer.Companion companion2 = Composer.INSTANCE;
                if (objRememberedValue == companion2.getEmpty()) {
                    objRememberedValue = TouchdownTimePageKt$LayoutChartCard$3$1$2$1.INSTANCE;
                    composer2.updateRememberedValue(objRememberedValue);
                }
                Function1 function1 = (Function1) objRememberedValue;
                Object objRememberedValue2 = composer2.rememberedValue();
                if (objRememberedValue2 == companion2.getEmpty()) {
                    objRememberedValue2 = new Function2() { // from class: com.oplus.aiunit.vision.wkn
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return Float.valueOf(TouchdownTimePageKt.t((Float) obj, (Float) obj2));
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue2);
                }
                Function2 function2 = (Function2) objRememberedValue2;
                Object objRememberedValue3 = composer2.rememberedValue();
                if (objRememberedValue3 == companion2.getEmpty()) {
                    objRememberedValue3 = new Function2() { // from class: com.oplus.aiunit.vision.xkn
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TouchdownTimePageKt.u(((Integer) obj).intValue(), ((Double) obj2).doubleValue());
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue3);
                }
                SportCardComposeKt.I(-15602, 0.65f, 60, 100, f2, j, mutableList, function1, null, function2, null, (Function2) objRememberedValue3, composer2, 817892784, 48, 1280);
                composer2 = composer2;
            }
            composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final float t(Float f, Float f2) {
        float f3;
        double dCeil;
        if (f != null) {
            f3 = 10;
            dCeil = Math.floor(f.floatValue() / f3);
        } else {
            if (f2 == null) {
                return 0.0f;
            }
            float fFloatValue = f2.floatValue();
            f3 = 10;
            dCeil = Math.ceil(fFloatValue / f3);
        }
        return ((float) dCeil) * f3;
    }

    public static final String u(int i, double d) {
        return c3d.h((int) d);
    }

    public static final Unit v(long j, int i, MutableState mutableState, boolean z, int i2, Composer composer, int i3) {
        q(j, i, mutableState, z, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void w(final int i, final Function1<? super Integer, Unit> function1, Composer composer, final int i2) {
        int i3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-2009436665);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2009436665, i3, -1, "com.heytap.sports.record.details.running.pager.TouchdownTimeLevelCard (TouchdownTimePage.kt:105)");
            }
            if (i == 0) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    function2 = new Function2() { // from class: com.oplus.aiunit.vision.ykn
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TouchdownTimePageKt.x(i, function1, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                    scopeUpdateScopeEndRestartGroup.updateScope(function2);
                }
                return;
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierA = vch.a(companion, (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext()));
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Vertical top = arrangement.getTop();
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierA);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            Alignment.Vertical centerVertically = companion2.getCenterVertically();
            boolean z = (i3 & 112) == 32;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.zkn
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TouchdownTimePageKt.y(function1);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Modifier modifierM236clickableXHw0xAI$default = ClickableKt.m236clickableXHw0xAI$default(companion, false, null, null, (Function0) objRememberedValue, 7, null);
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM236clickableXHw0xAI$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            xre.c(StringResources_androidKt.stringResource(R$string.sports_running_posture_touchdown_time_level_card_title, composerStartRestartGroup, 0), null, 0, 0L, false, composerStartRestartGroup, 0, 30);
            float f = 4;
            SpacerKt.Spacer(SizeKt.m608width3ABfNKs(companion, Dp.m4370constructorimpl(f)), composerStartRestartGroup, 6);
            ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.sports_record_info, composerStartRestartGroup, 0), (String) null, (Modifier) null, (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 124);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            float f2 = 12;
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f2)), composerStartRestartGroup, 6);
            adh adhVar = adh.a;
            xre.c(StringResources_androidKt.stringResource(adhVar.d(i), composerStartRestartGroup, 0), null, 0, TextUnitKt.getSp(24), false, composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 22);
            float f3 = 6.0f - i;
            int i4 = R$color.sports_record_card_level_text;
            long jColorResource = ColorResources_androidKt.colorResource(i4, composerStartRestartGroup, 0);
            long jColorResource2 = ColorResources_androidKt.colorResource(R$color.sports_level_bar_cursor, composerStartRestartGroup, 0);
            Float[] fArr = {Float.valueOf(0.5f), Float.valueOf(1.5f), Float.valueOf(2.5f), Float.valueOf(3.5f), Float.valueOf(4.5f), Float.valueOf(5.5f)};
            String[] strArr = {StringResources_androidKt.stringResource(adhVar.d(5), composerStartRestartGroup, 0), StringResources_androidKt.stringResource(adhVar.d(4), composerStartRestartGroup, 0), StringResources_androidKt.stringResource(adhVar.d(3), composerStartRestartGroup, 0), StringResources_androidKt.stringResource(adhVar.d(2), composerStartRestartGroup, 0), StringResources_androidKt.stringResource(adhVar.d(1), composerStartRestartGroup, 0)};
            Modifier modifierM557paddingqDBjuR0 = PaddingKt.m557paddingqDBjuR0(SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), null, false, 3, null), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(18), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f));
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = a.i;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            dek.n(f3, 0.0f, 0L, jColorResource, true, 0.0f, 0.0f, 0.0f, jColorResource2, modifierM557paddingqDBjuR0, false, false, (Function1) objRememberedValue2, fArr, strArr, null, composerStartRestartGroup, 24576, 438, 32998);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.sports_running_posture_touchdown_time_level_des, composerStartRestartGroup, 0), PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f), 0.0f, 8, null), ColorResources_androidKt.colorResource(i4, composerStartRestartGroup, 0), TextUnitKt.getSp(10), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 0, 131056);
            composerStartRestartGroup = composerStartRestartGroup;
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.oplus.aiunit.vision.aln
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TouchdownTimePageKt.z(i, function1, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    public static final Unit x(int i, Function1 function1, int i2, Composer composer, int i3) {
        w(i, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit y(Function1 function1) {
        function1.invoke(1);
        return Unit.INSTANCE;
    }

    public static final Unit z(int i, Function1 function1, int i2, Composer composer, int i3) {
        w(i, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }
}
