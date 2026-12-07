package com.heytap.health.sunshine.ui.compose;

import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.ContentTransform;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.IconKt;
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
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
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
import androidx.compose.ui.tooling.preview.Preview;
import androidx.compose.ui.tooling.preview.PreviewParameter;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.RendererCapabilities;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.components.AxisBase;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.heytap.databaseengine.model.sunshine.SunshineStat;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.R$drawable;
import com.heytap.health.base.R$string;
import com.heytap.health.base.ui.dialog.HealthAlertDialogBuilder;
import com.heytap.health.core.widget.charts.renderer.SignsYAxisRenderer;
import com.heytap.health.health_base.R$color;
import com.heytap.health.sunshine.R$array;
import com.heytap.health.sunshine.bean.VitaminIntakeRecord;
import com.heytap.health.sunshine.ui.compose.VitaminDetailKt;
import com.heytap.health.sunshine.ui.compose.VitaminDetailKt$VitaminDChart$1$1$1;
import com.heytap.health.ui.R$id;
import com.heytap.health.ui.R$layout;
import com.heytap.health.ui.widget.listselector.BaseSelectPicker;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.KnowledgeCardRes;
import com.oplus.aiunit.vision.VitaminAnalyzeData;
import com.oplus.aiunit.vision.VitaminChartData;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.k5l;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.vgp;
import com.oplus.aiunit.vision.z45;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000^\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a=\u0010\u000b\u001a\u00020\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\b\u001a\u00020\u00002\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0002\u0018\u00010\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a#\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001f\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a=\u0010\u0016\u001a\u00020\u00022\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\u00052\u0006\u0010\u0015\u001a\u00020\u00002\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0002\u0018\u00010\tH\u0003¢\u0006\u0004\b\u0016\u0010\f\u001a7\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00002\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0002\u0018\u00010\tH\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001aE\u0010$\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010!\u001a\u00020 2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00020\"H\u0003¢\u0006\u0004\b$\u0010%\u001a\u001b\u0010(\u001a\u00020\u00022\n\b\u0001\u0010'\u001a\u0004\u0018\u00010&H\u0003¢\u0006\u0004\b(\u0010)\u001a\u001f\u0010*\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0000H\u0003¢\u0006\u0004\b*\u0010+\u001a\u0019\u0010.\u001a\u00020\u00022\b\u0010-\u001a\u0004\u0018\u00010,H\u0003¢\u0006\u0004\b.\u0010/\u001a\u000f\u00100\u001a\u00020\u0002H\u0003¢\u0006\u0004\b0\u00101\u001a\u000f\u00102\u001a\u00020\u0002H\u0003¢\u0006\u0004\b2\u00101¨\u00064²\u0006\u000e\u00103\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002"}, d2 = {"", "current", "", "N", "(ILandroidx/compose/runtime/Composer;II)V", "", "Lcom/heytap/databaseengine/model/sunshine/SunshineStat;", "sunshineStats", "currentDate", "Lkotlin/Function1;", "onSaveVitaminDRecord", "Y", "(Ljava/util/List;ILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "Lcom/heytap/health/sunshine/bean/VitaminIntakeRecord;", "a0", "(Ljava/util/List;)Ljava/util/List;", "dailySunshineSynthesis", "dailyManualRecord", "b0", "(II)I", "records", "todayIntake", "G", "Landroid/content/Context;", "context", "c0", "(Landroid/content/Context;ILkotlin/jvm/functions/Function1;)V", "", DBHealthReviewPlan.TITLE, "subtitle", "Landroidx/compose/ui/unit/TextUnit;", "titleFontSize", "Landroidx/compose/ui/text/font/FontWeight;", "titleFontWeight", "Lkotlin/Function0;", "onClick", "K", "(Ljava/lang/String;Ljava/lang/String;JLandroidx/compose/ui/text/font/FontWeight;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "Lcom/oplus/aiunit/vision/nmo;", "analyzeData", "v", "(Lcom/oplus/aiunit/vision/nmo;Landroidx/compose/runtime/Composer;I)V", ExifInterface.LONGITUDE_WEST, "(IILandroidx/compose/runtime/Composer;I)V", "Lcom/oplus/aiunit/vision/omo;", "chartData", "Q", "(Lcom/oplus/aiunit/vision/omo;Landroidx/compose/runtime/Composer;I)V", "U", "(Landroidx/compose/runtime/Composer;I)V", "x", "currentIndex", "sunshine_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVitaminDetail.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VitaminDetail.kt\ncom/heytap/health/sunshine/ui/compose/VitaminDetailKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 9 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 10 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,717:1\n1225#2,6:718\n1225#2,6:724\n1225#2,6:816\n1225#2,6:824\n1225#2,6:835\n1225#2,6:841\n1225#2,6:1095\n1225#2,6:1101\n1225#2,6:1235\n1225#2,6:1241\n1225#2,6:1313\n1225#2,6:1319\n1225#2,6:1332\n154#3:730\n154#3:766\n154#3:767\n154#3:822\n164#3:823\n154#3:878\n154#3:879\n154#3:920\n164#3:921\n154#3:922\n154#3:923\n154#3:924\n154#3:1040\n154#3:1082\n154#3:1094\n154#3:1107\n154#3:1178\n154#3:1179\n154#3:1180\n154#3:1222\n154#3:1223\n154#3:1224\n154#3:1330\n164#3:1331\n154#3:1343\n154#3:1392\n74#4,6:731\n80#4:765\n84#4:772\n74#4,6:780\n80#4:814\n84#4:834\n74#4,6:885\n80#4:919\n74#4,6:925\n80#4:959\n84#4:964\n84#4:969\n73#4,7:1004\n80#4:1039\n84#4:1045\n73#4,7:1046\n80#4:1081\n84#4:1087\n74#4,6:1247\n80#4:1281\n84#4:1342\n73#4,7:1356\n80#4:1391\n84#4:1397\n78#5,11:737\n91#5:771\n78#5,11:786\n91#5:833\n78#5,11:849\n91#5:883\n78#5,11:891\n78#5,11:931\n91#5:963\n91#5:968\n78#5,11:975\n78#5,11:1011\n91#5:1044\n78#5,11:1053\n91#5:1086\n91#5:1091\n78#5,11:1113\n78#5,11:1149\n91#5:1184\n78#5,11:1193\n91#5:1228\n91#5:1233\n78#5,11:1253\n78#5,11:1284\n91#5:1328\n91#5:1341\n78#5,11:1363\n91#5:1396\n456#6,8:748\n464#6,3:762\n467#6,3:768\n456#6,8:797\n464#6,3:811\n467#6,3:830\n456#6,8:860\n464#6,3:874\n467#6,3:880\n456#6,8:902\n464#6,3:916\n456#6,8:942\n464#6,3:956\n467#6,3:960\n467#6,3:965\n456#6,8:986\n464#6,3:1000\n456#6,8:1022\n464#6,3:1036\n467#6,3:1041\n456#6,8:1064\n464#6,3:1078\n467#6,3:1083\n467#6,3:1088\n456#6,8:1124\n464#6,3:1138\n456#6,8:1160\n464#6,3:1174\n467#6,3:1181\n456#6,8:1204\n464#6,3:1218\n467#6,3:1225\n467#6,3:1230\n456#6,8:1264\n464#6,3:1278\n456#6,8:1295\n464#6,3:1309\n467#6,3:1325\n467#6,3:1338\n456#6,8:1374\n464#6,3:1388\n467#6,3:1393\n3737#7,6:756\n3737#7,6:805\n3737#7,6:868\n3737#7,6:910\n3737#7,6:950\n3737#7,6:994\n3737#7,6:1030\n3737#7,6:1072\n3737#7,6:1132\n3737#7,6:1168\n3737#7,6:1212\n3737#7,6:1272\n3737#7,6:1303\n3737#7,6:1382\n774#8:773\n865#8,2:774\n1563#8:776\n1634#8,3:777\n1563#8:1345\n1634#8,3:1346\n1563#8:1349\n1634#8,3:1350\n77#9:815\n77#9:1093\n91#10,2:847\n93#10:877\n97#10:884\n88#10,5:970\n93#10:1003\n97#10:1092\n88#10,5:1108\n93#10:1141\n86#10,7:1142\n93#10:1177\n97#10:1185\n86#10,7:1186\n93#10:1221\n97#10:1229\n97#10:1234\n91#10,2:1282\n93#10:1312\n97#10:1329\n1#11:1344\n81#12:1353\n107#12,2:1354\n*S KotlinDebug\n*F\n+ 1 VitaminDetail.kt\ncom/heytap/health/sunshine/ui/compose/VitaminDetailKt\n*L\n123#1:718,6\n126#1:724,6\n200#1:816,6\n221#1:824,6\n273#1:835,6\n274#1:841,6\n425#1:1095,6\n438#1:1101,6\n626#1:1235,6\n650#1:1241,6\n670#1:1313,6\n671#1:1319,6\n685#1:1332,6\n131#1:730\n138#1:766\n140#1:767\n211#1:822\n212#1:823\n298#1:878\n299#1:879\n327#1:920\n328#1:921\n343#1:922\n350#1:923\n352#1:924\n381#1:1040\n401#1:1082\n424#1:1094\n579#1:1107\n585#1:1178\n588#1:1179\n591#1:1180\n602#1:1222\n605#1:1223\n608#1:1224\n679#1:1330\n680#1:1331\n91#1:1343\n705#1:1392\n130#1:731,6\n130#1:765\n130#1:772\n194#1:780,6\n194#1:814\n194#1:834\n314#1:885,6\n314#1:919\n345#1:925,6\n345#1:959\n345#1:964\n314#1:969\n376#1:1004,7\n376#1:1039\n376#1:1045\n396#1:1046,7\n396#1:1081\n396#1:1087\n652#1:1247,6\n652#1:1281\n652#1:1342\n699#1:1356,7\n699#1:1391\n699#1:1397\n130#1:737,11\n130#1:771\n194#1:786,11\n194#1:833\n268#1:849,11\n268#1:883\n314#1:891,11\n345#1:931,11\n345#1:963\n314#1:968\n371#1:975,11\n376#1:1011,11\n376#1:1044\n396#1:1053,11\n396#1:1086\n371#1:1091\n576#1:1113,11\n582#1:1149,11\n582#1:1184\n599#1:1193,11\n599#1:1228\n576#1:1233\n652#1:1253,11\n653#1:1284,11\n653#1:1328\n652#1:1341\n699#1:1363,11\n699#1:1396\n130#1:748,8\n130#1:762,3\n130#1:768,3\n194#1:797,8\n194#1:811,3\n194#1:830,3\n268#1:860,8\n268#1:874,3\n268#1:880,3\n314#1:902,8\n314#1:916,3\n345#1:942,8\n345#1:956,3\n345#1:960,3\n314#1:965,3\n371#1:986,8\n371#1:1000,3\n376#1:1022,8\n376#1:1036,3\n376#1:1041,3\n396#1:1064,8\n396#1:1078,3\n396#1:1083,3\n371#1:1088,3\n576#1:1124,8\n576#1:1138,3\n582#1:1160,8\n582#1:1174,3\n582#1:1181,3\n599#1:1204,8\n599#1:1218,3\n599#1:1225,3\n576#1:1230,3\n652#1:1264,8\n652#1:1278,3\n653#1:1295,8\n653#1:1309,3\n653#1:1325,3\n652#1:1338,3\n699#1:1374,8\n699#1:1388,3\n699#1:1393,3\n130#1:756,6\n194#1:805,6\n268#1:868,6\n314#1:910,6\n345#1:950,6\n371#1:994,6\n376#1:1030,6\n396#1:1072,6\n576#1:1132,6\n582#1:1168,6\n599#1:1212,6\n652#1:1272,6\n653#1:1303,6\n699#1:1382,6\n146#1:773\n146#1:774,2\n148#1:776\n148#1:777,3\n516#1:1345\n516#1:1346,3\n520#1:1349\n520#1:1350,3\n197#1:815\n420#1:1093\n268#1:847,2\n268#1:877\n268#1:884\n371#1:970,5\n371#1:1003\n371#1:1092\n576#1:1108,5\n576#1:1141\n582#1:1142,7\n582#1:1177\n582#1:1185\n599#1:1186,7\n599#1:1221\n599#1:1229\n576#1:1234\n653#1:1282,2\n653#1:1312\n653#1:1329\n650#1:1353\n650#1:1354,2\n*E\n"})
/* loaded from: classes11.dex */
public final class VitaminDetailKt {

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/heytap/health/sunshine/ui/compose/VitaminDetailKt$a", "Lcom/github/mikephil/charting/formatter/ValueFormatter;", "", "value", "Lcom/github/mikephil/charting/components/AxisBase;", "axis", "", "getAxisLabel", "(FLcom/github/mikephil/charting/components/AxisBase;)Ljava/lang/String;", "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends ValueFormatter {
        public final /* synthetic */ VitaminChartData a;
        public final /* synthetic */ Context b;

        public a(VitaminChartData vitaminChartData, Context context) {
            this.a = vitaminChartData;
            this.b = context;
        }

        @Override // com.github.mikephil.charting.formatter.ValueFormatter
        public String getAxisLabel(float value, AxisBase axis) {
            Intrinsics.checkNotNullParameter(axis, "axis");
            VitaminChartData vitaminChartData = this.a;
            LocalDate localDatePlusDays = z45.t(h55.a(vitaminChartData != null ? vitaminChartData.getStartDate() : 0)).plusDays((int) value);
            Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
            long jX = z45.x(localDatePlusDays);
            if (!op9.b(jX, System.currentTimeMillis())) {
                return vgp.e(jX);
            }
            String string = this.b.getString(R$string.lib_base_chart_today);
            Intrinsics.checkNotNull(string);
            return string;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/sunshine/ui/compose/VitaminDetailKt$b", "Lcom/github/mikephil/charting/formatter/ValueFormatter;", "", "value", "", "getFormattedValue", "(F)Ljava/lang/String;", "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends ValueFormatter {
        @Override // com.github.mikephil.charting.formatter.ValueFormatter
        public String getFormattedValue(float value) {
            return c3d.f((int) value);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/sunshine/ui/compose/VitaminDetailKt$c", "Lcom/github/mikephil/charting/formatter/ValueFormatter;", "", "value", "", "getFormattedValue", "(F)Ljava/lang/String;", "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends ValueFormatter {
        @Override // com.github.mikephil.charting.formatter.ValueFormatter
        public String getFormattedValue(float value) {
            return c3d.h((int) value);
        }
    }

    public static final Unit A(List list, MutableState mutableState) {
        z(mutableState, (y(mutableState) + 1) % list.size());
        return Unit.INSTANCE;
    }

    public static final ContentTransform B(AnimatedContentTransitionScope AnimatedContent) {
        Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
        return AnimatedContentKt.with(EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(300, 0, null, 6, null), 0.0f, 2, null).plus(EnterExitTransitionKt.slideInHorizontally(AnimationSpecKt.tween$default(300, 0, null, 6, null), new Function1() { // from class: com.oplus.aiunit.vision.aoo
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(VitaminDetailKt.C(((Integer) obj).intValue()));
            }
        })), EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(300, 0, null, 6, null), 0.0f, 2, null).plus(EnterExitTransitionKt.slideOutHorizontally(AnimationSpecKt.tween$default(300, 0, null, 6, null), new Function1() { // from class: com.oplus.aiunit.vision.coo
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(VitaminDetailKt.D(((Integer) obj).intValue()));
            }
        })));
    }

