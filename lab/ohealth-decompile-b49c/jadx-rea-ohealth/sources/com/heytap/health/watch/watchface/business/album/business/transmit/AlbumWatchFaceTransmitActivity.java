package com.heytap.health.watch.watchface.business.album.business.transmit;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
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
import com.heytap.health.watch.watchface.R$color;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$menu;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.base.BaseWatchFaceActivity;
import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
import com.heytap.health.watch.watchface.business.album.bean.TransmitProcessNotifyBean;
import com.heytap.health.watch.watchface.business.album.business.preview.AlbumWatchFacePhotoPreviewSelectedActivity;
import com.heytap.health.watch.watchface.business.album.business.preview.BaseAlbumPhotoPreviewActivity;
import com.heytap.health.watch.watchface.business.album.business.transmit.AlbumWatchFaceTransmitPhotoGridAdapter;
import com.heytap.health.watch.watchface.business.album.utils.AlbumSPUtil;
import com.heytap.health.watch.watchface.utils.DeepCloneUtils;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.a3a;
import com.oplus.aiunit.vision.af2;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.geh;
import com.oplus.aiunit.vision.i80;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ph6;
import com.oplus.aiunit.vision.rj8;
import com.oplus.aiunit.vision.rlp;
import com.oplus.aiunit.vision.u70;
import com.oplus.aiunit.vision.w70;
import com.oplus.aiunit.vision.zde;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class AlbumWatchFaceTransmitActivity extends BaseWatchFaceActivity<w70, u70> implements w70, AlbumWatchFaceTransmitPhotoGridAdapter.a, View.OnClickListener {
    public MenuItem l;
    public View m;
    public View n;
    public TextView o;
    public TextView p;
    public View q;
    public COUIButton r;
    public RecyclerView s;
    public AlertDialog t;
    public AlbumWatchFaceTransmitPhotoGridAdapter u;
    public List<ImageItem> v;
    public List<ImageItem> w;
    public boolean x = false;
    public int y = 0;
    public io.reactivex.rxjava3.disposables.a z;

    public class a implements zde.f {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            ((u70) AlbumWatchFaceTransmitActivity.this.k).s();
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
        }
    }

    private void Ca() {
        new zde.d(this, 6).o(rj8.a).n(new a()).t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ea(TransmitProcessNotifyBean transmitProcessNotifyBean) throws Throwable {
        f2b.c("AlbumWatchFaceTransmitActivity", " Receive BUS_TAG_NOTIFY_TRANSMIT_FILE " + transmitProcessNotifyBean);
        if (transmitProcessNotifyBean.getType() == 0) {
            Ha();
        }
    }

    private void za() {
        this.z = geh.a().d(TransmitProcessNotifyBean.class, new a04() { // from class: com.oplus.aiunit.vision.q70
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.Ea((TransmitProcessNotifyBean) obj);
            }
        }, oc0.b());
    }

    public final void Aa() {
        Intent intent = new Intent();
        intent.putExtra("tag_is_modify", this.x);
        setResult(-1, intent);
        finish();
    }

    public final void Ba(int i) {
        this.y = i;
        boolean z = i == 1;
        Ia(this.u.u().size() > 0);
        this.m.setVisibility(!z ? 0 : 8);
        this.n.setVisibility(z ? 0 : 8);
        this.u.B(i);
        this.u.notifyDataSetChanged();
        if (z) {
            dxg.f("660408");
        }
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    /* renamed from: Da, reason: merged with bridge method [inline-methods] */
    public u70 sa() {
        return new i80();
    }

    public final /* synthetic */ void Fa(DialogInterface dialogInterface) {
        Aa();
    }

    public final void Ga(int i) {
        if (i == 0) {
            if (rlp.l().q()) {
                iin.e(getString(R$string.watch_face_album_operate_no_allow));
            } else {
                Ca();
            }
            dxg.f("660403");
            return;
        }
        a3a.g().p(AlbumSPUtil.l(this));
        BaseAlbumPhotoPreviewActivity.Da(this, AlbumWatchFacePhotoPreviewSelectedActivity.class, i - 1, false, -1);
        dxg.f("660407");
    }

    public final void Ha() {
        List<ImageItem> listL = AlbumSPUtil.l(this);
        if (listL != null) {
            this.w.clear();
            this.w.addAll(listL);
            Ja(this.w);
            this.u.notifyDataSetChanged();
        }
    }

    @Override // com.oplus.aiunit.vision.w70
    public void I(int i, int i2) {
    }

    public final void Ia(boolean z) {
        this.p.setTextColor(getResources().getColor(z ? R$color.watch_face_common_green : R$color.watch_face_base_gray));
        this.p.setEnabled(z);
    }

    public final void Ja(List<ImageItem> list) {
        if (list == null || list.size() == 0) {
            MenuItem menuItem = this.l;
            if (menuItem != null) {
                menuItem.setVisible(false);
            }
            this.q.setVisibility(0);
            this.s.setVisibility(8);
            return;
        }
        MenuItem menuItem2 = this.l;
        if (menuItem2 != null) {
            menuItem2.setVisible(true);
        }
        this.q.setVisibility(8);
        this.s.setVisibility(0);
    }

    @Override // com.heytap.health.watch.watchface.business.album.business.transmit.AlbumWatchFaceTransmitPhotoGridAdapter.a
    public void a(int i) {
        f2b.c("AlbumWatchFaceTransmitActivity", "[onItemClick] position " + i);
        if (this.y == 0) {
            Ga(i);
        } else {
            Ia(this.u.u().size() > 0);
        }
    }

    @Override // com.oplus.aiunit.vision.w70
    public void d4(String str) {
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.oplus.aiunit.vision.ip9
    public void h() {
        AlertDialog alertDialog = this.t;
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        this.t.dismiss();
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.w70
    public void k(boolean z) {
        this.x = z;
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.oplus.aiunit.vision.ip9
    public void l() {
        AlertDialog alertDialog = this.t;
        if (alertDialog != null) {
            af2.a.e(alertDialog);
            return;
        }
        AlertDialog alertDialogB = af2.a.b(this, R$string.watch_face_album_sync_tips);
        this.t = alertDialogB;
        alertDialogB.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.oplus.aiunit.vision.s70
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.i.Fa(dialogInterface);
            }
        });
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public View oa() {
        return View.inflate(this, R$layout.watch_face_activity_album_transmit, null);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1 && i2 == -1) {
            int intExtra = intent.getIntExtra("bundle_return_type", 0);
            f2b.c("AlbumWatchFaceTransmitActivity", "[onActivityResult] type " + intExtra + " isSelectedAll " + intent.getBooleanExtra("bundle_return_select_all", false));
            List<ImageItem> listJ = a3a.g().j();
            if (intExtra == 0) {
                ((u70) this.k).q(listJ);
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Aa();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R$id.tv_cancel) {
            if (rlp.l().q()) {
                iin.e(getString(R$string.watch_face_album_operate_no_allow));
                return;
            } else {
                Ba(0);
                return;
            }
        }
        if (id != R$id.tv_del_photo) {
            if (id == R$id.nb_add_pictures) {
                if (rlp.l().q()) {
                    iin.e(getString(R$string.watch_face_album_operate_no_allow));
                } else {
                    ((u70) this.k).s();
                }
                dxg.f("660403");
                return;
            }
            return;
        }
        List<ImageItem> listU = this.u.u();
        f2b.c("AlbumWatchFaceTransmitActivity", "[onClick]  selectedItems " + listU);
        ArrayList arrayListB = DeepCloneUtils.b(listU, ImageItem.class);
        ((u70) this.k).r(arrayListB, arrayListB.size() == this.v.size());
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        za();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R$menu.watch_face_menu_album_edit, menu);
        this.l = menu.findItem(R$id.menu_edit);
        List<ImageItem> list = this.w;
        this.l.setVisible(!(list == null || list.size() == 0));
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.z != null) {
            geh.a().f(this.z);
        }
        ph6.b();
        a3a.g().b();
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
        if (ph6.c()) {
            return true;
        }
        if (rlp.l().q()) {
            iin.e(getString(R$string.watch_face_album_operate_no_allow));
        } else {
            Ba(1);
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.w70
    public void t(List<ImageItem> list) {
        f2b.c("AlbumWatchFaceTransmitActivity", "[delListToAdapter] mImageItems " + this.w + " --> " + list);
        this.w.removeAll(list);
        Ja(this.w);
        Ba(0);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public void ta(Bundle bundle) {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getString(R$string.watch_face_album_self_album));
        initToolbar(this.mToolbar, true);
        this.m = findViewById(R$id.v_header_main);
        this.n = findViewById(R$id.v_header_edit);
        this.o = (TextView) findViewById(R$id.tv_cancel);
        this.p = (TextView) findViewById(R$id.tv_del_photo);
        this.q = findViewById(R$id.v_no_add_pictures);
        this.r = (COUIButton) findViewById(R$id.nb_add_pictures);
        this.s = (RecyclerView) findViewById(R$id.gv_photo_list);
        this.s.setLayoutManager(new GridLayoutManager(this, 4));
        this.w = new ArrayList();
        List<ImageItem> listL = AlbumSPUtil.l(this);
        this.v = listL;
        if (listL != null) {
            this.w.addAll(listL);
        }
        AlbumWatchFaceTransmitPhotoGridAdapter albumWatchFaceTransmitPhotoGridAdapter = new AlbumWatchFaceTransmitPhotoGridAdapter(this, this.w);
        this.u = albumWatchFaceTransmitPhotoGridAdapter;
        this.s.setAdapter(albumWatchFaceTransmitPhotoGridAdapter);
        this.u.setOnItemClickListener(this);
        this.o.setOnClickListener(this);
        this.p.setOnClickListener(this);
        this.r.setOnClickListener(this);
        Ja(this.w);
    }
}
