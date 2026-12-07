package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.datastore.core.DataStore;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
public final class zzikf implements zzijd {
    public static final zzijw zza = new zzijw(null);
    private static final String zzj;
    private final DataStore zzb;
    private final zzcow zzc;
    private final zzbla zzd;
    private final CoroutineDispatcher zze;
    private final zziiv zzf;
    private final zzbib zzg;
    private final Object zzh;

    @GuardedBy("statusLock")
    private final ConcurrentHashMap zzi;
    private final zzdrl zzk;

    static {
        String strZzb = zzbne.zzb("PhotoSyncManager");
        zzbni.zzb(strZzb);
        zzj = strZzb;
    }

    public zzikf(zzdrl featureFlags, DataStore photoSyncCompleteStatusStore, zzcow photoSyncIoProvider, zzbla messageClientSender, CoroutineDispatcher mainDispatcher, zziiv watchFacesPhotosStorageManager, zzbib capabilityManager) {
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        Intrinsics.checkNotNullParameter(photoSyncCompleteStatusStore, "photoSyncCompleteStatusStore");
        Intrinsics.checkNotNullParameter(photoSyncIoProvider, "photoSyncIoProvider");
        Intrinsics.checkNotNullParameter(messageClientSender, "messageClientSender");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(watchFacesPhotosStorageManager, "watchFacesPhotosStorageManager");
        Intrinsics.checkNotNullParameter(capabilityManager, "capabilityManager");
        this.zzk = featureFlags;
        this.zzb = photoSyncCompleteStatusStore;
        this.zzc = photoSyncIoProvider;
        this.zzd = messageClientSender;
        this.zze = mainDispatcher;
        this.zzf = watchFacesPhotosStorageManager;
        this.zzg = capabilityManager;
        this.zzh = new Object();
        this.zzi = new ConcurrentHashMap();
    }

