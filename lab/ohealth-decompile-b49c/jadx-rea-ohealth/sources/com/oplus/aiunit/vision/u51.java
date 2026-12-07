package com.oplus.aiunit.vision;

import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch.watchface.datamanager.common.ConfigHolder;
import com.heytap.health.watch.watchface.proto.Proto;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes2.dex */
public abstract class u51 {
    public Proto.DeviceInfo c;
    public final ufl d;
    public y0p e;
    public volatile List<BaseWatchFaceBean> a = new CopyOnWriteArrayList();
    public boolean k = false;
    public final ConfigHolder b = new ConfigHolder(this);
    public final uzg g = new uzg(this);
    public final x71 h = b();
    public final f6 i = a();
    public final sq9 j = c();
    public String f = bra.e();

    public u51(Proto.DeviceInfo deviceInfo) {
        this.c = deviceInfo;
        this.d = new ufl(this.c);
    }

    public void A(Proto.WatchFaceMessage watchFaceMessage) {
    }

    public void B(Proto.WatchFaceMessage watchFaceMessage) {
    }

    public void C() {
    }

    public void D(String str) {
        this.f = str;
    }

    public void E(boolean z) {
        this.k = z;
    }

    public void F(y0p y0pVar) {
        this.e = y0pVar;
    }

    public void G(Proto.DeviceInfo deviceInfo) {
        this.c = deviceInfo;
    }

    public abstract f6 a();

    public abstract x71 b();

    public abstract sq9 c();

    public void d(Proto.WatchFaceMessage watchFaceMessage) {
        int commandId = watchFaceMessage.getHeader().getCommandId();
        if (commandId == 3) {
            y(watchFaceMessage);
            return;
        }
        if (commandId == 4) {
            t(watchFaceMessage);
            return;
        }
        if (commandId == 5) {
            q(watchFaceMessage);
            return;
        }
        if (commandId == 8) {
            r(watchFaceMessage);
            return;
        }
        if (commandId == 24) {
            u(watchFaceMessage);
            return;
        }
        if (commandId == 28) {
            B(watchFaceMessage);
            return;
        }
        if (commandId == 29) {
            A(watchFaceMessage);
            return;
        }
        switch (commandId) {
            case 18:
                w(watchFaceMessage);
                break;
            case 19:
                x(watchFaceMessage);
                break;
            case 20:
                hnp.g("BaseDataManager", "[execute] --> CREATION_SYNC_STYLE_BACK_VALUE NOT IN USE");
                break;
            case 21:
                v(watchFaceMessage);
                break;
            case 22:
                s(watchFaceMessage);
                break;
            default:
                z(watchFaceMessage);
                break;
        }
    }

    public ConfigHolder e() {
        return this.b;
    }

    public f6 f() {
        return this.i;
    }

    public sq9 g() {
        return this.j;
    }

    public Proto.DeviceInfo h() {
        return this.c;
    }

    public String i() {
        String deviceMac;
        Proto.DeviceInfo deviceInfo = this.c;
        if (deviceInfo != null && (deviceMac = deviceInfo.getDeviceMac()) != null) {
            return deviceMac.toUpperCase();
        }
        hnp.b("BaseDataManager", "[getDeviceMac] --> deviceMac is null");
        return "";
    }

    public x71 j() {
        return this.h;
    }

    public synchronized List<BaseWatchFaceBean> k() {
        return this.a;
    }

    public String l() {
        return this.f;
    }

    public uzg m() {
        return this.g;
    }

    public ufl n() {
        return this.d;
    }

    public y0p o() {
        return this.e;
    }

    public abstract boolean p();

    public abstract void q(Proto.WatchFaceMessage watchFaceMessage);

    public abstract void r(Proto.WatchFaceMessage watchFaceMessage);

    public abstract void s(Proto.WatchFaceMessage watchFaceMessage);

    public abstract void t(Proto.WatchFaceMessage watchFaceMessage);

    public abstract void u(Proto.WatchFaceMessage watchFaceMessage);

    public abstract void v(Proto.WatchFaceMessage watchFaceMessage);

    public abstract void w(Proto.WatchFaceMessage watchFaceMessage);

    public abstract void x(Proto.WatchFaceMessage watchFaceMessage);

    public abstract void y(Proto.WatchFaceMessage watchFaceMessage);

    public abstract void z(Proto.WatchFaceMessage watchFaceMessage);
}
