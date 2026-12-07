package com.google.android.libraries.wear.companion.contacts.impl;

import com.google.android.gms.internal.wear_companion.zzcxb;
import com.google.android.gms.internal.wear_companion.zzcxf;
import com.google.android.gms.internal.wear_companion.zzcxv;
import com.google.android.gms.internal.wear_companion.zzcxx;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes4.dex */
final class zzbx extends SuspendLambda implements Function2 {
    int zza;
    int zzb;
    int zzc;
    /* synthetic */ Object zzd;
    final /* synthetic */ zzck zze;
    final /* synthetic */ zzcxb zzf;
    final /* synthetic */ ArrayList zzg;
    final /* synthetic */ Ref.LongRef zzh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbx(zzck zzckVar, zzcxb zzcxbVar, ArrayList arrayList, Ref.LongRef longRef, Continuation continuation) {
        super(2, continuation);
        this.zze = zzckVar;
        this.zzf = zzcxbVar;
        this.zzg = arrayList;
        this.zzh = longRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzbx zzbxVar = new zzbx(this.zze, this.zzf, this.zzg, this.zzh, continuation);
        zzbxVar.zzd = obj;
        return zzbxVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbx) create((zzcxv) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x007a, code lost:
    
        if (r12.zzf(r11, r10) == r0) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0033  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0065 -> B:18:0x0082). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x007a -> B:17:0x007d). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzcxv zzcxvVar;
        int iZzd;
        int i;
        zzbx zzbxVar;
        zzcxv zzcxvVar2;
        ArrayList arrayList;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            zzcxvVar = (zzcxv) this.zzd;
            iZzd = zzcxvVar.zzd();
            i = 0;
            if (i >= iZzd) {
            }
        } else if (i2 != 1) {
            iZzd = this.zzb;
            i = this.zza;
            zzcxvVar2 = (zzcxv) this.zzd;
            ResultKt.throwOnFailure(obj);
            zzbxVar = this;
            zzbxVar.zzg.clear();
            zzcxvVar = zzcxvVar2;
            i++;
            this = zzbxVar;
            if (i >= iZzd) {
                long jZza = zzcxvVar.zza(i);
                zzck zzckVar = this.zze;
                zzcxb zzcxbVar = this.zzf;
                ArrayList arrayList2 = this.zzg;
                zzcxf zzcxfVar = zzcxf.zzb;
                this.zzd = zzcxvVar;
                this.zza = i;
                this.zzb = iZzd;
                this.zzc = 1;
                zzbxVar = this;
                if (zzckVar.zzP(zzcxfVar, jZza, zzcxbVar, arrayList2, zzbxVar) != coroutine_suspended) {
                    zzcxvVar2 = zzcxvVar;
                    Ref.LongRef longRef = zzbxVar.zzh;
                    longRef.element = Math.max(longRef.element, zzcxvVar2.zzb(i));
                    arrayList = zzbxVar.zzg;
                    if (arrayList.size() >= 300) {
                        zzcxx zzcxxVar = zzbxVar.zze.zzg;
                        zzbxVar.zzd = zzcxvVar2;
                        zzbxVar.zza = i;
                        zzbxVar.zzb = iZzd;
                        zzbxVar.zzc = 2;
                    }
                    zzcxvVar = zzcxvVar2;
                    i++;
                    this = zzbxVar;
                    if (i >= iZzd) {
                        return Unit.INSTANCE;
                    }
                }
                return coroutine_suspended;
            }
        } else {
            iZzd = this.zzb;
            i = this.zza;
            zzcxvVar2 = (zzcxv) this.zzd;
            ResultKt.throwOnFailure(obj);
            zzbxVar = this;
            Ref.LongRef longRef2 = zzbxVar.zzh;
            longRef2.element = Math.max(longRef2.element, zzcxvVar2.zzb(i));
            arrayList = zzbxVar.zzg;
            if (arrayList.size() >= 300) {
            }
            zzcxvVar = zzcxvVar2;
            i++;
            this = zzbxVar;
            if (i >= iZzd) {
            }
        }
    }
}
