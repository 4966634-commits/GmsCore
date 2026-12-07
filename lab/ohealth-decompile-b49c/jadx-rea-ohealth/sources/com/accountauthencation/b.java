package com.accountauthencation;

import android.text.TextUtils;
import com.heytap.accountsdk.authencation.UCAuthencationResponse;
import com.heytap.accountsdk.authencation.bean.AuthType$Response;
import com.heytap.accountsdk.authencation.inner.UCAuthContainerActivity;
import com.oplus.aiunit.vision.bo2;
import com.oplus.aiunit.vision.f1h;
import com.oplus.aiunit.vision.yo2;
import com.platform.usercenter.basic.core.mvvm.CoreResponse;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public class b implements yo2<CoreResponse<AuthType$Response>> {
    public final /* synthetic */ UCAuthContainerActivity a;

    public b(UCAuthContainerActivity uCAuthContainerActivity) {
        this.a = uCAuthContainerActivity;
    }

    @Override // com.oplus.aiunit.vision.yo2
    public void onFailure(@NotNull bo2<CoreResponse<AuthType$Response>> bo2Var, @NotNull Throwable th) {
        UCAuthencationResponse.sendErrorResult(this.a.a, UCAuthencationResponse.UCAuthencationError.AUTHENCATION_ERROR_NETWORK, bo2Var.request().url().encodedPath() + ":" + th.getMessage());
        this.a.finish();
    }

    @Override // com.oplus.aiunit.vision.yo2
    public void onResponse(@NotNull bo2<CoreResponse<AuthType$Response>> bo2Var, @NotNull f1h<CoreResponse<AuthType$Response>> f1hVar) {
        this.a.a();
        if (f1hVar.a() == null) {
            UCAuthencationResponse.sendErrorResult(this.a.a, UCAuthencationResponse.UCAuthencationError.AUTHENCATION_ERROR_NETWORK, "auth type response is null");
            this.a.finish();
            return;
        }
        CoreResponse<AuthType$Response> coreResponseA = f1hVar.a();
        if (!coreResponseA.success) {
            CoreResponse.ErrorResp errorResp = coreResponseA.error;
            if (errorResp == null) {
                UCAuthencationResponse.sendErrorResult(this.a.a, UCAuthencationResponse.UCAuthencationError.AUTHENCATION_ERROR_NETWORK, "auth mask user response is null");
                this.a.finish();
                return;
            } else {
                UCAuthencationResponse.sendErrorResult(this.a.a, UCAuthencationResponse.UCAuthencationError.AUTHENCATION_ERROR_PARAM_INVALIDATE, String.format("%s[%s]", errorResp.message, Integer.valueOf(errorResp.code)));
                this.a.finish();
                return;
            }
        }
        UCAuthContainerActivity uCAuthContainerActivity = this.a;
        String str = ((AuthType$Response) coreResponseA.data).processToken;
        uCAuthContainerActivity.c = str;
        if (TextUtils.isEmpty(str)) {
            UCAuthencationResponse.sendErrorResult(this.a.a, UCAuthencationResponse.UCAuthencationError.AUTHENCATION_ERROR_PARAM_INVALIDATE, "processToken empty error");
            this.a.finish();
        } else if (TextUtils.isEmpty(((AuthType$Response) coreResponseA.data).authType)) {
            UCAuthencationResponse.sendErrorResult(this.a.a, UCAuthencationResponse.UCAuthencationError.AUTHENCATION_ERROR_PARAM_INVALIDATE, "authTypeList empty error");
            this.a.finish();
        } else if (TextUtils.equals(((AuthType$Response) coreResponseA.data).authType, "PASSWORD")) {
            UCAuthContainerActivity.b(this.a);
        } else {
            UCAuthencationResponse.sendErrorResult(this.a.a, UCAuthencationResponse.UCAuthencationError.AUTHENCATION_ERROR_AUTHTYPE_INVALIDATE, "only support password way");
            this.a.finish();
        }
    }
}
