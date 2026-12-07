package com.google.android.gms.smartdevice.postsetup;

import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.b;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.nlm;
import com.oplus.aiunit.vision.okm;
import com.oplus.aiunit.vision.yug;

/* loaded from: classes3.dex */
public class SourcePostSetupClient extends b<a.d.c> implements SourcePostSetupApi {

    @NonNull
    public static final a.g zza;

    @NonNull
    public static final a.AbstractC0197a zzb;

    @NonNull
    public static final a zzc;

    static {
        a.g gVar = new a.g();
        zza = gVar;
        zzz zzzVar = new zzz();
        zzb = zzzVar;
        zzc = new a("SmartDevice.postsetup.SOURCE_API", zzzVar, gVar);
    }

    public SourcePostSetupClient(@NonNull Context context) {
        super(context, (a<a.d.c>) zzc, a.d.J, b.a.c);
    }

    @Override // com.google.android.gms.smartdevice.postsetup.SourcePostSetupApi
    @NonNull
    public nkm<PostSetupAuthData> authenticate(@NonNull final HandshakeData handshakeData) {
        return doWrite(okm.a().b(new yug() { // from class: com.google.android.gms.smartdevice.postsetup.zzy
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.oplus.aiunit.vision.yug
            public final void accept(Object obj, Object obj2) throws RemoteException {
                ((com.google.android.gms.internal.smartdevice.zzj) ((com.google.android.gms.internal.smartdevice.zzn) obj).getService()).zzd(new zzac(this.zza, (nlm) obj2), handshakeData);
            }
        }).d(com.google.android.gms.smartdevice.zza.zza).e(20735).a());
    }

    @Override // com.google.android.gms.smartdevice.postsetup.SourcePostSetupApi
    @NonNull
    public nkm<ConnectionHint> getConnectionHint() {
        return doWrite(okm.a().b(new yug() { // from class: com.google.android.gms.smartdevice.postsetup.zzx
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.oplus.aiunit.vision.yug
            public final void accept(Object obj, Object obj2) throws RemoteException {
                ((com.google.android.gms.internal.smartdevice.zzj) ((com.google.android.gms.internal.smartdevice.zzn) obj).getService()).zze(new zzaa(this.zza, (nlm) obj2));
            }
        }).d(com.google.android.gms.smartdevice.zza.zza).e(20733).a());
    }

    @Override // com.google.android.gms.smartdevice.postsetup.SourcePostSetupApi
    @NonNull
    public nkm<HandshakeData> handshakeInit(@NonNull final HandshakeData handshakeData) {
        return doWrite(okm.a().b(new yug() { // from class: com.google.android.gms.smartdevice.postsetup.zzw
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.oplus.aiunit.vision.yug
            public final void accept(Object obj, Object obj2) throws RemoteException {
                ((com.google.android.gms.internal.smartdevice.zzj) ((com.google.android.gms.internal.smartdevice.zzn) obj).getService()).zzf(new zzab(this.zza, (nlm) obj2), handshakeData);
            }
        }).d(com.google.android.gms.smartdevice.zza.zza).e(20734).a());
    }
}
