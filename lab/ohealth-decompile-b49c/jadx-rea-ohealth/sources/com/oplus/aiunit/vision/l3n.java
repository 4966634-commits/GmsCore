package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.FileProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateVideoMattingException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.Locale;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\b\b\u0001\u0018\u0000 \u00072\u00020\u0001:\u0001\u001cB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001f\u0010\u001bJ\u001f\u0010\"\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010$R\u0014\u0010'\u001a\u00020\u00188BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/oplus/aiunit/vision/l3n;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/net/Uri;", "b", "()Landroid/net/Uri;", "Landroid/graphics/Bitmap;", "bitmap", "j", "(Landroid/graphics/Bitmap;)Landroid/net/Uri;", "source", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/net/Uri;)Landroid/net/Uri;", "uri", "", "f", "(Landroid/net/Uri;)V", "g", "", "c", "(Landroid/net/Uri;)J", "Ljava/io/File;", "outputFile", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/io/File;)Landroid/net/Uri;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/net/Uri;)Ljava/io/File;", "file", "k", "", "flags", "e", "(Landroid/net/Uri;I)V", "Landroid/content/Context;", "d", "()Ljava/io/File;", "cacheDir", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateVideoMattingUriHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVideoMattingUriHelper.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplateVideoMattingUriHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,143:1\n1#2:144\n*E\n"})
/* loaded from: classes2.dex */
public final class l3n {
    public static final int c = 8;

    @NotNull
    public static final String d = "com.heytap.health.international.watchfacefileprovider";

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    public l3n(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @NotNull
    public final File a(@NotNull Uri uri) throws TemplateVideoMattingException, FileNotFoundException {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Uri uriI = i(uri);
        if (Intrinsics.areEqual(uriI.getScheme(), "file")) {
            String path = uriI.getPath();
            if (path != null) {
                return new File(path);
            }
            throw new IllegalStateException(("file uri without path: " + uri).toString());
        }
        File file = new File(d(), "copy_" + UUID.randomUUID());
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        InputStream inputStreamOpenInputStream = this.context.getContentResolver().openInputStream(uriI);
        if (inputStreamOpenInputStream == null) {
            throw new TemplateVideoMattingException("cannot read uri=" + uriI, null, 2, null);
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                ByteStreamsKt.copyTo$default(inputStreamOpenInputStream, fileOutputStream, 0, 2, null);
                CloseableKt.closeFinally(fileOutputStream, null);
                CloseableKt.closeFinally(inputStreamOpenInputStream, null);
                return file;
            } finally {
            }
        } finally {
        }
    }

    @NotNull
    public final Uri b() {
        File file = new File(d(), "image_mask_" + UUID.randomUUID() + ".png");
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        if (file.exists()) {
            file.delete();
        }
        file.createNewFile();
        return k(file);
    }

    public final long c(@NotNull Uri uri) {
        String lowerCase;
        Object objM4889constructorimpl;
        long statSize;
        Intrinsics.checkNotNullParameter(uri, "uri");
        String scheme = uri.getScheme();
        if (scheme != null) {
            Locale US = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US, "US");
            lowerCase = scheme.toLowerCase(US);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (Intrinsics.areEqual(lowerCase, "file")) {
            String path = uri.getPath();
            if (path != null) {
                return new File(path).length();
            }
            return 0L;
        }
        if (!Intrinsics.areEqual(lowerCase, DataCollection.CONTENT)) {
            return 0L;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = this.context.getContentResolver().openFileDescriptor(uri, "r");
            if (parcelFileDescriptorOpenFileDescriptor != null) {
                try {
                    statSize = parcelFileDescriptorOpenFileDescriptor.getStatSize();
                    CloseableKt.closeFinally(parcelFileDescriptorOpenFileDescriptor, null);
                } finally {
                }
            } else {
                statSize = 0;
            }
            objM4889constructorimpl = Result.m4889constructorimpl(Long.valueOf(statSize));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = 0L;
        }
        return ((Number) objM4889constructorimpl).longValue();
    }

    public final File d() {
        File externalFilesDir = this.context.getExternalFilesDir("watchface_video_matting_work");
        if (externalFilesDir == null) {
            externalFilesDir = new File(this.context.getFilesDir(), "watchface_video_matting_work");
        }
        externalFilesDir.mkdirs();
        return externalFilesDir;
    }

    public final void e(Uri uri, int flags) {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            this.context.grantUriPermission("com.oplus.aiunit", uri, flags);
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            hnp.g("TemplateVideoMattingUri", "grantUriPermission failed uri=" + uri + " flags=" + flags + " err=" + thM4892exceptionOrNullimpl.getMessage());
        }
    }

    public final void f(@NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        e(uri, 1);
    }

    public final void g(@NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        e(uri, 3);
    }

    @NotNull
    public final Uri h(@NotNull File outputFile) {
        Intrinsics.checkNotNullParameter(outputFile, "outputFile");
        File parentFile = outputFile.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        if (outputFile.exists()) {
            outputFile.delete();
        }
        outputFile.createNewFile();
        Uri uriK = k(outputFile);
        g(uriK);
        return uriK;
    }

    @NotNull
    public final Uri i(@NotNull Uri source) {
        String lowerCase;
        Intrinsics.checkNotNullParameter(source, "source");
        String scheme = source.getScheme();
        if (scheme != null) {
            Locale US = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US, "US");
            lowerCase = scheme.toLowerCase(US);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (!Intrinsics.areEqual(lowerCase, DataCollection.CONTENT)) {
            if (Intrinsics.areEqual(lowerCase, "file")) {
                String path = source.getPath();
                if (path == null || StringsKt.isBlank(path)) {
                    return source;
                }
                File file = new File(path);
                if (file.isFile()) {
                    return k(file);
                }
            } else {
                String path2 = source.getPath();
                if (path2 != null && !StringsKt.isBlank(path2)) {
                    File file2 = new File(path2);
                    if (file2.isFile()) {
                        return k(file2);
                    }
                }
            }
        }
        return source;
    }

    @NotNull
    public final Uri j(@NotNull Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        File file = new File(d(), "cover_frame_" + UUID.randomUUID() + ".jpg");
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            bitmap.compress(Bitmap.CompressFormat.JPEG, 95, fileOutputStream);
            CloseableKt.closeFinally(fileOutputStream, null);
            return k(file);
        } finally {
        }
    }

    public final Uri k(File file) {
        Uri uriForFile = FileProvider.getUriForFile(this.context, d, file);
        Intrinsics.checkNotNullExpressionValue(uriForFile, "getUriForFile(...)");
        return uriForFile;
    }
}
