package com.heytap.health.base.permission;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import java.lang.ref.WeakReference;
import java.util.List;

/* loaded from: classes8.dex */
public class b {
    public WeakReference<FragmentManager> b;
    public final String a = "ResultFragment";
    public int c = 100;

    public interface a {
        void a(@NonNull List<String> list, @NonNull List<String> list2);
    }

    /* renamed from: com.heytap.health.base.permission.b$b, reason: collision with other inner class name */
    public interface InterfaceC0321b {
        void d(int i, int i2, Intent intent);
    }

    public interface c {
        void a(boolean z);
    }

    public b(FragmentManager fragmentManager) {
        this.b = new WeakReference<>(fragmentManager);
    }

    public static boolean a(Context context, String str) {
        return ContextCompat.checkSelfPermission(context, str) == 0;
    }

    public ResultFragment b(FragmentManager fragmentManager) {
        ResultFragment resultFragment = (ResultFragment) fragmentManager.findFragmentByTag("ResultFragment");
        if (resultFragment != null) {
            return resultFragment;
        }
        ResultFragment resultFragment2 = new ResultFragment();
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.add(resultFragment2, "ResultFragment");
        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        return resultFragment2;
    }

    public void c(String[] strArr, a aVar) {
        FragmentManager fragmentManager = this.b.get();
        if (fragmentManager != null) {
            b(fragmentManager).g0(strArr, this.c, aVar);
        }
    }

    public void d(Intent intent, int i, InterfaceC0321b interfaceC0321b) {
        FragmentManager fragmentManager = this.b.get();
        if (fragmentManager != null) {
            b(fragmentManager).h0(intent, i, interfaceC0321b);
        }
    }
}
