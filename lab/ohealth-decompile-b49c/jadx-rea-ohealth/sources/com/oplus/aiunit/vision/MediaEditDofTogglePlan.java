package com.oplus.aiunit.vision;

import androidx.annotation.StringRes;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001c\u0010\u0016R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0015\u001a\u0004\b\u001d\u0010\u0016R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001a\u0010\u0019¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/fob;", "", "", "blocked", "", "blockedToastRes", "nextEnabled", "useMainDispatcher", "showLoading", "loadingMessageRes", "<init>", "(ZLjava/lang/Integer;ZZZLjava/lang/Integer;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "()Z", "b", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "c", "d", "f", "e", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.fob, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class MediaEditDofTogglePlan {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean blocked;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer blockedToastRes;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean nextEnabled;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean useMainDispatcher;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean showLoading;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer loadingMessageRes;

    public MediaEditDofTogglePlan(boolean z, @StringRes @Nullable Integer num, boolean z2, boolean z3, boolean z4, @StringRes @Nullable Integer num2) {
        this.blocked = z;
        this.blockedToastRes = num;
        this.nextEnabled = z2;
        this.useMainDispatcher = z3;
        this.showLoading = z4;
        this.loadingMessageRes = num2;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getBlocked() {
        return this.blocked;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final Integer getBlockedToastRes() {
        return this.blockedToastRes;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final Integer getLoadingMessageRes() {
        return this.loadingMessageRes;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getNextEnabled() {
        return this.nextEnabled;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getShowLoading() {
        return this.showLoading;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediaEditDofTogglePlan)) {
            return false;
        }
        MediaEditDofTogglePlan mediaEditDofTogglePlan = (MediaEditDofTogglePlan) other;
        return this.blocked == mediaEditDofTogglePlan.blocked && Intrinsics.areEqual(this.blockedToastRes, mediaEditDofTogglePlan.blockedToastRes) && this.nextEnabled == mediaEditDofTogglePlan.nextEnabled && this.useMainDispatcher == mediaEditDofTogglePlan.useMainDispatcher && this.showLoading == mediaEditDofTogglePlan.showLoading && Intrinsics.areEqual(this.loadingMessageRes, mediaEditDofTogglePlan.loadingMessageRes);
    }

    /* renamed from: f, reason: from getter */
    public final boolean getUseMainDispatcher() {
        return this.useMainDispatcher;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.blocked) * 31;
        Integer num = this.blockedToastRes;
        int iHashCode2 = (((((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + Boolean.hashCode(this.nextEnabled)) * 31) + Boolean.hashCode(this.useMainDispatcher)) * 31) + Boolean.hashCode(this.showLoading)) * 31;
        Integer num2 = this.loadingMessageRes;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MediaEditDofTogglePlan(blocked=" + this.blocked + ", blockedToastRes=" + this.blockedToastRes + ", nextEnabled=" + this.nextEnabled + ", useMainDispatcher=" + this.useMainDispatcher + ", showLoading=" + this.showLoading + ", loadingMessageRes=" + this.loadingMessageRes + ")";
    }

    public /* synthetic */ MediaEditDofTogglePlan(boolean z, Integer num, boolean z2, boolean z3, boolean z4, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i & 2) != 0 ? null : num, z2, z3, (i & 16) != 0 ? true : z4, (i & 32) != 0 ? null : num2);
    }
}
