package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import com.heytap.health.protocol.fitness.FitnessProto$AFibData;
import com.heytap.health.protocol.fitness.FitnessProto$AFibItem;
import com.heytap.health.protocol.fitness.FitnessProtoV2$AFibDataV2;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.c0;
import com.oplus.aiunit.vision.s4e;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u0010\u001a\u00020\u000e2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0013\u001a\u00020\u00122\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/b0;", "Lcom/oplus/aiunit/vision/o4e;", "<init>", "()V", "", ExifInterface.GPS_DIRECTION_TRUE, "()Ljava/lang/String;", "", "data", "Lcom/oplus/aiunit/vision/xze;", "e", "([B)Lcom/oplus/aiunit/vision/xze;", "", "Lcom/heytap/health/protocol/fitness/FitnessProto$AFibItem;", "", "dataStartTime", "e0", "(Ljava/util/List;I)I", "", "f0", "(Ljava/util/List;I)V", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class b0 extends o4e {
    public b0() {
        super(5, 60, 61, 16);
    }

    public static final String g0(List list, int i) {
        return ((FitnessProto$AFibItem) list.get(i)).getState() + Consistents.CONTACT_DOS + ((FitnessProto$AFibItem) list.get(i)).getWarnFlag() + Consistents.CONTACT_DOS + ((FitnessProto$AFibItem) list.get(i)).getOffset() + ";";
    }

    @Override // com.oplus.aiunit.vision.o4e
    @NotNull
    public String T() {
        return "AFibDataFetcher";
    }

    @Override // com.oplus.aiunit.vision.o4e, com.oplus.aiunit.vision.wze
    @NotNull
    public ProcessPacketDataResult e(@NotNull byte[] data) {
        List<FitnessProto$AFibItem> dataList;
        int startTime;
        Intrinsics.checkNotNullParameter(data, "data");
        ProcessPacketDataResult processPacketDataResult = new ProcessPacketDataResult(1, 0);
        try {
            if (this.j) {
                FitnessProtoV2$AFibDataV2 from = FitnessProtoV2$AFibDataV2.parseFrom(data);
                dataList = from.getDataList();
                startTime = from.getStartTime();
            } else {
                FitnessProto$AFibData from2 = FitnessProto$AFibData.parseFrom(data);
                dataList = from2.getDataList();
                startTime = from2.getStartTime();
            }
            List<FitnessProto$AFibItem> list = dataList;
            if (list == null || list.isEmpty()) {
                processPacketDataResult.d(1);
                return processPacketDataResult;
            }
            f0(dataList, startTime);
            c0.Companion aVar = c0.INSTANCE;
            String deviceMac = this.e;
            Intrinsics.checkNotNullExpressionValue(deviceMac, "deviceMac");
            if (!aVar.a(dataList, startTime, deviceMac)) {
                processPacketDataResult.d(4);
                return processPacketDataResult;
            }
            int iE0 = e0(dataList, startTime);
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

    public final int e0(List<FitnessProto$AFibItem> data, int dataStartTime) {
        if (data.isEmpty()) {
            return 0;
        }
        return dataStartTime + ((FitnessProto$AFibItem) CollectionsKt.last((List) data)).getOffset();
    }

    public final void f0(final List<FitnessProto$AFibItem> data, int dataStartTime) {
        if (ml0.n()) {
            f2b.o("Data-Sync", "AFib data startTime=" + yfn.a(dataStartTime * 1000) + ", totalCount=" + data.size());
            s4e.a("Data-Sync", "AFib", data.size(), 30, new s4e.a() { // from class: com.oplus.aiunit.vision.a0
                @Override // com.oplus.aiunit.vision.s4e.a
                public final String a(int i) {
                    return b0.g0(data, i);
                }
            });
        }
    }
}
