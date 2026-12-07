package com.coui.appcompat.preference;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.material.appbar.AppBarLayout;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import com.oplus.aiunit.vision.cc2;
import com.support.appcompat.R$drawable;
import com.support.preference.R$id;
import com.support.preference.R$layout;
import com.support.toolbar.R$dimen;

/* loaded from: classes9.dex */
public abstract class COUIPreferenceWithAppbarFragment extends COUIPreferenceFragment {
    public int m;
    public RecyclerView k = null;
    public COUIToolbar l = null;
    public boolean n = false;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            FragmentActivity activity = COUIPreferenceWithAppbarFragment.this.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }

    public class b implements ViewTreeObserver.OnGlobalLayoutListener {
        public final /* synthetic */ AppBarLayout i;

        public b(AppBarLayout appBarLayout) {
            this.i = appBarLayout;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            RecyclerView.LayoutManager layoutManager = COUIPreferenceWithAppbarFragment.this.k.getLayoutManager();
            View viewFindViewByPosition = layoutManager == null ? null : layoutManager.findViewByPosition(0);
            if (viewFindViewByPosition != null) {
                int measuredHeight = this.i.getMeasuredHeight() - COUIPreferenceWithAppbarFragment.this.m;
                if (measuredHeight > 0) {
                    RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) viewFindViewByPosition.getLayoutParams();
                    ((ViewGroup.MarginLayoutParams) layoutParams).height = measuredHeight;
                    viewFindViewByPosition.setLayoutParams(layoutParams);
                }
                COUIPreferenceWithAppbarFragment.this.k.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        }
    }

    private int i0(Context context) {
        int identifier = context.getResources().getIdentifier("status_bar_height", ResourcesUtil.ResourceType.DIMEN, "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public COUIToolbar getToolbar() {
        return this.l;
    }

    public final View j0() {
        ImageView imageView = new ImageView(getActivity());
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, i0(imageView.getContext())));
        return imageView;
    }

    public abstract String k0();

    public boolean l0() {
        return false;
    }

    public boolean m0() {
        if (Build.VERSION.SDK_INT > 34) {
            return !this.n;
        }
        return true;
    }

    @Override // com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat
    public RecyclerView onCreateRecyclerView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        COUIRecyclerView cOUIRecyclerView = (COUIRecyclerView) layoutInflater.inflate(R$layout.coui_preference_percent_recyclerview, viewGroup, false);
        cOUIRecyclerView.setEnablePointerDownAction(false);
        cOUIRecyclerView.setLayoutManager(onCreateLayoutManager());
        cc2.c(cOUIRecyclerView, false);
        return cOUIRecyclerView;
    }

    @Override // com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (Build.VERSION.SDK_INT > 34 && viewGroup != null) {
            this.n = viewGroup.getFitsSystemWindows();
        }
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        COUIToolbar cOUIToolbar = (COUIToolbar) view.findViewById(R$id.toolbar);
        this.l = cOUIToolbar;
        if (cOUIToolbar == null) {
            return;
        }
        cOUIToolbar.setNavigationIcon(R$drawable.coui_back_arrow);
        this.l.setNavigationOnClickListener(new a());
        this.l.setTitle(k0());
        this.m = getResources().getDimensionPixelSize(R$dimen.toolbar_divider_height);
        AppBarLayout appBarLayout = (AppBarLayout) view.findViewById(R$id.appbar_layout);
        if (appBarLayout != null) {
            if (m0()) {
                View viewJ0 = j0();
                appBarLayout.addView(viewJ0, 0, viewJ0.getLayoutParams());
            }
            appBarLayout.setTouchscreenBlocksFocus(false);
        }
        RecyclerView listView = getListView();
        this.k = listView;
        if (listView != null) {
            ViewCompat.setNestedScrollingEnabled(listView, true);
            this.k.getViewTreeObserver().addOnGlobalLayoutListener(new b(appBarLayout));
        }
        if (getActivity() == null || l0()) {
            return;
        }
        getActivity().getWindow().setBackgroundDrawableResource(com.support.preference.R$drawable.coui_window_background_with_card_selector);
    }
}
