package com.heytap.health;

import android.content.Intent;
import android.graphics.drawable.Animatable;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.button.COUIButton;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.international.R;
import com.oplus.aiunit.vision.u1;

@Route(path = "/app/NetAnomalyActivity")
/* loaded from: classes8.dex */
public class NetAnomalyActivity extends BaseActivity {
    public COUIButton i;
    public ImageView j;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void pa(View view) {
        Intent intent = new Intent("android.settings.WIFI_SETTINGS");
        intent.setFlags(268435456);
        startActivity(intent);
        finish();
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.app_activity_net_anomaly);
        u1.c().e(this);
        ImageView imageView = (ImageView) findViewById(R.id.setNet);
        this.j = imageView;
        Object drawable = imageView.getDrawable();
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).start();
        }
        COUIButton cOUIButton = (COUIButton) findViewById(R.id.go_setting);
        this.i = cOUIButton;
        cOUIButton.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.sqc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.pa(view);
            }
        });
    }
}
