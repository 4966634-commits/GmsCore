package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.settings.notifications.App;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final class zzgdx extends SuspendLambda implements Function2 {
    int zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zzgeh zzc;
    final /* synthetic */ List zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgdx(zzgeh zzgehVar, List list, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzgehVar;
        this.zzd = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzgdx zzgdxVar = new zzgdx(this.zzc, this.zzd, continuation);
        zzgdxVar.zzb = obj;
        return zzgdxVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgdx) create((zzbjb) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzbjb zzbjbVar = (zzbjb) this.zzb;
            zzcd zzcdVarZzg = zzcd.zzg(zzbjbVar.zzb());
            Intrinsics.checkNotNullExpressionValue(zzcdVarZzg, "parseFrom(...)");
            if (!zzcdVarZzg.zzd()) {
                return Unit.INSTANCE;
            }
            zzgeh zzgehVar = this.zzc;
            Map mapZzc = zzbjbVar.zzc();
            this.zza = 1;
            obj = zzgehVar.zzm(zzcdVarZzg, mapZzc, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.zzd.add((App) obj);
        return Unit.INSTANCE;
    }
}
