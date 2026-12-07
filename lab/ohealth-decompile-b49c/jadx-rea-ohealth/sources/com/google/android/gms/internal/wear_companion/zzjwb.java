package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzjwb extends zzjvt {
    final int zzd = 1;

    public zzjwb(int i) {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjvt
    public final void zzg() {
        if (this.zzb > this.zzd) {
            zzjvw zzjvwVar = (zzjvw) ((zzjvw) get()).get();
            if (zzjvwVar == null) {
                throw new IllegalStateException("Empty list!");
            }
            this.zzb--;
            set(zzjvwVar);
        }
    }
}
