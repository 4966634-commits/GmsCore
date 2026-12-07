package com.heytap.webview.extension.fragment;

import android.annotation.TargetApi;
import android.content.ClipData;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import androidx.annotation.CallSuper;
import androidx.annotation.Keep;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatDialog;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.edittext.COUIEditText;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.webview.extension.R$id;
import com.heytap.webview.extension.R$layout;
import com.heytap.webview.extension.R$string;
import com.heytap.webview.extension.fragment.WebChromeClient;
import com.oplus.aiunit.vision.eao;
import com.oplus.aiunit.vision.k63;
import com.oplus.aiunit.vision.qda;
import com.oplus.aiunit.vision.wfp;
import com.oplus.aiunit.vision.zx9;
import com.platform.account.webview.constant.Constants;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0017\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J/\u0010\u0019\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J7\u0010\u001c\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010\u001e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001e\u0010\u0018J3\u0010%\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0 0\u001f2\u0006\u0010$\u001a\u00020#H\u0017¢\u0006\u0004\b%\u0010&J-\u0010*\u001a\u00020\u000f2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020!0\u001f2\u0006\u0010(\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\u0012H\u0007¢\u0006\u0004\b*\u0010+J!\u0010.\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\u000b2\b\u0010-\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b.\u0010/J!\u00102\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\u000b2\b\u00101\u001a\u0004\u0018\u000100H\u0016¢\u0006\u0004\b2\u00103J\u001f\u00106\u001a\u00020\u000f2\u0006\u00105\u001a\u0002042\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b6\u00107R\"\u0010\u0003\u001a\u00020\u00028\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010\u0005R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006A"}, d2 = {"Lcom/heytap/webview/extension/fragment/WebChromeClient;", "Landroid/webkit/WebChromeClient;", "Lcom/heytap/webview/extension/fragment/WebExtFragment;", "fragment", "<init>", "(Lcom/heytap/webview/extension/fragment/WebExtFragment;)V", "Landroid/webkit/ConsoleMessage;", "consoleMessage", "", "onConsoleMessage", "(Landroid/webkit/ConsoleMessage;)Z", "Landroid/webkit/WebView;", "webView", "", "newProgress", "", "onProgressChanged", "(Landroid/webkit/WebView;I)V", "", Constants.KEY_WEB_URL, "message", "Landroid/webkit/JsResult;", "result", "onJsAlert", "(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Landroid/webkit/JsResult;)Z", "onJsConfirm", "defaultValue", "Landroid/webkit/JsPromptResult;", "onJsPrompt", "(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/webkit/JsPromptResult;)Z", "onJsBeforeUnload", "Landroid/webkit/ValueCallback;", "", "Landroid/net/Uri;", "filePathCallback", "Landroid/webkit/WebChromeClient$FileChooserParams;", "fileChooserParams", "onShowFileChooser", "(Landroid/webkit/WebView;Landroid/webkit/ValueCallback;Landroid/webkit/WebChromeClient$FileChooserParams;)Z", "uploadFile", "acceptType", "capture", "openFileChooser", "(Landroid/webkit/ValueCallback;Ljava/lang/String;Ljava/lang/String;)V", "view", DBHealthReviewPlan.TITLE, "onReceivedTitle", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "Landroid/graphics/Bitmap;", "icon", "onReceivedIcon", "(Landroid/webkit/WebView;Landroid/graphics/Bitmap;)V", "Landroidx/appcompat/app/AppCompatDialog;", "dialog", "B", "(Landroidx/appcompat/app/AppCompatDialog;Landroid/webkit/JsResult;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/webview/extension/fragment/WebExtFragment;", "getFragment", "()Lcom/heytap/webview/extension/fragment/WebExtFragment;", "setFragment", "Landroid/content/Context;", "b", "Landroid/content/Context;", "context", "lib_webext_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWebChromeClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebChromeClient.kt\ncom/heytap/webview/extension/fragment/WebChromeClient\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,260:1\n1#2:261\n37#3,2:262\n*S KotlinDebug\n*F\n+ 1 WebChromeClient.kt\ncom/heytap/webview/extension/fragment/WebChromeClient\n*L\n198#1:262,2\n*E\n"})
/* loaded from: classes7.dex */
public class WebChromeClient extends android.webkit.WebChromeClient {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public WebExtFragment fragment;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public Context context;

