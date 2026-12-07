package com.heytap.health.operation.ui.home;

import android.view.View;
import android.widget.Button;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.step.StepService;
import com.heytap.health.operation.R$id;
import com.heytap.health.operation.R$layout;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.u1;

/* loaded from: classes10.dex */
public class OperationFragment extends BaseFragment implements View.OnClickListener {
    public static final String q = "com.heytap.health.operation.ui.home.OperationFragment";
    public Button n;
    public Button o;
    public StepService p = (StepService) u1.c().a("/sports/step").navigation();

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getLayout() {
        return R$layout.operation_fragment_operation;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        u1.c().e(this);
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(View view) {
        Button button = (Button) g0(R$id.btn_jump);
        this.n = button;
        button.setOnClickListener(this);
        Button button2 = (Button) g0(R$id.btn_invoke);
        this.o = button2;
        button2.setOnClickListener(this);
    }

    public final void l0() {
        f2b.c(q, "current step = " + this.p.getStep());
    }

    public final void m0() {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R$id.btn_jump) {
            m0();
        } else if (view.getId() == R$id.btn_invoke) {
            l0();
        }
    }
}
