package com.heytap.health.settings.watch.aboutwatch.opensource;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.webkit.WebView;
import androidx.appcompat.app.AlertDialog;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.result.zza;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.google.android.libraries.wear.companion.watchlicenses.LicenseContent;
import com.google.android.libraries.wear.companion.watchlicenses.LicenseKey;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.devicemanager.util.WearOsHelper;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.watch.aboutwatch.opensource.OpenSourceLicensesAppActivity;
import com.oplus.aiunit.vision.ed0;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.lo4;
import com.support.dialog.R$style;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\u0003J\r\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u0003J\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0003R\u0014\u0010\u0015\u001a\u00020\u000e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u0014R\u0018\u0010!\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u0014R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lcom/heytap/health/settings/watch/aboutwatch/opensource/OpenSourceLicensesAppActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "Y", "sa", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "initView", "onBackPressed", "wa", "", "text", "xa", "(Ljava/lang/String;)V", "ya", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "TAG", "Landroid/webkit/WebView;", "j", "Landroid/webkit/WebView;", "licensesView", "Lcom/google/android/libraries/wear/companion/watch/Watch;", "k", "Lcom/google/android/libraries/wear/companion/watch/Watch;", "watch", CmcdData.STREAM_TYPE_LIVE, "licenseName", CmcdData.OBJECT_TYPE_MANIFEST, "appLicenseUri", "Landroidx/appcompat/app/AlertDialog;", "n", "Landroidx/appcompat/app/AlertDialog;", "mLoadingDialog", "Landroid/os/Handler;", "o", "Landroid/os/Handler;", "timeoutHandler", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class OpenSourceLicensesAppActivity extends BaseActivity {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "OpenSourceActivity";

    /* renamed from: j, reason: from kotlin metadata */
    public WebView licensesView;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public Watch watch;

    /* renamed from: l, reason: from kotlin metadata */
    public String licenseName;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public String appLicenseUri;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public AlertDialog mLoadingDialog;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public Handler timeoutHandler;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public a(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    private final void Y() {
        if (this.mLoadingDialog == null) {
            this.mLoadingDialog = new COUIAlertDialogBuilder(this, R$style.COUIAlertDialog_Rotating).create();
        }
        AlertDialog alertDialog = this.mLoadingDialog;
        if (alertDialog != null) {
            alertDialog.setTitle(R$string.settings_about_watch_loading);
        }
        AlertDialog alertDialog2 = this.mLoadingDialog;
        if (alertDialog2 != null) {
            alertDialog2.setCanceledOnTouchOutside(false);
        }
        AlertDialog alertDialog3 = this.mLoadingDialog;
        if (alertDialog3 != null) {
            alertDialog3.setCancelable(false);
        }
        ed0.INSTANCE.c(this.mLoadingDialog);
    }

    private final void sa() {
        AlertDialog alertDialog = this.mLoadingDialog;
        if (alertDialog != null) {
            alertDialog.cancel();
        }
    }

    public static final Unit ta(OpenSourceLicensesAppActivity openSourceLicensesAppActivity, Result result) {
        String str = openSourceLicensesAppActivity.TAG;
        Object zza = result.getZza();
        if (zza instanceof zza) {
            zza = null;
        }
        LicenseContent licenseContent = (LicenseContent) zza;
        f2b.o(str, " getSystemLicense = " + (licenseContent != null ? licenseContent.getText() : null) + " ");
        openSourceLicensesAppActivity.sa();
        openSourceLicensesAppActivity.wa();
        Object zza2 = result.getZza();
        LicenseContent licenseContent2 = (LicenseContent) (zza2 instanceof zza ? null : zza2);
        if (licenseContent2 != null) {
            openSourceLicensesAppActivity.xa(licenseContent2.getText());
        }
        return Unit.INSTANCE;
    }

    public static final Unit ua(OpenSourceLicensesAppActivity openSourceLicensesAppActivity, Result result) {
        String str = openSourceLicensesAppActivity.TAG;
        Object zza = result.getZza();
        if (zza instanceof zza) {
            zza = null;
        }
        LicenseContent licenseContent = (LicenseContent) zza;
        f2b.o(str, " getAppLicense = " + (licenseContent != null ? licenseContent.getText() : null) + " ");
        openSourceLicensesAppActivity.sa();
        openSourceLicensesAppActivity.wa();
        Object zza2 = result.getZza();
        LicenseContent licenseContent2 = (LicenseContent) (zza2 instanceof zza ? null : zza2);
        if (licenseContent2 != null) {
            openSourceLicensesAppActivity.xa(licenseContent2.getText());
        }
        return Unit.INSTANCE;
    }

    public static final void va(OpenSourceLicensesAppActivity openSourceLicensesAppActivity) {
        WebView webView = openSourceLicensesAppActivity.licensesView;
        WebView webView2 = null;
        if (webView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("licensesView");
            webView = null;
        }
        if (!webView.canGoBack()) {
            openSourceLicensesAppActivity.finish();
            return;
        }
        WebView webView3 = openSourceLicensesAppActivity.licensesView;
        if (webView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("licensesView");
        } else {
            webView2 = webView3;
        }
        webView2.goBack();
    }

    public static final void za(OpenSourceLicensesAppActivity openSourceLicensesAppActivity) {
        openSourceLicensesAppActivity.sa();
        f2b.o(openSourceLicensesAppActivity.TAG, " get app license form google time out");
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public final void initView() {
        this.licenseName = String.valueOf(getIntent().getStringExtra("openSourceLicenseName"));
        this.appLicenseUri = getIntent().getStringExtra("openSourceLicenseUri");
        Y();
        this.mToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        View viewFindViewById = findViewById(R$id.tv_desc);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.licensesView = (WebView) viewFindViewById;
        this.mToolbar.setTitle(getResources().getString(R$string.settings_open_source_licenses_watch));
        WebView webView = this.licensesView;
        String str = null;
        if (webView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("licensesView");
            webView = null;
        }
        webView.getSettings().setAllowFileAccess(false);
        initToolbar(this.mToolbar, true);
        this.watch = WearOsHelper.a.q(lo4.managerApi.getCurrActiveMac());
        String str2 = this.TAG;
        String str3 = this.licenseName;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("licenseName");
            str3 = null;
        }
        f2b.o(str2, " licenseName = " + str3);
        ya();
        Watch watch = this.watch;
        if (watch == null) {
            sa();
            wa();
            return;
        }
        String str4 = this.licenseName;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("licenseName");
            str4 = null;
        }
        if (Intrinsics.areEqual(str4, "System License")) {
            watch.getLicensesModel().getSystemLicenses().toLiveData().observe(this, new a(new Function1() { // from class: com.oplus.aiunit.vision.dmd
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OpenSourceLicensesAppActivity.ta(this.i, (Result) obj);
                }
            }));
            return;
        }
        String str5 = this.licenseName;
        if (str5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("licenseName");
        } else {
            str = str5;
        }
        watch.getLicensesModel().getAppLicense(new LicenseKey(str)).toLiveData().observe(this, new a(new Function1() { // from class: com.oplus.aiunit.vision.emd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OpenSourceLicensesAppActivity.ua(this.i, (Result) obj);
            }
        }));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        f2b.c(this.TAG, "onBackPressed");
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.fmd
            @Override // java.lang.Runnable
            public final void run() {
                OpenSourceLicensesAppActivity.va(this.i);
            }
        });
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.settings_activity_open_source_licenses_app);
        initView();
    }

    public final void wa() {
        Handler handler = this.timeoutHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    public final void xa(String text) {
        WebView webView;
        WebView webView2 = this.licensesView;
        if (webView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("licensesView");
            webView2 = null;
        }
        webView2.getSettings().setDefaultTextEncodingName("utf-8");
        WebView webView3 = this.licensesView;
        if (webView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("licensesView");
            webView = null;
        } else {
            webView = webView3;
        }
        webView.loadDataWithBaseURL(null, text, "text/html", "utf-8", null);
    }

    public final void ya() {
        if (this.timeoutHandler == null) {
            this.timeoutHandler = new Handler(Looper.getMainLooper());
        }
        Handler handler = this.timeoutHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        Handler handler2 = this.timeoutHandler;
        if (handler2 != null) {
            handler2.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.gmd
                @Override // java.lang.Runnable
                public final void run() {
                    OpenSourceLicensesAppActivity.za(this.i);
                }
            }, 60000L);
        }
    }
}
