package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/no2;", "", "", "category", "", "canSlideOut", "", "vibrateDuration", "<init>", "(Ljava/lang/String;ZI)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "Z", "()Z", "c", "I", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.no2, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class CallConfig {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String category;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean canSlideOut;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int vibrateDuration;

    public CallConfig() {
        this(null, false, 0, 7, null);
    }

    /* renamed from: a, reason: from getter */
    public final boolean getCanSlideOut() {
        return this.canSlideOut;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* renamed from: c, reason: from getter */
    public final int getVibrateDuration() {
        return this.vibrateDuration;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CallConfig)) {
            return false;
        }
        CallConfig callConfig = (CallConfig) other;
        return Intrinsics.areEqual(this.category, callConfig.category) && this.canSlideOut == callConfig.canSlideOut && this.vibrateDuration == callConfig.vibrateDuration;
    }

    public int hashCode() {
        return (((this.category.hashCode() * 31) + Boolean.hashCode(this.canSlideOut)) * 31) + Integer.hashCode(this.vibrateDuration);
    }

    @NotNull
    public String toString() {
        return "CallConfig(category=" + this.category + ", canSlideOut=" + this.canSlideOut + ", vibrateDuration=" + this.vibrateDuration + ")";
    }

    public CallConfig(@NotNull String category, boolean z, int i) {
        Intrinsics.checkNotNullParameter(category, "category");
        this.category = category;
        this.canSlideOut = z;
        this.vibrateDuration = i;
    }

    public /* synthetic */ CallConfig(String str, boolean z, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? NotificationCompat.CATEGORY_CALL : str, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? 6000 : i);
    }
}
