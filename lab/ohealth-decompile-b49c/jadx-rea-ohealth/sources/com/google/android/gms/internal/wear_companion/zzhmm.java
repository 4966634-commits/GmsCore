package com.google.android.gms.internal.wear_companion;

import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
final class zzhmm extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzc = 0;
    /* synthetic */ Object zza;
    final /* synthetic */ zzhmx zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhmm(zzhmx zzhmxVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzhmxVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzhmm zzhmmVar = new zzhmm(this.zzb, continuation);
        zzhmmVar.zza = obj;
        return zzhmmVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhmm) create((zzbuv) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        final zzbuv zzbuvVar = (zzbuv) this.zza;
        if (zzbuz.zza(zzbuvVar)) {
            zzhmx.zzl.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhml
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    zzbuv zzbuvVar2 = zzbuvVar;
                    StringBuilder sb = new StringBuilder(String.valueOf(zzbuvVar2).length() + 40);
                    sb.append("Receive restore status ");
                    sb.append(zzbuvVar2);
                    sb.append(", keep listening.");
                    return sb.toString();
                }
            });
        } else {
            zzhmx.zzl.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhmk
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    zzbuv zzbuvVar2 = zzbuvVar;
                    new StringBuilder(String.valueOf(zzbuvVar2).length() + 37);
                    Objects.toString(zzbuvVar2);
                    return "Reset restore start time for status: ".concat(String.valueOf(zzbuvVar2));
                }
            });
            zzhmx zzhmxVar = this.zzb;
            zzhmxVar.zzb.zzaa(0L);
            zzhmxVar.zzr();
        }
        return Unit.INSTANCE;
    }
}
