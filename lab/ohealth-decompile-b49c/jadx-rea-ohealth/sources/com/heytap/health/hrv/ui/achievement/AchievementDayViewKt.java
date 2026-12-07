package com.heytap.health.hrv.ui.achievement;

import android.content.Context;
import android.content.res.Resources;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ClickableKt;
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
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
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
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.PlatformSpanStyle;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.SpanStyle;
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
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.WavUtil;
import androidx.profileinstaller.ProfileVerifier;
import com.airbnb.lottie.compose.LottieAnimationKt;
import com.airbnb.lottie.compose.LottieCompositionResult;
import com.airbnb.lottie.compose.RememberLottieCompositionKt;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalAchievement;
import com.heytap.health.hrv.R$color;
import com.heytap.health.hrv.R$drawable;
import com.heytap.health.hrv.R$plurals;
import com.heytap.health.hrv.R$raw;
import com.heytap.health.hrv.R$string;
import com.heytap.health.hrv.ui.achievement.AchievementDayViewKt;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.bra;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.d3d;
import com.oplus.aiunit.vision.dq3;
import com.oplus.aiunit.vision.l4b;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.x3b;
import com.oplus.aiunit.vision.z35;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u001a=\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\tH\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a!\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001ae\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0001\u0010\u0011\u001a\u00020\u00022\b\b\u0001\u0010\u0012\u001a\u00020\u00022\b\b\u0001\u0010\u0013\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u0011\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\u00040\u0016¢\u0006\u0002\b\u00172\u0011\u0010\u0019\u001a\r\u0012\u0004\u0012\u00020\u00040\u0016¢\u0006\u0002\b\u0017H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0017\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001f\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0013\u001a\u00020\u0002H\u0003¢\u0006\u0004\b \u0010!\u001a\u0017\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010&\u001a\u0017\u0010'\u001a\u00020$2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b'\u0010&\u001a\u0017\u0010(\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b(\u0010\u001d\u001a\u0017\u0010)\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b)\u0010\u001d\u001a\u0017\u0010*\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b*\u0010\u001d\u001a\u0017\u0010+\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b+\u0010\u001d\u001a\u0017\u0010,\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b,\u0010\u001d\u001a\u0017\u0010-\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b-\u0010\u001d\u001a\u0017\u0010.\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b.\u0010\u001d\u001a\u0017\u0010/\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b/\u0010\u001d\u001a\u0017\u00100\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b0\u0010\u001d\u001a\u0017\u00101\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b1\u0010\u001d\u001a\u0017\u00102\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b2\u0010\u001d\u001a\u0017\u00103\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b3\u0010\u001d\u001a'\u00107\u001a\u00020\u00142\u0006\u00104\u001a\u00020\u00022\u0006\u00105\u001a\u00020\u00022\u0006\u00106\u001a\u00020\u0002H\u0002¢\u0006\u0004\b7\u00108\u001a\u0015\u00109\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b9\u0010:\u001a\u0017\u0010;\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b;\u0010<\u001a\u0015\u0010=\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b=\u0010>\"\"\u0010E\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010D¨\u0006J²\u0006\u000e\u0010G\u001a\u0004\u0018\u00010F8\nX\u008a\u0084\u0002²\u0006\u000e\u0010H\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010I\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalAchievement;", "detail", "", "usedSkipCount", "", "m0", "(Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalAchievement;ILandroidx/compose/runtime/Composer;I)V", "", "isSupportAchSkipToday", "Lkotlin/Function1;", "clickSkipToday", "X0", "(Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalAchievement;ILjava/lang/Boolean;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "X", "(Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalAchievement;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "iconId", "titleId", "colorId", "", "subTitle", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "valueContent", "view", "i0", "(Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalAchievement;IIILjava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "N0", "(Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalAchievement;Landroidx/compose/runtime/Composer;I)V", "", "percent", "k0", "(FILandroidx/compose/runtime/Composer;I)V", "Landroid/content/Context;", "context", "Landroidx/compose/ui/text/SpanStyle;", "o1", "(Landroid/content/Context;)Landroidx/compose/ui/text/SpanStyle;", "r1", "J0", "H0", "P0", "D0", "z0", "P", "g0", ExifInterface.GPS_DIRECTION_TRUE, "T0", "p0", "v0", "r0", "hour", "minute", "regularBedTimeGoal", "m1", "(III)Ljava/lang/String;", "n1", "(I)Z", "p1", "(I)Ljava/lang/Integer;", "q1", "(I)Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "l1", "()I", "setMAX_SKIP_DAY", "(I)V", "MAX_SKIP_DAY", "Lcom/oplus/aiunit/vision/x3b;", "composition", "entrancePlayed", "pageResumed", "hrv_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAchievementDayView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AchievementDayView.kt\ncom/heytap/health/hrv/ui/achievement/AchievementDayViewKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 10 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 12 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n+ 13 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n*L\n1#1,1072:1\n77#2:1073\n77#2:1425\n77#2:1490\n77#2:1870\n77#2:1871\n77#2:1872\n77#2:1873\n77#2:1874\n77#2:1875\n77#2:1876\n77#2:1877\n77#2:1878\n154#3:1074\n154#3:1115\n154#3:1116\n154#3:1117\n154#3:1153\n154#3:1189\n154#3:1195\n154#3:1196\n164#3:1267\n154#3:1268\n154#3:1320\n154#3:1361\n154#3:1411\n154#3:1412\n154#3:1562\n154#3:1598\n154#3:1599\n154#3:1600\n154#3:1682\n154#3:1733\n154#3:1734\n154#3:1740\n154#3:1776\n154#3:1777\n154#3:1813\n154#3:1814\n154#3:1825\n154#3:1861\n154#3:1862\n154#3:1863\n154#3:1864\n154#3:1879\n154#3:1915\n68#4,6:1075\n74#4:1109\n78#4:1114\n68#4,6:1118\n74#4:1152\n68#4,6:1154\n74#4:1188\n78#4:1194\n68#4,6:1232\n74#4:1266\n68#4,6:1275\n74#4:1309\n78#4:1314\n78#4:1319\n68#4,6:1321\n74#4:1355\n78#4:1360\n69#4,5:1362\n74#4:1395\n78#4:1400\n78#4:1410\n68#4,6:1444\n74#4:1478\n78#4:1489\n67#4,7:1491\n74#4:1526\n68#4,6:1642\n74#4:1676\n78#4:1681\n68#4,6:1683\n74#4:1717\n78#4:1722\n78#4:1739\n68#4,6:1741\n74#4:1775\n68#4,6:1778\n74#4:1812\n78#4:1819\n78#4:1824\n68#4,6:1826\n74#4:1860\n78#4:1869\n68#4,6:1916\n74#4:1950\n78#4:1961\n78#5,11:1081\n91#5:1113\n78#5,11:1124\n78#5,11:1160\n91#5:1193\n78#5,11:1203\n78#5,11:1238\n78#5,11:1281\n91#5:1313\n91#5:1318\n78#5,11:1327\n91#5:1359\n78#5,11:1367\n91#5:1399\n91#5:1404\n91#5:1409\n78#5,11:1450\n91#5:1488\n78#5,11:1498\n78#5,11:1533\n78#5,11:1569\n91#5:1604\n78#5,11:1613\n78#5,11:1648\n91#5:1680\n78#5,11:1689\n91#5:1721\n91#5:1726\n91#5:1731\n91#5:1738\n78#5,11:1747\n78#5,11:1784\n91#5:1818\n91#5:1823\n78#5,11:1832\n91#5:1868\n78#5,11:1886\n78#5,11:1922\n91#5:1960\n91#5:1971\n456#6,8:1092\n464#6,3:1106\n467#6,3:1110\n456#6,8:1135\n464#6,3:1149\n456#6,8:1171\n464#6,3:1185\n467#6,3:1190\n456#6,8:1214\n464#6,3:1228\n456#6,8:1249\n464#6,3:1263\n456#6,8:1292\n464#6,3:1306\n467#6,3:1310\n467#6,3:1315\n456#6,8:1338\n464#6,3:1352\n467#6,3:1356\n456#6,8:1378\n464#6,3:1392\n467#6,3:1396\n467#6,3:1401\n467#6,3:1406\n456#6,8:1461\n464#6,3:1475\n467#6,3:1485\n456#6,8:1509\n464#6,3:1523\n456#6,8:1544\n464#6,3:1558\n456#6,8:1580\n464#6,3:1594\n467#6,3:1601\n456#6,8:1624\n464#6,3:1638\n456#6,8:1659\n464#6,3:1673\n467#6,3:1677\n456#6,8:1700\n464#6,3:1714\n467#6,3:1718\n467#6,3:1723\n467#6,3:1728\n467#6,3:1735\n456#6,8:1758\n464#6,3:1772\n456#6,8:1795\n464#6,3:1809\n467#6,3:1815\n467#6,3:1820\n456#6,8:1843\n464#6,3:1857\n467#6,3:1865\n456#6,8:1897\n464#6,3:1911\n456#6,8:1933\n464#6,3:1947\n467#6,3:1957\n467#6,3:1968\n3737#7,6:1100\n3737#7,6:1143\n3737#7,6:1179\n3737#7,6:1222\n3737#7,6:1257\n3737#7,6:1300\n3737#7,6:1346\n3737#7,6:1386\n3737#7,6:1469\n3737#7,6:1517\n3737#7,6:1552\n3737#7,6:1588\n3737#7,6:1632\n3737#7,6:1667\n3737#7,6:1708\n3737#7,6:1766\n3737#7,6:1803\n3737#7,6:1851\n3737#7,6:1905\n3737#7,6:1941\n74#8,6:1197\n80#8:1231\n84#8:1405\n74#8,6:1527\n80#8:1561\n84#8:1732\n74#8,6:1880\n80#8:1914\n84#8:1972\n1225#9,6:1269\n1225#9,6:1413\n1225#9,6:1419\n1225#9,6:1426\n1225#9,6:1432\n1225#9,6:1438\n1225#9,6:1479\n1225#9,6:1951\n1225#9,6:1962\n87#10,6:1563\n93#10:1597\n97#10:1605\n86#10,7:1606\n93#10:1641\n97#10:1727\n81#11:1973\n81#11:1974\n107#11,2:1975\n81#11:1977\n107#11,2:1978\n64#12,5:1980\n1099#13:1985\n928#13,6:1986\n928#13,6:1992\n928#13,6:1998\n1099#13:2004\n928#13,6:2005\n928#13,6:2011\n1099#13:2017\n928#13,6:2018\n928#13,6:2024\n1099#13:2030\n928#13,6:2031\n928#13,6:2037\n1099#13:2043\n928#13,6:2044\n928#13,6:2050\n928#13,6:2056\n928#13,6:2062\n1099#13:2068\n928#13,6:2069\n928#13,6:2075\n928#13,6:2081\n928#13,6:2087\n1099#13:2093\n928#13,6:2094\n928#13,6:2100\n928#13,6:2106\n928#13,6:2112\n1099#13:2118\n928#13,6:2119\n928#13,6:2125\n928#13,6:2131\n928#13,6:2137\n*S KotlinDebug\n*F\n+ 1 AchievementDayView.kt\ncom/heytap/health/hrv/ui/achievement/AchievementDayViewKt\n*L\n142#1:1073\n353#1:1425\n423#1:1490\n588#1:1870\n642#1:1871\n679#1:1872\n716#1:1873\n753#1:1874\n810#1:1875\n855#1:1876\n914#1:1877\n1024#1:1878\n145#1:1074\n167#1:1115\n188#1:1116\n189#1:1117\n193#1:1153\n206#1:1189\n226#1:1195\n231#1:1196\n262#1:1267\n265#1:1268\n281#1:1320\n319#1:1361\n348#1:1411\n349#1:1412\n430#1:1562\n435#1:1598\n436#1:1599\n440#1:1600\n462#1:1682\n477#1:1733\n480#1:1734\n494#1:1740\n499#1:1776\n510#1:1777\n521#1:1813\n522#1:1814\n536#1:1825\n541#1:1861\n545#1:1862\n551#1:1863\n555#1:1864\n1027#1:1879\n1029#1:1915\n143#1:1075,6\n143#1:1109\n143#1:1114\n186#1:1118,6\n186#1:1152\n193#1:1154,6\n193#1:1188\n193#1:1194\n233#1:1232,6\n233#1:1266\n254#1:1275,6\n254#1:1309\n254#1:1314\n233#1:1319\n278#1:1321,6\n278#1:1355\n278#1:1360\n316#1:1362,5\n316#1:1395\n316#1:1400\n186#1:1410\n377#1:1444,6\n377#1:1478\n377#1:1489\n425#1:1491,7\n425#1:1526\n459#1:1642,6\n459#1:1676\n459#1:1681\n462#1:1683,6\n462#1:1717\n462#1:1722\n425#1:1739\n493#1:1741,6\n493#1:1775\n518#1:1778,6\n518#1:1812\n518#1:1819\n493#1:1824\n535#1:1826,6\n535#1:1860\n535#1:1869\n1029#1:1916,6\n1029#1:1950\n1029#1:1961\n143#1:1081,11\n143#1:1113\n186#1:1124,11\n193#1:1160,11\n193#1:1193\n230#1:1203,11\n233#1:1238,11\n254#1:1281,11\n254#1:1313\n233#1:1318\n278#1:1327,11\n278#1:1359\n316#1:1367,11\n316#1:1399\n230#1:1404\n186#1:1409\n377#1:1450,11\n377#1:1488\n425#1:1498,11\n426#1:1533,11\n429#1:1569,11\n429#1:1604\n456#1:1613,11\n459#1:1648,11\n459#1:1680\n462#1:1689,11\n462#1:1721\n456#1:1726\n426#1:1731\n425#1:1738\n493#1:1747,11\n518#1:1784,11\n518#1:1818\n493#1:1823\n535#1:1832,11\n535#1:1868\n1026#1:1886,11\n1029#1:1922,11\n1029#1:1960\n1026#1:1971\n143#1:1092,8\n143#1:1106,3\n143#1:1110,3\n186#1:1135,8\n186#1:1149,3\n193#1:1171,8\n193#1:1185,3\n193#1:1190,3\n230#1:1214,8\n230#1:1228,3\n233#1:1249,8\n233#1:1263,3\n254#1:1292,8\n254#1:1306,3\n254#1:1310,3\n233#1:1315,3\n278#1:1338,8\n278#1:1352,3\n278#1:1356,3\n316#1:1378,8\n316#1:1392,3\n316#1:1396,3\n230#1:1401,3\n186#1:1406,3\n377#1:1461,8\n377#1:1475,3\n377#1:1485,3\n425#1:1509,8\n425#1:1523,3\n426#1:1544,8\n426#1:1558,3\n429#1:1580,8\n429#1:1594,3\n429#1:1601,3\n456#1:1624,8\n456#1:1638,3\n459#1:1659,8\n459#1:1673,3\n459#1:1677,3\n462#1:1700,8\n462#1:1714,3\n462#1:1718,3\n456#1:1723,3\n426#1:1728,3\n425#1:1735,3\n493#1:1758,8\n493#1:1772,3\n518#1:1795,8\n518#1:1809,3\n518#1:1815,3\n493#1:1820,3\n535#1:1843,8\n535#1:1857,3\n535#1:1865,3\n1026#1:1897,8\n1026#1:1911,3\n1029#1:1933,8\n1029#1:1947,3\n1029#1:1957,3\n1026#1:1968,3\n143#1:1100,6\n186#1:1143,6\n193#1:1179,6\n230#1:1222,6\n233#1:1257,6\n254#1:1300,6\n278#1:1346,6\n316#1:1386,6\n377#1:1469,6\n425#1:1517,6\n426#1:1552,6\n429#1:1588,6\n456#1:1632,6\n459#1:1667,6\n462#1:1708,6\n493#1:1766,6\n518#1:1803,6\n535#1:1851,6\n1026#1:1905,6\n1029#1:1941,6\n230#1:1197,6\n230#1:1231\n230#1:1405\n426#1:1527,6\n426#1:1561\n426#1:1732\n1026#1:1880,6\n1026#1:1914\n1026#1:1972\n266#1:1269,6\n351#1:1413,6\n352#1:1419,6\n354#1:1426,6\n357#1:1432,6\n365#1:1438,6\n388#1:1479,6\n1030#1:1951,6\n1033#1:1962,6\n429#1:1563,6\n429#1:1597\n429#1:1605\n456#1:1606,7\n456#1:1641\n456#1:1727\n217#1:1973\n352#1:1974\n352#1:1975,2\n354#1:1977\n354#1:1978,2\n362#1:1980,5\n597#1:1985\n598#1:1986,6\n601#1:1992,6\n604#1:1998,6\n651#1:2004\n652#1:2005,6\n655#1:2011,6\n688#1:2017\n689#1:2018,6\n692#1:2024,6\n725#1:2030\n726#1:2031,6\n729#1:2037,6\n761#1:2043\n762#1:2044,6\n765#1:2050,6\n768#1:2056,6\n772#1:2062,6\n825#1:2068\n826#1:2069,6\n829#1:2075,6\n832#1:2081,6\n835#1:2087,6\n870#1:2093\n871#1:2094,6\n874#1:2100,6\n877#1:2106,6\n880#1:2112,6\n926#1:2118\n927#1:2119,6\n930#1:2125,6\n933#1:2131,6\n936#1:2137,6\n*E\n"})
/* loaded from: classes10.dex */
public final class AchievementDayViewKt {
    public static int a = 3;

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit A0(Context context, PhysicalMentalAchievement physicalMentalAchievement, Composer composer, int i) throws Resources.NotFoundException {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-231086279, i, -1, "com.heytap.health.hrv.ui.achievement.SportCaloriesTimeItem.<anonymous> (AchievementDayView.kt:723)");
            }
            String string = context.getResources().getString(R$string.health_hrv_achiev_calories_unit);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            AnnotatedString.Builder builder = new AnnotatedString.Builder(0, 1, null);
            int iPushStyle = builder.pushStyle(o1(context));
            try {
                builder.append(c3d.e(physicalMentalAchievement.getCalorie() / 1000, null, 1, null));
                Unit unit = Unit.INSTANCE;
                builder.pop(iPushStyle);
                iPushStyle = builder.pushStyle(r1(context));
                try {
                    builder.append("/ " + c3d.h(physicalMentalAchievement.getCalorieGoal() / 1000) + " " + string);
                    builder.pop(iPushStyle);
                    TextKt.m1515TextIbK3jfQ(builder.toAnnotatedString(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, composer, 0, 0, 262142);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } finally {
                }
            } finally {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit B0(PhysicalMentalAchievement physicalMentalAchievement, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2125341720, i, -1, "com.heytap.health.hrv.ui.achievement.SportCaloriesTimeItem.<anonymous> (AchievementDayView.kt:735)");
            }
            k0((physicalMentalAchievement.getCalorie() == 0 || physicalMentalAchievement.getCalorieGoal() == 0) ? 0.0f : (physicalMentalAchievement.getCalorie() / 1000) / (physicalMentalAchievement.getCalorieGoal() / 1000), R$color.health_hrv_ach_calories, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit C0(PhysicalMentalAchievement physicalMentalAchievement, int i, Composer composer, int i2) {
        z0(physicalMentalAchievement, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void D0(final PhysicalMentalAchievement physicalMentalAchievement, Composer composer, final int i) {
        int i2;
        final PhysicalMentalAchievement physicalMentalAchievement2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-138337940);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(physicalMentalAchievement) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            physicalMentalAchievement2 = physicalMentalAchievement;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-138337940, i2, -1, "com.heytap.health.hrv.ui.achievement.SportExerciseTimeItem (AchievementDayView.kt:677)");
            }
            final Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            physicalMentalAchievement2 = physicalMentalAchievement;
            i0(physicalMentalAchievement2, R$drawable.health_hrv_ach_exercise_icon, R$string.health_hrv_achiev_exercise_time, R$color.health_hrv_ach_exercise, "", ComposableLambdaKt.rememberComposableLambda(-375852761, true, new Function2() { // from class: com.oplus.aiunit.vision.ip
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AchievementDayViewKt.E0(context, physicalMentalAchievement, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1980575238, true, new Function2() { // from class: com.oplus.aiunit.vision.jp
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AchievementDayViewKt.F0(physicalMentalAchievement, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i2 & 14) | 1794048, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.kp
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AchievementDayViewKt.G0(physicalMentalAchievement2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit E0(Context context, PhysicalMentalAchievement physicalMentalAchievement, Composer composer, int i) throws Resources.NotFoundException {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-375852761, i, -1, "com.heytap.health.hrv.ui.achievement.SportExerciseTimeItem.<anonymous> (AchievementDayView.kt:686)");
            }
            String string = context.getResources().getString(R$string.health_hrv_achiev_exercise_time_unit);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            AnnotatedString.Builder builder = new AnnotatedString.Builder(0, 1, null);
            int iPushStyle = builder.pushStyle(o1(context));
            try {
                builder.append(c3d.e(physicalMentalAchievement.getExercise(), null, 1, null));
                Unit unit = Unit.INSTANCE;
                builder.pop(iPushStyle);
                iPushStyle = builder.pushStyle(r1(context));
                try {
                    builder.append("/ " + c3d.h(physicalMentalAchievement.getExerciseGoal()) + " " + string);
                    builder.pop(iPushStyle);
                    TextKt.m1515TextIbK3jfQ(builder.toAnnotatedString(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, composer, 0, 0, 262142);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } finally {
                }
            } finally {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit F0(PhysicalMentalAchievement physicalMentalAchievement, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1980575238, i, -1, "com.heytap.health.hrv.ui.achievement.SportExerciseTimeItem.<anonymous> (AchievementDayView.kt:698)");
            }
            k0((physicalMentalAchievement.getExercise() == 0 || physicalMentalAchievement.getExerciseGoal() == 0) ? 0.0f : physicalMentalAchievement.getExercise() / physicalMentalAchievement.getExerciseGoal(), R$color.health_hrv_ach_exercise, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit G0(PhysicalMentalAchievement physicalMentalAchievement, int i, Composer composer, int i2) {
        D0(physicalMentalAchievement, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void H0(final PhysicalMentalAchievement physicalMentalAchievement, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1417725711);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(physicalMentalAchievement) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1417725711, i2, -1, "com.heytap.health.hrv.ui.achievement.SportItem (AchievementDayView.kt:620)");
            }
            if (z35.f(physicalMentalAchievement)) {
                composerStartRestartGroup.startReplaceGroup(1241848467);
                if (z35.a(physicalMentalAchievement, 5)) {
                    composerStartRestartGroup.startReplaceGroup(1241941436);
                    D0(physicalMentalAchievement, composerStartRestartGroup, i2 & 14);
                    composerStartRestartGroup.endReplaceGroup();
                } else if (z35.a(physicalMentalAchievement, 6)) {
                    composerStartRestartGroup.startReplaceGroup(1242082300);
                    z0(physicalMentalAchievement, composerStartRestartGroup, i2 & 14);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(1242140425);
                    P0(physicalMentalAchievement, composerStartRestartGroup, i2 & 14);
                    composerStartRestartGroup.endReplaceGroup();
                }
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1242191761);
                P0(physicalMentalAchievement, composerStartRestartGroup, i2 & 14);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.vo
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AchievementDayViewKt.I0(physicalMentalAchievement, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit I0(PhysicalMentalAchievement physicalMentalAchievement, int i, Composer composer, int i2) {
        H0(physicalMentalAchievement, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void J0(final PhysicalMentalAchievement physicalMentalAchievement, Composer composer, final int i) {
        int i2;
        final PhysicalMentalAchievement physicalMentalAchievement2;
        Composer composerStartRestartGroup = composer.startRestartGroup(233402647);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(physicalMentalAchievement) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            physicalMentalAchievement2 = physicalMentalAchievement;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(233402647, i2, -1, "com.heytap.health.hrv.ui.achievement.StatusItem (AchievementDayView.kt:586)");
            }
            final Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            physicalMentalAchievement2 = physicalMentalAchievement;
            i0(physicalMentalAchievement2, R$drawable.health_hrv_card_icon, R$string.health_hrv_achiev_physical_mental, R$color.health_hrv_ach_status, StringResources_androidKt.stringResource(R$string.health_hrv_achiev_avg_vitality_today, composerStartRestartGroup, 0), ComposableLambdaKt.rememberComposableLambda(-1502205892, true, new Function2() { // from class: com.oplus.aiunit.vision.gq
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AchievementDayViewKt.K0(context, physicalMentalAchievement, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(291979453, true, new Function2() { // from class: com.oplus.aiunit.vision.to
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AchievementDayViewKt.L0(physicalMentalAchievement, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i2 & 14) | 1769472, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.uo
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AchievementDayViewKt.M0(physicalMentalAchievement2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit K0(Context context, PhysicalMentalAchievement physicalMentalAchievement, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1502205892, i, -1, "com.heytap.health.hrv.ui.achievement.StatusItem.<anonymous> (AchievementDayView.kt:596)");
            }
            AnnotatedString.Builder builder = new AnnotatedString.Builder(0, 1, null);
            int iPushStyle = builder.pushStyle(o1(context));
            try {
                builder.append(c3d.e(physicalMentalAchievement.getPhysicalMentalAvg(), null, 1, null));
                Unit unit = Unit.INSTANCE;
                builder.pop(iPushStyle);
                iPushStyle = builder.pushStyle(r1(context));
                try {
                    builder.append(" / ");
                    builder.pop(iPushStyle);
                    iPushStyle = builder.pushStyle(r1(context));
                    try {
                        builder.append(c3d.h(50));
                        builder.pop(iPushStyle);
                        TextKt.m1515TextIbK3jfQ(builder.toAnnotatedString(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, composer, 0, 0, 262142);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit L0(PhysicalMentalAchievement physicalMentalAchievement, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(291979453, i, -1, "com.heytap.health.hrv.ui.achievement.StatusItem.<anonymous> (AchievementDayView.kt:610)");
            }
            N0(physicalMentalAchievement, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit M0(PhysicalMentalAchievement physicalMentalAchievement, int i, Composer composer, int i2) {
        J0(physicalMentalAchievement, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void N0(final PhysicalMentalAchievement physicalMentalAchievement, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(582984830);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(physicalMentalAchievement) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(582984830, i2, -1, "com.heytap.health.hrv.ui.achievement.StatusProgressContent (AchievementDayView.kt:491)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM608width3ABfNKs = SizeKt.m608width3ABfNKs(companion, Dp.m4370constructorimpl(126));
            composerStartRestartGroup.startReplaceableGroup(733328855);
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM608width3ABfNKs);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            float f = 14;
            BoxKt.Box(BackgroundKt.background$default(boxScopeInstance.align(SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), Dp.m4370constructorimpl(f)), companion2.getBottomEnd()), Brush.Companion.m2008horizontalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4294925404L)), Color.m2049boximpl(ColorKt.Color(4287411711L)), Color.m2049boximpl(ColorKt.Color(4290576260L)), Color.m2049boximpl(ColorKt.Color(4294934098L))}), 0.0f, 0.0f, 0, 14, (Object) null), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(10)), 0.0f, 4, null), composerStartRestartGroup, 0);
            Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, physicalMentalAchievement.getPhysicalMentalAvg() == 0 ? 0.0f : (physicalMentalAchievement.getPhysicalMentalAvg() / 100.0f) + 0.1f);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRememberBoxMeasurePolicy2, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.health_hrv_ach_zero_icon, composerStartRestartGroup, 0), "", boxScopeInstance.align(SizeKt.m608width3ABfNKs(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f)), Dp.m4370constructorimpl(f)), companion2.getCenterEnd()), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.wo
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AchievementDayViewKt.O0(physicalMentalAchievement, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit O0(PhysicalMentalAchievement physicalMentalAchievement, int i, Composer composer, int i2) {
        N0(physicalMentalAchievement, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void P(final PhysicalMentalAchievement physicalMentalAchievement, Composer composer, final int i) {
        int i2;
        final PhysicalMentalAchievement physicalMentalAchievement2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-232893565);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(physicalMentalAchievement) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            physicalMentalAchievement2 = physicalMentalAchievement;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-232893565, i2, -1, "com.heytap.health.hrv.ui.achievement.ActiveItem (AchievementDayView.kt:751)");
            }
            final Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            physicalMentalAchievement2 = physicalMentalAchievement;
            i0(physicalMentalAchievement2, R$drawable.health_hrv_ach_active_icon, R$string.health_hrv_achiev_active, R$color.health_hrv_ach_active, "", ComposableLambdaKt.rememberComposableLambda(-1968502104, true, new Function2() { // from class: com.oplus.aiunit.vision.op
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AchievementDayViewKt.Q(context, physicalMentalAchievement, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-174316759, true, new Function2() { // from class: com.oplus.aiunit.vision.zp
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AchievementDayViewKt.R(physicalMentalAchievement, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i2 & 14) | 1794048, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.bq
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AchievementDayViewKt.S(physicalMentalAchievement2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void P0(final PhysicalMentalAchievement physicalMentalAchievement, Composer composer, final int i) {
        int i2;
        final PhysicalMentalAchievement physicalMentalAchievement2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1612364419);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(physicalMentalAchievement) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            physicalMentalAchievement2 = physicalMentalAchievement;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1612364419, i2, -1, "com.heytap.health.hrv.ui.achievement.StepItem (AchievementDayView.kt:640)");
            }
            final Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            physicalMentalAchievement2 = physicalMentalAchievement;
            i0(physicalMentalAchievement2, R$drawable.health_hrv_ach_step_icon, R$string.health_hrv_achiev_step, R$color.health_hrv_ach_step, "", ComposableLambdaKt.rememberComposableLambda(437223906, true, new Function2() { // from class: com.oplus.aiunit.vision.xo
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AchievementDayViewKt.Q0(context, physicalMentalAchievement, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(868140707, true, new Function2() { // from class: com.oplus.aiunit.vision.yo
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AchievementDayViewKt.R0(physicalMentalAchievement, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i2 & 14) | 1794048, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.zo
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AchievementDayViewKt.S0(physicalMentalAchievement2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Q(Context context, PhysicalMentalAchievement physicalMentalAchievement, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1968502104, i, -1, "com.heytap.health.hrv.ui.achievement.ActiveItem.<anonymous> (AchievementDayView.kt:760)");
            }
            composer.startReplaceGroup(-1944909835);
            AnnotatedString.Builder builder = new AnnotatedString.Builder(0, 1, null);
            int iPushStyle = builder.pushStyle(o1(context));
            try {
                builder.append(c3d.e(physicalMentalAchievement.getActivityCount(), null, 1, null));
                Unit unit = Unit.INSTANCE;
                builder.pop(iPushStyle);
                iPushStyle = builder.pushStyle(r1(context));
                try {
                    builder.append("/");
                    builder.pop(iPushStyle);
                    iPushStyle = builder.pushStyle(r1(context));
                    try {
                        builder.append(c3d.h(physicalMentalAchievement.getActivityCountGoal()));
                        builder.pop(iPushStyle);
                        if (Intrinsics.areEqual(Locale.CHINA.getLanguage(), bra.c())) {
                            composer.startReplaceGroup(1403637817);
                            iPushStyle = builder.pushStyle(r1(context));
                            try {
                                builder.append(StringResources_androidKt.stringResource(R$string.health_hrv_achiev_times, composer, 0));
                            } finally {
                            }
                        } else {
                            composer.startReplaceGroup(1376881655);
                        }
                        composer.endReplaceGroup();
                        AnnotatedString annotatedString = builder.toAnnotatedString();
                        composer.endReplaceGroup();
                        TextKt.m1515TextIbK3jfQ(annotatedString, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, composer, 0, 0, 262142);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Q0(Context context, PhysicalMentalAchievement physicalMentalAchievement, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(437223906, i, -1, "com.heytap.health.hrv.ui.achievement.StepItem.<anonymous> (AchievementDayView.kt:649)");
            }
            String strStringResource = StringResources_androidKt.stringResource(R$string.health_hrv_step_unit, composer, 0);
            AnnotatedString.Builder builder = new AnnotatedString.Builder(0, 1, null);
            int iPushStyle = builder.pushStyle(o1(context));
            try {
                builder.append(c3d.e(physicalMentalAchievement.getStep(), null, 1, null));
                Unit unit = Unit.INSTANCE;
                builder.pop(iPushStyle);
                iPushStyle = builder.pushStyle(r1(context));
                try {
                    builder.append("/ " + c3d.h(physicalMentalAchievement.getStepGoal()) + " " + strStringResource);
                    builder.pop(iPushStyle);
                    TextKt.m1515TextIbK3jfQ(builder.toAnnotatedString(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, composer, 0, 0, 262142);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } finally {
                }
            } finally {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit R(PhysicalMentalAchievement physicalMentalAchievement, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-174316759, i, -1, "com.heytap.health.hrv.ui.achievement.ActiveItem.<anonymous> (AchievementDayView.kt:779)");
            }
            k0((physicalMentalAchievement.getActivityCount() == 0 || physicalMentalAchievement.getActivityCountGoal() == 0) ? 0.0f : physicalMentalAchievement.getActivityCount() / physicalMentalAchievement.getActivityCountGoal(), R$color.health_hrv_ach_active, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit R0(PhysicalMentalAchievement physicalMentalAchievement, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(868140707, i, -1, "com.heytap.health.hrv.ui.achievement.StepItem.<anonymous> (AchievementDayView.kt:661)");
            }
            k0((physicalMentalAchievement.getStep() == 0 || physicalMentalAchievement.getStepGoal() == 0) ? 0.0f : physicalMentalAchievement.getStep() / physicalMentalAchievement.getStepGoal(), R$color.health_hrv_ach_step, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit S(PhysicalMentalAchievement physicalMentalAchievement, int i, Composer composer, int i2) {
        P(physicalMentalAchievement, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit S0(PhysicalMentalAchievement physicalMentalAchievement, int i, Composer composer, int i2) {
        P0(physicalMentalAchievement, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void T(PhysicalMentalAchievement physicalMentalAchievement, Composer composer, final int i) {
        int i2;
        final PhysicalMentalAchievement physicalMentalAchievement2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1470797591);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(physicalMentalAchievement) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            physicalMentalAchievement2 = physicalMentalAchievement;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1470797591, i2, -1, "com.heytap.health.hrv.ui.achievement.BreathItem (AchievementDayView.kt:808)");
            }
            final Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            final int relaxDuration = physicalMentalAchievement.getRelaxDuration() / 60;
            final int i3 = physicalMentalAchievement.getRelaxDurationGoal() == 0 ? Integer.parseInt("1") : RangesKt.coerceAtLeast(physicalMentalAchievement.getRelaxDurationGoal() / 60, Integer.parseInt("1"));
            physicalMentalAchievement2 = physicalMentalAchievement;
            i0(physicalMentalAchievement2, R$drawable.health_hrv_ach_breath_icon, R$string.health_hrv_achiev_breath_v1, R$color.health_hrv_ach_breath, "", ComposableLambdaKt.rememberComposableLambda(1088561166, true, new Function2() { // from class: com.oplus.aiunit.vision.sp
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AchievementDayViewKt.U(context, relaxDuration, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1412220785, true, new Function2() { // from class: com.oplus.aiunit.vision.tp
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AchievementDayViewKt.V(relaxDuration, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i2 & 14) | 1794048, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.up
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AchievementDayViewKt.W(physicalMentalAchievement2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void T0(PhysicalMentalAchievement physicalMentalAchievement, Composer composer, final int i) {
        int i2;
        final PhysicalMentalAchievement physicalMentalAchievement2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1520874826);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(physicalMentalAchievement) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            physicalMentalAchievement2 = physicalMentalAchievement;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1520874826, i2, -1, "com.heytap.health.hrv.ui.achievement.SunshineItem (AchievementDayView.kt:853)");
            }
            final Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            final int sunshine = physicalMentalAchievement.getSunshine();
            final int i3 = physicalMentalAchievement.getSunshineGoal() == 0 ? Integer.parseInt("20") : physicalMentalAchievement.getSunshineGoal();
            physicalMentalAchievement2 = physicalMentalAchievement;
            i0(physicalMentalAchievement2, R$drawable.health_hrv_ach_sunshine_icon, R$string.health_hrv_sunshine_title, R$color.health_hrv_ach_sunshine, "", ComposableLambdaKt.rememberComposableLambda(48379695, true, new Function2() { // from class: com.oplus.aiunit.vision.pp
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AchievementDayViewKt.U0(context, sunshine, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1978610544, true, new Function2() { // from class: com.oplus.aiunit.vision.qp
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AchievementDayViewKt.V0(sunshine, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i2 & 14) | 1794048, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.rp
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AchievementDayViewKt.W0(physicalMentalAchievement2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit U(Context context, int i, int i2, Composer composer, int i3) {
        if ((i3 & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1088561166, i3, -1, "com.heytap.health.hrv.ui.achievement.BreathItem.<anonymous> (AchievementDayView.kt:824)");
            }
            composer.startReplaceGroup(-1864737972);
            AnnotatedString.Builder builder = new AnnotatedString.Builder(0, 1, null);
            int iPushStyle = builder.pushStyle(o1(context));
            try {
                builder.append(c3d.e(i, null, 1, null));
                Unit unit = Unit.INSTANCE;
                builder.pop(iPushStyle);
                iPushStyle = builder.pushStyle(r1(context));
                try {
                    builder.append("/");
                    builder.pop(iPushStyle);
                    iPushStyle = builder.pushStyle(r1(context));
                    try {
                        builder.append(c3d.h(i2));
                        builder.pop(iPushStyle);
                        composer.startReplaceGroup(-1864725059);
                        iPushStyle = builder.pushStyle(r1(context));
                        try {
                            builder.append(StringResources_androidKt.stringResource(R$string.health_hrv_achiev_minute, composer, 0));
                            builder.pop(iPushStyle);
                            composer.endReplaceGroup();
                            AnnotatedString annotatedString = builder.toAnnotatedString();
                            composer.endReplaceGroup();
                            TextKt.m1515TextIbK3jfQ(annotatedString, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, composer, 0, 0, 262142);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit U0(Context context, int i, int i2, Composer composer, int i3) {
        if ((i3 & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(48379695, i3, -1, "com.heytap.health.hrv.ui.achievement.SunshineItem.<anonymous> (AchievementDayView.kt:869)");
            }
            composer.startReplaceGroup(-751751635);
            AnnotatedString.Builder builder = new AnnotatedString.Builder(0, 1, null);
            int iPushStyle = builder.pushStyle(o1(context));
            try {
                builder.append(c3d.e(i, null, 1, null));
                Unit unit = Unit.INSTANCE;
                builder.pop(iPushStyle);
                iPushStyle = builder.pushStyle(r1(context));
                try {
                    builder.append("/");
                    builder.pop(iPushStyle);
                    iPushStyle = builder.pushStyle(r1(context));
                    try {
                        builder.append(c3d.h(i2));
                        builder.pop(iPushStyle);
                        composer.startReplaceGroup(-751738722);
                        iPushStyle = builder.pushStyle(r1(context));
                        try {
                            builder.append(StringResources_androidKt.stringResource(R$string.health_hrv_achiev_minute, composer, 0));
                            builder.pop(iPushStyle);
                            composer.endReplaceGroup();
                            AnnotatedString annotatedString = builder.toAnnotatedString();
                            composer.endReplaceGroup();
                            TextKt.m1515TextIbK3jfQ(annotatedString, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, composer, 0, 0, 262142);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit V(int i, int i2, Composer composer, int i3) {
        if ((i3 & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1412220785, i3, -1, "com.heytap.health.hrv.ui.achievement.BreathItem.<anonymous> (AchievementDayView.kt:841)");
            }
            k0(i / i2, R$color.health_hrv_ach_breath, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit V0(int i, int i2, Composer composer, int i3) {
        if ((i3 & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1978610544, i3, -1, "com.heytap.health.hrv.ui.achievement.SunshineItem.<anonymous> (AchievementDayView.kt:886)");
            }
            k0(i / i2, R$color.health_hrv_ach_sunshine, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit W(PhysicalMentalAchievement physicalMentalAchievement, int i, Composer composer, int i2) {
        T(physicalMentalAchievement, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit W0(PhysicalMentalAchievement physicalMentalAchievement, int i, Composer composer, int i2) {
        T0(physicalMentalAchievement, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void X(final PhysicalMentalAchievement physicalMentalAchievement, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        final Modifier modifier3;
        final float fM4370constructorimpl;
        float fM;
        boolean zChanged;
        Object objRememberedValue;
        Animatable animatable;
        boolean zChanged2;
        Object objRememberedValue2;
        MutableState mutableState;
        final LifecycleOwner lifecycleOwner;
        Object objRememberedValue3;
        Composer.Companion companion;
        final MutableState mutableState2;
        boolean zChangedInstance;
        Object objRememberedValue4;
        boolean zChanged3;
        Object objRememberedValue5;
        Animatable animatable2;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        float f;
        Object obj;
        final float f2;
        boolean zChanged4;
        Object objRememberedValue6;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(668355982);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(physicalMentalAchievement) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            if ((i3 & 19) == 18 || !composerStartRestartGroup.getSkipping()) {
                modifier3 = i4 == 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(668355982, i3, -1, "com.heytap.health.hrv.ui.achievement.CircularProgressBar (AchievementDayView.kt:346)");
                }
                fM4370constructorimpl = Dp.m4370constructorimpl(10);
                float fM4370constructorimpl2 = Dp.m4370constructorimpl(166);
                fM = !z35.e(physicalMentalAchievement) ? 0.0f : (z35.m(physicalMentalAchievement) / 100.0f) * 300.0f;
                zChanged = composerStartRestartGroup.changed(physicalMentalAchievement.getDate());
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                animatable = (Animatable) objRememberedValue;
                zChanged2 = composerStartRestartGroup.changed(physicalMentalAchievement.getDate());
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState = (MutableState) objRememberedValue2;
                lifecycleOwner = (LifecycleOwner) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                companion = Composer.INSTANCE;
                if (objRememberedValue3 == companion.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(lifecycleOwner.getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                mutableState2 = (MutableState) objRememberedValue3;
                zChangedInstance = composerStartRestartGroup.changedInstance(lifecycleOwner);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance || objRememberedValue4 == companion.getEmpty()) {
                    objRememberedValue4 = new Function1() { // from class: com.oplus.aiunit.vision.ep
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return AchievementDayViewKt.c0(lifecycleOwner, mutableState2, (DisposableEffectScope) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                EffectsKt.DisposableEffect(lifecycleOwner, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue4, composerStartRestartGroup, 0);
                Integer numValueOf = Integer.valueOf(physicalMentalAchievement.getDate());
                Float fValueOf = Float.valueOf(fM);
                Boolean boolValueOf = Boolean.valueOf(a0(mutableState2));
                zChanged3 = composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changedInstance(animatable) | composerStartRestartGroup.changed(fM);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (!zChanged3 || objRememberedValue5 == companion.getEmpty()) {
                    animatable2 = animatable;
                    objRememberedValue5 = new AchievementDayViewKt$CircularProgressBar$2$1(animatable2, fM, mutableState2, mutableState, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                } else {
                    animatable2 = animatable;
                }
                EffectsKt.LaunchedEffect(numValueOf, fValueOf, boolValueOf, (Function2) objRememberedValue5, composerStartRestartGroup, 0);
                float fFloatValue = ((Number) animatable2.getValue()).floatValue();
                Modifier modifierM603size3ABfNKs = SizeKt.m603size3ABfNKs(modifier3, fM4370constructorimpl2);
                composerStartRestartGroup.startReplaceableGroup(733328855);
                Alignment.Companion companion2 = Alignment.INSTANCE;
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composerStartRestartGroup, 0);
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
                if (z35.e(physicalMentalAchievement)) {
                    f = fFloatValue;
                    composerStartRestartGroup = composerStartRestartGroup;
                    obj = null;
                    composerStartRestartGroup.startReplaceGroup(169686574);
                } else {
                    composerStartRestartGroup.startReplaceGroup(184659016);
                    composerStartRestartGroup = composerStartRestartGroup;
                    f = fFloatValue;
                    obj = null;
                    ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.health_hrv_ach_day_empty, composerStartRestartGroup, 0), "", boxScopeInstance.align(Modifier.INSTANCE, companion2.getCenter()), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(modifier3, 0.0f, 1, obj);
                f2 = f;
                zChanged4 = composerStartRestartGroup.changed(f2);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (!zChanged4 || objRememberedValue6 == companion.getEmpty()) {
                    objRememberedValue6 = new Function1() { // from class: com.oplus.aiunit.vision.fp
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return AchievementDayViewKt.e0(fM4370constructorimpl, f2, (DrawScope) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                CanvasKt.Canvas(modifierFillMaxSize$default, (Function1) objRememberedValue6, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.gp
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return AchievementDayViewKt.f0(physicalMentalAchievement, modifier3, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
                return;
            }
            return;
        }
        i3 |= 48;
        modifier2 = modifier;
        if ((i3 & 19) == 18) {
            if (i4 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            fM4370constructorimpl = Dp.m4370constructorimpl(10);
            float fM4370constructorimpl22 = Dp.m4370constructorimpl(166);
            if (!z35.e(physicalMentalAchievement)) {
            }
            zChanged = composerStartRestartGroup.changed(physicalMentalAchievement.getDate());
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                objRememberedValue = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                animatable = (Animatable) objRememberedValue;
                zChanged2 = composerStartRestartGroup.changed(physicalMentalAchievement.getDate());
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    mutableState = (MutableState) objRememberedValue2;
                    lifecycleOwner = (LifecycleOwner) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    companion = Composer.INSTANCE;
                    if (objRememberedValue3 == companion.getEmpty()) {
                    }
                    mutableState2 = (MutableState) objRememberedValue3;
                    zChangedInstance = composerStartRestartGroup.changedInstance(lifecycleOwner);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance) {
                        objRememberedValue4 = new Function1() { // from class: com.oplus.aiunit.vision.ep
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return AchievementDayViewKt.c0(lifecycleOwner, mutableState2, (DisposableEffectScope) obj2);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        EffectsKt.DisposableEffect(lifecycleOwner, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue4, composerStartRestartGroup, 0);
                        Integer numValueOf2 = Integer.valueOf(physicalMentalAchievement.getDate());
                        Float fValueOf2 = Float.valueOf(fM);
                        Boolean boolValueOf2 = Boolean.valueOf(a0(mutableState2));
                        zChanged3 = composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changedInstance(animatable) | composerStartRestartGroup.changed(fM);
                        objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                        if (zChanged3) {
                            animatable2 = animatable;
                            objRememberedValue5 = new AchievementDayViewKt$CircularProgressBar$2$1(animatable2, fM, mutableState2, mutableState, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                            EffectsKt.LaunchedEffect(numValueOf2, fValueOf2, boolValueOf2, (Function2) objRememberedValue5, composerStartRestartGroup, 0);
                            float fFloatValue2 = ((Number) animatable2.getValue()).floatValue();
                            Modifier modifierM603size3ABfNKs2 = SizeKt.m603size3ABfNKs(modifier3, fM4370constructorimpl22);
                            composerStartRestartGroup.startReplaceableGroup(733328855);
                            Alignment.Companion companion22 = Alignment.INSTANCE;
                            MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(companion22.getTopStart(), false, composerStartRestartGroup, 0);
                            composerStartRestartGroup.startReplaceableGroup(-1323940314);
                            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            ComposeUiNode.Companion companion32 = ComposeUiNode.INSTANCE;
                            Function0<ComposeUiNode> constructor2 = companion32.getConstructor();
                            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM603size3ABfNKs2);
                            if (composerStartRestartGroup.getApplier() == null) {
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                            }
                            composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy2, companion32.getSetMeasurePolicy());
                            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap2, companion32.getSetResolvedCompositionLocals());
                            setCompositeKeyHash = companion32.getSetCompositeKeyHash();
                            if (!composerM1583constructorimpl.getInserting()) {
                                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                                composerStartRestartGroup.startReplaceableGroup(2058660585);
                                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                                if (z35.e(physicalMentalAchievement)) {
                                }
                                composerStartRestartGroup.endReplaceGroup();
                                Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(modifier3, 0.0f, 1, obj);
                                f2 = f;
                                zChanged4 = composerStartRestartGroup.changed(f2);
                                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                                if (!zChanged4) {
                                    objRememberedValue6 = new Function1() { // from class: com.oplus.aiunit.vision.fp
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj2) {
                                            return AchievementDayViewKt.e0(fM4370constructorimpl, f2, (DrawScope) obj2);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                                    CanvasKt.Canvas(modifierFillMaxSize$default2, (Function1) objRememberedValue6, composerStartRestartGroup, 0);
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
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void X0(final PhysicalMentalAchievement physicalMentalAchievement, final int i, final Boolean bool, final Function1<? super Integer, Unit> function1, Composer composer, final int i2) {
        int i3;
        int i4;
        BoxScopeInstance boxScopeInstance;
        int i5;
        int i6;
        String strStringResource;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1289034850);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(physicalMentalAchievement) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(i) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changed(bool) ? 256 : 128;
        }
        if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function1) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1289034850, i3, -1, "com.heytap.health.hrv.ui.achievement.TodayAchievement (AchievementDayView.kt:184)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            float f = 16;
            float f2 = 12;
            int i7 = i3;
            Modifier modifierWrapContentHeight$default = SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(ClipKt.clip(PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f), 0.0f, 8, null), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(20))), 0.0f, 1, null), null, false, 3, null);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            float f3 = 269;
            Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), Dp.m4370constructorimpl(f3));
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRememberBoxMeasurePolicy2, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            Painter painterPainterResource = PainterResources_androidKt.painterResource(R$drawable.health_hrv_ach_count_card_bg, composerStartRestartGroup, 0);
            ContentScale.Companion companion4 = ContentScale.INSTANCE;
            int i8 = i7;
            ImageKt.Image(painterPainterResource, (String) null, SizeKt.fillMaxSize$default(companion, 0.0f, 1, null), (Alignment) null, companion4.getFillBounds(), 0.0f, (ColorFilter) null, composerStartRestartGroup, 25008, 104);
            ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.health_hrv_ach_detail_bg, composerStartRestartGroup, 0), (String) null, boxScopeInstance2.align(SizeKt.m605sizeVpY3zN4(companion, Dp.m4370constructorimpl(328), Dp.m4370constructorimpl(f3)), companion2.getCenter()), (Alignment) null, companion4.getInside(), 0.0f, (ColorFilter) null, composerStartRestartGroup, 24624, 104);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            int iM = z35.m(physicalMentalAchievement);
            LottieCompositionResult lottieCompositionResultR = RememberLottieCompositionKt.r(l4b.e.a(l4b.e.b(iM == 100 ? R$raw.health_hrv_ach_day_perfect_ani : (80 > iM || iM >= 100) ? (iM < 0 || iM < 80) ? R$raw.health_hrv_ach_day_normal_ani : R$raw.health_hrv_ach_day_normal_ani : R$raw.health_hrv_ach_day_good_ani)), null, null, null, null, null, composerStartRestartGroup, 0, 62);
            Composer composer3 = composerStartRestartGroup;
            if (z35.e(physicalMentalAchievement)) {
                i4 = 3;
                composer3.startReplaceGroup(-48249414);
            } else {
                composer3.startReplaceGroup(-39735605);
                i4 = 3;
                LottieAnimationKt.b(Z0(lottieCompositionResultR), SizeKt.m589height3ABfNKs(SizeKt.wrapContentWidth$default(companion, null, false, 3, null), Dp.m4370constructorimpl(260)), false, false, null, 0.0f, Integer.MAX_VALUE, false, false, false, null, false, null, null, companion4.getInside(), false, composer3, 1572912, 24576, 49084);
                composer3 = composer3;
            }
            composer3.endReplaceGroup();
            Modifier modifierM554padding3ABfNKs = PaddingKt.m554padding3ABfNKs(companion, Dp.m4370constructorimpl(f));
            composer3.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), companion2.getStart(), composer3, 0);
            composer3.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor3 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierM554padding3ABfNKs);
            if (composer3.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer3.startReusableNode();
            if (composer3.getInserting()) {
                composer3.createNode(constructor3);
            } else {
                composer3.useNode();
            }
            Composer composerM1583constructorimpl3 = Updater.m1583constructorimpl(composer3);
            Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer3)), composer3, 0);
            composer3.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
            composer3.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy3 = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composer3, 0);
            composer3.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
            CompositionLocalMap currentCompositionLocalMap4 = composer3.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor4 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default);
            if (composer3.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer3.startReusableNode();
            if (composer3.getInserting()) {
                composer3.createNode(constructor4);
            } else {
                composer3.useNode();
            }
            Composer composerM1583constructorimpl4 = Updater.m1583constructorimpl(composer3);
            Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyRememberBoxMeasurePolicy3, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap4, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
            }
            function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer3)), composer3, 0);
            composer3.startReplaceableGroup(2058660585);
            Composer composer4 = composer3;
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.health_hrv_achiev_enter_today, composer3, 0), (Modifier) null, ColorKt.Color(2365587455L), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer4, 3456, 0, 131058);
            Composer composer5 = composer4;
            if (z35.i(physicalMentalAchievement) && Intrinsics.areEqual(bool, Boolean.TRUE)) {
                composer5.startReplaceGroup(1514230257);
                final int i9 = i == -10000 ? i4 : i >= a ? 2 : z35.h(physicalMentalAchievement) ? 1 : 0;
                long jColor = i9 == 0 ? ColorKt.Color(2365587455L) : ColorKt.Color(1124073471);
                Modifier modifierM555paddingVpY3zN4 = PaddingKt.m555paddingVpY3zN4(BorderKt.border(BackgroundKt.m201backgroundbw27NRU(boxScopeInstance2.align(companion, companion2.getCenterEnd()), Color.INSTANCE.m2094getTransparent0d7_KjU(), RoundedCornerShapeKt.getCircleShape()), BorderStrokeKt.m229BorderStrokecXLIe8U(Dp.m4370constructorimpl((float) 0.66d), jColor), RoundedCornerShapeKt.getCircleShape()), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(4));
                boolean zChanged = ((i8 & 7168) == 2048) | composer5.changed(i9);
                Object objRememberedValue = composer5.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.so
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AchievementDayViewKt.Y0(function1, i9);
                        }
                    };
                    composer5.updateRememberedValue(objRememberedValue);
                }
                Modifier modifierM236clickableXHw0xAI$default = ClickableKt.m236clickableXHw0xAI$default(modifierM555paddingVpY3zN4, false, null, null, (Function0) objRememberedValue, 7, null);
                composer5.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy4 = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composer5, 0);
                composer5.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer5, 0);
                CompositionLocalMap currentCompositionLocalMap5 = composer5.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor5 = companion3.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf5 = LayoutKt.modifierMaterializerOf(modifierM236clickableXHw0xAI$default);
                if (composer5.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composer5.startReusableNode();
                if (composer5.getInserting()) {
                    composer5.createNode(constructor5);
                } else {
                    composer5.useNode();
                }
                Composer composerM1583constructorimpl5 = Updater.m1583constructorimpl(composer5);
                Updater.m1590setimpl(composerM1583constructorimpl5, measurePolicyRememberBoxMeasurePolicy4, companion3.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl5, currentCompositionLocalMap5, companion3.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = companion3.getSetCompositeKeyHash();
                if (composerM1583constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                    composerM1583constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                    composerM1583constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                }
                function3ModifierMaterializerOf5.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer5)), composer5, 0);
                composer5.startReplaceableGroup(2058660585);
                i8 = i8;
                i5 = 4;
                boxScopeInstance = boxScopeInstance2;
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.health_hrv_skip_today, composer5, 0), (Modifier) null, jColor, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer5, ConfigPackage.FRAME_SIZE_4, 0, 131058);
                composer5 = composer5;
                composer5.endReplaceableGroup();
                composer5.endNode();
                composer5.endReplaceableGroup();
                composer5.endReplaceableGroup();
            } else {
                boxScopeInstance = boxScopeInstance2;
                i5 = 4;
                composer5.startReplaceGroup(1504930846);
            }
            composer5.endReplaceGroup();
            composer5.endReplaceableGroup();
            composer5.endNode();
            composer5.endReplaceableGroup();
            composer5.endReplaceableGroup();
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), 0.0f, Dp.m4370constructorimpl(i5), 0.0f, 0.0f, 13, null);
            composer5.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy5 = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composer5, 0);
            composer5.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composer5, 0);
            CompositionLocalMap currentCompositionLocalMap6 = composer5.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor6 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf6 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
            if (composer5.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer5.startReusableNode();
            if (composer5.getInserting()) {
                composer5.createNode(constructor6);
            } else {
                composer5.useNode();
            }
            Composer composerM1583constructorimpl6 = Updater.m1583constructorimpl(composer5);
            Updater.m1590setimpl(composerM1583constructorimpl6, measurePolicyRememberBoxMeasurePolicy5, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl6, currentCompositionLocalMap6, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl6.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                composerM1583constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                composerM1583constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash6);
            }
            function3ModifierMaterializerOf6.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer5)), composer5, 0);
            composer5.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance3 = boxScopeInstance;
            X(physicalMentalAchievement, boxScopeInstance3.align(companion, companion2.getCenter()), composer5, i8 & 14, 0);
            String strF = z35.e(physicalMentalAchievement) ? "--" : c3d.f(z35.m(physicalMentalAchievement));
            Brush.Companion companion5 = Brush.INSTANCE;
            Brush brushM2008horizontalGradient8A3gB4$default = Brush.Companion.m2008horizontalGradient8A3gB4$default(companion5, CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4294963380L)), Color.m2049boximpl(ColorKt.Color(4294960517L))}), 0.0f, 0.0f, 0, 14, (Object) null);
            FontWeight.Companion companion6 = FontWeight.INSTANCE;
            Composer composer6 = composer5;
            TextKt.m1514Text4IGK_g(strF, boxScopeInstance3.align(companion, companion2.getBottomCenter()), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(brushM2008horizontalGradient8A3gB4$default, 0.0f, TextUnitKt.getSp(18), companion6.getW700(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 33554418, (DefaultConstructorMarker) null), composer6, 0, 0, 65532);
            composer6.endReplaceableGroup();
            composer6.endNode();
            composer6.endReplaceableGroup();
            composer6.endReplaceableGroup();
            int iM2 = z35.m(physicalMentalAchievement);
            if (iM2 < 0 || iM2 >= 80) {
                i6 = 0;
                if (80 <= iM2 && iM2 < 100) {
                    composer6.startReplaceGroup(1954789494);
                    strStringResource = StringResources_androidKt.stringResource(R$string.health_hrv_achiev_good_day, composer6, 0);
                    composer6.endReplaceGroup();
                } else if (iM2 == 100) {
                    composer6.startReplaceGroup(1954792057);
                    strStringResource = StringResources_androidKt.stringResource(R$string.health_hrv_achiev_perfect_day, composer6, 0);
                    composer6.endReplaceGroup();
                } else {
                    composer6.startReplaceGroup(1954794744);
                    strStringResource = StringResources_androidKt.stringResource(R$string.health_hrv_achiev_normal_day, composer6, 0);
                    composer6.endReplaceGroup();
                }
            } else {
                composer6.startReplaceGroup(1954786680);
                i6 = 0;
                strStringResource = StringResources_androidKt.stringResource(R$string.health_hrv_achiev_normal_day, composer6, 0);
                composer6.endReplaceGroup();
            }
            if (z35.e(physicalMentalAchievement)) {
                composer6.startReplaceGroup(469202523);
                strStringResource = StringResources_androidKt.stringResource(R$string.health_hrv_achiev_no_data_day, composer6, i6);
            } else {
                composer6.startReplaceGroup(456771492);
            }
            composer6.endReplaceGroup();
            Modifier modifierM558paddingqDBjuR0$default2 = PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), 0.0f, Dp.m4370constructorimpl(8), 0.0f, 0.0f, 13, null);
            Alignment center = companion2.getCenter();
            composer6.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy6 = BoxKt.rememberBoxMeasurePolicy(center, false, composer6, 6);
            composer6.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash7 = ComposablesKt.getCurrentCompositeKeyHash(composer6, 0);
            CompositionLocalMap currentCompositionLocalMap7 = composer6.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor7 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf7 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default2);
            if (composer6.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer6.startReusableNode();
            if (composer6.getInserting()) {
                composer6.createNode(constructor7);
            } else {
                composer6.useNode();
            }
            Composer composerM1583constructorimpl7 = Updater.m1583constructorimpl(composer6);
            Updater.m1590setimpl(composerM1583constructorimpl7, measurePolicyRememberBoxMeasurePolicy6, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl7, currentCompositionLocalMap7, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl7.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl7.rememberedValue(), Integer.valueOf(currentCompositeKeyHash7))) {
                composerM1583constructorimpl7.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash7));
                composerM1583constructorimpl7.apply(Integer.valueOf(currentCompositeKeyHash7), setCompositeKeyHash7);
            }
            function3ModifierMaterializerOf7.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer6)), composer6, 0);
            composer6.startReplaceableGroup(2058660585);
            composer2 = composer6;
            TextKt.m1514Text4IGK_g(strStringResource, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(Brush.Companion.m2008horizontalGradient8A3gB4$default(companion5, CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4294963380L)), Color.m2049boximpl(ColorKt.Color(4294960517L))}), 0.0f, 0.0f, 0, 14, (Object) null), 0.0f, TextUnitKt.getSp(20), companion6.getW700(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 33554418, (DefaultConstructorMarker) null), composer2, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.dp
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AchievementDayViewKt.a1(physicalMentalAchievement, i, bool, function1, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final boolean Y(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    public static final Unit Y0(Function1 function1, int i) {
        function1.invoke(Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    public static final void Z(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    public static final x3b Z0(LottieCompositionResult lottieCompositionResult) {
        return lottieCompositionResult.getValue();
    }

    public static final boolean a0(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    public static final Unit a1(PhysicalMentalAchievement physicalMentalAchievement, int i, Boolean bool, Function1 function1, int i2, Composer composer, int i3) {
        X0(physicalMentalAchievement, i, bool, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final void b0(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    public static final DisposableEffectResult c0(final LifecycleOwner lifecycleOwner, final MutableState mutableState, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: com.oplus.aiunit.vision.aq
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                AchievementDayViewKt.d0(lifecycleOwner, mutableState, lifecycleOwner2, event);
            }
        };
        lifecycleOwner.getLifecycle().addObserver(lifecycleEventObserver);
        return new DisposableEffectResult() { // from class: com.heytap.health.hrv.ui.achievement.AchievementDayViewKt$CircularProgressBar$lambda$24$lambda$23$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                lifecycleOwner.getLifecycle().removeObserver(lifecycleEventObserver);
            }
        };
    }

    public static final void d0(LifecycleOwner lifecycleOwner, MutableState mutableState, LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(lifecycleOwner2, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "<unused var>");
        b0(mutableState, lifecycleOwner.getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED));
    }

    public static final Unit e0(float f, float f2, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        Brush brushM2008horizontalGradient8A3gB4$default = Brush.Companion.m2008horizontalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4294960258L)), Color.m2049boximpl(ColorKt.Color(4294964946L))}), 0.0f, 0.0f, 0, 14, (Object) null);
        long jColor = ColorKt.Color(704643071);
        float fMo305toPx0680j_4 = Canvas.mo305toPx0680j_4(f);
        StrokeCap.Companion companion = StrokeCap.INSTANCE;
        DrawScope.m2582drawArcyD3GUKo$default(Canvas, jColor, -240.0f, 300.0f, false, 0L, 0L, 0.0f, new Stroke(fMo305toPx0680j_4, 0.0f, companion.m2411getRoundKaPHkGw(), 0, null, 26, null), null, 0, 880, null);
        DrawScope.m2581drawArcillE91I$default(Canvas, brushM2008horizontalGradient8A3gB4$default, -240.0f, f2, false, 0L, 0L, 0.0f, new Stroke(Canvas.mo305toPx0680j_4(f), 0.0f, companion.m2411getRoundKaPHkGw(), 0, null, 26, null), null, 0, 880, null);
        return Unit.INSTANCE;
    }

    public static final Unit f0(PhysicalMentalAchievement physicalMentalAchievement, Modifier modifier, int i, int i2, Composer composer, int i3) {
        X(physicalMentalAchievement, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void g0(final PhysicalMentalAchievement physicalMentalAchievement, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1719244076);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(physicalMentalAchievement) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1719244076, i2, -1, "com.heytap.health.hrv.ui.achievement.ImproveStress (AchievementDayView.kt:794)");
            }
            if (z35.f(physicalMentalAchievement) && z35.a(physicalMentalAchievement, 9)) {
                composerStartRestartGroup.startReplaceGroup(515463826);
                T0(physicalMentalAchievement, composerStartRestartGroup, i2 & 14);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(515505428);
                T(physicalMentalAchievement, composerStartRestartGroup, i2 & 14);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.cq
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AchievementDayViewKt.h0(physicalMentalAchievement, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit h0(PhysicalMentalAchievement physicalMentalAchievement, int i, Composer composer, int i2) {
        g0(physicalMentalAchievement, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0481  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0485  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x052a  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0536  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x053a  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0567  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x05bd  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x05f0  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x063e  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0649  */
    /* JADX WARN: Removed duplicated region for block: B:161:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0260  */
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void i0(final PhysicalMentalAchievement physicalMentalAchievement, @DrawableRes final int i, @StringRes final int i2, @ColorRes final int i3, String str, final Function2<? super Composer, ? super Integer, Unit> function2, final Function2<? super Composer, ? super Integer, Unit> function22, Composer composer, final int i4, final int i5) {
        PhysicalMentalAchievement physicalMentalAchievement2;
        int i6;
        String str2;
        boolean zH;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        int currentCompositeKeyHash2;
        String str3;
        Composer composerM1583constructorimpl2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        int currentCompositeKeyHash3;
        Composer composerM1583constructorimpl3;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3;
        int currentCompositeKeyHash4;
        Composer composerM1583constructorimpl4;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4;
        int currentCompositeKeyHash5;
        Composer composerM1583constructorimpl5;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5;
        int currentCompositeKeyHash6;
        Composer composerM1583constructorimpl6;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6;
        long jM2094getTransparent0d7_KjU;
        final String str4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(182195559);
        if ((i4 & 6) == 0) {
            physicalMentalAchievement2 = physicalMentalAchievement;
            i6 = (composerStartRestartGroup.changedInstance(physicalMentalAchievement2) ? 4 : 2) | i4;
        } else {
            physicalMentalAchievement2 = physicalMentalAchievement;
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= composerStartRestartGroup.changed(i) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i6 |= composerStartRestartGroup.changed(i2) ? 256 : 128;
        }
        if ((i4 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i6 |= composerStartRestartGroup.changed(i3) ? 2048 : 1024;
        }
        int i7 = i5 & 16;
        if (i7 == 0) {
            if ((i4 & 24576) == 0) {
                str2 = str;
                i6 |= composerStartRestartGroup.changed(str2) ? 16384 : 8192;
            }
            if ((i4 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                i6 |= composerStartRestartGroup.changedInstance(function2) ? 131072 : 65536;
            }
            if ((i4 & 1572864) == 0) {
                i6 |= composerStartRestartGroup.changedInstance(function22) ? 1048576 : 524288;
            }
            if ((i6 & 599187) == 599186 || !composerStartRestartGroup.getSkipping()) {
                String str5 = i7 == 0 ? "" : str2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(182195559, i6, -1, "com.heytap.health.hrv.ui.achievement.Item (AchievementDayView.kt:421)");
                }
                Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
                zH = z35.h(physicalMentalAchievement2);
                composerStartRestartGroup.startReplaceableGroup(733328855);
                Modifier.Companion companion = Modifier.INSTANCE;
                Alignment.Companion companion2 = Alignment.INSTANCE;
                int i8 = i6;
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor = companion3.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion);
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
                Modifier modifierP = dq3.p(companion);
                composerStartRestartGroup.startReplaceableGroup(-483455358);
                Arrangement arrangement = Arrangement.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                str3 = str5;
                Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierP);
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
                float f = 12;
                Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, 0.0f, 0.0f, Dp.m4370constructorimpl(f), 7, null);
                Alignment.Vertical centerVertically = companion2.getCenterVertically();
                composerStartRestartGroup.startReplaceableGroup(693286680);
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically, composerStartRestartGroup, 48);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor3 = companion3.getConstructor();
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
                Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRowMeasurePolicy, companion3.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion3.getSetResolvedCompositionLocals());
                setCompositeKeyHash3 = companion3.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                float f2 = 20;
                ImageKt.Image(PainterResources_androidKt.painterResource(i, composerStartRestartGroup, (i8 >> 3) & 14), "", SizeKt.m608width3ABfNKs(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f2)), Dp.m4370constructorimpl(f2)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 432, 120);
                float f3 = 4;
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(i2, composerStartRestartGroup, (i8 >> 6) & 14), PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(f3), 0.0f, 0.0f, 0.0f, 14, null), ColorResources_androidKt.colorResource(i3, composerStartRestartGroup, (i8 >> 9) & 14), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.INSTANCE.getW500(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199728, 0, 131024);
                composerStartRestartGroup = composerStartRestartGroup;
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                if (str3.length() <= 0) {
                    composerStartRestartGroup.startReplaceGroup(-221853105);
                    TextKt.m1514Text4IGK_g(str3, (Modifier) null, ColorResources_androidKt.colorResource(com.heytap.health.base.R$color.lib_base_black_55alpha, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ((i8 >> 12) & 14) | ConfigPackage.FRAME_SIZE_4, 0, 131058);
                    composerStartRestartGroup = composerStartRestartGroup;
                } else {
                    composerStartRestartGroup.startReplaceGroup(-239002057);
                }
                composerStartRestartGroup.endReplaceGroup();
                Alignment.Vertical bottom = companion2.getBottom();
                composerStartRestartGroup.startReplaceableGroup(693286680);
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement.getStart(), bottom, composerStartRestartGroup, 48);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor4 = companion3.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(companion);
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
                Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyRowMeasurePolicy2, companion3.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap4, companion3.getSetResolvedCompositionLocals());
                setCompositeKeyHash4 = companion3.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                    composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                    composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                }
                function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null);
                composerStartRestartGroup.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor5 = companion3.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf5 = LayoutKt.modifierMaterializerOf(modifierWeight$default);
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.useNode();
                } else {
                    composerStartRestartGroup.createNode(constructor5);
                }
                composerM1583constructorimpl5 = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl5, measurePolicyRememberBoxMeasurePolicy2, companion3.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl5, currentCompositionLocalMap5, companion3.getSetResolvedCompositionLocals());
                setCompositeKeyHash5 = companion3.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                    composerM1583constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                    composerM1583constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                }
                function3ModifierMaterializerOf5.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                function2.invoke(composerStartRestartGroup, Integer.valueOf((i8 >> 15) & 14));
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                Modifier modifierM558paddingqDBjuR0$default2 = PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, 0.0f, 0.0f, Dp.m4370constructorimpl(f3), 7, null);
                composerStartRestartGroup.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy3 = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor6 = companion3.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf6 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default2);
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.useNode();
                } else {
                    composerStartRestartGroup.createNode(constructor6);
                }
                composerM1583constructorimpl6 = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl6, measurePolicyRememberBoxMeasurePolicy3, companion3.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl6, currentCompositionLocalMap6, companion3.getSetResolvedCompositionLocals());
                setCompositeKeyHash6 = companion3.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl6.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                    composerM1583constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                    composerM1583constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash6);
                }
                function3ModifierMaterializerOf6.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                function22.invoke(composerStartRestartGroup, Integer.valueOf((i8 >> 18) & 14));
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                if (zH) {
                    composerStartRestartGroup.startReplaceGroup(-1448371912);
                    composerStartRestartGroup.endReplaceGroup();
                    jM2094getTransparent0d7_KjU = Color.INSTANCE.m2094getTransparent0d7_KjU();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1448548271);
                    if (ml0.o(context)) {
                        composerStartRestartGroup.startReplaceGroup(646010674);
                        composerStartRestartGroup.endReplaceGroup();
                        jM2094getTransparent0d7_KjU = ColorKt.Color(2566914048L);
                    } else {
                        composerStartRestartGroup.startReplaceGroup(646011860);
                        jM2094getTransparent0d7_KjU = ColorResources_androidKt.colorResource(com.heytap.health.health_base.R$color.health_base_white_70alpha, composerStartRestartGroup, 0);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    composerStartRestartGroup.endReplaceGroup();
                }
                Modifier modifierMatchParentSize = boxScopeInstance.matchParentSize(companion);
                float f4 = 16;
                BoxKt.Box(BackgroundKt.m201backgroundbw27NRU(PaddingKt.m558paddingqDBjuR0$default(modifierMatchParentSize, Dp.m4370constructorimpl(f4), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f4), 0.0f, 8, null), jM2094getTransparent0d7_KjU, RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f))), composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str4 = str3;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                str4 = str2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.hp
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return AchievementDayViewKt.j0(physicalMentalAchievement, i, i2, i3, str4, function2, function22, i4, i5, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i6 |= 24576;
        str2 = str;
        if ((i4 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
        }
        if ((i4 & 1572864) == 0) {
        }
        if ((i6 & 599187) == 599186) {
            if (i7 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            Context context2 = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            zH = z35.h(physicalMentalAchievement2);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            Modifier.Companion companion4 = Modifier.INSTANCE;
            Alignment.Companion companion22 = Alignment.INSTANCE;
            int i82 = i6;
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy4 = BoxKt.rememberBoxMeasurePolicy(companion22.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion32 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor7 = companion32.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf7 = LayoutKt.modifierMaterializerOf(companion4);
            if (composerStartRestartGroup.getApplier() == null) {
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
            }
            composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy4, companion32.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap7, companion32.getSetResolvedCompositionLocals());
            setCompositeKeyHash = companion32.getSetCompositeKeyHash();
            if (!composerM1583constructorimpl.getInserting()) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                function3ModifierMaterializerOf7.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                Modifier modifierP2 = dq3.p(companion4);
                composerStartRestartGroup.startReplaceableGroup(-483455358);
                Arrangement arrangement2 = Arrangement.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement2.getTop(), companion22.getStart(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap22 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                str3 = str5;
                Function0<ComposeUiNode> constructor22 = companion32.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf22 = LayoutKt.modifierMaterializerOf(modifierP2);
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
                    float f5 = 12;
                    Modifier modifierM558paddingqDBjuR0$default3 = PaddingKt.m558paddingqDBjuR0$default(companion4, 0.0f, 0.0f, 0.0f, Dp.m4370constructorimpl(f5), 7, null);
                    Alignment.Vertical centerVertically2 = companion22.getCenterVertically();
                    composerStartRestartGroup.startReplaceableGroup(693286680);
                    MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(arrangement2.getStart(), centerVertically2, composerStartRestartGroup, 48);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap32 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor32 = companion32.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf32 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default3);
                    if (composerStartRestartGroup.getApplier() == null) {
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                    }
                    composerM1583constructorimpl3 = Updater.m1583constructorimpl(composerStartRestartGroup);
                    Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRowMeasurePolicy3, companion32.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap32, companion32.getSetResolvedCompositionLocals());
                    setCompositeKeyHash3 = companion32.getSetCompositeKeyHash();
                    if (!composerM1583constructorimpl3.getInserting()) {
                        composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        function3ModifierMaterializerOf32.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(2058660585);
                        RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                        float f22 = 20;
                        ImageKt.Image(PainterResources_androidKt.painterResource(i, composerStartRestartGroup, (i82 >> 3) & 14), "", SizeKt.m608width3ABfNKs(SizeKt.m589height3ABfNKs(companion4, Dp.m4370constructorimpl(f22)), Dp.m4370constructorimpl(f22)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 432, 120);
                        float f32 = 4;
                        TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(i2, composerStartRestartGroup, (i82 >> 6) & 14), PaddingKt.m558paddingqDBjuR0$default(companion4, Dp.m4370constructorimpl(f32), 0.0f, 0.0f, 0.0f, 14, null), ColorResources_androidKt.colorResource(i3, composerStartRestartGroup, (i82 >> 9) & 14), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.INSTANCE.getW500(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199728, 0, 131024);
                        composerStartRestartGroup = composerStartRestartGroup;
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                        if (str3.length() <= 0) {
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        Alignment.Vertical bottom2 = companion22.getBottom();
                        composerStartRestartGroup.startReplaceableGroup(693286680);
                        MeasurePolicy measurePolicyRowMeasurePolicy22 = RowKt.rowMeasurePolicy(arrangement2.getStart(), bottom2, composerStartRestartGroup, 48);
                        composerStartRestartGroup.startReplaceableGroup(-1323940314);
                        currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap42 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Function0<ComposeUiNode> constructor42 = companion32.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf42 = LayoutKt.modifierMaterializerOf(companion4);
                        if (composerStartRestartGroup.getApplier() == null) {
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                        }
                        composerM1583constructorimpl4 = Updater.m1583constructorimpl(composerStartRestartGroup);
                        Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyRowMeasurePolicy22, companion32.getSetMeasurePolicy());
                        Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap42, companion32.getSetResolvedCompositionLocals());
                        setCompositeKeyHash4 = companion32.getSetCompositeKeyHash();
                        if (!composerM1583constructorimpl4.getInserting()) {
                            composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                            composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                            function3ModifierMaterializerOf42.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                            composerStartRestartGroup.startReplaceableGroup(2058660585);
                            Modifier modifierWeight$default2 = RowScope.weight$default(rowScopeInstance2, companion4, 1.0f, false, 2, null);
                            composerStartRestartGroup.startReplaceableGroup(733328855);
                            MeasurePolicy measurePolicyRememberBoxMeasurePolicy22 = BoxKt.rememberBoxMeasurePolicy(companion22.getTopStart(), false, composerStartRestartGroup, 0);
                            composerStartRestartGroup.startReplaceableGroup(-1323940314);
                            currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                            CompositionLocalMap currentCompositionLocalMap52 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Function0<ComposeUiNode> constructor52 = companion32.getConstructor();
                            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf52 = LayoutKt.modifierMaterializerOf(modifierWeight$default2);
                            if (composerStartRestartGroup.getApplier() == null) {
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                            }
                            composerM1583constructorimpl5 = Updater.m1583constructorimpl(composerStartRestartGroup);
                            Updater.m1590setimpl(composerM1583constructorimpl5, measurePolicyRememberBoxMeasurePolicy22, companion32.getSetMeasurePolicy());
                            Updater.m1590setimpl(composerM1583constructorimpl5, currentCompositionLocalMap52, companion32.getSetResolvedCompositionLocals());
                            setCompositeKeyHash5 = companion32.getSetCompositeKeyHash();
                            if (!composerM1583constructorimpl5.getInserting()) {
                                composerM1583constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                                composerM1583constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                                function3ModifierMaterializerOf52.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                                composerStartRestartGroup.startReplaceableGroup(2058660585);
                                function2.invoke(composerStartRestartGroup, Integer.valueOf((i82 >> 15) & 14));
                                composerStartRestartGroup.endReplaceableGroup();
                                composerStartRestartGroup.endNode();
                                composerStartRestartGroup.endReplaceableGroup();
                                composerStartRestartGroup.endReplaceableGroup();
                                Modifier modifierM558paddingqDBjuR0$default22 = PaddingKt.m558paddingqDBjuR0$default(companion4, 0.0f, 0.0f, 0.0f, Dp.m4370constructorimpl(f32), 7, null);
                                composerStartRestartGroup.startReplaceableGroup(733328855);
                                MeasurePolicy measurePolicyRememberBoxMeasurePolicy32 = BoxKt.rememberBoxMeasurePolicy(companion22.getTopStart(), false, composerStartRestartGroup, 0);
                                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                                currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                                CompositionLocalMap currentCompositionLocalMap62 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                Function0<ComposeUiNode> constructor62 = companion32.getConstructor();
                                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf62 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default22);
                                if (composerStartRestartGroup.getApplier() == null) {
                                }
                                composerStartRestartGroup.startReusableNode();
                                if (composerStartRestartGroup.getInserting()) {
                                }
                                composerM1583constructorimpl6 = Updater.m1583constructorimpl(composerStartRestartGroup);
                                Updater.m1590setimpl(composerM1583constructorimpl6, measurePolicyRememberBoxMeasurePolicy32, companion32.getSetMeasurePolicy());
                                Updater.m1590setimpl(composerM1583constructorimpl6, currentCompositionLocalMap62, companion32.getSetResolvedCompositionLocals());
                                setCompositeKeyHash6 = companion32.getSetCompositeKeyHash();
                                if (!composerM1583constructorimpl6.getInserting()) {
                                    composerM1583constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                                    composerM1583constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash6);
                                    function3ModifierMaterializerOf62.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                                    function22.invoke(composerStartRestartGroup, Integer.valueOf((i82 >> 18) & 14));
                                    composerStartRestartGroup.endReplaceableGroup();
                                    composerStartRestartGroup.endNode();
                                    composerStartRestartGroup.endReplaceableGroup();
                                    composerStartRestartGroup.endReplaceableGroup();
                                    composerStartRestartGroup.endReplaceableGroup();
                                    composerStartRestartGroup.endNode();
                                    composerStartRestartGroup.endReplaceableGroup();
                                    composerStartRestartGroup.endReplaceableGroup();
                                    composerStartRestartGroup.endReplaceableGroup();
                                    composerStartRestartGroup.endNode();
                                    composerStartRestartGroup.endReplaceableGroup();
                                    composerStartRestartGroup.endReplaceableGroup();
                                    if (zH) {
                                    }
                                    Modifier modifierMatchParentSize2 = boxScopeInstance2.matchParentSize(companion4);
                                    float f42 = 16;
                                    BoxKt.Box(BackgroundKt.m201backgroundbw27NRU(PaddingKt.m558paddingqDBjuR0$default(modifierMatchParentSize2, Dp.m4370constructorimpl(f42), Dp.m4370constructorimpl(f5), Dp.m4370constructorimpl(f42), 0.0f, 8, null), jM2094getTransparent0d7_KjU, RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f5))), composerStartRestartGroup, 0);
                                    composerStartRestartGroup.endReplaceableGroup();
                                    composerStartRestartGroup.endNode();
                                    composerStartRestartGroup.endReplaceableGroup();
                                    composerStartRestartGroup.endReplaceableGroup();
                                    if (ComposerKt.isTraceInProgress()) {
                                    }
                                    str4 = str3;
                                }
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

    public static final Unit j0(PhysicalMentalAchievement physicalMentalAchievement, int i, int i2, int i3, String str, Function2 function2, Function2 function22, int i4, int i5, Composer composer, int i6) {
        i0(physicalMentalAchievement, i, i2, i3, str, function2, function22, composer, RecomposeScopeImplKt.updateChangedFlags(i4 | 1), i5);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void k0(final float f, final int i, Composer composer, final int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(46853471);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(f) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(i) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(46853471, i3, -1, "com.heytap.health.hrv.ui.achievement.Progress (AchievementDayView.kt:533)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM608width3ABfNKs = SizeKt.m608width3ABfNKs(companion, Dp.m4370constructorimpl(126));
            composerStartRestartGroup.startReplaceableGroup(733328855);
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM608width3ABfNKs);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            float f2 = 14;
            float f3 = 10;
            BoxKt.Box(BackgroundKt.m201backgroundbw27NRU(boxScopeInstance.align(SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), Dp.m4370constructorimpl(f2)), companion2.getBottomEnd()), ColorResources_androidKt.colorResource(R$color.health_hrv_ach_progress_background, composerStartRestartGroup, 0), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f3))), composerStartRestartGroup, 0);
            BoxKt.Box(BackgroundKt.m201backgroundbw27NRU(boxScopeInstance.align(SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth(companion, f), Dp.m4370constructorimpl(f2)), companion2.getTopStart()), ColorResources_androidKt.colorResource(i, composerStartRestartGroup, (i3 >> 3) & 14), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f3))), composerStartRestartGroup, 0);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.yp
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AchievementDayViewKt.l0(f, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit l0(float f, int i, int i2, Composer composer, int i3) {
        k0(f, i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final int l1() {
        return a;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void m0(final PhysicalMentalAchievement physicalMentalAchievement, final int i, Composer composer, final int i2) throws Resources.NotFoundException {
        int i3;
        Composer composer2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1693168150);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(physicalMentalAchievement) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(i) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1693168150, i3, -1, "com.heytap.health.hrv.ui.achievement.SkipTodayStr (AchievementDayView.kt:137)");
            }
            if (!z35.h(physicalMentalAchievement)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    function2 = new Function2() { // from class: com.oplus.aiunit.vision.dq
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return AchievementDayViewKt.n0(physicalMentalAchievement, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                    scopeUpdateScopeEndRestartGroup.updateScope(function2);
                }
                return;
            }
            Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            Modifier.Companion companion = Modifier.INSTANCE;
            float f = 24;
            Modifier modifierWrapContentHeight$default = SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(32), Dp.m4370constructorimpl(f), 0.0f, 8, null), 0.0f, 1, null), null, false, 3, null);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            String strStringResource = StringResources_androidKt.stringResource(R$string.health_hrv_skip_today_already_tip1, composerStartRestartGroup, 0);
            Modifier modifierAlign = boxScopeInstance.align(companion, companion2.getCenter());
            int i4 = com.heytap.health.health_base.R$color.health_base_black_55alpha;
            TextKt.m1514Text4IGK_g(strStringResource, modifierAlign, ColorResources_androidKt.colorResource(i4, composerStartRestartGroup, 0), TextUnitKt.getSp(16), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 0, 131056);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            String strQ1 = q1(i);
            Integer numP1 = p1(i);
            int iIntValue = numP1 != null ? numP1.intValue() : 2;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String quantityString = context.getResources().getQuantityString(R$plurals.health_hrv_skip_today_already_tip2, iIntValue);
            Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
            String str = String.format(quantityString, Arrays.copyOf(new Object[]{z35.o(physicalMentalAchievement), strQ1}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(str, PaddingKt.m557paddingqDBjuR0(companion, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(8), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(16)), ColorResources_androidKt.colorResource(i4, composerStartRestartGroup, 0), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ConfigPackage.FRAME_SIZE_4, 0, 131056);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.oplus.aiunit.vision.eq
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AchievementDayViewKt.o0(physicalMentalAchievement, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    public static final String m1(int i, int i2, int i3) {
        if (i3 <= 0) {
            return "--";
        }
        if (i >= 24) {
            i -= 24;
        }
        String strC = d3d.c(i, i2);
        Intrinsics.checkNotNullExpressionValue(strC, "formatHourMinute(...)");
        return strC;
    }

    public static final Unit n0(PhysicalMentalAchievement physicalMentalAchievement, int i, int i2, Composer composer, int i3) throws Resources.NotFoundException {
        m0(physicalMentalAchievement, i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final boolean n1(int i) {
        return i != -10000;
    }

    public static final Unit o0(PhysicalMentalAchievement physicalMentalAchievement, int i, int i2, Composer composer, int i3) throws Resources.NotFoundException {
        m0(physicalMentalAchievement, i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final SpanStyle o1(Context context) {
        return new SpanStyle(ColorKt.Color(context.getResources().getColor(com.heytap.health.health_base.R$color.health_base_black_90alpha, null)), TextUnitKt.getSp(24), FontWeight.INSTANCE.getW500(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65528, (DefaultConstructorMarker) null);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void p0(final PhysicalMentalAchievement physicalMentalAchievement, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1861021650);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(physicalMentalAchievement) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1861021650, i2, -1, "com.heytap.health.hrv.ui.achievement.SleepItem (AchievementDayView.kt:898)");
            }
            if (z35.f(physicalMentalAchievement) && z35.a(physicalMentalAchievement, 2)) {
                composerStartRestartGroup.startReplaceGroup(2036992880);
                r0(physicalMentalAchievement, composerStartRestartGroup, i2 & 14);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(2037034575);
                v0(physicalMentalAchievement, composerStartRestartGroup, i2 & 14);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.fq
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AchievementDayViewKt.q0(physicalMentalAchievement, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Nullable
    public static final Integer p1(int i) {
        if (!n1(i)) {
            return null;
        }
        int i2 = a;
        return Integer.valueOf(RangesKt.coerceIn(i2 - i, 0, i2));
    }

    public static final Unit q0(PhysicalMentalAchievement physicalMentalAchievement, int i, Composer composer, int i2) {
        p0(physicalMentalAchievement, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @NotNull
    public static final String q1(int i) {
        String strH;
        Integer numP1 = p1(i);
        return (numP1 == null || (strH = c3d.h(numP1.intValue())) == null) ? "--" : strH;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void r0(final PhysicalMentalAchievement physicalMentalAchievement, Composer composer, final int i) {
        int i2;
        final PhysicalMentalAchievement physicalMentalAchievement2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1148013794);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(physicalMentalAchievement) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            physicalMentalAchievement2 = physicalMentalAchievement;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1148013794, i2, -1, "com.heytap.health.hrv.ui.achievement.SleepLawItem (AchievementDayView.kt:957)");
            }
            int regularBedTimeGoal = physicalMentalAchievement.getRegularBedTimeGoal() / 60;
            int regularBedTimeGoal2 = physicalMentalAchievement.getRegularBedTimeGoal() % 60;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            final String str = String.format(StringResources_androidKt.stringResource(R$string.health_hrv_sleep_law_tip, composerStartRestartGroup, 0), Arrays.copyOf(new Object[]{m1(regularBedTimeGoal, regularBedTimeGoal2, physicalMentalAchievement.getRegularBedTimeGoal())}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            physicalMentalAchievement2 = physicalMentalAchievement;
            i0(physicalMentalAchievement2, R$drawable.health_hrv_ach_sleep_icon, R$string.health_hrv_sleep_law_title, R$color.health_hrv_ach_sleep, "", ComposableLambdaKt.rememberComposableLambda(1674458371, true, new Function2() { // from class: com.oplus.aiunit.vision.ap
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AchievementDayViewKt.s0(physicalMentalAchievement, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-690278076, true, new Function2() { // from class: com.oplus.aiunit.vision.bp
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AchievementDayViewKt.t0(str, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i2 & 14) | 1794048, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.cp
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AchievementDayViewKt.u0(physicalMentalAchievement2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final SpanStyle r1(Context context) {
        return new SpanStyle(ColorKt.Color(context.getResources().getColor(com.heytap.health.health_base.R$color.health_base_black_90alpha, null)), TextUnitKt.getSp(14), FontWeight.INSTANCE.getW500(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65528, (DefaultConstructorMarker) null);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit s0(PhysicalMentalAchievement physicalMentalAchievement, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1674458371, i, -1, "com.heytap.health.hrv.ui.achievement.SleepLawItem.<anonymous> (AchievementDayView.kt:971)");
            }
            TextKt.m1514Text4IGK_g(m1(physicalMentalAchievement.getRegularBedTime() / 60, physicalMentalAchievement.getRegularBedTime() % 60, physicalMentalAchievement.getRegularBedTime()), (Modifier) null, ColorResources_androidKt.colorResource(com.heytap.health.health_base.R$color.health_base_black_90alpha, composer, 0), TextUnitKt.getSp(28), (FontStyle) null, FontWeight.INSTANCE.getW500(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 199680, 0, 131026);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit t0(String str, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-690278076, i, -1, "com.heytap.health.hrv.ui.achievement.SleepLawItem.<anonymous> (AchievementDayView.kt:981)");
            }
            TextKt.m1514Text4IGK_g(str, (Modifier) null, ColorResources_androidKt.colorResource(com.heytap.health.base.R$color.lib_base_black_55alpha, composer, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, ConfigPackage.FRAME_SIZE_4, 0, 131058);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit u0(PhysicalMentalAchievement physicalMentalAchievement, int i, Composer composer, int i2) {
        r0(physicalMentalAchievement, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void v0(PhysicalMentalAchievement physicalMentalAchievement, Composer composer, final int i) {
        int i2;
        final PhysicalMentalAchievement physicalMentalAchievement2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1791156959);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(physicalMentalAchievement) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            physicalMentalAchievement2 = physicalMentalAchievement;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1791156959, i2, -1, "com.heytap.health.hrv.ui.achievement.SleepTimeItem (AchievementDayView.kt:912)");
            }
            final Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            final int sleepDuration = physicalMentalAchievement.getSleepDuration() / 60;
            final int sleepDuration2 = physicalMentalAchievement.getSleepDuration() % 60;
            final String strStringResource = StringResources_androidKt.stringResource(R$string.health_hrv_achiev_sleep_target_v1, composerStartRestartGroup, 0);
            physicalMentalAchievement2 = physicalMentalAchievement;
            i0(physicalMentalAchievement2, R$drawable.health_hrv_ach_sleep_icon, R$string.health_hrv_achiev_sleep, R$color.health_hrv_ach_sleep, "", ComposableLambdaKt.rememberComposableLambda(-193865764, true, new Function2() { // from class: com.oplus.aiunit.vision.vp
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AchievementDayViewKt.y0(context, sleepDuration, sleepDuration2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-486251589, true, new Function2() { // from class: com.oplus.aiunit.vision.wp
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AchievementDayViewKt.w0(strStringResource, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i2 & 14) | 1794048, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.xp
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AchievementDayViewKt.x0(physicalMentalAchievement2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit w0(String str, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-486251589, i, -1, "com.heytap.health.hrv.ui.achievement.SleepTimeItem.<anonymous> (AchievementDayView.kt:942)");
            }
            TextKt.m1514Text4IGK_g(str, (Modifier) null, ColorResources_androidKt.colorResource(com.heytap.health.base.R$color.lib_base_black_55alpha, composer, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, ConfigPackage.FRAME_SIZE_4, 0, 131058);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit x0(PhysicalMentalAchievement physicalMentalAchievement, int i, Composer composer, int i2) {
        v0(physicalMentalAchievement, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit y0(Context context, int i, int i2, Composer composer, int i3) {
        if ((i3 & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-193865764, i3, -1, "com.heytap.health.hrv.ui.achievement.SleepTimeItem.<anonymous> (AchievementDayView.kt:925)");
            }
            composer.startReplaceGroup(-1621403706);
            AnnotatedString.Builder builder = new AnnotatedString.Builder(0, 1, null);
            int iPushStyle = builder.pushStyle(o1(context));
            try {
                builder.append(c3d.e(i, null, 1, null));
                Unit unit = Unit.INSTANCE;
                builder.pop(iPushStyle);
                composer.startReplaceGroup(-1621398743);
                iPushStyle = builder.pushStyle(r1(context));
                try {
                    builder.append(StringResources_androidKt.stringResource(R$string.health_hrv_achiev_hour, composer, 0));
                    builder.pop(iPushStyle);
                    composer.endReplaceGroup();
                    iPushStyle = builder.pushStyle(o1(context));
                    try {
                        builder.append(c3d.e(i2, null, 1, null));
                        builder.pop(iPushStyle);
                        composer.startReplaceGroup(-1621389429);
                        iPushStyle = builder.pushStyle(r1(context));
                        try {
                            builder.append(StringResources_androidKt.stringResource(R$string.health_hrv_achiev_minute, composer, 0));
                            builder.pop(iPushStyle);
                            composer.endReplaceGroup();
                            AnnotatedString annotatedString = builder.toAnnotatedString();
                            composer.endReplaceGroup();
                            TextKt.m1515TextIbK3jfQ(annotatedString, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, composer, 0, 0, 262142);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void z0(final PhysicalMentalAchievement physicalMentalAchievement, Composer composer, final int i) {
        int i2;
        final PhysicalMentalAchievement physicalMentalAchievement2;
        Composer composerStartRestartGroup = composer.startRestartGroup(6428542);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(physicalMentalAchievement) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            physicalMentalAchievement2 = physicalMentalAchievement;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(6428542, i2, -1, "com.heytap.health.hrv.ui.achievement.SportCaloriesTimeItem (AchievementDayView.kt:714)");
            }
            final Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            physicalMentalAchievement2 = physicalMentalAchievement;
            i0(physicalMentalAchievement2, R$drawable.health_hrv_ach_calories_icon, R$string.health_hrv_achiev_calories, R$color.health_hrv_ach_calories, "", ComposableLambdaKt.rememberComposableLambda(-231086279, true, new Function2() { // from class: com.oplus.aiunit.vision.lp
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AchievementDayViewKt.A0(context, physicalMentalAchievement, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(2125341720, true, new Function2() { // from class: com.oplus.aiunit.vision.mp
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AchievementDayViewKt.B0(physicalMentalAchievement, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i2 & 14) | 1794048, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.np
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AchievementDayViewKt.C0(physicalMentalAchievement2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
