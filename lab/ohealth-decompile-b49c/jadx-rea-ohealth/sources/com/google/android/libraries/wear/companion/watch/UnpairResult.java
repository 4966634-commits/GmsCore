package com.google.android.libraries.wear.companion.watch;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.heytap.health.dataShare.StravaActivity;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;

@PublicApi
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B)\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/google/android/libraries/wear/companion/watch/UnpairResult;", "", "wasWatchFactoryReset", "", "wasBluetoothBondRemoved", StravaActivity.ERROR, "Lcom/google/android/libraries/wear/companion/watch/UnpairError;", "<init>", "(ZZLcom/google/android/libraries/wear/companion/watch/UnpairError;)V", "getWasWatchFactoryReset", "()Z", "setWasWatchFactoryReset", "(Z)V", "getWasBluetoothBondRemoved", "setWasBluetoothBondRemoved", "getError", "()Lcom/google/android/libraries/wear/companion/watch/UnpairError;", "setError", "(Lcom/google/android/libraries/wear/companion/watch/UnpairError;)V", "component1", "component2", "component3", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.watch_watch"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class UnpairResult {

    /* renamed from: zza, reason: from toString */
    private boolean wasWatchFactoryReset;

    /* renamed from: zzb, reason: from toString */
    private boolean wasBluetoothBondRemoved;

    /* renamed from: zzc, reason: from toString */
    private UnpairError error;

    @JvmOverloads
    public UnpairResult() {
        this(false, false, null, 7, null);
    }

    public static /* synthetic */ UnpairResult copy$default(UnpairResult unpairResult, boolean z, boolean z2, UnpairError unpairError, int i, Object obj) {
        if ((i & 1) != 0) {
            z = unpairResult.wasWatchFactoryReset;
        }
        if ((i & 2) != 0) {
            z2 = unpairResult.wasBluetoothBondRemoved;
        }
        if ((i & 4) != 0) {
            unpairError = unpairResult.error;
        }
        return unpairResult.copy(z, z2, unpairError);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getWasWatchFactoryReset() {
        return this.wasWatchFactoryReset;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getWasBluetoothBondRemoved() {
        return this.wasBluetoothBondRemoved;
    }

    /* renamed from: component3, reason: from getter */
    public final UnpairError getError() {
        return this.error;
    }

    public final UnpairResult copy(boolean wasWatchFactoryReset, boolean wasBluetoothBondRemoved, UnpairError error) {
        return new UnpairResult(wasWatchFactoryReset, wasBluetoothBondRemoved, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UnpairResult)) {
            return false;
        }
        UnpairResult unpairResult = (UnpairResult) other;
        return this.wasWatchFactoryReset == unpairResult.wasWatchFactoryReset && this.wasBluetoothBondRemoved == unpairResult.wasBluetoothBondRemoved && this.error == unpairResult.error;
    }

    public final UnpairError getError() {
        return this.error;
    }

    public final boolean getWasBluetoothBondRemoved() {
        return this.wasBluetoothBondRemoved;
    }

    public final boolean getWasWatchFactoryReset() {
        return this.wasWatchFactoryReset;
    }

    public int hashCode() {
        int iHashCode = (Boolean.hashCode(this.wasWatchFactoryReset) * 31) + Boolean.hashCode(this.wasBluetoothBondRemoved);
        UnpairError unpairError = this.error;
        return (iHashCode * 31) + (unpairError == null ? 0 : unpairError.hashCode());
    }

    public final void setError(UnpairError unpairError) {
        this.error = unpairError;
    }

    public final void setWasBluetoothBondRemoved(boolean z) {
        this.wasBluetoothBondRemoved = z;
    }

    public final void setWasWatchFactoryReset(boolean z) {
        this.wasWatchFactoryReset = z;
    }

    public String toString() {
        boolean z = this.wasWatchFactoryReset;
        boolean z2 = this.wasBluetoothBondRemoved;
        UnpairError unpairError = this.error;
        int length = String.valueOf(z).length();
        StringBuilder sb = new StringBuilder(length + 60 + String.valueOf(z2).length() + 8 + String.valueOf(unpairError).length() + 1);
        sb.append("UnpairResult(wasWatchFactoryReset=");
        sb.append(z);
        sb.append(", wasBluetoothBondRemoved=");
        sb.append(z2);
        sb.append(", error=");
        sb.append(unpairError);
        sb.append(")");
        return sb.toString();
    }

    @JvmOverloads
    public UnpairResult(boolean z) {
        this(z, false, null, 6, null);
    }

    @JvmOverloads
    public UnpairResult(boolean z, boolean z2) {
        this(z, z2, null, 4, null);
    }

    @JvmOverloads
    public UnpairResult(boolean z, boolean z2, UnpairError unpairError) {
        this.wasWatchFactoryReset = z;
        this.wasBluetoothBondRemoved = z2;
        this.error = unpairError;
    }

    public /* synthetic */ UnpairResult(boolean z, boolean z2, UnpairError unpairError, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(1 == ((z ? 1 : 0) & ((i & 1) ^ 1)), z2 & ((i & 2) == 0), (i & 4) != 0 ? null : unpairError);
    }
}
