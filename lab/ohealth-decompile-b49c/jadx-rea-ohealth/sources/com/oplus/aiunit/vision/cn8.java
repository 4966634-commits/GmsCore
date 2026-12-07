package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import com.heytap.health.protocol.fitness.FitnessProto$HrvData;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.s4e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/cn8;", "Lcom/oplus/aiunit/vision/o4e;", "<init>", "()V", "", ExifInterface.GPS_DIRECTION_TRUE, "()Ljava/lang/String;", "", "data", "Lcom/oplus/aiunit/vision/xze;", "e", "([B)Lcom/oplus/aiunit/vision/xze;", "Lcom/heytap/health/protocol/fitness/FitnessProto$HrvData;", "", "e0", "(Lcom/heytap/health/protocol/fitness/FitnessProto$HrvData;)I", "", "f0", "(Lcom/heytap/health/protocol/fitness/FitnessProto$HrvData;)V", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class cn8 extends o4e {
    public cn8() {
        super(5, 57, 58, 15);
    }

    public static final String g0(FitnessProto$HrvData fitnessProto$HrvData, int i) {
        return fitnessProto$HrvData.getState(i) + Consistents.CONTACT_DOS;
    }

    @Override // com.oplus.aiunit.vision.o4e
    @NotNull
    public String T() {
        return "HRVDataFetcher";
    }

    @Override // com.oplus.aiunit.vision.o4e, com.oplus.aiunit.vision.wze
    @NotNull
    public ProcessPacketDataResult e(@NotNull byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ProcessPacketDataResult processPacketDataResult = new ProcessPacketDataResult(1, 0);
        try {
            FitnessProto$HrvData from = FitnessProto$HrvData.parseFrom(data);
            if (from == null) {
                processPacketDataResult.d(1);
                return processPacketDataResult;
            }
            f0(from);
            if (!mz4.o(from, this.e)) {
                processPacketDataResult.d(4);
                return processPacketDataResult;
            }
            int iE0 = e0(from);
            r(getDataType(), iE0);
            v(from.getStartTime());
            u(iE0);
            processPacketDataResult.d(1);
            processPacketDataResult.c(iE0);
            t(true);
            return processPacketDataResult;
        } catch (Exception unused) {
            f2b.g("Data-Sync", T() + " errorPacketData=" + o1e.b(data));
            processPacketDataResult.d(3);
            return processPacketDataResult;
        }
    }

    public final int e0(FitnessProto$HrvData data) {
        return data.getStartTime() + ((data.getStateCount() - 1) * 60);
    }

    public final void f0(final FitnessProto$HrvData data) {
        if (ml0.n()) {
            f2b.o("Data-Sync", "HRV data startTime=" + yfn.a(data.getStartTime() * 1000) + ", totalCount=" + data.getStateCount());
            s4e.a("Data-Sync", "HRV", data.getStateCount(), 60, new s4e.a() { // from class: com.oplus.aiunit.vision.bn8
                @Override // com.oplus.aiunit.vision.s4e.a
                public final String a(int i) {
                    return cn8.g0(data, i);
                }
            });
        }
    }
}