    public WebChromeClient(@NotNull WebExtFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
    }

    public static final void A(FragmentActivity context, ValueCallback uploadFile, int i, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "$context");
        Intrinsics.checkNotNullParameter(uploadFile, "$uploadFile");
        if (i != -1) {
            uploadFile.onReceiveValue(null);
            return;
        }
        if (eao.a.f(context, intent != null ? intent.getData() : null)) {
            uploadFile.onReceiveValue(null);
        } else {
            uploadFile.onReceiveValue(intent != null ? intent.getData() : null);
        }
    }

    public static final void C(WebChromeClient this$0, WebChromeClient$showWithCancelOnDestroy$observer$1 observer, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(observer, "$observer");
        this$0.fragment.removeLifecycleObserver(observer);
    }

    public static final void o(JsResult result, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(result, "$result");
        result.confirm();
        dialogInterface.dismiss();
    }

    public static final void p(JsResult result, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(result, "$result");
        result.confirm();
    }

    public static final void q(JsResult result, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(result, "$result");
        result.confirm();
        dialogInterface.dismiss();
    }

    public static final void r(JsResult result, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(result, "$result");
        result.cancel();
        dialogInterface.dismiss();
    }

    public static final void s(JsResult result, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(result, "$result");
        result.cancel();
    }

    public static final void t(JsResult result, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(result, "$result");
        result.confirm();
        dialogInterface.dismiss();
    }

    public static final void u(JsResult result, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(result, "$result");
        result.cancel();
        dialogInterface.dismiss();
    }

    public static final void v(JsResult result, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(result, "$result");
        result.cancel();
    }

    public static final void w(JsPromptResult result, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(result, "$result");
        result.cancel();
        dialogInterface.dismiss();
    }

    public static final void x(JsPromptResult result, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(result, "$result");
        result.cancel();
    }

    public static final void y(COUIEditText cOUIEditText, JsPromptResult result, String defaultValue, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(result, "$result");
        Intrinsics.checkNotNullParameter(defaultValue, "$defaultValue");
        String strValueOf = String.valueOf(cOUIEditText.getText());
        if (!TextUtils.isEmpty(strValueOf)) {
            defaultValue = strValueOf;
        }
        result.confirm(defaultValue);
        dialogInterface.dismiss();
    }

    public static final void z(qda intentInfo, ValueCallback filePathCallback, FragmentActivity context, int i, Intent intent) {
        ClipData clipData;
        Uri data;
        Intrinsics.checkNotNullParameter(intentInfo, "$intentInfo");
        Intrinsics.checkNotNullParameter(filePathCallback, "$filePathCallback");
        Intrinsics.checkNotNullParameter(context, "$context");
        if (i != -1) {
            Uri imageUri = intentInfo.getImageUri();
            if (imageUri != null) {
                context.getContentResolver().delete(imageUri, null, null);
            }
            filePathCallback.onReceiveValue(null);
            return;
        }
        if (intent != null && (data = intent.getData()) != null) {
            if (eao.a.f(context, data)) {
                filePathCallback.onReceiveValue(null);
                return;
            } else {
                filePathCallback.onReceiveValue(new Uri[]{data});
                return;
            }
        }
        if (intent == null || (clipData = intent.getClipData()) == null) {
            clipData = null;
        } else {
            ArrayList arrayList = new ArrayList();
            int itemCount = clipData.getItemCount();
            for (int i2 = 0; i2 < itemCount; i2++) {
                if (!eao.a.f(context, clipData.getItemAt(i2).getUri())) {
                    Uri uri = clipData.getItemAt(i2).getUri();
                    Intrinsics.checkNotNullExpressionValue(uri, "this.getItemAt(i).uri");
                    arrayList.add(uri);
                }
            }
            filePathCallback.onReceiveValue(arrayList.toArray(new Uri[0]));
        }
        if (clipData == null) {
            Uri imageUri2 = intentInfo.getImageUri();
            if (imageUri2 == null) {
                imageUri2 = null;
            } else if (!k63.a.d(context, imageUri2) || eao.a.f(context, imageUri2)) {
                filePathCallback.onReceiveValue(null);
            } else {
                filePathCallback.onReceiveValue(new Uri[]{imageUri2});
            }
            if (imageUri2 == null) {
                filePathCallback.onReceiveValue(null);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [androidx.lifecycle.LifecycleObserver, com.heytap.webview.extension.fragment.WebChromeClient$showWithCancelOnDestroy$observer$1] */
    public final void B(AppCompatDialog dialog, final JsResult result) {
        FragmentActivity activity = this.fragment.getActivity();
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            result.cancel();
            return;
        }
        final ?? r02 = new LifecycleObserver() { // from class: com.heytap.webview.extension.fragment.WebChromeClient$showWithCancelOnDestroy$observer$1
            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                result.cancel();
            }
        };
        this.fragment.addLifecycleObserver(r02);
        dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.oplus.aiunit.vision.ifp
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                WebChromeClient.C(this.i, r02, dialogInterface);
            }
        });
        dialog.show();
    }

    @Override // android.webkit.WebChromeClient
    @CallSuper
    public boolean onConsoleMessage(@NotNull ConsoleMessage consoleMessage) {
        Intrinsics.checkNotNullParameter(consoleMessage, "consoleMessage");
        wfp.a.b().a(consoleMessage);
        return false;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsAlert(@NotNull WebView webView, @NotNull String url, @NotNull String message, @NotNull final JsResult result) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(result, "result");
        Context activity = this.context;
        if (activity == null && (activity = this.fragment.getActivity()) == null) {
            result.cancel();
            return true;
        }
        AlertDialog alertDialogCreate = new COUIAlertDialogBuilder(activity).setTitle(R$string.on_js_dialog_alert_title).setMessage(message).setPositiveButton(R$string.alert_dialog_ok, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.efp
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                WebChromeClient.o(result, dialogInterface, i);
            }
        }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.oplus.aiunit.vision.jfp
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                WebChromeClient.p(result, dialogInterface);
            }
        }).create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "COUIAlertDialogBuilder(a…) }\n            .create()");
        B(alertDialogCreate, result);
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsBeforeUnload(@NotNull WebView webView, @NotNull String url, @NotNull String message, @NotNull final JsResult result) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(result, "result");
        Context activity = this.context;
        if (activity == null && (activity = this.fragment.getActivity()) == null) {
            result.cancel();
            return true;
        }
        AlertDialog alertDialogCreate = new COUIAlertDialogBuilder(activity).setTitle(R$string.on_js_dialog_before_js_unload_title).setMessage(message).setPositiveButton(R$string.alert_dialog_ok, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.lfp
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                WebChromeClient.q(result, dialogInterface, i);
            }
        }).setNegativeButton(R$string.alert_dialog_cancel, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.mfp
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                WebChromeClient.r(result, dialogInterface, i);
            }
        }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.oplus.aiunit.vision.nfp
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                WebChromeClient.s(result, dialogInterface);
            }
        }).create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "COUIAlertDialogBuilder(a…) }\n            .create()");
        B(alertDialogCreate, result);
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsConfirm(@NotNull WebView webView, @NotNull String url, @NotNull String message, @NotNull final JsResult result) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(result, "result");
        Context activity = this.context;
        if (activity == null && (activity = this.fragment.getActivity()) == null) {
            result.cancel();
            return true;
        }
        AlertDialog alertDialogCreate = new COUIAlertDialogBuilder(activity).setTitle(R$string.on_js_dialog_confirm_title).setMessage(message).setPositiveButton(R$string.alert_dialog_ok, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.ffp
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                WebChromeClient.t(result, dialogInterface, i);
            }
        }).setNegativeButton(R$string.alert_dialog_cancel, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.gfp
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                WebChromeClient.u(result, dialogInterface, i);
            }
        }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.oplus.aiunit.vision.hfp
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                WebChromeClient.v(result, dialogInterface);
            }
        }).create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "COUIAlertDialogBuilder(a…) }\n            .create()");
        B(alertDialogCreate, result);
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsPrompt(@NotNull WebView webView, @NotNull String url, @NotNull String message, @NotNull final String defaultValue, @NotNull final JsPromptResult result) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        Intrinsics.checkNotNullParameter(result, "result");
        Context activity = this.context;
        if (activity == null && (activity = this.fragment.getActivity()) == null) {
            result.cancel();
            return true;
        }
        View viewInflate = View.inflate(activity, R$layout.dialog_edit_js_prompt_layout, null);
        final COUIEditText cOUIEditText = (COUIEditText) viewInflate.findViewById(R$id.js_prompt_edit_text);
        cOUIEditText.setHint(defaultValue);
        AlertDialog alertDialogCreate = new COUIAlertDialogBuilder(activity).setTitle(R$string.on_js_dialog_prompt_title).setMessage(message).setView(viewInflate).setPositiveButton(R$string.alert_dialog_ok, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.ofp
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                WebChromeClient.y(cOUIEditText, result, defaultValue, dialogInterface, i);
            }
        }).setNegativeButton(R$string.alert_dialog_cancel, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.pfp
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                WebChromeClient.w(result, dialogInterface, i);
            }
        }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.oplus.aiunit.vision.qfp
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                WebChromeClient.x(result, dialogInterface);
            }
        }).create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "COUIAlertDialogBuilder(a…) }\n            .create()");
        B(alertDialogCreate, result);
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(@NotNull WebView webView, int newProgress) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        this.fragment.onProgressChanged$lib_webext_release(newProgress);
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedIcon(@NotNull WebView view, @Nullable Bitmap icon) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.fragment.onReceivedIcon(icon);
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedTitle(@NotNull WebView view, @Nullable String title) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.fragment.onReceivedTitle(title);
    }

    @Override // android.webkit.WebChromeClient
    @TargetApi(21)
    public boolean onShowFileChooser(@NotNull WebView webView, @NotNull final ValueCallback<Uri[]> filePathCallback, @NotNull WebChromeClient.FileChooserParams fileChooserParams) throws IOException {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(filePathCallback, "filePathCallback");
        Intrinsics.checkNotNullParameter(fileChooserParams, "fileChooserParams");
        final FragmentActivity activity = this.fragment.getActivity();
        if (activity != null) {
            Intent intentCreateIntent = fileChooserParams.createIntent();
            Intrinsics.checkNotNullExpressionValue(intentCreateIntent, "fileChooserParams.createIntent()");
            intentCreateIntent.putExtra("android.intent.extra.ALLOW_MULTIPLE", fileChooserParams.getMode() == 1);
            Intent intent = new Intent("android.intent.action.CHOOSER");
            intent.putExtra("android.intent.extra.INTENT", intentCreateIntent);
            k63 k63Var = k63.a;
            String[] acceptTypes = fileChooserParams.getAcceptTypes();
            Intrinsics.checkNotNullExpressionValue(acceptTypes, "fileChooserParams.acceptTypes");
            final qda qdaVarB = k63Var.b(activity, acceptTypes, fileChooserParams.isCaptureEnabled());
            intent.putExtra("android.intent.extra.INITIAL_INTENTS", qdaVarB.getIntents());
            this.fragment.startActivityForResult(intent, 65505, new zx9() { // from class: com.oplus.aiunit.vision.rfp
                @Override // com.oplus.aiunit.vision.zx9
                public final void a(int i, Intent intent2) {
                    com.heytap.webview.extension.fragment.WebChromeClient.z(qdaVarB, filePathCallback, activity, i, intent2);
                }
            });
        }
        return true;
    }

    @Deprecated(message = "deprecated for API 19")
    @Keep
    public final void openFileChooser(@NotNull final ValueCallback<Uri> uploadFile, @NotNull String acceptType, @NotNull String capture) {
        Intrinsics.checkNotNullParameter(uploadFile, "uploadFile");
        Intrinsics.checkNotNullParameter(acceptType, "acceptType");
        Intrinsics.checkNotNullParameter(capture, "capture");
        final FragmentActivity activity = this.fragment.getActivity();
        if (activity != null) {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType(acceptType);
            intent.addCategory("android.intent.category.OPENABLE");
            Intent chooserIntent = Intent.createChooser(intent, this.fragment.getString(R$string.js_file_chooser_title));
            WebExtFragment webExtFragment = this.fragment;
            Intrinsics.checkNotNullExpressionValue(chooserIntent, "chooserIntent");
            webExtFragment.startActivityForResult(chooserIntent, 65505, new zx9() { // from class: com.oplus.aiunit.vision.kfp
                @Override // com.oplus.aiunit.vision.zx9
                public final void a(int i, Intent intent2) {
                    com.heytap.webview.extension.fragment.WebChromeClient.A(activity, uploadFile, i, intent2);
                }
            });
        }
    }
}
