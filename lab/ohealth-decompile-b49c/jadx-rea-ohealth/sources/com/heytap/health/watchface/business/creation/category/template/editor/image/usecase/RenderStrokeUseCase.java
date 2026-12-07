package com.heytap.health.watchface.business.creation.category.template.editor.image.usecase;

import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Point;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.health.watchface.business.creation.category.template.editor.image.datasource.GalleryStrokeDataSource;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.in1;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.nsh;
import com.oplus.aiunit.vision.yr6;
import com.oplus.gallery.openapi.stroke.ExtContourPoint;
import com.oplus.gallery.openapi.stroke.ExtContourSubject;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 12\u00020\u0001:\u00021/B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JN\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0018\u00010\f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0086@¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u0017H\u0002¢\u0006\u0004\b \u0010!J?\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\f2\u0014\u0010\"\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0018\u00010\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010#\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010'\u001a\b\u0012\u0004\u0012\u00020$0\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b'\u0010(J\u001f\u0010)\u001a\b\u0012\u0004\u0012\u00020$0\f2\b\u0010#\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b)\u0010*J\u001d\u0010-\u001a\u00020,2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020$0\fH\u0002¢\u0006\u0004\b-\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100¨\u00062"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/RenderStrokeUseCase;", "", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/datasource/GalleryStrokeDataSource;", "dataSource", "<init>", "(Lcom/heytap/health/watchface/business/creation/category/template/editor/image/datasource/GalleryStrokeDataSource;)V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;", Constants.EXTRA_PARAMS, "Lcom/oplus/aiunit/vision/nsh;", "fileStore", "", "", "contourPoints", "Landroid/graphics/Path;", "contourPath", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/RenderStrokeUseCase$b;", "g", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;Lcom/oplus/aiunit/vision/nsh;Ljava/util/List;Landroid/graphics/Path;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", CmcdData.STREAM_TYPE_LIVE, "()V", "", "path", "Landroid/graphics/Bitmap;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "mattedImagePath", "mattedBitmap", "outputDirPath", "Ljava/io/File;", "n", "(Ljava/lang/String;Landroid/graphics/Bitmap;Ljava/lang/String;)Ljava/io/File;", "memoryPoints", "maskPath", "Landroid/graphics/Point;", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/util/List;Landroid/graphics/Path;Ljava/lang/String;)Ljava/util/List;", "j", "(Landroid/graphics/Path;)Ljava/util/List;", "k", "(Ljava/lang/String;)Ljava/util/List;", "absolutePoints", "Lcom/oplus/gallery/openapi/stroke/ExtContourSubject;", "f", "(Ljava/util/List;)Lcom/oplus/gallery/openapi/stroke/ExtContourSubject;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/datasource/GalleryStrokeDataSource;", "b", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRenderStrokeUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenderStrokeUseCase.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/RenderStrokeUseCase\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,247:1\n1#2:248\n1#2:259\n1#2:272\n1617#3,9:249\n1869#3:258\n1870#3:260\n1626#3:261\n1617#3,9:262\n1869#3:271\n1870#3:273\n1626#3:274\n1869#3,2:275\n1563#3:277\n1634#3,3:278\n*S KotlinDebug\n*F\n+ 1 RenderStrokeUseCase.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/RenderStrokeUseCase\n*L\n170#1:259\n204#1:272\n170#1:249,9\n170#1:258\n170#1:260\n170#1:261\n204#1:262,9\n204#1:271\n204#1:273\n204#1:274\n223#1:275,2\n231#1:277\n231#1:278,3\n*E\n"})
/* loaded from: classes2.dex */
public final class RenderStrokeUseCase {
    public static final int c = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final GalleryStrokeDataSource dataSource;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/RenderStrokeUseCase$b;", "", "Landroid/graphics/Bitmap;", "bitmap", "", "persistedPath", "<init>", "(Landroid/graphics/Bitmap;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "b", "Ljava/lang/String;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.RenderStrokeUseCase$b, reason: from toString */
    public static final /* data */ class Result {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Bitmap bitmap;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String persistedPath;

        public Result(@NotNull Bitmap bitmap, @NotNull String persistedPath) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            Intrinsics.checkNotNullParameter(persistedPath, "persistedPath");
            this.bitmap = bitmap;
            this.persistedPath = persistedPath;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getPersistedPath() {
            return this.persistedPath;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return Intrinsics.areEqual(this.bitmap, result.bitmap) && Intrinsics.areEqual(this.persistedPath, result.persistedPath);
        }

        public int hashCode() {
            return (this.bitmap.hashCode() * 31) + this.persistedPath.hashCode();
        }

        @NotNull
        public String toString() {
            return "Result(bitmap=" + this.bitmap + ", persistedPath=" + this.persistedPath + ")";
        }
    }

    public RenderStrokeUseCase(@NotNull GalleryStrokeDataSource dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        this.dataSource = dataSource;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object h(RenderStrokeUseCase renderStrokeUseCase, TemplateImageItem templateImageItem, StrokeParams strokeParams, nsh nshVar, List list, Path path, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            list = null;
        }
        if ((i & 16) != 0) {
            path = null;
        }
        return renderStrokeUseCase.g(templateImageItem, strokeParams, nshVar, list, path, continuation);
    }

    public final ExtContourSubject f(List<? extends Point> absolutePoints) {
        List<? extends Point> list = absolutePoints;
        int i = Integer.MAX_VALUE;
        int i2 = Integer.MAX_VALUE;
        int i3 = Integer.MIN_VALUE;
        int i4 = Integer.MIN_VALUE;
        for (Point point : list) {
            int i5 = point.x;
            int i6 = point.y;
            if (i5 < i) {
                i = i5;
            }
            if (i6 < i2) {
                i2 = i6;
            }
            if (i5 > i3) {
                i3 = i5;
            }
            if (i6 > i4) {
                i4 = i6;
            }
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Point point2 : list) {
            arrayList.add(new ExtContourPoint(point2.x - i, point2.y - i2));
        }
        return new ExtContourSubject(i, i2, i3, i4, arrayList, 0, 32, null);
    }

    @Nullable
    public final Object g(@NotNull TemplateImageItem templateImageItem, @NotNull StrokeParams strokeParams, @NotNull nsh nshVar, @Nullable List<? extends List<Integer>> list, @Nullable Path path, @NotNull Continuation<? super Result> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new RenderStrokeUseCase$invoke$2(strokeParams, templateImageItem, path, this, nshVar, list, null), continuation);
    }

