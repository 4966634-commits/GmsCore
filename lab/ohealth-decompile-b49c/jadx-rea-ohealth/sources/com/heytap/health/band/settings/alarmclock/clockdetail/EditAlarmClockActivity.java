package com.heytap.health.band.settings.alarmclock.clockdetail;

import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.picker.COUITimeLimitPicker;
import com.heytap.health.band.R$array;
import com.heytap.health.band.R$id;
import com.heytap.health.band.R$plurals;
import com.heytap.health.band.R$string;
import com.heytap.health.band.settings.alarmclock.AlarmClockBean;
import com.heytap.health.band.settings.alarmclock.clockdetail.EditAlarmClockActivity;
import com.heytap.health.band.settings.alarmclock.clockdetail.WeekdayAdapter;
import com.heytap.health.band.watchface.online.BandBottomDialog;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.view.dialog.AlertDismissDialog;
import com.heytap.health.ui.R$layout;
import com.heytap.health.ui.widget.listselector.BaseListSelector;
import com.heytap.health.ui.widget.listselector.BaseSelectPicker;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.ed0;
import com.oplus.aiunit.vision.gro;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.pz;
import com.oplus.aiunit.vision.uzl;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes8.dex */
public class EditAlarmClockActivity extends BaseActivity implements uzl {
    public WeekdayAdapter A;
    public BandBottomDialog B;
    public EditText i;
    public View j;
    public View k;
    public TextView l;
    public TextView m;
    public TextView n;
    public TextView o;
    public TextView p;
    public COUIButton q;
    public AlarmClockBean r;
    public AlertDialog t;
    public COUITimeLimitPicker u;
    public boolean v;
    public AlertDialog x;
    public BaseSelectPicker y;
    public AlertDialog z;
    public final int s = 8;
    public InputFilter w = new InputFilter() { // from class: com.oplus.aiunit.vision.mr6
        @Override // android.text.InputFilter
        public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
            return EditAlarmClockActivity.ua(charSequence, i, i2, spanned, i3, i4);
        }
    };

    public class a implements BaseListSelector.j {
        public a() {
        }

        @Override // com.heytap.health.ui.widget.listselector.BaseListSelector.j
        public void a(BaseListSelector baseListSelector, int i, int i2) {
            ml0.a(jf8.a(), EditAlarmClockActivity.this.x.getButton(-1), i2 != EditAlarmClockActivity.this.r.getShockTimeIndex());
        }
    }

    public class b implements WeekdayAdapter.c {
        public b() {
        }

        @Override // com.heytap.health.band.settings.alarmclock.clockdetail.WeekdayAdapter.c
        public void onChange(boolean z) {
            ml0.a(jf8.a(), EditAlarmClockActivity.this.z.getButton(-1), z);
        }
    }

    public class c implements InputFilter {
        public int a;
        public String b = "[\\u4e00-\\u9fa5]";

        public c(int i) {
            this.a = i;
        }

        public final int a(String str) {
            Matcher matcher = Pattern.compile(this.b).matcher(str);
            int i = 0;
            while (matcher.find()) {
                for (int i2 = 0; i2 <= matcher.groupCount(); i2++) {
                    i++;
                }
            }
            return i;
        }

        public final boolean b(String str) {
            return Pattern.matches(this.b, str);
        }

        @Override // android.text.InputFilter
        public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
            int length = spanned.toString().length() + a(spanned.toString());
            int length2 = charSequence.toString().length() + a(charSequence.toString());
            int i5 = length + length2;
            int i6 = this.a;
            if (i5 <= i6) {
                return charSequence;
            }
            int i7 = i6 - length;
            int i8 = 0;
            String str = "";
            while (i7 > 0) {
                char cCharAt = charSequence.charAt(i8);
                if (b(cCharAt + "")) {
                    if (length2 >= 2 && i7 >= 2) {
                        str = str + cCharAt;
                    }
                    i7 -= 2;
                } else {
                    str = str + cCharAt;
                    i7--;
                }
                i8++;
            }
            return str;
        }
    }

    private void Aa() {
        int intExtra = getIntent().getIntExtra("extra_data", -1);
        if (intExtra >= 0) {
            this.v = false;
            this.o.setText(R$string.band_settings_clock_edit);
            this.r = pz.i().h(intExtra).m4836clone();
            this.q.setVisibility(0);
        } else {
            this.v = true;
            this.o.setText(R$string.band_settings_clock_add);
            this.r = AlarmClockBean.buildDefaultClock();
            this.q.setVisibility(8);
        }
        AlarmClockBean alarmClockBean = this.r;
        if (alarmClockBean != null) {
            this.u.l(Integer.valueOf(alarmClockBean.getStartHour()), Integer.valueOf(this.r.getStartMin()));
            this.i.setText(this.r.getLabel());
            this.l.setText(this.r.buildRepeatString());
            this.m.setText(this.mContext.getResources().getQuantityString(R$plurals.band_clock_second, this.r.getShockTime(), Integer.valueOf(this.r.getShockTime())));
        } else {
            finish();
        }
        pz.i().e(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ba(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ca(View view) {
        dxg.f("1000807");
        j0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Da(View view) {
        Ia();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ea(View view) throws Resources.NotFoundException {
        Ja();
    }

    private void initView() {
        this.o = (TextView) findViewById(R$id.title);
        TextView textView = (TextView) findViewById(R$id.right_btn);
        this.p = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.hr6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.lambda$initView$0(view);
            }
        });
        TextView textView2 = (TextView) findViewById(R$id.cancel_btn);
        this.n = textView2;
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ir6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.Ba(view);
            }
        });
        COUIButton cOUIButton = (COUIButton) findViewById(R$id.band_clock_delete);
        this.q = cOUIButton;
        cOUIButton.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.jr6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.Ca(view);
            }
        });
        COUITimeLimitPicker cOUITimeLimitPicker = (COUITimeLimitPicker) findViewById(R$id.time_picker);
        this.u = cOUITimeLimitPicker;
        cOUITimeLimitPicker.setIs24HourView(Boolean.TRUE);
        this.u.setTextVisibility(false);
        this.i = (EditText) findViewById(R$id.et_label);
        View viewFindViewById = findViewById(R$id.layout_repeat);
        this.j = viewFindViewById;
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.kr6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.Da(view);
            }
        });
        View view = this.j;
        int i = R$id.tv_title;
        ((TextView) view.findViewById(i)).setText(R$string.band_clock_repeat);
        View view2 = this.j;
        int i2 = R$id.tv_content;
        this.l = (TextView) view2.findViewById(i2);
        View viewFindViewById2 = findViewById(R$id.layout_vibration);
        this.k = viewFindViewById2;
        viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.lr6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) throws Resources.NotFoundException {
                this.i.Ea(view3);
            }
        });
        ((TextView) this.k.findViewById(i)).setText(R$string.band_clock_vibration);
        this.m = (TextView) this.k.findViewById(i2);
        this.i.setFilters(new InputFilter[]{this.w, new c(8)});
        this.t = gro.b(this);
    }

    private void j0() {
        if (this.B == null) {
            this.B = BandBottomDialog.h0(4);
        }
        this.B.setOnConfirmListener(new BandBottomDialog.b() { // from class: com.oplus.aiunit.vision.pr6
            @Override // com.heytap.health.band.watchface.online.BandBottomDialog.b
            public final void a(int i) {
                this.a.Fa(i);
            }
        });
        if (this.B.isVisible() || this.B.isAdded()) {
            return;
        }
        getSupportFragmentManager().beginTransaction().add(this.B, "deleteDialog").commitAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(View view) {
        if (TextUtils.isEmpty(this.i.getText().toString())) {
            iin.e(getString(R$string.band_clock_toast));
            return;
        }
        this.t.show();
        this.r.setStartHour(this.u.getHourSpinner().getValue());
        this.r.setStartMin(this.u.getMinuteSpinner().getValue());
        this.r.setLabel(this.i.getText().toString());
        this.r.setEnable(true);
        pz.i().n(this.r);
        if (this.v) {
            dxg.f("1000803");
        }
    }

    public static /* synthetic */ CharSequence ua(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        if (Pattern.compile("[a-zA-Z0-9一-龥]+").matcher(charSequence.toString()).matches()) {
            return null;
        }
        return "";
    }

    public final /* synthetic */ void Fa(int i) {
        if (i == -1) {
            dxg.f("1000808");
        } else {
            if (i != 0) {
                return;
            }
            dxg.f("1000809");
            ed0.a(this.t);
            pz.i().f(this.r);
        }
    }

    public final /* synthetic */ void Ga(DialogInterface dialogInterface, int i) {
        dxg.f("1000804");
        this.r.setRepeat(this.A.t());
        this.l.setText(this.r.buildRepeatString());
    }

    public final /* synthetic */ void Ha(DialogInterface dialogInterface, int i) {
        dxg.f("1000805");
        this.r.setShockTimeByIndex(this.y.getSelectedIndex());
        this.m.setText(this.mContext.getResources().getQuantityString(R$plurals.band_clock_second, this.r.getShockTime(), Integer.valueOf(this.r.getShockTime())));
    }

    public void Ia() {
        if (this.z == null) {
            RecyclerView recyclerView = new RecyclerView(this);
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            WeekdayAdapter weekdayAdapter = new WeekdayAdapter();
            this.A = weekdayAdapter;
            recyclerView.setAdapter(weekdayAdapter);
            this.A.setOnSelectChangeListener(new b());
            AlertDismissDialog.Builder builder = new AlertDismissDialog.Builder(this.mContext);
            builder.setTitle(R$string.band_clock_repeat).setView(recyclerView, 0, 0, 0, 10).setNegativeButton(R$string.band_oobe_phone_wear_cancle, (DialogInterface.OnClickListener) null).setPositiveButton(R$string.band_settings_save, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.or6
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    this.i.Ga(dialogInterface, i);
                }
            });
            AlertDialog alertDialogCreate = builder.create();
            this.z = alertDialogCreate;
            alertDialogCreate.setCanceledOnTouchOutside(true);
        }
        if (this.z.isShowing()) {
            return;
        }
        WeekdayAdapter weekdayAdapter2 = this.A;
        if (weekdayAdapter2 != null) {
            weekdayAdapter2.w(this.r.repeatString2Array());
        }
        this.z.show();
        ml0.a(jf8.a(), this.z.getButton(-1), false);
    }

    public void Ja() throws Resources.NotFoundException {
        if (this.x == null) {
            View viewInflate = LayoutInflater.from(this.mContext).inflate(R$layout.lib_core_list_select_dialog_view, (ViewGroup) null);
            BaseSelectPicker baseSelectPicker = (BaseSelectPicker) viewInflate.findViewById(com.heytap.health.ui.R$id.picker);
            this.y = baseSelectPicker;
            baseSelectPicker.setDisplayedValues(this.mContext.getResources().getStringArray(R$array.band_clock_vibration_pick));
            this.y.setMaxValue(3);
            this.y.setMinValue(0);
            this.y.setOnValueChangedListener(new a());
            AlertDismissDialog.Builder builder = new AlertDismissDialog.Builder(this.mContext);
            builder.setTitle(R$string.band_clock_vibration_sec).setView(viewInflate).setNegativeButton(R$string.band_oobe_phone_wear_cancle, (DialogInterface.OnClickListener) null).setPositiveButton(R$string.band_settings_save, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.nr6
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    this.i.Ha(dialogInterface, i);
                }
            });
            AlertDialog alertDialogCreate = builder.create();
            this.x = alertDialogCreate;
            alertDialogCreate.setCanceledOnTouchOutside(true);
        }
        if (this.x.isShowing()) {
            return;
        }
        BaseSelectPicker baseSelectPicker2 = this.y;
        if (baseSelectPicker2 != null) {
            baseSelectPicker2.setSelectedIndex(this.r.getShockTimeIndex());
        }
        this.x.show();
        ml0.a(jf8.a(), this.x.getButton(-1), false);
    }

    @Override // com.oplus.aiunit.vision.uzl
    public void O2() {
        iin.e(this.mContext.getString(R$string.band_settings_toast_disconnected_with_watch));
        this.t.dismiss();
    }

    @Override // com.oplus.aiunit.vision.uzl
    public void c8(List<AlarmClockBean> list) {
        this.t.dismiss();
        setResult(-1);
        finish();
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(com.heytap.health.band.R$layout.band_clock_edit);
        initView();
        Aa();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        pz.i().m(this);
    }
}
