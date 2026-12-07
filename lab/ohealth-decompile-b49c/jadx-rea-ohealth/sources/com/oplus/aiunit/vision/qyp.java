package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import com.heytap.health.protocol.fitness.FitnessProto$WristTemperatureIndex;
import com.heytap.health.protocol.fitness.FitnessProto$WristTemperatureIndexPacket;
import com.heytap.health.protocol.fitness.FitnessProtoV2$WristTemperatureStatisticsDataV2;
import com.oplus.aiunit.vision.fxp;
import com.oplus.aiunit.vision.s4e;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\u00020\n2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/qyp;", "Lcom/oplus/aiunit/vision/o4e;", "<init>", "()V", "", "Lcom/heytap/health/protocol/fitness/FitnessProto$WristTemperatureIndex;", "data", "", "e0", "(Ljava/util/List;)I", "", "f0", "(Ljava/util/List;)V", "", ExifInterface.GPS_DIRECTION_TRUE, "()Ljava/lang/String;", "", "Lcom/oplus/aiunit/vision/xze;", "e", "([B)Lcom/oplus/aiunit/vision/xze;", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class qyp extends o4e {
    public qyp() {
        super(5, 122, 123, 29);
    }

    private final int e0(List<FitnessProto$WristTemperatureIndex> data) {
        return ((FitnessProto$WristTemperatureIndex) CollectionsKt.last((List) data)).getTimeStamp();
    }

    private final void f0(final List<FitnessProto$WristTemperatureIndex> data) {
        if (ml0.n()) {
            f2b.o("Data-Sync", "WristTemperature Data startTime=" + yfn.a(((FitnessProto$WristTemperatureIndex) CollectionsKt.first((List) data)).getTimeStamp() * 1000) + ", totalCount=" + data.size());
            s4e.a("Data-Sync", "WristTemperatureIndex", data.size(), 60, new s4e.a() { // from class: com.oplus.aiunit.vision.pyp
                @Override // com.oplus.aiunit.vision.s4e.a
                public final String a(int i) {
                    return qyp.g0(data, i);
                }
            });
        }
    }

    public static final String g0(List list, int i) {
        FitnessProto$WristTemperatureIndex fitnessProto$WristTemperatureIndex = (FitnessProto$WristTemperatureIndex) list.get(i);
        return " time = " + yfn.a(fitnessProto$WristTemperatureIndex.getTimeStamp() * 1000) + "  typical_value = " + fitnessProto$WristTemperatureIndex.getTypicalValue() + " confidence = " + fitnessProto$WristTemperatureIndex.getConfidence() + "  baseline_day_value = " + fitnessProto$WristTemperatureIndex.getBaselineDay() + " symptoms = " + fitnessProto$WristTemperatureIndex.getSymptoms() + " actions=" + fitnessProto$WristTemperatureIndex.getBehaviors();
    }

    @Override // com.oplus.aiunit.vision.o4e
    @NotNull
    public String T() {
        return "WristTemperatureIndexDataFetcher";
    }

    @Override // com.oplus.aiunit.vision.o4e, com.oplus.aiunit.vision.wze
    @NotNull
    public ProcessPacketDataResult e(@NotNull byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ProcessPacketDataResult processPacketDataResult = new ProcessPacketDataResult(1, 0);
        try {
            List<FitnessProto$WristTemperatureIndex> recordsList = this.j ? FitnessProtoV2$WristTemperatureStatisticsDataV2.parseFrom(data).getRecordsList() : FitnessProto$WristTemperatureIndexPacket.parseFrom(data).getRecordsList();
            List<FitnessProto$WristTemperatureIndex> list = recordsList;
            if (list == null || list.isEmpty()) {
                processPacketDataResult.d(1);
                return processPacketDataResult;
            }
            f2b.o("Data-Sync", "On WristTemperatureIndex packet, index = " + R() + " Size = " + recordsList.size());
            f0(recordsList);
            fxp.Companion aVar = fxp.INSTANCE;
            String deviceMac = this.e;
            Intrinsics.checkNotNullExpressionValue(deviceMac, "deviceMac");
            if (!aVar.b(recordsList, deviceMac)) {
                processPacketDataResult.d(4);
                return processPacketDataResult;
            }
            int iE0 = e0(recordsList);
            r(getDataType(), iE0);
            v(((FitnessProto$WristTemperatureIndex) CollectionsKt.first((List) recordsList)).getTimeStamp());
            u(iE0 + 60);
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
