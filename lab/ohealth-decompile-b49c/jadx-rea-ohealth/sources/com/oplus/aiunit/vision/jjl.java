package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.stress.Stress;
import com.heytap.databaseengine.option.DataInsertOption;
import com.heytap.health.protocol.fitness.FitnessProto$StressItem;
import com.oplus.aiunit.vision.c05;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/jjl;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class jjl {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\f\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/jjl$a;", "", "<init>", "()V", "", "Lcom/heytap/health/protocol/fitness/FitnessProto$StressItem;", "data", "", "dataStartTime", "", "deviceUniqueId", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;ILjava/lang/String;)Z", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.jjl$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final boolean a(@NotNull List<FitnessProto$StressItem> data, int dataStartTime, @NotNull String deviceUniqueId) throws InterruptedException {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(deviceUniqueId, "deviceUniqueId");
            ArrayList arrayList = new ArrayList();
            Iterator<FitnessProto$StressItem> it = data.iterator();
            while (true) {
                int i = 0;
                if (!it.hasNext()) {
                    break;
                }
                FitnessProto$StressItem next = it.next();
                Stress stress = new Stress();
                stress.setDataCreatedTimestamp((dataStartTime + (next.getMinuteOffset() * 60)) * 1000);
                stress.setStressValue(next.getStress());
                if (next.getType() != 0) {
                    i = 1;
                }
                stress.setStressType(i);
                stress.setDisplay(1);
                stress.setSsoid(mz4.h());
                stress.setDeviceUniqueId(deviceUniqueId);
                stress.setSdnn(Integer.valueOf(next.getSdnn()));
                stress.setRmssd(Integer.valueOf(next.getRmssd()));
                arrayList.add(stress);
            }
            if (arrayList.size() == 0) {
                return true;
            }
            Object obj = arrayList.get(0);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.heytap.databaseengine.model.stress.Stress");
            long dataCreatedTimestamp = ((Stress) obj).getDataCreatedTimestamp();
            Object obj2 = arrayList.get(arrayList.size() - 1);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.heytap.databaseengine.model.stress.Stress");
            long dataCreatedTimestamp2 = ((Stress) obj2).getDataCreatedTimestamp();
            c05.Companion companion = c05.INSTANCE;
            f2b.o("Data-Sync", "Start Save Stress startTime=" + companion.a(dataCreatedTimestamp) + " endTime=" + companion.a(dataCreatedTimestamp2) + ", size=" + arrayList.size());
            DataInsertOption dataInsertOption = new DataInsertOption();
            dataInsertOption.setDataTable(1017);
            dataInsertOption.setDatas(arrayList);
            u8m u8mVar = new u8m();
            companion.b().insertSportHealthData(dataInsertOption).subscribe(u8mVar);
            boolean zA = u8mVar.a();
            String str = zA ? "Success" : "Fail";
            f2b.o("Data-Sync", "Save Stress " + str + ", startTime=" + companion.a(dataCreatedTimestamp) + " endTime=" + companion.a(dataCreatedTimestamp2) + ",  size=" + arrayList.size());
            return zA;
        }

        public Companion() {
        }
    }
}
