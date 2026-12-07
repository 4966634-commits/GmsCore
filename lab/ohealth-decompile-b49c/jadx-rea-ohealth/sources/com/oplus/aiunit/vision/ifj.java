package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import com.heytap.health.protocol.fitness.FitnessProto$SleepStatisticsData;
import com.heytap.health.protocol.fitness.FitnessProto$SleepStatisticsDetailData;
import com.heytap.health.protocol.fitness.FitnessProtoV2$SleepStatisticsDataForColumbus;
import com.heytap.health.protocol.fitness.FitnessProtoV2$SleepStatisticsDataV2;
import com.heytap.health.protocol.fitness.FitnessProtoV2$SleepStatisticsItemDataV2;
import com.oplus.aiunit.vision.es5;
import com.oplus.aiunit.vision.jfj;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u001d\u0010\u0017\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00160\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/ifj;", "Lcom/oplus/aiunit/vision/o4e;", "<init>", "()V", "", "Lcom/heytap/health/protocol/fitness/FitnessProto$SleepStatisticsDetailData;", "prePacketData", "", "e0", "(Ljava/util/List;)I", "data", "", "f0", "(Ljava/util/List;)V", "", ExifInterface.GPS_DIRECTION_TRUE, "()Ljava/lang/String;", "", "Lcom/oplus/aiunit/vision/xze;", "e", "([B)Lcom/oplus/aiunit/vision/xze;", "h0", "Lcom/heytap/health/protocol/fitness/FitnessProtoV2$SleepStatisticsItemDataV2;", "g0", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class ifj extends o4e {
    public ifj() {
        super(5, 98, 99, 21);
    }

    private final int e0(List<FitnessProto$SleepStatisticsDetailData> prePacketData) {
        return ((FitnessProto$SleepStatisticsDetailData) CollectionsKt.last((List) prePacketData)).getDateTime();
    }

    private final void f0(List<FitnessProto$SleepStatisticsDetailData> data) {
        if (ml0.n()) {
            List<FitnessProto$SleepStatisticsDetailData> list = data;
            if (list.isEmpty()) {
                f2b.o("Data-Sync", "Print detail Log sleep statistics data is null");
                return;
            }
            int size = list.size();
            for (int i = 0; i < size; i++) {
                f2b.o("Data-Sync", "sleep statistics data size = " + data.size() + " datetime=" + yfn.a(data.get(i).getDateTime() * 1000) + ", avg sleep spo2 =" + data.get(i).getAvgSleepSpo2() + ", avg sleep heart rate = " + data.get(i).getAvgSleepHeartRate() + ", sleep heart rate range low = " + data.get(i).getSleepHeartRateRangeLow() + ", sleep heart rate range hight = " + data.get(i).getSleepHeartRateRangeHight() + ", avg sleep breathe rang low = " + data.get(i).getAvgSleepBreatheRangLow() + ", avg sleep breathe rang hight = " + data.get(i).getAvgSleepBreatheRangHight());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i0(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.N7() && applyInfo.C8(es5.BaseDevice.a.b.c);
    }

    @Override // com.oplus.aiunit.vision.o4e
    @NotNull
    public String T() {
        return "SleepStatisticsDataFetcher";
    }

    @Override // com.oplus.aiunit.vision.o4e, com.oplus.aiunit.vision.wze
    @NotNull
    public ProcessPacketDataResult e(@NotNull byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (((Boolean) ur5.d(this.e).a(new Function1() { // from class: com.oplus.aiunit.vision.hfj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ifj.i0((uv5) obj));
            }
        })).booleanValue()) {
            f2b.g("Data-Sync", T() + " process new pb sleep statistic data");
            return h0(data);
        }
        ProcessPacketDataResult processPacketDataResult = new ProcessPacketDataResult(1, 0);
        try {
            List<FitnessProto$SleepStatisticsDetailData> dataList = this.j ? FitnessProtoV2$SleepStatisticsDataV2.parseFrom(data).getDataList() : FitnessProto$SleepStatisticsData.parseFrom(data).getDataList();
            List<FitnessProto$SleepStatisticsDetailData> list = dataList;
            if (list == null || list.isEmpty()) {
                processPacketDataResult.d(1);
                return processPacketDataResult;
            }
            f2b.o("Data-Sync", "On sleep statistics data packet, index=" + R() + " size = " + dataList.size());
            f0(dataList);
            jfj.Companion aVar = jfj.INSTANCE;
            String deviceMac = this.e;
            Intrinsics.checkNotNullExpressionValue(deviceMac, "deviceMac");
            if (!aVar.d(dataList, deviceMac)) {
                processPacketDataResult.d(4);
                return processPacketDataResult;
            }
            int iE0 = e0(dataList);
            if (iE0 > 0) {
                r(getDataType(), iE0);
                v(dataList.get(0).getDateTime());
                u(iE0);
            }
            processPacketDataResult.d(1);
            processPacketDataResult.c(iE0);
            return processPacketDataResult;
        } catch (Exception unused) {
            f2b.g("Data-Sync", T() + " errorPacketData=" + o1e.b(data));
            processPacketDataResult.d(3);
            return processPacketDataResult;
        }
    }

    public final void g0(List<FitnessProtoV2$SleepStatisticsItemDataV2> data) {
        List<FitnessProtoV2$SleepStatisticsItemDataV2> list = data;
        if (ml0.n()) {
            List<FitnessProtoV2$SleepStatisticsItemDataV2> list2 = list;
            String str = "Data-Sync";
            if (list2.isEmpty()) {
                f2b.o("Data-Sync", "Print detail Log sleep statistics data is null");
                return;
            }
            int size = list2.size();
            int i = 0;
            while (i < size) {
                int i2 = size;
                String str2 = str;
                int i3 = i;
                f2b.o(str2, "sleep statistics data size = " + list.size() + " datetime=" + yfn.a(list.get(i).getDateTime() * 1000) + ", avg sleep spo2 =" + list.get(i).getAvgSleepSpo2() + ", sleep_bed_time = " + list.get(i).getSleepBedTime() + ", sleep_outbed_time = " + list.get(i).getSleepOutbedTime() + ", sleep_duration = " + list.get(i).getSleepDuration() + ", sleep_burden = " + list.get(i).getSleepBurden() + ", sleep_recovery_rate = " + list.get(i).getSleepRecoveryRate() + ", sleep_recovery_diff_value = " + list.get(i).getSleepRecoveryDiffValue() + ", hrv_base_data = " + list.get(i).getHrvData().getBaseData() + ", hrv_range_low = " + list.get(i).getHrvData().getBaseRangeLow() + ", hrv_range_high = " + list.get(i).getHrvData().getBaseRangeHight() + ", hrv_reasonable_low = " + list.get(i).getHrvData().getBaseReasonableRangeLow() + ", hrv_reasonable_hight = " + list.get(i).getHrvData().getBaseReasonableRangeHight() + ", heart_base_data = " + list.get(i).getHeartData().getBaseData() + ", heart_range_low = " + list.get(i).getHeartData().getBaseRangeLow() + ", heart_range_high = " + list.get(i).getHeartData().getBaseRangeHight() + ", heart_reasonable_low = " + list.get(i).getHeartData().getBaseReasonableRangeLow() + ", heart_reasonable_hight = " + list.get(i).getHeartData().getBaseReasonableRangeHight() + ", breathe_base_data = " + list.get(i).getBreatheData().getBaseData() + ", breathe_range_low = " + list.get(i).getBreatheData().getBaseRangeLow() + ", breathe_range_high = " + list.get(i).getBreatheData().getBaseRangeHight() + ", breathe_reasonable_low = " + list.get(i).getBreatheData().getBaseReasonableRangeLow() + ", breathe_reasonable_hight = " + list.get(i).getBreatheData().getBaseReasonableRangeHight() + ", heart_rate_warning_label = " + list.get(i).getHeartRateWarningLabel());
                list = data;
                int sleepBedCount = list.get(i3).getSleepBedCount();
                StringBuilder sb = new StringBuilder();
                sb.append("sleep statistics sleep bed time data size = ");
                sb.append(sleepBedCount);
                f2b.o(str2, sb.toString());
                if (sleepBedCount != 0) {
                    for (int i4 = 0; i4 < sleepBedCount; i4++) {
                        f2b.o(str2, "sleep statistics sleep bed time type = " + list.get(i3).getSleepBed(i4).getType() + " time = " + yfn.a(list.get(i3).getSleepBed(i4).getDateTime() * 1000));
                    }
                }
                i = i3 + 1;
                str = str2;
                size = i2;
            }
        }
    }

    public final ProcessPacketDataResult h0(byte[] data) {
        ProcessPacketDataResult processPacketDataResult = new ProcessPacketDataResult(1, 0);
        try {
            FitnessProtoV2$SleepStatisticsDataForColumbus from = FitnessProtoV2$SleepStatisticsDataForColumbus.parseFrom(data);
            if (from == null) {
                processPacketDataResult.d(3);
                return processPacketDataResult;
            }
            List<FitnessProtoV2$SleepStatisticsItemDataV2> dataList = from.getDataList();
            if (dataList == null || dataList.isEmpty()) {
                processPacketDataResult.d(1);
                f2b.o("Data-Sync", "sleep statistics data size is 0");
                return processPacketDataResult;
            }
            List<FitnessProtoV2$SleepStatisticsItemDataV2> dataList2 = from.getDataList();
            Intrinsics.checkNotNullExpressionValue(dataList2, "getDataList(...)");
            g0(dataList2);
            jfj.Companion aVar = jfj.INSTANCE;
            List<FitnessProtoV2$SleepStatisticsItemDataV2> dataList3 = from.getDataList();
            Intrinsics.checkNotNullExpressionValue(dataList3, "getDataList(...)");
            String deviceMac = this.e;
            Intrinsics.checkNotNullExpressionValue(deviceMac, "deviceMac");
            if (!aVar.e(dataList3, deviceMac)) {
                processPacketDataResult.d(4);
                return processPacketDataResult;
            }
            int endTime = from.getEndTime();
            if (endTime > 0) {
                r(getDataType(), endTime);
                v(from.getStartTime());
                u(endTime);
                t(true);
            }
            processPacketDataResult.d(1);
            processPacketDataResult.c(endTime);
            return processPacketDataResult;
        } catch (Exception unused) {
            f2b.g("Data-Sync", T() + " errorPacketData=" + o1e.b(data));
            processPacketDataResult.d(3);
            return processPacketDataResult;
        }
    }
}
