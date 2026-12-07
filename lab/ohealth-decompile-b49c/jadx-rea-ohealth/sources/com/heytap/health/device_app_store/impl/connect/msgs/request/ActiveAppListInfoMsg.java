package com.heytap.health.device_app_store.impl.connect.msgs.request;

import androidx.annotation.Keep;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$ActiveAppStatusListInfo;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$AppCommandMsg;
import com.oplus.aiunit.vision.ft9;
import com.oplus.aiunit.vision.i7;

@Keep
/* loaded from: classes10.dex */
public class ActiveAppListInfoMsg extends i7<WatchAppProto$ActiveAppStatusListInfo> {
    public ActiveAppListInfoMsg(ft9<WatchAppProto$ActiveAppStatusListInfo> ft9Var) {
        super(8, ft9Var);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.oplus.aiunit.vision.i7
    public WatchAppProto$ActiveAppStatusListInfo getWatchAppProtoType(WatchAppProto$AppCommandMsg watchAppProto$AppCommandMsg) {
        return watchAppProto$AppCommandMsg.getBody().getActiveAppListInfo();
    }
}
