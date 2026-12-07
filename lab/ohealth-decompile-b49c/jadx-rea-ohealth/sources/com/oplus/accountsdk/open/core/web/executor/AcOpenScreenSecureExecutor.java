package com.oplus.accountsdk.open.core.web.executor;

import android.app.Dialog;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.Keep;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.heytap.webview.extension.jsapi.a;
import com.oplus.aiunit.vision.bt9;
import com.oplus.aiunit.vision.fg0;
import com.oplus.aiunit.vision.js9;
import com.oplus.aiunit.vision.lm;
import com.oplus.aiunit.vision.ls9;
import com.oplus.aiunit.vision.mia;
import com.oplus.aiunit.vision.ug0;
import com.platform.account.webview.constant.Constants;
import com.platform.account.webview.executor.base.BaseJsApiExecutor;

@mia(method = Constants.JsbConstants.METHOD_FORBID_SCREENSHOT, product = Constants.JsbConstants.PRODUCT_VIP)
@Keep
/* loaded from: classes11.dex */
public class AcOpenScreenSecureExecutor extends BaseJsApiExecutor {
    private static final int FLAG_SECURE = 8192;
    private static final String TAG = "ScreenSecureExecutor";

    private static void applySecureToDialogFragments(FragmentManager fragmentManager, boolean z) {
        if (fragmentManager == null) {
            return;
        }
        for (Fragment fragment : fragmentManager.getFragments()) {
            if (fragment != null) {
                Window dialogWindowFromFragment = getDialogWindowFromFragment(fragment);
                if (dialogWindowFromFragment != null) {
                    applySecureToWindow(dialogWindowFromFragment, z);
                }
                applySecureToDialogFragments(fragment.getChildFragmentManager(), z);
            }
        }
    }

    private static void applySecureToWindow(Window window, boolean z) {
        if (window == null) {
            return;
        }
        try {
            if (z) {
                window.addFlags(8192);
                WindowManager.LayoutParams attributes = window.getAttributes();
                if (attributes != null) {
                    attributes.flags = 8192 | attributes.flags;
                    window.setAttributes(attributes);
                    return;
                }
                return;
            }
            window.clearFlags(8192);
            WindowManager.LayoutParams attributes2 = window.getAttributes();
            if (attributes2 != null) {
                attributes2.flags &= -8193;
                window.setAttributes(attributes2);
            }
        } catch (Throwable th) {
            lm.c(TAG, "applySecureToWindow error: " + th.getMessage());
        }
    }

    private static Window getDialogWindowFromFragment(Fragment fragment) {
        if (fragment instanceof DialogFragment) {
            DialogFragment dialogFragment = (DialogFragment) fragment;
            if (dialogFragment.getDialog() != null && dialogFragment.getDialog().getWindow() != null) {
                return dialogFragment.getDialog().getWindow();
            }
        }
        try {
            Object objInvoke = fragment.getClass().getMethod("getDialog", null).invoke(fragment, null);
            if (objInvoke != null && (objInvoke instanceof Dialog)) {
                Window window = ((Dialog) objInvoke).getWindow();
                if (window != null) {
                    return window;
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    private static boolean isDebug(ls9 ls9Var) {
        if (!(ls9Var instanceof bt9)) {
            lm.c(TAG, "fragment is not instance of IModule, do not intercept");
            return false;
        }
        String mBusinessModule = ((bt9) ls9Var).getMBusinessModule();
        if (ug0.a(mBusinessModule) != null) {
            return ug0.a(mBusinessModule).isDebug();
        }
        lm.c(TAG, "appConfig is null, do not intercept");
        return false;
    }

    @Override // com.platform.account.webview.executor.base.BaseJsApiExecutor
    public void handleJsApi(ls9 ls9Var, a aVar, js9 js9Var) {
        if (isDebug(ls9Var) || fg0.d(ls9Var.getActivity()).booleanValue()) {
            lm.c(TAG, "skip secure flag because app is debug");
            invokeSuccess(js9Var);
            return;
        }
        boolean zB = aVar.b("isForbid", false);
        FragmentActivity activity = ls9Var.getActivity();
        if (activity == null) {
            lm.c(TAG, "activity is null, cannot set FLAG_SECURE");
            invokeSuccess(js9Var);
        } else {
            applySecureToWindow(activity.getWindow(), zB);
            applySecureToDialogFragments(activity.getSupportFragmentManager(), zB);
            invokeSuccess(js9Var);
        }
    }
}
