package com.heytap.health.menstrual_period.viewmodel;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.menstrual.data.DateType;
import com.heytap.health.menstrual.data.PeriodCloseStatus;
import com.heytap.health.menstrual.inter.MenstrualService;
import com.heytap.health.menstrual_period.R$color;
import com.heytap.health.menstrual_period.R$string;
import com.heytap.health.menstrual_period.datahandler.CycleDataHandler;
import com.heytap.health.menstrual_period.device.CycleDeviceApi;
import com.heytap.health.menstrual_period.viewmodel.CycleViewModel;
import com.oplus.aiunit.vision.Cycle;
import com.oplus.aiunit.vision.Period;
import com.oplus.aiunit.vision.bk4;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.jln;
import com.oplus.aiunit.vision.r0c;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.xdn;
import com.oplus.aiunit.vision.y45;
import com.oplus.aiunit.vision.z45;
import com.oplus.aiunit.vision.zzd;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u009e\u00012\u00020\u0001:\u0006\u009f\u0001 \u0001¡\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J!\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J/\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002¢\u0006\u0004\b\u001b\u0010\u0019J/\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002¢\u0006\u0004\b\u001c\u0010\u0019J\u0017\u0010\u001f\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010#\u001a\u00020\"2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\b0\u0015H\u0002¢\u0006\u0004\b#\u0010$J\u001d\u0010%\u001a\u00020\"2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\b0\u0015H\u0002¢\u0006\u0004\b%\u0010$J\r\u0010&\u001a\u00020\u0012¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0004¢\u0006\u0004\b(\u0010\u0003J\r\u0010)\u001a\u00020\u0004¢\u0006\u0004\b)\u0010\u0003J'\u0010*\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0015¢\u0006\u0004\b*\u0010+J%\u0010.\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u0012¢\u0006\u0004\b.\u0010/J\u0015\u00100\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b0\u00101J\u0015\u00102\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\u0006¢\u0006\u0004\b4\u00105J\u0013\u00108\u001a\b\u0012\u0004\u0012\u00020706¢\u0006\u0004\b8\u00109J\r\u0010;\u001a\u00020:¢\u0006\u0004\b;\u0010<J\u0015\u0010=\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b=\u00103J\r\u0010>\u001a\u00020\u0004¢\u0006\u0004\b>\u0010\u0003J\r\u0010?\u001a\u00020\u0004¢\u0006\u0004\b?\u0010\u0003J\u000f\u0010@\u001a\u00020\u0004H\u0014¢\u0006\u0004\b@\u0010\u0003R\u0014\u0010D\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u001b\u0010J\u001a\u00020E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u001b\u0010O\u001a\u00020K8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010G\u001a\u0004\bM\u0010NR'\u0010R\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0015068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bP\u0010G\u001a\u0004\bQ\u00109R!\u0010W\u001a\b\u0012\u0004\u0012\u00020\"0S8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bT\u0010G\u001a\u0004\bU\u0010VR!\u0010Z\u001a\b\u0012\u0004\u0012\u00020\"068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bX\u0010G\u001a\u0004\bY\u00109R!\u0010]\u001a\b\u0012\u0004\u0012\u00020\"068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b[\u0010G\u001a\u0004\b\\\u00109R#\u0010a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0015068\u0006¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b`\u00109R!\u0010d\u001a\b\u0012\u0004\u0012\u00020\b0S8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bb\u0010G\u001a\u0004\bc\u0010VR\u001d\u0010k\u001a\b\u0012\u0004\u0012\u00020f0e8\u0006¢\u0006\f\n\u0004\bg\u0010h\u001a\u0004\bi\u0010jR\u001d\u0010n\u001a\b\u0012\u0004\u0012\u00020f0e8\u0006¢\u0006\f\n\u0004\bl\u0010h\u001a\u0004\bm\u0010jR\u001d\u0010q\u001a\b\u0012\u0004\u0012\u00020f0e8\u0006¢\u0006\f\n\u0004\bo\u0010h\u001a\u0004\bp\u0010jR\u001d\u0010t\u001a\b\u0012\u0004\u0012\u00020f0e8\u0006¢\u0006\f\n\u0004\br\u0010h\u001a\u0004\bs\u0010jR\u001d\u0010w\u001a\b\u0012\u0004\u0012\u00020f0e8\u0006¢\u0006\f\n\u0004\bu\u0010h\u001a\u0004\bv\u0010jR\u001d\u0010z\u001a\b\u0012\u0004\u0012\u00020\"0e8\u0006¢\u0006\f\n\u0004\bx\u0010h\u001a\u0004\by\u0010jR\u001d\u0010}\u001a\b\u0012\u0004\u0012\u00020\"0e8\u0006¢\u0006\f\n\u0004\b{\u0010h\u001a\u0004\b|\u0010jR\u001e\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020f0e8\u0006¢\u0006\f\n\u0004\b~\u0010h\u001a\u0004\b\u007f\u0010jR \u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120e8\u0006¢\u0006\u000e\n\u0005\b\u0081\u0001\u0010h\u001a\u0005\b\u0082\u0001\u0010jR\u001b\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001c\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0087\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R \u0010\u008f\u0001\u001a\u00030\u008b\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u008c\u0001\u0010G\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001R$\u0010\u0092\u0001\u001a\b\u0012\u0004\u0012\u000207068BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0090\u0001\u0010G\u001a\u0005\b\u0091\u0001\u00109R\u0018\u0010\u0096\u0001\u001a\u00030\u0093\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R \u0010\u009b\u0001\u001a\u00030\u0097\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0098\u0001\u0010G\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001R\u0018\u0010\u009d\u0001\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009c\u0001\u0010M¨\u0006¢\u0001"}, d2 = {"Lcom/heytap/health/menstrual_period/viewmodel/CycleViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "", "L0", "Ljava/time/LocalDate;", "date", "Lcom/oplus/aiunit/vision/xh4;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(Ljava/time/LocalDate;)Lcom/oplus/aiunit/vision/xh4;", "startDate", "Lcom/oplus/aiunit/vision/rbe;", "S", "(Ljava/time/LocalDate;)Lcom/oplus/aiunit/vision/rbe;", "u0", "O0", "cycle", "", "A0", "(Ljava/time/LocalDate;Lcom/oplus/aiunit/vision/xh4;)Z", "", "Lcom/heytap/health/menstrual/data/DateType;", "dateType", "z0", "(Ljava/time/LocalDate;Lcom/oplus/aiunit/vision/xh4;Ljava/util/List;)Z", "w0", "y0", "x0", "", "value", "m0", "(F)F", "cycleList", "", "K", "(Ljava/util/List;)I", "L", "t0", "()Z", "C0", "G0", ExifInterface.LONGITUDE_WEST, "(Ljava/time/LocalDate;Ljava/util/List;)Lcom/oplus/aiunit/vision/xh4;", "endDate", "isPeriod", "B0", "(Ljava/time/LocalDate;Ljava/time/LocalDate;Z)V", "v0", "(Ljava/time/LocalDate;)Z", "M0", "(Ljava/time/LocalDate;)V", "U", "()Ljava/time/LocalDate;", "Landroidx/lifecycle/MutableLiveData;", "Lcom/heytap/health/menstrual_period/viewmodel/CycleViewModel$b;", "Y", "()Landroidx/lifecycle/MutableLiveData;", "Lcom/heytap/health/menstrual_period/viewmodel/CycleViewModel$c;", "e0", "()Lcom/heytap/health/menstrual_period/viewmodel/CycleViewModel$c;", "I0", "P0", "J0", "onCleared", "Lcom/heytap/health/menstrual_period/viewmodel/CycleRepository;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/menstrual_period/viewmodel/CycleRepository;", "repository", "Lcom/heytap/health/menstrual_period/viewmodel/SymptomRepository;", "j", "Lkotlin/Lazy;", "o0", "()Lcom/heytap/health/menstrual_period/viewmodel/SymptomRepository;", "symptomRepository", "Lcom/heytap/health/menstrual_period/datahandler/CycleDataHandler;", "k", "Z", "()Lcom/heytap/health/menstrual_period/datahandler/CycleDataHandler;", "cycleDataHandler", CmcdData.STREAM_TYPE_LIVE, "a0", "cycleDataLiveData", "Landroidx/lifecycle/MediatorLiveData;", CmcdData.OBJECT_TYPE_MANIFEST, "f0", "()Landroidx/lifecycle/MediatorLiveData;", "dataChangeLiveData", "n", "q0", "vpPosLiveData", "o", "p0", "vpCyclePosLiveData", TtmlNode.TAG_P, "Landroidx/lifecycle/MutableLiveData;", "h0", "historyCycles", "q", "g0", "dateRelativeCycleLiveData", "Landroidx/compose/runtime/MutableState;", "", "r", "Landroidx/compose/runtime/MutableState;", "b0", "()Landroidx/compose/runtime/MutableState;", "cycleDescriptionState", CmcdData.STREAMING_FORMAT_SS, "d0", "cycleSportDescriptionState", "t", "l0", "lifeSuggestionsTitleState", "u", "k0", "lifeSuggestionsTagTextState", "v", ExifInterface.GPS_DIRECTION_TRUE, "aiButtonTextState", "w", "i0", "lifeSuggestionsTagBgColorState", "x", "j0", "lifeSuggestionsTagTextColorState", "y", "r0", "wristState", "z", "s0", "wristTemperatureTipShow", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Ljava/time/LocalDate;", "latestWristQueryDate", "Lkotlinx/coroutines/Job;", "B", "Lkotlinx/coroutines/Job;", "queryWristJob", "Lcom/heytap/health/menstrual/inter/MenstrualService;", "C", "n0", "()Lcom/heytap/health/menstrual/inter/MenstrualService;", NotificationCompat.CATEGORY_SERVICE, "D", "X", "cycleCurDate", "Lkotlinx/coroutines/CoroutineExceptionHandler;", ExifInterface.LONGITUDE_EAST, "Lkotlinx/coroutines/CoroutineExceptionHandler;", "exceptionHandler", "Lcom/heytap/health/menstrual_period/device/CycleDeviceApi;", UserInfo.SEX_FEMALE, "c0", "()Lcom/heytap/health/menstrual_period/device/CycleDeviceApi;", "cycleDeviceApi", "G", "isDataPrefetched", "H", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "c", "b", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCycleViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CycleViewModel.kt\ncom/heytap/health/menstrual_period/viewmodel/CycleViewModel\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,644:1\n46#2,4:645\n774#3:649\n865#3,2:650\n1563#3:652\n1634#3,3:653\n295#3,2:656\n1563#3:658\n1634#3,3:659\n774#3:662\n865#3,2:663\n1761#3,3:665\n1563#3:668\n1634#3,3:669\n295#3,2:672\n295#3,2:674\n295#3,2:676\n1999#3,14:678\n1056#3:692\n295#3,2:693\n295#3,2:695\n774#3:697\n865#3,2:698\n774#3:701\n865#3,2:702\n774#3:704\n865#3,2:705\n1#4:700\n*S KotlinDebug\n*F\n+ 1 CycleViewModel.kt\ncom/heytap/health/menstrual_period/viewmodel/CycleViewModel\n*L\n99#1:645,4\n181#1:649\n181#1:650,2\n232#1:652\n232#1:653,3\n233#1:656,2\n238#1:658\n238#1:659,3\n238#1:662\n238#1:663,2\n241#1:665,3\n245#1:668\n245#1:669,3\n245#1:672,2\n377#1:674,2\n398#1:676,2\n424#1:678,14\n425#1:692\n468#1:693,2\n497#1:695,2\n614#1:697\n614#1:698,2\n626#1:701\n626#1:702,2\n131#1:704\n131#1:705,2\n*E\n"})
/* loaded from: classes10.dex */
public final class CycleViewModel extends ViewModel {
    public static final int I = 8;