    public final Bitmap i(String path) {
        if (path == null || StringsKt.isBlank(path)) {
            return null;
        }
        File file = new File(path);
        if (file.exists()) {
            return in1.u(file.getAbsolutePath());
        }
        return null;
    }

    public final List<Point> j(Path path) {
        if (path == null || path.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float length = pathMeasure.getLength();
        if (length <= 0.0f) {
            return CollectionsKt.emptyList();
        }
        float fMax = Math.max(1.0f, length / 500.0f);
        ArrayList arrayList = new ArrayList();
        float[] fArr = new float[2];
        for (float f = 0.0f; f <= length; f += fMax) {
            if (pathMeasure.getPosTan(f, fArr, null)) {
                arrayList.add(new Point((int) fArr[0], (int) fArr[1]));
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<Point> k(String maskPath) {
        Object objM4889constructorimpl;
        Integer intOrNull;
        Point point;
        if (maskPath == null || StringsKt.isBlank(maskPath)) {
            return CollectionsKt.emptyList();
        }
        File file = new File(maskPath);
        if (!file.exists()) {
            return CollectionsKt.emptyList();
        }
        try {
            Result.Companion companion = kotlin.Result.INSTANCE;
            List lines$default = FilesKt.readLines$default(file, null, 1, null);
            ArrayList arrayList = new ArrayList();
            Iterator it = lines$default.iterator();
            while (it.hasNext()) {
                List listSplit$default = StringsKt.split$default((CharSequence) it.next(), new char[]{AbstractJsonLexerKt.COMMA}, false, 0, 6, (Object) null);
                if (listSplit$default.size() >= 3 && (intOrNull = StringsKt.toIntOrNull((String) listSplit$default.get(1))) != null) {
                    int iIntValue = intOrNull.intValue();
                    Integer intOrNull2 = StringsKt.toIntOrNull((String) listSplit$default.get(2));
                    point = intOrNull2 != null ? new Point(iIntValue, intOrNull2.intValue()) : null;
                }
                if (point != null) {
                    arrayList.add(point);
                }
            }
            objM4889constructorimpl = kotlin.Result.m4889constructorimpl(arrayList);
        } catch (Throwable th) {
            Result.Companion companion2 = kotlin.Result.INSTANCE;
            objM4889constructorimpl = kotlin.Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = kotlin.Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            yr6.a.f("RenderStrokeUseCase", "readMaskPoints failed path=" + maskPath + " err=" + thM4892exceptionOrNullimpl.getMessage());
            objM4889constructorimpl = CollectionsKt.emptyList();
        }
        return (List) objM4889constructorimpl;
    }

    public final void l() {
        this.dataSource.k();
    }

    public final List<Point> m(List<? extends List<Integer>> memoryPoints, Path contourPath, String maskPath) {
        List<Point> listEmptyList = null;
        if (memoryPoints != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = memoryPoints.iterator();
            while (it.hasNext()) {
                List list = (List) it.next();
                Point point = list.size() < 2 ? null : new Point(((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue());
                if (point != null) {
                    arrayList.add(point);
                }
            }
            listEmptyList = arrayList;
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        if (!listEmptyList.isEmpty()) {
            return listEmptyList;
        }
        List<Point> listJ = j(contourPath);
        return !listJ.isEmpty() ? listJ : k(maskPath);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final File n(String mattedImagePath, Bitmap mattedBitmap, String outputDirPath) {
        File file;
        Object objM4889constructorimpl;
        if (mattedImagePath == null) {
            file = null;
        } else {
            if (StringsKt.isBlank(mattedImagePath)) {
                mattedImagePath = null;
            }
            if (mattedImagePath != null) {
                file = new File(mattedImagePath);
            }
        }
        if (file != null && file.exists()) {
            return file;
        }
        try {
            Result.Companion companion = kotlin.Result.INSTANCE;
            File file2 = new File(outputDirPath);
            if (!file2.exists()) {
                file2.mkdirs();
            }
            File file3 = new File(file2, "template_matting_fg.png");
            in1.L(mattedBitmap, file3.getAbsolutePath());
            objM4889constructorimpl = kotlin.Result.m4889constructorimpl(file3);
        } catch (Throwable th) {
            Result.Companion companion2 = kotlin.Result.INSTANCE;
            objM4889constructorimpl = kotlin.Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        return (File) (kotlin.Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
    }

    public /* synthetic */ RenderStrokeUseCase(GalleryStrokeDataSource galleryStrokeDataSource, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            Application applicationB = jf8.b();
            Intrinsics.checkNotNullExpressionValue(applicationB, "getApplication(...)");
            galleryStrokeDataSource = new GalleryStrokeDataSource(applicationB);
        }
        this(galleryStrokeDataSource);
    }
}
