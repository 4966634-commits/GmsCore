package com.heytap.sports.recommend.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ImageView;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.DarkThemeKt;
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
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.RotateKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.Hyphens;
import androidx.compose.ui.text.style.LineBreak;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.WavUtil;
import androidx.profileinstaller.ProfileVerifier;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.ui.dialog.HealthAlertDialogBuilder;
import com.heytap.health.ui.R$color;
import com.heytap.sporthealth.blib.compose.modifier.AnimateButtonClickModifierKt;
import com.heytap.sports.recommend.R$drawable;
import com.heytap.sports.recommend.R$string;
import com.heytap.sports.recommend.bean.HealthCell;
import com.heytap.sports.recommend.bean.HealthStatus;
import com.heytap.sports.recommend.bean.HealthStatusId;
import com.heytap.sports.recommend.bean.MenstrualStatusV2;
import com.heytap.sports.recommend.bean.MotionHealthStatus;
import com.heytap.sports.recommend.bean.MotionPostSportsStatus;
import com.heytap.sports.recommend.bean.SportCellInfo;
import com.heytap.sports.recommend.bean.SportWorkingInfo;
import com.heytap.sports.recommend.ui.DataShowKt;
import com.heytap.sports.recommend.viewmodel.RecommendDataVM;
import com.heytap.sportwatch.proto.RecommendProto;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.bw2;
import com.oplus.aiunit.vision.euf;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.jre;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.v15;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.wrc;
import com.oplus.aiunit.vision.x53;
import com.oplus.aiunit.vision.z45;
import com.support.dialog.R$layout;
import com.support.dialog.R$style;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0005\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u001f\u0010\n\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\r\u001a\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012\u001a!\u0010\u0015\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0014\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a'\u0010\u001b\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u00002\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0019\u0010\u001d\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\b\u001d\u0010\u0004\u001a=\u0010$\u001a\u0014\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00190\"2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010!\u001a\u00020\u0019¢\u0006\u0004\b$\u0010%\u001aS\u0010.\u001a\u00020\u00022\b\b\u0002\u0010'\u001a\u00020&2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u00132\u0006\u0010(\u001a\u00020#2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00020,H\u0003¢\u0006\u0004\b.\u0010/\"\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020#0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00063"}, d2 = {"Lcom/heytap/sports/recommend/bean/HealthStatus;", "healthData", "", "i0", "(Lcom/heytap/sports/recommend/bean/HealthStatus;Landroidx/compose/runtime/Composer;I)V", "m0", "Landroid/content/Context;", "context", "Landroid/view/View;", "view", "y0", "(Landroid/content/Context;Landroid/view/View;)V", "v0", "(Landroid/content/Context;)V", "Lcom/heytap/sports/recommend/ui/UploadSelectedData;", "uploadSelectedData", "", "t0", "(Lcom/heytap/sports/recommend/ui/UploadSelectedData;)[B", "", "expanded", "I", "(Lcom/heytap/sports/recommend/bean/HealthStatus;ZLandroidx/compose/runtime/Composer;I)V", "data", "", "Landroidx/compose/ui/graphics/Color;", "colors", "q0", "(Lcom/heytap/sports/recommend/bean/HealthStatus;Ljava/util/List;Landroidx/compose/runtime/Composer;I)V", "M", "Lcom/heytap/sports/recommend/bean/MotionHealthStatus;", "mainStatus", "isRisk", "defaultIconColor", "Lkotlin/Triple;", "", "u0", "(Lcom/heytap/sports/recommend/bean/MotionHealthStatus;Ljava/lang/Boolean;J)Lkotlin/Triple;", "Landroidx/compose/ui/Modifier;", "modifier", "icon", "", DBHealthReviewPlan.TITLE, "subtitle", "Lkotlin/Function0;", "onClick", "f0", "(Landroidx/compose/ui/Modifier;Lcom/heytap/sports/recommend/bean/MotionHealthStatus;Ljava/lang/Boolean;ILjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "recommendGoalResIds", "recommend_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDataShow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataShow.kt\ncom/heytap/sports/recommend/ui/DataShowKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 10 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 11 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 12 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 13 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,797:1\n1225#2,6:798\n1225#2,6:804\n1225#2,6:810\n1225#2,6:891\n1225#2,6:897\n1225#2,6:1066\n1225#2,6:1190\n1225#2,6:1196\n1225#2,6:1202\n1225#2,6:1208\n1225#2,6:1214\n1225#2,6:1220\n1225#2,6:1312\n154#3:816\n154#3:817\n154#3:853\n154#3:889\n154#3:890\n154#3:937\n154#3:1065\n154#3:1072\n154#3:1137\n154#3:1138\n154#3:1226\n154#3:1262\n154#3:1310\n154#3:1311\n154#3:1318\n154#3:1354\n154#3:1389\n154#3:1395\n154#3:1443\n68#4,6:818\n74#4:852\n69#4,5:903\n74#4:936\n78#4:942\n78#4:952\n68#4,6:989\n74#4:1023\n78#4:1028\n69#4,5:1355\n74#4:1388\n78#4:1394\n78#5,11:824\n78#5,11:860\n78#5,11:908\n91#5:941\n91#5:946\n91#5:951\n78#5,11:960\n78#5,11:995\n91#5:1027\n78#5,11:1036\n91#5:1076\n91#5:1081\n78#5,11:1104\n91#5:1142\n78#5,11:1155\n91#5:1187\n78#5,11:1232\n78#5,11:1268\n91#5:1302\n91#5:1308\n78#5,11:1325\n78#5,11:1360\n91#5:1393\n78#5,11:1402\n91#5:1434\n91#5:1439\n78#5,11:1450\n91#5:1482\n456#6,8:835\n464#6,3:849\n456#6,8:871\n464#6,3:885\n456#6,8:919\n464#6,3:933\n467#6,3:938\n467#6,3:943\n467#6,3:948\n456#6,8:971\n464#6,3:985\n456#6,8:1006\n464#6,3:1020\n467#6,3:1024\n456#6,8:1047\n464#6,3:1061\n467#6,3:1073\n467#6,3:1078\n456#6,8:1115\n464#6,3:1129\n467#6,3:1139\n456#6,8:1166\n464#6,3:1180\n467#6,3:1184\n456#6,8:1243\n464#6,3:1257\n456#6,8:1279\n464#6,3:1293\n467#6,3:1299\n467#6,3:1305\n456#6,8:1336\n464#6,3:1350\n456#6,8:1371\n464#6,3:1385\n467#6,3:1390\n456#6,8:1413\n464#6,3:1427\n467#6,3:1431\n467#6,3:1436\n456#6,8:1461\n464#6,3:1475\n467#6,3:1479\n3737#7,6:843\n3737#7,6:879\n3737#7,6:927\n3737#7,6:979\n3737#7,6:1014\n3737#7,6:1055\n3737#7,6:1123\n3737#7,6:1174\n3737#7,6:1251\n3737#7,6:1287\n3737#7,6:1344\n3737#7,6:1379\n3737#7,6:1421\n3737#7,6:1469\n74#8,6:854\n80#8:888\n84#8:947\n74#8,6:1098\n80#8:1132\n84#8:1143\n75#8,5:1227\n80#8:1260\n84#8:1309\n74#8,6:1396\n80#8:1430\n84#8:1435\n74#8,6:1444\n80#8:1478\n84#8:1483\n86#9,7:953\n93#9:988\n86#9,7:1029\n93#9:1064\n97#9:1077\n97#9:1082\n86#9,7:1148\n93#9:1183\n97#9:1188\n88#9,5:1263\n93#9:1296\n97#9:1303\n87#9,6:1319\n93#9:1353\n97#9:1440\n1563#10:1083\n1634#10,3:1084\n1011#10,2:1091\n1878#10,2:1093\n1869#10,2:1095\n1880#10:1097\n1563#10:1133\n1634#10,3:1134\n774#10:1144\n865#10,2:1145\n1869#10:1261\n1869#10,2:1297\n1870#10:1304\n1011#10,2:1484\n37#11:1087\n36#11,3:1088\n1#12:1147\n77#13:1189\n77#13:1441\n77#13:1442\n*S KotlinDebug\n*F\n+ 1 DataShow.kt\ncom/heytap/sports/recommend/ui/DataShowKt\n*L\n118#1:798,6\n127#1:804,6\n132#1:810,6\n180#1:891,6\n181#1:897,6\n230#1:1066,6\n533#1:1190,6\n552#1:1196,6\n568#1:1202,6\n585#1:1208,6\n604#1:1214,6\n620#1:1220,6\n733#1:1312,6\n139#1:816\n143#1:817\n169#1:853\n172#1:889\n174#1:890\n192#1:937\n228#1:1065\n245#1:1072\n411#1:1137\n420#1:1138\n633#1:1226\n638#1:1262\n730#1:1310\n731#1:1311\n734#1:1318\n744#1:1354\n752#1:1389\n757#1:1395\n791#1:1443\n140#1:818,6\n140#1:852\n175#1:903,5\n175#1:936\n175#1:942\n140#1:952\n206#1:989,6\n206#1:1023\n206#1:1028\n742#1:1355,5\n742#1:1388\n742#1:1394\n140#1:824,11\n168#1:860,11\n175#1:908,11\n175#1:941\n168#1:946\n140#1:951\n203#1:960,11\n206#1:995,11\n206#1:1027\n215#1:1036,11\n215#1:1076\n203#1:1081\n391#1:1104,11\n391#1:1142\n482#1:1155,11\n482#1:1187\n631#1:1232,11\n636#1:1268,11\n636#1:1302\n631#1:1308\n728#1:1325,11\n742#1:1360,11\n742#1:1393\n759#1:1402,11\n759#1:1434\n728#1:1439\n790#1:1450,11\n790#1:1482\n140#1:835,8\n140#1:849,3\n168#1:871,8\n168#1:885,3\n175#1:919,8\n175#1:933,3\n175#1:938,3\n168#1:943,3\n140#1:948,3\n203#1:971,8\n203#1:985,3\n206#1:1006,8\n206#1:1020,3\n206#1:1024,3\n215#1:1047,8\n215#1:1061,3\n215#1:1073,3\n203#1:1078,3\n391#1:1115,8\n391#1:1129,3\n391#1:1139,3\n482#1:1166,8\n482#1:1180,3\n482#1:1184,3\n631#1:1243,8\n631#1:1257,3\n636#1:1279,8\n636#1:1293,3\n636#1:1299,3\n631#1:1305,3\n728#1:1336,8\n728#1:1350,3\n742#1:1371,8\n742#1:1385,3\n742#1:1390,3\n759#1:1413,8\n759#1:1427,3\n759#1:1431,3\n728#1:1436,3\n790#1:1461,8\n790#1:1475,3\n790#1:1479,3\n140#1:843,6\n168#1:879,6\n175#1:927,6\n203#1:979,6\n206#1:1014,6\n215#1:1055,6\n391#1:1123,6\n482#1:1174,6\n631#1:1251,6\n636#1:1287,6\n728#1:1344,6\n742#1:1379,6\n759#1:1421,6\n790#1:1469,6\n168#1:854,6\n168#1:888\n168#1:947\n391#1:1098,6\n391#1:1132\n391#1:1143\n631#1:1227,5\n631#1:1260\n631#1:1309\n759#1:1396,6\n759#1:1430\n759#1:1435\n790#1:1444,6\n790#1:1478\n790#1:1483\n203#1:953,7\n203#1:988\n215#1:1029,7\n215#1:1064\n215#1:1077\n203#1:1082\n482#1:1148,7\n482#1:1183\n482#1:1188\n636#1:1263,5\n636#1:1296\n636#1:1303\n728#1:1319,6\n728#1:1353\n728#1:1440\n300#1:1083\n300#1:1084,3\n345#1:1091,2\n353#1:1093,2\n355#1:1095,2\n353#1:1097\n402#1:1133\n402#1:1134,3\n446#1:1144\n446#1:1145,2\n635#1:1261\n640#1:1297,2\n635#1:1304\n319#1:1484,2\n300#1:1087\n300#1:1088,3\n505#1:1189\n785#1:1441\n789#1:1442\n*E\n"})
/* loaded from: classes7.dex */
public final class DataShowKt {

    @NotNull
    public static final List<Integer> a = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R$string.recommend_setting_1_health), Integer.valueOf(R$string.recommend_setting_1_fat_loss), Integer.valueOf(R$string.recommend_setting_1_sleep), Integer.valueOf(R$string.recommend_setting_1_physical_fitness)});

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0016*\u0001\u0000\b\u008a\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001a\u0010\u000fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u0017\u0010\u001f¨\u0006 "}, d2 = {"com/heytap/sports/recommend/ui/DataShowKt$a", "", "", "icon", "", DBHealthReviewPlan.TITLE, "subtitle", "", "isRisk", "Lkotlin/Function0;", "", "onClick", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lkotlin/jvm/functions/Function0;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "Ljava/lang/String;", "d", "c", "Ljava/lang/Boolean;", "e", "()Ljava/lang/Boolean;", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.recommend.ui.DataShowKt$a, reason: from toString */
    public static final /* data */ class DataIconInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int icon;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String title;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String subtitle;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Boolean isRisk;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final Function0<Unit> onClick;

        public DataIconInfo(int i, String title, String subtitle, Boolean bool, Function0<Unit> onClick) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(onClick, "onClick");
            this.icon = i;
            this.title = title;
            this.subtitle = subtitle;
            this.isRisk = bool;
            this.onClick = onClick;
        }

        /* renamed from: a, reason: from getter */
        public final int getIcon() {
            return this.icon;
        }

        public final Function0<Unit> b() {
            return this.onClick;
        }

        /* renamed from: c, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        /* renamed from: d, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: e, reason: from getter */
        public final Boolean getIsRisk() {
            return this.isRisk;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DataIconInfo)) {
                return false;
            }
            DataIconInfo dataIconInfo = (DataIconInfo) other;
            return this.icon == dataIconInfo.icon && Intrinsics.areEqual(this.title, dataIconInfo.title) && Intrinsics.areEqual(this.subtitle, dataIconInfo.subtitle) && Intrinsics.areEqual(this.isRisk, dataIconInfo.isRisk) && Intrinsics.areEqual(this.onClick, dataIconInfo.onClick);
        }

        public int hashCode() {
            int iHashCode = ((((Integer.hashCode(this.icon) * 31) + this.title.hashCode()) * 31) + this.subtitle.hashCode()) * 31;
            Boolean bool = this.isRisk;
            return ((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31) + this.onClick.hashCode();
        }

        public String toString() {
            return "DataIconInfo(icon=" + this.icon + ", title=" + this.title + ", subtitle=" + this.subtitle + ", isRisk=" + this.isRisk + ", onClick=" + this.onClick + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MotionHealthStatus.values().length];
            try {
                iArr[MotionHealthStatus.REAL_POOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MotionHealthStatus.POOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MotionHealthStatus.NORMAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MotionHealthStatus.GOOD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MotionHealthStatus.EXCELLENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 DataShow.kt\ncom/heytap/sports/recommend/ui/DataShowKt\n*L\n1#1,328:1\n345#2:329\n*E\n"})
    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Integer.valueOf(((UserAnswer) t).getQuestionId()), Integer.valueOf(((UserAnswer) t2).getQuestionId()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 DataShow.kt\ncom/heytap/sports/recommend/ui/DataShowKt\n*L\n1#1,328:1\n319#2:329\n*E\n"})
    public static final class d<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Integer.valueOf(((UserAnswer) t).getQuestionId()), Integer.valueOf(((UserAnswer) t2).getQuestionId()));
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void I(final HealthStatus healthStatus, final boolean z, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-523758081);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(healthStatus) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-523758081, i2, -1, "com.heytap.sports.recommend.ui.DataContent (DataShow.kt:387)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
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
            v15.Companion companion2 = v15.INSTANCE;
            String strH = companion2.h(healthStatus);
            if (strH == null || healthStatus == null) {
                composerStartRestartGroup.startReplaceGroup(-75853995);
                strH = StringResources_androidKt.stringResource(R$string.recommend_device_data_sync_3, composerStartRestartGroup, 0);
            } else {
                composerStartRestartGroup.startReplaceGroup(-91069043);
            }
            composerStartRestartGroup.endReplaceGroup();
            if ((healthStatus != null ? healthStatus.getHealth() : null) == MotionHealthStatus.H_NULL && (healthStatus.getAfterMotion() == null || healthStatus.getAfterMotion() == MotionPostSportsStatus.P_NULL)) {
                composerStartRestartGroup.startReplaceGroup(-75599051);
                strH = StringResources_androidKt.stringResource(R$string.recommend_device_data_sync_3, composerStartRestartGroup, 0);
            } else {
                composerStartRestartGroup.startReplaceGroup(-91069043);
            }
            composerStartRestartGroup.endReplaceGroup();
            String str = strH;
            List listB = v15.Companion.b(companion2, healthStatus != null ? healthStatus.getHealth() : null, 0L, 2, null);
            List arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listB, 10));
            Iterator it = listB.iterator();
            while (it.hasNext()) {
                arrayList.add(Color.m2049boximpl(ColorKt.Color(((Number) it.next()).longValue())));
            }
            if ((healthStatus != null ? healthStatus.getHealth() : null) == null || healthStatus.getHealth() == MotionHealthStatus.H_NULL) {
                composerStartRestartGroup.startReplaceGroup(-75326716);
                int i3 = R$color.lib_ui_black;
                arrayList = CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorResources_androidKt.colorResource(i3, composerStartRestartGroup, 0)), Color.m2049boximpl(ColorResources_androidKt.colorResource(i3, composerStartRestartGroup, 0))});
            } else {
                composerStartRestartGroup.startReplaceGroup(-91069043);
            }
            composerStartRestartGroup.endReplaceGroup();
            q0(healthStatus, arrayList, composerStartRestartGroup, i2 & 14);
            Modifier.Companion companion3 = Modifier.INSTANCE;
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion3, Dp.m4370constructorimpl(4)), composerStartRestartGroup, 6);
            TextKt.m1514Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(R$color.lib_ui_black, composerStartRestartGroup, 0), 0.54f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(14), FontWeight.INSTANCE.getW500(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), composerStartRestartGroup, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion3, Dp.m4370constructorimpl(16)), composerStartRestartGroup, 6);
            AnimatedVisibilityKt.AnimatedVisibility(columnScopeInstance, z, (Modifier) null, EnterExitTransitionKt.expandVertically$default(AnimationSpecKt.tween$default(300, 0, null, 6, null), null, false, null, 14, null).plus(EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(300, 0, null, 6, null), 0.0f, 2, null)), EnterExitTransitionKt.shrinkVertically$default(AnimationSpecKt.tween$default(300, 0, null, 6, null), null, false, null, 14, null).plus(EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(300, 0, null, 6, null), 0.0f, 2, null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-1622120115, true, new Function3() { // from class: com.oplus.aiunit.vision.o15
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return DataShowKt.J(healthStatus, (AnimatedVisibilityScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i2 & 112) | 1600518, 18);
            AnimatedVisibilityKt.AnimatedVisibility(columnScopeInstance, !z, (Modifier) null, EnterExitTransitionKt.expandVertically$default(AnimationSpecKt.tween$default(300, 0, null, 6, null), null, false, null, 14, null).plus(EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(300, 0, null, 6, null), 0.0f, 2, null)), EnterExitTransitionKt.shrinkVertically$default(AnimationSpecKt.tween$default(300, 0, null, 6, null), null, false, null, 14, null).plus(EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(300, 0, null, 6, null), 0.0f, 2, null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-286420220, true, new Function3() { // from class: com.oplus.aiunit.vision.p15
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return DataShowKt.K(healthStatus, (AnimatedVisibilityScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 1600518, 18);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.q15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DataShowKt.L(healthStatus, z, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit J(HealthStatus healthStatus, AnimatedVisibilityScope AnimatedVisibility, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1622120115, i, -1, "com.heytap.sports.recommend.ui.DataContent.<anonymous>.<anonymous> (DataShow.kt:426)");
        }
        M(healthStatus, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit K(HealthStatus healthStatus, AnimatedVisibilityScope AnimatedVisibility, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-286420220, i, -1, "com.heytap.sports.recommend.ui.DataContent.<anonymous>.<anonymous> (DataShow.kt:434)");
        }
        bw2.Q(healthStatus, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    public static final Unit L(HealthStatus healthStatus, boolean z, int i, Composer composer, int i2) {
        I(healthStatus, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void M(final HealthStatus healthStatus, Composer composer, final int i) {
        final HealthCell healthCell;
        final HealthCell healthCell2;
        final HealthCell healthCell3;
        HealthCell healthCell4;
        final HealthCell healthCell5;
        final HealthCell healthCell6;
        MotionHealthStatus health;
        MotionHealthStatus motionHealthStatus;
        List<HealthCell> dataCell;
        Object next;
        List<HealthCell> dataCell2;
        Object next2;
        List<HealthCell> dataCell3;
        Object next3;
        List<HealthCell> dataCell4;
        Object next4;
        List<HealthCell> dataCell5;
        Object next5;
        List<HealthCell> dataCell6;
        Object next6;
        Composer composerStartRestartGroup = composer.startRestartGroup(1200034251);
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(healthStatus) ? 4 : 2) | i : i;
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1200034251, i2, -1, "com.heytap.sports.recommend.ui.DataIcon (DataShow.kt:503)");
            }
            final Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            MotionHealthStatus motionHealthStatus2 = null;
            if (healthStatus == null || (dataCell6 = healthStatus.getDataCell()) == null) {
                healthCell = null;
            } else {
                Iterator<T> it = dataCell6.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next6 = it.next();
                        if (((HealthCell) next6).getHealthId() == HealthStatusId.MENSTRUAL_CELL) {
                            break;
                        }
                    } else {
                        next6 = null;
                        break;
                    }
                }
                healthCell = (HealthCell) next6;
            }
            if (healthStatus == null || (dataCell5 = healthStatus.getDataCell()) == null) {
                healthCell2 = null;
            } else {
                Iterator<T> it2 = dataCell5.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next5 = it2.next();
                        if (((HealthCell) next5).getHealthId() == HealthStatusId.SLEEP_CELL) {
                            break;
                        }
                    } else {
                        next5 = null;
                        break;
                    }
                }
                healthCell2 = (HealthCell) next5;
            }
            if (healthStatus == null || (dataCell4 = healthStatus.getDataCell()) == null) {
                healthCell3 = null;
            } else {
                Iterator<T> it3 = dataCell4.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        next4 = it3.next();
                        if (((HealthCell) next4).getHealthId() == HealthStatusId.HRV_CELL) {
                            break;
                        }
                    } else {
                        next4 = null;
                        break;
                    }
                }
                healthCell3 = (HealthCell) next4;
            }
            if (healthStatus == null || (dataCell3 = healthStatus.getDataCell()) == null) {
                healthCell4 = null;
            } else {
                Iterator<T> it4 = dataCell3.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        next3 = it4.next();
                        if (((HealthCell) next3).getHealthId() == HealthStatusId.BASE_CELL) {
                            break;
                        }
                    } else {
                        next3 = null;
                        break;
                    }
                }
                healthCell4 = (HealthCell) next3;
            }
            if (healthStatus == null || (dataCell2 = healthStatus.getDataCell()) == null) {
                healthCell5 = null;
            } else {
                Iterator<T> it5 = dataCell2.iterator();
                while (true) {
                    if (it5.hasNext()) {
                        next2 = it5.next();
                        if (((HealthCell) next2).getHealthId() == HealthStatusId.MOTION_CELL) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                healthCell5 = (HealthCell) next2;
            }
            if (healthStatus == null || (dataCell = healthStatus.getDataCell()) == null) {
                healthCell6 = null;
            } else {
                Iterator<T> it6 = dataCell.iterator();
                while (true) {
                    if (it6.hasNext()) {
                        next = it6.next();
                        if (((HealthCell) next).getHealthId() == HealthStatusId.PRESS_CELL) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                healthCell6 = (HealthCell) next;
            }
            ArrayList arrayList = new ArrayList();
            if (healthCell != null) {
                composerStartRestartGroup.startReplaceGroup(-2113256936);
                String strStringResource = StringResources_androidKt.stringResource(v15.INSTANCE.i(MenstrualStatusV2.values()[healthCell.getHealthLevel().ordinal()]), composerStartRestartGroup, 0);
                int i3 = R$drawable.recommend_menstrual_icon;
                String strStringResource2 = StringResources_androidKt.stringResource(R$string.recommend_menstrual_state_title, composerStartRestartGroup, 0);
                Boolean bool = Boolean.FALSE;
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(healthCell) | composerStartRestartGroup.changedInstance(context);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.t15
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DataShowKt.N(context, healthCell);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                arrayList.add(new DataIconInfo(i3, strStringResource2, strStringResource, bool, (Function0) objRememberedValue));
            } else {
                composerStartRestartGroup.startReplaceGroup(-1106569769);
            }
            composerStartRestartGroup.endReplaceGroup();
            v15.Companion companion = v15.INSTANCE;
            Pair<Integer, Boolean> pairL = companion.l(healthCell2);
            int iIntValue = pairL.component1().intValue();
            Boolean boolComponent2 = pairL.component2();
            int i4 = R$drawable.recommend_norm_ic_sleep;
            String strStringResource3 = StringResources_androidKt.stringResource(R$string.recommend_sleep_quality, composerStartRestartGroup, 0);
            String strStringResource4 = StringResources_androidKt.stringResource(iIntValue, composerStartRestartGroup, 0);
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(healthCell2) | composerStartRestartGroup.changedInstance(context);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.u15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DataShowKt.Q(context, healthCell2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            arrayList.add(new DataIconInfo(i4, strStringResource3, strStringResource4, boolComponent2, (Function0) objRememberedValue2));
            Pair<Integer, Boolean> pairK = companion.k(healthCell3);
            int iIntValue2 = pairK.component1().intValue();
            Boolean boolComponent22 = pairK.component2();
            int i5 = R$drawable.recommend_norm_ic_hrv;
            String strStringResource5 = StringResources_androidKt.stringResource(R$string.recommend_sleep_hrv_1, composerStartRestartGroup, 0);
            String strStringResource6 = StringResources_androidKt.stringResource(iIntValue2, composerStartRestartGroup, 0);
            boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(healthCell3) | composerStartRestartGroup.changedInstance(context);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.o05
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DataShowKt.T(context, healthCell3);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            arrayList.add(new DataIconInfo(i5, strStringResource5, strStringResource6, boolComponent22, (Function0) objRememberedValue3));
            final long jColorResource = ColorResources_androidKt.colorResource(com.heytap.health.base.R$color.lib_base_common_background_color, composerStartRestartGroup, 0);
            Pair<Integer, Boolean> pairD = companion.d(healthCell4);
            int iIntValue3 = pairD.component1().intValue();
            Boolean boolComponent23 = pairD.component2();
            int i6 = R$drawable.recommend_norm_ic_base;
            String strStringResource7 = StringResources_androidKt.stringResource(R$string.recommend_base_signs, composerStartRestartGroup, 0);
            String strStringResource8 = StringResources_androidKt.stringResource(iIntValue3, composerStartRestartGroup, 0);
            boolean zChanged = composerStartRestartGroup.changed(jColorResource) | composerStartRestartGroup.changedInstance(healthCell4) | composerStartRestartGroup.changedInstance(healthStatus) | composerStartRestartGroup.changedInstance(context);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                final HealthCell healthCell7 = healthCell4;
                Object obj = new Function0() { // from class: com.oplus.aiunit.vision.p05
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DataShowKt.W(jColorResource, context, healthCell7, healthStatus);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(obj);
                objRememberedValue4 = obj;
            }
            arrayList.add(new DataIconInfo(i6, strStringResource7, strStringResource8, boolComponent23, (Function0) objRememberedValue4));
            Pair<Integer, Boolean> pairM = companion.m(healthCell5);
            int iIntValue4 = pairM.component1().intValue();
            Boolean boolComponent24 = pairM.component2();
            int i7 = R$drawable.recommend_norm_ic_sport;
            String strStringResource9 = StringResources_androidKt.stringResource(R$string.recommend_sport_duration, composerStartRestartGroup, 0);
            String strStringResource10 = StringResources_androidKt.stringResource(iIntValue4, composerStartRestartGroup, 0);
            boolean zChangedInstance4 = composerStartRestartGroup.changedInstance(healthCell5) | composerStartRestartGroup.changedInstance(context);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance4 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function0() { // from class: com.oplus.aiunit.vision.q05
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DataShowKt.Y(context, healthCell5);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            arrayList.add(new DataIconInfo(i7, strStringResource9, strStringResource10, boolComponent24, (Function0) objRememberedValue5));
            Pair<Integer, Boolean> pairJ = companion.j(healthCell6);
            int iIntValue5 = pairJ.component1().intValue();
            Boolean boolComponent25 = pairJ.component2();
            int i8 = R$drawable.recommend_norm_ic_physical_mental;
            String strStringResource11 = StringResources_androidKt.stringResource(R$string.recommend_physical_mental, composerStartRestartGroup, 0);
            String strStringResource12 = StringResources_androidKt.stringResource(iIntValue5, composerStartRestartGroup, 0);
            boolean zChangedInstance5 = composerStartRestartGroup.changedInstance(healthCell6) | composerStartRestartGroup.changedInstance(context);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance5 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = new Function0() { // from class: com.oplus.aiunit.vision.r05
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DataShowKt.b0(context, healthCell6);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            arrayList.add(new DataIconInfo(i8, strStringResource11, strStringResource12, boolComponent25, (Function0) objRememberedValue6));
            List<List> listChunked = CollectionsKt.chunked(arrayList, 2);
            float f = 0.0f;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            float f2 = 8;
            Arrangement.HorizontalOrVertical horizontalOrVerticalM463spacedBy0680j_4 = Arrangement.INSTANCE.m463spacedBy0680j_4(Dp.m4370constructorimpl(f2));
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM463spacedBy0680j_4, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
            int i9 = -1323940314;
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
            int i10 = 0;
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            int i11 = 2058660585;
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(-929188672);
            for (List<DataIconInfo> list : listChunked) {
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f, 1, motionHealthStatus2);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM463spacedBy0680j_42 = Arrangement.INSTANCE.m463spacedBy0680j_4(Dp.m4370constructorimpl(f2));
                composerStartRestartGroup.startReplaceableGroup(693286680);
                char c2 = 6;
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM463spacedBy0680j_42, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
                composerStartRestartGroup.startReplaceableGroup(i9);
                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, i10);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default2);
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
                int i12 = 0;
                function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(i11);
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-527995055);
                for (DataIconInfo dataIconInfo : list) {
                    Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                    if (healthStatus != null) {
                        health = healthStatus.getHealth();
                        motionHealthStatus = motionHealthStatus2;
                    } else {
                        health = motionHealthStatus2;
                        motionHealthStatus = health;
                    }
                    f0(modifierWeight$default, health, dataIconInfo.getIsRisk(), dataIconInfo.getIcon(), dataIconInfo.getTitle(), dataIconInfo.getSubtitle(), dataIconInfo.b(), composerStartRestartGroup, 0, 0);
                    i12 = i12;
                    c2 = c2;
                    motionHealthStatus2 = motionHealthStatus;
                    f2 = f2;
                }
                float f3 = f2;
                MotionHealthStatus motionHealthStatus3 = motionHealthStatus2;
                int i13 = i12;
                composerStartRestartGroup.endReplaceGroup();
                if (list.size() == 1) {
                    composerStartRestartGroup.startReplaceGroup(812485528);
                    SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, i13);
                } else {
                    composerStartRestartGroup.startReplaceGroup(786875622);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                i10 = i13;
                motionHealthStatus2 = motionHealthStatus3;
                f2 = f3;
                i9 = -1323940314;
                i11 = 2058660585;
                f = 0.0f;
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.s05
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return DataShowKt.e0(healthStatus, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit N(Context context, final HealthCell healthCell) {
        RecommendDataPanelFragment recommendDataPanelFragment = new RecommendDataPanelFragment(null, new Function0() { // from class: com.oplus.aiunit.vision.f15
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DataShowKt.O();
            }
        }, 1, 0 == true ? 1 : 0);
        recommendDataPanelFragment.setTitle(w0h.j(R$string.recommend_menstrual_state_title));
        recommendDataPanelFragment.setComposeContent(ComposableLambdaKt.composableLambdaInstance(-1740799466, true, new Function2() { // from class: com.oplus.aiunit.vision.g15
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return DataShowKt.P(healthCell, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
        DataDetailPanelKt.s0(context, recommendDataPanelFragment);
        return Unit.INSTANCE;
    }

    public static final Unit O() {
        u1.c().a("/menstrual_period/MenstrualDetailActivity").navigation();
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit P(HealthCell healthCell, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1740799466, i, -1, "com.heytap.sports.recommend.ui.DataIcon.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DataShow.kt:538)");
            }
            DataDetailPanelKt.W(MenstrualStatusV2.values()[healthCell.getHealthLevel().ordinal()], composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit Q(Context context, final HealthCell healthCell) {
        RecommendDataPanelFragment recommendDataPanelFragment = new RecommendDataPanelFragment(null, new Function0() { // from class: com.oplus.aiunit.vision.b15
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DataShowKt.R();
            }
        }, 1, 0 == true ? 1 : 0);
        recommendDataPanelFragment.setTitle(w0h.j(R$string.recommend_sleep_quality));
        recommendDataPanelFragment.setComposeContent(ComposableLambdaKt.composableLambdaInstance(-41084911, true, new Function2() { // from class: com.oplus.aiunit.vision.c15
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return DataShowKt.S(healthCell, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
        DataDetailPanelKt.s0(context, recommendDataPanelFragment);
        return Unit.INSTANCE;
    }

    public static final Unit R() {
        u1.c().a("/sleep/SleepHistoryActivity").navigation();
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit S(HealthCell healthCell, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-41084911, i, -1, "com.heytap.sports.recommend.ui.DataIcon.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DataShow.kt:556)");
            }
            DataDetailPanelKt.h0(healthCell, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit T(Context context, final HealthCell healthCell) {
        RecommendDataPanelFragment recommendDataPanelFragment = new RecommendDataPanelFragment(null, new Function0() { // from class: com.oplus.aiunit.vision.z05
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DataShowKt.U();
            }
        }, 1, 0 == true ? 1 : 0);
        recommendDataPanelFragment.setTitle(w0h.j(R$string.recommend_sleep_hrv_1));
        recommendDataPanelFragment.setComposeContent(ComposableLambdaKt.composableLambdaInstance(48979386, true, new Function2() { // from class: com.oplus.aiunit.vision.a15
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return DataShowKt.V(healthCell, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
        DataDetailPanelKt.s0(context, recommendDataPanelFragment);
        return Unit.INSTANCE;
    }

    public static final Unit U() {
        u1.c().a("/hrv/HrvHistoryActivity").withBoolean("allDay", false).navigation();
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit V(HealthCell healthCell, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(48979386, i, -1, "com.heytap.sports.recommend.ui.DataIcon.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DataShow.kt:572)");
            }
            DataDetailPanelKt.e0(healthCell, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit W(long j, Context context, final HealthCell healthCell, final HealthStatus healthStatus) {
        RecommendDataPanelFragment recommendDataPanelFragment = new RecommendDataPanelFragment(Integer.valueOf(ColorKt.m2113toArgb8_81llA(j)), null, 2, 0 == true ? 1 : 0);
        recommendDataPanelFragment.setTitle(w0h.j(R$string.recommend_base_signs));
        recommendDataPanelFragment.setComposeContent(ComposableLambdaKt.composableLambdaInstance(1256897561, true, new Function2() { // from class: com.oplus.aiunit.vision.h15
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return DataShowKt.X(healthCell, healthStatus, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
        DataDetailPanelKt.s0(context, recommendDataPanelFragment);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit X(HealthCell healthCell, HealthStatus healthStatus, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1256897561, i, -1, "com.heytap.sports.recommend.ui.DataIcon.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DataShow.kt:588)");
            }
            DataDetailPanelKt.E(healthCell, healthStatus != null ? healthStatus.getVersion() : 0, composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit Y(Context context, final HealthCell healthCell) {
        RecommendDataPanelFragment recommendDataPanelFragment = new RecommendDataPanelFragment(null, new Function0() { // from class: com.oplus.aiunit.vision.d15
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DataShowKt.Z();
            }
        }, 1, 0 == true ? 1 : 0);
        recommendDataPanelFragment.setTitle(w0h.j(R$string.recommend_sport_duration));
        recommendDataPanelFragment.setComposeContent(ComposableLambdaKt.composableLambdaInstance(-1830151560, true, new Function2() { // from class: com.oplus.aiunit.vision.e15
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return DataShowKt.a0(healthCell, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
        DataDetailPanelKt.s0(context, recommendDataPanelFragment);
        return Unit.INSTANCE;
    }

    public static final Unit Z() {
        u1.c().a("/sports/RecordStatisticsListPage").navigation();
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit a0(HealthCell healthCell, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1830151560, i, -1, "com.heytap.sports.recommend.ui.DataIcon.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DataShow.kt:608)");
            }
            DataDetailPanelKt.k0(healthCell, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit b0(Context context, final HealthCell healthCell) {
        RecommendDataPanelFragment recommendDataPanelFragment = new RecommendDataPanelFragment(null, new Function0() { // from class: com.oplus.aiunit.vision.i15
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DataShowKt.c0();
            }
        }, 1, 0 == true ? 1 : 0);
        recommendDataPanelFragment.setTitle(w0h.j(R$string.recommend_physical_mental));
        recommendDataPanelFragment.setComposeContent(ComposableLambdaKt.composableLambdaInstance(-622233385, true, new Function2() { // from class: com.oplus.aiunit.vision.k15
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return DataShowKt.d0(healthCell, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
        DataDetailPanelKt.s0(context, recommendDataPanelFragment);
        return Unit.INSTANCE;
    }

    public static final Unit c0() {
        u1.c().a("/hrv/StressDetailActivity").navigation();
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit d0(HealthCell healthCell, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-622233385, i, -1, "com.heytap.sports.recommend.ui.DataIcon.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DataShow.kt:624)");
            }
            DataDetailPanelKt.b0(healthCell, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit e0(HealthStatus healthStatus, int i, Composer composer, int i2) {
        M(healthStatus, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void f0(Modifier modifier, final MotionHealthStatus motionHealthStatus, final Boolean bool, final int i, final String str, final String str2, final Function0<Unit> function0, Composer composer, final int i2, final int i3) {
        int i4;
        String str3;
        final Modifier modifier2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1326187081);
        int i5 = i3 & 1;
        if (i5 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = i2 | (composerStartRestartGroup.changed(modifier) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(motionHealthStatus == null ? -1 : motionHealthStatus.ordinal()) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i4 |= composerStartRestartGroup.changed(bool) ? 256 : 128;
        }
        if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i4 |= composerStartRestartGroup.changed(i) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            str3 = str;
            i4 |= composerStartRestartGroup.changed(str3) ? 16384 : 8192;
        } else {
            str3 = str;
        }
        if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            i4 |= composerStartRestartGroup.changed(str2) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(function0) ? 1048576 : 524288;
        }
        int i6 = i4;
        if ((i6 & 599187) == 599186 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        } else {
            Modifier modifier3 = i5 != 0 ? Modifier.INSTANCE : modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1326187081, i6, -1, "com.heytap.sports.recommend.ui.DataIconPillItem (DataShow.kt:723)");
            }
            int i7 = R$color.lib_ui_black;
            long jM2069unboximpl = u0(motionHealthStatus, bool, Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(i7, composerStartRestartGroup, 0), 0.2f, 0.0f, 0.0f, 0.0f, 14, null)).component3().m2069unboximpl();
            Modifier modifierM202backgroundbw27NRU$default = BackgroundKt.m202backgroundbw27NRU$default(ClipKt.clip(SizeKt.m591heightInVpY3zN4$default(modifier3, Dp.m4370constructorimpl(48), 0.0f, 2, null), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(24))), Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(i7, composerStartRestartGroup, 0), 0.03f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null);
            boolean z = (3670016 & i6) == 1048576;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.w05
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DataShowKt.g0(function0);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Modifier modifierF = AnimateButtonClickModifierKt.f(modifierM202backgroundbw27NRU$default, null, (Function0) objRememberedValue, 1, null);
            float f = 4;
            Modifier modifierM557paddingqDBjuR0 = PaddingKt.m557paddingqDBjuR0(modifierF, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(12), Dp.m4370constructorimpl(f));
            Alignment.Companion companion = Alignment.INSTANCE;
            Alignment.Vertical centerVertically = companion.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            Arrangement arrangement = Arrangement.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically, composerStartRestartGroup, 48);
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
            long jColor = DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0) ? ColorKt.Color(4281874486L) : Color.INSTANCE.m2096getWhite0d7_KjU();
            Modifier.Companion companion3 = Modifier.INSTANCE;
            Modifier modifierM202backgroundbw27NRU$default2 = BackgroundKt.m202backgroundbw27NRU$default(ClipKt.clip(SizeKt.m603size3ABfNKs(companion3, Dp.m4370constructorimpl(40)), RoundedCornerShapeKt.getCircleShape()), jColor, null, 2, null);
            Alignment center = companion.getCenter();
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(center, false, composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM202backgroundbw27NRU$default2);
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
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            Modifier modifier4 = modifier3;
            ImageKt.Image(PainterResources_androidKt.painterResource(i, composerStartRestartGroup, (i6 >> 9) & 14), (String) null, SizeKt.m603size3ABfNKs(companion3, Dp.m4370constructorimpl(22)), (Alignment) null, (ContentScale) null, 0.0f, ColorFilter.Companion.m2100tintxETnrds$default(ColorFilter.INSTANCE, jM2069unboximpl, 0, 2, null), composerStartRestartGroup, 432, 56);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            SpacerKt.Spacer(SizeKt.m608width3ABfNKs(companion3, Dp.m4370constructorimpl(8)), composerStartRestartGroup, 6);
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, companion3, 1.0f, false, 2, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor3 = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierWeight$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyColumnMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            long sp = TextUnitKt.getSp(14);
            FontWeight.Companion companion4 = FontWeight.INSTANCE;
            TextKt.m1514Text4IGK_g(str3, (Modifier) null, Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(i7, composerStartRestartGroup, 0), 0.54f, 0.0f, 0.0f, 0.0f, 14, null), sp, (FontStyle) null, companion4.getW500(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, LineBreak.INSTANCE.m4193getParagraphrAG3T2k(), Hyphens.INSTANCE.m4172getAutovmbZdU8(), (TextMotion) null, 10485759, (DefaultConstructorMarker) null), composerStartRestartGroup, ((i6 >> 12) & 14) | 199680, 0, 65490);
            TextKt.m1514Text4IGK_g(str2, (Modifier) null, Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(i7, composerStartRestartGroup, 0), 0.26f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(14), (FontStyle) null, companion4.getW500(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m4312getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ((i6 >> 15) & 14) | 199680, 3120, 120786);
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
            modifier2 = modifier4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.x05
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DataShowKt.h0(modifier2, motionHealthStatus, bool, i, str, str2, function0, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit g0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit h0(Modifier modifier, MotionHealthStatus motionHealthStatus, Boolean bool, int i, String str, String str2, Function0 function0, int i2, int i3, Composer composer, int i4) {
        f0(modifier, motionHealthStatus, bool, i, str, str2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v8 */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void i0(@Nullable final HealthStatus healthStatus, @Nullable Composer composer, final int i) {
        int i2;
        final boolean z;
        float f;
        Function1 function1;
        Modifier.Companion companion;
        ?? r13;
        Composer composerStartRestartGroup = composer.startRestartGroup(800431439);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(healthStatus) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(800431439, i2, -1, "com.heytap.sports.recommend.ui.DataShow (DataShow.kt:116)");
            }
            MotionHealthStatus health = healthStatus != null ? healthStatus.getHealth() : null;
            boolean zChanged = composerStartRestartGroup.changed(health == null ? -1 : health.ordinal());
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                MotionHealthStatus health2 = healthStatus != null ? healthStatus.getHealth() : null;
                int i3 = health2 != null ? b.$EnumSwitchMapping$0[health2.ordinal()] : -1;
                objRememberedValue = Integer.valueOf(i3 != 1 ? i3 != 2 ? R$drawable.recommend_enter_normal : R$drawable.recommend_enter_poor : R$drawable.recommend_enter_real_poor);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            int iIntValue = ((Number) objRememberedValue).intValue();
            boolean z2 = (healthStatus != null ? healthStatus.getHealth() : null) == MotionHealthStatus.H_NULL;
            Object[] objArr = new Object[0];
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion2 = Composer.INSTANCE;
            if (objRememberedValue2 == companion2.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.n05
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DataShowKt.k0();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState = (MutableState) RememberSaveableKt.m1676rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 6);
            boolean zBooleanValue = ((Boolean) mutableState.component1()).booleanValue();
            Function1 function1Component2 = mutableState.component2();
            State stateCollectAsState = SnapshotStateKt.collectAsState(RecommendDataVM.a.s(), null, composerStartRestartGroup, 0, 1);
            Object value = stateCollectAsState.getValue();
            boolean zChanged2 = composerStartRestartGroup.changed(stateCollectAsState) | composerStartRestartGroup.changed(zBooleanValue) | composerStartRestartGroup.changed(function1Component2);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue3 == companion2.getEmpty()) {
                objRememberedValue3 = new DataShowKt$DataShow$2$1(stateCollectAsState, zBooleanValue, function1Component2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            EffectsKt.LaunchedEffect(value, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue3, composerStartRestartGroup, 0);
            float f2 = 16;
            RoundedCornerShape roundedCornerShapeM823RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f2));
            Modifier.Companion companion3 = Modifier.INSTANCE;
            Modifier modifierClip = ClipKt.clip(PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion3, 0.0f, 1, null), Dp.m4370constructorimpl(f2), 0.0f, Dp.m4370constructorimpl(f2), 0.0f, 10, null), roundedCornerShapeM823RoundedCornerShape0680j_4);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            Alignment.Companion companion4 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion4.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion5.getConstructor();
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
            if (z2) {
                composerStartRestartGroup.startReplaceGroup(-1003501987);
                BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(boxScopeInstance.matchParentSize(companion3), DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0) ? ColorKt.Color(4279834905L) : ColorKt.Color(4294967295L), null, 2, null), composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
                function1 = function1Component2;
                z = zBooleanValue;
                f = f2;
                companion = companion3;
                r13 = 0;
                composerStartRestartGroup = composerStartRestartGroup;
            } else {
                composerStartRestartGroup.startReplaceGroup(-1003182656);
                z = zBooleanValue;
                f = f2;
                composerStartRestartGroup = composerStartRestartGroup;
                function1 = function1Component2;
                companion = companion3;
                r13 = 0;
                ImageKt.Image(PainterResources_androidKt.painterResource(iIntValue, composerStartRestartGroup, 0), (String) null, ClipKt.clip(boxScopeInstance.matchParentSize(companion3), roundedCornerShapeM823RoundedCornerShape0680j_4), (Alignment) null, ContentScale.INSTANCE.getFillBounds(), 0.0f, (ColorFilter) null, composerStartRestartGroup, 24624, 104);
                composerStartRestartGroup.endReplaceGroup();
            }
            float f3 = 12;
            float f4 = 4;
            Modifier modifierM557paddingqDBjuR0 = PaddingKt.m557paddingqDBjuR0(companion, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f4));
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), companion4.getStart(), composerStartRestartGroup, r13);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, r13);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion5.getConstructor();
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy, companion5.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion5.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion5.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, Integer.valueOf((int) r13));
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i4 = i2 & 14;
            m0(healthStatus, composerStartRestartGroup, i4);
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f3)), composerStartRestartGroup, 6);
            I(healthStatus, z, composerStartRestartGroup, i4);
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f4)), composerStartRestartGroup, 6);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == companion2.getEmpty()) {
                objRememberedValue4 = InteractionSourceKt.MutableInteractionSource();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue4;
            final Function1 function12 = function1;
            boolean zChanged3 = composerStartRestartGroup.changed(z) | composerStartRestartGroup.changed(function12);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChanged3 || objRememberedValue5 == companion2.getEmpty()) {
                objRememberedValue5 = new Function0() { // from class: com.oplus.aiunit.vision.y05
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DataShowKt.l0(z, function12);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            Modifier modifierM234clickableO2vRcR0$default = ClickableKt.m234clickableO2vRcR0$default(modifierFillMaxWidth$default, mutableInteractionSource, null, false, null, null, (Function0) objRememberedValue5, 28, null);
            Alignment center = companion4.getCenter();
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(center, r13, composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, r13);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor3 = companion5.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierM234clickableO2vRcR0$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRememberBoxMeasurePolicy2, companion5.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion5.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion5.getSetCompositeKeyHash();
            if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, Integer.valueOf((int) r13));
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.recommend_ic_expand, composerStartRestartGroup, r13), (String) null, RotateKt.rotate(SizeKt.m603size3ABfNKs(companion, Dp.m4370constructorimpl(24)), z ? 180.0f : 0.0f), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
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
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.j15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DataShowKt.j0(healthStatus, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit j0(HealthStatus healthStatus, int i, Composer composer, int i2) {
        i0(healthStatus, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final MutableState k0() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(euf.a.o("data_icon_expanded", true)), null, 2, null);
    }

    public static final Unit l0(boolean z, Function1 function1) {
        boolean z2 = !z;
        function1.invoke(Boolean.valueOf(z2));
        euf.a.x("data_icon_expanded", z2);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void m0(final HealthStatus healthStatus, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1161580666);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(healthStatus) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1161580666, i2, -1, "com.heytap.sports.recommend.ui.DataTitle (DataShow.kt:200)");
            }
            long jColorResource = ColorResources_androidKt.colorResource(R$color.lib_ui_black, composerStartRestartGroup, 0);
            Alignment.Companion companion = Alignment.INSTANCE;
            Alignment.Vertical centerVertically = companion.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Arrangement arrangement = Arrangement.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion2);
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
            Modifier modifierWeight$default = RowScope.weight$default(RowScopeInstance.INSTANCE, companion2, 1.0f, false, 2, null);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierWeight$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRememberBoxMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            v15.Companion companion4 = v15.INSTANCE;
            String strG = companion4.g();
            long sp = TextUnitKt.getSp(14);
            long jM2058copywmQWz5c$default = Color.m2058copywmQWz5c$default(jColorResource, 0.54f, 0.0f, 0.0f, 0.0f, 14, null);
            FontWeight.Companion companion5 = FontWeight.INSTANCE;
            TextKt.m1514Text4IGK_g(strG, (Modifier) null, jM2058copywmQWz5c$default, sp, (FontStyle) null, companion5.getW500(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 131026);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement.getStart(), companion.getTop(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor3 = companion3.getConstructor();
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
            Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRowMeasurePolicy2, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            TextKt.m1514Text4IGK_g((healthStatus != null ? Integer.valueOf(healthStatus.getUpdateTimestamp()) : null) == null ? "" : companion4.c((System.currentTimeMillis() / 1000) - healthStatus.getUpdateTimestamp()), (Modifier) null, Color.m2058copywmQWz5c$default(jColorResource, 0.26f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(12), (FontStyle) null, companion5.getW500(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 131026);
            SpacerKt.Spacer(SizeKt.m608width3ABfNKs(companion2, Dp.m4370constructorimpl(3)), composerStartRestartGroup, 6);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.r15
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DataShowKt.n0((Context) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            AndroidView_androidKt.AndroidView((Function1) objRememberedValue, SizeKt.m603size3ABfNKs(companion2, Dp.m4370constructorimpl(18)), null, composerStartRestartGroup, 54, 4);
            composer2 = composerStartRestartGroup;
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.s15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DataShowKt.p0(healthStatus, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final ImageView n0(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ImageView imageView = new ImageView(context);
        imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        imageView.setImageResource(R$drawable.recommend_setting_more);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.t05
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DataShowKt.o0(context, view);
            }
        });
        return imageView;
    }

    public static final void o0(Context context, View view) {
        pqc.a().a("moduleid", 2).a("position1", 15).a("position2", 2).b();
        Intrinsics.checkNotNull(view);
        y0(context, view);
    }

    public static final Unit p0(HealthStatus healthStatus, int i, Composer composer, int i2) {
        m0(healthStatus, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void q0(final HealthStatus healthStatus, final List<Color> list, Composer composer, final int i) {
        Integer numValueOf;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Composer composer2;
        SportWorkingInfo info;
        List<SportCellInfo> data;
        Composer composerStartRestartGroup = composer.startRestartGroup(1139357445);
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(healthStatus) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(list) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1139357445, i2, -1, "com.heytap.sports.recommend.ui.NormText (DataShow.kt:441)");
            }
            if (healthStatus == null || (info = healthStatus.getInfo()) == null || (data = info.getData()) == null) {
                numValueOf = null;
            } else {
                ArrayList arrayList = new ArrayList();
                for (Object obj : data) {
                    if (((SportCellInfo) obj).getStartTime() * 1000 >= z45.x(z45.t(System.currentTimeMillis()))) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                int duration = 0;
                while (it.hasNext()) {
                    duration += ((SportCellInfo) it.next()).getDuration();
                }
                numValueOf = Integer.valueOf(duration);
            }
            String strM = (numValueOf == null || numValueOf.intValue() <= 0) ? "" : w0h.m(R$string.recommend_analyze_sport_duration, String.valueOf(numValueOf.intValue() / 60));
            if (strM.length() == 0 && (healthStatus == null || healthStatus.getUpdateTimestamp() < z45.x(z45.t(System.currentTimeMillis())) / 1000)) {
                strM = w0h.j(R$string.recommend_no_data_analyze_current);
            }
            if (strM.length() == 0 && healthStatus != null && healthStatus.getHealth() == MotionHealthStatus.H_NULL) {
                strM = w0h.j(R$string.recommend_no_data_analyze_current);
            }
            if (healthStatus == null || strM.length() > 0) {
                composerStartRestartGroup.startReplaceGroup(-527953860);
                TextKt.m1514Text4IGK_g(strM, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(ColorResources_androidKt.colorResource(R$color.lib_ui_black, composerStartRestartGroup, 0), TextUnitKt.getSp(24), FontWeight.INSTANCE.getSemiBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), composerStartRestartGroup, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
                composerStartRestartGroup.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    function2 = new Function2() { // from class: com.oplus.aiunit.vision.u05
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return DataShowKt.r0(healthStatus, list, i, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    };
                    scopeUpdateScopeEndRestartGroup.updateScope(function2);
                }
                return;
            }
            composerStartRestartGroup.startReplaceGroup(-545846595);
            composerStartRestartGroup.endReplaceGroup();
            int i3 = b.$EnumSwitchMapping$0[healthStatus.getHealth().ordinal()];
            int i4 = i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? i3 != 5 ? R$string.recommend_no_data_analyze_current : R$string.recommend_sport_ready_very_high : R$string.recommend_sport_ready_high : R$string.recommend_sport_ready_middle : R$string.recommend_sport_ready_low : R$string.recommend_sport_ready_very_low;
            composerStartRestartGroup.startReplaceableGroup(693286680);
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion);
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
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.recommend_sport_ready, composerStartRestartGroup, 0) + StringResources_androidKt.stringResource(i4, composerStartRestartGroup, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(Brush.Companion.m2008horizontalGradient8A3gB4$default(Brush.INSTANCE, list, 0.0f, 0.0f, 0, 14, (Object) null), 0.0f, TextUnitKt.getSp(24), FontWeight.INSTANCE.getSemiBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, LineBreak.INSTANCE.m4193getParagraphrAG3T2k(), Hyphens.INSTANCE.m4172getAutovmbZdU8(), (TextMotion) null, 20971506, (DefaultConstructorMarker) null), composerStartRestartGroup, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
            composer2 = composerStartRestartGroup;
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
            function2 = new Function2() { // from class: com.oplus.aiunit.vision.v05
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return DataShowKt.s0(healthStatus, list, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    public static final Unit r0(HealthStatus healthStatus, List list, int i, Composer composer, int i2) {
        q0(healthStatus, list, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit s0(HealthStatus healthStatus, List list, int i, Composer composer, int i2) {
        q0(healthStatus, list, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @NotNull
    public static final byte[] t0(@NotNull UploadSelectedData uploadSelectedData) {
        Intrinsics.checkNotNullParameter(uploadSelectedData, "uploadSelectedData");
        List<UserAnswer> userAnsList = uploadSelectedData.getUserAnsList();
        if (userAnsList.size() > 1) {
            CollectionsKt.sortWith(userAnsList, new c());
        }
        List<UserAnswer> listSubList = userAnsList.subList(1, userAnsList.size());
        RecommendProto.base_info.Builder builderNewBuilder = RecommendProto.base_info.newBuilder();
        try {
            RecommendProto.question_naire.Builder builderNewBuilder2 = RecommendProto.question_naire.newBuilder();
            ArrayList arrayList = new ArrayList();
            int i = 0;
            for (Object obj : listSubList) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator<T> it = ((UserAnswer) obj).getAnsList().iterator();
                while (it.hasNext()) {
                    arrayList2.add(Integer.valueOf(((Number) it.next()).intValue()));
                }
                RecommendProto.motion_question motion_questionVarBuild = RecommendProto.motion_question.newBuilder().setQuestionId(RecommendProto.QUESTION_ID.forNumber(i2)).addAllAnswer(arrayList2).build();
                Intrinsics.checkNotNullExpressionValue(motion_questionVarBuild, "build(...)");
                arrayList.add(motion_questionVarBuild);
                i = i2;
            }
            long j = 1000;
            builderNewBuilder2.addAllAns(arrayList).setAnswerTimestamp((int) (System.currentTimeMillis() / j));
            builderNewBuilder.setVersion(1).setData((RecommendProto.question_naire) builderNewBuilder2.build()).setPInfo(RecommendProto.purpose_info.newBuilder().setPurposeValue(userAnsList.get(0).getAnsList().get(0).intValue()).setSourceValue(1).setModifyTimestamp((int) (System.currentTimeMillis() / j)).build()).build();
            f2b.o("DataShow", "convertSelectedData2DeviceData: questionnaire encoded");
        } catch (Exception e) {
            f2b.g("DataShow", "convertSelectedData2DeviceData: " + e.getMessage());
        }
        byte[] byteArray = builderNewBuilder.build().toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    @NotNull
    public static final Triple<Integer, Integer, Color> u0(@Nullable MotionHealthStatus motionHealthStatus, @Nullable Boolean bool, long j) {
        int i;
        Pair pair;
        int i2;
        long jColor = ColorKt.Color(4280994608L);
        long jM2058copywmQWz5c$default = Color.m2058copywmQWz5c$default(jColor, 0.65f, 0.0f, 0.0f, 0.0f, 14, null);
        if (bool == null) {
            return new Triple<>(Integer.valueOf(R$drawable.recommend_norm_bg_normal), Integer.valueOf(R$drawable.recommend_norm_ic_no_data), Color.m2049boximpl(j));
        }
        if (bool.booleanValue()) {
            i = motionHealthStatus != null ? b.$EnumSwitchMapping$0[motionHealthStatus.ordinal()] : -1;
            pair = i != 1 ? i != 2 ? TuplesKt.to(Integer.valueOf(R$drawable.recommend_norm_bg_normal), Color.m2049boximpl(j)) : TuplesKt.to(Integer.valueOf(R$drawable.recommend_norm_bg_poor), Color.m2049boximpl(ColorKt.Color(4294167061L))) : TuplesKt.to(Integer.valueOf(R$drawable.recommend_norm_bg_real_poor), Color.m2049boximpl(ColorKt.Color(4294925445L)));
        } else {
            i = motionHealthStatus != null ? b.$EnumSwitchMapping$0[motionHealthStatus.ordinal()] : -1;
            if (i == 1 || i == 2) {
                jColor = jM2058copywmQWz5c$default;
            }
            pair = TuplesKt.to(Integer.valueOf(R$drawable.recommend_norm_bg_normal), Color.m2049boximpl(jColor));
        }
        int iIntValue = ((Number) pair.component1()).intValue();
        long jM2069unboximpl = ((Color) pair.component2()).m2069unboximpl();
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            i2 = R$drawable.recommend_norm_ic_warning;
        } else {
            if (!Intrinsics.areEqual(bool, Boolean.FALSE)) {
                throw new NoWhenBranchMatchedException();
            }
            i2 = R$drawable.recommend_norm_ic_choice;
        }
        return new Triple<>(Integer.valueOf(iIntValue), Integer.valueOf(i2), Color.m2049boximpl(jM2069unboximpl));
    }

    public static final void v0(final Context context) throws Resources.NotFoundException {
        Object next;
        List<Integer> ansList;
        Iterator<T> it = euf.a.l().getUserAnsList().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((UserAnswer) next).getQuestionId() == 1) {
                    break;
                }
            }
        }
        UserAnswer userAnswer = (UserAnswer) next;
        int iIntValue = (userAnswer == null || (ansList = userAnswer.getAnsList()) == null) ? 1 : ansList.get(0).intValue();
        int i = R$layout.coui_select_dialog_singlechoice;
        List<Integer> list = a;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(context.getString(((Number) it2.next()).intValue()));
        }
        x53 x53Var = new x53(context, i, (CharSequence[]) arrayList.toArray(new String[0]), null);
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = iIntValue - 1;
        HealthAlertDialogBuilder healthAlertDialogBuilder = new HealthAlertDialogBuilder(context, R$style.COUIAlertDialog_BottomAssignment);
        healthAlertDialogBuilder.setTitle(context.getString(R$string.recommend_setting_setting));
        healthAlertDialogBuilder.setSingleChoiceItems(x53Var, intRef.element, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.m15
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                DataShowKt.w0(intRef, dialogInterface, i2);
            }
        });
        healthAlertDialogBuilder.setPositiveButton(context.getString(R$string.recommend_start_finish_select), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.n15
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                DataShowKt.x0(context, intRef, dialogInterface, i2);
            }
        });
        healthAlertDialogBuilder.show();
    }

    public static final void w0(Ref.IntRef intRef, DialogInterface dialogInterface, int i) {
        intRef.element = i;
    }

    public static final void x0(Context context, Ref.IntRef intRef, DialogInterface dialogInterface, int i) {
        if (!wrc.e()) {
            iin.e(context.getString(com.heytap.health.base.R$string.lib_base_share_network_not_connected));
            return;
        }
        UploadSelectedData uploadSelectedDataL = euf.a.l();
        List<UserAnswer> userAnsList = uploadSelectedDataL.getUserAnsList();
        if (userAnsList.size() > 1) {
            CollectionsKt.sortWith(userAnsList, new d());
        }
        userAnsList.get(0).getAnsList().set(0, Integer.valueOf(intRef.element + 1));
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(fw8.a.b("Guide")), null, null, new DataShowKt$showSelectGoalWindow$dialogBuilder$1$2$1(uploadSelectedDataL, null), 3, null);
    }

    public static final void y0(final Context context, View view) {
        Object next;
        List<Integer> ansList;
        Iterator<T> it = euf.a.l().getUserAnsList().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((UserAnswer) next).getQuestionId() == 1) {
                    break;
                }
            }
        }
        UserAnswer userAnswer = (UserAnswer) next;
        String string = context.getString(a.get(((userAnswer == null || (ansList = userAnswer.getAnsList()) == null) ? 1 : ansList.get(0).intValue()) - 1).intValue());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        final com.coui.appcompat.poplist.b bVar = new com.coui.appcompat.poplist.b(context);
        bVar.h(true);
        bVar.j0(CollectionsKt.listOf((Object[]) new jre[]{new jre.a().I(context.getString(R$string.recommend_setting_about)).F(true).x(), new jre.a().I(context.getString(R$string.recommend_setting_setting)).z(string).F(true).x()}));
        bVar.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.oplus.aiunit.vision.l15
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view2, int i, long j) throws Resources.NotFoundException {
                DataShowKt.z0(context, bVar, adapterView, view2, i, j);
            }
        });
        bVar.q0(view);
    }

    public static final void z0(Context context, com.coui.appcompat.poplist.b bVar, AdapterView adapterView, View view, int i, long j) throws Resources.NotFoundException {
        if (i == 0) {
            context.startActivity(new Intent(context, (Class<?>) RecommendDesActivity.class));
        } else if (i == 1) {
            v0(context);
        }
        bVar.dismiss();
    }
}
