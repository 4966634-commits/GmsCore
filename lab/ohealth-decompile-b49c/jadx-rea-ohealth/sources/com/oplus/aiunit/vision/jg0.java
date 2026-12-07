package com.oplus.aiunit.vision;

import com.heytap.health.watch.watchapp.proto.WatchAppProto$AppChangeEvent;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$AppCommandMsg;

/* loaded from: classes10.dex */
public class jg0 extends e7<WatchAppProto$AppChangeEvent> {
    public jg0(dt9<WatchAppProto$AppChangeEvent> dt9Var) {
        super(6, dt9Var);
    }

    @Override // com.oplus.aiunit.vision.e7
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public WatchAppProto$AppChangeEvent getWatchAppProtoType(WatchAppProto$AppCommandMsg watchAppProto$AppCommandMsg) {
        return watchAppProto$AppCommandMsg.getBody().getAppChangeEvent();
    }
}
