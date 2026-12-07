package com.heytap.health.watchpair.clause;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.heytap.health.device.ota.OTAAutoSettingService;
import com.heytap.health.watchpair.R$string;
import com.heytap.health.watchpair.clause.ClauseUiFragment;
import com.heytap.health.watchpair.setting.BaseOobeCompatActivity;
import com.oplus.aiunit.vision.ak3;
import com.oplus.aiunit.vision.e68;
import com.oplus.aiunit.vision.mb1;
import com.oplus.aiunit.vision.s73;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.xkd;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes2.dex */
public class ClauseActivity extends BaseOobeCompatActivity {
    public s73 z;

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    @NonNull
    public mb1 Sa() {
        return new e68(new Function0() { // from class: com.oplus.aiunit.vision.n73
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return new ClauseUiFragment();
            }
        }, "clause_content", new Function1() { // from class: com.oplus.aiunit.vision.o73
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.sb((ConstraintLayout.LayoutParams) obj);
            }
        });
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public void Ta(@Nullable Bundle bundle) {
        za(false);
        this.z = new s73(this);
        this.tvTitle.setText(getString(R$string.oobe_caluse_titlt_new, ""));
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public void Wa() {
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity, com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public boolean ob() {
        return false;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @androidx.annotation.Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 608) {
            xkd.x(this);
        }
    }

    @Override // com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        s73 s73Var = this.z;
        if (s73Var != null) {
            s73Var.f0();
        }
        super.onDestroy();
    }

    public final /* synthetic */ Unit sb(ConstraintLayout.LayoutParams layoutParams) {
        this.oobeLayoutView.setPrefContentLayoutParams(layoutParams);
        return Unit.INSTANCE;
    }

    public final /* synthetic */ Unit tb(Boolean bool) {
        if (bool.booleanValue()) {
            xkd.x(this);
        }
        return Unit.INSTANCE;
    }

    public void ub(boolean z) {
        this.z.u(true);
        if (z) {
            ((OTAAutoSettingService) u1.c().a("/deviceota/OTAAutoSettingServiceImpl").navigation()).Z1(this.k, true);
        }
        if (!((Boolean) ur5.d(this.k).a(new Function1() { // from class: com.oplus.aiunit.vision.p73
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((uv5) obj).N7());
            }
        })).booleanValue()) {
            xkd.x(this);
            return;
        }
        ak3 ak3Var = ak3.i;
        ak3Var.h();
        ak3Var.c(this.k, true, new Function1() { // from class: com.oplus.aiunit.vision.q73
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.tb((Boolean) obj);
            }
        });
    }

    public void vb(int i) {
        Intent intent = new Intent(this, (Class<?>) PrivacyActivity.class);
        intent.setFlags(335544320);
        intent.putExtra("ContentType", i);
        intent.putExtra("DeviceMac", this.k);
        startActivity(intent);
    }

    @Override // com.heytap.health.base.BaseOobeActivity
    public int ya() {
        return 20;
    }
}
