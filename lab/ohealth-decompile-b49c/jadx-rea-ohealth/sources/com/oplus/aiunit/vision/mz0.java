package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.heytap.health.base.base.BaseApplication;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.protocol.dm.DMProto$ControlCenterData;
import com.heytap.health.protocol.dm.DMProto$DeviceAppData;
import com.heytap.health.watchpair.controller.BTDevice;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.List;

/* loaded from: classes2.dex */
public class mz0 {
    public Context a;
    public wr5 b;

    public static class a {
        public static final mz0 a = new mz0();
    }

    public static mz0 h() {
        return a.a;
    }

    public static void s(Context context, String str) {
        Intent intent = new Intent("com.op.smartwear.native.unbind.UNBIND_DEVICE");
        intent.putExtra("msg_bt_address", str);
        LocalBroadcastManager.getInstance(context).sendBroadcast(intent);
    }

    public boolean A(DMProto$DeviceAppData dMProto$DeviceAppData) {
        if (dMProto$DeviceAppData == null) {
            gp4.e("BTSDKInitializer", "AppsList is null");
            return false;
        }
        return this.b.b(d5c.r0(dMProto$DeviceAppData));
    }

    public void B(int i, zfd zfdVar) {
        sz5.h().l(i, zfdVar);
    }

    public void a(ykd ykdVar) {
        this.b.e(ykdVar);
    }

    public void b(t1 t1Var) {
        this.b.d(t1Var);
    }

    public void c(f22 f22Var) {
        this.b.f(f22Var);
    }

    public List<BTDevice> d() {
        return this.b.a();
    }

    public List<String> e() {
        return this.b.c();
    }

    public boolean f() {
        return this.b.b(d5c.s());
    }

    public boolean g() {
        return this.b.b(d5c.j0());
    }

    public boolean i() {
        return this.b.b(d5c.S());
    }

    public String j(String str) {
        return this.b.i(str);
    }

    public void k(@NonNull Context context) {
        gp4.e("BTSDKInitializer", "initialize enter");
        if (context == null) {
            throw new RuntimeException("context == null");
        }
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.b.init(applicationContext);
    }

    public void l(int i, zfd zfdVar) {
        sz5.h().g(i, zfdVar);
    }

    public void m(f22 f22Var) {
        this.b.g(f22Var);
    }

    public void n(ykd ykdVar) {
        this.b.j(ykdVar);
    }

    public boolean o() {
        return this.b.b(p1f.b(0));
    }

    public boolean p(String str, int i, int i2, int i3, int i4, long j, int i5) {
        gp4.a("BTSDKInitializer", "Send body property to device:" + str + Consistents.CONTACT_DOS + i + Consistents.CONTACT_DOS + i2 + Consistents.CONTACT_DOS + i3 + Consistents.CONTACT_DOS + i4 + Consistents.CONTACT_DOS + i5);
        return this.b.b(d5c.k(str, i, i2, i3, i4, j, i5));
    }

    public boolean q(MessageEvent messageEvent) {
        return this.b.b(messageEvent);
    }

    public boolean r(int i) {
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        return this.b.b(d5c.n(i, userDeviceInfoH != null ? z36.a(userDeviceInfoH.getModel()).D2() : false));
    }

    public boolean t(int i) {
        return this.b.b(d5c.y(i));
    }

    public boolean u(int i) {
        f2b.o("BTSDKInitializer", "sendHealthGoalMessage");
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        boolean zD2 = userDeviceInfoH != null ? z36.a(userDeviceInfoH.getModel()).D2() : false;
        MessageEvent messageEventF0 = d5c.f0(i, zD2);
        f2b.c("BTSDKInitializer", "sendHealthGoalMessage isMcuSettingsDevice:" + zD2 + ",step:" + i + ",message:" + messageEventF0);
        return this.b.b(messageEventF0);
    }

    public boolean v(boolean z) {
        return this.b.b(d5c.J(z));
    }

    public boolean w() {
        return this.b.b(d5c.U());
    }

    public void x(String str, String str2, String str3) {
        this.b.h(str, str2, str3);
    }

    public boolean y(DMProto$ControlCenterData dMProto$ControlCenterData) {
        if (dMProto$ControlCenterData == null) {
            gp4.e("BTSDKInitializer", "ControlCenterData is null");
            return false;
        }
        return this.b.b(d5c.p0(dMProto$ControlCenterData));
    }

    public boolean z(boolean z) {
        return this.b.b(d5c.k0(z));
    }

    public mz0() {
        yr5 yr5VarM = yr5.m();
        if (i1f.c()) {
            this.b = new as5(yr5VarM);
        } else {
            this.b = yr5VarM;
        }
        k(BaseApplication.a());
    }
}
