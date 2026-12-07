package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.init.configuration.MediaBridgingConfiguration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
final class zzecs implements FlowCollector {
    final /* synthetic */ Ref.ObjectRef zza;
    final /* synthetic */ Ref.ObjectRef zzb;
    final /* synthetic */ zzedm zzc;
    final /* synthetic */ Ref.ObjectRef zzd;
    final /* synthetic */ FlowCollector zze;

    public zzecs(Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, zzedm zzedmVar, Ref.ObjectRef objectRef3, FlowCollector flowCollector) {
        this.zza = objectRef;
        this.zzb = objectRef2;
        this.zzc = zzedmVar;
        this.zzd = objectRef3;
        this.zze = flowCollector;
    }

    /* JADX WARN: Code restructure failed: missing block: B:113:0x03e6, code lost:
    
        if (r0.emit(r17, r2) == r3) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0298, code lost:
    
        if (r1 != r3) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0333, code lost:
    
        if (r1 != r3) goto L95;
     */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x033d  */
    /* JADX WARN: Type inference failed for: r12v0, types: [T, java.util.LinkedHashMap, java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v36, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v21, types: [T, java.lang.String] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x01ee -> B:60:0x01f0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:81:0x0298 -> B:82:0x029a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:94:0x0333 -> B:95:0x0335). Please report as a decompilation issue!!! */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(zzebz zzebzVar, Continuation continuation) {
        zzecr zzecrVar;
        Iterator it;
        zzedm zzedmVar;
        Collection collection;
        zzebz zzebzVar2;
        zzebz zzebzVar3;
        Ref.ObjectRef objectRef;
        Map linkedHashMap;
        List list;
        Iterator it2;
        Iterator it3;
        Set set;
        zzedm zzedmVar2;
        Collection collection2;
        List list2;
        zzebz zzebzVar4;
        if (continuation instanceof zzecr) {
            zzecrVar = (zzecr) continuation;
            int i = zzecrVar.zzh;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzecrVar.zzh = i - Integer.MIN_VALUE;
            } else {
                zzecrVar = new zzecr(this, continuation);
            }
        }
        Object objZza = zzecrVar.zzf;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzecrVar.zzh;
        boolean z = true;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZza);
            Ref.ObjectRef objectRef2 = this.zza;
            List listZzd = zzebzVar.zzb().zzd();
            Intrinsics.checkNotNullExpressionValue(listZzd, "getSubscriptionsList(...)");
            Set set2 = CollectionsKt.toSet(listZzd);
            zzedm zzedmVar3 = this.zzc;
            ?? linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(set2, 10)), 16));
            for (Object obj : set2) {
                zzzm zzzmVar = (zzzm) obj;
                Object objZza2 = ((Map) objectRef2.element).get(zzzmVar);
                if (objZza2 == null) {
                    objZza2 = zzedmVar3.zze.zza(zzzmVar, zzedmVar3.zzg.getMediaBridgingConfiguration());
                }
                linkedHashMap2.put(obj, (zzedt) objZza2);
            }
            objectRef2.element = linkedHashMap2;
            List listZzc = zzebzVar.zzc();
            LinkedHashMap linkedHashMap3 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listZzc, 10)), 16));
            for (Object obj2 : listZzc) {
                linkedHashMap3.put(obj2, new LinkedHashSet());
            }
            for (Map.Entry entry : ((Map) objectRef2.element).entrySet()) {
                zzzm zzzmVar2 = (zzzm) entry.getKey();
                zzedt zzedtVar = (zzedt) entry.getValue();
                zzzp zzzpVarZzd = zzzmVar2.zzd();
                Integer numBoxInt = Boxing.boxInt(zzzpVarZzd.zzd());
                numBoxInt.intValue();
                if (true != zzzpVarZzd.zzc()) {
                    numBoxInt = null;
                }
                int iIntValue = numBoxInt != null ? numBoxInt.intValue() : Integer.MAX_VALUE;
                int i3 = 0;
                for (zzegc zzegcVar : zzebzVar.zzc()) {
                    int i4 = i3 + 1;
                    if (iIntValue > 0) {
                        Object obj3 = linkedHashMap3.get(zzegcVar);
                        if (obj3 == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        Set set3 = (Set) obj3;
                        if (zzedtVar.zzb(zzegcVar, i3)) {
                            set3.add(zzzmVar2);
                            iIntValue--;
                        }
                        i3 = i4;
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            it = linkedHashMap3.entrySet().iterator();
            zzedmVar = zzedmVar3;
            collection = arrayList;
            zzebzVar2 = zzebzVar;
            if (it.hasNext()) {
            }
        } else if (i2 == 1) {
            it = (Iterator) zzecrVar.zzc;
            collection = (Collection) zzecrVar.zzb;
            zzedmVar = (zzedm) zzecrVar.zza;
            zzebz zzebzVar5 = zzecrVar.zzi;
            ResultKt.throwOnFailure(objZza);
            zzeca zzecaVar = (zzeca) objZza;
            if (zzecaVar != null) {
                collection.add(zzecaVar);
            }
            zzebzVar2 = zzebzVar5;
            if (it.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it.next();
                zzegc zzegcVar2 = (zzegc) entry2.getKey();
                Set set4 = CollectionsKt.toSet((Set) entry2.getValue());
                MediaBridgingConfiguration mediaBridgingConfiguration = zzedmVar.zzg.getMediaBridgingConfiguration();
                zzecrVar.zzi = zzebzVar2;
                zzecrVar.zza = zzedmVar;
                zzecrVar.zzb = collection;
                zzecrVar.zzc = it;
                zzecrVar.zzh = 1;
                Object objZzo = zzedmVar.zzo(set4, zzegcVar2, mediaBridgingConfiguration, zzecrVar);
                if (objZzo != coroutine_suspended) {
                    zzebzVar5 = zzebzVar2;
                    objZza = objZzo;
                    zzeca zzecaVar2 = (zzeca) objZza;
                    if (zzecaVar2 != null) {
                    }
                    zzebzVar2 = zzebzVar5;
                    if (it.hasNext()) {
                        Map map = (Map) this.zza.element;
                        zzebzVar3 = zzebzVar2;
                        objectRef = this.zzb;
                        linkedHashMap = new LinkedHashMap();
                        list = (List) collection;
                        it2 = map.entrySet().iterator();
                        if (it2.hasNext()) {
                        }
                    }
                }
                return coroutine_suspended;
            }
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objZza);
                    return Unit.INSTANCE;
                }
                it3 = (Iterator) zzecrVar.zze;
                collection2 = (Collection) zzecrVar.zzd;
                zzedmVar2 = (zzedm) zzecrVar.zzc;
                set = (Set) zzecrVar.zzb;
                list2 = (List) zzecrVar.zza;
                zzebzVar4 = zzecrVar.zzi;
                ResultKt.throwOnFailure(objZza);
                zzeca zzecaVar3 = (zzeca) objZza;
                if (zzecaVar3 != null) {
                    collection2.add(zzecaVar3);
                }
                if (it3.hasNext()) {
                    List list3 = (List) collection2;
                    zzedm zzedmVar4 = this.zzc;
                    ?? Zzp = zzedmVar4.zzp(list2, list3);
                    Ref.ObjectRef objectRef3 = this.zzd;
                    zzedmVar4.zzq(Zzp, (List) objectRef3.element);
                    objectRef3.element = Zzp;
                    FlowCollector flowCollector = this.zze;
                    int iZza = zzebzVar4.zza();
                    zzzs zzzsVarZzb = zzebzVar4.zzb();
                    List list4 = list3;
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it4 = list4.iterator();
                    while (it4.hasNext()) {
                        zzehw zzehwVarZzb = ((zzeca) it4.next()).zzb();
                        if (zzehwVarZzb != null) {
                            arrayList2.add(zzehwVarZzb);
                        }
                    }
                    String strZza = zzebzVar4.zzd().zza();
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it5 = list4.iterator();
                    while (it5.hasNext()) {
                        Set setZza = ((zzeca) it5.next()).zza();
                        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(setZza, 10));
                        Iterator it6 = setZza.iterator();
                        while (it6.hasNext()) {
                            arrayList4.add(((zzzm) it6.next()).zza());
                        }
                        CollectionsKt.addAll(arrayList3, arrayList4);
                    }
                    zzedq zzedqVar = new zzedq(iZza, zzzsVarZzb, arrayList2, strZza, CollectionsKt.toSet(arrayList3));
                    zzecrVar.zzi = null;
                    zzecrVar.zza = null;
                    zzecrVar.zzb = null;
                    zzecrVar.zzc = null;
                    zzecrVar.zzd = null;
                    zzecrVar.zze = null;
                    zzecrVar.zzh = 4;
                } else {
                    zzeca zzecaVar4 = (zzeca) it3.next();
                    Set setIntersect = CollectionsKt.intersect(zzecaVar4.zza(), set);
                    zzehw zzehwVarZzb2 = zzecaVar4.zzb();
                    MediaBridgingConfiguration mediaBridgingConfiguration2 = zzedmVar2.zzg.getMediaBridgingConfiguration();
                    zzecrVar.zzi = zzebzVar4;
                    zzecrVar.zza = list2;
                    zzecrVar.zzb = set;
                    zzecrVar.zzc = zzedmVar2;
                    zzecrVar.zzd = collection2;
                    zzecrVar.zze = it3;
                    zzecrVar.zzh = 3;
                    objZza = zzedmVar2.zzo(setIntersect, zzehwVarZzb2, mediaBridgingConfiguration2, zzecrVar);
                }
                return coroutine_suspended;
            }
            Map.Entry entry3 = (Map.Entry) zzecrVar.zze;
            it2 = (Iterator) zzecrVar.zzd;
            linkedHashMap = (Map) zzecrVar.zzc;
            objectRef = (Ref.ObjectRef) zzecrVar.zzb;
            list = (List) zzecrVar.zza;
            zzebzVar3 = zzecrVar.zzi;
            ResultKt.throwOnFailure(objZza);
            boolean z2 = true;
            if (((Boolean) objZza).booleanValue()) {
                linkedHashMap.put(entry3.getKey(), entry3.getValue());
            }
            z = z2;
            if (it2.hasNext()) {
                ArrayList arrayList5 = new ArrayList(linkedHashMap.size());
                Iterator it7 = linkedHashMap.entrySet().iterator();
                while (it7.hasNext()) {
                    arrayList5.add((zzzm) ((Map.Entry) it7.next()).getKey());
                }
                Set set5 = CollectionsKt.toSet(arrayList5);
                this.zzb.element = zzebzVar3.zzd().zza();
                zzedm zzedmVar5 = this.zzc;
                ArrayList arrayList6 = new ArrayList();
                it3 = list.iterator();
                set = set5;
                zzedmVar2 = zzedmVar5;
                collection2 = arrayList6;
                list2 = list;
                zzebzVar4 = zzebzVar3;
                if (it3.hasNext()) {
                }
                return coroutine_suspended;
            }
            entry3 = (Map.Entry) it2.next();
            zzzm zzzmVar3 = (zzzm) entry3.getKey();
            zzedt zzedtVar2 = (zzedt) entry3.getValue();
            ArrayList arrayList7 = new ArrayList();
            for (Object obj4 : list) {
                boolean z3 = z;
                if (((zzeca) obj4).zzc(zzzmVar3)) {
                    arrayList7.add(obj4);
                }
                z = z3;
            }
            z2 = z;
            ArrayList arrayList8 = new ArrayList();
            Iterator it8 = arrayList7.iterator();
            while (it8.hasNext()) {
                zzehw zzehwVarZzb3 = ((zzeca) it8.next()).zzb();
                if (zzehwVarZzb3 != null) {
                    arrayList8.add(zzehwVarZzb3);
                }
            }
            boolean z4 = !Intrinsics.areEqual(objectRef.element, zzebzVar3.zzd().zza());
            zzecrVar.zzi = zzebzVar3;
            zzecrVar.zza = list;
            zzecrVar.zzb = objectRef;
            zzecrVar.zzc = linkedHashMap;
            zzecrVar.zzd = it2;
            zzecrVar.zze = entry3;
            zzecrVar.zzh = 2;
            objZza = zzedtVar2.zza(arrayList8, z4, zzecrVar);
        }
    }
}
