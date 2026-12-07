package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/o0a;", "", "Lcom/oplus/aiunit/vision/bp5;", "detectResult", "Lcom/oplus/aiunit/vision/v9b;", "bgMaskOpaqueBounds", "Lcom/oplus/aiunit/vision/phj;", "smartLayoutDebug", "<init>", "(Lcom/oplus/aiunit/vision/bp5;Lcom/oplus/aiunit/vision/v9b;Lcom/oplus/aiunit/vision/phj;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/bp5;", "b", "()Lcom/oplus/aiunit/vision/bp5;", "Lcom/oplus/aiunit/vision/v9b;", "()Lcom/oplus/aiunit/vision/v9b;", "c", "Lcom/oplus/aiunit/vision/phj;", "()Lcom/oplus/aiunit/vision/phj;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.o0a, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ImageDetectPipelineResult {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final DetectResult detectResult;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final MaskOpaqueBounds bgMaskOpaqueBounds;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final SmartTransform smartLayoutDebug;

    public ImageDetectPipelineResult(@NotNull DetectResult detectResult, @Nullable MaskOpaqueBounds maskOpaqueBounds, @Nullable SmartTransform smartTransform) {
        Intrinsics.checkNotNullParameter(detectResult, "detectResult");
        this.detectResult = detectResult;
        this.bgMaskOpaqueBounds = maskOpaqueBounds;
        this.smartLayoutDebug = smartTransform;
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final MaskOpaqueBounds getBgMaskOpaqueBounds() {
        return this.bgMaskOpaqueBounds;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final DetectResult getDetectResult() {
        return this.detectResult;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final SmartTransform getSmartLayoutDebug() {
        return this.smartLayoutDebug;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageDetectPipelineResult)) {
            return false;
        }
        ImageDetectPipelineResult imageDetectPipelineResult = (ImageDetectPipelineResult) other;
        return Intrinsics.areEqual(this.detectResult, imageDetectPipelineResult.detectResult) && Intrinsics.areEqual(this.bgMaskOpaqueBounds, imageDetectPipelineResult.bgMaskOpaqueBounds) && Intrinsics.areEqual(this.smartLayoutDebug, imageDetectPipelineResult.smartLayoutDebug);
    }

    public int hashCode() {
        int iHashCode = this.detectResult.hashCode() * 31;
        MaskOpaqueBounds maskOpaqueBounds = this.bgMaskOpaqueBounds;
        int iHashCode2 = (iHashCode + (maskOpaqueBounds == null ? 0 : maskOpaqueBounds.hashCode())) * 31;
        SmartTransform smartTransform = this.smartLayoutDebug;
        return iHashCode2 + (smartTransform != null ? smartTransform.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ImageDetectPipelineResult(detectResult=" + this.detectResult + ", bgMaskOpaqueBounds=" + this.bgMaskOpaqueBounds + ", smartLayoutDebug=" + this.smartLayoutDebug + ")";
    }

    public /* synthetic */ ImageDetectPipelineResult(DetectResult detectResult, MaskOpaqueBounds maskOpaqueBounds, SmartTransform smartTransform, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(detectResult, maskOpaqueBounds, (i & 4) != 0 ? null : smartTransform);
    }
}
