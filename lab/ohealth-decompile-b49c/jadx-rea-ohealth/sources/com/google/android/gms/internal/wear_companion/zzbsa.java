package com.google.android.gms.internal.wear_companion;

import android.util.Log;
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
final class zzbsa extends SuspendLambda implements Function2 {
    final /* synthetic */ com.google.android.libraries.wear.companion.accounts.internal.zzo zza;
    final /* synthetic */ zzbse zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbsa(com.google.android.libraries.wear.companion.accounts.internal.zzo zzoVar, zzbse zzbseVar, Continuation continuation) {
        super(2, continuation);
        this.zza = zzoVar;
        this.zzb = zzbseVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzbsa(this.zza, this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbsa) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        com.google.android.libraries.wear.companion.accounts.internal.zzo zzoVar = this.zza;
        if (zzoVar instanceof com.google.android.libraries.wear.companion.accounts.internal.zzm) {
            String str = zzbsf.zza;
            if (Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("read from SmartSetup stream", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            zzbpg zzbpgVar = this.zzb.zzr;
            if (zzbpgVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("resultValueStreamSourceImpl");
                zzbpgVar = null;
            }
            zzbpgVar.zzb(new com.google.android.libraries.wear.companion.accounts.internal.zzg(((com.google.android.libraries.wear.companion.accounts.internal.zzm) zzoVar).zza()));
        } else if (zzoVar instanceof com.google.android.libraries.wear.companion.accounts.internal.zzn) {
            this.zzb.zzw(((com.google.android.libraries.wear.companion.accounts.internal.zzn) zzoVar).zza());
        }
        return Unit.INSTANCE;
    }
}
