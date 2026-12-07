package com.heytap.health.watch0.watchface.business.album.business.transmit;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.Pair;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.watch0.watchface.R$color;
import com.heytap.health.watch0.watchface.R$id;
import com.heytap.health.watch0.watchface.R$layout;
import com.heytap.health.watch0.watchface.R$menu;
import com.heytap.health.watch0.watchface.R$string;
import com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity;
import com.heytap.health.watch0.watchface.business.album.bean.ImageItem;
import com.heytap.health.watch0.watchface.business.album.bean.TransmitProcessNotifyBean;
import com.heytap.health.watch0.watchface.business.album.business.preview.AlbumWatchFacePhotoPreviewSelectedActivity;
import com.heytap.health.watch0.watchface.business.album.business.preview.BaseAlbumPhotoPreviewActivity;
import com.heytap.health.watch0.watchface.business.album.business.transmit.AlbumWatchFaceTransmitPhotoGridAdapter;
import com.heytap.health.watch0.watchface.business.album.utils.AlbumSPUtil;
import com.heytap.health.watch0.watchface.utils.DeepCloneUtils;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.af2;
import com.oplus.aiunit.vision.d3a;
import com.oplus.aiunit.vision.h80;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.ieh;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.j00;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.qh6;
import com.oplus.aiunit.vision.rj8;
import com.oplus.aiunit.vision.rnp;
import com.oplus.aiunit.vision.t70;
import com.oplus.aiunit.vision.ulp;
import com.oplus.aiunit.vision.v70;
import com.oplus.aiunit.vision.vfl;
import com.oplus.aiunit.vision.zde;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class AlbumWatchFaceTransmitActivity extends BaseWatchFaceActivity<v70, t70> implements v70, AlbumWatchFaceTransmitPhotoGridAdapter.a, View.OnClickListener {
    public MenuItem k;
    public View l;
    public View m;
    public TextView n;
    public TextView o;
    public View p;
    public COUIButton q;
    public RecyclerView r;
    public AlertDialog s;
    public AlbumWatchFaceTransmitPhotoGridAdapter t;
    public List<ImageItem> u;
    public List<ImageItem> v;
    public boolean w = false;
    public int x = 0;
    public io.reactivex.rxjava3.disposables.a y;
    public vfl z;

    public class a implements zde.f {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            ((t70) AlbumWatchFaceTransmitActivity.this.j).r();
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ba(TransmitProcessNotifyBean transmitProcessNotifyBean) throws Throwable {
        hnp.a("AlbumWatchFaceTransmitActivity", " Receive BUS_TAG_NOTIFY_TRANSMIT_FILE " + transmitProcessNotifyBean);
        if (transmitProcessNotifyBean.getType() == 0) {
            Ea();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ca(DialogInterface dialogInterface) {
        xa();
    }

    private void Da(int i) {
        if (i != 0) {
            d3a.e().m(AlbumSPUtil.h(this, this.z));
            BaseAlbumPhotoPreviewActivity.Aa(this, AlbumWatchFacePhotoPreviewSelectedActivity.class, i - 1, false, -1);
        } else if (ulp.g().k()) {
            iin.e(getString(R$string.watch_face_album_operate_no_allow));
        } else {
            za();
        }
    }

    private void Ea() {
        List<ImageItem> listH = AlbumSPUtil.h(this, this.z);
        if (listH != null) {
            this.v.clear();
            this.v.addAll(listH);
            Ga(this.v);
            this.t.notifyDataSetChanged();
        }
    }

    private void Fa(boolean z) {
        this.o.setTextColor(getResources().getColor(z ? R$color.watch_face_common_black : R$color.watch_face_base_gray));
        this.o.setEnabled(z);
    }

    private void Ga(List<ImageItem> list) {
        if (list == null || list.size() == 0) {
            MenuItem menuItem = this.k;
            if (menuItem != null) {
                menuItem.setVisible(false);
            }
            this.p.setVisibility(0);
            this.r.setVisibility(8);
            return;
        }
        MenuItem menuItem2 = this.k;
        if (menuItem2 != null) {
            menuItem2.setVisible(true);
        }
        this.p.setVisibility(8);
        this.r.setVisibility(0);
    }

    private void wa() {
        this.y = ieh.a().c(TransmitProcessNotifyBean.class, new a04() { // from class: com.oplus.aiunit.vision.p70
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.Ba((TransmitProcessNotifyBean) obj);
            }
        }, oc0.b());
    }

    private void xa() {
        Intent intent = new Intent();
        intent.putExtra("tag_is_modify", this.w);
        setResult(-1, intent);
        finish();
    }

    private void ya(int i) {
        this.x = i;
        boolean z = i == 1;
        Fa(this.t.u().size() > 0);
        this.l.setVisibility(!z ? 0 : 8);
        this.m.setVisibility(z ? 0 : 8);
        this.t.B(i);
        this.t.notifyDataSetChanged();
    }

    private void za() {
        new zde.d(this, 6).o(rj8.a).n(new a()).t();
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity
    /* renamed from: Aa, reason: merged with bridge method [inline-methods] */
    public t70 ra() {
        this.z = rnp.j().d().i();
        return new h80();
    }

    @Override // com.oplus.aiunit.vision.v70
    public void C6(Pair<String, String> pair) {
    }

    @Override // com.oplus.aiunit.vision.v70
    public void I(int i, int i2) {
    }

    @Override // com.heytap.health.watch0.watchface.business.album.business.transmit.AlbumWatchFaceTransmitPhotoGridAdapter.a
    public void a(int i) {
        hnp.a("AlbumWatchFaceTransmitActivity", "[onItemClick] position " + i);
        if (this.x == 0) {
            Da(i);
        } else {
            Fa(this.t.u().size() > 0);
        }
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity, com.oplus.aiunit.vision.hp9
    public void h() {
        AlertDialog alertDialog = this.s;
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        this.s.dismiss();
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.v70
    public void k(boolean z) {
        this.w = z;
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity, com.oplus.aiunit.vision.hp9
    public void l() {
        if (this.s == null) {
            AlertDialog alertDialogB = af2.a.b(this, R$string.watch_face_album_sync_tips);
            this.s = alertDialogB;
            alertDialogB.setCancelable(true);
            this.s.setCanceledOnTouchOutside(false);
            this.s.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.oplus.aiunit.vision.r70
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    this.i.Ca(dialogInterface);
                }
            });
        }
        this.s.show();
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity
    public View oa() {
        return View.inflate(this, R$layout.watch_face_op_activity_album_transmit, null);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1 && i2 == -1) {
            int intExtra = intent.getIntExtra("bundle_return_type", 0);
            hnp.a("AlbumWatchFaceTransmitActivity", "[onActivityResult] type " + intExtra + " isSelectedAll " + intent.getBooleanExtra("bundle_return_select_all", false));
            List<ImageItem> listH = d3a.e().h();
            if (intExtra == 0) {
                ((t70) this.j).p(listH);
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        xa();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R$id.tv_cancel) {
            if (ulp.g().k()) {
                iin.e(getString(R$string.watch_face_album_operate_no_allow));
                return;
            } else {
                ya(0);
                return;
            }
        }
        if (id != R$id.tv_del_photo) {
            if (id == R$id.nb_add_pictures) {
                if (ulp.g().k()) {
                    iin.e(getString(R$string.watch_face_album_operate_no_allow));
                    return;
                } else {
                    za();
                    return;
                }
            }
            return;
        }
        if (j00.c(this)) {
            List<ImageItem> listU = this.t.u();
            ArrayList arrayListA = DeepCloneUtils.a(listU, ImageItem.class);
            hnp.a("AlbumWatchFaceTransmitActivity", "[onClick]  selectedItems " + listU);
            ((t70) this.j).q(arrayListA, arrayListA.size() == this.u.size());
        }
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        wa();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R$menu.watch_face_menu_album_edit, menu);
        this.k = menu.findItem(R$id.menu_edit);
        List<ImageItem> list = this.v;
        this.k.setVisible(!(list == null || list.size() == 0));
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.y != null) {
            ieh.a().e(this.y);
        }
        qh6.b();
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (menuItem.getItemId() == 16908332) {
            onBackPressed();
            return true;
        }
        if (itemId != R$id.menu_edit) {
            return super.onOptionsItemSelected(menuItem);
        }
        if (qh6.c()) {
            return true;
        }
        if (ulp.g().k()) {
            iin.e(getString(R$string.watch_face_album_operate_no_allow));
        } else {
            ya(1);
        }
        return true;
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity
    public void sa(Bundle bundle) {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getString(R$string.watch_face_album_self_album));
        initToolbar(this.mToolbar, true);
        this.l = findViewById(R$id.v_header_main);
        this.m = findViewById(R$id.v_header_edit);
        this.n = (TextView) findViewById(R$id.tv_cancel);
        this.o = (TextView) findViewById(R$id.tv_del_photo);
        this.p = findViewById(R$id.v_no_add_pictures);
        this.q = (COUIButton) findViewById(R$id.nb_add_pictures);
        this.r = (RecyclerView) findViewById(R$id.gv_photo_list);
        this.r.setLayoutManager(new GridLayoutManager(this, 4));
        this.v = new ArrayList();
        List<ImageItem> listH = AlbumSPUtil.h(this, this.z);
        this.u = listH;
        if (listH != null) {
            this.v.addAll(listH);
        }
        AlbumWatchFaceTransmitPhotoGridAdapter albumWatchFaceTransmitPhotoGridAdapter = new AlbumWatchFaceTransmitPhotoGridAdapter(this, this.v, this.z);
        this.t = albumWatchFaceTransmitPhotoGridAdapter;
        this.r.setAdapter(albumWatchFaceTransmitPhotoGridAdapter);
        this.t.setOnItemClickListener(this);
        this.n.setOnClickListener(this);
        this.o.setOnClickListener(this);
        this.q.setOnClickListener(this);
        Ga(this.v);
    }

    @Override // com.oplus.aiunit.vision.v70
    public void t(List<ImageItem> list) {
        hnp.a("AlbumWatchFaceTransmitActivity", "[delListToAdapter] mImageItems " + this.v + " --> " + list);
        this.v.removeAll(list);
        Ga(this.v);
        ya(0);
    }
}
