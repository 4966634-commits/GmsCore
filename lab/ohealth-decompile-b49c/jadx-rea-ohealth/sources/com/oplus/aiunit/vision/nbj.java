package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.databaseengine.model.SleepModelSettings;
import com.heytap.device.sleep.SleepModeBTRepository;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.heytap.health.protocol.fitness.FitnessProto$IntRequest;
import com.heytap.wsport.data.SleepSettingBean;
import com.oplus.aiunit.vision.jjc;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.Map;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes11.dex */
public class nbj {

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SportHealthSetting.values().length];
            a = iArr;
            try {
                iArr[SportHealthSetting.BED_TIME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[SportHealthSetting.BED_TIME_SWITCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[SportHealthSetting.STAY_UP_BED_TIME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[SportHealthSetting.STAY_UP_BED_TIME_SWITCH.ordinal()] = 4;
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
                a[SportHealthSetting.USER_REST.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[SportHealthSetting.SLEEP_GOAL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public static /* synthetic */ void a(SportHealthSetting sportHealthSetting, ci3 ci3Var, jjc.a aVar) {
        if (aVar.e()) {
            d(sportHealthSetting, aVar.d());
        } else {
            f2b.o("Sleep-Setting", "Change device setting by bt msg fail, error=" + aVar.a());
        }
        if (ci3Var != null) {
            d(sportHealthSetting, aVar.d());
            ci3Var.onResult(Integer.valueOf(!aVar.e() ? 1 : 0));
        }
    }

    public static void b(SleepSettingBean sleepSettingBean, final SportHealthSetting sportHealthSetting, Map<SportHealthSetting, String> map, final ci3<Integer> ci3Var) {
        if (!gz0.s().y()) {
            if (ci3Var != null) {
                ci3Var.onResult(1);
                return;
            }
            return;
        }
        if (map.get(sportHealthSetting) == null) {
            f2b.g("Sleep-Setting", "Setting item " + sportHealthSetting.name() + " without data");
            if (ci3Var != null) {
                ci3Var.onResult(3);
                return;
            }
            return;
        }
        f2b.o("Sleep-Setting", "Send change setting BT msg, setting name=" + sportHealthSetting.name() + " data=" + map.toString());
        MessageEvent messageEventC = c(sleepSettingBean, sportHealthSetting, map);
        if (messageEventC != null) {
            gz0.s().M(messageEventC, new jjc() { // from class: com.oplus.aiunit.vision.mbj
                @Override // com.oplus.aiunit.vision.jjc
                public final void e(jjc.a aVar) {
                    nbj.a(sportHealthSetting, ci3Var, aVar);
                }
            });
        } else if (ci3Var != null) {
            ci3Var.onResult(1);
        }
    }

    @Nullable
    public static MessageEvent c(SleepSettingBean sleepSettingBean, SportHealthSetting sportHealthSetting, Map<SportHealthSetting, String> map) {
        boolean zG = SleepModeBTRepository.g();
        switch (a.a[sportHealthSetting.ordinal()]) {
            case 1:
                SleepSettingBean.SleepRemind sleepRemind = new SleepSettingBean.SleepRemind();
                sleepRemind.setRemindTime(pcj.y(map.get(sportHealthSetting)));
                SportHealthSetting sportHealthSetting2 = SportHealthSetting.BED_TIME_SWITCH;
                if (TextUtils.isEmpty(map.get(sportHealthSetting2))) {
                    sleepRemind.setRemindSwitch(sleepSettingBean.a().getRemindSwitch());
                } else {
                    sleepRemind.setRemindSwitch(pcj.y(map.get(sportHealthSetting2)));
                }
                f2b.o("Sleep-Setting", "Send BED_TIME to devices: " + sleepRemind);
                return SleepModeBTRepository.a(sleepRemind, zG);
            case 2:
                SleepSettingBean.SleepRemind sleepRemind2 = new SleepSettingBean.SleepRemind();
                SportHealthSetting sportHealthSetting3 = SportHealthSetting.BED_TIME;
                if (TextUtils.isEmpty(map.get(sportHealthSetting3))) {
                    sleepRemind2.setRemindTime(sleepSettingBean.a().getRemindTime());
                } else {
                    sleepRemind2.setRemindTime(pcj.y(map.get(sportHealthSetting3)));
                }
                sleepRemind2.setRemindSwitch(pcj.y(map.get(sportHealthSetting)));
                f2b.o("Sleep-Setting", "Send BED_TIME SWITCH to devices: " + sleepRemind2);
                return SleepModeBTRepository.a(sleepRemind2, zG);
            case 3:
                SleepSettingBean.SleepRemind sleepRemind3 = new SleepSettingBean.SleepRemind();
                sleepRemind3.setRemindTime(pcj.y(map.get(sportHealthSetting)));
                SportHealthSetting sportHealthSetting4 = SportHealthSetting.STAY_UP_BED_TIME_SWITCH;
                if (TextUtils.isEmpty(map.get(sportHealthSetting4))) {
                    sleepRemind3.setRemindSwitch(sleepSettingBean.e().getRemindSwitch());
                } else {
                    sleepRemind3.setRemindSwitch(pcj.y(map.get(sportHealthSetting4)));
                }
                f2b.o("Sleep-Setting", "Send STAY_UP_BED_TIME to devices, hour=" + pcj.e(sleepRemind3.getRemindTime()) + ",minute =" + pcj.g(sleepRemind3.getRemindTime()) + ",isSwitch=" + sleepRemind3.getRemindSwitch());
                return SleepModeBTRepository.f(sleepRemind3);
            case 4:
                SleepSettingBean.SleepRemind sleepRemind4 = new SleepSettingBean.SleepRemind();
                SportHealthSetting sportHealthSetting5 = SportHealthSetting.STAY_UP_BED_TIME;
                if (TextUtils.isEmpty(map.get(sportHealthSetting5))) {
                    sleepRemind4.setRemindTime(sleepSettingBean.e().getRemindTime());
                } else {
                    sleepRemind4.setRemindTime(pcj.y(map.get(sportHealthSetting5)));
                }
                sleepRemind4.setRemindSwitch(pcj.y(map.get(sportHealthSetting)));
                f2b.o("Sleep-Setting", "Send STAY_UP_BED_TIME_SWITCH to devices, hour=" + pcj.e(sleepRemind4.getRemindTime()) + ",minute =" + pcj.g(sleepRemind4.getRemindTime()) + ",isSwitch=" + sleepRemind4.getRemindSwitch());
                return SleepModeBTRepository.f(sleepRemind4);
            case 5:
                SleepModelSettings sleepModelSettings = (SleepModelSettings) nk8.a(map.get(sportHealthSetting), SleepModelSettings.class);
                if (sleepModelSettings != null) {
                    f2b.o("Sleep-Setting", "Send Msg SLEEP_MODEL_SETTINGS to devices =" + o1e.c(sleepModelSettings));
                    return SleepModeBTRepository.c(sleepModelSettings, zG);
                }
                break;
            case 6:
                break;
            case 7:
                SleepSettingBean.SleepRestSetting sleepRestSetting = (SleepSettingBean.SleepRestSetting) nk8.a(map.get(sportHealthSetting), SleepSettingBean.SleepRestSetting.class);
                if (sleepRestSetting == null) {
                    f2b.g("Sleep-Setting", "USER_REST sleepSetting = null!!!");
                    return null;
                }
                f2b.o("Sleep-Setting", "Send Msg USER_REST to devices UserRest List size=" + sleepRestSetting.getSleepRests().size() + ",content=" + o1e.c(sleepRestSetting));
                return SleepModeBTRepository.e(sleepRestSetting, zG);
            case 8:
                int iY = pcj.y(map.get(sportHealthSetting));
                f2b.o("Sleep-Setting", "Send Msg SLEEP_GOAL to devices= " + iY);
                return SleepModeBTRepository.d(iY, zG);
            default:
                f2b.g("Sleep-Setting", "Check you code, setting item=" + sportHealthSetting.name() + " BT msg not impl");
                return null;
        }
        boolean z = pcj.y(map.get(sportHealthSetting)) == 1;
        f2b.o("Sleep-Setting", "Send Msg CLOSE_MUSIC to devices switch=" + z);
        return SleepModeBTRepository.b(z, zG);
    }

    public static void d(SportHealthSetting sportHealthSetting, MessageEvent messageEvent) {
        try {
            f2b.o("Sleep-Setting", "Sleep Setting response code=" + FitnessProto$IntRequest.parseFrom(messageEvent.getData()).getValue() + " setting=" + sportHealthSetting.name());
        } catch (Throwable th) {
            f2b.g("Sleep-Setting", "Parse setting response msg fail, error=" + th);
        }
    }
}
