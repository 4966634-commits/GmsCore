package com.google.android.libraries.wear.companion.remoteevent;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/google/android/libraries/wear/companion/remoteevent/ChargingErrorRemoteEvent;", "Lcom/google/android/libraries/wear/companion/remoteevent/NotificationRemoteEvent;", "errorType", "Lcom/google/android/libraries/wear/companion/remoteevent/ChargingErrorType;", "<init>", "(Lcom/google/android/libraries/wear/companion/remoteevent/ChargingErrorType;)V", "getErrorType", "()Lcom/google/android/libraries/wear/companion/remoteevent/ChargingErrorType;", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "java.com.google.android.libraries.wear.companion.remoteevent_remoteevent"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ChargingErrorRemoteEvent implements NotificationRemoteEvent {
    public static final Parcelable.Creator<ChargingErrorRemoteEvent> CREATOR = new zzc();
    private final ChargingErrorType zza;

    public ChargingErrorRemoteEvent(ChargingErrorType errorType) {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        this.zza = errorType;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* renamed from: getErrorType, reason: from getter */
    public final ChargingErrorType getZza() {
        return this.zza;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.zza.name());
    }
}
