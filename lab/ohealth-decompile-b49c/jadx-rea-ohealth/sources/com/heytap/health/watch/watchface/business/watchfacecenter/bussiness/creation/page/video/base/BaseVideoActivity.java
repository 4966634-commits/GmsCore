package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.base;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.oea;
import com.oplus.aiunit.vision.xim;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0011\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0003R$\u0010\u001b\u001a\u0004\u0018\u00010\u00148\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/base/BaseVideoActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "pa", "()Z", "Landroid/content/Intent;", "intent", "", "requestCode", "options", "startActivityForResult", "(Landroid/content/Intent;ILandroid/os/Bundle;)V", "finish", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "oa", "()Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "setMDeviceInfo", "(Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)V", "mDeviceInfo", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public class BaseVideoActivity extends BaseActivity {

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public Proto.DeviceInfo mDeviceInfo;

    @Override // android.app.Activity
    public void finish() {
        if (pa() && !xim.z()) {
            getDelegate().setLocalNightMode(-100);
        }
        super.finish();
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Nullable
    /* renamed from: oa, reason: from getter */
    public final Proto.DeviceInfo getMDeviceInfo() {
        return this.mDeviceInfo;
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        if (pa() && !xim.z()) {
            getDelegate().setLocalNightMode(2);
        }
        super.onCreate(savedInstanceState);
        try {
            this.mDeviceInfo = Proto.DeviceInfo.parseFrom(oea.d(getIntent(), "bundle_device_info"));
        } catch (Exception e) {
            String simpleName = getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            hnp.g(simpleName, "[onCreate]  InvalidProtocolBufferException " + e.getMessage());
        }
        if (this.mDeviceInfo == null) {
            finish();
        }
    }

    public boolean pa() {
        return true;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void startActivityForResult(@NotNull Intent intent, int requestCode, @Nullable Bundle options) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        hnp.a(simpleName, "startActivityForResult intent " + intent);
        Proto.DeviceInfo deviceInfo = this.mDeviceInfo;
        if (deviceInfo != null) {
            Intrinsics.checkNotNull(deviceInfo);
            intent.putExtra("bundle_device_info", deviceInfo.toByteArray());
        }
        super.startActivityForResult(intent, requestCode, options);
    }
}
