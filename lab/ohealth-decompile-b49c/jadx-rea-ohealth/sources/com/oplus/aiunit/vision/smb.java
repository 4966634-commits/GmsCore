package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.heytap.health.operations.bean.MedalListBean;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class smb {
    public static smb b = new smb();
    public MutableLiveData<List<MedalListBean>> a = new MutableLiveData<>();

    public static smb a() {
        return b;
    }

    public MutableLiveData<List<MedalListBean>> b() {
        if (this.a == null) {
            this.a = new MutableLiveData<>();
        }
        return this.a;
    }

    public List<MedalListBean> c(List<MedalListBean> list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 4 && i < list.size(); i++) {
            arrayList.add(list.get(i));
        }
        List<MedalListBean> value = a().b().getValue();
        if (arrayList.size() < 4 && value != null) {
            d(value, arrayList);
            arrayList.addAll(value.subList(0, 4 - arrayList.size()));
        }
        f2b.c("MedalObservers", "refreshHomeAchievementBeans: list.size()" + arrayList.size());
        f2b.c("MedalObservers", "refreshHomeAchievementBeans: list: " + arrayList);
        this.a.postValue(arrayList);
        return arrayList;
    }

    public final void d(List<MedalListBean> list, List<MedalListBean> list2) {
        ArrayList arrayList = new ArrayList();
        for (MedalListBean medalListBean : list) {
            for (MedalListBean medalListBean2 : list2) {
                if (medalListBean != null && medalListBean2 != null && TextUtils.equals(medalListBean.getCode(), medalListBean2.getCode())) {
                    arrayList.add(medalListBean);
                }
            }
        }
        list.removeAll(arrayList);
    }
}
