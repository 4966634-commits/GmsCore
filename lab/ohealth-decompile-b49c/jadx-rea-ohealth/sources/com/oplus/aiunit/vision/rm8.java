package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.protocol.fitness.FitnessProto$HeartRateData;
import com.heytap.health.protocol.fitness.FitnessProto$HeartRateItem;
import com.heytap.health.protocol.fitness.FitnessProtoV2$HeartRateDataV2;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.p49;
import com.oplus.aiunit.vision.s4e;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000e\u001a\u00020\r2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u0018\u001a\u00020\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/rm8;", "Lcom/oplus/aiunit/vision/o4e;", "", CmcdConfiguration.KEY_SESSION_ID, "indexCid", "detailCid", "dataType", "<init>", "(IIII)V", "", "Lcom/heytap/health/protocol/fitness/FitnessProto$HeartRateItem;", "data", "dataStartTime", "", "f0", "(Ljava/util/List;I)V", "", ExifInterface.GPS_DIRECTION_TRUE, "()Ljava/lang/String;", "", "Lcom/oplus/aiunit/vision/xze;", "e", "([B)Lcom/oplus/aiunit/vision/xze;", "interval", "e0", "(Ljava/util/List;II)I", "x", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class rm8 extends o4e {

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/oplus/aiunit/vision/rm8$a;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/rm8;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/rm8;", "b", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.rm8$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final rm8 a() {
            return new rm8(5, 11, 12, 2);
        }

        @NotNull
        public final rm8 b() {
            return new rm8(5, 17, 18, 6);
        }

        public Companion() {
        }
    }

    public rm8(int i, int i2, int i3, int i4) {
        super(i, i2, i3, i4);
    }

    private final void f0(final List<FitnessProto$HeartRateItem> data, int dataStartTime) {
        if (ml0.n()) {
            int size = data.size();
            int iCoerceAtMost = 0;
            int iCoerceAtLeast = 0;
            int iCoerceAtMost2 = 0;
            for (int i = 0; i < size; i++) {
                if (getDataType() == 6) {
                    if (iCoerceAtMost2 == 0) {
                        iCoerceAtMost2 = data.get(i).getHeartRate();
                    }
                    iCoerceAtMost2 = RangesKt.coerceAtMost(iCoerceAtMost2, data.get(i).getHeartRate());
                } else {
                    iCoerceAtLeast = RangesKt.coerceAtLeast(iCoerceAtLeast, data.get(i).getHeartRate());
                    if (iCoerceAtMost == 0) {
                        iCoerceAtMost = data.get(i).getHeartRate();
                    }
                    iCoerceAtMost = RangesKt.coerceAtMost(iCoerceAtMost, data.get(i).getHeartRate());
                }
            }
            f2b.o("Data-Sync", "HeartRate data startTime=" + yfn.a(dataStartTime * 1000) + " mixHeartRate = " + iCoerceAtMost + " maxHeartRate = " + iCoerceAtLeast + " restHeartRate = " + iCoerceAtMost2);
            s4e.a("Data-Sync", "HeartRate", data.size(), 60, new s4e.a() { // from class: com.oplus.aiunit.vision.qm8
                @Override // com.oplus.aiunit.vision.s4e.a
                public final String a(int i2) {
                    return rm8.g0(data, this, i2);
                }
            });
        }
    }

    public static final String g0(List list, rm8 rm8Var, int i) {
        FitnessProto$HeartRateItem fitnessProto$HeartRateItem = (FitnessProto$HeartRateItem) list.get(i);
        return fitnessProto$HeartRateItem.getHeartRate() + Consistents.CONTACT_DOS + (rm8Var.getDataType() == 6 ? 1 : fitnessProto$HeartRateItem.getType()) + Consistents.CONTACT_DOS + fitnessProto$HeartRateItem.getTimeOffset() + ";";
    }

    @Override // com.oplus.aiunit.vision.o4e
    @NotNull
    public String T() {
        return "HRDataFetcher";
    }

    @Override // com.oplus.aiunit.vision.o4e, com.oplus.aiunit.vision.wze
    @NotNull
    public ProcessPacketDataResult e(@NotNull byte[] data) {
        List<FitnessProto$HeartRateItem> dataList;
        int interval;
        int startTime;
        Intrinsics.checkNotNullParameter(data, "data");
        ProcessPacketDataResult processPacketDataResult = new ProcessPacketDataResult(1, 0);
        try {
            if (this.j) {
                FitnessProtoV2$HeartRateDataV2 from = FitnessProtoV2$HeartRateDataV2.parseFrom(data);
                dataList = from.getDataList();
                startTime = from.getStartTime();
                interval = 1;
            } else {
                FitnessProto$HeartRateData from2 = FitnessProto$HeartRateData.parseFrom(data);
                dataList = from2.getDataList();
                int startTime2 = from2.getStartTime();
                interval = from2.getInterval();
                startTime = startTime2;
            }
            List<FitnessProto$HeartRateItem> list = dataList;
            List<FitnessProto$HeartRateItem> list2 = list;
            if (list2 == null || list2.isEmpty()) {
                processPacketDataResult.d(1);
                return processPacketDataResult;
            }
            f0(list, startTime);
            p49.Companion aVar = p49.INSTANCE;
            String deviceMac = this.e;
            Intrinsics.checkNotNullExpressionValue(deviceMac, "deviceMac");
            if (!aVar.b(list, interval, startTime, deviceMac, getDataType())) {
                processPacketDataResult.d(4);
                return processPacketDataResult;
            }
            int iE0 = e0(list, interval, startTime);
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

    public final int e0(List<FitnessProto$HeartRateItem> data, int interval, int dataStartTime) {
        if (!data.isEmpty()) {
            if (interval == 0) {
                interval = 60;
            }
            dataStartTime += ((FitnessProto$HeartRateItem) CollectionsKt.last((List) data)).getTimeOffset() * interval;
        }
        return this.j ? dataStartTime : dataStartTime + 1;
    }
}
