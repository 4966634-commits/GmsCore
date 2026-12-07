package com.heytap.webview.extension.theme;

import android.content.Context;
import android.content.res.Configuration;
import android.provider.Settings;
import android.webkit.JavascriptInterface;
import androidx.core.view.ViewCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.bgp;
import com.oplus.aiunit.vision.xbn;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R$\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00048G@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0011\u0010\u0016\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001c\u001a\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/heytap/webview/extension/theme/ThemeObject;", "", "Lcom/oplus/aiunit/vision/bgp;", "webView", "", "needBackground", "night", "<init>", "(Lcom/oplus/aiunit/vision/bgp;ZZ)V", "", "getDarkConfiguration", "()Ljava/lang/String;", "", "e", "(Z)V", "d", "()V", "c", "(Lcom/oplus/aiunit/vision/bgp;Z)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/bgp;", "b", "Z", "<set-?>", "isNight", "()Z", "Landroid/content/Context;", "()Landroid/content/Context;", "context", "lib_webtheme_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ThemeObject {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final bgp webView;

    /* renamed from: b, reason: from kotlin metadata */
    public final boolean needBackground;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean isNight;

    public ThemeObject(@NotNull bgp webView, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        this.webView = webView;
        this.needBackground = z;
        this.isNight = z2;
        if (z) {
            if (z2) {
                webView.a(ViewCompat.MEASURED_STATE_MASK);
            } else {
                webView.a(-1);
            }
        }
    }

    @NotNull
    public final Context b() {
        return this.webView.getContext();
    }

    public final void c(bgp webView, boolean night) {
        if (night) {
            if (this.needBackground) {
                webView.a(ViewCompat.MEASURED_STATE_MASK);
            }
            webView.d("javascript:if(window.applyNightMode){window.applyNightMode();}", new Function0<Unit>() { // from class: com.heytap.webview.extension.theme.ThemeObject$notifyThemeChange$1
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }
            });
        } else {
            if (this.needBackground) {
                webView.a(-1);
            }
            webView.d("javascript:if(window.removeNightMode){window.removeNightMode();}", new Function0<Unit>() { // from class: com.heytap.webview.extension.theme.ThemeObject$notifyThemeChange$2
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public final void d() {
        Configuration configuration = this.webView.getContext().getResources().getConfiguration();
        Intrinsics.checkNotNullExpressionValue(configuration, "webView.getContext().resources.configuration");
        if (H5ThemeHelper.g(configuration)) {
            xbn.c(xbn.a, 0L, new Function0<Unit>() { // from class: com.heytap.webview.extension.theme.ThemeObject$onDarkModeChanged$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.this$0.webView.d("javascript:if(window.refreshNightMode){window.refreshNightMode();}", new Function0<Unit>() { // from class: com.heytap.webview.extension.theme.ThemeObject$onDarkModeChanged$1.1
                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }
                    });
                }
            }, 1, null);
        }
    }

    public final void e(boolean night) {
        if (night != this.isNight) {
            this.isNight = night;
            c(this.webView, night);
        }
    }

    @JavascriptInterface
    @NotNull
    public final String getDarkConfiguration() throws JSONException {
        float f = Settings.Global.getFloat(b().getContentResolver(), "DarkMode_DialogBgMaxL", -1.0f);
        float f2 = Settings.Global.getFloat(b().getContentResolver(), "DarkMode_BackgroundMaxL", -1.0f);
        float f3 = Settings.Global.getFloat(b().getContentResolver(), "DarkMode_ForegroundMinL", -1.0f);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("darkModeBackground", Float.valueOf(f2));
        jSONObject.put("darkModeForeground", Float.valueOf(f3));
        jSONObject.put("dialogBackground", Float.valueOf(f));
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "jsonObject.toString()");
        return string;
    }

    @JavascriptInterface
    /* renamed from: isNight, reason: from getter */
    public final boolean getIsNight() {
        return this.isNight;
    }
}
