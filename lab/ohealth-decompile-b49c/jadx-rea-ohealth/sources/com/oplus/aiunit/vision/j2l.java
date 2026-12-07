package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import com.heytap.health.protocol.workout.WorkoutProto$RecoveryHeartRate;
import com.heytap.health.protocol.workout.WorkoutProto$SportsRecoveryHeartRateData;
import com.heytap.sporthealth.blib.Consistents;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/j2l;", "Lcom/oplus/aiunit/vision/o4e;", "<init>", "()V", "", ExifInterface.GPS_DIRECTION_TRUE, "()Ljava/lang/String;", "", "data", "Lcom/oplus/aiunit/vision/xze;", "e", "([B)Lcom/oplus/aiunit/vision/xze;", "Lcom/heytap/health/protocol/workout/WorkoutProto$SportsRecoveryHeartRateData;", "prePacketData", "", "d0", "(Lcom/heytap/health/protocol/workout/WorkoutProto$SportsRecoveryHeartRateData;)I", "", "e0", "(Lcom/heytap/health/protocol/workout/WorkoutProto$SportsRecoveryHeartRateData;)V", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class j2l extends o4e {
    public j2l() {
        super(4, 41, 42, 18);
    }

    @Override // com.oplus.aiunit.vision.o4e
    @NotNull
    public String T() {
        return "SportsRecoveryHRFetcher";
    }

    public final int d0(WorkoutProto$SportsRecoveryHeartRateData prePacketData) {
        if (prePacketData.getDataCount() == 0) {
            return -1;
        }
        return prePacketData.getData(prePacketData.getDataCount() - 1).getSportsEndTime();
    }

    @Override // com.oplus.aiunit.vision.o4e, com.oplus.aiunit.vision.wze
    @NotNull
    public ProcessPacketDataResult e(@NotNull byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ProcessPacketDataResult processPacketDataResult = new ProcessPacketDataResult(1, 0);
        try {
            WorkoutProto$SportsRecoveryHeartRateData from = WorkoutProto$SportsRecoveryHeartRateData.parseFrom(data);
            if (from == null) {
                processPacketDataResult.d(1);
                return processPacketDataResult;
            }
            e0(from);
            if (!mz4.q(from, this.e)) {
                processPacketDataResult.d(4);
                return processPacketDataResult;
            }
            int iD0 = d0(from);
            if (iD0 > 0) {
                g25.f(getDataType(), this.e, this.l, this.f);
            }
            processPacketDataResult.d(1);
            processPacketDataResult.c(iD0);
            return processPacketDataResult;
        } catch (Exception unused) {
            f2b.g("Data-Sync", T() + " errorPacketData=" + o1e.b(data));
            processPacketDataResult.d(3);
            return processPacketDataResult;
        }
    }

    public final void e0(WorkoutProto$SportsRecoveryHeartRateData data) {
        if (data.getDataCount() == 0) {
            f2b.o("Data-Sync", "RecoveryHR=" + o1e.c(data));
            return;
        }
        for (WorkoutProto$RecoveryHeartRate workoutProto$RecoveryHeartRate : data.getDataList()) {
            StringBuilder sb = new StringBuilder();
            Iterator<Byte> itIterator2 = workoutProto$RecoveryHeartRate.getHeartRate().iterator2();
            Intrinsics.checkNotNullExpressionValue(itIterator2, "iterator(...)");
            while (itIterator2.hasNext()) {
                sb.append(itIterator2.next().byteValue() & 255);
                sb.append(Consistents.CONTACT_DOS);
            }
            StringBuilder sb2 = new StringBuilder();
            for (Integer num : workoutProto$RecoveryHeartRate.getOffsetList()) {
                Intrinsics.checkNotNull(num);
                sb2.append(num.intValue());
                sb2.append(Consistents.CONTACT_DOS);
            }
            f2b.c("Data-Sync", "RecoveryHR startTime=" + workoutProto$RecoveryHeartRate.getStartTime() + " data=" + ((Object) sb) + " offsets=" + ((Object) sb2));
        }
    }
}