    public static final /* synthetic */ void zzf(zzikf zzikfVar, String str, zzijv zzijvVar) {
        synchronized (zzikfVar.zzh) {
            zzikfVar.zzi.put(str, zzijvVar);
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01b9, code lost:
    
        if (zzc(r3, r1, r8) == r2) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0269, code lost:
    
        r10 = r17.zzf;
        r3 = r3.zzb();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, "getPhotoIdList(...)");
        r12 = (java.util.List) r7.getOrDefault(kotlin.coroutines.jvm.internal.Boxing.boxInt(r4), kotlin.collections.CollectionsKt.emptyList());
        r8.zzh = r9;
        r8.zza = r7;
        r8.zzb = r6;
        r8.zzc = r5;
        r8.zzd = r4;
        r8.zzg = 4;
        r3 = r10.zzf(r3, r12, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0292, code lost:
    
        if (r3 == r2) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x02ad, code lost:
    
        if (zzj(r9, r6, r8) == r2) goto L98;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x029f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:94:0x0292 -> B:95:0x0294). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzi(String str, Continuation continuation) throws zzjkj {
        zzike zzikeVar;
        int i;
        Object obj;
        String str2;
        Object objZzd;
        String str3;
        List list;
        Map linkedHashMap;
        String str4;
        Map map;
        Iterator it;
        if (continuation instanceof zzike) {
            zzikeVar = (zzike) continuation;
            int i2 = zzikeVar.zzg;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzikeVar.zzg = i2 - Integer.MIN_VALUE;
            } else {
                zzikeVar = new zzike(this, continuation);
            }
        }
        zzike zzikeVar2 = zzikeVar;
        Object obj2 = zzikeVar2.zze;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = zzikeVar2.zzg;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj2);
            String str5 = zzj;
            if (zzbne.zza() ? Log.isLoggable(str5, 3) : Log.isLoggable(str5, 4)) {
                Iterator<String> it2 = StringsKt.chunked("Starting photo sync for watch ".concat(String.valueOf(str)), 4064 - str5.length()).iterator();
                while (it2.hasNext()) {
                    Log.d(str5, it2.next());
                }
            }
            zzbla zzblaVar = this.zzd;
            String strZza = zzavg.zza.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
            zzikeVar2.zzh = str;
            zzikeVar2.zzg = 1;
            i = 3;
            Object objZzd2 = zzbla.zzd(zzblaVar, str, strZza, null, null, zzikeVar2, 12, null);
            if (objZzd2 != coroutine_suspended) {
                obj = objZzd2;
                str2 = str;
            }
            return coroutine_suspended;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                ResultKt.throwOnFailure(obj2);
                return Unit.INSTANCE;
            }
            if (i3 == 3) {
                list = (List) zzikeVar2.zza;
                String str6 = zzikeVar2.zzh;
                ResultKt.throwOnFailure(obj2);
                objZzd = obj2;
                i = 3;
                str3 = str6;
                linkedHashMap = new LinkedHashMap();
                str4 = str3;
                map = (Map) objZzd;
                it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                    }
                }
                return coroutine_suspended;
            }
            if (i3 != 4) {
                if (i3 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj2);
                return Unit.INSTANCE;
            }
            int i4 = zzikeVar2.zzd;
            it = (Iterator) zzikeVar2.zzc;
            linkedHashMap = (Map) zzikeVar2.zzb;
            map = (Map) zzikeVar2.zza;
            str4 = zzikeVar2.zzh;
            ResultKt.throwOnFailure(obj2);
            Object objZzf = obj2;
            i = 3;
            int iZzc = i4;
            linkedHashMap.put(Boxing.boxInt(iZzc), (List) objZzf);
            while (true) {
                if (it.hasNext()) {
                    zzauj zzaujVar = (zzauj) it.next();
                    iZzc = zzaujVar.zza().zzc();
                    if (map.containsKey(Boxing.boxInt(iZzc))) {
                        break;
                    }
                    if (zzaujVar.zzb().isEmpty()) {
                        String str7 = zzj;
                        if (zzbne.zza() ? Log.isLoggable(str7, i) : Log.isLoggable(str7, 4)) {
                            StringBuilder sb = new StringBuilder(String.valueOf(iZzc).length() + 34);
                            sb.append("WF favorite=");
                            sb.append(iZzc);
                            sb.append(" has empty photoIdList");
                            Iterator<String> it3 = StringsKt.chunked(sb.toString(), 4064 - str7.length()).iterator();
                            while (it3.hasNext()) {
                                Log.d(str7, it3.next());
                            }
                        }
                    } else {
                        linkedHashMap.put(Boxing.boxInt(iZzc), zzaujVar.zzb());
                    }
                } else {
                    zzikeVar2.zzh = null;
                    zzikeVar2.zza = null;
                    zzikeVar2.zzb = null;
                    zzikeVar2.zzc = null;
                    zzikeVar2.zzg = 5;
                }
            }
            return coroutine_suspended;
        }
        str2 = zzikeVar2.zzh;
        ResultKt.throwOnFailure(obj2);
        obj = obj2;
        i = 3;
        byte[] bArr = (byte[]) obj;
        if (bArr == null) {
            String str8 = zzj;
            if (Log.isLoggable(str8, 6)) {
                Iterator<String> it4 = StringsKt.chunked("Failed to get photos information from watch ".concat(String.valueOf(str2)), 4064 - str8.length()).iterator();
                while (it4.hasNext()) {
                    Log.e(str8, it4.next());
                }
            }
            return Unit.INSTANCE;
        }
        zzavf zzavfVarZzb = zzavf.zzb(bArr);
        Intrinsics.checkNotNullExpressionValue(zzavfVarZzb, "parseFrom(...)");
        if (zzavfVarZzb.zzd() != zzave.zzb) {
            String str9 = zzj;
            if (Log.isLoggable(str9, 6)) {
                Iterator<String> it5 = StringsKt.chunked("Something went wrong with fetching photo information from watch ".concat(String.valueOf(str2)), 4064 - str9.length()).iterator();
                while (it5.hasNext()) {
                    Log.e(str9, it5.next());
                }
            }
            return Unit.INSTANCE;
        }
        List listZza = zzavfVarZzb.zza();
        Intrinsics.checkNotNullExpressionValue(listZza, "getWatchPhotoEntriesList(...)");
        if (listZza.isEmpty()) {
            String str10 = zzj;
            if (zzbne.zza() ? Log.isLoggable(str10, i) : Log.isLoggable(str10, 4)) {
                Iterator<String> it6 = StringsKt.chunked(zzijf.zza((byte) 52, str2, "No missing photos according to watch ", ", exiting sync."), 4064 - str10.length()).iterator();
                while (it6.hasNext()) {
                    Log.d(str10, it6.next());
                }
            }
            Boolean boolBoxBoolean = Boxing.boxBoolean(true);
            zzikeVar2.zzh = null;
            zzikeVar2.zzg = 2;
        } else {
            zziiv zziivVar = this.zzf;
            zzikeVar2.zzh = str2;
            zzikeVar2.zza = listZza;
            zzikeVar2.zzg = i;
            objZzd = zziivVar.zzd(str2, zzikeVar2);
            if (objZzd != coroutine_suspended) {
                str3 = str2;
                list = listZza;
                linkedHashMap = new LinkedHashMap();
                str4 = str3;
                map = (Map) objZzd;
                it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                    }
                }
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00f2, code lost:
    
        if (r5 != r4) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x02e8, code lost:
    
        if (zzc(r7, r1, r3) == r4) goto L99;
     */
    /* JADX WARN: Path cross not found for [B:65:0x0269, B:68:0x0274], limit reached: 103 */
    /* JADX WARN: Removed duplicated region for block: B:46:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02eb  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x01ec -> B:55:0x01ed). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x0274 -> B:70:0x027b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzj(String str, Map map, Continuation continuation) {
        zzikb zzikbVar;
        zziju zzijuVar;
        Map map2;
        Object objZzb;
        Iterator it;
        Job job;
        String str2;
        int i;
        zziju zzijuVar2;
        Job job2;
        Iterator it2;
        List list;
        String str3;
        int i2;
        int i3;
        zzaux zzauxVar;
        String str4;
        int i4;
        String str5 = str;
        if (continuation instanceof zzikb) {
            zzikbVar = (zzikb) continuation;
            int i5 = zzikbVar.zzi;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                zzikbVar.zzi = i5 - Integer.MIN_VALUE;
            } else {
                zzikbVar = new zzikb(this, continuation);
            }
        }
        Object objZza = zzikbVar.zzg;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = zzikbVar.zzi;
        int i7 = 2;
        int i8 = 4;
        if (i6 == 0) {
            ResultKt.throwOnFailure(objZza);
            String str6 = zzj;
            if (zzbne.zza() ? Log.isLoggable(str6, 3) : Log.isLoggable(str6, 4)) {
                Iterator<String> it3 = StringsKt.chunked("Syncing missing photos for watch ".concat(String.valueOf(str5)), 4064 - str6.length()).iterator();
                while (it3.hasNext()) {
                    Log.d(str6, it3.next());
                }
            }
            zzijuVar = new zziju(str5, this.zzc, this.zze);
            zzikbVar.zzj = str5;
            map2 = map;
            zzikbVar.zza = map2;
            zzikbVar.zzb = zzijuVar;
            zzikbVar.zzi = 1;
            objZzb = zzijuVar.zzb(zzikbVar);
        } else if (i6 == 1) {
            zziju zzijuVar3 = (zziju) zzikbVar.zzb;
            Map map3 = (Map) zzikbVar.zza;
            String str7 = zzikbVar.zzj;
            ResultKt.throwOnFailure(objZza);
            zzijuVar = zzijuVar3;
            str5 = str7;
            objZzb = objZza;
            map2 = map3;
        } else {
            if (i6 != 2) {
                if (i6 != 3) {
                    if (i6 != 4) {
                        if (i6 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(objZza);
                        return Unit.INSTANCE;
                    }
                    i = zzikbVar.zze;
                    job = (Job) zzikbVar.zza;
                    str4 = zzikbVar.zzj;
                    ResultKt.throwOnFailure(objZza);
                    i4 = 1;
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, i4, (Object) null);
                    if (i == 0) {
                        String str8 = zzj;
                        if (zzbne.zza() ? Log.isLoggable(str8, 3) : Log.isLoggable(str8, i8)) {
                            Iterator<String> it4 = StringsKt.chunked("Finished photo sync for watch ".concat(String.valueOf(str4)), 4064 - str8.length()).iterator();
                            while (it4.hasNext()) {
                                Log.d(str8, it4.next());
                            }
                        }
                        Boolean boolBoxBoolean = Boxing.boxBoolean(true);
                        zzikbVar.zzj = null;
                        zzikbVar.zza = null;
                        zzikbVar.zzi = 5;
                    } else {
                        String str9 = zzj;
                        if (zzbne.zza() ? Log.isLoggable(str9, 3) : Log.isLoggable(str9, 4)) {
                            Iterator<String> it5 = StringsKt.chunked(zzijf.zza((byte) 56, str4, "Photo sync for watch ", " could not complete fully, exiting."), 4064 - str9.length()).iterator();
                            while (it5.hasNext()) {
                                Log.d(str9, it5.next());
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
                i3 = zzikbVar.zzf;
                i2 = zzikbVar.zze;
                it2 = (Iterator) zzikbVar.zzc;
                job2 = (Job) zzikbVar.zzb;
                zzijuVar2 = (zziju) zzikbVar.zza;
                str2 = zzikbVar.zzj;
                ResultKt.throwOnFailure(objZza);
                SuccessOrFailure successOrFailure = (SuccessOrFailure) objZza;
                String str10 = zzj;
                if (!zzbne.zza() ? Log.isLoggable(str10, 3) : Log.isLoggable(str10, 4)) {
                    boolean zIsSuccess = successOrFailure.isSuccess();
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 44 + String.valueOf(i3).length() + 13 + String.valueOf(zIsSuccess).length());
                    sb.append("Saved synced photos for watch ");
                    sb.append(str2);
                    sb.append(" and favorite ");
                    sb.append(i3);
                    sb.append(" with status ");
                    sb.append(zIsSuccess);
                    Iterator<String> it6 = StringsKt.chunked(sb.toString(), 4064 - str10.length()).iterator();
                    while (it6.hasNext()) {
                        Log.d(str10, it6.next());
                    }
                }
                if (i2 == 0 && successOrFailure.isSuccess()) {
                    it = it2;
                    job = job2;
                    zzijuVar = zzijuVar2;
                    i = 1;
                } else {
                    it = it2;
                    job = job2;
                    zzijuVar = zzijuVar2;
                    i = 0;
                }
                i7 = 2;
                if (!it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    int iIntValue = ((Number) entry.getKey()).intValue();
                    List list2 = (List) entry.getValue();
                    zzaur zzaurVarZzb = zzaus.zzb();
                    zzaui zzauiVarZzc = zzauj.zzc();
                    zzauiVarZzc.zza(zzjjr.zze(iIntValue));
                    zzauiVarZzc.zzb(list2);
                    zzjjo zzjjoVarZzR = zzauiVarZzc.zzR();
                    Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
                    zzaurVarZzb.zza((zzauj) zzjjoVarZzR);
                    zzjjo zzjjoVarZzR2 = zzaurVarZzb.zzR();
                    Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR2, "build(...)");
                    zzikbVar.zzj = str2;
                    zzikbVar.zza = zzijuVar;
                    zzikbVar.zzb = job;
                    zzikbVar.zzc = it;
                    zzikbVar.zzd = list2;
                    zzikbVar.zze = i;
                    zzikbVar.zzf = iIntValue;
                    zzikbVar.zzi = i7;
                    Object objZzc = zzijuVar.zzc((zzaus) zzjjoVarZzR2, zzikbVar);
                    if (objZzc != coroutine_suspended) {
                        Job job3 = job;
                        i2 = i;
                        i3 = iIntValue;
                        job2 = job3;
                        zzijuVar2 = zzijuVar;
                        str3 = str2;
                        list = list2;
                        it2 = it;
                        objZza = objZzc;
                        zzauxVar = (zzaux) objZza;
                        if (zzk(zzauxVar, i3, list)) {
                            str2 = str3;
                            it = it2;
                            job = job2;
                            zzijuVar = zzijuVar2;
                            i = 0;
                            i7 = 2;
                            if (!it.hasNext()) {
                            }
                        } else {
                            zziiv zziivVar = this.zzf;
                            Intrinsics.checkNotNull(zzauxVar);
                            List listZzc = zzauxVar.zzc();
                            Intrinsics.checkNotNullExpressionValue(listZzc, "getPhotoInfoSyncPayloadList(...)");
                            zzikbVar.zzj = str3;
                            zzikbVar.zza = zzijuVar2;
                            zzikbVar.zzb = job2;
                            zzikbVar.zzc = it2;
                            zzikbVar.zzd = null;
                            zzikbVar.zze = i2;
                            zzikbVar.zzf = i3;
                            zzikbVar.zzi = 3;
                            objZza = zziivVar.zza(listZzc, str3, i3, zzikbVar);
                            if (objZza != coroutine_suspended) {
                                str2 = str3;
                                SuccessOrFailure successOrFailure2 = (SuccessOrFailure) objZza;
                                String str102 = zzj;
                                if (!zzbne.zza() ? Log.isLoggable(str102, 3) : Log.isLoggable(str102, 4)) {
                                }
                                if (i2 == 0) {
                                }
                                it = it2;
                                job = job2;
                                zzijuVar = zzijuVar2;
                                i = 0;
                                i7 = 2;
                                if (!it.hasNext()) {
                                    zzikbVar.zzj = str2;
                                    zzikbVar.zza = job;
                                    zzikbVar.zzb = null;
                                    zzikbVar.zzc = null;
                                    zzikbVar.zzd = null;
                                    zzikbVar.zze = i;
                                    i8 = 4;
                                    zzikbVar.zzi = 4;
                                    if (zzijuVar.zzd(zzikbVar) != coroutine_suspended) {
                                        str4 = str2;
                                        i4 = 1;
                                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, i4, (Object) null);
                                        if (i == 0) {
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }
                            }
                        }
                    }
                }
                return coroutine_suspended;
            }
            i3 = zzikbVar.zzf;
            i2 = zzikbVar.zze;
            list = (List) zzikbVar.zzd;
            it2 = (Iterator) zzikbVar.zzc;
            job2 = (Job) zzikbVar.zzb;
            zzijuVar2 = (zziju) zzikbVar.zza;
            str3 = zzikbVar.zzj;
            ResultKt.throwOnFailure(objZza);
            zzauxVar = (zzaux) objZza;
            if (zzk(zzauxVar, i3, list)) {
            }
        }
        Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zze), null, null, new zzikd(zzijuVar, null), 3, null);
        if (((SuccessOrFailure) objZzb).isSuccess()) {
            it = map2.entrySet().iterator();
            job = jobLaunch$default;
            str2 = str5;
            i = 1;
            if (!it.hasNext()) {
            }
            return coroutine_suspended;
        }
        String str11 = zzj;
        if (Log.isLoggable(str11, 6)) {
            Iterator<String> it7 = StringsKt.chunked(zzijf.zza((byte) 67, str5, "Failed to start photo sync channel controller for watch ", ", aborting."), 4064 - str11.length()).iterator();
            while (it7.hasNext()) {
                Log.e(str11, it7.next());
            }
        }
        Job.DefaultImpls.cancel$default(jobLaunch$default, (CancellationException) null, 1, (Object) null);
        return Unit.INSTANCE;
    }

    private final boolean zzk(zzaux zzauxVar, int i, List list) {
        if (zzauxVar == null) {
            String str = zzj;
            if (Log.isLoggable(str, 6)) {
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 39);
                sb.append("Photo sync request failed for favorite ");
                sb.append(i);
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str, it.next());
                }
            }
            return false;
        }
        zzauw zzauwVarZza = zzauxVar.zza();
        Intrinsics.checkNotNullExpressionValue(zzauwVarZza, "getPhotoSyncStatus(...)");
        if (zzauwVarZza != zzauw.SUCCESS) {
            String str2 = zzj;
            if (Log.isLoggable(str2, 6)) {
                Iterator<String> it2 = StringsKt.chunked("Watch responded to photo sync with error ".concat(String.valueOf(zzauwVarZza.name())), 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.e(str2, it2.next());
                }
            }
            return false;
        }
        if (zzauxVar.zzb().zzc() != i) {
            String str3 = zzj;
            if (Log.isLoggable(str3, 6)) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 41);
                sb2.append("FavoriteId does not match for favoriteId ");
                sb2.append(i);
                Iterator<String> it3 = StringsKt.chunked(sb2.toString(), 4064 - str3.length()).iterator();
                while (it3.hasNext()) {
                    Log.e(str3, it3.next());
                }
            }
            return false;
        }
        List listZzc = zzauxVar.zzc();
        Intrinsics.checkNotNullExpressionValue(listZzc, "getPhotoInfoSyncPayloadList(...)");
        List list2 = listZzc;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it4 = list2.iterator();
        while (it4.hasNext()) {
            arrayList.add(((zzaum) it4.next()).zza());
        }
        if (arrayList.containsAll(list) && list.containsAll(arrayList)) {
            return true;
        }
        String str4 = zzj;
        if (Log.isLoggable(str4, 6)) {
            Iterator<String> it5 = StringsKt.chunked("Mismatch between requested missing photos and response payload.", 4064 - str4.length()).iterator();
            while (it5.hasNext()) {
                Log.e(str4, it5.next());
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzijd
    public final void zza(String peerId) {
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        synchronized (this.zzh) {
            try {
                if (this.zzi.getOrDefault(peerId, zzijv.zza) != zzijv.zzb) {
                    Unit unit = Unit.INSTANCE;
                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zze), null, null, new zzika(this, peerId, null), 3, null);
                    return;
                }
                String str = zzj;
                if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                    StringBuilder sb = new StringBuilder(String.valueOf(peerId).length() + 48);
                    sb.append("Photo sync is in progress for watch ");
                    sb.append(peerId);
                    sb.append(", returning.");
                    Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.d(str, it.next());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzijd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(String str, Continuation continuation) {
        zzijx zzijxVar;
        if (continuation instanceof zzijx) {
            zzijxVar = (zzijx) continuation;
            int i = zzijxVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzijxVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzijxVar = new zzijx(this, continuation);
            }
        }
        Object objFirst = zzijxVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzijxVar.zzc;
        zzchj zzchjVarZzb = null;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objFirst);
                Flow data = this.zzb.getData();
                zzijxVar.zzd = str;
                zzijxVar.zzc = 1;
                objFirst = FlowKt.first(data, zzijxVar);
                if (objFirst == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = zzijxVar.zzd;
                ResultKt.throwOnFailure(objFirst);
            }
            zzchjVarZzb = ((zzchn) objFirst).zzb(str, null);
        } catch (IOException e) {
            String str2 = zzj;
            if (Log.isLoggable(str2, 6)) {
                Iterator<String> it = StringsKt.chunked("Exception while reading datastore", 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str2, it.next(), e);
                }
            }
        }
        if (zzchjVarZzb == null) {
            String str3 = zzj;
            if (zzbne.zza() ? Log.isLoggable(str3, 3) : Log.isLoggable(str3, 4)) {
                Iterator<String> it2 = StringsKt.chunked("Photo sync complete status not found for ".concat(String.valueOf(str)), 4064 - str3.length()).iterator();
                while (it2.hasNext()) {
                    Log.d(str3, it2.next());
                }
            }
            return Boxing.boxBoolean(false);
        }
        if (zzchjVarZzb.zza()) {
            String str4 = zzj;
            if (zzbne.zza() ? Log.isLoggable(str4, 3) : Log.isLoggable(str4, 4)) {
                Iterator<String> it3 = StringsKt.chunked(zzijf.zza((byte) 31, str, "Watch ", " has already been synced."), 4064 - str4.length()).iterator();
                while (it3.hasNext()) {
                    Log.d(str4, it3.next());
                }
            }
            return Boxing.boxBoolean(true);
        }
        String str5 = zzj;
        if (zzbne.zza() ? Log.isLoggable(str5, 3) : Log.isLoggable(str5, 4)) {
            Iterator<String> it4 = StringsKt.chunked("Photo sync complete status not complete for ".concat(String.valueOf(str)), 4064 - str5.length()).iterator();
            while (it4.hasNext()) {
                Log.d(str5, it4.next());
            }
        }
        return Boxing.boxBoolean(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzijd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzc(String str, Boolean bool, Continuation continuation) {
        zzijy zzijyVar;
        if (continuation instanceof zzijy) {
            zzijyVar = (zzijy) continuation;
            int i = zzijyVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzijyVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzijyVar = new zzijy(this, continuation);
            }
        }
        Object obj = zzijyVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzijyVar.zzc;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                String str2 = zzj;
                if (Log.isLoggable(str2, zzbne.zza() ? 3 : 4)) {
                    StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 33 + String.valueOf(bool).length());
                    sb.append("Updating photo sync status for ");
                    sb.append(str);
                    sb.append(": ");
                    sb.append(bool);
                    Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                    while (it.hasNext()) {
                        Log.d(str2, it.next());
                    }
                }
                DataStore dataStore = this.zzb;
                zzijz zzijzVar = new zzijz(bool, str, this, null);
                zzijyVar.zzc = 1;
                if (dataStore.updateData(zzijzVar, zzijyVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (IOException e) {
            String str3 = zzj;
            if (Log.isLoggable(str3, 6)) {
                Iterator<String> it2 = StringsKt.chunked("Exception while writing to datastore", 4064 - str3.length()).iterator();
                while (it2.hasNext()) {
                    Log.e(str3, it2.next(), e);
                }
            }
        }
        return Unit.INSTANCE;
    }
}
