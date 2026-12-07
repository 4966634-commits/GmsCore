package com.heytap.health.watch0.watchface.business.album.business.memory;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.watch0.watchface.R$id;
import com.heytap.health.watch0.watchface.R$layout;
import com.heytap.health.watch0.watchface.R$menu;
import com.heytap.health.watch0.watchface.R$string;
import com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity;
import com.heytap.health.watch0.watchface.business.album.bean.AlbumItem;
import com.heytap.health.watch0.watchface.business.album.business.memory.AlbumWatchFaceMemoryAdapter;
import com.oplus.aiunit.vision.af2;
import com.oplus.aiunit.vision.f60;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.j00;
import com.oplus.aiunit.vision.ulp;
import com.oplus.aiunit.vision.x50;
import com.oplus.aiunit.vision.z50;
import java.util.List;

/* loaded from: classes2.dex */
public class AlbumWatchFaceMemoryActivity extends BaseWatchFaceActivity<z50, x50> implements z50, AlbumWatchFaceMemoryAdapter.a {
    public View k;
    public MenuItem l;
    public RecyclerView m;
    public AlbumWatchFaceMemoryAdapter n;
    public AlertDialog o;

    private void ua() {
        setResult(-1, new Intent());
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void wa(DialogInterface dialogInterface) {
        ua();
    }

    @Override // com.heytap.health.watch0.watchface.business.album.business.memory.AlbumWatchFaceMemoryAdapter.a
    public void X1(int i, AlbumItem albumItem) {
        this.n.x(i);
        ((x50) this.j).p(i, albumItem);
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity, com.oplus.aiunit.vision.hp9
    public void h() {
        AlertDialog alertDialog = this.o;
        if (alertDialog != null && alertDialog.isShowing()) {
            this.o.dismiss();
        }
        y(false);
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity, com.oplus.aiunit.vision.hp9
    public void l() {
        if (this.o == null) {
            AlertDialog alertDialogB = af2.a.b(this, R$string.watch_face_album_sync_tips);
            this.o = alertDialogB;
            alertDialogB.setCancelable(true);
            this.o.setCanceledOnTouchOutside(false);
            this.o.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.oplus.aiunit.vision.t50
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    this.i.wa(dialogInterface);
                }
            });
        }
        this.o.show();
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity
    public View oa() {
        return View.inflate(this, R$layout.watch_face_op_activity_album_memory, null);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        ua();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R$menu.watch_face_memory_menu_finish, menu);
        MenuItem menuItemFindItem = menu.findItem(R$id.menu_submit);
        this.l = menuItemFindItem;
        menuItemFindItem.setEnabled(false);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == 16908332) {
            onBackPressed();
            return true;
        }
        if (itemId != R$id.menu_submit) {
            return super.onOptionsItemSelected(menuItem);
        }
        if (!j00.c(this)) {
            return true;
        }
        if (ulp.g().k()) {
            iin.e(getString(R$string.watch_face_album_operate_no_allow));
        } else {
            ((x50) this.j).q();
        }
        return true;
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity
    public void sa(Bundle bundle) {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getString(R$string.watch_face_album_memory_album));
        initToolbar(this.mToolbar, true);
        this.k = findViewById(R$id.ll_no_album);
        this.m = (RecyclerView) findViewById(R$id.gv_photo_list);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(1);
        this.m.setLayoutManager(linearLayoutManager);
        AlbumWatchFaceMemoryAdapter albumWatchFaceMemoryAdapter = new AlbumWatchFaceMemoryAdapter(this, null, 0);
        this.n = albumWatchFaceMemoryAdapter;
        this.m.setAdapter(albumWatchFaceMemoryAdapter);
        this.n.setOnItemClickListener(this);
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity
    /* renamed from: va, reason: merged with bridge method [inline-methods] */
    public x50 ra() {
        return new f60();
    }

    @Override // com.oplus.aiunit.vision.z50
    public void y(boolean z) {
        this.l.setEnabled(z);
    }

    @Override // com.oplus.aiunit.vision.z50
    public void z(List<AlbumItem> list, int i) {
        if (list == null || list.size() <= 0) {
            this.k.setVisibility(0);
            this.m.setVisibility(8);
        } else {
            this.k.setVisibility(8);
            this.m.setVisibility(0);
        }
        this.n.x(i);
        this.n.t(list);
    }
}
