package com.heytap.health.core.router.providers;

import androidx.core.util.Consumer;
import com.alibaba.android.arouter.facade.template.IProvider;
import com.heytap.databaseengine.model.ECGRecord;
import com.oplus.aiunit.vision.ocd;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* loaded from: classes10.dex */
public interface IOperatorProvider extends IProvider {
    ocd<Pair<Boolean, Boolean>> H2(Consumer<Map<Boolean, List<ECGRecord>>> consumer);
}
