package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.devicemanager.client.call.DMCallException;
import com.heytap.health.protocol.dm.DMProto$ConnectDeviceInfo;
import com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterData;
import com.oplus.aiunit.vision.kq4;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes8.dex */
public class kx5 {
    public static final HashMap<String, kx5> b = new HashMap<>();
    public String a;

    public class a extends yv0<CommonBackBean> {
        public final /* synthetic */ zv5 i;

        /* renamed from: com.oplus.aiunit.vision.kx5$a$a, reason: collision with other inner class name */
        public class C0542a implements kp4 {
            public C0542a() {
            }

            @Override // com.oplus.aiunit.vision.kp4
            public void a(@NonNull String str, @NonNull MessageEvent messageEvent) {
                try {
                    DMProto$ConnectDeviceInfo from = DMProto$ConnectDeviceInfo.parseFrom(messageEvent.getData());
                    kx5.this.f(from);
                    a.this.i.a(from);
                } catch (InvalidProtocolBufferException e) {
                    f2b.g("DeviceInfoManager", "[report] --> " + e.getMessage());
                    kx5.this.f(null);
                    a.this.i.a(null);
                }
            }

            @Override // com.oplus.aiunit.vision.kp4
            public void b(@NonNull DMCallException dMCallException) {
            }
        }

        public a(zv5 zv5Var) {
            this.i = zv5Var;
        }

        @Override // com.oplus.aiunit.vision.yv0, com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            super.onError(th);
            f2b.g("DeviceInfoManager", "userInfo error " + th.getMessage());
            kx5.this.f(null);
            this.i.a(null);
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            if (commonBackBean.getErrorCode() != 0) {
                kx5.this.f(null);
                this.i.a(null);
                return;
            }
            UserInfo userInfo = (UserInfo) ((List) commonBackBean.getObj()).get(0);
            f2b.c("DeviceInfoManager", "userInfo = " + userInfo.toString());
            lo4.devicePrimary.callApi.h(kx5.this.a, kx5.d(userInfo.getAccountName(), kx5.this.a), new C0542a(), new kq4.b(1, 7), 0L, 0);
        }
    }

    public kx5(String str) {
        this.a = str;
    }

    public static kx5 c(String str) {
        HashMap<String, kx5> map = b;
        if (map.get(str) != null) {
            return map.get(str);
        }
        kx5 kx5Var = new kx5(str);
        map.put(str, kx5Var);
        return kx5Var;
    }

    public static MessageEvent d(String str, String str2) {
        int i;
        if (xim.y()) {
            f2b.c("DeviceInfoManager", "current phone is linkage phone");
            i = 1;
        } else {
            i = 0;
        }
        return new MessageEvent(1, 7, DMProto$DeviceInfoRequesterData.newBuilder().setDeviceBtMac(str2).setLinkagePhone(i).setDevicePhoneNumber(str).build().toByteArray());
    }

    public void e(zv5 zv5Var) {
        if (TextUtils.isEmpty(this.a)) {
            f(null);
            return;
        }
        if (!TextUtils.equals(lo4.managerApi.getCurrentConnectId(), this.a)) {
            f(null);
            return;
        }
        String ssoid = bm.a().getSsoid();
        f2b.c("DeviceInfoManager", "getDeviceVersion : mSsoid = " + ssoid);
        SportHealthDataAPI.getInstance().getUserInfo(ssoid).D0(mqh.d()).h0(mqh.d()).subscribe(new a(zv5Var));
    }

    public final void f(DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo) {
        f2b.v("DeviceInfoManager", "[notifyInfoCallBack] --> do nothing ????");
    }
}
