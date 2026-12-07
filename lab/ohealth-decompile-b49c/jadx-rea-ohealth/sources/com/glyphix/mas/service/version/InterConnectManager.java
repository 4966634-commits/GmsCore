package com.glyphix.mas.service.version;

import android.os.IBinder;
import android.os.RemoteException;
import androidx.core.app.NotificationCompat;
import androidx.core.util.Pair;
import com.glyphix.mas.c;
import com.glyphix.mas.i;
import com.glyphix.mas.utils.GxLogger;
import java.util.ArrayList;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public interface InterConnectManager {
    public static final String DeviceWearEngineMsgTopic = "wear-engine-msg";
    public static final String MobileWearEnginePrefix = "wear-engine-";
    public static final String TAG = "com.glyphix.mas.service.version.InterConnectManager";
    public static final String WearEngineAuthPrefix = "wear-engine-auth-";
    public static final com.glyphix.mas.common.d wearEngineConnectionChangeDebounce = new com.glyphix.mas.common.d(200);
    public static final com.glyphix.mas.common.d deviceLinkStatusChangeDebounce = new com.glyphix.mas.common.d(200);
    public static final Map<String, Pair<com.glyphix.mas.f, IBinder.DeathRecipient>> linkStatusResolverArrayList = new ConcurrentHashMap();
    public static final Map<String, Pair<String, IBinder>> wearEngineBinderList = new ConcurrentHashMap();
    public static final ArrayList<a> resolverList = new ArrayList<>();
    public static final Map<String, String> serviceStatusMap = new ConcurrentHashMap();

    public static class a extends c.b {
        public static b s;
        public i n;
        private IBinder.DeathRecipient o;
        private c p;
        private final Object q;
        private String r;

        public a(i iVar) {
            this.o = null;
            this.p = null;
            this.q = new Object();
            this.r = "";
            this.n = iVar;
            InterConnectManager.resolverList.add(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void g(final String str) {
            GxLogger.getInstance().warning("wear engine resolver connection disconnect");
            s.a(null, new MasFeatureExecutor() { // from class: com.oplus.aiunit.vision.rea
                @Override // com.glyphix.mas.service.version.MasFeatureExecutor
                public final void exec(com.glyphix.mas.b bVar) {
                    bVar.f(str);
                }
            });
            this.n = null;
        }

        private void h() {
            i iVar;
            try {
                if (this.o != null && (iVar = this.n) != null) {
                    iVar.asBinder().unlinkToDeath(this.o, 0);
                }
            } catch (NoSuchElementException unused) {
            }
        }

        public void i() {
            synchronized (this.q) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    com.glyphix.mas.utils.c cVar = com.glyphix.mas.utils.c.ClientClose;
                    jSONObject.put("code", cVar.b());
                    jSONObject.put("data", cVar.c());
                    b(jSONObject.toString());
                } catch (JSONException unused) {
                }
                s.a(null, new MasFeatureExecutor() { // from class: com.oplus.aiunit.vision.qea
                    @Override // com.glyphix.mas.service.version.MasFeatureExecutor
                    public final void exec(com.glyphix.mas.b bVar) {
                        this.a.b(bVar);
                    }
                });
            }
        }

        @Override // com.glyphix.mas.c
        public int retry() {
            return 2;
        }

        @Override // com.glyphix.mas.c
        public int timeout() {
            return 5000;
        }

        public a(i iVar, c cVar) {
            this.o = null;
            this.q = new Object();
            this.r = "";
            this.n = iVar;
            this.p = cVar;
            InterConnectManager.resolverList.add(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(com.glyphix.mas.b bVar) {
            bVar.f(this.r);
        }

        @Override // com.glyphix.mas.c
        public int a(String str) {
            synchronized (this.q) {
                try {
                    c cVar = this.p;
                    if (cVar != null) {
                        cVar.a();
                    }
                    if (this.n == null) {
                        GxLogger.getInstance().warning("task exec success, but resolve is null");
                        return 0;
                    }
                    h();
                    try {
                        this.n.a(str);
                        this.n = null;
                    } catch (RemoteException e) {
                        GxLogger.getInstance().error(e.toString());
                    }
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.glyphix.mas.c
        public int c(String str) {
            synchronized (this.q) {
                i iVar = this.n;
                if (iVar == null) {
                    return 0;
                }
                try {
                    iVar.c(str);
                } catch (RemoteException e) {
                    GxLogger.getInstance().error(e.toString());
                }
                return 0;
            }
        }

        public void h(final String str) throws RemoteException {
            try {
                this.r = str;
                IBinder iBinderAsBinder = this.n.asBinder();
                IBinder.DeathRecipient deathRecipient = new IBinder.DeathRecipient() { // from class: com.oplus.aiunit.vision.sea
                    @Override // android.os.IBinder.DeathRecipient
                    public final void binderDied() {
                        this.a.g(str);
                    }
                };
                this.o = deathRecipient;
                iBinderAsBinder.linkToDeath(deathRecipient, 0);
            } catch (RemoteException unused) {
            }
        }

        @Override // com.glyphix.mas.c
        public int b(String str) {
            i iVar;
            synchronized (this.q) {
                try {
                    GxLogger.getInstance().error("exec failed", str);
                    h();
                    iVar = this.n;
                } catch (RemoteException e) {
                    GxLogger.getInstance().error(e.toString());
                }
                if (iVar == null) {
                    GxLogger.getInstance().warning("resolver is null");
                    return 0;
                }
                iVar.b(str);
                this.n = null;
                return 0;
            }
        }
    }

    public interface b {
        void a(i iVar, MasFeatureExecutor masFeatureExecutor);
    }

    public interface c {
        void a();
    }

    default boolean checkNeedSyncStatus(String str, String str2, com.glyphix.mas.utils.d dVar) {
        Map<String, String> map = serviceStatusMap;
        synchronized (map) {
            try {
                if (!map.containsKey(str)) {
                    map.put(str, str2);
                } else if (map.containsKey(str) && !Objects.equals(map.get(str), str2)) {
                    if (dVar != com.glyphix.mas.utils.d.OnOpen && dVar != com.glyphix.mas.utils.d.OnReadyOpen) {
                        return false;
                    }
                    map.put(str, str2);
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    default void cleanResolver() {
        synchronized (resolverList) {
            int i = 0;
            while (true) {
                try {
                    ArrayList<a> arrayList = resolverList;
                    if (i < arrayList.size()) {
                        arrayList.get(i).i();
                        i++;
                    } else {
                        arrayList.clear();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    default boolean deviceSupportInterconnect() {
        if (getGlyphixMasExecutor() != null) {
            try {
                GxLogger.getInstance().info(TAG, "deviceSupportInterconnect: " + getGlyphixMasExecutor().c());
                if (getGlyphixMasExecutor().c() >= 2006002) {
                    return true;
                }
            } catch (RemoteException unused) {
            }
        }
        return false;
    }

    default void execMasFeature(i iVar, MasFeatureExecutor masFeatureExecutor) throws JSONException {
        try {
            if (getGlyphixMasExecutor() == null) {
                GxLogger.getInstance().error("mas is not set feature executor");
                if (iVar != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", 1000);
                    jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, "no device connect");
                    iVar.b(jSONObject.toString());
                    return;
                }
                return;
            }
            try {
                if (deviceSupportInterconnect() || iVar == null) {
                    masFeatureExecutor.exec(getGlyphixMasExecutor());
                    return;
                }
                JSONObject jSONObject2 = new JSONObject();
                com.glyphix.mas.utils.c cVar = com.glyphix.mas.utils.c.DeviceNoSupport;
                jSONObject2.put("code", cVar.b());
                jSONObject2.put(NotificationCompat.CATEGORY_MESSAGE, cVar.c());
                iVar.b(jSONObject2.toString());
            } catch (RemoteException | JSONException unused) {
                if (iVar != null) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("code", 1000);
                    jSONObject3.put(NotificationCompat.CATEGORY_MESSAGE, "no device connect");
                    iVar.b(jSONObject3.toString());
                }
            }
        } catch (RemoteException | JSONException unused2) {
        }
    }

    com.glyphix.mas.b getGlyphixMasExecutor();
}
