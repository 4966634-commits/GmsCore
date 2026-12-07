package com.heytap.health.watchface.business.creation.category.template.editor.video.usecase;

import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.file.model.Constant;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.ImageElement;
import com.oplus.aiunit.vision.jql;
import com.oplus.aiunit.vision.s98;
import java.io.File;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0007\u0018\u0000 :2\u00020\u0001:\u00019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\bJ\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0013\u001a\u0004\u0018\u00010\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001c\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001e\u0010\u0016J\u000f\u0010\u001f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001f\u0010\u0016J\u000f\u0010 \u001a\u00020\u0002H\u0016¢\u0006\u0004\b \u0010\u0016J\u000f\u0010!\u001a\u00020\u0002H\u0016¢\u0006\u0004\b!\u0010\u0016J\u000f\u0010\"\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\"\u0010\u0016J\u000f\u0010#\u001a\u00020\u0002H\u0016¢\u0006\u0004\b#\u0010\u0016J\r\u0010$\u001a\u00020\u0002¢\u0006\u0004\b$\u0010\u0016J\r\u0010%\u001a\u00020\u0002¢\u0006\u0004\b%\u0010\u0016J\u000f\u0010&\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b&\u0010'J\u0015\u0010*\u001a\u00020\u00022\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u0015\u0010-\u001a\u00020\u00022\u0006\u0010,\u001a\u00020\n¢\u0006\u0004\b-\u0010\u0014J\u0011\u0010.\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b.\u0010'J\u0011\u0010/\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b/\u0010'J\u0011\u00100\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b0\u0010'J\u0011\u00101\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b1\u0010'J\u0017\u00102\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b2\u0010\u0011J\r\u00103\u001a\u00020\u0006¢\u0006\u0004\b3\u0010\bJ\r\u00104\u001a\u00020\u0006¢\u0006\u0004\b4\u0010\bJ\u0011\u00105\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b5\u0010'J\u0017\u00107\u001a\u00020\u00062\u0006\u00106\u001a\u00020\u0002H\u0016¢\u0006\u0004\b7\u0010\u0005J\u0017\u00108\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0002H\u0016¢\u0006\u0004\b8\u0010\u0005J\u0017\u00109\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0002H\u0016¢\u0006\u0004\b9\u0010\u0005J\u0017\u0010:\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0002H\u0016¢\u0006\u0004\b:\u0010\u0005J\u001f\u0010=\u001a\u00020\u00062\u0006\u0010;\u001a\u00020\u000f2\b\u0010<\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u000fH\u0016¢\u0006\u0004\b?\u0010@J\r\u0010A\u001a\u00020\u000f¢\u0006\u0004\bA\u0010@J\r\u0010B\u001a\u00020\u000f¢\u0006\u0004\bB\u0010@J\r\u0010C\u001a\u00020\u0006¢\u0006\u0004\bC\u0010\bJ\r\u0010D\u001a\u00020\u0006¢\u0006\u0004\bD\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010E¨\u0006F"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/d;", "Lcom/oplus/aiunit/vision/jql;", "Ljava/io/File;", "slotImgDir", "<init>", "(Ljava/io/File;)V", "", "w", "()V", "", "", "names", "o", "(Ljava/util/Collection;)V", TtmlNode.TAG_P, "", "y", "(Ljava/lang/String;)Z", "videoUri", "H", "(Ljava/lang/String;)Ljava/io/File;", "n", "()Ljava/io/File;", "dest", "sourceFile", "t", "(Ljava/io/File;Ljava/io/File;)V", "file", "z", "(Ljava/io/File;)Ljava/lang/String;", "j", "e", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.STREAM_TYPE_LIVE, CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "K", "J", UserInfo.SEX_FEMALE, "()Ljava/lang/String;", "Lcom/oplus/aiunit/vision/s98;", "mode", "q", "(Lcom/oplus/aiunit/vision/s98;)Ljava/io/File;", "slotKey", "I", ExifInterface.LONGITUDE_EAST, "g", "B", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "x", "u", "v", "D", "outputFile", "f", "c", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", ImageElement.CONTENT_TYPE_COOP, "coverFile", "k", "(ZLjava/io/File;)V", "d", "()Z", "r", "C", CmcdData.STREAMING_FORMAT_SS, "G", "Ljava/io/File;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVideoStrokeSlotArtifacts.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoStrokeSlotArtifacts.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoStrokeSlotArtifacts\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 FusionMode.kt\ncom/heytap/health/video/model/FusionMode$Companion\n*L\n1#1,275:1\n1#2:276\n1869#3,2:277\n13472#4,2:279\n43#5,3:281\n42#5,5:284\n*S KotlinDebug\n*F\n+ 1 VideoStrokeSlotArtifacts.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoStrokeSlotArtifacts\n*L\n92#1:277,2\n97#1:279,2\n226#1:281,3\n226#1:284,5\n*E\n"})
/* loaded from: classes2.dex */
public final class d implements jql {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    public static final int c;

