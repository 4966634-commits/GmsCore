package com.oplus.wearable.linkservice.transport.gms;

import androidx.annotation.NonNull;
import com.google.android.gms.wearable.CapabilityInfo;
import com.google.android.gms.wearable.MessageEvent;
import com.oplus.aiunit.vision.r6p;
import com.oplus.aiunit.vision.ug8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes12.dex */
public class d {
    public static volatile d f;
    public Map<String, c> a = new HashMap();
    public Map<String, ug8> b = new HashMap();
    public Set<a> c = new CopyOnWriteArraySet();
    public Set<b> d = new CopyOnWriteArraySet();
    public final HashMap<String, List<Integer>> e = new HashMap<>();

    public interface a {
        void onCapabilityChanged(CapabilityInfo capabilityInfo);
    }

    public interface b {
        void onCapabilityChanged(CapabilityInfo capabilityInfo);

        void onMessageReceived(MessageEvent messageEvent);
    }

    public interface c {
        void onMessageReceived(MessageEvent messageEvent);
    }

    public static d f() {
        if (f == null) {
            synchronized (d.class) {
                try {
                    if (f == null) {
                        f = new d();
                    }
                } finally {
                }
            }
        }
        return f;
    }

    public void a(a aVar) {
        r6p.a("GMSListenerManager", "addCapabilityListener:");
        if (aVar != null) {
            this.c.add(aVar);
        }
    }

    public void b(b bVar) {
        r6p.a("GMSListenerManager", "addGMSListener: ");
        if (bVar == null) {
            return;
        }
        this.d.add(bVar);
    }

    public void c(@NonNull String str, @NonNull c cVar) {
        r6p.a("GMSListenerManager", "addMessageListener:");
        this.a.put(str, cVar);
    }

    public void d(String str, ug8 ug8Var) {
        this.b.put(str, ug8Var);
    }

    public void e(MessageEvent messageEvent) {
        String path = messageEvent.getPath();
        ug8 ug8Var = this.b.get(path);
        if (ug8Var != null) {
            ug8Var.e(path);
        }
    }

    public void g(CapabilityInfo capabilityInfo) {
        r6p.a("GMSListenerManager", "onCapabilityChanged:");
        Iterator<a> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onCapabilityChanged(capabilityInfo);
        }
        Iterator<b> it2 = this.d.iterator();
        while (it2.hasNext()) {
            it2.next().onCapabilityChanged(capabilityInfo);
        }
    }

    public void h(MessageEvent messageEvent) {
        e(messageEvent);
        String sourceNodeId = messageEvent.getSourceNodeId();
        int requestId = messageEvent.getRequestId();
        synchronized (this.e) {
            try {
                List<Integer> arrayList = this.e.get(sourceNodeId);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.e.put(sourceNodeId, arrayList);
                }
                if (arrayList.contains(Integer.valueOf(requestId))) {
                    arrayList.remove(Integer.valueOf(requestId));
                    r6p.a("GMSListenerManager", "onMessageReceived: drop nodeId:" + sourceNodeId + " requestId:" + requestId);
                    return;
                }
                arrayList.add(0, Integer.valueOf(requestId));
                if (arrayList.size() > 50) {
                    arrayList.remove(50);
                }
                r6p.a("GMSListenerManager", "onMessageReceived: nodeId:" + sourceNodeId + " requestId:" + requestId);
                c cVar = this.a.get(sourceNodeId);
                if (cVar != null) {
                    cVar.onMessageReceived(messageEvent);
                }
                Iterator<b> it = this.d.iterator();
                while (it.hasNext()) {
                    it.next().onMessageReceived(messageEvent);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void i(a aVar) {
        r6p.a("GMSListenerManager", "removeCapabilityListener:");
        if (aVar != null) {
            this.c.remove(aVar);
        }
    }

    public void j(b bVar) {
        r6p.a("GMSListenerManager", "removeGMSListener:");
        if (bVar == null) {
            return;
        }
        this.d.remove(bVar);
    }

    public void k(@NonNull String str) {
        r6p.a("GMSListenerManager", "removeMessageListener:");
        try {
            this.a.remove(str);
        } catch (Exception e) {
            r6p.b("GMSListenerManager", "removeMessageListener: Exception:" + e.getMessage());
        }
    }

    public void l(String str, ug8 ug8Var) {
        this.b.remove(str, ug8Var);
    }
}
