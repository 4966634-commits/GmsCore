package com.heytap.health.device_app_store.impl.connect.msgs.request;

import androidx.annotation.Keep;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$AppCommandMsg;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$UpdateAppInfo;
import com.oplus.aiunit.vision.ft9;
import com.oplus.aiunit.vision.i7;

@Keep
/* loaded from: classes10.dex */
public class UpdateAppInfoMsg extends i7<WatchAppProto$UpdateAppInfo> {
    public UpdateAppInfoMsg(ft9<WatchAppProto$UpdateAppInfo> ft9Var) {
        super(4, ft9Var);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.oplus.aiunit.vision.i7
    public WatchAppProto$UpdateAppInfo getWatchAppProtoType(WatchAppProto$AppCommandMsg watchAppProto$AppCommandMsg) {
        return watchAppProto$AppCommandMsg.getBody().getUpdateAppInfo();
    }
}
