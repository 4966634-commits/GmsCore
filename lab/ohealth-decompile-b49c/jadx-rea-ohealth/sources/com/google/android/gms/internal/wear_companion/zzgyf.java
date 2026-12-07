package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzgyf extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzd = 0;
    int zza;
    final /* synthetic */ zzgyw zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgyf(zzgyw zzgywVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzgywVar;
        this.zzc = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzgyf(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgyf) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        zzgyf zzgyfVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        boolean z = true;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            zzgyfVar = this;
        } else {
            zzgyw zzgywVar = this.zzb;
            zzgywVar.zzn.zzj(zzgyb.zza);
            String str = this.zzc;
            zzbla zzblaVar = zzgywVar.zze;
            String strZza = zzani.zza.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
            this.zza = 1;
            zzgyfVar = this;
            obj = zzbla.zzd(zzblaVar, str, strZza, null, null, zzgyfVar, 12, null);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        byte[] bArr = (byte[]) obj;
        if (bArr != null) {
            zzgyw zzgywVar2 = zzgyfVar.zzb;
            try {
                final zzalc zzalcVarZzb = zzalc.zzb(bArr);
                Intrinsics.checkNotNullExpressionValue(zzalcVarZzb, "parseFrom(...)");
                zzgywVar2.zzn.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgyd
                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Object invoke() {
                        boolean zZza = zzalcVarZzb.zza();
                        StringBuilder sb = new StringBuilder(String.valueOf(zZza).length() + 17);
                        sb.append("response result: ");
                        sb.append(zZza);
                        return sb.toString();
                    }
                });
                if (!zzalcVarZzb.zza()) {
                }
            } catch (zzjkj e) {
                zzgywVar2.zzn.zzf(e, zzgye.zza);
            }
            zzgyfVar.zzb.zzw.zzb(Boxing.boxBoolean(z));
            return Unit.INSTANCE;
        }
        zzgyfVar.zzb.zzn.zzc(zzgyc.zza);
        z = false;
        zzgyfVar.zzb.zzw.zzb(Boxing.boxBoolean(z));
        return Unit.INSTANCE;
    }
}
