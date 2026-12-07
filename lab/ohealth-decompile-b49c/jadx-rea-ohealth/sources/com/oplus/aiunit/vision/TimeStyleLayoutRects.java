package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TemplateRect;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/uen;", "", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;", "region", "digits", "<init>", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;", "b", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.uen, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TimeStyleLayoutRects {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final TemplateRect region;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final TemplateRect digits;

    public TimeStyleLayoutRects(@NotNull TemplateRect region, @NotNull TemplateRect digits) {
        Intrinsics.checkNotNullParameter(region, "region");
        Intrinsics.checkNotNullParameter(digits, "digits");
        this.region = region;
        this.digits = digits;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final TemplateRect getDigits() {
        return this.digits;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final TemplateRect getRegion() {
        return this.region;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimeStyleLayoutRects)) {
            return false;
        }
        TimeStyleLayoutRects timeStyleLayoutRects = (TimeStyleLayoutRects) other;
        return Intrinsics.areEqual(this.region, timeStyleLayoutRects.region) && Intrinsics.areEqual(this.digits, timeStyleLayoutRects.digits);
    }

    public int hashCode() {
        return (this.region.hashCode() * 31) + this.digits.hashCode();
    }

    @NotNull
    public String toString() {
        return "TimeStyleLayoutRects(region=" + this.region + ", digits=" + this.digits + ")";
    }
}
