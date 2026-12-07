package com.heytap.health.settings.watch.sporthealthsettings.activity.customize.model;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.heytap.health.base.base.BaseApplication;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.device_settings.impl.R$string;
import com.heytap.health.settings.watch.sporthealthsettings.activity.customize.bean.CustomizeBean;
import com.heytap.health.settings.watch.sporthealthsettings.activity.customize.bean.CustomizeDataBean;
import com.oplus.aiunit.vision.ch4;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public class CustomizeDataViewModel extends BaseViewModel {
    public MutableLiveData<List<CustomizeDataBean>> j = new MutableLiveData<>();

    public LiveData<List<CustomizeDataBean>> o(List<CustomizeDataBean> list) {
        if (!list.isEmpty() && list.contains(p())) {
            this.j.postValue(list);
            return this.j;
        }
        Iterator<CustomizeDataBean> it = list.iterator();
        boolean zIsAdd = true;
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            zIsAdd = it.next().isAdd();
            if (!zIsAdd) {
                list.add(i, p());
                break;
            }
            i++;
        }
        if (zIsAdd) {
            list.add(i, p());
        }
        this.j.setValue(list);
        return this.j;
    }

    @NotNull
    public final CustomizeDataBean p() {
        return new CustomizeDataBean(BaseApplication.a().getString(R$string.settings_customize_sport_can_select_new), -1);
    }

    public void r(CustomizeBean customizeBean) {
        o(ch4.n(customizeBean.getNormalSelectData(), customizeBean.getCustomizeDataBeans()));
    }
}
