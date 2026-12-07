package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
final class zzjid implements zzjlu {
    private final zzjib zza;
    private int zzb;
    private int zzc;
    private int zzd = 0;

    private zzjid(zzjib zzjibVar) {
        byte[] bArr = zzjkh.zzd;
        this.zza = zzjibVar;
        zzjibVar.zze = this;
    }

    private final void zzQ(int i) throws IOException {
        if ((this.zzb & 7) != i) {
            throw new zzjki("Protocol message tag had invalid wire type.");
        }
    }

    private final void zzR(Object obj, zzjlz zzjlzVar, zzjit zzjitVar) throws IOException {
        zzjib zzjibVar = this.zza;
        int iZzo = zzjibVar.zzo();
        zzjibVar.zzI();
        int iZzz = zzjibVar.zzz(iZzo);
        zzjibVar.zza++;
        zzjlzVar.zzg(obj, this, zzjitVar);
        zzjibVar.zzb(0);
        zzjibVar.zza--;
        zzjibVar.zzA(iZzz);
    }

    private final Object zzS(zzjlz zzjlzVar, zzjit zzjitVar) throws IOException {
        Object objZza = zzjlzVar.zza();
        zzR(objZza, zzjlzVar, zzjitVar);
        zzjlzVar.zzk(objZza);
        return objZza;
    }

    private final void zzT(Object obj, zzjlz zzjlzVar, zzjit zzjitVar) throws IOException {
        int i = this.zzc;
        this.zzc = ((this.zzb >>> 3) << 3) | 4;
        try {
            zzjlzVar.zzg(obj, this, zzjitVar);
            if (this.zzb == this.zzc) {
            } else {
                throw new zzjkj("Failed to parse the message.");
            }
        } finally {
            this.zzc = i;
        }
    }

    private final void zzU(int i) throws IOException {
        if ((i & 7) != 0) {
            throw new zzjkj("Failed to parse the message.");
        }
    }

    private final Object zzV(zzjnf zzjnfVar, Class cls, zzjit zzjitVar) throws IOException {
        switch (zzjic.zza[zzjnfVar.ordinal()]) {
            case 1:
                return Boolean.valueOf(zzl());
            case 2:
                return zzq();
            case 3:
                return Double.valueOf(zze());
            case 4:
                return Integer.valueOf(zzs());
            case 5:
                return Integer.valueOf(zzk());
            case 6:
                return Long.valueOf(zzj());
            case 7:
                return Float.valueOf(zzf());
            case 8:
                return Integer.valueOf(zzi());
            case 9:
                return Long.valueOf(zzh());
            case 10:
                zzQ(2);
                return zzS(zzjlr.zza().zzb(cls), zzjitVar);
            case 11:
                return Integer.valueOf(zzt());
            case 12:
                return Long.valueOf(zzu());
            case 13:
                return Integer.valueOf(zzv());
            case 14:
                return Long.valueOf(zzw());
            case 15:
                return zzn();
            case 16:
                return Integer.valueOf(zzr());
            case 17:
                return Long.valueOf(zzg());
            default:
                throw new IllegalArgumentException("unsupported field type.");
        }
    }

    private final void zzW(int i) throws IOException {
        if ((i & 3) != 0) {
            throw new zzjkj("Failed to parse the message.");
        }
    }

