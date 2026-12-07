package com.heytap.health.settings.watch.unbind;

import android.view.View;
import com.coui.appcompat.button.COUIButton;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes11.dex */
public class UnbindNfcCardFragment extends BaseFragment implements View.OnClickListener {
    public COUIButton n;
    public COUIButton o;
    public COUIButton p;
    public UnbindActivity q;

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getLayout() {
        return R$layout.settings_fragment_unbind_nfc;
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
            if (unbindActivity.za()) {
                this.p.setVisibility(0);
                this.p.setOnClickListener(this);
            }
            if (this.q.ya()) {
                this.o.setVisibility(0);
                this.o.setOnClickListener(this);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        if (this.q == null) {
            return;
        }
        int id = view.getId();
        if (id == R$id.reserve_bt) {
            this.q.Da();
        } else if (id == R$id.delete_bt) {
            this.q.va();
        } else if (id == R$id.migrate_bt) {
            this.q.Ba();
        }
    }
}
