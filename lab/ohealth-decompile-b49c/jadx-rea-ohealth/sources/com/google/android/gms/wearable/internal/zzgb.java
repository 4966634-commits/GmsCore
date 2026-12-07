package com.google.android.gms.wearable.internal;

import android.app.Activity;
import android.content.Context;
import android.content.IntentFilter;
import android.os.RemoteException;
import com.google.android.gms.common.api.b;
import com.google.android.gms.wearable.ConsentClient;
import com.google.android.gms.wearable.ConsentInfo;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.nlm;
import com.oplus.aiunit.vision.okm;
import com.oplus.aiunit.vision.prg;
import com.oplus.aiunit.vision.twa;
import com.oplus.aiunit.vision.uwa;
import com.oplus.aiunit.vision.xn0;
import com.oplus.aiunit.vision.yug;

/* loaded from: classes3.dex */
public final class zzgb extends ConsentClient {
    public static final /* synthetic */ int zza = 0;

    public zzgb(Activity activity, b.a aVar) {
        super(activity, aVar);
    }

    @Override // com.google.android.gms.wearable.ConsentClient
    public final nkm<Void> addListener(final ConsentClient.OnConsentChangedListener onConsentChangedListener) {
        final IntentFilter[] intentFilterArr = {zznx.zza("com.google.android.gms.wearable.CONSENT_CHANGED")};
        final twa twaVarA = uwa.a(onConsentChangedListener, getLooper(), "ConsentListener");
        return doRegisterEventListener(prg.a().g(twaVarA).b(new yug() { // from class: com.google.android.gms.wearable.internal.zzfw
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzpx) obj).zzt(new zznr((nlm) obj2), onConsentChangedListener, twaVarA, intentFilterArr);
            }
        }).f(new yug() { // from class: com.google.android.gms.wearable.internal.zzfx
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzpx) obj).zzK(new zznq((nlm) obj2), onConsentChangedListener);
            }
        }).a());
    }

    @Override // com.google.android.gms.wearable.ConsentClient
    public final nkm<ConsentInfo> getConsentStatus() {
        return doRead(okm.a().b(new yug() { // from class: com.google.android.gms.wearable.internal.zzfz
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzki) ((zzpx) obj).getService()).zzad(new zzfm(this.zza, (nlm) obj2));
            }
        }).d(com.google.android.gms.wearable.zzq.zzf).a());
    }

    @Override // com.google.android.gms.wearable.ConsentClient
    public final nkm<ConsentInfo> getConsentStatusForWatch(final String str) {
        xn0.d(str, "nodeId required for getting consent for watch.");
        return doRead(okm.a().b(new yug() { // from class: com.google.android.gms.wearable.internal.zzfq
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzki) ((zzpx) obj).getService()).zzae(new zzfn(this.zza, (nlm) obj2), new zzge(str));
            }
        }).d(com.google.android.gms.wearable.zzq.zzC).a());
    }

    @Override // com.google.android.gms.wearable.ConsentClient
    public final nkm<Void> migrateToConsentsPerWatch(final String str) {
        return doRead(okm.a().b(new yug() { // from class: com.google.android.gms.wearable.internal.zzfy
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzki) ((zzpx) obj).getService()).zzaw(new zzfl(this.zza, (nlm) obj2), str);
            }
        }).d(com.google.android.gms.wearable.zzq.zzC).a());
    }

    @Override // com.google.android.gms.wearable.ConsentClient
    public final nkm<Void> recordAccount(final String str, final boolean z) {
        return doRead(okm.a().b(new yug() { // from class: com.google.android.gms.wearable.internal.zzfr
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzki) ((zzpx) obj).getService()).zzaf(new zzfo(this.zza, (nlm) obj2), new zzd(str, z));
            }
        }).d(com.google.android.gms.wearable.zzq.zzf).a());
    }

    @Override // com.google.android.gms.wearable.ConsentClient
    public final nkm<Void> recordAccountSupervised(final String str, final String str2, final boolean z) {
        return doRead(okm.a().b(new yug() { // from class: com.google.android.gms.wearable.internal.zzfs
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzki) ((zzpx) obj).getService()).zzag(new zzfp(this.zza, (nlm) obj2), new zzl(str, str2, z));
            }
        }).d(com.google.android.gms.wearable.zzq.zzi).a());
    }

    @Override // com.google.android.gms.wearable.ConsentClient
    public final nkm<Void> recordConsentUntetheredSupervisedAccountTransfer(final String str, final String str2, final boolean z) {
        return doRead(okm.a().b(new yug() { // from class: com.google.android.gms.wearable.internal.zzft
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzki) ((zzpx) obj).getService()).zzax(new zzfi(this.zza, (nlm) obj2), new zzmw(str, str2, z));
            }
        }).d(com.google.android.gms.wearable.zzq.zzi).a());
    }

    @Override // com.google.android.gms.wearable.ConsentClient
    public final nkm<Void> recordOptIn(final String str, final int i, final boolean z) {
        return doRead(okm.a().b(new yug() { // from class: com.google.android.gms.wearable.internal.zzfu
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzki) ((zzpx) obj).getService()).zzah(new zzfj(this.zza, (nlm) obj2), new zzms(str, i, z, null));
            }
        }).d(com.google.android.gms.wearable.zzq.zzg).a());
    }

    @Override // com.google.android.gms.wearable.ConsentClient
    public final nkm<Void> recordOptInForWatch(final int i, final boolean z, final String str) {
        return doRead(okm.a().b(new yug() { // from class: com.google.android.gms.wearable.internal.zzfv
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzki) ((zzpx) obj).getService()).zzah(new zzfk(this.zza, (nlm) obj2), new zzms("", i, z, str));
            }
        }).d(com.google.android.gms.wearable.zzq.zzC).a());
    }

    @Override // com.google.android.gms.wearable.ConsentClient
    public final nkm<Boolean> removeListener(ConsentClient.OnConsentChangedListener onConsentChangedListener) {
        xn0.c(onConsentChangedListener);
        return doUnregisterEventListener((twa.a) ise.l(uwa.a(onConsentChangedListener, getLooper(), "ConsentListener").b()), 0);
    }

    public zzgb(Context context, b.a aVar) {
        super(context, aVar);
    }
}
