package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzcaj extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzcas zzb;
    final /* synthetic */ zzel zzc;
    final /* synthetic */ String zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcaj(zzcas zzcasVar, zzel zzelVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzcasVar;
        this.zzc = zzelVar;
        this.zzd = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzcaj(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcaj) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002d, code lost:
    
        if (r8 == r0) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004d  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        SuccessOrFailure successOrFailure;
        String[] strArr;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzcas zzcasVar = this.zzb;
            zzel zzelVar = this.zzc;
            Intrinsics.checkNotNull(zzelVar);
            this.zza = 1;
            obj = BuildersKt.withContext(zzcasVar.zzf.zza(), new zzcam(zzelVar, zzcasVar, null), this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        successOrFailure = i != 1 ? (SuccessOrFailure) obj : null;
        if (successOrFailure != null || !successOrFailure.isSuccess()) {
            String str = this.zzd;
            strArr = zzcas.zzy;
            if (Log.isLoggable(strArr[0], 5)) {
                for (String str2 : StringsKt.chunked("Unable to send receipt ACK to: ".concat(String.valueOf(str)), (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str3 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                    sb.append(str3);
                    sb.append(" ");
                    sb.append(str2);
                    Log.w(strArr[0], sb.toString());
                }
            }
        }
        return Unit.INSTANCE;
        String str4 = this.zzd;
        zzev zzevVar = (zzev) obj;
        if (str4 == null) {
            if (successOrFailure != null) {
                String str5 = this.zzd;
                strArr = zzcas.zzy;
                if (Log.isLoggable(strArr[0], 5)) {
                }
            }
            return Unit.INSTANCE;
        }
        zzcas zzcasVar2 = this.zzb;
        this.zza = 2;
        obj = zzcasVar2.zzH(str4, zzevVar, this);
    }
}
