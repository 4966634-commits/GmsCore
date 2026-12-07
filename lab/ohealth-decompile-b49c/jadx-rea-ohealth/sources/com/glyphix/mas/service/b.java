package com.glyphix.mas.service;

import android.content.Context;
import android.service.notification.StatusBarNotification;
import androidx.core.app.NotificationCompat;
import com.glyphix.mas.api.GxMessage;
import com.glyphix.mas.callback.GlyphixResolver;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public abstract class b {
    protected Map<String, StatusBarNotification> a = new HashMap();
    protected boolean b = false;
    protected String c;
    protected Context d;

    public class a implements GlyphixResolver {
        public a() {
        }

        @Override // com.glyphix.mas.callback.GlyphixResolver
        public Integer onFailed(JSONObject jSONObject) {
            return 0;
        }

        @Override // com.glyphix.mas.callback.GlyphixResolver
        public Integer onSuccess(JSONObject jSONObject) {
            return 0;
        }
    }

    /* renamed from: com.glyphix.mas.service.b$b, reason: collision with other inner class name */
    public class C0189b implements GlyphixResolver {
        @Override // com.glyphix.mas.callback.GlyphixResolver
        public Integer onFailed(JSONObject jSONObject) {
            return 0;
        }

        @Override // com.glyphix.mas.callback.GlyphixResolver
        public Integer onSuccess(JSONObject jSONObject) {
            return 0;
        }
    }

    public b(Context context) {
        this.d = context;
    }

    public String a() {
        return this.c;
    }

    public abstract void a(JSONObject jSONObject);

    public abstract boolean a(StatusBarNotification statusBarNotification);

    public static void a(com.glyphix.mas.service.a aVar, String str, String str2) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", aVar.b());
            jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, str);
            GxMessage.send(str2, jSONObject.toString(), "", new C0189b());
        } catch (Exception unused) {
        }
    }

    public void a(String str, String str2) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", 200);
            jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, str2);
            GxMessage.send(str, jSONObject.toString(), "", new a());
        } catch (Exception unused) {
        }
    }

    public void a(boolean z, String str) {
        this.b = z;
        this.c = str;
    }
}
