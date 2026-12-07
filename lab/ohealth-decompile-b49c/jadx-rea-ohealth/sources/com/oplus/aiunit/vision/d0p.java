package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.data.HeartRateZoneHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/d0p;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/o3p;", "data", "", "isDarkTheme", "Lcom/oplus/aiunit/vision/d0p$a;", "b", "(Lcom/oplus/aiunit/vision/o3p;Z)Lcom/oplus/aiunit/vision/d0p$a;", "isOptimal", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZZ)I", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class d0p {

    @NotNull
    public static final d0p a = new d0p();

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0012\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0007\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/d0p$a;", "", "", "captionResId", "captionColorArgb", "iconResourceId", "", "isOptimal", "<init>", "(IIIZ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "c", "d", "Z", "()Z", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.d0p$a, reason: from toString */
    public static final /* data */ class Presentation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int captionResId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int captionColorArgb;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int iconResourceId;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean isOptimal;

        public Presentation(int i, int i2, int i3, boolean z) {
            this.captionResId = i;
            this.captionColorArgb = i2;
            this.iconResourceId = i3;
            this.isOptimal = z;
        }

        /* renamed from: a, reason: from getter */
        public final int getCaptionColorArgb() {
            return this.captionColorArgb;
        }

        /* renamed from: b, reason: from getter */
        public final int getCaptionResId() {
            return this.captionResId;
        }

        /* renamed from: c, reason: from getter */
        public final int getIconResourceId() {
            return this.iconResourceId;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Presentation)) {
                return false;
            }
            Presentation presentation = (Presentation) other;
            return this.captionResId == presentation.captionResId && this.captionColorArgb == presentation.captionColorArgb && this.iconResourceId == presentation.iconResourceId && this.isOptimal == presentation.isOptimal;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.captionResId) * 31) + Integer.hashCode(this.captionColorArgb)) * 31) + Integer.hashCode(this.iconResourceId)) * 31) + Boolean.hashCode(this.isOptimal);
        }

        @NotNull
        public String toString() {
            return "Presentation(captionResId=" + this.captionResId + ", captionColorArgb=" + this.captionColorArgb + ", iconResourceId=" + this.iconResourceId + ", isOptimal=" + this.isOptimal + ")";
        }
    }

    public final int a(boolean isOptimal, boolean isDarkTheme) {
        if (isOptimal) {
            return -354041;
        }
        return isDarkTheme ? -637534209 : -654311424;
    }

    @Nullable
    public final Presentation b(@NotNull WatchSportDisplayData data, boolean isDarkTheme) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (!data.getIsFatBurnMode()) {
            return null;
        }
        if (Intrinsics.areEqual(data.getHeartRate(), "--")) {
            return new Presentation(com.heytap.sports.sportcast.R$string.sport_cast_hr_zone_unavailable, a(false, isDarkTheme), com.heytap.sports.sportcast.R$drawable.sport_cast_ic_heart_zone_not_the_best, false);
        }
        HeartRateZoneHelper heartRateZoneHelper = HeartRateZoneHelper.a;
        int iM = heartRateZoneHelper.m(data);
        boolean z = iM == 2;
        return new Presentation(heartRateZoneHelper.c(iM), a(z, isDarkTheme), z ? com.heytap.sports.sportcast.R$drawable.sport_cast_ic_heart_zone_optimal : com.heytap.sports.sportcast.R$drawable.sport_cast_ic_heart_zone_not_the_best, z);
    }
}
