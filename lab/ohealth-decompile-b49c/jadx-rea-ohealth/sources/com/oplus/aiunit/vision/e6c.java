package com.oplus.aiunit.vision;

import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.vision.jp4;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes2.dex */
public class e6c {
    public HashMap<String, s6> a;

    public static class a {
        public static final e6c a = new e6c();
    }

    public static e6c b() {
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
        hnp.a("SendClient", "[onSendFail] --> mAckListeners.size()=" + this.a.size() + " ,actionAnchor=" + actionAnchor + " , reason=" + i);
        s6 s6VarRemove = this.a.remove(actionAnchor);
        if (s6VarRemove != null) {
            s6VarRemove.b(i);
            return;
        }
        hnp.a("SendClient", "[onSendFail] --> message all has already removed ,actionAnchor=" + actionAnchor);
    }

    public void e(String str) {
        hnp.a("SendClient", "[onSendSuccess] --> mAckListeners.size()=" + this.a.size());
        s6 s6VarRemove = this.a.remove(str);
        if (s6VarRemove != null) {
            s6VarRemove.f();
            s6VarRemove.a();
        } else {
            hnp.a("SendClient", "[onSendSuccess] --> message all has already removed ,actionAnchor=" + str);
        }
    }

    public void f() {
        Iterator<Map.Entry<String, s6>> it = this.a.entrySet().iterator();
        while (it.hasNext()) {
            s6 value = it.next().getValue();
            if (value != null) {
                value.f();
                it.remove();
            }
        }
    }

    public void g() {
        Proto.WatchFaceMessage watchFaceMessageG;
        Iterator<Map.Entry<String, s6>> it = this.a.entrySet().iterator();
        while (it.hasNext()) {
            s6 value = it.next().getValue();
            if (value != null && (watchFaceMessageG = value.g()) != null && watchFaceMessageG.getHeader().getCommandId() == 2) {
                value.f();
                it.remove();
            }
        }
    }

    public void h(Proto.WatchFaceMessage watchFaceMessage) {
        try {
            hnp.a("SendClient", "[sendAckMessage] --> send ack msg = " + watchFaceMessage.toString());
            lo4.devicePrimary.messageApi.b(new MessageEvent(13, watchFaceMessage.getHeader().getCommandId(), watchFaceMessage.toByteArray()));
        } catch (Exception e) {
            hnp.b("SendClient", "[sendAckMessage] --> " + e.getMessage());
        }
    }

    public void i(final Proto.WatchFaceMessage watchFaceMessage, s6 s6Var) {
        try {
            if (lo4.managerApi.isStubModule()) {
                s6Var.b(-4);
                hnp.b("SendClient", "[sendMessage] --> ERROR_IN_STUB_MODULE");
                f();
                return;
            }
            this.a.put(watchFaceMessage.getHeader().getActionAnchor(), s6Var);
            lo4.devicePrimary.messageApi.d(new MessageEvent(13, watchFaceMessage.getHeader().getCommandId(), watchFaceMessage.toByteArray()), new jp4.b() { // from class: com.oplus.aiunit.vision.u5c
                @Override // com.oplus.aiunit.vision.jp4.b
                public final void a(boolean z, int i) {
                    this.a.c(watchFaceMessage, z, i);
                }
            });
            hnp.a("SendClient", "[sendMessage] --> send msg = " + watchFaceMessage);
        } catch (Exception e) {
            hnp.b("SendClient", "[sendMessage] --> " + e.getMessage());
        }
    }

    public e6c() {
        this.a = new HashMap<>();
    }
}
