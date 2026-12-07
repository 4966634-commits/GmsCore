package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.MessageEvent;
import com.google.android.libraries.wear.companion.accounts.AccountsTransferResult;
import java.util.Iterator;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzbqu extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ MessageEvent zzb;
    final /* synthetic */ zzbqv zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbqu(MessageEvent messageEvent, zzbqv zzbqvVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = messageEvent;
        this.zzc = zzbqvVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzbqu(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbqu) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objZzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            objZzb = obj;
        } else {
            String str = zzbqv.zze;
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("starting accounts transfer", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str, it.next());
                }
            }
            MessageEvent messageEvent = this.zzb;
            byte[] data = messageEvent.getData();
            com.google.android.libraries.wear.companion.accounts.internal.zza zzaVarZza = data != null ? com.google.android.libraries.wear.companion.accounts.internal.zza.zza(data) : null;
            byte[] data2 = messageEvent.getData();
            if (data2 != null && data2.length > 0) {
                if ((zzaVarZza != null ? zzaVarZza.zzb() : null) == null) {
                    String str2 = zzbqv.zze;
                    if (Log.isLoggable(str2, 5)) {
                        Iterator<String> it2 = StringsKt.chunked("Transfer options were sent but unable to be decoded", 4064 - str2.length()).iterator();
                        while (it2.hasNext()) {
                            Log.w(str2, it2.next());
                        }
                    }
                }
            }
            com.google.android.libraries.wear.companion.accounts.internal.zzc zzcVar = this.zzc.zzc;
            String sourceNodeId = messageEvent.getSourceNodeId();
            Intrinsics.checkNotNullExpressionValue(sourceNodeId, "getSourceNodeId(...)");
            com.google.android.libraries.wear.companion.accounts.internal.zzb zzbVarZzb = zzaVarZza != null ? zzaVarZza.zzb() : null;
            this.zza = 1;
            objZzb = zzcVar.zzb(sourceNodeId, ((494 & 2) == 0) & false, ((494 & 4) == 0) & false, (494 & 8) != 0 ? null : null, (494 & 16) != 0 ? null : zzbVarZzb, (494 & 32) != 0 ? null : null, (494 & 64) != 0 ? null : null, ((494 & 128) == 0) & false, false, this);
            if (objZzb == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        AccountsTransferResult accountsTransferResult = (AccountsTransferResult) objZzb;
        String str3 = zzbqv.zze;
        if (zzbne.zza() ? Log.isLoggable(str3, 3) : Log.isLoggable(str3, 4)) {
            new StringBuilder(String.valueOf(accountsTransferResult).length() + 29);
            Objects.toString(accountsTransferResult);
            Iterator<String> it3 = StringsKt.chunked("accounts transfer completed: ".concat(String.valueOf(accountsTransferResult)), 4064 - str3.length()).iterator();
            while (it3.hasNext()) {
                Log.d(str3, it3.next());
            }
        }
        return Unit.INSTANCE;
    }
}
