package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.Nullable;
import com.heytap.health.watch.calendar.bean.CalendarBean;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes2.dex */
public class oy4 {
    public eya a;
    public uvg b;

    public boolean a() {
        return this.a.b();
    }

    public boolean b(CalendarBean calendarBean) {
        return this.a.c(calendarBean);
    }

    public final ArrayList<CalendarBean> c(HashMap<Integer, CalendarBean> map, HashMap<Integer, CalendarBean> map2) {
        ArrayList<CalendarBean> arrayList = new ArrayList<>();
        for (Map.Entry<Integer, CalendarBean> entry : map.entrySet()) {
            Integer key = entry.getKey();
            key.intValue();
            if (!map2.containsKey(key)) {
                CalendarBean value = entry.getValue();
                value.setOperateType(3);
                arrayList.add(value);
            }
        }
        for (Map.Entry<Integer, CalendarBean> entry2 : map2.entrySet()) {
            Integer key2 = entry2.getKey();
            key2.intValue();
            if (map.containsKey(key2)) {
                CalendarBean calendarBean = map2.get(key2);
                CalendarBean calendarBean2 = map.get(key2);
                if (calendarBean == null || calendarBean2 == null) {
                    f2b.g("DataModel", "doGetHybridCalendarBeans remote or local is null");
                } else if (!calendarBean.equals(calendarBean2)) {
                    calendarBean.setWatchEventId(calendarBean2.getWatchEventId());
                    calendarBean.setOperateType(2);
                    arrayList.add(calendarBean);
                }
            } else {
                CalendarBean value2 = entry2.getValue();
                value2.setOperateType(1);
                arrayList.add(value2);
            }
        }
        return arrayList;
    }

    public Map<Integer, CalendarBean> d(ArrayList<CalendarBean> arrayList) {
        HashMap map = new HashMap();
        Iterator<CalendarBean> it = arrayList.iterator();
        while (it.hasNext()) {
            CalendarBean next = it.next();
            int eventId = next.getEventId();
            if (!map.containsKey(Integer.valueOf(eventId))) {
                map.put(Integer.valueOf(eventId), next);
            }
        }
        return map;
    }

    public ArrayList<CalendarBean> e(HashMap<Integer, CalendarBean> map, HashMap<Integer, CalendarBean> map2) {
        return c(map, map2);
    }

    @Nullable
    public ArrayList<CalendarBean> f() {
        return this.a.k();
    }

    public ArrayList<CalendarBean> g() {
        return this.b.h();
    }

    public void h(Context context) {
        eya eyaVarF = eya.f();
        this.a = eyaVarF;
        eyaVarF.h(context);
        uvg uvgVarE = uvg.e();
        this.b = uvgVarE;
        uvgVarE.i(context);
    }

    public boolean i(CalendarBean calendarBean) {
        return this.a.i(calendarBean);
    }

    public boolean j(CalendarBean calendarBean) {
        return this.a.l(calendarBean);
    }
}
