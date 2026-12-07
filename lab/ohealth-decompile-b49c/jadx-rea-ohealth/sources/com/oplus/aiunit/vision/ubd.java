package com.oplus.aiunit.vision;

import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch.watchface.datamanager.common.ConfigHolder;
import com.heytap.health.watch.watchface.proto.Proto;
import java.util.List;

/* loaded from: classes2.dex */
public class ubd extends z91 {
    public ubd(u51 u51Var) {
        super(u51Var);
    }

    @Override // com.oplus.aiunit.vision.m91
    public void D(boolean z, Proto.WatchFaceMessage watchFaceMessage) {
        hnp.a("Ob3SyncEventHelper", "wfEntityToWfBean $isNormalWfMsg");
        List<Proto.WfEntity> listF = f(watchFaceMessage);
        Proto.SyncEventMessage syncEventMsg = watchFaceMessage.getEnhanceBody().getSyncEventMsg();
        Y(syncEventMsg, this.d);
        this.d.setMaxCount(syncEventMsg.getMaxCount());
        z(z, listF);
        A(this.c);
    }

    @Override // com.oplus.aiunit.vision.z91
    public ocd<?> W(List<BaseWatchFaceBean> list) {
        return ocd.d0(Boolean.TRUE);
    }

    public void Y(Proto.SyncEventMessage syncEventMessage, ConfigHolder configHolder) {
        configHolder.setAlbumWfUnique(syncEventMessage.getAlbumWfUnique());
        configHolder.setAlbumWfVersion(syncEventMessage.getAlbumWfVersion());
    }
}
