package com.oplus.aiunit.vision;

import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.health.devicemanager.util.PbDeviceInfo;
import com.heytap.health.protocol.dm.DMProto$BatteryInfo;
import com.heytap.health.protocol.dm.DMProto$BatteryNotification;
import com.heytap.health.protocol.dm.DMProto$BindKey;
import com.heytap.health.watch.commonnotification.NotificationSwitches;
import com.heytap.wearable.proto.pair.UeStateInfo;
import com.op.proto.AboutWatchProto;
import com.op.proto.BindDeviceResponse;
import com.op.proto.HealthGoalResult;
import java.util.Objects;

/* loaded from: classes2.dex */
public abstract class s5c implements zfd {
    public static String a = "MsgRecListenerAdapt";

    @Override // com.oplus.aiunit.vision.zfd
    public void a(int i, int i2, byte[] bArr) {
        try {
            if (i == 1) {
                q(i2, bArr);
            } else if (i == 2) {
                s(i2, bArr);
            } else {
                if (i != 5) {
                    return;
                }
                r(i2, bArr);
            }
        } catch (InvalidProtocolBufferException e) {
            gp4.b(a, e.getMessage());
        }
    }

    @Override // com.oplus.aiunit.vision.zfd
    public void b(int i, int i2, byte[] bArr) {
        if (i == 5 && c(i2)) {
            k(i2);
        }
    }

    public final boolean c(int i) {
        return (i > 0 && i <= 6) || i == 19 || i == 45 || i == 36;
    }

    public void d(AboutWatchProto.AboutWatchInfo aboutWatchInfo) {
    }

    public void e(BindDeviceResponse.bind_rsp_t bind_rsp_tVar) {
    }

    public void f(DMProto$BatteryNotification dMProto$BatteryNotification) {
    }

    public void g(String str, int i, int i2) {
    }

    public void h(DMProto$BindKey dMProto$BindKey) {
    }

    public void i(PbDeviceInfo pbDeviceInfo) {
    }

    public void j(int i, HealthGoalResult.HealthGoalResultData healthGoalResultData) {
    }

    public void k(int i) {
    }

    public void l(int i, int i2) {
    }

    public void m(int i, boolean z) {
    }

    public void n(int i) {
    }

    public void o(HealthGoalResult.HealthGoalResultData healthGoalResultData) {
    }

    public void p(HealthGoalResult.HealthGoalResultData healthGoalResultData) {
    }

    public final void q(int i, byte[] bArr) throws InvalidProtocolBufferException {
        if (i == 7) {
            i(PbDeviceInfo.parse(bArr));
            return;
        }
        if (i == 8) {
            DMProto$BatteryInfo from = DMProto$BatteryInfo.parseFrom(bArr);
            g(from.getDeviceMac(), from.getBatteryPercent(), from.getIsCharging());
            return;
        }
        if (i == 20) {
            Objects.requireNonNull(bArr);
            d(AboutWatchProto.AboutWatchInfo.parseFrom(bArr));
            return;
        }
        if (i == 26) {
            e(BindDeviceResponse.bind_rsp_t.parseFrom(bArr));
            return;
        }
        if (i == 49) {
            f(DMProto$BatteryNotification.parseFrom(bArr));
            return;
        }
        if (i == 99) {
            h(DMProto$BindKey.parseFrom(bArr));
            return;
        }
        switch (i) {
            case 16:
                n(UeStateInfo.parseFrom(bArr).getUeState());
                break;
            case 17:
                p(HealthGoalResult.HealthGoalResultData.parseFrom(bArr));
                break;
            case 18:
                o(HealthGoalResult.HealthGoalResultData.parseFrom(bArr));
                break;
        }
    }

    public final void r(int i, byte[] bArr) throws InvalidProtocolBufferException {
        if (c(i)) {
            j(i, HealthGoalResult.HealthGoalResultData.parseFrom(bArr));
        }
    }

    public final void s(int i, byte[] bArr) throws InvalidProtocolBufferException {
        if (bArr == null) {
            f2b.v(a, "parseNotificationAnswer: data is null");
            return;
        }
        f2b.c(a, "parse notification " + i);
        if (i == 80) {
            NotificationSwitches.NotificationSupportFeatures from = NotificationSwitches.NotificationSupportFeatures.parseFrom(bArr);
            l(from.getVersion(), from.getFeature());
        } else {
            if (i != 84) {
                return;
            }
            m(i, NotificationSwitches.NotificationResponse.parseFrom(bArr).getResponseOk());
        }
    }
}
