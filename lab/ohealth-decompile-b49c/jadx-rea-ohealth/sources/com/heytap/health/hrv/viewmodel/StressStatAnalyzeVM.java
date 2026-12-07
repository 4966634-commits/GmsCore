package com.heytap.health.hrv.viewmodel;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalAchievement;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStat;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.hrv.constant.HrvConstant;
import com.heytap.health.hrv.model.StressDetailRepository;
import com.oplus.aiunit.vision.AnalyzeData;
import com.oplus.aiunit.vision.MenstrualCycleData;
import com.oplus.aiunit.vision.StressDetailData;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.h55;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 C2\u00020\u0001:\u0001DB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ3\u0010\u0011\u001a\u00020\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0015\u001a\u00020\u00072\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0015\u0010\u0016J;\u0010\u0019\u001a\u00020\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005¢\u0006\u0004\b\u0019\u0010\u001aJ*\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c0\u00042\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0082@¢\u0006\u0004\b\u001d\u0010\u001eJ)\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00042\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010!\u001a\u00020\r2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b!\u0010\"J\u001d\u0010#\u001a\u00020\r2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b#\u0010\"J\u0017\u0010'\u001a\u00020&2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b'\u0010(R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R&\u00100\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00040-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001a\u00103\u001a\b\u0012\u0004\u0012\u0002010-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010/R \u00105\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0\n0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010/R\u001d\u0010:\u001a\b\u0012\u0004\u0012\u0002060-8\u0006¢\u0006\f\n\u0004\b7\u0010/\u001a\u0004\b8\u00109R#\u0010>\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00040;8F¢\u0006\u0006\u001a\u0004\b<\u0010=R\u0017\u0010@\u001a\b\u0012\u0004\u0012\u0002010;8F¢\u0006\u0006\u001a\u0004\b?\u0010=R\u001d\u0010B\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0\n0;8F¢\u0006\u0006\u001a\u0004\bA\u0010=¨\u0006E"}, d2 = {"Lcom/heytap/health/hrv/viewmodel/StressStatAnalyzeVM;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "Lkotlin/Pair;", "", "range", "", "H", "(Lkotlin/Pair;)V", "", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalStat;", "dayStatList", "", "startDate", "endDate", "dateUnit", "v", "(Ljava/util/List;III)V", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalAchievement;", "achList", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Ljava/util/List;II)V", "startTime", "endTime", "w", "(Ljava/util/List;IIJJ)V", "datas", "Lcom/oplus/aiunit/vision/ykl;", "G", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "z", "(Ljava/util/List;)Lkotlin/Pair;", "x", "(Ljava/util/List;)I", "y", "Ljava/time/LocalDate;", "date", "", UserInfo.SEX_FEMALE, "(Ljava/time/LocalDate;)Z", "Lcom/heytap/health/hrv/model/StressDetailRepository;", "j", "Lcom/heytap/health/hrv/model/StressDetailRepository;", "mRepository", "Landroidx/lifecycle/MutableLiveData;", "k", "Landroidx/lifecycle/MutableLiveData;", "_viewTimeRange", "Lcom/oplus/aiunit/vision/ga0;", CmcdData.STREAM_TYPE_LIVE, "_analyzeDataLD", CmcdData.OBJECT_TYPE_MANIFEST, "_achievementList", "Lcom/oplus/aiunit/vision/wvb;", "n", "D", "()Landroidx/lifecycle/MutableLiveData;", "menstrualLD", "Landroidx/lifecycle/LiveData;", ExifInterface.LONGITUDE_EAST, "()Landroidx/lifecycle/LiveData;", "viewTimeRange", "C", "analyzeDataLD", "B", "achievementList", "o", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStressStatAnalyzeVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StressStatAnalyzeVM.kt\ncom/heytap/health/hrv/viewmodel/StressStatAnalyzeVM\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,353:1\n774#2:354\n865#2,2:355\n1869#2,2:357\n1869#2,2:359\n774#2:361\n865#2,2:362\n774#2:364\n865#2,2:365\n774#2:367\n865#2,2:368\n774#2:370\n865#2,2:371\n1563#2:373\n1634#2,3:374\n*S KotlinDebug\n*F\n+ 1 StressStatAnalyzeVM.kt\ncom/heytap/health/hrv/viewmodel/StressStatAnalyzeVM\n*L\n151#1:354\n151#1:355,2\n153#1:357,2\n180#1:359,2\n206#1:361\n206#1:362,2\n254#1:364\n254#1:365,2\n256#1:367\n256#1:368,2\n259#1:370\n259#1:371,2\n261#1:373\n261#1:374,3\n*E\n"})
/* loaded from: classes10.dex */
public final class StressStatAnalyzeVM extends BaseViewModel {
    public static final int p = 8;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final StressDetailRepository mRepository = new StressDetailRepository();

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Pair<Long, Long>> _viewTimeRange = new MutableLiveData<>();

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<AnalyzeData> _analyzeDataLD = new MutableLiveData<>();

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<List<Boolean>> _achievementList = new MutableLiveData<>();

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<MenstrualCycleData> menstrualLD = new MutableLiveData<>();

    public final void A(@NotNull List<PhysicalMentalAchievement> achList, int startDate, int endDate) {
        Intrinsics.checkNotNullParameter(achList, "achList");
        int i = h55.i(System.currentTimeMillis());
        ArrayList arrayList = new ArrayList();
        for (Object obj : achList) {
            int date = ((PhysicalMentalAchievement) obj).getDate();
            if (startDate <= date && date <= endDate) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            PhysicalMentalAchievement physicalMentalAchievement = (PhysicalMentalAchievement) obj2;
            if (physicalMentalAchievement.getLevel() == HrvConstant.AchievementLevel.PERFECT.getValue() || physicalMentalAchievement.getLevel() == HrvConstant.AchievementLevel.GOOD.getValue()) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : arrayList2) {
            if (((PhysicalMentalAchievement) obj3).getDate() != i || LocalDateTime.now().getHour() >= 22) {
                arrayList3.add(obj3);
            }
        }
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            arrayList4.add(Boolean.valueOf(((PhysicalMentalAchievement) it.next()).getLevel() == HrvConstant.AchievementLevel.PERFECT.getValue()));
        }
        f2b.o("StressStatAnalyzeVM", "countAchievement: " + arrayList4);
        this._achievementList.postValue(arrayList4);
    }

    @NotNull
    public final LiveData<List<Boolean>> B() {
        return this._achievementList;
    }

    @NotNull
    public final LiveData<AnalyzeData> C() {
        return this._analyzeDataLD;
    }

    @NotNull
    public final MutableLiveData<MenstrualCycleData> D() {
        return this.menstrualLD;
    }

    @NotNull
    public final LiveData<Pair<Long, Long>> E() {
        return this._viewTimeRange;
    }

    public final boolean F(LocalDate date) {
        return date.getDayOfWeek() == DayOfWeek.SATURDAY || date.getDayOfWeek() == DayOfWeek.SUNDAY;
    }

    public final Object G(List<PhysicalMentalStat> list, Continuation<? super Pair<StressDetailData, StressDetailData>> continuation) {
        PhysicalMentalStat physicalMentalStat = new PhysicalMentalStat(null, 0, null, null, 0, 0, 0, 0, Integer.MAX_VALUE, 0L, 0, 0L, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16776959, null);
        PhysicalMentalStat physicalMentalStat2 = new PhysicalMentalStat(null, 0, null, null, 0, 0, 0, 0, 0, 0L, Integer.MIN_VALUE, 0L, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16776191, null);
        ArrayList<PhysicalMentalStat> arrayList = new ArrayList();
        for (Object obj : list) {
            if (((PhysicalMentalStat) obj).getAvgStress() > 0) {
                arrayList.add(obj);
            }
        }
        for (PhysicalMentalStat physicalMentalStat3 : arrayList) {
            if (physicalMentalStat.getMinStress() >= physicalMentalStat3.getMinStress() && physicalMentalStat.getMinStressTimestamp() < physicalMentalStat3.getMinStressTimestamp()) {
                physicalMentalStat = physicalMentalStat3;
            }
            if (physicalMentalStat2.getMaxStress() <= physicalMentalStat3.getMaxStress() && physicalMentalStat2.getMaxStressTimestamp() < physicalMentalStat3.getMaxStressTimestamp()) {
                physicalMentalStat2 = physicalMentalStat3;
            }
        }
        return new Pair(new StressDetailData(physicalMentalStat2.getMaxStressTimestamp(), physicalMentalStat2.getMaxStress()), new StressDetailData(physicalMentalStat.getMinStressTimestamp(), physicalMentalStat.getMinStress()));
    }

    public final void H(@NotNull Pair<Long, Long> range) {
        Intrinsics.checkNotNullParameter(range, "range");
        this._viewTimeRange.postValue(range);
    }

    public final void v(@NotNull List<PhysicalMentalStat> dayStatList, int startDate, int endDate, int dateUnit) {
        Intrinsics.checkNotNullParameter(dayStatList, "dayStatList");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new StressStatAnalyzeVM$analyze$1(dayStatList, this, dateUnit, startDate, endDate, null), 2, null);
    }

    public final void w(@NotNull List<PhysicalMentalStat> dayStatList, int startDate, int endDate, long startTime, long endTime) {
        Intrinsics.checkNotNullParameter(dayStatList, "dayStatList");
        f2b.o("StressStatAnalyzeVM", "analyzeMenstrualCycle start:" + dayStatList.size() + ", startDate:" + startDate + ", endDate:" + endDate + ", startTime:" + startTime + ", endTime:" + endTime);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new StressStatAnalyzeVM$analyzeMenstrualCycle$1(this, startTime, endTime, dayStatList, startDate, endDate, null), 2, null);
    }

    public final int x(List<PhysicalMentalStat> datas) {
        int avgStress = 0;
        if (datas.isEmpty()) {
            return 0;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : datas) {
            if (((PhysicalMentalStat) obj).getAvgStress() > 0) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return 0;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            avgStress += ((PhysicalMentalStat) it.next()).getAvgStress();
        }
        return avgStress / arrayList.size();
    }

    public final int y(List<PhysicalMentalStat> datas) {
        Iterator<T> it = datas.iterator();
        int stressReminder = 0;
        while (it.hasNext()) {
            stressReminder += ((PhysicalMentalStat) it.next()).getStressReminder();
        }
        return stressReminder;
    }

    public final Pair<Integer, Integer> z(List<PhysicalMentalStat> datas) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (PhysicalMentalStat physicalMentalStat : datas) {
            LocalDate localDate = LocalDate.parse(String.valueOf(physicalMentalStat.getDate()), DateTimeFormatter.ofPattern("yyyyMMdd"));
            Intrinsics.checkNotNull(localDate);
            if (F(localDate)) {
                arrayList2.add(physicalMentalStat);
            } else {
                arrayList.add(physicalMentalStat);
            }
        }
        return new Pair<>(Integer.valueOf(x(arrayList)), Integer.valueOf(x(arrayList2)));
    }
}
