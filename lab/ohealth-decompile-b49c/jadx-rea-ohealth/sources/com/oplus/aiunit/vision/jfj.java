package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.SleepBedTimeData;
import com.heytap.databaseengine.model.SleepDataStat;
import com.heytap.databaseengine.model.SleepIndex;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengine.model.newsleep.SleepAdvice;
import com.heytap.databaseengine.option.DataInsertOption;
import com.heytap.health.protocol.fitness.FitnessProto$SleepBedTimeData;
import com.heytap.health.protocol.fitness.FitnessProto$SleepStatisticsDetailData;
import com.heytap.health.protocol.fitness.FitnessProtoV2$SleepStatisticsItemDataV2;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/jfj;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class jfj {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\r\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\f0\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000bJ\u001d\u0010\u0011\u001a\u00020\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J5\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0019\u001a\u00020\t2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u0012¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/jfj$a;", "", "<init>", "()V", "", "Lcom/heytap/health/protocol/fitness/FitnessProto$SleepStatisticsDetailData;", "data", "", "deviceUniqueId", "", "d", "(Ljava/util/List;Ljava/lang/String;)Z", "Lcom/heytap/health/protocol/fitness/FitnessProtoV2$SleepStatisticsItemDataV2;", "e", "", "Lcom/heytap/databaseengine/model/SportHealthData;", "sleepDataStatList", "c", "(Ljava/util/List;)Z", "ssoid", "dataItem", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;Lcom/heytap/health/protocol/fitness/FitnessProtoV2$SleepStatisticsItemDataV2;Ljava/util/List;)V", "dataList", "b", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.jfj$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(String ssoid, String deviceUniqueId, FitnessProtoV2$SleepStatisticsItemDataV2 dataItem, List<SportHealthData> sleepDataStatList) {
            SleepDataStat sleepDataStat = new SleepDataStat();
            sleepDataStat.setSsoid(ssoid);
            sleepDataStat.setDeviceUniqueId(deviceUniqueId);
            sleepDataStat.setDate(h55.k(dataItem.getDateTime() * 1000));
            sleepDataStat.setTimezone(ZoneId.systemDefault().getId());
            sleepDataStat.setSleepScore(Integer.valueOf(dataItem.getSleepScore()));
            sleepDataStat.setCheckedSleepScore(Integer.valueOf(dataItem.getSleepScore()));
            sleepDataStat.setSyncStatus(0);
            if (sleepDataStat.getCheckedSleepScore().intValue() > 0) {
                sleepDataStatList.add(sleepDataStat);
            } else {
                f2b.o("Data-Sync", "sleep score is illegal drop it");
            }
        }

        public final boolean b(List<? extends SportHealthData> dataList) throws InterruptedException {
            DataInsertOption dataInsertOption = new DataInsertOption();
            dataInsertOption.setDataTable(1072);
            dataInsertOption.setDatas(dataList);
            u8m u8mVar = new u8m();
            c05.INSTANCE.b().insertSportHealthData(dataInsertOption).subscribe(u8mVar);
            boolean zA = u8mVar.a();
            if (!zA) {
                f2b.g("Data-Sync", "Sleep advice data save fail, data size=" + dataList.size());
            }
            return zA;
        }

        public final boolean c(List<SportHealthData> sleepDataStatList) throws InterruptedException {
            DataInsertOption dataInsertOption = new DataInsertOption();
            dataInsertOption.setDataTable(1011);
            dataInsertOption.setDatas(sleepDataStatList);
            u8m u8mVar = new u8m();
            c05.INSTANCE.b().insertSportHealthData(dataInsertOption).subscribe(u8mVar);
            boolean zA = u8mVar.a();
            if (!zA) {
                f2b.g("Data-Sync", "saveSleepDataStat fail, data size=" + sleepDataStatList.size());
            }
            return zA;
        }

        public final boolean d(@NotNull List<FitnessProto$SleepStatisticsDetailData> data, @NotNull String deviceUniqueId) throws InterruptedException {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(deviceUniqueId, "deviceUniqueId");
            ArrayList arrayList = new ArrayList();
            if (data.isEmpty()) {
                f2b.g("Data-Sync", "Sleep statistics data is null");
                return true;
            }
            for (FitnessProto$SleepStatisticsDetailData fitnessProto$SleepStatisticsDetailData : data) {
                SleepIndex sleepIndex = new SleepIndex();
                sleepIndex.setSsoid(mz4.h());
                sleepIndex.setDeviceUniqueId(deviceUniqueId);
                sleepIndex.setDeviceName(oz4.b(deviceUniqueId));
                sleepIndex.setDataTimestamp(h55.a(h55.k(fitnessProto$SleepStatisticsDetailData.getDateTime() * 1000)));
                sleepIndex.setAvgSleepSpo2(Integer.valueOf(fitnessProto$SleepStatisticsDetailData.getAvgSleepSpo2()));
                sleepIndex.setAvgSleepHeartRate(Integer.valueOf(fitnessProto$SleepStatisticsDetailData.getAvgSleepHeartRate()));
                sleepIndex.setSleepHeartRateRangeLow(Integer.valueOf(fitnessProto$SleepStatisticsDetailData.getSleepHeartRateRangeLow()));
                sleepIndex.setSleepHeartRateRangeHigh(Integer.valueOf(fitnessProto$SleepStatisticsDetailData.getSleepHeartRateRangeHight()));
                sleepIndex.setAvgSleepBreathRangeLow(Integer.valueOf(fitnessProto$SleepStatisticsDetailData.getAvgSleepBreatheRangLow()));
                sleepIndex.setAvgSleepBreathRangeHigh(Integer.valueOf(fitnessProto$SleepStatisticsDetailData.getAvgSleepBreatheRangHight()));
                arrayList.add(sleepIndex);
            }
            DataInsertOption dataInsertOption = new DataInsertOption();
            dataInsertOption.setDataTable(1049);
            dataInsertOption.setDatas(arrayList);
            u8m u8mVar = new u8m();
            c05.INSTANCE.b().insertSportHealthData(dataInsertOption).subscribe(u8mVar);
            boolean zA = u8mVar.a();
            if (!zA) {
                f2b.g("Data-Sync", "Sleep statistics data save fail, data size=" + data.size());
            }
            return zA;
        }

        public final boolean e(@NotNull List<FitnessProtoV2$SleepStatisticsItemDataV2> data, @NotNull String deviceUniqueId) throws InterruptedException {
            String deviceUniqueId2 = deviceUniqueId;
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(deviceUniqueId2, "deviceUniqueId");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            String strB = oz4.b(deviceUniqueId2);
            String strH = mz4.h();
            String str = "Data-Sync";
            if (data.isEmpty()) {
                f2b.g("Data-Sync", "Sleep statistics data is null");
                return true;
            }
            for (FitnessProtoV2$SleepStatisticsItemDataV2 fitnessProtoV2$SleepStatisticsItemDataV2 : data) {
                SleepIndex sleepIndex = new SleepIndex();
                sleepIndex.setSsoid(strH);
                sleepIndex.setDeviceUniqueId(deviceUniqueId2);
                sleepIndex.setDeviceName(strB);
                long j = 1000;
                sleepIndex.setDataTimestamp(h55.a(h55.k(fitnessProtoV2$SleepStatisticsItemDataV2.getDateTime() * 1000)));
                sleepIndex.setAvgSleepSpo2(Integer.valueOf(fitnessProtoV2$SleepStatisticsItemDataV2.getAvgSleepSpo2()));
                sleepIndex.setBasalHrv(Integer.valueOf(fitnessProtoV2$SleepStatisticsItemDataV2.getHrvData().getBaseData()));
                sleepIndex.setMinHrv(Integer.valueOf(fitnessProtoV2$SleepStatisticsItemDataV2.getHrvData().getBaseRangeLow()));
                sleepIndex.setMaxHrv(Integer.valueOf(fitnessProtoV2$SleepStatisticsItemDataV2.getHrvData().getBaseRangeHight()));
                sleepIndex.setHrvReasonableRangeLow(Integer.valueOf(fitnessProtoV2$SleepStatisticsItemDataV2.getHrvData().getBaseReasonableRangeLow()));
                sleepIndex.setHrvReasonableRangeHigh(Integer.valueOf(fitnessProtoV2$SleepStatisticsItemDataV2.getHrvData().getBaseReasonableRangeHight()));
                sleepIndex.setAvgSleepHeartRate(Integer.valueOf(fitnessProtoV2$SleepStatisticsItemDataV2.getHeartData().getBaseData()));
                sleepIndex.setSleepHeartRateRangeLow(Integer.valueOf(fitnessProtoV2$SleepStatisticsItemDataV2.getHeartData().getBaseRangeLow()));
                sleepIndex.setSleepHeartRateRangeHigh(Integer.valueOf(fitnessProtoV2$SleepStatisticsItemDataV2.getHeartData().getBaseRangeHight()));
                sleepIndex.setHeartRateReasonableRangeLow(Integer.valueOf(fitnessProtoV2$SleepStatisticsItemDataV2.getHeartData().getBaseReasonableRangeLow()));
                sleepIndex.setHeartRateReasonableRangeHigh(Integer.valueOf(fitnessProtoV2$SleepStatisticsItemDataV2.getHeartData().getBaseReasonableRangeHight()));
                sleepIndex.setBasalBreathe(Integer.valueOf(fitnessProtoV2$SleepStatisticsItemDataV2.getBreatheData().getBaseData()));
                sleepIndex.setAvgSleepBreathRangeLow(Integer.valueOf(fitnessProtoV2$SleepStatisticsItemDataV2.getBreatheData().getBaseRangeLow()));
                sleepIndex.setAvgSleepBreathRangeHigh(Integer.valueOf(fitnessProtoV2$SleepStatisticsItemDataV2.getBreatheData().getBaseRangeHight()));
                sleepIndex.setBreatheReasonableRangeLow(Integer.valueOf(fitnessProtoV2$SleepStatisticsItemDataV2.getBreatheData().getBaseReasonableRangeLow()));
                sleepIndex.setBreatheReasonableRangeHigh(Integer.valueOf(fitnessProtoV2$SleepStatisticsItemDataV2.getBreatheData().getBaseReasonableRangeHight()));
                if (fitnessProtoV2$SleepStatisticsItemDataV2.getSleepRecoveryRate() == 0) {
                    sleepIndex.setSleepRecoveryRate(101);
                } else {
                    sleepIndex.setSleepRecoveryRate(Integer.valueOf(fitnessProtoV2$SleepStatisticsItemDataV2.getSleepRecoveryRate()));
                }
                sleepIndex.setSleepRecoveryDiffValue(Integer.valueOf(fitnessProtoV2$SleepStatisticsItemDataV2.getSleepRecoveryDiffValue()));
                SleepAdvice sleepAdvice = new SleepAdvice();
                String str2 = str;
                sleepAdvice.setDataTimestamp(h55.a(h55.k(fitnessProtoV2$SleepStatisticsItemDataV2.getDateTime() * 1000)));
                sleepAdvice.setDataClient(deviceUniqueId2);
                Intrinsics.checkNotNull(strH);
                sleepAdvice.setSsoid(strH);
                sleepAdvice.setBedtime(fitnessProtoV2$SleepStatisticsItemDataV2.getSleepBedTime());
                sleepAdvice.setOutBedtime(fitnessProtoV2$SleepStatisticsItemDataV2.getSleepOutbedTime());
                sleepAdvice.setDuration(fitnessProtoV2$SleepStatisticsItemDataV2.getSleepDuration());
                sleepAdvice.setBurden(fitnessProtoV2$SleepStatisticsItemDataV2.getSleepBurden());
                if (sleepAdvice.getBedtime() <= 0 || sleepAdvice.getOutBedtime() <= 0 || sleepAdvice.getDuration() <= 0) {
                    str = str2;
                    f2b.o(str, "sleepAdvice data is illegal drop it");
                } else {
                    arrayList2.add(sleepAdvice);
                    str = str2;
                }
                a(strH, deviceUniqueId2, fitnessProtoV2$SleepStatisticsItemDataV2, arrayList3);
                sleepIndex.setHeartRateWarningLabel(fitnessProtoV2$SleepStatisticsItemDataV2.getHeartRateWarningLabel());
                ArrayList arrayList4 = new ArrayList();
                if (fitnessProtoV2$SleepStatisticsItemDataV2.getSleepBedCount() > 0) {
                    for (FitnessProto$SleepBedTimeData fitnessProto$SleepBedTimeData : fitnessProtoV2$SleepStatisticsItemDataV2.getSleepBedList()) {
                        SleepBedTimeData sleepBedTimeData = new SleepBedTimeData();
                        long j2 = j;
                        sleepBedTimeData.setType(fitnessProto$SleepBedTimeData.getType());
                        sleepBedTimeData.setDataTimestamp(fitnessProto$SleepBedTimeData.getDateTime() * j2);
                        arrayList4.add(sleepBedTimeData);
                        j = j2;
                    }
                }
                sleepIndex.setSleepBedTimeDataList(arrayList4);
                arrayList.add(sleepIndex);
                deviceUniqueId2 = deviceUniqueId;
            }
            boolean zB = !arrayList2.isEmpty() ? b(arrayList2) : true;
            boolean zC = !arrayList3.isEmpty() ? c(arrayList3) : true;
            DataInsertOption dataInsertOption = new DataInsertOption();
            dataInsertOption.setDataTable(1049);
            dataInsertOption.setDatas(arrayList);
            u8m u8mVar = new u8m();
            f2b.o(str, "Sleep statistics data start save, data size=" + data.size());
            c05.INSTANCE.b().insertSportHealthData(dataInsertOption).subscribe(u8mVar);
            boolean zA = u8mVar.a();
            if (!zA) {
                f2b.g(str, "Sleep statistics data save fail, data size=" + data.size());
            }
            return zA && zB && zC;
        }

        public Companion() {
        }
    }
}
