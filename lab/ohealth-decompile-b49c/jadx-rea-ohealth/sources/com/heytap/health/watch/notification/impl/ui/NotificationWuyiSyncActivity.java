package com.heytap.health.watch.notification.impl.ui;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.watch.notification.R$string;
import com.heytap.health.watch.notification.impl.R$id;
import com.heytap.health.watch.notification.impl.R$layout;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Route(path = "/ntf/NotificationWuyiSyncActivity")
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0015¨\u0006\b"}, d2 = {"Lcom/heytap/health/watch/notification/impl/ui/NotificationWuyiSyncActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class NotificationWuyiSyncActivity extends BaseActivity {
    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @SuppressLint({"CommitTransaction"})
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.activity_notification_sync_wuyi);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        cOUIToolbar.setTitle(getResources().getString(R$string.notifications));
        initToolbar(this, cOUIToolbar, true);
        getSupportFragmentManager().beginTransaction().replace(R$id.fragment_wuyi_notification, new NotificationWuyiSyncFragment()).commitAllowingStateLoss();
    }
}
