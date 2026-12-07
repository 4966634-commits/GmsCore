package com.heytap.health.watch.watchface.business.flexible.bean;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.heytap.health.watch.watchface.R$string;
import com.oplus.aiunit.vision.jf8;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\u0000¢\u0006\u0004\b\t\u0010\fJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0096\u0002J\b\u0010\u001f\u001a\u00020\u0005H\u0016J\b\u0010 \u001a\u00020\u0003H\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0010R\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014¨\u0006!"}, d2 = {"Lcom/heytap/health/watch/watchface/business/flexible/bean/ComplicationSummaryBean;", "Ljava/io/Serializable;", "slotName", "", "slotId", "", "providerMode", "complicationName", "providerId", "<init>", "(Ljava/lang/String;IILjava/lang/String;I)V", "bean", "(Lcom/heytap/health/watch/watchface/business/flexible/bean/ComplicationSummaryBean;)V", "getSlotName", "()Ljava/lang/String;", "setSlotName", "(Ljava/lang/String;)V", "getSlotId", "()I", "setSlotId", "(I)V", "getProviderMode", "setProviderMode", "getComplicationName", "setComplicationName", "getProviderId", "setProviderId", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "toString", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class ComplicationSummaryBean implements Serializable {
    public static final int $stable = 8;

    @NotNull
    private String complicationName;
    private int providerId;
    private int providerMode;
    private int slotId;

    @NotNull
    private String slotName;

    public ComplicationSummaryBean(@NotNull String slotName, int i, int i2, @NotNull String complicationName, int i3) {
        Intrinsics.checkNotNullParameter(slotName, "slotName");
        Intrinsics.checkNotNullParameter(complicationName, "complicationName");
        this.slotName = slotName;
        this.slotId = i;
        this.providerMode = i2;
        this.complicationName = complicationName;
        this.providerId = i3;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(ComplicationSummaryBean.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.heytap.health.watch.watchface.business.flexible.bean.ComplicationSummaryBean");
        ComplicationSummaryBean complicationSummaryBean = (ComplicationSummaryBean) other;
        return this.slotId == complicationSummaryBean.slotId && this.providerMode == complicationSummaryBean.providerMode && this.providerId == complicationSummaryBean.providerId;
    }

    @NotNull
    public final String getComplicationName() {
        return this.complicationName;
    }

    public final int getProviderId() {
        return this.providerId;
    }

    public final int getProviderMode() {
        return this.providerMode;
    }

    public final int getSlotId() {
        return this.slotId;
    }

    @NotNull
    public final String getSlotName() {
        return this.slotName;
    }

    public int hashCode() {
        return (((this.slotId * 31) + this.providerMode) * 31) + this.providerId;
    }

    public final void setComplicationName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.complicationName = str;
    }

    public final void setProviderId(int i) {
        this.providerId = i;
    }

    public final void setProviderMode(int i) {
        this.providerMode = i;
    }

    public final void setSlotId(int i) {
        this.slotId = i;
    }

    public final void setSlotName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.slotName = str;
    }

    @NotNull
    public String toString() {
        return "ComplicationSummaryBean(slotId=" + this.slotId + ", providerMode=" + this.providerMode + ", providerId=" + this.providerId + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ComplicationSummaryBean(String str, int i, int i2, String str2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i4 & 8) != 0) {
            str2 = jf8.a().getString(R$string.watch_face_complication_none);
            Intrinsics.checkNotNullExpressionValue(str2, "getString(...)");
        }
        this(str, i, i2, str2, (i4 & 16) != 0 ? 0 : i3);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ComplicationSummaryBean(@NotNull ComplicationSummaryBean bean) {
        this(bean.slotName, bean.slotId, bean.providerMode, bean.complicationName, bean.providerId);
        Intrinsics.checkNotNullParameter(bean, "bean");
    }
}
