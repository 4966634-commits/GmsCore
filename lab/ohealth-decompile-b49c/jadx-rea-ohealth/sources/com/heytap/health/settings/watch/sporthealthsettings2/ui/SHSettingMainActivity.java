package com.heytap.health.settings.watch.sporthealthsettings2.ui;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.COUILinearLayoutManager;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.heytap.health.base.view.dialog.AlertDismissDialog;
import com.heytap.health.base.view.dialog.BaseNearBottomSheetDialog;
import com.heytap.health.device.entity.DeviceParam;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$plurals;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.watch.sporthealthsettings.bean.DeviceSettings;
import com.heytap.health.settings.watch.sporthealthsettings2.autorecognizesport.AutoRecognizeSportActivity;
import com.heytap.health.settings.watch.sporthealthsettings2.sleepbreathingrate.SleepBreathingRateActivity;
import com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui.SleepAndRemindSettingActivity;
import com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui.SleepSettingForWatchActivity;
import com.heytap.health.settings.watch.sporthealthsettings2.snoringriskassessment.SnoringRiskAssessmentActivity;
import com.heytap.health.settings.watch.sporthealthsettings2.spo2monitor.SleepSpo2IntervalMonitorSettingActivity;
import com.heytap.health.settings.watch.sporthealthsettings2.spo2monitor.Spo2DailyMonitorSettingActivity;
import com.heytap.health.settings.watch.sporthealthsettings2.spo2monitor.Spo2SettingActivity;
import com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingMainActivity;
import com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingMainAdapter;
import com.heytap.health.ui.R$array;
import com.heytap.health.ui.R$layout;
import com.heytap.health.ui.widget.listselector.BaseSelectPicker;
import com.heytap.sporthealth.blib.weiget.COUISwitchEx;
import com.oplus.aiunit.vision.apk;
import com.oplus.aiunit.vision.bbo;
import com.oplus.aiunit.vision.blb;
import com.oplus.aiunit.vision.dh4;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.ed0;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.f46;
import com.oplus.aiunit.vision.fro;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.xhh;
import com.oplus.aiunit.vision.yhh;
import com.support.panel.R$style;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes11.dex */
public class SHSettingMainActivity extends SHSettingBaseActivity implements SHSettingMainAdapter.f {
    public COUIBottomSheetDialog A;
    public COUIBottomSheetDialog B;
    public SHSettingViewModel n;
    public RecyclerView o;
    public SHSettingMainAdapter p;
    public COUILinearLayoutManager q;
    public AlertDialog r;
    public boolean s;
    public ConnectivityManager t;
    public ConnectivityManager.NetworkCallback u;
    public boolean v;
    public DeviceParam w;
    public int x;
    public COUIBottomSheetDialog y;
    public COUIBottomSheetDialog z;
    public final String m = "SHS-SHSettingMainActivity";
    public final RecyclerView.ItemDecoration C = new a();

    public class a extends RecyclerView.ItemDecoration {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
            super.getItemOffsets(rect, view, recyclerView, state);
            if (recyclerView.getChildLayoutPosition(view) == SHSettingMainActivity.this.p.getJ() - 1) {
                rect.set(0, 0, 0, SHSettingMainActivity.this.x);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void onDraw(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
            super.onDraw(canvas, recyclerView, state);
        }
    }

    public class b extends ConnectivityManager.NetworkCallback {
        public b() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(@NonNull Network network) {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(@NonNull Network network) {
            if (SHSettingMainActivity.this.s) {
                iin.e(SHSettingMainActivity.this.getString(R$string.settings_device_network_disconnect));
            }
        }
    }

    private void Bb(int i) {
        if (ya()) {
            iin.e(getString(R$string.settings_device_network_disconnect));
            return;
        }
        bb();
        ed0.a(this.r);
        this.n.p(SportHealthSetting.STEP_GOAL_VALUE, i).observe(this, new yhh(this));
        if (va()) {
            dxg.f("1000601");
        } else if (wa()) {
            dxg.f("60106");
        }
    }

