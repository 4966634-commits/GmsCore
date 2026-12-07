package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes3.dex */
final class zzjmb {
    public static final /* synthetic */ int zza = 0;
    private static final zzjms zzb;

    static {
        int i = zzjhf.zza;
        zzb = new zzjmu();
    }

    public static int zzA(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzjii.zzA(i << 3) + 4);
    }

    public static int zzB(List list) {
        return list.size() * 8;
    }

    public static int zzC(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzjii.zzA(i << 3) + 8);
    }

    public static int zzD(int i, Object obj, zzjlz zzjlzVar) {
        int iZzA;
        int iZzaj;
        int iZzA2;
        int i2 = i << 3;
        if (obj instanceof zzjkp) {
            iZzA = zzjii.zzA(i2);
            iZzaj = ((zzjkp) obj).zzb();
            iZzA2 = zzjii.zzA(iZzaj);
        } else {
            iZzA = zzjii.zzA(i2);
            iZzaj = ((zzjhb) obj).zzaj(zzjlzVar);
            iZzA2 = zzjii.zzA(iZzaj);
        }
        return iZzA + iZzA2 + iZzaj;
    }

    @Deprecated
    public static int zzE(int i, zzjlg zzjlgVar, zzjlz zzjlzVar) {
        int iZzA = zzjii.zzA(i << 3);
        return iZzA + iZzA + ((zzjhb) zzjlgVar).zzaj(zzjlzVar);
    }

    public static zzjms zzF() {
        return zzb;
    }

    public static boolean zzG(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void zzH(zzjiu zzjiuVar, Object obj, Object obj2) {
        if (((zzjjk) obj2).zzb.zza.isEmpty()) {
            return;
        }
        throw null;
    }

    public static void zzI(zzjms zzjmsVar, Object obj, Object obj2) {
        zzjjo zzjjoVar = (zzjjo) obj;
        zzjmt zzjmtVarZzc = zzjjoVar.zzc;
        zzjmt zzjmtVar = ((zzjjo) obj2).zzc;
        if (!zzjmt.zza().equals(zzjmtVar)) {
            if (zzjmt.zza().equals(zzjmtVarZzc)) {
                zzjmtVarZzc = zzjmt.zzc(zzjmtVarZzc, zzjmtVar);
            } else {
                zzjmtVarZzc.zzl(zzjmtVar);
            }
        }
        zzjjoVar.zzc = zzjmtVarZzc;
    }

    public static Object zzJ(Object obj, int i, List list, zzjka zzjkaVar, Object obj2, zzjms zzjmsVar) {
        if (zzjkaVar == null) {
            return obj2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (!zzjkaVar.zza(iIntValue)) {
                    obj2 = zzK(obj, i, iIntValue, obj2, zzjmsVar);
                    it.remove();
                }
            }
            return obj2;
        }
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Integer num = (Integer) list.get(i3);
            int iIntValue2 = num.intValue();
            if (zzjkaVar.zza(iIntValue2)) {
                if (i3 != i2) {
                    list.set(i2, num);
                }
                i2++;
            } else {
                obj2 = zzK(obj, i, iIntValue2, obj2, zzjmsVar);
            }
        }
        if (i2 != size) {
            list.subList(i2, size).clear();
        }
        return obj2;
    }

    public static Object zzK(Object obj, int i, int i2, Object obj2, zzjms zzjmsVar) {
        if (obj2 == null) {
            obj2 = zzjmsVar.zzh(obj);
        }
        zzjmsVar.zza(obj2, i, i2);
        return obj2;
    }

    public static void zza(int i, List list, zzjni zzjniVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjniVar.zzC(i, list, z);
    }

    public static void zzb(int i, List list, zzjni zzjniVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjniVar.zzB(i, list, z);
    }

    public static void zzc(int i, List list, zzjni zzjniVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjniVar.zzy(i, list, z);
    }

    public static void zzd(int i, List list, zzjni zzjniVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjniVar.zzz(i, list, z);
    }

    public static void zze(int i, List list, zzjni zzjniVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjniVar.zzL(i, list, z);
    }

    public static void zzf(int i, List list, zzjni zzjniVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjniVar.zzA(i, list, z);
    }

    public static void zzg(int i, List list, zzjni zzjniVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjniVar.zzJ(i, list, z);
    }

    public static void zzh(int i, List list, zzjni zzjniVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjniVar.zzw(i, list, z);
    }

    public static void zzi(int i, List list, zzjni zzjniVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjniVar.zzH(i, list, z);
    }

    public static void zzj(int i, List list, zzjni zzjniVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjniVar.zzK(i, list, z);
    }

    public static void zzk(int i, List list, zzjni zzjniVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjniVar.zzx(i, list, z);
    }

    public static void zzl(int i, List list, zzjni zzjniVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjniVar.zzI(i, list, z);
    }

    public static void zzm(int i, List list, zzjni zzjniVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjniVar.zzD(i, list, z);
    }

    public static void zzn(int i, List list, zzjni zzjniVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjniVar.zzE(i, list, z);
    }

    public static void zzo(int i, List list, zzjni zzjniVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjniVar.zzF(i, list);
    }

    public static void zzp(int i, List list, zzjni zzjniVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjniVar.zzG(i, list);
    }

    public static void zzq(int i, List list, zzjni zzjniVar, zzjlz zzjlzVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            ((zzjij) zzjniVar).zzr(i, list.get(i2), zzjlzVar);
        }
    }

    public static void zzr(int i, List list, zzjni zzjniVar, zzjlz zzjlzVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            ((zzjij) zzjniVar).zzs(i, list.get(i2), zzjlzVar);
        }
    }

    public static int zzs(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzjkt)) {
            int iZzB = 0;
            while (i < size) {
                iZzB += zzjii.zzB(((Long) list.get(i)).longValue());
                i++;
            }
            return iZzB;
        }
        zzjkt zzjktVar = (zzjkt) list;
        int iZzB2 = 0;
        while (i < size) {
            iZzB2 += zzjii.zzB(zzjktVar.zze(i));
            i++;
        }
        return iZzB2;
    }

    public static int zzt(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzjkt)) {
            int iZzB = 0;
            while (i < size) {
                iZzB += zzjii.zzB(((Long) list.get(i)).longValue());
                i++;
            }
            return iZzB;
        }
        zzjkt zzjktVar = (zzjkt) list;
        int iZzB2 = 0;
        while (i < size) {
            iZzB2 += zzjii.zzB(zzjktVar.zze(i));
            i++;
        }
        return iZzB2;
    }

    public static int zzu(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzjkt)) {
            int iZzB = 0;
            while (i < size) {
                long jLongValue = ((Long) list.get(i)).longValue();
                iZzB += zzjii.zzB((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i++;
            }
            return iZzB;
        }
        zzjkt zzjktVar = (zzjkt) list;
        int iZzB2 = 0;
        while (i < size) {
            long jZze = zzjktVar.zze(i);
            iZzB2 += zzjii.zzB((jZze >> 63) ^ (jZze + jZze));
            i++;
        }
        return iZzB2;
    }

    public static int zzv(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzjjv)) {
            int iZzB = 0;
            while (i < size) {
                iZzB += zzjii.zzB(((Integer) list.get(i)).intValue());
                i++;
            }
            return iZzB;
        }
        zzjjv zzjjvVar = (zzjjv) list;
        int iZzB2 = 0;
        while (i < size) {
            iZzB2 += zzjii.zzB(zzjjvVar.zzf(i));
            i++;
        }
        return iZzB2;
    }

    public static int zzw(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzjjv)) {
            int iZzB = 0;
            while (i < size) {
                iZzB += zzjii.zzB(((Integer) list.get(i)).intValue());
                i++;
            }
            return iZzB;
        }
        zzjjv zzjjvVar = (zzjjv) list;
        int iZzB2 = 0;
        while (i < size) {
            iZzB2 += zzjii.zzB(zzjjvVar.zzf(i));
            i++;
        }
        return iZzB2;
    }

    public static int zzx(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzjjv)) {
            int iZzA = 0;
            while (i < size) {
                iZzA += zzjii.zzA(((Integer) list.get(i)).intValue());
                i++;
            }
            return iZzA;
        }
        zzjjv zzjjvVar = (zzjjv) list;
        int iZzA2 = 0;
        while (i < size) {
            iZzA2 += zzjii.zzA(zzjjvVar.zzf(i));
            i++;
        }
        return iZzA2;
    }

    public static int zzy(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzjjv)) {
            int iZzA = 0;
            while (i < size) {
                int iIntValue = ((Integer) list.get(i)).intValue();
                iZzA += zzjii.zzA((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i++;
            }
            return iZzA;
        }
        zzjjv zzjjvVar = (zzjjv) list;
        int iZzA2 = 0;
        while (i < size) {
            int iZzf = zzjjvVar.zzf(i);
            iZzA2 += zzjii.zzA((iZzf >> 31) ^ (iZzf + iZzf));
            i++;
        }
        return iZzA2;
    }

    public static int zzz(List list) {
        return list.size() * 4;
    }
}
