package com.heytap.health.core.webservice.uiObserver;

import android.content.Context;
import android.webkit.WebView;
import androidx.activity.ComponentActivity;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.base.resposiveui.config.a;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gua;

/* loaded from: classes10.dex */
public class UiStatusObserver implements LifecycleEventObserver {
    private static final String TAG = "UiStatusObserver";
    private Context context;
    private WebView webView;

    /* renamed from: com.heytap.health.core.webservice.uiObserver.UiStatusObserver$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$heytap$health$base$resposiveui$config$NearUIConfig$Status;

        static {
            int[] iArr = new int[NearUIConfig.Status.values().length];
            $SwitchMap$com$heytap$health$base$resposiveui$config$NearUIConfig$Status = iArr;
            try {
                iArr[NearUIConfig.Status.FOLD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$heytap$health$base$resposiveui$config$NearUIConfig$Status[NearUIConfig.Status.UNFOLD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$heytap$health$base$resposiveui$config$NearUIConfig$Status[NearUIConfig.Status.UNFOLDING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$heytap$health$base$resposiveui$config$NearUIConfig$Status[NearUIConfig.Status.UNKNOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public UiStatusObserver(Context context, WebView webView) {
        this.webView = webView;
        this.context = context;
        doListen();
    }

    private void doListen() {
        f2b.o(TAG, "start listen uiStatus:" + this.context);
        Object obj = this.context;
        if (obj instanceof AppCompatActivity) {
            gua.b(((LifecycleOwner) obj).getLifecycle(), this);
            a.m(this.context).p().observe((ComponentActivity) this.context, new Observer() { // from class: com.oplus.aiunit.vision.hyn
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj2) {
                    this.i.lambda$doListen$0((NearUIConfig.Status) obj2);
                }
            });
            a.m(this.context).o().observe((ComponentActivity) this.context, new Observer() { // from class: com.oplus.aiunit.vision.jyn
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj2) {
                    this.i.lambda$doListen$1((Integer) obj2);
                }
            });
        }
    }

    private String getFormatJs(String str, String... strArr) {
        StringBuilder sb = new StringBuilder();
        if (strArr == null || strArr.length == 0) {
            return String.format("javascript:if(window.App.foldScreen){window.App.foldScreen.%s('%s');}", str, "");
        }
        for (String str2 : strArr) {
            sb.append(str2);
            sb.append(Consistents.CONTACT_DOS);
        }
        sb.deleteCharAt(sb.length() - 1);
        return String.format("javascript:if(window.App.foldScreen){window.App.foldScreen.%s('%s');}", str, sb.toString());
    }

    public static String getOrientation(int i) {
        return i == 2 ? "LANDSCAPE" : "PORTRAIT";
    }

    public static String getStatus(NearUIConfig.Status status) {
        int i = AnonymousClass1.$SwitchMap$com$heytap$health$base$resposiveui$config$NearUIConfig$Status[status.ordinal()];
        return i != 2 ? i != 3 ? i != 4 ? "FOLD" : "UNKNOWN" : "UNFOLDING" : "UNFOLD";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$doListen$0(NearUIConfig.Status status) {
        String formatJs = getFormatJs("onScreenStatusChanged", getStatus(status));
        f2b.c(TAG, "context:" + this.context + "uiStatusChanged,get formatJs:" + formatJs);
        this.webView.evaluateJavascript(formatJs, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$doListen$1(Integer num) {
        String formatJs = getFormatJs("onOrientationChanged", getOrientation(num.intValue()));
        f2b.c(TAG, "context:" + this.context + "orientationChanged,get formatJs:" + formatJs);
        this.webView.evaluateJavascript(formatJs, null);
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(@NonNull LifecycleOwner lifecycleOwner, @NonNull Lifecycle.Event event) {
        if (event.equals(Lifecycle.Event.ON_DESTROY)) {
            this.context = null;
            this.webView = null;
        }
    }
}
