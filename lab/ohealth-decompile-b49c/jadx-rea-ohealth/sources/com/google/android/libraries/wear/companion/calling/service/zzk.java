package com.google.android.libraries.wear.companion.calling.service;

import android.os.Bundle;
import android.telecom.Call;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zzk {
    private final Call zza;
    private final int zzb;
    private final Call.Details zzc;

    public zzk(Call telecomCall) {
        Intrinsics.checkNotNullParameter(telecomCall, "telecomCall");
        this.zza = telecomCall;
        this.zzb = telecomCall.getState();
        this.zzc = telecomCall.getDetails();
    }

    public final int zza() {
        return this.zzb;
    }

    public final Call.Details zzb() {
        return this.zzc;
    }

    public final void zzc(Call.Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.zza.registerCallback(callback);
    }

    public final void zzd(Call.Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.zza.unregisterCallback(callback);
    }

    public final void zze() {
        this.zza.disconnect();
    }

    public final void zzf() {
        this.zza.hold();
    }

    public final void zzg() {
        this.zza.unhold();
    }

    public final void zzh(char c) {
        this.zza.playDtmfTone(c);
    }

    public final void zzi() {
        this.zza.stopDtmfTone();
    }

    public final void zzj(int i) {
        this.zza.answer(i);
    }

    public final void zzk(boolean z, String str) {
        this.zza.reject(z, str);
    }

    public final void zzl(Bundle extras) {
        Intrinsics.checkNotNullParameter(extras, "extras");
        this.zza.putExtras(extras);
    }

    public final Bundle zzm() {
        Call.Details details = this.zza.getDetails();
        if (details != null) {
            return details.getExtras();
        }
        return null;
    }
}
