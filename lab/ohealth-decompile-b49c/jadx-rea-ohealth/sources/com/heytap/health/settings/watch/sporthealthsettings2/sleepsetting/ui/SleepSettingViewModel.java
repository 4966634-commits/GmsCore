package com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.google.gson.Gson;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.device.entity.DeviceParam;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui.SleepSettingViewModel;
import com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingViewModel;
import com.heytap.wsport.data.SleepSettingBean;
import com.oplus.aiunit.vision.bbo;
import com.oplus.aiunit.vision.ecj;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.pw9;
import com.oplus.aiunit.vision.qw9;
import com.oplus.aiunit.vision.sw9;
import com.oplus.aiunit.vision.taj;
import com.oplus.aiunit.vision.to8;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;

/* loaded from: classes11.dex */
public class SleepSettingViewModel extends SHSettingViewModel implements sw9, qw9 {
    public ecj q;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SportHealthSetting.values().length];
            a = iArr;
            try {
                iArr[SportHealthSetting.USER_REST_NEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[SportHealthSetting.BED_TIME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[SportHealthSetting.BED_TIME_SWITCH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[SportHealthSetting.STAY_UP_BED_TIME.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[SportHealthSetting.STAY_UP_BED_TIME_SWITCH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[SportHealthSetting.SLEEP_MODEL_SETTINGS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public static /* synthetic */ void N(sw9 sw9Var, SportHealthSetting sportHealthSetting, MutableLiveData mutableLiveData, SportHealthSetting sportHealthSetting2, int i) {
        sw9Var.d(sportHealthSetting, i);
        mutableLiveData.postValue(Integer.valueOf(i));
    }

    @Override // com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingViewModel
    public void E() {
        this.q.h(this);
        this.q.f(this);
        this.q.s();
    }

    @SuppressLint({"CheckResult"})
    public LiveData<Integer> O(final SportHealthSetting sportHealthSetting, Map<SportHealthSetting, String> map, @NonNull final sw9 sw9Var) {
        super.r(sportHealthSetting, map);
        f2b.o("Sleep-Setting", "changeSetting type name  =" + sportHealthSetting.name());
        final MutableLiveData mutableLiveData = new MutableLiveData();
        this.q.i(sportHealthSetting, map, new sw9() { // from class: com.oplus.aiunit.vision.vcj
            @Override // com.oplus.aiunit.vision.sw9
            public final void d(SportHealthSetting sportHealthSetting2, int i) {
                SleepSettingViewModel.N(sw9Var, sportHealthSetting, mutableLiveData, sportHealthSetting2, i);
            }
        });
        return mutableLiveData;
    }

    public LiveData<Integer> P(SleepSettingBean.SleepRest sleepRest, int i) {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        f2b.o("Sleep-Setting", "Change sleep rest editType=" + i + ", rest :" + sleepRest.toString());
        SleepSettingBean.SleepRestSetting sleepRestSettingD = U().d();
        List<SleepSettingBean.SleepRest> sleepRests = sleepRestSettingD.getSleepRests();
        if (i == 1) {
            sleepRests.add(sleepRest);
        } else if (i == 2) {
            Iterator<SleepSettingBean.SleepRest> it = sleepRests.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                SleepSettingBean.SleepRest next = it.next();
                if (next.getCreateTime() == sleepRest.getCreateTime()) {
                    next.update(sleepRest);
                    break;
                }
            }
        }
        HashMap map = new HashMap();
        SportHealthSetting sportHealthSetting = SportHealthSetting.USER_REST_NEW;
        map.put(sportHealthSetting, bbo.u(sleepRestSettingD));
        super.r(sportHealthSetting, map);
        this.q.j(map, new pw9() { // from class: com.oplus.aiunit.vision.tcj
            @Override // com.oplus.aiunit.vision.pw9
            public final void a(int i2) {
                mutableLiveData.postValue(Integer.valueOf(i2));
            }
        });
        return mutableLiveData;
    }

    public List<Integer> Q(SleepSettingBean.SleepRest sleepRest, int i) {
        return taj.a.h(T(), sleepRest, i);
    }

    public final void R() {
        HashMap map = new HashMap();
        SleepSettingBean.SleepRestSetting sleepRestSetting = new SleepSettingBean.SleepRestSetting();
        SportHealthSetting sportHealthSetting = SportHealthSetting.USER_REST;
        map.put(sportHealthSetting, GsonUtil.e(sleepRestSetting));
        this.q.y(sportHealthSetting, map, new sw9() { // from class: com.oplus.aiunit.vision.wcj
            @Override // com.oplus.aiunit.vision.sw9
            public final void d(SportHealthSetting sportHealthSetting2, int i) {
                f2b.o("Sleep-Setting", "Delete all old rest result=" + i);
            }
        });
    }

    public LiveData<Integer> S(final List<Long> list) {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        SleepSettingBean sleepSettingBeanN = this.q.n();
        List<SleepSettingBean.SleepRest> sleepRests = sleepSettingBeanN.d().getSleepRests();
        sleepRests.removeIf(new Predicate() { // from class: com.oplus.aiunit.vision.rcj
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return list.contains(Long.valueOf(((SleepSettingBean.SleepRest) obj).getCreateTime()));
            }
        });
        HashMap map = new HashMap();
        SportHealthSetting sportHealthSetting = SportHealthSetting.USER_REST_NEW;
        map.put(sportHealthSetting, bbo.u(sleepSettingBeanN.d()));
        O(sportHealthSetting, map, new sw9() { // from class: com.oplus.aiunit.vision.scj
            @Override // com.oplus.aiunit.vision.sw9
            public final void d(SportHealthSetting sportHealthSetting2, int i) {
                mutableLiveData.postValue(Integer.valueOf(i));
            }
        });
        if (sleepRests.isEmpty()) {
            R();
        }
        return mutableLiveData;
    }

    public List<SleepSettingBean.SleepRest> T() {
        return U().f();
    }

    public SleepSettingBean U() {
        return this.q.n();
    }

    public void V(DeviceParam deviceParam) {
        super.z(deviceParam);
        ecj ecjVarM = ecj.m(deviceParam.deviceMac);
        this.q = ecjVarM;
        if (ecjVarM == null) {
            ecjVarM.C(deviceParam.deviceBleMac);
        }
    }

    public final /* synthetic */ void W(SportHealthSetting sportHealthSetting) {
        y().setValue(sportHealthSetting);
    }

    public void X(SportHealthSetting sportHealthSetting, Map<SportHealthSetting, String> map) {
        this.q.B(sportHealthSetting, map);
    }

    @Override // com.oplus.aiunit.vision.sw9
    public void d(final SportHealthSetting sportHealthSetting, int i) {
        to8.b(new Runnable() { // from class: com.oplus.aiunit.vision.ucj
            @Override // java.lang.Runnable
            public final void run() {
                this.i.W(sportHealthSetting);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.qw9
    public void h(SportHealthSetting sportHealthSetting) {
        f2b.o("Sleep-Setting", "cloud change item: " + sportHealthSetting.name() + ", value: " + U().c());
        HashMap map = new HashMap();
        switch (a.a[sportHealthSetting.ordinal()]) {
            case 1:
                map.put(SportHealthSetting.USER_REST_NEW, bbo.u(U().d()));
                break;
            case 2:
                map.put(SportHealthSetting.BED_TIME, bbo.s(U().a().getRemindTime()));
                break;
            case 3:
                map.put(SportHealthSetting.BED_TIME_SWITCH, bbo.s(U().a().getRemindSwitch()));
                break;
            case 4:
                map.put(SportHealthSetting.STAY_UP_BED_TIME, bbo.s(U().e().getRemindTime()));
                break;
            case 5:
                map.put(SportHealthSetting.STAY_UP_BED_TIME_SWITCH, bbo.s(U().e().getRemindSwitch()));
                break;
            case 6:
                map.put(SportHealthSetting.SLEEP_MODEL_SETTINGS, new Gson().toJson(U().c()));
                break;
        }
        if (map.isEmpty()) {
            return;
        }
        X(sportHealthSetting, map);
    }

    @Override // com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingViewModel, com.heytap.health.base.base.BaseViewModel, androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        this.q.A(this);
    }

    @Override // com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingViewModel
    @NonNull
    @SuppressLint({"CheckResult"})
    public MutableLiveData<Integer> r(SportHealthSetting sportHealthSetting, Map<SportHealthSetting, String> map) {
        final MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
        O(sportHealthSetting, map, new sw9() { // from class: com.oplus.aiunit.vision.qcj
            @Override // com.oplus.aiunit.vision.sw9
            public final void d(SportHealthSetting sportHealthSetting2, int i) {
                mutableLiveData.postValue(Integer.valueOf(i));
            }
        });
        return mutableLiveData;
    }
}
