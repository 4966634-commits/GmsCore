package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.cql;
import java.util.List;
import java.util.Set;

/* loaded from: classes3.dex */
final class zzbdw implements zzbdx {
    final /* synthetic */ Set zza;
    final /* synthetic */ List zzb;

    public zzbdw(boolean z, Set set, List list) {
        this.zza = set;
        this.zzb = list;
    }

    private final void zzn(zzjj zzjjVar, zzbdy zzbdyVar) {
        if (!cql.b(zzbdyVar.zzd)) {
            zzjjVar.zzb(Long.parseLong(zzbdyVar.zzd));
        }
        if (!cql.b(zzbdyVar.zze)) {
            zzjjVar.zzc(Long.parseLong(zzbdyVar.zze));
        }
        zzjjVar.zzq(zzbdyVar.zzb);
        zzjjVar.zzr(zzbdyVar.zzc);
        this.zzb.add((zzjn) zzjjVar.zzR());
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbdx
    public final void zza(zzbeg zzbegVar) {
        zzjj zzjjVarZzt = zzjn.zzt();
        zzjjVarZzt.zza(zzjm.NICKNAME);
        zzjy zzjyVarZzc = zzjz.zzc();
        if (zzbegVar.zza() != null) {
            zzjyVarZzc.zza(zzbegVar.zza());
            zzjjVarZzt.zzk((zzjz) zzjyVarZzc.zzR());
            zzn(zzjjVarZzt, zzbegVar);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbdx
    public final void zzb(zzbey zzbeyVar) {
        zzjj zzjjVarZzt = zzjn.zzt();
        zzjjVarZzt.zza(zzjm.NAME);
        zzjv zzjvVarZzt = zzjw.zzt();
        if (zzbeyVar.zza() != null) {
            zzjvVarZzt.zza(zzbeyVar.zza());
        }
        if (zzbeyVar.zzb() != null) {
            zzjvVarZzt.zzb(zzbeyVar.zzb());
        }
        if (zzbeyVar.zzc() != null) {
            zzjvVarZzt.zzd(zzbeyVar.zzc());
        }
        if (zzbeyVar.zzd() != null) {
            zzjvVarZzt.zzc(zzbeyVar.zzd());
        }
        if (zzbeyVar.zze() != null) {
            zzjvVarZzt.zze(zzbeyVar.zze());
        }
        if (zzbeyVar.zzf() != null) {
            zzjvVarZzt.zzf(zzbeyVar.zzf());
        }
        if (zzbeyVar.zzg() != null) {
            zzjvVarZzt.zzg(zzbeyVar.zzg());
        }
        if (zzbeyVar.zzh() != null) {
            zzjvVarZzt.zzh(zzbeyVar.zzh());
        }
        if (zzbeyVar.zzi() != null) {
            zzjvVarZzt.zzi(zzbeyVar.zzi());
        }
        zzjjVarZzt.zze((zzjw) zzjvVarZzt.zzR());
        zzn(zzjjVarZzt, zzbeyVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbdx
    public final void zzc(zzbem zzbemVar) {
        zzjj zzjjVarZzt = zzjn.zzt();
        zzjjVarZzt.zza(zzjm.PHONE);
        zzki zzkiVarZzi = zzkj.zzi();
        if (zzbemVar.zzc() != null) {
            zzkiVarZzi.zzc(zzbemVar.zzc());
        }
        if (zzbemVar.zzb() != null) {
            zzkiVarZzi.zzb(zzbemVar.zzb());
        }
        zzkiVarZzi.zza(zzbemVar.zza());
        if (zzbemVar.zzd() != null) {
            zzkiVarZzi.zzd(zzbemVar.zzd());
        }
        zzjjVarZzt.zzg((zzkj) zzkiVarZzi.zzR());
        zzn(zzjjVarZzt, zzbemVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbdx
    public final void zzd(zzbea zzbeaVar) {
        zzjj zzjjVarZzt = zzjn.zzt();
        zzjjVarZzt.zza(zzjm.EMAIL);
        zzjp zzjpVarZzg = zzjq.zzg();
        if (zzbeaVar.zzc() != null) {
            zzjpVarZzg.zzc(zzbeaVar.zzc());
        }
        if (zzbeaVar.zzb() != null) {
            zzjpVarZzg.zzb(zzbeaVar.zzb());
        }
        zzjpVarZzg.zza(zzbeaVar.zza());
        zzjjVarZzt.zzi((zzjq) zzjpVarZzg.zzR());
        zzn(zzjjVarZzt, zzbeaVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbdx
    public final void zze(zzbeo zzbeoVar) {
        zzjj zzjjVarZzt = zzjn.zzt();
        zzjjVarZzt.zza(zzjm.PHOTO);
        zzkl zzklVarZzc = zzkm.zzc();
        if (zzbeoVar.zza() != null) {
            zzklVarZzc.zza(1);
        }
        if (zzbeoVar.zzb() > 0) {
            zzklVarZzc.zzb(2);
        }
        zzjjVarZzt.zzm((zzkm) zzklVarZzc.zzR());
        zzn(zzjjVarZzt, zzbeoVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbdx
    public final void zzf(zzbeq zzbeqVar) {
        if (zzbeqVar.zza() == null || !this.zza.contains(zzbeqVar.zza())) {
            return;
        }
        zzjj zzjjVarZzt = zzjn.zzt();
        zzjjVarZzt.zza(zzjm.CHAT);
        zzii zziiVarZzn = zzij.zzn();
        if (zzbeqVar.zzb() != null) {
            zziiVarZzn.zzb(zzbeqVar.zzb());
        }
        if (zzbeqVar.zzc() != null) {
            zziiVarZzn.zzc(zzbeqVar.zzc());
        }
        if (zzbeqVar.zza() != null) {
            zziiVarZzn.zza(zzbeqVar.zza());
        }
        if (zzbeqVar.zzd() != null) {
            zziiVarZzn.zzd(zzbeqVar.zzd());
        }
        if (zzbeqVar.zze() != null) {
            zziiVarZzn.zze(zzbeqVar.zze());
        }
        if (zzbeqVar.zzf() != null) {
            zziiVarZzn.zzf(zzbeqVar.zzf());
        }
        zzjjVarZzt.zzo((zzij) zziiVarZzn.zzR());
        zzn(zzjjVarZzt, zzbeqVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbdx
    public final void zzg(zzbes zzbesVar) {
        zzjj zzjjVarZzt = zzjn.zzt();
        zzjjVarZzt.zza(zzjm.POSTAL_ADDRESS);
        zzko zzkoVarZzu = zzkp.zzu();
        if (zzbesVar.zza() != null) {
            zzkoVarZzu.zza(zzbesVar.zza());
        }
        zzkoVarZzu.zzb(zzbesVar.zzb());
        if (zzbesVar.zzc() != null) {
            zzkoVarZzu.zzc(zzbesVar.zzc());
        }
        if (zzbesVar.zzd() != null) {
            zzkoVarZzu.zzd(zzbesVar.zzd());
        }
        if (zzbesVar.zze() != null) {
            zzkoVarZzu.zze(zzbesVar.zze());
        }
        if (zzbesVar.zzf() != null) {
            zzkoVarZzu.zzf(zzbesVar.zzf());
        }
        if (zzbesVar.zzg() != null) {
            zzkoVarZzu.zzg(zzbesVar.zzg());
        }
        if (zzbesVar.zzh() != null) {
            zzkoVarZzu.zzh(zzbesVar.zzh());
        }
        if (zzbesVar.zzi() != null) {
            zzkoVarZzu.zzi(zzbesVar.zzi());
        }
        if (zzbesVar.zzj() != null) {
            zzkoVarZzu.zzj(zzbesVar.zzj());
        }
        zzkoVarZzu.zzb(zzbesVar.zzb());
        zzjjVarZzt.zzs((zzkp) zzkoVarZzu.zzR());
        zzn(zzjjVarZzt, zzbesVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbdx
    public final void zzh(zzbek zzbekVar) {
        zzjj zzjjVarZzt = zzjn.zzt();
        zzjjVarZzt.zza(zzjm.ORGANIZATION);
        zzke zzkeVarZzm = zzkf.zzm();
        if (zzbekVar.zza() != null) {
            zzkeVarZzm.zza(zzbekVar.zza());
        }
        zzkeVarZzm.zzb(zzbekVar.zzb());
        if (zzbekVar.zzc() != null) {
            zzkeVarZzm.zzc(zzbekVar.zzc());
        }
        if (zzbekVar.zzd() != null) {
            zzkeVarZzm.zzd(zzbekVar.zzd());
        }
        if (zzbekVar.zze() != null) {
            zzkeVarZzm.zze(zzbekVar.zze());
        }
        if (zzbekVar.zzf() != null) {
            zzkeVarZzm.zzf(zzbekVar.zzf());
        }
        zzjjVarZzt.zzu((zzkf) zzkeVarZzm.zzR());
        zzn(zzjjVarZzt, zzbekVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbdx
    public final void zzi(zzbec zzbecVar) {
        zzjj zzjjVarZzt = zzjn.zzt();
        zzjjVarZzt.zza(zzjm.EVENT);
        zzjs zzjsVarZzg = zzjt.zzg();
        if (zzbecVar.zza() != null) {
            zzjsVarZzg.zza(zzbecVar.zza());
        }
        zzjsVarZzg.zzb(zzbecVar.zzb());
        if (zzbecVar.zzc() != null) {
            zzjsVarZzg.zzc(zzbecVar.zzc());
        }
        zzjjVarZzt.zzw((zzjt) zzjsVarZzg.zzR());
        zzn(zzjjVarZzt, zzbecVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbdx
    public final void zzj(zzbei zzbeiVar) {
        if (zzbeiVar.zza() == null || zzbeiVar.zza().length() > 40960) {
            return;
        }
        zzjj zzjjVarZzt = zzjn.zzt();
        zzjjVarZzt.zza(zzjm.NOTE);
        zzkb zzkbVarZzc = zzkc.zzc();
        if (zzbeiVar.zza() != null) {
            zzkbVarZzc.zza(zzbeiVar.zza());
        }
        zzjjVarZzt.zzy((zzkc) zzkbVarZzc.zzR());
        zzn(zzjjVarZzt, zzbeiVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbdx
    public final void zzk(zzbeu zzbeuVar) {
        zzjj zzjjVarZzt = zzjn.zzt();
        zzjjVarZzt.zza(zzjm.RELATION);
        zzkr zzkrVarZzg = zzks.zzg();
        if (zzbeuVar.zza() != null) {
            zzkrVarZzg.zza(zzbeuVar.zza());
        }
        zzkrVarZzg.zzb(zzbeuVar.zzb());
        if (zzbeuVar.zzc() != null) {
            zzkrVarZzg.zzc(zzbeuVar.zzc());
        }
        zzjjVarZzt.zzA((zzks) zzkrVarZzg.zzR());
        zzn(zzjjVarZzt, zzbeuVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbdx
    public final void zzl(zzbfa zzbfaVar) {
        zzjj zzjjVarZzt = zzjn.zzt();
        zzjjVarZzt.zza(zzjm.WEBSITE);
        zzky zzkyVarZzg = zzkz.zzg();
        if (zzbfaVar.zza() != null) {
            zzkyVarZzg.zza(zzbfaVar.zza());
        }
        zzkyVarZzg.zzb(zzbfaVar.zzb());
        if (zzbfaVar.zzc() != null) {
            zzkyVarZzg.zzc(zzbfaVar.zzc());
        }
        zzjjVarZzt.zzC((zzkz) zzkyVarZzg.zzR());
        zzn(zzjjVarZzt, zzbfaVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbdx
    public final void zzm(zzbew zzbewVar) {
        zzjj zzjjVarZzt = zzjn.zzt();
        zzjjVarZzt.zza(zzjm.SIP_ADDRESS);
        zzku zzkuVarZzg = zzkv.zzg();
        if (zzbewVar.zza() != null) {
            zzkuVarZzg.zza(zzbewVar.zza());
        }
        zzkuVarZzg.zzb(zzbewVar.zzb());
        if (zzbewVar.zzc() != null) {
            zzkuVarZzg.zzc(zzbewVar.zzc());
        }
        zzjjVarZzt.zzE((zzkv) zzkuVarZzg.zzR());
        zzn(zzjjVarZzt, zzbewVar);
    }
}
