package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.Sedentary;
import com.heytap.databaseengine.model.SportDataDetail;
import com.heytap.databaseengine.model.SportDataStat;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengine.option.DataInsertOption;
import com.heytap.health.protocol.fitness.FitnessProto$ActivityItem;
import com.heytap.health.protocol.fitness.FitnessProto$SportStatData;
import com.heytap.health.protocol.fitness.FitnessProtoV2$SportStatDataV2;
import com.oplus.aiunit.vision.c05;
import com.oplus.aiunit.vision.ds;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/ds;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class ds {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\f\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0010\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00042\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0013\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00120\u00042\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0013\u0010\u0011J\u001d\u0010\u0015\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00140\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/ds$a;", "", "<init>", "()V", "", "Lcom/heytap/health/protocol/fitness/FitnessProto$ActivityItem;", "data", "", "dataStartTime", "", "deviceUniqueId", "", "d", "(Ljava/util/List;ILjava/lang/String;)Z", "Lcom/heytap/health/protocol/fitness/FitnessProto$SportStatData;", "dataList", "g", "(Ljava/util/List;Ljava/lang/String;)Z", "Lcom/heytap/health/protocol/fitness/FitnessProtoV2$SportStatDataV2;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/databaseengine/model/SportHealthData;", "f", "(Ljava/util/List;)Z", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.ds$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final boolean e(uv5 applyInfo) {
            Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
            return applyInfo.R7();
        }

        public static final boolean h(uv5 applyInfo) {
            Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
            return applyInfo.T7();
        }

        public static final boolean j(uv5 applyInfo) {
            Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
            return applyInfo.T7();
        }

        public final boolean d(@NotNull List<FitnessProto$ActivityItem> data, int dataStartTime, @Nullable String deviceUniqueId) throws InterruptedException {
            Intrinsics.checkNotNullParameter(data, "data");
            long jE = c05.INSTANCE.e(dataStartTime);
            DataInsertOption dataInsertOption = new DataInsertOption();
            dataInsertOption.setDataTable(1001);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            boolean zBooleanValue = ((Boolean) ur5.d(deviceUniqueId).a(new Function1() { // from class: com.oplus.aiunit.vision.bs
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(ds.Companion.e((uv5) obj));
                }
            })).booleanValue();
            Iterator<FitnessProto$ActivityItem> it = data.iterator();
            int minuteStep = 0;
            int minuteDistance = 0;
            int minuteHeight = 0;
            int minuteCalorie = 0;
            int minuteExercise = 0;
            int sedentaryState = 0;
            int exerciseAmount = 0;
            while (true) {
                Iterator<FitnessProto$ActivityItem> it2 = it;
                if (!it.hasNext()) {
                    break;
                }
                FitnessProto$ActivityItem next = it2.next();
                long j = jE;
                long timeOffset = j + (next.getTimeOffset() * 60000);
                SportDataDetail sportDataDetail = new SportDataDetail();
                boolean z = zBooleanValue;
                int i = sedentaryState;
                int i2 = exerciseAmount;
                sportDataDetail.setCalories(next.getMinuteCalorie() * 1000);
                sportDataDetail.setDistance(next.getMinuteDistance());
                if (next.getMinuteExercise() != 0) {
                    sportDataDetail.setWorkout(1);
                } else {
                    sportDataDetail.setWorkout(0);
                }
                int minuteSportType = next.getMinuteSportType();
                if (z) {
                    minuteSportType = a45.b(minuteSportType);
                }
                sportDataDetail.setSportMode(minuteSportType);
                sportDataDetail.setSteps(next.getMinuteStep());
                sportDataDetail.setDeviceType(oz4.a(deviceUniqueId));
                sportDataDetail.setAltitudeOffset(next.getMinuteHeight());
                sportDataDetail.setDeviceUniqueId(deviceUniqueId);
                c05.Companion companion = c05.INSTANCE;
                sportDataDetail.setSsoid(companion.d());
                sportDataDetail.setStartTimestamp(timeOffset);
                long j2 = timeOffset + 60000;
                sportDataDetail.setEndTimestamp(j2);
                sportDataDetail.setDisplay(1);
                arrayList.add(sportDataDetail);
                if (next.getSedentaryState() != 0) {
                    Sedentary sedentary = new Sedentary(null, 0L, 0L, null, 0, 31, null);
                    sedentary.setSsoid(companion.d());
                    sedentary.setStartTimestamp(timeOffset);
                    sedentary.setEndTimestamp(j2);
                    Intrinsics.checkNotNull(deviceUniqueId);
                    sedentary.setDataClient(deviceUniqueId);
                    sedentary.setValue(next.getSedentaryState());
                    arrayList2.add(sedentary);
                }
                if (next.getMinuteExercise() > 1) {
                    f2b.o("Data-Sync", "Daily activity minute exercise data incorrect: " + next.getMinuteExercise());
                }
                int minuteStep2 = minuteStep + next.getMinuteStep();
                minuteDistance += next.getMinuteDistance();
                minuteHeight += next.getMinuteHeight();
                minuteCalorie += next.getMinuteCalorie();
                minuteExercise += next.getMinuteExercise();
                minuteStep = minuteStep2 + next.getMinuteStep();
                sedentaryState = i + next.getSedentaryState();
                exerciseAmount = i2 + next.getExerciseAmount();
                it = it2;
                jE = j;
                zBooleanValue = z;
            }
            int i3 = sedentaryState;
            int i4 = exerciseAmount;
            String str = "Daily activity data stat, totalStep=" + minuteStep + ", totalDistance=" + minuteDistance + ", totalHeight=" + minuteHeight + ", totalCalories=" + minuteCalorie + ", totalExercise=" + minuteExercise + ", totalSedentaryState=" + i3 + ", totalExerciseAmount=" + i4;
            f2b.c("Data-Sync", str);
            v2b.e("Data-Sync", str);
            if (arrayList.size() == 0) {
                return true;
            }
            c05.Companion companion2 = c05.INSTANCE;
            String str2 = "Daily activity data stat, statTime=" + companion2.a(((SportHealthData) arrayList.get(0)).getStartTimestamp()) + ", endTime=" + companion2.a(((SportHealthData) arrayList.get(arrayList.size() - 1)).getStartTimestamp()) + ", totalStep=" + minuteStep + ", totalDistance=" + minuteDistance + ", totalCalories=" + minuteCalorie + ", totalExercise=" + minuteExercise + ", totalHeight=" + minuteHeight + ", totalSedentaryState=" + i3 + ", totalExerciseAmount=" + i4;
            f2b.c("Data-Sync", str2);
            v2b.e("Data-Sync", str2);
            dataInsertOption.setDatas(arrayList);
            u8m u8mVar = new u8m();
            companion2.b().insertSportHealthData(dataInsertOption).subscribe(u8mVar);
            boolean zA = u8mVar.a();
            boolean zF = arrayList2.size() > 0 ? f(arrayList2) : true;
            if (!zA) {
                f2b.o("Data-Sync", "Daily activity, save fail, startTime=" + companion2.a(((SportHealthData) CollectionsKt.first((List) arrayList)).getStartTimestamp()) + " endTime=" + companion2.a(((SportHealthData) CollectionsKt.last((List) arrayList)).getStartTimestamp()));
            }
            if (!zF) {
                f2b.o("Data-Sync", "Sedentary data save fail, data size=" + arrayList.size());
            }
            return zA && zF;
        }

        public final boolean f(List<? extends SportHealthData> dataList) {
            DataInsertOption dataInsertOption = new DataInsertOption();
            dataInsertOption.setDataTable(1069);
            dataInsertOption.setDatas(dataList);
            u8m u8mVar = new u8m();
            c05.INSTANCE.b().insertSportHealthData(dataInsertOption).subscribe(u8mVar);
            return u8mVar.a();
        }

        @JvmStatic
        public final boolean g(@NotNull List<FitnessProto$SportStatData> dataList, @NotNull String deviceUniqueId) {
            Intrinsics.checkNotNullParameter(dataList, "dataList");
            Intrinsics.checkNotNullParameter(deviceUniqueId, "deviceUniqueId");
            ArrayList arrayList = new ArrayList();
            boolean zBooleanValue = ((Boolean) ur5.d(deviceUniqueId).a(new Function1() { // from class: com.oplus.aiunit.vision.cs
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(ds.Companion.h((uv5) obj));
                }
            })).booleanValue();
            for (FitnessProto$SportStatData fitnessProto$SportStatData : dataList) {
                if (Intrinsics.areEqual(h55.d(new Date(fitnessProto$SportStatData.getTimestamp() * 1000), a45.a), a45.b)) {
                    f2b.o("Data-Sync", "Drop sport stat data time is 00:00:00");
                } else {
                    SportDataStat sportDataStat = new SportDataStat();
                    sportDataStat.setSsoid(c05.INSTANCE.d());
                    sportDataStat.setDeviceUniqueId(deviceUniqueId);
                    sportDataStat.setSportMode(-3);
                    sportDataStat.setTotalSteps(fitnessProto$SportStatData.getTotalStep());
                    sportDataStat.setTotalDistance(fitnessProto$SportStatData.getTotalDistance());
                    sportDataStat.setTotalCalories(fitnessProto$SportStatData.getTotalCalorie() * 1000);
                    sportDataStat.setTotalAltitudeOffset(fitnessProto$SportStatData.getTotalFloor() * 30);
                    sportDataStat.setTotalWorkoutMinutes(fitnessProto$SportStatData.getTotalExercise());
                    sportDataStat.setTotalStaticCal(fitnessProto$SportStatData.getStaticCalorie() * 1000);
                    if (zBooleanValue) {
                        sportDataStat.setStaticCalSource(300);
                    }
                    sportDataStat.setSedentaryCounts(fitnessProto$SportStatData.getSedentaryCount());
                    sportDataStat.setSedentaryTotalDuration(fitnessProto$SportStatData.getSedentaryTime());
                    sportDataStat.setDate(h55.i(fitnessProto$SportStatData.getTimestamp() * 1000));
                    sportDataStat.setSyncStatus(0);
                    sportDataStat.setUpdateTimestamp(fitnessProto$SportStatData.getTimestamp() * 1000);
                    sportDataStat.setTimezone(h55.s(null));
                    if (fitnessProto$SportStatData.getActivityCount() > 0) {
                        sportDataStat.setTotalMoveAboutTimes(fitnessProto$SportStatData.getActivityCount());
                    }
                    arrayList.add(sportDataStat);
                }
            }
            if (bwa.a(arrayList)) {
                return true;
            }
            DataInsertOption dataInsertOption = new DataInsertOption();
            dataInsertOption.setDataTable(1002);
            dataInsertOption.setDatas(arrayList);
            u8m u8mVar = new u8m();
            c05.INSTANCE.b().insertSportHealthData(dataInsertOption).subscribe(u8mVar);
            return u8mVar.a();
        }

        @JvmStatic
        public final boolean i(@NotNull List<FitnessProtoV2$SportStatDataV2> dataList, @NotNull String deviceUniqueId) {
            Intrinsics.checkNotNullParameter(dataList, "dataList");
            Intrinsics.checkNotNullParameter(deviceUniqueId, "deviceUniqueId");
            ArrayList arrayList = new ArrayList();
            boolean zBooleanValue = ((Boolean) ur5.d(deviceUniqueId).a(new Function1() { // from class: com.oplus.aiunit.vision.as
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(ds.Companion.j((uv5) obj));
                }
            })).booleanValue();
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (FitnessProtoV2$SportStatDataV2 fitnessProtoV2$SportStatDataV2 : dataList) {
                SportDataStat sportDataStat = new SportDataStat();
                sportDataStat.setSsoid(c05.INSTANCE.d());
                sportDataStat.setDeviceUniqueId(deviceUniqueId);
                sportDataStat.setSportMode(-3);
                sportDataStat.setTotalSteps(fitnessProtoV2$SportStatDataV2.getTotalStep());
                sportDataStat.setTotalDistance(fitnessProtoV2$SportStatDataV2.getTotalDistance());
                sportDataStat.setTotalCalories(fitnessProtoV2$SportStatDataV2.getTotalCalorie() * 1000);
                sportDataStat.setTotalAltitudeOffset(fitnessProtoV2$SportStatDataV2.getTotalFloor() * 30);
                sportDataStat.setTotalWorkoutMinutes(fitnessProtoV2$SportStatDataV2.getTotalExercise());
                sportDataStat.setTotalStaticCal(fitnessProtoV2$SportStatDataV2.getStaticCalorie() * 1000);
                if (zBooleanValue) {
                    sportDataStat.setStaticCalSource(300);
                }
                sportDataStat.setSedentaryCounts(fitnessProtoV2$SportStatDataV2.getSedentaryCount());
                sportDataStat.setSedentaryTotalDuration(fitnessProtoV2$SportStatDataV2.getSedentaryTime());
                if (fitnessProtoV2$SportStatDataV2.getTotalFragmentedWorkoutCount() > 0) {
                    sportDataStat.setTotalFragmentedWorkoutCount(Long.valueOf(fitnessProtoV2$SportStatDataV2.getTotalFragmentedWorkoutCount()));
                }
                sportDataStat.setDate(h55.i(fitnessProtoV2$SportStatDataV2.getTimestamp() * 1000));
                sportDataStat.setSyncStatus(0);
                sportDataStat.setUpdateTimestamp(jCurrentTimeMillis);
                sportDataStat.setTimezone(h55.s(null));
                if (fitnessProtoV2$SportStatDataV2.getActivityCount() > 0) {
                    sportDataStat.setTotalMoveAboutTimes(fitnessProtoV2$SportStatDataV2.getActivityCount());
                }
                arrayList.add(sportDataStat);
            }
            if (bwa.a(arrayList)) {
                return true;
            }
            DataInsertOption dataInsertOption = new DataInsertOption();
            dataInsertOption.setDataTable(1002);
            dataInsertOption.setDatas(arrayList);
            u8m u8mVar = new u8m();
            c05.INSTANCE.b().insertSportHealthData(dataInsertOption).subscribe(u8mVar);
            return u8mVar.a();
        }

        public Companion() {
        }
    }

    @JvmStatic
    public static final boolean a(@NotNull List<FitnessProto$SportStatData> list, @NotNull String str) {
        return INSTANCE.g(list, str);
    }
}
