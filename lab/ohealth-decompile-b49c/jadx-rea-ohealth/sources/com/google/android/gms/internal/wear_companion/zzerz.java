package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import java.util.Iterator;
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
final class zzerz extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzesa zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzack zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzerz(zzesa zzesaVar, String str, zzack zzackVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzesaVar;
        this.zzc = str;
        this.zzd = zzackVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzerz(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzerz) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        zzerz zzerzVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            zzerzVar = this;
        } else {
            String str = this.zzc;
            String str2 = zzesb.zza;
            if (Log.isLoggable(str2, 4)) {
                Iterator<String> it = StringsKt.chunked("Sending dismissal info for path: ".concat(String.valueOf(str)), 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str2, it.next());
                }
            }
            zzesa zzesaVar = this.zzb;
            zzack zzackVar = this.zzd;
            zzbji zzbjiVar = zzesaVar.zzc;
            byte[] bArrZza = zzackVar.zza();
            Intrinsics.checkNotNullExpressionValue(bArrZza, "toByteArray(...)");
            this.zza = 1;
            zzerzVar = this;
            obj = zzbji.zzb(zzbjiVar, str, bArrZza, null, false, zzerzVar, 12, null);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        zzesa zzesaVar2 = zzerzVar.zzb;
        if (((SuccessOrFailure) obj).isSuccess()) {
            String str3 = zzesb.zza;
            if (Log.isLoggable(str3, 4)) {
                Iterator<String> it2 = StringsKt.chunked("Successfully dismissed notification on watch.", 4064 - str3.length()).iterator();
                while (it2.hasNext()) {
                    Log.i(str3, it2.next());
                }
            }
            zzesaVar2.zza.zzd(zzezs.zzp, zzbge.zza);
            return obj;
        }
        String str4 = zzesb.zza;
        if (Log.isLoggable(str4, 6)) {
            Iterator<String> it3 = StringsKt.chunked("Failed to write notification dismissal to watch.", 4064 - str4.length()).iterator();
            while (it3.hasNext()) {
                Log.e(str4, it3.next());
            }
        }
        zzesaVar2.zza.zzd(zzezs.zzq, zzbge.zza);
        return obj;
    }
}
