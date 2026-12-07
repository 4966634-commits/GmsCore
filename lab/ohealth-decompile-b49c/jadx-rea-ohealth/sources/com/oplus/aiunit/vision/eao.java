package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.text.TextUtils;
import android.util.Log;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0015\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0015\u0010\u0016J=\u0010\u001a\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00062\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001f\u0010\u001d¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/vision/eao;", "", "<init>", "()V", "", "throwable", "", "b", "(Ljava/lang/Throwable;)Ljava/lang/String;", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "uri", "", "f", "(Landroid/content/Context;Landroid/net/Uri;)Z", "Ljava/io/File;", TtmlNode.RUBY_BASE, "child", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/io/File;Ljava/io/File;)Z", "c", "(Landroid/content/Context;Landroid/net/Uri;)Ljava/lang/String;", "selection", "", "selectionArgs", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;", "g", "(Landroid/net/Uri;)Z", "d", "e", "lib_webext_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Utils.kt\ncom/heytap/webview/extension/utils/Utils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,141:1\n1#2:142\n*E\n"})
/* loaded from: classes7.dex */
public final class eao {

    @NotNull
    public static final eao a = new eao();

    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String a(Context context, Uri uri, String selection, String[] selectionArgs) {
        Cursor cursorQuery;
        String[] strArr = {"_data"};
        if (uri != null) {
            try {
                cursorQuery = context.getContentResolver().query(uri, strArr, selection, selectionArgs, null);
            } catch (Exception unused) {
                cursorQuery = null;
                if (cursorQuery != null) {
                }
                return null;
            }
        } else {
            cursorQuery = null;
        }
        if (cursorQuery != null) {
            try {
                if (cursorQuery.moveToFirst()) {
                    return cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(strArr[0]));
                }
            } catch (Exception unused2) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return null;
            }
        }
        return null;
    }

    @Nullable
    public final String b(@NotNull Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        throwable.getClass();
        ua3 ua3Var = ua3.a;
        ua3Var.a(printWriter);
        String string = stringWriter.toString();
        ua3Var.a(stringWriter);
        return string;
    }

    @SuppressLint({"NewApi"})
    public final String c(Context context, Uri uri) {
        String strA = null;
        if ((!DocumentsContract.isDocumentUri(context, uri) || (!g(uri) && !d(uri) && !e(uri))) && StringsKt.equals(DBDataCollection.CONTENT, uri.getScheme(), true)) {
            strA = a(context, uri, null, null);
        }
        Log.d("utils", "filePath:" + strA);
        return strA;
    }

    public final boolean d(Uri uri) {
        return Intrinsics.areEqual("com.android.providers.downloads.documents", uri.getAuthority());
    }

    public final boolean e(Uri uri) {
        return Intrinsics.areEqual("com.android.externalstorage.documents", uri.getAuthority());
    }

    public final boolean f(@NotNull Context context, @Nullable Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (uri == null) {
            return false;
        }
        if (TextUtils.equals(uri.getScheme(), "file")) {
            File file = new File(uri.getPath());
            File dataDirectory = Environment.getDataDirectory();
            Intrinsics.checkNotNullExpressionValue(dataDirectory, "getDataDirectory()");
            return h(dataDirectory, file);
        }
        String strC = c(context, uri);
        if (strC == null) {
            return false;
        }
        eao eaoVar = a;
        File dataDirectory2 = Environment.getDataDirectory();
        Intrinsics.checkNotNullExpressionValue(dataDirectory2, "getDataDirectory()");
        return eaoVar.h(dataDirectory2, new File(strC));
    }

    public final boolean g(Uri uri) {
        return Intrinsics.areEqual("com.android.providers.media.documents", uri.getAuthority());
    }

    public final boolean h(File base, File child) throws IOException {
        try {
            File canonicalFile = base.getCanonicalFile();
            Intrinsics.checkNotNullExpressionValue(canonicalFile, "base.canonicalFile");
            File canonicalFile2 = child.getCanonicalFile();
            Intrinsics.checkNotNullExpressionValue(canonicalFile2, "child.canonicalFile");
            while (canonicalFile2 != null) {
                if (canonicalFile.equals(canonicalFile2)) {
                    return true;
                }
                canonicalFile2 = canonicalFile2.getParentFile();
            }
            return false;
        } catch (IOException e) {
            Log.e("utils", "Error while accessing file", e);
            return false;
        }
    }
}
