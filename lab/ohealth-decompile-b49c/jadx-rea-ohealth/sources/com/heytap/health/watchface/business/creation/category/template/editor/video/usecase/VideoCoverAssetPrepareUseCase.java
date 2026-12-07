package com.heytap.health.watchface.business.creation.category.template.editor.video.usecase;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.watchface.business.creation.category.template.editor.action.CloudProbeResult;
import com.heytap.health.watchface.business.creation.category.template.editor.io.VideoEditDraftIo;
import com.heytap.health.watchface.business.creation.category.template.editor.video.session.VideoEditSessionHelper;
import com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoCoverAssetPrepareUseCase;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.ceo;
import com.oplus.aiunit.vision.feo;
import com.oplus.aiunit.vision.in1;
import com.oplus.aiunit.vision.ln1;
import com.oplus.aiunit.vision.nsh;
import com.oplus.aiunit.vision.osh;
import com.oplus.aiunit.vision.yr6;
import java.io.File;
import java.io.FileOutputStream;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u000231B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u000f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010\u001f\u001a\u0004\u0018\u00010\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010$\u001a\u00020#2\u0006\u0010!\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\u0019H\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010(\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010+\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010*\u001a\u00020\u0019H\u0002¢\u0006\u0004\b+\u0010,J'\u0010-\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u001c2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b/\u00100R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00065"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoCoverAssetPrepareUseCase;", "", "Landroid/content/Context;", "context", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoCoverMattingProbeUseCase;", "coverMattingProbeUseCase", "<init>", "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoCoverMattingProbeUseCase;)V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "template", "Lcom/oplus/aiunit/vision/nsh;", "fileStore", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoCoverAssetPrepareUseCase$b;", "q", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/nsh;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/nsh;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/d;", "artifacts", "o", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/d;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "", "coverPath", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "Ljava/io/File;", "coverFile", "videoUri", "", "c", "(Ljava/io/File;Ljava/lang/String;)V", CmcdData.STREAMING_FORMAT_SS, "(Ljava/lang/String;)Ljava/io/File;", "src", "dest", "", TtmlNode.TAG_P, "(Ljava/io/File;Ljava/io/File;)Z", "Landroid/graphics/Bitmap;", "bitmap", "r", "(Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/d;Landroid/graphics/Bitmap;)Ljava/io/File;", "file", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/io/File;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "k", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/d;Lcom/oplus/aiunit/vision/nsh;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/oplus/aiunit/vision/nsh;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "b", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoCoverMattingProbeUseCase;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVideoCoverAssetPrepareUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoCoverAssetPrepareUseCase.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoCoverAssetPrepareUseCase\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,339:1\n1#2:340\n*E\n"})
/* loaded from: classes2.dex */
public final class VideoCoverAssetPrepareUseCase {
    public static final int d = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final VideoCoverMattingProbeUseCase coverMattingProbeUseCase;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoCoverAssetPrepareUseCase$b;", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "templateItem", "Lcom/heytap/health/watchface/business/creation/category/template/editor/action/CloudProbeResult;", "cloudProbeResult", "<init>", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/editor/action/CloudProbeResult;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/editor/action/CloudProbeResult;)Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoCoverAssetPrepareUseCase$b;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "c", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "b", "Lcom/heytap/health/watchface/business/creation/category/template/editor/action/CloudProbeResult;", "getCloudProbeResult", "()Lcom/heytap/health/watchface/business/creation/category/template/editor/action/CloudProbeResult;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoCoverAssetPrepareUseCase$b, reason: from toString */
    public static final /* data */ class Result {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final TemplateImageItem templateItem;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CloudProbeResult cloudProbeResult;

        public Result(@NotNull TemplateImageItem templateItem, @NotNull CloudProbeResult cloudProbeResult) {
            Intrinsics.checkNotNullParameter(templateItem, "templateItem");
            Intrinsics.checkNotNullParameter(cloudProbeResult, "cloudProbeResult");
            this.templateItem = templateItem;
            this.cloudProbeResult = cloudProbeResult;
        }

        public static /* synthetic */ Result b(Result result, TemplateImageItem templateImageItem, CloudProbeResult cloudProbeResult, int i, Object obj) {
            if ((i & 1) != 0) {
                templateImageItem = result.templateItem;
            }
            if ((i & 2) != 0) {
                cloudProbeResult = result.cloudProbeResult;
            }
            return result.a(templateImageItem, cloudProbeResult);
        }

        @NotNull
        public final Result a(@NotNull TemplateImageItem templateItem, @NotNull CloudProbeResult cloudProbeResult) {
            Intrinsics.checkNotNullParameter(templateItem, "templateItem");
            Intrinsics.checkNotNullParameter(cloudProbeResult, "cloudProbeResult");
            return new Result(templateItem, cloudProbeResult);
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final TemplateImageItem getTemplateItem() {
            return this.templateItem;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return Intrinsics.areEqual(this.templateItem, result.templateItem) && this.cloudProbeResult == result.cloudProbeResult;
        }

        public int hashCode() {
            return (this.templateItem.hashCode() * 31) + this.cloudProbeResult.hashCode();
        }

        @NotNull
        public String toString() {
            return "Result(templateItem=" + this.templateItem + ", cloudProbeResult=" + this.cloudProbeResult + ")";
        }
    }

    public VideoCoverAssetPrepareUseCase(@NotNull Context context, @NotNull VideoCoverMattingProbeUseCase coverMattingProbeUseCase) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(coverMattingProbeUseCase, "coverMattingProbeUseCase");
        this.context = context;
        this.coverMattingProbeUseCase = coverMattingProbeUseCase;
    }

