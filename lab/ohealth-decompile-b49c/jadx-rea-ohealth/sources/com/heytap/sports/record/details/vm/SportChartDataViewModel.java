package com.heytap.sports.record.details.vm;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.collection.ArrayMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.graphics.drawable.DrawableKt;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.github.mikephil.charting.data.Entry;
import com.google.gson.reflect.TypeToken;
import com.heytap.databaseengine.model.FiveKmPlan;
import com.heytap.databaseengine.model.MetadataUnit;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.TrackMetaData;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.base.resource.ResourceBean;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.heytap.health.core.widget.charts.data.HealthCandleEntry;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.sport.SportChartDataUtils;
import com.heytap.sporthealth.blib.Consistents;
import com.heytap.sports.record.details.adapter.ChartUiKey;
import com.heytap.sports.record.details.model.SportChartDataRepository;
import com.heytap.sports.record.details.vm.SportChartDataViewModel;
import com.oplus.aiunit.vision.AdvancedPaceData;
import com.oplus.aiunit.vision.FiveKmCalData;
import com.oplus.aiunit.vision.SportChartOriginData;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.el6;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.ikm;
import com.oplus.aiunit.vision.m3a;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.seh;
import com.oplus.aiunit.vision.syg;
import com.oplus.aiunit.vision.ta6;
import com.oplus.aiunit.vision.xyg;
import com.platform.account.webview.constant.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u009f\u00012\u00020\u0001:\u0004 \u0001¡\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0081\u0001\u0010\u001b\u001a\u00020\u001a\"\u0004\b\u0000\u0010\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00042\u0012\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0\u00142$\u0010\u0017\u001a \u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u00000\u00162\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010 \u001a\u00020\u001a2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u000e2\u0006\u0010\u001f\u001a\u00020\u0011¢\u0006\u0004\b \u0010!J\u001f\u0010\"\u001a\u00020\u001a2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001f\u001a\u00020\u0011¢\u0006\u0004\b\"\u0010#J\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b%\u0010&J\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b'\u0010&J/\u0010)\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010(\u001a\u00020\u0006¢\u0006\u0004\b)\u0010\fJ\u001b\u0010,\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0\u000e\u0018\u00010*¢\u0006\u0004\b,\u0010-J\u001b\u0010.\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0\u000e\u0018\u00010*¢\u0006\u0004\b.\u0010-J\u001b\u0010/\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0\u000e\u0018\u00010*¢\u0006\u0004\b/\u0010-J\u001b\u00100\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0\u000e\u0018\u00010*¢\u0006\u0004\b0\u0010-J\u001b\u00101\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0\u000e\u0018\u00010*¢\u0006\u0004\b1\u0010-J\u001b\u00102\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0\u000e\u0018\u00010*¢\u0006\u0004\b2\u0010-J\u001b\u00103\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0\u000e\u0018\u00010*¢\u0006\u0004\b3\u0010-J\u001b\u00104\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0\u000e\u0018\u00010*¢\u0006\u0004\b4\u0010-J\u001b\u00105\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0\u000e\u0018\u00010*¢\u0006\u0004\b5\u0010-J\u001b\u00106\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0\u000e\u0018\u00010*¢\u0006\u0004\b6\u0010-J\u001b\u00107\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0\u000e\u0018\u00010*¢\u0006\u0004\b7\u0010-J\u001b\u00108\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0\u000e\u0018\u00010*¢\u0006\u0004\b8\u0010-J\u001b\u00109\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0\u000e\u0018\u00010*¢\u0006\u0004\b9\u0010-J\u001b\u0010\r\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0\u000e\u0018\u00010*¢\u0006\u0004\b\r\u0010-J>\u0010>\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042#\u0010=\u001a\u001f\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b:\u0012\b\b;\u0012\u0004\b\b(<\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0018¢\u0006\u0004\b>\u0010?J\u001d\u0010A\u001a\b\u0012\u0004\u0012\u00020@0\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\bA\u0010&J\u001d\u0010E\u001a\n\u0012\u0004\u0012\u00020D\u0018\u00010\u000e2\u0006\u0010C\u001a\u00020B¢\u0006\u0004\bE\u0010FJ\u0019\u0010H\u001a\u0004\u0018\u00010G2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\bH\u0010IJ\u0017\u0010K\u001a\u0004\u0018\u00010G2\u0006\u0010\u0005\u001a\u00020J¢\u0006\u0004\bK\u0010LJ!\u0010O\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$0N2\u0006\u0010M\u001a\u00020J¢\u0006\u0004\bO\u0010PJ\u0018\u0010S\u001a\u00020R2\u0006\u0010Q\u001a\u00020$H\u0086@¢\u0006\u0004\bS\u0010TJ-\u0010[\u001a\u00020\u001a2\u0006\u0010V\u001a\u00020U2\u0006\u0010X\u001a\u00020W2\u0006\u0010Y\u001a\u00020\u00042\u0006\u0010Z\u001a\u00020$¢\u0006\u0004\b[\u0010\\J#\u0010`\u001a\b\u0012\u0004\u0012\u00020_0^2\u0006\u0010V\u001a\u00020U2\u0006\u0010]\u001a\u00020\u0004¢\u0006\u0004\b`\u0010aJ5\u0010e\u001a\u00020\u001a2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010b\u001a\u00020$2\f\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00040c¢\u0006\u0004\be\u0010fJ\r\u0010g\u001a\u00020\u001a¢\u0006\u0004\bg\u0010\u0003J\u0015\u0010h\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u0011¢\u0006\u0004\bh\u0010iR\u0014\u0010m\u001a\u00020j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u0014\u0010q\u001a\u00020n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010pR#\u0010w\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020r0\u000e0\u00148\u0006¢\u0006\f\n\u0004\bs\u0010t\u001a\u0004\bu\u0010vR#\u0010z\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020r0\u000e0\u00148\u0006¢\u0006\f\n\u0004\bx\u0010t\u001a\u0004\by\u0010vR#\u0010}\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0\u000e0\u00148\u0006¢\u0006\f\n\u0004\b{\u0010t\u001a\u0004\b|\u0010vR$\u0010\u0080\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020r0\u000e0\u00148\u0006¢\u0006\f\n\u0004\b~\u0010t\u001a\u0004\b\u007f\u0010vR+\u0010\u0087\u0001\u001a\u0004\u0018\u00010G8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0006\b\u0085\u0001\u0010\u0086\u0001R#\u0010\u008d\u0001\u001a\t\u0012\u0005\u0012\u00030\u0088\u00010^8\u0006¢\u0006\u0010\n\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001R\"\u0010\u0090\u0001\u001a\b\u0012\u0004\u0012\u00020\u00110^8\u0006¢\u0006\u0010\n\u0006\b\u008e\u0001\u0010\u008a\u0001\u001a\u0006\b\u008f\u0001\u0010\u008c\u0001R \u0010\u0093\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060\u00148\u0006¢\u0006\u000e\n\u0005\b\u0091\u0001\u0010t\u001a\u0005\b\u0092\u0001\u0010vR#\u0010\u0097\u0001\u001a\t\u0012\u0005\u0012\u00030\u0094\u00010^8\u0006¢\u0006\u0010\n\u0006\b\u0095\u0001\u0010\u008a\u0001\u001a\u0006\b\u0096\u0001\u0010\u008c\u0001R\u001e\u0010\u009b\u0001\u001a\t\u0012\u0005\u0012\u00030\u0098\u00010\u000e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R/\u0010\u009e\u0001\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0\u000e0^0N8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001¨\u0006¢\u0001"}, d2 = {"Lcom/heytap/sports/record/details/vm/SportChartDataViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "", "data", "", "totalDis", "Ljava/util/ArrayList;", "Lcom/github/mikephil/charting/data/Entry;", "Lkotlin/collections/ArrayList;", "s0", "(Ljava/lang/String;F)Ljava/util/ArrayList;", ExifInterface.GPS_DIRECTION_TRUE, "", "Lcom/oplus/aiunit/vision/q5k;", "sourceList", "", "sportStartTime", "listType", "Landroidx/compose/runtime/MutableState;", "dataState", "Lkotlin/Function4;", "buildData", "Lkotlin/Function1;", "resetValue", "", "q0", "(Ljava/util/List;JLjava/lang/String;Landroidx/compose/runtime/MutableState;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function1;)V", "Lcom/heytap/sports/record/details/adapter/ChartUiKey;", "chartUiKeys", "startTime", ExifInterface.LONGITUDE_EAST, "(Ljava/lang/String;Ljava/util/List;J)V", "C", "(Ljava/lang/String;J)V", "", "h0", "(Ljava/lang/String;)Ljava/util/List;", "R", "totalDistance", "N", "Landroidx/lifecycle/LiveData;", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "Q", "()Landroidx/lifecycle/LiveData;", UserInfo.SEX_FEMALE, "e0", "S", "U", "f0", "M", ExifInterface.LONGITUDE_WEST, "b0", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Z", "j0", "g0", "Lkotlin/ParameterName;", "name", "value", "translate", "a0", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Float;", "Lcom/oplus/aiunit/vision/mv7;", UserInfo.SEX_OTHER, "Lcom/heytap/databaseengine/model/TrackMetaData;", "metaData", "Lcom/heytap/databaseengine/model/FiveKmPlan;", "P", "(Lcom/heytap/databaseengine/model/TrackMetaData;)Ljava/util/List;", "Lcom/heytap/databaseengine/model/RunExtra;", "Y", "(Ljava/lang/String;)Lcom/heytap/databaseengine/model/RunExtra;", "Lcom/heytap/databaseengine/model/OneTimeSport;", "X", "(Lcom/heytap/databaseengine/model/OneTimeSport;)Lcom/heytap/databaseengine/model/RunExtra;", "oneTimeSport", "", "i0", "(Lcom/heytap/databaseengine/model/OneTimeSport;)Ljava/util/Map;", "type", "Lcom/heytap/health/base/resource/ResourceBean;", "o0", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "context", "Landroid/widget/ImageView;", "iv", "path", "defaultImage", "n0", "(Landroid/content/Context;Landroid/widget/ImageView;Ljava/lang/String;I)V", Constants.KEY_WEB_URL, "Landroidx/lifecycle/MutableLiveData;", "Landroid/graphics/Bitmap;", "m0", "(Landroid/content/Context;Ljava/lang/String;)Landroidx/lifecycle/MutableLiveData;", "validAvgPace", "", "listTypeArr", "p0", "(Ljava/lang/String;JILjava/util/List;)V", "H", "L", "(J)V", "Lkotlinx/coroutines/CoroutineScope;", "j", "Lkotlinx/coroutines/CoroutineScope;", "mScope", "Lcom/heytap/sports/record/details/model/SportChartDataRepository;", "k", "Lcom/heytap/sports/record/details/model/SportChartDataRepository;", "repository", "Lcom/heytap/health/core/widget/charts/data/HealthCandleEntry;", CmcdData.STREAM_TYPE_LIVE, "Landroidx/compose/runtime/MutableState;", "k0", "()Landroidx/compose/runtime/MutableState;", "verticalAmplitudeDataState", CmcdData.OBJECT_TYPE_MANIFEST, "l0", "verticalStrideRatioDataState", "n", "c0", "stanceBalanceDataState", "o", "d0", "stanceTimeDataState", TtmlNode.TAG_P, "Lcom/heytap/databaseengine/model/RunExtra;", "getRunExtra", "()Lcom/heytap/databaseengine/model/RunExtra;", "setRunExtra", "(Lcom/heytap/databaseengine/model/RunExtra;)V", "runExtra", "Lcom/heytap/databaseengine/model/TrackMetadataStat;", "q", "Landroidx/lifecycle/MutableLiveData;", "I", "()Landroidx/lifecycle/MutableLiveData;", "bestPaceRecords", "r", "K", "curMonthAvgPace", CmcdData.STREAMING_FORMAT_SS, "G", "avgRunningSpeed", "Lcom/oplus/aiunit/vision/mv;", "t", "D", "advancedPaceLiveData", "Lcom/heytap/sports/record/details/vm/SportChartDataViewModel$b;", "u", "Ljava/util/List;", "dilutionLineParams", "v", "Ljava/util/Map;", "dilutionLineLiveDataMap", "w", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportChartDataViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportChartDataViewModel.kt\ncom/heytap/sports/record/details/vm/SportChartDataViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,698:1\n1193#2,2:699\n1267#2,4:701\n1869#2,2:705\n774#2:708\n865#2,2:709\n1999#2,14:711\n1869#2,2:725\n1869#2,2:727\n1869#2,2:729\n1#3:707\n*S KotlinDebug\n*F\n+ 1 SportChartDataViewModel.kt\ncom/heytap/sports/record/details/vm/SportChartDataViewModel\n*L\n140#1:699,2\n140#1:701,4\n277#1:705,2\n359#1:708\n359#1:709,2\n360#1:711,14\n477#1:725,2\n634#1:727,2\n660#1:729,2\n*E\n"})
/* loaded from: classes7.dex */
public final class SportChartDataViewModel extends BaseViewModel {
    public static final int x = 8;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public RunExtra runExtra;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final List<DilutionParam> dilutionLineParams;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final Map<String, MutableLiveData<List<TimeStampedData>>> dilutionLineLiveDataMap;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope mScope = CoroutineScopeKt.CoroutineScope(fw8.a.b("SportChartVM"));

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final SportChartDataRepository repository = new SportChartDataRepository();

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final MutableState<List<HealthCandleEntry>> verticalAmplitudeDataState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final MutableState<List<HealthCandleEntry>> verticalStrideRatioDataState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final MutableState<List<TimeStampedData>> stanceBalanceDataState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final MutableState<List<HealthCandleEntry>> stanceTimeDataState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<TrackMetadataStat> bestPaceRecords = new MutableLiveData<>();

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Long> curMonthAvgPace = new MutableLiveData<>();

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Float> avgRunningSpeed = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(0.0f), null, 2, null);

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<AdvancedPaceData> advancedPaceLiveData = new MutableLiveData<>();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T> implements a04 {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(TrackMetadataStat value) {
            Intrinsics.checkNotNullParameter(value, "value");
            SportChartDataViewModel.this.I().postValue(value);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d<T> implements a04 {
        public d() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(MetadataUnit metadataUnit) {
            Intrinsics.checkNotNullParameter(metadataUnit, "metadataUnit");
            SportChartDataViewModel.this.K().postValue(Long.valueOf((long) metadataUnit.getValue()));
        }
    }

    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J9\u0010\u000b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"com/heytap/sports/record/details/vm/SportChartDataViewModel$e", "Lcom/oplus/aiunit/vision/syg;", "Landroid/graphics/drawable/Drawable;", "Lcom/bumptech/glide/load/engine/GlideException;", "e", "", "model", "Lcom/oplus/aiunit/vision/ikm;", TypedValues.AttributesType.S_TARGET, "", "isFirstResource", "b", "(Lcom/bumptech/glide/load/engine/GlideException;Ljava/lang/Object;Lcom/oplus/aiunit/vision/ikm;Z)Z", "resource", "Lcom/bumptech/glide/load/DataSource;", "dataSource", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/drawable/Drawable;Ljava/lang/Object;Lcom/oplus/aiunit/vision/ikm;Lcom/bumptech/glide/load/DataSource;Z)Z", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e implements syg<Drawable> {
        public final /* synthetic */ MutableLiveData<Bitmap> i;

        public e(MutableLiveData<Bitmap> mutableLiveData) {
            this.i = mutableLiveData;
        }

        @Override // com.oplus.aiunit.vision.syg
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean e(Drawable resource, Object model, ikm<Drawable> target, DataSource dataSource, boolean isFirstResource) {
            Intrinsics.checkNotNullParameter(resource, "resource");
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(dataSource, "dataSource");
            this.i.postValue(DrawableKt.toBitmap$default(resource, 0, 0, null, 7, null));
            return true;
        }

        @Override // com.oplus.aiunit.vision.syg
        public boolean b(GlideException e, Object model, ikm<Drawable> target, boolean isFirstResource) {
            Intrinsics.checkNotNullParameter(target, "target");
            return true;
        }
    }

    public SportChartDataViewModel() {
        int i = 12;
        DefaultConstructorMarker defaultConstructorMarker = null;
        boolean z = false;
        Function1 function1 = null;
        List<DilutionParam> listListOf = CollectionsKt.listOf((Object[]) new DilutionParam[]{new DilutionParam(ChartUiKey.DILUTION_HEART_RATE.getKey(), RecordCombinedLineChart.KEY_HEART_RATE, false, null, 8, null), new DilutionParam(ChartUiKey.DILUTION_FREQUENCY.getKey(), RecordCombinedLineChart.KEY_STEP_CADENCE, false, null, 12, null), new DilutionParam(ChartUiKey.DILUTION_PACE.getKey(), RecordCombinedLineChart.KEY_PACE, false, new Function1() { // from class: com.oplus.aiunit.vision.l5k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Float.valueOf(SportChartDataViewModel.y(((Float) obj).floatValue()));
            }
        }), new DilutionParam(ChartUiKey.DILUTION_ELEVATION.getKey(), "elevation", z, function1, i, defaultConstructorMarker), new DilutionParam(ChartUiKey.DILUTION_STAMINA.getKey(), "stamina", z, function1, i, defaultConstructorMarker), new DilutionParam(ChartUiKey.DILUTION_STRIDE.getKey(), RecordCombinedLineChart.KEY_STRIDE, z, function1, 8, defaultConstructorMarker), new DilutionParam(ChartUiKey.DILUTION_RUNNINGPOWER.getKey(), "runningPower", false, null, 8, null), new DilutionParam(ChartUiKey.DILUTION_ROWINGFREQ.getKey(), "rowingFreq", false, null, 12, null), new DilutionParam(ChartUiKey.DILUTION_ELLIPTICALFREQ.getKey(), "ellipticalFreq", false, null, 12, null), new DilutionParam(ChartUiKey.DILUTION_KM_SPEED.getKey(), RecordCombinedLineChart.KEY_PACE, false, new Function1() { // from class: com.oplus.aiunit.vision.m5k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Float.valueOf(SportChartDataViewModel.z(((Float) obj).floatValue()));
            }
        }, 4, null), new DilutionParam(ChartUiKey.DILUTION_COUNT_SPEED.getKey(), RecordCombinedLineChart.KEY_PACE, false, null, 12, null), new DilutionParam(ChartUiKey.DILUTION_CLIMB_SPEED.getKey(), "climbSpeed", false, null, 12, null), new DilutionParam(ChartUiKey.DILUTION_STROKE_SPEED.getKey(), "strokeFreq", false, null, 12, null), new DilutionParam(ChartUiKey.DILUTION_SWIM_PACE.getKey(), "pace2", false, new Function1() { // from class: com.oplus.aiunit.vision.n5k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Float.valueOf(SportChartDataViewModel.A(((Float) obj).floatValue()));
            }
        }), new DilutionParam(ChartUiKey.DILUTION_TREADMILL_SLOPE.getKey(), "treadmillSlope", true, new Function1() { // from class: com.oplus.aiunit.vision.o5k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Float.valueOf(SportChartDataViewModel.B(((Float) obj).floatValue()));
            }
        })});
        this.dilutionLineParams = listListOf;
        List<DilutionParam> list = listListOf;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Pair pair = TuplesKt.to(((DilutionParam) it.next()).getUiKey(), new MutableLiveData());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        this.dilutionLineLiveDataMap = linkedHashMap;
    }

    public static final float A(float f) {
        return f * (-1);
    }

    public static final float B(float f) {
        return f / 10.0f;
    }

    public static final CharSequence r0(SportChartOriginData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getTimestamp() + ":" + it.getData();
    }

    public static final float y(float f) {
        return f * (-1);
    }

    public static final float z(float f) {
        if (f == 0.0f) {
            return 0.0f;
        }
        return 3600.0f / f;
    }

    public final void C(@Nullable String data, long startTime) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), fw8.a.b("SportChartVM"), null, new SportChartDataViewModel$getAdvancedPaceData$1(this, data, startTime, null), 2, null);
    }

    @NotNull
    public final MutableLiveData<AdvancedPaceData> D() {
        return this.advancedPaceLiveData;
    }

    public final void E(@Nullable String data, @NotNull List<? extends ChartUiKey> chartUiKeys, long startTime) {
        Intrinsics.checkNotNullParameter(chartUiKeys, "chartUiKeys");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), fw8.a.b("SportChartVM"), null, new SportChartDataViewModel$getAllChartDilutionData$1(chartUiKeys, this, data, startTime, null), 2, null);
    }

    @Nullable
    public final LiveData<List<TimeStampedData>> F() {
        return this.dilutionLineLiveDataMap.get(ChartUiKey.DILUTION_ELEVATION.getKey());
    }

    @NotNull
    public final MutableState<Float> G() {
        return this.avgRunningSpeed;
    }

    public final void H() {
        n(this.repository.a().m(seh.c()).d(new c()));
    }

    @NotNull
    public final MutableLiveData<TrackMetadataStat> I() {
        return this.bestPaceRecords;
    }

    @NotNull
    public final MutableLiveData<Long> K() {
        return this.curMonthAvgPace;
    }

    public final void L(long startTime) {
        n(this.repository.b(startTime).m(seh.c()).d(new d()));
    }

    @Nullable
    public final LiveData<List<TimeStampedData>> M() {
        return this.dilutionLineLiveDataMap.get(ChartUiKey.DILUTION_ELLIPTICALFREQ.getKey());
    }

    @NotNull
    public final ArrayList<Entry> N(@Nullable String data, float totalDistance) {
        ArrayList<Entry> arrayListS0;
        return (data == null || (arrayListS0 = s0(data, totalDistance)) == null) ? new ArrayList<>() : arrayListS0;
    }

    @NotNull
    public final List<FiveKmCalData> O(@Nullable String data) throws NumberFormatException {
        String str;
        if (data == null) {
            data = "";
        }
        Map map = (Map) nk8.b(data, new TypeToken<Map<String, ? extends String>>() { // from class: com.heytap.sports.record.details.vm.SportChartDataViewModel$getFiveKmCalData$dataMap$1
        }.getType());
        ArrayList arrayList = new ArrayList();
        if (map == null) {
            return new ArrayList();
        }
        String str2 = (String) map.get("distance");
        String str3 = (String) map.get(RecordCombinedLineChart.KEY_PACE);
        String str4 = (String) map.get("state");
        if (str2 == null || str2.length() <= 5 || str3 == null || str3.length() <= 5) {
            return new ArrayList();
        }
        List listSplit$default = StringsKt.split$default((CharSequence) str2, new String[]{Consistents.CONTACT_DOS}, false, 0, 6, (Object) null);
        List listSplit$default2 = StringsKt.split$default((CharSequence) str3, new String[]{Consistents.CONTACT_DOS}, false, 0, 6, (Object) null);
        List listSplit$default3 = str4 != null ? StringsKt.split$default((CharSequence) str4, new String[]{Consistents.CONTACT_DOS}, false, 0, 6, (Object) null) : null;
        IntProgression intProgressionStep = RangesKt.step(RangesKt.until(3, listSplit$default.size() - 1), 2);
        int first = intProgressionStep.getFirst();
        int last = intProgressionStep.getLast();
        int step = intProgressionStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (true) {
                int i = first + 1;
                int i2 = Integer.parseInt((String) listSplit$default.get(i));
                int i3 = Integer.parseInt((String) listSplit$default2.get(i));
                if (listSplit$default3 == null || (str = (String) listSplit$default3.get(i)) == null) {
                    str = "0";
                }
                arrayList.add(new FiveKmCalData(i2, Math.max(Math.min(i3, 3000), 120), Integer.parseInt(str)));
                if (first == last) {
                    break;
                }
                first += step;
            }
        }
        return arrayList;
    }

    @Nullable
    public final List<FiveKmPlan> P(@NotNull TrackMetaData metaData) {
        Intrinsics.checkNotNullParameter(metaData, "metaData");
        RunExtra runExtraY = Y(metaData.getRunExtra());
        if (runExtraY != null) {
            return runExtraY.getFiveKmPlans();
        }
        return null;
    }

    @Nullable
    public final LiveData<List<TimeStampedData>> Q() {
        return this.dilutionLineLiveDataMap.get(ChartUiKey.DILUTION_HEART_RATE.getKey());
    }

    @NotNull
    public final List<SportChartOriginData> R(@Nullable String data) {
        return SportChartDataUtils.r(SportChartDataUtils.a, data, "recoveryHeartRate", null, 4, null);
    }

    @Nullable
    public final LiveData<List<TimeStampedData>> S() {
        return this.dilutionLineLiveDataMap.get(ChartUiKey.DILUTION_KM_SPEED.getKey());
    }

    @Nullable
    public final LiveData<List<TimeStampedData>> T() {
        return this.dilutionLineLiveDataMap.get(ChartUiKey.DILUTION_SWIM_PACE.getKey());
    }

    @Nullable
    public final LiveData<List<TimeStampedData>> U() {
        return this.dilutionLineLiveDataMap.get(ChartUiKey.DILUTION_PACE.getKey());
    }

    @Nullable
    public final LiveData<List<TimeStampedData>> V() {
        return this.dilutionLineLiveDataMap.get(ChartUiKey.DILUTION_COUNT_SPEED.getKey());
    }

    @Nullable
    public final LiveData<List<TimeStampedData>> W() {
        return this.dilutionLineLiveDataMap.get(ChartUiKey.DILUTION_ROWINGFREQ.getKey());
    }

    @Nullable
    public final RunExtra X(@NotNull OneTimeSport data) {
        Intrinsics.checkNotNullParameter(data, "data");
        RunExtra runExtra = this.runExtra;
        if (runExtra != null) {
            return runExtra;
        }
        RunExtra runExtraY = Y(new JSONObject(data.getMetaData()).optString("runExtra"));
        this.runExtra = runExtraY;
        return runExtraY;
    }

    @Nullable
    public final RunExtra Y(@Nullable String data) {
        if (data == null) {
            data = "";
        }
        return (RunExtra) nk8.a(data, RunExtra.class);
    }

    @Nullable
    public final LiveData<List<TimeStampedData>> Z() {
        return this.dilutionLineLiveDataMap.get(ChartUiKey.DILUTION_RUNNINGPOWER.getKey());
    }

    @Nullable
    public final Float a0(@Nullable String data, @Nullable Function1<? super Float, Float> translate) {
        Object next;
        List<SportChartOriginData> listT = SportChartDataUtils.a.t(data, RecordCombinedLineChart.KEY_PACE);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listT) {
            SportChartOriginData sportChartOriginData = (SportChartOriginData) obj;
            if (sportChartOriginData.getData() != 0.0f && sportChartOriginData.getState() == 0) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                float data2 = ((SportChartOriginData) next).getData();
                if (translate != null) {
                    data2 = translate.invoke(Float.valueOf(data2)).floatValue();
                }
                do {
                    Object next2 = it.next();
                    float data3 = ((SportChartOriginData) next2).getData();
                    if (translate != null) {
                        data3 = translate.invoke(Float.valueOf(data3)).floatValue();
                    }
                    if (Float.compare(data2, data3) < 0) {
                        next = next2;
                        data2 = data3;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        SportChartOriginData sportChartOriginData2 = (SportChartOriginData) next;
        if (sportChartOriginData2 == null) {
            return null;
        }
        float data4 = sportChartOriginData2.getData();
        if (translate != null) {
            data4 = translate.invoke(Float.valueOf(data4)).floatValue();
        }
        return Float.valueOf(data4);
    }

    @Nullable
    public final LiveData<List<TimeStampedData>> b0() {
        return this.dilutionLineLiveDataMap.get(ChartUiKey.DILUTION_STAMINA.getKey());
    }

    @NotNull
    public final MutableState<List<TimeStampedData>> c0() {
        return this.stanceBalanceDataState;
    }

    @NotNull
    public final MutableState<List<HealthCandleEntry>> d0() {
        return this.stanceTimeDataState;
    }

    @Nullable
    public final LiveData<List<TimeStampedData>> e0() {
        return this.dilutionLineLiveDataMap.get(ChartUiKey.DILUTION_FREQUENCY.getKey());
    }

    @Nullable
    public final LiveData<List<TimeStampedData>> f0() {
        return this.dilutionLineLiveDataMap.get(ChartUiKey.DILUTION_STRIDE.getKey());
    }

    @Nullable
    public final LiveData<List<TimeStampedData>> g0() {
        return this.dilutionLineLiveDataMap.get(ChartUiKey.DILUTION_STROKE_SPEED.getKey());
    }

    @NotNull
    public final List<Integer> h0(@Nullable String data) {
        if (data == null || data.length() == 0) {
            return CollectionsKt.emptyList();
        }
        int[] iArr = new int[20];
        float[] fArr = new float[21];
        for (int i = 0; i < 21; i++) {
            fArr[i] = i * 10 * 10.0f;
        }
        List<SportChartOriginData> listT = SportChartDataUtils.a.t(data, RecordCombinedLineChart.KEY_PACE);
        if (listT.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        for (SportChartOriginData sportChartOriginData : listT) {
            if (sportChartOriginData.getState() != 0) {
                i2++;
            } else if (sportChartOriginData.getData() <= fArr[0]) {
                i3++;
            } else {
                if (sportChartOriginData.getData() > ArraysKt.last(fArr)) {
                    i4++;
                }
                int i5 = 19;
                while (true) {
                    if (-1 >= i5) {
                        break;
                    }
                    if (sportChartOriginData.getData() >= fArr[i5]) {
                        iArr[i5] = iArr[i5] + 1;
                        break;
                    }
                    i5--;
                }
            }
        }
        f2b.c("SportChartDataViewModel", "pauseCount:" + i2 + ",lessThan0Count:" + i3 + ",largeThan200Count:" + i4);
        return ArraysKt.toList(iArr);
    }

    @NotNull
    public final Map<Integer, Integer> i0(@NotNull OneTimeSport oneTimeSport) {
        List<Integer> milePace;
        Intrinsics.checkNotNullParameter(oneTimeSport, "oneTimeSport");
        TrackMetaData trackMetaData = (TrackMetaData) nk8.a(oneTimeSport.getMetaData(), TrackMetaData.class);
        if (trackMetaData == null) {
            return new HashMap();
        }
        String deviceType = oneTimeSport.getDeviceType();
        f2b.c("SportChartDataViewModel", "getKmPaceData version = " + deviceType);
        f2b.c("SportChartDataViewModel", "getKmPaceData metaData = " + trackMetaData);
        if (deviceType == null || deviceType.equals("Phone")) {
            if (fwk.L()) {
                return new ArrayMap();
            }
            if (trackMetaData.getModifiedTotalDistance() != 0) {
                return SportChartDataUtils.a.l(oneTimeSport, trackMetaData);
            }
            Map<Integer, Integer> paceMap = trackMetaData.getPaceMap();
            Intrinsics.checkNotNullExpressionValue(paceMap, "getPaceMap(...)");
            return paceMap;
        }
        RunExtra runExtra = (RunExtra) nk8.a(trackMetaData.getRunExtra(), RunExtra.class);
        if (runExtra == null) {
            return new ArrayMap();
        }
        if (runExtra.getSegmentation() == 1) {
            milePace = runExtra.getTurnsPace();
            List<Integer> list = milePace;
            if (list == null || list.isEmpty()) {
                milePace = runExtra.getKmPace();
            }
        } else {
            milePace = fwk.L() ? runExtra.getMilePace() : runExtra.getKmPace();
        }
        if (milePace == null) {
            return new ArrayMap();
        }
        ArrayMap arrayMap = new ArrayMap();
        int size = milePace.size();
        int iIntValue = 0;
        int iIntValue2 = 0;
        for (int i = 0; i < size; i++) {
            arrayMap.put(Integer.valueOf(i), milePace.get(i));
            iIntValue2 += milePace.get(i).intValue();
        }
        long totalTime = (trackMetaData.getTotalTime() / 1000) - iIntValue2;
        List<Integer> turnsDistance = runExtra.getTurnsDistance();
        if (turnsDistance != null) {
            Iterator<T> it = turnsDistance.iterator();
            while (it.hasNext()) {
                iIntValue += ((Number) it.next()).intValue();
            }
        }
        if (runExtra.getTurnsDistance() != null ? (trackMetaData.getTotalDistance() * 10) - iIntValue >= 100 : trackMetaData.getTotalDistance() % 1000 >= 10) {
            arrayMap.put(Integer.valueOf(arrayMap.getSize()), Integer.valueOf((int) totalTime));
        }
        f2b.c("SportChartDataViewModel", "getTimeMapData metaData = " + arrayMap);
        return arrayMap;
    }

    @Nullable
    public final LiveData<List<TimeStampedData>> j0() {
        return this.dilutionLineLiveDataMap.get(ChartUiKey.DILUTION_TREADMILL_SLOPE.getKey());
    }

    @NotNull
    public final MutableState<List<HealthCandleEntry>> k0() {
        return this.verticalAmplitudeDataState;
    }

    @NotNull
    public final MutableState<List<HealthCandleEntry>> l0() {
        return this.verticalStrideRatioDataState;
    }

    @NotNull
    public final MutableLiveData<Bitmap> m0(@NotNull Context context, @NotNull String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        MutableLiveData<Bitmap> mutableLiveData = new MutableLiveData<>();
        m3a.b(context, url, 3000, new e(mutableLiveData));
        return mutableLiveData;
    }

    public final void n0(@NotNull Context context, @NotNull ImageView iv, @NotNull String path, int defaultImage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(iv, "iv");
        Intrinsics.checkNotNullParameter(path, "path");
        xyg xygVarC = new xyg().f(ta6.a).d0(defaultImage).j(defaultImage).c();
        Intrinsics.checkNotNullExpressionValue(xygVarC, "centerCrop(...)");
        com.bumptech.glide.a.t(context).x(path).a(xygVarC).Y0(el6.i(200)).I0(iv);
    }

    @Nullable
    public final Object o0(int i, @NotNull Continuation<? super ResourceBean> continuation) {
        return this.repository.d(i, continuation);
    }

    public final void p0(@Nullable String data, long sportStartTime, int validAvgPace, @NotNull List<String> listTypeArr) {
        Intrinsics.checkNotNullParameter(listTypeArr, "listTypeArr");
        if (validAvgPace > 0) {
            this.avgRunningSpeed.setValue(Float.valueOf(validAvgPace));
            f2b.o("SportChartDataViewModel", "calculateEffectiveAvgPace: avgRunningSpeed from watch!");
        }
        BuildersKt__Builders_commonKt.launch$default(this.mScope, null, null, new SportChartDataViewModel$queryRunningPostureList$1(listTypeArr, data, this, sportStartTime, validAvgPace, null), 3, null);
    }

    public final <T> void q0(List<SportChartOriginData> sourceList, long sportStartTime, String listType, MutableState<List<T>> dataState, Function4<? super Long, ? super Float, ? super Float, ? super Float, ? extends T> buildData, Function1<? super Float, Float> resetValue) {
        List<SportChartOriginData> list = sourceList;
        f2b.c("SportChartDataViewModel", "queryRunningPostureList " + listType + ":" + CollectionsKt.joinToString$default(list, null, null, null, 0, null, new Function1() { // from class: com.oplus.aiunit.vision.p5k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportChartDataViewModel.r0((SportChartOriginData) obj);
            }
        }, 31, null));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long timestamp = 0;
        SportChartOriginData sportChartOriginData = null;
        for (SportChartOriginData sportChartOriginData2 : list) {
            if (sportChartOriginData2.getState() == 0) {
                sportChartOriginData2.h(sportChartOriginData2.getTimestamp() - timestamp);
                arrayList2.add(sportChartOriginData2);
            } else if (sportChartOriginData != null) {
                timestamp += sportChartOriginData2.getTimestamp() - sportChartOriginData.getTimestamp();
            }
            sportChartOriginData = sportChartOriginData2;
        }
        if (!arrayList2.isEmpty()) {
            int iCoerceAtLeast = RangesKt.coerceAtLeast(SportChartDataUtils.a.w(arrayList2.size(), 60.0d), 2);
            int size = arrayList2.size() - 1;
            if (iCoerceAtLeast <= 0) {
                throw new IllegalArgumentException("Step must be positive, was: " + iCoerceAtLeast + ".");
            }
            int i = 0;
            int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0, size, iCoerceAtLeast);
            if (progressionLastElement >= 0) {
                int i2 = 0;
                while (true) {
                    int i3 = i2 + iCoerceAtLeast;
                    int i4 = i;
                    float f = -1.0f;
                    float f2 = 0.0f;
                    float f3 = Float.MAX_VALUE;
                    for (SportChartOriginData sportChartOriginData3 : arrayList2.subList(i2, RangesKt.coerceAtMost(i3, arrayList2.size()))) {
                        if (sportChartOriginData3.getData() != 0.0f) {
                            float fFloatValue = resetValue.invoke(Float.valueOf(sportChartOriginData3.getData())).floatValue();
                            f2 += fFloatValue;
                            i4++;
                            if (f3 == Float.MAX_VALUE || fFloatValue < f3) {
                                f3 = fFloatValue;
                            }
                            if (f == -1.0f || fFloatValue > f) {
                                f = fFloatValue;
                            }
                        }
                    }
                    if (i4 != 0) {
                        arrayList.add(buildData.invoke(Long.valueOf(((SportChartOriginData) arrayList2.get(i2)).getTimestamp() - sportStartTime), Float.valueOf(f3), Float.valueOf(f), Float.valueOf(f2 / i4)));
                    }
                    if (i2 == progressionLastElement) {
                        break;
                    }
                    i2 = i3;
                    i = 0;
                }
            }
        }
        BuildersKt__Builders_commonKt.launch$default(this.mScope, fw8.a.c("SportChartVM"), null, new SportChartDataViewModel$queryRunningPostureList$4(dataState, arrayList, null), 2, null);
    }

    public final ArrayList<Entry> s0(String data, float totalDis) throws NumberFormatException {
        if (data == null) {
            data = "";
        }
        Map map = (Map) nk8.b(data, new TypeToken<Map<String, ? extends String>>() { // from class: com.heytap.sports.record.details.vm.SportChartDataViewModel$transDistanceAndPaceData$dataMap$1
        }.getType());
        ArrayList<Entry> arrayList = new ArrayList<>();
        if (map == null) {
            return new ArrayList<>();
        }
        String str = (String) map.get("distance");
        String str2 = (String) map.get(RecordCombinedLineChart.KEY_PACE);
        if (str == null || str.length() <= 5 || str2 == null || str2.length() <= 5) {
            return new ArrayList<>();
        }
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{Consistents.CONTACT_DOS}, false, 0, 6, (Object) null);
        List listSplit$default2 = StringsKt.split$default((CharSequence) str2, new String[]{Consistents.CONTACT_DOS}, false, 0, 6, (Object) null);
        int i = 1;
        IntProgression intProgressionStep = RangesKt.step(RangesKt.until(3, listSplit$default.size() - 1), 2);
        int first = intProgressionStep.getFirst();
        int last = intProgressionStep.getLast();
        int step = intProgressionStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (true) {
                int i2 = first + 1;
                float f = Float.parseFloat((String) listSplit$default.get(i2));
                float f2 = Float.parseFloat((String) listSplit$default2.get(i2));
                if (i > 50) {
                    break;
                }
                if (f2 != 0.0f) {
                    float fMax = Math.max(Math.min(f2, 3000.0f), 120.0f);
                    if (f < totalDis && f / 100 >= i && fMax >= 120.0f) {
                        arrayList.add(new Entry(f / 1000.0f, fMax / 60.0f));
                        i++;
                    }
                }
                if (first == last) {
                    break;
                }
                first += step;
            }
        }
        return arrayList;
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000f\b\u0082\b\u0018\u00002\u00020\u0001BH\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012%\b\u0002\u0010\f\u001a\u001f\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u0017\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR4\u0010\f\u001a\u001f\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001a\u0010\u001f¨\u0006 "}, d2 = {"Lcom/heytap/sports/record/details/vm/SportChartDataViewModel$b;", "", "", "uiKey", "dataKey", "", "useZero", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "value", "format", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "c", "b", "Z", "d", "()Z", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.record.details.vm.SportChartDataViewModel$b, reason: from toString */
    public static final /* data */ class DilutionParam {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String uiKey;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String dataKey;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean useZero;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @Nullable
        public final Function1<Float, Float> format;

        /* JADX WARN: Multi-variable type inference failed */
        public DilutionParam(@NotNull String uiKey, @NotNull String dataKey, boolean z, @Nullable Function1<? super Float, Float> function1) {
            Intrinsics.checkNotNullParameter(uiKey, "uiKey");
            Intrinsics.checkNotNullParameter(dataKey, "dataKey");
            this.uiKey = uiKey;
            this.dataKey = dataKey;
            this.useZero = z;
            this.format = function1;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getDataKey() {
            return this.dataKey;
        }

        @Nullable
        public final Function1<Float, Float> b() {
            return this.format;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getUiKey() {
            return this.uiKey;
        }

        /* renamed from: d, reason: from getter */
        public final boolean getUseZero() {
            return this.useZero;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DilutionParam)) {
                return false;
            }
            DilutionParam dilutionParam = (DilutionParam) other;
            return Intrinsics.areEqual(this.uiKey, dilutionParam.uiKey) && Intrinsics.areEqual(this.dataKey, dilutionParam.dataKey) && this.useZero == dilutionParam.useZero && Intrinsics.areEqual(this.format, dilutionParam.format);
        }

        public int hashCode() {
            int iHashCode = ((((this.uiKey.hashCode() * 31) + this.dataKey.hashCode()) * 31) + Boolean.hashCode(this.useZero)) * 31;
            Function1<Float, Float> function1 = this.format;
            return iHashCode + (function1 == null ? 0 : function1.hashCode());
        }

        @NotNull
        public String toString() {
            return "DilutionParam(uiKey=" + this.uiKey + ", dataKey=" + this.dataKey + ", useZero=" + this.useZero + ", format=" + this.format + ")";
        }

        public /* synthetic */ DilutionParam(String str, String str2, boolean z, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? true : z, (i & 8) != 0 ? null : function1);
        }
    }
}
