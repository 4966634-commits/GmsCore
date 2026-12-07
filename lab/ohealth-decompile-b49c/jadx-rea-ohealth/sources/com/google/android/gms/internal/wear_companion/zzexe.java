package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.watch.Watch;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzexe extends SuspendLambda implements Function3 {
    /* synthetic */ Object zza;
    /* synthetic */ boolean zzb;
    final /* synthetic */ zzexg zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzexe(zzexg zzexgVar, Continuation continuation) {
        super(3, continuation);
        this.zzc = zzexgVar;
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        zzexe zzexeVar = new zzexe(this.zzc, (Continuation) obj3);
        zzexeVar.zza = (List) obj;
        zzexeVar.zzb = zBooleanValue;
        return zzexeVar.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        List list = (List) this.zza;
        boolean z = this.zzb;
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((Watch) it.next()).getPeerId());
        }
        zzexg zzexgVar = this.zzc;
        Map map = zzexgVar.zzg;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (!arrayList.contains(entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            String str = zzexg.zzj;
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                Object key = entry2.getKey();
                StringBuilder sb = new StringBuilder(String.valueOf(key).length() + 45);
                sb.append("Removing disconnected node ");
                sb.append(key);
                sb.append(" from active list.");
                Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it2.hasNext()) {
                    Log.d(str, it2.next());
                }
            }
            zzexgVar.zzg.remove(entry2.getKey());
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            zzexgVar.zzg.put((String) it3.next(), z ? zzexgVar.zzf : zzexgVar.zze);
        }
        if (zzexgVar.zzi.isActive()) {
            String str2 = zzexg.zzj;
            if (zzbne.zza() ? Log.isLoggable(str2, 3) : Log.isLoggable(str2, 4)) {
                Iterator<String> it4 = StringsKt.chunked("First initialization of contexts finished", 4064 - str2.length()).iterator();
                while (it4.hasNext()) {
                    Log.d(str2, it4.next());
                }
            }
            zzexgVar.zzi.complete(Unit.INSTANCE);
        }
        return Unit.INSTANCE;
    }
}
