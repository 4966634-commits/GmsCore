package com.heytap.health.step.detail.ui.stephistory2.datamanager;

import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.core.widget.charts.data.HealthSingleBarEntry;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.step.detail.bean.StepChartType;
import com.heytap.health.step.detail.ui.stephistory2.datamanager.StepDetailViewModel;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.StepStat;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.d8l;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.qc7;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0010\u000e\n\u0002\b\u0012\u0018\u0000 \u008f\u00012\u00020\u0001:\u0004\u0090\u0001\u0091\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\nJ\u001d\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\u0014\u0010\u000eJ\u0015\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\nJ*\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0086@¢\u0006\u0004\b\u001a\u0010\u001bJ \u0010\u001c\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\u001c\u0010\u001dJ0\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00190\u001e2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0086@¢\u0006\u0004\b\u001f\u0010\u001bJ&\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00190\u001e2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b \u0010\u001dJ\u0013\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u001e¢\u0006\u0004\b\"\u0010#J\u001e\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u001e2\u0006\u0010%\u001a\u00020$H\u0086@¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\u0004¢\u0006\u0004\b)\u0010\u0003J\u0015\u0010*\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b*\u0010+J\u001b\u0010,\u001a\b\u0012\u0004\u0012\u00020!0\u001e2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b,\u0010-R\u001b\u00103\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001b\u00108\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00100\u001a\u0004\b6\u00107R\u001b\u0010=\u001a\u0002098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u00100\u001a\u0004\b;\u0010<R\u0014\u0010A\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R)\u0010H\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00190C0B8\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\"\u0010N\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010\nRE\u0010T\u001a0\u0012,\u0012*\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0P0Oj\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0P`Q0B8\u0006¢\u0006\f\n\u0004\bR\u0010E\u001a\u0004\bS\u0010GR!\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00070B8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bU\u00100\u001a\u0004\bV\u0010GR'\u0010Z\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\u001e0B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bX\u00100\u001a\u0004\bY\u0010GR!\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00190B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b[\u00100\u001a\u0004\b\\\u0010GR\u001d\u0010c\u001a\b\u0012\u0004\u0012\u00020\u00190^8\u0006¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010bR!\u0010i\u001a\b\u0012\u0004\u0012\u00020e0d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bf\u00100\u001a\u0004\bg\u0010hR!\u0010l\u001a\b\u0012\u0004\u0012\u00020\u00110B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bj\u00100\u001a\u0004\bk\u0010GR!\u0010o\u001a\b\u0012\u0004\u0012\u00020e0B8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bm\u00100\u001a\u0004\bn\u0010GR!\u0010r\u001a\b\u0012\u0004\u0012\u00020e0B8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bp\u00100\u001a\u0004\bq\u0010GR2\u0010u\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00190Oj\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0019`Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\"\u0010y\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bv\u0010J\u001a\u0004\bw\u0010L\"\u0004\bx\u0010\nR\u0016\u0010{\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010JR\u0016\u0010}\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010JR\u0016\u0010\u007f\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010JR*\u0010\u0087\u0001\u001a\u00030\u0080\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0006\b\u0085\u0001\u0010\u0086\u0001R)\u0010\u008e\u0001\u001a\u00020e8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001¨\u0006\u0092\u0001"}, d2 = {"Lcom/heytap/health/step/detail/ui/stephistory2/datamanager/StepDetailViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "", "R", "G0", "Ljava/time/LocalDate;", "date", "U0", "(Ljava/time/LocalDate;)V", "startDate", "endDate", "e0", "(Ljava/time/LocalDate;Ljava/time/LocalDate;)V", "a0", "b0", "Lcom/heytap/health/step/detail/ui/stephistory2/datamanager/StepDetailViewModel$b;", "n0", "(Ljava/time/LocalDate;)Lcom/heytap/health/step/detail/ui/stephistory2/datamanager/StepDetailViewModel$b;", "d0", "clickDate", "c0", "", "isPatch", "Lcom/oplus/aiunit/vision/zdl;", "x0", "(Ljava/time/LocalDate;Ljava/time/LocalDate;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "D0", "(Ljava/time/LocalDate;Ljava/time/LocalDate;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "z0", "B0", "Lcom/heytap/health/core/widget/charts/data/HealthSingleBarEntry;", "C0", "()Ljava/util/List;", "Lcom/heytap/health/step/detail/bean/StepChartType;", "chartType", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "g0", "(Lcom/heytap/health/step/detail/bean/StepChartType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "F0", "Z", "(Ljava/time/LocalDate;)Lcom/oplus/aiunit/vision/zdl;", "Y", "(Ljava/time/LocalDate;)Ljava/util/List;", "Lcom/heytap/health/step/detail/ui/stephistory2/datamanager/StepDetailSuspendRepo;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/Lazy;", "t0", "()Lcom/heytap/health/step/detail/ui/stephistory2/datamanager/StepDetailSuspendRepo;", "repository", "Lcom/oplus/aiunit/vision/d8l;", "j", "w0", "()Lcom/oplus/aiunit/vision/d8l;", "stepDataHandler", "Lcom/heytap/health/step/detail/ui/stephistory2/datamanager/c;", "k", "s0", "()Lcom/heytap/health/step/detail/ui/stephistory2/datamanager/c;", "rangeDateDataHandler", "Lkotlinx/coroutines/CoroutineExceptionHandler;", CmcdData.STREAM_TYPE_LIVE, "Lkotlinx/coroutines/CoroutineExceptionHandler;", "exceptionHandler", "Landroidx/lifecycle/MutableLiveData;", "Ljava/util/concurrent/ConcurrentHashMap;", CmcdData.OBJECT_TYPE_MANIFEST, "Landroidx/lifecycle/MutableLiveData;", "u0", "()Landroidx/lifecycle/MutableLiveData;", "statListLiveData", "n", "Ljava/time/LocalDate;", "r0", "()Ljava/time/LocalDate;", "Q0", "maxValidDate", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "o", "p0", "detailLiveData", TtmlNode.TAG_P, "j0", "curDayLiveData", "q", "h0", "curDayDetail", "r", "q0", "innerCurDayStat", "Landroidx/lifecycle/LiveData;", CmcdData.STREAMING_FORMAT_SS, "Landroidx/lifecycle/LiveData;", "k0", "()Landroidx/lifecycle/LiveData;", "curDayStat", "Landroidx/lifecycle/MediatorLiveData;", "", "t", "m0", "()Landroidx/lifecycle/MediatorLiveData;", "dataChangeLiveData", "u", "o0", "dayDateRangeLiveData", "v", "l0", "curDayStep", "w", "i0", "curDayGoal", "x", "Ljava/util/HashMap;", "monthStat", "y", "v0", "S0", "statMinDate", "z", "statMaxDate", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "detailMinDate", "B", "detailMaxDate", "", "C", "Ljava/lang/String;", "getSsoid", "()Ljava/lang/String;", "R0", "(Ljava/lang/String;)V", "ssoid", "D", "I", "getDayDataRange", "()I", "P0", "(I)V", "dayDataRange", ExifInterface.LONGITUDE_EAST, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStepDetailViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StepDetailViewModel.kt\ncom/heytap/health/step/detail/ui/stephistory2/datamanager/StepDetailViewModel\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n*L\n1#1,401:1\n46#2,4:402\n1#3:406\n1#3:409\n1#3:412\n72#4,2:407\n72#4,2:410\n*S KotlinDebug\n*F\n+ 1 StepDetailViewModel.kt\ncom/heytap/health/step/detail/ui/stephistory2/datamanager/StepDetailViewModel\n*L\n41#1:402,4\n93#1:409\n102#1:412\n93#1:407,2\n102#1:410,2\n*E\n"})
/* loaded from: classes11.dex */
public final class StepDetailViewModel extends ViewModel {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public LocalDate detailMinDate;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public LocalDate detailMaxDate;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public String ssoid;

    /* renamed from: D, reason: from kotlin metadata */
    public int dayDataRange;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy repository = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.lal
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return StepDetailViewModel.O0(this.i);
        }
    });

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy stepDataHandler = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.sal
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return StepDetailViewModel.T0();
        }
    });

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy rangeDateDataHandler = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.tal
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return StepDetailViewModel.N0();
        }
    });

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final CoroutineExceptionHandler exceptionHandler = new d(CoroutineExceptionHandler.INSTANCE);

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<ConcurrentHashMap<LocalDate, StepStat>> statListLiveData = new MutableLiveData<>();

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public LocalDate maxValidDate;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<HashMap<LocalDate, List<HealthSingleBarEntry>>> detailLiveData;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final Lazy curDayLiveData;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Lazy curDayDetail;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Lazy innerCurDayStat;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final LiveData<StepStat> curDayStat;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final Lazy dataChangeLiveData;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final Lazy dayDateRangeLiveData;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final Lazy curDayStep;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final Lazy curDayGoal;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public HashMap<LocalDate, StepStat> monthStat;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public LocalDate statMinDate;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public LocalDate statMaxDate;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0016\u0010\b¨\u0006\u0017"}, d2 = {"Lcom/heytap/health/step/detail/ui/stephistory2/datamanager/StepDetailViewModel$b;", "", "Ljava/time/LocalDate;", "startDate", "endDate", "<init>", "(Ljava/time/LocalDate;Ljava/time/LocalDate;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/time/LocalDate;", "b", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Ljava/time/LocalDate;", "d", "c", "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.step.detail.ui.stephistory2.datamanager.StepDetailViewModel$b, reason: from toString */
    public static final /* data */ class DayExistDataRange {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final LocalDate startDate;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LocalDate endDate;

        public DayExistDataRange(@NotNull LocalDate startDate, @NotNull LocalDate endDate) {
            Intrinsics.checkNotNullParameter(startDate, "startDate");
            Intrinsics.checkNotNullParameter(endDate, "endDate");
            this.startDate = startDate;
            this.endDate = endDate;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LocalDate getStartDate() {
            return this.startDate;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final LocalDate getEndDate() {
            return this.endDate;
        }

        @NotNull
        public final LocalDate c() {
            return this.endDate;
        }

        @NotNull
        public final LocalDate d() {
            return this.startDate;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DayExistDataRange)) {
                return false;
            }
            DayExistDataRange dayExistDataRange = (DayExistDataRange) other;
            return Intrinsics.areEqual(this.startDate, dayExistDataRange.startDate) && Intrinsics.areEqual(this.endDate, dayExistDataRange.endDate);
        }

        public int hashCode() {
            return (this.startDate.hashCode() * 31) + this.endDate.hashCode();
        }

        @NotNull
        public String toString() {
            return "DayExistDataRange(startDate=" + this.startDate + ", endDate=" + this.endDate + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public c(Function1 function) {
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
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 StepDetailViewModel.kt\ncom/heytap/health/step/detail/ui/stephistory2/datamanager/StepDetailViewModel\n*L\n1#1,48:1\n42#2,2:49\n*E\n"})
    public static final class d extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public d(CoroutineExceptionHandler.Companion companion) {
            super(companion);
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public void handleException(CoroutineContext context, Throwable exception) {
            f2b.g("StepDetailViewModel", "StepDetailViewModel error:" + exception.getMessage());
        }
    }

    public StepDetailViewModel() {
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        this.maxValidDate = localDateNow;
        this.detailLiveData = new MutableLiveData<>();
        this.curDayLiveData = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ual
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StepDetailViewModel.U();
            }
        });
        this.curDayDetail = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.val
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StepDetailViewModel.S();
            }
        });
        this.innerCurDayStat = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.wal
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StepDetailViewModel.E0();
            }
        });
        this.curDayStat = q0();
        this.dataChangeLiveData = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.xal
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StepDetailViewModel.W();
            }
        });
        this.dayDateRangeLiveData = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.yal
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StepDetailViewModel.X();
            }
        });
        this.curDayStep = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.zal
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StepDetailViewModel.V();
            }
        });
        this.curDayGoal = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.abl
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StepDetailViewModel.T();
            }
        });
        this.monthStat = new HashMap<>();
        LocalDate localDateNow2 = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow2, "now(...)");
        this.statMinDate = localDateNow2;
        LocalDate localDateNow3 = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow3, "now(...)");
        this.statMaxDate = localDateNow3;
        LocalDate localDateNow4 = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow4, "now(...)");
        this.detailMinDate = localDateNow4;
        LocalDate localDateNow5 = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow5, "now(...)");
        this.detailMaxDate = localDateNow5;
        String ssoid = bm.a().getSsoid();
        Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
        this.ssoid = ssoid;
        this.dayDataRange = 3;
    }

    public static /* synthetic */ Object A0(StepDetailViewModel stepDetailViewModel, LocalDate localDate, LocalDate localDate2, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return stepDetailViewModel.z0(localDate, localDate2, z, continuation);
    }

    public static final MutableLiveData E0() {
        return new MutableLiveData();
    }

    public static final Unit H0(StepDetailViewModel stepDetailViewModel, LocalDate localDate) {
        List<HealthSingleBarEntry> listY;
        f2b.o("StepDetailViewModel", "curDayLiveData day change");
        stepDetailViewModel.R();
        MutableLiveData<List<HealthSingleBarEntry>> mutableLiveDataH0 = stepDetailViewModel.h0();
        HashMap<LocalDate, List<HealthSingleBarEntry>> value = stepDetailViewModel.detailLiveData.getValue();
        if (value == null || (listY = value.get(localDate)) == null) {
            Intrinsics.checkNotNull(localDate);
            listY = stepDetailViewModel.Y(localDate);
        }
        mutableLiveDataH0.setValue(listY);
        return Unit.INSTANCE;
    }

    public static final Unit I0(StepDetailViewModel stepDetailViewModel, Integer num) {
        f2b.c("StepDetailViewModel", "curDayStep change curDayStat");
        ConcurrentHashMap<LocalDate, StepStat> value = stepDetailViewModel.statListLiveData.getValue();
        if (value != null) {
            LocalDate localDateNow = LocalDate.now();
            StepStat stepStatZ = value.get(localDateNow);
            if (stepStatZ == null) {
                LocalDate localDateNow2 = LocalDate.now();
                Intrinsics.checkNotNullExpressionValue(localDateNow2, "now(...)");
                stepStatZ = stepDetailViewModel.Z(localDateNow2);
                Intrinsics.checkNotNull(num);
                stepStatZ.z(num.intValue());
                StepStat stepStatPutIfAbsent = value.putIfAbsent(localDateNow, stepStatZ);
                if (stepStatPutIfAbsent != null) {
                    stepStatZ = stepStatPutIfAbsent;
                }
            }
            Intrinsics.checkNotNull(num);
            stepStatZ.z(num.intValue());
        }
        if (Intrinsics.areEqual(stepDetailViewModel.j0().getValue(), LocalDate.now())) {
            stepDetailViewModel.R();
        }
        return Unit.INSTANCE;
    }

    public static final Unit J0(StepDetailViewModel stepDetailViewModel, Integer num) {
        f2b.o("StepDetailViewModel", "curDayGoal liveData change");
        ConcurrentHashMap<LocalDate, StepStat> value = stepDetailViewModel.statListLiveData.getValue();
        if (value != null) {
            LocalDate localDateNow = LocalDate.now();
            StepStat stepStatZ = value.get(localDateNow);
            if (stepStatZ == null) {
                LocalDate localDateNow2 = LocalDate.now();
                Intrinsics.checkNotNullExpressionValue(localDateNow2, "now(...)");
                stepStatZ = stepDetailViewModel.Z(localDateNow2);
                Intrinsics.checkNotNull(num);
                stepStatZ.B(num.intValue());
                StepStat stepStatPutIfAbsent = value.putIfAbsent(localDateNow, stepStatZ);
                if (stepStatPutIfAbsent != null) {
                    stepStatZ = stepStatPutIfAbsent;
                }
            }
            Intrinsics.checkNotNull(num);
            stepStatZ.B(num.intValue());
        }
        if (Intrinsics.areEqual(stepDetailViewModel.j0().getValue(), LocalDate.now())) {
            f2b.o("StepDetailViewModel", "curDayGoal liveData change");
            stepDetailViewModel.R();
        }
        return Unit.INSTANCE;
    }

    public static final Unit K0(StepDetailViewModel stepDetailViewModel, ConcurrentHashMap concurrentHashMap) {
        f2b.o("StepDetailViewModel", "statListLiveData change");
        stepDetailViewModel.R();
        return Unit.INSTANCE;
    }

    public static final Unit L0(StepDetailViewModel stepDetailViewModel, HashMap map) {
        LiveData liveDataH0 = stepDetailViewModel.h0();
        Intrinsics.checkNotNull(map);
        LocalDate value = stepDetailViewModel.j0().getValue();
        LocalDate value2 = stepDetailViewModel.j0().getValue();
        Intrinsics.checkNotNull(value2);
        liveDataH0.setValue(map.getOrDefault(value, stepDetailViewModel.Y(value2)));
        return Unit.INSTANCE;
    }

    public static final Unit M0(StepDetailViewModel stepDetailViewModel, DayExistDataRange dayExistDataRange) {
        stepDetailViewModel.d0(dayExistDataRange.d(), dayExistDataRange.c());
        return Unit.INSTANCE;
    }

    public static final com.heytap.health.step.detail.ui.stephistory2.datamanager.c N0() {
        return new com.heytap.health.step.detail.ui.stephistory2.datamanager.c();
    }

    public static final StepDetailSuspendRepo O0(StepDetailViewModel stepDetailViewModel) {
        return new StepDetailSuspendRepo(stepDetailViewModel.ssoid);
    }

    public static final MutableLiveData S() {
        return new MutableLiveData();
    }

    public static final MutableLiveData T() {
        return new MutableLiveData();
    }

    public static final d8l T0() {
        return new d8l();
    }

    public static final MutableLiveData U() {
        return new MutableLiveData(LocalDate.now());
    }

    public static final MutableLiveData V() {
        return new MutableLiveData();
    }

    public static final MediatorLiveData W() {
        return new MediatorLiveData();
    }

    public static final MutableLiveData X() {
        return new MutableLiveData();
    }

    public static /* synthetic */ void f0(StepDetailViewModel stepDetailViewModel, LocalDate localDate, LocalDate localDate2, int i, Object obj) {
        if ((i & 1) != 0) {
            localDate = b.j(0L);
        }
        if ((i & 2) != 0) {
            localDate2 = LocalDate.now();
            Intrinsics.checkNotNullExpressionValue(localDate2, "now(...)");
        }
        stepDetailViewModel.e0(localDate, localDate2);
    }

    public static /* synthetic */ Object y0(StepDetailViewModel stepDetailViewModel, LocalDate localDate, LocalDate localDate2, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return stepDetailViewModel.x0(localDate, localDate2, z, continuation);
    }

    @Nullable
    public final Object B0(@NotNull LocalDate localDate, @NotNull LocalDate localDate2, @NotNull Continuation<? super List<StepStat>> continuation) {
        return BuildersKt.withContext(Dispatchers.getDefault(), new StepDetailViewModel$getTimeRangeYearStatList$2(this, localDate, localDate2, null), continuation);
    }

    @NotNull
    public final List<HealthSingleBarEntry> C0() {
        f2b.c("StepDetailViewModel", "getYearChartData :" + this.monthStat);
        return s0().l(this.monthStat);
    }

    @Nullable
    public final Object D0(@NotNull LocalDate localDate, @NotNull LocalDate localDate2, @NotNull Continuation<? super StepStat> continuation) {
        return BuildersKt.withContext(Dispatchers.getDefault(), new StepDetailViewModel$getYearTimeRangeAvgStat$2(this, localDate, localDate2, null), continuation);
    }

    public final void F0() {
        f2b.o("StepDetailViewModel", "onDestroyed");
        m0().removeSource(j0());
        m0().removeSource(l0());
        m0().removeSource(i0());
        m0().removeSource(this.statListLiveData);
        m0().removeSource(this.detailLiveData);
        m0().removeSource(o0());
    }

    public final void G0() {
        f2b.o("StepDetailViewModel", "prefetchData");
        if (m0().getValue() != null) {
            f2b.o("StepDetailViewModel", "dataChangeLiveData has init, do nothing");
            return;
        }
        m0().postValue(1);
        m0().addSource(j0(), new c(new Function1() { // from class: com.oplus.aiunit.vision.mal
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StepDetailViewModel.H0(this.i, (LocalDate) obj);
            }
        }));
        m0().addSource(l0(), new c(new Function1() { // from class: com.oplus.aiunit.vision.nal
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StepDetailViewModel.I0(this.i, (Integer) obj);
            }
        }));
        m0().addSource(i0(), new c(new Function1() { // from class: com.oplus.aiunit.vision.oal
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StepDetailViewModel.J0(this.i, (Integer) obj);
            }
        }));
        m0().addSource(this.statListLiveData, new c(new Function1() { // from class: com.oplus.aiunit.vision.pal
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StepDetailViewModel.K0(this.i, (ConcurrentHashMap) obj);
            }
        }));
        m0().addSource(this.detailLiveData, new c(new Function1() { // from class: com.oplus.aiunit.vision.qal
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StepDetailViewModel.L0(this.i, (HashMap) obj);
            }
        }));
        m0().addSource(o0(), new c(new Function1() { // from class: com.oplus.aiunit.vision.ral
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StepDetailViewModel.M0(this.i, (StepDetailViewModel.DayExistDataRange) obj);
            }
        }));
    }

    public final void P0(int i) {
        this.dayDataRange = i;
    }

    public final void Q0(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<set-?>");
        this.maxValidDate = localDate;
    }

    public final void R() {
        StepStat stepStat;
        ConcurrentHashMap<LocalDate, StepStat> value = this.statListLiveData.getValue();
        StepStat stepStatB = (value == null || (stepStat = value.get(j0().getValue())) == null) ? null : StepStat.b(stepStat, 0L, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0, 0, 0, 0L, null, 0, 0, 0, 262143, null);
        String str = "s:" + (stepStatB != null ? Integer.valueOf(stepStatB.getStep()) : null) + ",g:" + (stepStatB != null ? Integer.valueOf(stepStatB.getStepGoal()) : null);
        StepStat value2 = q0().getValue();
        f2b.c("StepDetailViewModel", "changeCurDayStat === " + ((Object) str) + "， oriStat:" + (value2 != null ? Integer.valueOf(value2.getStep()) : null));
        if (Intrinsics.areEqual(stepStatB, this.curDayStat.getValue())) {
            f2b.g("StepDetailViewModel", "changeCurDayStat invalid stat, do nothing refresh");
            return;
        }
        f2b.o("StepDetailViewModel", "changeCurDayStat do refresh");
        MutableLiveData<StepStat> mutableLiveDataQ0 = q0();
        if (stepStatB == null) {
            LocalDate value3 = j0().getValue();
            Intrinsics.checkNotNull(value3);
            stepStatB = Z(value3);
        }
        mutableLiveDataQ0.postValue(stepStatB);
    }

    public final void R0(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ssoid = str;
    }

    public final void S0(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<set-?>");
        this.statMinDate = localDate;
    }

    public final void U0(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        f2b.c("StepDetailViewModel", "switchDate " + date + ", nowDate:" + j0().getValue() + ", toDate:" + date + "}");
        if (Intrinsics.areEqual(j0().getValue(), date)) {
            return;
        }
        j0().setValue(date);
    }

    @NotNull
    public final List<HealthSingleBarEntry> Y(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return CollectionsKt.listOf(new HealthSingleBarEntry(0.0f, -1.0f));
    }

    @NotNull
    public final StepStat Z(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return new StepStat(b.m(date), 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0, 0, 0, 0L, null, 0, 0, 0, 262142, null);
    }

    public final void a0(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        DayExistDataRange dayExistDataRangeN0 = n0(date);
        b0(dayExistDataRangeN0.getStartDate(), dayExistDataRangeN0.getEndDate());
    }

    public final void b0(@NotNull LocalDate startDate, @NotNull LocalDate endDate) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        f2b.c("StepDetailViewModel", "fetchDayStatData " + startDate + Consistents.SPLIT_DOS + endDate);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new StepDetailViewModel$fetchDayStatData$1(this, startDate, endDate, null), 2, null);
    }

    public final void c0(@NotNull LocalDate clickDate) {
        Intrinsics.checkNotNullParameter(clickDate, "clickDate");
        f2b.c("StepDetailViewModel", "fetchDetail click:" + clickDate);
        if (qc7.a()) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new StepDetailViewModel$fetchDetail$2(this, clickDate, null), 2, null);
        }
    }

    public final void d0(@NotNull LocalDate startDate, @NotNull LocalDate endDate) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        if (qc7.a()) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new StepDetailViewModel$fetchDetail$1(this, startDate, endDate, null), 2, null);
        }
    }

    public final void e0(@NotNull LocalDate startDate, @NotNull LocalDate endDate) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        if (this.statListLiveData.getValue() != null) {
            f2b.o("StepDetailViewModel", "already fetchStat end, do nothing");
            return;
        }
        f2b.c("StepDetailViewModel", "fetchStatData " + startDate + "-" + endDate);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new StepDetailViewModel$fetchStatData$1(this, startDate, endDate, null), 2, null);
    }

    @Nullable
    public final Object g0(@NotNull StepChartType stepChartType, @NotNull Continuation<? super List<? extends TimeStampedData>> continuation) {
        return BuildersKt.withContext(Dispatchers.getDefault(), new StepDetailViewModel$getAllChartData$2(this, stepChartType, null), continuation);
    }

    public final MutableLiveData<List<HealthSingleBarEntry>> h0() {
        return (MutableLiveData) this.curDayDetail.getValue();
    }

    @NotNull
    public final MutableLiveData<Integer> i0() {
        return (MutableLiveData) this.curDayGoal.getValue();
    }

    @NotNull
    public final MutableLiveData<LocalDate> j0() {
        return (MutableLiveData) this.curDayLiveData.getValue();
    }

    @NotNull
    public final LiveData<StepStat> k0() {
        return this.curDayStat;
    }

    @NotNull
    public final MutableLiveData<Integer> l0() {
        return (MutableLiveData) this.curDayStep.getValue();
    }

    @NotNull
    public final MediatorLiveData<Integer> m0() {
        return (MediatorLiveData) this.dataChangeLiveData.getValue();
    }

    @NotNull
    public final DayExistDataRange n0(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        LocalDate localDatePlusDays = date.plusDays(this.dayDataRange / 2);
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        LocalDate localDate = (LocalDate) RangesKt.coerceAtMost(localDatePlusDays, localDateNow);
        LocalDate localDateMinusDays = localDate.minusDays(this.dayDataRange);
        Intrinsics.checkNotNull(localDateMinusDays);
        Intrinsics.checkNotNull(localDate);
        return new DayExistDataRange(localDateMinusDays, localDate);
    }

    public final MutableLiveData<DayExistDataRange> o0() {
        return (MutableLiveData) this.dayDateRangeLiveData.getValue();
    }

    @NotNull
    public final MutableLiveData<HashMap<LocalDate, List<HealthSingleBarEntry>>> p0() {
        return this.detailLiveData;
    }

    public final MutableLiveData<StepStat> q0() {
        return (MutableLiveData) this.innerCurDayStat.getValue();
    }

    @NotNull
    /* renamed from: r0, reason: from getter */
    public final LocalDate getMaxValidDate() {
        return this.maxValidDate;
    }

    public final com.heytap.health.step.detail.ui.stephistory2.datamanager.c s0() {
        return (com.heytap.health.step.detail.ui.stephistory2.datamanager.c) this.rangeDateDataHandler.getValue();
    }

    public final StepDetailSuspendRepo t0() {
        return (StepDetailSuspendRepo) this.repository.getValue();
    }

    @NotNull
    public final MutableLiveData<ConcurrentHashMap<LocalDate, StepStat>> u0() {
        return this.statListLiveData;
    }

    @NotNull
    /* renamed from: v0, reason: from getter */
    public final LocalDate getStatMinDate() {
        return this.statMinDate;
    }

    public final d8l w0() {
        return (d8l) this.stepDataHandler.getValue();
    }

    @Nullable
    public final Object x0(@NotNull LocalDate localDate, @NotNull LocalDate localDate2, boolean z, @NotNull Continuation<? super StepStat> continuation) {
        return BuildersKt.withContext(Dispatchers.getDefault(), new StepDetailViewModel$getTimeRangeAvgStat$2(this, localDate, localDate2, null), continuation);
    }

    @Nullable
    public final Object z0(@NotNull LocalDate localDate, @NotNull LocalDate localDate2, boolean z, @NotNull Continuation<? super List<StepStat>> continuation) {
        return BuildersKt.withContext(Dispatchers.getDefault(), new StepDetailViewModel$getTimeRangeStatList$2(this, localDate, localDate2, null), continuation);
    }
}
