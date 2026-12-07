package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes3.dex */
public final class zzidi {
    private final MutableSharedFlow zza;
    private final Flow zzb;

    public zzidi() {
        MutableSharedFlow mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.zza = mutableSharedFlowMutableSharedFlow$default;
        this.zzb = FlowKt.distinctUntilChanged(mutableSharedFlowMutableSharedFlow$default);
    }

    public final Flow zza() {
        return this.zzb;
    }

    public final Object zzb(zziby zzibyVar, Continuation continuation) {
        String str = zzidj.zza;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            new StringBuilder(zzibyVar.toString().length() + 17);
            zzibyVar.toString();
            Iterator<String> it = StringsKt.chunked("Moving to state: ".concat(zzibyVar.toString()), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        Object objEmit = this.zza.emit(zzibyVar, continuation);
        return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }
}
