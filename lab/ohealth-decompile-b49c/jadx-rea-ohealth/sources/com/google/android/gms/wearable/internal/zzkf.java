package com.google.android.gms.wearable.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.data.DataHolder;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public abstract class zzkf extends com.google.android.gms.internal.wearable_oem.zzb implements zzkg {
    public zzkf() {
        super("com.google.android.gms.wearable.internal.IWearableListener");
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzb
    public final boolean zza(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        zzkb zzkbVar;
        switch (i) {
            case 1:
                DataHolder dataHolder = (DataHolder) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, DataHolder.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzb(dataHolder);
                return true;
            case 2:
                zzll zzllVar = (zzll) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzll.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzc(zzllVar);
                return true;
            case 3:
                zzmi zzmiVar = (zzmi) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzmi.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzd(zzmiVar);
                return true;
            case 4:
                zzmi zzmiVar2 = (zzmi) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzmi.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zze(zzmiVar2);
                return true;
            case 5:
                ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(zzmi.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzf(arrayListCreateTypedArrayList);
                return true;
            case 6:
                zzr zzrVar = (zzr) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzr.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzh(zzrVar);
                return true;
            case 7:
                zzbz zzbzVar = (zzbz) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzbz.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzj(zzbzVar);
                return true;
            case 8:
                zzbb zzbbVar = (zzbb) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzbb.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzg(zzbbVar);
                return true;
            case 9:
                zzo zzoVar = (zzo) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzo.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzi(zzoVar);
                return true;
            case 10:
            case 11:
            case 12:
            default:
                return false;
            case 13:
                zzll zzllVar2 = (zzll) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzll.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    zzkbVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IRpcResponseCallback");
                    zzkbVar = iInterfaceQueryLocalInterface instanceof zzkb ? (zzkb) iInterfaceQueryLocalInterface : new zzkb(strongBinder);
                }
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzo(zzllVar2, zzkbVar);
                return true;
            case 14:
                zzgc zzgcVar = (zzgc) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzgc.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzk(zzgcVar);
                return true;
            case 15:
                zzfg zzfgVar = (zzfg) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzfg.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzl(zzfgVar);
                return true;
            case 16:
                zzmh zzmhVar = (zzmh) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzmh.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzm(zzmhVar);
                return true;
            case 17:
                zzne zzneVar = (zzne) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzne.CREATOR);
                com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
                zzn(zzneVar);
                return true;
        }
    }
}
