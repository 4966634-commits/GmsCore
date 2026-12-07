package com.heytap.health.hrv.model;

import android.text.TextUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.SportDataStat;
import com.heytap.databaseengine.model.UserPreference;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalAchievement;
import com.heytap.databaseengine.option.DataInsertOption;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.hrv.service.SkipDay;
import com.heytap.health.network.core.BaseResponse;
import com.oplus.aiunit.vision.ek9;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g9o;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.nl0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.qeh;
import com.oplus.aiunit.vision.uz4;
import com.oplus.aiunit.vision.v2b;
import com.oplus.aiunit.vision.z35;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0010!\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 <2\u00020\u0001:\u0002<=B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\bJ:\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006H\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J.\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012JP\u0010\u0016\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0004\u0012\u00020\u00060\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0086@¢\u0006\u0004\b\u0016\u0010\u0017J:\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u001a0\u00182\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0086@¢\u0006\u0004\b\u001b\u0010\u0012J\u0018\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u001d\u0010\u001eJ(\u0010!\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u0004H\u0086@¢\u0006\u0004\b!\u0010\"J2\u0010&\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u001a0\u00152\u0006\u0010#\u001a\u00020\u00192\u0006\u0010$\u001a\u00020\u0019H\u0086@¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0006H\u0002¢\u0006\u0004\b(\u0010)J%\u0010,\u001a\u00020+2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001a2\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b,\u0010-Jo\u00105\u001a\u00020+2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020.0\u001a2\u0018\u00100\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u001a0\u00182\u0006\u00101\u001a\u00020\u00042\u0006\u00102\u001a\u00020\u00042\u0006\u00103\u001a\u00020\u00042\u0006\u00104\u001a\u00020\u00042\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001a2\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b5\u00106J \u00107\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b7\u00108J.\u00109\u001a\b\u0012\u0004\u0012\u00020.0\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0082@¢\u0006\u0004\b9\u0010\u0012J\u0017\u0010:\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b:\u0010;¨\u0006>"}, d2 = {"Lcom/heytap/health/hrv/model/AchievementRepository;", "", "<init>", "()V", "", "ssoid", "Lcom/heytap/health/hrv/model/AchievementRepository$a;", "q", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "startTime", "endTime", "goals", "", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalAchievement;", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;JJLcom/heytap/health/hrv/model/AchievementRepository$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "applyLiveGoalsToToday", "Lkotlin/Pair;", "j", "(Ljava/lang/String;JJLcom/heytap/health/hrv/model/AchievementRepository$a;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "", "", "e", "physicalMentalAchievement", TtmlNode.TAG_P, "(Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalAchievement;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "key", "defValue", "n", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startDate", "endDate", "Lcom/heytap/health/hrv/service/SkipDay;", "r", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "()Lcom/heytap/health/hrv/model/AchievementRepository$a;", "details", "", "g", "(Ljava/util/List;Lcom/heytap/health/hrv/model/AchievementRepository$a;)V", "Lcom/heytap/databaseengine/model/SportDataStat;", "dailyActivityDataStatList", "detailMap", "relaxGoal", "regularEarlyBedtime", "sunshineDuration", "newGoalSetting", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Z)V", CmcdData.STREAMING_FORMAT_SS, "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "t", "o", "(Ljava/lang/String;)Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAchievementRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AchievementRepository.kt\ncom/heytap/health/hrv/model/AchievementRepository\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,490:1\n1869#2,2:491\n1869#2,2:493\n1869#2:495\n1869#2,2:496\n1870#2:498\n1869#2,2:499\n1563#2:501\n1634#2,3:502\n1563#2:505\n1634#2,3:506\n1563#2:509\n1634#2,3:510\n1869#2,2:514\n1#3:513\n*S KotlinDebug\n*F\n+ 1 AchievementRepository.kt\ncom/heytap/health/hrv/model/AchievementRepository\n*L\n211#1:491,2\n244#1:493,2\n304#1:495\n309#1:496,2\n304#1:498\n366#1:499,2\n380#1:501\n380#1:502,3\n402#1:505\n402#1:506,3\n430#1:509\n430#1:510,3\n460#1:514,2\n*E\n"})
/* loaded from: classes10.dex */
public final class AchievementRepository {

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0016\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0012\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/heytap/health/hrv/model/AchievementRepository$a;", "", "", "relaxGoal", "regularEarlyBedtime", "sunshineDuration", "newGoalSetting", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "c", "b", "d", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.hrv.model.AchievementRepository$a, reason: from toString */
    public static final /* data */ class AchievementGoals {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String relaxGoal;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String regularEarlyBedtime;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String sunshineDuration;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String newGoalSetting;

        public AchievementGoals(@NotNull String relaxGoal, @NotNull String regularEarlyBedtime, @NotNull String sunshineDuration, @NotNull String newGoalSetting) {
            Intrinsics.checkNotNullParameter(relaxGoal, "relaxGoal");
            Intrinsics.checkNotNullParameter(regularEarlyBedtime, "regularEarlyBedtime");
            Intrinsics.checkNotNullParameter(sunshineDuration, "sunshineDuration");
            Intrinsics.checkNotNullParameter(newGoalSetting, "newGoalSetting");
            this.relaxGoal = relaxGoal;
            this.regularEarlyBedtime = regularEarlyBedtime;
            this.sunshineDuration = sunshineDuration;
            this.newGoalSetting = newGoalSetting;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getNewGoalSetting() {
            return this.newGoalSetting;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getRegularEarlyBedtime() {
            return this.regularEarlyBedtime;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getRelaxGoal() {
            return this.relaxGoal;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getSunshineDuration() {
            return this.sunshineDuration;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AchievementGoals)) {
                return false;
            }
            AchievementGoals achievementGoals = (AchievementGoals) other;
            return Intrinsics.areEqual(this.relaxGoal, achievementGoals.relaxGoal) && Intrinsics.areEqual(this.regularEarlyBedtime, achievementGoals.regularEarlyBedtime) && Intrinsics.areEqual(this.sunshineDuration, achievementGoals.sunshineDuration) && Intrinsics.areEqual(this.newGoalSetting, achievementGoals.newGoalSetting);
        }

        public int hashCode() {
            return (((((this.relaxGoal.hashCode() * 31) + this.regularEarlyBedtime.hashCode()) * 31) + this.sunshineDuration.hashCode()) * 31) + this.newGoalSetting.hashCode();
        }

        @NotNull
        public String toString() {
            return "AchievementGoals(relaxGoal=" + this.relaxGoal + ", regularEarlyBedtime=" + this.regularEarlyBedtime + ", sunshineDuration=" + this.sunshineDuration + ", newGoalSetting=" + this.newGoalSetting + ")";
        }
    }

    public static /* synthetic */ Object i(AchievementRepository achievementRepository, String str, long j, long j2, AchievementGoals achievementGoals, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            achievementGoals = null;
        }
        return achievementRepository.h(str, j, j2, achievementGoals, continuation);
    }

    public static /* synthetic */ Object k(AchievementRepository achievementRepository, String str, long j, long j2, AchievementGoals achievementGoals, boolean z, Continuation continuation, int i, Object obj) {
        return achievementRepository.j(str, j, j2, (i & 8) != 0 ? null : achievementGoals, (i & 16) != 0 ? true : z, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(@NotNull String str, long j, long j2, @NotNull Continuation<? super Map<Integer, List<PhysicalMentalAchievement>>> continuation) {
        AchievementRepository$achievementData$1 achievementRepository$achievementData$1;
        Map map;
        if (continuation instanceof AchievementRepository$achievementData$1) {
            achievementRepository$achievementData$1 = (AchievementRepository$achievementData$1) continuation;
            int i = achievementRepository$achievementData$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                achievementRepository$achievementData$1.label = i - Integer.MIN_VALUE;
            } else {
                achievementRepository$achievementData$1 = new AchievementRepository$achievementData$1(this, continuation);
            }
        }
        Object obj = achievementRepository$achievementData$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = achievementRepository$achievementData$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            DataReadOption dataReadOption = new DataReadOption();
            dataReadOption.setSsoid(str);
            dataReadOption.setStartTime(j);
            dataReadOption.setEndTime(j2);
            dataReadOption.setDataTable(1075);
            dataReadOption.setGroupUnitType(4);
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            achievementRepository$achievementData$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            achievementRepository$achievementData$1.L$1 = linkedHashMap;
            achievementRepository$achievementData$1.L$2 = SpillingKt.nullOutSpilledVariable(dataReadOption);
            achievementRepository$achievementData$1.J$0 = j;
            achievementRepository$achievementData$1.J$1 = j2;
            achievementRepository$achievementData$1.label = 1;
            Object objC = qeh.c(sportHealthData, achievementRepository$achievementData$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
            map = linkedHashMap;
            obj = objC;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            map = (Map) achievementRepository$achievementData$1.L$1;
            ResultKt.throwOnFailure(obj);
        }
        CommonBackBean commonBackBean = (CommonBackBean) obj;
        if (commonBackBean.getErrorCode() != 0) {
            f2b.g("AchievementRepository", "fetchAchievementData failed errorCode: " + commonBackBean.getErrorCode());
            return map;
        }
        Object obj2 = commonBackBean.getObj();
        List<PhysicalMentalAchievement> list = obj2 instanceof List ? (List) obj2 : null;
        if (list != null) {
            for (PhysicalMentalAchievement physicalMentalAchievement : list) {
                List list2 = (List) map.get(Boxing.boxInt(physicalMentalAchievement.getDate()));
                if (list2 == null || list2.isEmpty()) {
                    map.put(Boxing.boxInt(physicalMentalAchievement.getDate()), CollectionsKt.mutableListOf(physicalMentalAchievement));
                } else {
                    PhysicalMentalAchievement physicalMentalAchievement2 = (PhysicalMentalAchievement) list2.get(0);
                    if (z35.h(physicalMentalAchievement) && !z35.h(physicalMentalAchievement2)) {
                        list2.set(0, physicalMentalAchievement);
                    } else if (physicalMentalAchievement.getStatsVersion() > physicalMentalAchievement2.getStatsVersion()) {
                        list2.set(0, physicalMentalAchievement);
                    } else if (physicalMentalAchievement.getLevel() > physicalMentalAchievement2.getLevel()) {
                        list2.set(0, physicalMentalAchievement);
                    }
                }
            }
        }
        f2b.c("AchievementRepository", "fetchAchievementData data: " + map.values());
        v2b.e("AchievementRepository", "fetchAchievementData data: " + map.values());
        return map;
    }

    public final AchievementGoals f() {
        return new AchievementGoals("1", "1380", "20", "1,3,4,7,8");
    }

    public final void g(List<PhysicalMentalAchievement> details, AchievementGoals goals) {
        Integer intOrNull = StringsKt.toIntOrNull(goals.getRelaxGoal());
        int iIntValue = (intOrNull != null ? intOrNull.intValue() : Integer.parseInt("1")) * 60;
        Integer intOrNull2 = StringsKt.toIntOrNull(goals.getSunshineDuration());
        int iIntValue2 = intOrNull2 != null ? intOrNull2.intValue() : Integer.parseInt("20");
        Integer intOrNull3 = StringsKt.toIntOrNull(goals.getRegularEarlyBedtime());
        int iIntValue3 = intOrNull3 != null ? intOrNull3.intValue() : Integer.parseInt("1380");
        Pair<Boolean, Boolean> pairB = g9o.a.b();
        for (PhysicalMentalAchievement physicalMentalAchievement : details) {
            if (physicalMentalAchievement.getRelaxDurationGoal() <= 0) {
                physicalMentalAchievement.setRelaxDurationGoal(iIntValue);
            }
            if (physicalMentalAchievement.getSunshineGoal() <= 0) {
                physicalMentalAchievement.setSunshineGoal(iIntValue2);
            }
            if (physicalMentalAchievement.getRegularBedTimeGoal() <= 0) {
                physicalMentalAchievement.setRegularBedTimeGoal(iIntValue3);
            }
            if (pairB.getSecond().booleanValue() && TextUtils.isEmpty(physicalMentalAchievement.getTargetItemDisplay())) {
                physicalMentalAchievement.setStatsVersion(1);
                physicalMentalAchievement.setTargetItemDisplay(goals.getNewGoalSetting());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(@NotNull String str, long j, long j2, @Nullable AchievementGoals achievementGoals, @NotNull Continuation<? super List<PhysicalMentalAchievement>> continuation) {
        AchievementRepository$fetchData$1 achievementRepository$fetchData$1;
        if (continuation instanceof AchievementRepository$fetchData$1) {
            achievementRepository$fetchData$1 = (AchievementRepository$fetchData$1) continuation;
            int i = achievementRepository$fetchData$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                achievementRepository$fetchData$1.label = i - Integer.MIN_VALUE;
            } else {
                achievementRepository$fetchData$1 = new AchievementRepository$fetchData$1(this, continuation);
            }
        }
        AchievementRepository$fetchData$1 achievementRepository$fetchData$12 = achievementRepository$fetchData$1;
        Object objK = achievementRepository$fetchData$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = achievementRepository$fetchData$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objK);
            achievementRepository$fetchData$12.L$0 = SpillingKt.nullOutSpilledVariable(str);
            achievementRepository$fetchData$12.L$1 = SpillingKt.nullOutSpilledVariable(achievementGoals);
            achievementRepository$fetchData$12.J$0 = j;
            achievementRepository$fetchData$12.J$1 = j2;
            achievementRepository$fetchData$12.label = 1;
            objK = k(this, str, j, j2, achievementGoals, false, achievementRepository$fetchData$12, 16, null);
            if (objK == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objK);
        }
        return ((Pair) objK).getFirst();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(@NotNull String str, long j, long j2, @Nullable AchievementGoals achievementGoals, boolean z, @NotNull Continuation<? super Pair<? extends List<PhysicalMentalAchievement>, AchievementGoals>> continuation) {
        AchievementRepository$fetchDataWithGoals$1 achievementRepository$fetchDataWithGoals$1;
        List<PhysicalMentalAchievement> list;
        long j3;
        long j4 = j2;
        if (continuation instanceof AchievementRepository$fetchDataWithGoals$1) {
            achievementRepository$fetchDataWithGoals$1 = (AchievementRepository$fetchDataWithGoals$1) continuation;
            int i = achievementRepository$fetchDataWithGoals$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                achievementRepository$fetchDataWithGoals$1.label = i - Integer.MIN_VALUE;
            } else {
                achievementRepository$fetchDataWithGoals$1 = new AchievementRepository$fetchDataWithGoals$1(this, continuation);
            }
        }
        AchievementRepository$fetchDataWithGoals$1 achievementRepository$fetchDataWithGoals$12 = achievementRepository$fetchDataWithGoals$1;
        Object objCoroutineScope = achievementRepository$fetchDataWithGoals$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = achievementRepository$fetchDataWithGoals$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objCoroutineScope);
            f2b.o("AchievementRepository", "fetchAchievementData , startTime = " + op9.d(j, "yyyMMMdd HH:mm") + ", endTime = " + op9.d(j4, "yyyMMMdd HH:mm"));
            ArrayList arrayList = new ArrayList();
            AchievementRepository$fetchDataWithGoals$resolvedGoals$1 achievementRepository$fetchDataWithGoals$resolvedGoals$1 = new AchievementRepository$fetchDataWithGoals$resolvedGoals$1(achievementGoals, this, arrayList, z, str, j, j4, null);
            achievementRepository$fetchDataWithGoals$12.L$0 = SpillingKt.nullOutSpilledVariable(str);
            achievementRepository$fetchDataWithGoals$12.L$1 = SpillingKt.nullOutSpilledVariable(achievementGoals);
            achievementRepository$fetchDataWithGoals$12.L$2 = arrayList;
            achievementRepository$fetchDataWithGoals$12.J$0 = j;
            achievementRepository$fetchDataWithGoals$12.J$1 = j4;
            achievementRepository$fetchDataWithGoals$12.Z$0 = z;
            achievementRepository$fetchDataWithGoals$12.label = 1;
            objCoroutineScope = CoroutineScopeKt.coroutineScope(achievementRepository$fetchDataWithGoals$resolvedGoals$1, achievementRepository$fetchDataWithGoals$12);
            if (objCoroutineScope == coroutine_suspended) {
                return coroutine_suspended;
            }
            list = arrayList;
            j3 = j;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j5 = achievementRepository$fetchDataWithGoals$12.J$1;
            j3 = achievementRepository$fetchDataWithGoals$12.J$0;
            list = (List) achievementRepository$fetchDataWithGoals$12.L$2;
            ResultKt.throwOnFailure(objCoroutineScope);
            j4 = j5;
        }
        AchievementGoals achievementGoals2 = (AchievementGoals) objCoroutineScope;
        List<PhysicalMentalAchievement> listA = new uz4().a(j3, j4, list);
        g(listA, achievementGoals2);
        if (listA.isEmpty()) {
            f2b.c("AchievementRepository", "fetchAchievementData details size:0");
        } else {
            f2b.c("AchievementRepository", "fetchAchievementData details size:" + listA.size() + ", data[0] = " + listA.get(0) + ", data[size-1] = " + listA.get(listA.size() - 1));
        }
        return TuplesKt.to(listA, achievementGoals2);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(@NotNull String str, long j, long j2, @NotNull Continuation<? super List<PhysicalMentalAchievement>> continuation) {
        AchievementRepository$fetchFocusDayFromDb$1 achievementRepository$fetchFocusDayFromDb$1;
        if (continuation instanceof AchievementRepository$fetchFocusDayFromDb$1) {
            achievementRepository$fetchFocusDayFromDb$1 = (AchievementRepository$fetchFocusDayFromDb$1) continuation;
            int i = achievementRepository$fetchFocusDayFromDb$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                achievementRepository$fetchFocusDayFromDb$1.label = i - Integer.MIN_VALUE;
            } else {
                achievementRepository$fetchFocusDayFromDb$1 = new AchievementRepository$fetchFocusDayFromDb$1(this, continuation);
            }
        }
        AchievementRepository$fetchFocusDayFromDb$1 achievementRepository$fetchFocusDayFromDb$12 = achievementRepository$fetchFocusDayFromDb$1;
        Object objJ = achievementRepository$fetchFocusDayFromDb$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = achievementRepository$fetchFocusDayFromDb$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objJ);
            f2b.o("AchievementRepository", "fetchFocusDayFromDb");
            AchievementGoals achievementGoalsF = f();
            achievementRepository$fetchFocusDayFromDb$12.L$0 = SpillingKt.nullOutSpilledVariable(str);
            achievementRepository$fetchFocusDayFromDb$12.J$0 = j;
            achievementRepository$fetchFocusDayFromDb$12.J$1 = j2;
            achievementRepository$fetchFocusDayFromDb$12.label = 1;
            objJ = j(str, j, j2, achievementGoalsF, false, achievementRepository$fetchFocusDayFromDb$12);
            if (objJ == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objJ);
        }
        return ((Pair) objJ).getFirst();
    }

    public final void m(List<SportDataStat> dailyActivityDataStatList, Map<Integer, List<PhysicalMentalAchievement>> detailMap, String relaxGoal, String regularEarlyBedtime, String sunshineDuration, String newGoalSetting, List<PhysicalMentalAchievement> details, boolean applyLiveGoalsToToday) {
        boolean z;
        Pair<Boolean, Boolean> pairB = g9o.a.b();
        boolean zBooleanValue = pairB.getFirst().booleanValue();
        boolean zBooleanValue2 = pairB.getSecond().booleanValue();
        f2b.o("AchievementRepository", "fillOtherData " + zBooleanValue2 + " :" + zBooleanValue + ", regular:" + regularEarlyBedtime + ", sunshine:" + sunshineDuration + ", newGoalSetting:" + newGoalSetting + ", actSize:" + dailyActivityDataStatList.size() + ", applyLiveGoalsToToday:" + applyLiveGoalsToToday);
        for (SportDataStat sportDataStat : dailyActivityDataStatList) {
            List<PhysicalMentalAchievement> list = detailMap.get(Integer.valueOf(sportDataStat.getDate()));
            List<PhysicalMentalAchievement> list2 = list;
            if (list2 == null || list2.isEmpty()) {
                z = zBooleanValue2;
                PhysicalMentalAchievement physicalMentalAchievement = new PhysicalMentalAchievement();
                physicalMentalAchievement.setDate(sportDataStat.getDate());
                physicalMentalAchievement.setStepGoal(sportDataStat.getCurrentDayStepsGoal());
                physicalMentalAchievement.setActivityCountGoal(sportDataStat.getCurrentDayMoveAboutTimesGoal());
                Integer intOrNull = StringsKt.toIntOrNull(relaxGoal);
                physicalMentalAchievement.setRelaxDurationGoal((intOrNull != null ? intOrNull.intValue() : Integer.parseInt("1")) * 60);
                physicalMentalAchievement.setCalorieGoal(sportDataStat.getCurrentDayCaloriesGoal());
                physicalMentalAchievement.setExerciseGoal(sportDataStat.getCurrentDayWorkoutGoal());
                Integer intOrNull2 = StringsKt.toIntOrNull(sunshineDuration);
                physicalMentalAchievement.setSunshineGoal(intOrNull2 != null ? intOrNull2.intValue() : Integer.parseInt("20"));
                Integer intOrNull3 = StringsKt.toIntOrNull(regularEarlyBedtime);
                physicalMentalAchievement.setRegularBedTimeGoal(intOrNull3 != null ? intOrNull3.intValue() : Integer.parseInt("1380"));
                if (z) {
                    physicalMentalAchievement.setStatsVersion(1);
                    physicalMentalAchievement.setStatsVersion(1);
                    physicalMentalAchievement.setTargetItemDisplay(newGoalSetting);
                }
                details.add(physicalMentalAchievement);
            } else {
                if (applyLiveGoalsToToday) {
                    z = zBooleanValue2;
                    if (sportDataStat.getDate() == h55.i(System.currentTimeMillis())) {
                        f2b.c("AchievementRepository", "SportDataStat:" + sportDataStat);
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            PhysicalMentalAchievement physicalMentalAchievement2 = (PhysicalMentalAchievement) it.next();
                            physicalMentalAchievement2.setStepGoal(sportDataStat.getCurrentDayStepsGoal());
                            physicalMentalAchievement2.setActivityCountGoal(sportDataStat.getCurrentDayMoveAboutTimesGoal());
                            physicalMentalAchievement2.setCalorieGoal(sportDataStat.getCurrentDayCaloriesGoal());
                            physicalMentalAchievement2.setExerciseGoal(sportDataStat.getCurrentDayWorkoutGoal());
                            Integer intOrNull4 = StringsKt.toIntOrNull(relaxGoal);
                            physicalMentalAchievement2.setRelaxDurationGoal((intOrNull4 != null ? intOrNull4.intValue() : Integer.parseInt("1")) * 60);
                            Integer intOrNull5 = StringsKt.toIntOrNull(sunshineDuration);
                            physicalMentalAchievement2.setSunshineGoal(intOrNull5 != null ? intOrNull5.intValue() : Integer.parseInt("20"));
                            Integer intOrNull6 = StringsKt.toIntOrNull(regularEarlyBedtime);
                            physicalMentalAchievement2.setRegularBedTimeGoal(intOrNull6 != null ? intOrNull6.intValue() : Integer.parseInt("1380"));
                            physicalMentalAchievement2.setTargetItemDisplay(newGoalSetting);
                            StringBuilder sb = new StringBuilder();
                            Iterator it2 = it;
                            sb.append("pma item:");
                            sb.append(physicalMentalAchievement2);
                            f2b.c("AchievementRepository", sb.toString());
                            if (zBooleanValue) {
                                if (!z && z35.f(physicalMentalAchievement2)) {
                                    physicalMentalAchievement2.setTargetItemDisplay("1,3,4,7,8");
                                } else if (!z35.f(physicalMentalAchievement2) && z) {
                                    physicalMentalAchievement2.setStatsVersion(1);
                                    if (TextUtils.isEmpty(newGoalSetting)) {
                                        physicalMentalAchievement2.setTargetItemDisplay("1,3,4,7,8");
                                    } else {
                                        physicalMentalAchievement2.setTargetItemDisplay(newGoalSetting);
                                    }
                                }
                            }
                            it = it2;
                        }
                    }
                } else {
                    z = zBooleanValue2;
                }
                details.addAll(list2);
            }
            zBooleanValue2 = z;
        }
        if (ml0.n()) {
            Iterator it3 = CollectionsKt.take(CollectionsKt.asReversedMutable(details), 30).iterator();
            while (it3.hasNext()) {
                f2b.c("AchievementRepository", "pm item:" + ((PhysicalMentalAchievement) it3.next()));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r7v16, types: [T, java.lang.Object, java.lang.String] */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Continuation<? super String> continuation) {
        AchievementRepository$getSettingData$1 achievementRepository$getSettingData$1;
        Ref.ObjectRef objectRef;
        if (continuation instanceof AchievementRepository$getSettingData$1) {
            achievementRepository$getSettingData$1 = (AchievementRepository$getSettingData$1) continuation;
            int i = achievementRepository$getSettingData$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                achievementRepository$getSettingData$1.label = i - Integer.MIN_VALUE;
            } else {
                achievementRepository$getSettingData$1 = new AchievementRepository$getSettingData$1(this, continuation);
            }
        }
        Object obj = achievementRepository$getSettingData$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = achievementRepository$getSettingData$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            String strO = o(str2);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.element = str3;
            ocd<CommonBackBean> userPreferenceNew = SportHealthDataAPI.getInstance().getUserPreferenceNew(str, strO, "", true);
            Intrinsics.checkNotNullExpressionValue(userPreferenceNew, "getUserPreferenceNew(...)");
            achievementRepository$getSettingData$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            achievementRepository$getSettingData$1.L$1 = str2;
            achievementRepository$getSettingData$1.L$2 = SpillingKt.nullOutSpilledVariable(str3);
            achievementRepository$getSettingData$1.L$3 = SpillingKt.nullOutSpilledVariable(strO);
            achievementRepository$getSettingData$1.L$4 = objectRef2;
            achievementRepository$getSettingData$1.label = 1;
            Object objC = qeh.c(userPreferenceNew, achievementRepository$getSettingData$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objC;
            objectRef = objectRef2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) achievementRepository$getSettingData$1.L$4;
            str2 = (String) achievementRepository$getSettingData$1.L$1;
            ResultKt.throwOnFailure(obj);
        }
        CommonBackBean commonBackBean = (CommonBackBean) obj;
        if (commonBackBean.getErrorCode() == 0) {
            Object obj2 = commonBackBean.getObj();
            List list = obj2 instanceof List ? (List) obj2 : null;
            if (list != null) {
                List list2 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                for (Object obj3 : list2) {
                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.heytap.databaseengine.model.UserPreference");
                    arrayList.add((UserPreference) obj3);
                }
                ?? value = ((UserPreference) arrayList.get(0)).getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                objectRef.element = value;
            }
            f2b.o("AchievementRepository", "fetch Setting:" + str2 + " goal: " + objectRef.element);
        } else {
            f2b.g("AchievementRepository", "fetch Setting :" + str2 + " goal failed errorCode: " + commonBackBean.getErrorCode());
        }
        return objectRef.element;
    }

    public final String o(String key) {
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        String mac = userDeviceInfoH != null ? userDeviceInfoH.getMac() : null;
        if (!nl0.f() || mac == null) {
            return key;
        }
        return mac + "/" + key;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object p(@NotNull PhysicalMentalAchievement physicalMentalAchievement, @NotNull Continuation<? super Boolean> continuation) {
        AchievementRepository$insertAchData$1 achievementRepository$insertAchData$1;
        if (continuation instanceof AchievementRepository$insertAchData$1) {
            achievementRepository$insertAchData$1 = (AchievementRepository$insertAchData$1) continuation;
            int i = achievementRepository$insertAchData$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                achievementRepository$insertAchData$1.label = i - Integer.MIN_VALUE;
            } else {
                achievementRepository$insertAchData$1 = new AchievementRepository$insertAchData$1(this, continuation);
            }
        }
        Object objC = achievementRepository$insertAchData$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = achievementRepository$insertAchData$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            ArrayList arrayList = new ArrayList();
            arrayList.add(physicalMentalAchievement);
            DataInsertOption dataInsertOption = new DataInsertOption();
            dataInsertOption.setDatas(arrayList);
            dataInsertOption.setDataTable(1075);
            ocd<CommonBackBean> ocdVarInsertSportHealthData = SportHealthDataAPI.getInstance().insertSportHealthData(dataInsertOption);
            Intrinsics.checkNotNullExpressionValue(ocdVarInsertSportHealthData, "insertSportHealthData(...)");
            achievementRepository$insertAchData$1.L$0 = SpillingKt.nullOutSpilledVariable(physicalMentalAchievement);
            achievementRepository$insertAchData$1.L$1 = SpillingKt.nullOutSpilledVariable(arrayList);
            achievementRepository$insertAchData$1.L$2 = SpillingKt.nullOutSpilledVariable(dataInsertOption);
            achievementRepository$insertAchData$1.label = 1;
            objC = qeh.c(ocdVarInsertSportHealthData, achievementRepository$insertAchData$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objC);
        }
        CommonBackBean commonBackBean = (CommonBackBean) objC;
        f2b.o("AchievementRepository", "insertAchData code: " + commonBackBean.getErrorCode());
        return Boxing.boxBoolean(commonBackBean.getErrorCode() == 0);
    }

    @Nullable
    public final Object q(@NotNull String str, @NotNull Continuation<? super AchievementGoals> continuation) {
        return CoroutineScopeKt.coroutineScope(new AchievementRepository$loadGoals$2(this, str, null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object r(int i, int i2, @NotNull Continuation<? super Pair<Integer, ? extends List<SkipDay>>> continuation) {
        AchievementRepository$queryAchievementSkipDayList$1 achievementRepository$queryAchievementSkipDayList$1;
        if (continuation instanceof AchievementRepository$queryAchievementSkipDayList$1) {
            achievementRepository$queryAchievementSkipDayList$1 = (AchievementRepository$queryAchievementSkipDayList$1) continuation;
            int i3 = achievementRepository$queryAchievementSkipDayList$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                achievementRepository$queryAchievementSkipDayList$1.label = i3 - Integer.MIN_VALUE;
            } else {
                achievementRepository$queryAchievementSkipDayList$1 = new AchievementRepository$queryAchievementSkipDayList$1(this, continuation);
            }
        }
        Object objB = achievementRepository$queryAchievementSkipDayList$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = achievementRepository$queryAchievementSkipDayList$1.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objB);
            f2b.o("AchievementRepository", "queryAchievementSkipDayList startDate:" + i + ", endDate:" + i2);
            Map mapMapOf = MapsKt.mapOf(TuplesKt.to("startDate", Boxing.boxInt(i)), TuplesKt.to("endDate", Boxing.boxInt(i2)));
            ek9 ek9Var = (ek9) k3h.b(ek9.class);
            achievementRepository$queryAchievementSkipDayList$1.L$0 = SpillingKt.nullOutSpilledVariable(mapMapOf);
            achievementRepository$queryAchievementSkipDayList$1.I$0 = i;
            achievementRepository$queryAchievementSkipDayList$1.I$1 = i2;
            achievementRepository$queryAchievementSkipDayList$1.label = 1;
            objB = ek9Var.b(mapMapOf, achievementRepository$queryAchievementSkipDayList$1);
            if (objB == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objB);
        }
        BaseResponse baseResponse = (BaseResponse) objB;
        ArrayList arrayList = new ArrayList();
        if (baseResponse.getErrorCode() == 0) {
            Object body = baseResponse.getBody();
            Intrinsics.checkNotNull(body, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.health.hrv.service.SkipDay>");
            List list = (List) body;
            f2b.o("AchievementRepository", "queryAchievementSkipDayList list:" + list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                f2b.c("AchievementRepository", "queryAchievementSkipDayList item:" + ((SkipDay) it.next()));
            }
            arrayList.addAll(list);
        }
        return new Pair(Boxing.boxInt(baseResponse.getErrorCode()), arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v19, types: [T, java.lang.Object, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(String str, String str2, Continuation<? super String> continuation) {
        AchievementRepository$relaxGoalValue$1 achievementRepository$relaxGoalValue$1;
        Ref.ObjectRef objectRef;
        if (continuation instanceof AchievementRepository$relaxGoalValue$1) {
            achievementRepository$relaxGoalValue$1 = (AchievementRepository$relaxGoalValue$1) continuation;
            int i = achievementRepository$relaxGoalValue$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                achievementRepository$relaxGoalValue$1.label = i - Integer.MIN_VALUE;
            } else {
                achievementRepository$relaxGoalValue$1 = new AchievementRepository$relaxGoalValue$1(this, continuation);
            }
        }
        Object obj = achievementRepository$relaxGoalValue$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = achievementRepository$relaxGoalValue$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.element = "1";
            ocd<CommonBackBean> userPreferenceNew = SportHealthDataAPI.getInstance().getUserPreferenceNew(str, str2, "", true);
            Intrinsics.checkNotNullExpressionValue(userPreferenceNew, "getUserPreferenceNew(...)");
            achievementRepository$relaxGoalValue$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            achievementRepository$relaxGoalValue$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
            achievementRepository$relaxGoalValue$1.L$2 = objectRef2;
            achievementRepository$relaxGoalValue$1.label = 1;
            Object objC = qeh.c(userPreferenceNew, achievementRepository$relaxGoalValue$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
            objectRef = objectRef2;
            obj = objC;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) achievementRepository$relaxGoalValue$1.L$2;
            ResultKt.throwOnFailure(obj);
        }
        CommonBackBean commonBackBean = (CommonBackBean) obj;
        if (commonBackBean.getErrorCode() == 0) {
            Object obj2 = commonBackBean.getObj();
            List list = obj2 instanceof List ? (List) obj2 : null;
            if (list != null) {
                List list2 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                for (Object obj3 : list2) {
                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.heytap.databaseengine.model.UserPreference");
                    arrayList.add((UserPreference) obj3);
                }
                ?? value = ((UserPreference) arrayList.get(0)).getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                objectRef.element = value;
            }
            f2b.o("AchievementRepository", "fetch relax goal: " + objectRef.element);
        } else {
            f2b.g("AchievementRepository", "fetch relax goal failed errorCode: " + commonBackBean.getErrorCode());
        }
        return objectRef.element;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object t(String str, long j, long j2, Continuation<? super List<SportDataStat>> continuation) {
        AchievementRepository$sportDataStats$1 achievementRepository$sportDataStats$1;
        List list;
        if (continuation instanceof AchievementRepository$sportDataStats$1) {
            achievementRepository$sportDataStats$1 = (AchievementRepository$sportDataStats$1) continuation;
            int i = achievementRepository$sportDataStats$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                achievementRepository$sportDataStats$1.label = i - Integer.MIN_VALUE;
            } else {
                achievementRepository$sportDataStats$1 = new AchievementRepository$sportDataStats$1(this, continuation);
            }
        }
        Object obj = achievementRepository$sportDataStats$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = achievementRepository$sportDataStats$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList();
            DataReadOption dataReadOption = new DataReadOption();
            dataReadOption.setSsoid(str);
            dataReadOption.setStartTime(j);
            dataReadOption.setEndTime(j2);
            dataReadOption.setReadSportMode(-2);
            dataReadOption.setDataTable(1002);
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            achievementRepository$sportDataStats$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            achievementRepository$sportDataStats$1.L$1 = arrayList;
            achievementRepository$sportDataStats$1.L$2 = SpillingKt.nullOutSpilledVariable(dataReadOption);
            achievementRepository$sportDataStats$1.J$0 = j;
            achievementRepository$sportDataStats$1.J$1 = j2;
            achievementRepository$sportDataStats$1.label = 1;
            Object objC = qeh.c(sportHealthData, achievementRepository$sportDataStats$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
            list = arrayList;
            obj = objC;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) achievementRepository$sportDataStats$1.L$1;
            ResultKt.throwOnFailure(obj);
        }
        CommonBackBean commonBackBean = (CommonBackBean) obj;
        if (commonBackBean.getErrorCode() != 0) {
            f2b.g("AchievementRepository", "fetch sport data stat  failed errorCode: " + commonBackBean.getErrorCode());
            return list;
        }
        Object obj2 = commonBackBean.getObj();
        List list2 = obj2 instanceof List ? (List) obj2 : null;
        if (list2 != null) {
            List list3 = list2;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            for (Object obj3 : list3) {
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.heytap.databaseengine.model.SportDataStat");
                arrayList2.add((SportDataStat) obj3);
            }
            Boxing.boxBoolean(list.addAll(arrayList2));
        }
        f2b.c("AchievementRepository", "fetch sport data stat data: " + list);
        return list;
    }
}
