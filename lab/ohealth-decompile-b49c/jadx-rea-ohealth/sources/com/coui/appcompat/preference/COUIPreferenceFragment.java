package com.coui.appcompat.preference;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import androidx.preference.PreferenceFragmentCompat;
import androidx.preference.PreferenceScreen;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.cc2;
import com.support.preference.R$layout;

/* loaded from: classes9.dex */
public class COUIPreferenceFragment extends PreferenceFragmentCompat {
    public COUIPreferenceItemDecoration i;
    public boolean j = true;

    @Override // androidx.preference.PreferenceFragmentCompat
    public void onCreatePreferences(Bundle bundle, String str) {
    }

    @Override // androidx.preference.PreferenceFragmentCompat
    public RecyclerView onCreateRecyclerView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        COUIRecyclerView cOUIRecyclerView = (COUIRecyclerView) layoutInflater.inflate(R$layout.coui_preference_recyclerview, viewGroup, false);
        cOUIRecyclerView.setEnablePointerDownAction(false);
        cOUIRecyclerView.setLayoutManager(onCreateLayoutManager());
        cc2.c(cOUIRecyclerView, false);
        return cOUIRecyclerView;
    }

    @Override // androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        setDivider(null);
        setDividerHeight(0);
        return viewOnCreateView;
    }

    @Override // androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public void onDestroyView() {
        COUIPreferenceItemDecoration cOUIPreferenceItemDecoration = this.i;
        if (cOUIPreferenceItemDecoration != null) {
            cOUIPreferenceItemDecoration.b();
        }
        super.onDestroyView();
    }

    @Override // androidx.preference.PreferenceFragmentCompat, androidx.preference.PreferenceManager.OnDisplayPreferenceDialogListener
    public void onDisplayPreferenceDialog(Preference preference) {
        DialogFragment dialogFragmentH0;
        if (getFragmentManager().findFragmentByTag("androidx.preference.PreferenceFragment.DIALOG") != null) {
            return;
        }
        if (preference instanceof COUIActivityDialogPreference) {
            dialogFragmentH0 = COUIActivityDialogFragment.n0(preference.getKey());
        } else if (preference instanceof COUIEditTextPreference) {
            dialogFragmentH0 = COUIEditTextPreferenceDialogFragment.h0(preference.getKey());
        } else if (preference instanceof COUIMultiSelectListPreference) {
            dialogFragmentH0 = COUIMultiSelectListPreferenceDialogFragment.i0(preference.getKey());
        } else {
            if (!(preference instanceof ListPreference)) {
                super.onDisplayPreferenceDialog(preference);
                return;
            }
            dialogFragmentH0 = COUIListPreferenceDialogFragment.h0(preference.getKey());
        }
        dialogFragmentH0.setTargetFragment(this, 0);
        dialogFragmentH0.show(getFragmentManager(), "androidx.preference.PreferenceFragment.DIALOG");
    }

    @Override // androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (getListView() == null || this.i == null || !this.j) {
            return;
        }
        getListView().removeItemDecoration(this.i);
        if (this.i.a() == null) {
            this.i = new COUIPreferenceItemDecoration(getContext(), getPreferenceScreen());
        }
        getListView().addItemDecoration(this.i);
    }

    @Override // androidx.preference.PreferenceFragmentCompat
    public void setPreferenceScreen(PreferenceScreen preferenceScreen) {
        if (preferenceScreen == getPreferenceScreen()) {
            return;
        }
        super.setPreferenceScreen(preferenceScreen);
        if (this.i != null && getListView() != null) {
            getListView().removeItemDecoration(this.i);
        }
        this.i = new COUIPreferenceItemDecoration(getContext(), preferenceScreen);
        if (getListView() == null || !this.j) {
            return;
        }
        getListView().addItemDecoration(this.i);
    }
}
