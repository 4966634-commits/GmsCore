package com.heytap.health.watchpair.watchconnect.pair.common.datacommon;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.watchpair.R$string;
import com.heytap.health.watchpair.manager.OobeHelper;
import com.heytap.health.watchpair.setting.BaseOobeCompatActivity;
import com.heytap.health.watchpair.watchconnect.pair.common.datacommon.WearUiFragment;
import com.oplus.aiunit.vision.d7o;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.e68;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.mb1;
import com.oplus.aiunit.vision.p1f;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.xkd;
import com.oplus.aiunit.vision.yim;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class HandSettingActivity extends BaseOobeCompatActivity {
    public int z = -1;
    public long A = 0;

    public class a extends OobeHelper.a {
        public a() {
        }

        @Override // com.heytap.health.watchpair.manager.OobeHelper.a
        public void e(@NonNull String str, @NonNull MessageEvent messageEvent) {
            HandSettingActivity.this.tb(p1f.i(messageEvent.getData()));
        }

        @Override // com.heytap.health.watchpair.manager.OobeHelper.a
        public void g(@NonNull Throwable th) {
            f2b.g("HandSettingA", "sendHand fail " + th.getMessage());
            HandSettingActivity.this.tb(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit ub(ConstraintLayout.LayoutParams layoutParams) {
        this.oobeLayoutView.setPrefContentLayoutParams(layoutParams);
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    @NonNull
    public mb1 Sa() {
        return new e68(new Function0() { // from class: com.oplus.aiunit.vision.ho8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return new WearUiFragment();
            }
        }, "hand_setting_content", new Function1() { // from class: com.oplus.aiunit.vision.io8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.ub((ConstraintLayout.LayoutParams) obj);
            }
        });
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public void Ta(@Nullable Bundle bundle) {
        this.tvTitle.setText(R$string.oobe_hand_setting_choose_tips);
        f2b.c("HandSettingA", "connectDevice: address=" + this.k);
        yim.b().e(this);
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

    public final void tb(boolean z) {
        f2b.c("HandSettingA", "handResult: resule=" + z + ",deviceModel=" + this.l);
        if (z) {
            if (((Boolean) ur5.e(this.l).a(new Function1() { // from class: com.oplus.aiunit.vision.ko8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(((DeviceModel) obj).F7());
                }
            })).booleanValue()) {
                hnh.l().z("k_hand_prefer", this.z);
            } else {
                dxg.f("610209");
            }
            xkd.C(this);
            d7o.j();
        }
    }

    public void vb(boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - this.A) < 1000) {
            f2b.o("HandSettingA", "already select hand");
            return;
        }
        this.A = jCurrentTimeMillis;
        if (((Boolean) ur5.e(this.l).a(new Function1() { // from class: com.oplus.aiunit.vision.jo8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((DeviceModel) obj).F7());
            }
        })).booleanValue()) {
            dxg.h("1000206", z ? "0" : "1");
        } else {
            dxg.h("610206", z ? "0" : "1");
        }
        wb(z);
    }

    public final void wb(boolean z) {
        this.z = !z ? 1 : 0;
        this.devicePageLayout.setCurrentPageType(DevicePageType.LOADING);
        OobeHelper.a.i(this.k, this.z, new a());
    }
}
