package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.settings.notifications.NotificationMuteState;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzgbs extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzgch zzb;
    final /* synthetic */ Iterable zzc;
    final /* synthetic */ boolean zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgbs(zzgch zzgchVar, Iterable iterable, boolean z, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzgchVar;
        this.zzc = iterable;
        this.zzd = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzgbs(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgbs) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            return obj;
        }
        zzgch zzgchVar = this.zzb;
        Iterable iterable = this.zzc;
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, zzgcp.zza.zzb((NotificationMuteState) it.next()));
        }
        boolean z = this.zzd;
        this.zza = 1;
        Object objZzu = zzgchVar.zzu(arrayList, z, this);
        return objZzu == coroutine_suspended ? coroutine_suspended : objZzu;
    }
}
