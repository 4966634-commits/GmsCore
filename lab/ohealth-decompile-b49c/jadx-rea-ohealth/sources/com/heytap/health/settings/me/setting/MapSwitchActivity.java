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
public class MapSwitchActivity extends BaseActivity implements View.OnClickListener {
    public static final String o = "com.heytap.health.settings.me.setting.MapSwitchActivity";
    public ConstraintLayout i;
    public ConstraintLayout j;
    public RadioButton k;
    public RadioButton l;
    public Handler m;
    public HandlerThread n;

    public class a extends Handler {

        /* renamed from: com.heytap.health.settings.me.setting.MapSwitchActivity$a$a, reason: collision with other inner class name */
        public class RunnableC0376a implements Runnable {
            public final /* synthetic */ String i;

            public RunnableC0376a(String str) {
                this.i = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                MapSwitchActivity.this.pa(this.i);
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
                    hnh.m(v9k.a().getPackageName() + "_preferences").B("map", "gaode");
                    break;
                case 18:
                    hnh.m(v9k.a().getPackageName() + "_preferences").B("map", "Google");
                    break;
                case 19:
                    MapSwitchActivity.this.runOnUiThread(new RunnableC0376a(hnh.m(v9k.a().getPackageName() + "_preferences").u("map", "0")));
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
        ((TextView) constraintLayout.findViewById(i)).setText(R$string.settings_gaode_map);
        ((TextView) this.j.findViewById(i)).setText(R$string.settings_google_map);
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
        cOUIToolbar.setTitle(R$string.settings_map_switch);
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
            this.m.sendEmptyMessage(17);
            return;
        }
        if (view == this.j) {
            this.l.setChecked(true);
            this.k.setChecked(false);
            this.m.sendEmptyMessage(18);
            return;
        }
        RadioButton radioButton = this.k;
        if (view == radioButton) {
            radioButton.setChecked(true);
            this.l.setChecked(false);
            this.m.sendEmptyMessage(17);
        } else {
            RadioButton radioButton2 = this.l;
            if (view == radioButton2) {
                radioButton2.setChecked(true);
                this.k.setChecked(false);
                this.m.sendEmptyMessage(18);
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
        } else if ("gaode".equalsIgnoreCase(str)) {
            this.k.setChecked(true);
            this.l.setChecked(false);
        } else if ("Google".equalsIgnoreCase(str)) {
            this.l.setChecked(true);
            this.k.setChecked(false);
        }
        f2b.o(o, "mapSet = " + str);
    }
}
