package com.google.android.gms.internal.mlkit_vision_barcode;

import com.oplus.aiunit.vision.fer;
import com.oplus.aiunit.vision.oer;
import com.oplus.aiunit.vision.w5t;

/* loaded from: classes3.dex */
final class zzev extends zzer {
    final /* synthetic */ oer zza;
    private final w5t zzb;

    public zzev(oer oerVar, w5t w5tVar) {
        this.zza = oerVar;
        this.zzb = w5tVar;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzer
    public final /* bridge */ /* synthetic */ Object zza() throws Exception {
        return this.zzb.a();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzer
    public final String zzb() {
        return this.zzb.toString();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzer
    public final void zzc(Throwable th) {
        this.zza.a(th);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzer
    public final /* synthetic */ void zzd(Object obj) {
        this.zza.b((fer) obj);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzer
    public final boolean zzf() {
        return this.zza.isDone();
    }
}
