package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import com.oplus.aiunit.vision.nkm;
import java.util.Iterator;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* loaded from: classes3.dex */
final class zzerd extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzerj zzb;
    final /* synthetic */ String zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzerd(zzerj zzerjVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzerjVar;
        this.zzc = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzerd zzerdVar = new zzerd(this.zzb, this.zzc, continuation);
        zzerdVar.zzd = obj;
        return zzerdVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzerd) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        Object objZzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                coroutineScope = (CoroutineScope) this.zzd;
                zzerj zzerjVar = this.zzb;
                nkm nkmVarZza = zzerjVar.zzc.zza(this.zzc, "/bridge_mode/bridge_mode/", zzerjVar.zzi);
                this.zzd = coroutineScope;
                this.zza = 1;
                objZzb = zzbiy.zzb(nkmVarZza, this);
                if (objZzb != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                ResultKt.throwOnFailure(obj);
                throw new KotlinNothingValueException();
            }
            coroutineScope = (CoroutineScope) this.zzd;
            ResultKt.throwOnFailure(obj);
            objZzb = ((Result) obj).getZza();
            CoroutineScope coroutineScope2 = coroutineScope;
            Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzb);
            if (objM4798errorOrNullimpl == null) {
                zzerj zzerjVar2 = this.zzb;
                zzerjVar2.zzf(BuildersKt__Builders_commonKt.async$default(coroutineScope2, null, null, new zzerc(zzerjVar2, this.zzc, null), 3, null));
                this.zzd = null;
                this.zza = 2;
                if (DelayKt.awaitCancellation(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                throw new KotlinNothingValueException();
            }
            Result resultM4794boximpl = Result.m4794boximpl(Result.INSTANCE.createFailure(new IllegalStateException("Failed to register data listener.", (Exception) objM4798errorOrNullimpl)));
            String str = this.zzc;
            String str2 = zzerk.zza;
            if (Log.isLoggable(str2, 4)) {
                Iterator<String> it = StringsKt.chunked("Removing data listener for node: ".concat(String.valueOf(str)), 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str2, it.next());
                }
            }
            zzerj zzerjVar3 = this.zzb;
            zzerjVar3.zzc.zzf(str, "/bridge_mode/bridge_mode/", zzerjVar3.zzi);
            return resultM4794boximpl;
        } catch (Throwable th) {
            String str3 = this.zzc;
            String str4 = zzerk.zza;
            if (Log.isLoggable(str4, 4)) {
                Iterator<String> it2 = StringsKt.chunked("Removing data listener for node: ".concat(String.valueOf(str3)), 4064 - str4.length()).iterator();
                while (it2.hasNext()) {
                    Log.i(str4, it2.next());
                }
            }
            zzerj zzerjVar4 = this.zzb;
            zzerjVar4.zzc.zzf(str3, "/bridge_mode/bridge_mode/", zzerjVar4.zzi);
            throw th;
        }
    }
}
