package com.oplus.aiunit.vision;

import com.heytap.health.watch.watchapp.proto.WatchAppProto$AppCommandMsg;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$MsgBody;

/* loaded from: classes10.dex */
public abstract class i7<T> extends z6 {
    protected ft9<T> mResponse;

    public i7(int i, ft9<T> ft9Var) {
        this(1, i, ft9Var);
    }

    public WatchAppProto$MsgBody getMsgRequestBody() {
        return null;
    }

    public ft9<T> getResponse() {
        return this.mResponse;
    }

    public abstract T getWatchAppProtoType(WatchAppProto$AppCommandMsg watchAppProto$AppCommandMsg);

    public boolean isHasNext() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.z6
    public void onMsgDispatch(WatchAppProto$AppCommandMsg watchAppProto$AppCommandMsg) {
        T watchAppProtoType = getWatchAppProtoType(watchAppProto$AppCommandMsg);
        ft9<T> ft9Var = this.mResponse;
        if (ft9Var != null) {
            ft9Var.onSuccess(watchAppProtoType);
        }
    }

    public void setResponse(ft9<T> ft9Var) {
        this.mResponse = ft9Var;
    }

    public i7(int i, int i2, ft9<T> ft9Var) {
        this(i, i2, "", ft9Var);
    }

    public i7(int i, int i2, String str, ft9<T> ft9Var) {
        super(i, i2, str);
        this.mResponse = ft9Var;
    }
}
