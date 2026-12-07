package com.heytap.health.watch.watchface.business.album.business.memory;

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
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$menu;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.base.BaseWatchFaceActivity;
import com.heytap.health.watch.watchface.business.album.bean.AlbumItem;
import com.heytap.health.watch.watchface.business.album.business.memory.AlbumWatchFaceMemoryAdapter;
import com.oplus.aiunit.vision.a60;
import com.oplus.aiunit.vision.af2;
import com.oplus.aiunit.vision.g60;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.rlp;
import com.oplus.aiunit.vision.y50;
import java.util.List;

/* loaded from: classes2.dex */
public class AlbumWatchFaceMemoryActivity extends BaseWatchFaceActivity<a60, y50> implements a60, AlbumWatchFaceMemoryAdapter.a {
    public View l;
    public MenuItem m;
    public RecyclerView n;
    public AlbumWatchFaceMemoryAdapter o;
    public AlertDialog p;

    @Override // com.heytap.health.watch.watchface.business.album.business.memory.AlbumWatchFaceMemoryAdapter.a
    public void K(int i, AlbumItem albumItem) {
        this.o.x(i);
        ((y50) this.k).q(i, albumItem);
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
        AlertDialog alertDialog = this.p;
        if (alertDialog != null) {
            af2.a.e(alertDialog);
            return;
        }
        AlertDialog alertDialogB = af2.a.b(this, R$string.watch_face_album_sync_tips);
        this.p = alertDialogB;
        alertDialogB.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.oplus.aiunit.vision.u50
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.i.ya(dialogInterface);
            }
        });
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public View oa() {
        return View.inflate(this, R$layout.watch_face_activity_album_memory, null);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        setResult(-1, new Intent());
        finish();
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
            ((y50) this.k).r();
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
        AlbumWatchFaceMemoryAdapter albumWatchFaceMemoryAdapter = new AlbumWatchFaceMemoryAdapter(this, null, 0);
        this.o = albumWatchFaceMemoryAdapter;
        this.n.setAdapter(albumWatchFaceMemoryAdapter);
        this.o.setOnItemClickListener(this);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    /* renamed from: xa, reason: merged with bridge method [inline-methods] */
    public y50 sa() {
        return new g60();
    }

    @Override // com.oplus.aiunit.vision.a60
    public void y(boolean z) {
        this.m.setEnabled(z);
    }

    public final /* synthetic */ void ya(DialogInterface dialogInterface) {
        onBackPressed();
    }

    @Override // com.oplus.aiunit.vision.a60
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
