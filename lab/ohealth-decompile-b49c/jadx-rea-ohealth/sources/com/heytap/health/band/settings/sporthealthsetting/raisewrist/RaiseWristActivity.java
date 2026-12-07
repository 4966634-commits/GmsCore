package com.heytap.health.band.settings.sporthealthsetting.raisewrist;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.COUILinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.picker.COUITimePicker;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.band.R$color;
import com.heytap.health.band.R$id;
import com.heytap.health.band.R$layout;
import com.heytap.health.band.R$string;
import com.heytap.health.band.settings.sporthealthsetting.raisewrist.RaiseWirstAdapter;
import com.heytap.health.band.widget.TimePicker;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.view.dialog.AlertDismissDialog;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.ed7;
import com.oplus.aiunit.vision.ero;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.okf;
import com.oplus.aiunit.vision.pkf;
import com.oplus.aiunit.vision.rdn;
import com.oplus.aiunit.vision.xkf;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class RaiseWristActivity extends BaseActivity implements pkf, RaiseWirstAdapter.c {
    public RecyclerView i;
    public COUILinearLayoutManager j;
    public xkf k;
    public RaiseWirstAdapter l;
    public Bundle m;
    public String n;
    public int o;
    public AlertDialog p;
    public TimePicker q;
    public AlertDialog r;
    public Button s;

    private void initView() {
        this.i = (RecyclerView) findViewById(R$id.rv_settings);
        RaiseWirstAdapter raiseWirstAdapter = new RaiseWirstAdapter(this);
        this.l = raiseWirstAdapter;
        raiseWirstAdapter.setOnItemClickListener(this);
        COUILinearLayoutManager cOUILinearLayoutManager = new COUILinearLayoutManager(this.mContext, 1, false);
        this.j = cOUILinearLayoutManager;
        this.i.setLayoutManager(cOUILinearLayoutManager);
        this.i.setAdapter(this.l);
    }

    private void qa() {
        Intent intent = getIntent();
        if (intent != null) {
            try {
                Bundle bundleExtra = intent.getBundleExtra("settingsDeviceMacBundle");
                this.m = bundleExtra;
                if (bundleExtra != null) {
                    this.n = bundleExtra.getString("settingsDeviceMac", "");
                }
                this.o = intent.getIntExtra("RAISE_WRIST_MODE", 1);
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.oplus.aiunit.vision.pkf
    public void R2(int i) {
        this.p.dismiss();
        iin.e(ed7.c(R$string.band_settings_toast_disconnected_with_watch));
    }

    @Override // com.oplus.aiunit.vision.pkf
    public void S4() {
    }

    @Override // com.heytap.health.band.settings.sporthealthsetting.raisewrist.RaiseWirstAdapter.c
    public void a(int i) {
        this.k.j0(i);
    }

    @Override // com.oplus.aiunit.vision.pkf
    public void d2(String str, int i) {
        final int iE = rdn.e(i);
        final int iG = rdn.g(i);
        if (this.r == null) {
            View viewInflate = LayoutInflater.from(this).inflate(R$layout.band_dialog_raise_wrist, (ViewGroup) null);
            this.q = (TimePicker) viewInflate.findViewById(R$id.timepicker);
            AlertDismissDialog.Builder builder = new AlertDismissDialog.Builder(this.mContext);
            builder.setTitle(str).setView(viewInflate).setNegativeButton(R$string.band_oobe_phone_wear_cancle, (DialogInterface.OnClickListener) null).setPositiveButton(R$string.band_settings_save, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.skf
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    this.i.ra(dialogInterface, i2);
                }
            });
            AlertDialog alertDialogCreate = builder.create();
            this.r = alertDialogCreate;
            alertDialogCreate.setCanceledOnTouchOutside(true);
        }
        if (this.r.isShowing()) {
            return;
        }
        this.r.setTitle(str);
        Date date = new Date();
        date.setHours(iE);
        date.setMinutes(iG);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        this.q.setTimePicker(calendar);
        this.q.setBackgroundResource(R$color.band_timepicker_bg);
        this.q.setOnTimeChangeListener(new COUITimePicker.j() { // from class: com.oplus.aiunit.vision.tkf
            @Override // com.coui.appcompat.picker.COUITimePicker.j
            public final void a(View view, Calendar calendar2) {
                this.a.sa(iE, iG, view, calendar2);
            }
        });
        this.r.show();
        this.s = this.r.getButton(-1);
        ml0.a(jf8.a(), this.s, false);
    }

    @Override // android.app.Activity
    public void finish() {
        setResult(-1);
        super.finish();
    }

    @Override // com.heytap.health.band.settings.sporthealthsetting.raisewrist.RaiseWirstAdapter.c
    public void g(int i, boolean z) {
        this.k.g(i, z);
        HashMap map = new HashMap();
        map.put("type", z ? "1" : "0");
        dxg.g("1000906", map);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.band_sport_health_settings);
        qa();
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        int i = this.o;
        if (i == 1) {
            cOUIToolbar.setTitle(getResources().getString(R$string.band_settings_raise_wrist));
        } else if (i == 2) {
            cOUIToolbar.setTitle(getString(R$string.band_settings_night_mode));
        }
        this.p = ero.a(this);
        initToolbar(this.mToolbar, true);
        initView();
        xkf xkfVar = new xkf(this, this.m, this.o);
        this.k = xkfVar;
        xkfVar.c0();
        dxg.f("1000905");
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        xkf xkfVar = this.k;
        if (xkfVar != null) {
            xkfVar.s0();
        }
    }

    @Override // com.oplus.aiunit.vision.pkf
    public void p(ArrayList<okf> arrayList) {
        this.p.dismiss();
        RaiseWirstAdapter raiseWirstAdapter = this.l;
        if (raiseWirstAdapter != null) {
            raiseWirstAdapter.y(arrayList);
        }
    }

    public final /* synthetic */ void ra(DialogInterface dialogInterface, int i) {
        this.k.y0(rdn.f(this.q.getPickerHour().getValue(), this.q.getPickerMinute().getValue()));
    }

    public final /* synthetic */ void sa(int i, int i2, View view, Calendar calendar) {
        if (this.s == null) {
            return;
        }
        if (calendar.getTime().getTime() == i && calendar.getTime().getMinutes() == i2) {
            if (this.s.isEnabled()) {
                ml0.a(jf8.a(), this.s, false);
            }
        } else {
            if (this.s.isEnabled()) {
                return;
            }
            ml0.a(jf8.a(), this.s, true);
        }
    }
}
