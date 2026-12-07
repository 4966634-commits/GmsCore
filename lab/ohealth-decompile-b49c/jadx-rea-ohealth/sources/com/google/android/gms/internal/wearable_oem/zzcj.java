package com.google.android.gms.internal.wearable_oem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
final class zzcj {
    private static final zzcj zzd = new zzcj(true);
    final zzep zza = new zzel();
    boolean zzb;
    boolean zzc;

    private zzcj() {
    }

    public static zzcj zza() {
        return zzd;
    }

    public static int zzg(zzci zzciVar, Object obj) {
        zzciVar.zzb();
        int iZza = zzciVar.zza();
        if (!zzciVar.zzd()) {
            zzbz.zzv(iZza << 3);
            zzfe zzfeVar = zzfe.zza;
            zzff zzffVar = zzff.INT;
            throw null;
        }
        List list = (List) obj;
        int size = list.size();
        if (zzciVar.zze()) {
            if (!list.isEmpty()) {
                if (size <= 0) {
                    return zzbz.zzv(iZza << 3) + zzbz.zzv(0);
                }
                list.get(0);
                zzfe zzfeVar2 = zzfe.zza;
                zzff zzffVar2 = zzff.INT;
                throw null;
            }
        } else if (size > 0) {
            list.get(0);
            zzbz.zzv(iZza << 3);
            zzfe zzfeVar3 = zzfe.zza;
            zzff zzffVar3 = zzff.INT;
            throw null;
        }
        return 0;
    }

