package com.heytap.health.cardiovascular.ui.quicklycheckdetailv2;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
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
import androidx.compose.ui.geometry.CornerRadiusKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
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
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.constraintlayout.compose.ConstrainScope;
import androidx.constraintlayout.compose.ConstrainedLayoutReference;
import androidx.constraintlayout.compose.ConstraintLayoutBaseScope;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.Measurer;
import androidx.constraintlayout.compose.ToolingUtilsKt;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.profileinstaller.ProfileVerifier;
import com.heytap.health.base.R$color;
import com.heytap.health.cardiovascular.ui.quicklycheckdetailv2.QuickCheckupV2ChartComposeKt;
import com.heytap.health.protocol.userinfo.UserInfoProto$UserInfoCmdId;
import com.heytap.wearable.support.watchface.common.utils.SysFontMode;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.MultiProgressBarBean;
import com.oplus.aiunit.vision.f2b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001aO\u0010\u0014\u001a\u00020\u0004*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0011H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001aõ\u0001\u0010*\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\"\u0010\u0018\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r0\u0016j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r`\u00172\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\r0\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\n2$\u0010!\u001a \u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\n0 0\u001f2\u0018\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00110\u001f2\u0016\b\u0002\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0011\u0018\u00010#2\u0018\u0010%\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n0\u001f2 \b\u0002\u0010)\u001a\u001a\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u0004\u0018\u00010#¢\u0006\u0002\b'¢\u0006\u0002\b(H\u0007¢\u0006\u0004\b*\u0010+\u001a\u009f\u0002\u0010/\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002>\u0010,\u001a:\u0012\u0004\u0012\u00020\b\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\r0 0\u0016j\u001c\u0012\u0004\u0012\u00020\b\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\r0 `\u00172\u0006\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\r0\u00192\b\u0010-\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001d\u001a\u00020\u001b2$\u0010!\u001a \u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\n0 0\u001f2\u0018\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00110\u001f2\u0018\u0010%\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n0\u001f2 \b\u0002\u0010)\u001a\u001a\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u0004\u0018\u00010#¢\u0006\u0002\b'¢\u0006\u0002\b(2 \b\u0002\u0010.\u001a\u001a\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u0004\u0018\u00010#¢\u0006\u0002\b'¢\u0006\u0002\b(H\u0007¢\u0006\u0004\b/\u00100\u001aC\u00108\u001a\u00020\u0004*\u0002012\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u00020\u000f2\u0006\u00105\u001a\u00020\r2\u0006\u00106\u001a\u00020\b2\u000e\b\u0002\u00107\u001a\b\u0012\u0004\u0012\u00020\r0\u0019H\u0002¢\u0006\u0004\b8\u00109¨\u0006<²\u0006\u000e\u0010;\u001a\u00020:8\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lcom/oplus/aiunit/vision/vkc;", "bean", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroidx/compose/ui/Modifier;Lcom/oplus/aiunit/vision/vkc;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/foundation/layout/RowScope;", "", "index", "", "isStart", "isEnd", "", "weight", "Landroidx/compose/ui/graphics/Color;", "color", "", "label", "endLabel", "k", "(Landroidx/compose/foundation/layout/RowScope;IZZFJLjava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "lineData", "", "levelList", "Landroidx/compose/ui/unit/Dp;", "chartHeight", "paddingEnd", "needVerticalLine", "Lkotlin/Function2;", "Lkotlin/Pair;", "xLabelFormatter", "yLabelFormatter", "Lkotlin/Function1;", "pointLabelFormatter", "isRisk", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "cusYColumContent", "r", "(Landroidx/compose/ui/Modifier;Ljava/util/LinkedHashMap;Ljava/util/List;FFZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "barData", "baseLine", "cusBottomUIContent", "o", "(Landroidx/compose/ui/Modifier;Ljava/util/LinkedHashMap;FLjava/util/List;Ljava/lang/Float;FLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Landroidx/compose/ui/geometry/Size;", "size", "gridLineColor", "chartStrokePx", "verticalLineCount", "yValueList", "u", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JJFILjava/util/List;)V", "Landroidx/compose/ui/unit/IntSize;", "bottomBoxSize", "cardiovascular_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQuickCheckupV2ChartCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuickCheckupV2ChartCompose.kt\ncom/heytap/health/cardiovascular/ui/quicklycheckdetailv2/QuickCheckupV2ChartComposeKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 ConstraintLayout.kt\nandroidx/constraintlayout/compose/ConstraintLayoutKt\n+ 9 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 10 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 11 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 12 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 13 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 14 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 15 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 16 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 17 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,883:1\n68#2,6:884\n74#2:918\n78#2:995\n68#2,6:1037\n74#2:1071\n78#2:1099\n67#2,7:1142\n74#2:1177\n78#2:1234\n67#2,7:1321\n74#2:1356\n78#2:1414\n67#2,7:1501\n74#2:1536\n78#2:1551\n68#2,6:1565\n74#2:1599\n78#2:1645\n78#3,11:890\n78#3,11:926\n91#3:958\n91#3:994\n78#3,11:1007\n78#3,11:1043\n91#3:1098\n91#3:1103\n78#3,11:1113\n78#3,11:1149\n78#3,11:1184\n91#3:1219\n91#3:1233\n78#3,11:1242\n91#3:1277\n91#3:1282\n78#3,11:1292\n78#3,11:1328\n78#3,11:1363\n91#3:1398\n91#3:1413\n78#3,11:1422\n91#3:1457\n91#3:1462\n78#3,11:1472\n78#3,11:1508\n91#3:1550\n78#3,11:1571\n78#3,11:1607\n91#3:1639\n91#3:1644\n91#3:1649\n456#4,8:901\n464#4,3:915\n456#4,8:937\n464#4,3:951\n467#4,3:955\n25#4:964\n467#4,3:991\n456#4,8:1018\n464#4,3:1032\n456#4,8:1054\n464#4,3:1068\n467#4,3:1095\n467#4,3:1100\n456#4,8:1124\n464#4,3:1138\n456#4,8:1160\n464#4,3:1174\n456#4,8:1195\n464#4,3:1209\n467#4,3:1216\n467#4,3:1230\n456#4,8:1253\n464#4,3:1267\n467#4,3:1274\n467#4,3:1279\n456#4,8:1303\n464#4,3:1317\n456#4,8:1339\n464#4,3:1353\n456#4,8:1374\n464#4,3:1388\n467#4,3:1395\n467#4,3:1410\n456#4,8:1433\n464#4,3:1447\n467#4,3:1454\n467#4,3:1459\n456#4,8:1483\n464#4,3:1497\n456#4,8:1519\n464#4,3:1533\n467#4,3:1547\n456#4,8:1582\n464#4,3:1596\n456#4,8:1618\n464#4,3:1632\n467#4,3:1636\n467#4,3:1641\n467#4,3:1646\n3737#5,6:909\n3737#5,6:945\n3737#5,6:1026\n3737#5,6:1062\n3737#5,6:1132\n3737#5,6:1168\n3737#5,6:1203\n3737#5,6:1261\n3737#5,6:1311\n3737#5,6:1347\n3737#5,6:1382\n3737#5,6:1441\n3737#5,6:1491\n3737#5,6:1527\n3737#5,6:1590\n3737#5,6:1626\n154#6:919\n154#6:996\n154#6:997\n154#6:998\n154#6:999\n154#6:1000\n154#6:1036\n154#6:1072\n154#6:1087\n154#6:1094\n154#6:1105\n154#6:1106\n164#6:1223\n154#6:1235\n154#6:1284\n154#6:1285\n164#6:1401\n154#6:1403\n154#6:1415\n154#6:1464\n154#6:1465\n164#6:1538\n154#6:1540\n154#6:1558\n154#6:1679\n154#6:1681\n154#6:1685\n154#6:1686\n154#6:1687\n164#6:1688\n154#6:1689\n164#6:1693\n164#6:1694\n154#6:1695\n87#7,6:920\n93#7:954\n97#7:959\n87#7,6:1236\n93#7:1270\n97#7:1278\n87#7,6:1416\n93#7:1450\n97#7:1458\n87#7,6:1601\n93#7:1635\n97#7:1640\n73#8,4:960\n77#8,20:971\n955#9,6:965\n1225#9,6:1073\n1225#9,6:1080\n1225#9,6:1088\n1225#9,6:1224\n1225#9,6:1404\n1225#9,6:1541\n1225#9,6:1552\n1225#9,6:1559\n74#10,6:1001\n80#10:1035\n84#10:1104\n74#10,6:1107\n80#10:1141\n74#10,6:1178\n80#10:1212\n84#10:1220\n84#10:1283\n74#10,6:1286\n80#10:1320\n74#10,6:1357\n80#10:1391\n84#10:1399\n84#10:1463\n74#10,6:1466\n80#10:1500\n84#10:1650\n77#11:1079\n77#11:1221\n77#11:1400\n77#11:1402\n77#11:1537\n77#11:1539\n77#11:1600\n64#12:1086\n1878#13,3:1213\n1878#13,3:1271\n1878#13,3:1392\n1878#13,3:1451\n1878#13,3:1651\n1869#13,2:1654\n1878#13,3:1656\n1869#13:1659\n1870#13:1676\n1878#13,2:1677\n1880#13:1682\n1878#13,2:1683\n1880#13:1690\n1878#13,2:1691\n1880#13:1696\n1563#13:1699\n1634#13,3:1700\n1869#13,2:1703\n1#14:1222\n234#15,5:1660\n262#15,11:1665\n246#15:1680\n216#16,2:1697\n81#17:1705\n107#17,2:1706\n*S KotlinDebug\n*F\n+ 1 QuickCheckupV2ChartCompose.kt\ncom/heytap/health/cardiovascular/ui/quicklycheckdetailv2/QuickCheckupV2ChartComposeKt\n*L\n81#1:884,6\n81#1:918\n81#1:995\n155#1:1037,6\n155#1:1071\n155#1:1099\n243#1:1142,7\n243#1:1177\n243#1:1234\n454#1:1321,7\n454#1:1356\n454#1:1414\n605#1:1501,7\n605#1:1536\n605#1:1551\n691#1:1565,6\n691#1:1599\n691#1:1645\n81#1:890,11\n83#1:926,11\n83#1:958\n81#1:994\n143#1:1007,11\n155#1:1043,11\n155#1:1098\n143#1:1103\n237#1:1113,11\n243#1:1149,11\n245#1:1184,11\n245#1:1219\n243#1:1233\n408#1:1242,11\n408#1:1277\n237#1:1282\n448#1:1292,11\n454#1:1328,11\n456#1:1363,11\n456#1:1398\n454#1:1413\n559#1:1422,11\n559#1:1457\n448#1:1462\n599#1:1472,11\n605#1:1508,11\n605#1:1550\n691#1:1571,11\n715#1:1607,11\n715#1:1639\n691#1:1644\n599#1:1649\n81#1:901,8\n81#1:915,3\n83#1:937,8\n83#1:951,3\n83#1:955,3\n112#1:964\n81#1:991,3\n143#1:1018,8\n143#1:1032,3\n155#1:1054,8\n155#1:1068,3\n155#1:1095,3\n143#1:1100,3\n237#1:1124,8\n237#1:1138,3\n243#1:1160,8\n243#1:1174,3\n245#1:1195,8\n245#1:1209,3\n245#1:1216,3\n243#1:1230,3\n408#1:1253,8\n408#1:1267,3\n408#1:1274,3\n237#1:1279,3\n448#1:1303,8\n448#1:1317,3\n454#1:1339,8\n454#1:1353,3\n456#1:1374,8\n456#1:1388,3\n456#1:1395,3\n454#1:1410,3\n559#1:1433,8\n559#1:1447,3\n559#1:1454,3\n448#1:1459,3\n599#1:1483,8\n599#1:1497,3\n605#1:1519,8\n605#1:1533,3\n605#1:1547,3\n691#1:1582,8\n691#1:1596,3\n715#1:1618,8\n715#1:1632,3\n715#1:1636,3\n691#1:1641,3\n599#1:1646,3\n81#1:909,6\n83#1:945,6\n143#1:1026,6\n155#1:1062,6\n237#1:1132,6\n243#1:1168,6\n245#1:1203,6\n408#1:1261,6\n448#1:1311,6\n454#1:1347,6\n456#1:1382,6\n559#1:1441,6\n599#1:1491,6\n605#1:1527,6\n691#1:1590,6\n715#1:1626,6\n86#1:919\n134#1:996\n135#1:997\n137#1:998\n139#1:999\n141#1:1000\n150#1:1036\n163#1:1072\n185#1:1087\n198#1:1094\n239#1:1105\n240#1:1106\n273#1:1223\n411#1:1235\n450#1:1284\n451#1:1285\n484#1:1401\n485#1:1403\n562#1:1415\n601#1:1464\n602#1:1465\n607#1:1538\n608#1:1540\n693#1:1558\n363#1:1679\n380#1:1681\n397#1:1685\n398#1:1686\n400#1:1687\n401#1:1688\n401#1:1689\n539#1:1693\n540#1:1694\n540#1:1695\n83#1:920,6\n83#1:954\n83#1:959\n408#1:1236,6\n408#1:1270\n408#1:1278\n559#1:1416,6\n559#1:1450\n559#1:1458\n715#1:1601,6\n715#1:1635\n715#1:1640\n112#1:960,4\n112#1:971,20\n112#1:965,6\n167#1:1073,6\n169#1:1080,6\n186#1:1088,6\n280#1:1224,6\n492#1:1404,6\n614#1:1541,6\n689#1:1552,6\n694#1:1559,6\n143#1:1001,6\n143#1:1035\n143#1:1104\n237#1:1107,6\n237#1:1141\n245#1:1178,6\n245#1:1212\n245#1:1220\n237#1:1283\n448#1:1286,6\n448#1:1320\n456#1:1357,6\n456#1:1391\n456#1:1399\n448#1:1463\n599#1:1466,6\n599#1:1500\n599#1:1650\n168#1:1079\n273#1:1221\n484#1:1400\n485#1:1402\n607#1:1537\n608#1:1539\n712#1:1600\n184#1:1086\n256#1:1213,3\n413#1:1271,3\n467#1:1392,3\n564#1:1451,3\n765#1:1651,3\n781#1:1654,2\n826#1:1656,3\n844#1:1659\n844#1:1676\n317#1:1677,2\n317#1:1682\n393#1:1683,2\n393#1:1690\n519#1:1691,2\n519#1:1696\n660#1:1699\n660#1:1700,3\n677#1:1703,2\n853#1:1660,5\n853#1:1665,11\n369#1:1680\n648#1:1697,2\n689#1:1705\n689#1:1706,2\n*E\n"})
/* loaded from: classes8.dex */
public final class QuickCheckupV2ChartComposeKt {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Function1<ConstrainScope, Unit> {
        public final /* synthetic */ ConstraintLayoutBaseScope.VerticalAnchor i;

