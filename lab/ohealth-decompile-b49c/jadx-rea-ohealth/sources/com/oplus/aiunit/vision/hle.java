package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import com.heytap.health.protocol.fitness.FitnessProtoV2$PhysicalMentalHealthData;
import com.heytap.health.protocol.fitness.FitnessProtoV2$PhysicalMentalHealthDataItem;
import com.oplus.aiunit.vision.ile;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/hle;", "Lcom/oplus/aiunit/vision/o4e;", "<init>", "()V", "", ExifInterface.GPS_DIRECTION_TRUE, "()Ljava/lang/String;", "", "data", "Lcom/oplus/aiunit/vision/xze;", "e", "([B)Lcom/oplus/aiunit/vision/xze;", "Lcom/heytap/health/protocol/fitness/FitnessProtoV2$PhysicalMentalHealthData;", "", "d0", "(Lcom/heytap/health/protocol/fitness/FitnessProtoV2$PhysicalMentalHealthData;)V", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhysicalMentalHealthDataFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhysicalMentalHealthDataFetcher.kt\ncom/heytap/device/data/sporthealth/pull/fetcher/PhysicalMentalHealthDataFetcher\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,85:1\n1869#2,2:86\n*S KotlinDebug\n*F\n+ 1 PhysicalMentalHealthDataFetcher.kt\ncom/heytap/device/data/sporthealth/pull/fetcher/PhysicalMentalHealthDataFetcher\n*L\n78#1:86,2\n*E\n"})
/* loaded from: classes8.dex */
public final class hle extends o4e {
    public hle() {
        super(5, 198, 198, 32);
    }

    @Override // com.oplus.aiunit.vision.o4e
    @NotNull
    public String T() {
        return "PhysicalMentalHealthDataFetcher";
    }

    public final void d0(FitnessProtoV2$PhysicalMentalHealthData data) {
        if (ml0.n()) {
            f2b.o("Data-Sync", "Physical mental health data size = " + data.getDataList().size());
            List<FitnessProtoV2$PhysicalMentalHealthDataItem> dataList = data.getDataList();
            Intrinsics.checkNotNullExpressionValue(dataList, "getDataList(...)");
            if (dataList.isEmpty()) {
                return;
            }
            List<FitnessProtoV2$PhysicalMentalHealthDataItem> dataList2 = data.getDataList();
            Intrinsics.checkNotNullExpressionValue(dataList2, "getDataList(...)");
            for (FitnessProtoV2$PhysicalMentalHealthDataItem fitnessProtoV2$PhysicalMentalHealthDataItem : dataList2) {
                f2b.o("Data-Sync", "time = " + yfn.a((data.getStartTime() + fitnessProtoV2$PhysicalMentalHealthDataItem.getMinuteOffset()) * 1000) + ", type = " + fitnessProtoV2$PhysicalMentalHealthDataItem.getType() + ", hrv = " + fitnessProtoV2$PhysicalMentalHealthDataItem.getHrv() + ", stress_value = " + fitnessProtoV2$PhysicalMentalHealthDataItem.getStressValue() + ", stress_state = " + fitnessProtoV2$PhysicalMentalHealthDataItem.getStressState());
            }
        }
    }

    @Override // com.oplus.aiunit.vision.o4e, com.oplus.aiunit.vision.wze
    @NotNull
    public ProcessPacketDataResult e(@NotNull byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ProcessPacketDataResult processPacketDataResult = new ProcessPacketDataResult(1, 0);
        try {
            FitnessProtoV2$PhysicalMentalHealthData from = FitnessProtoV2$PhysicalMentalHealthData.parseFrom(data);
            if (from != null) {
                f2b.o("Data-Sync", "On physical mental health data packet, index=" + R() + " dataSize=" + from.getDataList().size());
                List<FitnessProtoV2$PhysicalMentalHealthDataItem> dataList = from.getDataList();
                Intrinsics.checkNotNullExpressionValue(dataList, "getDataList(...)");
                if (dataList.isEmpty()) {
                    processPacketDataResult.d(1);
                } else {
                    d0(from);
                    ile.Companion aVar = ile.INSTANCE;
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
                        processPacketDataResult.d(1);
                        processPacketDataResult.c(endTime);
                        return processPacketDataResult;
                    }
                }
            }
            return processPacketDataResult;
        } catch (Exception unused) {
            f2b.g("Data-Sync", T() + " errorPacketData=" + o1e.b(data));
            processPacketDataResult.d(3);
            return processPacketDataResult;
        }
    }
}
