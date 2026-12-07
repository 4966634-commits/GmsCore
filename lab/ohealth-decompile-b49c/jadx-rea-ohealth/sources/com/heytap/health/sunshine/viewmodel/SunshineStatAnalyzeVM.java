package com.heytap.health.sunshine.viewmodel;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.sunshine.SunshineDetail;
import com.heytap.databaseengine.model.sunshine.SunshineStat;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.sunshine.constant.VitaminLevel;
import com.heytap.health.sunshine.model.SunshineRepository;
import com.oplus.aiunit.vision.AnalyzeData;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.lwl;
import com.oplus.aiunit.vision.z45;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 62\u00020\u0001:\u00017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ3\u0010\u0011\u001a\u00020\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0014\u001a\u00020\r2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001a\u001a\u00020\r2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u001a\u0010\u0015J\u001d\u0010\u001c\u001a\u00020\u001b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ \u0010\u001e\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0082@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\r2\u0006\u0010 \u001a\u00020\rH\u0002¢\u0006\u0004\b!\u0010\"J\u001d\u0010#\u001a\u00020\r2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b#\u0010\u0015J\u001d\u0010$\u001a\u00020\r2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b$\u0010\u0015R\u0014\u0010(\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R&\u0010,\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00040)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020-0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010+R#\u00103\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004008F¢\u0006\u0006\u001a\u0004\b1\u00102R\u0017\u00105\u001a\b\u0012\u0004\u0012\u00020-008F¢\u0006\u0006\u001a\u0004\b4\u00102¨\u00068"}, d2 = {"Lcom/heytap/health/sunshine/viewmodel/SunshineStatAnalyzeVM;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "Lkotlin/Pair;", "", "range", "", "K", "(Lkotlin/Pair;)V", "", "Lcom/heytap/databaseengine/model/sunshine/SunshineStat;", "dayStatList", "", "startDate", "endDate", "dateUnit", "y", "(Ljava/util/List;III)V", "datas", "z", "(Ljava/util/List;)I", "stat", "", "I", "(Lcom/heytap/databaseengine/model/sunshine/SunshineStat;)Z", "D", "Lcom/heytap/health/sunshine/constant/VitaminLevel;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Ljava/util/List;)Lcom/heytap/health/sunshine/constant/VitaminLevel;", "C", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mostLikeTime", UserInfo.SEX_FEMALE, "(I)I", ExifInterface.LONGITUDE_EAST, "B", "Lcom/heytap/health/sunshine/model/SunshineRepository;", "j", "Lcom/heytap/health/sunshine/model/SunshineRepository;", "repository", "Landroidx/lifecycle/MutableLiveData;", "k", "Landroidx/lifecycle/MutableLiveData;", "_viewTimeRange", "Lcom/oplus/aiunit/vision/fa0;", CmcdData.STREAM_TYPE_LIVE, "_analyzeDataLD", "Landroidx/lifecycle/LiveData;", "H", "()Landroidx/lifecycle/LiveData;", "viewTimeRange", "G", "analyzeDataLD", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSunshineStatAnalyzeVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SunshineStatAnalyzeVM.kt\ncom/heytap/health/sunshine/viewmodel/SunshineStatAnalyzeVM\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,280:1\n774#2:281\n865#2,2:282\n1788#2,4:284\n774#2:288\n865#2,2:289\n1563#2:291\n1634#2,3:292\n1869#2,2:295\n1869#2,2:305\n536#3:297\n521#3,6:298\n1#4:304\n216#5,2:307\n*S KotlinDebug\n*F\n+ 1 SunshineStatAnalyzeVM.kt\ncom/heytap/health/sunshine/viewmodel/SunshineStatAnalyzeVM\n*L\n159#1:281\n159#1:282,2\n161#1:284,4\n175#1:288\n175#1:289,2\n183#1:291\n183#1:292,3\n209#1:295,2\n258#1:305,2\n218#1:297\n218#1:298,6\n267#1:307,2\n*E\n"})
/* loaded from: classes11.dex */
public final class SunshineStatAnalyzeVM extends BaseViewModel {
    public static final int n = 8;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final SunshineRepository repository = new SunshineRepository();

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Pair<Long, Long>> _viewTimeRange = new MutableLiveData<>();

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<AnalyzeData> _analyzeDataLD = new MutableLiveData<>();

