package com.heytap.health.settings.watch.sporthealthsettings2;

import com.google.gson.reflect.TypeToken;
import com.heytap.databaseengine.model.SleepModelSettings;
import com.heytap.device.sleep.SleepModeRepository;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.heytap.wsport.data.SleepSettingBean;
import com.oplus.aiunit.vision.bbo;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.pcj;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public class SleepSettingEntity {
    public final SleepSettingBean a = new SleepSettingBean();
    public final ConcurrentHashMap<SportHealthSetting, String> b = new ConcurrentHashMap<>();

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SportHealthSetting.values().length];
            a = iArr;
            try {
                iArr[SportHealthSetting.BED_TIME_SWITCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[SportHealthSetting.BED_TIME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[SportHealthSetting.STAY_UP_BED_TIME_SWITCH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[SportHealthSetting.STAY_UP_BED_TIME.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[SportHealthSetting.SLEEP_MODEL_SETTINGS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[SportHealthSetting.CLOSE_MUSIC.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[SportHealthSetting.USER_REST_NEW.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[SportHealthSetting.HAS_SHOWED_SLEEP_SETTING_GUIDE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[SportHealthSetting.SLEEP_GOAL.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public SleepSettingBean a() {
        return this.a;
    }

    public String b(SportHealthSetting sportHealthSetting) {
        return this.b.get(sportHealthSetting);
    }

    public void c(SportHealthSetting sportHealthSetting, String str) {
        this.b.put(sportHealthSetting, str);
        d(sportHealthSetting, str);
    }

    public final void d(SportHealthSetting sportHealthSetting, String str) {
        f2b.o("Sleep-Setting", "Update Sleep SettingBean type =" + sportHealthSetting.name() + ",data =" + str);
        switch (a.a[sportHealthSetting.ordinal()]) {
            case 1:
                this.a.a().setRemindSwitch(bbo.v(str));
                break;
            case 2:
                this.a.a().setRemindTime(bbo.v(str));
                break;
            case 3:
                this.a.e().setRemindSwitch(bbo.v(str));
                break;
            case 4:
                this.a.e().setRemindTime(bbo.v(str));
                break;
            case 5:
                SleepModelSettings sleepModelSettings = (SleepModelSettings) nk8.b(str, new TypeToken<SleepModelSettings>() { // from class: com.heytap.health.settings.watch.sporthealthsettings2.SleepSettingEntity.1
                }.getType());
                if (sleepModelSettings != null) {
                    SleepModeRepository.INSTANCE.i(sleepModelSettings);
                    this.a.j(sleepModelSettings);
                    f2b.o("Sleep-Setting", "Set sleep mode setting=" + sleepModelSettings);
                    break;
                }
                break;
            case 6:
                this.a.h(bbo.v(str));
                break;
            case 7:
                SleepSettingBean.SleepRestSetting sleepRestSetting = (SleepSettingBean.SleepRestSetting) nk8.b(str, new TypeToken<SleepSettingBean.SleepRestSetting>() { // from class: com.heytap.health.settings.watch.sporthealthsettings2.SleepSettingEntity.2
                }.getType());
                if (sleepRestSetting != null) {
                    this.a.k(sleepRestSetting);
                    f2b.o("Sleep-Setting", "updateSleepSettingBean USER_REST_NEW=" + this.a.d().toString());
                    break;
                } else {
                    f2b.g("Sleep-Setting", "updateSleepSettingBean USER_REST_NEW restSetting is null  ");
                    break;
                }
            case 8:
                this.a.i(pcj.y(str));
                break;
            case 9:
                this.a.b().setSleepGoalTime(bbo.v(str));
                break;
            default:
                f2b.g("Sleep-Setting", "SleepSetting type=" + sportHealthSetting + " Not Support!, Check code or Fix bug");
                break;
        }
    }
}
