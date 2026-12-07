package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.internal.wear_companion.zzfjm;
import com.heytap.databaseengine.model.sunshine.SunshineDetail;
import com.heytap.databaseengine.model.sunshine.SunshineStat;
import com.heytap.databaseengine.option.DataInsertOption;
import com.heytap.health.protocol.fitness.FitnessProtoV2$SunlightItem;
import com.heytap.health.protocol.fitness.FitnessProtoV2$SunlightList;
import com.heytap.health.protocol.fitness.FitnessProtoV2$SunlightStat;
import com.heytap.health.protocol.fitness.FitnessProtoV2$SunlightStatList;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/qtl;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class qtl {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/qtl$a;", "", "<init>", "()V", "Lcom/heytap/health/protocol/fitness/FitnessProtoV2$SunlightList;", "data", "", "deviceMac", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/protocol/fitness/FitnessProtoV2$SunlightList;Ljava/lang/String;)Z", "Lcom/heytap/health/protocol/fitness/FitnessProtoV2$SunlightStatList;", "b", "(Lcom/heytap/health/protocol/fitness/FitnessProtoV2$SunlightStatList;Ljava/lang/String;)Z", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSunlightDataRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SunlightDataRepository.kt\ncom/heytap/device/data/storage/SunlightDataRepository$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,93:1\n2756#2:94\n2756#2:96\n1#3:95\n1#3:97\n*S KotlinDebug\n*F\n+ 1 SunlightDataRepository.kt\ncom/heytap/device/data/storage/SunlightDataRepository$Companion\n*L\n35#1:94\n67#1:96\n35#1:95\n67#1:97\n*E\n"})
    /* renamed from: com.oplus.aiunit.vision.qtl$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(@NotNull FitnessProtoV2$SunlightList data, @NotNull String deviceMac) throws InterruptedException {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(deviceMac, "deviceMac");
            ArrayList arrayList = new ArrayList();
            String strH = mz4.h();
            String strA = oz4.a(deviceMac);
            List<FitnessProtoV2$SunlightItem> dataList = data.getDataList();
            if (dataList != null) {
                for (FitnessProtoV2$SunlightItem fitnessProtoV2$SunlightItem : dataList) {
                    Intrinsics.checkNotNull(strH);
                    arrayList.add(new SunshineDetail(strH, fitnessProtoV2$SunlightItem.getTimestamp() * 1000, deviceMac, strA, fitnessProtoV2$SunlightItem.getSunlightExposed(), fitnessProtoV2$SunlightItem.getMaxLightIntensity(), 0, 0, 192, null));
                }
            }
            DataInsertOption dataInsertOption = new DataInsertOption();
            dataInsertOption.setDataTable(zzfjm.zzF);
            dataInsertOption.setDatas(arrayList);
            u8m u8mVar = new u8m();
            c05.INSTANCE.b().insertSportHealthData(dataInsertOption).subscribe(u8mVar);
            boolean zA = u8mVar.a();
            if (!zA) {
                f2b.g("Data-Sync", "Sunlight detail data save fail, data size=" + arrayList.size());
            }
            return zA;
        }

        public final boolean b(@NotNull FitnessProtoV2$SunlightStatList data, @NotNull String deviceMac) throws InterruptedException {
            Intrinsics.checkNotNullParameter(data, "data");
            String deviceMac2 = deviceMac;
            Intrinsics.checkNotNullParameter(deviceMac2, "deviceMac");
            ArrayList arrayList = new ArrayList();
            String strH = mz4.h();
            String strA = oz4.a(deviceMac2);
            List<FitnessProtoV2$SunlightStat> dataList = data.getDataList();
            if (dataList != null) {
                for (FitnessProtoV2$SunlightStat fitnessProtoV2$SunlightStat : dataList) {
                    Intrinsics.checkNotNull(strH);
                    arrayList.add(new SunshineStat(strH, deviceMac2, strA, h55.i(fitnessProtoV2$SunlightStat.getTimestamp() * 1000), fitnessProtoV2$SunlightStat.getTotalSunlightDuration(), fitnessProtoV2$SunlightStat.getSunlightDurationGoal(), fitnessProtoV2$SunlightStat.getVitaminDPercentage(), 0, 0L, 0, 0, 0, 0, 8064, null));
                    deviceMac2 = deviceMac;
                }
            }
            DataInsertOption dataInsertOption = new DataInsertOption();
            dataInsertOption.setDataTable(1081);
            dataInsertOption.setDatas(arrayList);
            u8m u8mVar = new u8m();
            c05.INSTANCE.b().insertSportHealthData(dataInsertOption).subscribe(u8mVar);
            boolean zA = u8mVar.a();
            if (!zA) {
                f2b.g("Data-Sync", "Sunlight stat data save fail, data size=" + arrayList.size());
            }
            return zA;
        }

        public Companion() {
        }
    }
}
