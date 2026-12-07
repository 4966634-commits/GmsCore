package com.heytap.health.userinfo.gender;

import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.core.content.res.ResourcesCompat;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.picker.COUIDatePicker;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.international.R;
import com.oplus.aiunit.vision.bra;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.e7o;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.jc8;
import com.oplus.aiunit.vision.oth;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Calendar;

/* loaded from: classes11.dex */
public class GenderBirthActivity extends BaseActivity implements CompoundButton.OnCheckedChangeListener, View.OnClickListener {
    public RadioButton i;
    public RadioButton j;
    public COUIDatePicker k;
    public COUIButton l;

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public final void oa() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(1, calendar.get(1) - 105);
        calendar.set(2, 0);
        calendar.set(5, 1);
        calendar.set(10, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        this.k.setMinDate(calendar.getTimeInMillis());
        this.k.setMaxDate(System.currentTimeMillis());
        this.k.q(1990, 5, 1, null);
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        compoundButton.setSelected(z);
        this.l.setEnabled(true);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        StringBuilder sb;
        String str;
        if (R.id.go_on_button == view.getId()) {
            boolean zT = i55.t(16, this.k.getYear(), this.k.getMonth(), this.k.getDayOfMonth());
            f2b.o("GenderActivity", "onClick underAge=" + zT);
            if (zT) {
                String strReplace = getString(R.string.lib_base_tip_under_age).replace(bra.o("#", 13.0d), bra.o("#", 16.0d));
                Toast.makeText(this, strReplace, 0).show();
                f2b.c("GenderActivity", "onClick: tip=" + strReplace);
                return;
            }
            if (this.k.getMonth() + 1 >= 10) {
                sb = new StringBuilder();
                sb.append(this.k.getMonth() + 1);
                sb.append("");
            } else {
                sb = new StringBuilder();
                sb.append("0");
                sb.append(this.k.getMonth() + 1);
            }
            String string = sb.toString();
            if (this.k.getDayOfMonth() >= 10) {
                str = this.k.getDayOfMonth() + "";
            } else {
                str = "0" + this.k.getDayOfMonth();
            }
            String str2 = this.k.getYear() + "-" + string + "-" + str;
            String str3 = this.i.isSelected() ? "M" : UserInfo.SEX_FEMALE;
            f2b.c("GenderActivity", "go_on_button click.date=" + str2 + ",gender=" + str3);
            new jc8().u(str3, str2);
            e7o.a();
            e7o.h(this);
            finish();
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.app_activity_user_genderbirth);
        this.i = (RadioButton) findViewById(R.id.radio1);
        this.j = (RadioButton) findViewById(R.id.radio2);
        COUIDatePicker cOUIDatePicker = (COUIDatePicker) findViewById(R.id.color_date_picker);
        this.k = cOUIDatePicker;
        pa(cOUIDatePicker);
        this.i.setOnCheckedChangeListener(this);
        this.j.setOnCheckedChangeListener(this);
        COUIButton cOUIButton = (COUIButton) findViewById(R.id.go_on_button);
        this.l = cOUIButton;
        cOUIButton.setEnabled(false);
        this.l.setOnClickListener(this);
        oa();
        dxg.f("610142");
    }

    public final void pa(COUIDatePicker cOUIDatePicker) {
        ArrayList arrayList = new ArrayList();
        try {
            cOUIDatePicker.findViewById(R.id.pickers).setBackgroundColor(0);
            View viewFindViewById = cOUIDatePicker.findViewById(R.id.year);
            View viewFindViewById2 = cOUIDatePicker.findViewById(R.id.month);
            View viewFindViewById3 = cOUIDatePicker.findViewById(R.id.day);
            arrayList.add(viewFindViewById);
            arrayList.add(viewFindViewById2);
            arrayList.add(viewFindViewById3);
            Typeface font = ResourcesCompat.getFont(this, R.font.opposans_en_os_regular);
            for (Object obj : arrayList) {
                Field declaredField = obj.getClass().getDeclaredField("mSelectorWheelPaint");
                declaredField.setAccessible(true);
                ((Paint) declaredField.get(obj)).setTypeface(font);
            }
            for (Object obj2 : arrayList) {
                Field declaredField2 = obj2.getClass().getDeclaredField("mFocusTextSize");
                declaredField2.setAccessible(true);
                declaredField2.setInt(obj2, oth.a(cOUIDatePicker.getContext(), 22.0f));
                Field declaredField3 = obj2.getClass().getDeclaredField("mInputText");
                declaredField3.setAccessible(true);
                EditText editText = (EditText) declaredField3.get(obj2);
                if (editText != null) {
                    editText.setTypeface(font);
                }
            }
        } catch (Throwable unused) {
        }
    }
}
