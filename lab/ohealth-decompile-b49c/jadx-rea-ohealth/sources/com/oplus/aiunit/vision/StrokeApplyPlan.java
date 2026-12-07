package com.oplus.aiunit.vision;

import androidx.annotation.StringRes;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0012\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/fql;", "", "", "showLoading", "Lkotlinx/coroutines/CoroutineDispatcher;", "dispatcher", "", "loadingMessageRes", "<init>", "(ZLkotlinx/coroutines/CoroutineDispatcher;Ljava/lang/Integer;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "c", "()Z", "b", "Lkotlinx/coroutines/CoroutineDispatcher;", "()Lkotlinx/coroutines/CoroutineDispatcher;", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.fql, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class StrokeApplyPlan {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean showLoading;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final CoroutineDispatcher dispatcher;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer loadingMessageRes;

    public StrokeApplyPlan(boolean z, @NotNull CoroutineDispatcher dispatcher, @StringRes @Nullable Integer num) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.showLoading = z;
        this.dispatcher = dispatcher;
        this.loadingMessageRes = num;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final CoroutineDispatcher getDispatcher() {
        return this.dispatcher;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final Integer getLoadingMessageRes() {
        return this.loadingMessageRes;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getShowLoading() {
        return this.showLoading;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StrokeApplyPlan)) {
            return false;
        }
        StrokeApplyPlan strokeApplyPlan = (StrokeApplyPlan) other;
        return this.showLoading == strokeApplyPlan.showLoading && Intrinsics.areEqual(this.dispatcher, strokeApplyPlan.dispatcher) && Intrinsics.areEqual(this.loadingMessageRes, strokeApplyPlan.loadingMessageRes);
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.showLoading) * 31) + this.dispatcher.hashCode()) * 31;
        Integer num = this.loadingMessageRes;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    @NotNull
    public String toString() {
        return "StrokeApplyPlan(showLoading=" + this.showLoading + ", dispatcher=" + this.dispatcher + ", loadingMessageRes=" + this.loadingMessageRes + ")";
    }

    public /* synthetic */ StrokeApplyPlan(boolean z, CoroutineDispatcher coroutineDispatcher, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, coroutineDispatcher, (i & 4) != 0 ? null : num);
    }
}
