package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.accounts.AccountsTransferResult;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzbrm extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzbrn zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbrm(zzbrn zzbrnVar, boolean z, String str, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzbrnVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzbrm(this.zzb, false, null, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbrm) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        char c;
        int i;
        Object objZzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i2 != 0) {
            objZzb = obj;
            i = 3;
            c = 1;
        } else {
            zzbrn zzbrnVar = this.zzb;
            String[] strArr = zzbrnVar.zzf;
            String str = strArr[0];
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                for (String str2 : StringsKt.chunked("starting accounts transfer", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str3 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                    sb.append(str3);
                    sb.append(" ");
                    sb.append(str2);
                    Log.d(strArr[0], sb.toString());
                }
            }
            com.google.android.libraries.wear.companion.accounts.internal.zzc zzcVarZza = zzbrnVar.zza();
            String str4 = zzbrnVar.zze;
            this.zza = 1;
            c = 1;
            i = 3;
            objZzb = zzcVarZza.zzb(str4, ((494 & 2) == 0) & false, ((494 & 4) == 0) & false, (494 & 8) != 0 ? null : null, (494 & 16) != 0 ? null : null, (494 & 32) != 0 ? null : null, (494 & 64) != 0 ? null : null, ((494 & 128) == 0) & false, false, this);
            if (objZzb == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        zzbrn zzbrnVar2 = this.zzb;
        AccountsTransferResult accountsTransferResult = (AccountsTransferResult) objZzb;
        String[] strArr2 = zzbrnVar2.zzf;
        String str5 = strArr2[0];
        if (zzbne.zza() ? Log.isLoggable(str5, i) : Log.isLoggable(str5, 4)) {
            int length = (4063 - strArr2[c].length()) - strArr2[0].length();
            new StringBuilder(String.valueOf(accountsTransferResult).length() + 29);
            Objects.toString(accountsTransferResult);
            for (String str6 : StringsKt.chunked("accounts transfer completed: ".concat(String.valueOf(accountsTransferResult)), length)) {
                String str7 = strArr2[c];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str7).length() + 1 + String.valueOf(str6).length());
                sb2.append(str7);
                sb2.append(" ");
                sb2.append(str6);
                Log.d(strArr2[0], sb2.toString());
            }
        }
        synchronized (zzbrnVar2.zzg) {
            try {
                zzbpe zzbpeVar = zzbrnVar2.zzh;
                if (zzbpeVar != null) {
                    zzbpeVar.zzb(accountsTransferResult);
                }
                zzbrnVar2.zzh = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return Unit.INSTANCE;
    }
}
