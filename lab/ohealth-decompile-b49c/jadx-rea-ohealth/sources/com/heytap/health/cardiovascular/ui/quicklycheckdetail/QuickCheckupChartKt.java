package com.heytap.health.cardiovascular.ui.quicklycheckdetail;

import android.content.Context;
import android.graphics.Typeface;
import android.view.ViewGroup;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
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
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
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
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.constraintlayout.compose.ChainStyle;
import androidx.constraintlayout.compose.ConstrainScope;
import androidx.constraintlayout.compose.ConstrainedLayoutReference;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.Dimension;
import androidx.constraintlayout.compose.HorizontalAnchorable;
import androidx.constraintlayout.compose.Measurer;
import androidx.constraintlayout.compose.ToolingUtilsKt;
import androidx.constraintlayout.compose.VerticalAnchorable;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.common.C;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.extractor.WavUtil;
import com.alibaba.fastjson.asm.Opcodes;
import com.heytap.health.cardiovascular.R$drawable;
import com.heytap.health.cardiovascular.R$string;
import com.heytap.health.cardiovascular.model.DataType;
import com.heytap.health.cardiovascular.model.MultipleSignsAnalysis;
import com.heytap.health.cardiovascular.model.ScoreAnalysis;
import com.heytap.health.cardiovascular.model.ScoreResult;
import com.heytap.health.cardiovascular.model.SignsData;
import com.heytap.health.cardiovascular.ui.quicklycheckdetail.QuickCheckupChartKt;
import com.heytap.health.cardiovascular.util.b;
import com.heytap.health.core.widget.charts.CrossAnalysisChart;
import com.heytap.health.core.widget.charts.SignsCombinedChart;
import com.heytap.health.core.widget.charts.customChart.WeekTrendLineChart;
import com.heytap.health.health.insight.DevSignsData;
import com.heytap.health.health.insight.InsightService;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.health.ui.R$color;
import com.heytap.wearable.support.watchface.common.utils.SysFontMode;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.wv8;
import com.oplus.aiunit.vision.yff;
import com.oplus.aiunit.vision.z45;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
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
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\t\u0010\u0004\u001a\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\n\u0010\u0004\u001a\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u000b\u0010\u0004\u001a\u001f\u0010\u000f\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a?\u0010\u001a\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001ac\u0010$\u001a\u00020\u00022\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00132\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u00132\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00132\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0007¢\u0006\u0004\b$\u0010%¨\u0006)²\u0006\f\u0010&\u001a\u00020\u00188\nX\u008a\u0084\u0002²\u0006\f\u0010'\u001a\u00020\u00188\nX\u008a\u0084\u0002²\u0006\u000e\u0010(\u001a\u00020\u00188\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/heytap/health/cardiovascular/model/MultipleSignsAnalysis;", "analysis", "", "L", "(Lcom/heytap/health/cardiovascular/model/MultipleSignsAnalysis;Landroidx/compose/runtime/Composer;I)V", "Lcom/heytap/health/cardiovascular/model/ScoreAnalysis;", "scoreAnalysis", "G", "(Lcom/heytap/health/cardiovascular/model/ScoreAnalysis;Landroidx/compose/runtime/Composer;I)V", "u", ExifInterface.LONGITUDE_EAST, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "data", "", "isHight", "C", "(Lcom/heytap/health/cardiovascular/model/MultipleSignsAnalysis;ZLandroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "", "Landroidx/compose/ui/graphics/Color;", "colorList", "thumbColor", "bgColor", "", "percent", "J", "(Landroidx/compose/ui/Modifier;Ljava/util/List;JJFLandroidx/compose/runtime/Composer;II)V", "", "titles", "titleColors", "barColors", "", "values", "valueStrs", "valueColors", "o", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Landroidx/compose/runtime/Composer;I)V", "lastPercent", "olderPercent", "maxWidth", "cardiovascular_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQuickCheckupChart.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuickCheckupChart.kt\ncom/heytap/health/cardiovascular/ui/quicklycheckdetail/QuickCheckupChartKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 10 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 11 ConstraintLayout.kt\nandroidx/constraintlayout/compose/ConstraintLayoutKt\n+ 12 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 13 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 14 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,994:1\n154#2:995\n154#2:996\n154#2:997\n154#2:998\n154#2:1075\n154#2:1192\n154#2:1193\n154#2:1194\n154#2:1200\n154#2:1236\n154#2:1237\n154#2:1238\n154#2:1280\n154#2:1281\n154#2:1297\n154#2:1298\n154#2:1368\n154#2:1369\n154#2:1405\n154#2:1406\n154#2:1407\n154#2:1413\n154#2:1414\n154#2:1415\n154#2:1451\n154#2:1452\n154#2:1453\n154#2:1459\n154#2:1504\n154#2:1505\n154#2:1541\n154#2:1542\n154#2:1543\n154#2:1549\n154#2:1594\n154#2:1631\n154#2:1632\n154#2:1633\n154#2:1639\n154#2:1676\n154#2:1682\n154#2:1688\n154#2:1689\n154#2:1690\n154#2:1691\n154#2:1723\n154#2:1724\n154#2:1759\n154#2:1797\n154#2:1798\n154#2:1799\n154#2:1800\n154#2:1851\n154#2:1852\n154#2:1853\n154#2:1889\n154#2:1890\n154#2:1926\n154#2:1933\n154#2:1934\n154#2:1940\n154#2:1941\n154#2:1942\n154#2:1978\n154#2:1985\n154#2:1986\n74#3,6:999\n80#3:1033\n84#3:1296\n74#3,6:1333\n80#3:1367\n74#3,6:1416\n80#3:1450\n84#3:1458\n84#3:1464\n74#3,6:1469\n80#3:1503\n84#3:1554\n74#3,6:1559\n80#3:1593\n84#3:1687\n74#3,6:1854\n80#3:1888\n84#3:1996\n78#4,11:1005\n78#4,11:1041\n91#4:1073\n78#4,11:1082\n91#4:1120\n78#4,11:1127\n78#4,11:1163\n91#4:1198\n78#4,11:1207\n91#4:1242\n78#4,11:1251\n91#4:1285\n91#4:1290\n91#4:1295\n78#4,11:1339\n78#4,11:1376\n91#4:1411\n78#4,11:1422\n91#4:1457\n91#4:1463\n78#4,11:1475\n78#4,11:1512\n91#4:1547\n91#4:1553\n78#4,11:1565\n78#4,11:1602\n91#4:1637\n78#4,11:1647\n91#4:1680\n91#4:1686\n78#4,11:1730\n78#4,11:1766\n91#4:1805\n91#4:1841\n78#4,11:1860\n78#4,11:1897\n91#4:1938\n78#4,11:1949\n91#4:1990\n91#4:1995\n456#5,8:1016\n464#5,3:1030\n456#5,8:1052\n464#5,3:1066\n467#5,3:1070\n456#5,8:1093\n464#5,3:1107\n467#5,3:1117\n456#5,8:1138\n464#5,3:1152\n456#5,8:1174\n464#5,3:1188\n467#5,3:1195\n456#5,8:1218\n464#5,3:1232\n467#5,3:1239\n456#5,8:1262\n464#5,3:1276\n467#5,3:1282\n467#5,3:1287\n467#5,3:1292\n456#5,8:1350\n464#5,3:1364\n456#5,8:1387\n464#5,3:1401\n467#5,3:1408\n456#5,8:1433\n464#5,3:1447\n467#5,3:1454\n467#5,3:1460\n456#5,8:1486\n464#5,3:1500\n456#5,8:1523\n464#5,3:1537\n467#5,3:1544\n467#5,3:1550\n456#5,8:1576\n464#5,3:1590\n456#5,8:1613\n464#5,3:1627\n467#5,3:1634\n456#5,8:1658\n464#5,3:1672\n467#5,3:1677\n467#5,3:1683\n25#5:1696\n456#5,8:1741\n464#5,3:1755\n456#5,8:1777\n464#5,3:1791\n467#5,3:1802\n25#5:1811\n467#5,3:1838\n456#5,8:1871\n464#5,3:1885\n456#5,8:1908\n464#5,3:1922\n467#5,3:1935\n456#5,8:1960\n464#5,3:1974\n467#5,3:1987\n467#5,3:1992\n3737#6,6:1024\n3737#6,6:1060\n3737#6,6:1101\n3737#6,6:1146\n3737#6,6:1182\n3737#6,6:1226\n3737#6,6:1270\n3737#6,6:1358\n3737#6,6:1395\n3737#6,6:1441\n3737#6,6:1494\n3737#6,6:1531\n3737#6,6:1584\n3737#6,6:1621\n3737#6,6:1666\n3737#6,6:1749\n3737#6,6:1785\n3737#6,6:1879\n3737#6,6:1916\n3737#6,6:1968\n86#7,7:1034\n93#7:1069\n97#7:1074\n88#7,5:1122\n93#7:1155\n86#7,7:1156\n93#7:1191\n97#7:1199\n87#7,6:1201\n93#7:1235\n97#7:1243\n86#7,7:1244\n93#7:1279\n97#7:1286\n97#7:1291\n87#7,6:1370\n93#7:1404\n97#7:1412\n87#7,6:1506\n93#7:1540\n97#7:1548\n86#7,7:1595\n93#7:1630\n97#7:1638\n86#7,7:1640\n93#7:1675\n97#7:1681\n87#7,6:1760\n93#7:1794\n97#7:1806\n87#7,6:1891\n93#7:1925\n97#7:1939\n87#7,6:1943\n93#7:1977\n97#7:1991\n68#8,6:1076\n74#8:1110\n78#8:1121\n69#8,5:1725\n74#8:1758\n78#8:1842\n1225#9,6:1111\n1225#9,6:1299\n1225#9,6:1309\n1225#9,6:1315\n1225#9,6:1321\n1225#9,6:1327\n955#9,6:1697\n955#9,6:1812\n1225#9,6:1843\n1225#9,6:1927\n1225#9,6:1979\n295#10,2:1305\n295#10,2:1307\n295#10,2:1465\n295#10,2:1467\n295#10,2:1555\n295#10,2:1557\n1878#10,2:1795\n1880#10:1801\n1869#10,2:1997\n1869#10,2:1999\n1869#10,2:2001\n73#11,4:1692\n77#11,20:1703\n73#11,4:1807\n77#11,20:1818\n1#12:1849\n77#13:1850\n81#14:2003\n81#14:2004\n81#14:2005\n107#14,2:2006\n*S KotlinDebug\n*F\n+ 1 QuickCheckupChart.kt\ncom/heytap/health/cardiovascular/ui/quicklycheckdetail/QuickCheckupChartKt\n*L\n95#1:995\n96#1:996\n98#1:997\n99#1:998\n117#1:1075\n138#1:1192\n139#1:1193\n140#1:1194\n146#1:1200\n149#1:1236\n150#1:1237\n151#1:1238\n159#1:1280\n160#1:1281\n180#1:1297\n182#1:1298\n399#1:1368\n402#1:1369\n413#1:1405\n418#1:1406\n419#1:1407\n431#1:1413\n433#1:1414\n434#1:1415\n443#1:1451\n464#1:1452\n468#1:1453\n484#1:1459\n527#1:1504\n530#1:1505\n541#1:1541\n546#1:1542\n547#1:1543\n578#1:1549\n631#1:1594\n644#1:1631\n649#1:1632\n650#1:1633\n678#1:1639\n691#1:1676\n698#1:1682\n733#1:1688\n734#1:1689\n736#1:1690\n737#1:1691\n837#1:1723\n850#1:1724\n854#1:1759\n858#1:1797\n859#1:1798\n860#1:1799\n868#1:1800\n917#1:1851\n919#1:1852\n920#1:1853\n930#1:1889\n931#1:1890\n937#1:1926\n946#1:1933\n953#1:1934\n962#1:1940\n965#1:1941\n966#1:1942\n972#1:1978\n981#1:1985\n988#1:1986\n93#1:999,6\n93#1:1033\n93#1:1296\n386#1:1333,6\n386#1:1367\n430#1:1416,6\n430#1:1450\n430#1:1458\n386#1:1464\n518#1:1469,6\n518#1:1503\n518#1:1554\n613#1:1559,6\n613#1:1593\n613#1:1687\n916#1:1854,6\n916#1:1888\n916#1:1996\n93#1:1005,11\n102#1:1041,11\n102#1:1073\n117#1:1082,11\n117#1:1120\n134#1:1127,11\n135#1:1163,11\n135#1:1198\n146#1:1207,11\n146#1:1242\n157#1:1251,11\n157#1:1285\n134#1:1290\n93#1:1295\n386#1:1339,11\n402#1:1376,11\n402#1:1411\n430#1:1422,11\n430#1:1457\n386#1:1463\n518#1:1475,11\n530#1:1512,11\n530#1:1547\n518#1:1553\n613#1:1565,11\n633#1:1602,11\n633#1:1637\n680#1:1647,11\n680#1:1680\n613#1:1686\n849#1:1730,11\n853#1:1766,11\n853#1:1805\n849#1:1841\n916#1:1860,11\n929#1:1897,11\n929#1:1938\n964#1:1949,11\n964#1:1990\n916#1:1995\n93#1:1016,8\n93#1:1030,3\n102#1:1052,8\n102#1:1066,3\n102#1:1070,3\n117#1:1093,8\n117#1:1107,3\n117#1:1117,3\n134#1:1138,8\n134#1:1152,3\n135#1:1174,8\n135#1:1188,3\n135#1:1195,3\n146#1:1218,8\n146#1:1232,3\n146#1:1239,3\n157#1:1262,8\n157#1:1276,3\n157#1:1282,3\n134#1:1287,3\n93#1:1292,3\n386#1:1350,8\n386#1:1364,3\n402#1:1387,8\n402#1:1401,3\n402#1:1408,3\n430#1:1433,8\n430#1:1447,3\n430#1:1454,3\n386#1:1460,3\n518#1:1486,8\n518#1:1500,3\n530#1:1523,8\n530#1:1537,3\n530#1:1544,3\n518#1:1550,3\n613#1:1576,8\n613#1:1590,3\n633#1:1613,8\n633#1:1627,3\n633#1:1634,3\n680#1:1658,8\n680#1:1672,3\n680#1:1677,3\n613#1:1683,3\n731#1:1696\n849#1:1741,8\n849#1:1755,3\n853#1:1777,8\n853#1:1791,3\n853#1:1802,3\n875#1:1811\n849#1:1838,3\n916#1:1871,8\n916#1:1885,3\n929#1:1908,8\n929#1:1922,3\n929#1:1935,3\n964#1:1960,8\n964#1:1974,3\n964#1:1987,3\n916#1:1992,3\n93#1:1024,6\n102#1:1060,6\n117#1:1101,6\n134#1:1146,6\n135#1:1182,6\n146#1:1226,6\n157#1:1270,6\n386#1:1358,6\n402#1:1395,6\n430#1:1441,6\n518#1:1494,6\n530#1:1531,6\n613#1:1584,6\n633#1:1621,6\n680#1:1666,6\n849#1:1749,6\n853#1:1785,6\n916#1:1879,6\n929#1:1916,6\n964#1:1968,6\n102#1:1034,7\n102#1:1069\n102#1:1074\n134#1:1122,5\n134#1:1155\n135#1:1156,7\n135#1:1191\n135#1:1199\n146#1:1201,6\n146#1:1235\n146#1:1243\n157#1:1244,7\n157#1:1279\n157#1:1286\n134#1:1291\n402#1:1370,6\n402#1:1404\n402#1:1412\n530#1:1506,6\n530#1:1540\n530#1:1548\n633#1:1595,7\n633#1:1630\n633#1:1638\n680#1:1640,7\n680#1:1675\n680#1:1681\n853#1:1760,6\n853#1:1794\n853#1:1806\n929#1:1891,6\n929#1:1925\n929#1:1939\n964#1:1943,6\n964#1:1977\n964#1:1991\n117#1:1076,6\n117#1:1110\n117#1:1121\n849#1:1725,5\n849#1:1758\n849#1:1842\n118#1:1111,6\n183#1:1299,6\n350#1:1309,6\n353#1:1315,6\n364#1:1321,6\n375#1:1327,6\n731#1:1697,6\n875#1:1812,6\n900#1:1843,6\n938#1:1927,6\n973#1:1979,6\n335#1:1305,2\n340#1:1307,2\n502#1:1465,2\n507#1:1467,2\n595#1:1555,2\n600#1:1557,2\n856#1:1795,2\n856#1:1801\n200#1:1997,2\n255#1:1999,2\n274#1:2001,2\n731#1:1692,4\n731#1:1703,20\n875#1:1807,4\n875#1:1818,20\n912#1:1850\n364#1:2003\n375#1:2004\n900#1:2005\n900#1:2006,2\n*E\n"})
/* loaded from: classes8.dex */
public final class QuickCheckupChartKt {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Function1<ConstrainScope, Unit> {
        public static final a i = new a();

