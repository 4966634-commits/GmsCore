package com.heytap.health.core.webservice.uiObserver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.webkit.WebView;
import androidx.activity.ComponentActivity;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.heytap.health.core.webservice.utils.CallJsUtils;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gua;
import com.oplus.aiunit.vision.y12;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00182\u00020\u0001:\u0002\u0018\u0019B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/core/webservice/uiObserver/EcgEventObserver;", "Landroidx/lifecycle/LifecycleEventObserver;", "context", "Landroid/content/Context;", "webView", "Landroid/webkit/WebView;", "<init>", "(Landroid/content/Context;Landroid/webkit/WebView;)V", "getContext", "()Landroid/content/Context;", "getWebView", "()Landroid/webkit/WebView;", "receiver", "Lcom/heytap/health/core/webservice/uiObserver/EcgEventObserver$EcgBroadcastReceiver;", "getReceiver", "()Lcom/heytap/health/core/webservice/uiObserver/EcgEventObserver$EcgBroadcastReceiver;", "setReceiver", "(Lcom/heytap/health/core/webservice/uiObserver/EcgEventObserver$EcgBroadcastReceiver;)V", "onStateChanged", "", "source", "Landroidx/lifecycle/LifecycleOwner;", NotificationCompat.CATEGORY_EVENT, "Landroidx/lifecycle/Lifecycle$Event;", "Companion", "EcgBroadcastReceiver", "lib_webservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class EcgEventObserver implements LifecycleEventObserver {

    @NotNull
    private static final String TAG = "EcgEventObserver";

    @NotNull
    private final Context context;

    @NotNull
    private EcgBroadcastReceiver receiver;

    @NotNull
    private final WebView webView;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/heytap/health/core/webservice/uiObserver/EcgEventObserver$EcgBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "webView", "Landroid/webkit/WebView;", "<init>", "(Landroid/webkit/WebView;)V", "getWebView", "()Landroid/webkit/WebView;", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "lib_webservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class EcgBroadcastReceiver extends BroadcastReceiver {

        @NotNull
        private final WebView webView;

        public EcgBroadcastReceiver(@NotNull WebView webView) {
            Intrinsics.checkNotNullParameter(webView, "webView");
            this.webView = webView;
        }

        @NotNull
        public final WebView getWebView() {
            return this.webView;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(@Nullable Context context, @Nullable Intent intent) {
            f2b.o(EcgEventObserver.TAG, "onReceive：receive ecg sync succeed broadcast refresh data >>");
            new CallJsUtils().call(this.webView, "ecgOperation", "onEcgListChange", CollectionsKt.emptyList());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public EcgEventObserver(@NotNull Context context, @NotNull WebView webView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(webView, "webView");
        this.context = context;
        this.webView = webView;
        this.receiver = new EcgBroadcastReceiver(webView);
        y12.a(context, this.receiver, new IntentFilter("com.heytap.health.action_sync_ecg_record_data"));
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.activity.ComponentActivity");
        gua.b(((ComponentActivity) context).getLifecycle(), this);
        f2b.o(TAG, "regist ：ecg sync broadcast >>");
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final EcgBroadcastReceiver getReceiver() {
        return this.receiver;
    }

    @NotNull
    public final WebView getWebView() {
        return this.webView;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(@NotNull LifecycleOwner source, @NotNull Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (WhenMappings.$EnumSwitchMapping$0[event.ordinal()] == 1) {
            this.context.unregisterReceiver(this.receiver);
        }
    }

    public final void setReceiver(@NotNull EcgBroadcastReceiver ecgBroadcastReceiver) {
        Intrinsics.checkNotNullParameter(ecgBroadcastReceiver, "<set-?>");
        this.receiver = ecgBroadcastReceiver;
    }
}
