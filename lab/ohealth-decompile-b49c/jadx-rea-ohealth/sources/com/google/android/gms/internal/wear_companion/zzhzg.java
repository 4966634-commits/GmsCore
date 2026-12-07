package com.google.android.gms.internal.wear_companion;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Log;
import com.google.android.libraries.wear.companion.watchfaces.editor.complications.ComplicationType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
public final class zzhzg implements zzhyk {
    private final String zza;
    private final zzbjd zzb;
    private final CoroutineDispatcher zzc;
    private final Resources zzd;
    private final zzbjj zze;
    private final String[] zzf;
    private final Map zzg;
    private final Map zzh;
    private final CoroutineScope zzi;
    private final Flow zzj;

    public zzhzg(String nodeId, zzbjd dataClientReader, CoroutineDispatcher mainDispatcher, CoroutineDispatcher backgroundDispatcher, Resources resources, zzbjj registerableDataClient) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(dataClientReader, "dataClientReader");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(registerableDataClient, "registerableDataClient");
        this.zza = nodeId;
        this.zzb = dataClientReader;
        this.zzc = backgroundDispatcher;
        this.zzd = resources;
        this.zze = registerableDataClient;
        zzbnf zzbnfVar = zzbng.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(nodeId).length() + 2);
        sb.append("[");
        sb.append(nodeId);
        sb.append("]");
        this.zzf = zzbnfVar.zza("ComplicationsComm", sb.toString());
        this.zzg = new LinkedHashMap();
        EnumEntries<ComplicationType> entries = ComplicationType.getEntries();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(entries, 10)), 16));
        for (ComplicationType complicationType : entries) {
            linkedHashMap.put(Integer.valueOf(complicationType.getZza()), complicationType);
        }
        this.zzh = linkedHashMap;
        this.zzi = CoroutineScopeKt.CoroutineScope(mainDispatcher);
        this.zzj = FlowKt.callbackFlow(new zzhzf(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0061, code lost:
    
        if (((com.google.android.gms.internal.wear_companion.zzbja) r7).zzd(r2, r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzm(Continuation continuation) {
        zzhyy zzhyyVar;
        if (continuation instanceof zzhyy) {
            zzhyyVar = (zzhyy) continuation;
            int i = zzhyyVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhyyVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzhyyVar = new zzhyy(this, continuation);
            }
        }
        Object objZzc = zzhyyVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhyyVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzc);
            zzbjd zzbjdVar = this.zzb;
            String str = this.zza;
            String strZza = zzhz.zza.zza();
            zzhyyVar.zzc = 1;
            objZzc = zzbjdVar.zzc(str, strZza.concat("/"), zzhyyVar);
            if (objZzc != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzc);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(objZzc);
        zzhyz zzhyzVar = new zzhyz(this, null);
        zzhyyVar.zzc = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzn(Uri uri) {
        String[] strArr = this.zzf;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str : StringsKt.chunked("Removing provider ".concat(String.valueOf(uri.getPath())), (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        TypeIntrinsics.asMutableMap(this.zzg).remove(uri.getPath());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzo(zzbjb zzbjbVar, Continuation continuation) {
        String[] strArr = this.zzf;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str : StringsKt.chunked("Provider changed ".concat(String.valueOf(zzbjbVar.zzd())), (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        Object objZzp = zzp(zzbjbVar, continuation);
        return objZzp == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzp : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:31:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x01bd -> B:16:0x0074). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzp(zzbjb zzbjbVar, Continuation continuation) {
        zzhyw zzhywVar;
        Collection arrayList;
        Iterator it;
        zzic zzicVar;
        String str;
        zzbjb zzbjbVar2;
        List list;
        String str2;
        String str3;
        String str4;
        if (continuation instanceof zzhyw) {
            zzhywVar = (zzhyw) continuation;
            int i = zzhywVar.zzk;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhywVar.zzk = i - Integer.MIN_VALUE;
            } else {
                zzhywVar = new zzhyw(this, continuation);
            }
        }
        Object objZzq = zzhywVar.zzi;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhywVar.zzk;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzq);
            String strZzd = zzbjbVar.zzd();
            if (strZzd == null) {
                String[] strArr = this.zzf;
                if (Log.isLoggable(strArr[0], 5)) {
                    for (String str5 : StringsKt.chunked("Ignoring data item with null path", (4063 - strArr[1].length()) - strArr[0].length())) {
                        String str6 = strArr[1];
                        StringBuilder sb = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                        sb.append(str6);
                        sb.append(" ");
                        sb.append(str5);
                        Log.w(strArr[0], sb.toString());
                    }
                }
                return Unit.INSTANCE;
            }
            try {
                zzic zzicVarZze = zzic.zze(zzbjbVar.zzb());
                Intrinsics.checkNotNullExpressionValue(zzicVarZze, "parseFrom(...)");
                List listZzd = zzicVarZze.zzd();
                Intrinsics.checkNotNullExpressionValue(listZzd, "getProviderEntriesList(...)");
                List list2 = listZzd;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                it = list2.iterator();
                zzicVar = zzicVarZze;
                str = strZzd;
                zzbjbVar2 = zzbjbVar;
                if (it.hasNext()) {
                }
                return coroutine_suspended;
            } catch (zzjkj unused) {
                String[] strArr2 = this.zzf;
                if (Log.isLoggable(strArr2[0], 6)) {
                    for (String str7 : StringsKt.chunked("Failed to parse complication provider app payload.", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                        String str8 = strArr2[1];
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str8).length() + 1 + String.valueOf(str7).length());
                        sb2.append(str8);
                        sb2.append(" ");
                        sb2.append(str7);
                        Log.e(strArr2[0], sb2.toString());
                    }
                }
                return Unit.INSTANCE;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str4 = (String) zzhywVar.zzd;
            str3 = (String) zzhywVar.zzc;
            list = (List) zzhywVar.zzb;
            str2 = (String) zzhywVar.zza;
            ResultKt.throwOnFailure(objZzq);
            this.zzg.put(str2, new zzidw(str3, str4, (Drawable) objZzq, list));
            return Unit.INSTANCE;
        }
        Collection collection = (Collection) zzhywVar.zzh;
        String strZzc = zzhywVar.zzn;
        String str9 = zzhywVar.zzm;
        List arrayList2 = (List) zzhywVar.zzg;
        List arrayList3 = (List) zzhywVar.zzf;
        zzif zzifVar = zzhywVar.zzl;
        it = (Iterator) zzhywVar.zze;
        Collection collection2 = (Collection) zzhywVar.zzd;
        zzicVar = (zzic) zzhywVar.zzc;
        String str10 = (String) zzhywVar.zzb;
        zzbjb zzbjbVar3 = (zzbjb) zzhywVar.zza;
        ResultKt.throwOnFailure(objZzq);
        String str11 = str9;
        Collection collection3 = collection2;
        String str12 = strZzc;
        List list3 = arrayList2;
        List list4 = arrayList3;
        Drawable drawable = (Drawable) objZzq;
        List listZzg = zzifVar.zzg();
        Intrinsics.checkNotNullExpressionValue(listZzg, "getSafeWatchFaceComponentNamesList(...)");
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = listZzg.iterator();
        while (it2.hasNext()) {
            String strZzc2 = ((zzjml) it2.next()).zzc();
            if (strZzc2 != null) {
                arrayList4.add(strZzc2);
            }
        }
        collection.add(new zzidv(str12, str11, drawable, list3, list4, arrayList4));
        zzbjbVar2 = zzbjbVar3;
        arrayList = collection3;
        str = str10;
        if (it.hasNext()) {
            zzifVar = (zzif) it.next();
            List listZzd2 = zzifVar.zzd();
            Intrinsics.checkNotNullExpressionValue(listZzd2, "getSupportedTypesList(...)");
            arrayList2 = new ArrayList();
            Iterator it3 = listZzd2.iterator();
            while (it3.hasNext()) {
                ComplicationType complicationType = (ComplicationType) this.zzh.get((Integer) it3.next());
                if (complicationType != null) {
                    arrayList2.add(complicationType);
                }
            }
            List listZze = zzifVar.zze();
            Intrinsics.checkNotNullExpressionValue(listZze, "getSafeWatchFaceSupportedTypesList(...)");
            arrayList3 = new ArrayList();
            Iterator it4 = listZze.iterator();
            while (it4.hasNext()) {
                ComplicationType complicationType2 = (ComplicationType) this.zzh.get((Integer) it4.next());
                if (complicationType2 != null) {
                    arrayList3.add(complicationType2);
                }
            }
            strZzc = zzifVar.zza().zzc();
            Intrinsics.checkNotNullExpressionValue(strZzc, "getValue(...)");
            String strZzc3 = zzifVar.zzb().zzc();
            Intrinsics.checkNotNullExpressionValue(strZzc3, "getValue(...)");
            String strZzc4 = zzifVar.zzc().zzc();
            Intrinsics.checkNotNullExpressionValue(strZzc4, "getValue(...)");
            zzhywVar.zza = zzbjbVar2;
            zzhywVar.zzb = str;
            zzhywVar.zzc = zzicVar;
            zzhywVar.zzd = arrayList;
            zzhywVar.zze = it;
            zzhywVar.zzl = zzifVar;
            zzhywVar.zzf = arrayList3;
            zzhywVar.zzg = arrayList2;
            zzhywVar.zzm = strZzc3;
            zzhywVar.zzn = strZzc;
            zzhywVar.zzh = arrayList;
            zzhywVar.zzk = 1;
            Object objZzq2 = zzq(zzbjbVar2, strZzc4, zzhywVar);
            if (objZzq2 != coroutine_suspended) {
                str10 = str;
                collection = arrayList;
                str11 = strZzc3;
                zzbjbVar3 = zzbjbVar2;
                collection3 = collection;
                objZzq = objZzq2;
                String str122 = strZzc;
                List list32 = arrayList2;
                List list42 = arrayList3;
                Drawable drawable2 = (Drawable) objZzq;
                List listZzg2 = zzifVar.zzg();
                Intrinsics.checkNotNullExpressionValue(listZzg2, "getSafeWatchFaceComponentNamesList(...)");
                ArrayList arrayList42 = new ArrayList();
                Iterator it22 = listZzg2.iterator();
                while (it22.hasNext()) {
                }
                collection.add(new zzidv(str122, str11, drawable2, list32, list42, arrayList42));
                zzbjbVar2 = zzbjbVar3;
                arrayList = collection3;
                str = str10;
                if (it.hasNext()) {
                    list = (List) arrayList;
                    String strZzc5 = zzicVar.zza().zzc();
                    Intrinsics.checkNotNullExpressionValue(strZzc5, "getValue(...)");
                    String strZzc6 = zzicVar.zzb().zzc();
                    Intrinsics.checkNotNullExpressionValue(strZzc6, "getValue(...)");
                    String strZzc7 = zzicVar.zzc().zzc();
                    Intrinsics.checkNotNullExpressionValue(strZzc7, "getValue(...)");
                    zzhywVar.zza = str;
                    zzhywVar.zzb = list;
                    zzhywVar.zzc = strZzc5;
                    zzhywVar.zzd = strZzc6;
                    zzhywVar.zze = null;
                    zzhywVar.zzl = null;
                    zzhywVar.zzf = null;
                    zzhywVar.zzg = null;
                    zzhywVar.zzm = null;
                    zzhywVar.zzn = null;
                    zzhywVar.zzh = null;
                    zzhywVar.zzk = 2;
                    objZzq = zzq(zzbjbVar2, strZzc7, zzhywVar);
                    if (objZzq != coroutine_suspended) {
                        str2 = str;
                        str3 = strZzc5;
                        str4 = strZzc6;
                        this.zzg.put(str2, new zzidw(str3, str4, (Drawable) objZzq, list));
                        return Unit.INSTANCE;
                    }
                }
            }
        }
        return coroutine_suspended;
    }

    private final Object zzq(zzbjb zzbjbVar, String str, Continuation continuation) {
        zzbjc zzbjcVar = (zzbjc) zzbjbVar.zzc().get(str);
        if (zzbjcVar == null) {
            return null;
        }
        return BuildersKt.withContext(this.zzc, new zzhyx(zzbjcVar, this, null), continuation);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhyk
    public final Flow zza() {
        return this.zzj;
    }
}