        public final void a(ConstrainScope constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            VerticalAnchorable.DefaultImpls.m4720linkToVpY3zN4$default(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Function1<Context, CrossAnalysisChart> {
        public final /* synthetic */ DevSignsData i;

        public b(DevSignsData devSignsData) {
            this.i = devSignsData;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CrossAnalysisChart invoke(Context it) {
            Intrinsics.checkNotNullParameter(it, "it");
            CrossAnalysisChart crossAnalysisChart = new CrossAnalysisChart(it);
            DevSignsData devSignsData = this.i;
            crossAnalysisChart.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            Object objNavigation = u1.c().a("/insight/InsightService").navigation();
            InsightService insightService = objNavigation instanceof InsightService ? (InsightService) objNavigation : null;
            if (insightService != null) {
                insightService.d2(devSignsData, crossAnalysisChart);
            }
            return crossAnalysisChart;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c implements Function1<ConstrainScope, Unit> {
        public static final c i = new c();

        public final void a(ConstrainScope constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            VerticalAnchorable.DefaultImpls.m4720linkToVpY3zN4$default(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d implements Function1<ConstrainScope, Unit> {
        public final /* synthetic */ ConstrainedLayoutReference i;

        public d(ConstrainedLayoutReference constrainedLayoutReference) {
            this.i = constrainedLayoutReference;
        }

        public final void a(ConstrainScope constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            ConstrainScope.m4631linkTo8ZKsbrE$default(constrainAs, constrainAs.getParent().getStart(), this.i.getStart(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 124, (Object) null);
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            constrainAs.setWidth(Dimension.INSTANCE.getWrapContent());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e implements Function1<ConstrainScope, Unit> {
        public final /* synthetic */ ConstrainedLayoutReference i;
        public final /* synthetic */ ConstrainedLayoutReference j;

        public e(ConstrainedLayoutReference constrainedLayoutReference, ConstrainedLayoutReference constrainedLayoutReference2) {
            this.i = constrainedLayoutReference;
            this.j = constrainedLayoutReference2;
        }

        public final void a(ConstrainScope constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            ConstrainScope.m4631linkTo8ZKsbrE$default(constrainAs, this.i.getEnd(), this.j.getStart(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 124, (Object) null);
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            constrainAs.setWidth(Dimension.INSTANCE.getWrapContent());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class f implements Function1<ConstrainScope, Unit> {
        public final /* synthetic */ ConstrainedLayoutReference i;

        public f(ConstrainedLayoutReference constrainedLayoutReference) {
            this.i = constrainedLayoutReference;
        }

        public final void a(ConstrainScope constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            ConstrainScope.m4631linkTo8ZKsbrE$default(constrainAs, this.i.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 124, (Object) null);
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            constrainAs.setWidth(Dimension.INSTANCE.getWrapContent());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class g implements Function1<ConstrainScope, Unit> {
        public final /* synthetic */ ConstrainedLayoutReference i;

        public g(ConstrainedLayoutReference constrainedLayoutReference) {
            this.i = constrainedLayoutReference;
        }

        public final void a(ConstrainScope constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(constrainAs.getBottom(), this.i.getTop(), 0.0f, 0.0f, 6, null);
            constrainAs.setWidth(Dimension.INSTANCE.getFillToConstraints());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class h implements Function1<ConstrainScope, Unit> {
        public final /* synthetic */ float i;

        public h(float f) {
            this.i = f;
        }

        public final void a(ConstrainScope constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            ConstrainScope.m4631linkTo8ZKsbrE$default(constrainAs, constrainAs.getParent().getStart(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 0.0f, 0.0f, this.i, 60, (Object) null);
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0121  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A(@NotNull final MultipleSignsAnalysis analysis, @Nullable Composer composer, final int i) {
        int i2;
        long j;
        long j2;
        long jLongValue;
        long jLongValue2;
        long j3;
        int i3;
        String strStringResource;
        Composer composer2;
        Object next;
        Long l;
        Long l2;
        Object next2;
        Long l3;
        Long l4;
        Intrinsics.checkNotNullParameter(analysis, "analysis");
        Composer composerStartRestartGroup = composer.startRestartGroup(-2035166255);
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changedInstance(analysis) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2035166255, i2, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.SleepAnalysisInTimeChart (QuickCheckupChart.kt:587)");
            }
            List<SignsData> details = analysis.getDetails();
            if (details != null) {
                Iterator<T> it = details.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it.next();
                    Integer type = ((SignsData) next2).getType();
                    int type2 = DataType.SCORE.getType();
                    if (type != null && type.intValue() == type2) {
                        break;
                    }
                }
                SignsData signsData = (SignsData) next2;
                if (signsData != null) {
                    List<Long> values = signsData.getValues();
                    long jLongValue3 = (values == null || (l4 = (Long) CollectionsKt.lastOrNull((List) values)) == null) ? 0L : l4.longValue();
                    List<Long> values2 = signsData.getValues();
                    long jLongValue4 = (values2 == null || (l3 = (Long) CollectionsKt.getOrNull(values2, signsData.getValues().size() - 2)) == null) ? 0L : l3.longValue();
                    Unit unit = Unit.INSTANCE;
                    j = jLongValue3;
                    j2 = jLongValue4;
                } else {
                    j = 0;
                    j2 = 0;
                }
                List<SignsData> details2 = analysis.getDetails();
                if (details2 != null) {
                    Iterator<T> it2 = details2.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                        Integer type3 = ((SignsData) next).getType();
                        int type4 = DataType.INSLEEP.getType();
                        if (type3 != null && type3.intValue() == type4) {
                            break;
                        }
                    }
                    SignsData signsData2 = (SignsData) next;
                    if (signsData2 != null) {
                        List<Long> values3 = signsData2.getValues();
                        jLongValue = ((values3 == null || (l2 = (Long) CollectionsKt.lastOrNull((List) values3)) == null) ? 0L : l2.longValue()) * 1000;
                        List<Long> values4 = signsData2.getValues();
                        jLongValue2 = ((values4 == null || (l = (Long) CollectionsKt.getOrNull(values4, signsData2.getValues().size() - 2)) == null) ? 0L : l.longValue()) * 1000;
                        Unit unit2 = Unit.INSTANCE;
                    } else {
                        jLongValue = 0;
                        jLongValue2 = 0;
                    }
                    long j4 = j - j2;
                    wv8 wv8Var = wv8.a;
                    long jO = (wv8Var.o(jLongValue) - wv8Var.o(jLongValue2)) / 86400000;
                    long j5 = 60;
                    long jAbs = Math.abs((jLongValue - jLongValue2) - ((((1000 * jO) * j5) * j5) * 24)) / 60000;
                    Modifier.Companion companion = Modifier.INSTANCE;
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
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
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default);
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
                    long j6 = jLongValue;
                    long j7 = jLongValue2;
                    TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.health_cardiovascular_sleep_last_day_score_time_change, new Object[]{String.valueOf(Math.abs(j4)), String.valueOf(jAbs)}, composerStartRestartGroup, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.f(composerStartRestartGroup, 0), composerStartRestartGroup, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
                    LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(j6), ZoneId.systemDefault());
                    Intrinsics.checkNotNullExpressionValue(localDateTimeOfInstant, "ofInstant(...)");
                    int hour = localDateTimeOfInstant.getHour();
                    int i4 = (20 > hour || hour >= 24) ? R$string.health_cardiovascular_sleep_last_day_in_time2 : R$string.health_cardiovascular_sleep_last_day_in_time;
                    String strD = op9.d(j6, "HH:mm");
                    Intrinsics.checkNotNullExpressionValue(strD, "localeDateFormat(...)");
                    float f2 = 16;
                    TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(i4, new Object[]{strD}, composerStartRestartGroup, 0), PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(f2), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.d(composerStartRestartGroup, 0), composerStartRestartGroup, 48, 0, 65532);
                    composerStartRestartGroup.startReplaceableGroup(693286680);
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), companion2.getTop(), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(companion);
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
                    TextKt.m1514Text4IGK_g(String.valueOf(j), rowScopeInstance.alignByBaseline(companion), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.h(false, composerStartRestartGroup, 6), composerStartRestartGroup, 0, 0, 65532);
                    int i5 = R$string.health_cardiovascular_60s_sleep_score_unit;
                    float f3 = 4;
                    TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(i5, composerStartRestartGroup, 0), PaddingKt.m558paddingqDBjuR0$default(rowScopeInstance.alignByBaseline(companion), Dp.m4370constructorimpl(f3), 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.g(false, composerStartRestartGroup, 6), composerStartRestartGroup, 0, 0, 65532);
                    ImageKt.Image(PainterResources_androidKt.painterResource(j4 >= 0 ? R$drawable.health_insight_increase_icon : R$drawable.health_insight_decrease_icon, composerStartRestartGroup, 0), "", rowScopeInstance.alignByBaseline(SizeKt.m603size3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(rowScopeInstance.align(companion, companion2.getBottom()), Dp.m4370constructorimpl(2), 0.0f, 0.0f, Dp.m4370constructorimpl(8), 6, null), Dp.m4370constructorimpl(f2))), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    LocalDateTime localDateTimeOfInstant2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(j7), ZoneId.systemDefault());
                    Intrinsics.checkNotNullExpressionValue(localDateTimeOfInstant2, "ofInstant(...)");
                    if (jO > 1) {
                        composerStartRestartGroup.startReplaceGroup(1908650712);
                        composerStartRestartGroup.endReplaceGroup();
                        j3 = j7;
                        strStringResource = op9.d(j3, "MMMd");
                        i3 = 0;
                    } else {
                        j3 = j7;
                        composerStartRestartGroup.startReplaceGroup(1908741635);
                        int hour2 = localDateTimeOfInstant2.getHour();
                        if (20 > hour2 || hour2 >= 24) {
                            i3 = 0;
                            composerStartRestartGroup.startReplaceGroup(1908907578);
                            strStringResource = StringResources_androidKt.stringResource(R$string.health_cardiovascular_60s_date_time_day_lastday, composerStartRestartGroup, 0);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1908786771);
                            i3 = 0;
                            strStringResource = StringResources_androidKt.stringResource(R$string.health_cardiovascular_60s_date_time_day_before_lastday, composerStartRestartGroup, 0);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    int i6 = R$string.health_cardiovascular_sleep_old_day_in_time;
                    Intrinsics.checkNotNull(strStringResource);
                    String strD2 = op9.d(j3, "HH:mm");
                    Intrinsics.checkNotNullExpressionValue(strD2, "localeDateFormat(...)");
                    String strStringResource2 = StringResources_androidKt.stringResource(i6, new Object[]{strStringResource, strD2}, composerStartRestartGroup, i3);
                    TextStyle textStyleD = yff.d(composerStartRestartGroup, i3);
                    float f4 = 12;
                    TextKt.m1514Text4IGK_g(strStringResource2, PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(f4), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleD, composerStartRestartGroup, 48, 0, 65532);
                    composerStartRestartGroup.startReplaceableGroup(693286680);
                    MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement.getStart(), companion2.getTop(), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor3 = companion3.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(companion);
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
                    Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRowMeasurePolicy2, companion3.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion3.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion3.getSetCompositeKeyHash();
                    if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                        composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    }
                    function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    composer2 = composerStartRestartGroup;
                    TextKt.m1514Text4IGK_g(String.valueOf(j2), rowScopeInstance.alignByBaseline(companion), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.h(false, composerStartRestartGroup, 6), composer2, 0, 0, 65532);
                    TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(i5, composer2, 0), PaddingKt.m558paddingqDBjuR0$default(rowScopeInstance.alignByBaseline(companion), Dp.m4370constructorimpl(f3), 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.g(false, composer2, 6), composer2, 0, 0, 65532);
                    composer2.endReplaceableGroup();
                    composer2.endNode();
                    composer2.endReplaceableGroup();
                    composer2.endReplaceableGroup();
                    TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.health_cardiovascular_sleep_in_time_hint, composer2, 0), PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(f4), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.d(composer2, 0), composer2, 48, 0, 65532);
                    composer2.endReplaceableGroup();
                    composer2.endNode();
                    composer2.endReplaceableGroup();
                    composer2.endReplaceableGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.r6f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuickCheckupChartKt.B(analysis, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit B(MultipleSignsAnalysis multipleSignsAnalysis, int i, Composer composer, int i2) {
        A(multipleSignsAnalysis, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void C(@NotNull final MultipleSignsAnalysis data, final boolean z, @Nullable Composer composer, final int i) {
        int i2;
        final MultipleSignsAnalysis multipleSignsAnalysis;
        Intrinsics.checkNotNullParameter(data, "data");
        Composer composerStartRestartGroup = composer.startRestartGroup(1171083345);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(data) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            multipleSignsAnalysis = data;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1171083345, i2, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.SleepAnalysisNightChart (QuickCheckupChart.kt:704)");
            }
            long jColorResource = ColorResources_androidKt.colorResource(R$color.lib_ui_black, composerStartRestartGroup, 0);
            long sp = TextUnitKt.getSp(8);
            Typeface typefaceCreate = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
            final TextStyle textStyle = new TextStyle(Color.m2058copywmQWz5c$default(jColorResource, 0.4f, 0.0f, 0.0f, 0.0f, 14, null), sp, new FontWeight(500), (FontStyle) null, (FontSynthesis) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777176, (DefaultConstructorMarker) null);
            long sp2 = TextUnitKt.getSp(10);
            Typeface typefaceCreate2 = Typeface.create(C.SANS_SERIF_NAME, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate2, "create(...)");
            final TextStyle textStyle2 = new TextStyle(Color.m2058copywmQWz5c$default(jColorResource, 0.6f, 0.0f, 0.0f, 0.0f, 14, null), sp2, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate2), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777180, (DefaultConstructorMarker) null);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(z ? R$string.health_cardiovascular_60s_sleep_in_time_up : R$string.health_cardiovascular_60s_sleep_in_time_down, composerStartRestartGroup, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.f(composerStartRestartGroup, 0), composerStartRestartGroup, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
            Modifier.Companion companion = Modifier.INSTANCE;
            float f2 = 12;
            Modifier modifierM555paddingVpY3zN4 = PaddingKt.m555paddingVpY3zN4(BackgroundKt.m201backgroundbw27NRU(SizeKt.fillMaxWidth$default(SizeKt.m589height3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(16), 0.0f, 0.0f, 13, null), Dp.m4370constructorimpl(FitnessProto$FitnessCmdId.CMD_MCU_SPO2_ALL_DAY_MONITOR_VALUE)), 0.0f, 1, null), Color.m2058copywmQWz5c$default(jColorResource, 0.02f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f2))), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(14));
            composerStartRestartGroup.startReplaceableGroup(-270267587);
            composerStartRestartGroup.startReplaceableGroup(-3687241);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion2 = Composer.INSTANCE;
            if (objRememberedValue == companion2.getEmpty()) {
                objRememberedValue = new Measurer();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            final Measurer measurer = (Measurer) objRememberedValue;
            composerStartRestartGroup.startReplaceableGroup(-3687241);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion2.getEmpty()) {
                objRememberedValue2 = new ConstraintLayoutScope();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceableGroup();
            final ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objRememberedValue2;
            composerStartRestartGroup.startReplaceableGroup(-3687241);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == companion2.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceableGroup();
            Pair<MeasurePolicy, Function0<Unit>> pairRememberConstraintLayoutMeasurePolicy = ConstraintLayoutKt.rememberConstraintLayoutMeasurePolicy(257, constraintLayoutScope, (MutableState<Boolean>) objRememberedValue3, measurer, composerStartRestartGroup, 4544);
            MeasurePolicy measurePolicyComponent1 = pairRememberConstraintLayoutMeasurePolicy.component1();
            final Function0<Unit> function0Component2 = pairRememberConstraintLayoutMeasurePolicy.component2();
            final int i3 = 0;
            multipleSignsAnalysis = data;
            LayoutKt.MultiMeasureLayout(SemanticsModifierKt.semantics$default(modifierM555paddingVpY3zN4, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.heytap.health.cardiovascular.ui.quicklycheckdetail.QuickCheckupChartKt$SleepAnalysisNightChart$$inlined$ConstraintLayout$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    invoke2(semanticsPropertyReceiver);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull SemanticsPropertyReceiver semantics) {
                    Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                    ToolingUtilsKt.setDesignInfoProvider(semantics, measurer);
                }
            }, 1, null), ComposableLambdaKt.composableLambda(composerStartRestartGroup, -819894182, true, new Function2<Composer, Integer, Unit>() { // from class: com.heytap.health.cardiovascular.ui.quicklycheckdetail.QuickCheckupChartKt$SleepAnalysisNightChart$$inlined$ConstraintLayout$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                @Composable
                public final void invoke(@Nullable Composer composer2, int i4) {
                    if (((i4 & 11) ^ 2) == 0 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                    constraintLayoutScope.reset();
                    ConstraintLayoutScope constraintLayoutScope2 = constraintLayoutScope;
                    composer2.startReplaceGroup(-1521170124);
                    Modifier.Companion companion3 = Modifier.INSTANCE;
                    ConstrainedLayoutReference constrainedLayoutReferenceCreateRef = constraintLayoutScope2.createRef();
                    Object objRememberedValue4 = composer2.rememberedValue();
                    Composer.Companion companion4 = Composer.INSTANCE;
                    if (objRememberedValue4 == companion4.getEmpty()) {
                        objRememberedValue4 = QuickCheckupChartKt.a.i;
                        composer2.updateRememberedValue(objRememberedValue4);
                    }
                    TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.health_cardiovascular_sleep_score_title, composer2, 0), constraintLayoutScope2.constrainAs(companion3, constrainedLayoutReferenceCreateRef, (Function1) objRememberedValue4), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyle, composer2, 0, 0, 65532);
                    ConstrainedLayoutReference constrainedLayoutReferenceCreateRef2 = constraintLayoutScope2.createRef();
                    Object objRememberedValue5 = composer2.rememberedValue();
                    if (objRememberedValue5 == companion4.getEmpty()) {
                        objRememberedValue5 = QuickCheckupChartKt.c.i;
                        composer2.updateRememberedValue(objRememberedValue5);
                    }
                    TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.health_cardiovascular_sleep_in_time_title, composer2, 0), constraintLayoutScope2.constrainAs(companion3, constrainedLayoutReferenceCreateRef2, (Function1) objRememberedValue5), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyle, composer2, 0, 0, 65532);
                    ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope2.createRefs();
                    ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
                    ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
                    ConstrainedLayoutReference constrainedLayoutReferenceComponent3 = constrainedLayoutReferencesCreateRefs.component3();
                    ConstrainedLayoutReference constrainedLayoutReferenceComponent4 = constrainedLayoutReferencesCreateRefs.component4();
                    constraintLayoutScope2.createHorizontalChain(new ConstrainedLayoutReference[]{constrainedLayoutReferenceComponent1, constrainedLayoutReferenceComponent2, constrainedLayoutReferenceComponent3}, ChainStyle.INSTANCE.getPacked());
                    boolean zChanged = composer2.changed(constrainedLayoutReferenceComponent2);
                    Object objRememberedValue6 = composer2.rememberedValue();
                    if (zChanged || objRememberedValue6 == companion4.getEmpty()) {
                        objRememberedValue6 = new QuickCheckupChartKt.d(constrainedLayoutReferenceComponent2);
                        composer2.updateRememberedValue(objRememberedValue6);
                    }
                    Modifier modifierConstrainAs = constraintLayoutScope2.constrainAs(companion3, constrainedLayoutReferenceComponent1, (Function1) objRememberedValue6);
                    Alignment.Companion companion5 = Alignment.INSTANCE;
                    Alignment.Vertical centerVertically = companion5.getCenterVertically();
                    composer2.startReplaceableGroup(693286680);
                    Arrangement arrangement = Arrangement.INSTANCE;
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically, composer2, 48);
                    composer2.startReplaceableGroup(-1323940314);
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                    ComposeUiNode.Companion companion6 = ComposeUiNode.INSTANCE;
                    Function0<ComposeUiNode> constructor = companion6.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierConstrainAs);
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
                    Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion6.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion6.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion6.getSetCompositeKeyHash();
                    if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
                    composer2.startReplaceableGroup(2058660585);
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.health_cardiovascular_sleep_intime_baseline, composer2, 0), "", SizeKt.m605sizeVpY3zN4(companion3, Dp.m4370constructorimpl(14), Dp.m4370constructorimpl(6)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer2, 432, 120);
                    TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.health_cardiovascular_sleep_in_time_base, composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyle2, composer2, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
                    composer2.endReplaceableGroup();
                    composer2.endNode();
                    composer2.endReplaceableGroup();
                    composer2.endReplaceableGroup();
                    boolean zChanged2 = composer2.changed(constrainedLayoutReferenceComponent1) | composer2.changed(constrainedLayoutReferenceComponent3);
                    Object objRememberedValue7 = composer2.rememberedValue();
                    if (zChanged2 || objRememberedValue7 == companion4.getEmpty()) {
                        objRememberedValue7 = new QuickCheckupChartKt.e(constrainedLayoutReferenceComponent1, constrainedLayoutReferenceComponent3);
                        composer2.updateRememberedValue(objRememberedValue7);
                    }
                    Modifier modifierM556paddingVpY3zN4$default = PaddingKt.m556paddingVpY3zN4$default(constraintLayoutScope2.constrainAs(companion3, constrainedLayoutReferenceComponent2, (Function1) objRememberedValue7), Dp.m4370constructorimpl(16), 0.0f, 2, null);
                    Alignment.Vertical centerVertically2 = companion5.getCenterVertically();
                    composer2.startReplaceableGroup(693286680);
                    MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically2, composer2, 48);
                    composer2.startReplaceableGroup(-1323940314);
                    int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor2 = companion6.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM556paddingVpY3zN4$default);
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
                    Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy2, companion6.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion6.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion6.getSetCompositeKeyHash();
                    if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                        composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
                    composer2.startReplaceableGroup(2058660585);
                    float f3 = 4;
                    float f4 = 8;
                    BoxKt.Box(BackgroundKt.m201backgroundbw27NRU(SizeKt.m603size3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion3, 0.0f, 0.0f, Dp.m4370constructorimpl(f3), 0.0f, 11, null), Dp.m4370constructorimpl(f4)), ColorKt.Color(4285753087L), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f3))), composer2, 0);
                    TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.health_cardiovascular_sleep_in_time_advance, composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyle2, composer2, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
                    composer2.endReplaceableGroup();
                    composer2.endNode();
                    composer2.endReplaceableGroup();
                    composer2.endReplaceableGroup();
                    boolean zChanged3 = composer2.changed(constrainedLayoutReferenceComponent2);
                    Object objRememberedValue8 = composer2.rememberedValue();
                    if (zChanged3 || objRememberedValue8 == companion4.getEmpty()) {
                        objRememberedValue8 = new QuickCheckupChartKt.f(constrainedLayoutReferenceComponent2);
                        composer2.updateRememberedValue(objRememberedValue8);
                    }
                    Modifier modifierConstrainAs2 = constraintLayoutScope2.constrainAs(companion3, constrainedLayoutReferenceComponent3, (Function1) objRememberedValue8);
                    Alignment.Vertical centerVertically3 = companion5.getCenterVertically();
                    composer2.startReplaceableGroup(693286680);
                    MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically3, composer2, 48);
                    composer2.startReplaceableGroup(-1323940314);
                    int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor3 = companion6.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierConstrainAs2);
                    if (composer2.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor3);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM1583constructorimpl3 = Updater.m1583constructorimpl(composer2);
                    Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRowMeasurePolicy3, companion6.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion6.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion6.getSetCompositeKeyHash();
                    if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                        composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    }
                    function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
                    composer2.startReplaceableGroup(2058660585);
                    BoxKt.Box(BackgroundKt.m201backgroundbw27NRU(SizeKt.m603size3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion3, 0.0f, 0.0f, Dp.m4370constructorimpl(f3), 0.0f, 11, null), Dp.m4370constructorimpl(f4)), ColorKt.Color(4291084284L), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f3))), composer2, 0);
                    TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.health_cardiovascular_sleep_score_rise_day, composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyle2, composer2, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
                    composer2.endReplaceableGroup();
                    composer2.endNode();
                    composer2.endReplaceableGroup();
                    composer2.endReplaceableGroup();
                    DevSignsData devSignsDataB = b.INSTANCE.b(data);
                    if (devSignsDataB != null) {
                        composer2.startReplaceGroup(-1518559088);
                        Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(companion3, 0.0f, Dp.m4370constructorimpl(f3), 0.0f, Dp.m4370constructorimpl(12), 5, null);
                        boolean zChanged4 = composer2.changed(constrainedLayoutReferenceComponent1);
                        Object objRememberedValue9 = composer2.rememberedValue();
                        if (zChanged4 || objRememberedValue9 == companion4.getEmpty()) {
                            objRememberedValue9 = new QuickCheckupChartKt.g(constrainedLayoutReferenceComponent1);
                            composer2.updateRememberedValue(objRememberedValue9);
                        }
                        Modifier modifierConstrainAs3 = constraintLayoutScope2.constrainAs(modifierM558paddingqDBjuR0$default, constrainedLayoutReferenceComponent4, (Function1) objRememberedValue9);
                        composer2.startReplaceableGroup(733328855);
                        MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion5.getTopStart(), false, composer2, 0);
                        composer2.startReplaceableGroup(-1323940314);
                        int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                        Function0<ComposeUiNode> constructor4 = companion6.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifierConstrainAs3);
                        if (composer2.getApplier() == null) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor4);
                        } else {
                            composer2.useNode();
                        }
                        Composer composerM1583constructorimpl4 = Updater.m1583constructorimpl(composer2);
                        Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyRememberBoxMeasurePolicy, companion6.getSetMeasurePolicy());
                        Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap4, companion6.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = companion6.getSetCompositeKeyHash();
                        if (composerM1583constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                            composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                            composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                        }
                        function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
                        composer2.startReplaceableGroup(2058660585);
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        boolean zChangedInstance = composer2.changedInstance(devSignsDataB);
                        Object objRememberedValue10 = composer2.rememberedValue();
                        if (zChangedInstance || objRememberedValue10 == companion4.getEmpty()) {
                            objRememberedValue10 = new QuickCheckupChartKt.b(devSignsDataB);
                            composer2.updateRememberedValue(objRememberedValue10);
                        }
                        AndroidView_androidKt.AndroidView((Function1) objRememberedValue10, null, null, composer2, 0, 6);
                        composer2.endReplaceableGroup();
                        composer2.endNode();
                        composer2.endReplaceableGroup();
                        composer2.endReplaceableGroup();
                    } else {
                        composer2.startReplaceGroup(-1550396708);
                    }
                    composer2.endReplaceGroup();
                    composer2.endReplaceGroup();
                    if (constraintLayoutScope.getHelpersHashCode() != helpersHashCode) {
                        function0Component2.invoke();
                    }
                }
            }), measurePolicyComponent1, composerStartRestartGroup, 48, 0);
            composerStartRestartGroup.endReplaceableGroup();
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(z ? R$string.health_cardiovascular_60s_sleep_in_time_up_hint : R$string.health_cardiovascular_60s_sleep_in_time_down_hint, composerStartRestartGroup, 0), PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(f2), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.d(composerStartRestartGroup, 0), composerStartRestartGroup, 48, 0, 65532);
            composerStartRestartGroup = composerStartRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.y6f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuickCheckupChartKt.D(multipleSignsAnalysis, z, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit D(MultipleSignsAnalysis multipleSignsAnalysis, boolean z, int i, Composer composer, int i2) {
        C(multipleSignsAnalysis, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0160  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void E(@NotNull final MultipleSignsAnalysis analysis, @Nullable Composer composer, final int i) {
        int i2;
        long jLongValue;
        long j;
        long jLongValue2;
        long jLongValue3;
        long j2;
        long j3;
        int i3;
        String strD;
        Composer composer2;
        Object next;
        Long l;
        Long l2;
        Long l3;
        Long l4;
        Object next2;
        Long l5;
        Long l6;
        Intrinsics.checkNotNullParameter(analysis, "analysis");
        Composer composerStartRestartGroup = composer.startRestartGroup(-612965993);
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changedInstance(analysis) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-612965993, i2, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.SleepAnalysisStepChart (QuickCheckupChart.kt:493)");
            }
            long jColorResource = ColorResources_androidKt.colorResource(R$color.lib_ui_black, composerStartRestartGroup, 0);
            List<SignsData> details = analysis.getDetails();
            if (details != null) {
                Iterator<T> it = details.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it.next();
                    Integer type = ((SignsData) next2).getType();
                    int type2 = DataType.SCORE.getType();
                    if (type != null && type.intValue() == type2) {
                        break;
                    }
                }
                SignsData signsData = (SignsData) next2;
                if (signsData != null) {
                    List<Long> values = signsData.getValues();
                    long jLongValue4 = (values == null || (l6 = (Long) CollectionsKt.lastOrNull((List) values)) == null) ? 0L : l6.longValue();
                    List<Long> values2 = signsData.getValues();
                    jLongValue = (values2 == null || (l5 = (Long) CollectionsKt.getOrNull(values2, signsData.getValues().size() - 2)) == null) ? 0L : l5.longValue();
                    Unit unit = Unit.INSTANCE;
                    j = jLongValue4;
                } else {
                    jLongValue = 0;
                    j = 0;
                }
                List<SignsData> details2 = analysis.getDetails();
                if (details2 != null) {
                    Iterator<T> it2 = details2.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                        Integer type3 = ((SignsData) next).getType();
                        int type4 = DataType.STEP.getType();
                        if (type3 != null && type3.intValue() == type4) {
                            break;
                        }
                    }
                    SignsData signsData2 = (SignsData) next;
                    if (signsData2 != null) {
                        List<Long> values3 = signsData2.getValues();
                        long jLongValue5 = (values3 == null || (l4 = (Long) CollectionsKt.lastOrNull((List) values3)) == null) ? 0L : l4.longValue();
                        List<Long> values4 = signsData2.getValues();
                        long jLongValue6 = (values4 == null || (l3 = (Long) CollectionsKt.getOrNull(values4, signsData2.getValues().size() - 2)) == null) ? 0L : l3.longValue();
                        List<Long> timeList = signsData2.getTimeList();
                        jLongValue2 = ((timeList == null || (l2 = (Long) CollectionsKt.lastOrNull((List) timeList)) == null) ? 0L : l2.longValue()) * 1000;
                        List<Long> timeList2 = signsData2.getTimeList();
                        jLongValue3 = ((timeList2 == null || (l = (Long) CollectionsKt.getOrNull(timeList2, signsData2.getTimeList().size() - 2)) == null) ? 0L : l.longValue()) * 1000;
                        Unit unit2 = Unit.INSTANCE;
                        j2 = jLongValue5;
                        j3 = jLongValue6;
                    } else {
                        jLongValue2 = 0;
                        jLongValue3 = 0;
                        j2 = 0;
                        j3 = 0;
                    }
                    long j4 = j - jLongValue;
                    Modifier.Companion companion = Modifier.INSTANCE;
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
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
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default);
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
                    long j5 = jLongValue2;
                    long j6 = jLongValue3;
                    TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.health_cardiovascular_sleep_step_last_day_score_change, new Object[]{String.valueOf(Math.abs(j4))}, composerStartRestartGroup, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.f(composerStartRestartGroup, 0), composerStartRestartGroup, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
                    float f2 = 16;
                    TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.health_cardiovascular_sleep_last_day_score, composerStartRestartGroup, 0), PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(f2), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.d(composerStartRestartGroup, 0), composerStartRestartGroup, 48, 0, 65532);
                    Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(f2), 0.0f, 0.0f, 13, null);
                    composerStartRestartGroup.startReplaceableGroup(693286680);
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), companion2.getTop(), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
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
                    TextKt.m1514Text4IGK_g(String.valueOf(j), rowScopeInstance.alignByBaseline(companion), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.h(false, composerStartRestartGroup, 6), composerStartRestartGroup, 0, 0, 65532);
                    TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.health_cardiovascular_60s_sleep_score_unit, composerStartRestartGroup, 0), PaddingKt.m558paddingqDBjuR0$default(rowScopeInstance.alignByBaseline(companion), Dp.m4370constructorimpl(4), 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.g(false, composerStartRestartGroup, 6), composerStartRestartGroup, 0, 0, 65532);
                    ImageKt.Image(PainterResources_androidKt.painterResource(j4 >= 0 ? R$drawable.health_insight_increase_icon : R$drawable.health_insight_decrease_icon, composerStartRestartGroup, 0), "", rowScopeInstance.alignByBaseline(SizeKt.m603size3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(rowScopeInstance.align(companion, companion2.getBottom()), Dp.m4370constructorimpl(2), 0.0f, 0.0f, Dp.m4370constructorimpl(8), 6, null), Dp.m4370constructorimpl(f2))), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    wv8 wv8Var = wv8.a;
                    if (Intrinsics.areEqual(wv8Var.i(j6).plusDays(1L), wv8Var.i(j5))) {
                        composerStartRestartGroup.startReplaceGroup(1810298133);
                        i3 = 0;
                        strD = StringResources_androidKt.stringResource(R$string.health_cardiovascular_60s_date_time_day_before_lastday, composerStartRestartGroup, 0);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        i3 = 0;
                        composerStartRestartGroup.startReplaceGroup(1810410260);
                        composerStartRestartGroup.endReplaceGroup();
                        strD = op9.d(j6, "MMMd");
                    }
                    String strStringResource = StringResources_androidKt.stringResource(R$string.health_cardiovascular_sleep_last_day_step, composerStartRestartGroup, i3);
                    int i4 = R$string.health_cardiovascular_sleep_old_day_step;
                    Intrinsics.checkNotNull(strD);
                    List listListOf = CollectionsKt.listOf((Object[]) new String[]{strStringResource, StringResources_androidKt.stringResource(i4, new Object[]{strD}, composerStartRestartGroup, i3)});
                    List listListOf2 = CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4280929640L)), Color.m2049boximpl(Color.m2058copywmQWz5c$default(jColorResource, 0.4f, 0.0f, 0.0f, 0.0f, 14, null))});
                    List listListOf3 = CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4280929640L)), Color.m2049boximpl(Color.m2058copywmQWz5c$default(jColorResource, 0.1f, 0.0f, 0.0f, 0.0f, 14, null))});
                    List listListOf4 = CollectionsKt.listOf((Object[]) new Long[]{Long.valueOf(j2), Long.valueOf(j3)});
                    int i5 = R$string.health_cardiovascular_sleep_step_unit;
                    o(listListOf, listListOf2, listListOf3, listListOf4, CollectionsKt.listOf((Object[]) new String[]{StringResources_androidKt.stringResource(i5, new Object[]{String.valueOf(j2)}, composerStartRestartGroup, 0), StringResources_androidKt.stringResource(i5, new Object[]{String.valueOf(j3)}, composerStartRestartGroup, 0)}), CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(jColorResource), Color.m2049boximpl(Color.m2058copywmQWz5c$default(jColorResource, 0.4f, 0.0f, 0.0f, 0.0f, 14, null))}), composerStartRestartGroup, 0);
                    composer2 = composerStartRestartGroup;
                    TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.health_cardiovascular_sleep_step_hint, composerStartRestartGroup, 0), PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.d(composerStartRestartGroup, 0), composer2, 48, 0, 65532);
                    composer2.endReplaceableGroup();
                    composer2.endNode();
                    composer2.endReplaceableGroup();
                    composer2.endReplaceableGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.x6f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuickCheckupChartKt.F(analysis, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit F(MultipleSignsAnalysis multipleSignsAnalysis, int i, Composer composer, int i2) {
        E(multipleSignsAnalysis, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void G(@NotNull final ScoreAnalysis scoreAnalysis, @Nullable Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(scoreAnalysis, "scoreAnalysis");
        Composer composerStartRestartGroup = composer.startRestartGroup(1555185628);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(scoreAnalysis) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1555185628, i2, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.SleepTargetScoreChart (QuickCheckupChart.kt:176)");
            }
            Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m4370constructorimpl(16), 0.0f, 0.0f, 13, null), 0.0f, 1, null), Dp.m4370constructorimpl(Opcodes.LCMP));
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(scoreAnalysis);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.v6f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return QuickCheckupChartKt.H(scoreAnalysis, (Context) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            AndroidView_androidKt.AndroidView((Function1) objRememberedValue, modifierM589height3ABfNKs, null, composerStartRestartGroup, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.w6f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuickCheckupChartKt.I(scoreAnalysis, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final WeekTrendLineChart H(ScoreAnalysis scoreAnalysis, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        WeekTrendLineChart weekTrendLineChart = new WeekTrendLineChart(context);
        weekTrendLineChart.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        weekTrendLineChart.setFillLeftDrawable(ContextCompat.getDrawable(context, R$drawable.health_cardiovascular_sleep_last_week_score_bg));
        weekTrendLineChart.setFillRightDrawable(ContextCompat.getDrawable(context, R$drawable.health_cardiovascular_sleep_cur_week_score_bg));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<ScoreResult> details = scoreAnalysis.getDetails();
        if (details != null) {
            for (ScoreResult scoreResult : details) {
                Long timestamp = scoreResult.getTimestamp();
                if (timestamp != null) {
                    LocalDate localDateI = wv8.a.i(timestamp.longValue() * 1000);
                    Integer score = scoreResult.getScore();
                    linkedHashMap.put(localDateI, Integer.valueOf(score != null ? score.intValue() : 0));
                }
            }
        }
        wv8 wv8Var = wv8.a;
        Long timestamp2 = scoreAnalysis.getTimestamp();
        Intrinsics.checkNotNull(timestamp2);
        LocalDate localDatePlusDays = wv8Var.i(timestamp2.longValue() * 1000).minusWeeks(2L).plusDays(1L);
        ArrayList<Pair> arrayList = new ArrayList();
        ArrayList<Pair> arrayList2 = new ArrayList();
        for (int i = 0; i < 7; i++) {
            LocalDate localDatePlusDays2 = localDatePlusDays.plusDays(i);
            Integer num = (Integer) linkedHashMap.get(localDatePlusDays2);
            arrayList.add(TuplesKt.to(localDatePlusDays2, Integer.valueOf(num != null ? num.intValue() : 0)));
        }
        for (int i2 = 0; i2 < 7; i2++) {
            LocalDate localDatePlusDays3 = localDatePlusDays.plusDays(7 + i2);
            Integer num2 = (Integer) linkedHashMap.get(localDatePlusDays3);
            arrayList2.add(TuplesKt.to(localDatePlusDays3, Integer.valueOf(num2 != null ? num2.intValue() : 0)));
        }
        boolean z = localDatePlusDays.getDayOfWeek() == DayOfWeek.MONDAY;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        int i3 = R$string.health_cardiovascular_sleep_snore_time_range;
        String string = context.getString(i3);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = String.format(string, Arrays.copyOf(new Object[]{op9.d(z45.n((LocalDate) ((Pair) CollectionsKt.first((List) arrayList)).getFirst()), "MMMdd"), op9.d(z45.n((LocalDate) ((Pair) CollectionsKt.last((List) arrayList)).getFirst()), "MMMdd")}, 2));
        Intrinsics.checkNotNullExpressionValue(string2, "format(...)");
        String string3 = context.getString(i3);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String string4 = String.format(string3, Arrays.copyOf(new Object[]{op9.d(z45.n((LocalDate) ((Pair) CollectionsKt.first((List) arrayList2)).getFirst()), "MMMdd"), op9.d(z45.n((LocalDate) ((Pair) CollectionsKt.last((List) arrayList2)).getFirst()), "MMMdd")}, 2));
        Intrinsics.checkNotNullExpressionValue(string4, "format(...)");
        Integer lastAvgScore = scoreAnalysis.getLastAvgScore();
        int iIntValue = lastAvgScore != null ? lastAvgScore.intValue() : 0;
        Integer curAvgScore = scoreAnalysis.getCurAvgScore();
        int iIntValue2 = curAvgScore != null ? curAvgScore.intValue() : 0;
        int iM2113toArgb8_81llA = ColorKt.m2113toArgb8_81llA(ColorKt.Color(4289967027L));
        ArrayList arrayList3 = new ArrayList();
        for (Pair pair : arrayList) {
            arrayList3.add(new WeekTrendLineChart.SingleEntry(((Number) pair.component2()).intValue(), CollectionsKt.mutableListOf(Integer.valueOf(iIntValue)), iM2113toArgb8_81llA, CollectionsKt.listOf(Integer.valueOf(iM2113toArgb8_81llA))));
        }
        if (z) {
            string2 = context.getString(R$string.health_cardiovascular_sleep_snore_last_week);
        }
        Intrinsics.checkNotNull(string2);
        WeekTrendLineChart.SingleChartData singleChartData = new WeekTrendLineChart.SingleChartData(string2, iM2113toArgb8_81llA, arrayList3);
        int iM2113toArgb8_81llA2 = ColorKt.m2113toArgb8_81llA(ColorKt.Color(4285753087L));
        ArrayList arrayList4 = new ArrayList();
        for (Pair pair2 : arrayList2) {
            arrayList4.add(new WeekTrendLineChart.SingleEntry(((Number) pair2.component2()).intValue(), CollectionsKt.mutableListOf(Integer.valueOf(iIntValue2)), iM2113toArgb8_81llA2, CollectionsKt.listOf(Integer.valueOf(iM2113toArgb8_81llA2))));
        }
        if (z) {
            string4 = context.getString(R$string.health_cardiovascular_sleep_snore_cur_week);
        }
        Intrinsics.checkNotNull(string4);
        WeekTrendLineChart.SingleChartData singleChartData2 = new WeekTrendLineChart.SingleChartData(string4, iM2113toArgb8_81llA2, arrayList4);
        int i4 = R$string.health_cardiovascular_sleep_snore_avg;
        String string5 = context.getString(i4);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        int i5 = R$string.health_cardiovascular_60s_sleep_score_unit;
        WeekTrendLineChart.RightLineMsg rightLineMsg = new WeekTrendLineChart.RightLineMsg(string5, iIntValue2, iIntValue2 + context.getString(i5), iM2113toArgb8_81llA2);
        String string6 = context.getString(i4);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        WeekTrendLineChart.StepTrent stepTrent = new WeekTrendLineChart.StepTrent(singleChartData, singleChartData2, CollectionsKt.listOf((Object[]) new WeekTrendLineChart.RightLineMsg[]{rightLineMsg, new WeekTrendLineChart.RightLineMsg(string6, iIntValue, iIntValue + context.getString(i5), iM2113toArgb8_81llA)}));
        if (iIntValue == 0 || iIntValue == iIntValue2) {
            weekTrendLineChart.refreshData(stepTrent, false);
            return weekTrendLineChart;
        }
        weekTrendLineChart.refreshData(stepTrent, true);
        return weekTrendLineChart;
    }

    public static final Unit I(ScoreAnalysis scoreAnalysis, int i, Composer composer, int i2) {
        G(scoreAnalysis, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void J(@Nullable Modifier modifier, @NotNull final List<Color> list, final long j, final long j2, final float f2, @Nullable Composer composer, final int i, final int i2) {
        int i3;
        Object obj;
        final Modifier modifier2;
        RoundedCornerShape roundedCornerShapeM823RoundedCornerShape0680j_4;
        List<Color> colorList = list;
        Intrinsics.checkNotNullParameter(colorList, "colorList");
        Composer composerStartRestartGroup = composer.startRestartGroup(664101964);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(colorList) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changed(j) ? 256 : 128;
        }
        if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
            i3 |= composerStartRestartGroup.changed(j2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= composerStartRestartGroup.changed(f2) ? 16384 : 8192;
        }
        if ((i3 & 9363) == 9362 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        } else {
            Modifier modifier3 = i4 != 0 ? Modifier.INSTANCE : modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(664101964, i3, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.SplitLineBar (QuickCheckupChart.kt:845)");
            }
            f2b.c("SplitLineBar", "percent=" + f2);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(SizeKt.m589height3ABfNKs(modifier3, Dp.m4370constructorimpl((float) 18)), 0.0f, 1, null);
            Alignment.Companion companion = Alignment.INSTANCE;
            Alignment center = companion.getCenter();
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(center, false, composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default);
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
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(12)), 0.0f, 1, null);
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), companion.getTop(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierFillMaxSize$default);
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
            int i5 = 1;
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(2011446395);
            Iterator it = colorList.iterator();
            int i6 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i7 = i6 + 1;
                if (i6 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                long jM2069unboximpl = ((Color) next).m2069unboximpl();
                if (i6 == 0) {
                    float f3 = 2;
                    roundedCornerShapeM823RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m825RoundedCornerShapea9UjIt4$default(Dp.m4370constructorimpl(f3), 0.0f, 0.0f, Dp.m4370constructorimpl(f3), 6, null);
                } else if (i6 == colorList.size() - 1) {
                    float f4 = 2;
                    roundedCornerShapeM823RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m825RoundedCornerShapea9UjIt4$default(0.0f, Dp.m4370constructorimpl(f4), Dp.m4370constructorimpl(f4), 0.0f, 9, null);
                } else {
                    roundedCornerShapeM823RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(0));
                }
                Modifier.Companion companion3 = Modifier.INSTANCE;
                Iterator it2 = it;
                Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, companion3, 1.0f, false, 2, null);
                Modifier modifier4 = modifier3;
                RowScopeInstance rowScopeInstance2 = rowScopeInstance;
                int i8 = i5;
                BoxKt.Box(BackgroundKt.m201backgroundbw27NRU(SizeKt.fillMaxHeight$default(modifierWeight$default, 0.0f, i8, null), jM2069unboximpl, roundedCornerShapeM823RoundedCornerShape0680j_4), composerStartRestartGroup, 0);
                if (i6 < list.size() - i8) {
                    composerStartRestartGroup.startReplaceGroup(75072105);
                    BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.m608width3ABfNKs(companion3, Dp.m4370constructorimpl(2)), 0.0f, i8, null), j2, null, 2, null), composerStartRestartGroup, 0);
                } else {
                    composerStartRestartGroup.startReplaceGroup(41095268);
                }
                composerStartRestartGroup.endReplaceGroup();
                colorList = list;
                it = it2;
                i6 = i7;
                modifier3 = modifier4;
                rowScopeInstance = rowScopeInstance2;
                i5 = 1;
            }
            Modifier modifier5 = modifier3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            composerStartRestartGroup.startReplaceableGroup(-270267587);
            composerStartRestartGroup.startReplaceableGroup(-3687241);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion4 = Composer.INSTANCE;
            if (objRememberedValue == companion4.getEmpty()) {
                objRememberedValue = new Measurer();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            final Measurer measurer = (Measurer) objRememberedValue;
            composerStartRestartGroup.startReplaceableGroup(-3687241);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion4.getEmpty()) {
                objRememberedValue2 = new ConstraintLayoutScope();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceableGroup();
            final ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objRememberedValue2;
            composerStartRestartGroup.startReplaceableGroup(-3687241);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == companion4.getEmpty()) {
                obj = null;
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                obj = null;
            }
            composerStartRestartGroup.endReplaceableGroup();
            Pair<MeasurePolicy, Function0<Unit>> pairRememberConstraintLayoutMeasurePolicy = ConstraintLayoutKt.rememberConstraintLayoutMeasurePolicy(257, constraintLayoutScope, (MutableState<Boolean>) objRememberedValue3, measurer, composerStartRestartGroup, 4544);
            MeasurePolicy measurePolicyComponent1 = pairRememberConstraintLayoutMeasurePolicy.component1();
            final Function0<Unit> function0Component2 = pairRememberConstraintLayoutMeasurePolicy.component2();
            final int i9 = 6;
            LayoutKt.MultiMeasureLayout(SemanticsModifierKt.semantics$default(modifierFillMaxSize$default2, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.heytap.health.cardiovascular.ui.quicklycheckdetail.QuickCheckupChartKt$SplitLineBar_t6yy7ic$lambda$71$$inlined$ConstraintLayout$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    invoke2(semanticsPropertyReceiver);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull SemanticsPropertyReceiver semantics) {
                    Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                    ToolingUtilsKt.setDesignInfoProvider(semantics, measurer);
                }
            }, 1, obj), ComposableLambdaKt.composableLambda(composerStartRestartGroup, -819894182, true, new Function2<Composer, Integer, Unit>() { // from class: com.heytap.health.cardiovascular.ui.quicklycheckdetail.QuickCheckupChartKt$SplitLineBar_t6yy7ic$lambda$71$$inlined$ConstraintLayout$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                @Composable
                public final void invoke(@Nullable Composer composer2, int i10) {
                    if (((i10 & 11) ^ 2) == 0 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                    constraintLayoutScope.reset();
                    ConstraintLayoutScope constraintLayoutScope2 = constraintLayoutScope;
                    composer2.startReplaceGroup(-715785352);
                    ConstrainedLayoutReference constrainedLayoutReferenceCreateRef = constraintLayoutScope2.createRef();
                    float f5 = 2;
                    Modifier modifierM201backgroundbw27NRU = BackgroundKt.m201backgroundbw27NRU(PaddingKt.m556paddingVpY3zN4$default(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.m605sizeVpY3zN4(Modifier.INSTANCE, Dp.m4370constructorimpl(8), Dp.m4370constructorimpl(18)), j2, null, 2, null), Dp.m4370constructorimpl(f5), 0.0f, 2, null), j, RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f5)));
                    boolean zChanged = composer2.changed(f2);
                    Object objRememberedValue4 = composer2.rememberedValue();
                    if (zChanged || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = new QuickCheckupChartKt.h(f2);
                        composer2.updateRememberedValue(objRememberedValue4);
                    }
                    BoxKt.Box(constraintLayoutScope2.constrainAs(modifierM201backgroundbw27NRU, constrainedLayoutReferenceCreateRef, (Function1) objRememberedValue4), composer2, 0);
                    composer2.endReplaceGroup();
                    if (constraintLayoutScope.getHelpersHashCode() != helpersHashCode) {
                        function0Component2.invoke();
                    }
                }
            }), measurePolicyComponent1, composerStartRestartGroup, 48, 0);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier5;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.p6f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return QuickCheckupChartKt.K(modifier2, list, j, j2, f2, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    public static final Unit K(Modifier modifier, List list, long j, long j2, float f2, int i, int i2, Composer composer, int i3) {
        J(modifier, list, j, j2, f2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void L(@NotNull final MultipleSignsAnalysis analysis, @Nullable Composer composer, final int i) {
        int i2;
        Modifier.Companion companion;
        Composer composer2;
        Intrinsics.checkNotNullParameter(analysis, "analysis");
        Composer composerStartRestartGroup = composer.startRestartGroup(-914197036);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(analysis) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-914197036, i2, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.WristTempRiskCardChart (QuickCheckupChart.kt:76)");
            }
            long jColorResource = ColorResources_androidKt.colorResource(R$color.lib_ui_black, composerStartRestartGroup, 0);
            long sp = TextUnitKt.getSp(8);
            Typeface typefaceCreate = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
            TextStyle textStyle = new TextStyle(Color.m2058copywmQWz5c$default(jColorResource, 0.4f, 0.0f, 0.0f, 0.0f, 14, null), sp, new FontWeight(500), (FontStyle) null, (FontSynthesis) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777176, (DefaultConstructorMarker) null);
            long sp2 = TextUnitKt.getSp(10);
            Typeface typefaceCreate2 = Typeface.create(C.SANS_SERIF_NAME, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate2, "create(...)");
            TextStyle textStyle2 = new TextStyle(Color.m2058copywmQWz5c$default(jColorResource, 0.6f, 0.0f, 0.0f, 0.0f, 14, null), sp2, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate2), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777180, (DefaultConstructorMarker) null);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            float f2 = 12;
            Modifier modifierM555paddingVpY3zN4 = PaddingKt.m555paddingVpY3zN4(BackgroundKt.m201backgroundbw27NRU(SizeKt.fillMaxWidth$default(SizeKt.m589height3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion2, 0.0f, Dp.m4370constructorimpl(16), 0.0f, 0.0f, 13, null), Dp.m4370constructorimpl(FitnessProto$FitnessCmdId.CMD_MCU_SPO2_ALL_DAY_MONITOR_VALUE)), 0.0f, 1, null), Color.m2058copywmQWz5c$default(jColorResource, 0.02f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f2))), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(14));
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Vertical top = arrangement.getTop();
            Alignment.Companion companion3 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion3.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion4.getConstructor();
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion4.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion4.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), companion3.getTop(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(companion2);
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
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.health_cardiovascular_60s_sleep_hr_unit, composerStartRestartGroup, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyle, composerStartRestartGroup, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
            SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, companion2, 1.0f, false, 2, null), composerStartRestartGroup, 0);
            int i3 = R$string.health_cardiovascular_60s_wrist_temp_unit;
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(i3, composerStartRestartGroup, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyle, composerStartRestartGroup, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            final DevSignsData devSignsDataD = com.heytap.health.cardiovascular.util.b.INSTANCE.d(analysis);
            if (devSignsDataD != null) {
                composerStartRestartGroup.startReplaceGroup(21993586);
                Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion2, 0.0f, Dp.m4370constructorimpl(2), 0.0f, Dp.m4370constructorimpl(10), 5, null), Dp.m4370constructorimpl(122));
                composerStartRestartGroup.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion3.getTopStart(), false, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor3 = companion4.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierM589height3ABfNKs);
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
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(devSignsDataD);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.l6f
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return QuickCheckupChartKt.N(devSignsDataD, (Context) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                companion = companion2;
                AndroidView_androidKt.AndroidView((Function1) objRememberedValue, null, null, composerStartRestartGroup, 0, 6);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceGroup();
            } else {
                companion = companion2;
                composerStartRestartGroup.startReplaceGroup(22696294);
                composerStartRestartGroup.endReplaceGroup();
                f2b.g("WristTempRiskCardChart", "WristTempRiskChartData is null");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical center = arrangement.getCenter();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(center, companion3.getTop(), composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor4 = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyRowMeasurePolicy2, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap4, companion4.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = companion4.getSetCompositeKeyHash();
            if (composerM1583constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
            }
            function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            Alignment.Vertical centerVertically = companion3.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor5 = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf5 = LayoutKt.modifierMaterializerOf(companion);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor5);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl5 = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl5, measurePolicyRowMeasurePolicy3, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl5, currentCompositionLocalMap5, companion4.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = companion4.getSetCompositeKeyHash();
            if (composerM1583constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                composerM1583constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                composerM1583constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
            }
            function3ModifierMaterializerOf5.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            float f3 = 4;
            Modifier.Companion companion5 = companion;
            float f4 = 8;
            BoxKt.Box(BackgroundKt.m201backgroundbw27NRU(SizeKt.m603size3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion5, 0.0f, 0.0f, Dp.m4370constructorimpl(f3), 0.0f, 11, null), Dp.m4370constructorimpl(f4)), ColorKt.Color(4293672510L), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f3))), composerStartRestartGroup, 0);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.health_cardiovascular_60s_sleep_hr_title, composerStartRestartGroup, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyle2, composerStartRestartGroup, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            Modifier modifierM556paddingVpY3zN4$default = PaddingKt.m556paddingVpY3zN4$default(companion5, Dp.m4370constructorimpl(20), 0.0f, 2, null);
            Alignment.Vertical centerVertically2 = companion3.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically2, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor6 = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf6 = LayoutKt.modifierMaterializerOf(modifierM556paddingVpY3zN4$default);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor6);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl6 = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl6, measurePolicyRowMeasurePolicy4, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl6, currentCompositionLocalMap6, companion4.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = companion4.getSetCompositeKeyHash();
            if (composerM1583constructorimpl6.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                composerM1583constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                composerM1583constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash6);
            }
            function3ModifierMaterializerOf6.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxKt.Box(BackgroundKt.m201backgroundbw27NRU(SizeKt.m603size3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion5, 0.0f, 0.0f, Dp.m4370constructorimpl(f3), 0.0f, 11, null), Dp.m4370constructorimpl(f4)), ColorKt.Color(4289159167L), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f3))), composerStartRestartGroup, 0);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(i3, composerStartRestartGroup, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyle2, composerStartRestartGroup, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            Alignment.Vertical centerVertically3 = companion3.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically3, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash7 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor7 = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf7 = LayoutKt.modifierMaterializerOf(companion5);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor7);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl7 = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl7, measurePolicyRowMeasurePolicy5, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl7, currentCompositionLocalMap7, companion4.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = companion4.getSetCompositeKeyHash();
            if (composerM1583constructorimpl7.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl7.rememberedValue(), Integer.valueOf(currentCompositeKeyHash7))) {
                composerM1583constructorimpl7.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash7));
                composerM1583constructorimpl7.apply(Integer.valueOf(currentCompositeKeyHash7), setCompositeKeyHash7);
            }
            function3ModifierMaterializerOf7.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.m603size3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion5, 0.0f, 0.0f, Dp.m4370constructorimpl(f3), 0.0f, 11, null), Dp.m4370constructorimpl(f4)), ColorKt.Color(451690046), null, 2, null), composerStartRestartGroup, 6);
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.health_cardiovascular_60s_wrist_temp_risk_day, composerStartRestartGroup, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyle2, composer2, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.q6f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuickCheckupChartKt.M(analysis, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit M(MultipleSignsAnalysis multipleSignsAnalysis, int i, Composer composer, int i2) {
        L(multipleSignsAnalysis, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final SignsCombinedChart N(DevSignsData devSignsData, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SignsCombinedChart signsCombinedChart = new SignsCombinedChart(context);
        signsCombinedChart.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        Object objNavigation = u1.c().a("/insight/InsightService").navigation();
        InsightService insightService = objNavigation instanceof InsightService ? (InsightService) objNavigation : null;
        if (insightService != null) {
            insightService.F0(devSignsData, signsCombinedChart);
        }
        return signsCombinedChart;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void o(@NotNull final List<String> titles, @NotNull final List<Color> titleColors, @NotNull final List<Color> barColors, @NotNull final List<Long> values, @NotNull final List<String> valueStrs, @NotNull final List<Color> valueColors, @Nullable Composer composer, final int i) {
        int i2;
        float fFloatValue;
        float fFloatValue2;
        RowScopeInstance rowScopeInstance;
        Modifier.Companion companion;
        final MutableState mutableState;
        char c2;
        float f2;
        float f3;
        int i3;
        Modifier.Companion companion2;
        int i4;
        Composer composer2;
        Intrinsics.checkNotNullParameter(titles, "titles");
        Intrinsics.checkNotNullParameter(titleColors, "titleColors");
        Intrinsics.checkNotNullParameter(barColors, "barColors");
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(valueStrs, "valueStrs");
        Intrinsics.checkNotNullParameter(valueColors, "valueColors");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1168266724);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(titles) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(titleColors) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(barColors) ? 256 : 128;
        }
        if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(values) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(valueStrs) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(valueColors) ? 131072 : 65536;
        }
        if ((74899 & i2) == 74898 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1168266724, i2, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.PercentLineBar (QuickCheckupChart.kt:895)");
            }
            long jM2058copywmQWz5c$default = Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(R$color.lib_ui_black, composerStartRestartGroup, 0), 0.02f, 0.0f, 0.0f, 0.0f, 14, null);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion3 = Composer.INSTANCE;
            if (objRememberedValue == companion3.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(0.0f), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState2 = (MutableState) objRememberedValue;
            boolean z = ((Number) CollectionsKt.first((List) values)).longValue() >= ((Number) CollectionsKt.last((List) values)).longValue();
            float f4 = 1.0f;
            if (z) {
                fFloatValue = ((Number) CollectionsKt.last((List) values)).floatValue() * 1.0f;
                fFloatValue2 = ((Number) CollectionsKt.first((List) values)).floatValue();
            } else {
                fFloatValue = ((Number) CollectionsKt.first((List) values)).floatValue() * 1.0f;
                fFloatValue2 = ((Number) CollectionsKt.last((List) values)).floatValue();
            }
            float f5 = fFloatValue / fFloatValue2;
            if (f5 > 0.0f && f5 <= 1.0f) {
                f4 = f5;
            }
            float fMo301toDpu2uoSUM = ((Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity())).mo301toDpu2uoSUM(f4 * p(mutableState2));
            Modifier.Companion companion4 = Modifier.INSTANCE;
            float f6 = 16;
            float f7 = 12;
            Modifier modifierM555paddingVpY3zN4 = PaddingKt.m555paddingVpY3zN4(BackgroundKt.m201backgroundbw27NRU(SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(companion4, 0.0f, Dp.m4370constructorimpl(f6), 0.0f, 0.0f, 13, null), 0.0f, 1, null), jM2058copywmQWz5c$default, RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f7))), Dp.m4370constructorimpl(f7), Dp.m4370constructorimpl(f6));
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Vertical top = arrangement.getTop();
            Alignment.Companion companion5 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion5.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion6 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion6.getConstructor();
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion6.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion6.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion6.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            TextKt.m1514Text4IGK_g((String) CollectionsKt.first((List) titles), (Modifier) null, ((Color) CollectionsKt.first((List) titleColors)).m2069unboximpl(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.e(composerStartRestartGroup, 0), composerStartRestartGroup, 0, 0, 65530);
            float f8 = 4;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(SizeKt.m589height3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion4, 0.0f, Dp.m4370constructorimpl(f8), 0.0f, 0.0f, 13, null), Dp.m4370constructorimpl(f6)), 0.0f, 1, null);
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), companion5.getTop(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion6.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy, companion6.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion6.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion6.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            if (z) {
                composerStartRestartGroup.startReplaceGroup(566099302);
                rowScopeInstance = rowScopeInstance2;
                companion = companion4;
                c2 = 2;
                Modifier modifierM201backgroundbw27NRU = BackgroundKt.m201backgroundbw27NRU(SizeKt.fillMaxHeight$default(RowScope.weight$default(rowScopeInstance2, companion4, 1.0f, false, 2, null), 0.0f, 1, null), ((Color) CollectionsKt.first((List) barColors)).m2069unboximpl(), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(2)));
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == companion3.getEmpty()) {
                    mutableState = mutableState2;
                    objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.m6f
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return QuickCheckupChartKt.r(mutableState, (LayoutCoordinates) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    mutableState = mutableState2;
                }
                BoxKt.Box(OnGloballyPositionedModifierKt.onGloballyPositioned(modifierM201backgroundbw27NRU, (Function1) objRememberedValue2), composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
                f3 = f8;
                f2 = fMo301toDpu2uoSUM;
                i3 = 0;
            } else {
                rowScopeInstance = rowScopeInstance2;
                companion = companion4;
                mutableState = mutableState2;
                c2 = 2;
                composerStartRestartGroup.startReplaceGroup(566444549);
                f2 = fMo301toDpu2uoSUM;
                f3 = f8;
                i3 = 0;
                BoxKt.Box(BackgroundKt.m201backgroundbw27NRU(SizeKt.fillMaxHeight$default(SizeKt.m608width3ABfNKs(companion, f2), 0.0f, 1, null), ((Color) CollectionsKt.first((List) barColors)).m2069unboximpl(), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(2))), composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            float f9 = 6;
            Modifier.Companion companion7 = companion;
            final MutableState mutableState3 = mutableState;
            float f10 = f2;
            TextKt.m1514Text4IGK_g((String) CollectionsKt.first((List) valueStrs), PaddingKt.m558paddingqDBjuR0$default(companion7, Dp.m4370constructorimpl(f9), 0.0f, 0.0f, 0.0f, 14, null), ((Color) CollectionsKt.first((List) valueColors)).m2069unboximpl(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.e(composerStartRestartGroup, i3), composerStartRestartGroup, 48, 0, 65528);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            TextKt.m1514Text4IGK_g((String) CollectionsKt.last((List) titles), PaddingKt.m558paddingqDBjuR0$default(companion7, 0.0f, Dp.m4370constructorimpl(f7), 0.0f, 0.0f, 13, null), ((Color) CollectionsKt.last((List) titleColors)).m2069unboximpl(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.e(composerStartRestartGroup, 0), composerStartRestartGroup, 48, 0, 65528);
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(SizeKt.m589height3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion7, 0.0f, Dp.m4370constructorimpl(f3), 0.0f, 0.0f, 13, null), Dp.m4370constructorimpl(f6)), 0.0f, 1, null);
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement.getStart(), companion5.getTop(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor3 = companion6.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default2);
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
            Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRowMeasurePolicy2, companion6.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion6.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion6.getSetCompositeKeyHash();
            if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            if (z) {
                companion2 = companion7;
                composerStartRestartGroup.startReplaceGroup(-2066624867);
                i4 = 0;
                BoxKt.Box(BackgroundKt.m201backgroundbw27NRU(SizeKt.fillMaxHeight$default(SizeKt.m608width3ABfNKs(companion2, f10), 0.0f, 1, null), ((Color) CollectionsKt.last((List) barColors)).m2069unboximpl(), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(2))), composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-2066969122);
                companion2 = companion7;
                Modifier modifierM201backgroundbw27NRU2 = BackgroundKt.m201backgroundbw27NRU(SizeKt.fillMaxHeight$default(RowScope.weight$default(rowScopeInstance, companion7, 1.0f, false, 2, null), 0.0f, 1, null), ((Color) CollectionsKt.last((List) barColors)).m2069unboximpl(), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(2)));
                Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == companion3.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.oplus.aiunit.vision.n6f
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return QuickCheckupChartKt.s(mutableState3, (LayoutCoordinates) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                BoxKt.Box(OnGloballyPositionedModifierKt.onGloballyPositioned(modifierM201backgroundbw27NRU2, (Function1) objRememberedValue3), composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
                i4 = 0;
            }
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g((String) CollectionsKt.last((List) valueStrs), PaddingKt.m558paddingqDBjuR0$default(companion2, Dp.m4370constructorimpl(f9), 0.0f, 0.0f, 0.0f, 14, null), ((Color) CollectionsKt.last((List) valueColors)).m2069unboximpl(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.e(composerStartRestartGroup, i4), composer2, 48, 0, 65528);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.o6f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuickCheckupChartKt.t(titles, titleColors, barColors, values, valueStrs, valueColors, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final float p(MutableState<Float> mutableState) {
        return mutableState.getValue().floatValue();
    }

    public static final void q(MutableState<Float> mutableState, float f2) {
        mutableState.setValue(Float.valueOf(f2));
    }

    public static final Unit r(MutableState mutableState, LayoutCoordinates it) {
        Intrinsics.checkNotNullParameter(it, "it");
        q(mutableState, LayoutCoordinatesKt.boundsInParent(it).getWidth());
        return Unit.INSTANCE;
    }

    public static final Unit s(MutableState mutableState, LayoutCoordinates it) {
        Intrinsics.checkNotNullParameter(it, "it");
        q(mutableState, LayoutCoordinatesKt.boundsInParent(it).getWidth());
        return Unit.INSTANCE;
    }

    public static final Unit t(List list, List list2, List list3, List list4, List list5, List list6, int i, Composer composer, int i2) {
        o(list, list2, list3, list4, list5, list6, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ca  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void u(@NotNull final MultipleSignsAnalysis analysis, @Nullable Composer composer, final int i) {
        int i2;
        long jLongValue;
        long j;
        String strD;
        Composer composer2;
        Object next;
        Long l;
        Long l2;
        Long l3;
        Long l4;
        Object next2;
        Long l5;
        Long l6;
        Intrinsics.checkNotNullParameter(analysis, "analysis");
        Composer composerStartRestartGroup = composer.startRestartGroup(-851849991);
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changedInstance(analysis) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-851849991, i2, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.SleepAnalysisHRChart (QuickCheckupChart.kt:325)");
            }
            long jColorResource = ColorResources_androidKt.colorResource(R$color.lib_ui_black, composerStartRestartGroup, 0);
            final Ref.LongRef longRef = new Ref.LongRef();
            final Ref.LongRef longRef2 = new Ref.LongRef();
            Ref.LongRef longRef3 = new Ref.LongRef();
            Ref.LongRef longRef4 = new Ref.LongRef();
            List<SignsData> details = analysis.getDetails();
            if (details != null) {
                Iterator<T> it = details.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it.next();
                    Integer type = ((SignsData) next2).getType();
                    int type2 = DataType.SCORE.getType();
                    if (type != null && type.intValue() == type2) {
                        break;
                    }
                }
                SignsData signsData = (SignsData) next2;
                if (signsData != null) {
                    List<Long> values = signsData.getValues();
                    long jLongValue2 = (values == null || (l6 = (Long) CollectionsKt.lastOrNull((List) values)) == null) ? 0L : l6.longValue();
                    List<Long> values2 = signsData.getValues();
                    jLongValue = (values2 == null || (l5 = (Long) CollectionsKt.getOrNull(values2, signsData.getValues().size() - 2)) == null) ? 0L : l5.longValue();
                    Unit unit = Unit.INSTANCE;
                    j = jLongValue2;
                } else {
                    jLongValue = 0;
                    j = 0;
                }
                List<SignsData> details2 = analysis.getDetails();
                if (details2 != null) {
                    Iterator<T> it2 = details2.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                        Integer type3 = ((SignsData) next).getType();
                        int type4 = DataType.SPORTS_HR.getType();
                        if (type3 != null && type3.intValue() == type4) {
                            break;
                        }
                    }
                    SignsData signsData2 = (SignsData) next;
                    if (signsData2 != null) {
                        List<Long> values3 = signsData2.getValues();
                        longRef.element = (values3 == null || (l4 = (Long) CollectionsKt.lastOrNull((List) values3)) == null) ? 0L : l4.longValue();
                        List<Long> timeList = signsData2.getTimeList();
                        longRef3.element = ((timeList == null || (l3 = (Long) CollectionsKt.lastOrNull((List) timeList)) == null) ? 0L : l3.longValue()) * 1000;
                        List<Long> values4 = signsData2.getValues();
                        longRef2.element = (values4 == null || (l2 = (Long) CollectionsKt.getOrNull(values4, signsData2.getValues().size() - 2)) == null) ? 0L : l2.longValue();
                        List<Long> timeList2 = signsData2.getTimeList();
                        longRef4.element = ((timeList2 == null || (l = (Long) CollectionsKt.getOrNull(timeList2, signsData2.getTimeList().size() - 2)) == null) ? 0L : l.longValue()) * 1000;
                        Unit unit2 = Unit.INSTANCE;
                    }
                }
                long j2 = j - jLongValue;
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                Composer.Companion companion = Composer.INSTANCE;
                T t = objRememberedValue;
                if (objRememberedValue == companion.getEmpty()) {
                    MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                    t = mutableStateMutableStateOf$default;
                }
                objectRef.element = t;
                final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                T t2 = objRememberedValue2;
                if (objRememberedValue2 == companion.getEmpty()) {
                    MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default2);
                    t2 = mutableStateMutableStateOf$default2;
                }
                objectRef2.element = t2;
                EffectsKt.LaunchedEffect(Unit.INSTANCE, new QuickCheckupChartKt$SleepAnalysisHRChart$5(objectRef, longRef3, objectRef2, longRef4, null), composerStartRestartGroup, 6);
                Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == companion.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.oplus.aiunit.vision.s6f
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Float.valueOf(QuickCheckupChartKt.v(longRef, objectRef));
                        }
                    });
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                State state = (State) objRememberedValue3;
                Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == companion.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.oplus.aiunit.vision.t6f
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Float.valueOf(QuickCheckupChartKt.x(longRef2, objectRef2));
                        }
                    });
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                State state2 = (State) objRememberedValue4;
                Modifier.Companion companion2 = Modifier.INSTANCE;
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion2, 0.0f, 1, null);
                composerStartRestartGroup.startReplaceableGroup(-483455358);
                Arrangement arrangement = Arrangement.INSTANCE;
                Arrangement.Vertical top = arrangement.getTop();
                Alignment.Companion companion3 = Alignment.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion3.getStart(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor = companion4.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default);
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
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion4.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion4.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion4.getSetCompositeKeyHash();
                if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(j2 > 0 ? R$string.health_cardiovascular_sleep_last_day_score_change : R$string.health_cardiovascular_sleep_last_day_score_change_divide, new Object[]{String.valueOf(Math.abs(j2))}, composerStartRestartGroup, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.f(composerStartRestartGroup, 0), composerStartRestartGroup, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
                float f2 = 16;
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.health_cardiovascular_sleep_last_day_score, composerStartRestartGroup, 0), PaddingKt.m558paddingqDBjuR0$default(companion2, 0.0f, Dp.m4370constructorimpl(f2), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.d(composerStartRestartGroup, 0), composerStartRestartGroup, 48, 0, 65532);
                Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(companion2, 0.0f, Dp.m4370constructorimpl(f2), 0.0f, 0.0f, 13, null);
                composerStartRestartGroup.startReplaceableGroup(693286680);
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), companion3.getTop(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor2 = companion4.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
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
                TextKt.m1514Text4IGK_g(String.valueOf(j), rowScopeInstance.alignByBaseline(companion2), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.h(false, composerStartRestartGroup, 6), composerStartRestartGroup, 0, 0, 65532);
                float f3 = 4;
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.health_cardiovascular_60s_sleep_score_unit, composerStartRestartGroup, 0), PaddingKt.m558paddingqDBjuR0$default(rowScopeInstance.alignByBaseline(companion2), Dp.m4370constructorimpl(f3), 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.g(false, composerStartRestartGroup, 6), composerStartRestartGroup, 0, 0, 65532);
                ImageKt.Image(PainterResources_androidKt.painterResource(j2 >= 0 ? R$drawable.health_insight_increase_icon : R$drawable.health_insight_decrease_icon, composerStartRestartGroup, 0), "", rowScopeInstance.alignByBaseline(SizeKt.m603size3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(rowScopeInstance.align(companion2, companion3.getBottom()), Dp.m4370constructorimpl(2), 0.0f, 0.0f, Dp.m4370constructorimpl(8), 6, null), Dp.m4370constructorimpl(f2))), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                long jM2058copywmQWz5c$default = Color.m2058copywmQWz5c$default(jColorResource, 0.02f, 0.0f, 0.0f, 0.0f, 14, null);
                float f4 = 12;
                Modifier modifierM557paddingqDBjuR0 = PaddingKt.m557paddingqDBjuR0(BackgroundKt.m201backgroundbw27NRU(SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(companion2, 0.0f, Dp.m4370constructorimpl(f2), 0.0f, 0.0f, 13, null), 0.0f, 1, null), jM2058copywmQWz5c$default, RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f4))), Dp.m4370constructorimpl(f4), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(15), Dp.m4370constructorimpl(f2));
                composerStartRestartGroup.startReplaceableGroup(-483455358);
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion3.getStart(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor3 = companion4.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierM557paddingqDBjuR0);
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
                Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyColumnMeasurePolicy2, companion4.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion4.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion4.getSetCompositeKeyHash();
                if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.health_cardiovascular_sleep_last_day_hr, new Object[]{String.valueOf(longRef.element)}, composerStartRestartGroup, 0), (Modifier) null, jColorResource, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.e(composerStartRestartGroup, 0), composerStartRestartGroup, 0, 0, 65530);
                J(PaddingKt.m558paddingqDBjuR0$default(companion2, 0.0f, Dp.m4370constructorimpl(f3), 0.0f, 0.0f, 13, null), CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4294961448L)), Color.m2049boximpl(ColorKt.Color(4294951972L)), Color.m2049boximpl(ColorKt.Color(4294937625L)), Color.m2049boximpl(ColorKt.Color(4294927154L)), Color.m2049boximpl(ColorKt.Color(4293999419L))}), jColorResource, jM2058copywmQWz5c$default, w(state), composerStartRestartGroup, 54, 0);
                wv8 wv8Var = wv8.a;
                if (Intrinsics.areEqual(wv8Var.i(longRef4.element).plusDays(1L), wv8Var.i(longRef3.element))) {
                    composerStartRestartGroup.startReplaceGroup(-402262783);
                    strD = StringResources_androidKt.stringResource(R$string.health_cardiovascular_60s_date_time_day_before_lastday, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-402142658);
                    composerStartRestartGroup.endReplaceGroup();
                    strD = op9.d(longRef4.element, "MMMd");
                }
                int i3 = R$string.health_cardiovascular_sleep_old_day_hr;
                Intrinsics.checkNotNull(strD);
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(i3, new Object[]{strD, String.valueOf(longRef2.element)}, composerStartRestartGroup, 0), PaddingKt.m558paddingqDBjuR0$default(companion2, 0.0f, Dp.m4370constructorimpl(10), 0.0f, 0.0f, 13, null), Color.m2058copywmQWz5c$default(jColorResource, 0.58f, 0.0f, 0.0f, 0.0f, 14, null), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.e(composerStartRestartGroup, 0), composerStartRestartGroup, 48, 0, 65528);
                J(PaddingKt.m558paddingqDBjuR0$default(companion2, 0.0f, Dp.m4370constructorimpl(f3), 0.0f, 0.0f, 13, null), CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4291875024L)), Color.m2049boximpl(ColorKt.Color(4291217094L)), Color.m2049boximpl(ColorKt.Color(4290559164L)), Color.m2049boximpl(ColorKt.Color(4289703855L)), Color.m2049boximpl(ColorKt.Color(4288980132L))}), Color.m2058copywmQWz5c$default(jColorResource, 0.58f, 0.0f, 0.0f, 0.0f, 14, null), jM2058copywmQWz5c$default, y(state2), composerStartRestartGroup, 54, 0);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composer2 = composerStartRestartGroup;
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(j2 > 0 ? R$string.health_cardiovascular_sleep_hr_hint : R$string.health_cardiovascular_sleep_in_time_hint, composerStartRestartGroup, 0), PaddingKt.m558paddingqDBjuR0$default(companion2, 0.0f, Dp.m4370constructorimpl(f4), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.d(composerStartRestartGroup, 0), composer2, 48, 0, 65532);
                composer2.endReplaceableGroup();
                composer2.endNode();
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.u6f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuickCheckupChartKt.z(analysis, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final float v(Ref.LongRef longRef, Ref.ObjectRef objectRef) {
        f2b.c("SleepAnalysisHRChart", "derived lastDayHr=" + longRef.element);
        if (((List) ((MutableState) objectRef.element).getValue()).size() < 2) {
            return 0.5f;
        }
        List list = (List) ((MutableState) objectRef.element).getValue();
        return (longRef.element - ((Number) CollectionsKt.first(list)).floatValue()) / (((Number) CollectionsKt.last(list)).floatValue() - ((Number) CollectionsKt.first(list)).floatValue());
    }

    public static final float w(State<Float> state) {
        return state.getValue().floatValue();
    }

    public static final float x(Ref.LongRef longRef, Ref.ObjectRef objectRef) {
        f2b.c("SleepAnalysisHRChart", "derived olderDayHr=" + longRef.element);
        if (((List) ((MutableState) objectRef.element).getValue()).size() < 2) {
            return 0.5f;
        }
        List list = (List) ((MutableState) objectRef.element).getValue();
        return (longRef.element - ((Number) CollectionsKt.first(list)).floatValue()) / (((Number) CollectionsKt.last(list)).floatValue() - ((Number) CollectionsKt.first(list)).floatValue());
    }

    public static final float y(State<Float> state) {
        return state.getValue().floatValue();
    }

    public static final Unit z(MultipleSignsAnalysis multipleSignsAnalysis, int i, Composer composer, int i2) {
        u(multipleSignsAnalysis, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
