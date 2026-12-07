package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import com.heytap.health.protocol.fitness.FitnessProto$SensorOsaData;
import com.heytap.health.protocol.fitness.FitnessProtoV2$SensorOsaDataV2;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.q1i;
import com.oplus.aiunit.vision.s4e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000bJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/p1i;", "Lcom/oplus/aiunit/vision/o4e;", "<init>", "()V", "", ExifInterface.GPS_DIRECTION_TRUE, "()Ljava/lang/String;", "", "data", "Lcom/oplus/aiunit/vision/xze;", "e", "([B)Lcom/oplus/aiunit/vision/xze;", "l0", "k0", "Lcom/heytap/health/protocol/fitness/FitnessProto$SensorOsaData;", "prePacketData", "", "f0", "(Lcom/heytap/health/protocol/fitness/FitnessProto$SensorOsaData;)I", "", "g0", "(Lcom/heytap/health/protocol/fitness/FitnessProto$SensorOsaData;)V", "Lcom/heytap/health/protocol/fitness/FitnessProtoV2$SensorOsaDataV2;", "h0", "(Lcom/heytap/health/protocol/fitness/FitnessProtoV2$SensorOsaDataV2;)V", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class p1i extends o4e {
    public p1i() {
        super(5, 100, 101, 22);
    }

    public static final String i0(FitnessProto$SensorOsaData fitnessProto$SensorOsaData, int i) {
        return fitnessProto$SensorOsaData.getState(i) + Consistents.CONTACT_DOS;
    }

    public static final String j0(FitnessProtoV2$SensorOsaDataV2 fitnessProtoV2$SensorOsaDataV2, int i) {
        return fitnessProtoV2$SensorOsaDataV2.getData(i).getState() + Consistents.CONTACT_DOS;
    }

    @Override // com.oplus.aiunit.vision.o4e
    @NotNull
    public String T() {
        return "SensorOsaDataFetcher";
    }

    @Override // com.oplus.aiunit.vision.o4e, com.oplus.aiunit.vision.wze
    @NotNull
    public ProcessPacketDataResult e(@NotNull byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return this.j ? l0(data) : k0(data);
    }

    public final int f0(FitnessProto$SensorOsaData prePacketData) {
        if (prePacketData.getStateCount() > 0) {
            return prePacketData.getStartTime() + ((prePacketData.getStateCount() - 1) * 60);
        }
        return 0;
    }

    public final void g0(final FitnessProto$SensorOsaData data) {
        if (ml0.n()) {
            f2b.o("Data-Sync", "SensorOsa data startTime=" + yfn.a(data.getStartTime() * 1000) + ", totalCount=" + data.getStateCount());
            s4e.a("Data-Sync", "SensorOsa", data.getStateCount(), 60, new s4e.a() { // from class: com.oplus.aiunit.vision.o1i
                @Override // com.oplus.aiunit.vision.s4e.a
                public final String a(int i) {
                    return p1i.i0(data, i);
                }
            });
        }
    }

    public final void h0(final FitnessProtoV2$SensorOsaDataV2 data) {
        if (ml0.n()) {
            f2b.o("Data-Sync", "SensorOsa data startTime=" + yfn.a(data.getStartTime() * 1000) + ", totalCount=" + data.getDataCount());
            s4e.a("Data-Sync", "SensorOsa", data.getDataCount(), 60, new s4e.a() { // from class: com.oplus.aiunit.vision.n1i
                @Override // com.oplus.aiunit.vision.s4e.a
                public final String a(int i) {
                    return p1i.j0(data, i);
                }
            });
        }
    }

    public final ProcessPacketDataResult k0(byte[] data) {
        ProcessPacketDataResult processPacketDataResult = new ProcessPacketDataResult(1, 0);
        try {
            FitnessProto$SensorOsaData from = FitnessProto$SensorOsaData.parseFrom(data);
            if (from == null) {
                processPacketDataResult.d(1);
                return processPacketDataResult;
            }
            f2b.o("Data-Sync", "On SensorOsaDataFetcher packet, index=" + R() + " startTime=" + yfn.a(from.getStartTime() * 1000) + " sensor_osa_data=" + from.getStateCount());
            g0(from);
            q1i.Companion aVar = q1i.INSTANCE;
            String deviceMac = this.e;
            Intrinsics.checkNotNullExpressionValue(deviceMac, "deviceMac");
            if (!aVar.a(from, deviceMac)) {
                processPacketDataResult.d(4);
                return processPacketDataResult;
            }
            int iF0 = f0(from);
            if (iF0 > 0) {
                r(getDataType(), iF0);
                v(from.getStartTime());
                u(iF0);
            }
            processPacketDataResult.d(1);
            processPacketDataResult.c(iF0);
            return processPacketDataResult;
        } catch (Exception unused) {
            f2b.g("Data-Sync", T() + " errorPacketData=" + o1e.b(data));
            processPacketDataResult.d(3);
            return processPacketDataResult;
        }
    }

    public final ProcessPacketDataResult l0(byte[] data) {
        ProcessPacketDataResult processPacketDataResult = new ProcessPacketDataResult(1, 0);
        try {
            FitnessProtoV2$SensorOsaDataV2 from = FitnessProtoV2$SensorOsaDataV2.parseFrom(data);
            if (from == null) {
                processPacketDataResult.d(1);
                return processPacketDataResult;
            }
            f2b.o("Data-Sync", "On SensorOsaDataFetcher packet, startTime=" + yfn.a(from.getStartTime() * 1000) + " sensor osa size=" + from.getDataCount());
            if (from.getDataList().isEmpty()) {
                processPacketDataResult.d(1);
                return processPacketDataResult;
            }
            h0(from);
            q1i.Companion aVar = q1i.INSTANCE;
            String deviceMac = this.e;
            Intrinsics.checkNotNullExpressionValue(deviceMac, "deviceMac");
            if (!aVar.b(from, deviceMac)) {
                processPacketDataResult.d(4);
                return processPacketDataResult;
            }
            int endTime = from.getEndTime();
            if (endTime > 0) {
                r(getDataType(), endTime);
                v(from.getStartTime());
                u(endTime);
                t(true);
            }
            processPacketDataResult.d(1);
            processPacketDataResult.c(endTime);
            return processPacketDataResult;
        } catch (Exception unused) {
            f2b.g("Data-Sync", T() + " errorPacketData=" + o1e.b(data));
            processPacketDataResult.d(3);
            return processPacketDataResult;
        }
    }
}
