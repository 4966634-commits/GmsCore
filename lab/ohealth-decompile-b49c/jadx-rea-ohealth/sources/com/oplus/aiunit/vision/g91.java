package com.oplus.aiunit.vision;

import com.heytap.health.watch.watchface.proto.Proto;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class g91 extends u51 {
    public m91 l;
    public qc1 m;

    public g91(Proto.DeviceInfo deviceInfo) {
        super(deviceInfo);
        this.l = I(this);
        this.m = (qc1) this.h;
    }

    public void H(Proto.WatchFaceMessage watchFaceMessage, boolean z) {
        synchronized (g91.class) {
            this.l.D(z, watchFaceMessage);
        }
    }

    public abstract m91 I(u51 u51Var);

    @Override // com.oplus.aiunit.vision.u51
    public x71 b() {
        return new ic8(this);
    }

    @Override // com.oplus.aiunit.vision.u51
    public void q(Proto.WatchFaceMessage watchFaceMessage) {
    }

    @Override // com.oplus.aiunit.vision.u51
    public void r(Proto.WatchFaceMessage watchFaceMessage) {
        hnp.d("BaseGenV2DataManager", "[onGetAppChangeEventMsg] --> do nothing");
    }

    @Override // com.oplus.aiunit.vision.u51
    public void s(Proto.WatchFaceMessage watchFaceMessage) {
        Proto.AppChangeEventMessage appChangeEventMsg = watchFaceMessage.getEnhanceBody().getAppChangeEventMsg();
        int eventType = appChangeEventMsg.getEventType();
        List<Proto.WfEntity> operateWfList = appChangeEventMsg.getOperateWfList();
        if (operateWfList == null || operateWfList.size() == 0) {
            hnp.g("BaseGenV2DataManager", "[onGetAppChangeEventMsg] operateWfList = null,and return ");
            return;
        }
        rso.a().c(eventType, operateWfList);
        Proto.WfEntity wfEntity = operateWfList.get(0);
        String wfUnique = wfEntity.getWfUnique();
        String wfVersion = wfEntity.getWfVersion();
        int styleIndex = wfEntity.getStyleIndex();
        String wfPkgName = wfEntity.getWfPkgName();
        hnp.a("BaseGenV2DataManager", "[onGetAppChangeEventV2Msg] eventType " + eventType + ",wfUnique " + wfUnique + ",wfVersion " + wfVersion + ",styleIndex " + styleIndex);
        this.l.w(eventType, wfUnique, wfPkgName, wfVersion);
    }

    @Override // com.oplus.aiunit.vision.u51
    public void t(Proto.WatchFaceMessage watchFaceMessage) {
        synchronized (g91.class) {
            try {
                Proto.MessageEnhanceBody enhanceBody = watchFaceMessage.getEnhanceBody();
                if (enhanceBody == null) {
                    hnp.b("BaseGenV2DataManager", "[onGetBaseEventMsg] --> enhanceBody==null");
                    return;
                }
                Proto.WfBaseEventMessage baseEventMsg = enhanceBody.getBaseEventMsg();
                if (baseEventMsg == null) {
                    hnp.b("BaseGenV2DataManager", "[onGetBaseEventMsg] --> baseEventMsg==null");
                    return;
                }
                List<Proto.WfEntity> operateWfList = baseEventMsg.getOperateWfList();
                if (bwa.a(operateWfList)) {
                    hnp.b("BaseGenV2DataManager", "[onGetBaseEventMsg] --> operateWfList is empty");
                    return;
                }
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
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.u51
    public void v(Proto.WatchFaceMessage watchFaceMessage) {
        hnp.a("BaseGenV2DataManager", "[onGetHistoryWfMsg] ActionAnchor = " + watchFaceMessage.getHeader().getActionAnchor());
        H(watchFaceMessage, false);
    }

    @Override // com.oplus.aiunit.vision.u51
    public void w(Proto.WatchFaceMessage watchFaceMessage) {
        hnp.d("BaseGenV2DataManager", "[onGetResAskRspMsg] --> do nothing");
    }

    @Override // com.oplus.aiunit.vision.u51
    public void x(Proto.WatchFaceMessage watchFaceMessage) {
        this.l.y(watchFaceMessage);
    }

    @Override // com.oplus.aiunit.vision.u51
    public void y(Proto.WatchFaceMessage watchFaceMessage) {
        hnp.a("BaseGenV2DataManager", "[onGetSyncMsg] message " + watchFaceMessage);
        E(false);
        H(watchFaceMessage, true);
    }

    @Override // com.oplus.aiunit.vision.u51
    public void z(Proto.WatchFaceMessage watchFaceMessage) {
        hnp.d("BaseGenV2DataManager", "[onGetUniformMsg] --> do nothing");
        int commandId = watchFaceMessage.getHeader().getCommandId();
        if (commandId == 16 || commandId == 17) {
            enp.i().k(commandId, watchFaceMessage);
        }
    }
}
