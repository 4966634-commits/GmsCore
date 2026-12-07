package com.oplus.aiunit.vision;

import com.heytap.health.watch.watchapp.proto.WatchAppProto$ActiveAppStatusInfo;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$AppCommandMsg;

/* loaded from: classes10.dex */
public class ci0 extends e7<WatchAppProto$ActiveAppStatusInfo> {
    public ci0(dt9<WatchAppProto$ActiveAppStatusInfo> dt9Var) {
        super(5, dt9Var);
    }

    @Override // com.oplus.aiunit.vision.e7
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public WatchAppProto$ActiveAppStatusInfo getWatchAppProtoType(WatchAppProto$AppCommandMsg watchAppProto$AppCommandMsg) {
        return watchAppProto$AppCommandMsg.getBody().getAppInstallStatusInfo();
    }
}
