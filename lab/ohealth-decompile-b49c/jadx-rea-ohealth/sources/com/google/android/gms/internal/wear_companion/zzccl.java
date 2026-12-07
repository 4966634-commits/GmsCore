package com.google.android.gms.internal.wear_companion;

import android.net.Uri;
import android.util.Log;
import android.util.LongSparseArray;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.wearable.DataMap;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzccl implements zzcdi {
    public static final zzcch zza = new zzcch(null);
    private final zzbjd zzb;
    private final zzbji zzc;

    public zzccl(zzbjd dataClientReader, zzbji dataClientWriter) {
        Intrinsics.checkNotNullParameter(dataClientReader, "dataClientReader");
        Intrinsics.checkNotNullParameter(dataClientWriter, "dataClientWriter");
        this.zzb = dataClientReader;
        this.zzc = dataClientWriter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x025d -> B:30:0x00ec). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzd(List list, Set set, String str, Continuation continuation) {
        zzcck zzcckVar;
        String str2;
        LongSparseArray longSparseArray;
        HashSet hashSet;
        String str3;
        Iterator it;
        Set set2;
        String strZzd;
        Iterator it2;
        long j;
        String str4;
        zzcck zzcckVar2;
        zzbjb zzbjbVar;
        if (continuation instanceof zzcck) {
            zzcckVar = (zzcck) continuation;
            int i = zzcckVar.zzi;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcckVar.zzi = i - Integer.MIN_VALUE;
            } else {
                zzcckVar = new zzcck(this, continuation);
            }
        }
        Object obj = zzcckVar.zzg;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcckVar.zzi;
        int i3 = 2;
        Object obj2 = null;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            String str5 = zzccm.zza;
            if (Log.isLoggable(str5, 3)) {
                int size = set.size();
                StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 30 + String.valueOf(str).length());
                sb.append("Syncing data map of size ");
                sb.append(size);
                sb.append(" for ");
                str2 = str;
                sb.append(str2);
                Iterator<String> it3 = StringsKt.chunked(sb.toString(), 4064 - str5.length()).iterator();
                while (it3.hasNext()) {
                    Log.d(str5, it3.next());
                }
            } else {
                str2 = str;
            }
            longSparseArray = new LongSparseArray();
            hashSet = new HashSet(set);
            if (list == null) {
                str3 = str2;
                it2 = hashSet.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                j = 0;
                zzcck zzcckVar3 = zzcckVar;
                while (it2.hasNext()) {
                }
                return Unit.INSTANCE;
            }
            it = list.iterator();
            set2 = set;
            str3 = str2;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = zzcckVar.zzf;
                Iterator it4 = (Iterator) zzcckVar.zzc;
                LongSparseArray longSparseArray2 = (LongSparseArray) zzcckVar.zzb;
                String str6 = (String) zzcckVar.zza;
                ResultKt.throwOnFailure(obj);
                it2 = it4;
                longSparseArray = longSparseArray2;
                str3 = str6;
                zzcck zzcckVar32 = zzcckVar;
                while (it2.hasNext()) {
                    Object next = it2.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    DataMap dataMap = (DataMap) next;
                    while (longSparseArray.indexOfKey(j) >= 0) {
                        j++;
                    }
                    long j2 = j + 1;
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + String.valueOf(j).length());
                    sb2.append(str3);
                    sb2.append(j);
                    String string = sb2.toString();
                    String str7 = zzccm.zza;
                    if (Log.isLoggable(str7, 3)) {
                        String string2 = dataMap.getString(DBHealthReviewPlan.TITLE);
                        StringBuilder sb3 = new StringBuilder(string.length() + 39 + String.valueOf(string2).length());
                        sb3.append("Adding new item with path: ");
                        sb3.append(string);
                        sb3.append(" and title: ");
                        sb3.append(string2);
                        Iterator<String> it5 = StringsKt.chunked(sb3.toString(), 4064 - str7.length()).iterator();
                        while (it5.hasNext()) {
                            Log.d(str7, it5.next());
                        }
                    }
                    zzbji zzbjiVar = this.zzc;
                    byte[] byteArray = dataMap.toByteArray();
                    Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                    Map mapEmptyMap = MapsKt.emptyMap();
                    zzcckVar32.zza = str3;
                    zzcckVar32.zzb = longSparseArray;
                    zzcckVar32.zzc = it2;
                    zzcckVar32.zzd = null;
                    zzcckVar32.zze = null;
                    zzcckVar32.zzj = null;
                    zzcckVar32.zzf = j2;
                    zzcckVar32.zzi = 2;
                    j = j2;
                    if (zzbji.zzb(zzbjiVar, string, byteArray, mapEmptyMap, false, zzcckVar32, 8, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            strZzd = zzcckVar.zzj;
            it = (Iterator) zzcckVar.zze;
            hashSet = (HashSet) zzcckVar.zzd;
            longSparseArray = (LongSparseArray) zzcckVar.zzc;
            str3 = (String) zzcckVar.zzb;
            set2 = (Set) zzcckVar.zza;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (NumberFormatException e) {
                e = e;
                str4 = zzccm.zza;
                if (Log.isLoggable(str4, 6)) {
                }
                Unit unit = Unit.INSTANCE;
                zzcckVar = zzcckVar2;
                i3 = 2;
                obj2 = null;
                if (it.hasNext()) {
                }
                it2 = hashSet.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                j = 0;
                zzcck zzcckVar322 = zzcckVar;
                while (it2.hasNext()) {
                }
                return Unit.INSTANCE;
            }
        }
        if (it.hasNext()) {
            zzbjb zzbjbVar2 = (zzbjb) it.next();
            strZzd = zzbjbVar2.zzd();
            Intrinsics.checkNotNull(strZzd);
            if (StringsKt.startsWith$default(strZzd, str3, false, i3, obj2)) {
                DataMap dataMapFromByteArray = DataMap.fromByteArray(zzbjbVar2.zzb());
                if (set2.contains(dataMapFromByteArray)) {
                    String strSubstring = strZzd.substring(str3.length());
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    longSparseArray.put(Long.parseLong(strSubstring), null);
                    String str8 = zzccm.zza;
                    if (Log.isLoggable(str8, 3)) {
                        StringBuilder sb4 = new StringBuilder(strZzd.length() + 31);
                        sb4.append("Retaining data item with path: ");
                        sb4.append(strZzd);
                        Iterator<String> it6 = StringsKt.chunked(sb4.toString(), 4064 - str8.length()).iterator();
                        while (it6.hasNext()) {
                            Log.d(str8, it6.next());
                        }
                    }
                    Boxing.boxBoolean(hashSet.remove(dataMapFromByteArray));
                } else {
                    try {
                    } catch (NumberFormatException e2) {
                        e = e2;
                        str4 = zzccm.zza;
                        if (Log.isLoggable(str4, 6)) {
                            zzcckVar2 = zzcckVar;
                        } else {
                            String strSubstring2 = strZzd.substring(str3.length());
                            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                            zzcckVar2 = zzcckVar;
                            StringBuilder sb5 = new StringBuilder(strZzd.length() + 35 + String.valueOf(strSubstring2).length());
                            sb5.append("Failed to parse path: ");
                            sb5.append(strZzd);
                            sb5.append(" with value: ");
                            sb5.append(strSubstring2);
                            Iterator<String> it7 = StringsKt.chunked(sb5.toString(), 4064 - str4.length()).iterator();
                            while (it7.hasNext()) {
                                Log.e(str4, it7.next(), e);
                            }
                        }
                        Unit unit2 = Unit.INSTANCE;
                        zzcckVar = zzcckVar2;
                        i3 = 2;
                        obj2 = null;
                        if (it.hasNext()) {
                        }
                        it2 = hashSet.iterator();
                        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                        j = 0;
                        zzcck zzcckVar3222 = zzcckVar;
                        while (it2.hasNext()) {
                        }
                        return Unit.INSTANCE;
                    }
                    String str9 = zzccm.zza;
                    if (Log.isLoggable(str9, 3)) {
                        Uri uriZza = zzbjbVar2.zza();
                        zzbjbVar = zzbjbVar2;
                        StringBuilder sb6 = new StringBuilder(String.valueOf(uriZza).length() + 23);
                        sb6.append("Deleting item with Uri ");
                        sb6.append(uriZza);
                        Iterator<String> it8 = StringsKt.chunked(sb6.toString(), 4064 - str9.length()).iterator();
                        while (it8.hasNext()) {
                            Log.d(str9, it8.next());
                        }
                    } else {
                        zzbjbVar = zzbjbVar2;
                    }
                    zzbji zzbjiVar2 = this.zzc;
                    String node = zzbjbVar.zze();
                    Intrinsics.checkNotNull(node);
                    Intrinsics.checkNotNullParameter(node, "node");
                    zzbjf zzbjfVar = new zzbjf();
                    zzbjfVar.zza(node);
                    zzbjh zzbjhVarZzd = zzbjfVar.zzd(String.valueOf(zzbjbVar.zzd()));
                    zzcckVar.zza = set2;
                    zzcckVar.zzb = str3;
                    zzcckVar.zzc = longSparseArray;
                    zzcckVar.zzd = hashSet;
                    zzcckVar.zze = it;
                    zzcckVar.zzj = strZzd;
                    zzcckVar.zzi = 1;
                    if (zzbjiVar2.zzd(zzbjhVarZzd, zzcckVar) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                String str10 = zzccm.zza;
                if (Log.isLoggable(str10, 3)) {
                    StringBuilder sb7 = new StringBuilder(String.valueOf(str3).length() + 29 + String.valueOf(strZzd).length());
                    sb7.append("prefix: ");
                    sb7.append(str3);
                    sb7.append(" not present in path ");
                    sb7.append(strZzd);
                    Iterator<String> it9 = StringsKt.chunked(sb7.toString(), 4064 - str10.length()).iterator();
                    while (it9.hasNext()) {
                        Log.d(str10, it9.next());
                    }
                }
            }
            i3 = 2;
            obj2 = null;
            if (it.hasNext()) {
            }
        }
        it2 = hashSet.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        j = 0;
        zzcck zzcckVar32222 = zzcckVar;
        while (it2.hasNext()) {
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b7, code lost:
    
        if (zzd(r9, r10, "/calendar_sync/attendee/", r0) != r1) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzcdi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(Set set, Set set2, Set set3, Continuation continuation) {
        zzccj zzccjVar;
        Set set4;
        Set set5;
        List list;
        Set set6;
        if (continuation instanceof zzccj) {
            zzccjVar = (zzccj) continuation;
            int i = zzccjVar.zzf;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzccjVar.zzf = i - Integer.MIN_VALUE;
            } else {
                zzccjVar = new zzccj(this, continuation);
            }
        }
        Object objZzb = zzccjVar.zzd;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzccjVar.zzf;
        try {
        } catch (ApiException e) {
            String str = zzccm.zza;
            if (Log.isLoggable(str, 6)) {
                Iterator<String> it = StringsKt.chunked("Failed to sync calendar data items", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str, it.next(), e);
                }
            }
        }
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzb);
            zzbjd zzbjdVar = this.zzb;
            zzccjVar.zza = set;
            zzccjVar.zzb = set2;
            zzccjVar.zzc = set3;
            zzccjVar.zzf = 1;
            objZzb = zzbjdVar.zzb("/calendar_sync/", zzccjVar);
            if (objZzb == coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            set3 = (Set) zzccjVar.zzc;
            set2 = (Set) zzccjVar.zzb;
            set = (Set) zzccjVar.zza;
            ResultKt.throwOnFailure(objZzb);
        } else {
            if (i2 == 2) {
                list = (List) zzccjVar.zzc;
                set5 = (Set) zzccjVar.zzb;
                set4 = (Set) zzccjVar.zza;
                ResultKt.throwOnFailure(objZzb);
                zzccjVar.zza = set4;
                zzccjVar.zzb = list;
                zzccjVar.zzc = null;
                zzccjVar.zzf = 3;
                if (zzd(list, set5, "/calendar_sync/reminder/", zzccjVar) != coroutine_suspended) {
                    set6 = set4;
                    zzccjVar.zza = null;
                    zzccjVar.zzb = null;
                    zzccjVar.zzf = 4;
                }
                return coroutine_suspended;
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objZzb);
                return Unit.INSTANCE;
            }
            list = (List) zzccjVar.zzb;
            set6 = (Set) zzccjVar.zza;
            ResultKt.throwOnFailure(objZzb);
            zzccjVar.zza = null;
            zzccjVar.zzb = null;
            zzccjVar.zzf = 4;
        }
        List listZzb = ((zzbja) objZzb).zzb();
        zzccjVar.zza = set2;
        zzccjVar.zzb = set3;
        zzccjVar.zzc = listZzb;
        zzccjVar.zzf = 2;
        if (zzd(listZzb, set, "/calendar_sync/instances/", zzccjVar) != coroutine_suspended) {
            Set set7 = set3;
            set4 = set2;
            set5 = set7;
            list = listZzb;
            zzccjVar.zza = set4;
            zzccjVar.zzb = list;
            zzccjVar.zzc = null;
            zzccjVar.zzf = 3;
            if (zzd(list, set5, "/calendar_sync/reminder/", zzccjVar) != coroutine_suspended) {
            }
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzcdi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(Continuation continuation) {
        zzcci zzcciVar;
        if (continuation instanceof zzcci) {
            zzcciVar = (zzcci) continuation;
            int i = zzcciVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcciVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzcciVar = new zzcci(this, continuation);
            }
        }
        Object obj = zzcciVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcciVar.zzc;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                zzbji zzbjiVar = this.zzc;
                zzbjh zzbjhVarZzc = new zzbjf().zzc("/calendar_sync/");
                zzcciVar.zzc = 1;
                if (zzbjiVar.zzd(zzbjhVarZzc, zzcciVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (ApiException e) {
            String str = zzccm.zza;
            if (Log.isLoggable(str, 6)) {
                Iterator<String> it = StringsKt.chunked("Failed to delete all calendar data items", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str, it.next(), e);
                }
            }
        }
        return Unit.INSTANCE;
    }
}
