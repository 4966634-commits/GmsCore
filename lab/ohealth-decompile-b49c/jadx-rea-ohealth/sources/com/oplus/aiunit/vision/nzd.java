package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.net.Uri;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.model.OverlaySlotSplitPass;
import com.oplus.aiunit.vision.dzd;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/nzd;", "", "b", "c", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/nzd$a;", "Lcom/oplus/aiunit/vision/nzd$b;", "Lcom/oplus/aiunit/vision/nzd$c;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface nzd {

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/nzd$a;", "Lcom/oplus/aiunit/vision/nzd;", "Lcom/oplus/aiunit/vision/dzd$c;", "spec", "Lcom/heytap/health/video/model/OverlaySlotSplitPass;", "splitPass", "<init>", "(Lcom/oplus/aiunit/vision/dzd$c;Lcom/heytap/health/video/model/OverlaySlotSplitPass;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/dzd$c;", "()Lcom/oplus/aiunit/vision/dzd$c;", "b", "Lcom/heytap/health/video/model/OverlaySlotSplitPass;", "()Lcom/heytap/health/video/model/OverlaySlotSplitPass;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.nzd$a, reason: from toString */
    public static final /* data */ class MaskedSlotVideo implements nzd {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final dzd.MaskedSlotVideo spec;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OverlaySlotSplitPass splitPass;

        public MaskedSlotVideo(@NotNull dzd.MaskedSlotVideo spec, @NotNull OverlaySlotSplitPass splitPass) {
            Intrinsics.checkNotNullParameter(spec, "spec");
            Intrinsics.checkNotNullParameter(splitPass, "splitPass");
            this.spec = spec;
            this.splitPass = splitPass;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final dzd.MaskedSlotVideo getSpec() {
            return this.spec;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final OverlaySlotSplitPass getSplitPass() {
            return this.splitPass;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MaskedSlotVideo)) {
                return false;
            }
            MaskedSlotVideo maskedSlotVideo = (MaskedSlotVideo) other;
            return Intrinsics.areEqual(this.spec, maskedSlotVideo.spec) && this.splitPass == maskedSlotVideo.splitPass;
        }

        public int hashCode() {
            return (this.spec.hashCode() * 31) + this.splitPass.hashCode();
        }

        @NotNull
        public String toString() {
            return "MaskedSlotVideo(spec=" + this.spec + ", splitPass=" + this.splitPass + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/nzd$b;", "Lcom/oplus/aiunit/vision/nzd;", "Landroid/graphics/Bitmap;", "bitmap", "<init>", "(Landroid/graphics/Bitmap;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.nzd$b, reason: from toString */
    public static final /* data */ class Static implements nzd {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Bitmap bitmap;

        public Static(@NotNull Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            this.bitmap = bitmap;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Static) && Intrinsics.areEqual(this.bitmap, ((Static) other).bitmap);
        }

        public int hashCode() {
            return this.bitmap.hashCode();
        }

        @NotNull
        public String toString() {
            return "Static(bitmap=" + this.bitmap + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/nzd$c;", "Lcom/oplus/aiunit/vision/nzd;", "Landroid/net/Uri;", "uri", "<init>", "(Landroid/net/Uri;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/net/Uri;", "()Landroid/net/Uri;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.nzd$c, reason: from toString */
    public static final /* data */ class StaticFile implements nzd {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Uri uri;

        public StaticFile(@NotNull Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.uri = uri;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Uri getUri() {
            return this.uri;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StaticFile) && Intrinsics.areEqual(this.uri, ((StaticFile) other).uri);
        }

        public int hashCode() {
            return this.uri.hashCode();
        }

        @NotNull
        public String toString() {
            return "StaticFile(uri=" + this.uri + ")";
        }
    }
}
