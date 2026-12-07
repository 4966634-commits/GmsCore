package com.google.android.libraries.wear.companion.contacts.impl;

import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzbpj;
import com.google.android.gms.internal.wear_companion.zzcny;
import com.google.android.gms.internal.wear_companion.zzcxb;
import com.google.android.gms.internal.wear_companion.zzcxv;
import com.google.android.gms.internal.wear_companion.zzcxx;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* loaded from: classes4.dex */
final class zzca extends SuspendLambda implements Function2 {
    int zza;
    int zzb;
    int zzc;
    /* synthetic */ Object zzd;
    final /* synthetic */ zzck zze;
    final /* synthetic */ Ref.LongRef zzf;
    final /* synthetic */ zzcxb zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzca(zzck zzckVar, Ref.LongRef longRef, zzcxb zzcxbVar, Continuation continuation) {
        super(2, continuation);
        this.zze = zzckVar;
        this.zzf = longRef;
        this.zzg = zzcxbVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzca zzcaVar = new zzca(this.zze, this.zzf, this.zzg, continuation);
        zzcaVar.zzd = obj;
        return zzcaVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzca) create((zzcxv) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0026  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0092 -> B:20:0x0095). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int iZzd;
        zzcxv zzcxvVar;
        int i;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zzc != 0) {
            iZzd = this.zzb;
            i = this.zza;
            zzcxvVar = (zzcxv) this.zzd;
            ResultKt.throwOnFailure(obj);
            Ref.LongRef longRef = this.zzf;
            longRef.element = Math.max(longRef.element, zzcxvVar.zzb(i));
            zzck zzckVar = this.zze;
            zzbpj.zzb(zzckVar.zzi, zzcny.zzi, zzckVar.zzY(this.zzg), 0L, 4, null);
            i++;
            if (i < iZzd) {
                zzck zzckVar2 = this.zze;
                String strZzq = zzckVar2.zzg.zzq(false, zzcxvVar.zza(i));
                String str = zzck.zzw;
                if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
                    StringBuilder sb = new StringBuilder(strZzq.length() + 33);
                    sb.append("Deleting data items with prefix ");
                    sb.append(strZzq);
                    sb.append(".");
                    Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.d(str, it.next());
                    }
                }
                zzcxx zzcxxVar = zzckVar2.zzg;
                this.zzd = zzcxvVar;
                this.zza = i;
                this.zzb = iZzd;
                this.zzc = 1;
                if (zzcxxVar.zzn(strZzq, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Ref.LongRef longRef2 = this.zzf;
                longRef2.element = Math.max(longRef2.element, zzcxvVar.zzb(i));
                zzck zzckVar3 = this.zze;
                zzbpj.zzb(zzckVar3.zzi, zzcny.zzi, zzckVar3.zzY(this.zzg), 0L, 4, null);
                i++;
                if (i < iZzd) {
                    return Unit.INSTANCE;
                }
            }
        } else {
            ResultKt.throwOnFailure(obj);
            zzcxv zzcxvVar2 = (zzcxv) this.zzd;
            iZzd = zzcxvVar2.zzd();
            zzcxvVar = zzcxvVar2;
            i = 0;
            if (i < iZzd) {
            }
        }
    }
}
