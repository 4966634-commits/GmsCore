package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class zzjdr extends zzjbm {
    public static final zzjbn zza = new zzjdq();
    private final Class zzb;
    private final zzjbm zzc;

    public zzjdr(zzjal zzjalVar, zzjbm zzjbmVar, Class cls) {
        this.zzc = new zzjex(zzjalVar, zzjbmVar, cls);
        this.zzb = cls;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final Object zza(zzjgw zzjgwVar) throws IOException, ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        if (zzjgwVar.zzu() == zzjgx.zzi) {
            zzjgwVar.zzl();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        zzjgwVar.zzc();
        while (zzjgwVar.zzg()) {
            arrayList.add(this.zzc.zza(zzjgwVar));
        }
        zzjgwVar.zzd();
        int size = arrayList.size();
        Class cls = this.zzb;
        if (!cls.isPrimitive()) {
            return arrayList.toArray((Object[]) Array.newInstance((Class<?>) cls, size));
        }
        Object objNewInstance = Array.newInstance((Class<?>) cls, size);
        for (int i = 0; i < size; i++) {
            Array.set(objNewInstance, i, arrayList.get(i));
        }
        return objNewInstance;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final void zzb(zzjgy zzjgyVar, Object obj) throws IOException, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        if (obj == null) {
            zzjgyVar.zzs();
            return;
        }
        zzjgyVar.zzh();
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            this.zzc.zzb(zzjgyVar, Array.get(obj, i));
        }
        zzjgyVar.zzi();
    }
}
