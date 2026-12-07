package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalAchievement;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStat;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStatus;
import com.heytap.databaseengine.option.DataInsertOption;
import com.heytap.health.protocol.fitness.FitnessProtoV2$PhysicalMentalHealthData;
import com.heytap.health.protocol.fitness.FitnessProtoV2$PhysicalMentalHealthDataItem;
import com.heytap.health.protocol.fitness.FitnessProtoV2$PhysicalMentalHealthIndexData;
import com.heytap.health.protocol.fitness.FitnessProtoV2$PhysicalMentalHealthIndexDataItme;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/ile;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class ile {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u00020\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/ile$a;", "", "<init>", "()V", "Lcom/heytap/health/protocol/fitness/FitnessProtoV2$PhysicalMentalHealthData;", "data", "", "deviceMac", "", "b", "(Lcom/heytap/health/protocol/fitness/FitnessProtoV2$PhysicalMentalHealthData;Ljava/lang/String;)Z", "Lcom/heytap/health/protocol/fitness/FitnessProtoV2$PhysicalMentalHealthIndexData;", "c", "(Lcom/heytap/health/protocol/fitness/FitnessProtoV2$PhysicalMentalHealthIndexData;Ljava/lang/String;)Z", "", "Lcom/heytap/databaseengine/model/SportHealthData;", "dataList", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Z", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPhysicalMentalHealthDataRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhysicalMentalHealthDataRepository.kt\ncom/heytap/device/data/storage/PhysicalMentalHealthDataRepository$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,138:1\n2756#2:139\n2756#2:141\n1#3:140\n1#3:142\n*S KotlinDebug\n*F\n+ 1 PhysicalMentalHealthDataRepository.kt\ncom/heytap/device/data/storage/PhysicalMentalHealthDataRepository$Companion\n*L\n35#1:139\n67#1:141\n35#1:140\n67#1:142\n*E\n"})
    /* renamed from: com.oplus.aiunit.vision.ile$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(List<? extends SportHealthData> dataList) throws InterruptedException {
            DataInsertOption dataInsertOption = new DataInsertOption();
            dataInsertOption.setDataTable(1075);
            dataInsertOption.setDatas(dataList);
            u8m u8mVar = new u8m();
            c05.INSTANCE.b().insertSportHealthData(dataInsertOption).subscribe(u8mVar);
            boolean zA = u8mVar.a();
            if (!zA) {
                f2b.g("Data-Sync", "Physical Mental Achievement data save fail, data size=" + dataList.size());
            }
            return zA;
        }

        public final boolean b(@NotNull FitnessProtoV2$PhysicalMentalHealthData data, @NotNull String deviceMac) throws InterruptedException {
            Intrinsics.checkNotNullParameter(data, "data");
            String deviceMac2 = deviceMac;
            Intrinsics.checkNotNullParameter(deviceMac2, "deviceMac");
            ArrayList arrayList = new ArrayList();
            String strH = mz4.h();
            int startTime = data.getStartTime();
            List<FitnessProtoV2$PhysicalMentalHealthDataItem> dataList = data.getDataList();
            if (dataList != null) {
                for (FitnessProtoV2$PhysicalMentalHealthDataItem fitnessProtoV2$PhysicalMentalHealthDataItem : dataList) {
                    Intrinsics.checkNotNull(strH);
                    arrayList.add(new PhysicalMentalStatus(strH, ((fitnessProtoV2$PhysicalMentalHealthDataItem.getMinuteOffset() * 60) + startTime) * 1000, deviceMac2, null, fitnessProtoV2$PhysicalMentalHealthDataItem.getType(), fitnessProtoV2$PhysicalMentalHealthDataItem.getHrv(), fitnessProtoV2$PhysicalMentalHealthDataItem.getStressValue(), fitnessProtoV2$PhysicalMentalHealthDataItem.getStressState(), 0, 264, null));
                    deviceMac2 = deviceMac;
                }
            }
            DataInsertOption dataInsertOption = new DataInsertOption();
            dataInsertOption.setDataTable(1073);
            dataInsertOption.setDatas(arrayList);
            u8m u8mVar = new u8m();
            c05.INSTANCE.b().insertSportHealthData(dataInsertOption).subscribe(u8mVar);
            boolean zA = u8mVar.a();
            if (!zA) {
                f2b.g("Data-Sync", "Physical mental health data save fail, data size=" + arrayList.size());
            }
            return zA;
        }

        public final boolean c(@NotNull FitnessProtoV2$PhysicalMentalHealthIndexData data, @NotNull String deviceMac) throws InterruptedException {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(data, "data");
            String deviceMac2 = deviceMac;
            Intrinsics.checkNotNullParameter(deviceMac2, "deviceMac");
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            String strH = mz4.h();
            List<FitnessProtoV2$PhysicalMentalHealthIndexDataItme> dataList = data.getDataList();
            if (dataList != null) {
                for (FitnessProtoV2$PhysicalMentalHealthIndexDataItme fitnessProtoV2$PhysicalMentalHealthIndexDataItme : dataList) {
                    long dayStartTime = fitnessProtoV2$PhysicalMentalHealthIndexDataItme.getDayStartTime() * 1000;
                    Intrinsics.checkNotNull(strH);
                    ArrayList arrayList4 = arrayList3;
                    PhysicalMentalStat physicalMentalStat = new PhysicalMentalStat(strH, h55.i(dayStartTime), deviceMac2, null, fitnessProtoV2$PhysicalMentalHealthIndexDataItme.getAvgHrv(), 0, 0, fitnessProtoV2$PhysicalMentalHealthIndexDataItme.getAvgStressValue(), 0, 0L, 0, 0L, fitnessProtoV2$PhysicalMentalHealthIndexDataItme.getAvgStressState(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16772968, null);
                    int i = h55.i(dayStartTime);
                    int medal = fitnessProtoV2$PhysicalMentalHealthIndexDataItme.getAchievementData().getMedal();
                    int progress = fitnessProtoV2$PhysicalMentalHealthIndexDataItme.getAchievementData().getProgress();
                    int avgStressValue = fitnessProtoV2$PhysicalMentalHealthIndexDataItme.getAvgStressValue();
                    int avgStressState = fitnessProtoV2$PhysicalMentalHealthIndexDataItme.getAvgStressState();
                    int vitalityAvg = fitnessProtoV2$PhysicalMentalHealthIndexDataItme.getAchievementData().getVitalityAvg();
                    int vitalityGoal = fitnessProtoV2$PhysicalMentalHealthIndexDataItme.getAchievementData().getVitalityGoal();
                    int step = fitnessProtoV2$PhysicalMentalHealthIndexDataItme.getAchievementData().getStep();
                    int stepGoal = fitnessProtoV2$PhysicalMentalHealthIndexDataItme.getAchievementData().getStepGoal();
                    int activityCount = fitnessProtoV2$PhysicalMentalHealthIndexDataItme.getAchievementData().getActivityCount();
                    int activityCountGoal = fitnessProtoV2$PhysicalMentalHealthIndexDataItme.getAchievementData().getActivityCountGoal();
                    int sleepDuration = fitnessProtoV2$PhysicalMentalHealthIndexDataItme.getAchievementData().getSleepDuration();
                    int sleepDurationGoalMin = fitnessProtoV2$PhysicalMentalHealthIndexDataItme.getAchievementData().getSleepDurationGoalMin();
                    int sleepDurationGoalMax = fitnessProtoV2$PhysicalMentalHealthIndexDataItme.getAchievementData().getSleepDurationGoalMax();
                    int relaxDuration = fitnessProtoV2$PhysicalMentalHealthIndexDataItme.getAchievementData().getRelaxDuration();
                    int relaxDurationGoal = fitnessProtoV2$PhysicalMentalHealthIndexDataItme.getAchievementData().getRelaxDurationGoal();
                    int dataVersion = fitnessProtoV2$PhysicalMentalHealthIndexDataItme.getAchievementData().getDataVersion();
                    int isSkipToday = fitnessProtoV2$PhysicalMentalHealthIndexDataItme.getAchievementData().getExpandData().getIsSkipToday();
                    int skipTodayReason = fitnessProtoV2$PhysicalMentalHealthIndexDataItme.getAchievementData().getExpandData().getSkipTodayReason();
                    int sunshineDuration = fitnessProtoV2$PhysicalMentalHealthIndexDataItme.getAchievementData().getExpandData().getSunshineDuration();
                    int sunshineDurationGoal = fitnessProtoV2$PhysicalMentalHealthIndexDataItme.getAchievementData().getExpandData().getSunshineDurationGoal();
                    int regularBedtime = fitnessProtoV2$PhysicalMentalHealthIndexDataItme.getAchievementData().getExpandData().getRegularBedtime();
                    int regularBedtimeGoal = fitnessProtoV2$PhysicalMentalHealthIndexDataItme.getAchievementData().getExpandData().getRegularBedtimeGoal();
                    int exerciseDuration = fitnessProtoV2$PhysicalMentalHealthIndexDataItme.getAchievementData().getExpandData().getExerciseDuration();
                    int exerciseDurationGoal = fitnessProtoV2$PhysicalMentalHealthIndexDataItme.getAchievementData().getExpandData().getExerciseDurationGoal();
                    int calorie = fitnessProtoV2$PhysicalMentalHealthIndexDataItme.getAchievementData().getExpandData().getCalorie() * 1000;
                    int calorieGoal = fitnessProtoV2$PhysicalMentalHealthIndexDataItme.getAchievementData().getExpandData().getCalorieGoal() * 1000;
                    List<Integer> targetDisplayConfigValueList = fitnessProtoV2$PhysicalMentalHealthIndexDataItme.getAchievementData().getExpandData().getTargetDisplayConfigValueList();
                    Intrinsics.checkNotNullExpressionValue(targetDisplayConfigValueList, "getTargetDisplayConfigValueList(...)");
                    strH = strH;
                    deviceMac2 = deviceMac;
                    PhysicalMentalAchievement physicalMentalAchievement = new PhysicalMentalAchievement(strH, i, deviceMac2, null, medal, progress, avgStressValue, avgStressState, vitalityAvg, vitalityGoal, step, stepGoal, activityCount, activityCountGoal, sleepDuration, sleepDurationGoalMin, sleepDurationGoalMax, relaxDuration, relaxDurationGoal, 0, 0, dataVersion, isSkipToday, skipTodayReason, sunshineDuration, sunshineDurationGoal, regularBedtime, regularBedtimeGoal, exerciseDuration, exerciseDurationGoal, calorie, calorieGoal, CollectionsKt.joinToString$default(targetDisplayConfigValueList, Consistents.CONTACT_DOS, null, null, 0, null, null, 62, null), 1572872, 0, null);
                    arrayList2.add(physicalMentalStat);
                    arrayList4.add(physicalMentalAchievement);
                    arrayList3 = arrayList4;
                }
                arrayList = arrayList3;
            } else {
                arrayList = arrayList3;
            }
            DataInsertOption dataInsertOption = new DataInsertOption();
            dataInsertOption.setDataTable(1074);
            dataInsertOption.setDatas(arrayList2);
            u8m u8mVar = new u8m();
            c05.INSTANCE.b().insertSportHealthData(dataInsertOption).subscribe(u8mVar);
            boolean zA = u8mVar.a();
            if (!zA) {
                f2b.g("Data-Sync", "Physical mental health index data save fail, data size=" + arrayList2.size());
            }
            return zA && a(arrayList);
        }

        public Companion() {
        }
    }
}
