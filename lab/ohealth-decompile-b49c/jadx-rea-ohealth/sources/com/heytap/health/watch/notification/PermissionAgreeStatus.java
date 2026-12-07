package com.heytap.health.watch.notification;

import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/watch/notification/PermissionAgreeStatus;", "", "isIWatch", "", "isWuyi", "allAgree", "apAgree", "stubAgree", "<init>", "(ZZZZZ)V", "()Z", "getAllAgree", "getApAgree", "getStubAgree", "toString", "", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "device_notification2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class PermissionAgreeStatus {
    private final boolean allAgree;
    private final boolean apAgree;
    private final boolean isIWatch;
    private final boolean isWuyi;
    private final boolean stubAgree;

    public PermissionAgreeStatus(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.isIWatch = z;
        this.isWuyi = z2;
        this.allAgree = z3;
        this.apAgree = z4;
        this.stubAgree = z5;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(PermissionAgreeStatus.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.heytap.health.watch.notification.PermissionAgreeStatus");
        PermissionAgreeStatus permissionAgreeStatus = (PermissionAgreeStatus) other;
        return this.isIWatch == permissionAgreeStatus.isIWatch && this.isWuyi == permissionAgreeStatus.isWuyi && this.allAgree == permissionAgreeStatus.allAgree && this.apAgree == permissionAgreeStatus.apAgree && this.stubAgree == permissionAgreeStatus.stubAgree;
    }

    public final boolean getAllAgree() {
        return this.allAgree;
    }

    public final boolean getApAgree() {
        return this.apAgree;
    }

    public final boolean getStubAgree() {
        return this.stubAgree;
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.isWuyi) * 31) + Boolean.hashCode(this.isIWatch)) * 31) + Boolean.hashCode(this.allAgree)) * 31) + Boolean.hashCode(this.apAgree)) * 31) + Boolean.hashCode(this.stubAgree);
    }

    /* renamed from: isIWatch, reason: from getter */
    public final boolean getIsIWatch() {
        return this.isIWatch;
    }

    /* renamed from: isWuyi, reason: from getter */
    public final boolean getIsWuyi() {
        return this.isWuyi;
    }

    @NotNull
    public String toString() {
        return "isIWatch: " + this.isIWatch + ", isWuyi: " + this.isWuyi + ", allAgree: " + this.allAgree + ", apAgree: " + this.apAgree + ", stubAgree: " + this.stubAgree;
    }
}
