package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.heytap.health.base.track.quality.QualityTrack;
import com.heytap.health.base.track.quality.Scenes;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$WatchDeviceInfo;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$WatchScreenType;
import com.oplus.aiunit.vision.up4;
import com.oplus.wearable.linkservice.sdk.Node;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class sj0 extends oj0 {
    public String b;
    public String c;
    public String d;
    public String e;
    public up4.a f;
    public boolean g;

    public class a implements up4.a {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.up4.a
        public void onPeerConnected(Node node) {
            cro.a("AppStoreCenterPresenter", "[onConnect] node " + node);
            if (TextUtils.equals(node.getNodeId(), sj0.this.b) && sj0.this.g) {
                sj0.this.y();
                sj0.this.g = false;
            }
        }

        @Override // com.oplus.aiunit.vision.up4.a
        public void onPeerDisconnected(Node node) {
            sj0.this.g = true;
            cro.a("AppStoreCenterPresenter", "[onDisconnect] node " + node);
        }
    }

    public class b implements xt9<WatchAppProto$WatchDeviceInfo> {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.xt9
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(WatchAppProto$WatchDeviceInfo watchAppProto$WatchDeviceInfo) {
            jk3 jk3VarD = ur5.d(lo4.managerApi.getCurrActiveMac());
            if (!((Boolean) jk3VarD.a(new tj0())).booleanValue()) {
                QualityTrack.a.f(Scenes.WATCH_APP_SHOW, "老版本加载页面成功");
                sj0.this.v(fj0.b);
                return;
            }
            if (((Boolean) jk3VarD.a(new uj0())).booleanValue()) {
                sj0.this.v(fj0.c);
            } else {
                if (watchAppProto$WatchDeviceInfo != null) {
                    sj0.this.x(watchAppProto$WatchDeviceInfo);
                }
                sj0 sj0Var = sj0.this;
                sj0Var.v(fj0.a(sj0Var.t(watchAppProto$WatchDeviceInfo, jk3VarD)));
            }
            sj0.this.u();
        }

        @Override // com.oplus.aiunit.vision.xt9
        public void onError(Throwable th) {
            QualityTrack.a.d(Scenes.WATCH_APP_SHOW, "同步失败" + th);
            sj0.this.w(th);
        }
    }

    public class c implements xt9<Boolean> {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.xt9
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Boolean bool) {
            QualityTrack.a.f(Scenes.WATCH_APP_SHOW, "加载新版本页面成功");
        }

        @Override // com.oplus.aiunit.vision.xt9
        public void onError(Throwable th) {
            QualityTrack.a.d(Scenes.WATCH_APP_SHOW, "加载新页面失败:" + th.getMessage());
            sj0.this.w(th);
        }
    }

    @Override // com.oplus.aiunit.vision.qf1
    public void e(Intent intent) {
        this.b = oea.h(intent, "OPERATE_MAC_ADDRESS");
        this.c = oea.h(intent, "OPERATE_BLE_MAC_ADDRESS");
        q(intent);
    }

    @Override // com.oplus.aiunit.vision.qf1
    public void f(Bundle bundle) {
        pj0 pj0VarD = d();
        if (pj0VarD != null) {
            pj0VarD.l();
        }
        if (y()) {
            p();
        }
    }

    public final void p() {
        if (this.f == null) {
            a aVar = new a();
            this.f = aVar;
            lo4.devicePrimary.nodeApi.h(aVar);
        }
    }

    public final void q(Intent intent) {
        this.d = oea.h(intent, "website");
        this.e = oea.h(intent, "currentMac");
        if (TextUtils.isEmpty(this.d)) {
            return;
        }
        if (TextUtils.isEmpty(this.e)) {
            cro.g("AppStoreCenterPresenter", "OperationMac is null,and jump failed.");
            Context contextC = c();
            if (contextC != null) {
                ((Activity) contextC).finish();
            }
        }
        String str = this.e;
        this.c = str;
        this.b = str;
    }

    public final void r() {
        gk0.d().m(new b());
    }

    public void s() {
        Context contextC = c();
        if (contextC != null) {
            aj0.n().F((Activity) contextC);
        }
        up4.a aVar = this.f;
        if (aVar != null) {
            lo4.devicePrimary.nodeApi.e(aVar);
        }
        gk0.d().n();
    }

    public final boolean t(WatchAppProto$WatchDeviceInfo watchAppProto$WatchDeviceInfo, jk3 jk3Var) {
        if (((Boolean) jk3Var.a(new Function1() { // from class: com.oplus.aiunit.vision.rj0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((uv5) obj).M7());
            }
        })).booleanValue()) {
            return true;
        }
        return watchAppProto$WatchDeviceInfo != null && watchAppProto$WatchDeviceInfo.getScreenType() == WatchAppProto$WatchScreenType.CIRCLE;
    }

    public final void u() {
        gk0.d().l(new c());
    }

    public final void v(String str) {
        pj0 pj0Var = (pj0) this.a.get();
        if (pj0Var != null) {
            pj0Var.h();
            pj0Var.W8(str);
        }
    }

    public final void w(Throwable th) {
        cro.h("AppStoreCenterPresenter", "[onSyncFailed] onError ", th);
        pj0 pj0Var = (pj0) this.a.get();
        if (pj0Var != null) {
            pj0Var.S0();
        }
    }

    public final void x(WatchAppProto$WatchDeviceInfo watchAppProto$WatchDeviceInfo) {
        int number = watchAppProto$WatchDeviceInfo.getScreenType().getNumber();
        pj0 pj0Var = (pj0) this.a.get();
        if (pj0Var != null) {
            pj0Var.u7(number);
        }
    }

    public final boolean y() {
        String str;
        ip4 ip4Var = lo4.managerApi;
        String currentConnectId = ip4Var.getCurrentConnectId();
        StringBuilder sb = new StringBuilder();
        sb.append("[initData] current connect device ready=");
        sb.append(!TextUtils.isEmpty(currentConnectId));
        cro.a("AppStoreCenterPresenter", sb.toString());
        if (!wrc.e()) {
            cro.g("AppStoreCenterPresenter", "[initData] --> loadResources failed, network not enable");
            pj0 pj0Var = (pj0) this.a.get();
            if (pj0Var != null) {
                pj0Var.e0();
            }
            return false;
        }
        if (((Boolean) ur5.b(ip4Var.h()).a(new Function1() { // from class: com.oplus.aiunit.vision.qj0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((uv5) obj).L8());
            }
        })).booleanValue() && (str = this.c) != null && ip4Var.isConnected(str) && ip4Var.isStubModule()) {
            pj0 pj0Var2 = (pj0) this.a.get();
            if (pj0Var2 != null) {
                pj0Var2.c();
            }
            cro.b("AppStoreCenterPresenter", "[initData]  current operate watch  is in stub module");
            return false;
        }
        String str2 = this.b;
        if (str2 == null || ip4Var.isConnected(str2)) {
            if (ej0.a(this.b).g5()) {
                v(fj0.b);
                QualityTrack.a.c(Scenes.WATCH_APP_SHOW, "用户进入老版本表盘商店");
            } else {
                r();
                QualityTrack.a.c(Scenes.WATCH_APP_SHOW, "用户进入新版本表盘商店");
            }
            return true;
        }
        cro.b("AppStoreCenterPresenter", "[initData]  current operate watch  is not connected");
        pj0 pj0Var3 = (pj0) this.a.get();
        if (pj0Var3 != null) {
            pj0Var3.M3();
        }
        this.g = true;
        p();
        return false;
    }
}
