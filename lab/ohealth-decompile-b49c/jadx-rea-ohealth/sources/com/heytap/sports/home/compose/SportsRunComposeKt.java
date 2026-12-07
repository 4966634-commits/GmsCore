package com.heytap.sports.home.compose;

import android.content.Context;
import android.content.res.Resources;
import androidx.camera.video.AudioStats;
import androidx.compose.foundation.BackgroundKt;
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
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.livedata.LiveDataAdapterKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.PlatformSpanStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontFamilyKt;
import androidx.compose.ui.text.font.FontKt;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.constraintlayout.compose.ConstrainScope;
import androidx.constraintlayout.compose.ConstrainedLayoutReference;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.HorizontalAnchorable;
import androidx.constraintlayout.compose.Measurer;
import androidx.constraintlayout.compose.ToolingUtilsKt;
import androidx.constraintlayout.compose.VerticalAnchorable;
import androidx.lifecycle.LiveData;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.MetadataUnit;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.health.base.R$font;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.sporthealth.blib.compose.modifier.AnimateButtonClickModifierKt;
import com.heytap.sports.R$color;
import com.heytap.sports.R$drawable;
import com.heytap.sports.R$plurals;
import com.heytap.sports.R$string;
import com.heytap.sports.home.SportsHomeViewModel;
import com.heytap.sports.home.compose.SportsRunComposeKt;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.RunningHighOrderBean;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.cwk;
import com.oplus.aiunit.vision.d3d;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fuf;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.hw0;
import com.oplus.aiunit.vision.iln;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.wyk;
import com.oplus.aiunit.vision.yyk;
import com.oplus.aiunit.vision.zpk;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000r\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001aA\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u001d\u0010\u000e\u001a\u00020\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001d\u0010\u0013\u001a\u00020\u00072\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a#\u0010\u0019\u001a\u00020\u00072\u0012\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u0015H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a%\u0010\u001f\u001a\u00020\u00072\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00162\u0006\u0010\u001e\u001a\u00020\u001dH\u0003¢\u0006\u0004\b\u001f\u0010 \u001a\u001d\u0010#\u001a\u00020\"2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0016H\u0002¢\u0006\u0004\b#\u0010$\u001a\u001d\u0010&\u001a\u00020\u00072\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020%0\u0015H\u0007¢\u0006\u0004\b&\u0010\u001a\u001a7\u0010,\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020+0*2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00162\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b,\u0010-¨\u00064²\u0006\u0014\u0010/\u001a\n .*\u0004\u0018\u00010\u00000\u00008\nX\u008a\u0084\u0002²\u0006\u000e\u00100\u001a\u0004\u0018\u00010\"8\nX\u008a\u0084\u0002²\u0006\u000e\u00102\u001a\u0004\u0018\u0001018\nX\u008a\u0084\u0002²\u0006\f\u00103\u001a\u00020%8\nX\u008a\u0084\u0002"}, d2 = {"", "Landroidx/compose/ui/graphics/Color;", "G", "(J)J", "Lcom/heytap/sports/home/SportsHomeViewModel;", "model", "Lkotlin/Function0;", "", "startClickBlock", "settingClickBlock", "goalClickBlock", "y", "(Lcom/heytap/sports/home/SportsHomeViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "clickBlock", "t", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/MutableState;", "", "mSportMode", "D", "(Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/Composer;I)V", "Landroidx/lifecycle/LiveData;", "", "Lcom/heytap/databaseengine/model/TrackMetadataStat;", "liveData", "w", "(Landroidx/lifecycle/LiveData;Landroidx/compose/runtime/Composer;I)V", "Lcom/heytap/databaseengine/model/MetadataUnit;", "dataList", "Landroidx/compose/ui/Modifier;", "modifier", "r", "(Ljava/util/List;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "list", "", "I", "(Ljava/util/List;)Z", "Lcom/oplus/aiunit/vision/ach;", CmcdData.STREAM_TYPE_LIVE, "tempList", "Landroid/content/Context;", "mContent", "Lkotlin/Triple;", "", "H", "(Ljava/util/List;Landroid/content/Context;)Lkotlin/Triple;", "kotlin.jvm.PlatformType", "data", "unitChanged", "Lcom/heytap/health/base/resposiveui/config/NearUIConfig$Status;", "foldState", "dataBean", "sport_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportsRunCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportsRunCompose.kt\ncom/heytap/sports/home/compose/SportsRunComposeKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 10 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n+ 11 ConstraintLayout.kt\nandroidx/constraintlayout/compose/ConstraintLayoutKt\n+ 12 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 13 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 14 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,692:1\n1225#2,6:693\n1225#2,6:858\n955#2,6:880\n1225#2,6:917\n1225#2,6:1039\n1225#2,6:1115\n154#3:699\n154#3:700\n154#3:701\n154#3:809\n154#3:874\n154#3:916\n154#3:958\n154#3:965\n154#3:1001\n154#3:1002\n154#3:1038\n154#3:1045\n154#3:1046\n154#3:1047\n154#3:1053\n154#3:1059\n154#3:1096\n154#3:1097\n154#3:1098\n154#3:1099\n154#3:1100\n154#3:1101\n154#3:1102\n154#3:1103\n154#3:1114\n154#3:1156\n154#3:1197\n154#3:1198\n154#3:1199\n154#3:1294\n154#3:1295\n154#3:1332\n154#3:1338\n154#3:1339\n154#3:1340\n154#3:1341\n154#3:1357\n154#3:1358\n154#3:1359\n154#3:1395\n154#3:1396\n154#3:1397\n154#3:1398\n68#4,6:702\n74#4:736\n78#4:915\n68#4,6:1200\n74#4:1234\n78#4:1351\n78#5,11:708\n78#5,11:744\n78#5,11:780\n78#5,11:816\n91#5:867\n91#5:872\n91#5:909\n91#5:914\n78#5,11:929\n91#5:962\n78#5,11:972\n78#5,11:1009\n91#5:1051\n91#5:1057\n78#5,11:1067\n91#5:1107\n78#5,11:1127\n78#5,11:1163\n91#5:1195\n78#5,11:1206\n78#5,11:1265\n78#5,11:1303\n91#5:1336\n91#5:1345\n91#5:1350\n91#5:1355\n78#5,11:1366\n78#5,11:1405\n91#5:1437\n91#5:1442\n456#6,8:719\n464#6,3:733\n456#6,8:755\n464#6,3:769\n456#6,8:791\n464#6,3:805\n456#6,8:827\n464#6,3:841\n467#6,3:864\n467#6,3:869\n25#6:879\n467#6,3:906\n467#6,3:911\n456#6,8:940\n464#6,3:954\n467#6,3:959\n456#6,8:983\n464#6,3:997\n456#6,8:1020\n464#6,3:1034\n467#6,3:1048\n467#6,3:1054\n456#6,8:1078\n464#6,3:1092\n467#6,3:1104\n456#6,8:1138\n464#6,3:1152\n456#6,8:1174\n464#6,3:1188\n467#6,3:1192\n456#6,8:1217\n464#6,3:1231\n456#6,8:1276\n464#6,3:1290\n456#6,8:1314\n464#6,3:1328\n467#6,3:1333\n467#6,3:1342\n467#6,3:1347\n467#6,3:1352\n456#6,8:1377\n464#6,3:1391\n456#6,8:1416\n464#6,3:1430\n467#6,3:1434\n467#6,3:1439\n3737#7,6:727\n3737#7,6:763\n3737#7,6:799\n3737#7,6:835\n3737#7,6:948\n3737#7,6:991\n3737#7,6:1028\n3737#7,6:1086\n3737#7,6:1146\n3737#7,6:1182\n3737#7,6:1225\n3737#7,6:1284\n3737#7,6:1322\n3737#7,6:1385\n3737#7,6:1424\n73#8,7:737\n80#8:772\n74#8,6:810\n80#8:844\n84#8:868\n84#8:910\n74#8,6:966\n80#8:1000\n84#8:1058\n74#8,6:1121\n80#8:1155\n73#8,7:1258\n80#8:1293\n84#8:1346\n84#8:1356\n74#8,6:1360\n80#8:1394\n84#8:1443\n86#9,7:773\n93#9:808\n97#9:873\n87#9,6:923\n93#9:957\n97#9:963\n87#9,6:1003\n93#9:1037\n97#9:1052\n87#9,6:1061\n93#9:1095\n97#9:1108\n87#9,6:1157\n93#9:1191\n97#9:1196\n86#9,7:1296\n93#9:1331\n97#9:1337\n87#9,6:1399\n93#9:1433\n97#9:1438\n1099#10:845\n928#10,6:846\n928#10,6:852\n73#11,4:875\n77#11,20:886\n77#12:964\n77#12:1060\n77#12:1113\n774#13:1109\n865#13,2:1110\n1068#13:1112\n774#13:1235\n865#13,2:1236\n1068#13:1238\n774#13:1239\n865#13,2:1240\n1068#13:1242\n774#13:1243\n865#13,2:1244\n1068#13:1246\n774#13:1247\n865#13,2:1248\n1068#13:1250\n774#13:1251\n865#13,2:1252\n1068#13:1254\n774#13:1255\n865#13,2:1256\n81#14:1444\n81#14:1445\n81#14:1446\n81#14:1447\n*S KotlinDebug\n*F\n+ 1 SportsRunCompose.kt\ncom/heytap/sports/home/compose/SportsRunComposeKt\n*L\n111#1:693,6\n162#1:858,6\n190#1:880,6\n273#1:917,6\n322#1:1039,6\n476#1:1115,6\n118#1:699\n119#1:700\n120#1:701\n139#1:809\n193#1:874\n272#1:916\n286#1:958\n295#1:965\n298#1:1001\n299#1:1002\n321#1:1038\n350#1:1045\n352#1:1046\n357#1:1047\n370#1:1053\n380#1:1059\n390#1:1096\n391#1:1097\n392#1:1098\n399#1:1099\n409#1:1100\n416#1:1101\n417#1:1102\n418#1:1103\n473#1:1114\n486#1:1156\n503#1:1197\n508#1:1198\n510#1:1199\n526#1:1294\n528#1:1295\n532#1:1332\n538#1:1338\n549#1:1339\n551#1:1340\n554#1:1341\n632#1:1357\n633#1:1358\n635#1:1359\n644#1:1395\n652#1:1396\n661#1:1397\n667#1:1398\n115#1:702,6\n115#1:736\n115#1:915\n501#1:1200,6\n501#1:1234\n501#1:1351\n115#1:708,11\n136#1:744,11\n137#1:780,11\n139#1:816,11\n139#1:867\n137#1:872\n136#1:909\n115#1:914\n270#1:929,11\n270#1:962\n295#1:972,11\n296#1:1009,11\n296#1:1051\n295#1:1057\n387#1:1067,11\n387#1:1107\n472#1:1127,11\n484#1:1163,11\n484#1:1195\n501#1:1206,11\n520#1:1265,11\n530#1:1303,11\n530#1:1336\n520#1:1345\n501#1:1350\n472#1:1355\n628#1:1366,11\n663#1:1405,11\n663#1:1437\n628#1:1442\n115#1:719,8\n115#1:733,3\n136#1:755,8\n136#1:769,3\n137#1:791,8\n137#1:805,3\n139#1:827,8\n139#1:841,3\n139#1:864,3\n137#1:869,3\n190#1:879\n136#1:906,3\n115#1:911,3\n270#1:940,8\n270#1:954,3\n270#1:959,3\n295#1:983,8\n295#1:997,3\n296#1:1020,8\n296#1:1034,3\n296#1:1048,3\n295#1:1054,3\n387#1:1078,8\n387#1:1092,3\n387#1:1104,3\n472#1:1138,8\n472#1:1152,3\n484#1:1174,8\n484#1:1188,3\n484#1:1192,3\n501#1:1217,8\n501#1:1231,3\n520#1:1276,8\n520#1:1290,3\n530#1:1314,8\n530#1:1328,3\n530#1:1333,3\n520#1:1342,3\n501#1:1347,3\n472#1:1352,3\n628#1:1377,8\n628#1:1391,3\n663#1:1416,8\n663#1:1430,3\n663#1:1434,3\n628#1:1439,3\n115#1:727,6\n136#1:763,6\n137#1:799,6\n139#1:835,6\n270#1:948,6\n295#1:991,6\n296#1:1028,6\n387#1:1086,6\n472#1:1146,6\n484#1:1182,6\n501#1:1225,6\n520#1:1284,6\n530#1:1322,6\n628#1:1385,6\n663#1:1424,6\n136#1:737,7\n136#1:772\n139#1:810,6\n139#1:844\n139#1:868\n136#1:910\n295#1:966,6\n295#1:1000\n295#1:1058\n472#1:1121,6\n472#1:1155\n520#1:1258,7\n520#1:1293\n520#1:1346\n472#1:1356\n628#1:1360,6\n628#1:1394\n628#1:1443\n137#1:773,7\n137#1:808\n137#1:873\n270#1:923,6\n270#1:957\n270#1:963\n296#1:1003,6\n296#1:1037\n296#1:1052\n387#1:1061,6\n387#1:1095\n387#1:1108\n484#1:1157,6\n484#1:1191\n484#1:1196\n530#1:1296,7\n530#1:1331\n530#1:1337\n663#1:1399,6\n663#1:1433\n663#1:1438\n142#1:845\n143#1:846,6\n152#1:852,6\n190#1:875,4\n190#1:886,20\n293#1:964\n386#1:1060\n457#1:1113\n443#1:1109\n443#1:1110,2\n445#1:1112\n513#1:1235\n513#1:1236,2\n513#1:1238\n514#1:1239\n514#1:1240,2\n514#1:1242\n515#1:1243\n515#1:1244,2\n515#1:1246\n516#1:1247\n516#1:1248,2\n516#1:1250\n517#1:1251\n517#1:1252,2\n517#1:1254\n518#1:1255\n518#1:1256,2\n105#1:1444\n112#1:1445\n457#1:1446\n458#1:1447\n*E\n"})
/* loaded from: classes7.dex */
public final class SportsRunComposeKt {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 SportsRunCompose.kt\ncom/heytap/sports/home/compose/SportsRunComposeKt\n*L\n1#1,328:1\n513#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((MetadataUnit) t2).getStartTimestamp()), Long.valueOf(((MetadataUnit) t).getStartTimestamp()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 SportsRunCompose.kt\ncom/heytap/sports/home/compose/SportsRunComposeKt\n*L\n1#1,328:1\n514#2:329\n*E\n"})
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((MetadataUnit) t2).getStartTimestamp()), Long.valueOf(((MetadataUnit) t).getStartTimestamp()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 SportsRunCompose.kt\ncom/heytap/sports/home/compose/SportsRunComposeKt\n*L\n1#1,328:1\n515#2:329\n*E\n"})
    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((MetadataUnit) t2).getStartTimestamp()), Long.valueOf(((MetadataUnit) t).getStartTimestamp()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 SportsRunCompose.kt\ncom/heytap/sports/home/compose/SportsRunComposeKt\n*L\n1#1,328:1\n516#2:329\n*E\n"})
    public static final class d<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((MetadataUnit) t2).getStartTimestamp()), Long.valueOf(((MetadataUnit) t).getStartTimestamp()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 SportsRunCompose.kt\ncom/heytap/sports/home/compose/SportsRunComposeKt\n*L\n1#1,328:1\n517#2:329\n*E\n"})
    public static final class e<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((MetadataUnit) t2).getStartTimestamp()), Long.valueOf(((MetadataUnit) t).getStartTimestamp()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class f implements Function1<ConstrainScope, Unit> {
        public static final f i = new f();

        public final void a(ConstrainScope constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            VerticalAnchorable.DefaultImpls.m4720linkToVpY3zN4$default(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            VerticalAnchorable.DefaultImpls.m4720linkToVpY3zN4$default(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class g implements Function0<Unit> {
        public final /* synthetic */ Function0<Unit> i;

        public g(Function0<Unit> function0) {
            this.i = function0;
        }

        public final void a() {
            this.i.invoke();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class h implements Function0<Unit> {
        public final /* synthetic */ Function0<Unit> i;

        public h(Function0<Unit> function0) {
            this.i = function0;
        }

        public final void a() {
            this.i.invoke();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSportsRunCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportsRunCompose.kt\ncom/heytap/sports/home/compose/SportsRunComposeKt$RunHeadCard$1$1$2$5$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,692:1\n154#2:693\n*S KotlinDebug\n*F\n+ 1 SportsRunCompose.kt\ncom/heytap/sports/home/compose/SportsRunComposeKt$RunHeadCard$1$1$2$5$1\n*L\n230#1:693\n*E\n"})
    public static final class i implements Function1<ConstrainScope, Unit> {
        public final /* synthetic */ ConstrainedLayoutReference i;

        public i(ConstrainedLayoutReference constrainedLayoutReference) {
            this.i = constrainedLayoutReference;
        }

        public final void a(ConstrainScope constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            VerticalAnchorable.DefaultImpls.m4720linkToVpY3zN4$default(constrainAs.getEnd(), this.i.getStart(), Dp.m4370constructorimpl(32), 0.0f, 4, null);
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(constrainAs.getTop(), this.i.getTop(), 0.0f, 0.0f, 6, null);
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(constrainAs.getBottom(), this.i.getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class j implements Function0<Unit> {
        public final /* synthetic */ Function0<Unit> i;

        public j(Function0<Unit> function0) {
            this.i = function0;
        }

        public final void a() {
            this.i.invoke();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSportsRunCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportsRunCompose.kt\ncom/heytap/sports/home/compose/SportsRunComposeKt$RunHeadCard$1$1$2$8$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,692:1\n154#2:693\n*S KotlinDebug\n*F\n+ 1 SportsRunCompose.kt\ncom/heytap/sports/home/compose/SportsRunComposeKt$RunHeadCard$1$1$2$8$1\n*L\n252#1:693\n*E\n"})
    public static final class k implements Function1<ConstrainScope, Unit> {
        public final /* synthetic */ ConstrainedLayoutReference i;

        public k(ConstrainedLayoutReference constrainedLayoutReference) {
            this.i = constrainedLayoutReference;
        }

        public final void a(ConstrainScope constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            VerticalAnchorable.DefaultImpls.m4720linkToVpY3zN4$default(constrainAs.getStart(), this.i.getEnd(), Dp.m4370constructorimpl(32), 0.0f, 4, null);
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(constrainAs.getTop(), this.i.getTop(), 0.0f, 0.0f, 6, null);
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(constrainAs.getBottom(), this.i.getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 SportsRunCompose.kt\ncom/heytap/sports/home/compose/SportsRunComposeKt\n*L\n1#1,328:1\n446#2:329\n*E\n"})
    public static final class l<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((MetadataUnit) t2).getStartTimestamp()), Long.valueOf(((MetadataUnit) t).getStartTimestamp()));
        }
    }

    public static final Boolean A(State<Boolean> state) {
        return state.getValue();
    }

    public static final Unit B(String str) {
        pqc.a().a("moduleid", 2).a("position1", 2).a("position2", 3).a("sport_card_name", str).b();
        if (iln.b()) {
            u1.c().a("/sports/RecordStatisticsListPage").withInt("KEY_INTENT_SPORT_TYPE", 100).withInt("KEY_INTENT_DEFAULT_TAB", 3).navigation();
        }
        return Unit.INSTANCE;
    }

    public static final Unit C(SportsHomeViewModel sportsHomeViewModel, Function0 function0, Function0 function02, Function0 function03, int i2, Composer composer, int i3) {
        y(sportsHomeViewModel, function0, function02, function03, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void D(final MutableState<Integer> mutableState, Composer composer, final int i2) {
        int i3;
        Modifier modifierM558paddingqDBjuR0$default;
        Composer composerStartRestartGroup = composer.startRestartGroup(-2000461202);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(mutableState) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i3 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2000461202, i3, -1, "com.heytap.sports.home.compose.SportModeRadioGroup (SportsRunCompose.kt:291)");
            }
            Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            final List listListOf = CollectionsKt.listOf((Object[]) new Integer[]{2, 10});
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM558paddingqDBjuR0$default2 = PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(24), Dp.m4370constructorimpl(18), 0.0f, 9, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Vertical top = arrangement.getTop();
            Alignment.Companion companion2 = Alignment.INSTANCE;
            int i4 = 0;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default2);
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
            float f2 = 32;
            Modifier modifierM605sizeVpY3zN4 = SizeKt.m605sizeVpY3zN4(companion, Dp.m4370constructorimpl(100), Dp.m4370constructorimpl(f2));
            Context context2 = context;
            Modifier modifierM201backgroundbw27NRU = BackgroundKt.m201backgroundbw27NRU(modifierM605sizeVpY3zN4, ColorKt.Color(4281809471L), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f2)));
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), companion2.getTop(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM201backgroundbw27NRU);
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
            composerStartRestartGroup.startReplaceGroup(-2064797967);
            int size = listListOf.size();
            final int i5 = 0;
            while (i5 < size) {
                Painter painterPainterResource = PainterResources_androidKt.painterResource(((Number) listListOf.get(i5)).intValue() == 2 ? mutableState.getValue().intValue() == ((Number) listListOf.get(i5)).intValue() ? R$drawable.sports_home_icon_outdoor_selected : R$drawable.sports_home_icon_outdoor : mutableState.getValue().intValue() == ((Number) listListOf.get(i5)).intValue() ? R$drawable.sports_home_icon_indoor_selected : R$drawable.sports_home_icon_indoor, composerStartRestartGroup, i4);
                ContentScale inside = ContentScale.INSTANCE.getInside();
                Modifier modifierM605sizeVpY3zN42 = SizeKt.m605sizeVpY3zN4(Modifier.INSTANCE, Dp.m4370constructorimpl(50), Dp.m4370constructorimpl(f2));
                final Context context3 = context2;
                int i6 = ((14 & i3) == 4 ? 1 : i4) | (composerStartRestartGroup.changed(i5) ? 1 : 0) | (composerStartRestartGroup.changedInstance(context3) ? 1 : 0);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (i6 != 0 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.u2l
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SportsRunComposeKt.E(mutableState, listListOf, i5, context3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                Modifier modifierM236clickableXHw0xAI$default = ClickableKt.m236clickableXHw0xAI$default(modifierM605sizeVpY3zN42, false, null, null, (Function0) objRememberedValue, 7, null);
                if (((Number) listListOf.get(i5)).intValue() == 2) {
                    float f3 = 2;
                    modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(modifierM236clickableXHw0xAI$default, Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(f3), 0.0f, Dp.m4370constructorimpl(f3), 4, null);
                } else {
                    float f4 = 2;
                    modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(modifierM236clickableXHw0xAI$default, 0.0f, Dp.m4370constructorimpl(f4), Dp.m4370constructorimpl(f4), Dp.m4370constructorimpl(f4), 1, null);
                }
                ColumnScopeInstance columnScopeInstance2 = columnScopeInstance;
                ImageKt.Image(painterPainterResource, (String) null, BackgroundKt.m201backgroundbw27NRU(modifierM558paddingqDBjuR0$default, ColorKt.Color(mutableState.getValue().intValue() == ((Number) listListOf.get(i5)).intValue() ? 4287027230L : 0L), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(28))), (Alignment) null, inside, 0.0f, (ColorFilter) null, composerStartRestartGroup, 24624, 104);
                i5++;
                i4 = 0;
                columnScopeInstance = columnScopeInstance2;
                i3 = i3;
                listListOf = listListOf;
                context2 = context3;
            }
            ColumnScopeInstance columnScopeInstance3 = columnScopeInstance;
            int i7 = i4;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            Integer numE = fuf.e(mutableState.getValue().intValue());
            Intrinsics.checkNotNull(numE);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(numE.intValue(), composerStartRestartGroup, i7), columnScopeInstance3.align(PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m4370constructorimpl(9), 0.0f, 0.0f, 13, null), Alignment.INSTANCE.getCenterHorizontally()), ColorKt.Color$default(1.0f, 1.0f, 1.0f, 0.54f, null, 16, null), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getW400(), wyk.e(i7, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 200064, 0, 130960);
            composerStartRestartGroup = composerStartRestartGroup;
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.l2l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SportsRunComposeKt.F(mutableState, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit E(MutableState mutableState, List list, int i2, Context context) {
        mutableState.setValue(list.get(i2));
        hnh.m("preference_sport").B("sports_key_running_mode", ((Number) list.get(i2)).intValue() == 2 ? context.getString(R$string.sports_key_running_outdoor) : context.getString(R$string.sports_key_running_indoor));
        pqc.a().a("moduleid", 2).a("position1", 2).a("position2", Integer.valueOf(((Number) mutableState.getValue()).intValue() == 2 ? 1 : 2)).a("sport_card_name", context.getString(R$string.sports_index_tab_running)).b();
        return Unit.INSTANCE;
    }

    public static final Unit F(MutableState mutableState, int i2, Composer composer, int i3) {
        D(mutableState, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final long G(long j2) {
        return ColorKt.Color(j2);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Triple<Integer, String, String> H(List<MetadataUnit> list, Context context) throws Resources.NotFoundException {
        int i2;
        String quantityString;
        String strA = zpk.INSTANCE.a(list.get(0).getType(), context);
        double value = list.get(0).getValue();
        BigDecimal bigDecimal = new BigDecimal(value);
        RoundingMode roundingMode = RoundingMode.DOWN;
        BigDecimal scale = bigDecimal.setScale(1, roundingMode);
        String str = "\u202a" + d3d.b(scale.doubleValue(), 1) + "\u202c";
        switch (list.get(0).getType()) {
            case 600010:
                i2 = R$drawable.sports_areobic_te_icon;
                break;
            case 600011:
                i2 = R$drawable.sports_vo2_max_icon;
                break;
            case 600012:
                Resources resources = context.getResources();
                if (resources != null) {
                    int i3 = (int) value;
                    String quantityString2 = resources.getQuantityString(R$plurals.sports_running_power_unit, i3, c3d.h(i3));
                    str = quantityString2 == null ? "" : quantityString2;
                    i2 = R$drawable.sports_avg_power_icon;
                    break;
                }
            case 600013:
                strA = context.getString(R$string.sports_running_posture_touchdown_time);
                Intrinsics.checkNotNullExpressionValue(strA, "getString(...)");
                Resources resources2 = context.getResources();
                if (resources2 != null) {
                    int i4 = (int) value;
                    String quantityString3 = resources2.getQuantityString(R$plurals.sports_unit_ms, i4, c3d.h(i4));
                    str = quantityString3 == null ? "" : quantityString3;
                    i2 = R$drawable.sports_avg_stance_icon;
                    break;
                }
            case 600014:
                strA = context.getString(R$string.sports_running_posture_vertical_amplitude_card_title);
                Intrinsics.checkNotNullExpressionValue(strA, "getString(...)");
                double dDoubleValue = new BigDecimal(value / 10).setScale(1, roundingMode).doubleValue();
                Resources resources3 = context.getResources();
                str = (resources3 == null || (quantityString = resources3.getQuantityString(R$plurals.sports_unit_cm, (int) dDoubleValue, d3d.b(dDoubleValue, 1))) == null) ? "" : quantityString;
                i2 = R$drawable.sports_avg_vertical_icon;
                break;
            default:
                str = "\u202a" + d3d.b(scale.doubleValue(), 1) + "\u202c";
                i2 = R$drawable.sports_areobic_te_icon;
                break;
        }
        return new Triple<>(Integer.valueOf(i2), strA, str);
    }

    public static final boolean I(List<MetadataUnit> list) {
        if (list.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((MetadataUnit) obj).getValue() > AudioStats.AUDIO_AMPLITUDE_NONE) {
                arrayList.add(obj);
            }
        }
        if (!CollectionsKt.sortedWith(arrayList, new l()).isEmpty()) {
            return true;
        }
        f2b.o("HighOrderItem", "dataList is Empty");
        return false;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void l(@NotNull final LiveData<RunningHighOrderBean> liveData, @Nullable Composer composer, final int i2) throws Resources.NotFoundException {
        double d2;
        char c2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        char c3 = 3;
        boolean z = true;
        Intrinsics.checkNotNullParameter(liveData, "liveData");
        Composer composerStartRestartGroup = composer.startRestartGroup(106326788);
        int currentMarker = composerStartRestartGroup.getCurrentMarker();
        int i3 = (i2 & 6) == 0 ? (composerStartRestartGroup.changedInstance(liveData) ? 4 : 2) | i2 : i2;
        if ((i3 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(106326788, i3, -1, "com.heytap.sports.home.compose.HighOrderCard (SportsRunCompose.kt:455)");
            }
            LiveData<NearUIConfig.Status> liveDataP = com.heytap.health.base.resposiveui.config.a.m((Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext())).p();
            Intrinsics.checkNotNullExpressionValue(liveDataP, "getUiStatus(...)");
            State stateObserveAsState = LiveDataAdapterKt.observeAsState(liveDataP, composerStartRestartGroup, 0);
            State stateObserveAsState2 = LiveDataAdapterKt.observeAsState(liveData, new RunningHighOrderBean(null, null, null, null, null, 31, null), composerStartRestartGroup, i3 & 14);
            List<MetadataUnit> listA = n(stateObserveAsState2).a();
            List<MetadataUnit> listE = n(stateObserveAsState2).e();
            List<MetadataUnit> listB = n(stateObserveAsState2).b();
            List<MetadataUnit> listC = n(stateObserveAsState2).c();
            List<MetadataUnit> listD = n(stateObserveAsState2).d();
            if (I(listA) || I(listE) || I(listB) || I(listC) || I(listD)) {
                composerStartRestartGroup.startReplaceGroup(-2103670607);
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(27), 0.0f, 0.0f, 13, null);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                Composer.Companion companion2 = Composer.INSTANCE;
                if (objRememberedValue == companion2.getEmpty()) {
                    objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue;
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == companion2.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.o2l
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SportsRunComposeKt.o();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                Modifier modifierM234clickableO2vRcR0$default = ClickableKt.m234clickableO2vRcR0$default(modifierM558paddingqDBjuR0$default, mutableInteractionSource, null, false, null, null, (Function0) objRememberedValue2, 28, null);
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
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM234clickableO2vRcR0$default);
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
                composerStartRestartGroup.startReplaceGroup(-817817343);
                float f2 = 24;
                Modifier modifierM558paddingqDBjuR0$default2 = PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(f2), 0.0f, Dp.m4370constructorimpl(f2), 0.0f, 10, null);
                composerStartRestartGroup.startReplaceableGroup(693286680);
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), companion3.getTop(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor2 = companion4.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default2);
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
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.sports_running_highorder, composerStartRestartGroup, 0), RowScope.weight$default(RowScopeInstance.INSTANCE, companion, 1.0f, false, 2, null), ColorResources_androidKt.colorResource(R$color.sports_home_card_title, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 131024);
                composerStartRestartGroup = composerStartRestartGroup;
                ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.sports_icon_index_statistics_gray_arr, composerStartRestartGroup, 0), "", hw0.b(SizeKt.wrapContentWidth$default(companion, null, false, 3, null)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                float f3 = 16;
                float f4 = 0.0f;
                Modifier modifierM554padding3ABfNKs = PaddingKt.m554padding3ABfNKs(BackgroundKt.m201backgroundbw27NRU(SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(10), Dp.m4370constructorimpl(f3), 0.0f, 8, null), 0.0f, 1, null), null, false, 3, null), ColorResources_androidKt.colorResource(R$color.sports_step_card_view_bg, composerStartRestartGroup, 0), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f3))), Dp.m4370constructorimpl(f3));
                composerStartRestartGroup.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion3.getTopStart(), false, composerStartRestartGroup, 0);
                int i4 = -1323940314;
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor3 = companion4.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierM554padding3ABfNKs);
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
                composerStartRestartGroup.startReplaceGroup(-957291444);
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = listA.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    d2 = AudioStats.AUDIO_AMPLITUDE_NONE;
                    if (!zHasNext) {
                        break;
                    }
                    Object next = it.next();
                    if (((MetadataUnit) next).getValue() > AudioStats.AUDIO_AMPLITUDE_NONE) {
                        arrayList.add(next);
                    }
                }
                List listSortedWith = CollectionsKt.sortedWith(arrayList, new a());
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listE) {
                    if (((MetadataUnit) obj).getValue() > AudioStats.AUDIO_AMPLITUDE_NONE) {
                        arrayList2.add(obj);
                    }
                }
                List listSortedWith2 = CollectionsKt.sortedWith(arrayList2, new b());
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : listB) {
                    if (((MetadataUnit) obj2).getValue() > AudioStats.AUDIO_AMPLITUDE_NONE) {
                        arrayList3.add(obj2);
                    }
                }
                List listSortedWith3 = CollectionsKt.sortedWith(arrayList3, new c());
                ArrayList arrayList4 = new ArrayList();
                for (Object obj3 : listC) {
                    char c4 = c3;
                    if (((MetadataUnit) obj3).getValue() > AudioStats.AUDIO_AMPLITUDE_NONE) {
                        arrayList4.add(obj3);
                    }
                    c3 = c4;
                }
                char c5 = c3;
                List listSortedWith4 = CollectionsKt.sortedWith(arrayList4, new d());
                ArrayList arrayList5 = new ArrayList();
                for (Object obj4 : listD) {
                    double d3 = d2;
                    if (((MetadataUnit) obj4).getValue() > d3) {
                        arrayList5.add(obj4);
                    }
                    d2 = d3;
                }
                List listSortedWith5 = CollectionsKt.sortedWith(arrayList5, new e());
                List[] listArr = new List[5];
                listArr[0] = listSortedWith;
                listArr[1] = listSortedWith2;
                char c6 = 2;
                listArr[2] = listSortedWith3;
                listArr[c5] = listSortedWith4;
                listArr[4] = listSortedWith5;
                List listListOf = CollectionsKt.listOf((Object[]) listArr);
                ArrayList arrayList6 = new ArrayList();
                for (Object obj5 : listListOf) {
                    if (!((List) obj5).isEmpty()) {
                        arrayList6.add(obj5);
                    }
                }
                if (arrayList6.isEmpty()) {
                    composerStartRestartGroup.endToMarker(currentMarker);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        function2 = new Function2() { // from class: com.oplus.aiunit.vision.p2l
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj6, Object obj7) {
                                return SportsRunComposeKt.p(liveData, i2, (Composer) obj6, ((Integer) obj7).intValue());
                            }
                        };
                        scopeUpdateScopeEndRestartGroup.updateScope(function2);
                    }
                    return;
                }
                composerStartRestartGroup.startReplaceableGroup(-483455358);
                Modifier.Companion companion5 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion6 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor4 = companion6.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(companion5);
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
                Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyColumnMeasurePolicy2, companion6.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap4, companion6.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = companion6.getSetCompositeKeyHash();
                if (composerM1583constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                    composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                    composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                }
                function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                if (m(stateObserveAsState) == NearUIConfig.Status.UNFOLD) {
                    composerStartRestartGroup.startReplaceGroup(-45236254);
                    float f5 = 14;
                    Modifier modifierM558paddingqDBjuR0$default3 = PaddingKt.m558paddingqDBjuR0$default(BackgroundKt.m201backgroundbw27NRU(ColumnScope.weight$default(columnScopeInstance2, companion5, 1.0f, false, 2, null), ColorResources_androidKt.colorResource(R$color.sports_home_advance_item_bg, composerStartRestartGroup, 0), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(12))), 0.0f, Dp.m4370constructorimpl(f5), 0.0f, Dp.m4370constructorimpl(f5), 5, null);
                    int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0, arrayList6.size() - 1, 2);
                    if (progressionLastElement >= 0) {
                        int i5 = 0;
                        while (true) {
                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                            composerStartRestartGroup.startReplaceableGroup(693286680);
                            Modifier.Companion companion7 = Modifier.INSTANCE;
                            char c7 = c6;
                            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
                            composerStartRestartGroup.startReplaceableGroup(i4);
                            int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                            CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            ComposeUiNode.Companion companion8 = ComposeUiNode.INSTANCE;
                            Function0<ComposeUiNode> constructor5 = companion8.getConstructor();
                            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf5 = LayoutKt.modifierMaterializerOf(companion7);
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
                            boolean z2 = z;
                            Updater.m1590setimpl(composerM1583constructorimpl5, measurePolicyRowMeasurePolicy2, companion8.getSetMeasurePolicy());
                            Updater.m1590setimpl(composerM1583constructorimpl5, currentCompositionLocalMap5, companion8.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = companion8.getSetCompositeKeyHash();
                            if (composerM1583constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                                composerM1583constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                                composerM1583constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                            }
                            function3ModifierMaterializerOf5.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                            composerStartRestartGroup.startReplaceableGroup(2058660585);
                            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                            r((List) arrayList6.get(i5), modifierM558paddingqDBjuR0$default3, composerStartRestartGroup, 0);
                            float f6 = 8;
                            BoxKt.Box(SizeKt.m608width3ABfNKs(companion7, Dp.m4370constructorimpl(f6)), composerStartRestartGroup, 6);
                            if (i5 < arrayList6.size() - 1) {
                                composerStartRestartGroup.startReplaceGroup(-1530673513);
                                r((List) arrayList6.get(i5 + 1), modifierM558paddingqDBjuR0$default3, composerStartRestartGroup, 0);
                                composerStartRestartGroup.endReplaceGroup();
                            } else {
                                composerStartRestartGroup.startReplaceGroup(-49372598);
                                BoxKt.Box(RowScope.weight$default(rowScopeInstance, companion7, 1.0f, false, 2, null), composerStartRestartGroup, 0);
                                composerStartRestartGroup.endReplaceGroup();
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endNode();
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endReplaceableGroup();
                            int i6 = i5 + 2;
                            if (i6 < arrayList6.size()) {
                                composerStartRestartGroup.startReplaceGroup(-44290196);
                                BoxKt.Box(SizeKt.m589height3ABfNKs(companion7, Dp.m4370constructorimpl(f6)), composerStartRestartGroup, 6);
                            } else {
                                composerStartRestartGroup.startReplaceGroup(-66433775);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            if (i5 == progressionLastElement) {
                                break;
                            }
                            i5 = i6;
                            c6 = c7;
                            z = z2;
                            i4 = -1323940314;
                        }
                    }
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    int i7 = 1;
                    composerStartRestartGroup.startReplaceGroup(-44114240);
                    int size = arrayList6.size();
                    int i8 = 0;
                    while (i8 < size) {
                        List list = (List) arrayList6.get(i8);
                        Modifier.Companion companion9 = Modifier.INSTANCE;
                        float f7 = 14;
                        r(list, PaddingKt.m558paddingqDBjuR0$default(BackgroundKt.m201backgroundbw27NRU(SizeKt.fillMaxWidth$default(companion9, f4, i7, null), ColorResources_androidKt.colorResource(R$color.sports_home_advance_item_bg, composerStartRestartGroup, 0), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(12))), 0.0f, Dp.m4370constructorimpl(f7), 0.0f, Dp.m4370constructorimpl(f7), 5, null), composerStartRestartGroup, 0);
                        if (i8 != arrayList6.size() - 1) {
                            composerStartRestartGroup.startReplaceGroup(-43473780);
                            BoxKt.Box(SizeKt.m589height3ABfNKs(companion9, Dp.m4370constructorimpl(8)), composerStartRestartGroup, 6);
                            composerStartRestartGroup.endReplaceGroup();
                            c2 = 19729;
                        } else {
                            c2 = 19729;
                            composerStartRestartGroup.startReplaceGroup(-66433775);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        i7 = 1;
                        i8++;
                        f4 = 0.0f;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                }
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-2122628130);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.oplus.aiunit.vision.q2l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj6, Object obj7) {
                    return SportsRunComposeKt.q(liveData, i2, (Composer) obj6, ((Integer) obj7).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    public static final NearUIConfig.Status m(State<? extends NearUIConfig.Status> state) {
        return state.getValue();
    }

    public static final RunningHighOrderBean n(State<RunningHighOrderBean> state) {
        return state.getValue();
    }

    public static final Unit o() {
        u1.c().a("/sports/SportHighOrderActivity").withInt("sportMode", 100).navigation();
        return Unit.INSTANCE;
    }

    public static final Unit p(LiveData liveData, int i2, Composer composer, int i3) throws Resources.NotFoundException {
        l(liveData, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit q(LiveData liveData, int i2, Composer composer, int i3) throws Resources.NotFoundException {
        l(liveData, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void r(final List<MetadataUnit> list, final Modifier modifier, Composer composer, final int i2) throws Resources.NotFoundException {
        int i3;
        Painter painterPainterResource;
        Composer composerStartRestartGroup = composer.startRestartGroup(627361318);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(627361318, i3, -1, "com.heytap.sports.home.compose.HighOrderItem (SportsRunCompose.kt:384)");
            }
            Triple<Integer, String, String> tripleH = H(list, (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext()));
            composerStartRestartGroup.startReplaceableGroup(693286680);
            Arrangement.Horizontal start = Arrangement.INSTANCE.getStart();
            Alignment.Companion companion = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(start, companion.getTop(), composerStartRestartGroup, 0);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            Modifier.Companion companion3 = Modifier.INSTANCE;
            float f2 = 16;
            float f3 = 26;
            ImageKt.Image(PainterResources_androidKt.painterResource(tripleH.getFirst().intValue(), composerStartRestartGroup, 0), "", rowScopeInstance.align(SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion3, Dp.m4370constructorimpl(f2), 0.0f, 0.0f, 0.0f, 14, null), Dp.m4370constructorimpl(f3)), Dp.m4370constructorimpl(f3)), companion.getCenterVertically()), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
            TextKt.m1514Text4IGK_g(tripleH.getSecond(), rowScopeInstance.align(RowScope.weight$default(rowScopeInstance, PaddingKt.m558paddingqDBjuR0$default(companion3, Dp.m4370constructorimpl(10), 0.0f, 0.0f, 0.0f, 14, null), 1.0f, false, 2, null), companion.getCenterVertically()), ColorResources_androidKt.colorResource(R$color.sports_color_black, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 131024);
            TextKt.m1514Text4IGK_g(tripleH.getThird(), rowScopeInstance.align(PaddingKt.m558paddingqDBjuR0$default(companion3, 0.0f, 0.0f, Dp.m4370constructorimpl(4), 0.0f, 11, null), companion.getCenterVertically()), ColorResources_androidKt.colorResource(R$color.sports_home_record_date, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 0, 131056);
            composerStartRestartGroup = composerStartRestartGroup;
            Modifier modifierAlign = rowScopeInstance.align(SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion3, 0.0f, 0.0f, Dp.m4370constructorimpl(f2), 0.0f, 11, null), Dp.m4370constructorimpl(f2)), Dp.m4370constructorimpl(f2)), companion.getCenterVertically());
            if (list.size() == 2) {
                composerStartRestartGroup.startReplaceGroup(1879439144);
                double value = list.get(0).getValue() - list.get(1).getValue();
                if (value > AudioStats.AUDIO_AMPLITUDE_NONE) {
                    composerStartRestartGroup.startReplaceGroup(1879595849);
                    painterPainterResource = PainterResources_androidKt.painterResource(R$drawable.sports_highorder_up, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else if (value < AudioStats.AUDIO_AMPLITUDE_NONE) {
                    composerStartRestartGroup.startReplaceGroup(1879707015);
                    painterPainterResource = PainterResources_androidKt.painterResource(R$drawable.sports_highorder_down, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(1879801348);
                    painterPainterResource = PainterResources_androidKt.painterResource(R$drawable.sports_highorder_unchang, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                }
                ImageKt.Image(painterPainterResource, "", modifierAlign, (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1030475229);
                BoxKt.Box(modifierAlign, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.r2l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SportsRunComposeKt.s(list, modifier, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit s(List list, Modifier modifier, int i2, Composer composer, int i3) throws Resources.NotFoundException {
        r(list, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void t(final Function0<Unit> function0, Composer composer, final int i2) {
        int i3;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(791432055);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i3 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(791432055, i3, -1, "com.heytap.sports.home.compose.MoreLayout (SportsRunCompose.kt:268)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(9), 0.0f, 0.0f, 13, null);
            boolean z = (i3 & 14) == 4;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.s2l
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SportsRunComposeKt.u(function0);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Modifier modifierM236clickableXHw0xAI$default = ClickableKt.m236clickableXHw0xAI$default(modifierM558paddingqDBjuR0$default, false, null, null, (Function0) objRememberedValue, 7, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM236clickableXHw0xAI$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.sports_cumulative_running, composerStartRestartGroup, 0), (Modifier) null, G(2583691263L), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ConfigPackage.FRAME_SIZE_4, 0, 131058);
            ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.sports_icon_index_statistics_white_arr, composer2, 0), "", hw0.b(PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(2), 0.0f, 0.0f, 0.0f, 14, null)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer2, 48, 120);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.t2l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SportsRunComposeKt.v(function0, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit u(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit v(Function0 function0, int i2, Composer composer, int i3) {
        t(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void w(@NotNull final LiveData<List<TrackMetadataStat>> liveData, @Nullable Composer composer, final int i2) {
        Intrinsics.checkNotNullParameter(liveData, "liveData");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1748340900);
        if ((i2 & 1) == 0 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1748340900, i2, -1, "com.heytap.sports.home.compose.PalaceCard (SportsRunCompose.kt:376)");
            }
            BoxKt.Box(SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m4370constructorimpl(0)), composerStartRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.n2l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SportsRunComposeKt.x(liveData, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit x(LiveData liveData, int i2, Composer composer, int i3) {
        w(liveData, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void y(@NotNull final SportsHomeViewModel model, @NotNull final Function0<Unit> startClickBlock, @NotNull final Function0<Unit> settingClickBlock, @NotNull final Function0<Unit> goalClickBlock, @Nullable Composer composer, final int i2) {
        int i3;
        Painter painterPainterResource;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(startClickBlock, "startClickBlock");
        Intrinsics.checkNotNullParameter(settingClickBlock, "settingClickBlock");
        Intrinsics.checkNotNullParameter(goalClickBlock, "goalClickBlock");
        Composer composerStartRestartGroup = composer.startRestartGroup(2020805253);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(model) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(startClickBlock) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(settingClickBlock) ? 256 : 128;
        }
        if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(goalClickBlock) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2020805253, i3, -1, "com.heytap.sports.home.compose.RunHeadCard (SportsRunCompose.kt:103)");
            }
            Long lZ = z(LiveDataAdapterKt.observeAsState(model.P(), 0L, composerStartRestartGroup, 48));
            Intrinsics.checkNotNullExpressionValue(lZ, "RunHeadCard$lambda$0(...)");
            String strS = yyk.s(lZ.longValue());
            int i4 = Intrinsics.areEqual(hnh.m("preference_sport").t("sports_key_running_mode"), StringResources_androidKt.stringResource(R$string.sports_key_running_indoor, composerStartRestartGroup, 0)) ? 10 : 2;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Integer.valueOf(i4), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            State stateObserveAsState = LiveDataAdapterKt.observeAsState(model.z0(), composerStartRestartGroup, 0);
            model.P0(((Number) mutableState.getValue()).intValue());
            Modifier.Companion companion2 = Modifier.INSTANCE;
            float f2 = 16;
            Modifier modifierClip = ClipKt.clip(PaddingKt.m558paddingqDBjuR0$default(SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(companion2, 0.0f, 1, null), Dp.m4370constructorimpl(240)), Dp.m4370constructorimpl(f2), 0.0f, Dp.m4370constructorimpl(f2), 0.0f, 10, null), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f2)));
            composerStartRestartGroup.startReplaceableGroup(733328855);
            Alignment.Companion companion3 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion3.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierClip);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion4.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion4.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            if (((Number) mutableState.getValue()).intValue() == 2) {
                composerStartRestartGroup.startReplaceGroup(798093480);
                painterPainterResource = PainterResources_androidKt.painterResource(R$drawable.sports_running_outdoors_bg, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(798189642);
                painterPainterResource = PainterResources_androidKt.painterResource(R$drawable.sports_running_indoor_bg, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            ImageKt.Image(painterPainterResource, "", SizeKt.fillMaxSize$default(companion2, 0.0f, 1, null), (Alignment) null, ContentScale.INSTANCE.getCrop(), 0.0f, (ColorFilter) null, composerStartRestartGroup, 25008, 104);
            composerStartRestartGroup.startMovableGroup(-944075219, A(stateObserveAsState));
            String strC = cwk.INSTANCE.c();
            composerStartRestartGroup.endMovableGroup();
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            Arrangement arrangement = Arrangement.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion3.getStart(), composerStartRestartGroup, 0);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion4.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion4.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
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
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(companion2, Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(24), 0.0f, 0.0f, 12, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion3.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor4 = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyColumnMeasurePolicy2, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap4, companion4.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = companion4.getSetCompositeKeyHash();
            if (composerM1583constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
            }
            function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            Modifier modifierWrapContentSize$default = SizeKt.wrapContentSize$default(companion2, null, false, 3, null);
            AnnotatedString.Builder builder = new AnnotatedString.Builder(0, 1, null);
            long sp = TextUnitKt.getSp(36);
            Color.Companion companion5 = Color.INSTANCE;
            int iPushStyle = builder.pushStyle(new SpanStyle(companion5.m2096getWhite0d7_KjU(), sp, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamilyKt.FontFamily(FontKt.m3963FontYpTlLL0$default(R$font.oplussans_data_medium, null, 0, 0, 14, null)), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65500, (DefaultConstructorMarker) null));
            try {
                Intrinsics.checkNotNull(strS);
                builder.append(strS);
                Unit unit = Unit.INSTANCE;
                builder.pop(iPushStyle);
                iPushStyle = builder.pushStyle(new SpanStyle(companion5.m2096getWhite0d7_KjU(), TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65532, (DefaultConstructorMarker) null));
                try {
                    builder.append(strC);
                    builder.pop(iPushStyle);
                    TextKt.m1515TextIbK3jfQ(builder.toAnnotatedString(), modifierWrapContentSize$default, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, composerStartRestartGroup, 48, 0, 262140);
                    final String strStringResource = StringResources_androidKt.stringResource(R$string.sports_index_tab_running, composerStartRestartGroup, 0);
                    boolean zChanged = composerStartRestartGroup.changed(strStringResource);
                    Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (zChanged || objRememberedValue2 == companion.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.k2l
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SportsRunComposeKt.B(strStringResource);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    t((Function0) objRememberedValue2, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    BoxKt.Box(RowScope.weight$default(rowScopeInstance, companion2, 1.0f, false, 2, null), composerStartRestartGroup, 0);
                    D(mutableState, composerStartRestartGroup, 6);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    BoxKt.Box(ColumnScope.weight$default(columnScopeInstance, companion2, 1.0f, false, 2, null), composerStartRestartGroup, 0);
                    Modifier modifierM558paddingqDBjuR0$default2 = PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion2, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, Dp.m4370constructorimpl(20), 7, null);
                    composerStartRestartGroup.startReplaceableGroup(-270267587);
                    composerStartRestartGroup.startReplaceableGroup(-3687241);
                    Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == companion.getEmpty()) {
                        objRememberedValue3 = new Measurer();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    final Measurer measurer = (Measurer) objRememberedValue3;
                    composerStartRestartGroup.startReplaceableGroup(-3687241);
                    Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == companion.getEmpty()) {
                        objRememberedValue4 = new ConstraintLayoutScope();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    final ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objRememberedValue4;
                    composerStartRestartGroup.startReplaceableGroup(-3687241);
                    Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == companion.getEmpty()) {
                        objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    Pair<MeasurePolicy, Function0<Unit>> pairRememberConstraintLayoutMeasurePolicy = ConstraintLayoutKt.rememberConstraintLayoutMeasurePolicy(257, constraintLayoutScope, (MutableState<Boolean>) objRememberedValue5, measurer, composerStartRestartGroup, 4544);
                    composerStartRestartGroup = composerStartRestartGroup;
                    MeasurePolicy measurePolicyComponent1 = pairRememberConstraintLayoutMeasurePolicy.component1();
                    final Function0<Unit> function0Component2 = pairRememberConstraintLayoutMeasurePolicy.component2();
                    final int i5 = 6;
                    LayoutKt.MultiMeasureLayout(SemanticsModifierKt.semantics$default(modifierM558paddingqDBjuR0$default2, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.heytap.sports.home.compose.SportsRunComposeKt$RunHeadCard$lambda$21$lambda$20$$inlined$ConstraintLayout$1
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
                    }, 1, null), ComposableLambdaKt.composableLambda(composerStartRestartGroup, -819894182, true, new Function2<Composer, Integer, Unit>() { // from class: com.heytap.sports.home.compose.SportsRunComposeKt$RunHeadCard$lambda$21$lambda$20$$inlined$ConstraintLayout$2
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
                        public final void invoke(@Nullable Composer composer2, int i6) {
                            if (((i6 & 11) ^ 2) == 0 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                            constraintLayoutScope.reset();
                            ConstraintLayoutScope constraintLayoutScope2 = constraintLayoutScope;
                            composer2.startReplaceGroup(1210019594);
                            ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope2.createRefs();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent3 = constrainedLayoutReferencesCreateRefs.component3();
                            Modifier.Companion companion6 = Modifier.INSTANCE;
                            Modifier modifierM201backgroundbw27NRU = BackgroundKt.m201backgroundbw27NRU(SizeKt.m603size3ABfNKs(companion6, Dp.m4370constructorimpl(72)), ColorKt.Color(4281809471L), RoundedCornerShapeKt.getCircleShape());
                            Object objRememberedValue6 = composer2.rememberedValue();
                            Composer.Companion companion7 = Composer.INSTANCE;
                            if (objRememberedValue6 == companion7.getEmpty()) {
                                objRememberedValue6 = SportsRunComposeKt.f.i;
                                composer2.updateRememberedValue(objRememberedValue6);
                            }
                            Modifier modifierConstrainAs = constraintLayoutScope2.constrainAs(modifierM201backgroundbw27NRU, constrainedLayoutReferenceComponent1, (Function1) objRememberedValue6);
                            boolean zChanged2 = composer2.changed(startClickBlock);
                            Object objRememberedValue7 = composer2.rememberedValue();
                            if (zChanged2 || objRememberedValue7 == companion7.getEmpty()) {
                                objRememberedValue7 = new SportsRunComposeKt.g(startClickBlock);
                                composer2.updateRememberedValue(objRememberedValue7);
                            }
                            Modifier modifierF = AnimateButtonClickModifierKt.f(modifierConstrainAs, null, (Function0) objRememberedValue7, 1, null);
                            Alignment.Companion companion8 = Alignment.INSTANCE;
                            Alignment center = companion8.getCenter();
                            composer2.startReplaceableGroup(733328855);
                            MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(center, false, composer2, 6);
                            composer2.startReplaceableGroup(-1323940314);
                            int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            CompositionLocalMap currentCompositionLocalMap5 = composer2.getCurrentCompositionLocalMap();
                            ComposeUiNode.Companion companion9 = ComposeUiNode.INSTANCE;
                            Function0<ComposeUiNode> constructor5 = companion9.getConstructor();
                            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf5 = LayoutKt.modifierMaterializerOf(modifierF);
                            if (composer2.getApplier() == null) {
                                ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor5);
                            } else {
                                composer2.useNode();
                            }
                            Composer composerM1583constructorimpl5 = Updater.m1583constructorimpl(composer2);
                            Updater.m1590setimpl(composerM1583constructorimpl5, measurePolicyRememberBoxMeasurePolicy2, companion9.getSetMeasurePolicy());
                            Updater.m1590setimpl(composerM1583constructorimpl5, currentCompositionLocalMap5, companion9.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = companion9.getSetCompositeKeyHash();
                            if (composerM1583constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                                composerM1583constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                                composerM1583constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                            }
                            function3ModifierMaterializerOf5.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
                            composer2.startReplaceableGroup(2058660585);
                            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                            ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.sports_home_icon_go, composer2, 0), "", (Modifier) null, (Alignment) null, ContentScale.INSTANCE.getCrop(), 0.0f, (ColorFilter) null, composer2, 24624, 108);
                            composer2.endReplaceableGroup();
                            composer2.endNode();
                            composer2.endReplaceableGroup();
                            composer2.endReplaceableGroup();
                            float f3 = 56;
                            Modifier modifierM603size3ABfNKs = SizeKt.m603size3ABfNKs(companion6, Dp.m4370constructorimpl(f3));
                            boolean zChanged3 = composer2.changed(settingClickBlock);
                            Object objRememberedValue8 = composer2.rememberedValue();
                            if (zChanged3 || objRememberedValue8 == companion7.getEmpty()) {
                                objRememberedValue8 = new SportsRunComposeKt.h(settingClickBlock);
                                composer2.updateRememberedValue(objRememberedValue8);
                            }
                            Modifier modifierM201backgroundbw27NRU2 = BackgroundKt.m201backgroundbw27NRU(AnimateButtonClickModifierKt.f(modifierM603size3ABfNKs, null, (Function0) objRememberedValue8, 1, null), ColorKt.Color(4281809471L), RoundedCornerShapeKt.getCircleShape());
                            boolean zChanged4 = composer2.changed(constrainedLayoutReferenceComponent1);
                            Object objRememberedValue9 = composer2.rememberedValue();
                            if (zChanged4 || objRememberedValue9 == companion7.getEmpty()) {
                                objRememberedValue9 = new SportsRunComposeKt.i(constrainedLayoutReferenceComponent1);
                                composer2.updateRememberedValue(objRememberedValue9);
                            }
                            Modifier modifierConstrainAs2 = constraintLayoutScope2.constrainAs(modifierM201backgroundbw27NRU2, constrainedLayoutReferenceComponent2, (Function1) objRememberedValue9);
                            Alignment center2 = companion8.getCenter();
                            composer2.startReplaceableGroup(733328855);
                            MeasurePolicy measurePolicyRememberBoxMeasurePolicy3 = BoxKt.rememberBoxMeasurePolicy(center2, false, composer2, 6);
                            composer2.startReplaceableGroup(-1323940314);
                            int currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            CompositionLocalMap currentCompositionLocalMap6 = composer2.getCurrentCompositionLocalMap();
                            Function0<ComposeUiNode> constructor6 = companion9.getConstructor();
                            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf6 = LayoutKt.modifierMaterializerOf(modifierConstrainAs2);
                            if (composer2.getApplier() == null) {
                                ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor6);
                            } else {
                                composer2.useNode();
                            }
                            Composer composerM1583constructorimpl6 = Updater.m1583constructorimpl(composer2);
                            Updater.m1590setimpl(composerM1583constructorimpl6, measurePolicyRememberBoxMeasurePolicy3, companion9.getSetMeasurePolicy());
                            Updater.m1590setimpl(composerM1583constructorimpl6, currentCompositionLocalMap6, companion9.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = companion9.getSetCompositeKeyHash();
                            if (composerM1583constructorimpl6.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                                composerM1583constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                                composerM1583constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash6);
                            }
                            function3ModifierMaterializerOf6.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
                            composer2.startReplaceableGroup(2058660585);
                            ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.sports_home_icon_settings, composer2, 0), "", (Modifier) null, (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer2, 48, 124);
                            composer2.endReplaceableGroup();
                            composer2.endNode();
                            composer2.endReplaceableGroup();
                            composer2.endReplaceableGroup();
                            Modifier modifierM603size3ABfNKs2 = SizeKt.m603size3ABfNKs(companion6, Dp.m4370constructorimpl(f3));
                            boolean zChanged5 = composer2.changed(goalClickBlock);
                            Object objRememberedValue10 = composer2.rememberedValue();
                            if (zChanged5 || objRememberedValue10 == companion7.getEmpty()) {
                                objRememberedValue10 = new SportsRunComposeKt.j(goalClickBlock);
                                composer2.updateRememberedValue(objRememberedValue10);
                            }
                            Modifier modifierM201backgroundbw27NRU3 = BackgroundKt.m201backgroundbw27NRU(AnimateButtonClickModifierKt.f(modifierM603size3ABfNKs2, null, (Function0) objRememberedValue10, 1, null), ColorKt.Color(4281809471L), RoundedCornerShapeKt.getCircleShape());
                            boolean zChanged6 = composer2.changed(constrainedLayoutReferenceComponent1);
                            Object objRememberedValue11 = composer2.rememberedValue();
                            if (zChanged6 || objRememberedValue11 == companion7.getEmpty()) {
                                objRememberedValue11 = new SportsRunComposeKt.k(constrainedLayoutReferenceComponent1);
                                composer2.updateRememberedValue(objRememberedValue11);
                            }
                            Modifier modifierConstrainAs3 = constraintLayoutScope2.constrainAs(modifierM201backgroundbw27NRU3, constrainedLayoutReferenceComponent3, (Function1) objRememberedValue11);
                            Alignment center3 = companion8.getCenter();
                            composer2.startReplaceableGroup(733328855);
                            MeasurePolicy measurePolicyRememberBoxMeasurePolicy4 = BoxKt.rememberBoxMeasurePolicy(center3, false, composer2, 6);
                            composer2.startReplaceableGroup(-1323940314);
                            int currentCompositeKeyHash7 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            CompositionLocalMap currentCompositionLocalMap7 = composer2.getCurrentCompositionLocalMap();
                            Function0<ComposeUiNode> constructor7 = companion9.getConstructor();
                            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf7 = LayoutKt.modifierMaterializerOf(modifierConstrainAs3);
                            if (composer2.getApplier() == null) {
                                ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor7);
                            } else {
                                composer2.useNode();
                            }
                            Composer composerM1583constructorimpl7 = Updater.m1583constructorimpl(composer2);
                            Updater.m1590setimpl(composerM1583constructorimpl7, measurePolicyRememberBoxMeasurePolicy4, companion9.getSetMeasurePolicy());
                            Updater.m1590setimpl(composerM1583constructorimpl7, currentCompositionLocalMap7, companion9.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = companion9.getSetCompositeKeyHash();
                            if (composerM1583constructorimpl7.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl7.rememberedValue(), Integer.valueOf(currentCompositeKeyHash7))) {
                                composerM1583constructorimpl7.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash7));
                                composerM1583constructorimpl7.apply(Integer.valueOf(currentCompositeKeyHash7), setCompositeKeyHash7);
                            }
                            function3ModifierMaterializerOf7.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
                            composer2.startReplaceableGroup(2058660585);
                            ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.sports_home_icon_goal, composer2, 0), "", (Modifier) null, (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer2, 48, 124);
                            composer2.endReplaceableGroup();
                            composer2.endNode();
                            composer2.endReplaceableGroup();
                            composer2.endReplaceableGroup();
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
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } finally {
                }
            } finally {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.m2l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SportsRunComposeKt.C(model, startClickBlock, settingClickBlock, goalClickBlock, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Long z(State<Long> state) {
        return state.getValue();
    }
}
