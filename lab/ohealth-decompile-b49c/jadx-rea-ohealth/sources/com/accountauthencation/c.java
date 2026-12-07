package com.accountauthencation;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.heytap.accountsdk.authencation.R;
import com.heytap.accountsdk.authencation.UCAuthencationResponse;
import com.heytap.accountsdk.authencation.inner.IUCAuthencationCallback;
import com.heytap.nearx.uikit.widget.NearEditText;
import com.heytap.nearx.uikit.widget.dialog.AlertDialog;
import com.heytap.nearx.uikit.widget.dialog.NearAlertDialog;
import com.platform.usercenter.tools.algorithm.MD5Util;
import com.platform.usercenter.tools.device.UCDeviceInfoUtil;
import com.platform.usercenter.tools.log.UCLogUtil;
import com.platform.usercenter.tools.ui.Views;

/* loaded from: classes9.dex */
public class c extends DialogFragment {
    public IUCAuthencationCallback a;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            c.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://muc.heytap.com/resetpassword/problems.html?homeUrl=https%3A%2F%2Fid.oppo.com%2Findex.html&region=" + UCDeviceInfoUtil.getCurRegion())));
        }
    }

    public class b implements View.OnClickListener {
        public b(c cVar) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UCLogUtil.i("UCAuthPwdFragment", "dialog content click");
        }
    }

    /* renamed from: com.accountauthencation.c$c, reason: collision with other inner class name */
    public class DialogInterfaceOnClickListenerC0146c implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC0146c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            c.this.a.onAuthFail(UCAuthencationResponse.UCAuthencationError.AUTHENCATION_ERROR_CANCLE, "cancle auth password dialog");
            dialogInterface.dismiss();
        }
    }

    public class d implements DialogInterface.OnShowListener {
        public final /* synthetic */ NearEditText a;

        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String strTrim = d.this.a.getText().toString().trim();
                if (TextUtils.isEmpty(strTrim)) {
                    Toast.makeText(c.this.getContext(), R.string.dialog_check_pwd_empty_error, 0).show();
                } else {
                    c.this.a.onAuthStart(MD5Util.md5Hex(strTrim), "PASSWORD");
                    c.this.getDialog().dismiss();
                }
            }
        }

        public d(NearEditText nearEditText) {
            this.a = nearEditText;
        }

        @Override // android.content.DialogInterface.OnShowListener
        public void onShow(DialogInterface dialogInterface) {
            Button button = c.this.getDialog().getButton(-1);
            if (button == null) {
                return;
            }
            button.setOnClickListener(new a());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.a = (IUCAuthencationCallback) activity;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        super.onCancel(dialogInterface);
        this.a.onAuthFail(UCAuthencationResponse.UCAuthencationError.AUTHENCATION_ERROR_CANCLE, "cancel auth password dialog");
    }

    @Override // androidx.fragment.app.DialogFragment
    @NonNull
    public Dialog onCreateDialog(@Nullable Bundle bundle) {
        View viewInflate = View.inflate(getContext(), R.layout.widget_authencation_password, null);
        Views.setViewClickListener(viewInflate, R.id.tv_forget_password, new a());
        Views.setViewClickListener(viewInflate, R.id.dialog_root, new b(this));
        NearEditText nearEditTextFindViewById = Views.findViewById(viewInflate, R.id.et_input_box);
        TextView textView = (TextView) Views.findViewById(viewInflate, R.id.tv_tip);
        String string = getArguments().getString("EXTRA_TIPS");
        String string2 = getArguments().getString("EXTRA_ACCOUNTNAME");
        textView.setText(TextUtils.isEmpty(string) ? getString(R.string.uc_tips_validate_password_message, string2) : String.format(string, string2));
        NearAlertDialog.Builder builder = new NearAlertDialog.Builder(getContext());
        builder.setTitle(R.string.uc_verification_tile).setView(viewInflate).setNegativeButton(R.string.uc_cancel, new DialogInterfaceOnClickListenerC0146c()).setPositiveButton(R.string.uc_validate, (DialogInterface.OnClickListener) null);
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setOnShowListener(new d(nearEditTextFindViewById));
        alertDialogCreate.setCanceledOnTouchOutside(false);
        return alertDialogCreate;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        ViewGroup viewGroup;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null || (viewGroup = (ViewGroup) window.findViewById(android.R.id.content)) == null) {
            return;
        }
        viewGroup.setOnClickListener(null);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        try {
            try {
                super.show(fragmentManager, str);
            } catch (Exception unused) {
            }
        } catch (IllegalStateException unused2) {
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(this, str);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }
}
