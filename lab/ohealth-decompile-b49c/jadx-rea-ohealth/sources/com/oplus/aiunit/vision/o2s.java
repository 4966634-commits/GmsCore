package com.oplus.aiunit.vision;

import com.google.android.gms.internal.measurement.zzhx;
import com.google.android.gms.internal.measurement.zzir;
import com.google.android.gms.internal.measurement.zzmo;
import com.google.android.gms.internal.measurement.zzmy;
import com.oplus.aiunit.vision.x2s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public final class o2s<T extends x2s<T>> {
    public static final o2s d = new o2s(true);
    public final res<T, Object> a;
    public boolean b;
    public boolean c;

    public o2s() {
        this.a = res.b(16);
    }

    public static int b(zzmo zzmoVar, int i, Object obj) {
        int iK0 = zzir.k0(i);
        if (zzmoVar == zzmo.zzj) {
            p4s.g((jas) obj);
            iK0 <<= 1;
        }
        return iK0 + c(zzmoVar, obj);
    }

    public static int c(zzmo zzmoVar, Object obj) {
        switch (b3s.b[zzmoVar.ordinal()]) {
            case 1:
                return zzir.c(((Double) obj).doubleValue());
            case 2:
                return zzir.d(((Float) obj).floatValue());
            case 3:
                return zzir.F(((Long) obj).longValue());
            case 4:
                return zzir.j0(((Long) obj).longValue());
            case 5:
                return zzir.T(((Integer) obj).intValue());
            case 6:
                return zzir.p(((Long) obj).longValue());
            case 7:
                return zzir.z(((Integer) obj).intValue());
            case 8:
                return zzir.v(((Boolean) obj).booleanValue());
            case 9:
                return zzir.s((jas) obj);
            case 10:
                return obj instanceof z5s ? zzir.r((z5s) obj) : zzir.G((jas) obj);
            case 11:
                return obj instanceof zzhx ? zzir.q((zzhx) obj) : zzir.u((String) obj);
            case 12:
                return obj instanceof zzhx ? zzir.q((zzhx) obj) : zzir.w((byte[]) obj);
            case 13:
                return zzir.o0(((Integer) obj).intValue());
            case 14:
                return zzir.b0(((Integer) obj).intValue());
            case 15:
                return zzir.W(((Long) obj).longValue());
            case 16:
                return zzir.g0(((Integer) obj).intValue());
            case 17:
                return zzir.e0(((Long) obj).longValue());
            case 18:
                return obj instanceof o4s ? zzir.e(((o4s) obj).zza()) : zzir.e(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int d(x2s<?> x2sVar, Object obj) {
        zzmo zzmoVarZzb = x2sVar.zzb();
        int iZza = x2sVar.zza();
        if (!x2sVar.zze()) {
            return b(zzmoVarZzb, iZza, obj);
        }
        List list = (List) obj;
        int iB = 0;
        if (!x2sVar.zzd()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                iB += b(zzmoVarZzb, iZza, it.next());
            }
            return iB;
        }
        if (list.isEmpty()) {
            return 0;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            iB += c(zzmoVarZzb, it2.next());
        }
        return zzir.k0(iZza) + iB + zzir.o0(iB);
    }

    public static int e(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        return (key.zzc() != zzmy.MESSAGE || key.zze() || key.zzd()) ? d(key, value) : value instanceof z5s ? zzir.k(entry.getKey().zza(), (z5s) value) : zzir.l(entry.getKey().zza(), (jas) value);
    }

    public static Object g(Object obj) {
        if (obj instanceof tbs) {
            return ((tbs) obj).zza();
        }
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    public static <T extends x2s<T>> o2s<T> i() {
        return d;
    }

    public static boolean l(Object obj) {
        if (obj instanceof oas) {
            return ((oas) obj).c();
        }
        if (obj instanceof z5s) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void n(T t, Object obj) {
        zzmo zzmoVarZzb = t.zzb();
        p4s.e(obj);
        boolean z = true;
        switch (b3s.a[zzmoVarZzb.zzb().ordinal()]) {
            case 1:
                z = obj instanceof Integer;
                break;
            case 2:
                z = obj instanceof Long;
                break;
            case 3:
                z = obj instanceof Float;
                break;
            case 4:
                z = obj instanceof Double;
                break;
            case 5:
                z = obj instanceof Boolean;
                break;
            case 6:
                z = obj instanceof String;
                break;
            case 7:
                if (!(obj instanceof zzhx) && !(obj instanceof byte[])) {
                    z = false;
                    break;
                }
                break;
            case 8:
                if (!(obj instanceof Integer) && !(obj instanceof o4s)) {
                }
                break;
            case 9:
                if (!(obj instanceof jas) && !(obj instanceof z5s)) {
                }
                break;
        }
        if (!z) {
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(t.zza()), t.zzb().zzb(), obj.getClass().getName()));
        }
    }

    public static <T extends x2s<T>> boolean o(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.zzc() != zzmy.MESSAGE) {
            return true;
        }
        if (!key.zze()) {
            return l(entry.getValue());
        }
        Iterator it = ((List) entry.getValue()).iterator();
        while (it.hasNext()) {
            if (!l(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final int a() {
        int iE = 0;
        for (int i = 0; i < this.a.g(); i++) {
            iE += e(this.a.h(i));
        }
        Iterator it = this.a.j().iterator();
        while (it.hasNext()) {
            iE += e((Map.Entry) it.next());
        }
        return iE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        o2s o2sVar = new o2s();
        for (int i = 0; i < this.a.g(); i++) {
            Map.Entry<K, Object> entryH = this.a.h(i);
            o2sVar.j((x2s) entryH.getKey(), entryH.getValue());
        }
        Iterator it = this.a.j().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            o2sVar.j((x2s) entry.getKey(), entry.getValue());
        }
        o2sVar.c = this.c;
        return o2sVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof o2s) {
            return this.a.equals(((o2s) obj).a);
        }
        return false;
    }

    public final Object f(T t) {
        Object obj = this.a.get(t);
        if (obj instanceof z5s) {
            throw new NoSuchMethodError();
        }
        return obj;
    }

    public final void h(o2s<T> o2sVar) {
        for (int i = 0; i < o2sVar.a.g(); i++) {
            k(o2sVar.a.h(i));
        }
        Iterator it = o2sVar.a.j().iterator();
        while (it.hasNext()) {
            k((Map.Entry) it.next());
        }
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final void j(T t, Object obj) {
        if (!t.zze()) {
            n(t, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                n(t, obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof z5s) {
            this.c = true;
        }
        this.a.put(t, obj);
    }

    public final void k(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        boolean z = value instanceof z5s;
        if (key.zze()) {
            if (z) {
                throw new IllegalStateException("Lazy fields can not be repeated");
            }
            Object objF = f(key);
            if (objF == null) {
                objF = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objF).add(g(it.next()));
            }
            this.a.put(key, objF);
            return;
        }
        if (key.zzc() != zzmy.MESSAGE) {
            if (z) {
                throw new IllegalStateException("Lazy fields must be message-valued");
            }
            this.a.put(key, g(value));
            return;
        }
        Object objF2 = f(key);
        if (objF2 != null) {
            if (z) {
                throw new NoSuchMethodError();
            }
            this.a.put(key, objF2 instanceof tbs ? key.d((tbs) objF2, (tbs) value) : key.g(((jas) objF2).d(), (jas) value).zzag());
        } else {
            this.a.put(key, g(value));
            if (z) {
                this.c = true;
            }
        }
    }

    public final Iterator<Map.Entry<T, Object>> m() {
        return this.c ? new r6s(this.a.m().iterator()) : this.a.m().iterator();
    }

    public final Iterator<Map.Entry<T, Object>> p() {
        return this.c ? new r6s(this.a.entrySet().iterator()) : this.a.entrySet().iterator();
    }

    public final void q() {
        if (this.b) {
            return;
        }
        for (int i = 0; i < this.a.g(); i++) {
            Map.Entry<K, Object> entryH = this.a.h(i);
            if (entryH.getValue() instanceof com.google.android.gms.internal.measurement.u1) {
                ((com.google.android.gms.internal.measurement.u1) entryH.getValue()).B();
            }
        }
        this.a.f();
        this.b = true;
    }

    public final boolean r() {
        return this.b;
    }

    public final boolean s() {
        for (int i = 0; i < this.a.g(); i++) {
            if (!o(this.a.h(i))) {
                return false;
            }
        }
        Iterator it = this.a.j().iterator();
        while (it.hasNext()) {
            if (!o((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public o2s(res<T, Object> resVar) {
        this.a = resVar;
        q();
    }

    public o2s(boolean z) {
        this(res.b(0));
        q();
    }
}
