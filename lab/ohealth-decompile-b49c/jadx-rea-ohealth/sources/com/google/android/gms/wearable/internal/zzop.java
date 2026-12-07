package com.google.android.gms.wearable.internal;

import android.app.Activity;
import android.content.Context;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.b;
import com.google.android.gms.wearable.PutDataRequest;
import com.google.android.gms.wearable.WearBackupClient;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.nlm;
import com.oplus.aiunit.vision.okm;
import com.oplus.aiunit.vision.prg;
import com.oplus.aiunit.vision.twa;
import com.oplus.aiunit.vision.uwa;
import com.oplus.aiunit.vision.yug;

/* loaded from: classes3.dex */
public final class zzop extends WearBackupClient {
    public static final Feature zza = new Feature("wear_backup_restore", 4);
    public static final Feature zzb = new Feature("wear_backup_restore", 6);
    public static final Feature zzc = new Feature("wear_backup_restore", 7);
    public static final Feature zzd = new Feature("wear_backup_restore", 8);

    public zzop(@NonNull Activity activity, @NonNull b.a aVar) {
        super(activity, aVar);
    }

    @Override // com.google.android.gms.wearable.WearBackupClient
    public final nkm<zzih> getCachedBackups(final String str, final String str2) {
        return doRead(okm.a().b(new yug() { // from class: com.google.android.gms.wearable.internal.zzom
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzki) ((zzpx) obj).getService()).zzar(new zzod(this.zza, (nlm) obj2), new zzhz(str, str2));
            }
        }).e(24055).d(zzd).a());
    }

    @Override // com.google.android.gms.wearable.WearBackupClient
    public final nkm<Boolean> hasAvailableBackups(final String str, final String str2) {
        return doRead(okm.a().b(new yug() { // from class: com.google.android.gms.wearable.internal.zzol
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzki) ((zzpx) obj).getService()).zzaq(new zzoc(this.zza, (nlm) obj2), new zzhz(str, str2));
            }
        }).e(24054).d(zzd).a());
    }

    @Override // com.google.android.gms.wearable.WearBackupClient
    public final nkm<Boolean> isBackupEnabled(final String str) {
        return doRead(okm.a().b(new yug() { // from class: com.google.android.gms.wearable.internal.zzof
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzki) ((zzpx) obj).getService()).zzam(new zznz(this.zza, (nlm) obj2), str);
            }
        }).d(zzb).a());
    }

    @Override // com.google.android.gms.wearable.WearBackupClient
    public final nkm<Boolean> isCompanionBackupSettingsSupported(final String str) {
        return doRead(okm.a().b(new yug() { // from class: com.google.android.gms.wearable.internal.zzoo
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzki) ((zzpx) obj).getService()).zzal(new zzny(this.zza, (nlm) obj2), str);
            }
        }).d(zza).a());
    }

    @Override // com.google.android.gms.wearable.WearBackupClient
    public final nkm<Boolean> isRestoreOngoing(final String str) {
        return doRead(okm.a().b(new yug() { // from class: com.google.android.gms.wearable.internal.zzok
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzki) ((zzpx) obj).getService()).zzap(new zzob(this.zza, (nlm) obj2), str);
            }
        }).d(zzc).a());
    }

    @Override // com.google.android.gms.wearable.WearBackupClient
    public final nkm<Boolean> isRestoreSupported() {
        return doRead(okm.a().b(new yug() { // from class: com.google.android.gms.wearable.internal.zzog
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzki) ((zzpx) obj).getService()).zzan(new zzoa(this.zza, (nlm) obj2));
            }
        }).d(zza).a());
    }

    @Override // com.google.android.gms.wearable.WearBackupClient
    public final nkm<Void> registerRestoreCompletedListener(String str, final WearBackupClient.RestoreCompletedListener restoreCompletedListener) {
        final IntentFilter[] intentFilterArr = {zznx.zzb("com.google.android.gms.wearable.RESTORE_STATE_CHANGED", new Uri.Builder().scheme(PutDataRequest.WEAR_URI_SCHEME).authority(str).path("restore-state").build(), 0)};
        final twa twaVarA = uwa.a(restoreCompletedListener, getLooper(), "RestoreCompletedListener");
        return doRegisterEventListener(prg.a().g(twaVarA).b(new yug() { // from class: com.google.android.gms.wearable.internal.zzoi
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                Feature feature = zzop.zza;
                ((zzpx) obj).zzC(new zznr((nlm) obj2), restoreCompletedListener, twaVarA, intentFilterArr);
            }
        }).f(new yug() { // from class: com.google.android.gms.wearable.internal.zzoj
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                Feature feature = zzop.zza;
                ((zzpx) obj).zzM(new zznq((nlm) obj2), restoreCompletedListener);
            }
        }).a());
    }

    @Override // com.google.android.gms.wearable.WearBackupClient
    public final nkm<Void> startRestoreSession(final String str) {
        final yug yugVar = new yug() { // from class: com.google.android.gms.wearable.internal.zzoh
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                Feature feature = zzop.zza;
                ((zzki) ((zzpx) obj).getService()).zzao((zzkd) obj2, new zznl(str));
            }
        };
        return doRead(okm.a().b(new yug() { // from class: com.google.android.gms.wearable.internal.zzon
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                Feature feature = zzop.zza;
                zzoe zzoeVar = new zzoe((nlm) obj2);
                yugVar.accept((zzpx) obj, zzoeVar);
            }
        }).d(zza).a());
    }

    @Override // com.google.android.gms.wearable.WearBackupClient
    public final nkm<Boolean> unregisterRestoreCompletedListener(WearBackupClient.RestoreCompletedListener restoreCompletedListener) {
        return doUnregisterEventListener((twa.a) ise.m(uwa.a(restoreCompletedListener, getLooper(), "RestoreCompletedListener").b(), "Key must not be null"), 0);
    }

    public zzop(@NonNull Context context, @NonNull b.a aVar) {
        super(context, aVar);
    }
}
