package com.oplus.aiunit.vision;

import com.heytap.health.watch.watchapp.proto.WatchAppProto$AppCommandMsg;
import com.oplus.aiunit.vision.jp4;

/* loaded from: classes10.dex */
public class ae5 extends a7 {
    public static /* synthetic */ void e(ft9 ft9Var, WatchAppProto$AppCommandMsg watchAppProto$AppCommandMsg, boolean z, int i) {
        if (!z) {
            ft9Var.onFail(-2);
            return;
        }
        ft9Var.onSuccess(null);
        cro.d("AbsMsgSendClient", "[sendMessage] --> send success, anchor = " + watchAppProto$AppCommandMsg.getHeader().getActionAnchor());
    }

    @Override // com.oplus.aiunit.vision.a7
    public void d(final WatchAppProto$AppCommandMsg watchAppProto$AppCommandMsg, final ft9 ft9Var) {
        if (lo4.managerApi.isStubModule()) {
            ft9Var.onFail(-4);
            cro.b("AbsMsgSendClient", "[sendMessage] --> ERROR_IN_STUB_MODULE");
        } else {
            cro.a("AbsMsgSendClient", "[sendMessage] --> start request to send msg.");
            b(watchAppProto$AppCommandMsg, new jp4.b() { // from class: com.oplus.aiunit.vision.zd5
                @Override // com.oplus.aiunit.vision.jp4.b
                public final void a(boolean z, int i) {
                    ae5.e(ft9Var, watchAppProto$AppCommandMsg, z, i);
                }
            });
        }
    }
}
