package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import androidx.core.os.ConfigurationCompat;
import androidx.core.os.LocaleListCompat;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.mlkit_vision_common.zzii;
import com.google.android.gms.internal.mlkit_vision_common.zzio;
import com.google.android.gms.internal.mlkit_vision_common.zziv;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public final class ois {

    @Nullable
    public static com.google.android.gms.internal.mlkit_vision_common.zzp k;
    public static final com.google.android.gms.internal.mlkit_vision_common.zzr l = com.google.android.gms.internal.mlkit_vision_common.zzr.zzc("optional-module-barcode", "com.google.android.gms.vision.barcode");
    public final String a;
    public final String b;
    public final phs c;
    public final hfi d;
    public final nkm e;
    public final nkm f;
    public final String g;
    public final int h;
    public final Map i = new HashMap();
    public final Map j = new HashMap();

    public ois(Context context, final hfi hfiVar, phs phsVar, String str) {
        this.a = context.getPackageName();
        this.b = vj3.a(context);
        this.d = hfiVar;
        this.c = phsVar;
        fks.a();
        this.g = str;
        this.e = com.google.mlkit.common.sdkinternal.a.a().b(new Callable() { // from class: com.oplus.aiunit.vision.dis
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.i.a();
            }
        });
        com.google.mlkit.common.sdkinternal.a aVarA = com.google.mlkit.common.sdkinternal.a.a();
        hfiVar.getClass();
        this.f = aVarA.b(new Callable() { // from class: com.oplus.aiunit.vision.iis
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return hfiVar.a();
            }
        });
        com.google.android.gms.internal.mlkit_vision_common.zzr zzrVar = l;
        this.h = zzrVar.containsKey(str) ? DynamiteModule.c(context, (String) zzrVar.get(str)) : -1;
    }

    @NonNull
    public static synchronized com.google.android.gms.internal.mlkit_vision_common.zzp d() {
        try {
            com.google.android.gms.internal.mlkit_vision_common.zzp zzpVar = k;
            if (zzpVar != null) {
                return zzpVar;
            }
            LocaleListCompat locales = ConfigurationCompat.getLocales(Resources.getSystem().getConfiguration());
            chs chsVar = new chs();
            for (int i = 0; i < locales.size(); i++) {
                chsVar.c(vj3.b(locales.get(i)));
            }
            com.google.android.gms.internal.mlkit_vision_common.zzp zzpVarD = chsVar.d();
            k = zzpVarD;
            return zzpVarD;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final /* synthetic */ String a() throws Exception {
        return ita.a().b(this.g);
    }

    public final /* synthetic */ void b(lhs lhsVar, zziv zzivVar, String str) {
        lhsVar.b(zzivVar);
        String strZzc = lhsVar.zzc();
        qbs qbsVar = new qbs();
        qbsVar.b(this.a);
        qbsVar.c(this.b);
        qbsVar.h(d());
        qbsVar.g(Boolean.TRUE);
        qbsVar.l(strZzc);
        qbsVar.j(str);
        qbsVar.i(this.f.p() ? (String) this.f.l() : this.d.a());
        qbsVar.d(10);
        qbsVar.k(Integer.valueOf(this.h));
        lhsVar.c(qbsVar);
        this.c.a(lhsVar);
    }

    @WorkerThread
    public final void c(ujs ujsVar, final zziv zzivVar) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.i.get(zzivVar) != null && jElapsedRealtime - ((Long) this.i.get(zzivVar)).longValue() <= TimeUnit.SECONDS.toMillis(30L)) {
            return;
        }
        this.i.put(zzivVar, Long.valueOf(jElapsedRealtime));
        int i = ujsVar.a;
        int i2 = ujsVar.b;
        int i3 = ujsVar.c;
        int i4 = ujsVar.d;
        int i5 = ujsVar.e;
        long j = ujsVar.f;
        int i6 = ujsVar.g;
        xzr xzrVar = new xzr();
        xzrVar.d(i != -1 ? i != 35 ? i != 842094169 ? i != 16 ? i != 17 ? zzii.UNKNOWN_FORMAT : zzii.NV21 : zzii.NV16 : zzii.YV12 : zzii.YUV_420_888 : zzii.BITMAP);
        xzrVar.f(i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? zzio.ANDROID_MEDIA_IMAGE : zzio.FILEPATH : zzio.BYTEBUFFER : zzio.BYTEARRAY : zzio.BITMAP);
        xzrVar.c(Integer.valueOf(i3));
        xzrVar.e(Integer.valueOf(i4));
        xzrVar.g(Integer.valueOf(i5));
        xzrVar.b(Long.valueOf(j));
        xzrVar.h(Integer.valueOf(i6));
        h0s h0sVarJ = xzrVar.j();
        g1s g1sVar = new g1s();
        g1sVar.d(h0sVarJ);
        final lhs lhsVarD = sis.d(g1sVar);
        final String strB = this.e.p() ? (String) this.e.l() : ita.a().b(this.g);
        com.google.mlkit.common.sdkinternal.a.d().execute(new Runnable() { // from class: com.oplus.aiunit.vision.kis
            @Override // java.lang.Runnable
            public final void run() {
                this.i.b(lhsVarD, zzivVar, strB);
            }
        });
    }
}
