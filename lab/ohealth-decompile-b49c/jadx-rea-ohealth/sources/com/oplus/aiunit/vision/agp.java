package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.net.UrlQuerySanitizer;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.annotation.ColorInt;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.platform.account.webview.constant.Constants;
import java.math.BigDecimal;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0015\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JS\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\n2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0016\u001a\u00020\u00152\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\u00020\u00152\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0018\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001c\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u001b\u0010 \u001a\u0004\u0018\u00010\u00042\b\b\u0001\u0010\u001f\u001a\u00020\bH\u0002¢\u0006\u0004\b \u0010!J'\u0010#\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\bH\u0002¢\u0006\u0004\b#\u0010$R\"\u0010)\u001a\n %*\u0004\u0018\u00010\u00040\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010&\u001a\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lcom/oplus/aiunit/vision/agp;", "", "<init>", "()V", "", "previousUa", "Landroid/content/Context;", "context", "", "primaryAttr", "Landroid/util/ArrayMap;", "attrMap", "", "isOpenSDK", "openBrand", "Lcom/oplus/aiunit/vision/yfp;", "d", "(Ljava/lang/String;Landroid/content/Context;ILandroid/util/ArrayMap;ZLjava/lang/String;)Lcom/oplus/aiunit/vision/yfp;", "Landroid/webkit/WebView;", "mWebView", "systemFit", "", "f", "(Landroid/webkit/WebView;Z)V", Constants.KEY_WEB_URL, "e", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "attr", "b", "(Landroid/content/Context;I)Ljava/lang/String;", "c", "color", "g", "(I)Ljava/lang/String;", "defaultColor", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;II)I", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "getCUR_BRAND$account_app_sdk_webview_release", "()Ljava/lang/String;", "CUR_BRAND", "account-app-sdk-webview_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWebViewHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebViewHelper.kt\ncom/platform/account/webview/util/WebViewHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,155:1\n1855#2,2:156\n*S KotlinDebug\n*F\n+ 1 WebViewHelper.kt\ncom/platform/account/webview/util/WebViewHelper\n*L\n92#1:156,2\n*E\n"})
/* loaded from: classes12.dex */
public final class agp {

    @NotNull
    public static final agp a = new agp();

    /* renamed from: b, reason: from kotlin metadata */
    public static final String CUR_BRAND = ixn.g("@mq|ix");

    public final int a(Context context, int attr, int defaultColor) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{attr});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "context.theme.obtainStyledAttributes(colorAttr)");
        int color = typedArrayObtainStyledAttributes.getColor(0, defaultColor);
        typedArrayObtainStyledAttributes.recycle();
        return color;
    }

    public final String b(Context context, int attr) {
        return g(a(context, attr, 0));
    }

    public final String c(Context context, int attr) {
        return g(a(context, attr, 0));
    }

    @NotNull
    public final yfp d(@Nullable String previousUa, @Nullable Context context, int primaryAttr, @NotNull ArrayMap<String, Integer> attrMap, boolean isOpenSDK, @Nullable String openBrand) {
        Intrinsics.checkNotNullParameter(attrMap, "attrMap");
        Intrinsics.checkNotNull(context);
        yfp builder = yfp.p(context, previousUa).g();
        if (isOpenSDK) {
            builder.b("isThird", "1");
            if (TextUtils.isEmpty(openBrand)) {
                builder.c(CUR_BRAND);
            } else {
                builder.c(openBrand);
            }
        } else {
            builder.b("isThird", "0");
            builder.c(sz1.a(context));
        }
        builder.b("hardwareType", kxn.a(context));
        builder.b("isMagicWindow", da.b(context) ? "1" : "0");
        builder.i("2");
        builder.e("UserCenter");
        builder.k(fg0.a(context));
        builder.l("1");
        builder.j("1");
        builder.h("1");
        builder.b(Constants.HEADER_UA_TALKBACKSTATE, jxn.c(context) ? "1" : "0");
        if (ubo.g()) {
            builder.f(b(context, primaryAttr), c(context, primaryAttr));
            Set<String> setKeySet = attrMap.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "attrMap.keys");
            for (String str : setKeySet) {
                Integer value = attrMap.get(str);
                if (value != null) {
                    agp agpVar = a;
                    Intrinsics.checkNotNullExpressionValue(value, "value");
                    builder.b(str, agpVar.g(agpVar.a(context, value.intValue(), 0)));
                }
            }
        }
        Intrinsics.checkNotNullExpressionValue(builder, "builder");
        return builder;
    }

    public final void e(@Nullable WebView mWebView, @Nullable String url) {
        if (TextUtils.isEmpty(url)) {
            return;
        }
        try {
            boolean zEquals = StringsKt.equals("true", new UrlQuerySanitizer(url).getValue("isHTSystemDarkMode"), true);
            if (ubo.f()) {
                f(mWebView, zEquals);
            }
        } catch (Exception unused) {
        }
    }

    public final void f(@Nullable WebView mWebView, boolean systemFit) {
        if (!ubo.f() || mWebView == null) {
            return;
        }
        mWebView.setBackgroundColor(0);
        mWebView.setForceDarkAllowed(systemFit);
        WebSettings settings = mWebView.getSettings();
        Intrinsics.checkNotNullExpressionValue(settings, "mWebView.settings");
        settings.setForceDark(systemFit ? 1 : 0);
    }

    public final String g(@ColorInt int color) {
        return "rgba(" + Color.red(color) + AbstractJsonLexerKt.COMMA + Color.green(color) + AbstractJsonLexerKt.COMMA + Color.blue(color) + AbstractJsonLexerKt.COMMA + new BigDecimal(Color.alpha(color) / 255.0d).setScale(2, 4).floatValue() + ')';
    }
}
