package com.heytap.sports.recommend.ui;

import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Typeface;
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
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.RotateKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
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
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.extractor.WavUtil;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.ui.R$color;
import com.heytap.sports.recommend.R$drawable;
import com.heytap.sports.recommend.R$plurals;
import com.heytap.sports.recommend.R$string;
import com.heytap.sports.recommend.bean.BaseCellId;
import com.heytap.sports.recommend.bean.BloodPressureStage;
import com.heytap.sports.recommend.bean.CompositeCell;
import com.heytap.sports.recommend.bean.HealthCell;
import com.heytap.sports.recommend.bean.HealthSingleCell;
import com.heytap.sports.recommend.bean.HrvCell;
import com.heytap.sports.recommend.bean.MENSTRUAL_STATUS;
import com.heytap.sports.recommend.bean.MenstrualStatusV2;
import com.heytap.sports.recommend.bean.NormalStatus;
import com.heytap.sports.recommend.bean.SleepCell;
import com.heytap.sports.recommend.ui.DataDetailPanelKt;
import com.heytap.wearable.support.watchface.common.utils.SysFontMode;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.MultiProgressBarBean;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.cuf;
import com.oplus.aiunit.vision.d3d;
import com.oplus.aiunit.vision.ip4;
import com.oplus.aiunit.vision.iq3;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.v15;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;
import kotlin.Metadata;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u0019\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u0019\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\u0010\u0010\u000e\u001a\u0019\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\u0012\u0010\u000e\u001a\u0019\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\u0014\u0010\u000e\u001a#\u0010\u0018\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0017\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0017\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001e\u0010\u001d\u001a/\u0010$\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u00162\b\b\u0002\u0010!\u001a\u00020 2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00040\"H\u0003¢\u0006\u0004\b$\u0010%\u001a\u0017\u0010&\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b&\u0010\u001d\u001a\u0017\u0010'\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b'\u0010\u001d¨\u0006*²\u0006\u000e\u0010)\u001a\u00020(8\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroid/content/Context;", "context", "Lcom/heytap/sports/recommend/ui/RecommendDataPanelFragment;", "panelFragment", "", "s0", "(Landroid/content/Context;Lcom/heytap/sports/recommend/ui/RecommendDataPanelFragment;)V", "Lcom/heytap/sports/recommend/bean/MenstrualStatusV2;", "menstrualStatus", ExifInterface.LONGITUDE_WEST, "(Lcom/heytap/sports/recommend/bean/MenstrualStatusV2;Landroidx/compose/runtime/Composer;I)V", "Lcom/heytap/sports/recommend/bean/HealthCell;", "sleepData", "h0", "(Lcom/heytap/sports/recommend/bean/HealthCell;Landroidx/compose/runtime/Composer;I)V", "hrvData", "e0", "motionData", "k0", "pressData", "b0", "basicData", "", "healthVersion", ExifInterface.LONGITUDE_EAST, "(Lcom/heytap/sports/recommend/bean/HealthCell;ILandroidx/compose/runtime/Composer;II)V", "Lcom/heytap/sports/recommend/bean/HealthSingleCell;", "data", ExifInterface.GPS_DIRECTION_TRUE, "(Lcom/heytap/sports/recommend/bean/HealthSingleCell;Landroidx/compose/runtime/Composer;I)V", "n0", "titleId", "", "clickable", "Lkotlin/Function0;", "onClick", "B", "(IZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "P", "Y", "", DBTableConstants.DBFamilyMemberInfoTable.SEX, "recommend_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDataDetailPanel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataDetailPanel.kt\ncom/heytap/sports/recommend/ui/DataDetailPanelKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 11 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,814:1\n154#2:815\n154#2:851\n154#2:857\n154#2:929\n154#2:935\n154#2:942\n154#2:949\n154#2:1020\n154#2:1026\n154#2:1033\n154#2:1034\n154#2:1040\n154#2:1111\n154#2:1117\n154#2:1124\n154#2:1130\n154#2:1202\n154#2:1208\n154#2:1251\n154#2:1282\n154#2:1349\n154#2:1350\n164#2:1392\n154#2:1393\n154#2:1394\n154#2:1430\n154#2:1441\n154#2:1442\n164#2:1484\n154#2:1485\n154#2:1486\n154#2:1558\n154#2:1599\n154#2:1600\n154#2:1606\n154#2:1649\n154#2:1665\n154#2:1666\n154#2:1714\n154#2:1720\n154#2:1721\n164#2:1763\n154#2:1764\n154#2:1765\n154#2:1837\n154#2:1843\n154#2:1850\n154#2:1861\n154#2:1862\n164#2:1904\n154#2:1905\n154#2:1906\n154#2:1952\n74#3,6:816\n80#3:850\n84#3:856\n74#3,6:858\n80#3:892\n84#3:947\n74#3,6:950\n80#3:984\n84#3:1039\n74#3,6:1041\n80#3:1075\n84#3:1129\n74#3,6:1131\n80#3:1165\n84#3:1261\n74#3,6:1283\n80#3:1317\n84#3:1348\n74#3,6:1351\n80#3:1385\n74#3,6:1395\n80#3:1429\n84#3:1435\n84#3:1440\n74#3,6:1443\n80#3:1477\n74#3,6:1487\n80#3:1521\n84#3:1659\n84#3:1664\n74#3,6:1722\n80#3:1756\n74#3,6:1766\n80#3:1800\n84#3:1855\n84#3:1860\n74#3,6:1863\n80#3:1897\n74#3,6:1907\n80#3:1941\n84#3:1946\n84#3:1951\n78#4,11:822\n91#4:855\n78#4,11:864\n78#4,11:900\n91#4:933\n91#4:946\n78#4,11:956\n78#4,11:991\n91#4:1024\n91#4:1038\n78#4,11:1047\n78#4,11:1082\n91#4:1115\n91#4:1128\n78#4,11:1137\n78#4,11:1173\n91#4:1206\n78#4,11:1222\n91#4:1255\n91#4:1260\n78#4,11:1289\n91#4:1347\n78#4,11:1357\n78#4,11:1401\n91#4:1434\n91#4:1439\n78#4,11:1449\n78#4,11:1493\n78#4,11:1529\n91#4:1562\n78#4,11:1570\n91#4:1604\n78#4,11:1620\n91#4:1653\n91#4:1658\n91#4:1663\n78#4,11:1685\n91#4:1718\n78#4,11:1728\n78#4,11:1772\n78#4,11:1808\n91#4:1841\n91#4:1854\n91#4:1859\n78#4,11:1869\n78#4,11:1913\n91#4:1945\n91#4:1950\n456#5,8:833\n464#5,3:847\n467#5,3:852\n456#5,8:875\n464#5,3:889\n456#5,8:911\n464#5,3:925\n467#5,3:930\n467#5,3:943\n456#5,8:967\n464#5,3:981\n456#5,8:1002\n464#5,3:1016\n467#5,3:1021\n467#5,3:1035\n456#5,8:1058\n464#5,3:1072\n456#5,8:1093\n464#5,3:1107\n467#5,3:1112\n467#5,3:1125\n456#5,8:1148\n464#5,3:1162\n456#5,8:1184\n464#5,3:1198\n467#5,3:1203\n456#5,8:1233\n464#5,3:1247\n467#5,3:1252\n467#5,3:1257\n456#5,8:1300\n464#5,3:1314\n467#5,3:1344\n456#5,8:1368\n464#5,3:1382\n456#5,8:1412\n464#5,3:1426\n467#5,3:1431\n467#5,3:1436\n456#5,8:1460\n464#5,3:1474\n456#5,8:1504\n464#5,3:1518\n456#5,8:1540\n464#5,3:1554\n467#5,3:1559\n456#5,8:1581\n464#5,3:1595\n467#5,3:1601\n456#5,8:1631\n464#5,3:1645\n467#5,3:1650\n467#5,3:1655\n467#5,3:1660\n456#5,8:1696\n464#5,3:1710\n467#5,3:1715\n456#5,8:1739\n464#5,3:1753\n456#5,8:1783\n464#5,3:1797\n456#5,8:1819\n464#5,3:1833\n467#5,3:1838\n467#5,3:1851\n467#5,3:1856\n456#5,8:1880\n464#5,3:1894\n456#5,8:1924\n464#5,3:1938\n467#5,3:1942\n467#5,3:1947\n3737#6,6:841\n3737#6,6:883\n3737#6,6:919\n3737#6,6:975\n3737#6,6:1010\n3737#6,6:1066\n3737#6,6:1101\n3737#6,6:1156\n3737#6,6:1192\n3737#6,6:1241\n3737#6,6:1308\n3737#6,6:1376\n3737#6,6:1420\n3737#6,6:1468\n3737#6,6:1512\n3737#6,6:1548\n3737#6,6:1589\n3737#6,6:1639\n3737#6,6:1704\n3737#6,6:1747\n3737#6,6:1791\n3737#6,6:1827\n3737#6,6:1888\n3737#6,6:1932\n86#7,7:893\n93#7:928\n97#7:934\n87#7,6:985\n93#7:1019\n97#7:1025\n87#7,6:1076\n93#7:1110\n97#7:1116\n86#7,7:1166\n93#7:1201\n97#7:1207\n86#7,7:1522\n93#7:1557\n97#7:1563\n87#7,6:1564\n93#7:1598\n97#7:1605\n87#7,6:1679\n93#7:1713\n97#7:1719\n86#7,7:1801\n93#7:1836\n97#7:1842\n1225#8,6:936\n1225#8,6:1027\n1225#8,6:1118\n1225#8,6:1209\n1225#8,6:1264\n1225#8,6:1270\n1225#8,6:1276\n1225#8,6:1324\n1225#8,6:1330\n1225#8,6:1337\n1225#8,6:1386\n1225#8,6:1478\n1225#8,6:1607\n1225#8,6:1667\n1225#8,6:1673\n1225#8,6:1757\n1225#8,6:1844\n1225#8,6:1898\n1#9:948\n67#10,7:1215\n74#10:1250\n78#10:1256\n67#10,7:1613\n74#10:1648\n78#10:1654\n1011#11,2:1262\n774#11:1318\n865#11,2:1319\n774#11:1321\n865#11,2:1322\n1869#11:1336\n1870#11:1343\n1869#11,2:1953\n81#12:1955\n107#12,2:1956\n*S KotlinDebug\n*F\n+ 1 DataDetailPanel.kt\ncom/heytap/sports/recommend/ui/DataDetailPanelKt\n*L\n105#1:815\n112#1:851\n129#1:857\n143#1:929\n150#1:935\n165#1:942\n190#1:949\n207#1:1020\n215#1:1026\n236#1:1033\n242#1:1034\n262#1:1040\n279#1:1111\n287#1:1117\n302#1:1124\n320#1:1130\n335#1:1202\n343#1:1208\n361#1:1251\n425#1:1282\n502#1:1349\n503#1:1350\n507#1:1392\n509#1:1393\n512#1:1394\n532#1:1430\n552#1:1441\n553#1:1442\n561#1:1484\n563#1:1485\n566#1:1486\n581#1:1558\n611#1:1599\n619#1:1600\n628#1:1606\n653#1:1649\n671#1:1665\n672#1:1666\n696#1:1714\n713#1:1720\n714#1:1721\n720#1:1763\n722#1:1764\n725#1:1765\n739#1:1837\n748#1:1843\n764#1:1850\n791#1:1861\n792#1:1862\n800#1:1904\n802#1:1905\n805#1:1906\n404#1:1952\n105#1:816,6\n105#1:850\n105#1:856\n129#1:858,6\n129#1:892\n129#1:947\n190#1:950,6\n190#1:984\n190#1:1039\n262#1:1041,6\n262#1:1075\n262#1:1129\n320#1:1131,6\n320#1:1165\n320#1:1261\n425#1:1283,6\n425#1:1317\n425#1:1348\n500#1:1351,6\n500#1:1385\n512#1:1395,6\n512#1:1429\n512#1:1435\n500#1:1440\n550#1:1443,6\n550#1:1477\n566#1:1487,6\n566#1:1521\n566#1:1659\n550#1:1664\n711#1:1722,6\n711#1:1756\n725#1:1766,6\n725#1:1800\n725#1:1855\n711#1:1860\n789#1:1863,6\n789#1:1897\n805#1:1907,6\n805#1:1941\n805#1:1946\n789#1:1951\n105#1:822,11\n105#1:855\n129#1:864,11\n131#1:900,11\n131#1:933\n129#1:946\n190#1:956,11\n193#1:991,11\n193#1:1024\n190#1:1038\n262#1:1047,11\n265#1:1082,11\n265#1:1115\n262#1:1128\n320#1:1137,11\n323#1:1173,11\n323#1:1206\n359#1:1222,11\n359#1:1255\n320#1:1260\n425#1:1289,11\n425#1:1347\n500#1:1357,11\n512#1:1401,11\n512#1:1434\n500#1:1439\n550#1:1449,11\n566#1:1493,11\n569#1:1529,11\n569#1:1562\n602#1:1570,11\n602#1:1604\n651#1:1620,11\n651#1:1653\n566#1:1658\n550#1:1663\n669#1:1685,11\n669#1:1718\n711#1:1728,11\n725#1:1772,11\n727#1:1808,11\n727#1:1841\n725#1:1854\n711#1:1859\n789#1:1869,11\n805#1:1913,11\n805#1:1945\n789#1:1950\n105#1:833,8\n105#1:847,3\n105#1:852,3\n129#1:875,8\n129#1:889,3\n131#1:911,8\n131#1:925,3\n131#1:930,3\n129#1:943,3\n190#1:967,8\n190#1:981,3\n193#1:1002,8\n193#1:1016,3\n193#1:1021,3\n190#1:1035,3\n262#1:1058,8\n262#1:1072,3\n265#1:1093,8\n265#1:1107,3\n265#1:1112,3\n262#1:1125,3\n320#1:1148,8\n320#1:1162,3\n323#1:1184,8\n323#1:1198,3\n323#1:1203,3\n359#1:1233,8\n359#1:1247,3\n359#1:1252,3\n320#1:1257,3\n425#1:1300,8\n425#1:1314,3\n425#1:1344,3\n500#1:1368,8\n500#1:1382,3\n512#1:1412,8\n512#1:1426,3\n512#1:1431,3\n500#1:1436,3\n550#1:1460,8\n550#1:1474,3\n566#1:1504,8\n566#1:1518,3\n569#1:1540,8\n569#1:1554,3\n569#1:1559,3\n602#1:1581,8\n602#1:1595,3\n602#1:1601,3\n651#1:1631,8\n651#1:1645,3\n651#1:1650,3\n566#1:1655,3\n550#1:1660,3\n669#1:1696,8\n669#1:1710,3\n669#1:1715,3\n711#1:1739,8\n711#1:1753,3\n725#1:1783,8\n725#1:1797,3\n727#1:1819,8\n727#1:1833,3\n727#1:1838,3\n725#1:1851,3\n711#1:1856,3\n789#1:1880,8\n789#1:1894,3\n805#1:1924,8\n805#1:1938,3\n805#1:1942,3\n789#1:1947,3\n105#1:841,6\n129#1:883,6\n131#1:919,6\n190#1:975,6\n193#1:1010,6\n262#1:1066,6\n265#1:1101,6\n320#1:1156,6\n323#1:1192,6\n359#1:1241,6\n425#1:1308,6\n500#1:1376,6\n512#1:1420,6\n550#1:1468,6\n566#1:1512,6\n569#1:1548,6\n602#1:1589,6\n651#1:1639,6\n669#1:1704,6\n711#1:1747,6\n725#1:1791,6\n727#1:1827,6\n789#1:1888,6\n805#1:1932,6\n131#1:893,7\n131#1:928\n131#1:934\n193#1:985,6\n193#1:1019\n193#1:1025\n265#1:1076,6\n265#1:1110\n265#1:1116\n323#1:1166,7\n323#1:1201\n323#1:1207\n569#1:1522,7\n569#1:1557\n569#1:1563\n602#1:1564,6\n602#1:1598\n602#1:1605\n669#1:1679,6\n669#1:1713\n669#1:1719\n727#1:1801,7\n727#1:1836\n727#1:1842\n163#1:936,6\n234#1:1027,6\n300#1:1118,6\n358#1:1209,6\n386#1:1264,6\n389#1:1270,6\n396#1:1276,6\n455#1:1324,6\n456#1:1330,6\n479#1:1337,6\n504#1:1386,6\n554#1:1478,6\n650#1:1607,6\n677#1:1667,6\n678#1:1673,6\n715#1:1757,6\n762#1:1844,6\n793#1:1898,6\n359#1:1215,7\n359#1:1250\n359#1:1256\n651#1:1613,7\n651#1:1648\n651#1:1654\n379#1:1262,2\n426#1:1318\n426#1:1319,2\n427#1:1321\n427#1:1322,2\n477#1:1336\n477#1:1343\n414#1:1953,2\n455#1:1955\n455#1:1956,2\n*E\n"})
/* loaded from: classes7.dex */
public final class DataDetailPanelKt {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 DataDetailPanel.kt\ncom/heytap/sports/recommend/ui/DataDetailPanelKt\n*L\n1#1,328:1\n379#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        public final /* synthetic */ List i;

