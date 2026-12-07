package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.GuardedBy;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Size;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.gms.internal.wear_companion.zzfjs;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public final class ras extends nlr {
    public volatile was c;
    public volatile was d;

    @VisibleForTesting
    public was e;
    public final Map<Activity, was> f;

    @GuardedBy("activityLock")
    public Activity g;

    @GuardedBy("activityLock")
    public volatile boolean h;
    public volatile was i;
    public was j;

    @GuardedBy("activityLock")
    public boolean k;
    public final Object l;

    public ras(bur burVar) {
        super(burVar);
        this.l = new Object();
        this.f = new ConcurrentHashMap();
    }

    public static /* synthetic */ void E(ras rasVar, Bundle bundle, was wasVar, was wasVar2, long j) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (bundle != null) {
            bundle.remove("screen_name");
            bundle.remove("screen_class");
        }
        rasVar.I(wasVar, wasVar2, j, true, rasVar.f().A(null, "screen_view", bundle, null, false));
    }

    @MainThread
    public final void A(Activity activity, Bundle bundle) {
        Bundle bundle2;
        if (!b().O() || bundle == null || (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) == null) {
            return;
        }
        this.f.put(activity, new was(bundle2.getString("name"), bundle2.getString("referrer_name"), bundle2.getLong("id")));
    }

    @MainThread
    public final void B(Activity activity, was wasVar, boolean z) throws IllegalStateException {
        was wasVar2;
        was wasVar3 = this.c == null ? this.d : this.c;
        if (wasVar.b == null) {
            wasVar2 = new was(wasVar.a, activity != null ? y(activity.getClass(), "Activity") : null, wasVar.c, wasVar.e, wasVar.f);
        } else {
            wasVar2 = wasVar;
        }
        this.d = this.c;
        this.c = wasVar2;
        zzl().y(new abs(this, wasVar2, wasVar3, zzb().elapsedRealtime(), z));
    }

    @Deprecated
    public final void C(@NonNull Activity activity, @Size(max = 36, min = 1) String str, @Size(max = 36, min = 1) String str2) throws IllegalStateException {
        if (!b().O()) {
            zzj().H().a("setCurrentScreen cannot be called while screen reporting is disabled.");
            return;
        }
        was wasVar = this.c;
        if (wasVar == null) {
            zzj().H().a("setCurrentScreen cannot be called while no activity active");
            return;
        }
        if (this.f.get(activity) == null) {
            zzj().H().a("setCurrentScreen must be called with an activity in the activity lifecycle");
            return;
        }
        if (str2 == null) {
            str2 = y(activity.getClass(), "Activity");
        }
        boolean zEquals = Objects.equals(wasVar.b, str2);
        boolean zEquals2 = Objects.equals(wasVar.a, str);
        if (zEquals && zEquals2) {
            zzj().H().a("setCurrentScreen cannot be called with the same class and name");
            return;
        }
        if (str != null && (str.length() <= 0 || str.length() > b().m(null, false))) {
            zzj().H().b("Invalid screen name length in setCurrentScreen. Length", Integer.valueOf(str.length()));
            return;
        }
        if (str2 != null && (str2.length() <= 0 || str2.length() > b().m(null, false))) {
            zzj().H().b("Invalid class name length in setCurrentScreen. Length", Integer.valueOf(str2.length()));
            return;
        }
        zzj().F().c("Setting current screen to name, class", str == null ? AbstractJsonLexerKt.NULL : str, str2);
        was wasVar2 = new was(str, str2, f().M0());
        this.f.put(activity, wasVar2);
        B(activity, wasVar2, true);
    }

    public final void D(Bundle bundle, long j) {
        String str;
        synchronized (this.l) {
            try {
                if (!this.k) {
                    zzj().H().a("Cannot log screen view event when the app is in the background.");
                    return;
                }
                String strY = null;
                if (bundle != null) {
                    String string = bundle.getString("screen_name");
                    if (string != null && (string.length() <= 0 || string.length() > b().m(null, false))) {
                        zzj().H().b("Invalid screen name length for screen view. Length", Integer.valueOf(string.length()));
                        return;
                    }
                    String string2 = bundle.getString("screen_class");
                    if (string2 != null && (string2.length() <= 0 || string2.length() > b().m(null, false))) {
                        zzj().H().b("Invalid screen class length for screen view. Length", Integer.valueOf(string2.length()));
                        return;
                    } else {
                        strY = string2;
                        str = string;
                    }
                } else {
                    str = null;
                }
                if (strY == null) {
                    Activity activity = this.g;
                    strY = activity != null ? y(activity.getClass(), "Activity") : "Activity";
                }
                String str2 = strY;
                was wasVar = this.c;
                if (this.h && wasVar != null) {
                    this.h = false;
                    boolean zEquals = Objects.equals(wasVar.b, str2);
                    boolean zEquals2 = Objects.equals(wasVar.a, str);
                    if (zEquals && zEquals2) {
                        zzj().H().a("Ignoring call to log screen view event with duplicate parameters.");
                        return;
                    }
                }
                zzj().F().c("Logging screen view with name, class", str == null ? AbstractJsonLexerKt.NULL : str, str2 == null ? AbstractJsonLexerKt.NULL : str2);
                was wasVar2 = this.c == null ? this.d : this.c;
                was wasVar3 = new was(str, str2, f().M0(), true, j);
                this.c = wasVar3;
                this.d = wasVar2;
                this.i = wasVar3;
                zzl().y(new ebs(this, bundle, wasVar3, wasVar2, zzb().elapsedRealtime()));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00ae  */
    @WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I(was wasVar, was wasVar2, long j, boolean z, Bundle bundle) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        i();
        boolean z2 = false;
        boolean z3 = (wasVar2 != null && wasVar2.c == wasVar.c && Objects.equals(wasVar2.b, wasVar.b) && Objects.equals(wasVar2.a, wasVar.a)) ? false : true;
        if (z && this.e != null) {
            z2 = true;
        }
        if (z3) {
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            lns.S(wasVar, bundle2, true);
            if (wasVar2 != null) {
                String str = wasVar2.a;
                if (str != null) {
                    bundle2.putString("_pn", str);
                }
                String str2 = wasVar2.b;
                if (str2 != null) {
                    bundle2.putString("_pc", str2);
                }
                bundle2.putLong("_pi", wasVar2.c);
            }
            if (z2) {
                long jA = p().f.a(j);
                if (jA > 0) {
                    f().H(bundle2, jA);
                }
            }
            if (!b().O()) {
                bundle2.putLong("_mst", 1L);
            }
            String str3 = wasVar.e ? zzfjs.zzaA : "auto";
            long jCurrentTimeMillis = zzb().currentTimeMillis();
            if (wasVar.e) {
                long j2 = wasVar.f;
                long j3 = j2 != 0 ? j2 : jCurrentTimeMillis;
                m().Y(str3, "_vs", j3, bundle2);
            }
        }
        if (z2) {
            J(this.e, true, j);
        }
        this.e = wasVar;
        if (wasVar.e) {
            this.j = wasVar;
        }
        o().H(wasVar);
    }

    @WorkerThread
    public final void J(was wasVar, boolean z, long j) {
        j().q(zzb().elapsedRealtime());
        if (!p().z(wasVar != null && wasVar.d, z, j) || wasVar == null) {
            return;
        }
        wasVar.d = false;
    }

    public final was K() {
        return this.c;
    }

    @MainThread
    public final void L(Activity activity) throws IllegalStateException {
        synchronized (this.l) {
            this.k = false;
            this.h = true;
        }
        long jElapsedRealtime = zzb().elapsedRealtime();
        if (!b().O()) {
            this.c = null;
            zzl().y(new ibs(this, jElapsedRealtime));
        } else {
            was wasVarO = O(activity);
            this.d = this.c;
            this.c = null;
            zzl().y(new wbs(this, wasVarO, jElapsedRealtime));
        }
    }

    @MainThread
    public final void M(Activity activity, Bundle bundle) {
        was wasVar;
        if (!b().O() || bundle == null || (wasVar = this.f.get(activity)) == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong("id", wasVar.c);
        bundle2.putString("name", wasVar.a);
        bundle2.putString("referrer_name", wasVar.b);
        bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
    }

    @MainThread
    public final void N(Activity activity) throws IllegalStateException {
        synchronized (this.l) {
            this.k = true;
            if (activity != this.g) {
                synchronized (this.l) {
                    this.g = activity;
                    this.h = false;
                }
                if (b().O()) {
                    this.i = null;
                    zzl().y(new rbs(this));
                }
            }
        }
        if (!b().O()) {
            this.c = this.i;
            zzl().y(new mbs(this));
        } else {
            B(activity, O(activity), false);
            chq chqVarJ = j();
            chqVarJ.zzl().y(new aar(chqVarJ, chqVarJ.zzb().elapsedRealtime()));
        }
    }

    @MainThread
    public final was O(@NonNull Activity activity) {
        ise.l(activity);
        was wasVar = this.f.get(activity);
        if (wasVar == null) {
            was wasVar2 = new was(null, y(activity.getClass(), "Activity"), f().M0());
            this.f.put(activity, wasVar2);
            wasVar = wasVar2;
        }
        return this.i != null ? this.i : wasVar;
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
    public final /* bridge */ /* synthetic */ com.google.android.gms.measurement.internal.c k() {
        return super.k();
    }

    @Override // com.oplus.aiunit.vision.p4r
    public final /* bridge */ /* synthetic */ wjr l() {
        return super.l();
    }

    @Override // com.oplus.aiunit.vision.p4r
    public final /* bridge */ /* synthetic */ com.google.android.gms.measurement.internal.h m() {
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

    @Override // com.oplus.aiunit.vision.nlr
    public final boolean v() {
        return false;
    }

    @WorkerThread
    public final was x(boolean z) {
        q();
        i();
        if (!z) {
            return this.e;
        }
        was wasVar = this.e;
        return wasVar != null ? wasVar : this.j;
    }

    @VisibleForTesting
    public final String y(Class<?> cls, String str) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            return str;
        }
        String[] strArrSplit = canonicalName.split("\\.");
        String str2 = strArrSplit.length > 0 ? strArrSplit[strArrSplit.length - 1] : "";
        return str2.length() > b().m(null, false) ? str2.substring(0, b().m(null, false)) : str2;
    }

    @MainThread
    public final void z(Activity activity) {
        synchronized (this.l) {
            try {
                if (activity == this.g) {
                    this.g = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (b().O()) {
            this.f.remove(activity);
        }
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