    /* renamed from: A, reason: from kotlin metadata */
    @Nullable
    public volatile LocalDate latestWristQueryDate;

    /* renamed from: B, reason: from kotlin metadata */
    @Nullable
    public Job queryWristJob;

    /* renamed from: G, reason: from kotlin metadata */
    public volatile boolean isDataPrefetched;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final CycleRepository repository = new CycleRepository();

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy symptomRepository = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.xl4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CycleViewModel.N0();
        }
    });

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy cycleDataHandler = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.yl4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CycleViewModel.N();
        }
    });

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy cycleDataLiveData = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.zl4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CycleViewModel.O();
        }
    });

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Lazy dataChangeLiveData = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.am4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CycleViewModel.Q();
        }
    });

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Lazy vpPosLiveData = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.bm4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CycleViewModel.R0();
        }
    });

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Lazy vpCyclePosLiveData = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.cm4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CycleViewModel.Q0();
        }
    });

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<List<Cycle>> historyCycles = new MutableLiveData<>();

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Lazy dateRelativeCycleLiveData = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.dm4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CycleViewModel.R();
        }
    });

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final MutableState<String> cycleDescriptionState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final MutableState<String> cycleSportDescriptionState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final MutableState<String> lifeSuggestionsTitleState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final MutableState<String> lifeSuggestionsTagTextState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final MutableState<String> aiButtonTextState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Integer> lifeSuggestionsTagBgColorState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Integer.valueOf(R$color.menstrual_FFE8EE), null, 2, null);

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Integer> lifeSuggestionsTagTextColorState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Integer.valueOf(R$color.menstrual_85_D9000000), null, 2, null);

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final MutableState<String> wristState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Boolean> wristTemperatureTipShow = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final Lazy service = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.em4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CycleViewModel.K0();
        }
    });

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final Lazy cycleCurDate = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.fm4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CycleViewModel.M();
        }
    });

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public final CoroutineExceptionHandler exceptionHandler = new f(CoroutineExceptionHandler.INSTANCE);

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public final Lazy cycleDeviceApi = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.tl4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CycleViewModel.P();
        }
    });

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ*\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/heytap/health/menstrual_period/viewmodel/CycleViewModel$b;", "", "Ljava/time/LocalDate;", "localDate", "", "Lcom/heytap/health/menstrual/data/DateType;", "dateType", "<init>", "(Ljava/time/LocalDate;Ljava/util/List;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/time/LocalDate;Ljava/util/List;)Lcom/heytap/health/menstrual_period/viewmodel/CycleViewModel$b;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Ljava/time/LocalDate;", "d", "()Ljava/time/LocalDate;", "setLocalDate", "(Ljava/time/LocalDate;)V", "b", "Ljava/util/List;", "c", "()Ljava/util/List;", "setDateType", "(Ljava/util/List;)V", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.menstrual_period.viewmodel.CycleViewModel$b, reason: from toString */
    public static final /* data */ class CycleDate {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public LocalDate localDate;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public List<? extends DateType> dateType;

        public CycleDate(@NotNull LocalDate localDate, @NotNull List<? extends DateType> dateType) {
            Intrinsics.checkNotNullParameter(localDate, "localDate");
            Intrinsics.checkNotNullParameter(dateType, "dateType");
            this.localDate = localDate;
            this.dateType = dateType;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CycleDate b(CycleDate cycleDate, LocalDate localDate, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                localDate = cycleDate.localDate;
            }
            if ((i & 2) != 0) {
                list = cycleDate.dateType;
            }
            return cycleDate.a(localDate, list);
        }

        @NotNull
        public final CycleDate a(@NotNull LocalDate localDate, @NotNull List<? extends DateType> dateType) {
            Intrinsics.checkNotNullParameter(localDate, "localDate");
            Intrinsics.checkNotNullParameter(dateType, "dateType");
            return new CycleDate(localDate, dateType);
        }

        @NotNull
        public final List<DateType> c() {
            return this.dateType;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final LocalDate getLocalDate() {
            return this.localDate;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CycleDate)) {
                return false;
            }
            CycleDate cycleDate = (CycleDate) other;
            return Intrinsics.areEqual(this.localDate, cycleDate.localDate) && Intrinsics.areEqual(this.dateType, cycleDate.dateType);
        }

        public int hashCode() {
            return (this.localDate.hashCode() * 31) + this.dateType.hashCode();
        }

        @NotNull
        public String toString() {
            return "CycleDate(localDate=" + this.localDate + ", dateType=" + this.dateType + ")";
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/menstrual_period/viewmodel/CycleViewModel$c;", "", "", "avgPeriodDur", "avgCycleDur", "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.menstrual_period.viewmodel.CycleViewModel$c, reason: from toString */
    public static final /* data */ class CycleStat {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int avgPeriodDur;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int avgCycleDur;

        public CycleStat(int i, int i2) {
            this.avgPeriodDur = i;
            this.avgCycleDur = i2;
        }

        /* renamed from: a, reason: from getter */
        public final int getAvgCycleDur() {
            return this.avgCycleDur;
        }

        /* renamed from: b, reason: from getter */
        public final int getAvgPeriodDur() {
            return this.avgPeriodDur;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CycleStat)) {
                return false;
            }
            CycleStat cycleStat = (CycleStat) other;
            return this.avgPeriodDur == cycleStat.avgPeriodDur && this.avgCycleDur == cycleStat.avgCycleDur;
        }

        public int hashCode() {
            return (Integer.hashCode(this.avgPeriodDur) * 31) + Integer.hashCode(this.avgCycleDur);
        }

        @NotNull
        public String toString() {
            return "CycleStat(avgPeriodDur=" + this.avgPeriodDur + ", avgCycleDur=" + this.avgCycleDur + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 CycleViewModel.kt\ncom/heytap/health/menstrual_period/viewmodel/CycleViewModel\n*L\n1#1,328:1\n425#2:329\n*E\n"})
    public static final class d<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((Period) t).getStartDate()), Long.valueOf(((Period) t2).getStartDate()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public e(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 CycleViewModel.kt\ncom/heytap/health/menstrual_period/viewmodel/CycleViewModel\n*L\n1#1,48:1\n100#2,2:49\n*E\n"})
    public static final class f extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public f(CoroutineExceptionHandler.Companion companion) {
            super(companion);
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public void handleException(CoroutineContext context, Throwable exception) {
            f2b.g("MenstrualCycleViewModel", "CycleViewModel " + exception.getMessage());
        }
    }

    public static final Unit D0(CycleViewModel cycleViewModel, List list) {
        bk4.Companion companion = bk4.INSTANCE;
        Intrinsics.checkNotNull(list);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!((Cycle) obj).e().isEmpty()) {
                arrayList.add(obj);
            }
        }
        companion.b("MenstrualCycleViewModel", "dateChangeLiveData has comeback:" + arrayList);
        cycleViewModel.u0();
        MutableLiveData<CycleDate> mutableLiveDataX = cycleViewModel.X();
        CycleDate value = cycleViewModel.X().getValue();
        Intrinsics.checkNotNull(value);
        CycleDataHandler cycleDataHandlerZ = cycleViewModel.Z();
        CycleDate value2 = cycleViewModel.X().getValue();
        Intrinsics.checkNotNull(value2);
        mutableLiveDataX.setValue(CycleDate.b(value, null, cycleDataHandlerZ.s(value2.getLocalDate(), cycleViewModel.a0().getValue()), 1, null));
        cycleViewModel.L0();
        cycleViewModel.O0();
        return Unit.INSTANCE;
    }

    public static final Unit E0(CycleViewModel cycleViewModel, Integer num) {
        if (num != null && num.intValue() == 1) {
            f2b.o("MenstrualCycleViewModel", "cycle data has insert success, query all cycle data");
            cycleViewModel.G0();
        } else {
            f2b.g("MenstrualCycleViewModel", "insert cycle error");
        }
        return Unit.INSTANCE;
    }

    public static final Unit F0(CycleViewModel cycleViewModel, Pair pair) {
        f2b.o("MenstrualCycleViewModel", "cycleSetting has changed, query all cycle");
        cycleViewModel.G0();
        return Unit.INSTANCE;
    }

    public static final Unit H0(CycleViewModel cycleViewModel) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(cycleViewModel), cycleViewModel.exceptionHandler, null, new CycleViewModel$queryCycleData$1$1(cycleViewModel, null), 2, null);
        return Unit.INSTANCE;
    }

    public static final MenstrualService K0() {
        return (MenstrualService) u1.c().g(MenstrualService.class);
    }

    public static final MutableLiveData M() {
        return new MutableLiveData();
    }

    public static final CycleDataHandler N() {
        return new CycleDataHandler();
    }

    public static final SymptomRepository N0() {
        return new SymptomRepository();
    }

    public static final MutableLiveData O() {
        return new MutableLiveData();
    }

    public static final CycleDeviceApi P() {
        return new CycleDeviceApi();
    }

    public static final MediatorLiveData Q() {
        return new MediatorLiveData();
    }

    public static final MutableLiveData Q0() {
        return new MutableLiveData();
    }

    public static final MediatorLiveData R() {
        return new MediatorLiveData();
    }

    public static final MutableLiveData R0() {
        return new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CycleDataHandler Z() {
        return (CycleDataHandler) this.cycleDataHandler.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SymptomRepository o0() {
        return (SymptomRepository) this.symptomRepository.getValue();
    }

    public final boolean A0(LocalDate date, Cycle cycle) {
        Object next;
        int iF;
        if (cycle == null) {
            return false;
        }
        Iterator<T> it = cycle.e().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Period period = (Period) next;
            if (y45.m(y45.E(date, null, 1, null), period.getStartDate(), period.getEndDate()) && period.getCloseStatus() != PeriodCloseStatus.PREDICT) {
                break;
            }
        }
        Period period2 = (Period) next;
        return period2 != null && 1 <= (iF = y45.f(y45.A(period2.getStartDate(), null, 1, null), date)) && iF < 3;
    }

    public final void B0(@NotNull LocalDate startDate, @NotNull LocalDate endDate, boolean isPeriod) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.exceptionHandler, null, new CycleViewModel$modifyCycle$1(startDate, endDate, isPeriod, this, null), 2, null);
    }

    public final void C0() {
        synchronized (this) {
            if (this.isDataPrefetched) {
                f2b.o("MenstrualCycleViewModel", "prefetchData: already prefetched, skip");
                return;
            }
            this.isDataPrefetched = true;
            f2b.o("MenstrualCycleViewModel", "prefetchData: executing");
            Unit unit = Unit.INSTANCE;
            f0().postValue(1);
            f0().addSource(a0(), new e(new Function1() { // from class: com.oplus.aiunit.vision.ul4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CycleViewModel.D0(this.i, (List) obj);
                }
            }));
            f0().addSource(f0(), new e(new Function1() { // from class: com.oplus.aiunit.vision.vl4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CycleViewModel.E0(this.i, (Integer) obj);
                }
            }));
            f0().addSource(n0().b4(), new e(new Function1() { // from class: com.oplus.aiunit.vision.wl4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CycleViewModel.F0(this.i, (Pair) obj);
                }
            }));
        }
    }

    public final void G0() {
        f2b.o("MenstrualCycleViewModel", "queryCycleData");
        new xdn(TimeUnit.MILLISECONDS).a(100, new Function0() { // from class: com.oplus.aiunit.vision.sl4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CycleViewModel.H0(this.i);
            }
        });
    }

    public final void I0(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        this.latestWristQueryDate = date;
        Job job = this.queryWristJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.queryWristJob = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.exceptionHandler, null, new CycleViewModel$queryWrist$1(this, date, null), 2, null);
    }

    public final void J0() {
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        int iS = z45.s(localDateNow);
        if (r0c.L() == iS) {
            return;
        }
        int iR = r0c.R();
        f2b.o("MenstrualCycleViewModel", "recordWristTemperatureTipShownIfNeeded showCount=" + iR + ", todayIntDate=" + iS);
        r0c.z0(iR + 1);
        r0c.v0(iS);
    }

    public final int K(List<Cycle> cycleList) {
        ArrayList<Cycle> arrayList = new ArrayList();
        for (Object obj : cycleList) {
            Cycle cycle = (Cycle) obj;
            int iE = y45.e(cycle.getStartDate(), cycle.getEndDate());
            if (iE >= 15 && iE <= 90) {
                arrayList.add(obj);
            }
        }
        int iE2 = 0;
        for (Cycle cycle2 : arrayList) {
            iE2 += y45.e(cycle2.getStartDate(), cycle2.getEndDate());
        }
        return MathKt.roundToInt(iE2 / RangesKt.coerceAtLeast(arrayList.size(), 1));
    }

    public final int L(List<Cycle> cycleList) {
        Iterator<Cycle> it = cycleList.iterator();
        int i = 0;
        while (it.hasNext()) {
            List<Period> listE = it.next().e();
            ArrayList<Period> arrayList = new ArrayList();
            for (Object obj : listE) {
                if (((Period) obj).getCloseStatus() != PeriodCloseStatus.PREDICT) {
                    arrayList.add(obj);
                }
            }
            int iE = 0;
            for (Period period : arrayList) {
                iE += y45.e(period.getStartDate(), period.getEndDate());
            }
            i += iE;
        }
        return MathKt.roundToInt(i / RangesKt.coerceAtLeast(cycleList.size(), 1));
    }

    public final void L0() {
        List<Cycle> listA0 = Z().a0(a0().getValue());
        if (!listA0.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listA0) {
                Cycle cycle = (Cycle) obj;
                CycleDate value = X().getValue();
                Intrinsics.checkNotNull(value);
                if (y45.m(y45.E(value.getLocalDate(), null, 1, null), cycle.getStartDate(), cycle.getEndDate())) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                g0().setValue(CollectionsKt.first((List) arrayList));
                return;
            }
        }
        CycleDate value2 = X().getValue();
        Intrinsics.checkNotNull(value2);
        g0().setValue(V(value2.getLocalDate()));
    }

    public final void M0(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        f2b.o("MenstrualCycleViewModel", "switchCycleDate:" + date + ",caller:" + jln.a());
        X().setValue(new CycleDate(date, Z().s(date, a0().getValue())));
        L0();
        O0();
    }

    public final void O0() {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        LocalDate localDateNow = LocalDate.now();
        CycleDataHandler cycleDataHandlerZ = Z();
        Intrinsics.checkNotNull(localDateNow);
        List<DateType> listS = cycleDataHandlerZ.s(localDateNow, a0().getValue());
        Cycle cycleU = Z().u(a0().getValue(), localDateNow);
        Context contextA = jf8.a();
        if (A0(localDateNow, cycleU)) {
            string = contextA.getString(R$string.health_menstrual_period_cycle_description_period_first_two_days);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            string2 = contextA.getString(R$string.health_menstrual_period_sport_period_first_two_days);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            string3 = contextA.getString(R$string.health_menstrual_period_period_life_guide);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            string4 = contextA.getString(R$string.health_menstrual_period_period_mild_adjustment);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            this.lifeSuggestionsTagBgColorState.setValue(Integer.valueOf(R$color.health_menstrual_period_period_indicator_bg));
            this.lifeSuggestionsTagTextColorState.setValue(Integer.valueOf(R$color.health_menstrual_period_life_suggestions_tag_text_color_period));
            string5 = contextA.getString(R$string.health_menstrual_period_ai_button_check_physical_condition);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        } else if (z0(localDateNow, cycleU, listS)) {
            string = contextA.getString(R$string.health_menstrual_period_cycle_description_period_greater_equal_3_days);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            string2 = contextA.getString(R$string.health_menstrual_period_sport_period_greater_equal_3_days);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            string3 = contextA.getString(R$string.health_menstrual_period_period_life_guide);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            string4 = contextA.getString(R$string.health_menstrual_period_period_mild_adjustment);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            this.lifeSuggestionsTagBgColorState.setValue(Integer.valueOf(R$color.health_menstrual_period_period_indicator_bg));
            this.lifeSuggestionsTagTextColorState.setValue(Integer.valueOf(R$color.health_menstrual_period_life_suggestions_tag_text_color_period));
            string5 = contextA.getString(R$string.health_menstrual_period_today_suitable_exercise);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        } else if (listS.contains(DateType.PREDICT_PERIOD)) {
            string = contextA.getString(R$string.health_menstrual_period_cycle_description_predict_period);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            string2 = contextA.getString(R$string.health_menstrual_period_sport_predict_period);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            string3 = contextA.getString(R$string.health_menstrual_period_period_life_guide);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            string4 = contextA.getString(R$string.health_menstrual_period_physical_mental_care);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            this.lifeSuggestionsTagBgColorState.setValue(Integer.valueOf(R$color.health_menstrual_period_period_indicator_bg));
            this.lifeSuggestionsTagTextColorState.setValue(Integer.valueOf(R$color.health_menstrual_period_life_suggestions_tag_text_color_period));
            string5 = contextA.getString(R$string.health_menstrual_period_ai_button_check_physical_condition);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        } else if (w0(localDateNow, cycleU, listS)) {
            string = contextA.getString(R$string.health_menstrual_period_cycle_description_follicular_phase);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            string2 = contextA.getString(R$string.health_menstrual_period_sport_follicular_phase);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            string3 = contextA.getString(R$string.health_menstrual_period_follicular_phase_life_guide);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            string4 = contextA.getString(R$string.health_menstrual_period_follicular_fat_burn);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            this.lifeSuggestionsTagBgColorState.setValue(Integer.valueOf(R$color.health_menstrual_period_ring_follicular_phase_indicator_bg));
            this.lifeSuggestionsTagTextColorState.setValue(Integer.valueOf(R$color.health_menstrual_period_life_suggestions_tag_text_color_follicular_phase));
            string5 = contextA.getString(R$string.health_menstrual_period_ai_button_fat_burning_plan);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        } else if (listS.contains(DateType.OVULATION)) {
            string = contextA.getString(R$string.health_menstrual_period_cycle_description_ovulation_phase);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            string2 = contextA.getString(R$string.health_menstrual_period_sport_ovulation_phase);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            string3 = contextA.getString(R$string.health_menstrual_period_ovulation_phase_life_guide);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            string4 = contextA.getString(R$string.health_menstrual_period_ovulation_exercise_peak);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            this.lifeSuggestionsTagBgColorState.setValue(Integer.valueOf(R$color.health_menstrual_period_ring_ovulation_indicator_bg));
            this.lifeSuggestionsTagTextColorState.setValue(Integer.valueOf(R$color.health_menstrual_period_life_suggestions_tag_text_color_ovulation));
            string5 = contextA.getString(R$string.health_menstrual_period_ai_button_recommended_sports);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        } else if (y0(localDateNow, cycleU, listS)) {
            string = contextA.getString(R$string.health_menstrual_period_cycle_description_luteal_phase_more_than_3_days);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            string2 = contextA.getString(R$string.health_menstrual_period_sport_luteal_phase_more_than_3_days);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            string3 = contextA.getString(R$string.health_menstrual_period_luteal_phase_life_guide);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            string4 = contextA.getString(R$string.health_menstrual_period_luteal_regular_exercise);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            this.lifeSuggestionsTagBgColorState.setValue(Integer.valueOf(R$color.health_menstrual_period_ring_luteal_phase_indicator_bg));
            this.lifeSuggestionsTagTextColorState.setValue(Integer.valueOf(R$color.health_menstrual_period_life_suggestions_tag_text_color_luteal_phase));
            string5 = contextA.getString(R$string.health_menstrual_period_today_suitable_exercise);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        } else if (x0(localDateNow, cycleU, listS)) {
            string = contextA.getString(R$string.health_menstrual_period_cycle_description_luteal_phase_less_equal_3_days);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            string2 = contextA.getString(R$string.health_menstrual_period_sport_luteal_phase_less_equal_3_days);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            string3 = contextA.getString(R$string.health_menstrual_period_luteal_phase_life_guide);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            string4 = contextA.getString(R$string.health_menstrual_period_cool_down_exercise);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            this.lifeSuggestionsTagBgColorState.setValue(Integer.valueOf(R$color.health_menstrual_period_ring_luteal_phase_indicator_bg));
            this.lifeSuggestionsTagTextColorState.setValue(Integer.valueOf(R$color.health_menstrual_period_life_suggestions_tag_text_color_luteal_phase));
            string5 = contextA.getString(R$string.health_menstrual_period_ai_button_check_physical_condition);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        } else {
            string = "";
            string2 = "";
            string3 = string2;
            string4 = string3;
            string5 = string4;
        }
        this.cycleDescriptionState.setValue(string);
        this.cycleSportDescriptionState.setValue(string2);
        this.lifeSuggestionsTitleState.setValue(string3);
        this.lifeSuggestionsTagTextState.setValue(string4);
        MutableState<String> mutableState = this.aiButtonTextState;
        if (string5.length() == 0) {
            string5 = contextA.getString(R$string.health_menstrual_period_today_suitable_exercise);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        }
        mutableState.setValue(string5);
    }

    public final void P0() {
        int iR = r0c.R();
        int iO = r0c.O();
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        int iS = z45.s(localDateNow);
        f2b.o("MenstrualCycleViewModel", "showCount = " + iR + " , lastClickTime = " + iO + " , todayIntDate = " + iS);
        this.wristTemperatureTipShow.setValue(Boolean.valueOf(iR < 3 && iO != iS));
    }

    public final Period S(LocalDate startDate) {
        List<Cycle> value = a0().getValue();
        Object obj = null;
        if (value == null) {
            return null;
        }
        List<Cycle> list = value;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Cycle) it.next()).e());
        }
        List listFlatten = CollectionsKt.flatten(arrayList);
        if (listFlatten == null) {
            return null;
        }
        Iterator it2 = listFlatten.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            if (y45.m(((Period) next).getStartDate(), y45.v(startDate), y45.i(startDate))) {
                obj = next;
                break;
            }
        }
        return (Period) obj;
    }

    @NotNull
    public final MutableState<String> T() {
        return this.aiButtonTextState;
    }

    @NotNull
    public final LocalDate U() {
        CycleDate value = X().getValue();
        Intrinsics.checkNotNull(value);
        return value.getLocalDate();
    }

    public final Cycle V(LocalDate date) {
        return W(date, a0().getValue());
    }

    @Nullable
    public final Cycle W(@NotNull LocalDate date, @Nullable List<Cycle> cycleList) {
        Intrinsics.checkNotNullParameter(date, "date");
        return Z().y(cycleList, date);
    }

    public final MutableLiveData<CycleDate> X() {
        return (MutableLiveData) this.cycleCurDate.getValue();
    }

    @NotNull
    public final MutableLiveData<CycleDate> Y() {
        if (X().getValue() == null) {
            u0();
        }
        return X();
    }

    @NotNull
    public final MutableLiveData<List<Cycle>> a0() {
        return (MutableLiveData) this.cycleDataLiveData.getValue();
    }

    @NotNull
    public final MutableState<String> b0() {
        return this.cycleDescriptionState;
    }

    public final CycleDeviceApi c0() {
        return (CycleDeviceApi) this.cycleDeviceApi.getValue();
    }

    @NotNull
    public final MutableState<String> d0() {
        return this.cycleSportDescriptionState;
    }

    @NotNull
    public final CycleStat e0() {
        List<Cycle> listC = Z().C(a0().getValue());
        return new CycleStat(L(listC), K(listC));
    }

    @NotNull
    public final MediatorLiveData<Integer> f0() {
        return (MediatorLiveData) this.dataChangeLiveData.getValue();
    }

    @NotNull
    public final MediatorLiveData<Cycle> g0() {
        return (MediatorLiveData) this.dateRelativeCycleLiveData.getValue();
    }

    @NotNull
    public final MutableLiveData<List<Cycle>> h0() {
        return this.historyCycles;
    }

    @NotNull
    public final MutableState<Integer> i0() {
        return this.lifeSuggestionsTagBgColorState;
    }

    @NotNull
    public final MutableState<Integer> j0() {
        return this.lifeSuggestionsTagTextColorState;
    }

    @NotNull
    public final MutableState<String> k0() {
        return this.lifeSuggestionsTagTextState;
    }

    @NotNull
    public final MutableState<String> l0() {
        return this.lifeSuggestionsTitleState;
    }

    public final float m0(float value) {
        return new BigDecimal(String.valueOf(value)).setScale(1, RoundingMode.HALF_UP).floatValue();
    }

    public final MenstrualService n0() {
        Object value = this.service.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (MenstrualService) value;
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        f2b.o("MenstrualCycleViewModel", "onCleared");
        super.onCleared();
        f0().removeSource(a0());
        f0().removeSource(f0());
        f0().removeSource(n0().b4());
    }

    @NotNull
    public final MutableLiveData<Integer> p0() {
        return (MutableLiveData) this.vpCyclePosLiveData.getValue();
    }

    @NotNull
    public final MutableLiveData<Integer> q0() {
        return (MutableLiveData) this.vpPosLiveData.getValue();
    }

    @NotNull
    public final MutableState<String> r0() {
        return this.wristState;
    }

    @NotNull
    public final MutableState<Boolean> s0() {
        return this.wristTemperatureTipShow;
    }

    public final boolean t0() {
        if (!this.isDataPrefetched && f0().getValue() == null) {
            return false;
        }
        f2b.o("MenstrualCycleViewModel", "has already prefetch data, do nothing");
        return true;
    }

    public final void u0() {
        if (X().getValue() == null) {
            MutableLiveData<CycleDate> mutableLiveDataX = X();
            LocalDate localDateNow = LocalDate.now();
            Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
            CycleDataHandler cycleDataHandlerZ = Z();
            LocalDate localDateNow2 = LocalDate.now();
            Intrinsics.checkNotNullExpressionValue(localDateNow2, "now(...)");
            mutableLiveDataX.setValue(new CycleDate(localDateNow, cycleDataHandlerZ.s(localDateNow2, a0().getValue())));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean v0(@NotNull LocalDate startDate) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        List<Cycle> value = a0().getValue();
        if (value != null) {
            List<Cycle> list = value;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(((Cycle) it.next()).e());
            }
            List listFlatten = CollectionsKt.flatten(arrayList2);
            if (listFlatten != null) {
                arrayList = new ArrayList();
                for (Object obj : listFlatten) {
                    if (((Period) obj).getCloseStatus() != PeriodCloseStatus.PREDICT) {
                        arrayList.add(obj);
                    }
                }
            } else {
                arrayList = null;
            }
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (Intrinsics.areEqual(y45.A(((Period) it2.next()).getStartDate(), null, 1, null), startDate)) {
                return true;
            }
        }
        return false;
    }

    public final boolean w0(LocalDate date, Cycle cycle, List<? extends DateType> dateType) {
        Object next;
        if (cycle == null || dateType.contains(DateType.PERIOD) || dateType.contains(DateType.PREDICT_PERIOD) || dateType.contains(DateType.OVULATION)) {
            return false;
        }
        Iterator<T> it = cycle.e().iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                long endDate = ((Period) next).getEndDate();
                do {
                    Object next2 = it.next();
                    long endDate2 = ((Period) next2).getEndDate();
                    if (endDate < endDate2) {
                        next = next2;
                        endDate = endDate2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        Period period = (Period) next;
        if (period == null) {
            return false;
        }
        List listSortedWith = CollectionsKt.sortedWith(cycle.e(), new d());
        int size = listSortedWith.size() - 1;
        int i = 0;
        while (i < size) {
            Period period2 = (Period) listSortedWith.get(i);
            i++;
            Period period3 = (Period) listSortedWith.get(i);
            LocalDate localDateA = y45.A(period2.getEndDate(), null, 1, null);
            LocalDate localDateA2 = y45.A(period3.getStartDate(), null, 1, null);
            if (date.isAfter(localDateA) && date.isBefore(localDateA2)) {
                return true;
            }
        }
        LocalDate localDateA3 = y45.A(period.getEndDate(), null, 1, null);
        zzd ovulation = cycle.getOvulation();
        LocalDate localDateA4 = y45.A(cycle.getEndDate(), null, 1, null);
        if (date.isAfter(localDateA3)) {
            return ovulation != null ? date.isBefore(y45.A(ovulation.getStartDate(), null, 1, null)) : !date.isAfter(localDateA4);
        }
        return false;
    }

    public final boolean x0(LocalDate date, Cycle cycle, List<? extends DateType> dateType) {
        zzd ovulation;
        Cycle cycle2;
        Object next;
        if (cycle != null && !dateType.contains(DateType.PERIOD) && !dateType.contains(DateType.PREDICT_PERIOD) && !dateType.contains(DateType.OVULATION) && (ovulation = cycle.getOvulation()) != null && date.isAfter(y45.A(ovulation.getEndDate(), null, 1, null))) {
            List<Cycle> value = a0().getValue();
            if (value != null) {
                Iterator<T> it = value.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((Cycle) next).getStartDate() > cycle.getEndDate()) {
                        break;
                    }
                }
                cycle2 = (Cycle) next;
            } else {
                cycle2 = null;
            }
            if (cycle2 != null) {
                int iBetween = (int) ChronoUnit.DAYS.between(date, y45.A(cycle2.getStartDate(), null, 1, null));
                if (iBetween >= 0 && iBetween < 4) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean y0(LocalDate date, Cycle cycle, List<? extends DateType> dateType) {
        zzd ovulation;
        Cycle cycle2;
        Object next;
        if (cycle != null && !dateType.contains(DateType.PERIOD) && !dateType.contains(DateType.PREDICT_PERIOD) && !dateType.contains(DateType.OVULATION) && (ovulation = cycle.getOvulation()) != null && date.isAfter(y45.A(ovulation.getEndDate(), null, 1, null))) {
            List<Cycle> value = a0().getValue();
            if (value != null) {
                Iterator<T> it = value.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((Cycle) next).getStartDate() > cycle.getEndDate()) {
                        break;
                    }
                }
                cycle2 = (Cycle) next;
            } else {
                cycle2 = null;
            }
            if (cycle2 != null) {
                if (((int) ChronoUnit.DAYS.between(date, y45.A(cycle2.getStartDate(), null, 1, null))) > 3) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean z0(LocalDate date, Cycle cycle, List<? extends DateType> dateType) {
        Object next;
        if (dateType.contains(DateType.PERIOD) && cycle != null) {
            Iterator<T> it = cycle.e().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                Period period = (Period) next;
                if (y45.m(y45.E(date, null, 1, null), period.getStartDate(), period.getEndDate()) && period.getCloseStatus() != PeriodCloseStatus.PREDICT) {
                    break;
                }
            }
            Period period2 = (Period) next;
            if (period2 != null && y45.f(y45.A(period2.getStartDate(), null, 1, null), date) + 1 >= 3) {
                return true;
            }
        }
        return false;
    }
}
