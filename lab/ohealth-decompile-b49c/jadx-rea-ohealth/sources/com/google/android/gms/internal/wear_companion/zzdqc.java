package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.watch.Watch;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
final class zzdqc implements FlowCollector {
    final /* synthetic */ zzdqj zza;

    public zzdqc(zzdqj zzdqjVar) {
        this.zza = zzdqjVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(List list, Continuation continuation) {
        zzdqb zzdqbVar;
        Iterator it;
        if (continuation instanceof zzdqb) {
            zzdqbVar = (zzdqb) continuation;
            int i = zzdqbVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdqbVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzdqbVar = new zzdqb(this, continuation);
            }
        }
        Object obj = zzdqbVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdqbVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            it = list.iterator();
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) zzdqbVar.zza;
            ResultKt.throwOnFailure(obj);
        }
        while (it.hasNext()) {
            Watch watch = (Watch) it.next();
            zzdqj zzdqjVar = this.zza;
            zzdqbVar.zza = it;
            zzdqbVar.zzd = 1;
            if (zzdqjVar.zzj(watch, zzdqbVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
