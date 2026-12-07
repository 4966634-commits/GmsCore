package com.heytap.health.base.base;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.v68;
import java.util.List;

/* loaded from: classes8.dex */
public abstract class BaseReportFragment extends BaseFragment {
    public boolean n = true;
    public long o = 0;
    public boolean p;
    public Fragment q;

    @Override // com.heytap.health.base.base.BaseFragment
    public void j0(boolean z) {
        super.j0(z);
        l0(!z);
    }

    public final void l0(boolean z) {
        if (this.n == z) {
            return;
        }
        try {
            this.n = z;
            if (isAdded()) {
                List<Fragment> fragments = getChildFragmentManager().getFragments();
                if (fragments.isEmpty()) {
                    m0(false);
                    if (this.n) {
                        return;
                    }
                    this.o = System.currentTimeMillis();
                    return;
                }
                for (Fragment fragment : fragments) {
                    if (!this.n) {
                        Fragment fragment2 = this.q;
                        if (fragment2 != null) {
                            fragment2.setUserVisibleHint(true);
                            this.q = null;
                        }
                    } else if (v68.e(fragment)) {
                        fragment.setUserVisibleHint(false);
                        this.q = fragment;
                    }
                }
            }
        } catch (Exception e) {
            f2b.g("NearxTrackUtil", Log.getStackTraceString(e));
        }
    }

    public final void m0(boolean z) {
        if (this.p || this.n) {
            return;
        }
        getChildFragmentManager().getFragments().isEmpty();
    }

    @Override // com.heytap.health.base.base.BaseFragment, androidx.fragment.app.Fragment
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (z) {
            l0(z);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (!isAdded() || this.n) {
            return;
        }
        m0(true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (this.n) {
            return;
        }
        this.o = System.currentTimeMillis();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    @Override // com.heytap.health.base.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.o = System.currentTimeMillis();
    }

    @Override // androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        l0(!z);
    }
}
