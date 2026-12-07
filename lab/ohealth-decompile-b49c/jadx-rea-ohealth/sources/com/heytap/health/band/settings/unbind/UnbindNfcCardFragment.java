package com.heytap.health.band.settings.unbind;

import android.view.View;
import com.coui.appcompat.button.COUIButton;
import com.heytap.health.band.R$id;
import com.heytap.health.band.R$layout;
import com.heytap.health.base.base.BaseFragment;

/* loaded from: classes8.dex */
public class UnbindNfcCardFragment extends BaseFragment implements View.OnClickListener {
    public COUIButton n;
    public COUIButton o;
    public COUIButton p;
    public UnbindActivity q;

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getLayout() {
        return R$layout.band_settings_fragment_unbind_nfc;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(View view) {
        this.q = (UnbindActivity) getActivity();
        this.n = (COUIButton) g0(R$id.reserve_bt);
        this.o = (COUIButton) g0(R$id.delete_bt);
        this.p = (COUIButton) g0(R$id.migrate_bt);
        this.n.setOnClickListener(this);
        UnbindActivity unbindActivity = this.q;
        if (unbindActivity != null) {
            if (unbindActivity.wa()) {
                this.p.setVisibility(0);
                this.p.setOnClickListener(this);
            }
            if (this.q.va()) {
                this.o.setVisibility(0);
                this.o.setOnClickListener(this);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.q == null) {
            return;
        }
        int id = view.getId();
        if (id == R$id.reserve_bt) {
            this.q.Da();
        } else if (id == R$id.delete_bt) {
            this.q.sa();
        } else if (id == R$id.migrate_bt) {
            this.q.Ca();
        }
    }
}
