package com.heytap.health.base.router;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.alibaba.android.arouter.facade.template.IProvider;
import java.util.HashMap;

/* loaded from: classes8.dex */
public interface UserInfoService extends IProvider {
    MutableLiveData<HashMap<String, Object>> p3(Context context);
}
