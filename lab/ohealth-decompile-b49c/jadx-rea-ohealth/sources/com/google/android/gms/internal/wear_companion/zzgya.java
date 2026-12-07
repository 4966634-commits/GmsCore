package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* loaded from: classes3.dex */
final class zzgya extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzh = 0;
    int zza;
    int zzb;
    Object zzc;
    Object zzd;
    int zze;
    final /* synthetic */ zzgyw zzf;
    final /* synthetic */ String zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgya(zzgyw zzgywVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zzf = zzgywVar;
        this.zzg = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzgya(this.zzf, this.zzg, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgya) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0059 -> B:5:0x001a). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzgyw zzgywVar;
        String str;
        int i;
        int i2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zze != 0) {
            i = this.zzb;
            i2 = this.zza;
            str = (String) this.zzd;
            zzgyw zzgywVar2 = (zzgyw) this.zzc;
            ResultKt.throwOnFailure(obj);
            zzgywVar = zzgywVar2;
            String str2 = str;
            zzbla zzblaVar = zzgywVar.zze;
            String strZza = zzahh.zza.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
            zzbla.zzb(zzblaVar, str2, strZza, null, null, 12, null);
            i++;
            str = str2;
            zzgywVar2 = zzgywVar;
            if (i < i2) {
                zzgywVar2.zzn.zzg(zzgxz.zza);
                long j = zzgyw.zzA;
                this.zzc = zzgywVar2;
                this.zzd = str;
                this.zza = i2;
                this.zzb = i;
                this.zze = 1;
                if (DelayKt.m6353delayVtjQ1oo(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                zzgywVar = zzgywVar2;
                String str22 = str;
                zzbla zzblaVar2 = zzgywVar.zze;
                String strZza2 = zzahh.zza.zza();
                Intrinsics.checkNotNullExpressionValue(strZza2, "getPath(...)");
                zzbla.zzb(zzblaVar2, str22, strZza2, null, null, 12, null);
                i++;
                str = str22;
                zzgywVar2 = zzgywVar;
                if (i < i2) {
                    return Unit.INSTANCE;
                }
            }
        } else {
            ResultKt.throwOnFailure(obj);
            zzgywVar = this.zzf;
            str = this.zzg;
            zzbla zzblaVar3 = zzgywVar.zze;
            String strZza3 = zzahh.zza.zza();
            Intrinsics.checkNotNullExpressionValue(strZza3, "getPath(...)");
            zzbla.zzb(zzblaVar3, str, strZza3, null, null, 12, null);
            i = 0;
            i2 = 2;
            zzgywVar2 = zzgywVar;
            if (i < i2) {
            }
        }
    }
}