        public a(List list) {
            this.i = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Integer.valueOf(this.i.indexOf(((HealthSingleCell) t).getHealthId())), Integer.valueOf(this.i.indexOf(((HealthSingleCell) t2).getHealthId())));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BaseCellId.values().length];
            try {
                iArr[BaseCellId.BLOOD_PRESSURE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BaseCellId.OXYGEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BaseCellId.WRIST_TEMP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[BaseCellId.MENSTRUAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void B(final int i, boolean z, final Function0<Unit> function0, Composer composer, final int i2, final int i3) {
        int i4;
        boolean z2;
        Object objRememberedValue;
        Composer.Companion companion;
        boolean z3;
        Object objRememberedValue2;
        boolean z4;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        final boolean z5;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1001857716);
        if ((i2 & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i5 = i3 & 2;
        if (i5 == 0) {
            if ((i2 & 48) == 0) {
                z2 = z;
                i4 |= composerStartRestartGroup.changed(z2) ? 32 : 16;
            }
            if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                i4 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
            }
            if ((i4 & 147) == 146 || !composerStartRestartGroup.getSkipping()) {
                boolean z6 = i5 == 0 ? true : z2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1001857716, i4, -1, "com.heytap.sports.recommend.ui.BaseDataTitle (DataDetailPanel.kt:667)");
                }
                Modifier.Companion companion2 = Modifier.INSTANCE;
                float f = 16;
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(SizeKt.m589height3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion2, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(8), Dp.m4370constructorimpl(f), 0.0f, 8, null), Dp.m4370constructorimpl(52)), 0.0f, 1, null);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                companion = Composer.INSTANCE;
                if (objRememberedValue == companion.getEmpty()) {
                    objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue;
                z3 = (i4 & 896) == 256;
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!z3 || objRememberedValue2 == companion.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.vw4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DataDetailPanelKt.C(function0);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                Modifier modifierM234clickableO2vRcR0$default = ClickableKt.m234clickableO2vRcR0$default(modifierFillMaxWidth$default, mutableInteractionSource, null, z6, null, null, (Function0) objRememberedValue2, 24, null);
                z4 = z6;
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                composerStartRestartGroup.startReplaceableGroup(693286680);
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor = companion3.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM234clickableO2vRcR0$default);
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
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion3.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion3.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                Modifier modifierWeight$default = RowScope.weight$default(RowScopeInstance.INSTANCE, companion2, 1.0f, false, 2, null);
                String strStringResource = StringResources_androidKt.stringResource(i, composerStartRestartGroup, i4 & 14);
                long sp = TextUnitKt.getSp(16);
                FontWeight fontWeight = new FontWeight(500);
                Typeface typefaceCreate = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
                Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
                TextKt.m1514Text4IGK_g(strStringResource, modifierWeight$default, ColorResources_androidKt.colorResource(R$color.lib_ui_black, composerStartRestartGroup, 0), sp, (FontStyle) null, fontWeight, AndroidTypeface_androidKt.FontFamily(typefaceCreate), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 130960);
                composerStartRestartGroup = composerStartRestartGroup;
                if (z4) {
                    composerStartRestartGroup.startReplaceGroup(297059090);
                } else {
                    composerStartRestartGroup.startReplaceGroup(323608420);
                    ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.recommend_ic_expand, composerStartRestartGroup, 0), (String) null, RotateKt.rotate(SizeKt.m603size3ABfNKs(companion2, Dp.m4370constructorimpl(24)), -90.0f), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z5 = z4;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                z5 = z2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.gx4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return DataDetailPanelKt.D(i, z5, function0, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i4 |= 48;
        z2 = z;
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
        }
        if ((i4 & 147) == 146) {
            if (i5 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            Modifier.Companion companion22 = Modifier.INSTANCE;
            float f2 = 16;
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(SizeKt.m589height3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion22, Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(8), Dp.m4370constructorimpl(f2), 0.0f, 8, null), Dp.m4370constructorimpl(52)), 0.0f, 1, null);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
            }
            MutableInteractionSource mutableInteractionSource2 = (MutableInteractionSource) objRememberedValue;
            if ((i4 & 896) == 256) {
            }
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (!z3) {
                objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.vw4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DataDetailPanelKt.C(function0);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                Modifier modifierM234clickableO2vRcR0$default2 = ClickableKt.m234clickableO2vRcR0$default(modifierFillMaxWidth$default2, mutableInteractionSource2, null, z6, null, null, (Function0) objRememberedValue2, 24, null);
                z4 = z6;
                Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                composerStartRestartGroup.startReplaceableGroup(693286680);
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composerStartRestartGroup, 48);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion32 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor2 = companion32.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM234clickableO2vRcR0$default2);
                if (composerStartRestartGroup.getApplier() == null) {
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                }
                composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy2, companion32.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap2, companion32.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion32.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl.getInserting()) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    Modifier modifierWeight$default2 = RowScope.weight$default(RowScopeInstance.INSTANCE, companion22, 1.0f, false, 2, null);
                    String strStringResource2 = StringResources_androidKt.stringResource(i, composerStartRestartGroup, i4 & 14);
                    long sp2 = TextUnitKt.getSp(16);
                    FontWeight fontWeight2 = new FontWeight(500);
                    Typeface typefaceCreate2 = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
                    Intrinsics.checkNotNullExpressionValue(typefaceCreate2, "create(...)");
                    TextKt.m1514Text4IGK_g(strStringResource2, modifierWeight$default2, ColorResources_androidKt.colorResource(R$color.lib_ui_black, composerStartRestartGroup, 0), sp2, (FontStyle) null, fontWeight2, AndroidTypeface_androidKt.FontFamily(typefaceCreate2), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 130960);
                    composerStartRestartGroup = composerStartRestartGroup;
                    if (z4) {
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    z5 = z4;
                }
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final Unit C(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit D(int i, boolean z, Function0 function0, int i2, int i3, Composer composer, int i4) {
        B(i, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x022b  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void E(@Nullable final HealthCell healthCell, int i, @Nullable Composer composer, final int i2, final int i3) {
        final int i4;
        List mutableList;
        boolean z;
        Object objRememberedValue;
        Composer.Companion companion;
        boolean zK2;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        ArrayList arrayList;
        int i5;
        ArrayList arrayList2;
        Object objRememberedValue2;
        Composer.Companion companion2;
        MutableState mutableState;
        boolean zChanged;
        Object objRememberedValue3;
        int i6;
        String strPluralStringResource;
        CompositeCell cData;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1431865563);
        int i7 = (i2 & 6) == 0 ? (composerStartRestartGroup.changedInstance(healthCell) ? 4 : 2) | i2 : i2;
        int i8 = i3 & 2;
        if (i8 == 0) {
            if ((i2 & 48) == 0) {
                i4 = i;
                i7 |= composerStartRestartGroup.changed(i4) ? 32 : 16;
            }
            if ((i7 & 19) == 18 || !composerStartRestartGroup.getSkipping()) {
                if (i8 != 0) {
                    i4 = 0;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1431865563, i7, -1, "com.heytap.sports.recommend.ui.BasicSignsDetailContent (DataDetailPanel.kt:374)");
                }
                if (healthCell != null || (cData = healthCell.getCData()) == null || (listEmptyList = cData.getData()) == null) {
                    List<HealthSingleCell> listEmptyList = CollectionsKt.emptyList();
                }
                mutableList = CollectionsKt.toMutableList((Collection) listEmptyList);
                List listListOf = CollectionsKt.listOf((Object[]) new BaseCellId[]{BaseCellId.BLOOD_PRESSURE, BaseCellId.OXYGEN, BaseCellId.WRIST_TEMP, BaseCellId.MENSTRUAL});
                if (mutableList.size() > 1) {
                    CollectionsKt.sortWith(mutableList, new a(listListOf));
                }
                ip4 ip4Var = lo4.managerApi;
                z = i4 != 1 || i4 >= 3 || cuf.a(ip4Var.h()).y4();
                if (z) {
                    composerStartRestartGroup.startReplaceGroup(894997981);
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1633248657);
                    Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = new Function1() { // from class: com.oplus.aiunit.vision.ox4
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Boolean.valueOf(DataDetailPanelKt.H((HealthSingleCell) obj));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    CollectionsKt.removeAll(mutableList, (Function1) objRememberedValue4);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1633245356);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                companion = Composer.INSTANCE;
                if (objRememberedValue == companion.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.px4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(DataDetailPanelKt.I((HealthSingleCell) obj));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                CollectionsKt.removeAll(mutableList, (Function1) objRememberedValue);
                composerStartRestartGroup.endReplaceGroup();
                zK2 = cuf.a(ip4Var.h()).k2();
                if (zK2) {
                    composerStartRestartGroup.startReplaceGroup(-1633235824);
                    Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == companion.getEmpty()) {
                        objRememberedValue5 = new Function1() { // from class: com.oplus.aiunit.vision.qx4
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Boolean.valueOf(DataDetailPanelKt.J((HealthSingleCell) obj));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    CollectionsKt.removeAll(mutableList, (Function1) objRememberedValue5);
                } else {
                    composerStartRestartGroup.startReplaceGroup(894997981);
                }
                composerStartRestartGroup.endReplaceGroup();
                float f = 16;
                Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m4370constructorimpl(f), 0.0f, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f), 2, null);
                composerStartRestartGroup.startReplaceableGroup(-483455358);
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor = companion3.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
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
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion3.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                List<HealthSingleCell> list = mutableList;
                arrayList = new ArrayList();
                for (Object obj : list) {
                    if (((HealthSingleCell) obj).isNor() == NormalStatus.LEVEL_ABNORMAL) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : list) {
                    if (((HealthSingleCell) obj2).isNor() == NormalStatus.LEVEL_NORMAL) {
                        arrayList3.add(obj2);
                    }
                }
                if (arrayList.isEmpty()) {
                    composerStartRestartGroup.startReplaceGroup(1853242787);
                    if (arrayList.size() == 1 && ((HealthSingleCell) arrayList.get(0)).getHealthId() == BaseCellId.BLOOD_PRESSURE) {
                        composerStartRestartGroup.startReplaceGroup(1853335384);
                        strPluralStringResource = StringResources_androidKt.stringResource(R$string.recommend_base_signs_one_notice, composerStartRestartGroup, 0);
                        composerStartRestartGroup.endReplaceGroup();
                        i6 = 0;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1853464437);
                        i6 = 0;
                        strPluralStringResource = StringResources_androidKt.pluralStringResource(R$plurals.recommend_base_signs_risk_count, arrayList.size(), new Object[]{Integer.valueOf(arrayList.size())}, composerStartRestartGroup, 0);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    G(strPluralStringResource, composerStartRestartGroup, i6);
                    composerStartRestartGroup.endReplaceGroup();
                    i5 = 0;
                } else if (arrayList3.isEmpty()) {
                    i5 = 0;
                    composerStartRestartGroup.startReplaceGroup(1853895864);
                    G(StringResources_androidKt.stringResource(R$string.recommend_common_no_data, composerStartRestartGroup, 0), composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(1853698704);
                    i5 = 0;
                    G(StringResources_androidKt.pluralStringResource(R$plurals.recommend_base_signs_normal_count, arrayList3.size(), new Object[]{Integer.valueOf(arrayList3.size())}, composerStartRestartGroup, 0), composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                }
                F(CollectionsKt.plus((Collection) arrayList, (Iterable) arrayList3), composerStartRestartGroup, i5);
                arrayList2 = new ArrayList();
                arrayList2.add(new HealthSingleCell(BaseCellId.OXYGEN, null, null, 0, null, 30, null));
                if (zK2) {
                    arrayList2.add(new HealthSingleCell(BaseCellId.WRIST_TEMP, null, null, 0, null, 30, null));
                }
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                companion2 = Composer.INSTANCE;
                if (objRememberedValue2 == companion2.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("M", null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState = (MutableState) objRememberedValue2;
                Boolean boolValueOf = Boolean.valueOf(z);
                zChanged = composerStartRestartGroup.changed(z);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChanged || objRememberedValue3 == companion2.getEmpty()) {
                    objRememberedValue3 = new DataDetailPanelKt$BasicSignsDetailContent$5$1$1(z, mutableState, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue3, composerStartRestartGroup, 0);
                if (!z && Intrinsics.areEqual(K(mutableState), UserInfo.SEX_FEMALE)) {
                    arrayList2.add(new HealthSingleCell(BaseCellId.MENSTRUAL, null, null, 0, null, 30, null));
                }
                composerStartRestartGroup.startReplaceGroup(1860967016);
                for (final HealthSingleCell healthSingleCell : list) {
                    if (healthSingleCell.isNor() == NormalStatus.LEVEL_ABNORMAL || healthSingleCell.isNor() == NormalStatus.LEVEL_NORMAL) {
                        composerStartRestartGroup.startReplaceGroup(652444386);
                        boolean zChangedInstance = composerStartRestartGroup.changedInstance(healthSingleCell);
                        Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                        if (zChangedInstance || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            final Function1 function1 = new Function1() { // from class: com.oplus.aiunit.vision.rx4
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj3) {
                                    return Boolean.valueOf(DataDetailPanelKt.M(healthSingleCell, (HealthSingleCell) obj3));
                                }
                            };
                            objRememberedValue6 = new Predicate() { // from class: com.oplus.aiunit.vision.sx4
                                @Override // java.util.function.Predicate
                                public final boolean test(Object obj3) {
                                    return DataDetailPanelKt.N(function1, obj3);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                        }
                        arrayList2.removeIf((Predicate) objRememberedValue6);
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1266938088);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                }
                composerStartRestartGroup.endReplaceGroup();
                if (arrayList2.isEmpty()) {
                    composerStartRestartGroup.startReplaceGroup(1855723748);
                    F(arrayList2, composerStartRestartGroup, 0);
                } else {
                    composerStartRestartGroup.startReplaceGroup(1837639123);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.tx4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        return DataDetailPanelKt.O(healthCell, i4, i2, i3, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                });
                return;
            }
            return;
        }
        i7 |= 48;
        i4 = i;
        if ((i7 & 19) == 18) {
            if (i8 != 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            if (healthCell != null) {
                List<HealthSingleCell> listEmptyList2 = CollectionsKt.emptyList();
                mutableList = CollectionsKt.toMutableList((Collection) listEmptyList2);
                List listListOf2 = CollectionsKt.listOf((Object[]) new BaseCellId[]{BaseCellId.BLOOD_PRESSURE, BaseCellId.OXYGEN, BaseCellId.WRIST_TEMP, BaseCellId.MENSTRUAL});
                if (mutableList.size() > 1) {
                }
                ip4 ip4Var2 = lo4.managerApi;
                if (i4 != 1) {
                    if (z) {
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1633245356);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    companion = Composer.INSTANCE;
                    if (objRememberedValue == companion.getEmpty()) {
                    }
                    CollectionsKt.removeAll(mutableList, (Function1) objRememberedValue);
                    composerStartRestartGroup.endReplaceGroup();
                    zK2 = cuf.a(ip4Var2.h()).k2();
                    if (zK2) {
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    float f2 = 16;
                    Modifier modifierM558paddingqDBjuR0$default2 = PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m4370constructorimpl(f2), 0.0f, Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f2), 2, null);
                    composerStartRestartGroup.startReplaceableGroup(-483455358);
                    MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    ComposeUiNode.Companion companion32 = ComposeUiNode.INSTANCE;
                    Function0<ComposeUiNode> constructor2 = companion32.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default2);
                    if (composerStartRestartGroup.getApplier() == null) {
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                    }
                    composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                    Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy2, companion32.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap2, companion32.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = companion32.getSetCompositeKeyHash();
                    if (!composerM1583constructorimpl.getInserting()) {
                        composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(2058660585);
                        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                        List<HealthSingleCell> list2 = mutableList;
                        arrayList = new ArrayList();
                        while (r8.hasNext()) {
                        }
                        ArrayList arrayList32 = new ArrayList();
                        while (r10.hasNext()) {
                        }
                        if (arrayList.isEmpty()) {
                        }
                        F(CollectionsKt.plus((Collection) arrayList, (Iterable) arrayList32), composerStartRestartGroup, i5);
                        arrayList2 = new ArrayList();
                        arrayList2.add(new HealthSingleCell(BaseCellId.OXYGEN, null, null, 0, null, 30, null));
                        if (zK2) {
                        }
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        companion2 = Composer.INSTANCE;
                        if (objRememberedValue2 == companion2.getEmpty()) {
                        }
                        mutableState = (MutableState) objRememberedValue2;
                        Boolean boolValueOf2 = Boolean.valueOf(z);
                        zChanged = composerStartRestartGroup.changed(z);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue3 = new DataDetailPanelKt$BasicSignsDetailContent$5$1$1(z, mutableState, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            EffectsKt.LaunchedEffect(boolValueOf2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue3, composerStartRestartGroup, 0);
                            if (!z) {
                                arrayList2.add(new HealthSingleCell(BaseCellId.MENSTRUAL, null, null, 0, null, 30, null));
                            }
                            composerStartRestartGroup.startReplaceGroup(1860967016);
                            while (r3.hasNext()) {
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            if (arrayList2.isEmpty()) {
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endNode();
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endReplaceableGroup();
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        }
                    }
                }
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void F(List<HealthSingleCell> list, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1860831703, i, -1, "com.heytap.sports.recommend.ui.BasicSignsDetailContent.getCardList (DataDetailPanel.kt:412)");
        }
        composer.startReplaceGroup(1552874249);
        for (HealthSingleCell healthSingleCell : list) {
            int i2 = b.$EnumSwitchMapping$0[healthSingleCell.getHealthId().ordinal()];
            if (i2 == 1) {
                composer.startReplaceGroup(1181032871);
                T(healthSingleCell, composer, 0);
                composer.endReplaceGroup();
            } else if (i2 == 2) {
                composer.startReplaceGroup(1181034757);
                P(healthSingleCell, composer, 0);
                composer.endReplaceGroup();
            } else if (i2 == 3) {
                composer.startReplaceGroup(1181036707);
                n0(healthSingleCell, composer, 0);
                composer.endReplaceGroup();
            } else if (i2 != 4) {
                composer.startReplaceGroup(-2042464050);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1181038568);
                Y(healthSingleCell, composer, 0);
                composer.endReplaceGroup();
            }
        }
        composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void G(String str, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(403324288, i, -1, "com.heytap.sports.recommend.ui.BasicSignsDetailContent.getCardTitle (DataDetailPanel.kt:400)");
        }
        Modifier modifierM556paddingVpY3zN4$default = PaddingKt.m556paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m4370constructorimpl(8), 1, null);
        FontWeight fontWeight = new FontWeight(500);
        long sp = TextUnitKt.getSp(14);
        Typeface typefaceCreate = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
        Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
        TextKt.m1514Text4IGK_g(str, modifierM556paddingVpY3zN4$default, Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(com.heytap.health.health_base.R$color.health_base_black, composer, 0), 0.9f, 0.0f, 0.0f, 0.0f, 14, null), sp, (FontStyle) null, fontWeight, AndroidTypeface_androidKt.FontFamily(typefaceCreate), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, (i & 14) | 199728, 0, 130960);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    public static final boolean H(HealthSingleCell it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getHealthId() == BaseCellId.MENSTRUAL;
    }

    public static final boolean I(HealthSingleCell it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getHealthId() == BaseCellId.BLOOD_PRESSURE;
    }

    public static final boolean J(HealthSingleCell it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getHealthId() == BaseCellId.WRIST_TEMP;
    }

    public static final String K(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    public static final void L(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    public static final boolean M(HealthSingleCell healthSingleCell, HealthSingleCell it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getHealthId() == healthSingleCell.getHealthId();
    }

    public static final boolean N(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static final Unit O(HealthCell healthCell, int i, int i2, int i3, Composer composer, int i4) {
        E(healthCell, i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void P(@NotNull final HealthSingleCell data, @Nullable Composer composer, final int i) {
        int i2;
        String string;
        Intrinsics.checkNotNullParameter(data, "data");
        Composer composerStartRestartGroup = composer.startRestartGroup(-2133658176);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(data) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2133658176, i2, -1, "com.heytap.sports.recommend.ui.BloodOxygenCard (DataDetailPanel.kt:704)");
            }
            Integer numValueOf = data.isNor() != NormalStatus.LEVEL_NONE ? Integer.valueOf(data.getHealthValue()) : null;
            long jColorResource = ColorResources_androidKt.colorResource(com.heytap.health.base.R$color.lib_base_black, composerStartRestartGroup, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            float f = 12;
            Modifier modifierM201backgroundbw27NRU = BackgroundKt.m201backgroundbw27NRU(PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, 0.0f, 0.0f, Dp.m4370constructorimpl(f), 7, null), jColorResource, RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f)));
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
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM201backgroundbw27NRU);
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
            int i3 = R$string.recommend_spo2_title;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion4 = Composer.INSTANCE;
            if (objRememberedValue == companion4.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.hx4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DataDetailPanelKt.Q();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            B(i3, false, (Function0) objRememberedValue, composerStartRestartGroup, RendererCapabilities.DECODER_SUPPORT_MASK, 2);
            float f2 = 16;
            BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(PaddingKt.m556paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl((float) 0.33d)), 0.0f, 1, null), Dp.m4370constructorimpl(f2), 0.0f, 2, null), ColorKt.Color(520093696), null, 2, null), composerStartRestartGroup, 6);
            Modifier modifierM557paddingqDBjuR0 = PaddingKt.m557paddingqDBjuR0(companion, Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f2));
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM557paddingqDBjuR0);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy2, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), companion2.getTop(), composerStartRestartGroup, 0);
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
            Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRowMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            if (numValueOf == null || (string = numValueOf.toString()) == null) {
                string = "--";
            }
            NormalStatus normalStatusIsNor = data.isNor();
            NormalStatus normalStatus = NormalStatus.LEVEL_ABNORMAL;
            Integer num = numValueOf;
            TextKt.m1514Text4IGK_g(string, rowScopeInstance.alignByBaseline(companion), 0L, TextUnitKt.getSp(34), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, iq3.l(normalStatusIsNor == normalStatus, composerStartRestartGroup, 0), composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 0, 65524);
            TextStyle textStyleK = iq3.k(data.isNor() == normalStatus, composerStartRestartGroup, 0);
            Modifier modifierAlignByBaseline = rowScopeInstance.alignByBaseline(companion);
            float f3 = 4;
            TextKt.m1514Text4IGK_g("%", PaddingKt.m558paddingqDBjuR0$default(modifierAlignByBaseline, Dp.m4370constructorimpl(f3), 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleK, composerStartRestartGroup, 6, 0, 65532);
            composerStartRestartGroup = composerStartRestartGroup;
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (num != null) {
                composerStartRestartGroup.startReplaceGroup(-1896752069);
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.recommend_spo2_panel_content, composerStartRestartGroup, 0), PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(f3), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, iq3.j(composerStartRestartGroup, 0), composerStartRestartGroup, 48, 0, 65532);
                composerStartRestartGroup = composerStartRestartGroup;
                float fIntValue = ((num.intValue() - 70) * 1.0f) / 30;
                List listListOf = CollectionsKt.listOf((Object[]) new Integer[]{70, 90, 100});
                Boolean bool = Boolean.TRUE;
                List listListOf2 = CollectionsKt.listOf((Object[]) new Boolean[]{bool, bool, bool});
                List listListOf3 = CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4294055776L)), Color.m2049boximpl(ColorKt.Color(4292993505L))});
                List listListOf4 = CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(0.67f), Float.valueOf(0.33f)});
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == companion4.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.ix4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DataDetailPanelKt.R(((Integer) obj).intValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                MultiProgressBarKt.f(PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(f), 0.0f, 0.0f, 13, null), new MultiProgressBarBean(fIntValue, 2, listListOf, listListOf2, listListOf3, listListOf4, (Function1) objRememberedValue2), composerStartRestartGroup, 6);
            } else {
                composerStartRestartGroup.startReplaceGroup(-1925128818);
            }
            composerStartRestartGroup.endReplaceGroup();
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
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.jx4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DataDetailPanelKt.S(data, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit Q() {
        u1.c().a("/bloodoxygen/BloodOxygenHistoryActivity").navigation();
        return Unit.INSTANCE;
    }

    public static final String R(int i) {
        return i + "%";
    }

    public static final Unit S(HealthSingleCell healthSingleCell, int i, Composer composer, int i2) {
        P(healthSingleCell, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void T(@NotNull final HealthSingleCell data, @Nullable Composer composer, final int i) {
        int i2;
        Pair pair;
        Composer composer2;
        Intrinsics.checkNotNullParameter(data, "data");
        Composer composerStartRestartGroup = composer.startRestartGroup(-702083781);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(data) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-702083781, i2, -1, "com.heytap.sports.recommend.ui.BloodPressureCard (DataDetailPanel.kt:494)");
            }
            int healthValue = data.getHealthValue();
            BloodPressureStage bloodPressureStage = BloodPressureStage.BLOOD_PRESSURE_KNOWN;
            boolean z = healthValue == bloodPressureStage.getValue() || data.getHealthValue() == BloodPressureStage.BLOOD_PRESSURE_SUSPECTED.getValue();
            long jColorResource = ColorResources_androidKt.colorResource(com.heytap.health.base.R$color.lib_base_black, composerStartRestartGroup, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            float f = 12;
            Modifier modifierM201backgroundbw27NRU = BackgroundKt.m201backgroundbw27NRU(PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, 0.0f, 0.0f, Dp.m4370constructorimpl(f), 7, null), jColorResource, RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f)));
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
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM201backgroundbw27NRU);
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
            int i3 = R$string.recommend_blood_pressure_title;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.kx4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DataDetailPanelKt.U();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            B(i3, false, (Function0) objRememberedValue, composerStartRestartGroup, 432, 0);
            float f2 = 16;
            BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(PaddingKt.m556paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl((float) 0.33d)), 0.0f, 1, null), Dp.m4370constructorimpl(f2), 0.0f, 2, null), ColorKt.Color(520093696), null, 2, null), composerStartRestartGroup, 6);
            Modifier modifierM557paddingqDBjuR0 = PaddingKt.m557paddingqDBjuR0(companion, Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f2));
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM557paddingqDBjuR0);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy2, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            int healthValue2 = data.getHealthValue();
            if (healthValue2 == bloodPressureStage.getValue()) {
                composerStartRestartGroup.startReplaceGroup(-407337689);
                pair = TuplesKt.to(StringResources_androidKt.stringResource(R$string.recommend_blood_pressure_risk, composerStartRestartGroup, 0), StringResources_androidKt.stringResource(R$string.recommend_blood_pressure_risk_content, composerStartRestartGroup, 0));
                composerStartRestartGroup.endReplaceGroup();
            } else if (healthValue2 == BloodPressureStage.BLOOD_PRESSURE_SUSPECTED.getValue()) {
                composerStartRestartGroup.startReplaceGroup(-407330953);
                pair = TuplesKt.to(StringResources_androidKt.stringResource(R$string.recommend_blood_pressure_suspend_risk, composerStartRestartGroup, 0), StringResources_androidKt.stringResource(R$string.recommend_blood_pressure_suspend_risk_content, composerStartRestartGroup, 0));
                composerStartRestartGroup.endReplaceGroup();
            } else if (healthValue2 == BloodPressureStage.BLOOD_PRESSURE_NOT_FOUND.getValue()) {
                composerStartRestartGroup.startReplaceGroup(-407323733);
                pair = TuplesKt.to(StringResources_androidKt.stringResource(R$string.recommend_blood_pressure_normal, composerStartRestartGroup, 0), StringResources_androidKt.stringResource(R$string.recommend_blood_pressure_normal_content, composerStartRestartGroup, 0));
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-407319016);
                pair = TuplesKt.to("--", StringResources_androidKt.stringResource(R$string.recommend_blood_pressure_no_data_content, composerStartRestartGroup, 0));
                composerStartRestartGroup.endReplaceGroup();
            }
            String str = (String) pair.component1();
            String str2 = (String) pair.component2();
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(str, (Modifier) null, 0L, TextUnitKt.getSp(20), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, iq3.l(z, composerStartRestartGroup, 0), composer2, ConfigPackage.FRAME_SIZE_4, 0, 65526);
            TextKt.m1514Text4IGK_g(str2, PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(4), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, iq3.j(composer2, 0), composer2, 48, 0, 65532);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.lx4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DataDetailPanelKt.V(data, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit U() {
        return Unit.INSTANCE;
    }

    public static final Unit V(HealthSingleCell healthSingleCell, int i, Composer composer, int i2) {
        T(healthSingleCell, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void W(@NotNull final MenstrualStatusV2 menstrualStatus, @Nullable Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(menstrualStatus, "menstrualStatus");
        Composer composerStartRestartGroup = composer.startRestartGroup(811212138);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(menstrualStatus.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(811212138, i2, -1, "com.heytap.sports.recommend.ui.MenstrualDetailContent (DataDetailPanel.kt:102)");
            }
            int i3 = v15.INSTANCE.i(menstrualStatus);
            Modifier.Companion companion = Modifier.INSTANCE;
            float f = 24;
            Modifier modifierM557paddingqDBjuR0 = PaddingKt.m557paddingqDBjuR0(companion, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(10), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(32));
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM557paddingqDBjuR0);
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
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(i3, composerStartRestartGroup, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, iq3.l(false, composerStartRestartGroup, 6), composer2, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.recommend_menstrual_v2_desc, composer2, 0), PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(4), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, iq3.j(composer2, 0), composer2, 48, 0, 65532);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.ax4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DataDetailPanelKt.X(menstrualStatus, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit X(MenstrualStatusV2 menstrualStatusV2, int i, Composer composer, int i2) {
        W(menstrualStatusV2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void Y(@NotNull final HealthSingleCell data, @Nullable Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(data, "data");
        Composer composerStartRestartGroup = composer.startRestartGroup(29420146);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(data) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(29420146, i2, -1, "com.heytap.sports.recommend.ui.MenstrualStateCard (DataDetailPanel.kt:773)");
            }
            int healthValue = data.getHealthValue();
            int i3 = healthValue == MENSTRUAL_STATUS.MENSTRUAL_PHASE.getValue() ? R$string.recommend_menstrual_state1_2 : healthValue == MENSTRUAL_STATUS.FOLLICULAR_PHASE.getValue() ? R$string.recommend_menstrual_state2 : healthValue == MENSTRUAL_STATUS.OVULATION_PHASE.getValue() ? R$string.recommend_menstrual_state3 : healthValue == MENSTRUAL_STATUS.LUTEAL_PHASE.getValue() ? R$string.recommend_menstrual_state4 : data.isNor() == NormalStatus.LEVEL_NONE ? R$string.recommend_common_no_data : R$string.recommend_common_state_empty;
            long jColorResource = ColorResources_androidKt.colorResource(com.heytap.health.base.R$color.lib_base_black, composerStartRestartGroup, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            float f = 12;
            Modifier modifierM201backgroundbw27NRU = BackgroundKt.m201backgroundbw27NRU(PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, 0.0f, 0.0f, Dp.m4370constructorimpl(f), 7, null), jColorResource, RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f)));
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
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM201backgroundbw27NRU);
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
            int i4 = R$string.recommend_menstrual_state_title;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.mx4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DataDetailPanelKt.Z();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            B(i4, false, (Function0) objRememberedValue, composerStartRestartGroup, RendererCapabilities.DECODER_SUPPORT_MASK, 2);
            float f2 = 16;
            BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(PaddingKt.m556paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl((float) 0.33d)), 0.0f, 1, null), Dp.m4370constructorimpl(f2), 0.0f, 2, null), ColorKt.Color(520093696), null, 2, null), composerStartRestartGroup, 6);
            Modifier modifierM557paddingqDBjuR0 = PaddingKt.m557paddingqDBjuR0(companion, Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f2));
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM557paddingqDBjuR0);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy2, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(i3, composerStartRestartGroup, 0), (Modifier) null, 0L, TextUnitKt.getSp(20), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, iq3.l(false, composerStartRestartGroup, 6), composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 0, 65526);
            composerStartRestartGroup = composerStartRestartGroup;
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
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.nx4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DataDetailPanelKt.a0(data, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit Z() {
        u1.c().a("/menstrual_period/MenstrualDetailActivity").navigation();
        return Unit.INSTANCE;
    }

    public static final Unit a0(HealthSingleCell healthSingleCell, int i, Composer composer, int i2) {
        Y(healthSingleCell, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void b0(@Nullable final HealthCell healthCell, @Nullable Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(2012223738);
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changedInstance(healthCell) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2012223738, i2, -1, "com.heytap.sports.recommend.ui.PhysicalMentalDetailContent (DataDetailPanel.kt:312)");
            }
            Integer healthData = (healthCell == null || healthCell.isNor() == NormalStatus.LEVEL_NONE) ? null : healthCell.getHealthData();
            Modifier.Companion companion = Modifier.INSTANCE;
            float f = 24;
            Modifier modifierM557paddingqDBjuR0 = PaddingKt.m557paddingqDBjuR0(companion, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(10), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(32));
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
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM557paddingqDBjuR0);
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
            Pair<Integer, Boolean> pairJ = v15.INSTANCE.j(healthCell);
            int iIntValue = pairJ.component1().intValue();
            Boolean boolComponent2 = pairJ.component2();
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
            String strStringResource = StringResources_androidKt.stringResource(iIntValue, composerStartRestartGroup, 0);
            Boolean bool = Boolean.TRUE;
            TextKt.m1514Text4IGK_g(strStringResource, rowScopeInstance.alignByBaseline(companion), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, iq3.l(Intrinsics.areEqual(boolComponent2, bool), composerStartRestartGroup, 0), composerStartRestartGroup, 0, 0, 65532);
            Composer composer2 = composerStartRestartGroup;
            if (healthData != null) {
                composer2.startReplaceGroup(1526115868);
                TextKt.m1514Text4IGK_g("(" + healthData + ")", PaddingKt.m558paddingqDBjuR0$default(rowScopeInstance.alignByBaseline(companion), Dp.m4370constructorimpl(4), 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, iq3.k(Intrinsics.areEqual(boolComponent2, bool), composer2, 0), composer2, 0, 0, 65532);
                composer2 = composer2;
            } else {
                composer2.startReplaceGroup(1514068834);
            }
            composer2.endReplaceGroup();
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            Composer composer3 = composer2;
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.recommend_physical_mental_detail_content, composer2, 0), PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(4), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, iq3.j(composer2, 0), composer3, 48, 0, 65532);
            composerStartRestartGroup = composer3;
            if (healthData == null || boolComponent2 == null) {
                composerStartRestartGroup.startReplaceGroup(-2063067490);
            } else {
                composerStartRestartGroup.startReplaceGroup(-2050437966);
                float fIntValue = healthData.intValue() / 100.0f;
                List listListOf = CollectionsKt.listOf((Object[]) new Integer[]{0, 25, 50, 75, 100});
                Boolean bool2 = Boolean.FALSE;
                List listListOf2 = CollectionsKt.listOf((Object[]) new Boolean[]{bool, bool2, bool2, bool2, bool});
                List listListOf3 = CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4294931341L)), Color.m2049boximpl(ColorKt.Color(4284393727L)), Color.m2049boximpl(ColorKt.Color(4287681536L)), Color.m2049boximpl(ColorKt.Color(4294955901L))});
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.bx4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DataDetailPanelKt.c0(((Integer) obj).intValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                MultiProgressBarBean multiProgressBarBean = new MultiProgressBarBean(fIntValue, 4, listListOf, listListOf2, listListOf3, null, (Function1) objRememberedValue);
                composerStartRestartGroup.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composerStartRestartGroup, 0);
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
                Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRememberBoxMeasurePolicy, companion3.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion3.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion3.getSetCompositeKeyHash();
                if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                MultiProgressBarKt.f(PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(20), 0.0f, 0.0f, 13, null), multiProgressBarBean, composerStartRestartGroup, 6);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
            }
            composerStartRestartGroup.endReplaceGroup();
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.cx4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DataDetailPanelKt.d0(healthCell, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final String c0(int i) {
        return String.valueOf(i);
    }

    public static final Unit d0(HealthCell healthCell, int i, Composer composer, int i2) {
        b0(healthCell, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void e0(@Nullable final HealthCell healthCell, @Nullable Composer composer, final int i) {
        int i2;
        Boolean bool;
        HrvCell hData;
        HrvCell hData2;
        Composer composerStartRestartGroup = composer.startRestartGroup(631575823);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(healthCell) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(631575823, i2, -1, "com.heytap.sports.recommend.ui.SleepHrvDetailContent (DataDetailPanel.kt:175)");
            }
            Integer numValueOf = (healthCell == null || healthCell.isNor() == NormalStatus.LEVEL_NONE || (hData2 = healthCell.getHData()) == null) ? null : Integer.valueOf(hData2.getValue());
            Pair pair = (healthCell == null || healthCell.isNor() == NormalStatus.LEVEL_NONE || (hData = healthCell.getHData()) == null) ? null : TuplesKt.to(Integer.valueOf(hData.getLow()), Integer.valueOf(hData.getHigh()));
            Modifier.Companion companion = Modifier.INSTANCE;
            float f = 24;
            Modifier modifierM557paddingqDBjuR0 = PaddingKt.m557paddingqDBjuR0(companion, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(10), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(32));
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
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM557paddingqDBjuR0);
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
            Pair<Integer, Boolean> pairK = v15.INSTANCE.k(healthCell);
            int iIntValue = pairK.component1().intValue();
            Boolean boolComponent2 = pairK.component2();
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), companion2.getTop(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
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
            String strStringResource = StringResources_androidKt.stringResource(iIntValue, composerStartRestartGroup, 0);
            Boolean bool2 = Boolean.TRUE;
            TextKt.m1514Text4IGK_g(strStringResource, rowScopeInstance.alignByBaseline(rowScopeInstance.weight(companion, 1.0f, false)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, iq3.l(Intrinsics.areEqual(boolComponent2, bool2), composerStartRestartGroup, 0), composerStartRestartGroup, 0, 0, 65532);
            Composer composer2 = composerStartRestartGroup;
            if (numValueOf != null) {
                composer2.startReplaceGroup(-448071605);
                bool = bool2;
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.recommend_sleep_hrv_unit, new Object[]{String.valueOf(numValueOf)}, composer2, 0), PaddingKt.m558paddingqDBjuR0$default(rowScopeInstance.alignByBaseline(companion), Dp.m4370constructorimpl(4), 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, iq3.k(Intrinsics.areEqual(boolComponent2, bool2), composer2, 0), composer2, 0, 3456, 53244);
                composer2 = composer2;
            } else {
                bool = bool2;
                composer2.startReplaceGroup(-455772563);
            }
            composer2.endReplaceGroup();
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            Composer composer3 = composer2;
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.recommend_sleep_hrv_detail_content_3, composer2, 0), PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(4), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, iq3.j(composer2, 0), composer3, 48, 0, 65532);
            composerStartRestartGroup = composer3;
            if (numValueOf == null || pair == null) {
                composerStartRestartGroup.startReplaceGroup(-1064637463);
            } else {
                composerStartRestartGroup.startReplaceGroup(-1056222823);
                int iIntValue2 = ((Number) pair.component1()).intValue();
                int iIntValue3 = ((Number) pair.component2()).intValue();
                int i3 = iIntValue3 - iIntValue2;
                int i4 = iIntValue2 - i3;
                float fIntValue = (numValueOf.intValue() - i4) / (r5 - i4);
                List listListOf = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(i4), Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue3), Integer.valueOf(i3 + iIntValue3)});
                Boolean bool3 = Boolean.FALSE;
                Boolean bool4 = bool;
                List listListOf2 = CollectionsKt.listOf((Object[]) new Boolean[]{bool3, bool4, bool4, bool3});
                List listListOf3 = CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4294055776L)), Color.m2049boximpl(ColorKt.Color(4292993505L)), Color.m2049boximpl(ColorKt.Color(4292993505L))});
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.ux4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DataDetailPanelKt.f0(((Integer) obj).intValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                MultiProgressBarKt.f(PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(20), 0.0f, 0.0f, 13, null), new MultiProgressBarBean(fIntValue, 3, listListOf, listListOf2, listListOf3, null, (Function1) objRememberedValue), composerStartRestartGroup, 6);
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.recommend_sleep_hrv_range, composerStartRestartGroup, 0), PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), 0.0f, Dp.m4370constructorimpl(8), 0.0f, 0.0f, 13, null), Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(R$color.lib_ui_black, composerStartRestartGroup, 0), 0.3f, 0.0f, 0.0f, 0.0f, 14, null), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m4255boximpl(TextAlign.INSTANCE.m4262getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 48, 0, 130552);
                composerStartRestartGroup = composerStartRestartGroup;
            }
            composerStartRestartGroup.endReplaceGroup();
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.vx4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DataDetailPanelKt.g0(healthCell, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final String f0(int i) {
        return String.valueOf(i);
    }

    public static final Unit g0(HealthCell healthCell, int i, Composer composer, int i2) {
        e0(healthCell, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void h0(@Nullable final HealthCell healthCell, @Nullable Composer composer, final int i) {
        int i2;
        Boolean bool;
        SleepCell sData;
        Composer composerStartRestartGroup = composer.startRestartGroup(688299234);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(healthCell) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(688299234, i2, -1, "com.heytap.sports.recommend.ui.SleepQualityDetailContent (DataDetailPanel.kt:120)");
            }
            Integer numValueOf = null;
            if (healthCell != null && healthCell.isNor() != NormalStatus.LEVEL_NONE && (sData = healthCell.getSData()) != null) {
                numValueOf = Integer.valueOf(sData.getSleepScore());
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            float f = 24;
            Modifier modifierM557paddingqDBjuR0 = PaddingKt.m557paddingqDBjuR0(companion, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(10), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(32));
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
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM557paddingqDBjuR0);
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
            Pair<Integer, Boolean> pairL = v15.INSTANCE.l(healthCell);
            int iIntValue = pairL.component1().intValue();
            Boolean boolComponent2 = pairL.component2();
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
            String strStringResource = StringResources_androidKt.stringResource(iIntValue, composerStartRestartGroup, 0);
            Boolean bool2 = Boolean.TRUE;
            Integer num = numValueOf;
            TextKt.m1514Text4IGK_g(strStringResource, rowScopeInstance.alignByBaseline(companion), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, iq3.l(Intrinsics.areEqual(boolComponent2, bool2), composerStartRestartGroup, 0), composerStartRestartGroup, 0, 0, 65532);
            Composer composer2 = composerStartRestartGroup;
            if (num != null) {
                composer2.startReplaceGroup(-677715839);
                bool = bool2;
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.recommend_sleep_quality_detail_score, new Object[]{c3d.h(num.intValue())}, composer2, 0), PaddingKt.m558paddingqDBjuR0$default(rowScopeInstance.alignByBaseline(companion), Dp.m4370constructorimpl(4), 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, iq3.k(Intrinsics.areEqual(boolComponent2, bool2), composer2, 0), composer2, 0, 0, 65532);
                composer2 = composer2;
            } else {
                bool = bool2;
                composer2.startReplaceGroup(-683299590);
            }
            composer2.endReplaceGroup();
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            Composer composer3 = composer2;
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.recommend_sleep_quality_detail_content, composer2, 0), PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(4), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, iq3.j(composer2, 0), composer3, 48, 0, 65532);
            composerStartRestartGroup = composer3;
            if (num != null) {
                composerStartRestartGroup.startReplaceGroup(2032125582);
                float fIntValue = num.intValue() / 100.0f;
                List listListOf = CollectionsKt.listOf((Object[]) new Integer[]{0, 60, 80, 90, 100});
                Boolean bool3 = bool;
                List listListOf2 = CollectionsKt.listOf((Object[]) new Boolean[]{bool3, bool3, bool3, bool3, bool3});
                List listListOf3 = CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4294055776L)), Color.m2049boximpl(ColorKt.Color(4292993505L)), Color.m2049boximpl(ColorKt.Color(4292993505L)), Color.m2049boximpl(ColorKt.Color(4292993505L))});
                List listListOf4 = CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(0.6f), Float.valueOf(0.2f), Float.valueOf(0.1f), Float.valueOf(0.1f)});
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.yw4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DataDetailPanelKt.i0(((Integer) obj).intValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                MultiProgressBarKt.f(PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(20), 0.0f, 0.0f, 13, null), new MultiProgressBarBean(fIntValue, 4, listListOf, listListOf2, listListOf3, listListOf4, (Function1) objRememberedValue), composerStartRestartGroup, 6);
            } else {
                composerStartRestartGroup.startReplaceGroup(2025922358);
            }
            composerStartRestartGroup.endReplaceGroup();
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.zw4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DataDetailPanelKt.j0(healthCell, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final String i0(int i) {
        return String.valueOf(i);
    }

    public static final Unit j0(HealthCell healthCell, int i, Composer composer, int i2) {
        h0(healthCell, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void k0(@Nullable final HealthCell healthCell, @Nullable Composer composer, final int i) {
        int i2;
        Boolean bool;
        Composer composerStartRestartGroup = composer.startRestartGroup(769306182);
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changedInstance(healthCell) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(769306182, i2, -1, "com.heytap.sports.recommend.ui.SportDurationDetailContent (DataDetailPanel.kt:253)");
            }
            Integer healthData = (healthCell == null || healthCell.isNor() == NormalStatus.LEVEL_NONE) ? null : healthCell.getHealthData();
            Modifier.Companion companion = Modifier.INSTANCE;
            float f = 24;
            Modifier modifierM557paddingqDBjuR0 = PaddingKt.m557paddingqDBjuR0(companion, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(10), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(32));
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
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM557paddingqDBjuR0);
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
            Pair<Integer, Boolean> pairM = v15.INSTANCE.m(healthCell);
            int iIntValue = pairM.component1().intValue();
            Boolean boolComponent2 = pairM.component2();
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), companion2.getTop(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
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
            String strStringResource = StringResources_androidKt.stringResource(iIntValue, composerStartRestartGroup, 0);
            Boolean bool2 = Boolean.TRUE;
            TextKt.m1514Text4IGK_g(strStringResource, rowScopeInstance.alignByBaseline(rowScopeInstance.weight(companion, 1.0f, false)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, iq3.l(Intrinsics.areEqual(boolComponent2, bool2), composerStartRestartGroup, 0), composerStartRestartGroup, 0, 0, 65532);
            Composer composer2 = composerStartRestartGroup;
            if (healthData != null) {
                composer2.startReplaceGroup(1570951818);
                String strStringResource2 = StringResources_androidKt.stringResource(R$string.recommend_sport_duration_unit, new Object[]{c3d.h(healthData.intValue())}, composer2, 0);
                TextStyle textStyleK = iq3.k(Intrinsics.areEqual(boolComponent2, bool2), composer2, 0);
                Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(rowScopeInstance.alignByBaseline(companion), Dp.m4370constructorimpl(4), 0.0f, 0.0f, 0.0f, 14, null);
                bool = bool2;
                TextKt.m1514Text4IGK_g(strStringResource2, modifierM558paddingqDBjuR0$default, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleK, composer2, 0, 3456, 53244);
                composer2 = composer2;
            } else {
                bool = bool2;
                composer2.startReplaceGroup(1560812834);
            }
            composer2.endReplaceGroup();
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            Composer composer3 = composer2;
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.recommend_sport_duration_detail_content, composer2, 0), PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(4), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, iq3.j(composer2, 0), composer3, 48, 0, 65532);
            composerStartRestartGroup = composer3;
            if (healthData != null) {
                composerStartRestartGroup.startReplaceGroup(-344744970);
                float fIntValue = healthData.intValue() / 300.0f;
                List listListOf = CollectionsKt.listOf((Object[]) new Integer[]{0, 75, 150, 300});
                List listListOf2 = CollectionsKt.listOf((Object[]) new Boolean[]{bool, bool, bool, bool});
                List listListOf3 = CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4287681536L)), Color.m2049boximpl(ColorKt.Color(4287681536L)), Color.m2049boximpl(ColorKt.Color(4287681536L)), Color.m2049boximpl(ColorKt.Color(4287681536L))});
                List listListOf4 = CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(0.25f), Float.valueOf(0.25f), Float.valueOf(0.5f)});
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.ww4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DataDetailPanelKt.l0(((Integer) obj).intValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                MultiProgressBarKt.f(PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(20), 0.0f, 0.0f, 13, null), new MultiProgressBarBean(fIntValue, 3, listListOf, listListOf2, listListOf3, listListOf4, (Function1) objRememberedValue), composerStartRestartGroup, 6);
            } else {
                composerStartRestartGroup.startReplaceGroup(-355574138);
            }
            composerStartRestartGroup.endReplaceGroup();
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.xw4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DataDetailPanelKt.m0(healthCell, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final String l0(int i) {
        return String.valueOf(i);
    }

    public static final Unit m0(HealthCell healthCell, int i, Composer composer, int i2) {
        k0(healthCell, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void n0(@NotNull final HealthSingleCell data, @Nullable Composer composer, final int i) {
        int i2;
        Float f;
        Modifier.Companion companion;
        float f2;
        Composer composer2;
        float f3;
        float f4;
        float f5;
        Composer composer3;
        Intrinsics.checkNotNullParameter(data, "data");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1974542121);
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changedInstance(data) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer3 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1974542121, i2, -1, "com.heytap.sports.recommend.ui.WristTempCard (DataDetailPanel.kt:539)");
            }
            Float fValueOf = data.isNor() != NormalStatus.LEVEL_NONE ? Float.valueOf(new BigDecimal(String.valueOf(data.getHealthValue())).divide(BigDecimal.TEN, 1, RoundingMode.DOWN).floatValue()) : null;
            long jColorResource = ColorResources_androidKt.colorResource(com.heytap.health.base.R$color.lib_base_black, composerStartRestartGroup, 0);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            float f6 = 12;
            Modifier modifierM201backgroundbw27NRU = BackgroundKt.m201backgroundbw27NRU(PaddingKt.m558paddingqDBjuR0$default(companion2, 0.0f, 0.0f, 0.0f, Dp.m4370constructorimpl(f6), 7, null), jColorResource, RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f6)));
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
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM201backgroundbw27NRU);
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
            int i3 = R$string.recommend_wrist_temp_title;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion5 = Composer.INSTANCE;
            if (objRememberedValue == companion5.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.dx4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DataDetailPanelKt.o0();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            B(i3, false, (Function0) objRememberedValue, composerStartRestartGroup, RendererCapabilities.DECODER_SUPPORT_MASK, 2);
            float f7 = 16;
            BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(PaddingKt.m556paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(SizeKt.m589height3ABfNKs(companion2, Dp.m4370constructorimpl((float) 0.33d)), 0.0f, 1, null), Dp.m4370constructorimpl(f7), 0.0f, 2, null), ColorKt.Color(520093696), null, 2, null), composerStartRestartGroup, 6);
            Modifier modifierM557paddingqDBjuR0 = PaddingKt.m557paddingqDBjuR0(companion2, Dp.m4370constructorimpl(f7), Dp.m4370constructorimpl(f6), Dp.m4370constructorimpl(f7), Dp.m4370constructorimpl(f7));
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion3.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM557paddingqDBjuR0);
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
            if (fValueOf == null) {
                composerStartRestartGroup.startReplaceGroup(400270128);
                composerStartRestartGroup.startReplaceableGroup(693286680);
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), companion3.getTop(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor3 = companion4.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(companion2);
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
                composer3 = composerStartRestartGroup;
                TextKt.m1514Text4IGK_g("--", rowScopeInstance.alignByBaseline(companion2), 0L, TextUnitKt.getSp(34), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, iq3.l(false, composerStartRestartGroup, 6), composer3, 3078, 0, 65524);
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.health.health_base.R$string.health_base_degree_centigrade, composer3, 0), PaddingKt.m558paddingqDBjuR0$default(rowScopeInstance.alignByBaseline(companion2), Dp.m4370constructorimpl(4), 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, iq3.k(false, composer3, 6), composer3, 0, 0, 65532);
                composer3.endReplaceableGroup();
                composer3.endNode();
                composer3.endReplaceableGroup();
                composer3.endReplaceableGroup();
                composer3.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(401073338);
                boolean z = data.isNor() == NormalStatus.LEVEL_ABNORMAL;
                int i4 = fValueOf.floatValue() > 0.0f ? R$string.recommend_wrist_temp_over : fValueOf.floatValue() < 0.0f ? R$string.recommend_wrist_temp_less : R$string.recommend_wrist_temp_normal;
                if (Intrinsics.areEqual(fValueOf, 0.0f)) {
                    composerStartRestartGroup.startReplaceGroup(401398311);
                    f = fValueOf;
                    companion = companion2;
                    TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(i4, composerStartRestartGroup, 0), (Modifier) null, 0L, TextUnitKt.getSp(20), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, iq3.l(false, composerStartRestartGroup, 6), composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 0, 65526);
                    composer2 = composerStartRestartGroup;
                    composer2.endReplaceGroup();
                    f2 = 1.0f;
                } else {
                    f = fValueOf;
                    companion = companion2;
                    composerStartRestartGroup.startReplaceGroup(401701150);
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
                    composerStartRestartGroup.startReplaceableGroup(693286680);
                    MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement.getStart(), companion3.getTop(), composerStartRestartGroup, 0);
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
                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    boolean z2 = z;
                    f2 = 1.0f;
                    TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(i4, composerStartRestartGroup, 0), rowScopeInstance2.alignByBaseline(rowScopeInstance2.weight(companion, 1.0f, false)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, iq3.k(z, composerStartRestartGroup, 0), composerStartRestartGroup, 0, 0, 65532);
                    String strB = d3d.b(Math.abs(f.floatValue()), 1);
                    Intrinsics.checkNotNullExpressionValue(strB, "formatDecimal(...)");
                    float f8 = 4;
                    TextKt.m1514Text4IGK_g(strB, PaddingKt.m558paddingqDBjuR0$default(rowScopeInstance2.alignByBaseline(companion), Dp.m4370constructorimpl(f8), 0.0f, 0.0f, 0.0f, 14, null), 0L, TextUnitKt.getSp(34), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, iq3.l(z2, composerStartRestartGroup, 0), composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 0, 65524);
                    TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.health.health_base.R$string.health_base_degree_centigrade, composerStartRestartGroup, 0), PaddingKt.m558paddingqDBjuR0$default(rowScopeInstance2.alignByBaseline(companion), Dp.m4370constructorimpl(f8), 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, iq3.k(z2, composerStartRestartGroup, 0), composerStartRestartGroup, 0, 0, 65532);
                    composer2 = composerStartRestartGroup;
                    composer2.endReplaceableGroup();
                    composer2.endNode();
                    composer2.endReplaceableGroup();
                    composer2.endReplaceableGroup();
                    composer2.endReplaceGroup();
                }
                float f9 = 4;
                Composer composer4 = composer2;
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.recommend_wrist_temp_panel_content, composer2, 0), PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(f9), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, iq3.j(composer2, 0), composer4, 48, 0, 65532);
                float f10 = Math.abs(f.floatValue()) > 2.0f ? -4.0f : -2.0f;
                float f11 = Math.abs(f.floatValue()) > 2.0f ? 4.0f : 2.0f;
                float fFloatValue = f.floatValue();
                if (fFloatValue < f10) {
                    f3 = 0.0f;
                } else {
                    if (f10 <= fFloatValue && fFloatValue <= -1.0f) {
                        f5 = (fFloatValue - f10) / ((-1) - f10);
                    } else if (-1.0f <= fFloatValue && fFloatValue <= f2) {
                        f5 = fFloatValue + 2;
                    } else if (f2 > fFloatValue || fFloatValue > f11) {
                        f3 = f2;
                    } else {
                        float f12 = 1;
                        f4 = (((fFloatValue - f12) / (f11 - f12)) / f9) + 0.75f;
                        f3 = f4;
                    }
                    f4 = f5 / f9;
                    f3 = f4;
                }
                float f13 = 100;
                List listListOf = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf((int) (f10 * f13)), -100, 100, Integer.valueOf((int) (f11 * f13))});
                Boolean bool = Boolean.FALSE;
                Boolean bool2 = Boolean.TRUE;
                List listListOf2 = CollectionsKt.listOf((Object[]) new Boolean[]{bool, bool2, bool2, bool});
                List listListOf3 = CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4294055776L)), Color.m2049boximpl(ColorKt.Color(4292993505L)), Color.m2049boximpl(ColorKt.Color(4294055776L))});
                List listListOf4 = CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(0.25f), Float.valueOf(0.5f), Float.valueOf(0.25f)});
                Object objRememberedValue2 = composer4.rememberedValue();
                if (objRememberedValue2 == companion5.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.ex4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DataDetailPanelKt.p0(((Integer) obj).intValue());
                        }
                    };
                    composer4.updateRememberedValue(objRememberedValue2);
                }
                MultiProgressBarBean multiProgressBarBean = new MultiProgressBarBean(f3, 3, listListOf, listListOf2, listListOf3, listListOf4, (Function1) objRememberedValue2);
                composer4.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion3.getTopStart(), false, composer4, 0);
                composer4.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                CompositionLocalMap currentCompositionLocalMap5 = composer4.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor5 = companion4.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf5 = LayoutKt.modifierMaterializerOf(companion);
                if (composer4.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composer4.startReusableNode();
                if (composer4.getInserting()) {
                    composer4.createNode(constructor5);
                } else {
                    composer4.useNode();
                }
                Composer composerM1583constructorimpl5 = Updater.m1583constructorimpl(composer4);
                Updater.m1590setimpl(composerM1583constructorimpl5, measurePolicyRememberBoxMeasurePolicy, companion4.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl5, currentCompositionLocalMap5, companion4.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = companion4.getSetCompositeKeyHash();
                if (composerM1583constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                    composerM1583constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                    composerM1583constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                }
                function3ModifierMaterializerOf5.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer4)), composer4, 0);
                composer4.startReplaceableGroup(2058660585);
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                Modifier.Companion companion6 = companion;
                MultiProgressBarKt.f(PaddingKt.m558paddingqDBjuR0$default(companion6, 0.0f, Dp.m4370constructorimpl(20), 0.0f, 0.0f, 13, null), multiProgressBarBean, composer4, 6);
                String strStringResource = StringResources_androidKt.stringResource(R$string.recommend_common_state_normal, composer4, 0);
                long jM2058copywmQWz5c$default = Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(R$color.lib_ui_black, composer4, 0), 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                composer3 = composer4;
                TextKt.m1514Text4IGK_g(strStringResource, boxScopeInstance.align(companion6, companion3.getBottomCenter()), jM2058copywmQWz5c$default, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131064);
                composer3.endReplaceableGroup();
                composer3.endNode();
                composer3.endReplaceableGroup();
                composer3.endReplaceableGroup();
                composer3.endReplaceGroup();
            }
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
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.fx4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DataDetailPanelKt.q0(data, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit o0() {
        u1.c().a("/wrist_temperature/WristTemperatureHistoryActivity").navigation();
        return Unit.INSTANCE;
    }

    public static final String p0(int i) {
        return (i / 100.0f) + " ℃";
    }

    public static final Unit q0(HealthSingleCell healthSingleCell, int i, Composer composer, int i2) {
        n0(healthSingleCell, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void s0(@NotNull Context context, @NotNull RecommendDataPanelFragment panelFragment) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(panelFragment, "panelFragment");
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else if (context instanceof ContextWrapper) {
            ContextWrapper contextWrapper = (ContextWrapper) context;
            if (contextWrapper.getBaseContext() instanceof FragmentActivity) {
                Context baseContext = contextWrapper.getBaseContext();
                Intrinsics.checkNotNull(baseContext, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                fragmentActivity = (FragmentActivity) baseContext;
            } else {
                fragmentActivity = null;
            }
        }
        if (fragmentActivity == null || fragmentActivity.isFinishing() || fragmentActivity.isDestroyed()) {
            return;
        }
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        if (supportFragmentManager.isStateSaved()) {
            return;
        }
        supportFragmentManager.executePendingTransactions();
        if (supportFragmentManager.findFragmentByTag("recommend_data_panel") != null) {
            return;
        }
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = new COUIBottomSheetDialogFragment();
        cOUIBottomSheetDialogFragment.setIsHandlePanel(false);
        cOUIBottomSheetDialogFragment.setIsShowInMaxHeight(false);
        cOUIBottomSheetDialogFragment.setMainPanelFragment(panelFragment);
        cOUIBottomSheetDialogFragment.show(supportFragmentManager, "recommend_data_panel");
    }
}
