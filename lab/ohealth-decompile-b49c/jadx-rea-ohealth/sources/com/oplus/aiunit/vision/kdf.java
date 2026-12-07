package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Typeface;
import android.text.format.DateFormat;
import android.view.ViewGroup;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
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
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.VectorPainterKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.res.VectorResources_androidKt;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.AndroidTypeface_androidKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.common.C;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.extractor.WavUtil;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBAssessmentRecord;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.health.cardiovascular.model.MultipleSignsAnalysis;
import com.heytap.health.cardiovascular.model.SingleOsaInfo;
import com.heytap.health.cardiovascular.model.SnoreAnalysis;
import com.heytap.health.cardiovascular.model.SnoreResult;
import com.heytap.health.cardiovascular.ui.quicklycheckdetail.QuickCheckupChartKt;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.heytap.health.core.widget.charts.SnoreRoundChart;
import com.heytap.health.core.widget.charts.data.SnoreLevelData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.watch.commonnotification.NTFCmdId;
import com.heytap.wearable.support.watchface.common.utils.SysFontMode;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.y4h;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000N\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a<\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0011\u0010\b\u001a\r\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001a!\u0010\r\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a)\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0019\u0010\u0017\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a#\u0010\u001d\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0017\u0010 \u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u0019H\u0003¢\u0006\u0004\b \u0010!\u001a3\u0010'\u001a\u00020\u00062\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"2\u0014\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0006\u0018\u00010%H\u0007¢\u0006\u0004\b'\u0010(¨\u0006)"}, d2 = {"", "titleId", "subTitleId", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", DataCollection.CONTENT, UserInfo.SEX_FEMALE, "(IILandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "ecgDiagnosisResults", RecordCombinedLineChart.KEY_HEART_RATE, "x", "(ILjava/lang/Integer;Landroidx/compose/runtime/Composer;I)V", "", DBAssessmentRecord.PWV, "pwvLevel", "age", ExifInterface.GPS_DIRECTION_TRUE, "(FILjava/lang/Integer;Landroidx/compose/runtime/Composer;I)V", "Lcom/heytap/health/cardiovascular/model/MultipleSignsAnalysis;", "analysis", "X", "(Lcom/heytap/health/cardiovascular/model/MultipleSignsAnalysis;Landroidx/compose/runtime/Composer;I)V", "Lcom/heytap/health/cardiovascular/model/SnoreAnalysis;", "weekAnalysis", "Lcom/heytap/health/cardiovascular/model/SingleOsaInfo;", "singleSnore", "H", "(Lcom/heytap/health/cardiovascular/model/SnoreAnalysis;Lcom/heytap/health/cardiovascular/model/SingleOsaInfo;Landroidx/compose/runtime/Composer;I)V", "data", "M", "(Lcom/heytap/health/cardiovascular/model/SnoreAnalysis;Landroidx/compose/runtime/Composer;I)V", "", "Lcom/oplus/aiunit/vision/y4h;", "noRiskList", "Lkotlin/Function1;", "clickBlock", "B", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "cardiovascular_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQuicklyCheckupRiskCardCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuicklyCheckupRiskCardCompose.kt\ncom/heytap/health/cardiovascular/ui/quicklycheckdetail/QuicklyCheckupRiskCardComposeKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 10 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 11 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,486:1\n154#2:487\n154#2:523\n154#2:524\n164#2:525\n154#2:526\n154#2:527\n154#2:577\n154#2:590\n154#2:591\n154#2:635\n154#2:636\n154#2:672\n154#2:684\n154#2:685\n154#2:686\n154#2:729\n74#3,6:488\n80#3:522\n74#3,6:528\n80#3:562\n84#3:567\n84#3:572\n74#3,6:592\n80#3:626\n84#3:683\n78#4,11:494\n78#4,11:534\n91#4:566\n91#4:571\n78#4,11:598\n78#4,11:643\n91#4:676\n91#4:682\n78#4,11:695\n91#4:727\n456#5,8:505\n464#5,3:519\n456#5,8:545\n464#5,3:559\n467#5,3:563\n467#5,3:568\n456#5,8:609\n464#5,3:623\n456#5,8:654\n464#5,3:668\n467#5,3:673\n467#5,3:679\n456#5,8:706\n464#5,3:720\n467#5,3:724\n3737#6,6:513\n3737#6,6:553\n3737#6,6:617\n3737#6,6:662\n3737#6,6:714\n1563#7:573\n1634#7,3:574\n1878#7,2:627\n1880#7:678\n1225#8,6:578\n1225#8,6:584\n1225#8,6:629\n87#9,6:637\n93#9:671\n97#9:677\n1#10:687\n67#11,7:688\n74#11:723\n78#11:728\n*S KotlinDebug\n*F\n+ 1 QuicklyCheckupRiskCardCompose.kt\ncom/heytap/health/cardiovascular/ui/quicklycheckdetail/QuicklyCheckupRiskCardComposeKt\n*L\n75#1:487\n77#1:523\n84#1:524\n92#1:525\n94#1:526\n97#1:527\n326#1:577\n404#1:590\n405#1:591\n439#1:635\n441#1:636\n471#1:672\n152#1:684\n190#1:685\n223#1:686\n301#1:729\n75#1:488,6\n75#1:522\n97#1:528,6\n97#1:562\n97#1:567\n75#1:572\n402#1:592,6\n402#1:626\n402#1:683\n75#1:494,11\n97#1:534,11\n97#1:566\n75#1:571\n402#1:598,11\n437#1:643,11\n437#1:676\n402#1:682\n291#1:695,11\n291#1:727\n75#1:505,8\n75#1:519,3\n97#1:545,8\n97#1:559,3\n97#1:563,3\n75#1:568,3\n402#1:609,8\n402#1:623,3\n437#1:654,8\n437#1:668,3\n437#1:673,3\n402#1:679,3\n291#1:706,8\n291#1:720,3\n291#1:724,3\n75#1:513,6\n97#1:553,6\n402#1:617,6\n437#1:662,6\n291#1:714,6\n316#1:573\n316#1:574,3\n407#1:627,2\n407#1:678\n328#1:578,6\n369#1:584,6\n431#1:629,6\n437#1:637,6\n437#1:671\n437#1:677\n291#1:688,7\n291#1:723\n291#1:728\n*E\n"})
/* loaded from: classes8.dex */
public final class kdf {
    public static final Unit A(int i, Integer num, int i2, Composer composer, int i3) {
        x(i, num, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r23v5, types: [androidx.compose.ui.Modifier] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void B(@NotNull final List<? extends y4h> noRiskList, @Nullable final Function1<? super Integer, Unit> function1, @Nullable Composer composer, final int i) {
        Composer composer2;
        Pair pair;
        Modifier modifierM234clickableO2vRcR0$default;
        String strStringResource;
        long jM2058copywmQWz5c$default;
        char c;
        Painter painterRememberVectorPainter;
        Composer composer3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        boolean z = true;
        Intrinsics.checkNotNullParameter(noRiskList, "noRiskList");
        Composer composerStartRestartGroup = composer.startRestartGroup(1814472689);
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(noRiskList) ? 4 : 2) | i : i;
        int i3 = 32;
        int i4 = 16;
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1814472689, i2, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.HealthRiskNormalCard (QuicklyCheckupRiskCardCompose.kt:396)");
            }
            if (noRiskList.isEmpty()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    function2 = new Function2() { // from class: com.oplus.aiunit.vision.scf
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return kdf.C(noRiskList, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                    scopeUpdateScopeEndRestartGroup.updateScope(function2);
                }
                return;
            }
            float f = 12;
            float f2 = 0.0f;
            Object obj = null;
            Modifier modifierM556paddingVpY3zN4$default = PaddingKt.m556paddingVpY3zN4$default(BackgroundKt.m201backgroundbw27NRU(Modifier.INSTANCE, ColorResources_androidKt.colorResource(com.heytap.health.base.R$color.lib_base_card_white_bg, composerStartRestartGroup, 0), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f))), 0.0f, Dp.m4370constructorimpl(8), 1, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            boolean z2 = false;
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(-557280040);
            final int i5 = 0;
            for (Object obj2 : noRiskList) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                y4h y4hVar = (y4h) obj2;
                Integer state = y4hVar.getState();
                boolean z3 = (state != null && state.intValue() == 0) ? z : z2;
                if (y4hVar instanceof y4h.a) {
                    pair = TuplesKt.to(Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_cardio_title), Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_ecg_arr_hint_1));
                } else if (y4hVar instanceof y4h.c) {
                    pair = TuplesKt.to(Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_vascular_title), Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_vascular_indec_1));
                } else if (y4hVar instanceof y4h.d) {
                    pair = TuplesKt.to(Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_wrist_temp_title), Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_vascular_indec_1));
                } else {
                    if (!(y4hVar instanceof y4h.b)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    pair = TuplesKt.to(Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_sleep_snore_single_title), Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_vascular_indec_1));
                }
                int iIntValue = ((Number) pair.component1()).intValue();
                int iIntValue2 = ((Number) pair.component2()).intValue();
                if (function1 != null) {
                    composerStartRestartGroup.startReplaceGroup(-172760773);
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                    Composer.Companion companion3 = Composer.INSTANCE;
                    if (objRememberedValue == companion3.getEmpty()) {
                        objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue;
                    boolean zChanged = ((i2 & 112) == i3 ? true : z2) | composerStartRestartGroup.changed(i5);
                    Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (zChanged || objRememberedValue2 == companion3.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.tcf
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return kdf.D(function1, i5);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    modifierM234clickableO2vRcR0$default = ClickableKt.m234clickableO2vRcR0$default(companion2, mutableInteractionSource, null, true, null, null, (Function0) objRememberedValue2, 24, null);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-172453780);
                    composerStartRestartGroup.endReplaceGroup();
                    modifierM234clickableO2vRcR0$default = Modifier.INSTANCE;
                }
                Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(modifierM234clickableO2vRcR0$default, Dp.m4370constructorimpl(i4), 0.0f, Dp.m4370constructorimpl(f), 0.0f, 10, null), f2, 1, obj), Dp.m4370constructorimpl(52));
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                composerStartRestartGroup.startReplaceableGroup(693286680);
                int i7 = i2;
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, z2 ? 1 : 0);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor2 = companion4.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM589height3ABfNKs);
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
                Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy, companion4.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion4.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion4.getSetCompositeKeyHash();
                if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                String strStringResource2 = StringResources_androidKt.stringResource(iIntValue, composerStartRestartGroup, 0);
                long sp = TextUnitKt.getSp(i4);
                Typeface typefaceCreate = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
                Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
                FontFamily FontFamily = AndroidTypeface_androidKt.FontFamily(typefaceCreate);
                FontWeight fontWeight = new FontWeight(500);
                int i8 = com.heytap.health.ui.R$color.lib_ui_black;
                int i9 = i4;
                float f3 = f2;
                Composer composer4 = composerStartRestartGroup;
                float f4 = f;
                Object obj3 = obj;
                TextKt.m1514Text4IGK_g(strStringResource2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(ColorResources_androidKt.colorResource(i8, composerStartRestartGroup, 0), sp, fontWeight, (FontStyle) null, (FontSynthesis) null, FontFamily, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777176, (DefaultConstructorMarker) null), composer4, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
                Modifier.Companion companion5 = Modifier.INSTANCE;
                SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, companion5, 1.0f, false, 2, null), composer4, 0);
                if (z3) {
                    composer4.startReplaceGroup(216232142);
                    strStringResource = StringResources_androidKt.stringResource(iIntValue2, composer4, 0);
                    composer4.endReplaceGroup();
                } else {
                    composer4.startReplaceGroup(-1886703766);
                    composer4.endReplaceGroup();
                    strStringResource = "--";
                }
                long sp2 = TextUnitKt.getSp(14);
                Typeface typefaceCreate2 = Typeface.create(C.SANS_SERIF_NAME, 0);
                Intrinsics.checkNotNullExpressionValue(typefaceCreate2, "create(...)");
                FontFamily FontFamily2 = AndroidTypeface_androidKt.FontFamily(typefaceCreate2);
                if (z3) {
                    composer4.startReplaceGroup(-1886475897);
                    composer4.endReplaceGroup();
                    jM2058copywmQWz5c$default = ColorKt.Color(4281974614L);
                } else {
                    composer4.startReplaceGroup(-1886395576);
                    jM2058copywmQWz5c$default = Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(i8, composer4, 0), 0.6f, 0.0f, 0.0f, 0.0f, 14, null);
                    composer4.endReplaceGroup();
                }
                Modifier.Companion companionB = companion5;
                TextKt.m1514Text4IGK_g(strStringResource, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(jM2058copywmQWz5c$default, sp2, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamily2, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, TextAlign.INSTANCE.m4262getCentere0LSkKk(), 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744412, (DefaultConstructorMarker) null), composer4, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
                if (z3 && function1 == null) {
                    composer4.startReplaceGroup(-1902767792);
                    composer4.endReplaceGroup();
                    composer3 = composer4;
                } else {
                    composer4.startReplaceGroup(-1886067689);
                    Modifier modifierM603size3ABfNKs = SizeKt.m603size3ABfNKs(companionB, Dp.m4370constructorimpl(24));
                    if (z3) {
                        companionB = hw0.b(companionB);
                    }
                    Modifier modifierThen = modifierM603size3ABfNKs.then(companionB);
                    if (z3) {
                        composer4.startReplaceGroup(-1885891051);
                        painterRememberVectorPainter = PainterResources_androidKt.painterResource(com.heytap.health.cardiovascular.R$drawable.health_cardiovascular_arrow_right, composer4, 0);
                        composer4.endReplaceGroup();
                        c = 6;
                    } else {
                        composer4.startReplaceGroup(-1885729355);
                        c = 6;
                        painterRememberVectorPainter = VectorPainterKt.rememberVectorPainter(VectorResources_androidKt.vectorResource(ImageVector.INSTANCE, com.heytap.health.base.R$drawable.lib_base_menu_information, composer4, 6), composer4, 0);
                        composer4.endReplaceGroup();
                    }
                    ImageKt.Image(painterRememberVectorPainter, (String) null, modifierThen, (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer4, 48, 120);
                    composer3 = composer4;
                    composer3.endReplaceGroup();
                }
                composer3.endReplaceableGroup();
                composer3.endNode();
                composer3.endReplaceableGroup();
                composer3.endReplaceableGroup();
                z2 = false;
                composerStartRestartGroup = composer3;
                obj = obj3;
                i5 = i6;
                i4 = i9;
                i3 = 32;
                f2 = f3;
                f = f4;
                i2 = i7;
                z = true;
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
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.oplus.aiunit.vision.ucf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    return kdf.E(noRiskList, function1, i, (Composer) obj4, ((Integer) obj5).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    public static final Unit C(List list, Function1 function1, int i, Composer composer, int i2) {
        B(list, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit D(Function1 function1, int i) {
        function1.invoke(Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    public static final Unit E(List list, Function1 function1, int i, Composer composer, int i2) {
        B(list, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void F(final int i, final int i2, @Nullable Modifier modifier, @NotNull final Function2<? super Composer, ? super Integer, Unit> content, @Nullable Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        int currentCompositeKeyHash2;
        Composer composerM1583constructorimpl2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(202459184);
        if ((i3 & 6) == 0) {
            i5 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= composerStartRestartGroup.changed(i2) ? 32 : 16;
        }
        int i6 = i4 & 4;
        if (i6 == 0) {
            if ((i3 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                modifier2 = modifier;
                i5 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
            }
            if ((i3 & ConfigPackage.FRAME_SIZE_4) == 0) {
                i5 |= composerStartRestartGroup.changedInstance(content) ? 2048 : 1024;
            }
            if ((i5 & 1171) == 1170 || !composerStartRestartGroup.getSkipping()) {
                Modifier modifier4 = i6 == 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(202459184, i5, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.QuicklyCheckupRiskCard (QuicklyCheckupRiskCardCompose.kt:71)");
                }
                float f = 12;
                Modifier modifierM201backgroundbw27NRU = BackgroundKt.m201backgroundbw27NRU(modifier4, ColorResources_androidKt.colorResource(com.heytap.health.base.R$color.lib_base_card_white_bg, composerStartRestartGroup, 0), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f)));
                composerStartRestartGroup.startReplaceableGroup(-483455358);
                Arrangement arrangement = Arrangement.INSTANCE;
                Arrangement.Vertical top = arrangement.getTop();
                Alignment.Companion companion = Alignment.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion.getStart(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor = companion2.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM201backgroundbw27NRU);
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
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion2.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                Modifier.Companion companion3 = Modifier.INSTANCE;
                float f2 = 16;
                Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(companion3, Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(20), Dp.m4370constructorimpl(f), 0.0f, 8, null);
                String strStringResource = StringResources_androidKt.stringResource(i, composerStartRestartGroup, i5 & 14);
                long sp = TextUnitKt.getSp(16);
                Typeface typefaceCreate = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
                Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
                FontFamily FontFamily = AndroidTypeface_androidKt.FontFamily(typefaceCreate);
                int i7 = com.heytap.health.ui.R$color.lib_ui_black;
                int i8 = i5;
                Modifier modifier5 = modifier4;
                TextKt.m1514Text4IGK_g(strStringResource, modifierM558paddingqDBjuR0$default, ColorResources_androidKt.colorResource(i7, composerStartRestartGroup, 0), sp, (FontStyle) null, (FontWeight) null, FontFamily, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 0, 130992);
                Modifier modifierM557paddingqDBjuR0 = PaddingKt.m557paddingqDBjuR0(companion3, Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(3), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f));
                String strStringResource2 = StringResources_androidKt.stringResource(i2, composerStartRestartGroup, (i8 >> 3) & 14);
                long sp2 = TextUnitKt.getSp(12);
                Typeface typefaceCreate2 = Typeface.create(C.SANS_SERIF_NAME, 0);
                Intrinsics.checkNotNullExpressionValue(typefaceCreate2, "create(...)");
                TextKt.m1514Text4IGK_g(strStringResource2, modifierM557paddingqDBjuR0, Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(i7, composerStartRestartGroup, 0), 0.6f, 0.0f, 0.0f, 0.0f, 14, null), sp2, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate2), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 0, 130992);
                composerStartRestartGroup = composerStartRestartGroup;
                BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(PaddingKt.m556paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(SizeKt.m589height3ABfNKs(companion3, Dp.m4370constructorimpl((float) 0.33d)), 0.0f, 1, null), Dp.m4370constructorimpl(f2), 0.0f, 2, null), ColorKt.Color(436207616), null, 2, null), composerStartRestartGroup, 6);
                Modifier modifierM557paddingqDBjuR02 = PaddingKt.m557paddingqDBjuR0(companion3, Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f2));
                composerStartRestartGroup.startReplaceableGroup(-483455358);
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion.getStart(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor2 = companion2.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM557paddingqDBjuR02);
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.useNode();
                } else {
                    composerStartRestartGroup.createNode(constructor2);
                }
                composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy2, companion2.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion2.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = companion2.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                content.invoke(composerStartRestartGroup, Integer.valueOf((i8 >> 9) & 14));
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier5;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.ncf
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return kdf.G(i, i2, modifier3, content, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i5 |= RendererCapabilities.DECODER_SUPPORT_MASK;
        modifier2 = modifier;
        if ((i3 & ConfigPackage.FRAME_SIZE_4) == 0) {
        }
        if ((i5 & 1171) == 1170) {
            if (i6 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            float f3 = 12;
            Modifier modifierM201backgroundbw27NRU2 = BackgroundKt.m201backgroundbw27NRU(modifier4, ColorResources_androidKt.colorResource(com.heytap.health.base.R$color.lib_base_card_white_bg, composerStartRestartGroup, 0), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f3)));
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            Arrangement arrangement2 = Arrangement.INSTANCE;
            Arrangement.Vertical top2 = arrangement2.getTop();
            Alignment.Companion companion4 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(top2, companion4.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion22 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor3 = companion22.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierM201backgroundbw27NRU2);
            if (composerStartRestartGroup.getApplier() == null) {
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
            }
            composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy3, companion22.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap3, companion22.getSetResolvedCompositionLocals());
            setCompositeKeyHash = companion22.getSetCompositeKeyHash();
            if (!composerM1583constructorimpl.getInserting()) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                Modifier.Companion companion32 = Modifier.INSTANCE;
                float f22 = 16;
                Modifier modifierM558paddingqDBjuR0$default2 = PaddingKt.m558paddingqDBjuR0$default(companion32, Dp.m4370constructorimpl(f22), Dp.m4370constructorimpl(20), Dp.m4370constructorimpl(f3), 0.0f, 8, null);
                String strStringResource3 = StringResources_androidKt.stringResource(i, composerStartRestartGroup, i5 & 14);
                long sp3 = TextUnitKt.getSp(16);
                Typeface typefaceCreate3 = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
                Intrinsics.checkNotNullExpressionValue(typefaceCreate3, "create(...)");
                FontFamily FontFamily2 = AndroidTypeface_androidKt.FontFamily(typefaceCreate3);
                int i72 = com.heytap.health.ui.R$color.lib_ui_black;
                int i82 = i5;
                Modifier modifier52 = modifier4;
                TextKt.m1514Text4IGK_g(strStringResource3, modifierM558paddingqDBjuR0$default2, ColorResources_androidKt.colorResource(i72, composerStartRestartGroup, 0), sp3, (FontStyle) null, (FontWeight) null, FontFamily2, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 0, 130992);
                Modifier modifierM557paddingqDBjuR03 = PaddingKt.m557paddingqDBjuR0(companion32, Dp.m4370constructorimpl(f22), Dp.m4370constructorimpl(3), Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(f3));
                String strStringResource22 = StringResources_androidKt.stringResource(i2, composerStartRestartGroup, (i82 >> 3) & 14);
                long sp22 = TextUnitKt.getSp(12);
                Typeface typefaceCreate22 = Typeface.create(C.SANS_SERIF_NAME, 0);
                Intrinsics.checkNotNullExpressionValue(typefaceCreate22, "create(...)");
                TextKt.m1514Text4IGK_g(strStringResource22, modifierM557paddingqDBjuR03, Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(i72, composerStartRestartGroup, 0), 0.6f, 0.0f, 0.0f, 0.0f, 14, null), sp22, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate22), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 0, 130992);
                composerStartRestartGroup = composerStartRestartGroup;
                BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(PaddingKt.m556paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(SizeKt.m589height3ABfNKs(companion32, Dp.m4370constructorimpl((float) 0.33d)), 0.0f, 1, null), Dp.m4370constructorimpl(f22), 0.0f, 2, null), ColorKt.Color(436207616), null, 2, null), composerStartRestartGroup, 6);
                Modifier modifierM557paddingqDBjuR022 = PaddingKt.m557paddingqDBjuR0(companion32, Dp.m4370constructorimpl(f22), Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(f22), Dp.m4370constructorimpl(f22));
                composerStartRestartGroup.startReplaceableGroup(-483455358);
                MeasurePolicy measurePolicyColumnMeasurePolicy22 = ColumnKt.columnMeasurePolicy(arrangement2.getTop(), companion4.getStart(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap22 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor22 = companion22.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf22 = LayoutKt.modifierMaterializerOf(modifierM557paddingqDBjuR022);
                if (composerStartRestartGroup.getApplier() == null) {
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                }
                composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy22, companion22.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap22, companion22.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = companion22.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl2.getInserting()) {
                    composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    function3ModifierMaterializerOf22.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    content.invoke(composerStartRestartGroup, Integer.valueOf((i82 >> 9) & 14));
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    modifier3 = modifier52;
                }
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final Unit G(int i, int i2, Modifier modifier, Function2 function2, int i3, int i4, Composer composer, int i5) {
        F(i, i2, modifier, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0162  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void H(@Nullable final SnoreAnalysis snoreAnalysis, @Nullable final SingleOsaInfo singleOsaInfo, @Nullable Composer composer, final int i) {
        int i2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Pair pair;
        final Integer numValueOf;
        final int i3;
        Integer totalOsaResult;
        Composer composerStartRestartGroup = composer.startRestartGroup(1512874621);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(snoreAnalysis) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(singleOsaInfo) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1512874621, i2, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.SleepSnoreRiskCard (QuicklyCheckupRiskCardCompose.kt:237)");
            }
            if (snoreAnalysis != null) {
                pair = TuplesKt.to(Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_sleep_snore_week_title), Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_sleep_snore_week_sub_title));
            } else {
                if (singleOsaInfo == null) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        function2 = new Function2() { // from class: com.oplus.aiunit.vision.hdf
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return kdf.I(snoreAnalysis, singleOsaInfo, i, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        };
                        scopeUpdateScopeEndRestartGroup.updateScope(function2);
                    }
                    return;
                }
                pair = TuplesKt.to(Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_sleep_snore_single_title), Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_sleep_snore_single_sub_title));
            }
            Integer osaLevel = null;
            if (snoreAnalysis != null) {
                Integer totalOsaResult2 = snoreAnalysis.getTotalOsaResult();
                numValueOf = (totalOsaResult2 != null && totalOsaResult2.intValue() == 1) ? Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_snore_risk_low) : (totalOsaResult2 != null && totalOsaResult2.intValue() == 2) ? Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_snore_risk_middle) : (totalOsaResult2 != null && totalOsaResult2.intValue() == 3) ? Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_snore_risk_high) : null;
                if (((snoreAnalysis != null || (totalOsaResult = snoreAnalysis.getTotalOsaResult()) == null) ? 0 : totalOsaResult.intValue()) <= 0) {
                    if (snoreAnalysis != null) {
                        osaLevel = snoreAnalysis.getTotalOsaResult();
                    }
                } else if (singleOsaInfo != null) {
                    osaLevel = singleOsaInfo.getOsaLevel();
                }
                f2b.b("SleepSnoreRiskCard, state=" + osaLevel);
                if (osaLevel != null && osaLevel.intValue() == 1) {
                    i3 = com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_snore_risk_low_hint;
                } else if (osaLevel != null && osaLevel.intValue() == 2) {
                    i3 = com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_snore_risk_middle_hint;
                } else if (osaLevel != null && osaLevel.intValue() == 3) {
                    i3 = com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_snore_risk_high_hint;
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        return;
                    } else {
                        function2 = new Function2() { // from class: com.oplus.aiunit.vision.idf
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return kdf.J(snoreAnalysis, singleOsaInfo, i, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        };
                    }
                }
                F(((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue(), null, ComposableLambdaKt.rememberComposableLambda(975014853, true, new Function2() { // from class: com.oplus.aiunit.vision.jdf
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return kdf.K(numValueOf, snoreAnalysis, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 4);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                Integer osaLevel2 = singleOsaInfo != null ? singleOsaInfo.getOsaLevel() : null;
                if (osaLevel2 != null && osaLevel2.intValue() == 1) {
                    numValueOf = Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_snore_risk_low);
                } else if (osaLevel2 != null && osaLevel2.intValue() == 2) {
                    numValueOf = Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_snore_risk_middle);
                } else if (osaLevel2 != null && osaLevel2.intValue() == 3) {
                    numValueOf = Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_snore_risk_high);
                }
                if (snoreAnalysis != null) {
                    if (((snoreAnalysis != null || (totalOsaResult = snoreAnalysis.getTotalOsaResult()) == null) ? 0 : totalOsaResult.intValue()) <= 0) {
                    }
                    f2b.b("SleepSnoreRiskCard, state=" + osaLevel);
                    if (osaLevel != null) {
                        i3 = com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_snore_risk_low_hint;
                        F(((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue(), null, ComposableLambdaKt.rememberComposableLambda(975014853, true, new Function2() { // from class: com.oplus.aiunit.vision.jdf
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return kdf.K(numValueOf, snoreAnalysis, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 4);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    }
                }
            }
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
        composerStartRestartGroup.skipToGroupEnd();
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.oplus.aiunit.vision.ocf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return kdf.L(snoreAnalysis, singleOsaInfo, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    public static final Unit I(SnoreAnalysis snoreAnalysis, SingleOsaInfo singleOsaInfo, int i, Composer composer, int i2) {
        H(snoreAnalysis, singleOsaInfo, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit J(SnoreAnalysis snoreAnalysis, SingleOsaInfo singleOsaInfo, int i, Composer composer, int i2) {
        H(snoreAnalysis, singleOsaInfo, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit K(Integer num, SnoreAnalysis snoreAnalysis, int i, Composer composer, int i2) {
        String strStringResource;
        if ((i2 & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(975014853, i2, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.SleepSnoreRiskCard.<anonymous> (QuicklyCheckupRiskCardCompose.kt:283)");
            }
            if (num == null) {
                composer.startReplaceGroup(-196274814);
                composer.endReplaceGroup();
                strStringResource = null;
            } else {
                composer.startReplaceGroup(-196274813);
                strStringResource = StringResources_androidKt.stringResource(num.intValue(), composer, 0);
                composer.endReplaceGroup();
            }
            if (strStringResource == null) {
                strStringResource = "--";
            }
            TextKt.m1514Text4IGK_g(strStringResource, (Modifier) null, 0L, TextUnitKt.getSp(20), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.h(true, composer, 6), composer, ConfigPackage.FRAME_SIZE_4, 0, 65526);
            if (snoreAnalysis != null) {
                composer.startReplaceGroup(-196120123);
                composer.startReplaceableGroup(733328855);
                Modifier.Companion companion = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composer, 0);
                composer.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor = companion2.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion);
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
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion2.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
                composer.startReplaceableGroup(2058660585);
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                M(snoreAnalysis, composer, 0);
                composer.endReplaceableGroup();
                composer.endNode();
                composer.endReplaceableGroup();
                composer.endReplaceableGroup();
            } else {
                composer.startReplaceGroup(-206028963);
            }
            composer.endReplaceGroup();
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_risk_hint_title, composer, 0), PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m4370constructorimpl(16), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.f(composer, 0), composer, 48, 0, 65532);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(i, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.d(composer, 0), composer, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit L(SnoreAnalysis snoreAnalysis, SingleOsaInfo singleOsaInfo, int i, Composer composer, int i2) {
        H(snoreAnalysis, singleOsaInfo, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void M(final SnoreAnalysis snoreAnalysis, Composer composer, final int i) {
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1826417589);
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(snoreAnalysis) ? 4 : 2) | i : i;
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1826417589, i2, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.SnoreRiskWeekChart (QuicklyCheckupRiskCardCompose.kt:314)");
            }
            List<SnoreResult> details = snoreAnalysis.getDetails();
            if (details == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    function2 = new Function2() { // from class: com.oplus.aiunit.vision.vcf
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return kdf.N(snoreAnalysis, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                    scopeUpdateScopeEndRestartGroup.updateScope(function2);
                }
                return;
            }
            List<SnoreResult> list = details;
            final ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (SnoreResult snoreResult : list) {
                SnoreLevelData snoreLevelData = new SnoreLevelData();
                Long timestamp = snoreResult.getTimestamp();
                snoreLevelData.setTimestamp((timestamp != null ? timestamp.longValue() : 0L) * 1000);
                Integer level = snoreResult.getLevel();
                int iIntValue = 0;
                snoreLevelData.setType(level != null ? level.intValue() : 0);
                Integer level2 = snoreResult.getLevel();
                if (level2 != null) {
                    iIntValue = level2.intValue();
                }
                snoreLevelData.setLevel(iIntValue);
                arrayList.add(snoreLevelData);
            }
            f2b.b("SnoreRiskWeekChart, " + arrayList);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl((float) 161)), 0.0f, 1, null);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.wcf
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return kdf.O((Context) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(arrayList);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.xcf
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return kdf.R(arrayList, (SnoreRoundChart) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            AndroidView_androidKt.AndroidView(function1, modifierFillMaxWidth$default, (Function1) objRememberedValue2, composerStartRestartGroup, 54, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.oplus.aiunit.vision.zcf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return kdf.S(snoreAnalysis, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    public static final Unit N(SnoreAnalysis snoreAnalysis, int i, Composer composer, int i2) {
        M(snoreAnalysis, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final SnoreRoundChart O(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        final SnoreRoundChart snoreRoundChart = new SnoreRoundChart(context);
        snoreRoundChart.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        TimeUnit timeUnit = TimeUnit.DAY;
        snoreRoundChart.setXAxisTimeUnit(timeUnit);
        snoreRoundChart.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.adf
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return kdf.P(snoreRoundChart, i, d);
            }
        });
        snoreRoundChart.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.bdf
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return kdf.Q(context, i, d);
            }
        });
        snoreRoundChart.getYAxisRenderer().setDrawZeroYLabel(false);
        snoreRoundChart.setMarker(null);
        snoreRoundChart.setXAxisTimeUnit(timeUnit);
        snoreRoundChart.setXAxisLabelCount(7);
        snoreRoundChart.getXAxis().setGranularity(1.0f);
        snoreRoundChart.getXAxis().setGranularityEnabled(true);
        snoreRoundChart.setForceGranularity(true);
        snoreRoundChart.setShowYAxisStartLine(false);
        snoreRoundChart.getAxisRight().setYOffset(20.0f);
        snoreRoundChart.setVisibleXOffset(1.0f);
        snoreRoundChart.setUseDefaultLabelPosition(true);
        snoreRoundChart.customOffsetsEnabled(false, false, true, false);
        snoreRoundChart.setOffsets(0.0f, 0.0f, 34.0f, 0.0f);
        snoreRoundChart.setExtraTopOffset(0.0f);
        return snoreRoundChart;
    }

    public static final String P(SnoreRoundChart snoreRoundChart, int i, double d) {
        long unit = (long) (d * snoreRoundChart.getXAxisTimeUnit().getUnit());
        return i == 0 ? op9.d(unit, "MMMd").toString() : DateFormat.format("d", new Date(unit)).toString();
    }

    public static final String Q(Context context, int i, double d) {
        return context.getString(i != 1 ? i != 2 ? i != 3 ? com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_snore_risk_week_normal : com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_snore_risk_week_high : com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_snore_risk_week_middle : com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_snore_risk_week_low);
    }

    public static final Unit R(List list, SnoreRoundChart it) {
        Intrinsics.checkNotNullParameter(it, "it");
        f2b.b("SnoreRiskWeekChart, update");
        it.setXAxisMinimum(it.getXAxisTimeUnit().timeStampToUnitDouble(((SnoreLevelData) CollectionsKt.first(list)).getTimestamp()));
        it.setXAxisMaximum(it.getXAxisTimeUnit().timeStampToUnitDouble(((SnoreLevelData) CollectionsKt.last(list)).getTimestamp()));
        it.setCircleRadius(13.0f);
        it.setVisibleXRange(6.0f, 6.0f);
        it.setGridLinePos(new float[]{0.0f, oth.e(it.getContext()) - UIUtil.dip(it.getContext(), 100.0f)});
        BaseYAxisRenderer.LinePosition linePosition = BaseYAxisRenderer.LinePosition.CUSTOM_DP;
        it.setGridLineEndPos(linePosition, 16.0f);
        it.setGridLineStartPos(linePosition, 0.0f);
        it.setSnoreData(list);
        return Unit.INSTANCE;
    }

    public static final Unit S(SnoreAnalysis snoreAnalysis, int i, Composer composer, int i2) {
        M(snoreAnalysis, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void T(final float f, final int i, @Nullable final Integer num, @Nullable Composer composer, final int i2) {
        int i3;
        Pair pair;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1893014168);
        if ((i2 & 48) == 0) {
            i3 = (composerStartRestartGroup.changed(i) ? 32 : 16) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changed(num) ? 256 : 128;
        }
        if ((i3 & NTFCmdId.CID_NTF_SYNC_NEED_ALL_ICON_VALUE) == 144 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1893014168, i3, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.VascularRiskCard (QuicklyCheckupRiskCardCompose.kt:167)");
            }
            if (i == 1) {
                pair = TuplesKt.to(Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_vascular_indec_2), Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_vascular_risk_hint1));
            } else {
                if (i != 2) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        function2 = new Function2() { // from class: com.oplus.aiunit.vision.edf
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return kdf.U(f, i, num, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        };
                        scopeUpdateScopeEndRestartGroup.updateScope(function2);
                    }
                    return;
                }
                pair = TuplesKt.to(Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_vascular_indec_3), Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_vascular_risk_hint2));
            }
            final Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = ((Number) pair.component1()).intValue();
            final Ref.IntRef intRef2 = new Ref.IntRef();
            intRef2.element = ((Number) pair.component2()).intValue();
            if ((num != null ? num.intValue() : 0) > 70) {
                intRef2.element = com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_vascular_risk_hint3;
            }
            F(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_vascular_title, com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_vascular_sub_title, null, ComposableLambdaKt.rememberComposableLambda(1326552032, true, new Function2() { // from class: com.oplus.aiunit.vision.fdf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return kdf.V(intRef, intRef2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.oplus.aiunit.vision.gdf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return kdf.W(f, i, num, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    public static final Unit U(float f, int i, Integer num, int i2, Composer composer, int i3) {
        T(f, i, num, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit V(Ref.IntRef intRef, Ref.IntRef intRef2, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1326552032, i, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.VascularRiskCard.<anonymous> (QuicklyCheckupRiskCardCompose.kt:179)");
            }
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(intRef.element, composer, 0), (Modifier) null, 0L, TextUnitKt.getSp(20), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.h(true, composer, 6), composer, ConfigPackage.FRAME_SIZE_4, 0, 65526);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_risk_hint_title, composer, 0), PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m4370constructorimpl(16), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.f(composer, 0), composer, 48, 0, 65532);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(intRef2.element, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.d(composer, 0), composer, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit W(float f, int i, Integer num, int i2, Composer composer, int i3) {
        T(f, i, num, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void X(@Nullable final MultipleSignsAnalysis multipleSignsAnalysis, @Nullable Composer composer, final int i) {
        int i2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1091386748);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(multipleSignsAnalysis) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1091386748, i2, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.WristTempRiskCard (QuicklyCheckupRiskCardCompose.kt:205)");
            }
            if (multipleSignsAnalysis == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    function2 = new Function2() { // from class: com.oplus.aiunit.vision.pcf
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return kdf.a0(multipleSignsAnalysis, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                    scopeUpdateScopeEndRestartGroup.updateScope(function2);
                }
                return;
            }
            F(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_wrist_temp_title, com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_wrist_temp_sub_title, null, ComposableLambdaKt.rememberComposableLambda(292599092, true, new Function2() { // from class: com.oplus.aiunit.vision.qcf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return kdf.Y(multipleSignsAnalysis, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.oplus.aiunit.vision.rcf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return kdf.Z(multipleSignsAnalysis, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Y(MultipleSignsAnalysis multipleSignsAnalysis, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(292599092, i, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.WristTempRiskCard.<anonymous> (QuicklyCheckupRiskCardCompose.kt:209)");
            }
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_detail_risk, composer, 0), (Modifier) null, 0L, TextUnitKt.getSp(20), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.h(true, composer, 6), composer, ConfigPackage.FRAME_SIZE_4, 0, 65526);
            QuickCheckupChartKt.L(multipleSignsAnalysis, composer, 0);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_risk_hint_title, composer, 0), PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.f(composer, 0), composer, 48, 0, 65532);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_wrist_temp_hint, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.d(composer, 0), composer, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit Z(MultipleSignsAnalysis multipleSignsAnalysis, int i, Composer composer, int i2) {
        X(multipleSignsAnalysis, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit a0(MultipleSignsAnalysis multipleSignsAnalysis, int i, Composer composer, int i2) {
        X(multipleSignsAnalysis, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void x(final int i, @Nullable final Integer num, @Nullable Composer composer, final int i2) {
        int i3;
        List listListOf;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1389230523);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i3 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1389230523, i3, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.CardioRiskCard (QuicklyCheckupRiskCardCompose.kt:111)");
            }
            if (i != 1) {
                switch (i) {
                    case 4:
                    case 5:
                        listListOf = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(oy2.a.a(Integer.valueOf(i))), Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_cardio_risk_hint2)});
                        break;
                    case 6:
                    case 7:
                        listListOf = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(oy2.a.a(Integer.valueOf(i))), Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_cardio_risk_hint3)});
                        break;
                    case 8:
                        listListOf = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_ecg_arr_inconclusive), Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_cardio_risk_hint4)});
                        break;
                    default:
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            function2 = new Function2() { // from class: com.oplus.aiunit.vision.ycf
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return kdf.y(i, num, i2, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            };
                            scopeUpdateScopeEndRestartGroup.updateScope(function2);
                        }
                        return;
                }
            } else {
                listListOf = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(oy2.a.a(Integer.valueOf(i))), Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_cardio_risk_hint1)});
            }
            final int iIntValue = ((Number) listListOf.get(0)).intValue();
            final int iIntValue2 = ((Number) listListOf.get(1)).intValue();
            F(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_cardio_title, com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_cardio_sub_title, null, ComposableLambdaKt.rememberComposableLambda(-878953725, true, new Function2() { // from class: com.oplus.aiunit.vision.cdf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return kdf.z(iIntValue, iIntValue2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.oplus.aiunit.vision.ddf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return kdf.A(i, num, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    public static final Unit y(int i, Integer num, int i2, Composer composer, int i3) {
        x(i, num, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit z(int i, int i2, Composer composer, int i3) {
        if ((i3 & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-878953725, i3, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.CardioRiskCard.<anonymous> (QuicklyCheckupRiskCardCompose.kt:141)");
            }
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(i, composer, 0), (Modifier) null, 0L, TextUnitKt.getSp(20), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.h(true, composer, 6), composer, ConfigPackage.FRAME_SIZE_4, 0, 65526);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_risk_hint_title, composer, 0), PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m4370constructorimpl(16), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.f(composer, 0), composer, 48, 0, 65532);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(i2, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.d(composer, 0), composer, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
