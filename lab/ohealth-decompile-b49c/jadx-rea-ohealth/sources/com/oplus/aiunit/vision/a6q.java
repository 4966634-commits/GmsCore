package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.HandlerThread;
import com.lifesense.plugin.ble.data.LSManagerStatus;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes7.dex */
public final class a6q extends p3q {
    public static a6q w;
    public e5q q;
    public HandlerThread r;
    public LSManagerStatus s;
    public Map t;
    public Map u;
    public final int f = -1;
    public final int g = 0;
    public final int h = 8;
    public final int i = 9;
    public final int j = 12;
    public final int k = 20;
    public final int l = 21;
    public final int m = 22;
    public final int n = 23;
    public final String o = "deviceMac";
    public final String p = "pairingMode";
    public e5q v = new k6q(this);

    public static synchronized a6q o() {
        a6q a6qVar = w;
        if (a6qVar != null) {
            return a6qVar;
        }
        a6q a6qVar2 = new a6q();
        w = a6qVar2;
        return a6qVar2;
    }

    @Override // com.oplus.aiunit.vision.p3q
    public void n(Context context, e5q e5qVar) {
        super.n(context, e5qVar);
        p(LSManagerStatus.Free, "init device centre");
        this.r = null;
        this.u = null;
        this.q = e5qVar;
    }

    public final synchronized void p(LSManagerStatus lSManagerStatus, String str) {
        this.s = lSManagerStatus;
        e5q e5qVar = this.q;
        if (e5qVar != null) {
            e5qVar.g(this, lSManagerStatus);
        }
    }

    public void q() {
        p(LSManagerStatus.Free, "cancel all pairing process");
        Map map = this.t;
        if (map == null || map.size() == 0) {
            return;
        }
        Iterator it = this.t.keySet().iterator();
        while (it.hasNext()) {
            ((saq) this.t.get((String) it.next())).b();
        }
    }
}
