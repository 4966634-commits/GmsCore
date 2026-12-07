package com.google.android.gms.smartdevice.postsetup;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.b;
import com.google.android.gms.internal.smartdevice.zzay;
import com.google.android.gms.internal.smartdevice.zzaz;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.nlm;
import com.oplus.aiunit.vision.okm;
import com.oplus.aiunit.vision.yug;

/* loaded from: classes3.dex */
public class PostSetupClient extends b<a.d.c> implements PostSetupApi {

    @NonNull
    public static final String KEY_SETUP_FLOW = "SETUP_FLOW";

    @NonNull
    public static final String KEY_SOURCE_MANUFACTURER = "SOURCE_MANUFACTURER";

    @NonNull
    public static final String KEY_SOURCE_MODEL = "SOURCE_MODEL";

    @NonNull
    public static final a.g zza;

    @NonNull
    public static final a.AbstractC0197a zzb;

    @NonNull
    public static final a zzc;

    static {
        a.g gVar = new a.g();
        zza = gVar;
        zzn zznVar = new zzn();
        zzb = zznVar;
        zzc = new a("SmartDevice.postsetup.API", zznVar, gVar);
    }

    public PostSetupClient(@NonNull Context context) {
        super(context, (a<a.d.c>) zzc, a.d.J, b.a.c);
    }

    @Override // com.google.android.gms.smartdevice.postsetup.PostSetupApi
    @NonNull
    public nkm<ConnectionHint> getConnectionHint() {
        return doWrite(okm.a().b(new yug() { // from class: com.google.android.gms.smartdevice.postsetup.zze
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.oplus.aiunit.vision.yug
            public final void accept(Object obj, Object obj2) throws RemoteException {
                ((zzay) ((zzaz) obj).getService()).zzd(new zzo(this.zza, (nlm) obj2));
            }
        }).d(com.google.android.gms.smartdevice.zza.zzg).e(20727).a());
    }

    @Override // com.google.android.gms.smartdevice.postsetup.PostSetupApi
    @NonNull
    public nkm<Bundle> getRestoreInformation() {
        return doWrite(okm.a().b(new yug() { // from class: com.google.android.gms.smartdevice.postsetup.zzg
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.oplus.aiunit.vision.yug
            public final void accept(Object obj, Object obj2) throws RemoteException {
                ((zzay) ((zzaz) obj).getService()).zze(new zzu(this.zza, (nlm) obj2));
            }
        }).d(com.google.android.gms.smartdevice.zza.zzm).e(20755).a());
    }

    @Override // com.google.android.gms.smartdevice.postsetup.PostSetupApi
    @NonNull
    public nkm<PostSetupAuthData> sourceAuthenticate(@NonNull final HandshakeData handshakeData) {
        return doWrite(okm.a().b(new yug() { // from class: com.google.android.gms.smartdevice.postsetup.zzl
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.oplus.aiunit.vision.yug
            public final void accept(Object obj, Object obj2) throws RemoteException {
                ((zzay) ((zzaz) obj).getService()).zzf(new zzq(this.zza, (nlm) obj2), handshakeData);
            }
        }).d(com.google.android.gms.smartdevice.zza.zzg).e(20729).a());
    }

    @Override // com.google.android.gms.smartdevice.postsetup.PostSetupApi
    @NonNull
    public nkm<HandshakeData> sourceHandshakeInit(@NonNull final HandshakeData handshakeData) {
        return doWrite(okm.a().b(new yug() { // from class: com.google.android.gms.smartdevice.postsetup.zzh
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.oplus.aiunit.vision.yug
            public final void accept(Object obj, Object obj2) throws RemoteException {
                ((zzay) ((zzaz) obj).getService()).zzg(new zzp(this.zza, (nlm) obj2), handshakeData);
            }
        }).d(com.google.android.gms.smartdevice.zza.zzg).e(20728).a());
    }

    @Override // com.google.android.gms.smartdevice.postsetup.PostSetupApi
    @NonNull
    public nkm<Void> startRestore() {
        return doWrite(okm.a().b(new yug() { // from class: com.google.android.gms.smartdevice.postsetup.zzi
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.oplus.aiunit.vision.yug
            public final void accept(Object obj, Object obj2) throws RemoteException {
                ((zzay) ((zzaz) obj).getService()).zzh(new zzv(this.zza, (nlm) obj2));
            }
        }).d(com.google.android.gms.smartdevice.zza.zzm).e(20756).a());
    }

    @Override // com.google.android.gms.smartdevice.postsetup.PostSetupApi
    @NonNull
    public final nkm<StartServiceResponse> startServiceOnSource(@NonNull final String str, @NonNull final String str2, @NonNull final Bundle bundle) {
        return doWrite(okm.a().b(new yug() { // from class: com.google.android.gms.smartdevice.postsetup.zzj
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.oplus.aiunit.vision.yug
            public final void accept(Object obj, Object obj2) throws RemoteException {
                ((zzay) ((zzaz) obj).getService()).zzi(new zzm(this.zza, (nlm) obj2), str, str2, bundle);
            }
        }).d(com.google.android.gms.smartdevice.zza.zzn).e(20759).a());
    }

    @Override // com.google.android.gms.smartdevice.postsetup.PostSetupApi
    @NonNull
    public nkm<PostSetupAuthData> targetAuthenticate(@NonNull final HandshakeData handshakeData) {
        return doWrite(okm.a().b(new yug() { // from class: com.google.android.gms.smartdevice.postsetup.zzk
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.oplus.aiunit.vision.yug
            public final void accept(Object obj, Object obj2) throws RemoteException {
                ((zzay) ((zzaz) obj).getService()).zzj(new zzt(this.zza, (nlm) obj2), handshakeData);
            }
        }).d(com.google.android.gms.smartdevice.zza.zzg).e(20732).a());
    }

    @Override // com.google.android.gms.smartdevice.postsetup.PostSetupApi
    @NonNull
    public nkm<HandshakeData> targetHandshakeFinish(@NonNull final HandshakeData handshakeData) {
        return doWrite(okm.a().b(new yug() { // from class: com.google.android.gms.smartdevice.postsetup.zzd
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.oplus.aiunit.vision.yug
            public final void accept(Object obj, Object obj2) throws RemoteException {
                ((zzay) ((zzaz) obj).getService()).zzk(new zzs(this.zza, (nlm) obj2), handshakeData);
            }
        }).d(com.google.android.gms.smartdevice.zza.zzg).e(20731).a());
    }

    @Override // com.google.android.gms.smartdevice.postsetup.PostSetupApi
    @NonNull
    public nkm<HandshakeData> targetHandshakeInit() {
        return doWrite(okm.a().b(new yug() { // from class: com.google.android.gms.smartdevice.postsetup.zzf
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.oplus.aiunit.vision.yug
            public final void accept(Object obj, Object obj2) throws RemoteException {
                ((zzay) ((zzaz) obj).getService()).zzl(new zzr(this.zza, (nlm) obj2));
            }
        }).d(com.google.android.gms.smartdevice.zza.zzg).e(20730).a());
    }
}
