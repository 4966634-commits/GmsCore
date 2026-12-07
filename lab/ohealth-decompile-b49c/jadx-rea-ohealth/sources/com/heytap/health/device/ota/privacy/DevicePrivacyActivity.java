package com.heytap.health.device.ota.privacy;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.core.webservice.BaseBrowserActivity;
import com.heytap.health.core.webservice.Browser;
import com.heytap.health.core.webservice.BrowserView;
import com.heytap.health.core.webservice.presentation.NormalPresentation;
import com.heytap.health.device.ota.R$string;
import com.heytap.health.device.ota.privacy.DevicePrivacyActivity;
import com.oplus.aiunit.vision.oea;
import com.platform.account.webview.constant.Constants;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0014\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0010R\u001b\u0010\u0017\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\u0010R\u001b\u0010\u001a\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0019\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/heytap/health/device/ota/privacy/DevicePrivacyActivity;", "Lcom/heytap/health/core/webservice/BaseBrowserActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/heytap/health/core/webservice/BrowserView;", "browserView", "Lcom/heytap/health/core/webservice/Browser;", "onCreateBrowser", "(Lcom/heytap/health/core/webservice/BrowserView;)Lcom/heytap/health/core/webservice/Browser;", "", Constants.KEY_WEB_URL, "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/Lazy;", "sa", "mDeviceMac", "j", "ta", "mOtaVersion", "k", "ua", "mTitle", CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "deviceota_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class DevicePrivacyActivity extends BaseBrowserActivity {

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy mDeviceMac = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.e26
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return DevicePrivacyActivity.va(this.i);
        }
    });

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy mOtaVersion = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.f26
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return DevicePrivacyActivity.wa(this.i);
        }
    });

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy mTitle = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.g26
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return DevicePrivacyActivity.xa(this.i);
        }
    });

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/health/device/ota/privacy/DevicePrivacyActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "deviceMac", "otaVersion", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "deviceota_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.device.ota.privacy.DevicePrivacyActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(@NotNull Context context, @NotNull String deviceMac, @NotNull String otaVersion) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(deviceMac, "deviceMac");
            Intrinsics.checkNotNullParameter(otaVersion, "otaVersion");
            Intent intent = new Intent(context, (Class<?>) DevicePrivacyActivity.class);
            intent.putExtra("settingsDeviceMac", deviceMac);
            intent.putExtra("settingsDeviceOtaVersion", otaVersion);
            context.startActivity(intent);
        }

        public Companion() {
        }
    }

    public static final String va(DevicePrivacyActivity devicePrivacyActivity) {
        String strH = oea.h(devicePrivacyActivity.getIntent(), "settingsDeviceMac");
        return strH == null ? "" : strH;
    }

    public static final String wa(DevicePrivacyActivity devicePrivacyActivity) {
        String strH = oea.h(devicePrivacyActivity.getIntent(), "settingsDeviceOtaVersion");
        return strH == null ? "" : strH;
    }

    public static final String xa(DevicePrivacyActivity devicePrivacyActivity) throws Resources.NotFoundException {
        String string = devicePrivacyActivity.getResources().getString(R$string.device_ota_privacy_statement);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @JvmStatic
    public static final void ya(@NotNull Context context, @NotNull String str, @NotNull String str2) {
        INSTANCE.a(context, str, str2);
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getBrowser().loadDataWithBaseURL(null, DevicePrivacyManager.a.e(sa(), ta()), "text/html", "utf-8", null);
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity
    @NotNull
    public Browser onCreateBrowser(@Nullable BrowserView browserView) {
        Browser browserBuild = Browser.with(this).setView(browserView).title(ua()).presentation(new NormalPresentation(this, ua())).adoptScreen(false).supportZoom(true).build();
        Intrinsics.checkNotNullExpressionValue(browserBuild, "build(...)");
        return browserBuild;
    }

    public final String sa() {
        return (String) this.mDeviceMac.getValue();
    }

    public final String ta() {
        return (String) this.mOtaVersion.getValue();
    }

    public final String ua() {
        return (String) this.mTitle.getValue();
    }

    @Override // com.heytap.health.core.webservice.BaseBrowserActivity
    @Nullable
    public String url() {
        return null;
    }
}
