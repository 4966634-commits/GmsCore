package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.protobuf.ByteString;
import com.heytap.databaseengine.model.relax.Relax;
import com.heytap.databaseengine.option.DataInsertOption;
import com.heytap.health.protocol.fitness.FitnessProtoV2$RelaxDetailDataV2;
import com.heytap.health.protocol.fitness.FitnessProtoV2$RelaxItemV2;
import com.heytap.health.protocol.relax.RelaxProto$RelaxItem;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/tsg;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class tsg {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\r\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0013\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/tsg$a;", "", "<init>", "()V", "", "Lcom/heytap/health/protocol/relax/RelaxProto$RelaxItem;", "data", "", "deviceUniqueId", "", "b", "(Ljava/util/List;Ljava/lang/String;)Z", "Lcom/heytap/health/protocol/fitness/FitnessProtoV2$RelaxDetailDataV2;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/protocol/fitness/FitnessProtoV2$RelaxDetailDataV2;Ljava/lang/String;)Z", "Lcom/google/protobuf/ByteString;", "heartRates", "", "offsets", "c", "(Lcom/google/protobuf/ByteString;Ljava/util/List;)Ljava/lang/String;", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.tsg$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(@NotNull FitnessProtoV2$RelaxDetailDataV2 data, @NotNull String deviceUniqueId) {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(deviceUniqueId, "deviceUniqueId");
            ArrayList arrayList = new ArrayList();
            for (FitnessProtoV2$RelaxItemV2 fitnessProtoV2$RelaxItemV2 : data.getDataList()) {
                Relax relax = new Relax();
                relax.setSsoid(c05.INSTANCE.d());
                relax.setDeviceUniqueId(deviceUniqueId);
                relax.setDisplay(1);
                relax.setSyncStatus(0);
                relax.setType(fitnessProtoV2$RelaxItemV2.getType());
                relax.setSubType(fitnessProtoV2$RelaxItemV2.getSubType());
                relax.setStartTimestamp(fitnessProtoV2$RelaxItemV2.getStartTime() * 1000);
                relax.setRelaxDuration(fitnessProtoV2$RelaxItemV2.getDuration());
                relax.setMinHeartRate(fitnessProtoV2$RelaxItemV2.getHeartRateMin());
                relax.setMaxHeartRate(fitnessProtoV2$RelaxItemV2.getHeartRateMax());
                relax.setStressValue(fitnessProtoV2$RelaxItemV2.getStressAvg());
                relax.setPhysicalMental(Integer.valueOf(fitnessProtoV2$RelaxItemV2.getPhysicalMental()));
                relax.setPhysicalMentalState(Integer.valueOf(fitnessProtoV2$RelaxItemV2.getPhysicalMentalState()));
                arrayList.add(relax);
            }
            DataInsertOption dataInsertOption = new DataInsertOption();
            dataInsertOption.setDatas(arrayList);
            dataInsertOption.setDataTable(1024);
            u8m u8mVar = new u8m();
            c05.INSTANCE.b().insertSportHealthData(dataInsertOption).subscribe(u8mVar);
            return u8mVar.a();
        }

        public final boolean b(@NotNull List<RelaxProto$RelaxItem> data, @NotNull String deviceUniqueId) {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(deviceUniqueId, "deviceUniqueId");
            ArrayList arrayList = new ArrayList();
            for (RelaxProto$RelaxItem relaxProto$RelaxItem : data) {
                Relax relax = new Relax();
                relax.setSsoid(c05.INSTANCE.d());
                relax.setDeviceUniqueId(deviceUniqueId);
                relax.setDisplay(1);
                relax.setSyncStatus(0);
                relax.setType(relaxProto$RelaxItem.getType());
                relax.setSubType(relaxProto$RelaxItem.getSubType());
                relax.setStartTimestamp(relaxProto$RelaxItem.getStartTime() * 1000);
                relax.setRelaxDuration(relaxProto$RelaxItem.getDuration());
                relax.setMinHeartRate(relaxProto$RelaxItem.getHeartRateMin());
                relax.setMaxHeartRate(relaxProto$RelaxItem.getHeartRateMax());
                relax.setStressValue(relaxProto$RelaxItem.getStressAvg());
                ByteString heartRateValues = relaxProto$RelaxItem.getHeartRateValues();
                Intrinsics.checkNotNullExpressionValue(heartRateValues, "getHeartRateValues(...)");
                List<Integer> heartRateOffsetList = relaxProto$RelaxItem.getHeartRateOffsetList();
                Intrinsics.checkNotNullExpressionValue(heartRateOffsetList, "getHeartRateOffsetList(...)");
                relax.setHeartRateDetail(c(heartRateValues, heartRateOffsetList));
                arrayList.add(relax);
            }
            DataInsertOption dataInsertOption = new DataInsertOption();
            dataInsertOption.setDatas(arrayList);
            dataInsertOption.setDataTable(1024);
            u8m u8mVar = new u8m();
            c05.INSTANCE.b().insertSportHealthData(dataInsertOption).subscribe(u8mVar);
            return u8mVar.a();
        }

        public final String c(ByteString heartRates, List<Integer> offsets) {
            if (heartRates.size() != offsets.size()) {
                f2b.g("Data-Sync", "Relax heart rate detail error, value size not equal offset size, valueSize=" + heartRates.size() + ", offsetSize=" + offsets.size());
            }
            int iCoerceAtMost = RangesKt.coerceAtMost(heartRates.size(), offsets.size());
            StringBuilder sb = new StringBuilder("2,value,offset");
            for (int i = 0; i < iCoerceAtMost; i++) {
                sb.append(Consistents.CONTACT_DOS);
                sb.append((int) heartRates.byteAt(i));
                sb.append(Consistents.CONTACT_DOS);
                sb.append(offsets.get(i));
            }
            return sb.toString();
        }

        public Companion() {
        }
    }
}
