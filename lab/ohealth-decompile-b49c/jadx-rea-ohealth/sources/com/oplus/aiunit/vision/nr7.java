package com.oplus.aiunit.vision;

import android.annotation.TargetApi;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.collection.ArrayMap;
import androidx.core.os.UserManagerCompat;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.concurrent.UiExecutor;
import com.google.firebase.provider.FirebaseInitProvider;
import com.oplus.aiunit.vision.rm3;
import com.oplus.aiunit.vision.sz0;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public class nr7 {
    public static final Object k = new Object();

    @GuardedBy("LOCK")
    public static final Map<String, nr7> l = new ArrayMap();
    public final Context a;
    public final String b;
    public final sa.j c;
    public final rm3 d;
    public final qsa<dw4> g;
    public final w2f<com.google.firebase.heartbeatinfo.a> h;
    public final AtomicBoolean e = new AtomicBoolean(false);
    public final AtomicBoolean f = new AtomicBoolean();
    public final List<a> i = new CopyOnWriteArrayList();
    public final List<or7> j = new CopyOnWriteArrayList();

    public interface a {
        void a(boolean z);
    }

    @TargetApi(14)
    public static class b implements sz0.a {
        public static AtomicReference<b> a = new AtomicReference<>();

        public static void c(Context context) {
            if (zoe.a() && (context.getApplicationContext() instanceof Application)) {
                Application application = (Application) context.getApplicationContext();
                if (a.get() == null) {
                    b bVar = new b();
                    if (qxe.a(a, null, bVar)) {
                        sz0.c(application);
                        sz0.b().a(bVar);
                    }
                }
            }
        }

        @Override // com.oplus.aiunit.vision.sz0.a
        public void a(boolean z) {
            synchronized (nr7.k) {
                try {
                    Iterator it = new ArrayList(nr7.l.values()).iterator();
                    while (it.hasNext()) {
                        nr7 nr7Var = (nr7) it.next();
                        if (nr7Var.e.get()) {
                            nr7Var.w(z);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @TargetApi(24)
    public static class c extends BroadcastReceiver {
        public static AtomicReference<c> b = new AtomicReference<>();
        public final Context a;

        public c(Context context) {
            this.a = context;
        }

        public static void b(Context context) {
            if (b.get() == null) {
                c cVar = new c(context);
                if (qxe.a(b, null, cVar)) {
                    context.registerReceiver(cVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                }
            }
        }

        public void c() {
            this.a.unregisterReceiver(this);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            synchronized (nr7.k) {
                try {
                    Iterator<nr7> it = nr7.l.values().iterator();
                    while (it.hasNext()) {
                        it.next().p();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            c();
        }
    }

    public nr7(final Context context, String str, sa.j jVar) {
        this.a = (Context) ise.l(context);
        this.b = ise.f(str);
        this.c = (sa.j) ise.l(jVar);
        u4l u4lVarB = FirebaseInitProvider.b();
        st7.b("Firebase");
        st7.b("ComponentDiscovery");
        List<w2f<ComponentRegistrar>> listB = gm3.c(context, ComponentDiscoveryService.class).b();
        st7.a();
        st7.b("Runtime");
        rm3.b bVarF = rm3.m(UiExecutor.INSTANCE).d(listB).c(new FirebaseCommonRegistrar()).c(new ExecutorsRegistrar()).b(tl3.q(context, Context.class, new Class[0])).b(tl3.q(this, nr7.class, new Class[0])).b(tl3.q(jVar, sa.j.class, new Class[0])).f(new km3());
        if (UserManagerCompat.isUserUnlocked(context) && FirebaseInitProvider.c()) {
            bVarF.b(tl3.q(u4lVarB, u4l.class, new Class[0]));
        }
        rm3 rm3VarE = bVarF.e();
        this.d = rm3VarE;
        st7.a();
        this.g = new qsa<>(new w2f() { // from class: com.oplus.aiunit.vision.lr7
            @Override // com.oplus.aiunit.vision.w2f
            public final Object get() {
                return nr7.b(this.a, context);
            }
        });
        this.h = rm3VarE.e(com.google.firebase.heartbeatinfo.a.class);
        g(new a() { // from class: com.oplus.aiunit.vision.mr7
            @Override // com.oplus.aiunit.vision.nr7.a
            public final void a(boolean z) {
                nr7.a(this.a, z);
            }
        });
        st7.a();
    }

    public static /* synthetic */ void a(nr7 nr7Var, boolean z) {
        if (z) {
            nr7Var.getClass();
        } else {
            nr7Var.h.get().h();
        }
    }

    public static /* synthetic */ dw4 b(nr7 nr7Var, Context context) {
        return new dw4(context, nr7Var.o(), (k4f) nr7Var.d.a(k4f.class));
    }

    @NonNull
    public static nr7 l() {
        nr7 nr7Var;
        synchronized (k) {
            try {
                nr7Var = l.get("[DEFAULT]");
                if (nr7Var == null) {
                    throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + d0f.a() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
                }
                nr7Var.h.get().h();
            } catch (Throwable th) {
                throw th;
            }
        }
        return nr7Var;
    }

    @Nullable
    public static nr7 q(@NonNull Context context) {
        synchronized (k) {
            try {
                if (l.containsKey("[DEFAULT]")) {
                    return l();
                }
                sa.j jVarA = sa.j.a(context);
                if (jVarA == null) {
                    Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                    return null;
                }
                return r(context, jVarA);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NonNull
    public static nr7 r(@NonNull Context context, @NonNull sa.j jVar) {
        return s(context, jVar, "[DEFAULT]");
    }

    @NonNull
    public static nr7 s(@NonNull Context context, @NonNull sa.j jVar, @NonNull String str) {
        nr7 nr7Var;
        b.c(context);
        String strV = v(str);
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (k) {
            Map<String, nr7> map = l;
            ise.s(!map.containsKey(strV), "FirebaseApp name " + strV + " already exists!");
            ise.m(context, "Application context cannot be null.");
            nr7Var = new nr7(context, strV, jVar);
            map.put(strV, nr7Var);
        }
        nr7Var.p();
        return nr7Var;
    }

    public static String v(@NonNull String str) {
        return str.trim();
    }

    public boolean equals(Object obj) {
        if (obj instanceof nr7) {
            return this.b.equals(((nr7) obj).m());
        }
        return false;
    }

    public void g(a aVar) {
        i();
        if (this.e.get() && sz0.b().d()) {
            aVar.a(true);
        }
        this.i.add(aVar);
    }

    public void h(@NonNull or7 or7Var) {
        i();
        ise.l(or7Var);
        this.j.add(or7Var);
    }

    public int hashCode() {
        return this.b.hashCode();
    }

    public final void i() {
        ise.s(!this.f.get(), "FirebaseApp was deleted");
    }

    public <T> T j(Class<T> cls) {
        i();
        return (T) this.d.a(cls);
    }

    @NonNull
    public Context k() {
        i();
        return this.a;
    }

    @NonNull
    public String m() {
        i();
        return this.b;
    }

    @NonNull
    public sa.j n() {
        i();
        return this.c;
    }

    public String o() {
        return o31.c(m().getBytes(Charset.defaultCharset())) + "+" + o31.c(n().c().getBytes(Charset.defaultCharset()));
    }

    public final void p() {
        if (!UserManagerCompat.isUserUnlocked(this.a)) {
            Log.i("FirebaseApp", "Device in Direct Boot Mode: postponing initialization of Firebase APIs for app " + m());
            c.b(this.a);
            return;
        }
        Log.i("FirebaseApp", "Device unlocked: initializing all Firebase APIs for app " + m());
        this.d.p(u());
        this.h.get().h();
    }

    public boolean t() {
        i();
        return this.g.get().b();
    }

    public String toString() {
        return icd.c(this).a("name", this.b).a("options", this.c).toString();
    }

    @VisibleForTesting
    public boolean u() {
        return "[DEFAULT]".equals(m());
    }

    public final void w(boolean z) {
        Log.d("FirebaseApp", "Notifying background state change listeners.");
        Iterator<a> it = this.i.iterator();
        while (it.hasNext()) {
            it.next().a(z);
        }
    }
}
