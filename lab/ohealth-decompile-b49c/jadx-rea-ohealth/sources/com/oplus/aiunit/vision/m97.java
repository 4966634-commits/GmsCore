package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.model.ExportOverlayBandSlot;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/m97;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "c", "Lcom/oplus/aiunit/vision/m97$a;", "Lcom/oplus/aiunit/vision/m97$b;", "Lcom/oplus/aiunit/vision/m97$c;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface m97 {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/m97$a;", "Lcom/oplus/aiunit/vision/m97;", "<init>", "()V", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements m97 {

        @NotNull
        public static final a a = new a();
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/m97$b;", "Lcom/oplus/aiunit/vision/m97;", "<init>", "()V", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements m97 {

        @NotNull
        public static final b a = new b();
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/m97$c;", "Lcom/oplus/aiunit/vision/m97;", "Lcom/heytap/health/video/model/ExportOverlayBandSlot;", "slot", "<init>", "(Lcom/heytap/health/video/model/ExportOverlayBandSlot;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/video/model/ExportOverlayBandSlot;", "()Lcom/heytap/health/video/model/ExportOverlayBandSlot;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.m97$c, reason: from toString */
    public static final /* data */ class OverlayBand implements m97 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ExportOverlayBandSlot slot;

        public OverlayBand(@NotNull ExportOverlayBandSlot slot) {
            Intrinsics.checkNotNullParameter(slot, "slot");
            this.slot = slot;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ExportOverlayBandSlot getSlot() {
            return this.slot;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OverlayBand) && this.slot == ((OverlayBand) other).slot;
        }

        public int hashCode() {
            return this.slot.hashCode();
        }

        @NotNull
        public String toString() {
            return "OverlayBand(slot=" + this.slot + ")";
        }
    }
}
