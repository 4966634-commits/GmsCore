package com.google.android.gms.wearable.internal;

import android.accounts.Account;
import android.net.Uri;
import android.os.IBinder;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import com.google.android.gms.wearable.AppRecommendationsRequest;
import com.google.android.gms.wearable.AppTheme;
import com.google.android.gms.wearable.Asset;
import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.gms.wearable.ConnectionDelayConfig;
import com.google.android.gms.wearable.MessageOptions;
import com.google.android.gms.wearable.PutDataRequest;

/* loaded from: classes3.dex */
public final class zzkh extends com.google.android.gms.internal.wearable_oem.zza implements zzki {
    public zzkh(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.wearable.internal.IWearableService");
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzA(zzkd zzkdVar, String str) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        parcelZza.writeString(str);
        zzaF(63, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzB(zzkd zzkdVar, String str) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        parcelZza.writeString(str);
        zzaF(67, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzC(zzkd zzkdVar, String str) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        parcelZza.writeString(str);
        zzaF(90, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzD(zzkd zzkdVar, String str, int i) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        parcelZza.writeString(str);
        parcelZza.writeInt(i);
        zzaF(42, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzE(zzkd zzkdVar, int i) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        parcelZza.writeInt(i);
        zzaF(43, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzF(zzkd zzkdVar, String str) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        parcelZza.writeString(str);
        zzaF(46, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzG(zzkd zzkdVar, String str) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        parcelZza.writeString(str);
        zzaF(47, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzH(zzkd zzkdVar, zzh zzhVar) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        com.google.android.gms.internal.wearable_oem.zzc.zzb(parcelZza, zzhVar);
        zzaF(16, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzI(zzkd zzkdVar, zzmy zzmyVar) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        com.google.android.gms.internal.wearable_oem.zzc.zzb(parcelZza, zzmyVar);
        zzaF(17, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzJ(zzkd zzkdVar) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        zzaF(25, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzK(zzkd zzkdVar) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        zzaF(26, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzL(zzkd zzkdVar) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        zzaF(30, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzM(zzkd zzkdVar, String str, String str2) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        zzaF(31, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzN(zzkd zzkdVar, String str) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        parcelZza.writeString(str);
        zzaF(32, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzO(zzkd zzkdVar, String str, int i) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        parcelZza.writeString(str);
        parcelZza.writeInt(i);
        zzaF(33, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzP(zzkd zzkdVar, zzjy zzjyVar, String str) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzjyVar);
        parcelZza.writeString(str);
        zzaF(34, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzQ(zzkd zzkdVar, zzjy zzjyVar, String str) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzjyVar);
        parcelZza.writeString(str);
        zzaF(35, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzR(zzkd zzkdVar, String str, ParcelFileDescriptor parcelFileDescriptor) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        parcelZza.writeString(str);
        com.google.android.gms.internal.wearable_oem.zzc.zzb(parcelZza, parcelFileDescriptor);
        zzaF(38, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzS(zzkd zzkdVar, String str, ParcelFileDescriptor parcelFileDescriptor, long j, long j2) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        parcelZza.writeString(str);
        com.google.android.gms.internal.wearable_oem.zzc.zzb(parcelZza, parcelFileDescriptor);
        parcelZza.writeLong(j);
        parcelZza.writeLong(j2);
        zzaF(39, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzT(zzkd zzkdVar) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        zzaF(37, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzU(zzkd zzkdVar, String str, String str2) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        zzaF(88, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzV(zzkd zzkdVar, String str) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        parcelZza.writeString(str);
        zzaF(89, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzW(zzkd zzkdVar, boolean z) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        parcelZza.writeInt(z ? 1 : 0);
        zzaF(48, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzX(zzkd zzkdVar, boolean z) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        parcelZza.writeInt(z ? 1 : 0);
        zzaF(50, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzY(zzkd zzkdVar, String str, boolean z) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        parcelZza.writeString(str);
        parcelZza.writeInt(z ? 1 : 0);
        zzaF(75, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzZ(zzkd zzkdVar) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        zzaF(51, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzaA(zzkd zzkdVar, zzkr zzkrVar) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        com.google.android.gms.internal.wearable_oem.zzc.zzb(parcelZza, zzkrVar);
        zzaF(108, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzaB(zzkd zzkdVar) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        zzaF(109, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzaC(zzkd zzkdVar, AppTheme appTheme) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        com.google.android.gms.internal.wearable_oem.zzc.zzb(parcelZza, appTheme);
        zzaF(110, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzaD(zzkd zzkdVar, zznc zzncVar, zzka zzkaVar) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        com.google.android.gms.internal.wearable_oem.zzc.zzb(parcelZza, zzncVar);
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkaVar);
        zzaF(112, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzaE(zzkd zzkdVar, zzka zzkaVar) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkaVar);
        zzaF(113, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzaa(zzkd zzkdVar) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        zzaF(52, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzab(zzkd zzkdVar, int i) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        parcelZza.writeInt(i);
        zzaF(61, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzac(zzkd zzkdVar, int i, String str) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        parcelZza.writeInt(i);
        parcelZza.writeString(str);
        zzaF(62, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzad(zzkd zzkdVar) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        zzaF(65, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzae(zzkd zzkdVar, zzge zzgeVar) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        com.google.android.gms.internal.wearable_oem.zzc.zzb(parcelZza, zzgeVar);
        zzaF(104, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzaf(zzkd zzkdVar, zzd zzdVar) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        com.google.android.gms.internal.wearable_oem.zzc.zzb(parcelZza, zzdVar);
        zzaF(66, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzag(zzkd zzkdVar, zzl zzlVar) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        com.google.android.gms.internal.wearable_oem.zzc.zzb(parcelZza, zzlVar);
        zzaF(70, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzah(zzkd zzkdVar, zzms zzmsVar) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        com.google.android.gms.internal.wearable_oem.zzc.zzb(parcelZza, zzmsVar);
        zzaF(71, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzai(zzkd zzkdVar, AppRecommendationsRequest appRecommendationsRequest) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        com.google.android.gms.internal.wearable_oem.zzc.zzb(parcelZza, appRecommendationsRequest);
        zzaF(68, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzaj(zzkd zzkdVar, AppTheme appTheme) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        com.google.android.gms.internal.wearable_oem.zzc.zzb(parcelZza, appTheme);
        zzaF(77, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzak(zzkd zzkdVar, String str) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        parcelZza.writeString(str);
        zzaF(78, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzal(zzkd zzkdVar, String str) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        parcelZza.writeString(str);
        zzaF(79, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzam(zzkd zzkdVar, String str) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        parcelZza.writeString(str);
        zzaF(91, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzan(zzkd zzkdVar) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        zzaF(80, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzao(zzkd zzkdVar, zznl zznlVar) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        com.google.android.gms.internal.wearable_oem.zzc.zzb(parcelZza, zznlVar);
        zzaF(82, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzap(zzkd zzkdVar, String str) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        parcelZza.writeString(str);
        zzaF(111, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzaq(zzkd zzkdVar, zzhz zzhzVar) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        com.google.android.gms.internal.wearable_oem.zzc.zzb(parcelZza, zzhzVar);
        zzaF(114, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzar(zzkd zzkdVar, zzhz zzhzVar) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        com.google.android.gms.internal.wearable_oem.zzc.zzb(parcelZza, zzhzVar);
        zzaF(115, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzas(zzkd zzkdVar) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        zzaF(85, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzat(zzkd zzkdVar, String str) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        parcelZza.writeString(str);
        zzaF(93, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzau(zzkd zzkdVar, ConnectionDelayConfig connectionDelayConfig) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        com.google.android.gms.internal.wearable_oem.zzc.zzb(parcelZza, connectionDelayConfig);
        zzaF(101, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzav(zzkd zzkdVar, String str) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        parcelZza.writeString(str);
        zzaF(103, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzaw(zzkd zzkdVar, String str) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        parcelZza.writeString(str);
        zzaF(102, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzax(zzkd zzkdVar, zzmw zzmwVar) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        com.google.android.gms.internal.wearable_oem.zzc.zzb(parcelZza, zzmwVar);
        zzaF(105, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzay(zzkd zzkdVar, zzkn zzknVar) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        com.google.android.gms.internal.wearable_oem.zzc.zzb(parcelZza, zzknVar);
        zzaF(106, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzaz(zzkd zzkdVar, zzkp zzkpVar) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        com.google.android.gms.internal.wearable_oem.zzc.zzb(parcelZza, zzkpVar);
        zzaF(107, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzd(zzkd zzkdVar, ConnectionConfiguration connectionConfiguration) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        com.google.android.gms.internal.wearable_oem.zzc.zzb(parcelZza, connectionConfiguration);
        zzaF(20, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zze(zzkd zzkdVar, String str) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        parcelZza.writeString(str);
        zzaF(21, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzf(zzkd zzkdVar, ConnectionConfiguration connectionConfiguration) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        com.google.android.gms.internal.wearable_oem.zzc.zzb(parcelZza, connectionConfiguration);
        zzaF(76, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzg(zzkd zzkdVar, ConnectionConfiguration connectionConfiguration) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        com.google.android.gms.internal.wearable_oem.zzc.zzb(parcelZza, connectionConfiguration);
        zzaF(74, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzh(zzkd zzkdVar) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        zzaF(22, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzi(zzkd zzkdVar) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        zzaF(73, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzj(zzkd zzkdVar, String str, Account account, String str2, String str3) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        parcelZza.writeString(str);
        com.google.android.gms.internal.wearable_oem.zzc.zzb(parcelZza, account);
        parcelZza.writeString(str2);
        parcelZza.writeString(str3);
        zzaF(64, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzk(zzkd zzkdVar, String str) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        parcelZza.writeString(str);
        zzaF(23, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzl(zzkd zzkdVar, String str) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        parcelZza.writeString(str);
        zzaF(24, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzm(zzkd zzkdVar, String str, boolean z) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        parcelZza.writeString(str);
        parcelZza.writeInt(z ? 1 : 0);
        zzaF(69, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzn(zzkd zzkdVar, String str, int i) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        parcelZza.writeString(str);
        parcelZza.writeInt(i);
        zzaF(72, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzo(zzkd zzkdVar, PutDataRequest putDataRequest) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        com.google.android.gms.internal.wearable_oem.zzc.zzb(parcelZza, putDataRequest);
        zzaF(6, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzp(zzkd zzkdVar, Uri uri) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        com.google.android.gms.internal.wearable_oem.zzc.zzb(parcelZza, uri);
        zzaF(7, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzq(zzkd zzkdVar) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        zzaF(8, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzr(zzkd zzkdVar, Uri uri, int i) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        com.google.android.gms.internal.wearable_oem.zzc.zzb(parcelZza, uri);
        parcelZza.writeInt(i);
        zzaF(40, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzs(zzkd zzkdVar, Uri uri, int i) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        com.google.android.gms.internal.wearable_oem.zzc.zzb(parcelZza, uri);
        parcelZza.writeInt(i);
        zzaF(41, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzt(zzkd zzkdVar, String str, String str2, byte[] bArr) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        parcelZza.writeByteArray(bArr);
        zzaF(12, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzu(zzkd zzkdVar, String str, String str2, byte[] bArr, MessageOptions messageOptions) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        parcelZza.writeByteArray(bArr);
        com.google.android.gms.internal.wearable_oem.zzc.zzb(parcelZza, messageOptions);
        zzaF(59, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzv(zzkd zzkdVar, String str, String str2, byte[] bArr) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        parcelZza.writeByteArray(bArr);
        zzaF(58, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzw(zzkd zzkdVar, String str, String str2, byte[] bArr, MessageOptions messageOptions) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        parcelZza.writeByteArray(bArr);
        com.google.android.gms.internal.wearable_oem.zzc.zzb(parcelZza, messageOptions);
        zzaF(60, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzx(zzkd zzkdVar, Asset asset) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        com.google.android.gms.internal.wearable_oem.zzc.zzb(parcelZza, asset);
        zzaF(13, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzy(zzkd zzkdVar) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        zzaF(14, parcelZza);
    }

    @Override // com.google.android.gms.wearable.internal.zzki
    public final void zzz(zzkd zzkdVar) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.wearable_oem.zzc.zzc(parcelZza, zzkdVar);
        zzaF(15, parcelZza);
    }
}
