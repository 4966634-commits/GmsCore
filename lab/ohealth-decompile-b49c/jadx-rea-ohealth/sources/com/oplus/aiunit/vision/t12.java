package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import com.heytap.health.protocol.fitness.FitnessProto$BreatheRateData;
import com.heytap.health.protocol.fitness.FitnessProto$BreatheRateDetailData;
import com.heytap.health.protocol.fitness.FitnessProtoV2$BreatheRateDataV2;
import com.oplus.aiunit.vision.u12;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0014\u001a\u00020\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/t12;", "Lcom/oplus/aiunit/vision/o4e;", "<init>", "()V", "", "Lcom/heytap/health/protocol/fitness/FitnessProto$BreatheRateDetailData;", "data", "", "dataStartTime", "", "e0", "(Ljava/util/List;I)V", "", ExifInterface.GPS_DIRECTION_TRUE, "()Ljava/lang/String;", "", "Lcom/oplus/aiunit/vision/xze;", "e", "([B)Lcom/oplus/aiunit/vision/xze;", "prePacketData", "d0", "(Ljava/util/List;I)I", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class t12 extends o4e {
    public t12() {
        super(5, 96, 97, 20);
    }

    private final void e0(List<FitnessProto$BreatheRateDetailData> data, int dataStartTime) {
        if (ml0.n()) {
            List<FitnessProto$BreatheRateDetailData> list = data;
            if (list.isEmpty()) {
                return;
            }
            int size = list.size();
            for (int i = 0; i < size; i++) {
                int minuteOffset = (data.get(i).getMinuteOffset() * 60) + dataStartTime;
                int breatheData = data.get(i).getBreatheData() & 3;
                int breatheData2 = data.get(i).getBreatheData() >> 2;
                f2b.o("Data-Sync", "Breathe rate data startTime=" + yfn.a(minuteOffset * 1000) + " confi=" + breatheData + ", breatheValue=" + breatheData2);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.o4e
    @NotNull
    public String T() {
        return "BreatheRateDataFetcher";
    }

    public final int d0(List<FitnessProto$BreatheRateDetailData> prePacketData, int dataStartTime) {
        if (prePacketData.isEmpty()) {
            return 0;
        }
        return dataStartTime + (((FitnessProto$BreatheRateDetailData) CollectionsKt.last((List) prePacketData)).getMinuteOffset() * 60);
    }

    @Override // com.oplus.aiunit.vision.o4e, com.oplus.aiunit.vision.wze
    @NotNull
    public ProcessPacketDataResult e(@NotNull byte[] data) {
        List<FitnessProto$BreatheRateDetailData> dataList;
        int startTime;
        Intrinsics.checkNotNullParameter(data, "data");
        ProcessPacketDataResult processPacketDataResult = new ProcessPacketDataResult(1, 0);
        try {
            if (this.j) {
                FitnessProtoV2$BreatheRateDataV2 from = FitnessProtoV2$BreatheRateDataV2.parseFrom(data);
                dataList = from.getDataList();
                startTime = from.getStartTime();
            } else {
                FitnessProto$BreatheRateData from2 = FitnessProto$BreatheRateData.parseFrom(data);
                dataList = from2.getDataList();
                startTime = from2.getStartTime();
            }
            f2b.o("Data-Sync", "On breathe rate data, startTime=" + yfn.a(startTime * 1000) + " data size=" + dataList.size());
            if (dataList.isEmpty()) {
                processPacketDataResult.d(1);
                return processPacketDataResult;
            }
            e0(dataList, startTime);
            u12.Companion aVar = u12.INSTANCE;
            String deviceMac = this.e;
            Intrinsics.checkNotNullExpressionValue(deviceMac, "deviceMac");
            if (!aVar.a(dataList, startTime, deviceMac)) {
                processPacketDataResult.d(4);
                return processPacketDataResult;
            }
            int iD0 = d0(dataList, startTime);
            if (iD0 > 0) {
                r(getDataType(), iD0);
                v(startTime);
                u(iD0);
                t(true);
                processPacketDataResult.d(1);
                processPacketDataResult.c(iD0);
            }
            return processPacketDataResult;
        } catch (Exception unused) {
            f2b.g("Data-Sync", T() + " errorPacketData=" + o1e.b(data));
            processPacketDataResult.d(3);
            return processPacketDataResult;
        }
    }
}
