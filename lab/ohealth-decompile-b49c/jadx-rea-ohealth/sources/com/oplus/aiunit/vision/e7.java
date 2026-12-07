package com.oplus.aiunit.vision;

import com.heytap.health.watch.watchapp.proto.WatchAppProto$AppCommandMsg;

/* loaded from: classes10.dex */
public abstract class e7<T> extends z6 {
    public dt9<T> a;

    public e7(int i, dt9<T> dt9Var) {
        this(1, i, dt9Var);
    }

    public static String b(int i, int i2) {
        return i + "_" + i2;
    }

    public String a() {
        return b(getProtocolVersion(), getCommandId());
    }

    public abstract T getWatchAppProtoType(WatchAppProto$AppCommandMsg watchAppProto$AppCommandMsg);

    @Override // com.oplus.aiunit.vision.z6
    public void onMsgDispatch(WatchAppProto$AppCommandMsg watchAppProto$AppCommandMsg) {
        T watchAppProtoType = getWatchAppProtoType(watchAppProto$AppCommandMsg);
        dt9<T> dt9Var = this.a;
        if (dt9Var != null) {
            dt9Var.a(watchAppProtoType);
        }
    }

    public e7(int i, int i2, dt9<T> dt9Var) {
        super(i, i2);
        this.a = dt9Var;
    }
}
