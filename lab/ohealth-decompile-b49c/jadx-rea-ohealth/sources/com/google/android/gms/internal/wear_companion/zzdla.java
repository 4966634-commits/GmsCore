package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.esim.EsimDeviceInfo;
import com.google.android.libraries.wear.companion.optin.permissions.PermissionApi;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.channels.SendChannel;

/* loaded from: classes3.dex */
final class zzdla extends SuspendLambda implements Function1 {
    Object zza;
    Object zzb;
    Object zzc;
    Object zzd;
    int zze;
    final /* synthetic */ String zzf;
    final /* synthetic */ zzdlt zzg;
    final /* synthetic */ String zzh;
    final /* synthetic */ EsimDeviceInfo zzi;
    final /* synthetic */ SendChannel zzj;
    final /* synthetic */ Ref.ObjectRef zzk;
    final /* synthetic */ String zzl;
    final /* synthetic */ zzdly zzm;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdla(String str, zzdlt zzdltVar, String str2, EsimDeviceInfo esimDeviceInfo, zzdly zzdlyVar, SendChannel sendChannel, Ref.ObjectRef objectRef, String str3, Continuation continuation) {
        super(1, continuation);
        this.zzf = str;
        this.zzg = zzdltVar;
        this.zzh = str2;
        this.zzi = esimDeviceInfo;
        this.zzm = zzdlyVar;
        this.zzj = sendChannel;
        this.zzk = objectRef;
        this.zzl = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new zzdla(this.zzf, this.zzg, this.zzh, this.zzi, this.zzm, this.zzj, this.zzk, this.zzl, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        return ((zzdla) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x02cd, code lost:
    
        if (r1.zzao(r1, r2, r3, r4, r19) == r6) goto L290;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x03c9, code lost:
    
        if (com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzj.zza(r0, r1, r19) == r6) goto L290;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x03dd, code lost:
    
        if (com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzj.zza(r1, r0, r19) == r6) goto L290;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0418, code lost:
    
        if (com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzj.zza(r0, r1, r19) == r6) goto L290;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00b0, code lost:
    
        if (r0 != r6) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x058e, code lost:
    
        if (r0.zzb(r4, r2, r19) == r6) goto L290;
     */
    /* JADX WARN: Code restructure failed: missing block: B:282:0x073d, code lost:
    
        if (r0.isEmpty() == false) goto L288;
     */
    /* JADX WARN: Code restructure failed: missing block: B:286:0x074c, code lost:
    
        if (com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzj.zza(r2, r1, r19) == r6) goto L290;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0175, code lost:
    
        if (com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzj.zza(r0, r1, r19) == r6) goto L290;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01f7, code lost:
    
        if (com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzj.zza(r0, r1, r19) == r6) goto L290;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x038d A[PHI: r0 r1 r15
  0x038d: PHI (r0v43 java.lang.Object) = (r0v39 java.lang.Object), (r0v51 java.lang.Object) binds: [B:131:0x038b, B:8:0x004a] A[DONT_GENERATE, DONT_INLINE]
  0x038d: PHI (r1v46 java.util.List) = (r1v40 java.util.List), (r1v54 java.util.List) binds: [B:131:0x038b, B:8:0x004a] A[DONT_GENERATE, DONT_INLINE]
  0x038d: PHI (r15v5 com.google.android.gms.internal.wear_companion.zzfee) = 
  (r15v3 com.google.android.gms.internal.wear_companion.zzfee)
  (r15v6 com.google.android.gms.internal.wear_companion.zzfee)
 binds: [B:131:0x038b, B:8:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03f4 A[PHI: r0 r1
  0x03f4: PHI (r0v52 java.util.List) = (r0v42 java.util.List), (r0v59 java.util.List) binds: [B:149:0x03f2, B:7:0x003f] A[DONT_GENERATE, DONT_INLINE]
  0x03f4: PHI (r1v55 java.lang.Object) = (r1v45 java.lang.Object), (r1v63 java.lang.Object) binds: [B:149:0x03f2, B:7:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x06cb  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x04de A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01e0  */
    /* JADX WARN: Type inference failed for: r3v59, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r4v10, types: [T, java.lang.Integer] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        List listListOf;
        Object objZzai;
        String strZzb;
        zzfee zzfeeVarZzag;
        Object objZzh;
        List list;
        zzdlx zzdlxVar;
        List list2;
        Object objZzaa;
        zzdlx zzdlxVar2;
        zzfee zzfeeVar;
        List list3;
        zzfdj zzfdjVar;
        List list4;
        List list5;
        zzdlx zzdlxVar3;
        zzfeg zzfegVarZzb;
        String strZza;
        Object objZzh2;
        Object objZzZ;
        zzfdn zzfdnVar;
        List listEmptyList;
        List list6;
        Iterator it;
        zzfdn zzfdnVar2;
        List list7;
        Collection collectionEmptyList;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.zze) {
            case 0:
                ResultKt.throwOnFailure(obj);
                String str = this.zzf;
                if (str != null) {
                    listListOf = CollectionsKt.listOf(str);
                    strZzb = zzdgx.zzb();
                    if (!zzbne.zza() ? Log.isLoggable(strZzb, 3) : Log.isLoggable(strZzb, 4)) {
                        new StringBuilder(String.valueOf(listListOf).length() + 54);
                        Objects.toString(listListOf);
                        Iterator<String> it2 = StringsKt.chunked("Check download info and activation status for iccids: ".concat(String.valueOf(listListOf)), 4064 - strZzb.length()).iterator();
                        while (it2.hasNext()) {
                            Log.d(strZzb, it2.next());
                        }
                    }
                    zzdlt zzdltVar = this.zzg;
                    zzfeeVarZzag = zzdltVar.zzag(this.zzi, CollectionsKt.toMutableList((Collection) listListOf));
                    zzdlx zzdlxVarZzV = zzdltVar.zzV(this.zzh, zzfeeVarZzag);
                    zzdly zzdlyVar = this.zzm;
                    zzdme zzdmeVar = zzdltVar.zzr;
                    this.zza = listListOf;
                    this.zzb = zzfeeVarZzag;
                    this.zzc = zzdlxVarZzV;
                    this.zze = 2;
                    objZzh = zzdmeVar.zzh(zzdlxVarZzV, zzdlyVar, this);
                    if (objZzh != coroutine_suspended) {
                        list = listListOf;
                        zzdlxVar = zzdlxVarZzV;
                        if (!(objZzh instanceof zzdki)) {
                            String strZzb2 = zzdgx.zzb();
                            if (Log.isLoggable(strZzb2, 6)) {
                                Iterator<String> it3 = StringsKt.chunked("checkProfilesStatus aborted polling due to ODSA failure", 4064 - strZzb2.length()).iterator();
                                while (it3.hasNext()) {
                                    Log.e(strZzb2, it3.next());
                                }
                            }
                            SendChannel sendChannel = this.zzj;
                            zzdki zzdkiVar = zzdki.zza;
                            this.zza = null;
                            this.zzb = null;
                            this.zzc = null;
                            this.zze = 3;
                            break;
                        } else {
                            zzdlt zzdltVar2 = this.zzg;
                            if (zzdltVar2.zzi.zzb() != zzbza.zzb) {
                                String str2 = this.zzh;
                                String strZzb3 = zzdgx.zzb();
                                if (Log.isLoggable(strZzb3, 3)) {
                                    Iterator<String> it4 = StringsKt.chunked("checkProfilesStatus aborted because watch is not connected to bluetooth: ".concat(String.valueOf(str2)), 4064 - strZzb3.length()).iterator();
                                    while (it4.hasNext()) {
                                        Log.d(strZzb3, it4.next());
                                    }
                                }
                                return com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzu.zza;
                            }
                            if (zzdlt.zzC(zzdltVar2)) {
                                this.zza = list;
                                this.zzb = zzfeeVarZzag;
                                this.zzc = zzdlxVar;
                                this.zze = 4;
                                objZzaa = zzdltVar2.zzaa(zzfeeVarZzag, this);
                                if (objZzaa != coroutine_suspended) {
                                    zzdlxVar2 = zzdlxVar;
                                    zzfeeVar = zzfeeVarZzag;
                                    list3 = list;
                                    zzfdjVar = (zzfdj) objZzaa;
                                    if ((zzfdjVar == null ? zzfdjVar.zzf() : null) == zzfeo.SUCCESS) {
                                        list4 = list3;
                                        String strZzb4 = zzdgx.zzb();
                                        if (Log.isLoggable(strZzb4, 6)) {
                                            Integer numBoxInt = zzfdjVar != null ? Boxing.boxInt(zzfdjVar.zzg()) : null;
                                            new StringBuilder(String.valueOf(numBoxInt).length() + 32);
                                            Iterator<String> it5 = StringsKt.chunked("Check download info failed with ".concat(String.valueOf(numBoxInt)), 4064 - strZzb4.length()).iterator();
                                            while (it5.hasNext()) {
                                                Log.e(strZzb4, it5.next());
                                            }
                                        }
                                        zzdlt zzdltVar3 = this.zzg;
                                        zzdltVar3.zzh.zzc(this.zzh);
                                        zzdkr zzdkrVarZzF = zzdlt.zzF(zzdltVar3, zzfdjVar != null ? Boxing.boxInt(zzfdjVar.zzg()) : null);
                                        SendChannel sendChannel2 = this.zzj;
                                        if ((zzdkrVarZzF instanceof zzdkc) || (zzdkrVarZzF instanceof zzdkm)) {
                                            this.zza = null;
                                            this.zzb = null;
                                            this.zzc = null;
                                            this.zze = 7;
                                            break;
                                        }
                                        list5 = list4;
                                        zzdlxVar3 = zzdlxVar2;
                                    } else if (zzfdjVar.zzg() == 3002) {
                                        SendChannel sendChannel3 = this.zzj;
                                        zzdkd zzdkdVar = zzdkd.zza;
                                        this.zza = null;
                                        this.zzb = null;
                                        this.zzc = null;
                                        this.zze = 5;
                                        break;
                                    } else {
                                        if (zzfdjVar.zzc() > 0) {
                                            this.zzk.element = Boxing.boxInt(zzfdjVar.zzc());
                                        }
                                        if (zzfdjVar.zzg() == 1012 && (zzfegVarZzb = zzfdjVar.zzb()) != null) {
                                            zzdlt zzdltVar4 = this.zzg;
                                            String str3 = this.zzh;
                                            SendChannel sendChannel4 = this.zzj;
                                            zzdly zzdlyVar2 = this.zzm;
                                            String strZzb5 = zzfegVarZzb.zzb();
                                            if ((strZzb5 != null && !StringsKt.isBlank(strZzb5)) || ((strZza = zzfegVarZzb.zza()) != null && !StringsKt.isBlank(strZza))) {
                                                List list8 = list3;
                                                if (!(list8 instanceof Collection) || !list8.isEmpty()) {
                                                    Iterator it6 = list8.iterator();
                                                    while (it6.hasNext()) {
                                                        if (Intrinsics.areEqual((String) it6.next(), zzfegVarZzb.zzc())) {
                                                            String strZzb6 = zzdgx.zzb();
                                                            if (Log.isLoggable(strZzb6, 4)) {
                                                                String strZzc = zzfegVarZzb.zzc();
                                                                StringBuilder sb = new StringBuilder(String.valueOf(strZzc).length() + 48);
                                                                sb.append("Profile with iccid ");
                                                                sb.append(strZzc);
                                                                sb.append(" installed, skipping download");
                                                                Iterator<String> it7 = StringsKt.chunked(sb.toString(), 4064 - strZzb6.length()).iterator();
                                                                while (it7.hasNext()) {
                                                                    Log.i(strZzb6, it7.next());
                                                                }
                                                            }
                                                            Unit unit = Unit.INSTANCE;
                                                        }
                                                    }
                                                }
                                                this.zza = list3;
                                                this.zzb = zzfeeVar;
                                                this.zzc = zzdlxVar2;
                                                this.zze = 6;
                                                list4 = list3;
                                                break;
                                            } else {
                                                list4 = list3;
                                                String strZzb7 = zzdgx.zzb();
                                                if (Log.isLoggable(strZzb7, 5)) {
                                                    Iterator<String> it8 = StringsKt.chunked("Missing activation code or SMDP address in download info", 4064 - strZzb7.length()).iterator();
                                                    while (it8.hasNext()) {
                                                        Log.w(strZzb7, it8.next());
                                                    }
                                                }
                                                Unit unit2 = Unit.INSTANCE;
                                            }
                                            list5 = list4;
                                            zzdlxVar3 = zzdlxVar2;
                                        }
                                        list4 = list3;
                                        list5 = list4;
                                        zzdlxVar3 = zzdlxVar2;
                                    }
                                    zzdlt zzdltVar5 = this.zzg;
                                    zzdly zzdlyVar3 = this.zzm;
                                    zzdme zzdmeVar2 = zzdltVar5.zzr;
                                    this.zza = list5;
                                    this.zzb = zzfeeVar;
                                    this.zzc = null;
                                    this.zze = 8;
                                    objZzh2 = zzdmeVar2.zzh(zzdlxVar3, zzdlyVar3, this);
                                    if (objZzh2 != coroutine_suspended) {
                                        if (objZzh2 instanceof zzdki) {
                                            list2 = list5;
                                            zzfeeVarZzag = zzfeeVar;
                                            zzdlt zzdltVar6 = this.zzg;
                                            this.zza = list2;
                                            this.zzb = null;
                                            this.zzc = null;
                                            this.zze = 10;
                                            objZzZ = zzdltVar6.zzZ(zzfeeVarZzag, this);
                                            if (objZzZ != coroutine_suspended) {
                                                zzfdnVar = (zzfdn) objZzZ;
                                                if ((zzfdnVar == null ? zzfdnVar.zzf() : null) == zzfeo.SUCCESS) {
                                                    String strZzb8 = zzdgx.zzb();
                                                    if (Log.isLoggable(strZzb8, 6)) {
                                                        Integer numBoxInt2 = zzfdnVar != null ? Boxing.boxInt(zzfdnVar.zzg()) : null;
                                                        new StringBuilder(String.valueOf(numBoxInt2).length() + 29);
                                                        Iterator<String> it9 = StringsKt.chunked("Check one number failed with ".concat(String.valueOf(numBoxInt2)), 4064 - strZzb8.length()).iterator();
                                                        while (it9.hasNext()) {
                                                            Log.e(strZzb8, it9.next());
                                                        }
                                                    }
                                                    zzdkr zzdkrVarZzF2 = zzdlt.zzF(this.zzg, zzfdnVar != null ? Boxing.boxInt(zzfdnVar.zzg()) : null);
                                                    SendChannel sendChannel5 = this.zzj;
                                                    if (!(zzdkrVarZzF2 instanceof zzdkc) && !(zzdkrVarZzF2 instanceof zzdkm) && !(zzdkrVarZzF2 instanceof zzdkb)) {
                                                        break;
                                                    } else {
                                                        this.zza = null;
                                                        this.zze = 14;
                                                        break;
                                                    }
                                                    return com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzu.zza;
                                                }
                                                if (zzfdnVar.zzg() == 3002) {
                                                    SendChannel sendChannel6 = this.zzj;
                                                    zzdkd zzdkdVar2 = zzdkd.zza;
                                                    this.zza = null;
                                                    this.zze = 11;
                                                    break;
                                                } else {
                                                    if (zzfdnVar.zzd() > 0) {
                                                        this.zzk.element = Boxing.boxInt(zzfdnVar.zzd());
                                                    }
                                                    List<zzfea> listZzb = zzfdnVar.zzb();
                                                    if (listZzb != null) {
                                                        ArrayList arrayList = new ArrayList();
                                                        for (Object obj2 : listZzb) {
                                                            if (((zzfea) obj2).zzj() != zzfet.NOT_SUBSCRIBED) {
                                                                arrayList.add(obj2);
                                                            }
                                                        }
                                                        listEmptyList = arrayList;
                                                    } else {
                                                        listEmptyList = CollectionsKt.emptyList();
                                                    }
                                                    String strZzb9 = zzdgx.zzb();
                                                    if (zzbne.zza() ? Log.isLoggable(strZzb9, 3) : Log.isLoggable(strZzb9, 4)) {
                                                        new StringBuilder(String.valueOf(listEmptyList).length() + 39);
                                                        Objects.toString(listEmptyList);
                                                        Iterator<String> it10 = StringsKt.chunked("Check activation status succeeded with ".concat(String.valueOf(listEmptyList)), 4064 - strZzb9.length()).iterator();
                                                        while (it10.hasNext()) {
                                                            Log.d(strZzb9, it10.next());
                                                        }
                                                    }
                                                    list6 = list2;
                                                    it = listEmptyList.iterator();
                                                    while (true) {
                                                        if (it.hasNext()) {
                                                            zzdlt zzdltVar7 = this.zzg;
                                                            if (zzdltVar7.zzl.isPermissionGranted(PermissionApi.PermissionType.PHONE)) {
                                                                ArrayList arrayList2 = new ArrayList();
                                                                for (Object obj3 : listEmptyList) {
                                                                    zzfea zzfeaVar = (zzfea) obj3;
                                                                    Intrinsics.checkNotNull(zzfeaVar);
                                                                    if (zzfeaVar.zzj() != zzfet.DEACTIVATED || zzfeaVar.zzi() != zzfev.NO_REUSE) {
                                                                        arrayList2.add(obj3);
                                                                    }
                                                                }
                                                                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                                                                Iterator it11 = arrayList2.iterator();
                                                                while (it11.hasNext()) {
                                                                    arrayList3.add(((zzfea) it11.next()).zzh());
                                                                }
                                                                Set set = CollectionsKt.toSet(arrayList3);
                                                                zzdmf zzdmfVar = zzdltVar7.zzn;
                                                                String str4 = this.zzl;
                                                                this.zza = list6;
                                                                this.zzb = zzfdnVar;
                                                                this.zzc = null;
                                                                this.zzd = null;
                                                                this.zze = 13;
                                                                break;
                                                            } else {
                                                                String strZzb10 = zzdgx.zzb();
                                                                if (zzbne.zza() ? Log.isLoggable(strZzb10, 3) : Log.isLoggable(strZzb10, 4)) {
                                                                    Iterator<String> it12 = StringsKt.chunked("Read phone permission is not granted, skipping NonPrimaryIccidsChannel update", 4064 - strZzb10.length()).iterator();
                                                                    while (it12.hasNext()) {
                                                                        Log.d(strZzb10, it12.next());
                                                                    }
                                                                }
                                                            }
                                                            zzfdnVar2 = zzfdnVar;
                                                            list7 = list6;
                                                            break;
                                                        } else {
                                                            zzfea zzfeaVar2 = (zzfea) it.next();
                                                            zzdlt zzdltVar8 = this.zzg;
                                                            Intrinsics.checkNotNull(zzfeaVar2);
                                                            SendChannel sendChannel7 = this.zzj;
                                                            this.zza = list6;
                                                            this.zzb = zzfdnVar;
                                                            this.zzc = listEmptyList;
                                                            this.zzd = it;
                                                            this.zze = 12;
                                                            if (zzdltVar8.zzab(zzfeaVar2, sendChannel7, this) == coroutine_suspended) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            String strZzb11 = zzdgx.zzb();
                                            if (Log.isLoggable(strZzb11, 6)) {
                                                Iterator<String> it13 = StringsKt.chunked("checkProfilesStatus aborted polling due to ODSA failure", 4064 - strZzb11.length()).iterator();
                                                while (it13.hasNext()) {
                                                    Log.e(strZzb11, it13.next());
                                                }
                                            }
                                            SendChannel sendChannel8 = this.zzj;
                                            zzdki zzdkiVar2 = zzdki.zza;
                                            this.zza = null;
                                            this.zzb = null;
                                            this.zze = 9;
                                            break;
                                        }
                                    }
                                }
                            } else {
                                list2 = list;
                                zzdlt zzdltVar62 = this.zzg;
                                this.zza = list2;
                                this.zzb = null;
                                this.zzc = null;
                                this.zze = 10;
                                objZzZ = zzdltVar62.zzZ(zzfeeVarZzag, this);
                                if (objZzZ != coroutine_suspended) {
                                }
                            }
                        }
                    }
                    return coroutine_suspended;
                }
                zzdlt zzdltVar9 = this.zzg;
                String str5 = this.zzh;
                this.zze = 1;
                objZzai = zzdltVar9.zzai(str5, this);
                break;
            case 1:
                ResultKt.throwOnFailure(obj);
                objZzai = obj;
                listListOf = (List) objZzai;
                strZzb = zzdgx.zzb();
                if (!zzbne.zza() ? Log.isLoggable(strZzb, 3) : Log.isLoggable(strZzb, 4)) {
                }
                zzdlt zzdltVar10 = this.zzg;
                zzfeeVarZzag = zzdltVar10.zzag(this.zzi, CollectionsKt.toMutableList((Collection) listListOf));
                zzdlx zzdlxVarZzV2 = zzdltVar10.zzV(this.zzh, zzfeeVarZzag);
                zzdly zzdlyVar4 = this.zzm;
                zzdme zzdmeVar3 = zzdltVar10.zzr;
                this.zza = listListOf;
                this.zzb = zzfeeVarZzag;
                this.zzc = zzdlxVarZzV2;
                this.zze = 2;
                objZzh = zzdmeVar3.zzh(zzdlxVarZzV2, zzdlyVar4, this);
                if (objZzh != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 2:
                zzdlxVar = (zzdlx) this.zzc;
                zzfee zzfeeVar2 = (zzfee) this.zzb;
                List list9 = (List) this.zza;
                ResultKt.throwOnFailure(obj);
                list = list9;
                zzfeeVarZzag = zzfeeVar2;
                objZzh = obj;
                if (!(objZzh instanceof zzdki)) {
                }
                break;
            case 3:
            case 5:
            case 7:
            case 9:
            case 11:
            default:
                ResultKt.throwOnFailure(obj);
                return com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzu.zza;
            case 4:
                zzdlx zzdlxVar4 = (zzdlx) this.zzc;
                zzfee zzfeeVar3 = (zzfee) this.zzb;
                List list10 = (List) this.zza;
                ResultKt.throwOnFailure(obj);
                zzdlxVar2 = zzdlxVar4;
                zzfeeVar = zzfeeVar3;
                list3 = list10;
                objZzaa = obj;
                zzfdjVar = (zzfdj) objZzaa;
                if ((zzfdjVar == null ? zzfdjVar.zzf() : null) == zzfeo.SUCCESS) {
                }
                zzdlt zzdltVar52 = this.zzg;
                zzdly zzdlyVar32 = this.zzm;
                zzdme zzdmeVar22 = zzdltVar52.zzr;
                this.zza = list5;
                this.zzb = zzfeeVar;
                this.zzc = null;
                this.zze = 8;
                objZzh2 = zzdmeVar22.zzh(zzdlxVar3, zzdlyVar32, this);
                if (objZzh2 != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 6:
                zzdlxVar3 = (zzdlx) this.zzc;
                zzfee zzfeeVar4 = (zzfee) this.zzb;
                List list11 = (List) this.zza;
                ResultKt.throwOnFailure(obj);
                zzfeeVar = zzfeeVar4;
                list5 = list11;
                zzdlt zzdltVar522 = this.zzg;
                zzdly zzdlyVar322 = this.zzm;
                zzdme zzdmeVar222 = zzdltVar522.zzr;
                this.zza = list5;
                this.zzb = zzfeeVar;
                this.zzc = null;
                this.zze = 8;
                objZzh2 = zzdmeVar222.zzh(zzdlxVar3, zzdlyVar322, this);
                if (objZzh2 != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 8:
                zzfee zzfeeVar5 = (zzfee) this.zzb;
                list5 = (List) this.zza;
                ResultKt.throwOnFailure(obj);
                zzfeeVar = zzfeeVar5;
                objZzh2 = obj;
                if (objZzh2 instanceof zzdki) {
                }
                break;
            case 10:
                list2 = (List) this.zza;
                ResultKt.throwOnFailure(obj);
                objZzZ = obj;
                zzfdnVar = (zzfdn) objZzZ;
                if ((zzfdnVar == null ? zzfdnVar.zzf() : null) == zzfeo.SUCCESS) {
                }
                break;
            case 12:
                it = (Iterator) this.zzd;
                List list12 = (List) this.zzc;
                zzfdn zzfdnVar3 = (zzfdn) this.zzb;
                list6 = (List) this.zza;
                ResultKt.throwOnFailure(obj);
                listEmptyList = list12;
                zzfdnVar = zzfdnVar3;
                while (true) {
                    if (it.hasNext()) {
                    }
                }
                return coroutine_suspended;
            case 13:
                zzfdnVar2 = (zzfdn) this.zzb;
                list7 = (List) this.zza;
                ResultKt.throwOnFailure(obj);
                List<zzfea> listZzb2 = zzfdnVar2.zzb();
                if (listZzb2 != null) {
                    collectionEmptyList = new ArrayList();
                    for (Object obj4 : listZzb2) {
                        if (((zzfea) obj4).zzj() == zzfet.ACTIVATING) {
                            collectionEmptyList.add(obj4);
                        }
                    }
                } else {
                    collectionEmptyList = CollectionsKt.emptyList();
                }
                String strZzb12 = zzdgx.zzb();
                if (zzbne.zza() ? Log.isLoggable(strZzb12, 3) : Log.isLoggable(strZzb12, 4)) {
                    new StringBuilder(String.valueOf(collectionEmptyList).length() + 24);
                    Objects.toString(collectionEmptyList);
                    Iterator<String> it14 = StringsKt.chunked("Activating status list: ".concat(String.valueOf(collectionEmptyList)), 4064 - strZzb12.length()).iterator();
                    while (it14.hasNext()) {
                        Log.d(strZzb12, it14.next());
                    }
                }
                if (!collectionEmptyList.isEmpty()) {
                    Ref.ObjectRef objectRef = this.zzk;
                    Integer num = (Integer) objectRef.element;
                    if (num != null) {
                        int iIntValue = num.intValue();
                        String strZzb13 = zzdgx.zzb();
                        if (zzbne.zza() ? Log.isLoggable(strZzb13, 3) : Log.isLoggable(strZzb13, 4)) {
                            T t = objectRef.element;
                            new StringBuilder(String.valueOf(t).length() + 35);
                            Objects.toString(t);
                            Iterator<String> it15 = StringsKt.chunked("Restart with new polling interval: ".concat(String.valueOf(t)), 4064 - strZzb13.length()).iterator();
                            while (it15.hasNext()) {
                                Log.d(strZzb13, it15.next());
                            }
                        }
                        return new com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzw(new com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzs(TimeUnit.MINUTES.toSeconds(iIntValue), null));
                    }
                } else if (zzfdnVar2.zzg() != 1013) {
                    list2 = list7;
                    break;
                } else {
                    String strZzb14 = zzdgx.zzb();
                    if (zzbne.zza() ? Log.isLoggable(strZzb14, 3) : Log.isLoggable(strZzb14, 4)) {
                        Iterator<String> it16 = StringsKt.chunked("CheckOneNumber: Not subscribed", 4064 - strZzb14.length()).iterator();
                        while (it16.hasNext()) {
                            Log.d(strZzb14, it16.next());
                        }
                    }
                }
                return com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzv.zza;
        }
    }
}
