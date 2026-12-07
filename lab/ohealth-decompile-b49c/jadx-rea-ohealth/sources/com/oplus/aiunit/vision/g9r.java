package com.oplus.aiunit.vision;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdf;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhf;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhg;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public final class g9r {
    public static final g9r d = new g9r(true);
    public final fpr a = new snr();
    public boolean b;
    public boolean c;

    public g9r() {
    }

    public static int a(c9r c9rVar, Object obj) {
        int iZzd;
        int iA;
        zzhf zzhfVarZzd = c9rVar.zzd();
        int iZza = c9rVar.zza();
        c9rVar.zzg();
        int iA2 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.a(iZza << 3);
        if (zzhfVarZzd == zzhf.zzj) {
            Charset charset = pdr.a;
            if (((xir) obj) instanceof g2r) {
                throw null;
            }
            iA2 += iA2;
        }
        zzhg zzhgVar = zzhg.INT;
        int iB = 4;
        switch (zzhfVarZzd.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                iB = 8;
                return iA2 + iB;
            case 1:
                ((Float) obj).getClass();
                return iA2 + iB;
            case 2:
                iB = com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.b(((Long) obj).longValue());
                return iA2 + iB;
            case 3:
                iB = com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.b(((Long) obj).longValue());
                return iA2 + iB;
            case 4:
                iB = com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.b(((Integer) obj).intValue());
                return iA2 + iB;
            case 5:
                ((Long) obj).getClass();
                iB = 8;
                return iA2 + iB;
            case 6:
                ((Integer) obj).getClass();
                return iA2 + iB;
            case 7:
                ((Boolean) obj).getClass();
                iB = 1;
                return iA2 + iB;
            case 8:
                if (!(obj instanceof zzdf)) {
                    iB = com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.C((String) obj);
                    return iA2 + iB;
                }
                iZzd = ((zzdf) obj).zzd();
                iA = com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.a(iZzd);
                iB = iA + iZzd;
                return iA2 + iB;
            case 9:
                iB = ((xir) obj).zzF();
                return iA2 + iB;
            case 10:
                if (!(obj instanceof per)) {
                    iB = com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.A((xir) obj);
                    return iA2 + iB;
                }
                iZzd = ((per) obj).a();
                iA = com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.a(iZzd);
                iB = iA + iZzd;
                return iA2 + iB;
            case 11:
                if (obj instanceof zzdf) {
                    iZzd = ((zzdf) obj).zzd();
                    iA = com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.a(iZzd);
                } else {
                    iZzd = ((byte[]) obj).length;
                    iA = com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.a(iZzd);
                }
                iB = iA + iZzd;
                return iA2 + iB;
            case 12:
                iB = com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.a(((Integer) obj).intValue());
                return iA2 + iB;
            case 13:
                iB = obj instanceof acr ? com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.b(((acr) obj).zza()) : com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.b(((Integer) obj).intValue());
                return iA2 + iB;
            case 14:
                ((Integer) obj).getClass();
                return iA2 + iB;
            case 15:
                ((Long) obj).getClass();
                iB = 8;
                return iA2 + iB;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                iB = com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.a((iIntValue >> 31) ^ (iIntValue + iIntValue));
                return iA2 + iB;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                iB = com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.b((jLongValue >> 63) ^ (jLongValue + jLongValue));
                return iA2 + iB;
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static g9r d() {
        return d;
    }

    public static Object l(Object obj) {
        if (obj instanceof njr) {
            return ((njr) obj).zzc();
        }
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    public static boolean n(Map.Entry entry) {
        c9r c9rVar = (c9r) entry.getKey();
        if (c9rVar.zze() != zzhg.MESSAGE) {
            return true;
        }
        c9rVar.zzg();
        Object value = entry.getValue();
        if (value instanceof bjr) {
            return ((bjr) value).zzad();
        }
        if (value instanceof per) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    public static final int o(Map.Entry entry) {
        int i;
        int iA;
        int iA2;
        c9r c9rVar = (c9r) entry.getKey();
        Object value = entry.getValue();
        if (c9rVar.zze() != zzhg.MESSAGE) {
            return a(c9rVar, value);
        }
        c9rVar.zzg();
        c9rVar.zzf();
        if (value instanceof per) {
            int iZza = ((c9r) entry.getKey()).zza();
            int iA3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.a(8);
            i = iA3 + iA3;
            iA = com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.a(16) + com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.a(iZza);
            int iA4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.a(24);
            int iA5 = ((per) value).a();
            iA2 = iA4 + com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.a(iA5) + iA5;
        } else {
            int iZza2 = ((c9r) entry.getKey()).zza();
            int iA6 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.a(8);
            i = iA6 + iA6;
            iA = com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.a(16) + com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.a(iZza2);
            iA2 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.a(24) + com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.A((xir) value);
        }
        return i + iA + iA2;
    }

    public final int b() {
        int iC = this.a.c();
        int iO = 0;
        for (int i = 0; i < iC; i++) {
            iO += o(this.a.g(i));
        }
        Iterator it = this.a.d().iterator();
        while (it.hasNext()) {
            iO += o((Map.Entry) it.next());
        }
        return iO;
    }

    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final g9r clone() {
        g9r g9rVar = new g9r();
        int iC = this.a.c();
        for (int i = 0; i < iC; i++) {
            Map.Entry entryG = this.a.g(i);
            g9rVar.i((c9r) ((ynr) entryG).a(), entryG.getValue());
        }
        for (Map.Entry entry : this.a.d()) {
            g9rVar.i((c9r) entry.getKey(), entry.getValue());
        }
        g9rVar.c = this.c;
        return g9rVar;
    }

    public final Object e(c9r c9rVar) {
        Object obj = this.a.get(c9rVar);
        if (obj instanceof per) {
            throw null;
        }
        return obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g9r) {
            return this.a.equals(((g9r) obj).a);
        }
        return false;
    }

    public final Iterator f() {
        return this.a.isEmpty() ? Collections.emptyIterator() : this.c ? new ler(this.a.entrySet().iterator()) : this.a.entrySet().iterator();
    }

    public final void g() {
        if (this.b) {
            return;
        }
        int iC = this.a.c();
        for (int i = 0; i < iC; i++) {
            Map.Entry entryG = this.a.g(i);
            if (entryG.getValue() instanceof com.google.android.gms.internal.mlkit_vision_barcode_bundled.o) {
                ((com.google.android.gms.internal.mlkit_vision_barcode_bundled.o) entryG.getValue()).t();
            }
        }
        this.a.a();
        this.b = true;
    }

    public final void h(g9r g9rVar) {
        int iC = g9rVar.a.c();
        for (int i = 0; i < iC; i++) {
            m(g9rVar.a.g(i));
        }
        Iterator it = g9rVar.a.d().iterator();
        while (it.hasNext()) {
            m((Map.Entry) it.next());
        }
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
    
        if ((r4 instanceof com.oplus.aiunit.vision.acr) == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0034, code lost:
    
        if ((r4 instanceof byte[]) == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0048, code lost:
    
        if (r0 == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0022, code lost:
    
        if ((r4 instanceof com.oplus.aiunit.vision.per) == false) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(c9r c9rVar, Object obj) {
        boolean z;
        c9rVar.zzg();
        c9rVar.zzd();
        Charset charset = pdr.a;
        obj.getClass();
        zzhf zzhfVar = zzhf.zza;
        zzhg zzhgVar = zzhg.INT;
        switch (r0.zza()) {
            case INT:
                z = obj instanceof Integer;
                break;
            case LONG:
                z = obj instanceof Long;
                break;
            case FLOAT:
                z = obj instanceof Float;
                break;
            case DOUBLE:
                z = obj instanceof Double;
                break;
            case BOOLEAN:
                z = obj instanceof Boolean;
                break;
            case STRING:
                z = obj instanceof String;
                break;
            case BYTE_STRING:
                if (!(obj instanceof zzdf)) {
                    break;
                }
                if (obj instanceof per) {
                    this.c = true;
                }
                this.a.put(c9rVar, obj);
                return;
            case ENUM:
                if (!(obj instanceof Integer)) {
                    break;
                }
                if (obj instanceof per) {
                }
                this.a.put(c9rVar, obj);
                return;
            case MESSAGE:
                if (!(obj instanceof xir)) {
                    break;
                }
                if (obj instanceof per) {
                }
                this.a.put(c9rVar, obj);
                return;
            default:
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(c9rVar.zza()), c9rVar.zzd().zza(), obj.getClass().getName()));
        }
    }

    public final boolean j() {
        return this.b;
    }

    public final boolean k() {
        int iC = this.a.c();
        for (int i = 0; i < iC; i++) {
            if (!n(this.a.g(i))) {
                return false;
            }
        }
        Iterator it = this.a.d().iterator();
        while (it.hasNext()) {
            if (!n((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public final void m(Map.Entry entry) {
        c9r c9rVar = (c9r) entry.getKey();
        Object value = entry.getValue();
        boolean z = value instanceof per;
        c9rVar.zzg();
        if (c9rVar.zze() != zzhg.MESSAGE) {
            if (z) {
                throw new IllegalStateException("Lazy fields must be message-valued");
            }
            this.a.put(c9rVar, l(value));
            return;
        }
        Object objE = e(c9rVar);
        if (objE != null) {
            if (z) {
                throw null;
            }
            this.a.put(c9rVar, objE instanceof njr ? c9rVar.e((njr) objE, (njr) value) : c9rVar.b(((xir) objE).b(), (xir) value).zzj());
        } else {
            this.a.put(c9rVar, l(value));
            if (z) {
                this.c = true;
            }
        }
    }

    public g9r(boolean z) {
        g();
        g();
    }
}
