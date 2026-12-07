package com.oplus.aiunit.vision;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.core.util.Predicate;
import com.heytap.accessory.accessorymanager.AccessoryManager;
import com.heytap.accessory.bean.PeerAccessory;
import com.heytap.accessory.bean.SdkUnsupportedException;
import com.heytap.accessory.bean.ServiceProfile;
import com.heytap.accessory.bean.TrafficControlConfig;
import com.heytap.accessory.misc.constants.FrameworkServiceConstants;
import com.heytap.accessory.utils.ByteUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* loaded from: classes10.dex */
public class u9d {
    public static final byte[] h = "123456".getBytes();
    public static final byte[] i = "1234567890123456".getBytes();
    public static final byte[] j = "123456".getBytes();
    public Context b;
    public AccessoryManager c;
    public final HashSet<c> a = new HashSet<>();
    public final Map<String, Map<String, ServiceProfile>> d = new HashMap();
    public final Map<Long, PeerAccessory> e = new ConcurrentHashMap();
    public final AccessoryManager.AccessoryEventListener f = new a();
    public final BroadcastReceiver g = new b();

    public class a implements AccessoryManager.AccessoryEventListener {
        public Executor a = iw8.e("oaf-cb");

        public a() {
        }

        public final /* synthetic */ void e(PeerAccessory peerAccessory) {
            r6p.d("OafController", "onAccessoryConnected: accessory:" + peerAccessory);
            u9d.this.k(peerAccessory);
        }

        public final /* synthetic */ void f(PeerAccessory peerAccessory, int i) {
            r6p.d("OafController", "onAccessoryDisconnected: accessory:" + peerAccessory);
            if (peerAccessory != null) {
                if (peerAccessory.getAddress() != null) {
                    e9d.a.F(peerAccessory.getAddress(), "be disconnected");
                }
                u9d.this.e.remove(Long.valueOf(peerAccessory.getId()));
            }
            u9d.this.l(peerAccessory, i);
        }

        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public final void g(PeerAccessory peerAccessory, int i) {
            String strA = ava.a(i);
            r6p.d("OafController", "onError: accessory: code=" + i + " reason:" + strA + " " + peerAccessory);
            if (i == -1119) {
                r6p.k("OafController", "onError: already connected");
                u9d.this.k(peerAccessory);
                return;
            }
            if (i == -1121 || i == -1120) {
                r6p.k("OafController", "onError: ignore this event");
                return;
            }
            if (i == -2104 || i == -1102) {
                r6p.k("OafController", "onError: ksc error");
                u9d.this.m(peerAccessory);
                return;
            }
            if (i == -2106 || i == -2107 || i == -2108 || i == -2109) {
                r6p.k("OafController", "onError: ksc channel error, disconnect");
                u9d.this.n(peerAccessory, i, strA);
                u9d.this.l(peerAccessory, i);
            } else {
                if (i == 20001) {
                    u9d.this.j();
                    return;
                }
                u9d.this.n(peerAccessory, i, strA);
                s1b.c(u9d.this.b, "OafController", "Connect Error: " + i);
                u9d.this.l(peerAccessory, i);
            }
        }

        @Override // com.heytap.accessory.accessorymanager.AccessoryManager.AccessoryEventListener
        public void onAccessoryConnected(final PeerAccessory peerAccessory) {
            this.a.execute(new Runnable() { // from class: com.oplus.aiunit.vision.s9d
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.e(peerAccessory);
                }
            });
        }

