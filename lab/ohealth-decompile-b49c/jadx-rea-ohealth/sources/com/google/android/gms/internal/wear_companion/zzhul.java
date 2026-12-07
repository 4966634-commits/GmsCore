package com.google.android.gms.internal.wear_companion;

import android.content.ComponentName;
import android.content.Context;
import android.util.Log;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzhul implements zzhty {
    public static final zzhua zza = new zzhua(null);
    private static final String zzh;
    private final zzbjd zzb;
    private final zzbji zzc;
    private final zzbjj zzd;
    private final Context zze;
    private final Map zzf;
    private final Map zzg;
    private final zzbhg zzi;

    static {
        String strZzb = zzbne.zzb("TilesCommunicator");
        zzbni.zzb(strZzb);
        zzh = strZzb;
    }

    public zzhul(zzbjd dataClientReader, zzbji dataClientWriter, zzbjj registerableDataClient, zzbhg clock, Context context) {
        Intrinsics.checkNotNullParameter(dataClientReader, "dataClientReader");
        Intrinsics.checkNotNullParameter(dataClientWriter, "dataClientWriter");
        Intrinsics.checkNotNullParameter(registerableDataClient, "registerableDataClient");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(context, "context");
        this.zzb = dataClientReader;
        this.zzc = dataClientWriter;
        this.zzd = registerableDataClient;
        this.zzi = clock;
        this.zze = context;
        this.zzf = new LinkedHashMap();
        this.zzg = new LinkedHashMap();
    }

    public static final /* synthetic */ zzhtv zzj(zzhul zzhulVar, zzbjb zzbjbVar) {
        zzanz zzanzVarZzs = zzhulVar.zzs(zzbjbVar);
        if (zzanzVarZzs == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (zzanw zzanwVar : zzanzVarZzs.zza()) {
            arrayList.add(new zzhtu(zzanwVar.zzb(), new ComponentName(zzanwVar.zza().zza(), zzanwVar.zza().zzb()), zzbpw.zza(zzanwVar.zzc())));
        }
        return new zzhtv(arrayList, zzanzVarZzs.zzb());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzn(String str, Continuation continuation) {
        zzhug zzhugVar;
        String str2;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        if (continuation instanceof zzhug) {
            zzhugVar = (zzhug) continuation;
            int i = zzhugVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhugVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzhugVar = new zzhug(this, continuation);
            }
        }
        Object obj = zzhugVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhugVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
            zzbjd zzbjdVar = this.zzb;
            String strZzb = zzhua.zzb(zza);
            zzhugVar.zza = str;
            zzhugVar.zze = objectRef3;
            zzhugVar.zzd = 1;
            Object objZzf = zzbjdVar.zzf(str, strZzb, zzhugVar);
            if (objZzf != coroutine_suspended) {
                str2 = str;
                objectRef = objectRef3;
                obj = objZzf;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef2 = (Ref.ObjectRef) zzhugVar.zza;
            ResultKt.throwOnFailure(obj);
            return objectRef2.element;
        }
        objectRef = zzhugVar.zze;
        str2 = (String) zzhugVar.zza;
        ResultKt.throwOnFailure(obj);
        zzhuh zzhuhVar = new zzhuh(objectRef, this, str2, null);
        zzhugVar.zza = objectRef;
        zzhugVar.zze = null;
        zzhugVar.zzd = 2;
        if (((zzbja) obj).zzf(zzhuhVar, zzhugVar) != coroutine_suspended) {
            objectRef2 = objectRef;
            return objectRef2.element;
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzo(String str, Continuation continuation) {
        zzhue zzhueVar;
        String str2;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        if (continuation instanceof zzhue) {
            zzhueVar = (zzhue) continuation;
            int i = zzhueVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhueVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzhueVar = new zzhue(this, continuation);
            }
        }
        Object obj = zzhueVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhueVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
            zzbjd zzbjdVar = this.zzb;
            String strZza = zza.zza(str);
            zzhueVar.zza = str;
            zzhueVar.zze = objectRef3;
            zzhueVar.zzd = 1;
            Object objZzf = zzbjdVar.zzf(str, strZza, zzhueVar);
            if (objZzf != coroutine_suspended) {
                str2 = str;
                objectRef = objectRef3;
                obj = objZzf;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef2 = (Ref.ObjectRef) zzhueVar.zza;
            ResultKt.throwOnFailure(obj);
            return objectRef2.element;
        }
        objectRef = zzhueVar.zze;
        str2 = (String) zzhueVar.zza;
        ResultKt.throwOnFailure(obj);
        zzhuf zzhufVar = new zzhuf(objectRef, this, str2, null);
        zzhueVar.zza = objectRef;
        zzhueVar.zze = null;
        zzhueVar.zzd = 2;
        if (((zzbja) obj).zzf(zzhufVar, zzhueVar) != coroutine_suspended) {
            objectRef2 = objectRef;
            return objectRef2.element;
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzp(String str, Continuation continuation) {
        zzhuc zzhucVar;
        String str2;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        if (continuation instanceof zzhuc) {
            zzhucVar = (zzhuc) continuation;
            int i = zzhucVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhucVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzhucVar = new zzhuc(this, continuation);
            }
        }
        Object obj = zzhucVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhucVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
            zzbjd zzbjdVar = this.zzb;
            String strZza = zza.zza(str);
            zzhucVar.zza = str;
            zzhucVar.zze = objectRef3;
            zzhucVar.zzd = 1;
            Object objZzg = zzbjdVar.zzg(strZza, zzhucVar);
            if (objZzg != coroutine_suspended) {
                str2 = str;
                objectRef = objectRef3;
                obj = objZzg;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef2 = (Ref.ObjectRef) zzhucVar.zza;
            ResultKt.throwOnFailure(obj);
            return objectRef2.element;
        }
        objectRef = zzhucVar.zze;
        str2 = (String) zzhucVar.zza;
        ResultKt.throwOnFailure(obj);
        zzhud zzhudVar = new zzhud(objectRef, this, str2, null);
        zzhucVar.zza = objectRef;
        zzhucVar.zze = null;
        zzhucVar.zzd = 2;
        if (((zzbja) obj).zzf(zzhudVar, zzhucVar) != coroutine_suspended) {
            objectRef2 = objectRef;
            return objectRef2.element;
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzhtx zzq(zzbjb zzbjbVar) {
        zzaoi zzaoiVarZzr = zzr(zzbjbVar);
        if (zzaoiVarZzr == null) {
            return null;
        }
        String str = zzh;
        if (Log.isLoggable(str, 4)) {
            Set<Map.Entry> setEntrySet = zzbjbVar.zzc().entrySet();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10));
            for (Map.Entry entry : setEntrySet) {
                Object key = entry.getKey();
                String id = ((zzbjc) entry.getValue()).zza().getId();
                StringBuilder sb = new StringBuilder(String.valueOf(key).length() + 3 + String.valueOf(id).length());
                sb.append(key);
                sb.append(" - ");
                sb.append(id);
                arrayList.add(sb.toString());
            }
            new StringBuilder(arrayList.toString().length() + 23);
            arrayList.toString();
            Iterator<String> it = StringsKt.chunked("Tile Providers assets: ".concat(arrayList.toString()), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (zzaoc zzaocVar : zzaoiVarZzr.zza()) {
            zzbjc zzbjcVar = (zzbjc) zzbjbVar.zzc().get(zzaocVar.zze());
            if (zzbjcVar == null && Log.isLoggable(str, 5)) {
                String strZzc = zzaocVar.zzc();
                String strZze = zzaocVar.zze();
                StringBuilder sb2 = new StringBuilder(String.valueOf(strZzc).length() + 30 + String.valueOf(strZze).length());
                sb2.append("No asset found for ");
                sb2.append(strZzc);
                sb2.append(" with key: ");
                sb2.append(strZze);
                Iterator<String> it2 = StringsKt.chunked(sb2.toString(), 4064 - str.length()).iterator();
                while (it2.hasNext()) {
                    Log.w(str, it2.next());
                }
            }
            ComponentName componentName = new ComponentName(zzaocVar.zza().zza(), zzaocVar.zza().zzb());
            String strZzb = zzaocVar.zzb();
            Intrinsics.checkNotNullExpressionValue(strZzb, "getLocalizedAppLabel(...)");
            String strZzc2 = zzaocVar.zzc();
            Intrinsics.checkNotNullExpressionValue(strZzc2, "getLocalizedTileLabel(...)");
            arrayList2.add(new zzhtw(componentName, strZzc2, strZzb, zzaocVar.zzg(), zzaocVar.zzd(), zzbjcVar, zzbpw.zza(zzaocVar.zzh())));
        }
        return new zzhtx(arrayList2, zzaoiVarZzr.zzb());
    }

    private final zzaoi zzr(zzbjb zzbjbVar) {
        try {
            return zzaoi.zzc(zzbjbVar.zzb());
        } catch (zzjkj e) {
            String str = zzh;
            if (!Log.isLoggable(str, 5)) {
                return null;
            }
            Iterator<String> it = StringsKt.chunked("Error parsing tile provider data item", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.w(str, it.next(), e);
            }
            return null;
        }
    }

    private final zzanz zzs(zzbjb zzbjbVar) {
        try {
            return zzanz.zzc(zzbjbVar.zzb());
        } catch (zzjkj e) {
            String str = zzh;
            if (!Log.isLoggable(str, 5)) {
                return null;
            }
            Iterator<String> it = StringsKt.chunked("Error parsing tile config data item", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.w(str, it.next(), e);
            }
            return null;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhty
    public final void zza(String peerId, Function1 onChanged) {
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        Intrinsics.checkNotNullParameter(onChanged, "onChanged");
        zzhui zzhuiVar = new zzhui(onChanged, this, peerId);
        this.zzg.put(new Pair(peerId, onChanged), zzhuiVar);
        this.zzd.zza(peerId, zza.zza(peerId), zzhuiVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhty
    public final void zzb(String peerId, Function1 onChanged) {
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        Intrinsics.checkNotNullParameter(onChanged, "onChanged");
        zzbir zzbirVar = (zzbir) this.zzg.get(new Pair(peerId, onChanged));
        if (zzbirVar == null) {
            return;
        }
        this.zzd.zzf(peerId, zza.zza(peerId), zzbirVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhty
    public final void zzc(String peerId, Function1 onChanged) {
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        Intrinsics.checkNotNullParameter(onChanged, "onChanged");
        zzhuj zzhujVar = new zzhuj(onChanged, this, peerId);
        this.zzf.put(new Pair(peerId, onChanged), zzhujVar);
        this.zzd.zza(peerId, zzhua.zzb(zza), zzhujVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhty
    public final void zzd(String peerId, Function1 onChanged) {
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        Intrinsics.checkNotNullParameter(onChanged, "onChanged");
        zzbir zzbirVar = (zzbir) this.zzf.get(new Pair(peerId, onChanged));
        if (zzbirVar == null) {
            return;
        }
        this.zzd.zzf(peerId, zzhua.zzb(zza), zzbirVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzhty
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zze(String str, Continuation continuation) {
        zzhub zzhubVar;
        String str2;
        zzhtx zzhtxVar;
        Object objZzp;
        zzhtv zzhtvVar;
        if (continuation instanceof zzhub) {
            zzhubVar = (zzhub) continuation;
            int i = zzhubVar.zze;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhubVar.zze = i - Integer.MIN_VALUE;
            } else {
                zzhubVar = new zzhub(this, continuation);
            }
        }
        Object objZzn = zzhubVar.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhubVar.zze;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzn);
            zzhubVar.zza = str;
            zzhubVar.zze = 1;
            objZzn = zzn(str, zzhubVar);
            if (objZzn != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                zzhtvVar = (zzhtv) zzhubVar.zzb;
                zzhtxVar = (zzhtx) zzhubVar.zza;
                ResultKt.throwOnFailure(objZzn);
                return new zzhtz(zzhtxVar, zzhtvVar, (zzhtv) objZzn);
            }
            zzhtxVar = (zzhtx) zzhubVar.zzb;
            str2 = (String) zzhubVar.zza;
            ResultKt.throwOnFailure(objZzn);
            zzhtv zzhtvVar2 = (zzhtv) objZzn;
            zzhubVar.zza = zzhtxVar;
            zzhubVar.zzb = zzhtvVar2;
            zzhubVar.zze = 3;
            objZzp = zzp(str2, zzhubVar);
            if (objZzp != coroutine_suspended) {
                objZzn = objZzp;
                zzhtvVar = zzhtvVar2;
                return new zzhtz(zzhtxVar, zzhtvVar, (zzhtv) objZzn);
            }
            return coroutine_suspended;
        }
        str = (String) zzhubVar.zza;
        ResultKt.throwOnFailure(objZzn);
        zzhtx zzhtxVar2 = (zzhtx) objZzn;
        zzhubVar.zza = str;
        zzhubVar.zzb = zzhtxVar2;
        zzhubVar.zze = 2;
        Object objZzo = zzo(str, zzhubVar);
        if (objZzo != coroutine_suspended) {
            str2 = str;
            zzhtxVar = zzhtxVar2;
            objZzn = objZzo;
            zzhtv zzhtvVar22 = (zzhtv) objZzn;
            zzhubVar.zza = zzhtxVar;
            zzhubVar.zzb = zzhtvVar22;
            zzhubVar.zze = 3;
            objZzp = zzp(str2, zzhubVar);
            if (objZzp != coroutine_suspended) {
            }
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    @Override // com.google.android.gms.internal.wear_companion.zzhty
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzf(String str, List list, Continuation continuation) {
        zzhuk zzhukVar;
        long epochMilli;
        byte[] bArrZza;
        String str2 = str;
        List list2 = list;
        if (continuation instanceof zzhuk) {
            zzhukVar = (zzhuk) continuation;
            int i = zzhukVar.zze;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhukVar.zze = i - Integer.MIN_VALUE;
            } else {
                zzhukVar = new zzhuk(this, continuation);
            }
        }
        zzhuk zzhukVar2 = zzhukVar;
        Object objZzb = zzhukVar2.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhukVar2.zze;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzb);
            epochMilli = Instant.now().toEpochMilli();
            String str3 = zzh;
            if (Log.isLoggable(str3, 4)) {
                List list3 = list2;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                Iterator it = list3.iterator();
                while (it.hasNext()) {
                    arrayList.add(((zzhtu) it.next()).zzb());
                }
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 21 + String.valueOf(epochMilli).length() + 2 + arrayList.toString().length());
                sb.append("[");
                sb.append(str2);
                sb.append("] Updating tiles at ");
                sb.append(epochMilli);
                sb.append(": ");
                sb.append(arrayList);
                Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str3.length()).iterator();
                while (it2.hasNext()) {
                    Log.i(str3, it2.next());
                }
            }
            zzany builder = zzanz.zzd();
            String str4 = "builder";
            Intrinsics.checkNotNullParameter(builder, "builder");
            builder.zzc(epochMilli);
            String value = this.zze.getPackageName();
            String str5 = "getPackageName(...)";
            Intrinsics.checkNotNullExpressionValue(value, "getPackageName(...)");
            Intrinsics.checkNotNullParameter(value, "value");
            builder.zzd(value);
            Iterator it3 = list2.iterator();
            while (it3.hasNext()) {
                zzhtu zzhtuVar = (zzhtu) it3.next();
                List listZza = builder.zza();
                Iterator it4 = it3;
                Intrinsics.checkNotNullExpressionValue(listZza, "getTileConfigsList(...)");
                zzjnj zzjnjVar = new zzjnj(listZza);
                zzanv zzanvVarZzd = zzanw.zzd();
                Intrinsics.checkNotNullParameter(zzanvVarZzd, str4);
                zzanvVarZzd.zzb(zzhtuVar.zza());
                zzaoe zzaoeVarZzc = zzaof.zzc();
                Intrinsics.checkNotNullParameter(zzaoeVarZzc, str4);
                String str6 = str4;
                String value2 = zzhtuVar.zzb().getPackageName();
                Intrinsics.checkNotNullExpressionValue(value2, str5);
                Intrinsics.checkNotNullParameter(value2, "value");
                zzaoeVarZzc.zza(value2);
                String value3 = zzhtuVar.zzb().getClassName();
                String str7 = str5;
                Intrinsics.checkNotNullExpressionValue(value3, "getClassName(...)");
                Intrinsics.checkNotNullParameter(value3, "value");
                zzaoeVarZzc.zzb(value3);
                zzjjo zzjjoVarZzR = zzaoeVarZzc.zzR();
                Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
                zzaof value4 = (zzaof) zzjjoVarZzR;
                Intrinsics.checkNotNullParameter(value4, "value");
                zzanvVarZzd.zza(value4);
                zzbpu zzbpuVarZzc = zzhtuVar.zzc();
                if (zzbpuVarZzc != null && (bArrZza = zzbpuVarZzc.zza()) != null) {
                    zzjhx value5 = zzjhx.zzp(bArrZza, 0, bArrZza.length);
                    Intrinsics.checkNotNullExpressionValue(value5, "copyFrom(...)");
                    Intrinsics.checkNotNullParameter(value5, "value");
                    zzanvVarZzd.zzc(value5);
                }
                zzjjo zzjjoVarZzR2 = zzanvVarZzd.zzR();
                Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR2, "build(...)");
                zzanw value6 = (zzanw) zzjjoVarZzR2;
                Intrinsics.checkNotNullParameter(zzjnjVar, "<this>");
                Intrinsics.checkNotNullParameter(value6, "value");
                builder.zzb(value6);
                it3 = it4;
                str5 = str7;
                str4 = str6;
            }
            zzjjo zzjjoVarZzR3 = builder.zzR();
            Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR3, "build(...)");
            zzbji zzbjiVar = this.zzc;
            String strZza = zza.zza(str2);
            byte[] bArrZzah = ((zzanz) zzjjoVarZzR3).zzah();
            Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
            zzhukVar2.zzf = str2;
            zzhukVar2.zza = list2;
            zzhukVar2.zzb = epochMilli;
            zzhukVar2.zze = 1;
            objZzb = zzbji.zzb(zzbjiVar, strZza, bArrZzah, null, false, zzhukVar2, 12, null);
            if (objZzb != coroutine_suspended) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzb);
            return objZzb;
        }
        long j = zzhukVar2.zzb;
        List list4 = (List) zzhukVar2.zza;
        String str8 = zzhukVar2.zzf;
        ResultKt.throwOnFailure(objZzb);
        epochMilli = j;
        list2 = list4;
        str2 = str8;
        if (((SuccessOrFailure) objZzb).isSuccess()) {
            return new zzhtv(list2, epochMilli);
        }
        String str9 = zzh;
        if (Log.isLoggable(str9, 5)) {
            Iterator<String> it5 = StringsKt.chunked("Error writing tile configs data item.", 4064 - str9.length()).iterator();
            while (it5.hasNext()) {
                Log.w(str9, it5.next());
            }
        }
        zzhukVar2.zzf = null;
        zzhukVar2.zza = null;
        zzhukVar2.zze = 2;
        Object objZzp = zzp(str2, zzhukVar2);
        return objZzp == coroutine_suspended ? coroutine_suspended : objZzp;
    }
}
