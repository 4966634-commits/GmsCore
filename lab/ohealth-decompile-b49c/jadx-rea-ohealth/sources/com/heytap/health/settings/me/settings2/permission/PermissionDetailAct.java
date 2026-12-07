package com.heytap.health.settings.me.settings2.permission;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.R$string;
import com.heytap.health.watch.notification.NotificationListenerUtil;

/* loaded from: classes11.dex */
public class PermissionDetailAct extends BaseActivity {
    public COUIToolbar i;
    public String j = "0";
    public String k = "0";
    public String l = "0";

    private void initToolbar() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.i = cOUIToolbar;
        cOUIToolbar.setTitle(String.format(getString(R$string.settings_permission_title), this.k));
        initToolbar(this.i, true);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public void initView() {
        ((TextView) findViewById(R$id.settings_permission_detail)).setText(String.format(getString(R$string.settings_permission_desc), this.k, this.l));
    }

    public void oa() {
        try {
            Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
            intent.setFlags(268435456);
            intent.setData(Uri.parse("package:" + getPackageName()));
            startActivity(intent);
        } catch (Exception unused) {
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.settings_permission_detail);
        this.j = getIntent().getStringExtra("permission");
        this.k = getIntent().getStringExtra("permission_name");
        this.l = getIntent().getStringExtra("permission_desc");
        initView();
        initToolbar();
    }

    public void pa() {
        try {
            Intent intent = new Intent("android.settings.USAGE_ACCESS_SETTINGS");
            intent.setFlags(268435456);
            intent.setData(Uri.fromParts("package", getPackageName(), null));
            startActivity(intent);
        } catch (Exception unused) {
            qa();
        }
    }

    public void qa() {
        try {
            Intent intent = new Intent("android.settings.USAGE_ACCESS_SETTINGS");
            intent.setFlags(268435456);
            startActivity(intent);
        } catch (Exception unused) {
        }
    }

    public final void ra() {
        startActivity(new Intent("android.settings.ACCESSIBILITY_SETTINGS"));
    }

    public final void sa() {
        Intent data = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS").setData(Uri.fromParts("package", getPackageName(), null));
        data.addFlags(268435456);
        startActivity(data);
    }

    public void ta() throws SecurityException {
        NotificationListenerUtil.f(this, null, null);
    }

    public void toClose(View view) throws SecurityException {
        if ("android.permission.BIND_NOTIFICATION_LISTENER_SERVICE".equals(this.j)) {
            ta();
            return;
        }
        if ("android.permission.PACKAGE_USAGE_STATS".equals(this.j)) {
            pa();
            return;
        }
        if ("android.permission.BIND_ACCESSIBILITY_SERVICE".equals(this.j)) {
            ra();
        } else if ("android.permission.SYSTEM_ALERT_WINDOW".equals(this.j)) {
            oa();
        } else {
            sa();
        }
    }
}
