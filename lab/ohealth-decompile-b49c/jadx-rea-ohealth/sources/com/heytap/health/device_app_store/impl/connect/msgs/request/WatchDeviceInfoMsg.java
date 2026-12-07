package com.heytap.health.device_app_store.impl.connect.msgs.request;

import androidx.annotation.Keep;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$AppCommandMsg;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$WatchDeviceInfo;
import com.oplus.aiunit.vision.ft9;
import com.oplus.aiunit.vision.i7;

@Keep
/* loaded from: classes10.dex */
public class WatchDeviceInfoMsg extends i7<WatchAppProto$WatchDeviceInfo> {
    public WatchDeviceInfoMsg(ft9<WatchAppProto$WatchDeviceInfo> ft9Var) {
        super(1, ft9Var);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.oplus.aiunit.vision.i7
    public WatchAppProto$WatchDeviceInfo getWatchAppProtoType(WatchAppProto$AppCommandMsg watchAppProto$AppCommandMsg) {
        return watchAppProto$AppCommandMsg.getBody().getWatchDeviceInfo();
    }
}
