package com.oplus.aiunit.vision;

import com.heytap.health.watch.watchface.proto.Proto;
import java.util.List;

/* loaded from: classes2.dex */
public class bbd extends t0e {
    public bbd(Proto.DeviceInfo deviceInfo) {
        super(deviceInfo);
        this.l = new pbd(this);
    }

    @Override // com.oplus.aiunit.vision.t0e, com.oplus.aiunit.vision.u51
    public f6 a() {
        return new abd();
    }

    @Override // com.oplus.aiunit.vision.t0e, com.oplus.aiunit.vision.u51
    public sq9 c() {
        boolean zC = nl0.c();
        hnp.a("OwFreeDataManager", "[createVariableDataRepository] isHealthCloudVersion " + zC);
        x0p x0pVar = new x0p(this);
        return zC ? new zad(x0pVar) : new gbd(x0pVar);
    }

    @Override // com.oplus.aiunit.vision.t0e, com.oplus.aiunit.vision.u51
    public boolean p() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.t0e, com.oplus.aiunit.vision.u51
    public void s(Proto.WatchFaceMessage watchFaceMessage) {
        Proto.AppChangeEventMessage appChangeEventMsg = watchFaceMessage.getEnhanceBody().getAppChangeEventMsg();
        int eventType = appChangeEventMsg.getEventType();
        List<Proto.WfEntity> operateWfList = appChangeEventMsg.getOperateWfList();
        if (operateWfList == null || operateWfList.size() == 0) {
            hnp.g("OwFreeDataManager", "[onGetAppChangeEventMsg] operateWfList = null,and return ");
            return;
        }
        rso.a().c(eventType, operateWfList);
        Proto.WfEntity wfEntity = operateWfList.get(0);
        String wfUnique = wfEntity.getWfUnique();
        String wfVersion = wfEntity.getWfVersion();
        hnp.a("OwFreeDataManager", "[onGetAppChangeEventV2Msg] eventType " + eventType + ",wfUnique " + wfUnique + ",wfVersion " + wfVersion + ",styleIndex " + wfEntity.getStyleIndex());
        this.l.y(eventType, wfUnique, wfVersion);
    }

    @Override // com.oplus.aiunit.vision.t0e, com.oplus.aiunit.vision.u51
    public void x(Proto.WatchFaceMessage watchFaceMessage) {
    }

    @Override // com.oplus.aiunit.vision.t0e, com.oplus.aiunit.vision.u51
    public void y(Proto.WatchFaceMessage watchFaceMessage) {
        super.y(watchFaceMessage);
        this.b.setNewCreationInteractive(true);
        hnp.a("OwFreeDataManager", "[onGetSyncMsg] message " + watchFaceMessage);
    }
}
