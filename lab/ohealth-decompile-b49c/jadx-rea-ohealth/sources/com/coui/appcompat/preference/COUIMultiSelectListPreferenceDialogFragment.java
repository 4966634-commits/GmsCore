package com.coui.appcompat.preference;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.preference.MultiSelectListPreferenceDialogFragmentCompat;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.uiutil.AnimLevel;
import com.oplus.aiunit.vision.sd2;
import com.oplus.aiunit.vision.uxn;
import com.oplus.aiunit.vision.x53;
import com.support.dialog.R$id;
import com.support.dialog.R$layout;
import com.support.dialog.R$style;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes9.dex */
public class COUIMultiSelectListPreferenceDialogFragment extends MultiSelectListPreferenceDialogFragmentCompat {
    public CharSequence i;
    public CharSequence j;
    public CharSequence[] k;
    public CharSequence[] l;
    public CharSequence[] m;
    public CharSequence n;
    public CharSequence o;
    public COUIAlertDialogBuilder p;
    public x53 q;
    public boolean[] r;
    public COUIMultiSelectListPreference s;
    public boolean t = true;
    public boolean u = false;
    public AnimLevel v = uxn.a;

    public class a extends x53 {
        public a(Context context, int i, CharSequence[] charSequenceArr, CharSequence[] charSequenceArr2, boolean[] zArr, boolean z) {
            super(context, i, charSequenceArr, charSequenceArr2, zArr, z);
        }

