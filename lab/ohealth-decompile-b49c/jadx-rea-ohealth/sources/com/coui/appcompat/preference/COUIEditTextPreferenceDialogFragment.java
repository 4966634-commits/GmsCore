package com.coui.appcompat.preference;

import android.R;
import android.annotation.SuppressLint;
import android.app.Dialog;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.FragmentActivity;
import androidx.preference.DialogPreference;
import androidx.preference.EditTextPreferenceDialogFragmentCompat;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.edittext.COUIEditText;
import com.coui.appcompat.uiutil.AnimLevel;
import com.oplus.aiunit.vision.uxn;
import com.support.dialog.R$style;

/* loaded from: classes9.dex */
public class COUIEditTextPreferenceDialogFragment extends EditTextPreferenceDialogFragmentCompat {
    public COUIEditText i;
    public boolean j = false;
    public AnimLevel k = uxn.a;

    public class a implements TextWatcher {
        public final /* synthetic */ AlertDialog i;
        public final /* synthetic */ boolean j;

        public a(AlertDialog alertDialog, boolean z) {
            this.i = alertDialog;
            this.j = z;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            Button button = this.i.getButton(-1);
            if (button == null || this.j) {
                return;
            }
            button.setEnabled(!TextUtils.isEmpty(editable));
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public static COUIEditTextPreferenceDialogFragment h0(String str) {
        COUIEditTextPreferenceDialogFragment cOUIEditTextPreferenceDialogFragment = new COUIEditTextPreferenceDialogFragment();
        Bundle bundle = new Bundle(1);
        bundle.putString("key", str);
        cOUIEditTextPreferenceDialogFragment.setArguments(bundle);
        return cOUIEditTextPreferenceDialogFragment;
    }

    public final COUIAlertDialogBuilder g0() {
        return new COUIAlertDialogBuilder(requireContext(), R$style.COUIAlertDialog_BottomAssignment).setTitle(getPreference().getDialogTitle()).setMessage(getPreference().getDialogMessage()).setPositiveButton(getPreference().getPositiveButtonText(), this).setNegativeButton(getPreference().getNegativeButtonText(), this);
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment
    @NonNull
    @SuppressLint({"LongLogTag"})
    public Dialog onCreateDialog(Bundle bundle) {
        COUIEditTextPreference cOUIEditTextPreference;
        FragmentActivity activity = getActivity();
        COUIAlertDialogBuilder cOUIAlertDialogBuilderG0 = g0();
        View viewOnCreateDialogView = onCreateDialogView(activity);
        if (viewOnCreateDialogView == null) {
            Log.d("COUIEditTextPreferenceDialogFragment", "COUIEditTextPreferenceDialogFragment  contentView == null ");
            return cOUIAlertDialogBuilderG0.create();
        }
        this.i = (COUIEditText) viewOnCreateDialogView.findViewById(R.id.edit);
        onBindDialogView(viewOnCreateDialogView);
        cOUIAlertDialogBuilderG0.setView(viewOnCreateDialogView);
        if (getPreference() != null) {
            onBindDialogView(viewOnCreateDialogView);
        }
        onPrepareDialogBuilder(cOUIAlertDialogBuilderG0);
        DialogPreference preference = getPreference();
        if (preference == null || !(preference instanceof COUIEditTextPreference)) {
            cOUIEditTextPreference = null;
        } else {
            cOUIEditTextPreference = (COUIEditTextPreference) preference;
            this.j = cOUIEditTextPreference.j();
            this.k = cOUIEditTextPreference.i();
        }
        AlertDialog alertDialogCreate = cOUIAlertDialogBuilderG0.I(this.j, this.k).create();
        this.i.addTextChangedListener(new a(alertDialogCreate, cOUIEditTextPreference != null ? cOUIEditTextPreference.k() : false));
        return alertDialogCreate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        COUIEditText cOUIEditText = this.i;
        if (cOUIEditText != null) {
            cOUIEditText.setFocusable(true);
            this.i.requestFocus();
            if (getDialog() != null) {
                getDialog().getWindow().setSoftInputMode(5);
            }
        }
    }

    @Override // androidx.preference.EditTextPreferenceDialogFragmentCompat, androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        COUIEditText cOUIEditText = this.i;
        if (cOUIEditText != null) {
            bundle.putCharSequence("EditTextPreferenceDialogFragment.text", cOUIEditText.getText());
            bundle.putBoolean("ListPreferenceDialogFragment.SAVE_STATE_BLUR_BACKGROUND", this.j);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (getPreference() == null) {
            dismiss();
        }
    }
}
