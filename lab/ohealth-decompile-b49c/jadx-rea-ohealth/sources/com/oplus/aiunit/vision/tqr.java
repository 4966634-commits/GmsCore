package com.oplus.aiunit.vision;

import android.content.Context;
import com.google.common.base.Optional;
import com.google.common.base.Suppliers;
import com.oplus.aiunit.vision.cqr;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public abstract class tqr<T> {
    public static final Object h = new Object();
    public static volatile str i;
    public static lur j;
    public static final AtomicInteger k;
    public final dtr a;
    public final String b;
    public Object c;
    public volatile int d;
    public volatile T e;
    public final boolean f;
    public volatile boolean g;

    static {
        new AtomicReference();
        j = new lur(new gur() { // from class: com.oplus.aiunit.vision.msr
            @Override // com.oplus.aiunit.vision.gur
            public final boolean zza() {
                return tqr.n();
            }
        });
        k = new AtomicInteger();
    }

    public static /* synthetic */ tqr b(dtr dtrVar, String str, Boolean bool, boolean z) {
        return new ysr(dtrVar, str, bool, true);
    }

    public static /* synthetic */ tqr c(dtr dtrVar, String str, Double d, boolean z) {
        return new ssr(dtrVar, str, d, true);
    }

    public static /* synthetic */ tqr d(dtr dtrVar, String str, Long l, boolean z) {
        return new lsr(dtrVar, str, l, true);
    }

    public static /* synthetic */ tqr e(dtr dtrVar, String str, String str2, boolean z) {
        return new ktr(dtrVar, str, str2, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0048, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004d, code lost:
    
        throw r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void l(final Context context) {
        if (i != null || context == null) {
            return;
        }
        Object obj = h;
        synchronized (obj) {
            try {
                if (i == null) {
                    synchronized (obj) {
                        str strVar = i;
                        Context applicationContext = context.getApplicationContext();
                        if (applicationContext != null) {
                            context = applicationContext;
                        }
                        if (strVar == null || strVar.a() != context) {
                            if (strVar != null) {
                                vnr.d();
                                cur.c();
                                npr.b();
                            }
                            i = new wnr(context, Suppliers.a(new hxl() { // from class: com.oplus.aiunit.vision.drr
                                @Override // com.oplus.aiunit.vision.hxl
                                public final Object get() {
                                    return cqr.a.a(context);
                                }
                            }));
                            k.incrementAndGet();
                        }
                    }
                }
            } finally {
            }
        }
    }

    public static void m() {
        k.incrementAndGet();
    }

    public static /* synthetic */ boolean n() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x007c A[Catch: all -> 0x004e, TryCatch #0 {all -> 0x004e, blocks: (B:8:0x001c, B:10:0x0020, B:12:0x0029, B:14:0x0039, B:20:0x0055, B:22:0x0060, B:35:0x0080, B:38:0x0088, B:39:0x008d, B:40:0x0091, B:25:0x0067, B:34:0x007c, B:28:0x006e, B:31:0x0075, B:41:0x0095), top: B:47:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final T f() {
        T tJ;
        if (!this.f) {
            jse.z(j.a(this.b), "Attempt to access PhenotypeFlag not via codegen. All new PhenotypeFlags must be accessed through codegen APIs. If you believe you are seeing this error by mistake, you can add your flag to the exemption list located at //java/com/google/android/libraries/phenotype/client/lockdown/flags.textproto. Send the addition CL to ph-reviews@. See go/phenotype-android-codegen for information about generated code. See go/ph-lockdown for more information about this error.");
        }
        int i2 = k.get();
        if (this.d < i2) {
            synchronized (this) {
                try {
                    if (this.d < i2) {
                        str strVar = i;
                        Optional<kqr> optionalAbsent = Optional.absent();
                        String strA = null;
                        if (strVar != null) {
                            optionalAbsent = strVar.b().get();
                            if (optionalAbsent.isPresent()) {
                                kqr kqrVar = optionalAbsent.get();
                                dtr dtrVar = this.a;
                                strA = kqrVar.a(dtrVar.b, dtrVar.a, dtrVar.d, this.b);
                            }
                        }
                        jse.z(strVar != null, "Must call PhenotypeFlagInitializer.maybeInit() first");
                        if (this.a.f) {
                            tJ = g(strVar);
                            if (tJ == null && (tJ = j(strVar)) == null) {
                                tJ = o();
                            }
                            if (optionalAbsent.isPresent()) {
                                tJ = strA == null ? o() : h(strA);
                            }
                            this.e = tJ;
                            this.d = i2;
                        } else {
                            tJ = j(strVar);
                            if (tJ == null && (tJ = g(strVar)) == null) {
                            }
                            if (optionalAbsent.isPresent()) {
                            }
                            this.e = tJ;
                            this.d = i2;
                        }
                    }
                } finally {
                }
            }
        }
        return this.e;
    }

    public final T g(str strVar) {
        f98<Context, Boolean> f98Var;
        dtr dtrVar = this.a;
        if (!dtrVar.e && ((f98Var = dtrVar.i) == null || f98Var.apply(strVar.a()).booleanValue())) {
            npr nprVarA = npr.a(strVar.a());
            dtr dtrVar2 = this.a;
            Object objZza = nprVarA.zza(dtrVar2.e ? null : i(dtrVar2.c));
            if (objZza != null) {
                return h(objZza);
            }
        }
        return null;
    }

    public abstract T h(Object obj);

    public final String i(String str) {
        if (str != null && str.isEmpty()) {
            return this.b;
        }
        return str + this.b;
    }

    public final T j(str strVar) {
        Object objZza;
        ipr iprVarA = this.a.b != null ? pqr.b(strVar.a(), this.a.b) ? this.a.h ? vnr.a(strVar.a().getContentResolver(), yqr.a(yqr.b(strVar.a(), this.a.b.getLastPathSegment())), new Runnable() { // from class: com.oplus.aiunit.vision.irr
            @Override // java.lang.Runnable
            public final void run() {
                tqr.m();
            }
        }) : vnr.a(strVar.a().getContentResolver(), this.a.b, new Runnable() { // from class: com.oplus.aiunit.vision.irr
            @Override // java.lang.Runnable
            public final void run() {
                tqr.m();
            }
        }) : null : cur.b(strVar.a(), this.a.a, new Runnable() { // from class: com.oplus.aiunit.vision.irr
            @Override // java.lang.Runnable
            public final void run() {
                tqr.m();
            }
        });
        if (iprVarA == null || (objZza = iprVarA.zza(k())) == null) {
            return null;
        }
        return h(objZza);
    }

    public final String k() {
        return i(this.a.d);
    }

    public final T o() {
        return (T) this.c;
    }

    public tqr(dtr dtrVar, String str, T t, boolean z) {
        this.d = -1;
        String str2 = dtrVar.a;
        if (str2 == null && dtrVar.b == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        if (str2 != null && dtrVar.b != null) {
            throw new IllegalArgumentException("Must pass one of SharedPreferences file name or ContentProvider URI");
        }
        this.a = dtrVar;
        this.b = str;
        this.c = t;
        this.f = z;
        this.g = false;
    }
}
