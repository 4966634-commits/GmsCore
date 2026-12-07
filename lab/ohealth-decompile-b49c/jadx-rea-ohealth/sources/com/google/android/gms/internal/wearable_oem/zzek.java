package com.google.android.gms.internal.wearable_oem;

import java.io.IOException;
import java.util.List;

/* loaded from: classes3.dex */
final class zzek {
    public static final /* synthetic */ int zza = 0;
    private static final zzet zzb;

    static {
        int i = zzbj.zza;
        zzb = new zzev();
    }

    @Deprecated
    public static int zzA(int i, zzdx zzdxVar, zzei zzeiVar) {
        int iZzv = zzbz.zzv(i << 3);
        return iZzv + iZzv + ((zzbh) zzdxVar).zzJ(zzeiVar);
    }

    public static zzet zzB() {
        return zzb;
    }

    public static boolean zzC(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void zzD(zzcf zzcfVar, Object obj, Object obj2) {
        if (((zzco) obj2).zzb.zza.isEmpty()) {
            return;
        }
        throw null;
    }

    public static void zzE(zzet zzetVar, Object obj, Object obj2) {
        zzcr zzcrVar = (zzcr) obj;
        zzeu zzeuVarZzc = zzcrVar.zzc;
        zzeu zzeuVar = ((zzcr) obj2).zzc;
        if (!zzeu.zza().equals(zzeuVar)) {
            if (zzeu.zza().equals(zzeuVarZzc)) {
                zzeuVarZzc = zzeu.zzc(zzeuVarZzc, zzeuVar);
            } else {
                zzeuVarZzc.zzl(zzeuVar);
            }
        }
        zzcrVar.zzc = zzeuVarZzc;
    }

    public static Object zzF(Object obj, int i, int i2, Object obj2, zzet zzetVar) {
        Object obj3 = obj2;
        if (obj2 == null) {
            zzcr zzcrVar = (zzcr) obj;
            zzeu zzeuVar = zzcrVar.zzc;
            obj3 = zzeuVar;
            if (zzeuVar == zzeu.zza()) {
                zzeu zzeuVarZzb = zzeu.zzb();
                zzcrVar.zzc = zzeuVarZzb;
                obj3 = zzeuVarZzb;
            }
        }
        ((zzeu) obj3).zzk(i << 3, Long.valueOf(i2));
        return obj3;
    }

    public static void zza(int i, List list, zzfg zzfgVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzfgVar.zzC(i, list, z);
    }

    public static void zzb(int i, List list, zzfg zzfgVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzfgVar.zzB(i, list, z);
    }

    public static void zzc(int i, List list, zzfg zzfgVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzfgVar.zzy(i, list, z);
    }

    public static void zzd(int i, List list, zzfg zzfgVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzfgVar.zzz(i, list, z);
    }

    public static void zze(int i, List list, zzfg zzfgVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzfgVar.zzL(i, list, z);
    }

    public static void zzf(int i, List list, zzfg zzfgVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzfgVar.zzA(i, list, z);
    }

    public static void zzg(int i, List list, zzfg zzfgVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzfgVar.zzJ(i, list, z);
    }

    public static void zzh(int i, List list, zzfg zzfgVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzfgVar.zzw(i, list, z);
    }

    public static void zzi(int i, List list, zzfg zzfgVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzfgVar.zzH(i, list, z);
    }

    public static void zzj(int i, List list, zzfg zzfgVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzfgVar.zzK(i, list, z);
    }

    public static void zzk(int i, List list, zzfg zzfgVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzfgVar.zzx(i, list, z);
    }

    public static void zzl(int i, List list, zzfg zzfgVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzfgVar.zzI(i, list, z);
    }

    public static void zzm(int i, List list, zzfg zzfgVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzfgVar.zzD(i, list, z);
    }

    public static void zzn(int i, List list, zzfg zzfgVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzfgVar.zzE(i, list, z);
    }

    public static int zzo(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzdm)) {
            int iZzw = 0;
            while (i < size) {
                iZzw += zzbz.zzw(((Long) list.get(i)).longValue());
                i++;
            }
            return iZzw;
        }
        zzdm zzdmVar = (zzdm) list;
        int iZzw2 = 0;
        while (i < size) {
            iZzw2 += zzbz.zzw(zzdmVar.zze(i));
            i++;
        }
        return iZzw2;
    }

    public static int zzp(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzdm)) {
            int iZzw = 0;
            while (i < size) {
                iZzw += zzbz.zzw(((Long) list.get(i)).longValue());
                i++;
            }
            return iZzw;
        }
        zzdm zzdmVar = (zzdm) list;
        int iZzw2 = 0;
        while (i < size) {
            iZzw2 += zzbz.zzw(zzdmVar.zze(i));
            i++;
        }
        return iZzw2;
    }

    public static int zzq(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzdm)) {
            int iZzw = 0;
            while (i < size) {
                long jLongValue = ((Long) list.get(i)).longValue();
                iZzw += zzbz.zzw((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i++;
            }
            return iZzw;
        }
        zzdm zzdmVar = (zzdm) list;
        int iZzw2 = 0;
        while (i < size) {
            long jZze = zzdmVar.zze(i);
            iZzw2 += zzbz.zzw((jZze >> 63) ^ (jZze + jZze));
            i++;
        }
        return iZzw2;
    }

    public static int zzr(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzcs)) {
            int iZzw = 0;
            while (i < size) {
                iZzw += zzbz.zzw(((Integer) list.get(i)).intValue());
                i++;
            }
            return iZzw;
        }
        zzcs zzcsVar = (zzcs) list;
        int iZzw2 = 0;
        while (i < size) {
            iZzw2 += zzbz.zzw(zzcsVar.zze(i));
            i++;
        }
        return iZzw2;
    }

    public static int zzs(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzcs)) {
            int iZzw = 0;
            while (i < size) {
                iZzw += zzbz.zzw(((Integer) list.get(i)).intValue());
                i++;
            }
            return iZzw;
        }
        zzcs zzcsVar = (zzcs) list;
        int iZzw2 = 0;
        while (i < size) {
            iZzw2 += zzbz.zzw(zzcsVar.zze(i));
            i++;
        }
        return iZzw2;
    }

    public static int zzt(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzcs)) {
            int iZzv = 0;
            while (i < size) {
                iZzv += zzbz.zzv(((Integer) list.get(i)).intValue());
                i++;
            }
            return iZzv;
        }
        zzcs zzcsVar = (zzcs) list;
        int iZzv2 = 0;
        while (i < size) {
            iZzv2 += zzbz.zzv(zzcsVar.zze(i));
            i++;
        }
        return iZzv2;
    }

    public static int zzu(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzcs)) {
            int iZzv = 0;
            while (i < size) {
                int iIntValue = ((Integer) list.get(i)).intValue();
                iZzv += zzbz.zzv((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i++;
            }
            return iZzv;
        }
        zzcs zzcsVar = (zzcs) list;
        int iZzv2 = 0;
        while (i < size) {
            int iZze = zzcsVar.zze(i);
            iZzv2 += zzbz.zzv((iZze >> 31) ^ (iZze + iZze));
            i++;
        }
        return iZzv2;
    }

    public static int zzv(List list) {
        return list.size() * 4;
    }

    public static int zzw(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzbz.zzv(i << 3) + 4);
    }

    public static int zzx(List list) {
        return list.size() * 8;
    }

    public static int zzy(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzbz.zzv(i << 3) + 8);
    }

    public static int zzz(int i, Object obj, zzei zzeiVar) {
        int iZzv;
        int iZzJ;
        int iZzv2;
        int i2 = i << 3;
        if (obj instanceof zzdi) {
            iZzv = zzbz.zzv(i2);
            iZzJ = ((zzdi) obj).zzb();
            iZzv2 = zzbz.zzv(iZzJ);
        } else {
            iZzv = zzbz.zzv(i2);
            iZzJ = ((zzbh) obj).zzJ(zzeiVar);
            iZzv2 = zzbz.zzv(iZzJ);
        }
        return iZzv + iZzv2 + iZzJ;
    }
}
