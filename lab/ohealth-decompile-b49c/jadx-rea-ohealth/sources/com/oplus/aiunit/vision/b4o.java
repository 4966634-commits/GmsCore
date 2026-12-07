package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/vision/b4o;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "fileName", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class b4o {

    @NotNull
    public static final b4o a = new b4o();

    @Nullable
    public final String a(@NotNull Context context, @Nullable String fileName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Uri uri = Uri.parse(fileName);
        String scheme = uri.getScheme();
        if (StringsKt.equals("file", scheme, true)) {
            String path = uri.getPath();
            if (path != null) {
                hnp.a("UriFileUtil", "URI scheme is SCHEME_FILE  File Path : " + path);
            }
            return path;
        }
        if (StringsKt.equals(DBDataCollection.CONTENT, scheme, true)) {
            Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_data"}, null, null, null);
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                try {
                    fileName = cursorQuery.getString(0);
                    if (fileName != null) {
                        hnp.f("UriFileUtil", "URI ContentResolver is SCHEME_CONTENT File Path : " + fileName);
                    }
                    cursorQuery.close();
                    cursorQuery = null;
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
        return fileName;
    }
}
