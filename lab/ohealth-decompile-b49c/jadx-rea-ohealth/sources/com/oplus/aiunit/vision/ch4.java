package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.heytap.health.base.base.BaseApplication;
import com.heytap.health.protocol.workout.WorkoutProto$SportsDataItem;
import com.heytap.health.protocol.workout.WorkoutProto$SportsDataItemList;
import com.heytap.health.settings.watch.sporthealthsettings.activity.customize.bean.CustomizeBean;
import com.heytap.health.settings.watch.sporthealthsettings.activity.customize.bean.CustomizeDataBean;
import com.oplus.aiunit.vision.ch4;
import com.oplus.aiunit.vision.kjc;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public class ch4 {

    public class a extends yv0<Map<Integer, String>> {
        public final /* synthetic */ MutableLiveData i;

        public a(MutableLiveData mutableLiveData) {
            this.i = mutableLiveData;
        }

        @Override // com.oplus.aiunit.vision.yv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void next(Map<Integer, String> map) {
            this.i.postValue(map);
        }

        @Override // com.oplus.aiunit.vision.yv0, com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            super.onError(th);
            f2b.c("CustomizeDataUtil", "getRemainingData-->error:" + th.getMessage());
        }
    }

    public static /* synthetic */ void b(kjc.a aVar, add addVar) {
        MessageEvent messageEventC = aVar.c();
        HashMap map = new HashMap();
        if (messageEventC != null) {
            for (WorkoutProto$SportsDataItem workoutProto$SportsDataItem : WorkoutProto$SportsDataItemList.parseFrom(messageEventC.getData()).getItemList()) {
                map.put(Integer.valueOf(workoutProto$SportsDataItem.getType()), workoutProto$SportsDataItem.getName());
            }
            zg4.d(map);
        }
        f2b.c("CustomizeDataUtil", "getRemainingData-->" + map.toString());
        addVar.onNext(map);
        addVar.onComplete();
    }

    public static void c(Map<Integer, String> map, Map<Integer, String> map2, int i, String str) {
        if (map2 == null || map2.isEmpty() || map2.containsKey(Integer.valueOf(i))) {
            if (map2 != null && !map2.isEmpty()) {
                String str2 = map2.get(Integer.valueOf(i));
                if (!TextUtils.isEmpty(str2)) {
                    str = str2;
                }
            }
            map.put(Integer.valueOf(i), str);
        }
    }

    public static List<CustomizeDataBean> d(List<CustomizeDataBean> list, Integer num, Map<Integer, String> map) {
        Map<Integer, String> mapF = f(num.intValue(), map);
        f2b.c("CustomizeDataUtil", "filterData-->initdata:" + list.toString());
        CustomizeDataBean customizeDataBean = new CustomizeDataBean("", 0);
        ArrayList arrayList = new ArrayList();
        for (Integer num2 : mapF.keySet()) {
            customizeDataBean.setType(num2.intValue());
            String str = mapF.get(num2);
            if (list.contains(customizeDataBean)) {
                f2b.c("CustomizeDataUtil", "filterData-->contains:" + str + " type:" + num2);
            } else {
                arrayList.add(new CustomizeDataBean(str, num2.intValue()));
                f2b.c("CustomizeDataUtil", "filterData-->add:" + str + " type:" + num2);
            }
        }
        return arrayList;
    }

    public static Map<Integer, String> e(int i) {
        return f(i, zg4.c());
    }

    public static Map<Integer, String> f(int i, Map<Integer, String> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        c(linkedHashMap, map, 2, BaseApplication.a().getString(com.heytap.health.device_settings.impl.R$string.settings_customize_sport_data_time));
        c(linkedHashMap, map, 3, BaseApplication.a().getString(com.heytap.health.device_settings.impl.R$string.settings_customize_sport_data_rate));
        c(linkedHashMap, map, 4, fwk.K() ? BaseApplication.a().getString(com.heytap.health.device_settings.impl.R$string.settings_customize_sport_record_cal_imperial) : BaseApplication.a().getString(com.heytap.health.device_settings.impl.R$string.settings_customize_sport_record_cal));
        if (i != 1003) {
            c(linkedHashMap, map, 5, BaseApplication.a().getString(com.heytap.health.device_settings.impl.R$string.settings_customize_sport_record_distance));
            c(linkedHashMap, map, 6, BaseApplication.a().getString(com.heytap.health.device_settings.impl.R$string.settings_customize_sport_data_pace));
            c(linkedHashMap, map, 7, BaseApplication.a().getString(com.heytap.health.device_settings.impl.R$string.settings_customize_sport_record_avg_speed));
            c(linkedHashMap, map, 9, BaseApplication.a().getString(com.heytap.health.device_settings.impl.R$string.settings_customize_sport_record_step_num));
            c(linkedHashMap, map, 10, BaseApplication.a().getString(com.heytap.health.device_settings.impl.R$string.settings_customize_sport_data_frequency));
            c(linkedHashMap, map, 11, BaseApplication.a().getString(com.heytap.health.device_settings.impl.R$string.settings_customize_sport_record_frequency));
            c(linkedHashMap, map, 14, BaseApplication.a().getString(com.heytap.health.device_settings.impl.R$string.settings_customize_sport_data_speed_hour));
            if (i != 1002) {
                c(linkedHashMap, map, 12, BaseApplication.a().getString(com.heytap.health.device_settings.impl.R$string.settings_customize_sport_data_altitude));
                c(linkedHashMap, map, 13, BaseApplication.a().getString(com.heytap.health.device_settings.impl.R$string.settings_customize_sport_record_step_height));
                if (i == -1) {
                    c(linkedHashMap, map, 8, BaseApplication.a().getString(com.heytap.health.device_settings.impl.R$string.settings_customize_sport_record_ride_avg_speed));
                    c(linkedHashMap, map, 15, BaseApplication.a().getString(com.heytap.health.device_settings.impl.R$string.settings_customize_sport_data_swimming_pace));
                    c(linkedHashMap, map, 16, BaseApplication.a().getString(com.heytap.health.device_settings.impl.R$string.settings_customize_sport_data_number_swims));
                    c(linkedHashMap, map, 17, BaseApplication.a().getString(com.heytap.health.device_settings.impl.R$string.settings_customize_sport_data_strokes));
                    c(linkedHashMap, map, 19, BaseApplication.a().getString(com.heytap.health.device_settings.impl.R$string.settings_customize_sport_data_times));
                    c(linkedHashMap, map, 20, BaseApplication.a().getString(com.heytap.health.device_settings.impl.R$string.settings_customize_sport_data_speed));
                    c(linkedHashMap, map, 21, BaseApplication.a().getString(com.heytap.health.device_settings.impl.R$string.settings_customize_sport_data_skiing_distance));
                    c(linkedHashMap, map, 22, BaseApplication.a().getString(com.heytap.health.device_settings.impl.R$string.settings_customize_sport_data_skiing_max_speed));
                    c(linkedHashMap, map, 23, BaseApplication.a().getString(com.heytap.health.device_settings.impl.R$string.settings_customize_sport_data_skiing_trips));
                    c(linkedHashMap, map, 24, BaseApplication.a().getString(com.heytap.health.device_settings.impl.R$string.settings_customize_sport_data_skiing_total_duration));
                    c(linkedHashMap, map, 25, BaseApplication.a().getString(com.heytap.health.device_settings.impl.R$string.settings_customize_sport_data_skiing_duration));
                    c(linkedHashMap, map, 26, BaseApplication.a().getString(com.heytap.health.device_settings.impl.R$string.settings_customize_sport_data_skiing_cumulative_decline));
                    c(linkedHashMap, map, 27, BaseApplication.a().getString(com.heytap.health.device_settings.impl.R$string.settings_customize_sport_data_skiing_maximum_slope));
                }
            }
        }
        return linkedHashMap;
    }

    public static LiveData<Map<Integer, String>> g() {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        if (!zg4.h()) {
            mutableLiveData.postValue(zg4.c());
            return mutableLiveData;
        }
        jz0.n().B(new MessageEvent(4, 16, null), new kjc() { // from class: com.oplus.aiunit.vision.ah4
            @Override // com.oplus.aiunit.vision.kjc
            public final void a(kjc.a aVar) {
                ocd.q(new odd() { // from class: com.oplus.aiunit.vision.bh4
                    @Override // com.oplus.aiunit.vision.odd
                    public final void a(add addVar) {
                        ch4.b(aVar, addVar);
                    }
                }).D0(mqh.d()).subscribe(new ch4.a(mutableLiveData));
            }
        });
        return mutableLiveData;
    }

    public static List<Integer> h() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(1001);
        arrayList.add(1002);
        arrayList.add(1003);
        return arrayList;
    }

    public static String[] i() {
        List<Integer> listH = h();
        String[] strArr = new String[listH.size()];
        Iterator<Integer> it = listH.iterator();
        int i = 0;
        while (it.hasNext()) {
            String strL = l(it.next());
            if (!TextUtils.isEmpty(strL)) {
                strArr[i] = strL;
                i++;
            }
        }
        return strArr;
    }

    public static CustomizeBean j(int i, String str) {
        CustomizeBean customizeBean = new CustomizeBean(1);
        customizeBean.setCustomizeDataBeans(new ArrayList(o(true, i, i == 1003 ? new Integer[]{2, 3, 4} : ((Boolean) ur5.e(str).a(new cg4())).booleanValue() ? new Integer[]{2, 3, 4, 5} : new Integer[]{2, 3, 4, 5, 6})));
        return customizeBean;
    }

    public static int k(int i) {
        return i == 1003 ? 3 : 5;
    }

    public static String l(Integer num) {
        switch (num.intValue()) {
            case 1001:
                return BaseApplication.a().getString(com.heytap.health.device_settings.impl.R$string.settings_customize_sport_father_type_outdoor);
            case 1002:
                return BaseApplication.a().getString(com.heytap.health.device_settings.impl.R$string.settings_customize_sport_indoor_sport);
            case 1003:
                return BaseApplication.a().getString(com.heytap.health.device_settings.impl.R$string.settings_customize_sport_father_type_water);
            default:
                return null;
        }
    }

    public static boolean m(String str) {
        return "-1".equals(str);
    }

    public static List<CustomizeDataBean> n(List<CustomizeDataBean> list, List<CustomizeDataBean> list2) {
        ArrayList arrayList = new ArrayList(list);
        for (CustomizeDataBean customizeDataBean : list2) {
            customizeDataBean.setAdd(list.contains(customizeDataBean));
            if (!list.contains(customizeDataBean) && !customizeDataBean.isTipType()) {
                customizeDataBean.setAdd(false);
                arrayList.add(customizeDataBean);
            }
        }
        list2.clear();
        list2.addAll(arrayList);
        return list2;
    }

    public static List<CustomizeDataBean> o(boolean z, int i, Integer... numArr) {
        ArrayList arrayList = new ArrayList();
        Map<Integer, String> mapE = e(i);
        ArrayList arrayList2 = new ArrayList(Arrays.asList(numArr));
        for (Integer num : mapE.keySet()) {
            if (arrayList2.contains(num)) {
                arrayList.add(new CustomizeDataBean(mapE.get(num), num.intValue(), z));
            }
        }
        f2b.c("CustomizeDataUtil", "specifyData-->" + arrayList);
        return arrayList;
    }
}
