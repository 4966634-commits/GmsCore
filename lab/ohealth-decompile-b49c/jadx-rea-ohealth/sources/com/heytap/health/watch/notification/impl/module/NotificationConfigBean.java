package com.heytap.health.watch.notification.impl.module;

import androidx.annotation.Keep;
import androidx.core.app.NotificationCompat;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\bR\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\u0019\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\bR\u0019\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\bR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/heytap/health/watch/notification/impl/module/NotificationConfigBean;", "Ljava/io/Serializable;", "<init>", "()V", "whiteList", "", "", "getWhiteList", "()Ljava/util/List;", "forward", "getForward", "ignore", "getIgnore", "mms", "getMms", "dial", "getDial", NotificationCompat.CATEGORY_SOCIAL, "getSocial", "ignoreIcon", "Lcom/heytap/health/watch/notification/impl/module/IgnoreIcon;", "getIgnoreIcon", "()Lcom/heytap/health/watch/notification/impl/module/IgnoreIcon;", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class NotificationConfigBean implements Serializable {

    @Nullable
    private final List<String> dial;

    @Nullable
    private final List<String> forward;

    @Nullable
    private final List<String> ignore;

    @Nullable
    private final IgnoreIcon ignoreIcon;

    @Nullable
    private final List<String> mms;

    @Nullable
    private final List<String> social;

    @Nullable
    private final List<String> whiteList;

    @Nullable
    public final List<String> getDial() {
        return this.dial;
    }

    @Nullable
    public final List<String> getForward() {
        return this.forward;
    }

    @Nullable
    public final List<String> getIgnore() {
        return this.ignore;
    }

    @Nullable
    public final IgnoreIcon getIgnoreIcon() {
        return this.ignoreIcon;
    }

    @Nullable
    public final List<String> getMms() {
        return this.mms;
    }

    @Nullable
    public final List<String> getSocial() {
        return this.social;
    }

    @Nullable
    public final List<String> getWhiteList() {
        return this.whiteList;
    }
}
