package com.heytap.health.core.provider.auth.struct;

import androidx.annotation.Keep;
import com.heytap.health.core.provider.auth.struct.AuthCallerBody;
import java.util.ArrayList;
import java.util.List;

@Keep
/* loaded from: classes10.dex */
public class PushAuthCallerListParas {
    private String clientId;
    private List<String> scope = new ArrayList();

    public PushAuthCallerListParas(AuthCallerBody authCallerBody) {
        this.clientId = authCallerBody.getClientId();
        for (AuthCallerBody.ScopeBean scopeBean : authCallerBody.getScope()) {
            if (scopeBean.isSelected()) {
                this.scope.add(scopeBean.getCode());
            }
        }
    }
}
