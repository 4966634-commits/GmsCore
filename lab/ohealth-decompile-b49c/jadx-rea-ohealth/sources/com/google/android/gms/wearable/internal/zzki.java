package com.google.android.gms.wearable.internal;

import android.accounts.Account;
import android.net.Uri;
import android.os.IInterface;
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
public interface zzki extends IInterface {
    void zzA(zzkd zzkdVar, String str) throws RemoteException;

    void zzB(zzkd zzkdVar, String str) throws RemoteException;

    void zzC(zzkd zzkdVar, String str) throws RemoteException;

    void zzD(zzkd zzkdVar, String str, int i) throws RemoteException;

    void zzE(zzkd zzkdVar, int i) throws RemoteException;

    void zzF(zzkd zzkdVar, String str) throws RemoteException;

    void zzG(zzkd zzkdVar, String str) throws RemoteException;

    void zzH(zzkd zzkdVar, zzh zzhVar) throws RemoteException;

    void zzI(zzkd zzkdVar, zzmy zzmyVar) throws RemoteException;

    void zzJ(zzkd zzkdVar) throws RemoteException;

    void zzK(zzkd zzkdVar) throws RemoteException;

    void zzL(zzkd zzkdVar) throws RemoteException;

    void zzM(zzkd zzkdVar, String str, String str2) throws RemoteException;

    void zzN(zzkd zzkdVar, String str) throws RemoteException;

    void zzO(zzkd zzkdVar, String str, int i) throws RemoteException;

    void zzP(zzkd zzkdVar, zzjy zzjyVar, String str) throws RemoteException;

    void zzQ(zzkd zzkdVar, zzjy zzjyVar, String str) throws RemoteException;

    void zzR(zzkd zzkdVar, String str, ParcelFileDescriptor parcelFileDescriptor) throws RemoteException;

    void zzS(zzkd zzkdVar, String str, ParcelFileDescriptor parcelFileDescriptor, long j, long j2) throws RemoteException;

    void zzT(zzkd zzkdVar) throws RemoteException;

    void zzU(zzkd zzkdVar, String str, String str2) throws RemoteException;

    void zzV(zzkd zzkdVar, String str) throws RemoteException;

    void zzW(zzkd zzkdVar, boolean z) throws RemoteException;

    void zzX(zzkd zzkdVar, boolean z) throws RemoteException;

    void zzY(zzkd zzkdVar, String str, boolean z) throws RemoteException;

    void zzZ(zzkd zzkdVar) throws RemoteException;

    void zzaA(zzkd zzkdVar, zzkr zzkrVar) throws RemoteException;

    void zzaB(zzkd zzkdVar) throws RemoteException;

    void zzaC(zzkd zzkdVar, AppTheme appTheme) throws RemoteException;

    void zzaD(zzkd zzkdVar, zznc zzncVar, zzka zzkaVar) throws RemoteException;

    void zzaE(zzkd zzkdVar, zzka zzkaVar) throws RemoteException;

    void zzaa(zzkd zzkdVar) throws RemoteException;

    void zzab(zzkd zzkdVar, int i) throws RemoteException;

    void zzac(zzkd zzkdVar, int i, String str) throws RemoteException;

    void zzad(zzkd zzkdVar) throws RemoteException;

    void zzae(zzkd zzkdVar, zzge zzgeVar) throws RemoteException;

    void zzaf(zzkd zzkdVar, zzd zzdVar) throws RemoteException;

    void zzag(zzkd zzkdVar, zzl zzlVar) throws RemoteException;

    void zzah(zzkd zzkdVar, zzms zzmsVar) throws RemoteException;

    void zzai(zzkd zzkdVar, AppRecommendationsRequest appRecommendationsRequest) throws RemoteException;

    void zzaj(zzkd zzkdVar, AppTheme appTheme) throws RemoteException;

    void zzak(zzkd zzkdVar, String str) throws RemoteException;

    void zzal(zzkd zzkdVar, String str) throws RemoteException;

    void zzam(zzkd zzkdVar, String str) throws RemoteException;

    void zzan(zzkd zzkdVar) throws RemoteException;

    void zzao(zzkd zzkdVar, zznl zznlVar) throws RemoteException;

    void zzap(zzkd zzkdVar, String str) throws RemoteException;

    void zzaq(zzkd zzkdVar, zzhz zzhzVar) throws RemoteException;

    void zzar(zzkd zzkdVar, zzhz zzhzVar) throws RemoteException;

    void zzas(zzkd zzkdVar) throws RemoteException;

    void zzat(zzkd zzkdVar, String str) throws RemoteException;

    void zzau(zzkd zzkdVar, ConnectionDelayConfig connectionDelayConfig) throws RemoteException;

    void zzav(zzkd zzkdVar, String str) throws RemoteException;

    void zzaw(zzkd zzkdVar, String str) throws RemoteException;

    void zzax(zzkd zzkdVar, zzmw zzmwVar) throws RemoteException;

    void zzay(zzkd zzkdVar, zzkn zzknVar) throws RemoteException;

    void zzaz(zzkd zzkdVar, zzkp zzkpVar) throws RemoteException;

    void zzd(zzkd zzkdVar, ConnectionConfiguration connectionConfiguration) throws RemoteException;

    void zze(zzkd zzkdVar, String str) throws RemoteException;

    void zzf(zzkd zzkdVar, ConnectionConfiguration connectionConfiguration) throws RemoteException;

    void zzg(zzkd zzkdVar, ConnectionConfiguration connectionConfiguration) throws RemoteException;

    void zzh(zzkd zzkdVar) throws RemoteException;

    void zzi(zzkd zzkdVar) throws RemoteException;

    void zzj(zzkd zzkdVar, String str, Account account, String str2, String str3) throws RemoteException;

    void zzk(zzkd zzkdVar, String str) throws RemoteException;

    void zzl(zzkd zzkdVar, String str) throws RemoteException;

    void zzm(zzkd zzkdVar, String str, boolean z) throws RemoteException;

    void zzn(zzkd zzkdVar, String str, int i) throws RemoteException;

    void zzo(zzkd zzkdVar, PutDataRequest putDataRequest) throws RemoteException;

    void zzp(zzkd zzkdVar, Uri uri) throws RemoteException;

    void zzq(zzkd zzkdVar) throws RemoteException;

    void zzr(zzkd zzkdVar, Uri uri, int i) throws RemoteException;

    void zzs(zzkd zzkdVar, Uri uri, int i) throws RemoteException;

    void zzt(zzkd zzkdVar, String str, String str2, byte[] bArr) throws RemoteException;

    void zzu(zzkd zzkdVar, String str, String str2, byte[] bArr, MessageOptions messageOptions) throws RemoteException;

    void zzv(zzkd zzkdVar, String str, String str2, byte[] bArr) throws RemoteException;

    void zzw(zzkd zzkdVar, String str, String str2, byte[] bArr, MessageOptions messageOptions) throws RemoteException;

    void zzx(zzkd zzkdVar, Asset asset) throws RemoteException;

    void zzy(zzkd zzkdVar) throws RemoteException;

    void zzz(zzkd zzkdVar) throws RemoteException;
}
