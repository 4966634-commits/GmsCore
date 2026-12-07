package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch0.watchface.business.main.bean.ResourceRequestBean;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class und extends t51 {
    public x30 h;
    public snd i;

    public und(Proto.DeviceInfo deviceInfo) {
        super(deviceInfo);
    }

    @Override // com.oplus.aiunit.vision.t51
    public w71 a() {
        snd sndVar = new snd(this.c, this.a, this.e, this.f);
        this.i = sndVar;
        return sndVar;
    }

    @Override // com.oplus.aiunit.vision.t51
    public void l(Proto.WatchFaceMessage watchFaceMessage) {
        hnp.b("OppoDataManager", "[onGetAlbumEventMsg] --> " + watchFaceMessage.getHeader().getActionAnchor());
    }

    @Override // com.oplus.aiunit.vision.t51
    public void m(Proto.WatchFaceMessage watchFaceMessage) {
        Proto.WatchFaceChangedEvent watchFaceChangedEvent = watchFaceMessage.getBody().getWatchFaceChangedEvent();
        String packageName = watchFaceChangedEvent.getWatchFaceVersion().getPackageName();
        int eventType = watchFaceChangedEvent.getEventType();
        hnp.a("OppoDataManager", "[onColorConnectEvent] eventType " + eventType + " packageName " + packageName);
        if (eventType == 1) {
            this.f.H(packageName);
        }
        ocd.d0(Boolean.TRUE).s(50L, TimeUnit.MILLISECONDS).d(new a04() { // from class: com.oplus.aiunit.vision.tnd
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.t((Boolean) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.t51
    public void n(Proto.WatchFaceMessage watchFaceMessage) {
        this.i.q(watchFaceMessage);
    }

    @Override // com.oplus.aiunit.vision.t51
    public void o(Proto.WatchFaceMessage watchFaceMessage) {
        if (this.h == null) {
            this.h = new x30(this.c);
        }
        this.h.g(watchFaceMessage);
        if (watchFaceMessage.getHeader().getProtocolVersion() == 0) {
            u(watchFaceMessage);
        } else {
            v(watchFaceMessage);
        }
    }

    @Override // com.oplus.aiunit.vision.t51
    public void p(Proto.WatchFaceMessage watchFaceMessage) {
    }

    public List<ResourceRequestBean> s() {
        return this.f.u();
    }

    public final /* synthetic */ void t(Boolean bool) throws Throwable {
        j8m.c().h(this.c.getDeviceMac());
    }

    @SuppressLint({"CheckResult"})
    public final void u(Proto.WatchFaceMessage watchFaceMessage) {
        Proto.WatchFacesStatusSync statusSync = watchFaceMessage.getBody().getStatusSync();
        String albumKey = statusSync.getAlbumKey();
        String outfitsKey = statusSync.getOutfitsKey();
        this.b.setMaxCount(statusSync.getMaxCount());
        this.b.setAlbumWfUnique(albumKey);
        this.b.setOutfitWfUnique(outfitsKey);
        this.f.G(watchFaceMessage);
    }

    public final void v(Proto.WatchFaceMessage watchFaceMessage) {
        hnp.b("OppoDataManager", "[onGetSyncMsgV1] --> oppo v1 is wait ");
    }
}
