package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzdru implements zzdrn {
    private final zzdrw zza;
    private final zzdry zzb;
    private final zzbib zzc;

    public zzdru(zzdrw incomingCallClientImplV1, zzdry incomingCallClientImplV2, zzbib capabilityManager) {
        Intrinsics.checkNotNullParameter(incomingCallClientImplV1, "incomingCallClientImplV1");
        Intrinsics.checkNotNullParameter(incomingCallClientImplV2, "incomingCallClientImplV2");
        Intrinsics.checkNotNullParameter(capabilityManager, "capabilityManager");
        this.zza = incomingCallClientImplV1;
        this.zzb = incomingCallClientImplV2;
        this.zzc = capabilityManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00b9, code lost:
    
        if (r10.invoke(r9, r4) == r0) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzf(Function2 function2, Continuation continuation) {
        zzdrr zzdrrVar;
        if (continuation instanceof zzdrr) {
            zzdrrVar = (zzdrr) continuation;
            int i = zzdrrVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdrrVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzdrrVar = new zzdrr(this, continuation);
            }
        }
        zzdrr zzdrrVar2 = zzdrrVar;
        Object objZzc = zzdrrVar2.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdrrVar2.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzc);
            zzbib zzbibVar = this.zzc;
            String strZza = zzfs.zzi.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getCapability(...)");
            zzdrrVar2.zza = function2;
            zzdrrVar2.zzd = 1;
            objZzc = zzbibVar.zzc(strZza, false, zzdrrVar2);
            if (objZzc != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzc);
            return Unit.INSTANCE;
        }
        function2 = (Function2) zzdrrVar2.zza;
        ResultKt.throwOnFailure(objZzc);
        Set set = (Set) objZzc;
        String str = zzdrv.zza;
        if (Log.isLoggable(str, 4)) {
            new StringBuilder(String.valueOf(set).length() + 16);
            Objects.toString(set);
            Iterator<String> it = StringsKt.chunked("supportedNodes: ".concat(String.valueOf(set)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        Boolean boolBoxBoolean = Boxing.boxBoolean(!((Collection) objZzc).isEmpty());
        zzdrrVar2.zza = null;
        zzdrrVar2.zzd = 2;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdrn
    public final Object zza(String str, Continuation continuation) {
        Object objZzf = zzf(new zzdrs(this, str, null), continuation);
        return objZzf == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzf : Unit.INSTANCE;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdrn
    public final Object zzb(Continuation continuation) {
        Object objZzf = zzf(new zzdrt(this, null), continuation);
        return objZzf == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzf : Unit.INSTANCE;
    }
}
