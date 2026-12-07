package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import com.oplus.accountsdk.base.common.net.data.AcSdkNetResponse;
import com.oplus.accountsdk.open.core.constants.AcOpenResponseEnum;
import com.platform.account.third.api.ThirdOauthType;
import com.platform.account.third.api.data.AuthorizedBean;
import com.platform.account.third.api.data.ThirdOauthResponse;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes11.dex */
public class xe {
    public boolean b(Context context) {
        return t9n.a(context).d().contains(ThirdOauthType.GG);
    }

    public void c(FragmentActivity fragmentActivity, @NonNull final oo9<AuthorizedBean> oo9Var) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        jx9 jx9VarB = t9n.a(fragmentActivity).b(ThirdOauthType.GG);
        if (jx9VarB != null) {
            jx9VarB.reqOauth(fragmentActivity, new xo2() { // from class: com.oplus.aiunit.vision.we
                @Override // com.oplus.aiunit.vision.xo2
                public final void a(ThirdOauthResponse thirdOauthResponse) {
                    oo9Var.a(AcSdkNetResponse.createSuccess((AuthorizedBean) thirdOauthResponse.getData()));
                }
            });
        } else {
            AcOpenResponseEnum acOpenResponseEnum = AcOpenResponseEnum.THIRD_AUTH_GG_PROVIDER_ERROR;
            oo9Var.a(AcSdkNetResponse.createError(acOpenResponseEnum.getCode(), acOpenResponseEnum.getRemark(), ""));
        }
    }

    public void d(FragmentActivity fragmentActivity, @NonNull oo9<AuthorizedBean> oo9Var) {
    }
}
