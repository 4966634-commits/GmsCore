package com.google.android.libraries.wear.companion.timesync.impl;

import com.google.android.gms.internal.wear_companion.zzcib;
import com.google.android.gms.internal.wear_companion.zzcic;
import com.google.android.gms.internal.wear_companion.zzcie;
import com.google.android.gms.internal.wear_companion.zzcig;
import com.google.android.gms.internal.wear_companion.zzcii;
import com.google.android.gms.internal.wear_companion.zzcik;
import com.google.android.gms.internal.wear_companion.zzjnk;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
final class zzp extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;
    final /* synthetic */ zzcic zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzp(zzcic zzcicVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzcicVar;
        this.zzc = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzp zzpVar = new zzp(this.zzb, this.zzc, continuation);
        zzpVar.zza = obj;
        return zzpVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzp) create((zzcii) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        zzcik zzcikVarZza = zzcik.zza.zza((zzcig) ((zzcii) this.zza).zzas());
        zzcic zzcicVar = this.zzb;
        String str = this.zzc;
        if (zzcicVar == null) {
            zzjnk zzjnkVarZzb = zzcikVarZza.zzb();
            zzcic zzcicVarZzd = zzcic.zzd();
            Intrinsics.checkNotNullExpressionValue(zzcicVarZzd, "getDefaultInstance(...)");
            zzcikVarZza.zzc(zzjnkVarZzb, str, zzcicVarZzd);
        } else {
            zzjnk zzjnkVarZzb2 = zzcikVarZza.zzb();
            zzcie zzcieVarZza = zzcie.zza.zza((zzcib) zzcicVar.zzas());
            zzcieVarZza.zzc(false);
            zzcikVarZza.zzc(zzjnkVarZzb2, str, zzcieVarZza.zza());
        }
        return zzcikVarZza.zza();
    }
}
