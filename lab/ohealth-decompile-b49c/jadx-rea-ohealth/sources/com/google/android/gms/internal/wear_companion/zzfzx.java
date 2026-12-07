package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.protogen.SettingSpec;
import com.google.android.libraries.wear.protogen.WatchSpecificSetting;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzfzx extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ Object zzb;
    final /* synthetic */ zzfzy zzc;
    final /* synthetic */ SettingSpec zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfzx(Object obj, zzfzy zzfzyVar, SettingSpec settingSpec, Continuation continuation) {
        super(2, continuation);
        this.zzb = obj;
        this.zzc = zzfzyVar;
        this.zzd = settingSpec;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzfzx(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfzx) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            Object obj2 = this.zzb;
            if (obj2 instanceof Boolean) {
                zzfzy zzfzyVar = this.zzc;
                SettingSpec settingSpec = this.zzd;
                zzbuo zzbuoVar = zzfzyVar.zzc;
                String str = zzfzyVar.zza;
                WatchSpecificSetting watchSpecificSetting = (WatchSpecificSetting) settingSpec;
                zzck zzckVar = ((Boolean) obj2).booleanValue() ? zzck.ADDED : zzck.REMOVED;
                this.zza = 1;
                if (zzbuoVar.zzd(str, watchSpecificSetting, zzckVar, null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
