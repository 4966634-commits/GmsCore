package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzjen extends zzjep {
    final /* synthetic */ boolean zza;
    final /* synthetic */ Method zzb;
    final /* synthetic */ zzjbm zzc;
    final /* synthetic */ zzjbm zzd;
    final /* synthetic */ boolean zze;
    final /* synthetic */ boolean zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzjen(zzjet zzjetVar, String str, Field field, boolean z, Method method, zzjbm zzjbmVar, zzjbm zzjbmVar2, boolean z2, boolean z3) {
        super(str, field);
        this.zza = z;
        this.zzb = method;
        this.zzc = zzjbmVar;
        this.zzd = zzjbmVar2;
        this.zze = z2;
        this.zzf = z3;
        Objects.requireNonNull(zzjetVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjep
    public final void zza(zzjgy zzjgyVar, Object obj) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        Object objInvoke;
        if (this.zza) {
            Method method = this.zzb;
            if (method == null) {
                zzjet.zzb(obj, this.zzh);
            } else {
                zzjet.zzb(obj, method);
            }
        }
        Method method2 = this.zzb;
        if (method2 != null) {
            try {
                objInvoke = method2.invoke(obj, null);
            } catch (InvocationTargetException e) {
                String strZzb = zzjgk.zzb(this.zzb, false);
                StringBuilder sb = new StringBuilder(strZzb.length() + 25);
                sb.append("Accessor ");
                sb.append(strZzb);
                sb.append(" threw exception");
                throw new zzjas(sb.toString(), e.getCause());
            }
        } else {
            objInvoke = this.zzh.get(obj);
        }
        if (objInvoke == obj) {
            return;
        }
        zzjgyVar.zzl(this.zzg);
        this.zzc.zzb(zzjgyVar, objInvoke);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjep
    public final void zzb(zzjgw zzjgwVar, int i, Object[] objArr) throws zzjav, IOException {
        Object objZza = this.zzd.zza(zzjgwVar);
        if (objZza != null || !this.zze) {
            objArr[i] = objZza;
            return;
        }
        String str = this.zzi;
        String strZzr = zzjgwVar.zzr();
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 80 + strZzr.length());
        sb.append("null is not allowed as value for record component '");
        sb.append(str);
        sb.append("' of primitive type; at path ");
        sb.append(strZzr);
        throw new zzjav(sb.toString());
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjep
    public final void zzc(zzjgw zzjgwVar, Object obj) throws IllegalAccessException, IOException, IllegalArgumentException {
        Object objZza = this.zzd.zza(zzjgwVar);
        if (objZza == null && this.zze) {
            return;
        }
        if (this.zza) {
            zzjet.zzb(obj, this.zzh);
        } else if (this.zzf) {
            throw new zzjas("Cannot set value of 'static final' ".concat(zzjgk.zzb(this.zzh, false)));
        }
        this.zzh.set(obj, objZza);
    }
}
