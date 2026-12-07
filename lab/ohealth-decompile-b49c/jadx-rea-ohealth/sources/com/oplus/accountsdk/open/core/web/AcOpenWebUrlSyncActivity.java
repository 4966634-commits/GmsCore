package com.oplus.accountsdk.open.core.web;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.heytap.health.dataShare.StravaActivity;
import com.oplus.accountsdk.base.account.beans.AcApiResponse;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.R$attr;
import com.oplus.accountsdk.open.R$dimen;
import com.oplus.accountsdk.open.core.config.AcOpenCoreConfig;
import com.oplus.accountsdk.open.core.constants.AcOpenResponseEnum;
import com.oplus.accountsdk.open.core.storage.AcOpenStorageHelper;
import com.oplus.accountsdk.open.core.trace.AcOpenCoreSourceInfo;
import com.oplus.accountsdk.open.core.web.AcOpenWebUrlSyncActivity;
import com.oplus.accountsdk.open.core.web.fragment.AcOpenOAuthPanelFragment;
import com.oplus.accountsdk.open.core.web.fragment.AcOpenWebViewFragment;
import com.oplus.aiunit.vision.bd;
import com.oplus.aiunit.vision.di;
import com.oplus.aiunit.vision.ee;
import com.oplus.aiunit.vision.ib;
import com.oplus.aiunit.vision.jh2;
import com.oplus.aiunit.vision.nd;
import com.oplus.aiunit.vision.pg;
import com.oplus.aiunit.vision.ri;
import com.oplus.aiunit.vision.zb2;
import com.oplus.aiunit.vision.zj;
import com.platform.account.webview.R$id;
import com.platform.account.webview.activity.BaseWebViewActivity;
import com.platform.account.webview.api.IWebViewCallback;
import com.platform.account.webview.api.WebViewError;
import com.platform.account.webview.api.WebViewResultReceiver;
import com.platform.account.webview.constant.Constants;
import com.platform.usercenter.account.ams.ipc.AcResultHelper;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes11.dex */
public class AcOpenWebUrlSyncActivity extends BaseWebViewActivity<AcOpenWebViewFragment> {
    public b i;
    public ResultReceiver j;
    public boolean k = false;
    public String l = "";
    public AcOpenCoreSourceInfo m;

    public class a implements IWebViewCallback {
        public a() {
        }

        @Override // com.platform.account.webview.api.IWebViewCallback
        public void onError(int i, String str) {
            ee.v(AcOpenWebUrlSyncActivity.this).A(AcOpenWebUrlSyncActivity.this.l, AcOpenWebUrlSyncActivity.this.m.getAppTraceId(), ri.b("fail", i + "", str));
            if (i == WebViewError.CANCELED.getErrorCode()) {
                Bundle bundle = new Bundle();
                ResponseEnum responseEnum = ResponseEnum.CANCEL;
                bundle.putString("data", ib.d(new AcApiResponse(responseEnum.getCode(), responseEnum.getRemark(), null)));
                if (AcOpenWebUrlSyncActivity.this.j != null) {
                    AcOpenWebUrlSyncActivity.this.j.send(0, bundle);
                    return;
                }
                AcLogUtil.w("AcOpenWebUrlSyncActivity", "handleUrlFetchError: receiver is null");
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("data", ib.d(new AcApiResponse(i, str, null)));
            if (AcOpenWebUrlSyncActivity.this.j != null) {
                AcOpenWebUrlSyncActivity.this.j.send(-1, bundle2);
            } else {
                AcLogUtil.w("AcOpenWebUrlSyncActivity", "handleUrlFetchError: receiver is null");
            }
        }

        @Override // com.platform.account.webview.api.IWebViewCallback
        public void onSuccess(String str) {
            AcLogUtil.i("AcOpenWebUrlSyncActivity", "OAuth WebView onSuccess");
            Bundle bundle = new Bundle();
            bundle.putString("data", ib.d(new AcApiResponse(ResponseEnum.SUCCESS, str)));
            if (AcOpenWebUrlSyncActivity.this.j != null) {
                AcOpenWebUrlSyncActivity.this.j.send(-1, bundle);
            } else {
                AcLogUtil.w("AcOpenWebUrlSyncActivity", "handleUrlFetchError: receiver is null");
            }
            ee.v(AcOpenWebUrlSyncActivity.this).A(AcOpenWebUrlSyncActivity.this.l, AcOpenWebUrlSyncActivity.this.m.getAppTraceId(), ri.b("success", "", ""));
        }
    }

