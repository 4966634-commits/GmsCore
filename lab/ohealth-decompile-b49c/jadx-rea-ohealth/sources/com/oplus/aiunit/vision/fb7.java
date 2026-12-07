package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.ib7;
import com.oplus.aiunit.vision.sa7;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003:\u0002\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/vision/fb7;", "Lcom/oplus/aiunit/vision/ib7;", "R", "Lcom/oplus/aiunit/vision/eb7;", "<init>", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "Lcom/oplus/aiunit/vision/fb7$a;", "Lcom/oplus/aiunit/vision/fb7$b;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public abstract class fb7<R extends ib7> extends eb7<R> {

    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0012\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u001a\u0010\u0018\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001e\u001a\u00020\u00198\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\"\u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b\u001c\u0010 \u001a\u0004\b\u0014\u0010!R\u0017\u0010$\u001a\u00020#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\u001a\u0010&¨\u0006'"}, d2 = {"Lcom/oplus/aiunit/vision/fb7$a;", "Lcom/oplus/aiunit/vision/fb7;", "Lcom/oplus/aiunit/vision/ib7$c;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Lcom/oplus/aiunit/vision/xgo;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/xgo;", "()Lcom/oplus/aiunit/vision/xgo;", "editor", "Lcom/oplus/aiunit/vision/qb7;", "b", "Lcom/oplus/aiunit/vision/qb7;", "e", "()Lcom/oplus/aiunit/vision/qb7;", "timeRange", "Lcom/oplus/aiunit/vision/hb7;", "c", "Lcom/oplus/aiunit/vision/hb7;", "d", "()Lcom/oplus/aiunit/vision/hb7;", "resolution", "Lcom/oplus/aiunit/vision/ca7;", "Lcom/oplus/aiunit/vision/ca7;", "()Lcom/oplus/aiunit/vision/ca7;", "encoding", "Lcom/oplus/aiunit/vision/sa7$b$a;", "output", "Lcom/oplus/aiunit/vision/sa7$b$a;", "()Lcom/oplus/aiunit/vision/sa7$b$a;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.fb7$a, reason: from toString */
    public static final /* data */ class Sequence extends fb7<ib7.NormalSequence> {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final xgo editor;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ExportTimeRange timeRange;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final ExportResolution resolution;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final ExportEncodingSpec encoding;

        @NotNull
        /* renamed from: a, reason: from getter */
        public xgo getEditor() {
            return this.editor;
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
        public ExportResolution getResolution() {
            return this.resolution;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public ExportTimeRange getTimeRange() {
            return this.timeRange;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Sequence)) {
                return false;
            }
            Sequence sequence = (Sequence) other;
            return Intrinsics.areEqual(this.editor, sequence.editor) && Intrinsics.areEqual(this.timeRange, sequence.timeRange) && Intrinsics.areEqual(this.resolution, sequence.resolution) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.encoding, sequence.encoding);
        }

        public int hashCode() {
            this.editor.hashCode();
            this.timeRange.hashCode();
            this.resolution.hashCode();
            throw null;
        }

        @NotNull
        public String toString() {
            return "Sequence(editor=" + this.editor + ", timeRange=" + this.timeRange + ", resolution=" + this.resolution + ", output=" + ((Object) null) + ", encoding=" + this.encoding + ")";
        }
    }

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0013\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\"\u0010$\u001a\u0004\b\u001c\u0010%R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010&\u001a\u0004\b \u0010'¨\u0006("}, d2 = {"Lcom/oplus/aiunit/vision/fb7$b;", "Lcom/oplus/aiunit/vision/fb7;", "Lcom/oplus/aiunit/vision/ib7$d;", "Lcom/oplus/aiunit/vision/xgo;", "editor", "Lcom/oplus/aiunit/vision/qb7;", "timeRange", "Lcom/oplus/aiunit/vision/hb7;", "resolution", "Lcom/oplus/aiunit/vision/sa7$b$b;", "output", "", "packSourceProfile", "<init>", "(Lcom/oplus/aiunit/vision/xgo;Lcom/oplus/aiunit/vision/qb7;Lcom/oplus/aiunit/vision/hb7;Lcom/oplus/aiunit/vision/sa7$b$b;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/xgo;", "()Lcom/oplus/aiunit/vision/xgo;", "b", "Lcom/oplus/aiunit/vision/qb7;", "e", "()Lcom/oplus/aiunit/vision/qb7;", "c", "Lcom/oplus/aiunit/vision/hb7;", "d", "()Lcom/oplus/aiunit/vision/hb7;", "Lcom/oplus/aiunit/vision/sa7$b$b;", "()Lcom/oplus/aiunit/vision/sa7$b$b;", "Z", "()Z", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.fb7$b, reason: from toString */
    public static final /* data */ class Video extends fb7<ib7.NormalVideo> {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final xgo editor;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ExportTimeRange timeRange;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final ExportResolution resolution;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final sa7.b.Video output;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean packSourceProfile;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Video(@NotNull xgo editor, @NotNull ExportTimeRange timeRange, @NotNull ExportResolution resolution, @NotNull sa7.b.Video output, boolean z) {
            super(null);
            Intrinsics.checkNotNullParameter(editor, "editor");
            Intrinsics.checkNotNullParameter(timeRange, "timeRange");
            Intrinsics.checkNotNullParameter(resolution, "resolution");
            Intrinsics.checkNotNullParameter(output, "output");
            this.editor = editor;
            this.timeRange = timeRange;
            this.resolution = resolution;
            this.output = output;
            this.packSourceProfile = z;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public xgo getEditor() {
            return this.editor;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final sa7.b.Video getOutput() {
            return this.output;
        }

        /* renamed from: c, reason: from getter */
        public final boolean getPackSourceProfile() {
            return this.packSourceProfile;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public ExportResolution getResolution() {
            return this.resolution;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public ExportTimeRange getTimeRange() {
            return this.timeRange;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Video)) {
                return false;
            }
            Video video = (Video) other;
            return Intrinsics.areEqual(this.editor, video.editor) && Intrinsics.areEqual(this.timeRange, video.timeRange) && Intrinsics.areEqual(this.resolution, video.resolution) && Intrinsics.areEqual(this.output, video.output) && this.packSourceProfile == video.packSourceProfile;
        }

        public int hashCode() {
            return (((((((this.editor.hashCode() * 31) + this.timeRange.hashCode()) * 31) + this.resolution.hashCode()) * 31) + this.output.hashCode()) * 31) + Boolean.hashCode(this.packSourceProfile);
        }

        @NotNull
        public String toString() {
            return "Video(editor=" + this.editor + ", timeRange=" + this.timeRange + ", resolution=" + this.resolution + ", output=" + this.output + ", packSourceProfile=" + this.packSourceProfile + ")";
        }
    }

    public /* synthetic */ fb7(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public fb7() {
        super(null);
    }
}
