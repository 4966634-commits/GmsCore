package com.heytap.sports.recommend.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.NinePatch;
import android.graphics.drawable.NinePatchDrawable;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.CubicBezierEasing;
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
import androidx.compose.foundation.layout.SpacerKt;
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
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawScope;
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
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.WavUtil;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.devicemanager.client.call.DMCallException;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.health_base.R$color;
import com.heytap.health.protocol.workout.WorkoutProto$ErrorCode;
import com.heytap.health.protocol.workout.WorkoutProto$PHONE_FATMAX;
import com.heytap.health.protocol.workout.WorkoutProto$StartSport;
import com.heytap.health.protocol.workout.WorkoutProto$sportStrength;
import com.heytap.sports.recommend.R$drawable;
import com.heytap.sports.recommend.R$string;
import com.heytap.sports.recommend.bean.AnalyzeResult;
import com.heytap.sports.recommend.bean.Data1;
import com.heytap.sports.recommend.bean.Data2;
import com.heytap.sports.recommend.bean.EntryData;
import com.heytap.sports.recommend.bean.HealthCell;
import com.heytap.sports.recommend.bean.HealthCellStatus;
import com.heytap.sports.recommend.bean.HealthStatus;
import com.heytap.sports.recommend.bean.HealthStatusId;
import com.heytap.sports.recommend.bean.MenstrualCell;
import com.heytap.sports.recommend.bean.MenstrualStatusV2;
import com.heytap.sports.recommend.bean.Task1;
import com.heytap.sports.recommend.bean.Task2;
import com.heytap.sports.recommend.ui.RecommendResultKt;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.RecommendSportResultBean;
import com.oplus.aiunit.vision.btf;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.cuf;
import com.oplus.aiunit.vision.euf;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fuf;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.ip4;
import com.oplus.aiunit.vision.kp4;
import com.oplus.aiunit.vision.kq4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.qi7;
import com.oplus.aiunit.vision.v15;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.ytf;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.random.Random;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a#\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\u0007\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a'\u0010\u000e\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a5\u0010\u0015\u001a\u00020\u00042\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a+\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00112\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0017\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\tH\u0003¢\u0006\u0004\b\u001f\u0010 \u001a\u001f\u0010%\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&\u001a/\u0010+\u001a\u00020*2\u0006\u0010'\u001a\u00020\u00022\u0006\u0010$\u001a\u00020#2\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010(H\u0000¢\u0006\u0004\b+\u0010,\u001a'\u0010.\u001a\u00020-2\u0006\u0010$\u001a\u00020#2\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010(H\u0000¢\u0006\u0004\b.\u0010/\u001a\u000f\u00100\u001a\u00020\u0004H\u0007¢\u0006\u0004\b0\u00101\u001a'\u00102\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020#2\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010(H\u0000¢\u0006\u0004\b2\u00103¨\u0006:²\u0006\u0010\u00104\u001a\u0004\u0018\u00010\u001a8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00105\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002²\u0006\f\u00107\u001a\u0002068\nX\u008a\u0084\u0002²\u0006\f\u00108\u001a\u00020\u00118\nX\u008a\u0084\u0002²\u0006\f\u00109\u001a\u00020\u00118\nX\u008a\u0084\u0002"}, d2 = {"Lcom/heytap/sports/recommend/bean/AnalyzeResult;", "analysisData", "", "fatmaxCapabilityRefreshToken", "", CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/sports/recommend/bean/AnalyzeResult;ILandroidx/compose/runtime/Composer;II)V", "u", "(Lcom/heytap/sports/recommend/bean/AnalyzeResult;ILandroidx/compose/runtime/Composer;I)V", "", DBHealthReviewPlan.TITLE, "contentStr", "Landroidx/compose/ui/graphics/Color;", "textColor", "z", "(Ljava/lang/String;Ljava/lang/String;JLandroidx/compose/runtime/Composer;I)V", "", "Lcom/oplus/aiunit/vision/ztf;", "dataList", "Lkotlin/Function1;", "onCurrentSportChanged", "B", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "bean", "Landroidx/compose/ui/Modifier;", "modifier", "", "clickEnabled", "R", "(Lcom/oplus/aiunit/vision/ztf;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/Composer;II)V", "text", "q", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "Landroid/content/Context;", "context", "Lcom/heytap/sports/recommend/bean/Data2;", NotificationCompat.CATEGORY_RECOMMENDATION, "Y", "(Landroid/content/Context;Lcom/heytap/sports/recommend/bean/Data2;)V", "time", "", "deviceSupportedSports", "Lcom/heytap/health/protocol/workout/WorkoutProto$StartSport;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(ILcom/heytap/sports/recommend/bean/Data2;Ljava/util/Set;)Lcom/heytap/health/protocol/workout/WorkoutProto$StartSport;", "Lcom/heytap/health/protocol/workout/WorkoutProto$PHONE_FATMAX;", ExifInterface.LONGITUDE_WEST, "(Lcom/heytap/sports/recommend/bean/Data2;Ljava/util/Set;)Lcom/heytap/health/protocol/workout/WorkoutProto$PHONE_FATMAX;", "P", "(Landroidx/compose/runtime/Composer;I)V", "X", "(Lcom/heytap/sports/recommend/bean/Data2;Ljava/util/Set;)Z", "currentSportSupportsFatmax", "curIndex", "", "progressTemp", "curBean", "nextBean", "recommend_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommendResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommendResult.kt\ncom/heytap/sports/recommend/ui/RecommendResultKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 10 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 11 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 12 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 13 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n+ 14 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 15 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,755:1\n1225#2,3:756\n1228#2,3:760\n1225#2,6:845\n1225#2,6:851\n1225#2,6:953\n1225#2,6:959\n1225#2,6:965\n1225#2,6:971\n1225#2,6:978\n1225#2,6:985\n1225#2,6:1099\n1225#2,6:1106\n1225#2,6:1122\n1225#2,6:1344\n1225#2,6:1350\n1#3:759\n154#4:763\n154#4:799\n154#4:800\n154#4:836\n154#4:857\n154#4:858\n154#4:859\n154#4:860\n154#4:907\n154#4:984\n154#4:1026\n154#4:1062\n154#4:1098\n154#4:1105\n154#4:1117\n164#4:1118\n154#4:1119\n154#4:1120\n154#4:1121\n154#4:1247\n154#4:1284\n154#4:1285\n154#4:1286\n154#4:1292\n154#4:1329\n154#4:1330\n154#4:1331\n154#4:1343\n154#4:1374\n74#5,6:764\n80#5:798\n74#5,6:801\n80#5:835\n84#5:865\n84#5:870\n73#5,7:871\n80#5:906\n84#5:952\n74#5,6:1027\n80#5:1061\n84#5:1171\n74#5,6:1212\n80#5:1246\n84#5:1341\n78#6,11:770\n78#6,11:807\n91#6:864\n91#6:869\n78#6,11:878\n78#6,11:914\n91#6:946\n91#6:951\n78#6,11:997\n78#6,11:1033\n78#6,11:1069\n91#6:1115\n78#6,11:1133\n91#6:1165\n91#6:1170\n91#6:1175\n78#6,11:1183\n78#6,11:1218\n78#6,11:1255\n91#6:1290\n78#6,11:1300\n91#6:1335\n91#6:1340\n91#6:1359\n456#7,8:781\n464#7,3:795\n456#7,8:818\n464#7,3:832\n467#7,3:861\n467#7,3:866\n456#7,8:889\n464#7,3:903\n456#7,8:925\n464#7,3:939\n467#7,3:943\n467#7,3:948\n456#7,8:1008\n464#7,3:1022\n456#7,8:1044\n464#7,3:1058\n456#7,8:1080\n464#7,3:1094\n467#7,3:1112\n456#7,8:1144\n464#7,3:1158\n467#7,3:1162\n467#7,3:1167\n467#7,3:1172\n456#7,8:1194\n464#7,3:1208\n456#7,8:1229\n464#7,3:1243\n456#7,8:1266\n464#7,3:1280\n467#7,3:1287\n456#7,8:1311\n464#7,3:1325\n467#7,3:1332\n467#7,3:1337\n467#7,3:1356\n3737#8,6:789\n3737#8,6:826\n3737#8,6:897\n3737#8,6:933\n3737#8,6:1016\n3737#8,6:1052\n3737#8,6:1088\n3737#8,6:1152\n3737#8,6:1202\n3737#8,6:1237\n3737#8,6:1274\n3737#8,6:1319\n774#9:837\n865#9,2:838\n1573#9:840\n1604#9,4:841\n87#10,6:908\n93#10:942\n97#10:947\n87#10,6:1177\n93#10:1211\n86#10,7:1248\n93#10:1283\n97#10:1291\n86#10,7:1293\n93#10:1328\n97#10:1336\n97#10:1360\n77#11:977\n77#11:1342\n68#12,6:991\n74#12:1025\n68#12,6:1063\n74#12:1097\n78#12:1116\n69#12,5:1128\n74#12:1161\n78#12:1166\n78#12:1176\n1099#13:1361\n928#13,6:1362\n928#13,6:1368\n81#14:1375\n107#14,2:1376\n81#14:1378\n107#14,2:1379\n81#14:1381\n81#14:1382\n81#14:1383\n246#15:1384\n*S KotlinDebug\n*F\n+ 1 RecommendResult.kt\ncom/heytap/sports/recommend/ui/RecommendResultKt\n*L\n122#1:756,3\n122#1:760,3\n221#1:845,6\n231#1:851,6\n322#1:953,6\n332#1:959,6\n335#1:965,6\n340#1:971,6\n363#1:978,6\n379#1:985,6\n403#1:1099,6\n418#1:1106,6\n444#1:1122,6\n573#1:1344,6\n574#1:1350,6\n126#1:763\n145#1:799\n150#1:800\n181#1:836\n240#1:857\n264#1:858\n279#1:859\n287#1:860\n305#1:907\n377#1:984\n389#1:1026\n393#1:1062\n402#1:1098\n417#1:1105\n428#1:1117\n431#1:1118\n432#1:1119\n436#1:1120\n439#1:1121\n516#1:1247\n520#1:1284\n524#1:1285\n527#1:1286\n535#1:1292\n539#1:1329\n543#1:1330\n546#1:1331\n568#1:1343\n728#1:1374\n125#1:764,6\n125#1:798\n148#1:801,6\n148#1:835\n148#1:865\n125#1:870\n298#1:871,7\n298#1:906\n298#1:952\n386#1:1027,6\n386#1:1061\n386#1:1171\n512#1:1212,6\n512#1:1246\n512#1:1341\n125#1:770,11\n148#1:807,11\n148#1:864\n125#1:869\n298#1:878,11\n305#1:914,11\n305#1:946\n298#1:951\n375#1:997,11\n386#1:1033,11\n391#1:1069,11\n391#1:1115\n437#1:1133,11\n437#1:1165\n386#1:1170\n375#1:1175\n508#1:1183,11\n512#1:1218,11\n517#1:1255,11\n517#1:1290\n536#1:1300,11\n536#1:1335\n512#1:1340\n508#1:1359\n125#1:781,8\n125#1:795,3\n148#1:818,8\n148#1:832,3\n148#1:861,3\n125#1:866,3\n298#1:889,8\n298#1:903,3\n305#1:925,8\n305#1:939,3\n305#1:943,3\n298#1:948,3\n375#1:1008,8\n375#1:1022,3\n386#1:1044,8\n386#1:1058,3\n391#1:1080,8\n391#1:1094,3\n391#1:1112,3\n437#1:1144,8\n437#1:1158,3\n437#1:1162,3\n386#1:1167,3\n375#1:1172,3\n508#1:1194,8\n508#1:1208,3\n512#1:1229,8\n512#1:1243,3\n517#1:1266,8\n517#1:1280,3\n517#1:1287,3\n536#1:1311,8\n536#1:1325,3\n536#1:1332,3\n512#1:1337,3\n508#1:1356,3\n125#1:789,6\n148#1:826,6\n298#1:897,6\n305#1:933,6\n375#1:1016,6\n386#1:1052,6\n391#1:1088,6\n437#1:1152,6\n508#1:1202,6\n512#1:1237,6\n517#1:1274,6\n536#1:1319,6\n200#1:837\n200#1:838,2\n201#1:840\n201#1:841,4\n305#1:908,6\n305#1:942\n305#1:947\n508#1:1177,6\n508#1:1211\n517#1:1248,7\n517#1:1283\n517#1:1291\n536#1:1293,7\n536#1:1328\n536#1:1336\n508#1:1360\n362#1:977\n555#1:1342\n375#1:991,6\n375#1:1025\n391#1:1063,6\n391#1:1097\n391#1:1116\n437#1:1128,5\n437#1:1161\n437#1:1166\n375#1:1176\n589#1:1361\n591#1:1362,6\n600#1:1368,6\n221#1:1375\n221#1:1376,2\n322#1:1378\n322#1:1379,2\n327#1:1381\n332#1:1382\n335#1:1383\n382#1:1384\n*E\n"})
/* loaded from: classes7.dex */
public final class RecommendResultKt {
    public static final Unit A(String str, String str2, long j, int i, Composer composer, int i2) {
        z(str, str2, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:171:0x0679  */
    /* JADX WARN: Removed duplicated region for block: B:174:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0085  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void B(@NotNull final List<RecommendSportResultBean> dataList, @Nullable Function1<? super RecommendSportResultBean, Unit> function1, @Nullable Composer composer, final int i, final int i2) {
        int i3;
        Function1<? super RecommendSportResultBean, Unit> function12;
        byte[] ninePatchChunk;
        NinePatchDrawable ninePatchDrawable;
        State state;
        final Function1<? super RecommendSportResultBean, Unit> function13;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Composer composerStartRestartGroup = composer.startRestartGroup(421037246);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(dataList) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 == 0) {
            if ((i & 48) == 0) {
                function12 = function1;
                i3 |= composerStartRestartGroup.changedInstance(function12) ? 32 : 16;
            }
            if ((i3 & 19) == 18 || !composerStartRestartGroup.getSkipping()) {
                final Function1<? super RecommendSportResultBean, Unit> function14 = i4 == 0 ? null : function12;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(421037246, i3, -1, "com.heytap.sports.recommend.ui.RecommendSportResultCard (RecommendResult.kt:317)");
                }
                if (!dataList.isEmpty()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup2 != null) {
                        scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.otf
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return RecommendResultKt.C(dataList, function14, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                long jColorResource = ColorResources_androidKt.colorResource(R$color.health_base_black, composerStartRestartGroup, 0);
                boolean zChanged = composerStartRestartGroup.changed(dataList);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                final MutableState mutableState = (MutableState) objRememberedValue;
                Function1<? super RecommendSportResultBean, Unit> function15 = function14;
                int i5 = i3;
                final State<Float> stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(D(mutableState), AnimationSpecKt.tween$default(750, 0, new CubicBezierEasing(0.2f, 0.0f, 0.2f, 1.0f), 2, null), 0.0f, null, null, composerStartRestartGroup, 48, 28);
                composerStartRestartGroup = composerStartRestartGroup;
                boolean zChanged2 = composerStartRestartGroup.changed(F(stateAnimateFloatAsState)) | composerStartRestartGroup.changed(dataList);
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.oplus.aiunit.vision.ptf
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendResultKt.G(dataList, stateAnimateFloatAsState);
                        }
                    });
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                State state2 = (State) objRememberedValue2;
                boolean zChanged3 = composerStartRestartGroup.changed(F(stateAnimateFloatAsState)) | composerStartRestartGroup.changed(dataList);
                Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.oplus.aiunit.vision.qtf
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendResultKt.I(dataList, stateAnimateFloatAsState);
                        }
                    });
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                State state3 = (State) objRememberedValue3;
                RecommendSportResultBean recommendSportResultBeanH = H(state2);
                boolean zChanged4 = ((i5 & 112) == 32) | composerStartRestartGroup.changed(state2);
                Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (zChanged4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new RecommendResultKt$RecommendSportResultCard$2$1(function15, state2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                EffectsKt.LaunchedEffect(recommendSportResultBeanH, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue4, composerStartRestartGroup, 0);
                final float F = F(stateAnimateFloatAsState) - ((int) F(stateAnimateFloatAsState));
                final float f = 1.0f - F;
                final float f2 = ((1 - F) * 0.25f) + 0.75f;
                final float f3 = (0.25f * F) + 0.75f;
                boolean z = F == 0.0f;
                boolean z2 = dataList.size() <= 1;
                Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
                boolean zChanged5 = composerStartRestartGroup.changed(context);
                Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (zChanged5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inScaled = false;
                    Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), R$drawable.recommend_sport_card_bg, options);
                    if (bitmapDecodeResource == null || (ninePatchChunk = bitmapDecodeResource.getNinePatchChunk()) == null || !NinePatch.isNinePatchChunk(ninePatchChunk)) {
                        state = state2;
                        ninePatchDrawable = null;
                    } else {
                        state = state2;
                        ninePatchDrawable = new NinePatchDrawable(context.getResources(), new NinePatch(bitmapDecodeResource, ninePatchChunk));
                    }
                    composerStartRestartGroup.updateRememberedValue(ninePatchDrawable);
                    objRememberedValue5 = ninePatchDrawable;
                } else {
                    state = state2;
                }
                final NinePatchDrawable ninePatchDrawable2 = (NinePatchDrawable) objRememberedValue5;
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM608width3ABfNKs = SizeKt.m608width3ABfNKs(companion, Dp.m4370constructorimpl(296));
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(ninePatchDrawable2);
                Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function1() { // from class: com.oplus.aiunit.vision.rtf
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RecommendResultKt.K(ninePatchDrawable2, (DrawScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                Modifier modifierDrawBehind = DrawModifierKt.drawBehind(modifierM608width3ABfNKs, (Function1) objRememberedValue6);
                composerStartRestartGroup.startReplaceableGroup(733328855);
                Alignment.Companion companion2 = Alignment.INSTANCE;
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor = companion3.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierDrawBehind);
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
                float f4 = 12;
                Modifier modifierM557paddingqDBjuR0 = PaddingKt.m557paddingqDBjuR0(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), Dp.m4370constructorimpl(6), Dp.m4370constructorimpl(f4), Dp.m4370constructorimpl(16), Dp.m4370constructorimpl(f4));
                composerStartRestartGroup.startReplaceableGroup(-483455358);
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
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
                float f5 = 78;
                Modifier modifierClipToBounds = ClipKt.clipToBounds(SizeKt.m591heightInVpY3zN4$default(companion, Dp.m4370constructorimpl(f5), 0.0f, 2, null));
                composerStartRestartGroup.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor3 = companion3.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierClipToBounds);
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
                Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRememberBoxMeasurePolicy2, companion3.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion3.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion3.getSetCompositeKeyHash();
                if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                RecommendSportResultBean recommendSportResultBeanH2 = H(state);
                Modifier modifierM591heightInVpY3zN4$default = SizeKt.m591heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), Dp.m4370constructorimpl(f5), 0.0f, 2, null);
                boolean zChanged6 = composerStartRestartGroup.changed(F) | composerStartRestartGroup.changed(f2) | composerStartRestartGroup.changed(f);
                Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (zChanged6 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = new Function1() { // from class: com.oplus.aiunit.vision.stf
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RecommendResultKt.L(F, f2, f, (GraphicsLayerScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                boolean z3 = z;
                R(recommendSportResultBeanH2, GraphicsLayerModifierKt.graphicsLayer(modifierM591heightInVpY3zN4$default, (Function1) objRememberedValue7), z3, composerStartRestartGroup, 0, 0);
                RecommendSportResultBean recommendSportResultBeanJ = J(state3);
                Modifier modifierM591heightInVpY3zN4$default2 = SizeKt.m591heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), Dp.m4370constructorimpl(f5), 0.0f, 2, null);
                boolean zChanged7 = composerStartRestartGroup.changed(F) | composerStartRestartGroup.changed(f3);
                Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (zChanged7 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = new Function1() { // from class: com.oplus.aiunit.vision.etf
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RecommendResultKt.M(F, f3, (GraphicsLayerScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                R(recommendSportResultBeanJ, GraphicsLayerModifierKt.graphicsLayer(modifierM591heightInVpY3zN4$default2, (Function1) objRememberedValue8), z3, composerStartRestartGroup, 0, 0);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                if (z2) {
                    function13 = function15;
                    composerStartRestartGroup.startReplaceGroup(1737543080);
                } else {
                    composerStartRestartGroup.startReplaceGroup(1756186108);
                    SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(9)), composerStartRestartGroup, 6);
                    BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl((float) 0.5d)), Dp.m4370constructorimpl(10), 0.0f, 0.0f, 0.0f, 14, null), 0.0f, 1, null), Color.m2058copywmQWz5c$default(jColorResource, 0.12f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), composerStartRestartGroup, 0);
                    SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f4)), composerStartRestartGroup, 6);
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(f4), 0.0f, 0.0f, 0.0f, 14, null), 0.0f, 1, null);
                    Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                    Composer.Companion companion4 = Composer.INSTANCE;
                    if (objRememberedValue9 == companion4.getEmpty()) {
                        objRememberedValue9 = InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                    }
                    MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue9;
                    boolean zChanged8 = composerStartRestartGroup.changed(mutableState);
                    Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                    if (zChanged8 || objRememberedValue10 == companion4.getEmpty()) {
                        objRememberedValue10 = new Function0() { // from class: com.oplus.aiunit.vision.ftf
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendResultKt.N(mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    }
                    Modifier modifierM234clickableO2vRcR0$default = ClickableKt.m234clickableO2vRcR0$default(modifierFillMaxWidth$default, mutableInteractionSource, null, z3, null, null, (Function0) objRememberedValue10, 24, null);
                    Alignment center = companion2.getCenter();
                    composerStartRestartGroup.startReplaceableGroup(733328855);
                    MeasurePolicy measurePolicyRememberBoxMeasurePolicy3 = BoxKt.rememberBoxMeasurePolicy(center, false, composerStartRestartGroup, 6);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor4 = companion3.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifierM234clickableO2vRcR0$default);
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
                    Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyRememberBoxMeasurePolicy3, companion3.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap4, companion3.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = companion3.getSetCompositeKeyHash();
                    if (composerM1583constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                        composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                        composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                    }
                    function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    function13 = function15;
                    TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.recommend_result_sport_switch, composerStartRestartGroup, 0), (Modifier) companion, Color.m2058copywmQWz5c$default(jColorResource, 0.54f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 3120, 0, 131056);
                    composerStartRestartGroup = composerStartRestartGroup;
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
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                function13 = function12;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.gtf
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RecommendResultKt.O(dataList, function13, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i3 |= 48;
        function12 = function1;
        if ((i3 & 19) == 18) {
            if (i4 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            if (!dataList.isEmpty()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final Unit C(List list, Function1 function1, int i, int i2, Composer composer, int i3) {
        B(list, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final int D(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    public static final void E(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    public static final float F(State<Float> state) {
        return state.getValue().floatValue();
    }

    public static final RecommendSportResultBean G(List list, State state) {
        return (RecommendSportResultBean) list.get(((int) F(state)) % list.size());
    }

    public static final RecommendSportResultBean H(State<RecommendSportResultBean> state) {
        return state.getValue();
    }

    public static final RecommendSportResultBean I(List list, State state) {
        return (RecommendSportResultBean) list.get((((int) F(state)) + 1) % list.size());
    }

    public static final RecommendSportResultBean J(State<RecommendSportResultBean> state) {
        return state.getValue();
    }

    public static final Unit K(NinePatchDrawable ninePatchDrawable, DrawScope drawBehind) {
        Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
        if (ninePatchDrawable != null) {
            ninePatchDrawable.setBounds(0, 0, (int) Size.m1887getWidthimpl(drawBehind.mo2602getSizeNHjbRc()), (int) Size.m1884getHeightimpl(drawBehind.mo2602getSizeNHjbRc()));
            ninePatchDrawable.draw(AndroidCanvas_androidKt.getNativeCanvas(drawBehind.getDrawContext().getCanvas()));
        }
        return Unit.INSTANCE;
    }

    public static final Unit L(float f, float f2, float f3, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setTranslationY((-f) * Size.m1884getHeightimpl(graphicsLayer.getSize()));
        graphicsLayer.setScaleX(f2);
        graphicsLayer.setScaleY(f2);
        graphicsLayer.setAlpha(f3);
        return Unit.INSTANCE;
    }

    public static final Unit M(float f, float f2, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setTranslationY((1.0f - f) * Size.m1884getHeightimpl(graphicsLayer.getSize()));
        graphicsLayer.setScaleX(f2);
        graphicsLayer.setScaleY(f2);
        graphicsLayer.setAlpha(f);
        return Unit.INSTANCE;
    }

    public static final Unit N(MutableState mutableState) {
        E(mutableState, D(mutableState) + 1);
        return Unit.INSTANCE;
    }

    public static final Unit O(List list, Function1 function1, int i, int i2, Composer composer, int i3) {
        B(list, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void P(@Nullable Composer composer, final int i) {
        long j;
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1719086855);
        if (i == 0 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1719086855, i, -1, "com.heytap.sports.recommend.ui.ResultCardBottomHint (RecommendResult.kt:713)");
            }
            long jColorResource = ColorResources_androidKt.colorResource(R$color.health_base_black, composerStartRestartGroup, 0);
            ip4 ip4Var = lo4.managerApi;
            UserDeviceInfo boundDeviceInfoByMac = ip4Var.getBoundDeviceInfoByMac(ip4Var.getCurrActiveMac());
            String strC = boundDeviceInfoByMac != null ? ytf.c(boundDeviceInfoByMac) : null;
            if (strC == null) {
                composerStartRestartGroup.startReplaceGroup(-126153520);
                composerStartRestartGroup.endReplaceGroup();
                i2 = 0;
                j = jColorResource;
            } else {
                composerStartRestartGroup.startReplaceGroup(-126153519);
                j = jColorResource;
                i2 = 0;
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.recommend_data_source, new Object[]{strC}, composerStartRestartGroup, 0), (Modifier) null, Color.m2058copywmQWz5c$default(jColorResource, 0.54f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getW400(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 131026);
                composerStartRestartGroup = composerStartRestartGroup;
                composerStartRestartGroup.endReplaceGroup();
            }
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(4)), composerStartRestartGroup, 6);
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.recommend_result_ai_disclaimer, composerStartRestartGroup, i2), (Modifier) null, Color.m2058copywmQWz5c$default(j, 0.54f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getW400(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 199680, 0, 131026);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.ntf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RecommendResultKt.Q(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit Q(int i, Composer composer, int i2) {
        P(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x04f0  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x052a  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0535  */
    /* JADX WARN: Removed duplicated region for block: B:149:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0387  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void R(final RecommendSportResultBean recommendSportResultBean, Modifier modifier, boolean z, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        boolean z2;
        final Modifier modifier3;
        boolean z3;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        int currentCompositeKeyHash2;
        Composer composerM1583constructorimpl2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        int currentCompositeKeyHash3;
        Composer composerM1583constructorimpl3;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3;
        int i5;
        String duration;
        int currentCompositeKeyHash4;
        Composer composerM1583constructorimpl4;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4;
        final Context context;
        Object objRememberedValue;
        Composer.Companion companion;
        boolean z4;
        Object objRememberedValue2;
        final boolean z5;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(1293955377);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? composerStartRestartGroup.changed(recommendSportResultBean) : composerStartRestartGroup.changedInstance(recommendSportResultBean) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                    z2 = z;
                    i3 |= composerStartRestartGroup.changed(z2) ? 256 : 128;
                }
                if ((i3 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
                    composerStartRestartGroup.skipToGroupEnd();
                    modifier3 = modifier2;
                    z5 = z2;
                } else {
                    modifier3 = i6 == 0 ? Modifier.INSTANCE : modifier2;
                    z3 = true;
                    boolean z6 = i4 == 0 ? true : z2;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1293955377, i3, -1, "com.heytap.sports.recommend.ui.SportItemRow (RecommendResult.kt:501)");
                    }
                    long jColorResource = ColorResources_androidKt.colorResource(com.heytap.sports.recommend.R$color.recommend_normal_accent, composerStartRestartGroup, 0);
                    long jColorResource2 = ColorResources_androidKt.colorResource(com.heytap.sports.recommend.R$color.recommend_fatmax_accent, composerStartRestartGroup, 0);
                    long jM2058copywmQWz5c$default = Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(R$color.health_base_black, composerStartRestartGroup, 0), 0.9f, 0.0f, 0.0f, 0.0f, 14, null);
                    ColorFilter colorFilterM2100tintxETnrds$default = ColorFilter.Companion.m2100tintxETnrds$default(ColorFilter.INSTANCE, !recommendSportResultBean.getSupportsFatmax() ? jColorResource2 : jColorResource, 0, 2, null);
                    Alignment.Companion companion2 = Alignment.INSTANCE;
                    Alignment.Vertical centerVertically = companion2.getCenterVertically();
                    composerStartRestartGroup.startReplaceableGroup(693286680);
                    Arrangement arrangement = Arrangement.INSTANCE;
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically, composerStartRestartGroup, 48);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                    Function0<ComposeUiNode> constructor = companion3.getConstructor();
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
                    Modifier.Companion companion4 = Modifier.INSTANCE;
                    Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, companion4, 1.0f, false, 2, null);
                    composerStartRestartGroup.startReplaceableGroup(-483455358);
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierWeight$default);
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
                    q(recommendSportResultBean.getSportName(), composerStartRestartGroup, 0);
                    float f = 6;
                    SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion4, Dp.m4370constructorimpl(f)), composerStartRestartGroup, 6);
                    Alignment.Vertical centerVertically2 = companion2.getCenterVertically();
                    composerStartRestartGroup.startReplaceableGroup(693286680);
                    MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically2, composerStartRestartGroup, 48);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor3 = companion3.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(companion4);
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
                    Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRowMeasurePolicy2, companion3.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion3.getSetResolvedCompositionLocals());
                    setCompositeKeyHash3 = companion3.getSetCompositeKeyHash();
                    if (!composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                        composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    }
                    function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    float f2 = 10;
                    SpacerKt.Spacer(SizeKt.m608width3ABfNKs(companion4, Dp.m4370constructorimpl(f2)), composerStartRestartGroup, 6);
                    float f3 = 14;
                    i5 = i3;
                    ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.recommend_duration_icon, composerStartRestartGroup, 0), (String) null, SizeKt.m603size3ABfNKs(companion4, Dp.m4370constructorimpl(f3)), (Alignment) null, (ContentScale) null, 0.0f, colorFilterM2100tintxETnrds$default, composerStartRestartGroup, 432, 56);
                    SpacerKt.Spacer(SizeKt.m608width3ABfNKs(companion4, Dp.m4370constructorimpl(f)), composerStartRestartGroup, 6);
                    duration = recommendSportResultBean.getDuration();
                    if (duration == null) {
                        duration = "";
                    }
                    FontWeight.Companion companion5 = FontWeight.INSTANCE;
                    TextKt.m1514Text4IGK_g(duration, (Modifier) null, jM2058copywmQWz5c$default, TextUnitKt.getSp(14), (FontStyle) null, companion5.getW500(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 131026);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion4, Dp.m4370constructorimpl(3)), composerStartRestartGroup, 6);
                    Alignment.Vertical centerVertically3 = companion2.getCenterVertically();
                    composerStartRestartGroup.startReplaceableGroup(693286680);
                    MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically3, composerStartRestartGroup, 48);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor4 = companion3.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(companion4);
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
                    Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyRowMeasurePolicy3, companion3.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap4, companion3.getSetResolvedCompositionLocals());
                    setCompositeKeyHash4 = companion3.getSetCompositeKeyHash();
                    if (!composerM1583constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                        composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                        composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                    }
                    function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    SpacerKt.Spacer(SizeKt.m608width3ABfNKs(companion4, Dp.m4370constructorimpl(f2)), composerStartRestartGroup, 6);
                    ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.recommend_hr_icon, composerStartRestartGroup, 0), (String) null, SizeKt.m603size3ABfNKs(companion4, Dp.m4370constructorimpl(f3)), (Alignment) null, (ContentScale) null, 0.0f, colorFilterM2100tintxETnrds$default, composerStartRestartGroup, 432, 56);
                    SpacerKt.Spacer(SizeKt.m608width3ABfNKs(companion4, Dp.m4370constructorimpl(f)), composerStartRestartGroup, 6);
                    String hr = recommendSportResultBean.getHr();
                    TextKt.m1514Text4IGK_g(hr != null ? "" : hr, (Modifier) null, jM2058copywmQWz5c$default, TextUnitKt.getSp(14), (FontStyle) null, companion5.getW500(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 131026);
                    composerStartRestartGroup = composerStartRestartGroup;
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
                    boolean z7 = recommendSportResultBean.getOrigin().getSportModeType() != 209;
                    Painter painterPainterResource = PainterResources_androidKt.painterResource((recommendSportResultBean.getSupportsFatmax() || !z7) ? !recommendSportResultBean.getSupportsFatmax() ? R$drawable.recommend_fatmax_go_icon : z7 ? R$drawable.recommend_fit_course_icon : R$drawable.recommend_go_icon : R$drawable.recommend_fatmax_fit_course_icon, composerStartRestartGroup, 0);
                    Modifier modifierAlign = rowScopeInstance.align(SizeKt.m603size3ABfNKs(companion4, Dp.m4370constructorimpl(72)), companion2.getCenterVertically());
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    companion = Composer.INSTANCE;
                    if (objRememberedValue == companion.getEmpty()) {
                        objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue;
                    boolean zChangedInstance = composerStartRestartGroup.changedInstance(context);
                    if ((i5 & 14) != 4 && ((i5 & 8) == 0 || !composerStartRestartGroup.changedInstance(recommendSportResultBean))) {
                        z3 = false;
                    }
                    z4 = zChangedInstance | z3;
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!z4 || objRememberedValue2 == companion.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.htf
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendResultKt.S(context, recommendSportResultBean);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    boolean z8 = z6;
                    ImageKt.Image(painterPainterResource, (String) null, ClickableKt.m234clickableO2vRcR0$default(modifierAlign, mutableInteractionSource, null, z8, null, null, (Function0) objRememberedValue2, 24, null), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z5 = z8;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.itf
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return RecommendResultKt.T(recommendSportResultBean, modifier3, z5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i3 |= RendererCapabilities.DECODER_SUPPORT_MASK;
            z2 = z;
            if ((i3 & 147) == 146) {
                if (i6 == 0) {
                }
                z3 = true;
                if (i4 == 0) {
                }
                if (ComposerKt.isTraceInProgress()) {
                }
                long jColorResource3 = ColorResources_androidKt.colorResource(com.heytap.sports.recommend.R$color.recommend_normal_accent, composerStartRestartGroup, 0);
                long jColorResource22 = ColorResources_androidKt.colorResource(com.heytap.sports.recommend.R$color.recommend_fatmax_accent, composerStartRestartGroup, 0);
                long jM2058copywmQWz5c$default2 = Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(R$color.health_base_black, composerStartRestartGroup, 0), 0.9f, 0.0f, 0.0f, 0.0f, 14, null);
                ColorFilter colorFilterM2100tintxETnrds$default2 = ColorFilter.Companion.m2100tintxETnrds$default(ColorFilter.INSTANCE, !recommendSportResultBean.getSupportsFatmax() ? jColorResource22 : jColorResource3, 0, 2, null);
                Alignment.Companion companion22 = Alignment.INSTANCE;
                Alignment.Vertical centerVertically4 = companion22.getCenterVertically();
                composerStartRestartGroup.startReplaceableGroup(693286680);
                Arrangement arrangement2 = Arrangement.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(arrangement2.getStart(), centerVertically4, composerStartRestartGroup, 48);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion32 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor5 = companion32.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf5 = LayoutKt.modifierMaterializerOf(modifier3);
                if (composerStartRestartGroup.getApplier() == null) {
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                }
                composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy4, companion32.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap5, companion32.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion32.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl.getInserting()) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    function3ModifierMaterializerOf5.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    Modifier.Companion companion42 = Modifier.INSTANCE;
                    Modifier modifierWeight$default2 = RowScope.weight$default(rowScopeInstance2, companion42, 1.0f, false, 2, null);
                    composerStartRestartGroup.startReplaceableGroup(-483455358);
                    MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement2.getTop(), companion22.getStart(), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap22 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor22 = companion32.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf22 = LayoutKt.modifierMaterializerOf(modifierWeight$default2);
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
                        q(recommendSportResultBean.getSportName(), composerStartRestartGroup, 0);
                        float f4 = 6;
                        SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion42, Dp.m4370constructorimpl(f4)), composerStartRestartGroup, 6);
                        Alignment.Vertical centerVertically22 = companion22.getCenterVertically();
                        composerStartRestartGroup.startReplaceableGroup(693286680);
                        MeasurePolicy measurePolicyRowMeasurePolicy22 = RowKt.rowMeasurePolicy(arrangement2.getStart(), centerVertically22, composerStartRestartGroup, 48);
                        composerStartRestartGroup.startReplaceableGroup(-1323940314);
                        currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap32 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Function0<ComposeUiNode> constructor32 = companion32.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf32 = LayoutKt.modifierMaterializerOf(companion42);
                        if (composerStartRestartGroup.getApplier() == null) {
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                        }
                        composerM1583constructorimpl3 = Updater.m1583constructorimpl(composerStartRestartGroup);
                        Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRowMeasurePolicy22, companion32.getSetMeasurePolicy());
                        Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap32, companion32.getSetResolvedCompositionLocals());
                        setCompositeKeyHash3 = companion32.getSetCompositeKeyHash();
                        if (!composerM1583constructorimpl3.getInserting()) {
                            composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                            function3ModifierMaterializerOf32.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                            composerStartRestartGroup.startReplaceableGroup(2058660585);
                            float f22 = 10;
                            SpacerKt.Spacer(SizeKt.m608width3ABfNKs(companion42, Dp.m4370constructorimpl(f22)), composerStartRestartGroup, 6);
                            float f32 = 14;
                            i5 = i3;
                            ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.recommend_duration_icon, composerStartRestartGroup, 0), (String) null, SizeKt.m603size3ABfNKs(companion42, Dp.m4370constructorimpl(f32)), (Alignment) null, (ContentScale) null, 0.0f, colorFilterM2100tintxETnrds$default2, composerStartRestartGroup, 432, 56);
                            SpacerKt.Spacer(SizeKt.m608width3ABfNKs(companion42, Dp.m4370constructorimpl(f4)), composerStartRestartGroup, 6);
                            duration = recommendSportResultBean.getDuration();
                            if (duration == null) {
                            }
                            FontWeight.Companion companion52 = FontWeight.INSTANCE;
                            TextKt.m1514Text4IGK_g(duration, (Modifier) null, jM2058copywmQWz5c$default2, TextUnitKt.getSp(14), (FontStyle) null, companion52.getW500(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 131026);
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endNode();
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endReplaceableGroup();
                            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion42, Dp.m4370constructorimpl(3)), composerStartRestartGroup, 6);
                            Alignment.Vertical centerVertically32 = companion22.getCenterVertically();
                            composerStartRestartGroup.startReplaceableGroup(693286680);
                            MeasurePolicy measurePolicyRowMeasurePolicy32 = RowKt.rowMeasurePolicy(arrangement2.getStart(), centerVertically32, composerStartRestartGroup, 48);
                            composerStartRestartGroup.startReplaceableGroup(-1323940314);
                            currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                            CompositionLocalMap currentCompositionLocalMap42 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Function0<ComposeUiNode> constructor42 = companion32.getConstructor();
                            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf42 = LayoutKt.modifierMaterializerOf(companion42);
                            if (composerStartRestartGroup.getApplier() == null) {
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                            }
                            composerM1583constructorimpl4 = Updater.m1583constructorimpl(composerStartRestartGroup);
                            Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyRowMeasurePolicy32, companion32.getSetMeasurePolicy());
                            Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap42, companion32.getSetResolvedCompositionLocals());
                            setCompositeKeyHash4 = companion32.getSetCompositeKeyHash();
                            if (!composerM1583constructorimpl4.getInserting()) {
                                composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                                composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                                function3ModifierMaterializerOf42.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                                composerStartRestartGroup.startReplaceableGroup(2058660585);
                                SpacerKt.Spacer(SizeKt.m608width3ABfNKs(companion42, Dp.m4370constructorimpl(f22)), composerStartRestartGroup, 6);
                                ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.recommend_hr_icon, composerStartRestartGroup, 0), (String) null, SizeKt.m603size3ABfNKs(companion42, Dp.m4370constructorimpl(f32)), (Alignment) null, (ContentScale) null, 0.0f, colorFilterM2100tintxETnrds$default2, composerStartRestartGroup, 432, 56);
                                SpacerKt.Spacer(SizeKt.m608width3ABfNKs(companion42, Dp.m4370constructorimpl(f4)), composerStartRestartGroup, 6);
                                String hr2 = recommendSportResultBean.getHr();
                                TextKt.m1514Text4IGK_g(hr2 != null ? "" : hr2, (Modifier) null, jM2058copywmQWz5c$default2, TextUnitKt.getSp(14), (FontStyle) null, companion52.getW500(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 131026);
                                composerStartRestartGroup = composerStartRestartGroup;
                                composerStartRestartGroup.endReplaceableGroup();
                                composerStartRestartGroup.endNode();
                                composerStartRestartGroup.endReplaceableGroup();
                                composerStartRestartGroup.endReplaceableGroup();
                                composerStartRestartGroup.endReplaceableGroup();
                                composerStartRestartGroup.endNode();
                                composerStartRestartGroup.endReplaceableGroup();
                                composerStartRestartGroup.endReplaceableGroup();
                                context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
                                if (recommendSportResultBean.getOrigin().getSportModeType() != 209) {
                                }
                                if (recommendSportResultBean.getSupportsFatmax()) {
                                    Painter painterPainterResource2 = PainterResources_androidKt.painterResource((recommendSportResultBean.getSupportsFatmax() || !z7) ? !recommendSportResultBean.getSupportsFatmax() ? R$drawable.recommend_fatmax_go_icon : z7 ? R$drawable.recommend_fit_course_icon : R$drawable.recommend_go_icon : R$drawable.recommend_fatmax_fit_course_icon, composerStartRestartGroup, 0);
                                    Modifier modifierAlign2 = rowScopeInstance2.align(SizeKt.m603size3ABfNKs(companion42, Dp.m4370constructorimpl(72)), companion22.getCenterVertically());
                                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                                    companion = Composer.INSTANCE;
                                    if (objRememberedValue == companion.getEmpty()) {
                                    }
                                    MutableInteractionSource mutableInteractionSource2 = (MutableInteractionSource) objRememberedValue;
                                    boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(context);
                                    if ((i5 & 14) != 4) {
                                        z3 = false;
                                    }
                                    z4 = zChangedInstance2 | z3;
                                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                    if (!z4) {
                                        objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.htf
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return RecommendResultKt.S(context, recommendSportResultBean);
                                            }
                                        };
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                        boolean z82 = z6;
                                        ImageKt.Image(painterPainterResource2, (String) null, ClickableKt.m234clickableO2vRcR0$default(modifierAlign2, mutableInteractionSource2, null, z82, null, null, (Function0) objRememberedValue2, 24, null), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
                                        composerStartRestartGroup.endReplaceableGroup();
                                        composerStartRestartGroup.endNode();
                                        composerStartRestartGroup.endReplaceableGroup();
                                        composerStartRestartGroup.endReplaceableGroup();
                                        if (ComposerKt.isTraceInProgress()) {
                                        }
                                        z5 = z82;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 4;
        if (i4 != 0) {
        }
        z2 = z;
        if ((i3 & 147) == 146) {
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
        }
    }

    public static final Unit S(Context context, RecommendSportResultBean recommendSportResultBean) {
        pqc.a().a("moduleid", 2).a("position1", 15).a("position2", 3).b();
        Y(context, recommendSportResultBean.getOrigin());
        return Unit.INSTANCE;
    }

    public static final Unit T(RecommendSportResultBean recommendSportResultBean, Modifier modifier, boolean z, int i, int i2, Composer composer, int i3) {
        R(recommendSportResultBean, modifier, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    @NotNull
    public static final WorkoutProto$StartSport V(int i, @NotNull Data2 recommendation, @Nullable Set<Integer> set) {
        Intrinsics.checkNotNullParameter(recommendation, "recommendation");
        WorkoutProto$StartSport workoutProto$StartSportBuild = WorkoutProto$StartSport.newBuilder().setTime(i).setSportType(recommendation.getSportModeType()).setGoalType(2).setGoalValue(recommendation.getDuration() * 60).setIsFatmax(W(recommendation, set)).setStrength(WorkoutProto$sportStrength.newBuilder().setMinHr(recommendation.getIntensityMin()).setMaxHr(recommendation.getIntensityMax())).build();
        Intrinsics.checkNotNullExpressionValue(workoutProto$StartSportBuild, "build(...)");
        return workoutProto$StartSportBuild;
    }

    @NotNull
    public static final WorkoutProto$PHONE_FATMAX W(@NotNull Data2 recommendation, @Nullable Set<Integer> set) {
        Intrinsics.checkNotNullParameter(recommendation, "recommendation");
        return X(recommendation, set) ? WorkoutProto$PHONE_FATMAX.MODE_FATMAX : WorkoutProto$PHONE_FATMAX.MODE_NORMAL;
    }

    public static final boolean X(@NotNull Data2 recommendation, @Nullable Set<Integer> set) {
        Intrinsics.checkNotNullParameter(recommendation, "recommendation");
        return recommendation.getSupportFatmax() == 1 && set != null && set.contains(Integer.valueOf(recommendation.getSportModeType()));
    }

    public static final void Y(final Context context, Data2 data2) {
        String currActiveMac = lo4.managerApi.getCurrActiveMac();
        if (currActiveMac == null || currActiveMac.length() == 0) {
            iin.e(w0h.j(R$string.recommend_spor_connect_device));
            return;
        }
        WorkoutProto$StartSport workoutProto$StartSportV = V((int) (System.currentTimeMillis() / 1000), data2, qi7.a.a(currActiveMac));
        int i = cuf.b(currActiveMac).d2() ? 51 : 45;
        lo4.devicePrimary.callApi.h(currActiveMac, new MessageEvent(4, i, workoutProto$StartSportV.toByteArray()), new kp4() { // from class: com.heytap.sports.recommend.ui.RecommendResultKt$startWatchSport$1
            @Override // com.oplus.aiunit.vision.kp4
            public void a(String mac, MessageEvent response) {
                Intrinsics.checkNotNullParameter(mac, "mac");
                Intrinsics.checkNotNullParameter(response, "response");
                try {
                    int code = WorkoutProto$ErrorCode.parseFrom(response.getData()).getCode();
                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new RecommendResultKt$startWatchSport$1$onSuccess$1(context, code, null), 3, null);
                    f2b.o("RecommendResult", "code:" + code);
                } catch (InvalidProtocolBufferException e) {
                    f2b.g("RecommendResult", "InvalidProtocolBufferException:" + e.getMessage());
                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new RecommendResultKt$startWatchSport$1$onSuccess$2(context, null), 3, null);
                }
            }

            @Override // com.oplus.aiunit.vision.kp4
            public void b(DMCallException throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                f2b.g("RecommendResult", throwable.getMessage());
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new RecommendResultKt$startWatchSport$1$onError$1(context, null), 3, null);
            }
        }, new kq4.b(4, i), 5000L, 0);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void q(final String str, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(928825562);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(928825562, i2, -1, "com.heytap.sports.recommend.ui.BugfixTextContent (RecommendResult.kt:585)");
            }
            long jColorResource = ColorResources_androidKt.colorResource(R$color.health_base_black, composerStartRestartGroup, 0);
            AnnotatedString.Builder builder = new AnnotatedString.Builder(0, 1, null);
            int iPushStyle = builder.pushStyle(new SpanStyle(Color.m2058copywmQWz5c$default(jColorResource, 0.0f, 0.0f, 0.0f, 0.0f, 14, null), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE, (DefaultConstructorMarker) null));
            try {
                builder.append(str.charAt(0));
                builder.pop(iPushStyle);
                iPushStyle = builder.pushStyle(new SpanStyle(Color.m2058copywmQWz5c$default(jColorResource, 0.9f, 0.0f, 0.0f, 0.0f, 14, null), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE, (DefaultConstructorMarker) null));
                try {
                    String strSubstring = str.substring(1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    builder.append(strSubstring);
                    Unit unit = Unit.INSTANCE;
                    builder.pop(iPushStyle);
                    composer2 = composerStartRestartGroup;
                    TextKt.m1515TextIbK3jfQ(builder.toAnnotatedString(), null, 0L, TextUnitKt.getSp(18), null, FontWeight.INSTANCE.getW500(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, composer2, 199680, 0, 262102);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } finally {
                }
            } finally {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.jtf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RecommendResultKt.r(str, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit r(String str, int i, Composer composer, int i2) {
        q(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void s(@Nullable final AnalyzeResult analyzeResult, final int i, @Nullable Composer composer, final int i2, final int i3) {
        int i4;
        Composer composerStartRestartGroup = composer.startRestartGroup(656716429);
        if ((i2 & 6) == 0) {
            i4 = (composerStartRestartGroup.changedInstance(analyzeResult) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i5 = i3 & 2;
        if (i5 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(i) ? 32 : 16;
        }
        if ((i4 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (i5 != 0) {
                i = 0;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(656716429, i4, -1, "com.heytap.sports.recommend.ui.RecommendResult (RecommendResult.kt:105)");
            }
            u(analyzeResult, i, composerStartRestartGroup, i4 & 126);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.dtf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RecommendResultKt.t(analyzeResult, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit t(AnalyzeResult analyzeResult, int i, int i2, int i3, Composer composer, int i4) {
        s(analyzeResult, i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x050d  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0549  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0626  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0637  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x063c  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0650  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0661  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x067a  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0690  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x06af  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0774  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x07b7  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x07e3  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0830  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x084b  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x084f  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0861  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0874  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0882  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0885  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x089f  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x08d4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0325  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void u(final AnalyzeResult analyzeResult, final int i, Composer composer, final int i2) {
        Object next;
        Object next2;
        boolean z;
        HealthStatus healthStatus;
        float f;
        Set set;
        String str;
        int i3;
        int i4;
        int i5;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        int i6;
        boolean z2;
        Integer numValueOf;
        long j;
        Pair pair;
        long j2;
        Pair pair2;
        String tips;
        String strStringResource;
        boolean z3;
        int i7;
        Task2 task2;
        Data1 data1;
        Task2 task22;
        Data1 data12;
        Task2 task23;
        Data1 data13;
        Task1 task1;
        boolean zI0;
        List<Data2> data2;
        List<Data2> listA;
        boolean zChanged;
        Object objRememberedValue;
        final MutableState mutableState;
        Boolean boolV;
        boolean zBooleanValue;
        boolean zChanged2;
        Object objRememberedValue2;
        String strStringResource2;
        Task2 task24;
        Task2 task25;
        Object next3;
        List<EntryData> list;
        MenstrualCell mData;
        Composer composerStartRestartGroup = composer.startRestartGroup(273046793);
        int i8 = (i2 & 6) == 0 ? (composerStartRestartGroup.changedInstance(analyzeResult) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i8 |= composerStartRestartGroup.changed(i) ? 32 : 16;
        }
        if ((i8 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(273046793, i8, -1, "com.heytap.sports.recommend.ui.RecommendResultAct (RecommendResult.kt:117)");
            }
            f2b.c("RecommendResult", "RecommendResultAct: result timestamp=" + (analyzeResult != null ? Integer.valueOf(analyzeResult.getDeviceUpdateTime()) : null));
            String currActiveMac = lo4.managerApi.getCurrActiveMac();
            boolean zChanged3 = ((i8 & 112) == 32) | composerStartRestartGroup.changed(currActiveMac);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = currActiveMac != null ? qi7.a.a(currActiveMac) : null;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            Set set2 = (Set) objRememberedValue3;
            float f2 = 16;
            Modifier modifierM557paddingqDBjuR0 = PaddingKt.m557paddingqDBjuR0(Modifier.INSTANCE, Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(20), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(24));
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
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
            Composer composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy, companion.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            HealthStatus healthStatusN = euf.a.n();
            String strH = v15.INSTANCE.h(healthStatusN);
            Iterator<T> it = healthStatusN.getDataCell().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((HealthCell) next).getHealthId() == HealthStatusId.SLEEP_CELL) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            HealthCell healthCell = (HealthCell) next;
            Iterator<T> it2 = healthStatusN.getDataCell().iterator();
            while (true) {
                if (it2.hasNext()) {
                    next2 = it2.next();
                    if (((HealthCell) next2).getHealthId() == HealthStatusId.HRV_CELL) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            HealthCell healthCell2 = (HealthCell) next2;
            if (strH == null || healthCell == null || healthCell2 == null) {
                z = true;
                if (z) {
                    healthStatus = healthStatusN;
                    f = f2;
                    set = set2;
                    str = "RecommendResult";
                    i3 = 6;
                    i4 = 16;
                    i5 = 18;
                    composerStartRestartGroup.startReplaceGroup(745956495);
                } else {
                    composerStartRestartGroup.startReplaceGroup(752110274);
                    i4 = 16;
                    i5 = 18;
                    f = f2;
                    healthStatus = healthStatusN;
                    set = set2;
                    str = "RecommendResult";
                    i3 = 6;
                    TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.recommend_analyze_notice, composerStartRestartGroup, 0), (Modifier) null, Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.lib_ui_black, composerStartRestartGroup, 0), 0.54f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getW400(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 131026);
                    composerStartRestartGroup = composerStartRestartGroup;
                    SpacerKt.Spacer(SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(8)), composerStartRestartGroup, 6);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(SizeKt.m591heightInVpY3zN4$default(Modifier.INSTANCE, Dp.m4370constructorimpl(100), 0.0f, 2, null), 0.0f, 1, null);
                composerStartRestartGroup.startReplaceableGroup(-483455358);
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor2 = companion2.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default);
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.useNode();
                } else {
                    composerStartRestartGroup.createNode(constructor2);
                }
                composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy2, companion2.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap2, companion2.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                if (z) {
                    composerStartRestartGroup.startReplaceGroup(-15980226);
                    Iterator<T> it3 = healthStatus.getDataCell().iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            next3 = it3.next();
                            if (((HealthCell) next3).getHealthId() == HealthStatusId.MENSTRUAL_CELL) {
                                break;
                            }
                        } else {
                            next3 = null;
                            break;
                        }
                    }
                    HealthCell healthCell3 = (HealthCell) next3;
                    String strE = (!(healthCell3 != null && healthCell3.getHealthLevel().ordinal() != MenstrualStatusV2.MENSTRUAL_OTHER.ordinal()) || (list = (healthCell3 == null || (mData = healthCell3.getMData()) == null) ? null : mData.getEntry()) == null || list.isEmpty()) ? "" : v15.INSTANCE.e((EntryData) CollectionsKt.random(list, Random.INSTANCE));
                    if (strE.length() > 0) {
                        composerStartRestartGroup.startReplaceGroup(-15371510);
                        Composer composer2 = composerStartRestartGroup;
                        String str2 = strE;
                        i6 = -22703227;
                        TextKt.m1514Text4IGK_g(str2, columnScopeInstance2.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterHorizontally()), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(Brush.Companion.m2008horizontalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4279216127L)), Color.m2049boximpl(ColorKt.Color(4282223615L)), Color.m2049boximpl(ColorKt.Color(3854458367L))}), 0.0f, 0.0f, 0, 14, (Object) null), 0.0f, TextUnitKt.getSp(i5), FontWeight.INSTANCE.getW500(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, TextAlign.INSTANCE.m4262getCentere0LSkKk(), 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 33488882, (DefaultConstructorMarker) null), composer2, 0, 0, 65532);
                        composerStartRestartGroup = composer2;
                    } else {
                        i6 = -22703227;
                        composerStartRestartGroup.startReplaceGroup(-22703227);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    i6 = -22703227;
                    composerStartRestartGroup.startReplaceGroup(-22703227);
                }
                composerStartRestartGroup.endReplaceGroup();
                float f3 = 12;
                SpacerKt.Spacer(SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(f3)), composerStartRestartGroup, i3);
                long jColorResource = ColorResources_androidKt.colorResource(com.heytap.sports.recommend.R$color.recommend_normal_accent, composerStartRestartGroup, 0);
                z2 = analyzeResult == null && (task25 = analyzeResult.getTask2()) != null && task25.getType() == 1;
                numValueOf = (analyzeResult != null || (task24 = analyzeResult.getTask2()) == null) ? null : Integer.valueOf(task24.getType());
                if (numValueOf != null && numValueOf.intValue() == 2) {
                    composerStartRestartGroup.startReplaceGroup(-14227827);
                    zI0 = cuf.a(lo4.managerApi.h()).i0();
                    data2 = analyzeResult.getTask2().getData2();
                    if (data2 == null) {
                        data2 = CollectionsKt.emptyList();
                    }
                    listA = btf.a.a(data2);
                    if (listA.size() != data2.size()) {
                        f2b.g(str, "Filtered unsupported course recommendation");
                    }
                    composerStartRestartGroup.startReplaceGroup(-831718540);
                    if (!zI0) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : listA) {
                            if (((Data2) obj).getSportModeType() != 5) {
                                arrayList.add(obj);
                            }
                        }
                        listA = arrayList;
                    }
                    List<Data2> list2 = listA;
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                    int i9 = 0;
                    for (Object obj2 : list2) {
                        int i10 = i9 + 1;
                        if (i9 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        Data2 data22 = (Data2) obj2;
                        Integer numE = fuf.e(data22.getSportModeType());
                        int duration = data22.getDuration() / 60;
                        int duration2 = data22.getDuration() % 60;
                        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                        String str3 = String.format(new Locale("zh"), "%02d:%02d:00", Arrays.copyOf(new Object[]{Integer.valueOf(duration), Integer.valueOf(duration2)}, 2));
                        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                        int i11 = i9 + 2;
                        if (numE == null) {
                            composerStartRestartGroup.startReplaceGroup(206099871);
                            composerStartRestartGroup.endReplaceGroup();
                            strStringResource2 = null;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(206099872);
                            strStringResource2 = StringResources_androidKt.stringResource(numE.intValue(), composerStartRestartGroup, 0);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        arrayList2.add(new RecommendSportResultBean(i11 + strStringResource2, StringResources_androidKt.stringResource(R$string.recommend_result_sport_item_content_duration, new Object[]{c3d.h(data22.getDuration())}, composerStartRestartGroup, 0), str3, StringResources_androidKt.stringResource(R$string.recommend_result_sport_item_content_hr, new Object[]{c3d.h(data22.getIntensityMin()), c3d.h(data22.getIntensityMax())}, composerStartRestartGroup, 0), data22, X(data22, set)));
                        i9 = i10;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-12304463);
                    zChanged = composerStartRestartGroup.changed(arrayList2);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableState = (MutableState) objRememberedValue;
                    boolV = v(mutableState);
                    if (boolV == null) {
                        zBooleanValue = boolV.booleanValue();
                    } else {
                        RecommendSportResultBean recommendSportResultBean = (RecommendSportResultBean) CollectionsKt.firstOrNull((List) arrayList2);
                        zBooleanValue = recommendSportResultBean != null && recommendSportResultBean.getSupportsFatmax();
                    }
                    if (zBooleanValue) {
                        composerStartRestartGroup.startReplaceGroup(-22703227);
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-11904749);
                        jColorResource = ColorResources_androidKt.colorResource(com.heytap.sports.recommend.R$color.recommend_fatmax_accent, composerStartRestartGroup, 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    zChanged2 = composerStartRestartGroup.changed(mutableState);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.ktf
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return RecommendResultKt.x(mutableState, (RecommendSportResultBean) obj3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    B(arrayList2, (Function1) objRememberedValue2, composerStartRestartGroup, 0, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(i6);
                }
                composerStartRestartGroup.endReplaceGroup();
                j = jColorResource;
                Modifier.Companion companion3 = Modifier.INSTANCE;
                Modifier modifierM556paddingVpY3zN4$default = PaddingKt.m556paddingVpY3zN4$default(companion3, 0.0f, Dp.m4370constructorimpl(f), 1, null);
                if (analyzeResult != null || (task1 = analyzeResult.getTask1()) == null || (describe = task1.getDescribe()) == null) {
                    String describe = "--";
                }
                Composer composer3 = composerStartRestartGroup;
                TextKt.m1514Text4IGK_g(describe, modifierM556paddingVpY3zN4$default, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.lib_ui_black, composerStartRestartGroup, 0), 0.9f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(i4), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), composer3, 48, 0, 65532);
                composerStartRestartGroup = composer3;
                pair = (analyzeResult != null || (task23 = analyzeResult.getTask2()) == null || (data13 = task23.getData1()) == null) ? null : TuplesKt.to(Integer.valueOf(data13.getDurationMin()), Integer.valueOf(data13.getDurationMax()));
                if (pair != null || z2) {
                    j2 = j;
                    composerStartRestartGroup.startReplaceGroup(-22703227);
                } else {
                    composerStartRestartGroup.startReplaceGroup(-10831126);
                    j2 = j;
                    z(StringResources_androidKt.stringResource(R$string.recommend_result_sport_duration_title, composerStartRestartGroup, 0), StringResources_androidKt.stringResource(R$string.recommend_result_sport_duration_content, new Object[]{c3d.h(((Number) pair.getFirst()).intValue()), c3d.h(((Number) pair.getSecond()).intValue())}, composerStartRestartGroup, 0), j2, composerStartRestartGroup, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                pair2 = (analyzeResult != null || (task22 = analyzeResult.getTask2()) == null || (data12 = task22.getData1()) == null) ? null : TuplesKt.to(Integer.valueOf(data12.getIntensityMin()), Integer.valueOf(data12.getIntensityMax()));
                if (pair2 != null || z2) {
                    composerStartRestartGroup.startReplaceGroup(-22703227);
                } else {
                    composerStartRestartGroup.startReplaceGroup(-10212831);
                    SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion3, Dp.m4370constructorimpl(f3)), composerStartRestartGroup, 6);
                    z(StringResources_androidKt.stringResource(R$string.recommend_result_sport_intensity_title, composerStartRestartGroup, 0), StringResources_androidKt.stringResource(R$string.recommend_result_sport_intensity_content, new Object[]{c3d.h(((Number) pair2.getFirst()).intValue()), c3d.h(((Number) pair2.getSecond()).intValue())}, composerStartRestartGroup, 0), j2, composerStartRestartGroup, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                tips = (analyzeResult != null || (task2 = analyzeResult.getTask2()) == null || (data1 = task2.getData1()) == null) ? null : data1.getTips();
                if (z2) {
                    composerStartRestartGroup.startReplaceGroup(-9545122);
                    strStringResource = StringResources_androidKt.stringResource(R$string.recommend_result_sport_recommend_title, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-9646523);
                    strStringResource = StringResources_androidKt.stringResource(R$string.recommend_result_rest_recommend, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                }
                String str4 = strStringResource;
                if (tips == null) {
                    z3 = false;
                    if (z3) {
                        i7 = 6;
                        composerStartRestartGroup.startReplaceGroup(-22703227);
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-9389223);
                        i7 = 6;
                        SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion3, Dp.m4370constructorimpl(f3)), composerStartRestartGroup, 6);
                        z(str4, tips, j2, composerStartRestartGroup, 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion3, Dp.m4370constructorimpl(f)), composerStartRestartGroup, i7);
                    P(composerStartRestartGroup, 0);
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
                } else {
                    z3 = true;
                    if (!(tips.length() > 0)) {
                    }
                    if (z3) {
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion3, Dp.m4370constructorimpl(f)), composerStartRestartGroup, i7);
                    P(composerStartRestartGroup, 0);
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
                }
            } else {
                HealthCellStatus healthLevel = healthCell.getHealthLevel();
                HealthCellStatus healthCellStatus = HealthCellStatus.HEALTH_NULL;
                if (healthLevel != healthCellStatus && healthCell2.getHealthLevel() != healthCellStatus) {
                    z = false;
                }
                if (z) {
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(SizeKt.m591heightInVpY3zN4$default(Modifier.INSTANCE, Dp.m4370constructorimpl(100), 0.0f, 2, null), 0.0f, 1, null);
                composerStartRestartGroup.startReplaceableGroup(-483455358);
                MeasurePolicy measurePolicyColumnMeasurePolicy22 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap22 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion22 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor22 = companion22.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf22 = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default2);
                if (composerStartRestartGroup.getApplier() == null) {
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                }
                composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy22, companion22.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap22, companion22.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion22.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl.getInserting()) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    function3ModifierMaterializerOf22.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    ColumnScopeInstance columnScopeInstance22 = ColumnScopeInstance.INSTANCE;
                    if (z) {
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    float f32 = 12;
                    SpacerKt.Spacer(SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(f32)), composerStartRestartGroup, i3);
                    long jColorResource2 = ColorResources_androidKt.colorResource(com.heytap.sports.recommend.R$color.recommend_normal_accent, composerStartRestartGroup, 0);
                    if (analyzeResult == null) {
                        if (analyzeResult != null) {
                            if (numValueOf != null) {
                                composerStartRestartGroup.startReplaceGroup(-14227827);
                                zI0 = cuf.a(lo4.managerApi.h()).i0();
                                data2 = analyzeResult.getTask2().getData2();
                                if (data2 == null) {
                                }
                                listA = btf.a.a(data2);
                                if (listA.size() != data2.size()) {
                                }
                                composerStartRestartGroup.startReplaceGroup(-831718540);
                                if (!zI0) {
                                }
                                List<Data2> list22 = listA;
                                ArrayList arrayList22 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list22, 10));
                                int i92 = 0;
                                while (r10.hasNext()) {
                                }
                                composerStartRestartGroup.endReplaceGroup();
                                composerStartRestartGroup.startReplaceGroup(-12304463);
                                zChanged = composerStartRestartGroup.changed(arrayList22);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged) {
                                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                    mutableState = (MutableState) objRememberedValue;
                                    boolV = v(mutableState);
                                    if (boolV == null) {
                                    }
                                    if (zBooleanValue) {
                                    }
                                    composerStartRestartGroup.endReplaceGroup();
                                    zChanged2 = composerStartRestartGroup.changed(mutableState);
                                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                    if (!zChanged2) {
                                        objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.ktf
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj3) {
                                                return RecommendResultKt.x(mutableState, (RecommendSportResultBean) obj3);
                                            }
                                        };
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                        B(arrayList22, (Function1) objRememberedValue2, composerStartRestartGroup, 0, 0);
                                        composerStartRestartGroup.endReplaceGroup();
                                        composerStartRestartGroup.endReplaceGroup();
                                        j = jColorResource2;
                                        Modifier.Companion companion32 = Modifier.INSTANCE;
                                        Modifier modifierM556paddingVpY3zN4$default2 = PaddingKt.m556paddingVpY3zN4$default(companion32, 0.0f, Dp.m4370constructorimpl(f), 1, null);
                                        if (analyzeResult != null) {
                                            String describe2 = "--";
                                            Composer composer32 = composerStartRestartGroup;
                                            TextKt.m1514Text4IGK_g(describe2, modifierM556paddingVpY3zN4$default2, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.lib_ui_black, composerStartRestartGroup, 0), 0.9f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(i4), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), composer32, 48, 0, 65532);
                                            composerStartRestartGroup = composer32;
                                            if (analyzeResult != null) {
                                                if (pair != null) {
                                                    j2 = j;
                                                    composerStartRestartGroup.startReplaceGroup(-22703227);
                                                    composerStartRestartGroup.endReplaceGroup();
                                                    if (analyzeResult != null) {
                                                        if (pair2 != null) {
                                                            composerStartRestartGroup.startReplaceGroup(-22703227);
                                                            composerStartRestartGroup.endReplaceGroup();
                                                            if (analyzeResult != null) {
                                                                if (z2) {
                                                                }
                                                                String str42 = strStringResource;
                                                                if (tips == null) {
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
                    }
                }
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.ltf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return RecommendResultKt.y(analyzeResult, i, i2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    public static final Boolean v(MutableState<Boolean> mutableState) {
        return mutableState.getValue();
    }

    public static final void w(MutableState<Boolean> mutableState, Boolean bool) {
        mutableState.setValue(bool);
    }

    public static final Unit x(MutableState mutableState, RecommendSportResultBean it) {
        Intrinsics.checkNotNullParameter(it, "it");
        w(mutableState, Boolean.valueOf(it.getSupportsFatmax()));
        return Unit.INSTANCE;
    }

    public static final Unit y(AnalyzeResult analyzeResult, int i, int i2, Composer composer, int i3) {
        u(analyzeResult, i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void z(@NotNull final String title, @NotNull final String contentStr, final long j, @Nullable Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(contentStr, "contentStr");
        Composer composerStartRestartGroup = composer.startRestartGroup(-656791264);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(title) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(contentStr) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changed(j) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-656791264, i2, -1, "com.heytap.sports.recommend.ui.RecommendSportInfoItem (RecommendResult.kt:296)");
            }
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            Modifier.Companion companion = Modifier.INSTANCE;
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Vertical top = arrangement.getTop();
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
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
            int i3 = i2;
            TextKt.m1514Text4IGK_g(title, (Modifier) null, Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.lib_ui_black, composerStartRestartGroup, 0), 0.9f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(16), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, 0L, FontWeight.INSTANCE.getSemiBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (DefaultConstructorMarker) null), composerStartRestartGroup, (i2 & 14) | ConfigPackage.FRAME_SIZE_4, 1572864, 65522);
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(2), 0.0f, 0.0f, 13, null);
            Alignment.Vertical centerVertically = companion2.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically, composerStartRestartGroup, 48);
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
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(contentStr, (Modifier) companion, j, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ((i3 >> 3) & 14) | 3120 | (i3 & 896), 0, 131056);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.mtf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RecommendResultKt.A(title, contentStr, j, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
