package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.lockscreen.LockScreenConfigurationState;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzfzs extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;
    final /* synthetic */ zzfzu zzb;
    final /* synthetic */ Ref.BooleanRef zzc;
    final /* synthetic */ Ref.BooleanRef zzd;
    final /* synthetic */ zzbpg zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfzs(zzfzu zzfzuVar, Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, zzbpg zzbpgVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzfzuVar;
        this.zzc = booleanRef;
        this.zzd = booleanRef2;
        this.zze = zzbpgVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzfzs zzfzsVar = new zzfzs(this.zzb, this.zzc, this.zzd, this.zze, continuation);
        zzfzsVar.zza = obj;
        return zzfzsVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfzs) create((LockScreenConfigurationState) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        LockScreenConfigurationState lockScreenConfigurationState = (LockScreenConfigurationState) this.zza;
        String[] strArrZza = this.zzb.zza();
        if (Log.isLoggable(strArrZza[0], 4)) {
            int length = (4063 - strArrZza[1].length()) - strArrZza[0].length();
            new StringBuilder(String.valueOf(lockScreenConfigurationState).length() + 29);
            Objects.toString(lockScreenConfigurationState);
            for (String str : StringsKt.chunked("Current configuration state: ".concat(String.valueOf(lockScreenConfigurationState)), length)) {
                String str2 = strArrZza[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArrZza[0], sb.toString());
            }
        }
        if (lockScreenConfigurationState == LockScreenConfigurationState.CONFIGURED_NEW_LOCK_ON_WATCH) {
            this.zzc.element = true;
            if (this.zzd.element) {
                this.zze.zzb(lockScreenConfigurationState);
            }
        } else {
            this.zze.zzb(lockScreenConfigurationState);
        }
        return Unit.INSTANCE;
    }
}
