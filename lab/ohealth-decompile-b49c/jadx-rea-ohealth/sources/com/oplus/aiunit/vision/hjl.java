package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import com.heytap.health.protocol.fitness.FitnessProto$StressData;
import com.heytap.health.protocol.fitness.FitnessProto$StressItem;
import com.heytap.health.protocol.fitness.FitnessProtoV2$StressDataV2;
import com.oplus.aiunit.vision.jjl;
import com.oplus.aiunit.vision.s4e;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ%\u0010\f\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/hjl;", "Lcom/oplus/aiunit/vision/o4e;", "<init>", "()V", "", "Lcom/heytap/health/protocol/fitness/FitnessProto$StressItem;", "data", "", "dataStartTime", "e0", "(Ljava/util/List;I)I", "", "f0", "(Ljava/util/List;I)V", "", ExifInterface.GPS_DIRECTION_TRUE, "()Ljava/lang/String;", "", "Lcom/oplus/aiunit/vision/xze;", "e", "([B)Lcom/oplus/aiunit/vision/xze;", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class hjl extends o4e {
    public hjl() {
        super(5, 34, 35, 8);
    }

    private final int e0(List<FitnessProto$StressItem> data, int dataStartTime) {
        if (data.isEmpty()) {
            return dataStartTime;
        }
        return dataStartTime + (this.j ? (data.size() - 1) * 60 : ((data.size() - 1) * 60) + 1);
    }

    private final void f0(final List<FitnessProto$StressItem> data, int dataStartTime) {
        if (ml0.n()) {
            f2b.o("Data-Sync", "Stress data startTime= " + yfn.a(dataStartTime * 1000) + ", totalCount=" + data.size());
            s4e.a("Data-Sync", "Stress", data.size(), 60, new s4e.a() { // from class: com.oplus.aiunit.vision.gjl
                @Override // com.oplus.aiunit.vision.s4e.a
                public final String a(int i) {
                    return hjl.g0(data, i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String g0(List list, int i) {
        FitnessProto$StressItem fitnessProto$StressItem = (FitnessProto$StressItem) list.get(i);
        return " value = " + fitnessProto$StressItem.getStress() + " minuteOffset = " + fitnessProto$StressItem.getMinuteOffset() + " sdnn = " + fitnessProto$StressItem.getSdnn() + " rmssd = " + fitnessProto$StressItem.getRmssd() + ";    ";
    }

    @Override // com.oplus.aiunit.vision.o4e
    @NotNull
    public String T() {
        return "StressDataFetcher";
    }

    @Override // com.oplus.aiunit.vision.o4e, com.oplus.aiunit.vision.wze
    @NotNull
    public ProcessPacketDataResult e(@NotNull byte[] data) {
        List<FitnessProto$StressItem> dataList;
        int startTime;
        Intrinsics.checkNotNullParameter(data, "data");
        ProcessPacketDataResult processPacketDataResult = new ProcessPacketDataResult(1, 0);
        try {
            if (this.j) {
                FitnessProtoV2$StressDataV2 from = FitnessProtoV2$StressDataV2.parseFrom(data);
                dataList = from.getDataList();
                startTime = from.getStartTime();
            } else {
                FitnessProto$StressData from2 = FitnessProto$StressData.parseFrom(data);
                dataList = from2.getDataList();
                startTime = from2.getStartTime();
            }
            List<FitnessProto$StressItem> list = dataList;
            if (list == null || list.isEmpty()) {
                processPacketDataResult.d(1);
                return processPacketDataResult;
            }
            f0(dataList, startTime);
            jjl.Companion aVar = jjl.INSTANCE;
            String deviceMac = this.e;
            Intrinsics.checkNotNullExpressionValue(deviceMac, "deviceMac");
            if (!aVar.a(dataList, startTime, deviceMac)) {
                processPacketDataResult.d(4);
                return processPacketDataResult;
            }
            int iE0 = e0(dataList, startTime);
            r(getDataType(), iE0);
            v(startTime);
            u(this.j ? iE0 : iE0 - 1);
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
