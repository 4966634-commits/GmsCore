package com.google.android.gms.smartdevice.quickstart;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.d;
import com.oplus.aiunit.vision.bg0;
import com.oplus.aiunit.vision.mmm;
import com.oplus.aiunit.vision.nkm;

/* loaded from: classes3.dex */
public class FakeTargetQuickStartClient implements d {
    private QuickStartConnectionResult zza;
    private AccountTransferResult zzb;

    @Override // com.google.android.gms.common.api.d
    @NonNull
    public bg0<a.d.c> getApiKey() {
        return bg0.a(new a("Api", new zzc(this), new a.g()), null, null);
    }

    @NonNull
    public nkm<Void> informWifiConnectionResult(@NonNull WifiConnectionResult wifiConnectionResult) {
        return mmm.f(null);
    }

    @NonNull
    public nkm<Void> registerCallbacks(@NonNull ITargetQuickStartClientCallbacks iTargetQuickStartClientCallbacks) {
        return mmm.f(null);
    }

    @NonNull
    public nkm<AccountTransferResult> requestAccountTransfer(@NonNull AccountTransferOptions accountTransferOptions) {
        return mmm.f(this.zzb);
    }

    @NonNull
    public nkm<WifiTransferResult> requestWifiTransfer(@NonNull WifiTransferOptions wifiTransferOptions) {
        return mmm.f(null);
    }

    public void setRequestAccountTransferResult(@NonNull AccountTransferResult accountTransferResult) {
        this.zzb = accountTransferResult;
    }

    public void setStartResult(@NonNull QuickStartConnectionResult quickStartConnectionResult) {
        this.zza = quickStartConnectionResult;
    }

    @NonNull
    public nkm<QuickStartConnectionResult> start(@NonNull TargetQuickStartOptions targetQuickStartOptions) {
        return mmm.f(this.zza);
    }

    @NonNull
    public nkm<Void> stop() {
        return mmm.f(null);
    }
}
