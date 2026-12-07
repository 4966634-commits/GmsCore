package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;

/* loaded from: classes7.dex */
public class p3f {
    public static Bundle a(Context context, String str) {
        Bundle bundleC = c(context, Uri.parse("content://com.oplus.appplatform.dispatcher/find_transfer/" + str));
        return bundleC == null ? b(context, str) : bundleC;
    }

    public static Bundle b(Context context, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("com.oplus.epona.Dispatcher.TRANSFER_KEY", str);
        try {
            return context.getContentResolver().call("com.oplus.appplatform.dispatcher", "com.oplus.epona.Dispatcher.FIND_TRANSFER", (String) null, bundle);
        } catch (Exception unused) {
            s2b.d("Epona->ProviderUtils", "failed to call provider: com.oplus.appplatform.dispatcher", new Object[0]);
            return null;
        }
    }

    public static Bundle c(Context context, Uri uri) {
        try {
            Cursor cursorQuery = context.getContentResolver().query(uri, null, null, null);
            try {
                if (cursorQuery != null) {
                    Bundle bundleV = c3f.v(cursorQuery);
                    cursorQuery.close();
                    return bundleV;
                }
                s2b.d("Epona->ProviderUtils", "Get cursor null.", new Object[0]);
                if (cursorQuery == null) {
                    return null;
                }
                cursorQuery.close();
                return null;
            } finally {
            }
        } catch (Exception e) {
            s2b.d("Epona->ProviderUtils", "Get cursor Exception : " + e, new Object[0]);
            return null;
        }
    }
}
