package com.google.android.gms.internal.wear_companion;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
final class zzejz implements FlowCollector {
    final /* synthetic */ Ref.ObjectRef zza;
    final /* synthetic */ Function2 zzb;
    final /* synthetic */ FlowCollector zzc;
    final /* synthetic */ Function2 zzd;

    public zzejz(Ref.ObjectRef objectRef, Function2 function2, FlowCollector flowCollector, Function2 function22) {
        this.zza = objectRef;
        this.zzb = function2;
        this.zzc = flowCollector;
        this.zzd = function22;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00dd, code lost:
    
        if (r11 == r1) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0116, code lost:
    
        if (r9.emit(r10, r0) == r1) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r10v12, types: [T, java.util.Map] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00cb -> B:36:0x00e0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00dd -> B:36:0x00e0). Please report as a decompilation issue!!! */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Collection collection, Continuation continuation) {
        zzejy zzejyVar;
        Set set;
        Iterator it;
        Collection arrayList;
        Iterator it2;
        Ref.ObjectRef objectRef;
        Function2 function2;
        if (continuation instanceof zzejy) {
            zzejyVar = (zzejy) continuation;
            int i = zzejyVar.zzh;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzejyVar.zzh = i - Integer.MIN_VALUE;
            } else {
                zzejyVar = new zzejy(this, continuation);
            }
        }
        Object objInvoke = zzejyVar.zzf;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzejyVar.zzh;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            set = CollectionsKt.toSet(collection);
            it = SetsKt.minus(((Map) this.zza.element).keySet(), (Iterable) set).iterator();
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objInvoke);
                    return Unit.INSTANCE;
                }
                Object next = zzejyVar.zze;
                it2 = (Iterator) zzejyVar.zzd;
                arrayList = (Collection) zzejyVar.zzc;
                function2 = (Function2) zzejyVar.zzb;
                objectRef = (Ref.ObjectRef) zzejyVar.zza;
                ResultKt.throwOnFailure(objInvoke);
                Pair pair = objInvoke == null ? TuplesKt.to(next, objInvoke) : null;
                if (pair != null) {
                    arrayList.add(pair);
                }
                if (it2.hasNext()) {
                    next = it2.next();
                    objInvoke = ((Map) objectRef.element).get(next);
                    if (objInvoke == null) {
                        zzejyVar.zza = objectRef;
                        zzejyVar.zzb = function2;
                        zzejyVar.zzc = arrayList;
                        zzejyVar.zzd = it2;
                        zzejyVar.zze = next;
                        zzejyVar.zzh = 2;
                        objInvoke = function2.invoke(next, zzejyVar);
                    }
                    if (objInvoke == null) {
                    }
                    if (pair != null) {
                    }
                    if (it2.hasNext()) {
                    }
                } else {
                    ?? map = MapsKt.toMap((List) arrayList);
                    this.zza.element = map;
                    FlowCollector flowCollector = this.zzc;
                    List list = CollectionsKt.toList(map.values());
                    zzejyVar.zza = null;
                    zzejyVar.zzb = null;
                    zzejyVar.zzc = null;
                    zzejyVar.zzd = null;
                    zzejyVar.zze = null;
                    zzejyVar.zzh = 3;
                }
                return coroutine_suspended;
            }
            it = (Iterator) zzejyVar.zzb;
            set = (Set) zzejyVar.zza;
            ResultKt.throwOnFailure(objInvoke);
        }
        while (it.hasNext()) {
            Object next2 = it.next();
            Function2 function22 = this.zzb;
            Object obj = ((Map) this.zza.element).get(next2);
            if (obj == null) {
                throw new IllegalStateException("Required value was null.");
            }
            zzejyVar.zza = set;
            zzejyVar.zzb = it;
            zzejyVar.zzh = 1;
            if (function22.invoke(obj, zzejyVar) == coroutine_suspended) {
                break;
            }
        }
        Ref.ObjectRef objectRef2 = this.zza;
        Function2 function23 = this.zzd;
        arrayList = new ArrayList();
        it2 = set.iterator();
        objectRef = objectRef2;
        function2 = function23;
        if (it2.hasNext()) {
        }
        return coroutine_suspended;
    }
}