    public final VitaminLevel A(List<SunshineStat> datas) {
        if (datas.isEmpty()) {
            return VitaminLevel.NONE;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : datas) {
            if (((SunshineStat) obj).getVitaminD() > 0) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return VitaminLevel.NONE;
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(((SunshineStat) it.next()).getVitaminD()));
        }
        int iRoundToInt = MathKt.roundToInt(CollectionsKt.averageOfInt(arrayList2));
        return iRoundToInt < 30 ? VitaminLevel.LOW : iRoundToInt < 80 ? VitaminLevel.MIDDLE : VitaminLevel.ENOUGH;
    }

    public final int B(List<SunshineStat> datas) {
        if (datas.isEmpty()) {
            return Integer.MIN_VALUE;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (SunshineStat sunshineStat : datas) {
            int monthValue = LocalDate.parse(String.valueOf(sunshineStat.getDate()), DateTimeFormatter.ofPattern("yyyyMMdd")).getMonthValue();
            linkedHashMap.put(Integer.valueOf(monthValue), Integer.valueOf(((Number) linkedHashMap.getOrDefault(Integer.valueOf(monthValue), 0)).intValue() + sunshineStat.getTotalDuration()));
        }
        int i = Integer.MIN_VALUE;
        int i2 = Integer.MIN_VALUE;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            int iIntValue2 = ((Number) entry.getValue()).intValue();
            if (iIntValue2 > i2 || (iIntValue2 == i2 && (i == Integer.MIN_VALUE || iIntValue < i))) {
                i2 = iIntValue2;
                i = iIntValue;
            }
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object C(int i, int i2, Continuation<? super Integer> continuation) {
        SunshineStatAnalyzeVM$calMostLikeTime$1 sunshineStatAnalyzeVM$calMostLikeTime$1;
        if (continuation instanceof SunshineStatAnalyzeVM$calMostLikeTime$1) {
            sunshineStatAnalyzeVM$calMostLikeTime$1 = (SunshineStatAnalyzeVM$calMostLikeTime$1) continuation;
            int i3 = sunshineStatAnalyzeVM$calMostLikeTime$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                sunshineStatAnalyzeVM$calMostLikeTime$1.label = i3 - Integer.MIN_VALUE;
            } else {
                sunshineStatAnalyzeVM$calMostLikeTime$1 = new SunshineStatAnalyzeVM$calMostLikeTime$1(this, continuation);
            }
        }
        SunshineStatAnalyzeVM$calMostLikeTime$1 sunshineStatAnalyzeVM$calMostLikeTime$12 = sunshineStatAnalyzeVM$calMostLikeTime$1;
        Object objE = sunshineStatAnalyzeVM$calMostLikeTime$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = sunshineStatAnalyzeVM$calMostLikeTime$12.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objE);
            long jA = h55.a(i);
            long jA2 = (h55.a(i2) + 86400000) - 1;
            SunshineRepository sunshineRepository = this.repository;
            sunshineStatAnalyzeVM$calMostLikeTime$12.I$0 = i;
            sunshineStatAnalyzeVM$calMostLikeTime$12.I$1 = i2;
            sunshineStatAnalyzeVM$calMostLikeTime$12.J$0 = jA;
            sunshineStatAnalyzeVM$calMostLikeTime$12.J$1 = jA2;
            sunshineStatAnalyzeVM$calMostLikeTime$12.label = 1;
            objE = sunshineRepository.e(3, jA, jA2, sunshineStatAnalyzeVM$calMostLikeTime$12);
            if (objE == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objE);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = ((List) objE).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            SunshineDetail sunshineDetail = (SunshineDetail) it.next();
            int hour = z45.u(sunshineDetail.getDataCreatedTimestamp()).getHour();
            if (hour >= 0 && hour < 24) {
                linkedHashMap.put(Boxing.boxInt(hour), Boxing.boxInt(((Number) linkedHashMap.getOrDefault(Boxing.boxInt(hour), Boxing.boxInt(0))).intValue() + sunshineDetail.getSunBathing()));
            }
        }
        Integer num = (Integer) CollectionsKt.maxOrNull((Iterable) linkedHashMap.values());
        int iIntValue = num != null ? num.intValue() : 0;
        if (iIntValue == 0) {
            return Boxing.boxInt(Integer.MIN_VALUE);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((Number) entry.getValue()).intValue() == iIntValue) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        Integer num2 = (Integer) CollectionsKt.minOrNull((Iterable) linkedHashMap2.keySet());
        return Boxing.boxInt(num2 != null ? num2.intValue() : Integer.MIN_VALUE);
    }

    public final int D(List<SunshineStat> datas) {
        ArrayList<SunshineStat> arrayList = new ArrayList();
        for (Object obj : datas) {
            if (((SunshineStat) obj).getSsoid().length() > 0) {
                arrayList.add(obj);
            }
        }
        int i = 0;
        if (arrayList.isEmpty()) {
            return 0;
        }
        for (SunshineStat sunshineStat : arrayList) {
            if (sunshineStat.getTotalDuration() >= sunshineStat.getTargetDuration() && (i = i + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return i;
    }

    public final int E(List<SunshineStat> datas) {
        int totalDuration = 0;
        if (datas.isEmpty()) {
            return 0;
        }
        Iterator<T> it = datas.iterator();
        while (it.hasNext()) {
            totalDuration += ((SunshineStat) it.next()).getTotalDuration();
        }
        return totalDuration;
    }

    public final int F(int mostLikeTime) {
        if (mostLikeTime >= 0 && mostLikeTime < 11) {
            return 1;
        }
        if (11 <= mostLikeTime && mostLikeTime < 14) {
            return 2;
        }
        if (14 > mostLikeTime || mostLikeTime >= 16) {
            return (16 > mostLikeTime || mostLikeTime >= 24) ? 0 : 4;
        }
        return 3;
    }

    @NotNull
    public final LiveData<AnalyzeData> G() {
        return this._analyzeDataLD;
    }

    @NotNull
    public final LiveData<Pair<Long, Long>> H() {
        return this._viewTimeRange;
    }

    public final boolean I(SunshineStat stat) {
        return lwl.a.b(stat);
    }

    public final void K(@NotNull Pair<Long, Long> range) {
        Intrinsics.checkNotNullParameter(range, "range");
        this._viewTimeRange.postValue(range);
    }

    public final void y(@NotNull List<SunshineStat> dayStatList, int startDate, int endDate, int dateUnit) {
        Intrinsics.checkNotNullParameter(dayStatList, "dayStatList");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new SunshineStatAnalyzeVM$analyze$1(dayStatList, this, startDate, endDate, dateUnit, null), 2, null);
    }

    public final int z(List<SunshineStat> datas) {
        return lwl.a.a(datas);
    }
}
