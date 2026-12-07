package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.edit;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.view.RecyclerTopLineView;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$menu;
import com.heytap.health.watch.watchface.R$plurals;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.base.BaseDeviceInfoActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.edit.EditWatchFace2Adapter;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.utils.SimpleItemTouchHelperCallBack;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.oplus.aiunit.vision.fs6;
import com.oplus.aiunit.vision.gs6;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.ks6;
import com.oplus.aiunit.vision.ph6;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.wp9;
import java.util.List;

@Route(path = "/watch_face/v1/main/edit/WatchFaceEditWatchPanelActivity")
/* loaded from: classes2.dex */
public class EditWatchFace2Activity extends BaseDeviceInfoActivity<gs6, fs6> implements gs6, wp9, EditWatchFace2Adapter.a {
    public MenuItem m;
    public EditWatchFace2Adapter n;
    public ItemTouchHelper o;

    private void j0() {
        new COUIAlertDialogBuilder(this).setTitle(getResources().getQuantityString(R$plurals.watch_face_remove_form_my_title_format, ((fs6) this.k).u())).setPositiveButton(getString(R$string.watch_face_remove_form_my), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.as6
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.i.Ba(dialogInterface, i);
            }
        }).setNegativeButton(getString(R$string.watch_face_cancel), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.bs6
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).create().show();
    }

    public final /* synthetic */ void Aa(boolean z) {
        MenuItem menuItem = this.m;
        if (menuItem != null) {
            menuItem.setEnabled(z);
            this.m.getIcon().setAlpha(z ? 255 : 76);
        }
    }

    public final /* synthetic */ void Ba(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((fs6) this.k).t();
    }

    @Override // com.oplus.aiunit.vision.gs6
    public void H9(final boolean z) {
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.cs6
            @Override // java.lang.Runnable
            public final void run() {
                this.i.Aa(z);
            }
        });
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.edit.EditWatchFace2Adapter.a
    public void b(RecyclerView.ViewHolder viewHolder) {
        this.o.startDrag(viewHolder);
        ((EditWatchFace2Adapter.EditViewHolder) viewHolder).m.setVisibility(8);
    }

    @Override // com.oplus.aiunit.vision.wp9
    public void d0(int i, boolean z) {
        ((fs6) this.k).v(i, z);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseDeviceInfoActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public View oa() {
        return LayoutInflater.from(this).inflate(R$layout.watch_face_activity_edit_watch_faces, (ViewGroup) null);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R$menu.watch_face_editv2_menu_delete, menu);
        this.m = menu.findItem(R$id.menu_del);
        H9(false);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            onBackPressed();
            return true;
        }
        if (menuItem.getItemId() == R$id.menu_del) {
            if (ph6.c()) {
                return true;
            }
            j0();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public void ra(Bundle bundle) {
        super.ra(bundle);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public void ta(Bundle bundle) {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getResources().getString(R$string.watch_face_edit_watch_faces));
        initToolbar(this.mToolbar, true);
        RecyclerView recyclerView = (RecyclerView) findViewById(R$id.rv_watch_theme);
        ((RecyclerTopLineView) findViewById(R$id.v_top_line)).b(this, recyclerView);
        rlo.d(this, recyclerView);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.n = new EditWatchFace2Adapter(this, this, this);
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new SimpleItemTouchHelperCallBack(this.n));
        this.o = itemTouchHelper;
        itemTouchHelper.attachToRecyclerView(recyclerView);
        recyclerView.setAdapter(this.n);
    }

    @Override // com.oplus.aiunit.vision.gs6
    public void updateData(List<BaseWatchFaceBean> list) {
        hnp.a("EditWatchFace2Activity", "[updateData] favorites " + list);
        this.n.E(list);
        this.n.notifyDataSetChanged();
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.edit.EditWatchFace2Adapter.a
    public void x2(List<BaseWatchFaceBean> list) {
        ((fs6) this.k).w(list);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    /* renamed from: za, reason: merged with bridge method [inline-methods] */
    public fs6 sa() {
        return new ks6();
    }
}
