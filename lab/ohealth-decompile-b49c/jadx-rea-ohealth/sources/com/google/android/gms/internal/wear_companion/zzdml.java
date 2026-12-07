package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes3.dex */
public final class zzdml implements zzdmf {
    private final MutableSharedFlow zza = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
    private final Map zzb = new LinkedHashMap();

    @Override // com.google.android.gms.internal.wear_companion.zzdmf
    public final MutableSharedFlow zza() {
        return this.zza;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzdmf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(String str, Set set, Continuation continuation) {
        zzdmk zzdmkVar;
        if (continuation instanceof zzdmk) {
            zzdmkVar = (zzdmk) continuation;
            int i = zzdmkVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdmkVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzdmkVar = new zzdmk(this, continuation);
            }
        }
        Object obj = zzdmkVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdmkVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            String strZzb = zzdgx.zzb();
            if (zzbne.zza() ? Log.isLoggable(strZzb, 3) : Log.isLoggable(strZzb, 4)) {
                Map map = this.zzb;
                StringBuilder sb = new StringBuilder(map.toString().length() + 66 + String.valueOf(str).length());
                sb.append("Updating NonPrimaryIccidsChannel Map: ");
                sb.append(map);
                sb.append(" with targetSubscriptionId: ");
                sb.append(str);
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - strZzb.length()).iterator();
                while (it.hasNext()) {
                    Log.d(strZzb, it.next());
                }
            }
            Map map2 = this.zzb;
            map2.put(str, set);
            map2.remove(str, SetsKt.emptySet());
            MutableSharedFlow mutableSharedFlow = this.zza;
            Map map3 = MapsKt.toMap(map2);
            zzdmkVar.zzc = 1;
            if (mutableSharedFlow.emit(map3, zzdmkVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        String strZzb2 = zzdgx.zzb();
        if (zzbne.zza() ? Log.isLoggable(strZzb2, 3) : Log.isLoggable(strZzb2, 4)) {
            Map map4 = this.zzb;
            new StringBuilder(map4.toString().length() + 33);
            map4.toString();
            Iterator<String> it2 = StringsKt.chunked("Updated NonPrimaryIccidsChannel: ".concat(map4.toString()), 4064 - strZzb2.length()).iterator();
            while (it2.hasNext()) {
                Log.d(strZzb2, it2.next());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzdmf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzc(Set set, Continuation continuation) {
        zzdmj zzdmjVar;
        if (continuation instanceof zzdmj) {
            zzdmjVar = (zzdmj) continuation;
            int i = zzdmjVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdmjVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzdmjVar = new zzdmj(this, continuation);
            }
        }
        Object obj = zzdmjVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdmjVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            String strZzb = zzdgx.zzb();
            if (zzbne.zza() ? Log.isLoggable(strZzb, 3) : Log.isLoggable(strZzb, 4)) {
                Map map = this.zzb;
                StringBuilder sb = new StringBuilder(String.valueOf(set).length() + 85 + map.toString().length());
                sb.append("Watch installed profile refreshed with iccids: ");
                sb.append(set);
                sb.append(". Updating current nonPrimaryIccidMap:");
                sb.append(map);
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - strZzb.length()).iterator();
                while (it.hasNext()) {
                    Log.d(strZzb, it.next());
                }
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Map map2 = this.zzb;
            for (Map.Entry entry : map2.entrySet()) {
                String str = (String) entry.getKey();
                Set set2 = (Set) entry.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : set2) {
                    if (set.contains((String) obj2)) {
                        arrayList.add(obj2);
                    }
                }
                map2.put(str, CollectionsKt.toSet(arrayList));
                Collection collection = (Collection) map2.get(str);
                if (collection == null || collection.isEmpty()) {
                    linkedHashSet.add(str);
                }
            }
            Iterator it2 = linkedHashSet.iterator();
            while (it2.hasNext()) {
                map2.remove((String) it2.next());
            }
            MutableSharedFlow mutableSharedFlow = this.zza;
            Map map3 = MapsKt.toMap(map2);
            zzdmjVar.zzc = 1;
            if (mutableSharedFlow.emit(map3, zzdmjVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        String strZzb2 = zzdgx.zzb();
        if (zzbne.zza() ? Log.isLoggable(strZzb2, 3) : Log.isLoggable(strZzb2, 4)) {
            Map map4 = this.zzb;
            new StringBuilder(map4.toString().length() + 39);
            map4.toString();
            Iterator<String> it3 = StringsKt.chunked("Updated NonPrimaryIccidsChannel map to ".concat(map4.toString()), 4064 - strZzb2.length()).iterator();
            while (it3.hasNext()) {
                Log.d(strZzb2, it3.next());
            }
        }
        return Unit.INSTANCE;
    }
}
