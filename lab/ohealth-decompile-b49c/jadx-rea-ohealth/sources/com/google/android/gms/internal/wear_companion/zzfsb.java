package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.protogen.SharedSetting;
import com.google.android.libraries.wear.protogen.manager.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
public final class zzfsb implements Flow {
    private final /* synthetic */ Flow zza;
    private final SharedSetting zzb;

    public zzfsb(SharedSetting setting, a manager) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.zza = FlowKt.callbackFlow(new zzfsa(manager, setting, null));
        this.zzb = setting;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        return this.zza.collect(flowCollector, continuation);
    }

    public final zzfrx zza(Object obj) {
        Object fallbackValue = this.zzb.getFallbackValue();
        if (fallbackValue != null) {
            obj = fallbackValue;
        }
        return new zzfrx(this, obj);
    }
}
