package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.protogen.SettingSpec;
import com.google.android.libraries.wear.protogen.manager.SettingResult;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzinp extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzins zzb;
    final /* synthetic */ SettingSpec zzc;
    final /* synthetic */ String zzd;
    final /* synthetic */ zzbpe zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzinp(zzins zzinsVar, SettingSpec settingSpec, String str, zzbpe zzbpeVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzinsVar;
        this.zzc = settingSpec;
        this.zzd = str;
        this.zze = zzbpeVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzinp(this.zzb, this.zzc, this.zzd, this.zze, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzinp) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzins zzinsVar = this.zzb;
            SettingSpec settingSpec = this.zzc;
            String str = this.zzd;
            this.zza = 1;
            obj = zzins.zzi(zzinsVar, settingSpec, str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.zze.zzb((SettingResult) obj);
        return Unit.INSTANCE;
    }
}
