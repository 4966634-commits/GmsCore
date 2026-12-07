package com.google.android.gms.internal.wear_companion;

import android.graphics.Rect;
import android.hardware.Camera;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
public final class zzdpf implements FlowCollector {
    final /* synthetic */ FlowCollector zza;
    final /* synthetic */ zzdpn zzb;

    public zzdpf(FlowCollector flowCollector, zzdpn zzdpnVar) {
        this.zza = flowCollector;
        this.zzb = zzdpnVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, Continuation continuation) {
        zzdpe zzdpeVar;
        if (continuation instanceof zzdpe) {
            zzdpeVar = (zzdpe) continuation;
            int i = zzdpeVar.zzb;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdpeVar.zzb = i - Integer.MIN_VALUE;
            } else {
                zzdpeVar = new zzdpe(this, continuation);
            }
        }
        Object obj2 = zzdpeVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdpeVar.zzb;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            FlowCollector flowCollector = this.zza;
            Triple triple = (Triple) obj;
            String strZzs = zzdpn.zzs(this.zzb, (byte[]) triple.getFirst(), (Camera.Size) triple.getSecond(), (Rect) triple.getThird());
            zzdpeVar.zzb = 1;
            if (flowCollector.emit(strZzs, zzdpeVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj2);
        }
        return Unit.INSTANCE;
    }
}
