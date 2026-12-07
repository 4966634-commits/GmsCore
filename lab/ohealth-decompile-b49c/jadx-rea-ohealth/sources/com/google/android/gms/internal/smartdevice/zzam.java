package com.google.android.gms.internal.smartdevice;

import android.content.Context;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.b;
import com.google.android.gms.smartdevice.d2d.DirectTransferListener;
import com.google.android.gms.smartdevice.directtransfer.DirectTransferOptions;
import com.google.android.gms.smartdevice.directtransfer.TargetDirectTransferClient;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.lfd;
import com.oplus.aiunit.vision.mmm;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.nlm;
import com.oplus.aiunit.vision.okm;
import com.oplus.aiunit.vision.qgd;
import com.oplus.aiunit.vision.tfd;
import com.oplus.aiunit.vision.twa;
import com.oplus.aiunit.vision.yug;

/* loaded from: classes3.dex */
public final class zzam extends b implements TargetDirectTransferClient {
    public static final a zza;
    private static final zzm zzb = zzm.zzb();
    private static final a.g zzc;
    private static final a.AbstractC0197a zzd;

    static {
        a.g gVar = new a.g();
        zzc = gVar;
        zzaj zzajVar = new zzaj();
        zzd = zzajVar;
        zza = new a("SmartDevice.directtransfer.TARGET_DIRECT_TRANSFER_API", zzajVar, gVar);
    }

    public zzam(Context context) {
        super(context, (a<a.d.c>) zza, a.d.J, b.a.c);
    }

    private final void zze(String str) {
        zzb.zze(this, "target_direct_transfer");
    }

    @Override // com.google.android.gms.smartdevice.directtransfer.TargetDirectTransferClient
    public final nkm<Void> abortDirectTransfer() {
        zze("target_direct_transfer");
        return doWrite(okm.a().b(new yug() { // from class: com.google.android.gms.internal.smartdevice.zzae
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.oplus.aiunit.vision.yug
            public final void accept(Object obj, Object obj2) throws RemoteException {
                zzau zzauVar = (zzau) obj;
                a aVar = zzam.zza;
                ((zzt) zzauVar.getService()).zzd(new zzas(zzauVar, new zzp((nlm) obj2)));
            }
        }).d(com.google.android.gms.smartdevice.zza.zzf).e(20726).a());
    }

    @Override // com.google.android.gms.smartdevice.directtransfer.TargetDirectTransferClient
    public final nkm<Void> startDirectTransfer(final DirectTransferOptions directTransferOptions, final ParcelFileDescriptor[] parcelFileDescriptorArr, final DirectTransferListener directTransferListener) {
        return doWrite(okm.a().b(new yug() { // from class: com.google.android.gms.internal.smartdevice.zzaf
            @Override // com.oplus.aiunit.vision.yug
            public final void accept(Object obj, Object obj2) throws RemoteException {
                this.zza.zzb(directTransferOptions, parcelFileDescriptorArr, directTransferListener, (zzau) obj, (nlm) obj2);
            }
        }).d(com.google.android.gms.smartdevice.zza.zzf).e(20725).a()).f(new qgd() { // from class: com.google.android.gms.internal.smartdevice.zzag
            @Override // com.oplus.aiunit.vision.qgd
            public final void onSuccess(Object obj) {
                this.zza.zzc((Void) obj);
            }
        }).d(new tfd() { // from class: com.google.android.gms.internal.smartdevice.zzah
            @Override // com.oplus.aiunit.vision.tfd
            public final void onFailure(Exception exc) {
                this.zza.zzd(exc);
            }
        });
    }

    public final /* synthetic */ void zza(String str, nkm nkmVar) {
        zzm zzmVar = zzb;
        twa twaVarZza = zzmVar.zza(this, "target_direct_transfer");
        if (twaVarZza == null) {
            return;
        }
        zzmVar.zzc(this, new zzak(this, twaVarZza), new zzal(this, (twa.a) ise.m(twaVarZza.b(), "Key must not be null")));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void zzb(DirectTransferOptions directTransferOptions, ParcelFileDescriptor[] parcelFileDescriptorArr, DirectTransferListener directTransferListener, zzau zzauVar, nlm nlmVar) throws RemoteException {
        zzp zzpVar = new zzp(nlmVar);
        ((zzt) zzauVar.getService()).zze(new zzar(zzauVar, zzpVar), directTransferOptions, parcelFileDescriptorArr, new zzf(Looper.getMainLooper(), new zzg(directTransferListener, this, zzb, "target_direct_transfer")));
    }

    public final /* synthetic */ void zzc(Void r3) {
        zzm zzmVar = zzb;
        final String str = "target_direct_transfer";
        (zzmVar.zzf("target_direct_transfer") ? zzmVar.zze(this, "target_direct_transfer") : mmm.f(null)).b(new lfd(str) { // from class: com.google.android.gms.internal.smartdevice.zzai
            public final /* synthetic */ String zzb = "target_direct_transfer";

            @Override // com.oplus.aiunit.vision.lfd
            public final void onComplete(nkm nkmVar) {
                this.zza.zza(this.zzb, nkmVar);
            }
        });
    }

    public final /* synthetic */ void zzd(Exception exc) {
        if ((exc instanceof ApiException) && ((ApiException) exc).getStatusCode() == 10561) {
            return;
        }
        zze("target_direct_transfer");
    }
}
