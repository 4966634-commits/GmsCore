package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.edit;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.bottomnavigation.COUINavigationView;
import com.coui.appcompat.material.bottomnavigation.BottomNavigationView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.base.resposiveui.config.a;
import com.heytap.health.base.ui.dialog.HealthAlertDialogBuilder;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.base.BaseDeviceInfoActivity;
import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.cut.AlbumCutActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.edit.AlbumEditGridAdapter;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch.watchface.utils.DeepCloneUtils;
import com.oplus.aiunit.vision.a3a;
import com.oplus.aiunit.vision.bwa;
import com.oplus.aiunit.vision.c10;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.oea;
import com.oplus.aiunit.vision.onp;
import com.oplus.aiunit.vision.ph6;
import com.oplus.aiunit.vision.ufl;
import com.oplus.aiunit.vision.x00;
import com.oplus.aiunit.vision.y00;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes2.dex */
public class AlbumEditActivity extends BaseDeviceInfoActivity<y00, x00> implements y00, AlbumEditGridAdapter.a, BottomNavigationView.b {
    public View m;
    public View n;
    public RecyclerView o;
    public COUINavigationView p;
    public AlbumEditGridAdapter q;
    public List<ImageItem> r;
    public ufl s;
    public boolean t;

    public static Intent za(Activity activity, Proto.DeviceInfo deviceInfo, int i) {
        Intent intent = new Intent(activity, (Class<?>) AlbumEditActivity.class);
        intent.putExtra("bundle_device_info", deviceInfo.toByteArray());
        intent.putExtra("bundle_des_class", activity.getClass());
        intent.putExtra("bundle_skip_type", i);
        return intent;
    }

    public final void Aa() {
        List<ImageItem> listT = this.q.t();
        if (listT == null || listT.size() == 0) {
            iin.e(getString(R$string.watch_face_album_need_select));
            hnp.a("AlbumEditActivity", "[delImages] no picture selected.");
            return;
        }
        ArrayList arrayListB = DeepCloneUtils.b(listT, ImageItem.class);
        hnp.a("AlbumEditActivity", "[onClick]  selectedItems " + listT);
        ((x00) this.k).t(arrayListB, arrayListB.size() == this.r.size());
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    /* renamed from: Ba, reason: merged with bridge method [inline-methods] */
    public x00 sa() {
        this.s = onp.l().g().n();
        return new c10();
    }

    public final /* synthetic */ void Ca(GridLayoutManager gridLayoutManager, NearUIConfig.Status status) {
        if (status == NearUIConfig.Status.FOLD) {
            gridLayoutManager.setSpanCount(4);
        } else {
            gridLayoutManager.setSpanCount(8);
        }
        this.q.notifyDataSetChanged();
    }

    public final /* synthetic */ void Da(DialogInterface dialogInterface, int i) {
        Aa();
        dialogInterface.dismiss();
    }

    public final void Ea(boolean z) {
        if (z) {
            this.m.setVisibility(0);
            this.n.setVisibility(8);
        } else {
            this.m.setVisibility(8);
            this.n.setVisibility(0);
        }
    }

    public final void Fa() {
        List<ImageItem> listT = this.q.t();
        if (listT == null || listT.size() == 0) {
            iin.e(getString(R$string.watch_face_album_need_select));
            hnp.a("AlbumEditActivity", "[skipToCutPage] no picture selected.");
            return;
        }
        a3a.g().p(listT);
        Intent intent = new Intent(this, (Class<?>) AlbumCutActivity.class);
        intent.putExtra("bundle_from_page", 2);
        intent.putExtra("bundle_des_class", oea.g(getIntent(), "bundle_des_class"));
        intent.putExtra("bundle_return_album_is_modify", this.t);
        startActivity(intent);
    }

    @Override // com.oplus.aiunit.vision.y00
    public void N4() {
        AlbumEditGridAdapter albumEditGridAdapter = this.q;
        if (albumEditGridAdapter == null || albumEditGridAdapter.t() == null) {
            return;
        }
        this.q.t().clear();
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.edit.AlbumEditGridAdapter.a
    public void a(int i) {
        hnp.a("AlbumEditActivity", "[onItemClick] position " + i);
    }

    @Override // com.oplus.aiunit.vision.y00
    public void f0(List<ImageItem> list) {
        if (list == null || list.size() == 0) {
            Ea(true);
        } else {
            this.r.addAll(list);
            this.q.notifyDataSetChanged();
        }
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.oplus.aiunit.vision.ip9
    public void h() {
    }

    @Override // com.heytap.health.watch.watchface.base.BaseDeviceInfoActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.y00
    public void k(boolean z) {
        this.t = z;
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.oplus.aiunit.vision.ip9
    public void l() {
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public View oa() {
        return View.inflate(this, R$layout.watch_face_activity_album_v2_edit, null);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        ya();
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ph6.b();
    }

    @Override // com.coui.appcompat.material.navigation.NavigationBarView.c
    public boolean onNavigationItemSelected(@NotNull MenuItem menuItem) throws Resources.NotFoundException {
        if (menuItem.getItemId() == R$id.album_cut) {
            Fa();
            return true;
        }
        new HealthAlertDialogBuilder(this).setTitle(getString(R$string.watch_face_livephoto_delete_message)).setPositiveButton(getString(R$string.watch_face_video_next), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.w00
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.i.Da(dialogInterface, i);
            }
        }).setNegativeButton(getString(R$string.watch_face_cancel), null).show();
        return true;
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        ya();
        return true;
    }

    @Override // com.oplus.aiunit.vision.y00
    public void t(List<ImageItem> list) {
        hnp.a("AlbumEditActivity", "[delListToAdapter] mImageItems " + this.r + " --> " + list);
        if (bwa.a(this.r) || bwa.a(list)) {
            return;
        }
        this.r.removeAll(list);
        Ea(this.r.size() == 0);
        this.q.notifyDataSetChanged();
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public void ta(Bundle bundle) {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getString(R$string.watch_face_album_self_album));
        initToolbar(this.mToolbar, true);
        this.m = findViewById(R$id.v_no_add_pictures);
        this.n = findViewById(R$id.rl_content);
        this.o = (RecyclerView) findViewById(R$id.gv_photo_list);
        this.p = (COUINavigationView) findViewById(R$id.navigation_tool);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        final GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 4);
        this.o.setLayoutManager(gridLayoutManager);
        ArrayList arrayList = new ArrayList();
        this.r = arrayList;
        AlbumEditGridAdapter albumEditGridAdapter = new AlbumEditGridAdapter(this, this.s, arrayList);
        this.q = albumEditGridAdapter;
        this.o.setAdapter(albumEditGridAdapter);
        this.q.setOnItemClickListener(this);
        this.p.setOnNavigationItemSelectedListener(this);
        a.m(this).p().observe(this, new Observer() { // from class: com.oplus.aiunit.vision.v00
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.Ca(gridLayoutManager, (NearUIConfig.Status) obj);
            }
        });
    }

    public final void ya() {
        Intent intent = new Intent();
        intent.putExtra("bundle_return_album_is_modify", this.t);
        setResult(-1, intent);
        finish();
    }
}
