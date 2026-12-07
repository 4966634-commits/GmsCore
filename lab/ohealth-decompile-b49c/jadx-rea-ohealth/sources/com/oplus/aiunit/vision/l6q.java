package com.oplus.aiunit.vision;

import android.os.Handler;
import com.lifesense.plugin.ble.data.LSConnectState;
import com.lifesense.plugin.ble.data.LSErrorCode;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class l6q extends n3q {
    public String d;
    public Handler i;
    public rgd j = new t6q(this);
    public Runnable k = new g9q(this);
    public n9q f = null;
    public Queue e = new ConcurrentLinkedQueue();
    public q5q h = null;
    public Queue g = new ConcurrentLinkedQueue();

    public l6q(String str, Handler handler) {
        this.d = str;
        this.i = handler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G() {
        Handler handler = this.i;
        if (handler == null) {
            return;
        }
        handler.removeCallbacks(this.k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void b() {
        if (this.f != null) {
            z(this.f);
            return;
        }
        n9q n9qVarC = C();
        this.f = n9qVarC;
        if (n9qVarC == null) {
            return;
        }
        t(n9qVarC.a(), this.f.b(), this.f.c());
    }

    public final n9q C() {
        Queue queue = this.e;
        if (queue == null || queue.isEmpty()) {
            return null;
        }
        return (n9q) this.e.peek();
    }

    public rgd o() {
        return this.j;
    }

    public void s(String str) {
        l6q l6qVar;
        String str2;
        try {
            this.h = null;
            this.f = null;
            Queue queue = this.e;
            if (queue == null || queue.isEmpty()) {
                l6qVar = this;
                str2 = str;
            } else {
                l6qVar = this;
                str2 = str;
                try {
                    l6qVar.m(l6qVar.j(str2, "clear setting  queue...", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
                    l6qVar.e = new ConcurrentLinkedQueue();
                } catch (Exception e) {
                    e = e;
                    l6qVar.m(l6qVar.j(null, "clear queue has exception=" + e.toString(), com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
                    return;
                }
            }
            Queue queue2 = l6qVar.g;
            if (queue2 == null || queue2.isEmpty()) {
                return;
            }
            l6qVar.m(l6qVar.j(str2, "clear message queue...", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
            l6qVar.g = new ConcurrentLinkedQueue();
        } catch (Exception e2) {
            e = e2;
            l6qVar = this;
        }
    }

    public final void t(String str, mr9 mr9Var, jgd jgdVar) {
        if (jgdVar == null) {
            return;
        }
        if (mr9Var == null || mr9Var.a() == null) {
            jgdVar.b(LSErrorCode.ParameterError.getCode());
            return;
        }
        String str2 = String.format("%X", Integer.valueOf(mr9Var.getCmd()));
        if (vpa.u().r(str) != LSConnectState.ConnectSuccess) {
            m(j(str, "failed to push sync setting,not connected. " + str2 + "[" + str + "]", com.lifesense.plugin.ble.b.a.a.Operating_Msg, null, true));
            jgdVar.b(LSErrorCode.DeviceNotConnected.getCode());
            return;
        }
        m(j(str, "post setting info=" + String.format("%X", Integer.valueOf(mr9Var.getCmd())) + "; device[" + str + "]; cmd=" + o3q.y(mr9Var.a()), com.lifesense.plugin.ble.b.a.a.Operating_Msg, null, true));
        G();
        g5q g5qVar = new g5q();
        g5qVar.f(mr9Var.a());
        g5qVar.e(str);
        g5qVar.b(mr9Var.getCmd());
        if (mr9Var instanceof g3) {
            g5qVar.d(((g3) mr9Var).b());
        }
        o8q.t().J(str, g5qVar, new w8q(this, jgdVar, mr9Var));
    }

    public void x(n9q n9qVar) {
        Queue queue;
        if (n9qVar == null || (queue = this.e) == null || queue.isEmpty()) {
            this.f = null;
            return;
        }
        n9q n9qVar2 = this.f;
        if (n9qVar2 == null) {
            m(j(null, "failed to setting message,undefined.." + n9qVar.toString(), com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
            return;
        }
        if (n9qVar2.equals(n9qVar)) {
            this.e.remove(n9qVar);
            this.f = null;
            return;
        }
        m(j(null, "failed to setting message,unsupported.reqObj=" + n9qVar.toString() + "; srcObj=" + this.f.toString(), com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
    }

    public final String z(n9q n9qVar) {
        if (n9qVar == null) {
            return AbstractJsonLexerKt.NULL;
        }
        try {
            if (n9qVar.b() == null) {
                return AbstractJsonLexerKt.NULL;
            }
            return "cmd=" + String.format("%X", Integer.valueOf(n9qVar.b().getCmd())) + "; cls=" + n9qVar.b().getClass().getSimpleName();
        } catch (Exception e) {
            return "exception= " + e.toString();
        }
    }
}
