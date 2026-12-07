package com.heytap.health.watchface.business.creation.category.template.editor.video.usecase;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.StrokeParams;
import com.heytap.health.watchface.business.creation.category.template.editor.video.datasource.VideoGalleryStrokeDataSource;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.jql;
import com.oplus.aiunit.vision.nsh;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 #2\u00020\u0001:\u0002#!B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JB\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/RenderAnimatedStrokeUseCase;", "", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/datasource/VideoGalleryStrokeDataSource;", "dataSource", "<init>", "(Lcom/heytap/health/watchface/business/creation/category/template/editor/video/datasource/VideoGalleryStrokeDataSource;)V", "Landroid/content/Context;", "context", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;", Constants.EXTRA_PARAMS, "Lcom/oplus/aiunit/vision/nsh;", "fileStore", "", "videoKey", "Lcom/oplus/aiunit/vision/jql;", "artifacts", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/RenderAnimatedStrokeUseCase$b;", "e", "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;Lcom/oplus/aiunit/vision/nsh;Ljava/lang/String;Lcom/oplus/aiunit/vision/jql;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "f", "()V", "videoUri", "Landroid/net/Uri;", "g", "(Ljava/lang/String;)Landroid/net/Uri;", "uriString", "Ljava/io/File;", "dest", "d", "(Landroid/content/Context;Ljava/lang/String;Ljava/io/File;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/datasource/VideoGalleryStrokeDataSource;", "b", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRenderAnimatedStrokeUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenderAnimatedStrokeUseCase.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/RenderAnimatedStrokeUseCase\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,183:1\n1#2:184\n*E\n"})
/* loaded from: classes2.dex */
public final class RenderAnimatedStrokeUseCase {
    public static final int c = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final VideoGalleryStrokeDataSource dataSource;

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/RenderAnimatedStrokeUseCase$b;", "", "", "strokeMaskVideoPath", "strokeCoverImagePath", "strokeBlackSourceVideoPath", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "c", "b", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.RenderAnimatedStrokeUseCase$b, reason: from toString */
    public static final /* data */ class Result {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String strokeMaskVideoPath;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final String strokeCoverImagePath;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String strokeBlackSourceVideoPath;

        public Result(@NotNull String strokeMaskVideoPath, @Nullable String str, @NotNull String strokeBlackSourceVideoPath) {
            Intrinsics.checkNotNullParameter(strokeMaskVideoPath, "strokeMaskVideoPath");
            Intrinsics.checkNotNullParameter(strokeBlackSourceVideoPath, "strokeBlackSourceVideoPath");
            this.strokeMaskVideoPath = strokeMaskVideoPath;
            this.strokeCoverImagePath = str;
            this.strokeBlackSourceVideoPath = strokeBlackSourceVideoPath;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getStrokeBlackSourceVideoPath() {
            return this.strokeBlackSourceVideoPath;
        }

        @Nullable
        /* renamed from: b, reason: from getter */
        public final String getStrokeCoverImagePath() {
            return this.strokeCoverImagePath;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getStrokeMaskVideoPath() {
            return this.strokeMaskVideoPath;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return Intrinsics.areEqual(this.strokeMaskVideoPath, result.strokeMaskVideoPath) && Intrinsics.areEqual(this.strokeCoverImagePath, result.strokeCoverImagePath) && Intrinsics.areEqual(this.strokeBlackSourceVideoPath, result.strokeBlackSourceVideoPath);
        }

        public int hashCode() {
            int iHashCode = this.strokeMaskVideoPath.hashCode() * 31;
            String str = this.strokeCoverImagePath;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.strokeBlackSourceVideoPath.hashCode();
        }

        @NotNull
        public String toString() {
            return "Result(strokeMaskVideoPath=" + this.strokeMaskVideoPath + ", strokeCoverImagePath=" + this.strokeCoverImagePath + ", strokeBlackSourceVideoPath=" + this.strokeBlackSourceVideoPath + ")";
        }
    }

    public RenderAnimatedStrokeUseCase(@NotNull VideoGalleryStrokeDataSource dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        this.dataSource = dataSource;
    }

    public final void d(Context context, String uriString, File dest) throws FileNotFoundException {
        File parentFile = dest.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(Uri.parse(uriString));
        if (inputStreamOpenInputStream == null) {
            throw new IllegalStateException(("cannot open gallery output uri=" + uriString).toString());
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(dest);
            try {
                ByteStreamsKt.copyTo$default(inputStreamOpenInputStream, fileOutputStream, 0, 2, null);
                CloseableKt.closeFinally(fileOutputStream, null);
                CloseableKt.closeFinally(inputStreamOpenInputStream, null);
                if (!dest.isFile() || dest.length() <= 0) {
                    throw new IllegalStateException(("gallery output empty dest=" + dest.getAbsolutePath()).toString());
                }
            } finally {
            }
        } finally {
        }
    }

    @Nullable
    public final Object e(@NotNull Context context, @NotNull TemplateImageItem templateImageItem, @NotNull StrokeParams strokeParams, @NotNull nsh nshVar, @NotNull String str, @NotNull jql jqlVar, @NotNull Continuation<? super Result> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new RenderAnimatedStrokeUseCase$invoke$2(templateImageItem, strokeParams, jqlVar, context, this, nshVar, str, null), continuation);
    }

    public final void f() {
        this.dataSource.k();
    }

    public final Uri g(String videoUri) {
        if (StringsKt.startsWith$default(videoUri, "content://", false, 2, (Object) null) || StringsKt.startsWith$default(videoUri, "file://", false, 2, (Object) null)) {
            Uri uri = Uri.parse(videoUri);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            return uri;
        }
        Uri uriFromFile = Uri.fromFile(new File(videoUri));
        Intrinsics.checkNotNullExpressionValue(uriFromFile, "fromFile(...)");
        return uriFromFile;
    }

    public /* synthetic */ RenderAnimatedStrokeUseCase(VideoGalleryStrokeDataSource videoGalleryStrokeDataSource, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            Application applicationB = jf8.b();
            Intrinsics.checkNotNullExpressionValue(applicationB, "getApplication(...)");
            videoGalleryStrokeDataSource = new VideoGalleryStrokeDataSource(applicationB);
        }
        this(videoGalleryStrokeDataSource);
    }
}
