package com.heytap.health.account;

import android.app.Activity;
import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.nm;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.xs9;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes8.dex */
public interface IAccount {

    public enum HealthBrand {
        ONEPLUS,
        OPPO,
        NONE
    }

    public interface a<T> {
        void a(T t);
    }

    public interface b {
        void onSuccess(String str);
    }

    String a();

    String f();

    void g(Activity activity);

    ocd<Integer> getAge();

    String getSsoid();

    void h();

    String i();

    boolean isLogin();

    void j(Activity activity);

    void k(Activity activity);

    void l(Activity activity, HealthBrand healthBrand);

    MutableLiveData<AccountUserInfo> m();

    String n();

    void o(Activity activity);

    void p();

    void q(b bVar);

    void r();

    void s();

    void t(xs9 xs9Var);

    String u();

    String v();

    void w(xs9 xs9Var);

    @NotNull
    HealthBrand x();

    String y();

    void z(Activity activity, String str, a<nm> aVar, boolean z);
}
