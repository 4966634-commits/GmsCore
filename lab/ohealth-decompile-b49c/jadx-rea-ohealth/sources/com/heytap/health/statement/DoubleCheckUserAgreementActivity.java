package com.heytap.health.statement;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import com.heytap.health.SportHealthApplication;
import com.heytap.health.base.base.BaseActivity;
import com.oplus.aiunit.vision.e7o;
import com.oplus.aiunit.vision.ev9;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.j63;
import com.oplus.aiunit.vision.nl0;
import com.oplus.aiunit.vision.r2f;
import com.oplus.aiunit.vision.t5o;

/* loaded from: classes11.dex */
public class DoubleCheckUserAgreementActivity extends BaseActivity implements ev9 {
    public static final String k = "DoubleCheckUserAgreementActivity";
    public r2f i;
    public boolean j;

    private void pa() {
        this.i.i();
        f2b.o(k, "dismissDialog");
    }

    @Override // com.oplus.aiunit.vision.ev9
    public String B2() {
        String strA = nl0.a(SportHealthApplication.b().getApplicationContext());
        f2b.c(k, "DoubleCheckUserAgreementActivity getCurrentRegion countryCode = " + strA);
        return strA;
    }

    @Override // com.oplus.aiunit.vision.ev9
    public void V3() {
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        f2b.o(k, "onBackPress");
        pa();
        finish();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.i = new r2f(this);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        pa();
        this.i.h();
        f2b.o(k, "onDestroy");
    }

    @Override // android.app.Activity
    public void onRestart() {
        super.onRestart();
        pa();
        f2b.o(k, "onRestart");
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        f2b.o(k, "onStart");
        if (this.j) {
            this.i.p(this);
        } else {
            this.i.r(this, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.lh6
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    this.i.qa(dialogInterface, i);
                }
            });
        }
    }

    public final /* synthetic */ void qa(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        this.i.p(this);
        this.j = true;
    }

    @Override // com.oplus.aiunit.vision.ev9
    public void x9() {
        j63.j();
        e7o.h(this);
        t5o.g();
        finish();
    }
}