    @NotNull
    public static final List<String> d;

    @NotNull
    public static final List<String> e;

    @NotNull
    public static final List<String> f;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final File slotImgDir;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010 \n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\u001bR\u0014\u0010 \u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u001bR\u0014\u0010!\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b!\u0010\u001bR\u0014\u0010\"\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010\u001bR\u0014\u0010#\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b#\u0010\u001bR\u0014\u0010$\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010\u001bR\u0014\u0010%\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010\u001bR\u0014\u0010&\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010\u001bR\u0014\u0010'\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b'\u0010\u001bR\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00060(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00060(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010*R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00060(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010*¨\u0006-"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/d$a;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/s98;", "mode", "", "c", "(Lcom/oplus/aiunit/vision/s98;)Ljava/lang/String;", "", "dofEnabled", "strokeEnabled", "cutoutEnabled", "d", "(ZZZ)Lcom/oplus/aiunit/vision/s98;", "slotKey", "e", "(Ljava/lang/String;)Ljava/lang/String;", Constant.SOURCE_PATH, "templateSaveDirPath", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "slotImgPath", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/d;", "b", "(Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/d;", "MASK_FILE_NAME", "Ljava/lang/String;", "DEFERRED_CONTOURS_FILE_NAME", "COVER_MASK_FILE_NAME", "COVER_FRAME_FILE_NAME", "COVER_STROKE_META_FILE_NAME", "COVER_PROBE_FAILED_FILE_NAME", "BLACK_SOURCE_VIDEO_FILE_NAME", "STROKE_MASK_OUTPUT_FILE_NAME", "STROKE_COVER_OUTPUT_FILE_NAME", "FUSED_DEPTH_FILE_NAME", "FUSED_OUTLINE_FILE_NAME", "FUSED_DEPTH_OUTLINE_FILE_NAME", "SLOT_FUSED_PREFIX", "", "COVER_ARTIFACT_NAMES", "Ljava/util/List;", "STILL_ARTIFACT_NAMES", "DERIVED_ARTIFACT_NAMES", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nVideoStrokeSlotArtifacts.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoStrokeSlotArtifacts.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoStrokeSlotArtifacts$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,275:1\n1#2:276\n*E\n"})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.d$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String a(@NotNull String sourcePath, @Nullable String templateSaveDirPath, @NotNull String slotKey) {
            Intrinsics.checkNotNullParameter(sourcePath, "sourcePath");
            Intrinsics.checkNotNullParameter(slotKey, "slotKey");
            File file = new File(sourcePath);
            if (templateSaveDirPath == null || StringsKt.isBlank(templateSaveDirPath)) {
                templateSaveDirPath = null;
            }
            if (templateSaveDirPath == null) {
                return sourcePath;
            }
            File file2 = new File(templateSaveDirPath, e(slotKey));
            if (!Intrinsics.areEqual(file.getAbsolutePath(), file2.getAbsolutePath())) {
                File parentFile = file2.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                FilesKt.copyTo$default(file, file2, true, 0, 4, null);
            }
            String absolutePath = file2.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            return absolutePath;
        }

        @Nullable
        public final d b(@Nullable String slotImgPath) {
            if (slotImgPath == null) {
                return null;
            }
            if (StringsKt.isBlank(slotImgPath)) {
                slotImgPath = null;
            }
            if (slotImgPath != null) {
                return new d(new File(slotImgPath));
            }
            return null;
        }

        @NotNull
        public final String c(@NotNull s98 mode) {
            Intrinsics.checkNotNullParameter(mode, "mode");
            if (Intrinsics.areEqual(mode, s98.c.c)) {
                return "fused_depth.mp4";
            }
            if (Intrinsics.areEqual(mode, s98.d.c)) {
                return "fused_outline.mp4";
            }
            if (Intrinsics.areEqual(mode, s98.b.c)) {
                return "fused_depth_outline.mp4";
            }
            if (Intrinsics.areEqual(mode, s98.e.c)) {
                return "fused_video.mp4";
            }
            throw new NoWhenBranchMatchedException();
        }

        @Nullable
        public final s98 d(boolean dofEnabled, boolean strokeEnabled, boolean cutoutEnabled) {
            boolean z = dofEnabled || cutoutEnabled;
            if (z && strokeEnabled) {
                return s98.b.c;
            }
            if (strokeEnabled) {
                return s98.d.c;
            }
            if (z) {
                return s98.c.c;
            }
            return null;
        }

        @NotNull
        public final String e(@NotNull String slotKey) {
            Intrinsics.checkNotNullParameter(slotKey, "slotKey");
            return "template_fused_video_" + slotKey + ".mp4";
        }

        public Companion() {
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        c = 8;
        d = CollectionsKt.listOf((Object[]) new String[]{"cover_frame.jpg", "cover_mask.png", "cover_stroke_meta.json", "cover_probe_failed"});
        List<String> listListOf = CollectionsKt.listOf((Object[]) new String[]{"stroke_cover.png", "template_matting_fg.png", "template_matting_outline.png"});
        e = listListOf;
        List listPlus = CollectionsKt.plus((Collection) CollectionsKt.listOf((Object[]) new String[]{"mask_video.mp4", "stroke_mask_video.mp4", "black_source_video.mp4", "stroke_deferred_contours.json"}), (Iterable) listListOf);
        s98.Companion companion2 = s98.INSTANCE;
        f = CollectionsKt.plus((Collection<? extends String>) CollectionsKt.plus((Collection) listPlus, (Iterable) CollectionsKt.listOf(companion.c(s98.c.c), companion.c(s98.d.c), companion.c(s98.b.c))), companion.c(s98.e.c));
    }

    public d(@NotNull File slotImgDir) {
        Intrinsics.checkNotNullParameter(slotImgDir, "slotImgDir");
        this.slotImgDir = slotImgDir;
        slotImgDir.mkdirs();
    }

    @Nullable
    public String A() {
        File fileL = l();
        if (!fileL.isFile() || fileL.length() <= 0) {
            fileL = null;
        }
        if (fileL != null) {
            return fileL.getAbsolutePath();
        }
        return null;
    }

    @Nullable
    public String B() {
        File fileM = m();
        if (!fileM.isFile() || fileM.length() <= 0) {
            fileM = null;
        }
        if (fileM != null) {
            return fileM.getAbsolutePath();
        }
        return null;
    }

    public final boolean C() {
        File fileN = n();
        if (!fileN.isFile() || fileN.length() <= 0) {
            fileN = null;
        }
        return fileN != null;
    }

    @Nullable
    public String D() {
        File fileH = h();
        if (!fileH.isFile() || fileH.length() <= 0) {
            fileH = null;
        }
        if (fileH != null) {
            return fileH.getAbsolutePath();
        }
        return null;
    }

    @Nullable
    public String E() {
        return z(j());
    }

    @Nullable
    public final String F() {
        File fileJ = J();
        if (!fileJ.isFile() || fileJ.length() <= 0) {
            fileJ = null;
        }
        if (fileJ != null) {
            return fileJ.getAbsolutePath();
        }
        return null;
    }

    public final void G() {
        o(CollectionsKt.listOf("cover_probe_failed"));
    }

    public final File H(String videoUri) {
        if (videoUri == null) {
            return null;
        }
        if (StringsKt.isBlank(videoUri)) {
            videoUri = null;
        }
        if (videoUri == null) {
            return null;
        }
        if (StringsKt.startsWith$default(videoUri, "file://", false, 2, (Object) null)) {
            videoUri = Uri.parse(videoUri).getPath();
        }
        if (videoUri == null) {
            return null;
        }
        if (StringsKt.isBlank(videoUri)) {
            videoUri = null;
        }
        if (videoUri != null) {
            return new File(videoUri);
        }
        return null;
    }

    @NotNull
    public final File I(@NotNull String slotKey) {
        Intrinsics.checkNotNullParameter(slotKey, "slotKey");
        return new File(this.slotImgDir, INSTANCE.e(slotKey));
    }

    @NotNull
    public final File J() {
        return new File(this.slotImgDir, "stroke_cover.png");
    }

    @NotNull
    public final File K() {
        return new File(this.slotImgDir, "stroke_mask_video.mp4");
    }

    @Override // com.oplus.aiunit.vision.jql
    public void a(@NotNull File sourceFile) {
        Intrinsics.checkNotNullParameter(sourceFile, "sourceFile");
        t(m(), sourceFile);
    }

    @Override // com.oplus.aiunit.vision.jql
    public void b(@NotNull File sourceFile) {
        Intrinsics.checkNotNullParameter(sourceFile, "sourceFile");
        t(h(), sourceFile);
    }

    @Override // com.oplus.aiunit.vision.jql
    public void c(@NotNull File sourceFile) {
        Intrinsics.checkNotNullParameter(sourceFile, "sourceFile");
        t(l(), sourceFile);
    }

    @Override // com.oplus.aiunit.vision.jql
    public boolean d() {
        return (E() == null || g() == null) ? false : true;
    }

    @Override // com.oplus.aiunit.vision.jql
    @NotNull
    public File e() {
        return new File(this.slotImgDir, "stroke_deferred_contours.json");
    }

    @Override // com.oplus.aiunit.vision.jql
    public void f(@NotNull File outputFile) {
        Intrinsics.checkNotNullParameter(outputFile, "outputFile");
        t(j(), outputFile);
    }

    @Override // com.oplus.aiunit.vision.jql
    @Nullable
    public String g() {
        File fileE = e();
        if (!fileE.isFile() || fileE.length() <= 0) {
            fileE = null;
        }
        if (fileE != null) {
            return fileE.getAbsolutePath();
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.jql
    @NotNull
    public File h() {
        return new File(this.slotImgDir, "cover_stroke_meta.json");
    }

    @Override // com.oplus.aiunit.vision.jql
    @NotNull
    public File i() {
        return new File(this.slotImgDir, "black_source_video.mp4");
    }

    @Override // com.oplus.aiunit.vision.jql
    @NotNull
    public File j() {
        return new File(this.slotImgDir, "mask_video.mp4");
    }

    public final void k(boolean coop, @Nullable File coverFile) {
        if (coop) {
            w();
        } else {
            u();
        }
        if (coverFile != null) {
            c(coverFile);
        }
    }

    @NotNull
    public File l() {
        return new File(this.slotImgDir, "cover_frame.jpg");
    }

    @NotNull
    public File m() {
        return new File(this.slotImgDir, "cover_mask.png");
    }

    public final File n() {
        return new File(this.slotImgDir, "cover_probe_failed");
    }

    public final void o(Collection<String> names) {
        Iterator<T> it = names.iterator();
        while (it.hasNext()) {
            new File(this.slotImgDir, (String) it.next()).delete();
        }
    }

    public final void p() {
        File[] fileArrListFiles = this.slotImgDir.listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (file.isFile()) {
                    String name = file.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (y(name)) {
                        file.delete();
                    }
                }
            }
        }
    }

    @NotNull
    public final File q(@NotNull s98 mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        return new File(this.slotImgDir, INSTANCE.c(mode));
    }

    public final boolean r() {
        return E() != null;
    }

    public final void s() {
        File fileN = n();
        File parentFile = fileN.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        FilesKt.writeText$default(fileN, "1", null, 2, null);
    }

    public final void t(File dest, File sourceFile) {
        File parentFile = dest.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        if (Intrinsics.areEqual(sourceFile.getAbsolutePath(), dest.getAbsolutePath())) {
            return;
        }
        FilesKt.copyTo$default(sourceFile, dest, true, 0, 4, null);
    }

    public final void u() {
        o(d);
        v();
    }

    public final void v() {
        o(f);
        p();
    }

    public final void w() {
        o(e);
    }

    public final boolean x(@Nullable String videoUri) {
        File fileH = H(videoUri);
        if (fileH != null && fileH.isFile() && fileH.length() > 0) {
            File fileL = l();
            return !fileL.isFile() || fileL.length() <= 0 || fileH.lastModified() > fileL.lastModified();
        }
        return true;
    }

    public final boolean y(String str) {
        return StringsKt.startsWith(str, "template_fused_video_", true) && StringsKt.endsWith(str, ".mp4", true);
    }

    public final String z(File file) {
        if (!file.isFile() || file.length() < 512) {
            return null;
        }
        return file.getAbsolutePath();
    }
}
