package com.oplus.aiunit.vision;

import android.util.ArraySet;
import androidx.annotation.NonNull;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.heytap.health.devicemanager.util.WearOsHelper;
import com.oplus.aiunit.vision.mvc;
import com.oplus.aiunit.vision.up4;
import com.oplus.wearable.linkservice.sdk.Node;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class vs3 {
    public List<up4.a> a;
    public boolean b;
    public up4.a c;
    public up4.b d;

    public class a implements up4.a {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.up4.a
        public synchronized void onPeerConnected(Node node) {
            try {
                hnp.d("ConnMonitorAdaptHelper", "nodeListener onPeerConnected " + node);
                Watch watchQ = WearOsHelper.a.q(node.getNodeId());
                if (watchQ == null || watchQ.isConnected().getCurrentValue() == null) {
                    hnp.d("ConnMonitorAdaptHelper", "[onConnect] --> device on line");
                } else {
                    hnp.d("ConnMonitorAdaptHelper", "[WatchObser][onConnect] --> device on line, watch state:" + watchQ.isConnected().getCurrentValue() + " watch isConnected:" + watchQ.isConnected().getCurrentValue().getZza());
                }
                vs3.this.f(node);
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // com.oplus.aiunit.vision.up4.a
        public synchronized void onPeerDisconnected(Node node) {
            hnp.d("ConnMonitorAdaptHelper", "nodeListener onPeerDisconnected " + node);
            vs3.this.h(node);
        }
    }

    public class b implements up4.b {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.up4.b
        public void J(@NonNull Node node, @NonNull mvc mvcVar) {
            hnp.d("ConnMonitorAdaptHelper", "nodeListener onNodeStatusChanged " + node);
            if (mvcVar == mvc.l.e) {
                vs3.this.f(node);
            } else {
                vs3.this.h(node);
            }
        }

        @Override // com.oplus.aiunit.vision.up4.b
        public void getInterestingStatus(@NonNull ArraySet<mvc> arraySet) {
            arraySet.add(mvc.l.e);
            arraySet.add(mvc.n.e);
            arraySet.add(mvc.m.e);
        }
    }

    public static class c {
        public static final vs3 a = new vs3();
    }

    public static vs3 d() {
        return c.a;
    }

    public void c(up4.a aVar) {
        hnp.d("ConnMonitorAdaptHelper", "addListener " + aVar);
        this.a.add(aVar);
        if (this.b) {
            return;
        }
        e();
        this.b = true;
    }

    public final void e() {
        d26 d26Var = lo4.devicePrimary;
        d26Var.nodeApi.h(this.c);
        d26Var.nodeApi.b(this.d);
    }

    public final void f(Node node) {
        String currentConnectId = lo4.managerApi.getCurrentConnectId();
        if (tkp.a(currentConnectId).isConnected()) {
            g(node);
            return;
        }
        hnp.a("ConnMonitorAdaptHelper", "onPeerChannelsConnected current not connected:" + currentConnectId);
    }

    public final void g(Node node) {
        hnp.d("ConnMonitorAdaptHelper", "onPeerConnected " + node);
        if (this.a.size() == 0) {
            hnp.a("ConnMonitorAdaptHelper", "onPeerConnected listeners is 0");
            return;
        }
        Iterator<up4.a> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onPeerConnected(node);
        }
    }

    public final void h(Node node) {
        hnp.d("ConnMonitorAdaptHelper", "onPeerDisconnected " + node);
        if (this.a.size() == 0) {
            hnp.a("ConnMonitorAdaptHelper", "onPeerDisconnectedLocal listeners is 0");
            return;
        }
        Iterator<up4.a> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onPeerDisconnected(node);
        }
    }

    public vs3() {
        this.a = new ArrayList();
        this.c = new a();
        this.d = new b();
    }
}
