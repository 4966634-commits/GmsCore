package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.HeartRate;
import com.heytap.databaseengine.model.HeartRateWarning;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengine.option.DataInsertOption;
import com.heytap.health.protocol.fitness.FitnessProto$HeartRateContent;
import com.heytap.health.protocol.fitness.FitnessProto$HeartRateItem;
import com.heytap.health.protocol.fitness.FitnessProto$HeartRateStat;
import com.oplus.aiunit.vision.c05;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/p49;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class p49 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\u000e\u001a\u00020\r2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0012\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00042\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0015\u001a\u00020\r2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00140\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0015\u0010\u0013J9\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/p49$a;", "", "<init>", "()V", "", "Lcom/heytap/health/protocol/fitness/FitnessProto$HeartRateItem;", "data", "", "dataInterval", "dataStartTime", "", "deviceUniqueId", "dataType", "", "b", "(Ljava/util/List;IILjava/lang/String;I)Z", "Lcom/heytap/health/protocol/fitness/FitnessProto$HeartRateContent;", "noticeData", "c", "(Ljava/util/List;Ljava/lang/String;)Z", "Lcom/heytap/health/protocol/fitness/FitnessProto$HeartRateStat;", "d", "reliability", "heartRateValue", "heartRateType", "", "dataTime", "Lcom/heytap/databaseengine/model/HeartRate;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/Integer;IIJLjava/lang/String;)Lcom/heytap/databaseengine/model/HeartRate;", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.p49$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final HeartRate a(Integer reliability, int heartRateValue, int heartRateType, long dataTime, String deviceUniqueId) {
            HeartRate heartRate = new HeartRate();
            heartRate.setDisplay(1);
            heartRate.setSsoid(c05.INSTANCE.d());
            heartRate.setDeviceUniqueId(deviceUniqueId);
            heartRate.setDataCreatedTimestamp(dataTime);
            heartRate.setHeartRateType(heartRateType);
            heartRate.setHeartRateValue(heartRateValue);
            return heartRate;
        }

        public final boolean b(@NotNull List<FitnessProto$HeartRateItem> data, int dataInterval, int dataStartTime, @NotNull String deviceUniqueId, int dataType) throws InterruptedException {
            Intrinsics.checkNotNullParameter(data, "data");
            String deviceUniqueId2 = deviceUniqueId;
            Intrinsics.checkNotNullParameter(deviceUniqueId2, "deviceUniqueId");
            ArrayList arrayList = new ArrayList();
            int i = dataInterval == 0 ? 60 : dataInterval;
            Iterator<FitnessProto$HeartRateItem> it = data.iterator();
            while (true) {
                int i2 = 1;
                if (!it.hasNext()) {
                    break;
                }
                FitnessProto$HeartRateItem next = it.next();
                long timeOffset = dataStartTime + (next.getTimeOffset() * i);
                int type = next.getType();
                if (dataType != 6) {
                    i2 = type;
                }
                arrayList.add(a(Integer.valueOf(next.getReliability()), next.getHeartRate(), i2, timeOffset * 1000, deviceUniqueId2));
                deviceUniqueId2 = deviceUniqueId;
            }
            if (arrayList.size() == 0) {
                return true;
            }
            Object obj = arrayList.get(0);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.heytap.databaseengine.model.HeartRate");
            long dataCreatedTimestamp = ((HeartRate) obj).getDataCreatedTimestamp();
            Object obj2 = arrayList.get(arrayList.size() - 1);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.heytap.databaseengine.model.HeartRate");
            long dataCreatedTimestamp2 = ((HeartRate) obj2).getDataCreatedTimestamp();
            c05.Companion companion = c05.INSTANCE;
            f2b.o("Data-Sync", "Save Heart rate, startTime=" + companion.a(dataCreatedTimestamp) + " endTime=" + companion.a(dataCreatedTimestamp2) + ", Start save, size=" + arrayList.size());
            DataInsertOption dataInsertOption = new DataInsertOption();
            dataInsertOption.setDataTable(1008);
            dataInsertOption.setDatas(arrayList);
            u8m u8mVar = new u8m();
            companion.b().insertSportHealthData(dataInsertOption).subscribe(u8mVar);
            boolean zA = u8mVar.a();
            if (!zA) {
                f2b.o("Data-Sync", "Save Heart rate, startTime=" + companion.a(dataCreatedTimestamp) + " endTime=" + companion.a(dataCreatedTimestamp2) + ", Save fail,  size=" + arrayList.size());
            }
            return zA;
        }

        public final boolean c(@NotNull List<FitnessProto$HeartRateContent> noticeData, @NotNull String deviceUniqueId) throws InterruptedException {
            Intrinsics.checkNotNullParameter(noticeData, "noticeData");
            Intrinsics.checkNotNullParameter(deviceUniqueId, "deviceUniqueId");
            ArrayList arrayList = new ArrayList();
            for (FitnessProto$HeartRateContent fitnessProto$HeartRateContent : noticeData) {
                HeartRateWarning heartRateWarning = new HeartRateWarning();
                heartRateWarning.setDeviceUniqueId(deviceUniqueId);
                heartRateWarning.setSsoid(c05.INSTANCE.d());
                heartRateWarning.setStartTimestamp(fitnessProto$HeartRateContent.getStartTime() * 1000);
                heartRateWarning.setEndTimestamp(fitnessProto$HeartRateContent.getEndTime() * 1000);
                heartRateWarning.setMaxHeartRateThreshold(fitnessProto$HeartRateContent.getHeartRateHighest());
                heartRateWarning.setMinHeartRateThreshold(fitnessProto$HeartRateContent.getHeartRateLowest());
                heartRateWarning.setMaxHeartRate(fitnessProto$HeartRateContent.getHeartRateValueMax());
                heartRateWarning.setMinHeartRate(fitnessProto$HeartRateContent.getHeartRateValueMin());
                heartRateWarning.setWarningHeartRateType(fitnessProto$HeartRateContent.getHeartRateType());
                heartRateWarning.setWarningType(fitnessProto$HeartRateContent.getHeartRateAlarmType());
                arrayList.add(heartRateWarning);
            }
            DataInsertOption dataInsertOption = new DataInsertOption();
            dataInsertOption.setDataTable(1019);
            dataInsertOption.setDatas(arrayList);
            u8m u8mVar = new u8m();
            c05.Companion companion = c05.INSTANCE;
            companion.b().insertSportHealthData(dataInsertOption).subscribe(u8mVar);
            boolean zA = u8mVar.a();
            if (!zA) {
                long startTimestamp = ((SportHealthData) arrayList.get(0)).getStartTimestamp();
                long endTimestamp = ((SportHealthData) arrayList.get(arrayList.size() - 1)).getEndTimestamp();
                f2b.o("Data-Sync", "Save Heart rate notice fail, startTime=" + companion.a(startTimestamp) + " endTime=" + companion.a(endTimestamp) + ", Save fail,  size=" + arrayList.size());
            }
            return zA;
        }

        @JvmStatic
        public final boolean d(@NotNull List<FitnessProto$HeartRateStat> data, @NotNull String deviceUniqueId) throws InterruptedException {
            Companion companion;
            String str;
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(deviceUniqueId, "deviceUniqueId");
            ArrayList arrayList = new ArrayList();
            for (FitnessProto$HeartRateStat fitnessProto$HeartRateStat : data) {
                long timestamp = fitnessProto$HeartRateStat.getTimestamp() * 1000;
                if (fitnessProto$HeartRateStat.getRestHeartRate() > 0) {
                    companion = this;
                    str = deviceUniqueId;
                    arrayList.add(companion.a(null, fitnessProto$HeartRateStat.getRestHeartRate(), 1, timestamp, str));
                } else {
                    companion = this;
                    str = deviceUniqueId;
                }
                if (fitnessProto$HeartRateStat.getSleepHeartRate() > 0) {
                    arrayList.add(companion.a(null, fitnessProto$HeartRateStat.getSleepHeartRate(), 5, timestamp, str));
                }
                if (fitnessProto$HeartRateStat.getAvgWalkHeartRate() > 0) {
                    arrayList.add(companion.a(null, fitnessProto$HeartRateStat.getAvgWalkHeartRate(), 4, timestamp, str));
                }
                this = companion;
                deviceUniqueId = str;
            }
            if (arrayList.size() == 0) {
                return true;
            }
            Object obj = arrayList.get(0);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.heytap.databaseengine.model.HeartRate");
            long dataCreatedTimestamp = ((HeartRate) obj).getDataCreatedTimestamp();
            Object obj2 = arrayList.get(arrayList.size() - 1);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.heytap.databaseengine.model.HeartRate");
            long dataCreatedTimestamp2 = ((HeartRate) obj2).getDataCreatedTimestamp();
            c05.Companion companion2 = c05.INSTANCE;
            f2b.o("Data-Sync", "Save Heart rate stat, startTime=" + companion2.a(dataCreatedTimestamp) + " endTime=" + companion2.a(dataCreatedTimestamp2) + ", Start save, size=" + arrayList.size());
            DataInsertOption dataInsertOption = new DataInsertOption();
            dataInsertOption.setDataTable(1008);
            dataInsertOption.setDatas(arrayList);
            u8m u8mVar = new u8m();
            companion2.b().insertSportHealthData(dataInsertOption).subscribe(u8mVar);
            boolean zA = u8mVar.a();
            if (!zA) {
                f2b.o("Data-Sync", "Save Heart rate stat fail, startTime=" + companion2.a(dataCreatedTimestamp) + " endTime=" + companion2.a(dataCreatedTimestamp2) + ", size=" + arrayList.size());
            }
            return zA;
        }

        public Companion() {
        }
    }

    @JvmStatic
    public static final boolean a(@NotNull List<FitnessProto$HeartRateStat> list, @NotNull String str) {
        return INSTANCE.d(list, str);
    }
}