        public a(ConstraintLayoutBaseScope.VerticalAnchor verticalAnchor) {
            this.i = verticalAnchor;
        }

        public final void a(ConstrainScope constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            ConstraintLayoutBaseScope.VerticalAnchor verticalAnchor = this.i;
            ConstrainScope.m4631linkTo8ZKsbrE$default(constrainAs, verticalAnchor, verticalAnchor, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 124, (Object) null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void i(@NotNull final Modifier modifier, @NotNull final MultiProgressBarBean bean, @Nullable Composer composer, final int i) {
        int i2;
        final MultiProgressBarBean multiProgressBarBean;
        int i3;
        String strInvoke;
        Integer num;
        Integer num2;
        Float f;
        int i4 = 1;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(bean, "bean");
        Composer composerStartRestartGroup = composer.startRestartGroup(-745078257);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(bean) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            multiProgressBarBean = bean;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-745078257, i2, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetailv2.MultiProgressBar (QuickCheckupV2ChartCompose.kt:77)");
            }
            boolean z = false;
            final long jColorResource = ColorResources_androidKt.colorResource(R$color.lib_base_card_white_bg, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            Alignment.Companion companion = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifier);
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
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m4370constructorimpl(3), 0.0f, 0.0f, 13, null);
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), companion.getTop(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion2.getConstructor();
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
            int size = bean.g().size();
            int i5 = size - 1;
            composerStartRestartGroup.startReplaceGroup(1838672945);
            int i6 = 0;
            while (i6 < i5) {
                boolean z2 = i6 == 0 ? i4 : z;
                boolean z3 = i6 == size + (-2) ? i4 : z;
                List<Float> listH = bean.h();
                float fFloatValue = (listH == null || (f = (Float) CollectionsKt.getOrNull(listH, i6)) == null) ? 1.0f : f.floatValue();
                Color color = (Color) CollectionsKt.getOrNull(bean.c(), i6);
                long jM2069unboximpl = color != null ? color.m2069unboximpl() : Color.INSTANCE.m2094getTransparent0d7_KjU();
                Object orNull = CollectionsKt.getOrNull(bean.f(), i6);
                Boolean bool = Boolean.TRUE;
                if (!Intrinsics.areEqual(orNull, bool) || (num2 = (Integer) CollectionsKt.getOrNull(bean.g(), i6)) == null) {
                    i3 = i4;
                    strInvoke = null;
                } else {
                    i3 = i4;
                    strInvoke = bean.d().invoke(Integer.valueOf(num2.intValue()));
                }
                Composer composer2 = composerStartRestartGroup;
                k(rowScopeInstance, i6, z2, z3, fFloatValue, jM2069unboximpl, strInvoke, (z3 == 0 || !Intrinsics.areEqual(CollectionsKt.lastOrNull((List) bean.f()), bool) || (num = (Integer) CollectionsKt.lastOrNull((List) bean.g())) == null) ? null : bean.d().invoke(Integer.valueOf(num.intValue())), composer2, 6);
                composerStartRestartGroup = composer2;
                i6++;
                i4 = i3;
                z = false;
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i4, null);
            composerStartRestartGroup.startReplaceableGroup(-270267587);
            composerStartRestartGroup.startReplaceableGroup(-3687241);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion3 = Composer.INSTANCE;
            if (objRememberedValue == companion3.getEmpty()) {
                objRememberedValue = new Measurer();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            final Measurer measurer = (Measurer) objRememberedValue;
            composerStartRestartGroup.startReplaceableGroup(-3687241);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion3.getEmpty()) {
                objRememberedValue2 = new ConstraintLayoutScope();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceableGroup();
            final ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objRememberedValue2;
            composerStartRestartGroup.startReplaceableGroup(-3687241);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == companion3.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceableGroup();
            Pair<MeasurePolicy, Function0<Unit>> pairRememberConstraintLayoutMeasurePolicy = ConstraintLayoutKt.rememberConstraintLayoutMeasurePolicy(257, constraintLayoutScope, (MutableState<Boolean>) objRememberedValue3, measurer, composerStartRestartGroup, 4544);
            MeasurePolicy measurePolicyComponent1 = pairRememberConstraintLayoutMeasurePolicy.component1();
            final Function0<Unit> function0Component2 = pairRememberConstraintLayoutMeasurePolicy.component2();
            Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierFillMaxWidth$default, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.heytap.health.cardiovascular.ui.quicklycheckdetailv2.QuickCheckupV2ChartComposeKt$MultiProgressBar$lambda$5$$inlined$ConstraintLayout$1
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
            }, 1, null);
            final int i7 = 6;
            multiProgressBarBean = bean;
            LayoutKt.MultiMeasureLayout(modifierSemantics$default, ComposableLambdaKt.composableLambda(composerStartRestartGroup, -819894182, true, new Function2<Composer, Integer, Unit>() { // from class: com.heytap.health.cardiovascular.ui.quicklycheckdetailv2.QuickCheckupV2ChartComposeKt$MultiProgressBar$lambda$5$$inlined$ConstraintLayout$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num3) {
                    invoke(composer3, num3.intValue());
                    return Unit.INSTANCE;
                }

                @Composable
                public final void invoke(@Nullable Composer composer3, int i8) {
                    if (((i8 & 11) ^ 2) == 0 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                    constraintLayoutScope.reset();
                    ConstraintLayoutScope constraintLayoutScope2 = constraintLayoutScope;
                    composer3.startReplaceGroup(162720963);
                    ConstraintLayoutBaseScope.VerticalAnchor verticalAnchorCreateGuidelineFromStart = constraintLayoutScope2.createGuidelineFromStart(RangesKt.coerceIn(bean.getProgress(), 0.0f, 1.0f));
                    float f2 = 2;
                    Modifier modifierM201backgroundbw27NRU = BackgroundKt.m201backgroundbw27NRU(PaddingKt.m556paddingVpY3zN4$default(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.m605sizeVpY3zN4(Modifier.INSTANCE, Dp.m4370constructorimpl(8), Dp.m4370constructorimpl(18)), jColorResource, null, 2, null), Dp.m4370constructorimpl(f2), 0.0f, 2, null), ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.lib_ui_black, composer3, 0), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f2)));
                    ConstrainedLayoutReference constrainedLayoutReferenceCreateRef = constraintLayoutScope2.createRef();
                    boolean zChanged = composer3.changed(verticalAnchorCreateGuidelineFromStart);
                    Object objRememberedValue4 = composer3.rememberedValue();
                    if (zChanged || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = new QuickCheckupV2ChartComposeKt.a(verticalAnchorCreateGuidelineFromStart);
                        composer3.updateRememberedValue(objRememberedValue4);
                    }
                    BoxKt.Box(constraintLayoutScope2.constrainAs(modifierM201backgroundbw27NRU, constrainedLayoutReferenceCreateRef, (Function1) objRememberedValue4), composer3, 0);
                    composer3.endReplaceGroup();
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
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.z6f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuickCheckupV2ChartComposeKt.j(modifier, multiProgressBarBean, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit j(Modifier modifier, MultiProgressBarBean multiProgressBarBean, int i, Composer composer, int i2) {
        i(modifier, multiProgressBarBean, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void k(final RowScope rowScope, final int i, final boolean z, final boolean z2, final float f, final long j, final String str, final String str2, Composer composer, final int i2) {
        int i3;
        RoundedCornerShape roundedCornerShapeM823RoundedCornerShape0680j_4;
        Composer composer2;
        int i4;
        Modifier.Companion companion;
        int i5;
        int i6;
        Composer composerStartRestartGroup = composer.startRestartGroup(-497476966);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(rowScope) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i3 |= composerStartRestartGroup.changed(z2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= composerStartRestartGroup.changed(f) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= composerStartRestartGroup.changed(j) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= composerStartRestartGroup.changed(str) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= composerStartRestartGroup.changed(str2) ? 8388608 : 4194304;
        }
        if ((4793475 & i3) == 4793474 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-497476966, i3, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetailv2.MultiProgressBarEach (QuickCheckupV2ChartCompose.kt:130)");
            }
            float fM4370constructorimpl = Dp.m4370constructorimpl(z ? 0 : 1);
            float fM4370constructorimpl2 = Dp.m4370constructorimpl(z2 ? 0 : 1);
            if (z) {
                float f2 = 6;
                roundedCornerShapeM823RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m825RoundedCornerShapea9UjIt4$default(Dp.m4370constructorimpl(f2), 0.0f, 0.0f, Dp.m4370constructorimpl(f2), 6, null);
            } else if (z2) {
                float f3 = 6;
                roundedCornerShapeM823RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m825RoundedCornerShapea9UjIt4$default(0.0f, Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(f3), 0.0f, 9, null);
            } else {
                roundedCornerShapeM823RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(0));
            }
            Modifier.Companion companion2 = Modifier.INSTANCE;
            RoundedCornerShape roundedCornerShape = roundedCornerShapeM823RoundedCornerShape0680j_4;
            Modifier modifierWrapContentHeight$default = SizeKt.wrapContentHeight$default(RowScope.weight$default(rowScope, PaddingKt.m558paddingqDBjuR0$default(companion2, fM4370constructorimpl, 0.0f, fM4370constructorimpl2, 0.0f, 10, null), f, false, 2, null), null, false, 3, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            Arrangement.Vertical top = Arrangement.INSTANCE.getTop();
            Alignment.Companion companion3 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion3.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierWrapContentHeight$default);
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
            BoxKt.Box(BackgroundKt.m201backgroundbw27NRU(SizeKt.fillMaxWidth$default(SizeKt.m589height3ABfNKs(companion2, Dp.m4370constructorimpl(12)), 0.0f, 1, null), j, roundedCornerShape), composerStartRestartGroup, 0);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion2, 0.0f, 1, null);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion3.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion4.getConstructor();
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
            if (str != null) {
                composerStartRestartGroup.startReplaceGroup(746889143);
                if (z) {
                    composerStartRestartGroup.startReplaceGroup(746884524);
                    long sp = TextUnitKt.getSp(12);
                    long jM2058copywmQWz5c$default = Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.lib_ui_black, composerStartRestartGroup, 0), 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                    i5 = 12;
                    i4 = i3;
                    companion = companion2;
                    TextKt.m1514Text4IGK_g(str, PaddingKt.m558paddingqDBjuR0$default(companion2, 0.0f, Dp.m4370constructorimpl(6), 0.0f, 0.0f, 13, null), jM2058copywmQWz5c$default, sp, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ((i3 >> 18) & 14) | 3120, 0, 131056);
                    composer2 = composerStartRestartGroup;
                    composer2.endReplaceGroup();
                    i6 = 0;
                } else {
                    i4 = i3;
                    companion = companion2;
                    i5 = 12;
                    composerStartRestartGroup.startReplaceGroup(747246201);
                    Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                    Composer.Companion companion5 = Composer.INSTANCE;
                    if (objRememberedValue == companion5.getEmpty()) {
                        objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    final MutableState mutableState = (MutableState) objRememberedValue;
                    composerStartRestartGroup.startReplaceGroup(993939797);
                    final Density density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
                    Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == companion5.getEmpty()) {
                        objRememberedValue2 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.oplus.aiunit.vision.c7f
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return QuickCheckupV2ChartComposeKt.l(z2, density, mutableState);
                            }
                        });
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    State state = (State) objRememberedValue2;
                    composerStartRestartGroup.endReplaceGroup();
                    long sp2 = TextUnitKt.getSp(12);
                    long jM2058copywmQWz5c$default2 = Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.lib_ui_black, composerStartRestartGroup, 0), 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                    Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(OffsetKt.m515offsetVpY3zN4$default(companion, Dp.m4370constructorimpl(-((Dp) state.getValue()).m4384unboximpl()), 0.0f, 2, null), 0.0f, Dp.m4370constructorimpl(6), 0.0f, 0.0f, 13, null);
                    Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == companion5.getEmpty()) {
                        objRememberedValue3 = new Function1() { // from class: com.oplus.aiunit.vision.d7f
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return QuickCheckupV2ChartComposeKt.m(mutableState, (IntSize) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    i6 = 0;
                    TextKt.m1514Text4IGK_g(str, OnRemeasuredModifierKt.onSizeChanged(modifierM558paddingqDBjuR0$default, (Function1) objRememberedValue3), jM2058copywmQWz5c$default2, sp2, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ((i4 >> 18) & 14) | ConfigPackage.FRAME_SIZE_4, 0, 131056);
                    composer2 = composerStartRestartGroup;
                    composer2.endReplaceGroup();
                }
            } else {
                composer2 = composerStartRestartGroup;
                i4 = i3;
                companion = companion2;
                i5 = 12;
                i6 = 0;
                composer2.startReplaceGroup(740838811);
            }
            composer2.endReplaceGroup();
            if (!z2 || str2 == null) {
                composer2.startReplaceGroup(740838811);
            } else {
                composer2.startReplaceGroup(748362263);
                Composer composer3 = composer2;
                TextKt.m1514Text4IGK_g(str2, boxScopeInstance.align(PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(6), 0.0f, 0.0f, 13, null), companion3.getCenterEnd()), Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.lib_ui_black, composer2, i6), 0.3f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(i5), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, ((i4 >> 21) & 14) | ConfigPackage.FRAME_SIZE_4, 0, 131056);
                composer2 = composer3;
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
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.e7f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuickCheckupV2ChartComposeKt.n(rowScope, i, z, z2, f, j, str, str2, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Dp l(boolean z, Density density, MutableState mutableState) {
        return Dp.m4368boximpl(z ? density.mo302toDpu2uoSUM((((Number) mutableState.getValue()).intValue() * 2) / 3) : density.mo302toDpu2uoSUM(((Number) mutableState.getValue()).intValue() / 2));
    }

    public static final Unit m(MutableState mutableState, IntSize intSize) {
        mutableState.setValue(Integer.valueOf(IntSize.m4540getWidthimpl(intSize.getPackedValue())));
        return Unit.INSTANCE;
    }

    public static final Unit n(RowScope rowScope, int i, boolean z, boolean z2, float f, long j, String str, String str2, int i2, Composer composer, int i3) {
        k(rowScope, i, z, z2, f, j, str, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0506  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0510  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0512  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x05ac  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x05b8  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x05bc  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x05e9  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x062f  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x06d3  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x06dd  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0709  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0716  */
    /* JADX WARN: Removed duplicated region for block: B:219:? A[RETURN, SYNTHETIC] */
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void o(@Nullable Modifier modifier, @NotNull final LinkedHashMap<Integer, Pair<Float, Float>> barData, final float f, @NotNull final List<Float> levelList, @Nullable final Float f2, final float f3, @NotNull final Function2<? super Integer, ? super Float, Pair<String, Boolean>> xLabelFormatter, @NotNull final Function2<? super Integer, ? super Float, String> yLabelFormatter, @NotNull final Function2<? super Integer, ? super Float, Boolean> isRisk, @Nullable Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function3, @Nullable Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function32, @Nullable Composer composer, final int i, final int i2, final int i3) {
        Modifier modifier2;
        int i4;
        int i5;
        Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function33;
        int i6;
        int i7;
        Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function34;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        int currentCompositeKeyHash2;
        Composer composerM1583constructorimpl2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        int currentCompositeKeyHash3;
        Composer composerM1583constructorimpl3;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3;
        ColumnScopeInstance columnScopeInstance;
        Composer composer2;
        long j;
        ColumnScopeInstance columnScopeInstance2;
        Modifier modifierWeight$default;
        final long jColorResource;
        final float fMo305toPx0680j_4;
        final float fMo305toPx0680j_42;
        Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function35;
        Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function36;
        boolean zChanged;
        Object objRememberedValue;
        Function2<? super Integer, ? super Float, Pair<String, Boolean>> function2;
        Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function37;
        Object obj;
        Composer composer3;
        int i8;
        int currentCompositeKeyHash4;
        Composer composerM1583constructorimpl4;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4;
        final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function38;
        final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function39;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(barData, "barData");
        Intrinsics.checkNotNullParameter(levelList, "levelList");
        Intrinsics.checkNotNullParameter(xLabelFormatter, "xLabelFormatter");
        Intrinsics.checkNotNullParameter(yLabelFormatter, "yLabelFormatter");
        Intrinsics.checkNotNullParameter(isRisk, "isRisk");
        Composer composerStartRestartGroup = composer.startRestartGroup(965156638);
        int i9 = i3 & 1;
        if (i9 != 0) {
            i5 = i | 6;
            modifier2 = modifier;
            i4 = 3;
        } else {
            modifier2 = modifier;
            i4 = 3;
            i5 = (i & 6) == 0 ? i | (composerStartRestartGroup.changed(modifier2) ? 4 : 2) : i;
        }
        if ((i & 48) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(barData) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= composerStartRestartGroup.changed(f) ? 256 : 128;
        }
        if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(levelList) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i5 |= composerStartRestartGroup.changed(f2) ? 16384 : 8192;
        }
        if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            i5 |= composerStartRestartGroup.changed(f3) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(xLabelFormatter) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(yLabelFormatter) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(isRisk) ? 67108864 : 33554432;
        }
        int i10 = i3 & 512;
        if (i10 != 0) {
            i5 |= 805306368;
        } else if ((i & 805306368) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(function3) ? 536870912 : 268435456;
        }
        int i11 = i5;
        int i12 = 1024 & i3;
        if (i12 != 0) {
            i7 = i2 | 6;
            function33 = function32;
        } else {
            function33 = function32;
            if ((i2 & 6) != 0) {
                i6 = i2;
                if ((i11 & 306783379) != 306783378 && (i6 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
                    composerStartRestartGroup.skipToGroupEnd();
                    function39 = function3;
                    modifier3 = modifier2;
                    composer3 = composerStartRestartGroup;
                    function38 = function33;
                } else {
                    Modifier modifier4 = i9 == 0 ? Modifier.INSTANCE : modifier2;
                    function34 = i10 == 0 ? null : function3;
                    if (i12 != 0) {
                        function33 = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(965156638, i11, i6, "com.heytap.health.cardiovascular.ui.quicklycheckdetailv2.QuicklyCheckupV2BarChart (QuickCheckupV2ChartCompose.kt:444)");
                    }
                    long jColorResource2 = ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.lib_ui_black, composerStartRestartGroup, 0);
                    float f4 = 12;
                    Modifier modifier5 = modifier4;
                    Modifier modifierM555paddingVpY3zN4 = PaddingKt.m555paddingVpY3zN4(BackgroundKt.m201backgroundbw27NRU(modifier4, Color.m2058copywmQWz5c$default(jColorResource2, 0.02f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(10))), Dp.m4370constructorimpl(8), Dp.m4370constructorimpl(f4));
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
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM555paddingVpY3zN4);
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
                    ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceableGroup(733328855);
                    Modifier.Companion companion3 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion.getTopStart(), false, composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor2 = companion2.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(companion3);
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
                    int i13 = i6;
                    Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRememberBoxMeasurePolicy, companion2.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion2.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = companion2.getSetCompositeKeyHash();
                    if (!composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                        composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    Modifier modifierM608width3ABfNKs = SizeKt.m608width3ABfNKs(SizeKt.m589height3ABfNKs(BoxScopeInstance.INSTANCE.align(companion3, companion.getCenterEnd()), f), f3);
                    Alignment.Horizontal end = companion.getEnd();
                    composerStartRestartGroup.startReplaceableGroup(-483455358);
                    MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), end, composerStartRestartGroup, 48);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor3 = companion2.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierM608width3ABfNKs);
                    if (composerStartRestartGroup.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.useNode();
                    } else {
                        composerStartRestartGroup.createNode(constructor3);
                    }
                    composerM1583constructorimpl3 = Updater.m1583constructorimpl(composerStartRestartGroup);
                    Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyColumnMeasurePolicy2, companion2.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion2.getSetResolvedCompositionLocals());
                    setCompositeKeyHash3 = companion2.getSetCompositeKeyHash();
                    if (!composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                        composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    }
                    function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    if (function34 == null) {
                        composerStartRestartGroup.startReplaceGroup(1660994101);
                        function34.invoke(columnScopeInstance3, composerStartRestartGroup, Integer.valueOf(6 | ((i11 >> 24) & 112)));
                        composerStartRestartGroup.endReplaceGroup();
                        columnScopeInstance = columnScopeInstance3;
                        composer2 = composerStartRestartGroup;
                        j = jColorResource2;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1661112924);
                        int i14 = 0;
                        for (Object obj2 : CollectionsKt.asReversed(levelList)) {
                            int i15 = i14 + 1;
                            if (i14 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            float fFloatValue = ((Number) obj2).floatValue();
                            if (i14 == 0 || i14 == levelList.size() - 1) {
                                columnScopeInstance2 = columnScopeInstance3;
                                modifierWeight$default = Modifier.INSTANCE;
                            } else {
                                ColumnScopeInstance columnScopeInstance4 = columnScopeInstance3;
                                modifierWeight$default = ColumnScope.weight$default(columnScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null);
                                columnScopeInstance2 = columnScopeInstance4;
                            }
                            int i16 = i4;
                            Modifier modifierWrapContentHeight$default = SizeKt.wrapContentHeight$default(modifierWeight$default, null, false, i16, null);
                            String strInvoke = yLabelFormatter.invoke(Integer.valueOf(i14), Float.valueOf(fFloatValue));
                            int iM4263getEnde0LSkKk = TextAlign.INSTANCE.m4263getEnde0LSkKk();
                            Typeface typefaceCreate = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
                            Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
                            TextKt.m1514Text4IGK_g(strInvoke, modifierWrapContentHeight$default, Color.m2058copywmQWz5c$default(jColorResource2, 0.4f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(8), (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate), 0L, (TextDecoration) null, TextAlign.m4255boximpl(iM4263getEnde0LSkKk), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 0, 130480);
                            i4 = i16;
                            i14 = i15;
                            columnScopeInstance3 = columnScopeInstance2;
                            jColorResource2 = jColorResource2;
                        }
                        columnScopeInstance = columnScopeInstance3;
                        composer2 = composerStartRestartGroup;
                        j = jColorResource2;
                        composer2.endReplaceGroup();
                    }
                    composer2.endReplaceableGroup();
                    composer2.endNode();
                    composer2.endReplaceableGroup();
                    composer2.endReplaceableGroup();
                    jColorResource = ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.black_10alpha, composer2, 0);
                    fMo305toPx0680j_4 = ((Density) composer2.consume(CompositionLocalsKt.getLocalDensity())).mo305toPx0680j_4(Dp.m4370constructorimpl((float) 0.33d));
                    fMo305toPx0680j_42 = ((Density) composer2.consume(CompositionLocalsKt.getLocalDensity())).mo305toPx0680j_4(Dp.m4370constructorimpl(f4));
                    Modifier.Companion companion4 = Modifier.INSTANCE;
                    ColumnScopeInstance columnScopeInstance5 = columnScopeInstance;
                    function35 = function33;
                    function36 = function34;
                    Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(SizeKt.m589height3ABfNKs(companion4, f), 0.0f, 1, null), 0.0f, 0.0f, f3, 0.0f, 11, null);
                    zChanged = composer2.changed(jColorResource) | composer2.changed(fMo305toPx0680j_4) | composer2.changedInstance(barData) | composer2.changedInstance(levelList) | composer2.changed(fMo305toPx0680j_42) | ((i11 & 234881024) != 67108864) | ((i11 & 57344) != 16384);
                    objRememberedValue = composer2.rememberedValue();
                    if (!zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        function2 = xLabelFormatter;
                        function37 = function36;
                        obj = null;
                        composer3 = composer2;
                        i8 = 0;
                        Function1 function1 = new Function1() { // from class: com.oplus.aiunit.vision.f7f
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return QuickCheckupV2ChartComposeKt.p(jColorResource, fMo305toPx0680j_4, barData, levelList, f2, fMo305toPx0680j_42, isRisk, (DrawScope) obj3);
                            }
                        };
                        composer3.updateRememberedValue(function1);
                        objRememberedValue = function1;
                    } else {
                        function2 = xLabelFormatter;
                        composer3 = composer2;
                        function37 = function36;
                        obj = null;
                        i8 = 0;
                    }
                    CanvasKt.Canvas(modifierM558paddingqDBjuR0$default, (Function1) objRememberedValue, composer3, i8);
                    composer3.endReplaceableGroup();
                    composer3.endNode();
                    composer3.endReplaceableGroup();
                    composer3.endReplaceableGroup();
                    Modifier modifierM558paddingqDBjuR0$default2 = PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion4, 0.0f, 1, obj), 0.0f, Dp.m4370constructorimpl(5), f3, 0.0f, 9, null);
                    composer3.startReplaceableGroup(693286680);
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer3, i8);
                    composer3.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer3, i8);
                    CompositionLocalMap currentCompositionLocalMap4 = composer3.getCurrentCompositionLocalMap();
                    ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                    Function0<ComposeUiNode> constructor4 = companion5.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default2);
                    if (composer3.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.useNode();
                    } else {
                        composer3.createNode(constructor4);
                    }
                    composerM1583constructorimpl4 = Updater.m1583constructorimpl(composer3);
                    Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyRowMeasurePolicy, companion5.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap4, companion5.getSetResolvedCompositionLocals());
                    setCompositeKeyHash4 = companion5.getSetCompositeKeyHash();
                    if (!composerM1583constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                        composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                        composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                    }
                    function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer3)), composer3, Integer.valueOf(i8));
                    composer3.startReplaceableGroup(2058660585);
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    composer3.startReplaceGroup(-392056932);
                    Set<Integer> setKeySet = barData.keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                    for (Object obj3 : CollectionsKt.toList(setKeySet)) {
                        int i17 = i8 + 1;
                        if (i8 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        Pair<String, Boolean> pairInvoke = function2.invoke(Integer.valueOf(i8), Float.valueOf(((Integer) obj3).intValue()));
                        TextKt.m1514Text4IGK_g(pairInvoke.component1(), RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), Color.m2058copywmQWz5c$default(j, pairInvoke.component2().booleanValue() ? 0.9f : 0.4f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(10), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m4255boximpl(TextAlign.INSTANCE.m4262getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, ConfigPackage.FRAME_SIZE_4, 0, 130544);
                        i8 = i17;
                    }
                    composer3.endReplaceGroup();
                    composer3.endReplaceableGroup();
                    composer3.endNode();
                    composer3.endReplaceableGroup();
                    composer3.endReplaceableGroup();
                    if (function35 != null) {
                        composer3.startReplaceGroup(-1465225183);
                        composer3.endReplaceGroup();
                    } else {
                        composer3.startReplaceGroup(506924000);
                        function35.invoke(columnScopeInstance5, composer3, Integer.valueOf(6 | ((i13 << 3) & 112)));
                        composer3.endReplaceGroup();
                        Unit unit = Unit.INSTANCE;
                    }
                    composer3.endReplaceableGroup();
                    composer3.endNode();
                    composer3.endReplaceableGroup();
                    composer3.endReplaceableGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function38 = function35;
                    function39 = function37;
                    modifier3 = modifier5;
                }
                scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.g7f
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj4, Object obj5) {
                            return QuickCheckupV2ChartComposeKt.q(modifier3, barData, f, levelList, f2, f3, xLabelFormatter, yLabelFormatter, isRisk, function39, function38, i, i2, i3, (Composer) obj4, ((Integer) obj5).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i7 = i2 | (composerStartRestartGroup.changedInstance(function33) ? 4 : 2);
        }
        i6 = i7;
        if ((i11 & 306783379) != 306783378) {
            if (i9 == 0) {
            }
            if (i10 == 0) {
            }
            if (i12 != 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            long jColorResource22 = ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.lib_ui_black, composerStartRestartGroup, 0);
            float f42 = 12;
            Modifier modifier52 = modifier4;
            Modifier modifierM555paddingVpY3zN42 = PaddingKt.m555paddingVpY3zN4(BackgroundKt.m201backgroundbw27NRU(modifier4, Color.m2058copywmQWz5c$default(jColorResource22, 0.02f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(10))), Dp.m4370constructorimpl(8), Dp.m4370constructorimpl(f42));
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            Arrangement arrangement2 = Arrangement.INSTANCE;
            Arrangement.Vertical top2 = arrangement2.getTop();
            Alignment.Companion companion6 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(top2, companion6.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion22 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor5 = companion22.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf5 = LayoutKt.modifierMaterializerOf(modifierM555paddingVpY3zN42);
            if (composerStartRestartGroup.getApplier() == null) {
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
            }
            composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy3, companion22.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap5, companion22.getSetResolvedCompositionLocals());
            setCompositeKeyHash = companion22.getSetCompositeKeyHash();
            if (!composerM1583constructorimpl.getInserting()) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                function3ModifierMaterializerOf5.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                ColumnScopeInstance columnScopeInstance32 = ColumnScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceableGroup(733328855);
                Modifier.Companion companion32 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(companion6.getTopStart(), false, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap22 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor22 = companion22.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf22 = LayoutKt.modifierMaterializerOf(companion32);
                if (composerStartRestartGroup.getApplier() == null) {
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                }
                composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
                int i132 = i6;
                Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRememberBoxMeasurePolicy2, companion22.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap22, companion22.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = companion22.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl2.getInserting()) {
                    composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    function3ModifierMaterializerOf22.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    Modifier modifierM608width3ABfNKs2 = SizeKt.m608width3ABfNKs(SizeKt.m589height3ABfNKs(BoxScopeInstance.INSTANCE.align(companion32, companion6.getCenterEnd()), f), f3);
                    Alignment.Horizontal end2 = companion6.getEnd();
                    composerStartRestartGroup.startReplaceableGroup(-483455358);
                    MeasurePolicy measurePolicyColumnMeasurePolicy22 = ColumnKt.columnMeasurePolicy(arrangement2.getTop(), end2, composerStartRestartGroup, 48);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap32 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor32 = companion22.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf32 = LayoutKt.modifierMaterializerOf(modifierM608width3ABfNKs2);
                    if (composerStartRestartGroup.getApplier() == null) {
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                    }
                    composerM1583constructorimpl3 = Updater.m1583constructorimpl(composerStartRestartGroup);
                    Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyColumnMeasurePolicy22, companion22.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap32, companion22.getSetResolvedCompositionLocals());
                    setCompositeKeyHash3 = companion22.getSetCompositeKeyHash();
                    if (!composerM1583constructorimpl3.getInserting()) {
                        composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        function3ModifierMaterializerOf32.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(2058660585);
                        if (function34 == null) {
                        }
                        composer2.endReplaceableGroup();
                        composer2.endNode();
                        composer2.endReplaceableGroup();
                        composer2.endReplaceableGroup();
                        jColorResource = ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.black_10alpha, composer2, 0);
                        fMo305toPx0680j_4 = ((Density) composer2.consume(CompositionLocalsKt.getLocalDensity())).mo305toPx0680j_4(Dp.m4370constructorimpl((float) 0.33d));
                        fMo305toPx0680j_42 = ((Density) composer2.consume(CompositionLocalsKt.getLocalDensity())).mo305toPx0680j_4(Dp.m4370constructorimpl(f42));
                        Modifier.Companion companion42 = Modifier.INSTANCE;
                        ColumnScopeInstance columnScopeInstance52 = columnScopeInstance;
                        function35 = function33;
                        function36 = function34;
                        Modifier modifierM558paddingqDBjuR0$default3 = PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(SizeKt.m589height3ABfNKs(companion42, f), 0.0f, 1, null), 0.0f, 0.0f, f3, 0.0f, 11, null);
                        zChanged = composer2.changed(jColorResource) | composer2.changed(fMo305toPx0680j_4) | composer2.changedInstance(barData) | composer2.changedInstance(levelList) | composer2.changed(fMo305toPx0680j_42) | ((i11 & 234881024) != 67108864) | ((i11 & 57344) != 16384);
                        objRememberedValue = composer2.rememberedValue();
                        if (zChanged) {
                            function2 = xLabelFormatter;
                            function37 = function36;
                            obj = null;
                            composer3 = composer2;
                            i8 = 0;
                            Function1 function12 = new Function1() { // from class: com.oplus.aiunit.vision.f7f
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj32) {
                                    return QuickCheckupV2ChartComposeKt.p(jColorResource, fMo305toPx0680j_4, barData, levelList, f2, fMo305toPx0680j_42, isRisk, (DrawScope) obj32);
                                }
                            };
                            composer3.updateRememberedValue(function12);
                            objRememberedValue = function12;
                            CanvasKt.Canvas(modifierM558paddingqDBjuR0$default3, (Function1) objRememberedValue, composer3, i8);
                            composer3.endReplaceableGroup();
                            composer3.endNode();
                            composer3.endReplaceableGroup();
                            composer3.endReplaceableGroup();
                            Modifier modifierM558paddingqDBjuR0$default22 = PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion42, 0.0f, 1, obj), 0.0f, Dp.m4370constructorimpl(5), f3, 0.0f, 9, null);
                            composer3.startReplaceableGroup(693286680);
                            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer3, i8);
                            composer3.startReplaceableGroup(-1323940314);
                            currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer3, i8);
                            CompositionLocalMap currentCompositionLocalMap42 = composer3.getCurrentCompositionLocalMap();
                            ComposeUiNode.Companion companion52 = ComposeUiNode.INSTANCE;
                            Function0<ComposeUiNode> constructor42 = companion52.getConstructor();
                            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf42 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default22);
                            if (composer3.getApplier() == null) {
                            }
                            composer3.startReusableNode();
                            if (composer3.getInserting()) {
                            }
                            composerM1583constructorimpl4 = Updater.m1583constructorimpl(composer3);
                            Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyRowMeasurePolicy2, companion52.getSetMeasurePolicy());
                            Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap42, companion52.getSetResolvedCompositionLocals());
                            setCompositeKeyHash4 = companion52.getSetCompositeKeyHash();
                            if (!composerM1583constructorimpl4.getInserting()) {
                                composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                                composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                                function3ModifierMaterializerOf42.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer3)), composer3, Integer.valueOf(i8));
                                composer3.startReplaceableGroup(2058660585);
                                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                                composer3.startReplaceGroup(-392056932);
                                Set<Integer> setKeySet2 = barData.keySet();
                                Intrinsics.checkNotNullExpressionValue(setKeySet2, "<get-keys>(...)");
                                while (r0.hasNext()) {
                                }
                                composer3.endReplaceGroup();
                                composer3.endReplaceableGroup();
                                composer3.endNode();
                                composer3.endReplaceableGroup();
                                composer3.endReplaceableGroup();
                                if (function35 != null) {
                                }
                                composer3.endReplaceableGroup();
                                composer3.endNode();
                                composer3.endReplaceableGroup();
                                composer3.endReplaceableGroup();
                                if (ComposerKt.isTraceInProgress()) {
                                }
                                function38 = function35;
                                function39 = function37;
                                modifier3 = modifier52;
                            }
                        }
                    }
                }
            }
        }
        scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final Unit p(long j, float f, LinkedHashMap linkedHashMap, List list, Float f2, float f3, Function2 function2, DrawScope Canvas) {
        DrawScope drawScope;
        float f4;
        float f5;
        Float f6;
        long j2;
        long j3;
        float f7;
        float f8 = f3;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        long jOffset = androidx.compose.ui.geometry.OffsetKt.Offset(0.0f, 0.0f);
        long jOffset2 = androidx.compose.ui.geometry.OffsetKt.Offset(Size.m1887getWidthimpl(Canvas.mo2602getSizeNHjbRc()), 0.0f);
        androidx.compose.ui.geometry.OffsetKt.Offset(0.0f, Size.m1884getHeightimpl(Canvas.mo2602getSizeNHjbRc()));
        long jOffset3 = androidx.compose.ui.geometry.OffsetKt.Offset(Size.m1887getWidthimpl(Canvas.mo2602getSizeNHjbRc()), Size.m1884getHeightimpl(Canvas.mo2602getSizeNHjbRc()));
        long jSize = androidx.compose.ui.geometry.SizeKt.Size(Offset.m1818getXimpl(jOffset3) - Offset.m1818getXimpl(jOffset), Offset.m1819getYimpl(jOffset3) - Offset.m1819getYimpl(jOffset));
        f2b.c("QuicklyV2LineChart", "chartSize: " + Size.m1891toStringimpl(jSize));
        u(Canvas, Canvas.mo2602getSizeNHjbRc(), j, f, linkedHashMap.size() + 1, list);
        List list2 = list;
        float fMinOrThrow = CollectionsKt.minOrThrow((Iterable<Double>) list2);
        float fMaxOrThrow = CollectionsKt.maxOrThrow((Iterable<Double>) list2);
        float fM1887getWidthimpl = Size.m1887getWidthimpl(jSize) / linkedHashMap.size();
        float f9 = 2;
        float f10 = fM1887getWidthimpl / f9;
        Collection collectionValues = linkedHashMap.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        int i = 0;
        for (Object obj : collectionValues) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Pair pair = (Pair) obj;
            Intrinsics.checkNotNull(pair);
            float fFloatValue = ((Number) pair.component1()).floatValue();
            Float f11 = (Float) pair.component2();
            if (fMinOrThrow > fFloatValue || fFloatValue > fMaxOrThrow) {
                drawScope = Canvas;
                f4 = f9;
                f5 = f10;
                f6 = f11;
                j2 = jOffset;
                j3 = jOffset2;
            } else {
                float f12 = f8 / f9;
                long jOffset4 = androidx.compose.ui.geometry.OffsetKt.Offset(f10 - f12, Size.m1884getHeightimpl(jSize));
                long jSize2 = androidx.compose.ui.geometry.SizeKt.Size(f8, ((fFloatValue - fMinOrThrow) / (fMaxOrThrow - fMinOrThrow)) * Size.m1884getHeightimpl(jSize));
                f5 = f10;
                f4 = f9;
                j2 = jOffset;
                j3 = jOffset2;
                f6 = f11;
                drawScope = Canvas;
                DrawScope.m2598drawRoundRectZuiqVtQ$default(drawScope, new SolidColor(ColorKt.Color(((Boolean) function2.invoke(Integer.valueOf(i), Float.valueOf(fFloatValue))).booleanValue() ? 4294055776L : 4292993505L), null), Offset.m1822minusMKHz9U(jOffset4, androidx.compose.ui.geometry.OffsetKt.Offset(0.0f, Size.m1884getHeightimpl(jSize2))), jSize2, CornerRadiusKt.CornerRadius$default(f12, 0.0f, 2, null), 0.0f, null, null, 0, 240, null);
            }
            if (f6 == null || !RangesKt.rangeTo(0.0f, 1.0f).contains(f6)) {
                f7 = f5;
            } else {
                float f13 = 1;
                f7 = f5;
                long jOffset5 = androidx.compose.ui.geometry.OffsetKt.Offset(f7, (f13 - f6.floatValue()) * Size.m1884getHeightimpl(jSize));
                Color.Companion companion = Color.INSTANCE;
                float f14 = (float) 3.5d;
                DrawScope.m2584drawCircleVaOC9Bg$default(drawScope, companion.m2096getWhite0d7_KjU(), drawScope.mo305toPx0680j_4(Dp.m4370constructorimpl(f14)), jOffset5, 0.0f, null, null, 0, 120, null);
                DrawScope.m2584drawCircleVaOC9Bg$default(drawScope, companion.m2085getBlack0d7_KjU(), drawScope.mo305toPx0680j_4(Dp.m4370constructorimpl(f14)), jOffset5, 0.0f, new Stroke(drawScope.mo305toPx0680j_4(Dp.m4370constructorimpl(f13)), 0.0f, 0, 0, null, 30, null), null, 0, 104, null);
            }
            f10 = f7 + fM1887getWidthimpl;
            f8 = f3;
            i = i2;
            f9 = f4;
            jOffset = j2;
            jOffset2 = j3;
        }
        long j4 = jOffset;
        long j5 = jOffset2;
        if (f2 != null) {
            float fFloatValue2 = (1 - f2.floatValue()) * Size.m1884getHeightimpl(jSize);
            DrawScope.m2589drawLineNGM6Ib0$default(Canvas, ColorKt.Color(4285753087L), Offset.m1823plusMKHz9U(j4, androidx.compose.ui.geometry.OffsetKt.Offset(0.0f, fFloatValue2)), Offset.m1823plusMKHz9U(j5, androidx.compose.ui.geometry.OffsetKt.Offset(0.0f, fFloatValue2)), f, 0, PathEffect.INSTANCE.dashPathEffect(new float[]{10.0f, 10.0f}, 0.0f), 0.0f, null, 0, 464, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit q(Modifier modifier, LinkedHashMap linkedHashMap, float f, List list, Float f2, float f3, Function2 function2, Function2 function22, Function2 function23, Function3 function3, Function3 function32, int i, int i2, int i3, Composer composer, int i4) {
        o(modifier, linkedHashMap, f, list, f2, f3, function2, function22, function23, function3, function32, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    public static final void r(@NotNull final Modifier modifier, @NotNull final LinkedHashMap<Integer, Float> lineData, @NotNull final List<Float> levelList, final float f, final float f2, final boolean z, @NotNull Function2<? super Integer, ? super Float, Pair<String, Boolean>> xLabelFormatter, @NotNull final Function2<? super Integer, ? super Float, String> yLabelFormatter, @Nullable Function1<? super Float, String> function1, @NotNull final Function2<? super Integer, ? super Float, Boolean> isRisk, @Nullable Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function3, @Nullable Composer composer, final int i, final int i2, final int i3) {
        int i4;
        Composer composer2;
        long j;
        int i5;
        ColumnScopeInstance columnScopeInstance;
        Modifier modifierWeight$default;
        final Function1<? super Float, String> function12;
        Modifier modifier2;
        final Function2<? super Integer, ? super Float, Pair<String, Boolean>> function2;
        Composer composer3;
        final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function32;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(lineData, "lineData");
        Intrinsics.checkNotNullParameter(levelList, "levelList");
        Intrinsics.checkNotNullParameter(xLabelFormatter, "xLabelFormatter");
        Intrinsics.checkNotNullParameter(yLabelFormatter, "yLabelFormatter");
        Intrinsics.checkNotNullParameter(isRisk, "isRisk");
        Composer composerStartRestartGroup = composer.startRestartGroup(884984904);
        int i6 = (i & 6) == 0 ? (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i6 |= composerStartRestartGroup.changedInstance(lineData) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i6 |= composerStartRestartGroup.changedInstance(levelList) ? 256 : 128;
        }
        if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
            i6 |= composerStartRestartGroup.changed(f) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i6 |= composerStartRestartGroup.changed(f2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i6 |= composerStartRestartGroup.changed(z) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i6 |= composerStartRestartGroup.changedInstance(xLabelFormatter) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i6 |= composerStartRestartGroup.changedInstance(yLabelFormatter) ? 8388608 : 4194304;
        }
        int i7 = i3 & 256;
        if (i7 != 0) {
            i6 |= 100663296;
        } else if ((i & 100663296) == 0) {
            i6 |= composerStartRestartGroup.changedInstance(function1) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i6 |= composerStartRestartGroup.changedInstance(isRisk) ? 536870912 : 268435456;
        }
        int i8 = i3 & 1024;
        if (i8 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = i2 | (composerStartRestartGroup.changedInstance(function3) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i6 & 306783379) == 306783378 && (i4 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            function12 = function1;
            composer3 = composerStartRestartGroup;
            function2 = xLabelFormatter;
            function32 = function3;
        } else {
            Function1<? super Float, String> function13 = i7 != 0 ? null : function1;
            Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function33 = i8 != 0 ? null : function3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(884984904, i6, i4, "com.heytap.health.cardiovascular.ui.quicklycheckdetailv2.QuicklyCheckupV2LineChart (QuickCheckupV2ChartCompose.kt:233)");
            }
            long jColorResource = ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.lib_ui_black, composerStartRestartGroup, 0);
            int i9 = i6;
            Modifier modifierM555paddingVpY3zN4 = PaddingKt.m555paddingVpY3zN4(BackgroundKt.m201backgroundbw27NRU(modifier, Color.m2058copywmQWz5c$default(jColorResource, 0.02f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(10))), Dp.m4370constructorimpl(8), Dp.m4370constructorimpl(12));
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Vertical top = arrangement.getTop();
            Alignment.Companion companion = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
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
            int i10 = i4;
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceableGroup(733328855);
            Modifier.Companion companion3 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion2.getConstructor();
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRememberBoxMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            Modifier modifierM608width3ABfNKs = SizeKt.m608width3ABfNKs(SizeKt.m589height3ABfNKs(BoxScopeInstance.INSTANCE.align(companion3, companion.getCenterEnd()), f), f2);
            Alignment.Horizontal end = companion.getEnd();
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), end, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor3 = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierM608width3ABfNKs);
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
            Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyColumnMeasurePolicy2, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            if (function33 != null) {
                composerStartRestartGroup.startReplaceGroup(1777895151);
                function33.invoke(columnScopeInstance2, composerStartRestartGroup, Integer.valueOf(((i10 << 3) & 112) | 6));
                composerStartRestartGroup.endReplaceGroup();
                composer2 = composerStartRestartGroup;
                j = jColorResource;
                i5 = 1;
            } else {
                composerStartRestartGroup.startReplaceGroup(1778013974);
                int i11 = 0;
                for (Object obj : CollectionsKt.asReversed(levelList)) {
                    int i12 = i11 + 1;
                    if (i11 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    float fFloatValue = ((Number) obj).floatValue();
                    if (i11 == 0 || i11 == levelList.size() - 1) {
                        columnScopeInstance = columnScopeInstance2;
                        modifierWeight$default = Modifier.INSTANCE;
                    } else {
                        ColumnScopeInstance columnScopeInstance3 = columnScopeInstance2;
                        modifierWeight$default = ColumnScope.weight$default(columnScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null);
                        columnScopeInstance = columnScopeInstance3;
                    }
                    Composer composer4 = composerStartRestartGroup;
                    Modifier modifierWrapContentHeight$default = SizeKt.wrapContentHeight$default(modifierWeight$default, null, false, 3, null);
                    String strInvoke = yLabelFormatter.invoke(Integer.valueOf(i11), Float.valueOf(fFloatValue));
                    int iM4263getEnde0LSkKk = TextAlign.INSTANCE.m4263getEnde0LSkKk();
                    Typeface typefaceCreate = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
                    Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
                    TextKt.m1514Text4IGK_g(strInvoke, modifierWrapContentHeight$default, Color.m2058copywmQWz5c$default(jColorResource, 0.4f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(8), (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate), 0L, (TextDecoration) null, TextAlign.m4255boximpl(iM4263getEnde0LSkKk), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer4, ConfigPackage.FRAME_SIZE_4, 0, 130480);
                    columnScopeInstance2 = columnScopeInstance;
                    i11 = i12;
                    composerStartRestartGroup = composer4;
                    jColorResource = jColorResource;
                }
                composer2 = composerStartRestartGroup;
                j = jColorResource;
                i5 = 1;
                composer2.endReplaceGroup();
            }
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            final long jColorResource2 = ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.black_10alpha, composer2, 0);
            final float fMo305toPx0680j_4 = ((Density) composer2.consume(CompositionLocalsKt.getLocalDensity())).mo305toPx0680j_4(Dp.m4370constructorimpl((float) 0.33d));
            Modifier.Companion companion4 = Modifier.INSTANCE;
            Composer composer5 = composer2;
            Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function34 = function33;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(SizeKt.m589height3ABfNKs(companion4, f), 0.0f, i5, null), 0.0f, 0.0f, f2, 0.0f, 11, null);
            boolean zChanged = composer5.changed(jColorResource2) | composer5.changed(fMo305toPx0680j_4) | ((i9 & 458752) == 131072) | composer5.changedInstance(lineData) | composer5.changedInstance(levelList) | ((i9 & 234881024) == 67108864) | ((i9 & 1879048192) == 536870912);
            Object objRememberedValue = composer5.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                function12 = function13;
                modifier2 = modifierM558paddingqDBjuR0$default;
                Function1 function14 = new Function1() { // from class: com.oplus.aiunit.vision.a7f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return QuickCheckupV2ChartComposeKt.s(jColorResource2, fMo305toPx0680j_4, z, lineData, levelList, function12, isRisk, (DrawScope) obj2);
                    }
                };
                composer5.updateRememberedValue(function14);
                objRememberedValue = function14;
            } else {
                modifier2 = modifierM558paddingqDBjuR0$default;
                function12 = function13;
            }
            CanvasKt.Canvas(modifier2, (Function1) objRememberedValue, composer5, 0);
            composer5.endReplaceableGroup();
            composer5.endNode();
            composer5.endReplaceableGroup();
            composer5.endReplaceableGroup();
            Modifier modifierM558paddingqDBjuR0$default2 = PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion4, 0.0f, 1, null), 0.0f, Dp.m4370constructorimpl(5), f2, 0.0f, 9, null);
            composer5.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer5, 0);
            composer5.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer5, 0);
            CompositionLocalMap currentCompositionLocalMap4 = composer5.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor4 = companion5.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default2);
            if (composer5.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer5.startReusableNode();
            if (composer5.getInserting()) {
                composer5.createNode(constructor4);
            } else {
                composer5.useNode();
            }
            Composer composerM1583constructorimpl4 = Updater.m1583constructorimpl(composer5);
            Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyRowMeasurePolicy, companion5.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap4, companion5.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = companion5.getSetCompositeKeyHash();
            if (composerM1583constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
            }
            function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer5)), composer5, 0);
            composer5.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            composer5.startReplaceGroup(-1004140558);
            Set<Integer> setKeySet = lineData.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            int i13 = 0;
            for (Object obj2 : CollectionsKt.toList(setKeySet)) {
                int i14 = i13 + 1;
                if (i13 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Pair<String, Boolean> pairInvoke = xLabelFormatter.invoke(Integer.valueOf(i13), Float.valueOf(((Integer) obj2).intValue()));
                RowScopeInstance rowScopeInstance2 = rowScopeInstance;
                TextKt.m1514Text4IGK_g(pairInvoke.component1(), RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), Color.m2058copywmQWz5c$default(j, pairInvoke.component2().booleanValue() ? 0.9f : 0.4f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(10), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m4255boximpl(TextAlign.INSTANCE.m4262getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer5, ConfigPackage.FRAME_SIZE_4, 0, 130544);
                i13 = i14;
                rowScopeInstance = rowScopeInstance2;
            }
            function2 = xLabelFormatter;
            composer3 = composer5;
            composer3.endReplaceGroup();
            composer3.endReplaceableGroup();
            composer3.endNode();
            composer3.endReplaceableGroup();
            composer3.endReplaceableGroup();
            composer3.endReplaceableGroup();
            composer3.endNode();
            composer3.endReplaceableGroup();
            composer3.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function32 = function34;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.b7f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return QuickCheckupV2ChartComposeKt.t(modifier, lineData, levelList, f, f2, z, function2, yLabelFormatter, function12, isRisk, function32, i, i2, i3, (Composer) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    public static final Unit s(long j, float f, boolean z, LinkedHashMap linkedHashMap, List list, Function1 function1, Function2 function2, DrawScope drawScope) {
        int size;
        long j2;
        float f2;
        List list2;
        Paint paint;
        float f3;
        String str;
        long j3;
        ArrayList arrayList;
        Paint paint2;
        ArrayList arrayList2;
        Boolean bool;
        Float f4;
        DrawScope Canvas = drawScope;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        long jOffset = androidx.compose.ui.geometry.OffsetKt.Offset(0.0f, 0.0f);
        long jOffset2 = androidx.compose.ui.geometry.OffsetKt.Offset(Size.m1887getWidthimpl(Canvas.mo2602getSizeNHjbRc()), Size.m1884getHeightimpl(Canvas.mo2602getSizeNHjbRc()));
        long jSize = androidx.compose.ui.geometry.SizeKt.Size(Offset.m1818getXimpl(jOffset2) - Offset.m1818getXimpl(jOffset), Offset.m1819getYimpl(jOffset2) - Offset.m1819getYimpl(jOffset));
        f2b.c("QuicklyV2LineChart", "chartSize: " + Size.m1891toStringimpl(jSize));
        long jMo2602getSizeNHjbRc = Canvas.mo2602getSizeNHjbRc();
        int i = 0;
        boolean z2 = true;
        if (z) {
            size = linkedHashMap.size() + 1;
            f2 = f;
            list2 = list;
            j2 = j;
        } else {
            size = 0;
            j2 = j;
            f2 = f;
            list2 = list;
        }
        u(Canvas, jMo2602getSizeNHjbRc, j2, f2, size, list2);
        List list3 = list;
        float fMinOrThrow = CollectionsKt.minOrThrow((Iterable<Double>) list3);
        float fMaxOrThrow = CollectionsKt.maxOrThrow((Iterable<Double>) list3);
        float fM1887getWidthimpl = Size.m1887getWidthimpl(jSize) / linkedHashMap.size();
        ArrayList arrayList3 = new ArrayList();
        float f5 = 2;
        float fM1887getWidthimpl2 = (Size.m1887getWidthimpl(jSize) / linkedHashMap.size()) / f5;
        if (function1 != null) {
            paint = new Paint();
            paint.setTextSize(Canvas.mo304toPxR2X_6o(TextUnitKt.getSp(8)));
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setFakeBoldText(true);
        } else {
            paint = null;
        }
        Collection collectionValues = linkedHashMap.values();
        String str2 = "<get-values>(...)";
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        int i2 = 0;
        Pair pair = null;
        for (Object obj : collectionValues) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Float f6 = (Float) obj;
            Intrinsics.checkNotNull(f6);
            float fFloatValue = f6.floatValue();
            if (fMinOrThrow > fFloatValue || fFloatValue > fMaxOrThrow) {
                f3 = f5;
                str = str2;
                j3 = jSize;
                arrayList = arrayList3;
                paint2 = paint;
                fM1887getWidthimpl2 += fM1887getWidthimpl;
                pair = null;
            } else {
                long jOffset3 = androidx.compose.ui.geometry.OffsetKt.Offset(fM1887getWidthimpl2, ((fMaxOrThrow - f6.floatValue()) / (fMaxOrThrow - fMinOrThrow)) * Size.m1884getHeightimpl(jSize));
                float f7 = fM1887getWidthimpl2 + fM1887getWidthimpl;
                Boolean bool2 = (Boolean) function2.invoke(Integer.valueOf(i2), f6);
                boolean zBooleanValue = bool2.booleanValue();
                if (pair != null) {
                    boolean zBooleanValue2 = ((Boolean) pair.getSecond()).booleanValue();
                    arrayList2 = arrayList3;
                    f3 = f5;
                    bool = bool2;
                    str = str2;
                    f4 = f6;
                    j3 = jSize;
                    paint2 = paint;
                    DrawScope.m2588drawLine1RTmtNc$default(Canvas, Brush.Companion.m2010linearGradientmHitzGk$default(Brush.INSTANCE, (zBooleanValue && zBooleanValue2) ? CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(1727141728)), Color.m2049boximpl(ColorKt.Color(1727141728))}) : (!zBooleanValue || zBooleanValue2) ? (zBooleanValue || !zBooleanValue2) ? CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4291611852L)), Color.m2049boximpl(ColorKt.Color(4291611852L))}) : CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(1727141728)), Color.m2049boximpl(ColorKt.Color(4291611852L)), Color.m2049boximpl(ColorKt.Color(4291611852L))}) : CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4291611852L)), Color.m2049boximpl(ColorKt.Color(4291611852L)), Color.m2049boximpl(ColorKt.Color(1727141728))}), ((Offset) pair.getFirst()).getPackedValue(), jOffset3, 0, 8, (Object) null), ((Offset) pair.getFirst()).getPackedValue(), jOffset3, Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(f5)), 0, null, 0.0f, null, 0, 496, null);
                } else {
                    arrayList2 = arrayList3;
                    bool = bool2;
                    f3 = f5;
                    str = str2;
                    f4 = f6;
                    j3 = jSize;
                    paint2 = paint;
                }
                if (paint2 != null && function1 != null) {
                    Canvas nativeCanvas = AndroidCanvas_androidKt.getNativeCanvas(Canvas.getDrawContext().getCanvas());
                    paint2.setColor(zBooleanValue ? android.graphics.Color.rgb(UserInfoProto$UserInfoCmdId.CID_SEND_USER_INFO_TO_DEVICE_VALUE, 23, 96) : android.graphics.Color.rgb(151, 151, 151));
                    nativeCanvas.drawText((String) function1.invoke(f4), Offset.m1818getXimpl(jOffset3), Offset.m1819getYimpl(jOffset3) - Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(9)), paint2);
                }
                Boolean bool3 = bool;
                arrayList = arrayList2;
                arrayList.add(TuplesKt.to(Offset.m1807boximpl(jOffset3), bool3));
                pair = TuplesKt.to(Offset.m1807boximpl(jOffset3), bool3);
                fM1887getWidthimpl2 = f7;
            }
            arrayList3 = arrayList;
            paint = paint2;
            i2 = i3;
            jSize = j3;
            f5 = f3;
            str2 = str;
            z2 = true;
        }
        float f8 = f5;
        String str3 = str2;
        Iterator it = CollectionsKt.toList(arrayList3).iterator();
        while (true) {
            int i4 = i;
            if (!it.hasNext()) {
                return Unit.INSTANCE;
            }
            Object next = it.next();
            i = i4 + 1;
            if (i4 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Pair pair2 = (Pair) next;
            Collection collectionValues2 = linkedHashMap.values();
            String str4 = str3;
            Intrinsics.checkNotNullExpressionValue(collectionValues2, str4);
            long packedValue = ((Offset) pair2.component1()).getPackedValue();
            if (((Boolean) pair2.component2()).booleanValue()) {
                DrawScope drawScope2 = Canvas;
                DrawScope.m2584drawCircleVaOC9Bg$default(drawScope2, ColorKt.Color(4294055776L), Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(5)), packedValue, 0.0f, null, null, 0, 120, null);
                DrawScope.m2584drawCircleVaOC9Bg$default(drawScope2, ColorKt.Color(871503712), drawScope2.mo305toPx0680j_4(Dp.m4370constructorimpl(6)), packedValue, 0.0f, new Stroke(drawScope2.mo305toPx0680j_4(Dp.m4370constructorimpl(f8)), 0.0f, 0, 0, null, 30, null), null, 0, 104, null);
            } else {
                DrawScope drawScope3 = Canvas;
                DrawScope.m2584drawCircleVaOC9Bg$default(drawScope3, ColorKt.Color(4292993505L), Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(4)), packedValue, 0.0f, null, null, 0, 120, null);
                DrawScope.m2584drawCircleVaOC9Bg$default(drawScope3, Color.INSTANCE.m2096getWhite0d7_KjU(), drawScope3.mo305toPx0680j_4(Dp.m4370constructorimpl((float) 4.5d)), packedValue, 0.0f, new Stroke(drawScope3.mo305toPx0680j_4(Dp.m4370constructorimpl(1)), 0.0f, 0, 0, null, 30, null), null, 0, 104, null);
            }
            Canvas = drawScope;
            str3 = str4;
        }
    }

    public static final Unit t(Modifier modifier, LinkedHashMap linkedHashMap, List list, float f, float f2, boolean z, Function2 function2, Function2 function22, Function1 function1, Function2 function23, Function3 function3, int i, int i2, int i3, Composer composer, int i4) {
        r(modifier, linkedHashMap, list, f, f2, z, function2, function22, function1, function23, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    public static final void u(DrawScope drawScope, long j, long j2, float f, int i, List<Float> list) {
        long j3;
        long j4;
        PathEffect.Companion companion = PathEffect.INSTANCE;
        PathEffect pathEffectDashPathEffect = companion.dashPathEffect(new float[]{10.0f, 10.0f}, 0.0f);
        PathEffect pathEffectCornerPathEffect = companion.cornerPathEffect(0.0f);
        long jOffset = androidx.compose.ui.geometry.OffsetKt.Offset(0.0f, 0.0f);
        long jOffset2 = androidx.compose.ui.geometry.OffsetKt.Offset(Size.m1887getWidthimpl(j), 0.0f);
        long jOffset3 = androidx.compose.ui.geometry.OffsetKt.Offset(0.0f, Size.m1884getHeightimpl(j));
        long jOffset4 = androidx.compose.ui.geometry.OffsetKt.Offset(Size.m1887getWidthimpl(j), Size.m1884getHeightimpl(j));
        long jSize = androidx.compose.ui.geometry.SizeKt.Size(Offset.m1818getXimpl(jOffset4) - Offset.m1818getXimpl(jOffset), Offset.m1819getYimpl(jOffset4) - Offset.m1819getYimpl(jOffset));
        f2b.c("QuicklyV2LineChart", "chartSize: " + Size.m1891toStringimpl(jSize));
        int i2 = 0;
        if (i > 1) {
            ArrayList arrayList = new ArrayList(i);
            int i3 = 0;
            while (i3 < i) {
                float f2 = i3 / (i - 1);
                arrayList.add(TuplesKt.to(Offset.m1807boximpl(Offset.m1823plusMKHz9U(Offset.m1812copydBAh8RU$default(jOffset2, Offset.m1818getXimpl(jOffset2) * f2, 0.0f, 2, null), jOffset)), Offset.m1807boximpl(Offset.m1823plusMKHz9U(Offset.m1812copydBAh8RU$default(jOffset4, f2 * Offset.m1818getXimpl(jOffset4), 0.0f, 2, null), jOffset))));
                i3++;
                jOffset2 = jOffset2;
            }
            j3 = jOffset2;
            j4 = jOffset4;
            int i4 = 0;
            for (Object obj : arrayList) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Pair pair = (Pair) obj;
                DrawScope.m2589drawLineNGM6Ib0$default(drawScope, j2, ((Offset) pair.getFirst()).getPackedValue(), ((Offset) pair.getSecond()).getPackedValue(), f, 0, pathEffectDashPathEffect, 0.0f, null, 0, 464, null);
                jOffset = jOffset;
                i4 = i5;
            }
        } else {
            j3 = jOffset2;
            j4 = jOffset4;
        }
        long j5 = jOffset;
        for (Pair pair2 : CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(Offset.m1807boximpl(j5), Offset.m1807boximpl(j3)), TuplesKt.to(Offset.m1807boximpl(jOffset3), Offset.m1807boximpl(j4))})) {
            DrawScope.m2589drawLineNGM6Ib0$default(drawScope, j2, ((Offset) pair2.getFirst()).getPackedValue(), ((Offset) pair2.getSecond()).getPackedValue(), f, 0, pathEffectCornerPathEffect, 0.0f, null, 0, 464, null);
        }
        if (list.size() >= 3) {
            List<Float> list2 = list;
            float fMinOrThrow = CollectionsKt.minOrThrow((Iterable<Double>) list2);
            float fMaxOrThrow = CollectionsKt.maxOrThrow((Iterable<Double>) list2);
            int size = list.size() - 2;
            while (i2 < size) {
                i2++;
                Float f3 = (Float) CollectionsKt.getOrNull(list, i2);
                float fFloatValue = 1 - (((f3 != null ? f3.floatValue() : 0.0f) - fMinOrThrow) / (fMaxOrThrow - fMinOrThrow));
                long j6 = jOffset3;
                long j7 = j5;
                DrawScope.m2589drawLineNGM6Ib0$default(drawScope, j2, Offset.m1823plusMKHz9U(j7, Offset.m1812copydBAh8RU$default(j6, 0.0f, Size.m1884getHeightimpl(jSize) * fFloatValue, 1, null)), Offset.m1823plusMKHz9U(j7, Offset.m1812copydBAh8RU$default(j4, 0.0f, Size.m1884getHeightimpl(jSize) * fFloatValue, 1, null)), f, 0, pathEffectDashPathEffect, 0.0f, null, 0, 464, null);
                jOffset3 = j6;
                j5 = j7;
            }
        }
    }
}
