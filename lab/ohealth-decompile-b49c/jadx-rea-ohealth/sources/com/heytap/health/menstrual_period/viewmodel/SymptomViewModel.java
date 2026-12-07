package com.heytap.health.menstrual_period.viewmodel;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.menstrual.inter.MenstrualService;
import com.heytap.health.menstrual_period.data.SymptomType;
import com.heytap.health.menstrual_period.datahandler.SimpleSymptom;
import com.heytap.health.menstrual_period.viewmodel.SymptomViewModel;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.SymptomWithTime;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jln;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.wyl;
import com.oplus.aiunit.vision.xyl;
import com.oplus.aiunit.vision.y45;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 H2\u00020\u0001:\u0001IB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u0003J\r\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u0003J\u0013\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0003J\u001b\u0010\u0015\u001a\u00020\n2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001b\u0010$\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001b\u0010)\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b'\u0010(R\u001b\u0010.\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010!\u001a\u0004\b,\u0010-R\u001b\u00103\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010!\u001a\u0004\b1\u00102R\u001d\u0010:\u001a\b\u0012\u0004\u0012\u000205048\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R/\u0010?\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060;0\u000f8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010\u0011R!\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010!\u001a\u0004\bA\u0010\u0011R'\u0010G\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060C8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bD\u0010!\u001a\u0004\bE\u0010F¨\u0006J"}, d2 = {"Lcom/heytap/health/menstrual_period/viewmodel/SymptomViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "Ljava/time/LocalDate;", "date", "", "Lcom/oplus/aiunit/vision/tzl;", "D", "(Ljava/time/LocalDate;)Ljava/util/List;", "", ExifInterface.LONGITUDE_WEST, "(Ljava/time/LocalDate;)V", "S", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/lifecycle/MutableLiveData;", "G", "()Landroidx/lifecycle/MutableLiveData;", "P", "Lcom/heytap/health/menstrual_period/datahandler/SimpleSymptom;", "changedSymptomList", UserInfo.SEX_OTHER, "(Ljava/util/List;)V", "Lcom/heytap/health/menstrual_period/data/SymptomType;", "symptomType", "N", "(Lcom/heytap/health/menstrual_period/data/SymptomType;)V", "Lkotlinx/coroutines/CoroutineExceptionHandler;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlinx/coroutines/CoroutineExceptionHandler;", "exceptionHandler", "Lcom/heytap/health/menstrual_period/viewmodel/SymptomRepository;", "j", "Lkotlin/Lazy;", "K", "()Lcom/heytap/health/menstrual_period/viewmodel/SymptomRepository;", "repository", "Lcom/oplus/aiunit/vision/xyl;", "k", "M", "()Lcom/oplus/aiunit/vision/xyl;", "symptomDataHandler", "Lcom/heytap/health/menstrual/inter/MenstrualService;", CmcdData.STREAM_TYPE_LIVE, "getService", "()Lcom/heytap/health/menstrual/inter/MenstrualService;", NotificationCompat.CATEGORY_SERVICE, "Lcom/oplus/aiunit/vision/wyl;", CmcdData.OBJECT_TYPE_MANIFEST, "L", "()Lcom/oplus/aiunit/vision/wyl;", "symptomAlarmService", "Landroidx/lifecycle/MediatorLiveData;", "", "n", "Landroidx/lifecycle/MediatorLiveData;", "I", "()Landroidx/lifecycle/MediatorLiveData;", "dataChangeLiveData", "", "o", "Landroidx/lifecycle/MutableLiveData;", ExifInterface.LONGITUDE_EAST, "allSymptomLiveData", TtmlNode.TAG_P, UserInfo.SEX_FEMALE, "cycleCurDate", "Landroidx/compose/runtime/MutableState;", "q", "H", "()Landroidx/compose/runtime/MutableState;", "cycleCurSymptomLiveData", "r", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSymptomViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SymptomViewModel.kt\ncom/heytap/health/menstrual_period/viewmodel/SymptomViewModel\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,163:1\n46#2,4:164\n*S KotlinDebug\n*F\n+ 1 SymptomViewModel.kt\ncom/heytap/health/menstrual_period/viewmodel/SymptomViewModel\n*L\n32#1:164,4\n*E\n"})
/* loaded from: classes10.dex */
public final class SymptomViewModel extends ViewModel {
    public static final int s = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final CoroutineExceptionHandler exceptionHandler = new c(CoroutineExceptionHandler.INSTANCE);

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy repository = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.lzl
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SymptomViewModel.U();
        }
    });

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy symptomDataHandler = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.mzl
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SymptomViewModel.Y();
        }
    });

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy service = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.nzl
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SymptomViewModel.V();
        }
    });

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Lazy symptomAlarmService = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ozl
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SymptomViewModel.X();
        }
    });

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final MediatorLiveData<Integer> dataChangeLiveData = new MediatorLiveData<>();

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Map<LocalDate, List<SymptomWithTime>>> allSymptomLiveData = new MutableLiveData<>();

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final Lazy cycleCurDate = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.pzl
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SymptomViewModel.B();
        }
    });

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Lazy cycleCurSymptomLiveData = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.qzl
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SymptomViewModel.C();
        }
    });

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public b(Function1 function) {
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
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 SymptomViewModel.kt\ncom/heytap/health/menstrual_period/viewmodel/SymptomViewModel\n*L\n1#1,48:1\n33#2,2:49\n*E\n"})
    public static final class c extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public c(CoroutineExceptionHandler.Companion companion) {
            super(companion);
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public void handleException(CoroutineContext context, Throwable exception) {
            f2b.g("SymptomViewModel", "SymptomViewModel " + exception.getMessage());
        }
    }

    public static final MutableLiveData B() {
        return new MutableLiveData(LocalDate.now());
    }

    public static final MutableState C() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<LocalDate> F() {
        return (MutableLiveData) this.cycleCurDate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SymptomRepository K() {
        return (SymptomRepository) this.repository.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final xyl M() {
        return (xyl) this.symptomDataHandler.getValue();
    }

    public static final Unit Q(SymptomViewModel symptomViewModel, Map map) {
        f2b.o("SymptomViewModel", "symptomData has call back:" + map);
        MutableState<List<SymptomWithTime>> mutableStateH = symptomViewModel.H();
        Intrinsics.checkNotNull(map);
        List<SymptomWithTime> listEmptyList = (List) map.get(symptomViewModel.F().getValue());
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        mutableStateH.setValue(listEmptyList);
        return Unit.INSTANCE;
    }

    public static final Unit R(SymptomViewModel symptomViewModel, LocalDate localDate) {
        List<SymptomWithTime> listEmptyList;
        Map<LocalDate, List<SymptomWithTime>> value = symptomViewModel.allSymptomLiveData.getValue();
        f2b.o("SymptomViewModel", "cycle date change:" + localDate + ", change curSymptom:" + (value != null ? value.get(symptomViewModel.F().getValue()) : null));
        MutableState<List<SymptomWithTime>> mutableStateH = symptomViewModel.H();
        Map<LocalDate, List<SymptomWithTime>> value2 = symptomViewModel.allSymptomLiveData.getValue();
        if (value2 == null || (listEmptyList = value2.get(symptomViewModel.F().getValue())) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        mutableStateH.setValue(listEmptyList);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SymptomRepository U() {
        return new SymptomRepository();
    }

    public static final MenstrualService V() {
        return (MenstrualService) u1.c().g(MenstrualService.class);
    }

    public static final wyl X() {
        return new wyl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final xyl Y() {
        return new xyl();
    }

    public final List<SymptomWithTime> D(LocalDate date) {
        Map<LocalDate, List<SymptomWithTime>> value;
        if (date == null || (value = this.allSymptomLiveData.getValue()) == null) {
            return null;
        }
        return value.get(date);
    }

    @NotNull
    public final MutableLiveData<Map<LocalDate, List<SymptomWithTime>>> E() {
        return this.allSymptomLiveData;
    }

    @NotNull
    public final MutableLiveData<LocalDate> G() {
        return F();
    }

    @NotNull
    public final MutableState<List<SymptomWithTime>> H() {
        return (MutableState) this.cycleCurSymptomLiveData.getValue();
    }

    @NotNull
    public final MediatorLiveData<Integer> I() {
        return this.dataChangeLiveData;
    }

    public final wyl L() {
        return (wyl) this.symptomAlarmService.getValue();
    }

    public final void N(@NotNull SymptomType symptomType) {
        Intrinsics.checkNotNullParameter(symptomType, "symptomType");
        f2b.o("SymptomViewModel", "insertPeriodSymptom curZone:" + y45.c() + Consistents.SPLIT_DOS + symptomType);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.exceptionHandler, null, new SymptomViewModel$insertPeriodSymptom$1(this, symptomType, null), 2, null);
    }

    public final void O(@NotNull List<SimpleSymptom> changedSymptomList) {
        Intrinsics.checkNotNullParameter(changedSymptomList, "changedSymptomList");
        f2b.o("SymptomViewModel", "insertUnPeriodSymptoms curZone:" + y45.c() + ", :" + changedSymptomList);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.exceptionHandler, null, new SymptomViewModel$insertUnPeriodSymptoms$1(this, changedSymptomList, null), 2, null);
    }

    public final void P() {
        if (this.dataChangeLiveData.getValue() != null) {
            f2b.o("SymptomViewModel", "has already prefetch data, do nothing");
            return;
        }
        this.dataChangeLiveData.postValue(1);
        this.dataChangeLiveData.addSource(this.allSymptomLiveData, new b(new Function1() { // from class: com.oplus.aiunit.vision.rzl
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SymptomViewModel.Q(this.i, (Map) obj);
            }
        }));
        this.dataChangeLiveData.addSource(F(), new b(new Function1() { // from class: com.oplus.aiunit.vision.szl
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SymptomViewModel.R(this.i, (LocalDate) obj);
            }
        }));
    }

    public final void S() {
        SymptomRepository symptomRepositoryK = K();
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        symptomRepositoryK.n(0L, y45.i(localDateNow), this.allSymptomLiveData);
    }

    public final void T() {
        LocalDate value = F().getValue();
        if (value == null) {
            value = LocalDate.now();
        }
        f2b.o("SymptomViewModel", "queryCurDaySymptom:" + value + ", caller:" + jln.a());
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.exceptionHandler, null, new SymptomViewModel$queryCurDaySymptom$1(this, value, null), 2, null);
    }

    public final void W(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        f2b.o("SymptomViewModel", "switchCycleDate:" + date);
        F().setValue(date);
    }
}
