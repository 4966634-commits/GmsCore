package com.heytap.health.hrv.viewmodel;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalAchievement;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStat;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStatus;
import com.heytap.databaseengine.model.sleepdaystat.SleepDayStat;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.hrv.R$string;
import com.heytap.health.hrv.constant.HrvStatusType;
import com.heytap.health.hrv.model.StressDetailRepository;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gm8;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.z45;
import java.time.LocalDateTime;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000 F2\u00020\u0001:\u0001GB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\tJ\u001d\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\tJ\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR \u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\f0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R \u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\f0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010#R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020'0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010#R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00120!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010#R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00120!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010#R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00170!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010#R\u001a\u00102\u001a\b\u0012\u0004\u0012\u0002000!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010#R\u0016\u00105\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u001d\u00109\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\f068F¢\u0006\u0006\u001a\u0004\b7\u00108R\u001d\u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\f068F¢\u0006\u0006\u001a\u0004\b:\u00108R\u0017\u0010=\u001a\b\u0012\u0004\u0012\u00020'068F¢\u0006\u0006\u001a\u0004\b<\u00108R\u0017\u0010?\u001a\b\u0012\u0004\u0012\u00020\u0012068F¢\u0006\u0006\u001a\u0004\b>\u00108R\u0017\u0010A\u001a\b\u0012\u0004\u0012\u00020\u0012068F¢\u0006\u0006\u001a\u0004\b@\u00108R\u0017\u0010C\u001a\b\u0012\u0004\u0012\u00020\u0017068F¢\u0006\u0006\u001a\u0004\bB\u00108R\u0017\u0010E\u001a\b\u0012\u0004\u0012\u000200068F¢\u0006\u0006\u001a\u0004\bD\u00108¨\u0006H"}, d2 = {"Lcom/heytap/health/hrv/viewmodel/StressDataAnalyzeVM;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "", "startTime", "endTime", "", "B", "(JJ)V", "D", "C", "", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalStatus;", "statusDetail", "y", "(Ljava/util/List;)V", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "", "avgStatus", "M", "(I)V", "currentTime", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalStat;", "stressStat", "Lcom/heytap/databaseengine/model/sleepdaystat/SleepDayStat;", "sleepDayStat", "z", "(JLcom/heytap/databaseengine/model/physicalMental/PhysicalMentalStat;Lcom/heytap/databaseengine/model/sleepdaystat/SleepDayStat;)V", "Lcom/heytap/health/hrv/model/StressDetailRepository;", "j", "Lcom/heytap/health/hrv/model/StressDetailRepository;", "mRepository", "Landroidx/lifecycle/MutableLiveData;", "k", "Landroidx/lifecycle/MutableLiveData;", "_percent", CmcdData.STREAM_TYPE_LIVE, "_counts", "", CmcdData.OBJECT_TYPE_MANIFEST, "_statusAnalyzeContent", "n", "_statusPercent", "o", "_increasePercent", TtmlNode.TAG_P, "_todayStat", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalAchievement;", "q", "_todayAchievement", "r", "Ljava/lang/String;", "ssoid", "Landroidx/lifecycle/LiveData;", "G", "()Landroidx/lifecycle/LiveData;", "percent", ExifInterface.LONGITUDE_EAST, "counts", "H", "statusAnalyzeContent", "I", "statusPercent", UserInfo.SEX_FEMALE, "increasePercent", "L", "todayStat", "K", "todayAchievement", CmcdData.STREAMING_FORMAT_SS, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStressDataAnalyzeVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StressDataAnalyzeVM.kt\ncom/heytap/health/hrv/viewmodel/StressDataAnalyzeVM\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,409:1\n1869#2,2:410\n1869#2,2:412\n*S KotlinDebug\n*F\n+ 1 StressDataAnalyzeVM.kt\ncom/heytap/health/hrv/viewmodel/StressDataAnalyzeVM\n*L\n140#1:410,2\n156#1:412,2\n*E\n"})
/* loaded from: classes10.dex */
public final class StressDataAnalyzeVM extends BaseViewModel {
    public static final int t = 8;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final StressDetailRepository mRepository = new StressDetailRepository();

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<List<Integer>> _percent = new MutableLiveData<>();

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<List<Integer>> _counts = new MutableLiveData<>();

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<String> _statusAnalyzeContent = new MutableLiveData<>();

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Integer> _statusPercent = new MutableLiveData<>();

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Integer> _increasePercent = new MutableLiveData<>();

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<PhysicalMentalStat> _todayStat = new MutableLiveData<>();

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<PhysicalMentalAchievement> _todayAchievement = new MutableLiveData<>();

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public String ssoid;

