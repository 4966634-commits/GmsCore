package com.heytap.device.data.sporthealth.receive;

import android.annotation.SuppressLint;
import android.location.Location;
import androidx.annotation.NonNull;
import androidx.camera.video.AudioStats;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.device.data.sporthealth.receive.j;
import com.heytap.device.data.sporthealth.receive.o;
import com.heytap.health.network.api.response.Altitude;
import com.heytap.health.network.core.BaseResponse;
import com.heytap.health.protocol.workout.WorkoutProto$AltitudeRequest;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lz;
import com.oplus.aiunit.vision.o1e;
import com.oplus.aiunit.vision.pz8;
import com.oplus.aiunit.vision.wrc;
import com.oplus.aiunit.vision.zde;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.Collections;
import java.util.List;

@SuppressLint({"CheckResult"})
/* loaded from: classes8.dex */
public class d implements o {
    public final lz i = new lz();
    public int j = ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_BUSY_VALUE;
    public int k = ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_SPORT_RUNNING_VALUE;
    public int l = ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_START_FAILED_VALUE;
    public int m = ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_NO_PERMISSION_VALUE;
    public int n = ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_NO_RESPONSE_VALUE;
    public int o = ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_TIMEOUT_VALUE;

    public class a implements j.b {
        public final /* synthetic */ j a;
        public final /* synthetic */ boolean b;

        public a(j jVar, boolean z) {
            this.a = jVar;
            this.b = z;
        }

        @Override // com.heytap.device.data.sporthealth.receive.j.b
        public void a(@NonNull Location location) {
            this.a.l();
            f2b.o("MsgProcessor", "Get location success");
            d.this.h(location.getLatitude(), location.getLongitude());
        }

        @Override // com.heytap.device.data.sporthealth.receive.j.b
        public void onFail(int i) {
            f2b.o("MsgProcessor", "Get location fail when fetch air pressure， error=" + i);
            if (this.b) {
                f2b.o("MsgProcessor", "Request air pressure without location");
                d.this.i();
            } else if (i == 2) {
                d dVar = d.this;
                dVar.m(dVar.k);
            } else {
                d dVar2 = d.this;
                dVar2.m(dVar2.l);
            }
        }
    }

    @Override // com.heytap.device.data.sporthealth.receive.o
    public List<o.a> U9() {
        return Collections.singletonList(o.a.a(4, 14));
    }

    public final boolean f(WorkoutProto$AltitudeRequest workoutProto$AltitudeRequest) {
        return false;
    }

    public final void g(boolean z, double d, double d2) {
        this.i.b(z, d, d2).D0(pz8.a()).b(new a04() { // from class: com.oplus.aiunit.vision.iz
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.k((BaseResponse) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.jz
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.l((Throwable) obj);
            }
        });
    }

    public final void h(double d, double d2) {
        g(true, d, d2);
    }

    public final void i() {
        g(false, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE);
    }

    public final void j(byte[] bArr) {
        WorkoutProto$AltitudeRequest from = null;
        if (bArr == null || bArr.length <= 0) {
            f2b.o("MsgProcessor", "Get air pressure, but request data is null");
        } else {
            try {
                from = WorkoutProto$AltitudeRequest.parseFrom(bArr);
                f2b.c("MsgProcessor", "Watch altitude request=" + o1e.c(from));
            } catch (InvalidProtocolBufferException e) {
                f2b.g("MsgProcessor", "Parse altitude request fail=" + e);
            }
        }
        if (from != null && from.getReqFlag() == 0) {
            h(from.getLatitude(), from.getLongtitude());
            return;
        }
        boolean zF = f(from);
        if (zde.j(13, "android.permission.ACCESS_FINE_LOCATION")) {
            n(zF);
            return;
        }
        f2b.o("MsgProcessor", "Get air pressure, but no location permission");
        if (zF) {
            i();
        } else {
            m(this.j);
        }
    }

    public final /* synthetic */ void k(BaseResponse baseResponse) throws Throwable {
        if (baseResponse.isSuccess()) {
            f2b.o("MsgProcessor", "Load air pressure success, air pressure=" + ((Altitude) baseResponse.getBody()).getSeaLevelPressure());
            this.i.c((Altitude) baseResponse.getBody(), 100000);
            return;
        }
        m(this.o);
        f2b.o("MsgProcessor", "Load air pressure fail, code=" + baseResponse.getErrorCode() + " errorMsg=" + baseResponse.getMessage());
    }

    public final /* synthetic */ void l(Throwable th) throws Throwable {
        f2b.o("MsgProcessor", "Load air pressure fail, error=" + th.getMessage());
        if (wrc.e()) {
            m(this.n);
        } else {
            m(this.m);
        }
    }

    public final void m(int i) {
        this.i.c(null, i);
    }

    public final void n(boolean z) {
        j jVar = new j(jf8.a());
        jVar.i(2);
        jVar.h(5000L);
        jVar.g(new a(jVar, z));
        jVar.j();
    }

    @Override // com.oplus.aiunit.vision.jp4.a
    public void onMessageReceived(@NonNull String str, @NonNull MessageEvent messageEvent) {
        f2b.o("MsgProcessor", "On receive get Location For AirPressure  msg=" + messageEvent);
        j(messageEvent.getData());
    }
}
