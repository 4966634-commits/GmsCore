package com.heytap.health.settings.me.personalinfo;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.camera.video.AudioStats;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.picker.COUIDatePicker;
import com.coui.appcompat.picker.COUINumberPicker;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.R$string;
import com.heytap.health.base.app.AppRouterService;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.router.UnitSystem;
import com.heytap.health.base.ui.dialog.HealthAlertDialogBuilder;
import com.heytap.health.settings.R$array;
import com.heytap.health.settings.R$color;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.me.personalinfo.HeightWeightActivity;
import com.heytap.health.settings.me.view.IgnorableSelectPicker;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.bra;
import com.oplus.aiunit.vision.c0f;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.kc9;
import com.oplus.aiunit.vision.ko5;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.nl0;
import com.oplus.aiunit.vision.nn8;
import com.oplus.aiunit.vision.pee;
import com.oplus.aiunit.vision.qee;
import com.oplus.aiunit.vision.r1o;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.wrc;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Objects;

@Route(path = "/settings/me/HeightWeightActivity")
/* loaded from: classes11.dex */
public class HeightWeightActivity extends BaseActivity implements qee {
    public LocalDate i;
    public String j = "";
    public MutableLiveData<String> k = new MutableLiveData<>();
    public MutableLiveData<String> l = new MutableLiveData<>();
    public MutableLiveData<Integer> m = new MutableLiveData<>();
    public MutableLiveData<Integer> n = new MutableLiveData<>();
    public int o = -1;
    public String p = "";

    public class a implements DialogInterface.OnClickListener {
        public final /* synthetic */ IgnorableSelectPicker i;

        public a(IgnorableSelectPicker ignorableSelectPicker) {
            this.i = ignorableSelectPicker;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            f2b.c("HeightWeightActivity", "onClick()");
            dialogInterface.dismiss();
            if (!wrc.f(((BaseActivity) HeightWeightActivity.this).mContext) && !nl0.f()) {
                iin.e(((BaseActivity) HeightWeightActivity.this).mContext.getString(R$string.lib_base_share_network_not_connected));
                return;
            }
            int selectedData = this.i.getSelectedData();
            if (this.i.getSelectedData() == -1) {
                kc9.a.i(true);
                selectedData = 0;
            } else {
                kc9.a.i(false);
            }
            int i2 = selectedData * 10;
            int iR = fwk.r(i2);
            pee peeVarG = pee.g();
            HeightWeightActivity heightWeightActivity = HeightWeightActivity.this;
            peeVarG.q(heightWeightActivity, i2, iR, heightWeightActivity);
        }
    }

    public class b implements COUINumberPicker.f {
        public final /* synthetic */ IgnorableSelectPicker a;
        public final /* synthetic */ int b;
        public final /* synthetic */ Button c;

        public b(IgnorableSelectPicker ignorableSelectPicker, int i, Button button) {
            this.a = ignorableSelectPicker;
            this.b = i;
            this.c = button;
        }

        @Override // com.coui.appcompat.picker.COUINumberPicker.f
        public void a(COUINumberPicker cOUINumberPicker, int i, int i2) {
            if (this.b != this.a.getSelectedData() * 10) {
                ml0.a(((BaseActivity) HeightWeightActivity.this).mContext, this.c, true);
            } else {
                ml0.a(((BaseActivity) HeightWeightActivity.this).mContext, this.c, false);
            }
        }
    }

    public class c implements DialogInterface.OnClickListener {
        public final /* synthetic */ IgnorableSelectPicker i;
        public final /* synthetic */ IgnorableSelectPicker j;

        public c(IgnorableSelectPicker ignorableSelectPicker, IgnorableSelectPicker ignorableSelectPicker2) {
            this.i = ignorableSelectPicker;
            this.j = ignorableSelectPicker2;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            f2b.c("HeightWeightActivity", "onClick()");
            dialogInterface.dismiss();
            if (!wrc.f(((BaseActivity) HeightWeightActivity.this).mContext) && !nl0.f()) {
                iin.e(((BaseActivity) HeightWeightActivity.this).mContext.getString(R$string.lib_base_share_network_not_connected));
                return;
            }
            int selectedData = (this.i.getSelectedData() * 12) + this.j.getSelectedData();
            if (this.i.getSelectedIndex() == -1) {
                kc9.a.i(true);
                selectedData = 0;
            } else {
                kc9.a.i(false);
            }
            int iT = fwk.t(selectedData) * 10;
            pee peeVarG = pee.g();
            HeightWeightActivity heightWeightActivity = HeightWeightActivity.this;
            peeVarG.q(heightWeightActivity, iT, selectedData, heightWeightActivity);
        }
    }

    public class d implements DialogInterface.OnClickListener {
        public final /* synthetic */ IgnorableSelectPicker i;
        public final /* synthetic */ IgnorableSelectPicker j;

