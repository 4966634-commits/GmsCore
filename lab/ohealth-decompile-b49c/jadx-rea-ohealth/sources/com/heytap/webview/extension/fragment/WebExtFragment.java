package com.heytap.webview.extension.fragment;

import android.app.DownloadManager;
import android.content.Context;
import android.content.Intent;
import android.content.MutableContextWrapper;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.os.Environment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.DownloadListener;
import android.webkit.SslErrorHandler;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.annotation.CallSuper;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleObserver;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.dataShare.StravaActivity;
import com.heytap.webview.extension.R$string;
import com.heytap.webview.extension.fragment.WebExtFragment;
import com.heytap.webview.extension.theme.H5ThemeHelper;
import com.oplus.aiunit.vision.l9n;
import com.oplus.aiunit.vision.ls9;
import com.oplus.aiunit.vision.mrn;
import com.oplus.aiunit.vision.nf5;
import com.oplus.aiunit.vision.nlo;
import com.oplus.aiunit.vision.wpn;
import com.oplus.aiunit.vision.ybn;
import com.oplus.aiunit.vision.yx9;
import com.oplus.aiunit.vision.zfp;
import com.oplus.aiunit.vision.zw9;
import com.oplus.aiunit.vision.zx9;
import com.platform.account.webview.constant.Constants;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u0082\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0004\u0092\u0001\u0093\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001e\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u001b*\u00020\u00062\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0014¢\u0006\u0004\b!\u0010\"J\u0019\u0010%\u001a\u00020\b2\b\u0010$\u001a\u0004\u0018\u00010#H\u0017¢\u0006\u0004\b%\u0010&J+\u0010,\u001a\u00020+2\u0006\u0010(\u001a\u00020'2\b\u0010*\u001a\u0004\u0018\u00010)2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b,\u0010-J+\u0010,\u001a\u00020\b2\b\u0010*\u001a\u0004\u0018\u00010)2\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010/\u001a\u00020.H\u0014¢\u0006\u0004\b,\u00100J\u001f\u00104\u001a\u00020\u00062\u0006\u00101\u001a\u00020+2\u0006\u00103\u001a\u000202H\u0004¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0015¢\u0006\u0004\b6\u0010\nJ\u000f\u00108\u001a\u000207H\u0014¢\u0006\u0004\b8\u00109J\u000f\u0010;\u001a\u00020:H\u0014¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020\b2\u0006\u0010=\u001a\u00020#H\u0017¢\u0006\u0004\b>\u0010&J\u0017\u0010@\u001a\u00020\b2\u0006\u0010?\u001a\u00020\u0012H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\bH\u0017¢\u0006\u0004\bB\u0010\u0005J\u000f\u0010C\u001a\u00020\bH\u0017¢\u0006\u0004\bC\u0010\u0005J\u000f\u0010D\u001a\u00020\bH\u0017¢\u0006\u0004\bD\u0010\u0005J\u000f\u0010E\u001a\u00020\bH\u0017¢\u0006\u0004\bE\u0010\u0005J\u0017\u0010H\u001a\u00020\b2\u0006\u0010G\u001a\u00020FH\u0017¢\u0006\u0004\bH\u0010IJ'\u0010O\u001a\u00020\b2\u0006\u0010K\u001a\u00020J2\u0006\u0010L\u001a\u0002022\u0006\u0010N\u001a\u00020MH\u0017¢\u0006\u0004\bO\u0010PJ-\u0010T\u001a\u00020\b2\u0006\u0010L\u001a\u0002022\f\u0010R\u001a\b\u0012\u0004\u0012\u00020\u000b0Q2\u0006\u0010N\u001a\u00020SH\u0016¢\u0006\u0004\bT\u0010UJ-\u0010X\u001a\u00020\b2\u0006\u0010L\u001a\u0002022\f\u0010R\u001a\b\u0012\u0004\u0012\u00020\u000b0Q2\u0006\u0010W\u001a\u00020VH\u0016¢\u0006\u0004\bX\u0010YJ\u0017\u0010[\u001a\u00020\b2\u0006\u0010N\u001a\u00020ZH\u0016¢\u0006\u0004\b[\u0010\\J\u0017\u0010]\u001a\u00020\b2\u0006\u0010N\u001a\u00020ZH\u0016¢\u0006\u0004\b]\u0010\\J)\u0010`\u001a\u00020\b2\u0006\u0010L\u001a\u0002022\u0006\u0010^\u001a\u0002022\b\u0010_\u001a\u0004\u0018\u00010JH\u0017¢\u0006\u0004\b`\u0010aJ\u0019\u0010c\u001a\u00020\b2\b\u0010b\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\bc\u0010\u000eJ\u0019\u0010f\u001a\u00020\b2\b\u0010e\u001a\u0004\u0018\u00010dH\u0016¢\u0006\u0004\bf\u0010gJ\u000f\u0010i\u001a\u00020\bH\u0000¢\u0006\u0004\bh\u0010\u0005J\u000f\u0010k\u001a\u00020\bH\u0000¢\u0006\u0004\bj\u0010\u0005J\u0017\u0010o\u001a\u00020\b2\u0006\u0010l\u001a\u000202H\u0000¢\u0006\u0004\bm\u0010nJ\u001f\u0010u\u001a\u00020\b2\u0006\u0010p\u001a\u0002022\u0006\u0010r\u001a\u00020qH\u0000¢\u0006\u0004\bs\u0010tJ\u001f\u0010z\u001a\u00020\b2\u0006\u0010w\u001a\u00020v2\u0006\u0010y\u001a\u00020xH\u0016¢\u0006\u0004\bz\u0010{J\u000f\u0010}\u001a\u00020|H\u0016¢\u0006\u0004\b}\u0010~J\u0010\u0010\u007f\u001a\u00020\u000bH\u0016¢\u0006\u0005\b\u007f\u0010\u0080\u0001R\u0017\u0010\u0081\u0001\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001a\u0010\u0084\u0001\u001a\u00030\u0083\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0007\u0010\u0086\u0001R\u001a\u0010\u0088\u0001\u001a\u00030\u0087\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u001b\u0010\u008a\u0001\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R&\u0010\u008d\u0001\u001a\u000f\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020M0\u008c\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R&\u0010\u008f\u0001\u001a\u000f\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020S0\u008c\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u008e\u0001R\u0017\u0010b\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bb\u0010\u0082\u0001R\u0019\u0010\u0090\u0001\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001¨\u0006\u0094\u0001"}, d2 = {"Lcom/heytap/webview/extension/fragment/WebExtFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/oplus/aiunit/vision/ls9;", "", "<init>", "()V", "Landroid/webkit/WebView;", "webView", "", "onConfigClient", "(Landroid/webkit/WebView;)V", "", Constants.KEY_WEB_URL, "download", "(Ljava/lang/String;)V", "Landroid/net/Uri;", "getUri", "()Landroid/net/Uri;", "", Constants.JsbConstants.METHOD_GO_BACK, "()Z", "goForward", "id", "Lorg/json/JSONObject;", "jsonObj", "callJsFunction", "(Ljava/lang/String;Lorg/json/JSONObject;)V", ExifInterface.GPS_DIRECTION_TRUE, "Ljava/lang/Class;", "clazz", "getWebView", "(Ljava/lang/Class;)Landroid/webkit/WebView;", "Lcom/oplus/aiunit/vision/zw9;", "onCreateStateViewAdapter", "()Lcom/oplus/aiunit/vision/zw9;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lcom/oplus/aiunit/vision/nlo;", "receiver", "(Landroid/view/ViewGroup;Landroid/os/Bundle;Lcom/oplus/aiunit/vision/nlo;)V", "root", "", "webViewId", "replaceWithSafeWebView", "(Landroid/view/View;I)Landroid/webkit/WebView;", "onConfigWebView", "Lcom/oplus/aiunit/vision/zfp;", "onCreateWebViewClient", "()Lcom/oplus/aiunit/vision/zfp;", "Lcom/heytap/webview/extension/fragment/WebChromeClient;", "onCreateWebChromeClient", "()Lcom/heytap/webview/extension/fragment/WebChromeClient;", "outState", "onSaveInstanceState", "saveState", "setWebViewSaveInstanceState", "(Z)V", "onStart", "onStop", "onDestroyView", "onDestroy", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "Landroid/content/Intent;", "intent", "requestCode", "Lcom/oplus/aiunit/vision/zx9;", "observer", "startActivityForResult", "(Landroid/content/Intent;ILcom/oplus/aiunit/vision/zx9;)V", "", "permissions", "Lcom/oplus/aiunit/vision/yx9;", "requestPermissions", "(I[Ljava/lang/String;Lcom/oplus/aiunit/vision/yx9;)V", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "Landroidx/lifecycle/LifecycleObserver;", "addLifecycleObserver", "(Landroidx/lifecycle/LifecycleObserver;)V", "removeLifecycleObserver", "resultCode", "data", "onActivityResult", "(IILandroid/content/Intent;)V", DBHealthReviewPlan.TITLE, "onReceivedTitle", "Landroid/graphics/Bitmap;", "icon", "onReceivedIcon", "(Landroid/graphics/Bitmap;)V", "onPageStarted$lib_webext_release", "onPageStarted", "onPageFinished$lib_webext_release", "onPageFinished", "progress", "onProgressChanged$lib_webext_release", "(I)V", "onProgressChanged", "errorCode", "", "description", "onReceivedError$lib_webext_release", "(ILjava/lang/CharSequence;)V", "onReceivedError", "Landroid/webkit/SslErrorHandler;", "handler", "Landroid/net/http/SslError;", StravaActivity.ERROR, "onReceivedSslError", "(Landroid/webkit/SslErrorHandler;Landroid/net/http/SslError;)V", "Lcom/oplus/aiunit/vision/mrn;", "getScreenProperties", "()Lcom/oplus/aiunit/vision/mrn;", "getScreenName", "()Ljava/lang/String;", "TAG", "Ljava/lang/String;", "Lcom/heytap/webview/extension/fragment/WebViewManager;", "webViewManager", "Lcom/heytap/webview/extension/fragment/WebViewManager;", "Landroid/webkit/WebView;", "Lcom/oplus/aiunit/vision/l9n;", "themeManager", "Lcom/oplus/aiunit/vision/l9n;", "stateViewAdapter", "Lcom/oplus/aiunit/vision/zw9;", "", "waitForResultObservers", "Ljava/util/Map;", "waitForPermissionObservers", "isWebViewSaveInstanceState", "Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "lib_webext_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWebExtFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebExtFragment.kt\ncom/heytap/webview/extension/fragment/WebExtFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,435:1\n1#2:436\n*E\n"})
/* loaded from: classes7.dex */
public class WebExtFragment extends Fragment implements ls9 {

    @Nullable
    private zw9 stateViewAdapter;
    private l9n themeManager;
    private Map<Integer, yx9> waitForPermissionObservers;
    private Map<Integer, zx9> waitForResultObservers;

    @Nullable
    private WebView webView;
    private WebViewManager webViewManager;

    @NotNull
    private final String TAG = "WebExtFragment";

    @NotNull
    private String title = "";
    private boolean isWebViewSaveInstanceState = true;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0012\u001a\u00028\u0000\"\b\b\u0000\u0010\r*\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/heytap/webview/extension/fragment/WebExtFragment$a;", "", "<init>", "()V", "Landroid/net/Uri;", "uri", "c", "(Landroid/net/Uri;)Lcom/heytap/webview/extension/fragment/WebExtFragment$a;", "Landroid/os/Bundle;", "bundle", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/os/Bundle;)Lcom/heytap/webview/extension/fragment/WebExtFragment$a;", "Lcom/heytap/webview/extension/fragment/WebExtFragment;", ExifInterface.GPS_DIRECTION_TRUE, "Landroid/content/Context;", "context", "Ljava/lang/Class;", "clazz", "b", "(Landroid/content/Context;Ljava/lang/Class;)Lcom/heytap/webview/extension/fragment/WebExtFragment;", "Landroid/os/Bundle;", "arguments", "lib_webext_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Bundle arguments = new Bundle();

        @NotNull
        public final a a(@Nullable Bundle bundle) {
            if (bundle != null) {
                this.arguments.putAll(bundle);
            }
            return this;
        }

        @NotNull
        public final <T extends WebExtFragment> T b(@NotNull Context context, @NotNull Class<T> clazz) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            Fragment fragmentInstantiate = Fragment.instantiate(context, clazz.getName(), this.arguments);
            Intrinsics.checkNotNull(fragmentInstantiate, "null cannot be cast to non-null type T of com.heytap.webview.extension.fragment.WebExtFragment.Builder.build");
            return (T) fragmentInstantiate;
        }

        @NotNull
        public final a c(@NotNull Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.arguments.putParcelable("$webext_fragment_uri", uri);
            return this;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/heytap/webview/extension/fragment/WebExtFragment$b;", "Lcom/oplus/aiunit/vision/mrn;", "<init>", "(Lcom/heytap/webview/extension/fragment/WebExtFragment;)V", "", "webFragmentUri", "Ljava/lang/String;", "getWebFragmentUri", "()Ljava/lang/String;", "fragmentTitle", "getFragmentTitle", "lib_webext_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class b implements mrn {

        @wpn(DBHealthReviewPlan.TITLE)
        @NotNull
        private final String fragmentTitle;

        @wpn("uri")
        @Nullable
        private final String webFragmentUri;

        public b() {
            Uri uri = WebExtFragment.this.getUri();
            this.webFragmentUri = uri != null ? uri.toString() : null;
            this.fragmentTitle = WebExtFragment.this.title;
        }
    }

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/heytap/webview/extension/fragment/WebExtFragment$c", "Lcom/oplus/aiunit/vision/yx9;", "", "", "permissions", "", "grantResults", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "([Ljava/lang/String;[I)V", "lib_webext_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class c implements yx9 {
        public final /* synthetic */ String b;

        public c(String str) {
            this.b = str;
        }

        @Override // com.oplus.aiunit.vision.yx9
        public void a(@NotNull String[] permissions, @NotNull int[] grantResults) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            Intrinsics.checkNotNullParameter(grantResults, "grantResults");
            Integer orNull = ArraysKt.getOrNull(grantResults, ArraysKt.indexOf(permissions, "android.permission.WRITE_EXTERNAL_STORAGE"));
            if (orNull == null || orNull.intValue() != 0) {
                Log.d(WebExtFragment.this.TAG, "下载路径无权访问");
            } else {
                Log.d(WebExtFragment.this.TAG, "开始点击下载");
                WebExtFragment.this.download(this.b);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void download(final String url) {
        ybn.j(ybn.a, false, new Function0<Unit>() { // from class: com.heytap.webview.extension.fragment.WebExtFragment.download.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                Object objM4889constructorimpl;
                try {
                    Log.d(WebExtFragment.this.TAG, "download");
                    String str = url;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        objM4889constructorimpl = Result.m4889constructorimpl(Uri.parse(str).getLastPathSegment());
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
                        objM4889constructorimpl = "unKnow";
                    }
                    DownloadManager.Request request = new DownloadManager.Request(Uri.parse(url));
                    request.setNotificationVisibility(1);
                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, (String) objM4889constructorimpl);
                    Context context = WebExtFragment.this.getContext();
                    DownloadManager downloadManager = (DownloadManager) (context != null ? context.getSystemService("download") : null);
                    Intrinsics.checkNotNull(downloadManager);
                    downloadManager.enqueue(request);
                    ybn ybnVar = ybn.a;
                    final WebExtFragment webExtFragment = WebExtFragment.this;
                    ybn.n(ybnVar, false, new Function0<Unit>() { // from class: com.heytap.webview.extension.fragment.WebExtFragment.download.1.1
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
                            Toast.makeText(webExtFragment.getContext(), R$string.webext_downloading, 0).show();
                        }
                    }, 1, null);
                } catch (Exception e) {
                    Log.e(WebExtFragment.this.TAG, String.valueOf(e.getMessage()));
                    ybn ybnVar2 = ybn.a;
                    final WebExtFragment webExtFragment2 = WebExtFragment.this;
                    ybn.n(ybnVar2, false, new Function0<Unit>() { // from class: com.heytap.webview.extension.fragment.WebExtFragment.download.1.2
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
                            Toast.makeText(webExtFragment2.getContext(), R$string.webext_download_failed, 0).show();
                        }
                    }, 1, null);
                }
            }
        }, 1, null);
    }

    private final void onConfigClient(WebView webView) {
        webView.setWebViewClient(onCreateWebViewClient());
        webView.setWebChromeClient(onCreateWebChromeClient());
        webView.setDownloadListener(new DownloadListener() { // from class: com.oplus.aiunit.vision.vfp
            @Override // android.webkit.DownloadListener
            public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                WebExtFragment.onConfigClient$lambda$1(this.a, str, str2, str3, str4, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onConfigClient$lambda$1(WebExtFragment this$0, String str, String str2, String str3, String str4, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (ContextCompat.checkSelfPermission(this$0.requireContext(), "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            this$0.requestPermissions(1, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, this$0.new c(str));
        } else {
            this$0.download(str);
        }
    }

    public void addLifecycleObserver(@NotNull LifecycleObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        super.getLifecycle().addObserver(observer);
    }

    public final void callJsFunction(@NotNull String id, @Nullable JSONObject jsonObj) {
        Intrinsics.checkNotNullParameter(id, "id");
        StringBuilder sb = new StringBuilder();
        sb.append("if(window.heytapCall){window.heytapCall('");
        sb.append(id);
        sb.append("', ");
        Object obj = jsonObj;
        if (jsonObj == null) {
            obj = "{}";
        }
        sb.append(obj);
        sb.append(");}");
        String string = sb.toString();
        WebView webView = this.webView;
        if (webView != null) {
            webView.evaluateJavascript(string, null);
        }
    }

    @NotNull
    public String getScreenName() {
        return "WebExtView";
    }

    @NotNull
    public mrn getScreenProperties() {
        return new b();
    }

    @Nullable
    public final Uri getUri() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return (Uri) arguments.getParcelable("$webext_fragment_uri");
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.ls9
    @Nullable
    public <T extends WebView> T getWebView(@NotNull Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) this.webView;
    }

    public final boolean goBack() {
        WebView webView = this.webView;
        if (webView == null || !webView.canGoBack()) {
            return false;
        }
        WebView webView2 = this.webView;
        if (webView2 != null) {
            webView2.goBack();
        }
        return true;
    }

    public final boolean goForward() {
        WebView webView = this.webView;
        if (webView == null || !webView.canGoForward()) {
            return false;
        }
        WebView webView2 = this.webView;
        if (webView2 != null) {
            webView2.goForward();
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    @CallSuper
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        Map<Integer, zx9> map = this.waitForResultObservers;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("waitForResultObservers");
            map = null;
        }
        zx9 zx9VarRemove = map.remove(Integer.valueOf(requestCode));
        if (zx9VarRemove != null) {
            zx9VarRemove.a(resultCode, data);
        }
    }

    @CallSuper
    public void onConfigWebView(@NotNull WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        webView.setBackgroundColor(0);
        WebSettings settings = webView.getSettings();
        Intrinsics.checkNotNullExpressionValue(settings, "webView.settings");
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NORMAL);
        settings.setJavaScriptEnabled(true);
        settings.setCacheMode(-1);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setBuiltInZoomControls(true);
        settings.setSupportZoom(false);
        settings.setLoadsImagesAutomatically(true);
        settings.setBlockNetworkLoads(false);
        settings.setAllowFileAccess(false);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        settings.setAllowContentAccess(false);
        settings.setMixedContentMode(2);
        webView.setForceDarkAllowed(false);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    @CallSuper
    public void onConfigurationChanged(@NotNull Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            H5ThemeHelper.h(activity, newConfig);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @CallSuper
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(this.TAG, "WebExtFragment onCreate");
        this.webViewManager = new WebViewManager(this);
        this.themeManager = new l9n();
        this.stateViewAdapter = onCreateStateViewAdapter();
        this.waitForResultObservers = new LinkedHashMap();
        this.waitForPermissionObservers = new LinkedHashMap();
    }

    @NotNull
    public zw9 onCreateStateViewAdapter() {
        return new nf5(this);
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Log.d(this.TAG, "WebExtFragment onCreateView");
        nlo nloVar = new nlo();
        onCreateView(container, savedInstanceState, nloVar);
        this.webView = nloVar.c();
        onConfigWebView(nloVar.c());
        onConfigClient(nloVar.c());
        l9n l9nVar = this.themeManager;
        WebViewManager webViewManager = null;
        if (l9nVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("themeManager");
            l9nVar = null;
        }
        l9nVar.b(nloVar.c(), getArguments());
        WebViewManager webViewManager2 = this.webViewManager;
        if (webViewManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webViewManager");
        } else {
            webViewManager = webViewManager2;
        }
        webViewManager.j(nloVar.c(), getArguments(), savedInstanceState);
        zw9 zw9Var = this.stateViewAdapter;
        if (zw9Var != null) {
            zw9Var.c(nloVar.b(), savedInstanceState);
        }
        return nloVar.a();
    }

    @NotNull
    public WebChromeClient onCreateWebChromeClient() {
        return new WebChromeClient(this);
    }

    @NotNull
    public zfp onCreateWebViewClient() {
        return new zfp(this);
    }

    @Override // androidx.fragment.app.Fragment
    @CallSuper
    public void onDestroy() {
        super.onDestroy();
        this.stateViewAdapter = null;
    }

    @Override // androidx.fragment.app.Fragment
    @CallSuper
    public void onDestroyView() {
        super.onDestroyView();
        WebView webView = this.webView;
        if (webView != null) {
            webView.setWebViewClient(new WebViewClient());
            webView.setWebChromeClient(null);
            webView.setDownloadListener(null);
            webView.removeJavascriptInterface("HeytapTheme");
        }
        WebViewManager webViewManager = this.webViewManager;
        if (webViewManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webViewManager");
            webViewManager = null;
        }
        webViewManager.k();
        WebView webView2 = this.webView;
        if (webView2 != null) {
            Context context = webView2.getContext();
            MutableContextWrapper mutableContextWrapper = context instanceof MutableContextWrapper ? (MutableContextWrapper) context : null;
            if (mutableContextWrapper != null) {
                mutableContextWrapper.setBaseContext(webView2.getContext().getApplicationContext());
            }
        }
        l9n l9nVar = this.themeManager;
        if (l9nVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("themeManager");
            l9nVar = null;
        }
        l9nVar.c();
        zw9 zw9Var = this.stateViewAdapter;
        if (zw9Var != null) {
            zw9Var.onDestroy();
        }
        Map<Integer, zx9> map = this.waitForResultObservers;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("waitForResultObservers");
            map = null;
        }
        map.clear();
        Map<Integer, yx9> map2 = this.waitForPermissionObservers;
        if (map2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("waitForPermissionObservers");
            map2 = null;
        }
        map2.clear();
        this.webView = null;
    }

    public final void onPageFinished$lib_webext_release() {
        zw9 zw9Var = this.stateViewAdapter;
        if (zw9Var != null) {
            zw9Var.d();
        }
    }

    public final void onPageStarted$lib_webext_release() {
        WebViewManager webViewManager = this.webViewManager;
        if (webViewManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webViewManager");
            webViewManager = null;
        }
        webViewManager.l();
        zw9 zw9Var = this.stateViewAdapter;
        if (zw9Var != null) {
            zw9Var.a();
        }
    }

    public final void onProgressChanged$lib_webext_release(int progress) {
        zw9 zw9Var = this.stateViewAdapter;
        if (zw9Var != null) {
            zw9Var.e(progress);
        }
    }

    public final void onReceivedError$lib_webext_release(int errorCode, @NotNull CharSequence description) {
        Intrinsics.checkNotNullParameter(description, "description");
        zw9 zw9Var = this.stateViewAdapter;
        if (zw9Var != null) {
            zw9Var.b(errorCode, description);
        }
    }

    public void onReceivedIcon(@Nullable Bitmap icon) {
    }

    public void onReceivedSslError(@NotNull SslErrorHandler handler, @NotNull SslError error) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(error, "error");
        handler.cancel();
    }

    public void onReceivedTitle(@Nullable String title) {
        if (title != null) {
            this.title = title;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int requestCode, @NotNull String[] permissions, @NotNull int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        Map<Integer, yx9> map = this.waitForPermissionObservers;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("waitForPermissionObservers");
            map = null;
        }
        yx9 yx9VarRemove = map.remove(Integer.valueOf(requestCode));
        if (yx9VarRemove != null) {
            yx9VarRemove.a(permissions, grantResults);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @CallSuper
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        if (this.isWebViewSaveInstanceState) {
            WebViewManager webViewManager = this.webViewManager;
            if (webViewManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webViewManager");
                webViewManager = null;
            }
            webViewManager.o(outState);
        }
        zw9 zw9Var = this.stateViewAdapter;
        if (zw9Var != null) {
            zw9Var.onSaveInstanceState(outState);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @CallSuper
    public void onStart() {
        super.onStart();
        WebViewManager webViewManager = this.webViewManager;
        if (webViewManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webViewManager");
            webViewManager = null;
        }
        webViewManager.n();
        zw9 zw9Var = this.stateViewAdapter;
        if (zw9Var != null) {
            zw9Var.onResume();
        }
    }

    @Override // androidx.fragment.app.Fragment
    @CallSuper
    public void onStop() {
        super.onStop();
        WebViewManager webViewManager = this.webViewManager;
        if (webViewManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webViewManager");
            webViewManager = null;
        }
        webViewManager.m();
        zw9 zw9Var = this.stateViewAdapter;
        if (zw9Var != null) {
            zw9Var.onPause();
        }
    }

    public void removeLifecycleObserver(@NotNull LifecycleObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        super.getLifecycle().removeObserver(observer);
    }

    @NotNull
    public final WebView replaceWithSafeWebView(@NotNull View root, int webViewId) {
        Context applicationContext;
        Intrinsics.checkNotNullParameter(root, "root");
        View viewFindViewById = root.findViewById(webViewId);
        if (viewFindViewById == null) {
            throw new IllegalStateException("View with id " + webViewId + " not found in layout");
        }
        ViewParent parent = viewFindViewById.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null) {
            throw new IllegalStateException("WebView must have a ViewGroup parent");
        }
        int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById);
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        viewGroup.removeView(viewFindViewById);
        Context context = getContext();
        if (context == null || (applicationContext = context.getApplicationContext()) == null) {
            applicationContext = requireActivity().getApplicationContext();
        }
        WebView webView = new WebView(new MutableContextWrapper(applicationContext));
        webView.setId(webViewId);
        if (layoutParams != null) {
            viewGroup.addView(webView, iIndexOfChild, layoutParams);
            return webView;
        }
        viewGroup.addView(webView, iIndexOfChild);
        return webView;
    }

    public void requestPermissions(int requestCode, @NotNull String[] permissions, @NotNull yx9 observer) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(observer, "observer");
        Map<Integer, yx9> map = this.waitForPermissionObservers;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("waitForPermissionObservers");
            map = null;
        }
        map.put(Integer.valueOf(requestCode), observer);
        super.requestPermissions(permissions, requestCode);
    }

    public void setWebViewSaveInstanceState(boolean saveState) {
        this.isWebViewSaveInstanceState = saveState;
    }

    @CallSuper
    public void startActivityForResult(@NotNull Intent intent, int requestCode, @NotNull zx9 observer) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(observer, "observer");
        Map<Integer, zx9> map = this.waitForResultObservers;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("waitForResultObservers");
            map = null;
        }
        map.put(Integer.valueOf(requestCode), observer);
        startActivityForResult(intent, requestCode);
    }

    public void onCreateView(@Nullable ViewGroup container, @Nullable Bundle savedInstanceState, @NotNull nlo receiver) {
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Context context = getContext();
        if (context != null) {
            WebView webView = new WebView(new MutableContextWrapper(context.getApplicationContext()));
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.addView(webView, -1, -1);
            ViewGroup frameLayout2 = new FrameLayout(context);
            frameLayout.addView(frameLayout2, -1, -1);
            receiver.d(frameLayout).e(frameLayout2).f(webView);
        }
    }
}
