package com.heytap.sporthealth.blib.basic.ui;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.heytap.health.base.R$string;
import com.heytap.health.ui.R$id;
import com.heytap.health.ui.R$layout;
import com.heytap.sporthealth.blib.basic.BasicViewModel;
import com.heytap.sporthealth.blib.basic.ParamVewModelFactory;
import com.heytap.sporthealth.blib.data.NetResult;
import com.heytap.sporthealth.blib.weiget.jlayout.MultiStateLayout;
import com.heytap.sporthealth.blib.weiget.jlayout.OnStateClickListener;
import com.oplus.aiunit.vision.iha;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.kq3;
import com.oplus.aiunit.vision.wrc;
import com.oplus.aiunit.vision.xt7;

/* loaded from: classes10.dex */
public abstract class BasicFragment<VM extends BasicViewModel<DA>, DA> extends LazyFragment implements OnStateClickListener {
    public MultiStateLayout l;
    public VM m;
    public Context n;
    public View o;
    public kq3 p = new kq3();
    public TextView q;

    private void B0(int i) {
        TextView textView = this.q;
        if (textView != null) {
            textView.setText(i);
            A0();
            return;
        }
        A0();
        TextView textView2 = (TextView) this.l.findViewById(R$id.fit_tv_error_desc);
        this.q = textView2;
        if (textView2 != null) {
            textView2.setText(i);
        }
    }

    public void A0() {
        MultiStateLayout multiStateLayout = this.l;
        if (multiStateLayout != null) {
            multiStateLayout.o();
        }
    }

    public void D0(NetResult<DA> netResult) {
        if (this.l != null) {
            iha.c(netResult.message);
            if (wrc.f(jf8.a())) {
                this.l.setErrorTips(xt7.f(R$string.lib_base_server_error));
                B0(R$string.lib_base_server_error_tips);
            } else {
                this.l.setErrorTips(xt7.f(R$string.lib_base_network_error));
                B0(R$string.lib_base_network_error_tips);
            }
        }
    }

    public void F0() {
        this.l.r();
    }

    @CallSuper
    public void G0(DA da) {
        this.l.s();
    }

    public ViewModelProvider.Factory H0() {
        if (I0()) {
            return new ParamVewModelFactory(r0());
        }
        return null;
    }

    public boolean I0() {
        return false;
    }

    @Override // com.heytap.sporthealth.blib.weiget.jlayout.OnStateClickListener
    public void L6() {
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.LazyFragment
    public void g0() {
        if (j0()) {
            if (this.m == null) {
                G0(null);
                return;
            }
            m0();
            if (I0() || p0()) {
                return;
            }
            t0();
        }
    }

    public void h0(NetResult<DA> netResult) {
        if (netResult.isSucceed()) {
            G0(netResult.body);
            return;
        }
        if (netResult.isShowLoading()) {
            F0();
        } else if (netResult.isEmpty()) {
            y0(netResult);
        } else {
            D0(netResult);
        }
    }

    public void i0(Bundle bundle) {
    }

    public boolean j0() {
        return true;
    }

    public void k0() {
        this.p.d();
    }

    public final <V extends View> V l0(@IdRes int i) {
        return (V) this.o.findViewById(i);
    }

    public void m0() {
        this.m.p().observe((LifecycleOwner) this.n, new Observer() { // from class: com.oplus.aiunit.vision.di1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.h0((NetResult) obj);
            }
        });
    }

    public abstract void n0();

    public void o0() {
    }

    @Override // com.heytap.sporthealth.blib.weiget.jlayout.OnStateClickListener
    public void o2(int i) {
        iha.a("onRetry：");
        t0();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        this.n = context;
        super.onAttach(context);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Context context;
        Bundle arguments = getArguments();
        if (arguments != null) {
            i0(arguments);
        }
        View viewInflate = layoutInflater.inflate(R$layout.fit_state_basic_layout, viewGroup, false);
        this.o = viewInflate;
        this.l = (MultiStateLayout) l0(R$id.mstate);
        Class<VM> clsS0 = s0();
        if (clsS0 != null && (context = this.n) != null && (context instanceof FragmentActivity)) {
            q0(clsS0);
        }
        View.inflate(getContext(), u0(), this.l);
        this.l.m(this);
        o0();
        n0();
        if (clsS0 == null) {
            G0(null);
        }
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        k0();
    }

    public boolean p0() {
        MultiStateLayout multiStateLayout = this.l;
        return multiStateLayout != null && multiStateLayout.j();
    }

    public void q0(Class<VM> cls) {
        if (w0()) {
            this.m = (VM) ViewModelProviders.of((FragmentActivity) this.n, H0()).get(cls);
        } else {
            this.m = (VM) ViewModelProviders.of(this, H0()).get(cls);
        }
    }

    public Object r0() {
        return null;
    }

    public abstract Class<VM> s0();

    public void t0() {
        VM vm = this.m;
        if (vm != null) {
            vm.s(r0());
        } else {
            G0(null);
        }
    }

    public abstract int u0();

    public boolean w0() {
        return false;
    }

    public void x0() {
        MultiStateLayout multiStateLayout = this.l;
        if (multiStateLayout != null) {
            multiStateLayout.n();
        }
    }

    public void y0(NetResult<DA> netResult) {
        if (this.l != null) {
            if (TextUtils.isEmpty(netResult.message)) {
                this.l.setEmptyTips(xt7.f(com.heytap.health.ui.R$string.fit_no_message));
            } else {
                this.l.setEmptyTips(netResult.message);
            }
            x0();
        }
    }
}
