package com.google.android.gms.internal.wear_companion;

import android.service.notification.StatusBarNotification;
import androidx.annotation.AnyThread;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes3.dex */
public final class zzekj {
    private final MutableStateFlow zza;
    private final StateFlow zzb;

    public zzekj() {
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(zzekh.zzc);
        this.zza = MutableStateFlow;
        this.zzb = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final StateFlow zza() {
        return this.zzb;
    }

    @AnyThread
    public final void zzb(StatusBarNotification sbn) {
        MutableStateFlow mutableStateFlow;
        Object value;
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        do {
            mutableStateFlow = this.zza;
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, ((zzekh) value).zza(sbn)));
    }

    @AnyThread
    public final void zzc(StatusBarNotification sbn) {
        MutableStateFlow mutableStateFlow;
        Object value;
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        do {
            mutableStateFlow = this.zza;
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, ((zzekh) value).zzb(sbn)));
    }
}
