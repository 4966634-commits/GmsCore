package com.google.android.gms.internal.wear_companion;

import android.content.ComponentName;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.util.Log;
import com.google.android.gms.wearable.Asset;
import com.google.android.gms.wearable.DataItem;
import com.google.android.gms.wearable.DataItemAsset;
import com.google.android.gms.wearable.DataMap;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.watchfaces.DefaultWatchFaceInfo;
import com.google.common.base.Optional;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zziaq implements zzhyv {
    public static final zzhzh zza = new zzhzh(null);
    private final zzbjd zzb;
    private final zzbla zzc;
    private final zzbjj zzd;
    private final CoroutineDispatcher zze;
    private final CoroutineDispatcher zzf;
    private final zzbkz zzg;
    private final Context zzh;
    private int zzi;

    public zziaq(zzbjd dataClientReader, zzbla messageClientSender, zzbjj registerableDataClient, CoroutineDispatcher mainDispatcher, CoroutineDispatcher backgroundDispatcher, zzbkz messageClientReceiver, Context context) {
        Intrinsics.checkNotNullParameter(dataClientReader, "dataClientReader");
        Intrinsics.checkNotNullParameter(messageClientSender, "messageClientSender");
        Intrinsics.checkNotNullParameter(registerableDataClient, "registerableDataClient");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.checkNotNullParameter(messageClientReceiver, "messageClientReceiver");
        Intrinsics.checkNotNullParameter(context, "context");
        this.zzb = dataClientReader;
        this.zzc = messageClientSender;
        this.zzd = registerableDataClient;
        this.zze = mainDispatcher;
        this.zzf = backgroundDispatcher;
        this.zzg = messageClientReceiver;
        this.zzh = context;
        this.zzi = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a0, code lost:
    
        if (((com.google.android.gms.internal.wear_companion.zzbja) r9).zzf(r8, r0) != r1) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r8v1, types: [T, java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzH(String str, Continuation continuation) {
        zzhzr zzhzrVar;
        Ref.ObjectRef objectRef;
        if (continuation instanceof zzhzr) {
            zzhzrVar = (zzhzr) continuation;
            int i = zzhzrVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhzrVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzhzrVar = new zzhzr(this, continuation);
            }
        }
        Object objZzf = zzhzrVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhzrVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzf);
            String str2 = zziar.zza;
            if (Log.isLoggable(str2, 4)) {
                Iterator<String> it = StringsKt.chunked("Fetching watch face favorites ID list for ".concat(String.valueOf(str)), 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str2, it.next());
                }
            }
            zzbjd zzbjdVar = this.zzb;
            String strZza = zzawf.zzb.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
            zzhzrVar.zzc = 1;
            objZzf = zzbjdVar.zzf(str, strZza, zzhzrVar);
            if (objZzf != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = zzhzrVar.zzd;
            ResultKt.throwOnFailure(objZzf);
            String str3 = zziar.zza;
            if (Log.isLoggable(str3, 4)) {
                T t = objectRef.element;
                new StringBuilder(String.valueOf(t).length() + 35);
                Objects.toString(t);
                Iterator<String> it2 = StringsKt.chunked("Fetched watch face favorites list: ".concat(String.valueOf(t)), 4064 - str3.length()).iterator();
                while (it2.hasNext()) {
                    Log.i(str3, it2.next());
                }
            }
            return objectRef.element;
        }
        ResultKt.throwOnFailure(objZzf);
        objectRef = new Ref.ObjectRef();
        objectRef.element = CollectionsKt.emptyList();
        zzhzs zzhzsVar = new zzhzs(objectRef, null);
        zzhzrVar.zzd = objectRef;
        zzhzrVar.zzc = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List zzI(DataItem dataItem) throws zzjkj {
        byte[] data = dataItem.getData();
        Intrinsics.checkNotNull(data);
        zzawt zzawtVarZzb = zzawt.zzb(data);
        Intrinsics.checkNotNullExpressionValue(zzawtVarZzb, "parseFrom(...)");
        List listZza = zzawtVarZzb.zza();
        Intrinsics.checkNotNullExpressionValue(listZza, "getFavoriteIdsList(...)");
        List list = CollectionsKt.toList(listZza);
        String str = zziar.zza;
        if (Log.isLoggable(str, 4)) {
            new StringBuilder(String.valueOf(list).length() + 30);
            Objects.toString(list);
            Iterator<String> it = StringsKt.chunked("Fetched favorites order list: ".concat(String.valueOf(list)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b5 A[Catch: Exception -> 0x0034, TryCatch #0 {Exception -> 0x0034, blocks: (B:13:0x002f, B:34:0x00af, B:36:0x00b5, B:38:0x00bf, B:39:0x00cf, B:41:0x00d5, B:19:0x003f, B:31:0x0097, B:22:0x0046, B:24:0x0051, B:25:0x0078, B:27:0x007e, B:28:0x0088), top: B:53:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzJ(String str, Continuation continuation) {
        zzhzp zzhzpVar;
        Map map;
        if (continuation instanceof zzhzp) {
            zzhzpVar = (zzhzp) continuation;
            int i = zzhzpVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhzpVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzhzpVar = new zzhzp(this, continuation);
            }
        }
        Object objZzc = zzhzpVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhzpVar.zzd;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objZzc);
                String str2 = zziar.zza;
                if (Log.isLoggable(str2, 4)) {
                    StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 34);
                    sb.append("Fetching watch face favorites for ");
                    sb.append(str);
                    Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                    while (it.hasNext()) {
                        Log.i(str2, it.next());
                    }
                }
                zzbjd zzbjdVar = this.zzb;
                String strZzT = zzT();
                zzhzpVar.zzd = 1;
                objZzc = zzbjdVar.zzc(str, strZzT, zzhzpVar);
                if (objZzc == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                map = (Map) zzhzpVar.zza;
                ResultKt.throwOnFailure(objZzc);
                if (map.isEmpty()) {
                    String str3 = zziar.zza;
                    if (Log.isLoggable(str3, 6)) {
                        Iterator<String> it2 = StringsKt.chunked("No watch face favorites found", 4064 - str3.length()).iterator();
                        while (it2.hasNext()) {
                            Log.e(str3, it2.next());
                        }
                    }
                }
                return map;
            }
            ResultKt.throwOnFailure(objZzc);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            zzhzq zzhzqVar = new zzhzq(this, linkedHashMap, null);
            zzhzpVar.zza = linkedHashMap;
            zzhzpVar.zzd = 2;
            if (((zzbja) objZzc).zzc(zzhzqVar, zzhzpVar) != coroutine_suspended) {
                map = linkedHashMap;
                if (map.isEmpty()) {
                }
                return map;
            }
            return coroutine_suspended;
        } catch (Exception e) {
            String str4 = zziar.zza;
            if (Log.isLoggable(str4, 6)) {
                Iterator<String> it3 = StringsKt.chunked("Exception while fetching watch face favorites", 4064 - str4.length()).iterator();
                while (it3.hasNext()) {
                    Log.e(str4, it3.next(), e);
                }
            }
            return MapsKt.emptyMap();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzK(String str, Continuation continuation) {
        zzhzl zzhzlVar;
        Ref.ObjectRef objectRef;
        if (continuation instanceof zzhzl) {
            zzhzlVar = (zzhzl) continuation;
            int i = zzhzlVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhzlVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzhzlVar = new zzhzl(this, continuation);
            }
        }
        Object objZzf = zzhzlVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhzlVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzf);
            String str2 = zziar.zza;
            if (Log.isLoggable(str2, 4)) {
                Iterator<String> it = StringsKt.chunked("Fetching current watch face for ".concat(String.valueOf(str)), 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str2, it.next());
                }
            }
            zzbjd zzbjdVar = this.zzb;
            String strZza = zzaqk.zza.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
            zzhzlVar.zzc = 1;
            objZzf = zzbjdVar.zzf(str, strZza, zzhzlVar);
            if (objZzf != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = zzhzlVar.zzd;
            ResultKt.throwOnFailure(objZzf);
            if (objectRef.element == 0) {
                String str3 = zziar.zza;
                if (Log.isLoggable(str3, 6)) {
                    Iterator<String> it2 = StringsKt.chunked("current watch face not found", 4064 - str3.length()).iterator();
                    while (it2.hasNext()) {
                        Log.e(str3, it2.next());
                    }
                }
            }
            return objectRef.element;
        }
        ResultKt.throwOnFailure(objZzf);
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        zzhzm zzhzmVar = new zzhzm(objectRef2, this, null);
        zzhzlVar.zzd = objectRef2;
        zzhzlVar.zzc = 2;
        if (((zzbja) objZzf).zze(zzhzmVar, zzhzlVar) != coroutine_suspended) {
            objectRef = objectRef2;
            if (objectRef.element == 0) {
            }
            return objectRef.element;
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzL(String str, ComponentName componentName, Continuation continuation) {
        zzhzn zzhznVar;
        Ref.ObjectRef objectRef;
        if (continuation instanceof zzhzn) {
            zzhznVar = (zzhzn) continuation;
            int i = zzhznVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhznVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzhznVar = new zzhzn(this, continuation);
            }
        }
        Object objZzf = zzhznVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhznVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzf);
            String str2 = zziar.zza;
            if (Log.isLoggable(str2, 4)) {
                Iterator<String> it = StringsKt.chunked("Fetching default watchface for ".concat(String.valueOf(str)), 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str2, it.next());
                }
            }
            zzbjd zzbjdVar = this.zzb;
            String strZza = zzaqf.zza.zza();
            String packageName = componentName.getPackageName();
            String className = componentName.getClassName();
            int length = strZza.length();
            StringBuilder sb = new StringBuilder(length + 1 + String.valueOf(packageName).length() + 1 + String.valueOf(className).length());
            sb.append(strZza);
            sb.append("/");
            sb.append(packageName);
            sb.append("/");
            sb.append(className);
            String string = sb.toString();
            zzhznVar.zzc = 1;
            objZzf = zzbjdVar.zzf(str, string, zzhznVar);
            if (objZzf != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = zzhznVar.zzd;
            ResultKt.throwOnFailure(objZzf);
            return objectRef.element;
        }
        ResultKt.throwOnFailure(objZzf);
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        zzhzo zzhzoVar = new zzhzo(objectRef2, this, null);
        zzhznVar.zzd = objectRef2;
        zzhznVar.zzc = 2;
        if (((zzbja) objZzf).zze(zzhzoVar, zzhznVar) != coroutine_suspended) {
            objectRef = objectRef2;
            return objectRef.element;
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzM(String str, Continuation continuation) {
        zzhzj zzhzjVar;
        Map map;
        if (continuation instanceof zzhzj) {
            zzhzjVar = (zzhzj) continuation;
            int i = zzhzjVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhzjVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzhzjVar = new zzhzj(this, continuation);
            }
        }
        Object objZzc = zzhzjVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhzjVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzc);
            String str2 = zziar.zza;
            if (Log.isLoggable(str2, 4)) {
                Iterator<String> it = StringsKt.chunked("Fetching available watch faces for ".concat(String.valueOf(str)), 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str2, it.next());
                }
            }
            zzbjd zzbjdVar = this.zzb;
            zzhzjVar.zzd = 1;
            objZzc = zzbjdVar.zzc(str, "/watch_face/", zzhzjVar);
            if (objZzc != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            map = (Map) zzhzjVar.zza;
            ResultKt.throwOnFailure(objZzc);
            if (map.isEmpty()) {
                String str3 = zziar.zza;
                if (Log.isLoggable(str3, 6)) {
                    Iterator<String> it2 = StringsKt.chunked("No watch faces found", 4064 - str3.length()).iterator();
                    while (it2.hasNext()) {
                        Log.e(str3, it2.next());
                    }
                }
            }
            return map;
        }
        ResultKt.throwOnFailure(objZzc);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        zzhzk zzhzkVar = new zzhzk(linkedHashMap, this, null);
        zzhzjVar.zza = linkedHashMap;
        zzhzjVar.zzd = 2;
        if (((zzbja) objZzc).zzc(zzhzkVar, zzhzjVar) != coroutine_suspended) {
            map = linkedHashMap;
            if (map.isEmpty()) {
            }
            return map;
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzN(String str, Continuation continuation) {
        zzhzt zzhztVar;
        List list;
        if (continuation instanceof zzhzt) {
            zzhztVar = (zzhzt) continuation;
            int i = zzhztVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhztVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzhztVar = new zzhzt(this, continuation);
            }
        }
        Object objZzc = zzhztVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhztVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzc);
            String str2 = zziar.zza;
            if (Log.isLoggable(str2, 4)) {
                Iterator<String> it = StringsKt.chunked("Fetching available watch face flavors for ".concat(String.valueOf(str)), 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str2, it.next());
                }
            }
            zzbjd zzbjdVar = this.zzb;
            String str3 = zziar.zzb;
            zzhztVar.zzd = 1;
            objZzc = zzbjdVar.zzc(str, str3, zzhztVar);
            if (objZzc != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) zzhztVar.zza;
            ResultKt.throwOnFailure(objZzc);
            if (list.isEmpty()) {
                String str4 = zziar.zza;
                if (Log.isLoggable(str4, 6)) {
                    Iterator<String> it2 = StringsKt.chunked("No watch face flavors found", 4064 - str4.length()).iterator();
                    while (it2.hasNext()) {
                        Log.e(str4, it2.next());
                    }
                }
            }
            return list;
        }
        ResultKt.throwOnFailure(objZzc);
        ArrayList arrayList = new ArrayList();
        zzhzu zzhzuVar = new zzhzu(this, arrayList, null);
        zzhztVar.zza = arrayList;
        zzhztVar.zzd = 2;
        if (((zzbja) objZzc).zzd(zzhzuVar, zzhztVar) != coroutine_suspended) {
            list = arrayList;
            if (list.isEmpty()) {
            }
            return list;
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzaqh zzO(DataItem dataItem) {
        DataMap dataMapZzh = this.zzb.zzh(dataItem);
        zzaqg zzaqgVarZza = zzaqh.zza();
        zzaqgVarZza.zzb(dataMapZzh);
        zzaqh zzaqhVarZza = zzaqgVarZza.zza();
        String str = zziar.zza;
        if (Log.isLoggable(str, 4)) {
            new StringBuilder(zzaqhVarZza.toString().length() + 20);
            zzaqhVarZza.toString();
            Iterator<String> it = StringsKt.chunked("Fetched watch face: ".concat(zzaqhVarZza.toString()), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        Intrinsics.checkNotNull(zzaqhVarZza);
        return zzaqhVarZza;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzP(zzbjb zzbjbVar, Continuation continuation) {
        try {
            zzawz zzawzVarZzi = zzawz.zzi(zzbjbVar.zzb());
            Intrinsics.checkNotNull(zzawzVarZzi);
            zzbjc zzbjcVar = (zzbjc) zzbjbVar.zzc().get(zzawzVarZzi.zzd());
            if (zzbjcVar != null) {
                zziae zziaeVar = new zziae(this, zzbjcVar, null);
                String str = zziar.zza;
                if (Log.isLoggable(str, 4)) {
                    new StringBuilder(String.valueOf(zzawzVarZzi).length() + 27);
                    zzawzVarZzi.toString();
                    Iterator<String> it = StringsKt.chunked("Fetched watch face flavor: ".concat(String.valueOf(zzawzVarZzi)), 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.i(str, it.next());
                    }
                }
                String strZza = zzawzVarZzi.zza();
                Intrinsics.checkNotNullExpressionValue(strZza, "getFlavorId(...)");
                ComponentName componentName = new ComponentName(zzawzVarZzi.zzb(), zzawzVarZzi.zzc());
                zzbaq zzbaqVarZzg = zzawzVarZzi.zze() ? zzawzVarZzi.zzg() : null;
                List listZzh = zzawzVarZzi.zzh();
                return new zzhys(strZza, componentName, zziaeVar, zzbaqVarZzg, true != listZzh.isEmpty() ? listZzh : null);
            }
        } catch (zzjkj unused) {
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzhyr zzQ(DataItem dataItem) throws zzjkj {
        Optional optionalAbsent;
        byte[] data = dataItem.getData();
        Intrinsics.checkNotNull(data);
        zzawq zzawqVarZzj = zzawq.zzj(data);
        Intrinsics.checkNotNullExpressionValue(zzawqVarZzj, "parseFrom(...)");
        int iZzc = zzawqVarZzj.zza().zzc();
        String str = zziar.zza;
        if (Log.isLoggable(str, 4)) {
            StringBuilder sb = new StringBuilder(String.valueOf(iZzc).length() + 29);
            sb.append("Fetched watch face favorite: ");
            sb.append(iZzc);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        DataItemAsset dataItemAsset = null;
        if (zzawqVarZzj.zzg() && dataItem.getAssets().containsKey(zzawqVarZzj.zzh().zzc())) {
            dataItemAsset = dataItem.getAssets().get(zzawqVarZzj.zzh().zzc());
        }
        DataItemAsset dataItemAsset2 = dataItemAsset;
        if (dataItemAsset2 == null) {
            String str2 = zziar.zza;
            if (Log.isLoggable(str2, 6)) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(iZzc).length() + 26);
                sb2.append("Failed to fetch asset for ");
                sb2.append(iZzc);
                Iterator<String> it2 = StringsKt.chunked(sb2.toString(), 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.e(str2, it2.next());
                }
            }
        }
        ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(zzawqVarZzj.zzb().zzc());
        if (zzawqVarZzj.zzc()) {
            optionalAbsent = zzioz.zza(zzawqVarZzj.zzd());
        } else {
            optionalAbsent = Optional.absent();
            Intrinsics.checkNotNull(optionalAbsent);
        }
        Optional optional = optionalAbsent;
        Optional optionalZza = zzioz.zza(zzawqVarZzj.zze());
        String strZzc = zzawqVarZzj.zzi().zzc();
        Intrinsics.checkNotNullExpressionValue(strZzc, "getValue(...)");
        return new zzhyr(iZzc, componentNameUnflattenFromString, optional, optionalZza, dataItemAsset2, strZzc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzhyj zzR(DataItem dataItem) throws zzjkj {
        byte[] data = dataItem.getData();
        Intrinsics.checkNotNull(data);
        zzaqn zzaqnVarZzd = zzaqn.zzd(data);
        Intrinsics.checkNotNullExpressionValue(zzaqnVarZzd, "parseFrom(...)");
        String str = zziar.zza;
        if (Log.isLoggable(str, 4)) {
            String strZzc = zzaqnVarZzd.zza().zzc();
            int iZzc = zzaqnVarZzd.zzb().zzc();
            boolean zZzc = zzaqnVarZzd.zzc().zzc();
            int length = String.valueOf(strZzc).length();
            StringBuilder sb = new StringBuilder(length + 44 + String.valueOf(iZzc).length() + 12 + String.valueOf(zZzc).length());
            sb.append("Fetched current watch face:  ");
            sb.append(strZzc);
            sb.append("  Favorite ID: ");
            sb.append(iZzc);
            sb.append(" isDefault: ");
            sb.append(zZzc);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        return new zzhyj(ComponentName.unflattenFromString(zzaqnVarZzd.zza().zzc()), Integer.valueOf(zzaqnVarZzd.zzb().zzc()), zzaqnVarZzd.zzc().zzc());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzS(DataItem dataItem, Continuation continuation) {
        zzhzy zzhzyVar;
        zzavr zzavrVar;
        Bitmap bitmapZzf;
        if (continuation instanceof zzhzy) {
            zzhzyVar = (zzhzy) continuation;
            int i = zzhzyVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhzyVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzhzyVar = new zzhzy(this, continuation);
            }
        }
        Object obj = zzhzyVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhzyVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                byte[] data = dataItem.getData();
                Intrinsics.checkNotNull(data);
                zzavr zzavrVarZze = zzavr.zze(data);
                Intrinsics.checkNotNull(zzavrVarZze);
                DataItemAsset dataItemAsset = dataItem.getAssets().get(zzavrVarZze.zzd());
                zzbjd zzbjdVar = this.zzb;
                Intrinsics.checkNotNull(dataItemAsset);
                zzhzyVar.zzd = zzavrVarZze;
                zzhzyVar.zzc = 1;
                Object objZzj = zzbjdVar.zzj(dataItemAsset, zzhzyVar);
                if (objZzj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objZzj;
                zzavrVar = zzavrVarZze;
            } catch (zzjkj unused) {
                return null;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzavrVar = zzhzyVar.zzd;
            ResultKt.throwOnFailure(obj);
        }
        byte[] bArr = (byte[]) obj;
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        BitmapDrawable bitmapDrawable = (bitmapDecodeByteArray == null || (bitmapZzf = zzche.zza.zzf(bitmapDecodeByteArray)) == null) ? null : new BitmapDrawable(this.zzh.getResources(), bitmapZzf);
        if (bitmapDrawable == null) {
            String str = zziar.zza;
            if (Log.isLoggable(str, 6)) {
                Iterator<String> it = StringsKt.chunked("Preview = null for default watchface.", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str, it.next());
                }
            }
        }
        zzciu zzciuVar = new zzciu(new zzhzz(bitmapDrawable, null), this.zze);
        String strZza = zzavrVar.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPackageName(...)");
        String strZzb = zzavrVar.zzb();
        Intrinsics.checkNotNullExpressionValue(strZzb, "getClassName(...)");
        String strZzc = zzavrVar.zzc();
        Intrinsics.checkNotNullExpressionValue(strZzc, "getDisplayName(...)");
        return new DefaultWatchFaceInfo(strZza, strZzb, strZzc, zzciuVar);
    }

    private final String zzT() {
        return zzawf.zza.zza().concat("/");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int zzU(String str) {
        return Integer.parseInt((String) StringsKt.split$default((CharSequence) str, new String[]{"/"}, false, 0, 6, (Object) null).get(r6.size() - 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzV(String str, String str2, Continuation continuation) throws zzjkj {
        zziaa zziaaVar;
        if (continuation instanceof zziaa) {
            zziaaVar = (zziaa) continuation;
            int i = zziaaVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zziaaVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zziaaVar = new zziaa(this, continuation);
            }
        }
        Object result = zziaaVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zziaaVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(result);
            zziaaVar.zzd = str;
            zziaaVar.zze = str2;
            zziaaVar.zzc = 1;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(zziaaVar), 1);
            cancellableContinuationImpl.initCancellability();
            zziac zziacVar = new zziac(str, this, cancellableContinuationImpl);
            String str3 = zziar.zza;
            if (zzbne.zza() ? Log.isLoggable(str3, 3) : Log.isLoggable(str3, 4)) {
                Iterator<String> it = StringsKt.chunked("Registering favorites_operation_response listener", 4064 - str3.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str3, it.next());
                }
            }
            zzbkz zzbkzVar = this.zzg;
            String strZza = zzawf.zzg.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
            zzbkzVar.zza(strZza, zziacVar);
            cancellableContinuationImpl.invokeOnCancellation(new zziab(this, zziacVar));
            result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(zziaaVar);
            }
            if (result == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = zziaaVar.zze;
            ResultKt.throwOnFailure(result);
        }
        zzawi zzawiVarZza = zzawi.zza((byte[]) result);
        Intrinsics.checkNotNullExpressionValue(zzawiVarZza, "parseFrom(...)");
        String str4 = zziar.zza;
        if (Log.isLoggable(str4, 4)) {
            int iZzc = zzawiVarZza.zzc();
            String strZza2 = zzawk.zza(iZzc);
            if (iZzc == 0) {
                throw null;
            }
            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 33 + String.valueOf(strZza2).length());
            sb.append("FavoritesOperationResponse for ");
            sb.append(str2);
            sb.append(": ");
            sb.append(strZza2);
            Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str4.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str4, it2.next());
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhyv
    public final void zza(String peerId, Function2 onAddedOrUpdated, Function1 onDeleted) {
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        Intrinsics.checkNotNullParameter(onAddedOrUpdated, "onAddedOrUpdated");
        Intrinsics.checkNotNullParameter(onDeleted, "onDeleted");
        String str = zziar.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("Registering listener for watch faces changed events.", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        this.zzd.zza(peerId, "/watch_face/", new zziak(this, onAddedOrUpdated, onDeleted));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhyv
    public final void zzb(String peerId, Function1 onAddedOrUpdated, Function1 onDeleted) {
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        Intrinsics.checkNotNullParameter(onAddedOrUpdated, "onAddedOrUpdated");
        Intrinsics.checkNotNullParameter(onDeleted, "onDeleted");
        String str = zziar.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("Registering listener for favorite info changed events.", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        this.zzd.zza(peerId, zzT(), new zziai(this, onAddedOrUpdated, onDeleted));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhyv
    public final void zzc(String peerId, Function1 onFavoritesOrderChanged) {
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        Intrinsics.checkNotNullParameter(onFavoritesOrderChanged, "onFavoritesOrderChanged");
        String str = zziar.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("Registering listener for favorite order changed events.", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        zzbjj zzbjjVar = this.zzd;
        String strZza = zzawf.zzb.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        zzbjjVar.zza(peerId, strZza, new zziaj(this, onFavoritesOrderChanged));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhyv
    public final void zzd(String peerId, Function1 onActiveWatchFaceChanged) {
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        Intrinsics.checkNotNullParameter(onActiveWatchFaceChanged, "onActiveWatchFaceChanged");
        String str = zziar.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("Registering listener for active watch face changed events.", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        zzbjj zzbjjVar = this.zzd;
        String strZza = zzaqk.zza.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        zzbjjVar.zza(peerId, strZza, new zziah(onActiveWatchFaceChanged, this));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhyv
    public final void zze(String peerId, Function1 onAddedOrUpdated, Function1 onDeleted) {
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        Intrinsics.checkNotNullParameter(onAddedOrUpdated, "onAddedOrUpdated");
        Intrinsics.checkNotNullParameter(onDeleted, "onDeleted");
        String str = zziar.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("Registering listener for watch face flavor changed events.", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        this.zzd.zza(peerId, zziar.zzb, new zzian(this, onDeleted, onAddedOrUpdated));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhyv
    public final void zzf(String peerId, Function1 onTransferRequestReceivedHandler) {
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        Intrinsics.checkNotNullParameter(onTransferRequestReceivedHandler, "onTransferRequestReceivedHandler");
        String str = zziar.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("Registering listener for watch face editing transfer requests.", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        zzhyq zzhyqVar = new zzhyq(peerId, onTransferRequestReceivedHandler, this.zze);
        zzbkz zzbkzVar = this.zzg;
        String strZza = zzaqu.zza.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        zzbkzVar.zzc(strZza, zzhyqVar.zza(), peerId);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x014c A[Catch: Exception -> 0x0047, TryCatch #0 {Exception -> 0x0047, blocks: (B:13:0x0042, B:61:0x013a, B:64:0x0148, B:66:0x014c, B:69:0x0155, B:70:0x0159, B:18:0x005f, B:52:0x0112, B:54:0x0116, B:56:0x011c, B:58:0x0122, B:21:0x0077, B:48:0x00f7, B:24:0x0089, B:44:0x00de, B:27:0x0098, B:40:0x00c8, B:30:0x00a1, B:36:0x00b4, B:33:0x00a8), top: B:80:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0155 A[Catch: Exception -> 0x0047, TryCatch #0 {Exception -> 0x0047, blocks: (B:13:0x0042, B:61:0x013a, B:64:0x0148, B:66:0x014c, B:69:0x0155, B:70:0x0159, B:18:0x005f, B:52:0x0112, B:54:0x0116, B:56:0x011c, B:58:0x0122, B:21:0x0077, B:48:0x00f7, B:24:0x0089, B:44:0x00de, B:27:0x0098, B:40:0x00c8, B:30:0x00a1, B:36:0x00b4, B:33:0x00a8), top: B:80:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzhyv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzg(String str, Continuation continuation) {
        zzhzv zzhzvVar;
        Object objZzN;
        String str2;
        Map map;
        Object objZzJ;
        List list;
        Object objZzH;
        String str3;
        Map map2;
        Map map3;
        Object objZzK;
        Map map4;
        List list2;
        List list3;
        zzhyj zzhyjVar;
        Map map5;
        List list4;
        List list5;
        DefaultWatchFaceInfo defaultWatchFaceInfo;
        ComponentName componentNameZza;
        zzhyj zzhyjVar2;
        Map map6;
        Map map7;
        if (continuation instanceof zzhzv) {
            zzhzvVar = (zzhzv) continuation;
            int i = zzhzvVar.zzh;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhzvVar.zzh = i - Integer.MIN_VALUE;
            } else {
                zzhzvVar = new zzhzv(this, continuation);
            }
        }
        Object objZzM = zzhzvVar.zzf;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (zzhzvVar.zzh) {
                case 0:
                    ResultKt.throwOnFailure(objZzM);
                    zzhzvVar.zza = str;
                    zzhzvVar.zzh = 1;
                    objZzM = zzM(str, zzhzvVar);
                    if (objZzM != coroutine_suspended) {
                        Map map8 = (Map) objZzM;
                        zzhzvVar.zza = str;
                        zzhzvVar.zzb = map8;
                        zzhzvVar.zzh = 2;
                        objZzN = zzN(str, zzhzvVar);
                        if (objZzN == coroutine_suspended) {
                            str2 = str;
                            map = map8;
                            objZzM = objZzN;
                            List list6 = (List) objZzM;
                            zzhzvVar.zza = str2;
                            zzhzvVar.zzb = map;
                            zzhzvVar.zzc = list6;
                            zzhzvVar.zzh = 3;
                            objZzJ = zzJ(str2, zzhzvVar);
                            if (objZzJ == coroutine_suspended) {
                                list = list6;
                                objZzM = objZzJ;
                                Map map9 = (Map) objZzM;
                                zzhzvVar.zza = str2;
                                zzhzvVar.zzb = map;
                                zzhzvVar.zzc = list;
                                zzhzvVar.zzd = map9;
                                zzhzvVar.zzh = 4;
                                objZzH = zzH(str2, zzhzvVar);
                                if (objZzH == coroutine_suspended) {
                                    str3 = str2;
                                    map2 = map;
                                    map3 = map9;
                                    objZzM = objZzH;
                                    List list7 = (List) objZzM;
                                    zzhzvVar.zza = str3;
                                    zzhzvVar.zzb = map2;
                                    zzhzvVar.zzc = list;
                                    zzhzvVar.zzd = map3;
                                    zzhzvVar.zze = list7;
                                    zzhzvVar.zzh = 5;
                                    objZzK = zzK(str3, zzhzvVar);
                                    if (objZzK == coroutine_suspended) {
                                        List list8 = list;
                                        map4 = map3;
                                        list2 = list7;
                                        objZzM = objZzK;
                                        list3 = list8;
                                        zzhyjVar = (zzhyj) objZzM;
                                        if (zzhyjVar != null || !zzhyjVar.zzc() || (componentNameZza = zzhyjVar.zza()) == null) {
                                            List list9 = list3;
                                            map5 = map4;
                                            list4 = list9;
                                            list5 = list2;
                                            defaultWatchFaceInfo = null;
                                            return new zzhym(map2, list4, map5, list5, zzhyjVar == null ? zzhyjVar.zza() : null, zzhyjVar != null ? zzhyjVar.zzb() : null, defaultWatchFaceInfo);
                                        }
                                        zzhzvVar.zza = map2;
                                        zzhzvVar.zzb = list3;
                                        zzhzvVar.zzc = map4;
                                        zzhzvVar.zzd = list2;
                                        zzhzvVar.zze = zzhyjVar;
                                        zzhzvVar.zzh = 6;
                                        Object objZzL = zzL(str3, componentNameZza, zzhzvVar);
                                        if (objZzL != coroutine_suspended) {
                                            objZzM = objZzL;
                                            zzhyjVar2 = zzhyjVar;
                                            map6 = map4;
                                            map7 = map2;
                                            list4 = list3;
                                            list5 = list2;
                                            defaultWatchFaceInfo = (DefaultWatchFaceInfo) objZzM;
                                            map2 = map7;
                                            map5 = map6;
                                            zzhyjVar = zzhyjVar2;
                                            return new zzhym(map2, list4, map5, list5, zzhyjVar == null ? zzhyjVar.zza() : null, zzhyjVar != null ? zzhyjVar.zzb() : null, defaultWatchFaceInfo);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return coroutine_suspended;
                case 1:
                    str = (String) zzhzvVar.zza;
                    ResultKt.throwOnFailure(objZzM);
                    Map map82 = (Map) objZzM;
                    zzhzvVar.zza = str;
                    zzhzvVar.zzb = map82;
                    zzhzvVar.zzh = 2;
                    objZzN = zzN(str, zzhzvVar);
                    if (objZzN == coroutine_suspended) {
                    }
                    break;
                case 2:
                    map = (Map) zzhzvVar.zzb;
                    String str4 = (String) zzhzvVar.zza;
                    ResultKt.throwOnFailure(objZzM);
                    str2 = str4;
                    List list62 = (List) objZzM;
                    zzhzvVar.zza = str2;
                    zzhzvVar.zzb = map;
                    zzhzvVar.zzc = list62;
                    zzhzvVar.zzh = 3;
                    objZzJ = zzJ(str2, zzhzvVar);
                    if (objZzJ == coroutine_suspended) {
                    }
                    break;
                case 3:
                    List list10 = (List) zzhzvVar.zzc;
                    Map map10 = (Map) zzhzvVar.zzb;
                    str2 = (String) zzhzvVar.zza;
                    ResultKt.throwOnFailure(objZzM);
                    list = list10;
                    map = map10;
                    Map map92 = (Map) objZzM;
                    zzhzvVar.zza = str2;
                    zzhzvVar.zzb = map;
                    zzhzvVar.zzc = list;
                    zzhzvVar.zzd = map92;
                    zzhzvVar.zzh = 4;
                    objZzH = zzH(str2, zzhzvVar);
                    if (objZzH == coroutine_suspended) {
                    }
                    break;
                case 4:
                    map3 = (Map) zzhzvVar.zzd;
                    list = (List) zzhzvVar.zzc;
                    map2 = (Map) zzhzvVar.zzb;
                    String str5 = (String) zzhzvVar.zza;
                    ResultKt.throwOnFailure(objZzM);
                    str3 = str5;
                    List list72 = (List) objZzM;
                    zzhzvVar.zza = str3;
                    zzhzvVar.zzb = map2;
                    zzhzvVar.zzc = list;
                    zzhzvVar.zzd = map3;
                    zzhzvVar.zze = list72;
                    zzhzvVar.zzh = 5;
                    objZzK = zzK(str3, zzhzvVar);
                    if (objZzK == coroutine_suspended) {
                    }
                    break;
                case 5:
                    list2 = (List) zzhzvVar.zze;
                    map4 = (Map) zzhzvVar.zzd;
                    List list11 = (List) zzhzvVar.zzc;
                    Map map11 = (Map) zzhzvVar.zzb;
                    str3 = (String) zzhzvVar.zza;
                    ResultKt.throwOnFailure(objZzM);
                    list3 = list11;
                    map2 = map11;
                    zzhyjVar = (zzhyj) objZzM;
                    if (zzhyjVar != null) {
                        break;
                    }
                    List list92 = list3;
                    map5 = map4;
                    list4 = list92;
                    list5 = list2;
                    defaultWatchFaceInfo = null;
                    return new zzhym(map2, list4, map5, list5, zzhyjVar == null ? zzhyjVar.zza() : null, zzhyjVar != null ? zzhyjVar.zzb() : null, defaultWatchFaceInfo);
                case 6:
                    zzhyjVar2 = (zzhyj) zzhzvVar.zze;
                    list2 = (List) zzhzvVar.zzd;
                    map6 = (Map) zzhzvVar.zzc;
                    list4 = (List) zzhzvVar.zzb;
                    map7 = (Map) zzhzvVar.zza;
                    ResultKt.throwOnFailure(objZzM);
                    list5 = list2;
                    defaultWatchFaceInfo = (DefaultWatchFaceInfo) objZzM;
                    map2 = map7;
                    map5 = map6;
                    zzhyjVar = zzhyjVar2;
                    return new zzhym(map2, list4, map5, list5, zzhyjVar == null ? zzhyjVar.zza() : null, zzhyjVar != null ? zzhyjVar.zzb() : null, defaultWatchFaceInfo);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Exception e) {
            String str6 = zziar.zza;
            if (Log.isLoggable(str6, 6)) {
                Iterator<String> it = StringsKt.chunked("Exception while fetching watch faces", 4064 - str6.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str6, it.next(), e);
                }
            }
            return zzhyl.zza;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzhyv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzh(Asset asset, Continuation continuation) {
        zzhzw zzhzwVar;
        if (continuation instanceof zzhzw) {
            zzhzwVar = (zzhzw) continuation;
            int i = zzhzwVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhzwVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzhzwVar = new zzhzw(this, continuation);
            }
        }
        Object objZzi = zzhzwVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhzwVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzi);
            String str = zziar.zza;
            if (Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("In getBitmapFromAsset", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            zzbjd zzbjdVar = this.zzb;
            zzhzwVar.zzc = 1;
            objZzi = zzbjdVar.zzi(asset, zzhzwVar);
            if (objZzi == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzi);
        }
        byte[] bArr = (byte[]) objZzi;
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        String str2 = zziar.zza;
        if (Log.isLoggable(str2, 4)) {
            Iterator<String> it2 = StringsKt.chunked("Decoded byte array from asset", 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str2, it2.next());
            }
        }
        return bitmapDecodeByteArray;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzhyv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzi(DataItemAsset dataItemAsset, Continuation continuation) {
        zzhzx zzhzxVar;
        if (continuation instanceof zzhzx) {
            zzhzxVar = (zzhzx) continuation;
            int i = zzhzxVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhzxVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzhzxVar = new zzhzx(this, continuation);
            }
        }
        Object objZzj = zzhzxVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhzxVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzj);
            String str = zziar.zza;
            if (Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("In getBitmapFromDataItemAsset", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            zzbjd zzbjdVar = this.zzb;
            zzhzxVar.zzc = 1;
            objZzj = zzbjdVar.zzj(dataItemAsset, zzhzxVar);
            if (objZzj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzj);
        }
        byte[] bArr = (byte[]) objZzj;
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        String str2 = zziar.zza;
        if (Log.isLoggable(str2, 4)) {
            Iterator<String> it2 = StringsKt.chunked("Decoded byte array from data item asset", 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str2, it2.next());
            }
        }
        return bitmapDecodeByteArray;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhyv
    public final void zzj(String peerId) {
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        String str = zziar.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("Sending message to update watch face data items to peerId=".concat(String.valueOf(peerId)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        zzbla.zzb(this.zzc, peerId, "/update_watch_face_data_items/", null, null, 12, null);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhyv
    public final void zzk(String peerId, ComponentName componentName, String str) {
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        String strZza = zzawf.zzc.zza();
        zzavt zzavtVarZza = zzavu.zza();
        int i = this.zzi;
        this.zzi = i + 1;
        zzavtVarZza.zza(zzjjr.zze(i));
        zzavtVarZza.zzb(zzjml.zze(componentName.flattenToString()));
        Intrinsics.checkNotNullExpressionValue(zzavtVarZza, "setComponentName(...)");
        if (str != null) {
            zzavtVarZza.zzc(zzjml.zze(str));
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zze), null, null, new zzhzi(this, peerId, null), 3, null);
        String str2 = zziar.zza;
        if (Log.isLoggable(str2, 4)) {
            StringBuilder sb = new StringBuilder(componentName.toString().length() + 43 + String.valueOf(str).length());
            sb.append("Sending message to add favorite: ");
            sb.append(componentName);
            sb.append(", flavor: ");
            sb.append(str);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
            while (it.hasNext()) {
                Log.i(str2, it.next());
            }
        }
        zzbla zzblaVar = this.zzc;
        Intrinsics.checkNotNull(strZza);
        byte[] bArrZzah = ((zzavu) zzavtVarZza.zzR()).zzah();
        Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
        zzbla.zzb(zzblaVar, peerId, strZza, bArrZzah, null, 8, null);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhyv
    public final void zzl(String peerId, int i) {
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        String strZza = zzawf.zzd.zza();
        zzawm zzawmVarZza = zzawn.zza();
        int i2 = this.zzi;
        this.zzi = i2 + 1;
        zzawmVarZza.zza(zzjjr.zze(i2));
        zzawmVarZza.zzb(zzjjr.zze(i));
        zzjjo zzjjoVarZzR = zzawmVarZza.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        zzawn zzawnVar = (zzawn) zzjjoVarZzR;
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zze), null, null, new zziao(this, peerId, null), 3, null);
        String str = zziar.zza;
        if (Log.isLoggable(str, 4)) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 36);
            sb.append("Sending message to remove favorite: ");
            sb.append(i);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        zzbla zzblaVar = this.zzc;
        Intrinsics.checkNotNull(strZza);
        byte[] bArrZzah = zzawnVar.zzah();
        Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
        zzbla.zzb(zzblaVar, peerId, strZza, bArrZzah, null, 8, null);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhyv
    public final void zzm(String peerId, List favoritesList) {
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        Intrinsics.checkNotNullParameter(favoritesList, "favoritesList");
        String strZza = zzawf.zze.zza();
        zzavz zzavzVarZza = zzawa.zza();
        int i = this.zzi;
        this.zzi = i + 1;
        zzavzVarZza.zza(zzjjr.zze(i));
        zzavzVarZza.zzb(favoritesList);
        zzjjo zzjjoVarZzR = zzavzVarZza.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        zzawa zzawaVar = (zzawa) zzjjoVarZzR;
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zze), null, null, new zziap(this, peerId, null), 3, null);
        String str = zziar.zza;
        if (Log.isLoggable(str, 4)) {
            new StringBuilder(String.valueOf(favoritesList).length() + 42);
            Objects.toString(favoritesList);
            Iterator<String> it = StringsKt.chunked("Sending message to update favorites list: ".concat(String.valueOf(favoritesList)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        zzbla zzblaVar = this.zzc;
        Intrinsics.checkNotNull(strZza);
        byte[] bArrZzah = zzawaVar.zzah();
        Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
        zzbla.zzb(zzblaVar, peerId, strZza, bArrZzah, null, 8, null);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhyv
    public final SingleValueStream zzn(String peerId, int i) {
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        String strZza = zzawf.zzf.zza();
        zzavw zzavwVarZza = zzavx.zza();
        int i2 = this.zzi;
        this.zzi = i2 + 1;
        zzavwVarZza.zza(zzjjr.zze(i2));
        zzavwVarZza.zzb(zzjjr.zze(i));
        zzjjo zzjjoVarZzR = zzavwVarZza.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        zzavx zzavxVar = (zzavx) zzjjoVarZzR;
        String str = zziar.zza;
        if (Log.isLoggable(str, 4)) {
            StringBuilder sb = new StringBuilder(String.valueOf(peerId).length() + 34 + String.valueOf(i).length());
            sb.append("Setting watch face for peerId=");
            sb.append(peerId);
            sb.append(" to ");
            sb.append(i);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        zzbla zzblaVar = this.zzc;
        Intrinsics.checkNotNull(strZza);
        byte[] bArrZzah = zzavxVar.zzah();
        Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
        return zzbla.zzb(zzblaVar, peerId, strZza, bArrZzah, null, 8, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzhyv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzo(String str, ComponentName componentName, Continuation continuation) {
        zziaf zziafVar;
        List list;
        if (continuation instanceof zziaf) {
            zziafVar = (zziaf) continuation;
            int i = zziafVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zziafVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zziafVar = new zziaf(this, continuation);
            }
        }
        Object obj = zziafVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zziafVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            String str2 = zziar.zza;
            if (Log.isLoggable(str2, 4)) {
                new StringBuilder(String.valueOf(componentName).length() + 50);
                Objects.toString(componentName);
                Iterator<String> it = StringsKt.chunked("Reading watch face flavor info for componentName: ".concat(String.valueOf(componentName)), 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str2, it.next());
                }
            }
            String str3 = zziar.zzb;
            String packageName = componentName.getPackageName();
            String className = componentName.getClassName();
            StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + String.valueOf(packageName).length() + 1 + String.valueOf(className).length() + 1);
            sb.append(str3);
            sb.append(packageName);
            sb.append("/");
            sb.append(className);
            sb.append("/");
            String string = sb.toString();
            ArrayList arrayList = new ArrayList();
            zzbjd zzbjdVar = this.zzb;
            zziafVar.zza = arrayList;
            zziafVar.zzd = 1;
            Object objZzc = zzbjdVar.zzc(str, string, zziafVar);
            if (objZzc != coroutine_suspended) {
                obj = objZzc;
                list = arrayList;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            List list2 = (List) zziafVar.zza;
            ResultKt.throwOnFailure(obj);
            return list2;
        }
        list = (List) zziafVar.zza;
        ResultKt.throwOnFailure(obj);
        zziag zziagVar = new zziag(this, list, null);
        zziafVar.zza = list;
        zziafVar.zzd = 2;
        return ((zzbja) obj).zzd(zziagVar, zziafVar) == coroutine_suspended ? coroutine_suspended : list;
    }
}
