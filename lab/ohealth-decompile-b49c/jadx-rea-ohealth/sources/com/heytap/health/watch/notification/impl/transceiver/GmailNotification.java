package com.heytap.health.watch.notification.impl.transceiver;

import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection;
import com.heytap.health.watch.notification.HealthNotificationBean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcom/heytap/health/watch/notification/impl/transceiver/GmailNotification;", "", "key", "", DBDataCollection.COUNT, "", "hnb", "Lcom/heytap/health/watch/notification/HealthNotificationBean;", "<init>", "(Ljava/lang/String;ILcom/heytap/health/watch/notification/HealthNotificationBean;)V", "getKey", "()Ljava/lang/String;", "getCount", "()I", "setCount", "(I)V", "getHnb", "()Lcom/heytap/health/watch/notification/HealthNotificationBean;", "component1", "component2", "component3", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class GmailNotification {
    private int count;

    @NotNull
    private final HealthNotificationBean hnb;

    @NotNull
    private final String key;

    public GmailNotification(@NotNull String key, int i, @NotNull HealthNotificationBean hnb) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(hnb, "hnb");
        this.key = key;
        this.count = i;
        this.hnb = hnb;
    }

    public static /* synthetic */ GmailNotification copy$default(GmailNotification gmailNotification, String str, int i, HealthNotificationBean healthNotificationBean, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = gmailNotification.key;
        }
        if ((i2 & 2) != 0) {
            i = gmailNotification.count;
        }
        if ((i2 & 4) != 0) {
            healthNotificationBean = gmailNotification.hnb;
        }
        return gmailNotification.copy(str, i, healthNotificationBean);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* renamed from: component2, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final HealthNotificationBean getHnb() {
        return this.hnb;
    }

    @NotNull
    public final GmailNotification copy(@NotNull String key, int count, @NotNull HealthNotificationBean hnb) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(hnb, "hnb");
        return new GmailNotification(key, count, hnb);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GmailNotification)) {
            return false;
        }
        GmailNotification gmailNotification = (GmailNotification) other;
        return Intrinsics.areEqual(this.key, gmailNotification.key) && this.count == gmailNotification.count && Intrinsics.areEqual(this.hnb, gmailNotification.hnb);
    }

    public final int getCount() {
        return this.count;
    }

    @NotNull
    public final HealthNotificationBean getHnb() {
        return this.hnb;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }

    public int hashCode() {
        return (((this.key.hashCode() * 31) + Integer.hashCode(this.count)) * 31) + this.hnb.hashCode();
    }

    public final void setCount(int i) {
        this.count = i;
    }

    @NotNull
    public String toString() {
        return "GmailNotification(key=" + this.key + ", count=" + this.count + ", hnb=" + this.hnb + ")";
    }
}
