package com.coui.appcompat.preference;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.preference.ListPreferenceDialogFragmentCompat;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.uiutil.AnimLevel;
import com.oplus.aiunit.vision.sd2;
import com.oplus.aiunit.vision.uxn;
import com.oplus.aiunit.vision.x53;
import com.support.dialog.R$id;
import com.support.dialog.R$layout;
import com.support.dialog.R$style;
import com.support.preference.R$string;

/* loaded from: classes9.dex */
public class COUIListPreferenceDialogFragment extends ListPreferenceDialogFragmentCompat {
    public CharSequence i;
    public CharSequence j;
    public CharSequence[] k;
    public CharSequence[] l;
    public CharSequence[] m;
    public COUIAlertDialogBuilder n;
    public COUIListPreference p;
    public int o = -1;
    public boolean q = true;
    public boolean r = false;
    public AnimLevel s = uxn.a;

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

    public class b implements DialogInterface.OnClickListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            COUIListPreferenceDialogFragment.this.o = i;
            COUIListPreferenceDialogFragment.this.onClick(dialogInterface, -1);
            dialogInterface.dismiss();
        }
    }

    public static COUIListPreferenceDialogFragment h0(String str) {
        COUIListPreferenceDialogFragment cOUIListPreferenceDialogFragment = new COUIListPreferenceDialogFragment();
        Bundle bundle = new Bundle(1);
        bundle.putString("key", str);
        cOUIListPreferenceDialogFragment.setArguments(bundle);
        return cOUIListPreferenceDialogFragment;
    }

    public final void i0() {
        int i = this.o;
        if (i >= 0) {
            CharSequence[] charSequenceArr = this.l;
            if (i < charSequenceArr.length) {
                String string = charSequenceArr[i].toString();
                if (getPreference() != null) {
                    COUIListPreference cOUIListPreference = (COUIListPreference) getPreference();
                    if (cOUIListPreference.callChangeListener(string)) {
                        cOUIListPreference.setValue(string);
                    }
                }
            }
        }
    }

    @Override // androidx.preference.ListPreferenceDialogFragmentCompat, androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null && getPreference() == null) {
            this.o = bundle.getInt("COUIListPreferenceDialogFragment.index", -1);
            this.i = bundle.getString("COUIListPreferenceDialogFragment.title");
            this.j = bundle.getString("COUIListPreferenceDialogFragment.message");
            this.k = bundle.getCharSequenceArray("ListPreferenceDialogFragment.entries");
            this.l = bundle.getCharSequenceArray("ListPreferenceDialogFragment.entryValues");
            this.m = bundle.getCharSequenceArray("COUListPreferenceDialogFragment.summarys");
            this.q = bundle.getBoolean("ListPreferenceDialogFragment.SAVE_STATE_FOLLOWHAND");
            this.r = bundle.getBoolean("ListPreferenceDialogFragment.SAVE_STATE_BLUR_BACKGROUND");
            this.s = AnimLevel.valueOf(bundle.getInt("ListPreferenceDialogFragment.SAVE_STATE_BLUR_ANIM_LAVEL", uxn.a.getIntValue()));
            sd2.c("COUIListDialogFragment", "OnCreate, mPreference == null");
            return;
        }
        COUIListPreference cOUIListPreference = (COUIListPreference) getPreference();
        this.p = cOUIListPreference;
        if (cOUIListPreference.getEntries() == null || this.p.getEntryValues() == null) {
            throw new IllegalStateException("ListPreference requires an entries array and an entryValues array.");
        }
        this.i = this.p.getDialogTitle();
        this.j = this.p.getDialogMessage();
        this.m = this.p.l();
        COUIListPreference cOUIListPreference2 = this.p;
        this.o = cOUIListPreference2.findIndexOfValue(cOUIListPreference2.getValue());
        this.k = this.p.getEntries();
        this.l = this.p.getEntryValues();
        this.q = this.p.n();
        this.r = this.p.m();
        this.s = this.p.i();
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment
    @NonNull
    public Dialog onCreateDialog(Bundle bundle) {
        boolean[] zArr;
        int i;
        CharSequence[] charSequenceArr = this.k;
        View viewK = null;
        if (charSequenceArr == null || (i = this.o) < 0 || i >= charSequenceArr.length) {
            zArr = null;
        } else {
            boolean[] zArr2 = new boolean[charSequenceArr.length];
            zArr2[i] = true;
            zArr = zArr2;
        }
        COUIAlertDialogBuilder adapter = new COUIAlertDialogBuilder(requireContext(), R$style.COUIAlertDialog_BottomAssignment).setTitle(this.i).setMessage(this.j).setNegativeButton(R$string.dialog_cancel, null).I(this.r, this.s).setAdapter(new a(getContext(), R$layout.coui_select_dialog_singlechoice, this.k, this.m, zArr, false), new b());
        this.n = adapter;
        if (!this.q) {
            return adapter.create();
        }
        Point point = new Point();
        COUIListPreference cOUIListPreference = this.p;
        if (cOUIListPreference != null) {
            viewK = cOUIListPreference.k();
            point = this.p.j();
        }
        return viewK == null ? this.n.create() : this.n.h(viewK, point);
    }

    @Override // androidx.preference.ListPreferenceDialogFragmentCompat, androidx.preference.PreferenceDialogFragmentCompat
    public void onDialogClosed(boolean z) {
        if (!z || this.k == null) {
            return;
        }
        i0();
    }

    @Override // androidx.preference.ListPreferenceDialogFragmentCompat, androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("COUIListPreferenceDialogFragment.index", this.o);
        CharSequence charSequence = this.i;
        if (charSequence != null) {
            bundle.putString("COUIListPreferenceDialogFragment.title", String.valueOf(charSequence));
        }
        CharSequence charSequence2 = this.j;
        if (charSequence2 != null) {
            bundle.putString("COUIListPreferenceDialogFragment.message", String.valueOf(charSequence2));
        }
        bundle.putCharSequenceArray("COUListPreferenceDialogFragment.summarys", this.m);
        bundle.putBoolean("ListPreferenceDialogFragment.SAVE_STATE_FOLLOWHAND", this.q);
        bundle.putBoolean("ListPreferenceDialogFragment.SAVE_STATE_BLUR_BACKGROUND", this.r);
        bundle.putInt("ListPreferenceDialogFragment.SAVE_STATE_BLUR_ANIM_LAVEL", this.s.getIntValue());
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() throws Resources.NotFoundException {
        super.onStart();
        if (getPreference() == null) {
            dismiss();
            return;
        }
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = this.n;
        if (cOUIAlertDialogBuilder != null) {
            cOUIAlertDialogBuilder.k0();
        }
    }
}
