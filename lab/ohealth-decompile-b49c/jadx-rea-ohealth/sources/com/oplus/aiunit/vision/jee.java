package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class jee extends vy4 {
    public final h75 b;

    public jee(Context context) {
        super(context);
        this.b = h75.b(context.getPackageName());
    }

    @Override // com.oplus.aiunit.vision.vy4
    public int a(Uri uri, ContentValues contentValues) {
        try {
            Uri uriInsert = this.a.insert(uri, contentValues);
            if (TextUtils.equals(this.b.c().toString(), uri.toString()) && uriInsert != null) {
                String queryParameter = uriInsert.getQueryParameter("recordCount");
                if (!TextUtils.isEmpty(queryParameter)) {
                    try {
                        return Integer.parseInt(queryParameter);
                    } catch (Exception unused) {
                        upn.b().a("PersistentDataOperation", "PersistentDataOperation insertData parseInt Exception, count = " + queryParameter, null, new Object[0]);
                    }
                }
            }
        } catch (Exception e) {
            upn.b().c("PersistentDataOperation", e.toString(), null, new Object[0]);
        }
        return 0;
    }

    @Override // com.oplus.aiunit.vision.vy4
    public int b(Uri uri, JSONObject jSONObject) {
        return d(uri, jSONObject);
    }

    @Override // com.oplus.aiunit.vision.vy4
    public String[] c(Uri uri, int i) {
        return e(uri);
    }

    public final int d(Uri uri, JSONObject jSONObject) {
        if (uri == null) {
            return -1;
        }
        try {
            ContentValues contentValues = new ContentValues();
            String path = uri.getPath();
            if (!TextUtils.isEmpty(path)) {
                String strSubstring = path.substring(1);
                if (strSubstring.hashCode() == -1437430111 && strSubstring.equals("activity_started_count")) {
                    contentValues.put("activity_started_count", Integer.valueOf(jSONObject.optInt("value")));
                    this.a.insert(uri, contentValues);
                }
                return -1;
            }
        } catch (Exception e) {
            upn.b().c("PersistentDataOperation", e.toString(), null, new Object[0]);
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005a A[PHI: r10
  0x005a: PHI (r10v3 android.database.Cursor) = (r10v2 android.database.Cursor), (r10v4 android.database.Cursor) binds: [B:34:0x0073, B:27:0x0058] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String[] e(Uri uri) throws Throwable {
        Throwable th;
        Exception exc;
        Cursor cursorQuery;
        ?? r1 = 0;
        if (uri == null) {
            return null;
        }
        String path = uri.getPath();
        if (TextUtils.isEmpty(path)) {
            return null;
        }
        try {
            try {
                String strSubstring = path.substring(1);
                cursorQuery = this.a.query(uri, null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.getCount() > 0) {
                            cursorQuery.moveToNext();
                            if (strSubstring.hashCode() == -1437430111 && strSubstring.equals("activity_started_count")) {
                                String[] strArr = {String.valueOf(cursorQuery.getInt(0))};
                                cursorQuery.close();
                                return strArr;
                            }
                            cursorQuery.close();
                            return null;
                        }
                    } catch (Exception e) {
                        exc = e;
                        upn.b().c("PersistentDataOperation", exc.toString(), null, new Object[0]);
                        if (cursorQuery != null) {
                        }
                        return null;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                r1 = this;
                if (r1 != 0) {
                    throw th;
                }
                r1.close();
                throw th;
            }
        } catch (Exception e2) {
            exc = e2;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (r1 != 0) {
            }
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }
}
