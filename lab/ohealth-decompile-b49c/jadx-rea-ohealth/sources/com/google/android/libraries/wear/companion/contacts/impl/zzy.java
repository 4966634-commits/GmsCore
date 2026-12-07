package com.google.android.libraries.wear.companion.contacts.impl;

import com.google.android.gms.internal.wear_companion.zzbjb;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
final class zzy extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;
    final /* synthetic */ Set zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ Set zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzy(Set set, String str, Set set2, Continuation continuation) {
        super(2, continuation);
        this.zzb = set;
        this.zzc = str;
        this.zzd = set2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzy zzyVar = new zzy(this.zzb, this.zzc, this.zzd, continuation);
        zzyVar.zza = obj;
        return zzyVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzy) create((zzbjb) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        zzbjb zzbjbVar = (zzbjb) this.zza;
        String strZzd = zzbjbVar.zzd();
        Intrinsics.checkNotNull(strZzd);
        String strSubstring = strZzd.substring(this.zzc.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        if (!this.zzb.contains(strSubstring)) {
            Set set = this.zzd;
            String strZzd2 = zzbjbVar.zzd();
            Intrinsics.checkNotNull(strZzd2);
            set.add(strZzd2);
        }
        return Unit.INSTANCE;
    }
}
