package com.google.android.gms.internal.wear_companion;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;

/* loaded from: classes3.dex */
final class zzkal implements WildcardType {
    private final Type zza;
    private final Type zzb;

    public zzkal(Type[] typeArr, Type[] typeArr2) {
        if (typeArr2.length != 1) {
            Type type = typeArr[0];
            type.getClass();
            zzkam.zzj(type);
            this.zzb = null;
            this.zza = typeArr[0];
            return;
        }
        Type type2 = typeArr2[0];
        type2.getClass();
        zzkam.zzj(type2);
        if (typeArr[0] != Object.class) {
            throw new IllegalArgumentException();
        }
        this.zzb = typeArr2[0];
        this.zza = Object.class;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof WildcardType) && zzkam.zze(this, (WildcardType) obj);
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getLowerBounds() {
        Type type = this.zzb;
        return type != null ? new Type[]{type} : zzkam.zza;
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getUpperBounds() {
        return new Type[]{this.zza};
    }

    public final int hashCode() {
        Type type = this.zzb;
        return (this.zza.hashCode() + 31) ^ (type != null ? type.hashCode() + 31 : 1);
    }

    public final String toString() {
        Type type = this.zzb;
        if (type != null) {
            return "? super ".concat(String.valueOf(zzkam.zzg(type)));
        }
        Type type2 = this.zza;
        return type2 == Object.class ? "?" : "? extends ".concat(String.valueOf(zzkam.zzg(type2)));
    }
}
