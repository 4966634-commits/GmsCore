package com.google.android.gms.internal.wear_companion;

import androidx.autofill.HintConstants;
import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzgs {
    private final DataMap zza = new DataMap();

    private zzgs() {
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final zzgt zza() {
        return new zzgt(this.zza);
    }

    public final zzgs zzb(String str) {
        this.zza.putString("command", "start_call");
        return this;
    }

    public final zzgs zzc(long j) {
        this.zza.putLong("call_time_ms", j);
        return this;
    }

    public final zzgs zzd(boolean z) {
        this.zza.putBoolean("silenceRingerEnabled", true);
        return this;
    }

    public final zzgs zze(String str) {
        this.zza.putString(HintConstants.AUTOFILL_HINT_PHONE_NUMBER, str);
        return this;
    }

    public final zzgs zzf(String str) {
        this.zza.putString("displayOnlyPhoneNumber", str);
        return this;
    }

    public final zzgs zzg(boolean z) {
        this.zza.putBoolean("companion_can_answer_calls", true);
        return this;
    }

    public /* synthetic */ zzgs(byte[] bArr) {
    }
}
