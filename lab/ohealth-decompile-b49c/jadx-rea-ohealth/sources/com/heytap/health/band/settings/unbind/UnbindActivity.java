package com.heytap.health.band.settings.unbind;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.band.R$id;
import com.heytap.health.band.R$layout;
import com.heytap.health.band.R$string;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.view.dialog.AlertDismissDialog;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.ed0;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gzn;
import com.oplus.aiunit.vision.izn;
import com.oplus.aiunit.vision.qec;
import com.oplus.aiunit.vision.qzn;
import com.oplus.aiunit.vision.v68;
import com.support.dialog.R$style;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

/* loaded from: classes8.dex */
public class UnbindActivity extends BaseActivity implements izn {
    public gzn i;
    public v68 j;
    public AlertDialog k;
    public int l = 1;
    public int m;
    public String n;
    public String o;

    public final /* synthetic */ void Aa(DialogInterface dialogInterface, int i) {
        Ja(R$string.band_settings_unbinding_text_new);
        int i2 = this.l | 8;
        this.l = i2;
        this.i.p(i2);
        dxg.f("630507");
    }

    public final /* synthetic */ void Ba(DialogInterface dialogInterface, int i) {
        finish();
        dxg.f("630508");
    }

    public void Ca() {
        Ga();
        dxg.f("630506");
    }

    public void Da() {
        this.l |= 16;
        Ha();
        dxg.f("630504");
    }

    public final void Ea(ListView listView) {
        ListAdapter adapter = listView.getAdapter();
        if (adapter == null) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = null;
        View view = adapter.getView(0, null, listView);
        if (view == null) {
            f2b.f("itemView is null ");
            return;
        }
        view.measure(0, 0);
        int measuredHeight = view.getMeasuredHeight();
        int count = adapter.getCount();
        if (count <= 5) {
            layoutParams = new LinearLayout.LayoutParams(-1, measuredHeight * count);
        } else if (count > 5) {
            layoutParams = new LinearLayout.LayoutParams(-1, measuredHeight * 5);
        }
        listView.setLayoutParams(layoutParams);
    }

    @Override // com.oplus.aiunit.vision.izn
    public void F() {
        f2b.c("UnbindActivity", " cancelUnbindingDialog");
        AlertDialog alertDialog = this.k;
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        this.k.cancel();
    }

    public final void Fa() {
        AlertDialog alertDialogCreate = new AlertDismissDialog.Builder(this).setTitle(R$string.band_settings_delete_nfc_text).setMessage(R$string.band_settings_delete_nfc_hint_new).setPositiveButton(R$string.band_settings_button_delete, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.dzn
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.i.ya(dialogInterface, i);
            }
        }).setNegativeButton(R$string.band_settings_button_cancel, null).create();
        alertDialogCreate.setCancelable(false);
        alertDialogCreate.setCanceledOnTouchOutside(false);
        alertDialogCreate.show();
    }

    public final void Ga() {
        boolean z;
        View viewInflate = getLayoutInflater().inflate(R$layout.band_settings_dialog_migrate_cards_view, (ViewGroup) null, false);
        ListView listView = (ListView) viewInflate.findViewById(R$id.cards_view);
        listView.setDivider(null);
        List<String> listI = this.i.i();
        if (listI == null || listI.isEmpty()) {
            z = false;
        } else {
            listView.setAdapter((ListAdapter) new ArrayAdapter(this, R$layout.band_settings_dialog_migrate_card_item, R$id.card_name, listI));
            Ea(listView);
            z = true;
        }
        COUIAlertDialogBuilder negativeButton = new AlertDismissDialog.Builder(this).setTitle(R$string.band_settings_migrate_nfc_text).setMessage(R$string.band_settings_migrate_nfc_hint).setPositiveButton(R$string.band_settings_button_migrate, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.ezn
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.i.za(dialogInterface, i);
            }
        }).setNegativeButton(R$string.band_settings_button_cancel, null);
        if (z) {
            negativeButton.setView(viewInflate);
        }
        AlertDialog alertDialogCreate = negativeButton.create();
        alertDialogCreate.setCancelable(false);
        alertDialogCreate.setCanceledOnTouchOutside(false);
        alertDialogCreate.show();
    }

    public void Ha() {
        AlertDismissDialog.Builder builder = new AlertDismissDialog.Builder(this);
        builder.setTitle(qec.a(ua()));
        AlertDialog alertDialogCreate = builder.setPositiveButton(R$string.band_settings_unbind_text_01, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.bzn
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.i.Aa(dialogInterface, i);
            }
        }).setNegativeButton(R$string.band_settings_unbinding_cancel_new, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.czn
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.i.Ba(dialogInterface, i);
            }
        }).create();
        alertDialogCreate.setCancelable(false);
        alertDialogCreate.setCanceledOnTouchOutside(false);
        alertDialogCreate.show();
    }

    public final void Ia() throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        if (xa()) {
            Ka("com.heytap.health.band.settings.unbind.UnbindNfcCardFragment");
        } else {
            Ha();
        }
    }

    public final void Ja(@StringRes int i) {
        f2b.c("UnbindActivity", " showUnbindingDialog");
        AlertDialog alertDialogCreate = new COUIAlertDialogBuilder(this, R$style.COUIAlertDialog_Rotating).setTitle(i).setCancelable(false).create();
        this.k = alertDialogCreate;
        ed0.a(alertDialogCreate);
    }

    public final void Ka(String str) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        this.o = str;
        BaseFragment baseFragmentB = this.j.b(R$id.content_fragment, str);
        if (baseFragmentB != null) {
            f2b.c("UnbindActivity", " show fragment: " + str);
            this.j.f(baseFragmentB);
        }
    }

    @Override // com.oplus.aiunit.vision.izn
    public void R() {
        finish();
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.band_settings_activity_unbind);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(R$string.band_settings_unbind_text_01);
        initToolbar(this.mToolbar, true);
        ta();
        this.i = new qzn(this, this.n);
        this.j = new v68(getSupportFragmentManager());
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.l = 1;
        this.i.h();
        F();
        super.onDestroy();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        super.onStart();
        String str = this.o;
        if (str != null) {
            Ka(str);
        } else {
            Ia();
        }
    }

    public void sa() {
        Fa();
        dxg.f("630505");
    }

    public final void ta() {
        Intent intent = getIntent();
        if (intent != null) {
            try {
                this.n = intent.getStringExtra("settingsDeviceMac");
                this.m = intent.getIntExtra("have_nfc", 0);
            } catch (Exception unused) {
            }
            f2b.c("UnbindActivity", " mUnbindMac:" + this.n + " checkNfcResult:" + this.m);
        }
    }

    public final boolean ua() {
        return false;
    }

    public boolean va() {
        return false;
    }

    public boolean wa() {
        return false;
    }

    public final boolean xa() {
        return va() || wa();
    }

    public final /* synthetic */ void ya(DialogInterface dialogInterface, int i) {
        this.l |= 32;
        Ha();
    }

    public final /* synthetic */ void za(DialogInterface dialogInterface, int i) {
        Ja(R$string.band_settings_migrating_text);
        this.i.j();
    }
}
