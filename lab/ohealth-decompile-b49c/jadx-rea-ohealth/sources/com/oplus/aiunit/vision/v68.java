package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.annotation.IdRes;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.heytap.health.base.base.BaseFragment;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes8.dex */
public class v68 {
    public static final int e = com.support.appcompat.R$anim.coui_open_slide_enter;
    public static final int f = com.support.appcompat.R$anim.coui_open_slide_exit;
    public final FragmentManager a;
    public String b;
    public Fragment c;
    public boolean d = false;

    public v68(FragmentManager fragmentManager) {
        this.a = fragmentManager;
    }

    public static boolean e(Fragment fragment) {
        return fragment.isVisible() && !fragment.isHidden() && fragment.getUserVisibleHint();
    }

    public final void a(@IdRes int i, Fragment fragment, String str) {
        if (fragment == null) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = this.a.beginTransaction();
        if (this.d) {
            int i2 = e;
            int i3 = f;
            fragmentTransactionBeginTransaction.setCustomAnimations(i2, i3, i2, i3);
        }
        fragmentTransactionBeginTransaction.add(i, fragment, str);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    public BaseFragment b(@IdRes int i, String str) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        f2b.c("FragmentsUtils", "getFragment():" + str);
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        BaseFragment baseFragmentC = c(str);
        if (baseFragmentC != null) {
            return baseFragmentC;
        }
        try {
            Object objNewInstance = jf8.a().getClassLoader().loadClass(str).getConstructor(null).newInstance(null);
            if (objNewInstance instanceof BaseFragment) {
                BaseFragment baseFragment = (BaseFragment) objNewInstance;
                a(i, baseFragment, str);
                return baseFragment;
            }
        } catch (Exception e2) {
            f2b.c("FragmentsUtils", "getFragment() Exception:" + e2.toString());
        }
        return null;
    }

    public BaseFragment c(String str) {
        Fragment fragmentFindFragmentByTag = this.a.findFragmentByTag(str);
        if (fragmentFindFragmentByTag instanceof BaseFragment) {
            return (BaseFragment) fragmentFindFragmentByTag;
        }
        return null;
    }

    public void d(Fragment fragment) {
        if (fragment == null) {
            f2b.o("FragmentsUtils", "hideFragment, fragment is null");
            return;
        }
        f2b.c("FragmentsUtils", "hideFragment():" + fragment.toString());
        FragmentTransaction fragmentTransactionBeginTransaction = this.a.beginTransaction();
        fragmentTransactionBeginTransaction.hide(fragment);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    public void f(Fragment fragment) {
        if (fragment == null) {
            return;
        }
        if (!TextUtils.equals(fragment.getTag(), this.b)) {
            d(c(this.b));
        }
        f2b.c("FragmentsUtils", "showFragment():" + fragment.toString());
        FragmentTransaction fragmentTransactionBeginTransaction = this.a.beginTransaction();
        fragmentTransactionBeginTransaction.show(fragment);
        this.b = fragment.getTag();
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    public void g(Fragment fragment, String str) {
        if (fragment == null) {
            return;
        }
        if (!TextUtils.equals(str, this.b)) {
            f2b.o("FragmentsUtils", "fragment tag is not match mCurrentTag");
            d(this.c);
        }
        f2b.c("FragmentsUtils", "showFragment():" + fragment.toString());
        FragmentTransaction fragmentTransactionBeginTransaction = this.a.beginTransaction();
        fragmentTransactionBeginTransaction.show(fragment);
        this.b = fragment.getTag();
        this.c = fragment;
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }
}
