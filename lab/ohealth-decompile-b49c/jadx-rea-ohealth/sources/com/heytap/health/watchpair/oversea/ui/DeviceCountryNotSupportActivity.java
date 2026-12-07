package com.heytap.health.watchpair.oversea.ui;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.oplus.RegionUtils;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.watchpair.R$anim;
import com.heytap.health.watchpair.R$drawable;
import com.heytap.health.watchpair.R$string;
import com.heytap.health.watchpair.oversea.ui.DeviceCountryNotSupportActivity;
import com.heytap.health.watchpair.view.PairFailView;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.nl0;
import com.oplus.aiunit.vision.tg0;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.uy6;
import com.oplus.aiunit.vision.xs9;
import com.platform.account.webview.constant.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import oi.b;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0004J\u0019\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0004¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/watchpair/oversea/ui/DeviceCountryNotSupportActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "Lcom/oplus/aiunit/vision/xs9;", "<init>", "()V", "", Constants.JS_ACTION_ON_RESUME, "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "finish", "onDestroy", "Q6", "onLogout", "M5", "", NotificationCompat.CATEGORY_MESSAGE, "G1", "(Ljava/lang/String;)V", "n5", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeviceCountryNotSupportActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceCountryNotSupportActivity.kt\ncom/heytap/health/watchpair/oversea/ui/DeviceCountryNotSupportActivity\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,132:1\n29#2:133\n*S KotlinDebug\n*F\n+ 1 DeviceCountryNotSupportActivity.kt\ncom/heytap/health/watchpair/oversea/ui/DeviceCountryNotSupportActivity\n*L\n81#1:133\n*E\n"})
/* loaded from: classes2.dex */
public final class DeviceCountryNotSupportActivity extends BaseActivity implements xs9 {
    public static final void ra(DeviceCountryNotSupportActivity deviceCountryNotSupportActivity) {
        if (deviceCountryNotSupportActivity.isFinishing() || deviceCountryNotSupportActivity.isDestroyed() || nl0.b(deviceCountryNotSupportActivity) == RegionUtils.AccountRegion.US) {
            return;
        }
        deviceCountryNotSupportActivity.finish();
    }

    public static final void sa(DeviceCountryNotSupportActivity deviceCountryNotSupportActivity, View view) {
        if (!bm.a().isLogin()) {
            u1.c().a("/settings/me/HeightWeightActivity").navigation();
            return;
        }
        String strA = b.k;
        if (ml0.t()) {
            strA = uy6.a(jf8.a(), tg0.t);
        }
        Intrinsics.checkNotNull(strA);
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(strA));
        intent.addFlags(268435456);
        intent.addCategory("android.intent.category.BROWSABLE");
        deviceCountryNotSupportActivity.startActivity(intent);
    }

    public static final void ta(DeviceCountryNotSupportActivity deviceCountryNotSupportActivity) {
        if (deviceCountryNotSupportActivity.isFinishing() || deviceCountryNotSupportActivity.isDestroyed()) {
            return;
        }
        bm.a().o(deviceCountryNotSupportActivity);
    }

    @Override // com.oplus.aiunit.vision.xs9
    public void G1(@Nullable String msg) {
    }

    @Override // com.oplus.aiunit.vision.xs9
    public void M5() {
    }

    @Override // com.oplus.aiunit.vision.xs9
    public void Q6() {
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R$anim.oobe_quit_fade_in_fast, R$anim.oobe_quit_fade_out_fast);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.xs9
    public void n5() {
        super.n5();
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.js5
            @Override // java.lang.Runnable
            public final void run() {
                DeviceCountryNotSupportActivity.ra(this.i);
            }
        }, 200L);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        String string;
        String string2;
        super.onCreate(savedInstanceState);
        overridePendingTransition(R$anim.oobe_enter_fade_in_fast, R$anim.oobe_enter_fade_out_fast);
        PairFailView pairFailView = new PairFailView(this, null, 0, 6, null);
        setContentView(pairFailView);
        COUIToolbar toolbar = pairFailView.getToolbar();
        this.mToolbar = toolbar;
        toolbar.setTitle("");
        initToolbar(this.mToolbar, true);
        if (bm.a().isLogin()) {
            string = getString(R$string.pair_not_support_pair_login_tips, bm.a().v());
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            string2 = getString(R$string.pair_not_support_pair_login_tips_btn);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        } else {
            string = getString(R$string.pair_not_support_pair_tips);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            string2 = getString(R$string.pair_not_support_pair_tips_btn);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        }
        pairFailView.setTopImg(R$drawable.oobe_fail_error);
        String string3 = getString(R$string.pair_not_support_pair);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        pairFailView.p(string3, string);
        pairFailView.o(string2, "");
        pairFailView.setFirstOnclicklistener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.is5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeviceCountryNotSupportActivity.sa(this.i, view);
            }
        });
        bm.a().w(this);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        bm.a().t(this);
    }

    @Override // com.oplus.aiunit.vision.xs9
    public void onLogout() {
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (nl0.b(this) != RegionUtils.AccountRegion.US) {
            finish();
        } else {
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.hs5
                @Override // java.lang.Runnable
                public final void run() {
                    DeviceCountryNotSupportActivity.ta(this.i);
                }
            }, 500L);
        }
    }
}
