package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.BreathRate;
import com.heytap.databaseengine.option.DataInsertOption;
import com.heytap.health.protocol.fitness.FitnessProto$BreatheRateDetailData;
import com.oplus.aiunit.vision.c05;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/u12;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class u12 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\f\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/u12$a;", "", "<init>", "()V", "", "Lcom/heytap/health/protocol/fitness/FitnessProto$BreatheRateDetailData;", "data", "", "dataStartTime", "", "deviceUniqueId", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;ILjava/lang/String;)Z", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.u12$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(@NotNull List<FitnessProto$BreatheRateDetailData> data, int dataStartTime, @NotNull String deviceUniqueId) throws InterruptedException {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(deviceUniqueId, "deviceUniqueId");
            ArrayList arrayList = new ArrayList();
            List<FitnessProto$BreatheRateDetailData> list = data;
            if (list.isEmpty()) {
                f2b.g("Data-Sync", "Breathe rate data is null");
                return true;
            }
            int size = list.size();
            for (int i = 0; i < size; i++) {
                int breatheData = data.get(i).getBreatheData() & 3;
                int breatheData2 = data.get(i).getBreatheData() >> 2;
                BreathRate breathRate = new BreathRate();
                breathRate.setSsoid(c05.INSTANCE.d());
                breathRate.setDeviceUniqueId(deviceUniqueId);
                breathRate.setConfig(Integer.valueOf(breatheData));
                breathRate.setDataCreatedTimestamp((dataStartTime + (data.get(i).getMinuteOffset() * 60)) * 1000);
                breathRate.setValue(Integer.valueOf(breatheData2));
                arrayList.add(breathRate);
            }
            DataInsertOption dataInsertOption = new DataInsertOption();
            dataInsertOption.setDataTable(1048);
            dataInsertOption.setDatas(arrayList);
            u8m u8mVar = new u8m();
            c05.Companion companion = c05.INSTANCE;
            companion.b().insertSportHealthData(dataInsertOption).subscribe(u8mVar);
            boolean zA = u8mVar.a();
            if (!zA) {
                f2b.g("Data-Sync", "Breathe rate data save fail, data startTime=" + companion.a(dataStartTime * 1000) + ", size=" + data.size());
            }
            return zA;
        }

        public Companion() {
        }
    }
}
