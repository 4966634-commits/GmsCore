package com.platform.account.webview.fragment;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.provider.Settings;
import android.text.Html;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.URLUtil;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.activity.OnBackPressedCallback;
import androidx.annotation.Keep;
import androidx.annotation.LayoutRes;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.dataShare.StravaActivity;
import com.heytap.webview.extension.fragment.WebChromeClient;
import com.heytap.webview.extension.fragment.WebExtFragment;
import com.heytap.webview.extension.theme.H5ThemeHelper;
import com.oplus.aiunit.vision.agp;
import com.oplus.aiunit.vision.bt9;
import com.oplus.aiunit.vision.js9;
import com.oplus.aiunit.vision.lm;
import com.oplus.aiunit.vision.mia;
import com.oplus.aiunit.vision.mln;
import com.oplus.aiunit.vision.nlo;
import com.oplus.aiunit.vision.q4o;
import com.oplus.aiunit.vision.rtc;
import com.oplus.aiunit.vision.sm;
import com.oplus.aiunit.vision.tm;
import com.oplus.aiunit.vision.ubo;
import com.oplus.aiunit.vision.ug0;
import com.oplus.aiunit.vision.utc;
import com.oplus.aiunit.vision.wia;
import com.oplus.aiunit.vision.xtn;
import com.oplus.aiunit.vision.yfp;
import com.oplus.aiunit.vision.zfp;
import com.platform.account.webview.R$color;
import com.platform.account.webview.R$id;
import com.platform.account.webview.R$layout;
import com.platform.account.webview.R$menu;
import com.platform.account.webview.R$string;
import com.platform.account.webview.activity.BaseWebViewActivity;
import com.platform.account.webview.api.IWebLogCallback;
import com.platform.account.webview.api.IWebViewCallback;
import com.platform.account.webview.api.WebViewError;
import com.platform.account.webview.api.WebViewManager;
import com.platform.account.webview.api.config.InitConfig;
import com.platform.account.webview.api.config.WebViewConfig;
import com.platform.account.webview.constant.Constants;
import com.platform.account.webview.event.JSSetClientTitleEvent;
import com.platform.account.webview.fragment.BaseWebViewFragment;
import com.platform.account.webview.observer.ClientTitleObserver;
import com.platform.account.webview.util.WebViewDownloadManager;
import com.platform.account.webview.webview.AccountPanelWebView;
import com.platform.account.webview.webview.AccountWebView;
import com.platform.account.webview.widget.NetStatusErrorView;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

