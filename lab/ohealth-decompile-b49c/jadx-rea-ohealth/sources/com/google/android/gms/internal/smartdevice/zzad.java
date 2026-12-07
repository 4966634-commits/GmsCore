package com.google.android.gms.internal.smartdevice;

import android.content.Context;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.b;
import com.google.android.gms.smartdevice.d2d.DirectTransferListener;
import com.google.android.gms.smartdevice.directtransfer.DirectTransferConfigurations;
import com.google.android.gms.smartdevice.directtransfer.SourceDirectTransferClient;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.lfd;
import com.oplus.aiunit.vision.mmm;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.nlm;
import com.oplus.aiunit.vision.okm;
import com.oplus.aiunit.vision.qgd;
import com.oplus.aiunit.vision.twa;
import com.oplus.aiunit.vision.yug;

/* loaded from: classes3.dex */
public final class zzad extends b implements SourceDirectTransferClient {
    public static final a zza;
    private static final zzm zzb = zzm.zzb();
    private static final a.g zzc;
    private static final a.AbstractC0197a zzd;

    static {
        a.g gVar = new a.g();
        zzc = gVar;
        zzy zzyVar = new zzy();
        zzd = zzyVar;
        zza = new a("SmartDevice.directtransfer.SOURCE_DIRECT_TRANSFER_API", zzyVar, gVar);
    }

    public zzad(Context context) {
        super(context, (a<a.d.c>) zza, a.d.J, b.a.c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zze(String str) {
        zzb.zze(this, "source_direct_transfer");
    }

    @Override // com.google.android.gms.smartdevice.directtransfer.SourceDirectTransferClient
    public final nkm<Void> abortDirectTransfer() {
        zze("source_direct_transfer");
        return doWrite(okm.a().b(new yug() { // from class: com.google.android.gms.internal.smartdevice.zzu
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.oplus.aiunit.vision.yug
            public final void accept(Object obj, Object obj2) throws RemoteException {
                zzaq zzaqVar = (zzaq) obj;
                a aVar = zzad.zza;
                ((zzs) zzaqVar.getService()).zzd(new zzao(zzaqVar, new zzac((nlm) obj2)));
            }
        }).d(com.google.android.gms.smartdevice.zza.zze).e(20723).a());
    }

    @Override // com.google.android.gms.smartdevice.directtransfer.SourceDirectTransferClient
    public final nkm<Void> startDirectTransfer(final DirectTransferConfigurations directTransferConfigurations, final ParcelFileDescriptor[] parcelFileDescriptorArr, final DirectTransferListener directTransferListener) {
        return doWrite(okm.a().b(new yug() { // from class: com.google.android.gms.internal.smartdevice.zzw
            @Override // com.oplus.aiunit.vision.yug
            public final void accept(Object obj, Object obj2) throws RemoteException {
                this.zza.zzc(directTransferConfigurations, parcelFileDescriptorArr, directTransferListener, (zzaq) obj, (nlm) obj2);
            }
        }).d(com.google.android.gms.smartdevice.zza.zze).e(20722).a()).f(new qgd() { // from class: com.google.android.gms.internal.smartdevice.zzx
            @Override // com.oplus.aiunit.vision.qgd
            public final void onSuccess(Object obj) {
                this.zza.zzd((Void) obj);
            }
        }).d(new zzz(this));
    }

    public final /* synthetic */ void zzb(String str, nkm nkmVar) {
        zzm zzmVar = zzb;
        twa twaVarZza = zzmVar.zza(this, "source_direct_transfer");
        if (twaVarZza == null) {
            return;
        }
        zzmVar.zzc(this, new zzaa(this, twaVarZza), new zzab(this, (twa.a) ise.m(twaVarZza.b(), "Key must not be null")));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void zzc(DirectTransferConfigurations directTransferConfigurations, ParcelFileDescriptor[] parcelFileDescriptorArr, DirectTransferListener directTransferListener, zzaq zzaqVar, nlm nlmVar) throws RemoteException {
        zzac zzacVar = new zzac(nlmVar);
        ((zzs) zzaqVar.getService()).zze(new zzan(zzaqVar, zzacVar), directTransferConfigurations, parcelFileDescriptorArr, new zzf(Looper.getMainLooper(), new zzg(directTransferListener, this, zzb, "source_direct_transfer")));
    }

    public final /* synthetic */ void zzd(Void r3) {
        zzm zzmVar = zzb;
        final String str = "source_direct_transfer";
        (zzmVar.zzf("source_direct_transfer") ? zzmVar.zze(this, "source_direct_transfer") : mmm.f(null)).b(new lfd(str) { // from class: com.google.android.gms.internal.smartdevice.zzv
            public final /* synthetic */ String zzb = "source_direct_transfer";

            @Override // com.oplus.aiunit.vision.lfd
            public final void onComplete(nkm nkmVar) {
                this.zza.zzb(this.zzb, nkmVar);
            }
        });
    }
}
