package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.select;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.base.R$id;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.watch.watchface.R$color;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$plurals;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.base.BaseDeviceInfoActivity;
import com.heytap.health.watch.watchface.business.album.bean.ImageFolder;
import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
import com.heytap.health.watch.watchface.business.album.business.select.a;
import com.heytap.health.watch.watchface.business.album.utils.AlbumSPUtil;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.cut.AlbumCutActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.preview.AlbumWatchFacePhotoPreviewAll2Activity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.preview.BaseAlbumPhotoPreview2Activity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.select.AlbumSelectPhotoGridAdapter;
import com.oplus.aiunit.vision.a3a;
import com.oplus.aiunit.vision.c1a;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.l40;
import com.oplus.aiunit.vision.m40;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.o40;
import com.oplus.aiunit.vision.oea;
import com.oplus.aiunit.vision.ph6;
import com.oplus.aiunit.vision.rj8;
import com.oplus.aiunit.vision.ufl;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class AlbumSelectActivity extends BaseDeviceInfoActivity<m40, l40> implements m40, AlbumSelectPhotoGridAdapter.b, View.OnClickListener {
    public ufl A;
    public AlbumSelectPhotoGridAdapter m;
    public c1a n;
    public com.heytap.health.watch.watchface.business.album.business.select.a o;
    public RecyclerView p;
    public TextView q;
    public TextView r;
    public TextView s;
    public View t;
    public TextView u;
    public ImageView v;
    public Button w;
    public View x;
    public List<ImageFolder> y;
    public List<ImageItem> z;

    public class a implements a.d {
        public a() {
        }

        @Override // com.heytap.health.watch.watchface.business.album.business.select.a.d
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            AlbumSelectActivity.this.n.e(i);
            a3a.g().m(i);
            AlbumSelectActivity.this.o.dismiss();
            ImageFolder imageFolder = (ImageFolder) adapterView.getAdapter().getItem(i);
            if (imageFolder != null) {
                AlbumSelectActivity albumSelectActivity = AlbumSelectActivity.this;
                imageFolder.mImages.removeAll(AlbumSPUtil.m(albumSelectActivity, albumSelectActivity.A));
                AlbumSelectActivity.this.m.w(imageFolder.mImages);
                AlbumSelectActivity.this.u.setText(imageFolder.mName);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ja(GridLayoutManager gridLayoutManager, NearUIConfig.Status status) {
        if (status == NearUIConfig.Status.FOLD) {
            gridLayoutManager.setSpanCount(4);
        } else {
            gridLayoutManager.setSpanCount(8);
        }
        this.m.notifyDataSetChanged();
    }

    public final void Fa() {
        com.heytap.health.watch.watchface.business.album.business.select.a aVar = new com.heytap.health.watch.watchface.business.album.business.select.a(this, this.n);
        this.o = aVar;
        aVar.setOnItemClickListener(new a());
        this.o.i(this.x.getHeight());
        this.o.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.oplus.aiunit.vision.i40
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                this.i.Ia();
            }
        });
    }

    public final List<ImageFolder> Ga(List<ImageFolder> list) {
        ArrayList<ImageItem> arrayList;
        ArrayList arrayList2 = new ArrayList();
        List<ImageItem> listM = AlbumSPUtil.m(this, this.A);
        for (ImageFolder imageFolder : list) {
            if (imageFolder != null && (arrayList = imageFolder.mImages) != null) {
                arrayList.removeAll(listM);
                if (imageFolder.mImages.size() != 0) {
                    arrayList2.add(imageFolder);
                }
            }
        }
        return arrayList2;
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    /* renamed from: Ha, reason: merged with bridge method [inline-methods] */
    public l40 sa() {
        return new o40();
    }

    public final /* synthetic */ void Ia() {
        Na(true);
    }

    public final /* synthetic */ void Ka(View view) {
        requestPermissions(rj8.a, 100);
    }

    public final /* synthetic */ void La() {
        ((l40) this.k).u();
    }

    public final void Ma() {
        View viewFindViewById = findViewById(R$id.lib_base_partial_container);
        if (rj8.b("android.permission.READ_MEDIA_IMAGES") == 100) {
            viewFindViewById.setVisibility(0);
        } else {
            viewFindViewById.setVisibility(8);
        }
    }

    public final void Na(boolean z) {
        this.v.setRotation(z ? 0.0f : 180.0f);
    }

    public void Oa(int i) {
        this.w.setText(String.format(getString(R$string.watch_face_album_preview_photos_format), Integer.valueOf(i)));
    }

    public void Pa(int i) {
        this.q.setText(String.format(getString(R$string.watch_face_album_title_select_format), Integer.valueOf(i), Integer.valueOf(a3a.g().h())));
    }

    public final void Qa() {
        List<ImageItem> list = this.z;
        boolean z = list == null || list.size() == 0;
        this.s.setTextColor(getResources().getColor(z ? R$color.watch_face_common_gray : ml0.o(this) ? R$color.watch_face_base_white : R$color.watch_face_common_black));
        this.s.setEnabled(!z);
    }

    public final void Ra() {
        if (this.y == null) {
            hnp.d("AlbumWatchFaceSelect2Activity", "[showFileDirSelectWindow] Have no images");
            return;
        }
        Fa();
        this.y = Ga(this.y);
        a3a.g().n(this.y);
        this.n.d(this.y);
        if (this.o.isShowing()) {
            this.o.dismiss();
            return;
        }
        Na(false);
        this.o.showAtLocation(this.x, 0, 0, 0);
        int iC = this.n.c();
        if (iC != 0) {
            iC--;
        }
        this.o.j(iC);
    }

    public final void Sa() {
        int size = this.z.size();
        Pa(size);
        Oa(size);
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.select.AlbumSelectPhotoGridAdapter.b
    public void a(int i) {
        hnp.a("AlbumWatchFaceSelect2Activity", "[onItemClick] position " + i);
        BaseAlbumPhotoPreview2Activity.Ca(this, AlbumWatchFacePhotoPreviewAll2Activity.class, i, 2);
    }

    @Override // com.oplus.aiunit.vision.m40
    public void f(List<ImageItem> list) {
        if (list == null || list.size() == 0) {
            hnp.a("AlbumWatchFaceSelect2Activity", "[delListToAdapter] imageItems = null || imageItems.size() = 0,and return ");
        } else {
            this.m.w(list);
        }
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.select.AlbumSelectPhotoGridAdapter.b
    public void h0(int i, ImageItem imageItem, boolean z) {
        if (z) {
            imageItem.mIsGray = false;
            this.z.add(imageItem);
        } else {
            this.z.remove(imageItem);
        }
        Sa();
        Qa();
    }

    @Override // com.heytap.health.watch.watchface.base.BaseDeviceInfoActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.m40
    public void i(List<ImageFolder> list) {
        this.y = list;
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public View oa() {
        return View.inflate(this, R$layout.watch_face_activity_album_select, null);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 2 && i2 == -1) {
            int intExtra = intent.getIntExtra("request_type_tag", 1);
            if (intExtra == 1) {
                Intent intent2 = new Intent();
                intent2.putExtra("bundle_return_album_type", 0);
                setResult(-1, intent2);
                finish();
                return;
            }
            if (intExtra == 0) {
                this.z = a3a.g().j();
                Sa();
                Qa();
                this.m.notifyDataSetChanged();
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ph6.d(view);
        int id = view.getId();
        if (id == com.heytap.health.watch.watchface.R$id.tv_cancle) {
            finish();
            return;
        }
        if (id == com.heytap.health.watch.watchface.R$id.tv_add_photo) {
            Intent intent = new Intent();
            intent.putExtra("bundle_return_album_type", 0);
            setResult(-1, intent);
            finish();
            return;
        }
        if (id == com.heytap.health.watch.watchface.R$id.btn_dir) {
            Ra();
            return;
        }
        if (id != com.heytap.health.watch.watchface.R$id.btn_preview || this.z.size() == 0) {
            return;
        }
        Intent intent2 = new Intent(this, (Class<?>) AlbumCutActivity.class);
        intent2.putExtra("bundle_from_page", 1);
        intent2.putExtra("bundle_des_class", oea.g(getIntent(), "bundle_des_class"));
        startActivity(intent2);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        a3a.g().m(0);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 100) {
            Ma();
            runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.h40
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.La();
                }
            });
        }
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public void ta(Bundle bundle) {
        this.r = (TextView) findViewById(com.heytap.health.watch.watchface.R$id.tv_cancle);
        this.s = (TextView) findViewById(com.heytap.health.watch.watchface.R$id.tv_add_photo);
        this.p = (RecyclerView) findViewById(com.heytap.health.watch.watchface.R$id.gv_photo_list);
        this.q = (TextView) findViewById(com.heytap.health.watch.watchface.R$id.tv_selected_title);
        this.t = findViewById(com.heytap.health.watch.watchface.R$id.btn_dir);
        this.u = (TextView) findViewById(com.heytap.health.watch.watchface.R$id.tv_album_name);
        this.v = (ImageView) findViewById(com.heytap.health.watch.watchface.R$id.iv_file_indicator);
        this.w = (Button) findViewById(com.heytap.health.watch.watchface.R$id.btn_preview);
        this.x = findViewById(com.heytap.health.watch.watchface.R$id.footer_bar);
        int intExtra = getIntent().getIntExtra("albumMaxSelectToastId", R$plurals.watch_face_album_max_photos);
        final GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 4);
        this.p.setLayoutManager(gridLayoutManager);
        ufl uflVarT = ((l40) this.k).t();
        this.A = uflVarT;
        AlbumSelectPhotoGridAdapter albumSelectPhotoGridAdapter = new AlbumSelectPhotoGridAdapter(this, null, 0, intExtra, uflVarT);
        this.m = albumSelectPhotoGridAdapter;
        this.p.setAdapter(albumSelectPhotoGridAdapter);
        com.heytap.health.base.resposiveui.config.a.m(this).p().observe(this, new Observer() { // from class: com.oplus.aiunit.vision.j40
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.Ja(gridLayoutManager, (NearUIConfig.Status) obj);
            }
        });
        this.n = new c1a(this, null);
        this.r.setOnClickListener(this);
        this.s.setOnClickListener(this);
        this.t.setOnClickListener(this);
        this.w.setOnClickListener(this);
        this.m.setOnItemClickListener(this);
        this.s.setTextColor(getResources().getColor(R$color.watch_face_common_gray));
        this.s.setEnabled(false);
        this.z = a3a.g().j();
        a3a.g().o(a3a.g().k() - AlbumSPUtil.m(this, this.A).size());
        Sa();
        findViewById(R$id.lib_base_action).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.k40
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.Ka(view);
            }
        });
        ((TextView) findViewById(R$id.lib_base_info)).setText(com.heytap.health.base.R$string.lib_base_partial_media_content_photos);
        Ma();
    }
}
