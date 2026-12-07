package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.wristtemperature.WristTemperature;
import com.heytap.databaseengine.model.wristtemperature.WristTemperatureStat;
import com.heytap.databaseengine.option.DataInsertOption;
import com.heytap.health.protocol.fitness.FitnessProto$WristTemperatureIndex;
import com.heytap.health.protocol.fitness.FitnessProto$WristTemperatureRecord;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/fxp;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class fxp {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\f\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000f\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/fxp$a;", "", "<init>", "()V", "", "Lcom/heytap/health/protocol/fitness/FitnessProto$WristTemperatureRecord;", "data", "", "dataStartTime", "", "deviceMac", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;ILjava/lang/String;)Z", "Lcom/heytap/health/protocol/fitness/FitnessProto$WristTemperatureIndex;", "b", "(Ljava/util/List;Ljava/lang/String;)Z", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nWristTemperatureDataRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WristTemperatureDataRepository.kt\ncom/heytap/device/data/storage/WristTemperatureDataRepository$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,104:1\n1869#2,2:105\n1869#2,2:107\n*S KotlinDebug\n*F\n+ 1 WristTemperatureDataRepository.kt\ncom/heytap/device/data/storage/WristTemperatureDataRepository$Companion\n*L\n36#1:105,2\n77#1:107,2\n*E\n"})
    /* renamed from: com.oplus.aiunit.vision.fxp$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(@NotNull List<FitnessProto$WristTemperatureRecord> data, int dataStartTime, @NotNull String deviceMac) throws InterruptedException {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(deviceMac, "deviceMac");
            ArrayList arrayList = new ArrayList();
            for (FitnessProto$WristTemperatureRecord fitnessProto$WristTemperatureRecord : data) {
                WristTemperature wristTemperature = new WristTemperature();
                wristTemperature.setSsoid(c05.INSTANCE.d());
                wristTemperature.setDataClient(deviceMac);
                wristTemperature.setClientModel(oz4.a(deviceMac));
                long minuteOffset = ((fitnessProto$WristTemperatureRecord.getMinuteOffset() * 60) + dataStartTime) * 1000;
                wristTemperature.setStartTimestamp(minuteOffset);
                wristTemperature.setEndTimestamp(minuteOffset + 60000);
                int value = fitnessProto$WristTemperatureRecord.getValue() & 3;
                int value2 = (fitnessProto$WristTemperatureRecord.getValue() >> 2) & 1;
                int value3 = (fitnessProto$WristTemperatureRecord.getValue() >> 3) & 8191;
                wristTemperature.setStatus(value);
                wristTemperature.setConfidence(value2);
                wristTemperature.setValue(value3);
                wristTemperature.setBaseLine(fitnessProto$WristTemperatureRecord.getBaselineMinuteValue());
                arrayList.add(wristTemperature);
            }
            DataInsertOption dataInsertOption = new DataInsertOption();
            dataInsertOption.setDataTable(1063);
            dataInsertOption.setDatas(arrayList);
            u8m u8mVar = new u8m();
            c05.INSTANCE.b().insertSportHealthData(dataInsertOption).subscribe(u8mVar);
            boolean zA = u8mVar.a();
            if (!zA) {
                f2b.g("Data-Sync", "Wrist temperature data save fail, data size=" + arrayList.size());
            }
            return zA;
        }

        public final boolean b(@NotNull List<FitnessProto$WristTemperatureIndex> data, @NotNull String deviceMac) throws InterruptedException {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(deviceMac, "deviceMac");
            ArrayList arrayList = new ArrayList();
            for (FitnessProto$WristTemperatureIndex fitnessProto$WristTemperatureIndex : data) {
                WristTemperatureStat wristTemperatureStat = new WristTemperatureStat();
                wristTemperatureStat.setSsoid(c05.INSTANCE.d());
                wristTemperatureStat.setDataClient(deviceMac);
                wristTemperatureStat.setClientModel(oz4.a(deviceMac));
                wristTemperatureStat.setDate(h55.i(fitnessProto$WristTemperatureIndex.getTimeStamp() * 1000));
                wristTemperatureStat.setUpdateTimestamp(System.currentTimeMillis());
                wristTemperatureStat.setWristTemperature(fitnessProto$WristTemperatureIndex.getTypicalValue());
                wristTemperatureStat.setConfidence(fitnessProto$WristTemperatureIndex.getConfidence());
                wristTemperatureStat.setDayBaseLineWristTemperature(fitnessProto$WristTemperatureIndex.getBaselineDay());
                wristTemperatureStat.setSymptoms(fitnessProto$WristTemperatureIndex.getSymptoms());
                wristTemperatureStat.setActions(fitnessProto$WristTemperatureIndex.getBehaviors());
                arrayList.add(wristTemperatureStat);
            }
            DataInsertOption dataInsertOption = new DataInsertOption();
            dataInsertOption.setDataTable(1064);
            dataInsertOption.setDatas(arrayList);
            u8m u8mVar = new u8m();
            c05.INSTANCE.b().insertSportHealthData(dataInsertOption).subscribe(u8mVar);
            boolean zA = u8mVar.a();
            if (!zA) {
                f2b.g("Data-Sync", "Wrist temperature data save fail, data size=" + arrayList.size());
            }
            return zA;
        }

        public Companion() {
        }
    }
}
