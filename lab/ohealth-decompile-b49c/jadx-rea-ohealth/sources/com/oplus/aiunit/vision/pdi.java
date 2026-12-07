package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0015\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0019\u001a\u0004\u0018\u00010\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001c\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/pdi;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/graphics/Bitmap;", "bitmap", "Ljava/io/File;", "f", "(Landroid/content/Context;Landroid/graphics/Bitmap;)Ljava/io/File;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "g", "", "path", "", "c", "(Ljava/lang/String;)V", "", "d", "(Ljava/lang/String;)Z", "e", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "", "maxSide", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;I)Landroid/graphics/Bitmap;", "prefix", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/content/Context;Landroid/graphics/Bitmap;Ljava/lang/String;)Ljava/io/File;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nShareImageFileStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareImageFileStore.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/image/ShareImageFileStore\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,115:1\n1#2:116\n1761#3,3:117\n*S KotlinDebug\n*F\n+ 1 ShareImageFileStore.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/image/ShareImageFileStore\n*L\n59#1:117,3\n*E\n"})
/* loaded from: classes2.dex */
public final class pdi {

    @NotNull
    public static final pdi a = new pdi();

    public static /* synthetic */ Bitmap b(pdi pdiVar, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 2048;
        }
        return pdiVar.a(str, i);
    }

    @Nullable
    public final Bitmap a(@Nullable String path, int maxSide) {
        Object objM4889constructorimpl;
        if (!d(path)) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            BitmapFactory.Options options = new BitmapFactory.Options();
            int i = 1;
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(path, options);
            while (Math.max(options.outWidth, options.outHeight) / i > maxSide) {
                i *= 2;
            }
            BitmapFactory.Options options2 = new BitmapFactory.Options();
            options2.inSampleSize = i;
            objM4889constructorimpl = Result.m4889constructorimpl(BitmapFactory.decodeFile(path, options2));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            hnp.b("ShareImageFileStore", "decodeBounded failed: " + thM4892exceptionOrNullimpl.getMessage());
        }
        return (Bitmap) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
    }

    public final void c(@Nullable String path) {
        Object objM4889constructorimpl;
        if (d(path)) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.checkNotNull(path);
                objM4889constructorimpl = Result.m4889constructorimpl(Boolean.valueOf(new File(path).delete()));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
                hnp.b("ShareImageFileStore", "delete failed: " + thM4892exceptionOrNullimpl.getMessage());
            }
        }
    }

    public final boolean d(@Nullable String path) {
        if (path == null || StringsKt.isBlank(path)) {
            return false;
        }
        File file = new File(path);
        return file.isFile() && file.length() > 0;
    }

    @Nullable
    public final String e(@NotNull Context context, @Nullable String path) {
        Object objM4889constructorimpl;
        Object objM4889constructorimpl2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!d(path)) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            Intrinsics.checkNotNull(path);
            objM4889constructorimpl = Result.m4889constructorimpl(new File(path).getCanonicalFile());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = null;
        }
        File file = (File) objM4889constructorimpl;
        if (file == null) {
            return null;
        }
        List<File> listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) new File[]{context.getCacheDir(), context.getFilesDir(), context.getExternalFilesDir(null)});
        boolean z = false;
        if (!(listListOfNotNull instanceof Collection) || !listListOfNotNull.isEmpty()) {
            for (File file2 : listListOfNotNull) {
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    objM4889constructorimpl2 = Result.m4889constructorimpl(file2.getCanonicalFile());
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.INSTANCE;
                    objM4889constructorimpl2 = Result.m4889constructorimpl(ResultKt.createFailure(th2));
                }
                if (Result.m4895isFailureimpl(objM4889constructorimpl2)) {
                    objM4889constructorimpl2 = null;
                }
                File file3 = (File) objM4889constructorimpl2;
                if (file3 != null) {
                    if (!Intrinsics.areEqual(file.getPath(), file3.getPath())) {
                        String path2 = file.getPath();
                        Intrinsics.checkNotNullExpressionValue(path2, "getPath(...)");
                        if (StringsKt.startsWith$default(path2, file3.getPath() + File.separator, false, 2, (Object) null)) {
                        }
                    }
                    z = true;
                    break;
                }
            }
        }
        String path3 = file.getPath();
        if (z) {
            return path3;
        }
        return null;
    }

    @Nullable
    public final File f(@NotNull Context context, @NotNull Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return h(context, bitmap, "share_");
    }

    @Nullable
    public final File g(@NotNull Context context, @NotNull Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return h(context, bitmap, "blur_");
    }

    public final File h(Context context, Bitmap bitmap, String prefix) {
        File file = new File(context.getCacheDir(), "share_watchface");
        file.mkdirs();
        File file2 = new File(file, prefix + System.currentTimeMillis() + ".png");
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                try {
                    if (!bitmap.compress(Bitmap.CompressFormat.PNG, 90, bufferedOutputStream)) {
                        hnp.b("ShareImageFileStore", "bitmap compress returned false");
                        file2.delete();
                        CloseableKt.closeFinally(bufferedOutputStream, null);
                        CloseableKt.closeFinally(fileOutputStream, null);
                        return null;
                    }
                    bufferedOutputStream.flush();
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(bufferedOutputStream, null);
                    CloseableKt.closeFinally(fileOutputStream, null);
                    if (file2.exists() && file2.length() > 0) {
                        return file2;
                    }
                    file2.delete();
                    return null;
                } finally {
                }
            } finally {
            }
        } catch (Exception e) {
            hnp.b("ShareImageFileStore", "save failed: " + e.getMessage());
            file2.delete();
            return null;
        }
    }

    @Nullable
    public final File i(@NotNull Context context, @NotNull Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return h(context, bitmap, "preview_");
    }
}
