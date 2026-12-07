package com.oplus.aiunit.vision;

import com.heytap.webview.extension.activity.DebugStyleFragment;
import com.heytap.webview.extension.activity.DefaultStyleFragment;
import com.heytap.webview.extension.activity.StyleRegister;
import com.heytap.webview.extension.jsapi.JsApiRegister;

/* loaded from: classes7.dex */
public final class uc8 {
    public static final void a() {
        JsApiRegister jsApiRegister = JsApiRegister.INSTANCE;
        jsApiRegister.registerJsApiExecutor("common.app_info", zh3.class);
        jsApiRegister.registerJsApiExecutor("common.call", bi3.class);
        jsApiRegister.registerJsApiExecutor("common.close", di3.class);
        jsApiRegister.registerJsApiExecutor("common.device_info", fi3.class);
        jsApiRegister.registerJsApiExecutor("common.network_state", mi3.class);
        jsApiRegister.registerJsApiExecutor("common.open", oi3.class);
        jsApiRegister.registerJsApiExecutor("common.report", ri3.class);
        jsApiRegister.registerJsApiExecutor("common.sdk_version", ti3.class);
        jsApiRegister.registerJsApiExecutor("common.status_bar", bj3.class);
        jsApiRegister.registerJsApiExecutor("common.system_setting", jj3.class);
        jsApiRegister.registerJsApiExecutor("common.toast", kj3.class);
        StyleRegister.registerFragment("debug", DebugStyleFragment.class);
        StyleRegister.registerFragment("default", DefaultStyleFragment.class);
    }
}
