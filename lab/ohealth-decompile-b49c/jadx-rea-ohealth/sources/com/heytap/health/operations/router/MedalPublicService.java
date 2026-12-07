package com.heytap.health.operations.router;

import androidx.lifecycle.LiveData;
import com.alibaba.android.arouter.facade.template.IProvider;
import com.heytap.databaseengine.model.TrackMetaData;
import com.heytap.health.operations.bean.MedalListBean;
import java.util.List;

/* loaded from: classes10.dex */
public interface MedalPublicService extends IProvider {
    void D(String str);

    LiveData<List<MedalListBean>> N();

    void S2();

    void T0(String str);

    void Y0();

    void h1();

    void n(TrackMetaData trackMetaData);

    void p2(boolean z);
}
