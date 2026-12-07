package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.memory;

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
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$menu;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.base.BaseWatchFaceActivity;
import com.heytap.health.watch.watchface.business.album.bean.AlbumItem;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.memory.AlbumWatchFaceMemory2Adapter;
import com.oplus.aiunit.vision.ed0;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.o50;
import com.oplus.aiunit.vision.p50;
import com.oplus.aiunit.vision.rlp;
import com.oplus.aiunit.vision.s50;
import com.support.dialog.R$style;
import java.util.List;

/* loaded from: classes2.dex */
public class AlbumWatchFaceMemory2Activity extends BaseWatchFaceActivity<p50, o50> implements p50, AlbumWatchFaceMemory2Adapter.a {
    public View l;
    public MenuItem m;
    public RecyclerView n;
    public AlbumWatchFaceMemory2Adapter o;
    public AlertDialog p;

    private void xa() {
        setResult(-1, new Intent());
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void za(DialogInterface dialogInterface) {
        xa();
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.memory.AlbumWatchFaceMemory2Adapter.a
    public void K(int i, AlbumItem albumItem) {
        this.o.x(i);
        ((o50) this.k).r(i, albumItem);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.oplus.aiunit.vision.ip9
    public void h() {
        AlertDialog alertDialog = this.p;
        if (alertDialog != null && alertDialog.isShowing()) {
            this.p.dismiss();
        }
        y(false);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.oplus.aiunit.vision.ip9
    public void l() {
        if (this.p == null) {
            this.p = new COUIAlertDialogBuilder(this, R$style.COUIAlertDialog_Rotating).setCancelable(true).setTitle(R$string.watch_face_album_sync_tips).setCancelable(false).setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.oplus.aiunit.vision.m50
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    this.i.za(dialogInterface);
                }
            }).create();
        }
        ed0.a(this.p);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public View oa() {
        return View.inflate(this, R$layout.watch_face_activity_album_memory, null);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        xa();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R$menu.watch_face_memory_menu_finish, menu);
        MenuItem menuItemFindItem = menu.findItem(R$id.menu_submit);
        this.m = menuItemFindItem;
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
        if (rlp.l().q()) {
            iin.e(getString(R$string.watch_face_album_operate_no_allow));
        } else {
            ((o50) this.k).q();
        }
        return true;
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public void ta(Bundle bundle) {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getString(R$string.watch_face_album_memory_album));
        initToolbar(this.mToolbar, true);
        this.l = findViewById(R$id.ll_no_album);
        this.n = (RecyclerView) findViewById(R$id.gv_photo_list);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(1);
        this.n.setLayoutManager(linearLayoutManager);
        AlbumWatchFaceMemory2Adapter albumWatchFaceMemory2Adapter = new AlbumWatchFaceMemory2Adapter(this, null, 0);
        this.o = albumWatchFaceMemory2Adapter;
        this.n.setAdapter(albumWatchFaceMemory2Adapter);
        this.o.setOnItemClickListener(this);
    }

    @Override // com.oplus.aiunit.vision.p50
    public void y(boolean z) {
        this.m.setEnabled(z);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    /* renamed from: ya, reason: merged with bridge method [inline-methods] */
    public o50 sa() {
        return new s50();
    }

    @Override // com.oplus.aiunit.vision.p50
    public void z(List<AlbumItem> list, int i) {
        if (list == null || list.size() <= 0) {
            this.l.setVisibility(0);
            this.n.setVisibility(8);
        } else {
            this.l.setVisibility(8);
            this.n.setVisibility(0);
        }
        this.o.x(i);
        this.o.t(list);
    }
}
