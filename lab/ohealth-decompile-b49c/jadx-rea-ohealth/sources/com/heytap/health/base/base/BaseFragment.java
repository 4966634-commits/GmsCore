package com.heytap.health.base.base;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

/* loaded from: classes8.dex */
public abstract class BaseFragment extends Fragment implements BaseViewSizeControl {

    @Nullable
    @Deprecated
    public Context i;
    public View j;
    public boolean k;
    public boolean l;
    public boolean m;

    @Override // com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
    }

    public <T extends View> T g0(@IdRes int i) {
        return (T) this.j.findViewById(i);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View getView() {
        return super.getView();
    }

    public abstract int h0();

    public void i0(BaseFragment baseFragment, int i) {
        if (baseFragment == this) {
            j0(true);
            this.m = true;
        } else if (this.m) {
            j0(false);
            this.m = false;
        }
    }

    public abstract void initData();

    public abstract void initView(View view);

    public void j0(boolean z) {
    }

    public void k0() {
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.i = context;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.l = true;
        View view = this.j;
        if (view == null) {
            View viewInflate = layoutInflater.inflate(h0(), viewGroup, false);
            this.j = viewInflate;
            handleContentView(viewInflate);
        } else {
            ViewParent parent = view.getParent();
            if (parent != null) {
                ((ViewGroup) parent).removeView(this.j);
            }
        }
        return this.j;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.l = false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.i = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (!this.k) {
            initView(view);
            initData();
        }
        this.k = true;
    }
}
