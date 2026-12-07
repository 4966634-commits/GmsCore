package com.heytap.wsport.courier;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.health.protocol.workout.WorkoutProto$ErrorCode;
import com.heytap.sportwatch.proto.WRunPlan;
import com.heytap.sportwatch.proto.WStaminaParm;
import com.oplus.aiunit.vision.fjm;
import com.oplus.aiunit.vision.h7;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.n9o;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.rxk;
import java.util.List;
import java.util.UUID;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@SuppressLint({"CheckResult"})
/* loaded from: classes7.dex */
public class StaminaParmCourier {

    public static class Courier extends h7 {
        public ocd<Object> F() {
            byte[] byteArray = ((WStaminaParm.GomoreDeviceId) i(WStaminaParm.GomoreDeviceId.newBuilder().build())).toByteArray();
            this.a = v((int) (System.currentTimeMillis() / 1000));
            fjm.a(toString() + "--> 向手表请求 gomore device_id --->> ");
            return A(byteArray, AnalyticsListener.EVENT_AUDIO_TRACK_INITIALIZED);
        }

        public void G(a aVar) {
            if (aVar != null) {
                hnh.m("wsspss").B(w(), nk8.g(aVar));
            } else if (!TextUtils.isEmpty(hnh.m("wsspss").t(w()))) {
                aVar = (a) nk8.a(hnh.m("wsspss").t(w()), a.class);
                fjm.c(toString() + "--> 手机APP向手表下发体能更新数据 --> 读取本地缓存的为推送的数据  " + aVar);
            }
            if (rxk.i().k()) {
                fjm.c(toString() + "--> 手环模式下 不下发体力体能数据");
                return;
            }
            if (aVar == null) {
                fjm.c(toString() + "--> 手机APP向手表下发体能更新数据 --> staminaParmPush 参数为空，请求终止  " + aVar);
                return;
            }
            if (!rxk.i().j()) {
                fjm.c(toString() + "--> 手机APP向手表下发体能更新数据 --> 没连接手表，请求终止");
                return;
            }
            WStaminaParm.StaminaParm staminaParmBuild = WStaminaParm.StaminaParm.newBuilder().setAnaerobicPtc(aVar.c).addAllPlan(aVar.h).setRestHr(aVar.g).setLastWorkoutTime(aVar.f).setStaminaLevel(aVar.a).setAerobicPtc(aVar.b).setCheckSum(n9o.d(aVar.d)).setMaxHeartrate(aVar.e).build();
            this.a = v((int) (System.currentTimeMillis() / 1000));
            fjm.a(toString() + "--> 手机APP向手表下发体能更新数据 --> 开始执行 >>>> ");
            A(staminaParmBuild.toByteArray(), AnalyticsListener.EVENT_AUDIO_TRACK_RELEASED).subscribe(this.g);
        }

        @Override // com.oplus.aiunit.vision.e6
        public int[] g() {
            return new int[]{AnalyticsListener.EVENT_AUDIO_TRACK_RELEASED, AnalyticsListener.EVENT_AUDIO_TRACK_INITIALIZED};
        }

        @Override // com.oplus.aiunit.vision.h7
        public void x(int i, byte[] bArr) {
            try {
                if (i != 1032) {
                    if (i == 1031) {
                        WStaminaParm.GomoreDeviceId from = WStaminaParm.GomoreDeviceId.parseFrom(bArr);
                        fjm.a(toString() + " --> 从手表获取 gomore device_id --> 成功 ");
                        n9o.e(from);
                        String deviceId = from.getDeviceId();
                        if (TextUtils.isEmpty(deviceId)) {
                            Object string = UUID.randomUUID().toString();
                            fjm.a(toString() + " --> device_id 为空 为不影响配对 随即生成个 --> ");
                            o(string);
                        } else {
                            o(deviceId);
                        }
                    }
                    l(null);
                }
                WorkoutProto$ErrorCode from2 = WorkoutProto$ErrorCode.parseFrom(bArr);
                n9o.e(from2);
                if (100000 == from2.getCode()) {
                    fjm.a(toString() + " --> 手机APP向手表下发体能更新数据 --> 成功 ");
                    hnh.m("wsspss").H(w());
                } else {
                    fjm.c(toString() + " --> 手机APP向手表下发体能更新数据 --> 失败 ");
                }
                l(null);
            } catch (InvalidProtocolBufferException unused) {
                l(null);
            } catch (Throwable th) {
                l(null);
                throw th;
            }
        }

        private Courier() {
        }
    }

    public static class a {
        public float a;
        public float b;
        public float c;
        public String d;
        public float e;
        public int f;
        public int g;
        public List<WRunPlan.RunPlan> h;

        public String toString() {
            return "StaminaParm{staminaLevel=" + this.a + ", aerobicPtc=" + this.b + ", checkSum='" + this.d + "', maxHeartrate=" + this.e + AbstractJsonLexerKt.END_OBJ;
        }
    }

    public static ocd<Object> a() {
        return new Courier().F();
    }

    public static void b(a aVar) {
        new Courier().G(aVar);
    }
}
