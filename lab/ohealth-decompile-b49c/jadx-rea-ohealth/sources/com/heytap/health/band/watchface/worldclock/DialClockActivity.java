package com.heytap.health.band.watchface.worldclock;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.band.R$id;
import com.heytap.health.band.R$layout;
import com.heytap.health.band.R$string;
import com.heytap.health.band.cities.CitiesActivity;
import com.heytap.health.band.cities.CityBean;
import com.heytap.health.band.utils.Bandsp;
import com.heytap.health.band.watchface.edit.EditWatchFacesActivity;
import com.heytap.health.base.R$color;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.view.dialog.AlertDismissDialog;
import com.heytap.health.base.view.processbuttonview.ProgressView;
import com.oplus.aiunit.vision.cto;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.ed7;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.inp;
import com.oplus.aiunit.vision.n11;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.r11;
import com.oplus.aiunit.vision.rdn;
import com.oplus.aiunit.vision.u11;
import com.oplus.aiunit.vision.v11;
import java.util.List;

/* loaded from: classes8.dex */
public class DialClockActivity extends BaseActivity {
    public ClockDialView i;
    public View j;
    public TextView k;
    public TextView l;
    public ProgressView m;
    public ImageView n;
    public int o;
    public CityBean p;
    public String q;
    public cto r;
    public r11 s = new a();

    public class a extends n11 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.n11, com.oplus.aiunit.vision.r11
        public void b(String str, List<cto> list) {
            DialClockActivity.this.m.f(ed7.c(R$string.band_dial_sync_finish), 100.0f);
            DialClockActivity.this.finish();
        }

        @Override // com.oplus.aiunit.vision.n11, com.oplus.aiunit.vision.r11
        public void f(String str, int i, int i2) {
            iin.e(v11.e(i2));
            DialClockActivity.this.m.setState(0);
            DialClockActivity.this.m.f(ed7.c(R$string.band_face_sync_fail), 0.0f);
        }

        @Override // com.oplus.aiunit.vision.n11, com.oplus.aiunit.vision.r11
        public void h(String str, int i, float f) {
            DialClockActivity.this.m.setState(1);
            DialClockActivity.this.m.f(ed7.c(R$string.band_dial_syncing), f);
        }
    }

    public class b implements Runnable {

        public class a implements v11.f {
            public a() {
            }

            @Override // com.oplus.aiunit.vision.v11.f
            public void a(String str) {
                DialClockActivity dialClockActivity = DialClockActivity.this;
                v11.t(dialClockActivity, str, dialClockActivity.n);
            }
        }

        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DialClockActivity dialClockActivity = DialClockActivity.this;
            v11.f(dialClockActivity, dialClockActivity.q, new a());
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (DialClockActivity.this.m.getState() != 1) {
                DialClockActivity.this.startActivityForResult(new Intent(((BaseActivity) DialClockActivity.this).mContext, (Class<?>) CitiesActivity.class), 100);
            }
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            dxg.f("1001320");
            DialClockActivity.this.o = 0;
            if (DialClockActivity.this.p == null || DialClockActivity.this.i.getTimeZoneObj() == null) {
                return;
            }
            String displayName = DialClockActivity.this.p.getDisplayName();
            int iD = rdn.d(DialClockActivity.this.i.getTimeZoneObj());
            String strN = v11.n();
            DialClockActivity.this.r = cto.h(strN, displayName, iD);
            if (!u11.v(DialClockActivity.this.q).E()) {
                DialClockActivity.this.za();
            } else {
                dxg.f("1001312");
                DialClockActivity.this.Da();
            }
        }
    }

    public class e implements DialogInterface.OnClickListener {
        public e() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
        }
    }

    public class f implements DialogInterface.OnClickListener {
        public f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            DialClockActivity dialClockActivity = DialClockActivity.this;
            dialClockActivity.startActivity(EditWatchFacesActivity.ya(((BaseActivity) dialClockActivity).mContext, DialClockActivity.this.q));
            dialogInterface.dismiss();
        }
    }

    public static Intent Ba(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) DialClockActivity.class);
        intent.putExtra(IDeviceEvent.FLAG_MAC, str);
        return intent;
    }

    private void Ca() {
        this.q = getIntent().getStringExtra(IDeviceEvent.FLAG_MAC);
        String strT = Bandsp.c(Bandsp.SpName.BAND_DIAL).t("DialClockActivity");
        if (TextUtils.isEmpty(strT)) {
            this.m.setState(3);
            this.m.f(ed7.c(R$string.band_face_btn_select_city), 0.0f);
        } else {
            this.m.setState(0);
            this.m.f(ed7.c(R$string.band_face_sync), 0.0f);
            Aa((CityBean) nk8.a(strT, CityBean.class));
        }
        this.m.post(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Da() {
        new AlertDismissDialog.Builder(this).setTitle(getString(R$string.band_face_maxcount_title)).setMessage(getString(R$string.band_face_max_message)).setPositiveButton(getString(R$string.band_face_sure_edit), new f()).setNegativeButton(getString(R$string.band_oobe_phone_wear_cancle), new e()).create().show();
    }

    private void initView() {
        this.i = (ClockDialView) findViewById(R$id.view_clock);
        this.n = (ImageView) findViewById(R$id.iv_band);
        View viewFindViewById = findViewById(R$id.ll_select);
        this.j = viewFindViewById;
        viewFindViewById.setOnClickListener(new c());
        ((TextView) this.j.findViewById(R$id.tv_title)).setText(R$string.band_face_worldclock_city);
        this.k = (TextView) this.j.findViewById(R$id.tv_content);
        this.l = (TextView) findViewById(R$id.tv_sync_status);
        ProgressView progressView = (ProgressView) findViewById(R$id.progress);
        this.m = progressView;
        progressView.setOnClickListener(new d());
    }

    public final void Aa(CityBean cityBean) {
        if (cityBean != null) {
            inp.a("DialClockActivity", cityBean.toString());
            this.p = cityBean;
            this.k.setText(cityBean.getLocaleName());
            this.i.l(cityBean.getTimezone_id(), cityBean.getDisplayName());
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i != 100 || i2 != -1 || intent == null || intent.getExtras() == null) {
            return;
        }
        try {
            CityBean cityBean = (CityBean) intent.getSerializableExtra("cities");
            dxg.h("1001319", cityBean.getFull_spell());
            Bandsp.c(Bandsp.SpName.BAND_DIAL).B("DialClockActivity", nk8.g(cityBean));
            this.m.setState(0);
            this.m.f(ed7.c(R$string.band_face_sync), 0.0f);
            Aa(cityBean);
        } catch (Exception e2) {
            inp.b("DialClockActivity", e2.getMessage() + e2);
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        getWindow().getDecorView().setBackgroundColor(getColor(R$color.lib_base_white));
        setContentView(R$layout.band_face_worldclock);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getResources().getString(R$string.band_face_worldclock));
        initToolbar(this.mToolbar, true);
        initView();
        Ca();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        u11.v(this.q).H(this.s);
    }

    public final void za() {
        this.m.setState(1);
        this.m.f(ed7.c(R$string.band_dial_syncing), 0.0f);
        u11.v(this.q).g(this.r, this.s);
    }
}
