package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.internal.wear_companion.zzjha;
import com.google.android.gms.internal.wear_companion.zzjhb;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes3.dex */
public abstract class zzjha<MessageType extends zzjhb<MessageType, BuilderType>, BuilderType extends zzjha<MessageType, BuilderType>> implements zzjlf {
    public static void zzL(Iterable iterable, List list) {
        byte[] bArr = zzjkh.zzd;
        iterable.getClass();
        if (iterable instanceof zzjkq) {
            List listZzc = ((zzjkq) iterable).zzc();
            zzjkq zzjkqVar = (zzjkq) list;
            int size = list.size();
            for (Object obj : listZzc) {
                if (obj == null) {
                    int size2 = zzjkqVar.size() - size;
                    StringBuilder sb = new StringBuilder(String.valueOf(size2).length() + 26);
                    sb.append("Element at index ");
                    sb.append(size2);
                    sb.append(" is null.");
                    String string = sb.toString();
                    int size3 = zzjkqVar.size();
                    while (true) {
                        size3--;
                        if (size3 < size) {
                            throw new NullPointerException(string);
                        }
                        zzjkqVar.remove(size3);
                    }
                } else if (obj instanceof zzjhx) {
                    zzjkqVar.zzb((zzjhx) obj);
                } else if (obj instanceof byte[]) {
                    byte[] bArr2 = (byte[]) obj;
                    zzjkqVar.zzb(zzjhx.zzp(bArr2, 0, bArr2.length));
                } else {
                    zzjkqVar.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof zzjlp) {
            list.addAll((Collection) iterable);
            return;
        }
        if (iterable instanceof Collection) {
            int size4 = ((Collection) iterable).size();
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(list.size() + size4);
            } else if (list instanceof zzjls) {
                ((zzjls) list).zze(list.size() + size4);
            }
        }
        int size5 = list.size();
        if (!(iterable instanceof List) || !(iterable instanceof RandomAccess)) {
            for (Object obj2 : iterable) {
                if (obj2 == null) {
                    zza(list, size5);
                }
                list.add(obj2);
            }
            return;
        }
        List list2 = (List) iterable;
        int size6 = list2.size();
        for (int i = 0; i < size6; i++) {
            Object obj3 = list2.get(i);
            if (obj3 == null) {
                zza(list, size5);
            }
            list.add(obj3);
        }
    }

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

    @Override // 
    public abstract zzjha zzK();
}
