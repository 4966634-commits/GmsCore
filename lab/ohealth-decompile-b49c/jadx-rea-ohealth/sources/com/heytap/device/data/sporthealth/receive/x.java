package com.heytap.device.data.sporthealth.receive;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.device.data.sporthealth.receive.o;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.device_settings.setting.IDeviceSettingService;
import com.heytap.health.menstrual.data.PredictDaysBean;
import com.heytap.health.protocol.fitness.FitnessProto$DeviceDataChangedNotify;
import com.heytap.health.protocol.workout.WorkoutProto$ErrorCode;
import com.oplus.aiunit.vision.bxb;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.gz0;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.n1e;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.os5;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.ur5;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public class x implements o {
    public final int i = 1;
    public final int j = 2;
    public final int k = 3;
    public final int l = 4;
    public final int m = 5;
    public final int n = 6;
    public final int o = 7;
    public final int p = 8;
    public final int q = 9;
    public final int r = 10;
    public final int s = 11;
    public final int t = 12;
    public final int u = 13;
    public final int v = 14;
    public final int w = 15;
    public final int x = 16;
    public final int y = 17;
    public final int z = 18;
    public final int A = 19;
    public final int B = 20;
    public final int C = 21;
    public final int D = 22;
    public final int E = 25;
    public final int F = 28;
    public final int G = 30;
    public AtomicLong H = new AtomicLong(0);
    public final Handler I = new Handler(Looper.getMainLooper());

    public static void f(String str) {
        f2b.o("MsgProcessor", "notifyUserByBroadcast:" + str);
        Intent intent = new Intent(str);
        Context contextA = jf8.a();
        intent.setPackage(contextA.getPackageName());
        contextA.sendBroadcast(intent);
    }

    @Override // com.heytap.device.data.sporthealth.receive.o
    public List<o.a> U9() {
        return Arrays.asList(o.a.a(5, 65), o.a.a(4, 39));
    }

    public final /* synthetic */ void d() {
        this.H.set(System.currentTimeMillis());
        f("action_menstrual_symptom_changed");
    }

    public final /* synthetic */ void e() {
        this.H.set(System.currentTimeMillis());
        f("action_menstrual_symptom_changed");
    }

    @Override // com.oplus.aiunit.vision.jp4.a
    public void onMessageReceived(final String str, MessageEvent messageEvent) {
        gp4.d("MsgProcessor", "On receive sport health data changed msg=" + messageEvent);
        try {
            FitnessProto$DeviceDataChangedNotify from = FitnessProto$DeviceDataChangedNotify.parseFrom(messageEvent.getData());
            gp4.d("MsgProcessor", "Sport health data changed, sid=" + messageEvent.getServiceId() + " data=" + n1e.a(from));
            if (messageEvent.getServiceId() == 5) {
                if (from.getDataType() == 1) {
                    os5.h(2, 12);
                } else if (from.getDataType() == 2) {
                    os5.h(2, 2, 14, 13);
                } else if (from.getDataType() == 3) {
                    gp4.d("MsgProcessor", "On sport health setting changed bala bala");
                    Intent intent = new Intent("action_device_shs_changed");
                    intent.putExtra("device_mac", str);
                    Context contextA = jf8.a();
                    intent.setPackage(contextA.getPackageName());
                    contextA.sendBroadcast(intent);
                } else if (from.getDataType() == 4) {
                    os5.h(2, 3);
                } else if (from.getDataType() == 5) {
                    if (((Boolean) ur5.d(str).a(new Function1() { // from class: com.oplus.aiunit.vision.mck
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(((uv5) obj).I7());
                        }
                    })).booleanValue()) {
                        os5.h(2, 23);
                    } else {
                        os5.h(2, 4);
                    }
                } else if (from.getDataType() == 6) {
                    os5.h(2, 8);
                } else if (from.getDataType() == 7) {
                    os5.h(2, 1);
                } else if (from.getDataType() == 8) {
                    os5.h(2, 21);
                } else if (from.getDataType() == 9) {
                    os5.h(2, 22);
                } else if (from.getDataType() == 10) {
                    os5.h(2, 4);
                } else if (from.getDataType() == 11) {
                    os5.h(2, 20);
                } else if (from.getDataType() == 12) {
                    os5.h(2, 19);
                } else if (from.getDataType() == 13) {
                    os5.h(2, 13);
                } else if (from.getDataType() == 14) {
                    os5.h(2, 12, 24);
                } else if (from.getDataType() == 21) {
                    f2b.o("MsgProcessor", "ecg active change");
                    ((IDeviceSettingService) u1.c().a("/settings/device/DeviceSettingServiceImpl").navigation()).y2();
                } else if (from.getDataType() == 22) {
                    f2b.o("MsgProcessor", "join project state change");
                    ((IDeviceSettingService) u1.c().a("/settings/device/DeviceSettingServiceImpl").navigation()).d0();
                } else if (from.getDataType() == 19) {
                    f("action_menstrual_cycle_changed");
                } else if (from.getDataType() == 25) {
                    f2b.o("MsgProcessor", "wt oobe state change");
                    ThreadUtils.doInBackground("wttOOBE", new Runnable() { // from class: com.oplus.aiunit.vision.nck
                        @Override // java.lang.Runnable
                        public final void run() {
                            bro.c(str);
                        }
                    });
                } else if (from.getDataType() == 20) {
                    this.I.removeCallbacksAndMessages(null);
                    if (System.currentTimeMillis() - this.H.get() > 1000) {
                        this.I.post(new Runnable() { // from class: com.oplus.aiunit.vision.ock
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.i.d();
                            }
                        });
                    } else {
                        this.I.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.pck
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.i.e();
                            }
                        }, 1000L);
                    }
                } else if (from.getDataType() == 28) {
                    bxb.c();
                } else if (from.getDataType() == 30) {
                    String extra = from.getExtra();
                    f2b.o("MsgProcessor", "Menstrual cycle prediction reminder = " + extra);
                    if (TextUtils.isEmpty(extra)) {
                        return;
                    }
                    try {
                        PredictDaysBean predictDaysBean = (PredictDaysBean) nk8.a(extra, PredictDaysBean.class);
                        if (predictDaysBean != null) {
                            bxb.b(predictDaysBean.getPredictDays());
                        }
                    } catch (Exception e) {
                        f2b.g("MsgProcessor", "notifyPredictTime error = " + e.getMessage());
                    }
                }
            } else if (from.getDataType() == 1) {
                os5.h(2, 5);
            } else if (from.getDataType() == 2) {
                os5.h(2, 9);
            } else if (from.getDataType() == 3) {
                os5.h(2, 18);
            }
            gz0.s().K(new MessageEvent(messageEvent.getServiceId(), messageEvent.getCommandId(), WorkoutProto$ErrorCode.newBuilder().setCode(100000).build().toByteArray()));
        } catch (InvalidProtocolBufferException e2) {
            gp4.b("MsgProcessor", "Parse sport health data change notify msg fail=" + e2);
        }
    }
}
