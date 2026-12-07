package com.google.android.gms.internal.wear_companion;

import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes3.dex */
public final class zzjeb implements zzjbn {
    private static final zzjbn zza;
    private static final zzjbn zzb;
    private final zzjck zzc;
    private final ConcurrentMap zzd = new ConcurrentHashMap();

    static {
        byte[] bArr = null;
        zza = new zzjea(bArr);
        zzb = new zzjea(bArr);
    }

    public zzjeb(zzjck zzjckVar) {
        this.zzc = zzjckVar;
    }

    private static zzjbo zzd(Class cls) {
        return (zzjbo) cls.getAnnotation(zzjbo.class);
    }

    private static Object zze(zzjck zzjckVar, Class cls) {
        return zzjckVar.zzb(zzjgu.zzd(cls), true).zza();
    }

    private final zzjbn zzf(Class cls, zzjbn zzjbnVar) {
        zzjbn zzjbnVar2 = (zzjbn) this.zzd.putIfAbsent(cls, zzjbnVar);
        return zzjbnVar2 != null ? zzjbnVar2 : zzjbnVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbn
    public final zzjbm zza(zzjal zzjalVar, zzjgu zzjguVar) {
        zzjbo zzjboVarZzd = zzd(zzjguVar.zza());
        if (zzjboVarZzd == null) {
            return null;
        }
        return zzb(this.zzc, zzjalVar, zzjguVar, zzjboVarZzd, true);
    }

    public final zzjbm zzb(zzjck zzjckVar, zzjal zzjalVar, zzjgu zzjguVar, zzjbo zzjboVar, boolean z) {
        zzjaz zzjazVar;
        zzjbm zzjbmVarZza;
        Object objZze = zze(zzjckVar, zzjboVar.zza());
        boolean z2 = objZze instanceof zzjbm;
        boolean zZzb = zzjboVar.zzb();
        if (z2) {
            zzjbmVarZza = (zzjbm) objZze;
        } else if (objZze instanceof zzjbn) {
            zzjbn zzjbnVarZzf = (zzjbn) objZze;
            if (z) {
                zzjbnVarZzf = zzf(zzjguVar.zza(), zzjbnVarZzf);
            }
            zzjbmVarZza = zzjbnVarZzf.zza(zzjalVar, zzjguVar);
        } else {
            if (objZze instanceof zzjaz) {
                zzjazVar = (zzjaz) objZze;
            } else {
                if (!(objZze instanceof zzjaq)) {
                    String name = objZze.getClass().getName();
                    String string = zzjguVar.toString();
                    StringBuilder sb = new StringBuilder(name.length() + 62 + String.valueOf(string).length() + 99);
                    sb.append("Invalid attempt to bind an instance of ");
                    sb.append(name);
                    sb.append(" as a @JsonAdapter for ");
                    sb.append(string);
                    sb.append(". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
                    throw new IllegalArgumentException(sb.toString());
                }
                zzjazVar = null;
            }
            zzjew zzjewVar = new zzjew(zzjazVar, objZze instanceof zzjaq ? (zzjaq) objZze : null, zzjalVar, zzjguVar, z ? zza : zzb, zZzb);
            zZzb = false;
            zzjbmVarZza = zzjewVar;
        }
        return (zzjbmVarZza == null || !zZzb) ? zzjbmVarZza : zzjbmVarZza.zze();
    }

    public final boolean zzc(zzjgu zzjguVar, zzjbn zzjbnVar) {
        Objects.requireNonNull(zzjguVar);
        Objects.requireNonNull(zzjbnVar);
        if (zzjbnVar == zza) {
            return true;
        }
        Class clsZza = zzjguVar.zza();
        zzjbn zzjbnVar2 = (zzjbn) this.zzd.get(clsZza);
        if (zzjbnVar2 != null) {
            return zzjbnVar2 == zzjbnVar;
        }
        zzjbo zzjboVarZzd = zzd(clsZza);
        if (zzjboVarZzd == null) {
            return false;
        }
        Class clsZza2 = zzjboVarZzd.zza();
        return zzjbn.class.isAssignableFrom(clsZza2) && zzf(clsZza, (zzjbn) zze(this.zzc, clsZza2)) == zzjbnVar;
    }
}
