package com.heytap.health.watch.music.transfer.manage;

import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$id;
import com.heytap.health.watch.music.BaseMusicActivity;
import com.heytap.health.watch.music.R$layout;
import com.heytap.health.watch.music.R$menu;
import com.heytap.health.watch.music.R$plurals;
import com.heytap.health.watch.music.R$string;
import com.heytap.health.watch.music.transfer.manage.MusicTransferAdapter;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jnc;
import com.oplus.aiunit.vision.ov5;
import com.oplus.aiunit.vision.ulc;
import com.oplus.aiunit.vision.vh6;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.yn7;
import java.util.List;

/* loaded from: classes2.dex */
public class MusicTransferActivity extends BaseMusicActivity implements MusicTransferAdapter.b {
    public View l;
    public Button m;
    public COUIRecyclerView n;
    public View o;
    public TextView p;

    @Nullable
    public MenuItem q;
    public MusicTransferAdapter r;

    private void Ca() {
        jnc.G(getMMac()).e.observe(this, new Observer() { // from class: com.oplus.aiunit.vision.moc
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.Da((List) obj);
            }
        });
        jnc.G(getMMac()).f.observe(this, new Observer() { // from class: com.oplus.aiunit.vision.noc
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.Ea((List) obj);
            }
        });
        jnc.G(getMMac()).l.observe(this, new Observer() { // from class: com.oplus.aiunit.vision.ooc
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.Fa((Integer) obj);
            }
        });
        jnc.G(getMMac()).m.observe(this, new Observer() { // from class: com.oplus.aiunit.vision.poc
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.Ga((yn7) obj);
            }
        });
        jnc.G(getMMac()).g.observe(this, new Observer() { // from class: com.oplus.aiunit.vision.qoc
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.Ha((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Da(List list) {
        this.r.v(list);
        if (list == null || list.isEmpty()) {
            this.o.setVisibility(0);
            this.n.setVisibility(8);
            MenuItem menuItem = this.q;
            if (menuItem != null) {
                menuItem.setVisible(false);
                return;
            }
            return;
        }
        this.o.setVisibility(8);
        this.n.setVisibility(0);
        MenuItem menuItem2 = this.q;
        if (menuItem2 != null) {
            menuItem2.setVisible(true);
            this.q.setTitle(getString(R$string.watch_music_cancel_transfer));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ea(List list) {
        if (list == null) {
            return;
        }
        this.r.u(list);
        this.m.setText(getResources().getQuantityString(R$plurals.watch_music_add_failed_warn, list.size(), Integer.valueOf(list.size())));
    }

    private void initView() {
        this.mToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.l = findViewById(com.heytap.health.watch.music.R$id.addFailWarnRl);
        this.m = (Button) findViewById(com.heytap.health.watch.music.R$id.failTitleBtn);
        this.n = (COUIRecyclerView) findViewById(com.heytap.health.watch.music.R$id.music_info_list_rv);
        this.o = findViewById(com.heytap.health.watch.music.R$id.empty_layout);
        this.p = (TextView) findViewById(com.heytap.health.watch.music.R$id.storageTipTv);
        this.mToolbar.setTitle(getString(R$string.watch_music_add_list));
        this.mToolbar.setIsTitleCenterStyle(false);
        initToolbar(this.mToolbar, true);
        this.n.setLayoutManager(new LinearLayoutManager(this));
        MusicTransferAdapter musicTransferAdapter = new MusicTransferAdapter(this);
        this.r = musicTransferAdapter;
        this.n.setAdapter(musicTransferAdapter);
        if (ulc.a(getMMac()).s2()) {
            this.p.setVisibility(8);
        } else {
            this.p.setVisibility(0);
        }
        this.m.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.loc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.lambda$initView$0(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(View view) {
        if (ov5.a(this, getMMac())) {
            jnc.G(getMMac()).B();
            jnc.G(getMMac()).e0();
        }
        vh6.c(view);
    }

    public final /* synthetic */ void Fa(Integer num) {
        this.p.setText(getString(ulc.a(getMMac()).H3(), num));
    }

    public final /* synthetic */ void Ga(yn7 yn7Var) {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        this.r.y(yn7Var);
    }

    public final /* synthetic */ void Ha(Boolean bool) {
        if (bool == null) {
            return;
        }
        this.l.setVisibility(bool.booleanValue() ? 0 : 8);
    }

    public final /* synthetic */ void Ia(DialogInterface dialogInterface, int i) {
        jnc.G(getMMac()).t();
        dialogInterface.dismiss();
        finish();
    }

    public final void Ja() throws Resources.NotFoundException {
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(this);
        cOUIAlertDialogBuilder.setTitle(getString(R$string.watch_music_cancel_add_tip)).setCancelable(false).setNegativeButton(getString(R$string.watch_music_keep_add), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.roc
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).setPositiveButton(getString(R$string.watch_music_confirm), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.soc
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.i.Ia(dialogInterface, i);
            }
        });
        cOUIAlertDialogBuilder.show();
    }

    @Override // com.heytap.health.watch.music.transfer.manage.MusicTransferAdapter.b
    public void aa(wmc wmcVar) {
        jnc.G(getMMac()).u(wmcVar);
    }

    @Override // com.heytap.health.watch.music.BaseMusicActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.watch.music.BaseMusicActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.watch_music_transfer_activity);
        initView();
        qa();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R$menu.watch_music_edit_menu, menu);
        this.q = menu.findItem(com.heytap.health.watch.music.R$id.menu_edit);
        Ca();
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) throws Resources.NotFoundException {
        if (menuItem.getItemId() != com.heytap.health.watch.music.R$id.menu_edit) {
            return super.onOptionsItemSelected(menuItem);
        }
        Ja();
        return true;
    }

    @Override // com.heytap.health.watch.music.BaseMusicActivity
    public void sa(boolean z) {
        if (z) {
            return;
        }
        f2b.c("MusicTransferActivity", "finish because music is uninstalled");
        finish();
    }
}
