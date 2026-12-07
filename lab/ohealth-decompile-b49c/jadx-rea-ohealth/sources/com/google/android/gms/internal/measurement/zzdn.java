package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.NetworkOnMainThreadException;
import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.oplus.aiunit.vision.btr;
import com.oplus.aiunit.vision.c1s;
import com.oplus.aiunit.vision.f2r;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.ki0;
import com.oplus.aiunit.vision.oc5;
import com.oplus.aiunit.vision.q9r;
import com.oplus.aiunit.vision.y0s;
import com.oplus.aiunit.vision.y93;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutorService;

/* loaded from: classes3.dex */
public class zzdn {
    public static volatile zzdn j;
    public final String a;
    public final y93 b;
    public final ExecutorService c;
    public final ki0 d;

    @GuardedBy("listenerList")
    public final List<Pair<y0s, zzd>> e;
    public int f;
    public boolean g;
    public String h;
    public volatile zzdc i;

    public abstract class a implements Runnable {
        public final long i;
        public final long j;
        public final boolean k;

        public a(zzdn zzdnVar) {
            this(true);
        }

        public abstract void a() throws RemoteException;

        public void b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (zzdn.this.g) {
                b();
                return;
            }
            try {
                a();
            } catch (Exception e) {
                zzdn.this.r(e, false, this.k);
                b();
            }
        }

