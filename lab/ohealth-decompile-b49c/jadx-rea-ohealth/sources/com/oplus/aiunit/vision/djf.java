package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Typeface;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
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
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.AnnotatedString;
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
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.extractor.WavUtil;
import com.heytap.databaseengine.model.AssessmentRecord;
import com.heytap.health.cardiovascular.model.BodyRecoveryInfo;
import com.heytap.health.cardiovascular.model.CardioHistoryInfo;
import com.heytap.health.cardiovascular.model.ScoreAnalysis;
import com.heytap.health.cardiovascular.model.ScoreResult;
import com.heytap.health.cardiovascular.model.SingleOsaInfo;
import com.heytap.health.cardiovascular.model.SingleSleepInfo;
import com.heytap.health.cardiovascular.model.SnoreAnalysis;
import com.heytap.health.cardiovascular.model.SnoreResult;
import com.heytap.health.cardiovascular.model.TempCrossAnalysis;
import com.heytap.health.cardiovascular.model.TimeToIntValueInfo;
import com.heytap.health.cardiovascular.model.TimeToIntValueInfoWithBaseLine;
import com.heytap.health.cardiovascular.model.WristTemperatureInfo;
import com.heytap.health.cardiovascular.ui.quicklycheckdetailv2.QuickCheckupV2ChartComposeKt;
import com.heytap.health.cardiovascular.util.QuicklyCheckupV2DateUtil;
import com.heytap.health.cardiovascular.util.b;
import com.heytap.health.device_settings.setting.IDeviceSettingService;
import com.heytap.wearable.support.watchface.common.utils.SysFontMode;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.mdf;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0004\u001a)\u0010\t\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u000b\u0010\u0004\u001a\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\f\u0010\u0004¨\u0006\r"}, d2 = {"Lcom/heytap/databaseengine/model/AssessmentRecord;", "data", "", "N", "(Lcom/heytap/databaseengine/model/AssessmentRecord;Landroidx/compose/runtime/Composer;I)V", "K", "", "snoreEnable", "canJumpToOtherPage", "U", "(Lcom/heytap/databaseengine/model/AssessmentRecord;Ljava/lang/Boolean;ZLandroidx/compose/runtime/Composer;I)V", "B", "e0", "cardiovascular_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQuicklyCheckupV2SleepCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuicklyCheckupV2SleepCompose.kt\ncom/heytap/health/cardiovascular/ui/quicklycheckdetailv2/QuicklyCheckupV2SleepComposeKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 10 QuicklyCheckupV2DateUtil.kt\ncom/heytap/health/cardiovascular/util/QuicklyCheckupV2DateUtil$Companion\n+ 11 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 12 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 13 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 14 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n*L\n1#1,1009:1\n1225#2,6:1010\n1225#2,6:1019\n1225#2,6:1139\n1225#2,6:1145\n1225#2,6:1151\n1225#2,6:1157\n1225#2,6:1210\n1225#2,6:1216\n1225#2,6:1317\n1225#2,6:1323\n1225#2,6:1329\n1225#2,6:1335\n1225#2,6:1504\n1225#2,6:1510\n1225#2,6:1516\n1225#2,6:1522\n1225#2,6:1546\n1761#3,3:1016\n1761#3,3:1025\n1761#3,3:1071\n1617#3,9:1076\n1869#3:1085\n1870#3:1087\n1626#3:1088\n1208#3,2:1089\n1236#3,4:1091\n1252#3,2:1107\n1255#3:1115\n1252#3,4:1133\n1869#3,2:1164\n774#3:1264\n865#3,2:1265\n1208#3,2:1267\n1236#3,4:1269\n1252#3,2:1285\n1255#3:1293\n1252#3,4:1311\n1869#3,2:1377\n1761#3,3:1471\n1617#3,9:1476\n1869#3:1485\n1870#3:1487\n1626#3:1488\n774#3:1489\n865#3,2:1490\n1563#3:1494\n1634#3,3:1495\n1878#3,2:1530\n1880#3:1544\n1#4:1028\n1#4:1086\n1#4:1486\n86#5,7:1029\n93#5:1064\n97#5:1070\n86#5,7:1166\n93#5:1201\n97#5:1206\n87#5,6:1222\n93#5:1256\n97#5:1262\n87#5,6:1342\n93#5:1376\n97#5:1383\n91#5,2:1385\n93#5:1415\n97#5:1428\n86#5,7:1429\n93#5:1464\n97#5:1470\n78#6,11:1036\n91#6:1069\n78#6,11:1173\n91#6:1205\n78#6,11:1228\n91#6:1261\n78#6,11:1348\n91#6:1382\n78#6,11:1387\n91#6:1427\n78#6,11:1436\n91#6:1469\n456#7,8:1047\n464#7,3:1061\n467#7,3:1066\n456#7,8:1184\n464#7,3:1198\n467#7,3:1202\n456#7,8:1239\n464#7,3:1253\n467#7,3:1258\n456#7,8:1359\n464#7,3:1373\n467#7,3:1379\n456#7,8:1398\n464#7,3:1412\n467#7,3:1424\n456#7,8:1447\n464#7,3:1461\n467#7,3:1466\n3737#8,6:1055\n3737#8,6:1192\n3737#8,6:1247\n3737#8,6:1367\n3737#8,6:1406\n3737#8,6:1455\n154#9:1065\n154#9:1074\n154#9:1075\n154#9:1137\n154#9:1138\n154#9:1163\n154#9:1207\n154#9:1209\n154#9:1257\n154#9:1263\n154#9:1315\n154#9:1316\n154#9:1341\n154#9:1384\n154#9:1416\n154#9:1417\n154#9:1418\n154#9:1419\n154#9:1420\n154#9:1421\n154#9:1422\n154#9:1423\n154#9:1465\n154#9:1474\n154#9:1475\n154#9:1502\n154#9:1503\n154#9:1528\n154#9:1545\n154#9:1552\n183#10,10:1095\n193#10,6:1109\n200#10,17:1116\n183#10,10:1273\n193#10,6:1287\n200#10,17:1294\n478#11:1105\n424#11:1106\n478#11:1283\n424#11:1284\n77#12:1208\n216#13,2:1492\n216#13,2:1498\n216#13,2:1500\n1099#14:1529\n928#14,6:1532\n928#14,6:1538\n*S KotlinDebug\n*F\n+ 1 QuicklyCheckupV2SleepCompose.kt\ncom/heytap/health/cardiovascular/ui/quicklycheckdetailv2/QuicklyCheckupV2SleepComposeKt\n*L\n260#1:1010,6\n395#1:1019,6\n212#1:1139,6\n219#1:1145,6\n220#1:1151,6\n234#1:1157,6\n452#1:1210,6\n453#1:1216,6\n528#1:1317,6\n535#1:1323,6\n537#1:1329,6\n579#1:1335,6\n784#1:1504,6\n791#1:1510,6\n792#1:1516,6\n873#1:1522,6\n1002#1:1546,6\n265#1:1016,3\n400#1:1025,3\n134#1:1071,3\n182#1:1076,9\n182#1:1085\n182#1:1087\n182#1:1088\n191#1:1089,2\n191#1:1091,4\n190#1:1107,2\n190#1:1115\n199#1:1133,4\n544#1:1164,2\n498#1:1264\n498#1:1265,2\n501#1:1267,2\n501#1:1269,4\n500#1:1285,2\n500#1:1293\n509#1:1311,4\n590#1:1377,2\n651#1:1471,3\n713#1:1476,9\n713#1:1485\n713#1:1487\n713#1:1488\n715#1:1489\n715#1:1490,2\n735#1:1494\n735#1:1495,3\n961#1:1530,2\n961#1:1544\n182#1:1086\n713#1:1486\n114#1:1029,7\n114#1:1064\n114#1:1070\n414#1:1166,7\n414#1:1201\n414#1:1206\n446#1:1222,6\n446#1:1256\n446#1:1262\n584#1:1342,6\n584#1:1376\n584#1:1383\n801#1:1385,2\n801#1:1415\n801#1:1428\n633#1:1429,7\n633#1:1464\n633#1:1470\n114#1:1036,11\n114#1:1069\n414#1:1173,11\n414#1:1205\n446#1:1228,11\n446#1:1261\n584#1:1348,11\n584#1:1382\n801#1:1387,11\n801#1:1427\n633#1:1436,11\n633#1:1469\n114#1:1047,8\n114#1:1061,3\n114#1:1066,3\n414#1:1184,8\n414#1:1198,3\n414#1:1202,3\n446#1:1239,8\n446#1:1253,3\n446#1:1258,3\n584#1:1359,8\n584#1:1373,3\n584#1:1379,3\n801#1:1398,8\n801#1:1412,3\n801#1:1424,3\n633#1:1447,8\n633#1:1461,3\n633#1:1466,3\n114#1:1055,6\n414#1:1192,6\n446#1:1247,6\n584#1:1367,6\n801#1:1406,6\n633#1:1455,6\n127#1:1065\n168#1:1074\n178#1:1075\n209#1:1137\n210#1:1138\n236#1:1163\n442#1:1207\n449#1:1209\n482#1:1257\n495#1:1263\n525#1:1315\n526#1:1316\n581#1:1341\n804#1:1384\n810#1:1416\n813#1:1417\n818#1:1418\n826#1:1419\n827#1:1420\n829#1:1421\n835#1:1422\n837#1:1423\n645#1:1465\n690#1:1474\n699#1:1475\n781#1:1502\n782#1:1503\n875#1:1528\n977#1:1545\n1004#1:1552\n190#1:1095,10\n190#1:1109,6\n190#1:1116,17\n500#1:1273,10\n500#1:1287,6\n500#1:1294,17\n190#1:1105\n190#1:1106\n500#1:1283\n500#1:1284\n445#1:1208\n724#1:1492,2\n750#1:1498,2\n757#1:1500,2\n960#1:1529\n962#1:1532,6\n966#1:1538,6\n*E\n"})
/* loaded from: classes8.dex */
public final class djf {
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void B(@NotNull AssessmentRecord data, @Nullable Composer composer, final int i) {
        int i2;
        final AssessmentRecord assessmentRecord;
        Intrinsics.checkNotNullParameter(data, "data");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1278664113);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(data) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            assessmentRecord = data;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1278664113, i2, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetailv2.SleepBaseHrCardV2 (QuicklyCheckupV2SleepCompose.kt:609)");
            }
            data.getTimestamp();
            b.Companion companion = com.heytap.health.cardiovascular.util.b.INSTANCE;
            final TempCrossAnalysis tempCrossAnalysis = (TempCrossAnalysis) companion.u(data.getTempCrossAnalysis(), TempCrossAnalysis.class);
            CardioHistoryInfo cardioHistoryInfo = (CardioHistoryInfo) companion.u(data.getCardioHistoryInfo(), CardioHistoryInfo.class);
            final List<TimeToIntValueInfoWithBaseLine> sleepHeartRateHistoryList = cardioHistoryInfo != null ? cardioHistoryInfo.getSleepHeartRateHistoryList() : null;
            final Boolean boolA = mdf.j.b.a(data);
            final QuicklyCheckupV2DateUtil.Companion.SleepHrChartInfo sleepHrChartInfoL = QuicklyCheckupV2DateUtil.INSTANCE.l(tempCrossAnalysis, sleepHeartRateHistoryList == null ? CollectionsKt.emptyList() : sleepHeartRateHistoryList);
            final Integer numValueOf = sleepHrChartInfoL != null ? Integer.valueOf(sleepHrChartInfoL.getCurHrValue()) : null;
            assessmentRecord = data;
            ijf.g(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_sleep_base_hr_title, null, null, ComposableLambdaKt.rememberComposableLambda(708139210, true, new Function3() { // from class: com.oplus.aiunit.vision.yif
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return djf.C(sleepHrChartInfoL, boolA, assessmentRecord, tempCrossAnalysis, sleepHeartRateHistoryList, numValueOf, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.zif
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return djf.J(assessmentRecord, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit C(final QuicklyCheckupV2DateUtil.Companion.SleepHrChartInfo sleepHrChartInfo, Boolean bool, AssessmentRecord assessmentRecord, TempCrossAnalysis tempCrossAnalysis, List list, Integer num, ColumnScope CommonCard, Composer composer, int i) {
        String strH;
        boolean z;
        int i2;
        Integer numValueOf;
        Integer state;
        String strStringResource;
        Float fValueOf;
        Float f;
        Float fValueOf2;
        int i3;
        float fFloatValue;
        float fFloatValue2;
        float fFloatValue3;
        LinkedHashMap<Integer, QuicklyCheckupV2DateUtil.Companion.SleepHrChartBar> linkedHashMapA;
        Collection<QuicklyCheckupV2DateUtil.Companion.SleepHrChartBar> collectionValues;
        boolean z2;
        Intrinsics.checkNotNullParameter(CommonCard, "$this$CommonCard");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(708139210, i, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetailv2.SleepBaseHrCardV2.<anonymous> (QuicklyCheckupV2SleepCompose.kt:632)");
            }
            composer.startReplaceableGroup(693286680);
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer, 0);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            if (bool == null || num == null || (strH = c3d.h(num.intValue())) == null) {
                strH = "--";
            }
            Boolean bool2 = Boolean.TRUE;
            TextKt.m1514Text4IGK_g(strH, rowScopeInstance.alignByBaseline(companion), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, ijf.m(Intrinsics.areEqual(bool, bool2), composer, 0), composer, 0, 0, 65532);
            Composer composer2 = composer;
            if (bool == null || num == null) {
                composer2.startReplaceGroup(199887892);
            } else {
                composer2.startReplaceGroup(226586022);
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.health.health_base.R$string.health_base_heart_rate_state_util, composer2, 0), PaddingKt.m558paddingqDBjuR0$default(rowScopeInstance.alignByBaseline(companion), Dp.m4370constructorimpl(4), 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.g(Intrinsics.areEqual(bool, bool2), composer2, 0), composer, 0, 0, 65532);
                composer2 = composer;
            }
            composer2.endReplaceGroup();
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            if (sleepHrChartInfo == null || (linkedHashMapA = sleepHrChartInfo.a()) == null || (collectionValues = linkedHashMapA.values()) == null) {
                z = false;
            } else {
                Collection<QuicklyCheckupV2DateUtil.Companion.SleepHrChartBar> collection = collectionValues;
                if (collection.isEmpty()) {
                    z2 = false;
                    z = z2;
                } else {
                    for (QuicklyCheckupV2DateUtil.Companion.SleepHrChartBar sleepHrChartBar : collection) {
                        if (sleepHrChartBar.getHrValue() > 0 && sleepHrChartBar.getIsRisk()) {
                            z2 = true;
                            break;
                        }
                    }
                    z2 = false;
                    z = z2;
                }
            }
            if (bool == null) {
                SingleSleepInfo singleSleepInfo = (SingleSleepInfo) com.heytap.health.cardiovascular.util.b.INSTANCE.u(assessmentRecord.getSingleSleepInfo(), SingleSleepInfo.class);
                if (singleSleepInfo == null || (state = singleSleepInfo.getState()) == null || state.intValue() != 2) {
                    Integer state2 = tempCrossAnalysis != null ? tempCrossAnalysis.getState() : null;
                    i2 = (state2 != null && state2.intValue() == 5) ? com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_sleep_base_hr_no_data2 : (state2 != null && state2.intValue() == 1) ? com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_sleep_base_hr_no_data1 : com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_sleep_base_hr_no_data1;
                } else {
                    i2 = com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_sleep_base_hr_no_data3;
                }
                numValueOf = Integer.valueOf(i2);
            } else if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                Integer numValueOf2 = sleepHrChartInfo != null ? Integer.valueOf(sleepHrChartInfo.getType()) : null;
                numValueOf = (numValueOf2 != null && numValueOf2.intValue() == 1) ? Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_sleep_base_hr_risk_content1) : (numValueOf2 != null && numValueOf2.intValue() == 2) ? Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_sleep_base_hr_risk_content2) : (numValueOf2 != null && numValueOf2.intValue() == 3) ? Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_sleep_base_hr_risk_content3) : null;
            } else {
                numValueOf = Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_sleep_base_hr_normal);
            }
            if (numValueOf == null) {
                composer2.startReplaceGroup(-701830755);
                composer2.endReplaceGroup();
                strStringResource = null;
            } else {
                composer2.startReplaceGroup(-701830754);
                strStringResource = StringResources_androidKt.stringResource(numValueOf.intValue(), composer2, 0);
                composer2.endReplaceGroup();
            }
            String str = strStringResource != null ? strStringResource : "--";
            TextStyle textStyleL = ijf.l(composer2, 0);
            Modifier.Companion companion3 = Modifier.INSTANCE;
            float f2 = 12;
            TextKt.m1514Text4IGK_g(str, PaddingKt.m558paddingqDBjuR0$default(companion3, 0.0f, Dp.m4370constructorimpl(f2), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleL, composer, 48, 0, 65532);
            if (z) {
                composer.startReplaceGroup(-701409340);
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_sleep_base_hr_week_title, composer, 0), PaddingKt.m558paddingqDBjuR0$default(companion3, 0.0f, Dp.m4370constructorimpl(f2), 0.0f, 0.0f, 13, null), Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.lib_ui_black, composer, 0), 0.9f, 0.0f, 0.0f, 0.0f, 14, null), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, ijf.l(composer, 0), composer, 48, 0, 65528);
                Intrinsics.checkNotNull(sleepHrChartInfo);
                final int type = sleepHrChartInfo.getType();
                final LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (type != 1) {
                    if (type != 2) {
                        Iterator<Map.Entry<Integer, QuicklyCheckupV2DateUtil.Companion.SleepHrChartBar>> it = sleepHrChartInfo.a().entrySet().iterator();
                        while (it.hasNext()) {
                            linkedHashMap.put(it.next().getKey(), TuplesKt.to(Float.valueOf(r4.getValue().getHrValue()), null));
                        }
                        fValueOf = null;
                        Unit unit = Unit.INSTANCE;
                    } else {
                        fValueOf = null;
                        Collection<QuicklyCheckupV2DateUtil.Companion.SleepHrChartBar> collectionValues2 = sleepHrChartInfo.a().values();
                        Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
                        Collection<QuicklyCheckupV2DateUtil.Companion.SleepHrChartBar> collection2 = collectionValues2;
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(collection2, 10));
                        Iterator<T> it2 = collection2.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            Float wristTemp = ((QuicklyCheckupV2DateUtil.Companion.SleepHrChartBar) it2.next()).getWristTemp();
                            if (wristTemp != null) {
                                fFloatValue3 = wristTemp.floatValue();
                            }
                            arrayList.add(Float.valueOf(fFloatValue3));
                        }
                        Float fMaxOrNull = CollectionsKt.maxOrNull((Iterable<? extends Float>) arrayList);
                        float fFloatValue4 = fMaxOrNull != null ? fMaxOrNull.floatValue() : 0.0f;
                        float fCeil = D(fFloatValue4) ? fFloatValue4 + 1 : (float) Math.ceil(fFloatValue4);
                        Float fMinOrNull = CollectionsKt.minOrNull((Iterable<? extends Float>) arrayList);
                        fFloatValue3 = fMinOrNull != null ? fMinOrNull.floatValue() : 0.0f;
                        float fFloor = D(fFloatValue3) ? fFloatValue3 - 1 : (float) Math.floor(fFloatValue3);
                        f2b.c("SleepBaseHrCardV2()", "wristTemp maxWristTemp=" + fCeil + "; minWristTemp=" + fFloor);
                        for (Map.Entry<Integer, QuicklyCheckupV2DateUtil.Companion.SleepHrChartBar> entry : sleepHrChartInfo.a().entrySet()) {
                            Float wristTemp2 = entry.getValue().getWristTemp();
                            linkedHashMap.put(entry.getKey(), TuplesKt.to(Float.valueOf(entry.getValue().getHrValue()), wristTemp2 != null ? Float.valueOf((wristTemp2.floatValue() - fFloor) / (fCeil - fFloor)) : null));
                        }
                        Unit unit2 = Unit.INSTANCE;
                    }
                    f = fValueOf;
                } else {
                    fValueOf = null;
                    Collection<QuicklyCheckupV2DateUtil.Companion.SleepHrChartBar> collectionValues3 = sleepHrChartInfo.a().values();
                    Intrinsics.checkNotNullExpressionValue(collectionValues3, "<get-values>(...)");
                    ArrayList arrayList2 = new ArrayList();
                    Iterator<T> it3 = collectionValues3.iterator();
                    while (it3.hasNext()) {
                        Integer sleepInTime = ((QuicklyCheckupV2DateUtil.Companion.SleepHrChartBar) it3.next()).getSleepInTime();
                        if (sleepInTime != null) {
                            arrayList2.add(sleepInTime);
                        }
                    }
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj : arrayList2) {
                        if (((Number) obj).intValue() > 0) {
                            arrayList3.add(obj);
                        }
                    }
                    int iCoerceAtLeast = RangesKt.coerceAtLeast((((((Integer) CollectionsKt.minOrNull((Iterable) arrayList3)) != null ? r4.intValue() : 0) / 1800) * 1800) - 1800, 0);
                    Integer num2 = (Integer) CollectionsKt.maxOrNull((Iterable) arrayList3);
                    int iIntValue = (((num2 != null ? num2.intValue() : 0) / 1800) * 1800) + RangesKt.coerceAtMost(3600, 86400);
                    Float fValueOf3 = sleepHrChartInfo.getBaseLine() != null ? Float.valueOf(((r6.intValue() - iCoerceAtLeast) * 1.0f) / (iIntValue - iCoerceAtLeast)) : null;
                    for (Map.Entry<Integer, QuicklyCheckupV2DateUtil.Companion.SleepHrChartBar> entry2 : sleepHrChartInfo.a().entrySet()) {
                        linkedHashMap.put(entry2.getKey(), TuplesKt.to(Float.valueOf(entry2.getValue().getHrValue()), entry2.getValue().getSleepInTime() != null ? Float.valueOf(((r12.intValue() - iCoerceAtLeast) * 1.0f) / (iIntValue - iCoerceAtLeast)) : null));
                    }
                    f2b.c("SleepBaseHrCardV2()", "inTime baseLine=" + sleepHrChartInfo.getBaseLine() + "; baseLineYPercent=" + fValueOf3 + "; minInTimeOffset=" + iCoerceAtLeast + ", maxInTimeOffset=" + iIntValue);
                    Unit unit3 = Unit.INSTANCE;
                    f = fValueOf3;
                }
                Iterator it4 = linkedHashMap.entrySet().iterator();
                if (it4.hasNext()) {
                    float fFloatValue5 = ((Number) ((Pair) ((Map.Entry) it4.next()).getValue()).getFirst()).floatValue();
                    while (it4.hasNext()) {
                        fFloatValue5 = Math.max(fFloatValue5, ((Number) ((Pair) ((Map.Entry) it4.next()).getValue()).getFirst()).floatValue());
                    }
                    fValueOf2 = Float.valueOf(fFloatValue5);
                } else {
                    fValueOf2 = fValueOf;
                }
                if (fValueOf2 != null) {
                    BigDecimal bigDecimal = new BigDecimal(String.valueOf(fValueOf2.floatValue()));
                    BigDecimal TEN = BigDecimal.TEN;
                    Intrinsics.checkNotNullExpressionValue(TEN, "TEN");
                    BigDecimal bigDecimalAdd = bigDecimal.add(TEN);
                    Intrinsics.checkNotNullExpressionValue(bigDecimalAdd, "add(...)");
                    i3 = -1;
                    fFloatValue = bigDecimalAdd.setScale(-1, RoundingMode.UP).floatValue();
                } else {
                    i3 = -1;
                    fFloatValue = 120.0f;
                }
                Iterator it5 = linkedHashMap.entrySet().iterator();
                if (it5.hasNext()) {
                    float fFloatValue6 = ((Number) ((Pair) ((Map.Entry) it5.next()).getValue()).getFirst()).floatValue();
                    while (it5.hasNext()) {
                        fFloatValue6 = Math.min(fFloatValue6, ((Number) ((Pair) ((Map.Entry) it5.next()).getValue()).getFirst()).floatValue());
                    }
                    fValueOf = Float.valueOf(fFloatValue6);
                }
                if (fValueOf != null) {
                    BigDecimal bigDecimal2 = new BigDecimal(String.valueOf(fValueOf.floatValue()));
                    BigDecimal TEN2 = BigDecimal.TEN;
                    Intrinsics.checkNotNullExpressionValue(TEN2, "TEN");
                    BigDecimal bigDecimalSubtract = bigDecimal2.subtract(TEN2);
                    Intrinsics.checkNotNullExpressionValue(bigDecimalSubtract, "subtract(...)");
                    fFloatValue2 = bigDecimalSubtract.setScale(i3, RoundingMode.DOWN).floatValue();
                } else {
                    fFloatValue2 = 20.0f;
                }
                float f3 = fFloatValue;
                ArrayList arrayList4 = new ArrayList(4);
                for (int i4 = 0; i4 < 4; i4++) {
                    arrayList4.add(Float.valueOf((i4 * ((f3 - fFloatValue2) / 3)) + fFloatValue2));
                }
                final String strStringResource2 = StringResources_androidKt.stringResource(com.heytap.health.health_base.R$string.health_base_heart_rate_state_util, composer, 0);
                Modifier.Companion companion4 = Modifier.INSTANCE;
                float fM4370constructorimpl = Dp.m4370constructorimpl(96);
                float fM4370constructorimpl2 = Dp.m4370constructorimpl(48);
                boolean zChangedInstance = composer.changedInstance(linkedHashMap);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function2() { // from class: com.oplus.aiunit.vision.lif
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return djf.E(linkedHashMap, ((Integer) obj2).intValue(), ((Float) obj3).floatValue());
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                Function2 function2 = (Function2) objRememberedValue;
                boolean zChanged = composer.changed(strStringResource2);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function2() { // from class: com.oplus.aiunit.vision.mif
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return djf.F(strStringResource2, ((Integer) obj2).intValue(), ((Float) obj3).floatValue());
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                Function2 function22 = (Function2) objRememberedValue2;
                boolean zChangedInstance2 = composer.changedInstance(sleepHrChartInfo);
                Object objRememberedValue3 = composer.rememberedValue();
                if (zChangedInstance2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function2() { // from class: com.oplus.aiunit.vision.oif
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return Boolean.valueOf(djf.G(sleepHrChartInfo, ((Integer) obj2).intValue(), ((Float) obj3).floatValue()));
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                QuickCheckupV2ChartComposeKt.o(companion4, linkedHashMap, fM4370constructorimpl, arrayList4, f, fM4370constructorimpl2, function2, function22, (Function2) objRememberedValue3, null, ComposableLambdaKt.rememberComposableLambda(731211337, true, new Function3() { // from class: com.oplus.aiunit.vision.pif
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        return djf.H(type, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composer, 54), composer, 196998, 6, 512);
                composer.endReplaceGroup();
            } else {
                Boolean bool3 = Boolean.FALSE;
                if (Intrinsics.areEqual(bool, bool3)) {
                    composer.startReplaceGroup(-693942618);
                    TimeToIntValueInfoWithBaseLine timeToIntValueInfoWithBaseLine = list != null ? (TimeToIntValueInfoWithBaseLine) CollectionsKt.lastOrNull(list) : null;
                    if (timeToIntValueInfoWithBaseLine == null || timeToIntValueInfoWithBaseLine.getValue() <= 0 || timeToIntValueInfoWithBaseLine.getHighLine() <= 0) {
                        composer.startReplaceGroup(-730533096);
                    } else {
                        composer.startReplaceGroup(-693763252);
                        int value = timeToIntValueInfoWithBaseLine.getValue();
                        int lowLine = timeToIntValueInfoWithBaseLine.getLowLine();
                        int highLine = timeToIntValueInfoWithBaseLine.getHighLine();
                        float f4 = (lowLine > value || value > highLine) ? value < lowLine ? (value / lowLine) * 0.25f : 0.75f + (((highLine - value) / lowLine) * 0.25f) : (((value - lowLine) / (highLine - lowLine)) * 0.5f) + 0.25f;
                        List listListOf = CollectionsKt.listOf((Object[]) new Integer[]{0, Integer.valueOf(lowLine), Integer.valueOf(highLine), Integer.valueOf(highLine + lowLine)});
                        Boolean bool4 = Boolean.TRUE;
                        List listListOf2 = CollectionsKt.listOf((Object[]) new Boolean[]{bool3, bool4, bool4, bool3});
                        List listListOf3 = CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4294055776L)), Color.m2049boximpl(ColorKt.Color(4292993505L)), Color.m2049boximpl(ColorKt.Color(4294055776L))});
                        List listListOf4 = CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(0.25f), Float.valueOf(0.5f), Float.valueOf(0.25f)});
                        Object objRememberedValue4 = composer.rememberedValue();
                        if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue4 = new Function1() { // from class: com.oplus.aiunit.vision.qif
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return djf.I(((Integer) obj2).intValue());
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue4);
                        }
                        QuickCheckupV2ChartComposeKt.i(PaddingKt.m558paddingqDBjuR0$default(companion3, 0.0f, Dp.m4370constructorimpl(20), 0.0f, 0.0f, 13, null), new MultiProgressBarBean(f4, 3, listListOf, listListOf2, listListOf3, listListOf4, (Function1) objRememberedValue4), composer, 6);
                    }
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(-730533096);
                }
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final boolean D(float f) {
        double d = f;
        return ((float) Math.floor(d)) == ((float) Math.ceil(d));
    }

    public static final Pair E(LinkedHashMap linkedHashMap, int i, float f) {
        return (i == linkedHashMap.size() + (-1) && Intrinsics.areEqual(z45.t(((long) ((int) f)) * 1000), LocalDate.now())) ? TuplesKt.to(w0h.j(com.heytap.health.base.R$string.lib_base_chart_today), Boolean.TRUE) : TuplesKt.to(z45.a(((int) f) * 1000), Boolean.FALSE);
    }

    public static final String F(String str, int i, float f) {
        return ((int) f) + str;
    }

    public static final boolean G(QuicklyCheckupV2DateUtil.Companion.SleepHrChartInfo sleepHrChartInfo, int i, float f) {
        Collection<QuicklyCheckupV2DateUtil.Companion.SleepHrChartBar> collectionValues = sleepHrChartInfo.a().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        QuicklyCheckupV2DateUtil.Companion.SleepHrChartBar sleepHrChartBar = (QuicklyCheckupV2DateUtil.Companion.SleepHrChartBar) CollectionsKt.getOrNull(CollectionsKt.toList(collectionValues), i);
        if (sleepHrChartBar != null) {
            return sleepHrChartBar.getIsRisk();
        }
        return false;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit H(int i, ColumnScope QuicklyCheckupV2BarChart, Composer composer, int i2) {
        Modifier.Companion companion;
        int i3;
        Intrinsics.checkNotNullParameter(QuicklyCheckupV2BarChart, "$this$QuicklyCheckupV2BarChart");
        if ((i2 & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(731211337, i2, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetailv2.SleepBaseHrCardV2.<anonymous>.<anonymous> (QuicklyCheckupV2SleepCompose.kt:794)");
            }
            long jM2096getWhite0d7_KjU = DarkThemeKt.isSystemInDarkTheme(composer, 0) ? Color.INSTANCE.m2096getWhite0d7_KjU() : Color.INSTANCE.m2085getBlack0d7_KjU();
            TextStyle textStyle = new TextStyle(Color.m2058copywmQWz5c$default(jM2096getWhite0d7_KjU, 0.54f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(10), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            float f = 10;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion2, 0.0f, 1, null), 0.0f, Dp.m4370constructorimpl(f), 0.0f, 0.0f, 13, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
            composer.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer, 54);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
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
            float f2 = 8;
            BoxKt.Box(BackgroundKt.m201backgroundbw27NRU(SizeKt.m605sizeVpY3zN4(companion2, Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f)), ColorKt.Color(4292993505L), RoundedCornerShapeKt.getCircleShape()), composer, 0);
            float f3 = 4;
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_sleep_base_hr_title, composer, 0), PaddingKt.m558paddingqDBjuR0$default(companion2, Dp.m4370constructorimpl(f3), 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyle, composer, 48, 0, 65532);
            Composer composer2 = composer;
            if (i == 1 || i == 2) {
                composer2.startReplaceGroup(-1462945957);
                SpacerKt.Spacer(SizeKt.m608width3ABfNKs(companion2, Dp.m4370constructorimpl(24)), composer2, 6);
                int i4 = i == 1 ? com.heytap.health.cardiovascular.R$string.health_cardiovascular_sleep_in_time_title : com.heytap.health.cardiovascular.R$string.health_cardiovascular_wrist_temp_title;
                BoxKt.Box(BorderKt.border(SizeKt.m603size3ABfNKs(companion2, Dp.m4370constructorimpl(f2)), BorderStrokeKt.m229BorderStrokecXLIe8U(Dp.m4370constructorimpl(1), jM2096getWhite0d7_KjU), RoundedCornerShapeKt.getCircleShape()), composer2, 0);
                companion = companion2;
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(i4, composer2, 0), PaddingKt.m558paddingqDBjuR0$default(companion2, Dp.m4370constructorimpl(f3), 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyle, composer, 48, 0, 65532);
                composer2 = composer;
                composer2.endReplaceGroup();
                i3 = 1;
            } else {
                composer2.startReplaceGroup(-1498054883);
                composer2.endReplaceGroup();
                i3 = 1;
                companion = companion2;
            }
            if (i == i3) {
                composer2.startReplaceGroup(-1462117017);
                Modifier.Companion companion4 = companion;
                SpacerKt.Spacer(SizeKt.m608width3ABfNKs(companion4, Dp.m4370constructorimpl(24)), composer2, 6);
                ImageKt.Image(PainterResources_androidKt.painterResource(com.heytap.health.cardiovascular.R$drawable.health_cardiovascular_sleep_intime_baseline, composer2, 0), "", SizeKt.m605sizeVpY3zN4(companion4, Dp.m4370constructorimpl(14), Dp.m4370constructorimpl(6)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer2, 432, 120);
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_sleep_in_time_base, composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyle, composer, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
                composer2 = composer;
            } else {
                composer2.startReplaceGroup(-1498054883);
            }
            composer2.endReplaceGroup();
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

    public static final String I(int i) {
        return String.valueOf(i);
    }

    public static final Unit J(AssessmentRecord assessmentRecord, int i, Composer composer, int i2) {
        B(assessmentRecord, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @Composable
    public static final void K(@NotNull final AssessmentRecord data, @Nullable Composer composer, final int i) {
        int i2;
        List<TimeToIntValueInfo> percentList;
        List<TimeToIntValueInfo> percentList2;
        TimeToIntValueInfo timeToIntValueInfo;
        Intrinsics.checkNotNullParameter(data, "data");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1347654023);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(data) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1347654023, i2, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetailv2.SleepBodyRecoveryInfoCardV2 (QuicklyCheckupV2SleepCompose.kt:251)");
            }
            BodyRecoveryInfo bodyRecoveryInfo = (BodyRecoveryInfo) com.heytap.health.cardiovascular.util.b.INSTANCE.u(data.getBodyRecoveryInfo(), BodyRecoveryInfo.class);
            mdf.c.b.a(data);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.wif
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(djf.L((Integer) obj));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            if (bodyRecoveryInfo != null && (percentList2 = bodyRecoveryInfo.getPercentList()) != null && (timeToIntValueInfo = (TimeToIntValueInfo) CollectionsKt.lastOrNull((List) percentList2)) != null) {
                timeToIntValueInfo.getValue();
            }
            if (bodyRecoveryInfo != null && (percentList = bodyRecoveryInfo.getPercentList()) != null) {
                List<TimeToIntValueInfo> list = percentList;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext() && !((Boolean) function1.invoke(Integer.valueOf(((TimeToIntValueInfo) it.next()).getValue()))).booleanValue()) {
                    }
                }
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.xif
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return djf.M(data, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final boolean L(Integer num) {
        return num != null && new IntRange(1, 29).contains(num.intValue());
    }

    public static final Unit M(AssessmentRecord assessmentRecord, int i, Composer composer, int i2) {
        K(assessmentRecord, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void N(@NotNull final AssessmentRecord data, @Nullable Composer composer, final int i) {
        int i2;
        String string;
        Integer sleepScore;
        List<ScoreResult> details;
        Intrinsics.checkNotNullParameter(data, "data");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1115272012);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(data) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1115272012, i2, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetailv2.SleepScoreCardV2 (QuicklyCheckupV2SleepCompose.kt:90)");
            }
            b.Companion companion = com.heytap.health.cardiovascular.util.b.INSTANCE;
            final SingleSleepInfo singleSleepInfo = (SingleSleepInfo) companion.u(data.getSingleSleepInfo(), SingleSleepInfo.class);
            ScoreAnalysis scoreAnalysis = (ScoreAnalysis) companion.u(data.getScoreAnalysis(), ScoreAnalysis.class);
            final List listTakeLast = (scoreAnalysis == null || (details = scoreAnalysis.getDetails()) == null) ? null : CollectionsKt.takeLast(details, 7);
            if (singleSleepInfo == null || (sleepScore = singleSleepInfo.getSleepScore()) == null || (string = sleepScore.toString()) == null) {
                string = "--";
            }
            final Boolean boolA = mdf.k.b.a(data);
            final String str = string;
            ijf.g(com.heytap.health.cardiovascular.R$string.health_cardiovascular_sleep_score_title, null, null, ComposableLambdaKt.rememberComposableLambda(-1882465575, true, new Function3() { // from class: com.oplus.aiunit.vision.ajf
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return djf.O(listTakeLast, boolA, singleSleepInfo, str, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.bjf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return djf.T(data, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0211  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit O(List list, Boolean bool, SingleSleepInfo singleSleepInfo, String str, ColumnScope CommonCard, Composer composer, int i) {
        int i2;
        boolean z;
        boolean z2;
        int i3;
        Integer numValueOf;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        Integer sleepScore;
        List listEmptyList;
        List listReversed;
        boolean z3;
        Intrinsics.checkNotNullParameter(CommonCard, "$this$CommonCard");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1882465575, i, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetailv2.SleepScoreCardV2.<anonymous> (QuicklyCheckupV2SleepCompose.kt:113)");
            }
            composer.startReplaceableGroup(693286680);
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer, 0);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            TextKt.m1514Text4IGK_g(bool != null ? str : "--", rowScopeInstance.alignByBaseline(companion), 0L, TextUnitKt.getSp(34), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, ijf.m(Intrinsics.areEqual(bool, Boolean.TRUE), composer, 0), composer, ConfigPackage.FRAME_SIZE_4, 0, 65524);
            Composer composer2 = composer;
            if (bool != null) {
                composer2.startReplaceGroup(-1390756479);
                i2 = 4;
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_sleep_score_unit, composer2, 0), PaddingKt.m558paddingqDBjuR0$default(rowScopeInstance.alignByBaseline(companion), Dp.m4370constructorimpl(4), 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.g(bool.booleanValue(), composer2, 0), composer, 0, 0, 65532);
                composer2 = composer;
            } else {
                i2 = 4;
                composer2.startReplaceGroup(-1395845811);
            }
            composer2.endReplaceGroup();
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            if (list != null) {
                List<ScoreResult> list2 = list;
                if ((list2 instanceof Collection) && list2.isEmpty()) {
                    z3 = false;
                    z = z3;
                } else {
                    for (ScoreResult scoreResult : list2) {
                        IntRange intRangeUntil = RangesKt.until(1, 60);
                        Integer score = scoreResult.getScore();
                        if (score != null && intRangeUntil.contains(score.intValue())) {
                            z3 = true;
                            break;
                        }
                    }
                    z3 = false;
                    z = z3;
                }
            } else {
                z = false;
            }
            if (bool != null) {
                if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
                    Integer sleepScore2 = singleSleepInfo != null ? singleSleepInfo.getSleepScore() : null;
                    if (sleepScore2 != null) {
                        numValueOf = new IntRange(90, 100).contains(sleepScore2.intValue()) ? Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_sleep_score_level1) : new IntRange(80, 89).contains(sleepScore2.intValue()) ? Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_sleep_score_level2) : new IntRange(60, 79).contains(sleepScore2.intValue()) ? Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_sleep_score_level3) : null;
                    }
                } else {
                    numValueOf = Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_sleep_score_risk_content);
                }
                z2 = true;
            } else {
                Integer state = singleSleepInfo != null ? singleSleepInfo.getState() : null;
                if (state == null) {
                    z2 = true;
                } else {
                    z2 = true;
                    if (state.intValue() == 1) {
                        i3 = com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_sleep_body_recovery_no_data1;
                    }
                    numValueOf = Integer.valueOf(i3);
                }
                i3 = (state != null && state.intValue() == 2) ? com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_sleep_body_recovery_no_data3 : (state != null && state.intValue() == 3) ? com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_sleep_body_recovery_no_data4 : (state != null && state.intValue() == i2) ? com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_sleep_score_no_data_uninstall : com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_sleep_body_recovery_no_data_default;
                numValueOf = Integer.valueOf(i3);
            }
            if (numValueOf != null) {
                composer2.startReplaceGroup(-1141664223);
                i5 = 80;
                i6 = 100;
                i7 = 90;
                i4 = 60;
                i8 = -1148750327;
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(numValueOf.intValue(), composer2, 0), PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, ijf.l(composer2, 0), composer, 48, 0, 65532);
                composer2 = composer;
            } else {
                i4 = 60;
                i5 = 80;
                i6 = 100;
                i7 = 90;
                i8 = -1148750327;
                composer2.startReplaceGroup(-1148750327);
            }
            composer2.endReplaceGroup();
            if (z) {
                composer2.startReplaceGroup(-1141370622);
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_sleep_score_week_title, composer2, 0), PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null), Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.lib_ui_black, composer2, 0), 0.9f, 0.0f, 0.0f, 0.0f, 14, null), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, ijf.l(composer2, 0), composer, 48, 0, 65528);
                if (list != null) {
                    listEmptyList = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ScoreResult scoreResult2 = (ScoreResult) it.next();
                        TimeToIntValueInfo timeToIntValueInfo = (scoreResult2.getTimestamp() == null || scoreResult2.getScore() == null) ? null : new TimeToIntValueInfo((int) scoreResult2.getTimestamp().longValue(), scoreResult2.getScore().intValue() <= 0 ? -1 : scoreResult2.getScore().intValue());
                        if (timeToIntValueInfo != null) {
                            listEmptyList.add(timeToIntValueInfo);
                        }
                    }
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                }
                QuicklyCheckupV2DateUtil.Companion companion3 = QuicklyCheckupV2DateUtil.INSTANCE;
                List list3 = listEmptyList;
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list3, 10)), 16));
                for (Object obj : list3) {
                    linkedHashMap.put(Integer.valueOf(((TimeToIntValueInfo) obj).getTime()), obj);
                }
                QuicklyCheckupV2DateUtil.Companion.TimeStepType timeStepType = QuicklyCheckupV2DateUtil.Companion.TimeStepType.Day;
                TimeToIntValueInfo timeToIntValueInfo2 = (TimeToIntValueInfo) CollectionsKt.lastOrNull(listEmptyList);
                Integer numValueOf2 = timeToIntValueInfo2 != null ? Integer.valueOf(timeToIntValueInfo2.getTime()) : null;
                if (linkedHashMap.isEmpty()) {
                    listReversed = CollectionsKt.emptyList();
                } else {
                    LocalDate localDateT = z45.t((numValueOf2 != null ? numValueOf2.intValue() : ((Number) CollectionsKt.maxOrThrow((Iterable<Double>) linkedHashMap.keySet())).intValue()) * 1000);
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                        linkedHashMap2.put(timeStepType == QuicklyCheckupV2DateUtil.Companion.TimeStepType.Day ? z45.t(((Number) entry.getKey()).longValue() * 1000) : z45.o(z45.t(((Number) entry.getKey()).longValue() * 1000)), entry.getValue());
                    }
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    for (int i9 = 0; i9 < 7; i9++) {
                        LocalDate localDateMinusDays = timeStepType == QuicklyCheckupV2DateUtil.Companion.TimeStepType.Day ? localDateT.minusDays(i9) : localDateT.minusMonths(i9);
                        if (linkedHashMap2.containsKey(localDateMinusDays)) {
                            Object obj2 = linkedHashMap2.get(localDateMinusDays);
                            Intrinsics.checkNotNull(obj2);
                            linkedHashMap3.put(localDateMinusDays, obj2);
                        } else {
                            Intrinsics.checkNotNull(localDateMinusDays);
                            linkedHashMap3.put(localDateMinusDays, new TimeToIntValueInfo((int) (z45.n(localDateMinusDays) / 1000), -1));
                        }
                    }
                    Collection collectionValues = linkedHashMap3.values();
                    Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                    listReversed = CollectionsKt.reversed(collectionValues);
                }
                final LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                Iterator it2 = listReversed.iterator();
                while (it2.hasNext()) {
                    linkedHashMap4.put(Integer.valueOf(((TimeToIntValueInfo) it2.next()).getTime()), TuplesKt.to(Float.valueOf(r2.getValue()), null));
                }
                final String strStringResource = StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_sleep_score_unit, composer, 0);
                Modifier.Companion companion4 = Modifier.INSTANCE;
                List listListOf = CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(0.0f), Float.valueOf(50.0f), Float.valueOf(100.0f)});
                float fM4370constructorimpl = Dp.m4370constructorimpl(96);
                float fM4370constructorimpl2 = Dp.m4370constructorimpl(42);
                boolean zChangedInstance = composer.changedInstance(linkedHashMap4);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function2() { // from class: com.oplus.aiunit.vision.rif
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj3, Object obj4) {
                            return djf.S(linkedHashMap4, ((Integer) obj3).intValue(), ((Float) obj4).floatValue());
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                Function2 function2 = (Function2) objRememberedValue;
                boolean zChanged = composer.changed(strStringResource);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function2() { // from class: com.oplus.aiunit.vision.sif
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj3, Object obj4) {
                            return djf.P(strStringResource, ((Integer) obj3).intValue(), ((Float) obj4).floatValue());
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                Function2 function22 = (Function2) objRememberedValue2;
                Object objRememberedValue3 = composer.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function2() { // from class: com.oplus.aiunit.vision.tif
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj3, Object obj4) {
                            return Boolean.valueOf(djf.Q(((Integer) obj3).intValue(), ((Float) obj4).floatValue()));
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                QuickCheckupV2ChartComposeKt.o(companion4, linkedHashMap4, fM4370constructorimpl, listListOf, null, fM4370constructorimpl2, function2, function22, (Function2) objRememberedValue3, null, null, composer, 100887942, 0, 1536);
                composer.endReplaceGroup();
            } else {
                if (bool != null) {
                    composer2.startReplaceGroup(-1139134995);
                    float fIntValue = ((singleSleepInfo == null || (sleepScore = singleSleepInfo.getSleepScore()) == null) ? 0 : sleepScore.intValue()) / 100.0f;
                    List listListOf2 = CollectionsKt.listOf((Object[]) new Integer[]{0, Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i7), Integer.valueOf(i6)});
                    Boolean bool2 = Boolean.TRUE;
                    List listListOf3 = CollectionsKt.listOf((Object[]) new Boolean[]{bool2, bool2, bool2, bool2, bool2});
                    List listListOf4 = CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4294055776L)), Color.m2049boximpl(ColorKt.Color(4292993505L)), Color.m2049boximpl(ColorKt.Color(4292993505L)), Color.m2049boximpl(ColorKt.Color(4292993505L))});
                    List listListOf5 = CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(0.6f), Float.valueOf(0.2f), Float.valueOf(0.1f), Float.valueOf(0.1f)});
                    Object objRememberedValue4 = composer2.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = new Function1() { // from class: com.oplus.aiunit.vision.uif
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return djf.R(((Integer) obj3).intValue());
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue4);
                    }
                    QuickCheckupV2ChartComposeKt.i(PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m4370constructorimpl(20), 0.0f, 0.0f, 13, null), new MultiProgressBarBean(fIntValue, 4, listListOf2, listListOf3, listListOf4, listListOf5, (Function1) objRememberedValue4), composer2, 6);
                } else {
                    composer2.startReplaceGroup(i8);
                }
                composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final String P(String str, int i, float f) {
        return ((int) f) + str;
    }

    public static final boolean Q(int i, float f) {
        return ((int) f) < 60;
    }

    public static final String R(int i) {
        return String.valueOf(i);
    }

    public static final Pair S(LinkedHashMap linkedHashMap, int i, float f) {
        return (i == linkedHashMap.size() + (-1) && Intrinsics.areEqual(z45.t(((long) ((int) f)) * 1000), LocalDate.now())) ? TuplesKt.to(w0h.j(com.heytap.health.base.R$string.lib_base_chart_today), Boolean.TRUE) : TuplesKt.to(z45.a(((int) f) * 1000), Boolean.FALSE);
    }

    public static final Unit T(AssessmentRecord assessmentRecord, int i, Composer composer, int i2) {
        N(assessmentRecord, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void U(@NotNull final AssessmentRecord data, @Nullable final Boolean bool, final boolean z, @Nullable Composer composer, final int i) {
        int i2;
        final boolean z2;
        Composer composer2;
        List<SnoreResult> details;
        Intrinsics.checkNotNullParameter(data, "data");
        Composer composerStartRestartGroup = composer.startRestartGroup(1221478481);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(data) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(bool) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            z2 = z;
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1221478481, i2, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetailv2.SleepSnoreCardV2 (QuicklyCheckupV2SleepCompose.kt:382)");
            }
            f2b.c("SleepSnoreCardV2()", "snoreEnable=" + bool);
            b.Companion companion = com.heytap.health.cardiovascular.util.b.INSTANCE;
            final SingleOsaInfo singleOsaInfo = (SingleOsaInfo) companion.u(data.getSingleOsaInfo(), SingleOsaInfo.class);
            final SnoreAnalysis snoreAnalysis = (SnoreAnalysis) companion.u(data.getSnoreAnalysis(), SnoreAnalysis.class);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.cif
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(djf.V((Integer) obj));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            final Boolean boolA = mdf.l.b.a(data);
            boolean z3 = false;
            if (snoreAnalysis != null && (details = snoreAnalysis.getDetails()) != null) {
                List<SnoreResult> list = details;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        } else if (((Boolean) function1.invoke(((SnoreResult) it.next()).getLevel())).booleanValue()) {
                            z3 = true;
                            break;
                        }
                    }
                }
            }
            final boolean z4 = z3;
            final List listListOf = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_snore_risk_week_normal), Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_snore_risk_low), Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_snore_risk_middle), Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_snore_risk_high)});
            int i3 = com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_sleep_snore_single_title;
            z2 = z;
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-758846346, true, new Function3() { // from class: com.oplus.aiunit.vision.nif
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return djf.W(boolA, listListOf, singleOsaInfo, z, z4, snoreAnalysis, data, bool, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54);
            composer2 = composerStartRestartGroup;
            ijf.g(i3, null, null, composableLambdaRememberComposableLambda, composer2, ConfigPackage.FRAME_SIZE_4, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.vif
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return djf.d0(data, bool, z2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final boolean V(Integer num) {
        return num != null && num.intValue() > 0;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    @androidx.compose.runtime.ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @androidx.compose.runtime.Composable
    public static final kotlin.Unit W(java.lang.Boolean r50, java.util.List r51, com.heytap.health.cardiovascular.model.SingleOsaInfo r52, boolean r53, boolean r54, com.heytap.health.cardiovascular.model.SnoreAnalysis r55, com.heytap.databaseengine.model.AssessmentRecord r56, java.lang.Boolean r57, androidx.compose.foundation.layout.ColumnScope r58, androidx.compose.runtime.Composer r59, int r60) {
        /*
            Method dump skipped, instructions count: 2507
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.djf.W(java.lang.Boolean, java.util.List, com.heytap.health.cardiovascular.model.SingleOsaInfo, boolean, boolean, com.heytap.health.cardiovascular.model.SnoreAnalysis, com.heytap.databaseengine.model.AssessmentRecord, java.lang.Boolean, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    public static final Unit X(boolean z, Context context) {
        if (!z) {
            return Unit.INSTANCE;
        }
        String currActiveMac = lo4.managerApi.getCurrActiveMac();
        Object objNavigation = u1.c().a("/settings/device/DeviceSettingServiceImpl").navigation();
        Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.device_settings.setting.IDeviceSettingService");
        ((IDeviceSettingService) objNavigation).t1(context, currActiveMac);
        return Unit.INSTANCE;
    }

    public static final Pair Y(LinkedHashMap linkedHashMap, int i, float f) {
        return (i == linkedHashMap.size() + (-1) && Intrinsics.areEqual(z45.t(((long) ((int) f)) * 1000), LocalDate.now())) ? TuplesKt.to(w0h.j(com.heytap.health.base.R$string.lib_base_chart_today), Boolean.TRUE) : TuplesKt.to(z45.a(((int) f) * 1000), Boolean.FALSE);
    }

    public static final String Z(int i, float f) {
        return "";
    }

    public static final boolean a0(int i, float f) {
        return f > 25.0f;
    }

    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v3 */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit b0(long j, ColumnScope columnScope, Composer composer, int i) {
        ColumnScope QuicklyCheckupV2LineChart = columnScope;
        Intrinsics.checkNotNullParameter(QuicklyCheckupV2LineChart, "$this$QuicklyCheckupV2LineChart");
        int i2 = (i & 6) == 0 ? i | (composer.changed(QuicklyCheckupV2LineChart) ? 4 : 2) : i;
        if ((i2 & 19) == 18 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1177703119, i2, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetailv2.SleepSnoreCardV2.<anonymous>.<anonymous> (QuicklyCheckupV2SleepCompose.kt:538)");
            }
            boolean z = 0;
            for (String str : CollectionsKt.listOf((Object[]) new String[]{StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_snore_risk_week_high, composer, 0), StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_snore_risk_week_middle, composer, 0), StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_snore_risk_week_low, composer, 0), StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_vascular_indec_1, composer, 0)})) {
                Modifier modifierWrapContentHeight$default = SizeKt.wrapContentHeight$default(ColumnScope.weight$default(QuicklyCheckupV2LineChart, Modifier.INSTANCE, 1.0f, false, 2, null), null, z, 3, null);
                int iM4263getEnde0LSkKk = TextAlign.INSTANCE.m4263getEnde0LSkKk();
                Typeface typefaceCreate = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, (int) z);
                Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
                TextKt.m1514Text4IGK_g(str, modifierWrapContentHeight$default, Color.m2058copywmQWz5c$default(j, 0.4f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(8), (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate), 0L, (TextDecoration) null, TextAlign.m4255boximpl(iM4263getEnde0LSkKk), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, ConfigPackage.FRAME_SIZE_4, 0, 130480);
                QuicklyCheckupV2LineChart = columnScope;
                z = z;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final String c0(int i) {
        return String.valueOf(i);
    }

    public static final Unit d0(AssessmentRecord assessmentRecord, Boolean bool, boolean z, int i, Composer composer, int i2) {
        U(assessmentRecord, bool, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void e0(@NotNull final AssessmentRecord data, @Nullable Composer composer, final int i) {
        int i2;
        String strStringResource;
        Float wristTempValue;
        Integer state;
        Intrinsics.checkNotNullParameter(data, "data");
        Composer composerStartRestartGroup = composer.startRestartGroup(1898856928);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(data) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            int iIntValue = -1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1898856928, i2, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetailv2.WristTempCardV2 (QuicklyCheckupV2SleepCompose.kt:887)");
            }
            b.Companion companion = com.heytap.health.cardiovascular.util.b.INSTANCE;
            WristTemperatureInfo wristTemperatureInfo = (WristTemperatureInfo) companion.u(data.getWristTemperatureInfo(), WristTemperatureInfo.class);
            if (wristTemperatureInfo != null && (state = wristTemperatureInfo.getState()) != null) {
                iIntValue = state.intValue();
            }
            float fFloatValue = (wristTemperatureInfo == null || (wristTempValue = wristTemperatureInfo.getWristTempValue()) == null) ? 0.0f : wristTempValue.floatValue();
            if (DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0)) {
                Color.INSTANCE.m2096getWhite0d7_KjU();
            } else {
                Color.INSTANCE.m2085getBlack0d7_KjU();
            }
            final boolean z = mdf.o.b.a(data) != null;
            Pair<Float, Boolean> pairM = companion.m(fFloatValue);
            final float fFloatValue2 = pairM.component1().floatValue();
            final boolean z2 = z && pairM.component2().booleanValue();
            final String strValueOf = !z ? "--" : String.valueOf(Math.abs(fFloatValue2));
            final int i3 = fFloatValue2 > 0.0f ? com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_wrist_over : fFloatValue2 < 0.0f ? com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_wrist_less : com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_wrist_normal;
            if (iIntValue == 1) {
                composerStartRestartGroup.startReplaceGroup(-166449677);
                strStringResource = StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_sleep_wrist_temp_no_data1, new Object[]{String.valueOf(wristTemperatureInfo != null ? wristTemperatureInfo.getBaseLineLeftTime() : null)}, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-166277658);
                strStringResource = StringResources_androidKt.stringResource(iIntValue != 0 ? iIntValue != 2 ? iIntValue != 3 ? iIntValue != 4 ? com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_sleep_wrist_temp_normal : com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_sleep_wrist_temp_no_data4 : com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_sleep_wrist_temp_no_data3 : com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_sleep_wrist_temp_no_data2 : z2 ? fFloatValue2 > 0.0f ? com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_sleep_wrist_temp_risk_high : com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_sleep_wrist_temp_risk_low : com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_sleep_wrist_temp_normal, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            final String str = strStringResource;
            ijf.g(com.heytap.health.cardiovascular.R$string.health_cardiovascular_wrist_temp_title, null, null, ComposableLambdaKt.rememberComposableLambda(211540763, true, new Function3() { // from class: com.oplus.aiunit.vision.cjf
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return djf.f0(z, fFloatValue2, i3, strValueOf, str, z2, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.dif
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return djf.h0(data, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit f0(boolean z, float f, int i, String str, String str2, boolean z2, ColumnScope CommonCard, Composer composer, int i2) {
        int i3;
        Composer composer2;
        float f2;
        Intrinsics.checkNotNullParameter(CommonCard, "$this$CommonCard");
        if ((i2 & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(211540763, i2, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetailv2.WristTempCardV2.<anonymous> (QuicklyCheckupV2SleepCompose.kt:943)");
            }
            float f3 = 0.0f;
            if (z) {
                i3 = 20;
                if (f == 0.0f) {
                    composer.startReplaceGroup(1294026328);
                    TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(i, composer, 0), (Modifier) null, 0L, TextUnitKt.getSp(20), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, ijf.m(false, composer, 6), composer, ConfigPackage.FRAME_SIZE_4, 0, 65526);
                    composer2 = composer;
                    composer2.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(1294251419);
                    List listSplit$default = StringsKt.split$default((CharSequence) StringResources_androidKt.stringResource(i, new Object[]{str}, composer, 0), new String[]{str}, false, 0, 6, (Object) null);
                    composer.startReplaceGroup(1427228874);
                    AnnotatedString.Builder builder = new AnnotatedString.Builder(0, 1, null);
                    composer.startReplaceGroup(1427230255);
                    int i4 = 0;
                    for (Object obj : listSplit$default) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        String str3 = (String) obj;
                        int iPushStyle = builder.pushStyle(yff.g(z2, composer, 0).toSpanStyle());
                        try {
                            builder.append(str3);
                            Unit unit = Unit.INSTANCE;
                            builder.pop(iPushStyle);
                            if (i4 != CollectionsKt.getLastIndex(listSplit$default)) {
                                composer.startReplaceGroup(-1610962558);
                                iPushStyle = builder.pushStyle(ijf.m(z2, composer, 0).toSpanStyle());
                                try {
                                    builder.append(str);
                                } finally {
                                }
                            } else {
                                composer.startReplaceGroup(-1651835407);
                            }
                            composer.endReplaceGroup();
                            i4 = i5;
                        } finally {
                        }
                    }
                    composer.endReplaceGroup();
                    AnnotatedString annotatedString = builder.toAnnotatedString();
                    composer.endReplaceGroup();
                    TextKt.m1515TextIbK3jfQ(annotatedString, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, composer, 0, 0, 262142);
                    composer2 = composer;
                    composer2.endReplaceGroup();
                }
            } else {
                composer.startReplaceGroup(1293874862);
                i3 = 20;
                TextKt.m1514Text4IGK_g("--", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, ijf.m(false, composer, 6), composer, 6, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
                composer2 = composer;
                composer2.endReplaceGroup();
            }
            TextStyle textStyleL = ijf.l(composer2, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            TextKt.m1514Text4IGK_g(str2, PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleL, composer, 48, 0, 65532);
            if (z) {
                composer.startReplaceGroup(1295079646);
                float f4 = Math.abs(f) > 2.0f ? -4.0f : -2.0f;
                float f5 = Math.abs(f) > 2.0f ? 4.0f : 2.0f;
                if (f >= f4) {
                    if (f4 > f || f > -1.0f) {
                        f3 = 1.0f;
                        if (-1.0f <= f && f <= 1.0f) {
                            f2 = f + 2;
                        } else if (1.0f <= f && f <= f5) {
                            float f6 = 1;
                            f3 = (((f - f6) / (f5 - f6)) / 4) + 0.75f;
                        }
                    } else {
                        f2 = (f - f4) / ((-1) - f4);
                    }
                    f3 = f2 / 4;
                }
                float f7 = f3;
                float f8 = 100;
                List listListOf = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf((int) (f4 * f8)), -100, 100, Integer.valueOf((int) (f5 * f8))});
                Boolean bool = Boolean.FALSE;
                Boolean bool2 = Boolean.TRUE;
                List listListOf2 = CollectionsKt.listOf((Object[]) new Boolean[]{bool, bool2, bool2, bool});
                List listListOf3 = CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4294055776L)), Color.m2049boximpl(ColorKt.Color(4292993505L)), Color.m2049boximpl(ColorKt.Color(4294055776L))});
                List listListOf4 = CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(0.25f), Float.valueOf(0.5f), Float.valueOf(0.25f)});
                Object objRememberedValue = composer.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.kif
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return djf.g0(((Integer) obj2).intValue());
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                QuickCheckupV2ChartComposeKt.i(PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(i3), 0.0f, 0.0f, 13, null), new MultiProgressBarBean(f7, 3, listListOf, listListOf2, listListOf3, listListOf4, (Function1) objRememberedValue), composer, 6);
            } else {
                composer.startReplaceGroup(1253794311);
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final String g0(int i) {
        return (i / 100.0f) + " ℃";
    }

    public static final Unit h0(AssessmentRecord assessmentRecord, int i, Composer composer, int i2) {
        e0(assessmentRecord, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
