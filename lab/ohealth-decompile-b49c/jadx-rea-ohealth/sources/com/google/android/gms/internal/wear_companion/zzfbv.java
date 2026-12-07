package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.protogen.manager.SettingResult;
import java.util.Iterator;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes3.dex */
public final class zzfbv extends SuspendLambda implements Function3 {
    int zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zzfca zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfbv(Continuation continuation, zzfca zzfcaVar) {
        super(3, continuation);
        this.zzc = zzfcaVar;
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        zzfbv zzfbvVar = new zzfbv((Continuation) obj3, this.zzc);
        zzfbvVar.zzd = (FlowCollector) obj;
        zzfbvVar.zzb = obj2;
        return zzfbvVar.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            FlowCollector flowCollector = (FlowCollector) this.zzd;
            SettingResult settingResult = (SettingResult) this.zzb;
            String str = zzfcb.zza;
            if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
                new StringBuilder(String.valueOf(settingResult).length() + 15);
                Objects.toString(settingResult);
                Iterator<String> it = StringsKt.chunked("Setting state: ".concat(String.valueOf(settingResult)), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str, it.next());
                }
            }
            Flow zzfbyVar = Intrinsics.areEqual((Boolean) settingResult.getValue(), Boxing.boxBoolean(true)) ? new zzfby(this.zzc.zzf) : StateFlowKt.MutableStateFlow(Boxing.boxBoolean(false));
            this.zza = 1;
            if (FlowKt.emitAll(flowCollector, zzfbyVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
