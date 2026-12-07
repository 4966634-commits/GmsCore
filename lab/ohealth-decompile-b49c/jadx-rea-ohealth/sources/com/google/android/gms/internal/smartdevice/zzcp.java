package com.google.android.gms.internal.smartdevice;

import com.google.android.gms.internal.smartdevice.zzck;
import com.google.android.gms.internal.smartdevice.zzcp;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public abstract class zzcp<MessageType extends zzcp<MessageType, BuilderType>, BuilderType extends zzck<MessageType, BuilderType>> extends zzbg<MessageType, BuilderType> {
    private static final Map zzb = new ConcurrentHashMap();
    private int zzd = -1;
    protected zzep zzc = zzep.zza();

    public static final boolean zzB(zzcp zzcpVar, boolean z) {
        byte bByteValue = ((Byte) zzcpVar.dynamicMethod(zzco.GET_MEMOIZED_IS_INITIALIZED, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zZzj = zzdz.zza().zzb(zzcpVar.getClass()).zzj(zzcpVar);
        if (z) {
            zzcpVar.dynamicMethod(zzco.SET_MEMOIZED_IS_INITIALIZED, true != zZzj ? null : zzcpVar, null);
        }
        return zZzj;
    }

    private static zzcp zza(zzcp zzcpVar) throws zzcx {
        if (zzcpVar == null || zzB(zzcpVar, true)) {
            return zzcpVar;
        }
        throw new zzen(zzcpVar).zza();
    }

    private static zzcp zzb(zzcp zzcpVar, byte[] bArr, int i, int i2, zzcc zzccVar) throws zzcx {
        if (i2 == 0) {
            return zzcpVar;
        }
        zzcp zzcpVarZzk = zzcpVar.zzk();
        try {
            zzec zzecVarZzb = zzdz.zza().zzb(zzcpVarZzk.getClass());
            zzecVarZzb.zzh(zzcpVarZzk, bArr, 0, i2, new zzbk(zzccVar));
            zzecVarZzb.zze(zzcpVarZzk);
            return zzcpVarZzk;
        } catch (zzcx e) {
            if (e.zzb()) {
                throw new zzcx(e);
            }
            throw e;
        } catch (zzen e2) {
            throw e2.zza();
        } catch (IOException e3) {
            if (e3.getCause() instanceof zzcx) {
                throw ((zzcx) e3.getCause());
            }
            throw new zzcx(e3);
        } catch (IndexOutOfBoundsException unused) {
            throw new zzcx("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    public static zzcp zzj(Class cls) throws ClassNotFoundException {
        Map map = zzb;
        zzcp zzcpVar = (zzcp) map.get(cls);
        if (zzcpVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzcpVar = (zzcp) map.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (zzcpVar != null) {
            return zzcpVar;
        }
        zzcp zzcpVar2 = (zzcp) ((zzcp) zzev.zzg(cls)).dynamicMethod(zzco.GET_DEFAULT_INSTANCE, null, null);
        if (zzcpVar2 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, zzcpVar2);
        return zzcpVar2;
    }

    public static zzcp zzl(zzcp zzcpVar, InputStream inputStream) throws IOException {
        zzcp zzcpVarZzk;
        int i = zzcc.zzb;
        int i2 = zzdz.zza;
        zzcc zzccVar = zzcc.zza;
        try {
            int i3 = inputStream.read();
            if (i3 == -1) {
                zzcpVarZzk = null;
            } else {
                zzbz zzbzVarZzG = zzbz.zzG(new zzbe(inputStream, zzbz.zzE(i3, inputStream)), 4096);
                zzcpVarZzk = zzcpVar.zzk();
                try {
                    zzec zzecVarZzb = zzdz.zza().zzb(zzcpVarZzk.getClass());
                    zzecVarZzb.zzg(zzcpVarZzk, zzca.zzq(zzbzVarZzG), zzccVar);
                    zzecVarZzb.zze(zzcpVarZzk);
                    zzbzVarZzG.zzy(0);
                } catch (zzcx e) {
                    if (e.zzb()) {
                        throw new zzcx(e);
                    }
                    throw e;
                } catch (zzen e2) {
                    throw e2.zza();
                } catch (IOException e3) {
                    if (e3.getCause() instanceof zzcx) {
                        throw ((zzcx) e3.getCause());
                    }
                    throw new zzcx(e3);
                } catch (RuntimeException e4) {
                    if (e4.getCause() instanceof zzcx) {
                        throw ((zzcx) e4.getCause());
                    }
                    throw e4;
                }
            }
            zza(zzcpVarZzk);
            return zzcpVarZzk;
        } catch (zzcx e5) {
            if (e5.zzb()) {
                throw new zzcx(e5);
            }
            throw e5;
        } catch (IOException e6) {
            throw new zzcx(e6);
        }
    }

    public static zzcp zzm(zzcp zzcpVar, InputStream inputStream, zzcc zzccVar) throws IOException {
        zzcp zzcpVarZzk;
        try {
            int i = inputStream.read();
            if (i == -1) {
                zzcpVarZzk = null;
            } else {
                zzbz zzbzVarZzG = zzbz.zzG(new zzbe(inputStream, zzbz.zzE(i, inputStream)), 4096);
                zzcpVarZzk = zzcpVar.zzk();
                try {
                    zzec zzecVarZzb = zzdz.zza().zzb(zzcpVarZzk.getClass());
                    zzecVarZzb.zzg(zzcpVarZzk, zzca.zzq(zzbzVarZzG), zzccVar);
                    zzecVarZzb.zze(zzcpVarZzk);
                    zzbzVarZzG.zzy(0);
                } catch (zzcx e) {
                    if (e.zzb()) {
                        throw new zzcx(e);
                    }
                    throw e;
                } catch (zzen e2) {
                    throw e2.zza();
                } catch (IOException e3) {
                    if (e3.getCause() instanceof zzcx) {
                        throw ((zzcx) e3.getCause());
                    }
                    throw new zzcx(e3);
                } catch (RuntimeException e4) {
                    if (e4.getCause() instanceof zzcx) {
                        throw ((zzcx) e4.getCause());
                    }
                    throw e4;
                }
            }
            zza(zzcpVarZzk);
            return zzcpVarZzk;
        } catch (zzcx e5) {
            if (e5.zzb()) {
                throw new zzcx(e5);
            }
            throw e5;
        } catch (IOException e6) {
            throw new zzcx(e6);
        }
    }

    public static zzcp zzn(zzcp zzcpVar, zzbu zzbuVar) throws zzcx {
        int i = zzcc.zzb;
        int i2 = zzdz.zza;
        zzcc zzccVar = zzcc.zza;
        zzbz zzbzVarZzg = zzbuVar.zzg();
        zzcp zzcpVarZzk = zzcpVar.zzk();
        try {
            zzec zzecVarZzb = zzdz.zza().zzb(zzcpVarZzk.getClass());
            zzecVarZzb.zzg(zzcpVarZzk, zzca.zzq(zzbzVarZzg), zzccVar);
            zzecVarZzb.zze(zzcpVarZzk);
            zzbzVarZzg.zzy(0);
            zza(zzcpVarZzk);
            zza(zzcpVarZzk);
            return zzcpVarZzk;
        } catch (zzcx e) {
            if (e.zzb()) {
                throw new zzcx(e);
            }
            throw e;
        } catch (zzen e2) {
            throw e2.zza();
        } catch (IOException e3) {
            if (e3.getCause() instanceof zzcx) {
                throw ((zzcx) e3.getCause());
            }
            throw new zzcx(e3);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof zzcx) {
                throw ((zzcx) e4.getCause());
            }
            throw e4;
        }
    }

    public static zzcp zzo(zzcp zzcpVar, InputStream inputStream) throws zzcx {
        zzbz zzbzVarZzG = zzbz.zzG(inputStream, 4096);
        int i = zzcc.zzb;
        int i2 = zzdz.zza;
        zzcc zzccVar = zzcc.zza;
        zzcp zzcpVarZzk = zzcpVar.zzk();
        try {
            zzec zzecVarZzb = zzdz.zza().zzb(zzcpVarZzk.getClass());
            zzecVarZzb.zzg(zzcpVarZzk, zzca.zzq(zzbzVarZzG), zzccVar);
            zzecVarZzb.zze(zzcpVarZzk);
            zza(zzcpVarZzk);
            return zzcpVarZzk;
        } catch (zzcx e) {
            if (e.zzb()) {
                throw new zzcx(e);
            }
            throw e;
        } catch (zzen e2) {
            throw e2.zza();
        } catch (IOException e3) {
            if (e3.getCause() instanceof zzcx) {
                throw ((zzcx) e3.getCause());
            }
            throw new zzcx(e3);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof zzcx) {
                throw ((zzcx) e4.getCause());
            }
            throw e4;
        }
    }

    public static zzcp zzp(zzcp zzcpVar, byte[] bArr) throws zzcx {
        int length = bArr.length;
        int i = zzcc.zzb;
        int i2 = zzdz.zza;
        zzcp zzcpVarZzb = zzb(zzcpVar, bArr, 0, length, zzcc.zza);
        zza(zzcpVarZzb);
        return zzcpVarZzb;
    }

    public static zzcp zzq(zzcp zzcpVar, zzbu zzbuVar, zzcc zzccVar) throws zzcx {
        zzbz zzbzVarZzg = zzbuVar.zzg();
        zzcp zzcpVarZzk = zzcpVar.zzk();
        try {
            zzec zzecVarZzb = zzdz.zza().zzb(zzcpVarZzk.getClass());
            zzecVarZzb.zzg(zzcpVarZzk, zzca.zzq(zzbzVarZzg), zzccVar);
            zzecVarZzb.zze(zzcpVarZzk);
            zzbzVarZzg.zzy(0);
            zza(zzcpVarZzk);
            return zzcpVarZzk;
        } catch (zzcx e) {
            if (e.zzb()) {
                throw new zzcx(e);
            }
            throw e;
        } catch (zzen e2) {
            throw e2.zza();
        } catch (IOException e3) {
            if (e3.getCause() instanceof zzcx) {
                throw ((zzcx) e3.getCause());
            }
            throw new zzcx(e3);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof zzcx) {
                throw ((zzcx) e4.getCause());
            }
            throw e4;
        }
    }

    public static zzcp zzr(zzcp zzcpVar, zzbz zzbzVar, zzcc zzccVar) throws zzcx {
        zzcp zzcpVarZzk = zzcpVar.zzk();
        try {
            zzec zzecVarZzb = zzdz.zza().zzb(zzcpVarZzk.getClass());
            zzecVarZzb.zzg(zzcpVarZzk, zzca.zzq(zzbzVar), zzccVar);
            zzecVarZzb.zze(zzcpVarZzk);
            zza(zzcpVarZzk);
            return zzcpVarZzk;
        } catch (zzcx e) {
            if (e.zzb()) {
                throw new zzcx(e);
            }
            throw e;
        } catch (zzen e2) {
            throw e2.zza();
        } catch (IOException e3) {
            if (e3.getCause() instanceof zzcx) {
                throw ((zzcx) e3.getCause());
            }
            throw new zzcx(e3);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof zzcx) {
                throw ((zzcx) e4.getCause());
            }
            throw e4;
        }
    }

    public static zzcp zzs(zzcp zzcpVar, InputStream inputStream, zzcc zzccVar) throws zzcx {
        zzbz zzbzVarZzG = zzbz.zzG(inputStream, 4096);
        zzcp zzcpVarZzk = zzcpVar.zzk();
        try {
            zzec zzecVarZzb = zzdz.zza().zzb(zzcpVarZzk.getClass());
            zzecVarZzb.zzg(zzcpVarZzk, zzca.zzq(zzbzVarZzG), zzccVar);
            zzecVarZzb.zze(zzcpVarZzk);
            zza(zzcpVarZzk);
            return zzcpVarZzk;
        } catch (zzcx e) {
            if (e.zzb()) {
                throw new zzcx(e);
            }
            throw e;
        } catch (zzen e2) {
            throw e2.zza();
        } catch (IOException e3) {
            if (e3.getCause() instanceof zzcx) {
                throw ((zzcx) e3.getCause());
            }
            throw new zzcx(e3);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof zzcx) {
                throw ((zzcx) e4.getCause());
            }
            throw e4;
        }
    }

    public static zzcp zzt(zzcp zzcpVar, ByteBuffer byteBuffer, zzcc zzccVar) throws zzcx {
        zzbz zzbzVarZzH;
        int i = zzbz.zzd;
        boolean z = false;
        if (byteBuffer.hasArray()) {
            zzbzVarZzH = zzbz.zzH(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining(), false);
        } else if (byteBuffer.isDirect() && zzev.zzy()) {
            zzbzVarZzH = new zzbx(byteBuffer, z, null);
        } else {
            int iRemaining = byteBuffer.remaining();
            byte[] bArr = new byte[iRemaining];
            byteBuffer.duplicate().get(bArr);
            zzbzVarZzH = zzbz.zzH(bArr, 0, iRemaining, true);
        }
        zzcp zzcpVarZzk = zzcpVar.zzk();
        try {
            zzec zzecVarZzb = zzdz.zza().zzb(zzcpVarZzk.getClass());
            zzecVarZzb.zzg(zzcpVarZzk, zzca.zzq(zzbzVarZzH), zzccVar);
            zzecVarZzb.zze(zzcpVarZzk);
            zza(zzcpVarZzk);
            zza(zzcpVarZzk);
            return zzcpVarZzk;
        } catch (zzcx e) {
            if (e.zzb()) {
                throw new zzcx(e);
            }
            throw e;
        } catch (zzen e2) {
            throw e2.zza();
        } catch (IOException e3) {
            if (e3.getCause() instanceof zzcx) {
                throw ((zzcx) e3.getCause());
            }
            throw new zzcx(e3);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof zzcx) {
                throw ((zzcx) e4.getCause());
            }
            throw e4;
        }
    }

    public static zzcp zzu(zzcp zzcpVar, byte[] bArr, zzcc zzccVar) throws zzcx {
        zzcp zzcpVarZzb = zzb(zzcpVar, bArr, 0, bArr.length, zzccVar);
        zza(zzcpVarZzb);
        return zzcpVarZzb;
    }

    public static Object zzv(Method method, Object obj, Object... objArr) {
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

    public static Object zzw(zzdr zzdrVar, String str, Object[] objArr) {
        return new zzea(zzdrVar, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", objArr);
    }

    public static void zzz(Class cls, zzcp zzcpVar) {
        zzcpVar.zzy();
        zzb.put(cls, zzcpVar);
    }

    public abstract Object dynamicMethod(zzco zzcoVar, Object obj, Object obj2);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return zzdz.zza().zzb(getClass()).zzi(this, (zzcp) obj);
    }

    public final int hashCode() {
        if (zzC()) {
            return zzg();
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int iZzg = zzg();
        this.zza = iZzg;
        return iZzg;
    }

    public final String toString() {
        return zzdt.zza(this, super.toString());
    }

    public final void zzA(int i) {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    public final boolean zzC() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    @Override // com.google.android.gms.internal.smartdevice.zzds
    public final /* synthetic */ zzdr zzf() {
        return (zzcp) dynamicMethod(zzco.GET_DEFAULT_INSTANCE, null, null);
    }

    public final int zzg() {
        return zzdz.zza().zzb(getClass()).zza(this);
    }

    public final zzck zzh() {
        return (zzck) dynamicMethod(zzco.NEW_BUILDER, null, null);
    }

    @Override // com.google.android.gms.internal.smartdevice.zzds
    public final boolean zzi() {
        return zzB(this, true);
    }

    public final zzcp zzk() {
        return (zzcp) dynamicMethod(zzco.NEW_MUTABLE_INSTANCE, null, null);
    }

    public final void zzx() {
        zzdz.zza().zzb(getClass()).zze(this);
        zzy();
    }

    public final void zzy() {
        this.zzd &= Integer.MAX_VALUE;
    }
}