        public a(boolean z) {
            this.i = zzdn.this.b.currentTimeMillis();
            this.j = zzdn.this.b.elapsedRealtime();
            this.k = z;
        }
    }

    public class b implements Application.ActivityLifecycleCallbacks {
        public b() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            zzdn.this.m(new w(this, bundle, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            zzdn.this.m(new b0(this, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            zzdn.this.m(new x(this, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            zzdn.this.m(new y(this, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            zzda zzdaVar = new zzda();
            zzdn.this.m(new z(this, activity, zzdaVar));
            Bundle bundleZza = zzdaVar.zza(50L);
            if (bundleZza != null) {
                bundle.putAll(bundleZza);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            zzdn.this.m(new v(this, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            zzdn.this.m(new a0(this, activity));
        }
    }

    public static class zza extends zzdh {
        private final c1s zza;

        public zza(c1s c1sVar) {
            this.zza = c1sVar;
        }

        @Override // com.google.android.gms.internal.measurement.zzdi
        public final int zza() {
            return System.identityHashCode(this.zza);
        }

        @Override // com.google.android.gms.internal.measurement.zzdi
        public final void zza(String str, String str2, Bundle bundle, long j) {
            this.zza.a(str, str2, bundle, j);
        }
    }

    public static class zzd extends zzdh {
        private final y0s zza;

        public zzd(y0s y0sVar) {
            this.zza = y0sVar;
        }

        @Override // com.google.android.gms.internal.measurement.zzdi
        public final int zza() {
            return System.identityHashCode(this.zza);
        }

        @Override // com.google.android.gms.internal.measurement.zzdi
        public final void zza(String str, String str2, Bundle bundle, long j) {
            this.zza.a(str, str2, bundle, j);
        }
    }

    public zzdn(Context context, String str, String str2, String str3, Bundle bundle) {
        if (str == null || !G(str2, str3)) {
            this.a = "FA";
        } else {
            this.a = str;
        }
        this.b = oc5.a();
        this.c = f2r.a().a(new q9r(this), 1);
        this.d = new ki0(this);
        this.e = new ArrayList();
        if (D(context) && !L()) {
            this.h = null;
            this.g = true;
            Log.w(this.a, "Disabling data collection. Found google_app_id in strings.xml but Google Analytics for Firebase is missing. Remove this value or add Google Analytics for Firebase to resume data collection.");
            return;
        }
        if (G(str2, str3)) {
            this.h = str2;
        } else {
            this.h = "fa";
            if (str2 == null || str3 == null) {
                if ((str2 == null) ^ (str3 == null)) {
                    Log.w(this.a, "Specified origin or custom app id is null. Both parameters will be ignored.");
                }
            } else {
                Log.v(this.a, "Deferring to Google Analytics for Firebase for event data collection. https://firebase.google.com/docs/analytics");
            }
        }
        m(new com.google.android.gms.internal.measurement.b(this, str2, str3, context, bundle));
        Application application = (Application) context.getApplicationContext();
        if (application == null) {
            Log.w(this.a, "Unable to register lifecycle notifications. Application null.");
        } else {
            application.registerActivityLifecycleCallbacks(new b());
        }
    }

    public static boolean D(Context context) {
        return new btr(context, btr.a(context)).b("google_app_id") != null;
    }

    public static zzdn e(@NonNull Context context) {
        return f(context, null, null, null, null);
    }

    public static zzdn f(Context context, String str, String str2, String str3, Bundle bundle) {
        ise.l(context);
        if (j == null) {
            synchronized (zzdn.class) {
                try {
                    if (j == null) {
                        j = new zzdn(context, str, str2, str3, bundle);
                    }
                } finally {
                }
            }
        }
        return j;
    }

    public final void A(y0s y0sVar) {
        Pair<y0s, zzd> pair;
        ise.l(y0sVar);
        synchronized (this.e) {
            int i = 0;
            while (true) {
                try {
                    if (i >= this.e.size()) {
                        pair = null;
                        break;
                    } else {
                        if (y0sVar.equals(this.e.get(i).first)) {
                            pair = this.e.get(i);
                            break;
                        }
                        i++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (pair == null) {
                Log.w(this.a, "OnEventListener had not been registered.");
                return;
            }
            this.e.remove(pair);
            zzd zzdVar = (zzd) pair.second;
            if (this.i != null) {
                try {
                    this.i.unregisterOnMeasurementEventListener(zzdVar);
                    return;
                } catch (BadParcelableException | NetworkOnMainThreadException | RemoteException | IllegalArgumentException | IllegalStateException | NullPointerException | SecurityException | UnsupportedOperationException unused) {
                    Log.w(this.a, "Failed to unregister event listener on calling thread. Trying again on the dynamite thread.");
                }
            }
            m(new u(this, zzdVar));
        }
    }

    public final void B(String str) {
        m(new g(this, str));
    }

    public final void C(String str, String str2, Bundle bundle) {
        u(str, str2, bundle, true, true, null);
    }

    public final void E(String str) {
        m(new i(this, str));
    }

    public final boolean G(String str, String str2) {
        return (str2 == null || str == null || L()) ? false : true;
    }

    public final String H() {
        zzda zzdaVar = new zzda();
        m(new k(this, zzdaVar));
        return zzdaVar.zzc(50L);
    }

    public final String I() {
        zzda zzdaVar = new zzda();
        m(new l(this, zzdaVar));
        return zzdaVar.zzc(500L);
    }

    public final String J() {
        zzda zzdaVar = new zzda();
        m(new m(this, zzdaVar));
        return zzdaVar.zzc(500L);
    }

    public final String K() {
        zzda zzdaVar = new zzda();
        m(new h(this, zzdaVar));
        return zzdaVar.zzc(500L);
    }

    public final boolean L() throws ClassNotFoundException {
        try {
            Class.forName("com.google.firebase.analytics.FirebaseAnalytics", false, getClass().getClassLoader());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public final int a(String str) {
        zzda zzdaVar = new zzda();
        m(new p(this, str, zzdaVar));
        Integer num = (Integer) zzda.zza(zzdaVar.zza(10000L), Integer.class);
        if (num == null) {
            return 25;
        }
        return num.intValue();
    }

    public final long b() {
        zzda zzdaVar = new zzda();
        m(new j(this, zzdaVar));
        Long lZzb = zzdaVar.zzb(500L);
        if (lZzb != null) {
            return lZzb.longValue();
        }
        long jNextLong = new Random(System.nanoTime() ^ this.b.currentTimeMillis()).nextLong();
        int i = this.f + 1;
        this.f = i;
        return jNextLong + i;
    }

    public final zzdc c(Context context, boolean z) {
        try {
            return zzdb.asInterface(DynamiteModule.e(context, DynamiteModule.e, ModuleDescriptor.MODULE_ID).d("com.google.android.gms.measurement.internal.AppMeasurementDynamiteService"));
        } catch (DynamiteModule.LoadingException e) {
            this.r(e, true, false);
            return null;
        }
    }

    public final List<Bundle> g(String str, String str2) {
        zzda zzdaVar = new zzda();
        m(new e(this, str, str2, zzdaVar));
        List<Bundle> list = (List) zzda.zza(zzdaVar.zza(5000L), List.class);
        return list == null ? Collections.EMPTY_LIST : list;
    }

    public final Map<String, Object> h(String str, String str2, boolean z) {
        zzda zzdaVar = new zzda();
        m(new o(this, str, str2, z, zzdaVar));
        Bundle bundleZza = zzdaVar.zza(5000L);
        if (bundleZza == null || bundleZza.size() == 0) {
            return Collections.EMPTY_MAP;
        }
        HashMap map = new HashMap(bundleZza.size());
        for (String str3 : bundleZza.keySet()) {
            Object obj = bundleZza.get(str3);
            if ((obj instanceof Double) || (obj instanceof Long) || (obj instanceof String)) {
                map.put(str3, obj);
            }
        }
        return map;
    }

    public final void i(int i, String str, Object obj, Object obj2, Object obj3) {
        m(new n(this, false, 5, str, obj, null, null));
    }

    public final void j(Activity activity, String str, String str2) {
        m(new f(this, activity, str, str2));
    }

    public final void k(Intent intent) {
        m(new s(this, intent));
    }

    public final void l(Bundle bundle) {
        m(new d(this, bundle));
    }

    public final void m(a aVar) {
        this.c.execute(aVar);
    }

    public final void q(y0s y0sVar) {
        ise.l(y0sVar);
        synchronized (this.e) {
            for (int i = 0; i < this.e.size(); i++) {
                try {
                    if (y0sVar.equals(this.e.get(i).first)) {
                        Log.w(this.a, "OnEventListener already registered.");
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            zzd zzdVar = new zzd(y0sVar);
            this.e.add(new Pair<>(y0sVar, zzdVar));
            if (this.i != null) {
                try {
                    this.i.registerOnMeasurementEventListener(zzdVar);
                    return;
                } catch (BadParcelableException | NetworkOnMainThreadException | RemoteException | IllegalArgumentException | IllegalStateException | NullPointerException | SecurityException | UnsupportedOperationException unused) {
                    Log.w(this.a, "Failed to register event listener on calling thread. Trying again on the dynamite thread.");
                }
            }
            m(new r(this, zzdVar));
        }
    }

    public final void r(Exception exc, boolean z, boolean z2) {
        zzdn zzdnVar;
        Exception exc2;
        this.g |= z;
        if (z) {
            Log.w(this.a, "Data collection startup failed. No data will be collected.", exc);
            return;
        }
        if (z2) {
            zzdnVar = this;
            exc2 = exc;
            zzdnVar.i(5, "Error with data collection. Data lost.", exc2, null, null);
        } else {
            zzdnVar = this;
            exc2 = exc;
        }
        Log.w(zzdnVar.a, "Error with data collection. Data lost.", exc2);
    }

    public final void s(@NonNull String str, Bundle bundle) {
        u(null, str, bundle, false, true, null);
    }

    public final void t(String str, String str2, Bundle bundle) {
        m(new c(this, str, str2, bundle));
    }

    public final void u(String str, String str2, Bundle bundle, boolean z, boolean z2, Long l) {
        m(new t(this, l, str, str2, bundle, z, z2));
    }

    public final void v(String str, String str2, Object obj, boolean z) {
        m(new com.google.android.gms.internal.measurement.a(this, str, str2, obj, z));
    }

    public final void w(boolean z) {
        m(new q(this, z));
    }

    public final ki0 y() {
        return this.d;
    }
}
