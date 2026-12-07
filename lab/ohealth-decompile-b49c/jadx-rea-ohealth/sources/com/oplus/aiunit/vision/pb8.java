package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection;

/* loaded from: classes2.dex */
public class pb8 {
    public static final Uri a = Uri.parse("content://com.oppo.gallery3d.open.provider");
    public static final String[] b = {"type", "name", "key", "cover_id", DBDataCollection.COUNT, "memory_sub_title", "memory_id"};
    public static final String[] c = {"media_id", "path", "datetaken", "size", "mime_type", "date_added"};

    public static Cursor a(Context context, String str, String str2, String[] strArr, String str3) {
        return context.getContentResolver().query(a.buildUpon().appendEncodedPath("recommendAlbums").build(), strArr, "keyword", new String[]{str + "?input=" + str2 + "&force=false"}, str3);
    }

    public static Cursor b(Context context, String str) {
        return a(context, "recommend/memories", str, b, null);
    }

    public static Cursor c(Context context, String str) {
        return context.getContentResolver().query(a.buildUpon().appendEncodedPath("albumInfo").build(), c, "keyword", new String[]{str}, null);
    }
}
