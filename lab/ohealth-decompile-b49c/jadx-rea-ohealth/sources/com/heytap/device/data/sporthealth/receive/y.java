package com.heytap.device.data.sporthealth.receive;

import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.UserGoalInfo;
import com.heytap.device.data.sporthealth.receive.o;
import com.heytap.health.protocol.fitness.FitnessProto$StringRequest;
import com.heytap.health.protocol.workout.WorkoutProto$ErrorCode;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gz0;
import com.oplus.aiunit.vision.yv0;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class y implements o {

    public class a extends yv0<CommonBackBean> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            y.this.c(commonBackBean.getErrorCode() == 0);
        }
    }

    @Override // com.heytap.device.data.sporthealth.receive.o
    public List<o.a> U9() {
        return Collections.singletonList(o.a.a(5, 50));
    }

    public final void b(int i) {
        ArrayList arrayList = new ArrayList();
        UserGoalInfo userGoalInfo = new UserGoalInfo();
        userGoalInfo.setSsoid(bm.a().getSsoid());
        userGoalInfo.setType(0);
        userGoalInfo.setValue(String.valueOf(i));
        userGoalInfo.setSyncStatus(0);
        userGoalInfo.setModifiedTime(System.currentTimeMillis());
        arrayList.add(userGoalInfo);
        SportHealthDataAPI.getInstance().setUserGoalInfo(arrayList).subscribe(new a());
    }

    public final void c(boolean z) {
        f2b.o("MsgProcessor", "Send set step goal result=" + z);
        gz0.s().K(new MessageEvent(5, 50, WorkoutProto$ErrorCode.newBuilder().setCode(z ? 100000 : ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE).build().toByteArray()));
    }

    @Override // com.oplus.aiunit.vision.jp4.a
    public void onMessageReceived(String str, MessageEvent messageEvent) {
        try {
            FitnessProto$StringRequest from = FitnessProto$StringRequest.parseFrom(messageEvent.getData());
            f2b.o("MsgProcessor", "On receive step goal config data=" + from);
            JSONObject jSONObject = new JSONObject(from.getValue());
            if (jSONObject.has("step")) {
                b(jSONObject.optInt("step"));
            }
        } catch (InvalidProtocolBufferException | JSONException e) {
            f2b.o("MsgProcessor", "Set step config data error=" + e);
            c(false);
        }
    }
}
