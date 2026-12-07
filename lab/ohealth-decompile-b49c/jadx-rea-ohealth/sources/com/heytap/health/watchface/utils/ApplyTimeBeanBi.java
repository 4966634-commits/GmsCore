package com.heytap.health.watchface.utils;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/heytap/health/watchface/utils/ApplyTimeBeanBi;", "", "timeStyles", "Lcom/heytap/health/watchface/utils/ApplyTimeCurrentBi;", "fontStyles", TtmlNode.ATTR_TTS_FONT_WEIGHT, "<init>", "(Lcom/heytap/health/watchface/utils/ApplyTimeCurrentBi;Lcom/heytap/health/watchface/utils/ApplyTimeCurrentBi;Lcom/heytap/health/watchface/utils/ApplyTimeCurrentBi;)V", "getTimeStyles", "()Lcom/heytap/health/watchface/utils/ApplyTimeCurrentBi;", "getFontStyles", "getFontWeight", "component1", "component2", "component3", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class ApplyTimeBeanBi {
    public static final int $stable = 0;

    @Nullable
    private final ApplyTimeCurrentBi fontStyles;

    @Nullable
    private final ApplyTimeCurrentBi fontWeight;

    @Nullable
    private final ApplyTimeCurrentBi timeStyles;

    public ApplyTimeBeanBi() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ ApplyTimeBeanBi copy$default(ApplyTimeBeanBi applyTimeBeanBi, ApplyTimeCurrentBi applyTimeCurrentBi, ApplyTimeCurrentBi applyTimeCurrentBi2, ApplyTimeCurrentBi applyTimeCurrentBi3, int i, Object obj) {
        if ((i & 1) != 0) {
            applyTimeCurrentBi = applyTimeBeanBi.timeStyles;
        }
        if ((i & 2) != 0) {
            applyTimeCurrentBi2 = applyTimeBeanBi.fontStyles;
        }
        if ((i & 4) != 0) {
            applyTimeCurrentBi3 = applyTimeBeanBi.fontWeight;
        }
        return applyTimeBeanBi.copy(applyTimeCurrentBi, applyTimeCurrentBi2, applyTimeCurrentBi3);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final ApplyTimeCurrentBi getTimeStyles() {
        return this.timeStyles;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final ApplyTimeCurrentBi getFontStyles() {
        return this.fontStyles;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final ApplyTimeCurrentBi getFontWeight() {
        return this.fontWeight;
    }

    @NotNull
    public final ApplyTimeBeanBi copy(@Nullable ApplyTimeCurrentBi timeStyles, @Nullable ApplyTimeCurrentBi fontStyles, @Nullable ApplyTimeCurrentBi fontWeight) {
        return new ApplyTimeBeanBi(timeStyles, fontStyles, fontWeight);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApplyTimeBeanBi)) {
            return false;
        }
        ApplyTimeBeanBi applyTimeBeanBi = (ApplyTimeBeanBi) other;
        return Intrinsics.areEqual(this.timeStyles, applyTimeBeanBi.timeStyles) && Intrinsics.areEqual(this.fontStyles, applyTimeBeanBi.fontStyles) && Intrinsics.areEqual(this.fontWeight, applyTimeBeanBi.fontWeight);
    }

    @Nullable
    public final ApplyTimeCurrentBi getFontStyles() {
        return this.fontStyles;
    }

    @Nullable
    public final ApplyTimeCurrentBi getFontWeight() {
        return this.fontWeight;
    }

    @Nullable
    public final ApplyTimeCurrentBi getTimeStyles() {
        return this.timeStyles;
    }

    public int hashCode() {
        ApplyTimeCurrentBi applyTimeCurrentBi = this.timeStyles;
        int iHashCode = (applyTimeCurrentBi == null ? 0 : applyTimeCurrentBi.hashCode()) * 31;
        ApplyTimeCurrentBi applyTimeCurrentBi2 = this.fontStyles;
        int iHashCode2 = (iHashCode + (applyTimeCurrentBi2 == null ? 0 : applyTimeCurrentBi2.hashCode())) * 31;
        ApplyTimeCurrentBi applyTimeCurrentBi3 = this.fontWeight;
        return iHashCode2 + (applyTimeCurrentBi3 != null ? applyTimeCurrentBi3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ApplyTimeBeanBi(timeStyles=" + this.timeStyles + ", fontStyles=" + this.fontStyles + ", fontWeight=" + this.fontWeight + ")";
    }

    public ApplyTimeBeanBi(@Nullable ApplyTimeCurrentBi applyTimeCurrentBi, @Nullable ApplyTimeCurrentBi applyTimeCurrentBi2, @Nullable ApplyTimeCurrentBi applyTimeCurrentBi3) {
        this.timeStyles = applyTimeCurrentBi;
        this.fontStyles = applyTimeCurrentBi2;
        this.fontWeight = applyTimeCurrentBi3;
    }

    public /* synthetic */ ApplyTimeBeanBi(ApplyTimeCurrentBi applyTimeCurrentBi, ApplyTimeCurrentBi applyTimeCurrentBi2, ApplyTimeCurrentBi applyTimeCurrentBi3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : applyTimeCurrentBi, (i & 2) != 0 ? null : applyTimeCurrentBi2, (i & 4) != 0 ? null : applyTimeCurrentBi3);
    }
}
