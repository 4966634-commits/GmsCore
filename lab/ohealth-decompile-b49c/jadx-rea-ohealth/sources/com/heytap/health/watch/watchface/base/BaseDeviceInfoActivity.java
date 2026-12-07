package com.heytap.health.watch.watchface.base;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.vision.e61;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.ip9;

/* loaded from: classes2.dex */
public abstract class BaseDeviceInfoActivity<V, P extends e61<V>> extends BaseWatchFaceActivity<V, P> implements ip9 {
    public final String l = getClass().getSimpleName();

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void startActivityForResult(Intent intent, int i, @Nullable Bundle bundle) {
        hnp.a(this.l, "startActivityForResult intent " + intent);
        Proto.DeviceInfo deviceInfoS = ((e61) this.k).s();
        if (deviceInfoS != null) {
            intent.putExtra("bundle_device_info", deviceInfoS.toByteArray());
        }
        super.startActivityForResult(intent, i, bundle);
    }
}
