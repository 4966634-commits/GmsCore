package com.google.android.gms.internal.wearable_oem;

import com.google.android.gms.internal.wearable_oem.zzcn;
import com.google.android.gms.internal.wearable_oem.zzcr;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public abstract class zzcr<MessageType extends zzcr<MessageType, BuilderType>, BuilderType extends zzcn<MessageType, BuilderType>> extends zzbh<MessageType, BuilderType> {
    private static final Map zzd = new ConcurrentHashMap();
    private int zzb = -1;
    protected zzeu zzc = zzeu.zza();

    public static zzcr zzU(Class cls) throws ClassNotFoundException {
        Map map = zzd;
        zzcr zzcrVar = (zzcr) map.get(cls);
        if (zzcrVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzcrVar = (zzcr) map.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (zzcrVar != null) {
            return zzcrVar;
        }
        zzcr zzcrVar2 = (zzcr) ((zzcr) zzfa.zzc(cls)).zzG(6, null, null);
        if (zzcrVar2 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, zzcrVar2);
        return zzcrVar2;
    }

    public static void zzV(Class cls, zzcr zzcrVar) {
        zzcrVar.zzM();
        zzd.put(cls, zzcrVar);
    }

    public static Object zzW(zzdx zzdxVar, String str, Object[] objArr) {
        return new zzeh(zzdxVar, str, objArr);
    }

    public static Object zzX(Method method, Object obj, Object... objArr) {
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

    public static zzcz zzY() {
        return zzdm.zzd();
    }

    public static zzcx zzZ() {
        return zzcl.zzd();
    }

    private final int zza(zzei zzeiVar) {
        return zzef.zza().zzb(getClass()).zze(this);
    }

    public static zzda zzaa() {
        return zzeg.zzd();
    }

    public static zzda zzab(zzda zzdaVar) {
        int size = zzdaVar.size();
        return zzdaVar.zzg(size + size);
    }

    public static zzcr zzac(zzcr zzcrVar, byte[] bArr) throws zzdd {
        int length = bArr.length;
        int i = zzce.zzb;
        int i2 = zzbj.zza;
        zzcr zzcrVarZzc = zzc(zzcrVar, bArr, 0, length, zzce.zza);
        zzd(zzcrVarZzc);
        return zzcrVarZzc;
    }

    public static zzcr zzad(zzcr zzcrVar, byte[] bArr, zzce zzceVar) throws zzdd {
        zzcr zzcrVarZzc = zzc(zzcrVar, bArr, 0, bArr.length, zzceVar);
        zzd(zzcrVarZzc);
        return zzcrVarZzc;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean zzb(zzcr zzcrVar, boolean z) {
        byte bByteValue = ((Byte) zzcrVar.zzG(1, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zZzk = zzef.zza().zzb(zzcrVar.getClass()).zzk(zzcrVar);
        if (z) {
            zzcrVar.zzG(2, true != zZzk ? null : zzcrVar, null);
        }
        return zZzk;
    }

    private static zzcr zzc(zzcr zzcrVar, byte[] bArr, int i, int i2, zzce zzceVar) throws zzdd {
        if (i2 == 0) {
            return zzcrVar;
        }
        zzcr zzcrVarZzN = zzcrVar.zzN();
        try {
            zzei zzeiVarZzb = zzef.zza().zzb(zzcrVarZzN.getClass());
            zzeiVarZzb.zzi(zzcrVarZzN, bArr, 0, i2, new zzbk(zzceVar));
            zzeiVarZzb.zzj(zzcrVarZzN);
            return zzcrVarZzN;
        } catch (zzdd e) {
            throw e;
        } catch (zzes e2) {
            throw e2.zza();
        } catch (IOException e3) {
            if (e3.getCause() instanceof zzdd) {
                throw ((zzdd) e3.getCause());
            }
            throw new zzdd(e3);
        } catch (IndexOutOfBoundsException unused) {
            throw new zzdd("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    private static zzcr zzd(zzcr zzcrVar) throws zzdd {
        if (zzcrVar == null || zzb(zzcrVar, true)) {
            return zzcrVar;
        }
        throw new zzes(zzcrVar).zza();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return zzef.zza().zzb(getClass()).zzb(this, (zzcr) obj);
    }

    public final int hashCode() {
        if (zzL()) {
            return zzO();
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int iZzO = zzO();
        this.zza = iZzO;
        return iZzO;
    }

    public final String toString() {
        return zzdz.zza(this, super.toString());
    }

    public abstract Object zzG(int i, Object obj, Object obj2);

    @Override // com.google.android.gms.internal.wearable_oem.zzbh
    public final int zzJ(zzei zzeiVar) {
        if (zzL()) {
            int iZze = zzeiVar.zze(this);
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
        int iZze2 = zzeiVar.zze(this);
        if (iZze2 >= 0) {
            this.zzb = (this.zzb & Integer.MIN_VALUE) | iZze2;
            return iZze2;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(iZze2).length() + 42);
        sb2.append("serialized size must be non-negative, was ");
        sb2.append(iZze2);
        throw new IllegalStateException(sb2.toString());
    }

    public final boolean zzL() {
        return (this.zzb & Integer.MIN_VALUE) != 0;
    }

    public final void zzM() {
        this.zzb &= Integer.MAX_VALUE;
    }

    public final zzcr zzN() {
        return (zzcr) zzG(4, null, null);
    }

    public final int zzO() {
        return zzef.zza().zzb(getClass()).zzc(this);
    }

    public final void zzP() {
        zzef.zza().zzb(getClass()).zzj(this);
        zzM();
    }

    public final zzcn zzQ() {
        return (zzcn) zzG(5, null, null);
    }

    public final void zzR(int i) {
        this.zzb = (this.zzb & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzdx
    public final void zzS(zzbz zzbzVar) throws IOException {
        zzef.zza().zzb(getClass()).zzf(this, zzca.zza(zzbzVar));
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzdx
    public final int zzT() {
        if (zzL()) {
            int iZza = zza(null);
            if (iZza >= 0) {
                return iZza;
            }
            StringBuilder sb = new StringBuilder(String.valueOf(iZza).length() + 42);
            sb.append("serialized size must be non-negative, was ");
            sb.append(iZza);
            throw new IllegalStateException(sb.toString());
        }
        int i = this.zzb & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iZza2 = zza(null);
        if (iZza2 >= 0) {
            this.zzb = (this.zzb & Integer.MIN_VALUE) | iZza2;
            return iZza2;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(iZza2).length() + 42);
        sb2.append("serialized size must be non-negative, was ");
        sb2.append(iZza2);
        throw new IllegalStateException(sb2.toString());
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzdx
    public final /* synthetic */ zzdw zzae() {
        return (zzcn) zzG(5, null, null);
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzdy
    public final boolean zzag() {
        return zzb(this, true);
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzdy
    public final /* synthetic */ zzdx zzah() {
        return (zzcr) zzG(6, null, null);
    }
}
