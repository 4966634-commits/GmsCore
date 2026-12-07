package com.google.android.libraries.wear.companion.init.boot;

import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.libraries.wear.companion.companiondevicemanager.internal.CdmAssociationManager;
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

/* loaded from: classes4.dex */
final class zzd extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ WearBootReceiver zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzd(WearBootReceiver wearBootReceiver, Continuation continuation) {
        super(2, continuation);
        this.zzb = wearBootReceiver;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzd(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzd) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            CdmAssociationManager cdmAssociationManager = this.zzb.zza;
            if (cdmAssociationManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cdmAssociationManager");
                cdmAssociationManager = null;
            }
            this.zza = 1;
            if (cdmAssociationManager.zzh(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        String str = WearBootReceiver.zze;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("Completed cleaning obsolete associations", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        return Unit.INSTANCE;
    }
}
