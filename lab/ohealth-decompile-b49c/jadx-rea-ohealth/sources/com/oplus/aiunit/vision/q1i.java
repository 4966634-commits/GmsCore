package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.snore.SensorOsaData;
import com.heytap.databaseengine.option.DataInsertOption;
import com.heytap.health.protocol.fitness.FitnessProto$SensorOsaData;
import com.heytap.health.protocol.fitness.FitnessProtoV2$SensorOsaDataV2;
import com.heytap.health.protocol.fitness.FitnessProtoV2$SensorOsaItemDataV2;
import com.oplus.aiunit.vision.c05;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/q1i;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class q1i {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/q1i$a;", "", "<init>", "()V", "Lcom/heytap/health/protocol/fitness/FitnessProto$SensorOsaData;", "data", "", "deviceUniqueId", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/protocol/fitness/FitnessProto$SensorOsaData;Ljava/lang/String;)Z", "Lcom/heytap/health/protocol/fitness/FitnessProtoV2$SensorOsaDataV2;", "b", "(Lcom/heytap/health/protocol/fitness/FitnessProtoV2$SensorOsaDataV2;Ljava/lang/String;)Z", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.q1i$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(@NotNull FitnessProto$SensorOsaData data, @NotNull String deviceUniqueId) throws InterruptedException {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(deviceUniqueId, "deviceUniqueId");
            List<Integer> stateList = data.getStateList();
            long jE = c05.INSTANCE.e(data.getStartTime());
            ArrayList arrayList = new ArrayList();
            int size = stateList.size();
            for (int i = 0; i < size; i++) {
                SensorOsaData sensorOsaData = new SensorOsaData();
                sensorOsaData.setSsoid(c05.INSTANCE.d());
                Integer num = stateList.get(i);
                Intrinsics.checkNotNullExpressionValue(num, "get(...)");
                sensorOsaData.setValue(num.intValue());
                sensorOsaData.setType(0);
                sensorOsaData.setDeviceUniqueId(deviceUniqueId);
                sensorOsaData.setDataTimestamp((i * 60 * 1000) + jE);
                arrayList.add(sensorOsaData);
            }
            DataInsertOption dataInsertOption = new DataInsertOption();
            dataInsertOption.setDataTable(1045);
            dataInsertOption.setDatas(arrayList);
            u8m u8mVar = new u8m();
            c05.Companion companion = c05.INSTANCE;
            companion.b().insertSportHealthData(dataInsertOption).subscribe(u8mVar);
            boolean zA = u8mVar.a();
            if (!zA) {
                f2b.g("Data-Sync", "Sensor osa data save fail, data startTime=" + companion.a(data.getStartTime() * 1000) + ", size=" + data.getStateCount());
            }
            return zA;
        }

        public final boolean b(@NotNull FitnessProtoV2$SensorOsaDataV2 data, @NotNull String deviceUniqueId) throws InterruptedException {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(deviceUniqueId, "deviceUniqueId");
            List<FitnessProtoV2$SensorOsaItemDataV2> dataList = data.getDataList();
            long jE = c05.INSTANCE.e(data.getStartTime());
            ArrayList arrayList = new ArrayList();
            int size = dataList.size();
            for (int i = 0; i < size; i++) {
                SensorOsaData sensorOsaData = new SensorOsaData();
                sensorOsaData.setSsoid(c05.INSTANCE.d());
                sensorOsaData.setValue(dataList.get(i).getState());
                sensorOsaData.setType(0);
                sensorOsaData.setDeviceUniqueId(deviceUniqueId);
                sensorOsaData.setDataTimestamp((dataList.get(i).getTimeOffset() * 60 * 1000) + jE);
                arrayList.add(sensorOsaData);
            }
            DataInsertOption dataInsertOption = new DataInsertOption();
            dataInsertOption.setDataTable(1045);
            dataInsertOption.setDatas(arrayList);
            u8m u8mVar = new u8m();
            c05.Companion companion = c05.INSTANCE;
            companion.b().insertSportHealthData(dataInsertOption).subscribe(u8mVar);
            boolean zA = u8mVar.a();
            if (!zA) {
                f2b.g("Data-Sync", "Sensor osa data save fail, data startTime=" + companion.a(data.getStartTime() * 1000) + ", size=" + data.getDataCount());
            }
            return zA;
        }

        public Companion() {
        }
    }
}
