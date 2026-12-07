package com.google.android.libraries.wear.companion.bondloss;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* loaded from: classes4.dex */
public final class zzb {
    private final Map zza = new LinkedHashMap();

    public final Object zza(String str, BondLossEvent bondLossEvent, Continuation continuation) {
        Object objEmit;
        MutableSharedFlow mutableSharedFlow = (MutableSharedFlow) this.zza.get(str);
        return (mutableSharedFlow == null || (objEmit = mutableSharedFlow.emit(bondLossEvent, continuation)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objEmit;
    }
}
