package com.google.android.gms.internal.mlkit_vision_barcode;

import com.oplus.aiunit.vision.cwq;
import java.io.Serializable;

/* loaded from: classes3.dex */
final class zzco extends cwq implements Serializable {
    final Object zza;
    final Object zzb;

    public zzco(Object obj, Object obj2) {
        this.zza = obj;
        this.zzb = obj2;
    }

    @Override // com.oplus.aiunit.vision.cwq, java.util.Map.Entry
    public final Object getKey() {
        return this.zza;
    }

    @Override // com.oplus.aiunit.vision.cwq, java.util.Map.Entry
    public final Object getValue() {
        return this.zzb;
    }

    @Override // com.oplus.aiunit.vision.cwq, java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }
}
