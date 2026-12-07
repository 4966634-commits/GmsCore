package com.heytap.health.watchpair.setting.userinfo;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.annotation.Nullable;
import com.heytap.health.base.BaseOobeActivity;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.health.watchpair.R$id;
import com.heytap.health.watchpair.R$layout;
import com.heytap.health.watchpair.watchconnect.pair.view.VerticalScaleView;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.f7o;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.pf1;
import com.oplus.aiunit.vision.r6o;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.wgd;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class HeightActivity extends BaseOobeActivity implements pf1 {
    public VerticalScaleView n;
    public Button o;
    public String p = "HeightActivity";
    public int q = FitnessProto$FitnessCmdId.CMD_BLOOD_SUGAR_DEVICE_STATE_BIG_CORE_VALUE;
    public r6o r;

    public class a implements wgd {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.wgd
        public void a(int i) {
            gp4.a(HeightActivity.this.p, "onValueChanged  .value=" + i);
            HeightActivity.this.q = i;
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Intent intent = new Intent(HeightActivity.this, (Class<?>) WeightActivity.class);
            intent.addFlags(67108864);
            intent.addFlags(268435456);
            intent.putExtra("oobe_height", HeightActivity.this.q);
            HeightActivity.this.startActivity(intent);
            HeightActivity.this.finish();
        }
    }

    public void Ha(r6o r6oVar) {
        this.r = r6oVar;
    }

    @Override // com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.activity_height);
        za(true);
        this.n = (VerticalScaleView) findViewById(R$id.vertical_scale);
        this.o = (Button) findViewById(R$id.go_on_button);
        this.n.u(60, 240);
        Ha(new f7o());
        this.n.setOnValueChangeListener(new a());
        this.o.setOnClickListener(new b());
        dxg.f(((Boolean) ur5.e(this.l).a(new Function1() { // from class: com.oplus.aiunit.vision.mb9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((DeviceModel) obj).F7());
            }
        })).booleanValue() ? "1000212" : "610143");
    }
}
