package com.heytap.wearable.watch.clock.alarmnotify;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.preference.Preference;
import androidx.preference.PreferenceFragmentCompat;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.coui.appcompat.preference.COUIJumpPreference;
import com.coui.appcompat.preference.COUIPreferenceCategory;
import com.coui.appcompat.preference.COUISwitchLoadingPreference;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$id;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.wearable.watch.R$layout;
import com.heytap.wearable.watch.R$string;
import com.heytap.wearable.watch.R$xml;
import com.oplus.aiunit.vision.b00;
import com.oplus.aiunit.vision.c00;
import com.oplus.aiunit.vision.da3;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nf8;
import com.oplus.aiunit.vision.o75;

@Route(path = "/ic/AlarmNotify")
/* loaded from: classes7.dex */
public class AlarmNotifyActivity extends BaseActivity implements b00 {

    public static class AlarmSettingFragment extends PreferenceFragmentCompat {
        public COUISwitchLoadingPreference i;
        public COUIPreferenceCategory j;
        public COUIJumpPreference k;
        public c00 l;

        public class a implements COUISwitch.d {
            public a() {
            }

            @Override // com.coui.appcompat.couiswitch.COUISwitch.d
            public void a() {
                o75.a("AlarmNotifyActivity", "onStartLoading check " + AlarmSettingFragment.this.i.isChecked());
                AlarmSettingFragment.this.l.u(AlarmSettingFragment.this.i.isChecked() ^ true);
                AlarmSettingFragment.this.i.j();
            }

            @Override // com.coui.appcompat.couiswitch.COUISwitch.d
            public void b() {
            }
        }

        public final /* synthetic */ boolean j0(Preference preference) {
            try {
                startActivity(new Intent("com.oplus.apprecover.APPRECOVER_DISPLAY_LIST"));
                return true;
            } catch (Exception e) {
                o75.b("AlarmNotifyActivity", "jump to recover list error " + e.getMessage());
                return true;
            }
        }

        @Override // androidx.preference.PreferenceFragmentCompat
        public void onCreatePreferences(Bundle bundle, String str) {
            addPreferencesFromResource(R$xml.settings_preference_alarm);
            this.i = (COUISwitchLoadingPreference) findPreference("switch_loading_preference");
            this.j = (COUIPreferenceCategory) findPreference("category_preference");
            this.k = (COUIJumpPreference) findPreference("jump_preference");
            AlarmNotifyActivity alarmNotifyActivity = (AlarmNotifyActivity) getActivity();
            if (this.i == null || this.k == null || alarmNotifyActivity == null) {
                return;
            }
            this.l = new c00(alarmNotifyActivity, alarmNotifyActivity.getIntent());
            if (da3.a(lo4.managerApi.getCurrActiveMac()).v()) {
                this.i.setSummary(R$string.settings_alarm_notify_item_content);
            }
            this.i.setOnLoadingStateChangedListener(new a());
            this.k.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: com.oplus.aiunit.vision.a00
                @Override // androidx.preference.Preference.OnPreferenceClickListener
                public final boolean onPreferenceClick(Preference preference) {
                    return this.a.j0(preference);
                }
            });
        }

        @Override // androidx.fragment.app.Fragment
        public void onResume() {
            super.onResume();
            if (this.i == null || this.k == null || this.l == null) {
                return;
            }
            boolean zB = nf8.b(getContext());
            this.i.setChecked(zB && this.l.b());
            this.i.setEnabled(zB);
            this.j.setVisible(!zB);
            this.k.setVisible(!zB);
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.settings_activity_alarm_notify);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getResources().getString(R$string.settings_alarm_notify));
        initToolbar(this.mToolbar, true);
        getSupportFragmentManager().beginTransaction().replace(com.heytap.wearable.watch.R$id.fragment_holder, new AlarmSettingFragment()).commitAllowingStateLoss();
    }
}
