package com.heytap.webview.extension.fragment;

import android.util.Log;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.js9;
import com.oplus.aiunit.vision.ufp;
import com.oplus.aiunit.vision.ybn;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/heytap/webview/extension/fragment/SimpleCallback;", "Lcom/oplus/aiunit/vision/js9;", "", "instanceId", "", "callbackId", "Lcom/heytap/webview/extension/fragment/WebViewManager;", "webViewManager", "methodName", "<init>", "(JLjava/lang/String;Lcom/heytap/webview/extension/fragment/WebViewManager;Ljava/lang/String;)V", "Lorg/json/JSONObject;", "obj", "", "b", "(Lorg/json/JSONObject;)V", "", "code", "message", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/Object;Ljava/lang/String;)V", "J", "Ljava/lang/String;", "c", "Lcom/heytap/webview/extension/fragment/WebViewManager;", "d", "lib_webext_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SimpleCallback implements js9 {

    /* renamed from: a, reason: from kotlin metadata */
    public final long instanceId;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String callbackId;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final WebViewManager webViewManager;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public final String methodName;

    public SimpleCallback(long j, @NotNull String callbackId, @NotNull WebViewManager webViewManager, @Nullable String str) {
        Intrinsics.checkNotNullParameter(callbackId, "callbackId");
        Intrinsics.checkNotNullParameter(webViewManager, "webViewManager");
        this.instanceId = j;
        this.callbackId = callbackId;
        this.webViewManager = webViewManager;
        this.methodName = str;
    }

    @Override // com.oplus.aiunit.vision.js9
    public void a(@NotNull final Object code, @NotNull final String message) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(message, "message");
        ybn.j(ybn.a, false, new Function0<Unit>() { // from class: com.heytap.webview.extension.fragment.SimpleCallback$fail$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() throws JSONException {
                if (ufp.a.a()) {
                    Log.d("JSAPI-Executor", "method: " + this.this$0.methodName + " \n code: fail \n result: " + message);
                }
                WebViewManager webViewManager = this.this$0.webViewManager;
                long j = this.this$0.instanceId;
                String str = this.this$0.callbackId;
                JSONObject jSONObjectPut = new JSONObject().put("code", code).put(NotificationCompat.CATEGORY_MESSAGE, message);
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject()\n           …PI_CALLBACK_MSG, message)");
                webViewManager.h(j, str, jSONObjectPut);
            }
        }, 1, null);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, org.json.JSONObject] */
    @Override // com.oplus.aiunit.vision.js9
    public void b(@NotNull JSONObject obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new JSONObject(obj.toString());
        ybn.j(ybn.a, false, new Function0<Unit>() { // from class: com.heytap.webview.extension.fragment.SimpleCallback$success$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() throws JSONException {
                if (ufp.a.a()) {
                    Log.d("JSAPI-Executor", "method: " + this.this$0.methodName + " \n code: success \n result: " + objectRef.element);
                }
                WebViewManager webViewManager = this.this$0.webViewManager;
                long j = this.this$0.instanceId;
                String str = this.this$0.callbackId;
                JSONObject jSONObjectPut = new JSONObject().put("code", 0).put(NotificationCompat.CATEGORY_MESSAGE, "success!").put("data", objectRef.element);
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject()\n           …_CALLBACK_DATA, jsonData)");
                webViewManager.h(j, str, jSONObjectPut);
            }
        }, 1, null);
    }
}
