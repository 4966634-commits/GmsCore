package com.google.android.gms.internal.wear_companion;

import android.content.ComponentName;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.util.Log;
import androidx.annotation.WorkerThread;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.init.configuration.MemoryOptimizationConfiguration;
import com.google.android.libraries.wear.companion.tiles.Tile;
import com.google.android.libraries.wear.companion.tiles.TileType;
import com.google.android.libraries.wear.companion.tiles.model.TilesModel;
import com.google.android.libraries.wear.companion.watch.screeninfo.ScreenInfo;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.axa;
import com.oplus.weatherservicesdk.model.SecureSettingsData;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes3.dex */
public final class zzhwf implements TilesModel {
    public static final zzhuv zza = new zzhuv(null);
    private final String zzb;
    private final zzhty zzc;
    private final axa zzd;
    private final Resources zze;
    private final SingleValueStream zzf;
    private final CoroutineDispatcher zzg;
    private final CoroutineDispatcher zzh;
    private final MemoryOptimizationConfiguration zzi;
    private final String[] zzj;
    private final AtomicInteger zzk;
    private boolean zzl;
    private boolean zzm;
    private Map zzn;
    private zzhtv zzo;
    private zzhtv zzp;
    private final AtomicInteger zzq;
    private final zzboq zzr;
    private final zzboq zzs;
    private final zzboq zzt;
    private final zzboq zzu;
    private final zzboq zzv;
    private final Function1 zzw;
    private final Function1 zzx;

