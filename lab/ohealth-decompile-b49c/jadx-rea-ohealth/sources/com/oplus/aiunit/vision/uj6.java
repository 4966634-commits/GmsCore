package com.oplus.aiunit.vision;

import com.heytap.health.watch.watchapp.proto.WatchAppProto$AppCommandMsg;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$AppInfo;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$DownloadNewApp;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$DownloadNewAppOp;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$MsgBody;

/* loaded from: classes10.dex */
public class uj6 extends i7<WatchAppProto$DownloadNewApp> {
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;

    public uj6(String str, String str2, String str3, boolean z, ft9<WatchAppProto$DownloadNewApp> ft9Var) {
        super(7, ft9Var);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = z;
    }

    public static uj6 a(String str, String str2, ft9<WatchAppProto$DownloadNewApp> ft9Var) {
        return new uj6(str, str2, "", false, ft9Var);
    }

    public static uj6 b(String str, String str2, String str3, ft9<WatchAppProto$DownloadNewApp> ft9Var) {
        return new uj6(str, str2, str3, true, ft9Var);
    }

    @Override // com.oplus.aiunit.vision.i7
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public WatchAppProto$DownloadNewApp getWatchAppProtoType(WatchAppProto$AppCommandMsg watchAppProto$AppCommandMsg) {
        return watchAppProto$AppCommandMsg.getBody().getDownloadNewApp();
    }

    @Override // com.oplus.aiunit.vision.i7
    public WatchAppProto$MsgBody getMsgRequestBody() {
        return WatchAppProto$MsgBody.newBuilder().setDownloadNewApp(WatchAppProto$DownloadNewApp.newBuilder().setAppInfo(WatchAppProto$AppInfo.newBuilder().setPkgName(this.a).setVersion(this.b).build()).setOp(this.d ? WatchAppProto$DownloadNewAppOp.OP_INSTALLED : WatchAppProto$DownloadNewAppOp.OP_CANCEL).setAppDetailInfo(this.d ? this.c : "").build()).build();
    }
}
