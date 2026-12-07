package com.oplus.accountsdk.open.core.web.fragment;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.coui.appcompat.panel.COUIPanelContentLayout;
import com.coui.appcompat.panel.COUIPanelFragment;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.R$attr;
import com.oplus.accountsdk.open.core.web.fragment.AcOpenOAuthPanelFragment;
import com.oplus.aiunit.vision.zb2;
import com.platform.account.webview.fragment.BaseWebViewFragment;
import org.json.JSONException;

@Keep
/* loaded from: classes11.dex */
public class AcOpenOAuthPanelFragment extends COUIPanelFragment {
    private static final String TAG = "AcOpenOAuthPanelFragment";
    private BaseWebViewFragment mFragment;

    public class a implements View.OnTouchListener {
        public a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    public static /* synthetic */ boolean g0(AcOpenOAuthPanelFragment acOpenOAuthPanelFragment, DialogInterface dialogInterface, int i, KeyEvent keyEvent) throws JSONException {
        acOpenOAuthPanelFragment.getClass();
        if (i != 4 || keyEvent == null || keyEvent.getAction() != 1) {
            return false;
        }
        acOpenOAuthPanelFragment.mFragment.checkWebViewBack();
        return true;
    }

    private void loadWebViewFragment() {
        this.mFragment = new AcOpenWebViewFragment();
        this.mFragment.setArguments(getArguments());
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        try {
            fragmentTransactionBeginTransaction.replace(getContentResId(), this.mFragment).addToBackStack(null);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } catch (Exception e) {
            AcLogUtil.e(TAG, "loadWebViewFragment exception: " + e.getMessage());
        }
    }

    private void setNavColor() {
        COUIBottomSheetDialogFragment parentDialogFragment = getParentDialogFragment();
        if (parentDialogFragment != null) {
            Dialog dialog = parentDialogFragment.getDialog();
            if (dialog instanceof COUIBottomSheetDialog) {
                COUIBottomSheetDialog cOUIBottomSheetDialog = (COUIBottomSheetDialog) dialog;
                int iA = zb2.a(requireContext(), R$attr.couiColorSurfaceWithCard);
                cOUIBottomSheetDialog.setNavColor(iA);
                cOUIBottomSheetDialog.setPanelBackgroundTintColor(iA);
            }
        }
    }

    private void setOutSideViewOnTouchListener() {
        setDialogOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.oplus.aiunit.vision.zf
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return AcOpenOAuthPanelFragment.g0(this.i, dialogInterface, i, keyEvent);
            }
        });
        setOutSideViewOnTouchListener(new a());
    }

    private void setupPanelAppearance() {
        COUIPanelContentLayout draggableLinearLayout = getDraggableLinearLayout();
        if (draggableLinearLayout != null) {
            draggableLinearLayout.getDragView().setVisibility(8);
            draggableLinearLayout.getBtnBarLayout().setVisibility(8);
        }
    }

    @Nullable
    public COUIBottomSheetDialogFragment getParentDialogFragment() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof COUIBottomSheetDialogFragment) {
            return (COUIBottomSheetDialogFragment) parentFragment;
        }
        return null;
    }

    @Override // com.coui.appcompat.panel.COUIPanelFragment
    public void initView(View view) {
        super.initView(view);
        setupPanelAppearance();
        loadWebViewFragment();
        setOutSideViewOnTouchListener();
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        setNavColor();
    }

    @Override // com.coui.appcompat.panel.COUIPanelFragment
    public void onShow(Boolean bool) {
        setNavColor();
    }
}
