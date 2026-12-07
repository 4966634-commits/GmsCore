package com.google.android.libraries.wear.companion.remoteevent;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J5\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\f¨\u0006\u001b"}, d2 = {"Lcom/google/android/libraries/wear/companion/remoteevent/RemoteEventResponse;", "", "eventId", "", "isSuccess", "", "failureCode", "Lcom/google/android/libraries/wear/companion/remoteevent/RemoteEventResponseFailureCode;", "failureMessage", "<init>", "(Ljava/lang/String;ZLcom/google/android/libraries/wear/companion/remoteevent/RemoteEventResponseFailureCode;Ljava/lang/String;)V", "getEventId", "()Ljava/lang/String;", "()Z", "getFailureCode", "()Lcom/google/android/libraries/wear/companion/remoteevent/RemoteEventResponseFailureCode;", "getFailureMessage", "component1", "component2", "component3", "component4", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "java.com.google.android.libraries.wear.companion.remoteevent_remoteevent"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class RemoteEventResponse {

    /* renamed from: zza, reason: from toString */
    private final String eventId;

    /* renamed from: zzb, reason: from toString */
    private final boolean isSuccess;

    /* renamed from: zzc, reason: from toString */
    private final RemoteEventResponseFailureCode failureCode;

    /* renamed from: zzd, reason: from toString */
    private final String failureMessage;

    public RemoteEventResponse(String eventId, boolean z, RemoteEventResponseFailureCode remoteEventResponseFailureCode, String str) {
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        this.eventId = eventId;
        this.isSuccess = z;
        this.failureCode = remoteEventResponseFailureCode;
        this.failureMessage = str;
    }

    public static /* synthetic */ RemoteEventResponse copy$default(RemoteEventResponse remoteEventResponse, String str, boolean z, RemoteEventResponseFailureCode remoteEventResponseFailureCode, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = remoteEventResponse.eventId;
        }
        if ((i & 2) != 0) {
            z = remoteEventResponse.isSuccess;
        }
        if ((i & 4) != 0) {
            remoteEventResponseFailureCode = remoteEventResponse.failureCode;
        }
        if ((i & 8) != 0) {
            str2 = remoteEventResponse.failureMessage;
        }
        return remoteEventResponse.copy(str, z, remoteEventResponseFailureCode, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getEventId() {
        return this.eventId;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsSuccess() {
        return this.isSuccess;
    }

    /* renamed from: component3, reason: from getter */
    public final RemoteEventResponseFailureCode getFailureCode() {
        return this.failureCode;
    }

    /* renamed from: component4, reason: from getter */
    public final String getFailureMessage() {
        return this.failureMessage;
    }

    public final RemoteEventResponse copy(String eventId, boolean isSuccess, RemoteEventResponseFailureCode failureCode, String failureMessage) {
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        return new RemoteEventResponse(eventId, isSuccess, failureCode, failureMessage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemoteEventResponse)) {
            return false;
        }
        RemoteEventResponse remoteEventResponse = (RemoteEventResponse) other;
        return Intrinsics.areEqual(this.eventId, remoteEventResponse.eventId) && this.isSuccess == remoteEventResponse.isSuccess && this.failureCode == remoteEventResponse.failureCode && Intrinsics.areEqual(this.failureMessage, remoteEventResponse.failureMessage);
    }

    public final String getEventId() {
        return this.eventId;
    }

    public final RemoteEventResponseFailureCode getFailureCode() {
        return this.failureCode;
    }

    public final String getFailureMessage() {
        return this.failureMessage;
    }

    public int hashCode() {
        int iHashCode = (this.eventId.hashCode() * 31) + Boolean.hashCode(this.isSuccess);
        RemoteEventResponseFailureCode remoteEventResponseFailureCode = this.failureCode;
        int iHashCode2 = ((iHashCode * 31) + (remoteEventResponseFailureCode == null ? 0 : remoteEventResponseFailureCode.hashCode())) * 31;
        String str = this.failureMessage;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final boolean isSuccess() {
        return this.isSuccess;
    }

    public String toString() {
        String str = this.eventId;
        int length = String.valueOf(str).length();
        boolean z = this.isSuccess;
        int length2 = String.valueOf(z).length();
        RemoteEventResponseFailureCode remoteEventResponseFailureCode = this.failureCode;
        int length3 = String.valueOf(remoteEventResponseFailureCode).length();
        String str2 = this.failureMessage;
        StringBuilder sb = new StringBuilder(length + 40 + length2 + 14 + length3 + 17 + String.valueOf(str2).length() + 1);
        sb.append("RemoteEventResponse(eventId=");
        sb.append(str);
        sb.append(", isSuccess=");
        sb.append(z);
        sb.append(", failureCode=");
        sb.append(remoteEventResponseFailureCode);
        sb.append(", failureMessage=");
        sb.append(str2);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ RemoteEventResponse(String str, boolean z, RemoteEventResponseFailureCode remoteEventResponseFailureCode, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z, (i & 4) != 0 ? null : remoteEventResponseFailureCode, (i & 8) != 0 ? null : str2);
    }
}
