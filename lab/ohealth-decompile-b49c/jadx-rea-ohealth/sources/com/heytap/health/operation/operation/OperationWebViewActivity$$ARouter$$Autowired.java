package com.heytap.health.operation.operation;

import android.content.Intent;
import android.os.Bundle;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.alibaba.android.arouter.facade.service.SerializationService;
import com.alibaba.android.arouter.facade.template.ISyringe;
import com.oplus.aiunit.vision.u1;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"com/heytap/health/operation/operation/OperationWebViewActivity$$ARouter$$Autowired", "Lcom/alibaba/android/arouter/facade/template/ISyringe;", "<init>", "()V", "serializationService", "Lcom/alibaba/android/arouter/facade/service/SerializationService;", "inject", "", TypedValues.AttributesType.S_TARGET, "", "operation_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class OperationWebViewActivity$$ARouter$$Autowired implements ISyringe {

    @Nullable
    private SerializationService serializationService;

    @Override // com.alibaba.android.arouter.facade.template.ISyringe
    public void inject(@Nullable Object target) {
        Bundle extras;
        String string;
        Bundle extras2;
        String string2;
        Bundle extras3;
        String string3;
        Bundle extras4;
        String string4;
        this.serializationService = (SerializationService) u1.c().g(SerializationService.class);
        OperationWebViewActivity operationWebViewActivity = target instanceof OperationWebViewActivity ? (OperationWebViewActivity) target : null;
        if (operationWebViewActivity == null) {
            throw new IllegalStateException("The target that needs to be injected must be OperationWebViewActivity, please check your code!");
        }
        Intent intent = operationWebViewActivity.getIntent();
        if (intent != null && (extras4 = intent.getExtras()) != null && extras4.containsKey("actCode") && (string4 = extras4.getString("actCode")) != null) {
            operationWebViewActivity.k = string4;
        }
        Intent intent2 = operationWebViewActivity.getIntent();
        if (intent2 != null && (extras3 = intent2.getExtras()) != null && extras3.containsKey("parentActCode") && (string3 = extras3.getString("parentActCode")) != null) {
            operationWebViewActivity.l = string3;
        }
        Intent intent3 = operationWebViewActivity.getIntent();
        if (intent3 != null && (extras2 = intent3.getExtras()) != null && extras2.containsKey("jumpUrl") && (string2 = extras2.getString("jumpUrl")) != null) {
            operationWebViewActivity.m = string2;
        }
        Intent intent4 = operationWebViewActivity.getIntent();
        if (intent4 == null || (extras = intent4.getExtras()) == null || !extras.containsKey("actType") || (string = extras.getString("actType")) == null) {
            return;
        }
        operationWebViewActivity.n = string;
    }
}
