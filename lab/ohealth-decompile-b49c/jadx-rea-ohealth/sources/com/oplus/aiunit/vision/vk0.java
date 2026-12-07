package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$AppCommandMsg;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$MsgHeader;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public class vk0 {
    public Map<String, i7> a;
    public Map<String, e7> b;
    public a7 c;
    public sjc d;

    public static class a {
        public static final vk0 a = new vk0();
    }

    public static vk0 e() {
        return a.a;
    }

    public <T extends e7> void a(@NonNull T t) {
        cro.a("AppStoreMsgManager", "[registerMsgListener] register message :" + t);
        String strA = t.a();
        if (this.b.containsKey(strA)) {
            this.b.remove(strA);
        }
        this.b.put(strA, t);
    }

    public synchronized void b(String str, i7 i7Var) {
        this.a.put(str, i7Var);
        this.d.b(str, i7Var);
    }

    public final synchronized void c(WatchAppProto$AppCommandMsg watchAppProto$AppCommandMsg, WatchAppProto$MsgHeader watchAppProto$MsgHeader) {
        try {
            cro.a("AppStoreMsgManager", "[dispatchRegisterMsg]  message :" + watchAppProto$AppCommandMsg);
            String strB = e7.b(watchAppProto$MsgHeader.getProtocolVersion(), watchAppProto$MsgHeader.getCommandId());
            e7 e7Var = this.b.get(strB);
            if (e7Var != null) {
                e7Var.onMsgDispatch(watchAppProto$AppCommandMsg);
            } else {
                cro.g("AppStoreMsgManager", "[dispatchRegisterMsg] Not register receiver map,and give up commandUniqueId: " + strB);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void d(WatchAppProto$AppCommandMsg watchAppProto$AppCommandMsg, i7 i7Var) {
        try {
            cro.a("AppStoreMsgManager", "[dispatchSendMsg]  absAppMsgReceiver :" + i7Var);
            String actionAnchor = watchAppProto$AppCommandMsg.getHeader().getActionAnchor();
            this.d.d(actionAnchor);
            i7Var.onMsgDispatch(watchAppProto$AppCommandMsg);
            if (i7Var.isHasNext()) {
                this.d.b(actionAnchor, i7Var);
            } else {
                this.a.remove(actionAnchor);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public a7 f() {
        return this.c;
    }

    public synchronized void g(WatchAppProto$AppCommandMsg watchAppProto$AppCommandMsg) {
        try {
            cro.a("AppStoreMsgManager", "[onMessageDispatch] receive message :" + watchAppProto$AppCommandMsg);
            WatchAppProto$MsgHeader header = watchAppProto$AppCommandMsg.getHeader();
            i7 i7Var = this.a.get(header.getActionAnchor());
            if (i7Var == null) {
                c(watchAppProto$AppCommandMsg, header);
            } else if (!header.getIsAck()) {
                d(watchAppProto$AppCommandMsg, i7Var);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public vk0() {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new ae5();
        sjc sjcVar = new sjc();
        this.d = sjcVar;
        sjcVar.e(this.a);
    }
}
