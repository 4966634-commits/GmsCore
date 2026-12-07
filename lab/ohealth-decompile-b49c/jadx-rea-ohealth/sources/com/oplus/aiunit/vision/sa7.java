package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.File;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/aiunit/vision/sa7;", "", "<init>", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "Lcom/oplus/aiunit/vision/sa7$a;", "Lcom/oplus/aiunit/vision/sa7$b;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public abstract class sa7 {

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/aiunit/vision/sa7$a;", "Lcom/oplus/aiunit/vision/sa7;", "<init>", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "Lcom/oplus/aiunit/vision/sa7$a$a;", "Lcom/oplus/aiunit/vision/sa7$a$b;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class a extends sa7 {

        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/aiunit/vision/sa7$a$b;", "Lcom/oplus/aiunit/vision/sa7$a;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class b extends a {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
            super(null);
        }

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u001c\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b\u001d\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/sa7$a$a;", "Lcom/oplus/aiunit/vision/sa7$a;", "Ljava/io/File;", "outputRootDir", "", "bgSubDirName", "portraitSubDirName", "frameFileNameTemplate", "<init>", "(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "frameIndex", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)Ljava/lang/String;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Ljava/io/File;", "c", "()Ljava/io/File;", "b", "Ljava/lang/String;", "d", "getFrameFileNameTemplate", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.oplus.aiunit.vision.sa7$a$a, reason: collision with other inner class name and from toString */
        public static final /* data */ class Sequence extends a {

            /* renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final File outputRootDir;

            /* renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            public final String bgSubDirName;

            /* renamed from: c, reason: from kotlin metadata and from toString */
            @NotNull
            public final String portraitSubDirName;

            /* renamed from: d, reason: from kotlin metadata and from toString */
            @NotNull
            public final String frameFileNameTemplate;

            public /* synthetic */ Sequence(File file, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(file, (i & 2) != 0 ? "bg" : str, (i & 4) != 0 ? "portrait" : str2, (i & 8) != 0 ? "frame_%06d" : str3);
            }

            @NotNull
            public final String a(int frameIndex) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format(Locale.US, this.frameFileNameTemplate, Arrays.copyOf(new Object[]{Integer.valueOf(frameIndex)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return str;
            }

            @NotNull
            /* renamed from: b, reason: from getter */
            public final String getBgSubDirName() {
                return this.bgSubDirName;
            }

            @NotNull
            /* renamed from: c, reason: from getter */
            public File getOutputRootDir() {
                return this.outputRootDir;
            }

            @NotNull
            /* renamed from: d, reason: from getter */
            public final String getPortraitSubDirName() {
                return this.portraitSubDirName;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Sequence)) {
                    return false;
                }
                Sequence sequence = (Sequence) other;
                return Intrinsics.areEqual(this.outputRootDir, sequence.outputRootDir) && Intrinsics.areEqual(this.bgSubDirName, sequence.bgSubDirName) && Intrinsics.areEqual(this.portraitSubDirName, sequence.portraitSubDirName) && Intrinsics.areEqual(this.frameFileNameTemplate, sequence.frameFileNameTemplate);
            }

            public int hashCode() {
                return (((((this.outputRootDir.hashCode() * 31) + this.bgSubDirName.hashCode()) * 31) + this.portraitSubDirName.hashCode()) * 31) + this.frameFileNameTemplate.hashCode();
            }

            @NotNull
            public String toString() {
                return "Sequence(outputRootDir=" + this.outputRootDir + ", bgSubDirName=" + this.bgSubDirName + ", portraitSubDirName=" + this.portraitSubDirName + ", frameFileNameTemplate=" + this.frameFileNameTemplate + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Sequence(@NotNull File outputRootDir, @NotNull String bgSubDirName, @NotNull String portraitSubDirName, @NotNull String frameFileNameTemplate) {
                super(null);
                Intrinsics.checkNotNullParameter(outputRootDir, "outputRootDir");
                Intrinsics.checkNotNullParameter(bgSubDirName, "bgSubDirName");
                Intrinsics.checkNotNullParameter(portraitSubDirName, "portraitSubDirName");
                Intrinsics.checkNotNullParameter(frameFileNameTemplate, "frameFileNameTemplate");
                this.outputRootDir = outputRootDir;
                this.bgSubDirName = bgSubDirName;
                this.portraitSubDirName = portraitSubDirName;
                this.frameFileNameTemplate = frameFileNameTemplate;
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/aiunit/vision/sa7$b;", "Lcom/oplus/aiunit/vision/sa7;", "<init>", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "Lcom/oplus/aiunit/vision/sa7$b$a;", "Lcom/oplus/aiunit/vision/sa7$b$b;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class b extends sa7 {

        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/aiunit/vision/sa7$b$a;", "Lcom/oplus/aiunit/vision/sa7$b;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class a extends b {
        }

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/sa7$b$b;", "Lcom/oplus/aiunit/vision/sa7$b;", "Ljava/io/File;", "outputRootDir", "", "videoFileName", "<init>", "(Ljava/io/File;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/io/File;", "()Ljava/io/File;", "b", "Ljava/lang/String;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.oplus.aiunit.vision.sa7$b$b, reason: collision with other inner class name and from toString */
        public static final /* data */ class Video extends b {

            /* renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final File outputRootDir;

            /* renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            public final String videoFileName;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Video(@NotNull File outputRootDir, @NotNull String videoFileName) {
                super(null);
                Intrinsics.checkNotNullParameter(outputRootDir, "outputRootDir");
                Intrinsics.checkNotNullParameter(videoFileName, "videoFileName");
                this.outputRootDir = outputRootDir;
                this.videoFileName = videoFileName;
            }

            @NotNull
            /* renamed from: a, reason: from getter */
            public File getOutputRootDir() {
                return this.outputRootDir;
            }

            @NotNull
            /* renamed from: b, reason: from getter */
            public final String getVideoFileName() {
                return this.videoFileName;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Video)) {
                    return false;
                }
                Video video = (Video) other;
                return Intrinsics.areEqual(this.outputRootDir, video.outputRootDir) && Intrinsics.areEqual(this.videoFileName, video.videoFileName);
            }

            public int hashCode() {
                return (this.outputRootDir.hashCode() * 31) + this.videoFileName.hashCode();
            }

            @NotNull
            public String toString() {
                return "Video(outputRootDir=" + this.outputRootDir + ", videoFileName=" + this.videoFileName + ")";
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public b() {
            super(null);
        }
    }

    public /* synthetic */ sa7(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public sa7() {
    }
}
