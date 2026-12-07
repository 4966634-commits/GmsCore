package com.glyphix.mas.service.version;

import android.os.IBinder;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import androidx.core.util.Pair;
import com.glyphix.mas.c;
import com.glyphix.mas.e;
import com.glyphix.mas.g;
import com.glyphix.mas.h;
import com.glyphix.mas.i;
import com.glyphix.mas.service.version.InterConnectManager;
import com.glyphix.mas.utils.GxLogger;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* loaded from: classes9.dex */
public class a extends e.b implements InterConnectManager {
    private final Map<String, Pair<h, IBinder.DeathRecipient>> A = new ConcurrentHashMap();
    private Map<String, Pair<g, IBinder.DeathRecipient>> B = new ConcurrentHashMap();
    private Pair<h, IBinder.DeathRecipient> C = null;
    public com.glyphix.mas.b z;

    /* renamed from: com.glyphix.mas.service.version.a$a, reason: collision with other inner class name */
    public class BinderC0190a extends h.b {
        final /* synthetic */ String j;

        public BinderC0190a(String str) {
            this.j = str;
        }

        @Override // com.glyphix.mas.h
        public void receive(String str) {
            h hVar = (h) ((Pair) a.this.A.get(this.j)).first;
            if (hVar == null) {
                return;
            }
            try {
                hVar.receive(new JSONTokener(str).nextValue().toString());
            } catch (RemoteException | JSONException e) {
                GxLogger.getInstance().error(e.toString());
            }
        }
    }

    public class b extends c.b {
        final /* synthetic */ i n;
        final /* synthetic */ String o;

        /* renamed from: com.glyphix.mas.service.version.a$b$a, reason: collision with other inner class name */
        public class BinderC0191a extends c.b {
            final /* synthetic */ i n;

            public BinderC0191a(i iVar) {
                this.n = iVar;
            }

            @Override // com.glyphix.mas.c
            public int a(String str) {
                this.n.a(str);
                return 0;
            }

            @Override // com.glyphix.mas.c
            public int b(String str) {
                this.n.b(str);
                return 0;
            }

            @Override // com.glyphix.mas.c
            public int c(String str) {
                return 0;
            }

            @Override // com.glyphix.mas.c
            public int retry() {
                return 0;
            }

            @Override // com.glyphix.mas.c
            public int timeout() {
                return 3000;
            }
        }

        public b(i iVar, String str) {
            this.n = iVar;
            this.o = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(String str, i iVar, com.glyphix.mas.b bVar) {
            bVar.b(str, new BinderC0191a(iVar));
        }

        @Override // com.glyphix.mas.c
        public int c(String str) {
            this.n.c(str);
            return 0;
        }

        @Override // com.glyphix.mas.c
        public int retry() {
            return 0;
        }

        @Override // com.glyphix.mas.c
        public int timeout() {
            return 3000;
        }

        @Override // com.glyphix.mas.c
        public int a(String str) throws JSONException {
            a aVar = a.this;
            final i iVar = this.n;
            final String str2 = this.o;
            aVar.execMasFeature(iVar, new MasFeatureExecutor() { // from class: com.glyphix.mas.service.version.c
                @Override // com.glyphix.mas.service.version.MasFeatureExecutor
                public final void exec(com.glyphix.mas.b bVar) {
                    this.a.a(str2, iVar, bVar);
                }
            });
            return 0;
        }

        @Override // com.glyphix.mas.c
        public int b(String str) {
            this.n.b(str);
            return 0;
        }
    }

    public class c extends h.b {
        final /* synthetic */ h j;

        public c(h hVar) {
            this.j = hVar;
        }

        @Override // com.glyphix.mas.h
        public void receive(String str) {
            try {
                this.j.receive(str);
            } catch (RemoteException unused) {
            }
        }
    }

