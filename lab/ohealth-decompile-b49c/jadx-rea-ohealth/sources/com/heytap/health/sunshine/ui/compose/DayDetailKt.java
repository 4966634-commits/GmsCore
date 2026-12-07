package com.heytap.health.sunshine.ui.compose;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ClickableKt;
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
import androidx.compose.material.DividerKt;
import androidx.compose.material.IconKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.LayoutModifierKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.media3.exoplayer.RendererCapabilities;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.heytap.databaseengine.model.sunshine.SunshineStat;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.health.base.R$color;
import com.heytap.health.base.permission.PermissionsUtil;
import com.heytap.health.interconnection.weather.UltraVioleBean;
import com.heytap.health.interconnection.weather.UltravioletItem;
import com.heytap.health.protocol.dm.DMProto$DMCmdId;
import com.heytap.health.sunshine.R$drawable;
import com.heytap.health.sunshine.R$id;
import com.heytap.health.sunshine.R$layout;
import com.heytap.health.sunshine.R$string;
import com.heytap.health.sunshine.ui.compose.DayDetailKt;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.SunshineAdviceItem;
import com.oplus.aiunit.vision.an3;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.dv0;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.k5l;
import com.oplus.aiunit.vision.slot.picture.DupInputSlot;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.w0h;
import com.support.panel.R$style;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a-\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001aL\u0010\u0014\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\u0013\b\u0002\u0010\u0013\u001a\r\u0012\u0004\u0012\u00020\u00020\u0011¢\u0006\u0002\b\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0019\u0010\u0016\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a#\u0010\u001b\u001a\u00020\u00022\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001f\u0010 \u001a\u00020\u00022\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0007¢\u0006\u0004\b \u0010!\u001a\u0017\u0010$\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%\u001a\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)\u001a\u0017\u0010*\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b*\u0010+\u001a\u0019\u0010-\u001a\u00020\u000e2\b\u0010,\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b-\u0010.\u001a\u001d\u0010/\u001a\u00020\u00022\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0007¢\u0006\u0004\b/\u00100¨\u0006;²\u0006\u0014\u00101\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\n@\nX\u008a\u008e\u0002²\u0006\u001a\u00104\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u000203028\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00105\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00106\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00108\u001a\u0002078\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010:\u001a\u0002098\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/heytap/databaseengine/model/sunshine/SunshineStat;", "stat", "", "z", "(Lcom/heytap/databaseengine/model/sunshine/SunshineStat;Landroidx/compose/runtime/Composer;I)V", "", "currentMinutes", "targetMinutes", "", "hasData", "G", "(IIZLandroidx/compose/runtime/Composer;II)V", "current", TypedValues.AttributesType.S_TARGET, "Landroidx/compose/ui/graphics/Color;", "color", "gradientColor", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", DataCollection.CONTENT, "x", "(IIJJLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "j0", "(Lcom/heytap/databaseengine/model/sunshine/SunshineStat;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/Modifier;", "modifier", "synthesisPercentage", "B", "(Landroidx/compose/ui/Modifier;ILandroidx/compose/runtime/Composer;II)V", "", "Lcom/oplus/aiunit/vision/stl;", "items", "K", "(Ljava/util/List;Landroidx/compose/runtime/Composer;II)V", "Landroid/content/Context;", "context", "t0", "(Landroid/content/Context;)Z", "Lcom/heytap/health/interconnection/weather/UltraVioleBean;", "data", "u0", "(Lcom/heytap/health/interconnection/weather/UltraVioleBean;)Ljava/util/List;", "v0", "(Landroid/content/Context;)V", "uvIndex", "x0", "(Ljava/lang/Integer;)J", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(Ljava/util/List;Landroidx/compose/runtime/Composer;I)V", "adviceItems", "Lkotlin/Pair;", "", "sunTimes", "refreshKey", "selectedIndex", "Landroidx/compose/ui/geometry/Offset;", "selectedPoints", "Landroidx/compose/ui/unit/IntSize;", "chartSize", "sunshine_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDayDetail.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DayDetail.kt\ncom/heytap/health/sunshine/ui/compose/DayDetailKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 8 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 9 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 10 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 11 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 12 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 13 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 14 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 15 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 16 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,991:1\n154#2:992\n154#2:1033\n154#2:1191\n164#2:1197\n154#2:1198\n154#2:1199\n154#2:1240\n154#2:1282\n154#2:1318\n154#2:1319\n154#2:1320\n154#2:1321\n154#2:1332\n154#2:1416\n154#2:1487\n164#2:1505\n154#2:1506\n154#2:1542\n154#2:1584\n154#2:1590\n154#2:1591\n154#2:1685\n154#2:1753\n164#2:1754\n154#2:1755\n154#2:1756\n154#2:1814\n154#2:1815\n154#2:1816\n154#2:1817\n154#2:1818\n154#2:1819\n154#2:1843\n154#2:1844\n154#2:1850\n154#2:1851\n154#2:1852\n154#2:1853\n154#2:1854\n154#2:1856\n154#2:1858\n154#2:1871\n154#2:1874\n154#2:1875\n154#2:1876\n154#2:1877\n154#2:1878\n154#2:1879\n154#2:1881\n154#2:1882\n74#3,6:993\n80#3:1027\n84#3:1032\n78#3,2:1072\n80#3:1102\n84#3:1107\n74#3,6:1113\n80#3:1147\n84#3:1204\n74#3,6:1205\n80#3:1239\n84#3:1383\n74#3,6:1417\n80#3:1451\n74#3,6:1507\n80#3:1541\n84#3:1547\n74#3,6:1548\n80#3:1582\n84#3:1589\n84#3:1636\n78#4,11:999\n91#4:1031\n78#4,11:1039\n78#4,11:1074\n91#4:1106\n91#4:1111\n78#4,11:1119\n78#4,11:1162\n91#4:1195\n91#4:1203\n78#4,11:1211\n78#4,11:1247\n78#4,11:1289\n91#4:1325\n91#4:1330\n78#4,11:1339\n91#4:1377\n91#4:1382\n78#4,11:1423\n78#4,11:1458\n91#4:1503\n78#4,11:1513\n91#4:1546\n78#4,11:1554\n91#4:1588\n78#4,11:1598\n91#4:1630\n91#4:1635\n78#4,11:1710\n78#4,11:1763\n91#4:1795\n91#4:1800\n456#5,8:1010\n464#5,3:1024\n467#5,3:1028\n456#5,8:1050\n464#5,3:1064\n456#5,8:1085\n464#5,3:1099\n467#5,3:1103\n467#5,3:1108\n456#5,8:1130\n464#5,3:1144\n456#5,8:1173\n464#5,3:1187\n467#5,3:1192\n467#5,3:1200\n456#5,8:1222\n464#5,3:1236\n456#5,8:1258\n464#5,3:1272\n456#5,8:1300\n464#5,3:1314\n467#5,3:1322\n467#5,3:1327\n456#5,8:1350\n464#5,3:1364\n467#5,3:1374\n467#5,3:1379\n456#5,8:1434\n464#5,3:1448\n456#5,8:1469\n464#5,3:1483\n467#5,3:1500\n456#5,8:1524\n464#5,3:1538\n467#5,3:1543\n456#5,8:1565\n464#5,3:1579\n467#5,3:1585\n456#5,8:1609\n464#5,3:1623\n467#5,3:1627\n467#5,3:1632\n456#5,8:1721\n464#5,3:1735\n456#5,8:1774\n464#5,3:1788\n467#5,3:1792\n467#5,3:1797\n3737#6,6:1018\n3737#6,6:1058\n3737#6,6:1093\n3737#6,6:1138\n3737#6,6:1181\n3737#6,6:1230\n3737#6,6:1266\n3737#6,6:1308\n3737#6,6:1358\n3737#6,6:1442\n3737#6,6:1477\n3737#6,6:1532\n3737#6,6:1573\n3737#6,6:1617\n3737#6,6:1729\n3737#6,6:1782\n69#7,5:1034\n74#7:1067\n78#7:1112\n68#7,6:1241\n74#7:1275\n68#7,6:1283\n74#7:1317\n78#7:1326\n78#7:1331\n68#7,6:1333\n74#7:1367\n78#7:1378\n68#7,6:1592\n74#7:1626\n78#7:1631\n68#7,6:1704\n74#7:1738\n68#7,6:1757\n74#7:1791\n78#7:1796\n78#7:1801\n37#8:1068\n36#8,3:1069\n1225#9,6:1148\n1225#9,6:1154\n1225#9,6:1276\n1225#9,6:1368\n1225#9,6:1384\n1225#9,6:1390\n1225#9,6:1398\n1225#9,6:1404\n1225#9,6:1410\n1225#9,6:1488\n1225#9,6:1494\n1225#9,6:1657\n1225#9,6:1663\n1225#9,6:1669\n1225#9,3:1675\n1228#9,3:1682\n1225#9,6:1686\n1225#9,6:1692\n1225#9,6:1698\n1225#9,6:1740\n1225#9,6:1747\n1225#9,6:1802\n1225#9,6:1808\n91#10,2:1160\n93#10:1190\n97#10:1196\n87#10,6:1452\n93#10:1486\n97#10:1504\n77#11:1396\n77#11:1397\n77#11:1739\n77#11:1746\n1#12:1583\n1#12:1654\n360#13,7:1637\n1617#13,9:1644\n1869#13:1653\n1870#13:1655\n1626#13:1656\n1563#13:1678\n1634#13,3:1679\n1573#13:1845\n1604#13,4:1846\n1869#13:1855\n1870#13:1857\n1563#13:1859\n1634#13,3:1860\n1563#13:1863\n1634#13,3:1864\n1563#13:1867\n1634#13,3:1868\n1878#13,2:1872\n1880#13:1880\n81#14:1820\n107#14,2:1821\n81#14:1823\n107#14,2:1824\n81#14:1834\n107#14,2:1835\n81#14:1837\n107#14,2:1838\n81#14:1840\n107#14,2:1841\n78#15:1826\n111#15,2:1827\n64#16,5:1829\n*S KotlinDebug\n*F\n+ 1 DayDetail.kt\ncom/heytap/health/sunshine/ui/compose/DayDetailKt\n*L\n116#1:992\n184#1:1033\n245#1:1191\n252#1:1197\n253#1:1198\n268#1:1199\n282#1:1240\n310#1:1282\n315#1:1318\n320#1:1319\n328#1:1320\n331#1:1321\n337#1:1332\n444#1:1416\n468#1:1487\n480#1:1505\n481#1:1506\n492#1:1542\n561#1:1584\n574#1:1590\n575#1:1591\n655#1:1685\n928#1:1753\n929#1:1754\n929#1:1755\n930#1:1756\n149#1:1814\n150#1:1815\n153#1:1816\n163#1:1817\n290#1:1818\n291#1:1819\n710#1:1843\n711#1:1844\n722#1:1850\n732#1:1851\n739#1:1852\n750#1:1853\n759#1:1854\n773#1:1856\n787#1:1858\n818#1:1871\n846#1:1874\n847#1:1875\n857#1:1876\n859#1:1877\n863#1:1878\n888#1:1879\n909#1:1881\n910#1:1882\n115#1:993,6\n115#1:1027\n115#1:1032\n200#1:1072,2\n200#1:1102\n200#1:1107\n215#1:1113,6\n215#1:1147\n215#1:1204\n278#1:1205,6\n278#1:1239\n278#1:1383\n446#1:1417,6\n446#1:1451\n485#1:1507,6\n485#1:1541\n485#1:1547\n501#1:1548,6\n501#1:1582\n501#1:1589\n446#1:1636\n115#1:999,11\n115#1:1031\n183#1:1039,11\n200#1:1074,11\n200#1:1106\n183#1:1111\n215#1:1119,11\n220#1:1162,11\n220#1:1195\n215#1:1203\n278#1:1211,11\n281#1:1247,11\n309#1:1289,11\n309#1:1325\n281#1:1330\n339#1:1339,11\n339#1:1377\n278#1:1382\n446#1:1423,11\n451#1:1458,11\n451#1:1503\n485#1:1513,11\n485#1:1546\n501#1:1554,11\n501#1:1588\n571#1:1598,11\n571#1:1630\n446#1:1635\n652#1:1710,11\n902#1:1763,11\n902#1:1795\n652#1:1800\n115#1:1010,8\n115#1:1024,3\n115#1:1028,3\n183#1:1050,8\n183#1:1064,3\n200#1:1085,8\n200#1:1099,3\n200#1:1103,3\n183#1:1108,3\n215#1:1130,8\n215#1:1144,3\n220#1:1173,8\n220#1:1187,3\n220#1:1192,3\n215#1:1200,3\n278#1:1222,8\n278#1:1236,3\n281#1:1258,8\n281#1:1272,3\n309#1:1300,8\n309#1:1314,3\n309#1:1322,3\n281#1:1327,3\n339#1:1350,8\n339#1:1364,3\n339#1:1374,3\n278#1:1379,3\n446#1:1434,8\n446#1:1448,3\n451#1:1469,8\n451#1:1483,3\n451#1:1500,3\n485#1:1524,8\n485#1:1538,3\n485#1:1543,3\n501#1:1565,8\n501#1:1579,3\n501#1:1585,3\n571#1:1609,8\n571#1:1623,3\n571#1:1627,3\n446#1:1632,3\n652#1:1721,8\n652#1:1735,3\n902#1:1774,8\n902#1:1788,3\n902#1:1792,3\n652#1:1797,3\n115#1:1018,6\n183#1:1058,6\n200#1:1093,6\n215#1:1138,6\n220#1:1181,6\n278#1:1230,6\n281#1:1266,6\n309#1:1308,6\n339#1:1358,6\n446#1:1442,6\n451#1:1477,6\n485#1:1532,6\n501#1:1573,6\n571#1:1617,6\n652#1:1729,6\n902#1:1782,6\n183#1:1034,5\n183#1:1067\n183#1:1112\n281#1:1241,6\n281#1:1275\n309#1:1283,6\n309#1:1317\n309#1:1326\n281#1:1331\n339#1:1333,6\n339#1:1367\n339#1:1378\n571#1:1592,6\n571#1:1626\n571#1:1631\n652#1:1704,6\n652#1:1738\n902#1:1757,6\n902#1:1791\n902#1:1796\n652#1:1801\n196#1:1068\n196#1:1069,3\n223#1:1148,6\n224#1:1154,6\n289#1:1276,6\n360#1:1368,6\n387#1:1384,6\n388#1:1390,6\n391#1:1398,6\n393#1:1404,6\n408#1:1410,6\n471#1:1488,6\n472#1:1494,6\n639#1:1657,6\n640#1:1663,6\n641#1:1669,6\n644#1:1675,3\n644#1:1682,3\n656#1:1686,6\n657#1:1692,6\n673#1:1698,6\n708#1:1740,6\n904#1:1747,6\n962#1:1802,6\n148#1:1808,6\n220#1:1160,2\n220#1:1190\n220#1:1196\n451#1:1452,6\n451#1:1486\n451#1:1504\n389#1:1396\n390#1:1397\n702#1:1739\n900#1:1746\n600#1:1654\n592#1:1637,7\n600#1:1644,9\n600#1:1653\n600#1:1655\n600#1:1656\n646#1:1678\n646#1:1679,3\n715#1:1845\n715#1:1846,4\n768#1:1855\n768#1:1857\n793#1:1859\n793#1:1860,3\n809#1:1863\n809#1:1864,3\n817#1:1867\n817#1:1868,3\n839#1:1872,2\n839#1:1880\n387#1:1820\n387#1:1821,2\n388#1:1823\n388#1:1824,2\n639#1:1834\n639#1:1835,2\n640#1:1837\n640#1:1838,2\n641#1:1840\n641#1:1841,2\n391#1:1826\n391#1:1827,2\n405#1:1829,5\n*E\n"})
/* loaded from: classes11.dex */
public final class DayDetailKt {
    public static final Unit A(SunshineStat sunshineStat, int i, Composer composer, int i2) {
        z(sunshineStat, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x056c  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0578  */
    /* JADX WARN: Removed duplicated region for block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0396  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void B(Modifier modifier, int i, Composer composer, final int i2, final int i3) {
        final Modifier modifier2;
        int i4;
        final int i5;
        final int i6;
        Alignment.Companion companion;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        Modifier.Companion companion2;
        int currentCompositeKeyHash2;
        Composer composerM1583constructorimpl2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        BoxScopeInstance boxScopeInstance;
        int currentCompositeKeyHash3;
        Composer composerM1583constructorimpl3;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3;
        int i7;
        int currentCompositeKeyHash4;
        Composer composerM1583constructorimpl4;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4;
        FontWeight.Companion companion3;
        Composer composer2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1162466703);
        int i8 = i3 & 1;
        if (i8 != 0) {
            i4 = i2 | 6;
            modifier2 = modifier;
        } else if ((i2 & 6) == 0) {
            modifier2 = modifier;
            i4 = (composerStartRestartGroup.changed(modifier2) ? 4 : 2) | i2;
        } else {
            modifier2 = modifier;
            i4 = i2;
        }
        int i9 = 2 & i3;
        if (i9 == 0) {
            if ((i2 & 48) == 0) {
                i5 = i;
                i4 |= composerStartRestartGroup.changed(i5) ? 32 : 16;
            }
            if ((i4 & 19) == 18 || !composerStartRestartGroup.getSkipping()) {
                Modifier modifier3 = i8 == 0 ? Modifier.INSTANCE : modifier2;
                i6 = i9 == 0 ? 50 : i5;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1162466703, i4, -1, "com.heytap.health.sunshine.ui.compose.Progress (DayDetail.kt:276)");
                }
                composerStartRestartGroup.startReplaceableGroup(-483455358);
                Arrangement.Vertical top = Arrangement.INSTANCE.getTop();
                companion = Alignment.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion.getStart(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor = companion4.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifier3);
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
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion4.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion4.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion4.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                companion2 = Modifier.INSTANCE;
                Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(companion2, Dp.m4370constructorimpl(30));
                composerStartRestartGroup.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion.getTopStart(), false, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor2 = companion4.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM589height3ABfNKs);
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
                Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRememberBoxMeasurePolicy, companion4.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion4.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = companion4.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                boxScopeInstance = BoxScopeInstance.INSTANCE;
                if (i6 <= 0) {
                    composerStartRestartGroup.startReplaceGroup(-1198416136);
                    Modifier modifierAlign = boxScopeInstance.align(SizeKt.fillMaxSize$default(companion2, 0.0f, 1, null), companion.getTopStart());
                    boolean z = (i4 & 112) == 32;
                    Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.o65
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return DayDetailKt.C(i6, (DrawScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    CanvasKt.Canvas(modifierAlign, (Function1) objRememberedValue, composerStartRestartGroup, 0);
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1208869491);
                }
                composerStartRestartGroup.endReplaceGroup();
                float f = 4;
                Modifier modifierClip = ClipKt.clip(companion2, RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f)));
                composerStartRestartGroup.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(companion.getTopStart(), false, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor3 = companion4.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierClip);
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
                Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRememberBoxMeasurePolicy2, companion4.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion4.getSetResolvedCompositionLocals());
                setCompositeKeyHash3 = companion4.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                float f2 = 8;
                Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxSize$default(companion2, 0.0f, 1, null), 0.0f, Dp.m4370constructorimpl(f2), 0.0f, 0.0f, 13, null);
                i7 = R$color.lib_base_colorBlack;
                BoxKt.Box(BackgroundKt.m201backgroundbw27NRU(modifierM558paddingqDBjuR0$default, Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(i7, composerStartRestartGroup, 0), 0.08f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f))), composerStartRestartGroup, 0);
                BoxKt.Box(BackgroundKt.background$default(PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth(companion2, i6 / 100.0f), 0.0f, 1, null), 0.0f, Dp.m4370constructorimpl(f2), 0.0f, 0.0f, 13, null), Brush.Companion.m2008horizontalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4286438656L)), Color.m2049boximpl(ColorKt.Color(4279687754L))}), 0.0f, 0.0f, 0, 14, (Object) null), RoundedCornerShapeKt.m825RoundedCornerShapea9UjIt4$default(Dp.m4370constructorimpl(f), 0.0f, 0.0f, Dp.m4370constructorimpl(f), 6, null), 0.0f, 4, null), composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion2, Dp.m4370constructorimpl(f)), composerStartRestartGroup, 6);
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion2, 0.0f, 1, null);
                composerStartRestartGroup.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy3 = BoxKt.rememberBoxMeasurePolicy(companion.getTopStart(), false, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor4 = companion4.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default);
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.useNode();
                } else {
                    composerStartRestartGroup.createNode(constructor4);
                }
                composerM1583constructorimpl4 = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyRememberBoxMeasurePolicy3, companion4.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap4, companion4.getSetResolvedCompositionLocals());
                setCompositeKeyHash4 = companion4.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                    composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                    composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                }
                function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                String strH = c3d.h(0);
                long sp = TextUnitKt.getSp(10);
                companion3 = FontWeight.INSTANCE;
                int i10 = i4;
                TextKt.m1514Text4IGK_g(strH, boxScopeInstance.align(companion2, companion.getCenterStart()), Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(i7, composerStartRestartGroup, 0), 0.26f, 0.0f, 0.0f, 0.0f, 14, null), sp, (FontStyle) null, companion3.getNormal(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(14), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 6, 130000);
                if (1 <= i6 || i6 >= 100) {
                    composerStartRestartGroup.startReplaceGroup(-2006119200);
                    composer2 = composerStartRestartGroup;
                    TextKt.m1514Text4IGK_g(c3d.f(100), boxScopeInstance.align(companion2, companion.getCenterEnd()), Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(i7, composerStartRestartGroup, 0), 0.26f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(10), (FontStyle) null, companion3.getNormal(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(14), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 199680, 6, 130000);
                    composer2.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-2007124158);
                    String strF = c3d.f(i6);
                    long sp2 = TextUnitKt.getSp(10);
                    FontWeight normal = companion3.getNormal();
                    long jM2058copywmQWz5c$default = Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(i7, composerStartRestartGroup, 0), 0.26f, 0.0f, 0.0f, 0.0f, 14, null);
                    long sp3 = TextUnitKt.getSp(14);
                    int iM4262getCentere0LSkKk = TextAlign.INSTANCE.m4262getCentere0LSkKk();
                    boolean z2 = (i10 & 112) == 32;
                    Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (z2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function3() { // from class: com.oplus.aiunit.vision.p65
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return DayDetailKt.D(i6, (MeasureScope) obj, (Measurable) obj2, (Constraints) obj3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composer2 = composerStartRestartGroup;
                    TextKt.m1514Text4IGK_g(strF, LayoutModifierKt.layout(companion2, (Function3) objRememberedValue2), jM2058copywmQWz5c$default, sp2, (FontStyle) null, normal, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m4255boximpl(iM4262getCentere0LSkKk), sp3, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 199680, 6, 129488);
                    composer2.endReplaceGroup();
                }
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
                i5 = i6;
                modifier2 = modifier3;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                composer2 = composerStartRestartGroup;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.q65
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return DayDetailKt.F(modifier2, i5, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i4 |= 48;
        i5 = i;
        if ((i4 & 19) == 18) {
            if (i8 == 0) {
            }
            if (i9 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            Arrangement.Vertical top2 = Arrangement.INSTANCE.getTop();
            companion = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(top2, companion.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion42 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor5 = companion42.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf5 = LayoutKt.modifierMaterializerOf(modifier3);
            if (composerStartRestartGroup.getApplier() == null) {
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
            }
            composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy2, companion42.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap5, companion42.getSetResolvedCompositionLocals());
            setCompositeKeyHash = companion42.getSetCompositeKeyHash();
            if (!composerM1583constructorimpl.getInserting()) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                function3ModifierMaterializerOf5.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                companion2 = Modifier.INSTANCE;
                Modifier modifierM589height3ABfNKs2 = SizeKt.m589height3ABfNKs(companion2, Dp.m4370constructorimpl(30));
                composerStartRestartGroup.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy4 = BoxKt.rememberBoxMeasurePolicy(companion.getTopStart(), false, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap22 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor22 = companion42.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf22 = LayoutKt.modifierMaterializerOf(modifierM589height3ABfNKs2);
                if (composerStartRestartGroup.getApplier() == null) {
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                }
                composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRememberBoxMeasurePolicy4, companion42.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap22, companion42.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = companion42.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl2.getInserting()) {
                    composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    function3ModifierMaterializerOf22.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    boxScopeInstance = BoxScopeInstance.INSTANCE;
                    if (i6 <= 0) {
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    float f3 = 4;
                    Modifier modifierClip2 = ClipKt.clip(companion2, RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f3)));
                    composerStartRestartGroup.startReplaceableGroup(733328855);
                    MeasurePolicy measurePolicyRememberBoxMeasurePolicy22 = BoxKt.rememberBoxMeasurePolicy(companion.getTopStart(), false, composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap32 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor32 = companion42.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf32 = LayoutKt.modifierMaterializerOf(modifierClip2);
                    if (composerStartRestartGroup.getApplier() == null) {
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                    }
                    composerM1583constructorimpl3 = Updater.m1583constructorimpl(composerStartRestartGroup);
                    Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRememberBoxMeasurePolicy22, companion42.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap32, companion42.getSetResolvedCompositionLocals());
                    setCompositeKeyHash3 = companion42.getSetCompositeKeyHash();
                    if (!composerM1583constructorimpl3.getInserting()) {
                        composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        function3ModifierMaterializerOf32.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(2058660585);
                        float f22 = 8;
                        Modifier modifierM558paddingqDBjuR0$default2 = PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxSize$default(companion2, 0.0f, 1, null), 0.0f, Dp.m4370constructorimpl(f22), 0.0f, 0.0f, 13, null);
                        i7 = R$color.lib_base_colorBlack;
                        BoxKt.Box(BackgroundKt.m201backgroundbw27NRU(modifierM558paddingqDBjuR0$default2, Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(i7, composerStartRestartGroup, 0), 0.08f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f3))), composerStartRestartGroup, 0);
                        BoxKt.Box(BackgroundKt.background$default(PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth(companion2, i6 / 100.0f), 0.0f, 1, null), 0.0f, Dp.m4370constructorimpl(f22), 0.0f, 0.0f, 13, null), Brush.Companion.m2008horizontalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4286438656L)), Color.m2049boximpl(ColorKt.Color(4279687754L))}), 0.0f, 0.0f, 0, 14, (Object) null), RoundedCornerShapeKt.m825RoundedCornerShapea9UjIt4$default(Dp.m4370constructorimpl(f3), 0.0f, 0.0f, Dp.m4370constructorimpl(f3), 6, null), 0.0f, 4, null), composerStartRestartGroup, 0);
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                        SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion2, Dp.m4370constructorimpl(f3)), composerStartRestartGroup, 6);
                        Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(companion2, 0.0f, 1, null);
                        composerStartRestartGroup.startReplaceableGroup(733328855);
                        MeasurePolicy measurePolicyRememberBoxMeasurePolicy32 = BoxKt.rememberBoxMeasurePolicy(companion.getTopStart(), false, composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(-1323940314);
                        currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap42 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Function0<ComposeUiNode> constructor42 = companion42.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf42 = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default2);
                        if (composerStartRestartGroup.getApplier() == null) {
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                        }
                        composerM1583constructorimpl4 = Updater.m1583constructorimpl(composerStartRestartGroup);
                        Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyRememberBoxMeasurePolicy32, companion42.getSetMeasurePolicy());
                        Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap42, companion42.getSetResolvedCompositionLocals());
                        setCompositeKeyHash4 = companion42.getSetCompositeKeyHash();
                        if (!composerM1583constructorimpl4.getInserting()) {
                            composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                            composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                            function3ModifierMaterializerOf42.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                            composerStartRestartGroup.startReplaceableGroup(2058660585);
                            String strH2 = c3d.h(0);
                            long sp4 = TextUnitKt.getSp(10);
                            companion3 = FontWeight.INSTANCE;
                            int i102 = i4;
                            TextKt.m1514Text4IGK_g(strH2, boxScopeInstance.align(companion2, companion.getCenterStart()), Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(i7, composerStartRestartGroup, 0), 0.26f, 0.0f, 0.0f, 0.0f, 14, null), sp4, (FontStyle) null, companion3.getNormal(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(14), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 6, 130000);
                            if (1 <= i6) {
                                composerStartRestartGroup.startReplaceGroup(-2006119200);
                                composer2 = composerStartRestartGroup;
                                TextKt.m1514Text4IGK_g(c3d.f(100), boxScopeInstance.align(companion2, companion.getCenterEnd()), Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(i7, composerStartRestartGroup, 0), 0.26f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(10), (FontStyle) null, companion3.getNormal(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(14), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 199680, 6, 130000);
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
                                }
                                i5 = i6;
                                modifier2 = modifier3;
                            }
                        }
                    }
                }
            }
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final Unit C(int i, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float fMo305toPx0680j_4 = Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(8));
        float fMo305toPx0680j_42 = Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(6));
        float fM1887getWidthimpl = Size.m1887getWidthimpl(Canvas.mo2602getSizeNHjbRc()) * (i / 100.0f);
        Path Path = AndroidPath_androidKt.Path();
        Path.moveTo(fM1887getWidthimpl, fMo305toPx0680j_42);
        float f = fMo305toPx0680j_4 / 2;
        Path.lineTo(fM1887getWidthimpl - f, 0.0f);
        Path.lineTo(fM1887getWidthimpl + f, 0.0f);
        Path.close();
        DrawScope.m2593drawPathLG529CI$default(Canvas, Path, ColorKt.Color(w0h.e(R$color.lib_base_colorBlack)), 0.0f, null, null, 0, 60, null);
        return Unit.INSTANCE;
    }

    public static final MeasureResult D(int i, MeasureScope layout, Measurable measurable, Constraints constraints) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        final Placeable placeableMo3323measureBRTryo0 = measurable.mo3323measureBRTryo0(constraints.getValue());
        final int iCoerceIn = RangesKt.coerceIn(((int) ((Constraints.m4326getMaxWidthimpl(constraints.getValue()) * i) / 100.0f)) - (placeableMo3323measureBRTryo0.getWidth() / 2), 0, Constraints.m4326getMaxWidthimpl(constraints.getValue()) - placeableMo3323measureBRTryo0.getWidth());
        return MeasureScope.layout$default(layout, placeableMo3323measureBRTryo0.getWidth(), placeableMo3323measureBRTryo0.getHeight(), null, new Function1() { // from class: com.oplus.aiunit.vision.y55
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DayDetailKt.E(placeableMo3323measureBRTryo0, iCoerceIn, (Placeable.PlacementScope) obj);
            }
        }, 4, null);
    }

    public static final Unit E(Placeable placeable, int i, Placeable.PlacementScope layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Placeable.PlacementScope.placeRelative$default(layout, placeable, i, 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    public static final Unit F(Modifier modifier, int i, int i2, int i3, Composer composer, int i4) {
        B(modifier, i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void G(int i, int i2, boolean z, @Nullable Composer composer, final int i3, final int i4) {
        int i5;
        int i6;
        final int i7;
        int i8;
        boolean z2;
        final int i9;
        final boolean z3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(1708437815);
        int i10 = i4 & 1;
        if (i10 != 0) {
            i6 = i3 | 6;
            i5 = i;
        } else if ((i3 & 6) == 0) {
            i5 = i;
            i6 = (composerStartRestartGroup.changed(i5) ? 4 : 2) | i3;
        } else {
            i5 = i;
            i6 = i3;
        }
        int i11 = i4 & 2;
        if (i11 != 0) {
            i6 |= 48;
        } else {
            if ((i3 & 48) == 0) {
                i7 = i2;
                i6 |= composerStartRestartGroup.changed(i7) ? 32 : 16;
            }
            i8 = i4 & 4;
            if (i8 != 0) {
                if ((i3 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                    z2 = z;
                    i6 |= composerStartRestartGroup.changed(z2) ? 256 : 128;
                }
                if ((i6 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
                    composerStartRestartGroup.skipToGroupEnd();
                    i9 = i5;
                    z3 = z2;
                } else {
                    i9 = i10 == 0 ? 20 : i5;
                    if (i11 != 0) {
                        i7 = 30;
                    }
                    final boolean z4 = i8 == 0 ? true : z2;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1708437815, i6, -1, "com.heytap.health.sunshine.ui.compose.SunCircleProgress (DayDetail.kt:135)");
                    }
                    x(!z4 ? i9 : 0, i7, ColorKt.Color(4294945830L), ColorKt.Color(4294954022L), ComposableLambdaKt.rememberComposableLambda(870169033, true, new Function2() { // from class: com.oplus.aiunit.vision.f65
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return DayDetailKt.H(z4, i9, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, (i6 & 112) | 28032, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z3 = z4;
                }
                final int i12 = i7;
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.j65
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return DayDetailKt.J(i9, i12, z3, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i6 |= RendererCapabilities.DECODER_SUPPORT_MASK;
            z2 = z;
            if ((i6 & 147) == 146) {
                if (i10 == 0) {
                }
                if (i11 != 0) {
                }
                if (i8 == 0) {
                }
                if (ComposerKt.isTraceInProgress()) {
                }
                x(!z4 ? i9 : 0, i7, ColorKt.Color(4294945830L), ColorKt.Color(4294954022L), ComposableLambdaKt.rememberComposableLambda(870169033, true, new Function2() { // from class: com.oplus.aiunit.vision.f65
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return DayDetailKt.H(z4, i9, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, (i6 & 112) | 28032, 0);
                if (ComposerKt.isTraceInProgress()) {
                }
                z3 = z4;
            }
            final int i122 = i7;
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
            }
        }
        i7 = i2;
        i8 = i4 & 4;
        if (i8 != 0) {
        }
        z2 = z;
        if ((i6 & 147) == 146) {
        }
        final int i1222 = i7;
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit H(boolean z, int i, int i2, Composer composer, int i3) {
        String str;
        if ((i3 & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(870169033, i3, -1, "com.heytap.health.sunshine.ui.compose.SunCircleProgress.<anonymous> (DayDetail.kt:142)");
            }
            Painter painterPainterResource = PainterResources_androidKt.painterResource(R$drawable.health_sunshine_progress_icon, composer, 0);
            long jColor = ColorKt.Color(4294954022L);
            Modifier.Companion companion = Modifier.INSTANCE;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.n65
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DayDetailKt.I((SemanticsPropertyReceiver) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            IconKt.m1364Iconww6aTOc(painterPainterResource, (String) null, SizeKt.m603size3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(SemanticsModifierKt.clearAndSetSemantics(companion, (Function1) objRememberedValue), 0.0f, Dp.m4370constructorimpl(42), 0.0f, 0.0f, 13, null), Dp.m4370constructorimpl(36)), jColor, composer, 3120, 0);
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(4)), composer, 6);
            if (z) {
                composer.startReplaceGroup(-1286168275);
                str = c3d.h(i) + StringResources_androidKt.stringResource(R$string.health_sunshine_minutes_unit, composer, 0);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1216407245);
                composer.endReplaceGroup();
                str = "--";
            }
            long sp = TextUnitKt.getSp(32);
            FontWeight.Companion companion2 = FontWeight.INSTANCE;
            FontWeight semiBold = companion2.getSemiBold();
            int i4 = R$color.lib_base_colorBlack;
            TextKt.m1514Text4IGK_g(str, (Modifier) null, Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(i4, composer, 0), 0.9f, 0.0f, 0.0f, 0.0f, 14, null), sp, (FontStyle) null, semiBold, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(46), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 199680, 6, 130002);
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(2)), composer, 6);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.health_sunshine_target_minutes, new Object[]{Integer.valueOf(i2)}, composer, 0), (Modifier) null, Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(i4, composer, 0), 0.55f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(14), (FontStyle) null, companion2.getNormal(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(21), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 199680, 6, 130002);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit I(SemanticsPropertyReceiver clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    public static final Unit J(int i, int i2, boolean z, int i3, int i4, Composer composer, int i5) {
        G(i, i2, z, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void K(@Nullable List<SunshineAdviceItem> list, @Nullable Composer composer, final int i, final int i2) {
        final List<SunshineAdviceItem> list2;
        int i3;
        int i4;
        Object next;
        int i5;
        int i6;
        int i7;
        Integer uvIndex;
        Composer composerStartRestartGroup = composer.startRestartGroup(-944518889);
        int i8 = i2 & 1;
        if (i8 != 0) {
            i3 = i | 6;
            list2 = list;
        } else if ((i & 6) == 0) {
            list2 = list;
            i3 = (composerStartRestartGroup.changedInstance(list2) ? 4 : 2) | i;
        } else {
            list2 = list;
            i3 = i;
        }
        if ((i3 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            List<SunshineAdviceItem> listEmptyList = i8 != 0 ? CollectionsKt.emptyList() : list2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-944518889, i3, -1, "com.heytap.health.sunshine.ui.compose.SunshineAdvice (DayDetail.kt:385)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(listEmptyList, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new Pair(0L, 0L), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState2 = (MutableState) objRememberedValue2;
            final Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            final LifecycleOwner lifecycleOwner = (LifecycleOwner) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = SnapshotIntStateKt.mutableIntStateOf(0);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final MutableIntState mutableIntState = (MutableIntState) objRememberedValue3;
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(lifecycleOwner);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue4 == companion.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.oplus.aiunit.vision.v55
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DayDetailKt.R(lifecycleOwner, context, mutableIntState, (DisposableEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            EffectsKt.DisposableEffect(lifecycleOwner, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue4, composerStartRestartGroup, 0);
            Integer numValueOf = Integer.valueOf(P(mutableIntState));
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(context);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue5 == companion.getEmpty()) {
                objRememberedValue5 = new DayDetailKt$SunshineAdvice$2$1(context, mutableState, mutableState2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            EffectsKt.LaunchedEffect(numValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue5, composerStartRestartGroup, 0);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion2, Dp.m4370constructorimpl(16)), composerStartRestartGroup, 6);
            Modifier modifierZ = k5l.z(SizeKt.wrapContentHeight$default(companion2, null, false, 3, null));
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
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierZ);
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
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion2, 0.0f, 1, null);
            Alignment.Vertical centerVertically = companion3.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically, composerStartRestartGroup, 48);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion4.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion4.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            Modifier modifierWeight$default = RowScope.weight$default(RowScopeInstance.INSTANCE, companion2, 1.0f, false, 2, null);
            String strStringResource = StringResources_androidKt.stringResource(R$string.health_sunshine_advice_title_label, composerStartRestartGroup, 0);
            long sp = TextUnitKt.getSp(16);
            FontWeight.Companion companion5 = FontWeight.INSTANCE;
            FontWeight medium = companion5.getMedium();
            int i9 = R$color.lib_base_colorBlack;
            List<SunshineAdviceItem> list3 = listEmptyList;
            TextKt.m1514Text4IGK_g(strStringResource, modifierWeight$default, ColorResources_androidKt.colorResource(i9, composerStartRestartGroup, 0), sp, (FontStyle) null, medium, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 131024);
            Painter painterPainterResource = PainterResources_androidKt.painterResource(R$drawable.health_sunshine_info_icon, composerStartRestartGroup, 0);
            String strStringResource2 = StringResources_androidKt.stringResource(R$string.health_sunshine_advice_info_icon_desc, composerStartRestartGroup, 0);
            long jColorResource = ColorResources_androidKt.colorResource(com.heytap.health.health_base.R$color.health_base_black, composerStartRestartGroup, 0);
            Modifier modifierM603size3ABfNKs = SizeKt.m603size3ABfNKs(companion2, Dp.m4370constructorimpl(20));
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == companion.getEmpty()) {
                objRememberedValue6 = InteractionSourceKt.MutableInteractionSource();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue6;
            boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(context);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance3 || objRememberedValue7 == companion.getEmpty()) {
                objRememberedValue7 = new Function0() { // from class: com.oplus.aiunit.vision.w55
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DayDetailKt.T(context);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            IconKt.m1364Iconww6aTOc(painterPainterResource, strStringResource2, ClickableKt.m234clickableO2vRcR0$default(modifierM603size3ABfNKs, mutableInteractionSource, null, false, null, null, (Function0) objRememberedValue7, 28, null), jColorResource, composerStartRestartGroup, 0, 0);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            DividerKt.m1316DivideroMI9zvI(PaddingKt.m556paddingVpY3zN4$default(companion2, 0.0f, Dp.m4370constructorimpl(12), 1, null), Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(i9, composerStartRestartGroup, 0), 0.1f, 0.0f, 0.0f, 0.0f, 14, null), Dp.m4370constructorimpl((float) 0.33d), 0.0f, composerStartRestartGroup, TemplateImageItem.DEFAULT_WIDTH, 8);
            if (L(mutableState).isEmpty()) {
                composerStartRestartGroup.startReplaceGroup(-727938062);
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(companion2, 0.0f, 1, null);
                composerStartRestartGroup.startReplaceableGroup(-483455358);
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion3.getStart(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor3 = companion4.getConstructor();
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
                Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyColumnMeasurePolicy2, companion4.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion4.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion4.getSetCompositeKeyHash();
                if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                String strStringResource3 = StringResources_androidKt.stringResource(R$string.health_sunshine_advice_empty_title, composerStartRestartGroup, 0);
                long sp2 = TextUnitKt.getSp(20);
                FontWeight medium2 = companion5.getMedium();
                i4 = 14;
                TextKt.m1514Text4IGK_g(strStringResource3, (Modifier) null, Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(i9, composerStartRestartGroup, 0), 0.9f, 0.0f, 0.0f, 0.0f, 14, null), sp2, (FontStyle) null, medium2, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 131026);
                SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion2, Dp.m4370constructorimpl(4)), composerStartRestartGroup, 6);
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.health_sunshine_advice_empty_desc, composerStartRestartGroup, 0), (Modifier) null, Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(i9, composerStartRestartGroup, 0), 0.54f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(20), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 6, 130034);
                composerStartRestartGroup = composerStartRestartGroup;
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceGroup();
            } else {
                i4 = 14;
                composerStartRestartGroup.startReplaceGroup(-727079672);
                Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(companion2, 0.0f, 1, null);
                composerStartRestartGroup.startReplaceableGroup(-483455358);
                MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion3.getStart(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor4 = companion4.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default3);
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
                Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyColumnMeasurePolicy3, companion4.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap4, companion4.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = companion4.getSetCompositeKeyHash();
                if (composerM1583constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                    composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                    composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                }
                function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                long jCurrentTimeMillis = System.currentTimeMillis();
                Pair<Long, Long> pairN = N(mutableState2);
                long jLongValue = pairN.component1().longValue();
                long jLongValue2 = pairN.component2().longValue();
                boolean z = jLongValue > 0 && jLongValue2 > 0 && jCurrentTimeMillis > jLongValue2;
                boolean z2 = jLongValue > 0 && jLongValue2 > 0 && jCurrentTimeMillis < jLongValue;
                int i10 = Calendar.getInstance().get(11);
                Iterator<T> it = L(mutableState).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (((SunshineAdviceItem) next).getHour() == i10) {
                            break;
                        }
                    }
                }
                SunshineAdviceItem sunshineAdviceItem = (SunshineAdviceItem) next;
                int iIntValue = (sunshineAdviceItem == null || (uvIndex = sunshineAdviceItem.getUvIndex()) == null) ? 0 : uvIndex.intValue();
                if (z) {
                    i6 = R$string.health_sunshine_green_rest_moment;
                    i7 = R$string.health_sunshine_advice_night_desc;
                } else if (z2) {
                    i6 = R$string.health_sunshine_dawn_moment;
                    i7 = R$string.health_sunshine_advice_dawn_desc;
                } else if (iIntValue < 0 || iIntValue >= 3) {
                    if (3 <= iIntValue) {
                        i5 = 6;
                        if (iIntValue < 6) {
                            i6 = R$string.health_sunshine_advice_level_3_5_title;
                            i7 = R$string.health_sunshine_advice_level_3_5_desc;
                        }
                    } else {
                        i5 = 6;
                    }
                    if (i5 <= iIntValue && iIntValue < 8) {
                        i6 = R$string.health_sunshine_advice_level_6_7_title;
                        i7 = R$string.health_sunshine_advice_level_6_7_desc;
                    } else if (8 > iIntValue || iIntValue >= 11) {
                        i6 = R$string.health_sunshine_advice_level_11_plus_title;
                        i7 = R$string.health_sunshine_advice_level_11_plus_desc;
                    } else {
                        i6 = R$string.health_sunshine_advice_level_8_10_title;
                        i7 = R$string.health_sunshine_advice_level_8_10_desc;
                    }
                } else {
                    i6 = R$string.health_sunshine_advice_level_0_2_title;
                    i7 = R$string.health_sunshine_advice_level_0_2_desc;
                }
                String strStringResource4 = StringResources_androidKt.stringResource(i6, composerStartRestartGroup, 0);
                long sp3 = TextUnitKt.getSp(20);
                FontWeight medium3 = FontWeight.INSTANCE.getMedium();
                int i11 = R$color.lib_base_colorBlack;
                TextKt.m1514Text4IGK_g(strStringResource4, (Modifier) null, Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(i11, composerStartRestartGroup, 0), 0.9f, 0.0f, 0.0f, 0.0f, 14, null), sp3, (FontStyle) null, medium3, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 131026);
                SpacerKt.Spacer(SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(4)), composerStartRestartGroup, 6);
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(i7, composerStartRestartGroup, 0), (Modifier) null, Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(i11, composerStartRestartGroup, 0), 0.54f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(20), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 6, 130034);
                composerStartRestartGroup = composerStartRestartGroup;
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceGroup();
            }
            Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m4370constructorimpl(i4), 0.0f, 0.0f, 13, null), Dp.m4370constructorimpl(DMProto$DMCmdId.CMD_DEVICE_AOD_SETTING_CHANGED_SMALL_VALUE));
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion6 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor5 = companion6.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf5 = LayoutKt.modifierMaterializerOf(modifierM589height3ABfNKs);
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
            Updater.m1590setimpl(composerM1583constructorimpl5, measurePolicyRememberBoxMeasurePolicy, companion6.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl5, currentCompositionLocalMap5, companion6.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = companion6.getSetCompositeKeyHash();
            if (composerM1583constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                composerM1583constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                composerM1583constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
            }
            function3ModifierMaterializerOf5.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            V(L(mutableState), composerStartRestartGroup, 0);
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
            list2 = list3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.x55
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DayDetailKt.U(list2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final List<SunshineAdviceItem> L(MutableState<List<SunshineAdviceItem>> mutableState) {
        return mutableState.getValue();
    }

    public static final void M(MutableState<List<SunshineAdviceItem>> mutableState, List<SunshineAdviceItem> list) {
        mutableState.setValue(list);
    }

    public static final Pair<Long, Long> N(MutableState<Pair<Long, Long>> mutableState) {
        return mutableState.getValue();
    }

    public static final void O(MutableState<Pair<Long, Long>> mutableState, Pair<Long, Long> pair) {
        mutableState.setValue(pair);
    }

    public static final int P(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    public static final void Q(MutableIntState mutableIntState, int i) {
        mutableIntState.setIntValue(i);
    }

    public static final DisposableEffectResult R(final LifecycleOwner lifecycleOwner, final Context context, final MutableIntState mutableIntState, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        final LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: com.oplus.aiunit.vision.z55
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                DayDetailKt.S(booleanRef, context, mutableIntState, lifecycleOwner2, event);
            }
        };
        lifecycleOwner.getLifecycle().addObserver(lifecycleEventObserver);
        return new DisposableEffectResult() { // from class: com.heytap.health.sunshine.ui.compose.DayDetailKt$SunshineAdvice$lambda$38$lambda$37$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                lifecycleOwner.getLifecycle().removeObserver(lifecycleEventObserver);
            }
        };
    }

    public static final void S(Ref.BooleanRef booleanRef, Context context, MutableIntState mutableIntState, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_RESUME) {
            if (booleanRef.element) {
                booleanRef.element = false;
            } else if (t0(context)) {
                Q(mutableIntState, P(mutableIntState) + 1);
            }
        }
    }

    public static final Unit T(Context context) {
        v0(context);
        return Unit.INSTANCE;
    }

    public static final Unit U(List list, int i, int i2, Composer composer, int i3) {
        K(list, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void V(@NotNull final List<SunshineAdviceItem> list, @Nullable Composer composer, final int i) {
        int i2;
        Integer numValueOf;
        Object obj;
        final boolean z;
        int i3;
        boolean z2;
        int i4;
        IntSize intSize;
        MutableState mutableState;
        BoxScopeInstance boxScopeInstance;
        Modifier.Companion companion;
        Composer.Companion companion2;
        final MutableState mutableState2;
        Modifier modifier;
        final MutableState mutableState3;
        boolean z3;
        Composer composer2;
        Modifier.Companion companion3;
        int i5;
        final List<SunshineAdviceItem> items = list;
        Intrinsics.checkNotNullParameter(items, "items");
        Composer composerStartRestartGroup = composer.startRestartGroup(1551420331);
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changedInstance(items) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1551420331, i2, -1, "com.heytap.health.sunshine.ui.compose.SunshineAdviceChart (DayDetail.kt:634)");
            }
            Iterator<T> it = items.iterator();
            if (it.hasNext()) {
                Integer uvIndex = ((SunshineAdviceItem) it.next()).getUvIndex();
                numValueOf = Integer.valueOf(uvIndex != null ? uvIndex.intValue() : 0);
                while (it.hasNext()) {
                    Integer uvIndex2 = ((SunshineAdviceItem) it.next()).getUvIndex();
                    Integer numValueOf2 = Integer.valueOf(uvIndex2 != null ? uvIndex2.intValue() : 0);
                    if (numValueOf.compareTo(numValueOf2) < 0) {
                        numValueOf = numValueOf2;
                    }
                }
            } else {
                numValueOf = null;
            }
            int iMax = Math.max(8, numValueOf != null ? numValueOf.intValue() : 0);
            boolean zChanged = composerStartRestartGroup.changed(items);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(-1, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState4 = (MutableState) objRememberedValue;
            boolean zChanged2 = composerStartRestartGroup.changed(items);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Offset.m1807boximpl(OffsetKt.Offset(0.0f, 0.0f)), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState5 = (MutableState) objRememberedValue2;
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion4 = Composer.INSTANCE;
            if (objRememberedValue3 == companion4.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(IntSize.m4532boximpl(IntSize.INSTANCE.m4545getZeroYbymL2g()), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final MutableState mutableState6 = (MutableState) objRememberedValue3;
            boolean zIsEmpty = items.isEmpty();
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == companion4.getEmpty()) {
                int hour = LocalDateTime.now().getHour();
                IntRange intRangeUntil = RangesKt.until(0, 7);
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
                Iterator<Integer> it2 = intRangeUntil.iterator();
                while (it2.hasNext()) {
                    arrayList.add(Integer.valueOf(((IntIterator) it2).nextInt() + hour));
                }
                composerStartRestartGroup.updateRememberedValue(arrayList);
                objRememberedValue4 = arrayList;
            }
            final List list2 = (List) objRememberedValue4;
            final int size = zIsEmpty ? list2.size() : items.size();
            final String strStringResource = StringResources_androidKt.stringResource(R$string.health_sunshine_advice_chart_desc, composerStartRestartGroup, 0);
            final String strStringResource2 = StringResources_androidKt.stringResource(R$string.health_sunshine_advice_chart_select_point, composerStartRestartGroup, 0);
            Modifier.Companion companion5 = Modifier.INSTANCE;
            Modifier modifierM556paddingVpY3zN4$default = PaddingKt.m556paddingVpY3zN4$default(SizeKt.fillMaxSize$default(companion5, 0.0f, 1, null), Dp.m4370constructorimpl(16), 0.0f, 2, null);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion6 = Composer.INSTANCE;
            if (objRememberedValue5 == companion6.getEmpty()) {
                objRememberedValue5 = new Function1() { // from class: com.oplus.aiunit.vision.b65
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return DayDetailKt.c0(mutableState6, (IntSize) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            Modifier modifierOnSizeChanged = OnRemeasuredModifierKt.onSizeChanged(modifierM556paddingVpY3zN4$default, (Function1) objRememberedValue5);
            boolean zChanged3 = composerStartRestartGroup.changed(strStringResource) | composerStartRestartGroup.changed(zIsEmpty) | composerStartRestartGroup.changed(strStringResource2) | composerStartRestartGroup.changed(mutableState4) | composerStartRestartGroup.changedInstance(items);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChanged3 || objRememberedValue6 == companion6.getEmpty()) {
                z = zIsEmpty;
                i3 = 1;
                obj = new Function1() { // from class: com.oplus.aiunit.vision.c65
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return DayDetailKt.d0(strStringResource, z, strStringResource2, list, mutableState4, (SemanticsPropertyReceiver) obj2);
                    }
                };
                items = list;
                mutableState4 = mutableState4;
                composerStartRestartGroup.updateRememberedValue(obj);
            } else {
                z = zIsEmpty;
                obj = objRememberedValue6;
                i3 = 1;
            }
            Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierOnSizeChanged, false, (Function1) obj, i3, null);
            IntSize intSizeM4532boximpl = IntSize.m4532boximpl(a0(mutableState6));
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(items) | composerStartRestartGroup.changed(mutableState4) | composerStartRestartGroup.changed(iMax);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue7 == companion6.getEmpty()) {
                z2 = z;
                i4 = iMax;
                intSize = intSizeM4532boximpl;
                mutableState = mutableState6;
                DayDetailKt$SunshineAdviceChart$3$1 dayDetailKt$SunshineAdviceChart$3$1 = new DayDetailKt$SunshineAdviceChart$3$1(items, i4, mutableState, mutableState4, null);
                composerStartRestartGroup.updateRememberedValue(dayDetailKt$SunshineAdviceChart$3$1);
                objRememberedValue7 = dayDetailKt$SunshineAdviceChart$3$1;
            } else {
                z2 = z;
                i4 = iMax;
                mutableState = mutableState6;
                intSize = intSizeM4532boximpl;
            }
            Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierSemantics$default, items, intSize, (Function2) objRememberedValue7);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            Alignment.Companion companion7 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion7.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion8 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion8.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierPointerInput);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion8.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion8.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion8.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            final Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            final long jColorResource = ColorResources_androidKt.colorResource(com.heytap.health.health_base.R$color.health_base_white, composerStartRestartGroup, 0);
            final long jColorResource2 = ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.black_10alpha, composerStartRestartGroup, 0);
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(companion5, 0.0f, i3, null);
            boolean zChanged4 = composerStartRestartGroup.changed(mutableState5) | composerStartRestartGroup.changed(size) | composerStartRestartGroup.changedInstance(list) | composerStartRestartGroup.changed(i4) | composerStartRestartGroup.changed(jColorResource2) | composerStartRestartGroup.changed(z2) | composerStartRestartGroup.changedInstance(list2) | composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changed(mutableState4) | composerStartRestartGroup.changed(jColorResource);
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (zChanged4 || objRememberedValue8 == companion6.getEmpty()) {
                boxScopeInstance = boxScopeInstance2;
                companion = companion5;
                final boolean z4 = z2;
                companion2 = companion6;
                mutableState2 = mutableState;
                final MutableState mutableState7 = mutableState4;
                modifier = modifierFillMaxSize$default;
                mutableState3 = mutableState5;
                final int i6 = i4;
                objRememberedValue8 = new Function1() { // from class: com.oplus.aiunit.vision.d65
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return DayDetailKt.f0(size, list, jColorResource2, z4, list2, context, i6, mutableState7, mutableState3, jColorResource, (DrawScope) obj2);
                    }
                };
                items = list;
                z3 = z4;
                mutableState4 = mutableState7;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            } else {
                mutableState2 = mutableState;
                boxScopeInstance = boxScopeInstance2;
                companion = companion5;
                z3 = z2;
                items = list;
                companion2 = companion6;
                modifier = modifierFillMaxSize$default;
                mutableState3 = mutableState5;
            }
            CanvasKt.Canvas(modifier, (Function1) objRememberedValue8, composerStartRestartGroup, 6);
            if (W(mutableState4) < 0 || W(mutableState4) >= items.size()) {
                composer2 = composerStartRestartGroup;
                companion3 = companion;
                i5 = 0;
                composer2.startReplaceGroup(-711988111);
            } else {
                composerStartRestartGroup.startReplaceGroup(-676780481);
                SunshineAdviceItem sunshineAdviceItem = items.get(W(mutableState4));
                final Density density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
                boolean zChanged5 = composerStartRestartGroup.changed(density) | composerStartRestartGroup.changed(mutableState3);
                Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (zChanged5 || objRememberedValue9 == companion2.getEmpty()) {
                    objRememberedValue9 = new Function3() { // from class: com.oplus.aiunit.vision.e65
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                            return DayDetailKt.g0(density, mutableState2, mutableState3, (MeasureScope) obj2, (Measurable) obj3, (Constraints) obj4);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                }
                companion3 = companion;
                float f = 4;
                Modifier modifierM555paddingVpY3zN4 = PaddingKt.m555paddingVpY3zN4(BorderKt.m213borderxT4_qwU(BackgroundKt.m201backgroundbw27NRU(LayoutModifierKt.layout(companion3, (Function3) objRememberedValue9), ColorResources_androidKt.colorResource(R$color.lib_base_space_card_bg, composerStartRestartGroup, 0), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f))), Dp.m4370constructorimpl((float) 0.5d), ColorKt.Color(4293651435L), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f))), Dp.m4370constructorimpl(8), Dp.m4370constructorimpl(6));
                composerStartRestartGroup.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(companion7.getTopStart(), false, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor2 = companion8.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM555paddingVpY3zN4);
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
                Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRememberBoxMeasurePolicy2, companion8.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion8.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion8.getSetCompositeKeyHash();
                if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                i5 = 0;
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.health_sunshine_tooltip_pattern, new Object[]{Integer.valueOf(sunshineAdviceItem.getHour()), sunshineAdviceItem.getWeather(), sunshineAdviceItem.getTemperature() != null ? String.valueOf(sunshineAdviceItem.getTemperature()) : "--"}, composerStartRestartGroup, 0), (Modifier) null, Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(R$color.lib_base_colorBlack, composerStartRestartGroup, 0), 0.54f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 131026);
                composer2 = composerStartRestartGroup;
                composer2.endReplaceableGroup();
                composer2.endNode();
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
            }
            composer2.endReplaceGroup();
            if (z3) {
                composer2.startReplaceGroup(-674516024);
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.health_sunshine_advice_empty_title, composer2, i5), boxScopeInstance.align(companion3, companion7.getCenter()), Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(R$color.lib_base_colorBlack, composer2, i5), 0.54f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ConfigPackage.FRAME_SIZE_4, 0, 131056);
            } else {
                composer2.startReplaceGroup(-711988111);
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
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.g65
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return DayDetailKt.i0(items, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    public static final int W(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    public static final void X(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    public static final long Y(MutableState<Offset> mutableState) {
        return mutableState.getValue().getPackedValue();
    }

    public static final void Z(MutableState<Offset> mutableState, long j) {
        mutableState.setValue(Offset.m1807boximpl(j));
    }

    public static final long a0(MutableState<IntSize> mutableState) {
        return mutableState.getValue().getPackedValue();
    }

    public static final void b0(MutableState<IntSize> mutableState, long j) {
        mutableState.setValue(IntSize.m4532boximpl(j));
    }

    public static final Unit c0(MutableState mutableState, IntSize intSize) {
        b0(mutableState, intSize.getPackedValue());
        return Unit.INSTANCE;
    }

    public static final Unit d0(String str, boolean z, String str2, final List list, final MutableState mutableState, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, str);
        if (!z) {
            SemanticsPropertiesKt.onClick(semantics, str2, new Function0() { // from class: com.oplus.aiunit.vision.i65
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(DayDetailKt.e0(list, mutableState));
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static final boolean e0(List list, MutableState mutableState) {
        X(mutableState, W(mutableState) < 0 ? 0 : (W(mutableState) + 1) % list.size());
        return true;
    }

    public static final Unit f0(int i, List list, long j, boolean z, List list2, Context context, int i2, MutableState mutableState, MutableState mutableState2, long j2, DrawScope drawScope) {
        Context context2;
        String str;
        int i3;
        ArrayList arrayList;
        ArrayList arrayList2;
        DrawScope drawScope2;
        int i4;
        List list3;
        int i5;
        Paint paint;
        int i6;
        DrawScope Canvas = drawScope;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float fM1887getWidthimpl = Size.m1887getWidthimpl(Canvas.mo2602getSizeNHjbRc());
        float fMo305toPx0680j_4 = Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(40));
        int i7 = 0;
        float fMo305toPx0680j_42 = Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(0));
        float fM1884getHeightimpl = (Size.m1884getHeightimpl(Canvas.mo2602getSizeNHjbRc()) - fMo305toPx0680j_4) - fMo305toPx0680j_42;
        int i8 = 1;
        float f = i > 1 ? fM1887getWidthimpl / (i - 1) : 0.0f;
        List list4 = list;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
        int i9 = 0;
        for (Object obj : list4) {
            int i10 = i9 + 1;
            if (i9 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            float f2 = i9 * f;
            float f3 = fMo305toPx0680j_42 + fM1884getHeightimpl;
            Integer uvIndex = ((SunshineAdviceItem) obj).getUvIndex();
            if (uvIndex != null) {
                int iIntValue = uvIndex.intValue();
                i6 = i7;
                i7 = iIntValue;
            } else {
                i6 = i7;
            }
            arrayList3.add(Offset.m1807boximpl(OffsetKt.Offset(f2, f3 - ((i7 / i2) * fM1884getHeightimpl))));
            i7 = i6;
            i9 = i10;
            i8 = i8;
        }
        int i11 = i7;
        int i12 = i8;
        PathEffect.Companion companion = PathEffect.INSTANCE;
        float f4 = 4;
        float fMo305toPx0680j_43 = Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(f4));
        float fMo305toPx0680j_44 = Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(f4));
        float[] fArr = new float[2];
        fArr[i11] = fMo305toPx0680j_43;
        fArr[i12] = fMo305toPx0680j_44;
        PathEffect pathEffectDashPathEffect = companion.dashPathEffect(fArr, 0.0f);
        float f5 = i12;
        float f6 = fMo305toPx0680j_42;
        float f7 = fM1884getHeightimpl + fMo305toPx0680j_42;
        DrawScope.m2589drawLineNGM6Ib0$default(Canvas, j, OffsetKt.Offset(0.0f, fMo305toPx0680j_42), OffsetKt.Offset(fM1887getWidthimpl, fMo305toPx0680j_42), Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(f5)), 0, pathEffectDashPathEffect, 0.0f, null, 0, 464, null);
        DrawScope.m2589drawLineNGM6Ib0$default(Canvas, j, OffsetKt.Offset(0.0f, f7), OffsetKt.Offset(fM1887getWidthimpl, f7), Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(f5)), 0, pathEffectDashPathEffect, 0.0f, null, 0, 464, null);
        if (z) {
            int i13 = 0;
            while (i13 < i) {
                float f8 = i13 * f;
                float f9 = f7;
                int i14 = i13;
                float f10 = f6;
                DrawScope.m2589drawLineNGM6Ib0$default(Canvas, j, OffsetKt.Offset(f8, f6), OffsetKt.Offset(f8, f7), Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(f5)), 0, pathEffectDashPathEffect, 0.0f, null, 0, 464, null);
                DrawScope drawScope3 = Canvas;
                int iIntValue2 = ((Number) list2.get(i14)).intValue();
                String string = context.getString(R$string.health_sunshine_hour_suffix_2, Integer.valueOf(iIntValue2));
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                if (i14 != 0) {
                    string = String.valueOf(iIntValue2);
                }
                Canvas nativeCanvas = AndroidCanvas_androidKt.getNativeCanvas(drawScope3.getDrawContext().getCanvas());
                float fM1884getHeightimpl2 = Size.m1884getHeightimpl(drawScope3.mo2602getSizeNHjbRc()) - drawScope3.mo305toPx0680j_4(Dp.m4370constructorimpl(5));
                Paint paint2 = new Paint();
                paint2.setColor(w0h.e(com.heytap.health.health_base.R$color.health_base_black_30alpha));
                paint2.setTextSize(drawScope3.mo304toPxR2X_6o(TextUnitKt.getSp(10)));
                paint2.setTextAlign(Paint.Align.CENTER);
                Unit unit = Unit.INSTANCE;
                nativeCanvas.drawText(string, f8, fM1884getHeightimpl2, paint2);
                Canvas = drawScope3;
                f6 = f10;
                i13 = i14 + 1;
                f7 = f9;
            }
            context2 = context;
        } else {
            Context context3 = context;
            float f11 = f7;
            DrawScope drawScope4 = Canvas;
            float f12 = f6;
            if (!arrayList3.isEmpty()) {
                for (Iterator it = arrayList3.iterator(); it.hasNext(); it = it) {
                    long packedValue = ((Offset) it.next()).getPackedValue();
                    float f13 = f12;
                    long jOffset = OffsetKt.Offset(Offset.m1818getXimpl(packedValue), f13);
                    float fM1818getXimpl = Offset.m1818getXimpl(packedValue);
                    float f14 = f11;
                    DrawScope drawScope5 = drawScope4;
                    DrawScope.m2589drawLineNGM6Ib0$default(drawScope5, j, jOffset, OffsetKt.Offset(fM1818getXimpl, f14), drawScope4.mo305toPx0680j_4(Dp.m4370constructorimpl(f5)), 0, pathEffectDashPathEffect, 0.0f, null, 0, 464, null);
                    f11 = f14;
                    context3 = context3;
                    drawScope4 = drawScope5;
                    f12 = f13;
                }
            }
            Canvas = drawScope4;
            context2 = context3;
            f7 = f11;
        }
        if (W(mutableState) == -1 || W(mutableState) >= arrayList3.size()) {
            str = "getString(...)";
            i3 = -1;
            arrayList = arrayList3;
        } else {
            long packedValue2 = ((Offset) arrayList3.get(W(mutableState))).getPackedValue();
            Z(mutableState2, packedValue2);
            str = "getString(...)";
            i3 = -1;
            arrayList = arrayList3;
            DrawScope.m2589drawLineNGM6Ib0$default(Canvas, ColorKt.Color(4292401368L), OffsetKt.Offset(Offset.m1818getXimpl(packedValue2), Offset.m1819getYimpl(packedValue2)), OffsetKt.Offset(Offset.m1818getXimpl(packedValue2), f7), Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(f5)), 0, pathEffectDashPathEffect, 0.0f, null, 0, 464, null);
        }
        if (arrayList.isEmpty()) {
            arrayList2 = arrayList;
            drawScope2 = drawScope;
            i4 = 10;
            list3 = list4;
            i5 = 0;
        } else {
            i4 = 10;
            list3 = list4;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                arrayList4.add(Color.m2049boximpl(x0(((SunshineAdviceItem) it2.next()).getUvIndex())));
            }
            Path Path = AndroidPath_androidKt.Path();
            arrayList2 = arrayList;
            Path.moveTo(Offset.m1818getXimpl(((Offset) arrayList2.get(0)).getPackedValue()), Offset.m1819getYimpl(((Offset) arrayList2.get(0)).getPackedValue()));
            int size = arrayList2.size() - 1;
            int i15 = 0;
            while (i15 < size) {
                i15++;
                long packedValue3 = ((Offset) arrayList2.get(i15)).getPackedValue();
                Path.lineTo(Offset.m1818getXimpl(packedValue3), Offset.m1819getYimpl(packedValue3));
            }
            Path.lineTo(Offset.m1818getXimpl(((Offset) CollectionsKt.last((List) arrayList2)).getPackedValue()), f7);
            i5 = 0;
            Path.lineTo(Offset.m1818getXimpl(((Offset) arrayList2.get(0)).getPackedValue()), f7);
            Path.close();
            Brush.Companion companion2 = Brush.INSTANCE;
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
            Iterator it3 = arrayList4.iterator();
            while (it3.hasNext()) {
                arrayList5.add(Color.m2049boximpl(Color.m2058copywmQWz5c$default(((Color) it3.next()).m2069unboximpl(), 0.2f, 0.0f, 0.0f, 0.0f, 14, null)));
            }
            drawScope2 = drawScope;
            DrawScope.m2592drawPathGBMwjPU$default(drawScope2, Path, Brush.Companion.m2008horizontalGradient8A3gB4$default(companion2, arrayList5, Offset.m1818getXimpl(((Offset) CollectionsKt.first((List) arrayList2)).getPackedValue()), Offset.m1818getXimpl(((Offset) CollectionsKt.last((List) arrayList2)).getPackedValue()), 0, 8, (Object) null), 0.0f, null, null, 0, 60, null);
        }
        if (arrayList2.size() >= 2) {
            ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, i4));
            Iterator it4 = list3.iterator();
            while (it4.hasNext()) {
                arrayList6.add(Color.m2049boximpl(x0(((SunshineAdviceItem) it4.next()).getUvIndex())));
            }
            float fMo305toPx0680j_45 = drawScope2.mo305toPx0680j_4(Dp.m4370constructorimpl(2));
            int size2 = arrayList2.size() - 1;
            int i16 = i5;
            while (i16 < size2) {
                long packedValue4 = ((Offset) arrayList2.get(i16)).getPackedValue();
                int i17 = i16 + 1;
                long packedValue5 = ((Offset) arrayList2.get(i17)).getPackedValue();
                DrawScope.m2588drawLine1RTmtNc$default(drawScope2, Brush.Companion.m2010linearGradientmHitzGk$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(((Color) arrayList6.get(i16)).m2069unboximpl()), Color.m2049boximpl(((Color) arrayList6.get(i17)).m2069unboximpl())}), packedValue4, packedValue5, 0, 8, (Object) null), packedValue4, packedValue5, fMo305toPx0680j_45, StrokeCap.INSTANCE.m2411getRoundKaPHkGw(), null, 0.0f, null, 0, DupInputSlot.DupOptions.DEFAULT_COMPRESS_TARGET_WIDTH, null);
                size2 = size2;
                i16 = i17;
                i4 = i4;
                i5 = i5;
                arrayList2 = arrayList2;
            }
        }
        int i18 = i4;
        int i19 = i5;
        int i20 = i19;
        for (Object obj2 : arrayList2) {
            int i21 = i20 + 1;
            if (i20 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            long packedValue6 = ((Offset) obj2).getPackedValue();
            SunshineAdviceItem sunshineAdviceItem = (SunshineAdviceItem) list.get(i20);
            int i22 = i20 == W(mutableState) ? 1 : i19;
            long jX0 = x0(sunshineAdviceItem.getUvIndex());
            if (i22 != 0) {
                DrawScope.m2584drawCircleVaOC9Bg$default(drawScope2, j2, drawScope2.mo305toPx0680j_4(Dp.m4370constructorimpl(18)), packedValue6, 0.0f, null, null, 0, 120, null);
                DrawScope.m2584drawCircleVaOC9Bg$default(drawScope2, jX0, drawScope2.mo305toPx0680j_4(Dp.m4370constructorimpl(16)), packedValue6, 0.0f, null, null, 0, 120, null);
                paint = new Paint();
                paint.setColor(i3);
                paint.setTextSize(drawScope2.mo304toPxR2X_6o(TextUnitKt.getSp(16)));
                paint.setTextAlign(Paint.Align.CENTER);
                paint.setTypeface(Typeface.DEFAULT_BOLD);
            } else {
                DrawScope.m2584drawCircleVaOC9Bg$default(drawScope2, jX0, drawScope2.mo305toPx0680j_4(Dp.m4370constructorimpl(14)), packedValue6, 0.0f, new Stroke(drawScope2.mo305toPx0680j_4(Dp.m4370constructorimpl(f5)), 0.0f, 0, 0, null, 30, null), null, 0, 104, null);
                DrawScope.m2584drawCircleVaOC9Bg$default(drawScope2, j2, drawScope2.mo305toPx0680j_4(Dp.m4370constructorimpl(13)), packedValue6, 0.0f, null, null, 0, 120, null);
                paint = new Paint();
                paint.setColor(ColorKt.m2113toArgb8_81llA(jX0));
                paint.setTextSize(drawScope2.mo304toPxR2X_6o(TextUnitKt.getSp(12)));
                paint.setTextAlign(Paint.Align.CENTER);
                paint.setTypeface(Typeface.DEFAULT_BOLD);
            }
            float fM1819getYimpl = Offset.m1819getYimpl(packedValue6) - ((paint.ascent() + paint.descent()) / 2);
            Canvas nativeCanvas2 = AndroidCanvas_androidKt.getNativeCanvas(drawScope2.getDrawContext().getCanvas());
            Integer uvIndex2 = sunshineAdviceItem.getUvIndex();
            nativeCanvas2.drawText(c3d.h(uvIndex2 != null ? uvIndex2.intValue() : i19), Offset.m1818getXimpl(packedValue6), fM1819getYimpl, paint);
            String string2 = context2.getString(R$string.health_sunshine_hour_suffix_2, Integer.valueOf(sunshineAdviceItem.getHour()));
            String str2 = str;
            Intrinsics.checkNotNullExpressionValue(string2, str2);
            if (i20 != 0) {
                string2 = String.valueOf(sunshineAdviceItem.getHour());
            }
            Canvas nativeCanvas3 = AndroidCanvas_androidKt.getNativeCanvas(drawScope2.getDrawContext().getCanvas());
            float fM1818getXimpl2 = Offset.m1818getXimpl(packedValue6);
            float fM1884getHeightimpl3 = Size.m1884getHeightimpl(drawScope2.mo2602getSizeNHjbRc()) - drawScope2.mo305toPx0680j_4(Dp.m4370constructorimpl(5));
            Paint paint3 = new Paint();
            paint3.setColor(w0h.e(com.heytap.health.health_base.R$color.health_base_black_30alpha));
            paint3.setTextSize(drawScope2.mo304toPxR2X_6o(TextUnitKt.getSp(i18)));
            paint3.setTextAlign(Paint.Align.CENTER);
            Unit unit2 = Unit.INSTANCE;
            nativeCanvas3.drawText(string2, fM1818getXimpl2, fM1884getHeightimpl3, paint3);
            str = str2;
            i20 = i21;
        }
        return Unit.INSTANCE;
    }

    public static final MeasureResult g0(Density density, MutableState mutableState, MutableState mutableState2, MeasureScope layout, Measurable measurable, Constraints constraints) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        final Placeable placeableMo3323measureBRTryo0 = measurable.mo3323measureBRTryo0(constraints.getValue());
        float fM4540getWidthimpl = IntSize.m4540getWidthimpl(a0(mutableState));
        float fM4539getHeightimpl = IntSize.m4539getHeightimpl(a0(mutableState));
        float fMo305toPx0680j_4 = density.mo305toPx0680j_4(Dp.m4370constructorimpl(18));
        float fMo305toPx0680j_42 = density.mo305toPx0680j_4(Dp.m4370constructorimpl(8));
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        float fM1818getXimpl = Offset.m1818getXimpl(Y(mutableState2)) - (placeableMo3323measureBRTryo0.getWidth() / 2);
        floatRef.element = fM1818getXimpl;
        floatRef.element = RangesKt.coerceIn(fM1818getXimpl, -fMo305toPx0680j_4, RangesKt.coerceAtLeast(fM4540getWidthimpl - placeableMo3323measureBRTryo0.getWidth(), 0.0f) + fMo305toPx0680j_4);
        final Ref.FloatRef floatRef2 = new Ref.FloatRef();
        float fM1819getYimpl = ((Offset.m1819getYimpl(Y(mutableState2)) - fMo305toPx0680j_4) - fMo305toPx0680j_42) - placeableMo3323measureBRTryo0.getHeight();
        floatRef2.element = fM1819getYimpl;
        if (fM1819getYimpl < 0.0f) {
            floatRef2.element = Offset.m1819getYimpl(Y(mutableState2)) + fMo305toPx0680j_4 + fMo305toPx0680j_42;
        }
        floatRef2.element = RangesKt.coerceAtMost(floatRef2.element, RangesKt.coerceAtLeast(fM4539getHeightimpl - placeableMo3323measureBRTryo0.getHeight(), 0.0f));
        return MeasureScope.layout$default(layout, placeableMo3323measureBRTryo0.getWidth(), placeableMo3323measureBRTryo0.getHeight(), null, new Function1() { // from class: com.oplus.aiunit.vision.h65
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DayDetailKt.h0(placeableMo3323measureBRTryo0, floatRef, floatRef2, (Placeable.PlacementScope) obj);
            }
        }, 4, null);
    }

    public static final Unit h0(Placeable placeable, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, Placeable.PlacementScope layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Placeable.PlacementScope.placeRelative$default(layout, placeable, MathKt.roundToInt(floatRef.element), MathKt.roundToInt(floatRef2.element), 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    public static final Unit i0(List list, int i, Composer composer, int i2) {
        V(list, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void j0(@Nullable SunshineStat sunshineStat, @Nullable Composer composer, final int i, final int i2) {
        final SunshineStat sunshineStat2;
        int i3;
        int i4;
        Composer composerStartRestartGroup = composer.startRestartGroup(193961762);
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0) {
                sunshineStat2 = sunshineStat;
                if (composerStartRestartGroup.changedInstance(sunshineStat2)) {
                    i4 = 4;
                }
                i3 = i | i4;
            } else {
                sunshineStat2 = sunshineStat;
            }
            i4 = 2;
            i3 = i | i4;
        } else {
            sunshineStat2 = sunshineStat;
            i3 = i;
        }
        if ((i3 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i2 & 1) != 0) {
                    i3 &= -15;
                }
            } else if ((i2 & 1) != 0) {
                i3 &= -15;
                sunshineStat2 = new SunshineStat(null, null, null, 0, 0, 0, 0, 0, 0L, 0, 0, 0, 0, 8191, null);
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(193961762, i3, -1, "com.heytap.health.sunshine.ui.compose.VitaminDView (DayDetail.kt:212)");
            }
            int vitaminD = sunshineStat2.getVitaminD();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierZ = k5l.z(SizeKt.wrapContentHeight$default(companion, null, false, 3, null));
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
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierZ);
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
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion4 = Composer.INSTANCE;
            if (objRememberedValue == companion4.getEmpty()) {
                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue;
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(sunshineStat2);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == companion4.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.k65
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DayDetailKt.k0(sunshineStat2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Modifier modifierM234clickableO2vRcR0$default = ClickableKt.m234clickableO2vRcR0$default(companion, mutableInteractionSource, null, false, null, null, (Function0) objRememberedValue2, 28, null);
            Alignment.Vertical centerVertically = companion2.getCenterVertically();
            Arrangement.HorizontalOrVertical spaceBetween = arrangement.getSpaceBetween();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composerStartRestartGroup, 54);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            Modifier modifierWeight$default = RowScope.weight$default(RowScopeInstance.INSTANCE, companion, 1.0f, false, 2, null);
            String strStringResource = StringResources_androidKt.stringResource(R$string.health_sunshine_vitamin_d_synthesis, composerStartRestartGroup, 0);
            long sp = TextUnitKt.getSp(16);
            FontWeight.Companion companion5 = FontWeight.INSTANCE;
            FontWeight medium = companion5.getMedium();
            int i5 = R$color.lib_base_colorBlack;
            SunshineStat sunshineStat3 = sunshineStat2;
            TextKt.m1514Text4IGK_g(strStringResource, modifierWeight$default, Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(i5, composerStartRestartGroup, 0), 0.85f, 0.0f, 0.0f, 0.0f, 14, null), sp, (FontStyle) null, medium, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 131024);
            float f = 14;
            IconKt.m1364Iconww6aTOc(PainterResources_androidKt.painterResource(com.heytap.health.base.R$drawable.lib_base_ic_arrow_right, composerStartRestartGroup, 0), StringResources_androidKt.stringResource(R$string.health_sunshine_vitamin_d_detail, composerStartRestartGroup, 0), SizeKt.m603size3ABfNKs(companion, Dp.m4370constructorimpl(f)), ColorResources_androidKt.colorResource(com.heytap.health.health_base.R$color.health_base_black_90alpha, composerStartRestartGroup, 0), composerStartRestartGroup, RendererCapabilities.DECODER_SUPPORT_MASK, 0);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            DividerKt.m1316DivideroMI9zvI(PaddingKt.m556paddingVpY3zN4$default(companion, 0.0f, Dp.m4370constructorimpl(12), 1, null), Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(i5, composerStartRestartGroup, 0), 0.1f, 0.0f, 0.0f, 0.0f, 14, null), Dp.m4370constructorimpl((float) 0.33d), 0.0f, composerStartRestartGroup, TemplateImageItem.DEFAULT_WIDTH, 8);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.health_sunshine_vitamin_d_synthesis_description, new Object[]{Integer.valueOf(vitaminD)}, composerStartRestartGroup, 0), (Modifier) null, ColorResources_androidKt.colorResource(R$color.lib_base_black_55alpha, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, companion5.getNormal(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(20), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 6, 130002);
            composerStartRestartGroup = composerStartRestartGroup;
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f)), composerStartRestartGroup, 6);
            B(companion, Math.min(vitaminD, 100), composerStartRestartGroup, 6, 0);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            sunshineStat2 = sunshineStat3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.l65
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DayDetailKt.l0(sunshineStat2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit k0(SunshineStat sunshineStat) {
        u1.c().a("/sunshine/VitaminDActivity").withLong("jump_date", h55.a(sunshineStat.getDate())).navigation();
        return Unit.INSTANCE;
    }

    public static final Unit l0(SunshineStat sunshineStat, int i, int i2, Composer composer, int i3) {
        j0(sunshineStat, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final boolean t0(Context context) {
        return PermissionsUtil.b(context, "android.permission.ACCESS_FINE_LOCATION") || PermissionsUtil.b(context, "android.permission.ACCESS_COARSE_LOCATION") || PermissionsUtil.b(context, "android.permission.ACCESS_BACKGROUND_LOCATION");
    }

    public static final List<SunshineAdviceItem> u0(UltraVioleBean ultraVioleBean) {
        SunshineAdviceItem sunshineAdviceItem;
        int hour = LocalDateTime.now().getHour();
        List<UltravioletItem> hourlyWeatherForecastDetailList = ultraVioleBean.getHourlyWeatherForecastDetailList();
        ArrayList arrayList = null;
        if (hourlyWeatherForecastDetailList != null) {
            Iterator<UltravioletItem> it = hourlyWeatherForecastDetailList.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                }
                if (it.next().getHourth() == hour) {
                    break;
                }
                i++;
            }
            List<UltravioletItem> listSubList = i >= 0 ? hourlyWeatherForecastDetailList.subList(i, RangesKt.coerceAtMost(i + 7, hourlyWeatherForecastDetailList.size())) : CollectionsKt.take(hourlyWeatherForecastDetailList, 7);
            if (listSubList != null) {
                ArrayList arrayList2 = new ArrayList();
                for (UltravioletItem ultravioletItem : listSubList) {
                    if (ultravioletItem.getUvIndex() == null) {
                        sunshineAdviceItem = null;
                    } else {
                        int hourth = ultravioletItem.getHourth();
                        Integer uvIndex = ultravioletItem.getUvIndex();
                        Integer temp = ultravioletItem.getTemp();
                        String weatherDesc = ultravioletItem.getWeatherDesc();
                        if (weatherDesc == null) {
                            weatherDesc = "";
                        }
                        sunshineAdviceItem = new SunshineAdviceItem(hourth, uvIndex, temp, weatherDesc);
                    }
                    if (sunshineAdviceItem != null) {
                        arrayList2.add(sunshineAdviceItem);
                    }
                }
                arrayList = arrayList2;
            }
        }
        return arrayList == null ? CollectionsKt.emptyList() : arrayList;
    }

    public static final void v0(Context context) {
        final COUIBottomSheetDialog cOUIBottomSheetDialog = new COUIBottomSheetDialog(context, R$style.DefaultBottomSheetDialog);
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.health_sunshine_advice_dialog, (ViewGroup) null);
        viewInflate.findViewById(R$id.btn_close).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.a65
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DayDetailKt.w0(cOUIBottomSheetDialog, view);
            }
        });
        cOUIBottomSheetDialog.setContentView(viewInflate);
        cOUIBottomSheetDialog.show();
    }

    public static final void w0(COUIBottomSheetDialog cOUIBottomSheetDialog, View view) {
        cOUIBottomSheetDialog.dismiss();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0264  */
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void x(int i, int i2, long j, long j2, @Nullable Function2<? super Composer, ? super Integer, Unit> function2, @Nullable Composer composer, final int i3, final int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        long j3;
        int i9;
        int i10;
        long jColor;
        int i11;
        Function2<? super Composer, ? super Integer, Unit> function22;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        int currentCompositeKeyHash2;
        Composer composerM1583constructorimpl2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        final long j4;
        final int i12;
        final Function2<? super Composer, ? super Integer, Unit> function23;
        final int i13;
        final long j5;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(17791766);
        int i14 = i4 & 1;
        if (i14 != 0) {
            i6 = i3 | 6;
            i5 = i;
        } else if ((i3 & 6) == 0) {
            i5 = i;
            i6 = (composerStartRestartGroup.changed(i5) ? 4 : 2) | i3;
        } else {
            i5 = i;
            i6 = i3;
        }
        int i15 = i4 & 2;
        if (i15 != 0) {
            i6 |= 48;
        } else {
            if ((i3 & 48) == 0) {
                i7 = i2;
                i6 |= composerStartRestartGroup.changed(i7) ? 32 : 16;
            }
            i8 = i4 & 4;
            if (i8 == 0) {
                i6 |= RendererCapabilities.DECODER_SUPPORT_MASK;
            } else {
                if ((i3 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                    j3 = j;
                    i6 |= composerStartRestartGroup.changed(j3) ? 256 : 128;
                }
                i9 = i4 & 8;
                if (i9 != 0) {
                    i6 |= ConfigPackage.FRAME_SIZE_4;
                    i10 = i15;
                } else {
                    i10 = i15;
                    if ((i3 & ConfigPackage.FRAME_SIZE_4) == 0) {
                        jColor = j2;
                        i6 |= composerStartRestartGroup.changed(jColor) ? 2048 : 1024;
                    }
                    i11 = i4 & 16;
                    if (i11 != 0) {
                        if ((i3 & 24576) == 0) {
                            function22 = function2;
                            i6 |= composerStartRestartGroup.changedInstance(function22) ? 16384 : 8192;
                        }
                        if ((i6 & 9363) == 9362 && composerStartRestartGroup.getSkipping()) {
                            composerStartRestartGroup.skipToGroupEnd();
                            int i16 = i5;
                            function23 = function22;
                            j4 = jColor;
                            i12 = i16;
                            i13 = i7;
                            j5 = j3;
                        } else {
                            if (i14 != 0) {
                                i5 = 20;
                            }
                            int i17 = i10 == 0 ? 30 : i7;
                            long jColor2 = i8 == 0 ? ColorKt.Color(4279687754L) : j3;
                            if (i9 != 0) {
                                jColor = ColorKt.Color(4286438656L);
                            }
                            Function2<? super Composer, ? super Integer, Unit> function2F = i11 == 0 ? an3.a.f() : function22;
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(17791766, i6, -1, "com.heytap.health.sunshine.ui.compose.CircleProgress (DayDetail.kt:181)");
                            }
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierM603size3ABfNKs = SizeKt.m603size3ABfNKs(companion, Dp.m4370constructorimpl(210));
                            Alignment.Companion companion2 = Alignment.INSTANCE;
                            Alignment center = companion2.getCenter();
                            composerStartRestartGroup.startReplaceableGroup(733328855);
                            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(center, false, composerStartRestartGroup, 6);
                            composerStartRestartGroup.startReplaceableGroup(-1323940314);
                            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                            Function0<ComposeUiNode> constructor = companion3.getConstructor();
                            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM603size3ABfNKs);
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
                            long j6 = jColor;
                            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion3.getSetMeasurePolicy());
                            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
                            setCompositeKeyHash = companion3.getSetCompositeKeyHash();
                            if (!composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                            composerStartRestartGroup.startReplaceableGroup(2058660585);
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            long jM2058copywmQWz5c$default = Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(R$color.lib_base_colorBlack, composerStartRestartGroup, 0), 0.06f, 0.0f, 0.0f, 0.0f, 14, null);
                            Brush.Companion companion4 = Brush.INSTANCE;
                            Pair[] pairArr = (Pair[]) CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(Float.valueOf(0.25f), Color.m2049boximpl(j6)), TuplesKt.to(Float.valueOf(0.5f), Color.m2049boximpl(jColor2)), TuplesKt.to(Float.valueOf(0.75f), Color.m2049boximpl(j6))}).toArray(new Pair[0]);
                            int i18 = i6;
                            RoundProgressViewKt.c(i5 / RangesKt.coerceAtLeast(i17, 1), jColor2, jM2058copywmQWz5c$default, Brush.Companion.m2015sweepGradientUv8p0NA$default(companion4, (Pair[]) Arrays.copyOf(pairArr, pairArr.length), 0L, 2, (Object) null), composerStartRestartGroup, (i6 >> 3) & 112, 0);
                            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
                            Alignment.Horizontal centerHorizontally = companion2.getCenterHorizontally();
                            Arrangement.Vertical top = Arrangement.INSTANCE.getTop();
                            composerStartRestartGroup.startReplaceableGroup(-483455358);
                            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, centerHorizontally, composerStartRestartGroup, 54);
                            composerStartRestartGroup.startReplaceableGroup(-1323940314);
                            currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
                            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierFillMaxSize$default);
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
                            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
                            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
                            setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
                            if (!composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                            }
                            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                            composerStartRestartGroup.startReplaceableGroup(2058660585);
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                            function2F.invoke(composerStartRestartGroup, Integer.valueOf((i18 >> 12) & 14));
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
                            j4 = j6;
                            i12 = i5;
                            function23 = function2F;
                            i13 = i17;
                            j5 = jColor2;
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.m65
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return DayDetailKt.y(i12, i13, j5, j4, function23, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i6 |= 24576;
                    function22 = function2;
                    if ((i6 & 9363) == 9362) {
                        if (i14 != 0) {
                        }
                        if (i10 == 0) {
                        }
                        if (i8 == 0) {
                        }
                        if (i9 != 0) {
                        }
                        if (i11 == 0) {
                        }
                        if (ComposerKt.isTraceInProgress()) {
                        }
                        Modifier.Companion companion5 = Modifier.INSTANCE;
                        Modifier modifierM603size3ABfNKs2 = SizeKt.m603size3ABfNKs(companion5, Dp.m4370constructorimpl(210));
                        Alignment.Companion companion22 = Alignment.INSTANCE;
                        Alignment center2 = companion22.getCenter();
                        composerStartRestartGroup.startReplaceableGroup(733328855);
                        MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(center2, false, composerStartRestartGroup, 6);
                        composerStartRestartGroup.startReplaceableGroup(-1323940314);
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        ComposeUiNode.Companion companion32 = ComposeUiNode.INSTANCE;
                        Function0<ComposeUiNode> constructor3 = companion32.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierM603size3ABfNKs2);
                        if (composerStartRestartGroup.getApplier() == null) {
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                        }
                        composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                        long j62 = jColor;
                        Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy2, companion32.getSetMeasurePolicy());
                        Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap3, companion32.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = companion32.getSetCompositeKeyHash();
                        if (!composerM1583constructorimpl.getInserting()) {
                            composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                            composerStartRestartGroup.startReplaceableGroup(2058660585);
                            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                            long jM2058copywmQWz5c$default2 = Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(R$color.lib_base_colorBlack, composerStartRestartGroup, 0), 0.06f, 0.0f, 0.0f, 0.0f, 14, null);
                            Brush.Companion companion42 = Brush.INSTANCE;
                            Pair[] pairArr2 = (Pair[]) CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(Float.valueOf(0.25f), Color.m2049boximpl(j62)), TuplesKt.to(Float.valueOf(0.5f), Color.m2049boximpl(jColor2)), TuplesKt.to(Float.valueOf(0.75f), Color.m2049boximpl(j62))}).toArray(new Pair[0]);
                            int i182 = i6;
                            RoundProgressViewKt.c(i5 / RangesKt.coerceAtLeast(i17, 1), jColor2, jM2058copywmQWz5c$default2, Brush.Companion.m2015sweepGradientUv8p0NA$default(companion42, (Pair[]) Arrays.copyOf(pairArr2, pairArr2.length), 0L, 2, (Object) null), composerStartRestartGroup, (i6 >> 3) & 112, 0);
                            Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(companion5, 0.0f, 1, null);
                            Alignment.Horizontal centerHorizontally2 = companion22.getCenterHorizontally();
                            Arrangement.Vertical top2 = Arrangement.INSTANCE.getTop();
                            composerStartRestartGroup.startReplaceableGroup(-483455358);
                            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(top2, centerHorizontally2, composerStartRestartGroup, 54);
                            composerStartRestartGroup.startReplaceableGroup(-1323940314);
                            currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                            CompositionLocalMap currentCompositionLocalMap22 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Function0<ComposeUiNode> constructor22 = companion32.getConstructor();
                            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf22 = LayoutKt.modifierMaterializerOf(modifierFillMaxSize$default2);
                            if (composerStartRestartGroup.getApplier() == null) {
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                            }
                            composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
                            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy2, companion32.getSetMeasurePolicy());
                            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap22, companion32.getSetResolvedCompositionLocals());
                            setCompositeKeyHash2 = companion32.getSetCompositeKeyHash();
                            if (!composerM1583constructorimpl2.getInserting()) {
                                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                function3ModifierMaterializerOf22.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                                composerStartRestartGroup.startReplaceableGroup(2058660585);
                                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                                function2F.invoke(composerStartRestartGroup, Integer.valueOf((i182 >> 12) & 14));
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
                                j4 = j62;
                                i12 = i5;
                                function23 = function2F;
                                i13 = i17;
                                j5 = jColor2;
                            }
                        }
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                    }
                }
                jColor = j2;
                i11 = i4 & 16;
                if (i11 != 0) {
                }
                function22 = function2;
                if ((i6 & 9363) == 9362) {
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                }
            }
            j3 = j;
            i9 = i4 & 8;
            if (i9 != 0) {
            }
            jColor = j2;
            i11 = i4 & 16;
            if (i11 != 0) {
            }
            function22 = function2;
            if ((i6 & 9363) == 9362) {
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
            }
        }
        i7 = i2;
        i8 = i4 & 4;
        if (i8 == 0) {
        }
        j3 = j;
        i9 = i4 & 8;
        if (i9 != 0) {
        }
        jColor = j2;
        i11 = i4 & 16;
        if (i11 != 0) {
        }
        function22 = function2;
        if ((i6 & 9363) == 9362) {
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
        }
    }

    public static final long x0(Integer num) {
        return num == null ? ColorKt.Color(4279687754L) : num.intValue() >= 11 ? ColorKt.Color(4288423856L) : num.intValue() >= 8 ? ColorKt.Color(4294198070L) : num.intValue() >= 6 ? ColorKt.Color(4293619200L) : num.intValue() >= 3 ? ColorKt.Color(4294954022L) : ColorKt.Color(4279687754L);
    }

    public static final Unit y(int i, int i2, long j, long j2, Function2 function2, int i3, int i4, Composer composer, int i5) {
        x(i, i2, j, j2, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void z(@NotNull final SunshineStat stat, @Nullable Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(stat, "stat");
        Composer composerStartRestartGroup = composer.startRestartGroup(761848897);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(stat) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(761848897, i2, -1, "com.heytap.health.sunshine.ui.compose.DayDetailView (DayDetail.kt:113)");
            }
            float f = 16;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(dv0.c(Modifier.INSTANCE), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(20), Dp.m4370constructorimpl(f), 0.0f, 8, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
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
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            int i3 = i2;
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            j0(stat, composerStartRestartGroup, i3 & 14, 0);
            AnimatedVisibilityKt.AnimatedVisibility(columnScopeInstance, h55.i(System.currentTimeMillis()) == stat.getDate(), (Modifier) null, EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null).plus(EnterExitTransitionKt.expandVertically$default(null, null, false, null, 15, null)), EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null).plus(EnterExitTransitionKt.shrinkVertically$default(null, null, false, null, 15, null)), (String) null, an3.a.g(), composerStartRestartGroup, 1600518, 18);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.u55
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DayDetailKt.A(stat, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
