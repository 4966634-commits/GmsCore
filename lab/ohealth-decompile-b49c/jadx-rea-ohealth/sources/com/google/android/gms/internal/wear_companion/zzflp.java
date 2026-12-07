package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.ConsentClient;
import com.google.android.gms.wearable.ConsentInfo;
import com.google.android.libraries.wear.common.result.Result;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzflp extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzflr zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzflp(zzflr zzflrVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzflrVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzflp(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzflp) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x008c, code lost:
    
        if (r8 != r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00e2, code lost:
    
        if (r8 == r0) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0042 A[PHI: r8
  0x0042: PHI (r8v6 java.lang.Object) = (r8v5 java.lang.Object), (r8v16 java.lang.Object) binds: [B:15:0x0040, B:5:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objZzd;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        if (i != 0) {
            ResultKt.throwOnFailure(obj);
            objZzd = ((Result) obj).getZza();
            if (i == 1) {
                zzflr zzflrVar = this.zzb;
                if (Result.m4803isSuccessimpl(objZzd)) {
                    zzflrVar.zzu(true);
                }
                Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzd);
                if (objM4798errorOrNullimpl != null) {
                    Exception exc = (Exception) objM4798errorOrNullimpl;
                    String str = zzfls.zza;
                    if (Log.isLoggable(str, 5)) {
                        Iterator<String> it = StringsKt.chunked("Could not register listener!", 4064 - str.length()).iterator();
                        while (it.hasNext()) {
                            Log.w(str, it.next(), exc);
                        }
                    }
                }
                zzcwp zzcwpVar = zzflrVar.zza;
                this.zza = 2;
                objZzd = zzcwpVar.zza(this);
            } else if (i != 2) {
                this.zzb.zzu(false);
                if (Result.m4803isSuccessimpl(objZzd)) {
                    boolean zBooleanValue = ((Boolean) objZzd).booleanValue();
                    String str2 = zzfls.zza;
                    if (zzbne.zza() ? Log.isLoggable(str2, 3) : Log.isLoggable(str2, 4)) {
                        StringBuilder sb = new StringBuilder(String.valueOf(zBooleanValue).length() + 41);
                        sb.append("Listener not registered. Was registered: ");
                        sb.append(zBooleanValue);
                        Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                        while (it2.hasNext()) {
                            Log.d(str2, it2.next());
                        }
                    }
                }
                Object objM4798errorOrNullimpl2 = Result.m4798errorOrNullimpl(objZzd);
                if (objM4798errorOrNullimpl2 != null) {
                    Exception exc2 = (Exception) objM4798errorOrNullimpl2;
                    String str3 = zzfls.zza;
                    if (Log.isLoggable(str3, 5)) {
                        Iterator<String> it3 = StringsKt.chunked("Could not remove OnConsentChangedListener listener", 4064 - str3.length()).iterator();
                        while (it3.hasNext()) {
                            Log.w(str3, it3.next(), exc2);
                        }
                    }
                }
            }
            zzflr zzflrVar2 = this.zzb;
            if (Result.m4803isSuccessimpl(objZzd)) {
                zzflrVar2.zzv((ConsentInfo) objZzd);
            }
            Object objM4798errorOrNullimpl3 = Result.m4798errorOrNullimpl(objZzd);
            if (objM4798errorOrNullimpl3 != null) {
                Exception exc3 = (Exception) objM4798errorOrNullimpl3;
                String str4 = zzfls.zza;
                if (Log.isLoggable(str4, 5)) {
                    Iterator<String> it4 = StringsKt.chunked("Could not get current consent status.", 4064 - str4.length()).iterator();
                    while (it4.hasNext()) {
                        Log.w(str4, it4.next(), exc3);
                    }
                }
            }
        } else {
            ResultKt.throwOnFailure(obj);
            zzflr zzflrVar3 = this.zzb;
            if (zzflrVar3.zza() && zzflrVar3.zzh) {
                if (!zzflrVar3.zzi) {
                    zzcwp zzcwpVar2 = zzflrVar3.zza;
                    ConsentClient.OnConsentChangedListener onConsentChangedListener = zzflrVar3.zzk;
                    this.zza = 1;
                    objZzd = zzcwpVar2.zzc(onConsentChangedListener, this);
                    if (objZzd != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
            } else if (zzflrVar3.zzi) {
                zzcwp zzcwpVar3 = zzflrVar3.zza;
                ConsentClient.OnConsentChangedListener onConsentChangedListener2 = zzflrVar3.zzk;
                this.zza = 3;
                objZzd = zzcwpVar3.zzd(onConsentChangedListener2, this);
            }
        }
        return Unit.INSTANCE;
    }
}
