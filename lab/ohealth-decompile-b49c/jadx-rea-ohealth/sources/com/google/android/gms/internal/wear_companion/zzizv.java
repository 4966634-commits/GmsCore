package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.kpc;
import io.grpc.Status;
import java.net.URI;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzizv extends kpc {
    final /* synthetic */ zzizw zza;
    private final URI zzb;
    private volatile boolean zzc;

    public /* synthetic */ zzizv(zzizw zzizwVar, URI uri, byte[] bArr) {
        Objects.requireNonNull(zzizwVar);
        this.zza = zzizwVar;
        this.zzb = uri;
    }

    @Override // com.oplus.aiunit.vision.kpc
    public final String getServiceAuthority() {
        return this.zzb.getAuthority();
    }

    @Override // com.oplus.aiunit.vision.kpc
    public final void shutdown() {
        this.zzc = true;
    }

    @Override // com.oplus.aiunit.vision.kpc
    public final void start(final kpc.e eVar) {
        if (this.zzc) {
            eVar.b(Status.o.r("Resolver is shutdown"));
            return;
        }
        zzizw zzizwVar = this.zza;
        zzizwVar.zzb().execute(new Runnable() { // from class: com.google.android.gms.internal.wear_companion.zzizu
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zza(eVar);
            }
        });
    }

    public final /* synthetic */ void zza(kpc.e eVar) {
        this.zza.zza(this.zzb, eVar);
    }
}
