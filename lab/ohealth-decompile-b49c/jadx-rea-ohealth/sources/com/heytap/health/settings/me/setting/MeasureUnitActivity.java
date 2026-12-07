package com.heytap.health.settings.me.setting;

import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.R$string;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.v9k;

/* loaded from: classes11.dex */
public class MeasureUnitActivity extends BaseActivity implements View.OnClickListener {
    public static final String o = "com.heytap.health.settings.me.setting.MeasureUnitActivity";
    public ConstraintLayout i;
    public ConstraintLayout j;
    public RadioButton k;
    public RadioButton l;
    public Handler m;
    public HandlerThread n;

    public class a extends Handler {

        /* renamed from: com.heytap.health.settings.me.setting.MeasureUnitActivity$a$a, reason: collision with other inner class name */
        public class RunnableC0377a implements Runnable {
            public final /* synthetic */ String i;

            public RunnableC0377a(String str) {
                this.i = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                MeasureUnitActivity.this.pa(this.i);
            }
        }

        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            switch (message.what) {
                case 17:
                    hnh.m(v9k.a().getPackageName() + "_preferences").B("measure_unit", "metric_system");
                    break;
                case 18:
                    hnh.m(v9k.a().getPackageName() + "_preferences").B("measure_unit", "british_system");
                    break;
                case 19:
                    MeasureUnitActivity.this.runOnUiThread(new RunnableC0377a(hnh.m(v9k.a().getPackageName() + "_preferences").u("measure_unit", "0")));
                    break;
            }
        }
    }

    private void initView() {
        setContentView(R$layout.settings_activity_radio_select);
        this.i = (ConstraintLayout) findViewById(R$id.radio_1);
        this.j = (ConstraintLayout) findViewById(R$id.radio_2);
        ConstraintLayout constraintLayout = this.i;
        int i = R$id.radio_name;
        ((TextView) constraintLayout.findViewById(i)).setText(R$string.settings_metric_system);
        ((TextView) this.j.findViewById(i)).setText(R$string.settings_british_system);
        ConstraintLayout constraintLayout2 = this.i;
        int i2 = R$id.radio;
        this.k = (RadioButton) constraintLayout2.findViewById(i2);
        this.l = (RadioButton) this.j.findViewById(i2);
        this.i.setOnClickListener(this);
        this.j.setOnClickListener(this);
        this.k.setOnClickListener(this);
        this.l.setOnClickListener(this);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(R$string.settings_unit_of_measure);
        initToolbar(this.mToolbar, true);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.i) {
            this.k.setChecked(true);
            this.l.setChecked(false);
            qa(19);
            return;
        }
        if (view == this.j) {
            this.l.setChecked(true);
            this.k.setChecked(false);
            qa(20);
            return;
        }
        RadioButton radioButton = this.k;
        if (view == radioButton) {
            radioButton.setChecked(true);
            this.l.setChecked(false);
            qa(19);
        } else {
            RadioButton radioButton2 = this.l;
            if (view == radioButton2) {
                radioButton2.setChecked(true);
                this.k.setChecked(false);
                qa(20);
            }
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        initView();
        HandlerThread handlerThread = new HandlerThread("HandlerThread");
        this.n = handlerThread;
        handlerThread.start();
        a aVar = new a(this.n.getLooper());
        this.m = aVar;
        aVar.sendEmptyMessage(19);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.m.removeCallbacksAndMessages(null);
        this.m.getLooper().quit();
        this.n.quit();
    }

    public final void pa(String str) {
        if ("".equals(str) || "0".equals(str)) {
            this.m.sendEmptyMessage(17);
            this.k.setChecked(true);
            this.l.setChecked(false);
        } else if ("metric_system".equalsIgnoreCase(str)) {
            this.k.setChecked(true);
            this.l.setChecked(false);
        } else if ("british_system".equalsIgnoreCase(str)) {
            this.l.setChecked(true);
            this.k.setChecked(false);
        }
        f2b.o(o, "measureUnit = " + str);
    }

    public final void qa(int i) {
        if (i == 19) {
            this.m.sendEmptyMessage(17);
        } else {
            if (i != 20) {
                return;
            }
            this.m.sendEmptyMessage(18);
        }
    }
}