    private static boolean zzh(Map.Entry entry) {
        zzci zzciVar = (zzci) entry.getKey();
        if (zzciVar.zzc() != zzff.MESSAGE) {
            return true;
        }
        if (!zzciVar.zzd()) {
            return zzi(entry.getValue());
        }
        List list = (List) entry.getValue();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!zzi(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    private static boolean zzi(Object obj) {
        if (obj instanceof zzdy) {
            return ((zzdy) obj).zzag();
        }
        if (obj instanceof zzdh) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    private static final int zzj(Map.Entry entry) {
        int i;
        int iZzv;
        int iZzv2;
        int iZzT;
        int iZzv3;
        zzci zzciVar = (zzci) entry.getKey();
        Object value = entry.getValue();
        if (zzciVar.zzc() != zzff.MESSAGE || zzciVar.zzd() || zzciVar.zze()) {
            return zzg(zzciVar, value);
        }
        if (value instanceof zzdh) {
            int iZza = ((zzci) entry.getKey()).zza();
            int iZzv4 = zzbz.zzv(8);
            i = iZzv4 + iZzv4;
            iZzv = zzbz.zzv(16) + zzbz.zzv(iZza);
            iZzv2 = zzbz.zzv(24);
            iZzT = ((zzdh) value).zzb();
            iZzv3 = zzbz.zzv(iZzT);
        } else {
            int iZza2 = ((zzci) entry.getKey()).zza();
            int iZzv5 = zzbz.zzv(8);
            i = iZzv5 + iZzv5;
            iZzv = zzbz.zzv(16) + zzbz.zzv(iZza2);
            iZzv2 = zzbz.zzv(24);
            iZzT = ((zzdx) value).zzT();
            iZzv3 = zzbz.zzv(iZzT);
        }
        return i + iZzv + iZzv2 + iZzv3 + iZzT;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0047 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void zzk(zzci zzciVar, Object obj) {
        boolean z;
        zzciVar.zzb();
        byte[] bArr = zzdb.zzb;
        obj.getClass();
        zzfe zzfeVar = zzfe.zza;
        zzff zzffVar = zzff.INT;
        switch (r0.zza()) {
            case INT:
                z = obj instanceof Integer;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzciVar.zza()), zzciVar.zzb().zza(), obj.getClass().getName()));
            case LONG:
                z = obj instanceof Long;
                if (z) {
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzciVar.zza()), zzciVar.zzb().zza(), obj.getClass().getName()));
            case FLOAT:
                z = obj instanceof Float;
                if (z) {
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzciVar.zza()), zzciVar.zzb().zza(), obj.getClass().getName()));
            case DOUBLE:
                z = obj instanceof Double;
                if (z) {
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzciVar.zza()), zzciVar.zzb().zza(), obj.getClass().getName()));
            case BOOLEAN:
                z = obj instanceof Boolean;
                if (z) {
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzciVar.zza()), zzciVar.zzb().zza(), obj.getClass().getName()));
            case STRING:
                z = obj instanceof String;
                if (z) {
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzciVar.zza()), zzciVar.zzb().zza(), obj.getClass().getName()));
            case BYTE_STRING:
                if ((obj instanceof zzbu) || (obj instanceof byte[])) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzciVar.zza()), zzciVar.zzb().zza(), obj.getClass().getName()));
            case ENUM:
                if ((obj instanceof Integer) || (obj instanceof zzcv)) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzciVar.zza()), zzciVar.zzb().zza(), obj.getClass().getName()));
            case MESSAGE:
                if ((obj instanceof zzdx) || (obj instanceof zzdh)) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzciVar.zza()), zzciVar.zzb().zza(), obj.getClass().getName()));
            default:
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzciVar.zza()), zzciVar.zzb().zza(), obj.getClass().getName()));
        }
    }

    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzcj zzcjVar = new zzcj();
        zzep zzepVar = this.zza;
        int iZzc = zzepVar.zzc();
        for (int i = 0; i < iZzc; i++) {
            Map.Entry entryZzd = zzepVar.zzd(i);
            zzcjVar.zzd((zzci) ((zzem) entryZzd).zza(), entryZzd.getValue());
        }
        for (Map.Entry entry : zzepVar.zze()) {
            zzcjVar.zzd((zzci) entry.getKey(), entry.getValue());
        }
        zzcjVar.zzc = this.zzc;
        return zzcjVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzcj) {
            return this.zza.equals(((zzcj) obj).zza);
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
        zzep zzepVar = this.zza;
        int iZzc = zzepVar.zzc();
        for (int i = 0; i < iZzc; i++) {
            Object value = zzepVar.zzd(i).getValue();
            if (value instanceof zzcr) {
                ((zzcr) value).zzP();
            }
        }
        Iterator it = zzepVar.zze().iterator();
        while (it.hasNext()) {
            Object value2 = ((Map.Entry) it.next()).getValue();
            if (value2 instanceof zzcr) {
                ((zzcr) value2).zzP();
            }
        }
        zzepVar.zza();
        this.zzb = true;
    }

    public final Iterator zzc() {
        zzep zzepVar = this.zza;
        return zzepVar.isEmpty() ? Collections.emptyIterator() : this.zzc ? new zzdg(zzepVar.entrySet().iterator()) : zzepVar.entrySet().iterator();
    }

    public final void zzd(zzci zzciVar, Object obj) {
        if (!zzciVar.zzd()) {
            zzk(zzciVar, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            List list = (List) obj;
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                Object obj2 = list.get(i);
                zzk(zzciVar, obj2);
                arrayList.add(obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof zzdh) {
            this.zzc = true;
        }
        this.zza.put(zzciVar, obj);
    }

    public final boolean zze() {
        zzep zzepVar = this.zza;
        int iZzc = zzepVar.zzc();
        for (int i = 0; i < iZzc; i++) {
            if (!zzh(zzepVar.zzd(i))) {
                return false;
            }
        }
        Iterator it = zzepVar.zze().iterator();
        while (it.hasNext()) {
            if (!zzh((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public final int zzf() {
        zzep zzepVar = this.zza;
        int iZzc = zzepVar.zzc();
        int iZzj = 0;
        for (int i = 0; i < iZzc; i++) {
            iZzj += zzj(zzepVar.zzd(i));
        }
        Iterator it = zzepVar.zze().iterator();
        while (it.hasNext()) {
            iZzj += zzj((Map.Entry) it.next());
        }
        return iZzj;
    }

    private zzcj(boolean z) {
        zzb();
        zzb();
    }
}
