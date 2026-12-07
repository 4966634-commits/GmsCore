package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import com.heytap.health.protocol.fitness.FitnessProto$Spo2Content;
import com.heytap.health.protocol.fitness.FitnessProto$Spo2NoticeData;
import com.heytap.health.protocol.fitness.FitnessProtoV2$Spo2NoticeDataV2;
import com.oplus.aiunit.vision.fwj;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\u00020\n2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/owj;", "Lcom/oplus/aiunit/vision/o4e;", "<init>", "()V", "", "Lcom/heytap/health/protocol/fitness/FitnessProto$Spo2Content;", "data", "", "d0", "(Ljava/util/List;)I", "", "e0", "(Ljava/util/List;)V", "", ExifInterface.GPS_DIRECTION_TRUE, "()Ljava/lang/String;", "", "Lcom/oplus/aiunit/vision/xze;", "e", "([B)Lcom/oplus/aiunit/vision/xze;", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class owj extends o4e {
    public owj() {
        super(5, 82, 83, 19);
    }

    private final int d0(List<FitnessProto$Spo2Content> data) {
        if (data.isEmpty()) {
            return 0;
        }
        return ((FitnessProto$Spo2Content) CollectionsKt.last((List) data)).getEndTime();
    }

    private final void e0(List<FitnessProto$Spo2Content> data) {
        if (ml0.n()) {
            List<FitnessProto$Spo2Content> list = data;
            if (list.isEmpty()) {
                return;
            }
            int size = list.size();
            for (int i = 0; i < size; i++) {
                int startTime = data.get(i).getStartTime();
                int endTime = data.get(i).getEndTime();
                int spo2ValueLowest = data.get(i).getSpo2ValueLowest();
                f2b.o("Data-Sync", "Spo2 notice data startTime=" + yfn.a(startTime * 1000) + " endTime=" + yfn.a(endTime * 1000) + ", spo2ValueLowest=" + spo2ValueLowest + ", spo2ValueLowest=" + spo2ValueLowest);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.o4e
    @NotNull
    public String T() {
        return "Spo2NoticeDataFetcher";
    }

    @Override // com.oplus.aiunit.vision.o4e, com.oplus.aiunit.vision.wze
    @NotNull
    public ProcessPacketDataResult e(@NotNull byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ProcessPacketDataResult processPacketDataResult = new ProcessPacketDataResult(1, 0);
        try {
            List<FitnessProto$Spo2Content> dataList = this.j ? FitnessProtoV2$Spo2NoticeDataV2.parseFrom(data).getDataList() : FitnessProto$Spo2NoticeData.parseFrom(data).getDataList();
            List<FitnessProto$Spo2Content> list = dataList;
            if (list == null || list.isEmpty()) {
                processPacketDataResult.d(1);
                return processPacketDataResult;
            }
            f2b.o("Data-Sync", "Spo2 notice data=" + o1e.c(dataList));
            e0(dataList);
            fwj.Companion aVar = fwj.INSTANCE;
            String deviceMac = this.e;
            Intrinsics.checkNotNullExpressionValue(deviceMac, "deviceMac");
            if (!aVar.r(dataList, deviceMac)) {
                processPacketDataResult.d(4);
                return processPacketDataResult;
            }
            int iD0 = d0(dataList);
            r(getDataType(), iD0);
            if (!list.isEmpty()) {
                v(dataList.get(0).getStartTime());
                u(iD0);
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
}
