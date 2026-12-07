package com.google.android.libraries.wear.companion.setup.status.impl;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.internal.wear_companion.zzgpt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
final class zzl extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzc = 0;
    /* synthetic */ Object zza;
    final /* synthetic */ zzm zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzl(zzm zzmVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzmVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzl zzlVar = new zzl(this.zzb, continuation);
        zzlVar.zza = obj;
        return zzlVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzl) create((zzgpt) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        final zzgpt setupStatus = (zzgpt) this.zza;
        zzn.zza.zzg(new Function0() { // from class: com.google.android.libraries.wear.companion.setup.status.impl.zzk
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                zzgpt zzgptVar = setupStatus;
                StringBuilder sb = new StringBuilder(String.valueOf(zzgptVar).length() + 41);
                sb.append("Propagating status ");
                sb.append(zzgptVar);
                sb.append(" to persistent process");
                return sb.toString();
            }
        });
        Context appContext = this.zzb.zza;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(setupStatus, "setupStatus");
        Intent intent = new Intent(appContext, (Class<?>) PersistentSetupStatusReceiver.class);
        intent.setAction("com.google.android.libraries.wear.companion.setup.status.ACTION_SETUP_STATUS_CHANGED");
        intent.putExtra("SETUP_STATUS", setupStatus);
        appContext.sendBroadcast(intent);
        return Unit.INSTANCE;
    }
}
