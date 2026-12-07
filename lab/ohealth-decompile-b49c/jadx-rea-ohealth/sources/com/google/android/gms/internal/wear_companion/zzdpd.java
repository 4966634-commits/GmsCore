package com.google.android.gms.internal.wear_companion;

import android.hardware.Camera;
import androidx.compose.foundation.BasicTooltipDefaults;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;

/* loaded from: classes3.dex */
final class zzdpd extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzdpn zzb;
    private /* synthetic */ Object zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdpd(zzdpn zzdpnVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzdpnVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzdpd zzdpdVar = new zzdpd(this.zzb, continuation);
        zzdpdVar.zzc = obj;
        return zzdpdVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdpd) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0033 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x0029 -> B:11:0x002c). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zza != 0) {
            coroutineScope = (CoroutineScope) this.zzc;
            ResultKt.throwOnFailure(obj);
            zzdpn zzdpnVar = this.zzb;
            synchronized (zzdpnVar.zzf) {
                Camera cameraZzf = zzdpnVar.zzf();
                if (cameraZzf != null) {
                    cameraZzf.autoFocus(null);
                    Unit unit = Unit.INSTANCE;
                }
            }
            if (CoroutineScopeKt.isActive(coroutineScope)) {
                return Unit.INSTANCE;
            }
            this.zzc = coroutineScope;
            this.zza = 1;
            if (DelayKt.delay(BasicTooltipDefaults.TooltipDuration, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            zzdpn zzdpnVar2 = this.zzb;
            synchronized (zzdpnVar2.zzf) {
            }
        } else {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.zzc;
            if (CoroutineScopeKt.isActive(coroutineScope)) {
            }
        }
    }
}
