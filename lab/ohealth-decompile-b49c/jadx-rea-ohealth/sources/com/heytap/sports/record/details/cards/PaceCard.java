package com.heytap.sports.record.details.cards;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.appcompat.content.res.AppCompatResources;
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
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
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
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.databaseengine.model.TrackMetaData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.view.recyclercard.RecyclerCardController;
import com.heytap.health.core.widget.charts.HealthLineChart;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.sport.SportChartDataUtils;
import com.heytap.sporthealth.blib.weiget.share.vb.DataType;
import com.heytap.sports.R$color;
import com.heytap.sports.R$drawable;
import com.heytap.sports.R$string;
import com.heytap.sports.record.details.RecordDetailsActivity;
import com.heytap.sports.record.details.adapter.ChartUiKey;
import com.heytap.sports.record.details.cards.PaceCard;
import com.heytap.sports.record.details.vm.SportChartDataViewModel;
import com.heytap.sports.record.details.vm.SportRecordViewModel;
import com.oplus.aiunit.vision.PaceKmBarData;
import com.oplus.aiunit.vision.PaceSingleLapData;
import com.oplus.aiunit.vision.SegmentItem;
import com.oplus.aiunit.vision.cwk;
import com.oplus.aiunit.vision.d3d;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.i2l;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.nv8;
import com.oplus.aiunit.vision.pkg;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.s2e;
import com.oplus.aiunit.vision.syk;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.yyk;
import com.oplus.aiunit.vision.z2e;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u0013\u0010\u0012\u001a\u00020\b*\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\bH\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001dH\u0003¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\u001dH\u0003¢\u0006\u0004\b#\u0010$J\u0013\u0010&\u001a\u00020\b*\u00020%H\u0003¢\u0006\u0004\b&\u0010'J#\u0010+\u001a\u00020\b2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020)0(H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\u001d2\u0006\u0010-\u001a\u00020)H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00102\u001a\u0002002\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\u00182\u0006\u00104\u001a\u00020\u0018H\u0002¢\u0006\u0004\b5\u00106J?\u0010?\u001a\u00020>2\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u0002072\u0006\u0010:\u001a\u00020)2\u0006\u0010;\u001a\u00020\u001d2\u0006\u0010<\u001a\u00020\u001d2\u0006\u0010=\u001a\u000200H\u0002¢\u0006\u0004\b?\u0010@J;\u0010F\u001a\u00020E2\u0006\u0010A\u001a\u00020)2\u0006\u0010B\u001a\u0002002\u0006\u0010-\u001a\u00020)2\u0006\u0010<\u001a\u00020\u001d2\n\b\u0002\u0010D\u001a\u0004\u0018\u00010CH\u0002¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\bH\u0002¢\u0006\u0004\bH\u0010\u0003J\u001b\u0010J\u001a\u000200*\u00020)2\u0006\u0010I\u001a\u000200H\u0002¢\u0006\u0004\bJ\u0010KR\u0016\u0010O\u001a\u00020L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010S\u001a\u00020P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010<\u001a\u00020T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010Y\u001a\u00020W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010XR\u0016\u0010\\\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010^\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010[R\u0016\u0010`\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010_R\u0016\u0010c\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010e\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010[R \u0010j\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020g0\u000b0f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u001a\u0010k\u001a\b\u0012\u0004\u0012\u0002070f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010iR \u0010m\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020>0\u000b0f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010iR+\u0010s\u001a\u0002072\u0006\u0010n\u001a\u0002078B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b_\u0010i\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR\u0016\u0010u\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010_R7\u0010z\u001a\b\u0012\u0004\u0012\u00020E0\u000b2\f\u0010n\u001a\b\u0012\u0004\u0012\u00020E0\u000b8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bv\u0010i\u001a\u0004\bw\u0010\u000e\"\u0004\bx\u0010y¨\u0006{"}, d2 = {"Lcom/heytap/sports/record/details/cards/PaceCard;", "Lcom/heytap/sports/record/details/cards/e0;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "k", "(Landroid/content/Context;Landroid/view/View;)V", "", "Lcom/heytap/sports/record/details/adapter/ChartUiKey;", "q", "()Ljava/util/List;", "Lcom/heytap/sporthealth/blib/weiget/share/vb/DataType;", "w", "Landroidx/compose/ui/platform/ComposeView;", "z", "(Landroidx/compose/ui/platform/ComposeView;)V", "o", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/databaseengine/model/TrackMetaData;", "trackMetaData", "", "p0", "(Lcom/heytap/databaseengine/model/TrackMetaData;)D", "R", "(Landroidx/compose/runtime/Composer;I)V", "", "avgStr", "bestStr", "d0", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "minuteUnit", "X", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/foundation/layout/ColumnScope;", "U", "(Landroidx/compose/foundation/layout/ColumnScope;Landroidx/compose/runtime/Composer;I)V", "", "", "timeMap", "s0", "(Ljava/util/Map;)V", RecordCombinedLineChart.KEY_PACE, "t0", "(I)Ljava/lang/String;", "", "value", "m0", "(F)F", "allKm", "A0", "(D)D", "", "isFast", "isNotEnough", "numKm", "paceStr", "duration", "percent", "Lcom/oplus/aiunit/vision/t2e;", "n0", "(ZZILjava/lang/String;Ljava/lang/String;F)Lcom/oplus/aiunit/vision/t2e;", "lapNum", "lapDistance", "Landroidx/compose/ui/graphics/Color;", "itemColor", "Lcom/oplus/aiunit/vision/a3e;", "B0", "(IFILjava/lang/String;Landroidx/compose/ui/graphics/Color;)Lcom/oplus/aiunit/vision/a3e;", "F0", "distance", "D0", "(IF)F", "Lcom/heytap/databaseengine/model/OneTimeSport;", "t", "Lcom/heytap/databaseengine/model/OneTimeSport;", "oneTimeSport", "Lcom/heytap/databaseengine/model/SportMetaData;", "u", "Lcom/heytap/databaseengine/model/SportMetaData;", "mTrackMetaData", "", "v", "J", "Lcom/heytap/databaseengine/model/RunExtra;", "Lcom/heytap/databaseengine/model/RunExtra;", "runExtra", "x", "Z", "isLapPace", "y", "hasTurnsDistance", UserInfo.SEX_FEMALE, "trackDistance", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "D", "allDistance", "B", "isBritishUnit", "Landroidx/compose/runtime/MutableState;", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "C", "Landroidx/compose/runtime/MutableState;", "chartList", "isLoadAll", ExifInterface.LONGITUDE_EAST, "kmList", "<set-?>", "r0", "()Z", "x0", "(Z)V", "isExpand", "G", "fastestInDetails", "H", "o0", "y0", "(Ljava/util/List;)V", "lapPaceList", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPaceCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaceCard.kt\ncom/heytap/sports/record/details/cards/PaceCard\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 10 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 11 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 12 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,659:1\n248#1,4:690\n247#1:695\n254#1,4:731\n253#1:735\n259#1:743\n260#1:854\n261#1:856\n81#2:660\n107#2,2:661\n81#2:663\n107#2,2:664\n1225#3,6:666\n1225#3,6:672\n1225#3,6:678\n1225#3,6:684\n1225#3,6:779\n1225#3,6:785\n1225#3,6:796\n1225#3,6:802\n1225#3,6:980\n1225#3,6:986\n1225#3,6:992\n1225#3,6:998\n1225#3,6:1004\n1225#3,6:1052\n154#4:694\n154#4:848\n154#4:857\n154#4:893\n154#4:1010\n154#4:1051\n68#5,6:696\n74#5:730\n68#5,6:744\n74#5:778\n78#5:795\n78#5:855\n68#5,6:858\n74#5:892\n78#5:938\n68#5,6:1011\n74#5:1045\n78#5:1050\n78#6,11:702\n78#6,11:750\n91#6:794\n78#6,11:814\n91#6:846\n91#6:852\n78#6,11:864\n78#6,11:900\n91#6:932\n91#6:937\n78#6,11:945\n91#6:977\n78#6,11:1017\n91#6:1049\n78#6,11:1064\n91#6:1096\n456#7,8:713\n464#7,3:727\n456#7,8:761\n464#7,3:775\n467#7,3:791\n456#7,8:825\n464#7,3:839\n467#7,3:843\n467#7,3:849\n456#7,8:875\n464#7,3:889\n456#7,8:911\n464#7,3:925\n467#7,3:929\n467#7,3:934\n456#7,8:956\n464#7,3:970\n467#7,3:974\n456#7,8:1028\n464#7,3:1042\n467#7,3:1046\n456#7,8:1075\n464#7,3:1089\n467#7,3:1093\n3737#8,6:721\n3737#8,6:769\n3737#8,6:833\n3737#8,6:883\n3737#8,6:919\n3737#8,6:964\n3737#8,6:1036\n3737#8,6:1083\n74#9,7:736\n74#9,6:808\n80#9:842\n84#9:847\n84#9:853\n74#9,6:894\n80#9:928\n84#9:933\n87#10,6:939\n93#10:973\n97#10:978\n87#10,6:1058\n93#10:1092\n97#10:1097\n77#11:979\n1869#12,2:1098\n1878#12,3:1100\n1869#12,2:1103\n1869#12,2:1105\n*S KotlinDebug\n*F\n+ 1 PaceCard.kt\ncom/heytap/sports/record/details/cards/PaceCard\n*L\n195#1:690,4\n195#1:695\n195#1:731,4\n195#1:735\n195#1:743\n195#1:854\n195#1:856\n97#1:660\n97#1:661,2\n101#1:663\n101#1:664,2\n174#1:666,6\n175#1:672,6\n176#1:678,6\n177#1:684,6\n201#1:779,6\n202#1:785,6\n223#1:796,6\n225#1:802,6\n293#1:980,6\n294#1:986,6\n295#1:992,6\n306#1:998,6\n311#1:1004,6\n349#1:1052,6\n195#1:694\n238#1:848\n251#1:857\n257#1:893\n322#1:1010\n347#1:1051\n195#1:696,6\n195#1:730\n196#1:744,6\n196#1:778\n196#1:795\n195#1:855\n247#1:858,6\n247#1:892\n247#1:938\n318#1:1011,6\n318#1:1045\n318#1:1050\n195#1:702,11\n196#1:750,11\n196#1:794\n218#1:814,11\n218#1:846\n195#1:852\n247#1:864,11\n253#1:900,11\n253#1:932\n247#1:937\n264#1:945,11\n264#1:977\n318#1:1017,11\n318#1:1049\n344#1:1064,11\n344#1:1096\n195#1:713,8\n195#1:727,3\n196#1:761,8\n196#1:775,3\n196#1:791,3\n218#1:825,8\n218#1:839,3\n218#1:843,3\n195#1:849,3\n247#1:875,8\n247#1:889,3\n253#1:911,8\n253#1:925,3\n253#1:929,3\n247#1:934,3\n264#1:956,8\n264#1:970,3\n264#1:974,3\n318#1:1028,8\n318#1:1042,3\n318#1:1046,3\n344#1:1075,8\n344#1:1089,3\n344#1:1093,3\n195#1:721,6\n196#1:769,6\n218#1:833,6\n247#1:883,6\n253#1:919,6\n264#1:964,6\n318#1:1036,6\n344#1:1083,6\n195#1:736,7\n218#1:808,6\n218#1:842\n218#1:847\n195#1:853\n253#1:894,6\n253#1:928\n253#1:933\n264#1:939,6\n264#1:973\n264#1:978\n344#1:1058,6\n344#1:1092\n344#1:1097\n284#1:979\n381#1:1098,2\n397#1:1100,3\n546#1:1103,2\n608#1:1105,2\n*E\n"})
/* loaded from: classes7.dex */
public final class PaceCard extends e0 {

