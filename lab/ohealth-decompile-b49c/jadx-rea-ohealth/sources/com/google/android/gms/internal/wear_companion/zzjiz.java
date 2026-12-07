package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
final class zzjiz {
    private static final zzjiz zzd = new zzjiz(true);
    final zzjmi zza = new zzjmc();
    boolean zzb;
    boolean zzc;

    private zzjiz() {
    }

    public static zzjiz zza() {
        return zzd;
    }

    public static void zzf(zzjii zzjiiVar, zzjnf zzjnfVar, int i, Object obj) throws IOException {
        if (zzjnfVar == zzjnf.zzj) {
            zzjiiVar.zzJ(i, 3);
            ((zzjlg) obj).zzaL(zzjiiVar);
            zzjiiVar.zzJ(i, 4);
            return;
        }
        zzjiiVar.zzJ(i, zzjnfVar.zzb());
        switch (zzjix.zzb[zzjnfVar.ordinal()]) {
            case 1:
                zzjiiVar.zzv(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 2:
                zzjiiVar.zzt(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 3:
                zzjiiVar.zzu(((Long) obj).longValue());
                break;
            case 4:
                zzjiiVar.zzu(((Long) obj).longValue());
                break;
            case 5:
                zzjiiVar.zzr(((Integer) obj).intValue());
                break;
            case 6:
                zzjiiVar.zzv(((Long) obj).longValue());
                break;
            case 7:
                zzjiiVar.zzt(((Integer) obj).intValue());
                break;
            case 8:
                zzjiiVar.zzq(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 9:
                ((zzjlg) obj).zzaL(zzjiiVar);
                break;
            case 10:
                zzjiiVar.zzp((zzjlg) obj);
                break;
            case 11:
                if (!(obj instanceof zzjhx)) {
                    zzjiiVar.zzx((String) obj);
                    break;
                } else {
                    zzjiiVar.zzl((zzjhx) obj);
                    break;
                }
            case 12:
                if (!(obj instanceof zzjhx)) {
                    byte[] bArr = (byte[]) obj;
                    zzjiiVar.zzm(bArr, 0, bArr.length);
                    break;
                } else {
                    zzjiiVar.zzl((zzjhx) obj);
                    break;
                }
            case 13:
                zzjiiVar.zzs(((Integer) obj).intValue());
                break;
            case 14:
                zzjiiVar.zzt(((Integer) obj).intValue());
                break;
            case 15:
                zzjiiVar.zzv(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                zzjiiVar.zzs((iIntValue >> 31) ^ (iIntValue + iIntValue));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                zzjiiVar.zzu((jLongValue >> 63) ^ (jLongValue + jLongValue));
                break;
            case 18:
                if (!(obj instanceof zzjjy)) {
                    zzjiiVar.zzr(((Integer) obj).intValue());
                    break;
                } else {
                    zzjiiVar.zzr(((zzjjy) obj).zza());
                    break;
                }
        }
    }

    public static int zzh(zzjnf zzjnfVar, int i, Object obj) {
        int iZzA = zzjii.zzA(i << 3);
        if (zzjnfVar == zzjnf.zzj) {
            iZzA += iZzA;
        }
        return iZzA + zzi(zzjnfVar, obj);
    }

    public static int zzi(zzjnf zzjnfVar, Object obj) {
        int iZzb;
        int iZzA;
        switch (zzjix.zzb[zzjnfVar.ordinal()]) {
            case 1:
                ((Double) obj).getClass();
                int i = zzjii.zzf;
                return 8;
            case 2:
                ((Float) obj).getClass();
                int i2 = zzjii.zzf;
                return 4;
            case 3:
                return zzjii.zzB(((Long) obj).longValue());
            case 4:
                return zzjii.zzB(((Long) obj).longValue());
            case 5:
                return zzjii.zzB(((Integer) obj).intValue());
            case 6:
                ((Long) obj).getClass();
                int i3 = zzjii.zzf;
                return 8;
            case 7:
                ((Integer) obj).getClass();
                int i4 = zzjii.zzf;
                return 4;
            case 8:
                ((Boolean) obj).getClass();
                int i5 = zzjii.zzf;
                return 1;
            case 9:
                return ((zzjlg) obj).zzau();
            case 10:
                if (!(obj instanceof zzjko)) {
                    return zzjii.zzD((zzjlg) obj);
                }
                iZzb = ((zzjko) obj).zzb();
                iZzA = zzjii.zzA(iZzb);
                break;
            case 11:
                if (!(obj instanceof zzjhx)) {
                    return zzjii.zzC((String) obj);
                }
                int i6 = zzjii.zzf;
                iZzb = ((zzjhx) obj).zzc();
                iZzA = zzjii.zzA(iZzb);
                break;
            case 12:
                if (!(obj instanceof zzjhx)) {
                    int i7 = zzjii.zzf;
                    iZzb = ((byte[]) obj).length;
                    iZzA = zzjii.zzA(iZzb);
                    break;
                } else {
                    int i8 = zzjii.zzf;
                    iZzb = ((zzjhx) obj).zzc();
                    iZzA = zzjii.zzA(iZzb);
                    break;
                }
            case 13:
                return zzjii.zzA(((Integer) obj).intValue());
            case 14:
                ((Integer) obj).getClass();
                int i9 = zzjii.zzf;
                return 4;
            case 15:
                ((Long) obj).getClass();
                int i10 = zzjii.zzf;
                return 8;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                return zzjii.zzA((iIntValue >> 31) ^ (iIntValue + iIntValue));
            case 17:
                long jLongValue = ((Long) obj).longValue();
                return zzjii.zzB((jLongValue >> 63) ^ (jLongValue + jLongValue));
            case 18:
                return obj instanceof zzjjy ? zzjii.zzB(((zzjjy) obj).zza()) : zzjii.zzB(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
        return iZzA + iZzb;
    }

    public static int zzj(zzjiy zzjiyVar, Object obj) {
        zzjnf zzjnfVarZzb = zzjiyVar.zzb();
        int iZza = zzjiyVar.zza();
        if (!zzjiyVar.zzd()) {
            return zzh(zzjnfVarZzb, iZza, obj);
        }
        List list = (List) obj;
        int size = list.size();
        int i = 0;
        if (!zzjiyVar.zze()) {
            int iZzh = 0;
            while (i < size) {
                iZzh += zzh(zzjnfVarZzb, iZza, list.get(i));
                i++;
            }
            return iZzh;
        }
        if (list.isEmpty()) {
            return 0;
        }
        int iZzi = 0;
        while (i < size) {
            iZzi += zzi(zzjnfVarZzb, list.get(i));
            i++;
        }
        return zzjii.zzA(iZza << 3) + iZzi + zzjii.zzA(iZzi);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0047 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void zzk(zzjiy zzjiyVar, Object obj) {
        boolean z;
        zzjnf zzjnfVarZzb = zzjiyVar.zzb();
        byte[] bArr = zzjkh.zzd;
        obj.getClass();
        switch (zzjix.zza[zzjnfVarZzb.zza().ordinal()]) {
            case 1:
                z = obj instanceof Integer;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzjiyVar.zza()), zzjiyVar.zzb().zza(), obj.getClass().getName()));
            case 2:
                z = obj instanceof Long;
                if (z) {
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzjiyVar.zza()), zzjiyVar.zzb().zza(), obj.getClass().getName()));
            case 3:
                z = obj instanceof Float;
                if (z) {
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzjiyVar.zza()), zzjiyVar.zzb().zza(), obj.getClass().getName()));
            case 4:
                z = obj instanceof Double;
                if (z) {
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzjiyVar.zza()), zzjiyVar.zzb().zza(), obj.getClass().getName()));
            case 5:
                z = obj instanceof Boolean;
                if (z) {
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzjiyVar.zza()), zzjiyVar.zzb().zza(), obj.getClass().getName()));
            case 6:
                z = obj instanceof String;
                if (z) {
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzjiyVar.zza()), zzjiyVar.zzb().zza(), obj.getClass().getName()));
            case 7:
                if ((obj instanceof zzjhx) || (obj instanceof byte[])) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzjiyVar.zza()), zzjiyVar.zzb().zza(), obj.getClass().getName()));
            case 8:
                if ((obj instanceof Integer) || (obj instanceof zzjjy)) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzjiyVar.zza()), zzjiyVar.zzb().zza(), obj.getClass().getName()));
            case 9:
                if ((obj instanceof zzjlg) || (obj instanceof zzjko)) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzjiyVar.zza()), zzjiyVar.zzb().zza(), obj.getClass().getName()));
            default:
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzjiyVar.zza()), zzjiyVar.zzb().zza(), obj.getClass().getName()));
        }
    }

    private static boolean zzl(Map.Entry entry) {
        zzjiy zzjiyVar = (zzjiy) entry.getKey();
        if (zzjiyVar.zzc() != zzjng.MESSAGE) {
            return true;
        }
        if (!zzjiyVar.zzd()) {
            return zzm(entry.getValue());
        }
        List list = (List) entry.getValue();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!zzm(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    private static boolean zzm(Object obj) {
        if (obj instanceof zzjlh) {
            return ((zzjlh) obj).zzaN();
        }
        if (obj instanceof zzjko) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    private final int zzn(Map.Entry entry) {
        int i;
        int iZzA;
        int iZzA2;
        zzjiy zzjiyVar = (zzjiy) entry.getKey();
        Object value = entry.getValue();
        if (zzjiyVar.zzc() != zzjng.MESSAGE || zzjiyVar.zzd() || zzjiyVar.zze()) {
            return zzj(zzjiyVar, value);
        }
        if (value instanceof zzjko) {
            int iZza = ((zzjiy) entry.getKey()).zza();
            int iZzA3 = zzjii.zzA(8);
            i = iZzA3 + iZzA3;
            iZzA = zzjii.zzA(16) + zzjii.zzA(iZza);
            int iZzA4 = zzjii.zzA(24);
            int iZzb = ((zzjko) value).zzb();
            iZzA2 = iZzA4 + zzjii.zzA(iZzb) + iZzb;
        } else {
            int iZza2 = ((zzjiy) entry.getKey()).zza();
            int iZzA5 = zzjii.zzA(8);
            i = iZzA5 + iZzA5;
            iZzA = zzjii.zzA(16) + zzjii.zzA(iZza2);
            iZzA2 = zzjii.zzA(24) + zzjii.zzD((zzjlg) value);
        }
        return i + iZzA + iZzA2;
    }

    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzjiz zzjizVar = new zzjiz();
        zzjmi zzjmiVar = this.zza;
        int iZzc = zzjmiVar.zzc();
        for (int i = 0; i < iZzc; i++) {
            Map.Entry entryZzd = zzjmiVar.zzd(i);
            zzjizVar.zzd((zzjiy) ((zzjmf) entryZzd).zza(), entryZzd.getValue());
        }
        for (Map.Entry entry : zzjmiVar.zze()) {
            zzjizVar.zzd((zzjiy) entry.getKey(), entry.getValue());
        }
        zzjizVar.zzc = this.zzc;
        return zzjizVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzjiz) {
            return this.zza.equals(((zzjiz) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final void zzb() {
        if (this.zzb) {
            return;
        }
        zzjmi zzjmiVar = this.zza;
        int iZzc = zzjmiVar.zzc();
        for (int i = 0; i < iZzc; i++) {
            Object value = zzjmiVar.zzd(i).getValue();
            if (value instanceof zzjjo) {
                ((zzjjo) value).zzaq();
            }
        }
        Iterator it = zzjmiVar.zze().iterator();
        while (it.hasNext()) {
            Object value2 = ((Map.Entry) it.next()).getValue();
            if (value2 instanceof zzjjo) {
                ((zzjjo) value2).zzaq();
            }
        }
        zzjmiVar.zza();
        this.zzb = true;
    }

    public final Iterator zzc() {
        zzjmi zzjmiVar = this.zza;
        return zzjmiVar.isEmpty() ? Collections.emptyIterator() : this.zzc ? new zzjkn(zzjmiVar.entrySet().iterator()) : zzjmiVar.entrySet().iterator();
    }

    public final void zzd(zzjiy zzjiyVar, Object obj) {
        if (!zzjiyVar.zzd()) {
            zzk(zzjiyVar, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            List list = (List) obj;
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                Object obj2 = list.get(i);
                zzk(zzjiyVar, obj2);
                arrayList.add(obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof zzjko) {
            this.zzc = true;
        }
        this.zza.put(zzjiyVar, obj);
    }

    public final boolean zze() {
        zzjmi zzjmiVar = this.zza;
        int iZzc = zzjmiVar.zzc();
        for (int i = 0; i < iZzc; i++) {
            if (!zzl(zzjmiVar.zzd(i))) {
                return false;
            }
        }
        Iterator it = zzjmiVar.zze().iterator();
        while (it.hasNext()) {
            if (!zzl((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public final int zzg() {
        zzjmi zzjmiVar = this.zza;
        int iZzc = zzjmiVar.zzc();
        int iZzn = 0;
        for (int i = 0; i < iZzc; i++) {
            iZzn += zzn(zzjmiVar.zzd(i));
        }
        Iterator it = zzjmiVar.zze().iterator();
        while (it.hasNext()) {
            iZzn += zzn((Map.Entry) it.next());
        }
        return iZzn;
    }

    private zzjiz(boolean z) {
        zzb();
        zzb();
    }
}
