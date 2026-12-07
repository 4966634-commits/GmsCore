package com.heytap.health.watchface.business.creation.category.template.editor.image.repository;

import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Path;
import android.graphics.PointF;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.health.watchface.business.creation.category.template.editor.image.datasource.MattingContourDataSource;
import com.heytap.health.watchface.business.creation.category.template.editor.image.repository.ImageContourRepository;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.DetectRequest;
import com.oplus.aiunit.vision.DetectResult;
import com.oplus.aiunit.vision.d74;
import com.oplus.aiunit.vision.in1;
import com.oplus.aiunit.vision.osh;
import com.oplus.aiunit.vision.q1a;
import com.oplus.aiunit.vision.yr6;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 -2\u00020\u0001:\u0001&B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\"\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u0012\u0010\u0013J\"\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u0014\u0010\u0013J\"\u0010\u0015\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u0015\u0010\u0013J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u001b\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ1\u0010 \u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u00102\b\u0010\u001f\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b \u0010!J\u001b\u0010#\u001a\u0004\u0018\u00010\u00102\b\u0010\"\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b#\u0010$R\u0014\u0010(\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006."}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/image/repository/ImageContourRepository;", "", "Landroid/app/Application;", zzfjs.zzaA, "<init>", "(Landroid/app/Application;)V", "", "maskPath", "", "imageWidth", "imageHeight", "Lcom/oplus/aiunit/vision/bp5;", TtmlNode.TAG_P, "(Ljava/lang/String;II)Lcom/oplus/aiunit/vision/bp5;", "Lcom/oplus/aiunit/vision/ap5;", "request", "Landroid/graphics/Bitmap;", TtmlNode.ATTR_TTS_ORIGIN, "k", "(Lcom/oplus/aiunit/vision/ap5;Landroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "q", CmcdData.STREAM_TYPE_LIVE, "", "j", "()V", "Lcom/oplus/aiunit/vision/q1a$b;", "hit", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/oplus/aiunit/vision/ap5;Landroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/q1a$b;)Lcom/oplus/aiunit/vision/bp5;", "contour", "dofBitmap", "personPath", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/ap5;Lcom/oplus/aiunit/vision/bp5;Landroid/graphics/Bitmap;Ljava/lang/String;)Lcom/oplus/aiunit/vision/bp5;", "path", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/datasource/MattingContourDataSource;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/datasource/MattingContourDataSource;", "cloudMattingDataSource", "Lcom/oplus/aiunit/vision/q1a;", "b", "Lcom/oplus/aiunit/vision/q1a;", "diskCache", "c", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImageContourRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageContourRepository.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/repository/ImageContourRepository\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,414:1\n1878#2,3:415\n1#3:418\n*S KotlinDebug\n*F\n+ 1 ImageContourRepository.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/repository/ImageContourRepository\n*L\n48#1:415,3\n*E\n"})
/* loaded from: classes2.dex */
public final class ImageContourRepository {
    public static final int d = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final MattingContourDataSource cloudMattingDataSource;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final q1a diskCache;

    public ImageContourRepository(@NotNull Application app) {
        Intrinsics.checkNotNullParameter(app, "app");
        this.cloudMattingDataSource = new MattingContourDataSource(app);
        this.diskCache = q1a.INSTANCE.c(app);
    }

