package com.oplus.aiunit.vision;

import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch0.watchface.business.main.bean.WatchIdInfo;
import com.heytap.health.watch0.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch0.watchface.datamanager.common.ConfigHolder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class t51 {
    public Proto.DeviceInfo c;
    public volatile List<BaseWatchFaceBean> a = Collections.synchronizedList(new ArrayList());
    public final ConfigHolder b = new ConfigHolder(this);
    public final vfl e = new vfl(this);
    public final w0p d = new w0p(this);
    public final tzg f = new tzg(this);
    public final w71 g = a();

    public t51(Proto.DeviceInfo deviceInfo) {
        this.c = deviceInfo;
    }

    public abstract w71 a();

    public void b(Proto.WatchFaceMessage watchFaceMessage) {
        int commandId = watchFaceMessage.getHeader().getCommandId();
        if (commandId == 3) {
            o(watchFaceMessage);
            return;
        }
        if (commandId == 4) {
            n(watchFaceMessage);
            return;
        }
        if (commandId == 5) {
            l(watchFaceMessage);
        } else if (commandId != 8) {
            p(watchFaceMessage);
        } else {
            m(watchFaceMessage);
        }
    }

    public ConfigHolder c() {
        return this.b;
    }

    public Proto.DeviceInfo d() {
        return this.c;
    }

    public String e() {
        String deviceMac;
        Proto.DeviceInfo deviceInfo = this.c;
        if (deviceInfo != null && (deviceMac = deviceInfo.getDeviceMac()) != null) {
            return deviceMac.toUpperCase();
        }
        hnp.b("BaseDataManager", "[getDeviceMac] --> deviceMac is null");
        return "";
    }

    public w71 f() {
        return this.g;
    }

    public synchronized List<BaseWatchFaceBean> g() {
        return this.a;
    }

    public tzg h() {
        return this.f;
    }

    public vfl i() {
        return this.e;
    }

    public w0p j() {
        return this.d;
    }

    public WatchIdInfo k() {
        return this.d.h();
    }

    public abstract void l(Proto.WatchFaceMessage watchFaceMessage);

    public abstract void m(Proto.WatchFaceMessage watchFaceMessage);

    public abstract void n(Proto.WatchFaceMessage watchFaceMessage);

    public abstract void o(Proto.WatchFaceMessage watchFaceMessage);

    public abstract void p(Proto.WatchFaceMessage watchFaceMessage);

    public void q(Proto.DeviceInfo deviceInfo) {
        this.c = deviceInfo;
    }
}
