package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import com.oplus.aiunit.vision.nkm;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

/* loaded from: classes3.dex */
final class zzhbe extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzh = 0;
    int zza;
    int zzb;
    Object zzc;
    Object zzd;
    int zze;
    final /* synthetic */ zzhbf zzf;
    final /* synthetic */ String zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhbe(zzhbf zzhbfVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zzf = zzhbfVar;
        this.zzg = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzhbe(this.zzf, this.zzg, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhbe) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0049, code lost:
    
        if (r14 != r0) goto L9;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b7  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x00aa -> B:18:0x00ad). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objZzb;
        zzhbf zzhbfVar;
        int i;
        String str;
        int i2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = this.zze;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            zzhbf zzhbfVar2 = this.zzf;
            zzbkz zzbkzVar = zzhbfVar2.zzb;
            String strZza = zzahr.zzb.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
            nkm nkmVarZza = zzbkzVar.zza(strZza, zzhbfVar2.zzd);
            this.zze = 1;
            objZzb = zzbiy.zzb(nkmVarZza, this);
        } else {
            if (i3 != 1) {
                i2 = this.zzb;
                int i4 = this.zza;
                str = (String) this.zzd;
                zzhbf zzhbfVar3 = (zzhbf) this.zzc;
                ResultKt.throwOnFailure(obj);
                zzhbfVar = zzhbfVar3;
                if (((zzham) obj) == null) {
                    return Unit.INSTANCE;
                }
                i2++;
                i = i4;
                if (i2 < i) {
                    return Unit.INSTANCE;
                }
                zzbla zzblaVar = zzhbfVar.zza;
                String strZza2 = zzahr.zza.zza();
                Intrinsics.checkNotNullExpressionValue(strZza2, "getPath(...)");
                byte[] bArrZzah = ((zzahu) zzahu.zza().zzR()).zzah();
                Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
                zzbla.zzb(zzblaVar, str, strZza2, bArrZzah, null, 8, null);
                long jZza = zzhbg.zza();
                zzhbc zzhbcVar = new zzhbc(zzhbfVar, null);
                this.zzc = zzhbfVar;
                this.zzd = str;
                this.zza = i;
                this.zzb = i2;
                this.zze = 2;
                Object objM6363withTimeoutOrNullKLykuaI = TimeoutKt.m6363withTimeoutOrNullKLykuaI(jZza, zzhbcVar, this);
                if (objM6363withTimeoutOrNullKLykuaI != coroutine_suspended) {
                    i4 = i;
                    obj = objM6363withTimeoutOrNullKLykuaI;
                    if (((zzham) obj) == null) {
                    }
                }
                return coroutine_suspended;
            }
            ResultKt.throwOnFailure(obj);
            objZzb = ((Result) obj).getZza();
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzb);
        if (objM4798errorOrNullimpl != null) {
            zzhbg.zzb.zzd((Exception) objM4798errorOrNullimpl, zzhbd.zza);
        }
        zzhbfVar = this.zzf;
        i = 6;
        str = this.zzg;
        i2 = 0;
        if (i2 < i) {
        }
    }
}
