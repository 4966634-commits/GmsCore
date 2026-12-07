package com.heytap.health.settings.watch.unbind;

import android.view.View;
import com.coui.appcompat.button.COUIButton;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;

/* loaded from: classes11.dex */
public class UnbindEsimFragment extends BaseFragment implements View.OnClickListener {
    public COUIButton n;
    public COUIButton o;
    public UnbindActivity p;

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getLayout() {
        return R$layout.settings_fragment_unbind_sim;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(View view) {
        this.p = (UnbindActivity) getActivity();
        this.n = (COUIButton) g0(R$id.sim_reserve_bt);
        this.o = (COUIButton) g0(R$id.sim_delete_bt);
        this.n.setOnClickListener(this);
        this.o.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.p == null) {
            return;
        }
        int id = view.getId();
        if (id == R$id.sim_reserve_bt) {
            this.p.Ca();
        } else if (id == R$id.sim_delete_bt) {
            this.p.ua();
        }
    }
}
