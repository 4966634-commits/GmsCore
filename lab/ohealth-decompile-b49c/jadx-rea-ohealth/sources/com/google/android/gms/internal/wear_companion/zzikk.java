package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.watch.Watch;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzikk extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzikl zzb;
    final /* synthetic */ List zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzikk(zzikl zziklVar, List list, Continuation continuation) {
        super(2, continuation);
        this.zzb = zziklVar;
        this.zzc = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzikk(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzikk) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzikl zziklVar = this.zzb;
            List list = this.zzc;
            this.zza = 1;
            obj = zziklVar.zzf(list, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            String peerId = ((Watch) it.next()).getPeerId();
            String str = zzikl.zze;
            if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
                Iterator<String> it2 = StringsKt.chunked(zzijf.zza((byte) 45, peerId, "Starting photo sync from listener for watch ", "."), 4064 - str.length()).iterator();
                while (it2.hasNext()) {
                    Log.d(str, it2.next());
                }
            }
            this.zzb.zzc.zza(peerId);
        }
        return Unit.INSTANCE;
    }
}
