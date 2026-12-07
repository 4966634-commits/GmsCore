package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import com.heytap.health.protocol.cardiovascular.CardiovascularProto$AssessmentRecordData;
import com.heytap.health.protocol.cardiovascular.CardiovascularProto$AssessmentRecordDataList;
import com.heytap.health.protocol.cardiovascular.CardiovascularProto$AssessmentRecordDataListV2;
import com.oplus.aiunit.vision.ko0;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000f\u001a\u00020\u000e2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0012\u001a\u00020\u00112\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/io0;", "Lcom/oplus/aiunit/vision/o4e;", "<init>", "()V", "", ExifInterface.GPS_DIRECTION_TRUE, "()Ljava/lang/String;", "", "data", "Lcom/oplus/aiunit/vision/xze;", "e", "([B)Lcom/oplus/aiunit/vision/xze;", "", "Lcom/heytap/health/protocol/cardiovascular/CardiovascularProto$AssessmentRecordData;", "", "d0", "(Ljava/util/List;)I", "", "e0", "(Ljava/util/List;)V", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAssessmentRecordDataFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AssessmentRecordDataFetcher.kt\ncom/heytap/device/data/sporthealth/pull/fetcher/AssessmentRecordDataFetcher\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,105:1\n1869#2,2:106\n*S KotlinDebug\n*F\n+ 1 AssessmentRecordDataFetcher.kt\ncom/heytap/device/data/sporthealth/pull/fetcher/AssessmentRecordDataFetcher\n*L\n93#1:106,2\n*E\n"})
/* loaded from: classes8.dex */
public final class io0 extends o4e {
    public io0() {
        super(5, 105, 106, 24);
    }

    @Override // com.oplus.aiunit.vision.o4e
    @NotNull
    public String T() {
        return "AssessmentRecordDataFetcher";
    }

    public final int d0(List<CardiovascularProto$AssessmentRecordData> data) {
        if (data.isEmpty()) {
            return 0;
        }
        return ((CardiovascularProto$AssessmentRecordData) CollectionsKt.last((List) data)).getEndTime();
    }

    @Override // com.oplus.aiunit.vision.o4e, com.oplus.aiunit.vision.wze
    @NotNull
    public ProcessPacketDataResult e(@NotNull byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ProcessPacketDataResult processPacketDataResult = new ProcessPacketDataResult(1, 0);
        try {
            List<CardiovascularProto$AssessmentRecordData> dataList = this.j ? CardiovascularProto$AssessmentRecordDataListV2.parseFrom(data).getDataList() : CardiovascularProto$AssessmentRecordDataList.parseFrom(data).getDataList();
            List<CardiovascularProto$AssessmentRecordData> list = dataList;
            if (list == null || list.isEmpty()) {
                processPacketDataResult.d(1);
                return processPacketDataResult;
            }
            f2b.o("Data-Sync", "On Assessment Record Data packet, index=" + R() + " dataSize=" + dataList.size());
            e0(dataList);
            ko0.Companion aVar = ko0.INSTANCE;
            String deviceMac = this.e;
            Intrinsics.checkNotNullExpressionValue(deviceMac, "deviceMac");
            if (!aVar.d(dataList, deviceMac)) {
                processPacketDataResult.d(4);
                return processPacketDataResult;
            }
            int iD0 = d0(dataList);
            if (iD0 > 0) {
                r(getDataType(), iD0);
                v(((CardiovascularProto$AssessmentRecordData) CollectionsKt.first((List) dataList)).getStartTime());
                u(iD0);
                t(true);
                processPacketDataResult.d(1);
                processPacketDataResult.c(iD0);
            }
            return processPacketDataResult;
        } catch (Exception unused) {
            f2b.g("Data-Sync", T() + " errorPacketData=" + o1e.b(data));
            processPacketDataResult.d(3);
            return processPacketDataResult;
        }
    }

    public final void e0(List<CardiovascularProto$AssessmentRecordData> data) {
        if (!ml0.n() || data.isEmpty()) {
            return;
        }
        for (CardiovascularProto$AssessmentRecordData cardiovascularProto$AssessmentRecordData : data) {
            String strA = yfn.a(cardiovascularProto$AssessmentRecordData.getStartTime() * 1000);
            String strA2 = yfn.a(cardiovascularProto$AssessmentRecordData.getEndTime() * 1000);
            String strC = o1e.c(cardiovascularProto$AssessmentRecordData);
            Intrinsics.checkNotNullExpressionValue(strC, "toJson(...)");
            f2b.o("Data-Sync", "Assessment record data  startTime =" + strA + " endTime = " + strA2 + new Regex("_\":").replace(strC, "\":"));
        }
    }
}
