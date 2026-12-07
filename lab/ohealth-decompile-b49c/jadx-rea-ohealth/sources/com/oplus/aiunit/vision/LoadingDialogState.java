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
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ2\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/wxa;", "", "", "isShowing", "", "messageRes", "progress", "<init>", "(ZLjava/lang/Integer;Ljava/lang/Integer;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZLjava/lang/Integer;Ljava/lang/Integer;)Lcom/oplus/aiunit/vision/wxa;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Z", "e", "()Z", "b", "Ljava/lang/Integer;", "c", "()Ljava/lang/Integer;", "d", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.wxa, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class LoadingDialogState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean isShowing;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer messageRes;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer progress;

    public LoadingDialogState(boolean z, @StringRes @Nullable Integer num, @Nullable Integer num2) {
        this.isShowing = z;
        this.messageRes = num;
        this.progress = num2;
    }

    public static /* synthetic */ LoadingDialogState b(LoadingDialogState loadingDialogState, boolean z, Integer num, Integer num2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = loadingDialogState.isShowing;
        }
        if ((i & 2) != 0) {
            num = loadingDialogState.messageRes;
        }
        if ((i & 4) != 0) {
            num2 = loadingDialogState.progress;
        }
        return loadingDialogState.a(z, num, num2);
    }

    @NotNull
    public final LoadingDialogState a(boolean isShowing, @StringRes @Nullable Integer messageRes, @Nullable Integer progress) {
        return new LoadingDialogState(isShowing, messageRes, progress);
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final Integer getMessageRes() {
        return this.messageRes;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final Integer getProgress() {
        return this.progress;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getIsShowing() {
        return this.isShowing;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoadingDialogState)) {
            return false;
        }
        LoadingDialogState loadingDialogState = (LoadingDialogState) other;
        return this.isShowing == loadingDialogState.isShowing && Intrinsics.areEqual(this.messageRes, loadingDialogState.messageRes) && Intrinsics.areEqual(this.progress, loadingDialogState.progress);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isShowing) * 31;
        Integer num = this.messageRes;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.progress;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LoadingDialogState(isShowing=" + this.isShowing + ", messageRes=" + this.messageRes + ", progress=" + this.progress + ")";
    }

    public /* synthetic */ LoadingDialogState(boolean z, Integer num, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : num2);
    }
}
