package com.oplus.aiunit.vision;

import androidx.lifecycle.MutableLiveData;
import com.heytap.health.daily.bean.DailyActivityDayBean;

/* loaded from: classes10.dex */
public final /* synthetic */ class fs4 implements a04 {
    public final /* synthetic */ MutableLiveData i;

    @Override // com.oplus.aiunit.vision.a04
    public final void accept(Object obj) {
        this.i.postValue((DailyActivityDayBean) obj);
    }
}
