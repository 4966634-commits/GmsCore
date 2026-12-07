package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import com.heytap.health.protocol.fitness.FitnessProto$ActivityData;
import com.heytap.health.protocol.fitness.FitnessProto$ActivityItem;
import com.heytap.health.protocol.fitness.FitnessProtoV2$ActivityDataV2;
import com.oplus.aiunit.vision.s4e;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0013\u001a\u00020\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/ir4;", "Lcom/oplus/aiunit/vision/o4e;", "<init>", "()V", "", "Lcom/heytap/health/protocol/fitness/FitnessProto$ActivityItem;", "data", "", "dataStartTime", "", "f0", "(Ljava/util/List;I)V", "", ExifInterface.GPS_DIRECTION_TRUE, "()Ljava/lang/String;", "", "Lcom/oplus/aiunit/vision/xze;", "e", "([B)Lcom/oplus/aiunit/vision/xze;", "e0", "(Ljava/util/List;I)I", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class ir4 extends o4e {
    public ir4() {
        super(5, 9, 10, 1);
    }

    private final void f0(final List<FitnessProto$ActivityItem> data, final int dataStartTime) {
        if (ml0.n()) {
            if (data == null) {
                f2b.o("Data-Sync", "DailyActivity data is null");
                return;
            }
            f2b.o("Data-Sync", "DailyActivity data startTime= " + yfn.a(dataStartTime * 1000) + " , totalCount=" + data.size());
            s4e.a("Data-Sync", "DailyActivity", data.size(), 8, new s4e.a() { // from class: com.oplus.aiunit.vision.hr4
                @Override // com.oplus.aiunit.vision.s4e.a
                public final String a(int i) {
                    return ir4.g0(data, dataStartTime, i);
                }
            });
        }
    }

    public static final String g0(List list, int i, int i2) {
        FitnessProto$ActivityItem fitnessProto$ActivityItem = (FitnessProto$ActivityItem) list.get(i2);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("[time=%s ,step=%s, distance=%s, calorie=%s, height=%s, exercise=%s, type=%s], ", Arrays.copyOf(new Object[]{yfn.a((i + (fitnessProto$ActivityItem.getTimeOffset() * 60)) * 1000), Integer.valueOf(fitnessProto$ActivityItem.getMinuteStep()), Integer.valueOf(fitnessProto$ActivityItem.getMinuteDistance()), Integer.valueOf(fitnessProto$ActivityItem.getMinuteCalorie()), Integer.valueOf(fitnessProto$ActivityItem.getMinuteHeight()), Integer.valueOf(fitnessProto$ActivityItem.getMinuteExercise()), Integer.valueOf(fitnessProto$ActivityItem.getMinuteSportType())}, 7));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Override // com.oplus.aiunit.vision.o4e
    @NotNull
    public String T() {
        return "DailyActivityDataFetcher";
    }

    @Override // com.oplus.aiunit.vision.o4e, com.oplus.aiunit.vision.wze
    @NotNull
    public ProcessPacketDataResult e(@NotNull byte[] data) {
        List<FitnessProto$ActivityItem> dataList;
        int startTime;
        Intrinsics.checkNotNullParameter(data, "data");
        ProcessPacketDataResult processPacketDataResult = new ProcessPacketDataResult(1, 0);
        try {
            if (this.j) {
                FitnessProtoV2$ActivityDataV2 from = FitnessProtoV2$ActivityDataV2.parseFrom(data);
                dataList = from.getDataList();
                startTime = from.getStartTime();
            } else {
                FitnessProto$ActivityData from2 = FitnessProto$ActivityData.parseFrom(data);
                dataList = from2.getDataList();
                startTime = from2.getStartTime();
            }
            List<FitnessProto$ActivityItem> list = dataList;
            if (list == null || list.isEmpty()) {
                processPacketDataResult.d(1);
                return processPacketDataResult;
            }
            f0(dataList, startTime);
            if (!ds.INSTANCE.d(dataList, startTime, this.e)) {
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

    public final int e0(List<FitnessProto$ActivityItem> data, int dataStartTime) {
        return (data == null || data.isEmpty()) ? dataStartTime : this.j ? dataStartTime + (((FitnessProto$ActivityItem) CollectionsKt.last((List) data)).getTimeOffset() * 60) : dataStartTime + (((FitnessProto$ActivityItem) CollectionsKt.last((List) data)).getTimeOffset() * 60) + 1;
    }
}
