package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
final class zzedk implements FlowCollector {
    public static final /* synthetic */ int zzd = 0;
    final /* synthetic */ Ref.ObjectRef zza;
    final /* synthetic */ Ref.ObjectRef zzb;
    final /* synthetic */ FlowCollector zzc;

    public zzedk(Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, FlowCollector flowCollector) {
        this.zza = objectRef;
        this.zzb = objectRef2;
        this.zzc = flowCollector;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r1v23, types: [T, com.google.android.gms.internal.wear_companion.zzzs] */
    /* JADX WARN: Type inference failed for: r3v3, types: [T, java.util.Set] */
    /* JADX WARN: Type inference failed for: r4v13, types: [T, java.util.Set] */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(zzedq zzedqVar, Continuation continuation) {
        zzedj zzedjVar;
        zzedq zzedqVar2;
        Map map;
        if (continuation instanceof zzedj) {
            zzedjVar = (zzedj) continuation;
            int i = zzedjVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzedjVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzedjVar = new zzedj(this, continuation);
            }
        }
        Object obj = zzedjVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzedjVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            String str = zzedm.zzn;
            if (Log.isLoggable(str, 4)) {
                String strZzc = zzedqVar.zzb().zzc();
                String strZzd = zzedqVar.zzd();
                String strJoinToString$default = CollectionsKt.joinToString$default(zzedqVar.zzc(), null, "sessions=[", "] ", 0, null, zzedi.zza, 25, null);
                String strJoinToString$default2 = CollectionsKt.joinToString$default(zzedqVar.zze(), null, "usedSubscriptions=[", "]", 0, null, null, 57, null);
                StringBuilder sb = new StringBuilder(String.valueOf(strZzc).length() + 62 + String.valueOf(strZzd).length() + 2 + String.valueOf(strJoinToString$default).length() + String.valueOf(strJoinToString$default2).length());
                sb.append("Constructing update for subscription token=");
                sb.append(strZzc);
                sb.append(" and command token=");
                sb.append(strZzd);
                sb.append(": ");
                sb.append(strJoinToString$default);
                sb.append(strJoinToString$default2);
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            zzzs zzzsVarZzb = zzedqVar.zzb();
            Intrinsics.checkNotNullParameter(zzzsVarZzb, "<this>");
            zzzv zzzvVarZzb = zzzsVarZzb.zza() ? zzzsVarZzb.zzb() : null;
            if (zzzvVarZzb != null && zzzvVarZzb.zza() && zzedqVar.zzb() != this.zza.element) {
                String str2 = zzedm.zzn;
                if (Log.isLoggable(str2, 4)) {
                    Iterator<String> it2 = StringsKt.chunked("Watch signalled state loss. Clearing local watch state trackers. ", 4064 - str2.length()).iterator();
                    while (it2.hasNext()) {
                        Log.i(str2, it2.next());
                    }
                }
                this.zzb.element = SetsKt.emptySet();
            }
            List listZzc = zzedqVar.zzc();
            ArrayList arrayList = new ArrayList();
            Iterator it3 = listZzc.iterator();
            while (it3.hasNext()) {
                CollectionsKt.addAll(arrayList, ((zzehw) it3.next()).zzc());
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList, 10)), 16));
            for (Object obj2 : arrayList) {
                linkedHashMap.put(((zzedv) obj2).zza(), obj2);
            }
            Map mapMinus = MapsKt.minus((Map) linkedHashMap, (Iterable) this.zzb.element);
            if (!mapMinus.isEmpty()) {
                String str3 = zzedm.zzn;
                if (Log.isLoggable(str3, 3)) {
                    ArrayList arrayList2 = new ArrayList(mapMinus.size());
                    for (Map.Entry entry : mapMinus.entrySet()) {
                        Object key = entry.getKey();
                        String strZzc2 = ((zzedv) entry.getValue()).zzc();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(key).length() + 1 + strZzc2.length() + 1);
                        sb2.append(key);
                        sb2.append("(");
                        sb2.append(strZzc2);
                        sb2.append(")");
                        arrayList2.add(sb2.toString());
                    }
                    Iterator<String> it4 = StringsKt.chunked(CollectionsKt.joinToString$default(arrayList2, null, "Sending assets: [", "]", 0, null, null, 57, null), 4064 - str3.length()).iterator();
                    while (it4.hasNext()) {
                        Log.d(str3, it4.next());
                    }
                }
            }
            FlowCollector flowCollector = this.zzc;
            zzwf zzwfVarZza = zzwf.zza.zza(zzwd.zzc());
            String strZzc3 = zzedqVar.zzb().zzc();
            Intrinsics.checkNotNullExpressionValue(strZzc3, "getRequestToken(...)");
            zzwfVarZza.zzb(strZzc3);
            zzyu zzyuVarZza = zzyu.zza.zza(zzys.zzb());
            zzjnj zzjnjVarZzb = zzyuVarZza.zzb();
            List listZzc2 = zzedqVar.zzc();
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listZzc2, 10));
            Iterator it5 = listZzc2.iterator();
            while (it5.hasNext()) {
                arrayList3.add(((zzehw) it5.next()).zzd());
            }
            zzyuVarZza.zzc(zzjnjVarZzb, arrayList3);
            zzwfVarZza.zzc(zzyuVarZza.zza());
            zzjnk zzjnkVarZzd = zzwfVarZza.zzd();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(mapMinus.size()));
            for (Map.Entry entry2 : mapMinus.entrySet()) {
                linkedHashMap2.put(entry2.getKey(), ((zzedv) entry2.getValue()).zzb());
            }
            zzwfVarZza.zze(zzjnkVarZzd, linkedHashMap2);
            String strZzd2 = zzedqVar.zzd();
            if (strZzd2 != null) {
                zzwfVarZza.zzg(strZzd2);
            }
            zzwd zzwdVarZza = zzwfVarZza.zza();
            zzedjVar.zze = zzedqVar;
            zzedjVar.zza = linkedHashMap;
            zzedjVar.zzd = 1;
            if (flowCollector.emit(zzwdVarZza, zzedjVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            zzedqVar2 = zzedqVar;
            map = linkedHashMap;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            map = (Map) zzedjVar.zza;
            zzedqVar2 = zzedjVar.zze;
            ResultKt.throwOnFailure(obj);
        }
        this.zzb.element = map.keySet();
        this.zza.element = zzedqVar2.zzb();
        return Unit.INSTANCE;
    }
}