        public d(IgnorableSelectPicker ignorableSelectPicker, IgnorableSelectPicker ignorableSelectPicker2) {
            this.i = ignorableSelectPicker;
            this.j = ignorableSelectPicker2;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            int i2;
            f2b.c("HeightWeightActivity", "onClick()");
            dialogInterface.dismiss();
            if (!wrc.f(((BaseActivity) HeightWeightActivity.this).mContext) && !nl0.f()) {
                iin.e(((BaseActivity) HeightWeightActivity.this).mContext.getString(R$string.lib_base_share_network_not_connected));
                return;
            }
            int selectedData = (this.i.getSelectedData() * 1000) + ((this.j.getSelectedIndex() * 1000) / 10);
            if (this.i.getSelectedIndex() == -1) {
                kc9.a.j(true);
                i2 = 0;
            } else {
                kc9.a.j(false);
                i2 = selectedData;
            }
            double dS = fwk.s(i2);
            pee peeVarG = pee.g();
            HeightWeightActivity heightWeightActivity = HeightWeightActivity.this;
            peeVarG.r(heightWeightActivity, i2, dS, heightWeightActivity);
        }
    }

    public class e implements DialogInterface.OnClickListener {
        public final /* synthetic */ IgnorableSelectPicker i;
        public final /* synthetic */ IgnorableSelectPicker j;

        public e(IgnorableSelectPicker ignorableSelectPicker, IgnorableSelectPicker ignorableSelectPicker2) {
            this.i = ignorableSelectPicker;
            this.j = ignorableSelectPicker2;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            if (!wrc.f(((BaseActivity) HeightWeightActivity.this).mContext) && !nl0.f()) {
                iin.e(((BaseActivity) HeightWeightActivity.this).mContext.getString(R$string.lib_base_share_network_not_connected));
                return;
            }
            double selectedData = this.i.getSelectedData() + (this.j.getSelectedData() / 10.0d);
            if (this.i.getSelectedIndex() == -1) {
                kc9.a.j(true);
                selectedData = AudioStats.AUDIO_AMPLITUDE_NONE;
            } else {
                kc9.a.j(false);
            }
            double d = selectedData;
            int iE = fwk.E(d);
            pee peeVarG = pee.g();
            HeightWeightActivity heightWeightActivity = HeightWeightActivity.this;
            peeVarG.r(heightWeightActivity, iE, d, heightWeightActivity);
            dialogInterface.dismiss();
        }
    }

    public class f implements View.OnClickListener {
        public final /* synthetic */ COUIDatePicker i;

        public f(COUIDatePicker cOUIDatePicker) {
            this.i = cOUIDatePicker;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            f2b.c("HeightWeightActivity", "onClick()");
            if (!wrc.f(((BaseActivity) HeightWeightActivity.this).mContext) && !nl0.f()) {
                iin.e(((BaseActivity) HeightWeightActivity.this).mContext.getString(R$string.lib_base_share_network_not_connected));
                return;
            }
            if (this.i.getYear() == Integer.MIN_VALUE) {
                f2b.c("HeightWeightActivity", "birthday ignore index");
                kc9.a.g(true);
                pee peeVarG = pee.g();
                HeightWeightActivity heightWeightActivity = HeightWeightActivity.this;
                peeVarG.o(heightWeightActivity, "", heightWeightActivity);
                return;
            }
            f2b.c("HeightWeightActivity", "date: " + HeightWeightActivity.this.i.toString() + this.i.getYear() + Consistents.CONTACT_DOS + this.i.getMonth() + Consistents.CONTACT_DOS + this.i.getDayOfMonth());
            boolean zT = i55.t(16, this.i.getYear(), this.i.getMonth(), this.i.getDayOfMonth());
            StringBuilder sb = new StringBuilder();
            sb.append("onClick underAge=");
            sb.append(zT);
            f2b.o("HeightWeightActivity", sb.toString());
            if (!zT) {
                HeightWeightActivity.this.i = LocalDate.of(this.i.getYear(), this.i.getMonth() + 1, this.i.getDayOfMonth());
                DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                kc9.a.g(false);
                pee peeVarG2 = pee.g();
                HeightWeightActivity heightWeightActivity2 = HeightWeightActivity.this;
                peeVarG2.o(heightWeightActivity2, heightWeightActivity2.i.format(dateTimeFormatterOfPattern), HeightWeightActivity.this);
                return;
            }
            String strReplace = HeightWeightActivity.this.getString(R$string.lib_base_tip_under_age).replace(bra.o("#", 13.0d), bra.o("#", 16.0d));
            Toast.makeText(HeightWeightActivity.this, strReplace, 0).show();
            f2b.c("HeightWeightActivity", "onClick: tip=" + strReplace);
        }
    }

    public static /* synthetic */ void Da(View.OnClickListener onClickListener, DialogInterface dialogInterface, int i) {
        onClickListener.onClick(null);
        dialogInterface.dismiss();
    }