@Keep
@Metadata(d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010$\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\b'\u0018\u0000 ³\u00012\u00020\u00012\u00020\u0002:\u0006´\u0001µ\u0001¶\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0004J\u0019\u0010\f\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000f\u001a\u0004\u0018\u00010\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0004J!\u0010\u001c\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001b\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010 \u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0003¢\u0006\u0004\b \u0010!J#\u0010&\u001a\u00020\b2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\bH\u0002¢\u0006\u0004\b(\u0010\u0004J\u0011\u0010*\u001a\u0004\u0018\u00010)H&¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0013H&¢\u0006\u0004\b,\u0010\u0015J\u001b\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00130-H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00102\u001a\u00020\b2\u0006\u00101\u001a\u000200H&¢\u0006\u0004\b2\u00103J\u0017\u00106\u001a\u00020\b2\u0006\u00105\u001a\u000204H&¢\u0006\u0004\b6\u00107J\r\u00108\u001a\u000204¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u000204H\u0016¢\u0006\u0004\b:\u00109J\u000f\u0010<\u001a\u0004\u0018\u00010;¢\u0006\u0004\b<\u0010=J\u0017\u0010@\u001a\u00020\b2\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b@\u0010AJ\u0019\u0010D\u001a\u00020\b2\b\u0010C\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\bH\u0016¢\u0006\u0004\bF\u0010\u0004J+\u0010K\u001a\u00020\b2\b\u0010H\u001a\u0004\u0018\u00010G2\b\u0010C\u001a\u0004\u0018\u00010B2\u0006\u0010J\u001a\u00020IH\u0014¢\u0006\u0004\bK\u0010LJ\r\u0010M\u001a\u00020\b¢\u0006\u0004\bM\u0010\u0004J!\u0010P\u001a\u00020\b2\u0006\u0010O\u001a\u00020N2\b\u0010C\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0004\bP\u0010QJ\u0017\u0010T\u001a\u0002042\u0006\u0010S\u001a\u00020RH\u0016¢\u0006\u0004\bT\u0010UJ\u000f\u0010V\u001a\u00020\nH\u0016¢\u0006\u0004\bV\u0010WJ#\u0010X\u001a\u00020\b2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010%\u001a\u0004\u0018\u00010$H\u0007¢\u0006\u0004\bX\u0010'J#\u0010Y\u001a\u00020\b2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010%\u001a\u0004\u0018\u00010$H\u0007¢\u0006\u0004\bY\u0010'J\u000f\u0010[\u001a\u00020ZH\u0014¢\u0006\u0004\b[\u0010\\J\u000f\u0010^\u001a\u00020]H\u0014¢\u0006\u0004\b^\u0010_J\u001d\u0010a\u001a\u00020\b2\u0006\u0010O\u001a\u00020\u00192\u0006\u0010`\u001a\u00020\n¢\u0006\u0004\ba\u0010bJ#\u0010c\u001a\u00020\b2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010%\u001a\u0004\u0018\u00010$H\u0007¢\u0006\u0004\bc\u0010'J#\u0010d\u001a\u00020\b2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010%\u001a\u0004\u0018\u00010$H\u0007¢\u0006\u0004\bd\u0010'J\u0017\u0010g\u001a\u00020\b2\u0006\u0010f\u001a\u00020eH\u0016¢\u0006\u0004\bg\u0010hJ\u000f\u0010i\u001a\u00020\bH\u0016¢\u0006\u0004\bi\u0010\u0004J\u000f\u0010j\u001a\u00020\bH\u0016¢\u0006\u0004\bj\u0010\u0004J#\u0010k\u001a\u00020\b2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010%\u001a\u0004\u0018\u00010$H\u0007¢\u0006\u0004\bk\u0010'J#\u0010l\u001a\u00020\b2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010%\u001a\u0004\u0018\u00010$H\u0007¢\u0006\u0004\bl\u0010'J!\u0010m\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010$H\u0007¢\u0006\u0004\bm\u0010'J\u0017\u0010o\u001a\u00020\b2\u0006\u0010n\u001a\u000204H\u0016¢\u0006\u0004\bo\u00107J)\u0010u\u001a\u00020\b2\u0006\u0010p\u001a\u00020\n2\u0006\u0010q\u001a\u00020\n2\b\b\u0002\u0010r\u001a\u000204H\u0000¢\u0006\u0004\bs\u0010tJ+\u0010r\u001a\u0002042\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010w\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0vH\u0000¢\u0006\u0004\bx\u0010yJ\u0015\u0010{\u001a\u00020\b2\u0006\u0010z\u001a\u00020\u0013¢\u0006\u0004\b{\u0010|R\u0016\u0010}\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R\u0017\u0010\u007f\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u001b\u0010\u0081\u0001\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0019\u0010\u0083\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0080\u0001R\u001b\u0010\u0084\u0001\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001b\u0010\u0086\u0001\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001b\u0010\u0088\u0001\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R+\u0010\u008a\u0001\u001a\u0004\u0018\u00010G8\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u008a\u0001\u0010\u0089\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001\"\u0006\b\u008d\u0001\u0010\u008e\u0001R,\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u008f\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001\"\u0006\b\u0094\u0001\u0010\u0095\u0001R\u001b\u0010\u0096\u0001\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0085\u0001R*\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u00058\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\b\u0097\u0001\u0010\u0098\u0001\u001a\u0005\b\u0099\u0001\u0010\u0007\"\u0006\b\u009a\u0001\u0010\u009b\u0001R\u001b\u0010\u009c\u0001\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u0080\u0001R\u0018\u0010\u009d\u0001\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009d\u0001\u0010~R\u0019\u0010\u009e\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R\u001c\u0010¡\u0001\u001a\u0005\u0018\u00010 \u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u001b\u0010£\u0001\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u001b\u0010¥\u0001\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010¤\u0001R\u001c\u0010§\u0001\u001a\u0005\u0018\u00010¦\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R\u0018\u0010©\u0001\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b©\u0001\u0010~R\u0018\u0010ª\u0001\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bª\u0001\u0010~R&\u0010«\u0001\u001a\u0002048\u0004@\u0004X\u0084\u000e¢\u0006\u0015\n\u0005\b«\u0001\u0010~\u001a\u0005\b¬\u0001\u00109\"\u0005\b\u00ad\u0001\u00107R&\u0010®\u0001\u001a\u0002048\u0004@\u0004X\u0084\u000e¢\u0006\u0015\n\u0005\b®\u0001\u0010~\u001a\u0005\b¯\u0001\u00109\"\u0005\b°\u0001\u00107R\u001b\u0010±\u0001\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001¨\u0006·\u0001"}, d2 = {"Lcom/platform/account/webview/fragment/BaseWebViewFragment;", "Lcom/heytap/webview/extension/fragment/WebExtFragment;", "Lcom/oplus/aiunit/vision/bt9;", "<init>", "()V", "Lcom/platform/account/webview/webview/AccountWebView;", "getContentView", "()Lcom/platform/account/webview/webview/AccountWebView;", "", "dealParam", "", Constants.KEY_WEB_URL, "dealUrlParam", "(Ljava/lang/String;)V", "previousUa", "customUaString", "(Ljava/lang/String;)Ljava/lang/String;", "setWebViewHeight", "doSetWebViewHeight", "", "getLayoutRes", "()I", "initLayoutType", "initMenu", "reLoad", "Landroid/webkit/WebView;", "webView", StravaActivity.ERROR, "dealWithError", "(Landroid/webkit/WebView;I)V", "Landroid/webkit/WebSettings;", "webSettings", "setWebViewSettings", "(Landroid/webkit/WebSettings;)V", "Lcom/heytap/webview/extension/jsapi/a;", "apiObject", "Lcom/oplus/aiunit/vision/js9;", "callback", "openNewWebViewActivity", "(Lcom/heytap/webview/extension/jsapi/a;Lcom/oplus/aiunit/vision/js9;)V", "fixColorOnUiModeChange", "Landroidx/appcompat/widget/Toolbar;", "getToolbar", "()Landroidx/appcompat/widget/Toolbar;", "getColorPrimaryAttr", "Landroid/util/ArrayMap;", "getAppColorAttrs", "()Landroid/util/ArrayMap;", "", "size", "setTextTitleSize", "(F)V", "", "isCenter", "setIsTitleCenterStyle", "(Z)V", "isPanel", "()Z", "isAvailable", "Landroid/os/ResultReceiver;", "getResultReceiver", "()Landroid/os/ResultReceiver;", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", Constants.JS_ACTION_ON_RESUME, "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "Lcom/oplus/aiunit/vision/nlo;", "receiver", "onCreateView", "(Landroid/view/ViewGroup;Landroid/os/Bundle;Lcom/oplus/aiunit/vision/nlo;)V", "checkWebViewBack", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "getBusinessModule", "()Ljava/lang/String;", "onJsFinish", Constants.JsbConstants.METHOD_SET_PAGE_CONFIG, "Lcom/heytap/webview/extension/fragment/WebChromeClient;", "onCreateWebChromeClient", "()Lcom/heytap/webview/extension/fragment/WebChromeClient;", "Lcom/oplus/aiunit/vision/zfp;", "onCreateWebViewClient", "()Lcom/oplus/aiunit/vision/zfp;", DBHealthReviewPlan.TITLE, "setToolBarTitle", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "onOpenAndObserveWebView", "onOpenWebView", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onDestroyView", "onDestroy", Constants.JsbConstants.METHOD_ON_DOMLOAD_FINISH, Constants.JsbConstants.METHOD_REFRESH, Constants.JsbConstants.METHOD_SET_CLIENT_TITLE, "hidden", "onHiddenChanged", "methodName", "errorMsg", "needAddLog", "addErrorLog$account_app_sdk_webview_release", "(Ljava/lang/String;Ljava/lang/String;Z)V", "addErrorLog", "", "header", "needAddLog$account_app_sdk_webview_release", "(Ljava/lang/String;Ljava/util/Map;)Z", "color", "setErrorViewBackground", "(I)V", "mIsPanel", "Z", "mUrl", "Ljava/lang/String;", "mResultReceiver", "Landroid/os/ResultReceiver;", "mBusinessModule", "mRootView", "Landroid/view/View;", "mToolbar", "Landroidx/appcompat/widget/Toolbar;", "mToolbarLayout", "Landroid/view/ViewGroup;", "mContentLayout", "getMContentLayout", "()Landroid/view/ViewGroup;", "setMContentLayout", "(Landroid/view/ViewGroup;)V", "Lcom/platform/account/webview/widget/NetStatusErrorView;", "mNetStatusErrorView", "Lcom/platform/account/webview/widget/NetStatusErrorView;", "getMNetStatusErrorView", "()Lcom/platform/account/webview/widget/NetStatusErrorView;", "setMNetStatusErrorView", "(Lcom/platform/account/webview/widget/NetStatusErrorView;)V", "mToolbarDivider", "mWebView", "Lcom/platform/account/webview/webview/AccountWebView;", "getMWebView", "setMWebView", "(Lcom/platform/account/webview/webview/AccountWebView;)V", "mUrlHtTitle", "mCanGoBack", "mToolBarType", "I", "Landroid/view/Menu;", "mMenu", "Landroid/view/Menu;", "mMenuItemBack", "Landroid/view/MenuItem;", "mMenuItemNext", "Lcom/platform/account/webview/observer/ClientTitleObserver;", "mClientTitleObserver", "Lcom/platform/account/webview/observer/ClientTitleObserver;", "isFragmentHide", "isStatusBarTextColorLight", "mIsInterceptBack", "getMIsInterceptBack", "setMIsInterceptBack", "mEnableBrowserBack", "getMEnableBrowserBack", "setMEnableBrowserBack", "errorCode", "Ljava/lang/Integer;", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "c", "account-app-sdk-webview_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseWebViewFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseWebViewFragment.kt\ncom/platform/account/webview/fragment/BaseWebViewFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,993:1\n1855#2,2:994\n*S KotlinDebug\n*F\n+ 1 BaseWebViewFragment.kt\ncom/platform/account/webview/fragment/BaseWebViewFragment\n*L\n304#1:994,2\n*E\n"})
/* loaded from: classes12.dex */
public abstract class BaseWebViewFragment extends WebExtFragment implements bt9 {
    private static final int ERROR_CODE_CANCELED = 5173;
    private static final int ERROR_CODE_FAILED = 3;

    @NotNull
    private static final String KEY_CAN_GO_BACK = "canGoBack";

    @NotNull
    private static final String KEY_CLOSE_TYPE = "type";

    @NotNull
    private static final String KEY_CLOSE_TYPE_BACK = "back";

    @NotNull
    private static final String KEY_CLOSE_TYPE_CLOSE = "close";

    @NotNull
    private static final String KEY_HT_TITLE = "htTitle";

    @NotNull
    private static final String KEY_TOOLBAR_TYPE = "toolbarType";

    @NotNull
    public static final String TAG = "BaseWebViewFragment";

    @Nullable
    private Integer errorCode;
    private boolean isFragmentHide;
    private boolean isStatusBarTextColorLight;

    @Nullable
    private ClientTitleObserver mClientTitleObserver;

    @Nullable
    private ViewGroup mContentLayout;
    private boolean mEnableBrowserBack;
    private boolean mIsInterceptBack;
    private boolean mIsPanel;

    @Nullable
    private Menu mMenu;

    @Nullable
    private MenuItem mMenuItemBack;

    @Nullable
    private MenuItem mMenuItemNext;

    @Nullable
    private NetStatusErrorView mNetStatusErrorView;

    @Nullable
    private ResultReceiver mResultReceiver;

    @Nullable
    private View mRootView;

    @Nullable
    private Toolbar mToolbar;

    @Nullable
    private View mToolbarDivider;

    @Nullable
    private ViewGroup mToolbarLayout;

    @Nullable
    private AccountWebView mWebView;

    @NotNull
    private String mUrl = "";

    @NotNull
    private String mBusinessModule = "";

    @Nullable
    private String mUrlHtTitle = "";
    private boolean mCanGoBack = true;
    private int mToolBarType = 2;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/platform/account/webview/fragment/BaseWebViewFragment$a;", "Lcom/oplus/aiunit/vision/sm;", "Lcom/platform/account/webview/fragment/BaseWebViewFragment;", "baseFragment", "<init>", "(Lcom/platform/account/webview/fragment/BaseWebViewFragment;)V", "Landroid/webkit/WebView;", "view", "", DBHealthReviewPlan.TITLE, "", "onReceivedTitle", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "d", "Lcom/platform/account/webview/fragment/BaseWebViewFragment;", "account-app-sdk-webview_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static class a extends sm {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final BaseWebViewFragment baseFragment;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull BaseWebViewFragment baseFragment) {
            super(baseFragment);
            Intrinsics.checkNotNullParameter(baseFragment, "baseFragment");
            this.baseFragment = baseFragment;
        }

        @Override // com.heytap.webview.extension.fragment.WebChromeClient, android.webkit.WebChromeClient
        public void onReceivedTitle(@NotNull WebView view, @Nullable String title) {
            Intrinsics.checkNotNullParameter(view, "view");
            super.onReceivedTitle(view, title);
            BaseWebViewFragment baseWebViewFragment = this.baseFragment;
            Intrinsics.checkNotNull(title);
            baseWebViewFragment.setToolBarTitle(view, title);
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/platform/account/webview/fragment/BaseWebViewFragment$d", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "", "onGlobalLayout", "()V", "account-app-sdk-webview_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBaseWebViewFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseWebViewFragment.kt\ncom/platform/account/webview/fragment/BaseWebViewFragment$doSetWebViewHeight$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,993:1\n260#2:994\n*S KotlinDebug\n*F\n+ 1 BaseWebViewFragment.kt\ncom/platform/account/webview/fragment/BaseWebViewFragment$doSetWebViewHeight$1\n*L\n398#1:994\n*E\n"})
    public static final class d implements ViewTreeObserver.OnGlobalLayoutListener {
        public d() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            BaseWebViewFragment.this.requireView().getViewTreeObserver().removeOnGlobalLayoutListener(this);
            ViewGroup viewGroup = BaseWebViewFragment.this.mToolbarLayout;
            int measuredHeight = 0;
            if (viewGroup != null && viewGroup.getVisibility() == 0) {
                measuredHeight = viewGroup.getMeasuredHeight();
            }
            int measuredHeight2 = BaseWebViewFragment.this.requireView().getMeasuredHeight();
            AccountWebView mWebView = BaseWebViewFragment.this.getMWebView();
            Intrinsics.checkNotNull(mWebView, "null cannot be cast to non-null type com.platform.account.webview.webview.AccountPanelWebView");
            ((AccountPanelWebView) mWebView).setFixHeight(measuredHeight2 - measuredHeight);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/platform/account/webview/fragment/BaseWebViewFragment$e", "Lcom/oplus/aiunit/vision/rtc;", "Landroid/view/View;", "v", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/view/View;)V", "account-app-sdk-webview_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class e extends rtc {
        public e() {
        }

        public static final void c(BaseWebViewFragment this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            if (this$0.isAdded()) {
                this$0.reLoad();
            }
        }

        @Override // com.oplus.aiunit.vision.rtc
        public void a(@Nullable View v) {
            BaseWebViewFragment.this.errorCode = null;
            NetStatusErrorView mNetStatusErrorView = BaseWebViewFragment.this.getMNetStatusErrorView();
            if (mNetStatusErrorView != null) {
                mNetStatusErrorView.h();
            }
            NetStatusErrorView mNetStatusErrorView2 = BaseWebViewFragment.this.getMNetStatusErrorView();
            if (mNetStatusErrorView2 != null) {
                final BaseWebViewFragment baseWebViewFragment = BaseWebViewFragment.this;
                mNetStatusErrorView2.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.ph1
                    @Override // java.lang.Runnable
                    public final void run() {
                        BaseWebViewFragment.e.c(baseWebViewFragment);
                    }
                }, 150L);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/platform/account/webview/fragment/BaseWebViewFragment$f", "Lcom/platform/account/webview/fragment/BaseWebViewFragment$a;", "account-app-sdk-webview_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class f extends a {
        public f(BaseWebViewFragment baseWebViewFragment) {
            super(baseWebViewFragment);
        }
    }

    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/platform/account/webview/fragment/BaseWebViewFragment$g", "Lcom/platform/account/webview/fragment/BaseWebViewFragment$b;", "account-app-sdk-webview_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class g extends b {
        public g(BaseWebViewFragment baseWebViewFragment) {
            super(baseWebViewFragment);
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/platform/account/webview/fragment/BaseWebViewFragment$h", "Lcom/platform/account/webview/api/IWebViewCallback;", "", "data", "", "onSuccess", "(Ljava/lang/String;)V", "", "errorCode", "message", "onError", "(ILjava/lang/String;)V", "account-app-sdk-webview_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class h implements IWebViewCallback {
        public final /* synthetic */ js9 a;

        public h(js9 js9Var) {
            this.a = js9Var;
        }

        @Override // com.platform.account.webview.api.IWebViewCallback
        public void onError(int errorCode, @Nullable String message) {
            if (errorCode == WebViewError.CANCELED.getErrorCode()) {
                js9 js9Var = this.a;
                if (js9Var != null) {
                    js9Var.a(Integer.valueOf(BaseWebViewFragment.ERROR_CODE_CANCELED), "Unresolved callback");
                    return;
                }
                return;
            }
            js9 js9Var2 = this.a;
            if (js9Var2 != null) {
                js9Var2.b(new JSONObject());
            }
        }

        @Override // com.platform.account.webview.api.IWebViewCallback
        public void onSuccess(@Nullable String data) {
            if (TextUtils.isEmpty(data)) {
                js9 js9Var = this.a;
                if (js9Var != null) {
                    js9Var.b(new JSONObject());
                    return;
                }
                return;
            }
            js9 js9Var2 = this.a;
            if (js9Var2 != null) {
                Intrinsics.checkNotNull(data);
                js9Var2.b(new JSONObject(data));
            }
        }
    }

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"com/platform/account/webview/fragment/BaseWebViewFragment$i", "Lcom/platform/account/webview/observer/ClientTitleObserver$c;", "", "onClose", "()V", "c", "", "size", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(F)V", "", "isCenter", "b", "(Z)V", "account-app-sdk-webview_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class i implements ClientTitleObserver.c {
        public i() {
        }

        @Override // com.platform.account.webview.observer.ClientTitleObserver.c
        public void a(float size) {
            BaseWebViewFragment.this.setTextTitleSize(size);
        }

        @Override // com.platform.account.webview.observer.ClientTitleObserver.c
        public void b(boolean isCenter) {
            BaseWebViewFragment.this.setIsTitleCenterStyle(isCenter);
        }

        @Override // com.platform.account.webview.observer.ClientTitleObserver.c
        public void c() throws JSONException {
            lm.c(BaseWebViewFragment.TAG, "IClientTitleAction, onBack()");
            BaseWebViewFragment.this.checkWebViewBack();
        }

        @Override // com.platform.account.webview.observer.ClientTitleObserver.c
        public void onClose() throws JSONException {
            lm.c(BaseWebViewFragment.TAG, "IClientTitleAction, onClose()");
            if (BaseWebViewFragment.this.getMIsInterceptBack()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", BaseWebViewFragment.KEY_CLOSE_TYPE_CLOSE);
                BaseWebViewFragment.this.callJsFunction(Constants.JS_ACTION_PREV_EXIT, jSONObject);
                return;
            }
            FragmentActivity activity = BaseWebViewFragment.this.getActivity();
            if (activity != null) {
                ResultReceiver resultReceiver = BaseWebViewFragment.this.mResultReceiver;
                if (resultReceiver != null) {
                    resultReceiver.send(0, new Bundle());
                }
                activity.finish();
            }
        }
    }

    public static /* synthetic */ void addErrorLog$account_app_sdk_webview_release$default(BaseWebViewFragment baseWebViewFragment, String str, String str2, boolean z, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addErrorLog");
        }
        if ((i2 & 4) != 0) {
            z = true;
        }
        baseWebViewFragment.addErrorLog$account_app_sdk_webview_release(str, str2, z);
    }

    private final String customUaString(String previousUa) {
        List<String> extUserAgentList;
        InitConfig initConfigA = ug0.a(this.mBusinessModule);
        boolean zIsOpenSdk = initConfigA != null ? initConfigA.isOpenSdk() : false;
        InitConfig initConfigA2 = ug0.a(this.mBusinessModule);
        String brand = initConfigA2 != null ? initConfigA2.getBrand() : null;
        InitConfig initConfigA3 = ug0.a(this.mBusinessModule);
        yfp yfpVarD = agp.a.d(previousUa, requireActivity(), getColorPrimaryAttr(), getAppColorAttrs(), zIsOpenSdk, brand).b("isPanel", this.mIsPanel ? "1" : "0").b("regionCode", initConfigA3 != null ? initConfigA3.getRegionCode() : null).d(Constants.PRODUCT);
        InitConfig initConfigA4 = ug0.a(this.mBusinessModule);
        if (initConfigA4 != null && (extUserAgentList = initConfigA4.getExtUserAgentList()) != null) {
            for (String uaItem : extUserAgentList) {
                if (!TextUtils.isEmpty(uaItem)) {
                    Intrinsics.checkNotNullExpressionValue(uaItem, "uaItem");
                    if (!StringsKt.startsWith$default(uaItem, " ", false, 2, (Object) null)) {
                        yfpVarD.a(" ");
                    }
                    yfpVarD.a(uaItem);
                }
            }
        }
        return yfpVarD.m();
    }

    private final void dealParam() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.mIsPanel = arguments.getBoolean(Constants.KEY_IS_PANEL, false);
            String string = arguments.getString(Constants.KEY_WEB_URL, "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(Constants.KEY_WEB_URL, \"\")");
            this.mUrl = string;
            this.mResultReceiver = (ResultReceiver) arguments.getParcelable(Constants.KEY_RESULT_RECEIVER);
            String string2 = arguments.getString(Constants.KEY_BUSINESS_MODULE, "");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(Constants.KEY_BUSINESS_MODULE, \"\")");
            this.mBusinessModule = string2;
            dealUrlParam(this.mUrl);
        }
    }

    private final void dealUrlParam(String url) {
        if (TextUtils.isEmpty(url)) {
            return;
        }
        q4o q4oVarB = q4o.b(url);
        this.mUrlHtTitle = q4oVarB.a(KEY_HT_TITLE);
        this.mCanGoBack = !StringsKt.equals("false", q4oVarB.a(KEY_CAN_GO_BACK), true);
        String strA = q4oVarB.a(KEY_TOOLBAR_TYPE);
        if (StringsKt.equals("1", strA, true)) {
            this.mToolBarType = 1;
        } else if (StringsKt.equals("2", strA, true)) {
            this.mToolBarType = 2;
        } else if (StringsKt.equals("3", strA, true)) {
            this.mToolBarType = 3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dealWithError(WebView webView, int error) {
        NetStatusErrorView netStatusErrorView;
        this.errorCode = Integer.valueOf(error);
        this.mIsInterceptBack = false;
        lm.f(TAG, "dealWithError " + error);
        Integer num = this.errorCode;
        if (num == null || num.intValue() != 4) {
            if (utc.d(requireContext()) || (netStatusErrorView = this.mNetStatusErrorView) == null) {
                return;
            }
            netStatusErrorView.b(false, 3);
            return;
        }
        if (webView != null) {
            webView.stopLoading();
        }
        NetStatusErrorView netStatusErrorView2 = this.mNetStatusErrorView;
        if (netStatusErrorView2 != null) {
            Integer num2 = this.errorCode;
            Intrinsics.checkNotNull(num2);
            netStatusErrorView2.b(false, num2.intValue());
        }
    }

    private final void doSetWebViewHeight() {
        if (this.mIsPanel) {
            if (getView() != null) {
                requireView().getViewTreeObserver().addOnGlobalLayoutListener(new d());
            } else {
                lm.c(TAG, "setWebViewHeight, getView() is null");
            }
        }
    }

    private final void fixColorOnUiModeChange() {
        if (this.mIsPanel) {
            ViewGroup viewGroup = this.mToolbarLayout;
            if (viewGroup != null) {
                viewGroup.setBackgroundColor(getResources().getColor(R$color.web_sdk_panel_global_bg));
            }
            ViewGroup viewGroup2 = this.mContentLayout;
            if (viewGroup2 != null) {
                viewGroup2.setBackgroundColor(getResources().getColor(R$color.web_sdk_panel_global_bg));
            }
        } else {
            ViewGroup viewGroup3 = this.mToolbarLayout;
            if (viewGroup3 != null) {
                viewGroup3.setBackgroundColor(getResources().getColor(R$color.web_sdk_global_bg));
            }
        }
        Toolbar toolbar = this.mToolbar;
        if (toolbar != null) {
            toolbar.setTitleTextColor(getResources().getColor(R$color.web_sdk_toolbar_title_color));
        }
        FragmentActivity activity = getActivity();
        Window window = activity != null ? activity.getWindow() : null;
        if (window == null) {
            return;
        }
        window.setNavigationBarColor(getResources().getColor(R$color.web_sdk_navigation_bar_color));
    }

    private final AccountWebView getContentView() {
        if (this.mIsPanel) {
            return new AccountPanelWebView(getActivity());
        }
        AccountWebView accountWebView = new AccountWebView(getActivity());
        accountWebView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return accountWebView;
    }

    @LayoutRes
    private final int getLayoutRes() {
        return getToolbar() != null ? R$layout.fragment_base_webview_with_titlebar : R$layout.fragment_base_webview_without_titlebar;
    }

    private final void initLayoutType() {
        View view = this.mRootView;
        this.mToolbarLayout = view != null ? (ViewGroup) view.findViewById(R$id.toolbar_layout) : null;
        Toolbar toolbar = getToolbar();
        this.mToolbar = toolbar;
        ViewGroup viewGroup = this.mToolbarLayout;
        if (viewGroup != null) {
            viewGroup.addView(toolbar, 0);
        }
        View view2 = this.mRootView;
        this.mToolbarDivider = view2 != null ? view2.findViewById(R$id.toolbar_divider) : null;
        initMenu();
    }

    private final void initMenu() {
        Toolbar toolbar = this.mToolbar;
        if (toolbar != null) {
            toolbar.inflateMenu(R$menu.menu_public);
        }
        Toolbar toolbar2 = this.mToolbar;
        Menu menu = toolbar2 != null ? toolbar2.getMenu() : null;
        this.mMenu = menu;
        this.mMenuItemBack = menu != null ? menu.findItem(R$id.menu_cancel) : null;
        Menu menu2 = this.mMenu;
        this.mMenuItemNext = menu2 != null ? menu2.findItem(R$id.menu_next) : null;
        Toolbar toolbar3 = this.mToolbar;
        if (toolbar3 != null) {
            toolbar3.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.lh1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws JSONException {
                    BaseWebViewFragment.initMenu$lambda$7(this.i, view);
                }
            });
        }
        Toolbar toolbar4 = this.mToolbar;
        if (toolbar4 != null) {
            toolbar4.setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() { // from class: com.oplus.aiunit.vision.mh1
                @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    return BaseWebViewFragment.initMenu$lambda$8(this.a, menuItem);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initMenu$lambda$7(BaseWebViewFragment this$0, View view) throws JSONException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.checkWebViewBack();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initMenu$lambda$8(BaseWebViewFragment this$0, MenuItem item) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == R$id.menu_next) {
            AccountWebView accountWebView = this$0.mWebView;
            if (accountWebView != null && accountWebView != null) {
                accountWebView.evaluateJavascript(Constants.JS_H5_NEXT_BTN_PRESS, null);
            }
            this$0.callJsFunction(Constants.JS_VIP_NEXT_BTN_PRESS, null);
            return false;
        }
        if ((item.getItemId() != 16908332 && item.getItemId() != R$id.menu_cancel) || this$0.getActivity() == null) {
            return false;
        }
        this$0.requireActivity().getOnBackPressedDispatcher().onBackPressed();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$1(final BaseWebViewFragment this$0, String str, String str2, String str3, String str4, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        boolean zD = utc.d(this$0.requireActivity());
        lm.b(TAG, "onStartDownload connectNet: " + zD);
        if (!zD) {
            Toast.makeText(this$0.requireContext(), R$string.network_status_tips_no_connect, 0).show();
        } else {
            Toast.makeText(this$0.requireContext(), R$string.webview_downloading, 0).show();
            WebViewDownloadManager.c(this$0.requireActivity(), str, new WebViewDownloadManager.b() { // from class: com.oplus.aiunit.vision.nh1
                @Override // com.platform.account.webview.util.WebViewDownloadManager.b
                public final void a(boolean z, String str5) {
                    BaseWebViewFragment.onCreateView$lambda$1$lambda$0(this.a, z, str5);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$1$lambda$0(BaseWebViewFragment this$0, boolean z, String str) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (z) {
            Toast.makeText(this$0.requireContext(), this$0.getString(R$string.webview_download_success, str), 0).show();
        } else {
            Toast.makeText(this$0.requireContext(), R$string.webview_download_failed, 0).show();
        }
    }

    private final void openNewWebViewActivity(com.heytap.webview.extension.jsapi.a apiObject, js9 callback) {
        JSONObject jsonObject = apiObject != null ? apiObject.getJsonObject() : null;
        if (jsonObject != null) {
            if (callback != null) {
                callback.b(new JSONObject());
            }
        } else if (callback != null) {
            callback.a(3, "argumentJsonObject is null");
        }
        lm.f(TAG, "openNewWebViewActivity, onOpenWebViewExecutor done setResult ");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            String string = jsonObject != null ? jsonObject.getString(DataCollection.CONTENT) : null;
            if (string == null) {
                string = "";
            } else {
                Intrinsics.checkNotNullExpressionValue(string, "argumentJsonObject?.getString(\"content\") ?: \"\"");
            }
            Intent intent = new Intent(activity, activity.getClass());
            intent.putExtras(requireArguments());
            intent.putExtra(Constants.KEY_WEB_URL, string);
            intent.putExtra(Constants.KEY_IS_PANEL, false);
            intent.putExtra(Constants.KEY_TRACE_ID, mln.b(activity));
            intent.putExtra(Constants.KEY_RESULT_RECEIVER, (Parcelable) null);
            intent.putExtra(Constants.KEY_BUSINESS_MODULE, this.mBusinessModule);
            activity.startActivity(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reLoad() {
        if (!isAvailable()) {
            NetStatusErrorView netStatusErrorView = this.mNetStatusErrorView;
            if (netStatusErrorView != null) {
                netStatusErrorView.c(false, 6, getString(R$string.ac_page_load_exception));
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(this.mUrl)) {
            lm.f(TAG, "reLoad mUrl is null");
            return;
        }
        AccountWebView accountWebView = this.mWebView;
        if (accountWebView != null) {
            accountWebView.loadUrl(this.mUrl);
        }
    }

    private final void setWebViewHeight() {
        AccountWebView accountWebView;
        if (!this.mIsPanel || (accountWebView = this.mWebView) == null) {
            return;
        }
        accountWebView.post(new Runnable() { // from class: com.oplus.aiunit.vision.kh1
            @Override // java.lang.Runnable
            public final void run() {
                BaseWebViewFragment.setWebViewHeight$lambda$6(this.i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setWebViewHeight$lambda$6(BaseWebViewFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.doSetWebViewHeight();
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private final void setWebViewSettings(WebSettings webSettings) {
        Context context;
        File dir;
        if (webSettings != null) {
            webSettings.setJavaScriptEnabled(true);
            webSettings.setLoadsImagesAutomatically(true);
            webSettings.setUseWideViewPort(true);
            webSettings.setLoadWithOverviewMode(true);
            webSettings.setDefaultZoom(WebSettings.ZoomDensity.MEDIUM);
            webSettings.setSupportZoom(false);
            webSettings.setSupportMultipleWindows(true);
            webSettings.setUserAgentString(customUaString(webSettings.getUserAgentString()));
            Context context2 = getContext();
            String path = null;
            webSettings.setTextZoom((int) (100 * Settings.System.getFloat(context2 != null ? context2.getContentResolver() : null, "font_scale", 1.0f)));
            webSettings.setAllowFileAccess(false);
            webSettings.setAllowContentAccess(false);
            webSettings.setDomStorageEnabled(true);
            webSettings.setDatabaseEnabled(true);
            AccountWebView accountWebView = this.mWebView;
            if (accountWebView != null && (context = accountWebView.getContext()) != null && (dir = context.getDir("database", 0)) != null) {
                path = dir.getPath();
            }
            webSettings.setDatabasePath(path);
        }
        CookieManager.getInstance().setAcceptCookie(true);
        if (ubo.c()) {
            CookieManager.getInstance().setAcceptThirdPartyCookies(this.mWebView, true);
        }
        AccountWebView accountWebView2 = this.mWebView;
        Intrinsics.checkNotNull(accountWebView2);
        H5ThemeHelper.f(accountWebView2, false);
        agp.a.f(this.mWebView, false);
    }

    public final void addErrorLog$account_app_sdk_webview_release(@NotNull String methodName, @NotNull String errorMsg, boolean needAddLog) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        InitConfig initConfigA = ug0.a(this.mBusinessModule);
        IWebLogCallback webLogCallback = initConfigA != null ? initConfigA.getWebLogCallback() : null;
        if (webLogCallback == null) {
            lm.c(TAG, "webLogCallback is null");
            return;
        }
        if (!needAddLog) {
            lm.c(TAG, "needAddLog is false");
            return;
        }
        webLogCallback.addWebLog(mln.b(getActivity()), "method: " + methodName + ", log: " + errorMsg, System.currentTimeMillis(), System.currentTimeMillis(), false);
    }

    public final void checkWebViewBack() throws JSONException {
        AccountWebView accountWebView;
        lm.f(TAG, "mIsInterceptBack: " + this.mIsInterceptBack + ", mEnableBrowserBack: " + this.mEnableBrowserBack);
        if (this.mIsInterceptBack) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", KEY_CLOSE_TYPE_BACK);
            callJsFunction(Constants.JS_ACTION_PREV_EXIT, jSONObject);
            return;
        }
        if (this.mEnableBrowserBack && (accountWebView = this.mWebView) != null && accountWebView.canGoBack()) {
            AccountWebView accountWebView2 = this.mWebView;
            if (accountWebView2 != null) {
                accountWebView2.goBack();
                return;
            }
            return;
        }
        lm.c(TAG, "go back");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ResultReceiver resultReceiver = this.mResultReceiver;
            if (resultReceiver != null) {
                resultReceiver.send(0, new Bundle());
            }
            activity.finish();
        }
    }

    @NotNull
    public ArrayMap<String, Integer> getAppColorAttrs() {
        return new ArrayMap<>();
    }

    @Override // com.oplus.aiunit.vision.bt9
    @NotNull
    /* renamed from: getBusinessModule, reason: from getter */
    public String getMBusinessModule() {
        return this.mBusinessModule;
    }

    public abstract int getColorPrimaryAttr();

    @Nullable
    public final ViewGroup getMContentLayout() {
        return this.mContentLayout;
    }

    public final boolean getMEnableBrowserBack() {
        return this.mEnableBrowserBack;
    }

    public final boolean getMIsInterceptBack() {
        return this.mIsInterceptBack;
    }

    @Nullable
    public final NetStatusErrorView getMNetStatusErrorView() {
        return this.mNetStatusErrorView;
    }

    @Nullable
    public final AccountWebView getMWebView() {
        return this.mWebView;
    }

    @Nullable
    /* renamed from: getResultReceiver, reason: from getter */
    public final ResultReceiver getMResultReceiver() {
        return this.mResultReceiver;
    }

    @Nullable
    public abstract Toolbar getToolbar();

    public boolean isAvailable() {
        return true;
    }

    /* renamed from: isPanel, reason: from getter */
    public final boolean getMIsPanel() {
        return this.mIsPanel;
    }

    public final boolean needAddLog$account_app_sdk_webview_release(@NotNull String url, @NotNull Map<String, String> header) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(header, "header");
        if (!StringsKt.endsWith(url, "js", true) && !StringsKt.endsWith(url, "css", true) && !StringsKt.endsWith(url, "json", true)) {
            if (header.get("Accept") != null) {
                String str = header.get("Accept");
                Intrinsics.checkNotNull(str);
                if (StringsKt.contains$default((CharSequence) str, (CharSequence) "html", false, 2, (Object) null)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString(Constants.KEY_TRACE_ID, "") : null;
        mln.a(string != null ? string : "", getActivity());
        requireActivity().getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: com.platform.account.webview.fragment.BaseWebViewFragment.onAttach.1
            {
                super(true);
            }

            @Override // androidx.activity.OnBackPressedCallback
            public void handleOnBackPressed() throws JSONException {
                BaseWebViewFragment.this.checkWebViewBack();
            }
        });
    }

    @Override // com.heytap.webview.extension.fragment.WebExtFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NotNull Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        NetStatusErrorView netStatusErrorView = this.mNetStatusErrorView;
        if (netStatusErrorView != null && netStatusErrorView != null && netStatusErrorView.getVisibility() == 0) {
            reLoad();
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            H5ThemeHelper.h(activity, newConfig);
        }
        setWebViewHeight();
        fixColorOnUiModeChange();
    }

    @Override // com.heytap.webview.extension.fragment.WebExtFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        dealParam();
    }

    @Override // com.heytap.webview.extension.fragment.WebExtFragment
    public void onCreateView(@Nullable ViewGroup container, @Nullable Bundle savedInstanceState, @NotNull nlo receiver) {
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        this.mRootView = LayoutInflater.from(getActivity()).inflate(getLayoutRes(), (ViewGroup) null);
        initLayoutType();
        View view = this.mRootView;
        this.mContentLayout = view != null ? (ViewGroup) view.findViewById(R$id.container) : null;
        View view2 = this.mRootView;
        NetStatusErrorView netStatusErrorView = view2 != null ? (NetStatusErrorView) view2.findViewById(R$id.net_state_view) : null;
        this.mNetStatusErrorView = netStatusErrorView;
        if (netStatusErrorView != null) {
            netStatusErrorView.setOnClickListener(new e());
        }
        AccountWebView contentView = getContentView();
        if (this.mContentLayout != null) {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            ViewGroup viewGroup = this.mContentLayout;
            if (viewGroup != null) {
                viewGroup.addView(contentView, layoutParams);
            }
            this.mWebView = contentView;
        }
        if (this.mWebView == null) {
            lm.c(TAG, "WebView is null, please provide a WebView in method getContentView()");
            return;
        }
        View view3 = this.mRootView;
        Intrinsics.checkNotNull(view3);
        nlo nloVarD = receiver.d(view3);
        AccountWebView accountWebView = this.mWebView;
        Intrinsics.checkNotNull(accountWebView);
        nloVarD.f(accountWebView).e(new FrameLayout(requireActivity()));
        AccountWebView accountWebView2 = this.mWebView;
        setWebViewSettings(accountWebView2 != null ? accountWebView2.getSettings() : null);
        if (this.mIsPanel) {
            NetStatusErrorView netStatusErrorView2 = this.mNetStatusErrorView;
            if (netStatusErrorView2 != null) {
                netStatusErrorView2.setBackgroundColor(getResources().getColor(R$color.web_sdk_panel_global_bg));
            }
            ViewGroup viewGroup2 = this.mToolbarLayout;
            if (viewGroup2 != null) {
                viewGroup2.setBackgroundColor(getResources().getColor(R$color.web_sdk_panel_global_bg));
            }
            ViewGroup viewGroup3 = this.mContentLayout;
            if (viewGroup3 != null) {
                viewGroup3.setBackgroundColor(getResources().getColor(R$color.web_sdk_panel_global_bg));
            }
        } else {
            ViewGroup viewGroup4 = this.mToolbarLayout;
            if (viewGroup4 != null) {
                viewGroup4.setBackgroundColor(getResources().getColor(R$color.web_sdk_global_bg));
            }
        }
        AccountWebView accountWebView3 = this.mWebView;
        if (accountWebView3 != null) {
            accountWebView3.setDownloadListener(new DownloadListener() { // from class: com.oplus.aiunit.vision.oh1
                @Override // android.webkit.DownloadListener
                public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                    BaseWebViewFragment.onCreateView$lambda$1(this.a, str, str2, str3, str4, j);
                }
            });
        }
    }

    @Override // com.heytap.webview.extension.fragment.WebExtFragment
    @NotNull
    public WebChromeClient onCreateWebChromeClient() {
        return new f(this);
    }

    @Override // com.heytap.webview.extension.fragment.WebExtFragment
    @NotNull
    public zfp onCreateWebViewClient() {
        return new g(this);
    }

    @Override // com.heytap.webview.extension.fragment.WebExtFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        AccountWebView accountWebView = this.mWebView;
        if (accountWebView != null) {
            if (accountWebView.getParent() != null && (accountWebView.getParent() instanceof ViewGroup)) {
                ViewParent parent = accountWebView.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) parent).removeView(accountWebView);
            }
            accountWebView.stopLoading();
            accountWebView.clearHistory();
            accountWebView.removeAllViews();
            accountWebView.destroy();
        }
        this.mWebView = null;
    }

    @Override // com.heytap.webview.extension.fragment.WebExtFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.mClientTitleObserver = null;
    }

    @mia(method = Constants.JsbConstants.METHOD_ON_DOMLOAD_FINISH, product = Constants.JsbConstants.PRODUCT_VIP)
    public final void onDomLoadFinish(@Nullable com.heytap.webview.extension.jsapi.a apiObject, @Nullable js9 callback) {
        NetStatusErrorView netStatusErrorView = this.mNetStatusErrorView;
        if (netStatusErrorView != null) {
            Intrinsics.checkNotNull(netStatusErrorView);
            if (netStatusErrorView.f()) {
                NetStatusErrorView netStatusErrorView2 = this.mNetStatusErrorView;
                Intrinsics.checkNotNull(netStatusErrorView2);
                netStatusErrorView2.a();
            }
        }
        if (callback != null) {
            callback.b(new JSONObject());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (hidden || !isResumed()) {
            this.isFragmentHide = true;
            this.isStatusBarTextColorLight = xtn.c(requireActivity().getWindow());
            return;
        }
        this.isFragmentHide = false;
        xtn.d(requireActivity().getWindow(), this.isStatusBarTextColorLight);
        ClientTitleObserver clientTitleObserver = this.mClientTitleObserver;
        if (clientTitleObserver != null) {
            clientTitleObserver.n(this.mToolbar);
        }
    }

    @mia(method = Constants.JsbConstants.METHOD_FINISH, product = Constants.JsbConstants.PRODUCT_VIP)
    public final void onJsFinish(@Nullable com.heytap.webview.extension.jsapi.a apiObject, @Nullable js9 callback) {
        String string;
        JSONObject jsonObject = apiObject != null ? apiObject.getJsonObject() : null;
        lm.f(TAG, "onJsFinish done setResult");
        String str = "";
        if (jsonObject == null || (string = jsonObject.toString()) == null) {
            string = "";
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            try {
                String strB = wia.b(new JSONObject(string).optJSONObject("data"), "ticket");
                Intrinsics.checkNotNullExpressionValue(strB, "getJsonString(originJson…Object(\"data\"), \"ticket\")");
                str = strB;
            } catch (Exception e2) {
                lm.c(TAG, e2.toString());
            }
            if (Intrinsics.areEqual(str, "isFinish")) {
                activity.getWindow().getDecorView().setVisibility(0);
            } else {
                Bundle bundle = new Bundle();
                bundle.putString(Constants.KEY_WEBVIEW_RESULT, string);
                ResultReceiver resultReceiver = this.mResultReceiver;
                if (resultReceiver != null) {
                    resultReceiver.send(-1, bundle);
                }
                activity.finish();
            }
        }
        if (callback != null) {
            callback.b(new JSONObject());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @mia(method = Constants.JsbConstants.METHOD_OPEN_OBSERVE_WEBVIEW, product = Constants.JsbConstants.PRODUCT_VIP)
    public final void onOpenAndObserveWebView(@Nullable com.heytap.webview.extension.jsapi.a apiObject, @Nullable js9 callback) {
        JSONObject jsonObject = apiObject != null ? apiObject.getJsonObject() : null;
        if (jsonObject == null) {
            if (callback != null) {
                callback.a(3, "apiObject is null");
                return;
            }
            return;
        }
        lm.f(TAG, "onOpenAndObserveWebView");
        String strOptString = jsonObject.optString(DataCollection.CONTENT);
        if (strOptString == null) {
            strOptString = "";
        }
        if (TextUtils.isEmpty(strOptString)) {
            if (callback != null) {
                callback.a(3, "apiObject param content is null or empty");
                return;
            }
            return;
        }
        WebViewConfig webViewConfig = new WebViewConfig();
        webViewConfig.setExtras(requireArguments());
        webViewConfig.setUrl(strOptString);
        webViewConfig.setIsPanel(false);
        webViewConfig.setTraceId(mln.b(getActivity()));
        FragmentActivity activity = getActivity();
        if (activity instanceof BaseWebViewActivity) {
            WebViewManager webViewManager = WebViewManager.getInstance(this.mBusinessModule);
            Context context = getContext();
            Class<?> cls = activity.getClass();
            Intrinsics.checkNotNull(cls, "null cannot be cast to non-null type java.lang.Class<out com.platform.account.webview.activity.BaseWebViewActivity<*>>");
            webViewManager.openWebView(context, cls, webViewConfig, null, new h(callback));
        }
    }

    @mia(method = Constants.JsbConstants.METHOD_OPEN_NEW_WEBVIEW, product = Constants.JsbConstants.PRODUCT_VIP)
    public final void onOpenWebView(@Nullable com.heytap.webview.extension.jsapi.a apiObject, @Nullable js9 callback) {
        openNewWebViewActivity(apiObject, callback);
        if (callback != null) {
            callback.b(new JSONObject());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(@NotNull MenuItem item) throws JSONException {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        checkWebViewBack();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        callJsFunction(Constants.JS_ACTION_ON_RESUME, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.mClientTitleObserver = new ClientTitleObserver.b(this).m(this.mCanGoBack).t(this.mToolbarLayout).o(this.mContentLayout).p(this.mIsPanel).q(this.mToolbar).r(this.mToolbarDivider).s(this.mToolBarType).u(this.mUrlHtTitle).v(this.mWebView).n(new i()).l();
        if (!isAvailable()) {
            NetStatusErrorView netStatusErrorView = this.mNetStatusErrorView;
            if (netStatusErrorView != null) {
                netStatusErrorView.c(false, 6, getString(R$string.ac_page_load_exception));
                return;
            }
            return;
        }
        NetStatusErrorView netStatusErrorView2 = this.mNetStatusErrorView;
        if (netStatusErrorView2 != null) {
            netStatusErrorView2.h();
        }
        AccountWebView accountWebView = this.mWebView;
        if (accountWebView != null) {
            accountWebView.setVisibility(8);
            InitConfig initConfigA = ug0.a(this.mBusinessModule);
            WebView.setWebContentsDebuggingEnabled(initConfigA != null ? initConfigA.isDebug() : false);
            if (TextUtils.isEmpty(this.mUrl)) {
                lm.c(TAG, "url is null");
                return;
            }
            accountWebView.loadUrl(this.mUrl);
        }
        setWebViewHeight();
    }

    @mia(method = Constants.JsbConstants.METHOD_REFRESH, product = Constants.JsbConstants.PRODUCT_VIP)
    public final void refresh(@Nullable com.heytap.webview.extension.jsapi.a apiObject, @Nullable js9 callback) {
        AccountWebView accountWebView = this.mWebView;
        if (accountWebView != null) {
            accountWebView.reload();
        }
        if (callback != null) {
            callback.b(new JSONObject());
        }
    }

    @mia(method = Constants.JsbConstants.METHOD_SET_CLIENT_TITLE, product = Constants.JsbConstants.PRODUCT_VIP)
    public final void setClientTitle(@NotNull com.heytap.webview.extension.jsapi.a apiObject, @Nullable js9 callback) {
        Intrinsics.checkNotNullParameter(apiObject, "apiObject");
        JSSetClientTitleEvent jSONObject2Entity = JSSetClientTitleEvent.parseJSONObject2Entity(this.mWebView, apiObject.getJsonObject());
        if (jSONObject2Entity.toolbarType == 1) {
            doSetWebViewHeight();
        }
        ClientTitleObserver clientTitleObserver = this.mClientTitleObserver;
        if (clientTitleObserver != null) {
            clientTitleObserver.l(jSONObject2Entity, this.mMenu, this.mMenuItemBack, this.mMenuItemNext, this.isFragmentHide);
        }
        if (callback != null) {
            callback.b(new JSONObject());
        }
    }

    public final void setErrorViewBackground(int color) {
        NetStatusErrorView netStatusErrorView = this.mNetStatusErrorView;
        if (netStatusErrorView != null) {
            netStatusErrorView.setBackgroundColor(color);
        }
    }

    public abstract void setIsTitleCenterStyle(boolean isCenter);

    public final void setMContentLayout(@Nullable ViewGroup viewGroup) {
        this.mContentLayout = viewGroup;
    }

    public final void setMEnableBrowserBack(boolean z) {
        this.mEnableBrowserBack = z;
    }

    public final void setMIsInterceptBack(boolean z) {
        this.mIsInterceptBack = z;
    }

    public final void setMNetStatusErrorView(@Nullable NetStatusErrorView netStatusErrorView) {
        this.mNetStatusErrorView = netStatusErrorView;
    }

    public final void setMWebView(@Nullable AccountWebView accountWebView) {
        this.mWebView = accountWebView;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    @mia(method = Constants.JsbConstants.METHOD_SET_PAGE_CONFIG, product = Constants.JsbConstants.PRODUCT_VIP)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void setPageConfig(@Nullable com.heytap.webview.extension.jsapi.a apiObject, @Nullable js9 callback) {
        Boolean boolValueOf = null;
        if (apiObject != null) {
            try {
                JSONObject jsonObject = apiObject.getJsonObject();
                Boolean boolValueOf2 = jsonObject != null ? Boolean.valueOf(jsonObject.getBoolean("isInterceptBack")) : null;
                if (boolValueOf2 != null) {
                    this.mIsInterceptBack = boolValueOf2.booleanValue();
                }
            } catch (Exception e2) {
                lm.c(TAG, "setPageConfig, isInterceptBack, exception = " + e2.getMessage());
            }
        }
        if (apiObject != null) {
            try {
                JSONObject jsonObject2 = apiObject.getJsonObject();
                if (jsonObject2 != null) {
                    boolValueOf = Boolean.valueOf(jsonObject2.getBoolean("enableBrowserBack"));
                }
            } catch (Exception e3) {
                lm.c(TAG, "setPageConfig, enableBrowserBack, exception = " + e3.getMessage());
            }
        }
        if (boolValueOf != null) {
            this.mEnableBrowserBack = boolValueOf.booleanValue();
        }
        if (callback != null) {
            callback.b(new JSONObject());
        }
        lm.c(TAG, "setPageConfig, object = " + apiObject);
    }

    public abstract void setTextTitleSize(float size);

    public final void setToolBarTitle(@NotNull WebView view, @NotNull String title) {
        Toolbar toolbar;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(title, "title");
        String url = view.getUrl();
        if (TextUtils.isEmpty(url)) {
            return;
        }
        Intrinsics.checkNotNull(url);
        if (StringsKt.contains$default((CharSequence) url, (CharSequence) "about:blank", false, 2, (Object) null) || TextUtils.isEmpty(title) || Intrinsics.areEqual(AbstractJsonLexerKt.NULL, title) || URLUtil.isNetworkUrl(title)) {
            return;
        }
        try {
            URL url2 = new URL(url);
            String host = url2.getHost();
            Intrinsics.checkNotNullExpressionValue(host, "webUrl.host");
            if (StringsKt.contains$default((CharSequence) title, (CharSequence) host, false, 2, (Object) null)) {
                String path = url2.getPath();
                Intrinsics.checkNotNullExpressionValue(path, "webUrl.path");
                if (StringsKt.contains$default((CharSequence) title, (CharSequence) path, false, 2, (Object) null)) {
                    return;
                }
            }
        } catch (MalformedURLException e2) {
            lm.c(TAG, "onReceivedTitle url parse failed! " + e2.getMessage());
        }
        if (!TextUtils.isEmpty(q4o.b(url).a(KEY_HT_TITLE)) || (toolbar = this.mToolbar) == null) {
            return;
        }
        toolbar.setTitle(Html.fromHtml(title));
    }

    @Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ/\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\u001fJ'\u0010#\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0018\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J'\u0010'\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J#\u0010+\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00062\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b+\u0010,R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lcom/platform/account/webview/fragment/BaseWebViewFragment$b;", "Lcom/oplus/aiunit/vision/tm;", "Lcom/platform/account/webview/fragment/BaseWebViewFragment;", "baseFragment", "<init>", "(Lcom/platform/account/webview/fragment/BaseWebViewFragment;)V", "Landroid/webkit/WebView;", "webView", "", Constants.KEY_WEB_URL, "Landroid/graphics/Bitmap;", "favicon", "", "onPageStarted", "(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V", "", "shouldOverrideUrlLoading", "(Landroid/webkit/WebView;Ljava/lang/String;)Z", "onPageFinished", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "view", "Landroid/webkit/WebResourceRequest;", "request", "Landroid/webkit/WebResourceError;", StravaActivity.ERROR, "onReceivedError", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceError;)V", "", "errorCode", "description", "failingUrl", "(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V", "Landroid/webkit/SslErrorHandler;", "handler", "Landroid/net/http/SslError;", "onReceivedSslError", "(Landroid/webkit/WebView;Landroid/webkit/SslErrorHandler;Landroid/net/http/SslError;)V", "Landroid/webkit/WebResourceResponse;", "errorResponse", "onReceivedHttpError", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceResponse;)V", "Landroid/webkit/RenderProcessGoneDetail;", "detail", "onRenderProcessGone", "(Landroid/webkit/WebView;Landroid/webkit/RenderProcessGoneDetail;)Z", "b", "Lcom/platform/account/webview/fragment/BaseWebViewFragment;", "account-app-sdk-webview_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static class b extends tm {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final BaseWebViewFragment baseFragment;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull BaseWebViewFragment baseFragment) {
            super(baseFragment);
            Intrinsics.checkNotNullParameter(baseFragment, "baseFragment");
            this.baseFragment = baseFragment;
        }

        @Override // com.oplus.aiunit.vision.zfp, android.webkit.WebViewClient
        public void onPageFinished(@NotNull WebView webView, @NotNull String url) {
            Integer num;
            Integer num2;
            Integer num3;
            Integer num4;
            Integer num5;
            Intrinsics.checkNotNullParameter(webView, "webView");
            Intrinsics.checkNotNullParameter(url, "url");
            agp.a.e(webView, url);
            super.onPageFinished(webView, url);
            lm.f(BaseWebViewFragment.TAG, "onPageFinished, mOnReceivedError=" + this.baseFragment.errorCode);
            AccountWebView mWebView = this.baseFragment.getMWebView();
            if (mWebView != null) {
                mWebView.setVisibility(0);
            }
            ViewGroup mContentLayout = this.baseFragment.getMContentLayout();
            if (mContentLayout != null) {
                mContentLayout.setVisibility(0);
            }
            NetStatusErrorView mNetStatusErrorView = this.baseFragment.getMNetStatusErrorView();
            if (mNetStatusErrorView != null) {
                if (!utc.d(this.baseFragment.requireContext())) {
                    mNetStatusErrorView.b(false, 3);
                    return;
                }
                if (this.baseFragment.errorCode == null) {
                    mNetStatusErrorView.a();
                    return;
                }
                Integer num6 = this.baseFragment.errorCode;
                if ((num6 == null || num6.intValue() != 0) && (((num = this.baseFragment.errorCode) == null || num.intValue() != 1) && (((num2 = this.baseFragment.errorCode) == null || num2.intValue() != 2) && (((num3 = this.baseFragment.errorCode) == null || num3.intValue() != 4) && (((num4 = this.baseFragment.errorCode) == null || num4.intValue() != 5) && ((num5 = this.baseFragment.errorCode) == null || num5.intValue() != 6)))))) {
                    mNetStatusErrorView.a();
                    return;
                }
                Integer num7 = this.baseFragment.errorCode;
                Intrinsics.checkNotNull(num7);
                mNetStatusErrorView.b(false, num7.intValue());
            }
        }

        @Override // com.oplus.aiunit.vision.zfp, android.webkit.WebViewClient
        public void onPageStarted(@NotNull WebView webView, @NotNull String url, @Nullable Bitmap favicon) {
            Intrinsics.checkNotNullParameter(webView, "webView");
            Intrinsics.checkNotNullParameter(url, "url");
            super.onPageStarted(webView, url, favicon);
            this.baseFragment.errorCode = null;
            NetStatusErrorView mNetStatusErrorView = this.baseFragment.getMNetStatusErrorView();
            if (mNetStatusErrorView != null) {
                mNetStatusErrorView.h();
            }
            lm.c(BaseWebViewFragment.TAG, "onPageStarted, mOnReceivedError=" + this.baseFragment.errorCode);
        }

        @Override // com.oplus.aiunit.vision.zfp, android.webkit.WebViewClient
        public void onReceivedError(@NotNull WebView view, @NotNull WebResourceRequest request, @NotNull WebResourceError error) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(error, "error");
            super.onReceivedError(view, request, error);
            lm.c(BaseWebViewFragment.TAG, "onReceivedError, url=" + request.getUrl() + ", description=" + ((Object) error.getDescription()) + ", errorCode=" + error.getErrorCode());
            BaseWebViewFragment baseWebViewFragment = this.baseFragment;
            String str = "url=" + request.getUrl() + ", description=" + ((Object) error.getDescription()) + ", errorCode=" + error.getErrorCode();
            BaseWebViewFragment baseWebViewFragment2 = this.baseFragment;
            String string = request.getUrl().toString();
            Intrinsics.checkNotNullExpressionValue(string, "request.url.toString()");
            Map<String, String> requestHeaders = request.getRequestHeaders();
            Intrinsics.checkNotNullExpressionValue(requestHeaders, "request.requestHeaders");
            baseWebViewFragment.addErrorLog$account_app_sdk_webview_release("onReceivedError", str, baseWebViewFragment2.needAddLog$account_app_sdk_webview_release(string, requestHeaders));
            if (request.isForMainFrame()) {
                if (-6 == error.getErrorCode() || -2 == error.getErrorCode()) {
                    this.baseFragment.dealWithError(view, 5);
                } else {
                    this.baseFragment.dealWithError(view, error.getErrorCode());
                }
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpError(@NotNull WebView view, @NotNull WebResourceRequest request, @NotNull WebResourceResponse errorResponse) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(errorResponse, "errorResponse");
            super.onReceivedHttpError(view, request, errorResponse);
            lm.c(BaseWebViewFragment.TAG, "onReceivedHttpError, url=" + request.getUrl() + ", reason=" + errorResponse.getReasonPhrase() + ", statusCode=" + errorResponse.getStatusCode());
            BaseWebViewFragment baseWebViewFragment = this.baseFragment;
            String str = "url=" + request.getUrl() + ", reason=" + errorResponse.getReasonPhrase() + ", statusCode=" + errorResponse.getStatusCode();
            BaseWebViewFragment baseWebViewFragment2 = this.baseFragment;
            String string = request.getUrl().toString();
            Intrinsics.checkNotNullExpressionValue(string, "request.url.toString()");
            Map<String, String> requestHeaders = request.getRequestHeaders();
            Intrinsics.checkNotNullExpressionValue(requestHeaders, "request.requestHeaders");
            baseWebViewFragment.addErrorLog$account_app_sdk_webview_release("onReceivedHttpError", str, baseWebViewFragment2.needAddLog$account_app_sdk_webview_release(string, requestHeaders));
            this.baseFragment.dealWithError(view, errorResponse.getStatusCode());
        }

        @Override // com.oplus.aiunit.vision.tm, com.oplus.aiunit.vision.zfp, android.webkit.WebViewClient
        public void onReceivedSslError(@NotNull WebView view, @NotNull SslErrorHandler handler, @NotNull SslError error) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(handler, "handler");
            Intrinsics.checkNotNullParameter(error, "error");
            super.onReceivedSslError(view, handler, error);
            lm.c(BaseWebViewFragment.TAG, "onReceivedSslError, error=" + error);
            BaseWebViewFragment baseWebViewFragment = this.baseFragment;
            String string = error.toString();
            Intrinsics.checkNotNullExpressionValue(string, "error.toString()");
            baseWebViewFragment.addErrorLog$account_app_sdk_webview_release("onReceivedSslError", string, true);
            int primaryError = error.getPrimaryError();
            int i = 4;
            if (4 != primaryError) {
                i = 3;
                if (3 == primaryError) {
                    i = 2;
                }
            }
            this.baseFragment.dealWithError(view, i);
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(@Nullable WebView view, @Nullable RenderProcessGoneDetail detail) {
            return true;
        }

        @Override // com.oplus.aiunit.vision.tm, com.oplus.aiunit.vision.zfp, android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(@NotNull WebView webView, @Nullable String url) {
            Intrinsics.checkNotNullParameter(webView, "webView");
            lm.c(BaseWebViewFragment.TAG, "shouldOverrideUrlLoading");
            agp.a.e(webView, url);
            return super.shouldOverrideUrlLoading(webView, url);
        }

        @Override // com.oplus.aiunit.vision.zfp, android.webkit.WebViewClient
        public void onReceivedError(@NotNull WebView webView, int errorCode, @NotNull String description, @NotNull String failingUrl) {
            Intrinsics.checkNotNullParameter(webView, "webView");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(failingUrl, "failingUrl");
            super.onReceivedError(webView, errorCode, description, failingUrl);
            lm.c(BaseWebViewFragment.TAG, "onReceivedError 21, failingUrl=" + failingUrl + ", description=" + description + ", errorCode=" + errorCode);
            this.baseFragment.addErrorLog$account_app_sdk_webview_release("onReceivedError", "url=" + failingUrl + ", description=" + description + ", errorCode=" + errorCode, true);
            if (failingUrl.equals(webView.getUrl())) {
                if (-6 != errorCode && -2 != errorCode) {
                    this.baseFragment.dealWithError(webView, errorCode);
                } else {
                    this.baseFragment.dealWithError(webView, 5);
                }
            }
        }
    }
}
