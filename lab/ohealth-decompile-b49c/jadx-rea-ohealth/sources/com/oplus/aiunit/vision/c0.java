package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.atrialfibril.AtrialFibrilDetail;
import com.heytap.databaseengine.model.atrialfibril.AtrialFibrilWarn;
import com.heytap.databaseengine.option.DataInsertOption;
import com.heytap.health.protocol.fitness.FitnessProto$AFibItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/c0;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class c0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\f\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/c0$a;", "", "<init>", "()V", "", "Lcom/heytap/health/protocol/fitness/FitnessProto$AFibItem;", "data", "", "dataStartTime", "", "deviceUniqueId", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;ILjava/lang/String;)Z", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.c0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(@NotNull List<FitnessProto$AFibItem> data, int dataStartTime, @NotNull String deviceUniqueId) throws InterruptedException {
            boolean zA;
            boolean zA2;
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(deviceUniqueId, "deviceUniqueId");
            DataInsertOption dataInsertOption = new DataInsertOption();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (FitnessProto$AFibItem fitnessProto$AFibItem : data) {
                AtrialFibrilDetail atrialFibrilDetail = new AtrialFibrilDetail();
                atrialFibrilDetail.setSsoid(mz4.h());
                atrialFibrilDetail.setDeviceUniqueId(deviceUniqueId);
                atrialFibrilDetail.setAtrialFibrilStatus(fitnessProto$AFibItem.getState());
                atrialFibrilDetail.setWarnFlag(fitnessProto$AFibItem.getWarnFlag());
                atrialFibrilDetail.setReliability(fitnessProto$AFibItem.getReliability());
                atrialFibrilDetail.setDataCreatedTimestamp((fitnessProto$AFibItem.getOffset() + dataStartTime) * 1000);
                arrayList.add(atrialFibrilDetail);
                if (fitnessProto$AFibItem.getWarnFlag() == 2) {
                    AtrialFibrilWarn atrialFibrilWarn = new AtrialFibrilWarn();
                    atrialFibrilWarn.setSsoid(mz4.h());
                    atrialFibrilWarn.setDeviceUniqueId(deviceUniqueId);
                    atrialFibrilWarn.setWarnFlag(fitnessProto$AFibItem.getWarnFlag());
                    atrialFibrilWarn.setAtrialFibrilStatus(fitnessProto$AFibItem.getState());
                    atrialFibrilWarn.setReliability(fitnessProto$AFibItem.getReliability());
                    atrialFibrilWarn.setDataCreatedTimestamp((fitnessProto$AFibItem.getOffset() + dataStartTime) * 1000);
                    arrayList2.add(atrialFibrilWarn);
                }
            }
            if (arrayList.size() > 0) {
                dataInsertOption.setDataTable(AnalyticsListener.EVENT_RENDERER_READY_CHANGED);
                dataInsertOption.setDatas(arrayList);
                u8m u8mVar = new u8m();
                c05.INSTANCE.b().insertSportHealthData(dataInsertOption).subscribe(u8mVar);
                zA = u8mVar.a();
            } else {
                zA = true;
            }
            if (arrayList2.size() > 0) {
                dataInsertOption.setDataTable(1034);
                dataInsertOption.setDatas(arrayList2);
                u8m u8mVar2 = new u8m();
                c05.INSTANCE.b().insertSportHealthData(dataInsertOption).subscribe(u8mVar2);
                zA2 = u8mVar2.a();
            } else {
                zA2 = true;
            }
            f2b.c("Data-Sync", "Save AFib data resultNormal=" + zA + ", resultWarn=" + zA2 + ", data startTime=" + c05.INSTANCE.a(dataStartTime * 1000) + ", normalSize=" + arrayList.size() + ", warnSize=" + arrayList2.size());
            return zA && zA2;
        }

        public Companion() {
        }
    }
}