    private final void zzX(int i) throws IOException {
        if (this.zza.zzC() != i) {
            throw new zzjkj("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    public static zzjid zza(zzjib zzjibVar) {
        Object obj = zzjibVar.zze;
        return obj != null ? (zzjid) obj : new zzjid(zzjibVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlu
    public final void zzA(List list) throws IOException {
        int iZza;
        int iZza2;
        if (list instanceof zzjkt) {
            zzjkt zzjktVar = (zzjkt) list;
            int i = this.zzb & 7;
            if (i != 0) {
                if (i != 2) {
                    throw new zzjki("Protocol message tag had invalid wire type.");
                }
                zzjib zzjibVar = this.zza;
                int iZzC = zzjibVar.zzC() + zzjibVar.zzo();
                do {
                    zzjktVar.zzf(zzjibVar.zzg());
                } while (zzjibVar.zzC() < iZzC);
                zzX(iZzC);
                return;
            }
            do {
                zzjib zzjibVar2 = this.zza;
                zzjktVar.zzf(zzjibVar2.zzg());
                if (zzjibVar2.zzB()) {
                    return;
                } else {
                    iZza2 = zzjibVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i2 = this.zzb & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new zzjki("Protocol message tag had invalid wire type.");
                }
                zzjib zzjibVar3 = this.zza;
                int iZzC2 = zzjibVar3.zzC() + zzjibVar3.zzo();
                do {
                    list.add(Long.valueOf(zzjibVar3.zzg()));
                } while (zzjibVar3.zzC() < iZzC2);
                zzX(iZzC2);
                return;
            }
            do {
                zzjib zzjibVar4 = this.zza;
                list.add(Long.valueOf(zzjibVar4.zzg()));
                if (zzjibVar4.zzB()) {
                    return;
                } else {
                    iZza = zzjibVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlu
    public final void zzB(List list) throws IOException {
        int iZza;
        int iZza2;
        if (list instanceof zzjjv) {
            zzjjv zzjjvVar = (zzjjv) list;
            int i = this.zzb & 7;
            if (i != 0) {
                if (i != 2) {
                    throw new zzjki("Protocol message tag had invalid wire type.");
                }
                zzjib zzjibVar = this.zza;
                int iZzC = zzjibVar.zzC() + zzjibVar.zzo();
                do {
                    zzjjvVar.zzg(zzjibVar.zzh());
                } while (zzjibVar.zzC() < iZzC);
                zzX(iZzC);
                return;
            }
            do {
                zzjib zzjibVar2 = this.zza;
                zzjjvVar.zzg(zzjibVar2.zzh());
                if (zzjibVar2.zzB()) {
                    return;
                } else {
                    iZza2 = zzjibVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i2 = this.zzb & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new zzjki("Protocol message tag had invalid wire type.");
                }
                zzjib zzjibVar3 = this.zza;
                int iZzC2 = zzjibVar3.zzC() + zzjibVar3.zzo();
                do {
                    list.add(Integer.valueOf(zzjibVar3.zzh()));
                } while (zzjibVar3.zzC() < iZzC2);
                zzX(iZzC2);
                return;
            }
            do {
                zzjib zzjibVar4 = this.zza;
                list.add(Integer.valueOf(zzjibVar4.zzh()));
                if (zzjibVar4.zzB()) {
                    return;
                } else {
                    iZza = zzjibVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlu
    public final void zzC(List list) throws IOException {
        int iZza;
        int iZza2;
        if (list instanceof zzjkt) {
            zzjkt zzjktVar = (zzjkt) list;
            int i = this.zzb & 7;
            if (i != 1) {
                if (i != 2) {
                    throw new zzjki("Protocol message tag had invalid wire type.");
                }
                zzjib zzjibVar = this.zza;
                int iZzo = zzjibVar.zzo();
                zzU(iZzo);
                int iZzC = zzjibVar.zzC() + iZzo;
                do {
                    zzjktVar.zzf(zzjibVar.zzi());
                } while (zzjibVar.zzC() < iZzC);
                return;
            }
            do {
                zzjib zzjibVar2 = this.zza;
                zzjktVar.zzf(zzjibVar2.zzi());
                if (zzjibVar2.zzB()) {
                    return;
                } else {
                    iZza2 = zzjibVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i2 = this.zzb & 7;
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new zzjki("Protocol message tag had invalid wire type.");
                }
                zzjib zzjibVar3 = this.zza;
                int iZzo2 = zzjibVar3.zzo();
                zzU(iZzo2);
                int iZzC2 = zzjibVar3.zzC() + iZzo2;
                do {
                    list.add(Long.valueOf(zzjibVar3.zzi()));
                } while (zzjibVar3.zzC() < iZzC2);
                return;
            }
            do {
                zzjib zzjibVar4 = this.zza;
                list.add(Long.valueOf(zzjibVar4.zzi()));
                if (zzjibVar4.zzB()) {
                    return;
                } else {
                    iZza = zzjibVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlu
    public final void zzD(List list) throws IOException {
        int iZza;
        int iZza2;
        if (list instanceof zzjjv) {
            zzjjv zzjjvVar = (zzjjv) list;
            int i = this.zzb & 7;
            if (i == 2) {
                zzjib zzjibVar = this.zza;
                int iZzo = zzjibVar.zzo();
                zzW(iZzo);
                int iZzC = zzjibVar.zzC() + iZzo;
                do {
                    zzjjvVar.zzg(zzjibVar.zzj());
                } while (zzjibVar.zzC() < iZzC);
                return;
            }
            if (i != 5) {
                throw new zzjki("Protocol message tag had invalid wire type.");
            }
            do {
                zzjib zzjibVar2 = this.zza;
                zzjjvVar.zzg(zzjibVar2.zzj());
                if (zzjibVar2.zzB()) {
                    return;
                } else {
                    iZza2 = zzjibVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i2 = this.zzb & 7;
            if (i2 == 2) {
                zzjib zzjibVar3 = this.zza;
                int iZzo2 = zzjibVar3.zzo();
                zzW(iZzo2);
                int iZzC2 = zzjibVar3.zzC() + iZzo2;
                do {
                    list.add(Integer.valueOf(zzjibVar3.zzj()));
                } while (zzjibVar3.zzC() < iZzC2);
                return;
            }
            if (i2 != 5) {
                throw new zzjki("Protocol message tag had invalid wire type.");
            }
            do {
                zzjib zzjibVar4 = this.zza;
                list.add(Integer.valueOf(zzjibVar4.zzj()));
                if (zzjibVar4.zzB()) {
                    return;
                } else {
                    iZza = zzjibVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlu
    public final void zzE(List list) throws IOException {
        int iZza;
        int iZza2;
        if (list instanceof zzjhl) {
            zzjhl zzjhlVar = (zzjhl) list;
            int i = this.zzb & 7;
            if (i != 0) {
                if (i != 2) {
                    throw new zzjki("Protocol message tag had invalid wire type.");
                }
                zzjib zzjibVar = this.zza;
                int iZzC = zzjibVar.zzC() + zzjibVar.zzo();
                do {
                    zzjhlVar.zzg(zzjibVar.zzk());
                } while (zzjibVar.zzC() < iZzC);
                zzX(iZzC);
                return;
            }
            do {
                zzjib zzjibVar2 = this.zza;
                zzjhlVar.zzg(zzjibVar2.zzk());
                if (zzjibVar2.zzB()) {
                    return;
                } else {
                    iZza2 = zzjibVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i2 = this.zzb & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new zzjki("Protocol message tag had invalid wire type.");
                }
                zzjib zzjibVar3 = this.zza;
                int iZzC2 = zzjibVar3.zzC() + zzjibVar3.zzo();
                do {
                    list.add(Boolean.valueOf(zzjibVar3.zzk()));
                } while (zzjibVar3.zzC() < iZzC2);
                zzX(iZzC2);
                return;
            }
            do {
                zzjib zzjibVar4 = this.zza;
                list.add(Boolean.valueOf(zzjibVar4.zzk()));
                if (zzjibVar4.zzB()) {
                    return;
                } else {
                    iZza = zzjibVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    public final void zzF(List list, boolean z) throws IOException {
        int iZza;
        int iZza2;
        if ((this.zzb & 7) != 2) {
            throw new zzjki("Protocol message tag had invalid wire type.");
        }
        if ((list instanceof zzjkq) && !z) {
            zzjkq zzjkqVar = (zzjkq) list;
            do {
                zzjkqVar.zzb(zzq());
                zzjib zzjibVar = this.zza;
                if (zzjibVar.zzB()) {
                    return;
                } else {
                    iZza2 = zzjibVar.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            do {
                list.add(z ? zzn() : zzm());
                zzjib zzjibVar2 = this.zza;
                if (zzjibVar2.zzB()) {
                    return;
                } else {
                    iZza = zzjibVar2.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlu
    public final void zzG(List list, zzjlz zzjlzVar, zzjit zzjitVar) throws IOException {
        int iZza;
        int i = this.zzb;
        if ((i & 7) != 2) {
            throw new zzjki("Protocol message tag had invalid wire type.");
        }
        do {
            list.add(zzS(zzjlzVar, zzjitVar));
            zzjib zzjibVar = this.zza;
            if (zzjibVar.zzB() || this.zzd != 0) {
                return;
            } else {
                iZza = zzjibVar.zza();
            }
        } while (iZza == i);
        this.zzd = iZza;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlu
    @Deprecated
    public final void zzH(List list, zzjlz zzjlzVar, zzjit zzjitVar) throws IOException {
        int iZza;
        int i = this.zzb;
        if ((i & 7) != 3) {
            throw new zzjki("Protocol message tag had invalid wire type.");
        }
        do {
            Object objZza = zzjlzVar.zza();
            zzT(objZza, zzjlzVar, zzjitVar);
            zzjlzVar.zzk(objZza);
            list.add(objZza);
            zzjib zzjibVar = this.zza;
            if (zzjibVar.zzB() || this.zzd != 0) {
                return;
            } else {
                iZza = zzjibVar.zza();
            }
        } while (iZza == i);
        this.zzd = iZza;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlu
    public final void zzI(List list) throws IOException {
        int iZza;
        if ((this.zzb & 7) != 2) {
            throw new zzjki("Protocol message tag had invalid wire type.");
        }
        do {
            list.add(zzq());
            zzjib zzjibVar = this.zza;
            if (zzjibVar.zzB()) {
                return;
            } else {
                iZza = zzjibVar.zza();
            }
        } while (iZza == this.zzb);
        this.zzd = iZza;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlu
    public final void zzJ(List list) throws IOException {
        int iZza;
        int iZza2;
        if (list instanceof zzjjv) {
            zzjjv zzjjvVar = (zzjjv) list;
            int i = this.zzb & 7;
            if (i != 0) {
                if (i != 2) {
                    throw new zzjki("Protocol message tag had invalid wire type.");
                }
                zzjib zzjibVar = this.zza;
                int iZzC = zzjibVar.zzC() + zzjibVar.zzo();
                do {
                    zzjjvVar.zzg(zzjibVar.zzo());
                } while (zzjibVar.zzC() < iZzC);
                zzX(iZzC);
                return;
            }
            do {
                zzjib zzjibVar2 = this.zza;
                zzjjvVar.zzg(zzjibVar2.zzo());
                if (zzjibVar2.zzB()) {
                    return;
                } else {
                    iZza2 = zzjibVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i2 = this.zzb & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new zzjki("Protocol message tag had invalid wire type.");
                }
                zzjib zzjibVar3 = this.zza;
                int iZzC2 = zzjibVar3.zzC() + zzjibVar3.zzo();
                do {
                    list.add(Integer.valueOf(zzjibVar3.zzo()));
                } while (zzjibVar3.zzC() < iZzC2);
                zzX(iZzC2);
                return;
            }
            do {
                zzjib zzjibVar4 = this.zza;
                list.add(Integer.valueOf(zzjibVar4.zzo()));
                if (zzjibVar4.zzB()) {
                    return;
                } else {
                    iZza = zzjibVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlu
    public final void zzK(List list) throws IOException {
        int iZza;
        int iZza2;
        if (list instanceof zzjjv) {
            zzjjv zzjjvVar = (zzjjv) list;
            int i = this.zzb & 7;
            if (i != 0) {
                if (i != 2) {
                    throw new zzjki("Protocol message tag had invalid wire type.");
                }
                zzjib zzjibVar = this.zza;
                int iZzC = zzjibVar.zzC() + zzjibVar.zzo();
                do {
                    zzjjvVar.zzg(zzjibVar.zzp());
                } while (zzjibVar.zzC() < iZzC);
                zzX(iZzC);
                return;
            }
            do {
                zzjib zzjibVar2 = this.zza;
                zzjjvVar.zzg(zzjibVar2.zzp());
                if (zzjibVar2.zzB()) {
                    return;
                } else {
                    iZza2 = zzjibVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i2 = this.zzb & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new zzjki("Protocol message tag had invalid wire type.");
                }
                zzjib zzjibVar3 = this.zza;
                int iZzC2 = zzjibVar3.zzC() + zzjibVar3.zzo();
                do {
                    list.add(Integer.valueOf(zzjibVar3.zzp()));
                } while (zzjibVar3.zzC() < iZzC2);
                zzX(iZzC2);
                return;
            }
            do {
                zzjib zzjibVar4 = this.zza;
                list.add(Integer.valueOf(zzjibVar4.zzp()));
                if (zzjibVar4.zzB()) {
                    return;
                } else {
                    iZza = zzjibVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlu
    public final void zzL(List list) throws IOException {
        int iZza;
        int iZza2;
        if (list instanceof zzjjv) {
            zzjjv zzjjvVar = (zzjjv) list;
            int i = this.zzb & 7;
            if (i == 2) {
                zzjib zzjibVar = this.zza;
                int iZzo = zzjibVar.zzo();
                zzW(iZzo);
                int iZzC = zzjibVar.zzC() + iZzo;
                do {
                    zzjjvVar.zzg(zzjibVar.zzq());
                } while (zzjibVar.zzC() < iZzC);
                return;
            }
            if (i != 5) {
                throw new zzjki("Protocol message tag had invalid wire type.");
            }
            do {
                zzjib zzjibVar2 = this.zza;
                zzjjvVar.zzg(zzjibVar2.zzq());
                if (zzjibVar2.zzB()) {
                    return;
                } else {
                    iZza2 = zzjibVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i2 = this.zzb & 7;
            if (i2 == 2) {
                zzjib zzjibVar3 = this.zza;
                int iZzo2 = zzjibVar3.zzo();
                zzW(iZzo2);
                int iZzC2 = zzjibVar3.zzC() + iZzo2;
                do {
                    list.add(Integer.valueOf(zzjibVar3.zzq()));
                } while (zzjibVar3.zzC() < iZzC2);
                return;
            }
            if (i2 != 5) {
                throw new zzjki("Protocol message tag had invalid wire type.");
            }
            do {
                zzjib zzjibVar4 = this.zza;
                list.add(Integer.valueOf(zzjibVar4.zzq()));
                if (zzjibVar4.zzB()) {
                    return;
                } else {
                    iZza = zzjibVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlu
    public final void zzM(List list) throws IOException {
        int iZza;
        int iZza2;
        if (list instanceof zzjkt) {
            zzjkt zzjktVar = (zzjkt) list;
            int i = this.zzb & 7;
            if (i != 1) {
                if (i != 2) {
                    throw new zzjki("Protocol message tag had invalid wire type.");
                }
                zzjib zzjibVar = this.zza;
                int iZzo = zzjibVar.zzo();
                zzU(iZzo);
                int iZzC = zzjibVar.zzC() + iZzo;
                do {
                    zzjktVar.zzf(zzjibVar.zzr());
                } while (zzjibVar.zzC() < iZzC);
                return;
            }
            do {
                zzjib zzjibVar2 = this.zza;
                zzjktVar.zzf(zzjibVar2.zzr());
                if (zzjibVar2.zzB()) {
                    return;
                } else {
                    iZza2 = zzjibVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i2 = this.zzb & 7;
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new zzjki("Protocol message tag had invalid wire type.");
                }
                zzjib zzjibVar3 = this.zza;
                int iZzo2 = zzjibVar3.zzo();
                zzU(iZzo2);
                int iZzC2 = zzjibVar3.zzC() + iZzo2;
                do {
                    list.add(Long.valueOf(zzjibVar3.zzr()));
                } while (zzjibVar3.zzC() < iZzC2);
                return;
            }
            do {
                zzjib zzjibVar4 = this.zza;
                list.add(Long.valueOf(zzjibVar4.zzr()));
                if (zzjibVar4.zzB()) {
                    return;
                } else {
                    iZza = zzjibVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlu
    public final void zzN(List list) throws IOException {
        int iZza;
        int iZza2;
        if (list instanceof zzjjv) {
            zzjjv zzjjvVar = (zzjjv) list;
            int i = this.zzb & 7;
            if (i != 0) {
                if (i != 2) {
                    throw new zzjki("Protocol message tag had invalid wire type.");
                }
                zzjib zzjibVar = this.zza;
                int iZzC = zzjibVar.zzC() + zzjibVar.zzo();
                do {
                    zzjjvVar.zzg(zzjibVar.zzs());
                } while (zzjibVar.zzC() < iZzC);
                zzX(iZzC);
                return;
            }
            do {
                zzjib zzjibVar2 = this.zza;
                zzjjvVar.zzg(zzjibVar2.zzs());
                if (zzjibVar2.zzB()) {
                    return;
                } else {
                    iZza2 = zzjibVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i2 = this.zzb & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new zzjki("Protocol message tag had invalid wire type.");
                }
                zzjib zzjibVar3 = this.zza;
                int iZzC2 = zzjibVar3.zzC() + zzjibVar3.zzo();
                do {
                    list.add(Integer.valueOf(zzjibVar3.zzs()));
                } while (zzjibVar3.zzC() < iZzC2);
                zzX(iZzC2);
                return;
            }
            do {
                zzjib zzjibVar4 = this.zza;
                list.add(Integer.valueOf(zzjibVar4.zzs()));
                if (zzjibVar4.zzB()) {
                    return;
                } else {
                    iZza = zzjibVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlu
    public final void zzO(List list) throws IOException {
        int iZza;
        int iZza2;
        if (list instanceof zzjkt) {
            zzjkt zzjktVar = (zzjkt) list;
            int i = this.zzb & 7;
            if (i != 0) {
                if (i != 2) {
                    throw new zzjki("Protocol message tag had invalid wire type.");
                }
                zzjib zzjibVar = this.zza;
                int iZzC = zzjibVar.zzC() + zzjibVar.zzo();
                do {
                    zzjktVar.zzf(zzjibVar.zzt());
                } while (zzjibVar.zzC() < iZzC);
                zzX(iZzC);
                return;
            }
            do {
                zzjib zzjibVar2 = this.zza;
                zzjktVar.zzf(zzjibVar2.zzt());
                if (zzjibVar2.zzB()) {
                    return;
                } else {
                    iZza2 = zzjibVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i2 = this.zzb & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new zzjki("Protocol message tag had invalid wire type.");
                }
                zzjib zzjibVar3 = this.zza;
                int iZzC2 = zzjibVar3.zzC() + zzjibVar3.zzo();
                do {
                    list.add(Long.valueOf(zzjibVar3.zzt()));
                } while (zzjibVar3.zzC() < iZzC2);
                zzX(iZzC2);
                return;
            }
            do {
                zzjib zzjibVar4 = this.zza;
                list.add(Long.valueOf(zzjibVar4.zzt()));
                if (zzjibVar4.zzB()) {
                    return;
                } else {
                    iZza = zzjibVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x005b, code lost:
    
        r10.put(r4, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005e, code lost:
    
        r9.zza.zzA(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0063, code lost:
    
        return;
     */
    @Override // com.google.android.gms.internal.wear_companion.zzjlu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzP(Map map, zzjky zzjkyVar, zzjit zzjitVar) throws IOException {
        zzQ(2);
        zzjib zzjibVar = this.zza;
        int iZzz = zzjibVar.zzz(zzjibVar.zzo());
        Object obj = zzjkyVar.zzd;
        Object objZzV = zzjkyVar.zzb;
        Object objZzV2 = obj;
        while (true) {
            try {
                int iZzb = zzb();
                if (iZzb == Integer.MAX_VALUE || zzjibVar.zzB()) {
                    break;
                }
                if (iZzb == 1) {
                    objZzV = zzV(zzjkyVar.zza, null, null);
                } else if (iZzb != 2) {
                    try {
                        if (!zzd()) {
                            throw new zzjkj("Unable to parse map entry.");
                        }
                    } catch (zzjki e) {
                        if (!zzd()) {
                            throw new zzjkj("Unable to parse map entry.", e);
                        }
                    }
                } else {
                    objZzV2 = zzV(zzjkyVar.zzc, obj.getClass(), zzjitVar);
                }
            } catch (Throwable th) {
                this.zza.zzA(iZzz);
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlu
    public final int zzb() throws IOException {
        int iZza = this.zzd;
        if (iZza != 0) {
            this.zzb = iZza;
            this.zzd = 0;
        } else {
            iZza = this.zza.zza();
            this.zzb = iZza;
        }
        if (iZza == 0 || iZza == this.zzc) {
            return Integer.MAX_VALUE;
        }
        return iZza >>> 3;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlu
    public final int zzc() {
        return this.zzb;
    }

    public final boolean zzd() throws IOException {
        int i;
        zzjib zzjibVar = this.zza;
        if (zzjibVar.zzB() || (i = this.zzb) == this.zzc) {
            return false;
        }
        return zzjibVar.zzc(i);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlu
    public final double zze() throws IOException {
        zzQ(1);
        return this.zza.zzd();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlu
    public final float zzf() throws IOException {
        zzQ(5);
        return this.zza.zze();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlu
    public final long zzg() throws IOException {
        zzQ(0);
        return this.zza.zzf();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlu
    public final long zzh() throws IOException {
        zzQ(0);
        return this.zza.zzg();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlu
    public final int zzi() throws IOException {
        zzQ(0);
        return this.zza.zzh();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlu
    public final long zzj() throws IOException {
        zzQ(1);
        return this.zza.zzi();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlu
    public final int zzk() throws IOException {
        zzQ(5);
        return this.zza.zzj();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlu
    public final boolean zzl() throws IOException {
        zzQ(0);
        return this.zza.zzk();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlu
    public final String zzm() throws IOException {
        zzQ(2);
        return this.zza.zzl();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlu
    public final String zzn() throws IOException {
        zzQ(2);
        return this.zza.zzm();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlu
    public final void zzo(Object obj, zzjlz zzjlzVar, zzjit zzjitVar) throws IOException {
        zzQ(2);
        zzR(obj, zzjlzVar, zzjitVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlu
    public final void zzp(Object obj, zzjlz zzjlzVar, zzjit zzjitVar) throws IOException {
        zzQ(3);
        zzT(obj, zzjlzVar, zzjitVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlu
    public final zzjhx zzq() throws IOException {
        zzQ(2);
        return this.zza.zzn();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlu
    public final int zzr() throws IOException {
        zzQ(0);
        return this.zza.zzo();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlu
    public final int zzs() throws IOException {
        zzQ(0);
        return this.zza.zzp();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlu
    public final int zzt() throws IOException {
        zzQ(5);
        return this.zza.zzq();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlu
    public final long zzu() throws IOException {
        zzQ(1);
        return this.zza.zzr();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlu
    public final int zzv() throws IOException {
        zzQ(0);
        return this.zza.zzs();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlu
    public final long zzw() throws IOException {
        zzQ(0);
        return this.zza.zzt();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlu
    public final void zzx(List list) throws IOException {
        int iZza;
        int iZza2;
        if (list instanceof zzjik) {
            zzjik zzjikVar = (zzjik) list;
            int i = this.zzb & 7;
            if (i != 1) {
                if (i != 2) {
                    throw new zzjki("Protocol message tag had invalid wire type.");
                }
                zzjib zzjibVar = this.zza;
                int iZzo = zzjibVar.zzo();
                zzU(iZzo);
                int iZzC = zzjibVar.zzC() + iZzo;
                do {
                    zzjikVar.zzg(zzjibVar.zzd());
                } while (zzjibVar.zzC() < iZzC);
                return;
            }
            do {
                zzjib zzjibVar2 = this.zza;
                zzjikVar.zzg(zzjibVar2.zzd());
                if (zzjibVar2.zzB()) {
                    return;
                } else {
                    iZza2 = zzjibVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i2 = this.zzb & 7;
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new zzjki("Protocol message tag had invalid wire type.");
                }
                zzjib zzjibVar3 = this.zza;
                int iZzo2 = zzjibVar3.zzo();
                zzU(iZzo2);
                int iZzC2 = zzjibVar3.zzC() + iZzo2;
                do {
                    list.add(Double.valueOf(zzjibVar3.zzd()));
                } while (zzjibVar3.zzC() < iZzC2);
                return;
            }
            do {
                zzjib zzjibVar4 = this.zza;
                list.add(Double.valueOf(zzjibVar4.zzd()));
                if (zzjibVar4.zzB()) {
                    return;
                } else {
                    iZza = zzjibVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlu
    public final void zzy(List list) throws IOException {
        int iZza;
        int iZza2;
        if (list instanceof zzjjd) {
            zzjjd zzjjdVar = (zzjjd) list;
            int i = this.zzb & 7;
            if (i == 2) {
                zzjib zzjibVar = this.zza;
                int iZzo = zzjibVar.zzo();
                zzW(iZzo);
                int iZzC = zzjibVar.zzC() + iZzo;
                do {
                    zzjjdVar.zzg(zzjibVar.zze());
                } while (zzjibVar.zzC() < iZzC);
                return;
            }
            if (i != 5) {
                throw new zzjki("Protocol message tag had invalid wire type.");
            }
            do {
                zzjib zzjibVar2 = this.zza;
                zzjjdVar.zzg(zzjibVar2.zze());
                if (zzjibVar2.zzB()) {
                    return;
                } else {
                    iZza2 = zzjibVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i2 = this.zzb & 7;
            if (i2 == 2) {
                zzjib zzjibVar3 = this.zza;
                int iZzo2 = zzjibVar3.zzo();
                zzW(iZzo2);
                int iZzC2 = zzjibVar3.zzC() + iZzo2;
                do {
                    list.add(Float.valueOf(zzjibVar3.zze()));
                } while (zzjibVar3.zzC() < iZzC2);
                return;
            }
            if (i2 != 5) {
                throw new zzjki("Protocol message tag had invalid wire type.");
            }
            do {
                zzjib zzjibVar4 = this.zza;
                list.add(Float.valueOf(zzjibVar4.zze()));
                if (zzjibVar4.zzB()) {
                    return;
                } else {
                    iZza = zzjibVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlu
    public final void zzz(List list) throws IOException {
        int iZza;
        int iZza2;
        if (list instanceof zzjkt) {
            zzjkt zzjktVar = (zzjkt) list;
            int i = this.zzb & 7;
            if (i != 0) {
                if (i != 2) {
                    throw new zzjki("Protocol message tag had invalid wire type.");
                }
                zzjib zzjibVar = this.zza;
                int iZzC = zzjibVar.zzC() + zzjibVar.zzo();
                do {
                    zzjktVar.zzf(zzjibVar.zzf());
                } while (zzjibVar.zzC() < iZzC);
                zzX(iZzC);
                return;
            }
            do {
                zzjib zzjibVar2 = this.zza;
                zzjktVar.zzf(zzjibVar2.zzf());
                if (zzjibVar2.zzB()) {
                    return;
                } else {
                    iZza2 = zzjibVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i2 = this.zzb & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new zzjki("Protocol message tag had invalid wire type.");
                }
                zzjib zzjibVar3 = this.zza;
                int iZzC2 = zzjibVar3.zzC() + zzjibVar3.zzo();
                do {
                    list.add(Long.valueOf(zzjibVar3.zzf()));
                } while (zzjibVar3.zzC() < iZzC2);
                zzX(iZzC2);
                return;
            }
            do {
                zzjib zzjibVar4 = this.zza;
                list.add(Long.valueOf(zzjibVar4.zzf()));
                if (zzjibVar4.zzB()) {
                    return;
                } else {
                    iZza = zzjibVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }
}
