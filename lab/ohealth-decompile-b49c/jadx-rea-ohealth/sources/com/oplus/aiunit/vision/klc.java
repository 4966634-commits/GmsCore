package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import java.io.File;
import java.io.FileOutputStream;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.UInt;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.text.UStringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\tJ\u001f\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0015\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u000fJ\u001f\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\rJ!\u0010\u001f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001f\u0010\r¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/vision/klc;", "", "<init>", "()V", "Ljava/io/File;", "cacheDir", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "j", "(Ljava/io/File;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Ljava/io/File;", "c", "", "f", "(Ljava/io/File;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Ljava/lang/String;", "", "fallbackSlotW", "fallbackSlotH", "e", "(Ljava/io/File;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;II)Ljava/lang/String;", "path", "sourceKey", "Lcom/heytap/health/watch/watchface/business/album/bean/ImageItem;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;Ljava/lang/String;)Lcom/heytap/health/watch/watchface/business/album/bean/ImageItem;", "g", "key", "d", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;)Ljava/lang/String;", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMultiSlotThumbnailResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiSlotThumbnailResolver.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/MultiSlotThumbnailResolver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,132:1\n1#2:133\n*E\n"})
/* loaded from: classes2.dex */
public final class klc {

    @NotNull
    public static final klc a = new klc();

    /* JADX WARN: Multi-variable type inference failed */
    public final String a(File cacheDir, TemplateImageItem item) {
        String strM4889constructorimpl;
        String strG = g(item);
        if (strG == null || StringsKt.isBlank(strG) || !new File(strG).exists()) {
            return null;
        }
        File fileC = c(cacheDir, item);
        if (fileC.exists() && fileC.length() > 0) {
            return fileC.getAbsolutePath();
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            FilesKt.copyTo$default(new File(strG), fileC, true, 0, 4, null);
            strM4889constructorimpl = Result.m4889constructorimpl(fileC.getAbsolutePath());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            strM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(strM4889constructorimpl);
        if (thM4892exceptionOrNullimpl == null) {
            strG = strM4889constructorimpl;
        } else {
            hnp.g("MultiSlotThumbnailResolver", "cacheEdited copy failed widgetId=" + item.getWidgetId() + ": " + thM4892exceptionOrNullimpl.getMessage());
        }
        return strG;
    }

    public final String b(File cacheDir, TemplateImageItem item) {
        Object objM4889constructorimpl;
        item.getSourceUri();
        File fileJ = j(cacheDir, item);
        if (fileJ.exists() && fileJ.length() > 0) {
            return fileJ.getAbsolutePath();
        }
        Bitmap origin = item.getOrigin();
        Object obj = null;
        if (origin == null && (origin = item.getMaskPath()) == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            FileOutputStream fileOutputStream = new FileOutputStream(fileJ);
            try {
                origin.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                CloseableKt.closeFinally(fileOutputStream, null);
                objM4889constructorimpl = Result.m4889constructorimpl(fileJ.getAbsolutePath());
            } finally {
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl == null) {
            obj = objM4889constructorimpl;
        } else {
            hnp.g("MultiSlotThumbnailResolver", "compressOrigin failed widgetId=" + item.getWidgetId() + ": " + thM4892exceptionOrNullimpl.getMessage());
        }
        return (String) obj;
    }

    @NotNull
    public final File c(@NotNull File cacheDir, @NotNull TemplateImageItem item) {
        Intrinsics.checkNotNullParameter(cacheDir, "cacheDir");
        Intrinsics.checkNotNullParameter(item, "item");
        String sourceUri = item.getSourceUri();
        if (sourceUri == null) {
            sourceUri = "";
        }
        return new File(cacheDir, "template_multi_thumb_" + UStringsKt.m6201toStringV7xB4Y4(UInt.m4984constructorimpl(d(item, sourceUri).hashCode()), 16) + ".png");
    }

    public final String d(TemplateImageItem item, String key) {
        String widgetId = item.getWidgetId();
        String str = widgetId == null ? "" : widgetId;
        String strValueOf = String.valueOf(item.getEditVersion());
        String fgPath = item.getFgPath();
        String str2 = fgPath == null ? "" : fgPath;
        String userImagePath = item.getUserImagePath();
        return CollectionsKt.joinToString$default(CollectionsKt.listOf((Object[]) new String[]{str, key, strValueOf, str2, userImagePath == null ? "" : userImagePath, String.valueOf(item.getDofEnabled())}), "|", null, null, 0, null, null, 62, null);
    }

    @Nullable
    public final String e(@NotNull File cacheDir, @NotNull TemplateImageItem item, int fallbackSlotW, int fallbackSlotH) {
        Intrinsics.checkNotNullParameter(cacheDir, "cacheDir");
        Intrinsics.checkNotNullParameter(item, "item");
        String strF = f(cacheDir, item);
        return strF != null ? strF : (item.getEditVersion() > 0 || item.getUserImageReplaced()) ? a(cacheDir, item) : b(cacheDir, item);
    }

    @Nullable
    public final String f(@NotNull File cacheDir, @NotNull TemplateImageItem item) {
        Intrinsics.checkNotNullParameter(cacheDir, "cacheDir");
        Intrinsics.checkNotNullParameter(item, "item");
        String strG = g(item);
        if (strG != null) {
            hnp.a("MultiSlotThumbnailResolver", "resolveCached fg widgetId=" + item.getWidgetId() + " path=" + strG);
            return strG;
        }
        if (item.getEditVersion() > 0 || item.getUserImageReplaced()) {
            File fileC = c(cacheDir, item);
            if (!fileC.exists() || fileC.length() <= 0) {
                return null;
            }
            hnp.a("MultiSlotThumbnailResolver", "resolveCached editedCache widgetId=" + item.getWidgetId() + " path=" + fileC.getAbsolutePath());
            return fileC.getAbsolutePath();
        }
        File fileJ = j(cacheDir, item);
        if (!fileJ.exists() || fileJ.length() <= 0) {
            return null;
        }
        hnp.a("MultiSlotThumbnailResolver", "resolveCached unedited widgetId=" + item.getWidgetId() + " path=" + fileJ.getAbsolutePath());
        return fileJ.getAbsolutePath();
    }

    public final String g(TemplateImageItem item) {
        return stm.a.n(item);
    }

    @Nullable
    public final String h(@NotNull TemplateImageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return g(item);
    }

    @Nullable
    public final ImageItem i(@Nullable String path, @NotNull String sourceKey) {
        Intrinsics.checkNotNullParameter(sourceKey, "sourceKey");
        if (path == null || StringsKt.isBlank(path) || !new File(path).exists()) {
            return null;
        }
        ImageItem imageItem = new ImageItem();
        imageItem.mCutPath = path;
        imageItem.mUriPath = path;
        String strSubstringAfterLast$default = StringsKt.substringAfterLast$default(sourceKey, '/', (String) null, 2, (Object) null);
        if (StringsKt.isBlank(strSubstringAfterLast$default)) {
            strSubstringAfterLast$default = StringsKt.substringAfterLast$default(path, '/', (String) null, 2, (Object) null);
        }
        imageItem.mName = strSubstringAfterLast$default;
        return imageItem;
    }

    @NotNull
    public final File j(@NotNull File cacheDir, @NotNull TemplateImageItem item) {
        Intrinsics.checkNotNullParameter(cacheDir, "cacheDir");
        Intrinsics.checkNotNullParameter(item, "item");
        String sourceUri = item.getSourceUri();
        if (sourceUri == null) {
            sourceUri = "";
        }
        String strSubstringAfterLast$default = StringsKt.substringAfterLast$default(sourceUri, '/', (String) null, 2, (Object) null);
        if (StringsKt.isBlank(strSubstringAfterLast$default)) {
            strSubstringAfterLast$default = "slot_image.png";
        }
        String widgetId = item.getWidgetId();
        if (widgetId != null) {
            sourceUri = widgetId;
        }
        return new File(cacheDir, "template_multi_" + UStringsKt.m6201toStringV7xB4Y4(UInt.m4984constructorimpl(sourceUri.hashCode()), 16) + "_" + strSubstringAfterLast$default);
    }
}
