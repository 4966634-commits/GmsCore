package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.GuardedBy;
import androidx.annotation.VisibleForTesting;
import com.heytap.sporthealth.blib.Consistents;

/* loaded from: classes3.dex */
public final class nkr extends tzr {
    public char c;
    public long d;

    @GuardedBy("this")
    public String e;
    public final xkr f;
    public final xkr g;
    public final xkr h;
    public final xkr i;
    public final xkr j;
    public final xkr k;
    public final xkr l;
    public final xkr m;
    public final xkr n;

    public nkr(bur burVar) {
        super(burVar);
        this.c = (char) 0;
        this.d = -1L;
        this.f = new xkr(this, 6, false, false);
        this.g = new xkr(this, 6, true, false);
        this.h = new xkr(this, 6, false, true);
        this.i = new xkr(this, 5, false, false);
        this.j = new xkr(this, 5, true, false);
        this.k = new xkr(this, 5, false, true);
        this.l = new xkr(this, 4, false, false);
        this.m = new xkr(this, 3, false, false);
        this.n = new xkr(this, 2, false, false);
    }

    @VisibleForTesting
    private final String K() {
        String str;
        synchronized (this) {
            try {
                if (this.e == null) {
                    this.e = this.a.J() != null ? this.a.J() : "FA";
                }
                ise.l(this.e);
                str = this.e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    public static Object q(String str) {
        if (str == null) {
            return null;
        }
        return new pmr(str);
    }

    @VisibleForTesting
    public static String r(boolean z, Object obj) {
        String className;
        if (obj == null) {
            return "";
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf(((Integer) obj).intValue());
        }
        int i = 0;
        if (obj instanceof Long) {
            if (!z) {
                return String.valueOf(obj);
            }
            Long l = (Long) obj;
            if (Math.abs(l.longValue()) < 100) {
                return String.valueOf(obj);
            }
            String str = String.valueOf(obj).charAt(0) == '-' ? "-" : "";
            String strValueOf = String.valueOf(Math.abs(l.longValue()));
            return str + Math.round(Math.pow(10.0d, strValueOf.length() - 1)) + "..." + str + Math.round(Math.pow(10.0d, strValueOf.length()) - 1.0d);
        }
        if (obj instanceof Boolean) {
            return String.valueOf(obj);
        }
        if (!(obj instanceof Throwable)) {
            return obj instanceof pmr ? ((pmr) obj).a : z ? "-" : String.valueOf(obj);
        }
        Throwable th = (Throwable) obj;
        StringBuilder sb = new StringBuilder(z ? th.getClass().getName() : th.toString());
        String strZ = z(bur.class.getCanonicalName());
        StackTraceElement[] stackTrace = th.getStackTrace();
        int length = stackTrace.length;
        while (true) {
            if (i >= length) {
                break;
            }
            StackTraceElement stackTraceElement = stackTrace[i];
            if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null && z(className).equals(strZ)) {
                sb.append(": ");
                sb.append(stackTraceElement);
                break;
            }
            i++;
        }
        return sb.toString();
    }

    public static String s(boolean z, String str, Object obj, Object obj2, Object obj3) {
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String strR = r(z, obj);
        String strR2 = r(z, obj2);
        String strR3 = r(z, obj3);
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            str2 = ": ";
        }
        boolean zIsEmpty = TextUtils.isEmpty(strR);
        String str3 = Consistents.SPLIT_DOS;
        if (!zIsEmpty) {
            sb.append(str2);
            sb.append(strR);
            str2 = Consistents.SPLIT_DOS;
        }
        if (TextUtils.isEmpty(strR2)) {
            str3 = str2;
        } else {
            sb.append(str2);
            sb.append(strR2);
        }
        if (!TextUtils.isEmpty(strR3)) {
            sb.append(str3);
            sb.append(strR3);
        }
        return sb.toString();
    }

    @VisibleForTesting
    public static String z(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int iLastIndexOf = str.lastIndexOf(46);
        return iLastIndexOf == -1 ? (fps.a() && cuq.z0.a(null).booleanValue()) ? "" : str : str.substring(0, iLastIndexOf);
    }

    public final xkr A() {
        return this.m;
    }

    public final xkr B() {
        return this.f;
    }

    public final xkr C() {
        return this.h;
    }

    public final xkr D() {
        return this.g;
    }

    public final xkr E() {
        return this.l;
    }

    public final xkr F() {
        return this.n;
    }

    public final xkr G() {
        return this.i;
    }

    public final xkr H() {
        return this.k;
    }

    public final xkr I() {
        return this.j;
    }

    public final String J() {
        Pair<String, Long> pairA;
        if (e().f == null || (pairA = e().f.a()) == null || pairA == ror.B) {
            return null;
        }
        return String.valueOf(pairA.second) + ":" + ((String) pairA.first);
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

    @Override // com.oplus.aiunit.vision.tzr
    public final boolean o() {
        return false;
    }

    @VisibleForTesting
    public final void t(int i, String str) {
        Log.println(i, K(), str);
    }

    public final void u(int i, boolean z, boolean z2, String str, Object obj, Object obj2, Object obj3) throws IllegalStateException {
        if (!z && x(i)) {
            t(i, s(false, str, obj, obj2, obj3));
        }
        if (z2 || i < 5) {
            return;
        }
        ise.l(str);
        ntr ntrVarB = this.a.B();
        if (ntrVarB == null) {
            t(6, "Scheduler not set. Not logging error/warn");
            return;
        }
        if (!ntrVarB.n()) {
            t(6, "Scheduler not initialized. Not logging error/warn");
            return;
        }
        if (i < 0) {
            i = 0;
        }
        if (i >= 9) {
            i = 8;
        }
        ntrVarB.y(new clr(this, i, str, obj, obj2, obj3));
    }

    @VisibleForTesting
    public final boolean x(int i) {
        return Log.isLoggable(K(), i);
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