    public static final Unit n(q1a.Hit bVar, File dest) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        FilesKt.copyTo$default(bVar.getMaskFile(), dest, true, 0, 4, null);
        return Unit.INSTANCE;
    }

    public static final Unit o(q1a.Hit bVar, File dest) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        FilesKt.copyTo$default(bVar.getPersonFile(), dest, true, 0, 4, null);
        return Unit.INSTANCE;
    }

    public final DetectResult h(DetectRequest request, DetectResult contour, Bitmap dofBitmap, String personPath) {
        TemplateImageItem item = request.getItem();
        String dofBitmapPath = personPath == null ? request.getItem().getDofBitmapPath() : personPath;
        String maskFilePath = contour.getMaskFilePath();
        if (maskFilePath == null) {
            maskFilePath = request.getItem().getDofMaskPath();
        }
        TemplateImageItem templateImageItemCopy$default = TemplateImageItem.copy$default(item, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, dofBitmapPath, maskFilePath, 0L, dofBitmap, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -45057, 3, null);
        boolean zIsSupportDofByMask = templateImageItemCopy$default.isSupportDofByMask();
        return new DetectResult(Boolean.valueOf(zIsSupportDofByMask), templateImageItemCopy$default.getBgMask() == null ? null : Boolean.TRUE, Boolean.TRUE, TemplateImageItem.copy$default(templateImageItemCopy$default, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, zIsSupportDofByMask, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -268435457, -1, 3, null), null, null, contour.getContourPath(), contour.getImageWidth(), contour.getImageHeight(), contour.g(), contour.getMaskFilePath(), dofBitmap, 48, null);
    }

    public final Bitmap i(String path) {
        Object objM4889constructorimpl;
        if (path == null) {
            return null;
        }
        if (StringsKt.isBlank(path)) {
            path = null;
        }
        if (path == null || !new File(path).isFile()) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(path);
            objM4889constructorimpl = Result.m4889constructorimpl(bitmapDecodeFile != null ? in1.r(bitmapDecodeFile) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        return (Bitmap) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
    }

    public final void j() {
        this.cloudMattingDataSource.o();
    }

    @Nullable
    public final Object k(@NotNull DetectRequest detectRequest, @NotNull Bitmap bitmap, @NotNull Continuation<? super DetectResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new ImageContourRepository$resolve$2(detectRequest, this, bitmap, null), continuation);
    }

    @Nullable
    public final Object l(@NotNull DetectRequest detectRequest, @NotNull Bitmap bitmap, @NotNull Continuation<? super DetectResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new ImageContourRepository$resolveLocalDof$2(detectRequest, this, bitmap, null), continuation);
    }

    public final DetectResult m(DetectRequest request, Bitmap origin, final q1a.Hit hit) {
        Object objM4889constructorimpl;
        Object objM4889constructorimpl2;
        Bitmap bitmapI;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(osh.b(request.getFileStore(), "template_matting_mask.txt", new Function1() { // from class: com.oplus.aiunit.vision.k0a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ImageContourRepository.n(hit, (File) obj);
                }
            }).getAbsolutePath());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = null;
        }
        String str = (String) objM4889constructorimpl;
        try {
            objM4889constructorimpl2 = Result.m4889constructorimpl(osh.b(request.getFileStore(), "template_matting_fg.png", new Function1() { // from class: com.oplus.aiunit.vision.l0a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ImageContourRepository.o(hit, (File) obj);
                }
            }).getAbsolutePath());
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.INSTANCE;
            objM4889constructorimpl2 = Result.m4889constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl2)) {
            objM4889constructorimpl2 = null;
        }
        String str2 = (String) objM4889constructorimpl2;
        if (str == null || StringsKt.isBlank(str) || str2 == null || StringsKt.isBlank(str2)) {
            yr6.a.f("ImageContourRepository", "restoreFromDiskLru copy failed");
            return null;
        }
        DetectResult detectResultP = p(str, origin.getWidth(), origin.getHeight());
        if (detectResultP == null || (bitmapI = i(str2)) == null) {
            return null;
        }
        if (bitmapI.getWidth() == origin.getWidth() && bitmapI.getHeight() == origin.getHeight()) {
            return h(request, detectResultP, bitmapI, str2);
        }
        yr6.a.f("ImageContourRepository", "restoreFromDiskLru size mismatch after copy dof=" + bitmapI.getWidth() + "x" + bitmapI.getHeight() + " origin=" + origin.getWidth() + "x" + origin.getHeight());
        return null;
    }

    @Nullable
    public final DetectResult p(@NotNull String maskPath, int imageWidth, int imageHeight) {
        Intrinsics.checkNotNullParameter(maskPath, "maskPath");
        if (imageWidth <= 0 || imageHeight <= 0) {
            yr6.a.c("ImageContourRepository", "restoreFromMask invalid size " + imageWidth + "x" + imageHeight + " path=" + maskPath);
            return null;
        }
        List<PointF> listA = d74.a.a(maskPath);
        if (listA.isEmpty()) {
            yr6.a.c("ImageContourRepository", "restoreFromMask empty points path=" + maskPath + " size=" + imageWidth + "x" + imageHeight);
            return null;
        }
        Path path = new Path();
        int i = 0;
        for (Object obj : listA) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            PointF pointF = (PointF) obj;
            if (i == 0) {
                path.moveTo(pointF.x, pointF.y);
            } else {
                path.lineTo(pointF.x, pointF.y);
            }
            i = i2;
        }
        path.close();
        return new DetectResult(null, null, null, new TemplateImageItem(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -1, 3, null), null, null, path, imageWidth, imageHeight, null, maskPath, null, 2615, null);
    }

    @Nullable
    public final Object q(@NotNull DetectRequest detectRequest, @NotNull Bitmap bitmap, @NotNull Continuation<? super DetectResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new ImageContourRepository$restorePersisted$2(detectRequest, this, bitmap, null), continuation);
    }
}