        @Override // com.heytap.accessory.accessorymanager.AccessoryManager.AccessoryEventListener
        public void onAccessoryDisconnected(final PeerAccessory peerAccessory, final int i) {
            this.a.execute(new Runnable() { // from class: com.oplus.aiunit.vision.r9d
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.f(peerAccessory, i);
                }
            });
        }

        @Override // com.heytap.accessory.accessorymanager.AccessoryManager.AccessoryEventListener
        public void onAccessoryDormant(final PeerAccessory peerAccessory, final boolean z) {
            this.a.execute(new Runnable() { // from class: com.oplus.aiunit.vision.q9d
                @Override // java.lang.Runnable
                public final void run() {
                    r6p.d("OafController", "onAccessoryDormant: dormant=" + z + " peerAccessory=" + peerAccessory);
                }
            });
        }

        @Override // com.heytap.accessory.accessorymanager.AccessoryManager.AccessoryEventListener
        public void onError(final PeerAccessory peerAccessory, final int i) {
            this.a.execute(new Runnable() { // from class: com.oplus.aiunit.vision.t9d
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.g(peerAccessory, i);
                }
            });
        }
    }

    public class b extends BroadcastReceiver {
        public b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Bundle extras;
            if (intent == null) {
                r6p.d("OafController", "onReceive: intent is null");
                return;
            }
            try {
                extras = intent.getExtras();
            } catch (Exception unused) {
                extras = null;
            }
            if (extras == null) {
                r6p.d("OafController", "onReceive: intent is null");
                return;
            }
            extras.setClassLoader(PeerAccessory.class.getClassLoader());
            PeerAccessory peerAccessory = (PeerAccessory) extras.getParcelable(FrameworkServiceConstants.EXTRA_ACCESSORY);
            if (peerAccessory == null) {
                peerAccessory = (PeerAccessory) extras.getParcelable("com.heytap.accessory.device.extra.PeerAccessory");
            }
            if ("com.heytap.accessory.device.action.ACCESSORY_ATTACHED".equals(intent.getAction())) {
                r6p.d("OafController", "onReceive: connected");
                u9d.this.k(peerAccessory);
            } else if ("com.heytap.accessory.device.action.ACCESSORY_DETACHED".equals(intent.getAction())) {
                r6p.d("OafController", "onReceive: disconnected");
                u9d.this.l(peerAccessory, -1);
            }
        }
    }

    public interface c {
        void a(PeerAccessory peerAccessory);

        void d(PeerAccessory peerAccessory);

        void e(PeerAccessory peerAccessory, int i);

        void g(@NonNull List<PeerAccessory> list);
    }

    public void d(c cVar) {
        synchronized (this.a) {
            try {
                if (this.a.contains(cVar)) {
                    r6p.k("OafController", "addListener: duplicate");
                    if (ml0.n()) {
                        throw new IllegalStateException("duplicate add listener");
                    }
                    this.a.remove(cVar);
                }
                this.a.add(cVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public PeerAccessory e(Predicate<PeerAccessory> predicate) {
        for (PeerAccessory peerAccessory : f().getConnectedAccessories()) {
            boolean zTest = predicate.test(peerAccessory);
            r6p.a("OafController", "checkConnectedAccessory: " + peerAccessory.getName() + " => " + zTest);
            if (zTest) {
                this.e.put(Long.valueOf(peerAccessory.getId()), peerAccessory);
                return peerAccessory;
            }
        }
        return null;
    }

    public synchronized AccessoryManager f() {
        AccessoryManager accessoryManager;
        AccessoryManager accessoryManager2 = this.c;
        if (accessoryManager2 != null) {
            return accessoryManager2;
        }
        synchronized (u9d.class) {
            if (this.c == null) {
                boolean zN = ml0.n();
                r6p.d("OafController", "initAccessorManager: debug=" + zN);
                try {
                    this.c = AccessoryManager.getInstance(this.b, this.f);
                    TrafficControlConfig trafficControlConfig = new TrafficControlConfig();
                    trafficControlConfig.setHandleMsgTime(0);
                    trafficControlConfig.setEnable(true);
                    trafficControlConfig.setStrategy(0);
                    trafficControlConfig.setMaxWindowSize(300000);
                    trafficControlConfig.setShowLog(zN);
                    trafficControlConfig.banTransportType(2);
                    this.c.setTrafficControlConfig(trafficControlConfig);
                } catch (SdkUnsupportedException | IOException | SecurityException e) {
                    r6p.b("OafController", "[initialize] SdkUnsupportedException:" + e.getMessage());
                }
                accessoryManager = this.c;
            } else {
                accessoryManager = this.c;
            }
        }
        return accessoryManager;
    }

    public Map<String, ServiceProfile> g(String str, boolean z) {
        if (z) {
            return this.d.get(str);
        }
        HashMap map = new HashMap();
        for (PeerAccessory peerAccessory : this.e.values()) {
            if (TextUtils.equals(peerAccessory.getAddress(), str) || ByteUtils.byteToString(peerAccessory.getDeviceId()).equalsIgnoreCase(str)) {
                List<ServiceProfile> availableServices = this.c.getAvailableServices(peerAccessory.getId());
                for (ServiceProfile serviceProfile : availableServices) {
                    map.put(serviceProfile.getId(), serviceProfile);
                    r6p.d("OafController", "add urn: " + serviceProfile.getId());
                }
                e9d.a.W(peerAccessory, availableServices);
            }
        }
        synchronized (this.d) {
            this.d.remove(str);
            this.d.put(str, map);
        }
        r6p.d("OafController", "getAvailableServices: " + map.size());
        return map;
    }

    public List<PeerAccessory> h() {
        return new ArrayList(this.e.values());
    }

    public void i(Context context) {
        this.b = context.getApplicationContext();
        mad.f(new Runnable() { // from class: com.oplus.aiunit.vision.p9d
            @Override // java.lang.Runnable
            public final void run() {
                this.i.f();
            }
        });
    }

    public void j() {
        r6p.d("OafController", "onAccessoryCrash: ");
        ArrayList arrayList = new ArrayList(this.e.values());
        synchronized (this.a) {
            try {
                Iterator<c> it = this.a.iterator();
                while (it.hasNext()) {
                    it.next().g(arrayList);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.d) {
            this.d.clear();
        }
        this.e.clear();
    }

    public void k(PeerAccessory peerAccessory) {
        if (peerAccessory == null) {
            return;
        }
        this.e.put(Long.valueOf(peerAccessory.getId()), peerAccessory);
        synchronized (this.d) {
            this.d.clear();
        }
        synchronized (this.a) {
            try {
                Iterator<c> it = this.a.iterator();
                while (it.hasNext()) {
                    it.next().a(peerAccessory);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void l(PeerAccessory peerAccessory, int i2) {
        r6p.d("OafController", "onDisconnect: " + peerAccessory);
        if (peerAccessory == null) {
            r6p.a("OafController", "onDisconnect: accessory is null");
            return;
        }
        synchronized (this.a) {
            try {
                Iterator<c> it = this.a.iterator();
                while (it.hasNext()) {
                    it.next().e(peerAccessory, i2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.d) {
            this.d.clear();
        }
    }

    public void m(PeerAccessory peerAccessory) {
        HashSet hashSet;
        r6p.d("OafController", "onKscError: " + peerAccessory);
        if (peerAccessory == null) {
            r6p.a("OafController", "onKscError: accessory is null");
            return;
        }
        synchronized (this.a) {
            hashSet = new HashSet(this.a);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((c) it.next()).d(peerAccessory);
        }
        synchronized (this.d) {
            this.d.clear();
        }
    }

    public final void n(PeerAccessory peerAccessory, int i2, String str) {
        if (peerAccessory == null) {
            return;
        }
        int uUIDType = peerAccessory.getUUIDType();
        String address = peerAccessory.getAddress();
        if (uUIDType == 0) {
            e9d.a.n(address, i2, str);
        } else {
            e9d.a.p(address, i2, str);
        }
    }

    public void o(c cVar) {
        synchronized (this.a) {
            this.a.remove(cVar);
        }
    }
}
