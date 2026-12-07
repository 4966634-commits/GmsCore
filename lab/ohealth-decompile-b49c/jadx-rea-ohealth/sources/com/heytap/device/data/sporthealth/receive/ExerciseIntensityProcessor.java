package com.heytap.device.data.sporthealth.receive;

import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.databaseengine.model.exerciseload.ExerciseIntensity;
import com.heytap.device.data.sporthealth.receive.o;
import com.heytap.health.protocol.workout.WorkoutProto$sport_record_intensity_cell;
import com.heytap.health.protocol.workout.WorkoutProto$sport_record_intensity_multi_cell;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00132\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/heytap/device/data/sporthealth/receive/ExerciseIntensityProcessor;", "Lcom/heytap/device/data/sporthealth/receive/o;", "<init>", "()V", "", "Lcom/heytap/device/data/sporthealth/receive/o$a;", "U9", "()Ljava/util/List;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "", "onMessageReceived", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "Lcom/heytap/health/protocol/workout/WorkoutProto$sport_record_intensity_multi_cell;", "data", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/protocol/workout/WorkoutProto$sport_record_intensity_multi_cell;Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class ExerciseIntensityProcessor implements o {
    @Override // com.heytap.device.data.sporthealth.receive.o
    @NotNull
    public List<o.a> U9() {
        return CollectionsKt.listOf(o.a.a(4, 62));
    }

    public final void a(WorkoutProto$sport_record_intensity_multi_cell data, String mac) {
        try {
            ArrayList arrayList = new ArrayList();
            for (WorkoutProto$sport_record_intensity_cell workoutProto$sport_record_intensity_cell : data.getDataList()) {
                ExerciseIntensity exerciseIntensity = new ExerciseIntensity();
                String ssoid = bm.a().getSsoid();
                Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
                exerciseIntensity.setSsoid(ssoid);
                exerciseIntensity.setDataClient(mac);
                exerciseIntensity.setStartTimestamp(workoutProto$sport_record_intensity_cell.getSportsStartTime() * 1000);
                exerciseIntensity.setSportMode(Integer.valueOf(workoutProto$sport_record_intensity_cell.getSportType()));
                exerciseIntensity.setDuration(workoutProto$sport_record_intensity_cell.getDuration() * 1000);
                exerciseIntensity.setValue(Double.valueOf(workoutProto$sport_record_intensity_cell.getUserIntensity()));
                exerciseIntensity.setRawExerciseIntensity(Integer.valueOf(workoutProto$sport_record_intensity_cell.getAlgoInfo().getAlgoIntensity()));
                exerciseIntensity.setAlgoExerciseLoad(Integer.valueOf(workoutProto$sport_record_intensity_cell.getAlgoInfo().getTrainload()));
                exerciseIntensity.setAlgoResult(Integer.valueOf(workoutProto$sport_record_intensity_cell.getAlgoInfo().getResultInfo()));
                exerciseIntensity.setFlashId(Integer.valueOf(workoutProto$sport_record_intensity_cell.getAlgoInfo().getFlashId()));
                exerciseIntensity.setModifySource(Integer.valueOf(workoutProto$sport_record_intensity_cell.getSource().getNumber()));
                exerciseIntensity.setUpdateTimestamp(workoutProto$sport_record_intensity_cell.getTimestamp() * 1000);
                exerciseIntensity.setSyncToDevice(1);
                if (workoutProto$sport_record_intensity_cell.getSportsStartTime() > 1735660800 && workoutProto$sport_record_intensity_cell.getDuration() > 0) {
                    arrayList.add(exerciseIntensity);
                }
            }
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(fw8.a.b("EIReport")), null, null, new ExerciseIntensityProcessor$handleExerciseIntensitySyncResponse$1(arrayList, mac, null), 3, null);
        } catch (Exception e) {
            f2b.g("ExerciseIntensityProcessor", "Handle exercise intensity report response error: " + e);
        }
    }

    @Override // com.oplus.aiunit.vision.jp4.a
    public void onMessageReceived(@NotNull String mac, @NotNull MessageEvent event) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(event, "event");
        f2b.o("ExerciseIntensityProcessor", "OnMessageReceived exercise intensity sync data from device: " + mac);
        try {
            WorkoutProto$sport_record_intensity_multi_cell from = WorkoutProto$sport_record_intensity_multi_cell.parseFrom(event.getData());
            Intrinsics.checkNotNull(from);
            a(from, mac);
        } catch (Exception e) {
            f2b.g("ExerciseIntensityProcessor", "Parse exercise intensity sync data error: " + e);
        }
    }
}
