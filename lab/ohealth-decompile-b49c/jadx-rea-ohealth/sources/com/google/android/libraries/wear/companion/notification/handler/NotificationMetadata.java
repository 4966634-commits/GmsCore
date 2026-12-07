package com.google.android.libraries.wear.companion.notification.handler;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;

@PublicApi
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/google/android/libraries/wear/companion/notification/handler/NotificationMetadata;", "", "isAllowedByBridgeMode", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.notification.handler_handler"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class NotificationMetadata {

    /* renamed from: zza, reason: from toString */
    private final boolean isAllowedByBridgeMode;

    public NotificationMetadata(boolean z) {
        this.isAllowedByBridgeMode = z;
    }

    public static /* synthetic */ NotificationMetadata copy$default(NotificationMetadata notificationMetadata, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = notificationMetadata.isAllowedByBridgeMode;
        }
        return notificationMetadata.copy(z);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsAllowedByBridgeMode() {
        return this.isAllowedByBridgeMode;
    }

    public final NotificationMetadata copy(boolean isAllowedByBridgeMode) {
        return new NotificationMetadata(isAllowedByBridgeMode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof NotificationMetadata) && this.isAllowedByBridgeMode == ((NotificationMetadata) other).isAllowedByBridgeMode;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isAllowedByBridgeMode);
    }

    public final boolean isAllowedByBridgeMode() {
        return this.isAllowedByBridgeMode;
    }

    public String toString() {
        boolean z = this.isAllowedByBridgeMode;
        StringBuilder sb = new StringBuilder(String.valueOf(z).length() + 44);
        sb.append("NotificationMetadata(isAllowedByBridgeMode=");
        sb.append(z);
        sb.append(")");
        return sb.toString();
    }
}
