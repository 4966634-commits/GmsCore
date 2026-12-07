package com.glyphix.mas.service.version;

import android.os.IBinder;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import androidx.core.app.NotificationCompat;
import androidx.core.util.Pair;
import com.glyphix.mas.c;
import com.glyphix.mas.d;
import com.glyphix.mas.f;
import com.glyphix.mas.g;
import com.glyphix.mas.h;
import com.glyphix.mas.i;
import com.glyphix.mas.service.version.InterConnectManager;
import com.glyphix.mas.service.version.b;
import com.glyphix.mas.utils.GxLogger;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* loaded from: classes9.dex */
public class b extends d.b implements InterConnectManager {
    private String A;
    private String B;
    private String C;
    private MasFeatureMan D;
    com.glyphix.mas.f E = new a();
    private final Map<String, Pair<h, IBinder.DeathRecipient>> F = new ConcurrentHashMap();
    private boolean G = false;
    private Pair<g, IBinder.DeathRecipient> H = null;
    private Pair<h, IBinder.DeathRecipient> I = null;

    public class a extends f.b {
        public a() {
        }

        @Override // com.glyphix.mas.f
        public void a(final boolean z) {
            InterConnectManager.deviceLinkStatusChangeDebounce.a(new Runnable() { // from class: com.glyphix.mas.service.version.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.b(z);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void b(com.glyphix.mas.b bVar) throws JSONException {
            for (Map.Entry<String, Pair<String, IBinder>> entry : InterConnectManager.wearEngineBinderList.entrySet()) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(NotificationCompat.CATEGORY_EVENT, com.glyphix.mas.utils.d.OnReadyOpen.ordinal());
                    jSONObject.put("data", new JSONObject());
                    bVar.b(entry.getValue().first, jSONObject.toString(), InterConnectManager.DeviceWearEngineMsgTopic, new InterConnectManager.a(null));
                } catch (JSONException unused) {
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(boolean z) {
            Map<String, Pair<com.glyphix.mas.f, IBinder.DeathRecipient>> map = InterConnectManager.linkStatusResolverArrayList;
            synchronized (map) {
                Iterator<Map.Entry<String, Pair<com.glyphix.mas.f, IBinder.DeathRecipient>>> it = map.entrySet().iterator();
                while (it.hasNext()) {
                    try {
                        it.next().getValue().first.a(z);
                    } catch (Exception unused) {
                    }
                }
            }
            if (z) {
                synchronized (InterConnectManager.wearEngineBinderList) {
                    b.this.execMasFeature(null, new MasFeatureExecutor() { // from class: com.glyphix.mas.service.version.d
                        @Override // com.glyphix.mas.service.version.MasFeatureExecutor
                        public final void exec(com.glyphix.mas.b bVar) throws JSONException {
                            b.a.b(bVar);
                        }
                    });
                }
            }
        }
    }

    /* renamed from: com.glyphix.mas.service.version.b$b, reason: collision with other inner class name */
    public class BinderC0192b extends h.b {
        public BinderC0192b() {
        }

        @Override // com.glyphix.mas.h
        public void receive(String str) throws JSONException {
            try {
                if (new JSONObject(str).getString("fingerprint").equals(b.this.C)) {
                    b.this.G = true;
                    b.this.a(com.glyphix.mas.utils.d.OnOpen, new JSONObject(), new InterConnectManager.a(null));
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                com.glyphix.mas.utils.c cVar = com.glyphix.mas.utils.c.AuthFailed;
                jSONObject.put("code", cVar.b());
                jSONObject.put("data", cVar.c());
                b.this.a(com.glyphix.mas.utils.d.OnError, jSONObject, new InterConnectManager.a(null));
                b.this.G = false;
            } catch (JSONException unused) {
            }
        }
    }

    public class c extends h.b {
        public c() {
        }

        @Override // com.glyphix.mas.h
        public void receive(String str) {
            h hVar = (h) ((Pair) b.this.F.get(b.this.A)).first;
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

    public class d extends c.b {
        final /* synthetic */ i n;
        final /* synthetic */ String o;

        public class a extends c.b {
            final /* synthetic */ i n;

            public a(i iVar) {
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

        public d(i iVar, String str) {
            this.n = iVar;
            this.o = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(String str, i iVar, com.glyphix.mas.b bVar) {
            bVar.b(str, new a(iVar));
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
            b bVar = b.this;
            final i iVar = this.n;
            final String str2 = this.o;
            bVar.execMasFeature(iVar, new MasFeatureExecutor() { // from class: com.glyphix.mas.service.version.f
                @Override // com.glyphix.mas.service.version.MasFeatureExecutor
                public final void exec(com.glyphix.mas.b bVar2) {
                    this.a.a(str2, iVar, bVar2);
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

    public class e extends h.b {
        final /* synthetic */ h j;

        public e(h hVar) {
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

    public b(String str, String str2, String str3, MasFeatureMan masFeatureMan) {
        this.A = str;
        this.B = str2;
        this.C = str3;
        this.D = masFeatureMan;
        if (str == null || str2 == null) {
            return;
        }
        Map<String, Pair<String, IBinder>> map = InterConnectManager.wearEngineBinderList;
        if (map.containsKey(str.concat(str2))) {
            map.remove(str.concat(str2));
        }
        map.put(str.concat(str2), new Pair<>(str2, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(com.glyphix.mas.b bVar) {
        bVar.e(InterConnectManager.MobileWearEnginePrefix + this.A);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(com.glyphix.mas.b bVar) {
        bVar.a(InterConnectManager.MobileWearEnginePrefix + this.A, new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(com.glyphix.mas.b bVar) {
        bVar.a(InterConnectManager.WearEngineAuthPrefix + this.A, new BinderC0192b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            com.glyphix.mas.utils.c cVar = com.glyphix.mas.utils.c.ClientClose;
            jSONObject.put("code", cVar.b());
            jSONObject.put("data", cVar.c());
            a(com.glyphix.mas.utils.d.OnClose, jSONObject, new InterConnectManager.a(null));
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j() throws JSONException {
        this.H = null;
        execMasFeature(null, new MasFeatureExecutor() { // from class: com.oplus.aiunit.vision.q4q
            @Override // com.glyphix.mas.service.version.MasFeatureExecutor
            public final void exec(com.glyphix.mas.b bVar) {
                this.a.b(bVar);
            }
        });
        InterConnectManager.wearEngineConnectionChangeDebounce.a(new Runnable() { // from class: com.oplus.aiunit.vision.r4q
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.i.i();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k() throws JSONException {
        this.F.remove(this.A);
        execMasFeature(null, new MasFeatureExecutor() { // from class: com.oplus.aiunit.vision.b4q
            @Override // com.glyphix.mas.service.version.MasFeatureExecutor
            public final void exec(com.glyphix.mas.b bVar) {
                this.a.d(bVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l() throws JSONException {
        this.I = null;
        execMasFeature(null, new MasFeatureExecutor() { // from class: com.oplus.aiunit.vision.a4q
            @Override // com.glyphix.mas.service.version.MasFeatureExecutor
            public final void exec(com.glyphix.mas.b bVar) {
                bVar.e("gx_rpc_log");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            com.glyphix.mas.utils.c cVar = com.glyphix.mas.utils.c.ClientClose;
            jSONObject.put("code", cVar.b());
            jSONObject.put("data", cVar.c());
            a(com.glyphix.mas.utils.d.OnClose, jSONObject, new InterConnectManager.a(null));
        } catch (JSONException unused) {
        }
    }

    private void n() throws JSONException {
        execMasFeature(null, new MasFeatureExecutor() { // from class: com.oplus.aiunit.vision.l4q
            @Override // com.glyphix.mas.service.version.MasFeatureExecutor
            public final void exec(com.glyphix.mas.b bVar) {
                this.a.g(bVar);
            }
        });
    }

    @Override // com.glyphix.mas.d
    public int b() {
        return com.glyphix.mas.a.f;
    }

    @Override // com.glyphix.mas.service.version.InterConnectManager
    public com.glyphix.mas.b getGlyphixMasExecutor() {
        return this.D.getFeature();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(com.glyphix.mas.b bVar) {
        bVar.e(InterConnectManager.MobileWearEnginePrefix + this.A);
    }

    @Override // com.glyphix.mas.d
    public void c(final String str, final i iVar) throws JSONException {
        GxLogger.getInstance().info(this.A, "check wear app is install", str);
        execMasFeature(iVar, new MasFeatureExecutor() { // from class: com.oplus.aiunit.vision.d4q
            @Override // com.glyphix.mas.service.version.MasFeatureExecutor
            public final void exec(com.glyphix.mas.b bVar) {
                com.glyphix.mas.service.version.b.a(str, iVar, bVar);
            }
        });
    }

    @Override // com.glyphix.mas.d
    public void d() {
        Map<String, Pair<com.glyphix.mas.f, IBinder.DeathRecipient>> map = InterConnectManager.linkStatusResolverArrayList;
        synchronized (map) {
            try {
                Pair<com.glyphix.mas.f, IBinder.DeathRecipient> pair = map.get(this.A);
                if (pair != null) {
                    pair.first.asBinder().unlinkToDeath(pair.second, 0);
                }
                map.remove(this.A);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.glyphix.mas.d
    public void e() throws JSONException {
        if (this.F.containsKey(this.A)) {
            Pair<h, IBinder.DeathRecipient> pairRemove = this.F.remove(this.A);
            pairRemove.first.asBinder().unlinkToDeath(pairRemove.second, 0);
            execMasFeature(null, new MasFeatureExecutor() { // from class: com.oplus.aiunit.vision.p4q
                @Override // com.glyphix.mas.service.version.MasFeatureExecutor
                public final void exec(com.glyphix.mas.b bVar) {
                    this.a.h(bVar);
                }
            });
        }
    }

    @Override // com.glyphix.mas.d
    public void g() {
        Pair<h, IBinder.DeathRecipient> pair = this.I;
        if (pair != null) {
            pair.first.asBinder().unlinkToDeath(this.I.second, 0);
            this.I = null;
        }
        Pair<g, IBinder.DeathRecipient> pair2 = this.H;
        if (pair2 != null) {
            pair2.first.asBinder().unlinkToDeath(this.H.second, 0);
            this.H = null;
            InterConnectManager.wearEngineBinderList.remove(this.A + this.B);
            GxLogger.getInstance().info("wear engine client", this.A, "disconnect");
            cleanResolver();
            InterConnectManager.wearEngineConnectionChangeDebounce.a(new Runnable() { // from class: com.oplus.aiunit.vision.c4q
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    this.i.m();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(String str, i iVar, com.glyphix.mas.b bVar) {
        bVar.c(str, new InterConnectManager.a(iVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(com.glyphix.mas.f fVar) {
        GxLogger.getInstance().info("device link resolver destroy, remove listener");
        InterConnectManager.linkStatusResolverArrayList.remove(fVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(com.glyphix.mas.b bVar) {
        bVar.e(InterConnectManager.WearEngineAuthPrefix + this.A);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(com.glyphix.mas.b bVar) {
        bVar.e(InterConnectManager.MobileWearEnginePrefix + this.A);
    }

    @Override // com.glyphix.mas.d
    public void a(final String str, final String str2, final i iVar) throws JSONException {
        execMasFeature(iVar, new MasFeatureExecutor() { // from class: com.oplus.aiunit.vision.h4q
            @Override // com.glyphix.mas.service.version.MasFeatureExecutor
            public final void exec(com.glyphix.mas.b bVar) {
                com.glyphix.mas.service.version.b.a(str, str2, iVar, bVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(String str, String str2) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isFileType", true);
            jSONObject.put("fileUri", str);
            jSONObject.put("fileName", str2);
            a(com.glyphix.mas.utils.d.OnMessage, jSONObject, new InterConnectManager.a(null));
        } catch (JSONException unused) {
        }
    }

    @Override // com.glyphix.mas.d
    public void a(final i iVar) throws JSONException {
        GxLogger.getInstance().info(this.A, "get device info");
        execMasFeature(iVar, new MasFeatureExecutor() { // from class: com.oplus.aiunit.vision.j4q
            @Override // com.glyphix.mas.service.version.MasFeatureExecutor
            public final void exec(com.glyphix.mas.b bVar) {
                com.glyphix.mas.service.version.b.a(iVar, bVar);
            }
        });
    }

    @Override // com.glyphix.mas.d
    public void b(h hVar) throws JSONException, RemoteException {
        if (hVar == null) {
            return;
        }
        try {
            if (this.F.containsKey(this.A)) {
                Pair<h, IBinder.DeathRecipient> pairRemove = this.F.remove(this.A);
                pairRemove.first.asBinder().unlinkToDeath(pairRemove.second, 0);
                execMasFeature(null, new MasFeatureExecutor() { // from class: com.oplus.aiunit.vision.e4q
                    @Override // com.glyphix.mas.service.version.MasFeatureExecutor
                    public final void exec(com.glyphix.mas.b bVar) {
                        this.a.c(bVar);
                    }
                });
            }
            IBinder iBinderAsBinder = hVar.asBinder();
            IBinder.DeathRecipient deathRecipient = new IBinder.DeathRecipient() { // from class: com.oplus.aiunit.vision.f4q
                @Override // android.os.IBinder.DeathRecipient
                public final void binderDied() throws JSONException {
                    this.a.k();
                }
            };
            iBinderAsBinder.linkToDeath(deathRecipient, 0);
            this.F.put(this.A, new Pair<>(hVar, deathRecipient));
            execMasFeature(null, new MasFeatureExecutor() { // from class: com.oplus.aiunit.vision.g4q
                @Override // com.glyphix.mas.service.version.MasFeatureExecutor
                public final void exec(com.glyphix.mas.b bVar) {
                    this.a.e(bVar);
                }
            });
        } catch (RemoteException e2) {
            GxLogger.getInstance().error(this.A, "subscribe message error", e2.toString());
        }
    }

    @Override // com.glyphix.mas.d
    public IBinder a(int i) {
        return i == 263 ? new com.glyphix.mas.service.version.a(this.D.getFeature()) : this;
    }

    @Override // com.glyphix.mas.d
    public void c(String str, String str2, i iVar) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            com.glyphix.mas.utils.c cVar = com.glyphix.mas.utils.c.AuthFailed;
            jSONObject.put("code", cVar.b());
            jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, cVar.c());
            if (!this.G) {
                iVar.b(jSONObject.toString());
                return;
            }
            if (deviceSupportInterconnect()) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("isFileType", false);
                jSONObject2.put("data", str2);
                GxLogger.getInstance().info(this.A, "send message to", str);
                a(com.glyphix.mas.utils.d.OnMessage, jSONObject2, new InterConnectManager.a(iVar));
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

    @Override // com.glyphix.mas.d
    public boolean a() {
        if (this.D.getFeature() == null) {
            return false;
        }
        try {
            return this.D.getFeature().a();
        } catch (RemoteException unused) {
            return false;
        }
    }

    @Override // com.glyphix.mas.d
    public void a(ParcelFileDescriptor parcelFileDescriptor, String str, i iVar) throws JSONException {
        try {
            try {
                InterConnectManager.a aVar = new InterConnectManager.a(iVar, new InterConnectManager.c() { // from class: com.oplus.aiunit.vision.s4q
                    @Override // com.glyphix.mas.service.version.InterConnectManager.c
                    public final void a() {
                        com.glyphix.mas.service.version.b.h();
                    }
                });
                if (this.D.getFeature() != null) {
                    aVar.h(this.D.getFeature().a(parcelFileDescriptor, "", str, this.B, new d(iVar, str)));
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", 1000);
                jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, "no device connect");
                iVar.b(jSONObject.toString());
            } catch (RemoteException e2) {
                iVar.b("wear engine push file failed," + e2.toString());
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

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(h hVar, com.glyphix.mas.b bVar) {
        bVar.a("gx_rpc_log", new e(hVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(JSONObject jSONObject, InterConnectManager.a aVar, com.glyphix.mas.b bVar) {
        bVar.b(this.B, jSONObject.toString(), InterConnectManager.DeviceWearEngineMsgTopic, aVar);
    }

    @Override // com.glyphix.mas.d
    public void a(final String str, final i iVar) throws JSONException {
        GxLogger.getInstance().info(this.A, "check wear app is install", str);
        execMasFeature(iVar, new MasFeatureExecutor() { // from class: com.oplus.aiunit.vision.m4q
            @Override // com.glyphix.mas.service.version.MasFeatureExecutor
            public final void exec(com.glyphix.mas.b bVar) {
                com.glyphix.mas.service.version.b.b(str, iVar, bVar);
            }
        });
    }

    @Override // com.glyphix.mas.d
    public void a(final com.glyphix.mas.f fVar) {
        Pair<com.glyphix.mas.f, IBinder.DeathRecipient> pairRemove;
        Map<String, Pair<com.glyphix.mas.f, IBinder.DeathRecipient>> map = InterConnectManager.linkStatusResolverArrayList;
        synchronized (map) {
            try {
                try {
                    if (map.containsKey(this.A) && (pairRemove = map.remove(this.A)) != null) {
                        pairRemove.first.asBinder().unlinkToDeath(pairRemove.second, 0);
                    }
                    IBinder iBinderAsBinder = fVar.asBinder();
                    IBinder.DeathRecipient deathRecipient = new IBinder.DeathRecipient() { // from class: com.oplus.aiunit.vision.x3q
                        @Override // android.os.IBinder.DeathRecipient
                        public final void binderDied() {
                            com.glyphix.mas.service.version.b.c(fVar);
                        }
                    };
                    iBinderAsBinder.linkToDeath(deathRecipient, 0);
                    map.put(this.A, new Pair<>(fVar, deathRecipient));
                } catch (Throwable th) {
                    throw th;
                }
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // com.glyphix.mas.d
    public void a(g gVar) throws JSONException, RemoteException {
        try {
            n();
            a(com.glyphix.mas.utils.d.OnReadyOpen, new JSONObject(), new InterConnectManager.a(null));
            if (this.H != null) {
                g();
            }
            if (this.H == null) {
                IBinder iBinderAsBinder = gVar.asBinder();
                IBinder.DeathRecipient deathRecipient = new IBinder.DeathRecipient() { // from class: com.oplus.aiunit.vision.i4q
                    @Override // android.os.IBinder.DeathRecipient
                    public final void binderDied() throws JSONException {
                        this.a.j();
                    }
                };
                iBinderAsBinder.linkToDeath(deathRecipient, 0);
                this.H = new Pair<>(gVar, deathRecipient);
            }
        } catch (RemoteException unused) {
        }
    }

    @Override // com.glyphix.mas.d
    public void a(final h hVar) throws JSONException, RemoteException {
        try {
            if (this.I == null) {
                IBinder iBinderAsBinder = hVar.asBinder();
                IBinder.DeathRecipient deathRecipient = new IBinder.DeathRecipient() { // from class: com.oplus.aiunit.vision.n4q
                    @Override // android.os.IBinder.DeathRecipient
                    public final void binderDied() throws JSONException {
                        this.a.l();
                    }
                };
                iBinderAsBinder.linkToDeath(deathRecipient, 0);
                this.I = new Pair<>(hVar, deathRecipient);
            }
            execMasFeature(null, new MasFeatureExecutor() { // from class: com.oplus.aiunit.vision.o4q
                @Override // com.glyphix.mas.service.version.MasFeatureExecutor
                public final void exec(com.glyphix.mas.b bVar) {
                    this.a.a(hVar, bVar);
                }
            });
        } catch (RemoteException unused) {
        }
    }

    @Override // com.glyphix.mas.d
    public void a(ParcelFileDescriptor parcelFileDescriptor, final String str, final String str2, String str3, i iVar) throws JSONException {
        try {
            try {
                JSONObject jSONObject = new JSONObject();
                com.glyphix.mas.utils.c cVar = com.glyphix.mas.utils.c.AuthFailed;
                jSONObject.put("code", cVar.b());
                jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, cVar.c());
                if (!this.G) {
                    iVar.b(jSONObject.toString());
                    return;
                }
                InterConnectManager.a aVar = new InterConnectManager.a(iVar, new InterConnectManager.c() { // from class: com.oplus.aiunit.vision.y3q
                    @Override // com.glyphix.mas.service.version.InterConnectManager.c
                    public final void a() throws JSONException {
                        this.a.c(str2, str);
                    }
                });
                if (this.D.getFeature() != null) {
                    aVar.h(this.D.getFeature().a(parcelFileDescriptor, str, str2, str3, aVar));
                    return;
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", 1000);
                jSONObject2.put(NotificationCompat.CATEGORY_MESSAGE, "no device connect");
                iVar.b(jSONObject2.toString());
            } catch (RemoteException | JSONException e2) {
                iVar.b("wear engine push file failed," + e2.toString());
            }
        } catch (RemoteException | JSONException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.glyphix.mas.utils.d dVar, JSONObject jSONObject, final InterConnectManager.a aVar) throws JSONException {
        try {
            if (dVar == com.glyphix.mas.utils.d.OnClose || dVar == com.glyphix.mas.utils.d.OnOpen) {
                if (!checkNeedSyncStatus(this.B, System.identityHashCode(this) + "_", dVar)) {
                    return;
                }
            }
            final JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(NotificationCompat.CATEGORY_EVENT, dVar.ordinal());
            jSONObject2.put("data", jSONObject);
            execMasFeature(aVar.n, new MasFeatureExecutor() { // from class: com.oplus.aiunit.vision.k4q
                @Override // com.glyphix.mas.service.version.MasFeatureExecutor
                public final void exec(com.glyphix.mas.b bVar) {
                    this.a.a(jSONObject2, aVar, bVar);
                }
            });
        } catch (JSONException unused) {
        }
    }

    @Override // com.glyphix.mas.d
    public void a(com.glyphix.mas.b bVar) {
        GxLogger.getInstance().info("set mas feature");
        this.D.setFeature(bVar);
        try {
            this.D.getFeature().b(this.E);
        } catch (RemoteException unused) {
        }
    }
}