    public StressDataAnalyzeVM() {
        String ssoid = bm.a().getSsoid();
        Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
        this.ssoid = ssoid;
    }

    private final void B(long startTime, long endTime) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new StressDataAnalyzeVM$fetchDayDetailData$1(this, startTime, endTime, null), 2, null);
    }

    private final void D(long startTime, long endTime) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new StressDataAnalyzeVM$fetchStatData$1(endTime, this, startTime - 86400000, null), 2, null);
    }

    public final void A(long startTime, long endTime) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new StressDataAnalyzeVM$fetchAchievementData$1(this, startTime, endTime, null), 2, null);
    }

    public final void C(long startTime, long endTime) {
        B(startTime, endTime);
        D(startTime, endTime);
        A(startTime, endTime);
    }

    @NotNull
    public final LiveData<List<Integer>> E() {
        return this._counts;
    }

    @NotNull
    public final LiveData<Integer> F() {
        return this._increasePercent;
    }

    @NotNull
    public final LiveData<List<Integer>> G() {
        return this._percent;
    }

    @NotNull
    public final LiveData<String> H() {
        return this._statusAnalyzeContent;
    }

    @NotNull
    public final LiveData<Integer> I() {
        return this._statusPercent;
    }

    @NotNull
    public final LiveData<PhysicalMentalAchievement> K() {
        return this._todayAchievement;
    }

    @NotNull
    public final LiveData<PhysicalMentalStat> L() {
        return this._todayStat;
    }

    public final void M(int avgStatus) {
        if (avgStatus == 0) {
            this._statusPercent.postValue(-1);
        } else {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new StressDataAnalyzeVM$queryAndUpdateRank$1(this, avgStatus, null), 2, null);
        }
    }

    public final void y(List<PhysicalMentalStatus> statusDetail) {
        Iterator<T> it = statusDetail.iterator();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (it.hasNext()) {
            int stressState = ((PhysicalMentalStatus) it.next()).getStressState();
            if (stressState == 1) {
                i4++;
            } else if (stressState == 2) {
                i3++;
            } else if (stressState == 3) {
                i2++;
            } else if (stressState == 4) {
                i++;
            }
        }
        int i5 = i + i2 + i3 + i4;
        int i6 = i5 != 0 ? (i * 100) / i5 : 0;
        int i7 = i5 != 0 ? (i2 * 100) / i5 : 0;
        int i8 = i5 != 0 ? (i3 * 100) / i5 : 0;
        int i9 = i5 != 0 ? (i4 * 100) / i5 : 0;
        this._counts.postValue(CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)}));
        this._percent.postValue(CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9)}));
    }

    public final void z(long currentTime, PhysicalMentalStat stressStat, SleepDayStat sleepDayStat) {
        String string;
        long jCurrentTimeMillis = System.currentTimeMillis();
        gm8.Companion companion = gm8.INSTANCE;
        LocalDateTime localDateTimeH = companion.h(jCurrentTimeMillis);
        int hour = localDateTimeH.getHour();
        Context contextA = jf8.a();
        if (!Intrinsics.areEqual(localDateTimeH.toLocalDate(), companion.h(currentTime).toLocalDate())) {
            int stressState = stressStat.getStressState();
            if (stressState == HrvStatusType.GOOD.getType()) {
                string = contextA.getString(R$string.health_hrv_analyze_description_4);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            } else if (stressState == HrvStatusType.RELAX.getType()) {
                string = contextA.getString(R$string.health_hrv_analyze_description_5);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            } else if (stressState == HrvStatusType.NORMAL.getType()) {
                string = contextA.getString(R$string.health_hrv_analyze_description_6);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            } else if (stressState == HrvStatusType.REST.getType()) {
                string = contextA.getString(R$string.health_hrv_analyze_description_7);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            } else {
                string = contextA.getString(R$string.health_hrv_today_status_analyze_no_date);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            this._statusAnalyzeContent.postValue(string);
            return;
        }
        if (stressStat.getStressState() == HrvStatusType.DEFAULT.getType()) {
            String string2 = contextA.getString(R$string.health_hrv_today_status_analyze_no_date);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            this._statusAnalyzeContent.postValue(string2);
            return;
        }
        f2b.o("StressDataAnalyzeVM", "hour:" + hour);
        String string3 = "";
        if (9 <= hour && hour < 22) {
            int stressState2 = stressStat.getStressState();
            if (stressState2 == HrvStatusType.GOOD.getType()) {
                string3 = contextA.getString(R$string.health_hrv_analyze_description_4);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            } else if (stressState2 == HrvStatusType.RELAX.getType()) {
                string3 = contextA.getString(R$string.health_hrv_analyze_description_5);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            } else if (stressState2 == HrvStatusType.NORMAL.getType()) {
                string3 = contextA.getString(R$string.health_hrv_analyze_description_6);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            } else if (stressState2 == HrvStatusType.REST.getType()) {
                string3 = contextA.getString(R$string.health_hrv_analyze_description_7);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            }
        } else if (22 > hour || hour >= 24) {
            LocalDateTime localDateTimePlusHours = z45.u(z45.n(companion.g(currentTime))).plusHours(10L);
            LocalDateTime localDateTimePlusHours2 = z45.u(z45.n(companion.g(currentTime))).plusHours(10L);
            if (sleepDayStat != null) {
                localDateTimePlusHours = companion.h(sleepDayStat.getSleepInTime());
                localDateTimePlusHours2 = companion.h(sleepDayStat.getSleepOutTime());
            }
            int hour2 = localDateTimePlusHours.getHour();
            int hour3 = localDateTimePlusHours2.getHour();
            if (localDateTimePlusHours.getDayOfYear() != localDateTimePlusHours2.getDayOfYear()) {
                hour2 -= 24;
            }
            if (4 <= hour && hour < 9 && ((4 > hour2 || hour2 >= 9) && (4 > hour3 || hour3 >= 9))) {
                int stressState3 = stressStat.getStressState();
                if (stressState3 == HrvStatusType.GOOD.getType()) {
                    string3 = contextA.getString(R$string.health_hrv_analyze_description_4);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                } else if (stressState3 == HrvStatusType.RELAX.getType()) {
                    string3 = contextA.getString(R$string.health_hrv_analyze_description_5);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                } else if (stressState3 == HrvStatusType.NORMAL.getType()) {
                    string3 = contextA.getString(R$string.health_hrv_analyze_description_6);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                } else if (stressState3 == HrvStatusType.REST.getType()) {
                    string3 = contextA.getString(R$string.health_hrv_analyze_description_7);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                }
            } else if (hour < 0 || hour >= 4 || ((hour2 >= 0 && hour2 < 4) || (hour3 >= 0 && hour3 < 4))) {
                int stressState4 = stressStat.getStressState();
                if (stressState4 == HrvStatusType.GOOD.getType()) {
                    string3 = contextA.getString(R$string.health_hrv_analyze_description_1);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                } else if (stressState4 == HrvStatusType.RELAX.getType()) {
                    string3 = contextA.getString(R$string.health_hrv_analyze_description_2);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                } else if (stressState4 == HrvStatusType.NORMAL.getType()) {
                    string3 = contextA.getString(R$string.health_hrv_analyze_description_3);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                } else if (stressState4 == HrvStatusType.REST.getType()) {
                    string3 = contextA.getString(R$string.health_hrv_analyze_description_3);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                }
            } else {
                String string4 = contextA.getString(R$string.health_hrv_analyze_description_8);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                string3 = string4;
            }
            f2b.o("StressDataAnalyzeVM", "hour:" + hour + " ,startSleepHour:" + hour2 + ", endSleepHour:" + hour3);
        } else {
            string3 = contextA.getString(R$string.health_hrv_analyze_description_8);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        }
        if (string3.length() == 0) {
            string3 = contextA.getString(R$string.health_hrv_today_status_analyze_no_date);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        }
        this._statusAnalyzeContent.postValue(string3);
    }
}
