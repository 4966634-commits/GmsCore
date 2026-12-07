package com.heytap.sporthealth.blib.compose.chart;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewParent;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.CornerRadiusKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.StrokeJoin;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.profileinstaller.ProfileVerifier;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.ui.R$color;
import com.heytap.sporthealth.blib.compose.chart.ChartComposeKt;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.ChartDrawableData;
import com.oplus.aiunit.vision.ChartXY;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.z45;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000t\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\u001aó\u0002\u0010(\u001a\u00020!2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00102$\u0010\u0015\u001a \u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00050\u00122\u0006\u0010\u0016\u001a\u00020\u00002\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00172\u0006\u0010\u0019\u001a\u00020\u00132\b\b\u0002\u0010\u001a\u001a\u00020\u00132\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u00132\b\b\u0002\u0010\u001e\u001a\u00020\u00132\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u001f2\u0016\b\u0002\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020!\u0018\u00010\u001f2\u0016\b\u0002\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020!\u0018\u00010\u001f2\u001c\b\u0002\u0010&\u001a\u0016\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u0013\u0018\u00010$2\b\b\u0002\u0010'\u001a\u00020\u000bH\u0007¢\u0006\u0004\b(\u0010)\u001a\u001b\u0010,\u001a\u00020!*\u00020*2\u0006\u0010+\u001a\u00020\u000eH\u0002¢\u0006\u0004\b,\u0010-¨\u00067²\u0006\u000e\u0010.\u001a\u00020\u00138\n@\nX\u008a\u008e\u0002²\u0006\u001c\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00178\n@\nX\u008a\u008e\u0002²\u0006\u001a\u00101\u001a\u0010\u0012\f\u0012\n 0*\u0004\u0018\u00010\u00130\u00130\u00058\nX\u008a\u0084\u0002²\u0006\u0014\u00102\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00108\nX\u008a\u0084\u0002²\u0006\u001a\u00103\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020!\u0018\u00010\u001f8\nX\u008a\u0084\u0002²\u0006\u001a\u00104\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020!\u0018\u00010\u001f8\nX\u008a\u0084\u0002²\u0006 \u00105\u001a\u0016\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u0013\u0018\u00010$8\nX\u008a\u0084\u0002²\u0006\f\u00106\u001a\u00020\u00008\nX\u008a\u0084\u0002"}, d2 = {"", "heightDp", "Lcom/oplus/aiunit/vision/a53;", "leftDrawableData", "rightDrawableData", "", "leftAuxiliaryDrawableData", "rightAuxiliaryDrawableData", "", "yLabelCount", "xGridCount", "Landroidx/compose/ui/unit/Dp;", "leftYLabelWidthDp", "rightYLabelWidthDp", "", "showBoundaryLine", "Landroidx/compose/runtime/MutableState;", "markerIndex", "Lkotlin/Function3;", "", "", "markerLabelFormat", "offsetYDp", "Lkotlin/Pair;", "minMax", "visibleDuration", "visibleStart", "Lcom/heytap/sporthealth/blib/compose/chart/ChartScrollSnapUnit;", "scrollSnapUnit", "xLabelOffset", "xLabelInterval", "Lkotlin/Function1;", "xLabelFormat", "", "onMarkerChange", "onVisibleStartChange", "Lkotlin/Function2;", "Lcom/heytap/sporthealth/blib/compose/chart/ChartScrollDirection;", "onScrollEnd", "xLabelClipExtendDp", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(FLcom/oplus/aiunit/vision/a53;Lcom/oplus/aiunit/vision/a53;Ljava/util/List;Ljava/util/List;IIFFZLandroidx/compose/runtime/MutableState;Lkotlin/jvm/functions/Function3;FLkotlin/Pair;JJLcom/heytap/sporthealth/blib/compose/chart/ChartScrollSnapUnit;JJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;FLandroidx/compose/runtime/Composer;IIII)V", "Landroid/view/View;", "disallowIntercept", "g0", "(Landroid/view/View;Z)V", "currentVisibleStart", "snapAnimationRequest", "kotlin.jvm.PlatformType", "currentMarkerTimestamps", "currentMarkerIndexState", "currentOnMarkerChange", "currentOnVisibleStartChange", "currentOnScrollEnd", "currentMarkerHitRadiusPx", "lib_ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChartCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChartCompose.kt\ncom/heytap/sporthealth/blib/compose/chart/ChartComposeKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 10 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 11 Composer.kt\nandroidx/compose/runtime/Updater\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 13 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 14 Canvas.kt\nandroidx/core/graphics/CanvasKt\n*L\n1#1,1394:1\n154#2:1395\n154#2:1396\n154#2:1397\n154#2:1398\n154#2:1399\n154#2:1400\n174#2:1464\n174#2:1465\n154#2:1467\n174#2:1468\n154#2:1469\n154#2:1470\n174#2:1489\n154#2:1520\n154#2:1591\n154#2:1656\n174#2:1729\n174#2:1730\n174#2:1731\n174#2:1732\n174#2:1764\n154#2:1765\n154#2:1773\n154#2:1777\n154#2:1785\n154#2:1853\n154#2:1854\n154#2:1855\n154#2:1856\n154#2:1857\n174#2:1858\n174#2:1859\n154#2:1860\n74#3:1401\n74#3:1402\n74#3:1403\n1#4:1404\n1#4:1815\n1116#5,6:1405\n1116#5,6:1411\n1116#5,6:1417\n1116#5,6:1423\n1116#5,6:1429\n1116#5,6:1435\n1116#5,6:1441\n1116#5,3:1447\n1119#5,3:1454\n1116#5,6:1457\n1116#5,6:1471\n1116#5,6:1477\n1116#5,6:1483\n1116#5,6:1490\n1116#5,6:1496\n1116#5,6:1502\n1116#5,6:1508\n1116#5,6:1514\n1116#5,6:1556\n1116#5,6:1562\n1116#5,6:1568\n1116#5,6:1579\n1116#5,6:1585\n1116#5,6:1627\n1116#5,6:1633\n1116#5,6:1644\n1116#5,6:1650\n1116#5,6:1692\n1116#5,6:1698\n1116#5,6:1704\n1869#6,2:1450\n1869#6,2:1452\n1869#6,2:1727\n1563#6:1766\n1634#6,3:1767\n1878#6,3:1770\n1563#6:1774\n1634#6,2:1775\n1636#6:1778\n1563#6:1779\n1634#6,3:1780\n1878#6,2:1783\n1880#6:1786\n1563#6:1787\n1634#6,3:1788\n1573#6:1791\n1604#6,4:1792\n295#6,2:1796\n295#6,2:1798\n1617#6,9:1800\n1869#6:1809\n295#6,2:1810\n774#6:1812\n865#6,2:1813\n1870#6:1816\n1626#6:1817\n774#6:1818\n865#6,2:1819\n774#6:1821\n865#6:1822\n1761#6,3:1823\n866#6:1826\n1563#6:1827\n1634#6,3:1828\n774#6:1831\n865#6,2:1832\n1869#6,2:1834\n1869#6,2:1836\n1869#6,2:1845\n1869#6,2:1847\n295#6,2:1849\n295#6,2:1851\n1878#6,3:1861\n51#7:1463\n58#7:1466\n68#8,6:1521\n74#8:1555\n78#8:1578\n68#8,6:1592\n74#8:1626\n78#8:1643\n68#8,6:1657\n74#8:1691\n78#8:1714\n78#9,11:1527\n91#9:1577\n78#9,11:1598\n91#9:1642\n78#9,11:1663\n91#9:1713\n456#10,8:1538\n464#10,3:1552\n467#10,3:1574\n456#10,8:1609\n464#10,3:1623\n467#10,3:1639\n456#10,8:1674\n464#10,3:1688\n467#10,3:1710\n3737#11,6:1546\n3737#11,6:1617\n3737#11,6:1682\n81#12:1715\n107#12,2:1716\n81#12:1718\n107#12,2:1719\n81#12:1721\n81#12:1722\n81#12:1723\n81#12:1724\n81#12:1725\n81#12:1726\n215#13,8:1733\n262#13,8:1741\n238#13:1749\n262#13,11:1750\n270#13,3:1761\n30#14,7:1838\n*S KotlinDebug\n*F\n+ 1 ChartCompose.kt\ncom/heytap/sporthealth/blib/compose/chart/ChartComposeKt\n*L\n177#1:1395\n179#1:1396\n244#1:1397\n251#1:1398\n253#1:1399\n255#1:1400\n352#1:1464\n353#1:1465\n358#1:1467\n363#1:1468\n367#1:1469\n378#1:1470\n479#1:1489\n1265#1:1520\n1320#1:1591\n1375#1:1656\n958#1:1729\n959#1:1730\n960#1:1731\n965#1:1732\n709#1:1764\n737#1:1765\n758#1:1773\n765#1:1777\n841#1:1785\n1146#1:1853\n1147#1:1854\n1148#1:1855\n1149#1:1856\n1159#1:1857\n1174#1:1858\n1175#1:1859\n1186#1:1860\n258#1:1401\n259#1:1402\n260#1:1403\n866#1:1815\n266#1:1405,6\n279#1:1411,6\n292#1:1417,6\n306#1:1423,6\n315#1:1429,6\n328#1:1435,6\n330#1:1441,6\n333#1:1447,3\n333#1:1454,3\n349#1:1457,6\n416#1:1471,6\n433#1:1477,6\n461#1:1483,6\n480#1:1490,6\n491#1:1496,6\n702#1:1502,6\n1240#1:1508,6\n1249#1:1514,6\n1279#1:1556,6\n1278#1:1562,6\n1277#1:1568,6\n1304#1:1579,6\n1313#1:1585,6\n1334#1:1627,6\n1330#1:1633,6\n1359#1:1644,6\n1368#1:1650,6\n1391#1:1692,6\n1390#1:1698,6\n1386#1:1704,6\n335#1:1450,2\n336#1:1452,2\n813#1:1727,2\n742#1:1766\n742#1:1767,3\n745#1:1770,3\n763#1:1774\n763#1:1775,2\n763#1:1778\n835#1:1779\n835#1:1780,3\n838#1:1783,2\n838#1:1786\n850#1:1787\n850#1:1788,3\n853#1:1791\n853#1:1792,4\n864#1:1796,2\n865#1:1798,2\n866#1:1800,9\n866#1:1809\n867#1:1810,2\n868#1:1812\n868#1:1813,2\n866#1:1816\n866#1:1817\n890#1:1818\n890#1:1819,2\n891#1:1821\n891#1:1822\n892#1:1823,3\n891#1:1826\n896#1:1827\n896#1:1828,3\n900#1:1831\n900#1:1832,2\n901#1:1834,2\n904#1:1836,2\n1128#1:1845,2\n1129#1:1847,2\n1138#1:1849,2\n1139#1:1851,2\n1200#1:1861,3\n350#1:1463\n353#1:1466\n1263#1:1521,6\n1263#1:1555\n1263#1:1578\n1318#1:1592,6\n1318#1:1626\n1318#1:1643\n1373#1:1657,6\n1373#1:1691\n1373#1:1714\n1263#1:1527,11\n1263#1:1577\n1318#1:1598,11\n1318#1:1642\n1373#1:1663,11\n1373#1:1713\n1263#1:1538,8\n1263#1:1552,3\n1263#1:1574,3\n1318#1:1609,8\n1318#1:1623,3\n1318#1:1639,3\n1373#1:1674,8\n1373#1:1688,3\n1373#1:1710,3\n1263#1:1546,6\n1318#1:1617,6\n1373#1:1682,6\n328#1:1715\n328#1:1716,2\n330#1:1718\n330#1:1719,2\n342#1:1721\n343#1:1722\n344#1:1723\n345#1:1724\n346#1:1725\n368#1:1726\n1069#1:1733,8\n1069#1:1741,8\n1103#1:1749\n1103#1:1750,11\n1069#1:1761,3\n934#1:1838,7\n*E\n"})
/* loaded from: classes10.dex */
public final class ChartComposeKt {

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000b*\u0001\u0000\b\u008a\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001a\u001a\u0004\b\u0017\u0010\u000e¨\u0006\u001b"}, d2 = {"com/heytap/sporthealth/blib/compose/chart/ChartComposeKt$a", "", "", "", "lines", "Landroidx/compose/ui/geometry/Rect;", "bounds", "", "colorArgb", "<init>", "(Ljava/util/List;Landroidx/compose/ui/geometry/Rect;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "c", "()Ljava/util/List;", "b", "Landroidx/compose/ui/geometry/Rect;", "()Landroidx/compose/ui/geometry/Rect;", "I", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sporthealth.blib.compose.chart.ChartComposeKt$a, reason: from toString */
    public static final /* data */ class RightAuxiliaryLabelEntry {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<String> lines;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Rect bounds;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int colorArgb;

        public RightAuxiliaryLabelEntry(List<String> lines, Rect bounds, int i) {
            Intrinsics.checkNotNullParameter(lines, "lines");
            Intrinsics.checkNotNullParameter(bounds, "bounds");
            this.lines = lines;
            this.bounds = bounds;
            this.colorArgb = i;
        }

        /* renamed from: a, reason: from getter */
        public final Rect getBounds() {
            return this.bounds;
        }

        /* renamed from: b, reason: from getter */
        public final int getColorArgb() {
            return this.colorArgb;
        }

        public final List<String> c() {
            return this.lines;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RightAuxiliaryLabelEntry)) {
                return false;
            }
            RightAuxiliaryLabelEntry rightAuxiliaryLabelEntry = (RightAuxiliaryLabelEntry) other;
            return Intrinsics.areEqual(this.lines, rightAuxiliaryLabelEntry.lines) && Intrinsics.areEqual(this.bounds, rightAuxiliaryLabelEntry.bounds) && this.colorArgb == rightAuxiliaryLabelEntry.colorArgb;
        }

        public int hashCode() {
            return (((this.lines.hashCode() * 31) + this.bounds.hashCode()) * 31) + Integer.hashCode(this.colorArgb);
        }

        public String toString() {
            return "RightAuxiliaryLabelEntry(lines=" + this.lines + ", bounds=" + this.bounds + ", colorArgb=" + this.colorArgb + ")";
        }
    }

    @Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\r*\u0001\u0000\b\u008a\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001a\u001a\u0004\b\u0014\u0010\u001bR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001c\u001a\u0004\b\u0017\u0010\u001d¨\u0006\u001e"}, d2 = {"com/heytap/sporthealth/blib/compose/chart/ChartComposeKt$b", "", "", "index", "", "text", "", "baseline", "Landroidx/compose/ui/geometry/Rect;", "bounds", "<init>", "(ILjava/lang/String;FLandroidx/compose/ui/geometry/Rect;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "c", "b", "Ljava/lang/String;", "d", UserInfo.SEX_FEMALE, "()F", "Landroidx/compose/ui/geometry/Rect;", "()Landroidx/compose/ui/geometry/Rect;", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sporthealth.blib.compose.chart.ChartComposeKt$b, reason: from toString */
    public static final /* data */ class RightAxisLabelEntry {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int index;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String text;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final float baseline;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Rect bounds;

        public RightAxisLabelEntry(int i, String text, float f, Rect bounds) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(bounds, "bounds");
            this.index = i;
            this.text = text;
            this.baseline = f;
            this.bounds = bounds;
        }

        /* renamed from: a, reason: from getter */
        public final float getBaseline() {
            return this.baseline;
        }

        /* renamed from: b, reason: from getter */
        public final Rect getBounds() {
            return this.bounds;
        }

        /* renamed from: c, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        /* renamed from: d, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RightAxisLabelEntry)) {
                return false;
            }
            RightAxisLabelEntry rightAxisLabelEntry = (RightAxisLabelEntry) other;
            return this.index == rightAxisLabelEntry.index && Intrinsics.areEqual(this.text, rightAxisLabelEntry.text) && Float.compare(this.baseline, rightAxisLabelEntry.baseline) == 0 && Intrinsics.areEqual(this.bounds, rightAxisLabelEntry.bounds);
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.index) * 31) + this.text.hashCode()) * 31) + Float.hashCode(this.baseline)) * 31) + this.bounds.hashCode();
        }

        public String toString() {
            return "RightAxisLabelEntry(index=" + this.index + ", text=" + this.text + ", baseline=" + this.baseline + ", bounds=" + this.bounds + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ChartScrollSnapUnit.values().length];
            try {
                iArr[ChartScrollSnapUnit.MILLISECOND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ChartScrollSnapUnit.SECOND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ChartScrollSnapUnit.MINUTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ChartScrollSnapUnit.HOUR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ChartScrollSnapUnit.DAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ChartScrollSnapUnit.MONTH.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final boolean A(float f, Rect rect, float f2) {
        return f2 + f >= rect.getLeft() && f2 - f <= rect.getRight();
    }

    public static final boolean B(long j, long j2, MutableState<Long> mutableState, long j3) {
        return j3 + j >= k(mutableState) && j3 - j <= j2;
    }

    public static final boolean C(Rect rect, long j, long j2) {
        return Math.max(Offset.m1818getXimpl(j), Offset.m1818getXimpl(j2)) >= rect.getLeft() && Math.min(Offset.m1818getXimpl(j), Offset.m1818getXimpl(j2)) <= rect.getRight();
    }

    public static final boolean D(long j, MutableState<Long> mutableState, ChartXY chartXY, ChartXY chartXY2) {
        return Math.max(chartXY.getX(), chartXY2.getX()) >= k(mutableState) && Math.min(chartXY.getX(), chartXY2.getX()) <= j;
    }

    public static final void E(Paint paint, Paint.FontMetrics fontMetrics, DrawScope drawScope, float f, float f2, List<String> list, float f3, int i) {
        int color = paint.getColor();
        paint.setColor(i);
        float f4 = f3 - fontMetrics.top;
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            AndroidCanvas_androidKt.getNativeCanvas(drawScope.getDrawContext().getCanvas()).drawText((String) it.next(), f, f4, paint);
            f4 += f2;
        }
        paint.setColor(color);
    }

    public static final boolean F(Rect rect, Rect rect2) {
        return rect.getBottom() > rect2.getTop() && rect.getTop() < rect2.getBottom();
    }

    public static final float G(boolean z, List<Float> list, int i, float f, Paint.FontMetrics fontMetrics) {
        if (!z) {
            return f - ((fontMetrics.top + fontMetrics.bottom) / 2.0f);
        }
        Intrinsics.checkNotNull(list);
        return f + list.get(i).floatValue();
    }

    public static final float H(Rect rect, Pair pair, Float f, float f2) {
        return O(rect, pair, f, f2);
    }

    public static final float I(Rect rect, Pair pair, Float f, float f2) {
        return P(rect, pair, f, f2);
    }

    public static final float J(Rect rect, Pair pair, Float f, float f2) {
        return O(rect, pair, f, f2);
    }

    public static final float K(Rect rect, Pair pair, Float f, float f2) {
        return P(rect, pair, f, f2);
    }

    public static final Rect L(Rect rect, DrawScope drawScope, float f, float f2, int i) {
        return new Rect(rect.getRight(), f2, Size.m1887getWidthimpl(drawScope.mo2602getSizeNHjbRc()), (f * i) + f2);
    }

    public static final Rect M(Rect rect, Paint.FontMetrics fontMetrics, DrawScope drawScope, float f) {
        return new Rect(rect.getRight(), fontMetrics.top + f, Size.m1887getWidthimpl(drawScope.mo2602getSizeNHjbRc()), f + fontMetrics.bottom);
    }

    public static final float N(Rect rect, float f, MutableState<Long> mutableState, long j) {
        return rect.getLeft() + ((j - k(mutableState)) * f);
    }

    public static final float O(Rect rect, Pair<Float, Float> pair, Float f, float f2) {
        return rect.getBottom() - ((f2 - (pair != null ? pair.getFirst().floatValue() : 0.0f)) * (f != null ? f.floatValue() : 0.0f));
    }

    public static final float P(Rect rect, Pair<Float, Float> pair, Float f, float f2) {
        return rect.getBottom() - ((f2 - (pair != null ? pair.getFirst().floatValue() : 0.0f)) * (f != null ? f.floatValue() : 0.0f));
    }

    public static final Unit Q(float f, ChartDrawableData chartDrawableData, ChartDrawableData chartDrawableData2, List list, List list2, int i, int i2, float f2, float f3, boolean z, MutableState mutableState, Function3 function3, float f4, Pair pair, long j, long j2, ChartScrollSnapUnit chartScrollSnapUnit, long j3, long j4, Function1 function1, Function1 function12, Function1 function13, Function2 function2, float f5, int i3, int i4, int i5, int i6, Composer composer, int i7) {
        i(f, chartDrawableData, chartDrawableData2, list, list2, i, i2, f2, f3, z, mutableState, function3, f4, pair, j, j2, chartScrollSnapUnit, j3, j4, function1, function12, function13, function2, f5, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), RecomposeScopeImplKt.updateChangedFlags(i4), RecomposeScopeImplKt.updateChangedFlags(i5), i6);
        return Unit.INSTANCE;
    }

    public static final long R(ChartScrollSnapUnit chartScrollSnapUnit, Pair<Long, Long> pair, long j, long j2) {
        switch (c.$EnumSwitchMapping$0[chartScrollSnapUnit.ordinal()]) {
            case 1:
                return RangesKt.coerceIn(j2, pair.getFirst().longValue(), j);
            case 2:
                return S(pair, j, j2, 1000L);
            case 3:
                return S(pair, j, j2, 60000L);
            case 4:
                return S(pair, j, j2, 3600000L);
            case 5:
                return S(pair, j, j2, 86400000L);
            case 6:
                return T(pair, j, j2);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final long S(Pair<Long, Long> pair, long j, long j2, long j3) {
        return RangesKt.coerceIn(pair.getFirst().longValue() + (((RangesKt.coerceAtLeast(j2 - pair.getFirst().longValue(), 0L) + (j3 / 2)) / j3) * j3), pair.getFirst().longValue(), j);
    }

    public static final long T(Pair<Long, Long> pair, long j, long j2) {
        LocalDate localDateT = z45.t(j2);
        long jN = z45.n(z45.o(localDateT));
        LocalDate localDatePlusMonths = localDateT.plusMonths(1L);
        Intrinsics.checkNotNullExpressionValue(localDatePlusMonths, "plusMonths(...)");
        long jN2 = z45.n(z45.o(localDatePlusMonths));
        return RangesKt.coerceIn(j2 - jN < (jN2 - jN) / ((long) 2) ? jN : jN2, pair.getFirst().longValue(), j);
    }

    public static final void g0(View view, boolean z) {
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x04c5  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x056e  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x05fb  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0638  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x06a8  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x06b8  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x06d3  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x06e2  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x06e7  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x06ea  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x06f4  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x070e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0726  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0754  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x07c6  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x07d6  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x082d  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x0850  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x085b  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x0861  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x086c  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x08a0  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x08ac  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x08e0  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x08e2  */
    /* JADX WARN: Removed duplicated region for block: B:445:0x08fb  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x0900  */
    /* JADX WARN: Removed duplicated region for block: B:448:0x0903  */
    /* JADX WARN: Removed duplicated region for block: B:449:0x0908  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x0925  */
    /* JADX WARN: Removed duplicated region for block: B:456:0x0938  */
    /* JADX WARN: Removed duplicated region for block: B:459:0x0944 A[PHI: r64 r99
  0x0944: PHI (r64v1 float) = (r64v2 float), (r64v4 float) binds: [B:458:0x0942, B:455:0x0931] A[DONT_GENERATE, DONT_INLINE]
  0x0944: PHI (r99v16 long) = (r99v17 long), (r99v18 long) binds: [B:458:0x0942, B:455:0x0931] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:460:0x0946  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x094d  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x094f  */
    /* JADX WARN: Removed duplicated region for block: B:467:0x095c  */
    /* JADX WARN: Removed duplicated region for block: B:471:0x0966  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x09c5  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x09f1  */
    /* JADX WARN: Removed duplicated region for block: B:482:0x09f8  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x0a18  */
    /* JADX WARN: Removed duplicated region for block: B:486:0x0a1a  */
    /* JADX WARN: Removed duplicated region for block: B:489:0x0a29  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:490:0x0a2c  */
    /* JADX WARN: Removed duplicated region for block: B:497:0x0a51  */
    /* JADX WARN: Removed duplicated region for block: B:500:0x0a9b  */
    /* JADX WARN: Removed duplicated region for block: B:503:0x0b3a  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x0b3d  */
    /* JADX WARN: Removed duplicated region for block: B:507:0x0b6d  */
    /* JADX WARN: Removed duplicated region for block: B:508:0x0b6f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:515:0x0bc4  */
    /* JADX WARN: Removed duplicated region for block: B:518:0x0c4f  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x0c52  */
    /* JADX WARN: Removed duplicated region for block: B:522:0x0c61  */
    /* JADX WARN: Removed duplicated region for block: B:523:0x0c64  */
    /* JADX WARN: Removed duplicated region for block: B:526:0x0c7c  */
    /* JADX WARN: Removed duplicated region for block: B:527:0x0c7f  */
    /* JADX WARN: Removed duplicated region for block: B:530:0x0c89  */
    /* JADX WARN: Removed duplicated region for block: B:531:0x0c8c  */
    /* JADX WARN: Removed duplicated region for block: B:534:0x0cc3  */
    /* JADX WARN: Removed duplicated region for block: B:535:0x0cc6  */
    /* JADX WARN: Removed duplicated region for block: B:538:0x0cd9  */
    /* JADX WARN: Removed duplicated region for block: B:539:0x0cdc  */
    /* JADX WARN: Removed duplicated region for block: B:542:0x0ce7  */
    /* JADX WARN: Removed duplicated region for block: B:543:0x0cea  */
    /* JADX WARN: Removed duplicated region for block: B:546:0x0cf7  */
    /* JADX WARN: Removed duplicated region for block: B:547:0x0cfa  */
    /* JADX WARN: Removed duplicated region for block: B:550:0x0d07  */
    /* JADX WARN: Removed duplicated region for block: B:551:0x0d0a  */
    /* JADX WARN: Removed duplicated region for block: B:554:0x0d16  */
    /* JADX WARN: Removed duplicated region for block: B:555:0x0d19  */
    /* JADX WARN: Removed duplicated region for block: B:558:0x0d2d  */
    /* JADX WARN: Removed duplicated region for block: B:559:0x0d30  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x0d44  */
    /* JADX WARN: Removed duplicated region for block: B:570:0x0d7e  */
    /* JADX WARN: Removed duplicated region for block: B:573:0x0dd1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0141  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void i(float f, @Nullable ChartDrawableData chartDrawableData, @Nullable ChartDrawableData chartDrawableData2, @Nullable List<ChartDrawableData> list, @Nullable List<ChartDrawableData> list2, int i, int i2, float f2, float f3, boolean z, @Nullable MutableState<Integer> mutableState, @NotNull final Function3<? super Long, ? super Float, ? super Float, ? extends List<String>> markerLabelFormat, final float f4, @NotNull final Pair<Long, Long> minMax, final long j, long j2, @Nullable ChartScrollSnapUnit chartScrollSnapUnit, long j3, long j4, @NotNull final Function1<? super Long, String> xLabelFormat, @Nullable Function1<? super Integer, Unit> function1, @Nullable Function1<? super Long, Unit> function12, @Nullable Function2<? super Long, ? super ChartScrollDirection, Long> function2, float f5, @Nullable Composer composer, final int i3, final int i4, final int i5, final int i6) {
        float f6;
        int i7;
        ChartDrawableData chartDrawableData3;
        ChartDrawableData chartDrawableData4;
        int i8;
        List<ChartDrawableData> list3;
        int i9;
        List<ChartDrawableData> listEmptyList;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        long jLongValue;
        final float fM4370constructorimpl;
        final ChartDrawableData chartDrawableData5;
        float f7;
        final Function2<? super Long, ? super ChartScrollDirection, Long> function22;
        final ChartScrollSnapUnit chartScrollSnapUnit2;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        final boolean z2;
        ChartDrawableData chartDrawableData6;
        List<ChartDrawableData> list4;
        int i40;
        final Function1<? super Long, Unit> function13;
        final MutableState<Integer> mutableState2;
        final long j5;
        final float f8;
        float f9;
        long j6;
        List<ChartDrawableData> list5;
        final Function1<? super Integer, Unit> function14;
        final long j7;
        ChartDrawableData chartDrawableData7;
        Paint paint;
        Object obj;
        Paint paint2;
        Object obj2;
        Object objRememberedValue;
        Composer.Companion companion;
        Composer.Companion companion2;
        SnapshotMutationPolicy snapshotMutationPolicy;
        Object objRememberedValue2;
        boolean zChanged;
        Object objRememberedValue3;
        List<ChartXY> listD;
        List<ChartXY> listD2;
        State stateRememberUpdatedState;
        Object objRememberedValue4;
        Composer.Companion companion3;
        float f10;
        State state;
        float fFloatValue;
        float f11;
        float pointRadiusDp;
        float f12;
        float pointRadiusDp2;
        float f13;
        State state2;
        long j8;
        float f14;
        long j9;
        long j10;
        float f15;
        int i41;
        boolean zChanged2;
        Object objRememberedValue5;
        long j11;
        int i42;
        boolean zChanged3;
        Object objRememberedValue6;
        MutableState mutableState3;
        State state3;
        State state4;
        MutableState mutableState4;
        State state5;
        int i43;
        boolean zChangedInstance;
        Object objRememberedValue7;
        final MutableState<Integer> mutableState5;
        MutableState mutableState6;
        State state6;
        Object objRememberedValue8;
        Modifier modifierOnSizeChanged;
        Object[] objArr;
        float f16;
        State state7;
        boolean zChanged4;
        Object objRememberedValue9;
        Modifier modifier;
        ChartDrawableData chartDrawableData8;
        ChartDrawableData chartDrawableData9;
        List<ChartDrawableData> list6;
        float f17;
        Paint paint3;
        Paint paint4;
        Paint paint5;
        Paint paint6;
        int i44;
        Paint paint7;
        List<ChartDrawableData> list7;
        List list8;
        int i45;
        Object[] objArr2;
        int i46;
        int i47;
        int i48;
        Function1<? super Integer, Unit> function15;
        int i49;
        float f18;
        int i50;
        Pair<Float, Float> pair;
        Pair<Float, Float> pair2;
        boolean z3;
        MutableState mutableState7;
        Function2<? super Long, ? super ChartScrollDirection, Long> function23;
        ChartScrollSnapUnit chartScrollSnapUnit3;
        Composer composer2;
        Modifier modifierPointerInput;
        final float f19;
        int i51;
        final float f20;
        final Pair<Float, Float> pair3;
        final Pair<Float, Float> pair4;
        final Paint paint8;
        final Paint paint9;
        final ChartDrawableData chartDrawableData10;
        final ChartDrawableData chartDrawableData11;
        List<ChartDrawableData> list9;
        final int i52;
        final Paint paint10;
        final List<ChartDrawableData> list10;
        final List list11;
        final Paint paint11;
        final Paint paint12;
        boolean zChangedInstance2;
        Object objRememberedValue10;
        Composer composer3;
        Modifier modifier2;
        final int i53;
        final long j12;
        final List<ChartDrawableData> list12;
        final int i54;
        final boolean z4;
        final ChartDrawableData chartDrawableData12;
        final ChartDrawableData chartDrawableData13;
        final long j13;
        final List<ChartDrawableData> list13;
        Composer composer4;
        final List<ChartDrawableData> list14;
        final int i55;
        final long j14;
        final MutableState<Integer> mutableState8;
        final Function1<? super Integer, Unit> function16;
        final Function2<? super Long, ? super ChartScrollDirection, Long> function24;
        final ChartScrollSnapUnit chartScrollSnapUnit4;
        final float f21;
        final float f22;
        final Function1<? super Long, Unit> function17;
        final float f23;
        final long j15;
        Function2<? super Composer, ? super Integer, Unit> function25;
        ScopeUpdateScope scopeUpdateScope;
        Intrinsics.checkNotNullParameter(markerLabelFormat, "markerLabelFormat");
        Intrinsics.checkNotNullParameter(minMax, "minMax");
        Intrinsics.checkNotNullParameter(xLabelFormat, "xLabelFormat");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1148291871);
        int i56 = i6 & 1;
        if (i56 != 0) {
            f6 = f;
            i7 = i3 | 6;
        } else {
            f6 = f;
            i7 = (i3 & 6) == 0 ? i3 | (composerStartRestartGroup.changed(f6) ? 4 : 2) : i3;
        }
        int i57 = i6 & 2;
        if (i57 != 0) {
            i7 |= 48;
            chartDrawableData3 = chartDrawableData;
        } else {
            chartDrawableData3 = chartDrawableData;
            if ((i3 & 48) == 0) {
                i7 |= composerStartRestartGroup.changedInstance(chartDrawableData3) ? 32 : 16;
            }
        }
        int i58 = i7;
        int i59 = i6 & 4;
        if (i59 == 0) {
            if ((i3 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                chartDrawableData4 = chartDrawableData2;
                i58 |= composerStartRestartGroup.changedInstance(chartDrawableData4) ? 256 : 128;
            }
            i8 = i6 & 8;
            if (i8 != 0) {
                if ((i3 & ConfigPackage.FRAME_SIZE_4) == 0) {
                    list3 = list;
                    i58 |= composerStartRestartGroup.changedInstance(list3) ? 2048 : 1024;
                }
                i9 = i6 & 16;
                if (i9 == 0) {
                    if ((i3 & 24576) == 0) {
                        listEmptyList = list2;
                        i58 |= composerStartRestartGroup.changedInstance(listEmptyList) ? 16384 : 8192;
                    }
                    i10 = i6 & 32;
                    if (i10 != 0) {
                        if ((i3 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                            i11 = 131072;
                            i58 |= composerStartRestartGroup.changed(i) ? 131072 : 65536;
                        }
                        i12 = i6 & 64;
                        if (i12 == 0) {
                            if ((i3 & 1572864) == 0) {
                                i13 = 1048576;
                                i58 |= composerStartRestartGroup.changed(i2) ? 1048576 : 524288;
                            }
                            i14 = i6 & 128;
                            if (i14 != 0) {
                                if ((i3 & 12582912) == 0) {
                                    i15 = i14;
                                    i58 |= composerStartRestartGroup.changed(f2) ? 8388608 : 4194304;
                                }
                                i16 = i6 & 256;
                                if (i16 == 0) {
                                    if ((i3 & 100663296) == 0) {
                                        i17 = i16;
                                        i58 |= composerStartRestartGroup.changed(f3) ? 67108864 : 33554432;
                                    }
                                    i18 = i6 & 512;
                                    if (i18 != 0) {
                                        if ((i3 & 805306368) == 0) {
                                            i19 = i18;
                                            i58 |= composerStartRestartGroup.changed(z) ? 536870912 : 268435456;
                                        }
                                        i20 = i6 & 1024;
                                        if (i20 != 0) {
                                            i22 = i4 | 6;
                                            i21 = i20;
                                        } else if ((i4 & 6) == 0) {
                                            i21 = i20;
                                            i22 = i4 | (composerStartRestartGroup.changed(mutableState) ? 4 : 2);
                                        } else {
                                            i21 = i20;
                                            i22 = i4;
                                        }
                                        if ((i4 & 48) == 0) {
                                            i22 |= composerStartRestartGroup.changedInstance(markerLabelFormat) ? 32 : 16;
                                        }
                                        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                                            i22 |= composerStartRestartGroup.changed(f4) ? 256 : 128;
                                        }
                                        if ((i4 & ConfigPackage.FRAME_SIZE_4) == 0) {
                                            i22 |= composerStartRestartGroup.changed(minMax) ? 2048 : 1024;
                                        }
                                        if ((i4 & 24576) == 0) {
                                            i22 |= composerStartRestartGroup.changed(j) ? 16384 : 8192;
                                        }
                                        if ((i4 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                                            i22 |= ((i6 & 32768) == 0 && composerStartRestartGroup.changed(j2)) ? i11 : 65536;
                                        }
                                        i23 = i6 & 65536;
                                        if (i23 != 0) {
                                            i22 |= 1572864;
                                        } else if ((i4 & 1572864) == 0) {
                                            i22 |= composerStartRestartGroup.changed(chartScrollSnapUnit == null ? -1 : chartScrollSnapUnit.ordinal()) ? i13 : 524288;
                                        }
                                        i24 = i6 & i11;
                                        if (i24 == 0) {
                                            i25 = i24;
                                            if ((i4 & 12582912) == 0) {
                                                i22 |= composerStartRestartGroup.changed(j3) ? 8388608 : 4194304;
                                            }
                                            i26 = i6 & 262144;
                                            if (i26 == 0) {
                                                i22 |= 100663296;
                                            } else if ((i4 & 100663296) == 0) {
                                                i22 |= composerStartRestartGroup.changed(j4) ? 67108864 : 33554432;
                                            }
                                            if ((i4 & 805306368) == 0) {
                                                i22 |= composerStartRestartGroup.changedInstance(xLabelFormat) ? 536870912 : 268435456;
                                            }
                                            i27 = i6 & i13;
                                            if (i27 == 0) {
                                                i28 = i5 | 6;
                                            } else if ((i5 & 6) == 0) {
                                                i28 = i5 | (composerStartRestartGroup.changedInstance(function1) ? 4 : 2);
                                            } else {
                                                i28 = i5;
                                            }
                                            i29 = i6 & 2097152;
                                            if (i29 == 0) {
                                                i28 |= 48;
                                            } else if ((i5 & 48) == 0) {
                                                i28 |= composerStartRestartGroup.changedInstance(function12) ? 32 : 16;
                                            }
                                            int i60 = i28;
                                            i30 = i6 & 4194304;
                                            if (i30 == 0) {
                                                i31 = i60 | RendererCapabilities.DECODER_SUPPORT_MASK;
                                            } else {
                                                int i61 = i60;
                                                if ((i5 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                                                    i61 |= composerStartRestartGroup.changedInstance(function2) ? 256 : 128;
                                                }
                                                i31 = i61;
                                            }
                                            i32 = i6 & 8388608;
                                            if (i32 == 0) {
                                                i33 = i31 | ConfigPackage.FRAME_SIZE_4;
                                            } else {
                                                int i62 = i31;
                                                if ((i5 & ConfigPackage.FRAME_SIZE_4) == 0) {
                                                    i62 |= composerStartRestartGroup.changed(f5) ? 2048 : 1024;
                                                }
                                                i33 = i62;
                                            }
                                            if ((i58 & 306783379) == 306783378 || (i22 & 306783379) != 306783378 || (i33 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
                                                composerStartRestartGroup.startDefaults();
                                                if ((i3 & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                                    if (i56 != 0) {
                                                        f6 = 279.0f;
                                                    }
                                                    if (i57 != 0) {
                                                        chartDrawableData3 = null;
                                                    }
                                                    if (i59 != 0) {
                                                        chartDrawableData4 = null;
                                                    }
                                                    List<ChartDrawableData> listEmptyList2 = i8 == 0 ? CollectionsKt.emptyList() : list3;
                                                    if (i9 != 0) {
                                                        listEmptyList = CollectionsKt.emptyList();
                                                    }
                                                    int i63 = i10 == 0 ? 2 : i;
                                                    int i64 = i12 == 0 ? 2 : i2;
                                                    i34 = i33;
                                                    float fM4370constructorimpl2 = i15 == 0 ? Dp.m4370constructorimpl(22) : f2;
                                                    float fM4370constructorimpl3 = i17 == 0 ? Dp.m4370constructorimpl(22) : f3;
                                                    boolean z5 = i19 == 0 ? false : z;
                                                    MutableState<Integer> mutableState9 = i21 == 0 ? null : mutableState;
                                                    if ((i6 & 32768) == 0) {
                                                        jLongValue = minMax.getFirst().longValue();
                                                        i22 &= -458753;
                                                    } else {
                                                        jLongValue = j2;
                                                    }
                                                    ChartScrollSnapUnit chartScrollSnapUnit5 = i23 == 0 ? ChartScrollSnapUnit.DAY : chartScrollSnapUnit;
                                                    long j16 = i25 == 0 ? 43200000L : j3;
                                                    long j17 = i26 == 0 ? 86400000L : j4;
                                                    Function1<? super Integer, Unit> function18 = i27 == 0 ? null : function1;
                                                    Function1<? super Long, Unit> function19 = i29 == 0 ? null : function12;
                                                    Function2<? super Long, ? super ChartScrollDirection, Long> function26 = i30 == 0 ? null : function2;
                                                    float f24 = fM4370constructorimpl3;
                                                    List<ChartDrawableData> list15 = listEmptyList2;
                                                    fM4370constructorimpl = i32 == 0 ? Dp.m4370constructorimpl(0) : f5;
                                                    chartDrawableData5 = chartDrawableData4;
                                                    f7 = f6;
                                                    function22 = function26;
                                                    chartScrollSnapUnit2 = chartScrollSnapUnit5;
                                                    i35 = i64;
                                                    i36 = i22;
                                                    i37 = -1;
                                                    i38 = 5004770;
                                                    i39 = 1849434622;
                                                    z2 = z5;
                                                    chartDrawableData6 = chartDrawableData3;
                                                    list4 = listEmptyList;
                                                    i40 = i63;
                                                    function13 = function19;
                                                    mutableState2 = mutableState9;
                                                    j5 = j16;
                                                    f8 = fM4370constructorimpl2;
                                                    f9 = f24;
                                                    j6 = j17;
                                                    list5 = list15;
                                                    function14 = function18;
                                                    j7 = jLongValue;
                                                } else {
                                                    composerStartRestartGroup.skipToGroupEnd();
                                                    if ((i6 & 32768) != 0) {
                                                        i22 &= -458753;
                                                    }
                                                    i35 = i2;
                                                    f9 = f3;
                                                    j7 = j2;
                                                    chartScrollSnapUnit2 = chartScrollSnapUnit;
                                                    j5 = j3;
                                                    j6 = j4;
                                                    function13 = function12;
                                                    function22 = function2;
                                                    fM4370constructorimpl = f5;
                                                    i34 = i33;
                                                    chartDrawableData6 = chartDrawableData3;
                                                    chartDrawableData5 = chartDrawableData4;
                                                    list5 = list3;
                                                    f7 = f6;
                                                    i36 = i22;
                                                    i37 = -1;
                                                    i38 = 5004770;
                                                    i39 = 1849434622;
                                                    f8 = f2;
                                                    z2 = z;
                                                    mutableState2 = mutableState;
                                                    function14 = function1;
                                                    list4 = listEmptyList;
                                                    i40 = i;
                                                }
                                                composerStartRestartGroup.endDefaults();
                                                final float f25 = f7;
                                                if (ComposerKt.isTraceInProgress()) {
                                                    chartDrawableData7 = chartDrawableData6;
                                                } else {
                                                    chartDrawableData7 = chartDrawableData6;
                                                    ComposerKt.traceEventStart(-1148291871, i58, i36, "com.heytap.sporthealth.blib.compose.chart.Chart (ChartCompose.kt:244)");
                                                }
                                                if (minMax.getFirst().longValue() != minMax.getSecond().longValue()) {
                                                    f2b.g("Chart", "min == max; return!");
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventEnd();
                                                    }
                                                    ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                                                    if (scopeUpdateScopeEndRestartGroup != null) {
                                                        final ChartDrawableData chartDrawableData14 = chartDrawableData7;
                                                        final int i65 = i35;
                                                        final List<ChartDrawableData> list16 = list5;
                                                        final long j18 = j6;
                                                        final int i66 = i40;
                                                        final float f26 = f9;
                                                        final List<ChartDrawableData> list17 = list4;
                                                        function25 = new Function2() { // from class: com.oplus.aiunit.vision.r43
                                                            @Override // kotlin.jvm.functions.Function2
                                                            public final Object invoke(Object obj3, Object obj4) {
                                                                return ChartComposeKt.j(f25, chartDrawableData14, chartDrawableData5, list16, list17, i66, i65, f8, f26, z2, mutableState2, markerLabelFormat, f4, minMax, j, j7, chartScrollSnapUnit2, j5, j18, xLabelFormat, function14, function13, function22, fM4370constructorimpl, i3, i4, i5, i6, (Composer) obj3, ((Integer) obj4).intValue());
                                                            }
                                                        };
                                                        scopeUpdateScope = scopeUpdateScopeEndRestartGroup;
                                                        scopeUpdateScope.updateScope(function25);
                                                    }
                                                    return;
                                                }
                                                ChartDrawableData chartDrawableData15 = chartDrawableData7;
                                                final long j19 = j5;
                                                List<ChartDrawableData> list18 = list5;
                                                Function1<? super Integer, Unit> function110 = function14;
                                                Function2<? super Long, ? super ChartScrollDirection, Long> function27 = function22;
                                                final float f27 = fM4370constructorimpl;
                                                long j20 = j6;
                                                float f28 = f9;
                                                float f29 = f8;
                                                final int i67 = i40;
                                                final boolean z6 = z2;
                                                long j21 = j7;
                                                ChartScrollSnapUnit chartScrollSnapUnit6 = chartScrollSnapUnit2;
                                                Function1<? super Long, Unit> function111 = function13;
                                                int i68 = i35;
                                                float fM4370constructorimpl4 = chartDrawableData15 == null ? Dp.m4370constructorimpl(0) : f29;
                                                ChartDrawableData chartDrawableData16 = chartDrawableData5;
                                                float fM4370constructorimpl5 = chartDrawableData5 == null ? Dp.m4370constructorimpl(0) : f28;
                                                final float fM4370constructorimpl6 = Dp.m4370constructorimpl(22);
                                                Density density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
                                                View view = (View) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalView());
                                                ViewConfiguration viewConfiguration = (ViewConfiguration) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalViewConfiguration());
                                                int i69 = i58;
                                                List<ChartDrawableData> list19 = list4;
                                                int iM2113toArgb8_81llA = ColorKt.m2113toArgb8_81llA(ColorResources_androidKt.colorResource(R$color.black_55alpha, composerStartRestartGroup, 0));
                                                float fMo304toPxR2X_6o = density.mo304toPxR2X_6o(TextUnitKt.getSp(10));
                                                float f30 = fM4370constructorimpl5;
                                                float fMo304toPxR2X_6o2 = density.mo304toPxR2X_6o(TextUnitKt.getSp(12));
                                                composerStartRestartGroup.startReplaceableGroup(-1633490746);
                                                boolean zChanged5 = composerStartRestartGroup.changed(fMo304toPxR2X_6o) | composerStartRestartGroup.changed(iM2113toArgb8_81llA);
                                                Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                                                if (!zChanged5) {
                                                    Object obj3 = objRememberedValue11;
                                                    if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                                                        Paint paint13 = new Paint();
                                                        paint13.setAntiAlias(true);
                                                        paint13.setTextSize(fMo304toPxR2X_6o);
                                                        paint13.setColor(iM2113toArgb8_81llA);
                                                        paint13.setTextAlign(Paint.Align.RIGHT);
                                                        paint13.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
                                                        composerStartRestartGroup.updateRememberedValue(paint13);
                                                        obj3 = paint13;
                                                    }
                                                    Paint paint14 = (Paint) obj3;
                                                    composerStartRestartGroup.endReplaceableGroup();
                                                    composerStartRestartGroup.startReplaceableGroup(-1633490746);
                                                    boolean zChanged6 = composerStartRestartGroup.changed(fMo304toPxR2X_6o) | composerStartRestartGroup.changed(iM2113toArgb8_81llA);
                                                    Object objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                                                    if (zChanged6 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                                                        Paint paint15 = new Paint();
                                                        paint15.setAntiAlias(true);
                                                        paint15.setTextSize(fMo304toPxR2X_6o);
                                                        paint15.setColor(iM2113toArgb8_81llA);
                                                        paint15.setTextAlign(Paint.Align.RIGHT);
                                                        paint = paint14;
                                                        paint15.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
                                                        composerStartRestartGroup.updateRememberedValue(paint15);
                                                        obj = paint15;
                                                    } else {
                                                        paint = paint14;
                                                        obj = objRememberedValue12;
                                                    }
                                                    Paint paint16 = (Paint) obj;
                                                    composerStartRestartGroup.endReplaceableGroup();
                                                    composerStartRestartGroup.startReplaceableGroup(-1633490746);
                                                    boolean zChanged7 = composerStartRestartGroup.changed(fMo304toPxR2X_6o) | composerStartRestartGroup.changed(iM2113toArgb8_81llA);
                                                    Object objRememberedValue13 = composerStartRestartGroup.rememberedValue();
                                                    if (!zChanged7) {
                                                        Object obj4 = objRememberedValue13;
                                                        if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                                                            Paint paint17 = new Paint();
                                                            paint17.setAntiAlias(true);
                                                            paint17.setTextSize(fMo304toPxR2X_6o);
                                                            paint17.setColor(iM2113toArgb8_81llA);
                                                            paint17.setTextAlign(Paint.Align.CENTER);
                                                            paint17.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
                                                            composerStartRestartGroup.updateRememberedValue(paint17);
                                                            obj4 = paint17;
                                                        }
                                                        Paint paint18 = (Paint) obj4;
                                                        composerStartRestartGroup.endReplaceableGroup();
                                                        composerStartRestartGroup.startReplaceableGroup(i38);
                                                        boolean zChanged8 = composerStartRestartGroup.changed(fMo304toPxR2X_6o2);
                                                        Object objRememberedValue14 = composerStartRestartGroup.rememberedValue();
                                                        if (!zChanged8) {
                                                            Object obj5 = objRememberedValue14;
                                                            if (objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                                                                Paint paint19 = new Paint();
                                                                paint19.setAntiAlias(true);
                                                                paint19.setTextSize(fMo304toPxR2X_6o2);
                                                                paint19.setColor(i37);
                                                                paint19.setTextAlign(Paint.Align.LEFT);
                                                                composerStartRestartGroup.updateRememberedValue(paint19);
                                                                obj5 = paint19;
                                                            }
                                                            Paint paint20 = (Paint) obj5;
                                                            composerStartRestartGroup.endReplaceableGroup();
                                                            composerStartRestartGroup.startReplaceableGroup(5004770);
                                                            boolean zChanged9 = composerStartRestartGroup.changed(fMo304toPxR2X_6o2);
                                                            Object objRememberedValue15 = composerStartRestartGroup.rememberedValue();
                                                            if (zChanged9) {
                                                                paint2 = paint20;
                                                            } else {
                                                                paint2 = paint20;
                                                                obj2 = objRememberedValue15;
                                                                if (objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                                                                }
                                                                Paint paint21 = (Paint) obj2;
                                                                composerStartRestartGroup.endReplaceableGroup();
                                                                composerStartRestartGroup.startReplaceableGroup(i39);
                                                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                                                companion = Composer.INSTANCE;
                                                                if (objRememberedValue != companion.getEmpty()) {
                                                                    Long lValueOf = Long.valueOf(j21);
                                                                    companion2 = companion;
                                                                    snapshotMutationPolicy = null;
                                                                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(lValueOf, null, 2, null);
                                                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                                                } else {
                                                                    companion2 = companion;
                                                                    snapshotMutationPolicy = null;
                                                                }
                                                                composerStartRestartGroup.endReplaceableGroup();
                                                                composerStartRestartGroup.startReplaceableGroup(1849434622);
                                                                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                                                MutableState mutableState10 = (MutableState) objRememberedValue;
                                                                if (objRememberedValue2 == companion2.getEmpty()) {
                                                                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(snapshotMutationPolicy, snapshotMutationPolicy, 2, snapshotMutationPolicy);
                                                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                                                }
                                                                MutableState mutableState11 = (MutableState) objRememberedValue2;
                                                                composerStartRestartGroup.endReplaceableGroup();
                                                                List<ChartXY> listD3 = chartDrawableData15 == null ? chartDrawableData15.d() : null;
                                                                List<ChartXY> listD4 = chartDrawableData16 == null ? chartDrawableData16.d() : null;
                                                                composerStartRestartGroup.startReplaceableGroup(-1633490746);
                                                                zChanged = composerStartRestartGroup.changed(listD3) | composerStartRestartGroup.changed(listD4);
                                                                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                                                                if (!zChanged || objRememberedValue3 == companion2.getEmpty()) {
                                                                    List listCreateListBuilder = CollectionsKt.createListBuilder();
                                                                    if (chartDrawableData15 != null && (listD2 = chartDrawableData15.d()) != null) {
                                                                        for (ChartXY chartXY : listD2) {
                                                                            if (chartXY.getY() != null) {
                                                                                listCreateListBuilder.add(Long.valueOf(chartXY.getX()));
                                                                            }
                                                                        }
                                                                        Unit unit = Unit.INSTANCE;
                                                                    }
                                                                    if (chartDrawableData16 != null && (listD = chartDrawableData16.d()) != null) {
                                                                        for (ChartXY chartXY2 : listD) {
                                                                            if (chartXY2.getY() != null) {
                                                                                listCreateListBuilder.add(Long.valueOf(chartXY2.getX()));
                                                                            }
                                                                        }
                                                                        Unit unit2 = Unit.INSTANCE;
                                                                    }
                                                                    objRememberedValue3 = CollectionsKt.toList(CollectionsKt.toSortedSet(CollectionsKt.build(listCreateListBuilder)));
                                                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                                                                }
                                                                List list20 = (List) objRememberedValue3;
                                                                composerStartRestartGroup.endReplaceableGroup();
                                                                stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(list20, composerStartRestartGroup, 0);
                                                                int i70 = i36 & 14;
                                                                State stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(mutableState2, composerStartRestartGroup, i70);
                                                                MutableState<Integer> mutableState12 = mutableState2;
                                                                State stateRememberUpdatedState3 = SnapshotStateKt.rememberUpdatedState(function110, composerStartRestartGroup, i34 & 14);
                                                                State stateRememberUpdatedState4 = SnapshotStateKt.rememberUpdatedState(function111, composerStartRestartGroup, (i34 >> 3) & 14);
                                                                State stateRememberUpdatedState5 = SnapshotStateKt.rememberUpdatedState(function27, composerStartRestartGroup, (i34 >> 6) & 14);
                                                                composerStartRestartGroup.startReplaceableGroup(1849434622);
                                                                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                                                                companion3 = Composer.INSTANCE;
                                                                if (objRememberedValue4 != companion3.getEmpty()) {
                                                                    f10 = 0.0f;
                                                                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(0.0f), null, 2, null);
                                                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                                                                } else {
                                                                    f10 = 0.0f;
                                                                }
                                                                final MutableState mutableState13 = (MutableState) objRememberedValue4;
                                                                composerStartRestartGroup.endReplaceableGroup();
                                                                float fMo305toPx0680j_4 = density.mo305toPx0680j_4(Dp.m4370constructorimpl(fM4370constructorimpl4 + f30));
                                                                float fMo305toPx0680j_42 = density.mo305toPx0680j_4(fM4370constructorimpl4);
                                                                float f31 = fM4370constructorimpl4;
                                                                float fMo305toPx0680j_43 = density.mo305toPx0680j_4(Dp.m4370constructorimpl(f4));
                                                                float fMo305toPx0680j_44 = density.mo305toPx0680j_4(Dp.m4370constructorimpl(Dp.m4370constructorimpl(f25) - fM4370constructorimpl6));
                                                                if (j > 0 || ((Number) mutableState13.getValue()).floatValue() <= fMo305toPx0680j_4) {
                                                                    state = stateRememberUpdatedState;
                                                                    fFloatValue = f10;
                                                                } else {
                                                                    state = stateRememberUpdatedState;
                                                                    fFloatValue = (((Number) mutableState13.getValue()).floatValue() - fMo305toPx0680j_4) / j;
                                                                }
                                                                float fFloatValue2 = ((Number) mutableState13.getValue()).floatValue() - density.mo305toPx0680j_4(f30);
                                                                float fMo305toPx0680j_45 = density.mo305toPx0680j_4(Dp.m4370constructorimpl(600));
                                                                if (chartDrawableData15 == null) {
                                                                    f11 = fMo305toPx0680j_45;
                                                                    pointRadiusDp = chartDrawableData15.getPointRadiusDp();
                                                                } else {
                                                                    f11 = fMo305toPx0680j_45;
                                                                    pointRadiusDp = f10;
                                                                }
                                                                if (chartDrawableData16 == null) {
                                                                    f12 = fFloatValue;
                                                                    pointRadiusDp2 = chartDrawableData16.getPointRadiusDp();
                                                                } else {
                                                                    f12 = fFloatValue;
                                                                    pointRadiusDp2 = f10;
                                                                }
                                                                float fMo305toPx0680j_46 = density.mo305toPx0680j_4(Dp.m4370constructorimpl(Math.max(pointRadiusDp, pointRadiusDp2)));
                                                                float f32 = 16;
                                                                State stateRememberUpdatedState6 = SnapshotStateKt.rememberUpdatedState(Float.valueOf(Math.max(4 * fMo305toPx0680j_46, density.mo305toPx0680j_4(Dp.m4370constructorimpl(f32)))), composerStartRestartGroup, 0);
                                                                if (f12 <= f10) {
                                                                    f13 = fMo305toPx0680j_43;
                                                                    state2 = stateRememberUpdatedState6;
                                                                    j8 = ((long) (fMo305toPx0680j_46 / f12)) + 1;
                                                                } else {
                                                                    f13 = fMo305toPx0680j_43;
                                                                    state2 = stateRememberUpdatedState6;
                                                                    j8 = 0;
                                                                }
                                                                long jCoerceAtLeast = RangesKt.coerceAtLeast(minMax.getSecond().longValue() - j, minMax.getFirst().longValue());
                                                                boolean z7 = jCoerceAtLeast <= minMax.getFirst().longValue();
                                                                float fMax = Math.max(viewConfiguration.getTouchSlop() * 2.0f, density.mo305toPx0680j_4(Dp.m4370constructorimpl(f32)));
                                                                Pair<Float, Float> pairJ = chartDrawableData15 == null ? chartDrawableData15.j() : null;
                                                                Pair<Float, Float> pairJ2 = chartDrawableData16 == null ? chartDrawableData16.j() : null;
                                                                Long lValueOf2 = Long.valueOf(j21);
                                                                Long lValueOf3 = Long.valueOf(j);
                                                                Pair<Float, Float> pair5 = pairJ;
                                                                composerStartRestartGroup.startReplaceableGroup(-1224400529);
                                                                Pair<Float, Float> pair6 = pairJ2;
                                                                if (((i36 & 458752) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) <= i11) {
                                                                    f14 = fMo305toPx0680j_42;
                                                                    j9 = j21;
                                                                    if (composerStartRestartGroup.changed(j9)) {
                                                                        f15 = f14;
                                                                        j10 = j9;
                                                                    }
                                                                    i41 = i36 & 7168;
                                                                    zChanged2 = z | (i41 == 2048) | composerStartRestartGroup.changed(jCoerceAtLeast);
                                                                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                                                                    if (zChanged2 || objRememberedValue5 == companion3.getEmpty()) {
                                                                        objRememberedValue5 = new ChartComposeKt$Chart$2$1(j10, minMax, jCoerceAtLeast, mutableState11, mutableState10, null);
                                                                        j11 = j10;
                                                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                                                                    } else {
                                                                        j11 = j10;
                                                                    }
                                                                    composerStartRestartGroup.endReplaceableGroup();
                                                                    int i71 = (i36 >> 15) & 14;
                                                                    i42 = i36;
                                                                    int i72 = i42 >> 6;
                                                                    EffectsKt.LaunchedEffect(lValueOf2, minMax, lValueOf3, (Function2) objRememberedValue5, composerStartRestartGroup, (i72 & 896) | i71 | (i72 & 112));
                                                                    Pair<Long, Long> pairM = m(mutableState11);
                                                                    composerStartRestartGroup.startReplaceableGroup(-1224400529);
                                                                    zChanged3 = composerStartRestartGroup.changed(stateRememberUpdatedState4) | composerStartRestartGroup.changed(stateRememberUpdatedState5);
                                                                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                                                                    if (!zChanged3 || objRememberedValue6 == companion3.getEmpty()) {
                                                                        objRememberedValue6 = new ChartComposeKt$Chart$3$1(mutableState11, mutableState10, stateRememberUpdatedState4, stateRememberUpdatedState5, null);
                                                                        mutableState3 = mutableState11;
                                                                        state3 = stateRememberUpdatedState4;
                                                                        state4 = stateRememberUpdatedState5;
                                                                        mutableState10 = mutableState10;
                                                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                                                                    } else {
                                                                        state3 = stateRememberUpdatedState4;
                                                                        state4 = stateRememberUpdatedState5;
                                                                        mutableState3 = mutableState11;
                                                                    }
                                                                    composerStartRestartGroup.endReplaceableGroup();
                                                                    mutableState4 = mutableState3;
                                                                    EffectsKt.LaunchedEffect(pairM, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue6, composerStartRestartGroup, 0);
                                                                    state5 = state4;
                                                                    Object[] objArr3 = {mutableState12 == null ? mutableState12.getValue() : null, list20, Long.valueOf(k(mutableState10)), Long.valueOf(j), Long.valueOf(j8)};
                                                                    composerStartRestartGroup.startReplaceableGroup(-1224400529);
                                                                    i43 = i42 & 57344;
                                                                    zChangedInstance = (i70 != 4) | composerStartRestartGroup.changedInstance(list20) | (i43 != 16384) | composerStartRestartGroup.changed(j8) | composerStartRestartGroup.changed(stateRememberUpdatedState3);
                                                                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                                                                    if (!zChangedInstance || objRememberedValue7 == companion3.getEmpty()) {
                                                                        objRememberedValue7 = new ChartComposeKt$Chart$4$1(mutableState12, list20, j, j8, mutableState10, stateRememberUpdatedState3, null);
                                                                        mutableState5 = mutableState12;
                                                                        mutableState6 = mutableState10;
                                                                        state6 = stateRememberUpdatedState3;
                                                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                                                                    } else {
                                                                        mutableState6 = mutableState10;
                                                                        state6 = stateRememberUpdatedState3;
                                                                        mutableState5 = mutableState12;
                                                                    }
                                                                    composerStartRestartGroup.endReplaceableGroup();
                                                                    EffectsKt.LaunchedEffect(objArr3, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue7, composerStartRestartGroup, 0);
                                                                    Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f10, 1, null), Dp.m4370constructorimpl(f25));
                                                                    composerStartRestartGroup.startReplaceableGroup(5004770);
                                                                    objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                                                                    if (objRememberedValue8 == companion3.getEmpty()) {
                                                                        objRememberedValue8 = new Function1() { // from class: com.oplus.aiunit.vision.s43
                                                                            @Override // kotlin.jvm.functions.Function1
                                                                            public final Object invoke(Object obj6) {
                                                                                return ChartComposeKt.u(mutableState13, (IntSize) obj6);
                                                                            }
                                                                        };
                                                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                                                                    }
                                                                    composerStartRestartGroup.endReplaceableGroup();
                                                                    modifierOnSizeChanged = OnRemeasuredModifierKt.onSizeChanged(modifierM589height3ABfNKs, (Function1) objRememberedValue8);
                                                                    objArr = new Object[]{Float.valueOf(f12), Float.valueOf(f15), Float.valueOf(fFloatValue2), Float.valueOf(f13), Float.valueOf(fMo305toPx0680j_44), minMax, Long.valueOf(j), chartScrollSnapUnit6, view};
                                                                    composerStartRestartGroup.startReplaceableGroup(-1224400529);
                                                                    f16 = f15;
                                                                    state7 = state6;
                                                                    zChanged4 = composerStartRestartGroup.changed(f16) | composerStartRestartGroup.changed(fFloatValue2) | composerStartRestartGroup.changed(f13) | composerStartRestartGroup.changed(fMo305toPx0680j_44) | composerStartRestartGroup.changedInstance(view) | composerStartRestartGroup.changed(stateRememberUpdatedState2) | composerStartRestartGroup.changed(f12) | composerStartRestartGroup.changed(state) | composerStartRestartGroup.changed(state2) | composerStartRestartGroup.changed(state6) | composerStartRestartGroup.changedInstance(viewConfiguration) | (i41 != 2048) | composerStartRestartGroup.changed(jCoerceAtLeast) | composerStartRestartGroup.changed(state3) | composerStartRestartGroup.changed(z7) | composerStartRestartGroup.changed(fMax) | composerStartRestartGroup.changed(f11) | ((i42 & 3670016) != i13) | composerStartRestartGroup.changed(state5);
                                                                    objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                                                                    if (!zChanged4 || objRememberedValue9 == companion3.getEmpty()) {
                                                                        modifier = modifierOnSizeChanged;
                                                                        chartDrawableData8 = chartDrawableData15;
                                                                        chartDrawableData9 = chartDrawableData16;
                                                                        list6 = list19;
                                                                        f17 = f30;
                                                                        paint3 = paint;
                                                                        paint4 = paint2;
                                                                        paint5 = paint21;
                                                                        paint6 = paint18;
                                                                        i44 = iM2113toArgb8_81llA;
                                                                        paint7 = paint16;
                                                                        list7 = list18;
                                                                        list8 = list20;
                                                                        i45 = i70;
                                                                        objArr2 = objArr;
                                                                        i46 = i43;
                                                                        i47 = i41;
                                                                        i48 = i69;
                                                                        function15 = function110;
                                                                        i49 = i34;
                                                                        f18 = f31;
                                                                        i50 = i42;
                                                                        pair = pair5;
                                                                        pair2 = pair6;
                                                                        z3 = true;
                                                                        mutableState7 = mutableState6;
                                                                        function23 = function27;
                                                                        objRememberedValue9 = new ChartComposeKt$Chart$6$1(f16, fFloatValue2, f13, fMo305toPx0680j_44, view, viewConfiguration, f12, minMax, jCoerceAtLeast, z7, fMax, f11, mutableState4, mutableState7, stateRememberUpdatedState2, state, state2, state7, state3, chartScrollSnapUnit6, state5, null);
                                                                        chartScrollSnapUnit3 = chartScrollSnapUnit6;
                                                                        composer2 = composerStartRestartGroup;
                                                                        composer2.updateRememberedValue(objRememberedValue9);
                                                                    } else {
                                                                        modifier = modifierOnSizeChanged;
                                                                        composer2 = composerStartRestartGroup;
                                                                        chartDrawableData8 = chartDrawableData15;
                                                                        chartDrawableData9 = chartDrawableData16;
                                                                        list6 = list19;
                                                                        f17 = f30;
                                                                        paint3 = paint;
                                                                        paint4 = paint2;
                                                                        paint5 = paint21;
                                                                        paint6 = paint18;
                                                                        i44 = iM2113toArgb8_81llA;
                                                                        paint7 = paint16;
                                                                        list8 = list20;
                                                                        i45 = i70;
                                                                        objArr2 = objArr;
                                                                        i46 = i43;
                                                                        i47 = i41;
                                                                        i48 = i69;
                                                                        chartScrollSnapUnit3 = chartScrollSnapUnit6;
                                                                        function15 = function110;
                                                                        list7 = list18;
                                                                        i49 = i34;
                                                                        f18 = f31;
                                                                        i50 = i42;
                                                                        pair = pair5;
                                                                        pair2 = pair6;
                                                                        z3 = true;
                                                                        mutableState7 = mutableState6;
                                                                        function23 = function27;
                                                                    }
                                                                    composer2.endReplaceableGroup();
                                                                    modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifier, objArr2, (Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue9);
                                                                    composer2.startReplaceableGroup(-1224400529);
                                                                    f19 = f18;
                                                                    i51 = i50;
                                                                    f20 = f17;
                                                                    pair3 = pair;
                                                                    pair4 = pair2;
                                                                    paint8 = paint3;
                                                                    paint9 = paint7;
                                                                    chartDrawableData10 = chartDrawableData8;
                                                                    chartDrawableData11 = chartDrawableData9;
                                                                    list9 = list6;
                                                                    i52 = i44;
                                                                    paint10 = paint6;
                                                                    boolean zChanged10 = composer2.changed(f19) | ((i51 & 896) != 256 ? z3 : false) | composer2.changed(f20) | (i46 != 16384 ? z3 : false) | composer2.changed(pair3) | composer2.changed(pair4) | ((i48 & 458752) != 131072 ? z3 : false) | ((i48 & 1879048192) != 536870912 ? z3 : false) | composer2.changedInstance(paint8) | composer2.changedInstance(paint9) | composer2.changedInstance(chartDrawableData10) | composer2.changedInstance(chartDrawableData11) | composer2.changedInstance(list9) | composer2.changed(i52) | ((i48 & 3670016) != 1048576 ? z3 : false) | composer2.changedInstance(paint10) | ((234881024 & i51) != 67108864 ? z3 : false) | (i47 != 2048 ? z3 : false) | ((i51 & 29360128) != 8388608 ? z3 : false) | ((i49 & 7168) != 2048 ? z3 : false) | ((1879048192 & i51) != 536870912 ? z3 : false);
                                                                    list10 = list7;
                                                                    list11 = list8;
                                                                    boolean zChangedInstance3 = zChanged10 | composer2.changedInstance(list10) | (i45 != 4 ? z3 : false) | composer2.changedInstance(list11);
                                                                    if ((i51 & 112) != 32) {
                                                                        z3 = false;
                                                                    }
                                                                    paint11 = paint4;
                                                                    boolean zChangedInstance4 = zChangedInstance3 | z3 | composer2.changedInstance(paint11);
                                                                    paint12 = paint5;
                                                                    zChangedInstance2 = zChangedInstance4 | composer2.changedInstance(paint12);
                                                                    objRememberedValue10 = composer2.rememberedValue();
                                                                    composer3 = composer2;
                                                                    if (!zChangedInstance2 || objRememberedValue10 == companion3.getEmpty()) {
                                                                        modifier2 = modifierPointerInput;
                                                                        final MutableState mutableState14 = mutableState7;
                                                                        i53 = i68;
                                                                        j12 = j20;
                                                                        list12 = list9;
                                                                        objRememberedValue10 = new Function1() { // from class: com.oplus.aiunit.vision.t43
                                                                            @Override // kotlin.jvm.functions.Function1
                                                                            public final Object invoke(Object obj6) {
                                                                                return ChartComposeKt.v(f19, f4, f20, fM4370constructorimpl6, j, pair3, pair4, i67, paint8, paint9, z6, chartDrawableData10, chartDrawableData11, list12, i53, paint10, j12, minMax, j19, list10, mutableState5, list11, markerLabelFormat, paint11, i52, mutableState14, f27, xLabelFormat, paint12, (DrawScope) obj6);
                                                                            }
                                                                        };
                                                                        i54 = i67;
                                                                        z4 = z6;
                                                                        chartDrawableData12 = chartDrawableData10;
                                                                        chartDrawableData13 = chartDrawableData11;
                                                                        j13 = j19;
                                                                        list13 = list10;
                                                                        composer4 = composer3;
                                                                        composer4.updateRememberedValue(objRememberedValue10);
                                                                    } else {
                                                                        modifier2 = modifierPointerInput;
                                                                        composer4 = composer3;
                                                                        list12 = list9;
                                                                        list13 = list10;
                                                                        chartDrawableData12 = chartDrawableData10;
                                                                        chartDrawableData13 = chartDrawableData11;
                                                                        i54 = i67;
                                                                        i53 = i68;
                                                                        z4 = z6;
                                                                        j13 = j19;
                                                                        j12 = j20;
                                                                    }
                                                                    composer4.endReplaceableGroup();
                                                                    CanvasKt.Canvas(modifier2, (Function1) objRememberedValue10, composer4, 0);
                                                                    if (ComposerKt.isTraceInProgress()) {
                                                                        ComposerKt.traceEventEnd();
                                                                    }
                                                                    list14 = list12;
                                                                    i55 = i53;
                                                                    j14 = j12;
                                                                    mutableState8 = mutableState5;
                                                                    function16 = function15;
                                                                    function24 = function23;
                                                                    chartScrollSnapUnit4 = chartScrollSnapUnit3;
                                                                    f21 = f28;
                                                                    f22 = f29;
                                                                    function17 = function111;
                                                                    f6 = f25;
                                                                    f23 = f27;
                                                                    j15 = j11;
                                                                } else {
                                                                    f14 = fMo305toPx0680j_42;
                                                                    j9 = j21;
                                                                }
                                                                f15 = f14;
                                                                j10 = j9;
                                                                boolean z8 = (i36 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 131072;
                                                                i41 = i36 & 7168;
                                                                zChanged2 = z8 | (i41 == 2048) | composerStartRestartGroup.changed(jCoerceAtLeast);
                                                                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                                                                if (zChanged2) {
                                                                    objRememberedValue5 = new ChartComposeKt$Chart$2$1(j10, minMax, jCoerceAtLeast, mutableState11, mutableState10, null);
                                                                    j11 = j10;
                                                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                                                                    composerStartRestartGroup.endReplaceableGroup();
                                                                    int i712 = (i36 >> 15) & 14;
                                                                    i42 = i36;
                                                                    int i722 = i42 >> 6;
                                                                    EffectsKt.LaunchedEffect(lValueOf2, minMax, lValueOf3, (Function2) objRememberedValue5, composerStartRestartGroup, (i722 & 896) | i712 | (i722 & 112));
                                                                    Pair<Long, Long> pairM2 = m(mutableState11);
                                                                    composerStartRestartGroup.startReplaceableGroup(-1224400529);
                                                                    zChanged3 = composerStartRestartGroup.changed(stateRememberUpdatedState4) | composerStartRestartGroup.changed(stateRememberUpdatedState5);
                                                                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                                                                    if (zChanged3) {
                                                                        objRememberedValue6 = new ChartComposeKt$Chart$3$1(mutableState11, mutableState10, stateRememberUpdatedState4, stateRememberUpdatedState5, null);
                                                                        mutableState3 = mutableState11;
                                                                        state3 = stateRememberUpdatedState4;
                                                                        state4 = stateRememberUpdatedState5;
                                                                        mutableState10 = mutableState10;
                                                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                                                                        composerStartRestartGroup.endReplaceableGroup();
                                                                        mutableState4 = mutableState3;
                                                                        EffectsKt.LaunchedEffect(pairM2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue6, composerStartRestartGroup, 0);
                                                                        state5 = state4;
                                                                        Object[] objArr32 = {mutableState12 == null ? mutableState12.getValue() : null, list20, Long.valueOf(k(mutableState10)), Long.valueOf(j), Long.valueOf(j8)};
                                                                        composerStartRestartGroup.startReplaceableGroup(-1224400529);
                                                                        i43 = i42 & 57344;
                                                                        zChangedInstance = (i70 != 4) | composerStartRestartGroup.changedInstance(list20) | (i43 != 16384) | composerStartRestartGroup.changed(j8) | composerStartRestartGroup.changed(stateRememberUpdatedState3);
                                                                        objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                                                                        if (zChangedInstance) {
                                                                            objRememberedValue7 = new ChartComposeKt$Chart$4$1(mutableState12, list20, j, j8, mutableState10, stateRememberUpdatedState3, null);
                                                                            mutableState5 = mutableState12;
                                                                            mutableState6 = mutableState10;
                                                                            state6 = stateRememberUpdatedState3;
                                                                            composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                                                                            composerStartRestartGroup.endReplaceableGroup();
                                                                            EffectsKt.LaunchedEffect(objArr32, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue7, composerStartRestartGroup, 0);
                                                                            Modifier modifierM589height3ABfNKs2 = SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f10, 1, null), Dp.m4370constructorimpl(f25));
                                                                            composerStartRestartGroup.startReplaceableGroup(5004770);
                                                                            objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                                                                            if (objRememberedValue8 == companion3.getEmpty()) {
                                                                            }
                                                                            composerStartRestartGroup.endReplaceableGroup();
                                                                            modifierOnSizeChanged = OnRemeasuredModifierKt.onSizeChanged(modifierM589height3ABfNKs2, (Function1) objRememberedValue8);
                                                                            objArr = new Object[]{Float.valueOf(f12), Float.valueOf(f15), Float.valueOf(fFloatValue2), Float.valueOf(f13), Float.valueOf(fMo305toPx0680j_44), minMax, Long.valueOf(j), chartScrollSnapUnit6, view};
                                                                            composerStartRestartGroup.startReplaceableGroup(-1224400529);
                                                                            f16 = f15;
                                                                            state7 = state6;
                                                                            zChanged4 = composerStartRestartGroup.changed(f16) | composerStartRestartGroup.changed(fFloatValue2) | composerStartRestartGroup.changed(f13) | composerStartRestartGroup.changed(fMo305toPx0680j_44) | composerStartRestartGroup.changedInstance(view) | composerStartRestartGroup.changed(stateRememberUpdatedState2) | composerStartRestartGroup.changed(f12) | composerStartRestartGroup.changed(state) | composerStartRestartGroup.changed(state2) | composerStartRestartGroup.changed(state6) | composerStartRestartGroup.changedInstance(viewConfiguration) | (i41 != 2048) | composerStartRestartGroup.changed(jCoerceAtLeast) | composerStartRestartGroup.changed(state3) | composerStartRestartGroup.changed(z7) | composerStartRestartGroup.changed(fMax) | composerStartRestartGroup.changed(f11) | ((i42 & 3670016) != i13) | composerStartRestartGroup.changed(state5);
                                                                            objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                                                                            if (zChanged4) {
                                                                                modifier = modifierOnSizeChanged;
                                                                                chartDrawableData8 = chartDrawableData15;
                                                                                chartDrawableData9 = chartDrawableData16;
                                                                                list6 = list19;
                                                                                f17 = f30;
                                                                                paint3 = paint;
                                                                                paint4 = paint2;
                                                                                paint5 = paint21;
                                                                                paint6 = paint18;
                                                                                i44 = iM2113toArgb8_81llA;
                                                                                paint7 = paint16;
                                                                                list7 = list18;
                                                                                list8 = list20;
                                                                                i45 = i70;
                                                                                objArr2 = objArr;
                                                                                i46 = i43;
                                                                                i47 = i41;
                                                                                i48 = i69;
                                                                                function15 = function110;
                                                                                i49 = i34;
                                                                                f18 = f31;
                                                                                i50 = i42;
                                                                                pair = pair5;
                                                                                pair2 = pair6;
                                                                                z3 = true;
                                                                                mutableState7 = mutableState6;
                                                                                function23 = function27;
                                                                                objRememberedValue9 = new ChartComposeKt$Chart$6$1(f16, fFloatValue2, f13, fMo305toPx0680j_44, view, viewConfiguration, f12, minMax, jCoerceAtLeast, z7, fMax, f11, mutableState4, mutableState7, stateRememberUpdatedState2, state, state2, state7, state3, chartScrollSnapUnit6, state5, null);
                                                                                chartScrollSnapUnit3 = chartScrollSnapUnit6;
                                                                                composer2 = composerStartRestartGroup;
                                                                                composer2.updateRememberedValue(objRememberedValue9);
                                                                                composer2.endReplaceableGroup();
                                                                                modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifier, objArr2, (Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue9);
                                                                                composer2.startReplaceableGroup(-1224400529);
                                                                                f19 = f18;
                                                                                i51 = i50;
                                                                                f20 = f17;
                                                                                pair3 = pair;
                                                                                pair4 = pair2;
                                                                                paint8 = paint3;
                                                                                paint9 = paint7;
                                                                                chartDrawableData10 = chartDrawableData8;
                                                                                chartDrawableData11 = chartDrawableData9;
                                                                                list9 = list6;
                                                                                i52 = i44;
                                                                                paint10 = paint6;
                                                                                boolean zChanged102 = composer2.changed(f19) | ((i51 & 896) != 256 ? z3 : false) | composer2.changed(f20) | (i46 != 16384 ? z3 : false) | composer2.changed(pair3) | composer2.changed(pair4) | ((i48 & 458752) != 131072 ? z3 : false) | ((i48 & 1879048192) != 536870912 ? z3 : false) | composer2.changedInstance(paint8) | composer2.changedInstance(paint9) | composer2.changedInstance(chartDrawableData10) | composer2.changedInstance(chartDrawableData11) | composer2.changedInstance(list9) | composer2.changed(i52) | ((i48 & 3670016) != 1048576 ? z3 : false) | composer2.changedInstance(paint10) | ((234881024 & i51) != 67108864 ? z3 : false) | (i47 != 2048 ? z3 : false) | ((i51 & 29360128) != 8388608 ? z3 : false) | ((i49 & 7168) != 2048 ? z3 : false) | ((1879048192 & i51) != 536870912 ? z3 : false);
                                                                                list10 = list7;
                                                                                list11 = list8;
                                                                                boolean zChangedInstance32 = zChanged102 | composer2.changedInstance(list10) | (i45 != 4 ? z3 : false) | composer2.changedInstance(list11);
                                                                                if ((i51 & 112) != 32) {
                                                                                }
                                                                                paint11 = paint4;
                                                                                boolean zChangedInstance42 = zChangedInstance32 | z3 | composer2.changedInstance(paint11);
                                                                                paint12 = paint5;
                                                                                zChangedInstance2 = zChangedInstance42 | composer2.changedInstance(paint12);
                                                                                objRememberedValue10 = composer2.rememberedValue();
                                                                                composer3 = composer2;
                                                                                if (zChangedInstance2) {
                                                                                    modifier2 = modifierPointerInput;
                                                                                    final MutableState mutableState142 = mutableState7;
                                                                                    i53 = i68;
                                                                                    j12 = j20;
                                                                                    list12 = list9;
                                                                                    objRememberedValue10 = new Function1() { // from class: com.oplus.aiunit.vision.t43
                                                                                        @Override // kotlin.jvm.functions.Function1
                                                                                        public final Object invoke(Object obj6) {
                                                                                            return ChartComposeKt.v(f19, f4, f20, fM4370constructorimpl6, j, pair3, pair4, i67, paint8, paint9, z6, chartDrawableData10, chartDrawableData11, list12, i53, paint10, j12, minMax, j19, list10, mutableState5, list11, markerLabelFormat, paint11, i52, mutableState142, f27, xLabelFormat, paint12, (DrawScope) obj6);
                                                                                        }
                                                                                    };
                                                                                    i54 = i67;
                                                                                    z4 = z6;
                                                                                    chartDrawableData12 = chartDrawableData10;
                                                                                    chartDrawableData13 = chartDrawableData11;
                                                                                    j13 = j19;
                                                                                    list13 = list10;
                                                                                    composer4 = composer3;
                                                                                    composer4.updateRememberedValue(objRememberedValue10);
                                                                                    composer4.endReplaceableGroup();
                                                                                    CanvasKt.Canvas(modifier2, (Function1) objRememberedValue10, composer4, 0);
                                                                                    if (ComposerKt.isTraceInProgress()) {
                                                                                    }
                                                                                    list14 = list12;
                                                                                    i55 = i53;
                                                                                    j14 = j12;
                                                                                    mutableState8 = mutableState5;
                                                                                    function16 = function15;
                                                                                    function24 = function23;
                                                                                    chartScrollSnapUnit4 = chartScrollSnapUnit3;
                                                                                    f21 = f28;
                                                                                    f22 = f29;
                                                                                    function17 = function111;
                                                                                    f6 = f25;
                                                                                    f23 = f27;
                                                                                    j15 = j11;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            Paint paint22 = new Paint();
                                                            paint22.setAntiAlias(true);
                                                            paint22.setTextSize(fMo304toPxR2X_6o2);
                                                            paint22.setColor(-1);
                                                            paint22.setTextAlign(Paint.Align.LEFT);
                                                            paint22.setFakeBoldText(true);
                                                            composerStartRestartGroup.updateRememberedValue(paint22);
                                                            obj2 = paint22;
                                                            Paint paint212 = (Paint) obj2;
                                                            composerStartRestartGroup.endReplaceableGroup();
                                                            composerStartRestartGroup.startReplaceableGroup(i39);
                                                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                                                            companion = Composer.INSTANCE;
                                                            if (objRememberedValue != companion.getEmpty()) {
                                                            }
                                                            composerStartRestartGroup.endReplaceableGroup();
                                                            composerStartRestartGroup.startReplaceableGroup(1849434622);
                                                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                                            MutableState mutableState102 = (MutableState) objRememberedValue;
                                                            if (objRememberedValue2 == companion2.getEmpty()) {
                                                            }
                                                            MutableState mutableState112 = (MutableState) objRememberedValue2;
                                                            composerStartRestartGroup.endReplaceableGroup();
                                                            if (chartDrawableData15 == null) {
                                                            }
                                                            if (chartDrawableData16 == null) {
                                                            }
                                                            composerStartRestartGroup.startReplaceableGroup(-1633490746);
                                                            zChanged = composerStartRestartGroup.changed(listD3) | composerStartRestartGroup.changed(listD4);
                                                            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                                                            if (!zChanged) {
                                                                List listCreateListBuilder2 = CollectionsKt.createListBuilder();
                                                                if (chartDrawableData15 != null) {
                                                                    while (r4.hasNext()) {
                                                                    }
                                                                    Unit unit3 = Unit.INSTANCE;
                                                                }
                                                                if (chartDrawableData16 != null) {
                                                                    while (r4.hasNext()) {
                                                                    }
                                                                    Unit unit22 = Unit.INSTANCE;
                                                                }
                                                                objRememberedValue3 = CollectionsKt.toList(CollectionsKt.toSortedSet(CollectionsKt.build(listCreateListBuilder2)));
                                                                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                                                                List list202 = (List) objRememberedValue3;
                                                                composerStartRestartGroup.endReplaceableGroup();
                                                                stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(list202, composerStartRestartGroup, 0);
                                                                int i702 = i36 & 14;
                                                                State stateRememberUpdatedState22 = SnapshotStateKt.rememberUpdatedState(mutableState2, composerStartRestartGroup, i702);
                                                                MutableState<Integer> mutableState122 = mutableState2;
                                                                State stateRememberUpdatedState32 = SnapshotStateKt.rememberUpdatedState(function110, composerStartRestartGroup, i34 & 14);
                                                                State stateRememberUpdatedState42 = SnapshotStateKt.rememberUpdatedState(function111, composerStartRestartGroup, (i34 >> 3) & 14);
                                                                State stateRememberUpdatedState52 = SnapshotStateKt.rememberUpdatedState(function27, composerStartRestartGroup, (i34 >> 6) & 14);
                                                                composerStartRestartGroup.startReplaceableGroup(1849434622);
                                                                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                                                                companion3 = Composer.INSTANCE;
                                                                if (objRememberedValue4 != companion3.getEmpty()) {
                                                                }
                                                                final MutableState mutableState132 = (MutableState) objRememberedValue4;
                                                                composerStartRestartGroup.endReplaceableGroup();
                                                                float fMo305toPx0680j_47 = density.mo305toPx0680j_4(Dp.m4370constructorimpl(fM4370constructorimpl4 + f30));
                                                                float fMo305toPx0680j_422 = density.mo305toPx0680j_4(fM4370constructorimpl4);
                                                                float f312 = fM4370constructorimpl4;
                                                                float fMo305toPx0680j_432 = density.mo305toPx0680j_4(Dp.m4370constructorimpl(f4));
                                                                float fMo305toPx0680j_442 = density.mo305toPx0680j_4(Dp.m4370constructorimpl(Dp.m4370constructorimpl(f25) - fM4370constructorimpl6));
                                                                if (j > 0) {
                                                                    state = stateRememberUpdatedState;
                                                                    fFloatValue = f10;
                                                                    float fFloatValue22 = ((Number) mutableState132.getValue()).floatValue() - density.mo305toPx0680j_4(f30);
                                                                    float fMo305toPx0680j_452 = density.mo305toPx0680j_4(Dp.m4370constructorimpl(600));
                                                                    if (chartDrawableData15 == null) {
                                                                    }
                                                                    if (chartDrawableData16 == null) {
                                                                    }
                                                                    float fMo305toPx0680j_462 = density.mo305toPx0680j_4(Dp.m4370constructorimpl(Math.max(pointRadiusDp, pointRadiusDp2)));
                                                                    float f322 = 16;
                                                                    State stateRememberUpdatedState62 = SnapshotStateKt.rememberUpdatedState(Float.valueOf(Math.max(4 * fMo305toPx0680j_462, density.mo305toPx0680j_4(Dp.m4370constructorimpl(f322)))), composerStartRestartGroup, 0);
                                                                    if (f12 <= f10) {
                                                                    }
                                                                    long jCoerceAtLeast2 = RangesKt.coerceAtLeast(minMax.getSecond().longValue() - j, minMax.getFirst().longValue());
                                                                    boolean z72 = jCoerceAtLeast2 <= minMax.getFirst().longValue();
                                                                    float fMax2 = Math.max(viewConfiguration.getTouchSlop() * 2.0f, density.mo305toPx0680j_4(Dp.m4370constructorimpl(f322)));
                                                                    if (chartDrawableData15 == null) {
                                                                    }
                                                                    if (chartDrawableData16 == null) {
                                                                    }
                                                                    Long lValueOf22 = Long.valueOf(j21);
                                                                    Long lValueOf32 = Long.valueOf(j);
                                                                    Pair<Float, Float> pair52 = pairJ;
                                                                    composerStartRestartGroup.startReplaceableGroup(-1224400529);
                                                                    Pair<Float, Float> pair62 = pairJ2;
                                                                    if (((i36 & 458752) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) <= i11) {
                                                                    }
                                                                    f15 = f14;
                                                                    j10 = j9;
                                                                    if ((i36 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 131072) {
                                                                    }
                                                                    i41 = i36 & 7168;
                                                                    zChanged2 = z8 | (i41 == 2048) | composerStartRestartGroup.changed(jCoerceAtLeast2);
                                                                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                                                                    if (zChanged2) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                scopeUpdateScope.updateScope(function25);
                                            }
                                            composerStartRestartGroup.skipToGroupEnd();
                                            i54 = i;
                                            j15 = j2;
                                            chartScrollSnapUnit4 = chartScrollSnapUnit;
                                            j13 = j3;
                                            j14 = j4;
                                            function16 = function1;
                                            function17 = function12;
                                            function24 = function2;
                                            f23 = f5;
                                            composer4 = composerStartRestartGroup;
                                            chartDrawableData12 = chartDrawableData3;
                                            list14 = listEmptyList;
                                            chartDrawableData13 = chartDrawableData4;
                                            list13 = list3;
                                            i55 = i2;
                                            f22 = f2;
                                            f21 = f3;
                                            z4 = z;
                                            mutableState8 = mutableState;
                                            ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composer4.endRestartGroup();
                                            if (scopeUpdateScopeEndRestartGroup2 != null) {
                                                final float f33 = f6;
                                                function25 = new Function2() { // from class: com.oplus.aiunit.vision.u43
                                                    @Override // kotlin.jvm.functions.Function2
                                                    public final Object invoke(Object obj6, Object obj7) {
                                                        return ChartComposeKt.Q(f33, chartDrawableData12, chartDrawableData13, list13, list14, i54, i55, f22, f21, z4, mutableState8, markerLabelFormat, f4, minMax, j, j15, chartScrollSnapUnit4, j13, j14, xLabelFormat, function16, function17, function24, f23, i3, i4, i5, i6, (Composer) obj6, ((Integer) obj7).intValue());
                                                    }
                                                };
                                                scopeUpdateScope = scopeUpdateScopeEndRestartGroup2;
                                                scopeUpdateScope.updateScope(function25);
                                            }
                                            return;
                                        }
                                        i22 |= 12582912;
                                        i25 = i24;
                                        i26 = i6 & 262144;
                                        if (i26 == 0) {
                                        }
                                        if ((i4 & 805306368) == 0) {
                                        }
                                        i27 = i6 & i13;
                                        if (i27 == 0) {
                                        }
                                        i29 = i6 & 2097152;
                                        if (i29 == 0) {
                                        }
                                        int i602 = i28;
                                        i30 = i6 & 4194304;
                                        if (i30 == 0) {
                                        }
                                        i32 = i6 & 8388608;
                                        if (i32 == 0) {
                                        }
                                        if ((i58 & 306783379) == 306783378) {
                                            composerStartRestartGroup.startDefaults();
                                            if ((i3 & 1) != 0) {
                                                if (i56 != 0) {
                                                }
                                                if (i57 != 0) {
                                                }
                                                if (i59 != 0) {
                                                }
                                                if (i8 == 0) {
                                                }
                                                if (i9 != 0) {
                                                }
                                                if (i10 == 0) {
                                                }
                                                if (i12 == 0) {
                                                }
                                                i34 = i33;
                                                float fM4370constructorimpl22 = i15 == 0 ? Dp.m4370constructorimpl(22) : f2;
                                                if (i17 == 0) {
                                                }
                                                if (i19 == 0) {
                                                }
                                                if (i21 == 0) {
                                                }
                                                if ((i6 & 32768) == 0) {
                                                }
                                                if (i23 == 0) {
                                                }
                                                if (i25 == 0) {
                                                }
                                                if (i26 == 0) {
                                                }
                                                if (i27 == 0) {
                                                }
                                                if (i29 == 0) {
                                                }
                                                if (i30 == 0) {
                                                }
                                                float f242 = fM4370constructorimpl3;
                                                List<ChartDrawableData> list152 = listEmptyList2;
                                                if (i32 == 0) {
                                                }
                                                chartDrawableData5 = chartDrawableData4;
                                                f7 = f6;
                                                function22 = function26;
                                                chartScrollSnapUnit2 = chartScrollSnapUnit5;
                                                i35 = i64;
                                                i36 = i22;
                                                i37 = -1;
                                                i38 = 5004770;
                                                i39 = 1849434622;
                                                z2 = z5;
                                                chartDrawableData6 = chartDrawableData3;
                                                list4 = listEmptyList;
                                                i40 = i63;
                                                function13 = function19;
                                                mutableState2 = mutableState9;
                                                j5 = j16;
                                                f8 = fM4370constructorimpl22;
                                                f9 = f242;
                                                j6 = j17;
                                                list5 = list152;
                                                function14 = function18;
                                                j7 = jLongValue;
                                                composerStartRestartGroup.endDefaults();
                                                final float f252 = f7;
                                                if (ComposerKt.isTraceInProgress()) {
                                                }
                                                if (minMax.getFirst().longValue() != minMax.getSecond().longValue()) {
                                                }
                                            }
                                        }
                                        scopeUpdateScope.updateScope(function25);
                                    }
                                    i58 |= 805306368;
                                    i19 = i18;
                                    i20 = i6 & 1024;
                                    if (i20 != 0) {
                                    }
                                    if ((i4 & 48) == 0) {
                                    }
                                    if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                                    }
                                    if ((i4 & ConfigPackage.FRAME_SIZE_4) == 0) {
                                    }
                                    if ((i4 & 24576) == 0) {
                                    }
                                    if ((i4 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                                    }
                                    i23 = i6 & 65536;
                                    if (i23 != 0) {
                                    }
                                    i24 = i6 & i11;
                                    if (i24 == 0) {
                                    }
                                    i26 = i6 & 262144;
                                    if (i26 == 0) {
                                    }
                                    if ((i4 & 805306368) == 0) {
                                    }
                                    i27 = i6 & i13;
                                    if (i27 == 0) {
                                    }
                                    i29 = i6 & 2097152;
                                    if (i29 == 0) {
                                    }
                                    int i6022 = i28;
                                    i30 = i6 & 4194304;
                                    if (i30 == 0) {
                                    }
                                    i32 = i6 & 8388608;
                                    if (i32 == 0) {
                                    }
                                    if ((i58 & 306783379) == 306783378) {
                                    }
                                    scopeUpdateScope.updateScope(function25);
                                }
                                i58 |= 100663296;
                                i17 = i16;
                                i18 = i6 & 512;
                                if (i18 != 0) {
                                }
                                i19 = i18;
                                i20 = i6 & 1024;
                                if (i20 != 0) {
                                }
                                if ((i4 & 48) == 0) {
                                }
                                if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                                }
                                if ((i4 & ConfigPackage.FRAME_SIZE_4) == 0) {
                                }
                                if ((i4 & 24576) == 0) {
                                }
                                if ((i4 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                                }
                                i23 = i6 & 65536;
                                if (i23 != 0) {
                                }
                                i24 = i6 & i11;
                                if (i24 == 0) {
                                }
                                i26 = i6 & 262144;
                                if (i26 == 0) {
                                }
                                if ((i4 & 805306368) == 0) {
                                }
                                i27 = i6 & i13;
                                if (i27 == 0) {
                                }
                                i29 = i6 & 2097152;
                                if (i29 == 0) {
                                }
                                int i60222 = i28;
                                i30 = i6 & 4194304;
                                if (i30 == 0) {
                                }
                                i32 = i6 & 8388608;
                                if (i32 == 0) {
                                }
                                if ((i58 & 306783379) == 306783378) {
                                }
                                scopeUpdateScope.updateScope(function25);
                            }
                            i58 |= 12582912;
                            i15 = i14;
                            i16 = i6 & 256;
                            if (i16 == 0) {
                            }
                            i17 = i16;
                            i18 = i6 & 512;
                            if (i18 != 0) {
                            }
                            i19 = i18;
                            i20 = i6 & 1024;
                            if (i20 != 0) {
                            }
                            if ((i4 & 48) == 0) {
                            }
                            if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                            }
                            if ((i4 & ConfigPackage.FRAME_SIZE_4) == 0) {
                            }
                            if ((i4 & 24576) == 0) {
                            }
                            if ((i4 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                            }
                            i23 = i6 & 65536;
                            if (i23 != 0) {
                            }
                            i24 = i6 & i11;
                            if (i24 == 0) {
                            }
                            i26 = i6 & 262144;
                            if (i26 == 0) {
                            }
                            if ((i4 & 805306368) == 0) {
                            }
                            i27 = i6 & i13;
                            if (i27 == 0) {
                            }
                            i29 = i6 & 2097152;
                            if (i29 == 0) {
                            }
                            int i602222 = i28;
                            i30 = i6 & 4194304;
                            if (i30 == 0) {
                            }
                            i32 = i6 & 8388608;
                            if (i32 == 0) {
                            }
                            if ((i58 & 306783379) == 306783378) {
                            }
                            scopeUpdateScope.updateScope(function25);
                        }
                        i58 |= 1572864;
                        i13 = 1048576;
                        i14 = i6 & 128;
                        if (i14 != 0) {
                        }
                        i15 = i14;
                        i16 = i6 & 256;
                        if (i16 == 0) {
                        }
                        i17 = i16;
                        i18 = i6 & 512;
                        if (i18 != 0) {
                        }
                        i19 = i18;
                        i20 = i6 & 1024;
                        if (i20 != 0) {
                        }
                        if ((i4 & 48) == 0) {
                        }
                        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                        }
                        if ((i4 & ConfigPackage.FRAME_SIZE_4) == 0) {
                        }
                        if ((i4 & 24576) == 0) {
                        }
                        if ((i4 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        }
                        i23 = i6 & 65536;
                        if (i23 != 0) {
                        }
                        i24 = i6 & i11;
                        if (i24 == 0) {
                        }
                        i26 = i6 & 262144;
                        if (i26 == 0) {
                        }
                        if ((i4 & 805306368) == 0) {
                        }
                        i27 = i6 & i13;
                        if (i27 == 0) {
                        }
                        i29 = i6 & 2097152;
                        if (i29 == 0) {
                        }
                        int i6022222 = i28;
                        i30 = i6 & 4194304;
                        if (i30 == 0) {
                        }
                        i32 = i6 & 8388608;
                        if (i32 == 0) {
                        }
                        if ((i58 & 306783379) == 306783378) {
                        }
                        scopeUpdateScope.updateScope(function25);
                    }
                    i58 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    i11 = 131072;
                    i12 = i6 & 64;
                    if (i12 == 0) {
                    }
                    i13 = 1048576;
                    i14 = i6 & 128;
                    if (i14 != 0) {
                    }
                    i15 = i14;
                    i16 = i6 & 256;
                    if (i16 == 0) {
                    }
                    i17 = i16;
                    i18 = i6 & 512;
                    if (i18 != 0) {
                    }
                    i19 = i18;
                    i20 = i6 & 1024;
                    if (i20 != 0) {
                    }
                    if ((i4 & 48) == 0) {
                    }
                    if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                    }
                    if ((i4 & ConfigPackage.FRAME_SIZE_4) == 0) {
                    }
                    if ((i4 & 24576) == 0) {
                    }
                    if ((i4 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    }
                    i23 = i6 & 65536;
                    if (i23 != 0) {
                    }
                    i24 = i6 & i11;
                    if (i24 == 0) {
                    }
                    i26 = i6 & 262144;
                    if (i26 == 0) {
                    }
                    if ((i4 & 805306368) == 0) {
                    }
                    i27 = i6 & i13;
                    if (i27 == 0) {
                    }
                    i29 = i6 & 2097152;
                    if (i29 == 0) {
                    }
                    int i60222222 = i28;
                    i30 = i6 & 4194304;
                    if (i30 == 0) {
                    }
                    i32 = i6 & 8388608;
                    if (i32 == 0) {
                    }
                    if ((i58 & 306783379) == 306783378) {
                    }
                    scopeUpdateScope.updateScope(function25);
                }
                i58 |= 24576;
                listEmptyList = list2;
                i10 = i6 & 32;
                if (i10 != 0) {
                }
                i11 = 131072;
                i12 = i6 & 64;
                if (i12 == 0) {
                }
                i13 = 1048576;
                i14 = i6 & 128;
                if (i14 != 0) {
                }
                i15 = i14;
                i16 = i6 & 256;
                if (i16 == 0) {
                }
                i17 = i16;
                i18 = i6 & 512;
                if (i18 != 0) {
                }
                i19 = i18;
                i20 = i6 & 1024;
                if (i20 != 0) {
                }
                if ((i4 & 48) == 0) {
                }
                if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                }
                if ((i4 & ConfigPackage.FRAME_SIZE_4) == 0) {
                }
                if ((i4 & 24576) == 0) {
                }
                if ((i4 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                }
                i23 = i6 & 65536;
                if (i23 != 0) {
                }
                i24 = i6 & i11;
                if (i24 == 0) {
                }
                i26 = i6 & 262144;
                if (i26 == 0) {
                }
                if ((i4 & 805306368) == 0) {
                }
                i27 = i6 & i13;
                if (i27 == 0) {
                }
                i29 = i6 & 2097152;
                if (i29 == 0) {
                }
                int i602222222 = i28;
                i30 = i6 & 4194304;
                if (i30 == 0) {
                }
                i32 = i6 & 8388608;
                if (i32 == 0) {
                }
                if ((i58 & 306783379) == 306783378) {
                }
                scopeUpdateScope.updateScope(function25);
            }
            i58 |= ConfigPackage.FRAME_SIZE_4;
            list3 = list;
            i9 = i6 & 16;
            if (i9 == 0) {
            }
            listEmptyList = list2;
            i10 = i6 & 32;
            if (i10 != 0) {
            }
            i11 = 131072;
            i12 = i6 & 64;
            if (i12 == 0) {
            }
            i13 = 1048576;
            i14 = i6 & 128;
            if (i14 != 0) {
            }
            i15 = i14;
            i16 = i6 & 256;
            if (i16 == 0) {
            }
            i17 = i16;
            i18 = i6 & 512;
            if (i18 != 0) {
            }
            i19 = i18;
            i20 = i6 & 1024;
            if (i20 != 0) {
            }
            if ((i4 & 48) == 0) {
            }
            if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            }
            if ((i4 & ConfigPackage.FRAME_SIZE_4) == 0) {
            }
            if ((i4 & 24576) == 0) {
            }
            if ((i4 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            }
            i23 = i6 & 65536;
            if (i23 != 0) {
            }
            i24 = i6 & i11;
            if (i24 == 0) {
            }
            i26 = i6 & 262144;
            if (i26 == 0) {
            }
            if ((i4 & 805306368) == 0) {
            }
            i27 = i6 & i13;
            if (i27 == 0) {
            }
            i29 = i6 & 2097152;
            if (i29 == 0) {
            }
            int i6022222222 = i28;
            i30 = i6 & 4194304;
            if (i30 == 0) {
            }
            i32 = i6 & 8388608;
            if (i32 == 0) {
            }
            if ((i58 & 306783379) == 306783378) {
            }
            scopeUpdateScope.updateScope(function25);
        }
        i58 |= RendererCapabilities.DECODER_SUPPORT_MASK;
        chartDrawableData4 = chartDrawableData2;
        i8 = i6 & 8;
        if (i8 != 0) {
        }
        list3 = list;
        i9 = i6 & 16;
        if (i9 == 0) {
        }
        listEmptyList = list2;
        i10 = i6 & 32;
        if (i10 != 0) {
        }
        i11 = 131072;
        i12 = i6 & 64;
        if (i12 == 0) {
        }
        i13 = 1048576;
        i14 = i6 & 128;
        if (i14 != 0) {
        }
        i15 = i14;
        i16 = i6 & 256;
        if (i16 == 0) {
        }
        i17 = i16;
        i18 = i6 & 512;
        if (i18 != 0) {
        }
        i19 = i18;
        i20 = i6 & 1024;
        if (i20 != 0) {
        }
        if ((i4 & 48) == 0) {
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
        }
        if ((i4 & ConfigPackage.FRAME_SIZE_4) == 0) {
        }
        if ((i4 & 24576) == 0) {
        }
        if ((i4 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
        }
        i23 = i6 & 65536;
        if (i23 != 0) {
        }
        i24 = i6 & i11;
        if (i24 == 0) {
        }
        i26 = i6 & 262144;
        if (i26 == 0) {
        }
        if ((i4 & 805306368) == 0) {
        }
        i27 = i6 & i13;
        if (i27 == 0) {
        }
        i29 = i6 & 2097152;
        if (i29 == 0) {
        }
        int i60222222222 = i28;
        i30 = i6 & 4194304;
        if (i30 == 0) {
        }
        i32 = i6 & 8388608;
        if (i32 == 0) {
        }
        if ((i58 & 306783379) == 306783378) {
        }
        scopeUpdateScope.updateScope(function25);
    }

    public static final Unit j(float f, ChartDrawableData chartDrawableData, ChartDrawableData chartDrawableData2, List list, List list2, int i, int i2, float f2, float f3, boolean z, MutableState mutableState, Function3 function3, float f4, Pair pair, long j, long j2, ChartScrollSnapUnit chartScrollSnapUnit, long j3, long j4, Function1 function1, Function1 function12, Function1 function13, Function2 function2, float f5, int i3, int i4, int i5, int i6, Composer composer, int i7) {
        i(f, chartDrawableData, chartDrawableData2, list, list2, i, i2, f2, f3, z, mutableState, function3, f4, pair, j, j2, chartScrollSnapUnit, j3, j4, function1, function12, function13, function2, f5, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), RecomposeScopeImplKt.updateChangedFlags(i4), RecomposeScopeImplKt.updateChangedFlags(i5), i6);
        return Unit.INSTANCE;
    }

    public static final long k(MutableState<Long> mutableState) {
        return mutableState.getValue().longValue();
    }

    public static final void l(MutableState<Long> mutableState, long j) {
        mutableState.setValue(Long.valueOf(j));
    }

    public static final Pair<Long, Long> m(MutableState<Pair<Long, Long>> mutableState) {
        return mutableState.getValue();
    }

    public static final void n(MutableState<Pair<Long, Long>> mutableState, Pair<Long, Long> pair) {
        mutableState.setValue(pair);
    }

    public static final List<Long> o(State<? extends List<Long>> state) {
        return state.getValue();
    }

    public static final MutableState<Integer> p(State<? extends MutableState<Integer>> state) {
        return state.getValue();
    }

    public static final Function1<Integer, Unit> q(State<? extends Function1<? super Integer, Unit>> state) {
        return (Function1) state.getValue();
    }

    public static final Function1<Long, Unit> r(State<? extends Function1<? super Long, Unit>> state) {
        return (Function1) state.getValue();
    }

    public static final Function2<Long, ChartScrollDirection, Long> s(State<? extends Function2<? super Long, ? super ChartScrollDirection, Long>> state) {
        return (Function2) state.getValue();
    }

    public static final float t(State<Float> state) {
        return state.getValue().floatValue();
    }

    public static final Unit u(MutableState mutableState, IntSize intSize) {
        mutableState.setValue(Float.valueOf(IntSize.m4540getWidthimpl(intSize.getPackedValue())));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:144:0x04dd  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x082c  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x085c  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x086d  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0877  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x087c  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0883  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0888  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x089e  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x04e0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit v(float f, float f2, float f3, float f4, long j, final Pair pair, final Pair pair2, int i, Paint paint, Paint paint2, boolean z, ChartDrawableData chartDrawableData, ChartDrawableData chartDrawableData2, List list, int i2, Paint paint3, long j2, Pair pair3, long j3, List list2, MutableState mutableState, List list3, Function3 function3, Paint paint4, int i3, MutableState mutableState2, float f5, Function1 function1, Paint paint5, DrawScope drawScope) {
        Float fValueOf;
        Float fValueOf2;
        Float f6;
        float f7;
        float f8;
        ArrayList arrayList;
        List listEmptyList;
        Object next;
        Object next2;
        DrawScope drawScope2;
        int i4;
        Float f9;
        int i5;
        float f10;
        int i6;
        int i7;
        MutableState mutableState3;
        DrawScope drawScope3;
        float f11;
        Float y;
        Float y2;
        float fN;
        List list4;
        List<ChartXY> listD;
        Object next3;
        List<ChartXY> listD2;
        Object obj;
        float f12;
        Object next4;
        List list5;
        Iterator it;
        List list6;
        Paint.FontMetrics fontMetrics;
        RightAxisLabelEntry rightAxisLabelEntry;
        RightAuxiliaryLabelEntry rightAuxiliaryLabelEntry;
        Float f13;
        Float y3;
        boolean z2 = z;
        DrawScope Canvas = drawScope;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        final Rect rect = new Rect(Canvas.mo305toPx0680j_4(f), Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(f2)), Size.m1887getWidthimpl(Canvas.mo2602getSizeNHjbRc()) - Canvas.mo305toPx0680j_4(f3), Size.m1884getHeightimpl(Canvas.mo2602getSizeNHjbRc()) - Canvas.mo305toPx0680j_4(f4));
        float width = j > 0 ? rect.getWidth() / j : 0.0f;
        if (pair != null) {
            float fFloatValue = ((Number) pair.getSecond()).floatValue() - ((Number) pair.getFirst()).floatValue();
            fValueOf = Float.valueOf(fFloatValue == 0.0f ? 0.0f : rect.getHeight() / fFloatValue);
        } else {
            fValueOf = null;
        }
        if (pair2 != null) {
            float fFloatValue2 = ((Number) pair2.getSecond()).floatValue() - ((Number) pair2.getFirst()).floatValue();
            fValueOf2 = Float.valueOf(fFloatValue2 == 0.0f ? 0.0f : rect.getHeight() / fFloatValue2);
        } else {
            fValueOf2 = null;
        }
        long jColor = ColorKt.Color(4292927712L);
        float fMo305toPx0680j_4 = Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(5));
        PathEffect pathEffectDashPathEffect = PathEffect.INSTANCE.dashPathEffect(new float[]{fMo305toPx0680j_4, fMo305toPx0680j_4}, 0.0f);
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i, 1);
        IntRange intRange = new IntRange(0, iCoerceAtLeast);
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
        Iterator<Integer> it2 = intRange.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Float.valueOf(rect.getBottom() - ((rect.getHeight() * ((IntIterator) it2).nextInt()) / iCoerceAtLeast)));
        }
        int i8 = 0;
        for (Object obj2 : arrayList2) {
            int i9 = i8 + 1;
            if (i8 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            float fFloatValue3 = ((Number) obj2).floatValue();
            boolean z3 = z2 && (i8 == 0 || i8 == iCoerceAtLeast);
            float left = z3 ? 0.0f : rect.getLeft();
            float fM1887getWidthimpl = z3 ? Size.m1887getWidthimpl(Canvas.mo2602getSizeNHjbRc()) : rect.getRight();
            long jOffset = OffsetKt.Offset(left, fFloatValue3);
            long jOffset2 = OffsetKt.Offset(fM1887getWidthimpl, fFloatValue3);
            Float f14 = fValueOf;
            long j4 = jColor;
            ArrayList arrayList3 = arrayList2;
            DrawScope drawScope4 = Canvas;
            DrawScope.m2589drawLineNGM6Ib0$default(drawScope4, j4, jOffset, jOffset2, 1.0f, 0, pathEffectDashPathEffect, 0.0f, null, 0, 464, null);
            arrayList2 = arrayList3;
            Canvas = drawScope4;
            jColor = j4;
            i8 = i9;
            fValueOf = f14;
        }
        ArrayList arrayList4 = arrayList2;
        DrawScope drawScope5 = Canvas;
        Float f15 = fValueOf;
        PathEffect pathEffect = pathEffectDashPathEffect;
        long j5 = jColor;
        Paint.FontMetrics fontMetrics2 = paint.getFontMetrics();
        float f16 = 2;
        float fM1887getWidthimpl2 = Size.m1887getWidthimpl(drawScope5.mo2602getSizeNHjbRc()) - drawScope5.mo305toPx0680j_4(Dp.m4370constructorimpl(f16));
        Paint.FontMetrics fontMetrics3 = paint2.getFontMetrics();
        float f17 = fontMetrics3.bottom - fontMetrics3.top;
        if (z2) {
            float textSize = paint.getTextSize();
            f8 = 3.0f;
            IntRange intRange2 = new IntRange(0, iCoerceAtLeast);
            f6 = f15;
            f7 = width;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange2, 10));
            Iterator<Integer> it3 = intRange2.iterator();
            while (it3.hasNext()) {
                int iNextInt = ((IntIterator) it3).nextInt();
                arrayList.add(Float.valueOf(iNextInt == 0 ? -drawScope5.mo305toPx0680j_4(Dp.m4370constructorimpl(f16)) : iNextInt == iCoerceAtLeast ? textSize : textSize / 3.0f));
            }
        } else {
            f6 = f15;
            f7 = width;
            f8 = 3.0f;
            arrayList = null;
        }
        if (chartDrawableData != null) {
            Pair pairJ = pair == null ? chartDrawableData.j() : pair;
            IntRange intRange3 = new IntRange(0, iCoerceAtLeast);
            Pair pair4 = pairJ;
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange3, 10));
            Iterator<Integer> it4 = intRange3.iterator();
            while (it4.hasNext()) {
                arrayList5.add(Float.valueOf(((Number) pair4.getFirst()).floatValue() + (((((Number) pair4.getSecond()).floatValue() - ((Number) pair4.getFirst()).floatValue()) * ((IntIterator) it4).nextInt()) / iCoerceAtLeast)));
            }
            Iterator it5 = arrayList5.iterator();
            int i10 = 0;
            while (it5.hasNext()) {
                Object next5 = it5.next();
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                float fFloatValue4 = ((Number) next5).floatValue();
                Iterator it6 = it5;
                Canvas nativeCanvas = AndroidCanvas_androidKt.getNativeCanvas(drawScope5.getDrawContext().getCanvas());
                String strInvoke = chartDrawableData.f().invoke(Float.valueOf(fFloatValue4));
                float left2 = rect.getLeft() - drawScope5.mo305toPx0680j_4(Dp.m4370constructorimpl(f16));
                float fFloatValue5 = ((Number) arrayList4.get(i10)).floatValue();
                Intrinsics.checkNotNull(fontMetrics2);
                nativeCanvas.drawText(strInvoke, left2, G(z2, arrayList, i10, fFloatValue5, fontMetrics2), paint);
                it5 = it6;
                i10 = i11;
            }
            Unit unit = Unit.INSTANCE;
        }
        if (chartDrawableData2 != null) {
            Pair pairJ2 = pair2 == null ? chartDrawableData2.j() : pair2;
            IntRange intRange4 = new IntRange(0, iCoerceAtLeast);
            ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange4, 10));
            Iterator<Integer> it7 = intRange4.iterator();
            while (it7.hasNext()) {
                arrayList6.add(Float.valueOf(((Number) pairJ2.getFirst()).floatValue() + (((((Number) pairJ2.getSecond()).floatValue() - ((Number) pairJ2.getFirst()).floatValue()) * ((IntIterator) it7).nextInt()) / iCoerceAtLeast)));
            }
            listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList6, 10));
            Iterator it8 = arrayList6.iterator();
            int i12 = 0;
            while (it8.hasNext()) {
                Object next6 = it8.next();
                int i13 = i12 + 1;
                if (i12 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                float fFloatValue6 = ((Number) next6).floatValue();
                float fFloatValue7 = ((Number) arrayList4.get(i12)).floatValue();
                Intrinsics.checkNotNull(fontMetrics3);
                float fG = G(z2, arrayList, i12, fFloatValue7, fontMetrics3);
                listEmptyList.add(new RightAxisLabelEntry(i12, chartDrawableData2.f().invoke(Float.valueOf(fFloatValue6)), fG, M(rect, fontMetrics3, drawScope5, fG)));
                it8 = it8;
                z2 = z;
                i12 = i13;
            }
        } else {
            listEmptyList = null;
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List list7 = listEmptyList;
        Iterator it9 = list7.iterator();
        while (true) {
            if (!it9.hasNext()) {
                next = null;
                break;
            }
            next = it9.next();
            if (((RightAxisLabelEntry) next).getIndex() == 0) {
                break;
            }
        }
        RightAxisLabelEntry rightAxisLabelEntry2 = (RightAxisLabelEntry) next;
        Iterator it10 = list7.iterator();
        while (true) {
            if (!it10.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it10.next();
            if (((RightAxisLabelEntry) next2).getIndex() == iCoerceAtLeast) {
                break;
            }
        }
        RightAxisLabelEntry rightAxisLabelEntry3 = (RightAxisLabelEntry) next2;
        List list8 = list;
        ArrayList<RightAuxiliaryLabelEntry> arrayList7 = new ArrayList();
        Iterator it11 = list8.iterator();
        while (it11.hasNext()) {
            ChartDrawableData chartDrawableData3 = (ChartDrawableData) it11.next();
            Iterator<T> it12 = chartDrawableData3.d().iterator();
            while (true) {
                if (!it12.hasNext()) {
                    next4 = null;
                    break;
                }
                next4 = it12.next();
                if (((ChartXY) next4).getY() != null) {
                    break;
                }
            }
            ChartXY chartXY = (ChartXY) next4;
            if (chartXY == null || (y3 = chartXY.getY()) == null) {
                list5 = list7;
            } else {
                float fFloatValue8 = y3.floatValue();
                list5 = list7;
                List listSplit$default = StringsKt.split$default((CharSequence) chartDrawableData3.f().invoke(y3), new char[]{'\n'}, false, 0, 6, (Object) null);
                ArrayList arrayList8 = new ArrayList();
                Iterator it13 = listSplit$default.iterator();
                while (it13.hasNext()) {
                    Iterator it14 = it13;
                    Object next7 = it14.next();
                    if (((String) next7).length() > 0) {
                        arrayList8.add(next7);
                    }
                    it13 = it14;
                }
                if (!arrayList8.isEmpty()) {
                    float size = arrayList8.size() * f17;
                    list6 = list8;
                    f13 = fValueOf2;
                    float fP = P(rect, pair2, f13, fFloatValue8) - (size / 2.0f);
                    rightAxisLabelEntry = rightAxisLabelEntry2;
                    Rect rectL = L(rect, drawScope5, f17, fP, arrayList8.size());
                    fontMetrics = fontMetrics3;
                    if (rightAxisLabelEntry3 != null && F(rectL, rightAxisLabelEntry3.getBounds())) {
                        fP = rightAxisLabelEntry3.getBounds().getBottom();
                        rectL = L(rect, drawScope5, f17, fP, arrayList8.size());
                    }
                    if (rightAxisLabelEntry != null && F(rectL, rightAxisLabelEntry.getBounds())) {
                        fP = rightAxisLabelEntry.getBounds().getTop() - size;
                    }
                    Rect rectL2 = L(rect, drawScope5, f17, w(rect, fP, size), arrayList8.size());
                    Long labelColor = chartDrawableData3.getLabelColor();
                    it = it11;
                    rightAuxiliaryLabelEntry = new RightAuxiliaryLabelEntry(arrayList8, rectL2, labelColor != null ? (int) labelColor.longValue() : i3);
                }
                if (rightAuxiliaryLabelEntry == null) {
                    arrayList7.add(rightAuxiliaryLabelEntry);
                }
                list7 = list5;
                it11 = it;
                fValueOf2 = f13;
                rightAxisLabelEntry2 = rightAxisLabelEntry;
                fontMetrics3 = fontMetrics;
                list8 = list6;
            }
            list6 = list8;
            rightAxisLabelEntry = rightAxisLabelEntry2;
            fontMetrics = fontMetrics3;
            it = it11;
            f13 = fValueOf2;
            rightAuxiliaryLabelEntry = null;
            if (rightAuxiliaryLabelEntry == null) {
            }
            list7 = list5;
            it11 = it;
            fValueOf2 = f13;
            rightAxisLabelEntry2 = rightAxisLabelEntry;
            fontMetrics3 = fontMetrics;
            list8 = list6;
        }
        List list9 = list7;
        List list10 = list8;
        Paint.FontMetrics fontMetrics4 = fontMetrics3;
        final Float f18 = fValueOf2;
        ArrayList arrayList9 = new ArrayList();
        for (Object obj3 : list9) {
            RightAxisLabelEntry rightAxisLabelEntry4 = (RightAxisLabelEntry) obj3;
            if (rightAxisLabelEntry4.getIndex() != 0 && rightAxisLabelEntry4.getIndex() != iCoerceAtLeast) {
                arrayList9.add(obj3);
            }
        }
        ArrayList arrayList10 = new ArrayList();
        for (Object obj4 : arrayList9) {
            RightAxisLabelEntry rightAxisLabelEntry5 = (RightAxisLabelEntry) obj4;
            if (!arrayList7.isEmpty()) {
                Iterator it15 = arrayList7.iterator();
                while (true) {
                    if (!it15.hasNext()) {
                        break;
                    }
                    if (F(rightAxisLabelEntry5.getBounds(), ((RightAuxiliaryLabelEntry) it15.next()).getBounds())) {
                        arrayList10.add(obj4);
                        break;
                    }
                }
            }
        }
        ArrayList arrayList11 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList10, 10));
        Iterator it16 = arrayList10.iterator();
        while (it16.hasNext()) {
            arrayList11.add(Integer.valueOf(((RightAxisLabelEntry) it16.next()).getIndex()));
        }
        Set set = CollectionsKt.toSet(arrayList11);
        ArrayList<RightAxisLabelEntry> arrayList12 = new ArrayList();
        for (Object obj5 : list9) {
            RightAxisLabelEntry rightAxisLabelEntry6 = (RightAxisLabelEntry) obj5;
            if (rightAxisLabelEntry6.getIndex() == 0 || rightAxisLabelEntry6.getIndex() == iCoerceAtLeast || !set.contains(Integer.valueOf(rightAxisLabelEntry6.getIndex()))) {
                arrayList12.add(obj5);
            }
        }
        for (RightAxisLabelEntry rightAxisLabelEntry7 : arrayList12) {
            AndroidCanvas_androidKt.getNativeCanvas(drawScope5.getDrawContext().getCanvas()).drawText(rightAxisLabelEntry7.getText(), fM1887getWidthimpl2, rightAxisLabelEntry7.getBaseline(), paint2);
        }
        Paint paint6 = paint2;
        for (RightAuxiliaryLabelEntry rightAuxiliaryLabelEntry2 : arrayList7) {
            float f19 = fM1887getWidthimpl2;
            Paint.FontMetrics fontMetrics5 = fontMetrics4;
            float f20 = f17;
            E(paint6, fontMetrics5, drawScope5, f19, f20, rightAuxiliaryLabelEntry2.c(), rightAuxiliaryLabelEntry2.getBounds().getTop(), rightAuxiliaryLabelEntry2.getColorArgb());
            paint6 = paint2;
            drawScope5 = drawScope;
            fontMetrics4 = fontMetrics5;
            fM1887getWidthimpl2 = f19;
            f17 = f20;
        }
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(i2, 0);
        if (iCoerceAtLeast2 > 0 && iCoerceAtLeast2 >= 0) {
            int i14 = 0;
            while (true) {
                float left3 = rect.getLeft() + ((rect.getWidth() * i14) / iCoerceAtLeast2);
                long j6 = j5;
                PathEffect pathEffect2 = pathEffect;
                DrawScope.m2589drawLineNGM6Ib0$default(drawScope, j6, OffsetKt.Offset(left3, rect.getTop()), OffsetKt.Offset(left3, rect.getBottom()), 1.0f, 0, pathEffect2, 0.0f, null, 0, 464, null);
                drawScope2 = drawScope;
                i4 = 1;
                if (i14 == iCoerceAtLeast2) {
                    break;
                }
                i14++;
                pathEffect = pathEffect2;
                j5 = j6;
            }
        } else {
            drawScope2 = drawScope;
            i4 = 1;
        }
        float fM1884getHeightimpl = (Size.m1884getHeightimpl(drawScope2.mo2602getSizeNHjbRc()) - (drawScope2.mo305toPx0680j_4(f4) / 2.0f)) + (paint3.getTextSize() / f8);
        long jK = k(mutableState2) + j;
        long jCoerceAtLeast = RangesKt.coerceAtLeast(j2, 1L);
        long jLongValue = ((Number) pair3.getFirst()).longValue() + (RangesKt.coerceAtLeast(((k(mutableState2) - ((Number) pair3.getFirst()).longValue()) / jCoerceAtLeast) - 1, 0L) * jCoerceAtLeast) + j3;
        long j7 = jK + jCoerceAtLeast;
        Canvas nativeCanvas2 = AndroidCanvas_androidKt.getNativeCanvas(drawScope2.getDrawContext().getCanvas());
        int iSave = nativeCanvas2.save();
        try {
            float fMo305toPx0680j_42 = drawScope2.mo305toPx0680j_4(f5);
            nativeCanvas2.clipRect(rect.getLeft() - fMo305toPx0680j_42, 0.0f, rect.getRight() + fMo305toPx0680j_42, Size.m1884getHeightimpl(drawScope2.mo2602getSizeNHjbRc()));
            long j8 = jLongValue;
            while (j8 <= j7) {
                String str = (String) function1.invoke(Long.valueOf(j8));
                if (str.length() > 0) {
                    f12 = f7;
                    nativeCanvas2.drawText(str, N(rect, f12, mutableState2, j8), fM1884getHeightimpl, paint3);
                } else {
                    f12 = f7;
                }
                j8 += jCoerceAtLeast;
                f7 = f12;
            }
            float f21 = f7;
            nativeCanvas2.restoreToCount(iSave);
            Iterator it17 = list2.iterator();
            while (it17.hasNext()) {
                final Float f22 = f6;
                x(drawScope, f21, rect, jK, mutableState2, (ChartDrawableData) it17.next(), true, new Function1() { // from class: com.oplus.aiunit.vision.v43
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj6) {
                        return Float.valueOf(ChartComposeKt.H(rect, pair, f22, ((Float) obj6).floatValue()));
                    }
                });
            }
            final Float f23 = f6;
            Iterator it18 = list10.iterator();
            while (it18.hasNext()) {
                x(drawScope, f21, rect, jK, mutableState2, (ChartDrawableData) it18.next(), true, new Function1() { // from class: com.oplus.aiunit.vision.w43
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj6) {
                        return Float.valueOf(ChartComposeKt.I(rect, pair2, f18, ((Float) obj6).floatValue()));
                    }
                });
            }
            if (chartDrawableData != null) {
                f9 = f23;
                i5 = i4;
                f10 = 0.0f;
                i6 = 10;
                i7 = 0;
                y(drawScope, f21, rect, jK, mutableState2, chartDrawableData, false, new Function1() { // from class: com.oplus.aiunit.vision.x43
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj6) {
                        return Float.valueOf(ChartComposeKt.J(rect, pair, f23, ((Float) obj6).floatValue()));
                    }
                }, 64, null);
                Unit unit2 = Unit.INSTANCE;
            } else {
                f9 = f23;
                i5 = i4;
                f10 = 0.0f;
                i6 = 10;
                i7 = 0;
            }
            if (chartDrawableData2 != null) {
                mutableState3 = mutableState2;
                drawScope3 = drawScope;
                f11 = f21;
                y(drawScope3, f11, rect, jK, mutableState3, chartDrawableData2, false, new Function1() { // from class: com.oplus.aiunit.vision.y43
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj6) {
                        return Float.valueOf(ChartComposeKt.K(rect, pair2, f18, ((Float) obj6).floatValue()));
                    }
                }, 64, null);
                Unit unit3 = Unit.INSTANCE;
            } else {
                mutableState3 = mutableState2;
                drawScope3 = drawScope;
                f11 = f21;
            }
            int iIntValue = mutableState != null ? ((Number) mutableState.getValue()).intValue() : -1;
            if (iIntValue >= 0 && iIntValue < list3.size()) {
                Object obj6 = list3.get(iIntValue);
                Intrinsics.checkNotNullExpressionValue(obj6, "get(...)");
                long jLongValue2 = ((Number) obj6).longValue();
                if (chartDrawableData == null || (listD2 = chartDrawableData.d()) == null) {
                    y = null;
                    if (chartDrawableData2 != null || (listD = chartDrawableData2.d()) == null) {
                        y2 = null;
                        fN = N(rect, f11, mutableState3, jLongValue2);
                        float left4 = rect.getLeft();
                        if (fN <= rect.getRight() && left4 <= fN) {
                            list4 = (List) function3.invoke(Long.valueOf(jLongValue2), Float.valueOf(y == null ? y.floatValue() : f10), Float.valueOf(y2 == null ? y2.floatValue() : f10));
                            if (!list4.isEmpty()) {
                                float fMo305toPx0680j_43 = drawScope3.mo305toPx0680j_4(Dp.m4370constructorimpl(i6));
                                float fMo305toPx0680j_44 = drawScope3.mo305toPx0680j_4(Dp.m4370constructorimpl(6));
                                float f24 = 4;
                                float fMo305toPx0680j_45 = drawScope3.mo305toPx0680j_4(Dp.m4370constructorimpl(f24));
                                float fMo305toPx0680j_46 = drawScope3.mo305toPx0680j_4(Dp.m4370constructorimpl(8));
                                int i15 = i5;
                                Paint.FontMetrics fontMetrics6 = paint4.getFontMetrics();
                                float f25 = fontMetrics6.bottom - fontMetrics6.top;
                                int size2 = list4.size();
                                List list11 = list4;
                                Iterator it19 = list11.iterator();
                                if (!it19.hasNext()) {
                                    throw new NoSuchElementException();
                                }
                                float fMeasureText = paint4.measureText((String) it19.next());
                                while (it19.hasNext()) {
                                    fMeasureText = Math.max(fMeasureText, paint4.measureText((String) it19.next()));
                                    f24 = f24;
                                }
                                float f26 = f24;
                                float f27 = fMeasureText + (fMo305toPx0680j_43 * f16);
                                float f28 = (size2 * f25) + ((size2 - 1) * fMo305toPx0680j_45) + (fMo305toPx0680j_44 * f16);
                                float top = rect.getTop() - drawScope3.mo305toPx0680j_4(Dp.m4370constructorimpl(f26));
                                float f29 = top - f28;
                                Float f30 = y;
                                Float f31 = y2;
                                float fCoerceIn = RangesKt.coerceIn(fN - (f27 / 2.0f), rect.getLeft(), rect.getRight() - f27);
                                ArrayList arrayList13 = new ArrayList();
                                if (f30 != null) {
                                    arrayList13.add(Float.valueOf(O(rect, pair, f9, f30.floatValue())));
                                }
                                if (f31 != null) {
                                    arrayList13.add(Float.valueOf(P(rect, pair2, f18, f31.floatValue())));
                                }
                                Path Path = AndroidPath_androidKt.Path();
                                if (!arrayList13.isEmpty()) {
                                    arrayList13.add(Float.valueOf(top));
                                    CollectionsKt.sort(arrayList13);
                                    Path.moveTo(fN, ((Number) CollectionsKt.first((List) arrayList13)).floatValue());
                                    float fMax = Math.max(chartDrawableData != null ? drawScope3.mo305toPx0680j_4(Dp.m4370constructorimpl(chartDrawableData.getPointRadiusDp())) : 0.0f, chartDrawableData2 != null ? drawScope3.mo305toPx0680j_4(Dp.m4370constructorimpl(chartDrawableData2.getPointRadiusDp())) : 0.0f);
                                    int size3 = arrayList13.size();
                                    for (int i16 = i15; i16 < size3; i16++) {
                                        Path.lineTo(fN, ((Number) arrayList13.get(i16)).floatValue() - fMax);
                                        Path.moveTo(fN, ((Number) arrayList13.get(i16)).floatValue() + fMax);
                                    }
                                }
                                DrawScope.m2593drawPathLG529CI$default(drawScope3, Path, ColorKt.Color(i3), 0.0f, new Stroke(drawScope3.mo305toPx0680j_4(Dp.m4370constructorimpl(i15)), 0.0f, 0, 0, null, 30, null), null, 0, 52, null);
                                DrawScope.m2599drawRoundRectuAw5IA$default(drawScope, ColorKt.Color(4280756007L), OffsetKt.Offset(fCoerceIn, f29), androidx.compose.ui.geometry.SizeKt.Size(f27, f28), CornerRadiusKt.CornerRadius$default(fMo305toPx0680j_46, 0.0f, 2, null), null, 0.0f, null, 0, 240, null);
                                float f32 = fCoerceIn + fMo305toPx0680j_43;
                                float f33 = (f29 + fMo305toPx0680j_44) - fontMetrics6.top;
                                int i17 = i7;
                                for (Object obj7 : list11) {
                                    int i18 = i17 + 1;
                                    if (i17 < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    AndroidCanvas_androidKt.getNativeCanvas(drawScope.getDrawContext().getCanvas()).drawText((String) obj7, f32, f33, i17 == 0 ? paint4 : paint5);
                                    if (i17 < CollectionsKt.getLastIndex(list4)) {
                                        f33 += f25 + fMo305toPx0680j_45;
                                    }
                                    i17 = i18;
                                }
                            }
                        }
                    } else {
                        Iterator<T> it20 = listD.iterator();
                        while (true) {
                            if (!it20.hasNext()) {
                                next3 = null;
                                break;
                            }
                            next3 = it20.next();
                            if (((ChartXY) next3).getX() == jLongValue2) {
                                break;
                            }
                        }
                        ChartXY chartXY2 = (ChartXY) next3;
                        if (chartXY2 != null) {
                            y2 = chartXY2.getY();
                        }
                        fN = N(rect, f11, mutableState3, jLongValue2);
                        float left42 = rect.getLeft();
                        if (fN <= rect.getRight()) {
                            list4 = (List) function3.invoke(Long.valueOf(jLongValue2), Float.valueOf(y == null ? y.floatValue() : f10), Float.valueOf(y2 == null ? y2.floatValue() : f10));
                            if (!list4.isEmpty()) {
                            }
                        }
                    }
                } else {
                    Iterator<T> it21 = listD2.iterator();
                    while (true) {
                        if (!it21.hasNext()) {
                            obj = null;
                            break;
                        }
                        Object next8 = it21.next();
                        if (((ChartXY) next8).getX() == jLongValue2) {
                            obj = next8;
                            break;
                        }
                    }
                    ChartXY chartXY3 = (ChartXY) obj;
                    if (chartXY3 != null) {
                        y = chartXY3.getY();
                    }
                    if (chartDrawableData2 != null) {
                        y2 = null;
                        fN = N(rect, f11, mutableState3, jLongValue2);
                        float left422 = rect.getLeft();
                        if (fN <= rect.getRight()) {
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        } catch (Throwable th) {
            nativeCanvas2.restoreToCount(iSave);
            throw th;
        }
    }

    public static final float w(Rect rect, float f, float f2) {
        float bottom = rect.getBottom() - f2;
        float top = rect.getTop();
        float top2 = rect.getTop();
        return bottom > top ? RangesKt.coerceIn(f, top2, bottom) : top2;
    }

    public static final void x(DrawScope drawScope, float f, Rect rect, long j, MutableState<Long> mutableState, ChartDrawableData chartDrawableData, boolean z, Function1<? super Float, Float> function1) {
        int i;
        int i2;
        PathEffect pathEffectDashPathEffect;
        long j2;
        float f2;
        int i3;
        long j3;
        ArrayList arrayList;
        long jColor = ColorKt.Color((int) chartDrawableData.getLineColor());
        float fMo305toPx0680j_4 = drawScope.mo305toPx0680j_4(Dp.m4370constructorimpl(chartDrawableData.getLineWidthDp()));
        float fMo305toPx0680j_42 = drawScope.mo305toPx0680j_4(Dp.m4370constructorimpl(chartDrawableData.getPointRadiusDp()));
        float fMo305toPx0680j_43 = drawScope.mo305toPx0680j_4(Dp.m4370constructorimpl(chartDrawableData.getPointBorderWidthDp()));
        int pointBorderColor = (int) (chartDrawableData.getPointBorderColor() >>> 24);
        long j4 = f > 0.0f ? ((long) (fMo305toPx0680j_42 / f)) + 1 : 0L;
        Pair<Float, Float> pairC = chartDrawableData.c();
        if (pairC != null) {
            i = 0;
            i2 = 1;
            pathEffectDashPathEffect = PathEffect.INSTANCE.dashPathEffect(new float[]{drawScope.mo305toPx0680j_4(Dp.m4370constructorimpl(pairC.component1().floatValue())), drawScope.mo305toPx0680j_4(Dp.m4370constructorimpl(pairC.component2().floatValue()))}, 0.0f);
        } else {
            i = 0;
            i2 = 1;
            pathEffectDashPathEffect = null;
        }
        Stroke stroke = new Stroke(fMo305toPx0680j_4, 0.0f, StrokeCap.INSTANCE.m2411getRoundKaPHkGw(), StrokeJoin.INSTANCE.m2422getRoundLxFBmk8(), pathEffectDashPathEffect, 2, null);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ChartXY chartXY = null;
        Float f3 = null;
        for (ChartXY chartXY2 : chartDrawableData.d()) {
            long j5 = jColor;
            Float y = chartXY2.getY();
            if (y != null) {
                int i4 = (z || chartDrawableData.getLineBreakInterval() <= 0 || chartXY == null || chartXY2.getX() - chartXY.getX() <= chartDrawableData.getLineBreakInterval()) ? i : i2;
                if (i4 != 0) {
                    z(arrayList2, arrayList3);
                    arrayList3 = new ArrayList();
                }
                if (chartXY == null || f3 == null || i4 != 0) {
                    f2 = fMo305toPx0680j_42;
                    i3 = pointBorderColor;
                    j3 = j4;
                    arrayList = arrayList3;
                    if (B(j3, j, mutableState, chartXY2.getX())) {
                        arrayList.add(Offset.m1807boximpl(OffsetKt.Offset(N(rect, f, mutableState, chartXY2.getX()), function1.invoke(y).floatValue())));
                    }
                } else {
                    f2 = fMo305toPx0680j_42;
                    i3 = pointBorderColor;
                    if (D(j, mutableState, chartXY, chartXY2)) {
                        if (arrayList3.isEmpty()) {
                            arrayList3.add(Offset.m1807boximpl(OffsetKt.Offset(N(rect, f, mutableState, chartXY.getX()), function1.invoke(f3).floatValue())));
                        }
                        arrayList3.add(Offset.m1807boximpl(OffsetKt.Offset(N(rect, f, mutableState, chartXY2.getX()), function1.invoke(y).floatValue())));
                        arrayList = arrayList3;
                        j3 = j4;
                    } else {
                        z(arrayList2, arrayList3);
                        arrayList3 = new ArrayList();
                        j3 = j4;
                        chartXY = chartXY2;
                        j4 = j3;
                        f3 = y;
                        fMo305toPx0680j_42 = f2;
                        jColor = j5;
                        pointBorderColor = i3;
                    }
                }
                arrayList3 = arrayList;
                chartXY = chartXY2;
                j4 = j3;
                f3 = y;
                fMo305toPx0680j_42 = f2;
                jColor = j5;
                pointBorderColor = i3;
            } else {
                jColor = j5;
            }
        }
        int i5 = pointBorderColor;
        long j6 = jColor;
        float f4 = fMo305toPx0680j_42;
        long j7 = j4;
        z(arrayList2, arrayList3);
        Path Path = AndroidPath_androidKt.Path();
        Path Path2 = AndroidPath_androidKt.Path();
        Iterator<ChartXY> it = chartDrawableData.d().iterator();
        while (it.hasNext()) {
            ChartXY next = it.next();
            Float y2 = next.getY();
            if (y2 != null) {
                Iterator<ChartXY> it2 = it;
                if (B(j7, j, mutableState, next.getX())) {
                    float fN = N(rect, f, mutableState, next.getX());
                    if (A(f4, rect, fN)) {
                        float fFloatValue = function1.invoke(y2).floatValue();
                        float f5 = fN - f4;
                        float f6 = fFloatValue - f4;
                        float f7 = fN + f4;
                        float f8 = fFloatValue + f4;
                        Path.addOval(new Rect(f5, f6, f7, f8));
                        Path2.addOval(new Rect(f5 + fMo305toPx0680j_43, f6 + fMo305toPx0680j_43, f7 - fMo305toPx0680j_43, f8 - fMo305toPx0680j_43));
                    }
                }
                it = it2;
            }
        }
        float left = rect.getLeft();
        float top = rect.getTop();
        float right = rect.getRight();
        float bottom = rect.getBottom();
        int iM2048getIntersectrtfAjoo = ClipOp.INSTANCE.m2048getIntersectrtfAjoo();
        DrawContext drawContext = drawScope.getDrawContext();
        long jMo2527getSizeNHjbRc = drawContext.mo2527getSizeNHjbRc();
        drawContext.getCanvas().save();
        drawContext.getTransform().mo2530clipRectN_I0leg(left, top, right, bottom, iM2048getIntersectrtfAjoo);
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            List list = (List) it3.next();
            if (list.size() >= 2) {
                Path Path3 = AndroidPath_androidKt.Path();
                int size = list.size();
                int i6 = i;
                int i7 = i6;
                int i8 = i2;
                while (i8 < size) {
                    int i9 = size;
                    long packedValue = ((Offset) list.get(i8 - 1)).getPackedValue();
                    long j8 = jMo2527getSizeNHjbRc;
                    long packedValue2 = ((Offset) list.get(i8)).getPackedValue();
                    if (C(rect, packedValue, packedValue2)) {
                        if (i7 == 0) {
                            Path3.moveTo(Offset.m1818getXimpl(packedValue), Offset.m1819getYimpl(packedValue));
                        }
                        if (chartDrawableData.getUseBezierCurve()) {
                            float fM1818getXimpl = Offset.m1818getXimpl(packedValue) + ((Offset.m1818getXimpl(packedValue2) - Offset.m1818getXimpl(packedValue)) / 2.0f);
                            Path3.cubicTo(fM1818getXimpl, Offset.m1819getYimpl(packedValue), fM1818getXimpl, Offset.m1819getYimpl(packedValue2), Offset.m1818getXimpl(packedValue2), Offset.m1819getYimpl(packedValue2));
                        } else {
                            Path3.lineTo(Offset.m1818getXimpl(packedValue2), Offset.m1819getYimpl(packedValue2));
                        }
                        i6 = i2;
                        i7 = i6;
                    } else {
                        i7 = i;
                    }
                    i8++;
                    size = i9;
                    jMo2527getSizeNHjbRc = j8;
                }
                long j9 = jMo2527getSizeNHjbRc;
                if (i6 != 0) {
                    int iM2047getDifferencertfAjoo = ClipOp.INSTANCE.m2047getDifferencertfAjoo();
                    DrawContext drawContext2 = drawScope.getDrawContext();
                    long jMo2527getSizeNHjbRc2 = drawContext2.mo2527getSizeNHjbRc();
                    drawContext2.getCanvas().save();
                    drawContext2.getTransform().mo2529clipPathmtrdDE(Path, iM2047getDifferencertfAjoo);
                    j2 = j9;
                    DrawScope.m2593drawPathLG529CI$default(drawScope, Path3, j6, 0.0f, stroke, null, 0, 52, null);
                    drawContext2.getCanvas().restore();
                    drawContext2.mo2528setSizeuvyYCjk(jMo2527getSizeNHjbRc2);
                    it3 = it3;
                    Path = Path;
                } else {
                    j2 = j9;
                }
                jMo2527getSizeNHjbRc = j2;
            } else {
                long j10 = jMo2527getSizeNHjbRc;
                Iterator it4 = it3;
                Path path = Path;
                int i10 = i2;
                if (list.size() == i10) {
                    int i11 = i;
                    if (A(f4, rect, Offset.m1818getXimpl(((Offset) list.get(i11)).getPackedValue()))) {
                        float f9 = fMo305toPx0680j_4;
                        DrawScope.m2584drawCircleVaOC9Bg$default(drawScope, j6, f9, ((Offset) list.get(i11)).getPackedValue(), 0.0f, null, null, 0, 120, null);
                        drawContext = drawContext;
                        i2 = i10;
                        i = i11;
                        f4 = f4;
                        jMo2527getSizeNHjbRc = j10;
                        it3 = it4;
                        Path = path;
                        fMo305toPx0680j_4 = f9;
                    } else {
                        i2 = i10;
                        i = i11;
                        jMo2527getSizeNHjbRc = j10;
                        it3 = it4;
                        Path = path;
                    }
                } else {
                    Path = path;
                    i2 = i10;
                    jMo2527getSizeNHjbRc = j10;
                    it3 = it4;
                }
            }
        }
        long j11 = jMo2527getSizeNHjbRc;
        DrawContext drawContext3 = drawContext;
        Path path2 = Path;
        if (i5 > 0) {
            DrawScope.m2593drawPathLG529CI$default(drawScope, path2, ColorKt.Color((int) chartDrawableData.getPointBorderColor()), 0.0f, null, null, 0, 60, null);
        }
        if (!Path2.isEmpty()) {
            DrawScope.m2593drawPathLG529CI$default(drawScope, Path2, j6, 0.0f, null, null, 0, 60, null);
        }
        drawContext3.getCanvas().restore();
        drawContext3.mo2528setSizeuvyYCjk(j11);
    }

    public static /* synthetic */ void y(DrawScope drawScope, float f, Rect rect, long j, MutableState mutableState, ChartDrawableData chartDrawableData, boolean z, Function1 function1, int i, Object obj) {
        x(drawScope, f, rect, j, mutableState, chartDrawableData, (i & 64) != 0 ? false : z, function1);
    }

    public static final void z(List<List<Offset>> list, List<Offset> list2) {
        if (list2.isEmpty()) {
            return;
        }
        list.add(list2);
    }
}
