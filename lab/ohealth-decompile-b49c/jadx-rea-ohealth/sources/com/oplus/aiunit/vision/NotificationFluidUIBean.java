package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/yxc;", "", "", "Lcom/oplus/aiunit/vision/c38;", "items", "", "tipImageRes", "<init>", "(Ljava/util/List;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "()Ljava/util/List;", "b", "I", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.yxc, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class NotificationFluidUIBean {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FluidAppItem> items;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int tipImageRes;

    public NotificationFluidUIBean(@NotNull List<FluidAppItem> items, int i) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.items = items;
        this.tipImageRes = i;
    }

    @NotNull
    public final List<FluidAppItem> a() {
        return this.items;
    }

    /* renamed from: b, reason: from getter */
    public final int getTipImageRes() {
        return this.tipImageRes;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NotificationFluidUIBean)) {
            return false;
        }
        NotificationFluidUIBean notificationFluidUIBean = (NotificationFluidUIBean) other;
        return Intrinsics.areEqual(this.items, notificationFluidUIBean.items) && this.tipImageRes == notificationFluidUIBean.tipImageRes;
    }

    public int hashCode() {
        return (this.items.hashCode() * 31) + Integer.hashCode(this.tipImageRes);
    }

    @NotNull
    public String toString() {
        return "NotificationFluidUIBean(items=" + this.items + ", tipImageRes=" + this.tipImageRes + ")";
    }
}
