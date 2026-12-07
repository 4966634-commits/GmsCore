package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ)\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/e4o;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "uriString", "cacheDir", "c", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Landroid/net/Uri;", "uri", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;)Ljava/lang/String;", "b", "(Landroid/content/Context;Landroid/net/Uri;)Ljava/lang/String;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUriResHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UriResHelper.kt\ncom/heytap/health/watch/watchface/utils/UriResHelper\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,85:1\n29#2:86\n1#3:87\n*S KotlinDebug\n*F\n+ 1 UriResHelper.kt\ncom/heytap/health/watch/watchface/utils/UriResHelper\n*L\n36#1:86\n*E\n"})
/* loaded from: classes2.dex */
public final class e4o {

    @NotNull
    public static final e4o a = new e4o();

    @JvmStatic
    @Nullable
    public static final String c(@NotNull Context context, @Nullable String uriString, @NotNull String cacheDir) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cacheDir, "cacheDir");
        if (uriString == null || uriString.length() == 0) {
            hnp.g("UriResHelper", "resolveLocalPath uriString is empty.");
            return null;
        }
        Uri uri = Uri.parse(uriString);
        String strN = lp7.n(context, uri);
        if (strN != null && strN.length() != 0) {
            File file = new File(strN);
            if (file.exists() && file.canRead()) {
                return strN;
            }
        }
        return a.a(context, uri, cacheDir);
    }

    public final String a(Context context, Uri uri, String cacheDir) throws FileNotFoundException {
        try {
            String strB = b(context, uri);
            String strA = p6b.a(uri.toString());
            if (strA == null) {
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                strA = StringsKt.replace$default(string, "-", "", false, 4, (Object) null);
            }
            String str = strA + strB;
            File file = new File(cacheDir);
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, str);
            if (file2.exists() && file2.length() > 0) {
                hnp.a("UriResHelper", "copyUriToCache hit cache: " + file2.getAbsolutePath());
                return file2.getAbsolutePath();
            }
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream != null) {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        ByteStreamsKt.copyTo$default(inputStreamOpenInputStream, fileOutputStream, 0, 2, null);
                        CloseableKt.closeFinally(fileOutputStream, null);
                        CloseableKt.closeFinally(inputStreamOpenInputStream, null);
                        if (file2.exists() && file2.length() > 0) {
                            hnp.d("UriResHelper", "copyUriToCache success: " + file2.getAbsolutePath());
                            return file2.getAbsolutePath();
                        }
                    } finally {
                    }
                } finally {
                }
            }
            hnp.g("UriResHelper", "copyUriToCache failed, empty result for uri=" + uri);
            return null;
        } catch (Exception e) {
            hnp.g("UriResHelper", "copyUriToCache exception: " + e);
            return null;
        }
    }

    public final String b(Context context, Uri uri) {
        String type = context.getContentResolver().getType(uri);
        String extensionFromMimeType = type != null ? MimeTypeMap.getSingleton().getExtensionFromMimeType(type) : null;
        if (extensionFromMimeType == null || extensionFromMimeType.length() == 0) {
            return ".jpg";
        }
        return "." + extensionFromMimeType;
    }
}
