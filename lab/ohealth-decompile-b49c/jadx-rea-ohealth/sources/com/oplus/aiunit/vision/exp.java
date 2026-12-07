package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import com.heytap.health.protocol.fitness.FitnessProto$WristTemperatureData;
import com.heytap.health.protocol.fitness.FitnessProto$WristTemperatureRecord;
import com.heytap.health.protocol.fitness.FitnessProtoV2$WristTemperatureDataV2;
import com.oplus.aiunit.vision.fxp;
import com.oplus.aiunit.vision.s4e;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ%\u0010\f\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/exp;", "Lcom/oplus/aiunit/vision/o4e;", "<init>", "()V", "", "Lcom/heytap/health/protocol/fitness/FitnessProto$WristTemperatureRecord;", "data", "", "dataStartTime", "e0", "(Ljava/util/List;I)I", "", "f0", "(Ljava/util/List;I)V", "", ExifInterface.GPS_DIRECTION_TRUE, "()Ljava/lang/String;", "", "Lcom/oplus/aiunit/vision/xze;", "e", "([B)Lcom/oplus/aiunit/vision/xze;", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class exp extends o4e {
    public exp() {
        super(5, 120, 121, 28);
    }

    private final int e0(List<FitnessProto$WristTemperatureRecord> data, int dataStartTime) {
        return data.isEmpty() ? dataStartTime : dataStartTime + (((FitnessProto$WristTemperatureRecord) CollectionsKt.last((List) data)).getMinuteOffset() * 60) + 60;
    }

    private final void f0(final List<FitnessProto$WristTemperatureRecord> data, final int dataStartTime) {
        if (ml0.n()) {
            f2b.o("Data-Sync", "WristTemperature Data startTime=" + yfn.a(dataStartTime * 1000) + ", totalCount=" + data.size());
            s4e.a("Data-Sync", "WristTemperature", data.size(), 60, new s4e.a() { // from class: com.oplus.aiunit.vision.dxp
                @Override // com.oplus.aiunit.vision.s4e.a
                public final String a(int i) {
                    return exp.g0(data, dataStartTime, i);
                }
            });
        }
    }

    public static final String g0(List list, int i, int i2) {
        FitnessProto$WristTemperatureRecord fitnessProto$WristTemperatureRecord = (FitnessProto$WristTemperatureRecord) list.get(i2);
        return " time = " + yfn.a((i + (fitnessProto$WristTemperatureRecord.getMinuteOffset() * 60)) * 1000) + " status = " + (fitnessProto$WristTemperatureRecord.getValue() & 3) + " confidence = " + ((fitnessProto$WristTemperatureRecord.getValue() >> 2) & 1) + " value = " + ((fitnessProto$WristTemperatureRecord.getValue() >> 3) & 8191);
    }

    @Override // com.oplus.aiunit.vision.o4e
    @NotNull
    public String T() {
        return "WristTemperatureDataFetcher";
    }

    @Override // com.oplus.aiunit.vision.o4e, com.oplus.aiunit.vision.wze
    @NotNull
    public ProcessPacketDataResult e(@NotNull byte[] data) {
        List<FitnessProto$WristTemperatureRecord> recordsList;
        int startTime;
        Intrinsics.checkNotNullParameter(data, "data");
        ProcessPacketDataResult processPacketDataResult = new ProcessPacketDataResult(1, 0);
        try {
            if (this.j) {
                FitnessProtoV2$WristTemperatureDataV2 from = FitnessProtoV2$WristTemperatureDataV2.parseFrom(data);
                recordsList = from.getRecordsList();
                startTime = from.getStartTime();
            } else {
                FitnessProto$WristTemperatureData from2 = FitnessProto$WristTemperatureData.parseFrom(data);
                recordsList = from2.getRecordsList();
                startTime = from2.getStartTime();
            }
            List<FitnessProto$WristTemperatureRecord> list = recordsList;
            if (list == null || list.isEmpty()) {
                processPacketDataResult.d(1);
                return processPacketDataResult;
            }
            f2b.o("Data-Sync", "On WristTemperature packet, index = " + R() + " time = " + yfn.a(startTime * 1000));
            f0(recordsList, startTime);
            fxp.Companion aVar = fxp.INSTANCE;
            String deviceMac = this.e;
            Intrinsics.checkNotNullExpressionValue(deviceMac, "deviceMac");
            if (!aVar.a(recordsList, startTime, deviceMac)) {
                processPacketDataResult.d(4);
                return processPacketDataResult;
            }
            int iE0 = e0(recordsList, startTime);
            r(getDataType(), iE0);
            v(startTime);
            u(iE0);
            processPacketDataResult.d(1);
            processPacketDataResult.c(iE0);
            return processPacketDataResult;
        } catch (Exception unused) {
            f2b.g("Data-Sync", T() + " errorPacketData=" + o1e.b(data));
            processPacketDataResult.d(3);
            return processPacketDataResult;
        }
    }
}
