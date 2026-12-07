package com.google.android.libraries.wear.companion.watch;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;

@PublicApi
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/google/android/libraries/wear/companion/watch/RePairResult;", "", "deviceWasBondedSuccessfully", "", "<init>", "(Z)V", "getDeviceWasBondedSuccessfully", "()Z", "component1", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.watch_watch"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class RePairResult {

    /* renamed from: zza, reason: from toString */
    private final boolean deviceWasBondedSuccessfully;

    public RePairResult(boolean z) {
        this.deviceWasBondedSuccessfully = z;
    }

    public static /* synthetic */ RePairResult copy$default(RePairResult rePairResult, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = rePairResult.deviceWasBondedSuccessfully;
        }
        return rePairResult.copy(z);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getDeviceWasBondedSuccessfully() {
        return this.deviceWasBondedSuccessfully;
    }

    public final RePairResult copy(boolean deviceWasBondedSuccessfully) {
        return new RePairResult(deviceWasBondedSuccessfully);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RePairResult) && this.deviceWasBondedSuccessfully == ((RePairResult) other).deviceWasBondedSuccessfully;
    }

    public final boolean getDeviceWasBondedSuccessfully() {
        return this.deviceWasBondedSuccessfully;
    }

    public int hashCode() {
        return Boolean.hashCode(this.deviceWasBondedSuccessfully);
    }

    public String toString() {
        boolean z = this.deviceWasBondedSuccessfully;
        StringBuilder sb = new StringBuilder(String.valueOf(z).length() + 42);
        sb.append("RePairResult(deviceWasBondedSuccessfully=");
        sb.append(z);
        sb.append(")");
        return sb.toString();
    }
}
