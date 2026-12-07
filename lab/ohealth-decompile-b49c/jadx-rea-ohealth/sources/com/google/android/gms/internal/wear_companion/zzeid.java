package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.init.configuration.MediaBridgingConfiguration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* loaded from: classes3.dex */
public final class zzeid {
    public static final zzeid zza = new zzeid();

    private zzeid() {
    }

    private final boolean zze(zzyl zzylVar, zzejq zzejqVar, MediaBridgingConfiguration mediaBridgingConfiguration) {
        return zzylVar.zzy() || CollectionsKt.contains(mediaBridgingConfiguration.getForceBridgeWearMediaBundlePackages(), zzejqVar.zza());
    }

    private final List zzf(zzxy zzxyVar, List list) {
        List<zzeih> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (zzeih zzeihVar : list2) {
            Integer numZzc = null;
            String strZza = zzxyVar.zza() ? zzeihVar.zza() : null;
            String strZzb = zzxyVar.zzb() ? zzeihVar.zzb() : null;
            if (zzxyVar.zzc()) {
                numZzc = zzeihVar.zzc();
            }
            arrayList.add(new zzeih(strZza, strZzb, numZzc));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzg(zzvr zzvrVar, zzejp zzejpVar, Continuation continuation) {
        zzeia zzeiaVar;
        String strZza;
        String strZzb;
        String strZzd;
        zzjiq zzjiqVarZze;
        zzvr zzvrVar2;
        String str;
        zzedv zzedvVar;
        zzedv zzedvVar2;
        zztn zztnVar;
        zzjiq zzjiqVar;
        zzvr zzvrVar3;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        zzjiq zzjiqVar2;
        zzejp zzejpVar2;
        zzedv zzedvVar3;
        zzejp zzejpVar3 = zzejpVar;
        if (continuation instanceof zzeia) {
            zzeiaVar = (zzeia) continuation;
            int i = zzeiaVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzeiaVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzeiaVar = new zzeia(this, continuation);
            }
        }
        Object obj = zzeiaVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzeiaVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            strZza = zzvrVar.zza() ? zzejpVar3.zza() : null;
            strZzb = zzvrVar.zzb() ? zzejpVar3.zzb() : null;
            String strZzc = zzvrVar.zzc() ? zzejpVar3.zzc() : null;
            strZzd = zzvrVar.zzd() ? zzejpVar3.zzd() : null;
            zzjiqVarZze = zzvrVar.zze() ? zzejpVar3.zze() : null;
            if (zzvrVar.zzg()) {
                zzvrVar2 = zzvrVar;
                zzeiaVar.zze = zzvrVar2;
                zzeiaVar.zza = zzejpVar3;
                zzeiaVar.zzf = strZza;
                zzeiaVar.zzg = strZzb;
                zzeiaVar.zzh = strZzc;
                zzeiaVar.zzi = strZzd;
                zzeiaVar.zzj = zzjiqVarZze;
                zzeiaVar.zzd = 1;
                Object objZzg = zzejpVar3.zzg(zzeiaVar);
                if (objZzg != coroutine_suspended) {
                    str = strZzc;
                    obj = objZzg;
                }
                return coroutine_suspended;
            }
            zzvrVar2 = zzvrVar;
            str = strZzc;
            zzedvVar = null;
            if (zzvrVar2.zzi()) {
                zzedvVar2 = zzedvVar;
                zztnVar = null;
                zzjiqVar = zzjiqVarZze;
                zzvrVar3 = zzvrVar2;
                str2 = str;
                str3 = strZzb;
                return new zzehu(strZza, str3, str2, strZzd, zzjiqVar, zzvrVar3.zzj() ? zzejpVar3.zzf() : null, zzedvVar2, zztnVar);
            }
            zzeiaVar.zze = zzvrVar2;
            zzeiaVar.zza = zzejpVar3;
            zzeiaVar.zzf = strZza;
            zzeiaVar.zzg = strZzb;
            zzeiaVar.zzh = str;
            zzeiaVar.zzi = strZzd;
            zzeiaVar.zzj = zzjiqVarZze;
            zzeiaVar.zzk = zzedvVar;
            zzeiaVar.zzd = 2;
            Object objZzh = zzejpVar3.zzh(zzeiaVar);
            if (objZzh != coroutine_suspended) {
                str4 = str;
                str5 = strZzb;
                str6 = strZza;
                zzjiqVar2 = zzjiqVarZze;
                zzejpVar2 = zzejpVar3;
                zzedvVar3 = zzedvVar;
                obj = objZzh;
                zzvrVar3 = zzvrVar2;
                zzedvVar2 = zzedvVar3;
                zztnVar = (zztn) obj;
                zzjiqVar = zzjiqVar2;
                str2 = str4;
                str3 = str5;
                zzejpVar3 = zzejpVar2;
                strZza = str6;
                return new zzehu(strZza, str3, str2, strZzd, zzjiqVar, zzvrVar3.zzj() ? zzejpVar3.zzf() : null, zzedvVar2, zztnVar);
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzedvVar3 = zzeiaVar.zzk;
            zzjiqVar2 = zzeiaVar.zzj;
            strZzd = zzeiaVar.zzi;
            str4 = zzeiaVar.zzh;
            str5 = zzeiaVar.zzg;
            str6 = zzeiaVar.zzf;
            zzejpVar2 = (zzejp) zzeiaVar.zza;
            zzvrVar3 = zzeiaVar.zze;
            ResultKt.throwOnFailure(obj);
            zzedvVar2 = zzedvVar3;
            zztnVar = (zztn) obj;
            zzjiqVar = zzjiqVar2;
            str2 = str4;
            str3 = str5;
            zzejpVar3 = zzejpVar2;
            strZza = str6;
            return new zzehu(strZza, str3, str2, strZzd, zzjiqVar, zzvrVar3.zzj() ? zzejpVar3.zzf() : null, zzedvVar2, zztnVar);
        }
        zzjiq zzjiqVar3 = zzeiaVar.zzj;
        strZzd = zzeiaVar.zzi;
        str = zzeiaVar.zzh;
        strZzb = zzeiaVar.zzg;
        strZza = zzeiaVar.zzf;
        zzejp zzejpVar4 = (zzejp) zzeiaVar.zza;
        zzvrVar2 = zzeiaVar.zze;
        ResultKt.throwOnFailure(obj);
        zzjiqVarZze = zzjiqVar3;
        zzejpVar3 = zzejpVar4;
        zzedvVar = (zzedv) obj;
        if (zzvrVar2.zzi()) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b4, code lost:
    
        r10 = null;
        r4 = r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00a3 -> B:32:0x00a9). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzh(zzxc zzxcVar, List list, Continuation continuation) {
        zzeib zzeibVar;
        Collection arrayList;
        zzxc zzxcVar2;
        Iterator it;
        zzejp zzejpVarZzc;
        if (continuation instanceof zzeib) {
            zzeibVar = (zzeib) continuation;
            int i = zzeibVar.zzf;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzeibVar.zzf = i - Integer.MIN_VALUE;
            } else {
                zzeibVar = new zzeib(this, continuation);
            }
        }
        Object obj = zzeibVar.zzd;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzeibVar.zzf;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            List list2 = list;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            zzxcVar2 = zzxcVar;
            it = list2.iterator();
            if (!it.hasNext()) {
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            arrayList = (Collection) zzeibVar.zzc;
            Boolean bool = zzeibVar.zzi;
            Boolean bool2 = zzeibVar.zzh;
            it = (Iterator) zzeibVar.zzb;
            Collection collection = (Collection) zzeibVar.zza;
            zzxc zzxcVar3 = zzeibVar.zzg;
            ResultKt.throwOnFailure(obj);
            Boolean bool3 = bool;
            zzehu zzehuVar = (zzehu) obj;
            zzxcVar2 = zzxcVar3;
            Boolean boolZzb = bool2;
            Boolean boolZza = bool3;
            arrayList.add(new zzeif(boolZza, boolZzb, zzehuVar));
            arrayList = collection;
            if (!it.hasNext()) {
                zzejr zzejrVar = (zzejr) it.next();
                boolZza = zzxcVar2.zza() ? zzejrVar.zza() : null;
                boolZzb = zzxcVar2.zzb() ? zzejrVar.zzb() : null;
                zzvr zzvrVarZza = zzxf.zza(zzxcVar2);
                if (zzvrVarZza == null || (zzejpVarZzc = zzejrVar.zzc()) == null) {
                    zzehuVar = null;
                    collection = arrayList;
                    arrayList.add(new zzeif(boolZza, boolZzb, zzehuVar));
                    arrayList = collection;
                    if (!it.hasNext()) {
                        return (List) arrayList;
                    }
                } else {
                    zzeid zzeidVar = zza;
                    zzeibVar.zzg = zzxcVar2;
                    zzeibVar.zza = arrayList;
                    zzeibVar.zzb = it;
                    zzeibVar.zzh = boolZzb;
                    zzeibVar.zzi = boolZza;
                    zzeibVar.zzc = arrayList;
                    zzeibVar.zzf = 1;
                    Object objZzg = zzeidVar.zzg(zzvrVarZza, zzejpVarZzc, zzeibVar);
                    if (objZzg == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Boolean bool4 = boolZzb;
                    zzxcVar3 = zzxcVar2;
                    obj = objZzg;
                    bool = boolZza;
                    bool2 = bool4;
                    collection = arrayList;
                    Boolean bool32 = bool;
                    zzehu zzehuVar2 = (zzehu) obj;
                    zzxcVar2 = zzxcVar3;
                    Boolean boolZzb2 = bool2;
                    Boolean boolZza2 = bool32;
                    arrayList.add(new zzeif(boolZza2, boolZzb2, zzehuVar2));
                    arrayList = collection;
                    if (!it.hasNext()) {
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00ab -> B:34:0x00b1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00bc -> B:37:0x00be). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzi(zztt zzttVar, List list, Continuation continuation) {
        zzehz zzehzVar;
        Collection arrayList;
        zztt zzttVar2;
        Iterator it;
        if (continuation instanceof zzehz) {
            zzehzVar = (zzehz) continuation;
            int i = zzehzVar.zzf;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzehzVar.zzf = i - Integer.MIN_VALUE;
            } else {
                zzehzVar = new zzehz(this, continuation);
            }
        }
        Object obj = zzehzVar.zzd;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzehzVar.zzf;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            List list2 = list;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            zzttVar2 = zzttVar;
            it = list2.iterator();
            if (!it.hasNext()) {
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            arrayList = (Collection) zzehzVar.zzc;
            Boolean bool = zzehzVar.zzj;
            String str = zzehzVar.zzi;
            String str2 = zzehzVar.zzh;
            it = (Iterator) zzehzVar.zzb;
            Collection collection = (Collection) zzehzVar.zza;
            zztt zzttVar3 = zzehzVar.zzg;
            ResultKt.throwOnFailure(obj);
            String str3 = str2;
            zzedv zzedvVar = (zzedv) obj;
            zzttVar2 = zzttVar3;
            String strZzc = str3;
            String str4 = str;
            Boolean boolZza = bool;
            String str5 = str4;
            arrayList.add(new zzehq(boolZza, str5, strZzc, zzedvVar));
            arrayList = collection;
            if (!it.hasNext()) {
                zzejo zzejoVar = (zzejo) it.next();
                zzedvVar = null;
                boolZza = zzttVar2.zza() ? zzejoVar.zza() : null;
                String strZzb = zzttVar2.zzb() ? zzejoVar.zzb() : null;
                strZzc = zzttVar2.zzc() ? zzejoVar.zzc() : null;
                if (zzttVar2.zzd()) {
                    zzehzVar.zzg = zzttVar2;
                    zzehzVar.zza = arrayList;
                    zzehzVar.zzb = it;
                    zzehzVar.zzh = strZzc;
                    zzehzVar.zzi = strZzb;
                    zzehzVar.zzj = boolZza;
                    zzehzVar.zzc = arrayList;
                    zzehzVar.zzf = 1;
                    Object objZzd = zzejoVar.zzd(zzehzVar);
                    if (objZzd == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str2 = strZzc;
                    zzttVar3 = zzttVar2;
                    obj = objZzd;
                    bool = boolZza;
                    str = strZzb;
                    collection = arrayList;
                    String str32 = str2;
                    zzedv zzedvVar2 = (zzedv) obj;
                    zzttVar2 = zzttVar3;
                    String strZzc2 = str32;
                    String str42 = str;
                    Boolean boolZza2 = bool;
                    String str52 = str42;
                    arrayList.add(new zzehq(boolZza2, str52, strZzc2, zzedvVar2));
                    arrayList = collection;
                    if (!it.hasNext()) {
                        return (List) arrayList;
                    }
                } else {
                    str52 = strZzb;
                    collection = arrayList;
                    arrayList.add(new zzehq(boolZza2, str52, strZzc2, zzedvVar2));
                    arrayList = collection;
                    if (!it.hasNext()) {
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x04ed  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x050d  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0516  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x051d  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0525  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0534  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x053c  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0543  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x054b  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x058b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(zzyl zzylVar, zzejq zzejqVar, MediaBridgingConfiguration mediaBridgingConfiguration, Continuation continuation) {
        zzeic zzeicVar;
        String strZzb;
        String strZza;
        zztk zztkVarZzh;
        String str;
        String str2;
        String str3;
        zztk zztkVar;
        zzyl zzylVar2;
        MediaBridgingConfiguration mediaBridgingConfiguration2;
        zzejq zzejqVar2;
        zzedv zzedvVar;
        String str4;
        zzedv zzedvVar2;
        zzyl zzylVar3;
        zzedv zzedvVar3;
        String str5;
        String str6;
        zztk zztkVar2;
        zzub zzubVarZzi;
        Boolean boolZzj;
        zzwr zzwrVarZzk;
        zzwo zzwoVarZzl;
        Float fZzm;
        Object obj;
        zzwu zzwuVarZzn;
        Integer numZzo;
        zzwu zzwuVar;
        zzvr zzvrVarZza;
        zzub zzubVar;
        String str7;
        Boolean bool;
        zztk zztkVar3;
        zzwu zzwuVar2;
        Integer num;
        zzyl zzylVar4;
        zzedv zzedvVar4;
        zzedv zzedvVar5;
        zzehu zzehuVar;
        zzwo zzwoVar;
        zzwr zzwrVar;
        Float f;
        zzejp zzejpVarZzp;
        Object obj2;
        zzub zzubVar2;
        zzwu zzwuVar3;
        zztk zztkVar4;
        zzedv zzedvVar6;
        Object obj3;
        String str8;
        Integer num2;
        zzedv zzedvVar7;
        Boolean bool2;
        Float f2;
        zzxc zzxcVarZzb;
        Boolean bool3;
        zztk zztkVar5;
        zzedv zzedvVar8;
        zzub zzubVar3;
        String str9;
        zzedv zzedvVar9;
        List list;
        List listZzq;
        Object obj4;
        MediaBridgingConfiguration mediaBridgingConfiguration3;
        zzwr zzwrVar2;
        zzedv zzedvVar10;
        String str10;
        Float f3;
        zzwo zzwoVar2;
        zzub zzubVar4;
        Integer num3;
        zzedv zzedvVar11;
        Object obj5;
        zztt zzttVarZzc;
        zzub zzubVar5;
        zzedv zzedvVar12;
        Float f4;
        zzwo zzwoVar3;
        zzwr zzwrVar3;
        zztk zztkVar6;
        Boolean bool4;
        List list2;
        zzehu zzehuVar2;
        Integer num4;
        zzwu zzwuVar4;
        List list3;
        String str11;
        zzedv zzedvVar13;
        String str12;
        String str13;
        List listZzr;
        Object objZzi;
        zzyl zzylVar5;
        zzejq zzejqVar3;
        zzwo zzwoVar4;
        String str14;
        Boolean bool5;
        zzedv zzedvVar14;
        MediaBridgingConfiguration mediaBridgingConfiguration4;
        zztk zztkVar7;
        Integer num5;
        zzub zzubVar6;
        zzehu zzehuVar3;
        zzedv zzedvVar15;
        zzwu zzwuVar5;
        zzwx zzwxVarZzd;
        zzehy zzehyVar;
        zzuy zzuyVarZzf;
        zzehs zzehsVar;
        zzehs zzehsVarZzL;
        List listZzx;
        zzehy zzehyVarZzK;
        if (continuation instanceof zzeic) {
            zzeicVar = (zzeic) continuation;
            int i = zzeicVar.zze;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzeicVar.zze = i - Integer.MIN_VALUE;
            } else {
                zzeicVar = new zzeic(this, continuation);
            }
        }
        Object obj6 = zzeicVar.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzeicVar.zze;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj6);
            strZzb = zzylVar.zza() ? zzejqVar.zzb() : null;
            strZza = zzylVar.zzb() ? zzejqVar.zza() : null;
            zztkVarZzh = zzylVar.zzc() ? zzejqVar.zzh() : null;
            String strZze = zzylVar.zzd() ? zzejqVar.zze() : null;
            if (zzylVar.zze()) {
                zzeicVar.zzf = zzylVar;
                zzeicVar.zza = zzejqVar;
                zzeicVar.zzg = mediaBridgingConfiguration;
                zzeicVar.zzh = strZzb;
                zzeicVar.zzi = strZza;
                zzeicVar.zzj = zztkVarZzh;
                zzeicVar.zzk = strZze;
                zzeicVar.zze = 1;
                Object objZzf = zzejqVar.zzf(zzeicVar);
                if (objZzf != coroutine_suspended) {
                    zzejqVar2 = zzejqVar;
                    str4 = strZze;
                    obj6 = objZzf;
                    zzylVar2 = zzylVar;
                    mediaBridgingConfiguration2 = mediaBridgingConfiguration;
                }
                return coroutine_suspended;
            }
            zztk zztkVar8 = zztkVarZzh;
            str = strZze;
            str2 = strZzb;
            str3 = strZza;
            zztkVar = zztkVar8;
            zzylVar2 = zzylVar;
            mediaBridgingConfiguration2 = mediaBridgingConfiguration;
            zzejqVar2 = zzejqVar;
            zzedvVar = null;
            if (zzylVar2.zzg()) {
                zzedvVar2 = zzedvVar;
                zzylVar3 = zzylVar2;
                zzedvVar3 = null;
                str6 = str;
                zztkVar2 = zztkVar;
                if (zzylVar3.zzh()) {
                }
                if (zzylVar3.zzi()) {
                }
                if (zzylVar3.zzj()) {
                }
                if (zzylVar3.zzk()) {
                }
                if (zzylVar3.zzl()) {
                }
                if (zzylVar3.zzz()) {
                }
                if (zzylVar3.zzo()) {
                }
                zzwuVar = zzwuVarZzn;
                zzvrVarZza = zzyo.zza(zzylVar3);
                if (zzvrVarZza != null) {
                }
                Float f5 = fZzm;
                zzubVar = zzubVarZzi;
                str7 = str6;
                bool = boolZzj;
                zztkVar3 = zztkVar2;
                Integer num6 = numZzo;
                zzwuVar2 = zzwuVar;
                num = num6;
                zzylVar4 = zzylVar3;
                zzedvVar4 = zzedvVar3;
                zzedvVar5 = zzedvVar2;
                zzehuVar = null;
                zzwoVar = zzwoVarZzl;
                zzwrVar = zzwrVarZzk;
                f = f5;
                zzxcVarZzb = zzyo.zzb(zzylVar4);
                if (zzxcVarZzb != null) {
                }
                zzedv zzedvVar16 = zzedvVar4;
                bool3 = bool;
                zztkVar5 = zztkVar3;
                zzedvVar8 = zzedvVar5;
                zzubVar3 = zzubVar;
                str9 = str7;
                zzedvVar9 = zzedvVar16;
                list = null;
                zzttVarZzc = zzyo.zzc(zzylVar4);
                if (zzttVarZzc != null) {
                }
                zzubVar5 = zzubVar3;
                zzedvVar12 = zzedvVar9;
                f4 = f;
                zzwoVar3 = zzwoVar;
                zzwrVar3 = zzwrVar;
                zztkVar6 = zztkVar5;
                bool4 = bool3;
                list2 = list;
                zzehuVar2 = zzehuVar;
                num4 = num;
                zzwuVar4 = zzwuVar2;
                list3 = null;
                str11 = str2;
                zzedvVar13 = zzedvVar8;
                str12 = str3;
                str13 = str9;
                zzwxVarZzd = zzyo.zzd(zzylVar4);
                if (zzwxVarZzd == null) {
                }
                if (zzylVar4.zzr()) {
                }
                if (zzylVar4.zzu()) {
                }
                if (zzylVar4.zzx()) {
                }
                if (zze(zzylVar4, zzejqVar2, mediaBridgingConfiguration2)) {
                }
                zzxy zzxyVarZze = zzyo.zze(zzylVar4);
                if (zzxyVarZze == null) {
                }
                if (zzylVar4.zzA()) {
                }
                zzuyVarZzf = zzyo.zzf(zzylVar4);
                if (zzuyVarZzf == null) {
                }
                return new zzehw(str11, str12, zztkVar6, str13, zzedvVar13, zzedvVar12, zzubVar5, bool4, zzwrVar3, zzwoVar3, f4, zzwuVar4, num4, zzehuVar2, list2, list3, zzehyVar, boolZzt, boolZzu, boolZzv, zzvhVarZzw, listZzf, boolZzy, zzehsVar);
            }
            zzeicVar.zzf = zzylVar2;
            zzeicVar.zza = zzejqVar2;
            zzeicVar.zzg = mediaBridgingConfiguration2;
            zzeicVar.zzh = str2;
            zzeicVar.zzi = str3;
            zzeicVar.zzj = zztkVar;
            zzeicVar.zzk = str;
            zzeicVar.zzl = zzedvVar;
            zzeicVar.zze = 2;
            Object objZzg = zzejqVar2.zzg(zzeicVar);
            if (objZzg != coroutine_suspended) {
                str5 = str2;
                obj6 = objZzg;
                zzedvVar2 = zzedvVar;
                zzylVar3 = zzylVar2;
                zzedvVar3 = (zzedv) obj6;
                str2 = str5;
                str6 = str;
                zztkVar2 = zztkVar;
                if (zzylVar3.zzh()) {
                }
                if (zzylVar3.zzi()) {
                }
                if (zzylVar3.zzj()) {
                }
                if (zzylVar3.zzk()) {
                }
                if (zzylVar3.zzl()) {
                }
                if (zzylVar3.zzz()) {
                }
                if (zzylVar3.zzo()) {
                }
                zzwuVar = zzwuVarZzn;
                zzvrVarZza = zzyo.zza(zzylVar3);
                if (zzvrVarZza != null) {
                }
                Float f52 = fZzm;
                zzubVar = zzubVarZzi;
                str7 = str6;
                bool = boolZzj;
                zztkVar3 = zztkVar2;
                Integer num62 = numZzo;
                zzwuVar2 = zzwuVar;
                num = num62;
                zzylVar4 = zzylVar3;
                zzedvVar4 = zzedvVar3;
                zzedvVar5 = zzedvVar2;
                zzehuVar = null;
                zzwoVar = zzwoVarZzl;
                zzwrVar = zzwrVarZzk;
                f = f52;
                zzxcVarZzb = zzyo.zzb(zzylVar4);
                if (zzxcVarZzb != null) {
                }
                zzedv zzedvVar162 = zzedvVar4;
                bool3 = bool;
                zztkVar5 = zztkVar3;
                zzedvVar8 = zzedvVar5;
                zzubVar3 = zzubVar;
                str9 = str7;
                zzedvVar9 = zzedvVar162;
                list = null;
                zzttVarZzc = zzyo.zzc(zzylVar4);
                if (zzttVarZzc != null) {
                }
                zzubVar5 = zzubVar3;
                zzedvVar12 = zzedvVar9;
                f4 = f;
                zzwoVar3 = zzwoVar;
                zzwrVar3 = zzwrVar;
                zztkVar6 = zztkVar5;
                bool4 = bool3;
                list2 = list;
                zzehuVar2 = zzehuVar;
                num4 = num;
                zzwuVar4 = zzwuVar2;
                list3 = null;
                str11 = str2;
                zzedvVar13 = zzedvVar8;
                str12 = str3;
                str13 = str9;
                zzwxVarZzd = zzyo.zzd(zzylVar4);
                if (zzwxVarZzd == null) {
                }
                if (zzylVar4.zzr()) {
                }
                if (zzylVar4.zzu()) {
                }
                if (zzylVar4.zzx()) {
                }
                if (zze(zzylVar4, zzejqVar2, mediaBridgingConfiguration2)) {
                }
                zzxy zzxyVarZze2 = zzyo.zze(zzylVar4);
                if (zzxyVarZze2 == null) {
                }
                if (zzylVar4.zzA()) {
                }
                zzuyVarZzf = zzyo.zzf(zzylVar4);
                if (zzuyVarZzf == null) {
                }
                return new zzehw(str11, str12, zztkVar6, str13, zzedvVar13, zzedvVar12, zzubVar5, bool4, zzwrVar3, zzwoVar3, f4, zzwuVar4, num4, zzehuVar2, list2, list3, zzehyVar, boolZzt, boolZzu, boolZzv, zzvhVarZzw, listZzf, boolZzy, zzehsVar);
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                zzedvVar = zzeicVar.zzl;
                str = zzeicVar.zzk;
                zztkVar = zzeicVar.zzj;
                str3 = zzeicVar.zzi;
                str5 = zzeicVar.zzh;
                mediaBridgingConfiguration2 = zzeicVar.zzg;
                zzejqVar2 = (zzejq) zzeicVar.zza;
                zzylVar2 = zzeicVar.zzf;
                ResultKt.throwOnFailure(obj6);
                zzedvVar2 = zzedvVar;
                zzylVar3 = zzylVar2;
                zzedvVar3 = (zzedv) obj6;
                str2 = str5;
                str6 = str;
                zztkVar2 = zztkVar;
                zzubVarZzi = zzylVar3.zzh() ? zzejqVar2.zzi() : null;
                boolZzj = zzylVar3.zzi() ? zzejqVar2.zzj() : null;
                zzwrVarZzk = zzylVar3.zzj() ? zzejqVar2.zzk() : null;
                zzwoVarZzl = zzylVar3.zzk() ? zzejqVar2.zzl() : null;
                fZzm = zzylVar3.zzl() ? zzejqVar2.zzm() : null;
                if (zzylVar3.zzz()) {
                    obj = coroutine_suspended;
                    zzwuVarZzn = zzejqVar2.zzn();
                } else {
                    obj = coroutine_suspended;
                    zzwuVarZzn = null;
                }
                numZzo = zzylVar3.zzo() ? zzejqVar2.zzo() : null;
                zzwuVar = zzwuVarZzn;
                zzvrVarZza = zzyo.zza(zzylVar3);
                if (zzvrVarZza != null || (zzejpVarZzp = zzejqVar2.zzp()) == null) {
                    Float f522 = fZzm;
                    zzubVar = zzubVarZzi;
                    str7 = str6;
                    bool = boolZzj;
                    zztkVar3 = zztkVar2;
                    Integer num622 = numZzo;
                    zzwuVar2 = zzwuVar;
                    num = num622;
                    zzylVar4 = zzylVar3;
                    zzedvVar4 = zzedvVar3;
                    zzedvVar5 = zzedvVar2;
                    zzehuVar = null;
                    zzwoVar = zzwoVarZzl;
                    zzwrVar = zzwrVarZzk;
                    f = f522;
                    zzxcVarZzb = zzyo.zzb(zzylVar4);
                    if (zzxcVarZzb != null) {
                    }
                    zzedv zzedvVar1622 = zzedvVar4;
                    bool3 = bool;
                    zztkVar5 = zztkVar3;
                    zzedvVar8 = zzedvVar5;
                    zzubVar3 = zzubVar;
                    str9 = str7;
                    zzedvVar9 = zzedvVar1622;
                    list = null;
                    zzttVarZzc = zzyo.zzc(zzylVar4);
                    if (zzttVarZzc != null) {
                    }
                    zzubVar5 = zzubVar3;
                    zzedvVar12 = zzedvVar9;
                    f4 = f;
                    zzwoVar3 = zzwoVar;
                    zzwrVar3 = zzwrVar;
                    zztkVar6 = zztkVar5;
                    bool4 = bool3;
                    list2 = list;
                    zzehuVar2 = zzehuVar;
                    num4 = num;
                    zzwuVar4 = zzwuVar2;
                    list3 = null;
                    str11 = str2;
                    zzedvVar13 = zzedvVar8;
                    str12 = str3;
                    str13 = str9;
                    zzwxVarZzd = zzyo.zzd(zzylVar4);
                    if (zzwxVarZzd == null) {
                    }
                    if (zzylVar4.zzr()) {
                    }
                    if (zzylVar4.zzu()) {
                    }
                    if (zzylVar4.zzx()) {
                    }
                    if (zze(zzylVar4, zzejqVar2, mediaBridgingConfiguration2)) {
                    }
                    zzxy zzxyVarZze22 = zzyo.zze(zzylVar4);
                    if (zzxyVarZze22 == null) {
                    }
                    if (zzylVar4.zzA()) {
                    }
                    zzuyVarZzf = zzyo.zzf(zzylVar4);
                    if (zzuyVarZzf == null) {
                    }
                    return new zzehw(str11, str12, zztkVar6, str13, zzedvVar13, zzedvVar12, zzubVar5, bool4, zzwrVar3, zzwoVar3, f4, zzwuVar4, num4, zzehuVar2, list2, list3, zzehyVar, boolZzt, boolZzu, boolZzv, zzvhVarZzw, listZzf, boolZzy, zzehsVar);
                }
                zzeid zzeidVar = zza;
                zzeicVar.zzf = zzylVar3;
                zzeicVar.zza = zzejqVar2;
                zzeicVar.zzg = mediaBridgingConfiguration2;
                zzeicVar.zzh = str2;
                zzeicVar.zzi = str3;
                zzeicVar.zzj = zztkVar2;
                zzeicVar.zzk = str6;
                zzeicVar.zzl = zzedvVar2;
                zzeicVar.zzm = zzedvVar3;
                zzeicVar.zzn = zzubVarZzi;
                zzeicVar.zzo = boolZzj;
                zzeicVar.zzp = zzwrVarZzk;
                zzeicVar.zzq = zzwoVarZzl;
                zzeicVar.zzr = fZzm;
                Float f6 = fZzm;
                zzeicVar.zzs = zzwuVar;
                zzeicVar.zzt = numZzo;
                zzeicVar.zze = 3;
                zzyl zzylVar6 = zzylVar3;
                Object objZzg2 = zzeidVar.zzg(zzvrVarZza, zzejpVarZzp, zzeicVar);
                obj2 = obj;
                if (objZzg2 == obj2) {
                    return obj2;
                }
                zzedv zzedvVar17 = zzedvVar2;
                zzubVar2 = zzubVarZzi;
                zzwuVar3 = zzwuVar;
                zztkVar4 = zztkVar2;
                zzedvVar6 = zzedvVar17;
                obj3 = objZzg2;
                str8 = str6;
                num2 = numZzo;
                zzylVar4 = zzylVar6;
                zzedvVar7 = zzedvVar3;
                bool2 = boolZzj;
                f2 = f6;
                Integer num7 = num2;
                zzehuVar = (zzehu) obj3;
                zzedvVar5 = zzedvVar6;
                zzubVar = zzubVar2;
                zzwrVar = zzwrVarZzk;
                f = f2;
                zztkVar3 = zztkVar4;
                num = num7;
                zzwuVar2 = zzwuVar3;
                str7 = str8;
                obj = obj2;
                zzedvVar4 = zzedvVar7;
                bool = bool2;
                zzwoVar = zzwoVarZzl;
                zzxcVarZzb = zzyo.zzb(zzylVar4);
                if (zzxcVarZzb != null) {
                }
                zzedv zzedvVar16222 = zzedvVar4;
                bool3 = bool;
                zztkVar5 = zztkVar3;
                zzedvVar8 = zzedvVar5;
                zzubVar3 = zzubVar;
                str9 = str7;
                zzedvVar9 = zzedvVar16222;
                list = null;
                zzttVarZzc = zzyo.zzc(zzylVar4);
                if (zzttVarZzc != null) {
                }
                zzubVar5 = zzubVar3;
                zzedvVar12 = zzedvVar9;
                f4 = f;
                zzwoVar3 = zzwoVar;
                zzwrVar3 = zzwrVar;
                zztkVar6 = zztkVar5;
                bool4 = bool3;
                list2 = list;
                zzehuVar2 = zzehuVar;
                num4 = num;
                zzwuVar4 = zzwuVar2;
                list3 = null;
                str11 = str2;
                zzedvVar13 = zzedvVar8;
                str12 = str3;
                str13 = str9;
                zzwxVarZzd = zzyo.zzd(zzylVar4);
                if (zzwxVarZzd == null) {
                }
                if (zzylVar4.zzr()) {
                }
                if (zzylVar4.zzu()) {
                }
                if (zzylVar4.zzx()) {
                }
                if (zze(zzylVar4, zzejqVar2, mediaBridgingConfiguration2)) {
                }
                zzxy zzxyVarZze222 = zzyo.zze(zzylVar4);
                if (zzxyVarZze222 == null) {
                }
                if (zzylVar4.zzA()) {
                }
                zzuyVarZzf = zzyo.zzf(zzylVar4);
                if (zzuyVarZzf == null) {
                }
                return new zzehw(str11, str12, zztkVar6, str13, zzedvVar13, zzedvVar12, zzubVar5, bool4, zzwrVar3, zzwoVar3, f4, zzwuVar4, num4, zzehuVar2, list2, list3, zzehyVar, boolZzt, boolZzu, boolZzv, zzvhVarZzw, listZzf, boolZzy, zzehsVar);
            }
            if (i2 == 3) {
                Integer num8 = zzeicVar.zzt;
                zzwuVar3 = zzeicVar.zzs;
                f2 = zzeicVar.zzr;
                zzwoVarZzl = zzeicVar.zzq;
                zzwrVarZzk = zzeicVar.zzp;
                Boolean bool6 = zzeicVar.zzo;
                zzub zzubVar7 = zzeicVar.zzn;
                zzedv zzedvVar18 = zzeicVar.zzm;
                zzedv zzedvVar19 = zzeicVar.zzl;
                String str15 = zzeicVar.zzk;
                zztk zztkVar9 = zzeicVar.zzj;
                str3 = zzeicVar.zzi;
                num2 = num8;
                String str16 = zzeicVar.zzh;
                MediaBridgingConfiguration mediaBridgingConfiguration5 = zzeicVar.zzg;
                zzejq zzejqVar4 = (zzejq) zzeicVar.zza;
                zzyl zzylVar7 = zzeicVar.zzf;
                ResultKt.throwOnFailure(obj6);
                zzylVar4 = zzylVar7;
                obj2 = coroutine_suspended;
                str8 = str15;
                zztkVar4 = zztkVar9;
                obj3 = obj6;
                zzedvVar7 = zzedvVar18;
                zzedvVar6 = zzedvVar19;
                str2 = str16;
                bool2 = bool6;
                zzubVar2 = zzubVar7;
                mediaBridgingConfiguration2 = mediaBridgingConfiguration5;
                zzejqVar2 = zzejqVar4;
                Integer num72 = num2;
                zzehuVar = (zzehu) obj3;
                zzedvVar5 = zzedvVar6;
                zzubVar = zzubVar2;
                zzwrVar = zzwrVarZzk;
                f = f2;
                zztkVar3 = zztkVar4;
                num = num72;
                zzwuVar2 = zzwuVar3;
                str7 = str8;
                obj = obj2;
                zzedvVar4 = zzedvVar7;
                bool = bool2;
                zzwoVar = zzwoVarZzl;
                zzxcVarZzb = zzyo.zzb(zzylVar4);
                if (zzxcVarZzb != null || (listZzq = zzejqVar2.zzq()) == null) {
                    zzedv zzedvVar162222 = zzedvVar4;
                    bool3 = bool;
                    zztkVar5 = zztkVar3;
                    zzedvVar8 = zzedvVar5;
                    zzubVar3 = zzubVar;
                    str9 = str7;
                    zzedvVar9 = zzedvVar162222;
                    list = null;
                    zzttVarZzc = zzyo.zzc(zzylVar4);
                    if (zzttVarZzc != null) {
                    }
                    zzubVar5 = zzubVar3;
                    zzedvVar12 = zzedvVar9;
                    f4 = f;
                    zzwoVar3 = zzwoVar;
                    zzwrVar3 = zzwrVar;
                    zztkVar6 = zztkVar5;
                    bool4 = bool3;
                    list2 = list;
                    zzehuVar2 = zzehuVar;
                    num4 = num;
                    zzwuVar4 = zzwuVar2;
                    list3 = null;
                    str11 = str2;
                    zzedvVar13 = zzedvVar8;
                    str12 = str3;
                    str13 = str9;
                    zzwxVarZzd = zzyo.zzd(zzylVar4);
                    if (zzwxVarZzd == null) {
                    }
                    if (zzylVar4.zzr()) {
                    }
                    if (zzylVar4.zzu()) {
                    }
                    if (zzylVar4.zzx()) {
                    }
                    if (zze(zzylVar4, zzejqVar2, mediaBridgingConfiguration2)) {
                    }
                    zzxy zzxyVarZze2222 = zzyo.zze(zzylVar4);
                    if (zzxyVarZze2222 == null) {
                    }
                    if (zzylVar4.zzA()) {
                    }
                    zzuyVarZzf = zzyo.zzf(zzylVar4);
                    if (zzuyVarZzf == null) {
                    }
                    return new zzehw(str11, str12, zztkVar6, str13, zzedvVar13, zzedvVar12, zzubVar5, bool4, zzwrVar3, zzwoVar3, f4, zzwuVar4, num4, zzehuVar2, list2, list3, zzehyVar, boolZzt, boolZzu, boolZzv, zzvhVarZzw, listZzf, boolZzy, zzehsVar);
                }
                zzeid zzeidVar2 = zza;
                zzeicVar.zzf = zzylVar4;
                zzeicVar.zza = zzejqVar2;
                zzeicVar.zzg = mediaBridgingConfiguration2;
                zzeicVar.zzh = str2;
                zzeicVar.zzi = str3;
                zzeicVar.zzj = zztkVar3;
                zzeicVar.zzk = str7;
                zzeicVar.zzl = zzedvVar5;
                zzeicVar.zzm = zzedvVar4;
                zzeicVar.zzn = zzubVar;
                zzeicVar.zzo = bool;
                zzeicVar.zzp = zzwrVar;
                zzeicVar.zzq = zzwoVar;
                zzeicVar.zzr = f;
                zzyl zzylVar8 = zzylVar4;
                zzeicVar.zzs = zzwuVar2;
                zzeicVar.zzt = num;
                zzeicVar.zzu = zzehuVar;
                zzeicVar.zze = 4;
                zzedv zzedvVar20 = zzedvVar4;
                Object objZzh = zzeidVar2.zzh(zzxcVarZzb, listZzq, zzeicVar);
                obj4 = obj;
                if (objZzh == obj4) {
                    return obj4;
                }
                mediaBridgingConfiguration3 = mediaBridgingConfiguration2;
                zzwrVar2 = zzwrVar;
                zzedvVar10 = zzedvVar20;
                str10 = str7;
                f3 = f;
                zzwoVar2 = zzwoVar;
                zzubVar4 = zzubVar;
                num3 = num;
                zzedvVar11 = zzedvVar5;
                obj5 = objZzh;
                zzylVar4 = zzylVar8;
                String str17 = str10;
                obj = obj4;
                bool3 = bool;
                zztkVar5 = zztkVar3;
                zzedvVar8 = zzedvVar11;
                str9 = str17;
                num = num3;
                zzedvVar9 = zzedvVar10;
                zzwrVar = zzwrVar2;
                mediaBridgingConfiguration2 = mediaBridgingConfiguration3;
                list = (List) obj5;
                zzubVar3 = zzubVar4;
                zzwoVar = zzwoVar2;
                f = f3;
                zzttVarZzc = zzyo.zzc(zzylVar4);
                if (zzttVarZzc != null) {
                }
                zzubVar5 = zzubVar3;
                zzedvVar12 = zzedvVar9;
                f4 = f;
                zzwoVar3 = zzwoVar;
                zzwrVar3 = zzwrVar;
                zztkVar6 = zztkVar5;
                bool4 = bool3;
                list2 = list;
                zzehuVar2 = zzehuVar;
                num4 = num;
                zzwuVar4 = zzwuVar2;
                list3 = null;
                str11 = str2;
                zzedvVar13 = zzedvVar8;
                str12 = str3;
                str13 = str9;
                zzwxVarZzd = zzyo.zzd(zzylVar4);
                if (zzwxVarZzd == null) {
                }
                if (zzylVar4.zzr()) {
                }
                if (zzylVar4.zzu()) {
                }
                if (zzylVar4.zzx()) {
                }
                if (zze(zzylVar4, zzejqVar2, mediaBridgingConfiguration2)) {
                }
                zzxy zzxyVarZze22222 = zzyo.zze(zzylVar4);
                if (zzxyVarZze22222 == null) {
                }
                if (zzylVar4.zzA()) {
                }
                zzuyVarZzf = zzyo.zzf(zzylVar4);
                if (zzuyVarZzf == null) {
                }
                return new zzehw(str11, str12, zztkVar6, str13, zzedvVar13, zzedvVar12, zzubVar5, bool4, zzwrVar3, zzwoVar3, f4, zzwuVar4, num4, zzehuVar2, list2, list3, zzehyVar, boolZzt, boolZzu, boolZzv, zzvhVarZzw, listZzf, boolZzy, zzehsVar);
            }
            if (i2 != 4) {
                if (i2 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                List list4 = (List) zzeicVar.zzb;
                zzehuVar3 = zzeicVar.zzu;
                num5 = zzeicVar.zzt;
                zzwuVar5 = zzeicVar.zzs;
                Float f7 = zzeicVar.zzr;
                zzwoVar4 = zzeicVar.zzq;
                zzwr zzwrVar4 = zzeicVar.zzp;
                bool5 = zzeicVar.zzo;
                zzub zzubVar8 = zzeicVar.zzn;
                zzedv zzedvVar21 = zzeicVar.zzm;
                zzedv zzedvVar22 = zzeicVar.zzl;
                str14 = zzeicVar.zzk;
                zztkVar7 = zzeicVar.zzj;
                String str18 = zzeicVar.zzi;
                String str19 = zzeicVar.zzh;
                mediaBridgingConfiguration4 = zzeicVar.zzg;
                zzejqVar3 = (zzejq) zzeicVar.zza;
                zzylVar5 = zzeicVar.zzf;
                ResultKt.throwOnFailure(obj6);
                list = list4;
                objZzi = obj6;
                zzedvVar15 = zzedvVar22;
                str2 = str19;
                zzedvVar14 = zzedvVar21;
                zzubVar6 = zzubVar8;
                zzwrVar = zzwrVar4;
                f = f7;
                str3 = str18;
                list3 = (List) objZzi;
                zzylVar4 = zzylVar5;
                zzehuVar2 = zzehuVar3;
                num4 = num5;
                zzwuVar4 = zzwuVar5;
                zzwoVar3 = zzwoVar4;
                f4 = f;
                zztkVar6 = zztkVar7;
                str13 = str14;
                bool4 = bool5;
                zzwrVar3 = zzwrVar;
                zzubVar5 = zzubVar6;
                zzedvVar12 = zzedvVar14;
                mediaBridgingConfiguration2 = mediaBridgingConfiguration4;
                list2 = list;
                zzedvVar13 = zzedvVar15;
                zzejqVar2 = zzejqVar3;
                str11 = str2;
                str12 = str3;
                zzwxVarZzd = zzyo.zzd(zzylVar4);
                if (zzwxVarZzd == null || (zzehyVarZzK = zzejqVar2.zzK()) == null) {
                    zzehyVar = null;
                } else {
                    zzehy zzehyVar2 = true != zzwxVarZzd.zza() ? null : zzehyVarZzK;
                    Boolean boolZza = zzehyVar2 != null ? zzehyVar2.zza() : null;
                    zzehy zzehyVar3 = true != zzwxVarZzd.zzb() ? null : zzehyVarZzK;
                    Boolean boolZzb = zzehyVar3 != null ? zzehyVar3.zzb() : null;
                    zzehy zzehyVar4 = true != zzwxVarZzd.zzc() ? null : zzehyVarZzK;
                    Boolean boolZzc = zzehyVar4 != null ? zzehyVar4.zzc() : null;
                    zzehy zzehyVar5 = true != zzwxVarZzd.zzd() ? null : zzehyVarZzK;
                    Boolean boolZzd = zzehyVar5 != null ? zzehyVar5.zzd() : null;
                    zzehy zzehyVar6 = true != zzwxVarZzd.zze() ? null : zzehyVarZzK;
                    Boolean boolZze = zzehyVar6 != null ? zzehyVar6.zze() : null;
                    zzehy zzehyVar7 = true != zzwxVarZzd.zzg() ? null : zzehyVarZzK;
                    Boolean boolZzf = zzehyVar7 != null ? zzehyVar7.zzf() : null;
                    zzehy zzehyVar8 = true != zzwxVarZzd.zzh() ? null : zzehyVarZzK;
                    Boolean boolZzg = zzehyVar8 != null ? zzehyVar8.zzg() : null;
                    zzehy zzehyVar9 = true != zzwxVarZzd.zzi() ? null : zzehyVarZzK;
                    Boolean boolZzh = zzehyVar9 != null ? zzehyVar9.zzh() : null;
                    zzehy zzehyVar10 = true != zzwxVarZzd.zzj() ? null : zzehyVarZzK;
                    Boolean boolZzi = zzehyVar10 != null ? zzehyVar10.zzi() : null;
                    if (true != zzwxVarZzd.zzk()) {
                        zzehyVarZzK = null;
                    }
                    zzehyVar = new zzehy(boolZza, boolZzb, boolZzc, boolZzd, boolZze, boolZzf, boolZzg, boolZzh, boolZzi, zzehyVarZzK != null ? zzehyVarZzK.zzj() : null);
                }
                Boolean boolZzt = zzylVar4.zzr() ? zzejqVar2.zzt() : null;
                Boolean boolZzu = zzylVar4.zzu() ? zzejqVar2.zzu() : null;
                Boolean boolZzv = zzylVar4.zzx() ? zzejqVar2.zzv() : null;
                zzvh zzvhVarZzw = zze(zzylVar4, zzejqVar2, mediaBridgingConfiguration2) ? zzejqVar2.zzw() : null;
                zzxy zzxyVarZze222222 = zzyo.zze(zzylVar4);
                List listZzf = (zzxyVarZze222222 == null || (listZzx = zzejqVar2.zzx()) == null) ? null : zza.zzf(zzxyVarZze222222, listZzx);
                Boolean boolZzy = zzylVar4.zzA() ? zzejqVar2.zzy() : null;
                zzuyVarZzf = zzyo.zzf(zzylVar4);
                if (zzuyVarZzf == null || (zzehsVarZzL = zzejqVar2.zzL()) == null) {
                    zzehsVar = null;
                } else {
                    zzehs zzehsVar2 = true != zzuyVarZzf.zza() ? null : zzehsVarZzL;
                    zzjmq zzjmqVarZza = zzehsVar2 != null ? zzehsVar2.zza() : null;
                    zzehs zzehsVar3 = true != zzuyVarZzf.zzb() ? null : zzehsVarZzL;
                    zzjmq zzjmqVarZzb = zzehsVar3 != null ? zzehsVar3.zzb() : null;
                    if (true != zzuyVarZzf.zzc()) {
                        zzehsVarZzL = null;
                    }
                    zzehsVar = new zzehs(zzjmqVarZza, zzjmqVarZzb, zzehsVarZzL != null ? zzehsVarZzL.zzc() : null);
                }
                return new zzehw(str11, str12, zztkVar6, str13, zzedvVar13, zzedvVar12, zzubVar5, bool4, zzwrVar3, zzwoVar3, f4, zzwuVar4, num4, zzehuVar2, list2, list3, zzehyVar, boolZzt, boolZzu, boolZzv, zzvhVarZzw, listZzf, boolZzy, zzehsVar);
            }
            zzehu zzehuVar4 = zzeicVar.zzu;
            num3 = zzeicVar.zzt;
            zzwu zzwuVar6 = zzeicVar.zzs;
            f3 = zzeicVar.zzr;
            zzwoVar2 = zzeicVar.zzq;
            zzwrVar2 = zzeicVar.zzp;
            Boolean bool7 = zzeicVar.zzo;
            zzubVar4 = zzeicVar.zzn;
            zzedvVar10 = zzeicVar.zzm;
            zzedv zzedvVar23 = zzeicVar.zzl;
            String str20 = zzeicVar.zzk;
            zztkVar3 = zzeicVar.zzj;
            String str21 = zzeicVar.zzi;
            String str22 = zzeicVar.zzh;
            mediaBridgingConfiguration3 = zzeicVar.zzg;
            zzejq zzejqVar5 = (zzejq) zzeicVar.zza;
            zzyl zzylVar9 = zzeicVar.zzf;
            ResultKt.throwOnFailure(obj6);
            zzylVar4 = zzylVar9;
            obj4 = coroutine_suspended;
            zzwuVar2 = zzwuVar6;
            str10 = str20;
            str3 = str21;
            obj5 = obj6;
            zzedvVar11 = zzedvVar23;
            str2 = str22;
            bool = bool7;
            zzejqVar2 = zzejqVar5;
            zzehuVar = zzehuVar4;
            String str172 = str10;
            obj = obj4;
            bool3 = bool;
            zztkVar5 = zztkVar3;
            zzedvVar8 = zzedvVar11;
            str9 = str172;
            num = num3;
            zzedvVar9 = zzedvVar10;
            zzwrVar = zzwrVar2;
            mediaBridgingConfiguration2 = mediaBridgingConfiguration3;
            list = (List) obj5;
            zzubVar3 = zzubVar4;
            zzwoVar = zzwoVar2;
            f = f3;
            zzttVarZzc = zzyo.zzc(zzylVar4);
            if (zzttVarZzc != null || (listZzr = zzejqVar2.zzr()) == null) {
                zzubVar5 = zzubVar3;
                zzedvVar12 = zzedvVar9;
                f4 = f;
                zzwoVar3 = zzwoVar;
                zzwrVar3 = zzwrVar;
                zztkVar6 = zztkVar5;
                bool4 = bool3;
                list2 = list;
                zzehuVar2 = zzehuVar;
                num4 = num;
                zzwuVar4 = zzwuVar2;
                list3 = null;
                str11 = str2;
                zzedvVar13 = zzedvVar8;
                str12 = str3;
                str13 = str9;
                zzwxVarZzd = zzyo.zzd(zzylVar4);
                if (zzwxVarZzd == null) {
                    zzehyVar = null;
                }
                if (zzylVar4.zzr()) {
                }
                if (zzylVar4.zzu()) {
                }
                if (zzylVar4.zzx()) {
                }
                if (zze(zzylVar4, zzejqVar2, mediaBridgingConfiguration2)) {
                }
                zzxy zzxyVarZze2222222 = zzyo.zze(zzylVar4);
                if (zzxyVarZze2222222 == null) {
                }
                if (zzylVar4.zzA()) {
                }
                zzuyVarZzf = zzyo.zzf(zzylVar4);
                if (zzuyVarZzf == null) {
                    zzehsVar = null;
                }
                return new zzehw(str11, str12, zztkVar6, str13, zzedvVar13, zzedvVar12, zzubVar5, bool4, zzwrVar3, zzwoVar3, f4, zzwuVar4, num4, zzehuVar2, list2, list3, zzehyVar, boolZzt, boolZzu, boolZzv, zzvhVarZzw, listZzf, boolZzy, zzehsVar);
            }
            zzeid zzeidVar3 = zza;
            zzeicVar.zzf = zzylVar4;
            zzeicVar.zza = zzejqVar2;
            zzeicVar.zzg = mediaBridgingConfiguration2;
            zzeicVar.zzh = str2;
            zzeicVar.zzi = str3;
            zzeicVar.zzj = zztkVar5;
            zzeicVar.zzk = str9;
            zzeicVar.zzl = zzedvVar8;
            zzeicVar.zzm = zzedvVar9;
            zzeicVar.zzn = zzubVar3;
            zzeicVar.zzo = bool3;
            zzeicVar.zzp = zzwrVar;
            zzeicVar.zzq = zzwoVar;
            zzeicVar.zzr = f;
            zzyl zzylVar10 = zzylVar4;
            zzeicVar.zzs = zzwuVar2;
            zzeicVar.zzt = num;
            zzeicVar.zzu = zzehuVar;
            zzeicVar.zzb = list;
            zzeicVar.zze = 5;
            Boolean bool8 = bool3;
            objZzi = zzeidVar3.zzi(zzttVarZzc, listZzr, zzeicVar);
            Object obj7 = obj;
            if (objZzi == obj7) {
                return obj7;
            }
            zzylVar5 = zzylVar10;
            zzejqVar3 = zzejqVar2;
            zzwoVar4 = zzwoVar;
            str14 = str9;
            bool5 = bool8;
            zzedvVar14 = zzedvVar9;
            mediaBridgingConfiguration4 = mediaBridgingConfiguration2;
            zztkVar7 = zztkVar5;
            num5 = num;
            zzubVar6 = zzubVar3;
            zzehuVar3 = zzehuVar;
            zzedvVar15 = zzedvVar8;
            zzwuVar5 = zzwuVar2;
            list3 = (List) objZzi;
            zzylVar4 = zzylVar5;
            zzehuVar2 = zzehuVar3;
            num4 = num5;
            zzwuVar4 = zzwuVar5;
            zzwoVar3 = zzwoVar4;
            f4 = f;
            zztkVar6 = zztkVar7;
            str13 = str14;
            bool4 = bool5;
            zzwrVar3 = zzwrVar;
            zzubVar5 = zzubVar6;
            zzedvVar12 = zzedvVar14;
            mediaBridgingConfiguration2 = mediaBridgingConfiguration4;
            list2 = list;
            zzedvVar13 = zzedvVar15;
            zzejqVar2 = zzejqVar3;
            str11 = str2;
            str12 = str3;
            zzwxVarZzd = zzyo.zzd(zzylVar4);
            if (zzwxVarZzd == null) {
            }
            if (zzylVar4.zzr()) {
            }
            if (zzylVar4.zzu()) {
            }
            if (zzylVar4.zzx()) {
            }
            if (zze(zzylVar4, zzejqVar2, mediaBridgingConfiguration2)) {
            }
            zzxy zzxyVarZze22222222 = zzyo.zze(zzylVar4);
            if (zzxyVarZze22222222 == null) {
            }
            if (zzylVar4.zzA()) {
            }
            zzuyVarZzf = zzyo.zzf(zzylVar4);
            if (zzuyVarZzf == null) {
            }
            return new zzehw(str11, str12, zztkVar6, str13, zzedvVar13, zzedvVar12, zzubVar5, bool4, zzwrVar3, zzwoVar3, f4, zzwuVar4, num4, zzehuVar2, list2, list3, zzehyVar, boolZzt, boolZzu, boolZzv, zzvhVarZzw, listZzf, boolZzy, zzehsVar);
        }
        str4 = zzeicVar.zzk;
        zztkVarZzh = zzeicVar.zzj;
        strZza = zzeicVar.zzi;
        strZzb = zzeicVar.zzh;
        mediaBridgingConfiguration2 = zzeicVar.zzg;
        zzejqVar2 = (zzejq) zzeicVar.zza;
        zzylVar2 = zzeicVar.zzf;
        ResultKt.throwOnFailure(obj6);
        zztk zztkVar10 = zztkVarZzh;
        str = str4;
        zzedvVar = (zzedv) obj6;
        str2 = strZzb;
        str3 = strZza;
        zztkVar = zztkVar10;
        if (zzylVar2.zzg()) {
        }
    }
}
