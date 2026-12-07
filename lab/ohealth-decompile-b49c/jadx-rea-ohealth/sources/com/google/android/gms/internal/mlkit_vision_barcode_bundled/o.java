package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.o;
import com.oplus.aiunit.vision.ccr;
import com.oplus.aiunit.vision.dnr;
import com.oplus.aiunit.vision.eqr;
import com.oplus.aiunit.vision.fkr;
import com.oplus.aiunit.vision.frr;
import com.oplus.aiunit.vision.gbr;
import com.oplus.aiunit.vision.h3r;
import com.oplus.aiunit.vision.hbr;
import com.oplus.aiunit.vision.i8r;
import com.oplus.aiunit.vision.lkr;
import com.oplus.aiunit.vision.n9r;
import com.oplus.aiunit.vision.ncr;
import com.oplus.aiunit.vision.odr;
import com.oplus.aiunit.vision.s7r;
import com.oplus.aiunit.vision.sir;
import com.oplus.aiunit.vision.tcr;
import com.oplus.aiunit.vision.xbr;
import com.oplus.aiunit.vision.xir;
import com.oplus.aiunit.vision.zar;
import com.oplus.aiunit.vision.zjr;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public abstract class o<MessageType extends o<MessageType, BuilderType>, BuilderType extends zar<MessageType, BuilderType>> extends h<MessageType, BuilderType> {
    private static final Map zzb = new ConcurrentHashMap();
    private int zzd = -1;
    protected eqr zzc = eqr.c();

    public static o A(o oVar, byte[] bArr, int i, int i2, i8r i8rVar) throws zzer {
        if (i2 == 0) {
            return oVar;
        }
        o oVarK = oVar.k();
        try {
            dnr dnrVarB = zjr.a().b(oVarK.getClass());
            dnrVarB.b(oVarK, bArr, 0, i2, new h3r(i8rVar));
            dnrVarB.a(oVarK);
            return oVarK;
        } catch (zzer e) {
            throw e;
        } catch (zzgr e2) {
            throw e2.zza();
        } catch (IOException e3) {
            if (e3.getCause() instanceof zzer) {
                throw ((zzer) e3.getCause());
            }
            throw new zzer(e3);
        } catch (IndexOutOfBoundsException unused) {
            throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    public static hbr i(xir xirVar, Object obj, xir xirVar2, ccr ccrVar, int i, zzhf zzhfVar, Class cls) {
        return new hbr(xirVar, obj, xirVar2, new gbr(null, i, zzhfVar, false, false), cls);
    }

    public static o j(Class cls) throws ClassNotFoundException {
        Map map = zzb;
        o oVar = (o) map.get(cls);
        if (oVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                oVar = (o) map.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (oVar != null) {
            return oVar;
        }
        o oVar2 = (o) ((o) frr.j(cls)).B(6, null, null);
        if (oVar2 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, oVar2);
        return oVar2;
    }

    public static o l(o oVar, byte[] bArr, i8r i8rVar) throws zzer {
        o oVarA = A(oVar, bArr, 0, bArr.length, i8rVar);
        if (oVarA == null || x(oVarA, true)) {
            return oVarA;
        }
        throw new zzgr(oVarA).zza();
    }

    public static ncr m() {
        return n9r.b();
    }

    public static ncr n(ncr ncrVar) {
        int size = ncrVar.size();
        return ncrVar.zzd(size == 0 ? 10 : size + size);
    }

    public static tcr o() {
        return xbr.b();
    }

    public static odr p() {
        return fkr.a();
    }

    public static odr q(odr odrVar) {
        int size = odrVar.size();
        return odrVar.zzd(size == 0 ? 10 : size + size);
    }

    public static Object r(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static Object s(xir xirVar, String str, Object[] objArr) {
        return new lkr(xirVar, str, objArr);
    }

    public static void v(Class cls, o oVar) {
        oVar.u();
        zzb.put(cls, oVar);
    }

    public static final boolean x(o oVar, boolean z) {
        byte bByteValue = ((Byte) oVar.B(1, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zZzk = zjr.a().b(oVar.getClass()).zzk(oVar);
        if (z) {
            oVar.B(2, true != zZzk ? null : oVar, null);
        }
        return zZzk;
    }

    public abstract Object B(int i, Object obj, Object obj2);

    @Override // com.oplus.aiunit.vision.bjr
    public final /* synthetic */ xir a() {
        return (o) B(6, null, null);
    }

    @Override // com.oplus.aiunit.vision.xir
    public final /* synthetic */ sir b() {
        zar zarVar = (zar) B(5, null, null);
        zarVar.f(this);
        return zarVar;
    }

    @Override // com.oplus.aiunit.vision.xir
    public final void c(k kVar) throws IOException {
        zjr.a().b(getClass()).e(this, s7r.B(kVar));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.h
    public final int d(dnr dnrVar) {
        if (y()) {
            int iZza = dnrVar.zza(this);
            if (iZza >= 0) {
                return iZza;
            }
            throw new IllegalStateException("serialized size must be non-negative, was " + iZza);
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iZza2 = dnrVar.zza(this);
        if (iZza2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | iZza2;
            return iZza2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iZza2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return zjr.a().b(getClass()).d(this, (o) obj);
    }

    public final int f() {
        return zjr.a().b(getClass()).zzb(this);
    }

    public final zar g() {
        return (zar) B(5, null, null);
    }

    public final zar h() {
        zar zarVar = (zar) B(5, null, null);
        zarVar.f(this);
        return zarVar;
    }

    public final int hashCode() {
        if (y()) {
            return f();
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int iF = f();
        this.zza = iF;
        return iF;
    }

    public final o k() {
        return (o) B(4, null, null);
    }

    public final void t() {
        zjr.a().b(getClass()).a(this);
        u();
    }

    public final String toString() {
        return r.a(this, super.toString());
    }

    public final void u() {
        this.zzd &= Integer.MAX_VALUE;
    }

    public final void w(int i) {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    public final boolean y() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    public final int z(dnr dnrVar) {
        return zjr.a().b(getClass()).zza(this);
    }

    @Override // com.oplus.aiunit.vision.xir
    public final int zzF() {
        if (y()) {
            int iZ = z(null);
            if (iZ >= 0) {
                return iZ;
            }
            throw new IllegalStateException("serialized size must be non-negative, was " + iZ);
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iZ2 = z(null);
        if (iZ2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | iZ2;
            return iZ2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iZ2);
    }

    @Override // com.oplus.aiunit.vision.xir
    public final /* synthetic */ sir zzZ() {
        return (zar) B(5, null, null);
    }

    @Override // com.oplus.aiunit.vision.bjr
    public final boolean zzad() {
        return x(this, true);
    }
}
