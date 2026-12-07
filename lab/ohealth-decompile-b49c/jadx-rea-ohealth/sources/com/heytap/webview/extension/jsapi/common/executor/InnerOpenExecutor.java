package com.heytap.webview.extension.jsapi.common.executor;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.webview.extension.jsapi.a;
import com.oplus.aiunit.vision.g4o;
import com.oplus.aiunit.vision.js9;
import com.oplus.aiunit.vision.ls9;
import com.oplus.aiunit.vision.xfp;
import com.platform.account.webview.constant.Constants;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0016R[\u0010 \u001aG\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001d\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\n0\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u001f¨\u0006!"}, d2 = {"Lcom/heytap/webview/extension/jsapi/common/executor/InnerOpenExecutor;", "", "Lcom/oplus/aiunit/vision/ls9;", "fragmentInterface", "Lcom/heytap/webview/extension/jsapi/a;", "apiArguments", "Lcom/oplus/aiunit/vision/js9;", "callback", "<init>", "(Lcom/oplus/aiunit/vision/ls9;Lcom/heytap/webview/extension/jsapi/a;Lcom/oplus/aiunit/vision/js9;)V", "", "c", "()V", "Lorg/json/JSONObject;", "jsonObject", "Landroid/os/Bundle;", "d", "(Lorg/json/JSONObject;)Landroid/os/Bundle;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/ls9;", "b", "Lcom/heytap/webview/extension/jsapi/a;", "Lcom/oplus/aiunit/vision/js9;", "Lkotlin/Function3;", "Landroid/net/Uri;", "Lkotlin/ParameterName;", "name", "uri", "", "style", "bundle", "Lkotlin/jvm/functions/Function3;", "networkUriCall", "lib_webext_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class InnerOpenExecutor {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ls9 fragmentInterface;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final a apiArguments;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final js9 callback;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public Function3<? super Uri, ? super String, ? super Bundle, Unit> networkUriCall;

    public InnerOpenExecutor(@NotNull ls9 fragmentInterface, @NotNull a apiArguments, @NotNull js9 callback) {
        Intrinsics.checkNotNullParameter(fragmentInterface, "fragmentInterface");
        Intrinsics.checkNotNullParameter(apiArguments, "apiArguments");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.fragmentInterface = fragmentInterface;
        this.apiArguments = apiArguments;
        this.callback = callback;
        this.networkUriCall = new Function3<Uri, String, Bundle, Unit>() { // from class: com.heytap.webview.extension.jsapi.common.executor.InnerOpenExecutor$networkUriCall$1
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Uri uri, String str, Bundle bundle) {
                invoke2(uri, str, bundle);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull Uri uri, @NotNull String style, @NotNull Bundle bundle) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(style, "style");
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                xfp xfpVarA = new xfp().e(uri).d(style).a(bundle);
                FragmentActivity activity = this.this$0.fragmentInterface.getActivity();
                Intrinsics.checkNotNullExpressionValue(activity, "fragmentInterface.activity");
                xfpVarA.g(activity);
                js9.a.a(this.this$0.callback, null, 1, null);
            }
        };
    }

    public final void c() {
        if (TextUtils.isEmpty(this.apiArguments.d(Constants.KEY_WEB_URL))) {
            this.callback.a(2, "url is nil");
            return;
        }
        Uri uri = Uri.parse(this.apiArguments.d(Constants.KEY_WEB_URL));
        String strE = this.apiArguments.e("style", "default");
        g4o g4oVar = g4o.a;
        Intrinsics.checkNotNullExpressionValue(uri, "uri");
        if (g4oVar.a(uri) && !Intrinsics.areEqual("browser", strE)) {
            this.networkUriCall.invoke(uri, strE, d(this.apiArguments.getJsonObject()));
            return;
        }
        xfp xfpVarE = new xfp().e(uri);
        FragmentActivity activity = this.fragmentInterface.getActivity();
        Intrinsics.checkNotNullExpressionValue(activity, "fragmentInterface.activity");
        if (xfpVarE.f(activity)) {
            js9.a.a(this.callback, null, 1, null);
        } else {
            this.callback.a(1, "unsupported operation!");
        }
    }

    public final Bundle d(JSONObject jsonObject) {
        Bundle bundle = new Bundle();
        Iterator<String> itKeys = jsonObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            bundle.putString(next, jsonObject.optString(next));
        }
        return bundle;
    }
}
