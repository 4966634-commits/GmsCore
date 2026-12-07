package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch.watchface.datamanager.common.ConfigHolder;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class god {
    public static void a(List<BaseWatchFaceBean> list, ConfigHolder configHolder) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        boolean zP = onp.l().g().p();
        for (BaseWatchFaceBean baseWatchFaceBean : list) {
            (baseWatchFaceBean.isUniversal() ? arrayList : arrayList2).add(baseWatchFaceBean);
        }
        int size = arrayList.size();
        boolean z = true;
        boolean z2 = false;
        if (size > configHolder.getMaxCount() && !zP) {
            BaseWatchFaceBean baseWatchFaceBean2 = (BaseWatchFaceBean) arrayList.get(size - 1);
            baseWatchFaceBean2.setUniversal(false);
            arrayList2.add(0, baseWatchFaceBean2);
            arrayList.remove(baseWatchFaceBean2);
            z2 = true;
        }
        int size2 = arrayList2.size();
        if (size2 > configHolder.getMaxHistoryCount()) {
            arrayList2.remove(size2 - 1);
        } else {
            z = z2;
        }
        if (z) {
            list.clear();
            list.addAll(arrayList);
            list.addAll(arrayList2);
        }
    }

    public static void b(String str, int i) {
        onp onpVarL = onp.l();
        c(onpVarL.i(), onpVarL.f(), str, i);
    }

    public static void c(List<BaseWatchFaceBean> list, ConfigHolder configHolder, String str, int i) {
        if (list == null || list.size() == 0 || configHolder == null) {
            hnp.g("OplusWatchV2SortUtil", "[setCurrentAndChangeStyle] favorites = null or favorites.size() = 0 or configHolder == null");
            return;
        }
        BaseWatchFaceBean baseWatchFaceBean = null;
        for (BaseWatchFaceBean baseWatchFaceBean2 : list) {
            baseWatchFaceBean2.setCurrent(false);
            if (TextUtils.equals(baseWatchFaceBean2.getWfUnique(), str)) {
                baseWatchFaceBean = baseWatchFaceBean2;
            }
        }
        if (baseWatchFaceBean != null) {
            if (baseWatchFaceBean.isUniversal()) {
                baseWatchFaceBean.setCurrent(true);
                baseWatchFaceBean.setCurrentStyleIndex(i);
            } else {
                list.remove(baseWatchFaceBean);
                baseWatchFaceBean.setUniversal(true);
                baseWatchFaceBean.setCurrent(true);
                baseWatchFaceBean.setCurrentStyleIndex(i);
                list.add(0, baseWatchFaceBean);
            }
        }
        a(list, configHolder);
    }
}
