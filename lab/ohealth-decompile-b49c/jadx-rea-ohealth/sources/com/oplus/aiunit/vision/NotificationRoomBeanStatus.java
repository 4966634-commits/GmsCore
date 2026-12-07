package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/qzc;", "", "", "packageName", "", "isOpen", "<init>", "(Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "Z", "()Z", "device_notification2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.qzc, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class NotificationRoomBeanStatus {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String packageName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean isOpen;

    public NotificationRoomBeanStatus(@NotNull String packageName, boolean z) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        this.packageName = packageName;
        this.isOpen = z;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getIsOpen() {
        return this.isOpen;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NotificationRoomBeanStatus)) {
            return false;
        }
        NotificationRoomBeanStatus notificationRoomBeanStatus = (NotificationRoomBeanStatus) other;
        return Intrinsics.areEqual(this.packageName, notificationRoomBeanStatus.packageName) && this.isOpen == notificationRoomBeanStatus.isOpen;
    }

    public int hashCode() {
        return (this.packageName.hashCode() * 31) + Boolean.hashCode(this.isOpen);
    }

    @NotNull
    public String toString() {
        return "NotificationRoomBeanStatus(packageName=" + this.packageName + ", isOpen=" + this.isOpen + ")";
    }
}
