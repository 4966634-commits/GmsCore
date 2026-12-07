package com.heytap.health.core.webservice.js;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.base.resposiveui.config.a;
import com.heytap.health.core.webservice.uiObserver.UiStatusObserver;
import com.oplus.aiunit.vision.f2b;

/* loaded from: classes10.dex */
public class CommonExecutor extends IJsExecutor {
    private static final String TAG = "CommonExecutor";

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onMethodCall$0(String str, NearUIConfig nearUIConfig) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("orientation", UiStatusObserver.getOrientation(nearUIConfig.a()));
        jsonObject.addProperty("screenStatus", UiStatusObserver.getStatus(nearUIConfig.c()));
        f2b.o(TAG, "getFoldScreenStatus success,orientation:" + UiStatusObserver.getOrientation(nearUIConfig.a()) + ",status:" + UiStatusObserver.getStatus(nearUIConfig.c()));
        onAppCallBack(true, jsonObject, str, "fetch foldScreen status success");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void lambda$onMethodCall$1(Context context, final String str) {
        a.m(context).n().observe((LifecycleOwner) context, new Observer() { // from class: com.oplus.aiunit.vision.gi3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.lambda$onMethodCall$0(str, (NearUIConfig) obj);
            }
        });
    }

    @Override // com.heytap.health.core.webservice.js.IJsExecutor
    public JsResult onMethodCall(final Context context, String str, String str2) {
        f2b.o(TAG, "CommonExecutor onMethodCall---method: " + str + ", param: " + str2);
        try {
            f2b.o(TAG, "call context:" + context);
            JsonObject asJsonObject = !TextUtils.isEmpty(str2) ? new JsonParser().parse(str2).getAsJsonObject() : null;
            if ("getFoldScreenStatus".equals(str)) {
                if (asJsonObject == null) {
                    return JsResult.result(false, "paramJsonObject == null");
                }
                final String asString = asJsonObject.get("type").getAsString();
                f2b.o(TAG, "getFoldScreenStatus type:" + asString);
                if (context instanceof ComponentActivity) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.oplus.aiunit.vision.hi3
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.i.lambda$onMethodCall$1(context, asString);
                        }
                    });
                } else {
                    onAppCallBack(false, null, asString, "context type not activity");
                }
            }
        } catch (Exception e) {
            f2b.o(TAG, "CommonExecutor call js method error:" + e.getMessage());
        }
        return JsResult.NOT_INVOKED;
    }
}
