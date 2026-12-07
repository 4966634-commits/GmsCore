package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.health.protocol.fitness.FitnessProtoV2$SunlightStat;
import com.heytap.health.protocol.fitness.FitnessProtoV2$SunlightStatList;
import com.oplus.aiunit.vision.qtl;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/rtl;", "Lcom/oplus/aiunit/vision/o4e;", "<init>", "()V", "", ExifInterface.GPS_DIRECTION_TRUE, "()Ljava/lang/String;", "", "data", "Lcom/oplus/aiunit/vision/xze;", "e", "([B)Lcom/oplus/aiunit/vision/xze;", "Lcom/heytap/health/protocol/fitness/FitnessProtoV2$SunlightStatList;", "", "d0", "(Lcom/heytap/health/protocol/fitness/FitnessProtoV2$SunlightStatList;)V", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSunlightStatDataFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SunlightStatDataFetcher.kt\ncom/heytap/device/data/sporthealth/pull/fetcher/SunlightStatDataFetcher\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,100:1\n774#2:101\n865#2,2:102\n1#3:104\n*S KotlinDebug\n*F\n+ 1 SunlightStatDataFetcher.kt\ncom/heytap/device/data/sporthealth/pull/fetcher/SunlightStatDataFetcher\n*L\n51#1:101\n51#1:102,2\n*E\n"})
/* loaded from: classes8.dex */
public final class rtl extends o4e {
    public rtl() {
        super(5, FitnessProto$FitnessCmdId.CMD_SUNLIGHT_STAT_VALUE, FitnessProto$FitnessCmdId.CMD_SUNLIGHT_STAT_VALUE, 36);
    }

    @Override // com.oplus.aiunit.vision.o4e
    @NotNull
    public String T() {
        return "SunlightStatDataFetcher";
    }

    public final void d0(FitnessProtoV2$SunlightStatList data) {
        if (ml0.n()) {
            List<FitnessProtoV2$SunlightStat> dataList = data.getDataList();
            Intrinsics.checkNotNull(dataList);
            String strA = ((FitnessProtoV2$SunlightStat) CollectionsKt.firstOrNull((List) dataList)) != null ? yfn.a(r6.getTimestamp() * 1000) : null;
            String strA2 = ((FitnessProtoV2$SunlightStat) CollectionsKt.lastOrNull((List) dataList)) != null ? yfn.a(r3.getTimestamp() * 1000) : null;
            f2b.o("Data-Sync", "Sunlight stat data: count=" + dataList.size() + ", firstTime=" + strA + ", lastTime=" + strA2);
        }
    }

    @Override // com.oplus.aiunit.vision.o4e, com.oplus.aiunit.vision.wze
    @NotNull
    public ProcessPacketDataResult e(@NotNull byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ProcessPacketDataResult processPacketDataResult = new ProcessPacketDataResult(1, 0);
        try {
            FitnessProtoV2$SunlightStatList from = FitnessProtoV2$SunlightStatList.parseFrom(data);
            if (from != null) {
                f2b.o("Data-Sync", "On sunlight stat data packet, index=" + R() + " dataSize=" + from.getDataList().size());
                List<FitnessProtoV2$SunlightStat> dataList = from.getDataList();
                Intrinsics.checkNotNullExpressionValue(dataList, "getDataList(...)");
                if (dataList.isEmpty()) {
                    processPacketDataResult.d(1);
                } else {
                    List<FitnessProtoV2$SunlightStat> dataList2 = from.getDataList();
                    Intrinsics.checkNotNullExpressionValue(dataList2, "getDataList(...)");
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : dataList2) {
                        FitnessProtoV2$SunlightStat fitnessProtoV2$SunlightStat = (FitnessProtoV2$SunlightStat) obj;
                        if (fitnessProtoV2$SunlightStat.getTotalSunlightDuration() > 0 || fitnessProtoV2$SunlightStat.getIsValidSunshine() == 1) {
                            arrayList.add(obj);
                        } else {
                            long timestamp = fitnessProtoV2$SunlightStat.getTimestamp() * 1000;
                            f2b.o("Data-Sync", "skip invalid sunshine stat, is_valid_sunshine=" + fitnessProtoV2$SunlightStat.getIsValidSunshine() + ", totalSunlightDuration=" + fitnessProtoV2$SunlightStat.getTotalSunlightDuration() + ", time=" + yfn.a(timestamp));
                        }
                    }
                    FitnessProtoV2$SunlightStatList fitnessProtoV2$SunlightStatListBuild = arrayList.size() == from.getDataList().size() ? from : from.toBuilder().clearData().addAllData(arrayList).build();
                    Intrinsics.checkNotNull(fitnessProtoV2$SunlightStatListBuild);
                    d0(fitnessProtoV2$SunlightStatListBuild);
                    qtl.Companion aVar = qtl.INSTANCE;
                    String deviceMac = this.e;
                    Intrinsics.checkNotNullExpressionValue(deviceMac, "deviceMac");
                    if (!aVar.b(fitnessProtoV2$SunlightStatListBuild, deviceMac)) {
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
