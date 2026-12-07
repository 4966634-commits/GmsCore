package com.heytap.health.settings.watch.unbind;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.device_settings.impl.R$string;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.ed0;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fzn;
import com.oplus.aiunit.vision.hzn;
import com.oplus.aiunit.vision.i1f;
import com.oplus.aiunit.vision.pzn;
import com.oplus.aiunit.vision.v68;
import com.support.dialog.R$style;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

/* loaded from: classes11.dex */
public class UnbindActivity extends BaseActivity implements hzn {
    public fzn i;
    public v68 j;
    public AlertDialog k;
    public int l = 1;
    public boolean m;
    public int n;
    public String o;
    public String p;
    public int q;
    public String r;

    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
            UnbindActivity.this.finish();
            dxg.f("630508");
        }
    }

    public class b implements DialogInterface.OnClickListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
            UnbindActivity.this.Ka(R$string.settings_unbinding_text_new);
            UnbindActivity.this.l |= 8;
            UnbindActivity.this.i.p(UnbindActivity.this.l);
            dxg.f("630507");
        }
    }

    public class c implements DialogInterface.OnClickListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
        }
    }

    public class d implements DialogInterface.OnClickListener {
        public d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
            UnbindActivity.this.l |= 4;
            UnbindActivity.this.Ia();
        }
    }

    public class e implements DialogInterface.OnClickListener {
        public e() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
        }
    }

    public class f implements DialogInterface.OnClickListener {
        public f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
            dialogInterface.dismiss();
            UnbindActivity.this.l |= 32;
            if (UnbindActivity.this.m) {
                UnbindActivity.this.La("com.heytap.health.settings.watch.unbind.UnbindEsimFragment");
            } else {
                UnbindActivity.this.Ia();
            }
        }
    }

    public class g implements DialogInterface.OnClickListener {
        public g() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
        }
    }

    public class h implements DialogInterface.OnClickListener {
        public h() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
            UnbindActivity.this.Ka(com.heytap.health.settings.R$string.settings_migrating_text);
            UnbindActivity.this.i.j();
        }
    }

    private boolean Aa() {
        return ya() || za();
    }

    private void Ea(ListView listView) {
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

    private void Ga() {
        AlertDialog alertDialogCreate = new COUIAlertDialogBuilder(this).setTitle(com.heytap.health.settings.R$string.settings_delete_nfc_text).setMessage(com.heytap.health.settings.R$string.settings_delete_nfc_hint_new).setPositiveButton(com.heytap.health.settings.R$string.settings_button_delete, new f()).setNegativeButton(com.heytap.health.settings.R$string.settings_button_cancel, new e()).create();
        alertDialogCreate.setCancelable(false);
        alertDialogCreate.setCanceledOnTouchOutside(false);
        alertDialogCreate.show();
    }

    private void Ha() {
        boolean z;
        View viewInflate = getLayoutInflater().inflate(R$layout.settings_dialog_migrate_cards_view, (ViewGroup) null, false);
        ListView listView = (ListView) viewInflate.findViewById(R$id.cards_view);
        listView.setDivider(null);
        List<String> listI = this.i.i();
        if (listI == null || listI.isEmpty()) {
            z = false;
        } else {
            listView.setAdapter((ListAdapter) new ArrayAdapter(this, R$layout.settings_dialog_migrate_card_item, R$id.card_name, listI));
            Ea(listView);
            z = true;
        }
        COUIAlertDialogBuilder negativeButton = new COUIAlertDialogBuilder(this).setTitle(com.heytap.health.settings.R$string.settings_migrate_nfc_text).setMessage(com.heytap.health.settings.R$string.settings_migrate_nfc_hint).setPositiveButton(com.heytap.health.settings.R$string.settings_button_migrate, new h()).setNegativeButton(com.heytap.health.settings.R$string.settings_button_cancel, new g());
        if (z) {
            negativeButton.setView(viewInflate);
        }
        AlertDialog alertDialogCreate = negativeButton.create();
        alertDialogCreate.setCancelable(false);
        alertDialogCreate.setCanceledOnTouchOutside(false);
        alertDialogCreate.show();
    }

    private void Ja() throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        if (Aa()) {
            La("com.heytap.health.settings.watch.unbind.UnbindNfcCardFragment");
        } else if (this.m) {
            La("com.heytap.health.settings.watch.unbind.UnbindEsimFragment");
        } else {
            Ia();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ka(@NonNull int i) {
        f2b.c("UnbindActivity", " showUnbindingDialog");
        AlertDialog alertDialogCreate = new COUIAlertDialogBuilder(this, R$style.COUIAlertDialog_Rotating).setTitle(i).setCancelable(false).create();
        this.k = alertDialogCreate;
        ed0.a(alertDialogCreate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void La(String str) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        this.p = str;
        BaseFragment baseFragmentB = this.j.b(R$id.content_fragment, str);
        if (baseFragmentB != null) {
            f2b.c("UnbindActivity", " show fragment: " + str);
            this.j.f(baseFragmentB);
        }
    }

    private void wa() {
        Intent intent = getIntent();
        if (intent != null) {
            this.o = intent.getStringExtra("settingsDeviceMac");
            this.q = intent.getIntExtra("settginsDeviceType", 0);
            this.r = intent.getStringExtra("settingsDeviceMacType");
            this.m = intent.getBooleanExtra("have_esim", false);
            this.n = intent.getIntExtra("have_nfc", 0);
            f2b.c("UnbindActivity", " mUnbindMac:" + this.o + " checkHaveEsim:" + this.m + " checkNfcResult:" + this.n);
        }
    }

    private boolean xa() {
        return false;
    }

    public void Ba() {
        Ha();
        dxg.f("630506");
    }

    public void Ca() {
        this.l |= 2;
        Ia();
        dxg.f("630502");
    }

    public void Da() throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        this.l |= 16;
        if (this.m) {
            La("com.heytap.health.settings.watch.unbind.UnbindEsimFragment");
        } else {
            Ia();
            dxg.f("630504");
        }
    }

    @Override // com.oplus.aiunit.vision.hzn
    public void F() {
        f2b.c("UnbindActivity", " cancelUnbindingDialog");
        AlertDialog alertDialog = this.k;
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        this.k.cancel();
    }

    public final void Fa() {
        AlertDialog alertDialogCreate = new COUIAlertDialogBuilder(this).setTitle(com.heytap.health.settings.R$string.settings_delete_sim_text).setMessage(com.heytap.health.settings.R$string.settings_delete_sim_hint_01).setPositiveButton(com.heytap.health.settings.R$string.settings_button_delete, new d()).setNegativeButton(com.heytap.health.settings.R$string.settings_button_cancel, new c()).create();
        alertDialogCreate.setCancelable(false);
        alertDialogCreate.setCanceledOnTouchOutside(false);
        alertDialogCreate.show();
    }

    public void Ia() {
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(this);
        if (xa()) {
            if (i1f.c()) {
                cOUIAlertDialogBuilder.setTitle(R$string.settings_unbind_hint_tip_i);
            } else {
                cOUIAlertDialogBuilder.setTitle(com.heytap.health.settings.R$string.settings_unbind_hint_nfc_new);
            }
        } else if (i1f.c()) {
            cOUIAlertDialogBuilder.setTitle(R$string.settings_unbind_hint_tip_i);
        } else {
            cOUIAlertDialogBuilder.setTitle(com.heytap.health.settings.R$string.settings_unbind_hint_new);
        }
        AlertDialog alertDialogCreate = cOUIAlertDialogBuilder.setPositiveButton(R$string.settings_unbind_text_01, new b()).setNegativeButton(com.heytap.health.settings.R$string.settings_unbinding_cancel_new, new a()).create();
        alertDialogCreate.setCancelable(false);
        alertDialogCreate.setCanceledOnTouchOutside(false);
        alertDialogCreate.show();
    }

    @Override // com.oplus.aiunit.vision.hzn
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
        setContentView(R$layout.settings_activity_unbind);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(R$string.settings_unbind_text_01);
        initToolbar(this.mToolbar, true);
        wa();
        this.i = new pzn(this, this.o, this.r);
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
        String str = this.p;
        if (str != null) {
            La(str);
        } else {
            Ja();
        }
    }

    public void ua() {
        Fa();
        dxg.f("630503");
    }

    public void va() {
        Ga();
        dxg.f("630505");
    }

    public boolean ya() {
        return false;
    }

    public boolean za() {
        return false;
    }
}
