package com.oplus.aiunit.vision;

import androidx.lifecycle.MutableLiveData;
import com.heytap.health.daily.bean.DailyActivityDetailBean;

/* loaded from: classes10.dex */
public final /* synthetic */ class gs4 implements a04 {
    public final /* synthetic */ MutableLiveData i;

    @Override // com.oplus.aiunit.vision.a04
    public final void accept(Object obj) {
        this.i.postValue((DailyActivityDetailBean) obj);
    }
}