    public static final int C(int i) {
        return i;
    }

    public static final int D(int i) {
        return -i;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit E(List list, AnimatedContentScope AnimatedContent, int i, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-606721174, i2, -1, "com.heytap.health.sunshine.ui.compose.Knowledge.<anonymous>.<anonymous> (VitaminDetail.kt:697)");
        }
        KnowledgeCardRes knowledgeCardRes = (KnowledgeCardRes) list.get(i);
        composer.startReplaceableGroup(-483455358);
        Modifier.Companion companion = Modifier.INSTANCE;
        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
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
        Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion2.getSetMeasurePolicy());
        Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
        if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
            composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
            composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
        }
        function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
        composer.startReplaceableGroup(2058660585);
        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
        TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(knowledgeCardRes.getTitleResId(), composer, 0), PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, 0.0f, 0.0f, Dp.m4370constructorimpl(8), 7, null), ColorResources_androidKt.colorResource(R$color.health_base_black_90alpha, composer, 0), TextUnitKt.getSp(20), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 199728, 0, 131024);
        TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(knowledgeCardRes.getContentResId(), composer, 0), (Modifier) null, ColorResources_androidKt.colorResource(R$color.health_base_black_55alpha, composer, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(20), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, ConfigPackage.FRAME_SIZE_4, 6, 130034);
        composer.endReplaceableGroup();
        composer.endNode();
        composer.endReplaceableGroup();
        composer.endReplaceableGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    public static final Unit F(int i, Composer composer, int i2) {
        x(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void G(final List<VitaminIntakeRecord> list, final int i, Function1<? super Integer, Unit> function1, Composer composer, final int i2, final int i3) {
        int i4;
        Function1<? super Integer, Unit> function12;
        final Function1<? super Integer, Unit> function13;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        final Context context;
        boolean zChangedInstance;
        Object objRememberedValue;
        String strStringResource;
        boolean zChangedInstance2;
        Object objRememberedValue2;
        final Function1<? super Integer, Unit> function14;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(595576465);
        if ((i2 & 6) == 0) {
            i4 = (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(i) ? 32 : 16;
        }
        int i5 = i3 & 4;
        if (i5 == 0) {
            if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                function12 = function1;
                i4 |= composerStartRestartGroup.changedInstance(function12) ? 256 : 128;
            }
            if ((i4 & 147) == 146 || !composerStartRestartGroup.getSkipping()) {
                function13 = i5 == 0 ? null : function12;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(595576465, i4, -1, "com.heytap.health.sunshine.ui.compose.ManualRecord (VitaminDetail.kt:192)");
                }
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierZ = k5l.z(companion);
                composerStartRestartGroup.startReplaceableGroup(-483455358);
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor = companion2.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierZ);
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
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
                String strStringResource2 = StringResources_androidKt.stringResource(com.heytap.health.sunshine.R$string.health_sunshine_manual_record_title, composerStartRestartGroup, 0);
                zChangedInstance = composerStartRestartGroup.changedInstance(list) | composerStartRestartGroup.changedInstance(context);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.boo
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VitaminDetailKt.I(list, context);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                int i6 = i4;
                K(strStringResource2, null, 0L, null, (Function0) objRememberedValue, composerStartRestartGroup, 0, 14);
                BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.m589height3ABfNKs(PaddingKt.m556paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), 0.0f, Dp.m4370constructorimpl(12), 1, null), Dp.m4370constructorimpl((float) 0.33d)), ColorResources_androidKt.colorResource(R$color.health_base_black_20alpha, composerStartRestartGroup, 0), null, 2, null), composerStartRestartGroup, 0);
                String strStringResource3 = StringResources_androidKt.stringResource(com.heytap.health.sunshine.R$string.health_sunshine_today_vitamin_d_intake, composerStartRestartGroup, 0);
                if (i <= 0) {
                    composerStartRestartGroup.startReplaceGroup(-1063474612);
                    composerStartRestartGroup.endReplaceGroup();
                    strStringResource = i + " IU";
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1063473827);
                    strStringResource = StringResources_androidKt.stringResource(com.heytap.health.sunshine.R$string.health_sunshine_please_input, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                }
                long sp = TextUnitKt.getSp(14);
                FontWeight fontWeight = new FontWeight(400);
                zChangedInstance2 = ((i6 & 112) != 32) | composerStartRestartGroup.changedInstance(context) | ((i6 & 896) == 256);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.doo
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VitaminDetailKt.H(context, i, function13);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                K(strStringResource3, strStringResource, sp, fontWeight, (Function0) objRememberedValue2, composerStartRestartGroup, 3456, 0);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function14 = function13;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                function14 = function12;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.eoo
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VitaminDetailKt.J(list, i, function14, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i4 |= RendererCapabilities.DECODER_SUPPORT_MASK;
        function12 = function1;
        if ((i4 & 147) == 146) {
            if (i5 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            Modifier.Companion companion3 = Modifier.INSTANCE;
            Modifier modifierZ2 = k5l.z(companion3);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion22 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor2 = companion22.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierZ2);
            if (composerStartRestartGroup.getApplier() == null) {
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
            }
            composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy2, companion22.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap2, companion22.getSetResolvedCompositionLocals());
            setCompositeKeyHash = companion22.getSetCompositeKeyHash();
            if (!composerM1583constructorimpl.getInserting()) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
                String strStringResource22 = StringResources_androidKt.stringResource(com.heytap.health.sunshine.R$string.health_sunshine_manual_record_title, composerStartRestartGroup, 0);
                zChangedInstance = composerStartRestartGroup.changedInstance(list) | composerStartRestartGroup.changedInstance(context);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance) {
                    objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.boo
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VitaminDetailKt.I(list, context);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    int i62 = i4;
                    K(strStringResource22, null, 0L, null, (Function0) objRememberedValue, composerStartRestartGroup, 0, 14);
                    BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.m589height3ABfNKs(PaddingKt.m556paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(companion3, 0.0f, 1, null), 0.0f, Dp.m4370constructorimpl(12), 1, null), Dp.m4370constructorimpl((float) 0.33d)), ColorResources_androidKt.colorResource(R$color.health_base_black_20alpha, composerStartRestartGroup, 0), null, 2, null), composerStartRestartGroup, 0);
                    String strStringResource32 = StringResources_androidKt.stringResource(com.heytap.health.sunshine.R$string.health_sunshine_today_vitamin_d_intake, composerStartRestartGroup, 0);
                    if (i <= 0) {
                    }
                    long sp2 = TextUnitKt.getSp(14);
                    FontWeight fontWeight2 = new FontWeight(400);
                    zChangedInstance2 = ((i62 & 112) != 32) | composerStartRestartGroup.changedInstance(context) | ((i62 & 896) == 256);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance2) {
                        objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.doo
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return VitaminDetailKt.H(context, i, function13);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        K(strStringResource32, strStringResource, sp2, fontWeight2, (Function0) objRememberedValue2, composerStartRestartGroup, 3456, 0);
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                        function14 = function13;
                    }
                }
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final Unit H(Context context, int i, Function1 function1) {
        c0(context, i, function1);
        return Unit.INSTANCE;
    }

    public static final Unit I(List list, Context context) {
        u1.c().a("/sunshine/VitaminIntakeRecordActivity").withParcelableArrayList("extra_records", new ArrayList<>(list)).navigation(context);
        return Unit.INSTANCE;
    }

    public static final Unit J(List list, int i, Function1 function1, int i2, int i3, Composer composer, int i4) {
        G(list, i, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0293  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void K(final String str, String str2, long j, FontWeight fontWeight, final Function0<Unit> function0, Composer composer, final int i, final int i2) {
        int i3;
        String str3;
        int i4;
        long sp;
        int i5;
        FontWeight medium;
        Object objRememberedValue;
        Composer.Companion companion;
        boolean z;
        Object objRememberedValue2;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        final FontWeight fontWeight2;
        Composer composer2;
        final String str4;
        final long j2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(1629220164);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                str3 = str2;
                i3 |= composerStartRestartGroup.changed(str3) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= RendererCapabilities.DECODER_SUPPORT_MASK;
            } else {
                if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                    sp = j;
                    i3 |= composerStartRestartGroup.changed(sp) ? 256 : 128;
                }
                i5 = i2 & 8;
                if (i5 == 0) {
                    if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
                        medium = fontWeight;
                        i3 |= composerStartRestartGroup.changed(medium) ? 2048 : 1024;
                    }
                    if ((i & 24576) == 0) {
                        i3 |= composerStartRestartGroup.changedInstance(function0) ? 16384 : 8192;
                    }
                    if ((i3 & 9363) == 9362 || !composerStartRestartGroup.getSkipping()) {
                        if (i6 != 0) {
                            str3 = null;
                        }
                        if (i4 != 0) {
                            sp = TextUnitKt.getSp(16);
                        }
                        if (i5 != 0) {
                            medium = FontWeight.INSTANCE.getMedium();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1629220164, i3, -1, "com.heytap.health.sunshine.ui.compose.ManualRecordItem (VitaminDetail.kt:266)");
                        }
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion2, 0.0f, 1, null);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        companion = Composer.INSTANCE;
                        if (objRememberedValue == companion.getEmpty()) {
                            objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue;
                        z = (57344 & i3) == 16384;
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!z || objRememberedValue2 == companion.getEmpty()) {
                            objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.xno
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return VitaminDetailKt.L(function0);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        Modifier modifierM234clickableO2vRcR0$default = ClickableKt.m234clickableO2vRcR0$default(modifierFillMaxWidth$default, mutableInteractionSource, null, false, null, null, (Function0) objRememberedValue2, 28, null);
                        Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                        composerStartRestartGroup.startReplaceableGroup(693286680);
                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composerStartRestartGroup, 54);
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
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        int i7 = R$color.health_base_black_90alpha;
                        long j3 = sp;
                        FontWeight fontWeight3 = medium;
                        TextKt.m1514Text4IGK_g(str, RowScope.weight$default(rowScopeInstance, companion2, 1.0f, false, 2, null), ColorResources_androidKt.colorResource(i7, composerStartRestartGroup, 0), j3, (FontStyle) null, fontWeight3, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ((i3 << 3) & 7168) | (i3 & 14) | ((i3 << 6) & 458752), 0, 131024);
                        fontWeight2 = fontWeight3;
                        Composer composer3 = composerStartRestartGroup;
                        if (str3 == null) {
                            composer3.startReplaceGroup(578844410);
                            TextKt.m1514Text4IGK_g(str3, (Modifier) null, ColorResources_androidKt.colorResource(R$color.health_base_black_55alpha, composer3, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, ((i3 >> 3) & 14) | ConfigPackage.FRAME_SIZE_4, 0, 131058);
                            composer3 = composer3;
                        } else {
                            composer3.startReplaceGroup(567611002);
                        }
                        composer3.endReplaceGroup();
                        IconKt.m1364Iconww6aTOc(PainterResources_androidKt.painterResource(R$drawable.lib_base_ic_arrow_right, composer3, 0), StringResources_androidKt.stringResource(com.heytap.health.sunshine.R$string.health_sunshine_go_to_detail, composer3, 0), SizeKt.m603size3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion2, Dp.m4370constructorimpl(6), 0.0f, 0.0f, 0.0f, 14, null), Dp.m4370constructorimpl(12)), ColorResources_androidKt.colorResource(i7, composer3, 0), composer3, RendererCapabilities.DECODER_SUPPORT_MASK, 0);
                        composer2 = composer3;
                        composer2.endReplaceableGroup();
                        composer2.endNode();
                        composer2.endReplaceableGroup();
                        composer2.endReplaceableGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        str4 = str3;
                        j2 = j3;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        str4 = str3;
                        j2 = sp;
                        fontWeight2 = medium;
                        composer2 = composerStartRestartGroup;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.yno
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return VitaminDetailKt.M(str, str4, j2, fontWeight2, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i3 |= ConfigPackage.FRAME_SIZE_4;
                medium = fontWeight;
                if ((i & 24576) == 0) {
                }
                if ((i3 & 9363) == 9362) {
                    if (i6 != 0) {
                    }
                    if (i4 != 0) {
                    }
                    if (i5 != 0) {
                    }
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    Modifier.Companion companion22 = Modifier.INSTANCE;
                    Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(companion22, 0.0f, 1, null);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    companion = Composer.INSTANCE;
                    if (objRememberedValue == companion.getEmpty()) {
                    }
                    MutableInteractionSource mutableInteractionSource2 = (MutableInteractionSource) objRememberedValue;
                    if ((57344 & i3) == 16384) {
                    }
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!z) {
                        objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.xno
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return VitaminDetailKt.L(function0);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        Modifier modifierM234clickableO2vRcR0$default2 = ClickableKt.m234clickableO2vRcR0$default(modifierFillMaxWidth$default2, mutableInteractionSource2, null, false, null, null, (Function0) objRememberedValue2, 28, null);
                        Arrangement.HorizontalOrVertical spaceBetween2 = Arrangement.INSTANCE.getSpaceBetween();
                        Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                        composerStartRestartGroup.startReplaceableGroup(693286680);
                        MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(spaceBetween2, centerVertically2, composerStartRestartGroup, 54);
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
                            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                            int i72 = R$color.health_base_black_90alpha;
                            long j32 = sp;
                            FontWeight fontWeight32 = medium;
                            TextKt.m1514Text4IGK_g(str, RowScope.weight$default(rowScopeInstance2, companion22, 1.0f, false, 2, null), ColorResources_androidKt.colorResource(i72, composerStartRestartGroup, 0), j32, (FontStyle) null, fontWeight32, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ((i3 << 3) & 7168) | (i3 & 14) | ((i3 << 6) & 458752), 0, 131024);
                            fontWeight2 = fontWeight32;
                            Composer composer32 = composerStartRestartGroup;
                            if (str3 == null) {
                            }
                            composer32.endReplaceGroup();
                            IconKt.m1364Iconww6aTOc(PainterResources_androidKt.painterResource(R$drawable.lib_base_ic_arrow_right, composer32, 0), StringResources_androidKt.stringResource(com.heytap.health.sunshine.R$string.health_sunshine_go_to_detail, composer32, 0), SizeKt.m603size3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion22, Dp.m4370constructorimpl(6), 0.0f, 0.0f, 0.0f, 14, null), Dp.m4370constructorimpl(12)), ColorResources_androidKt.colorResource(i72, composer32, 0), composer32, RendererCapabilities.DECODER_SUPPORT_MASK, 0);
                            composer2 = composer32;
                            composer2.endReplaceableGroup();
                            composer2.endNode();
                            composer2.endReplaceableGroup();
                            composer2.endReplaceableGroup();
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            str4 = str3;
                            j2 = j32;
                        }
                    }
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            sp = j;
            i5 = i2 & 8;
            if (i5 == 0) {
            }
            medium = fontWeight;
            if ((i & 24576) == 0) {
            }
            if ((i3 & 9363) == 9362) {
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        str3 = str2;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        sp = j;
        i5 = i2 & 8;
        if (i5 == 0) {
        }
        medium = fontWeight;
        if ((i & 24576) == 0) {
        }
        if ((i3 & 9363) == 9362) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final Unit L(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit M(String str, String str2, long j, FontWeight fontWeight, Function0 function0, int i, int i2, Composer composer, int i3) {
        K(str, str2, j, fontWeight, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void N(final int i, @Nullable Composer composer, final int i2, final int i3) {
        int i4;
        Composer composerStartRestartGroup = composer.startRestartGroup(-226042662);
        int i5 = i3 & 1;
        if (i5 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i4 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (i5 != 0) {
                i = 20;
            }
            final int i6 = i;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-226042662, i4, -1, "com.heytap.health.sunshine.ui.compose.VitaminCircleProgress (VitaminDetail.kt:87)");
            }
            DayDetailKt.x(i6, 100, ColorKt.Color(4279687754L), 0L, ComposableLambdaKt.rememberComposableLambda(595525228, true, new Function2() { // from class: com.oplus.aiunit.vision.goo
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VitaminDetailKt.O(i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i4 & 14) | 25008, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            i = i6;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.hoo
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VitaminDetailKt.P(i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit O(int i, Composer composer, int i2) {
        String strStringResource;
        if ((i2 & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(595525228, i2, -1, "com.heytap.health.sunshine.ui.compose.VitaminCircleProgress.<anonymous> (VitaminDetail.kt:89)");
            }
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m4370constructorimpl(59), 0.0f, 0.0f, 13, null);
            String strStringResource2 = StringResources_androidKt.stringResource(com.heytap.health.sunshine.R$string.health_sunshine_vitamin_d_synthesis, composer, 0);
            long sp = TextUnitKt.getSp(14);
            int i3 = R$color.health_base_black_55alpha;
            TextKt.m1514Text4IGK_g(strStringResource2, modifierM558paddingqDBjuR0$default, ColorResources_androidKt.colorResource(i3, composer, 0), sp, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3120, 0, 131056);
            TextKt.m1514Text4IGK_g(c3d.f(i), (Modifier) null, ColorResources_androidKt.colorResource(R$color.health_base_black_90alpha, composer, 0), TextUnitKt.getSp(32), (FontStyle) null, new FontWeight(600), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 199680, 0, 131026);
            if (i <= 0) {
                composer.startReplaceGroup(-1217235664);
                composer.endReplaceGroup();
                strStringResource = "--";
            } else if (i < 30) {
                composer.startReplaceGroup(1069114061);
                strStringResource = StringResources_androidKt.stringResource(com.heytap.health.sunshine.R$string.health_sunshine_stat_vitamin_low, composer, 0);
                composer.endReplaceGroup();
            } else if (i < 80) {
                composer.startReplaceGroup(1069117072);
                strStringResource = StringResources_androidKt.stringResource(com.heytap.health.sunshine.R$string.health_sunshine_stat_vitamin_middle, composer, 0);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1069119920);
                strStringResource = StringResources_androidKt.stringResource(com.heytap.health.sunshine.R$string.health_sunshine_stat_vitamin_enough, composer, 0);
                composer.endReplaceGroup();
            }
            TextKt.m1514Text4IGK_g(strStringResource, (Modifier) null, ColorResources_androidKt.colorResource(i3, composer, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, ConfigPackage.FRAME_SIZE_4, 0, 131058);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit P(int i, int i2, int i3, Composer composer, int i4) {
        N(i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void Q(final VitaminChartData vitaminChartData, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-953146014);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(vitaminChartData) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-953146014, i2, -1, "com.heytap.health.sunshine.ui.compose.VitaminDChart (VitaminDetail.kt:418)");
            }
            final Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m4370constructorimpl(120));
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.sno
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VitaminDetailKt.R((Context) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(vitaminChartData);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.tno
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VitaminDetailKt.S(context, vitaminChartData, (VitaminDetailKt$VitaminDChart$1$1$1) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            AndroidView_androidKt.AndroidView(function1, modifierM589height3ABfNKs, (Function1) objRememberedValue2, composerStartRestartGroup, 54, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.uno
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VitaminDetailKt.T(vitaminChartData, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.view.View, com.heytap.health.sunshine.ui.compose.VitaminDetailKt$VitaminDChart$1$1$1] */
    public static final VitaminDetailKt$VitaminDChart$1$1$1 R(final Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ?? r02 = new BarChart(ctx) { // from class: com.heytap.health.sunshine.ui.compose.VitaminDetailKt$VitaminDChart$1$1$1
            {
                ViewPortHandler mViewPortHandler = this.mViewPortHandler;
                Intrinsics.checkNotNullExpressionValue(mViewPortHandler, "mViewPortHandler");
                YAxis mAxisLeft = this.mAxisLeft;
                Intrinsics.checkNotNullExpressionValue(mAxisLeft, "mAxisLeft");
                Transformer mLeftAxisTransformer = this.mLeftAxisTransformer;
                Intrinsics.checkNotNullExpressionValue(mLeftAxisTransformer, "mLeftAxisTransformer");
                this.mAxisRendererLeft = new SignsYAxisRenderer(mViewPortHandler, mAxisLeft, mLeftAxisTransformer);
                ViewPortHandler mViewPortHandler2 = this.mViewPortHandler;
                Intrinsics.checkNotNullExpressionValue(mViewPortHandler2, "mViewPortHandler");
                YAxis mAxisRight = this.mAxisRight;
                Intrinsics.checkNotNullExpressionValue(mAxisRight, "mAxisRight");
                Transformer mRightAxisTransformer = this.mRightAxisTransformer;
                Intrinsics.checkNotNullExpressionValue(mRightAxisTransformer, "mRightAxisTransformer");
                this.mAxisRendererRight = new SignsYAxisRenderer(mViewPortHandler2, mAxisRight, mRightAxisTransformer);
            }
        };
        r02.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return r02;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0145  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit S(Context context, VitaminChartData vitaminChartData, VitaminDetailKt$VitaminDChart$1$1$1 chart) {
        float fFloatValue;
        float fFloatValue2;
        List listEmptyList;
        List listEmptyList2;
        List<Pair<Integer, Float>> listA;
        List<Pair<Integer, Float>> listC;
        List<Pair<Integer, Float>> listA2;
        List<Pair<Integer, Float>> listC2;
        Float fValueOf;
        Intrinsics.checkNotNullParameter(chart, "chart");
        chart.getDescription().setEnabled(false);
        chart.getLegend().setEnabled(false);
        chart.setTouchEnabled(false);
        chart.setDrawGridBackground(false);
        chart.setDrawBorders(false);
        XAxis xAxis = chart.getXAxis();
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setDrawGridLines(false);
        xAxis.setDrawAxisLine(true);
        xAxis.setDrawLabels(true);
        xAxis.setTextColor(context.getColor(com.heytap.health.lib_chart.R$color.lib_core_charts_axis_label));
        xAxis.setTextSize(8.0f);
        xAxis.setGranularity(1.0f);
        xAxis.setCenterAxisLabels(false);
        xAxis.setLabelCount(7, false);
        xAxis.setValueFormatter(new a(vitaminChartData, context));
        Float fValueOf2 = null;
        if (vitaminChartData == null || (listC2 = vitaminChartData.c()) == null) {
            fFloatValue = 0.0f;
        } else {
            Iterator<T> it = listC2.iterator();
            if (it.hasNext()) {
                float fFloatValue3 = ((Number) ((Pair) it.next()).getSecond()).floatValue();
                while (it.hasNext()) {
                    fFloatValue3 = Math.max(fFloatValue3, ((Number) ((Pair) it.next()).getSecond()).floatValue());
                }
                fValueOf = Float.valueOf(fFloatValue3);
            } else {
                fValueOf = null;
            }
            if (fValueOf != null) {
                fFloatValue = fValueOf.floatValue();
            }
        }
        float f = 100.0f;
        if (fFloatValue > 100.0f) {
            f = (((int) (fFloatValue / 50)) + ((fFloatValue % 50.0f == 0.0f ? 1 : 0) ^ 1)) * 50.0f;
        }
        YAxis axisLeft = chart.getAxisLeft();
        axisLeft.setEnabled(true);
        axisLeft.setDrawGridLines(true);
        axisLeft.setDrawAxisLine(true);
        axisLeft.setDrawLabels(true);
        axisLeft.setTextColor(context.getColor(com.heytap.health.lib_chart.R$color.lib_core_charts_axis_label));
        axisLeft.setTextSize(8.0f);
        axisLeft.setAxisMinimum(0.0f);
        axisLeft.setAxisMaximum(f);
        axisLeft.setLabelCount(2, true);
        axisLeft.enableAxisLineDashedLine(4.0f, 5.0f, 0.0f);
        axisLeft.setValueFormatter(new b());
        if (vitaminChartData == null || (listA2 = vitaminChartData.a()) == null) {
            fFloatValue2 = 0.0f;
        } else {
            Iterator<T> it2 = listA2.iterator();
            if (it2.hasNext()) {
                float fFloatValue4 = ((Number) ((Pair) it2.next()).getSecond()).floatValue();
                while (it2.hasNext()) {
                    fFloatValue4 = Math.max(fFloatValue4, ((Number) ((Pair) it2.next()).getSecond()).floatValue());
                }
                fValueOf2 = Float.valueOf(fFloatValue4);
            }
            if (fValueOf2 != null) {
                fFloatValue2 = fValueOf2.floatValue();
            }
        }
        float f2 = 400.0f;
        if (fFloatValue2 > 400.0f) {
            f2 = 800.0f;
            if (fFloatValue2 > 800.0f) {
                f2 = ((((int) fFloatValue2) + 99) / 100) * 100;
            }
        }
        YAxis axisRight = chart.getAxisRight();
        axisRight.setEnabled(true);
        axisRight.setDrawGridLines(false);
        axisRight.setDrawAxisLine(true);
        axisRight.setDrawLabels(true);
        axisRight.setTextColor(context.getColor(com.heytap.health.lib_chart.R$color.lib_core_charts_axis_label));
        axisRight.setTextSize(8.0f);
        axisRight.setAxisMinimum(0.0f);
        axisRight.setAxisMaximum(f2);
        axisRight.setLabelCount(2, true);
        axisRight.enableAxisLineDashedLine(4.0f, 5.0f, 0.0f);
        axisRight.setValueFormatter(new c());
        if (vitaminChartData == null || (listC = vitaminChartData.c()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            List<Pair<Integer, Float>> list = listC;
            listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it3 = list.iterator();
            while (it3.hasNext()) {
                listEmptyList.add(new BarEntry(((Number) r14.component1()).intValue(), ((Number) ((Pair) it3.next()).component2()).floatValue()));
            }
        }
        if (vitaminChartData == null || (listA = vitaminChartData.a()) == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        } else {
            List<Pair<Integer, Float>> list2 = listA;
            listEmptyList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it4 = list2.iterator();
            while (it4.hasNext()) {
                listEmptyList2.add(new BarEntry(((Number) r7.component1()).intValue(), ((Number) ((Pair) it4.next()).component2()).floatValue()));
            }
        }
        BarDataSet barDataSet = new BarDataSet(listEmptyList, "");
        barDataSet.setGradientColor(context.getColor(com.heytap.health.sunshine.R$color.health_sunshine_vitamin_chart_left_start), context.getColor(com.heytap.health.sunshine.R$color.health_sunshine_vitamin_chart_left_end));
        barDataSet.setDrawValues(false);
        barDataSet.setAxisDependency(YAxis.AxisDependency.LEFT);
        BarDataSet barDataSet2 = new BarDataSet(listEmptyList2, "");
        barDataSet2.setGradientColor(context.getColor(com.heytap.health.sunshine.R$color.health_sunshine_vitamin_chart_right_start), context.getColor(com.heytap.health.sunshine.R$color.health_sunshine_vitamin_chart_right_end));
        barDataSet2.setDrawValues(false);
        barDataSet2.setAxisDependency(YAxis.AxisDependency.RIGHT);
        BarData barData = new BarData(barDataSet, barDataSet2);
        barData.setBarWidth(0.38f);
        chart.setData(barData);
        xAxis.setCenterAxisLabels(true);
        xAxis.setGranularity(1.0f);
        int iMax = Math.max(listEmptyList.size(), listEmptyList2.size());
        float groupWidth = barData.getGroupWidth(0.16f, 0.04f);
        xAxis.setAxisMinimum(0.0f);
        xAxis.setAxisMaximum((groupWidth * iMax) + 0.0f);
        chart.groupBars(0.0f, 0.16f, 0.04f);
        if (ml0.o(chart.getContext())) {
            int i = com.heytap.health.lib_chart.R$color.lib_core_charts_axis_label_night;
            xAxis.setTextColor(ContextCompat.getColor(context, i));
            axisLeft.setTextColor(ContextCompat.getColor(context, i));
            axisRight.setTextColor(ContextCompat.getColor(context, i));
        } else {
            int i2 = com.heytap.health.lib_chart.R$color.lib_core_charts_axis_label;
            xAxis.setTextColor(ContextCompat.getColor(context, i2));
            axisLeft.setTextColor(ContextCompat.getColor(context, i2));
            axisRight.setTextColor(ContextCompat.getColor(context, i2));
        }
        axisLeft.resetAxisMaximum();
        axisLeft.setAxisMaximum(f);
        axisLeft.setAxisMinimum(0.0f);
        chart.invalidate();
        return Unit.INSTANCE;
    }

    public static final Unit T(VitaminChartData vitaminChartData, int i, Composer composer, int i2) {
        Q(vitaminChartData, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void U(Composer composer, final int i) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(2065282631);
        if (i == 0 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2065282631, i, -1, "com.heytap.health.sunshine.ui.compose.VitaminDLegend (VitaminDetail.kt:574)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), 0.0f, Dp.m4370constructorimpl(16), 0.0f, 0.0f, 13, null);
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.HorizontalOrVertical spaceEvenly = arrangement.getSpaceEvenly();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceEvenly, companion2.getTop(), composerStartRestartGroup, 6);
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
            Alignment.Vertical centerVertically = companion2.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically, composerStartRestartGroup, 48);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy2, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            float f = 8;
            float f2 = 0;
            BoxKt.Box(BackgroundKt.m201backgroundbw27NRU(SizeKt.m603size3ABfNKs(companion, Dp.m4370constructorimpl(f)), ColorKt.Color(4286438656L), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f2))), composerStartRestartGroup, 0);
            float f3 = 4;
            SpacerKt.Spacer(SizeKt.m608width3ABfNKs(companion, Dp.m4370constructorimpl(f3)), composerStartRestartGroup, 6);
            String strStringResource = StringResources_androidKt.stringResource(com.heytap.health.sunshine.R$string.health_sunshine_vitamin_d_synthesis, composerStartRestartGroup, 0);
            long sp = TextUnitKt.getSp(10);
            int i2 = R$color.health_base_black_55alpha;
            TextKt.m1514Text4IGK_g(strStringResource, (Modifier) null, ColorResources_androidKt.colorResource(i2, composerStartRestartGroup, 0), sp, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 0, 131058);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            Alignment.Vertical centerVertically2 = companion2.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically2, composerStartRestartGroup, 48);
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
            Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRowMeasurePolicy3, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxKt.Box(BackgroundKt.m201backgroundbw27NRU(SizeKt.m603size3ABfNKs(companion, Dp.m4370constructorimpl(f)), ColorKt.Color(4278245853L), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f2))), composerStartRestartGroup, 0);
            SpacerKt.Spacer(SizeKt.m608width3ABfNKs(companion, Dp.m4370constructorimpl(f3)), composerStartRestartGroup, 6);
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.health.sunshine.R$string.health_sunshine_manual_record_legend, composerStartRestartGroup, 0), (Modifier) null, ColorResources_androidKt.colorResource(i2, composerStartRestartGroup, 0), TextUnitKt.getSp(10), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ConfigPackage.FRAME_SIZE_4, 0, 131058);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.wno
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VitaminDetailKt.V(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit V(int i, Composer composer, int i2) {
        U(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void W(final int i, final int i2, Composer composer, final int i3) {
        int i4;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(533163993);
        if ((i3 & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(i2) ? 32 : 16;
        }
        if ((i4 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(533163993, i4, -1, "com.heytap.health.sunshine.ui.compose.VitaminDStats (VitaminDetail.kt:369)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.HorizontalOrVertical spaceBetween = arrangement.getSpaceBetween();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, companion2.getTop(), composerStartRestartGroup, 6);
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
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            String strStringResource = StringResources_androidKt.stringResource(com.heytap.health.sunshine.R$string.health_sunshine_daily_sunshine_synthesis, composerStartRestartGroup, 0);
            long sp = TextUnitKt.getSp(12);
            int i5 = R$color.health_base_black_90alpha;
            float f = 4;
            TextKt.m1514Text4IGK_g(strStringResource, PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, 0.0f, 0.0f, Dp.m4370constructorimpl(f), 7, null), ColorResources_androidKt.colorResource(i5, composerStartRestartGroup, 0), sp, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 3120, 0, 131056);
            String str = "--";
            String strF = i > 0 ? c3d.f(i) : "--";
            long sp2 = TextUnitKt.getSp(20);
            FontWeight.Companion companion4 = FontWeight.INSTANCE;
            TextKt.m1514Text4IGK_g(strF, (Modifier) null, ColorResources_androidKt.colorResource(i5, composerStartRestartGroup, 0), sp2, (FontStyle) null, companion4.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 131026);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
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
            Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyColumnMeasurePolicy2, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.health.sunshine.R$string.health_sunshine_daily_manual_record, composerStartRestartGroup, 0), PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, 0.0f, 0.0f, Dp.m4370constructorimpl(f), 7, null), ColorResources_androidKt.colorResource(i5, composerStartRestartGroup, 0), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 3120, 0, 131056);
            if (i2 > 0) {
                str = c3d.h(i2) + " IU";
            }
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(str, (Modifier) null, ColorResources_androidKt.colorResource(i5, composerStartRestartGroup, 0), TextUnitKt.getSp(20), (FontStyle) null, companion4.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 199680, 0, 131026);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.vno
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VitaminDetailKt.X(i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit X(int i, int i2, int i3, Composer composer, int i4) {
        W(i, i2, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void Y(@NotNull final List<SunshineStat> sunshineStats, final int i, @Nullable Function1<? super Integer, Unit> function1, @Nullable Composer composer, final int i2, final int i3) {
        int i4;
        int i5;
        Function1<? super Integer, Unit> function12;
        int i6;
        Object objRememberedValue;
        Composer.Companion companion;
        MutableState mutableState;
        List<VitaminIntakeRecord> listA0;
        boolean zChangedInstance;
        Object objRememberedValue2;
        MutableState mutableState2;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(sunshineStats, "sunshineStats");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1008293343);
        if ((i2 & 6) == 0) {
            i4 = (composerStartRestartGroup.changedInstance(sunshineStats) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 = i;
            i4 |= composerStartRestartGroup.changed(i5) ? 32 : 16;
        } else {
            i5 = i;
        }
        int i7 = i3 & 4;
        if (i7 == 0) {
            if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                function12 = function1;
                i4 |= composerStartRestartGroup.changedInstance(function12) ? 256 : 128;
            }
            i6 = i4;
            if ((i6 & 147) == 146 || !composerStartRestartGroup.getSkipping()) {
                if (i7 != 0) {
                    function12 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1008293343, i6, -1, "com.heytap.health.sunshine.ui.compose.VitaminDetail (VitaminDetail.kt:121)");
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                companion = Composer.INSTANCE;
                if (objRememberedValue == companion.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new VitaminAnalyzeData(0, 0, 0, null, 15, null), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableState = (MutableState) objRememberedValue;
                listA0 = a0(sunshineStats);
                Object[] objArr = {listA0, sunshineStats, Integer.valueOf(i5), fw8.a.b("VitaminDetail")};
                zChangedInstance = composerStartRestartGroup.changedInstance(listA0) | composerStartRestartGroup.changedInstance(sunshineStats) | ((i6 & 112) != 32);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance || objRememberedValue2 == companion.getEmpty()) {
                    mutableState2 = mutableState;
                    VitaminDetailKt$VitaminDetail$1$1 vitaminDetailKt$VitaminDetail$1$1 = new VitaminDetailKt$VitaminDetail$1$1(mutableState2, listA0, sunshineStats, i, null);
                    composerStartRestartGroup.updateRememberedValue(vitaminDetailKt$VitaminDetail$1$1);
                    objRememberedValue2 = vitaminDetailKt$VitaminDetail$1$1;
                } else {
                    mutableState2 = mutableState;
                }
                EffectsKt.LaunchedEffect(objArr, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue2, composerStartRestartGroup, 0);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                float f = 16;
                Modifier modifierM554padding3ABfNKs = PaddingKt.m554padding3ABfNKs(companion2, Dp.m4370constructorimpl(f));
                composerStartRestartGroup.startReplaceableGroup(-483455358);
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor = companion3.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM554padding3ABfNKs);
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
                G(listA0, ((VitaminAnalyzeData) mutableState2.getValue()).getTodayIntake(), function12, composerStartRestartGroup, i6 & 896, 0);
                SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion2, Dp.m4370constructorimpl(f)), composerStartRestartGroup, 6);
                v((VitaminAnalyzeData) mutableState2.getValue(), composerStartRestartGroup, 0);
                SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion2, Dp.m4370constructorimpl(f)), composerStartRestartGroup, 6);
                x(composerStartRestartGroup, 0);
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
            final Function1<? super Integer, Unit> function13 = function12;
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.qno
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VitaminDetailKt.Z(sunshineStats, i, function13, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i4 |= RendererCapabilities.DECODER_SUPPORT_MASK;
        function12 = function1;
        i6 = i4;
        if ((i6 & 147) == 146) {
            if (i7 != 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
            }
            mutableState = (MutableState) objRememberedValue;
            listA0 = a0(sunshineStats);
            Object[] objArr2 = {listA0, sunshineStats, Integer.valueOf(i5), fw8.a.b("VitaminDetail")};
            zChangedInstance = composerStartRestartGroup.changedInstance(listA0) | composerStartRestartGroup.changedInstance(sunshineStats) | ((i6 & 112) != 32);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                mutableState2 = mutableState;
                VitaminDetailKt$VitaminDetail$1$1 vitaminDetailKt$VitaminDetail$1$12 = new VitaminDetailKt$VitaminDetail$1$1(mutableState2, listA0, sunshineStats, i, null);
                composerStartRestartGroup.updateRememberedValue(vitaminDetailKt$VitaminDetail$1$12);
                objRememberedValue2 = vitaminDetailKt$VitaminDetail$1$12;
                EffectsKt.LaunchedEffect(objArr2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue2, composerStartRestartGroup, 0);
                Modifier.Companion companion22 = Modifier.INSTANCE;
                float f2 = 16;
                Modifier modifierM554padding3ABfNKs2 = PaddingKt.m554padding3ABfNKs(companion22, Dp.m4370constructorimpl(f2));
                composerStartRestartGroup.startReplaceableGroup(-483455358);
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion32 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor2 = companion32.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM554padding3ABfNKs2);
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
                    G(listA0, ((VitaminAnalyzeData) mutableState2.getValue()).getTodayIntake(), function12, composerStartRestartGroup, i6 & 896, 0);
                    SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion22, Dp.m4370constructorimpl(f2)), composerStartRestartGroup, 6);
                    v((VitaminAnalyzeData) mutableState2.getValue(), composerStartRestartGroup, 0);
                    SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion22, Dp.m4370constructorimpl(f2)), composerStartRestartGroup, 6);
                    x(composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
            }
        }
        final Function1 function132 = function12;
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final Unit Z(List list, int i, Function1 function1, int i2, int i3, Composer composer, int i4) {
        Y(list, i, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    public static final List<VitaminIntakeRecord> a0(List<SunshineStat> list) {
        ArrayList<SunshineStat> arrayList = new ArrayList();
        for (Object obj : list) {
            SunshineStat sunshineStat = (SunshineStat) obj;
            if (sunshineStat.getVitaminDIngestion() > 0 && sunshineStat.getVitaminDIngestionTime() > 0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (SunshineStat sunshineStat2 : arrayList) {
            arrayList2.add(new VitaminIntakeRecord(sunshineStat2.getVitaminDIngestionTime(), sunshineStat2.getVitaminDIngestion()));
        }
        return arrayList2;
    }

    public static final int b0(int i, int i2) {
        return (i == 0 && i2 == 0) ? com.heytap.health.health_base.R$string.health_base_no_data : i < 30 ? i2 >= 400 ? com.heytap.health.sunshine.R$string.health_sunshine_suggestion_low_sun_high_manual_1 : com.heytap.health.sunshine.R$string.health_sunshine_suggestion_low_sun_low_manual_1 : i < 80 ? i2 >= 400 ? com.heytap.health.sunshine.R$string.health_sunshine_suggestion_mid_sun_high_manual_1 : com.heytap.health.sunshine.R$string.health_sunshine_suggestion_mid_sun_low_manual_1 : i2 >= 400 ? com.heytap.health.sunshine.R$string.health_sunshine_suggestion_high_sun_high_manual_1 : com.heytap.health.sunshine.R$string.health_sunshine_suggestion_high_sun_low_manual_1;
    }

    public static final void c0(Context context, int i, final Function1<? super Integer, Unit> function1) {
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.lib_core_list_select_dialog_view, (ViewGroup) null);
        final BaseSelectPicker baseSelectPicker = (BaseSelectPicker) viewInflate.findViewById(R$id.picker);
        baseSelectPicker.initBasicDataInfo(context.getResources().getIntArray(R$array.health_sunshine_vitamin_for_selector), " IU");
        int iP = hnh.m("sunshine_share_preference").p("vitamin_d_intake", 400);
        if (i <= 0) {
            i = iP;
        }
        baseSelectPicker.setSelectedData(i);
        new HealthAlertDialogBuilder(context).setTitle(com.heytap.health.sunshine.R$string.health_sunshine_vitamin_insert_title).f0(80).setPositiveButton(R$string.lib_base_dialog_confirm, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.zno
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                VitaminDetailKt.d0(baseSelectPicker, function1, dialogInterface, i2);
            }
        }).setNegativeButton(R$string.lib_base_share_dialog_cancel, null).setCancelable(true).setView(viewInflate).show();
    }

    public static final void d0(BaseSelectPicker baseSelectPicker, Function1 function1, DialogInterface dialogInterface, int i) {
        int selectedData = baseSelectPicker.getSelectedData();
        if (function1 != null) {
            function1.invoke(Integer.valueOf(selectedData));
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    @Preview(locale = "zh-rCN")
    public static final void v(@PreviewParameter(provider = VitaminAnalyzeDataPreviewParameter.class) final VitaminAnalyzeData vitaminAnalyzeData, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-851671545);
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changedInstance(vitaminAnalyzeData) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-851671545, i2, -1, "com.heytap.health.sunshine.ui.compose.AnalysisAndSuggestion (VitaminDetail.kt:312)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierZ = k5l.z(companion);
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
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.health.sunshine.R$string.health_sunshine_analysis_title, composerStartRestartGroup, 0), (Modifier) null, ColorResources_androidKt.colorResource(R$color.health_base_black_90alpha, composerStartRestartGroup, 0), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 131026);
            float f = 12;
            BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.m589height3ABfNKs(PaddingKt.m556paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), 0.0f, Dp.m4370constructorimpl(f), 1, null), Dp.m4370constructorimpl((float) 0.33d)), ColorResources_androidKt.colorResource(R$color.health_base_black_20alpha, composerStartRestartGroup, 0), null, 2, null), composerStartRestartGroup, 0);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(b0(vitaminAnalyzeData != null ? vitaminAnalyzeData.getDailySunshineSynthesis() : 0, vitaminAnalyzeData != null ? vitaminAnalyzeData.getDailyManualRecord() : 0), composerStartRestartGroup, 0), (Modifier) null, ColorResources_androidKt.colorResource(R$color.health_base_black_55alpha, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 0, 131058);
            composerStartRestartGroup = composerStartRestartGroup;
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f)), composerStartRestartGroup, 6);
            Modifier modifierM554padding3ABfNKs = PaddingKt.m554padding3ABfNKs(BackgroundKt.m201backgroundbw27NRU(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(R$color.health_base_black, composerStartRestartGroup, 0), 0.02f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f))), Dp.m4370constructorimpl(f));
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM554padding3ABfNKs);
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
            W(vitaminAnalyzeData != null ? vitaminAnalyzeData.getDailySunshineSynthesis() : 0, vitaminAnalyzeData != null ? vitaminAnalyzeData.getDailyManualRecord() : 0, composerStartRestartGroup, 0);
            Q(vitaminAnalyzeData != null ? vitaminAnalyzeData.getChartData() : null, composerStartRestartGroup, 0);
            U(composerStartRestartGroup, 0);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.foo
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VitaminDetailKt.w(vitaminAnalyzeData, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit w(VitaminAnalyzeData vitaminAnalyzeData, int i, Composer composer, int i2) {
        v(vitaminAnalyzeData, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void x(Composer composer, final int i) {
        final MutableState mutableState;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1614982102);
        if (i == 0 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1614982102, i, -1, "com.heytap.health.sunshine.ui.compose.Knowledge (VitaminDetail.kt:624)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = CollectionsKt.listOf((Object[]) new KnowledgeCardRes[]{new KnowledgeCardRes(com.heytap.health.sunshine.R$string.health_sunshine_knowledge_card1_title, com.heytap.health.sunshine.R$string.health_sunshine_knowledge_card1_content), new KnowledgeCardRes(com.heytap.health.sunshine.R$string.health_sunshine_knowledge_card2_title, com.heytap.health.sunshine.R$string.health_sunshine_knowledge_card2_content), new KnowledgeCardRes(com.heytap.health.sunshine.R$string.health_sunshine_knowledge_card3_title, com.heytap.health.sunshine.R$string.health_sunshine_knowledge_card3_content), new KnowledgeCardRes(com.heytap.health.sunshine.R$string.health_sunshine_knowledge_card4_title, com.heytap.health.sunshine.R$string.health_sunshine_knowledge_card4_content), new KnowledgeCardRes(com.heytap.health.sunshine.R$string.health_sunshine_knowledge_card5_title, com.heytap.health.sunshine.R$string.health_sunshine_knowledge_card5_content)});
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final List list = (List) objRememberedValue;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState2 = (MutableState) objRememberedValue2;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierZ = k5l.z(companion2);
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
            Arrangement.HorizontalOrVertical spaceBetween = arrangement.getSpaceBetween();
            Alignment.Vertical centerVertically = companion3.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composerStartRestartGroup, 54);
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
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.health.sunshine.R$string.health_sunshine_knowledge_title, composerStartRestartGroup, 0), (Modifier) null, ColorResources_androidKt.colorResource(R$color.health_base_black, composerStartRestartGroup, 0), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 131026);
            String strStringResource = StringResources_androidKt.stringResource(com.heytap.health.sunshine.R$string.health_sunshine_knowledge_switch, composerStartRestartGroup, 0);
            long sp = TextUnitKt.getSp(14);
            long jColor = ColorKt.Color(4278216447L);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue3;
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(list);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue4 == companion.getEmpty()) {
                mutableState = mutableState2;
                objRememberedValue4 = new Function0() { // from class: com.oplus.aiunit.vision.ioo
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VitaminDetailKt.A(list, mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            } else {
                mutableState = mutableState2;
            }
            TextKt.m1514Text4IGK_g(strStringResource, ClickableKt.m234clickableO2vRcR0$default(companion2, mutableInteractionSource, null, false, null, null, (Function0) objRememberedValue4, 28, null), jColor, sp, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 3456, 0, 131056);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.m589height3ABfNKs(PaddingKt.m556paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(companion2, 0.0f, 1, null), 0.0f, Dp.m4370constructorimpl(12), 1, null), Dp.m4370constructorimpl((float) 0.33d)), ColorResources_androidKt.colorResource(R$color.health_base_black_20alpha, composerStartRestartGroup, 0), null, 2, null), composerStartRestartGroup, 0);
            Integer numValueOf = Integer.valueOf(y(mutableState));
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == companion.getEmpty()) {
                objRememberedValue5 = new Function1() { // from class: com.oplus.aiunit.vision.joo
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VitaminDetailKt.B((AnimatedContentTransitionScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            AnimatedContentKt.AnimatedContent(numValueOf, null, (Function1) objRememberedValue5, null, null, null, ComposableLambdaKt.rememberComposableLambda(-606721174, true, new Function4() { // from class: com.oplus.aiunit.vision.koo
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return VitaminDetailKt.E(list, (AnimatedContentScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 1573248, 58);
            composer2 = composerStartRestartGroup;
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.rno
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VitaminDetailKt.F(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final int y(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    public static final void z(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }
}