    public class b extends BroadcastReceiver {
        public b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            AcLogUtil.i("AcOpenWebUrlSyncActivity", "LogoutBroadcast receive");
            if (nd.a().equals(intent.getAction())) {
                AcLogUtil.i("AcOpenWebUrlSyncActivity", "Logout finish page");
                AcOpenWebUrlSyncActivity.this.finish();
            }
        }

        public /* synthetic */ b(AcOpenWebUrlSyncActivity acOpenWebUrlSyncActivity, a aVar) {
            this();
        }
    }

    public static /* synthetic */ void qa(AcOpenWebUrlSyncActivity acOpenWebUrlSyncActivity, COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        acOpenWebUrlSyncActivity.getClass();
        if (event == Lifecycle.Event.ON_RESUME) {
            cOUIBottomSheetDialogFragment.getBottomSheetDialog().setFollowWindowChange(true);
        }
        if (event == Lifecycle.Event.ON_DESTROY) {
            acOpenWebUrlSyncActivity.finish();
        }
    }

    public static /* synthetic */ void ra(final AcOpenWebUrlSyncActivity acOpenWebUrlSyncActivity) {
        acOpenWebUrlSyncActivity.getClass();
        try {
            final String strVa = acOpenWebUrlSyncActivity.va(acOpenWebUrlSyncActivity.getApplication(), acOpenWebUrlSyncActivity.getIntent());
            zj.a().f(new Runnable() { // from class: com.oplus.aiunit.vision.xh
                @Override // java.lang.Runnable
                public final void run() {
                    AcOpenWebUrlSyncActivity acOpenWebUrlSyncActivity2 = this.i;
                    acOpenWebUrlSyncActivity2.Aa(acOpenWebUrlSyncActivity2.getIntent(), strVa, null);
                }
            });
        } catch (Exception e) {
            AcLogUtil.e("AcOpenWebUrlSyncActivity", "buildUrlFromIntent exception: " + e.getMessage(), e);
            zj.a().f(new Runnable() { // from class: com.oplus.aiunit.vision.yh
                @Override // java.lang.Runnable
                public final void run() {
                    AcOpenWebUrlSyncActivity acOpenWebUrlSyncActivity2 = this.i;
                    acOpenWebUrlSyncActivity2.Aa(acOpenWebUrlSyncActivity2.getIntent(), null, e);
                }
            });
        }
    }

    public final void Aa(@NonNull Intent intent, @Nullable String str, @Nullable Exception exc) {
        String str2;
        if (isFinishing() || isDestroyed()) {
            AcLogUtil.w("AcOpenWebUrlSyncActivity", "Skip URL fetch " + (exc == null ? "result" : StravaActivity.ERROR) + " because activity is finishing or destroyed");
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            intent.putExtra(Constants.KEY_WEB_URL, str);
            AcLogUtil.i("AcOpenWebUrlSyncActivity", "URL fetched successfully: " + str);
            Ba();
            Ca(str);
            return;
        }
        if (exc == null) {
            str2 = "buildUrlFromIntent returned null, action=" + intent.getAction();
        } else {
            str2 = "exception: " + exc.getMessage();
        }
        AcLogUtil.e("AcOpenWebUrlSyncActivity", "Failed to fetch URL: code=-1, msg=" + str2);
        Ba();
        za(-1, str2);
    }

    public void Ba() {
        AcLogUtil.d("AcOpenWebUrlSyncActivity", "hideLoadingState: URL fetched, ready to show Fragment");
    }

