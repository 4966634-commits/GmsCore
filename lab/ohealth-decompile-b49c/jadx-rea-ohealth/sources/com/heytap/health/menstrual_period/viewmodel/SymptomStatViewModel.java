package com.heytap.health.menstrual_period.viewmodel;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.menstrual_period.data.SymptomConfigListData;
import com.heytap.health.menstrual_period.data.SymptomType;
import com.heytap.health.menstrual_period.datahandler.CycleDataHandler;
import com.heytap.health.menstrual_period.viewmodel.SymptomStatViewModel;
import com.oplus.aiunit.vision.SymptomWithTime;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.y45;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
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

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ%\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000bJ8\u0010\u0014\u001a*\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u000fj\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0011`\u0013H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020%0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001d\u0010.\u001a\b\u0012\u0004\u0012\u00020%0)8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R,\u00101\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110/0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010'R\u001a\u00104\u001a\b\u0012\u0004\u0012\u0002020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010'R\u001d\u00107\u001a\b\u0012\u0004\u0012\u0002020)8\u0006¢\u0006\f\n\u0004\b5\u0010+\u001a\u0004\b6\u0010-R2\u0010;\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u000209080/0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010'R5\u0010>\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u000209080/0)8\u0006¢\u0006\f\n\u0004\b<\u0010+\u001a\u0004\b=\u0010-R \u0010@\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00110$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010'R#\u0010C\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00110)8\u0006¢\u0006\f\n\u0004\bA\u0010+\u001a\u0004\bB\u0010-¨\u0006D"}, d2 = {"Lcom/heytap/health/menstrual_period/viewmodel/SymptomStatViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "", "startTime", "endTime", "Lcom/heytap/health/menstrual_period/data/SymptomType$SymptomValueBase;", "valueBase", "", "y", "(JJLcom/heytap/health/menstrual_period/data/SymptomType$SymptomValueBase;)V", "x", "(Lcom/heytap/health/menstrual_period/data/SymptomType$SymptomValueBase;)V", "w", "Ljava/util/HashMap;", "Ljava/time/LocalDate;", "", "Lcom/oplus/aiunit/vision/tzl;", "Lkotlin/collections/HashMap;", "D", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "j", "Ljava/lang/String;", "TAG", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "k", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "exceptionHandler", "Lcom/heytap/health/menstrual_period/viewmodel/SymptomRepository;", CmcdData.STREAM_TYPE_LIVE, "Lkotlin/Lazy;", "C", "()Lcom/heytap/health/menstrual_period/viewmodel/SymptomRepository;", "symptomRepository", "Landroidx/lifecycle/MutableLiveData;", "Lcom/heytap/health/menstrual_period/data/SymptomConfigListData;", CmcdData.OBJECT_TYPE_MANIFEST, "Landroidx/lifecycle/MutableLiveData;", "_symptomsLiveData", "Landroidx/lifecycle/LiveData;", "n", "Landroidx/lifecycle/LiveData;", "getSymptomsLiveData", "()Landroidx/lifecycle/LiveData;", "symptomsLiveData", "", "o", "allSymptomLiveData", "", TtmlNode.TAG_P, "_symptomNum", "q", "B", "symptomNum", "Lkotlin/Pair;", "Lcom/heytap/health/menstrual_period/data/SymptomType;", "r", "_relatedSymptomValueBases", CmcdData.STREAMING_FORMAT_SS, "z", "relatedSymptomValueBases", "t", "_symptomDate", "u", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "symptomDate", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSymptomStatViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SymptomStatViewModel.kt\ncom/heytap/health/menstrual_period/viewmodel/SymptomStatViewModel\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,182:1\n46#2,4:183\n*S KotlinDebug\n*F\n+ 1 SymptomStatViewModel.kt\ncom/heytap/health/menstrual_period/viewmodel/SymptomStatViewModel\n*L\n31#1:183,4\n*E\n"})
/* loaded from: classes10.dex */
public final class SymptomStatViewModel extends BaseViewModel {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "SymptomStatViewModel";

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final CoroutineExceptionHandler exceptionHandler = new a(CoroutineExceptionHandler.INSTANCE, this);

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy symptomRepository = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.fzl
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SymptomStatViewModel.E();
        }
    });

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<SymptomConfigListData> _symptomsLiveData;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final LiveData<SymptomConfigListData> symptomsLiveData;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Map<LocalDate, List<SymptomWithTime>>> allSymptomLiveData;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Integer> _symptomNum;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final LiveData<Integer> symptomNum;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Map<SymptomType.SymptomValueBase, Pair<Integer, SymptomType>>> _relatedSymptomValueBases;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final LiveData<Map<SymptomType.SymptomValueBase, Pair<Integer, SymptomType>>> relatedSymptomValueBases;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<List<LocalDate>> _symptomDate;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final LiveData<List<LocalDate>> symptomDate;

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 SymptomStatViewModel.kt\ncom/heytap/health/menstrual_period/viewmodel/SymptomStatViewModel\n*L\n1#1,48:1\n32#2,2:49\n*E\n"})
    public static final class a extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public final /* synthetic */ SymptomStatViewModel i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(CoroutineExceptionHandler.Companion companion, SymptomStatViewModel symptomStatViewModel) {
            super(companion);
            this.i = symptomStatViewModel;
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public void handleException(CoroutineContext context, Throwable exception) {
            f2b.h(this.i.TAG, "error!", exception);
        }
    }

    public SymptomStatViewModel() {
        MutableLiveData<SymptomConfigListData> mutableLiveData = new MutableLiveData<>();
        this._symptomsLiveData = mutableLiveData;
        this.symptomsLiveData = mutableLiveData;
        this.allSymptomLiveData = new MutableLiveData<>();
        MutableLiveData<Integer> mutableLiveData2 = new MutableLiveData<>();
        this._symptomNum = mutableLiveData2;
        this.symptomNum = mutableLiveData2;
        MutableLiveData<Map<SymptomType.SymptomValueBase, Pair<Integer, SymptomType>>> mutableLiveData3 = new MutableLiveData<>();
        this._relatedSymptomValueBases = mutableLiveData3;
        this.relatedSymptomValueBases = mutableLiveData3;
        MutableLiveData<List<LocalDate>> mutableLiveData4 = new MutableLiveData<>();
        this._symptomDate = mutableLiveData4;
        this.symptomDate = mutableLiveData4;
    }

    private final SymptomRepository C() {
        return (SymptomRepository) this.symptomRepository.getValue();
    }

    public static final SymptomRepository E() {
        return new SymptomRepository();
    }

    @NotNull
    public final LiveData<List<LocalDate>> A() {
        return this.symptomDate;
    }

    @NotNull
    public final LiveData<Integer> B() {
        return this.symptomNum;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object D(Continuation<? super HashMap<LocalDate, List<SymptomWithTime>>> continuation) {
        SymptomStatViewModel$queryAllSymptom$1 symptomStatViewModel$queryAllSymptom$1;
        if (continuation instanceof SymptomStatViewModel$queryAllSymptom$1) {
            symptomStatViewModel$queryAllSymptom$1 = (SymptomStatViewModel$queryAllSymptom$1) continuation;
            int i = symptomStatViewModel$queryAllSymptom$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                symptomStatViewModel$queryAllSymptom$1.label = i - Integer.MIN_VALUE;
            } else {
                symptomStatViewModel$queryAllSymptom$1 = new SymptomStatViewModel$queryAllSymptom$1(this, continuation);
            }
        }
        SymptomStatViewModel$queryAllSymptom$1 symptomStatViewModel$queryAllSymptom$12 = symptomStatViewModel$queryAllSymptom$1;
        Object objM = symptomStatViewModel$queryAllSymptom$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = symptomStatViewModel$queryAllSymptom$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objM);
            LocalDate localDateA = CycleDataHandler.INSTANCE.a();
            Intrinsics.checkNotNullExpressionValue(localDateA, "<get-EARLIEST_DAY>(...)");
            long jE = y45.E(localDateA, null, 1, null);
            long jCurrentTimeMillis = System.currentTimeMillis();
            SymptomRepository symptomRepositoryC = C();
            symptomStatViewModel$queryAllSymptom$12.J$0 = jE;
            symptomStatViewModel$queryAllSymptom$12.J$1 = jCurrentTimeMillis;
            symptomStatViewModel$queryAllSymptom$12.label = 1;
            objM = symptomRepositoryC.m(jE, jCurrentTimeMillis, symptomStatViewModel$queryAllSymptom$12);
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

    public final void w(long startTime, long endTime, @NotNull SymptomType.SymptomValueBase valueBase) {
        Intrinsics.checkNotNullParameter(valueBase, "valueBase");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), fw8.a.e().plus(this.exceptionHandler), null, new SymptomStatViewModel$fetchRelatedSymptom$1(this, startTime, endTime, valueBase, null), 2, null);
    }

    public final void x(@NotNull SymptomType.SymptomValueBase valueBase) {
        Intrinsics.checkNotNullParameter(valueBase, "valueBase");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), fw8.a.e().plus(this.exceptionHandler), null, new SymptomStatViewModel$fetchSymptomDateList$1(this, valueBase, null), 2, null);
    }

    public final void y(long startTime, long endTime, @NotNull SymptomType.SymptomValueBase valueBase) {
        Intrinsics.checkNotNullParameter(valueBase, "valueBase");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), fw8.a.e().plus(this.exceptionHandler), null, new SymptomStatViewModel$fetchSymptomValueBaseNum$1(this, valueBase, startTime, endTime, null), 2, null);
    }

    @NotNull
    public final LiveData<Map<SymptomType.SymptomValueBase, Pair<Integer, SymptomType>>> z() {
        return this.relatedSymptomValueBases;
    }
}