        @Override // com.oplus.aiunit.vision.x53, android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            View view2 = super.getView(i, view, viewGroup);
            View viewFindViewById = view2.findViewById(R$id.item_divider);
            int count = getCount();
            if (viewFindViewById != null) {
                if (count != 1 && i != count - 1) {
                    viewFindViewById.setVisibility(0);
                    return view2;
                }
                viewFindViewById.setVisibility(8);
            }
            return view2;
        }
    }

    public static COUIMultiSelectListPreferenceDialogFragment i0(String str) {
        COUIMultiSelectListPreferenceDialogFragment cOUIMultiSelectListPreferenceDialogFragment = new COUIMultiSelectListPreferenceDialogFragment();
        Bundle bundle = new Bundle(1);
        bundle.putString("key", str);
        cOUIMultiSelectListPreferenceDialogFragment.setArguments(bundle);
        return cOUIMultiSelectListPreferenceDialogFragment;
    }

    public final boolean[] g0(Set<String> set) {
        boolean[] zArr = new boolean[this.k.length];
        int i = 0;
        while (true) {
            CharSequence[] charSequenceArr = this.k;
            if (i >= charSequenceArr.length) {
                return zArr;
            }
            zArr[i] = set.contains(charSequenceArr[i].toString());
            i++;
        }
    }

    @NonNull
    public final Set<String> h0() {
        HashSet hashSet = new HashSet();
        boolean[] zArrG = this.q.g();
        for (int i = 0; i < zArrG.length; i++) {
            CharSequence[] charSequenceArr = this.l;
            if (i >= charSequenceArr.length) {
                break;
            }
            if (zArrG[i]) {
                hashSet.add(charSequenceArr[i].toString());
            }
        }
        return hashSet;
    }

    @Override // androidx.preference.MultiSelectListPreferenceDialogFragmentCompat, androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null && getPreference() == null) {
            this.i = bundle.getString("COUIMultiSelectListPreferenceDialogFragment.title");
            this.j = bundle.getString("COUIMultiSelectListPreferenceDialogFragment.message");
            this.k = bundle.getCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entries");
            this.l = bundle.getCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entryValues");
            this.m = bundle.getCharSequenceArray("COUIMultiSelectListPreferenceDialogFragment.summarys");
            this.n = bundle.getString("COUIMultiSelectListPreferenceDialogFragment.positiveButtonText");
            this.o = bundle.getString("COUIMultiSelectListPreferenceDialogFragment.negativeButtonTextitle");
            this.r = bundle.getBooleanArray("COUIMultiSelectListPreferenceDialogFragment.values");
            this.t = bundle.getBoolean("ListPreferenceDialogFragment.SAVE_STATE_FOLLOWHAND");
            this.u = bundle.getBoolean("ListPreferenceDialogFragment.SAVE_STATE_BLUR_BACKGROUND");
            this.v = AnimLevel.valueOf(bundle.getInt("ListPreferenceDialogFragment.SAVE_STATE_BLUR_ANIM_LAVEL", uxn.a.getIntValue()));
            sd2.c("COUIMultiDialogFragment", "OnCreate, mPreference == null");
            return;
        }
        COUIMultiSelectListPreference cOUIMultiSelectListPreference = (COUIMultiSelectListPreference) getPreference();
        this.s = cOUIMultiSelectListPreference;
        if (cOUIMultiSelectListPreference.getEntries() == null || this.s.getEntryValues() == null) {
            throw new IllegalStateException("MultiSelectListPreference requires an entries array and an entryValues array.");
        }
        this.i = this.s.getDialogTitle();
        this.j = this.s.getDialogMessage();
        this.k = this.s.getEntries();
        this.l = this.s.getEntryValues();
        this.m = this.s.l();
        this.n = this.s.getPositiveButtonText();
        this.o = this.s.getNegativeButtonText();
        this.r = g0(this.s.getValues());
        this.t = this.s.n();
        this.u = this.s.m();
        this.v = this.s.i();
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment
    @NonNull
    public Dialog onCreateDialog(Bundle bundle) {
        Point pointJ;
        View viewK;
        this.q = new a(getContext(), R$layout.coui_select_dialog_multichoice, this.k, this.m, this.r, true);
        Context context = getContext();
        Objects.requireNonNull(context);
        COUIAlertDialogBuilder cOUIAlertDialogBuilderI = new COUIAlertDialogBuilder(context, R$style.COUIAlertDialog_BottomAssignment).setTitle(this.i).setMessage(this.j).setAdapter(this.q, this).setPositiveButton(this.n, this).setNegativeButton(this.o, this).I(this.u, this.v);
        this.p = cOUIAlertDialogBuilderI;
        if (!this.t) {
            return cOUIAlertDialogBuilderI.create();
        }
        Point point = new Point();
        COUIMultiSelectListPreference cOUIMultiSelectListPreference = this.s;
        if (cOUIMultiSelectListPreference != null) {
            viewK = cOUIMultiSelectListPreference.k();
            pointJ = this.s.j();
        } else {
            pointJ = point;
            viewK = null;
        }
        return viewK == null ? this.p.create() : this.p.h(viewK, pointJ);
    }

    @Override // androidx.preference.MultiSelectListPreferenceDialogFragmentCompat, androidx.preference.PreferenceDialogFragmentCompat
    public void onDialogClosed(boolean z) {
        COUIMultiSelectListPreference cOUIMultiSelectListPreference;
        super.onDialogClosed(z);
        if (z) {
            Set<String> setH0 = h0();
            if (getPreference() == null || (cOUIMultiSelectListPreference = (COUIMultiSelectListPreference) getPreference()) == null || !cOUIMultiSelectListPreference.callChangeListener(setH0)) {
                return;
            }
            cOUIMultiSelectListPreference.setValues(setH0);
        }
    }

    @Override // androidx.preference.MultiSelectListPreferenceDialogFragmentCompat, androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBooleanArray("COUIMultiSelectListPreferenceDialogFragment.values", this.q.g());
        CharSequence charSequence = this.i;
        if (charSequence != null) {
            bundle.putString("COUIMultiSelectListPreferenceDialogFragment.title", String.valueOf(charSequence));
        }
        CharSequence charSequence2 = this.j;
        if (charSequence2 != null) {
            bundle.putString("COUIMultiSelectListPreferenceDialogFragment.message", String.valueOf(charSequence2));
        }
        bundle.putString("COUIMultiSelectListPreferenceDialogFragment.positiveButtonText", String.valueOf(this.n));
        bundle.putString("COUIMultiSelectListPreferenceDialogFragment.negativeButtonTextitle", String.valueOf(this.o));
        bundle.putCharSequenceArray("COUIMultiSelectListPreferenceDialogFragment.summarys", this.m);
        bundle.putBoolean("ListPreferenceDialogFragment.SAVE_STATE_FOLLOWHAND", this.t);
        bundle.putBoolean("ListPreferenceDialogFragment.SAVE_STATE_BLUR_BACKGROUND", this.u);
        bundle.putInt("ListPreferenceDialogFragment.SAVE_STATE_BLUR_ANIM_LAVEL", this.v.getIntValue());
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() throws Resources.NotFoundException {
        super.onStart();
        if (getPreference() == null) {
            dismiss();
            return;
        }
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = this.p;
        if (cOUIAlertDialogBuilder != null) {
            cOUIAlertDialogBuilder.k0();
        }
    }
}
