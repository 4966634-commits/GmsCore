package com.google.android.gms.internal.wear_companion;

import android.content.ComponentName;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.util.Log;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.VisibleForTesting;
import androidx.camera.video.AudioStats;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.common.images.RecyclableDrawable;
import com.google.android.libraries.wear.companion.init.configuration.MemoryOptimizationConfiguration;
import com.google.android.libraries.wear.companion.watch.screeninfo.ScreenDimensions;
import com.google.android.libraries.wear.companion.watch.screeninfo.ScreenInfo;
import com.google.android.libraries.wear.companion.watchfaces.DefaultWatchFaceInfo;
import com.google.android.libraries.wear.companion.watchfaces.FavoriteWatchFace;
import com.google.android.libraries.wear.companion.watchfaces.TransferAction;
import com.google.android.libraries.wear.companion.watchfaces.WatchFace;
import com.google.android.libraries.wear.companion.watchfaces.WatchFaceEditingRequest;
import com.google.android.libraries.wear.companion.watchfaces.WatchFaceFlavor;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.google.android.libraries.wear.companion.watchfaces.model.WatchFacesModel;
import com.google.common.base.Optional;
import com.heytap.accessory.constant.FastPairConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
public final class zziic implements WatchFacesModel {
    private static final String zzT;
    private static final long zzU;
    public static final /* synthetic */ int zzd = 0;
    private static final zzifi zze = new zzifi(null);
    private final zzidq zzA;
    private final Map zzB;
    private Integer zzC;
    private ComponentName zzD;
    private List zzE;
    private final Map zzF;
    private final Map zzG;
    private final Map zzH;
    private final Map zzI;
    private final zzbpg zzJ;
    private final zzbpg zzK;
    private final zzbpg zzL;
    private final zzbpg zzM;
    private final zzbpg zzN;
    private final zzbpg zzO;
    private final zzicq zzP;
    private final zzbpe zzQ;
    private final zzidf zzR;
    private final Set zzS;
    private final zzdrl zzV;
    public zzdsw zza;
    public zziiu zzb;
    public zziiv zzc;
    private final String zzf;
    private final Context zzg;
    private final CoroutineDispatcher zzh;
    private final CoroutineDispatcher zzi;
    private final Locale zzj;
    private final zzbib zzk;
    private final zzhyv zzl;
    private final zzhyk zzm;
    private final zzijd zzn;
    private final com.google.android.libraries.wear.companion.watchfaces.database.zza zzo;
    private final MemoryOptimizationConfiguration zzp;
    private final SingleValueStream zzq;
    private final zzbgf zzr;
    private final String[] zzs;
    private final Resources zzt;
    private zziby zzu;
    private final zzidi zzv;
    private List zzw;
    private final CompletableJob zzx;
    private final CoroutineScope zzy;
    private boolean zzz;

    static {
        String strZzb = zzbne.zzb("WatchFacesModel");
        zzbni.zzb(strZzb);
        zzT = strZzb;
        Duration.Companion companion = Duration.INSTANCE;
        zzU = DurationKt.toDuration(30, DurationUnit.SECONDS);
    }