    /* renamed from: A, reason: from kotlin metadata */
    public double allDistance;

    /* renamed from: G, reason: from kotlin metadata */
    public float fastestInDetails;

    /* renamed from: x, reason: from kotlin metadata */
    public boolean isLapPace;

    /* renamed from: y, reason: from kotlin metadata */
    public boolean hasTurnsDistance;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public OneTimeSport oneTimeSport = new OneTimeSport();

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public SportMetaData mTrackMetaData = new SportMetaData();

    /* renamed from: v, reason: from kotlin metadata */
    public long duration = 120000;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public RunExtra runExtra = new RunExtra(0, 0, 0, 0, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0, null, 0, 0, 0, 0, 0, 0, null, null, null, null, 0, 0, 0.0f, 0, 0, 0, 0, null, 0, 0, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0.0f, null, 0, 0, 0, 0, 0, 0, 0, null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, -1, -1, -1, -1, -1, 8388607, null);

    /* renamed from: z, reason: from kotlin metadata */
    public float trackDistance = 1000.0f;

    /* renamed from: B, reason: from kotlin metadata */
    public final boolean isBritishUnit = fwk.L();

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final MutableState<List<TimeStampedData>> chartList = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Boolean> isLoadAll = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.TRUE, null, 2, null);

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public final MutableState<List<PaceKmBarData>> kmList = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public final MutableState isExpand = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public final MutableState lapPaceList = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);

    /* JADX INFO: Access modifiers changed from: private */
    public final void F0() {
        List<com.heytap.health.base.view.recyclercard.a> arrayList;
        Context mContext = getMContext();
        if (mContext != null) {
            i2l.Companion companion = i2l.INSTANCE;
            String clientDataId = this.oneTimeSport.getClientDataId();
            Context mContext2 = getMContext();
            Intrinsics.checkNotNull(mContext2, "null cannot be cast to non-null type com.heytap.sports.record.details.RecordDetailsActivity");
            RecyclerCardController cardController = ((RecordDetailsActivity) mContext2).getCardController();
            if (cardController == null || (arrayList = cardController.k()) == null) {
                arrayList = new ArrayList<>();
            }
            companion.b(mContext, clientDataId, RecordCombinedLineChart.KEY_PACE, arrayList);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x011f  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void R(Composer composer, final int i) {
        int i2;
        int i3;
        int i4;
        String strP;
        MutableState<Map<Integer, List<List<SegmentItem>>>> mutableStateT;
        Composer composerStartRestartGroup = composer.startRestartGroup(-2021773152);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2021773152, i2, -1, "com.heytap.sports.record.details.cards.PaceCard.ComposeContent (PaceCard.kt:172)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                composerStartRestartGroup.updateRememberedValue(this.chartList);
            }
            if (composerStartRestartGroup.rememberedValue() == companion.getEmpty()) {
                composerStartRestartGroup.updateRememberedValue(this.isLoadAll);
            }
            if (composerStartRestartGroup.rememberedValue() == companion.getEmpty()) {
                composerStartRestartGroup.updateRememberedValue(this.kmList);
            }
            if (composerStartRestartGroup.rememberedValue() == companion.getEmpty()) {
                SportRecordViewModel mSportRecordViewModel = getMSportRecordViewModel();
                composerStartRestartGroup.updateRememberedValue(mSportRecordViewModel != null ? mSportRecordViewModel.T() : null);
            }
            boolean zIsEmpty = this.chartList.getValue().isEmpty();
            SportRecordViewModel mSportRecordViewModel2 = getMSportRecordViewModel();
            Map<Integer, List<List<SegmentItem>>> value = (mSportRecordViewModel2 == null || (mutableStateT = mSportRecordViewModel2.T()) == null) ? null : mutableStateT.getValue();
            boolean z = (value == null || value.isEmpty()) && (this.mTrackMetaData.getTotalDistance() >= 1000 || (this.isLapPace && this.runExtra.getNumberOfTurns() > 0));
            if (!this.isBritishUnit || this.runExtra.getBsTotalDistance() <= 0) {
                i3 = 6;
                i4 = i2;
                strP = yyk.p(this.mTrackMetaData.getAvgPace());
            } else {
                i3 = 6;
                i4 = i2;
                strP = syk.a(fwk.H(this.mTrackMetaData.getRunExtra(), this.mTrackMetaData.getAvgPace(), this.mTrackMetaData.getTotalTime()));
            }
            if (this.mTrackMetaData.getBestPace() <= 0) {
                float f = this.fastestInDetails;
                String strP2 = f == 0.0f ? yyk.p(this.mTrackMetaData.getBestPace()) : yyk.p((long) (f * (-1)));
                if (z || !zIsEmpty) {
                    composerStartRestartGroup.startReplaceGroup(1978634942);
                    int i5 = (i4 << 3) & 112;
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    float f2 = 16;
                    Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(companion2, 0.0f, 1, null), null, false, 3, null), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(12), Dp.m4370constructorimpl(f2), 0.0f, 8, null);
                    composerStartRestartGroup.startReplaceableGroup(733328855);
                    Alignment.Companion companion3 = Alignment.INSTANCE;
                    MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion3.getTopStart(), false, composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                    Function0<ComposeUiNode> constructor = companion4.getConstructor();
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
                    float f3 = 14;
                    Modifier modifierM201backgroundbw27NRU = BackgroundKt.m201backgroundbw27NRU(companion2, ColorResources_androidKt.colorResource(R$color.sports_record_detail_card, composerStartRestartGroup, 0), RoundedCornerShapeKt.m824RoundedCornerShapea9UjIt4(Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(f3)));
                    composerStartRestartGroup.startReplaceableGroup(-483455358);
                    Arrangement arrangement = Arrangement.INSTANCE;
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion3.getStart(), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor2 = companion4.getConstructor();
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
                    Modifier modifierWrapContentHeight$default = SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(companion2, 0.0f, 1, null), null, false, 3, null);
                    composerStartRestartGroup.startReplaceableGroup(733328855);
                    MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(companion3.getTopStart(), false, composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor3 = companion4.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierWrapContentHeight$default);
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
                    Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRememberBoxMeasurePolicy2, companion4.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion4.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion4.getSetCompositeKeyHash();
                    if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                        composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    }
                    function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    if (zIsEmpty) {
                        composerStartRestartGroup.startReplaceGroup(-2116385326);
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1730547312);
                        boolean zChangedInstance = composerStartRestartGroup.changedInstance(this);
                        Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (zChangedInstance || objRememberedValue2 == companion.getEmpty()) {
                            objRememberedValue2 = new PaceCard$ComposeContent$5$1$1$1(this);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        SportCardComposeKt.y0((Function0) objRememberedValue2, composerStartRestartGroup, 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    int i6 = R$string.sports_pace;
                    Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == companion.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.k2e
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PaceCard.S();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    SportCardComposeKt.h0(i6, (Function0) objRememberedValue3, composerStartRestartGroup, 48, 0);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    Intrinsics.checkNotNull(strP);
                    Intrinsics.checkNotNull(strP2);
                    d0(strP, strP2, composerStartRestartGroup, (i4 << 6) & 896);
                    if (zIsEmpty) {
                        composerStartRestartGroup.startReplaceGroup(-1277716296);
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1267879469);
                        Modifier modifierWrapContentHeight$default2 = SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(companion2, 0.0f, 1, null), null, false, 3, null);
                        boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(this);
                        Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (zChangedInstance2 || objRememberedValue4 == companion.getEmpty()) {
                            objRememberedValue4 = new PaceCard$ComposeContent$5$2$1(this);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        KFunction kFunction = (KFunction) objRememberedValue4;
                        Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue5 == companion.getEmpty()) {
                            objRememberedValue5 = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        }
                        Modifier modifierM234clickableO2vRcR0$default = ClickableKt.m234clickableO2vRcR0$default(modifierWrapContentHeight$default2, (MutableInteractionSource) objRememberedValue5, null, false, null, null, (Function0) kFunction, 28, null);
                        composerStartRestartGroup.startReplaceableGroup(-483455358);
                        MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion3.getStart(), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(-1323940314);
                        int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Function0<ComposeUiNode> constructor4 = companion4.getConstructor();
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
                        Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyColumnMeasurePolicy2, companion4.getSetMeasurePolicy());
                        Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap4, companion4.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = companion4.getSetCompositeKeyHash();
                        if (composerM1583constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                            composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                            composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                        }
                        function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(2058660585);
                        X(StringResources_androidKt.stringResource(R$string.sports_minute, composerStartRestartGroup, 0), composerStartRestartGroup, i5);
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    if (z) {
                        composerStartRestartGroup.startReplaceGroup(-1267291709);
                        U(columnScopeInstance, composerStartRestartGroup, i3 | i5);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1267227446);
                        BoxKt.Box(SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(companion2, 0.0f, 1, null), Dp.m4370constructorimpl(20)), composerStartRestartGroup, i3);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(1969773282);
                }
                composerStartRestartGroup.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.l2e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PaceCard.T(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit S() {
        pqc.a().a("moduleid", 10).c("position1", 1);
        u1.c().a("/sports/RecordDetailInstructionActivity").withString("type", RecordCombinedLineChart.KEY_PACE).navigation();
        return Unit.INSTANCE;
    }

    public static final Unit T(PaceCard paceCard, int i, Composer composer, int i2) {
        paceCard.R(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit V(PaceCard paceCard) {
        if (!paceCard.isLoadAll.getValue().booleanValue()) {
            pqc.a().a("moduleid", 10).c("position1", 2);
            paceCard.x0(!paceCard.r0());
        }
        return Unit.INSTANCE;
    }

    public static final Unit W(PaceCard paceCard, ColumnScope columnScope, int i, Composer composer, int i2) {
        paceCard.U(columnScope, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit Y(PaceCard paceCard, HealthLineChart it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SportCardComposeKt.B0(it, Float.valueOf(paceCard.mTrackMetaData.getAvgPace() * (-1.0f)));
        return Unit.INSTANCE;
    }

    public static final float[] Z(PaceCard paceCard, float f, float f2) {
        float f3 = 60;
        return new float[]{paceCard.m0((((int) Math.floor(f / f3)) - 1) * 60.0f), paceCard.m0((((int) Math.ceil(f2 / f3)) + 1) * 60.0f)};
    }

    public static final String a0(String str, int i, double d, double d2) {
        int i2 = (int) ((d * d2) / 60000);
        if (i != 0) {
            return String.valueOf(i2);
        }
        return i2 + str;
    }

    public static final String b0(PaceCard paceCard, int i, double d) {
        return paceCard.t0((int) ((-1) * d));
    }

    public static final Unit c0(PaceCard paceCard, String str, int i, Composer composer, int i2) {
        paceCard.X(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit e0(PaceCard paceCard, String str, String str2, int i, Composer composer, int i2) {
        paceCard.d0(str, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float m0(float value) {
        return value < 0.0f ? nv8.a(((long) value) * (-1)) * (-1.0f) : nv8.a((long) value);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit q0(PaceCard paceCard, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2081014060, i, -1, "com.heytap.sports.record.details.cards.PaceCard.initCompose.<anonymous> (PaceCard.kt:169)");
            }
            paceCard.R(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit u0(final PaceCard paceCard, LifecycleOwner lifecycleOwner, OneTimeSport oneTimeSport) {
        LiveData<List<TimeStampedData>> liveDataU;
        if (oneTimeSport == null) {
            return Unit.INSTANCE;
        }
        paceCard.oneTimeSport = oneTimeSport;
        SportMetaData sportMetaData = (SportMetaData) nk8.a(oneTimeSport.getMetaData(), SportMetaData.class);
        if (sportMetaData != null) {
            paceCard.mTrackMetaData = sportMetaData;
            if (sportMetaData.getTotalTime() > 0) {
                paceCard.duration = sportMetaData.getTotalTime();
            }
        } else {
            f2b.g("PaceCard", "no metaData");
        }
        RunExtra runExtra = (RunExtra) nk8.a(paceCard.mTrackMetaData.getRunExtra(), RunExtra.class);
        if (runExtra != null) {
            paceCard.runExtra = runExtra;
        }
        paceCard.allDistance = paceCard.A0(paceCard.p0(paceCard.mTrackMetaData));
        paceCard.isLapPace = pkg.P(pkg.a, null, paceCard.runExtra, 1, null);
        List<Integer> turnsDistance = paceCard.runExtra.getTurnsDistance();
        paceCard.hasTurnsDistance = !(turnsDistance == null || turnsDistance.isEmpty());
        int trackNumber = paceCard.runExtra.getTrackNumber();
        paceCard.trackDistance = (!paceCard.isLapPace || 1 > trackNumber || trackNumber >= 10) ? 1000.0f : r11.h().get(trackNumber - 1).intValue();
        SportChartDataViewModel viewModel = paceCard.getViewModel();
        if (viewModel != null && (liveDataU = viewModel.U()) != null) {
            liveDataU.observe(lifecycleOwner, new s2e(new Function1() { // from class: com.oplus.aiunit.vision.m2e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PaceCard.w0(this.i, (List) obj);
                }
            }));
        }
        paceCard.s().add(BuildersKt__Builders_commonKt.launch$default(paceCard.r(), null, null, new PaceCard$renderView$1$1$5(paceCard, null), 3, null));
        return Unit.INSTANCE;
    }

    public static final Unit w0(PaceCard paceCard, List list) {
        BuildersKt__Builders_commonKt.launch$default(paceCard.r(), null, null, new PaceCard$renderView$1$1$4$1(list, paceCard, null), 3, null);
        return Unit.INSTANCE;
    }

    public final double A0(double allKm) {
        return new BigDecimal(String.valueOf(allKm)).setScale(2, RoundingMode.DOWN).doubleValue();
    }

    public final PaceSingleLapData B0(int lapNum, float lapDistance, int pace, String duration, Color itemColor) {
        String string;
        List<Integer> bsTurnsDistance;
        String strValueOf = String.valueOf(lapNum);
        if (fwk.L() && (bsTurnsDistance = this.runExtra.getBsTurnsDistance()) != null && (!bsTurnsDistance.isEmpty())) {
            List<Integer> bsTurnsDistance2 = this.runExtra.getBsTurnsDistance();
            if (bsTurnsDistance2 != null && lapNum <= bsTurnsDistance2.size()) {
                int iIntValue = bsTurnsDistance2.get(lapNum - 1).intValue();
                String strC = cwk.INSTANCE.c();
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(iIntValue / 1000.0f)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                strValueOf = lapNum + " (" + str + " " + strC + ")";
            }
        } else {
            List<Integer> turnsDistance = this.runExtra.getTurnsDistance();
            int iIntValue2 = 0;
            if (turnsDistance != null) {
                Iterator<T> it = turnsDistance.iterator();
                while (it.hasNext()) {
                    iIntValue2 += ((Number) it.next()).intValue();
                }
            }
            int totalDistance = (this.mTrackMetaData.getTotalDistance() * 10) - iIntValue2;
            List<Integer> turnsDistance2 = this.runExtra.getTurnsDistance();
            if (turnsDistance2 != null) {
                if (lapNum <= turnsDistance2.size()) {
                    int iIntValue3 = turnsDistance2.get(lapNum - 1).intValue();
                    Context mContext = getMContext();
                    Intrinsics.checkNotNull(mContext);
                    string = mContext.getString(R$string.sports_pace_lap_turn_distance, Integer.valueOf(lapNum), Float.valueOf(iIntValue3 / 10000.0f));
                    Intrinsics.checkNotNull(string);
                } else {
                    Context mContext2 = getMContext();
                    Intrinsics.checkNotNull(mContext2);
                    string = mContext2.getString(R$string.sports_pace_lap_turn_distance, Integer.valueOf(lapNum), Float.valueOf(totalDistance / 10000.0f));
                    Intrinsics.checkNotNull(string);
                }
                strValueOf = string;
            }
        }
        String str2 = strValueOf;
        Double dC = fwk.c(Double.valueOf(lapDistance / 10000.0d));
        Intrinsics.checkNotNullExpressionValue(dC, "autoFormat2Mile(...)");
        String strA = d3d.a(2, dC.doubleValue());
        Intrinsics.checkNotNullExpressionValue(strA, "formatDataModeDownWithXDecimalPlaces(...)");
        String strP = yyk.p(pace);
        Intrinsics.checkNotNullExpressionValue(strP, "transformPace(...)");
        return new PaceSingleLapData(str2, duration, strA, strP, itemColor, null);
    }

    public final float D0(int i, float f) {
        return f == 0.0f ? i : i / (f / 10000);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void U(final ColumnScope columnScope, Composer composer, final int i) {
        int i2;
        String strStringResource;
        Composer composerStartRestartGroup = composer.startRestartGroup(630710698);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(columnScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(630710698, i2, -1, "com.heytap.sports.record.details.cards.PaceCard.KmPaceChart (PaceCard.kt:316)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(SizeKt.wrapContentWidth$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), null, false, 3, null), Dp.m4370constructorimpl(16), Dp.m4370constructorimpl(15), Dp.m4370constructorimpl(12), 0.0f, 8, null);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composerStartRestartGroup, 0);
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
            if (this.hasTurnsDistance || this.isLapPace) {
                composerStartRestartGroup.startReplaceGroup(1383812348);
                strStringResource = StringResources_androidKt.stringResource(R$string.sports_pace_card_laps_distance, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1383949244);
                strStringResource = StringResources_androidKt.stringResource(this.isBritishUnit ? R$string.sports_pace_card_mile : R$string.sports_pace_card_km, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (this.isLapPace) {
                composerStartRestartGroup.startReplaceGroup(1384166461);
                z2e.l(r0() ? o0() : CollectionsKt.take(o0(), 11), composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1384272481);
                z2e.j(strStringResource, false, 0.0f, 0.0f, 0.0f, r0() ? this.kmList.getValue() : CollectionsKt.take(this.kmList.getValue(), 10), composerStartRestartGroup, 48, 28);
                composerStartRestartGroup.endReplaceGroup();
            }
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            Modifier modifierAlign = columnScope.align(SizeKt.m589height3ABfNKs(SizeKt.wrapContentWidth$default(companion, null, false, 3, null), Dp.m4370constructorimpl(this.isLoadAll.getValue().booleanValue() ? 20 : 30)), companion2.getCenterHorizontally());
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.n2e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PaceCard.V(this.i);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Modifier modifierM236clickableXHw0xAI$default = ClickableKt.m236clickableXHw0xAI$default(modifierAlign, false, null, null, (Function0) objRememberedValue, 7, null);
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), companion2.getTop(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM236clickableXHw0xAI$default);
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
            if (this.isLoadAll.getValue().booleanValue()) {
                composerStartRestartGroup.startReplaceGroup(1824165884);
            } else {
                composerStartRestartGroup.startReplaceGroup(1839356938);
                ImageKt.Image(PainterResources_androidKt.painterResource(r0() ? R$drawable.sports_ic_collapse : R$drawable.sports_ic_expand, composerStartRestartGroup, 0), (String) null, rowScopeInstance.align(companion, companion2.getTop()), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.o2e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PaceCard.W(this.i, columnScope, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void X(final String str, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(575939389);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(575939389, i2, -1, "com.heytap.sports.record.details.cards.PaceCard.PaceLineChart (PaceCard.kt:273)");
            }
            List<? extends TimeStampedData> mutableList = CollectionsKt.toMutableList((Collection) this.chartList.getValue());
            long timestamp = (mutableList.isEmpty() || ((TimeStampedData) CollectionsKt.last((List) mutableList)).getTimestamp() <= this.duration) ? this.duration : ((TimeStampedData) CollectionsKt.last((List) mutableList)).getTimestamp();
            int iM2113toArgb8_81llA = ColorKt.m2113toArgb8_81llA(ColorResources_androidKt.colorResource(R$color.sports_health_charts_pace, composerStartRestartGroup, 0));
            Drawable drawable = AppCompatResources.getDrawable((Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext()), R$drawable.sports_health_charts_pace_fill);
            Intrinsics.checkNotNull(drawable);
            float unit = timestamp / ((float) TimeUnit.SECOND.getUnit());
            SportChartDataUtils sportChartDataUtils = SportChartDataUtils.a;
            float fU = sportChartDataUtils.u(timestamp) * 60.0f;
            float fI = sportChartDataUtils.i(mutableList);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new PaceCard$PaceLineChart$1$1(this);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.q2e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PaceCard.Y(this.i, (HealthLineChart) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Function1 function12 = (Function1) objRememberedValue2;
            boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function2() { // from class: com.oplus.aiunit.vision.r2e
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PaceCard.Z(this.i, ((Float) obj).floatValue(), ((Float) obj2).floatValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            Function2 function2 = (Function2) objRememberedValue3;
            boolean z = (i2 & 14) == 4;
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function3() { // from class: com.oplus.aiunit.vision.g2e
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return PaceCard.a0(str, ((Integer) obj).intValue(), ((Double) obj2).doubleValue(), ((Double) obj3).doubleValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            Function3 function3 = (Function3) objRememberedValue4;
            boolean zChangedInstance4 = composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance4 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function2() { // from class: com.oplus.aiunit.vision.h2e
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PaceCard.b0(this.i, ((Integer) obj).intValue(), ((Double) obj2).doubleValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            composer2 = composerStartRestartGroup;
            SportCardComposeKt.j0(false, iM2113toArgb8_81llA, drawable, false, 100, unit, fU, fI, mutableList, null, null, function1, function12, function2, function3, (Function2) objRememberedValue5, composer2, 27648, 0, 1537);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.i2e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PaceCard.c0(this.i, str, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void d0(String str, String str2, Composer composer, final int i) {
        int i2;
        final String str3;
        final String str4;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1741472395);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str2) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            str3 = str;
            str4 = str2;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1741472395, i3, -1, "com.heytap.sports.record.details.cards.PaceCard.StatisticsItem (PaceCard.kt:263)");
            }
            Modifier modifierWrapContentHeight$default = SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, 3, null);
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            SportCardComposeKt.O(rowScopeInstance, StringResources_androidKt.stringResource(R$string.sports_pace_card_avg_pace, composerStartRestartGroup, 0), str, "", null, composerStartRestartGroup, 3078 | ((i3 << 6) & 896), 8);
            str3 = str;
            str4 = str2;
            SportCardComposeKt.O(rowScopeInstance, StringResources_androidKt.stringResource(R$string.sports_max_pace, composerStartRestartGroup, 0), str4, "", null, composerStartRestartGroup, 3078 | ((i3 << 3) & 896), 8);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.p2e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PaceCard.e0(this.i, str3, str4, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public void k(@Nullable Context context, @Nullable View cardView) {
        SportRecordViewModel mSportRecordViewModel;
        MutableLiveData<OneTimeSport> mutableLiveDataP;
        super.k(context, cardView);
        final LifecycleOwner lifecycleOwner = (LifecycleOwner) context;
        if (lifecycleOwner == null || (mSportRecordViewModel = getMSportRecordViewModel()) == null || (mutableLiveDataP = mSportRecordViewModel.P()) == null) {
            return;
        }
        mutableLiveDataP.observe(lifecycleOwner, new s2e(new Function1() { // from class: com.oplus.aiunit.vision.j2e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PaceCard.u0(this.i, lifecycleOwner, (OneTimeSport) obj);
            }
        }));
    }

    public final PaceKmBarData n0(boolean isFast, boolean isNotEnough, int numKm, String paceStr, String duration, float percent) {
        Context mContext;
        String string;
        int iIntValue;
        String string2;
        long jColor;
        Context mContext2;
        Context mContext3;
        Context mContext4;
        String str = "%s";
        if (!isNotEnough ? !(!isFast || (mContext = getMContext()) == null || (string = mContext.getString(R$string.sports_fastest_pace)) == null) : !(!this.isLapPace ? !this.isBritishUnit ? (mContext2 = getMContext()) == null || (string = mContext2.getString(R$string.sports_pace_km_not_enough)) == null : (mContext3 = getMContext()) == null || (string = mContext3.getString(R$string.sports_pace_mile_not_enough)) == null : (mContext4 = getMContext()) == null || (string = mContext4.getString(R$string.sports_pace_lap_not_enough)) == null)) {
            str = string;
        }
        String str2 = String.format(str, Arrays.copyOf(new Object[]{paceStr}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        String strValueOf = String.valueOf(numKm);
        if (this.isBritishUnit) {
            List<Integer> bsTurnsDistance = this.runExtra.getBsTurnsDistance();
            if (bsTurnsDistance != null && numKm <= bsTurnsDistance.size()) {
                int iIntValue2 = bsTurnsDistance.get(numKm - 1).intValue();
                String strC = cwk.INSTANCE.c();
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str3 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(iIntValue2 / 1000.0f)}, 1));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                strValueOf = numKm + " (" + str3 + " " + strC + ")";
            }
        } else {
            List<Integer> turnsDistance = this.runExtra.getTurnsDistance();
            if (turnsDistance != null) {
                Iterator<T> it = turnsDistance.iterator();
                iIntValue = 0;
                while (it.hasNext()) {
                    iIntValue += ((Number) it.next()).intValue();
                }
            } else {
                iIntValue = 0;
            }
            int totalDistance = (this.mTrackMetaData.getTotalDistance() * 10) - iIntValue;
            List<Integer> turnsDistance2 = this.runExtra.getTurnsDistance();
            if (turnsDistance2 != null) {
                if (numKm <= turnsDistance2.size()) {
                    int iIntValue3 = turnsDistance2.get(numKm - 1).intValue();
                    Context mContext5 = getMContext();
                    Intrinsics.checkNotNull(mContext5);
                    string2 = mContext5.getString(R$string.sports_pace_lap_turn_distance, Integer.valueOf(numKm), Float.valueOf(iIntValue3 / 10000.0f));
                    Intrinsics.checkNotNull(string2);
                } else {
                    Context mContext6 = getMContext();
                    Intrinsics.checkNotNull(mContext6);
                    string2 = mContext6.getString(R$string.sports_pace_lap_turn_distance, Integer.valueOf(numKm), Float.valueOf(totalDistance / 10000.0f));
                    Intrinsics.checkNotNull(string2);
                }
                strValueOf = string2;
            }
        }
        long sp = TextUnitKt.getSp(12);
        if (isNotEnough) {
            Context mContext7 = getMContext();
            jColor = ColorKt.Color(mContext7 != null ? mContext7.getColor(R$color.sports_km_pace_bar_text_not_enough) : 0);
        } else {
            Context mContext8 = getMContext();
            jColor = ColorKt.Color(mContext8 != null ? mContext8.getColor(R$color.sports_km_pace_bar_text) : 0);
        }
        long j = jColor;
        long jColor2 = ColorKt.Color(isFast ? 4294937625L : 4280929640L);
        Context mContext9 = getMContext();
        long jColor3 = ColorKt.Color(mContext9 != null ? mContext9.getColor(R$color.sports_km_pace_bar_bg) : 0);
        long sp2 = TextUnitKt.getSp(14);
        Context mContext10 = getMContext();
        return new PaceKmBarData(strValueOf, str2, sp, j, jColor2, jColor3, duration, sp2, ColorKt.Color(mContext10 != null ? mContext10.getColor(R$color.sports_chart_label_color) : 0), isNotEnough ? 0.0f : percent, null);
    }

    @Override // com.heytap.sports.record.details.cards.e0
    @Nullable
    public Object o(@NotNull Continuation<? super Unit> continuation) {
        x0(true);
        return Unit.INSTANCE;
    }

    public final List<PaceSingleLapData> o0() {
        return (List) this.lapPaceList.getValue();
    }

    public final double p0(TrackMetaData trackMetaData) {
        Double dC = fwk.c(Double.valueOf(trackMetaData.getTotalDistance() / 1000.0d));
        Intrinsics.checkNotNullExpressionValue(dC, "autoFormat2Mile(...)");
        return dC.doubleValue();
    }

    @Override // com.heytap.sports.record.details.cards.e0
    @NotNull
    public List<ChartUiKey> q() {
        return CollectionsKt.listOf(ChartUiKey.DILUTION_PACE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean r0() {
        return ((Boolean) this.isExpand.getValue()).booleanValue();
    }

    public final void s0(Map<Integer, Integer> timeMap) {
        boolean z;
        boolean z2;
        int i;
        boolean z3;
        int i2;
        float totalDistance;
        float fM0;
        float f;
        boolean z4;
        int iIntValue;
        int i3;
        boolean z5;
        PaceCard paceCard = this;
        if (timeMap.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        float fM02 = paceCard.m0(2.1474836E9f);
        float fM03 = paceCard.m0(-2.1474836E9f);
        Iterator<T> it = timeMap.entrySet().iterator();
        float f2 = fM02;
        float fCoerceAtLeast = fM03;
        while (true) {
            z = true;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (((Number) entry.getKey()).intValue() != timeMap.entrySet().size() - 1 || paceCard.allDistance % 1 == AudioStats.AUDIO_AMPLITUDE_NONE) {
                Float fValueOf = paceCard.runExtra.getTurnsDistance() != null ? Float.valueOf(r2.get(((Number) entry.getKey()).intValue()).intValue()) : null;
                if (fValueOf == null) {
                    fValueOf = Float.valueOf(paceCard.trackDistance * 10);
                }
                float fM04 = paceCard.m0(paceCard.D0(((Number) entry.getValue()).intValue(), fValueOf.floatValue()));
                float fCoerceAtMost = RangesKt.coerceAtMost(fM04, f2);
                fCoerceAtLeast = RangesKt.coerceAtLeast(fM04, fCoerceAtLeast);
                f2 = fCoerceAtMost;
            }
        }
        boolean z6 = timeMap.size() > ((int) paceCard.allDistance);
        int i4 = 0;
        int i5 = 0;
        int iFloatValue = 0;
        for (Object obj : timeMap.entrySet()) {
            int i6 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Map.Entry entry2 = (Map.Entry) obj;
            boolean z7 = z;
            int iIntValue2 = ((Number) entry2.getKey()).intValue() + 1;
            if (iIntValue2 == timeMap.size() && z6) {
                i = i5;
                z3 = z7;
            } else {
                i = i5;
                z3 = false;
            }
            if (z3) {
                i2 = i4;
                totalDistance = (paceCard.mTrackMetaData.getTotalDistance() * 10) - iFloatValue;
                fM0 = paceCard.m0(paceCard.D0(((Number) entry2.getValue()).intValue(), totalDistance));
            } else {
                Float fValueOf2 = paceCard.runExtra.getTurnsDistance() != null ? Float.valueOf(r6.get(((Number) entry2.getKey()).intValue()).intValue()) : null;
                if (fValueOf2 == null) {
                    i2 = i4;
                    fValueOf2 = Float.valueOf(paceCard.trackDistance * 10);
                } else {
                    i2 = i4;
                }
                iFloatValue += (int) fValueOf2.floatValue();
                totalDistance = fValueOf2.floatValue();
                fM0 = paceCard.m0(paceCard.D0(((Number) entry2.getValue()).intValue(), fValueOf2.floatValue()));
            }
            int i7 = iFloatValue;
            if (z3) {
                f = totalDistance;
                z4 = z3;
                iIntValue = ((int) (paceCard.mTrackMetaData.getTotalTime() / 1000)) - i;
            } else {
                f = totalDistance;
                z4 = z3;
                iIntValue = ((Number) entry2.getValue()).intValue();
            }
            int i8 = i + iIntValue;
            if (paceCard.isLapPace) {
                int i9 = (int) fM0;
                String str = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue / 3600), Integer.valueOf((iIntValue / 60) % 60), Integer.valueOf(iIntValue % 60)}, 3));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                arrayList2.add(paceCard.B0(iIntValue2, f, i9, str, i2 % 2 == 0 ? Color.m2049boximpl(ColorKt.Color(w0h.e(R$color.sports_km_pace_bar_bg))) : null));
            } else {
                if (!z4 && f2 == fM0) {
                    i3 = iIntValue2;
                    z5 = z7;
                } else {
                    i3 = iIntValue2;
                    z5 = false;
                }
                String strT0 = paceCard.t0((int) fM0);
                String str2 = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i8 / 3600), Integer.valueOf((i8 / 60) % 60), Integer.valueOf(i8 % 60)}, 3));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                paceCard = this;
                arrayList.add(paceCard.n0(z5, z4, i3, strT0, str2, (fM0 * 1.0f) / fCoerceAtLeast));
            }
            iFloatValue = i7;
            i5 = i8;
            i4 = i6;
            z = z7;
        }
        int i10 = i5;
        boolean z8 = z;
        if (paceCard.isLapPace) {
            int size = arrayList2.size();
            if (size > 0) {
                PaceSingleLapData paceSingleLapData = new PaceSingleLapData(w0h.j(R$string.sports_pace_card_lap_header_1), w0h.j(R$string.sports_pace_card_lap_header_2), fwk.L() ? w0h.j(R$string.sports_distance_with_unit_mile) : w0h.j(R$string.sports_pace_card_lap_header_3), w0h.j(R$string.sports_pace_card_lap_header_4), null, 16, null);
                String strJ = w0h.j(R$string.sports_pace_card_lap_footer_1);
                String str3 = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i10 / 3600), Integer.valueOf((i10 / 60) % 60), Integer.valueOf(i10 % 60)}, 3));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                Double dC = fwk.c(Double.valueOf(paceCard.mTrackMetaData.getTotalDistance() / 1000.0d));
                Intrinsics.checkNotNullExpressionValue(dC, "autoFormat2Mile(...)");
                String strA = d3d.a(2, dC.doubleValue());
                Intrinsics.checkNotNullExpressionValue(strA, "formatDataModeDownWithXDecimalPlaces(...)");
                String strP = yyk.p((long) paceCard.D0(i10, paceCard.mTrackMetaData.getTotalDistance() * 10.0f));
                Intrinsics.checkNotNullExpressionValue(strP, "transformPace(...)");
                PaceSingleLapData paceSingleLapData2 = new PaceSingleLapData(strJ, str3, strA, strP, size % 2 == 0 ? Color.m2049boximpl(ColorKt.Color(w0h.e(R$color.sports_km_pace_bar_bg))) : null, null);
                z2 = false;
                arrayList2.add(0, paceSingleLapData);
                arrayList2.add(paceSingleLapData2);
            } else {
                z2 = false;
            }
            paceCard.y0(arrayList2);
        } else {
            z2 = false;
            paceCard.kmList.setValue(arrayList);
        }
        paceCard.isLoadAll.setValue(Boolean.valueOf((!paceCard.isLapPace ? arrayList.size() <= 10 : arrayList2.size() <= 11) ? z2 : z8));
    }

    public final String t0(int pace) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.getDefault(), "%d'%02d\"", Arrays.copyOf(new Object[]{Integer.valueOf(pace / 60), Integer.valueOf(pace % 60)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Override // com.heytap.sports.record.details.cards.e0
    @NotNull
    public List<DataType> w() {
        String strJ = w0h.j(R$string.sports_max_pace);
        String strP = yyk.p(this.mTrackMetaData.getBestPace());
        Intrinsics.checkNotNullExpressionValue(strP, "transformPace(...)");
        return CollectionsKt.listOf(new DataType(strJ, false, false, "", strP, 6, null));
    }

    public final void x0(boolean z) {
        this.isExpand.setValue(Boolean.valueOf(z));
    }

    public final void y0(List<PaceSingleLapData> list) {
        this.lapPaceList.setValue(list);
    }

    @Override // com.heytap.sports.record.details.cards.e0
    public void z(@NotNull ComposeView composeView) {
        Intrinsics.checkNotNullParameter(composeView, "<this>");
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-2081014060, true, new Function2() { // from class: com.oplus.aiunit.vision.f2e
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return PaceCard.q0(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
    }
}
