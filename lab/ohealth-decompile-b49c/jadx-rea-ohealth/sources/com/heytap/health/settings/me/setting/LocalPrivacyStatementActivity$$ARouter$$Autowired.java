package com.heytap.health.settings.me.setting;

import android.content.Intent;
import android.os.Bundle;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.alibaba.android.arouter.facade.service.SerializationService;
import com.alibaba.android.arouter.facade.template.ISyringe;
import com.oplus.aiunit.vision.u1;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"com/heytap/health/settings/me/setting/LocalPrivacyStatementActivity$$ARouter$$Autowired", "Lcom/alibaba/android/arouter/facade/template/ISyringe;", "<init>", "()V", "serializationService", "Lcom/alibaba/android/arouter/facade/service/SerializationService;", "inject", "", TypedValues.AttributesType.S_TARGET, "", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class LocalPrivacyStatementActivity$$ARouter$$Autowired implements ISyringe {
    public static final int $stable = 8;

    @Nullable
    private SerializationService serializationService;

    @Override // com.alibaba.android.arouter.facade.template.ISyringe
    public void inject(@Nullable Object target) {
        Bundle extras;
        String string;
        Bundle extras2;
        this.serializationService = (SerializationService) u1.c().g(SerializationService.class);
        LocalPrivacyStatementActivity localPrivacyStatementActivity = target instanceof LocalPrivacyStatementActivity ? (LocalPrivacyStatementActivity) target : null;
        if (localPrivacyStatementActivity == null) {
            throw new IllegalStateException("The target that needs to be injected must be LocalPrivacyStatementActivity, please check your code!");
        }
        Intent intent = localPrivacyStatementActivity.getIntent();
        if (intent != null && (extras2 = intent.getExtras()) != null) {
            localPrivacyStatementActivity.i = extras2.getInt("statement_type_extra", localPrivacyStatementActivity.i);
        }
        Intent intent2 = localPrivacyStatementActivity.getIntent();
        if (intent2 == null || (extras = intent2.getExtras()) == null || !extras.containsKey("country_code_extra") || (string = extras.getString("country_code_extra")) == null) {
            return;
        }
        localPrivacyStatementActivity.j = string;
    }
}