    public zziic(String nodeId, Context context, CoroutineDispatcher mainDispatcher, CoroutineDispatcher backgroundDispatcher, zzdrl featureFlags, Locale locale, zzbib capabilityManager, zzhyv watchFacesCommunicator, zzhyk complicationsCommunicator, zzijd photoSyncManager, com.google.android.libraries.wear.companion.watchfaces.database.zza styleSchemaDao, MemoryOptimizationConfiguration memoryOptimizationConfig, SingleValueStream screenInfo, zzcow editingSessionIoProvider, zzidk complicationStatesParser, zzbgf crossStackLogger) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(capabilityManager, "capabilityManager");
        Intrinsics.checkNotNullParameter(watchFacesCommunicator, "watchFacesCommunicator");
        Intrinsics.checkNotNullParameter(complicationsCommunicator, "complicationsCommunicator");
        Intrinsics.checkNotNullParameter(photoSyncManager, "photoSyncManager");
        Intrinsics.checkNotNullParameter(styleSchemaDao, "styleSchemaDao");
        Intrinsics.checkNotNullParameter(memoryOptimizationConfig, "memoryOptimizationConfig");
        Intrinsics.checkNotNullParameter(screenInfo, "screenInfo");
        Intrinsics.checkNotNullParameter(editingSessionIoProvider, "editingSessionIoProvider");
        Intrinsics.checkNotNullParameter(complicationStatesParser, "complicationStatesParser");
        Intrinsics.checkNotNullParameter(crossStackLogger, "crossStackLogger");
        this.zzf = nodeId;
        this.zzg = context;
        this.zzh = mainDispatcher;
        this.zzi = backgroundDispatcher;
        this.zzV = featureFlags;
        this.zzj = locale;
        this.zzk = capabilityManager;
        this.zzl = watchFacesCommunicator;
        this.zzm = complicationsCommunicator;
        this.zzn = photoSyncManager;
        this.zzo = styleSchemaDao;
        this.zzp = memoryOptimizationConfig;
        this.zzq = screenInfo;
        this.zzr = crossStackLogger;
        zzbnf zzbnfVar = zzbng.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(nodeId).length() + 2);
        sb.append("[");
        sb.append(nodeId);
        sb.append("]");
        this.zzs = zzbnfVar.zza("WatchFacesModel", sb.toString());
        Resources resources = context.getResources();
        this.zzt = resources;
        this.zzu = zzibv.zza;
        zzidi zzidiVar = new zzidi();
        this.zzv = zzidiVar;
        CompletableJob completableJobJob$default = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        this.zzx = completableJobJob$default;
        this.zzy = CoroutineScopeKt.CoroutineScope(mainDispatcher.plus(completableJobJob$default));
        Intrinsics.checkNotNullExpressionValue(resources, "resources");
        zzidq zzidqVar = new zzidq(resources);
        this.zzA = zzidqVar;
        this.zzB = new LinkedHashMap();
        this.zzE = new ArrayList();
        this.zzF = new LinkedHashMap();
        this.zzG = new LinkedHashMap();
        this.zzH = new LinkedHashMap();
        this.zzI = new LinkedHashMap();
        this.zzJ = new zzbpg(CollectionsKt.emptyList());
        this.zzK = new zzbpg(CollectionsKt.emptyList());
        this.zzL = new zzbpg(Optional.absent());
        WatchFacesModel.PhotosStatus.NotStarted notStarted = WatchFacesModel.PhotosStatus.NotStarted.INSTANCE;
        this.zzM = new zzbpg(notStarted);
        this.zzN = new zzbpg(notStarted);
        this.zzO = new zzbpg(null);
        zzicq zzicqVar = new zzicq(nodeId, editingSessionIoProvider, mainDispatcher, backgroundDispatcher, crossStackLogger);
        this.zzP = zzicqVar;
        this.zzQ = new zzbpe(null);
        this.zzR = new zzidf(zzidqVar, complicationStatesParser, zzicqVar, mainDispatcher, backgroundDispatcher, zzidiVar, styleSchemaDao, crossStackLogger);
        this.zzS = new LinkedHashSet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r7v6, types: [kotlin.jvm.functions.Function1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzaA(zzhys zzhysVar, Continuation continuation) {
        zziga zzigaVar;
        zzigc zzigcVar;
        Object objInvoke;
        if (continuation instanceof zziga) {
            zzigaVar = (zziga) continuation;
            int i = zzigaVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzigaVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzigaVar = new zziga(this, continuation);
            }
        }
        Object obj = zzigaVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzigaVar.zzd;
        BitmapDrawable bitmapDrawable = null;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            zzigcVar = new zzigc(this, zzhysVar, null);
            if (!this.zzp.getOptimizeWatchFacePreviews()) {
                zzigaVar.zze = zzhysVar;
                zzigaVar.zza = zzigcVar;
                zzigaVar.zzd = 1;
                objInvoke = zzigcVar.invoke(zzigaVar);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return new WatchFaceFlavor(zzhysVar.zza(), bitmapDrawable, new zzciu(zzigcVar, this.zzh));
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ?? r7 = (Function1) zzigaVar.zza;
        zzhys zzhysVar2 = zzigaVar.zze;
        ResultKt.throwOnFailure(obj);
        zzigcVar = r7;
        zzhysVar = zzhysVar2;
        objInvoke = obj;
        BitmapDrawable bitmapDrawable2 = (BitmapDrawable) objInvoke;
        if (bitmapDrawable2 == null) {
            return null;
        }
        bitmapDrawable = bitmapDrawable2;
        return new WatchFaceFlavor(zzhysVar.zza(), bitmapDrawable, new zzciu(zzigcVar, this.zzh));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x014b, code lost:
    
        if (r1 != r3) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x02a3, code lost:
    
        if (r1 != r3) goto L52;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x049a  */
    /* JADX WARN: Type inference failed for: r13v15, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r34v0, types: [com.google.android.gms.internal.wear_companion.zziic] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x02a3 -> B:52:0x02a5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x032e -> B:63:0x0339). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x0492 -> B:83:0x0493). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzaB(Continuation continuation) {
        zzige zzigeVar;
        char c;
        ComponentName componentName;
        Map map;
        List list;
        Map map2;
        zzhyn zzhynVar;
        Integer num;
        Iterator it;
        Map map3;
        DefaultWatchFaceInfo defaultWatchFaceInfo;
        zzhyn zzhynVar2;
        Map map4;
        Integer num2;
        DefaultWatchFaceInfo defaultWatchFaceInfo2;
        List<zzhys> list2;
        Iterator it2;
        Map map5;
        Collection collection;
        ComponentName componentName2;
        LinkedHashMap linkedHashMap;
        Iterator it3;
        Integer num3;
        DefaultWatchFaceInfo defaultWatchFaceInfo3;
        ComponentName componentName3;
        Map map6;
        Map map7;
        if (continuation instanceof zzige) {
            zzigeVar = (zzige) continuation;
            int i = zzigeVar.zzn;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzigeVar.zzn = i - Integer.MIN_VALUE;
            } else {
                zzigeVar = new zzige(this, continuation);
            }
        }
        Object objZzg = zzigeVar.zzl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzigeVar.zzn;
        if (i2 == 0) {
            c = 0;
            ResultKt.throwOnFailure(objZzg);
            String[] strArr = this.zzs;
            if (Log.isLoggable(strArr[0], 4)) {
                for (String str : StringsKt.chunked("fetchAllWatchFaceData: fetching", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.i(strArr[0], sb.toString());
                }
            }
            zzhyv zzhyvVar = this.zzl;
            String str3 = this.zzf;
            zzigeVar.zzn = 1;
            objZzg = zzhyvVar.zzg(str3, zzigeVar);
        } else if (i2 == 1) {
            c = 0;
            ResultKt.throwOnFailure(objZzg);
        } else if (i2 == 2) {
            c = 0;
            List list3 = (List) zzigeVar.zzj;
            it = (Iterator) zzigeVar.zzi;
            map = (Map) zzigeVar.zzh;
            defaultWatchFaceInfo = (DefaultWatchFaceInfo) zzigeVar.zzg;
            map2 = (Map) zzigeVar.zzf;
            list = (List) zzigeVar.zze;
            map3 = (Map) zzigeVar.zzd;
            componentName = (ComponentName) zzigeVar.zzc;
            num = (Integer) zzigeVar.zzb;
            zzhynVar = (zzhyn) zzigeVar.zza;
            ResultKt.throwOnFailure(objZzg);
            list3.add((WatchFaceFlavor) objZzg);
            if (it.hasNext()) {
                zzhys zzhysVar = (zzhys) it.next();
                ComponentName componentNameZzb = zzhysVar.zzb();
                Object obj = map.get(componentNameZzb);
                if (obj == null) {
                    ArrayList arrayList = new ArrayList();
                    map.put(componentNameZzb, arrayList);
                    obj = arrayList;
                }
                list3 = (List) obj;
                zzigeVar.zza = zzhynVar;
                zzigeVar.zzb = num;
                zzigeVar.zzc = componentName;
                zzigeVar.zzd = map3;
                zzigeVar.zze = list;
                zzigeVar.zzf = map2;
                zzigeVar.zzg = defaultWatchFaceInfo;
                zzigeVar.zzh = map;
                zzigeVar.zzi = it;
                zzigeVar.zzj = list3;
                zzigeVar.zzn = 2;
                objZzg = zzaA(zzhysVar, zzigeVar);
            } else {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
                for (Map.Entry entry : map.entrySet()) {
                    linkedHashMap2.put(entry.getKey(), CollectionsKt.filterNotNull((Iterable) entry.getValue()));
                }
                Map map8 = this.zzB;
                ArrayList arrayList2 = new ArrayList(map3.size());
                zzhynVar2 = zzhynVar;
                map4 = map2;
                num2 = num;
                defaultWatchFaceInfo2 = defaultWatchFaceInfo;
                list2 = list;
                it2 = map3.entrySet().iterator();
                map5 = map8;
                collection = arrayList2;
                componentName2 = componentName;
                linkedHashMap = linkedHashMap2;
                if (it2.hasNext()) {
                }
            }
        } else if (i2 == 3) {
            collection = (Collection) zzigeVar.zzk;
            Map map9 = (Map) zzigeVar.zzj;
            Iterator it4 = (Iterator) zzigeVar.zzi;
            Collection collection2 = (Collection) zzigeVar.zzh;
            ?? r13 = (Map) zzigeVar.zzg;
            DefaultWatchFaceInfo defaultWatchFaceInfo4 = (DefaultWatchFaceInfo) zzigeVar.zzf;
            Map map10 = (Map) zzigeVar.zze;
            c = 0;
            List list4 = (List) zzigeVar.zzd;
            ComponentName componentName4 = (ComponentName) zzigeVar.zzc;
            Integer num4 = (Integer) zzigeVar.zzb;
            zzhyn zzhynVar3 = (zzhyn) zzigeVar.zza;
            ResultKt.throwOnFailure(objZzg);
            Map map11 = map10;
            DefaultWatchFaceInfo defaultWatchFaceInfo5 = defaultWatchFaceInfo4;
            LinkedHashMap linkedHashMap3 = r13;
            Iterator it5 = it4;
            Integer num5 = num4;
            List list5 = list4;
            zzhyn zzhynVar4 = zzhynVar3;
            Map map12 = map9;
            ComponentName componentName5 = componentName4;
            Collection collection3 = collection2;
            zzifg zzifgVar = (zzifg) objZzg;
            List listEmptyList = (List) linkedHashMap3.get(zzifgVar.zzd());
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            zzifg zzifgVarZze = zzifg.zze(zzifgVar, null, null, null, null, null, false, false, null, null, AudioStats.AUDIO_AMPLITUDE_NONE, 0, listEmptyList, 2047, null);
            collection.add(new Pair(zzifgVarZze.zzd(), zzifgVarZze));
            collection = collection3;
            componentName2 = componentName5;
            map5 = map12;
            zzhynVar2 = zzhynVar4;
            list2 = list5;
            num2 = num5;
            it2 = it5;
            linkedHashMap = linkedHashMap3;
            defaultWatchFaceInfo2 = defaultWatchFaceInfo5;
            map4 = map11;
            zzigeVar = zzigeVar;
            if (it2.hasNext()) {
                zzaqh zzaqhVar = (zzaqh) ((Map.Entry) it2.next()).getValue();
                zzigeVar.zza = zzhynVar2;
                zzigeVar.zzb = num2;
                zzigeVar.zzc = componentName2;
                zzigeVar.zzd = list2;
                zzigeVar.zze = map4;
                zzigeVar.zzf = defaultWatchFaceInfo2;
                zzigeVar.zzg = linkedHashMap;
                zzigeVar.zzh = collection;
                zzigeVar.zzi = it2;
                zzigeVar.zzj = map5;
                zzigeVar.zzk = collection;
                zzigeVar.zzn = 3;
                objZzg = zzas(zzaqhVar, zzigeVar);
                if (objZzg != coroutine_suspended) {
                    map11 = map4;
                    defaultWatchFaceInfo5 = defaultWatchFaceInfo2;
                    linkedHashMap3 = linkedHashMap;
                    it5 = it2;
                    num5 = num2;
                    list5 = list2;
                    zzhynVar4 = zzhynVar2;
                    map12 = map5;
                    componentName5 = componentName2;
                    collection3 = collection;
                    zzifg zzifgVar2 = (zzifg) objZzg;
                    List listEmptyList2 = (List) linkedHashMap3.get(zzifgVar2.zzd());
                    if (listEmptyList2 == null) {
                    }
                    zzifg zzifgVarZze2 = zzifg.zze(zzifgVar2, null, null, null, null, null, false, false, null, null, AudioStats.AUDIO_AMPLITUDE_NONE, 0, listEmptyList2, 2047, null);
                    collection.add(new Pair(zzifgVarZze2.zzd(), zzifgVarZze2));
                    collection = collection3;
                    componentName2 = componentName5;
                    map5 = map12;
                    zzhynVar2 = zzhynVar4;
                    list2 = list5;
                    num2 = num5;
                    it2 = it5;
                    linkedHashMap = linkedHashMap3;
                    defaultWatchFaceInfo2 = defaultWatchFaceInfo5;
                    map4 = map11;
                    zzigeVar = zzigeVar;
                    if (it2.hasNext()) {
                        MapsKt.putAll(map5, (List) collection);
                        for (zzhys zzhysVar2 : list2) {
                            zzaC(zzhysVar2.zzb(), zzhysVar2);
                        }
                        this.zzE = CollectionsKt.toMutableList((Collection) ((zzhym) zzhynVar2).zzd());
                        String[] strArr2 = this.zzs;
                        if (Log.isLoggable(strArr2[c], 4)) {
                            int length = (4063 - strArr2[1].length()) - strArr2[c].length();
                            List list6 = this.zzE;
                            new StringBuilder(String.valueOf(list6).length() + 51);
                            Objects.toString(list6);
                            for (String str4 : StringsKt.chunked("fetchAllWatchFaceData: Favorites list order set to ".concat(String.valueOf(list6)), length)) {
                                String str5 = strArr2[1];
                                StringBuilder sb2 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                                sb2.append(str5);
                                sb2.append(" ");
                                sb2.append(str4);
                                Log.i(strArr2[c], sb2.toString());
                            }
                        }
                        Map map13 = this.zzF;
                        map13.putAll(map4);
                        Map map14 = this.zzG;
                        Map map15 = MapsKt.toMap(map13);
                        LinkedHashMap linkedHashMap4 = new LinkedHashMap(MapsKt.mapCapacity(map15.size()));
                        it3 = map15.entrySet().iterator();
                        num3 = num2;
                        defaultWatchFaceInfo3 = defaultWatchFaceInfo2;
                        componentName3 = componentName2;
                        map6 = linkedHashMap4;
                        map7 = map14;
                        if (it3.hasNext()) {
                        }
                    }
                }
                return coroutine_suspended;
            }
        } else {
            if (i2 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object key = zzigeVar.zzh;
            map6 = (Map) zzigeVar.zzg;
            map7 = (Map) zzigeVar.zzf;
            it3 = (Iterator) zzigeVar.zze;
            Map map16 = (Map) zzigeVar.zzd;
            defaultWatchFaceInfo3 = (DefaultWatchFaceInfo) zzigeVar.zzc;
            componentName3 = (ComponentName) zzigeVar.zzb;
            num3 = (Integer) zzigeVar.zza;
            ResultKt.throwOnFailure(objZzg);
            c = 0;
            map6.put(key, (zziff) objZzg);
            map6 = map16;
            if (it3.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it3.next();
                key = entry2.getKey();
                zzhyr zzhyrVar = (zzhyr) entry2.getValue();
                zzigeVar.zza = num3;
                zzigeVar.zzb = componentName3;
                zzigeVar.zzc = defaultWatchFaceInfo3;
                zzigeVar.zzd = map6;
                zzigeVar.zze = it3;
                zzigeVar.zzf = map7;
                zzigeVar.zzg = map6;
                zzigeVar.zzh = key;
                zzigeVar.zzi = null;
                zzigeVar.zzj = null;
                zzigeVar.zzk = null;
                zzigeVar.zzn = 4;
                objZzg = zzav(zzhyrVar, zzigeVar);
                if (objZzg != coroutine_suspended) {
                    map16 = map6;
                    map6.put(key, (zziff) objZzg);
                    map6 = map16;
                    if (it3.hasNext()) {
                        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                        for (Map.Entry entry3 : map6.entrySet()) {
                            if (((zziff) entry3.getValue()) != null) {
                                linkedHashMap5.put(entry3.getKey(), entry3.getValue());
                            }
                        }
                        LinkedHashMap linkedHashMap6 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap5.size()));
                        for (Map.Entry entry4 : linkedHashMap5.entrySet()) {
                            Object key2 = entry4.getKey();
                            Object value = entry4.getValue();
                            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.watchfaces.impl.FavoriteWatchFaceImpl");
                            linkedHashMap6.put(key2, (zziff) value);
                        }
                        map7.putAll(linkedHashMap6);
                        String[] strArr3 = this.zzs;
                        if (Log.isLoggable(strArr3[c], 4)) {
                            int length2 = (4063 - strArr3[1].length()) - strArr3[c].length();
                            Map map17 = this.zzG;
                            new StringBuilder(map17.toString().length() + 54);
                            map17.toString();
                            for (String str6 : StringsKt.chunked("fetchAllWatchFaceData: Favorite watch faces details - ".concat(map17.toString()), length2)) {
                                String str7 = strArr3[1];
                                StringBuilder sb3 = new StringBuilder(String.valueOf(str7).length() + 1 + String.valueOf(str6).length());
                                sb3.append(str7);
                                sb3.append(" ");
                                sb3.append(str6);
                                Log.i(strArr3[c], sb3.toString());
                            }
                        }
                        if (defaultWatchFaceInfo3 != null) {
                            this.zzQ.zzb(defaultWatchFaceInfo3);
                        }
                        Integer num6 = this.zzC;
                        if (num6 != null) {
                            num3 = num6;
                        }
                        this.zzC = num3;
                        ComponentName componentName6 = this.zzD;
                        if (componentName6 != null) {
                            componentName3 = componentName6;
                        }
                        this.zzD = componentName3;
                        return Unit.INSTANCE;
                    }
                }
                return coroutine_suspended;
            }
        }
        zzhyn zzhynVar5 = (zzhyn) objZzg;
        if (!(zzhynVar5 instanceof zzhym)) {
            String[] strArr4 = this.zzs;
            if (Log.isLoggable(strArr4[c], 5)) {
                int length3 = (4063 - strArr4[1].length()) - strArr4[c].length();
                new StringBuilder(String.valueOf(zzhynVar5).length() + 53);
                Objects.toString(zzhynVar5);
                for (String str8 : StringsKt.chunked("fetchAllWatchFaceData: failed to fetch watch faces - ".concat(String.valueOf(zzhynVar5)), length3)) {
                    String str9 = strArr4[1];
                    StringBuilder sb4 = new StringBuilder(String.valueOf(str9).length() + 1 + String.valueOf(str8).length());
                    sb4.append(str9);
                    sb4.append(" ");
                    sb4.append(str8);
                    Log.w(strArr4[c], sb4.toString());
                }
            }
            return Unit.INSTANCE;
        }
        String[] strArr5 = this.zzs;
        if (Log.isLoggable(strArr5[c], 4)) {
            for (String str10 : StringsKt.chunked("fetchAllWatchFaceData: fetched watch faces", (4063 - strArr5[1].length()) - strArr5[c].length())) {
                String str11 = strArr5[1];
                StringBuilder sb5 = new StringBuilder(String.valueOf(str11).length() + 1 + String.valueOf(str10).length());
                sb5.append(str11);
                sb5.append(" ");
                sb5.append(str10);
                Log.i(strArr5[c], sb5.toString());
            }
        }
        zzhym zzhymVar = (zzhym) zzhynVar5;
        Integer numZzf = zzhymVar.zzf();
        ComponentName componentNameZze = zzhymVar.zze();
        Map mapZza = zzhymVar.zza();
        List listZzb = zzhymVar.zzb();
        Map mapZzc = zzhymVar.zzc();
        DefaultWatchFaceInfo defaultWatchFaceInfoZzg = zzhymVar.zzg();
        LinkedHashMap linkedHashMap7 = new LinkedHashMap();
        Iterator it6 = listZzb.iterator();
        componentName = componentNameZze;
        map = linkedHashMap7;
        list = listZzb;
        map2 = mapZzc;
        zzhynVar = zzhynVar5;
        num = numZzf;
        it = it6;
        map3 = mapZza;
        defaultWatchFaceInfo = defaultWatchFaceInfoZzg;
        if (it.hasNext()) {
        }
    }

    private final void zzaC(ComponentName componentName, final zzhys zzhysVar) {
        Map map = this.zzI;
        Set set = (Set) map.get(componentName);
        if (set != null) {
            final Function1 function1 = new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzifk
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Object invoke(Object obj) {
                    zzhys it = (zzhys) obj;
                    int i = zziic.zzd;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new Boolean(Intrinsics.areEqual(it.zza(), zzhysVar.zza()));
                }
            };
            set.removeIf(new Predicate() { // from class: com.google.android.gms.internal.wear_companion.zzifl
                @Override // java.util.function.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    int i = zziic.zzd;
                    return ((Boolean) function1.invoke(obj)).booleanValue();
                }
            });
        }
        Object linkedHashSet = map.get(componentName);
        if (linkedHashSet == null) {
            linkedHashSet = new LinkedHashSet();
            map.put(componentName, linkedHashSet);
        }
        ((Set) linkedHashSet).add(zzhysVar);
    }

    private final Optional zzaD() {
        Object next;
        Integer num = this.zzC;
        ComponentName componentName = this.zzD;
        Iterator it = zzaj().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            int favoriteId = ((zziff) next).getFavoriteId();
            if (num != null && favoriteId == num.intValue()) {
                break;
            }
        }
        if (((zziff) next) == null) {
            String[] strArr = this.zzs;
            if (Log.isLoggable(strArr[0], 6)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                StringBuilder sb = new StringBuilder(String.valueOf(num).length() + 57 + String.valueOf(componentName).length());
                sb.append("f:");
                sb.append(num);
                sb.append(" getActiveWatchFaceFromFavorites: watch face missing - ");
                sb.append(componentName);
                for (String str : StringsKt.chunked(sb.toString(), length)) {
                    String str2 = strArr[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb2.append(str2);
                    sb2.append(" ");
                    sb2.append(str);
                    Log.e(strArr[0], sb2.toString());
                }
            }
        } else {
            String[] strArr2 = this.zzs;
            if (Log.isLoggable(strArr2[0], 4)) {
                int length2 = (4063 - strArr2[1].length()) - strArr2[0].length();
                StringBuilder sb3 = new StringBuilder(String.valueOf(num).length() + 59);
                sb3.append("f:");
                sb3.append(num);
                sb3.append(" getActiveWatchFaceFromFavorites: found active watch face");
                for (String str3 : StringsKt.chunked(sb3.toString(), length2)) {
                    String str4 = strArr2[1];
                    StringBuilder sb4 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb4.append(str4);
                    sb4.append(" ");
                    sb4.append(str3);
                    Log.i(strArr2[0], sb4.toString());
                }
            }
        }
        return zzioz.zza(next);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00e5, code lost:
    
        if (r15 != r1) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0114, code lost:
    
        if (zzat(r14, r0) == r1) goto L49;
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzaE(zzaqh zzaqhVar, Continuation continuation) {
        zzifv zzifvVar;
        ComponentName componentNameZzd;
        ComponentName componentName;
        Iterator it;
        if (continuation instanceof zzifv) {
            zzifvVar = (zzifv) continuation;
            int i = zzifvVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzifvVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzifvVar = new zzifv(this, continuation);
            }
        }
        Object objZzas = zzifvVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzifvVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzas);
            zzifvVar.zzd = 1;
            objZzas = zzas(zzaqhVar, zzifvVar);
            if (objZzas != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            ResultKt.throwOnFailure(objZzas);
        } else if (i2 == 2) {
            componentNameZzd = zzifvVar.zze;
            ResultKt.throwOnFailure(objZzas);
            componentName = componentNameZzd;
            it = ((List) objZzas).iterator();
            while (it.hasNext()) {
            }
            componentNameZzd = componentName;
            zzifvVar.zze = null;
            zzifvVar.zza = null;
            zzifvVar.zzd = 4;
        } else {
            if (i2 != 3) {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objZzas);
                return Unit.INSTANCE;
            }
            it = (Iterator) zzifvVar.zza;
            componentName = zzifvVar.zze;
            ResultKt.throwOnFailure(objZzas);
            while (it.hasNext()) {
                zzhys zzhysVar = (zzhys) it.next();
                zzifvVar.zze = componentName;
                zzifvVar.zza = it;
                zzifvVar.zzd = 3;
                if (zzay(zzhysVar, zzifvVar) == coroutine_suspended) {
                    break;
                }
            }
            componentNameZzd = componentName;
            zzifvVar.zze = null;
            zzifvVar.zza = null;
            zzifvVar.zzd = 4;
        }
        zzifg zzifgVar = (zzifg) objZzas;
        componentNameZzd = zzifgVar.zzd();
        this.zzB.put(componentNameZzd, zzifgVar);
        if (this.zzI.containsKey(componentNameZzd)) {
            zzifvVar.zze = null;
            zzifvVar.zza = null;
            zzifvVar.zzd = 4;
        } else {
            String[] strArr = this.zzs;
            String str = strArr[0];
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                for (String str2 : StringsKt.chunked("addOrUpdateWatchFace: updating flavors for missing component", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str3 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                    sb.append(str3);
                    sb.append(" ");
                    sb.append(str2);
                    Log.d(strArr[0], sb.toString());
                }
            }
            zzhyv zzhyvVar = this.zzl;
            String str4 = this.zzf;
            zzifvVar.zze = componentNameZzd;
            zzifvVar.zzd = 2;
            objZzas = zzhyvVar.zzo(str4, componentNameZzd, zzifvVar);
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzaF(String str) {
        String[] strArr = this.zzs;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str2 : StringsKt.chunked("deleteWatchFace: ".concat(String.valueOf(str)), (4063 - strArr[1].length()) - strArr[0].length())) {
                String str3 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb.append(str3);
                sb.append(" ");
                sb.append(str2);
                Log.d(strArr[0], sb.toString());
            }
        }
        zzifg zzifgVar = (zzifg) this.zzB.remove(zzaG(str));
        if (zzifgVar != null) {
            zzau(zzifgVar.zzd());
        }
    }

    private final ComponentName zzaG(String str) {
        List listTakeLast = CollectionsKt.takeLast(StringsKt.split$default((CharSequence) str, new String[]{"/"}, false, 0, 6, (Object) null), 2);
        return new ComponentName((String) listTakeLast.get(0), (String) listTakeLast.get(1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzaH(Bitmap bitmap, Continuation continuation) {
        zzihg zzihgVar;
        if (continuation instanceof zzihg) {
            zzihgVar = (zzihg) continuation;
            int i = zzihgVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzihgVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzihgVar = new zzihg(this, continuation);
            }
        }
        Object objAwait = zzihgVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzihgVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAwait);
            String[] strArr = this.zzs;
            if (Log.isLoggable(strArr[0], 4)) {
                for (String str : StringsKt.chunked("maybeToCircularBitmap: fetch screenInfo", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.i(strArr[0], sb.toString());
                }
            }
            SingleValueStream singleValueStream = this.zzq;
            zzihgVar.zzd = bitmap;
            zzihgVar.zzc = 1;
            objAwait = singleValueStream.await(zzihgVar);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bitmap = zzihgVar.zzd;
            ResultKt.throwOnFailure(objAwait);
        }
        boolean zIsCircular = ((ScreenInfo) objAwait).isCircular();
        String[] strArr2 = this.zzs;
        if (Log.isLoggable(strArr2[0], 4)) {
            int length = (4063 - strArr2[1].length()) - strArr2[0].length();
            StringBuilder sb2 = new StringBuilder(String.valueOf(zIsCircular).length() + 34);
            sb2.append("maybeToCircularBitmap: isCircular=");
            sb2.append(zIsCircular);
            for (String str3 : StringsKt.chunked(sb2.toString(), length)) {
                String str4 = strArr2[1];
                StringBuilder sb3 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb3.append(str4);
                sb3.append(" ");
                sb3.append(str3);
                Log.i(strArr2[0], sb3.toString());
            }
        }
        return zIsCircular ? zzche.zza.zzf(bitmap) : bitmap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzaI(int i, int i2, Continuation continuation) {
        Pair pair = i2 == 1 ? TuplesKt.to("REQUEST_PICK_SINGLE_PHOTO", new ActivityResultContracts.PickVisualMedia()) : TuplesKt.to("REQUEST_PICK_MULTIPLE_PHOTOS", new ActivityResultContracts.PickMultipleVisualMedia(i2));
        Object objWithContext = BuildersKt.withContext(this.zzi, new zzigq(this, (String) pair.component1(), (ActivityResultContract) pair.component2(), i2, i, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzaJ(String str, ActivityResultContract activityResultContract, int i, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        zzdsw zzdswVar = this.zza;
        if (zzdswVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("invisibleActivityProvider");
            zzdswVar = null;
        }
        zzdswVar.zza(new zzigs(str, activityResultContract, i, this, cancellableContinuationImpl));
        cancellableContinuationImpl.invokeOnCancellation(zzigt.zza);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List zzaK(Object obj) {
        if (obj instanceof Uri) {
            return CollectionsKt.listOf(obj);
        }
        if (!(obj instanceof List)) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Iterable) obj) {
            if (obj2 instanceof Uri) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:43:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzaL(int i, List list, Continuation continuation) {
        zzihu zzihuVar;
        char c;
        List listEmptyList;
        zziiu zziiuVarZza;
        List list2;
        int i2;
        zzhyr zzhyrVar;
        Object failure;
        zziff zziffVar;
        int i3 = i;
        if (continuation instanceof zzihu) {
            zzihuVar = (zzihu) continuation;
            int i4 = zzihuVar.zzf;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                zzihuVar.zzf = i4 - Integer.MIN_VALUE;
            } else {
                zzihuVar = new zzihu(this, continuation);
            }
        }
        Object objAwait = zzihuVar.zzd;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = zzihuVar.zzf;
        Integer numZza = null;
        if (i5 == 0) {
            ResultKt.throwOnFailure(objAwait);
            if (list.isEmpty()) {
                c = 0;
                String[] strArr = this.zzs;
                if (Log.isLoggable(strArr[0], 6)) {
                    for (String str : StringsKt.chunked(zzifi.zza((byte) 33, i3, "f:", " PhotoPicker: no media selected"), (4063 - strArr[1].length()) - strArr[0].length())) {
                        String str2 = strArr[1];
                        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                        sb.append(str2);
                        sb.append(" ");
                        sb.append(str);
                        Log.e(strArr[0], sb.toString());
                    }
                }
                listEmptyList = CollectionsKt.emptyList();
                zzhyrVar = (zzhyr) this.zzF.get(Integer.valueOf(i3));
                if (zzhyrVar != null) {
                    LiveWatchFaceEditor liveEditor = zziffVar.getLiveEditor();
                    Intrinsics.checkNotNull(liveEditor, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.watchfaces.editor.impl.LiveWatchFaceEditorImpl");
                    numZza = ((zzieq) liveEditor).zza();
                }
                if (numZza == null) {
                }
                this.zzM.zzb(failure);
                return Unit.INSTANCE;
            }
            String[] strArr2 = this.zzs;
            if (Log.isLoggable(strArr2[0], 4)) {
                int length = (4063 - strArr2[1].length()) - strArr2[0].length();
                int size = list.size();
                c = 0;
                StringBuilder sb2 = new StringBuilder(String.valueOf(i3).length() + 25 + String.valueOf(size).length());
                sb2.append("f:");
                sb2.append(i3);
                sb2.append(" PhotoPicker: selected ");
                sb2.append(size);
                for (String str3 : StringsKt.chunked(sb2.toString(), length)) {
                    String str4 = strArr2[1];
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb3.append(str4);
                    sb3.append(" ");
                    sb3.append(str3);
                    Log.i(strArr2[0], sb3.toString());
                }
            } else {
                c = 0;
            }
            zziiuVarZza = zza();
            SingleValueStream singleValueStream = this.zzq;
            zzihuVar.zzg = (zziif) zziiuVarZza;
            zzihuVar.zzc = list;
            zzihuVar.zza = i3;
            zzihuVar.zzb = i3;
            zzihuVar.zzf = 1;
            objAwait = singleValueStream.await(zzihuVar);
            if (objAwait != coroutine_suspended) {
                list2 = list;
                i2 = i3;
            }
            return coroutine_suspended;
        }
        if (i5 != 1) {
            if (i5 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i3 = zzihuVar.zza;
            ResultKt.throwOnFailure(objAwait);
            c = 0;
            listEmptyList = (List) objAwait;
            zzhyrVar = (zzhyr) this.zzF.get(Integer.valueOf(i3));
            if (zzhyrVar != null && (zziffVar = (zziff) this.zzG.get(Integer.valueOf(zzhyrVar.zza()))) != null) {
                LiveWatchFaceEditor liveEditor2 = zziffVar.getLiveEditor();
                Intrinsics.checkNotNull(liveEditor2, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.watchfaces.editor.impl.LiveWatchFaceEditorImpl");
                numZza = ((zzieq) liveEditor2).zza();
            }
            if (numZza == null) {
                String[] strArr3 = this.zzs;
                if (Log.isLoggable(strArr3[c], 5)) {
                    for (String str5 : StringsKt.chunked(zzifi.zza((byte) 58, i3, "f:", " PhotoPicker: failed to retrieve remaining photo storage"), (4063 - strArr3[1].length()) - strArr3[c].length())) {
                        String str6 = strArr3[1];
                        StringBuilder sb4 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                        sb4.append(str6);
                        sb4.append(" ");
                        sb4.append(str5);
                        Log.w(strArr3[c], sb4.toString());
                    }
                }
                failure = new WatchFacesModel.PhotosStatus.PhotosResult(listEmptyList);
            } else if (zza().zzb() <= numZza.intValue()) {
                failure = new WatchFacesModel.PhotosStatus.PhotosResult(listEmptyList);
            } else {
                String[] strArr4 = this.zzs;
                if (Log.isLoggable(strArr4[c], zzbne.zza() ? 3 : 4)) {
                    for (String str7 : StringsKt.chunked(zzifi.zza((byte) 44, i3, "f:", " PhotoPicker: Failure - OVER_STORAGE_LIMIT"), (4063 - strArr4[1].length()) - strArr4[c].length())) {
                        String str8 = strArr4[1];
                        StringBuilder sb5 = new StringBuilder(String.valueOf(str8).length() + 1 + String.valueOf(str7).length());
                        sb5.append(str8);
                        sb5.append(" ");
                        sb5.append(str7);
                        Log.d(strArr4[c], sb5.toString());
                    }
                }
                failure = new WatchFacesModel.PhotosStatus.Failure(WatchFacesModel.PhotoFailureReason.OVER_STORAGE_LIMIT);
            }
            this.zzM.zzb(failure);
            return Unit.INSTANCE;
        }
        i3 = zzihuVar.zzb;
        i2 = zzihuVar.zza;
        list2 = (List) zzihuVar.zzc;
        zziiuVarZza = zzihuVar.zzg;
        ResultKt.throwOnFailure(objAwait);
        c = 0;
        ScreenDimensions screenDimensions = ((ScreenInfo) objAwait).getScreenDimensions();
        zzihuVar.zzg = null;
        zzihuVar.zzc = null;
        zzihuVar.zza = i2;
        zzihuVar.zzf = 2;
        objAwait = zziiuVarZza.zza(i3, list2, screenDimensions, zzihuVar);
        if (objAwait != coroutine_suspended) {
            i3 = i2;
            listEmptyList = (List) objAwait;
            zzhyrVar = (zzhyr) this.zzF.get(Integer.valueOf(i3));
            if (zzhyrVar != null) {
            }
            if (numZza == null) {
            }
            this.zzM.zzb(failure);
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzaM(int i, Continuation continuation) {
        zzihx zzihxVar;
        ?? r19;
        List listZzaO;
        Collection collectionValues;
        int i2 = i;
        if (continuation instanceof zzihx) {
            zzihxVar = (zzihx) continuation;
            int i3 = zzihxVar.zzd;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                zzihxVar.zzd = i3 - Integer.MIN_VALUE;
            } else {
                zzihxVar = new zzihx(this, continuation);
            }
        }
        Object objZzb = zzihxVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = zzihxVar.zzd;
        boolean z = false;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objZzb);
            Map map = (Map) this.zzH.get(Boxing.boxInt(i2));
            List list = null;
            if (map != null && (collectionValues = map.values()) != null) {
                list = CollectionsKt.toList(collectionValues);
            }
            List list2 = list;
            if (list2 != null && !list2.isEmpty()) {
                listZzaO = zzaO(list);
                String[] strArr = this.zzs;
                String str = strArr[0];
                if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                    int length = (4063 - strArr[1].length()) - strArr[0].length();
                    List list3 = listZzaO;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                    Iterator it = list3.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((WatchFacesModel.PhotoInfo) it.next()).getPhotoId());
                    }
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 18 + arrayList.toString().length());
                    sb.append("f:");
                    sb.append(i2);
                    sb.append(" Cached photos: ");
                    sb.append(arrayList);
                    for (String str2 : StringsKt.chunked(sb.toString(), length)) {
                        String str3 = strArr[1];
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                        sb2.append(str3);
                        sb2.append(" ");
                        sb2.append(str2);
                        Log.d(strArr[0], sb2.toString());
                    }
                }
                this.zzN.zzb(new WatchFacesModel.PhotosStatus.PhotosResult(listZzaO));
                return Unit.INSTANCE;
            }
            String[] strArr2 = this.zzs;
            if (Log.isLoggable(strArr2[0], 4)) {
                for (String str4 : StringsKt.chunked(zzifi.zza((byte) 30, i2, "f:", " Loading photos from storage"), (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str5 = strArr2[1];
                    boolean z2 = z;
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                    sb3.append(str5);
                    sb3.append(" ");
                    sb3.append(str4);
                    Log.i(strArr2[z2 ? 1 : 0], sb3.toString());
                    z = z2 ? 1 : 0;
                }
            }
            r19 = z;
            zziiv zziivVarZzb = zzb();
            String str6 = this.zzf;
            zzihxVar.zza = i2;
            zzihxVar.zzd = 1;
            objZzb = zziivVarZzb.zzb(str6, i2, zzihxVar);
            if (objZzb == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = zzihxVar.zza;
            ResultKt.throwOnFailure(objZzb);
            r19 = 0;
        }
        String[] strArr3 = this.zzs;
        listZzaO = (List) objZzb;
        String str7 = strArr3[r19];
        if (zzbne.zza() ? Log.isLoggable(str7, 3) : Log.isLoggable(str7, 4)) {
            int length2 = (4063 - strArr3[1].length()) - strArr3[r19].length();
            List list4 = listZzaO;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
            Iterator it2 = list4.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((WatchFacesModel.PhotoInfo) it2.next()).getPhotoId());
            }
            StringBuilder sb4 = new StringBuilder(String.valueOf(i2).length() + 18 + arrayList2.toString().length());
            sb4.append("f:");
            sb4.append(i2);
            sb4.append(" Loaded photos: ");
            sb4.append(arrayList2);
            for (String str8 : StringsKt.chunked(sb4.toString(), length2)) {
                String str9 = strArr3[1];
                StringBuilder sb5 = new StringBuilder(String.valueOf(str9).length() + 1 + String.valueOf(str8).length());
                sb5.append(str9);
                sb5.append(" ");
                sb5.append(str8);
                Log.d(strArr3[r19], sb5.toString());
            }
        }
        this.zzN.zzb(new WatchFacesModel.PhotosStatus.PhotosResult(listZzaO));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0250 A[LOOP:1: B:69:0x024a->B:71:0x0250, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02a3  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x01d8 -> B:53:0x01db). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x0232 -> B:66:0x0233). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzaN(int i, List list, Continuation continuation) {
        zzihy zzihyVar;
        char c;
        Map map;
        List list2;
        Iterator it;
        Map map2;
        List list3;
        Iterator it2;
        Map map3;
        Iterator it3;
        String str;
        int i2 = i;
        if (continuation instanceof zzihy) {
            zzihyVar = (zzihy) continuation;
            int i3 = zzihyVar.zzh;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                zzihyVar.zzh = i3 - Integer.MIN_VALUE;
            } else {
                zzihyVar = new zzihy(this, continuation);
            }
        }
        Object objZzb = zzihyVar.zzf;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = zzihyVar.zzh;
        if (i4 == 0) {
            c = 0;
            ResultKt.throwOnFailure(objZzb);
            if (list.isEmpty()) {
                Map map4 = this.zzH;
                Integer numBoxInt = Boxing.boxInt(i2);
                final zzifm zzifmVar = zzifm.zza;
                ((Map) map4.computeIfAbsent(numBoxInt, new Function() { // from class: com.google.android.gms.internal.wear_companion.zzifn
                    @Override // java.util.function.Function
                    public final /* synthetic */ Object apply(Object obj) {
                        Function1 function1 = zzifmVar;
                        return zziic.zzaU((Integer) obj);
                    }
                })).clear();
                String[] strArr = this.zzs;
                String str2 = strArr[0];
                if (zzbne.zza() ? Log.isLoggable(str2, 3) : Log.isLoggable(str2, 4)) {
                    for (String str3 : StringsKt.chunked(zzifi.zza((byte) 26, i2, "f:", " update working area: []"), (4063 - strArr[1].length()) - strArr[0].length())) {
                        String str4 = strArr[1];
                        StringBuilder sb = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                        sb.append(str4);
                        sb.append(" ");
                        sb.append(str3);
                        Log.d(strArr[0], sb.toString());
                    }
                }
                return Unit.INSTANCE;
            }
            map = (Map) this.zzH.get(Boxing.boxInt(i2));
            if (map != null) {
                list2 = list;
                list3 = list2;
                it2 = list2.iterator();
                map3 = map;
                while (it2.hasNext()) {
                }
                List list4 = list3;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                it3 = list4.iterator();
                while (it3.hasNext()) {
                }
                Set setKeySet = map3.keySet();
                ArrayList arrayList2 = new ArrayList();
                while (r3.hasNext()) {
                }
                CollectionsKt.removeAll((Collection) map3.keySet(), (Iterable) arrayList2);
                String[] strArr2 = this.zzs;
                str = strArr2[c];
                if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                }
                return Unit.INSTANCE;
            }
            String[] strArr3 = this.zzs;
            String str5 = strArr3[0];
            if (zzbne.zza() ? Log.isLoggable(str5, 3) : Log.isLoggable(str5, 4)) {
                for (String str6 : StringsKt.chunked(zzifi.zza((byte) 44, i2, "f:", " update working area: loading from storage"), (4063 - strArr3[1].length()) - strArr3[0].length())) {
                    String str7 = strArr3[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str7).length() + 1 + String.valueOf(str6).length());
                    sb2.append(str7);
                    sb2.append(" ");
                    sb2.append(str6);
                    Log.d(strArr3[0], sb2.toString());
                }
            }
            zziiv zziivVarZzb = zzb();
            String str8 = this.zzf;
            zzihyVar.zzb = list;
            zzihyVar.zza = i2;
            zzihyVar.zzh = 1;
            objZzb = zziivVarZzb.zzb(str8, i2, zzihyVar);
            if (objZzb != coroutine_suspended) {
                list2 = list;
            }
            return coroutine_suspended;
        }
        if (i4 == 1) {
            c = 0;
            i2 = zzihyVar.zza;
            list2 = (List) zzihyVar.zzb;
            ResultKt.throwOnFailure(objZzb);
        } else {
            if (i4 != 2) {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i2 = zzihyVar.zza;
                String photoId = zzihyVar.zzi;
                map3 = (Map) zzihyVar.zze;
                it2 = (Iterator) zzihyVar.zzd;
                Map map5 = (Map) zzihyVar.zzc;
                list3 = (List) zzihyVar.zzb;
                ResultKt.throwOnFailure(objZzb);
                c = 0;
                map3.putIfAbsent(photoId, objZzb);
                map3 = map5;
                while (it2.hasNext()) {
                    WatchFacesModel.PhotoInfo photoInfo = (WatchFacesModel.PhotoInfo) it2.next();
                    if (!map3.containsKey(photoInfo.getPhotoId())) {
                        photoId = photoInfo.getPhotoId();
                        zzihyVar.zzb = list3;
                        zzihyVar.zzc = map3;
                        zzihyVar.zzd = it2;
                        zzihyVar.zze = map3;
                        zzihyVar.zzi = photoId;
                        zzihyVar.zza = i2;
                        zzihyVar.zzh = 3;
                        objZzb = zzaQ(photoInfo, zzihyVar);
                        if (objZzb != coroutine_suspended) {
                            map5 = map3;
                            map3.putIfAbsent(photoId, objZzb);
                            map3 = map5;
                            while (it2.hasNext()) {
                            }
                        }
                        return coroutine_suspended;
                    }
                }
                List list42 = list3;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list42, 10));
                it3 = list42.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(((WatchFacesModel.PhotoInfo) it3.next()).getPhotoId());
                }
                Set setKeySet2 = map3.keySet();
                ArrayList arrayList22 = new ArrayList();
                for (Object obj : setKeySet2) {
                    if (!arrayList3.contains((String) obj)) {
                        arrayList22.add(obj);
                    }
                }
                CollectionsKt.removeAll((Collection) map3.keySet(), (Iterable) arrayList22);
                String[] strArr22 = this.zzs;
                str = strArr22[c];
                if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                    int length = (4063 - strArr22[1].length()) - strArr22[c].length();
                    StringBuilder sb3 = new StringBuilder(String.valueOf(i2).length() + 24 + arrayList3.toString().length());
                    sb3.append("f:");
                    sb3.append(i2);
                    sb3.append(" update working area: ");
                    sb3.append(arrayList3);
                    for (String str9 : StringsKt.chunked(sb3.toString(), length)) {
                        String str10 = strArr22[1];
                        StringBuilder sb4 = new StringBuilder(String.valueOf(str10).length() + 1 + String.valueOf(str9).length());
                        sb4.append(str10);
                        sb4.append(" ");
                        sb4.append(str9);
                        Log.d(strArr22[c], sb4.toString());
                    }
                }
                return Unit.INSTANCE;
            }
            i2 = zzihyVar.zza;
            String str11 = zzihyVar.zzi;
            map2 = (Map) zzihyVar.zze;
            it = (Iterator) zzihyVar.zzd;
            Map map6 = (Map) zzihyVar.zzc;
            c = 0;
            List list5 = (List) zzihyVar.zzb;
            ResultKt.throwOnFailure(objZzb);
            Pair pair = TuplesKt.to(str11, objZzb);
            map2.put(pair.getFirst(), pair.getSecond());
            list2 = list5;
            map2 = map6;
            if (it.hasNext()) {
                WatchFacesModel.PhotoInfo photoInfo2 = (WatchFacesModel.PhotoInfo) it.next();
                String photoId2 = photoInfo2.getPhotoId();
                zzihyVar.zzb = list2;
                zzihyVar.zzc = map2;
                zzihyVar.zzd = it;
                zzihyVar.zze = map2;
                zzihyVar.zzi = photoId2;
                zzihyVar.zza = i2;
                zzihyVar.zzh = 2;
                objZzb = zzaQ(photoInfo2, zzihyVar);
                if (objZzb != coroutine_suspended) {
                    list5 = list2;
                    str11 = photoId2;
                    map6 = map2;
                    Pair pair2 = TuplesKt.to(str11, objZzb);
                    map2.put(pair2.getFirst(), pair2.getSecond());
                    list2 = list5;
                    map2 = map6;
                    if (it.hasNext()) {
                        map = (Map) this.zzH.putIfAbsent(Boxing.boxInt(i2), map2);
                        if (map == null) {
                            map = map2;
                        }
                        list3 = list2;
                        it2 = list2.iterator();
                        map3 = map;
                        while (it2.hasNext()) {
                        }
                        List list422 = list3;
                        ArrayList arrayList32 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list422, 10));
                        it3 = list422.iterator();
                        while (it3.hasNext()) {
                        }
                        Set setKeySet22 = map3.keySet();
                        ArrayList arrayList222 = new ArrayList();
                        while (r3.hasNext()) {
                        }
                        CollectionsKt.removeAll((Collection) map3.keySet(), (Iterable) arrayList222);
                        String[] strArr222 = this.zzs;
                        str = strArr222[c];
                        if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                        }
                        return Unit.INSTANCE;
                    }
                }
                return coroutine_suspended;
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        it = ((Iterable) objZzb).iterator();
        map2 = linkedHashMap;
        if (it.hasNext()) {
        }
    }

    private final List zzaO(List list) {
        List<zzhyu> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (zzhyu zzhyuVar : list2) {
            arrayList.add(new WatchFacesModel.PhotoInfo(zzhyuVar.zza(), zza().zzc(zzhyuVar.zzb().zza())));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x006d -> B:20:0x006e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzaP(List list, Continuation continuation) {
        zzihw zzihwVar;
        Iterator it;
        Collection collection;
        if (continuation instanceof zzihw) {
            zzihwVar = (zzihw) continuation;
            int i = zzihwVar.zzf;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzihwVar.zzf = i - Integer.MIN_VALUE;
            } else {
                zzihwVar = new zzihw(this, continuation);
            }
        }
        Object objZzaQ = zzihwVar.zzd;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzihwVar.zzf;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzaQ);
            List list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            it = list2.iterator();
            collection = arrayList;
            if (it.hasNext()) {
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            collection = (Collection) zzihwVar.zzc;
            it = (Iterator) zzihwVar.zzb;
            Collection collection2 = (Collection) zzihwVar.zza;
            ResultKt.throwOnFailure(objZzaQ);
            collection.add((zzhyu) objZzaQ);
            collection = collection2;
            if (it.hasNext()) {
                WatchFacesModel.PhotoInfo photoInfo = (WatchFacesModel.PhotoInfo) it.next();
                zzihwVar.zza = collection;
                zzihwVar.zzb = it;
                zzihwVar.zzc = collection;
                zzihwVar.zzf = 1;
                objZzaQ = zzaQ(photoInfo, zzihwVar);
                if (objZzaQ == coroutine_suspended) {
                    return coroutine_suspended;
                }
                collection2 = collection;
                collection.add((zzhyu) objZzaQ);
                collection = collection2;
                if (it.hasNext()) {
                    return (List) collection;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzaQ(WatchFacesModel.PhotoInfo photoInfo, Continuation continuation) {
        zzihv zzihvVar;
        String str;
        if (continuation instanceof zzihv) {
            zzihvVar = (zzihv) continuation;
            int i = zzihvVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzihvVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzihvVar = new zzihv(this, continuation);
            }
        }
        Object obj = zzihvVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzihvVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            String photoId = photoInfo.getPhotoId();
            zzche zzcheVar = zzche.zza;
            RecyclableDrawable photo = photoInfo.getPhoto();
            zzihvVar.zzd = photoId;
            zzihvVar.zzc = 1;
            Object objZzk = zzcheVar.zzk(photo, 80, zzihvVar);
            if (objZzk == coroutine_suspended) {
                return coroutine_suspended;
            }
            str = photoId;
            obj = objZzk;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = zzihvVar.zzd;
            ResultKt.throwOnFailure(obj);
        }
        return new zzhyu(str, zzbpv.zza((byte[]) obj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean zzaR(WatchFaceEditingRequest watchFaceEditingRequest) {
        String[] strArr = this.zzs;
        int favoriteId = watchFaceEditingRequest.getFavoriteId();
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked(zzifi.zza(FastPairConstants.MESSAGE_TYPE_NETWORK_CONNECT_PROVIDER, favoriteId, "f:", " onWatchFaceEditingRequestReceived"), (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        if (((zziff) this.zzG.get(Integer.valueOf(favoriteId))) != null) {
            if (watchFaceEditingRequest.getSessionTransferAction() != TransferAction.UNKNOWN) {
                this.zzO.zzb(watchFaceEditingRequest);
                return true;
            }
            if (Log.isLoggable(strArr[0], 6)) {
                for (String str3 : StringsKt.chunked(zzifi.zza((byte) 72, favoriteId, "f:", " onWatchFaceEditingRequestReceived: aborting - unknown transfer action"), (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str4 = strArr[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb2.append(str4);
                    sb2.append(" ");
                    sb2.append(str3);
                    Log.e(strArr[0], sb2.toString());
                }
            }
        } else if (Log.isLoggable(strArr[0], 6)) {
            for (String str5 : StringsKt.chunked(zzifi.zza((byte) 80, favoriteId, "f:", " onWatchFaceEditingRequestReceived: aborting - cannot find favorite watch face"), (4063 - strArr[1].length()) - strArr[0].length())) {
                String str6 = strArr[1];
                StringBuilder sb3 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                sb3.append(str6);
                sb3.append(" ");
                sb3.append(str5);
                Log.e(strArr[0], sb3.toString());
            }
        }
        return false;
    }

    private final int zzaS(LiveWatchFaceEditor.PhotoSupportType photoSupportType) {
        int i = zzifr.zza[photoSupportType.ordinal()];
        if (i != 1) {
            return i != 2 ? 0 : 30;
        }
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0088, code lost:
    
        if (r11 != r0) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzaT(String str, Continuation continuation) {
        zzigg zziggVar;
        if (continuation instanceof zzigg) {
            zziggVar = (zzigg) continuation;
            int i = zziggVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zziggVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zziggVar = new zzigg(this, continuation);
            }
        }
        zzigg zziggVar2 = zziggVar;
        Object objZzc = zziggVar2.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zziggVar2.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzc);
            zzbib zzbibVar = this.zzk;
            String strZza = zzaqu.zzc.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getCapability(...)");
            zziggVar2.zzd = str;
            zziggVar2.zzc = 1;
            objZzc = zzbibVar.zzc(strZza, false, zziggVar2);
            if (objZzc != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = zziggVar2.zzd;
            ResultKt.throwOnFailure(objZzc);
            if (((Set) objZzc).contains(str)) {
                Set set = this.zzS;
                String strZza2 = zzavg.zzc.zza();
                Intrinsics.checkNotNullExpressionValue(strZza2, "getCapability(...)");
                set.add(strZza2);
            }
            return Unit.INSTANCE;
        }
        str = zziggVar2.zzd;
        ResultKt.throwOnFailure(objZzc);
        if (((Set) objZzc).contains(str)) {
            Set set2 = this.zzS;
            String strZza3 = zzaqu.zzc.zza();
            Intrinsics.checkNotNullExpressionValue(strZza3, "getCapability(...)");
            set2.add(strZza3);
        }
        zzbib zzbibVar2 = this.zzk;
        String strZza4 = zzavg.zzc.zza();
        Intrinsics.checkNotNullExpressionValue(strZza4, "getCapability(...)");
        zziggVar2.zzd = str;
        zziggVar2.zzc = 2;
        objZzc = zzbibVar2.zzc(strZza4, false, zziggVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map zzaU(Integer it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new LinkedHashMap();
    }

    private final List zzaj() {
        List list = this.zzE;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zziff zziffVar = (zziff) this.zzG.get(Integer.valueOf(((Number) it.next()).intValue()));
            if (zziffVar != null) {
                arrayList.add(zziffVar);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzak(String str, zzaqh zzaqhVar) {
        String[] strArr = this.zzs;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str2 : StringsKt.chunked("Got watch face added/changed with path: ".concat(String.valueOf(str)), (4063 - strArr[1].length()) - strArr[0].length())) {
                String str3 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb.append(str3);
                sb.append(" ");
                sb.append(str2);
                Log.i(strArr[0], sb.toString());
            }
        }
        BuildersKt__Builders_commonKt.launch$default(this.zzy, null, null, new zzihj(this, zzaqhVar, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzal(String str) {
        String[] strArr = this.zzs;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str2 : StringsKt.chunked("Got watch face deleted with path: ".concat(String.valueOf(str)), (4063 - strArr[1].length()) - strArr[0].length())) {
                String str3 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb.append(str3);
                sb.append(" ");
                sb.append(str2);
                Log.i(strArr[0], sb.toString());
            }
        }
        BuildersKt__Builders_commonKt.launch$default(this.zzy, null, null, new zzihk(this, str, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzam() {
        zzbpg zzbpgVar = this.zzL;
        Optional optionalZzaD = zzaD();
        if (Intrinsics.areEqual(optionalZzaD, zzbpgVar.zza())) {
            return;
        }
        zzbpgVar.zzb(optionalZzaD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzan(List list) {
        this.zzE = CollectionsKt.toMutableList((Collection) list);
        String[] strArr = this.zzs;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            List list2 = this.zzE;
            new StringBuilder(String.valueOf(list2).length() + 33);
            Objects.toString(list2);
            for (String str : StringsKt.chunked("Favorites list order changed to: ".concat(String.valueOf(list2)), length)) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        zzar();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzao(zzhyr zzhyrVar) {
        String[] strArr = this.zzs;
        int iZza = zzhyrVar.zza();
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            StringBuilder sb = new StringBuilder(String.valueOf(iZza).length() + 62 + String.valueOf(zzhyrVar).length());
            sb.append("f:");
            sb.append(iZza);
            sb.append(" onFavoritesInfoAddedOrUpdated: Got favorites info changed: ");
            sb.append(zzhyrVar);
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.i(strArr[0], sb2.toString());
            }
        }
        this.zzF.put(Integer.valueOf(zzhyrVar.zza()), zzhyrVar);
        BuildersKt__Builders_commonKt.launch$default(this.zzy, null, null, new zzihi(this, zzhyrVar, iZza, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzap(zzhyj zzhyjVar) {
        String[] strArr = this.zzs;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            Integer num = this.zzC;
            Integer numZzb = zzhyjVar.zzb();
            ComponentName componentNameZza = zzhyjVar.zza();
            int length2 = String.valueOf(num).length();
            StringBuilder sb = new StringBuilder(length2 + 65 + String.valueOf(numZzb).length() + 3 + String.valueOf(componentNameZza).length());
            sb.append("onActiveWatchFaceChanged: Got active watch face changed: f:");
            sb.append(num);
            sb.append(" -> f:");
            sb.append(numZzb);
            sb.append(" - ");
            sb.append(componentNameZza);
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.i(strArr[0], sb2.toString());
            }
        }
        this.zzC = zzhyjVar.zzb();
        this.zzD = zzhyjVar.zza();
        zzaq();
        zzar();
        zzam();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzaq() {
        Map map = this.zzB;
        List listSortedWith = CollectionsKt.sortedWith(CollectionsKt.sortedWith(map.values(), new zzihz(this)), new zziia(map.size()));
        String[] strArr = this.zzs;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            new StringBuilder(String.valueOf(listSortedWith).length() + 34);
            Objects.toString(listSortedWith);
            for (String str : StringsKt.chunked("Updating watch faces stream with: ".concat(String.valueOf(listSortedWith)), length)) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        this.zzJ.zzb(listSortedWith);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzar() {
        String[] strArr = this.zzs;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            int size = zzaj().size();
            List listZzaj = zzaj();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listZzaj, 10));
            Iterator it = listZzaj.iterator();
            while (it.hasNext()) {
                arrayList.add(((zziff) it.next()).getDisplayName());
            }
            StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 35 + arrayList.toString().length());
            sb.append("Updating favorites stream: size=");
            sb.append(size);
            sb.append(" - ");
            sb.append(arrayList);
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.i(strArr[0], sb2.toString());
            }
        }
        this.zzK.zzb(zzaj());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r1v13, types: [kotlin.jvm.functions.Function1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzas(zzaqh zzaqhVar, Continuation continuation) {
        zzigm zzigmVar;
        zzigp zzigpVar;
        Object objInvoke;
        zzife zzifeVar;
        BitmapDrawable bitmapDrawable;
        zzife zzifeVar2;
        String[] strArr;
        zzaqh zzaqhVar2 = zzaqhVar;
        if (continuation instanceof zzigm) {
            zzigmVar = (zzigm) continuation;
            int i = zzigmVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzigmVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzigmVar = new zzigm(this, continuation);
            }
        }
        Object obj = zzigmVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzigmVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            zzife zzifeVar3 = new zzife(this.zzf, this.zzg, new ComponentName(zzaqhVar2.zzc(), zzaqhVar2.zzd()), zzaqhVar2.zze() ? zzaqhVar2.zzf() : null);
            zzigpVar = new zzigp(this, zzaqhVar2, null);
            if (this.zzp.getOptimizeWatchFacePreviews()) {
                bitmapDrawable = null;
                zzifeVar2 = zzifeVar3;
                String strZzb = zzaqhVar2.zzb();
                Intrinsics.checkNotNullExpressionValue(strZzb, "getDisplayName(...)");
                String strZzc = zzaqhVar2.zzc();
                Intrinsics.checkNotNullExpressionValue(strZzc, "getPackageName(...)");
                String strZzd = zzaqhVar2.zzd();
                Intrinsics.checkNotNullExpressionValue(strZzd, "getClassName(...)");
                zzchg zzchgVarZza = bitmapDrawable != null ? zzchg.zza.zza(bitmapDrawable) : null;
                zzciu zzciuVar = new zzciu(zzigpVar, this.zzh);
                boolean zZzk = zzaqhVar2.zzk();
                boolean z = zzaqhVar2.zzi() != 1 && zzaqhVar2.zzj();
                String strZzf = zzaqhVar2.zzf();
                Intrinsics.checkNotNullExpressionValue(strZzf, "getCompanionConfigAction(...)");
                zzifg zzifgVar = new zzifg(strZzb, strZzc, strZzd, zzchgVarZza, zzciuVar, zZzk, z, zzifeVar2, strZzf, zzaqhVar2.zzg(), zzaqhVar2.zzh(), null, 2048, null);
                strArr = this.zzs;
                if (Log.isLoggable(strArr[0], 4)) {
                    int length = (4063 - strArr[1].length()) - strArr[0].length();
                    new StringBuilder(zzifgVar.toString().length() + 19);
                    zzifgVar.toString();
                    for (String str : StringsKt.chunked("Created WatchFace: ".concat(zzifgVar.toString()), length)) {
                        String str2 = strArr[1];
                        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                        sb.append(str2);
                        sb.append(" ");
                        sb.append(str);
                        Log.i(strArr[0], sb.toString());
                    }
                }
                return zzifgVar;
            }
            zzigmVar.zze = zzaqhVar2;
            zzigmVar.zzf = zzifeVar3;
            zzigmVar.zza = zzigpVar;
            zzigmVar.zzd = 1;
            objInvoke = zzigpVar.invoke(zzigmVar);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            zzifeVar = zzifeVar3;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ?? r1 = (Function1) zzigmVar.zza;
            zzifeVar = zzigmVar.zzf;
            zzaqh zzaqhVar3 = zzigmVar.zze;
            ResultKt.throwOnFailure(obj);
            zzigpVar = r1;
            zzaqhVar2 = zzaqhVar3;
            objInvoke = obj;
        }
        bitmapDrawable = (BitmapDrawable) objInvoke;
        zzifeVar2 = zzifeVar;
        String strZzb2 = zzaqhVar2.zzb();
        Intrinsics.checkNotNullExpressionValue(strZzb2, "getDisplayName(...)");
        String strZzc2 = zzaqhVar2.zzc();
        Intrinsics.checkNotNullExpressionValue(strZzc2, "getPackageName(...)");
        String strZzd2 = zzaqhVar2.zzd();
        Intrinsics.checkNotNullExpressionValue(strZzd2, "getClassName(...)");
        zzchg zzchgVarZza2 = bitmapDrawable != null ? zzchg.zza.zza(bitmapDrawable) : null;
        zzciu zzciuVar2 = new zzciu(zzigpVar, this.zzh);
        boolean zZzk2 = zzaqhVar2.zzk();
        if (zzaqhVar2.zzi() != 1) {
        }
        String strZzf2 = zzaqhVar2.zzf();
        Intrinsics.checkNotNullExpressionValue(strZzf2, "getCompanionConfigAction(...)");
        zzifg zzifgVar2 = new zzifg(strZzb2, strZzc2, strZzd2, zzchgVarZza2, zzciuVar2, zZzk2, z, zzifeVar2, strZzf2, zzaqhVar2.zzg(), zzaqhVar2.zzh(), null, 2048, null);
        strArr = this.zzs;
        if (Log.isLoggable(strArr[0], 4)) {
        }
        return zzifgVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0098 -> B:26:0x009b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzat(ComponentName componentName, Continuation continuation) {
        zzigu zziguVar;
        Iterator it;
        if (continuation instanceof zzigu) {
            zziguVar = (zzigu) continuation;
            int i = zziguVar.zze;
            if ((i & Integer.MIN_VALUE) != 0) {
                zziguVar.zze = i - Integer.MIN_VALUE;
            } else {
                zziguVar = new zzigu(this, continuation);
            }
        }
        Object objZzav = zziguVar.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zziguVar.zze;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzav);
            Map map = this.zzF;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                if (Intrinsics.areEqual(((zzhyr) entry.getValue()).zzb(), componentName)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            it = linkedHashMap.entrySet().iterator();
            if (it.hasNext()) {
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Map.Entry entry2 = (Map.Entry) zziguVar.zzb;
            it = (Iterator) zziguVar.zza;
            ResultKt.throwOnFailure(objZzav);
            zziff zziffVar = (zziff) objZzav;
            if (zziffVar != null) {
                int iIntValue = ((Number) entry2.getKey()).intValue();
                String[] strArr = this.zzs;
                if (Log.isLoggable(strArr[0], 4)) {
                    int length = (4063 - strArr[1].length()) - strArr[0].length();
                    StringBuilder sb = new StringBuilder(String.valueOf(iIntValue).length() + 40);
                    sb.append("f:");
                    sb.append(iIntValue);
                    sb.append(" adding favorite: watch face available");
                    for (String str : StringsKt.chunked(sb.toString(), length)) {
                        String str2 = strArr[1];
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                        sb2.append(str2);
                        sb2.append(" ");
                        sb2.append(str);
                        Log.i(strArr[0], sb2.toString());
                    }
                }
                this.zzG.put(Boxing.boxInt(iIntValue), zziffVar);
            }
            if (it.hasNext()) {
                entry2 = (Map.Entry) it.next();
                zzhyr zzhyrVar = (zzhyr) entry2.getValue();
                zziguVar.zza = it;
                zziguVar.zzb = entry2;
                zziguVar.zze = 1;
                objZzav = zzav(zzhyrVar, zziguVar);
                if (objZzav == coroutine_suspended) {
                    return coroutine_suspended;
                }
                zziff zziffVar2 = (zziff) objZzav;
                if (zziffVar2 != null) {
                }
                if (it.hasNext()) {
                    return Unit.INSTANCE;
                }
            }
        }
    }

    private final void zzau(final ComponentName componentName) {
        Map map = this.zzG;
        int size = map.size();
        CollectionsKt.removeAll(map.values(), new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzifo
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                zziff it = (zziff) obj;
                int i = zziic.zzd;
                Intrinsics.checkNotNullParameter(it, "it");
                return new Boolean(Intrinsics.areEqual(it.zzd(), componentName));
            }
        });
        int size2 = size - map.size();
        if (size2 != 0) {
            String[] strArr = this.zzs;
            if (Log.isLoggable(strArr[0], 4)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                StringBuilder sb = new StringBuilder(String.valueOf(size2).length() + 45);
                sb.append("Watch face removed -- num favorites removed: ");
                sb.append(size2);
                for (String str : StringsKt.chunked(sb.toString(), length)) {
                    String str2 = strArr[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb2.append(str2);
                    sb2.append(" ");
                    sb2.append(str);
                    Log.i(strArr[0], sb2.toString());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:47:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzav(zzhyr zzhyrVar, Continuation continuation) {
        zzigh zzighVar;
        Object next;
        zzifg zzifgVar;
        char c;
        zzhyr zzhyrVar2;
        int i;
        zzifj zzifjVar;
        zzciu zzciuVar;
        BitmapDrawable bitmapDrawable;
        String str;
        BitmapDrawable bitmapDrawable2;
        zzciu zzciuVar2;
        zzifg zzifgVar2;
        zzhyr zzhyrVar3;
        zzhyt zzhytVar;
        List listEmptyList;
        if (continuation instanceof zzigh) {
            zzighVar = (zzigh) continuation;
            int i2 = zzighVar.zze;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzighVar.zze = i2 - Integer.MIN_VALUE;
            } else {
                zzighVar = new zzigh(this, continuation);
            }
        }
        Object obj = zzighVar.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = zzighVar.zze;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            int iZza = zzhyrVar.zza();
            Iterator it = this.zzB.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.areEqual(((zzifg) next).zzd(), zzhyrVar.zzb())) {
                    break;
                }
            }
            zzifgVar = (zzifg) next;
            if (zzifgVar == null) {
                String[] strArr = this.zzs;
                if (Log.isLoggable(strArr[0], 4)) {
                    for (String str2 : StringsKt.chunked(zzifi.zza((byte) 81, iZza, "f:", " getFavoriteWatchFaceFromFavoritesInfo: no corresponding watch face -- skipping"), (4063 - strArr[1].length()) - strArr[0].length())) {
                        String str3 = strArr[1];
                        StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                        sb.append(str3);
                        sb.append(" ");
                        sb.append(str2);
                        Log.i(strArr[0], sb.toString());
                    }
                }
                return null;
            }
            zzigk zzigkVar = new zzigk(this, iZza, zzhyrVar, null);
            zzciu zzciuVar3 = new zzciu(zzigkVar, this.zzh);
            zzifj zzifjVar2 = zzifgVar.getSupportsBuiltInEditor() ? new zzifj(this, zzhyrVar) : null;
            c = 0;
            if (!this.zzp.getOptimizeWatchFacePreviews()) {
                zzighVar.zzf = zzhyrVar;
                zzighVar.zzg = zzifgVar;
                zzighVar.zzh = zzciuVar3;
                zzighVar.zzi = zzifjVar2;
                zzighVar.zzb = iZza;
                zzighVar.zze = 1;
                Object objInvoke = zzigkVar.invoke(zzighVar);
                if (objInvoke != coroutine_suspended) {
                    zzhyrVar2 = zzhyrVar;
                    i = iZza;
                    obj = objInvoke;
                    zzifjVar = zzifjVar2;
                    zzciuVar = zzciuVar3;
                }
                return coroutine_suspended;
            }
            zzifjVar = zzifjVar2;
            zzciuVar = zzciuVar3;
            zzhyrVar2 = zzhyrVar;
            i = iZza;
            bitmapDrawable = null;
            str = this.zzf;
            zzighVar.zzf = zzhyrVar2;
            zzighVar.zzg = zzifgVar;
            zzighVar.zzh = zzciuVar;
            zzighVar.zzi = zzifjVar;
            zzighVar.zza = bitmapDrawable;
            zzighVar.zzb = i;
            zzighVar.zze = 2;
            if (zzaT(str, zzighVar) != coroutine_suspended) {
                bitmapDrawable2 = bitmapDrawable;
                zzciuVar2 = zzciuVar;
                zzifgVar2 = zzifgVar;
                zzhyrVar3 = zzhyrVar2;
                zzifj zzifjVar3 = zzifjVar;
                if (zzifgVar2.getFlavors().isEmpty()) {
                }
                return new zziff(zzifgVar2.getDisplayName(), zzifgVar2.getPackageName(), zzifgVar2.getClassName(), zzhyrVar3.zza(), bitmapDrawable2 != null ? zzchg.zza.zza(bitmapDrawable2) : null, zzifgVar2.getSupportsMultipleFavoriteInstances(), zzifgVar2.getSupportsBuiltInEditor(), zzifgVar2.getThirdPartyWatchFaceConfigModel(), zzifgVar2.zza(), zzifgVar2.zzb(), zzifgVar2.zzc(), zzifjVar3, zzciuVar2, zzhyrVar3.zzf(), this.zzS, zzhytVar);
            }
            return coroutine_suspended;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = zzighVar.zzb;
            bitmapDrawable2 = (BitmapDrawable) zzighVar.zza;
            zzifjVar = zzighVar.zzi;
            zzciu zzciuVar4 = zzighVar.zzh;
            zzifgVar2 = zzighVar.zzg;
            zzhyrVar3 = zzighVar.zzf;
            ResultKt.throwOnFailure(obj);
            zzciuVar2 = zzciuVar4;
            c = 0;
            zzifj zzifjVar32 = zzifjVar;
            if (zzifgVar2.getFlavors().isEmpty()) {
                List<WatchFaceFlavor> flavors = zzifgVar2.getFlavors();
                Set set = (Set) this.zzI.get(zzifgVar2.zzd());
                if (set == null || (listEmptyList = CollectionsKt.toList(set)) == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                zzhytVar = new zzhyt(flavors, listEmptyList);
            } else {
                String[] strArr2 = this.zzs;
                if (Log.isLoggable(strArr2[c], 4)) {
                    int length = (4063 - strArr2[1].length()) - strArr2[c].length();
                    ComponentName componentNameZzd = zzifgVar2.zzd();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 68 + componentNameZzd.toString().length());
                    sb2.append("f:");
                    sb2.append(i);
                    sb2.append(" getFavoriteWatchFaceFromFavoritesInfo: no watch face flavors for ");
                    sb2.append(componentNameZzd);
                    for (String str4 : StringsKt.chunked(sb2.toString(), length)) {
                        String str5 = strArr2[1];
                        StringBuilder sb3 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                        sb3.append(str5);
                        sb3.append(" ");
                        sb3.append(str4);
                        Log.i(strArr2[c], sb3.toString());
                    }
                }
                zzhytVar = null;
            }
            return new zziff(zzifgVar2.getDisplayName(), zzifgVar2.getPackageName(), zzifgVar2.getClassName(), zzhyrVar3.zza(), bitmapDrawable2 != null ? zzchg.zza.zza(bitmapDrawable2) : null, zzifgVar2.getSupportsMultipleFavoriteInstances(), zzifgVar2.getSupportsBuiltInEditor(), zzifgVar2.getThirdPartyWatchFaceConfigModel(), zzifgVar2.zza(), zzifgVar2.zzb(), zzifgVar2.zzc(), zzifjVar32, zzciuVar2, zzhyrVar3.zzf(), this.zzS, zzhytVar);
        }
        i = zzighVar.zzb;
        zzifjVar = zzighVar.zzi;
        zzciuVar = zzighVar.zzh;
        zzifgVar = zzighVar.zzg;
        zzhyrVar2 = zzighVar.zzf;
        ResultKt.throwOnFailure(obj);
        c = 0;
        bitmapDrawable = (BitmapDrawable) obj;
        str = this.zzf;
        zzighVar.zzf = zzhyrVar2;
        zzighVar.zzg = zzifgVar;
        zzighVar.zzh = zzciuVar;
        zzighVar.zzi = zzifjVar;
        zzighVar.zza = bitmapDrawable;
        zzighVar.zzb = i;
        zzighVar.zze = 2;
        if (zzaT(str, zzighVar) != coroutine_suspended) {
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00b3, code lost:
    
        if (zzaB(r0) != r1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzaw(Continuation continuation) {
        zzigx zzigxVar;
        if (continuation instanceof zzigx) {
            zzigxVar = (zzigx) continuation;
            int i = zzigxVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzigxVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzigxVar = new zzigx(this, continuation);
            }
        }
        Object obj = zzigxVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzigxVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            this.zzl.zzj(this.zzf);
            if (!this.zzz) {
                this.zzz = true;
                FlowKt.launchIn(FlowKt.onEach(this.zzv.zza(), new zzigy(this, null)), CoroutineScopeKt.CoroutineScope(this.zzh));
                zzigxVar.zzc = 1;
                if (zzaz(zzigxVar) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            zzam();
            zzaq();
            zzar();
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        zzhyv zzhyvVar = this.zzl;
        String str = this.zzf;
        zzhyvVar.zza(str, new zzigz(this), new zziha(this));
        zzhyvVar.zze(str, new zzihb(this), new zzihc(this));
        zzhyvVar.zzb(str, new zzihd(this), new zzihe(this));
        zzhyvVar.zzc(str, new zzihf(this));
        zzhyvVar.zzd(str, new zzigv(this));
        zzhyvVar.zzf(str, new zzigw(this));
        zzigxVar.zzc = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzax(String str) {
        String[] strArr = this.zzs;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str2 : StringsKt.chunked("Flavor deleted: ".concat(String.valueOf(str)), (4063 - strArr[1].length()) - strArr[0].length())) {
                String str3 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb.append(str3);
                sb.append(" ");
                sb.append(str2);
                Log.i(strArr[0], sb.toString());
            }
        }
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{"/"}, false, 0, 6, (Object) null);
        String str4 = (String) CollectionsKt.last(listSplit$default);
        List listTakeLast = CollectionsKt.takeLast(CollectionsKt.dropLast(listSplit$default, 1), 2);
        BuildersKt__Builders_commonKt.launch$default(this.zzy, null, null, new zziho(this, new ComponentName((String) listTakeLast.get(0), (String) listTakeLast.get(1)), str4, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzay(zzhys zzhysVar, Continuation continuation) {
        zzihp zzihpVar;
        zzhys zzhysVar2 = zzhysVar;
        if (continuation instanceof zzihp) {
            zzihpVar = (zzihp) continuation;
            int i = zzihpVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzihpVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzihpVar = new zzihp(this, continuation);
            }
        }
        Object objZzaA = zzihpVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzihpVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzaA);
            zzihpVar.zzd = zzhysVar2;
            zzihpVar.zzc = 1;
            objZzaA = zzaA(zzhysVar2, zzihpVar);
            if (objZzaA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzhysVar2 = zzihpVar.zzd;
            ResultKt.throwOnFailure(objZzaA);
        }
        WatchFaceFlavor watchFaceFlavor = (WatchFaceFlavor) objZzaA;
        if (watchFaceFlavor == null) {
            String[] strArr = this.zzs;
            if (Log.isLoggable(strArr[0], 5)) {
                for (String str : StringsKt.chunked("Ignoring flavor with no preview", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.w(strArr[0], sb.toString());
                }
            }
            return Unit.INSTANCE;
        }
        Map map = this.zzB;
        zzifg zzifgVar = (zzifg) map.get(zzhysVar2.zzb());
        if (zzifgVar != null) {
            List<WatchFaceFlavor> flavors = zzifgVar.getFlavors();
            ArrayList arrayList = new ArrayList();
            for (Object obj : flavors) {
                if (!Intrinsics.areEqual(((WatchFaceFlavor) obj).getId(), zzhysVar2.zza())) {
                    arrayList.add(obj);
                }
            }
            map.put(zzhysVar2.zzb(), zzifg.zze(zzifgVar, null, null, null, null, null, false, false, null, null, AudioStats.AUDIO_AMPLITUDE_NONE, 0, CollectionsKt.plus((Collection<? extends WatchFaceFlavor>) arrayList, watchFaceFlavor), 2047, null));
            zzaC(zzhysVar2.zzb(), zzhysVar2);
            return Unit.INSTANCE;
        }
        String[] strArr2 = this.zzs;
        if (Log.isLoggable(strArr2[0], 5)) {
            int length = (4063 - strArr2[1].length()) - strArr2[0].length();
            new StringBuilder(String.valueOf(zzhysVar2).length() + 36);
            zzhysVar2.toString();
            for (String str3 : StringsKt.chunked("No watch face available for flavor: ".concat(String.valueOf(zzhysVar2)), length)) {
                String str4 = strArr2[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb2.append(str4);
                sb2.append(" ");
                sb2.append(str3);
                Log.w(strArr2[0], sb2.toString());
            }
        }
        return Unit.INSTANCE;
    }

    private final Object zzaz(Continuation continuation) {
        zzhyk zzhykVar = this.zzm;
        CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        FlowKt.launchIn(FlowKt.onEach(zzhykVar.zza(), new zzigf(this, completableDeferredCompletableDeferred$default, null)), this.zzy);
        Object objAwait = completableDeferredCompletableDeferred$default.await(continuation);
        return objAwait == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwait : Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005c, code lost:
    
        if (r5.zzh(r0) == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object zzf(zziic zziicVar, Continuation continuation) {
        zzify zzifyVar;
        if (continuation instanceof zzify) {
            zzifyVar = (zzify) continuation;
            int i = zzifyVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzifyVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzifyVar = new zzify(zziicVar, continuation);
            }
        }
        Object objZzf = zzifyVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzifyVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzf);
            com.google.android.libraries.wear.companion.watchfaces.database.zza zzaVar = zziicVar.zzo;
            zzifyVar.zzd = zziicVar;
            zzifyVar.zzc = 1;
            objZzf = zzaVar.zzf(zzifyVar);
            if (objZzf != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzf);
            return Unit.INSTANCE;
        }
        zziicVar = zzifyVar.zzd;
        ResultKt.throwOnFailure(objZzf);
        if (((Boolean) objZzf).booleanValue()) {
            com.google.android.libraries.wear.companion.watchfaces.database.zza zzaVar2 = zziicVar.zzo;
            zzifyVar.zzd = null;
            zzifyVar.zzc = 2;
        }
        return Unit.INSTANCE;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.model.WatchFacesModel
    public final void addFavoriteWatchFace(WatchFace watchFace) {
        Intrinsics.checkNotNullParameter(watchFace, "watchFace");
        BuildersKt__Builders_commonKt.launch$default(this.zzy, null, null, new zzift(this, watchFace, null), 3, null);
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.model.WatchFacesModel
    public final void discardIntermediatePhotos(int i) {
        this.zzH.remove(Integer.valueOf(i));
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.model.WatchFacesModel
    public final ValueStream<Optional<FavoriteWatchFace>> getActiveWatchFace() {
        BuildersKt__Builders_commonKt.launch$default(this.zzy, null, null, new zzifs(this, null), 3, null);
        return this.zzL.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.model.WatchFacesModel
    public final ValueStream<List<WatchFace>> getAvailableWatchFaces() {
        BuildersKt__Builders_commonKt.launch$default(this.zzy, null, null, new zzifw(this, null), 3, null);
        return this.zzJ.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.model.WatchFacesModel
    public final SingleValueStream<DefaultWatchFaceInfo> getDefaultWatchFace() {
        return this.zzQ.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.model.WatchFacesModel
    public final ValueStream<List<FavoriteWatchFace>> getFavoriteWatchFaces() {
        BuildersKt__Builders_commonKt.launch$default(this.zzy, null, null, new zzigd(this, null), 3, null);
        return this.zzK.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.model.WatchFacesModel
    public final ValueStream<WatchFacesModel.PhotosStatus> getSyncedPhotos(int i) {
        zzbpg zzbpgVar = this.zzN;
        zzbpgVar.zzb(WatchFacesModel.PhotosStatus.InProgress.INSTANCE);
        BuildersKt__Builders_commonKt.launch$default(this.zzy, null, null, new zzigl(this, i, null), 3, null);
        return zzbpgVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.model.WatchFacesModel
    public final ValueStream<WatchFaceEditingRequest> getWatchFaceEditingRequests() {
        BuildersKt__Builders_commonKt.launch$default(this.zzy, null, null, new zziib(this, null), 3, null);
        return this.zzO.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.model.WatchFacesModel
    public final ValueStream<List<WatchFace>> getWatchFaces() {
        BuildersKt__Builders_commonKt.launch$default(this.zzy, null, null, new zzifw(this, null), 3, null);
        return this.zzJ.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.model.WatchFacesModel
    public final void moveFavoriteWatchFaceToPosition(FavoriteWatchFace favoriteWatchFace, int i) {
        Intrinsics.checkNotNullParameter(favoriteWatchFace, "favoriteWatchFace");
        BuildersKt__Builders_commonKt.launch$default(this.zzy, null, null, new zzihh(favoriteWatchFace, this, i, null), 3, null);
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.model.WatchFacesModel
    public final void removeFavoriteWatchFace(FavoriteWatchFace favoriteWatchFace) {
        Intrinsics.checkNotNullParameter(favoriteWatchFace, "favoriteWatchFace");
        BuildersKt__Builders_commonKt.launch$default(this.zzy, null, null, new zzihq(favoriteWatchFace, this, null), 3, null);
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.model.WatchFacesModel
    public final SingleValueStream<SuccessOrFailure> saveCombinedPhotos(int i, List<WatchFacesModel.PhotoInfo> photoInfos, LiveWatchFaceEditor.PhotoSupportType photoSupportType) {
        Intrinsics.checkNotNullParameter(photoInfos, "photoInfos");
        Intrinsics.checkNotNullParameter(photoSupportType, "photoSupportType");
        zzbpe zzbpeVar = new zzbpe(null);
        int iZzaS = zzaS(photoSupportType);
        if (iZzaS <= 0 || photoInfos.size() <= iZzaS) {
            BuildersKt__Builders_commonKt.launch$default(this.zzy, null, null, new zzihr(this, i, zzbpeVar, photoInfos, null), 3, null);
            return zzbpeVar.zzc();
        }
        String[] strArr = this.zzs;
        if (Log.isLoggable(strArr[0], 6)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            int size = photoInfos.size();
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 52 + String.valueOf(size).length() + 3 + String.valueOf(iZzaS).length());
            sb.append("f:");
            sb.append(i);
            sb.append(" saveCombinedPhotos: Failure - too many photos -- ");
            sb.append(size);
            sb.append(" > ");
            sb.append(iZzaS);
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.e(strArr[0], sb2.toString());
            }
        }
        zzbpeVar.zzb(SuccessOrFailure.FAILURE);
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.model.WatchFacesModel
    public final void selectFavoriteWatchFace(FavoriteWatchFace favoriteWatchFace) {
        Intrinsics.checkNotNullParameter(favoriteWatchFace, "favoriteWatchFace");
        BuildersKt__Builders_commonKt.launch$default(this.zzy, null, null, new zzihs(this, favoriteWatchFace, null), 3, null);
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.model.WatchFacesModel
    public final ValueStream<WatchFacesModel.PhotosStatus> selectPhotos(int i, LiveWatchFaceEditor.PhotoSupportType photoSupportType, int i2) {
        Intrinsics.checkNotNullParameter(photoSupportType, "photoSupportType");
        int iZzaS = zzaS(photoSupportType);
        if (photoSupportType == LiveWatchFaceEditor.PhotoSupportType.SUPPORT_NONE) {
            String[] strArr = this.zzs;
            if (Log.isLoggable(strArr[0], 6)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 10 + String.valueOf(photoSupportType).length() + 26);
                sb.append("f:");
                sb.append(i);
                sb.append(" Select(");
                sb.append(photoSupportType);
                sb.append("): Failure - not supported");
                for (String str : StringsKt.chunked(sb.toString(), length)) {
                    String str2 = strArr[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb2.append(str2);
                    sb2.append(" ");
                    sb2.append(str);
                    Log.e(strArr[0], sb2.toString());
                }
            }
            this.zzM.zzb(new WatchFacesModel.PhotosStatus.Failure(WatchFacesModel.PhotoFailureReason.UNSUPPORTED));
        } else if (photoSupportType == LiveWatchFaceEditor.PhotoSupportType.PHOTO_SYNC_IN_PROGRESS) {
            String[] strArr2 = this.zzs;
            if (Log.isLoggable(strArr2[0], 6)) {
                int length2 = (4063 - strArr2[1].length()) - strArr2[0].length();
                StringBuilder sb3 = new StringBuilder(String.valueOf(i).length() + 10 + String.valueOf(photoSupportType).length() + 26);
                sb3.append("f:");
                sb3.append(i);
                sb3.append(" Select(");
                sb3.append(photoSupportType);
                sb3.append("): Failure - invalid state");
                for (String str3 : StringsKt.chunked(sb3.toString(), length2)) {
                    String str4 = strArr2[1];
                    StringBuilder sb4 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb4.append(str4);
                    sb4.append(" ");
                    sb4.append(str3);
                    Log.e(strArr2[0], sb4.toString());
                }
            }
            this.zzM.zzb(new WatchFacesModel.PhotosStatus.Failure(WatchFacesModel.PhotoFailureReason.UNSUPPORTED));
        } else if (i2 < 0 || i2 > iZzaS) {
            String[] strArr3 = this.zzs;
            if (Log.isLoggable(strArr3[0], 6)) {
                int length3 = (4063 - strArr3[1].length()) - strArr3[0].length();
                StringBuilder sb5 = new StringBuilder(String.valueOf(i).length() + 10 + String.valueOf(photoSupportType).length() + 41 + String.valueOf(i2).length() + 12 + String.valueOf(iZzaS).length() + 2);
                sb5.append("f:");
                sb5.append(i);
                sb5.append(" Select(");
                sb5.append(photoSupportType);
                sb5.append("): Failure - invalid number of photos -- ");
                sb5.append(i2);
                sb5.append(" not in [0, ");
                sb5.append(iZzaS);
                sb5.append("].");
                for (String str5 : StringsKt.chunked(sb5.toString(), length3)) {
                    String str6 = strArr3[1];
                    StringBuilder sb6 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                    sb6.append(str6);
                    sb6.append(" ");
                    sb6.append(str5);
                    Log.e(strArr3[0], sb6.toString());
                }
            }
            this.zzM.zzb(new WatchFacesModel.PhotosStatus.Failure(WatchFacesModel.PhotoFailureReason.INVALID_COUNT_PHOTO_SELECTION));
        } else {
            int i3 = zzifr.zza[photoSupportType.ordinal()];
            int i4 = i3 != 1 ? i3 != 2 ? 0 : 30 - i2 : 1;
            String[] strArr4 = this.zzs;
            if (Log.isLoggable(strArr4[0], 4)) {
                int length4 = (4063 - strArr4[1].length()) - strArr4[0].length();
                StringBuilder sb7 = new StringBuilder(String.valueOf(i).length() + 10 + String.valueOf(photoSupportType).length() + 39 + String.valueOf(i4).length());
                sb7.append("f:");
                sb7.append(i);
                sb7.append(" Select(");
                sb7.append(photoSupportType);
                sb7.append("): InProgress - max remaining items is ");
                sb7.append(i4);
                for (String str7 : StringsKt.chunked(sb7.toString(), length4)) {
                    String str8 = strArr4[1];
                    StringBuilder sb8 = new StringBuilder(String.valueOf(str8).length() + 1 + String.valueOf(str7).length());
                    sb8.append(str8);
                    sb8.append(" ");
                    sb8.append(str7);
                    Log.i(strArr4[0], sb8.toString());
                }
            }
            this.zzM.zzb(WatchFacesModel.PhotosStatus.InProgress.INSTANCE);
            BuildersKt__Builders_commonKt.launch$default(this.zzy, null, null, new zziht(this, i, i4, null), 3, null);
        }
        return this.zzM.zzc();
    }

    public final zziiu zza() {
        zziiu zziiuVar = this.zzb;
        if (zziiuVar != null) {
            return zziiuVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("watchFacesPhotosExtractor");
        return null;
    }

    public final zziiv zzb() {
        zziiv zziivVar = this.zzc;
        if (zziivVar != null) {
            return zziivVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("watchFacesPhotosStorageManager");
        return null;
    }

    public final Map zzc() {
        return this.zzG;
    }

    public final Map zzd() {
        return this.zzI;
    }

    public final Object zze(Continuation continuation) {
        return zzf(this, continuation);
    }

    @VisibleForTesting
    public final void zzg(int i) {
        String[] strArr = this.zzs;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 58);
            sb.append("f:");
            sb.append(i);
            sb.append(" onFavoritesInfoDeleted: Got favorites data item deleted");
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.i(strArr[0], sb2.toString());
            }
        }
        Map map = this.zzF;
        Integer numValueOf = Integer.valueOf(i);
        map.remove(numValueOf);
        this.zzG.remove(numValueOf);
        zzar();
        zzam();
        CoroutineScope coroutineScope = this.zzy;
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new zzifz(this, i, null), 3, null);
        zzhyr zzhyrVar = (zzhyr) map.get(numValueOf);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new zzifx(this, String.valueOf(zzhyrVar != null ? zzhyrVar.zzb() : null), i, null), 3, null);
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.model.WatchFacesModel
    public final void addFavoriteWatchFace(WatchFace watchFace, WatchFaceFlavor flavor) {
        Intrinsics.checkNotNullParameter(watchFace, "watchFace");
        Intrinsics.checkNotNullParameter(flavor, "flavor");
        BuildersKt__Builders_commonKt.launch$default(this.zzy, null, null, new zzifu(this, watchFace, flavor, null), 3, null);
    }
}
