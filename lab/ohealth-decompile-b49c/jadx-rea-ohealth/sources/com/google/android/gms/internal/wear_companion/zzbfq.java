package com.google.android.gms.internal.wear_companion;

import com.google.common.collect.ImmutableList;
import com.oplus.aiunit.vision.jse;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class zzbfq {
    public final zzbfg zza;
    public final zzbfl zzb;
    public final boolean zzc;
    public final long zzd;
    public final String zze;
    public final String zzf;
    public final String zzg;
    public final boolean zzh;
    public final int zzi;
    public final long zzj;
    public final String zzk;
    public final ImmutableList zzl;
    public final ImmutableList zzm;

    public /* synthetic */ zzbfq(zzbfr zzbfrVar, byte[] bArr) {
        this.zza = zzbfrVar.zzi();
        zzbfl zzbflVarZzj = zzbfrVar.zzj();
        this.zzb = zzbflVarZzj;
        boolean z = false;
        this.zzc = false;
        long jZzk = zzbfrVar.zzk();
        this.zzd = jZzk;
        if (zzbflVarZzj == zzbfl.UPDATE || zzbflVarZzj == zzbfl.UPDATE_SOURCE_ID_ONLY) {
            jse.z(jZzk >= 0, "Existing raw contact id must be set for UPDATE ops");
        }
        this.zze = null;
        String strZzl = zzbfrVar.zzl();
        this.zzf = strZzl;
        String strZzm = zzbfrVar.zzm();
        this.zzg = strZzm;
        this.zzh = zzbfrVar.zzn();
        this.zzi = zzbfrVar.zzo();
        this.zzj = 0L;
        this.zzk = null;
        this.zzl = ImmutableList.copyOf((Collection) zzbfrVar.zzp());
        this.zzm = ImmutableList.copyOf((Collection) zzbfrVar.zzq());
        if (zzbflVarZzj == zzbfl.INSERT) {
            if (strZzm != null && strZzl != null) {
                z = true;
            }
            jse.y(z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:182:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x04cd  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x051d  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0556  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x058f  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x05c8  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x05e3  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x061c  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0691  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0756  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x07ae  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x07fb  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0816  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x08d1  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x090a  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x098c  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x09b7 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void zza(zzbfr zzbfrVar, List list, zzjn[] zzjnVarArr) {
        zzjn zzjnVar;
        zzbfd zzbfdVar;
        int i;
        zzbdy zzbdyVar;
        boolean z;
        HashSet hashSet = new HashSet();
        zzbfg zzbfgVar = zzbfg.WATCH;
        int length = zzjnVarArr.length;
        int i2 = 0;
        boolean z2 = false;
        while (true) {
            zzbfg zzbfgVarZzi = zzbfrVar.zzi();
            if (i2 >= length) {
                boolean z3 = zzbfgVarZzi == zzbfgVar;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    zzbdy zzbdyVar2 = (zzbdy) it.next();
                    if (z3) {
                        if (!hashSet.contains(Long.valueOf(zzbdyVar2.zza)) || (z2 && (zzbdyVar2 instanceof zzbeo))) {
                            zzbfrVar.zzg(zzbdyVar2.zza);
                        }
                    } else if (!hashSet.contains(Long.valueOf(zzbdyVar2.zza)) && ((zzbdyVar2 instanceof zzbey) || (zzbdyVar2 instanceof zzbea) || (zzbdyVar2 instanceof zzbeg) || (zzbdyVar2 instanceof zzbem) || (zzbdyVar2 instanceof zzbes) || (zzbdyVar2 instanceof zzbek) || (zzbdyVar2 instanceof zzbei) || (zzbdyVar2 instanceof zzbew) || (zzbdyVar2 instanceof zzbfa) || (zzbdyVar2 instanceof zzbec) || (zzbdyVar2 instanceof zzbeu))) {
                        zzbfrVar.zzg(zzbdyVar2.zza);
                    }
                }
                return;
            }
            zzjnVar = zzjnVarArr[i2];
            String strValueOf = String.valueOf(zzjnVar.zzb());
            Iterator it2 = list.iterator();
            while (true) {
                zzbfdVar = null;
                zzbfdVar = null;
                if (it2.hasNext()) {
                    zzbdyVar = (zzbdy) it2.next();
                    if (strValueOf.equals(zzbdyVar.zzd)) {
                        i = i2;
                        hashSet.add(Long.valueOf(zzbdyVar.zza));
                    }
                } else {
                    i = i2;
                    zzbdyVar = null;
                }
            }
            String strValueOf2 = String.valueOf(zzjnVar.zzc());
            if (zzbfgVarZzi != zzbfgVar) {
                z = false;
            } else if (zzbdyVar == null || !strValueOf2.equals(zzbdyVar.zze)) {
                z = true;
            } else {
                zzbgx.zzd("ContactDatabaseWriter", "Skipping data row with source id %s as its watch source version matches", Long.valueOf(zzjnVar.zzb()));
                i2 = i + 1;
            }
            if (z || zzbdyVar == null) {
                if (!z || zzjnVar.zzb() == 0 || zzbdyVar != null) {
                    switch (zzbfc.zza[zzjnVar.zza().ordinal()]) {
                        case 1:
                            if (!z) {
                                break;
                            } else {
                                zzbfd zzbfdVar2 = new zzbfd();
                                if (zzjnVar.zzj().zzc()) {
                                    zzbfdVar2.zzb = zzjnVar.zzj().zzd();
                                }
                                if (zzjnVar.zzj().zze()) {
                                    zzbfdVar2.zzc = zzjnVar.zzj().zzg();
                                }
                                if (zzjnVar.zzj().zza()) {
                                    zzbfdVar2.zza = zzjnVar.zzj().zzb();
                                }
                                if (zzjnVar.zzj().zzh()) {
                                    zzbfdVar2.zzd = zzjnVar.zzj().zzi();
                                }
                                if (zzjnVar.zzj().zzj()) {
                                    zzbfdVar2.zze = zzjnVar.zzj().zzk();
                                }
                                zzbfdVar = zzbfdVar2;
                                if (zzjnVar.zzj().zzl()) {
                                    zzbfdVar2.zzf = zzjnVar.zzj().zzm();
                                    zzbfdVar = zzbfdVar2;
                                }
                                if (zzbfdVar == null) {
                                    break;
                                } else {
                                    if (zzbdyVar != null) {
                                        zzbfdVar.zzg = zzbdyVar.zza;
                                    }
                                    if (z) {
                                        zzbfdVar.zzh = String.valueOf(zzjnVar.zzb());
                                        zzbfdVar.zzi = String.valueOf(zzjnVar.zzc());
                                    }
                                    zzbfdVar.zzj = zzjnVar.zzk();
                                    zzbfdVar.zzk = zzjnVar.zzl();
                                    zzbfrVar.zzf(zzbfdVar);
                                    break;
                                }
                            }
                        case 2:
                            zzbfh zzbfhVar = new zzbfh();
                            if (zzjnVar.zzg().zzd()) {
                                zzbfhVar.zza = zzjnVar.zzg().zze();
                            }
                            if (zzjnVar.zzg().zzb()) {
                                zzbfhVar.zzc = zzjnVar.zzg().zzc();
                            }
                            zzbfhVar.zzb = zzjnVar.zzg().zza();
                            zzbfdVar = zzbfhVar;
                            if (zzbfdVar == null) {
                            }
                            break;
                        case 3:
                            zzbfu zzbfuVar = new zzbfu();
                            if (zzjnVar.zzd().zza()) {
                                zzbfuVar.zza = zzjnVar.zzd().zzb();
                            }
                            if (zzjnVar.zzd().zzc()) {
                                zzbfuVar.zzb = zzjnVar.zzd().zzd();
                            }
                            if (zzjnVar.zzd().zzh()) {
                                zzbfuVar.zzc = zzjnVar.zzd().zzi();
                            }
                            if (zzjnVar.zzd().zze()) {
                                zzbfuVar.zzd = zzjnVar.zzd().zzg();
                            }
                            if (zzjnVar.zzd().zzj()) {
                                zzbfuVar.zze = zzjnVar.zzd().zzk();
                            }
                            if (zzjnVar.zzd().zzl()) {
                                zzbfuVar.zzf = zzjnVar.zzd().zzm();
                            }
                            if (zzjnVar.zzd().zzn()) {
                                zzbfuVar.zzl = zzjnVar.zzd().zzo();
                            }
                            if (zzjnVar.zzd().zzp()) {
                                zzbfuVar.zzm = zzjnVar.zzd().zzq();
                            }
                            zzbfdVar = zzbfuVar;
                            if (zzjnVar.zzd().zzr()) {
                                zzbfuVar.zzn = zzjnVar.zzd().zzs();
                                zzbfdVar = zzbfuVar;
                            }
                            if (zzbfdVar == null) {
                            }
                            break;
                        case 4:
                            zzbfj zzbfjVar = new zzbfj();
                            zzbfdVar = zzbfjVar;
                            if (zzjnVar.zzh().zza()) {
                                zzbfjVar.zza = zzjnVar.zzh().zzb();
                                zzbfdVar = zzbfjVar;
                            }
                            if (zzbfdVar == null) {
                            }
                            break;
                        case 5:
                            zzbfn zzbfnVar = new zzbfn();
                            if (zzjnVar.zze().zzb()) {
                                zzbfnVar.zzd = zzjnVar.zze().zzc();
                            }
                            if (zzjnVar.zze().zzg()) {
                                zzbfnVar.zzb = zzjnVar.zze().zzh();
                            }
                            zzbfnVar.zzc = zzjnVar.zze().zza();
                            zzbfdVar = zzbfnVar;
                            if (zzjnVar.zze().zzd()) {
                                zzbfnVar.zza = zzjnVar.zze().zze();
                                zzbfdVar = zzbfnVar;
                            }
                            if (zzbfdVar == null) {
                            }
                            break;
                        case 6:
                            if (!z) {
                                continue;
                            } else {
                                if (zzjnVar.zzi().zzb() > 0) {
                                    String.valueOf(zzjnVar.zzi().zzb() - 1);
                                    throw null;
                                }
                                if (zzjnVar.zzi().zza() > 0) {
                                    String.valueOf(zzjnVar.zzi().zza() - 1);
                                    throw null;
                                }
                                if (zzjnVar.zzi().zzb() != 0 || zzjnVar.zzi().zza() != 0) {
                                    break;
                                } else {
                                    z2 = true;
                                    if (zzbfdVar == null) {
                                    }
                                }
                            }
                            break;
                        case 7:
                            zzbfp zzbfpVar = new zzbfp();
                            if (zzjnVar.zzm().zza()) {
                                zzbfpVar.zza = zzjnVar.zzm().zzb();
                            }
                            zzbfpVar.zzb = zzjnVar.zzm().zzc();
                            if (zzjnVar.zzm().zzd()) {
                                zzbfpVar.zzc = zzjnVar.zzm().zze();
                            }
                            if (zzjnVar.zzm().zzg()) {
                                zzbfpVar.zzd = zzjnVar.zzm().zzh();
                            }
                            if (zzjnVar.zzm().zzm()) {
                                zzbfpVar.zzl = zzjnVar.zzm().zzn();
                            }
                            if (zzjnVar.zzm().zzi()) {
                                zzbfpVar.zze = zzjnVar.zzm().zzj();
                            }
                            if (zzjnVar.zzm().zzk()) {
                                zzbfpVar.zzf = zzjnVar.zzm().zzl();
                            }
                            if (zzjnVar.zzm().zzo()) {
                                zzbfpVar.zzm = zzjnVar.zzm().zzp();
                            }
                            if (zzjnVar.zzm().zzq()) {
                                zzbfpVar.zzn = zzjnVar.zzm().zzr();
                            }
                            zzbfdVar = zzbfpVar;
                            if (zzjnVar.zzm().zzs()) {
                                zzbfpVar.zzo = zzjnVar.zzm().zzt();
                                zzbfdVar = zzbfpVar;
                            }
                            if (zzbfdVar == null) {
                            }
                            break;
                        case 8:
                            zzbfm zzbfmVar = new zzbfm();
                            if (zzjnVar.zzn().zza()) {
                                zzbfmVar.zza = zzjnVar.zzn().zzb();
                            }
                            zzbfmVar.zzb = zzjnVar.zzn().zzc();
                            if (zzjnVar.zzn().zzd()) {
                                zzbfmVar.zzc = zzjnVar.zzn().zze();
                            }
                            if (zzjnVar.zzn().zzg()) {
                                zzbfmVar.zzd = zzjnVar.zzn().zzh();
                            }
                            if (zzjnVar.zzn().zzi()) {
                                zzbfmVar.zze = zzjnVar.zzn().zzj();
                            }
                            zzbfdVar = zzbfmVar;
                            if (zzjnVar.zzn().zzk()) {
                                zzbfmVar.zzf = zzjnVar.zzn().zzl();
                                zzbfdVar = zzbfmVar;
                            }
                            if (zzbfdVar == null) {
                            }
                            break;
                        case 9:
                            zzbfi zzbfiVar = new zzbfi();
                            if (zzjnVar.zzo().zza()) {
                                zzbfiVar.zza = zzjnVar.zzo().zzb();
                            }
                            zzbfiVar.zzb = zzjnVar.zzo().zzc();
                            zzbfdVar = zzbfiVar;
                            if (zzjnVar.zzo().zzd()) {
                                zzbfiVar.zzc = zzjnVar.zzo().zze();
                                zzbfdVar = zzbfiVar;
                            }
                            if (zzbfdVar == null) {
                            }
                            break;
                        case 10:
                            zzbfk zzbfkVar = new zzbfk();
                            zzbfdVar = zzbfkVar;
                            if (zzjnVar.zzp().zza()) {
                                zzbfkVar.zza = zzjnVar.zzp().zzb();
                                zzbfdVar = zzbfkVar;
                            }
                            if (zzbfdVar == null) {
                            }
                            break;
                        case 11:
                            zzbfs zzbfsVar = new zzbfs();
                            if (zzjnVar.zzq().zza()) {
                                zzbfsVar.zza = zzjnVar.zzq().zzb();
                            }
                            zzbfsVar.zzb = zzjnVar.zzq().zzc();
                            zzbfdVar = zzbfsVar;
                            if (zzjnVar.zzq().zzd()) {
                                zzbfsVar.zzc = zzjnVar.zzq().zze();
                                zzbfdVar = zzbfsVar;
                            }
                            if (zzbfdVar == null) {
                            }
                            break;
                        case 12:
                            zzbfw zzbfwVar = new zzbfw();
                            if (zzjnVar.zzr().zza()) {
                                zzbfwVar.zza = zzjnVar.zzr().zzb();
                            }
                            zzbfwVar.zzb = zzjnVar.zzr().zzc();
                            zzbfdVar = zzbfwVar;
                            if (zzjnVar.zzr().zzd()) {
                                zzbfwVar.zzc = zzjnVar.zzr().zze();
                                zzbfdVar = zzbfwVar;
                            }
                            if (zzbfdVar == null) {
                            }
                            break;
                        case 13:
                            zzbft zzbftVar = new zzbft();
                            if (zzjnVar.zzs().zza()) {
                                zzbftVar.zza = zzjnVar.zzs().zzb();
                            }
                            zzbftVar.zzb = zzjnVar.zzs().zzc();
                            zzbfdVar = zzbftVar;
                            if (zzjnVar.zzs().zzd()) {
                                zzbftVar.zzc = zzjnVar.zzs().zze();
                                zzbfdVar = zzbftVar;
                            }
                            if (zzbfdVar == null) {
                            }
                            break;
                        default:
                            int iZza = zzjnVar.zza().zza();
                            StringBuilder sb = new StringBuilder(String.valueOf(iZza).length() + 26);
                            sb.append("Unexpected data row type: ");
                            sb.append(iZza);
                            zzbgx.zze("ContactDatabaseWriter", sb.toString());
                            if (zzbfdVar == null) {
                            }
                            break;
                    }
                } else {
                    zzbgx.zzd("ContactDatabaseWriter", "Skipping data row with source id %s as it doesn't exist in phone CP2", strValueOf);
                }
            } else if (zzbdyVar instanceof zzbeq) {
                zzbeq zzbeqVar = (zzbeq) zzbdyVar;
                if (zzjnVar.zza() == zzjm.CHAT && zzjnVar.zzj().zzd().equals(zzbeqVar.zzb()) && zzjnVar.zzj().zzg().equals(zzbeqVar.zzc()) && zzjnVar.zzj().zzb().equals(zzbeqVar.zza()) && zzjnVar.zzj().zzi().equals(zzbeqVar.zzd()) && zzjnVar.zzj().zzk().equals(zzbeqVar.zze()) && zzjnVar.zzj().zzm().equals(zzbeqVar.zzf())) {
                    zzbgx.zzd("ContactDatabaseWriter", "This data row %s is not changed, skipping it.", Long.valueOf(zzjnVar.zzb()));
                }
            } else if (zzbdyVar instanceof zzbea) {
                zzbea zzbeaVar = (zzbea) zzbdyVar;
                if (zzjnVar.zza() != zzjm.EMAIL || !zzjnVar.zzg().zze().equals(zzbeaVar.zzc()) || zzjnVar.zzg().zza() != zzbeaVar.zza() || !zzjnVar.zzg().zzc().equals(zzbeaVar.zzb())) {
                }
            } else if (zzbdyVar instanceof zzbey) {
                zzbey zzbeyVar = (zzbey) zzbdyVar;
                if (zzjnVar.zza() != zzjm.NAME || !zzjnVar.zzd().zzk().equals(zzbeyVar.zze()) || !zzjnVar.zzd().zzb().equals(zzbeyVar.zza()) || !zzjnVar.zzd().zzd().equals(zzbeyVar.zzb()) || !zzjnVar.zzd().zzi().equals(zzbeyVar.zzc()) || !zzjnVar.zzd().zzg().equals(zzbeyVar.zzd()) || !zzjnVar.zzd().zzk().equals(zzbeyVar.zze()) || !zzjnVar.zzd().zzm().equals(zzbeyVar.zzf()) || !zzjnVar.zzd().zzo().equals(zzbeyVar.zzg()) || !zzjnVar.zzd().zzq().equals(zzbeyVar.zzh()) || !zzjnVar.zzd().zzs().equals(zzbeyVar.zzi())) {
                }
            } else if (zzbdyVar instanceof zzbem) {
                zzbem zzbemVar = (zzbem) zzbdyVar;
                if (zzjnVar.zza() != zzjm.PHONE || !zzjnVar.zze().zze().equals(zzbemVar.zzc()) || !zzjnVar.zze().zzc().equals(zzbemVar.zzb()) || zzjnVar.zze().zza() != zzbemVar.zza() || !zzjnVar.zze().zzh().equals(zzbemVar.zzd())) {
                }
            } else {
                if (!(zzbdyVar instanceof zzbeo)) {
                    if (zzbdyVar instanceof zzbes) {
                        zzbes zzbesVar = (zzbes) zzbdyVar;
                        if (zzjnVar.zza() != zzjm.POSTAL_ADDRESS || !zzjnVar.zzm().zzb().equals(zzbesVar.zza()) || zzjnVar.zzm().zzc() != zzbesVar.zzb() || !zzjnVar.zzm().zze().equals(zzbesVar.zzc()) || !zzjnVar.zzm().zzh().equals(zzbesVar.zzd()) || !zzjnVar.zzm().zzn().equals(zzbesVar.zzg()) || !zzjnVar.zzm().zzj().equals(zzbesVar.zze()) || !zzjnVar.zzm().zzl().equals(zzbesVar.zzf()) || !zzjnVar.zzm().zzp().equals(zzbesVar.zzh()) || !zzjnVar.zzm().zzr().equals(zzbesVar.zzi()) || !zzjnVar.zzm().zzt().equals(zzbesVar.zzj())) {
                        }
                    } else if (zzbdyVar instanceof zzbek) {
                        zzbek zzbekVar = (zzbek) zzbdyVar;
                        if (zzjnVar.zza() != zzjm.ORGANIZATION || !zzjnVar.zzn().zzb().equals(zzbekVar.zza()) || zzjnVar.zzn().zzc() != zzbekVar.zzb() || !zzjnVar.zzn().zze().equals(zzbekVar.zzc()) || !zzjnVar.zzn().zzh().equals(zzbekVar.zzd()) || !zzjnVar.zzn().zzj().equals(zzbekVar.zze()) || !zzjnVar.zzn().zzl().equals(zzbekVar.zzf())) {
                        }
                    } else if (zzbdyVar instanceof zzbec) {
                        zzbec zzbecVar = (zzbec) zzbdyVar;
                        if (zzjnVar.zza() != zzjm.EVENT || !zzjnVar.zzo().zzb().equals(zzbecVar.zza()) || zzjnVar.zzo().zzc() != zzbecVar.zzb() || !zzjnVar.zzo().zze().equals(zzbecVar.zzc())) {
                        }
                    } else if (zzbdyVar instanceof zzbei) {
                        zzbei zzbeiVar = (zzbei) zzbdyVar;
                        if (zzjnVar.zza() != zzjm.NOTE || !zzjnVar.zzp().zzb().equals(zzbeiVar.zza())) {
                        }
                    } else if (zzbdyVar instanceof zzbeu) {
                        zzbeu zzbeuVar = (zzbeu) zzbdyVar;
                        if (zzjnVar.zza() != zzjm.RELATION || !zzjnVar.zzq().zzb().equals(zzbeuVar.zza()) || zzjnVar.zzq().zzc() != zzbeuVar.zzb() || !zzjnVar.zzq().zze().equals(zzbeuVar.zzc())) {
                        }
                    } else if (zzbdyVar instanceof zzbfa) {
                        zzbfa zzbfaVar = (zzbfa) zzbdyVar;
                        if (zzjnVar.zza() != zzjm.WEBSITE || !zzjnVar.zzr().zzb().equals(zzbfaVar.zza()) || zzjnVar.zzr().zzc() != zzbfaVar.zzb() || !zzjnVar.zzr().zze().equals(zzbfaVar.zzc())) {
                        }
                    } else if (zzbdyVar instanceof zzbew) {
                        zzbew zzbewVar = (zzbew) zzbdyVar;
                        if (zzjnVar.zza() != zzjm.SIP_ADDRESS || !zzjnVar.zzs().zzb().equals(zzbewVar.zza()) || zzjnVar.zzs().zzc() != zzbewVar.zzb() || !zzjnVar.zzs().zze().equals(zzbewVar.zzc())) {
                        }
                    }
                }
                if (!z) {
                    switch (zzbfc.zza[zzjnVar.zza().ordinal()]) {
                    }
                }
            }
            i2 = i + 1;
        }
        zzjnVar.zzi().zzb();
        zzjnVar.zzi().zza();
        throw null;
    }
}
