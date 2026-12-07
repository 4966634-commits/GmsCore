package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;

/* loaded from: classes8.dex */
public class q3f {
    public static Bundle a(Context context, String str) {
        Bundle bundleC = c(context, Uri.parse("content://com.heytap.appplatform.dispatcher/find_transfer/" + str));
        return bundleC == null ? b(context, str) : bundleC;
    }

    public static Bundle b(Context context, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("com.heytap.epona.Dispatcher.TRANSFER_KEY", str);
        return context.getContentResolver().call("com.heytap.appplatform.dispatcher", "com.heytap.epona.Dispatcher.FIND_TRANSFER", (String) null, bundle);
    }

    public static Bundle c(Context context, Uri uri) {
        try {
            Cursor cursorQuery = context.getContentResolver().query(uri, null, null, null);
            try {
                if (cursorQuery != null) {
                    Bundle bundleV = e3f.v(cursorQuery);
                    cursorQuery.close();
                    return bundleV;
                }
                o2b.c("ProviderUtils", "Get cursor null.", new Object[0]);
                if (cursorQuery == null) {
                    return null;
                }
                cursorQuery.close();
                return null;
            } finally {
            }
        } catch (Exception e) {
            o2b.c("ProviderUtils", "Get cursor Exception : " + e, new Object[0]);
            return null;
        }
    }
}
