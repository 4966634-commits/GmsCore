package com.oplus.aiunit.vision;

import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.vision.jp4;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes2.dex */
public class f6c {
    public HashMap<String, r6> a;

    public static class a {
        public static final f6c a = new f6c();
    }

    public static f6c b() {
        return a.a;
    }

    public final /* synthetic */ void c(Proto.WatchFaceMessage watchFaceMessage, boolean z, int i) {
        if (z) {
            return;
        }
        d(watchFaceMessage, i);
    }

    public void d(Proto.WatchFaceMessage watchFaceMessage, int i) {
        String actionAnchor = watchFaceMessage.getHeader().getActionAnchor();
        hnp.a("MessageSendClient", "[onSendFail] --> mAckListeners.size()=" + this.a.size() + " ,actionAnchor=" + actionAnchor + " , reason=" + i);
        r6 r6VarRemove = this.a.remove(actionAnchor);
        if (r6VarRemove != null) {
            r6VarRemove.b(i);
            return;
        }
        hnp.a("MessageSendClient", "[onSendFail] --> message all has already removed ,actionAnchor=" + actionAnchor);
    }

    public void e(String str) {
        hnp.a("MessageSendClient", "[onSendSuccess] --> mAckListeners.size()=" + this.a.size());
        r6 r6VarRemove = this.a.remove(str);
        if (r6VarRemove != null) {
            r6VarRemove.c();
            r6VarRemove.a();
        } else {
            hnp.a("MessageSendClient", "[onSendSuccess] --> message all has already removed ,actionAnchor=" + str);
        }
    }

    public final void f() {
        Iterator<Map.Entry<String, r6>> it = this.a.entrySet().iterator();
        while (it.hasNext()) {
            r6 value = it.next().getValue();
            if (value != null) {
                value.c();
                it.remove();
            }
        }
    }

    public void g() {
        Proto.WatchFaceMessage watchFaceMessageD;
        Iterator<Map.Entry<String, r6>> it = this.a.entrySet().iterator();
        while (it.hasNext()) {
            r6 value = it.next().getValue();
            if (value != null && (watchFaceMessageD = value.d()) != null && watchFaceMessageD.getHeader().getCommandId() == 2) {
                value.c();
                it.remove();
            }
        }
    }

    public void h(Proto.WatchFaceMessage watchFaceMessage) {
        try {
            hnp.a("MessageSendClient", "[sendAckMessage] --> send ack msg = " + watchFaceMessage.toString());
            lo4.devicePrimary.messageApi.b(new MessageEvent(13, watchFaceMessage.getHeader().getCommandId(), watchFaceMessage.toByteArray()));
        } catch (Exception e) {
            hnp.b("MessageSendClient", "[sendAckMessage] --> " + e.getMessage());
        }
    }

    public void i(final Proto.WatchFaceMessage watchFaceMessage, r6 r6Var) {
        try {
            if (lo4.managerApi.isStubModule()) {
                r6Var.b(-4);
                hnp.b("MessageSendClient", "[sendMessage] --> ERROR_IN_STUB_MODULE");
                f();
                return;
            }
            this.a.put(watchFaceMessage.getHeader().getActionAnchor(), r6Var);
            lo4.devicePrimary.messageApi.d(new MessageEvent(13, watchFaceMessage.getHeader().getCommandId(), watchFaceMessage.toByteArray()), new jp4.b() { // from class: com.oplus.aiunit.vision.w5c
                @Override // com.oplus.aiunit.vision.jp4.b
                public final void a(boolean z, int i) {
                    this.a.c(watchFaceMessage, z, i);
                }
            });
            hnp.a("MessageSendClient", "[sendMessage] --> send msg = " + watchFaceMessage);
        } catch (Exception e) {
            hnp.b("MessageSendClient", "[sendMessage] --> error=" + e.getMessage());
            if (0 != 0) {
                this.a.remove(null);
            }
            r6Var.c();
            r6Var.b(2);
        }
    }

    public f6c() {
        this.a = new HashMap<>();
    }
}
