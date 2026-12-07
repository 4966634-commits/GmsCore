package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.oplus.aiunit.vision.bjr;
import com.oplus.aiunit.vision.g9r;
import com.oplus.aiunit.vision.zar;

/* loaded from: classes3.dex */
public class m extends zar implements bjr {
    public m(n nVar) {
        super(nVar);
    }

    @Override // com.oplus.aiunit.vision.zar
    public final void k() {
        super.k();
        if (((n) this.j).zzb != g9r.d()) {
            n nVar = (n) this.j;
            nVar.zzb = nVar.zzb.clone();
        }
    }

    @Override // com.oplus.aiunit.vision.zar, com.oplus.aiunit.vision.sir
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public final n zzk() {
        if (!((n) this.j).y()) {
            return (n) this.j;
        }
        ((n) this.j).zzb.g();
        return (n) super.zzk();
    }
}
