package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.view.ViewGroup;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.RotateKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.AndroidTypeface_androidKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.extractor.WavUtil;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.heytap.databaseengine.model.AssessmentRecord;
import com.heytap.databaseengine.model.ECGRecord;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.cardiovascular.model.BloodPressureInfo;
import com.heytap.health.cardiovascular.model.CardioHistoryInfo;
import com.heytap.health.cardiovascular.model.EcgHistoryInfo;
import com.heytap.health.cardiovascular.model.TimeToFloatValueInfo;
import com.heytap.health.cardiovascular.model.TimeToIntValueInfo;
import com.heytap.health.cardiovascular.model.TimeToIntValueInfoWithBaseLine;
import com.heytap.health.cardiovascular.model.VascularAgeInfo;
import com.heytap.health.cardiovascular.ui.quicklycheckdetailv2.QuickCheckupV2ChartComposeKt;
import com.heytap.health.cardiovascular.util.CardiovascularUtil;
import com.heytap.health.cardiovascular.util.QuicklyCheckupV2DateUtil;
import com.heytap.health.core.widget.charts.EcgLineChart;
import com.heytap.health.health.HealthService;
import com.heytap.health.operation.operation.OperationWebViewActivity;
import com.heytap.sporthealth.blib.compose.scope.BorderSide;
import com.heytap.wearable.support.watchface.common.utils.SysFontMode;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.mdf;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\u001a=\u0010\n\u001a\u00020\t2\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001aa\u0010\u0016\u001a\u00020\t*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2.\u0010\u0013\u001a*\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00110\u000fj\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u0011`\u00122\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001aK\u0010\u0019\u001a\u00020\t22\u0010\u0013\u001a.\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u0011\u0018\u00010\u000fj\u0016\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u0011\u0018\u0001`\u00122\u0006\u0010\u0018\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0017\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0017\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u001d\u0010\u001c\u001a\u0017\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u001e\u0010\u001c\u001a'\u0010 \u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b \u0010!\u001a\u0017\u0010\"\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\"\u0010\u001c\u001a\u0017\u0010#\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b#\u0010\u001c¨\u0006$"}, d2 = {"Lkotlin/Function0;", "Lcom/heytap/databaseengine/model/ECGRecord;", "ecgDataProvider", "Lcom/heytap/databaseengine/model/AssessmentRecord;", "data", "", "canClick", "Landroidx/compose/runtime/MutableState;", "expendState", "", "P", "(Lkotlin/jvm/functions/Function0;Lcom/heytap/databaseengine/model/AssessmentRecord;ZLandroidx/compose/runtime/MutableState;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/foundation/layout/ColumnScope;", "", DBHealthReviewPlan.TITLE, "Ljava/util/LinkedHashMap;", "", "", "Lkotlin/collections/LinkedHashMap;", "historyMap", "", "endTime", "a0", "(Landroidx/compose/foundation/layout/ColumnScope;Ljava/lang/String;Ljava/util/LinkedHashMap;JLandroidx/compose/runtime/MutableState;Landroidx/compose/runtime/Composer;I)V", "lastTime", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(Ljava/util/LinkedHashMap;JLandroidx/compose/runtime/Composer;I)V", "d0", "(Lcom/heytap/databaseengine/model/AssessmentRecord;Landroidx/compose/runtime/Composer;I)V", "g0", "J", "isSellMode", "r0", "(Lcom/heytap/databaseengine/model/AssessmentRecord;ZZLandroidx/compose/runtime/Composer;I)V", "o0", "N", "cardiovascular_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQuicklyCheckupV2CardioCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuicklyCheckupV2CardioCompose.kt\ncom/heytap/health/cardiovascular/ui/quicklycheckdetailv2/QuicklyCheckupV2CardioComposeKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 11 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 12 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 13 QuicklyCheckupV2DateUtil.kt\ncom/heytap/health/cardiovascular/util/QuicklyCheckupV2DateUtil$Companion\n+ 14 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 15 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,1285:1\n1225#2,6:1286\n1225#2,6:1328\n1225#2,6:1334\n1225#2,6:1506\n1225#2,6:1549\n1225#2,6:1661\n1225#2,6:1715\n1225#2,6:1730\n1225#2,6:1736\n1225#2,6:1973\n1225#2,6:1979\n1225#2,6:1985\n1225#2,6:1991\n1225#2,6:2041\n1225#2,6:2097\n1225#2,6:2103\n1225#2,6:2109\n1225#2,6:2115\n1225#2,6:2121\n154#3:1292\n154#3:1375\n154#3:1387\n154#3:1430\n154#3:1431\n154#3:1432\n154#3:1470\n154#3:1548\n154#3:1604\n154#3:1605\n154#3:1727\n154#3:1729\n154#3:1742\n154#3:1800\n164#3:1862\n164#3:1863\n164#3:1864\n154#3:1865\n154#3:1866\n154#3:1867\n154#3:1868\n164#3:1869\n154#3:1870\n154#3:1871\n154#3:1908\n154#3:1914\n154#3:1915\n154#3:1952\n154#3:1958\n154#3:1959\n154#3:1971\n154#3:1972\n154#3:1997\n154#3:2034\n154#3:2040\n154#3:2047\n154#3:2091\n154#3:2092\n154#3:2095\n154#3:2096\n154#3:2127\n154#3:2170\n87#4,6:1293\n93#4:1327\n87#4,6:1340\n93#4:1374\n97#4:1380\n97#4:1385\n87#4,6:1388\n93#4:1422\n97#4:1428\n87#4,6:1512\n93#4:1546\n97#4:1560\n87#4,6:1567\n93#4:1601\n97#4:1611\n87#4,6:1801\n93#4:1835\n97#4:1840\n86#4,7:1872\n93#4:1907\n97#4:1913\n86#4,7:1916\n93#4:1951\n97#4:1957\n86#4,7:1998\n93#4:2033\n97#4:2039\n86#4,7:2050\n93#4:2085\n97#4:2090\n87#4,6:2128\n93#4:2162\n97#4:2169\n78#5,11:1299\n78#5,11:1346\n91#5:1379\n91#5:1384\n78#5,11:1394\n91#5:1427\n78#5,11:1439\n78#5,11:1477\n78#5,11:1518\n91#5:1559\n91#5:1564\n78#5,11:1573\n91#5:1610\n91#5:1615\n78#5,11:1807\n91#5:1839\n78#5,11:1879\n91#5:1912\n78#5,11:1923\n91#5:1956\n78#5,11:2005\n91#5:2038\n78#5,11:2057\n91#5:2089\n78#5,11:2134\n91#5:2168\n456#6,8:1310\n464#6,3:1324\n456#6,8:1357\n464#6,3:1371\n467#6,3:1376\n467#6,3:1381\n456#6,8:1405\n464#6,3:1419\n467#6,3:1424\n456#6,8:1450\n464#6,3:1464\n456#6,8:1488\n464#6,3:1502\n456#6,8:1529\n464#6,3:1543\n467#6,3:1556\n467#6,3:1561\n456#6,8:1584\n464#6,3:1598\n467#6,3:1607\n467#6,3:1612\n456#6,8:1818\n464#6,3:1832\n467#6,3:1836\n456#6,8:1890\n464#6,3:1904\n467#6,3:1909\n456#6,8:1934\n464#6,3:1948\n467#6,3:1953\n456#6,8:2016\n464#6,3:2030\n467#6,3:2035\n456#6,8:2068\n464#6,3:2082\n467#6,3:2086\n456#6,8:2145\n464#6,3:2159\n467#6,3:2165\n3737#7,6:1318\n3737#7,6:1365\n3737#7,6:1413\n3737#7,6:1458\n3737#7,6:1496\n3737#7,6:1537\n3737#7,6:1592\n3737#7,6:1826\n3737#7,6:1898\n3737#7,6:1942\n3737#7,6:2024\n3737#7,6:2076\n3737#7,6:2153\n216#8:1386\n217#8:1429\n188#8,2:1856\n190#8:1861\n1#9:1423\n74#10,6:1433\n80#10:1467\n84#10:1616\n1878#11,2:1468\n1869#11:1547\n1870#11:1555\n1880#11:1566\n1878#11,2:1602\n1880#11:1606\n1208#11,2:1617\n1236#11,4:1619\n1252#11,2:1635\n1255#11:1643\n1788#11,4:1667\n1208#11,2:1671\n1236#11,4:1673\n1252#11,2:1689\n1255#11:1697\n774#11:1721\n865#11,2:1722\n1761#11,3:1724\n774#11:1743\n865#11:1744\n1761#11,3:1745\n866#11:1748\n1252#11,2:1749\n1208#11,2:1751\n1236#11,4:1753\n1252#11,2:1769\n1255#11:1777\n1563#11:1795\n1634#11,3:1796\n1255#11:1799\n1761#11,3:1849\n1761#11,3:1858\n1252#11,4:1960\n1563#11:1964\n1634#11,3:1965\n774#11:1968\n865#11,2:1969\n1869#11,2:2048\n1869#11,2:2093\n1869#11,2:2163\n68#12,6:1471\n74#12:1505\n78#12:1565\n183#13,10:1623\n193#13,6:1637\n200#13,17:1644\n183#13,10:1677\n193#13,6:1691\n200#13,17:1698\n183#13,10:1757\n193#13,6:1771\n200#13,17:1778\n478#14:1633\n424#14:1634\n478#14:1687\n424#14:1688\n478#14:1767\n424#14:1768\n521#14,6:1841\n521#14,2:1847\n523#14,4:1852\n77#15:1728\n*S KotlinDebug\n*F\n+ 1 QuicklyCheckupV2CardioCompose.kt\ncom/heytap/health/cardiovascular/ui/quicklycheckdetailv2/QuicklyCheckupV2CardioComposeKt\n*L\n125#1:1286,6\n274#1:1328,6\n276#1:1334,6\n352#1:1506,6\n378#1:1549,6\n543#1:1661,6\n759#1:1715,6\n152#1:1730,6\n159#1:1736,6\n624#1:1973,6\n631#1:1979,6\n632#1:1985,6\n633#1:1991,6\n720#1:2041,6\n831#1:2097,6\n837#1:2103,6\n838#1:2109,6\n842#1:2115,6\n885#1:2121,6\n263#1:1292\n289#1:1375\n304#1:1387\n338#1:1430\n339#1:1431\n340#1:1432\n349#1:1470\n378#1:1548\n430#1:1604\n431#1:1605\n146#1:1727\n149#1:1729\n189#1:1742\n223#1:1800\n355#1:1862\n361#1:1863\n368#1:1864\n369#1:1865\n370#1:1866\n379#1:1867\n380#1:1868\n396#1:1869\n397#1:1870\n398#1:1871\n467#1:1908\n480#1:1914\n506#1:1915\n588#1:1952\n596#1:1958\n603#1:1959\n621#1:1971\n622#1:1972\n663#1:1997\n691#1:2034\n705#1:2040\n722#1:2047\n804#1:2091\n815#1:2092\n828#1:2095\n829#1:2096\n887#1:2127\n956#1:2170\n263#1:1293,6\n263#1:1327\n271#1:1340,6\n271#1:1374\n271#1:1380\n263#1:1385\n302#1:1388,6\n302#1:1422\n302#1:1428\n374#1:1512,6\n374#1:1546\n374#1:1560\n416#1:1567,6\n416#1:1601\n416#1:1611\n223#1:1801,6\n223#1:1835\n223#1:1840\n455#1:1872,7\n455#1:1907\n455#1:1913\n576#1:1916,7\n576#1:1951\n576#1:1957\n679#1:1998,7\n679#1:2033\n679#1:2039\n792#1:2050,7\n792#1:2085\n792#1:2090\n890#1:2128,6\n890#1:2162\n890#1:2169\n263#1:1299,11\n271#1:1346,11\n271#1:1379\n263#1:1384\n302#1:1394,11\n302#1:1427\n336#1:1439,11\n347#1:1477,11\n374#1:1518,11\n374#1:1559\n347#1:1564\n416#1:1573,11\n416#1:1610\n336#1:1615\n223#1:1807,11\n223#1:1839\n455#1:1879,11\n455#1:1912\n576#1:1923,11\n576#1:1956\n679#1:2005,11\n679#1:2038\n792#1:2057,11\n792#1:2089\n890#1:2134,11\n890#1:2168\n263#1:1310,8\n263#1:1324,3\n271#1:1357,8\n271#1:1371,3\n271#1:1376,3\n263#1:1381,3\n302#1:1405,8\n302#1:1419,3\n302#1:1424,3\n336#1:1450,8\n336#1:1464,3\n347#1:1488,8\n347#1:1502,3\n374#1:1529,8\n374#1:1543,3\n374#1:1556,3\n347#1:1561,3\n416#1:1584,8\n416#1:1598,3\n416#1:1607,3\n336#1:1612,3\n223#1:1818,8\n223#1:1832,3\n223#1:1836,3\n455#1:1890,8\n455#1:1904,3\n455#1:1909,3\n576#1:1934,8\n576#1:1948,3\n576#1:1953,3\n679#1:2016,8\n679#1:2030,3\n679#1:2035,3\n792#1:2068,8\n792#1:2082,3\n792#1:2086,3\n890#1:2145,8\n890#1:2159,3\n890#1:2165,3\n263#1:1318,6\n271#1:1365,6\n302#1:1413,6\n336#1:1458,6\n347#1:1496,6\n374#1:1537,6\n416#1:1592,6\n223#1:1826,6\n455#1:1898,6\n576#1:1942,6\n679#1:2024,6\n792#1:2076,6\n890#1:2153,6\n300#1:1386\n300#1:1429\n249#1:1856,2\n249#1:1861\n336#1:1433,6\n336#1:1467\n336#1:1616\n342#1:1468,2\n375#1:1547\n375#1:1555\n342#1:1566\n423#1:1602,2\n423#1:1606\n531#1:1617,2\n531#1:1619,4\n530#1:1635,2\n530#1:1643\n553#1:1667,4\n748#1:1671,2\n748#1:1673,4\n747#1:1689,2\n747#1:1697\n766#1:1721\n766#1:1722,2\n766#1:1724,3\n195#1:1743\n195#1:1744\n195#1:1745,3\n195#1:1748\n199#1:1749,2\n204#1:1751,2\n204#1:1753,4\n203#1:1769,2\n203#1:1777\n210#1:1795\n210#1:1796,3\n199#1:1799\n241#1:1849,3\n249#1:1858,3\n606#1:1960,4\n611#1:1964\n611#1:1965,3\n611#1:1968\n611#1:1969,2\n848#1:2048,2\n818#1:2093,2\n895#1:2163,2\n347#1:1471,6\n347#1:1505\n347#1:1565\n530#1:1623,10\n530#1:1637,6\n530#1:1644,17\n747#1:1677,10\n747#1:1691,6\n747#1:1698,17\n203#1:1757,10\n203#1:1771,6\n203#1:1778,17\n530#1:1633\n530#1:1634\n747#1:1687\n747#1:1688\n203#1:1767\n203#1:1768\n238#1:1841,6\n241#1:1847,2\n241#1:1852,4\n149#1:1728\n*E\n"})
/* loaded from: classes8.dex */
public final class ohf {
    public static final boolean A0(float f, float f2) {
        return f2 != f && f2 >= 8.5f;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void J(@NotNull final AssessmentRecord data, @Nullable Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(data, "data");
        Composer composerStartRestartGroup = composer.startRestartGroup(607189472);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(data) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(607189472, i2, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetailv2.BloodOxygenCardV2 (QuicklyCheckupV2CardioCompose.kt:671)");
            }
            final Integer spo2 = data.getSpo2();
            final Boolean boolA = mdf.a.b.a(data);
            ijf.g(com.heytap.health.cardiovascular.R$string.health_cardiovascular_blood_oxygen_title, null, null, ComposableLambdaKt.rememberComposableLambda(2068550341, true, new Function3() { // from class: com.oplus.aiunit.vision.lhf
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return ohf.K(boolA, spo2, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.mhf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ohf.M(data, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit K(Boolean bool, Integer num, ColumnScope CommonCard, Composer composer, int i) {
        String strH;
        Modifier.Companion companion;
        Boolean bool2;
        int i2;
        Intrinsics.checkNotNullParameter(CommonCard, "$this$CommonCard");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2068550341, i, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetailv2.BloodOxygenCardV2.<anonymous> (QuicklyCheckupV2CardioCompose.kt:678)");
            }
            composer.startReplaceableGroup(693286680);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion2);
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
            if (bool != null) {
                strH = c3d.h(num != null ? num.intValue() : 0);
            } else {
                strH = "--";
            }
            Boolean bool3 = Boolean.TRUE;
            TextKt.m1514Text4IGK_g(strH, rowScopeInstance.alignByBaseline(companion2), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, ijf.m(Intrinsics.areEqual(bool, bool3), composer, 0), composer, 0, 0, 65532);
            Composer composer2 = composer;
            if (bool != null) {
                composer2.startReplaceGroup(-1228531091);
                companion = companion2;
                i2 = 0;
                bool2 = bool3;
                TextKt.m1514Text4IGK_g("%", PaddingKt.m558paddingqDBjuR0$default(rowScopeInstance.alignByBaseline(companion2), Dp.m4370constructorimpl(4), 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.g(Intrinsics.areEqual(bool, bool3), composer2, 0), composer, 6, 0, 65532);
                composer2 = composer;
            } else {
                companion = companion2;
                bool2 = bool3;
                i2 = 0;
                composer2.startReplaceGroup(-1257615167);
            }
            composer2.endReplaceGroup();
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            Composer composer3 = composer2;
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(bool != null ? com.heytap.health.cardiovascular.R$string.health_cardiovascular_blood_oxgen_hint : com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_vascular_compare_same_age_no_data, composer2, i2), PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, ijf.l(composer2, i2), composer3, 48, 0, 65532);
            if (bool != null) {
                composer3.startReplaceGroup(-6504026);
                Intrinsics.checkNotNull(num);
                float fIntValue = ((num.intValue() - 70) * 1.0f) / 30;
                List listListOf = CollectionsKt.listOf((Object[]) new Integer[]{70, 90, 100});
                Boolean bool4 = bool2;
                List listListOf2 = CollectionsKt.listOf((Object[]) new Boolean[]{bool4, bool4, bool4});
                List listListOf3 = CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4294055776L)), Color.m2049boximpl(ColorKt.Color(4292993505L))});
                List listListOf4 = CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(0.67f), Float.valueOf(0.33f)});
                Object objRememberedValue = composer3.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.tgf
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ohf.L(((Integer) obj).intValue());
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue);
                }
                QuickCheckupV2ChartComposeKt.i(PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(20), 0.0f, 0.0f, 13, null), new MultiProgressBarBean(fIntValue, 2, listListOf, listListOf2, listListOf3, listListOf4, (Function1) objRememberedValue), composer3, 6);
            } else {
                composer3.startReplaceGroup(-36329219);
            }
            composer3.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final String L(int i) {
        return i + "%";
    }

    public static final Unit M(AssessmentRecord assessmentRecord, int i, Composer composer, int i2) {
        J(assessmentRecord, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @Composable
    public static final void N(@NotNull final AssessmentRecord data, @Nullable Composer composer, final int i) {
        Intrinsics.checkNotNullParameter(data, "data");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1746368613);
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(data) ? 4 : 2) | i : i;
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1746368613, i2, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetailv2.BloodPressureCardV2 (QuicklyCheckupV2CardioCompose.kt:965)");
            }
            BloodPressureInfo bloodPressureInfo = (BloodPressureInfo) com.heytap.health.cardiovascular.util.b.INSTANCE.u(data.getBloodPressureInfo(), BloodPressureInfo.class);
            mdf.b.b.a(data);
            CollectionsKt.contains(SetsKt.setOf((Object[]) new Integer[]{3, 4}), bloodPressureInfo != null ? Integer.valueOf(bloodPressureInfo.getBloodPressureType()) : null);
            if (bloodPressureInfo != null) {
                int iMin = Math.min(bloodPressureInfo.getFocusStartOffsetTime().size(), bloodPressureInfo.getFocusEndOffsetTime().size());
                ArrayList arrayList = new ArrayList(iMin);
                for (int i3 = 0; i3 < iMin; i3++) {
                    arrayList.add(TuplesKt.to(Integer.valueOf(bloodPressureInfo.getFocusStartOffsetTime().get(i3).intValue()), Integer.valueOf(bloodPressureInfo.getFocusEndOffsetTime().get(i3).intValue())));
                }
            } else {
                CollectionsKt.emptyList();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.nhf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ohf.O(data, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit O(AssessmentRecord assessmentRecord, int i, Composer composer, int i2) {
        N(assessmentRecord, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void P(@NotNull final Function0<? extends ECGRecord> ecgDataProvider, @NotNull final AssessmentRecord data, final boolean z, @NotNull final MutableState<Boolean> expendState, @Nullable Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(ecgDataProvider, "ecgDataProvider");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(expendState, "expendState");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1112846832);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(ecgDataProvider) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(data) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
            i2 |= composerStartRestartGroup.changed(expendState) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1112846832, i2, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetailv2.EcgCardV2 (QuicklyCheckupV2CardioCompose.kt:104)");
            }
            final Integer ecgDiagnosisResults = data.getEcgDiagnosisResults();
            final int iA = oy2.a.a(ecgDiagnosisResults);
            final int i3 = (ecgDiagnosisResults != null && ecgDiagnosisResults.intValue() == 0) ? com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_ecg_normal_hint : (ecgDiagnosisResults != null && ecgDiagnosisResults.intValue() == 1) ? com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_ecg_hint1 : (ecgDiagnosisResults != null && ecgDiagnosisResults.intValue() == 2) ? com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_ecg_hint2 : (ecgDiagnosisResults != null && ecgDiagnosisResults.intValue() == 3) ? com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_ecg_hint3 : ((ecgDiagnosisResults != null && ecgDiagnosisResults.intValue() == 4) || (ecgDiagnosisResults != null && ecgDiagnosisResults.intValue() == 5) || ((ecgDiagnosisResults != null && ecgDiagnosisResults.intValue() == 6) || (ecgDiagnosisResults != null && ecgDiagnosisResults.intValue() == 7))) ? com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_ecg_hint4 : (ecgDiagnosisResults != null && ecgDiagnosisResults.intValue() == 8) ? com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_ecg_hint8 : com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_ecg_no_data;
            final Boolean boolA = mdf.d.b.a(data);
            final boolean zR = com.heytap.health.cardiovascular.util.b.INSTANCE.r(data);
            final ECGRecord eCGRecordInvoke = ecgDataProvider.invoke();
            boolean zA = er6.a.a(z, CardiovascularUtil.a.d(), eCGRecordInvoke != null ? eCGRecordInvoke.getClientDataId() : null, zR);
            boolean zChanged = ((i2 & 14) == 4) | ((i2 & 896) == 256) | composerStartRestartGroup.changed(zR);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.ihf
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ohf.Q(ecgDataProvider, z, zR);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            int i4 = com.heytap.health.cardiovascular.R$string.health_cardiovascular_ecg_title;
            Function0 function02 = zA ? function0 : null;
            composer2 = composerStartRestartGroup;
            ijf.g(i4, null, function02, ComposableLambdaKt.rememberComposableLambda(1670022027, true, new Function3() { // from class: com.oplus.aiunit.vision.jhf
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return ohf.R(iA, boolA, eCGRecordInvoke, zR, i3, data, ecgDiagnosisResults, expendState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composer2, ConfigPackage.FRAME_SIZE_4, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.khf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ohf.U(ecgDataProvider, data, z, expendState, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit Q(Function0 function0, boolean z, boolean z2) {
        ECGRecord eCGRecord = (ECGRecord) function0.invoke();
        String clientDataId = eCGRecord != null ? eCGRecord.getClientDataId() : null;
        if (!er6.a.a(z, CardiovascularUtil.a.d(), clientDataId, z2)) {
            return Unit.INSTANCE;
        }
        Intent intent = new Intent(jf8.a(), (Class<?>) OperationWebViewActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("jumpUrl", "ecg/index.html?page=EcgRecord&id=" + clientDataId);
        jf8.a().startActivity(intent);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit R(int i, Boolean bool, final ECGRecord eCGRecord, final boolean z, int i2, AssessmentRecord assessmentRecord, Integer num, MutableState mutableState, ColumnScope CommonCard, Composer composer, int i3) {
        ArrayList<EcgHistoryInfo> arrayList;
        LinkedHashMap linkedHashMap;
        int i4;
        LinkedHashMap linkedHashMap2;
        List list;
        long j;
        LocalDate localDateO;
        List listReversed;
        LocalDate localDate;
        List<EcgHistoryInfo> ecgAbnormalHistoryList;
        Intrinsics.checkNotNullParameter(CommonCard, "$this$CommonCard");
        int i5 = (i3 & 6) == 0 ? i3 | (composer.changed(CommonCard) ? 4 : 2) : i3;
        if ((i5 & 19) == 18 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1670022027, i5, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetailv2.EcgCardV2.<anonymous> (QuicklyCheckupV2CardioCompose.kt:141)");
            }
            String strStringResource = StringResources_androidKt.stringResource(i, composer, 0);
            TextStyle textStyleM = ijf.m(Intrinsics.areEqual(bool, Boolean.TRUE), composer, 0);
            long sp = TextUnitKt.getSp(20);
            Modifier.Companion companion = Modifier.INSTANCE;
            float f = 4;
            int i6 = i5;
            int i7 = 0;
            TextKt.m1514Text4IGK_g(strStringResource, PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, 0.0f, 0.0f, Dp.m4370constructorimpl(f), 7, null), 0L, sp, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleM, composer, 3120, 0, 65524);
            final int iMo305toPx0680j_4 = (int) ((Density) composer.consume(CompositionLocalsKt.getLocalDensity())).mo305toPx0680j_4(Dp.m4370constructorimpl(70));
            composer.startMovableGroup(-1426588868, eCGRecord);
            boolean zChanged = composer.changed(iMo305toPx0680j_4);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.mgf
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ohf.S(iMo305toPx0680j_4, (Context) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            Modifier modifierClipToBounds = ClipKt.clipToBounds(companion);
            boolean zChangedInstance = composer.changedInstance(eCGRecord) | composer.changed(z);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.ngf
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ohf.T(eCGRecord, z, (EcgLineChart) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            AndroidView_androidKt.AndroidView(function1, modifierClipToBounds, (Function1) objRememberedValue2, composer, 48, 0);
            composer.endMovableGroup();
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(i2, composer, 0), PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(f), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, ijf.l(composer, 0), composer, 48, 0, 65532);
            CardioHistoryInfo cardioHistoryInfo = (CardioHistoryInfo) com.heytap.health.cardiovascular.util.b.INSTANCE.u(assessmentRecord.getCardioHistoryInfo(), CardioHistoryInfo.class);
            if (cardioHistoryInfo == null || (ecgAbnormalHistoryList = cardioHistoryInfo.getEcgAbnormalHistoryList()) == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList();
                for (Object obj : ecgAbnormalHistoryList) {
                    List<TimeToIntValueInfo> stateList = ((EcgHistoryInfo) obj).getStateList();
                    if (!(stateList instanceof Collection) || !stateList.isEmpty()) {
                        Iterator<T> it = stateList.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            if (((TimeToIntValueInfo) it.next()).getValue() > 0) {
                                arrayList.add(obj);
                                break;
                            }
                        }
                    }
                }
            }
            if (arrayList != null) {
                linkedHashMap = new LinkedHashMap();
                for (EcgHistoryInfo ecgHistoryInfo : arrayList) {
                    Integer numValueOf = Integer.valueOf(ecgHistoryInfo.getEcgResult());
                    QuicklyCheckupV2DateUtil.Companion companion2 = QuicklyCheckupV2DateUtil.INSTANCE;
                    List<TimeToIntValueInfo> stateList2 = ecgHistoryInfo.getStateList();
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(stateList2, 10)), 16));
                    for (Object obj2 : stateList2) {
                        linkedHashMap3.put(Integer.valueOf(((TimeToIntValueInfo) obj2).getTime()), obj2);
                    }
                    QuicklyCheckupV2DateUtil.Companion.TimeStepType timeStepType = QuicklyCheckupV2DateUtil.Companion.TimeStepType.Month;
                    long j2 = 1000;
                    int timestamp = (int) (assessmentRecord.getTimestamp() / j2);
                    if (linkedHashMap3.isEmpty()) {
                        listReversed = CollectionsKt.emptyList();
                    } else {
                        if (timeStepType == QuicklyCheckupV2DateUtil.Companion.TimeStepType.Day) {
                            j = 1000;
                            localDateO = z45.t(timestamp * 1000);
                        } else {
                            j = 1000;
                            localDateO = z45.o(z45.t(timestamp * 1000));
                        }
                        LinkedHashMap linkedHashMap4 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap3.size()));
                        for (Map.Entry entry : linkedHashMap3.entrySet()) {
                            linkedHashMap4.put(timeStepType == QuicklyCheckupV2DateUtil.Companion.TimeStepType.Day ? z45.t(((Number) entry.getKey()).longValue() * j) : z45.o(z45.t(((Number) entry.getKey()).longValue() * j)), entry.getValue());
                        }
                        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                        int i8 = i7;
                        while (i8 < 6) {
                            LocalDate localDateMinusDays = timeStepType == QuicklyCheckupV2DateUtil.Companion.TimeStepType.Day ? localDateO.minusDays(i8) : localDateO.minusMonths(i8);
                            if (linkedHashMap4.containsKey(localDateMinusDays)) {
                                Object obj3 = linkedHashMap4.get(localDateMinusDays);
                                Intrinsics.checkNotNull(obj3);
                                linkedHashMap5.put(localDateMinusDays, obj3);
                                localDate = localDateO;
                            } else {
                                Intrinsics.checkNotNull(localDateMinusDays);
                                localDate = localDateO;
                                linkedHashMap5.put(localDateMinusDays, new TimeToIntValueInfo((int) (z45.n(localDateMinusDays) / j2), 0));
                            }
                            i8++;
                            localDateO = localDate;
                        }
                        Collection collectionValues = linkedHashMap5.values();
                        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                        listReversed = CollectionsKt.reversed(collectionValues);
                    }
                    List list2 = listReversed;
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(Integer.valueOf(((TimeToIntValueInfo) it2.next()).getValue()));
                    }
                    linkedHashMap.put(numValueOf, arrayList2);
                    i7 = 0;
                }
            } else {
                linkedHashMap = null;
            }
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                Composer composer2 = composer;
                composer2.startReplaceGroup(-1271616145);
                if (linkedHashMap == null || (list = (List) linkedHashMap.get(num)) == null) {
                    i4 = 0;
                } else {
                    Iterator it3 = list.iterator();
                    int iIntValue = 0;
                    while (it3.hasNext()) {
                        iIntValue += Integer.valueOf(((Number) it3.next()).intValue()).intValue();
                    }
                    i4 = iIntValue;
                }
                if (i4 > 0) {
                    composer2.startReplaceGroup(-1271444653);
                    long jM2058copywmQWz5c$default = Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.lib_ui_black, composer2, 0), 0.9f, 0.0f, 0.0f, 0.0f, 14, null);
                    Modifier.Companion companion3 = Modifier.INSTANCE;
                    Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(companion3, 0.0f, Dp.m4370constructorimpl(20), 0.0f, 0.0f, 13, null);
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    composer2.startReplaceableGroup(693286680);
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer2, 48);
                    composer2.startReplaceableGroup(-1323940314);
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                    ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                    Function0<ComposeUiNode> constructor = companion4.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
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
                    Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion4.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion4.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion4.getSetCompositeKeyHash();
                    if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
                    composer2.startReplaceableGroup(2058660585);
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_ecg_history_title_with_type, new Object[]{StringResources_androidKt.stringResource(i, composer2, 0)}, composer2, 0), (Modifier) null, jM2058copywmQWz5c$default, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, ijf.l(composer2, 0), composer2, 0, 0, 65530);
                    SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, companion3, 1.0f, false, 2, null), composer2, 0);
                    TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_ecg_history_risk_count, new Object[]{String.valueOf(i4)}, composer2, 0), (Modifier) null, jM2058copywmQWz5c$default, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, ijf.l(composer2, 0), composer2, 0, 0, 65530);
                    composer2 = composer2;
                    composer2.endReplaceableGroup();
                    composer2.endNode();
                    composer2.endReplaceableGroup();
                    composer2.endReplaceableGroup();
                    Intrinsics.checkNotNull(linkedHashMap);
                    LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                    for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                        int iIntValue2 = ((Number) entry2.getKey()).intValue();
                        if (num != null && iIntValue2 == num.intValue()) {
                            linkedHashMap6.put(entry2.getKey(), entry2.getValue());
                        }
                    }
                    V(linkedHashMap6, assessmentRecord.getTimestamp(), composer2, 0);
                } else {
                    composer2.startReplaceGroup(-1281554249);
                }
                composer2.endReplaceGroup();
                if (linkedHashMap != null) {
                    LinkedHashMap linkedHashMap7 = new LinkedHashMap();
                    for (Map.Entry entry3 : linkedHashMap.entrySet()) {
                        int iIntValue3 = ((Number) entry3.getKey()).intValue();
                        if (num == null || iIntValue3 != num.intValue()) {
                            Iterable iterable = (Iterable) entry3.getValue();
                            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                                Iterator it4 = iterable.iterator();
                                while (true) {
                                    if (!it4.hasNext()) {
                                        break;
                                    }
                                    if (((Number) it4.next()).intValue() > 0) {
                                        linkedHashMap7.put(entry3.getKey(), entry3.getValue());
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    linkedHashMap2 = linkedHashMap7;
                } else {
                    linkedHashMap2 = null;
                }
                if (linkedHashMap2 == null || !(!linkedHashMap2.isEmpty())) {
                    composer2.startReplaceGroup(-1281554249);
                } else {
                    composer2.startReplaceGroup(-1270139398);
                    a0(CommonCard, StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_ecg_history_other_risk, composer2, 0), linkedHashMap2, assessmentRecord.getTimestamp(), mutableState, composer2, i6 & 14);
                }
                composer2.endReplaceGroup();
                composer2.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1269897908);
                if (linkedHashMap == null || linkedHashMap.isEmpty()) {
                    composer.startReplaceGroup(-1281554249);
                    composer.endReplaceGroup();
                    composer.endReplaceGroup();
                } else {
                    Iterator it5 = linkedHashMap.entrySet().iterator();
                    loop11: while (it5.hasNext()) {
                        Iterable iterable2 = (Iterable) ((Map.Entry) it5.next()).getValue();
                        if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                            Iterator it6 = iterable2.iterator();
                            while (it6.hasNext()) {
                                if (((Number) it6.next()).intValue() > 0) {
                                    composer.startReplaceGroup(-1269704096);
                                    String strStringResource2 = StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_ecg_history_title, composer, 0);
                                    Intrinsics.checkNotNull(linkedHashMap);
                                    a0(CommonCard, strStringResource2, linkedHashMap, assessmentRecord.getTimestamp(), mutableState, composer, i6 & 14);
                                    break loop11;
                                }
                            }
                        }
                    }
                    composer.startReplaceGroup(-1281554249);
                    composer.endReplaceGroup();
                    composer.endReplaceGroup();
                }
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final EcgLineChart S(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        EcgLineChart ecgLineChart = new EcgLineChart(context);
        ecgLineChart.setLayoutParams(new ViewGroup.LayoutParams(-1, i));
        ecgLineChart.setBackgroundColor(ColorKt.m2113toArgb8_81llA(Color.INSTANCE.m2094getTransparent0d7_KjU()));
        ecgLineChart.setOnTouchListener((ChartTouchListener) null);
        ecgLineChart.setClickable(false);
        return ecgLineChart;
    }

    public static final Unit T(ECGRecord eCGRecord, boolean z, EcgLineChart ecgChart) {
        Intrinsics.checkNotNullParameter(ecgChart, "ecgChart");
        f2b.c("EcgCardV2", "ecgChart update ecgData = " + eCGRecord);
        if (z) {
            ecgChart.setNoDataText(w0h.j(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_ecg_uninstalled_tips));
            ecgChart.setNoDataTextColor(w0h.e(com.heytap.health.health_base.R$color.health_base_black_30alpha));
        } else {
            ecgChart.setNoDataText(w0h.j(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_ecg_data_delete_tips));
            ecgChart.setNoDataTextColor(w0h.e(com.heytap.health.health_base.R$color.health_base_black_30alpha));
            if (eCGRecord != null) {
                ecgChart.setLineColor(android.graphics.Color.parseColor("#FFF21760"));
                HealthService healthService = (HealthService) u1.c().g(HealthService.class);
                ArrayList<Entry> arrayListA1 = healthService.A1(eCGRecord);
                Intrinsics.checkNotNull(arrayListA1);
                if (!arrayListA1.isEmpty()) {
                    healthService.Y1(ecgChart, 1);
                    arrayListA1.get(0).setY(-1.5f);
                    ecgChart.setData(arrayListA1);
                    ecgChart.invalidate();
                    f2b.c("EcgCardV2", "setECG_Chart success " + arrayListA1);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit U(Function0 function0, AssessmentRecord assessmentRecord, boolean z, MutableState mutableState, int i, Composer composer, int i2) {
        P(function0, assessmentRecord, z, mutableState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void V(@Nullable final LinkedHashMap<Integer, List<Integer>> linkedHashMap, final long j, @Nullable Composer composer, final int i) {
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Composer composer2;
        int i2 = 48;
        int i3 = 1;
        Composer composerStartRestartGroup = composer.startRestartGroup(884670739);
        int i4 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(linkedHashMap) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(j) ? 32 : 16;
        }
        if ((i4 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(884670739, i4, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetailv2.EcgHistoryChart (QuicklyCheckupV2CardioCompose.kt:331)");
            }
            if (linkedHashMap == null || linkedHashMap.isEmpty()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    function2 = new Function2() { // from class: com.oplus.aiunit.vision.dhf
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ohf.W(linkedHashMap, j, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                    scopeUpdateScopeEndRestartGroup.updateScope(function2);
                }
                return;
            }
            int i5 = 0;
            final long jColorResource = ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.lib_ui_black, composerStartRestartGroup, 0);
            float f = 8;
            Modifier modifierM555paddingVpY3zN4 = PaddingKt.m555paddingVpY3zN4(BackgroundKt.m201backgroundbw27NRU(PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m4370constructorimpl(f), 0.0f, 0.0f, 13, null), Color.m2058copywmQWz5c$default(jColorResource, 0.02f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(10))), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(12));
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM555paddingVpY3zN4);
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
            composerStartRestartGroup.startReplaceGroup(1171628646);
            Set<Map.Entry<Integer, List<Integer>>> setEntrySet = linkedHashMap.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
            final int i6 = 0;
            for (Object obj : setEntrySet) {
                int i7 = i6 + 1;
                if (i6 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Map.Entry entry = (Map.Entry) obj;
                Intrinsics.checkNotNull(entry);
                Object key = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
                Object value = entry.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "component2(...)");
                List list = (List) value;
                String strStringResource = StringResources_androidKt.stringResource(oy2.a.a((Integer) key), composerStartRestartGroup, i5);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(companion2, 0.0f, i3, null), Dp.m4370constructorimpl(i2));
                composerStartRestartGroup.startReplaceableGroup(733328855);
                Alignment.Companion companion3 = Alignment.INSTANCE;
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion3.getTopStart(), false, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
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
                Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRememberBoxMeasurePolicy, companion4.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion4.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion4.getSetCompositeKeyHash();
                if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(companion2, 0.0f, 1, null);
                boolean zChanged = composerStartRestartGroup.changed(jColorResource) | composerStartRestartGroup.changed(i6) | composerStartRestartGroup.changedInstance(linkedHashMap);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.ehf
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ohf.X(jColorResource, i6, linkedHashMap, (DrawScope) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                CanvasKt.Canvas(modifierFillMaxSize$default, (Function1) objRememberedValue, composerStartRestartGroup, 6);
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion2, 0.0f, 1, null);
                composerStartRestartGroup.startReplaceableGroup(693286680);
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), companion3.getTop(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor3 = companion4.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default);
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
                Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRowMeasurePolicy, companion4.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion4.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion4.getSetCompositeKeyHash();
                if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-1318879479);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    final int iIntValue = ((Number) it.next()).intValue();
                    Modifier modifierM608width3ABfNKs = SizeKt.m608width3ABfNKs(SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m4370constructorimpl(40));
                    boolean zChanged2 = composerStartRestartGroup.changed(iIntValue) | composerStartRestartGroup.changed(jColorResource);
                    Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.fhf
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return ohf.Y(iIntValue, jColorResource, (DrawScope) obj2);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    CanvasKt.Canvas(modifierM608width3ABfNKs, (Function1) objRememberedValue2, composerStartRestartGroup, 6);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier.Companion companion5 = Modifier.INSTANCE;
                SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, companion5, 1.0f, false, 2, null), composerStartRestartGroup, 0);
                Composer composer3 = composerStartRestartGroup;
                TextKt.m1514Text4IGK_g(strStringResource, rowScopeInstance.align(companion5, Alignment.INSTANCE.getCenterVertically()), Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.lib_ui_black, composerStartRestartGroup, 0), 0.4f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(8), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m4255boximpl(TextAlign.INSTANCE.m4263getEnde0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, ConfigPackage.FRAME_SIZE_4, 0, 130544);
                composerStartRestartGroup = composer3;
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                i5 = 0;
                i6 = i7;
                jColorResource = jColorResource;
                i2 = 48;
                i3 = 1;
            }
            int i8 = i5;
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, i8);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, i8);
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion6 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor4 = companion6.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default2);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor4);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl4 = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyRowMeasurePolicy2, companion6.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap4, companion6.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = companion6.getSetCompositeKeyHash();
            if (composerM1583constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
            }
            function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, Integer.valueOf(i8));
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            LocalDateTime localDateTimeU = z45.u(j);
            localDateTimeU.getMonth().toString();
            ArrayList arrayList = new ArrayList(6);
            for (int i9 = i8; i9 < 6; i9++) {
                LocalDate localDate = localDateTimeU.minusMonths(i9).toLocalDate();
                Intrinsics.checkNotNullExpressionValue(localDate, "toLocalDate(...)");
                arrayList.add(op9.d(z45.n(localDate), "MMM"));
            }
            List listReversed = CollectionsKt.reversed(arrayList);
            composerStartRestartGroup.startReplaceGroup(-649526984);
            int i10 = i8;
            for (Object obj2 : listReversed) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String str = (String) obj2;
                float f2 = i10 == listReversed.size() + (-1) ? 0.9f : 0.4f;
                Intrinsics.checkNotNull(str);
                Composer composer4 = composerStartRestartGroup;
                TextKt.m1514Text4IGK_g(str, PaddingKt.m554padding3ABfNKs(SizeKt.m608width3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(40)), Dp.m4370constructorimpl(4)), Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.lib_ui_black, composerStartRestartGroup, i8), f2, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(10), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer4, 3120, 0, 131056);
                composerStartRestartGroup = composer4;
                i10 = i11;
            }
            composer2 = composerStartRestartGroup;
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
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.oplus.aiunit.vision.ghf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return ohf.Z(linkedHashMap, j, i, (Composer) obj3, ((Integer) obj4).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    public static final Unit W(LinkedHashMap linkedHashMap, long j, int i, Composer composer, int i2) {
        V(linkedHashMap, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit X(long j, int i, LinkedHashMap linkedHashMap, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float f = (float) 0.33d;
        rk6.b(Canvas, Color.m2058copywmQWz5c$default(j, 0.1f, 0.0f, 0.0f, 0.0f, 14, null), Dp.m4370constructorimpl(f), BorderSide.TOP);
        if (i == linkedHashMap.entrySet().size() - 1) {
            rk6.b(Canvas, Color.m2058copywmQWz5c$default(j, 0.1f, 0.0f, 0.0f, 0.0f, 14, null), Dp.m4370constructorimpl(f), BorderSide.BOTTOM);
        }
        float f2 = 3;
        rk6.a(Canvas, Color.m2058copywmQWz5c$default(j, 0.1f, 0.0f, 0.0f, 0.0f, 14, null), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f2), BorderSide.LEFT);
        return Unit.INSTANCE;
    }

    public static final Unit Y(int i, long j, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float fMo305toPx0680j_4 = Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(8));
        float fMo305toPx0680j_42 = Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(4));
        if (i > 1) {
            DrawScope.m2584drawCircleVaOC9Bg$default(Canvas, ColorKt.Color(2163349344L), fMo305toPx0680j_4, Offset.m1823plusMKHz9U(Canvas.mo2601getCenterF1C5BW0(), OffsetKt.Offset(fMo305toPx0680j_42, 0.0f)), 0.0f, null, null, 0, 120, null);
            DrawScope.m2584drawCircleVaOC9Bg$default(Canvas, ColorKt.Color(4294055776L), fMo305toPx0680j_4, Offset.m1822minusMKHz9U(Canvas.mo2601getCenterF1C5BW0(), OffsetKt.Offset(fMo305toPx0680j_42, 0.0f)), 0.0f, null, null, 0, 120, null);
        } else if (i == 1) {
            DrawScope.m2584drawCircleVaOC9Bg$default(Canvas, ColorKt.Color(4294055776L), fMo305toPx0680j_4, 0L, 0.0f, null, null, 0, 124, null);
        }
        float f = 3;
        rk6.a(Canvas, Color.m2058copywmQWz5c$default(j, 0.1f, 0.0f, 0.0f, 0.0f, 14, null), Dp.m4370constructorimpl((float) 0.33d), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f), BorderSide.RIGHT);
        return Unit.INSTANCE;
    }

    public static final Unit Z(LinkedHashMap linkedHashMap, long j, int i, Composer composer, int i2) {
        V(linkedHashMap, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void a0(@NotNull final ColumnScope columnScope, @NotNull final String title, @NotNull final LinkedHashMap<Integer, List<Integer>> historyMap, final long j, @NotNull MutableState<Boolean> mutableState, @Nullable Composer composer, final int i) {
        final MutableState<Boolean> expendState = mutableState;
        Intrinsics.checkNotNullParameter(columnScope, "<this>");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(historyMap, "historyMap");
        Intrinsics.checkNotNullParameter(expendState, "expendState");
        Composer composerStartRestartGroup = composer.startRestartGroup(1363386696);
        int i2 = (i & 48) == 0 ? (composerStartRestartGroup.changed(title) ? 32 : 16) | i : i;
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(historyMap) ? 256 : 128;
        }
        if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
            i2 |= composerStartRestartGroup.changed(j) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(expendState) ? 16384 : 8192;
        }
        if ((i2 & 9361) == 9360 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1363386696, i2, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetailv2.EcgRiskHistoryExpendChart (QuicklyCheckupV2CardioCompose.kt:259)");
            }
            f2b.c("EcgCardV2()", "title=" + title + "; expend=" + expendState.getValue());
            long jM2058copywmQWz5c$default = Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.lib_ui_black, composerStartRestartGroup, 0), 0.9f, 0.0f, 0.0f, 0.0f, 14, null);
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl((float) 20), 0.0f, 0.0f, 13, null);
            Alignment.Companion companion2 = Alignment.INSTANCE;
            Alignment.Vertical centerVertically = companion2.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            Arrangement arrangement = Arrangement.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i3 = i2;
            TextKt.m1514Text4IGK_g(title, (Modifier) null, jM2058copywmQWz5c$default, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, ijf.l(composerStartRestartGroup, 0), composerStartRestartGroup, (i2 >> 3) & 14, 0, 65530);
            long j2 = jM2058copywmQWz5c$default;
            SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null), composerStartRestartGroup, 0);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion4 = Composer.INSTANCE;
            if (objRememberedValue == companion4.getEmpty()) {
                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue;
            int i4 = 1;
            boolean z = (i3 & 57344) == 16384;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue2 == companion4.getEmpty()) {
                expendState = mutableState;
                objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.ahf
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ohf.b0(expendState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                expendState = mutableState;
            }
            Modifier modifierM234clickableO2vRcR0$default = ClickableKt.m234clickableO2vRcR0$default(companion, mutableInteractionSource, null, false, null, null, (Function0) objRememberedValue2, 28, null);
            Alignment.Vertical centerVertically2 = companion2.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically2, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM234clickableO2vRcR0$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy2, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            int i5 = -1323940314;
            TextKt.m1514Text4IGK_g(StringResources_androidKt.pluralStringResource(com.heytap.health.cardiovascular.R$plurals.health_cardiovascular_60s_v2_ecg_history_risk_type_num, historyMap.size(), new Object[]{String.valueOf(historyMap.size())}, composerStartRestartGroup, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, ijf.l(composerStartRestartGroup, 0), composerStartRestartGroup, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
            composerStartRestartGroup = composerStartRestartGroup;
            float f = 0.0f;
            ImageKt.Image(PainterResources_androidKt.painterResource(com.heytap.health.cardiovascular.R$drawable.health_cardiovascular_arrow_down, composerStartRestartGroup, 0), "", RotateKt.rotate(SizeKt.m603size3ABfNKs(companion, Dp.m4370constructorimpl(24)), expendState.getValue().booleanValue() ? 180.0f : 0.0f), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (expendState.getValue().booleanValue()) {
                composerStartRestartGroup.startReplaceGroup(-851044060);
                V(historyMap, j, composerStartRestartGroup, (i3 >> 6) & 126);
                for (Map.Entry<Integer, List<Integer>> entry : historyMap.entrySet()) {
                    int iIntValue = entry.getKey().intValue();
                    List<Integer> value = entry.getValue();
                    Modifier.Companion companion5 = Modifier.INSTANCE;
                    Modifier modifierM558paddingqDBjuR0$default2 = PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion5, f, i4, null), 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null);
                    composerStartRestartGroup.startReplaceableGroup(693286680);
                    MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(i5);
                    int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    ComposeUiNode.Companion companion6 = ComposeUiNode.INSTANCE;
                    Function0<ComposeUiNode> constructor3 = companion6.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default2);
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
                    Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRowMeasurePolicy3, companion6.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion6.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion6.getSetCompositeKeyHash();
                    if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                        composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    }
                    function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    Composer composer2 = composerStartRestartGroup;
                    long j3 = j2;
                    TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(oy2.a.a(Integer.valueOf(iIntValue)), composerStartRestartGroup, 0), (Modifier) null, j3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, ijf.l(composerStartRestartGroup, 0), composer2, 0, 0, 65530);
                    SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance2, companion5, 1.0f, false, 2, null), composer2, 0);
                    Iterator<T> it = value.iterator();
                    int iIntValue2 = 0;
                    while (it.hasNext()) {
                        iIntValue2 += ((Number) it.next()).intValue();
                    }
                    String strStringResource = StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_ecg_history_risk_count, new Object[]{String.valueOf(iIntValue2)}, composer2, 0);
                    long sp = TextUnitKt.getSp(14);
                    Typeface typefaceCreate = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
                    Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
                    TextKt.m1514Text4IGK_g(strStringResource, (Modifier) null, j3, sp, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ConfigPackage.FRAME_SIZE_4, 0, 130994);
                    composerStartRestartGroup = composer2;
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    j2 = j3;
                    f = 0.0f;
                    i4 = 1;
                    i5 = -1323940314;
                }
            } else {
                composerStartRestartGroup.startReplaceGroup(-864750214);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final MutableState<Boolean> mutableState2 = expendState;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.chf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ohf.c0(columnScope, title, historyMap, j, mutableState2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit b0(MutableState mutableState) {
        mutableState.setValue(Boolean.valueOf(!((Boolean) mutableState.getValue()).booleanValue()));
        return Unit.INSTANCE;
    }

    public static final Unit c0(ColumnScope columnScope, String str, LinkedHashMap linkedHashMap, long j, MutableState mutableState, int i, Composer composer, int i2) {
        a0(columnScope, str, linkedHashMap, j, mutableState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void d0(@NotNull final AssessmentRecord data, @Nullable Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(data, "data");
        Composer composerStartRestartGroup = composer.startRestartGroup(895446484);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(data) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(895446484, i2, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetailv2.HeartRateCardV2 (QuicklyCheckupV2CardioCompose.kt:441)");
            }
            final Integer heartRate = data.getHeartRate();
            final int i3 = heartRate == null ? com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_heart_rate_content_normal : heartRate.intValue() <= 50 ? com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_heart_rate_content_low : heartRate.intValue() >= 100 ? com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_heart_rate_content_high : com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_heart_rate_content_normal;
            final Boolean boolA = mdf.e.b.a(data);
            ijf.g(com.heytap.health.cardiovascular.R$string.health_cardiovascular_heart_rate_title, null, null, ComposableLambdaKt.rememberComposableLambda(128252921, true, new Function3() { // from class: com.oplus.aiunit.vision.bhf
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return ohf.e0(boolA, i3, heartRate, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.hhf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ohf.f0(data, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit e0(Boolean bool, int i, Integer num, ColumnScope CommonCard, Composer composer, int i2) {
        String strH;
        int iIntValue;
        Intrinsics.checkNotNullParameter(CommonCard, "$this$CommonCard");
        if ((i2 & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(128252921, i2, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetailv2.HeartRateCardV2.<anonymous> (QuicklyCheckupV2CardioCompose.kt:454)");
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
            if (bool != null) {
                Intrinsics.checkNotNull(num);
                strH = c3d.h(num.intValue());
            } else {
                strH = "--";
            }
            Boolean bool2 = Boolean.TRUE;
            TextKt.m1514Text4IGK_g(strH, rowScopeInstance.alignByBaseline(companion), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, ijf.m(Intrinsics.areEqual(bool, bool2), composer, 0), composer, 0, 0, 65532);
            Composer composer2 = composer;
            if (bool != null) {
                composer2.startReplaceGroup(-1984926585);
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.health.health_base.R$string.health_base_heart_rate_state_util, composer2, 0), PaddingKt.m558paddingqDBjuR0$default(rowScopeInstance.alignByBaseline(companion), Dp.m4370constructorimpl(4), 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.g(bool.booleanValue(), composer2, 0), composer, 0, 0, 65532);
                composer2 = composer;
            } else {
                composer2.startReplaceGroup(-2005319315);
            }
            composer2.endReplaceGroup();
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(bool != null ? i : com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_vascular_compare_same_age_no_data, composer2, 0), PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, ijf.l(composer2, 0), composer, 48, 0, 65532);
            if (bool != null) {
                composer.startReplaceGroup(-1737035145);
                float f = 0.0f;
                if (num != null && (iIntValue = num.intValue()) > 0) {
                    f = (iIntValue < 0 || iIntValue >= 51) ? (50 > iIntValue || iIntValue >= 101) ? (100 > iIntValue || iIntValue > 240) ? 1.0f : (((iIntValue - 100.0f) / 140) / 4.0f) + 0.75f : (((iIntValue - 50.0f) / 50) / 2) + 0.25f : (iIntValue / (50.0f - 0)) / 4;
                }
                List listListOf = CollectionsKt.listOf((Object[]) new Integer[]{0, 50, 100, 240});
                Boolean bool3 = Boolean.FALSE;
                QuickCheckupV2ChartComposeKt.i(PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(20), 0.0f, 0.0f, 13, null), new MultiProgressBarBean(f, 3, listListOf, CollectionsKt.listOf((Object[]) new Boolean[]{bool3, bool2, bool2, bool3}), CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4294055776L)), Color.m2049boximpl(ColorKt.Color(4292993505L)), Color.m2049boximpl(ColorKt.Color(4294055776L))}), CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(0.25f), Float.valueOf(0.5f), Float.valueOf(0.25f)}), null, 64, null), composer, 6);
            } else {
                composer.startReplaceGroup(-1758209943);
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit f0(AssessmentRecord assessmentRecord, int i, Composer composer, int i2) {
        d0(assessmentRecord, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void g0(@NotNull final AssessmentRecord data, @Nullable Composer composer, final int i) {
        List<TimeToIntValueInfoWithBaseLine> listEmptyList;
        Integer num;
        long j;
        LocalDate localDateO;
        boolean z;
        List listReversed;
        QuicklyCheckupV2DateUtil.Companion.TimeStepType timeStepType;
        LocalDate localDateMinusMonths;
        LocalDate localDate;
        final int i2;
        String strStringResource;
        Intrinsics.checkNotNullParameter(data, "data");
        Composer composerStartRestartGroup = composer.startRestartGroup(18141896);
        int i3 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(data) ? 4 : 2) | i : i;
        if ((i3 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(18141896, i3, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetailv2.RestHeartRateCardV2 (QuicklyCheckupV2CardioCompose.kt:517)");
            }
            CardioHistoryInfo cardioHistoryInfo = (CardioHistoryInfo) com.heytap.health.cardiovascular.util.b.INSTANCE.u(data.getCardioHistoryInfo(), CardioHistoryInfo.class);
            if (cardioHistoryInfo == null || (listEmptyList = cardioHistoryInfo.getRestHeartRateHistoryList()) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            f2b.c("RestHeartRateCardV2()", "originHistoryList = " + listEmptyList);
            final Boolean boolA = mdf.i.b.a(data);
            final boolean z2 = boolA != null;
            QuicklyCheckupV2DateUtil.Companion companion = QuicklyCheckupV2DateUtil.INSTANCE;
            List<TimeToIntValueInfoWithBaseLine> list = listEmptyList;
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
            for (Object obj : list) {
                linkedHashMap.put(Integer.valueOf(((TimeToIntValueInfoWithBaseLine) obj).getTime()), obj);
            }
            QuicklyCheckupV2DateUtil.Companion.TimeStepType timeStepType2 = QuicklyCheckupV2DateUtil.Companion.TimeStepType.Day;
            Iterator<T> it = list.iterator();
            if (it.hasNext()) {
                Integer numValueOf = Integer.valueOf(((TimeToIntValueInfoWithBaseLine) it.next()).getTime());
                while (it.hasNext()) {
                    Integer numValueOf2 = Integer.valueOf(((TimeToIntValueInfoWithBaseLine) it.next()).getTime());
                    if (numValueOf.compareTo(numValueOf2) < 0) {
                        numValueOf = numValueOf2;
                    }
                }
                num = numValueOf;
            } else {
                num = null;
            }
            if (linkedHashMap.isEmpty()) {
                listReversed = CollectionsKt.emptyList();
                z = true;
            } else {
                int iIntValue = num != null ? num.intValue() : ((Number) CollectionsKt.maxOrThrow((Iterable<Double>) linkedHashMap.keySet())).intValue();
                if (timeStepType2 == QuicklyCheckupV2DateUtil.Companion.TimeStepType.Day) {
                    j = 1000;
                    localDateO = z45.t(iIntValue * 1000);
                } else {
                    j = 1000;
                    localDateO = z45.o(z45.t(iIntValue * 1000));
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    linkedHashMap2.put(timeStepType2 == QuicklyCheckupV2DateUtil.Companion.TimeStepType.Day ? z45.t(((Number) entry.getKey()).longValue() * j) : z45.o(z45.t(((Number) entry.getKey()).longValue() * j)), entry.getValue());
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                int i4 = 0;
                while (i4 < 7) {
                    if (timeStepType2 == QuicklyCheckupV2DateUtil.Companion.TimeStepType.Day) {
                        timeStepType = timeStepType2;
                        localDateMinusMonths = localDateO.minusDays(i4);
                    } else {
                        timeStepType = timeStepType2;
                        localDateMinusMonths = localDateO.minusMonths(i4);
                    }
                    if (linkedHashMap2.containsKey(localDateMinusMonths)) {
                        Object obj2 = linkedHashMap2.get(localDateMinusMonths);
                        Intrinsics.checkNotNull(obj2);
                        linkedHashMap3.put(localDateMinusMonths, obj2);
                        localDate = localDateO;
                    } else {
                        Intrinsics.checkNotNull(localDateMinusMonths);
                        localDate = localDateO;
                        linkedHashMap3.put(localDateMinusMonths, new TimeToIntValueInfoWithBaseLine((int) (z45.n(localDateMinusMonths) / 1000), -1, 0, 0));
                    }
                    i4++;
                    timeStepType2 = timeStepType;
                    localDateO = localDate;
                }
                z = true;
                Collection collectionValues = linkedHashMap3.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                listReversed = CollectionsKt.reversed(collectionValues);
            }
            final List list2 = listReversed;
            final TimeToIntValueInfoWithBaseLine timeToIntValueInfoWithBaseLine = (TimeToIntValueInfoWithBaseLine) CollectionsKt.lastOrNull(list2);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.ggf
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return Boolean.valueOf(ohf.h0((TimeToIntValueInfoWithBaseLine) obj3));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final Function1 function1 = (Function1) objRememberedValue;
            List list3 = list2;
            if ((list3 instanceof Collection) && list3.isEmpty()) {
                i2 = 0;
            } else {
                Iterator it2 = list3.iterator();
                int i5 = 0;
                while (it2.hasNext()) {
                    if (((Boolean) function1.invoke((TimeToIntValueInfoWithBaseLine) it2.next())).booleanValue() && (i5 = i5 + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
                i2 = i5;
            }
            if (i2 >= 2) {
                composerStartRestartGroup.startReplaceGroup(-699311026);
                strStringResource = StringResources_androidKt.pluralStringResource(com.heytap.health.cardiovascular.R$plurals.health_cardiovascular_60s_v2_rest_heart_rate_history_risk, i2, new Object[]{String.valueOf(i2)}, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else if (boolA == null) {
                composerStartRestartGroup.startReplaceGroup(-699117555);
                strStringResource = StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_rest_heart_rate_no_data, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else if (Intrinsics.areEqual(boolA, Boolean.TRUE)) {
                composerStartRestartGroup.startReplaceGroup(-698978427);
                Intrinsics.checkNotNull(timeToIntValueInfoWithBaseLine);
                if (timeToIntValueInfoWithBaseLine.getValue() < timeToIntValueInfoWithBaseLine.getLowLine()) {
                    composerStartRestartGroup.startReplaceGroup(-698903345);
                    strStringResource = StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_rest_heart_rate_low_yesterday, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-698791218);
                    strStringResource = StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_rest_heart_rate_high_yesterday, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                }
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-698672209);
                strStringResource = StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_rest_heart_rate_normal, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            final String str = strStringResource;
            ijf.g(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_rest_heart_rate_title, null, null, ComposableLambdaKt.rememberComposableLambda(-68368787, z, new Function3() { // from class: com.oplus.aiunit.vision.hgf
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj3, Object obj4, Object obj5) {
                    return ohf.i0(str, i2, list2, boolA, timeToIntValueInfoWithBaseLine, z2, function1, (ColumnScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.igf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return ohf.n0(data, i, (Composer) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    public static final boolean h0(TimeToIntValueInfoWithBaseLine timeToIntValueInfoWithBaseLine) {
        if (timeToIntValueInfoWithBaseLine == null || timeToIntValueInfoWithBaseLine.getValue() <= 0 || timeToIntValueInfoWithBaseLine.getHighLine() <= 0) {
            return false;
        }
        return timeToIntValueInfoWithBaseLine.getValue() < timeToIntValueInfoWithBaseLine.getLowLine() || timeToIntValueInfoWithBaseLine.getValue() > timeToIntValueInfoWithBaseLine.getHighLine();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit i0(String str, int i, final List list, Boolean bool, TimeToIntValueInfoWithBaseLine timeToIntValueInfoWithBaseLine, boolean z, final Function1 function1, ColumnScope CommonCard, Composer composer, int i2) {
        Boolean bool2;
        Intrinsics.checkNotNullParameter(CommonCard, "$this$CommonCard");
        if ((i2 & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-68368787, i2, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetailv2.RestHeartRateCardV2.<anonymous> (QuicklyCheckupV2CardioCompose.kt:575)");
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
            String strValueOf = z ? String.valueOf(timeToIntValueInfoWithBaseLine != null ? Integer.valueOf(timeToIntValueInfoWithBaseLine.getValue()) : null) : "--";
            Boolean bool3 = Boolean.TRUE;
            Modifier.Companion companion3 = companion;
            TextKt.m1514Text4IGK_g(strValueOf, rowScopeInstance.alignByBaseline(companion), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, ijf.m(Intrinsics.areEqual(bool, bool3), composer, 0), composer, 0, 0, 65532);
            Composer composer2 = composer;
            if (z) {
                composer2.startReplaceGroup(-2063761095);
                String strStringResource = StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_rest_heart_rate_unit, composer2, 0);
                TextStyle textStyleG = yff.g(Intrinsics.areEqual(bool, bool3), composer2, 0);
                Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(rowScopeInstance.alignByBaseline(companion3), Dp.m4370constructorimpl(4), 0.0f, 0.0f, 0.0f, 14, null);
                companion3 = companion3;
                bool2 = bool3;
                TextKt.m1514Text4IGK_g(strStringResource, modifierM558paddingqDBjuR0$default, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleG, composer, 0, 0, 65532);
                composer2 = composer;
            } else {
                bool2 = bool3;
                composer2.startReplaceGroup(-2088358727);
            }
            composer2.endReplaceGroup();
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            TextKt.m1514Text4IGK_g(str, PaddingKt.m558paddingqDBjuR0$default(companion3, 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, ijf.l(composer2, 0), composer, 48, 0, 65532);
            if (i >= 1) {
                composer.startReplaceGroup(-959138319);
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_rest_heart_rate_history_title, composer, 0), PaddingKt.m558paddingqDBjuR0$default(companion3, 0.0f, Dp.m4370constructorimpl(20), 0.0f, Dp.m4370constructorimpl(8), 5, null), Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.lib_ui_black, composer, 0), 0.9f, 0.0f, 0.0f, 0.0f, 14, null), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, ijf.l(composer, 0), composer, 48, 0, 65528);
                List<TimeToIntValueInfoWithBaseLine> list2 = list;
                final LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (TimeToIntValueInfoWithBaseLine timeToIntValueInfoWithBaseLine2 : list2) {
                    linkedHashMap.put(Integer.valueOf(timeToIntValueInfoWithBaseLine2.getTime()), Float.valueOf(timeToIntValueInfoWithBaseLine2.getValue() > 0 ? timeToIntValueInfoWithBaseLine2.getValue() : -1.0f));
                }
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(((TimeToIntValueInfoWithBaseLine) it.next()).getValue()));
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (((Number) obj).intValue() > 0) {
                        arrayList2.add(obj);
                    }
                }
                float fCeil = (((int) Math.ceil(((Number) CollectionsKt.maxOrThrow((Iterable<Double>) arrayList2)).doubleValue() / 10.0d)) * 10) + 10.0f;
                float fFloor = (((int) Math.floor(((Number) CollectionsKt.minOrThrow((Iterable<Double>) arrayList2)).doubleValue() / 10.0d)) * 10) - 10.0f;
                float f = (fCeil - fFloor) / 3;
                List listListOf = CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(fFloor), Float.valueOf(fFloor + f), Float.valueOf(fCeil - f), Float.valueOf(fCeil)});
                final String strStringResource2 = StringResources_androidKt.stringResource(com.heytap.health.health_base.R$string.health_base_heart_rate_state_util, composer, 0);
                Modifier.Companion companion4 = Modifier.INSTANCE;
                float fM4370constructorimpl = Dp.m4370constructorimpl(96);
                float fM4370constructorimpl2 = Dp.m4370constructorimpl(40);
                boolean zChangedInstance = composer.changedInstance(linkedHashMap);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function2() { // from class: com.oplus.aiunit.vision.ogf
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return ohf.j0(linkedHashMap, ((Integer) obj2).intValue(), ((Float) obj3).floatValue());
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                Function2 function2 = (Function2) objRememberedValue;
                boolean zChanged = composer.changed(strStringResource2);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function2() { // from class: com.oplus.aiunit.vision.pgf
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return ohf.k0(strStringResource2, ((Integer) obj2).intValue(), ((Float) obj3).floatValue());
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                Function2 function22 = (Function2) objRememberedValue2;
                boolean zChanged2 = composer.changed(strStringResource2);
                Object objRememberedValue3 = composer.rememberedValue();
                if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.oplus.aiunit.vision.rgf
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ohf.l0(strStringResource2, ((Float) obj2).floatValue());
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                Function1 function12 = (Function1) objRememberedValue3;
                boolean zChangedInstance2 = composer.changedInstance(list);
                Object objRememberedValue4 = composer.rememberedValue();
                if (zChangedInstance2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function2() { // from class: com.oplus.aiunit.vision.sgf
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return Boolean.valueOf(ohf.m0(function1, list, ((Integer) obj2).intValue(), ((Float) obj3).floatValue()));
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue4);
                }
                QuickCheckupV2ChartComposeKt.r(companion4, linkedHashMap, listListOf, fM4370constructorimpl, fM4370constructorimpl2, false, function2, function22, function12, (Function2) objRememberedValue4, null, composer, 224262, 0, 1024);
                composer.endReplaceGroup();
            } else {
                Boolean bool4 = Boolean.FALSE;
                if (Intrinsics.areEqual(bool, bool4)) {
                    composer.startReplaceGroup(-957038720);
                    int lowLine = timeToIntValueInfoWithBaseLine != null ? timeToIntValueInfoWithBaseLine.getLowLine() : 50;
                    int highLine = timeToIntValueInfoWithBaseLine != null ? timeToIntValueInfoWithBaseLine.getHighLine() : 100;
                    int value = timeToIntValueInfoWithBaseLine != null ? timeToIntValueInfoWithBaseLine.getValue() : 0;
                    float f2 = value <= 0 ? 0.0f : (value < 0 || value > lowLine) ? (lowLine > value || value > highLine) ? (highLine > value || value > 240) ? 1.0f : (((value - highLine) / (240 - highLine)) / 4.0f) + 0.75f : (((value - lowLine) / (highLine - lowLine)) / 2) + 0.25f : (value / (lowLine - 0)) / 4;
                    List listListOf2 = CollectionsKt.listOf((Object[]) new Integer[]{0, Integer.valueOf(lowLine), Integer.valueOf(highLine), 240});
                    Boolean bool5 = bool2;
                    QuickCheckupV2ChartComposeKt.i(PaddingKt.m558paddingqDBjuR0$default(companion3, 0.0f, Dp.m4370constructorimpl(20), 0.0f, 0.0f, 13, null), new MultiProgressBarBean(f2, 3, listListOf2, CollectionsKt.listOf((Object[]) new Boolean[]{bool4, bool5, bool5, bool4}), CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4294055776L)), Color.m2049boximpl(ColorKt.Color(4292993505L)), Color.m2049boximpl(ColorKt.Color(4294055776L))}), CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(0.25f), Float.valueOf(0.5f), Float.valueOf(0.25f)}), null, 64, null), composer, 6);
                } else {
                    composer.startReplaceGroup(-984343179);
                }
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Pair j0(LinkedHashMap linkedHashMap, int i, float f) {
        return (i == linkedHashMap.size() + (-1) && Intrinsics.areEqual(z45.t(((long) ((int) f)) * 1000), LocalDate.now().minusDays(1L))) ? TuplesKt.to(w0h.j(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_date_time_day_lastday), Boolean.TRUE) : TuplesKt.to(z45.a(((int) f) * 1000), Boolean.FALSE);
    }

    public static final String k0(String str, int i, float f) {
        return ((int) f) + str;
    }

    public static final String l0(String str, float f) {
        return ((int) f) + str;
    }

    public static final boolean m0(Function1 function1, List list, int i, float f) {
        return ((Boolean) function1.invoke(CollectionsKt.getOrNull(list, i))).booleanValue();
    }

    public static final Unit n0(AssessmentRecord assessmentRecord, int i, Composer composer, int i2) {
        g0(assessmentRecord, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void o0(@NotNull final AssessmentRecord data, @Nullable Composer composer, final int i) {
        int i2;
        final String strStringResource;
        final String strStringResource2;
        Intrinsics.checkNotNullParameter(data, "data");
        Composer composerStartRestartGroup = composer.startRestartGroup(-337496674);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(data) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-337496674, i2, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetailv2.VascularAgeCardV2 (QuicklyCheckupV2CardioCompose.kt:915)");
            }
            VascularAgeInfo vascularAgeInfo = (VascularAgeInfo) com.heytap.health.cardiovascular.util.b.INSTANCE.u(data.getVascularAgeInfo(), VascularAgeInfo.class);
            final Boolean boolA = mdf.n.b.a(data);
            final boolean z = boolA != null;
            Boolean boolA2 = mdf.m.b.a(data);
            if (Intrinsics.areEqual(boolA, Boolean.TRUE)) {
                composerStartRestartGroup.startReplaceGroup(155471762);
                if (Intrinsics.areEqual(boolA2, Boolean.FALSE)) {
                    composerStartRestartGroup.startReplaceGroup(155504064);
                    strStringResource = StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_vascular_compare_hard_content_no_risk, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(155671340);
                    strStringResource = StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_vascular_compare_hard_content, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                }
                composerStartRestartGroup.endReplaceGroup();
            } else if (Intrinsics.areEqual(boolA, Boolean.FALSE)) {
                composerStartRestartGroup.startReplaceGroup(2083236345);
                strStringResource = StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_vascular_compare_same_age_normal, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                if (boolA != null) {
                    composerStartRestartGroup.startReplaceGroup(2083224432);
                    composerStartRestartGroup.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composerStartRestartGroup.startReplaceGroup(2083239802);
                strStringResource = StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_vascular_compare_same_age_no_data, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            Integer compareSameAge = vascularAgeInfo != null ? vascularAgeInfo.getCompareSameAge() : null;
            if (compareSameAge != null && compareSameAge.intValue() == 1) {
                composerStartRestartGroup.startReplaceGroup(2083246379);
                strStringResource2 = StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_vascular_compare_normal, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else if (compareSameAge != null && compareSameAge.intValue() == 2) {
                composerStartRestartGroup.startReplaceGroup(2083249289);
                strStringResource2 = StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_vascular_compare_hard, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else if (compareSameAge != null && compareSameAge.intValue() == 3) {
                composerStartRestartGroup.startReplaceGroup(2083252137);
                strStringResource2 = StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_vascular_compare_soft, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(156395808);
                composerStartRestartGroup.endReplaceGroup();
                strStringResource2 = "";
            }
            ijf.g(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_vascular_age_title_v2, null, null, ComposableLambdaKt.rememberComposableLambda(1123864195, true, new Function3() { // from class: com.oplus.aiunit.vision.fgf
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return ohf.p0(z, strStringResource2, boolA, strStringResource, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.qgf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ohf.q0(data, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit p0(boolean z, String str, Boolean bool, String str2, ColumnScope CommonCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CommonCard, "$this$CommonCard");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1123864195, i, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetailv2.VascularAgeCardV2.<anonymous> (QuicklyCheckupV2CardioCompose.kt:947)");
            }
            TextKt.m1514Text4IGK_g(z ? str : "--", (Modifier) null, 0L, TextUnitKt.getSp(20), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, ijf.m(Intrinsics.areEqual(bool, Boolean.TRUE), composer, 0), composer, ConfigPackage.FRAME_SIZE_4, 0, 65526);
            TextKt.m1514Text4IGK_g(str2, PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, ijf.l(composer, 0), composer, 48, 0, 65532);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit q0(AssessmentRecord assessmentRecord, int i, Composer composer, int i2) {
        o0(assessmentRecord, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0276  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void r0(@NotNull final AssessmentRecord data, final boolean z, final boolean z2, @Nullable Composer composer, final int i) {
        List<TimeToFloatValueInfo> listEmptyList;
        boolean z3;
        List listReversed;
        Composer composer2;
        QuicklyCheckupV2DateUtil.Companion.TimeStepType timeStepType;
        LocalDate localDateMinusMonths;
        Composer composer3;
        boolean z4;
        final boolean z5;
        Intrinsics.checkNotNullParameter(data, "data");
        Composer composerStartRestartGroup = composer.startRestartGroup(-2100206509);
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(data) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changed(z2) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            z5 = z;
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2100206509, i2, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetailv2.VascularCardV2 (QuicklyCheckupV2CardioCompose.kt:737)");
            }
            final Float pwv = data.getPwv();
            CardioHistoryInfo cardioHistoryInfo = (CardioHistoryInfo) com.heytap.health.cardiovascular.util.b.INSTANCE.u(data.getCardioHistoryInfo(), CardioHistoryInfo.class);
            if (cardioHistoryInfo == null || (listEmptyList = cardioHistoryInfo.getPwvHistoryAvgList()) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            QuicklyCheckupV2DateUtil.Companion companion = QuicklyCheckupV2DateUtil.INSTANCE;
            List<TimeToFloatValueInfo> list = listEmptyList;
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
            for (Object obj : list) {
                linkedHashMap.put(Integer.valueOf(((TimeToFloatValueInfo) obj).getTime()), obj);
            }
            QuicklyCheckupV2DateUtil.Companion.TimeStepType timeStepType2 = QuicklyCheckupV2DateUtil.Companion.TimeStepType.Month;
            final float f = -1.0f;
            if (linkedHashMap.isEmpty()) {
                listReversed = CollectionsKt.emptyList();
                composer2 = composerStartRestartGroup;
                z3 = true;
            } else {
                int iIntValue = ((Number) CollectionsKt.maxOrThrow((Iterable<Double>) linkedHashMap.keySet())).intValue();
                long j = 1000;
                LocalDate localDateT = timeStepType2 == QuicklyCheckupV2DateUtil.Companion.TimeStepType.Day ? z45.t(iIntValue * 1000) : z45.o(z45.t(iIntValue * 1000));
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    long j2 = j;
                    linkedHashMap2.put(timeStepType2 == QuicklyCheckupV2DateUtil.Companion.TimeStepType.Day ? z45.t(((Number) entry.getKey()).longValue() * j2) : z45.o(z45.t(((Number) entry.getKey()).longValue() * j2)), entry.getValue());
                    j = j2;
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                int i3 = 0;
                for (int i4 = 6; i3 < i4; i4 = 6) {
                    if (timeStepType2 == QuicklyCheckupV2DateUtil.Companion.TimeStepType.Day) {
                        timeStepType = timeStepType2;
                        localDateMinusMonths = localDateT.minusDays(i3);
                    } else {
                        timeStepType = timeStepType2;
                        localDateMinusMonths = localDateT.minusMonths(i3);
                    }
                    if (linkedHashMap2.containsKey(localDateMinusMonths)) {
                        Object obj2 = linkedHashMap2.get(localDateMinusMonths);
                        Intrinsics.checkNotNull(obj2);
                        linkedHashMap3.put(localDateMinusMonths, obj2);
                        composer3 = composerStartRestartGroup;
                    } else {
                        Intrinsics.checkNotNull(localDateMinusMonths);
                        composer3 = composerStartRestartGroup;
                        linkedHashMap3.put(localDateMinusMonths, new TimeToFloatValueInfo((int) (z45.n(localDateMinusMonths) / 1000), -1.0f));
                    }
                    i3++;
                    timeStepType2 = timeStepType;
                    composerStartRestartGroup = composer3;
                }
                z3 = true;
                Collection collectionValues = linkedHashMap3.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                listReversed = CollectionsKt.reversed(collectionValues);
                composer2 = composerStartRestartGroup;
            }
            final long jColor = ColorKt.Color(DarkThemeKt.isSystemInDarkTheme(composer2, 0) ? 4294309365L : 4278190080L);
            boolean zChanged = composer2.changed(-1.0f);
            Object objRememberedValue = composer2.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.jgf
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return Boolean.valueOf(ohf.A0(f, ((Float) obj3).floatValue()));
                    }
                };
                composer2.updateRememberedValue(objRememberedValue);
            }
            final Function1 function1 = (Function1) objRememberedValue;
            final Boolean boolA = mdf.m.b.a(data);
            final boolean z6 = boolA != null ? z3 : false;
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : listReversed) {
                if (!(((TimeToFloatValueInfo) obj3).getValue() == -1.0f ? z3 : false)) {
                    arrayList.add(obj3);
                }
            }
            if (arrayList.isEmpty()) {
                z4 = false;
                int i5 = com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_vascular_title;
                final boolean z7 = z4;
                final List list2 = listReversed;
                Function3 function3 = new Function3() { // from class: com.oplus.aiunit.vision.kgf
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj4, Object obj5, Object obj6) {
                        return ohf.s0(pwv, z6, z, boolA, z7, list2, function1, jColor, (ColumnScope) obj4, (Composer) obj5, ((Integer) obj6).intValue());
                    }
                };
                z5 = z;
                ijf.g(i5, null, null, ComposableLambdaKt.rememberComposableLambda(-1055709298, z3, function3, composer2, 54), composer2, ConfigPackage.FRAME_SIZE_4, 2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((Boolean) function1.invoke(Float.valueOf(((TimeToFloatValueInfo) it.next()).getValue()))).booleanValue()) {
                        z4 = z3;
                        break;
                    }
                }
                z4 = false;
                int i52 = com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_vascular_title;
                final boolean z72 = z4;
                final List list22 = listReversed;
                Function3 function32 = new Function3() { // from class: com.oplus.aiunit.vision.kgf
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj4, Object obj5, Object obj6) {
                        return ohf.s0(pwv, z6, z, boolA, z72, list22, function1, jColor, (ColumnScope) obj4, (Composer) obj5, ((Integer) obj6).intValue());
                    }
                };
                z5 = z;
                ijf.g(i52, null, null, ComposableLambdaKt.rememberComposableLambda(-1055709298, z3, function32, composer2, 54), composer2, ConfigPackage.FRAME_SIZE_4, 2);
                if (ComposerKt.isTraceInProgress()) {
                }
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.lgf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    return ohf.z0(data, z5, z2, i, (Composer) obj4, ((Integer) obj5).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x060e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x03de  */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit s0(Float f, boolean z, boolean z2, Boolean bool, boolean z3, List list, final Function1 function1, final long j, ColumnScope CommonCard, Composer composer, int i) {
        String strStringResource;
        Boolean bool2;
        float f2;
        float f3;
        float f4;
        Intrinsics.checkNotNullParameter(CommonCard, "$this$CommonCard");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1055709298, i, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetailv2.VascularCardV2.<anonymous> (QuicklyCheckupV2CardioCompose.kt:784)");
            }
            Pair pair = f == null ? TuplesKt.to(Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_vascular_compare_invalid), Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_vascular_no_data)) : f.floatValue() >= 10.0f ? TuplesKt.to(Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_vascular_high_risk), Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_vascular_high_risk_content)) : f.floatValue() >= 8.5f ? TuplesKt.to(Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_vascular_low_risk), Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_vascular_low_risk_content)) : TuplesKt.to(Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_vascular_indec_1), Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_vascular_normal_content));
            int iIntValue = ((Number) pair.component1()).intValue();
            int iIntValue2 = ((Number) pair.component2()).intValue();
            composer.startReplaceableGroup(693286680);
            Modifier.Companion companion = Modifier.INSTANCE;
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Horizontal start = arrangement.getStart();
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(start, companion2.getTop(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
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
            if (z) {
                composer.startReplaceGroup(-1271718509);
                strStringResource = StringResources_androidKt.stringResource(iIntValue, composer, 0);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-768528886);
                composer.endReplaceGroup();
                strStringResource = "--";
            }
            int i2 = iIntValue2;
            boolean z4 = 0;
            TextKt.m1514Text4IGK_g(strStringResource, rowScopeInstance.alignByBaseline(companion), 0L, TextUnitKt.getSp(20), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, ijf.m(Intrinsics.areEqual(bool, Boolean.TRUE), composer, 0), composer, ConfigPackage.FRAME_SIZE_4, 0, 65524);
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            if (z) {
                composer.startReplaceGroup(-924321076);
            } else {
                composer.startReplaceGroup(-924319884);
                i2 = com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_vascular_no_data;
            }
            String strStringResource2 = StringResources_androidKt.stringResource(i2, composer, 0);
            composer.endReplaceGroup();
            TextKt.m1514Text4IGK_g(strStringResource2, PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(4), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, ijf.l(composer, 0), composer, 48, 0, 65532);
            if (z2) {
                bool2 = bool;
                if (Intrinsics.areEqual(bool2, Boolean.FALSE)) {
                    composer.startReplaceGroup(1411069283);
                    composer.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                bool2 = bool;
            }
            if (z3) {
                composer.startReplaceGroup(1411252400);
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_vascular_history_title, composer, 0), PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(20), 0.0f, Dp.m4370constructorimpl(8), 5, null), Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.lib_ui_black, composer, 0), 0.9f, 0.0f, 0.0f, 0.0f, 14, null), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, ijf.l(composer, 0), composer, 48, 0, 65528);
                final LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    TimeToFloatValueInfo timeToFloatValueInfo = (TimeToFloatValueInfo) it.next();
                    linkedHashMap.put(Integer.valueOf(timeToFloatValueInfo.getTime()), Float.valueOf(timeToFloatValueInfo.getValue()));
                }
                final String strStringResource3 = StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_vascular_pwv_unit, composer, 0);
                Modifier.Companion companion4 = Modifier.INSTANCE;
                List listListOf = CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(0.0f), Float.valueOf(8.5f), Float.valueOf(10.5f), Float.valueOf(20.0f)});
                float fM4370constructorimpl = Dp.m4370constructorimpl(95);
                float fM4370constructorimpl2 = Dp.m4370constructorimpl(40);
                boolean zChangedInstance = composer.changedInstance(linkedHashMap);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function2() { // from class: com.oplus.aiunit.vision.ugf
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ohf.t0(linkedHashMap, ((Integer) obj).intValue(), ((Float) obj2).floatValue());
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                Function2 function2 = (Function2) objRememberedValue;
                Object objRememberedValue2 = composer.rememberedValue();
                Composer.Companion companion5 = Composer.INSTANCE;
                if (objRememberedValue2 == companion5.getEmpty()) {
                    objRememberedValue2 = new Function2() { // from class: com.oplus.aiunit.vision.vgf
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ohf.u0(((Integer) obj).intValue(), ((Float) obj2).floatValue());
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                Function2 function22 = (Function2) objRememberedValue2;
                boolean zChanged = composer.changed(strStringResource3);
                Object objRememberedValue3 = composer.rememberedValue();
                if (zChanged || objRememberedValue3 == companion5.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.oplus.aiunit.vision.wgf
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ohf.v0(strStringResource3, ((Float) obj).floatValue());
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                Function1 function12 = (Function1) objRememberedValue3;
                boolean zChanged2 = composer.changed(function1);
                Object objRememberedValue4 = composer.rememberedValue();
                if (zChanged2 || objRememberedValue4 == companion5.getEmpty()) {
                    objRememberedValue4 = new Function2() { // from class: com.oplus.aiunit.vision.xgf
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return Boolean.valueOf(ohf.w0(function1, ((Integer) obj).intValue(), ((Float) obj2).floatValue()));
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue4);
                }
                QuickCheckupV2ChartComposeKt.r(companion4, linkedHashMap, listListOf, fM4370constructorimpl, fM4370constructorimpl2, false, function2, function22, function12, (Function2) objRememberedValue4, ComposableLambdaKt.rememberComposableLambda(-1986106459, true, new Function3() { // from class: com.oplus.aiunit.vision.ygf
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return ohf.x0(j, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer, 54), composer, 12807558, 6, 0);
                composer.endReplaceGroup();
            } else {
                Composer composer2 = composer;
                if (bool2 != null) {
                    composer2.startReplaceGroup(1413835475);
                    if (f != null) {
                        float fFloatValue = f.floatValue();
                        if (fFloatValue <= 0.0f) {
                            f2 = 0.0f;
                        } else if (0.0f > fFloatValue || fFloatValue > 8.5f) {
                            if (8.5f <= fFloatValue && fFloatValue <= 10.0f) {
                                f4 = 0.33333334f;
                                f3 = ((fFloatValue - 8.5f) / 1.5f) * 0.33333334f;
                            } else if (10.0f > fFloatValue || fFloatValue > 20.0f) {
                                f2 = 1.0f;
                            } else {
                                f3 = ((fFloatValue - 10.0f) / 10.0f) / 3.0f;
                                f4 = 0.6666667f;
                            }
                            f2 = f3 + f4;
                        } else {
                            f2 = ((fFloatValue - 0.0f) / 8.5f) / 3.0f;
                        }
                        List listListOf2 = CollectionsKt.listOf((Object[]) new Integer[]{0, 85, 100, 200});
                        Boolean bool3 = Boolean.FALSE;
                        List listListOf3 = CollectionsKt.listOf((Object[]) new Boolean[]{bool3, bool3, bool3, bool3});
                        List listListOf4 = CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4292993505L)), Color.m2049boximpl(ColorKt.Color(4294055776L)), Color.m2049boximpl(ColorKt.Color(4294055776L))});
                        List listListOf5 = CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(0.33f), Float.valueOf(0.33f), Float.valueOf(0.33f)});
                        Object objRememberedValue5 = composer2.rememberedValue();
                        if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue5 = new Function1() { // from class: com.oplus.aiunit.vision.zgf
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ohf.y0(((Integer) obj).intValue());
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue5);
                        }
                        QuickCheckupV2ChartComposeKt.i(PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(20), 0.0f, 0.0f, 13, null), new MultiProgressBarBean(f2, 3, listListOf2, listListOf3, listListOf4, listListOf5, (Function1) objRememberedValue5), composer2, 6);
                        Object obj = null;
                        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
                        composer2.startReplaceableGroup(693286680);
                        MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement.getStart(), companion2.getTop(), composer2, 0);
                        composer2.startReplaceableGroup(-1323940314);
                        int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                        Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default);
                        if (composer2.getApplier() == null) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor2);
                        } else {
                            composer2.useNode();
                        }
                        Composer composerM1583constructorimpl2 = Updater.m1583constructorimpl(composer2);
                        Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy2, companion3.getSetMeasurePolicy());
                        Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
                        if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                            composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        }
                        function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
                        composer2.startReplaceableGroup(2058660585);
                        composer2.startReplaceGroup(-65961277);
                        Iterator it2 = CollectionsKt.listOf((Object[]) new String[]{StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_vascular_indec_1, composer2, 0), StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_vascular_low_risk, composer2, 0), StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_vascular_high_risk, composer2, 0)}).iterator();
                        while (it2.hasNext()) {
                            TextKt.m1514Text4IGK_g((String) it2.next(), SizeKt.wrapContentWidth$default(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), Alignment.INSTANCE.getCenterHorizontally(), z4, 2, obj), Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.lib_ui_black, composer2, z4), 0.3f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, ConfigPackage.FRAME_SIZE_4, 0, 131056);
                            composer2 = composer;
                            obj = obj;
                            z4 = z4;
                        }
                        composer2.endReplaceGroup();
                        composer2.endReplaceableGroup();
                        composer2.endNode();
                        composer2.endReplaceableGroup();
                        composer2.endReplaceableGroup();
                    }
                } else {
                    composer2.startReplaceGroup(1377797076);
                }
                composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    public static final Pair t0(LinkedHashMap linkedHashMap, int i, float f) {
        boolean z = i == linkedHashMap.size() - 1;
        String strD = op9.d(z45.n(z45.t(((int) f) * 1000)), "MMM");
        if (strD == null) {
            strD = "";
        }
        return TuplesKt.to(strD, Boolean.valueOf(z));
    }

    public static final String u0(int i, float f) {
        return String.valueOf(f);
    }

    public static final String v0(String str, float f) {
        return new BigDecimal(String.valueOf(f)).setScale(1, RoundingMode.DOWN) + str;
    }

    public static final boolean w0(Function1 function1, int i, float f) {
        return ((Boolean) function1.invoke(Float.valueOf(f))).booleanValue();
    }

    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v3 */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit x0(long j, ColumnScope columnScope, Composer composer, int i) {
        ColumnScope QuicklyCheckupV2LineChart = columnScope;
        Intrinsics.checkNotNullParameter(QuicklyCheckupV2LineChart, "$this$QuicklyCheckupV2LineChart");
        int i2 = (i & 6) == 0 ? i | (composer.changed(QuicklyCheckupV2LineChart) ? 4 : 2) : i;
        if ((i2 & 19) == 18 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1986106459, i2, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetailv2.VascularCardV2.<anonymous>.<anonymous> (QuicklyCheckupV2CardioCompose.kt:843)");
            }
            boolean z = 0;
            for (String str : CollectionsKt.listOf((Object[]) new String[]{StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_vascular_high_risk, composer, 0), StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_vascular_low_risk, composer, 0), StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_vascular_indec_1, composer, 0)})) {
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

    public static final String y0(int i) {
        return "";
    }

    public static final Unit z0(AssessmentRecord assessmentRecord, boolean z, boolean z2, int i, Composer composer, int i2) {
        r0(assessmentRecord, z, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
