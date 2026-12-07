package com.google.android.gms.internal.wear_companion;

import android.app.AppOpsManager;
import android.os.Process;
import android.util.Log;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
final class zzels extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzc = 0;
    int zza;
    final /* synthetic */ zzelx zzb;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzels(zzelx zzelxVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzelxVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzb(zzelx zzelxVar, AppOpsManager.OnOpChangedListener onOpChangedListener) {
        zzelx.zzh(zzelxVar).stopWatchingMode(onOpChangedListener);
        String str = zzelx.zzh;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("Stopped watching app-op mode.", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzels zzelsVar = new zzels(this.zzb, continuation);
        zzelsVar.zzd = obj;
        return zzelsVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzels) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            final ProducerScope producerScope = (ProducerScope) this.zzd;
            final zzelx zzelxVar = this.zzb;
            final AppOpsManager.OnOpChangedListener onOpChangedListener = new AppOpsManager.OnOpChangedListener() { // from class: com.google.android.gms.internal.wear_companion.zzelr
                @Override // android.app.AppOpsManager.OnOpChangedListener
                public final /* synthetic */ void onOpChanged(String str, String str2) {
                    if (!zzems.zza.zza(producerScope.mo6364trySendJP2dKIU(Boolean.valueOf(zzelx.zzh(zzelxVar).noteOpNoThrow(str, Process.myUid(), str2, null, null) == 0)))) {
                        throw new IllegalStateException("Failed to send app-op state update.");
                    }
                }
            };
            zzelx.zzh(zzelxVar).startWatchingMode("android:media_routing_control", zzelxVar.zzb.getPackageName(), onOpChangedListener);
            Function0 function0 = new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzelq
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    return zzels.zzb(zzelxVar, onOpChangedListener);
                }
            };
            this.zza = 1;
            if (ProduceKt.awaitClose(producerScope, function0, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
