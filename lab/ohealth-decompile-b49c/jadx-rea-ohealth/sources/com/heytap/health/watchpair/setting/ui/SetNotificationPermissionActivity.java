package com.heytap.health.watchpair.setting.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import com.heytap.health.watch.notification.NotificationListenerUtil;
import com.heytap.health.watchpair.setting.BaseOobeCompatActivity;
import com.heytap.health.watchpair.setting.ui.SetNotificationPermissionActivity;
import com.oplus.aiunit.vision.gjd;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mb1;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
import com.oplus.aiunit.vision.xkd;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0003J\r\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0003J\r\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u0003J)\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u00128\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/heytap/health/watchpair/setting/ui/SetNotificationPermissionActivity;", "Lcom/heytap/health/watchpair/setting/BaseOobeCompatActivity;", "<init>", "()V", "", "ob", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "", "Ta", "(Landroid/os/Bundle;)V", "Lcom/oplus/aiunit/vision/mb1;", "Sa", "()Lcom/oplus/aiunit/vision/mb1;", "Wa", "ub", "rb", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "", "z", "Ljava/lang/String;", "TAG", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "I", "REQUEST_NOTIFICATION_CODE", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class SetNotificationPermissionActivity extends BaseOobeCompatActivity {

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "SetNotificationPermissionActivity";

    /* renamed from: A, reason: from kotlin metadata */
    public final int REQUEST_NOTIFICATION_CODE = 100;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Fragment sb() {
        return new NotificationUiFragment();
    }

    public static final boolean tb(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.M();
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    @NotNull
    public mb1 Sa() {
        return Ya(new Function0() { // from class: com.oplus.aiunit.vision.w5i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SetNotificationPermissionActivity.sb();
            }
        }, "notification_content");
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public void Ta(@Nullable Bundle savedInstanceState) {
        if (((Boolean) ur5.b(lo4.managerApi.h()).a(new Function1() { // from class: com.oplus.aiunit.vision.x5i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(SetNotificationPermissionActivity.tb((uv5) obj));
            }
        })).booleanValue()) {
            za(false);
        }
        Integer[] numArrC5 = gjd.c(this.l).C5();
        TextView textViewNa = Na();
        Integer num = numArrC5[0];
        Intrinsics.checkNotNull(num);
        textViewNa.setText(num.intValue());
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public void Wa() {
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity, com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public boolean ob() {
        return false;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == this.REQUEST_NOTIFICATION_CODE && NotificationListenerUtil.INSTANCE.g(this)) {
            gp4.d(this.TAG, "NotificationListener Enabled");
            rb();
        }
    }

    public final void rb() {
        xkd.J(this);
    }

    public final void ub() throws SecurityException {
        NotificationListenerUtil.Companion companion = NotificationListenerUtil.INSTANCE;
        if (companion.g(this)) {
            rb();
        } else {
            companion.m(this, Integer.valueOf(this.REQUEST_NOTIFICATION_CODE), null);
        }
    }
}
