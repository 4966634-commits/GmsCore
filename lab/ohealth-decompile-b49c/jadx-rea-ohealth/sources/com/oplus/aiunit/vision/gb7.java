package com.oplus.aiunit.vision;

import android.net.Uri;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.ib7;
import com.oplus.aiunit.vision.sa7;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003:\u0002\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/vision/gb7;", "Lcom/oplus/aiunit/vision/ib7;", "R", "Lcom/oplus/aiunit/vision/eb7;", "<init>", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "Lcom/oplus/aiunit/vision/gb7$a;", "Lcom/oplus/aiunit/vision/gb7$b;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public abstract class gb7<R extends ib7> extends eb7<R> {

    @Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0013\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0018\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u000f\u0010\u0017R\u001a\u0010\u001e\u001a\u00020\u00198\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010#\u001a\u00020\u001f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010)\u001a\u00020$8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010.\u001a\u00020*8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b\u0015\u0010-R\u0017\u00100\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b'\u0010/\u001a\u0004\b+\u0010\bR\u0017\u00101\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010/\u001a\u0004\b%\u0010\bR\u0017\u00103\u001a\u0002028\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b\u001a\u00105¨\u00066"}, d2 = {"Lcom/oplus/aiunit/vision/gb7$a;", "Lcom/oplus/aiunit/vision/gb7;", "Lcom/oplus/aiunit/vision/ib7$c;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Landroid/net/Uri;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/net/Uri;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Landroid/net/Uri;", "videoUri", "Lcom/oplus/aiunit/vision/n97;", "b", "Lcom/oplus/aiunit/vision/n97;", "()Lcom/oplus/aiunit/vision/n97;", "crop", "Lcom/oplus/aiunit/vision/hpe;", "c", "Lcom/oplus/aiunit/vision/hpe;", "d", "()Lcom/oplus/aiunit/vision/hpe;", "presentationShape", "Lcom/oplus/aiunit/vision/qb7;", "Lcom/oplus/aiunit/vision/qb7;", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/oplus/aiunit/vision/qb7;", "timeRange", "Lcom/oplus/aiunit/vision/hb7;", "e", "Lcom/oplus/aiunit/vision/hb7;", "g", "()Lcom/oplus/aiunit/vision/hb7;", "resolution", "Lcom/oplus/aiunit/vision/ca7;", "f", "Lcom/oplus/aiunit/vision/ca7;", "()Lcom/oplus/aiunit/vision/ca7;", "encoding", "I", "referenceLayoutWidthPx", "referenceLayoutHeightPx", "Lcom/oplus/aiunit/vision/sa7$b$a;", "output", "Lcom/oplus/aiunit/vision/sa7$b$a;", "()Lcom/oplus/aiunit/vision/sa7$b$a;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.gb7$a, reason: from toString */
    public static final /* data */ class Sequence extends gb7<ib7.NormalSequence> {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Uri videoUri;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ExportCropSpec crop;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final PlayerPresentationShapeSpec presentationShape;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final ExportTimeRange timeRange;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final ExportResolution resolution;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final ExportEncodingSpec encoding;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final int referenceLayoutWidthPx;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final int referenceLayoutHeightPx;

        @NotNull
        /* renamed from: a, reason: from getter */
        public ExportCropSpec getCrop() {
            return this.crop;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final ExportEncodingSpec getEncoding() {
            return this.encoding;
        }

        @NotNull
        public final sa7.b.a c() {
            return null;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public PlayerPresentationShapeSpec getPresentationShape() {
            return this.presentationShape;
        }

        /* renamed from: e, reason: from getter */
        public final int getReferenceLayoutHeightPx() {
            return this.referenceLayoutHeightPx;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Sequence)) {
                return false;
            }
            Sequence sequence = (Sequence) other;
            return Intrinsics.areEqual(this.videoUri, sequence.videoUri) && Intrinsics.areEqual(this.crop, sequence.crop) && Intrinsics.areEqual(this.presentationShape, sequence.presentationShape) && Intrinsics.areEqual(this.timeRange, sequence.timeRange) && Intrinsics.areEqual(this.resolution, sequence.resolution) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.encoding, sequence.encoding) && this.referenceLayoutWidthPx == sequence.referenceLayoutWidthPx && this.referenceLayoutHeightPx == sequence.referenceLayoutHeightPx;
        }

        /* renamed from: f, reason: from getter */
        public final int getReferenceLayoutWidthPx() {
            return this.referenceLayoutWidthPx;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public ExportResolution getResolution() {
            return this.resolution;
        }

        @NotNull
        /* renamed from: h, reason: from getter */
        public ExportTimeRange getTimeRange() {
            return this.timeRange;
        }

        public int hashCode() {
            this.videoUri.hashCode();
            this.crop.hashCode();
            this.presentationShape.hashCode();
            this.timeRange.hashCode();
            this.resolution.hashCode();
            throw null;
        }

        @NotNull
        /* renamed from: i, reason: from getter */
        public Uri getVideoUri() {
            return this.videoUri;
        }

        @NotNull
        public String toString() {
            return "Sequence(videoUri=" + this.videoUri + ", crop=" + this.crop + ", presentationShape=" + this.presentationShape + ", timeRange=" + this.timeRange + ", resolution=" + this.resolution + ", output=" + ((Object) null) + ", encoding=" + this.encoding + ", referenceLayoutWidthPx=" + this.referenceLayoutWidthPx + ", referenceLayoutHeightPx=" + this.referenceLayoutHeightPx + ")";
        }
    }

    public /* synthetic */ gb7(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public gb7() {
        super(null);
    }

    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BO\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u001e\u0010$R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010\f\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b.\u00100\u001a\u0004\b\"\u00101R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b*\u00102\u001a\u0004\b,\u0010\u0018R\u0017\u0010\u0011\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b \u00102\u001a\u0004\b(\u0010\u0018¨\u00063"}, d2 = {"Lcom/oplus/aiunit/vision/gb7$b;", "Lcom/oplus/aiunit/vision/gb7;", "Lcom/oplus/aiunit/vision/ib7$d;", "Landroid/net/Uri;", "videoUri", "Lcom/oplus/aiunit/vision/n97;", "crop", "Lcom/oplus/aiunit/vision/hpe;", "presentationShape", "Lcom/oplus/aiunit/vision/qb7;", "timeRange", "Lcom/oplus/aiunit/vision/hb7;", "resolution", "Lcom/oplus/aiunit/vision/sa7$b$b;", "output", "", "referenceLayoutWidthPx", "referenceLayoutHeightPx", "<init>", "(Landroid/net/Uri;Lcom/oplus/aiunit/vision/n97;Lcom/oplus/aiunit/vision/hpe;Lcom/oplus/aiunit/vision/qb7;Lcom/oplus/aiunit/vision/hb7;Lcom/oplus/aiunit/vision/sa7$b$b;II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/net/Uri;", CmcdData.STREAMING_FORMAT_HLS, "()Landroid/net/Uri;", "b", "Lcom/oplus/aiunit/vision/n97;", "()Lcom/oplus/aiunit/vision/n97;", "c", "Lcom/oplus/aiunit/vision/hpe;", "()Lcom/oplus/aiunit/vision/hpe;", "d", "Lcom/oplus/aiunit/vision/qb7;", "g", "()Lcom/oplus/aiunit/vision/qb7;", "e", "Lcom/oplus/aiunit/vision/hb7;", "f", "()Lcom/oplus/aiunit/vision/hb7;", "Lcom/oplus/aiunit/vision/sa7$b$b;", "()Lcom/oplus/aiunit/vision/sa7$b$b;", "I", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.gb7$b, reason: from toString */
    public static final /* data */ class Video extends gb7<ib7.NormalVideo> {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Uri videoUri;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ExportCropSpec crop;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final PlayerPresentationShapeSpec presentationShape;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final ExportTimeRange timeRange;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final ExportResolution resolution;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final sa7.b.Video output;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final int referenceLayoutWidthPx;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final int referenceLayoutHeightPx;

        public /* synthetic */ Video(Uri uri, ExportCropSpec exportCropSpec, PlayerPresentationShapeSpec playerPresentationShapeSpec, ExportTimeRange exportTimeRange, ExportResolution exportResolution, sa7.b.Video video, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(uri, (i3 & 2) != 0 ? new ExportCropSpec(0.0f, 0.0f, 0.0f, 0.0f, 15, null) : exportCropSpec, (i3 & 4) != 0 ? new PlayerPresentationShapeSpec(null, 0.0f, 3, null) : playerPresentationShapeSpec, exportTimeRange, exportResolution, video, (i3 & 64) != 0 ? 0 : i, (i3 & 128) != 0 ? 0 : i2);
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public ExportCropSpec getCrop() {
            return this.crop;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final sa7.b.Video getOutput() {
            return this.output;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public PlayerPresentationShapeSpec getPresentationShape() {
            return this.presentationShape;
        }

        /* renamed from: d, reason: from getter */
        public final int getReferenceLayoutHeightPx() {
            return this.referenceLayoutHeightPx;
        }

        /* renamed from: e, reason: from getter */
        public final int getReferenceLayoutWidthPx() {
            return this.referenceLayoutWidthPx;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Video)) {
                return false;
            }
            Video video = (Video) other;
            return Intrinsics.areEqual(this.videoUri, video.videoUri) && Intrinsics.areEqual(this.crop, video.crop) && Intrinsics.areEqual(this.presentationShape, video.presentationShape) && Intrinsics.areEqual(this.timeRange, video.timeRange) && Intrinsics.areEqual(this.resolution, video.resolution) && Intrinsics.areEqual(this.output, video.output) && this.referenceLayoutWidthPx == video.referenceLayoutWidthPx && this.referenceLayoutHeightPx == video.referenceLayoutHeightPx;
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public ExportResolution getResolution() {
            return this.resolution;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public ExportTimeRange getTimeRange() {
            return this.timeRange;
        }

        @NotNull
        /* renamed from: h, reason: from getter */
        public Uri getVideoUri() {
            return this.videoUri;
        }

        public int hashCode() {
            return (((((((((((((this.videoUri.hashCode() * 31) + this.crop.hashCode()) * 31) + this.presentationShape.hashCode()) * 31) + this.timeRange.hashCode()) * 31) + this.resolution.hashCode()) * 31) + this.output.hashCode()) * 31) + Integer.hashCode(this.referenceLayoutWidthPx)) * 31) + Integer.hashCode(this.referenceLayoutHeightPx);
        }

        @NotNull
        public String toString() {
            return "Video(videoUri=" + this.videoUri + ", crop=" + this.crop + ", presentationShape=" + this.presentationShape + ", timeRange=" + this.timeRange + ", resolution=" + this.resolution + ", output=" + this.output + ", referenceLayoutWidthPx=" + this.referenceLayoutWidthPx + ", referenceLayoutHeightPx=" + this.referenceLayoutHeightPx + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Video(@NotNull Uri videoUri, @NotNull ExportCropSpec crop, @NotNull PlayerPresentationShapeSpec presentationShape, @NotNull ExportTimeRange timeRange, @NotNull ExportResolution resolution, @NotNull sa7.b.Video output, int i, int i2) {
            super(null);
            Intrinsics.checkNotNullParameter(videoUri, "videoUri");
            Intrinsics.checkNotNullParameter(crop, "crop");
            Intrinsics.checkNotNullParameter(presentationShape, "presentationShape");
            Intrinsics.checkNotNullParameter(timeRange, "timeRange");
            Intrinsics.checkNotNullParameter(resolution, "resolution");
            Intrinsics.checkNotNullParameter(output, "output");
            this.videoUri = videoUri;
            this.crop = crop;
            this.presentationShape = presentationShape;
            this.timeRange = timeRange;
            this.resolution = resolution;
            this.output = output;
            this.referenceLayoutWidthPx = i;
            this.referenceLayoutHeightPx = i2;
        }
    }
}
