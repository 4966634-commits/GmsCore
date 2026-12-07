package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.health.protocol.fitness.FitnessProtoV2$RelaxDetailDataV2;
import com.heytap.health.protocol.fitness.FitnessProtoV2$RelaxItemV2;
import com.heytap.health.protocol.relax.RelaxProto$RelaxDetailData;
import com.heytap.health.protocol.relax.RelaxProto$RelaxItem;
import com.oplus.aiunit.vision.tsg;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000  2\u00020\u0001:\u0001!B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/rsg;", "Lcom/oplus/aiunit/vision/o4e;", "", CmcdConfiguration.KEY_SESSION_ID, "indexCid", "dataCid", "dataType", "<init>", "(IIII)V", "", "Lcom/heytap/health/protocol/relax/RelaxProto$RelaxItem;", "data", "", "g0", "(Ljava/util/List;)V", "", ExifInterface.GPS_DIRECTION_TRUE, "()Ljava/lang/String;", "", "Lcom/oplus/aiunit/vision/xze;", "e", "([B)Lcom/oplus/aiunit/vision/xze;", "i0", "h0", "Lcom/heytap/health/protocol/relax/RelaxProto$RelaxDetailData;", "e0", "(Lcom/heytap/health/protocol/relax/RelaxProto$RelaxDetailData;)I", "Lcom/heytap/health/protocol/fitness/FitnessProtoV2$RelaxDetailDataV2;", "d0", "(Lcom/heytap/health/protocol/fitness/FitnessProtoV2$RelaxDetailDataV2;)I", "f0", "(Lcom/heytap/health/protocol/fitness/FitnessProtoV2$RelaxDetailDataV2;)V", "x", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class rsg extends o4e {

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006J\r\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/rsg$a;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/rsg;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/rsg;", "b", "c", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.rsg$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final rsg a() {
            return new rsg(36, 1, 2, 10);
        }

        @NotNull
        public final rsg b() {
            return new rsg(5, 1, FitnessProto$FitnessCmdId.CMD_RELAX_DATA_BIG_CORE_DETAIL_VALUE, 10);
        }

        @NotNull
        public final rsg c() {
            return new rsg(5, 1, 249, 10);
        }

        public Companion() {
        }
    }

    public rsg(int i, int i2, int i3, int i4) {
        super(i, i2, i3, i4);
    }

    private final void g0(List<RelaxProto$RelaxItem> data) {
        if (ml0.n()) {
            Iterator<RelaxProto$RelaxItem> it = data.iterator();
            while (it.hasNext()) {
                f2b.c("Data-Sync", "Relax item data=" + o1e.c(it.next()));
            }
        }
    }

    @Override // com.oplus.aiunit.vision.o4e
    @NotNull
    public String T() {
        return "RelaxDataFetcher";
    }

    public final int d0(FitnessProtoV2$RelaxDetailDataV2 data) {
        List<FitnessProtoV2$RelaxItemV2> dataList = data.getDataList();
        Intrinsics.checkNotNullExpressionValue(dataList, "getDataList(...)");
        if (dataList.isEmpty()) {
            return 0;
        }
        List<FitnessProtoV2$RelaxItemV2> dataList2 = data.getDataList();
        Intrinsics.checkNotNullExpressionValue(dataList2, "getDataList(...)");
        FitnessProtoV2$RelaxItemV2 fitnessProtoV2$RelaxItemV2 = (FitnessProtoV2$RelaxItemV2) CollectionsKt.last((List) dataList2);
        return fitnessProtoV2$RelaxItemV2.getStartTime() + fitnessProtoV2$RelaxItemV2.getDuration();
    }

    @Override // com.oplus.aiunit.vision.o4e, com.oplus.aiunit.vision.wze
    @NotNull
    public ProcessPacketDataResult e(@NotNull byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return this.j ? h0(data) : i0(data);
    }

    public final int e0(RelaxProto$RelaxDetailData data) {
        List<RelaxProto$RelaxItem> dataList = data.getDataList();
        Intrinsics.checkNotNullExpressionValue(dataList, "getDataList(...)");
        if (dataList.isEmpty()) {
            return 0;
        }
        List<RelaxProto$RelaxItem> dataList2 = data.getDataList();
        Intrinsics.checkNotNullExpressionValue(dataList2, "getDataList(...)");
        RelaxProto$RelaxItem relaxProto$RelaxItem = (RelaxProto$RelaxItem) CollectionsKt.last((List) dataList2);
        return relaxProto$RelaxItem.getStartTime() + relaxProto$RelaxItem.getDuration();
    }

    public final void f0(FitnessProtoV2$RelaxDetailDataV2 data) {
        if (ml0.n()) {
            Iterator<FitnessProtoV2$RelaxItemV2> it = data.getDataList().iterator();
            while (it.hasNext()) {
                f2b.c("Data-Sync", "Relax item data=" + o1e.c(it.next()));
            }
        }
    }

    public final ProcessPacketDataResult h0(byte[] data) {
        ProcessPacketDataResult processPacketDataResult = new ProcessPacketDataResult(1, 0);
        try {
            FitnessProtoV2$RelaxDetailDataV2 from = FitnessProtoV2$RelaxDetailDataV2.parseFrom(data);
            if (from == null) {
                processPacketDataResult.d(1);
                return processPacketDataResult;
            }
            f0(from);
            if (from.getDataList().isEmpty()) {
                processPacketDataResult.d(1);
                return processPacketDataResult;
            }
            tsg.Companion aVar = tsg.INSTANCE;
            String deviceMac = this.e;
            Intrinsics.checkNotNullExpressionValue(deviceMac, "deviceMac");
            if (!aVar.a(from, deviceMac)) {
                processPacketDataResult.d(4);
                return processPacketDataResult;
            }
            int iD0 = d0(from);
            r(getDataType(), iD0);
            List<FitnessProtoV2$RelaxItemV2> dataList = from.getDataList();
            Intrinsics.checkNotNullExpressionValue(dataList, "getDataList(...)");
            v(((FitnessProtoV2$RelaxItemV2) CollectionsKt.first((List) dataList)).getStartTime());
            u(iD0);
            processPacketDataResult.d(1);
            processPacketDataResult.c(iD0);
            return processPacketDataResult;
        } catch (Exception unused) {
            f2b.g("Data-Sync", T() + " errorPacketData=" + o1e.b(data));
            processPacketDataResult.d(3);
            return processPacketDataResult;
        }
    }

    public final ProcessPacketDataResult i0(byte[] data) {
        ProcessPacketDataResult processPacketDataResult = new ProcessPacketDataResult(1, 0);
        try {
            RelaxProto$RelaxDetailData from = RelaxProto$RelaxDetailData.parseFrom(data);
            if (from == null) {
                processPacketDataResult.d(1);
                return processPacketDataResult;
            }
            List<RelaxProto$RelaxItem> dataList = from.getDataList();
            Intrinsics.checkNotNullExpressionValue(dataList, "getDataList(...)");
            g0(dataList);
            tsg.Companion aVar = tsg.INSTANCE;
            List<RelaxProto$RelaxItem> dataList2 = from.getDataList();
            Intrinsics.checkNotNullExpressionValue(dataList2, "getDataList(...)");
            String deviceMac = this.e;
            Intrinsics.checkNotNullExpressionValue(deviceMac, "deviceMac");
            if (!aVar.b(dataList2, deviceMac)) {
                processPacketDataResult.d(4);
                return processPacketDataResult;
            }
            int iE0 = e0(from);
            r(getDataType(), iE0);
            List<RelaxProto$RelaxItem> dataList3 = from.getDataList();
            Intrinsics.checkNotNullExpressionValue(dataList3, "getDataList(...)");
            v(((RelaxProto$RelaxItem) CollectionsKt.first((List) dataList3)).getStartTime());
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
}