    public zzhwf(String nodeId, zzhty tilesCommunicator, axa backgroundExecutor, Resources resources, SingleValueStream screenInfo, CoroutineDispatcher mainDispatcher, CoroutineDispatcher backgroundDispatcher, MemoryOptimizationConfiguration memoryOptimizationConfiguration) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(tilesCommunicator, "tilesCommunicator");
        Intrinsics.checkNotNullParameter(backgroundExecutor, "backgroundExecutor");
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(screenInfo, "screenInfo");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.checkNotNullParameter(memoryOptimizationConfiguration, "memoryOptimizationConfiguration");
        this.zzb = nodeId;
        this.zzc = tilesCommunicator;
        this.zzd = backgroundExecutor;
        this.zze = resources;
        this.zzf = screenInfo;
        this.zzg = mainDispatcher;
        this.zzh = backgroundDispatcher;
        this.zzi = memoryOptimizationConfiguration;
        zzbnf zzbnfVar = zzbng.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(nodeId).length() + 2);
        sb.append("[");
        sb.append(nodeId);
        sb.append("]");
        this.zzj = zzbnfVar.zza("TilesModel", sb.toString());
        this.zzk = new AtomicInteger(1073741824);
        this.zzn = MapsKt.emptyMap();
        this.zzq = new AtomicInteger();
        this.zzr = new zzboq(new zzhvk(this), new zzhvl(this), null);
        this.zzs = new zzboq(new zzhvm(this), new zzhvn(this), null);
        this.zzt = new zzboq(new zzhvh(this), new zzhvi(this), null);
        this.zzu = new zzboq(new zzhvs(this), new zzhvt(this), null);
        this.zzv = new zzboq(new zzhvo(this), new zzhvp(this), TilesModel.CanAddTileStatus.UNINITIALIZED);
        this.zzw = new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzhvg
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return zzhwf.zzp(this.zza, (zzhtx) obj);
            }
        };
        this.zzx = new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzhuw
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return zzhwf.zzq(this.zza, (zzhtv) obj);
            }
        };
    }

    @WorkerThread
    private final List zzA() {
        List<zzhtu> listZzx = zzx();
        if (listZzx == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (zzhtu zzhtuVar : listZzx) {
            TileType tileType = (TileType) this.zzn.get(zzhtuVar.zzb());
            zzhun zzhunVar = tileType == null ? null : new zzhun(zzhtuVar.zza(), tileType, zzhtuVar.zzc());
            if (zzhunVar != null) {
                arrayList.add(zzhunVar);
            }
        }
        return arrayList;
    }

    private final void zzB(final TileType tileType, final byte[] bArr) {
        String[] strArr = this.zzj;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            StringBuilder sb = new StringBuilder(String.valueOf(tileType).length() + 9);
            sb.append("addTile(");
            sb.append(tileType);
            sb.append(")");
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.i(strArr[0], sb2.toString());
            }
        }
        this.zzd.execute(new Runnable() { // from class: com.google.android.gms.internal.wear_companion.zzhux
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() throws InterruptedException {
                zzhwf.zzR(this.zza, bArr, tileType);
            }
        });
    }

    private final void zzC() {
        String[] strArr = this.zzj;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("registerAndFetch()", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        this.zzd.execute(new Runnable() { // from class: com.google.android.gms.internal.wear_companion.zzhvb
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() throws InterruptedException {
                zzhwf.zzv(this.zza);
            }
        });
    }

    private final void zzD() {
        String[] strArr = this.zzj;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("unregister()", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        this.zzd.execute(new Runnable() { // from class: com.google.android.gms.internal.wear_companion.zzhvc
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzhwf.zzw(this.zza);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzE(Continuation continuation) {
        zzhvq zzhvqVar;
        zzhtz zzhtzVar;
        if (continuation instanceof zzhvq) {
            zzhvqVar = (zzhvq) continuation;
            int i = zzhvqVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhvqVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzhvqVar = new zzhvq(this, continuation);
            }
        }
        Object objZze = zzhvqVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhvqVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZze);
            zzhty zzhtyVar = this.zzc;
            String str = this.zzb;
            zzhvqVar.zzc = 1;
            objZze = zzhtyVar.zze(str, zzhvqVar);
            if (objZze != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzhtzVar = zzhvqVar.zzd;
            ResultKt.throwOnFailure(objZze);
            zzG(zzhtzVar.zzb());
            zzH(zzhtzVar.zzc());
            zzL();
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(objZze);
        zzhtz zzhtzVar2 = (zzhtz) objZze;
        zzhtx zzhtxVarZza = zzhtzVar2.zza();
        zzhvqVar.zzd = zzhtzVar2;
        zzhvqVar.zzc = 2;
        if (zzF(zzhtxVarZza, zzhvqVar) != coroutine_suspended) {
            zzhtzVar = zzhtzVar2;
            zzG(zzhtzVar.zzb());
            zzH(zzhtzVar.zzc());
            zzL();
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:35:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x0183 -> B:38:0x0186). Please report as a decompilation issue!!! */
    @WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzF(zzhtx zzhtxVar, Continuation continuation) {
        zzhvw zzhvwVar;
        Iterator it;
        zzhtx zzhtxVar2;
        Collection collection;
        zzhwf zzhwfVar;
        if (continuation instanceof zzhvw) {
            zzhvwVar = (zzhvw) continuation;
            int i = zzhvwVar.zzf;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhvwVar.zzf = i - Integer.MIN_VALUE;
            } else {
                zzhvwVar = new zzhvw(this, continuation);
            }
        }
        Object obj = zzhvwVar.zzd;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhvwVar.zzf;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            String[] strArr = this.zzj;
            if (Log.isLoggable(strArr[0], 4)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                int size = this.zzn.size();
                Integer numBoxInt = zzhtxVar != null ? Boxing.boxInt(zzhtxVar.zza().size()) : null;
                StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 27 + String.valueOf(numBoxInt).length());
                sb.append("Tile providers update: ");
                sb.append(size);
                sb.append(" -> ");
                sb.append(numBoxInt);
                for (String str : StringsKt.chunked(sb.toString(), length)) {
                    String str2 = strArr[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb2.append(str2);
                    sb2.append(" ");
                    sb2.append(str);
                    Log.i(strArr[0], sb2.toString());
                }
            }
            if (zzhtxVar == null) {
                if (Log.isLoggable(strArr[0], 4)) {
                    for (String str3 : StringsKt.chunked("Got removal of available tiles.", (4063 - strArr[1].length()) - strArr[0].length())) {
                        String str4 = strArr[1];
                        StringBuilder sb3 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                        sb3.append(str4);
                        sb3.append(" ");
                        sb3.append(str3);
                        Log.i(strArr[0], sb3.toString());
                    }
                }
                this.zzn = MapsKt.emptyMap();
                zzJ();
                this.zzl = false;
                zzK();
                return Unit.INSTANCE;
            }
            List listZza = zzhtxVar.zza();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listZza, 10));
            it = listZza.iterator();
            zzhtxVar2 = zzhtxVar;
            collection = arrayList;
            zzhwfVar = this;
            if (it.hasNext()) {
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            collection = (Collection) zzhvwVar.zzc;
            zzhwfVar = zzhvwVar.zzh;
            it = (Iterator) zzhvwVar.zzb;
            Collection collection2 = (Collection) zzhvwVar.zza;
            zzhtx zzhtxVar3 = zzhvwVar.zzg;
            ResultKt.throwOnFailure(obj);
            collection.add((TileType) obj);
            collection = collection2;
            zzhtxVar2 = zzhtxVar3;
            if (it.hasNext()) {
                zzhtw zzhtwVar = (zzhtw) it.next();
                zzhvwVar.zzg = zzhtxVar2;
                zzhvwVar.zza = collection;
                zzhvwVar.zzb = it;
                zzhvwVar.zzh = zzhwfVar;
                zzhvwVar.zzc = collection;
                zzhvwVar.zzf = 1;
                Object objZzN = zzN(zzhtwVar, zzhvwVar);
                if (objZzN == coroutine_suspended) {
                    return coroutine_suspended;
                }
                zzhtxVar3 = zzhtxVar2;
                obj = objZzN;
                collection2 = collection;
                collection.add((TileType) obj);
                collection = collection2;
                zzhtxVar2 = zzhtxVar3;
                if (it.hasNext()) {
                    List list = (List) collection;
                    LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
                    for (Object obj2 : list) {
                        linkedHashMap.put(((TileType) obj2).getComponentName(), obj2);
                    }
                    zzhwfVar.zzn = linkedHashMap;
                    String[] strArr2 = this.zzj;
                    if (Log.isLoggable(strArr2[0], 4)) {
                        int length2 = (4063 - strArr2[1].length()) - strArr2[0].length();
                        int iZzb = zzhtxVar2.zzb();
                        Collection collectionValues = this.zzn.values();
                        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(collectionValues, 10));
                        Iterator it2 = collectionValues.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(((TileType) it2.next()).getName());
                        }
                        StringBuilder sb4 = new StringBuilder(String.valueOf(iZzb).length() + 45 + arrayList2.toString().length());
                        sb4.append("Got update to tile providers: (max active: ");
                        sb4.append(iZzb);
                        sb4.append(") ");
                        sb4.append(arrayList2);
                        for (String str5 : StringsKt.chunked(sb4.toString(), length2)) {
                            String str6 = strArr2[1];
                            StringBuilder sb5 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                            sb5.append(str6);
                            sb5.append(" ");
                            sb5.append(str5);
                            Log.i(strArr2[0], sb5.toString());
                        }
                    }
                    this.zzu.zzb(Boxing.boxInt(zzhtxVar2.zzb()));
                    this.zzl = true;
                    zzJ();
                    zzK();
                    return Unit.INSTANCE;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public final void zzG(zzhtv zzhtvVar) {
        String[] strArr = this.zzj;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            zzhtv zzhtvVar2 = this.zzo;
            Long lValueOf = zzhtvVar2 != null ? Long.valueOf(zzhtvVar2.zzb()) : null;
            Long lValueOf2 = zzhtvVar != null ? Long.valueOf(zzhtvVar.zzb()) : null;
            StringBuilder sb = new StringBuilder(String.valueOf(lValueOf).length() + 34 + String.valueOf(lValueOf2).length());
            sb.append("Tile configs update (remote): ");
            sb.append(lValueOf);
            sb.append(" -> ");
            sb.append(lValueOf2);
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.i(strArr[0], sb2.toString());
            }
        }
        List listZzx = zzx();
        this.zzo = zzhtvVar;
        if (Intrinsics.areEqual(zzx(), listZzx)) {
            return;
        }
        zzI();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public final void zzH(zzhtv zzhtvVar) {
        String[] strArr = this.zzj;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            zzhtv zzhtvVar2 = this.zzp;
            Long lValueOf = zzhtvVar2 != null ? Long.valueOf(zzhtvVar2.zzb()) : null;
            Long lValueOf2 = zzhtvVar != null ? Long.valueOf(zzhtvVar.zzb()) : null;
            StringBuilder sb = new StringBuilder(String.valueOf(lValueOf).length() + 33 + String.valueOf(lValueOf2).length());
            sb.append("Tile configs update (local): ");
            sb.append(lValueOf);
            sb.append(" -> ");
            sb.append(lValueOf2);
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.i(strArr[0], sb2.toString());
            }
        }
        List listZzx = zzx();
        this.zzp = zzhtvVar;
        if (Intrinsics.areEqual(zzx(), listZzx)) {
            return;
        }
        zzI();
    }

    @WorkerThread
    private final void zzI() {
        ArrayList arrayList;
        Object objZzb;
        if (zzx() == null) {
            String[] strArr = this.zzj;
            if (Log.isLoggable(strArr[0], 4)) {
                for (String str : StringsKt.chunked("Got removal of active tiles.", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.i(strArr[0], sb.toString());
                }
            }
            zzJ();
            this.zzm = false;
        } else {
            String[] strArr2 = this.zzj;
            if (Log.isLoggable(strArr2[0], 4)) {
                int length = (4063 - strArr2[1].length()) - strArr2[0].length();
                List listZzx = zzx();
                if (listZzx != null) {
                    List<zzhtu> list = listZzx;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    for (zzhtu zzhtuVar : list) {
                        TileType tileType = (TileType) this.zzn.get(zzhtuVar.zzb());
                        if (tileType == null || (objZzb = tileType.getName()) == null) {
                            objZzb = zzhtuVar.zzb();
                        }
                        arrayList.add(objZzb);
                    }
                } else {
                    arrayList = null;
                }
                new StringBuilder(String.valueOf(arrayList).length() + 28);
                Objects.toString(arrayList);
                for (String str3 : StringsKt.chunked("Got update to tile configs: ".concat(String.valueOf(arrayList)), length)) {
                    String str4 = strArr2[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb2.append(str4);
                    sb2.append(" ");
                    sb2.append(str3);
                    Log.i(strArr2[0], sb2.toString());
                }
            }
            this.zzm = true;
            zzJ();
        }
        zzK();
    }

    @WorkerThread
    private final void zzJ() {
        if (this.zzl && this.zzm) {
            List listZzA = zzA();
            List listZzz = zzz();
            List listZzy = zzy();
            String[] strArr = this.zzj;
            if (Log.isLoggable(strArr[0], 4)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                int size = listZzA.size();
                List list = listZzA;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Tile) it.next()).getType().getName());
                }
                int size2 = listZzz.size();
                List list2 = listZzz;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((TileType) it2.next()).getName());
                }
                int size3 = listZzy.size();
                List list3 = listZzy;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                Iterator it3 = list3.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(((TileType) it3.next()).getName());
                }
                int length2 = String.valueOf(size).length();
                StringBuilder sb = new StringBuilder(length2 + 43 + arrayList.toString().length() + 13 + String.valueOf(size2).length() + 1 + arrayList2.toString().length() + 7 + String.valueOf(size3).length() + 1 + arrayList3.toString().length());
                sb.append("Publishing update to tile lists:\n  Active(");
                sb.append(size);
                sb.append(")");
                sb.append(arrayList);
                sb.append("\n  Available(");
                sb.append(size2);
                sb.append(")");
                sb.append(arrayList2);
                sb.append("\n  All(");
                sb.append(size3);
                sb.append(")");
                sb.append(arrayList3);
                for (String str : StringsKt.chunked(sb.toString(), length)) {
                    String str2 = strArr[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb2.append(str2);
                    sb2.append(" ");
                    sb2.append(str);
                    Log.i(strArr[0], sb2.toString());
                }
            }
            this.zzr.zzb(listZzy);
            this.zzs.zzb(listZzz);
            this.zzt.zzb(listZzA);
        }
    }

    @WorkerThread
    private final void zzK() {
        TilesModel.CanAddTileStatus canAddTileStatus;
        if (this.zzl && this.zzm) {
            int size = zzA().size();
            Integer num = (Integer) this.zzu.zzc().getCurrentValue();
            canAddTileStatus = size >= (num != null ? num.intValue() : 0) ? TilesModel.CanAddTileStatus.AT_MAX_ACTIVE_TILES : zzz().isEmpty() ? TilesModel.CanAddTileStatus.NO_AVAILABLE_TILES : TilesModel.CanAddTileStatus.CAN_ADD_TILE;
        } else {
            canAddTileStatus = TilesModel.CanAddTileStatus.UNINITIALIZED;
        }
        String[] strArr = this.zzj;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            Object objZza = this.zzv.zza();
            StringBuilder sb = new StringBuilder(String.valueOf(objZza).length() + 22 + String.valueOf(canAddTileStatus).length() + 1);
            sb.append("canAddTileStatus: ");
            sb.append(objZza);
            sb.append(" -> ");
            sb.append(canAddTileStatus);
            sb.append(".");
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.i(strArr[0], sb2.toString());
            }
        }
        this.zzv.zzb(canAddTileStatus);
    }

    private final void zzL() {
        List<zzhtu> listZzx = zzx();
        if (listZzx == null) {
            listZzx = CollectionsKt.emptyList();
        }
        for (zzhtu zzhtuVar : listZzx) {
            AtomicInteger atomicInteger = this.zzk;
            if (atomicInteger.get() <= zzhtuVar.zza()) {
                atomicInteger.set(zzhtuVar.zza() + 1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzM(zzbjc zzbjcVar, Continuation continuation) throws IOException {
        zzhvr zzhvrVar;
        if (continuation instanceof zzhvr) {
            zzhvrVar = (zzhvr) continuation;
            int i = zzhvrVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhvrVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzhvrVar = new zzhvr(this, continuation);
            }
        }
        Object objZzb = zzhvrVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhvrVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzb);
            if (zzbjcVar == null) {
                return null;
            }
            zzhvrVar.zzc = 1;
            objZzb = zzbjcVar.zzb(zzhvrVar);
            if (objZzb == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzb);
        }
        byte[] bArr = (byte[]) objZzb;
        if (bArr != null) {
            return BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        }
        String[] strArr = this.zzj;
        if (Log.isLoggable(strArr[0], 5)) {
            for (String str : StringsKt.chunked("No bitmap, returning null.", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.w(strArr[0], sb.toString());
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r1v5, types: [kotlin.jvm.functions.Function1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzN(zzhtw zzhtwVar, Continuation continuation) {
        zzhwb zzhwbVar;
        zzhwd zzhwdVar;
        Object objInvoke;
        BitmapDrawable bitmapDrawable;
        zzhtw zzhtwVar2 = zzhtwVar;
        if (continuation instanceof zzhwb) {
            zzhwbVar = (zzhwb) continuation;
            int i = zzhwbVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhwbVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzhwbVar = new zzhwb(this, continuation);
            }
        }
        Object obj = zzhwbVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhwbVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            zzhwdVar = new zzhwd(this, zzhtwVar2, null);
            if (this.zzi.getOptimizeTilePreviews()) {
                bitmapDrawable = null;
                return new zzhuo(zzhtwVar2.zza(), zzhtwVar2.zzb(), zzhtwVar2.zzc(), zzhtwVar2.zzd(), zzhtwVar2.zze(), bitmapDrawable != null ? zzchg.zza.zza(bitmapDrawable) : null, new zzciu(zzhwdVar, this.zzg), zzhtwVar2.zzg());
            }
            zzhwbVar.zze = zzhtwVar2;
            zzhwbVar.zza = zzhwdVar;
            zzhwbVar.zzd = 1;
            objInvoke = zzhwdVar.invoke(zzhwbVar);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ?? r1 = (Function1) zzhwbVar.zza;
            zzhtw zzhtwVar3 = zzhwbVar.zze;
            ResultKt.throwOnFailure(obj);
            zzhwdVar = r1;
            zzhtwVar2 = zzhtwVar3;
            objInvoke = obj;
        }
        bitmapDrawable = (BitmapDrawable) objInvoke;
        return new zzhuo(zzhtwVar2.zza(), zzhtwVar2.zzb(), zzhtwVar2.zzc(), zzhtwVar2.zzd(), zzhtwVar2.zze(), bitmapDrawable != null ? zzchg.zza.zza(bitmapDrawable) : null, new zzciu(zzhwdVar, this.zzg), zzhtwVar2.zzg());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzO(Bitmap bitmap, Continuation continuation) {
        zzhvu zzhvuVar;
        if (continuation instanceof zzhvu) {
            zzhvuVar = (zzhvu) continuation;
            int i = zzhvuVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhvuVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzhvuVar = new zzhvu(this, continuation);
            }
        }
        Object objAwait = zzhvuVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhvuVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAwait);
            SingleValueStream singleValueStream = this.zzf;
            zzhvuVar.zzd = bitmap;
            zzhvuVar.zzc = 1;
            objAwait = singleValueStream.await(zzhvuVar);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bitmap = zzhvuVar.zzd;
            ResultKt.throwOnFailure(objAwait);
        }
        return ((ScreenInfo) objAwait).isCircular() ? zzche.zza.zzf(bitmap) : bitmap;
    }

    private final String zzP(zzhtv zzhtvVar, zzhtv zzhtvVar2) {
        Long lValueOf = zzhtvVar != null ? Long.valueOf(zzhtvVar.zzb()) : null;
        Long lValueOf2 = zzhtvVar2 != null ? Long.valueOf(zzhtvVar2.zzb()) : null;
        StringBuilder sb = new StringBuilder(String.valueOf(lValueOf).length() + 13 + String.valueOf(lValueOf2).length() + 1);
        sb.append("Configs{r:");
        sb.append(lValueOf);
        sb.append(" l:");
        sb.append(lValueOf2);
        sb.append("}");
        return sb.toString();
    }

    private final boolean zzQ(byte[] bArr) {
        if (bArr == null || bArr.length <= 256) {
            return false;
        }
        this.zzv.zzb(TilesModel.CanAddTileStatus.EXCEEDS_MAX_VENDOR_METADATA_SIZE);
        String[] strArr = this.zzj;
        if (Log.isLoggable(strArr[0], 6)) {
            for (String str : StringsKt.chunked("tileVendorMetadata size exceeded 256 bytes", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.e(strArr[0], sb.toString());
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzR(zzhwf zzhwfVar, byte[] bArr, TileType tileType) throws InterruptedException {
        if (zzhwfVar.zzQ(bArr)) {
            return;
        }
        TilesModel.CanAddTileStatus canAddTileStatus = (TilesModel.CanAddTileStatus) zzhwfVar.zzv.zzc().getCurrentValue();
        if (canAddTileStatus != TilesModel.CanAddTileStatus.CAN_ADD_TILE) {
            String[] strArr = zzhwfVar.zzj;
            if (Log.isLoggable(strArr[0], 5)) {
                for (String str : StringsKt.chunked("Can't add tile. Status is ".concat(String.valueOf(canAddTileStatus != null ? canAddTileStatus.name() : null)), (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.w(strArr[0], sb.toString());
                }
                return;
            }
            return;
        }
        if (zzhwfVar.zzn.keySet().contains(tileType.getComponentName())) {
            List listZzx = zzhwfVar.zzx();
            Intrinsics.checkNotNull(listZzx);
            List mutableList = CollectionsKt.toMutableList((Collection) listZzx);
            mutableList.add(new zzhtu(zzhwfVar.zzk.getAndIncrement(), tileType.getComponentName(), bArr != null ? zzbpv.zza(bArr) : null));
            BuildersKt__BuildersKt.runBlocking$default(null, new zzhvj(zzhwfVar, mutableList, null), 1, null);
            return;
        }
        String[] strArr2 = zzhwfVar.zzj;
        if (Log.isLoggable(strArr2[0], 5)) {
            for (String str3 : StringsKt.chunked("Can't add tile. Not in list of available tile providers.", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                String str4 = strArr2[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb2.append(str4);
                sb2.append(" ");
                sb2.append(str3);
                Log.w(strArr2[0], sb2.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzS(zzhwf zzhwfVar, final Tile tile) throws InterruptedException {
        List listZzx = zzhwfVar.zzx();
        List mutableList = listZzx != null ? CollectionsKt.toMutableList((Collection) listZzx) : null;
        if (mutableList == null) {
            String[] strArr = zzhwfVar.zzj;
            if (Log.isLoggable(strArr[0], 6)) {
                for (String str : StringsKt.chunked("Can't remove tile. No configs.", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.e(strArr[0], sb.toString());
                }
                return;
            }
            return;
        }
        if (CollectionsKt.removeAll(mutableList, new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzhvf
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                zzhtu it = (zzhtu) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                return new Boolean(it.zza() == tile.getId());
            }
        })) {
            BuildersKt__BuildersKt.runBlocking$default(null, new zzhvy(zzhwfVar, mutableList, null), 1, null);
            return;
        }
        String[] strArr2 = zzhwfVar.zzj;
        if (Log.isLoggable(strArr2[0], 6)) {
            int length = (4063 - strArr2[1].length()) - strArr2[0].length();
            ComponentName componentName = tile.getType().getComponentName();
            int id = tile.getId();
            StringBuilder sb2 = new StringBuilder(String.valueOf(componentName).length() + 7 + String.valueOf(id).length() + 33);
            sb2.append("Tile ");
            sb2.append(componentName);
            sb2.append(SecureSettingsData.SEPARATOR);
            sb2.append(id);
            sb2.append(" was not in list of active tiles.");
            for (String str3 : StringsKt.chunked(sb2.toString(), length)) {
                String str4 = strArr2[1];
                StringBuilder sb3 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb3.append(str4);
                sb3.append(" ");
                sb3.append(str3);
                Log.e(strArr2[0], sb3.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzT(zzhwf zzhwfVar, int i, Tile tile) throws InterruptedException {
        List listZzx = zzhwfVar.zzx();
        List mutableList = listZzx != null ? CollectionsKt.toMutableList((Collection) listZzx) : null;
        if (mutableList == null) {
            String[] strArr = zzhwfVar.zzj;
            if (Log.isLoggable(strArr[0], 5)) {
                for (String str : StringsKt.chunked("Can't move tile. No configs.", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.w(strArr[0], sb.toString());
                }
                return;
            }
            return;
        }
        if (i < 0 || i > mutableList.size() - 1) {
            String[] strArr2 = zzhwfVar.zzj;
            if (Log.isLoggable(strArr2[0], 5)) {
                int length = (4063 - strArr2[1].length()) - strArr2[0].length();
                int size = mutableList.size();
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 46 + String.valueOf(size).length() + 2);
                sb2.append("Can't move tile to position ");
                sb2.append(i);
                sb2.append(". Out of range [0,");
                sb2.append(size);
                sb2.append("].");
                for (String str3 : StringsKt.chunked(sb2.toString(), length)) {
                    String str4 = strArr2[1];
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb3.append(str4);
                    sb3.append(" ");
                    sb3.append(str3);
                    Log.w(strArr2[0], sb3.toString());
                }
                return;
            }
            return;
        }
        Iterator it = mutableList.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            } else if (((zzhtu) it.next()).zza() == tile.getId()) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 != -1) {
            mutableList.add(i, (zzhtu) mutableList.remove(i2));
            BuildersKt__BuildersKt.runBlocking$default(null, new zzhvv(zzhwfVar, mutableList, null), 1, null);
            return;
        }
        String[] strArr3 = zzhwfVar.zzj;
        if (Log.isLoggable(strArr3[0], 5)) {
            int length2 = (4063 - strArr3[1].length()) - strArr3[0].length();
            int id = tile.getId();
            ComponentName componentName = tile.getType().getComponentName();
            StringBuilder sb4 = new StringBuilder(String.valueOf(id).length() + 7 + String.valueOf(componentName).length() + 33);
            sb4.append("Tile ");
            sb4.append(id);
            sb4.append(SecureSettingsData.SEPARATOR);
            sb4.append(componentName);
            sb4.append(" was not in list of active tiles.");
            for (String str5 : StringsKt.chunked(sb4.toString(), length2)) {
                String str6 = strArr3[1];
                StringBuilder sb5 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                sb5.append(str6);
                sb5.append(" ");
                sb5.append(str5);
                Log.w(strArr3[0], sb5.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzU(zzhwf zzhwfVar, byte[] bArr, Tile tile) throws InterruptedException {
        if (zzhwfVar.zzQ(bArr)) {
            return;
        }
        List listZzx = zzhwfVar.zzx();
        List mutableList = listZzx != null ? CollectionsKt.toMutableList((Collection) listZzx) : null;
        if (mutableList == null) {
            String[] strArr = zzhwfVar.zzj;
            if (Log.isLoggable(strArr[0], 5)) {
                for (String str : StringsKt.chunked("Can't update tile. No configs.", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.w(strArr[0], sb.toString());
                }
                return;
            }
            return;
        }
        Iterator it = mutableList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (((zzhtu) it.next()).zza() == tile.getId()) {
                break;
            } else {
                i++;
            }
        }
        if (i != -1) {
            mutableList.set(i, new zzhtu(tile.getId(), tile.getType().getComponentName(), zzbpv.zza(bArr)));
            BuildersKt__BuildersKt.runBlocking$default(null, new zzhwe(zzhwfVar, mutableList, null), 1, null);
            return;
        }
        String[] strArr2 = zzhwfVar.zzj;
        if (Log.isLoggable(strArr2[0], 6)) {
            int length = (4063 - strArr2[1].length()) - strArr2[0].length();
            ComponentName componentName = tile.getType().getComponentName();
            int id = tile.getId();
            StringBuilder sb2 = new StringBuilder(String.valueOf(componentName).length() + 7 + String.valueOf(id).length() + 33);
            sb2.append("Tile ");
            sb2.append(componentName);
            sb2.append(SecureSettingsData.SEPARATOR);
            sb2.append(id);
            sb2.append(" was not in list of active tiles.");
            for (String str3 : StringsKt.chunked(sb2.toString(), length)) {
                String str4 = strArr2[1];
                StringBuilder sb3 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb3.append(str4);
                sb3.append(" ");
                sb3.append(str3);
                Log.e(strArr2[0], sb3.toString());
            }
        }
    }

    public static /* synthetic */ Object zzb(zzhwf zzhwfVar, Continuation continuation) {
        Object objZzE = zzhwfVar.zzE(continuation);
        return objZzE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzE : Unit.INSTANCE;
    }

    public static final /* synthetic */ void zzn(zzhwf zzhwfVar) {
        if (zzhwfVar.zzq.incrementAndGet() == 1) {
            zzhwfVar.zzC();
        }
    }

    public static final /* synthetic */ void zzo(zzhwf zzhwfVar) {
        if (zzhwfVar.zzq.decrementAndGet() == 0) {
            zzhwfVar.zzD();
        }
    }

    public static /* synthetic */ Unit zzp(final zzhwf zzhwfVar, final zzhtx zzhtxVar) {
        zzhwfVar.zzd.execute(new Runnable() { // from class: com.google.android.gms.internal.wear_companion.zzhvd
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() throws InterruptedException {
                BuildersKt__BuildersKt.runBlocking$default(null, new zzhwa(this.zza, zzhtxVar, null), 1, null);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit zzq(final zzhwf zzhwfVar, final zzhtv zzhtvVar) {
        zzhwfVar.zzd.execute(new Runnable() { // from class: com.google.android.gms.internal.wear_companion.zzhve
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() throws InterruptedException {
                BuildersKt__BuildersKt.runBlocking$default(null, new zzhvz(this.zza, zzhtvVar, null), 1, null);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void zzv(zzhwf zzhwfVar) throws InterruptedException {
        zzhty zzhtyVar = zzhwfVar.zzc;
        String str = zzhwfVar.zzb;
        zzhtyVar.zzc(str, zzhwfVar.zzw);
        zzhtyVar.zza(str, zzhwfVar.zzx);
        BuildersKt__BuildersKt.runBlocking$default(null, new zzhvx(zzhwfVar, null), 1, null);
    }

    public static /* synthetic */ void zzw(zzhwf zzhwfVar) {
        zzhty zzhtyVar = zzhwfVar.zzc;
        String str = zzhwfVar.zzb;
        zzhtyVar.zzd(str, zzhwfVar.zzw);
        zzhtyVar.zzb(str, zzhwfVar.zzx);
    }

    @WorkerThread
    private final List zzx() {
        zzhtv zzhtvVar = this.zzo;
        zzhtv zzhtvVar2 = this.zzp;
        if (zzhtvVar == null) {
            String[] strArr = this.zzj;
            if (Log.isLoggable(strArr[0], 4)) {
                for (String str : StringsKt.chunked(zzP(null, zzhtvVar2).concat(": no remote -> null"), (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.i(strArr[0], sb.toString());
                }
            }
            return null;
        }
        if (zzhtvVar2 == null) {
            String[] strArr2 = this.zzj;
            if (Log.isLoggable(strArr2[0], 4)) {
                for (String str3 : StringsKt.chunked(zzP(zzhtvVar, null).concat(": only remote -> remote"), (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str4 = strArr2[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb2.append(str4);
                    sb2.append(" ");
                    sb2.append(str3);
                    Log.i(strArr2[0], sb2.toString());
                }
            }
        } else if (zzhtvVar2.zzb() >= zzhtvVar.zzb()) {
            String[] strArr3 = this.zzj;
            if (Log.isLoggable(strArr3[0], 4)) {
                for (String str5 : StringsKt.chunked(zzP(zzhtvVar, zzhtvVar2).concat(": local newer -> local"), (4063 - strArr3[1].length()) - strArr3[0].length())) {
                    String str6 = strArr3[1];
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                    sb3.append(str6);
                    sb3.append(" ");
                    sb3.append(str5);
                    Log.i(strArr3[0], sb3.toString());
                }
            }
            zzhtvVar = zzhtvVar2;
        } else {
            String[] strArr4 = this.zzj;
            if (Log.isLoggable(strArr4[0], 4)) {
                for (String str7 : StringsKt.chunked(zzP(zzhtvVar, zzhtvVar2).concat(": remote newer -> remote"), (4063 - strArr4[1].length()) - strArr4[0].length())) {
                    String str8 = strArr4[1];
                    StringBuilder sb4 = new StringBuilder(String.valueOf(str8).length() + 1 + String.valueOf(str7).length());
                    sb4.append(str8);
                    sb4.append(" ");
                    sb4.append(str7);
                    Log.i(strArr4[0], sb4.toString());
                }
            }
        }
        return zzhtvVar.zza();
    }

    @WorkerThread
    private final List zzy() {
        return zzx() == null ? CollectionsKt.emptyList() : CollectionsKt.toList(this.zzn.values());
    }

    @WorkerThread
    private final List zzz() {
        List listZzx = zzx();
        if (listZzx == null) {
            return CollectionsKt.emptyList();
        }
        List list = listZzx;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((zzhtu) it.next()).zzb());
        }
        Map map = this.zzn;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            TileType tileType = (TileType) entry.getValue();
            if (tileType.getSupportsMultiInstance() || !arrayList.contains(tileType.getComponentName())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return CollectionsKt.toList(linkedHashMap.values());
    }

    @Override // com.google.android.libraries.wear.companion.tiles.model.TilesModel
    public final void addTile(TileType tileType) {
        Intrinsics.checkNotNullParameter(tileType, "tileType");
        zzB(tileType, null);
    }

    @Override // com.google.android.libraries.wear.companion.tiles.model.TilesModel
    public final ValueStream<List<Tile>> getActiveTiles() {
        return this.zzt.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.tiles.model.TilesModel
    public final ValueStream<List<TileType>> getAllTileTypes() {
        return this.zzr.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.tiles.model.TilesModel
    public final ValueStream<List<TileType>> getAvailableTileTypes() {
        return this.zzs.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.tiles.model.TilesModel
    public final ValueStream<TilesModel.CanAddTileStatus> getCanAddTileStatus() {
        return this.zzv.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.tiles.model.TilesModel
    public final ValueStream<Integer> getMaxNumTiles() {
        return this.zzu.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.tiles.model.TilesModel
    public final void moveTileToPosition(final Tile tile, final int i) {
        Intrinsics.checkNotNullParameter(tile, "tile");
        String[] strArr = this.zzj;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            StringBuilder sb = new StringBuilder(String.valueOf(tile).length() + 21 + String.valueOf(i).length() + 1);
            sb.append("moveTileToPosition(");
            sb.append(tile);
            sb.append(Consistents.SPLIT_DOS);
            sb.append(i);
            sb.append(")");
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.i(strArr[0], sb2.toString());
            }
        }
        this.zzd.execute(new Runnable() { // from class: com.google.android.gms.internal.wear_companion.zzhuz
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() throws InterruptedException {
                zzhwf.zzT(this.zza, i, tile);
            }
        });
    }

    @Override // com.google.android.libraries.wear.companion.tiles.model.TilesModel
    public final void removeTile(final Tile tile) {
        Intrinsics.checkNotNullParameter(tile, "tile");
        String[] strArr = this.zzj;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            StringBuilder sb = new StringBuilder(String.valueOf(tile).length() + 12);
            sb.append("removeTile(");
            sb.append(tile);
            sb.append(")");
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.i(strArr[0], sb2.toString());
            }
        }
        this.zzd.execute(new Runnable() { // from class: com.google.android.gms.internal.wear_companion.zzhuy
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() throws InterruptedException {
                zzhwf.zzS(this.zza, tile);
            }
        });
    }

    @Override // com.google.android.libraries.wear.companion.tiles.model.TilesModel
    public final void updateTileWithVendorMetadata(final Tile tile, final byte[] vendorMetadata) {
        Intrinsics.checkNotNullParameter(tile, "tile");
        Intrinsics.checkNotNullParameter(vendorMetadata, "vendorMetadata");
        String[] strArr = this.zzj;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            StringBuilder sb = new StringBuilder(String.valueOf(tile).length() + 30);
            sb.append("updateTileWithVendorMetadata(");
            sb.append(tile);
            sb.append(")");
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.i(strArr[0], sb2.toString());
            }
        }
        this.zzd.execute(new Runnable() { // from class: com.google.android.gms.internal.wear_companion.zzhva
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() throws InterruptedException {
                zzhwf.zzU(this.zza, vendorMetadata, tile);
            }
        });
    }

    public final Object zza(Continuation continuation) {
        return zzb(this, continuation);
    }

    @Override // com.google.android.libraries.wear.companion.tiles.model.TilesModel
    public final void addTile(TileType tileType, byte[] tileVendorMetadata) {
        Intrinsics.checkNotNullParameter(tileType, "tileType");
        Intrinsics.checkNotNullParameter(tileVendorMetadata, "tileVendorMetadata");
        zzB(tileType, tileVendorMetadata);
    }
}
