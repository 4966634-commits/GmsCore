package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public abstract class zziqe {
    public static final zziqe zzc = new zziqa();
    public static final zziqe zzd = new zziqa();

    public static zziqe zzc(zziqe zziqeVar, zziqe zziqeVar2) {
        zziqe zziqeVar3;
        zziqe zziqeVar4;
        return zziqeVar == null ? zziqeVar2 : (zziqeVar2 == null || zziqeVar == (zziqeVar3 = zzc) || zziqeVar2 == (zziqeVar4 = zzd)) ? zziqeVar : (zziqeVar2 == zziqeVar3 || zziqeVar == zziqeVar4) ? zziqeVar2 : new zziqb(zziqeVar, zziqeVar2);
    }

    public abstract void zzb();
}
