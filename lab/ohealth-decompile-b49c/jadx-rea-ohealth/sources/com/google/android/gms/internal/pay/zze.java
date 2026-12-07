package com.google.android.gms.internal.pay;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.pay.zzab;
import com.google.android.gms.pay.zzad;
import com.google.android.gms.pay.zzaf;
import com.google.android.gms.pay.zzah;
import com.google.android.gms.pay.zzaj;
import com.google.android.gms.pay.zzan;
import com.google.android.gms.pay.zzax;
import com.google.android.gms.pay.zzbf;
import com.google.android.gms.pay.zzbx;
import com.google.android.gms.pay.zzj;
import com.google.android.gms.pay.zzl;
import com.google.android.gms.pay.zzt;
import com.google.android.gms.pay.zzv;
import com.oplus.aiunit.vision.gyq;

/* loaded from: classes3.dex */
public abstract class zze extends zzb implements zzf {
    public zze() {
        super("com.google.android.gms.pay.internal.IPayServiceCallbacks");
    }

    @Override // com.google.android.gms.internal.pay.zzb
    public final boolean zza(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        switch (i) {
            case 2:
                Status status = (Status) gyq.a(parcel, Status.CREATOR);
                gyq.b(parcel);
                zzs(status);
                return true;
            case 3:
                Status status2 = (Status) gyq.a(parcel, Status.CREATOR);
                zzv zzvVar = (zzv) gyq.a(parcel, zzv.CREATOR);
                gyq.b(parcel);
                zzn(status2, zzvVar);
                return true;
            case 4:
                Status status3 = (Status) gyq.a(parcel, Status.CREATOR);
                PendingIntent pendingIntent = (PendingIntent) gyq.a(parcel, PendingIntent.CREATOR);
                gyq.b(parcel);
                zzo(status3, pendingIntent);
                return true;
            case 5:
                Status status4 = (Status) gyq.a(parcel, Status.CREATOR);
                zzbf zzbfVar = (zzbf) gyq.a(parcel, zzbf.CREATOR);
                gyq.b(parcel);
                zzp(status4, zzbfVar);
                return true;
            case 6:
                com.google.android.gms.pay.zze zzeVar = (com.google.android.gms.pay.zze) gyq.a(parcel, com.google.android.gms.pay.zze.CREATOR);
                gyq.b(parcel);
                zze(zzeVar);
                return true;
            case 7:
                Status status5 = (Status) gyq.a(parcel, Status.CREATOR);
                zzad zzadVar = (zzad) gyq.a(parcel, zzad.CREATOR);
                gyq.b(parcel);
                zzr(status5, zzadVar);
                return true;
            case 8:
                Status status6 = (Status) gyq.a(parcel, Status.CREATOR);
                boolean zE = gyq.e(parcel);
                gyq.b(parcel);
                zzb(status6, zE);
                return true;
            case 9:
                Status status7 = (Status) gyq.a(parcel, Status.CREATOR);
                zzaf zzafVar = (zzaf) gyq.a(parcel, zzaf.CREATOR);
                gyq.b(parcel);
                zzt(status7, zzafVar);
                return true;
            case 10:
                zzax zzaxVar = (zzax) gyq.a(parcel, zzax.CREATOR);
                gyq.b(parcel);
                zzl(zzaxVar);
                return true;
            case 11:
                Status status8 = (Status) gyq.a(parcel, Status.CREATOR);
                zzl zzlVar = (zzl) gyq.a(parcel, zzl.CREATOR);
                gyq.b(parcel);
                zzj(status8, zzlVar);
                return true;
            case 12:
                Status status9 = (Status) gyq.a(parcel, Status.CREATOR);
                zzj zzjVar = (zzj) gyq.a(parcel, zzj.CREATOR);
                gyq.b(parcel);
                zzd(status9, zzjVar);
                return true;
            case 13:
                Status status10 = (Status) gyq.a(parcel, Status.CREATOR);
                zzt zztVar = (zzt) gyq.a(parcel, zzt.CREATOR);
                gyq.b(parcel);
                zzm(status10, zztVar);
                return true;
            case 14:
                Status status11 = (Status) gyq.a(parcel, Status.CREATOR);
                zzbx zzbxVar = (zzbx) gyq.a(parcel, zzbx.CREATOR);
                gyq.b(parcel);
                zzu(status11, zzbxVar);
                return true;
            case 15:
                Status status12 = (Status) gyq.a(parcel, Status.CREATOR);
                byte[] bArrCreateByteArray = parcel.createByteArray();
                gyq.b(parcel);
                zzc(status12, bArrCreateByteArray);
                return true;
            case 16:
                Status status13 = (Status) gyq.a(parcel, Status.CREATOR);
                com.google.android.gms.pay.zzn zznVar = (com.google.android.gms.pay.zzn) gyq.a(parcel, com.google.android.gms.pay.zzn.CREATOR);
                gyq.b(parcel);
                zzk(status13, zznVar);
                return true;
            case 17:
                Status status14 = (Status) gyq.a(parcel, Status.CREATOR);
                long j = parcel.readLong();
                gyq.b(parcel);
                zzi(status14, j);
                return true;
            case 18:
                Status status15 = (Status) gyq.a(parcel, Status.CREATOR);
                gyq.b(parcel);
                zzg(status15);
                return true;
            case 19:
                Status status16 = (Status) gyq.a(parcel, Status.CREATOR);
                zzan zzanVar = (zzan) gyq.a(parcel, zzan.CREATOR);
                gyq.b(parcel);
                zzf(status16, zzanVar);
                return true;
            case 20:
                Status status17 = (Status) gyq.a(parcel, Status.CREATOR);
                int i3 = parcel.readInt();
                gyq.b(parcel);
                zzh(status17, i3);
                return true;
            case 21:
                Status status18 = (Status) gyq.a(parcel, Status.CREATOR);
                zzah zzahVar = (zzah) gyq.a(parcel, zzah.CREATOR);
                gyq.b(parcel);
                zzv(status18, zzahVar);
                return true;
            case 22:
                Status status19 = (Status) gyq.a(parcel, Status.CREATOR);
                zzaj zzajVar = (zzaj) gyq.a(parcel, zzaj.CREATOR);
                gyq.b(parcel);
                zzw(status19, zzajVar);
                return true;
            case 23:
                Status status20 = (Status) gyq.a(parcel, Status.CREATOR);
                zzab zzabVar = (zzab) gyq.a(parcel, zzab.CREATOR);
                gyq.b(parcel);
                zzq(status20, zzabVar);
                return true;
            default:
                return false;
        }
    }
}
