package com.heytap.webview.extension.activity;

import android.content.res.Configuration;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.heytap.webview.extension.R$layout;
import com.heytap.webview.extension.fragment.WebExtFragment;
import com.oplus.aiunit.vision.d7l;
import com.oplus.aiunit.vision.lsl;
import com.oplus.aiunit.vision.na0;
import com.oplus.aiunit.vision.yr9;
import com.platform.account.webview.constant.Constants;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0019\u0010\n\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\u0017\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0004J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001a\u0010\u0004R\u0016\u0010\u001c\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\"\u0010\u001f\u001a\u00020\u001e8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/heytap/webview/extension/activity/AbstractWebExtActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "Lcom/oplus/aiunit/vision/yr9;", "<init>", "()V", "", "changeStatubarColor", "initWindowAndDecor", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", Constants.JS_ACTION_ON_RESUME, "onBackPressed", "Lcom/heytap/webview/extension/fragment/WebExtFragment;", "fragment", "pop", "(Lcom/heytap/webview/extension/fragment/WebExtFragment;)V", "push", "popAll", "top", "()Lcom/heytap/webview/extension/fragment/WebExtFragment;", "popBack", "Lcom/oplus/aiunit/vision/lsl;", "styleFragmentManager", "Lcom/oplus/aiunit/vision/lsl;", "", "webViewToSaveInstanceState", "Z", "getWebViewToSaveInstanceState", "()Z", "setWebViewToSaveInstanceState", "(Z)V", "lib_webext_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes7.dex */
public abstract class AbstractWebExtActivity extends AppCompatActivity implements yr9 {
    private lsl styleFragmentManager;
    private boolean webViewToSaveInstanceState = true;

    private final void changeStatubarColor() {
        d7l.a.b(this, !r0.a(this));
    }

    private final void initWindowAndDecor() {
        getWindow().setStatusBarColor(0);
        getWindow().getDecorView().setSystemUiVisibility(1280);
    }

    public boolean getWebViewToSaveInstanceState() {
        return this.webViewToSaveInstanceState;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        lsl lslVar = this.styleFragmentManager;
        if (lslVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("styleFragmentManager");
            lslVar = null;
        }
        if (lslVar.b()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NotNull Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        changeStatubarColor();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        initWindowAndDecor();
        super.onCreate(savedInstanceState);
        setContentView(R$layout.activity_webext_layout);
        na0.c(this);
        lsl lslVar = new lsl(this);
        this.styleFragmentManager = lslVar;
        lslVar.c(savedInstanceState, getWebViewToSaveInstanceState());
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        changeStatubarColor();
    }

    @Override // com.oplus.aiunit.vision.yr9
    public void pop(@NotNull WebExtFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        lsl lslVar = this.styleFragmentManager;
        if (lslVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("styleFragmentManager");
            lslVar = null;
        }
        lslVar.d(fragment);
    }

    public void popAll() {
        finish();
    }

    public void popBack() {
        Unit unit;
        WebExtFragment pVar = top();
        if (pVar != null) {
            pop(pVar);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            popAll();
        }
    }

    @Override // com.oplus.aiunit.vision.yr9
    public void push(@NotNull WebExtFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        lsl lslVar = this.styleFragmentManager;
        if (lslVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("styleFragmentManager");
            lslVar = null;
        }
        lslVar.e(fragment);
    }

    public void setWebViewToSaveInstanceState(boolean z) {
        this.webViewToSaveInstanceState = z;
    }

    @Nullable
    public WebExtFragment top() {
        lsl lslVar = this.styleFragmentManager;
        if (lslVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("styleFragmentManager");
            lslVar = null;
        }
        return lslVar.f();
    }
}
