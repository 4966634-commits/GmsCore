package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.protocol.fitness.FitnessProto$TumbleData;
import com.heytap.health.protocol.fitness.FitnessProto$TumbleItem;
import com.heytap.health.protocol.fitness.FitnessProtoV2$TumbleDataV2;
import com.oplus.aiunit.vision.kwn;
import com.oplus.aiunit.vision.s4e;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\u00020\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u000e\u001a\u00020\r2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/jwn;", "Lcom/oplus/aiunit/vision/o4e;", "", "indexCid", "dataCid", "<init>", "(II)V", "", "Lcom/heytap/health/protocol/fitness/FitnessProto$TumbleItem;", "data", "e0", "(Ljava/util/List;)I", "dataStartTime", "", "f0", "(Ljava/util/List;I)V", "", ExifInterface.GPS_DIRECTION_TRUE, "()Ljava/lang/String;", "", "Lcom/oplus/aiunit/vision/xze;", "e", "([B)Lcom/oplus/aiunit/vision/xze;", "x", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class jwn extends o4e {

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/jwn$a;", "", "<init>", "()V", "", "isMcuSync", "Lcom/oplus/aiunit/vision/jwn;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Z)Lcom/oplus/aiunit/vision/jwn;", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.jwn$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final jwn a(boolean isMcuSync) {
            return isMcuSync ? new jwn(67, 223) : new jwn(67, 68);
        }

        public Companion() {
        }
    }

    public jwn(int i, int i2) {
        super(5, i, i2, 17);
    }

    private final int e0(List<FitnessProto$TumbleItem> data) {
        if (data.isEmpty()) {
            return 0;
        }
        return this.j ? ((FitnessProto$TumbleItem) CollectionsKt.last((List) data)).getTimestamp() : ((FitnessProto$TumbleItem) CollectionsKt.last((List) data)).getTimestamp() + 1;
    }

    private final void f0(final List<FitnessProto$TumbleItem> data, int dataStartTime) {
        if (ml0.n()) {
            f2b.o("Data-Sync", "Tumble data startTime=" + yfn.a(dataStartTime * 1000) + ", totalCount=" + data.size());
            s4e.a("Data-Sync", "Tumble", data.size(), 20, new s4e.a() { // from class: com.oplus.aiunit.vision.iwn
                @Override // com.oplus.aiunit.vision.s4e.a
                public final String a(int i) {
                    return jwn.g0(data, i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String g0(List list, int i) {
        return yfn.a(((FitnessProto$TumbleItem) list.get(i)).getTimestamp() * 1000) + "->" + ((FitnessProto$TumbleItem) list.get(i)).getState() + ";";
    }

    @Override // com.oplus.aiunit.vision.o4e
    @NotNull
    public String T() {
        return "TumbleDataFetcher";
    }

    @Override // com.oplus.aiunit.vision.o4e, com.oplus.aiunit.vision.wze
    @NotNull
    public ProcessPacketDataResult e(@NotNull byte[] data) {
        List<FitnessProto$TumbleItem> dataList;
        int startTime;
        Intrinsics.checkNotNullParameter(data, "data");
        ProcessPacketDataResult processPacketDataResult = new ProcessPacketDataResult(1, 0);
        try {
            if (this.j) {
                FitnessProtoV2$TumbleDataV2 from = FitnessProtoV2$TumbleDataV2.parseFrom(data);
                dataList = from.getDataList();
                startTime = from.getStartTime();
            } else {
                FitnessProto$TumbleData from2 = FitnessProto$TumbleData.parseFrom(data);
                dataList = from2.getDataList();
                startTime = from2.getStartTime();
            }
            List<FitnessProto$TumbleItem> list = dataList;
            if (list == null || list.isEmpty()) {
                processPacketDataResult.d(1);
                return processPacketDataResult;
            }
            f0(dataList, startTime);
            kwn.Companion aVar = kwn.INSTANCE;
            String deviceMac = this.e;
            Intrinsics.checkNotNullExpressionValue(deviceMac, "deviceMac");
            if (!aVar.a(dataList, startTime, deviceMac)) {
                processPacketDataResult.d(4);
                return processPacketDataResult;
            }
            int iE0 = e0(dataList);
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
