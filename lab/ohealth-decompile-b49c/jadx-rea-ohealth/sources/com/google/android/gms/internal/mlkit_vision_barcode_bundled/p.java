package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.oplus.aiunit.vision.xir;

/* loaded from: classes3.dex */
public class p {
    public volatile xir a;
    public volatile zzdf b;

    public final int a() {
        if (this.b != null) {
            return ((zzde) this.b).zza.length;
        }
        if (this.a != null) {
            return this.a.zzF();
        }
        return 0;
    }

    public final zzdf b() {
        if (this.b != null) {
            return this.b;
        }
        synchronized (this) {
            try {
                if (this.b != null) {
                    return this.b;
                }
                if (this.a == null) {
                    this.b = zzdf.zzb;
                } else {
                    this.b = this.a.zzC();
                }
                return this.b;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final xir c(xir xirVar) {
        xir xirVar2 = this.a;
        this.b = null;
        this.a = xirVar;
        return xirVar2;
    }

    public final void d(xir xirVar) {
        if (this.a != null) {
            return;
        }
        synchronized (this) {
            if (this.a != null) {
                return;
            }
            try {
                this.a = xirVar;
                this.b = zzdf.zzb;
            } catch (zzer unused) {
                this.a = xirVar;
                this.b = zzdf.zzb;
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        xir xirVar = this.a;
        xir xirVar2 = pVar.a;
        if (xirVar == null && xirVar2 == null) {
            return b().equals(pVar.b());
        }
        if (xirVar != null && xirVar2 != null) {
            return xirVar.equals(xirVar2);
        }
        if (xirVar != null) {
            pVar.d(xirVar.a());
            return xirVar.equals(pVar.a);
        }
        d(xirVar2.a());
        return this.a.equals(xirVar2);
    }

    public int hashCode() {
        return 1;
    }
}
