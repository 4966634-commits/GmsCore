package com.glyphix.mas.api;

import android.content.Context;
import android.os.ParcelFileDescriptor;
import androidx.core.app.NotificationCompat;
import com.glyphix.mas.api.GxMessage;
import com.glyphix.mas.callback.GlyphixResolver;
import com.glyphix.mas.common.b;
import com.glyphix.mas.service.version.InterConnectManager;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class GxInterConnect {

    public static class GxInterConnection {
        private String appId;
        private String fingerprint;
        private String packageName;

        public GxInterConnection(Context context, String str, String str2) {
            this.packageName = context.getPackageName();
            this.appId = str;
            this.fingerprint = str2;
        }

        private void checkAuth() {
        }

        public void isWearAppInstalled(GlyphixResolver glyphixResolver) throws JSONException {
            GxApp.isWearAppInstalled(this.appId, glyphixResolver);
        }

        public void launchApp(GlyphixResolver glyphixResolver) throws JSONException {
            GxApp.launch(this.appId, glyphixResolver);
        }

        public void sendFile(String str, GlyphixResolver glyphixResolver) throws JSONException {
            try {
                File file = new File(str);
                if (!file.exists()) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", 500);
                    jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, "local file is not exist");
                    jSONObject.put("values", "");
                    glyphixResolver.onFailed(jSONObject);
                    return;
                }
                if (!file.isFile()) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", 501);
                    jSONObject2.put(NotificationCompat.CATEGORY_MESSAGE, "local file is not file, only support send file");
                    jSONObject2.put("values", "");
                    glyphixResolver.onFailed(jSONObject2);
                    return;
                }
                String name = file.getName();
                int iDetachFd = ParcelFileDescriptor.open(file, 268435456).detachFd();
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("local_fd", iDetachFd);
                jSONObject3.put("remote", "internal://files/" + name);
                jSONObject3.put("appId", this.appId);
                b.a("we_push_file_svc", jSONObject3, "WearEnginePushFile", glyphixResolver);
            } catch (FileNotFoundException | JSONException e) {
                try {
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("code", 1000);
                    jSONObject4.put(NotificationCompat.CATEGORY_MESSAGE, "unknown error: " + e);
                    jSONObject4.put("values", "");
                    glyphixResolver.onFailed(jSONObject4);
                } catch (JSONException unused) {
                }
            }
        }

        public void sendMessage(String str, GlyphixResolver glyphixResolver) {
            GxMessage.send(this.appId, str, InterConnectManager.DeviceWearEngineMsgTopic, glyphixResolver);
        }

        public void subscribeMessage(GxMessage.MessageResolver messageResolver) {
            GxMessage.subscribe(this.appId, messageResolver);
        }

        public void unsubscribeMessage() {
            GxMessage.unsubscribe(this.appId);
        }
    }

    public static GxInterConnection createConnection(Context context, String str, String str2) {
        Objects.requireNonNull(str, "appId must is not null");
        Objects.requireNonNull(str2);
        return new GxInterConnection(context, str, str2);
    }
}
