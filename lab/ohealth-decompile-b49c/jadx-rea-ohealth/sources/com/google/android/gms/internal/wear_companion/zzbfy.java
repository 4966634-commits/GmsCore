package com.google.android.gms.internal.wear_companion;

import android.database.Cursor;
import com.oplus.aiunit.vision.cql;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzbfy implements zzbgv {
    final /* synthetic */ Cursor zza;
    final /* synthetic */ int zzb;
    final /* synthetic */ int zzc;
    final /* synthetic */ int zzd;
    final /* synthetic */ int zze;
    final /* synthetic */ int zzf;
    final /* synthetic */ int zzg;
    final /* synthetic */ int zzh;
    final /* synthetic */ int zzi;
    final /* synthetic */ int zzj;
    final /* synthetic */ int zzk;
    final /* synthetic */ int zzl;
    final /* synthetic */ int zzm;
    final /* synthetic */ int zzn;
    final /* synthetic */ int zzo;
    final /* synthetic */ int zzp;
    final /* synthetic */ int zzq;
    final /* synthetic */ int zzr;
    final /* synthetic */ zzbfz zzs;

    public zzbfy(zzbfz zzbfzVar, Cursor cursor, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
        this.zza = cursor;
        this.zzb = i;
        this.zzc = i2;
        this.zzd = i3;
        this.zze = i4;
        this.zzf = i5;
        this.zzg = i8;
        this.zzh = i9;
        this.zzi = i10;
        this.zzj = i11;
        this.zzk = i12;
        this.zzl = i13;
        this.zzm = i14;
        this.zzn = i15;
        this.zzo = i16;
        this.zzp = i17;
        this.zzq = i18;
        this.zzr = i19;
        Objects.requireNonNull(zzbfzVar);
        this.zzs = zzbfzVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbgv
    public final int zza() {
        return this.zza.getCount();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbgu
    public final void zzb() {
        this.zza.close();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a4  */
    @Override // com.google.android.gms.internal.wear_companion.zzbgv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ Object zzc(int i) {
        Cursor cursor;
        int i2;
        zzbdy zzbdyVarZzb;
        cursor = this.zza;
        cursor.moveToPosition(i);
        i2 = this.zzb;
        switch (cql.e(cursor.getString(i2))) {
            case "vnd.android.cursor.item/nickname":
                zzbda zzbdaVar = new zzbda();
                zzbdaVar.zza(cursor.getString(this.zzg));
                zzbdyVarZzb = zzbdaVar.zzb();
                break;
            case "vnd.android.cursor.item/name":
                zzbds zzbdsVar = new zzbds();
                zzbdsVar.zza(cursor.getString(this.zzg));
                zzbdsVar.zzb(cursor.getString(this.zzh));
                zzbdsVar.zzc(cursor.getString(this.zzi));
                zzbdsVar.zzd(cursor.getString(this.zzj));
                zzbdsVar.zze(cursor.getString(this.zzk));
                zzbdsVar.zzf(cursor.getString(this.zzl));
                zzbdsVar.zzg(cursor.getString(this.zzm));
                zzbdsVar.zzh(cursor.getString(this.zzn));
                zzbdsVar.zzi(cursor.getString(this.zzo));
                zzbdyVarZzb = zzbdsVar.zzj();
                break;
            case "vnd.android.cursor.item/phone_v2":
                zzbdg zzbdgVar = new zzbdg();
                zzbdgVar.zza(cursor.getInt(this.zzh));
                zzbdgVar.zzb(cursor.getString(this.zzj));
                zzbdgVar.zzc(cursor.getString(this.zzg));
                zzbdgVar.zzd(cursor.getString(this.zzk));
                zzbdyVarZzb = zzbdgVar.zze();
                break;
            case "vnd.android.cursor.item/email_v2":
                zzbcu zzbcuVar = new zzbcu();
                zzbcuVar.zzc(cursor.getString(this.zzg));
                zzbcuVar.zza(cursor.getInt(this.zzh));
                zzbcuVar.zzb(cursor.getString(this.zzj));
                zzbdyVarZzb = zzbcuVar.zzd();
                break;
            case "vnd.android.cursor.item/photo":
                zzbdi zzbdiVar = new zzbdi();
                zzbdiVar.zzb(0L);
                zzbdiVar.zza(cursor.getBlob(this.zzp));
                zzbdiVar.zzb(cursor.getLong(this.zzq));
                zzbdyVarZzb = zzbdiVar.zzc();
                break;
            case "vnd.android.cursor.item/group_membership":
                zzbcy zzbcyVar = new zzbcy();
                zzbcyVar.zza(cursor.getLong(this.zzg));
                zzbdyVarZzb = zzbcyVar.zzb();
                break;
            case "vnd.android.cursor.item/postal-address_v2":
                zzbdm zzbdmVar = new zzbdm();
                zzbdmVar.zza(cursor.getString(this.zzg));
                zzbdmVar.zzb(cursor.getInt(this.zzh));
                zzbdmVar.zzc(cursor.getString(this.zzj));
                zzbdmVar.zzd(cursor.getString(this.zzk));
                zzbdmVar.zze(cursor.getString(this.zzi));
                zzbdmVar.zzf(cursor.getString(this.zzl));
                zzbdmVar.zzg(cursor.getString(this.zzm));
                zzbdmVar.zzh(cursor.getString(this.zzn));
                zzbdmVar.zzi(cursor.getString(this.zzo));
                zzbdmVar.zzj(cursor.getString(this.zzr));
                zzbdyVarZzb = zzbdmVar.zzk();
                break;
            case "vnd.android.cursor.item/organization":
                zzbde zzbdeVar = new zzbde();
                zzbdeVar.zza(cursor.getString(this.zzg));
                zzbdeVar.zzb(cursor.getInt(this.zzh));
                zzbdeVar.zzc(cursor.getString(this.zzj));
                zzbdeVar.zzd(cursor.getString(this.zzk));
                zzbdeVar.zzf(cursor.getString(this.zzi));
                zzbdeVar.zze(cursor.getString(this.zzn));
                zzbdyVarZzb = zzbdeVar.zzg();
                break;
            case "vnd.android.cursor.item/contact_event":
                zzbcw zzbcwVar = new zzbcw();
                zzbcwVar.zza(cursor.getString(this.zzg));
                zzbcwVar.zzb(cursor.getInt(this.zzh));
                zzbcwVar.zzc(cursor.getString(this.zzj));
                zzbdyVarZzb = zzbcwVar.zzd();
                break;
            case "vnd.android.cursor.item/note":
                zzbdc zzbdcVar = new zzbdc();
                zzbdcVar.zza(cursor.getString(this.zzg));
                zzbdyVarZzb = zzbdcVar.zzb();
                break;
            case "vnd.android.cursor.item/relation":
                zzbdo zzbdoVar = new zzbdo();
                zzbdoVar.zza(cursor.getString(this.zzg));
                zzbdoVar.zzb(cursor.getInt(this.zzh));
                zzbdoVar.zzc(cursor.getString(this.zzj));
                zzbdyVarZzb = zzbdoVar.zzd();
                break;
            case "vnd.android.cursor.item/website":
                zzbdu zzbduVar = new zzbdu();
                zzbduVar.zza(cursor.getString(this.zzg));
                zzbduVar.zzb(cursor.getInt(this.zzh));
                zzbduVar.zzc(cursor.getString(this.zzj));
                zzbdyVarZzb = zzbduVar.zzd();
                break;
            case "vnd.android.cursor.item/sip_address":
                zzbdq zzbdqVar = new zzbdq();
                zzbdqVar.zza(cursor.getString(this.zzg));
                zzbdqVar.zzb(cursor.getInt(this.zzh));
                zzbdqVar.zzc(cursor.getString(this.zzj));
                zzbdyVarZzb = zzbdqVar.zzd();
                break;
            default:
                zzbdk zzbdkVar = new zzbdk();
                zzbdkVar.zza(cursor.getString(i2));
                zzbdkVar.zzb(cursor.getString(this.zzg));
                zzbdkVar.zzc(cursor.getString(this.zzj));
                zzbdkVar.zzd(cursor.getString(this.zzh));
                zzbdkVar.zze(cursor.getString(this.zzk));
                zzbdkVar.zzf(cursor.getString(this.zzi));
                zzbdyVarZzb = zzbdkVar.zzg();
                break;
        }
        int i3 = this.zzc;
        cursor.getLong(i3);
        int i4 = this.zzd;
        zzbdyVarZzb.zza = cursor.getLong(i4);
        zzbdyVarZzb.zzb = cursor.getInt(this.zze) != 0;
        zzbdyVarZzb.zzc = cursor.getInt(this.zzf) != 0;
        zzbdyVarZzb.zzd = String.valueOf(cursor.getLong(i4));
        zzbdyVarZzb.zze = String.valueOf(cursor.getLong(i3));
        return zzbdyVarZzb;
    }
}
