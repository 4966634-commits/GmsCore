package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import androidx.camera.video.AudioStats;
import androidx.core.os.ConfigurationCompat;
import androidx.core.os.LocaleListCompat;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.mlkit_vision_barcode.zzbw;
import com.google.android.gms.internal.mlkit_vision_barcode.zzcs;
import com.google.android.gms.internal.mlkit_vision_barcode.zzcu;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrc;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public final class s4t {

    @Nullable
    public static zzcs k;
    public static final zzcu l = zzcu.zzc("optional-module-barcode", "com.google.android.gms.vision.barcode");
    public final String a;
    public final String b;
    public final i4t c;
    public final hfi d;
    public final nkm e;
    public final nkm f;
    public final String g;
    public final int h;
    public final Map i = new HashMap();
    public final Map j = new HashMap();

    public s4t(Context context, final hfi hfiVar, i4t i4tVar, String str) {
        this.a = context.getPackageName();
        this.b = vj3.a(context);
        this.d = hfiVar;
        this.c = i4tVar;
        u5t.a();
        this.g = str;
        this.e = com.google.mlkit.common.sdkinternal.a.a().b(new Callable() { // from class: com.oplus.aiunit.vision.o4t
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.i.b();
            }
        });
        com.google.mlkit.common.sdkinternal.a aVarA = com.google.mlkit.common.sdkinternal.a.a();
        Objects.requireNonNull(hfiVar);
        this.f = aVarA.b(new Callable() { // from class: com.oplus.aiunit.vision.p4t
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return hfiVar.a();
            }
        });
        zzcu zzcuVar = l;
        this.h = zzcuVar.containsKey(str) ? DynamiteModule.c(context, (String) zzcuVar.get(str)) : -1;
    }

    @VisibleForTesting
    public static long a(List list, double d) {
        return ((Long) list.get(Math.max(((int) Math.ceil((d / 100.0d) * list.size())) - 1, 0))).longValue();
    }

    @NonNull
    public static synchronized zzcs i() {
        try {
            zzcs zzcsVar = k;
            if (zzcsVar != null) {
                return zzcsVar;
            }
            LocaleListCompat locales = ConfigurationCompat.getLocales(Resources.getSystem().getConfiguration());
            w1r w1rVar = new w1r();
            for (int i = 0; i < locales.size(); i++) {
                w1rVar.e(vj3.b(locales.get(i)));
            }
            zzcs zzcsVarG = w1rVar.g();
            k = zzcsVarG;
            return zzcsVarG;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final /* synthetic */ String b() throws Exception {
        return ita.a().b(this.g);
    }

    public final /* synthetic */ void c(h4t h4tVar, zzrc zzrcVar, String str) {
        h4tVar.c(zzrcVar);
        String strZzd = h4tVar.zzd();
        p2t p2tVar = new p2t();
        p2tVar.b(this.a);
        p2tVar.c(this.b);
        p2tVar.h(i());
        p2tVar.g(Boolean.TRUE);
        p2tVar.l(strZzd);
        p2tVar.j(str);
        p2tVar.i(this.f.p() ? (String) this.f.l() : this.d.a());
        p2tVar.d(10);
        p2tVar.k(Integer.valueOf(this.h));
        h4tVar.b(p2tVar);
        this.c.a(h4tVar);
    }

    public final void d(h4t h4tVar, zzrc zzrcVar) {
        e(h4tVar, zzrcVar, j());
    }

    public final void e(final h4t h4tVar, final zzrc zzrcVar, final String str) {
        com.google.mlkit.common.sdkinternal.a.d().execute(new Runnable() { // from class: com.oplus.aiunit.vision.m4t
            @Override // java.lang.Runnable
            public final void run() {
                this.i.c(h4tVar, zzrcVar, str);
            }
        });
    }

    @WorkerThread
    public final void f(r4t r4tVar, zzrc zzrcVar) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (k(zzrcVar, jElapsedRealtime, 30L)) {
            this.i.put(zzrcVar, Long.valueOf(jElapsedRealtime));
            e(r4tVar.zza(), zzrcVar, j());
        }
    }

    public final /* synthetic */ void g(zzrc zzrcVar, e7s e7sVar) {
        x3r x3rVar = (x3r) this.j.get(zzrcVar);
        if (x3rVar != null) {
            for (Object obj : x3rVar.zzw()) {
                ArrayList arrayList = new ArrayList(x3rVar.zze(obj));
                Collections.sort(arrayList);
                hus husVar = new hus();
                Iterator it = arrayList.iterator();
                long jLongValue = 0;
                while (it.hasNext()) {
                    jLongValue += ((Long) it.next()).longValue();
                }
                husVar.a(Long.valueOf(jLongValue / arrayList.size()));
                husVar.c(Long.valueOf(a(arrayList, 100.0d)));
                husVar.f(Long.valueOf(a(arrayList, 75.0d)));
                husVar.d(Long.valueOf(a(arrayList, 50.0d)));
                husVar.b(Long.valueOf(a(arrayList, 25.0d)));
                husVar.e(Long.valueOf(a(arrayList, AudioStats.AUDIO_AMPLITUDE_NONE)));
                e(e7sVar.a(obj, arrayList.size(), husVar.g()), zzrcVar, j());
            }
            this.j.remove(zzrcVar);
        }
    }

    public final /* synthetic */ void h(final zzrc zzrcVar, Object obj, long j, final e7s e7sVar) {
        if (!this.j.containsKey(zzrcVar)) {
            this.j.put(zzrcVar, zzbw.zzz());
        }
        ((x3r) this.j.get(zzrcVar)).zzt(obj, Long.valueOf(j));
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (k(zzrcVar, jElapsedRealtime, 30L)) {
            this.i.put(zzrcVar, Long.valueOf(jElapsedRealtime));
            com.google.mlkit.common.sdkinternal.a.d().execute(new Runnable() { // from class: com.oplus.aiunit.vision.n4t
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.g(zzrcVar, e7sVar);
                }
            });
        }
    }

    @WorkerThread
    public final String j() {
        if (this.e.p()) {
            return (String) this.e.l();
        }
        return ita.a().b(this.g);
    }

    @WorkerThread
    public final boolean k(zzrc zzrcVar, long j, long j2) {
        return this.i.get(zzrcVar) == null || j - ((Long) this.i.get(zzrcVar)).longValue() > TimeUnit.SECONDS.toMillis(30L);
    }
}
