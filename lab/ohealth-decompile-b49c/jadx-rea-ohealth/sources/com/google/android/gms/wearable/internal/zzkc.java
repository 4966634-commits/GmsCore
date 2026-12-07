package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;

/* loaded from: classes3.dex */
public abstract class zzkc extends com.google.android.gms.internal.wearable_oem.zzb implements zzkd {
    public zzkc() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks");
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzb
    public final boolean zza(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        switch (i) {
            case 2:
                zzix zzixVar = (zzix) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzix.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzb(zzixVar);
                break;
            case 3:
                zzmu zzmuVar = (zzmu) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzmu.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzh(zzmuVar);
                break;
            case 4:
                zzjd zzjdVar = (zzjd) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzjd.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzi(zzjdVar);
                break;
            case 5:
                DataHolder dataHolder = (DataHolder) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, DataHolder.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzj(dataHolder);
                break;
            case 6:
                zzhp zzhpVar = (zzhp) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzhp.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzk(zzhpVar);
                break;
            case 7:
                zzni zzniVar = (zzni) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzni.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzl(zzniVar);
                break;
            case 8:
                zzjl zzjlVar = (zzjl) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzjl.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzn(zzjlVar);
                break;
            case 9:
                zzjn zzjnVar = (zzjn) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzjn.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzo(zzjnVar);
                break;
            case 10:
                zzjb zzjbVar = (zzjb) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzjb.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzp(zzjbVar);
                break;
            case 11:
                Status status = (Status) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, Status.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzy(status);
                break;
            case 12:
                zzno zznoVar = (zzno) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzno.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzz(zznoVar);
                break;
            case 13:
                zziz zzizVar = (zziz) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zziz.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzc(zzizVar);
                break;
            case 14:
                zzmk zzmkVar = (zzmk) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzmk.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzr(zzmkVar);
                break;
            case 15:
                zzdh zzdhVar = (zzdh) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzdh.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzs(zzdhVar);
                break;
            case 16:
                zzdh zzdhVar2 = (zzdh) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzdh.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzt(zzdhVar2);
                break;
            case 17:
                zzil zzilVar = (zzil) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzil.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzu(zzilVar);
                break;
            case 18:
                zzin zzinVar = (zzin) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzin.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzv(zzinVar);
                break;
            case 19:
                zzcq zzcqVar = (zzcq) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzcq.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzw(zzcqVar);
                break;
            case 20:
                zzcs zzcsVar = (zzcs) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzcs.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzx(zzcsVar);
                break;
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            case 44:
            case 45:
            default:
                return false;
            case 22:
                zzij zzijVar = (zzij) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzij.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzA(zzijVar);
                break;
            case 23:
                zzib zzibVar = (zzib) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzib.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzB(zzibVar);
                break;
            case 26:
                zzj zzjVar = (zzj) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzj.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzC(zzjVar);
                break;
            case 27:
                zzna zznaVar = (zzna) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzna.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzD(zznaVar);
                break;
            case 28:
                zziq zziqVar = (zziq) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zziq.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zze(zziqVar);
                break;
            case 29:
                zziu zziuVar = (zziu) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zziu.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzg(zziuVar);
                break;
            case 30:
                zzis zzisVar = (zzis) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzis.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzf(zzisVar);
                break;
            case 34:
                zzng zzngVar = (zzng) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzng.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzm(zzngVar);
                break;
            case 35:
                zzjf zzjfVar = (zzjf) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzjf.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzE(zzjfVar);
                break;
            case 36:
                zzmq zzmqVar = (zzmq) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzmq.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzF(zzmqVar);
                break;
            case 37:
                zziv zzivVar = (zziv) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zziv.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzq(zzivVar);
                break;
            case 38:
                zzgc zzgcVar = (zzgc) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzgc.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzG(zzgcVar);
                break;
            case 39:
                zzjp zzjpVar = (zzjp) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzjp.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzd(zzjpVar);
                break;
            case 40:
                zzac zzacVar = (zzac) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzac.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzH(zzacVar);
                break;
            case 41:
                zzid zzidVar = (zzid) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzid.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzI(zzidVar);
                break;
            case 42:
                zzif zzifVar = (zzif) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzif.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzK(zzifVar);
                break;
            case 43:
                zzjt zzjtVar = (zzjt) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzjt.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzL(zzjtVar);
                break;
            case 46:
                zzah zzahVar = (zzah) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzah.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzN(zzahVar);
                break;
            case 47:
                zzjr zzjrVar = (zzjr) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzjr.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzM(zzjrVar);
                break;
            case 48:
                zzjj zzjjVar = (zzjj) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzjj.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzO(zzjjVar);
                break;
            case 49:
                zzjv zzjvVar = (zzjv) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzjv.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzJ(zzjvVar);
                break;
            case 50:
                zzjh zzjhVar = (zzjh) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzjh.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzP(zzjhVar);
                break;
            case 51:
                zzih zzihVar = (zzih) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzih.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzQ(zzihVar);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
