package com.heytap.sports.record.details.cards;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import androidx.camera.video.AudioStats;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ClickableKt;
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
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.CornerRadiusKt;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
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
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.profileinstaller.ProfileVerifier;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.databaseengine.model.exerciseload.ExerciseIntensity;
import com.heytap.health.base.ui.dialog.HealthAlertDialogBuilder;
import com.heytap.sports.R$color;
import com.heytap.sports.R$drawable;
import com.heytap.sports.R$string;
import com.heytap.sports.record.details.RecordDetailsInstructionActivity;
import com.heytap.sports.record.details.cards.ExerciseIntensityCardKt;
import com.heytap.sports.record.load.ExerciseLoadActivity;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.ExerciseIntensityRecordState;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hw0;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.v1;
import com.oplus.aiunit.vision.wyk;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\t\n\u0002\b\t\u001a5\u0010\b\u001a\u00020\u00072\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\b\u0010\t\u001am\u0010\u0012\u001a\u00020\u00072\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002%\b\u0002\u0010\u000f\u001a\u001f\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u0007\u0018\u00010\n2%\b\u0002\u0010\u0011\u001a\u001f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u0007\u0018\u00010\nH\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001aÇ\u0001\u0010%\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00140\u00182\u0006\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000b2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\n2@\b\u0002\u0010$\u001a:\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00140\u0018¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\"\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\u0007\u0018\u00010!H\u0003¢\u0006\u0004\b%\u0010&\u001a\u0017\u0010)\u001a\u00020\u00072\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*\u001a\u0019\u0010-\u001a\u00020\u00032\b\u0010,\u001a\u0004\u0018\u00010+H\u0002¢\u0006\u0004\b-\u0010.\u001a\u001f\u00100\u001a\u00020\u00072\u0006\u0010(\u001a\u00020'2\u0006\u0010/\u001a\u00020\u000bH\u0002¢\u0006\u0004\b0\u00101\"\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103\"\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00103\"#\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00160\n8\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0016\u0010?\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>\"\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u00103¨\u0006E²\u0006\u000e\u0010B\u001a\u00020\u00148\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010C\u001a\u00020\u00148\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010 \u001a\u00020\u00038\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010D\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010B\u001a\u00020\u00148\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010C\u001a\u00020\u00148\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/runtime/MutableState;", "Lcom/heytap/databaseengine/model/exerciseload/ExerciseIntensity;", "state", "", "devConn", "Lcom/oplus/aiunit/vision/g47;", "recordState", "", TtmlNode.TAG_P, "(Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Lcom/oplus/aiunit/vision/g47;Landroidx/compose/runtime/Composer;I)V", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "index", "onChange", "isPressed", "onPressed", ExifInterface.LONGITUDE_EAST, "(Landroidx/compose/runtime/MutableState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "", "cursorWidth", "Landroidx/compose/ui/graphics/Color;", "selectedColor", "", "bgWidthArr", "bgHeight", "bgCorner", "scaleWidth", "scaleHeight", "scaleCorner", "spacing", "showAdd", "Lkotlin/Function2;", "scaleXList", "touchX", "touchCheck", "B", "(FJLjava/util/List;FFFFFFZILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "Landroid/content/Context;", "context", "a0", "(Landroid/content/Context;)V", "", IDeviceEvent.FLAG_MAC, "Z", "(Ljava/lang/String;)Z", "msgId", "b0", "(Landroid/content/Context;I)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "lvTitles", "b", "lvContents", "c", "Lkotlin/jvm/functions/Function1;", "getColor", "()Lkotlin/jvm/functions/Function1;", "color", "", "d", "J", "clickTime", "e", "scaleCountArr", "drawHeight", "rate", "data", "sport_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExerciseIntensityCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExerciseIntensityCard.kt\ncom/heytap/sports/record/details/cards/ExerciseIntensityCardKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 10 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 13 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1001:1\n1225#2,6:1002\n1225#2,6:1008\n1225#2,6:1014\n1225#2,6:1020\n1225#2,6:1224\n1225#2,6:1230\n1225#2,6:1240\n1225#2,6:1280\n1225#2,6:1297\n1225#2,6:1303\n1225#2,6:1317\n1225#2,6:1323\n1225#2,6:1375\n1225#2,6:1381\n1225#2,6:1387\n1225#2,6:1521\n1225#2,6:1563\n1225#2,6:1570\n1225#2,6:1576\n1225#2,6:1588\n1225#2,6:1594\n1225#2,6:1719\n1225#2,6:1725\n1225#2,6:1732\n73#3,7:1026\n80#3:1061\n74#3,6:1064\n80#3:1098\n74#3,6:1179\n80#3:1213\n84#3:1218\n84#3:1313\n84#3:1374\n73#3,7:1393\n80#3:1428\n84#3:1433\n74#3,6:1434\n80#3:1468\n84#3:1473\n74#3,6:1474\n80#3:1508\n84#3:1513\n78#4,11:1033\n78#4,11:1070\n78#4,11:1106\n78#4,11:1142\n91#4:1175\n78#4,11:1185\n91#4:1217\n91#4:1222\n78#4,11:1251\n91#4:1289\n91#4:1312\n78#4,11:1336\n91#4:1368\n91#4:1373\n78#4,11:1400\n91#4:1432\n78#4,11:1440\n91#4:1472\n78#4,11:1480\n91#4:1512\n78#4,11:1534\n91#4:1585\n78#4,11:1607\n78#4,11:1642\n78#4,11:1678\n91#4:1711\n91#4:1717\n78#4,11:1743\n91#4:1775\n91#4:1780\n456#5,8:1044\n464#5,3:1058\n456#5,8:1081\n464#5,3:1095\n456#5,8:1117\n464#5,3:1131\n456#5,8:1153\n464#5,3:1167\n467#5,3:1172\n456#5,8:1196\n464#5,3:1210\n467#5,3:1214\n467#5,3:1219\n456#5,8:1262\n464#5,3:1276\n467#5,3:1286\n467#5,3:1309\n456#5,8:1347\n464#5,3:1361\n467#5,3:1365\n467#5,3:1370\n456#5,8:1411\n464#5,3:1425\n467#5,3:1429\n456#5,8:1451\n464#5,3:1465\n467#5,3:1469\n456#5,8:1491\n464#5,3:1505\n467#5,3:1509\n456#5,8:1545\n464#5,3:1559\n467#5,3:1582\n456#5,8:1618\n464#5,3:1632\n456#5,8:1653\n464#5,3:1667\n456#5,8:1689\n464#5,3:1703\n467#5,3:1708\n467#5,3:1714\n456#5,8:1754\n464#5,3:1768\n467#5,3:1772\n467#5,3:1777\n3737#6,6:1052\n3737#6,6:1089\n3737#6,6:1125\n3737#6,6:1161\n3737#6,6:1204\n3737#6,6:1270\n3737#6,6:1355\n3737#6,6:1419\n3737#6,6:1459\n3737#6,6:1499\n3737#6,6:1553\n3737#6,6:1626\n3737#6,6:1661\n3737#6,6:1697\n3737#6,6:1762\n154#7:1062\n154#7:1063\n154#7:1099\n154#7:1135\n164#7:1136\n174#7:1171\n154#7:1177\n154#7:1178\n154#7:1236\n154#7:1237\n154#7:1291\n154#7:1292\n174#7:1293\n154#7:1294\n154#7:1295\n154#7:1296\n154#7:1315\n154#7:1316\n154#7:1329\n154#7:1569\n154#7:1587\n154#7:1600\n154#7:1671\n164#7:1672\n164#7:1707\n154#7:1713\n87#8,6:1100\n93#8:1134\n97#8:1223\n87#8,6:1330\n93#8:1364\n97#8:1369\n87#8,6:1601\n93#8:1635\n87#8,6:1636\n93#8:1670\n97#8:1718\n97#8:1781\n69#9,5:1137\n74#9:1170\n78#9:1176\n69#9,5:1246\n74#9:1279\n78#9:1290\n67#9,7:1527\n74#9:1562\n78#9:1586\n69#9,5:1673\n74#9:1706\n78#9:1712\n69#9,5:1738\n74#9:1771\n78#9:1776\n77#10:1238\n77#10:1314\n77#10:1520\n77#10:1731\n1#11:1239\n81#12:1514\n107#12,2:1515\n81#12:1517\n107#12,2:1518\n81#12:1782\n107#12,2:1783\n81#12:1785\n107#12,2:1786\n81#12:1788\n107#12,2:1789\n81#12:1791\n107#12,2:1792\n1878#13,3:1794\n1878#13,3:1797\n*S KotlinDebug\n*F\n+ 1 ExerciseIntensityCard.kt\ncom/heytap/sports/record/details/cards/ExerciseIntensityCardKt\n*L\n445#1:1002,6\n450#1:1008,6\n451#1:1014,6\n452#1:1020,6\n525#1:1224,6\n526#1:1230,6\n532#1:1240,6\n554#1:1280,6\n609#1:1297,6\n601#1:1303,6\n627#1:1317,6\n623#1:1323,6\n667#1:1375,6\n672#1:1381,6\n693#1:1387,6\n323#1:1521,6\n337#1:1563,6\n353#1:1570,6\n351#1:1576,6\n370#1:1588,6\n364#1:1594,6\n408#1:1719,6\n409#1:1725,6\n414#1:1732,6\n463#1:1026,7\n463#1:1061\n464#1:1064,6\n464#1:1098\n500#1:1179,6\n500#1:1213\n500#1:1218\n464#1:1313\n463#1:1374\n917#1:1393,7\n917#1:1428\n917#1:1433\n956#1:1434,6\n956#1:1468\n956#1:1473\n995#1:1474,6\n995#1:1508\n995#1:1513\n463#1:1033,11\n464#1:1070,11\n473#1:1106,11\n479#1:1142,11\n479#1:1175\n500#1:1185,11\n500#1:1217\n473#1:1222\n527#1:1251,11\n527#1:1289\n464#1:1312\n614#1:1336,11\n614#1:1368\n463#1:1373\n917#1:1400,11\n917#1:1432\n956#1:1440,11\n956#1:1472\n995#1:1480,11\n995#1:1512\n336#1:1534,11\n336#1:1585\n359#1:1607,11\n375#1:1642,11\n378#1:1678,11\n378#1:1711\n375#1:1717\n410#1:1743,11\n410#1:1775\n359#1:1780\n463#1:1044,8\n463#1:1058,3\n464#1:1081,8\n464#1:1095,3\n473#1:1117,8\n473#1:1131,3\n479#1:1153,8\n479#1:1167,3\n479#1:1172,3\n500#1:1196,8\n500#1:1210,3\n500#1:1214,3\n473#1:1219,3\n527#1:1262,8\n527#1:1276,3\n527#1:1286,3\n464#1:1309,3\n614#1:1347,8\n614#1:1361,3\n614#1:1365,3\n463#1:1370,3\n917#1:1411,8\n917#1:1425,3\n917#1:1429,3\n956#1:1451,8\n956#1:1465,3\n956#1:1469,3\n995#1:1491,8\n995#1:1505,3\n995#1:1509,3\n336#1:1545,8\n336#1:1559,3\n336#1:1582,3\n359#1:1618,8\n359#1:1632,3\n375#1:1653,8\n375#1:1667,3\n378#1:1689,8\n378#1:1703,3\n378#1:1708,3\n375#1:1714,3\n410#1:1754,8\n410#1:1768,3\n410#1:1772,3\n359#1:1777,3\n463#1:1052,6\n464#1:1089,6\n473#1:1125,6\n479#1:1161,6\n500#1:1204,6\n527#1:1270,6\n614#1:1355,6\n917#1:1419,6\n956#1:1459,6\n995#1:1499,6\n336#1:1553,6\n359#1:1626,6\n375#1:1661,6\n378#1:1697,6\n410#1:1762,6\n466#1:1062\n470#1:1063\n474#1:1099\n481#1:1135\n484#1:1136\n493#1:1171\n496#1:1177\n503#1:1178\n528#1:1236\n529#1:1237\n576#1:1291\n577#1:1292\n579#1:1293\n589#1:1294\n590#1:1295\n599#1:1296\n616#1:1315\n620#1:1316\n629#1:1329\n349#1:1569\n361#1:1587\n372#1:1600\n380#1:1671\n381#1:1672\n391#1:1707\n394#1:1713\n473#1:1100,6\n473#1:1134\n473#1:1223\n614#1:1330,6\n614#1:1364\n614#1:1369\n359#1:1601,6\n359#1:1635\n375#1:1636,6\n375#1:1670\n375#1:1718\n359#1:1781\n479#1:1137,5\n479#1:1170\n479#1:1176\n527#1:1246,5\n527#1:1279\n527#1:1290\n336#1:1527,7\n336#1:1562\n336#1:1586\n378#1:1673,5\n378#1:1706\n378#1:1712\n410#1:1738,5\n410#1:1771\n410#1:1776\n531#1:1238\n613#1:1314\n322#1:1520\n413#1:1731\n408#1:1514\n408#1:1515,2\n409#1:1517\n409#1:1518,2\n450#1:1782\n450#1:1783,2\n451#1:1785\n451#1:1786,2\n525#1:1788\n525#1:1789,2\n526#1:1791\n526#1:1792,2\n558#1:1794,3\n697#1:1797,3\n*E\n"})
/* loaded from: classes7.dex */
public final class ExerciseIntensityCardKt {
    public static long d;

    @NotNull
    public static final List<Integer> a = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R$string.sports_exercise_intensity_lv_title0), Integer.valueOf(R$string.sports_exercise_intensity_lv_title1), Integer.valueOf(R$string.sports_exercise_intensity_lv_title2), Integer.valueOf(R$string.sports_exercise_intensity_lv_title3), Integer.valueOf(R$string.sports_exercise_intensity_lv_title4), Integer.valueOf(R$string.sports_exercise_intensity_lv_title5), Integer.valueOf(R$string.sports_exercise_intensity_lv_title6), Integer.valueOf(R$string.sports_exercise_intensity_lv_title7), Integer.valueOf(R$string.sports_exercise_intensity_lv_title8), Integer.valueOf(R$string.sports_exercise_intensity_lv_title9), Integer.valueOf(R$string.sports_exercise_intensity_lv_title10)});

    @NotNull
    public static final List<Integer> b = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R$string.sports_exercise_intensity_lv_content0), Integer.valueOf(R$string.sports_exercise_intensity_lv_content1), Integer.valueOf(R$string.sports_exercise_intensity_lv_content2), Integer.valueOf(R$string.sports_exercise_intensity_lv_content3), Integer.valueOf(R$string.sports_exercise_intensity_lv_content4), Integer.valueOf(R$string.sports_exercise_intensity_lv_content5), Integer.valueOf(R$string.sports_exercise_intensity_lv_content6), Integer.valueOf(R$string.sports_exercise_intensity_lv_content7), Integer.valueOf(R$string.sports_exercise_intensity_lv_content8), Integer.valueOf(R$string.sports_exercise_intensity_lv_content9), Integer.valueOf(R$string.sports_exercise_intensity_lv_content10)});

    @NotNull
    public static final Function1<Integer, Color> c = a.i;

    @NotNull
    public static final List<Integer> e = CollectionsKt.listOf((Object[]) new Integer[]{4, 3, 2, 2});

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Function1<Integer, Color> {
        public static final a i = new a();

        public final long a(int i2) {
            return (i2 < 0 || i2 >= 4) ? (4 > i2 || i2 >= 7) ? (7 > i2 || i2 >= 9) ? ColorKt.Color(4293606191L) : ColorKt.Color(4294932224L) : ColorKt.Color(4294947328L) : ColorKt.Color(4278238483L);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Color invoke(Integer num) {
            return Color.m2049boximpl(a(num.intValue()));
        }
    }

    public static final Unit A(MutableState mutableState, MutableState mutableState2, ExerciseIntensityRecordState exerciseIntensityRecordState, int i, Composer composer, int i2) {
        p(mutableState, mutableState2, exerciseIntensityRecordState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:198:? A[RETURN, SYNTHETIC] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void B(final float f, final long j, final List<Float> list, final float f2, final float f3, final float f4, final float f5, final float f6, final float f7, final boolean z, final int i, Function1<? super Boolean, Unit> function1, Function2<? super List<Float>, ? super Float, Unit> function2, Composer composer, final int i2, final int i3, final int i4) {
        int i5;
        float f8;
        int i6;
        int i7;
        Function1<? super Boolean, Unit> function12;
        Function2<? super List<Float>, ? super Float, Unit> function22;
        Object objRememberedValue;
        Composer.Companion companion;
        final SnapshotStateList snapshotStateList;
        int i8;
        Modifier modifierPointerInput;
        boolean zChangedInstance;
        Object objRememberedValue2;
        Function2<? super List<Float>, ? super Float, Unit> function23;
        Composer composer2;
        Function1<? super Boolean, Unit> function13;
        Modifier modifier;
        int i9;
        Composer composer3;
        final Function1<? super Boolean, Unit> function14;
        final Function2<? super List<Float>, ? super Float, Unit> function24;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(987904709);
        if ((i2 & 6) == 0) {
            i5 = (composerStartRestartGroup.changed(f) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 |= composerStartRestartGroup.changed(j) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(list) ? 256 : 128;
        }
        if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i5 |= composerStartRestartGroup.changed(f2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            f8 = f3;
            i5 |= composerStartRestartGroup.changed(f8) ? 16384 : 8192;
        } else {
            f8 = f3;
        }
        if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            i5 |= composerStartRestartGroup.changed(f4) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i5 |= composerStartRestartGroup.changed(f5) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i5 |= composerStartRestartGroup.changed(f6) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i5 |= composerStartRestartGroup.changed(f7) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i5 |= composerStartRestartGroup.changed(z) ? 536870912 : 268435456;
        }
        if ((i3 & 6) == 0) {
            i6 = i3 | (composerStartRestartGroup.changed(i) ? 4 : 2);
        } else {
            i6 = i3;
        }
        int i10 = i4 & 2048;
        if (i10 != 0) {
            i6 |= 48;
            i7 = i10;
        } else if ((i3 & 48) == 0) {
            i7 = i10;
            i6 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
        } else {
            i7 = i10;
        }
        int i11 = i6;
        int i12 = i4 & 4096;
        if (i12 == 0) {
            if ((i3 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                i11 |= composerStartRestartGroup.changedInstance(function2) ? 256 : 128;
            }
            if ((i5 & 306783379) != 306783378 && (i11 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.skipToGroupEnd();
                function14 = function1;
                function24 = function2;
                composer3 = composerStartRestartGroup;
            } else {
                function12 = i7 == 0 ? null : function1;
                function22 = i12 == 0 ? null : function2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(987904709, i5, i11, "com.heytap.sports.record.details.cards.DrawProgressBar (ExerciseIntensityCard.kt:665)");
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                companion = Composer.INSTANCE;
                if (objRememberedValue == companion.getEmpty()) {
                    objRememberedValue = SnapshotStateKt.mutableStateListOf();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                snapshotStateList = (SnapshotStateList) objRememberedValue;
                if (function22 != null) {
                    composerStartRestartGroup.startReplaceGroup(188672242);
                    composerStartRestartGroup.endReplaceGroup();
                    modifierPointerInput = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                    i8 = i11;
                } else {
                    composerStartRestartGroup.startReplaceGroup(188675559);
                    Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Unit unit = Unit.INSTANCE;
                    i8 = i11;
                    boolean z2 = ((i11 & 896) == 256) | ((i11 & 112) == 32);
                    Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (z2 || objRememberedValue3 == companion.getEmpty()) {
                        objRememberedValue3 = new ExerciseIntensityCardKt$DrawProgressBar$1$1(function12, function22, snapshotStateList, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierFillMaxSize$default, unit, (Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue3);
                    composerStartRestartGroup.endReplaceGroup();
                }
                zChangedInstance = composerStartRestartGroup.changedInstance(list) | ((i5 & 112) != 32) | ((1879048192 & i5) != 536870912) | ((i5 & 7168) != 2048) | ((57344 & i5) != 16384) | ((3670016 & i5) != 1048576) | ((i5 & 14) != 4) | ((458752 & i5) != 131072) | ((29360128 & i5) != 8388608) | ((i8 & 14) != 4) | ((i5 & 234881024) != 67108864);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance || objRememberedValue2 == companion.getEmpty()) {
                    function23 = function22;
                    composer2 = composerStartRestartGroup;
                    function13 = function12;
                    modifier = modifierPointerInput;
                    final float f9 = f8;
                    i9 = 0;
                    Function1 function15 = new Function1() { // from class: com.oplus.aiunit.vision.l37
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ExerciseIntensityCardKt.C(snapshotStateList, list, j, z, f2, f9, f5, f, f4, f6, i, f7, (DrawScope) obj);
                        }
                    };
                    composer2.updateRememberedValue(function15);
                    objRememberedValue2 = function15;
                } else {
                    function23 = function22;
                    composer2 = composerStartRestartGroup;
                    function13 = function12;
                    modifier = modifierPointerInput;
                    i9 = 0;
                }
                CanvasKt.Canvas(modifier, (Function1) objRememberedValue2, composer2, i9);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer3 = composer2;
                function14 = function13;
                function24 = function23;
            }
            scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.m37
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ExerciseIntensityCardKt.D(f, j, list, f2, f3, f4, f5, f6, f7, z, i, function14, function24, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i11 |= RendererCapabilities.DECODER_SUPPORT_MASK;
        if ((i5 & 306783379) != 306783378) {
            if (i7 == 0) {
            }
            if (i12 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
            }
            snapshotStateList = (SnapshotStateList) objRememberedValue;
            if (function22 != null) {
            }
            zChangedInstance = composerStartRestartGroup.changedInstance(list) | ((i5 & 112) != 32) | ((1879048192 & i5) != 536870912) | ((i5 & 7168) != 2048) | ((57344 & i5) != 16384) | ((3670016 & i5) != 1048576) | ((i5 & 14) != 4) | ((458752 & i5) != 131072) | ((29360128 & i5) != 8388608) | ((i8 & 14) != 4) | ((i5 & 234881024) != 67108864);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                function23 = function22;
                composer2 = composerStartRestartGroup;
                function13 = function12;
                modifier = modifierPointerInput;
                final float f92 = f8;
                i9 = 0;
                Function1 function152 = new Function1() { // from class: com.oplus.aiunit.vision.l37
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ExerciseIntensityCardKt.C(snapshotStateList, list, j, z, f2, f92, f5, f, f4, f6, i, f7, (DrawScope) obj);
                    }
                };
                composer2.updateRememberedValue(function152);
                objRememberedValue2 = function152;
                CanvasKt.Canvas(modifier, (Function1) objRememberedValue2, composer2, i9);
                if (ComposerKt.isTraceInProgress()) {
                }
                composer3 = composer2;
                function14 = function13;
                function24 = function23;
            }
        }
        scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final Unit C(SnapshotStateList snapshotStateList, List list, long j, boolean z, float f, float f2, float f3, float f4, float f5, float f6, int i, float f7, DrawScope drawScope) {
        float f8 = f3;
        float f9 = f5;
        DrawScope Canvas = drawScope;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        snapshotStateList.clear();
        Iterator it = list.iterator();
        float f10 = 0.0f;
        float f11 = 0.0f;
        int i2 = 0;
        int i3 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i4 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            float fFloatValue = ((Number) next).floatValue();
            int i5 = i2;
            float f12 = f11;
            Iterator it2 = it;
            DrawScope.m2599drawRoundRectuAw5IA$default(Canvas, Color.m2058copywmQWz5c$default(j, z ? 0.08f : 0.15f, 0.0f, 0.0f, 0.0f, 14, null), OffsetKt.Offset(f11, f10), androidx.compose.ui.geometry.SizeKt.Size(fFloatValue, f), CornerRadiusKt.CornerRadius(f2, f2), null, 0.0f, null, 0, 240, null);
            int i6 = 2;
            float f13 = 2;
            float f14 = (f / f13) - (f8 / f13);
            int iIntValue = e.get(i5).intValue();
            int i7 = 0;
            while (i7 < iIntValue) {
                float f15 = f4 / f13;
                float f16 = f12 + f15 + (i7 * f4);
                snapshotStateList.add(Float.valueOf(f16));
                long jColor = ColorKt.Color(1107296256);
                long jOffset = OffsetKt.Offset(f16 - (f9 / f13), f14);
                float f17 = f13;
                float f18 = f14;
                int i8 = i7;
                int i9 = i6;
                int i10 = i3;
                int i11 = iIntValue;
                DrawScope.m2599drawRoundRectuAw5IA$default(drawScope, jColor, jOffset, androidx.compose.ui.geometry.SizeKt.Size(f9, f8), CornerRadiusKt.CornerRadius$default(f6, 0.0f, i6, null), null, 0.0f, null, 0, 240, null);
                if (!z && i10 == i) {
                    DrawScope.m2599drawRoundRectuAw5IA$default(drawScope, j, OffsetKt.Offset(f16 - f15, 0.0f), androidx.compose.ui.geometry.SizeKt.Size(f4, f), CornerRadiusKt.CornerRadius$default(f2, 0.0f, i9, null), null, 0.0f, null, 0, 240, null);
                }
                i7 = i8 + 1;
                i6 = i9;
                iIntValue = i11;
                f13 = f17;
                f14 = f18;
                f9 = f5;
                i3 = i10 + 1;
                f8 = f3;
            }
            f11 = f12 + fFloatValue + f7;
            it = it2;
            f9 = f5;
            Canvas = drawScope;
            i2 = i4;
            f10 = 0.0f;
            f8 = f3;
        }
        return Unit.INSTANCE;
    }

    public static final Unit D(float f, long j, List list, float f2, float f3, float f4, float f5, float f6, float f7, boolean z, int i, Function1 function1, Function2 function2, int i2, int i3, int i4, Composer composer, int i5) {
        B(f, j, list, f2, f3, f4, f5, f6, f7, z, i, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0532  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x05a2  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x05ae  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x05b2  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x05df  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x06a9  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x06b6  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x06c3  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0714  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0752  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x075e  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0762  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x078f  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0825  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0828  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0840  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0948  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x095d  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x09ab  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x09c3  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x09c5  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x09cd  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x09d3  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0a75  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0a8f  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0ae8  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0af4  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0af8  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0b25  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0bd8  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0be5  */
    /* JADX WARN: Removed duplicated region for block: B:250:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01a7  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void E(final MutableState<ExerciseIntensity> mutableState, Function1<? super Integer, Unit> function1, Function1<? super Boolean, Unit> function12, Composer composer, final int i, final int i2) {
        int i3;
        Function1<? super Integer, Unit> function13;
        int i4;
        Function1<? super Boolean, Unit> function14;
        Object objRememberedValue;
        Composer.Companion companion;
        ExerciseIntensity exerciseIntensity;
        int i5;
        int i6;
        boolean z;
        Object objRememberedValue2;
        MutableState mutableState2;
        Object objRememberedValue3;
        MutableState mutableState3;
        boolean zChanged;
        Object objRememberedValue4;
        MutableState mutableState4;
        int i7;
        boolean z2;
        String str;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        int currentCompositeKeyHash2;
        Composer composerM1583constructorimpl2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        float f;
        int currentCompositeKeyHash3;
        Composer composerM1583constructorimpl3;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3;
        long j;
        int i8;
        float f2;
        Modifier.Companion companion2;
        boolean z3;
        Function1<? super Integer, Unit> function15;
        MutableState mutableState5;
        int i9;
        MutableState mutableState6;
        int i10;
        float f3;
        int i11;
        int currentCompositeKeyHash4;
        Composer composerM1583constructorimpl4;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4;
        Composer composer2;
        Object objRememberedValue5;
        int i12;
        Object objRememberedValue6;
        Object objRememberedValue7;
        int currentCompositeKeyHash5;
        Composer composerM1583constructorimpl5;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5;
        boolean z4;
        Object objRememberedValue8;
        float f4;
        final MutableState mutableState7;
        final MutableState mutableState8;
        final Function1<? super Integer, Unit> function16;
        final int i13;
        boolean z5;
        int i14;
        Object objRememberedValue9;
        boolean zChanged2;
        Object objRememberedValue10;
        final Context context;
        Object objRememberedValue11;
        boolean zChangedInstance;
        Object objRememberedValue12;
        int currentCompositeKeyHash6;
        Composer composerM1583constructorimpl6;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6;
        Composer composer3;
        final Function1<? super Boolean, Unit> function17;
        final Function1<? super Integer, Unit> function18;
        Double value;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(53319031);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(mutableState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i15 = i2 & 2;
        if (i15 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                function13 = function1;
                i3 |= composerStartRestartGroup.changedInstance(function13) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                    function14 = function12;
                    i3 |= composerStartRestartGroup.changedInstance(function14) ? 256 : 128;
                }
                if ((i3 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
                    composerStartRestartGroup.skipToGroupEnd();
                    function18 = function13;
                    composer3 = composerStartRestartGroup;
                    function17 = function14;
                } else {
                    Function1<? super Integer, Unit> function19 = i15 == 0 ? null : function13;
                    Function1<? super Boolean, Unit> function110 = i4 == 0 ? null : function14;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(53319031, i3, -1, "com.heytap.sports.record.details.cards.EditorDialogContent (ExerciseIntensityCard.kt:443)");
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    companion = Composer.INSTANCE;
                    if (objRememberedValue == companion.getEmpty()) {
                        composerStartRestartGroup.updateRememberedValue(mutableState);
                        objRememberedValue = mutableState;
                    }
                    MutableState mutableState9 = (MutableState) objRememberedValue;
                    exerciseIntensity = (ExerciseIntensity) mutableState9.getValue();
                    if (exerciseIntensity != null || (value = exerciseIntensity.getValue()) == null) {
                        i5 = i3;
                        i6 = 0;
                    } else {
                        double dDoubleValue = value.doubleValue();
                        i5 = i3;
                        i6 = (int) (dDoubleValue / 100.0d);
                    }
                    ExerciseIntensity value2 = mutableState.getValue();
                    Integer algoResult = value2 == null ? value2.getAlgoResult() : null;
                    if (i6 >= 0) {
                        i6 = 0;
                    } else if (i6 > 10) {
                        i6 = 10;
                    }
                    z = i6 != 0 && (algoResult == null || algoResult.intValue() != 1);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == companion.getEmpty()) {
                        objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    mutableState2 = (MutableState) objRememberedValue2;
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == companion.getEmpty()) {
                        objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Integer.valueOf(i6), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    mutableState3 = (MutableState) objRememberedValue3;
                    Object value3 = mutableState9.getValue();
                    zChanged = composerStartRestartGroup.changed(z) | composerStartRestartGroup.changed(i6);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged || objRememberedValue4 == companion.getEmpty()) {
                        mutableState4 = mutableState3;
                        i7 = i6;
                        boolean z6 = z;
                        objRememberedValue4 = new ExerciseIntensityCardKt$EditorDialogContent$1$1(z6, i7, mutableState2, mutableState4, null);
                        z2 = z6;
                        mutableState2 = mutableState2;
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    } else {
                        i7 = i6;
                        z2 = z;
                        mutableState4 = mutableState3;
                    }
                    EffectsKt.LaunchedEffect(value3, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue4, composerStartRestartGroup, 0);
                    String strStringResource = StringResources_androidKt.stringResource(!F(mutableState2) ? R$string.sports_exercise_intensity_lv_title_add2 : a.get(H(mutableState4)).intValue(), composerStartRestartGroup, 0);
                    String strStringResource2 = "";
                    if (F(mutableState2)) {
                        composerStartRestartGroup.startReplaceGroup(-299990569);
                        String strStringResource3 = StringResources_androidKt.stringResource(b.get(H(mutableState4)).intValue(), composerStartRestartGroup, 0);
                        composerStartRestartGroup.endReplaceGroup();
                        str = strStringResource3;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-709781913);
                        composerStartRestartGroup.endReplaceGroup();
                        str = "";
                    }
                    long jM2085getBlack0d7_KjU = !F(mutableState2) ? Color.INSTANCE.m2085getBlack0d7_KjU() : c.invoke(Integer.valueOf(H(mutableState4))).m2069unboximpl();
                    composerStartRestartGroup.startReplaceableGroup(-483455358);
                    Modifier.Companion companion3 = Modifier.INSTANCE;
                    Arrangement arrangement = Arrangement.INSTANCE;
                    Arrangement.Vertical top = arrangement.getTop();
                    Alignment.Companion companion4 = Alignment.INSTANCE;
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion4.getStart(), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                    Function0<ComposeUiNode> constructor = companion5.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion3);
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
                    Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion5.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion5.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = companion5.getSetCompositeKeyHash();
                    if (!composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    float f5 = 5;
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(companion3, 0.0f, Dp.m4370constructorimpl(f5), 0.0f, 0.0f, 13, null), 0.0f, 1, null);
                    int i16 = R$color.sports_record_detail_card;
                    float f6 = 12;
                    Modifier modifierM201backgroundbw27NRU = BackgroundKt.m201backgroundbw27NRU(modifierFillMaxWidth$default, ColorResources_androidKt.colorResource(i16, composerStartRestartGroup, 0), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f6)));
                    composerStartRestartGroup.startReplaceableGroup(-483455358);
                    MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion4.getStart(), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor2 = companion5.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM201backgroundbw27NRU);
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
                    Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy2, companion5.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion5.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = companion5.getSetCompositeKeyHash();
                    if (!composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                        composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    f = 16;
                    Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(companion3, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(19), Dp.m4370constructorimpl(f), 0.0f, 8, null);
                    Alignment.Vertical centerVertically = companion4.getCenterVertically();
                    composerStartRestartGroup.startReplaceableGroup(693286680);
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically, composerStartRestartGroup, 48);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Function1<? super Boolean, Unit> function111 = function110;
                    Function0<ComposeUiNode> constructor3 = companion5.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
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
                    Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRowMeasurePolicy, companion5.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion5.getSetResolvedCompositionLocals());
                    setCompositeKeyHash3 = companion5.getSetCompositeKeyHash();
                    if (!composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                        composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    }
                    function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    if (F(mutableState2)) {
                        composerStartRestartGroup.startReplaceGroup(-303440892);
                        Modifier modifierM201backgroundbw27NRU2 = BackgroundKt.m201backgroundbw27NRU(SizeKt.m603size3ABfNKs(companion3, Dp.m4370constructorimpl(32)), jM2085getBlack0d7_KjU, RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl((float) 7.55d)));
                        Alignment center = companion4.getCenter();
                        composerStartRestartGroup.startReplaceableGroup(733328855);
                        MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(center, false, composerStartRestartGroup, 6);
                        composerStartRestartGroup.startReplaceableGroup(-1323940314);
                        int currentCompositeKeyHash7 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Function0<ComposeUiNode> constructor4 = companion5.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifierM201backgroundbw27NRU2);
                        if (composerStartRestartGroup.getApplier() == null) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor4);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        Composer composerM1583constructorimpl7 = Updater.m1583constructorimpl(composerStartRestartGroup);
                        Updater.m1590setimpl(composerM1583constructorimpl7, measurePolicyRememberBoxMeasurePolicy, companion5.getSetMeasurePolicy());
                        Updater.m1590setimpl(composerM1583constructorimpl7, currentCompositionLocalMap4, companion5.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = companion5.getSetCompositeKeyHash();
                        if (composerM1583constructorimpl7.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl7.rememberedValue(), Integer.valueOf(currentCompositeKeyHash7))) {
                            composerM1583constructorimpl7.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash7));
                            composerM1583constructorimpl7.apply(Integer.valueOf(currentCompositeKeyHash7), setCompositeKeyHash7);
                        }
                        function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(2058660585);
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        j = jM2085getBlack0d7_KjU;
                        mutableState5 = mutableState2;
                        mutableState6 = mutableState4;
                        String strValueOf = H(mutableState4) == 0 ? "<1" : String.valueOf(H(mutableState4));
                        f3 = 0.0f;
                        f2 = f6;
                        z3 = z2;
                        function15 = function19;
                        i9 = i7;
                        companion2 = companion3;
                        i10 = i16;
                        i11 = 12;
                        i8 = i5;
                        TextKt.m1514Text4IGK_g(strValueOf, androidx.compose.foundation.layout.OffsetKt.m515offsetVpY3zN4$default(companion3, 0.0f, Dp.m4370constructorimpl(-1.0f), 1, null), Color.INSTANCE.m2096getWhite0d7_KjU(), TextUnitKt.getSp(24), (FontStyle) null, FontWeight.INSTANCE.getW500(), wyk.c(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 200064, 0, 130960);
                        composerStartRestartGroup = composerStartRestartGroup;
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                        BoxKt.Box(SizeKt.m608width3ABfNKs(companion2, Dp.m4370constructorimpl(f5)), composerStartRestartGroup, 6);
                    } else {
                        j = jM2085getBlack0d7_KjU;
                        i8 = i5;
                        f2 = f6;
                        companion2 = companion3;
                        z3 = z2;
                        function15 = function19;
                        mutableState5 = mutableState2;
                        i9 = i7;
                        mutableState6 = mutableState4;
                        i10 = i16;
                        f3 = 0.0f;
                        i11 = 12;
                        composerStartRestartGroup.startReplaceGroup(-323089157);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier modifierM558paddingqDBjuR0$default2 = PaddingKt.m558paddingqDBjuR0$default(RowScope.weight$default(rowScopeInstance, companion2, 1.0f, false, 2, null), Dp.m4370constructorimpl(3), 0.0f, 0.0f, 0.0f, 14, null);
                    composerStartRestartGroup.startReplaceableGroup(-483455358);
                    MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion4.getStart(), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor5 = companion5.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf5 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default2);
                    if (composerStartRestartGroup.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.useNode();
                    } else {
                        composerStartRestartGroup.createNode(constructor5);
                    }
                    composerM1583constructorimpl4 = Updater.m1583constructorimpl(composerStartRestartGroup);
                    Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyColumnMeasurePolicy3, companion5.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap5, companion5.getSetResolvedCompositionLocals());
                    setCompositeKeyHash4 = companion5.getSetCompositeKeyHash();
                    if (!composerM1583constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                        composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                        composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                    }
                    function3ModifierMaterializerOf5.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    long sp = TextUnitKt.getSp(18);
                    FontFamily fontFamilyC = wyk.c(0, 1, null);
                    FontWeight.Companion companion6 = FontWeight.INSTANCE;
                    composer2 = composerStartRestartGroup;
                    TextKt.m1514Text4IGK_g(strStringResource, (Modifier) null, ColorResources_androidKt.colorResource(R$color.sports_exercise_intensity_card_lv, composerStartRestartGroup, 0), sp, (FontStyle) null, companion6.getW500(), fontFamilyC, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 199680, 0, 130962);
                    TextKt.m1514Text4IGK_g(str, (Modifier) null, ColorResources_androidKt.colorResource(R$color.sports_exercise_intensity_card_lv_desc, composer2, 0), TextUnitKt.getSp(i11), (FontStyle) null, companion6.getW400(), wyk.e(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 199680, 0, 130962);
                    composer2.endReplaceableGroup();
                    composer2.endNode();
                    composer2.endReplaceableGroup();
                    composer2.endReplaceableGroup();
                    composer2.endReplaceableGroup();
                    composer2.endNode();
                    composer2.endReplaceableGroup();
                    composer2.endReplaceableGroup();
                    objRememberedValue5 = composer2.rememberedValue();
                    if (objRememberedValue5 != companion.getEmpty()) {
                        i12 = 2;
                        objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(f3), null, 2, null);
                        composer2.updateRememberedValue(objRememberedValue5);
                    } else {
                        i12 = 2;
                    }
                    final MutableState mutableState10 = (MutableState) objRememberedValue5;
                    objRememberedValue6 = composer2.rememberedValue();
                    if (objRememberedValue6 == companion.getEmpty()) {
                        objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(3.0f), null, i12, null);
                        composer2.updateRememberedValue(objRememberedValue6);
                    }
                    final MutableState mutableState11 = (MutableState) objRememberedValue6;
                    float f7 = f3;
                    Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(PaddingKt.m556paddingVpY3zN4$default(companion2, Dp.m4370constructorimpl(f), f7, i12, null), 0.0f, Dp.m4370constructorimpl(20), 0.0f, 0.0f, 13, null), f7, 1, null), ((Density) composer2.consume(CompositionLocalsKt.getLocalDensity())).mo301toDpu2uoSUM(J(mutableState10)));
                    objRememberedValue7 = composer2.rememberedValue();
                    if (objRememberedValue7 == companion.getEmpty()) {
                        final float f8 = 296.0f;
                        final float f9 = 36.0f;
                        objRememberedValue7 = new Function1() { // from class: com.oplus.aiunit.vision.g37
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ExerciseIntensityCardKt.N(f8, f9, mutableState11, mutableState10, (IntSize) obj);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue7);
                    }
                    Modifier modifierOnSizeChanged = OnRemeasuredModifierKt.onSizeChanged(modifierM589height3ABfNKs, (Function1) objRememberedValue7);
                    Alignment centerStart = companion4.getCenterStart();
                    composer2.startReplaceableGroup(733328855);
                    MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(centerStart, false, composer2, 6);
                    composer2.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap6 = composer2.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor6 = companion5.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf6 = LayoutKt.modifierMaterializerOf(modifierOnSizeChanged);
                    if (composer2.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.useNode();
                    } else {
                        composer2.createNode(constructor6);
                    }
                    composerM1583constructorimpl5 = Updater.m1583constructorimpl(composer2);
                    Updater.m1590setimpl(composerM1583constructorimpl5, measurePolicyRememberBoxMeasurePolicy2, companion5.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl5, currentCompositionLocalMap6, companion5.getSetResolvedCompositionLocals());
                    setCompositeKeyHash5 = companion5.getSetCompositeKeyHash();
                    if (!composerM1583constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                        composerM1583constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                        composerM1583constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                    }
                    function3ModifierMaterializerOf6.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
                    composer2.startReplaceableGroup(2058660585);
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                    List listListOf = CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(L(mutableState11) * 106.0f), Float.valueOf(L(mutableState11) * 76.0f), Float.valueOf(L(mutableState11) * 50.0f), Float.valueOf(L(mutableState11) * 50.0f)});
                    float fL = L(mutableState11) * 26.0f;
                    float fJ = J(mutableState10);
                    float fL2 = 13 * L(mutableState11);
                    float f10 = i12;
                    float fL3 = L(mutableState11) * f10;
                    float f11 = 6;
                    float fL4 = L(mutableState11) * f11;
                    float fL5 = L(mutableState11) * 1.7f;
                    float fL6 = f11 * L(mutableState11);
                    boolean zF = F(mutableState5);
                    int iH = H(mutableState6);
                    int i17 = i8 & 112;
                    z4 = i17 != 32;
                    objRememberedValue8 = composer2.rememberedValue();
                    if (!z4 || objRememberedValue8 == companion.getEmpty()) {
                        f4 = f;
                        mutableState7 = mutableState5;
                        mutableState8 = mutableState6;
                        function16 = function15;
                        objRememberedValue8 = new Function2() { // from class: com.oplus.aiunit.vision.h37
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ExerciseIntensityCardKt.O(function16, mutableState8, mutableState7, (List) obj, ((Float) obj2).floatValue());
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue8);
                    } else {
                        f4 = f;
                        mutableState7 = mutableState5;
                        mutableState8 = mutableState6;
                        function16 = function15;
                    }
                    final MutableState mutableState12 = mutableState7;
                    final Function1<? super Integer, Unit> function112 = function16;
                    B(fL, j, listListOf, fJ, fL2, fL3, fL4, fL5, fL6, zF, iH, function111, (Function2) objRememberedValue8, composer2, 0, (i8 >> 3) & 112, 0);
                    composer2.endReplaceableGroup();
                    composer2.endNode();
                    composer2.endReplaceableGroup();
                    composer2.endReplaceableGroup();
                    BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(PaddingKt.m556paddingVpY3zN4$default(companion2, Dp.m4370constructorimpl(f4), 0.0f, 2, null), 0.0f, Dp.m4370constructorimpl(f4), 0.0f, 0.0f, 13, null), 0.0f, 1, null), Dp.m4370constructorimpl(0.33f)), ColorKt.Color(1107296256), null, 2, null), composer2, 6);
                    float f12 = 9;
                    TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.sports_edit_exercise_intensity_operation_tips, composer2, 0), PaddingKt.m558paddingqDBjuR0$default(PaddingKt.m556paddingVpY3zN4$default(companion2, Dp.m4370constructorimpl(f4), 0.0f, 2, null), 0.0f, Dp.m4370constructorimpl(f12), 0.0f, 0.0f, 13, null), ColorResources_androidKt.colorResource(R$color.sports_edit_exercise_intensity_operation_tips, composer2, 0), TextUnitKt.getSp(i11), (FontStyle) null, companion6.getW400(), wyk.e(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 199728, 0, 130960);
                    i13 = i9;
                    if (i13 != H(mutableState8)) {
                        z5 = z3;
                        if (z5 == F(mutableState12)) {
                            composer2.startReplaceGroup(1589692147);
                            composer2.endReplaceGroup();
                            i14 = 0;
                        }
                        String str2 = strStringResource2;
                        long sp2 = TextUnitKt.getSp(i11);
                        FontFamily fontFamilyE = wyk.e(i14, 1, null);
                        FontWeight w400 = companion6.getW400();
                        long jColor = ColorKt.Color(4278216447L);
                        Modifier.Companion companion7 = companion2;
                        Modifier modifierM558paddingqDBjuR0$default3 = PaddingKt.m558paddingqDBjuR0$default(companion7, Dp.m4370constructorimpl(f4), Dp.m4370constructorimpl(f10), 0.0f, Dp.m4370constructorimpl(f12), 4, null);
                        objRememberedValue9 = composer2.rememberedValue();
                        if (objRememberedValue9 == companion.getEmpty()) {
                            objRememberedValue9 = InteractionSourceKt.MutableInteractionSource();
                            composer2.updateRememberedValue(objRememberedValue9);
                        }
                        MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue9;
                        zChanged2 = composer2.changed(i13) | composer2.changed(z5) | (i17 == 32);
                        objRememberedValue10 = composer2.rememberedValue();
                        if (zChanged2 || objRememberedValue10 == companion.getEmpty()) {
                            final MutableState mutableState13 = mutableState8;
                            final boolean z7 = z5;
                            Function0 function0 = new Function0() { // from class: com.oplus.aiunit.vision.i37
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ExerciseIntensityCardKt.P(i13, z7, function112, mutableState13, mutableState12);
                                }
                            };
                            composer2.updateRememberedValue(function0);
                            objRememberedValue10 = function0;
                        }
                        TextKt.m1514Text4IGK_g(str2, ClickableKt.m234clickableO2vRcR0$default(modifierM558paddingqDBjuR0$default3, mutableInteractionSource, null, false, null, null, (Function0) objRememberedValue10, 28, null), jColor, sp2, (FontStyle) null, w400, fontFamilyE, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 200064, 0, 130960);
                        composer2.endReplaceableGroup();
                        composer2.endNode();
                        composer2.endReplaceableGroup();
                        composer2.endReplaceableGroup();
                        context = (Context) composer2.consume(AndroidCompositionLocals_androidKt.getLocalContext());
                        Modifier modifierM201backgroundbw27NRU3 = BackgroundKt.m201backgroundbw27NRU(SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(companion7, 0.0f, Dp.m4370constructorimpl(f4), 0.0f, Dp.m4370constructorimpl(37), 5, null), 0.0f, 1, null), ColorResources_androidKt.colorResource(i10, composer2, 0), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f2)));
                        objRememberedValue11 = composer2.rememberedValue();
                        if (objRememberedValue11 == companion.getEmpty()) {
                            objRememberedValue11 = InteractionSourceKt.MutableInteractionSource();
                            composer2.updateRememberedValue(objRememberedValue11);
                        }
                        MutableInteractionSource mutableInteractionSource2 = (MutableInteractionSource) objRememberedValue11;
                        zChangedInstance = composer2.changedInstance(context);
                        objRememberedValue12 = composer2.rememberedValue();
                        if (!zChangedInstance || objRememberedValue12 == companion.getEmpty()) {
                            objRememberedValue12 = new Function0() { // from class: com.oplus.aiunit.vision.j37
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ExerciseIntensityCardKt.Q(context);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue12);
                        }
                        Modifier modifierM555paddingVpY3zN4 = PaddingKt.m555paddingVpY3zN4(ClickableKt.m234clickableO2vRcR0$default(modifierM201backgroundbw27NRU3, mutableInteractionSource2, null, false, null, null, (Function0) objRememberedValue12, 28, null), Dp.m4370constructorimpl(f4), Dp.m4370constructorimpl(15));
                        composer2.startReplaceableGroup(693286680);
                        MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement.getStart(), companion4.getTop(), composer2, 0);
                        composer2.startReplaceableGroup(-1323940314);
                        currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap7 = composer2.getCurrentCompositionLocalMap();
                        Function0<ComposeUiNode> constructor7 = companion5.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf7 = LayoutKt.modifierMaterializerOf(modifierM555paddingVpY3zN4);
                        if (composer2.getApplier() == null) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.useNode();
                        } else {
                            composer2.createNode(constructor7);
                        }
                        composerM1583constructorimpl6 = Updater.m1583constructorimpl(composer2);
                        Updater.m1590setimpl(composerM1583constructorimpl6, measurePolicyRowMeasurePolicy2, companion5.getSetMeasurePolicy());
                        Updater.m1590setimpl(composerM1583constructorimpl6, currentCompositionLocalMap7, companion5.getSetResolvedCompositionLocals());
                        setCompositeKeyHash6 = companion5.getSetCompositeKeyHash();
                        if (!composerM1583constructorimpl6.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                            composerM1583constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                            composerM1583constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash6);
                        }
                        function3ModifierMaterializerOf7.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
                        composer2.startReplaceableGroup(2058660585);
                        composer3 = composer2;
                        TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.sports_edit_exercise_intensity_to_load_bt, composer2, 0), RowScope.weight$default(rowScopeInstance, SizeKt.wrapContentHeight$default(SizeKt.wrapContentWidth$default(companion7, companion4.getStart(), false, 2, null), null, false, 3, null), 1.0f, false, 2, null), ColorResources_androidKt.colorResource(R$color.sports_record_card_title, composer2, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, wyk.c(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m4313getVisiblegIe3tQ8(), false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, ConfigPackage.FRAME_SIZE_4, 48, 128944);
                        ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.sports_alpha_20_right_arrow, composer3, 0), (String) null, hw0.b(companion7), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer3, 48, 120);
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
                        function17 = function111;
                        function18 = function112;
                    } else {
                        z5 = z3;
                    }
                    composer2.startReplaceGroup(1298206696);
                    i14 = 0;
                    strStringResource2 = StringResources_androidKt.stringResource(R$string.sports_edit_exercise_intensity_reset, composer2, 0);
                    composer2.endReplaceGroup();
                    String str22 = strStringResource2;
                    long sp22 = TextUnitKt.getSp(i11);
                    FontFamily fontFamilyE2 = wyk.e(i14, 1, null);
                    FontWeight w4002 = companion6.getW400();
                    long jColor2 = ColorKt.Color(4278216447L);
                    Modifier.Companion companion72 = companion2;
                    Modifier modifierM558paddingqDBjuR0$default32 = PaddingKt.m558paddingqDBjuR0$default(companion72, Dp.m4370constructorimpl(f4), Dp.m4370constructorimpl(f10), 0.0f, Dp.m4370constructorimpl(f12), 4, null);
                    objRememberedValue9 = composer2.rememberedValue();
                    if (objRememberedValue9 == companion.getEmpty()) {
                    }
                    MutableInteractionSource mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue9;
                    zChanged2 = composer2.changed(i13) | composer2.changed(z5) | (i17 == 32);
                    objRememberedValue10 = composer2.rememberedValue();
                    if (zChanged2) {
                        final MutableState mutableState132 = mutableState8;
                        final boolean z72 = z5;
                        Function0 function02 = new Function0() { // from class: com.oplus.aiunit.vision.i37
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ExerciseIntensityCardKt.P(i13, z72, function112, mutableState132, mutableState12);
                            }
                        };
                        composer2.updateRememberedValue(function02);
                        objRememberedValue10 = function02;
                        TextKt.m1514Text4IGK_g(str22, ClickableKt.m234clickableO2vRcR0$default(modifierM558paddingqDBjuR0$default32, mutableInteractionSource3, null, false, null, null, (Function0) objRememberedValue10, 28, null), jColor2, sp22, (FontStyle) null, w4002, fontFamilyE2, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 200064, 0, 130960);
                        composer2.endReplaceableGroup();
                        composer2.endNode();
                        composer2.endReplaceableGroup();
                        composer2.endReplaceableGroup();
                        context = (Context) composer2.consume(AndroidCompositionLocals_androidKt.getLocalContext());
                        Modifier modifierM201backgroundbw27NRU32 = BackgroundKt.m201backgroundbw27NRU(SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(companion72, 0.0f, Dp.m4370constructorimpl(f4), 0.0f, Dp.m4370constructorimpl(37), 5, null), 0.0f, 1, null), ColorResources_androidKt.colorResource(i10, composer2, 0), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f2)));
                        objRememberedValue11 = composer2.rememberedValue();
                        if (objRememberedValue11 == companion.getEmpty()) {
                        }
                        MutableInteractionSource mutableInteractionSource22 = (MutableInteractionSource) objRememberedValue11;
                        zChangedInstance = composer2.changedInstance(context);
                        objRememberedValue12 = composer2.rememberedValue();
                        if (!zChangedInstance) {
                            objRememberedValue12 = new Function0() { // from class: com.oplus.aiunit.vision.j37
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ExerciseIntensityCardKt.Q(context);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue12);
                            Modifier modifierM555paddingVpY3zN42 = PaddingKt.m555paddingVpY3zN4(ClickableKt.m234clickableO2vRcR0$default(modifierM201backgroundbw27NRU32, mutableInteractionSource22, null, false, null, null, (Function0) objRememberedValue12, 28, null), Dp.m4370constructorimpl(f4), Dp.m4370constructorimpl(15));
                            composer2.startReplaceableGroup(693286680);
                            MeasurePolicy measurePolicyRowMeasurePolicy22 = RowKt.rowMeasurePolicy(arrangement.getStart(), companion4.getTop(), composer2, 0);
                            composer2.startReplaceableGroup(-1323940314);
                            currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            CompositionLocalMap currentCompositionLocalMap72 = composer2.getCurrentCompositionLocalMap();
                            Function0<ComposeUiNode> constructor72 = companion5.getConstructor();
                            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf72 = LayoutKt.modifierMaterializerOf(modifierM555paddingVpY3zN42);
                            if (composer2.getApplier() == null) {
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                            }
                            composerM1583constructorimpl6 = Updater.m1583constructorimpl(composer2);
                            Updater.m1590setimpl(composerM1583constructorimpl6, measurePolicyRowMeasurePolicy22, companion5.getSetMeasurePolicy());
                            Updater.m1590setimpl(composerM1583constructorimpl6, currentCompositionLocalMap72, companion5.getSetResolvedCompositionLocals());
                            setCompositeKeyHash6 = companion5.getSetCompositeKeyHash();
                            if (!composerM1583constructorimpl6.getInserting()) {
                                composerM1583constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                                composerM1583constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash6);
                                function3ModifierMaterializerOf72.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
                                composer2.startReplaceableGroup(2058660585);
                                composer3 = composer2;
                                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.sports_edit_exercise_intensity_to_load_bt, composer2, 0), RowScope.weight$default(rowScopeInstance, SizeKt.wrapContentHeight$default(SizeKt.wrapContentWidth$default(companion72, companion4.getStart(), false, 2, null), null, false, 3, null), 1.0f, false, 2, null), ColorResources_androidKt.colorResource(R$color.sports_record_card_title, composer2, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, wyk.c(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m4313getVisiblegIe3tQ8(), false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, ConfigPackage.FRAME_SIZE_4, 48, 128944);
                                ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.sports_alpha_20_right_arrow, composer3, 0), (String) null, hw0.b(companion72), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer3, 48, 120);
                                composer3.endReplaceableGroup();
                                composer3.endNode();
                                composer3.endReplaceableGroup();
                                composer3.endReplaceableGroup();
                                composer3.endReplaceableGroup();
                                composer3.endNode();
                                composer3.endReplaceableGroup();
                                composer3.endReplaceableGroup();
                                if (ComposerKt.isTraceInProgress()) {
                                }
                                function17 = function111;
                                function18 = function112;
                            }
                        }
                    }
                }
                scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.k37
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ExerciseIntensityCardKt.R(mutableState, function18, function17, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i3 |= RendererCapabilities.DECODER_SUPPORT_MASK;
            function14 = function12;
            if ((i3 & 147) == 146) {
                if (i15 == 0) {
                }
                if (i4 == 0) {
                }
                if (ComposerKt.isTraceInProgress()) {
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                companion = Composer.INSTANCE;
                if (objRememberedValue == companion.getEmpty()) {
                }
                MutableState mutableState92 = (MutableState) objRememberedValue;
                exerciseIntensity = (ExerciseIntensity) mutableState92.getValue();
                if (exerciseIntensity != null) {
                    i5 = i3;
                    i6 = 0;
                    ExerciseIntensity value22 = mutableState.getValue();
                    if (value22 == null) {
                    }
                    if (i6 >= 0) {
                    }
                    if (i6 != 0) {
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == companion.getEmpty()) {
                        }
                        mutableState2 = (MutableState) objRememberedValue2;
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue3 == companion.getEmpty()) {
                        }
                        mutableState3 = (MutableState) objRememberedValue3;
                        Object value32 = mutableState92.getValue();
                        zChanged = composerStartRestartGroup.changed(z) | composerStartRestartGroup.changed(i6);
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (zChanged) {
                            mutableState4 = mutableState3;
                            i7 = i6;
                            boolean z62 = z;
                            objRememberedValue4 = new ExerciseIntensityCardKt$EditorDialogContent$1$1(z62, i7, mutableState2, mutableState4, null);
                            z2 = z62;
                            mutableState2 = mutableState2;
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                            EffectsKt.LaunchedEffect(value32, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue4, composerStartRestartGroup, 0);
                            String strStringResource4 = StringResources_androidKt.stringResource(!F(mutableState2) ? R$string.sports_exercise_intensity_lv_title_add2 : a.get(H(mutableState4)).intValue(), composerStartRestartGroup, 0);
                            String strStringResource22 = "";
                            if (F(mutableState2)) {
                            }
                            if (!F(mutableState2)) {
                            }
                            composerStartRestartGroup.startReplaceableGroup(-483455358);
                            Modifier.Companion companion32 = Modifier.INSTANCE;
                            Arrangement arrangement2 = Arrangement.INSTANCE;
                            Arrangement.Vertical top2 = arrangement2.getTop();
                            Alignment.Companion companion42 = Alignment.INSTANCE;
                            MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(top2, companion42.getStart(), composerStartRestartGroup, 0);
                            composerStartRestartGroup.startReplaceableGroup(-1323940314);
                            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                            CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            ComposeUiNode.Companion companion52 = ComposeUiNode.INSTANCE;
                            Function0<ComposeUiNode> constructor8 = companion52.getConstructor();
                            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf8 = LayoutKt.modifierMaterializerOf(companion32);
                            if (composerStartRestartGroup.getApplier() == null) {
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                            }
                            composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy4, companion52.getSetMeasurePolicy());
                            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap8, companion52.getSetResolvedCompositionLocals());
                            setCompositeKeyHash = companion52.getSetCompositeKeyHash();
                            if (!composerM1583constructorimpl.getInserting()) {
                                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                function3ModifierMaterializerOf8.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                                composerStartRestartGroup.startReplaceableGroup(2058660585);
                                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                                float f52 = 5;
                                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(companion32, 0.0f, Dp.m4370constructorimpl(f52), 0.0f, 0.0f, 13, null), 0.0f, 1, null);
                                int i162 = R$color.sports_record_detail_card;
                                float f62 = 12;
                                Modifier modifierM201backgroundbw27NRU4 = BackgroundKt.m201backgroundbw27NRU(modifierFillMaxWidth$default2, ColorResources_androidKt.colorResource(i162, composerStartRestartGroup, 0), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f62)));
                                composerStartRestartGroup.startReplaceableGroup(-483455358);
                                MeasurePolicy measurePolicyColumnMeasurePolicy22 = ColumnKt.columnMeasurePolicy(arrangement2.getTop(), companion42.getStart(), composerStartRestartGroup, 0);
                                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                                CompositionLocalMap currentCompositionLocalMap22 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                Function0<ComposeUiNode> constructor22 = companion52.getConstructor();
                                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf22 = LayoutKt.modifierMaterializerOf(modifierM201backgroundbw27NRU4);
                                if (composerStartRestartGroup.getApplier() == null) {
                                }
                                composerStartRestartGroup.startReusableNode();
                                if (composerStartRestartGroup.getInserting()) {
                                }
                                composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
                                Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy22, companion52.getSetMeasurePolicy());
                                Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap22, companion52.getSetResolvedCompositionLocals());
                                setCompositeKeyHash2 = companion52.getSetCompositeKeyHash();
                                if (!composerM1583constructorimpl2.getInserting()) {
                                    composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                    composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                    function3ModifierMaterializerOf22.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                                    f = 16;
                                    Modifier modifierM558paddingqDBjuR0$default4 = PaddingKt.m558paddingqDBjuR0$default(companion32, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(19), Dp.m4370constructorimpl(f), 0.0f, 8, null);
                                    Alignment.Vertical centerVertically2 = companion42.getCenterVertically();
                                    composerStartRestartGroup.startReplaceableGroup(693286680);
                                    MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(arrangement2.getStart(), centerVertically2, composerStartRestartGroup, 48);
                                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                                    currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                                    CompositionLocalMap currentCompositionLocalMap32 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                    Function1<? super Boolean, Unit> function1112 = function110;
                                    Function0<ComposeUiNode> constructor32 = companion52.getConstructor();
                                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf32 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default4);
                                    if (composerStartRestartGroup.getApplier() == null) {
                                    }
                                    composerStartRestartGroup.startReusableNode();
                                    if (composerStartRestartGroup.getInserting()) {
                                    }
                                    composerM1583constructorimpl3 = Updater.m1583constructorimpl(composerStartRestartGroup);
                                    Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRowMeasurePolicy3, companion52.getSetMeasurePolicy());
                                    Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap32, companion52.getSetResolvedCompositionLocals());
                                    setCompositeKeyHash3 = companion52.getSetCompositeKeyHash();
                                    if (!composerM1583constructorimpl3.getInserting()) {
                                        composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                                        composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                                        function3ModifierMaterializerOf32.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                                        composerStartRestartGroup.startReplaceableGroup(2058660585);
                                        RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                                        if (F(mutableState2)) {
                                        }
                                        composerStartRestartGroup.endReplaceGroup();
                                        Modifier modifierM558paddingqDBjuR0$default22 = PaddingKt.m558paddingqDBjuR0$default(RowScope.weight$default(rowScopeInstance2, companion2, 1.0f, false, 2, null), Dp.m4370constructorimpl(3), 0.0f, 0.0f, 0.0f, 14, null);
                                        composerStartRestartGroup.startReplaceableGroup(-483455358);
                                        MeasurePolicy measurePolicyColumnMeasurePolicy32 = ColumnKt.columnMeasurePolicy(arrangement2.getTop(), companion42.getStart(), composerStartRestartGroup, 0);
                                        composerStartRestartGroup.startReplaceableGroup(-1323940314);
                                        currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                                        CompositionLocalMap currentCompositionLocalMap52 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                        Function0<ComposeUiNode> constructor52 = companion52.getConstructor();
                                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf52 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default22);
                                        if (composerStartRestartGroup.getApplier() == null) {
                                        }
                                        composerStartRestartGroup.startReusableNode();
                                        if (composerStartRestartGroup.getInserting()) {
                                        }
                                        composerM1583constructorimpl4 = Updater.m1583constructorimpl(composerStartRestartGroup);
                                        Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyColumnMeasurePolicy32, companion52.getSetMeasurePolicy());
                                        Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap52, companion52.getSetResolvedCompositionLocals());
                                        setCompositeKeyHash4 = companion52.getSetCompositeKeyHash();
                                        if (!composerM1583constructorimpl4.getInserting()) {
                                            composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                                            composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                                            function3ModifierMaterializerOf52.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                                            composerStartRestartGroup.startReplaceableGroup(2058660585);
                                            long sp3 = TextUnitKt.getSp(18);
                                            FontFamily fontFamilyC2 = wyk.c(0, 1, null);
                                            FontWeight.Companion companion62 = FontWeight.INSTANCE;
                                            composer2 = composerStartRestartGroup;
                                            TextKt.m1514Text4IGK_g(strStringResource4, (Modifier) null, ColorResources_androidKt.colorResource(R$color.sports_exercise_intensity_card_lv, composerStartRestartGroup, 0), sp3, (FontStyle) null, companion62.getW500(), fontFamilyC2, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 199680, 0, 130962);
                                            TextKt.m1514Text4IGK_g(str, (Modifier) null, ColorResources_androidKt.colorResource(R$color.sports_exercise_intensity_card_lv_desc, composer2, 0), TextUnitKt.getSp(i11), (FontStyle) null, companion62.getW400(), wyk.e(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 199680, 0, 130962);
                                            composer2.endReplaceableGroup();
                                            composer2.endNode();
                                            composer2.endReplaceableGroup();
                                            composer2.endReplaceableGroup();
                                            composer2.endReplaceableGroup();
                                            composer2.endNode();
                                            composer2.endReplaceableGroup();
                                            composer2.endReplaceableGroup();
                                            objRememberedValue5 = composer2.rememberedValue();
                                            if (objRememberedValue5 != companion.getEmpty()) {
                                            }
                                            final MutableState mutableState102 = (MutableState) objRememberedValue5;
                                            objRememberedValue6 = composer2.rememberedValue();
                                            if (objRememberedValue6 == companion.getEmpty()) {
                                            }
                                            final MutableState mutableState112 = (MutableState) objRememberedValue6;
                                            float f72 = f3;
                                            Modifier modifierM589height3ABfNKs2 = SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(PaddingKt.m556paddingVpY3zN4$default(companion2, Dp.m4370constructorimpl(f), f72, i12, null), 0.0f, Dp.m4370constructorimpl(20), 0.0f, 0.0f, 13, null), f72, 1, null), ((Density) composer2.consume(CompositionLocalsKt.getLocalDensity())).mo301toDpu2uoSUM(J(mutableState102)));
                                            objRememberedValue7 = composer2.rememberedValue();
                                            if (objRememberedValue7 == companion.getEmpty()) {
                                            }
                                            Modifier modifierOnSizeChanged2 = OnRemeasuredModifierKt.onSizeChanged(modifierM589height3ABfNKs2, (Function1) objRememberedValue7);
                                            Alignment centerStart2 = companion42.getCenterStart();
                                            composer2.startReplaceableGroup(733328855);
                                            MeasurePolicy measurePolicyRememberBoxMeasurePolicy22 = BoxKt.rememberBoxMeasurePolicy(centerStart2, false, composer2, 6);
                                            composer2.startReplaceableGroup(-1323940314);
                                            currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                            CompositionLocalMap currentCompositionLocalMap62 = composer2.getCurrentCompositionLocalMap();
                                            Function0<ComposeUiNode> constructor62 = companion52.getConstructor();
                                            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf62 = LayoutKt.modifierMaterializerOf(modifierOnSizeChanged2);
                                            if (composer2.getApplier() == null) {
                                            }
                                            composer2.startReusableNode();
                                            if (composer2.getInserting()) {
                                            }
                                            composerM1583constructorimpl5 = Updater.m1583constructorimpl(composer2);
                                            Updater.m1590setimpl(composerM1583constructorimpl5, measurePolicyRememberBoxMeasurePolicy22, companion52.getSetMeasurePolicy());
                                            Updater.m1590setimpl(composerM1583constructorimpl5, currentCompositionLocalMap62, companion52.getSetResolvedCompositionLocals());
                                            setCompositeKeyHash5 = companion52.getSetCompositeKeyHash();
                                            if (!composerM1583constructorimpl5.getInserting()) {
                                                composerM1583constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                                                composerM1583constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                                                function3ModifierMaterializerOf62.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
                                                composer2.startReplaceableGroup(2058660585);
                                                BoxScopeInstance boxScopeInstance22 = BoxScopeInstance.INSTANCE;
                                                List listListOf2 = CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(L(mutableState112) * 106.0f), Float.valueOf(L(mutableState112) * 76.0f), Float.valueOf(L(mutableState112) * 50.0f), Float.valueOf(L(mutableState112) * 50.0f)});
                                                float fL7 = L(mutableState112) * 26.0f;
                                                float fJ2 = J(mutableState102);
                                                float fL22 = 13 * L(mutableState112);
                                                float f102 = i12;
                                                float fL32 = L(mutableState112) * f102;
                                                float f112 = 6;
                                                float fL42 = L(mutableState112) * f112;
                                                float fL52 = L(mutableState112) * 1.7f;
                                                float fL62 = f112 * L(mutableState112);
                                                boolean zF2 = F(mutableState5);
                                                int iH2 = H(mutableState6);
                                                int i172 = i8 & 112;
                                                if (i172 != 32) {
                                                }
                                                objRememberedValue8 = composer2.rememberedValue();
                                                if (z4) {
                                                    f4 = f;
                                                    mutableState7 = mutableState5;
                                                    mutableState8 = mutableState6;
                                                    function16 = function15;
                                                    objRememberedValue8 = new Function2() { // from class: com.oplus.aiunit.vision.h37
                                                        @Override // kotlin.jvm.functions.Function2
                                                        public final Object invoke(Object obj, Object obj2) {
                                                            return ExerciseIntensityCardKt.O(function16, mutableState8, mutableState7, (List) obj, ((Float) obj2).floatValue());
                                                        }
                                                    };
                                                    composer2.updateRememberedValue(objRememberedValue8);
                                                    final MutableState mutableState122 = mutableState7;
                                                    final Function1 function1122 = function16;
                                                    B(fL7, j, listListOf2, fJ2, fL22, fL32, fL42, fL52, fL62, zF2, iH2, function1112, (Function2) objRememberedValue8, composer2, 0, (i8 >> 3) & 112, 0);
                                                    composer2.endReplaceableGroup();
                                                    composer2.endNode();
                                                    composer2.endReplaceableGroup();
                                                    composer2.endReplaceableGroup();
                                                    BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(PaddingKt.m556paddingVpY3zN4$default(companion2, Dp.m4370constructorimpl(f4), 0.0f, 2, null), 0.0f, Dp.m4370constructorimpl(f4), 0.0f, 0.0f, 13, null), 0.0f, 1, null), Dp.m4370constructorimpl(0.33f)), ColorKt.Color(1107296256), null, 2, null), composer2, 6);
                                                    float f122 = 9;
                                                    TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.sports_edit_exercise_intensity_operation_tips, composer2, 0), PaddingKt.m558paddingqDBjuR0$default(PaddingKt.m556paddingVpY3zN4$default(companion2, Dp.m4370constructorimpl(f4), 0.0f, 2, null), 0.0f, Dp.m4370constructorimpl(f122), 0.0f, 0.0f, 13, null), ColorResources_androidKt.colorResource(R$color.sports_edit_exercise_intensity_operation_tips, composer2, 0), TextUnitKt.getSp(i11), (FontStyle) null, companion62.getW400(), wyk.e(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 199728, 0, 130960);
                                                    i13 = i9;
                                                    if (i13 != H(mutableState8)) {
                                                    }
                                                    composer2.startReplaceGroup(1298206696);
                                                    i14 = 0;
                                                    strStringResource22 = StringResources_androidKt.stringResource(R$string.sports_edit_exercise_intensity_reset, composer2, 0);
                                                    composer2.endReplaceGroup();
                                                    String str222 = strStringResource22;
                                                    long sp222 = TextUnitKt.getSp(i11);
                                                    FontFamily fontFamilyE22 = wyk.e(i14, 1, null);
                                                    FontWeight w40022 = companion62.getW400();
                                                    long jColor22 = ColorKt.Color(4278216447L);
                                                    Modifier.Companion companion722 = companion2;
                                                    Modifier modifierM558paddingqDBjuR0$default322 = PaddingKt.m558paddingqDBjuR0$default(companion722, Dp.m4370constructorimpl(f4), Dp.m4370constructorimpl(f102), 0.0f, Dp.m4370constructorimpl(f122), 4, null);
                                                    objRememberedValue9 = composer2.rememberedValue();
                                                    if (objRememberedValue9 == companion.getEmpty()) {
                                                    }
                                                    MutableInteractionSource mutableInteractionSource32 = (MutableInteractionSource) objRememberedValue9;
                                                    zChanged2 = composer2.changed(i13) | composer2.changed(z5) | (i172 == 32);
                                                    objRememberedValue10 = composer2.rememberedValue();
                                                    if (zChanged2) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
            }
        }
        function13 = function1;
        i4 = i2 & 4;
        if (i4 != 0) {
        }
        function14 = function12;
        if ((i3 & 147) == 146) {
        }
        scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
        }
    }

    public static final boolean F(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    public static final void G(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    public static final int H(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    public static final void I(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    public static final float J(MutableState<Float> mutableState) {
        return mutableState.getValue().floatValue();
    }

    public static final void K(MutableState<Float> mutableState, float f) {
        mutableState.setValue(Float.valueOf(f));
    }

    public static final float L(MutableState<Float> mutableState) {
        return mutableState.getValue().floatValue();
    }

    public static final void M(MutableState<Float> mutableState, float f) {
        mutableState.setValue(Float.valueOf(f));
    }

    public static final Unit N(float f, float f2, MutableState mutableState, MutableState mutableState2, IntSize intSize) {
        if (IntSize.m4540getWidthimpl(intSize.getPackedValue()) == 0) {
            return Unit.INSTANCE;
        }
        M(mutableState, IntSize.m4540getWidthimpl(intSize.getPackedValue()) / f);
        K(mutableState2, f2 * L(mutableState));
        return Unit.INSTANCE;
    }

    public static final Unit O(Function1 function1, MutableState mutableState, MutableState mutableState2, List scaleXList, float f) {
        Intrinsics.checkNotNullParameter(scaleXList, "scaleXList");
        if (!scaleXList.isEmpty()) {
            float f2 = Float.MAX_VALUE;
            int i = 0;
            int i2 = -1;
            for (Object obj : scaleXList) {
                int i3 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                float fAbs = Math.abs(((Number) obj).floatValue() - f);
                if (fAbs < f2) {
                    i2 = i;
                    f2 = fAbs;
                }
                i = i3;
            }
            if (i2 > -1) {
                I(mutableState, i2);
                G(mutableState2, false);
                if (function1 != null) {
                    function1.invoke(Integer.valueOf(H(mutableState)));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit P(int i, boolean z, Function1 function1, MutableState mutableState, MutableState mutableState2) {
        if (i != H(mutableState) || z != F(mutableState2)) {
            I(mutableState, i);
            G(mutableState2, z);
            if (function1 != null) {
                function1.invoke(Integer.valueOf(H(mutableState)));
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit Q(Context context) {
        context.startActivity(new Intent(context, (Class<?>) ExerciseLoadActivity.class));
        return Unit.INSTANCE;
    }

    public static final Unit R(MutableState mutableState, Function1 function1, Function1 function12, int i, int i2, Composer composer, int i3) {
        E(mutableState, function1, function12, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final boolean Z(String str) {
        String currentConnectId = lo4.managerApi.getCurrentConnectId();
        if (currentConnectId == null || currentConnectId.length() == 0) {
            f2b.g("ExerciseIntensityCard", "no device connected!");
            return false;
        }
        if (Intrinsics.areEqual(currentConnectId, str)) {
            return true;
        }
        f2b.g("ExerciseIntensityCard", "current device is disconnected!");
        return false;
    }

    public static final void a0(Context context) {
        FragmentManager supportFragmentManager;
        f2b.o("ExerciseIntensityCard", "showEditDialog " + d);
        if (System.currentTimeMillis() - d < 1000) {
            d = System.currentTimeMillis();
            return;
        }
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = new COUIBottomSheetDialogFragment();
        cOUIBottomSheetDialogFragment.setIsShowInMaxHeight(false);
        cOUIBottomSheetDialogFragment.setMainPanelFragment(new EditExerciseIntensityFragment());
        FragmentActivity fragmentActivity = context instanceof FragmentActivity ? (FragmentActivity) context : null;
        if (fragmentActivity == null || (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) == null) {
            return;
        }
        cOUIBottomSheetDialogFragment.show(supportFragmentManager, (String) null);
    }

    public static final void b0(Context context, int i) throws Resources.NotFoundException {
        HealthAlertDialogBuilder healthAlertDialogBuilder = new HealthAlertDialogBuilder(context);
        healthAlertDialogBuilder.setTitle(R$string.sports_exercise_intensity_edit_unable);
        healthAlertDialogBuilder.setMessage(i);
        healthAlertDialogBuilder.setNegativeButton(com.heytap.health.health_base.R$string.health_base_got_it, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.a37
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                ExerciseIntensityCardKt.c0(dialogInterface, i2);
            }
        });
        healthAlertDialogBuilder.show();
    }

    public static final void c0(DialogInterface dialogInterface, int i) {
        dialogInterface.cancel();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void p(final MutableState<ExerciseIntensity> mutableState, final MutableState<Boolean> mutableState2, final ExerciseIntensityRecordState exerciseIntensityRecordState, Composer composer, final int i) {
        int i2;
        ExerciseIntensity value;
        Integer algoResult;
        Double value2;
        Composer composerStartRestartGroup = composer.startRestartGroup(2073584946);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(mutableState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(mutableState2) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changed(exerciseIntensityRecordState) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2073584946, i2, -1, "com.heytap.sports.record.details.cards.CardContent (ExerciseIntensityCard.kt:304)");
            }
            if (mutableState.getValue() == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.n37
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ExerciseIntensityCardKt.q(mutableState, mutableState2, exerciseIntensityRecordState, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            final Ref.DoubleRef doubleRef = new Ref.DoubleRef();
            ExerciseIntensity value3 = mutableState.getValue();
            double dDoubleValue = (value3 == null || (value2 = value3.getValue()) == null) ? 0.0d : value2.doubleValue() / 100.0d;
            doubleRef.element = dDoubleValue;
            if (dDoubleValue > 10.0d) {
                dDoubleValue = 10.0d;
            }
            doubleRef.element = dDoubleValue;
            final int iCoerceAtLeast = RangesKt.coerceAtLeast((int) dDoubleValue, 0);
            boolean z = doubleRef.element == AudioStats.AUDIO_AMPLITUDE_NONE && ((value = mutableState.getValue()) == null || (algoResult = value.getAlgoResult()) == null || algoResult.intValue() != 1);
            final String strStringResource = StringResources_androidKt.stringResource(z ? R$string.sports_exercise_intensity_lv_title_add : a.get(iCoerceAtLeast).intValue(), composerStartRestartGroup, 0);
            final long jM2085getBlack0d7_KjU = z ? Color.INSTANCE.m2085getBlack0d7_KjU() : c.invoke(Integer.valueOf(iCoerceAtLeast)).m2069unboximpl();
            final boolean z2 = z;
            final Integer numValueOf = exerciseIntensityRecordState.getIsGtMonth() ? Integer.valueOf(R$string.sports_exercise_intensity_edit_gt_month) : (exerciseIntensityRecordState.getIsThirdPartyTaycanRecord() || mutableState2.getValue().booleanValue()) ? null : Integer.valueOf(R$string.sports_exercise_intensity_edit_no_conn);
            SportCardComposeKt.X(ComposableLambdaKt.rememberComposableLambda(542490457, true, new Function3() { // from class: com.oplus.aiunit.vision.o37
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return ExerciseIntensityCardKt.r(exerciseIntensityRecordState, mutableState, numValueOf, z2, jM2085getBlack0d7_KjU, strStringResource, doubleRef, iCoerceAtLeast, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.b37
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ExerciseIntensityCardKt.A(mutableState, mutableState2, exerciseIntensityRecordState, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit q(MutableState mutableState, MutableState mutableState2, ExerciseIntensityRecordState exerciseIntensityRecordState, int i, Composer composer, int i2) {
        p(mutableState, mutableState2, exerciseIntensityRecordState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit r(ExerciseIntensityRecordState exerciseIntensityRecordState, MutableState mutableState, final Integer num, boolean z, long j, String str, Ref.DoubleRef doubleRef, int i, ColumnScope LayoutCardRoot, Composer composer, int i2) {
        Modifier.Companion companion;
        int i3;
        int i4;
        Modifier.Companion companion2;
        float f;
        SnapshotMutationPolicy snapshotMutationPolicy;
        String strH;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(LayoutCardRoot, "$this$LayoutCardRoot");
        if ((i2 & 17) == 16 && composer2.getSkipping()) {
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(542490457, i2, -1, "com.heytap.sports.record.details.cards.CardContent.<anonymous> (ExerciseIntensityCard.kt:321)");
            }
            final Context context = (Context) composer2.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            String recordId = exerciseIntensityRecordState.getRecordId();
            ExerciseIntensity exerciseIntensity = (ExerciseIntensity) mutableState.getValue();
            Long lValueOf = exerciseIntensity != null ? Long.valueOf(exerciseIntensity.getUpdateTimestamp()) : null;
            boolean zChanged = composer2.changed(exerciseIntensityRecordState) | composer2.changedInstance(context);
            Object objRememberedValue = composer2.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new ExerciseIntensityCardKt$CardContent$2$1$1(exerciseIntensityRecordState, context, null);
                composer2.updateRememberedValue(objRememberedValue);
            }
            EffectsKt.LaunchedEffect(recordId, lValueOf, (Function2) objRememberedValue, composer2, 0);
            composer2.startReplaceableGroup(733328855);
            Modifier.Companion companion3 = Modifier.INSTANCE;
            Alignment.Companion companion4 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion4.getTopStart(), false, composer2, 0);
            composer2.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion5.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion3);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion5.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion5.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion5.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
            composer2.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i5 = R$string.sports_exercise_intensity_card_title;
            Object objRememberedValue2 = composer2.rememberedValue();
            Composer.Companion companion6 = Composer.INSTANCE;
            if (objRememberedValue2 == companion6.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.c37
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ExerciseIntensityCardKt.y();
                    }
                };
                composer2.updateRememberedValue(objRememberedValue2);
            }
            SportCardComposeKt.h0(i5, (Function0) objRememberedValue2, composer2, 48, 0);
            if (num == null) {
                composer2.startReplaceGroup(-1709701266);
                Painter painterPainterResource = PainterResources_androidKt.painterResource(R$drawable.sports_exercise_intensity_editable, composer2, 0);
                Modifier modifierAlign = boxScopeInstance.align(companion3, companion4.getTopEnd());
                float f2 = 16;
                Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(modifierAlign, 0.0f, Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f2), 0.0f, 9, null);
                Object objRememberedValue3 = composer2.rememberedValue();
                if (objRememberedValue3 == companion6.getEmpty()) {
                    objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                    composer2.updateRememberedValue(objRememberedValue3);
                }
                MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue3;
                boolean zChangedInstance = composer2.changedInstance(context);
                Object objRememberedValue4 = composer2.rememberedValue();
                if (zChangedInstance || objRememberedValue4 == companion6.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.oplus.aiunit.vision.d37
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ExerciseIntensityCardKt.z(context);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue4);
                }
                companion = companion3;
                i3 = -1323940314;
                i4 = 48;
                ImageKt.Image(painterPainterResource, (String) null, ClickableKt.m234clickableO2vRcR0$default(modifierM558paddingqDBjuR0$default, mutableInteractionSource, null, false, null, null, (Function0) objRememberedValue4, 28, null), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer2, 48, 120);
            } else {
                companion = companion3;
                i3 = -1323940314;
                i4 = 48;
                composer2.startReplaceGroup(-1723871025);
            }
            composer2.endReplaceGroup();
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            float fM4370constructorimpl = Dp.m4370constructorimpl(10);
            float f3 = 16;
            float fM4370constructorimpl2 = Dp.m4370constructorimpl(f3);
            float fM4370constructorimpl3 = Dp.m4370constructorimpl(f3);
            Modifier.Companion companion7 = companion;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(companion7, fM4370constructorimpl2, fM4370constructorimpl, fM4370constructorimpl3, 0.0f, 8, null), 0.0f, 1, null);
            Object objRememberedValue5 = composer2.rememberedValue();
            if (objRememberedValue5 == companion6.getEmpty()) {
                objRememberedValue5 = InteractionSourceKt.MutableInteractionSource();
                composer2.updateRememberedValue(objRememberedValue5);
            }
            MutableInteractionSource mutableInteractionSource2 = (MutableInteractionSource) objRememberedValue5;
            boolean zChanged2 = composer2.changed(num) | composer2.changedInstance(context);
            Object objRememberedValue6 = composer2.rememberedValue();
            if (zChanged2 || objRememberedValue6 == companion6.getEmpty()) {
                objRememberedValue6 = new Function0() { // from class: com.oplus.aiunit.vision.e37
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ExerciseIntensityCardKt.s(num, context);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue6);
            }
            Modifier modifierM556paddingVpY3zN4$default = PaddingKt.m556paddingVpY3zN4$default(ClickableKt.m234clickableO2vRcR0$default(modifierFillMaxWidth$default, mutableInteractionSource2, null, false, null, null, (Function0) objRememberedValue6, 28, null), 0.0f, Dp.m4370constructorimpl(12), 1, null);
            Alignment.Vertical centerVertically = companion4.getCenterVertically();
            composer2.startReplaceableGroup(693286680);
            Arrangement arrangement = Arrangement.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically, composer2, i4);
            composer2.startReplaceableGroup(i3);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion5.getConstructor();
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy, companion5.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion5.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion5.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
            composer2.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, companion7, 140.0f, false, 2, null);
            Alignment.Vertical centerVertically2 = companion4.getCenterVertically();
            composer2.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically2, composer2, i4);
            composer2.startReplaceableGroup(i3);
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor3 = companion5.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierWeight$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRowMeasurePolicy2, companion5.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion5.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion5.getSetCompositeKeyHash();
            if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
            composer2.startReplaceableGroup(2058660585);
            if (z) {
                companion2 = companion7;
                f = 0.0f;
                composer2.startReplaceGroup(-911659055);
            } else {
                composer2.startReplaceGroup(-896068938);
                Modifier modifierM201backgroundbw27NRU = BackgroundKt.m201backgroundbw27NRU(SizeKt.m603size3ABfNKs(companion7, Dp.m4370constructorimpl(24)), j, RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl((float) 6.86d)));
                Alignment center = companion4.getCenter();
                composer2.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(center, false, composer2, 6);
                composer2.startReplaceableGroup(i3);
                int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor4 = companion5.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifierM201backgroundbw27NRU);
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
                Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyRememberBoxMeasurePolicy2, companion5.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap4, companion5.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = companion5.getSetCompositeKeyHash();
                if (composerM1583constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                    composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                    composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                }
                function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
                composer2.startReplaceableGroup(2058660585);
                double d2 = doubleRef.element;
                if (d2 < 1.0d) {
                    strH = "<" + c3d.h(1);
                } else {
                    strH = c3d.h((int) d2);
                }
                f = 0.0f;
                TextKt.m1514Text4IGK_g(strH, androidx.compose.foundation.layout.OffsetKt.m515offsetVpY3zN4$default(companion7, 0.0f, Dp.m4370constructorimpl((float) (-0.8d)), 1, null), Color.INSTANCE.m2096getWhite0d7_KjU(), TextUnitKt.getSp(18), (FontStyle) null, FontWeight.INSTANCE.getW500(), wyk.c(0, 1, null), 0L, (TextDecoration) null, TextAlign.m4255boximpl(TextAlign.INSTANCE.m4262getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 200064, 0, 130448);
                composer2 = composer;
                composer2.endReplaceableGroup();
                composer2.endNode();
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
                companion2 = companion7;
                BoxKt.Box(SizeKt.m608width3ABfNKs(companion2, Dp.m4370constructorimpl(6)), composer2, 6);
            }
            composer2.endReplaceGroup();
            Modifier.Companion companion8 = companion2;
            TextKt.m1514Text4IGK_g(str, RowScope.weight$default(rowScopeInstance, companion2, 96.0f, false, 2, null), ColorResources_androidKt.colorResource(R$color.sports_exercise_intensity_card_lv, composer2, 0), TextUnitKt.getSp(20), (FontStyle) null, FontWeight.INSTANCE.getW500(), wyk.c(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 199680, 0, 130960);
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            Object objRememberedValue7 = composer.rememberedValue();
            if (objRememberedValue7 == companion6.getEmpty()) {
                snapshotMutationPolicy = null;
                objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(f), null, 2, null);
                composer.updateRememberedValue(objRememberedValue7);
            } else {
                snapshotMutationPolicy = null;
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue7;
            Object objRememberedValue8 = composer.rememberedValue();
            if (objRememberedValue8 == companion6.getEmpty()) {
                objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(3.0f), snapshotMutationPolicy, 2, snapshotMutationPolicy);
                composer.updateRememberedValue(objRememberedValue8);
            }
            final MutableState mutableState3 = (MutableState) objRememberedValue8;
            final float f4 = 156.0f;
            Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(RowScope.weight$default(rowScopeInstance, companion8, 156.0f, false, 2, null), Dp.m4368boximpl(((Density) composer.consume(CompositionLocalsKt.getLocalDensity())).mo301toDpu2uoSUM(t(mutableState2))).m4384unboximpl());
            Object objRememberedValue9 = composer.rememberedValue();
            if (objRememberedValue9 == companion6.getEmpty()) {
                final float f5 = 20.0f;
                objRememberedValue9 = new Function1() { // from class: com.oplus.aiunit.vision.f37
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ExerciseIntensityCardKt.x(f4, f5, mutableState3, mutableState2, (IntSize) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue9);
            }
            Modifier modifierOnSizeChanged = OnRemeasuredModifierKt.onSizeChanged(modifierM589height3ABfNKs, (Function1) objRememberedValue9);
            Alignment centerStart = companion4.getCenterStart();
            composer.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy3 = BoxKt.rememberBoxMeasurePolicy(centerStart, false, composer, 6);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap5 = composer.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor5 = companion5.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf5 = LayoutKt.modifierMaterializerOf(modifierOnSizeChanged);
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor5);
            } else {
                composer.useNode();
            }
            Composer composerM1583constructorimpl5 = Updater.m1583constructorimpl(composer);
            Updater.m1590setimpl(composerM1583constructorimpl5, measurePolicyRememberBoxMeasurePolicy3, companion5.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl5, currentCompositionLocalMap5, companion5.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = companion5.getSetCompositeKeyHash();
            if (composerM1583constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                composerM1583constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                composerM1583constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
            }
            function3ModifierMaterializerOf5.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            float f6 = 3;
            B(v(mutableState3) * 13.5f, j, CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(v(mutableState3) * 54.0f), Float.valueOf(v(mutableState3) * 40.0f), Float.valueOf(v(mutableState3) * 26.0f), Float.valueOf(v(mutableState3) * 26.0f)}), t(mutableState2), v(mutableState3) * 7.0f, v(mutableState3) * 1.05f, v(mutableState3) * f6, 0.9f * v(mutableState3), f6 * v(mutableState3), z, i, null, null, composer, 0, 0, 6144);
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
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

    public static final Unit s(Integer num, Context context) throws Resources.NotFoundException {
        if (num != null) {
            b0(context, num.intValue());
        } else {
            a0(context);
        }
        return Unit.INSTANCE;
    }

    public static final float t(MutableState<Float> mutableState) {
        return mutableState.getValue().floatValue();
    }

    public static final void u(MutableState<Float> mutableState, float f) {
        mutableState.setValue(Float.valueOf(f));
    }

    public static final float v(MutableState<Float> mutableState) {
        return mutableState.getValue().floatValue();
    }

    public static final void w(MutableState<Float> mutableState, float f) {
        mutableState.setValue(Float.valueOf(f));
    }

    public static final Unit x(float f, float f2, MutableState mutableState, MutableState mutableState2, IntSize intSize) {
        if (IntSize.m4540getWidthimpl(intSize.getPackedValue()) == 0) {
            return Unit.INSTANCE;
        }
        w(mutableState, IntSize.m4540getWidthimpl(intSize.getPackedValue()) / f);
        u(mutableState2, f2 * v(mutableState));
        return Unit.INSTANCE;
    }

    public static final Unit y() {
        v1 v1Var = v1.a;
        RecordDetailsInstructionActivity.Companion companion = RecordDetailsInstructionActivity.INSTANCE;
        v1Var.a("/sports/RecordDetailInstructionActivity", MapsKt.mutableMapOf(TuplesKt.to("type", "exercise_intensity")));
        return Unit.INSTANCE;
    }

    public static final Unit z(Context context) {
        a0(context);
        return Unit.INSTANCE;
    }
}
