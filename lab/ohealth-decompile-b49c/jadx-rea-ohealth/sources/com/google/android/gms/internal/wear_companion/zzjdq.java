package com.google.android.gms.internal.wear_companion;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;

/* loaded from: classes3.dex */
final class zzjdq implements zzjbn {
    @Override // com.google.android.gms.internal.wear_companion.zzjbn
    public final zzjbm zza(zzjal zzjalVar, zzjgu zzjguVar) {
        Type genericComponentType;
        Type typeZzb = zzjguVar.zzb();
        if (typeZzb instanceof GenericArrayType) {
            genericComponentType = ((GenericArrayType) typeZzb).getGenericComponentType();
        } else {
            if (!(typeZzb instanceof Class)) {
                return null;
            }
            Class cls = (Class) typeZzb;
            if (!cls.isArray()) {
                return null;
            }
            genericComponentType = cls.getComponentType();
        }
        return new zzjdr(zzjalVar, zzjalVar.zzb(zzjgu.zzc(genericComponentType)), zzjcq.zzb(genericComponentType));
    }
}
