package com.heytap.health.watchpair.setting.userinfo;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.annotation.Nullable;
import com.heytap.health.base.BaseOobeActivity;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.health.watchpair.R$id;
import com.heytap.health.watchpair.R$layout;
import com.heytap.health.watchpair.watchconnect.pair.view.HorizontalScaleView;
import com.oplus.aiunit.vision.d7o;
import com.oplus.aiunit.vision.f7o;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.pf1;
import com.oplus.aiunit.vision.r6o;
import com.oplus.aiunit.vision.wgd;

/* loaded from: classes2.dex */
public class WeightActivity extends BaseOobeActivity implements pf1 {
    public HorizontalScaleView n;
    public Button o;
    public int p = 60;
    public r6o q;

    public class a implements wgd {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.wgd
        public void a(int i) {
            gp4.a("WeightActivity", "onValueChanged  .value=" + i);
            WeightActivity.this.p = i;
        }
    }

    public class b implements View.OnClickListener {
        public final /* synthetic */ int i;

        public b(int i) {
            this.i = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            WeightActivity.this.q.y(WeightActivity.this.getApplicationContext(), this.i, WeightActivity.this.p);
            d7o.b();
            WeightActivity weightActivity = WeightActivity.this;
            d7o.i(weightActivity, weightActivity.k, weightActivity.l);
            WeightActivity.this.finish();
        }
    }

    public void Ga(r6o r6oVar) {
        this.q = r6oVar;
    }

    @Override // com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.activity_weight);
        za(true);
        int intExtra = getIntent().getIntExtra("oobe_height", FitnessProto$FitnessCmdId.CMD_BLOOD_SUGAR_DEVICE_STATE_BIG_CORE_VALUE);
        this.n = (HorizontalScaleView) findViewById(R$id.vertical_scale);
        this.o = (Button) findViewById(R$id.go_on_button);
        this.n.u(30, 200);
        this.n.setOnValueChangeListener(new a());
        Ga(new f7o());
        this.q.n();
        this.o.setOnClickListener(new b(intExtra));
    }
}
