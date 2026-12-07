package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.internal.wear_companion.zzjji;
import com.google.android.gms.internal.wear_companion.zzjjo;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public abstract class zzjjo<MessageType extends zzjjo<MessageType, BuilderType>, BuilderType extends zzjji<MessageType, BuilderType>> extends zzjhb<MessageType, BuilderType> {
    public static final /* synthetic */ int zzd = 0;
    private static final Map zze = new ConcurrentHashMap();
    private int zzb = -1;
    protected zzjmt zzc = zzjmt.zza();

    public static zzjkc zzaA(zzjkc zzjkcVar) {
        int size = zzjkcVar.size();
        return zzjkcVar.zzh(size + size);
    }

    public static zzjkf zzaB() {
        return zzjkt.zzd();
    }

    public static zzjkb zzaC() {
        return zzjjd.zzd();
    }

    public static zzjjx zzaD() {
        return zzjik.zzd();
    }

    public static zzjjw zzaE() {
        return zzjhl.zzd();
    }

    public static zzjkg zzaF() {
        return zzjls.zzd();
    }

    public static zzjkg zzaG(zzjkg zzjkgVar) {
        int size = zzjkgVar.size();
        return zzjkgVar.zzh(size + size);
    }

    public static zzjjo zzaH(zzjjo zzjjoVar, zzjhx zzjhxVar) throws zzjkj {
        int i = zzjit.zzb;
        int i2 = zzjhf.zza;
        zzjit zzjitVar = zzjit.zza;
        zzjib zzjibVarZzm = zzjhxVar.zzm();
        zzjjo zzjjoVarZzao = zzjjoVar.zzao();
        try {
            zzjlz zzjlzVarZzb = zzjlr.zza().zzb(zzjjoVarZzao.getClass());
            zzjlzVarZzb.zzg(zzjjoVarZzao, zzjid.zza(zzjibVarZzm), zzjitVar);
            zzjlzVarZzb.zzk(zzjjoVarZzao);
            try {
                zzjibVarZzm.zzb(0);
                zzg(zzjjoVarZzao);
                zzg(zzjjoVarZzao);
                return zzjjoVarZzao;
            } catch (zzjkj e) {
                e.zza(zzjjoVarZzao);
                throw e;
            }
        } catch (zzjkj e2) {
            e = e2;
            if (e.zzc()) {
                e = new zzjkj(e);
            }
            e.zza(zzjjoVarZzao);
            throw e;
        } catch (zzjmr e3) {
            zzjkj zzjkjVarZza = e3.zza();
            zzjkjVarZza.zza(zzjjoVarZzao);
            throw zzjkjVarZza;
        } catch (IOException e4) {
            if (e4.getCause() instanceof zzjkj) {
                throw ((zzjkj) e4.getCause());
            }
            zzjkj zzjkjVar = new zzjkj(e4);
            zzjkjVar.zza(zzjjoVarZzao);
            throw zzjkjVar;
        } catch (RuntimeException e5) {
            if (e5.getCause() instanceof zzjkj) {
                throw ((zzjkj) e5.getCause());
            }
            throw e5;
        }
    }

    public static zzjjo zzaI(zzjjo zzjjoVar, byte[] bArr) throws zzjkj {
        int length = bArr.length;
        int i = zzjit.zzb;
        int i2 = zzjhf.zza;
        zzjjo zzjjoVarZze = zze(zzjjoVar, bArr, 0, length, zzjit.zza);
        zzg(zzjjoVarZze);
        return zzjjoVarZze;
    }

    public static zzjjo zzaJ(zzjjo zzjjoVar, InputStream inputStream) throws zzjkj {
        zzjib zzjibVarZzF = zzjib.zzF(inputStream, 4096);
        int i = zzjit.zzb;
        int i2 = zzjhf.zza;
        zzjit zzjitVar = zzjit.zza;
        zzjjo zzjjoVarZzao = zzjjoVar.zzao();
        try {
            zzjlz zzjlzVarZzb = zzjlr.zza().zzb(zzjjoVarZzao.getClass());
            zzjlzVarZzb.zzg(zzjjoVarZzao, zzjid.zza(zzjibVarZzF), zzjitVar);
            zzjlzVarZzb.zzk(zzjjoVarZzao);
            zzg(zzjjoVarZzao);
            return zzjjoVarZzao;
        } catch (zzjkj e) {
            e = e;
            if (e.zzc()) {
                e = new zzjkj(e);
            }
            e.zza(zzjjoVarZzao);
            throw e;
        } catch (zzjmr e2) {
            zzjkj zzjkjVarZza = e2.zza();
            zzjkjVarZza.zza(zzjjoVarZzao);
            throw zzjkjVarZza;
        } catch (IOException e3) {
            if (e3.getCause() instanceof zzjkj) {
                throw ((zzjkj) e3.getCause());
            }
            zzjkj zzjkjVar = new zzjkj(e3);
            zzjkjVar.zza(zzjjoVarZzao);
            throw zzjkjVar;
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof zzjkj) {
                throw ((zzjkj) e4.getCause());
            }
            throw e4;
        }
    }

    public static zzjjo zzav(Class cls) throws ClassNotFoundException {
        Map map = zze;
        zzjjo zzjjoVar = (zzjjo) map.get(cls);
        if (zzjjoVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzjjoVar = (zzjjo) map.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (zzjjoVar != null) {
            return zzjjoVar;
        }
        zzjjo zzjjoVar2 = (zzjjo) ((zzjjo) zzjmz.zzc(cls)).zzaP(zzjjn.zzf, null, null);
        if (zzjjoVar2 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, zzjjoVar2);
        return zzjjoVar2;
    }

    public static void zzaw(Class cls, zzjjo zzjjoVar) {
        zzjjoVar.zzam();
        zze.put(cls, zzjjoVar);
    }

    public static Object zzax(zzjlg zzjlgVar, String str, Object[] objArr) {
        return new zzjlt(zzjlgVar, str, objArr);
    }

    public static Object zzay(Method method, Object obj, Object... objArr) {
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

    public static zzjkc zzaz() {
        return zzjjv.zzd();
    }

    private final int zzc(zzjlz zzjlzVar) {
        return zzjlr.zza().zzb(getClass()).zze(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean zzd(zzjjo zzjjoVar, boolean z) {
        byte bByteValue = ((Byte) zzjjoVar.zzaP(zzjjn.zza, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zZzl = zzjlr.zza().zzb(zzjjoVar.getClass()).zzl(zzjjoVar);
        if (z) {
            zzjjoVar.zzaP(zzjjn.zzb, true != zZzl ? null : zzjjoVar, null);
        }
        return zZzl;
    }

    private static zzjjo zze(zzjjo zzjjoVar, byte[] bArr, int i, int i2, zzjit zzjitVar) throws zzjkj {
        if (i2 == 0) {
            return zzjjoVar;
        }
        zzjjo zzjjoVarZzao = zzjjoVar.zzao();
        try {
            zzjlz zzjlzVarZzb = zzjlr.zza().zzb(zzjjoVarZzao.getClass());
            zzjlzVarZzb.zzj(zzjjoVarZzao, bArr, 0, i2, new zzjhg(zzjitVar));
            zzjlzVarZzb.zzk(zzjjoVarZzao);
            return zzjjoVarZzao;
        } catch (zzjkj e) {
            zzjkj zzjkjVar = e;
            if (zzjkjVar.zzc()) {
                zzjkjVar = new zzjkj(zzjkjVar);
            }
            zzjkjVar.zza(zzjjoVarZzao);
            throw zzjkjVar;
        } catch (zzjmr e2) {
            zzjkj zzjkjVarZza = e2.zza();
            zzjkjVarZza.zza(zzjjoVarZzao);
            throw zzjkjVarZza;
        } catch (IOException e3) {
            if (e3.getCause() instanceof zzjkj) {
                throw ((zzjkj) e3.getCause());
            }
            zzjkj zzjkjVar2 = new zzjkj(e3);
            zzjkjVar2.zza(zzjjoVarZzao);
            throw zzjkjVar2;
        } catch (IndexOutOfBoundsException unused) {
            zzjkj zzjkjVar3 = new zzjkj("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            zzjkjVar3.zza(zzjjoVarZzao);
            throw zzjkjVar3;
        }
    }

    private static zzjjo zzg(zzjjo zzjjoVar) throws zzjkj {
        if (zzjjoVar == null || zzd(zzjjoVar, true)) {
            return zzjjoVar;
        }
        zzjkj zzjkjVarZza = new zzjmr(zzjjoVar).zza();
        zzjkjVarZza.zza(zzjjoVar);
        throw zzjkjVarZza;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return zzjlr.zza().zzb(getClass()).zzb(this, (zzjjo) obj);
    }

    public final int hashCode() {
        if (zzal()) {
            return zzap();
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int iZzap = zzap();
        this.zza = iZzap;
        return iZzap;
    }

    public final String toString() {
        return zzjli.zza(this, super.toString());
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlg
    public final void zzaL(zzjii zzjiiVar) throws IOException {
        zzjlr.zza().zzb(getClass()).zzf(this, zzjij.zza(zzjiiVar));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlg
    public final /* synthetic */ zzjlf zzaM() {
        return (zzjji) zzaP(zzjjn.zze, null, null);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlh
    public final boolean zzaN() {
        return zzd(this, true);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlh
    public final /* synthetic */ zzjlg zzaO() {
        return (zzjjo) zzaP(zzjjn.zzf, null, null);
    }

    public abstract Object zzaP(int i, Object obj, Object obj2);

    @Override // com.google.android.gms.internal.wear_companion.zzjhb
    public final int zzaj(zzjlz zzjlzVar) {
        if (zzal()) {
            int iZze = zzjlzVar.zze(this);
            if (iZze >= 0) {
                return iZze;
            }
            StringBuilder sb = new StringBuilder(String.valueOf(iZze).length() + 42);
            sb.append("serialized size must be non-negative, was ");
            sb.append(iZze);
            throw new IllegalStateException(sb.toString());
        }
        int i = this.zzb & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iZze2 = zzjlzVar.zze(this);
        if (iZze2 >= 0) {
            this.zzb = (this.zzb & Integer.MIN_VALUE) | iZze2;
            return iZze2;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(iZze2).length() + 42);
        sb2.append("serialized size must be non-negative, was ");
        sb2.append(iZze2);
        throw new IllegalStateException(sb2.toString());
    }

    public final boolean zzal() {
        return (this.zzb & Integer.MIN_VALUE) != 0;
    }

    public final void zzam() {
        this.zzb &= Integer.MAX_VALUE;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlg
    public final zzjlo zzan() {
        return (zzjlo) zzaP(zzjjn.zzg, null, null);
    }

    public final zzjjo zzao() {
        return (zzjjo) zzaP(zzjjn.zzd, null, null);
    }

    public final int zzap() {
        return zzjlr.zza().zzb(getClass()).zzc(this);
    }

    public final void zzaq() {
        zzjlr.zza().zzb(getClass()).zzk(this);
        zzam();
    }

    public final zzjji zzar() {
        return (zzjji) zzaP(zzjjn.zze, null, null);
    }

    public final zzjji zzas() {
        zzjji zzjjiVar = (zzjji) zzaP(zzjjn.zze, null, null);
        zzjjiVar.zzS(this);
        return zzjjiVar;
    }

    public final void zzat(int i) {
        this.zzb = (this.zzb & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlg
    public final int zzau() {
        if (zzal()) {
            int iZzc = zzc(null);
            if (iZzc >= 0) {
                return iZzc;
            }
            StringBuilder sb = new StringBuilder(String.valueOf(iZzc).length() + 42);
            sb.append("serialized size must be non-negative, was ");
            sb.append(iZzc);
            throw new IllegalStateException(sb.toString());
        }
        int i = this.zzb & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iZzc2 = zzc(null);
        if (iZzc2 >= 0) {
            this.zzb = (this.zzb & Integer.MIN_VALUE) | iZzc2;
            return iZzc2;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(iZzc2).length() + 42);
        sb2.append("serialized size must be non-negative, was ");
        sb2.append(iZzc2);
        throw new IllegalStateException(sb2.toString());
    }
}
