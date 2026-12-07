package com.oplus.aiunit.vision;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import androidx.media3.extractor.text.ttml.TtmlNode;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class vrn {
    public ContentResolver a;
    public Uri b = Uri.parse("content://com.oplus.dcc.provider.TrackContentProvider/dwd_sdk_log_inc_h");

    public vrn(Context context) {
        this.a = context.getContentResolver();
    }

    public boolean a(JSONObject jSONObject, boolean z) {
        if (jSONObject == null) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(TtmlNode.TAG_HEAD);
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(TtmlNode.TAG_BODY);
        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject2 != null) {
            contentValues.put(TtmlNode.TAG_HEAD, jSONObjectOptJSONObject.toString());
            contentValues.put(TtmlNode.TAG_BODY, jSONObjectOptJSONObject2.toString());
            contentValues.put("sendToAI", Boolean.valueOf(z));
            ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = null;
            try {
                contentProviderClientAcquireUnstableContentProviderClient = this.a.acquireUnstableContentProviderClient(this.b);
                Uri uriInsert = contentProviderClientAcquireUnstableContentProviderClient.insert(this.b, contentValues);
                contentProviderClientAcquireUnstableContentProviderClient.close();
                return uriInsert != null;
            } catch (Exception unused) {
                if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                    contentProviderClientAcquireUnstableContentProviderClient.close();
                }
            } catch (Throwable th) {
                if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                    contentProviderClientAcquireUnstableContentProviderClient.close();
                }
                throw th;
            }
        }
        return false;
    }
}
