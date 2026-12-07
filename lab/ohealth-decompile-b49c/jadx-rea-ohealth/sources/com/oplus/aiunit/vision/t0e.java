package com.oplus.aiunit.vision;

import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.theme.watch.domain.dto.request.AppImpInfo;
import com.heytap.theme.watch.domain.dto.response.ProductItemListDto;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class t0e extends u51 {
    public k1e l;
    public o0e m;
    public t30 n;

    public t0e(Proto.DeviceInfo deviceInfo) {
        super(deviceInfo);
        this.l = new k1e(this);
    }

    private void K(Proto.WatchFaceMessage watchFaceMessage, boolean z) {
        synchronized (t0e.class) {
            this.l.E(z, watchFaceMessage);
        }
    }

    public final /* synthetic */ void L(int i, String str, String str2, String str3, ProductItemListDto productItemListDto) throws Throwable {
        this.l.r(i, str, str2, str3, productItemListDto);
    }

    public final /* synthetic */ void M(Proto.WatchFaceMessage watchFaceMessage, y0p y0pVar) throws Throwable {
        F(y0pVar);
        K(watchFaceMessage, false);
    }

    public final /* synthetic */ void N(Proto.WatchFaceMessage watchFaceMessage, Throwable th) throws Throwable {
        hnp.g("OwFreeDataManager", "[onError] onError " + th);
        K(watchFaceMessage, false);
    }

    @Override // com.oplus.aiunit.vision.u51
    public f6 a() {
        return new p0e();
    }

    @Override // com.oplus.aiunit.vision.u51
    public x71 b() {
        o0e o0eVar = new o0e(this);
        this.m = o0eVar;
        return o0eVar;
    }

    @Override // com.oplus.aiunit.vision.u51
    public sq9 c() {
        return new y0e(new x0p(this));
    }

    @Override // com.oplus.aiunit.vision.u51
    public boolean p() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.u51
    public void q(Proto.WatchFaceMessage watchFaceMessage) {
        if (this.n == null) {
            this.n = new t30(this.c);
        }
        this.n.f(watchFaceMessage);
    }

    @Override // com.oplus.aiunit.vision.u51
    public void r(Proto.WatchFaceMessage watchFaceMessage) {
        hnp.d("OwFreeDataManager", "[onGetAppChangeEventMsg] --> do nothing");
    }

    @Override // com.oplus.aiunit.vision.u51
    public void s(Proto.WatchFaceMessage watchFaceMessage) {
        Proto.AppChangeEventMessage appChangeEventMsg = watchFaceMessage.getEnhanceBody().getAppChangeEventMsg();
        final int eventType = appChangeEventMsg.getEventType();
        List<Proto.WfEntity> operateWfList = appChangeEventMsg.getOperateWfList();
        if (operateWfList == null || operateWfList.size() == 0) {
            hnp.g("OwFreeDataManager", "[onGetAppChangeEventMsg] operateWfList = null,and return ");
            return;
        }
        hnp.a("OwFreeDataManager", "[onColorConnectEvent] eventType " + eventType);
        rso.a().c(eventType, operateWfList);
        Proto.WfEntity wfEntity = operateWfList.get(0);
        final String wfUnique = wfEntity.getWfUnique();
        final String strB = upl.b(wfEntity.getWfName());
        final String wfVersion = wfEntity.getWfVersion();
        wfEntity.getStyleIndex();
        if (eventType != 2 && eventType != 3) {
            if (eventType == 1) {
                this.l.D(wfUnique);
            }
        } else {
            ArrayList arrayList = new ArrayList();
            AppImpInfo appImpInfo = new AppImpInfo();
            appImpInfo.setPkgName(wfUnique);
            appImpInfo.setVersionCode(Integer.valueOf(wfVersion).intValue());
            arrayList.add(appImpInfo);
            g().h(arrayList).d(new a04() { // from class: com.oplus.aiunit.vision.s0e
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) throws Throwable {
                    this.i.L(eventType, strB, wfUnique, wfVersion, (ProductItemListDto) obj);
                }
            });
        }
    }

    @Override // com.oplus.aiunit.vision.u51
    public void t(Proto.WatchFaceMessage watchFaceMessage) {
        synchronized (t0e.class) {
            try {
                Proto.MessageEnhanceBody enhanceBody = watchFaceMessage.getEnhanceBody();
                if (enhanceBody == null) {
                    hnp.b("OwFreeDataManager", "[onGetBaseEventMsg] --> enhanceBody==null");
                    return;
                }
                Proto.WfBaseEventMessage baseEventMsg = enhanceBody.getBaseEventMsg();
                if (baseEventMsg == null) {
                    hnp.b("OwFreeDataManager", "[onGetBaseEventMsg] --> baseEventMsg==null");
                    return;
                }
                List<Proto.WfEntity> operateWfList = baseEventMsg.getOperateWfList();
                if (operateWfList != null && operateWfList.size() != 0) {
                    int eventType = baseEventMsg.getEventType();
                    if (eventType == 1) {
                        this.m.a(operateWfList);
                    } else if (eventType == 2) {
                        this.m.c(operateWfList);
                    } else if (eventType == 0) {
                        this.m.d(operateWfList);
                    } else if (eventType == 4) {
                        this.m.b(operateWfList);
                    } else if (eventType == 3) {
                        this.m.e(operateWfList);
                    }
                    rso.a().d(eventType, operateWfList);
                    return;
                }
                hnp.b("OwFreeDataManager", "[onGetBaseEventMsg] --> operateWfList is empty");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.u51
    public void u(Proto.WatchFaceMessage watchFaceMessage) {
    }

    @Override // com.oplus.aiunit.vision.u51
    public void v(final Proto.WatchFaceMessage watchFaceMessage) {
        hnp.a("OwFreeDataManager", "[onGetHistoryWfMsg] ActionAnchor = " + watchFaceMessage.getHeader().getActionAnchor());
        g().g(this.c.getModel(), this.c.getSku()).b(new a04() { // from class: com.oplus.aiunit.vision.q0e
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.M(watchFaceMessage, (y0p) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.r0e
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.N(watchFaceMessage, (Throwable) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.u51
    public void w(Proto.WatchFaceMessage watchFaceMessage) {
        hnp.d("OwFreeDataManager", "[onGetResAskRspMsg] --> do nothing");
    }

    @Override // com.oplus.aiunit.vision.u51
    public void x(Proto.WatchFaceMessage watchFaceMessage) {
        this.l.z(watchFaceMessage);
    }

    @Override // com.oplus.aiunit.vision.u51
    public void y(Proto.WatchFaceMessage watchFaceMessage) {
        hnp.a("OwFreeDataManager", "[onGetSyncMsg] message " + watchFaceMessage);
        K(watchFaceMessage, true);
    }

    @Override // com.oplus.aiunit.vision.u51
    public void z(Proto.WatchFaceMessage watchFaceMessage) {
        hnp.d("OwFreeDataManager", "[onGetUniformMsg] --> do nothing");
        int commandId = watchFaceMessage.getHeader().getCommandId();
        if (commandId == 16 || commandId == 17) {
            enp.i().k(commandId, watchFaceMessage);
        }
    }
}
