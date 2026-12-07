package com.heytap.health.watch.notification.impl.sp;

import androidx.annotation.Keep;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001e\u0010\u0013\u001a\u00020\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/heytap/health/watch/notification/impl/sp/QuickReplySp;", "", "<init>", "()V", "itemsJson", "", "getItemsJson", "()Ljava/lang/String;", "setItemsJson", "(Ljava/lang/String;)V", "version", "", "getVersion", "()J", "setVersion", "(J)V", "lastSyncedVersion", "getLastSyncedVersion", "setLastSyncedVersion", "obfuscationMigrated", "", "getObfuscationMigrated", "()Z", "setObfuscationMigrated", "(Z)V", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class QuickReplySp {

    @Nullable
    private String itemsJson;
    private long lastSyncedVersion;
    private boolean obfuscationMigrated;
    private long version;

    @Nullable
    public final String getItemsJson() {
        return this.itemsJson;
    }

    public final long getLastSyncedVersion() {
        return this.lastSyncedVersion;
    }

    public final boolean getObfuscationMigrated() {
        return this.obfuscationMigrated;
    }

    public final long getVersion() {
        return this.version;
    }

    public final void setItemsJson(@Nullable String str) {
        this.itemsJson = str;
    }

    public final void setLastSyncedVersion(long j) {
        this.lastSyncedVersion = j;
    }

    public final void setObfuscationMigrated(boolean z) {
        this.obfuscationMigrated = z;
    }

    public final void setVersion(long j) {
        this.version = j;
    }
}
