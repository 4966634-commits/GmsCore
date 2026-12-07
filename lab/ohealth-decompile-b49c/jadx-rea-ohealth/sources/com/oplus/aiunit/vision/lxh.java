package com.oplus.aiunit.vision;

import android.content.res.Resources;
import android.text.TextPaint;
import androidx.camera.video.AudioStats;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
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
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.heytap.sports.record.details.widget.SegmentTableColumnType;
import com.oplus.aiunit.core.ConfigPackage;
import java.util.ArrayList;
import java.util.Arrays;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000n\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0017\u001a\u001b\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a3\u0010\u000f\u001a\u00020\u000e*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a+\u0010\u0015\u001a\u00020\u000e2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a3\u0010\u0017\u001a\u00020\u000e*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0017\u0010\u0010\u001aC\u0010\u001b\u001a\u00020\u000e*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a/\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\u001f2\u0012\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u00020\u0002H\u0007¢\u0006\u0004\b \u0010!\u001a%\u0010&\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\u0018¢\u0006\u0004\b&\u0010'\u001a!\u0010)\u001a\u00020\u00072\b\u0010(\u001a\u0004\u0018\u00010\u00002\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b)\u0010*\u001aQ\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u00020\u00022\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0018\u0010,\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\u00020\u001f2\u0006\u0010-\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u0018¢\u0006\u0004\b.\u0010/\u001a1\u00102\u001a\u00020\u000e2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u000200H\u0002¢\u0006\u0004\b2\u00103\u001a]\u00107\u001a\b\u0012\u0004\u0012\u00020\u001d00*\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\u00020\u001f2\u0006\u00104\u001a\u00020\u00072\u0006\u00105\u001a\u00020\u00032 \b\u0002\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u000706H\u0002¢\u0006\u0004\b7\u00108\u001a3\u00109\u001a\b\u0012\u0004\u0012\u00020\u001d00*\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\u00020\u001f2\u0006\u00105\u001a\u00020\u0003H\u0002¢\u0006\u0004\b9\u0010:\"\u001d\u0010?\u001a\b\u0012\u0004\u0012\u00020\u0000008\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"#\u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00000\u001f8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010<\"\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010<\"\"\u0010K\u001a\u0010\u0012\f\u0012\n I*\u0004\u0018\u00010\u00000\u0000008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010<¨\u0006M²\u0006\u000e\u0010L\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002"}, d2 = {"", "sportMode", "", "Lcom/heytap/sports/record/details/widget/SegmentTableColumnType;", "Y", "(I)Ljava/util/List;", "Landroidx/compose/foundation/layout/RowScope;", "", "text", "", "weight", "widthDp", "Landroidx/compose/ui/Alignment;", "align", "", "N", "(Landroidx/compose/foundation/layout/RowScope;Ljava/lang/String;FFLandroidx/compose/ui/Alignment;Landroidx/compose/runtime/Composer;I)V", "Lkotlin/Function0;", "widthProvider", "Landroidx/compose/foundation/layout/PaddingValues;", "padding", "L", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/runtime/Composer;II)V", "U", "", "isBest", "percent", "P", "(Landroidx/compose/foundation/layout/RowScope;Ljava/lang/String;ZFFFLandroidx/compose/ui/Alignment;Landroidx/compose/runtime/Composer;I)V", "Lcom/oplus/aiunit/vision/ryh;", "itemList", "", ExifInterface.LONGITUDE_WEST, "(Ljava/util/List;Landroidx/compose/runtime/Composer;I)Ljava/util/Map;", "Landroid/content/res/Resources;", "res", "type", "isMetric", "F0", "(Landroid/content/res/Resources;IZ)Ljava/lang/String;", "segType", "Z", "(Ljava/lang/Integer;Landroid/content/res/Resources;)Ljava/lang/String;", "columnList", "segData", "isInterVal", "a0", "(Ljava/util/List;Ljava/util/Map;ZZ)Ljava/util/List;", "", "resultList", "M0", "(Ljava/util/List;Ljava/util/List;)V", "dataKey", "column", "Lkotlin/Function3;", "I0", "(Ljava/util/Map;Ljava/lang/String;Lcom/heytap/sports/record/details/widget/SegmentTableColumnType;Lkotlin/jvm/functions/Function3;)Ljava/util/List;", "G0", "(Ljava/util/Map;Lcom/heytap/sports/record/details/widget/SegmentTableColumnType;)Ljava/util/List;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "X", "()Ljava/util/List;", "buttonKeys", "b", "Ljava/util/Map;", "E0", "()Ljava/util/Map;", "segmentTabHeadMap", "c", "defaultFitColumnList", "d", "defaultDistanceColumnList", "kotlin.jvm.PlatformType", "e", "allOutdoorRunList", "barWidth", "sport_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSegmentCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SegmentCompose.kt\ncom/heytap/sports/record/details/widget/SegmentComposeKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 11 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 12 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 13 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,1403:1\n174#2:1404\n154#2:1405\n154#2:1446\n164#2:1449\n174#2:1450\n154#2:1451\n174#2:1498\n154#2:1499\n154#2:1542\n154#2:1543\n154#2:1580\n154#2:1581\n154#2:1582\n68#3,6:1406\n74#3:1440\n78#3:1445\n68#3,6:1452\n74#3:1486\n78#3:1491\n68#3,6:1506\n74#3:1540\n68#3,6:1544\n74#3:1578\n78#3:1587\n78#3:1592\n78#4,11:1412\n91#4:1444\n78#4,11:1458\n91#4:1490\n78#4,11:1512\n78#4,11:1550\n91#4:1586\n91#4:1591\n456#5,8:1423\n464#5,3:1437\n467#5,3:1441\n456#5,8:1469\n464#5,3:1483\n467#5,3:1487\n456#5,8:1523\n464#5,3:1537\n456#5,8:1561\n464#5,3:1575\n467#5,3:1583\n467#5,3:1588\n3737#6,6:1431\n3737#6,6:1477\n3737#6,6:1531\n3737#6,6:1569\n77#7:1447\n77#7:1541\n77#7:1593\n77#7:1594\n77#7:1595\n77#7:1598\n1#8:1448\n1225#9,6:1492\n1225#9,6:1500\n88#10:1579\n1869#11:1596\n1869#11:1597\n1870#11:1599\n1870#11:1600\n774#11:1605\n865#11,2:1606\n1869#11:1608\n774#11:1609\n865#11,2:1610\n1869#11,2:1612\n1870#11:1614\n1869#11,2:1615\n1869#11:1617\n1869#11,2:1618\n1870#11:1620\n1878#11,3:1621\n126#12:1601\n153#12,3:1602\n81#13:1624\n107#13,2:1625\n*S KotlinDebug\n*F\n+ 1 SegmentCompose.kt\ncom/heytap/sports/record/details/widget/SegmentComposeKt\n*L\n624#1:1404\n627#1:1405\n642#1:1446\n650#1:1449\n666#1:1450\n668#1:1451\n693#1:1498\n695#1:1499\n701#1:1542\n704#1:1543\n711#1:1580\n714#1:1581\n725#1:1582\n619#1:1406,6\n619#1:1440\n619#1:1445\n664#1:1452,6\n664#1:1486\n664#1:1491\n691#1:1506,6\n691#1:1540\n698#1:1544,6\n698#1:1578\n698#1:1587\n691#1:1592\n619#1:1412,11\n619#1:1444\n664#1:1458,11\n664#1:1490\n691#1:1512,11\n698#1:1550,11\n698#1:1586\n691#1:1591\n619#1:1423,8\n619#1:1437,3\n619#1:1441,3\n664#1:1469,8\n664#1:1483,3\n664#1:1487,3\n691#1:1523,8\n691#1:1537,3\n698#1:1561,8\n698#1:1575,3\n698#1:1583,3\n691#1:1588,3\n619#1:1431,6\n664#1:1477,6\n691#1:1531,6\n698#1:1569,6\n647#1:1447\n697#1:1541\n738#1:1593\n745#1:1594\n751#1:1595\n760#1:1598\n688#1:1492,6\n696#1:1500,6\n710#1:1579\n754#1:1596\n755#1:1597\n755#1:1599\n754#1:1600\n804#1:1605\n804#1:1606,2\n807#1:1608\n904#1:1609\n904#1:1610,2\n907#1:1612,2\n807#1:1614\n1285#1:1615,2\n1305#1:1617\n1306#1:1618,2\n1305#1:1620\n1341#1:1621,3\n804#1:1601\n804#1:1602,3\n688#1:1624\n688#1:1625,2\n*E\n"})
/* loaded from: classes7.dex */
public final class lxh {

    @NotNull
    public static final List<Integer> a = CollectionsKt.mutableListOf(1, 2, 3, 4, 5, 6, 7, 8);

    @NotNull
    public static final Map<SegmentTableColumnType, Integer> b;

    @NotNull
    public static final List<SegmentTableColumnType> c;

    @NotNull
    public static final List<SegmentTableColumnType> d;