    public final void Ca(@NonNull String str) {
        Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(R$id.fragment_container_view);
        if (!(fragmentFindFragmentById instanceof AcOpenWebViewFragment)) {
            AcLogUtil.w("AcOpenWebUrlSyncActivity", "loadUrlOnCurrentFragment: no AcOpenWebViewFragment in container, fallback to showWebViewFragment");
            getIntent().putExtra(Constants.KEY_WEB_URL, str);
            showWebViewFragment(getSupportFragmentManager(), getIntent().getExtras());
        } else {
            AcLogUtil.i("AcOpenWebUrlSyncActivity", "Load URL on existing fragment: " + str);
            ((AcOpenWebViewFragment) fragmentFindFragmentById).m0(str);
        }
    }

    public final void Da() {
        AcOpenCoreConfig acOpenCoreConfigA = bd.c().a();
        if (acOpenCoreConfigA != null && !TextUtils.isEmpty(acOpenCoreConfigA.getAppI())) {
            this.l = acOpenCoreConfigA.getAppI();
        }
        getIntent().putExtra("appId", this.l);
        this.m = new AcOpenCoreSourceInfo(this.l, getIntent().getStringExtra("X-Biz-TraceId"));
        getIntent().putExtra(Constants.KEY_BUSINESS_MODULE, TtmlNode.TEXT_EMPHASIS_MARK_OPEN);
        String action = getIntent().getAction();
        ee eeVarV = ee.v(this);
        String str = this.l;
        String appTraceId = this.m.getAppTraceId();
        if (action == null) {
            action = "";
        }
        eeVarV.k(str, appTraceId, ri.a(action));
        boolean z = false;
        if (getIntent().getBooleanExtra("key_need_check_login_status", false) && !AcOpenStorageHelper.getInstance(this).hasLoginState()) {
            z = true;
        }
        this.k = z;
        if (z) {
            AcLogUtil.i("AcOpenWebUrlSyncActivity", "needCheckLoginStatus return");
            return;
        }
        getIntent().putExtra("extra_source_info", ib.d(this.m));
        WebViewResultReceiver webViewResultReceiver = new WebViewResultReceiver(new a());
        if (getIntent().getParcelableExtra(Constants.KEY_RESULT_RECEIVER) == null) {
            getIntent().putExtra(Constants.KEY_RESULT_RECEIVER, webViewResultReceiver);
        }
    }

    public final void Ea() {
        IntentFilter intentFilter = new IntentFilter(nd.a());
        this.i = new b(this, null);
        AcLogUtil.i("AcOpenWebUrlSyncActivity", "register logout broadcast");
        LocalBroadcastManager.getInstance(this).registerReceiver(this.i, intentFilter);
    }

    public void Fa() {
        AcLogUtil.d("AcOpenWebUrlSyncActivity", "showLoadingState: URL is being fetched, waiting...");
    }

    @Override // com.platform.account.webview.activity.BaseWebViewActivity
    public void applyThemeOverlays() {
        jh2.i().b(this);
    }

