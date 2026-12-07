package com.heytap.sports.share.viewModel;

import androidx.lifecycle.MutableLiveData;
import com.heytap.databaseengine.model.SpaceInfo;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.base.livedata.OLiveData;
import com.heytap.health.base.share.SportShareDataBean;
import com.heytap.health.base.switchManager.SwitchBean;
import com.heytap.sports.stepView.card.bean.StepCardQrInfoBean;
import com.oplus.aiunit.vision.kpk;
import java.util.List;

/* loaded from: classes7.dex */
public class SportShareViewModel extends BaseViewModel {
    public kpk j = new kpk();
    public OLiveData<List<SpaceInfo>> k = new OLiveData<>();
    public MutableLiveData<SportShareDataBean> l = new MutableLiveData<>();
    public MutableLiveData<StepCardQrInfoBean> m = new MutableLiveData<>();
    public MutableLiveData<SwitchBean> n = new MutableLiveData<>();

    public MutableLiveData<StepCardQrInfoBean> o() {
        return this.m;
    }
}
