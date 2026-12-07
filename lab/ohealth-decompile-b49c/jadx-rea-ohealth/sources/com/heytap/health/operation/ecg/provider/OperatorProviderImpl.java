package com.heytap.health.operation.ecg.provider;

import android.content.Context;
import androidx.core.util.Consumer;
import androidx.lifecycle.MutableLiveData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.databaseengine.model.ECGRecord;
import com.heytap.health.core.router.providers.IOperatorProvider;
import com.heytap.health.operation.ecg.ECGService;
import com.heytap.health.operation.ecg.provider.OperatorProviderImpl;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.lq6;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.udd;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

@Route(path = "/operation/IOperatorProvider")
/* loaded from: classes10.dex */
public class OperatorProviderImpl implements IOperatorProvider {
    public MutableLiveData<String> i = new MutableLiveData<>();

    public static /* synthetic */ udd R(Consumer consumer, Integer num) {
        ECGService.i = num.intValue();
        return lq6.b(consumer);
    }

    @Override // com.heytap.health.core.router.providers.IOperatorProvider
    public ocd<Pair<Boolean, Boolean>> H2(final Consumer<Map<Boolean, List<ECGRecord>>> consumer) {
        return bm.a().getAge().N(new g98() { // from class: com.oplus.aiunit.vision.cnd
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return OperatorProviderImpl.R(consumer, (Integer) obj);
            }
        });
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
    }
}
