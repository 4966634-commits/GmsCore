package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.heytap.accessory.bean.PeerAccessory;
import com.heytap.accessory.bean.ServiceProfile;
import com.heytap.health.oaf.impl.ConnectHandler;
import com.heytap.health.watch.oaf.LauncherFtAgent;
import com.heytap.health.watch.oaf.SportRecordFtAgent;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.c;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes10.dex */
public class k3b implements c.a {
    public final Set<zv> i = new HashSet();
    public final ConnectHandler j;
    public final i5c k;
    public final ym7 l;
    public List<zv> m;

    public k3b(ConnectHandler connectHandler, i5c i5cVar, ym7 ym7Var) {
        this.j = connectHandler;
        this.k = i5cVar;
        this.l = ym7Var;
    }

    public final Set<zv> a(String str) {
        List<PeerAccessory> connectedAccessories = this.j.getConnectedAccessories();
        if (bwa.a(connectedAccessories)) {
            return null;
        }
        List<ServiceProfile> availableServices = null;
        for (PeerAccessory peerAccessory : connectedAccessories) {
            if (TextUtils.equals(peerAccessory.getAddress(), str) && peerAccessory.getUUIDType() == 1) {
                availableServices = this.j.getAvailableServices(peerAccessory);
            }
        }
        if (availableServices == null) {
            return null;
        }
        HashSet hashSet = new HashSet();
        for (ServiceProfile serviceProfile : availableServices) {
            for (zv zvVar : this.m) {
                if (TextUtils.equals(zvVar.a, serviceProfile.getId())) {
                    hashSet.add(zvVar);
                }
            }
        }
        for (zv zvVar2 : this.m) {
            if (TextUtils.equals(zvVar2.c, LauncherFtAgent.class.getName())) {
                hashSet.add(zvVar2);
            } else if (TextUtils.equals(zvVar2.c, SportRecordFtAgent.class.getName())) {
                hashSet.add(zvVar2);
            }
        }
        return hashSet;
    }

    public void b(Context context) {
        com.heytap.health.adaptersdk.a.i().h(this);
        this.m = aad.a();
    }

    public void c() {
        com.heytap.health.adaptersdk.a.i().r(this);
    }

    @Override // com.oplus.wearable.linkservice.sdk.c.a
    public void onPeerConnected(@NonNull Node node) {
        Set<zv> setA = a(node.getMainModule().getMacAddress());
        if (setA == null) {
            r6p.b("LongConnectionHandler", "onPeerConnected: longConnectionList is null");
            return;
        }
        r6p.d("LongConnectionHandler", "onPeerConnected: " + node + " size=" + setA.size());
        Iterator<zv> it = setA.iterator();
        while (it.hasNext()) {
            r6p.d("LongConnectionHandler", "onPeerConnected: longConnection agent " + it.next().c);
        }
        synchronized (this.i) {
            try {
                this.i.clear();
                this.i.addAll(setA);
                String macAddress = node.getMainModule() != null ? node.getMainModule().getMacAddress() : null;
                if (macAddress == null) {
                    r6p.b("LongConnectionHandler", "onPeerDisconnected: mac is null");
                    return;
                }
                for (zv zvVar : this.i) {
                    if (zvVar.a()) {
                        this.l.t(zvVar, macAddress);
                    } else if (zvVar.b()) {
                        this.k.i(zvVar, macAddress);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.wearable.linkservice.sdk.c.a
    public void onPeerDisconnected(@NonNull Node node) {
        r6p.b("LongConnectionHandler", "onPeerDisconnected: " + node);
        String macAddress = node.getMainModule() != null ? node.getMainModule().getMacAddress() : null;
        if (macAddress == null) {
            r6p.b("LongConnectionHandler", "onPeerDisconnected: mac is null");
            return;
        }
        synchronized (this.i) {
            try {
                for (zv zvVar : this.i) {
                    if (zvVar.a()) {
                        this.l.v(zvVar, macAddress);
                    } else if (zvVar.b()) {
                        this.k.k(zvVar, macAddress);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
