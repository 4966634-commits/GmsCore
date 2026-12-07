package com.oplus.aiunit.vision;

import com.heytap.health.watch.watchface.proto.Proto;

/* loaded from: classes2.dex */
public abstract class n91 extends g91 {
    public n91(Proto.DeviceInfo deviceInfo) {
        super(deviceInfo);
    }

    @Override // com.oplus.aiunit.vision.g91, com.oplus.aiunit.vision.u51
    public void v(Proto.WatchFaceMessage watchFaceMessage) {
        hnp.a("BaseGenV3DataManager", "[onGetHistoryWfMsg] message " + watchFaceMessage);
        if (watchFaceMessage.getHeader().getProtocolVersion() == 2) {
            H(watchFaceMessage, false);
        } else {
            hnp.b("BaseGenV3DataManager", "[onGetHistoryWfMsg] BaseGenV3DataManager is not support low version device! ");
        }
    }

    @Override // com.oplus.aiunit.vision.g91, com.oplus.aiunit.vision.u51
    public void y(Proto.WatchFaceMessage watchFaceMessage) {
        hnp.a("BaseGenV3DataManager", "[onGetSyncMsg] message " + watchFaceMessage);
        if (watchFaceMessage.getHeader().getProtocolVersion() != 2) {
            hnp.b("BaseGenV3DataManager", "[onGetSyncMsg] BaseGenV3DataManager is not support low version device! ");
        } else {
            this.b.setNewCreationInteractive(true);
            H(watchFaceMessage, true);
        }
    }
}
