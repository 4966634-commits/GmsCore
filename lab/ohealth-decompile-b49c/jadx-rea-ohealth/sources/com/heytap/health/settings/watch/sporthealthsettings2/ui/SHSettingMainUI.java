package com.heytap.health.settings.watch.sporthealthsettings2.ui;

import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.device.entity.DeviceParam;
import com.heytap.health.settings.R$string;
import com.heytap.sporthealth.blib.basic.ui.BasicStateActivity;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/settings/sporthealth/SHSettingMainActivity")
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0004R\"\u0010\u0016\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007\"\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingMainUI;", "Lcom/heytap/sporthealth/blib/basic/ui/BasicStateActivity;", "Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingMainVm;", "<init>", "()V", "", "Ba", "()I", "Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingMainFragment;", "Fa", "()Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingMainFragment;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Da", CmcdData.STREAM_TYPE_LIVE, "I", "Ea", "setPage_type", "(I)V", "page_type", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SHSettingMainUI extends BasicStateActivity<SHSettingMainVm> {
    public static final int n = 8;

    /* renamed from: l, reason: from kotlin metadata */
    public int page_type;

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicStateActivity
    public int Ba() {
        switch (this.page_type) {
            case 0:
                return R$string.settings_sport_health_setting;
            case 1:
                return R$string.settings_activity;
            case 2:
                return R$string.settings_security_guard;
            case 3:
                return R$string.settings_heart_rate;
            case 4:
                return ua().h0().c() ? R$string.settings_physical_mental_health_auto_monitor : R$string.settings_stress;
            case 5:
                return R$string.settings_spo2;
            case 6:
                return R$string.settings_menstrual_cycle;
            case 7:
                return R$string.settings_sleep;
            case 8:
                return R$string.settings_sports;
            default:
                return R$string.settings_sport_health_setting;
        }
    }

    public final void Da() {
        String stringExtra = getIntent().getStringExtra("settingsDeviceMac");
        if (stringExtra == null || stringExtra.length() == 0) {
            DeviceParam deviceParam = (DeviceParam) getIntent().getParcelableExtra("setting_device_params");
            if ((deviceParam != null ? deviceParam.deviceMac : null) != null) {
                getIntent().putExtra("settingsDeviceMac", deviceParam.deviceMac);
            }
        }
    }

    /* renamed from: Ea, reason: from getter */
    public final int getPage_type() {
        return this.page_type;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicStateActivity
    @NotNull
    /* renamed from: Fa, reason: merged with bridge method [inline-methods] */
    public SHSettingMainFragment Aa() {
        return new SHSettingMainFragment();
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicStateActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicStateActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        this.page_type = getIntent().getIntExtra("SHSettingMainUI_page_type", 0);
        Da();
        super.onCreate(savedInstanceState);
    }
}
