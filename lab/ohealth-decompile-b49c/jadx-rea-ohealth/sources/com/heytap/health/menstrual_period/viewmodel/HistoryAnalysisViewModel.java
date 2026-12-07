package com.heytap.health.menstrual_period.viewmodel;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.menstrual.data.PeriodCloseStatus;
import com.heytap.health.menstrual_period.data.SymptomType;
import com.heytap.health.menstrual_period.datahandler.CycleDataHandler;
import com.heytap.health.menstrual_period.viewmodel.HistoryAnalysisViewModel;
import com.oplus.aiunit.vision.Cycle;
import com.oplus.aiunit.vision.Period;
import com.oplus.aiunit.vision.SymptomWithTime;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fl4;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.y45;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 b2\u00020\u0001:\u0001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0082@¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ8\u0010\u000f\u001a*\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00040\u000bj\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0004`\u000eH\u0082@¢\u0006\u0004\b\u000f\u0010\u0007J/\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0014\u0010\u0015JM\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u001c\b\u0002\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0004\u0018\u00010\u00162\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0018\u0010\u0019J-\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001b2\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001b¢\u0006\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001b\u0010,\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001b\u00101\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010)\u001a\u0004\b/\u00100R\u001b\u00106\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u0010)\u001a\u0004\b4\u00105R#\u0010<\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004078\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R \u0010>\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00109R#\u0010A\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004078\u0006¢\u0006\f\n\u0004\b?\u00109\u001a\u0004\b@\u0010;R \u0010C\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u00109R\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020D078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u00109R\u001d\u0010L\u001a\b\u0012\u0004\u0012\u00020D0G8\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020D078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u00109R\u001d\u0010Q\u001a\b\u0012\u0004\u0012\u00020D0G8\u0006¢\u0006\f\n\u0004\bO\u0010I\u001a\u0004\bP\u0010KR,\u0010T\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00040R078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u00109RB\u0010W\u001a0\u0012,\u0012*\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0U0\u000bj\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0U`\u000e078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u00109RE\u0010Z\u001a0\u0012,\u0012*\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0U0\u000bj\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0U`\u000e0G8\u0006¢\u0006\f\n\u0004\bX\u0010I\u001a\u0004\bY\u0010KR2\u0010^\u001a \u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\\\u0012\u0004\u0012\u00020D0[0\u0004078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u00109R5\u0010a\u001a \u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\\\u0012\u0004\u0012\u00020D0[0\u00040G8\u0006¢\u0006\f\n\u0004\b_\u0010I\u001a\u0004\b`\u0010K¨\u0006d"}, d2 = {"Lcom/heytap/health/menstrual_period/viewmodel/HistoryAnalysisViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "", "Lcom/oplus/aiunit/vision/xh4;", "S", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cycleList", UserInfo.SEX_FEMALE, "(Ljava/util/List;)Ljava/util/List;", "Ljava/util/HashMap;", "Ljava/time/LocalDate;", "Lcom/oplus/aiunit/vision/tzl;", "Lkotlin/collections/HashMap;", "R", "", "startTime", "endTime", "", "C", "(JJLjava/util/List;)V", "", "symptomMap", ExifInterface.LONGITUDE_EAST, "(JJLjava/util/Map;Ljava/util/List;)V", "date", "Lcom/heytap/health/menstrual_period/data/SymptomType;", "type", "", "Q", "(Ljava/time/LocalDate;Lcom/heytap/health/menstrual_period/data/SymptomType;Ljava/util/List;)Z", "symptomType", "P", "(Lcom/heytap/health/menstrual_period/data/SymptomType;)Z", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "j", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "exceptionHandler", "Lcom/heytap/health/menstrual_period/viewmodel/CycleRepository;", "k", "Lkotlin/Lazy;", "L", "()Lcom/heytap/health/menstrual_period/viewmodel/CycleRepository;", "cycleRepository", "Lcom/heytap/health/menstrual_period/viewmodel/SymptomRepository;", CmcdData.STREAM_TYPE_LIVE, UserInfo.SEX_OTHER, "()Lcom/heytap/health/menstrual_period/viewmodel/SymptomRepository;", "symptomRepository", "Lcom/heytap/health/menstrual_period/datahandler/CycleDataHandler;", CmcdData.OBJECT_TYPE_MANIFEST, "K", "()Lcom/heytap/health/menstrual_period/datahandler/CycleDataHandler;", "cycleDataHandler", "Landroidx/lifecycle/MutableLiveData;", "n", "Landroidx/lifecycle/MutableLiveData;", "G", "()Landroidx/lifecycle/MutableLiveData;", "allCycles", "o", "_historyCyclesWithCurrent", TtmlNode.TAG_P, "M", "historyCyclesWithCurrent", "q", "historyCycles", "", "r", "_avgPeriodDays", "Landroidx/lifecycle/LiveData;", CmcdData.STREAMING_FORMAT_SS, "Landroidx/lifecycle/LiveData;", "I", "()Landroidx/lifecycle/LiveData;", "avgPeriodDays", "t", "_avgCycleDays", "u", "H", "avgCycleDays", "", "v", "allSymptomLiveData", "", "w", "_symptomDateList", "x", "getSymptomDateList", "symptomDateList", "Lkotlin/Triple;", "Lcom/heytap/health/menstrual_period/data/SymptomType$SymptomValueBase;", "y", "_symptomNumList", "z", "N", "symptomNumList", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHistoryAnalysisViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HistoryAnalysisViewModel.kt\ncom/heytap/health/menstrual_period/viewmodel/HistoryAnalysisViewModel\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,250:1\n46#2,4:251\n774#3:255\n865#3:256\n1740#3,3:257\n866#3:260\n1056#3:261\n774#3:262\n865#3:263\n1761#3,3:264\n866#3:267\n1056#3:268\n*S KotlinDebug\n*F\n+ 1 HistoryAnalysisViewModel.kt\ncom/heytap/health/menstrual_period/viewmodel/HistoryAnalysisViewModel\n*L\n32#1:251,4\n87#1:255\n87#1:256\n87#1:257,3\n87#1:260\n88#1:261\n98#1:262\n98#1:263\n98#1:264,3\n98#1:267\n99#1:268\n*E\n"})
/* loaded from: classes10.dex */
public final class HistoryAnalysisViewModel extends BaseViewModel {
    public static final int B = 8;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final CoroutineExceptionHandler exceptionHandler = new c(CoroutineExceptionHandler.INSTANCE);

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy cycleRepository = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.nd9
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HistoryAnalysisViewModel.B();
        }
    });

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy symptomRepository = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.od9
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HistoryAnalysisViewModel.T();
        }
    });

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Lazy cycleDataHandler = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.pd9
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HistoryAnalysisViewModel.A();
        }
    });

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<List<Cycle>> allCycles = new MutableLiveData<>();

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<List<Cycle>> _historyCyclesWithCurrent;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<List<Cycle>> historyCyclesWithCurrent;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<List<Cycle>> historyCycles;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Integer> _avgPeriodDays;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final LiveData<Integer> avgPeriodDays;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Integer> _avgCycleDays;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final LiveData<Integer> avgCycleDays;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Map<LocalDate, List<SymptomWithTime>>> allSymptomLiveData;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<HashMap<LocalDate, List<SymptomType>>> _symptomDateList;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final LiveData<HashMap<LocalDate, List<SymptomType>>> symptomDateList;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<List<Triple<SymptomType, SymptomType.SymptomValueBase, Integer>>> _symptomNumList;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final LiveData<List<Triple<SymptomType, SymptomType.SymptomValueBase, Integer>>> symptomNumList;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 HistoryAnalysisViewModel.kt\ncom/heytap/health/menstrual_period/viewmodel/HistoryAnalysisViewModel\n*L\n1#1,328:1\n88#2:329\n*E\n"})
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((Cycle) t).getStartDate()), Long.valueOf(((Cycle) t2).getStartDate()));
        }
    }

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 HistoryAnalysisViewModel.kt\ncom/heytap/health/menstrual_period/viewmodel/HistoryAnalysisViewModel\n*L\n1#1,48:1\n33#2,2:49\n*E\n"})
    public static final class c extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public c(CoroutineExceptionHandler.Companion companion) {
            super(companion);
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public void handleException(CoroutineContext context, Throwable exception) {
            f2b.h("HistoryAnalysisViewMode", "error!", exception);
        }
    }

    public HistoryAnalysisViewModel() {
        MutableLiveData<List<Cycle>> mutableLiveData = new MutableLiveData<>();
        this._historyCyclesWithCurrent = mutableLiveData;
        this.historyCyclesWithCurrent = mutableLiveData;
        this.historyCycles = new MutableLiveData<>();
        MutableLiveData<Integer> mutableLiveData2 = new MutableLiveData<>();
        this._avgPeriodDays = mutableLiveData2;
        this.avgPeriodDays = mutableLiveData2;
        MutableLiveData<Integer> mutableLiveData3 = new MutableLiveData<>();
        this._avgCycleDays = mutableLiveData3;
        this.avgCycleDays = mutableLiveData3;
        this.allSymptomLiveData = new MutableLiveData<>();
        MutableLiveData<HashMap<LocalDate, List<SymptomType>>> mutableLiveData4 = new MutableLiveData<>();
        this._symptomDateList = mutableLiveData4;
        this.symptomDateList = mutableLiveData4;
        MutableLiveData<List<Triple<SymptomType, SymptomType.SymptomValueBase, Integer>>> mutableLiveData5 = new MutableLiveData<>();
        this._symptomNumList = mutableLiveData5;
        this.symptomNumList = mutableLiveData5;
    }

    public static final CycleDataHandler A() {
        return new CycleDataHandler();
    }

    public static final CycleRepository B() {
        return new CycleRepository();
    }

    public static /* synthetic */ void D(HistoryAnalysisViewModel historyAnalysisViewModel, long j, long j2, List list, int i, Object obj) {
        if ((i & 4) != 0) {
            list = null;
        }
        historyAnalysisViewModel.C(j, j2, list);
    }

    public static final SymptomRepository T() {
        return new SymptomRepository();
    }

    public final void C(long startTime, long endTime, @Nullable List<Cycle> cycleList) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), fw8.a.e().plus(this.exceptionHandler), null, new HistoryAnalysisViewModel$fetchCycleData$1(cycleList, this, startTime, endTime, null), 2, null);
    }

    public final void E(long startTime, long endTime, @Nullable Map<LocalDate, List<SymptomWithTime>> symptomMap, @Nullable List<Cycle> cycleList) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), fw8.a.e().plus(this.exceptionHandler), null, new HistoryAnalysisViewModel$fetchSymptomNumData$1(symptomMap, this, startTime, endTime, cycleList, null), 2, null);
    }

    public final List<Cycle> F(List<Cycle> cycleList) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        for (Object obj : cycleList) {
            Cycle cycle = (Cycle) obj;
            if (cycle.getStartDate() < jCurrentTimeMillis && cycle.getEndDate() < jCurrentTimeMillis) {
                List<Period> listE = cycle.e();
                if (!(listE instanceof Collection) || !listE.isEmpty()) {
                    Iterator<T> it = listE.iterator();
                    while (it.hasNext()) {
                        if (((Period) it.next()).getCloseStatus() != PeriodCloseStatus.PREDICT) {
                        }
                    }
                }
                arrayList.add(obj);
            }
        }
        List<Cycle> listSortedWith = CollectionsKt.sortedWith(arrayList, new b());
        this.historyCycles.postValue(listSortedWith);
        return listSortedWith;
    }

    @NotNull
    public final MutableLiveData<List<Cycle>> G() {
        return this.allCycles;
    }

    @NotNull
    public final LiveData<Integer> H() {
        return this.avgCycleDays;
    }

    @NotNull
    public final LiveData<Integer> I() {
        return this.avgPeriodDays;
    }

    public final CycleDataHandler K() {
        return (CycleDataHandler) this.cycleDataHandler.getValue();
    }

    public final CycleRepository L() {
        return (CycleRepository) this.cycleRepository.getValue();
    }

    @NotNull
    public final MutableLiveData<List<Cycle>> M() {
        return this.historyCyclesWithCurrent;
    }

    @NotNull
    public final LiveData<List<Triple<SymptomType, SymptomType.SymptomValueBase, Integer>>> N() {
        return this.symptomNumList;
    }

    public final SymptomRepository O() {
        return (SymptomRepository) this.symptomRepository.getValue();
    }

    public final boolean P(@NotNull SymptomType symptomType) {
        Intrinsics.checkNotNullParameter(symptomType, "symptomType");
        return (symptomType.getTypeValue() == SymptomType.Type.Sexual || symptomType.getTypeValue() == SymptomType.Type.SecretionForm || symptomType.getTypeValue() == SymptomType.Type.OvulationTest) ? false : true;
    }

    public final boolean Q(@NotNull LocalDate date, @NotNull SymptomType type, @Nullable List<Cycle> cycleList) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(type, "type");
        if (type.getTypeValue() != SymptomType.Type.Flow && type.getTypeValue() != SymptomType.Type.Dysmenorrhea) {
            return true;
        }
        List<Cycle> list = cycleList;
        boolean z = false;
        if (list != null && !list.isEmpty()) {
            long jE = y45.E(date, null, 1, null);
            for (Cycle cycle : cycleList) {
                long startDate = cycle.getStartDate();
                if (jE <= cycle.getEndDate() && startDate <= jE) {
                    Iterator<Period> it = cycle.e().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Period next = it.next();
                            long startDate2 = next.getStartDate();
                            if (jE <= next.getEndDate() && startDate2 <= jE) {
                                z = true;
                                break;
                            }
                        }
                    }
                }
            }
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object R(Continuation<? super HashMap<LocalDate, List<SymptomWithTime>>> continuation) {
        HistoryAnalysisViewModel$query12MonthSymptom$1 historyAnalysisViewModel$query12MonthSymptom$1;
        if (continuation instanceof HistoryAnalysisViewModel$query12MonthSymptom$1) {
            historyAnalysisViewModel$query12MonthSymptom$1 = (HistoryAnalysisViewModel$query12MonthSymptom$1) continuation;
            int i = historyAnalysisViewModel$query12MonthSymptom$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                historyAnalysisViewModel$query12MonthSymptom$1.label = i - Integer.MIN_VALUE;
            } else {
                historyAnalysisViewModel$query12MonthSymptom$1 = new HistoryAnalysisViewModel$query12MonthSymptom$1(this, continuation);
            }
        }
        HistoryAnalysisViewModel$query12MonthSymptom$1 historyAnalysisViewModel$query12MonthSymptom$12 = historyAnalysisViewModel$query12MonthSymptom$1;
        Object objM = historyAnalysisViewModel$query12MonthSymptom$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = historyAnalysisViewModel$query12MonthSymptom$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objM);
            LocalDate localDateMinusMonths = LocalDate.now().minusMonths(12L);
            Intrinsics.checkNotNullExpressionValue(localDateMinusMonths, "minusMonths(...)");
            long jV = y45.v(y45.w(localDateMinusMonths));
            long jCurrentTimeMillis = System.currentTimeMillis();
            SymptomRepository symptomRepositoryO = O();
            historyAnalysisViewModel$query12MonthSymptom$12.J$0 = jV;
            historyAnalysisViewModel$query12MonthSymptom$12.J$1 = jCurrentTimeMillis;
            historyAnalysisViewModel$query12MonthSymptom$12.label = 1;
            objM = symptomRepositoryO.m(jV, jCurrentTimeMillis, historyAnalysisViewModel$query12MonthSymptom$12);
            if (objM == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objM);
        }
        HashMap map = (HashMap) objM;
        this.allSymptomLiveData.postValue(map);
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object S(Continuation<? super List<Cycle>> continuation) {
        HistoryAnalysisViewModel$queryAllCycleData$1 historyAnalysisViewModel$queryAllCycleData$1;
        if (continuation instanceof HistoryAnalysisViewModel$queryAllCycleData$1) {
            historyAnalysisViewModel$queryAllCycleData$1 = (HistoryAnalysisViewModel$queryAllCycleData$1) continuation;
            int i = historyAnalysisViewModel$queryAllCycleData$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                historyAnalysisViewModel$queryAllCycleData$1.label = i - Integer.MIN_VALUE;
            } else {
                historyAnalysisViewModel$queryAllCycleData$1 = new HistoryAnalysisViewModel$queryAllCycleData$1(this, continuation);
            }
        }
        Object objD = historyAnalysisViewModel$queryAllCycleData$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = historyAnalysisViewModel$queryAllCycleData$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objD);
            f2b.c("HistoryAnalysisViewMode", "queryAllCycleData");
            fl4.Companion companion = fl4.INSTANCE;
            int iR = companion.r();
            int iS = companion.s();
            CycleRepository cycleRepositoryL = L();
            historyAnalysisViewModel$queryAllCycleData$1.I$0 = iR;
            historyAnalysisViewModel$queryAllCycleData$1.I$1 = iS;
            historyAnalysisViewModel$queryAllCycleData$1.label = 1;
            objD = cycleRepositoryL.D(iR, iS, historyAnalysisViewModel$queryAllCycleData$1);
            if (objD == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objD);
        }
        List<Cycle> list = (List) objD;
        List<Cycle> listC = K().C(list);
        List<Cycle> listA0 = K().a0(list);
        this.allCycles.postValue(listA0);
        this._historyCyclesWithCurrent.postValue(listA0);
        return listC;
    }
}
