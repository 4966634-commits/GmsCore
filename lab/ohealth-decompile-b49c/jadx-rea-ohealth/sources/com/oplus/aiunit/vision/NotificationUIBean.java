package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.notification.NotificationRoomBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ*\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/b1d;", "", "", "mainSwitch", "", "Lcom/heytap/health/watch/notification/NotificationRoomBean;", "items", "<init>", "(ZLjava/util/List;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZLjava/util/List;)Lcom/oplus/aiunit/vision/b1d;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Z", "d", "()Z", "b", "Ljava/util/List;", "c", "()Ljava/util/List;", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.b1d, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class NotificationUIBean {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean mainSwitch;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<NotificationRoomBean> items;

    public NotificationUIBean(boolean z, @NotNull List<NotificationRoomBean> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.mainSwitch = z;
        this.items = items;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NotificationUIBean b(NotificationUIBean notificationUIBean, boolean z, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            z = notificationUIBean.mainSwitch;
        }
        if ((i & 2) != 0) {
            list = notificationUIBean.items;
        }
        return notificationUIBean.a(z, list);
    }

    @NotNull
    public final NotificationUIBean a(boolean mainSwitch, @NotNull List<NotificationRoomBean> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        return new NotificationUIBean(mainSwitch, items);
    }

    @NotNull
    public final List<NotificationRoomBean> c() {
        return this.items;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getMainSwitch() {
        return this.mainSwitch;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NotificationUIBean)) {
            return false;
        }
        NotificationUIBean notificationUIBean = (NotificationUIBean) other;
        return this.mainSwitch == notificationUIBean.mainSwitch && Intrinsics.areEqual(this.items, notificationUIBean.items);
    }

    public int hashCode() {
        return (Boolean.hashCode(this.mainSwitch) * 31) + this.items.hashCode();
    }

    @NotNull
    public String toString() {
        return "NotificationUIBean(mainSwitch=" + this.mainSwitch + ", items=" + this.items + ")";
    }
}
