package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.n1;
import com.oplus.aiunit.vision.cds;
import com.oplus.aiunit.vision.fvr;
import com.oplus.aiunit.vision.jas;
import com.oplus.aiunit.vision.p4s;
import com.oplus.aiunit.vision.y7s;
import com.oplus.aiunit.vision.yds;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes3.dex */
public abstract class n1<MessageType extends n1<MessageType, BuilderType>, BuilderType extends fvr<MessageType, BuilderType>> implements jas {
    protected int zza = 0;

    public static <T> void h(Iterable<T> iterable, List<? super T> list) {
        p4s.e(iterable);
        if (iterable instanceof y7s) {
            List<?> listZza = ((y7s) iterable).zza();
            y7s y7sVar = (y7s) list;
            int size = list.size();
            for (Object obj : listZza) {
                if (obj == null) {
                    String str = "Element at index " + (y7sVar.size() - size) + " is null.";
                    for (int size2 = y7sVar.size() - 1; size2 >= size; size2--) {
                        y7sVar.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                if (obj instanceof zzhx) {
                    y7sVar.f0((zzhx) obj);
                } else if (obj instanceof byte[]) {
                    y7sVar.f0(zzhx.zza((byte[]) obj));
                } else {
                    y7sVar.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof cds) {
            list.addAll((Collection) iterable);
            return;
        }
        if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
            ((ArrayList) list).ensureCapacity(list.size() + ((Collection) iterable).size());
        }
        int size3 = list.size();
        for (T t : iterable) {
            if (t == null) {
                String str2 = "Element at index " + (list.size() - size3) + " is null.";
                for (int size4 = list.size() - 1; size4 >= size3; size4--) {
                    list.remove(size4);
                }
                throw new NullPointerException(str2);
            }
            list.add(t);
        }
    }

    @Override // com.oplus.aiunit.vision.jas
    public final zzhx f() {
        try {
            q1 q1VarZzc = zzhx.zzc(a());
            e(q1VarZzc.b());
            return q1VarZzc.a();
        } catch (IOException e) {
            throw new RuntimeException("Serializing " + this.getClass().getName() + " to a ByteString threw an IOException (should never happen).", e);
        }
    }

    public int g(yds ydsVar) {
        int i = i();
        if (i != -1) {
            return i;
        }
        int iZza = ydsVar.zza(this);
        k(iZza);
        return iZza;
    }

    public int i() {
        throw new UnsupportedOperationException();
    }

    public final byte[] j() {
        try {
            byte[] bArr = new byte[a()];
            zzir zzirVarH = zzir.H(bArr);
            e(zzirVarH);
            zzirVarH.I();
            return bArr;
        } catch (IOException e) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a byte array threw an IOException (should never happen).", e);
        }
    }

    public void k(int i) {
        throw new UnsupportedOperationException();
    }
}
