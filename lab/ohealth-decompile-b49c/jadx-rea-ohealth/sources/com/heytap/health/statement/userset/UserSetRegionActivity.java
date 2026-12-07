package com.heytap.health.statement.userset;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.international.R;
import com.heytap.health.statement.UserAgreementActivity;
import com.oplus.aiunit.vision.bt;
import com.oplus.aiunit.vision.e8o;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.j63;

/* loaded from: classes11.dex */
public class UserSetRegionActivity extends BaseActivity {
    public AlertDialog i;
    public TextView j;
    public View k;
    public e8o l;
    public int m;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UserSetRegionActivity.this.ta();
        }
    }

    public class b implements DialogInterface.OnCancelListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            f2b.v("UserSetRegionActivity", "UserSetRegionActivity showUserSetDialog cancel");
            bt.j().i();
        }
    }

    public class c implements DialogInterface.OnClickListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            f2b.v("UserSetRegionActivity", "UserSetRegionActivity showUserSetDialog NegativeButton");
            bt.j().i();
        }
    }

    private void sa(String str) {
        f2b.o("UserSetRegionActivity", "UserSetRegionActivity startUserAgreementActivity");
        Intent intent = new Intent(this, (Class<?>) UserAgreementActivity.class);
        intent.putExtra("country_code", str);
        intent.putExtra("type", this.m);
        intent.putExtra("back_type", 1);
        startActivity(intent);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        f2b.v("UserSetRegionActivity", "UserSetRegionActivity onActivityResult ");
        if (i == 100 && i2 == -1 && intent != null) {
            va(intent.getStringExtra("extra_country_name"), intent.getStringExtra("extra_country_code"));
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        f2b.v("UserSetRegionActivity", "UserSetRegionActivity onBackPressed");
        bt.j().i();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.m = getIntent().getIntExtra("type", -1);
        f2b.o("UserSetRegionActivity", "UserSetRegionActivity onCreate mType =" + this.m);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        AlertDialog alertDialog = this.i;
        if (alertDialog != null) {
            alertDialog.dismiss();
            this.i = null;
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        ra();
    }

    public final /* synthetic */ void qa(DialogInterface dialogInterface, int i) {
        f2b.o("UserSetRegionActivity", "UserSetRegionActivity showUserSetDialog PositiveButton");
        e8o e8oVar = this.l;
        if (e8oVar == null || TextUtils.isEmpty(e8oVar.b())) {
            f2b.v("UserSetRegionActivity", "UserSetRegionActivity showUserSetDialog not select value!");
            bt.j().i();
            return;
        }
        f2b.c("UserSetRegionActivity", "UserSetRegionActivity showUserSetDialog mChosenCountry = " + this.l.a());
        j63.k(this.l.a());
        sa(this.l.a());
    }

    public final void ra() {
        AlertDialog alertDialog = this.i;
        if (alertDialog != null) {
            alertDialog.show();
            return;
        }
        View viewInflate = View.inflate(this, R.layout.app_dialog_user_set_region, null);
        this.j = (TextView) viewInflate.findViewById(R.id.country_name_tv);
        viewInflate.findViewById(R.id.choose_country_container).setOnClickListener(new a());
        AlertDialog alertDialogCreate = new COUIAlertDialogBuilder(this).setView(viewInflate).setNegativeButton(R.string.app_user_set_region_dialog_neg_button_title, new c()).setPositiveButton(R.string.app_user_set_region_dialog_pos_button_title, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.d8o
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.i.qa(dialogInterface, i);
            }
        }).setCancelable(false).setOnCancelListener(new b()).create();
        this.i = alertDialogCreate;
        alertDialogCreate.show();
        this.k = this.i.getButton(-1);
        ua();
    }

    public final void ta() {
        f2b.o("UserSetRegionActivity", "UserSetRegionActivity startUserSetRegionListActivity");
        startActivityForResult(new Intent(this, (Class<?>) UserRegionActivity.class), 100);
    }

    public final void ua() {
        if (this.k != null) {
            e8o e8oVar = this.l;
            this.k.setEnabled((e8oVar == null || TextUtils.isEmpty(e8oVar.a())) ? false : true);
        }
    }

    public final void va(String str, String str2) {
        f2b.c("UserSetRegionActivity", "UserSetRegionActivity updateUserSetRegion countryCode = " + str2);
        this.l = new e8o(str, str2, "");
        TextView textView = this.j;
        if (textView != null) {
            textView.setText(str);
        }
        ua();
    }
}
