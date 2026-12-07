package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Size;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.gms.measurement.internal.zziq;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes3.dex */
public final class fkq extends fzr {
    public Boolean b;
    public String c;
    public elq d;
    public Boolean e;

    public fkq(bur burVar) {
        super(burVar);
        this.d = new elq() { // from class: com.oplus.aiunit.vision.wlq
            @Override // com.oplus.aiunit.vision.elq
            public final String a(String str, String str2) {
                return null;
            }
        };
    }

    public static long D() {
        return cuq.e.a(null).longValue();
    }

    public static long J() {
        return cuq.E.a(null).longValue();
    }

    private final String a(String str, String str2) {
        try {
            String str3 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
            ise.l(str3);
            return str3;
        } catch (ClassNotFoundException e) {
            zzj().B().b("Could not find SystemProperties class", e);
            return str2;
        } catch (IllegalAccessException e2) {
            zzj().B().b("Could not access SystemProperties.get()", e2);
            return str2;
        } catch (NoSuchMethodException e3) {
            zzj().B().b("Could not find SystemProperties.get() method", e3);
            return str2;
        } catch (InvocationTargetException e4) {
            zzj().B().b("SystemProperties.get() threw an exception", e4);
            return str2;
        }
    }

    @WorkerThread
    public final boolean A(String str, djr<Boolean> djrVar) {
        if (str == null) {
            return djrVar.a(null).booleanValue();
        }
        String strA = this.d.a(str, djrVar.b());
        return TextUtils.isEmpty(strA) ? djrVar.a(null).booleanValue() : djrVar.a(Boolean.valueOf("1".equals(strA))).booleanValue();
    }

    public final int B() {
        return f().X(201500000, true) ? 100 : 25;
    }

