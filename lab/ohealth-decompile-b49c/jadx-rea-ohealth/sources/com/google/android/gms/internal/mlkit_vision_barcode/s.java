package com.google.android.gms.internal.mlkit_vision_barcode;

import com.oplus.aiunit.vision.cwq;
import com.oplus.aiunit.vision.kqq;
import java.util.Map;

/* loaded from: classes3.dex */
public final class s extends cwq {
    public final Object i;
    public int j;
    public final /* synthetic */ zzci k;

    public s(zzci zzciVar, int i) {
        this.k = zzciVar;
        this.i = zzci.zzg(zzciVar, i);
        this.j = i;
    }

    public final void a() {
        int i = this.j;
        if (i == -1 || i >= this.k.size() || !kqq.a(this.i, zzci.zzg(this.k, this.j))) {
            this.j = this.k.zzw(this.i);
        }
    }

    @Override // com.oplus.aiunit.vision.cwq, java.util.Map.Entry
    public final Object getKey() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.cwq, java.util.Map.Entry
    public final Object getValue() {
        Map mapZzl = this.k.zzl();
        if (mapZzl != null) {
            return mapZzl.get(this.i);
        }
        a();
        int i = this.j;
        if (i == -1) {
            return null;
        }
        return zzci.zzj(this.k, i);
    }

    @Override // com.oplus.aiunit.vision.cwq, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Map mapZzl = this.k.zzl();
        if (mapZzl != null) {
            return mapZzl.put(this.i, obj);
        }
        a();
        int i = this.j;
        if (i == -1) {
            this.k.put(this.i, obj);
            return null;
        }
        zzci zzciVar = this.k;
        Object objZzj = zzci.zzj(zzciVar, i);
        zzci.zzn(zzciVar, this.j, obj);
        return objZzj;
    }
}
