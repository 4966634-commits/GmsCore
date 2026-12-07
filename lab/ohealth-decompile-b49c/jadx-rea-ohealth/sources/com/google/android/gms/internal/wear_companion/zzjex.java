package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* loaded from: classes3.dex */
final class zzjex extends zzjbm {
    private final zzjal zza;
    private final zzjbm zzb;
    private final Type zzc;

    public zzjex(zzjal zzjalVar, zzjbm zzjbmVar, Type type) {
        this.zza = zzjalVar;
        this.zzb = zzjbmVar;
        this.zzc = type;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final Object zza(zzjgw zzjgwVar) throws IOException {
        return this.zzb.zza(zzjgwVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003b  */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.reflect.Type] */
    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzb(zzjgy zzjgyVar, Object obj) throws IOException {
        zzjbm zzjbmVarZzd;
        ?? r02 = this.zzc;
        Class<?> cls = (obj == null || !((r02 instanceof Class) || (r02 instanceof TypeVariable))) ? r02 : obj.getClass();
        zzjbm zzjbmVar = this.zzb;
        if (cls != r02) {
            zzjbm zzjbmVarZzb = this.zza.zzb(zzjgu.zzc(cls));
            if (zzjbmVarZzb instanceof zzjeo) {
                zzjbm zzjbmVar2 = zzjbmVar;
                while ((zzjbmVar2 instanceof zzjeu) && (zzjbmVarZzd = ((zzjeu) zzjbmVar2).zzd()) != zzjbmVar2) {
                    zzjbmVar2 = zzjbmVarZzd;
                }
                if (zzjbmVar2 instanceof zzjeo) {
                }
            } else {
                zzjbmVar = zzjbmVarZzb;
            }
        }
        zzjbmVar.zzb(zzjgyVar, obj);
    }
}
