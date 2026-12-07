package com.heytap.health.settings.watch.sporthealthsettings2.ui;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.settings.R$color;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.R$plurals;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.watch.sporthealthsettings.bean.DeviceSettings;
import com.heytap.sporthealth.blib.weiget.COUISwitchEx;
import com.oplus.aiunit.vision.apk;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.jih;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.xhh;
import com.oplus.aiunit.vision.xq7;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class SHSettingMainAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public f i;
    public DeviceSettings j;
    public final String k;
    public final String l;
    public final String m;
    public final List<d> n;

    public class a extends RecyclerView.ViewHolder {
        public a(View view) {
            super(view);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ViewHolder
        public String toString() {
            return super.toString();
        }
    }

    public class b implements COUISwitch.d {
        public final /* synthetic */ COUISwitch a;
        public final /* synthetic */ int b;
        public final /* synthetic */ boolean c;

        public b(COUISwitch cOUISwitch, int i, boolean z) {
            this.a = cOUISwitch;
            this.b = i;
            this.c = z;
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void a() {
            if (SHSettingMainAdapter.this.i != null) {
                SHSettingMainAdapter.this.i.i1(this.a, this.b, this.c);
            }
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void b() {
        }
    }

    public static class c extends RecyclerView.ViewHolder {
        public TextView i;
        public TextView j;
        public ImageView k;

        public c(@NonNull View view) {
            super(view);
            this.i = (TextView) view.findViewById(R$id.tv_title);
            this.j = (TextView) view.findViewById(R$id.tv_content);
            this.k = (ImageView) view.findViewById(R$id.img_arrow);
        }
    }

    public static class d {
        public final int a;
        public String b;
        public SportHealthSetting c;

        public d(int i, String str, SportHealthSetting sportHealthSetting) {
            this.a = i;
            this.b = str;
            this.c = sportHealthSetting;
        }

        public static d a(int i) {
            return new d(i, null, null);
        }

        public static d b(int i, SportHealthSetting sportHealthSetting) {
            return new d(i, null, sportHealthSetting);
        }

        public static d c(String str) {
            return new d(13, str, null);
        }
    }

    public static class e extends RecyclerView.ViewHolder {
        public final TextView i;
        public final TextView j;

        public e(@NonNull View view) {
            super(view);
            this.j = (TextView) view.findViewById(R$id.tv_title);
            this.i = (TextView) view.findViewById(R$id.tv_des);
        }
    }

    public interface f {
        void a(int i);

        void i1(COUISwitch cOUISwitch, int i, boolean z);
    }

    public static class g extends RecyclerView.ViewHolder {
        public TextView i;
        public TextView j;
        public COUISwitch k;

        public g(@NonNull View view) {
            super(view);
            this.i = (TextView) view.findViewById(R$id.tv_title);
            this.j = (TextView) view.findViewById(R$id.tv_des);
            COUISwitch cOUISwitch = (COUISwitch) view.findViewById(R$id.cswitch);
            this.k = cOUISwitch;
            cOUISwitch.setLoadingStyle(true);
        }

        public void G() {
            this.k.setEnabled(false);
            this.k.setChecked(false);
            COUISwitchEx.INSTANCE.a(this.k);
        }

        public void H() {
            this.k.setClickable(true);
            this.k.setEnabled(true);
            COUISwitchEx.INSTANCE.a(this.k);
        }
    }

    public static class h extends RecyclerView.ViewHolder {
        public TextView i;

        public h(@NonNull View view) {
            super(view);
            this.i = (TextView) view.findViewById(R$id.title_category);
        }

        public void G(String str) {
            this.i.setText(str);
        }
    }

    public SHSettingMainAdapter(List<d> list, String str, String str2, String str3) {
        ArrayList arrayList = new ArrayList();
        this.n = arrayList;
        arrayList.addAll(list);
        this.k = str2;
        this.l = str;
        this.m = str3;
    }

    private boolean x() {
        return apk.a(this.l).I4();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y(int i, View view) {
        f fVar = this.i;
        if (fVar != null) {
            fVar.a(getItemViewType(i));
        }
    }

    public void A(DeviceSettings deviceSettings) {
        this.j = deviceSettings;
    }

    public void B(COUISwitch cOUISwitch, int i, boolean z) {
        cOUISwitch.setOnLoadingStateChangedListener(new b(cOUISwitch, i, z));
    }

    public final void C(c cVar) {
        cVar.i.setText(R$string.settings_afib_heart_rhythm_abnormal_warn);
        DeviceSettings deviceSettings = this.j;
        if (deviceSettings != null) {
            cVar.j.setText(deviceSettings.getAfib().getSwitchEnable() ? R$string.settings_state_on : com.heytap.health.device_settings.impl.R$string.settings_state_off);
            cVar.j.setVisibility(0);
        }
    }

    public final void D(g gVar, int i) {
        gVar.i.setText(R$string.settings_physical_mental_health_achievement_reminder);
        gVar.j.setVisibility(8);
        gVar.H();
        DeviceSettings deviceSettings = this.j;
        if (deviceSettings != null) {
            gVar.k.setChecked(deviceSettings.getAchievementReminderSettings().getSwitchEnable());
            B(gVar.k, i, !this.j.getAchievementReminderSettings().getSwitchEnable());
        }
    }

    public final void E(g gVar) {
        gVar.i.setText(R$string.settings_goal_complete_notify_heisenberg);
        if (((Boolean) ur5.d(this.l).a(new xq7())).booleanValue()) {
            gVar.j.setText(R$string.settings_goal_complete_notify_watch_desc);
        } else {
            gVar.j.setText(R$string.settings_goal_complete_notify_band_desc);
        }
        if (this.j != null) {
            gVar.H();
            gVar.k.setChecked(this.j.getActivityNotification().getActivityCompleteNotifyEnable());
            B(gVar.k, 24, !r3.isChecked());
        }
    }

    public final void F(c cVar) {
        cVar.i.setText(R$string.settings_daily_activity_notification);
        cVar.j.setText(R$string.settings_daily_activity_notification_desc);
        cVar.j.setTextColor(cVar.itemView.getContext().getColor(R$color.settings_80000000));
        cVar.j.setVisibility(0);
    }

    public final void G(g gVar) {
        if (apk.a(this.l).x3()) {
            gVar.i.setText(R$string.settings_activity_praise_heisenberg);
        } else {
            gVar.i.setText(R$string.settings_activity_praise);
        }
        if (((Boolean) ur5.d(this.l).a(new jih())).booleanValue()) {
            gVar.j.setText(R$string.settings_activity_praise_band_desc);
        } else {
            gVar.j.setText(R$string.settings_activity_praise_desc);
        }
        if (this.j != null) {
            gVar.H();
            gVar.k.setChecked(this.j.getActivityNotification().getActivityPraiseNotifyEnable());
            B(gVar.k, 25, !r3.isChecked());
        }
    }

    public final void H(g gVar, int i) {
        gVar.H();
        DeviceSettings deviceSettings = this.j;
        if (deviceSettings != null) {
            gVar.k.setChecked(deviceSettings.getSportsAutoRecognize().getAutoRecognizeSportEnable());
            gVar.k.setClickable(true);
            B(gVar.k, i, true ^ this.j.getSportsAutoRecognize().getAutoRecognizeSportEnable());
        } else {
            gVar.k.setClickable(false);
        }
        gVar.i.setText(R$string.settings_health_auto_recognize_sport);
        if (apk.a(this.l).x3()) {
            gVar.j.setText(R$string.settings_health_auto_recognize_sport_des_heisenberg);
        } else if (((Boolean) ur5.e(this.m).a(new Function1() { // from class: com.oplus.aiunit.vision.kih
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((DeviceModel) obj).j8());
            }
        })).booleanValue()) {
            gVar.j.setText(R$string.settings_health_auto_recognize_sport_des_watch_free);
        } else {
            gVar.j.setText(R$string.settings_health_auto_recognize_sport_des);
        }
    }

    public final void I(c cVar) {
        if (apk.a(this.l).O2()) {
            cVar.i.setText(R$string.settings_health_auto_recognize_sport_new);
        } else {
            cVar.i.setText(R$string.settings_health_auto_recognize_sport);
        }
        DeviceSettings deviceSettings = this.j;
        if (deviceSettings != null) {
            if (deviceSettings.getSportsAutoRecognize().getAutoRecognizeSportEnable()) {
                cVar.j.setText(R$string.settings_state_on);
            } else {
                cVar.j.setText(com.heytap.health.device_settings.impl.R$string.settings_state_off);
            }
            cVar.j.setVisibility(0);
        }
    }

    public final void J(c cVar) {
        cVar.i.setText(R$string.settings_bedtime_mode);
        cVar.j.setVisibility(8);
    }

    public final void K(g gVar) {
        if (apk.a(this.l).c()) {
            gVar.i.setText(R$string.settings_physical_mental_health_remind);
        } else {
            gVar.i.setText(R$string.settings_breath_relax_remind);
        }
        gVar.j.setVisibility(8);
        if (this.j != null) {
            Context context = gVar.itemView.getContext();
            if (this.j.getStressAutoMeasure().getSwitchEnable()) {
                gVar.i.setTextColor(context.getResources().getColor(R$color.settings_sport_button_enable_color));
                gVar.H();
                gVar.k.setChecked(this.j.getBreatheRelax().getSwitchEnable());
            } else {
                gVar.i.setTextColor(context.getResources().getColor(R$color.settings_sport_button_disable_color));
                gVar.G();
            }
            B(gVar.k, 12, !this.j.getBreatheRelax().getSwitchEnable());
        }
    }

    public final void L(e eVar) {
        eVar.j.setText(R$string.settings_custom_sports);
        eVar.i.setText(R$string.settings_custom_sports_desc);
        eVar.i.setVisibility(0);
    }

    public final void M(g gVar) {
        gVar.i.setText(R$string.settings_watch_day_exercise_notification);
        gVar.j.setText(R$string.settings_watch_day_exercise_notification_des);
        if (this.j != null) {
            gVar.H();
            gVar.k.setChecked(this.j.getActivityNotification().getActivityCompleteNotifyEnable());
            B(gVar.k, 16, !this.j.getActivityNotification().getActivityCompleteNotifyEnable());
        }
    }

    public final void N(g gVar, int i) {
        gVar.i.setText(R$string.settings_double_click_screen_voice_broadcast_title);
        gVar.j.setText(R$string.settings_double_click_screen_voice_broadcast_desc);
        gVar.H();
        if (this.j == null) {
            gVar.k.setClickable(false);
            return;
        }
        Context context = gVar.itemView.getContext();
        if (this.j.getSportsVoiceBroadcast().getSwitchEnable()) {
            gVar.i.setTextColor(context.getResources().getColor(R$color.settings_sport_button_enable_color));
            gVar.j.setTextColor(context.getResources().getColor(R$color.settings_color_8c000000));
            gVar.k.setClickable(true);
            gVar.k.setAlpha(1.0f);
            gVar.H();
        } else {
            TextView textView = gVar.i;
            Resources resources = context.getResources();
            int i2 = R$color.settings_sport_button_disable_color;
            textView.setTextColor(resources.getColor(i2));
            gVar.j.setTextColor(context.getResources().getColor(i2));
            gVar.G();
        }
        gVar.k.setChecked(this.j.getDoubleClickVoiceBroadcast().getSwitchEnable());
        B(gVar.k, i, !this.j.getDoubleClickVoiceBroadcast().getSwitchEnable());
    }

    public final void O(c cVar) {
        cVar.i.setText(R$string.settings_fall_down);
        DeviceSettings deviceSettings = this.j;
        if (deviceSettings != null) {
            cVar.j.setText(deviceSettings.getFallDown().getSwitchEnable() ? R$string.settings_state_on : com.heytap.health.device_settings.impl.R$string.settings_state_off);
            cVar.j.setVisibility(0);
        }
    }

    public final void P(g gVar) {
        gVar.i.setText(R$string.settings_health_daily_report);
        if (((Boolean) ur5.d(this.l).a(new jih())).booleanValue()) {
            gVar.j.setText(R$string.settings_health_daily_report_band_desc);
        } else {
            gVar.j.setText(R$string.settings_health_daily_report_desc);
        }
        if (this.j != null) {
            gVar.H();
            gVar.k.setChecked(this.j.getActivityNotification().getHealthDailyReportEnable());
            B(gVar.k, 26, !r3.isChecked());
        }
    }

    public final void Q(g gVar) {
        gVar.i.setText(R$string.settings_health_week_report);
        if (((Boolean) ur5.d(this.l).a(new jih())).booleanValue()) {
            gVar.j.setText(R$string.settings_health_week_report_band_desc);
        } else {
            gVar.j.setText(R$string.settings_health_week_report_desc);
        }
        if (this.j != null) {
            gVar.H();
            gVar.k.setChecked(this.j.getActivityNotification().getHealthWeekReportEnable());
            B(gVar.k, 27, !r3.isChecked());
        }
    }

    public final void R(c cVar) {
        cVar.i.setText(R$string.settings_watch_auto_measure_heart_rate);
        DeviceSettings deviceSettings = this.j;
        if (deviceSettings == null) {
            return;
        }
        if (!deviceSettings.getAutoMeasureHeartRate().getAutoMeasureHeartRateEnable()) {
            cVar.j.setText(com.heytap.health.device_settings.impl.R$string.settings_state_off);
        } else if (x()) {
            int heartRateInterval = this.j.getAutoMeasureHeartRate().getHeartRateInterval();
            if (heartRateInterval == 0 || heartRateInterval == 4) {
                cVar.j.setText(R$string.settings_real_time_monitor_title);
            } else if (heartRateInterval == 3) {
                cVar.j.setText(R$string.settings_monitor_ai);
            } else if (heartRateInterval == 1) {
                if (((Boolean) ur5.d(this.l).a(new Function1() { // from class: com.oplus.aiunit.vision.iih
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(((uv5) obj).R7());
                    }
                })).booleanValue()) {
                    cVar.j.setText(R$string.settings_interval_monitor_title);
                } else {
                    cVar.j.setText(R$string.settings_heart_rate_detech_per_two_minute);
                }
            } else if (heartRateInterval == 2) {
                cVar.j.setText(R$string.settings_heart_rate_detech_per_six_minute);
            }
        } else {
            cVar.j.setText(R$string.settings_state_on);
        }
        cVar.j.setVisibility(0);
    }

    public final void S(c cVar) {
        DeviceSettings deviceSettings = this.j;
        if (deviceSettings != null) {
            if (deviceSettings.getSportsHeartRate().getHighRateNotificationEnable()) {
                int highHeartRateValue = this.j.getSportsHeartRate().getHighHeartRateValue();
                if (highHeartRateValue > 0) {
                    cVar.j.setText(cVar.itemView.getContext().getString(R$string.settings_watch_high_rate_value, Integer.valueOf(highHeartRateValue)));
                } else {
                    cVar.j.setText("");
                }
            } else {
                cVar.j.setText(cVar.itemView.getContext().getString(com.heytap.health.device_settings.impl.R$string.settings_state_off));
            }
            cVar.j.setVisibility(0);
        }
        cVar.i.setText(R$string.settings_watch_high_rate_notification_01);
    }

    public final void T(g gVar, int i) {
        gVar.i.setText(R$string.settings_menstrual_cycle_title);
        gVar.j.setVisibility(8);
        gVar.H();
        DeviceSettings deviceSettings = this.j;
        if (deviceSettings == null) {
            gVar.k.setClickable(false);
            return;
        }
        gVar.k.setChecked(deviceSettings.getMenstrualCycleSettings().getSwitchEnable());
        gVar.k.setClickable(true);
        B(gVar.k, i, !this.j.getMenstrualCycleSettings().getSwitchEnable());
    }

    public final void U(c cVar) {
        if (this.j != null) {
            Context context = cVar.itemView.getContext();
            if (this.j.getQuietHeartRate().getQuietRateNotificationEnable()) {
                cVar.j.setText(context.getString(R$string.settings_state_on));
            } else {
                cVar.j.setText(context.getString(com.heytap.health.device_settings.impl.R$string.settings_state_off));
            }
            if (!this.j.getAutoMeasureHeartRate().getAutoMeasureHeartRateEnable() || this.j.getAutoMeasureHeartRate().getHeartRateInterval() == 2) {
                TextView textView = cVar.j;
                Resources resources = context.getResources();
                int i = R$color.settings_sport_button_disable_color;
                textView.setTextColor(resources.getColor(i));
                cVar.i.setTextColor(context.getResources().getColor(i));
                cVar.k.setEnabled(false);
            } else {
                cVar.j.setTextColor(context.getResources().getColor(R$color.settings_common_blue));
                cVar.i.setTextColor(context.getResources().getColor(R$color.settings_sport_button_enable_color));
                cVar.k.setEnabled(true);
            }
            cVar.j.setVisibility(0);
        }
        cVar.i.setText(R$string.settings_quite_heart_rate_warning);
    }

    public final void V(c cVar) {
        cVar.i.setText(R$string.settings_health_sleep_breathing_rate_monitor);
        DeviceSettings deviceSettings = this.j;
        if (deviceSettings != null) {
            if (deviceSettings.getBreatheRate().getSwitchEnable()) {
                cVar.j.setText(R$string.settings_state_on);
            } else {
                cVar.j.setText(com.heytap.health.device_settings.impl.R$string.settings_state_off);
            }
            cVar.j.setVisibility(0);
        }
    }

    public final void W(c cVar) {
        cVar.i.setText(R$string.settings_sleep_rapid_eye_movement_monitor);
        DeviceSettings deviceSettings = this.j;
        if (deviceSettings != null) {
            if (deviceSettings.getSleepRem().getSwitchEnable()) {
                cVar.j.setText(R$string.settings_state_on);
            } else {
                cVar.j.setText(com.heytap.health.device_settings.impl.R$string.settings_state_off);
            }
            cVar.j.setVisibility(0);
        }
    }

    public final void X(c cVar) {
        cVar.i.setText(R$string.device_settings_title_rest);
        cVar.j.setVisibility(8);
    }

    public final void Y(c cVar) {
        cVar.i.setText(R$string.settings_health_snoring_risk);
        if (this.j != null) {
            if (apk.a(this.l).U3()) {
                if (this.j.getOsa().getSwitchEnable()) {
                    cVar.j.setText(R$string.settings_state_on);
                } else {
                    cVar.j.setText(com.heytap.health.device_settings.impl.R$string.settings_state_off);
                }
            } else if (this.j.getSpo2().getOximetryEnable() && this.j.getSpo2().getOximetryType() == 0) {
                cVar.j.setText(R$string.settings_state_on);
            } else {
                cVar.j.setText(com.heytap.health.device_settings.impl.R$string.settings_state_off);
            }
            cVar.j.setVisibility(0);
        }
    }

    public final void Z(c cVar) {
        boolean zBooleanValue = ((Boolean) ur5.d(this.l).a(new xhh())).booleanValue();
        if (zBooleanValue) {
            cVar.i.setText(com.heytap.health.band.R$string.band_sleep_blood_oxygen_monitor_setting);
        } else {
            cVar.i.setText(R$string.band_sleep_spo2_interval_monitor);
        }
        DeviceSettings deviceSettings = this.j;
        if (deviceSettings != null) {
            if (zBooleanValue) {
                if (deviceSettings.getSpo2().getOximetryEnable()) {
                    cVar.j.setText(R$string.settings_state_on);
                } else {
                    cVar.j.setText(com.heytap.health.device_settings.impl.R$string.settings_state_off);
                }
            } else if (deviceSettings.getSpo2().getOximetryEnable() && this.j.getSpo2().getOximetryType() == 1) {
                cVar.j.setText(R$string.settings_state_on);
            } else {
                cVar.j.setText(com.heytap.health.device_settings.impl.R$string.settings_state_off);
            }
            cVar.j.setVisibility(0);
        }
    }

    public final void a0(e eVar) {
        eVar.j.setText(R$string.settings_units_title);
        eVar.i.setVisibility(8);
    }

    public final void b0(e eVar) {
        eVar.j.setText(R$string.settings_sports_data_item_set_new);
        eVar.i.setText(R$string.settings_sports_data_item_set_desc_new);
        eVar.i.setVisibility(0);
    }

    public final void c0(g gVar, int i) {
        gVar.i.setText(R$string.settings_health_sports_voice_broadcast);
        gVar.j.setText(R$string.settings_health_sports_voice_broadcast_des);
        gVar.H();
        DeviceSettings deviceSettings = this.j;
        if (deviceSettings == null) {
            gVar.k.setClickable(false);
            return;
        }
        gVar.k.setChecked(deviceSettings.getSportsVoiceBroadcast().getSwitchEnable());
        gVar.k.setClickable(true);
        B(gVar.k, i, !this.j.getSportsVoiceBroadcast().getSwitchEnable());
    }

    public final void d0(g gVar) {
        boolean zC = apk.a(this.l).c();
        if (zC) {
            gVar.i.setText(R$string.settings_physical_mental_health_auto_monitor);
        } else {
            gVar.i.setText(R$string.settings_stress_auto_measure);
        }
        if (zC) {
            gVar.j.setText(R$string.settings_physical_mental_health_auto_monitor_desc);
        } else {
            gVar.j.setText(R$string.settings_stress_auto_measure_desc_heisenberg);
        }
        if (this.j != null) {
            Context context = gVar.itemView.getContext();
            gVar.i.setTextColor(context.getResources().getColor(R$color.settings_sport_button_enable_color));
            gVar.j.setTextColor(context.getResources().getColor(R$color.settings_sport_content_enable_color));
            gVar.H();
            boolean switchEnable = this.j.getStressAutoMeasure().getSwitchEnable();
            gVar.k.setChecked(switchEnable);
            B(gVar.k, 11, !switchEnable);
        }
    }

    public final void e0(c cVar) {
        cVar.i.setText(R$string.settings_physical_mental_health_goal_settings);
        cVar.j.setVisibility(8);
    }

    public final void f0(c cVar) {
        cVar.i.setText(R$string.band_blood_oxygen_monitor);
        cVar.j.setVisibility(8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: getItemCount */
    public int getJ() {
        if (this.j == null) {
            return 0;
        }
        return this.n.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (i < this.n.size()) {
            return this.n.get(i).a;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, final int i) {
        Context context = viewHolder.itemView.getContext();
        int itemViewType = getItemViewType(i);
        if (itemViewType == 0) {
            c cVar = (c) viewHolder;
            DeviceSettings deviceSettings = this.j;
            if (deviceSettings != null) {
                cVar.j.setText(context.getString(R$string.settings_watch_step_goal_value, Integer.valueOf(deviceSettings.getStepGoal().getSettingValue())));
                cVar.j.setVisibility(0);
            }
            cVar.i.setText(R$string.settings_watch_step_goal);
        } else if (itemViewType == 1) {
            c cVar2 = (c) viewHolder;
            DeviceSettings deviceSettings2 = this.j;
            if (deviceSettings2 != null) {
                int iE = fwk.e(deviceSettings2.getCalorieGoal().getSettingValue());
                if (fwk.K()) {
                    cVar2.j.setText(context.getResources().getQuantityString(R$plurals.settings_watch_kilojoule_goal_value, iE, Integer.valueOf(iE)));
                } else {
                    cVar2.j.setText(context.getString(R$string.settings_watch_calorie_goal_value, Integer.valueOf(iE)));
                }
                cVar2.j.setVisibility(0);
            }
            cVar2.i.setText(fwk.K() ? R$string.settings_watch_calorie_goal_british : R$string.settings_watch_calorie_goal);
        } else if (itemViewType == 15) {
            W((c) viewHolder);
        } else if (itemViewType != 16) {
            if (itemViewType == 100) {
                X((c) viewHolder);
            } else if (itemViewType != 101) {
                switch (itemViewType) {
                    case 3:
                        c cVar3 = (c) viewHolder;
                        DeviceSettings deviceSettings3 = this.j;
                        if (deviceSettings3 != null) {
                            if (deviceSettings3.getSedentary().getSedentaryRemindEnable()) {
                                cVar3.j.setText(context.getString(R$string.settings_state_on));
                            } else {
                                cVar3.j.setText(context.getString(com.heytap.health.device_settings.impl.R$string.settings_state_off));
                            }
                            cVar3.j.setVisibility(0);
                        }
                        cVar3.i.setText(R$string.settings_watch_sedentary_remind);
                        break;
                    case 4:
                        g gVar = (g) viewHolder;
                        gVar.H();
                        DeviceSettings deviceSettings4 = this.j;
                        if (deviceSettings4 != null) {
                            boolean autoMeasureHeartRateEnable = deviceSettings4.getAutoMeasureHeartRate().getAutoMeasureHeartRateEnable();
                            gVar.k.setChecked(autoMeasureHeartRateEnable);
                            gVar.k.setClickable(true);
                            B(gVar.k, itemViewType, !autoMeasureHeartRateEnable);
                        } else {
                            gVar.k.setClickable(false);
                        }
                        gVar.k.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.oplus.aiunit.vision.gih
                            @Override // android.widget.CompoundButton.OnCheckedChangeListener
                            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                                dxg.h("630306", z ? "0" : "1");
                            }
                        });
                        gVar.i.setText(R$string.settings_watch_auto_measure_heart_rate);
                        gVar.j.setText(R$string.settings_watch_auto_measure_heart_rate_des);
                        break;
                    case 5:
                        U((c) viewHolder);
                        break;
                    case 6:
                        S((c) viewHolder);
                        break;
                    case 7:
                        if (!apk.a(this.l).a2() && !apk.a(this.l).O2()) {
                            H((g) viewHolder, itemViewType);
                            break;
                        } else {
                            I((c) viewHolder);
                            break;
                        }
                        break;
                    case 8:
                        g gVar2 = (g) viewHolder;
                        gVar2.H();
                        DeviceSettings deviceSettings5 = this.j;
                        if (deviceSettings5 != null) {
                            boolean switchEnable = deviceSettings5.getSportsAutoPause().getSwitchEnable();
                            gVar2.k.setChecked(switchEnable);
                            gVar2.k.setClickable(true);
                            B(gVar2.k, itemViewType, !switchEnable);
                        } else {
                            gVar2.k.setClickable(false);
                        }
                        gVar2.i.setText(R$string.settings_watch_auto_pause);
                        gVar2.j.setText(R$string.settings_watch_auto_pause_des_v2);
                        break;
                    case 9:
                        Z((c) viewHolder);
                        break;
                    case 10:
                        R((c) viewHolder);
                        break;
                    case 11:
                        d0((g) viewHolder);
                        break;
                    case 12:
                        K((g) viewHolder);
                        break;
                    case 13:
                        ((h) viewHolder).G(this.n.get(i).b);
                        break;
                    default:
                        switch (itemViewType) {
                            case 19:
                                b0((e) viewHolder);
                                break;
                            case 20:
                                L((e) viewHolder);
                                break;
                            case 21:
                                O((c) viewHolder);
                                break;
                            case 22:
                                C((c) viewHolder);
                                break;
                            default:
                                switch (itemViewType) {
                                    case 24:
                                        E((g) viewHolder);
                                        break;
                                    case 25:
                                        G((g) viewHolder);
                                        break;
                                    case 26:
                                        P((g) viewHolder);
                                        break;
                                    case 27:
                                        Q((g) viewHolder);
                                        break;
                                    default:
                                        switch (itemViewType) {
                                            case 29:
                                                Y((c) viewHolder);
                                                break;
                                            case 30:
                                                V((c) viewHolder);
                                                break;
                                            case 31:
                                                f0((c) viewHolder);
                                                break;
                                            case 32:
                                                c0((g) viewHolder, itemViewType);
                                                break;
                                            default:
                                                switch (itemViewType) {
                                                    case 35:
                                                        c cVar4 = (c) viewHolder;
                                                        if (this.j != null) {
                                                            cVar4.j.setText(context.getResources().getQuantityString(R$plurals.settings_watch_exercise_time_goal_value, this.j.getExerciseTimeGoal().getSettingValue(), Integer.valueOf(this.j.getExerciseTimeGoal().getSettingValue())));
                                                            cVar4.i.setVisibility(0);
                                                        }
                                                        cVar4.i.setText(R$string.settings_watch_exercise_time_goal);
                                                        break;
                                                    case 36:
                                                        c cVar5 = (c) viewHolder;
                                                        if (this.j != null) {
                                                            cVar5.j.setText(context.getResources().getQuantityString(R$plurals.settings_watch_activity_goal_value, this.j.getActivityGoal().getSettingValue(), Integer.valueOf(this.j.getActivityGoal().getSettingValue())));
                                                            cVar5.j.setVisibility(0);
                                                        }
                                                        cVar5.i.setText(R$string.settings_watch_activity_goal);
                                                        break;
                                                    case 37:
                                                        N((g) viewHolder, itemViewType);
                                                        break;
                                                    default:
                                                        switch (itemViewType) {
                                                            case 41:
                                                                T((g) viewHolder, itemViewType);
                                                                break;
                                                            case 42:
                                                                a0((e) viewHolder);
                                                                break;
                                                            case 43:
                                                                e0((c) viewHolder);
                                                                break;
                                                            case 44:
                                                                D((g) viewHolder, itemViewType);
                                                                break;
                                                            case 45:
                                                                g gVar3 = (g) viewHolder;
                                                                gVar3.H();
                                                                DeviceSettings deviceSettings6 = this.j;
                                                                if (deviceSettings6 != null) {
                                                                    boolean switchEnable2 = deviceSettings6.getEndSportRemindSettings().getSwitchEnable();
                                                                    gVar3.k.setChecked(switchEnable2);
                                                                    gVar3.k.setClickable(true);
                                                                    B(gVar3.k, itemViewType, !switchEnable2);
                                                                } else {
                                                                    gVar3.k.setClickable(false);
                                                                }
                                                                gVar3.i.setText(R$string.settings_health_auto_recognize_sport_finish);
                                                                gVar3.j.setText(R$string.settings_health_auto_recognize_sport_finish_desc);
                                                                break;
                                                            case 46:
                                                                g gVar4 = (g) viewHolder;
                                                                gVar4.H();
                                                                DeviceSettings deviceSettings7 = this.j;
                                                                if (deviceSettings7 != null) {
                                                                    boolean switchEnable3 = deviceSettings7.getContinueSportRemindSettings().getSwitchEnable();
                                                                    gVar4.k.setChecked(switchEnable3);
                                                                    gVar4.k.setClickable(true);
                                                                    B(gVar4.k, itemViewType, !switchEnable3);
                                                                } else {
                                                                    gVar4.k.setClickable(false);
                                                                }
                                                                gVar4.i.setText(R$string.settings_health_auto_recognize_sport_continue);
                                                                gVar4.j.setText(R$string.settings_health_auto_recognize_sport_continue_desc);
                                                                break;
                                                        }
                                                }
                                        }
                                }
                        }
                }
            } else {
                J((c) viewHolder);
            }
        } else if (apk.a(this.l).x3()) {
            F((c) viewHolder);
        } else {
            M((g) viewHolder);
        }
        if ((viewHolder instanceof c) || (viewHolder instanceof e)) {
            viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.hih
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.i.y(i, view);
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        if (i == 7) {
            return (apk.a(this.l).a2() || apk.a(this.l).O2()) ? new c(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.settings_item_sport_health_setting_item_common, viewGroup, false)) : new g(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.settings_watch_sport_health_settings_item_switch, viewGroup, false));
        }
        if (i == 16 && apk.a(this.l).x3()) {
            return new c(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.settings_item_sport_health_setting_item_common, viewGroup, false));
        }
        if (i != 0 && i != 1) {
            if (i == 2) {
                return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.settings_watch_more_settings_item_divider, viewGroup, false));
            }
            if (i != 3 && i != 5 && i != 6 && i != 9 && i != 10) {
                if (i == 13) {
                    return new h(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.settings_item_sport_health_setting_category_title, viewGroup, false));
                }
                if (i != 15 && i != 38 && i != 40) {
                    if (i != 42) {
                        if (i != 43 && i != 100 && i != 101) {
                            switch (i) {
                                case 19:
                                case 20:
                                    break;
                                case 21:
                                case 22:
                                case 23:
                                    break;
                                default:
                                    switch (i) {
                                        case 29:
                                        case 30:
                                        case 31:
                                            break;
                                        default:
                                            switch (i) {
                                                case 34:
                                                case 35:
                                                case 36:
                                                    break;
                                                default:
                                                    return new g(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.settings_watch_sport_health_settings_item_switch, viewGroup, false));
                                            }
                                    }
                            }
                        }
                    }
                    return new e(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.settings_watch_sport_health_settings_item_calorie, viewGroup, false));
                }
            }
        }
        return new c(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.settings_item_sport_health_setting_item_common, viewGroup, false));
    }

    public void setOnItemClickListener(f fVar) {
        this.i = fVar;
    }

    public void z(int i) {
        for (int i2 = 0; i2 < this.n.size(); i2++) {
            if (this.n.get(i2).a == i) {
                notifyItemChanged(i2);
                return;
            }
        }
    }
}
