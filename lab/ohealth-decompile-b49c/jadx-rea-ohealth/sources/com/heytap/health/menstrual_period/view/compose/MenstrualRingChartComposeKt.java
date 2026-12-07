package com.heytap.health.menstrual_period.view.compose;

import android.annotation.SuppressLint;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Rect;
import android.icu.util.ULocale;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.AspectRatioKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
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
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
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
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.menstrual_period.R$color;
import com.heytap.health.menstrual_period.R$drawable;
import com.heytap.health.menstrual_period.R$plurals;
import com.heytap.health.menstrual_period.R$string;
import com.heytap.health.menstrual_period.view.compose.MenstrualRingChartComposeKt;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.Cycle;
import com.oplus.aiunit.vision.Period;
import com.oplus.aiunit.vision.SegmentWithAngle;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.y6a;
import com.oplus.aiunit.vision.z45;
import com.oplus.aiunit.vision.zzd;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0002\u001aO\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001aI\u0010\r\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a!\u0010\u000f\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a/\u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00170\u00112\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a'\u0010\u001c\u001a\u0004\u0018\u00010\u00122\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u001b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010 \u001a\u001f\u0010\"\u001a\u00020!2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\"\u0010#\u001a\u001f\u0010%\u001a\u00020$2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b%\u0010&\"\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)\"\u0014\u0010,\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010)¨\u00060²\u0006\u000e\u0010-\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010/\u001a\u00020.8\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lcom/oplus/aiunit/vision/xh4;", "cycle", "Ljava/time/LocalDate;", "currentDate", "", "isShowToDay", "Lkotlin/Function1;", "", "onDateSelected", CmcdData.STREAMING_FORMAT_SS, "(Landroidx/compose/ui/Modifier;Lcom/oplus/aiunit/vision/xh4;Ljava/time/LocalDate;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "k", "(Lcom/oplus/aiunit/vision/xh4;Ljava/time/LocalDate;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "g", "(Lcom/oplus/aiunit/vision/xh4;Ljava/time/LocalDate;Landroidx/compose/runtime/Composer;I)V", "", "Lcom/heytap/health/menstrual_period/view/compose/b;", "w", "(Lcom/oplus/aiunit/vision/xh4;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/rbe;", "sortedPeriods", "Lkotlin/Pair;", "B", "(Ljava/util/List;)Ljava/util/List;", "segments", "date", "x", "(Ljava/util/List;Ljava/time/LocalDate;)Lcom/heytap/health/menstrual_period/view/compose/b;", "", "y", "(Lcom/oplus/aiunit/vision/xh4;Ljava/time/LocalDate;)Ljava/lang/String;", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Lcom/oplus/aiunit/vision/xh4;Ljava/time/LocalDate;)I", "Landroidx/compose/ui/graphics/Color;", "z", "(Lcom/oplus/aiunit/vision/xh4;Ljava/time/LocalDate;Landroidx/compose/runtime/Composer;I)J", "Landroidx/compose/ui/unit/Dp;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, UserInfo.SEX_FEMALE, "RingPaddingDp", "b", "CenterTextMaxWidth", "isDragging", "", "dragAngle", "menstrual_period_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenstrualRingChartCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenstrualRingChartCompose.kt\ncom/heytap/health/menstrual_period/view/compose/MenstrualRingChartComposeKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 8 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 11 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 12 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 13 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 14 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 15 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,1160:1\n69#2,5:1161\n74#2:1194\n69#2,5:1198\n74#2:1231\n78#2:1236\n78#2:1241\n78#3,11:1166\n78#3,11:1203\n91#3:1235\n91#3:1240\n78#3,11:1288\n91#3:1320\n78#3,11:1329\n91#3:1363\n456#4,8:1177\n464#4,3:1191\n456#4,8:1214\n464#4,3:1228\n467#4,3:1232\n467#4,3:1237\n456#4,8:1299\n464#4,3:1313\n467#4,3:1317\n456#4,8:1340\n464#4,3:1354\n467#4,3:1360\n3737#5,6:1185\n3737#5,6:1222\n3737#5,6:1307\n3737#5,6:1348\n154#6:1195\n154#6:1244\n154#6:1245\n154#6:1246\n154#6:1247\n154#6:1248\n154#6:1249\n164#6:1250\n154#6:1251\n154#6:1252\n154#6:1253\n154#6:1254\n154#6:1255\n154#6:1358\n154#6:1359\n154#6:1428\n154#6:1429\n154#6:1430\n154#6:1432\n154#6:1433\n154#6:1434\n174#6:1435\n154#6:1437\n154#6:1438\n154#6:1439\n154#6:1440\n154#6:1441\n92#7:1196\n51#7:1197\n77#8:1242\n77#8:1256\n1#9:1243\n1225#10,6:1257\n1225#10,6:1263\n1225#10,6:1269\n1225#10,6:1275\n73#11,7:1281\n80#11:1316\n84#11:1321\n73#11,7:1322\n80#11:1357\n84#11:1364\n1056#12:1365\n1056#12:1372\n774#12:1373\n865#12,2:1374\n774#12:1392\n865#12,2:1393\n774#12:1395\n865#12,2:1396\n774#12:1414\n865#12,2:1415\n81#13:1366\n107#13,2:1367\n81#13:1369\n107#13,2:1370\n234#14,5:1376\n262#14,11:1381\n234#14,5:1398\n262#14,11:1403\n262#14,11:1417\n470#15:1431\n470#15:1436\n*S KotlinDebug\n*F\n+ 1 MenstrualRingChartCompose.kt\ncom/heytap/health/menstrual_period/view/compose/MenstrualRingChartComposeKt\n*L\n114#1:1161,5\n114#1:1194\n119#1:1198,5\n119#1:1231\n119#1:1236\n114#1:1241\n114#1:1166,11\n119#1:1203,11\n119#1:1235\n114#1:1240\n940#1:1288,11\n940#1:1320\n976#1:1329,11\n976#1:1363\n114#1:1177,8\n114#1:1191,3\n119#1:1214,8\n119#1:1228,3\n119#1:1232,3\n114#1:1237,3\n940#1:1299,8\n940#1:1313,3\n940#1:1317,3\n976#1:1340,8\n976#1:1354,3\n976#1:1360,3\n114#1:1185,6\n119#1:1222,6\n940#1:1307,6\n976#1:1348,6\n121#1:1195\n204#1:1244\n205#1:1245\n206#1:1246\n207#1:1247\n208#1:1248\n209#1:1249\n210#1:1250\n211#1:1251\n212#1:1252\n213#1:1253\n214#1:1254\n215#1:1255\n986#1:1358\n1001#1:1359\n623#1:1428\n732#1:1429\n734#1:1430\n758#1:1432\n768#1:1433\n828#1:1434\n830#1:1435\n865#1:1437\n908#1:1438\n915#1:1439\n83#1:1440\n93#1:1441\n121#1:1196\n121#1:1197\n203#1:1242\n218#1:1256\n233#1:1257,6\n234#1:1263,6\n242#1:1269,6\n392#1:1275,6\n940#1:1281,7\n940#1:1316\n940#1:1321\n976#1:1322,7\n976#1:1357\n976#1:1364\n1044#1:1365\n400#1:1372\n424#1:1373\n424#1:1374,2\n460#1:1392\n460#1:1393,2\n482#1:1395\n482#1:1396,2\n536#1:1414\n536#1:1415,2\n233#1:1366\n233#1:1367,2\n234#1:1369\n234#1:1370,2\n445#1:1376,5\n445#1:1381,11\n521#1:1398,5\n521#1:1403,11\n574#1:1417,11\n735#1:1431\n831#1:1436\n*E\n"})
/* loaded from: classes10.dex */
public final class MenstrualRingChartComposeKt {
    public static final float a = Dp.m4370constructorimpl(9);
    public static final float b = Dp.m4370constructorimpl(200);

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 MenstrualRingChartCompose.kt\ncom/heytap/health/menstrual_period/view/compose/MenstrualRingChartComposeKt\n*L\n1#1,328:1\n400#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((Period) t).getStartDate()), Long.valueOf(((Period) t2).getStartDate()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PhaseType.values().length];
            try {
                iArr[PhaseType.PERIOD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PhaseType.FOLLICULAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PhaseType.OVULATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PhaseType.LUTEAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 MenstrualRingChartCompose.kt\ncom/heytap/health/menstrual_period/view/compose/MenstrualRingChartComposeKt\n*L\n1#1,328:1\n1044#2:329\n*E\n"})
    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((Period) t).getStartDate()), Long.valueOf(((Period) t2).getStartDate()));
        }
    }

    public static final int A(Cycle cycle, LocalDate localDate) {
        PhaseSegment phaseSegmentX = x(w(cycle), localDate);
        if (phaseSegmentX == null) {
            return 0;
        }
        return z45.d(phaseSegmentX.getStartDate(), localDate);
    }

    public static final List<Pair<LocalDate, LocalDate>> B(List<Period> list) {
        ArrayList arrayList = new ArrayList();
        LocalDate localDateT = z45.t(list.get(0).getStartDate());
        LocalDate localDateT2 = z45.t(list.get(0).getEndDate());
        int size = list.size();
        for (int i = 1; i < size; i++) {
            LocalDate localDateT3 = z45.t(list.get(i).getStartDate());
            LocalDate localDateT4 = z45.t(list.get(i).getEndDate());
            if (localDateT3.isAfter(localDateT2.plusDays(1L))) {
                arrayList.add(TuplesKt.to(localDateT, localDateT2));
                localDateT = localDateT3;
            } else {
                if (localDateT4.isAfter(localDateT2)) {
                }
            }
            localDateT2 = localDateT4;
        }
        arrayList.add(TuplesKt.to(localDateT, localDateT2));
        return arrayList;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void g(final Cycle cycle, final LocalDate localDate, Composer composer, final int i) {
        int i2;
        int i3;
        Composer composer2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1543834101);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(cycle) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(localDate) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1543834101, i2, -1, "com.heytap.health.menstrual_period.view.compose.CenterInfo (MenstrualRingChartCompose.kt:937)");
            }
            if (cycle == null) {
                composerStartRestartGroup.startReplaceGroup(1852015776);
                Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                composerStartRestartGroup.startReplaceableGroup(-483455358);
                Modifier.Companion companion = Modifier.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composerStartRestartGroup, 48);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor = companion2.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion);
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
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion2.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.menstrual_no_cycle_record, composerStartRestartGroup, 0), (Modifier) null, ColorResources_androidKt.colorResource(R$color.menstrual_55_8C000000, composerStartRestartGroup, 0), TextUnitKt.getSp(16), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 0, 131058);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                    return;
                } else {
                    function2 = new Function2() { // from class: com.oplus.aiunit.vision.i0c
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return MenstrualRingChartComposeKt.h(cycle, localDate, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                }
            } else {
                composerStartRestartGroup.startReplaceGroup(1810113293);
                composerStartRestartGroup.endReplaceGroup();
                Period period = (Period) CollectionsKt.firstOrNull((List) cycle.e());
                if (period == null) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        return;
                    } else {
                        function2 = new Function2() { // from class: com.oplus.aiunit.vision.j0c
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return MenstrualRingChartComposeKt.i(cycle, localDate, i, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        };
                    }
                } else {
                    LocalDate localDateT = z45.t(period.getStartDate());
                    int iD = z45.d(localDateT, z45.t(cycle.getEndDate()));
                    z45.d(localDateT, localDate);
                    String strY = y(cycle, localDate);
                    long jZ = z(cycle, localDate, composerStartRestartGroup, i2 & 126);
                    int iA = A(cycle, localDate);
                    if (iA > 0) {
                        i3 = 18;
                        strY = strY + " " + w0h.h(R$plurals.health_menstrual_period_cycle_view_day, iA);
                    } else {
                        i3 = 18;
                    }
                    String str = strY;
                    Alignment.Horizontal centerHorizontally2 = Alignment.INSTANCE.getCenterHorizontally();
                    composerStartRestartGroup.startReplaceableGroup(-483455358);
                    Modifier.Companion companion3 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally2, composerStartRestartGroup, 48);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                    Function0<ComposeUiNode> constructor2 = companion4.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(companion3);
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
                    Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy2, companion4.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion4.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion4.getSetCompositeKeyHash();
                    if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                        composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    String strD = op9.d(z45.x(localDate), "MMMd");
                    Intrinsics.checkNotNullExpressionValue(strD, "localeDateFormat(...)");
                    composer2 = composerStartRestartGroup;
                    TextKt.m1514Text4IGK_g(strD, (Modifier) null, ColorResources_androidKt.colorResource(R$color.health_menstrual_period_color_month_text, composerStartRestartGroup, 0), TextUnitKt.getSp(i3), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ConfigPackage.FRAME_SIZE_4, 0, 131058);
                    SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion3, Dp.m4370constructorimpl(8)), composer2, 6);
                    float f = b;
                    Modifier modifierM610widthInVpY3zN4$default = SizeKt.m610widthInVpY3zN4$default(companion3, 0.0f, f, 1, null);
                    long sp = TextUnitKt.getSp(24);
                    TextStyle textStyle = new TextStyle(0L, 0L, FontWeight.INSTANCE.getSemiBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (DefaultConstructorMarker) null);
                    TextAlign.Companion companion5 = TextAlign.INSTANCE;
                    int iM4262getCentere0LSkKk = companion5.m4262getCentere0LSkKk();
                    TextOverflow.Companion companion6 = TextOverflow.INSTANCE;
                    TextKt.m1514Text4IGK_g(str, modifierM610widthInVpY3zN4$default, jZ, sp, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m4255boximpl(iM4262getCentere0LSkKk), 0L, companion6.m4312getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyle, composer2, 3120, 1575984, 54768);
                    SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion3, Dp.m4370constructorimpl(4)), composer2, 6);
                    TextKt.m1514Text4IGK_g(w0h.h(R$plurals.health_menstrual_period_cycle_view_total_day, iD), SizeKt.m610widthInVpY3zN4$default(companion3, 0.0f, f, 1, null), ColorResources_androidKt.colorResource(R$color.menstrual_55_8C000000, composer2, 0), TextUnitKt.getSp(16), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m4255boximpl(companion5.m4262getCentere0LSkKk()), 0L, companion6.m4312getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 3120, 3120, 120304);
                    composer2.endReplaceableGroup();
                    composer2.endNode();
                    composer2.endReplaceableGroup();
                    composer2.endReplaceableGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
        composerStartRestartGroup.skipToGroupEnd();
        composer2 = composerStartRestartGroup;
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.oplus.aiunit.vision.k0c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MenstrualRingChartComposeKt.j(cycle, localDate, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    public static final Unit h(Cycle cycle, LocalDate localDate, int i, Composer composer, int i2) {
        g(cycle, localDate, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit i(Cycle cycle, LocalDate localDate, int i, Composer composer, int i2) {
        g(cycle, localDate, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit j(Cycle cycle, LocalDate localDate, int i, Composer composer, int i2) {
        g(cycle, localDate, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0600  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0662  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x066f  */
    /* JADX WARN: Removed duplicated region for block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x053e  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    @SuppressLint({"ReturnFromAwaitPointerEventScope"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void k(final Cycle cycle, final LocalDate localDate, boolean z, final Function1<? super LocalDate, Unit> function1, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        boolean z2;
        int i4;
        Modifier modifier2;
        int i5;
        final boolean z3;
        Modifier modifier3;
        long jColorResource;
        long jColorResource2;
        long jColorResource3;
        long jColorResource4;
        long jColorResource5;
        final long jColorResource6;
        long jColorResource7;
        long jColorResource8;
        long jColorResource9;
        long jColorResource10;
        long jColorResource11;
        long jColorResource12;
        long jColorResource13;
        long jColorResource14;
        long jColorResource15;
        long jColorResource16;
        long jColorResource17;
        long jColorResource18;
        long jColorResource19;
        long jColorResource20;
        long jColorResource21;
        long jColorResource22;
        long jColorResource23;
        long jColorResource24;
        long jColorResource25;
        long jColorResource26;
        long jColorResource27;
        long jColorResource28;
        long jColorResource29;
        long jColorResource30;
        long jColorResource31;
        Density density;
        float fMo305toPx0680j_4;
        float fMo305toPx0680j_42;
        float fMo305toPx0680j_43;
        float fMo305toPx0680j_44;
        float fMo305toPx0680j_45;
        float fMo305toPx0680j_46;
        float fMo305toPx0680j_47;
        float fMo305toPx0680j_48;
        float fMo305toPx0680j_49;
        float fMo305toPx0680j_410;
        float fMo305toPx0680j_411;
        final float fMo305toPx0680j_412;
        android.os.LocaleList locales;
        Locale locale;
        int i6;
        String str;
        Painter painterPainterResource;
        Painter painterPainterResource2;
        Object objRememberedValue;
        Composer.Companion companion;
        float f;
        Object objRememberedValue2;
        MutableState mutableState;
        MutableState mutableState2;
        Integer numValueOf;
        boolean zChangedInstance;
        Object menstrualRingChartComposeKt$MenstrualRingCanvas$1$1;
        float f2;
        Density density2;
        float f3;
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        float f4;
        String str2;
        long j9;
        long j10;
        long j11;
        long j12;
        long j13;
        long j14;
        long j15;
        long j16;
        long j17;
        long j18;
        long j19;
        long j20;
        long j21;
        long j22;
        long j23;
        long j24;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        Painter painter;
        long j25;
        long j26;
        android.os.LocaleList localeList;
        Painter painter2;
        boolean z4;
        boolean z5;
        final float f10;
        float f11;
        final float f12;
        long j27;
        long j28;
        long j29;
        float f13;
        long j30;
        Cycle cycle2;
        int i7;
        Integer num;
        final MutableState mutableState3;
        final MutableState mutableState4;
        Modifier modifierPointerInput;
        final float f14;
        final float f15;
        final float f16;
        final long j31;
        final long j32;
        final float f17;
        final Painter painter3;
        final long j33;
        final long j34;
        final long j35;
        final long j36;
        final long j37;
        final float f18;
        final float f19;
        final android.os.LocaleList localeList2;
        final long j38;
        final long j39;
        final long j40;
        final long j41;
        final long j42;
        final long j43;
        final long j44;
        final long j45;
        final long j46;
        final long j47;
        final long j48;
        final long j49;
        final long j50;
        final long j51;
        final long j52;
        final float f20;
        final long j53;
        final long j54;
        boolean zChanged;
        Object objRememberedValue3;
        Modifier modifier4;
        Modifier modifier5;
        Composer composer2;
        final boolean z6;
        final Modifier modifier6;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(813776193);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(cycle) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(localDate) ? 32 : 16;
        }
        int i8 = i2 & 4;
        if (i8 != 0) {
            i3 |= RendererCapabilities.DECODER_SUPPORT_MASK;
        } else {
            if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                z2 = z;
                i3 |= composerStartRestartGroup.changed(z2) ? 256 : 128;
            }
            if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
                i3 |= composerStartRestartGroup.changedInstance(function1) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    modifier2 = modifier;
                    i3 |= composerStartRestartGroup.changed(modifier2) ? 16384 : 8192;
                }
                i5 = i3;
                if ((i5 & 9363) == 9362 && composerStartRestartGroup.getSkipping()) {
                    composerStartRestartGroup.skipToGroupEnd();
                    z6 = z2;
                    composer2 = composerStartRestartGroup;
                    modifier6 = modifier2;
                } else {
                    z3 = i8 == 0 ? false : z2;
                    modifier3 = i4 == 0 ? Modifier.INSTANCE : modifier2;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(813776193, i5, -1, "com.heytap.health.menstrual_period.view.compose.MenstrualRingCanvas (MenstrualRingChartCompose.kt:158)");
                    }
                    jColorResource = ColorResources_androidKt.colorResource(R$color.menstrual_ff688e, composerStartRestartGroup, 0);
                    jColorResource2 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_follicular_phase_bg, composerStartRestartGroup, 0);
                    jColorResource3 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_cycle_ovulation_bg, composerStartRestartGroup, 0);
                    jColorResource4 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_luteal_phase_bg, composerStartRestartGroup, 0);
                    jColorResource5 = ColorResources_androidKt.colorResource(R$color.menstrual_EAEAEA, composerStartRestartGroup, 0);
                    jColorResource6 = ColorResources_androidKt.colorResource(R$color.menstrual_common_bg, composerStartRestartGroup, 0);
                    jColorResource7 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_color_future_day, composerStartRestartGroup, 0);
                    jColorResource8 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_color_period_dot, composerStartRestartGroup, 0);
                    jColorResource9 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_color_follicular_phase_dot, composerStartRestartGroup, 0);
                    jColorResource10 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_color_ovulation_dot, composerStartRestartGroup, 0);
                    jColorResource11 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_color_luteal_phase_dot, composerStartRestartGroup, 0);
                    jColorResource12 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_period_indicator_border, composerStartRestartGroup, 0);
                    jColorResource13 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_follicular_phase_indicator_border, composerStartRestartGroup, 0);
                    jColorResource14 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_ovulation_indicator_border, composerStartRestartGroup, 0);
                    jColorResource15 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_luteal_phase_indicator_border, composerStartRestartGroup, 0);
                    jColorResource16 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_today_period_indicator, composerStartRestartGroup, 0);
                    jColorResource17 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_today_follicular_phase_indicator, composerStartRestartGroup, 0);
                    jColorResource18 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_today_ovulation_indicator, composerStartRestartGroup, 0);
                    jColorResource19 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_today_luteal_phase_indicator, composerStartRestartGroup, 0);
                    jColorResource20 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_period_indicator_bg, composerStartRestartGroup, 0);
                    jColorResource21 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_ring_follicular_phase_indicator_bg, composerStartRestartGroup, 0);
                    jColorResource22 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_ring_ovulation_indicator_bg, composerStartRestartGroup, 0);
                    jColorResource23 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_ring_luteal_phase_indicator_bg, composerStartRestartGroup, 0);
                    jColorResource24 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_white_text, composerStartRestartGroup, 0);
                    jColorResource25 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_color_select_day_text, composerStartRestartGroup, 0);
                    jColorResource26 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_period_text, composerStartRestartGroup, 0);
                    jColorResource27 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_ovulation_text, composerStartRestartGroup, 0);
                    jColorResource28 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_follicular_phase_text, composerStartRestartGroup, 0);
                    jColorResource29 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_luteal_phase_text, composerStartRestartGroup, 0);
                    jColorResource30 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_follicular_phase_gap_line, composerStartRestartGroup, 0);
                    jColorResource31 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_follicular_luteal_phase_line, composerStartRestartGroup, 0);
                    density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
                    fMo305toPx0680j_4 = density.mo305toPx0680j_4(Dp.m4370constructorimpl(26));
                    fMo305toPx0680j_42 = density.mo305toPx0680j_4(Dp.m4370constructorimpl(30));
                    fMo305toPx0680j_43 = density.mo305toPx0680j_4(Dp.m4370constructorimpl(15));
                    fMo305toPx0680j_44 = density.mo305toPx0680j_4(Dp.m4370constructorimpl(3));
                    float fMo305toPx0680j_413 = density.mo305toPx0680j_4(Dp.m4370constructorimpl(16));
                    fMo305toPx0680j_45 = density.mo305toPx0680j_4(Dp.m4370constructorimpl(2));
                    fMo305toPx0680j_46 = density.mo305toPx0680j_4(Dp.m4370constructorimpl((float) 0.5d));
                    fMo305toPx0680j_47 = density.mo305toPx0680j_4(Dp.m4370constructorimpl(6));
                    fMo305toPx0680j_48 = density.mo305toPx0680j_4(Dp.m4370constructorimpl(9));
                    fMo305toPx0680j_49 = density.mo305toPx0680j_4(Dp.m4370constructorimpl(8));
                    float f21 = 1;
                    fMo305toPx0680j_410 = density.mo305toPx0680j_4(Dp.m4370constructorimpl(f21));
                    fMo305toPx0680j_411 = density.mo305toPx0680j_4(Dp.m4370constructorimpl(f21));
                    fMo305toPx0680j_412 = density.mo305toPx0680j_4(a);
                    locales = ((Configuration) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalConfiguration())).getLocales();
                    Intrinsics.checkNotNullExpressionValue(locales, "getLocales(...)");
                    locale = locales.get(0);
                    if (Intrinsics.areEqual(locale == null ? locale.getLanguage() : null, "zh") || !Intrinsics.areEqual(ULocale.addLikelySubtags(ULocale.forLocale(locale)).getScript(), "Hans")) {
                        i6 = 0;
                        composerStartRestartGroup.startReplaceGroup(-1878918163);
                        composerStartRestartGroup.endReplaceGroup();
                        str = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1879010264);
                        i6 = 0;
                        String strStringResource = StringResources_androidKt.stringResource(com.heytap.health.base.R$string.lib_base_today_short_text, composerStartRestartGroup, 0);
                        composerStartRestartGroup.endReplaceGroup();
                        str = strStringResource;
                    }
                    painterPainterResource = PainterResources_androidKt.painterResource(R$drawable.menstrual_icon_ovulation_day, composerStartRestartGroup, i6);
                    painterPainterResource2 = PainterResources_androidKt.painterResource(R$drawable.menstrual_icon_ovulation_day_future, composerStartRestartGroup, i6);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    companion = Composer.INSTANCE;
                    if (objRememberedValue != companion.getEmpty()) {
                        f = fMo305toPx0680j_413;
                        MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                        objRememberedValue = mutableStateMutableStateOf$default;
                    } else {
                        f = fMo305toPx0680j_413;
                    }
                    MutableState mutableState5 = (MutableState) objRememberedValue;
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 != companion.getEmpty()) {
                        mutableState = mutableState5;
                        objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(-90.0f), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        mutableState = mutableState5;
                    }
                    mutableState2 = (MutableState) objRememberedValue2;
                    numValueOf = Integer.valueOf(Long.hashCode(cycle.getStartDate()) ^ Long.hashCode(cycle.getEndDate()));
                    zChangedInstance = ((i5 & 7168) != 2048) | composerStartRestartGroup.changedInstance(cycle) | composerStartRestartGroup.changed(fMo305toPx0680j_4) | composerStartRestartGroup.changed(fMo305toPx0680j_412);
                    Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance || objRememberedValue4 == companion.getEmpty()) {
                        f2 = fMo305toPx0680j_43;
                        density2 = density;
                        f3 = fMo305toPx0680j_42;
                        j = jColorResource4;
                        j2 = jColorResource5;
                        j3 = jColorResource7;
                        j4 = jColorResource8;
                        j5 = jColorResource9;
                        j6 = jColorResource10;
                        j7 = jColorResource11;
                        j8 = jColorResource26;
                        f4 = f;
                        str2 = str;
                        j9 = jColorResource16;
                        j10 = jColorResource18;
                        j11 = jColorResource17;
                        j12 = jColorResource19;
                        j13 = jColorResource20;
                        j14 = jColorResource22;
                        j15 = jColorResource21;
                        j16 = jColorResource23;
                        j17 = jColorResource12;
                        j18 = jColorResource14;
                        j19 = jColorResource13;
                        j20 = jColorResource15;
                        j21 = jColorResource27;
                        j22 = jColorResource28;
                        j23 = jColorResource29;
                        j24 = jColorResource30;
                        f5 = fMo305toPx0680j_46;
                        f6 = fMo305toPx0680j_49;
                        f7 = fMo305toPx0680j_410;
                        f8 = fMo305toPx0680j_411;
                        f9 = fMo305toPx0680j_47;
                        painter = painterPainterResource;
                        j25 = jColorResource24;
                        j26 = jColorResource25;
                        localeList = locales;
                        painter2 = painterPainterResource2;
                        z4 = false;
                        z5 = true;
                        f10 = fMo305toPx0680j_44;
                        f11 = fMo305toPx0680j_48;
                        f12 = fMo305toPx0680j_45;
                        j27 = jColorResource3;
                        MutableState mutableState6 = mutableState;
                        j28 = jColorResource31;
                        j29 = jColorResource2;
                        f13 = fMo305toPx0680j_4;
                        j30 = jColorResource;
                        cycle2 = cycle;
                        i7 = i5;
                        num = numValueOf;
                        menstrualRingChartComposeKt$MenstrualRingCanvas$1$1 = new MenstrualRingChartComposeKt$MenstrualRingCanvas$1$1(cycle2, function1, f13, fMo305toPx0680j_412, mutableState2, mutableState6, null);
                        fMo305toPx0680j_412 = fMo305toPx0680j_412;
                        mutableState3 = mutableState2;
                        mutableState4 = mutableState6;
                        composerStartRestartGroup.updateRememberedValue(menstrualRingChartComposeKt$MenstrualRingCanvas$1$1);
                    } else {
                        f2 = fMo305toPx0680j_43;
                        density2 = density;
                        f13 = fMo305toPx0680j_4;
                        menstrualRingChartComposeKt$MenstrualRingCanvas$1$1 = objRememberedValue4;
                        cycle2 = cycle;
                        f3 = fMo305toPx0680j_42;
                        j2 = jColorResource5;
                        j3 = jColorResource7;
                        j4 = jColorResource8;
                        j5 = jColorResource9;
                        j6 = jColorResource10;
                        j7 = jColorResource11;
                        j8 = jColorResource26;
                        f4 = f;
                        str2 = str;
                        j9 = jColorResource16;
                        j10 = jColorResource18;
                        j11 = jColorResource17;
                        j12 = jColorResource19;
                        j13 = jColorResource20;
                        j14 = jColorResource22;
                        j15 = jColorResource21;
                        j16 = jColorResource23;
                        j17 = jColorResource12;
                        j18 = jColorResource14;
                        j19 = jColorResource13;
                        j20 = jColorResource15;
                        j21 = jColorResource27;
                        j22 = jColorResource28;
                        j23 = jColorResource29;
                        j24 = jColorResource30;
                        f5 = fMo305toPx0680j_46;
                        f6 = fMo305toPx0680j_49;
                        f7 = fMo305toPx0680j_410;
                        f8 = fMo305toPx0680j_411;
                        f9 = fMo305toPx0680j_47;
                        painter = painterPainterResource;
                        j25 = jColorResource24;
                        j26 = jColorResource25;
                        mutableState4 = mutableState;
                        localeList = locales;
                        painter2 = painterPainterResource2;
                        z5 = true;
                        z4 = false;
                        mutableState3 = mutableState2;
                        f10 = fMo305toPx0680j_44;
                        f11 = fMo305toPx0680j_48;
                        f12 = fMo305toPx0680j_45;
                        j28 = jColorResource31;
                        j = jColorResource4;
                        j27 = jColorResource3;
                        j29 = jColorResource2;
                        j30 = jColorResource;
                        i7 = i5;
                        num = numValueOf;
                    }
                    modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifier3, num, (Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object>) menstrualRingChartComposeKt$MenstrualRingCanvas$1$1);
                    f14 = f5;
                    f15 = f9;
                    boolean zChanged2 = composerStartRestartGroup.changed(f13) | composerStartRestartGroup.changed(fMo305toPx0680j_412) | composerStartRestartGroup.changed(f2) | composerStartRestartGroup.changedInstance(cycle2) | composerStartRestartGroup.changed(j) | composerStartRestartGroup.changed(j28) | composerStartRestartGroup.changed(f14) | composerStartRestartGroup.changed(f15) | composerStartRestartGroup.changed(jColorResource6);
                    f16 = f3;
                    j31 = j24;
                    boolean zChanged3 = zChanged2 | composerStartRestartGroup.changed(f16) | composerStartRestartGroup.changed(j27) | composerStartRestartGroup.changed(j29) | composerStartRestartGroup.changed(j31);
                    j32 = j30;
                    f17 = f11;
                    boolean zChanged4 = composerStartRestartGroup.changed(f6) | zChanged3 | composerStartRestartGroup.changed(j32) | composerStartRestartGroup.changed(f17);
                    painter3 = painter2;
                    j33 = j4;
                    boolean zChangedInstance2 = zChanged4 | composerStartRestartGroup.changedInstance(painter3) | composerStartRestartGroup.changedInstance(painter) | composerStartRestartGroup.changed(j3) | composerStartRestartGroup.changed(j33);
                    j34 = j6;
                    boolean zChanged5 = zChangedInstance2 | composerStartRestartGroup.changed(j34);
                    j35 = j5;
                    boolean zChanged6 = zChanged5 | composerStartRestartGroup.changed(j35);
                    j36 = j7;
                    boolean zChanged7 = zChanged6 | composerStartRestartGroup.changed(j36);
                    j37 = j2;
                    boolean zChanged8 = zChanged7 | composerStartRestartGroup.changed(j37) | composerStartRestartGroup.changed(f10);
                    f18 = f8;
                    boolean zChanged9 = zChanged8 | composerStartRestartGroup.changed(f18);
                    f19 = f7;
                    boolean zChanged10 = zChanged9 | composerStartRestartGroup.changed(f19);
                    localeList2 = localeList;
                    boolean zChangedInstance3 = zChanged10 | composerStartRestartGroup.changedInstance(localeList2);
                    j38 = j8;
                    boolean zChanged11 = zChangedInstance3 | composerStartRestartGroup.changed(j38);
                    j39 = j22;
                    boolean zChanged12 = zChanged11 | composerStartRestartGroup.changed(j39) | composerStartRestartGroup.changed(j21);
                    j40 = j23;
                    boolean zChanged13 = zChanged12 | composerStartRestartGroup.changed(j40) | composerStartRestartGroup.changed(str2) | composerStartRestartGroup.changedInstance(localDate);
                    if ((i7 & 896) != 256) {
                        z5 = z4;
                    }
                    j41 = j9;
                    boolean zChanged14 = zChanged13 | z5 | composerStartRestartGroup.changed(density2) | composerStartRestartGroup.changed(j41);
                    j42 = j10;
                    boolean zChanged15 = zChanged14 | composerStartRestartGroup.changed(j42);
                    j43 = j11;
                    boolean zChanged16 = zChanged15 | composerStartRestartGroup.changed(j43);
                    j44 = j12;
                    boolean zChanged17 = zChanged16 | composerStartRestartGroup.changed(j44);
                    j45 = j13;
                    boolean zChanged18 = zChanged17 | composerStartRestartGroup.changed(j45);
                    j46 = j14;
                    boolean zChanged19 = zChanged18 | composerStartRestartGroup.changed(j46);
                    j47 = j15;
                    boolean zChanged20 = zChanged19 | composerStartRestartGroup.changed(j47);
                    j48 = j16;
                    boolean zChanged21 = zChanged20 | composerStartRestartGroup.changed(j48);
                    j49 = j17;
                    boolean zChanged22 = zChanged21 | composerStartRestartGroup.changed(j49);
                    j50 = j18;
                    boolean zChanged23 = zChanged22 | composerStartRestartGroup.changed(j50);
                    j51 = j19;
                    boolean zChanged24 = zChanged23 | composerStartRestartGroup.changed(j51);
                    j52 = j20;
                    boolean zChanged25 = zChanged24 | composerStartRestartGroup.changed(j52);
                    f20 = f4;
                    boolean zChanged26 = zChanged25 | composerStartRestartGroup.changed(f20) | composerStartRestartGroup.changed(f12);
                    j53 = j25;
                    boolean zChanged27 = zChanged26 | composerStartRestartGroup.changed(j53);
                    j54 = j26;
                    zChanged = zChanged27 | composerStartRestartGroup.changed(j54);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged || objRememberedValue3 == companion.getEmpty()) {
                        final long j55 = j;
                        final float f22 = 5.0f;
                        final Density density3 = density2;
                        modifier4 = modifierPointerInput;
                        final float f23 = f13;
                        modifier5 = modifier3;
                        final float f24 = f2;
                        final long j56 = j29;
                        final float f25 = f6;
                        final Painter painter4 = painter;
                        final String str3 = str2;
                        final long j57 = j3;
                        final long j58 = j28;
                        final long j59 = j27;
                        final long j60 = j21;
                        objRememberedValue3 = new Function1() { // from class: com.oplus.aiunit.vision.g0c
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return MenstrualRingChartComposeKt.p(f23, fMo305toPx0680j_412, f24, cycle, j55, jColorResource6, f22, f16, j59, j56, j32, j57, j33, j34, j35, j36, j37, f10, f18, f19, j38, j39, j60, j40, str3, localDate, z3, density3, j41, j42, j43, j44, j45, j46, j47, j48, j49, j50, j51, j52, f20, f12, j58, f14, f15, j31, f17, f25, painter3, painter4, localeList2, mutableState4, mutableState3, j53, j54, (DrawScope) obj);
                            }
                        };
                        composer2 = composerStartRestartGroup;
                        composer2.updateRememberedValue(objRememberedValue3);
                    } else {
                        modifier4 = modifierPointerInput;
                        composer2 = composerStartRestartGroup;
                        modifier5 = modifier3;
                    }
                    CanvasKt.Canvas(modifier4, (Function1) objRememberedValue3, composer2, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z6 = z3;
                    modifier6 = modifier5;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.h0c
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return MenstrualRingChartComposeKt.r(cycle, localDate, z6, function1, modifier6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i3 |= 24576;
            modifier2 = modifier;
            i5 = i3;
            if ((i5 & 9363) == 9362) {
                if (i8 == 0) {
                }
                if (i4 == 0) {
                }
                if (ComposerKt.isTraceInProgress()) {
                }
                jColorResource = ColorResources_androidKt.colorResource(R$color.menstrual_ff688e, composerStartRestartGroup, 0);
                jColorResource2 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_follicular_phase_bg, composerStartRestartGroup, 0);
                jColorResource3 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_cycle_ovulation_bg, composerStartRestartGroup, 0);
                jColorResource4 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_luteal_phase_bg, composerStartRestartGroup, 0);
                jColorResource5 = ColorResources_androidKt.colorResource(R$color.menstrual_EAEAEA, composerStartRestartGroup, 0);
                jColorResource6 = ColorResources_androidKt.colorResource(R$color.menstrual_common_bg, composerStartRestartGroup, 0);
                jColorResource7 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_color_future_day, composerStartRestartGroup, 0);
                jColorResource8 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_color_period_dot, composerStartRestartGroup, 0);
                jColorResource9 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_color_follicular_phase_dot, composerStartRestartGroup, 0);
                jColorResource10 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_color_ovulation_dot, composerStartRestartGroup, 0);
                jColorResource11 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_color_luteal_phase_dot, composerStartRestartGroup, 0);
                jColorResource12 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_period_indicator_border, composerStartRestartGroup, 0);
                jColorResource13 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_follicular_phase_indicator_border, composerStartRestartGroup, 0);
                jColorResource14 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_ovulation_indicator_border, composerStartRestartGroup, 0);
                jColorResource15 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_luteal_phase_indicator_border, composerStartRestartGroup, 0);
                jColorResource16 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_today_period_indicator, composerStartRestartGroup, 0);
                jColorResource17 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_today_follicular_phase_indicator, composerStartRestartGroup, 0);
                jColorResource18 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_today_ovulation_indicator, composerStartRestartGroup, 0);
                jColorResource19 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_today_luteal_phase_indicator, composerStartRestartGroup, 0);
                jColorResource20 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_period_indicator_bg, composerStartRestartGroup, 0);
                jColorResource21 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_ring_follicular_phase_indicator_bg, composerStartRestartGroup, 0);
                jColorResource22 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_ring_ovulation_indicator_bg, composerStartRestartGroup, 0);
                jColorResource23 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_ring_luteal_phase_indicator_bg, composerStartRestartGroup, 0);
                jColorResource24 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_white_text, composerStartRestartGroup, 0);
                jColorResource25 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_color_select_day_text, composerStartRestartGroup, 0);
                jColorResource26 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_period_text, composerStartRestartGroup, 0);
                jColorResource27 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_ovulation_text, composerStartRestartGroup, 0);
                jColorResource28 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_follicular_phase_text, composerStartRestartGroup, 0);
                jColorResource29 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_luteal_phase_text, composerStartRestartGroup, 0);
                jColorResource30 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_follicular_phase_gap_line, composerStartRestartGroup, 0);
                jColorResource31 = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_follicular_luteal_phase_line, composerStartRestartGroup, 0);
                density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
                fMo305toPx0680j_4 = density.mo305toPx0680j_4(Dp.m4370constructorimpl(26));
                fMo305toPx0680j_42 = density.mo305toPx0680j_4(Dp.m4370constructorimpl(30));
                fMo305toPx0680j_43 = density.mo305toPx0680j_4(Dp.m4370constructorimpl(15));
                fMo305toPx0680j_44 = density.mo305toPx0680j_4(Dp.m4370constructorimpl(3));
                float fMo305toPx0680j_4132 = density.mo305toPx0680j_4(Dp.m4370constructorimpl(16));
                fMo305toPx0680j_45 = density.mo305toPx0680j_4(Dp.m4370constructorimpl(2));
                fMo305toPx0680j_46 = density.mo305toPx0680j_4(Dp.m4370constructorimpl((float) 0.5d));
                fMo305toPx0680j_47 = density.mo305toPx0680j_4(Dp.m4370constructorimpl(6));
                fMo305toPx0680j_48 = density.mo305toPx0680j_4(Dp.m4370constructorimpl(9));
                fMo305toPx0680j_49 = density.mo305toPx0680j_4(Dp.m4370constructorimpl(8));
                float f212 = 1;
                fMo305toPx0680j_410 = density.mo305toPx0680j_4(Dp.m4370constructorimpl(f212));
                fMo305toPx0680j_411 = density.mo305toPx0680j_4(Dp.m4370constructorimpl(f212));
                fMo305toPx0680j_412 = density.mo305toPx0680j_4(a);
                locales = ((Configuration) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalConfiguration())).getLocales();
                Intrinsics.checkNotNullExpressionValue(locales, "getLocales(...)");
                locale = locales.get(0);
                if (Intrinsics.areEqual(locale == null ? locale.getLanguage() : null, "zh")) {
                    i6 = 0;
                    composerStartRestartGroup.startReplaceGroup(-1878918163);
                    composerStartRestartGroup.endReplaceGroup();
                    str = null;
                    painterPainterResource = PainterResources_androidKt.painterResource(R$drawable.menstrual_icon_ovulation_day, composerStartRestartGroup, i6);
                    painterPainterResource2 = PainterResources_androidKt.painterResource(R$drawable.menstrual_icon_ovulation_day_future, composerStartRestartGroup, i6);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    companion = Composer.INSTANCE;
                    if (objRememberedValue != companion.getEmpty()) {
                    }
                    MutableState mutableState52 = (MutableState) objRememberedValue;
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 != companion.getEmpty()) {
                    }
                    mutableState2 = (MutableState) objRememberedValue2;
                    numValueOf = Integer.valueOf(Long.hashCode(cycle.getStartDate()) ^ Long.hashCode(cycle.getEndDate()));
                    zChangedInstance = ((i5 & 7168) != 2048) | composerStartRestartGroup.changedInstance(cycle) | composerStartRestartGroup.changed(fMo305toPx0680j_4) | composerStartRestartGroup.changed(fMo305toPx0680j_412);
                    Object objRememberedValue42 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance) {
                        f2 = fMo305toPx0680j_43;
                        density2 = density;
                        f3 = fMo305toPx0680j_42;
                        j = jColorResource4;
                        j2 = jColorResource5;
                        j3 = jColorResource7;
                        j4 = jColorResource8;
                        j5 = jColorResource9;
                        j6 = jColorResource10;
                        j7 = jColorResource11;
                        j8 = jColorResource26;
                        f4 = f;
                        str2 = str;
                        j9 = jColorResource16;
                        j10 = jColorResource18;
                        j11 = jColorResource17;
                        j12 = jColorResource19;
                        j13 = jColorResource20;
                        j14 = jColorResource22;
                        j15 = jColorResource21;
                        j16 = jColorResource23;
                        j17 = jColorResource12;
                        j18 = jColorResource14;
                        j19 = jColorResource13;
                        j20 = jColorResource15;
                        j21 = jColorResource27;
                        j22 = jColorResource28;
                        j23 = jColorResource29;
                        j24 = jColorResource30;
                        f5 = fMo305toPx0680j_46;
                        f6 = fMo305toPx0680j_49;
                        f7 = fMo305toPx0680j_410;
                        f8 = fMo305toPx0680j_411;
                        f9 = fMo305toPx0680j_47;
                        painter = painterPainterResource;
                        j25 = jColorResource24;
                        j26 = jColorResource25;
                        localeList = locales;
                        painter2 = painterPainterResource2;
                        z4 = false;
                        z5 = true;
                        f10 = fMo305toPx0680j_44;
                        f11 = fMo305toPx0680j_48;
                        f12 = fMo305toPx0680j_45;
                        j27 = jColorResource3;
                        MutableState mutableState62 = mutableState;
                        j28 = jColorResource31;
                        j29 = jColorResource2;
                        f13 = fMo305toPx0680j_4;
                        j30 = jColorResource;
                        cycle2 = cycle;
                        i7 = i5;
                        num = numValueOf;
                        menstrualRingChartComposeKt$MenstrualRingCanvas$1$1 = new MenstrualRingChartComposeKt$MenstrualRingCanvas$1$1(cycle2, function1, f13, fMo305toPx0680j_412, mutableState2, mutableState62, null);
                        fMo305toPx0680j_412 = fMo305toPx0680j_412;
                        mutableState3 = mutableState2;
                        mutableState4 = mutableState62;
                        composerStartRestartGroup.updateRememberedValue(menstrualRingChartComposeKt$MenstrualRingCanvas$1$1);
                        modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifier3, num, (Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object>) menstrualRingChartComposeKt$MenstrualRingCanvas$1$1);
                        f14 = f5;
                        f15 = f9;
                        boolean zChanged28 = composerStartRestartGroup.changed(f13) | composerStartRestartGroup.changed(fMo305toPx0680j_412) | composerStartRestartGroup.changed(f2) | composerStartRestartGroup.changedInstance(cycle2) | composerStartRestartGroup.changed(j) | composerStartRestartGroup.changed(j28) | composerStartRestartGroup.changed(f14) | composerStartRestartGroup.changed(f15) | composerStartRestartGroup.changed(jColorResource6);
                        f16 = f3;
                        j31 = j24;
                        boolean zChanged32 = zChanged28 | composerStartRestartGroup.changed(f16) | composerStartRestartGroup.changed(j27) | composerStartRestartGroup.changed(j29) | composerStartRestartGroup.changed(j31);
                        j32 = j30;
                        f17 = f11;
                        boolean zChanged42 = composerStartRestartGroup.changed(f6) | zChanged32 | composerStartRestartGroup.changed(j32) | composerStartRestartGroup.changed(f17);
                        painter3 = painter2;
                        j33 = j4;
                        boolean zChangedInstance22 = zChanged42 | composerStartRestartGroup.changedInstance(painter3) | composerStartRestartGroup.changedInstance(painter) | composerStartRestartGroup.changed(j3) | composerStartRestartGroup.changed(j33);
                        j34 = j6;
                        boolean zChanged52 = zChangedInstance22 | composerStartRestartGroup.changed(j34);
                        j35 = j5;
                        boolean zChanged62 = zChanged52 | composerStartRestartGroup.changed(j35);
                        j36 = j7;
                        boolean zChanged72 = zChanged62 | composerStartRestartGroup.changed(j36);
                        j37 = j2;
                        boolean zChanged82 = zChanged72 | composerStartRestartGroup.changed(j37) | composerStartRestartGroup.changed(f10);
                        f18 = f8;
                        boolean zChanged92 = zChanged82 | composerStartRestartGroup.changed(f18);
                        f19 = f7;
                        boolean zChanged102 = zChanged92 | composerStartRestartGroup.changed(f19);
                        localeList2 = localeList;
                        boolean zChangedInstance32 = zChanged102 | composerStartRestartGroup.changedInstance(localeList2);
                        j38 = j8;
                        boolean zChanged112 = zChangedInstance32 | composerStartRestartGroup.changed(j38);
                        j39 = j22;
                        boolean zChanged122 = zChanged112 | composerStartRestartGroup.changed(j39) | composerStartRestartGroup.changed(j21);
                        j40 = j23;
                        boolean zChanged132 = zChanged122 | composerStartRestartGroup.changed(j40) | composerStartRestartGroup.changed(str2) | composerStartRestartGroup.changedInstance(localDate);
                        if ((i7 & 896) != 256) {
                        }
                        j41 = j9;
                        boolean zChanged142 = zChanged132 | z5 | composerStartRestartGroup.changed(density2) | composerStartRestartGroup.changed(j41);
                        j42 = j10;
                        boolean zChanged152 = zChanged142 | composerStartRestartGroup.changed(j42);
                        j43 = j11;
                        boolean zChanged162 = zChanged152 | composerStartRestartGroup.changed(j43);
                        j44 = j12;
                        boolean zChanged172 = zChanged162 | composerStartRestartGroup.changed(j44);
                        j45 = j13;
                        boolean zChanged182 = zChanged172 | composerStartRestartGroup.changed(j45);
                        j46 = j14;
                        boolean zChanged192 = zChanged182 | composerStartRestartGroup.changed(j46);
                        j47 = j15;
                        boolean zChanged202 = zChanged192 | composerStartRestartGroup.changed(j47);
                        j48 = j16;
                        boolean zChanged212 = zChanged202 | composerStartRestartGroup.changed(j48);
                        j49 = j17;
                        boolean zChanged222 = zChanged212 | composerStartRestartGroup.changed(j49);
                        j50 = j18;
                        boolean zChanged232 = zChanged222 | composerStartRestartGroup.changed(j50);
                        j51 = j19;
                        boolean zChanged242 = zChanged232 | composerStartRestartGroup.changed(j51);
                        j52 = j20;
                        boolean zChanged252 = zChanged242 | composerStartRestartGroup.changed(j52);
                        f20 = f4;
                        boolean zChanged262 = zChanged252 | composerStartRestartGroup.changed(f20) | composerStartRestartGroup.changed(f12);
                        j53 = j25;
                        boolean zChanged272 = zChanged262 | composerStartRestartGroup.changed(j53);
                        j54 = j26;
                        zChanged = zChanged272 | composerStartRestartGroup.changed(j54);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (zChanged) {
                            final long j552 = j;
                            final float f222 = 5.0f;
                            final Density density32 = density2;
                            modifier4 = modifierPointerInput;
                            final float f232 = f13;
                            modifier5 = modifier3;
                            final float f242 = f2;
                            final long j562 = j29;
                            final float f252 = f6;
                            final Painter painter42 = painter;
                            final String str32 = str2;
                            final long j572 = j3;
                            final long j582 = j28;
                            final long j592 = j27;
                            final long j602 = j21;
                            objRememberedValue3 = new Function1() { // from class: com.oplus.aiunit.vision.g0c
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return MenstrualRingChartComposeKt.p(f232, fMo305toPx0680j_412, f242, cycle, j552, jColorResource6, f222, f16, j592, j562, j32, j572, j33, j34, j35, j36, j37, f10, f18, f19, j38, j39, j602, j40, str32, localDate, z3, density32, j41, j42, j43, j44, j45, j46, j47, j48, j49, j50, j51, j52, f20, f12, j582, f14, f15, j31, f17, f252, painter3, painter42, localeList2, mutableState4, mutableState3, j53, j54, (DrawScope) obj);
                                }
                            };
                            composer2 = composerStartRestartGroup;
                            composer2.updateRememberedValue(objRememberedValue3);
                            CanvasKt.Canvas(modifier4, (Function1) objRememberedValue3, composer2, 0);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            z6 = z3;
                            modifier6 = modifier5;
                        }
                    }
                }
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
            }
        }
        z2 = z;
        if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
        }
        i4 = i2 & 16;
        if (i4 != 0) {
        }
        modifier2 = modifier;
        i5 = i3;
        if ((i5 & 9363) == 9362) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
        }
    }

    public static final boolean l(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    public static final void m(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    public static final float n(MutableState<Float> mutableState) {
        return mutableState.getValue().floatValue();
    }

    public static final void o(MutableState<Float> mutableState, float f) {
        mutableState.setValue(Float.valueOf(f));
    }

    /* JADX WARN: Removed duplicated region for block: B:226:0x09bf  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x09cf  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x09d5  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x09d8  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x09e3  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x09f9  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0aa9  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0aea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit p(float f, float f2, float f3, Cycle cycle, long j, long j2, float f4, float f5, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, float f6, float f7, float f8, long j12, long j13, long j14, long j15, String str, LocalDate localDate, boolean z, Density density, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, float f9, float f10, long j28, float f11, float f12, long j29, float f13, float f14, Painter painter, Painter painter2, android.os.LocaleList localeList, MutableState mutableState, MutableState mutableState2, long j30, long j31, DrawScope Canvas) {
        int i;
        int i2;
        float f15;
        String str2;
        List<PhaseSegment> list;
        long j32;
        int i3;
        int i4;
        long j33;
        String string;
        Pair pair;
        int i5;
        Long ovulationDay;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float fM1887getWidthimpl = Size.m1887getWidthimpl(Canvas.mo2602getSizeNHjbRc());
        float fM1884getHeightimpl = Size.m1884getHeightimpl(Canvas.mo2602getSizeNHjbRc());
        float f16 = fM1887getWidthimpl / 2.0f;
        float f17 = fM1884getHeightimpl / 2.0f;
        float f18 = f / 2.0f;
        float fMin = ((Math.min(fM1887getWidthimpl, fM1884getHeightimpl) / 2.0f) - f18) - f2;
        float f19 = fMin - f18;
        float f20 = f19 - f3;
        Period period = (Period) CollectionsKt.firstOrNull(CollectionsKt.sortedWith(cycle.e(), new a()));
        if (period == null) {
            return Unit.INSTANCE;
        }
        zzd ovulation = cycle.getOvulation();
        LocalDate localDateT = z45.t(period.getStartDate());
        int iD = z45.d(localDateT, z45.t(cycle.getEndDate()));
        float f21 = 360.0f / iD;
        LocalDate localDateT2 = (ovulation == null || (ovulationDay = ovulation.getOvulationDay()) == null) ? null : z45.t(ovulationDay.longValue());
        List<PhaseSegment> listW = w(cycle);
        ArrayList arrayList = new ArrayList();
        Iterator<PhaseSegment> it = listW.iterator();
        float f22 = -90.0f;
        while (it.hasNext()) {
            float days = r15.getDays() * f21;
            arrayList.add(new SegmentWithAngle(it.next(), f22, days));
            f22 += days;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((SegmentWithAngle) obj).getSegment().getType() == PhaseType.LUTEAL) {
                arrayList2.add(obj);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (true) {
            i = 2;
            if (!it2.hasNext()) {
                break;
            }
            SegmentWithAngle segmentWithAngle = (SegmentWithAngle) it2.next();
            float f23 = fM1884getHeightimpl;
            LocalDate localDate2 = localDateT;
            float f24 = 2 * fMin;
            LocalDate localDate3 = localDateT2;
            float f25 = f18;
            int i6 = iD;
            float f26 = fM1887getWidthimpl;
            List<PhaseSegment> list2 = listW;
            float f27 = f16;
            float f28 = f17;
            ArrayList arrayList3 = arrayList;
            DrawScope.m2582drawArcyD3GUKo$default(Canvas, j, segmentWithAngle.getSegStartAngle(), segmentWithAngle.getSweepAngle(), false, OffsetKt.Offset(f16 - fMin, f17 - fMin), androidx.compose.ui.geometry.SizeKt.Size(f24, f24), 0.0f, new Stroke(f, 0.0f, StrokeCap.INSTANCE.m2411getRoundKaPHkGw(), 0, null, 26, null), null, 0, 832, null);
            Path path = new Path();
            float f29 = fMin + f25;
            path.addArc(f27 - f29, f28 - f29, f27 + f29, f28 + f29, segmentWithAngle.getSegStartAngle(), segmentWithAngle.getSweepAngle());
            path.lineTo(f27, f28);
            path.close();
            Path path2 = new Path();
            path2.addArc(f27 - f19, f28 - f19, f27 + f19, f28 + f19, segmentWithAngle.getSegStartAngle(), segmentWithAngle.getSweepAngle());
            path2.lineTo(f27, f28);
            path2.close();
            path.op(path2, Path.Op.DIFFERENCE);
            androidx.compose.ui.graphics.Path pathAsComposePath = AndroidPath_androidKt.asComposePath(path);
            int iM2048getIntersectrtfAjoo = ClipOp.INSTANCE.m2048getIntersectrtfAjoo();
            DrawContext drawContext = Canvas.getDrawContext();
            long jMo2527getSizeNHjbRc = drawContext.mo2527getSizeNHjbRc();
            drawContext.getCanvas().save();
            drawContext.getTransform().mo2529clipPathmtrdDE(pathAsComposePath, iM2048getIntersectrtfAjoo);
            float f30 = 0.0f;
            while (f30 <= f23 + 390.0f) {
                float f31 = f26;
                DrawScope.m2589drawLineNGM6Ib0$default(Canvas, j28, OffsetKt.Offset(0.0f, f30 - 390.0f), OffsetKt.Offset(f31, f30), f11, 0, null, 0.0f, null, 0, 496, null);
                f30 += f12;
                drawContext = drawContext;
                jMo2527getSizeNHjbRc = jMo2527getSizeNHjbRc;
                f26 = f31;
                f27 = f27;
                f28 = f28;
                i6 = i6;
            }
            f17 = f28;
            DrawContext drawContext2 = drawContext;
            drawContext2.getCanvas().restore();
            drawContext2.mo2528setSizeuvyYCjk(jMo2527getSizeNHjbRc);
            f18 = f25;
            fM1887getWidthimpl = f26;
            fM1884getHeightimpl = f23;
            arrayList = arrayList3;
            localDateT = localDate2;
            iD = i6;
            localDateT2 = localDate3;
            listW = list2;
            f16 = f27;
        }
        float f32 = fM1887getWidthimpl;
        float f33 = fM1884getHeightimpl;
        LocalDate localDate4 = localDateT;
        float f34 = f18;
        LocalDate localDate5 = localDateT2;
        int i7 = iD;
        List<PhaseSegment> list3 = listW;
        float f35 = f16;
        ArrayList<SegmentWithAngle> arrayList4 = arrayList;
        ArrayList arrayList5 = new ArrayList();
        for (Object obj2 : arrayList4) {
            if (((SegmentWithAngle) obj2).getSegment().getType() == PhaseType.OVULATION) {
                arrayList5.add(obj2);
            }
        }
        Iterator it3 = arrayList5.iterator();
        while (it3.hasNext()) {
            SegmentWithAngle segmentWithAngle2 = (SegmentWithAngle) it3.next();
            float segStartAngle = segmentWithAngle2.getSegStartAngle();
            float sweepAngle = segmentWithAngle2.getSweepAngle() - f4;
            float f36 = f35 - fMin;
            float f37 = f17 - fMin;
            long jOffset = OffsetKt.Offset(f36, f37);
            float f38 = i * fMin;
            long jSize = androidx.compose.ui.geometry.SizeKt.Size(f38, f38);
            StrokeCap.Companion companion = StrokeCap.INSTANCE;
            DrawScope.m2582drawArcyD3GUKo$default(Canvas, j2, segStartAngle, sweepAngle, false, jOffset, jSize, 0.0f, new Stroke(f5, 0.0f, companion.m2411getRoundKaPHkGw(), 0, null, 26, null), null, 0, 832, null);
            DrawScope.m2582drawArcyD3GUKo$default(Canvas, j3, segmentWithAngle2.getSegStartAngle(), segmentWithAngle2.getSweepAngle() - f4, false, OffsetKt.Offset(f36, f37), androidx.compose.ui.geometry.SizeKt.Size(f38, f38), 0.0f, new Stroke(f, 0.0f, companion.m2411getRoundKaPHkGw(), 0, null, 26, null), null, 0, 832, null);
            it3 = it3;
            f32 = f32;
            i = 2;
        }
        float f39 = f32;
        ArrayList arrayList6 = new ArrayList();
        for (Object obj3 : arrayList4) {
            if (((SegmentWithAngle) obj3).getSegment().getType() == PhaseType.FOLLICULAR) {
                arrayList6.add(obj3);
            }
        }
        Iterator it4 = arrayList6.iterator();
        while (it4.hasNext()) {
            SegmentWithAngle segmentWithAngle3 = (SegmentWithAngle) it4.next();
            float segStartAngle2 = segmentWithAngle3.getSegStartAngle();
            float sweepAngle2 = segmentWithAngle3.getSweepAngle();
            float f40 = f35 - fMin;
            float f41 = f17 - fMin;
            long jOffset2 = OffsetKt.Offset(f40, f41);
            float f42 = 2 * fMin;
            long jSize2 = androidx.compose.ui.geometry.SizeKt.Size(f42, f42);
            StrokeCap.Companion companion2 = StrokeCap.INSTANCE;
            Iterator it5 = it4;
            DrawScope.m2582drawArcyD3GUKo$default(Canvas, j2, segStartAngle2, sweepAngle2, false, jOffset2, jSize2, 0.0f, new Stroke(f5, 0.0f, companion2.m2411getRoundKaPHkGw(), 0, null, 26, null), null, 0, 832, null);
            DrawScope.m2582drawArcyD3GUKo$default(Canvas, j4, segmentWithAngle3.getSegStartAngle(), segmentWithAngle3.getSweepAngle(), false, OffsetKt.Offset(f40, f41), androidx.compose.ui.geometry.SizeKt.Size(f42, f42), 0.0f, new Stroke(f, 0.0f, companion2.m2411getRoundKaPHkGw(), 0, null, 26, null), null, 0, 832, null);
            Path path3 = new Path();
            float f43 = fMin + f34;
            path3.addArc(f35 - f43, f17 - f43, f35 + f43, f17 + f43, segmentWithAngle3.getSegStartAngle(), segmentWithAngle3.getSweepAngle());
            float f44 = f35;
            float f45 = f17;
            path3.lineTo(f44, f45);
            path3.close();
            Path path4 = new Path();
            path4.addArc(f44 - f19, f45 - f19, f44 + f19, f45 + f19, segmentWithAngle3.getSegStartAngle(), segmentWithAngle3.getSweepAngle());
            path4.lineTo(f44, f45);
            path4.close();
            path3.op(path4, Path.Op.DIFFERENCE);
            Path path5 = new Path();
            double radians = Math.toRadians(segmentWithAngle3.getSegStartAngle() + segmentWithAngle3.getSweepAngle());
            path5.addCircle((((float) Math.cos(radians)) * fMin) + f44, (((float) Math.sin(radians)) * fMin) + f45, f34 + 0.5f, Path.Direction.CW);
            path5.close();
            path3.op(path5, Path.Op.UNION);
            androidx.compose.ui.graphics.Path pathAsComposePath2 = AndroidPath_androidKt.asComposePath(path3);
            int iM2048getIntersectrtfAjoo2 = ClipOp.INSTANCE.m2048getIntersectrtfAjoo();
            DrawContext drawContext3 = Canvas.getDrawContext();
            long jMo2527getSizeNHjbRc2 = drawContext3.mo2527getSizeNHjbRc();
            drawContext3.getCanvas().save();
            drawContext3.getTransform().mo2529clipPathmtrdDE(pathAsComposePath2, iM2048getIntersectrtfAjoo2);
            float f46 = 0.0f;
            while (f46 <= f33 + 390.0f) {
                DrawScope.m2589drawLineNGM6Ib0$default(Canvas, j29, OffsetKt.Offset(0.0f, f46 - 390.0f), OffsetKt.Offset(f39, f46), f11, 0, null, 0.0f, null, 0, 496, null);
                f46 += f12;
                drawContext3 = drawContext3;
                jMo2527getSizeNHjbRc2 = jMo2527getSizeNHjbRc2;
                f44 = f44;
                f45 = f45;
            }
            f17 = f45;
            f35 = f44;
            DrawContext drawContext4 = drawContext3;
            drawContext4.getCanvas().restore();
            drawContext4.mo2528setSizeuvyYCjk(jMo2527getSizeNHjbRc2);
            it4 = it5;
        }
        ArrayList arrayList7 = new ArrayList();
        for (Object obj4 : arrayList4) {
            if (((SegmentWithAngle) obj4).getSegment().getType() == PhaseType.PERIOD) {
                arrayList7.add(obj4);
            }
        }
        for (Iterator it6 = arrayList7.iterator(); it6.hasNext(); it6 = it6) {
            SegmentWithAngle segmentWithAngle4 = (SegmentWithAngle) it6.next();
            float segStartAngle3 = segmentWithAngle4.getSegStartAngle();
            float sweepAngle3 = segmentWithAngle4.getSweepAngle() - f4;
            float f47 = f35 - fMin;
            float f48 = f17 - fMin;
            long jOffset3 = OffsetKt.Offset(f47, f48);
            float f49 = 2 * fMin;
            long jSize3 = androidx.compose.ui.geometry.SizeKt.Size(f49, f49);
            StrokeCap.Companion companion3 = StrokeCap.INSTANCE;
            DrawScope.m2582drawArcyD3GUKo$default(Canvas, j2, segStartAngle3, sweepAngle3, false, jOffset3, jSize3, 0.0f, new Stroke(f5, 0.0f, companion3.m2411getRoundKaPHkGw(), 0, null, 26, null), null, 0, 832, null);
            DrawScope.m2582drawArcyD3GUKo$default(Canvas, j5, segmentWithAngle4.getSegStartAngle(), segmentWithAngle4.getSweepAngle() - f4, false, OffsetKt.Offset(f47, f48), androidx.compose.ui.geometry.SizeKt.Size(f49, f49), 0.0f, new Stroke(f, 0.0f, companion3.m2411getRoundKaPHkGw(), 0, null, 26, null), null, 0, 832, null);
        }
        int i8 = 0;
        while (true) {
            i2 = i7;
            if (i8 >= i2) {
                break;
            }
            LocalDate localDate6 = localDate4;
            LocalDate localDatePlusDays = localDate6.plusDays(i8);
            double radians2 = Math.toRadians((-90.0f) + ((i8 + 0.5f) * f21));
            float fCos = f35 + (((float) Math.cos(radians2)) * f20);
            float fSin = f17 + (((float) Math.sin(radians2)) * f20);
            LocalDate localDateNow = LocalDate.now();
            LocalDate localDate7 = localDate5;
            boolean z2 = localDate7 != null && localDatePlusDays.isEqual(localDate7);
            boolean zIsAfter = localDatePlusDays.isAfter(localDateNow);
            if (z2) {
                DrawContext drawContext5 = Canvas.getDrawContext();
                long jMo2527getSizeNHjbRc3 = drawContext5.mo2527getSizeNHjbRc();
                drawContext5.getCanvas().save();
                drawContext5.getTransform().translate(fCos - (f13 / 2.0f), fSin - (f14 / 2.0f));
                Painter.m2677drawx_KDEd0$default(zIsAfter ? painter : painter2, Canvas, androidx.compose.ui.geometry.SizeKt.Size(f13, f14), 0.0f, null, 6, null);
                Unit unit = Unit.INSTANCE;
                drawContext5.getCanvas().restore();
                drawContext5.mo2528setSizeuvyYCjk(jMo2527getSizeNHjbRc3);
                i5 = i8;
                i7 = i2;
                localDate5 = localDate7;
                localDate4 = localDate6;
            } else {
                Intrinsics.checkNotNull(localDatePlusDays);
                List<PhaseSegment> list4 = list3;
                PhaseSegment phaseSegmentX = x(list4, localDatePlusDays);
                list3 = list4;
                long j34 = zIsAfter ? j6 : (phaseSegmentX != null ? phaseSegmentX.getType() : null) == PhaseType.PERIOD ? j7 : (phaseSegmentX != null ? phaseSegmentX.getType() : null) == PhaseType.OVULATION ? j8 : (phaseSegmentX != null ? phaseSegmentX.getType() : null) == PhaseType.FOLLICULAR ? j9 : (phaseSegmentX != null ? phaseSegmentX.getType() : null) == PhaseType.LUTEAL ? j10 : j11;
                localDate5 = localDate7;
                i7 = i2;
                localDate4 = localDate6;
                i5 = i8;
                DrawScope.m2584drawCircleVaOC9Bg$default(Canvas, j34, f6, OffsetKt.Offset(fCos, fSin), 0.0f, null, null, 0, 120, null);
                if (localDatePlusDays.isEqual(localDateNow)) {
                    DrawScope.m2584drawCircleVaOC9Bg$default(Canvas, j34, f6 + f7 + (f8 / 2.0f), OffsetKt.Offset(fCos, fSin), 0.0f, new Stroke(f8, 0.0f, 0, 0, null, 30, null), null, 0, 104, null);
                }
            }
            i8 = i5 + 1;
        }
        DrawScope drawScope = Canvas;
        Canvas nativeCanvas = AndroidCanvas_androidKt.getNativeCanvas(drawScope.getDrawContext().getCanvas());
        float fMo304toPxR2X_6o = drawScope.mo304toPxR2X_6o(TextUnitKt.getSp(12));
        float f50 = 2;
        float fMo305toPx0680j_4 = drawScope.mo305toPx0680j_4(Dp.m4370constructorimpl(f50));
        float f51 = f - (fMo305toPx0680j_4 * 2.0f);
        float f52 = (f5 / 2.0f) + fMo305toPx0680j_4;
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextLocales(localeList);
        Rect rect = new Rect();
        Path path6 = new Path();
        PathMeasure pathMeasure = new PathMeasure();
        for (SegmentWithAngle segmentWithAngle5 : arrayList4) {
            if (segmentWithAngle5.getSweepAngle() >= 20.0f) {
                PhaseType type = segmentWithAngle5.getSegment().getType();
                int i9 = b.$EnumSwitchMapping$0[type.ordinal()];
                if (i9 == 1) {
                    pair = new Pair(w0h.j(R$string.menstrual_period), Color.m2049boximpl(j12));
                } else if (i9 == 2) {
                    pair = new Pair(w0h.j(R$string.health_menstrual_period_follicular_phase), Color.m2049boximpl(j13));
                } else if (i9 == 3) {
                    pair = new Pair(w0h.j(R$string.menstrual_ovulation), Color.m2049boximpl(j14));
                } else {
                    if (i9 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    pair = new Pair(w0h.j(R$string.health_menstrual_period_luteal_phase), Color.m2049boximpl(j15));
                }
                float f53 = f35;
                q(fMin, f52, textPaint, fMo304toPxR2X_6o, rect, f51, path6, f53, f17, pathMeasure, nativeCanvas, (String) pair.component1(), segmentWithAngle5.getSegStartAngle(), (type == PhaseType.PERIOD || type == PhaseType.OVULATION) ? segmentWithAngle5.getSweepAngle() - f4 : segmentWithAngle5.getSweepAngle(), ((Color) pair.component2()).m2069unboximpl());
                f35 = f53;
            }
        }
        LocalDate localDateNow2 = LocalDate.now();
        String strH = str == null ? c3d.h(localDateNow2.getDayOfMonth()) : str;
        ChronoUnit chronoUnit = ChronoUnit.DAYS;
        LocalDate localDate8 = localDate4;
        int iBetween = (int) chronoUnit.between(localDate8, localDateNow2);
        if (iBetween < 0 || iBetween >= i2 || Intrinsics.areEqual(localDateNow2, localDate) || !z) {
            f15 = f50;
            str2 = "#33000000";
            list = list3;
        } else {
            double radians3 = Math.toRadians((-90.0f) + ((iBetween + 0.5f) * f21));
            float fCos2 = f35 + (((float) Math.cos(radians3)) * fMin);
            float fSin2 = f17 + (((float) Math.sin(radians3)) * fMin);
            Intrinsics.checkNotNull(localDateNow2);
            list = list3;
            PhaseSegment phaseSegmentX2 = x(list, localDateNow2);
            boolean z3 = (phaseSegmentX2 != null ? phaseSegmentX2.getType() : null) == PhaseType.PERIOD;
            PhaseType type2 = phaseSegmentX2 != null ? phaseSegmentX2.getType() : null;
            int i10 = type2 == null ? -1 : b.$EnumSwitchMapping$0[type2.ordinal()];
            long j35 = i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? j11 : j : j3 : j4 : j5;
            Paint paint = new Paint();
            paint.setColor(-1);
            f15 = f50;
            boolean z4 = z3;
            float f54 = 1;
            str2 = "#33000000";
            paint.setShadowLayer(Float.valueOf(density.mo305toPx0680j_4(Dp.m4370constructorimpl(f50))).floatValue(), 0.0f, density.mo305toPx0680j_4(Dp.m4370constructorimpl(f54)), android.graphics.Color.parseColor("#33000000"));
            AndroidCanvas_androidKt.getNativeCanvas(Canvas.getDrawContext().getCanvas()).drawCircle(fCos2, fSin2, f34, paint);
            DrawScope.m2584drawCircleVaOC9Bg$default(Canvas, j35, f34, OffsetKt.Offset(fCos2, fSin2), 0.0f, null, null, 0, 120, null);
            DrawScope.m2584drawCircleVaOC9Bg$default(Canvas, Color.INSTANCE.m2096getWhite0d7_KjU(), f34, OffsetKt.Offset(fCos2, fSin2), 0.0f, new Stroke(density.mo305toPx0680j_4(Dp.m4370constructorimpl(f54)), 0.0f, 0, 0, null, 30, null), null, 0, 104, null);
            drawScope = Canvas;
            int color = z4 ? jf8.a().getColor(R$color.health_menstrual_period_today_text_color_white) : jf8.a().getColor(R$color.health_menstrual_period_today_text_color_black);
            Paint paint2 = new Paint(1);
            paint2.setColor(color);
            paint2.setTextSize(Math.min(drawScope.mo304toPxR2X_6o(TextUnitKt.getSp(10)), drawScope.mo305toPx0680j_4(Dp.m4370constructorimpl(12))));
            paint2.setTextAlign(Paint.Align.CENTER);
            paint2.setTextLocales(localeList);
            nativeCanvas.drawText(strH, fCos2, fSin2 + (paint2.getTextSize() / 3), paint2);
        }
        int iBetween2 = (int) chronoUnit.between(localDate8, localDate);
        if (iBetween2 >= 0 && iBetween2 < i2) {
            double radians4 = Math.toRadians(l(mutableState) ? n(mutableState2) : (-90.0f) + ((iBetween2 + 0.5f) * f21));
            float fCos3 = f35 + (((float) Math.cos(radians4)) * fMin);
            float fSin3 = f17 + (fMin * ((float) Math.sin(radians4)));
            PhaseSegment phaseSegmentX3 = x(list, localDate);
            boolean zIsEqual = localDate.isEqual(localDateNow2);
            if (zIsEqual) {
                PhaseType type3 = phaseSegmentX3 != null ? phaseSegmentX3.getType() : null;
                int i11 = type3 == null ? -1 : b.$EnumSwitchMapping$0[type3.ordinal()];
                j32 = i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? j11 : j19 : j17 : j18 : j16;
                PhaseType type4 = phaseSegmentX3 != null ? phaseSegmentX3.getType() : null;
                i3 = type4 != null ? -1 : b.$EnumSwitchMapping$0[type4.ordinal()];
                if (i3 != 1) {
                    i4 = 3;
                    j33 = j24;
                } else if (i3 != 2) {
                    i4 = 3;
                    j33 = i3 != 3 ? i3 != 4 ? j11 : j27 : j25;
                } else {
                    i4 = 3;
                    j33 = j26;
                }
                Paint paint3 = new Paint();
                paint3.setColor(-1);
                float f55 = i4;
                paint3.setShadowLayer(Float.valueOf(density.mo305toPx0680j_4(Dp.m4370constructorimpl(f55))).floatValue(), 0.0f, density.mo305toPx0680j_4(Dp.m4370constructorimpl(1.5f)), android.graphics.Color.parseColor(str2));
                float f56 = f9 + f10;
                AndroidCanvas_androidKt.getNativeCanvas(drawScope.getDrawContext().getCanvas()).drawCircle(fCos3, fSin3, f56, paint3);
                DrawScope.m2584drawCircleVaOC9Bg$default(drawScope, j33, f56, OffsetKt.Offset(fCos3, fSin3), 0.0f, null, null, 0, 120, null);
                DrawScope.m2584drawCircleVaOC9Bg$default(Canvas, j2, f9, OffsetKt.Offset(fCos3, fSin3), 0.0f, null, null, 0, 120, null);
                DrawScope.m2584drawCircleVaOC9Bg$default(Canvas, j32, f9 - f10, OffsetKt.Offset(fCos3, fSin3), 0.0f, null, null, 0, 120, null);
                if (zIsEqual) {
                    int dayOfMonth = localDate.getDayOfMonth();
                    switch (localDate.getDayOfWeek().getValue()) {
                        case 1:
                            string = w0h.d().getString(com.heytap.health.base.R$string.lib_base_date_monday);
                            break;
                        case 2:
                            string = w0h.d().getString(com.heytap.health.base.R$string.lib_base_date_tuesday);
                            break;
                        case 3:
                            string = w0h.d().getString(com.heytap.health.base.R$string.lib_base_date_wednesday);
                            break;
                        case 4:
                            string = w0h.d().getString(com.heytap.health.base.R$string.lib_base_date_thursday);
                            break;
                        case 5:
                            string = w0h.d().getString(com.heytap.health.base.R$string.lib_base_date_friday);
                            break;
                        case 6:
                            string = w0h.d().getString(com.heytap.health.base.R$string.lib_base_date_saturday);
                            break;
                        case 7:
                            string = w0h.d().getString(com.heytap.health.base.R$string.lib_base_date_sunday);
                            break;
                        default:
                            string = "";
                            break;
                    }
                    Intrinsics.checkNotNull(string);
                    Paint paint4 = new Paint();
                    paint4.setColor(ColorKt.m2113toArgb8_81llA(j31));
                    paint4.setTextSize(Canvas.mo304toPxR2X_6o(TextUnitKt.getSp(10)));
                    Paint.Align align = Paint.Align.CENTER;
                    paint4.setTextAlign(align);
                    paint4.setFakeBoldText(false);
                    Paint paint5 = new Paint();
                    paint5.setColor(ColorKt.m2113toArgb8_81llA(j31));
                    paint5.setTextSize(Canvas.mo304toPxR2X_6o(TextUnitKt.getSp(9)));
                    paint5.setTextAlign(align);
                    paint5.setFakeBoldText(false);
                    float textSize = fSin3 - (((paint4.getTextSize() + paint5.getTextSize()) + Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(f15))) / 2.0f);
                    AndroidCanvas_androidKt.getNativeCanvas(Canvas.getDrawContext().getCanvas()).drawText(c3d.h(dayOfMonth), fCos3, (paint4.getTextSize() + textSize) - Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(f15)), paint4);
                    AndroidCanvas_androidKt.getNativeCanvas(Canvas.getDrawContext().getCanvas()).drawText(string, fCos3, textSize + paint4.getTextSize() + paint5.getTextSize(), paint5);
                } else {
                    Paint paint6 = new Paint(1);
                    paint6.setColor(ColorKt.m2113toArgb8_81llA(j30));
                    paint6.setTextSize(Math.min(Canvas.mo304toPxR2X_6o(TextUnitKt.getSp(16)), Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(18))));
                    paint6.setTextAlign(Paint.Align.CENTER);
                    paint6.setTextLocales(localeList);
                    paint6.setFakeBoldText(true);
                    nativeCanvas.drawText(strH, fCos3, fSin3 + (paint6.getTextSize() / f55), paint6);
                }
            } else {
                PhaseType type5 = phaseSegmentX3 != null ? phaseSegmentX3.getType() : null;
                int i12 = type5 == null ? -1 : b.$EnumSwitchMapping$0[type5.ordinal()];
                if (i12 == 1) {
                    j32 = j20;
                } else if (i12 == 2) {
                    j32 = j22;
                } else if (i12 == 3) {
                    j32 = j21;
                } else if (i12 == 4) {
                    j32 = j23;
                }
                if (phaseSegmentX3 != null) {
                }
                if (type4 != null) {
                }
                if (i3 != 1) {
                }
                Paint paint32 = new Paint();
                paint32.setColor(-1);
                float f552 = i4;
                paint32.setShadowLayer(Float.valueOf(density.mo305toPx0680j_4(Dp.m4370constructorimpl(f552))).floatValue(), 0.0f, density.mo305toPx0680j_4(Dp.m4370constructorimpl(1.5f)), android.graphics.Color.parseColor(str2));
                float f562 = f9 + f10;
                AndroidCanvas_androidKt.getNativeCanvas(drawScope.getDrawContext().getCanvas()).drawCircle(fCos3, fSin3, f562, paint32);
                DrawScope.m2584drawCircleVaOC9Bg$default(drawScope, j33, f562, OffsetKt.Offset(fCos3, fSin3), 0.0f, null, null, 0, 120, null);
                DrawScope.m2584drawCircleVaOC9Bg$default(Canvas, j2, f9, OffsetKt.Offset(fCos3, fSin3), 0.0f, null, null, 0, 120, null);
                DrawScope.m2584drawCircleVaOC9Bg$default(Canvas, j32, f9 - f10, OffsetKt.Offset(fCos3, fSin3), 0.0f, null, null, 0, 120, null);
                if (zIsEqual) {
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final void q(float f, float f2, TextPaint textPaint, float f3, Rect rect, float f4, Path path, float f5, float f6, PathMeasure pathMeasure, Canvas canvas, String str, float f7, float f8, long j) {
        if (str.length() != 0 && f > f2) {
            float degrees = (float) Math.toDegrees(Math.asin(f2 / f));
            float f9 = f8 - (degrees * 2.0f);
            if (f9 <= 0.0f) {
                return;
            }
            float f10 = (((f7 + (f8 / 2.0f)) % 360.0f) + 360.0f) % 360.0f;
            boolean z = 30.0f <= f10 && f10 <= 120.0f;
            float f11 = z ? -1.0f : 1.0f;
            textPaint.setColor(ColorKt.m2113toArgb8_81llA(j));
            textPaint.setTextSize(f3);
            textPaint.getTextBounds(str, 0, str.length(), rect);
            if (rect.height() > f4) {
                textPaint.setTextSize(textPaint.getTextSize() * (f4 / rect.height()));
                textPaint.getTextBounds(str, 0, str.length(), rect);
            }
            float fExactCenterY = f + (rect.exactCenterY() * f11);
            float f12 = z ? (f7 + f8) - degrees : f7 + degrees;
            path.rewind();
            path.addArc(f5 - fExactCenterY, f6 - fExactCenterY, f5 + fExactCenterY, f6 + fExactCenterY, f12, f11 * f9);
            pathMeasure.setPath(path, false);
            float length = pathMeasure.getLength();
            String string = TextUtils.ellipsize(str, textPaint, length, TextUtils.TruncateAt.END).toString();
            if (string.length() == 0) {
                return;
            }
            canvas.drawTextOnPath(string, path, (length - textPaint.measureText(string)) / 2.0f, 0.0f, textPaint);
        }
    }

    public static final Unit r(Cycle cycle, LocalDate localDate, boolean z, Function1 function1, Modifier modifier, int i, int i2, Composer composer, int i3) {
        k(cycle, localDate, z, function1, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01ea  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void s(@Nullable Modifier modifier, @Nullable final Cycle cycle, @Nullable LocalDate localDate, boolean z, @Nullable Function1<? super LocalDate, Unit> function1, @Nullable Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        LocalDate localDate2;
        boolean z2;
        int i4;
        Function1<? super LocalDate, Unit> function12;
        LocalDate localDate3;
        Function1<? super LocalDate, Unit> function13;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        int currentCompositeKeyHash2;
        Composer composerM1583constructorimpl2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        boolean z3;
        final boolean z4;
        Composer composer2;
        final Function1<? super LocalDate, Unit> function14;
        final LocalDate localDate4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-2032221447);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerStartRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(cycle) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            if ((i2 & 4) == 0) {
                localDate2 = localDate;
                int i6 = composerStartRestartGroup.changedInstance(localDate2) ? 256 : 128;
                i3 |= i6;
            } else {
                localDate2 = localDate;
            }
            i3 |= i6;
        } else {
            localDate2 = localDate;
        }
        int i7 = i2 & 8;
        if (i7 != 0) {
            i3 |= ConfigPackage.FRAME_SIZE_4;
        } else {
            if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
                z2 = z;
                i3 |= composerStartRestartGroup.changed(z2) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    function12 = function1;
                    i3 |= composerStartRestartGroup.changedInstance(function12) ? 16384 : 8192;
                }
                if ((i3 & 9363) == 9362 && composerStartRestartGroup.getSkipping()) {
                    composerStartRestartGroup.skipToGroupEnd();
                    composer2 = composerStartRestartGroup;
                    localDate4 = localDate2;
                    z4 = z2;
                    function14 = function12;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                        if (i5 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i2 & 4) != 0) {
                            LocalDate localDateNow = LocalDate.now();
                            Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
                            i3 &= -897;
                            localDate2 = localDateNow;
                        }
                        if (i7 != 0) {
                            z2 = false;
                        }
                        if (i4 == 0) {
                            localDate3 = localDate2;
                            function13 = null;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-2032221447, i3, -1, "com.heytap.health.menstrual_period.view.compose.MenstrualRingChart (MenstrualRingChartCompose.kt:111)");
                        }
                        Alignment.Companion companion = Alignment.INSTANCE;
                        Alignment topCenter = companion.getTopCenter();
                        composerStartRestartGroup.startReplaceableGroup(733328855);
                        MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(topCenter, false, composerStartRestartGroup, 6);
                        composerStartRestartGroup.startReplaceableGroup(-1323940314);
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                        Function0<ComposeUiNode> constructor = companion2.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifier2);
                        if (composerStartRestartGroup.getApplier() == null) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                        Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion2.getSetMeasurePolicy());
                        Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                        if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(2058660585);
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        Modifier.Companion companion3 = Modifier.INSTANCE;
                        Modifier modifierAspectRatio$default = AspectRatioKt.aspectRatio$default(SizeKt.fillMaxWidth$default(SizeKt.m610widthInVpY3zN4$default(companion3, 0.0f, Dp.m4370constructorimpl(Dp.m4370constructorimpl(y6a.PRIORITY_HIGH_20) + Dp.m4370constructorimpl(a * 2)), 1, null), 0.0f, 1, null), 1.0f, false, 2, null);
                        Alignment center = companion.getCenter();
                        composerStartRestartGroup.startReplaceableGroup(733328855);
                        MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(center, false, composerStartRestartGroup, 6);
                        composerStartRestartGroup.startReplaceableGroup(-1323940314);
                        currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Function0<ComposeUiNode> constructor2 = companion2.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierAspectRatio$default);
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
                        Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRememberBoxMeasurePolicy2, companion2.getSetMeasurePolicy());
                        Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion2.getSetResolvedCompositionLocals());
                        setCompositeKeyHash2 = companion2.getSetCompositeKeyHash();
                        if (!composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                            composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        }
                        function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(2058660585);
                        if (cycle == null) {
                            composerStartRestartGroup.startReplaceGroup(-1339681952);
                            Modifier modifierAspectRatio$default2 = AspectRatioKt.aspectRatio$default(SizeKt.fillMaxWidth$default(companion3, 0.0f, 1, null), 1.0f, false, 2, null);
                            int i8 = i3 >> 3;
                            int i9 = (i8 & 14) | 24576 | (i8 & 112) | (i8 & 896) | (i8 & 7168);
                            z3 = z2;
                            k(cycle, localDate3, z3, function13, modifierAspectRatio$default2, composerStartRestartGroup, i9, 0);
                        } else {
                            z3 = z2;
                            composerStartRestartGroup.startReplaceGroup(-1344288459);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        g(cycle, localDate3, composerStartRestartGroup, (i3 >> 3) & 126);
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
                        z4 = z3;
                        composer2 = composerStartRestartGroup;
                        function14 = function13;
                        localDate4 = localDate3;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        if ((i2 & 4) != 0) {
                            i3 &= -897;
                        }
                    }
                    localDate3 = localDate2;
                    function13 = function12;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    Alignment.Companion companion4 = Alignment.INSTANCE;
                    Alignment topCenter2 = companion4.getTopCenter();
                    composerStartRestartGroup.startReplaceableGroup(733328855);
                    MeasurePolicy measurePolicyRememberBoxMeasurePolicy3 = BoxKt.rememberBoxMeasurePolicy(topCenter2, false, composerStartRestartGroup, 6);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    ComposeUiNode.Companion companion22 = ComposeUiNode.INSTANCE;
                    Function0<ComposeUiNode> constructor3 = companion22.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifier2);
                    if (composerStartRestartGroup.getApplier() == null) {
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                    }
                    composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                    Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy3, companion22.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap3, companion22.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = companion22.getSetCompositeKeyHash();
                    if (composerM1583constructorimpl.getInserting()) {
                        composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(2058660585);
                        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                        Modifier.Companion companion32 = Modifier.INSTANCE;
                        Modifier modifierAspectRatio$default3 = AspectRatioKt.aspectRatio$default(SizeKt.fillMaxWidth$default(SizeKt.m610widthInVpY3zN4$default(companion32, 0.0f, Dp.m4370constructorimpl(Dp.m4370constructorimpl(y6a.PRIORITY_HIGH_20) + Dp.m4370constructorimpl(a * 2)), 1, null), 0.0f, 1, null), 1.0f, false, 2, null);
                        Alignment center2 = companion4.getCenter();
                        composerStartRestartGroup.startReplaceableGroup(733328855);
                        MeasurePolicy measurePolicyRememberBoxMeasurePolicy22 = BoxKt.rememberBoxMeasurePolicy(center2, false, composerStartRestartGroup, 6);
                        composerStartRestartGroup.startReplaceableGroup(-1323940314);
                        currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap22 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Function0<ComposeUiNode> constructor22 = companion22.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf22 = LayoutKt.modifierMaterializerOf(modifierAspectRatio$default3);
                        if (composerStartRestartGroup.getApplier() == null) {
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                        }
                        composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
                        Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRememberBoxMeasurePolicy22, companion22.getSetMeasurePolicy());
                        Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap22, companion22.getSetResolvedCompositionLocals());
                        setCompositeKeyHash2 = companion22.getSetCompositeKeyHash();
                        if (!composerM1583constructorimpl2.getInserting()) {
                            composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                            function3ModifierMaterializerOf22.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                            composerStartRestartGroup.startReplaceableGroup(2058660585);
                            if (cycle == null) {
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            g(cycle, localDate3, composerStartRestartGroup, (i3 >> 3) & 126);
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
                            z4 = z3;
                            composer2 = composerStartRestartGroup;
                            function14 = function13;
                            localDate4 = localDate3;
                        }
                    }
                }
                final Modifier modifier3 = modifier2;
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.f0c
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return MenstrualRingChartComposeKt.t(modifier3, cycle, localDate4, z4, function14, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i3 |= 24576;
            function12 = function1;
            if ((i3 & 9363) == 9362) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i5 != 0) {
                    }
                    if ((i2 & 4) != 0) {
                    }
                    if (i7 != 0) {
                    }
                    if (i4 == 0) {
                        localDate3 = localDate2;
                        function13 = function12;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    Alignment.Companion companion42 = Alignment.INSTANCE;
                    Alignment topCenter22 = companion42.getTopCenter();
                    composerStartRestartGroup.startReplaceableGroup(733328855);
                    MeasurePolicy measurePolicyRememberBoxMeasurePolicy32 = BoxKt.rememberBoxMeasurePolicy(topCenter22, false, composerStartRestartGroup, 6);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap32 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    ComposeUiNode.Companion companion222 = ComposeUiNode.INSTANCE;
                    Function0<ComposeUiNode> constructor32 = companion222.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf32 = LayoutKt.modifierMaterializerOf(modifier2);
                    if (composerStartRestartGroup.getApplier() == null) {
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                    }
                    composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                    Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy32, companion222.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap32, companion222.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = companion222.getSetCompositeKeyHash();
                    if (composerM1583constructorimpl.getInserting()) {
                    }
                }
            }
            final Modifier modifier32 = modifier2;
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
            }
        }
        z2 = z;
        i4 = i2 & 16;
        if (i4 != 0) {
        }
        function12 = function1;
        if ((i3 & 9363) == 9362) {
        }
        final Modifier modifier322 = modifier2;
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
        }
    }

    public static final Unit t(Modifier modifier, Cycle cycle, LocalDate localDate, boolean z, Function1 function1, int i, int i2, Composer composer, int i3) {
        s(modifier, cycle, localDate, z, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final List<PhaseSegment> w(Cycle cycle) {
        ArrayList arrayList = new ArrayList();
        List listSortedWith = CollectionsKt.sortedWith(cycle.e(), new c());
        if (!listSortedWith.isEmpty()) {
            LocalDate localDateT = z45.t(cycle.getEndDate());
            zzd ovulation = cycle.getOvulation();
            List<Pair<LocalDate, LocalDate>> listB = B(listSortedWith);
            int size = listB.size();
            for (int i = 0; i < size; i++) {
                Pair<LocalDate, LocalDate> pair = listB.get(i);
                LocalDate localDateComponent1 = pair.component1();
                LocalDate localDateComponent2 = pair.component2();
                arrayList.add(new PhaseSegment(PhaseType.PERIOD, localDateComponent1, localDateComponent2, z45.d(localDateComponent1, localDateComponent2)));
                if (i < listB.size() - 1) {
                    LocalDate first = listB.get(i + 1).getFirst();
                    LocalDate localDatePlusDays = localDateComponent2.plusDays(1L);
                    LocalDate localDateMinusDays = first.minusDays(1L);
                    if (!localDatePlusDays.isAfter(localDateMinusDays)) {
                        PhaseType phaseType = PhaseType.FOLLICULAR;
                        Intrinsics.checkNotNull(localDatePlusDays);
                        Intrinsics.checkNotNull(localDateMinusDays);
                        arrayList.add(new PhaseSegment(phaseType, localDatePlusDays, localDateMinusDays, z45.d(localDatePlusDays, localDateMinusDays)));
                    }
                } else {
                    LocalDate localDatePlusDays2 = localDateComponent2.plusDays(1L);
                    if (ovulation != null) {
                        LocalDate localDateT2 = z45.t(ovulation.getStartDate());
                        LocalDate localDateT3 = z45.t(ovulation.getEndDate());
                        if (localDatePlusDays2.isBefore(localDateT2)) {
                            LocalDate localDateMinusDays2 = localDateT2.minusDays(1L);
                            PhaseType phaseType2 = PhaseType.FOLLICULAR;
                            Intrinsics.checkNotNull(localDatePlusDays2);
                            Intrinsics.checkNotNull(localDateMinusDays2);
                            arrayList.add(new PhaseSegment(phaseType2, localDatePlusDays2, localDateMinusDays2, z45.d(localDatePlusDays2, localDateMinusDays2)));
                        }
                        arrayList.add(new PhaseSegment(PhaseType.OVULATION, localDateT2, localDateT3, z45.d(localDateT2, localDateT3)));
                        LocalDate localDatePlusDays3 = localDateT3.plusDays(1L);
                        if (!localDatePlusDays3.isAfter(localDateT)) {
                            PhaseType phaseType3 = PhaseType.LUTEAL;
                            Intrinsics.checkNotNull(localDatePlusDays3);
                            arrayList.add(new PhaseSegment(phaseType3, localDatePlusDays3, localDateT, z45.d(localDatePlusDays3, localDateT)));
                        }
                    } else if (!localDatePlusDays2.isAfter(localDateT)) {
                        PhaseType phaseType4 = PhaseType.FOLLICULAR;
                        Intrinsics.checkNotNull(localDatePlusDays2);
                        arrayList.add(new PhaseSegment(phaseType4, localDatePlusDays2, localDateT, z45.d(localDatePlusDays2, localDateT)));
                    }
                }
            }
        }
        return arrayList;
    }

    public static final PhaseSegment x(List<PhaseSegment> list, LocalDate localDate) {
        Object next;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            PhaseSegment phaseSegment = (PhaseSegment) next;
            if (!localDate.isBefore(phaseSegment.getStartDate()) && !localDate.isAfter(phaseSegment.getEndDate())) {
                break;
            }
        }
        return (PhaseSegment) next;
    }

    public static final String y(Cycle cycle, LocalDate localDate) {
        PhaseSegment phaseSegmentX = x(w(cycle), localDate);
        if (phaseSegmentX == null) {
            return "";
        }
        int i = b.$EnumSwitchMapping$0[phaseSegmentX.getType().ordinal()];
        if (i == 1) {
            String string = w0h.d().getString(R$string.menstrual_period);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (i == 2) {
            String string2 = w0h.d().getString(R$string.health_menstrual_period_follicular_phase);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        if (i == 3) {
            String string3 = w0h.d().getString(R$string.menstrual_ovulation);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return string3;
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        String string4 = w0h.d().getString(R$string.health_menstrual_period_luteal_phase);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        return string4;
    }

    @Composable
    public static final long z(Cycle cycle, LocalDate localDate, Composer composer, int i) {
        long jColorResource;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-152322334, i, -1, "com.heytap.health.menstrual_period.view.compose.getCurrentPhaseColor (MenstrualRingChartCompose.kt:1148)");
        }
        PhaseSegment phaseSegmentX = x(w(cycle), localDate);
        PhaseType type = phaseSegmentX != null ? phaseSegmentX.getType() : null;
        int i2 = type != null ? b.$EnumSwitchMapping$0[type.ordinal()] : -1;
        if (i2 == 1) {
            composer.startReplaceGroup(-352866744);
            jColorResource = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_period_indicator_border, composer, 0);
            composer.endReplaceGroup();
        } else if (i2 == 2) {
            composer.startReplaceGroup(-352863438);
            jColorResource = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_follicular_phase_indicator_border, composer, 0);
            composer.endReplaceGroup();
        } else if (i2 == 3) {
            composer.startReplaceGroup(-352859861);
            jColorResource = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_ovulation_indicator_border, composer, 0);
            composer.endReplaceGroup();
        } else if (i2 != 4) {
            composer.startReplaceGroup(-352853650);
            jColorResource = ColorResources_androidKt.colorResource(R$color.menstrual_55_8C000000, composer, 0);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(-352856594);
            jColorResource = ColorResources_androidKt.colorResource(R$color.health_menstrual_period_luteal_phase_indicator_border, composer, 0);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return jColorResource;
    }
}