    @Override // com.platform.account.webview.activity.BaseWebViewActivity, com.heytap.webview.extension.activity.AbstractWebExtActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        getWindow().setBackgroundDrawable(new ColorDrawable(zb2.a(this, R$attr.couiColorBackgroundWithCard)));
        this.j = (ResultReceiver) getIntent().getParcelableExtra(AcResultHelper.KEY_SDK_RESULT_RECEIVER);
        di.f(this);
        Da();
        super.onCreate(bundle);
        if (!this.k) {
            String stringExtra = getIntent().getStringExtra(Constants.KEY_WEB_URL);
            if (TextUtils.isEmpty(stringExtra)) {
                Fa();
                wa();
            } else {
                AcLogUtil.i("AcOpenWebUrlSyncActivity", "URL already in Intent, skip async fetch: " + stringExtra);
            }
            Ea();
            pg.d(this);
            return;
        }
        ee eeVarV = ee.v(this);
        String str = this.l;
        String appTraceId = this.m.getAppTraceId();
        StringBuilder sb = new StringBuilder();
        AcOpenResponseEnum acOpenResponseEnum = AcOpenResponseEnum.WEB_NEED_LOGIN;
        sb.append(acOpenResponseEnum.getCode());
        sb.append("");
        eeVarV.A(str, appTraceId, ri.b("fail", sb.toString(), acOpenResponseEnum.getRemark() + "_" + getIntent().getAction()));
        AcLogUtil.i("AcOpenWebUrlSyncActivity", "onCreate: not login (no new token and no old account info), finish with ERROR_NOT_AUTH");
        ResponseEnum responseEnum = ResponseEnum.ERROR_NOT_AUTH;
        za(responseEnum.getCode(), responseEnum.getRemark());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.i != null) {
            AcLogUtil.i("AcOpenWebUrlSyncActivity", "unregister logout broadcast");
            LocalBroadcastManager.getInstance(this).unregisterReceiver(this.i);
            this.i = null;
        }
    }

    @Override // com.platform.account.webview.activity.BaseWebViewActivity
    public void showPanelFragment(FragmentManager fragmentManager, Bundle bundle) {
        if (fragmentManager == null) {
            AcLogUtil.w("AcOpenWebUrlSyncActivity", "showPanelFragment: fragmentManager");
            return;
        }
        AcOpenOAuthPanelFragment acOpenOAuthPanelFragment = new AcOpenOAuthPanelFragment();
        acOpenOAuthPanelFragment.setArguments(bundle);
        final COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = new COUIBottomSheetDialogFragment();
        cOUIBottomSheetDialogFragment.setDraggable(false);
        cOUIBottomSheetDialogFragment.setMainPanelFragment(acOpenOAuthPanelFragment);
        int dimension = (int) getResources().getDimension(R$dimen.ac_dimen_common_458_dp);
        if (bundle != null) {
            dimension = bundle.getInt(Constants.KEY_PANEL_HEIGHT, dimension);
        }
        cOUIBottomSheetDialogFragment.setHeight(dimension);
        cOUIBottomSheetDialogFragment.show(fragmentManager, "AcOpenWebUrlSyncActivity");
        cOUIBottomSheetDialogFragment.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: com.oplus.aiunit.vision.vh
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                AcOpenWebUrlSyncActivity.qa(this.i, cOUIBottomSheetDialogFragment, lifecycleOwner, event);
            }
        });
    }

    @Nullable
    public String va(@NonNull Application application, @NonNull Intent intent) {
        String action = intent.getAction();
        if (action == null) {
            return null;
        }
        switch (action) {
            case "com.usercenter.action.activity.SDK_CORE_SETTING":
                break;
        }
        return null;
    }

    public void wa() {
        zj.a().g(new Runnable() { // from class: com.oplus.aiunit.vision.wh
            @Override // java.lang.Runnable
            public final void run() {
                AcOpenWebUrlSyncActivity.ra(this.i);
            }
        });
    }

    public final String xa() {
        AcOpenCoreConfig acOpenCoreConfigA = bd.c().a();
        return (acOpenCoreConfigA == null || TextUtils.isEmpty(acOpenCoreConfigA.getCountry())) ? "" : acOpenCoreConfigA.getCountry();
    }

    @Override // com.platform.account.webview.activity.BaseWebViewActivity
    /* renamed from: ya, reason: merged with bridge method [inline-methods] */
    public AcOpenWebViewFragment getWebViewFragment() {
        return new AcOpenWebViewFragment();
    }

    public void za(int i, @NonNull String str) {
        if (this.j != null) {
            Bundle bundle = new Bundle();
            bundle.putString("data", ib.d(new AcApiResponse(i, str, null)));
            this.j.send(-1, bundle);
        } else {
            AcLogUtil.w("AcOpenWebUrlSyncActivity", "handleUrlFetchError: receiver is null");
        }
        finish();
    }
}