    public static /* synthetic */ void Pa(COUISwitch cOUISwitch, DialogInterface dialogInterface, int i) {
        COUISwitchEx.INSTANCE.a(cOUISwitch);
        dialogInterface.dismiss();
    }

    public final void Ab(int i) {
        if (ya()) {
            iin.e(getString(R$string.settings_device_network_disconnect));
            return;
        }
        ab();
        ed0.a(this.r);
        this.n.p(SportHealthSetting.EXERCISE_TIME_GOAL_VALUE, i).observe(this, new Observer() { // from class: com.oplus.aiunit.vision.vhh
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.gb((Integer) obj);
            }
        });
    }

    public final void Cb(boolean z) {
        HashMap map = new HashMap();
        SportHealthSetting sportHealthSetting = SportHealthSetting.DOUBLE_CLICK_SCREEN_VOICE_BROADCAST_ENABLE;
        map.put(sportHealthSetting, bbo.h(z));
        this.n.r(sportHealthSetting, map).observe(this, new Observer() { // from class: com.oplus.aiunit.vision.shh
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.hb((Integer) obj);
            }
        });
    }

    public void Db(int i) {
        this.s = true;
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.B;
        if (cOUIBottomSheetDialog == null || !cOUIBottomSheetDialog.isShowing()) {
            View viewInflate = LayoutInflater.from(this).inflate(R$layout.lib_core_list_select_dialog_view, (ViewGroup) null);
            final BaseSelectPicker baseSelectPicker = (BaseSelectPicker) viewInflate.findViewById(R$id.picker);
            baseSelectPicker.initBasicDataInfo(getResources().getIntArray(R$array.device_settings_sport_activity_goal_goal_for_selector), " " + getResources().getQuantityString(R$plurals.settings_watch_rate, 5));
            baseSelectPicker.setSelectedData(i);
            BaseNearBottomSheetDialog baseNearBottomSheetDialog = new BaseNearBottomSheetDialog(this, R$style.DefaultBottomSheetDialog);
            this.B = baseNearBottomSheetDialog;
            baseNearBottomSheetDialog.setContentView(viewInflate);
            this.B.setTitle(R$string.settings_watch_activity_goal);
            this.B.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.oplus.aiunit.vision.cih
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    this.i.ib(dialogInterface);
                }
            });
            this.B.setBottomButtonBar(false, getString(R$string.settings_cancel), new View.OnClickListener() { // from class: com.oplus.aiunit.vision.dih
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.i.jb(view);
                }
            }, null, null, getString(R$string.settings_save), new View.OnClickListener() { // from class: com.oplus.aiunit.vision.eih
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.i.kb(baseSelectPicker, view);
                }
            });
            this.B.setCanceledOnTouchOutside(true);
            this.B.getBehavior().setDraggable(false);
            this.B.show();
        }
    }

    public void Eb(int i) {
        this.s = true;
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.y;
        if (cOUIBottomSheetDialog == null || !cOUIBottomSheetDialog.isShowing()) {
            View viewInflate = LayoutInflater.from(this.mContext).inflate(R$layout.lib_core_list_select_dialog_view, (ViewGroup) null);
            final BaseSelectPicker baseSelectPicker = (BaseSelectPicker) viewInflate.findViewById(R$id.picker);
            boolean zK = fwk.K();
            baseSelectPicker.initBasicDataInfo(this.mContext.getResources().getIntArray(R$array.lib_core_sport_calorie_goal_for_selector), zK ? this.mContext.getResources().getQuantityString(R$plurals.settings_kilojoule, i) : this.mContext.getString(R$string.settings_kcal), zK);
            baseSelectPicker.setSelectedData(i);
            BaseNearBottomSheetDialog baseNearBottomSheetDialog = new BaseNearBottomSheetDialog(this, R$style.DefaultBottomSheetDialog);
            this.y = baseNearBottomSheetDialog;
            baseNearBottomSheetDialog.setContentView(viewInflate);
            this.y.setTitle(R$string.settings_watch_calorie_goal);
            this.y.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.oplus.aiunit.vision.fih
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    this.i.lb(dialogInterface);
                }
            });
            this.y.setBottomButtonBar(false, getString(R$string.settings_cancel), new View.OnClickListener() { // from class: com.oplus.aiunit.vision.nhh
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.i.mb(view);
                }
            }, null, null, getString(R$string.settings_save), new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ohh
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.i.nb(baseSelectPicker, view);
                }
            });
            this.y.setCanceledOnTouchOutside(true);
            this.y.getBehavior().setDraggable(false);
            this.y.show();
            Aa(i, baseSelectPicker, this.y);
        }
    }

    public void Fb(final COUISwitch cOUISwitch) {
        AlertDialog alertDialogCreate = new AlertDismissDialog.Builder(this.mContext).setTitle(R$string.settings_watch_auto_measure_heart_rate).setMessage(R$string.settings_dialog_disable_auto_measure_heart_rate).setPositiveButton(R$string.settings_dialog_close_ensure, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.thh
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.i.ob(dialogInterface, i);
            }
        }).setNegativeButton(com.heytap.health.base.R$string.lib_base_not_yet, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.uhh
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                SHSettingMainActivity.Pa(cOUISwitch, dialogInterface, i);
            }
        }).create();
        alertDialogCreate.setCancelable(false);
        alertDialogCreate.setCanceledOnTouchOutside(false);
        alertDialogCreate.show();
    }

    public void Gb(int i) throws Resources.NotFoundException {
        this.s = true;
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.A;
        if (cOUIBottomSheetDialog == null || !cOUIBottomSheetDialog.isShowing()) {
            View viewInflate = LayoutInflater.from(this).inflate(R$layout.lib_core_list_select_dialog_view, (ViewGroup) null);
            final BaseSelectPicker baseSelectPicker = (BaseSelectPicker) viewInflate.findViewById(R$id.picker);
            String str = " " + getResources().getQuantityString(R$plurals.settings_watch_minute, 5);
            baseSelectPicker.initBasicDataInfo(getResources().getIntArray(R$array.device_settings_sport_exercise_time_goal_for_selector), " " + str);
            baseSelectPicker.setSelectedData(i);
            BaseNearBottomSheetDialog baseNearBottomSheetDialog = new BaseNearBottomSheetDialog(this, R$style.DefaultBottomSheetDialog);
            this.A = baseNearBottomSheetDialog;
            baseNearBottomSheetDialog.setContentView(viewInflate);
            this.A.setTitle(R$string.settings_watch_exercise_time_goal);
            this.A.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.oplus.aiunit.vision.zhh
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    this.i.pb(dialogInterface);
                }
            });
            this.A.setBottomButtonBar(false, getString(R$string.settings_cancel), new View.OnClickListener() { // from class: com.oplus.aiunit.vision.aih
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.i.qb(view);
                }
            }, null, null, getString(R$string.settings_save), new View.OnClickListener() { // from class: com.oplus.aiunit.vision.bih
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.i.rb(baseSelectPicker, view);
                }
            });
            this.A.setCanceledOnTouchOutside(true);
            this.A.getBehavior().setDraggable(false);
            this.A.show();
        }
    }

    public void Hb(int i) {
        this.s = true;
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.z;
        if (cOUIBottomSheetDialog == null || !cOUIBottomSheetDialog.isShowing()) {
            View viewInflate = LayoutInflater.from(this.mContext).inflate(R$layout.lib_core_list_select_dialog_view, (ViewGroup) null);
            final BaseSelectPicker baseSelectPicker = (BaseSelectPicker) viewInflate.findViewById(R$id.picker);
            baseSelectPicker.initBasicDataInfo(this.mContext.getResources().getIntArray(R$array.lib_core_sport_steps_goal_for_selector), this.mContext.getString(R$string.settings_step));
            baseSelectPicker.setSelectedData(i);
            BaseNearBottomSheetDialog baseNearBottomSheetDialog = new BaseNearBottomSheetDialog(this, R$style.DefaultBottomSheetDialog);
            this.z = baseNearBottomSheetDialog;
            baseNearBottomSheetDialog.setContentView(viewInflate);
            this.z.setTitle(R$string.settings_watch_step_goal);
            this.z.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.oplus.aiunit.vision.phh
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    this.i.sb(dialogInterface);
                }
            });
            this.z.setBottomButtonBar(false, getString(R$string.settings_cancel), new View.OnClickListener() { // from class: com.oplus.aiunit.vision.qhh
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.i.tb(view);
                }
            }, null, null, getString(R$string.settings_save), new View.OnClickListener() { // from class: com.oplus.aiunit.vision.rhh
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.i.ub(baseSelectPicker, view);
                }
            });
            this.z.getBehavior().setDraggable(false);
            this.z.setCanceledOnTouchOutside(true);
            this.z.show();
            Aa(i, baseSelectPicker, this.z);
        }
    }

    public final void Ib(List<SHSettingMainAdapter.d> list, DeviceSettings deviceSettings) {
        COUILinearLayoutManager cOUILinearLayoutManager = new COUILinearLayoutManager(this.mContext, 1, false);
        this.q = cOUILinearLayoutManager;
        this.o.setLayoutManager(cOUILinearLayoutManager);
        this.o.addItemDecoration(this.C);
        DeviceParam deviceParam = this.w;
        SHSettingMainAdapter sHSettingMainAdapter = new SHSettingMainAdapter(list, deviceParam.deviceMac, deviceParam.deviceVersion, deviceParam.deviceModel);
        this.p = sHSettingMainAdapter;
        sHSettingMainAdapter.A(deviceSettings);
        this.p.setOnItemClickListener(this);
        this.o.setAdapter(this.p);
    }

    public final SportHealthSetting Jb(int i) {
        if (i == 4) {
            return SportHealthSetting.AUTO_MEASURE_HEART_RATE_ENABLE;
        }
        if (i == 8) {
            return SportHealthSetting.AUTO_PAUSE_SPORT_ENABLE;
        }
        if (i == 7) {
            return SportHealthSetting.AUTO_RECOGNIZE_SPORT_ENABLE;
        }
        if (i == 11) {
            return SportHealthSetting.STRESS_AUTO_MEASURE_ENABLE;
        }
        if (i == 12) {
            return SportHealthSetting.STRESS_HIGH_NOTIFY_ENABLE;
        }
        if (i == 15) {
            return SportHealthSetting.SLEEP_REM_ENABLE;
        }
        if (i == 16) {
            return SportHealthSetting.DAY_EXERCISE_NOTIFICATION_ENABLE;
        }
        if (i == 29) {
            return SportHealthSetting.OSA_ENABLE;
        }
        if (i == 30) {
            return SportHealthSetting.SLEEP_BREATHING_RATE_ENABLE;
        }
        if (i == 28) {
            return SportHealthSetting.RESUME_ACTIVITY_REMINDER_ENABLE;
        }
        if (i == 45) {
            return SportHealthSetting.END_SPORT_REMINDER_ENABLE;
        }
        if (i == 46) {
            return SportHealthSetting.CONTINUE_SPORT_REMINDER_ENABLE;
        }
        if (i == 32) {
            return SportHealthSetting.SPORTS_VOICE_BROADCAST_ENABLE;
        }
        if (i == 33) {
            return SportHealthSetting.BUTTON_TO_PAUSE_OR_RESUME_ENABLE;
        }
        if (i == 9) {
            return SportHealthSetting.OXIMETRY;
        }
        if (i == 37) {
            return SportHealthSetting.DOUBLE_CLICK_SCREEN_VOICE_BROADCAST_ENABLE;
        }
        if (i == 44) {
            return SportHealthSetting.ACHIEVEMENT_REMINDER_ENABLE;
        }
        if (i == 41) {
            return SportHealthSetting.MENSTRUAL_CYCLE_ENABLE;
        }
        return null;
    }

    public final void Ya() {
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.B;
        if (cOUIBottomSheetDialog != null) {
            cOUIBottomSheetDialog.dismiss();
            this.B = null;
        }
    }

    public final void Za() {
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.y;
        if (cOUIBottomSheetDialog != null) {
            cOUIBottomSheetDialog.dismiss();
            this.y = null;
        }
    }

    @Override // com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingMainAdapter.f
    public void a(int i) throws Resources.NotFoundException {
        if (i == 0) {
            Hb(this.n.v().getStepGoal().getSettingValue());
            return;
        }
        if (i == 1) {
            Eb(this.n.v().getCalorieGoal().getSettingValue());
            return;
        }
        if (i == 3) {
            cb(SedentarySettingActivity.class);
            if (va()) {
                dxg.f("1000603");
                return;
            }
            return;
        }
        if (i == 5) {
            if (!this.n.v().getAutoMeasureHeartRate().getAutoMeasureHeartRateEnable() || this.n.v().getAutoMeasureHeartRate().getHeartRateInterval() == 2) {
                return;
            }
            cb(QuietHeartRateSettingActivity.class);
            return;
        }
        if (i == 6) {
            if (ua().v().getSportsHeartRate().getHighHeartRateValue() == 0) {
                return;
            }
            cb(SportHeartRateSettingActivity.class);
            return;
        }
        if (i == 7) {
            if (apk.a(this.w.deviceMac).a2() || apk.a(this.w.deviceMac).O2()) {
                cb(AutoRecognizeSportActivity.class);
                return;
            }
            return;
        }
        if (i == 9) {
            if (((Boolean) ur5.d(this.w.deviceMac).a(new xhh())).booleanValue()) {
                cb(Spo2SettingActivity.class);
            } else {
                cb(SleepSpo2IntervalMonitorSettingActivity.class);
            }
            if (va()) {
                dxg.f("1000608");
                return;
            }
            return;
        }
        if (i == 10) {
            cb(HeartRateSettingActivity2.class);
            if (va()) {
                dxg.f("1000605");
                return;
            }
            return;
        }
        if (i == 15) {
            cb(SleepRapidEyeMonitorSettingActivity.class);
            return;
        }
        if (i == 16) {
            cb(DailyActivityNotificationSettingActivity.class);
            return;
        }
        if (i == 35) {
            Gb(this.n.v().getExerciseTimeGoal().getSettingValue());
            return;
        }
        if (i == 36) {
            Db(this.n.v().getActivityGoal().getSettingValue());
            return;
        }
        if (i == 42) {
            u1.c().a("/settings/me/UnitsActivity").navigation();
            return;
        }
        if (i == 43) {
            cb(PhysicalMentalHealthGoalSettingActivity.class);
            return;
        }
        if (i == 100) {
            db(SleepAndRemindSettingActivity.class);
            return;
        }
        if (i == 101) {
            if (lo4.managerApi.isCurrentConnected()) {
                db(SleepSettingForWatchActivity.class);
                return;
            } else {
                iin.e(getString(com.heytap.health.base.R$string.lib_base_device_disconnected_retry_later));
                return;
            }
        }
        switch (i) {
            case 19:
                int iC = f46.a(ta().deviceMac).C(true);
                if (iC == -1) {
                    dh4.a(this, "data_from_watch", ta().deviceMac, ta().deviceModel);
                    break;
                } else {
                    iin.d(getString(iC));
                    break;
                }
            case 20:
                int iC2 = f46.a(ta().deviceMac).C(true);
                if (iC2 == -1) {
                    dh4.a(this, "data_from_phone", ta().deviceMac, ta().deviceModel);
                    break;
                } else {
                    iin.d(getString(iC2));
                    break;
                }
            case 21:
                cb(FallDownSettingActivity.class);
                break;
            case 22:
                cb(AFibSettingActivity.class);
                break;
            default:
                switch (i) {
                    case 29:
                        cb(SnoringRiskAssessmentActivity.class);
                        break;
                    case 30:
                        if (apk.a(this.w.deviceMac).l3()) {
                            cb(SleepBreathingRateActivity.class);
                            break;
                        }
                        break;
                    case 31:
                        cb(Spo2DailyMonitorSettingActivity.class);
                        break;
                }
        }
    }

    public final void ab() {
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.A;
        if (cOUIBottomSheetDialog != null) {
            cOUIBottomSheetDialog.dismiss();
            this.A = null;
        }
    }

    public final void bb() {
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.z;
        if (cOUIBottomSheetDialog != null) {
            cOUIBottomSheetDialog.dismiss();
            this.z = null;
        }
    }

    public final void cb(Class<? extends Activity> cls) {
        Intent intent = new Intent(this.mContext, cls);
        intent.putExtra("setting_device_params", this.w);
        startActivity(intent);
    }

    public final void db(Class cls) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("setting_device_params", this.w);
        Intent intent = new Intent(this.mContext, (Class<?>) cls);
        intent.putExtra("sleep_setting_bundle_key", bundle);
        startActivity(intent);
    }

    public final void eb() {
        Ib(this.n.x(this.v), this.n.v());
    }

    public final /* synthetic */ void fb(Integer num) {
        wb(num.intValue());
    }

    public final /* synthetic */ void gb(Integer num) {
        wb(num.intValue());
    }

    @Override // com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingBaseActivity, com.heytap.health.base.base.ToolbarActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public final /* synthetic */ void hb(Integer num) {
        wb(num.intValue());
    }

    @Override // com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingMainAdapter.f
    public void i1(COUISwitch cOUISwitch, int i, boolean z) {
        SportHealthSetting sportHealthSettingJb = Jb(i);
        if (sportHealthSettingJb == null) {
            COUISwitchEx.INSTANCE.a(cOUISwitch);
            f2b.g("SHS-SHSettingMainActivity", "SportHealthSetting is null when onSwitchStartLoading");
            return;
        }
        if (sportHealthSettingJb == SportHealthSetting.AUTO_MEASURE_HEART_RATE_ENABLE && !z) {
            Fb(cOUISwitch);
            return;
        }
        HashMap map = new HashMap();
        map.put(sportHealthSettingJb, bbo.h(z));
        this.n.r(sportHealthSettingJb, map).observe(this, new yhh(this));
        if (sportHealthSettingJb == SportHealthSetting.SPORTS_VOICE_BROADCAST_ENABLE) {
            Cb(z);
        }
        if (va()) {
            dxg.h("1000610", z ? blb.a : blb.b);
        }
    }

    public final /* synthetic */ void ib(DialogInterface dialogInterface) {
        this.s = false;
    }

    public final /* synthetic */ void jb(View view) {
        Ya();
    }

    public final /* synthetic */ void kb(BaseSelectPicker baseSelectPicker, View view) {
        yb(baseSelectPicker.getSelectedData());
    }

    public final /* synthetic */ void lb(DialogInterface dialogInterface) {
        this.s = false;
    }

    public final /* synthetic */ void mb(View view) {
        Za();
    }

    public final /* synthetic */ void nb(BaseSelectPicker baseSelectPicker, View view) {
        zb(baseSelectPicker.getSelectedData());
    }

    public final /* synthetic */ void ob(DialogInterface dialogInterface, int i) {
        this.n.s(SportHealthSetting.AUTO_MEASURE_HEART_RATE_ENABLE, false).observe(this, new yhh(this));
        dialogInterface.dismiss();
    }

    @Override // com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingBaseActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        u1.c().e(this);
        this.w = ta();
        f2b.c("SHS-SHSettingMainActivity", "DeviceParam=" + this.w);
        this.v = getIntent().getBooleanExtra("stepAndCalorie", false);
        COUIRecyclerView cOUIRecyclerView = new COUIRecyclerView(this);
        this.o = cOUIRecyclerView;
        setContentView(cOUIRecyclerView);
        pa(getResources().getString(R$string.settings_sport_health_setting), true);
        this.x = oth.a(this, 20.0f);
        this.r = fro.a(this);
        this.n = ua();
        vb();
        eb();
        if (wa()) {
            dxg.f("630301");
        }
        this.n.y().observe(this, new Observer() { // from class: com.oplus.aiunit.vision.mhh
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.xa((SportHealthSetting) obj);
            }
        });
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.t.unregisterNetworkCallback(this.u);
        xb();
        super.onDestroy();
        this.n.G();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.p.z(100);
    }

    public final /* synthetic */ void pb(DialogInterface dialogInterface) {
        this.s = false;
    }

    public final /* synthetic */ void qb(View view) {
        ab();
    }

    public final /* synthetic */ void rb(BaseSelectPicker baseSelectPicker, View view) {
        Ab(baseSelectPicker.getSelectedData());
    }

    public final /* synthetic */ void sb(DialogInterface dialogInterface) {
        this.s = false;
    }

    public final /* synthetic */ void tb(View view) {
        bb();
    }

    public final /* synthetic */ void ub(BaseSelectPicker baseSelectPicker, View view) {
        Bb(baseSelectPicker.getSelectedData());
    }

    public final void vb() {
        this.t = (ConnectivityManager) getSystemService("connectivity");
        this.u = new b();
        this.t.registerNetworkCallback(new NetworkRequest.Builder().build(), this.u);
    }

    public final void wb(int i) {
        f2b.o("SHS-SHSettingMainActivity", "On change setting result=" + i);
        this.r.dismiss();
        if (i != 0) {
            Ba(i);
            this.p.notifyDataSetChanged();
        }
    }

    public final /* synthetic */ void xa(SportHealthSetting sportHealthSetting) {
        f2b.o("SHS-SHSettingMainActivity", "mAdapter notifyDataSetChanged");
        this.p.notifyDataSetChanged();
    }

    public final void xb() {
        View viewFindViewByPosition;
        COUISwitch cOUISwitch;
        if (getIntent().getBooleanExtra("stepAndCalorie", false) || (viewFindViewByPosition = this.q.findViewByPosition(4)) == null || (cOUISwitch = (COUISwitch) viewFindViewByPosition.findViewById(R$id.cswitch)) == null) {
            return;
        }
        COUISwitchEx.INSTANCE.a(cOUISwitch);
    }

    public final void yb(int i) {
        if (ya()) {
            iin.e(getString(R$string.settings_device_network_disconnect));
            return;
        }
        Ya();
        ed0.a(this.r);
        this.n.p(SportHealthSetting.ACTIVITY_GOAL_VALUE, i).observe(this, new Observer() { // from class: com.oplus.aiunit.vision.whh
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.fb((Integer) obj);
            }
        });
    }

    public final void zb(int i) {
        if (ya()) {
            iin.e(getString(R$string.settings_device_network_disconnect));
            return;
        }
        Za();
        ed0.a(this.r);
        this.n.p(SportHealthSetting.CALORIE_GOAL_VALUE, i).observe(this, new yhh(this));
        if (va()) {
            dxg.f("1000602");
        } else if (wa()) {
            dxg.f("60107");
        }
    }
}
