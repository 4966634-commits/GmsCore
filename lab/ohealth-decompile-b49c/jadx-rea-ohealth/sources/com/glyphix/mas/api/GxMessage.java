package com.glyphix.mas.api;

import androidx.core.app.NotificationCompat;
import com.glyphix.mas.callback.GlyphixResolver;
import com.glyphix.mas.common.b;
import com.glyphix.mas.utils.GxLogger;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class GxMessage {
    private static String moduleName = "GxMessage";
    private static ConcurrentHashMap<String, MessageResolver> resolverMap = new ConcurrentHashMap<>();

    public interface MessageResolver {
        void receive(String str);
    }

    public class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ String b;

        public a(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((MessageResolver) GxMessage.resolverMap.get(this.a)).receive(this.b);
        }
    }

    public static int execResolver(String str, String str2) {
        GxLogger.getInstance().info("TAG", "exec message Resolver: " + str);
        if (resolverMap.containsKey(str)) {
            new Thread(new a(str, str2)).start();
            return 1;
        }
        GxLogger.getInstance().warning("not find receiver", str);
        return 0;
    }

    public static void send(String str, String str2, String str3, GlyphixResolver glyphixResolver) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("receiver", str);
            jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, str2);
            jSONObject.put("topic", str3);
            b.a("send_message", jSONObject, moduleName, glyphixResolver);
        } catch (JSONException unused) {
        }
    }

    public static void subscribe(String str, MessageResolver messageResolver) {
        resolverMap.put(str, messageResolver);
    }

    public static void unsubscribe(String str) {
        resolverMap.remove(str);
    }
}
