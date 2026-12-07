package com.coui.appcompat.preference;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.AbsListView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatDialog;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.preference.ListPreferenceDialogFragmentCompat;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.material.appbar.AppBarLayout;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import com.oplus.aiunit.vision.cc2;
import com.oplus.aiunit.vision.sa2;
import com.oplus.aiunit.vision.th2;
import com.support.appcompat.R$drawable;
import com.support.dialog.R$style;
import com.support.preference.R$bool;
import com.support.preference.R$dimen;
import com.support.preference.R$id;
import com.support.preference.R$layout;

/* loaded from: classes9.dex */
public class COUIActivityDialogFragment extends ListPreferenceDialogFragmentCompat {
    public AppCompatDialog i;
    public int j;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            COUIActivityDialogFragment.this.i.dismiss();
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ AppBarLayout i;
        public final /* synthetic */ ListView j;

        public b(AppBarLayout appBarLayout, ListView listView) {
            this.i = appBarLayout;
            this.j = listView;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (COUIActivityDialogFragment.this.isAdded()) {
                int measuredHeight = this.i.getMeasuredHeight() + COUIActivityDialogFragment.this.getResources().getDimensionPixelSize(R$dimen.support_preference_listview_margin_top);
                View view = new View(this.i.getContext());
                view.setVisibility(4);
                view.setLayoutParams(new AbsListView.LayoutParams(-1, measuredHeight));
                this.j.addHeaderView(view);
            }
        }
    }

    public class c extends d {
        public final /* synthetic */ ListView i;
        public final /* synthetic */ AppCompatDialog j;

        public class a implements View.OnClickListener {
            public final /* synthetic */ int i;

            public a(int i) {
                this.i = i;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                COUIActivityDialogFragment.this.j = this.i;
                COUIActivityDialogFragment.this.onClick(null, -1);
                c.this.j.dismiss();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, int i, int i2, CharSequence[] charSequenceArr, ListView listView, AppCompatDialog appCompatDialog) {
            super(context, i, i2, charSequenceArr);
            this.i = listView;
            this.j = appCompatDialog;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            View view2 = super.getView(i, view, viewGroup);
            if (i == COUIActivityDialogFragment.this.j) {
                ListView listView = this.i;
                listView.setItemChecked(listView.getHeaderViewsCount() + i, true);
            }
            View viewFindViewById = view2.findViewById(R$id.item_divider);
            int count = getCount();
            if (viewFindViewById != null) {
                if (count == 1 || i == count - 1) {
                    viewFindViewById.setVisibility(8);
                } else {
                    viewFindViewById.setVisibility(0);
                }
            }
            view2.setOnClickListener(new a(i));
            sa2.d(view2, sa2.a(COUIActivityDialogFragment.this.k0().getEntries().length, i));
            return view2;
        }
    }

    public static class d extends ArrayAdapter<CharSequence> {
        public d(Context context, int i, int i2, CharSequence[] charSequenceArr) {
            super(context, i, i2, charSequenceArr);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
            return true;
        }
    }

    public static int l0(Context context) {
        int identifier = context.getApplicationContext().getResources().getIdentifier("status_bar_height", ResourcesUtil.ResourceType.DIMEN, "android");
        if (identifier <= 0) {
            return -1;
        }
        try {
            return context.getApplicationContext().getResources().getDimensionPixelSize(identifier);
        } catch (Exception unused) {
            return -1;
        }
    }

    public static COUIActivityDialogFragment n0(String str) {
        COUIActivityDialogFragment cOUIActivityDialogFragment = new COUIActivityDialogFragment();
        Bundle bundle = new Bundle(1);
        bundle.putString("key", str);
        cOUIActivityDialogFragment.setArguments(bundle);
        return cOUIActivityDialogFragment;
    }

    public final COUIActivityDialogPreference k0() {
        return (COUIActivityDialogPreference) getPreference();
    }

    public final View m0(Context context) {
        int iL0 = l0(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, iL0));
        return imageView;
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment
    @NonNull
    public Dialog onCreateDialog(Bundle bundle) throws Resources.NotFoundException {
        AppCompatDialog appCompatDialog = new AppCompatDialog(getActivity(), R$style.Theme_COUI_ActivityDialog) { // from class: com.coui.appcompat.preference.COUIActivityDialogFragment.1
            @Override // android.app.Dialog, android.view.Window.Callback
            public boolean onMenuItemSelected(int i, MenuItem menuItem) {
                if (menuItem.getItemId() != 16908332) {
                    return super.onMenuItemSelected(i, menuItem);
                }
                dismiss();
                return true;
            }
        };
        this.i = appCompatDialog;
        if (appCompatDialog.getWindow() != null) {
            Window window = appCompatDialog.getWindow();
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(1024);
            window.setStatusBarColor(0);
            int systemUiVisibility = decorView.getSystemUiVisibility();
            int iC = th2.c();
            boolean z = getResources().getBoolean(R$bool.list_status_white_enabled);
            if (iC >= 6 || iC == 0) {
                window.addFlags(Integer.MIN_VALUE);
                decorView.setSystemUiVisibility(cc2.a(appCompatDialog.getContext()) ? systemUiVisibility & (-8209) : !z ? systemUiVisibility | 8192 : systemUiVisibility | 256);
            }
        }
        View viewInflate = LayoutInflater.from(getActivity()).inflate(R$layout.coui_preference_listview, (ViewGroup) null);
        COUIToolbar cOUIToolbar = (COUIToolbar) viewInflate.findViewById(R$id.toolbar);
        cOUIToolbar.setNavigationIcon(ContextCompat.getDrawable(cOUIToolbar.getContext(), R$drawable.coui_back_arrow));
        cOUIToolbar.setNavigationOnClickListener(new a());
        AppBarLayout appBarLayout = (AppBarLayout) viewInflate.findViewById(R$id.abl);
        ListView listView = (ListView) viewInflate.findViewById(R$id.coui_preference_listview);
        View viewFindViewById = viewInflate.findViewById(R$id.divider_line);
        if (getResources().getBoolean(R$bool.is_dialog_preference_immersive)) {
            viewFindViewById.setVisibility(8);
        }
        ViewCompat.setNestedScrollingEnabled(listView, true);
        View viewM0 = m0(appBarLayout.getContext());
        appBarLayout.addView(viewM0, 0, viewM0.getLayoutParams());
        appBarLayout.post(new b(appBarLayout, listView));
        if (k0() != null) {
            this.j = k0().findIndexOfValue(k0().getValue());
            cOUIToolbar.setTitle(k0().getDialogTitle());
            listView.setAdapter((ListAdapter) new c(getActivity(), R$layout.coui_preference_listview_item, R$id.checkedtextview, k0().getEntries(), listView, appCompatDialog));
        }
        listView.setChoiceMode(1);
        appCompatDialog.setContentView(viewInflate);
        return appCompatDialog;
    }

    @Override // androidx.preference.ListPreferenceDialogFragmentCompat, androidx.preference.PreferenceDialogFragmentCompat
    public void onDialogClosed(boolean z) {
        COUIActivityDialogPreference cOUIActivityDialogPreferenceK0 = k0();
        if (!z || this.j < 0) {
            return;
        }
        String string = k0().getEntryValues()[this.j].toString();
        if (cOUIActivityDialogPreferenceK0.callChangeListener(string)) {
            cOUIActivityDialogPreferenceK0.setValue(string);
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