    public a(com.glyphix.mas.b bVar) {
        this.z = null;
        this.z = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(com.glyphix.mas.f fVar) {
        GxLogger.getInstance().info("device link resolver destroy, remove listener");
        InterConnectManager.linkStatusResolverArrayList.remove(fVar);
    }

    @Override // com.glyphix.mas.e
    public int b() {
        return com.glyphix.mas.a.f;
    }

    @Override // com.glyphix.mas.service.version.InterConnectManager
    public com.glyphix.mas.b getGlyphixMasExecutor() {
        return this.z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(final String str, final String str2) throws JSONException {
        this.B.remove(str);
        execMasFeature(null, new MasFeatureExecutor() { // from class: com.oplus.aiunit.vision.b3q
            @Override // com.glyphix.mas.service.version.MasFeatureExecutor
            public final void exec(com.glyphix.mas.b bVar) {
                com.glyphix.mas.service.version.a.a(str, bVar);
            }
        });
        InterConnectManager.wearEngineConnectionChangeDebounce.a(new Runnable() { // from class: com.oplus.aiunit.vision.c3q
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.i.g(str2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            com.glyphix.mas.utils.c cVar = com.glyphix.mas.utils.c.ClientClose;
            jSONObject.put("code", cVar.b());
            jSONObject.put("data", cVar.c());
            a(str, com.glyphix.mas.utils.d.OnClose, jSONObject, new InterConnectManager.a(null));
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i() throws JSONException {
        this.C = null;
        execMasFeature(null, new MasFeatureExecutor() { // from class: com.oplus.aiunit.vision.u2q
            @Override // com.glyphix.mas.service.version.MasFeatureExecutor
            public final void exec(com.glyphix.mas.b bVar) {
                bVar.e("gx_rpc_log");
            }
        });
    }

    @Override // com.glyphix.mas.e
    public void a(final String str, final String str2, final i iVar) throws JSONException {
        execMasFeature(iVar, new MasFeatureExecutor() { // from class: com.oplus.aiunit.vision.z2q
            @Override // com.glyphix.mas.service.version.MasFeatureExecutor
            public final void exec(com.glyphix.mas.b bVar) {
                com.glyphix.mas.service.version.a.a(str, str2, iVar, bVar);
            }
        });
    }

    @Override // com.glyphix.mas.e
    public void b(String str, final i iVar) throws JSONException {
        GxLogger.getInstance().info(str, "get device info");
        execMasFeature(iVar, new MasFeatureExecutor() { // from class: com.oplus.aiunit.vision.t2q
            @Override // com.glyphix.mas.service.version.MasFeatureExecutor
            public final void exec(com.glyphix.mas.b bVar) {
                com.glyphix.mas.service.version.a.a(iVar, bVar);
            }
        });
    }

    @Override // com.glyphix.mas.e
    public void d(String str, final String str2, final i iVar) throws JSONException {
        GxLogger.getInstance().info(str, "launch app", str2);
        execMasFeature(iVar, new MasFeatureExecutor() { // from class: com.oplus.aiunit.vision.d3q
            @Override // com.glyphix.mas.service.version.MasFeatureExecutor
            public final void exec(com.glyphix.mas.b bVar) {
                com.glyphix.mas.service.version.a.b(str2, iVar, bVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(String str, com.glyphix.mas.b bVar) {
        bVar.a(str, new BinderC0190a(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(final String str) throws JSONException {
        this.A.remove(str);
        execMasFeature(null, new MasFeatureExecutor() { // from class: com.oplus.aiunit.vision.a3q
            @Override // com.glyphix.mas.service.version.MasFeatureExecutor
            public final void exec(com.glyphix.mas.b bVar) {
                bVar.e(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            com.glyphix.mas.utils.c cVar = com.glyphix.mas.utils.c.ClientClose;
            jSONObject.put("code", cVar.b());
            jSONObject.put("data", cVar.c());
            a(str, com.glyphix.mas.utils.d.OnClose, jSONObject, new InterConnectManager.a(null));
        } catch (JSONException unused) {
        }
    }

    @Override // com.glyphix.mas.e
    public boolean a() {
        com.glyphix.mas.b bVar = this.z;
        if (bVar == null) {
            return false;
        }
        try {
            return bVar.a();
        } catch (RemoteException unused) {
            return false;
        }
    }

    @Override // com.glyphix.mas.e
    public void b(String str, final String str2, final i iVar) throws JSONException {
        GxLogger.getInstance().info(str, "check wear app is install", str2);
        execMasFeature(iVar, new MasFeatureExecutor() { // from class: com.oplus.aiunit.vision.y2q
            @Override // com.glyphix.mas.service.version.MasFeatureExecutor
            public final void exec(com.glyphix.mas.b bVar) {
                com.glyphix.mas.service.version.a.a(str2, iVar, bVar);
            }
        });
    }

    @Override // com.glyphix.mas.e
    public void d(String str) {
        Map<String, Pair<com.glyphix.mas.f, IBinder.DeathRecipient>> map = InterConnectManager.linkStatusResolverArrayList;
        synchronized (map) {
            try {
                Pair<com.glyphix.mas.f, IBinder.DeathRecipient> pair = map.get(str);
                if (pair != null) {
                    pair.first.asBinder().unlinkToDeath(pair.second, 0);
                }
                map.remove(str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(String str, i iVar, com.glyphix.mas.b bVar) {
        bVar.c(str, new InterConnectManager.a(iVar));
    }

    @Override // com.glyphix.mas.e
    public void a(String str, ParcelFileDescriptor parcelFileDescriptor, String str2, i iVar) throws JSONException {
        try {
            try {
                InterConnectManager.a aVar = new InterConnectManager.a(iVar, new InterConnectManager.c() { // from class: com.oplus.aiunit.vision.r2q
                    @Override // com.glyphix.mas.service.version.InterConnectManager.c
                    public final void a() {
                        com.glyphix.mas.service.version.a.h();
                    }
                });
                com.glyphix.mas.b bVar = this.z;
                if (bVar != null) {
                    aVar.h(bVar.a(parcelFileDescriptor, "", str2, str, new b(iVar, str2)));
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", 1000);
                jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, "no device connect");
                iVar.b(jSONObject.toString());
            } catch (RemoteException e) {
                iVar.b("wear engine push file failed," + e.toString());
            }
        } catch (RemoteException | JSONException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(String str, String str2, i iVar, com.glyphix.mas.b bVar) {
        bVar.a(str, str2, "interconnect_common", new InterConnectManager.a(iVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(i iVar, com.glyphix.mas.b bVar) {
        bVar.a(new InterConnectManager.a(iVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(String str, i iVar, com.glyphix.mas.b bVar) {
        bVar.a(str, new InterConnectManager.a(iVar));
    }

    @Override // com.glyphix.mas.e
    public void b(String str, String str2, h hVar) throws JSONException, RemoteException {
        a(str2, hVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(String str, com.glyphix.mas.b bVar) {
        bVar.e(InterConnectManager.WearEngineAuthPrefix + str);
    }

    @Override // com.glyphix.mas.e
    public void b(String str, final String str2) {
        Pair<h, IBinder.DeathRecipient> pair = this.C;
        if (pair != null) {
            pair.first.asBinder().unlinkToDeath(this.C.second, 0);
            this.C = null;
        }
        if (this.B.containsKey(str)) {
            Pair<g, IBinder.DeathRecipient> pair2 = this.B.get(str);
            pair2.first.asBinder().unlinkToDeath(pair2.second, 0);
            this.B.remove(str);
            InterConnectManager.wearEngineBinderList.remove(str + str2);
            GxLogger.getInstance().info("wear engine client", str, "disconnect");
            cleanResolver();
            InterConnectManager.wearEngineConnectionChangeDebounce.a(new Runnable() { // from class: com.oplus.aiunit.vision.v2q
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    this.i.i(str2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(h hVar, com.glyphix.mas.b bVar) {
        bVar.a("gx_rpc_log", new c(hVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, String str2, String str3) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isFileType", true);
            jSONObject.put("fileUri", str);
            jSONObject.put("fileName", str2);
            a(str3, com.glyphix.mas.utils.d.OnMessage, jSONObject, new InterConnectManager.a(null));
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(String str, JSONObject jSONObject, InterConnectManager.a aVar, com.glyphix.mas.b bVar) {
        bVar.b(str, jSONObject.toString(), InterConnectManager.DeviceWearEngineMsgTopic, aVar);
    }

    @Override // com.glyphix.mas.e
    public void a(String str, final com.glyphix.mas.f fVar) {
        Pair<com.glyphix.mas.f, IBinder.DeathRecipient> pairRemove;
        Map<String, Pair<com.glyphix.mas.f, IBinder.DeathRecipient>> map = InterConnectManager.linkStatusResolverArrayList;
        synchronized (map) {
            try {
                try {
                    if (map.containsKey(str) && (pairRemove = map.remove(str)) != null) {
                        pairRemove.first.asBinder().unlinkToDeath(pairRemove.second, 0);
                    }
                    IBinder iBinderAsBinder = fVar.asBinder();
                    IBinder.DeathRecipient deathRecipient = new IBinder.DeathRecipient() { // from class: com.oplus.aiunit.vision.g3q
                        @Override // android.os.IBinder.DeathRecipient
                        public final void binderDied() {
                            com.glyphix.mas.service.version.a.c(fVar);
                        }
                    };
                    iBinderAsBinder.linkToDeath(deathRecipient, 0);
                    map.put(str, new Pair<>(fVar, deathRecipient));
                } catch (Throwable th) {
                    throw th;
                }
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // com.glyphix.mas.e
    public void a(final String str, final String str2, g gVar) throws JSONException, RemoteException {
        try {
            a(str2, com.glyphix.mas.utils.d.OnReadyOpen, new JSONObject(), new InterConnectManager.a(null));
            if (this.B.containsKey(str)) {
                b(str, str2);
                this.B.remove(str);
                return;
            }
            IBinder iBinderAsBinder = gVar.asBinder();
            IBinder.DeathRecipient deathRecipient = new IBinder.DeathRecipient() { // from class: com.oplus.aiunit.vision.w2q
                @Override // android.os.IBinder.DeathRecipient
                public final void binderDied() throws JSONException {
                    this.a.c(str, str2);
                }
            };
            iBinderAsBinder.linkToDeath(deathRecipient, 0);
            this.B.put(str, new Pair<>(gVar, deathRecipient));
        } catch (RemoteException unused) {
        }
    }

    @Override // com.glyphix.mas.e
    public void a(final h hVar) throws JSONException, RemoteException {
        try {
            if (this.C == null) {
                IBinder iBinderAsBinder = hVar.asBinder();
                IBinder.DeathRecipient deathRecipient = new IBinder.DeathRecipient() { // from class: com.oplus.aiunit.vision.e3q
                    @Override // android.os.IBinder.DeathRecipient
                    public final void binderDied() throws JSONException {
                        this.a.i();
                    }
                };
                iBinderAsBinder.linkToDeath(deathRecipient, 0);
                this.C = new Pair<>(hVar, deathRecipient);
            }
            execMasFeature(null, new MasFeatureExecutor() { // from class: com.oplus.aiunit.vision.f3q
                @Override // com.glyphix.mas.service.version.MasFeatureExecutor
                public final void exec(com.glyphix.mas.b bVar) {
                    this.a.a(hVar, bVar);
                }
            });
        } catch (RemoteException unused) {
        }
    }

    @Override // com.glyphix.mas.e
    public void a(ParcelFileDescriptor parcelFileDescriptor, final String str, final String str2, final String str3, i iVar) throws JSONException {
        try {
            try {
                JSONObject jSONObject = new JSONObject();
                com.glyphix.mas.utils.c cVar = com.glyphix.mas.utils.c.AuthFailed;
                jSONObject.put("code", cVar.b());
                jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, cVar.c());
                InterConnectManager.a aVar = new InterConnectManager.a(iVar, new InterConnectManager.c() { // from class: com.oplus.aiunit.vision.p2q
                    @Override // com.glyphix.mas.service.version.InterConnectManager.c
                    public final void a() throws JSONException {
                        this.a.a(str2, str, str3);
                    }
                });
                com.glyphix.mas.b bVar = this.z;
                if (bVar != null) {
                    aVar.h(bVar.a(parcelFileDescriptor, str, str2, str3, aVar));
                    return;
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", 1000);
                jSONObject2.put(NotificationCompat.CATEGORY_MESSAGE, "no device connect");
                iVar.b(jSONObject2.toString());
            } catch (RemoteException | JSONException e) {
                iVar.b("wear engine push file failed," + e.toString());
            }
        } catch (RemoteException | JSONException unused) {
        }
    }

    @Override // com.glyphix.mas.e
    public void a(String str, String str2, String str3, i iVar) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            com.glyphix.mas.utils.c cVar = com.glyphix.mas.utils.c.AuthFailed;
            jSONObject.put("code", cVar.b());
            jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, cVar.c());
            if (deviceSupportInterconnect()) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("isFileType", false);
                jSONObject2.put("data", str3);
                GxLogger.getInstance().info(str, "send message to", str2);
                a(str2, com.glyphix.mas.utils.d.OnMessage, jSONObject2, new InterConnectManager.a(iVar));
                return;
            }
            JSONObject jSONObject3 = new JSONObject();
            com.glyphix.mas.utils.c cVar2 = com.glyphix.mas.utils.c.DeviceNoSupport;
            jSONObject3.put("code", cVar2.b());
            jSONObject3.put(NotificationCompat.CATEGORY_MESSAGE, cVar2.c());
            iVar.b(jSONObject3.toString());
        } catch (RemoteException | JSONException unused) {
        }
    }

    private void a(final String str, com.glyphix.mas.utils.d dVar, JSONObject jSONObject, final InterConnectManager.a aVar) throws JSONException {
        try {
            if (dVar == com.glyphix.mas.utils.d.OnClose || dVar == com.glyphix.mas.utils.d.OnOpen) {
                if (!checkNeedSyncStatus(str, System.identityHashCode(this) + "_", dVar)) {
                    return;
                }
            }
            final JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(NotificationCompat.CATEGORY_EVENT, dVar.ordinal());
            jSONObject2.put("data", jSONObject);
            execMasFeature(aVar.n, new MasFeatureExecutor() { // from class: com.oplus.aiunit.vision.s2q
                @Override // com.glyphix.mas.service.version.MasFeatureExecutor
                public final void exec(com.glyphix.mas.b bVar) {
                    com.glyphix.mas.service.version.a.a(str, jSONObject2, aVar, bVar);
                }
            });
        } catch (JSONException unused) {
        }
    }

    @Override // com.glyphix.mas.e
    public void a(String str, String str2, h hVar) throws JSONException, RemoteException {
        Log.e(InterConnectManager.TAG, "subscribeAuthMessage: " + str + " " + str2);
        a(str2, hVar);
    }

    private void a(final String str, h hVar) throws JSONException, RemoteException {
        if (hVar == null) {
            GxLogger.getInstance().warning("subscribe message resolver is null");
            return;
        }
        try {
            if (this.A.containsKey(str)) {
                Pair<h, IBinder.DeathRecipient> pairRemove = this.A.remove(str);
                pairRemove.first.asBinder().unlinkToDeath(pairRemove.second, 0);
                execMasFeature(null, new MasFeatureExecutor() { // from class: com.oplus.aiunit.vision.h3q
                    @Override // com.glyphix.mas.service.version.MasFeatureExecutor
                    public final void exec(com.glyphix.mas.b bVar) {
                        bVar.e(str);
                    }
                });
            }
            IBinder iBinderAsBinder = hVar.asBinder();
            IBinder.DeathRecipient deathRecipient = new IBinder.DeathRecipient() { // from class: com.oplus.aiunit.vision.i3q
                @Override // android.os.IBinder.DeathRecipient
                public final void binderDied() throws JSONException {
                    this.a.h(str);
                }
            };
            iBinderAsBinder.linkToDeath(deathRecipient, 0);
            this.A.put(str, new Pair<>(hVar, deathRecipient));
            execMasFeature(null, new MasFeatureExecutor() { // from class: com.oplus.aiunit.vision.q2q
                @Override // com.glyphix.mas.service.version.MasFeatureExecutor
                public final void exec(com.glyphix.mas.b bVar) {
                    this.a.c(str, bVar);
                }
            });
        } catch (RemoteException e) {
            GxLogger.getInstance().error(str, "subscribe message error", e.toString());
        }
    }

    @Override // com.glyphix.mas.e
    public void a(String str, final String str2) throws JSONException {
        GxLogger.getInstance().info(str, "unsubscribe message", str2);
        if (this.A.containsKey(str2)) {
            Pair<h, IBinder.DeathRecipient> pairRemove = this.A.remove(str2);
            pairRemove.first.asBinder().unlinkToDeath(pairRemove.second, 0);
            execMasFeature(null, new MasFeatureExecutor() { // from class: com.oplus.aiunit.vision.x2q
                @Override // com.glyphix.mas.service.version.MasFeatureExecutor
                public final void exec(com.glyphix.mas.b bVar) {
                    bVar.e(str2);
                }
            });
        }
    }
}