    @WorkerThread
    public final String C(String str) {
        return w(str, cuq.M);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x002b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @VisibleForTesting
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<String> E(@Size(min = 1) String str) throws Resources.NotFoundException {
        Integer numValueOf;
        ise.f(str);
        Bundle bundleS = S();
        if (bundleS != null) {
            if (bundleS.containsKey(str)) {
                numValueOf = Integer.valueOf(bundleS.getInt(str));
            }
            if (numValueOf != null) {
                return null;
            }
            try {
                String[] stringArray = zza().getResources().getStringArray(numValueOf.intValue());
                if (stringArray == null) {
                    return null;
                }
                return Arrays.asList(stringArray);
            } catch (Resources.NotFoundException e) {
                this.zzj().B().b("Failed to load string array from metadata: resource not found", e);
                return null;
            }
        }
        zzj().B().a("Failed to load metadata: Metadata bundle is null");
        numValueOf = null;
        if (numValueOf != null) {
        }
    }

    public final void F(String str) {
        this.c = str;
    }

    @WorkerThread
    public final boolean G(String str) {
        return A(str, cuq.L);
    }

    public final boolean H(String str) {
        return "1".equals(this.d.a(str, "gaia_collection_enabled"));
    }

    public final boolean I(String str) {
        return "1".equals(this.d.a(str, "measurement.event_sampling_enabled"));
    }

    public final String K() {
        return a("debug.firebase.analytics.app", "");
    }

    public final String L() {
        return a("debug.deferred.deeplink", "");
    }

    public final String M() {
        return this.c;
    }

    public final boolean N() {
        Boolean boolZ = z("google_analytics_adid_collection_enabled");
        return boolZ == null || boolZ.booleanValue();
    }

    public final boolean O() {
        Boolean boolZ = z("google_analytics_automatic_screen_reporting_enabled");
        return boolZ == null || boolZ.booleanValue();
    }

    public final boolean P() {
        Boolean boolZ = z("firebase_analytics_collection_deactivated");
        return boolZ != null && boolZ.booleanValue();
    }

    @WorkerThread
    public final boolean Q() {
        if (this.b == null) {
            Boolean boolZ = z("app_measurement_lite");
            this.b = boolZ;
            if (boolZ == null) {
                this.b = Boolean.FALSE;
            }
        }
        return this.b.booleanValue() || !this.a.o();
    }

    public final boolean R() {
        if (this.e == null) {
            synchronized (this) {
                try {
                    if (this.e == null) {
                        ApplicationInfo applicationInfo = zza().getApplicationInfo();
                        String strA = d0f.a();
                        if (applicationInfo != null) {
                            String str = applicationInfo.processName;
                            this.e = Boolean.valueOf(str != null && str.equals(strA));
                        }
                        if (this.e == null) {
                            this.e = Boolean.TRUE;
                            zzj().B().a("My process not in the list of running processes");
                        }
                    }
                } finally {
                }
            }
        }
        return this.e.booleanValue();
    }

    @VisibleForTesting
    public final Bundle S() {
        try {
            if (zza().getPackageManager() == null) {
                zzj().B().a("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo applicationInfoC = gwp.a(zza()).c(zza().getPackageName(), 128);
            if (applicationInfoC != null) {
                return applicationInfoC.metaData;
            }
            zzj().B().a("Failed to load metadata: ApplicationInfo is null");
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            zzj().B().b("Failed to load metadata: Package name not found", e);
            return null;
        }
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ fkq b() {
        return super.b();
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ arq c() {
        return super.c();
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ hkr d() {
        return super.d();
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ ror e() {
        return super.e();
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ lns f() {
        return super.f();
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ void g() {
        super.g();
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ void h() {
        super.h();
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ void i() {
        super.i();
    }

    @WorkerThread
    public final double j(String str, djr<Double> djrVar) {
        if (str == null) {
            return djrVar.a(null).doubleValue();
        }
        String strA = this.d.a(str, djrVar.b());
        if (TextUtils.isEmpty(strA)) {
            return djrVar.a(null).doubleValue();
        }
        try {
            return djrVar.a(Double.valueOf(Double.parseDouble(strA))).doubleValue();
        } catch (NumberFormatException unused) {
            return djrVar.a(null).doubleValue();
        }
    }

    public final int k(@Size(min = 1) String str) {
        return l(str, cuq.I, 500, 2000);
    }

    @WorkerThread
    public final int l(String str, djr<Integer> djrVar, int i, int i2) {
        return Math.max(Math.min(q(str, djrVar), i2), i);
    }

    public final int m(String str, boolean z) {
        if (!bqs.a() || !b().A(null, cuq.T0)) {
            return 100;
        }
        if (z) {
            return l(str, cuq.S, 100, 500);
        }
        return 500;
    }

    public final void n(elq elqVar) {
        this.d = elqVar;
    }

    public final boolean o(djr<Boolean> djrVar) {
        return A(null, djrVar);
    }

    public final int p(@Size(min = 1) String str) {
        return l(str, cuq.J, 25, 100);
    }

    @WorkerThread
    public final int q(String str, djr<Integer> djrVar) {
        if (str == null) {
            return djrVar.a(null).intValue();
        }
        String strA = this.d.a(str, djrVar.b());
        if (TextUtils.isEmpty(strA)) {
            return djrVar.a(null).intValue();
        }
        try {
            return djrVar.a(Integer.valueOf(Integer.parseInt(strA))).intValue();
        } catch (NumberFormatException unused) {
            return djrVar.a(null).intValue();
        }
    }

    public final int r(String str, boolean z) {
        return Math.max(m(str, z), 256);
    }

    public final int s() {
        return (dqs.a() && b().A(null, cuq.A0) && f().X(231100000, true)) ? 35 : 0;
    }

    @WorkerThread
    public final int t(@Size(min = 1) String str) {
        return q(str, cuq.p);
    }

    @WorkerThread
    public final long u(String str, djr<Long> djrVar) {
        if (str == null) {
            return djrVar.a(null).longValue();
        }
        String strA = this.d.a(str, djrVar.b());
        if (TextUtils.isEmpty(strA)) {
            return djrVar.a(null).longValue();
        }
        try {
            return djrVar.a(Long.valueOf(Long.parseLong(strA))).longValue();
        } catch (NumberFormatException unused) {
            return djrVar.a(null).longValue();
        }
    }

    @WorkerThread
    public final long v(String str) {
        return u(str, cuq.b);
    }

    @WorkerThread
    public final String w(String str, djr<String> djrVar) {
        return str == null ? djrVar.a(null) : djrVar.a(this.d.a(str, djrVar.b()));
    }

    public final zziq x(String str) {
        Object obj;
        ise.f(str);
        Bundle bundleS = S();
        if (bundleS == null) {
            zzj().B().a("Failed to load metadata: Metadata bundle is null");
            obj = null;
        } else {
            obj = bundleS.get(str);
        }
        if (obj == null) {
            return zziq.UNINITIALIZED;
        }
        if (Boolean.TRUE.equals(obj)) {
            return zziq.GRANTED;
        }
        if (Boolean.FALSE.equals(obj)) {
            return zziq.DENIED;
        }
        if ("default".equals(obj)) {
            return zziq.DEFAULT;
        }
        zzj().G().b("Invalid manifest metadata for", str);
        return zziq.UNINITIALIZED;
    }

    public final boolean y(String str, djr<Boolean> djrVar) {
        return A(str, djrVar);
    }

    @VisibleForTesting
    public final Boolean z(@Size(min = 1) String str) {
        ise.f(str);
        Bundle bundleS = S();
        if (bundleS == null) {
            zzj().B().a("Failed to load metadata: Metadata bundle is null");
            return null;
        }
        if (bundleS.containsKey(str)) {
            return Boolean.valueOf(bundleS.getBoolean(str));
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.fzr, com.oplus.aiunit.vision.ozr
    public final /* bridge */ /* synthetic */ Context zza() {
        return super.zza();
    }

    @Override // com.oplus.aiunit.vision.fzr, com.oplus.aiunit.vision.ozr
    public final /* bridge */ /* synthetic */ y93 zzb() {
        return super.zzb();
    }

    @Override // com.oplus.aiunit.vision.fzr, com.oplus.aiunit.vision.ozr
    public final /* bridge */ /* synthetic */ bkq zzd() {
        return super.zzd();
    }

    @Override // com.oplus.aiunit.vision.fzr, com.oplus.aiunit.vision.ozr
    public final /* bridge */ /* synthetic */ nkr zzj() {
        return super.zzj();
    }

    @Override // com.oplus.aiunit.vision.fzr, com.oplus.aiunit.vision.ozr
    public final /* bridge */ /* synthetic */ ntr zzl() {
        return super.zzl();
    }
}