    public static final Unit l(Bitmap bitmap, File fgFile) throws Throwable {
        Intrinsics.checkNotNullParameter(fgFile, "fgFile");
        in1.L(bitmap, fgFile.getAbsolutePath());
        return Unit.INSTANCE;
    }

    public static final Unit n(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        if (file.isFile()) {
            file.delete();
        }
        return Unit.INSTANCE;
    }

    public final void c(File coverFile, String videoUri) {
        File fileS = s(videoUri);
        if (fileS == null || !fileS.isFile() || ceo.a(coverFile, fileS)) {
            return;
        }
        yr6.a.f("VideoCoverAssetPrepare", "accept cover mtime failed cover=" + coverFile.getAbsolutePath() + " video=" + fileS.getAbsolutePath());
    }

    public final TemplateImageItem h(TemplateImageItem template, String coverPath) {
        return Intrinsics.areEqual(template.getCover(), coverPath) ? template : TemplateImageItem.copy$default(template, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, coverPath, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -8388609, -1, 3, null);
    }

    public final TemplateImageItem i(TemplateImageItem template, File file) {
        Bitmap dofBitmap = template.getDofBitmap();
        if (dofBitmap != null) {
            if (dofBitmap.isRecycled() || dofBitmap.getWidth() <= 0 || dofBitmap.getHeight() <= 0) {
                dofBitmap = null;
            }
            if (dofBitmap != null) {
                return template;
            }
        }
        Bitmap bitmapB = ln1.b(file.getAbsolutePath());
        return bitmapB == null ? template : TemplateImageItem.copy$default(template, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, bitmapB, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -32769, 3, null);
    }

    @NotNull
    public final TemplateImageItem j(@NotNull TemplateImageItem template, @NotNull nsh fileStore) {
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(fileStore, "fileStore");
        String dofBitmapPath = template.getDofBitmapPath();
        File file = dofBitmapPath != null ? new File(dofBitmapPath) : null;
        if (file != null && file.isFile() && file.length() > 0) {
            return i(template, file);
        }
        d dVarB = d.INSTANCE.b(VideoEditDraftIo.a.c(fileStore));
        return (dVarB == null || dVarB.B() == null) ? template : k(template, dVarB, fileStore);
    }

