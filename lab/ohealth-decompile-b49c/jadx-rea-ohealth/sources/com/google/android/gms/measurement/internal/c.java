package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.gms.measurement.internal.zzin;
import com.oplus.aiunit.vision.aor;
import com.oplus.aiunit.vision.arq;
import com.oplus.aiunit.vision.ats;
import com.oplus.aiunit.vision.bkq;
import com.oplus.aiunit.vision.btr;
import com.oplus.aiunit.vision.bur;
import com.oplus.aiunit.vision.chq;
import com.oplus.aiunit.vision.cuq;
import com.oplus.aiunit.vision.ems;
import com.oplus.aiunit.vision.fkq;
import com.oplus.aiunit.vision.hkr;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.lns;
import com.oplus.aiunit.vision.nkr;
import com.oplus.aiunit.vision.nlr;
import com.oplus.aiunit.vision.nls;
import com.oplus.aiunit.vision.ntr;
import com.oplus.aiunit.vision.ras;
import com.oplus.aiunit.vision.ror;
import com.oplus.aiunit.vision.srs;
import com.oplus.aiunit.vision.wis;
import com.oplus.aiunit.vision.wjr;
import com.oplus.aiunit.vision.xca;
import com.oplus.aiunit.vision.xcs;
import com.oplus.aiunit.vision.y93;
import java.lang.reflect.InvocationTargetException;
import java.math.BigInteger;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public final class c extends nlr {
    public String c;
    public String d;
    public int e;
    public String f;
    public long g;
    public long h;
    public List<String> i;
    public String j;
    public int k;
    public String l;
    public String m;
    public String n;
    public long o;
    public String p;

    public c(bur burVar, long j) {
        super(burVar);
        this.o = 0L;
        this.p = null;
        this.h = j;
    }

    @VisibleForTesting
    @WorkerThread
    private final String E() throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        if (ats.a() && b().o(cuq.o0)) {
            zzj().F().a("Disabled IID for tests.");
            return null;
        }
        try {
            Class<?> clsLoadClass = zza().getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics");
            if (clsLoadClass == null) {
                return null;
            }
            try {
                Object objInvoke = clsLoadClass.getDeclaredMethod("getInstance", Context.class).invoke(null, zza());
                if (objInvoke == null) {
                    return null;
                }
                try {
                    return (String) clsLoadClass.getDeclaredMethod("getFirebaseInstanceId", null).invoke(objInvoke, null);
                } catch (Exception unused) {
                    zzj().H().a("Failed to retrieve Firebase Instance Id");
                    return null;
                }
            } catch (Exception unused2) {
                zzj().I().a("Failed to obtain Firebase Analytics instance");
                return null;
            }
        } catch (ClassNotFoundException unused3) {
        }
    }

    @WorkerThread
    public final String A() {
        q();
        ise.l(this.c);
        return this.c;
    }

    @WorkerThread
    public final String B() {
        i();
        q();
        ise.l(this.l);
        return this.l;
    }

    @WorkerThread
    public final List<String> C() {
        return this.i;
    }

    @WorkerThread
    public final void D() {
        String str;
        i();
        if (e().H().m(zzin.zza.ANALYTICS_STORAGE)) {
            byte[] bArr = new byte[16];
            f().R0().nextBytes(bArr);
            str = String.format(Locale.US, "%032x", new BigInteger(1, bArr));
        } else {
            zzj().A().a("Analytics Storage consent is not granted");
            str = null;
        }
        zzj().A().a(String.format("Resetting session stitching token to %s", str == null ? AbstractJsonLexerKt.NULL : "not null"));
        this.n = str;
        this.o = zzb().currentTimeMillis();
    }

    public final boolean F(String str) {
        String str2 = this.p;
        boolean z = (str2 == null || str2.equals(str)) ? false : true;
        this.p = str;
        return z;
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

    @Override // com.oplus.aiunit.vision.p4r, com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ void g() {
        super.g();
    }

    @Override // com.oplus.aiunit.vision.p4r, com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ void h() {
        super.h();
    }

    @Override // com.oplus.aiunit.vision.p4r, com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ void i() {
        super.i();
    }

    @Override // com.oplus.aiunit.vision.p4r
    public final /* bridge */ /* synthetic */ chq j() {
        return super.j();
    }

    @Override // com.oplus.aiunit.vision.p4r
    public final /* bridge */ /* synthetic */ c k() {
        return super.k();
    }

    @Override // com.oplus.aiunit.vision.p4r
    public final /* bridge */ /* synthetic */ wjr l() {
        return super.l();
    }

    @Override // com.oplus.aiunit.vision.p4r
    public final /* bridge */ /* synthetic */ h m() {
        return super.m();
    }

    @Override // com.oplus.aiunit.vision.p4r
    public final /* bridge */ /* synthetic */ ras n() {
        return super.n();
    }

    @Override // com.oplus.aiunit.vision.p4r
    public final /* bridge */ /* synthetic */ xcs o() {
        return super.o();
    }

    @Override // com.oplus.aiunit.vision.p4r
    public final /* bridge */ /* synthetic */ wis p() {
        return super.p();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0190 A[Catch: IllegalStateException -> 0x01a8, TryCatch #3 {IllegalStateException -> 0x01a8, blocks: (B:49:0x016b, B:53:0x0188, B:55:0x0190, B:59:0x01ac, B:61:0x01c0, B:63:0x01c5, B:62:0x01c3), top: B:89:0x016b }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01ac A[Catch: IllegalStateException -> 0x01a8, TryCatch #3 {IllegalStateException -> 0x01a8, blocks: (B:49:0x016b, B:53:0x0188, B:55:0x0190, B:59:0x01ac, B:61:0x01c0, B:63:0x01c5, B:62:0x01c3), top: B:89:0x016b }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0229  */
    @Override // com.oplus.aiunit.vision.nlr
    @WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t() throws Resources.NotFoundException, PackageManager.NameNotFoundException {
        String str;
        Object[] objArr;
        int iS;
        boolean z;
        List<String> listE;
        String strB;
        String packageName = zza().getPackageName();
        PackageManager packageManager = zza().getPackageManager();
        String str2 = "";
        String installerPackageName = "unknown";
        String str3 = "Unknown";
        int i = Integer.MIN_VALUE;
        if (packageManager == null) {
            zzj().B().b("PackageManager is null, app identity information might be inaccurate. appId", nkr.q(packageName));
        } else {
            try {
                installerPackageName = packageManager.getInstallerPackageName(packageName);
            } catch (IllegalArgumentException unused) {
                zzj().B().b("Error retrieving app installer package name. appId", nkr.q(packageName));
            }
            if (installerPackageName == null) {
                installerPackageName = "manual_install";
            } else if ("com.android.vending".equals(installerPackageName)) {
                installerPackageName = "";
            }
            try {
                PackageInfo packageInfo = packageManager.getPackageInfo(zza().getPackageName(), 0);
                if (packageInfo != null) {
                    CharSequence applicationLabel = packageManager.getApplicationLabel(packageInfo.applicationInfo);
                    String string = !TextUtils.isEmpty(applicationLabel) ? applicationLabel.toString() : "Unknown";
                    try {
                        str3 = packageInfo.versionName;
                        i = packageInfo.versionCode;
                    } catch (PackageManager.NameNotFoundException unused2) {
                        str = str3;
                        str3 = string;
                        zzj().B().c("Error retrieving package info. appId, appName", nkr.q(packageName), str3);
                        str3 = str;
                        this.c = packageName;
                        this.f = installerPackageName;
                        this.d = str3;
                        this.e = i;
                        this.g = 0L;
                        if (TextUtils.isEmpty(this.a.H())) {
                        }
                        iS = this.a.s();
                        switch (iS) {
                        }
                        if (iS == 0) {
                        }
                        this.l = "";
                        this.m = "";
                        if (objArr != false) {
                        }
                        strB = new btr(zza(), this.a.K()).b("google_app_id");
                        if (TextUtils.isEmpty(strB)) {
                        }
                        this.l = str2;
                        if (!TextUtils.isEmpty(strB)) {
                        }
                        if (z) {
                        }
                        this.i = null;
                        listE = b().E("analytics.safelisted_events");
                        if (listE == null) {
                        }
                        if (packageManager == null) {
                        }
                    }
                }
            } catch (PackageManager.NameNotFoundException unused3) {
                str = "Unknown";
            }
        }
        this.c = packageName;
        this.f = installerPackageName;
        this.d = str3;
        this.e = i;
        this.g = 0L;
        objArr = TextUtils.isEmpty(this.a.H()) && "am".equals(this.a.I());
        iS = this.a.s();
        switch (iS) {
            case 0:
                zzj().F().a("App measurement collection enabled");
                break;
            case 1:
                zzj().E().a("App measurement deactivated via the manifest");
                break;
            case 2:
                zzj().F().a("App measurement deactivated via the init parameters");
                break;
            case 3:
                zzj().E().a("App measurement disabled by setAnalyticsCollectionEnabled(false)");
                break;
            case 4:
                zzj().E().a("App measurement disabled via the manifest");
                break;
            case 5:
                zzj().F().a("App measurement disabled via the init parameters");
                break;
            case 6:
                zzj().H().a("App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics");
                break;
            case 7:
                zzj().E().a("App measurement disabled via the global data collection setting");
                break;
            case 8:
                zzj().E().a("App measurement disabled due to denied storage consent");
                break;
            default:
                zzj().E().a("App measurement disabled");
                zzj().D().a("Invalid scion state in identity");
                break;
        }
        z = iS == 0;
        this.l = "";
        this.m = "";
        if (objArr != false) {
            this.m = this.a.H();
        }
        try {
            strB = new btr(zza(), this.a.K()).b("google_app_id");
            if (TextUtils.isEmpty(strB)) {
                str2 = strB;
            }
            this.l = str2;
            if (!TextUtils.isEmpty(strB)) {
                this.m = new btr(zza(), this.a.K()).b("admob_app_id");
            }
            if (z) {
                zzj().F().c("App measurement enabled for app package, google app id", this.c, TextUtils.isEmpty(this.l) ? this.m : this.l);
            }
        } catch (IllegalStateException e) {
            zzj().B().c("Fetching Google App Id failed with exception. appId", nkr.q(packageName), e);
        }
        this.i = null;
        listE = b().E("analytics.safelisted_events");
        if (listE == null) {
            this.i = listE;
        } else if (listE.isEmpty()) {
            zzj().H().a("Safelisted event list is empty. Ignoring");
        } else {
            Iterator<String> it = listE.iterator();
            while (it.hasNext()) {
                if (!f().r0("safelisted event", it.next())) {
                }
            }
            this.i = listE;
        }
        if (packageManager == null) {
            this.k = xca.a(zza()) ? 1 : 0;
        } else {
            this.k = 0;
        }
    }

    @Override // com.oplus.aiunit.vision.nlr
    public final boolean v() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0208  */
    @WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zzn w(String str) {
        String str2;
        String str3;
        String str4;
        int iT0;
        i();
        String strA = A();
        String strB = B();
        q();
        String str5 = this.d;
        long jY = y();
        q();
        ise.l(this.f);
        String str6 = this.f;
        q();
        i();
        if (this.g == 0) {
            this.g = this.a.G().u(zza(), zza().getPackageName());
        }
        long j = this.g;
        boolean zK = this.a.k();
        boolean z = !e().t;
        i();
        String strE = !this.a.k() ? null : E();
        bur burVar = this.a;
        long jA = burVar.A().g.a();
        long jMin = jA == 0 ? burVar.H : Math.min(burVar.H, jA);
        int iX = x();
        boolean zN = b().N();
        ror rorVarE = e();
        rorVarE.i();
        long j2 = jMin;
        boolean z2 = rorVarE.E().getBoolean("deferred_analytics_collection", false);
        String strZ = z();
        Boolean boolValueOf = b().z("google_analytics_default_allow_ad_personalization_signals") == null ? null : Boolean.valueOf(!r12.booleanValue());
        long j3 = this.h;
        List<String> list = this.i;
        String strZ2 = e().H().z();
        if (this.j == null) {
            this.j = f().P0();
        }
        String str7 = this.j;
        if (ems.a()) {
            str2 = str7;
            str3 = strZ2;
            if (b().o(cuq.c1) && !e().H().m(zzin.zza.ANALYTICS_STORAGE)) {
                str4 = null;
            }
            Boolean boolZ = b().z("google_analytics_sgtm_upload_enabled");
            boolean zBooleanValue = boolZ != null ? false : boolZ.booleanValue();
            long jU0 = f().u0(A());
            int iB = e().H().b();
            String strJ = e().G().j();
            if (srs.a() || !b().o(cuq.D0)) {
                iT0 = 0;
            } else {
                f();
                iT0 = lns.t0();
            }
            return new zzn(strA, strB, str5, jY, str6, 95001L, j, str, zK, z, strE, 0L, j2, iX, zN, z2, strZ, boolValueOf, j3, list, (String) null, str3, str2, str4, zBooleanValue, jU0, iB, strJ, iT0, (srs.a() || !b().o(cuq.D0)) ? 0L : f().F0(), b().M(), (nls.a() || !b().o(cuq.Y0)) ? "" : new aor(b().x("google_analytics_default_allow_ad_personalization_signals")).c());
        }
        str2 = str7;
        str3 = strZ2;
        i();
        if (this.o != 0) {
            long jCurrentTimeMillis = zzb().currentTimeMillis() - this.o;
            if (this.n != null && jCurrentTimeMillis > 86400000 && this.p == null) {
                D();
            }
        }
        if (this.n == null) {
            D();
        }
        str4 = this.n;
        Boolean boolZ2 = b().z("google_analytics_sgtm_upload_enabled");
        boolean zBooleanValue2 = boolZ2 != null ? false : boolZ2.booleanValue();
        long jU02 = f().u0(A());
        int iB2 = e().H().b();
        String strJ2 = e().G().j();
        if (srs.a()) {
            iT0 = 0;
        }
        return new zzn(strA, strB, str5, jY, str6, 95001L, j, str, zK, z, strE, 0L, j2, iX, zN, z2, strZ, boolValueOf, j3, list, (String) null, str3, str2, str4, zBooleanValue2, jU02, iB2, strJ2, iT0, (srs.a() || !b().o(cuq.D0)) ? 0L : f().F0(), b().M(), (nls.a() || !b().o(cuq.Y0)) ? "" : new aor(b().x("google_analytics_default_allow_ad_personalization_signals")).c());
    }

    @WorkerThread
    public final int x() {
        q();
        return this.k;
    }

    @WorkerThread
    public final int y() {
        q();
        return this.e;
    }

    @WorkerThread
    public final String z() {
        q();
        return this.m;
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
