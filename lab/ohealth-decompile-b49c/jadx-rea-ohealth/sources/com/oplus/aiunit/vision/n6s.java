package com.oplus.aiunit.vision;

import com.google.android.gms.internal.measurement.zzhx;
import com.google.android.gms.internal.measurement.zzjt;

/* loaded from: classes3.dex */
public class n6s {
    public volatile jas a;
    public volatile zzhx b;

    public final int a() {
        if (this.b != null) {
            return this.b.zzb();
        }
        if (this.a != null) {
            return this.a.a();
        }
        return 0;
    }

    public final jas b(jas jasVar) {
        jas jasVar2 = this.a;
        this.b = null;
        this.a = jasVar;
        return jasVar2;
    }

    public final zzhx c() {
        if (this.b != null) {
            return this.b;
        }
        synchronized (this) {
            try {
                if (this.b != null) {
                    return this.b;
                }
                if (this.a == null) {
                    this.b = zzhx.zza;
                } else {
                    this.b = this.a.f();
                }
                return this.b;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final jas d(jas jasVar) {
        if (this.a == null) {
            synchronized (this) {
                if (this.a == null) {
                    try {
                        this.a = jasVar;
                        this.b = zzhx.zza;
                    } catch (zzjt unused) {
                        this.a = jasVar;
                        this.b = zzhx.zza;
                    }
                }
            }
        }
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n6s)) {
            return false;
        }
        n6s n6sVar = (n6s) obj;
        jas jasVar = this.a;
        jas jasVar2 = n6sVar.a;
        return (jasVar == null && jasVar2 == null) ? c().equals(n6sVar.c()) : (jasVar == null || jasVar2 == null) ? jasVar != null ? jasVar.equals(n6sVar.d(jasVar.zzai())) : d(jasVar2.zzai()).equals(jasVar2) : jasVar.equals(jasVar2);
    }

    public int hashCode() {
        return 1;
    }
}
