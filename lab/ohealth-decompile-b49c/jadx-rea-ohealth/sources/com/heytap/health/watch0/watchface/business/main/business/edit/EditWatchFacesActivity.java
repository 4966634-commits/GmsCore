package com.heytap.health.watch0.watchface.business.main.business.edit;

import android.content.DialogInterface;
import android.content.res.Resources;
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
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.view.dialog.AlertDismissDialog;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch0.watchface.R$id;
import com.heytap.health.watch0.watchface.R$layout;
import com.heytap.health.watch0.watchface.R$menu;
import com.heytap.health.watch0.watchface.R$plurals;
import com.heytap.health.watch0.watchface.R$string;
import com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity;
import com.heytap.health.watch0.watchface.business.main.adapter.EditWatchFacesAdapter;
import com.heytap.health.watch0.watchface.business.main.callback.SimpleItemTouchHelperCallBack;
import com.heytap.health.watch0.watchface.datamanager.base.BaseWatchFaceBean;
import com.oplus.aiunit.vision.bt3;
import com.oplus.aiunit.vision.g7l;
import com.oplus.aiunit.vision.gvo;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.j8m;
import com.oplus.aiunit.vision.ps6;
import com.oplus.aiunit.vision.qs6;
import com.oplus.aiunit.vision.rnp;
import com.oplus.aiunit.vision.rs6;
import com.oplus.aiunit.vision.vp9;
import com.oplus.aiunit.vision.zv4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

@Route(path = "/watch_face_oplus/main/edit/EditWatchPanelActivity")
/* loaded from: classes2.dex */
public class EditWatchFacesActivity extends BaseWatchFaceActivity<qs6, ps6> implements qs6, vp9, EditWatchFacesAdapter.c, zv4 {
    public MenuItem k;
    public EditWatchFacesAdapter l;
    public ItemTouchHelper m;
    public List<BaseWatchFaceBean> n = new ArrayList();
    public Proto.DeviceInfo o;

    private void j0() {
        new AlertDismissDialog.Builder(this).setTitle(getResources().getQuantityString(R$plurals.watch_face_remove_form_my_title, this.n.size())).setPositiveButton(getString(R$string.watch_face_remove_form_my), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.ls6
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.i.za(dialogInterface, i);
            }
        }).setNegativeButton(getString(R$string.watch_face_cancel), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.ms6
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).create().show();
    }

    private void wa() throws Resources.NotFoundException {
        if (this.n.size() == 0) {
            Aa(this.n.size());
            return;
        }
        List<BaseWatchFaceBean> listF = rnp.j().f();
        Iterator<BaseWatchFaceBean> it = this.n.iterator();
        while (it.hasNext()) {
            BaseWatchFaceBean next = it.next();
            if (listF.contains(next)) {
                listF.get(listF.indexOf(next)).setSelected(next.isSelected());
            } else {
                hnp.a("EditWatchFacesActivity", "[compareAndClearList] remove " + next);
                it.remove();
            }
        }
        if (this.n.size() == listF.size()) {
            Iterator<BaseWatchFaceBean> it2 = this.n.iterator();
            while (it2.hasNext()) {
                if (it2.next().isCurrent()) {
                    it2.remove();
                }
            }
        }
        Aa(this.n.size());
    }

    public final void Aa(int i) throws Resources.NotFoundException {
        String string;
        if (this.k == null) {
            return;
        }
        if (i == 0) {
            string = getResources().getString(R$string.watch_face_album_remove_photo);
            this.k.setEnabled(false);
        } else {
            string = String.format(Locale.getDefault(), getResources().getString(R$string.watch_face_delete_amount), Integer.valueOf(this.n.size()));
            this.k.setEnabled(true);
        }
        this.k.setTitle(string);
    }

    @Override // com.oplus.aiunit.vision.qs6
    public void Q9() {
    }

    @Override // com.heytap.health.watch0.watchface.business.main.adapter.EditWatchFacesAdapter.c
    public void R4() {
        if (bt3.c()) {
            ((ps6) this.j).s();
        } else {
            ((ps6) this.j).r();
        }
    }

    @Override // com.heytap.health.watch0.watchface.business.main.adapter.EditWatchFacesAdapter.c
    public void b(RecyclerView.ViewHolder viewHolder) {
        this.m.startDrag(viewHolder);
    }

    @Override // com.oplus.aiunit.vision.vp9
    public void d0(int i, boolean z) throws Resources.NotFoundException {
        List<BaseWatchFaceBean> listF = rnp.j().f();
        if (i > listF.size() - 1) {
            hnp.g("EditWatchFacesActivity", "[onCheckBoxClick] position overload list size and return");
            return;
        }
        BaseWatchFaceBean baseWatchFaceBean = listF.get(i);
        baseWatchFaceBean.setSelected(z);
        if (!z) {
            this.n.remove(baseWatchFaceBean);
        } else {
            if (this.n.size() + 1 == listF.size()) {
                baseWatchFaceBean.setSelected(false);
                this.l.A();
                iin.e(getString(R$string.watch_face_edit_delete_max_tips));
                return;
            }
            this.n.add(baseWatchFaceBean);
        }
        Aa(this.n.size());
    }

    @Override // com.oplus.aiunit.vision.zv4
    public void g8(final int i, int i2) {
        hnp.d("EditWatchFacesActivity", "[onDataChanged] --> need update, status = " + i);
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.ns6
            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                this.i.ya(i);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.zv4
    public String getDeviceMac() {
        return this.o.getDeviceMac();
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity
    public View oa() {
        return LayoutInflater.from(this).inflate(R$layout.watch_face_op_activity_edit_watch_faces, (ViewGroup) null);
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.o = rnp.j().e();
        rnp.j().m(this);
        g7l.a(6, 2);
        j8m.c().h(gvo.a());
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R$menu.watch_face_oplus_menu_overview_edit, menu);
        MenuItem menuItemFindItem = menu.findItem(R$id.menu_submit);
        this.k = menuItemFindItem;
        menuItemFindItem.setEnabled(false);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        rnp.j().n(this);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            onBackPressed();
            return true;
        }
        if (menuItem.getItemId() == R$id.menu_submit) {
            j0();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity
    public void qa(Bundle bundle) {
        super.qa(bundle);
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity
    public void sa(Bundle bundle) {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getResources().getString(R$string.watch_face_edit_watch_faces));
        initToolbar(this.mToolbar, true);
        RecyclerView recyclerView = (RecyclerView) findViewById(R$id.rv_watch_theme);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.l = new EditWatchFacesAdapter(this, this, this);
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new SimpleItemTouchHelperCallBack(this.l));
        this.m = itemTouchHelper;
        itemTouchHelper.attachToRecyclerView(recyclerView);
        recyclerView.setAdapter(this.l);
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity
    /* renamed from: xa, reason: merged with bridge method [inline-methods] */
    public ps6 ra() {
        return new rs6(this.n);
    }

    public final /* synthetic */ void ya(int i) throws Resources.NotFoundException {
        if (i == -1) {
            wa();
            this.l.A();
        }
    }

    public final /* synthetic */ void za(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        if (bt3.c()) {
            ((ps6) this.j).q();
        } else {
            ((ps6) this.j).p();
        }
    }
}
