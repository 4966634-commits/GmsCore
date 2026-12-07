package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataItem;
import com.google.android.libraries.wear.companion.settings.notifications.AppType;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
final class zzgfh extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;
    final /* synthetic */ List zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgfh(List list, Continuation continuation) {
        super(2, continuation);
        this.zzb = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzgfh zzgfhVar = new zzgfh(this.zzb, continuation);
        zzgfhVar.zza = obj;
        return zzgfhVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgfh) create((DataItem) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        DataItem dataItem = (DataItem) this.zza;
        String lastPathSegment = dataItem.getUri().getLastPathSegment();
        if (lastPathSegment != null) {
            zzadg zzadgVarZza = zzadg.zza(dataItem.getData());
            this.zzb.add(new zzgag(new zzgab(lastPathSegment, AppType.WATCH), zzadgVarZza.zzb(), zzadgVarZza.zzc()));
        }
        return Unit.INSTANCE;
    }
}
