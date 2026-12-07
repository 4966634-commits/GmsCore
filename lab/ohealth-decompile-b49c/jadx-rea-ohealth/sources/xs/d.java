package xs;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.rxd;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a-\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a-\u0010\n\u001a\u0004\u0018\u00010\u0006*\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u000e*\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a-\u0010\u0013\u001a\u00020\u0012*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0003*\u00020\u0003H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a3\u0010\u0019\u001a\u0004\u0018\u00010\u0006*\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\"\u001c\u0010\u001d\u001a\n \u001b*\u0004\u0018\u00010\u00030\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001c¨\u0006\u001e"}, d2 = {"Ljava/io/File;", "Landroid/content/Context;", "context", "", "fileName", "relativePath", "Landroid/net/Uri;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/io/File;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;", "Ljava/io/InputStream;", "f", "(Ljava/io/InputStream;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;", "Landroid/content/ContentResolver;", "resolver", "Ljava/io/OutputStream;", "e", "(Landroid/net/Uri;Landroid/content/ContentResolver;)Ljava/io/OutputStream;", "outputFile", "", "b", "(Landroid/net/Uri;Landroid/content/Context;Landroid/content/ContentResolver;Ljava/io/File;)V", "c", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/oplus/aiunit/vision/rxd;", "outputFileTaker", "d", "(Landroid/content/ContentResolver;Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/rxd;)Landroid/net/Uri;", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "ALBUM_DIR", "settings_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@JvmName(name = "ImageExt")
/* loaded from: classes11.dex */
public final class d {
    public static final String a = Environment.DIRECTORY_PICTURES;

    @Nullable
    public static final Uri a(@NotNull File file, @NotNull Context context, @NotNull String fileName, @Nullable String str) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        if (!file.canRead() || !file.exists()) {
            f2b.o("ImageExt", "check: read file error: " + file);
            return null;
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            Uri uriF = f(fileInputStream, context, fileName, str);
            CloseableKt.closeFinally(fileInputStream, null);
            return uriF;
        } finally {
        }
    }

    public static final void b(Uri uri, Context context, ContentResolver contentResolver, File file) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("is_pending", (Integer) 0);
        contentResolver.update(uri, contentValues, null, null);
    }

    public static final String c(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (StringsKt.endsWith$default(lowerCase, ".png", false, 2, (Object) null)) {
            return MimeTypes.IMAGE_PNG;
        }
        if (StringsKt.endsWith$default(lowerCase, ".jpg", false, 2, (Object) null) || StringsKt.endsWith$default(lowerCase, ".jpeg", false, 2, (Object) null)) {
            return MimeTypes.IMAGE_JPEG;
        }
        if (StringsKt.endsWith$default(lowerCase, ".webp", false, 2, (Object) null)) {
            return MimeTypes.IMAGE_WEBP;
        }
        if (StringsKt.endsWith$default(lowerCase, ".gif", false, 2, (Object) null)) {
            return "image/gif";
        }
        return null;
    }

    public static final Uri d(ContentResolver contentResolver, String str, String str2, rxd rxdVar) {
        String str3;
        ContentValues contentValues = new ContentValues();
        String strC = c(str);
        if (strC != null) {
            contentValues.put("mime_type", strC);
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        contentValues.put("date_added", Long.valueOf(jCurrentTimeMillis));
        contentValues.put("date_modified", Long.valueOf(jCurrentTimeMillis));
        if (str2 != null) {
            str3 = a + "/" + str2;
        } else {
            str3 = a;
        }
        contentValues.put("_display_name", str);
        contentValues.put("relative_path", str3);
        contentValues.put("is_pending", (Integer) 1);
        return contentResolver.insert(MediaStore.Images.Media.getContentUri("external_primary"), contentValues);
    }

    public static final OutputStream e(Uri uri, ContentResolver contentResolver) {
        try {
            return contentResolver.openOutputStream(uri);
        } catch (FileNotFoundException e) {
            f2b.g("ImageExt", "save: open stream error: " + e);
            return null;
        }
    }

    @Nullable
    public static final Uri f(@NotNull InputStream inputStream, @NotNull Context context, @NotNull String fileName, @Nullable String str) {
        Intrinsics.checkNotNullParameter(inputStream, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        ContentResolver contentResolver = context.getContentResolver();
        rxd rxdVar = new rxd(null, 1, null);
        Intrinsics.checkNotNull(contentResolver);
        Uri uriD = d(contentResolver, fileName, str, rxdVar);
        if (uriD == null) {
            f2b.v("ImageExt", "insert: error: uri == null");
            return null;
        }
        OutputStream outputStreamE = e(uriD, contentResolver);
        if (outputStreamE == null) {
            return null;
        }
        try {
            try {
                ByteStreamsKt.copyTo$default(inputStream, outputStreamE, 0, 2, null);
                b(uriD, context, contentResolver, rxdVar.getFile());
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(inputStream, null);
                CloseableKt.closeFinally(outputStreamE, null);
                return uriD;
            } finally {
            }
        } finally {
        }
    }
}
