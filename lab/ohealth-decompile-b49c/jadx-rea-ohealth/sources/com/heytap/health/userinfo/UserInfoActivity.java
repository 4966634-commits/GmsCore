package com.heytap.health.userinfo;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.coui.appcompat.button.COUIButton;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.international.R;
import com.heytap.health.operations.router.MedalPublicService;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.health.ui.widget.listselector.BaseSelectPicker;
import com.oplus.aiunit.vision.bra;
import com.oplus.aiunit.vision.bt;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.e7o;
import com.oplus.aiunit.vision.g7o;
import com.oplus.aiunit.vision.s6o;
import com.oplus.aiunit.vision.t6o;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.ymd;
import io.reactivex.rxjava3.disposables.a;

/* loaded from: classes11.dex */
public class UserInfoActivity extends BaseActivity implements t6o {
    public s6o i;
    public COUIButton j;
    public BaseSelectPicker k;
    public BaseSelectPicker l;
    public BaseSelectPicker m;
    public BaseSelectPicker n;
    public View o;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void pa(View view) {
        this.i.V(this, this.k.getSelectedData(), this.l.getSelectedData());
        ((MedalPublicService) u1.c().a(ymd.a()).navigation()).h1();
        e7o.b();
        e7o.h(this);
        finish();
    }

    @Override // com.oplus.aiunit.vision.t6o
    public void V2(a aVar) {
        if (aVar != null) {
            aVar.dispose();
        }
        finish();
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        bt.j().i();
        this.i.V(this, 0, 0);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        setContentView(R.layout.app_activity_user_info);
        u1.c().e(this);
        g7o g7oVar = new g7o(this, this);
        this.i = g7oVar;
        g7oVar.n();
        qa();
        sa();
        COUIButton cOUIButton = (COUIButton) findViewById(R.id.finish);
        this.j = cOUIButton;
        cOUIButton.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.q6o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.pa(view);
            }
        });
        dxg.f("610143");
    }

    public final void qa() throws Resources.NotFoundException {
        this.m = (BaseSelectPicker) findViewById(R.id.height_title);
        this.m.setDisplayedValues(new String[]{getResources().getString(R.string.app_user_height)});
        BaseSelectPicker baseSelectPicker = (BaseSelectPicker) findViewById(R.id.height);
        this.k = baseSelectPicker;
        baseSelectPicker.initBasicDataInfo(this.mContext.getResources().getIntArray(R.array.lib_core_user_height_info_selector), getString(R.string.app_cm));
        this.k.setSelectedData(FitnessProto$FitnessCmdId.CMD_BLOOD_SUGAR_DEVICE_STATE_BIG_CORE_VALUE);
        this.k.showContextMenu();
        this.o = findViewById(R.id.rl_weight);
    }

    @Override // com.oplus.aiunit.vision.pf1
    /* renamed from: ra, reason: merged with bridge method [inline-methods] */
    public void setPresenter(s6o s6oVar) {
        this.i = s6oVar;
    }

    public final void sa() throws Resources.NotFoundException {
        this.n = (BaseSelectPicker) findViewById(R.id.weight_title);
        this.n.setDisplayedValues(new String[]{getResources().getString(R.string.app_user_width)});
        ta();
        BaseSelectPicker baseSelectPicker = (BaseSelectPicker) findViewById(R.id.weight);
        this.l = baseSelectPicker;
        baseSelectPicker.initBasicDataInfo(this.mContext.getResources().getIntArray(R.array.lib_core_user_weight_info_metric_for_selector), getString(R.string.app_kg));
        this.l.setSelectedData(60);
        this.l.showContextMenu();
    }

    public final void ta() {
        if (bra.k("my")) {
            ViewGroup.LayoutParams layoutParams = this.o.getLayoutParams();
            layoutParams.width = -1;
            this.o.setLayoutParams(layoutParams);
        }
    }
}
