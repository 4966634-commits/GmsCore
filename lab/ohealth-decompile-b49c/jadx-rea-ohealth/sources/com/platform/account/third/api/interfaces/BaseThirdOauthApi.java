package com.platform.account.third.api.interfaces;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.oplus.aiunit.vision.e2b;
import com.oplus.aiunit.vision.jx9;
import com.oplus.aiunit.vision.t9n;
import com.oplus.aiunit.vision.xo2;
import com.platform.account.third.api.ThirdOauthType;
import com.platform.account.third.api.data.AuthorizedBean;
import com.platform.account.third.api.data.ThirdOauthResponse;

/* loaded from: classes12.dex */
public abstract class BaseThirdOauthApi implements jx9, LifecycleEventObserver {
    protected Context mContext;

    public BaseThirdOauthApi(Context context) {
        this.mContext = context;
    }

    public abstract ThirdOauthType getThirdType();

    public void onCallback(xo2<AuthorizedBean> xo2Var, ThirdOauthResponse<AuthorizedBean> thirdOauthResponse) {
        if (xo2Var == null) {
            e2b.a("third login callback is null");
        } else {
            xo2Var.a(thirdOauthResponse);
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(@NonNull LifecycleOwner lifecycleOwner, @NonNull Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            e2b.c("event = " + event);
            release();
            t9n.a(this.mContext).c(getThirdType());
        }
    }

    public void release() {
    }

    @Override // com.oplus.aiunit.vision.jx9
    public void reqOauth(FragmentActivity fragmentActivity, xo2<AuthorizedBean> xo2Var) {
        if (fragmentActivity != null) {
            fragmentActivity.getLifecycle().addObserver(this);
        }
    }

    public void resetCallback(FragmentActivity fragmentActivity, xo2<AuthorizedBean> xo2Var) {
        if (fragmentActivity != null) {
            fragmentActivity.getLifecycle().addObserver(this);
        }
    }

    public <T> void reqOauth(FragmentActivity fragmentActivity, T t, xo2<AuthorizedBean> xo2Var) {
        if (fragmentActivity != null) {
            fragmentActivity.getLifecycle().addObserver(this);
        }
    }
}
