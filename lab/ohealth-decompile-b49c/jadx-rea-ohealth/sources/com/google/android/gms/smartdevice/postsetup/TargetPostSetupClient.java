package com.google.android.gms.smartdevice.postsetup;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.b;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.nlm;
import com.oplus.aiunit.vision.okm;
import com.oplus.aiunit.vision.yug;

/* loaded from: classes3.dex */
public class TargetPostSetupClient extends b<a.d.c> implements TargetPostSetupApi {

    @NonNull
    public static final String KEY_RESTORE_APP = "RESTORE_APP";

    @NonNull
    public static final String KEY_SETUP_FLOW = "SETUP_FLOW";

    @NonNull
    public static final String KEY_SOURCE_ANDROID_ID = "SOURCE_ANDROID_ID";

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
        zzal zzalVar = new zzal();
        zzb = zzalVar;
        zzc = new a("SmartDevice.postsetup.TARGET_API", zzalVar, gVar);
    }

    public TargetPostSetupClient(@NonNull Context context) {
        super(context, (a<a.d.c>) zzc, a.d.J, b.a.c);
    }

    @Override // com.google.android.gms.smartdevice.postsetup.TargetPostSetupApi
    @NonNull
    public nkm<PostSetupAuthData> authenticate(@NonNull final HandshakeData handshakeData) {
        return doWrite(okm.a().b(new yug() { // from class: com.google.android.gms.smartdevice.postsetup.zzah
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.oplus.aiunit.vision.yug
            public final void accept(Object obj, Object obj2) throws RemoteException {
                ((com.google.android.gms.internal.smartdevice.zzk) ((com.google.android.gms.internal.smartdevice.zzo) obj).getService()).zzd(new zzap(this.zza, (nlm) obj2), handshakeData);
            }
        }).d(com.google.android.gms.smartdevice.zza.zza).e(20739).a());
    }

    @Override // com.google.android.gms.smartdevice.postsetup.TargetPostSetupApi
    @NonNull
    public final nkm<Void> cleanRestoreInformation() {
        return doWrite(okm.a().b(new yug() { // from class: com.google.android.gms.smartdevice.postsetup.zzag
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.oplus.aiunit.vision.yug
            public final void accept(Object obj, Object obj2) throws RemoteException {
                ((com.google.android.gms.internal.smartdevice.zzk) ((com.google.android.gms.internal.smartdevice.zzo) obj).getService()).zze(new zzas(this.zza, (nlm) obj2));
            }
        }).d(com.google.android.gms.smartdevice.zza.zzp).e(20760).a());
    }

    @Override // com.google.android.gms.smartdevice.postsetup.TargetPostSetupApi
    @NonNull
    public nkm<ConnectionHint> getConnectionHint() {
        return doWrite(okm.a().b(new yug() { // from class: com.google.android.gms.smartdevice.postsetup.zzaf
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.oplus.aiunit.vision.yug
            public final void accept(Object obj, Object obj2) throws RemoteException {
                ((com.google.android.gms.internal.smartdevice.zzk) ((com.google.android.gms.internal.smartdevice.zzo) obj).getService()).zzf(new zzam(this.zza, (nlm) obj2));
            }
        }).d(com.google.android.gms.smartdevice.zza.zza).e(20736).a());
    }

    @Override // com.google.android.gms.smartdevice.postsetup.TargetPostSetupApi
    @NonNull
    public nkm<Bundle> getRestoreInformation() {
        return doWrite(okm.a().b(new yug() { // from class: com.google.android.gms.smartdevice.postsetup.zzai
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.oplus.aiunit.vision.yug
            public final void accept(Object obj, Object obj2) throws RemoteException {
                ((com.google.android.gms.internal.smartdevice.zzk) ((com.google.android.gms.internal.smartdevice.zzo) obj).getService()).zzg(new zzaq(this.zza, (nlm) obj2));
            }
        }).d(com.google.android.gms.smartdevice.zza.zzk).e(20755).a());
    }

    @Override // com.google.android.gms.smartdevice.postsetup.TargetPostSetupApi
    @NonNull
    public nkm<HandshakeData> handshakeFinish(@NonNull final HandshakeData handshakeData) {
        return doWrite(okm.a().b(new yug() { // from class: com.google.android.gms.smartdevice.postsetup.zzak
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.oplus.aiunit.vision.yug
            public final void accept(Object obj, Object obj2) throws RemoteException {
                ((com.google.android.gms.internal.smartdevice.zzk) ((com.google.android.gms.internal.smartdevice.zzo) obj).getService()).zzh(new zzao(this.zza, (nlm) obj2), handshakeData);
            }
        }).d(com.google.android.gms.smartdevice.zza.zza).e(20738).a());
    }

    @Override // com.google.android.gms.smartdevice.postsetup.TargetPostSetupApi
    @NonNull
    public nkm<HandshakeData> handshakeInit() {
        return doWrite(okm.a().b(new yug() { // from class: com.google.android.gms.smartdevice.postsetup.zzae
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.oplus.aiunit.vision.yug
            public final void accept(Object obj, Object obj2) throws RemoteException {
                ((com.google.android.gms.internal.smartdevice.zzk) ((com.google.android.gms.internal.smartdevice.zzo) obj).getService()).zzi(new zzan(this.zza, (nlm) obj2));
            }
        }).d(com.google.android.gms.smartdevice.zza.zza).e(20737).a());
    }

    @Override // com.google.android.gms.smartdevice.postsetup.TargetPostSetupApi
    @NonNull
    public nkm<Void> startRestore() {
        return doWrite(okm.a().b(new yug() { // from class: com.google.android.gms.smartdevice.postsetup.zzaj
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.oplus.aiunit.vision.yug
            public final void accept(Object obj, Object obj2) throws RemoteException {
                ((com.google.android.gms.internal.smartdevice.zzk) ((com.google.android.gms.internal.smartdevice.zzo) obj).getService()).zzj(new zzar(this.zza, (nlm) obj2));
            }
        }).d(com.google.android.gms.smartdevice.zza.zzl).e(20756).a());
    }
}
