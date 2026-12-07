package com.google.android.gms.internal.wearable_oem;

import com.google.android.gms.internal.wearable_oem.zzbg;
import com.google.android.gms.internal.wearable_oem.zzbh;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes3.dex */
public abstract class zzbg<MessageType extends zzbh<MessageType, BuilderType>, BuilderType extends zzbg<MessageType, BuilderType>> implements zzdw {
    private static void zza(List list, int i) {
        int size = list.size() - i;
        StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 26);
        sb.append("Element at index ");
        sb.append(size);
        sb.append(" is null.");
        String string = sb.toString();
        int size2 = list.size();
        while (true) {
            size2--;
            if (size2 < i) {
                throw new NullPointerException(string);
            }
            list.remove(size2);
        }
    }

    public static void zzp(Iterable iterable, List list) {
        byte[] bArr = zzdb.zzb;
        iterable.getClass();
        if (!(iterable instanceof zzdj)) {
            if (iterable instanceof zzee) {
                list.addAll((Collection) iterable);
                return;
            }
            int size = ((Collection) iterable).size();
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(list.size() + size);
            } else if (list instanceof zzeg) {
                ((zzeg) list).zze(list.size() + size);
            }
            int size2 = list.size();
            if (!(iterable instanceof RandomAccess)) {
                for (Object obj : iterable) {
                    if (obj == null) {
                        zza(list, size2);
                    }
                    list.add(obj);
                }
                return;
            }
            List list2 = (List) iterable;
            int size3 = list2.size();
            for (int i = 0; i < size3; i++) {
                Object obj2 = list2.get(i);
                if (obj2 == null) {
                    zza(list, size2);
                }
                list.add(obj2);
            }
            return;
        }
        List listZza = ((zzdj) iterable).zza();
        zzdj zzdjVar = (zzdj) list;
        int size4 = list.size();
        for (Object obj3 : listZza) {
            if (obj3 == null) {
                int size5 = zzdjVar.size() - size4;
                StringBuilder sb = new StringBuilder(String.valueOf(size5).length() + 26);
                sb.append("Element at index ");
                sb.append(size5);
                sb.append(" is null.");
                String string = sb.toString();
                int size6 = zzdjVar.size();
                while (true) {
                    size6--;
                    if (size6 < size4) {
                        throw new NullPointerException(string);
                    }
                    zzdjVar.remove(size6);
                }
            } else if (obj3 instanceof zzbu) {
                zzdjVar.zzb();
            } else if (obj3 instanceof byte[]) {
                byte[] bArr2 = (byte[]) obj3;
                zzbu.zzi(bArr2, 0, bArr2.length);
                zzdjVar.zzb();
            } else {
                zzdjVar.add((String) obj3);
            }
        }
    }

    @Override // 
    public abstract zzbg zzo();
}
