package com.heytap.health.operation.medal.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.operation.medal.MedalUploadSaveManager;
import com.heytap.health.operations.bean.MedalListBean;
import com.heytap.health.operations.router.MedalPublicService;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.ymd;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public class MedalWallViewModel extends BaseViewModel {
    public MutableLiveData<ArrayList<Object>> j = new MutableLiveData<>();

    public List<MedalListBean> o() {
        ArrayList arrayList = new ArrayList();
        if (this.j.getValue() != null) {
            Iterator<Object> it = this.j.getValue().iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof MedalListBean) {
                    MedalListBean medalListBean = (MedalListBean) next;
                    if (medalListBean.getGetResult() == 1 && medalListBean.getDisplay() == 1) {
                        arrayList.add(medalListBean);
                    }
                }
            }
        }
        return arrayList;
    }

    public LiveData<ArrayList<Object>> p() {
        ArrayList<Object> arrayList = (ArrayList) MedalUploadSaveManager.e().i();
        if (arrayList == null || arrayList.isEmpty() || !MedalUploadSaveManager.e().l()) {
            ((MedalPublicService) u1.c().a(ymd.a()).navigation()).Y0();
        }
        this.j.setValue(arrayList);
        return this.j;
    }

    public void r() {
        dxg.f("30100");
    }
}