    public final TemplateImageItem k(TemplateImageItem template, d artifacts, nsh fileStore) {
        Bitmap bitmapB;
        String strA = artifacts.A();
        if (strA != null && (bitmapB = ln1.b(strA)) != null) {
            try {
                final Bitmap bitmapA = feo.a.a(bitmapB, artifacts.B());
                if (bitmapA != null) {
                    TemplateImageItem templateImageItemCopy$default = TemplateImageItem.copy$default(template, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, osh.b(fileStore, "template_matting_fg.png", new Function1() { // from class: com.oplus.aiunit.vision.beo
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VideoCoverAssetPrepareUseCase.l(bitmapA, (File) obj);
                        }
                    }).getAbsolutePath(), null, 0L, bitmapA, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -36865, 3, null);
                    if (!bitmapB.isRecycled()) {
                        bitmapB.recycle();
                    }
                    return templateImageItemCopy$default;
                }
            } finally {
                if (!bitmapB.isRecycled()) {
                    bitmapB.recycle();
                }
            }
        }
        return template;
    }

    public final void m(nsh fileStore) {
        try {
            Result.Companion companion = kotlin.Result.INSTANCE;
            kotlin.Result.m4889constructorimpl(osh.b(fileStore, "template_matting_fg.png", new Function1() { // from class: com.oplus.aiunit.vision.aeo
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return VideoCoverAssetPrepareUseCase.n((File) obj);
                }
            }));
        } catch (Throwable th) {
            Result.Companion companion2 = kotlin.Result.INSTANCE;
            kotlin.Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final TemplateImageItem o(TemplateImageItem template, d artifacts) {
        String strA;
        String cover = template.getCover();
        if (cover != null) {
            if (StringsKt.isBlank(cover)) {
                cover = null;
            }
            if (cover != null) {
                File file = new File(cover);
                if (!file.isFile() || file.length() <= 0) {
                    file = null;
                }
                if (file != null) {
                    File fileL = artifacts.l();
                    if (p(file, fileL)) {
                        artifacts.c(fileL);
                        c(fileL, template.getSourceUri());
                        if (ln1.b(fileL.getAbsolutePath()) == null) {
                            return null;
                        }
                        String absolutePath = fileL.getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                        return h(template, absolutePath);
                    }
                }
            }
        }
        if (!artifacts.x(template.getSourceUri()) && (strA = artifacts.A()) != null) {
            c(new File(strA), template.getSourceUri());
            if (ln1.b(strA) == null) {
                return null;
            }
            return h(template, strA);
        }
        String sourceUri = template.getSourceUri();
        if (sourceUri != null) {
            if (StringsKt.isBlank(sourceUri)) {
                sourceUri = null;
            }
            if (sourceUri != null) {
                VideoEditSessionHelper videoEditSessionHelper = VideoEditSessionHelper.a;
                Context context = this.context;
                Uri uri = Uri.parse(sourceUri);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                Bitmap bitmapG = videoEditSessionHelper.g(context, uri);
                if (bitmapG == null) {
                    return null;
                }
                try {
                    artifacts.c(r(artifacts, bitmapG));
                    String strA2 = artifacts.A();
                    if (strA2 == null) {
                        return null;
                    }
                    if (ln1.b(strA2) == null) {
                        if (!bitmapG.isRecycled()) {
                            bitmapG.recycle();
                        }
                        return null;
                    }
                    TemplateImageItem templateImageItemH = h(template, strA2);
                    if (!bitmapG.isRecycled()) {
                        bitmapG.recycle();
                    }
                    return templateImageItemH;
                } finally {
                    if (!bitmapG.isRecycled()) {
                        bitmapG.recycle();
                    }
                }
            }
        }
        return null;
    }

    public final boolean p(File src, File dest) {
        return ceo.b(src, dest);
    }

    @Nullable
    public final Object q(@NotNull TemplateImageItem templateImageItem, @NotNull nsh nshVar, @NotNull Continuation<? super Result> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new VideoCoverAssetPrepareUseCase$prepareLocal$2(nshVar, templateImageItem, this, null), continuation);
    }

    public final File r(d artifacts, Bitmap bitmap) {
        File fileL = artifacts.l();
        File parentFile = fileL.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        FileOutputStream fileOutputStream = new FileOutputStream(fileL);
        try {
            bitmap.compress(Bitmap.CompressFormat.JPEG, 92, fileOutputStream);
            CloseableKt.closeFinally(fileOutputStream, null);
            return fileL;
        } finally {
        }
    }

    public final File s(String videoUri) {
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

    public /* synthetic */ VideoCoverAssetPrepareUseCase(Context context, VideoCoverMattingProbeUseCase videoCoverMattingProbeUseCase, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? new VideoCoverMattingProbeUseCase(context) : videoCoverMattingProbeUseCase);
    }
}