    private void Za() {
        this.i = LocalDate.parse(UserInfo.BIRTHDAY_DEFAULT, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ab(View view) {
        rb();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void bb(View view) {
        UnitSystem unitSystemD = r1o.a.d(this);
        Integer value = this.m.getValue();
        if (unitSystemD == UnitSystem.METRIC_SYSTEM) {
            nb(value != null ? value.intValue() : 0);
        } else if (unitSystemD == UnitSystem.BRITISH_SYSTEM) {
            mb(value != null ? value.intValue() : 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void fb(View view) throws Resources.NotFoundException {
        qb();
    }

    private void initView() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(com.heytap.health.settings.R$string.settings_person_info);
        initToolbar(this.mToolbar, true);
        ((TextView) findViewById(R$id.settings_area_subtitle)).setText(((AppRouterService) u1.c().a("/app/AppRouterServiceImpl").navigation()).u0());
        final nn8 nn8Var = new nn8(findViewById(R$id.personal_info_gender), new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ob9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.lambda$initView$0(view);
            }
        });
        nn8Var.getCom.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan.TITLE java.lang.String().setText(com.heytap.health.settings.R$string.settings_gender);
        this.k.observe(this, new Observer() { // from class: com.oplus.aiunit.vision.zb9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HeightWeightActivity.xa(nn8Var, (String) obj);
            }
        });
        final nn8 nn8Var2 = new nn8(findViewById(R$id.personal_info_birthday), new View.OnClickListener() { // from class: com.oplus.aiunit.vision.bc9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.ab(view);
            }
        });
        nn8Var2.getCom.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan.TITLE java.lang.String().setText(com.heytap.health.settings.R$string.settings_date_of_birth);
        this.l.observe(this, new Observer() { // from class: com.oplus.aiunit.vision.cc9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HeightWeightActivity.qa(nn8Var2, (String) obj);
            }
        });
        final nn8 nn8Var3 = new nn8(findViewById(R$id.personal_info_height), new View.OnClickListener() { // from class: com.oplus.aiunit.vision.dc9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.bb(view);
            }
        });
        nn8Var3.getCom.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan.TITLE java.lang.String().setText(com.heytap.health.settings.R$string.settings_height);
        this.m.observe(this, new Observer() { // from class: com.oplus.aiunit.vision.ec9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.cb(nn8Var3, (Integer) obj);
            }
        });
        final nn8 nn8Var4 = new nn8(findViewById(R$id.personal_info_weight), new View.OnClickListener() { // from class: com.oplus.aiunit.vision.fc9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.db(view);
            }
        });
        nn8Var4.getCom.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan.TITLE java.lang.String().setText(com.heytap.health.settings.R$string.settings_weight);
        this.n.observe(this, new Observer() { // from class: com.oplus.aiunit.vision.gc9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.eb(nn8Var4, (Integer) obj);
            }
        });
        findViewById(R$id.card_view_region).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.hc9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Resources.NotFoundException {
                this.i.fb(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(View view) {
        sb();
    }

    public static /* synthetic */ void qa(nn8 nn8Var, String str) {
        if (TextUtils.isEmpty(str)) {
            nn8Var.getSubtitle().setText(com.heytap.health.settings.R$string.settings_personal_info_to_fill);
        } else {
            nn8Var.getSubtitle().setText(str);
        }
    }

    public static /* synthetic */ void xa(nn8 nn8Var, String str) {
        if (kc9.a.d() || TextUtils.isEmpty(str)) {
            nn8Var.getSubtitle().setText(com.heytap.health.settings.R$string.settings_personal_info_to_fill);
        } else {
            nn8Var.getSubtitle().setText(str);
        }
    }

    @Override // com.oplus.aiunit.vision.qee
    public void R1() {
        f2b.g("HeightWeightActivity", "onSetWeightFail");
        iin.e(this.mContext.getString(com.heytap.health.settings.R$string.settings_weight_set_fail));
    }

    @Override // com.oplus.aiunit.vision.qee
    public void V6(String str) {
        this.k.postValue(Xa(str));
        iin.e(this.mContext.getString(com.heytap.health.settings.R$string.settings_gender_set_success));
        this.j = str;
    }

    public final String Xa(String str) {
        str.getClass();
        switch (str) {
            case "F":
                return getString(R$string.lib_base_gender_girl);
            case "M":
                return getString(R$string.lib_base_gender_boy);
            case "O":
                return getString(R$string.lib_base_gender_other);
            default:
                return "";
        }
    }

    public final void Ya(int i, int i2, String str, String str2) {
        f2b.c("HeightWeightActivity", "heightMM = " + i + " weightG = " + i2 + " gender = " + str + " birth = " + str2);
        this.m.postValue(Integer.valueOf(i));
        this.n.postValue(Integer.valueOf(i2));
        this.k.postValue(Xa(str));
        if (kc9.a.c()) {
            this.l.postValue("");
        } else {
            this.l.postValue(str2.replace("-", "/"));
        }
    }

    @Override // com.oplus.aiunit.vision.qee
    public void ba() {
        f2b.g("HeightWeightActivity", "onSetHeightFail");
        iin.e(this.mContext.getString(com.heytap.health.settings.R$string.settings_height_set_fail));
    }

    public final /* synthetic */ void cb(nn8 nn8Var, Integer num) {
        if (kc9.a.e()) {
            nn8Var.getSubtitle().setText(com.heytap.health.settings.R$string.settings_personal_info_to_fill);
            return;
        }
        UnitSystem unitSystemD = r1o.a.d(this);
        if (unitSystemD != UnitSystem.METRIC_SYSTEM) {
            if (unitSystemD == UnitSystem.BRITISH_SYSTEM) {
                int iB = fwk.B(num.intValue());
                nn8Var.getSubtitle().setText(getString(com.heytap.health.settings.R$string.settings_n_foot_n_inch, Integer.valueOf(iB / 12), Integer.valueOf(iB % 12)));
                return;
            }
            return;
        }
        int iIntValue = num.intValue() / 10;
        nn8Var.getSubtitle().setText(iIntValue + " " + getString(com.heytap.health.settings.R$string.settings_height_unit));
    }

    public final /* synthetic */ void db(View view) {
        UnitSystem unitSystemG = r1o.a.g(this);
        Integer value = this.n.getValue();
        if (unitSystemG == UnitSystem.METRIC_SYSTEM) {
            pb(value != null ? value.intValue() : 0);
        } else if (unitSystemG == UnitSystem.BRITISH_SYSTEM) {
            ob(value != null ? value.intValue() : 0);
        }
    }

    public final /* synthetic */ void eb(nn8 nn8Var, Integer num) {
        if (kc9.a.f()) {
            nn8Var.getSubtitle().setText(com.heytap.health.settings.R$string.settings_personal_info_to_fill);
            return;
        }
        UnitSystem unitSystemG = r1o.a.g(this);
        if (unitSystemG == UnitSystem.METRIC_SYSTEM) {
            String string = getString(com.heytap.health.settings.R$string.settings_weight_unit_metric);
            nn8Var.getSubtitle().setText(String.format("%.1f", Double.valueOf((num.intValue() * 1.0d) / 1000.0d)) + " " + string);
            return;
        }
        if (unitSystemG == UnitSystem.BRITISH_SYSTEM) {
            String string2 = getString(com.heytap.health.settings.R$string.settings_weight_unit_british);
            nn8Var.getSubtitle().setText(String.format("%.1f", Double.valueOf(fwk.s(num.intValue()))) + " " + string2);
        }
    }

    public final /* synthetic */ void gb(IgnorableSelectPicker ignorableSelectPicker, IgnorableSelectPicker ignorableSelectPicker2, int i, Button button, COUINumberPicker cOUINumberPicker, int i2, int i3) {
        if (ignorableSelectPicker.getSelectedIndex() == -1) {
            ignorableSelectPicker2.setUnSelectable();
        } else {
            ignorableSelectPicker2.resumeSelectable();
        }
        if (i != (ignorableSelectPicker.getSelectedData() * 12) + ignorableSelectPicker2.getSelectedData()) {
            ml0.a(this.mContext, button, true);
        } else {
            ml0.a(this.mContext, button, false);
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public final /* synthetic */ void hb(IgnorableSelectPicker ignorableSelectPicker, IgnorableSelectPicker ignorableSelectPicker2, int i, int i2, Button button, COUINumberPicker cOUINumberPicker, int i3, int i4) {
        if (ignorableSelectPicker.getSelectedIndex() == -1) {
            ignorableSelectPicker2.setUnSelectable();
        } else {
            ignorableSelectPicker2.resumeSelectable();
        }
        if (i == ignorableSelectPicker.getSelectedData() && i2 == ignorableSelectPicker2.getSelectedData()) {
            ml0.a(this.mContext, button, false);
        } else {
            ml0.a(this.mContext, button, true);
        }
    }

    public final /* synthetic */ void ib(IgnorableSelectPicker ignorableSelectPicker, IgnorableSelectPicker ignorableSelectPicker2, int i, Button button, COUINumberPicker cOUINumberPicker, int i2, int i3) {
        if (ignorableSelectPicker.getSelectedIndex() == -1) {
            ignorableSelectPicker2.setUnSelectable();
        } else {
            ignorableSelectPicker2.resumeSelectable();
        }
        if (i != (ignorableSelectPicker.getSelectedData() * 1000) + ((ignorableSelectPicker2.getSelectedData() * 1000) / 10)) {
            ml0.a(this.mContext, button, true);
        } else {
            ml0.a(this.mContext, button, false);
        }
    }

    public final /* synthetic */ void jb(DialogInterface dialogInterface, int i) {
        f2b.o("HeightWeightActivity", "showChangeCountryDialog " + i);
        tb();
    }

    @Override // com.oplus.aiunit.vision.qee
    public void k9() {
        f2b.g("HeightWeightActivity", "onSetBirthdayFail");
        iin.e(this.mContext.getString(com.heytap.health.settings.R$string.settings_birth_set_fail));
    }

    public final /* synthetic */ void kb(Button button, COUIDatePicker cOUIDatePicker, int i, int i2, int i3) {
        f2b.b("onDateChanged: " + i + ";" + i2 + ";" + i3);
        if (i == this.i.getYear() && i2 + 1 == this.i.getMonthValue() && i3 == this.i.getDayOfMonth()) {
            ml0.a(this.mContext, button, false);
        } else {
            ml0.a(this.mContext, button, true);
        }
        COUINumberPicker monthSpinner = cOUIDatePicker.getMonthSpinner();
        COUINumberPicker daySpinner = cOUIDatePicker.getDaySpinner();
        if (i != Integer.MIN_VALUE) {
            monthSpinner.setIgnorable(false);
            monthSpinner.setEnabled(true);
            daySpinner.setIgnorable(false);
            daySpinner.setEnabled(true);
            return;
        }
        monthSpinner.setIgnorable(true);
        monthSpinner.setValue(-1);
        monthSpinner.setEnabled(false);
        daySpinner.setIgnorable(true);
        daySpinner.setValue(0);
        daySpinner.setEnabled(false);
    }

    public final /* synthetic */ void lb(DialogInterface dialogInterface, int i) {
        dialogInterface.cancel();
        String str = i != 1 ? i != 2 ? i != 3 ? "" : UserInfo.SEX_OTHER : UserInfo.SEX_FEMALE : "M";
        if (str.equals(this.j)) {
            return;
        }
        if (!wrc.f(this.mContext) && !nl0.f()) {
            iin.e(this.mContext.getString(R$string.lib_base_share_network_not_connected));
        } else {
            kc9.a.h(TextUtils.isEmpty(str));
            pee.g().p(this, str, this);
        }
    }

    public void mb(int i) {
        f2b.c("HeightWeightActivity", "popUpHeightBritishDialog oldMM=" + i);
        final int iB = fwk.B(i);
        int i2 = iB / 12;
        int i3 = iB % 12;
        View viewInflate = LayoutInflater.from(this.mContext).inflate(R$layout.settings_height_british_dialog_view, (ViewGroup) null);
        final IgnorableSelectPicker ignorableSelectPicker = (IgnorableSelectPicker) viewInflate.findViewById(R$id.picker1);
        final IgnorableSelectPicker ignorableSelectPicker2 = (IgnorableSelectPicker) viewInflate.findViewById(R$id.picker2);
        ignorableSelectPicker.initBasicDataInfo(this.mContext.getResources().getIntArray(R$array.settings_height_british_foot_selector), getString(com.heytap.health.settings.R$string.settings_unit_foot));
        ignorableSelectPicker2.initBasicDataInfo(this.mContext.getResources().getIntArray(R$array.settings_height_british_inch_selector), this.mContext.getString(com.heytap.health.settings.R$string.settings_height_unit_british), "--", false);
        ignorableSelectPicker.setSelectedData(i2);
        if (i2 != 0) {
            ignorableSelectPicker2.setSelectedData(i3);
        } else {
            ignorableSelectPicker2.setUnSelectable();
        }
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(this.mContext);
        ko5 ko5VarC = ko5.c(new c(ignorableSelectPicker, ignorableSelectPicker2));
        cOUIAlertDialogBuilder.setTitle(com.heytap.health.settings.R$string.settings_height).setView(viewInflate).setNegativeButton(com.heytap.health.settings.R$string.settings_cancel, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.tb9
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i4) {
                dialogInterface.dismiss();
            }
        }).setPositiveButton(com.heytap.health.settings.R$string.settings_save, ko5VarC);
        AlertDialog alertDialogCreate = cOUIAlertDialogBuilder.create();
        alertDialogCreate.setCanceledOnTouchOutside(true);
        alertDialogCreate.show();
        ko5VarC.b(alertDialogCreate);
        final Button button = alertDialogCreate.getButton(-1);
        ml0.a(this.mContext, button, false);
        COUINumberPicker.f fVar = new COUINumberPicker.f() { // from class: com.oplus.aiunit.vision.ub9
            @Override // com.coui.appcompat.picker.COUINumberPicker.f
            public final void a(COUINumberPicker cOUINumberPicker, int i4, int i5) {
                this.a.gb(ignorableSelectPicker, ignorableSelectPicker2, iB, button, cOUINumberPicker, i4, i5);
            }
        };
        ignorableSelectPicker.setOnValueChangedListener(fVar);
        ignorableSelectPicker2.setOnValueChangedListener(fVar);
    }

    @Override // com.oplus.aiunit.vision.qee
    public void n3(int i, int i2) {
        f2b.c("HeightWeightActivity", "newHeightMM: " + i);
        this.m.postValue(Integer.valueOf(i));
        iin.e(this.mContext.getString(com.heytap.health.settings.R$string.settings_height_set_success));
    }

    public void nb(int i) {
        f2b.c("HeightWeightActivity", "popUpHeightMetricDialog oldMM=" + i);
        View viewInflate = LayoutInflater.from(this.mContext).inflate(R$layout.settings_height_metric_dialog_view, (ViewGroup) null);
        IgnorableSelectPicker ignorableSelectPicker = (IgnorableSelectPicker) viewInflate.findViewById(R$id.picker);
        ignorableSelectPicker.initBasicDataInfo(this.mContext.getResources().getIntArray(com.heytap.health.ui.R$array.lib_core_user_height_info_selector), this.mContext.getString(com.heytap.health.settings.R$string.settings_height_unit));
        ignorableSelectPicker.setSelectedData(i / 10);
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(this.mContext);
        ko5 ko5VarC = ko5.c(new a(ignorableSelectPicker));
        cOUIAlertDialogBuilder.setTitle(com.heytap.health.settings.R$string.settings_height).setView(viewInflate).setNegativeButton(com.heytap.health.settings.R$string.settings_cancel, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.ic9
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                dialogInterface.dismiss();
            }
        }).setPositiveButton(com.heytap.health.settings.R$string.settings_save, ko5VarC);
        AlertDialog alertDialogCreate = cOUIAlertDialogBuilder.create();
        alertDialogCreate.setCanceledOnTouchOutside(true);
        alertDialogCreate.show();
        ko5VarC.b(alertDialogCreate);
        Button button = alertDialogCreate.getButton(-1);
        ml0.a(this.mContext, button, false);
        ignorableSelectPicker.setOnValueChangedListener(new b(ignorableSelectPicker, i, button));
    }

    @Override // com.oplus.aiunit.vision.qee
    public void o9(String str) {
        iin.e(this.mContext.getString(com.heytap.health.settings.R$string.settings_birth_set_success));
        if (TextUtils.isEmpty(str)) {
            this.l.postValue("");
        } else {
            this.i = LocalDate.parse(str, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            this.l.postValue(str.replace("-", "/"));
        }
    }

    public void ob(int i) {
        f2b.c("HeightWeightActivity", "popUpWeightBritishDialog oldG=" + i);
        final int iRound = (int) (Math.round(fwk.s(i) * 10.0d) / 10);
        final int iRound2 = (int) (Math.round(fwk.s(i) * 10.0d) % 10);
        View viewInflate = LayoutInflater.from(this.mContext).inflate(R$layout.settings_height_british_dialog_view, (ViewGroup) null);
        final IgnorableSelectPicker ignorableSelectPicker = (IgnorableSelectPicker) viewInflate.findViewById(R$id.picker1);
        final IgnorableSelectPicker ignorableSelectPicker2 = (IgnorableSelectPicker) viewInflate.findViewById(R$id.picker2);
        ignorableSelectPicker.initBasicDataInfo(this.mContext.getResources().getIntArray(R$array.settings_weight_british_pound_selector), "");
        ignorableSelectPicker2.initBasicDataInfo(this.mContext.getResources().getIntArray(R$array.settings_weight_british_pointer_selector), "", "--", false);
        ignorableSelectPicker.setSelectedData(iRound);
        if (iRound != 0) {
            ignorableSelectPicker2.setSelectedData(iRound2);
        } else {
            ignorableSelectPicker2.setUnSelectable();
        }
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(this.mContext);
        ko5 ko5VarC = ko5.c(new e(ignorableSelectPicker, ignorableSelectPicker2));
        cOUIAlertDialogBuilder.setTitle(com.heytap.health.settings.R$string.settings_weight_pound_dialog_title).setView(viewInflate).setNegativeButton(com.heytap.health.settings.R$string.settings_cancel, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.xb9
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                dialogInterface.dismiss();
            }
        }).setPositiveButton(com.heytap.health.settings.R$string.settings_save, ko5VarC);
        AlertDialog alertDialogCreate = cOUIAlertDialogBuilder.create();
        alertDialogCreate.setCanceledOnTouchOutside(true);
        alertDialogCreate.show();
        ko5VarC.b(alertDialogCreate);
        final Button button = alertDialogCreate.getButton(-1);
        ml0.a(this.mContext, button, false);
        COUINumberPicker.f fVar = new COUINumberPicker.f() { // from class: com.oplus.aiunit.vision.yb9
            @Override // com.coui.appcompat.picker.COUINumberPicker.f
            public final void a(COUINumberPicker cOUINumberPicker, int i2, int i3) {
                this.a.hb(ignorableSelectPicker, ignorableSelectPicker2, iRound, iRound2, button, cOUINumberPicker, i2, i3);
            }
        };
        ignorableSelectPicker.setOnValueChangedListener(fVar);
        ignorableSelectPicker2.setOnValueChangedListener(fVar);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i != this.o || intent == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("extra_country_name");
        String stringExtra2 = intent.getStringExtra("extra_country_code");
        boolean zEquals = Objects.equals(stringExtra2, this.p);
        StringBuilder sb = new StringBuilder();
        sb.append("onActivityResult country=");
        sb.append(stringExtra);
        sb.append(" countryCode=");
        sb.append(stringExtra2);
        sb.append(" change=");
        sb.append(!zEquals);
        f2b.c("HeightWeightActivity", sb.toString());
        if (zEquals) {
            return;
        }
        hnh.l().B("statement_region_key", stringExtra2);
        hnh.l().B("key_account_country", stringExtra2);
        c0f.j(this, "modify country");
        ((AppRouterService) u1.c().a("/app/AppRouterServiceImpl").navigation()).A(this);
        initView();
        iin.e(getString(com.heytap.health.settings.R$string.settings_change_success));
        this.p = stringExtra2;
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.settings_activity_personal_info);
        changeStatusBarStyle(this, getColor(R$color.settings_page_bg_F3F4F6));
        Za();
        initView();
        pee.g().m(this, this);
        this.p = nl0.a(this);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
    }

    @Override // com.oplus.aiunit.vision.qee
    public void p2() {
        f2b.g("HeightWeightActivity", "onSetGenderFail");
        iin.e(this.mContext.getString(com.heytap.health.settings.R$string.settings_gender_set_fail));
    }

    public void pb(final int i) {
        f2b.c("HeightWeightActivity", "popUpWeightMetricDialog oldG=" + i);
        double d2 = ((((double) i) * 1.0d) / 1000.0d) * 10.0d;
        int iRound = (int) (Math.round(d2) / 10);
        int iRound2 = (int) (Math.round(d2) % 10);
        View viewInflate = LayoutInflater.from(this.mContext).inflate(R$layout.settings_height_british_dialog_view, (ViewGroup) null);
        final IgnorableSelectPicker ignorableSelectPicker = (IgnorableSelectPicker) viewInflate.findViewById(R$id.picker1);
        final IgnorableSelectPicker ignorableSelectPicker2 = (IgnorableSelectPicker) viewInflate.findViewById(R$id.picker2);
        ignorableSelectPicker.initBasicDataInfo(this.mContext.getResources().getIntArray(com.heytap.health.ui.R$array.lib_core_user_weight_info_metric_for_selector), "");
        ignorableSelectPicker2.initBasicDataInfo(this.mContext.getResources().getIntArray(R$array.settings_weight_metric_selector), "", "--", false);
        ignorableSelectPicker.setSelectedData(iRound);
        if (iRound != 0) {
            ignorableSelectPicker2.setSelectedData(iRound2);
        } else {
            ignorableSelectPicker2.setUnSelectable();
        }
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(this.mContext);
        ko5 ko5VarC = ko5.c(new d(ignorableSelectPicker, ignorableSelectPicker2));
        cOUIAlertDialogBuilder.setTitle(com.heytap.health.settings.R$string.settings_weight_kg_dialog_title).setView(viewInflate).setNegativeButton(com.heytap.health.settings.R$string.settings_cancel, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.vb9
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                dialogInterface.dismiss();
            }
        }).setPositiveButton(com.heytap.health.settings.R$string.settings_save, ko5VarC);
        AlertDialog alertDialogCreate = cOUIAlertDialogBuilder.create();
        alertDialogCreate.setCanceledOnTouchOutside(true);
        alertDialogCreate.show();
        ko5VarC.b(alertDialogCreate);
        final Button button = alertDialogCreate.getButton(-1);
        ml0.a(this.mContext, button, false);
        COUINumberPicker.f fVar = new COUINumberPicker.f() { // from class: com.oplus.aiunit.vision.wb9
            @Override // com.coui.appcompat.picker.COUINumberPicker.f
            public final void a(COUINumberPicker cOUINumberPicker, int i2, int i3) {
                this.a.ib(ignorableSelectPicker, ignorableSelectPicker2, i, button, cOUINumberPicker, i2, i3);
            }
        };
        ignorableSelectPicker.setOnValueChangedListener(fVar);
        ignorableSelectPicker2.setOnValueChangedListener(fVar);
    }

    @Override // com.oplus.aiunit.vision.qee
    public void q3(int i, int i2, String str, String str2) {
        Ya(i, i2, str, str2);
        this.i = LocalDate.parse(str2, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        if (kc9.a.d()) {
            str = "";
        }
        this.j = str;
    }

    public final void qb() throws Resources.NotFoundException {
        boolean zIsLogin = bm.a().isLogin();
        f2b.o("HeightWeightActivity", "showChangeCountryDialog called() " + zIsLogin);
        if (!zIsLogin && lo4.managerApi.getBoundDeviceInfos().isEmpty()) {
            HealthAlertDialogBuilder healthAlertDialogBuilder = new HealthAlertDialogBuilder(this);
            healthAlertDialogBuilder.setTitle(com.heytap.health.settings.R$string.settings_change_country);
            healthAlertDialogBuilder.setMessage(com.heytap.health.settings.R$string.settings_change_tips);
            healthAlertDialogBuilder.setPositiveButton(com.heytap.health.settings.R$string.settings_change, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.ac9
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    this.i.jb(dialogInterface, i);
                }
            });
            healthAlertDialogBuilder.setNegativeButton(com.heytap.health.settings.R$string.settings_cancel, null);
            healthAlertDialogBuilder.show();
        }
    }

    public final void rb() {
        View viewInflate = getLayoutInflater().inflate(R$layout.settings_dialog_birth_select, (ViewGroup) null);
        COUIDatePicker cOUIDatePicker = (COUIDatePicker) viewInflate.findViewById(R$id.birth_date_picker);
        Calendar calendar = Calendar.getInstance();
        calendar.set(1, calendar.get(1) - 105);
        calendar.set(2, 0);
        calendar.set(5, 1);
        calendar.set(10, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        cOUIDatePicker.setMinDate(calendar.getTimeInMillis());
        cOUIDatePicker.setMaxDate(System.currentTimeMillis());
        cOUIDatePicker.findViewById(com.support.picker.R$id.pickers).setBackgroundColor(0);
        final f fVar = new f(cOUIDatePicker);
        AlertDialog alertDialogCreate = new COUIAlertDialogBuilder(this).setTitle(com.heytap.health.settings.R$string.settings_date_of_birth).setView(viewInflate).setPositiveButton(com.heytap.health.settings.R$string.settings_save, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.pb9
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                HeightWeightActivity.Da(fVar, dialogInterface, i);
            }
        }).setNegativeButton(com.heytap.health.settings.R$string.settings_cancel, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.qb9
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).setCancelable(true).create();
        alertDialogCreate.setCanceledOnTouchOutside(true);
        alertDialogCreate.show();
        final Button button = alertDialogCreate.getButton(-1);
        ml0.a(this.mContext, button, false);
        cOUIDatePicker.q(this.i.getYear(), this.i.getMonthValue() - 1, this.i.getDayOfMonth(), new COUIDatePicker.e() { // from class: com.oplus.aiunit.vision.rb9
            @Override // com.coui.appcompat.picker.COUIDatePicker.e
            public final void a(COUIDatePicker cOUIDatePicker2, int i, int i2, int i3) {
                this.a.kb(button, cOUIDatePicker2, i, i2, i3);
            }
        });
    }

    public final void sb() {
        int i;
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(this);
        i = 0;
        CharSequence[] charSequenceArr = {"--", getResources().getString(R$string.lib_base_gender_boy), getResources().getString(R$string.lib_base_gender_girl), getString(R$string.lib_base_gender_other)};
        String str = this.j;
        str.getClass();
        switch (str) {
            case "F":
                i = 2;
                break;
            case "M":
                i = 1;
                break;
            case "O":
                i = 3;
                break;
        }
        AlertDialog alertDialogCreate = cOUIAlertDialogBuilder.setTitle(com.heytap.health.settings.R$string.settings_gender).setSingleChoiceItems(charSequenceArr, i, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.sb9
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                this.i.lb(dialogInterface, i2);
            }
        }).setCancelable(true).create();
        alertDialogCreate.setCanceledOnTouchOutside(true);
        alertDialogCreate.show();
    }

    public final void tb() {
        this.o = ((AppRouterService) u1.c().a("/app/AppRouterServiceImpl").navigation()).d3(this, nl0.a(this));
        f2b.c("HeightWeightActivity", "startCountryListActivityForResult resultCode=" + this.o);
    }

    @Override // com.oplus.aiunit.vision.qee
    public void w3(int i, double d2) {
        f2b.c("HeightWeightActivity", "newWeightG: " + i);
        this.n.postValue(Integer.valueOf(i));
        iin.e(this.mContext.getString(com.heytap.health.settings.R$string.settings_weight_set_success));
    }

    @Override // com.oplus.aiunit.vision.qee
    public void z1(int i, int i2, String str, String str2) {
        f2b.g("HeightWeightActivity", "onQueryPersonInfoFail");
        Ya(i, i2, str, str2);
        iin.e(this.mContext.getString(com.heytap.health.settings.R$string.settings_query_user_info_fail));
        finish();
    }
}
