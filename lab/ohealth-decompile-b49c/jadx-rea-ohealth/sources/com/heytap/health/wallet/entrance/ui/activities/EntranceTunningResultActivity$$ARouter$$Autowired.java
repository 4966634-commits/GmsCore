package com.heytap.health.wallet.entrance.ui.activities;

import android.content.Intent;
import android.os.Bundle;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.alibaba.android.arouter.facade.service.SerializationService;
import com.alibaba.android.arouter.facade.template.ISyringe;
import com.oplus.aiunit.vision.u1;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"com/heytap/health/wallet/entrance/ui/activities/EntranceTunningResultActivity$$ARouter$$Autowired", "Lcom/alibaba/android/arouter/facade/template/ISyringe;", "<init>", "()V", "serializationService", "Lcom/alibaba/android/arouter/facade/service/SerializationService;", "inject", "", TypedValues.AttributesType.S_TARGET, "", "walletmain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class EntranceTunningResultActivity$$ARouter$$Autowired implements ISyringe {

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
        Bundle extras5;
        this.serializationService = (SerializationService) u1.c().g(SerializationService.class);
        EntranceTunningResultActivity entranceTunningResultActivity = target instanceof EntranceTunningResultActivity ? (EntranceTunningResultActivity) target : null;
        if (entranceTunningResultActivity == null) {
            throw new IllegalStateException("The target that needs to be injected must be EntranceTunningResultActivity, please check your code!");
        }
        Intent intent = entranceTunningResultActivity.getIntent();
        if (intent != null && (extras5 = intent.getExtras()) != null && extras5.containsKey("TYPE")) {
            entranceTunningResultActivity.mTunningType = Integer.valueOf(extras5.getInt("TYPE"));
        }
        Intent intent2 = entranceTunningResultActivity.getIntent();
        if (intent2 != null && (extras4 = intent2.getExtras()) != null && extras4.containsKey("cardName") && (string4 = extras4.getString("cardName")) != null) {
            entranceTunningResultActivity.mCardName = string4;
        }
        Intent intent3 = entranceTunningResultActivity.getIntent();
        if (intent3 != null && (extras3 = intent3.getExtras()) != null && extras3.containsKey("appCode") && (string3 = extras3.getString("appCode")) != null) {
            entranceTunningResultActivity.mAppCode = string3;
        }
        Intent intent4 = entranceTunningResultActivity.getIntent();
        if (intent4 != null && (extras2 = intent4.getExtras()) != null && extras2.containsKey("aid") && (string2 = extras2.getString("aid")) != null) {
            entranceTunningResultActivity.mAid = string2;
        }
        Intent intent5 = entranceTunningResultActivity.getIntent();
        if (intent5 == null || (extras = intent5.getExtras()) == null || !extras.containsKey(TypedValues.TransitionType.S_FROM) || (string = extras.getString(TypedValues.TransitionType.S_FROM)) == null) {
            return;
        }
        entranceTunningResultActivity.mFrom = string;
    }
}
