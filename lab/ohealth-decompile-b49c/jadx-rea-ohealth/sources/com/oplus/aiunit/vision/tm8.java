package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import com.heytap.health.protocol.fitness.FitnessProto$HeartRateContent;
import com.heytap.health.protocol.fitness.FitnessProto$HeartRateNoticeData;
import com.heytap.health.protocol.fitness.FitnessProtoV2$HeartRateNoticeDataV2;
import com.oplus.aiunit.vision.p49;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000f\u001a\u00020\u000e2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/tm8;", "Lcom/oplus/aiunit/vision/o4e;", "<init>", "()V", "", ExifInterface.GPS_DIRECTION_TRUE, "()Ljava/lang/String;", "", "data", "Lcom/oplus/aiunit/vision/xze;", "e", "([B)Lcom/oplus/aiunit/vision/xze;", "", "Lcom/heytap/health/protocol/fitness/FitnessProto$HeartRateContent;", "", "d0", "(Ljava/util/List;)I", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class tm8 extends o4e {
    public tm8() {
        super(5, 46, 47, 13);
    }

    @Override // com.oplus.aiunit.vision.o4e
    @NotNull
    public String T() {
        return "HRNoticeDataFetcher";
    }

    public final int d0(List<FitnessProto$HeartRateContent> data) {
        if (data.isEmpty()) {
            return 0;
        }
        return ((FitnessProto$HeartRateContent) CollectionsKt.last((List) data)).getEndTime();
    }

    @Override // com.oplus.aiunit.vision.o4e, com.oplus.aiunit.vision.wze
    @NotNull
    public ProcessPacketDataResult e(@NotNull byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ProcessPacketDataResult processPacketDataResult = new ProcessPacketDataResult(1, 0);
        try {
            List<FitnessProto$HeartRateContent> dataList = this.j ? FitnessProtoV2$HeartRateNoticeDataV2.parseFrom(data).getDataList() : FitnessProto$HeartRateNoticeData.parseFrom(data).getDataList();
            List<FitnessProto$HeartRateContent> list = dataList;
            if (list == null || list.isEmpty()) {
                processPacketDataResult.d(1);
                return processPacketDataResult;
            }
            f2b.c("Data-Sync", "HeartRateNotice data=" + o1e.c(dataList));
            p49.Companion aVar = p49.INSTANCE;
            String deviceMac = this.e;
            Intrinsics.checkNotNullExpressionValue(deviceMac, "deviceMac");
            if (!aVar.c(dataList, deviceMac)) {
                processPacketDataResult.d(4);
                return processPacketDataResult;
            }
            int iD0 = d0(dataList);
            r(getDataType(), iD0);
            if (!(data.length == 0)) {
                v(((FitnessProto$HeartRateContent) CollectionsKt.first((List) dataList)).getStartTime());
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
