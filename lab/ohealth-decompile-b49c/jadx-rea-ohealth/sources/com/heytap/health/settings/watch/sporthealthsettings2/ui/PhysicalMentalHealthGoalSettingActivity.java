package com.heytap.health.settings.watch.sporthealthsettings2.ui;

import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.watch.sporthealthsettings2.ui.wellbeing.WellbeingGoalSettingFragment;
import com.heytap.health.settings.watch.sporthealthsettings2.ui.wellbeing.WellbeingGoalSettingViewModel;
import com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment;
import com.heytap.sporthealth.blib.basic.ui.BasicStateActivity;
import com.oplus.aiunit.vision.apk;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Route(path = "/settings/sporthealth/PhysicalMentalHealthGoalSettingActivity")
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\u0004¨\u0006\r"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/PhysicalMentalHealthGoalSettingActivity;", "Lcom/heytap/sporthealth/blib/basic/ui/BasicStateActivity;", "Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/wellbeing/WellbeingGoalSettingViewModel;", "<init>", "()V", "", "Ba", "()I", "Lcom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment;", "Da", "()Lcom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment;", "", "finish", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class PhysicalMentalHealthGoalSettingActivity extends BasicStateActivity<WellbeingGoalSettingViewModel> {
    public static final int l = BasicStateActivity.k;

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicStateActivity
    public int Ba() {
        return R$string.settings_physical_mental_health_goal_settings;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicStateActivity
    @NotNull
    /* renamed from: Da, reason: merged with bridge method [inline-methods] */
    public BasicPreferenceFragment<WellbeingGoalSettingViewModel> Aa() {
        return apk.a(ua().getCom.heytap.accessory.pair.seeker.IDeviceEvent.FLAG_MAC java.lang.String()).b0() ? new WellbeingGoalSettingFragment() : new GoalSettingFragment();
    }

    @Override // android.app.Activity
    public void finish() {
        setResult(ua().getChangedCount());
        super.finish();
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicStateActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }
}
