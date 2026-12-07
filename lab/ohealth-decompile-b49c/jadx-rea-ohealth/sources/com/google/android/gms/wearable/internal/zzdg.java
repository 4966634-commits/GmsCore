package com.google.android.gms.wearable.internal;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.common.api.b;
import com.google.android.gms.wearable.ClearcutLoggingClient;
import com.google.android.gms.wearable.Wearable;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.nlm;
import com.oplus.aiunit.vision.okm;
import com.oplus.aiunit.vision.yug;

/* loaded from: classes3.dex */
public final class zzdg extends b implements ClearcutLoggingClient {
    public zzdg(Context context) {
        super(context, Wearable.API, Wearable.WearableOptions.zza, b.a.c);
    }

    @Override // com.google.android.gms.wearable.ClearcutLoggingClient
    public final nkm<Void> flushAll() {
        return doRead(okm.a().b(new yug() { // from class: com.google.android.gms.wearable.internal.zzde
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzki) ((zzpx) obj).getService()).zzaB(new zzda(this.zza, (nlm) obj2));
            }
        }).d(com.google.android.gms.wearable.zzq.zzq).e(24050).a());
    }

    @Override // com.google.android.gms.wearable.ClearcutLoggingClient
    public final nkm<Void> incrementCounter(String str, long j) {
        return doRead(okm.a().b(new zzdb(this, new zzkn(str, j, null, 0L, false))).d(com.google.android.gms.wearable.zzq.zzq).e(24047).a());
    }

    @Override // com.google.android.gms.wearable.ClearcutLoggingClient
    public final nkm<Void> incrementHistogram(String str, long j, long j2) {
        return doRead(okm.a().b(new zzdc(this, new zzkn(str, j2, null, j, true))).d(com.google.android.gms.wearable.zzq.zzq).e(24048).a());
    }

    @Override // com.google.android.gms.wearable.ClearcutLoggingClient
    public final nkm<Void> logEvent(byte[] bArr) {
        final zzkp zzkpVar = new zzkp(bArr);
        return doRead(okm.a().b(new yug() { // from class: com.google.android.gms.wearable.internal.zzdf
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzki) ((zzpx) obj).getService()).zzaz(new zzcw(this.zza, (nlm) obj2), zzkpVar);
            }
        }).d(com.google.android.gms.wearable.zzq.zzq).e(24046).a());
    }

    @Override // com.google.android.gms.wearable.ClearcutLoggingClient
    public final nkm<Void> recordTimer(String str, long j) {
        return doRead(okm.a().b(new zzdd(this, new zzkr(str, j, null))).d(com.google.android.gms.wearable.zzq.zzq).e(24049).a());
    }

    @Override // com.google.android.gms.wearable.ClearcutLoggingClient
    public final nkm<Void> incrementCounter(String str, byte[] bArr, long j) {
        return doRead(okm.a().b(new zzdb(this, new zzkn(str, j, bArr, 0L, false))).d(com.google.android.gms.wearable.zzq.zzq).e(24047).a());
    }

    @Override // com.google.android.gms.wearable.ClearcutLoggingClient
    public final nkm<Void> incrementHistogram(String str, long j, byte[] bArr, long j2) {
        return doRead(okm.a().b(new zzdc(this, new zzkn(str, j2, bArr, j, true))).d(com.google.android.gms.wearable.zzq.zzq).e(24048).a());
    }

    @Override // com.google.android.gms.wearable.ClearcutLoggingClient
    public final nkm<Void> recordTimer(String str, byte[] bArr, long j) {
        return doRead(okm.a().b(new zzdd(this, new zzkr(str, j, bArr))).d(com.google.android.gms.wearable.zzq.zzq).e(24049).a());
    }
}
