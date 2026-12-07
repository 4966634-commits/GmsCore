package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.track.data.TraceStyle;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u001a\u001a\u0004\b\u0014\u0010\u001b\"\u0004\b\u001c\u0010\u001dR(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/oplus/aiunit/vision/hpn;", "", "Lcom/heytap/sports/track/data/TraceStyle;", "traceStyle", "Landroid/graphics/Bitmap;", "runningBitmap", "", "mileagesBitmap", "<init>", "(Lcom/heytap/sports/track/data/TraceStyle;Landroid/graphics/Bitmap;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/sports/track/data/TraceStyle;", "b", "()Lcom/heytap/sports/track/data/TraceStyle;", "d", "(Lcom/heytap/sports/track/data/TraceStyle;)V", "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "c", "(Landroid/graphics/Bitmap;)V", "Ljava/util/List;", "getMileagesBitmap", "()Ljava/util/List;", "setMileagesBitmap", "(Ljava/util/List;)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.hpn, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class TrackConfig {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public TraceStyle traceStyle;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public Bitmap runningBitmap;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public List<Bitmap> mileagesBitmap;

    public TrackConfig(@NotNull TraceStyle traceStyle, @NotNull Bitmap runningBitmap, @NotNull List<Bitmap> mileagesBitmap) {
        Intrinsics.checkNotNullParameter(traceStyle, "traceStyle");
        Intrinsics.checkNotNullParameter(runningBitmap, "runningBitmap");
        Intrinsics.checkNotNullParameter(mileagesBitmap, "mileagesBitmap");
        this.traceStyle = traceStyle;
        this.runningBitmap = runningBitmap;
        this.mileagesBitmap = mileagesBitmap;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Bitmap getRunningBitmap() {
        return this.runningBitmap;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final TraceStyle getTraceStyle() {
        return this.traceStyle;
    }

    public final void c(@NotNull Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "<set-?>");
        this.runningBitmap = bitmap;
    }

    public final void d(@NotNull TraceStyle traceStyle) {
        Intrinsics.checkNotNullParameter(traceStyle, "<set-?>");
        this.traceStyle = traceStyle;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TrackConfig)) {
            return false;
        }
        TrackConfig trackConfig = (TrackConfig) other;
        return Intrinsics.areEqual(this.traceStyle, trackConfig.traceStyle) && Intrinsics.areEqual(this.runningBitmap, trackConfig.runningBitmap) && Intrinsics.areEqual(this.mileagesBitmap, trackConfig.mileagesBitmap);
    }

    public int hashCode() {
        return (((this.traceStyle.hashCode() * 31) + this.runningBitmap.hashCode()) * 31) + this.mileagesBitmap.hashCode();
    }

    @NotNull
    public String toString() {
        return "TrackConfig(traceStyle=" + this.traceStyle + ", runningBitmap=" + this.runningBitmap + ", mileagesBitmap=" + this.mileagesBitmap + ")";
    }

    public /* synthetic */ TrackConfig(TraceStyle traceStyle, Bitmap bitmap, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new TraceStyle(0, null, null, null, null, 0.0f, 0.0f, null, 255, null) : traceStyle, bitmap, (i & 4) != 0 ? CollectionsKt.emptyList() : list);
    }
}
