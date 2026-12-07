package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.watch.Watch;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzfuo extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ List zzc;
    final /* synthetic */ Ref.ObjectRef zzd;
    final /* synthetic */ zzfut zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfuo(List list, Ref.ObjectRef objectRef, zzfut zzfutVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = list;
        this.zzd = objectRef;
        this.zze = zzfutVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzfuo(this.zzc, this.zzd, this.zze, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfuo) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        T t;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zzb != 0) {
            List list = (List) this.zza;
            ResultKt.throwOnFailure(obj);
            t = list;
        } else {
            ResultKt.throwOnFailure(obj);
            List list2 = this.zzc;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list2) {
                if (!((Watch) obj2).isEmulator()) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String strOrNull = ((Watch) it.next()).getMacAddress().orNull();
                if (strOrNull != null) {
                    arrayList2.add(strOrNull);
                }
            }
            Ref.ObjectRef objectRef = this.zzd;
            List listMinus = CollectionsKt.minus((Iterable) arrayList2, (Iterable) objectRef.element);
            zzfut zzfutVar = this.zze;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : list2) {
                Watch watch = (Watch) obj3;
                if (!watch.isEmulator() && CollectionsKt.contains(listMinus, watch.getMacAddress().orNull())) {
                    arrayList3.add(obj3);
                }
            }
            zzfut.zzg(zzfutVar, arrayList3);
            List listMinus2 = CollectionsKt.minus((Iterable) objectRef.element, (Iterable) arrayList2);
            this.zza = arrayList2;
            this.zzb = 1;
            if (zzfutVar.zzu(listMinus2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            t = arrayList2;
        }
        this.zzd.element = t;
        return Unit.INSTANCE;
    }
}
