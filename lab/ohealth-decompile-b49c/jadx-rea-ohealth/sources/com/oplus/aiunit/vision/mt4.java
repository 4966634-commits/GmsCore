package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import com.heytap.health.protocol.fitness.FitnessProtoV2$SportStatDataV2;
import com.heytap.health.protocol.fitness.FitnessProtoV2$SportStatListV2;
import com.oplus.aiunit.vision.ds;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/mt4;", "Lcom/oplus/aiunit/vision/o4e;", "<init>", "()V", "", "Lcom/heytap/health/protocol/fitness/FitnessProtoV2$SportStatDataV2;", "data", "", "e0", "(Ljava/util/List;)V", "", ExifInterface.GPS_DIRECTION_TRUE, "()Ljava/lang/String;", "", "Lcom/oplus/aiunit/vision/xze;", "e", "([B)Lcom/oplus/aiunit/vision/xze;", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class mt4 extends o4e {
    public mt4() {
        super(5, 218, 218, 34);
    }

    private final void e0(List<FitnessProtoV2$SportStatDataV2> data) {
        if (ml0.n()) {
            List<FitnessProtoV2$SportStatDataV2> list = data;
            if (list.isEmpty()) {
                f2b.o("Data-Sync", "Print detail Log daily activity state data is null");
                return;
            }
            int size = list.size();
            for (int i = 0; i < size; i++) {
                f2b.o("Data-Sync", "daily activity state data size = " + data.size() + " datetime=" + yfn.a(data.get(i).getTimestamp() * 1000) + " " + o1e.c(data.get(i)));
            }
        }
    }

    public static final boolean f0(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return !applyInfo.M();
    }

    @Override // com.oplus.aiunit.vision.o4e
    @NotNull
    public String T() {
        return "DailyActivityStateDataFetcher";
    }

    @Override // com.oplus.aiunit.vision.o4e, com.oplus.aiunit.vision.wze
    @NotNull
    public ProcessPacketDataResult e(@NotNull byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ProcessPacketDataResult processPacketDataResult = new ProcessPacketDataResult(1, 0);
        try {
            FitnessProtoV2$SportStatListV2 from = FitnessProtoV2$SportStatListV2.parseFrom(data);
            if (from == null) {
                processPacketDataResult.d(3);
                return processPacketDataResult;
            }
            List<FitnessProtoV2$SportStatDataV2> dataList = from.getDataList();
            if (dataList == null || dataList.isEmpty()) {
                processPacketDataResult.d(1);
                f2b.o("Data-Sync", "daily activity state data size is 0");
                return processPacketDataResult;
            }
            List<FitnessProtoV2$SportStatDataV2> dataList2 = from.getDataList();
            Intrinsics.checkNotNullExpressionValue(dataList2, "getDataList(...)");
            e0(dataList2);
            ds.Companion aVar = ds.INSTANCE;
            List<FitnessProtoV2$SportStatDataV2> dataList3 = from.getDataList();
            Intrinsics.checkNotNullExpressionValue(dataList3, "getDataList(...)");
            String deviceMac = this.e;
            Intrinsics.checkNotNullExpressionValue(deviceMac, "deviceMac");
            if (aVar.i(dataList3, deviceMac)) {
                int endTime = from.getEndTime();
                if (endTime > 0) {
                    r(getDataType(), endTime);
                    v(from.getStartTime());
                    u(endTime);
                    t(true);
                }
                processPacketDataResult.d(1);
                processPacketDataResult.c(endTime);
            } else {
                processPacketDataResult.d(4);
            }
            if (((Boolean) ur5.d(lo4.managerApi.getCurrActiveMac()).a(new Function1() { // from class: com.oplus.aiunit.vision.lt4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(mt4.f0((uv5) obj));
                }
            })).booleanValue()) {
                j35 j35Var = j35.a;
                int startTime = from.getStartTime();
                int endTime2 = from.getEndTime();
                List<FitnessProtoV2$SportStatDataV2> dataList4 = from.getDataList();
                Intrinsics.checkNotNullExpressionValue(dataList4, "getDataList(...)");
                j35Var.r(startTime, endTime2, dataList4);
            }
            return processPacketDataResult;
        } catch (Exception unused) {
            f2b.g("Data-Sync", T() + " errorPacketData=" + o1e.b(data));
            processPacketDataResult.d(3);
            return processPacketDataResult;
        }
    }
}
