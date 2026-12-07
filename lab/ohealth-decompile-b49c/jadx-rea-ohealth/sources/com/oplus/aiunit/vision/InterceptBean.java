package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/tea;", "", "", "intercept", "", "reason", "<init>", "(ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "()Z", "b", "Ljava/lang/String;", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.tea, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class InterceptBean {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean intercept;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String reason;

    public InterceptBean(boolean z, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.intercept = z;
        this.reason = reason;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getIntercept() {
        return this.intercept;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InterceptBean)) {
            return false;
        }
        InterceptBean interceptBean = (InterceptBean) other;
        return this.intercept == interceptBean.intercept && Intrinsics.areEqual(this.reason, interceptBean.reason);
    }

    public int hashCode() {
        return (Boolean.hashCode(this.intercept) * 31) + this.reason.hashCode();
    }

    @NotNull
    public String toString() {
        return "InterceptBean(intercept=" + this.intercept + ", reason=" + this.reason + ")";
    }
}
