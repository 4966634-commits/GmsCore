package com.google.android.gms.internal.wear_companion;

import com.google.common.collect.ImmutableList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final class zzgzo extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;
    final /* synthetic */ zzbyb zzb;
    final /* synthetic */ zzgzq zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgzo(zzbyb zzbybVar, zzgzq zzgzqVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzbybVar;
        this.zzc = zzgzqVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzgzo zzgzoVar = new zzgzo(this.zzb, this.zzc, continuation);
        zzgzoVar.zza = obj;
        return zzgzoVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgzo) create((zzchx) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        zzchz zzchzVarZza = zzchz.zza.zza((zzchv) ((zzchx) this.zza).zzas());
        zzjnk zzjnkVarZzb = zzchzVarZza.zzb();
        String strZza = this.zzb.zza();
        zzchs builder = zzcht.zzl();
        Intrinsics.checkNotNullParameter(builder, "builder");
        zzgzq zzgzqVar = this.zzc;
        builder.zza(zzgzqVar.zzL());
        builder.zzb(zzgzqVar.zzN());
        builder.zzc(zzgzqVar.zzP());
        builder.zzd(zzgzqVar.zzR());
        List listZze = builder.zze();
        Intrinsics.checkNotNullExpressionValue(listZze, "getPreloadedAssistantsList(...)");
        zzjnj zzjnjVar = new zzjnj(listZze);
        ImmutableList values = zzgzqVar.zzab();
        Intrinsics.checkNotNullParameter(zzjnjVar, "<this>");
        Intrinsics.checkNotNullParameter(values, "values");
        builder.zzf(values);
        builder.zzg(zzgzqVar.zzT());
        builder.zzh(zzgzqVar.zzV());
        List listZzi = builder.zzi();
        Intrinsics.checkNotNullExpressionValue(listZzi, "getSetupCapabilitiesList(...)");
        zzjnj zzjnjVar2 = new zzjnj(listZzi);
        ImmutableList values2 = zzgzqVar.zzX();
        Intrinsics.checkNotNullParameter(zzjnjVar2, "<this>");
        Intrinsics.checkNotNullParameter(values2, "values");
        builder.zzj(values2);
        builder.zzk(zzgzqVar.zzad());
        builder.zzl(zzgzqVar.zzZ());
        zzjjo zzjjoVarZzR = builder.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        zzchzVarZza.zzc(zzjnkVarZzb, strZza, (zzcht) zzjjoVarZzR);
        return zzchzVarZza.zza();
    }
}
