package com.heytap.health.operation.medal.viewmodel;

import android.content.Intent;
import android.text.TextUtils;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.operation.medal.MedalUploadSaveManager;
import com.heytap.health.operations.bean.MedalListBean;
import com.oplus.aiunit.vision.dxg;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes10.dex */
public class MedalDetailsViewModel extends BaseViewModel {
    public List<MedalListBean> j = new ArrayList();

    public List<MedalListBean> o(Intent intent) {
        this.j.clear();
        MedalListBean medalListBeanH = (MedalListBean) intent.getSerializableExtra("singleMedal");
        if (medalListBeanH == null && !TextUtils.isEmpty(intent.getStringExtra("code"))) {
            medalListBeanH = MedalUploadSaveManager.e().h(intent.getStringExtra("code"));
        }
        if (medalListBeanH != null) {
            MedalListBean medalListBeanH2 = MedalUploadSaveManager.e().h(medalListBeanH.getCode());
            if (medalListBeanH2 != null) {
                medalListBeanH.setFlag(medalListBeanH2.getFlag());
                medalListBeanH.setVideoLoaclUri(medalListBeanH2.getVideoLoaclUri());
                medalListBeanH.setVideoUrl(medalListBeanH2.getVideoUrl());
                medalListBeanH.setSort(medalListBeanH2.getSort());
                medalListBeanH.setDisplay(medalListBeanH2.getDisplay());
                medalListBeanH.setRecordDuration(medalListBeanH.getRecordDuration() == 0 ? medalListBeanH2.getRecordDuration() : medalListBeanH.getRecordDuration());
                medalListBeanH.setBreakRecordTimes(medalListBeanH.getBreakRecordTimes() == 0 ? medalListBeanH2.getBreakRecordTimes() : medalListBeanH.getBreakRecordTimes());
                medalListBeanH.setRemark(TextUtils.isEmpty(medalListBeanH.getRemark()) ? medalListBeanH2.getRemark() : medalListBeanH.getRemark());
            }
            if (medalListBeanH2 != null && medalListBeanH2.getGetResult() != 1 && medalListBeanH.getGetResult() == 1) {
                medalListBeanH2.setGetResult(1);
                medalListBeanH2.setAckStatus(1);
                medalListBeanH2.setAcquisitionDate(medalListBeanH.getAcquisitionDate());
            }
            this.j.add(medalListBeanH);
        } else {
            ArrayList arrayList = (ArrayList) intent.getSerializableExtra("MedalDetailList");
            if (arrayList != null) {
                this.j.addAll(arrayList);
            }
        }
        return this.j;
    }

    public void p(Intent intent) {
        String stringExtra = intent.getStringExtra("biEventType");
        if (TextUtils.isEmpty(stringExtra) || this.j.size() <= 0 || this.j.get(0) == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("medalId", this.j.get(0).getCode());
        map.put("type", stringExtra);
        dxg.g("30101", map);
    }
}