    @NotNull
    public static final List<Integer> e;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SegmentTableColumnType.values().length];
            try {
                iArr[SegmentTableColumnType.SEGMENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SegmentTableColumnType.TRIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SegmentTableColumnType.GROUP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SegmentTableColumnType.SWIM_SEGMENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SegmentTableColumnType.DISTANCE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[SegmentTableColumnType.SWIM_DISTANCE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[SegmentTableColumnType.DURATION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[SegmentTableColumnType.CALORIES.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[SegmentTableColumnType.AVG_PACE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[SegmentTableColumnType.AVG_HEART_RATE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[SegmentTableColumnType.MAX_HEART_RATE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[SegmentTableColumnType.AVG_STEP_RATE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[SegmentTableColumnType.AVG_STRIDE.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[SegmentTableColumnType.CLIMB.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[SegmentTableColumnType.DECLINE.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[SegmentTableColumnType.STEPS.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[SegmentTableColumnType.CADENCE.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[SegmentTableColumnType.STROKES_COUNT.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[SegmentTableColumnType.AVG_PADDLE.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[SegmentTableColumnType.AVG_SPEED.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[SegmentTableColumnType.MAX_SPEED.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[SegmentTableColumnType.ACTIVE_DURATION.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[SegmentTableColumnType.TOTAL_BATTING.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[SegmentTableColumnType.SKI_DISTANCE.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[SegmentTableColumnType.SKI_DURATION.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[SegmentTableColumnType.SWINGS.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[SegmentTableColumnType.JUMPS.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[SegmentTableColumnType.AVG_ROPE_SKIPPING_SPEED.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[SegmentTableColumnType.OVERHAND.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[SegmentTableColumnType.UNDERHAND.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[SegmentTableColumnType.FOREHAND.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr[SegmentTableColumnType.BACKHAND.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr[SegmentTableColumnType.MAX_SWINGS_SPEED.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr[SegmentTableColumnType.TENNIS_FOREHAND.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr[SegmentTableColumnType.TENNIS_BACKHAND.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr[SegmentTableColumnType.TENNIS_SERVE.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr[SegmentTableColumnType.PICKLEBALL_TOTAL_BATTING.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr[SegmentTableColumnType.PICKLEBALL_FOREHAND.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr[SegmentTableColumnType.PICKLEBALL_BACKHAND.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr[SegmentTableColumnType.PADEL_TENNIS_TOTAL_BATTING.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr[SegmentTableColumnType.PADEL_TENNIS_FOREHAND.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr[SegmentTableColumnType.PADEL_TENNIS_BACKHAND.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr[SegmentTableColumnType.SWIM_STROKE.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                iArr[SegmentTableColumnType.SWIM_DURATION.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr[SegmentTableColumnType.SWIM_SWOLF.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                iArr[SegmentTableColumnType.FLOORS.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        SegmentTableColumnType segmentTableColumnType = SegmentTableColumnType.SEGMENT;
        int i = com.heytap.sports.R$string.sports_segment_card_table_head_segment;
        Pair pair = TuplesKt.to(segmentTableColumnType, Integer.valueOf(i));
        Pair pair2 = TuplesKt.to(SegmentTableColumnType.SWIM_SEGMENT, Integer.valueOf(i));
        Pair pair3 = TuplesKt.to(SegmentTableColumnType.TRIP, Integer.valueOf(com.heytap.sports.R$string.sports_segment_card_table_head_trip));
        Pair pair4 = TuplesKt.to(SegmentTableColumnType.GROUP, Integer.valueOf(com.heytap.sports.R$string.sports_segment_card_table_head_group));
        SegmentTableColumnType segmentTableColumnType2 = SegmentTableColumnType.DISTANCE;
        int i2 = com.heytap.sports.R$string.sports_segment_card_table_head_distance;
        Pair pair5 = TuplesKt.to(segmentTableColumnType2, Integer.valueOf(i2));
        Pair pair6 = TuplesKt.to(SegmentTableColumnType.SWIM_DISTANCE, Integer.valueOf(i2));
        SegmentTableColumnType segmentTableColumnType3 = SegmentTableColumnType.DURATION;
        int i3 = com.heytap.sports.R$string.sports_segment_card_table_head_duration;
        Pair pair7 = TuplesKt.to(segmentTableColumnType3, Integer.valueOf(i3));
        Pair pair8 = TuplesKt.to(SegmentTableColumnType.SWIM_DURATION, Integer.valueOf(i3));
        SegmentTableColumnType segmentTableColumnType4 = SegmentTableColumnType.CALORIES;
        Pair pair9 = TuplesKt.to(segmentTableColumnType4, Integer.valueOf(com.heytap.sports.R$string.sports_segment_card_table_head_calories));
        SegmentTableColumnType segmentTableColumnType5 = SegmentTableColumnType.AVG_PACE;
        Pair pair10 = TuplesKt.to(segmentTableColumnType5, Integer.valueOf(com.heytap.sports.R$string.sports_segment_card_table_head_pace));
        SegmentTableColumnType segmentTableColumnType6 = SegmentTableColumnType.AVG_HEART_RATE;
        Pair pair11 = TuplesKt.to(segmentTableColumnType6, Integer.valueOf(com.heytap.sports.R$string.sports_segment_card_table_head_avg_hr));
        SegmentTableColumnType segmentTableColumnType7 = SegmentTableColumnType.MAX_HEART_RATE;
        Pair pair12 = TuplesKt.to(segmentTableColumnType7, Integer.valueOf(com.heytap.sports.R$string.sports_segment_card_table_head_max_hr));
        Pair pair13 = TuplesKt.to(SegmentTableColumnType.AVG_STEP_RATE, Integer.valueOf(com.heytap.sports.R$string.sports_segment_card_table_head_step_rate));
        Pair pair14 = TuplesKt.to(SegmentTableColumnType.AVG_STRIDE, Integer.valueOf(com.heytap.sports.R$string.sports_segment_card_table_head_stride));
        Pair pair15 = TuplesKt.to(SegmentTableColumnType.CLIMB, Integer.valueOf(com.heytap.sports.R$string.sports_segment_card_table_head_climb));
        Pair pair16 = TuplesKt.to(SegmentTableColumnType.DECLINE, Integer.valueOf(com.heytap.sports.R$string.sports_segment_card_table_head_decline));
        Pair pair17 = TuplesKt.to(SegmentTableColumnType.STEPS, Integer.valueOf(com.heytap.sports.R$string.sports_segment_card_table_head_steps));
        Pair pair18 = TuplesKt.to(SegmentTableColumnType.CADENCE, Integer.valueOf(com.heytap.sports.R$string.sports_segment_card_table_head_cadence));
        Pair pair19 = TuplesKt.to(SegmentTableColumnType.STROKES_COUNT, Integer.valueOf(com.heytap.sports.R$string.sports_segment_card_table_head_strokes_count));
        Pair pair20 = TuplesKt.to(SegmentTableColumnType.AVG_PADDLE, Integer.valueOf(com.heytap.sports.R$string.sports_segment_card_table_head_paddle));
        Pair pair21 = TuplesKt.to(SegmentTableColumnType.AVG_SPEED, Integer.valueOf(com.heytap.sports.R$string.sports_segment_card_table_head_speed));
        Pair pair22 = TuplesKt.to(SegmentTableColumnType.MAX_SPEED, Integer.valueOf(com.heytap.sports.R$string.sports_segment_card_table_head_max_speed));
        Pair pair23 = TuplesKt.to(SegmentTableColumnType.ACTIVE_DURATION, Integer.valueOf(com.heytap.sports.R$string.sports_segment_card_table_head_active_duration));
        SegmentTableColumnType segmentTableColumnType8 = SegmentTableColumnType.TOTAL_BATTING;
        int i4 = com.heytap.sports.R$string.sports_segment_card_table_head_total_batting;
        Pair pair24 = TuplesKt.to(segmentTableColumnType8, Integer.valueOf(i4));
        Pair pair25 = TuplesKt.to(SegmentTableColumnType.SKI_DISTANCE, Integer.valueOf(com.heytap.sports.R$string.sports_segment_card_table_head_ski_distance));
        Pair pair26 = TuplesKt.to(SegmentTableColumnType.SKI_DURATION, Integer.valueOf(com.heytap.sports.R$string.sports_segment_card_table_head_ski_duration));
        Pair pair27 = TuplesKt.to(SegmentTableColumnType.SWINGS, Integer.valueOf(com.heytap.sports.R$string.sports_segment_card_table_head_swings));
        Pair pair28 = TuplesKt.to(SegmentTableColumnType.OVERHAND, Integer.valueOf(com.heytap.sports.R$string.sports_segment_card_table_head_badminton_overhand));
        Pair pair29 = TuplesKt.to(SegmentTableColumnType.UNDERHAND, Integer.valueOf(com.heytap.sports.R$string.sports_segment_card_table_head_badminton_underhand));
        Pair pair30 = TuplesKt.to(SegmentTableColumnType.FOREHAND, Integer.valueOf(com.heytap.sports.R$string.sports_segment_card_table_head_badminton_forehand));
        Pair pair31 = TuplesKt.to(SegmentTableColumnType.BACKHAND, Integer.valueOf(com.heytap.sports.R$string.sports_segment_card_table_head_badminton_backhand));
        Pair pair32 = TuplesKt.to(SegmentTableColumnType.MAX_SWINGS_SPEED, Integer.valueOf(com.heytap.sports.R$string.sports_segment_card_table_head_max_swings_speed));
        Pair pair33 = TuplesKt.to(SegmentTableColumnType.JUMPS, Integer.valueOf(com.heytap.sports.R$string.sports_segment_card_table_head_jumps));
        Pair pair34 = TuplesKt.to(SegmentTableColumnType.AVG_ROPE_SKIPPING_SPEED, Integer.valueOf(com.heytap.sports.R$string.sports_segment_card_table_head_roping_ski_speed));
        SegmentTableColumnType segmentTableColumnType9 = SegmentTableColumnType.TENNIS_FOREHAND;
        int i5 = com.heytap.sports.R$string.sports_segment_card_table_head_tennis_forehand;
        Pair pair35 = TuplesKt.to(segmentTableColumnType9, Integer.valueOf(i5));
        SegmentTableColumnType segmentTableColumnType10 = SegmentTableColumnType.TENNIS_BACKHAND;
        int i6 = com.heytap.sports.R$string.sports_segment_card_table_head_tennis_backhand;
        b = MapsKt.mapOf(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, pair12, pair13, pair14, pair15, pair16, pair17, pair18, pair19, pair20, pair21, pair22, pair23, pair24, pair25, pair26, pair27, pair28, pair29, pair30, pair31, pair32, pair33, pair34, pair35, TuplesKt.to(segmentTableColumnType10, Integer.valueOf(i6)), TuplesKt.to(SegmentTableColumnType.TENNIS_SERVE, Integer.valueOf(com.heytap.sports.R$string.sports_segment_card_table_head_tennis_serve)), TuplesKt.to(SegmentTableColumnType.PICKLEBALL_TOTAL_BATTING, Integer.valueOf(i4)), TuplesKt.to(SegmentTableColumnType.PICKLEBALL_FOREHAND, Integer.valueOf(i5)), TuplesKt.to(SegmentTableColumnType.PICKLEBALL_BACKHAND, Integer.valueOf(i6)), TuplesKt.to(SegmentTableColumnType.PADEL_TENNIS_TOTAL_BATTING, Integer.valueOf(i4)), TuplesKt.to(SegmentTableColumnType.PADEL_TENNIS_FOREHAND, Integer.valueOf(i5)), TuplesKt.to(SegmentTableColumnType.PADEL_TENNIS_BACKHAND, Integer.valueOf(i6)), TuplesKt.to(SegmentTableColumnType.SWIM_STROKE, Integer.valueOf(com.heytap.sports.R$string.sports_segment_card_table_head_swim_stroke)), TuplesKt.to(SegmentTableColumnType.SWIM_SWOLF, Integer.valueOf(com.heytap.sports.R$string.sports_segment_card_table_head_swim_swolf)), TuplesKt.to(SegmentTableColumnType.FLOORS, Integer.valueOf(com.heytap.sports.R$string.sports_segment_card_table_head_climb_floors)));
        c = CollectionsKt.listOf((Object[]) new SegmentTableColumnType[]{segmentTableColumnType, segmentTableColumnType3, segmentTableColumnType4, segmentTableColumnType6, segmentTableColumnType7});
        d = CollectionsKt.listOf((Object[]) new SegmentTableColumnType[]{segmentTableColumnType, segmentTableColumnType2, segmentTableColumnType3, segmentTableColumnType5, segmentTableColumnType6});
        List<Integer> allRunMode = bfk.a;
        Intrinsics.checkNotNullExpressionValue(allRunMode, "allRunMode");
        List<Integer> mutableList = CollectionsKt.toMutableList((Collection) allRunMode);
        List<Integer> allIndoorRunMode = bfk.b;
        Intrinsics.checkNotNullExpressionValue(allIndoorRunMode, "allIndoorRunMode");
        mutableList.removeAll(CollectionsKt.toSet(allIndoorRunMode));
        e = mutableList;
    }

    public static final String A0(int i, int i2, Resources res) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(res, "res");
        String string = res.getString(com.heytap.sports.R$string.sports_segment_card_table_metric_rope_skipping_speed_unit, c3d.h(i2));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String B0(boolean z, int i, int i2, Resources res) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(res, "res");
        int i3 = z ? com.heytap.sports.R$string.sports_segment_card_table_metric_badminton_swing_speed_unit : com.heytap.sports.R$string.sports_segment_card_table_imperial_badminton_swing_speed_unit;
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(i2 / 10.0d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String string = res.getString(i3, str);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String C0(int i, int i2, Resources res) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(res, "res");
        String string = res.getString(com.heytap.sports.R$string.sports_segment_card_table_metric_tennis_batting_unit, c3d.h(i2));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String D0(int i, int i2, Resources res) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(res, "res");
        String string = res.getString(com.heytap.sports.R$string.sports_segment_card_table_metric_tennis_batting_unit, c3d.h(i2));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @NotNull
    public static final Map<SegmentTableColumnType, Integer> E0() {
        return b;
    }

    @NotNull
    public static final String F0(@NotNull Resources res, int i, boolean z) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(res, "res");
        int i2 = z ? com.heytap.sports.R$string.sports_segment_card_group_button_metric_distance_format : com.heytap.sports.R$string.sports_segment_card_group_button_imperial_distance_format;
        switch (i) {
            case 1:
                String string = res.getString(com.heytap.sports.R$string.sports_segment_card_group_button_lap);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            case 2:
                String string2 = res.getString(com.heytap.sports.R$string.sports_segment_card_group_button_auto);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                return string2;
            case 3:
                String string3 = res.getString(com.heytap.sports.R$string.sports_segment_card_group_button_manual);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                return string3;
            case 4:
                String string4 = res.getString(i2, 1);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                return string4;
            case 5:
                String string5 = res.getString(i2, 5);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                return string5;
            case 6:
                String string6 = res.getString(i2, 10);
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                return string6;
            case 7:
                String string7 = res.getString(com.heytap.sports.R$string.sports_segment_card_group_button_trip);
                Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                return string7;
            case 8:
                String string8 = res.getString(com.heytap.sports.R$string.sports_segment_card_group_button_group);
                Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                return string8;
            default:
                return "--";
        }
    }

    public static final List<SegmentItem> G0(Map<String, ? extends List<Integer>> map, SegmentTableColumnType segmentTableColumnType) {
        return I0(map, "activeDuration", segmentTableColumnType, new Function3() { // from class: com.oplus.aiunit.vision.ywh
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return lxh.H0(((Integer) obj).intValue(), ((Integer) obj2).intValue(), (Resources) obj3);
            }
        });
    }

    public static final String H0(int i, int i2, Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "<unused var>");
        String str = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i2 / 3600), Integer.valueOf((i2 % 3600) / 60), Integer.valueOf(i2 % 60)}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final List<SegmentItem> I0(Map<String, ? extends List<Integer>> map, String str, SegmentTableColumnType segmentTableColumnType, final Function3<? super Integer, ? super Integer, ? super Resources, String> function3) {
        ArrayList arrayList = new ArrayList();
        List<Integer> list = map.get(str);
        if (list != null) {
            final int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final int iIntValue = ((Number) obj).intValue();
                arrayList.add(new SegmentItem(segmentTableColumnType, false, iIntValue, new Function1() { // from class: com.oplus.aiunit.vision.xwh
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return lxh.L0(function3, i, iIntValue, (Resources) obj2);
                    }
                }, 2, null));
                i = i2;
            }
        }
        return arrayList;
    }

    public static /* synthetic */ List J0(Map map, String str, SegmentTableColumnType segmentTableColumnType, Function3 function3, int i, Object obj) {
        if ((i & 4) != 0) {
            function3 = new Function3() { // from class: com.oplus.aiunit.vision.vwh
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return lxh.K0(((Integer) obj2).intValue(), ((Integer) obj3).intValue(), (Resources) obj4);
                }
            };
        }
        return I0(map, str, segmentTableColumnType, function3);
    }

    public static final String K0(int i, int i2, Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "<unused var>");
        return c3d.h(i2);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void L(@Nullable final Function0<Integer> function0, @Nullable final PaddingValues paddingValues, @Nullable Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifierM608width3ABfNKs;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1473722514);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(paddingValues) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                function0 = null;
            }
            if (i5 != 0) {
                paddingValues = PaddingKt.m547PaddingValues0680j_4(Dp.m4370constructorimpl(0));
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1473722514, i3, -1, "com.heytap.sports.record.details.widget.SegmentTableDivideLine (SegmentCompose.kt:642)");
            }
            if (function0 == null) {
                composerStartRestartGroup.startReplaceGroup(-511534099);
                composerStartRestartGroup.endReplaceGroup();
                modifierM608width3ABfNKs = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            } else {
                composerStartRestartGroup.startReplaceGroup(-511488033);
                modifierM608width3ABfNKs = SizeKt.m608width3ABfNKs(Modifier.INSTANCE, ((Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity())).mo302toDpu2uoSUM(function0.invoke().intValue()));
                composerStartRestartGroup.endReplaceGroup();
            }
            BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.m589height3ABfNKs(PaddingKt.padding(modifierM608width3ABfNKs, paddingValues), Dp.m4370constructorimpl((float) 0.33d)), ColorKt.Color(503316480), null, 2, null), composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.axh
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return lxh.M(function0, paddingValues, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final String L0(Function3 function3, int i, int i2, Resources it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (String) function3.invoke(Integer.valueOf(i), Integer.valueOf(i2), it);
    }

    public static final Unit M(Function0 function0, PaddingValues paddingValues, int i, int i2, Composer composer, int i3) {
        L(function0, paddingValues, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void M0(List<? extends SegmentTableColumnType> list, List<List<SegmentItem>> list2) {
        if (list.contains(SegmentTableColumnType.SWIM_DURATION)) {
            Iterator<T> it = list2.iterator();
            SegmentItem segmentItem = null;
            SegmentItem segmentItem2 = null;
            while (it.hasNext()) {
                for (SegmentItem segmentItem3 : (List) it.next()) {
                    int i = a.$EnumSwitchMapping$0[segmentItem3.getColumnType().ordinal()];
                    if (i != 9) {
                        if (i == 44) {
                            if (segmentItem3.getValue() > AudioStats.AUDIO_AMPLITUDE_NONE) {
                                segmentItem = segmentItem3;
                            } else if (segmentItem != null) {
                                segmentItem3.f(segmentItem.getValue());
                                segmentItem3.e(segmentItem.b());
                            }
                        }
                    } else if (segmentItem3.getValue() > AudioStats.AUDIO_AMPLITUDE_NONE) {
                        segmentItem2 = segmentItem3;
                    } else if (segmentItem2 != null) {
                        segmentItem3.f(segmentItem2.getValue());
                        segmentItem3.e(segmentItem2.b());
                    }
                }
            }
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void N(@NotNull final RowScope rowScope, @NotNull final String text, final float f, final float f2, @NotNull final Alignment align, @Nullable Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(rowScope, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(align, "align");
        Composer composerStartRestartGroup = composer.startRestartGroup(648914736);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(rowScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(text) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changed(f) ? 256 : 128;
        }
        if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
            i2 |= composerStartRestartGroup.changed(f2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(align) ? 16384 : 8192;
        }
        int i3 = i2;
        if ((i3 & 9363) == 9362 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(648914736, i3, -1, "com.heytap.sports.record.details.widget.SegmentTableHead (SegmentCompose.kt:617)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(f > 0.0f ? RowScope.weight$default(rowScope, companion, f, false, 2, null) : SizeKt.m608width3ABfNKs(companion, Dp.m4370constructorimpl(f2)), Dp.m4370constructorimpl(36));
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM589height3ABfNKs);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(text, BoxScopeInstance.INSTANCE.align(companion, align), ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_segment_table_head_text, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m4255boximpl(TextAlign.INSTANCE.m4263getEnde0LSkKk()), 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, (14 & (i3 >> 3)) | ConfigPackage.FRAME_SIZE_4, ConfigPackage.FRAME_SIZE_4, 122352);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.zwh
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return lxh.O(rowScope, text, f, f2, align, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit O(RowScope rowScope, String str, float f, float f2, Alignment alignment, int i, Composer composer, int i2) {
        N(rowScope, str, f, f2, alignment, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void P(@NotNull final RowScope rowScope, @NotNull final String text, final boolean z, final float f, final float f2, final float f3, @NotNull final Alignment align, @Nullable Composer composer, final int i) {
        int i2;
        final MutableState mutableState;
        Modifier.Companion companion;
        Modifier modifierM608width3ABfNKs;
        Composer composer2;
        Intrinsics.checkNotNullParameter(rowScope, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(align, "align");
        Composer composerStartRestartGroup = composer.startRestartGroup(-2078910280);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(rowScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(text) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
            i2 |= composerStartRestartGroup.changed(f) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(f2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(f3) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(align) ? 1048576 : 524288;
        }
        int i3 = i2;
        if ((599187 & i3) == 599186 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2078910280, i3, -1, "com.heytap.sports.record.details.widget.SegmentTablePaceContent (SegmentCompose.kt:686)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion2 = Composer.INSTANCE;
            if (objRememberedValue == companion2.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState2 = (MutableState) objRememberedValue;
            Modifier.Companion companion3 = Modifier.INSTANCE;
            if (f2 > 0.0f) {
                mutableState = mutableState2;
                companion = companion3;
                modifierM608width3ABfNKs = RowScope.weight$default(rowScope, companion, f2, false, 2, null);
            } else {
                mutableState = mutableState2;
                companion = companion3;
                modifierM608width3ABfNKs = SizeKt.m608width3ABfNKs(companion, Dp.m4370constructorimpl(f3));
            }
            Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(modifierM608width3ABfNKs, Dp.m4370constructorimpl(38));
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion2.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.cxh
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return lxh.S(mutableState, (IntSize) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Modifier modifierOnSizeChanged = OnRemeasuredModifierKt.onSizeChanged(modifierM589height3ABfNKs, (Function1) objRememberedValue2);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            Alignment.Companion companion4 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion4.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion5.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierOnSizeChanged);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion5.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion5.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion5.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            float fMo301toDpu2uoSUM = ((Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity())).mo301toDpu2uoSUM(Q(mutableState) * 0.9f);
            float f4 = 20;
            float f5 = 2;
            Modifier modifierAlign = boxScopeInstance.align(BackgroundKt.m201backgroundbw27NRU(SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(companion, fMo301toDpu2uoSUM), Dp.m4370constructorimpl(f4)), ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_km_pace_bar_bg, composerStartRestartGroup, 0), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f5))), align);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(companion4.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion5.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierAlign);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRememberBoxMeasurePolicy2, companion5.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion5.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion5.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxKt.Box(boxScopeInstance.align(BackgroundKt.m201backgroundbw27NRU(SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(companion, Dp.m4370constructorimpl(fMo301toDpu2uoSUM * f)), Dp.m4370constructorimpl(f4)), ColorKt.Color(z ? 4294937625L : 4280929640L), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f5))), companion4.getCenterStart()), composerStartRestartGroup, 0);
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(text, boxScopeInstance.align(PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(6), 0.0f, 0.0f, 0.0f, 14, null), companion4.getCenterStart()), ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_km_pace_bar_text, composerStartRestartGroup, 0), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m4255boximpl(TextAlign.INSTANCE.m4267getStarte0LSkKk()), 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ((i3 >> 3) & 14) | ConfigPackage.FRAME_SIZE_4, ConfigPackage.FRAME_SIZE_4, 122352);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.dxh
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return lxh.T(rowScope, text, z, f, f2, f3, align, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final int Q(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    public static final void R(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    public static final Unit S(MutableState mutableState, IntSize intSize) {
        R(mutableState, IntSize.m4540getWidthimpl(intSize.getPackedValue()));
        return Unit.INSTANCE;
    }

    public static final Unit T(RowScope rowScope, String str, boolean z, float f, float f2, float f3, Alignment alignment, int i, Composer composer, int i2) {
        P(rowScope, str, z, f, f2, f3, alignment, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void U(@NotNull final RowScope rowScope, @NotNull final String text, final float f, final float f2, @NotNull final Alignment align, @Nullable Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(rowScope, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(align, "align");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1725220378);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(rowScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(text) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changed(f) ? 256 : 128;
        }
        if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
            i2 |= composerStartRestartGroup.changed(f2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(align) ? 16384 : 8192;
        }
        int i3 = i2;
        if ((i3 & 9363) == 9362 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1725220378, i3, -1, "com.heytap.sports.record.details.widget.SegmentTableTextContent (SegmentCompose.kt:662)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(f > 0.0f ? RowScope.weight$default(rowScope, companion, f, false, 2, null) : SizeKt.m608width3ABfNKs(companion, Dp.m4370constructorimpl(f2)), Dp.m4370constructorimpl(38));
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM589height3ABfNKs);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(text, BoxScopeInstance.INSTANCE.align(companion, align), ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_segment_table_content_text, composerStartRestartGroup, 0), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ((i3 >> 3) & 14) | ConfigPackage.FRAME_SIZE_4, ConfigPackage.FRAME_SIZE_4, 122864);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.bxh
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return lxh.V(rowScope, text, f, f2, align, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit V(RowScope rowScope, String str, float f, float f2, Alignment alignment, int i, Composer composer, int i2) {
        U(rowScope, str, f, f2, alignment, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0096  */
    @Composable
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Map<SegmentTableColumnType, Float> W(@NotNull List<? extends List<SegmentItem>> itemList, @Nullable Composer composer, int i) {
        float fMeasureText;
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(670503459, i, -1, "com.heytap.sports.record.details.widget.calculateWidth (SegmentCompose.kt:732)");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List list = (List) CollectionsKt.first((List) itemList);
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(((Density) composer.consume(CompositionLocalsKt.getLocalDensity())).mo304toPxR2X_6o(TextUnitKt.getSp(14.0f)));
        composer.startReplaceGroup(108742523);
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            SegmentTableColumnType columnType = ((SegmentItem) list.get(i2)).getColumnType();
            Integer num = b.get(columnType);
            Intrinsics.checkNotNull(num);
            float fMeasureText2 = (textPaint.measureText(StringResources_androidKt.stringResource(num.intValue(), composer, 0)) / ((Density) composer.consume(CompositionLocalsKt.getLocalDensity())).getDensity()) + 0.5f;
            if (linkedHashMap.get(columnType) != null) {
                Object obj = linkedHashMap.get(columnType);
                Intrinsics.checkNotNull(obj);
                if (((Number) obj).floatValue() < fMeasureText2) {
                    linkedHashMap.put(columnType, Float.valueOf(fMeasureText2));
                }
            }
        }
        composer.endReplaceGroup();
        textPaint.setTextSize(((Density) composer.consume(CompositionLocalsKt.getLocalDensity())).mo304toPxR2X_6o(TextUnitKt.getSp(12.0f)));
        composer.startReplaceGroup(108758926);
        Iterator<T> it = itemList.iterator();
        while (it.hasNext()) {
            List<SegmentItem> list2 = (List) it.next();
            composer.startReplaceGroup(108759881);
            for (SegmentItem segmentItem : list2) {
                SegmentTableColumnType columnType2 = segmentItem.getColumnType();
                if (columnType2 == SegmentTableColumnType.AVG_PACE) {
                    composer.startReplaceGroup(-1974248681);
                    composer.endReplaceGroup();
                    fMeasureText = 76.0f;
                } else {
                    composer.startReplaceGroup(-1974187363);
                    fMeasureText = (textPaint.measureText(segmentItem.b().invoke(eq3.d(composer, 0))) / ((Density) composer.consume(CompositionLocalsKt.getLocalDensity())).getDensity()) + 0.5f;
                    composer.endReplaceGroup();
                }
                if (linkedHashMap.get(columnType2) != null) {
                    Object obj2 = linkedHashMap.get(columnType2);
                    Intrinsics.checkNotNull(obj2);
                    if (((Number) obj2).floatValue() < fMeasureText) {
                    }
                }
                linkedHashMap.put(columnType2, Float.valueOf(fMeasureText));
            }
            composer.endReplaceGroup();
        }
        composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return linkedHashMap;
    }

    @NotNull
    public static final List<Integer> X() {
        return a;
    }

    @NotNull
    public static final List<SegmentTableColumnType> Y(int i) {
        if (i != 42 && i != 35) {
            if (i == 32) {
                return CollectionsKt.listOf((Object[]) new SegmentTableColumnType[]{SegmentTableColumnType.SEGMENT, SegmentTableColumnType.DURATION, SegmentTableColumnType.STEPS, SegmentTableColumnType.CADENCE, SegmentTableColumnType.AVG_HEART_RATE, SegmentTableColumnType.MAX_HEART_RATE});
            }
            if (i == 33) {
                return CollectionsKt.listOf((Object[]) new SegmentTableColumnType[]{SegmentTableColumnType.SEGMENT, SegmentTableColumnType.DURATION, SegmentTableColumnType.STROKES_COUNT, SegmentTableColumnType.AVG_PADDLE, SegmentTableColumnType.AVG_HEART_RATE, SegmentTableColumnType.MAX_HEART_RATE});
            }
            if (i != 201 && i != 202 && i != 204 && i != 232 && i != 205 && i != 206 && i != 207 && i != 208 && i != 209 && i != 210 && i != 211 && i != 213 && i != 214 && i != 215 && i != 216 && i != 217 && i != 218 && i != 219 && i != 220 && i != 222 && i != 223 && i != 224 && i != 225 && i != 227 && i != 228 && i != 229 && i != 230) {
                if (i == 909) {
                    List<SegmentTableColumnType> mutableList = CollectionsKt.toMutableList((Collection) d);
                    mutableList.add(SegmentTableColumnType.AVG_STEP_RATE);
                    mutableList.add(SegmentTableColumnType.AVG_STRIDE);
                    mutableList.add(SegmentTableColumnType.CALORIES);
                    mutableList.add(SegmentTableColumnType.MAX_HEART_RATE);
                    return mutableList;
                }
                if (e.contains(Integer.valueOf(i))) {
                    List<SegmentTableColumnType> mutableList2 = CollectionsKt.toMutableList((Collection) d);
                    mutableList2.add(SegmentTableColumnType.AVG_STEP_RATE);
                    mutableList2.add(SegmentTableColumnType.AVG_STRIDE);
                    mutableList2.add(SegmentTableColumnType.CLIMB);
                    mutableList2.add(SegmentTableColumnType.DECLINE);
                    mutableList2.add(SegmentTableColumnType.MAX_HEART_RATE);
                    return mutableList2;
                }
                if (i == 1 || i == 41) {
                    List<SegmentTableColumnType> mutableList3 = CollectionsKt.toMutableList((Collection) d);
                    mutableList3.add(SegmentTableColumnType.AVG_STEP_RATE);
                    mutableList3.add(SegmentTableColumnType.AVG_STRIDE);
                    mutableList3.add(SegmentTableColumnType.CLIMB);
                    mutableList3.add(SegmentTableColumnType.DECLINE);
                    mutableList3.add(SegmentTableColumnType.MAX_HEART_RATE);
                    return mutableList3;
                }
                if (i == 3) {
                    return CollectionsKt.listOf((Object[]) new SegmentTableColumnType[]{SegmentTableColumnType.SEGMENT, SegmentTableColumnType.DISTANCE, SegmentTableColumnType.DURATION, SegmentTableColumnType.AVG_SPEED, SegmentTableColumnType.AVG_HEART_RATE, SegmentTableColumnType.CLIMB, SegmentTableColumnType.DECLINE, SegmentTableColumnType.MAX_SPEED, SegmentTableColumnType.MAX_HEART_RATE});
                }
                if (i == 34) {
                    return c;
                }
                if (i == 36) {
                    List<SegmentTableColumnType> mutableList4 = CollectionsKt.toMutableList((Collection) d);
                    mutableList4.add(SegmentTableColumnType.AVG_STEP_RATE);
                    mutableList4.add(SegmentTableColumnType.AVG_STRIDE);
                    mutableList4.add(SegmentTableColumnType.CLIMB);
                    mutableList4.add(SegmentTableColumnType.DECLINE);
                    mutableList4.add(SegmentTableColumnType.MAX_HEART_RATE);
                    return mutableList4;
                }
                if (i == 37) {
                    List<SegmentTableColumnType> mutableList5 = CollectionsKt.toMutableList((Collection) d);
                    mutableList5.add(SegmentTableColumnType.AVG_STEP_RATE);
                    mutableList5.add(SegmentTableColumnType.AVG_STRIDE);
                    mutableList5.add(SegmentTableColumnType.CLIMB);
                    mutableList5.add(SegmentTableColumnType.DECLINE);
                    mutableList5.add(SegmentTableColumnType.MAX_HEART_RATE);
                    return mutableList5;
                }
                if (i == 506) {
                    List<SegmentTableColumnType> mutableList6 = CollectionsKt.toMutableList((Collection) d);
                    mutableList6.add(SegmentTableColumnType.AVG_STEP_RATE);
                    mutableList6.add(SegmentTableColumnType.AVG_STRIDE);
                    mutableList6.add(SegmentTableColumnType.CLIMB);
                    mutableList6.add(SegmentTableColumnType.DECLINE);
                    mutableList6.add(SegmentTableColumnType.MAX_HEART_RATE);
                    return mutableList6;
                }
                if (i == 31) {
                    return CollectionsKt.listOf((Object[]) new SegmentTableColumnType[]{SegmentTableColumnType.SEGMENT, SegmentTableColumnType.DURATION, SegmentTableColumnType.ACTIVE_DURATION, SegmentTableColumnType.SWINGS, SegmentTableColumnType.AVG_HEART_RATE, SegmentTableColumnType.OVERHAND, SegmentTableColumnType.UNDERHAND, SegmentTableColumnType.FOREHAND, SegmentTableColumnType.BACKHAND, SegmentTableColumnType.MAX_SWINGS_SPEED});
                }
                if (i != 601 && i != 602 && i != 8 && i != 603 && i != 604 && i != 605 && i != 606 && i != 607 && i != 608 && i != 609) {
                    if (i == 610) {
                        return CollectionsKt.listOf((Object[]) new SegmentTableColumnType[]{SegmentTableColumnType.SEGMENT, SegmentTableColumnType.DURATION, SegmentTableColumnType.ACTIVE_DURATION, SegmentTableColumnType.TOTAL_BATTING, SegmentTableColumnType.AVG_HEART_RATE, SegmentTableColumnType.TENNIS_FOREHAND, SegmentTableColumnType.TENNIS_BACKHAND, SegmentTableColumnType.TENNIS_SERVE, SegmentTableColumnType.MAX_HEART_RATE});
                    }
                    if (i == 611) {
                        return c;
                    }
                    if (i == 612) {
                        return CollectionsKt.listOf((Object[]) new SegmentTableColumnType[]{SegmentTableColumnType.SEGMENT, SegmentTableColumnType.DURATION, SegmentTableColumnType.ACTIVE_DURATION, SegmentTableColumnType.PICKLEBALL_TOTAL_BATTING, SegmentTableColumnType.AVG_HEART_RATE, SegmentTableColumnType.PICKLEBALL_FOREHAND, SegmentTableColumnType.PICKLEBALL_BACKHAND, SegmentTableColumnType.MAX_HEART_RATE});
                    }
                    if (i == 613) {
                        return CollectionsKt.listOf((Object[]) new SegmentTableColumnType[]{SegmentTableColumnType.SEGMENT, SegmentTableColumnType.DURATION, SegmentTableColumnType.ACTIVE_DURATION, SegmentTableColumnType.PADEL_TENNIS_TOTAL_BATTING, SegmentTableColumnType.AVG_HEART_RATE, SegmentTableColumnType.PADEL_TENNIS_FOREHAND, SegmentTableColumnType.PADEL_TENNIS_BACKHAND, SegmentTableColumnType.MAX_HEART_RATE});
                    }
                    if (i == 705) {
                        return CollectionsKt.listOf((Object[]) new SegmentTableColumnType[]{SegmentTableColumnType.SEGMENT, SegmentTableColumnType.SKI_DISTANCE, SegmentTableColumnType.SKI_DURATION, SegmentTableColumnType.AVG_SPEED, SegmentTableColumnType.AVG_HEART_RATE, SegmentTableColumnType.MAX_SPEED, SegmentTableColumnType.MAX_HEART_RATE});
                    }
                    if (i == 905) {
                        return CollectionsKt.listOf((Object[]) new SegmentTableColumnType[]{SegmentTableColumnType.SEGMENT, SegmentTableColumnType.DURATION, SegmentTableColumnType.DISTANCE, SegmentTableColumnType.AVG_HEART_RATE, SegmentTableColumnType.CALORIES, SegmentTableColumnType.MAX_HEART_RATE});
                    }
                    if (i == 908) {
                        return CollectionsKt.listOf((Object[]) new SegmentTableColumnType[]{SegmentTableColumnType.SEGMENT, SegmentTableColumnType.DURATION, SegmentTableColumnType.JUMPS, SegmentTableColumnType.AVG_ROPE_SKIPPING_SPEED, SegmentTableColumnType.AVG_HEART_RATE, SegmentTableColumnType.MAX_HEART_RATE});
                    }
                    if (i == 7) {
                        return CollectionsKt.listOf((Object[]) new SegmentTableColumnType[]{SegmentTableColumnType.TRIP, SegmentTableColumnType.GROUP, SegmentTableColumnType.SWIM_DISTANCE, SegmentTableColumnType.SWIM_DURATION, SegmentTableColumnType.AVG_PACE, SegmentTableColumnType.AVG_HEART_RATE, SegmentTableColumnType.SWIM_STROKE, SegmentTableColumnType.SWIM_SWOLF, SegmentTableColumnType.CALORIES, SegmentTableColumnType.MAX_HEART_RATE});
                    }
                    if (i == 809) {
                        return CollectionsKt.listOf((Object[]) new SegmentTableColumnType[]{SegmentTableColumnType.SWIM_SEGMENT, SegmentTableColumnType.SWIM_DISTANCE, SegmentTableColumnType.SWIM_DURATION, SegmentTableColumnType.AVG_PACE, SegmentTableColumnType.AVG_HEART_RATE, SegmentTableColumnType.SWIM_STROKE, SegmentTableColumnType.CALORIES, SegmentTableColumnType.MAX_HEART_RATE});
                    }
                    if (i == 5) {
                        return CollectionsKt.listOf((Object[]) new SegmentTableColumnType[]{SegmentTableColumnType.SEGMENT, SegmentTableColumnType.DURATION, SegmentTableColumnType.FLOORS, SegmentTableColumnType.CALORIES, SegmentTableColumnType.AVG_HEART_RATE, SegmentTableColumnType.MAX_HEART_RATE});
                    }
                    f2b.g("SegmentCompose", "getColumnList sportMode(" + i + ") unsupported!");
                    return CollectionsKt.emptyList();
                }
                return c;
            }
            return c;
        }
        return c;
    }

    public static final String Z(Integer num, Resources resources) throws Resources.NotFoundException {
        if (num != null && num.intValue() == 1) {
            String string = resources.getString(com.heytap.sports.R$string.sports_interval_training_training);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (num != null && num.intValue() == 2) {
            String string2 = resources.getString(com.heytap.sports.R$string.sports_interval_training_recovery);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        if (num != null && num.intValue() == 3) {
            String string3 = resources.getString(com.heytap.sports.R$string.sports_interval_training_warmup);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return string3;
        }
        if (num == null || num.intValue() != 4) {
            return "";
        }
        String string4 = resources.getString(com.heytap.sports.R$string.sports_interval_training_relax);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        return string4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v101, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v103, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v104 */
    /* JADX WARN: Type inference failed for: r2v107, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v108 */
    /* JADX WARN: Type inference failed for: r2v109 */
    /* JADX WARN: Type inference failed for: r2v110 */
    /* JADX WARN: Type inference failed for: r2v111 */
    /* JADX WARN: Type inference failed for: r2v112 */
    /* JADX WARN: Type inference failed for: r2v113 */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v17, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v19, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v21, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v23, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v25, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v27, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v28, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v30, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v32, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v34, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v37, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v40, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v42, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v44, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v46, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v48, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v50, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v53, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v56, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v57, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v59, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v62, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v64, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v66, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v68, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v70, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v72, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v74, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v76, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v80, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v82, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v84, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v88, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v90, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v94, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v96, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v98, types: [java.util.List] */
    @NotNull
    public static final List<List<SegmentItem>> a0(@NotNull List<? extends SegmentTableColumnType> columnList, @NotNull Map<String, ? extends List<Integer>> map, boolean z, final boolean z2) {
        SegmentItem segmentItem;
        ?? arrayList;
        SegmentTableColumnType segmentTableColumnType;
        Iterator it;
        Map<String, ? extends List<Integer>> segData = map;
        Intrinsics.checkNotNullParameter(columnList, "columnList");
        Intrinsics.checkNotNullParameter(segData, "segData");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList2 = new ArrayList(segData.size());
        Iterator<Map.Entry<String, ? extends List<Integer>>> it2 = segData.entrySet().iterator();
        while (it2.hasNext()) {
            arrayList2.add(Integer.valueOf(it2.next().getValue().size()));
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            if (((Number) obj).intValue() != 0) {
                arrayList3.add(obj);
            }
        }
        int iIntValue = arrayList3.isEmpty() ? 0 : ((Number) CollectionsKt.minOrThrow((Iterable<Double>) arrayList3)).intValue();
        List<? extends SegmentTableColumnType> list = columnList;
        for (SegmentTableColumnType segmentTableColumnType2 : list) {
            switch (a.$EnumSwitchMapping$0[segmentTableColumnType2.ordinal()]) {
                case 1:
                    if (z) {
                        arrayList = I0(segData, "interType", segmentTableColumnType2, new Function3() { // from class: com.oplus.aiunit.vision.awh
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                return lxh.b0(((Integer) obj2).intValue(), ((Integer) obj3).intValue(), (Resources) obj4);
                            }
                        });
                        break;
                    } else {
                        arrayList = new ArrayList(iIntValue);
                        for (final int i = 0; i < iIntValue; i++) {
                            arrayList.add(new SegmentItem(segmentTableColumnType2, false, AudioStats.AUDIO_AMPLITUDE_NONE, new Function1() { // from class: com.oplus.aiunit.vision.cwh
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return lxh.c0(i, (Resources) obj2);
                                }
                            }, 6, null));
                        }
                        break;
                    }
                case 2:
                case 3:
                    arrayList = I0(segData, "swimType", segmentTableColumnType2, new Function3() { // from class: com.oplus.aiunit.vision.nwh
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                            return lxh.d0(((Integer) obj2).intValue(), ((Integer) obj3).intValue(), (Resources) obj4);
                        }
                    });
                    break;
                case 4:
                    arrayList = I0(segData, "swimType", segmentTableColumnType2, new Function3() { // from class: com.oplus.aiunit.vision.owh
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                            return lxh.e0(((Integer) obj2).intValue(), ((Integer) obj3).intValue(), (Resources) obj4);
                        }
                    });
                    break;
                case 5:
                    arrayList = I0(segData, z2 ? "distance" : "distanceBs", segmentTableColumnType2, new Function3() { // from class: com.oplus.aiunit.vision.pwh
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                            return lxh.f0(z2, ((Integer) obj2).intValue(), ((Integer) obj3).intValue(), (Resources) obj4);
                        }
                    });
                    break;
                case 6:
                    arrayList = I0(segData, z2 ? "distance" : "distanceBs", segmentTableColumnType2, new Function3() { // from class: com.oplus.aiunit.vision.qwh
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                            return lxh.g0(z2, ((Integer) obj2).intValue(), ((Integer) obj3).intValue(), (Resources) obj4);
                        }
                    });
                    break;
                case 7:
                    arrayList = I0(segData, "duration", segmentTableColumnType2, new Function3() { // from class: com.oplus.aiunit.vision.rwh
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                            return lxh.h0(((Integer) obj2).intValue(), ((Integer) obj3).intValue(), (Resources) obj4);
                        }
                    });
                    break;
                case 8:
                    arrayList = I0(segData, "cal", segmentTableColumnType2, new Function3() { // from class: com.oplus.aiunit.vision.swh
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                            return lxh.i0(z2, ((Integer) obj2).intValue(), ((Integer) obj3).intValue(), (Resources) obj4);
                        }
                    });
                    break;
                case 9:
                    arrayList = new ArrayList();
                    List<Integer> list2 = segData.get(z2 ? RecordCombinedLineChart.KEY_PACE : "paceBs");
                    if (list2 != null) {
                        List<Integer> list3 = list2;
                        double dIntValue = ((Number) CollectionsKt.maxOrThrow((Iterable<Double>) list3)).intValue();
                        ArrayList arrayList4 = new ArrayList();
                        for (Object obj2 : list3) {
                            if (((Number) obj2).intValue() > 0) {
                                arrayList4.add(obj2);
                            }
                        }
                        Integer num = (Integer) CollectionsKt.minOrNull((Iterable) arrayList4);
                        int iIntValue2 = num != null ? num.intValue() : 0;
                        Iterator it3 = list3.iterator();
                        while (it3.hasNext()) {
                            final int iIntValue3 = ((Number) it3.next()).intValue();
                            boolean z3 = iIntValue2 != 0 && iIntValue3 == iIntValue2;
                            double d2 = AudioStats.AUDIO_AMPLITUDE_NONE;
                            if (dIntValue > AudioStats.AUDIO_AMPLITUDE_NONE) {
                                segmentTableColumnType = segmentTableColumnType2;
                                it = it3;
                                d2 = iIntValue3 / dIntValue;
                            } else {
                                segmentTableColumnType = segmentTableColumnType2;
                                it = it3;
                            }
                            SegmentTableColumnType segmentTableColumnType3 = segmentTableColumnType;
                            segmentTableColumnType2 = segmentTableColumnType3;
                            arrayList.add(new SegmentItem(segmentTableColumnType3, z3, d2, new Function1() { // from class: com.oplus.aiunit.vision.twh
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj3) {
                                    return lxh.j0(iIntValue3, (Resources) obj3);
                                }
                            }));
                            it3 = it;
                        }
                        break;
                    }
                    break;
                case 10:
                    arrayList = I0(segData, "avgHr", segmentTableColumnType2, new Function3() { // from class: com.oplus.aiunit.vision.uwh
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj3, Object obj4, Object obj5) {
                            return lxh.k0(((Integer) obj3).intValue(), ((Integer) obj4).intValue(), (Resources) obj5);
                        }
                    });
                    break;
                case 11:
                    arrayList = I0(segData, "maxHr", segmentTableColumnType2, new Function3() { // from class: com.oplus.aiunit.vision.lwh
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj3, Object obj4, Object obj5) {
                            return lxh.l0(((Integer) obj3).intValue(), ((Integer) obj4).intValue(), (Resources) obj5);
                        }
                    });
                    break;
                case 12:
                    arrayList = I0(segData, "avgFreq", segmentTableColumnType2, new Function3() { // from class: com.oplus.aiunit.vision.wwh
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj3, Object obj4, Object obj5) {
                            return lxh.m0(((Integer) obj3).intValue(), ((Integer) obj4).intValue(), (Resources) obj5);
                        }
                    });
                    break;
                case 13:
                    arrayList = I0(segData, z2 ? "avgStride" : "avgStrideBs", segmentTableColumnType2, new Function3() { // from class: com.oplus.aiunit.vision.exh
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj3, Object obj4, Object obj5) {
                            return lxh.n0(z2, ((Integer) obj3).intValue(), ((Integer) obj4).intValue(), (Resources) obj5);
                        }
                    });
                    break;
                case 14:
                    arrayList = I0(segData, "climbing", segmentTableColumnType2, new Function3() { // from class: com.oplus.aiunit.vision.fxh
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj3, Object obj4, Object obj5) {
                            return lxh.o0(z2, ((Integer) obj3).intValue(), ((Integer) obj4).intValue(), (Resources) obj5);
                        }
                    });
                    break;
                case 15:
                    arrayList = I0(segData, "descent", segmentTableColumnType2, new Function3() { // from class: com.oplus.aiunit.vision.gxh
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj3, Object obj4, Object obj5) {
                            return lxh.p0(z2, ((Integer) obj3).intValue(), ((Integer) obj4).intValue(), (Resources) obj5);
                        }
                    });
                    break;
                case 16:
                    arrayList = I0(segData, "repCount", segmentTableColumnType2, new Function3() { // from class: com.oplus.aiunit.vision.hxh
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj3, Object obj4, Object obj5) {
                            return lxh.q0(((Integer) obj3).intValue(), ((Integer) obj4).intValue(), (Resources) obj5);
                        }
                    });
                    break;
                case 17:
                    arrayList = I0(segData, "repSpeed", segmentTableColumnType2, new Function3() { // from class: com.oplus.aiunit.vision.ixh
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj3, Object obj4, Object obj5) {
                            return lxh.r0(((Integer) obj3).intValue(), ((Integer) obj4).intValue(), (Resources) obj5);
                        }
                    });
                    break;
                case 18:
                    arrayList = I0(segData, "repCount", segmentTableColumnType2, new Function3() { // from class: com.oplus.aiunit.vision.jxh
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj3, Object obj4, Object obj5) {
                            return lxh.s0(((Integer) obj3).intValue(), ((Integer) obj4).intValue(), (Resources) obj5);
                        }
                    });
                    break;
                case 19:
                    arrayList = I0(segData, "repSpeed", segmentTableColumnType2, new Function3() { // from class: com.oplus.aiunit.vision.kxh
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj3, Object obj4, Object obj5) {
                            return lxh.t0(((Integer) obj3).intValue(), ((Integer) obj4).intValue(), (Resources) obj5);
                        }
                    });
                    break;
                case 20:
                    arrayList = I0(segData, z2 ? RecordCombinedLineChart.KEY_SPEED : "speedBs", segmentTableColumnType2, new Function3() { // from class: com.oplus.aiunit.vision.bwh
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj3, Object obj4, Object obj5) {
                            return lxh.u0(z2, ((Integer) obj3).intValue(), ((Integer) obj4).intValue(), (Resources) obj5);
                        }
                    });
                    break;
                case 21:
                    arrayList = I0(segData, z2 ? "maxSpeed" : "maxSpeedBs", segmentTableColumnType2, new Function3() { // from class: com.oplus.aiunit.vision.dwh
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj3, Object obj4, Object obj5) {
                            return lxh.v0(z2, ((Integer) obj3).intValue(), ((Integer) obj4).intValue(), (Resources) obj5);
                        }
                    });
                    break;
                case 22:
                    arrayList = G0(segData, segmentTableColumnType2);
                    break;
                case 23:
                    arrayList = I0(segData, "repCount", segmentTableColumnType2, new Function3() { // from class: com.oplus.aiunit.vision.ewh
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj3, Object obj4, Object obj5) {
                            return lxh.w0(((Integer) obj3).intValue(), ((Integer) obj4).intValue(), (Resources) obj5);
                        }
                    });
                    break;
                case 24:
                    arrayList = I0(segData, z2 ? "skiDistance" : "skiDistanceBs", segmentTableColumnType2, new Function3() { // from class: com.oplus.aiunit.vision.fwh
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj3, Object obj4, Object obj5) {
                            return lxh.x0(z2, ((Integer) obj3).intValue(), ((Integer) obj4).intValue(), (Resources) obj5);
                        }
                    });
                    break;
                case 25:
                    arrayList = G0(segData, segmentTableColumnType2);
                    break;
                case 26:
                    arrayList = I0(segData, "repCount", segmentTableColumnType2, new Function3() { // from class: com.oplus.aiunit.vision.gwh
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj3, Object obj4, Object obj5) {
                            return lxh.y0(((Integer) obj3).intValue(), ((Integer) obj4).intValue(), (Resources) obj5);
                        }
                    });
                    break;
                case 27:
                    arrayList = I0(segData, "repCount", segmentTableColumnType2, new Function3() { // from class: com.oplus.aiunit.vision.hwh
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj3, Object obj4, Object obj5) {
                            return lxh.z0(((Integer) obj3).intValue(), ((Integer) obj4).intValue(), (Resources) obj5);
                        }
                    });
                    break;
                case 28:
                    arrayList = I0(segData, "repSpeed", segmentTableColumnType2, new Function3() { // from class: com.oplus.aiunit.vision.iwh
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj3, Object obj4, Object obj5) {
                            return lxh.A0(((Integer) obj3).intValue(), ((Integer) obj4).intValue(), (Resources) obj5);
                        }
                    });
                    break;
                case 29:
                    segData = map;
                    arrayList = J0(segData, "overHand", segmentTableColumnType2, null, 4, null);
                    break;
                case 30:
                    segData = map;
                    arrayList = J0(segData, "underHand", segmentTableColumnType2, null, 4, null);
                    break;
                case 31:
                    segData = map;
                    arrayList = J0(segData, "foreHand", segmentTableColumnType2, null, 4, null);
                    break;
                case 32:
                    arrayList = J0(segData, "backHand", segmentTableColumnType2, null, 4, null);
                    segData = map;
                    break;
                case 33:
                    arrayList = I0(segData, z2 ? "maxSpeed" : "maxSpeedBs", segmentTableColumnType2, new Function3() { // from class: com.oplus.aiunit.vision.jwh
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj3, Object obj4, Object obj5) {
                            return lxh.B0(z2, ((Integer) obj3).intValue(), ((Integer) obj4).intValue(), (Resources) obj5);
                        }
                    });
                    break;
                case 34:
                    segData = map;
                    arrayList = J0(segData, "foreHand", segmentTableColumnType2, null, 4, null);
                    break;
                case 35:
                    segData = map;
                    arrayList = J0(segData, "backHand", segmentTableColumnType2, null, 4, null);
                    break;
                case 36:
                    arrayList = J0(segData, "tennisServe", segmentTableColumnType2, null, 4, null);
                    segData = map;
                    break;
                case 37:
                    arrayList = I0(segData, "repCount", segmentTableColumnType2, new Function3() { // from class: com.oplus.aiunit.vision.kwh
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj3, Object obj4, Object obj5) {
                            return lxh.C0(((Integer) obj3).intValue(), ((Integer) obj4).intValue(), (Resources) obj5);
                        }
                    });
                    break;
                case 38:
                    segData = map;
                    arrayList = J0(segData, "foreHand", segmentTableColumnType2, null, 4, null);
                    break;
                case 39:
                    arrayList = J0(segData, "backHand", segmentTableColumnType2, null, 4, null);
                    segData = map;
                    break;
                case 40:
                    arrayList = I0(segData, "repCount", segmentTableColumnType2, new Function3() { // from class: com.oplus.aiunit.vision.mwh
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj3, Object obj4, Object obj5) {
                            return lxh.D0(((Integer) obj3).intValue(), ((Integer) obj4).intValue(), (Resources) obj5);
                        }
                    });
                    break;
                case 41:
                    segData = map;
                    arrayList = J0(segData, "foreHand", segmentTableColumnType2, null, 4, null);
                    break;
                case 42:
                    segData = map;
                    arrayList = J0(segData, "backHand", segmentTableColumnType2, null, 4, null);
                    break;
                case 43:
                    arrayList = J0(segData, "repCount", segmentTableColumnType2, null, 4, null);
                    segData = map;
                    break;
                case 44:
                    arrayList = G0(segData, segmentTableColumnType2);
                    break;
                case 45:
                    segData = map;
                    arrayList = J0(segData, "swolfValue", segmentTableColumnType2, null, 4, null);
                    break;
                case 46:
                    arrayList = J0(segData, "floors", segmentTableColumnType2, null, 4, null);
                    segData = map;
                    break;
                default:
                    arrayList = 0;
                    break;
            }
            if (arrayList != 0) {
                linkedHashMap.put(segmentTableColumnType2, arrayList);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        if (iIntValue != 0) {
            for (int i2 = 0; i2 < iIntValue; i2++) {
                ArrayList arrayList6 = new ArrayList();
                Iterator it4 = list.iterator();
                while (it4.hasNext()) {
                    List list4 = (List) linkedHashMap.get((SegmentTableColumnType) it4.next());
                    if (list4 != null && (segmentItem = (SegmentItem) CollectionsKt.getOrNull(list4, i2)) != null) {
                        arrayList6.add(segmentItem);
                    }
                }
                arrayList5.add(arrayList6);
            }
        }
        M0(columnList, arrayList5);
        return arrayList5;
    }

    public static final String b0(int i, int i2, Resources res) {
        Intrinsics.checkNotNullParameter(res, "res");
        return Z(Integer.valueOf(i2), res);
    }

    public static final String c0(int i, Resources it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return c3d.h(i + 1);
    }

    public static final String d0(int i, int i2, Resources res) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(res, "res");
        return c3d.h(i + 1) + " " + res.getString(pkg.a.u(i2));
    }

    public static final String e0(int i, int i2, Resources res) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(res, "res");
        return c3d.h(i + 1) + " " + res.getString(pkg.a.u(i2));
    }

    public static final String f0(boolean z, int i, int i2, Resources res) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(res, "res");
        String string = res.getString(z ? com.heytap.sports.R$string.sports_segment_card_table_metric_distance_unit : com.heytap.sports.R$string.sports_segment_card_table_imperial_distance_unit, xyk.a(i2 / 10000.0d));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String g0(boolean z, int i, int i2, Resources res) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(res, "res");
        int i3 = z ? i2 / 10 : (int) fwk.i(i2 / 10.0d);
        String quantityString = res.getQuantityString(z ? com.heytap.sports.R$plurals.sports_segment_card_table_metric_swim_distance_unit : com.heytap.sports.R$plurals.sports_segment_card_table_imperial_swim_distance_unit, i3, String.valueOf(i3));
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        return quantityString;
    }

    public static final String h0(int i, int i2, Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "<unused var>");
        String str = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i2 / 3600), Integer.valueOf((i2 % 3600) / 60), Integer.valueOf(i2 % 60)}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final String i0(boolean z, int i, int i2, Resources res) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(res, "res");
        String string = res.getString(z ? com.heytap.sports.R$string.sports_segment_card_table_metric_cal_unit : com.heytap.sports.R$string.sports_segment_card_table_imperial_cal_unit, c3d.h(fwk.e(i2)));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String j0(int i, Resources it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String str = String.format("%d'%02d\"", Arrays.copyOf(new Object[]{Integer.valueOf(i / 60), Integer.valueOf(i % 60)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final String k0(int i, int i2, Resources res) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(res, "res");
        String string = res.getString(com.heytap.sports.R$string.sports_segment_card_table_metric_hr_unit, c3d.h(i2));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String l0(int i, int i2, Resources res) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(res, "res");
        String string = res.getString(com.heytap.sports.R$string.sports_segment_card_table_metric_hr_unit, c3d.h(i2));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String m0(int i, int i2, Resources res) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(res, "res");
        String string = res.getString(com.heytap.sports.R$string.sports_segment_card_table_metric_step_rate_unit, c3d.h(i2));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String n0(boolean z, int i, int i2, Resources res) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(res, "res");
        String string = res.getString(z ? com.heytap.sports.R$string.sports_segment_card_table_metric_stride_unit : com.heytap.sports.R$string.sports_segment_card_table_imperial_stride_unit, z ? d3d.a(2, Math.min(300, i2) / 100.0d) : d3d.a(2, Math.min(999, i2) / 12.0d));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String o0(boolean z, int i, int i2, Resources res) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(res, "res");
        String string = res.getString(z ? com.heytap.sports.R$string.sports_segment_card_table_metric_climb_unit : com.heytap.sports.R$string.sports_segment_card_table_imperial_climb_unit, String.valueOf(z ? i2 / 10 : (int) fwk.g(i2 / 10.0d)));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String p0(boolean z, int i, int i2, Resources res) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(res, "res");
        String string = res.getString(z ? com.heytap.sports.R$string.sports_segment_card_table_metric_climb_unit : com.heytap.sports.R$string.sports_segment_card_table_imperial_climb_unit, String.valueOf(z ? i2 / 10 : (int) fwk.g(i2 / 10.0d)));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String q0(int i, int i2, Resources res) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(res, "res");
        String string = res.getString(com.heytap.sports.R$string.sports_segment_card_table_metric_elliptical_machine_steps_unit, c3d.h(i2));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String r0(int i, int i2, Resources res) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(res, "res");
        String string = res.getString(com.heytap.sports.R$string.sports_segment_card_table_metric_cadence_unit, c3d.h(i2));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String s0(int i, int i2, Resources res) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(res, "res");
        String string = res.getString(com.heytap.sports.R$string.sports_segment_card_table_metric_strokes_count_unit, c3d.h(i2));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String t0(int i, int i2, Resources res) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(res, "res");
        String string = res.getString(com.heytap.sports.R$string.sports_segment_card_table_metric_paddle_unit, c3d.h(i2));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String u0(boolean z, int i, int i2, Resources res) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(res, "res");
        int i3 = z ? com.heytap.sports.R$string.sports_segment_card_table_metric_speed_unit : com.heytap.sports.R$string.sports_segment_card_table_imperial_speed_unit;
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(i2 / 10.0d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String string = res.getString(i3, str);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String v0(boolean z, int i, int i2, Resources res) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(res, "res");
        int i3 = z ? com.heytap.sports.R$string.sports_segment_card_table_metric_speed_unit : com.heytap.sports.R$string.sports_segment_card_table_imperial_speed_unit;
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(i2 / 10.0d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String string = res.getString(i3, str);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String w0(int i, int i2, Resources res) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(res, "res");
        String string = res.getString(com.heytap.sports.R$string.sports_segment_card_table_metric_tennis_batting_unit, c3d.h(i2));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String x0(boolean z, int i, int i2, Resources res) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(res, "res");
        String string = res.getString(z ? com.heytap.sports.R$string.sports_segment_card_table_metric_distance_unit : com.heytap.sports.R$string.sports_segment_card_table_imperial_distance_unit, xyk.a(i2 / 10000.0d));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String y0(int i, int i2, Resources res) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(res, "res");
        String string = res.getString(com.heytap.sports.R$string.sports_segment_card_table_metric_badminton_swings_unit, c3d.h(i2));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String z0(int i, int i2, Resources res) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(res, "res");
        String string = res.getString(com.heytap.sports.R$string.sports_segment_card_table_metric_rope_skipping_count_unit, c3d.h(i2));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
