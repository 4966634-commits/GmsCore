package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
final class zzgzn extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzd = 0;
    int zza;
    final /* synthetic */ zzgzq zzb;
    final /* synthetic */ zzbyb zzc;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgzn(zzgzq zzgzqVar, zzbyb zzbybVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzgzqVar;
        this.zzc = zzbybVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzgzn zzgznVar = new zzgzn(this.zzb, this.zzc, continuation);
        zzgznVar.zze = obj;
        return zzgznVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgzn) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            if (this.zza != 0) {
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.zze;
                Flow data = this.zzb.zze.getData();
                this.zze = coroutineScope;
                this.zza = 1;
                obj = FlowKt.first(data, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            Map mapZza = ((zzchx) obj).zza();
            Intrinsics.checkNotNullExpressionValue(mapZza, "getMacAddressToSetupStatesMap(...)");
            final zzbyb zzbybVar = this.zzc;
            zzcht zzchtVar = (zzcht) mapZza.get(zzbybVar.zza());
            if (zzchtVar != null) {
                zzgzq zzgzqVar = this.zzb;
                zzgzqVar.zzM(zzchtVar.zza());
                zzgzqVar.zzO(zzchtVar.zzb());
                zzgzqVar.zzQ(zzchtVar.zzc());
                zzgzqVar.zzS(zzchtVar.zzd());
                List listZze = zzchtVar.zze();
                Intrinsics.checkNotNullExpressionValue(listZze, "getPreloadedAssistantsList(...)");
                zzgzqVar.zzac(zzipa.zza(listZze));
                zzgzqVar.zzU(zzchtVar.zzg());
                zzgzqVar.zzW(zzchtVar.zzh());
                List listZzi = zzchtVar.zzi();
                Intrinsics.checkNotNullExpressionValue(listZzi, "getSetupCapabilitiesList(...)");
                zzgzqVar.zzY(zzipa.zza(listZzi));
                zzgzqVar.zzae(zzchtVar.zzj());
                zzgzqVar.zzaa(zzchtVar.zzk());
            } else {
                zzgzq.zzO.zze(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgzl
                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Object invoke() {
                        zzbyb zzbybVar2 = zzbybVar;
                        new StringBuilder(zzbybVar2.toString().length() + 17);
                        zzbybVar2.toString();
                        return "Missing data for ".concat(zzbybVar2.toString());
                    }
                });
            }
            return Unit.INSTANCE;
        } catch (IOException e) {
            zzgzq.zzO.zze(zzgzm.zza);
            throw e;
        }
    }
}
