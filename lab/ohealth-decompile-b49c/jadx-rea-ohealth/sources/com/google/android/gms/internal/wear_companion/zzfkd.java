package com.google.android.gms.internal.wear_companion;

import java.util.ArrayList;
import java.util.Iterator;
import org.apache.commons.codec.language.Soundex;

/* loaded from: classes3.dex */
final class zzfkd extends ArrayList implements zzfkc {
    private zzfkd() {
        throw null;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        for (int i = 0; i < size; i++) {
            zzfkc zzfkcVar = (zzfkc) get(i);
            if (sb.length() > 0) {
                sb.append(true != (zzfkcVar instanceof zzfkd) ? '.' : Soundex.SILENT_MARKER);
            }
            sb.append(zzfkcVar);
        }
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfkc
    public final int zza() {
        return 2;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfkc
    public final boolean zzb() {
        return size() == 0;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfkc
    public final int zzc(zzfkc zzfkcVar) {
        int iZzc;
        if (zzfkcVar == null) {
            if (size() == 0) {
                return 0;
            }
            return ((zzfkc) get(0)).zzc(null);
        }
        int iZza = zzfkcVar.zza();
        if (iZza == 0) {
            return -1;
        }
        if (iZza == 1) {
            return 1;
        }
        Iterator<E> it = iterator();
        Iterator<E> it2 = ((zzfkd) zzfkcVar).iterator();
        do {
            if (!it.hasNext() && !it2.hasNext()) {
                return 0;
            }
            zzfkc zzfkcVar2 = it.hasNext() ? (zzfkc) it.next() : null;
            zzfkc zzfkcVar3 = it2.hasNext() ? (zzfkc) it2.next() : null;
            iZzc = zzfkcVar2 == null ? zzfkcVar3 == null ? 0 : -zzfkcVar3.zzc(null) : zzfkcVar2.zzc(zzfkcVar3);
        } while (iZzc == 0);
        return iZzc;
    }

    public /* synthetic */ zzfkd(zzfka zzfkaVar) {
    }
}
