package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import com.google.protobuf.ByteString;
import com.heytap.health.protocol.fitness.FitnessProto$SPO2NormalData;
import com.heytap.health.protocol.fitness.FitnessProto$SPO2SleepData;
import com.heytap.health.protocol.fitness.FitnessProto$Spo2Data;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.fwj;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/bwj;", "Lcom/oplus/aiunit/vision/o4e;", "<init>", "()V", "", ExifInterface.GPS_DIRECTION_TRUE, "()Ljava/lang/String;", "", "data", "Lcom/oplus/aiunit/vision/xze;", "e", "([B)Lcom/oplus/aiunit/vision/xze;", "Lcom/heytap/health/protocol/fitness/FitnessProto$Spo2Data;", "prePacketData", "", "d0", "(Lcom/heytap/health/protocol/fitness/FitnessProto$Spo2Data;)I", "", "e0", "(Lcom/heytap/health/protocol/fitness/FitnessProto$Spo2Data;)V", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class bwj extends o4e {
    public bwj() {
        super(5, 23, 24, 4);
    }

    @Override // com.oplus.aiunit.vision.o4e
    @NotNull
    public String T() {
        return "Spo2DataFetcher";
    }

    public final int d0(FitnessProto$Spo2Data prePacketData) {
        int startTime;
        List<FitnessProto$SPO2SleepData> sleepDataList = prePacketData.getSleepDataList();
        int startTime2 = (sleepDataList == null || sleepDataList.size() <= 0) ? 0 : prePacketData.getStartTime() + (((FitnessProto$SPO2SleepData) CollectionsKt.last((List) sleepDataList)).getMinuteOffset() * 60) + 1;
        FitnessProto$SPO2NormalData normalData = prePacketData.getNormalData();
        return (normalData == null || normalData.getSecondOffsetList() == null || normalData.getSecondOffsetCount() <= 0 || (startTime = (prePacketData.getStartTime() + normalData.getSecondOffset(normalData.getSecondOffsetCount() + (-1))) + 1) <= startTime2) ? startTime2 : startTime;
    }

    @Override // com.oplus.aiunit.vision.o4e, com.oplus.aiunit.vision.wze
    @NotNull
    public ProcessPacketDataResult e(@NotNull byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ProcessPacketDataResult processPacketDataResult = new ProcessPacketDataResult(1, 0);
        try {
            FitnessProto$Spo2Data from = FitnessProto$Spo2Data.parseFrom(data);
            if (from == null) {
                processPacketDataResult.d(1);
                return processPacketDataResult;
            }
            f2b.o("Data-Sync", "On BloodOxygenData packet, index=" + R() + " startTime=" + yfn.a(from.getStartTime() * 1000) + " sleepSize=" + from.getSleepDataCount());
            e0(from);
            fwj.Companion aVar = fwj.INSTANCE;
            String deviceMac = this.e;
            Intrinsics.checkNotNullExpressionValue(deviceMac, "deviceMac");
            if (!aVar.j(from, deviceMac)) {
                processPacketDataResult.d(4);
                return processPacketDataResult;
            }
            int iD0 = d0(from);
            if (iD0 > 0) {
                r(getDataType(), iD0);
                v(from.getStartTime());
                u(iD0);
                t(true);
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

    public final void e0(FitnessProto$Spo2Data data) {
        if (ml0.n()) {
            StringBuilder sb = new StringBuilder();
            List<FitnessProto$SPO2SleepData> sleepDataList = data.getSleepDataList();
            FitnessProto$SPO2NormalData normalData = data.getNormalData();
            if (sleepDataList != null) {
                Iterator<FitnessProto$SPO2SleepData> it = sleepDataList.iterator();
                while (it.hasNext()) {
                    ByteString spo2 = it.next().getSpo2();
                    sb.setLength(0);
                    int size = spo2.size();
                    for (int i = 0; i < size; i++) {
                        sb.append((int) spo2.byteAt(i));
                        sb.append(Consistents.CONTACT_DOS);
                    }
                    f2b.o("Data-Sync", "Sleep SPO2 minute data startTime=" + yfn.a((data.getStartTime() + (r8.getMinuteOffset() * 60)) * 1000) + " size=" + spo2.size() + ", values=" + ((Object) sb));
                }
            }
            if (normalData != null) {
                sb.setLength(0);
                ByteString spo22 = normalData.getSpo2();
                List<Integer> secondOffsetList = normalData.getSecondOffsetList();
                int size2 = spo22.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    sb.append((int) spo22.byteAt(i2));
                    sb.append("->");
                    Integer num = secondOffsetList.get(i2);
                    Intrinsics.checkNotNullExpressionValue(num, "get(...)");
                    sb.append(num.intValue());
                    sb.append(Consistents.CONTACT_DOS);
                }
                f2b.o("Data-Sync", "Normal SPO2 startTime=" + yfn.a(data.getStartTime() * 1000) + ", values=" + ((Object) sb));
            }
        }
    }
}
