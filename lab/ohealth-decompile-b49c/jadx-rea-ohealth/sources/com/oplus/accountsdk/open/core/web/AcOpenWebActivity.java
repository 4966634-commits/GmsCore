package com.oplus.accountsdk.open.core.web;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.core.web.fragment.AcOpenWebViewFragment;
import com.oplus.aiunit.vision.jh2;
import com.oplus.aiunit.vision.pg;
import com.platform.account.webview.activity.BaseWebViewActivity;
import com.platform.account.webview.constant.Constants;
import com.platform.usercenter.account.ams.ipc.AcResultHelper;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes11.dex */
public class AcOpenWebActivity extends BaseWebViewActivity<AcOpenWebViewFragment> {
    public b i;

    public class b extends BroadcastReceiver {
        public b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            AcLogUtil.i("AcOpenWebActivity", "LoginSuccessBroadcast receive");
            if ("com.account.open.action.broadcast.login_success".equals(intent.getAction())) {
                AcLogUtil.i("AcOpenWebActivity", "LoginSuccessBroadcast receive LOGIN_SUCCESS_BROADCAST_ACTION, finish login page");
                AcOpenWebActivity.this.finish();
            }
        }
    }

    @Override // com.platform.account.webview.activity.BaseWebViewActivity
    public void applyThemeOverlays() {
        jh2.i().b(this);
    }

    @Override // com.platform.account.webview.activity.BaseWebViewActivity
    /* renamed from: oa, reason: merged with bridge method [inline-methods] */
    public AcOpenWebViewFragment getWebViewFragment() {
        return new AcOpenWebViewFragment();
    }

    @Override // com.platform.account.webview.activity.BaseWebViewActivity, com.heytap.webview.extension.activity.AbstractWebExtActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        ResultReceiver resultReceiver = (ResultReceiver) getIntent().getParcelableExtra(AcResultHelper.KEY_SDK_RESULT_RECEIVER);
        if (((ResultReceiver) getIntent().getParcelableExtra(Constants.KEY_RESULT_RECEIVER)) == null && resultReceiver != null) {
            getIntent().putExtra(Constants.KEY_RESULT_RECEIVER, resultReceiver);
        }
        super.onCreate(bundle);
        IntentFilter intentFilter = new IntentFilter("com.account.open.action.broadcast.login_success");
        this.i = new b();
        AcLogUtil.i("AcOpenWebActivity", "register login success broadcast");
        pa(getIntent());
        if (Build.VERSION.SDK_INT < 33) {
            registerReceiver(this.i, intentFilter);
        } else {
            registerReceiver(this.i, intentFilter, 2);
        }
        pg.d(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        AcLogUtil.i("AcOpenWebActivity", "unregister login broadcast");
        unregisterReceiver(this.i);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        pa(intent);
    }

    public final void pa(Intent intent) {
        String stringExtra = intent.getStringExtra("TRACEID_CALLBACK_KEY");
        ResultReceiver resultReceiver = (ResultReceiver) getIntent().getParcelableExtra(AcResultHelper.KEY_SDK_RESULT_RECEIVER);
        if (TextUtils.isEmpty(stringExtra) || resultReceiver == null) {
            return;
        }
        resultReceiver.send(-1, intent.getExtras());
        getIntent().putExtra(Constants.KEY_RESULT_RECEIVER, resultReceiver);
    }

    @Override // com.platform.account.webview.activity.BaseWebViewActivity
    public void showPanelFragment(FragmentManager fragmentManager, Bundle bundle) {
    }
}
