package com.heytap.health.watch.watchface.business.album.business.select;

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
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.base.R$id;
import com.heytap.health.watch.watchface.R$color;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.base.BaseWatchFaceActivity;
import com.heytap.health.watch.watchface.business.album.bean.ImageFolder;
import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
import com.heytap.health.watch.watchface.business.album.business.preview.AlbumWatchFacePhotoPreviewAllActivity;
import com.heytap.health.watch.watchface.business.album.business.preview.AlbumWatchFacePhotoPreviewSelectedActivity;
import com.heytap.health.watch.watchface.business.album.business.preview.BaseAlbumPhotoPreviewActivity;
import com.heytap.health.watch.watchface.business.album.business.select.AlbumWatchFaceSelectPhotoGridAdapter;
import com.heytap.health.watch.watchface.business.album.business.select.a;
import com.heytap.health.watch.watchface.business.album.utils.AlbumSPUtil;
import com.oplus.aiunit.vision.a3a;
import com.oplus.aiunit.vision.c1a;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.f70;
import com.oplus.aiunit.vision.g70;
import com.oplus.aiunit.vision.m70;
import com.oplus.aiunit.vision.ph6;
import com.oplus.aiunit.vision.rj8;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class AlbumWatchFaceSelectActivity extends BaseWatchFaceActivity<g70, f70> implements g70, AlbumWatchFaceSelectPhotoGridAdapter.b, View.OnClickListener {
    public AlbumWatchFaceSelectPhotoGridAdapter l;
    public c1a m;
    public com.heytap.health.watch.watchface.business.album.business.select.a n;
    public RecyclerView o;
    public TextView p;
    public TextView q;
    public TextView r;
    public View s;
    public TextView t;
    public ImageView u;
    public Button v;
    public View w;
    public List<ImageFolder> x;
    public List<ImageItem> y;

    public class a implements a.d {
        public a() {
        }

        @Override // com.heytap.health.watch.watchface.business.album.business.select.a.d
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            AlbumWatchFaceSelectActivity.this.m.e(i);
            a3a.g().m(i);
            AlbumWatchFaceSelectActivity.this.n.dismiss();
            ImageFolder imageFolder = (ImageFolder) adapterView.getAdapter().getItem(i);
            if (imageFolder != null) {
                imageFolder.mImages.removeAll(AlbumSPUtil.l(AlbumWatchFaceSelectActivity.this));
                AlbumWatchFaceSelectActivity.this.l.w(imageFolder.mImages);
                AlbumWatchFaceSelectActivity.this.t.setText(imageFolder.mName);
            }
        }
    }

    private void Da() {
        com.heytap.health.watch.watchface.business.album.business.select.a aVar = new com.heytap.health.watch.watchface.business.album.business.select.a(this, this.m);
        this.n = aVar;
        aVar.setOnItemClickListener(new a());
        this.n.i(this.w.getHeight());
        this.n.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.oplus.aiunit.vision.c70
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                this.i.Ga();
            }
        });
    }

    private List<ImageFolder> Ea(List<ImageFolder> list) {
        ArrayList<ImageItem> arrayList;
        ArrayList arrayList2 = new ArrayList();
        List<ImageItem> listL = AlbumSPUtil.l(this);
        for (ImageFolder imageFolder : list) {
            if (imageFolder != null && (arrayList = imageFolder.mImages) != null) {
                arrayList.removeAll(listL);
                if (imageFolder.mImages.size() != 0) {
                    arrayList2.add(imageFolder);
                }
            }
        }
        return arrayList2;
    }

    private void Ja() {
        View viewFindViewById = findViewById(R$id.lib_base_partial_container);
        if (rj8.b("android.permission.READ_MEDIA_IMAGES") == 100) {
            viewFindViewById.setVisibility(0);
        } else {
            viewFindViewById.setVisibility(8);
        }
    }

    private void Ka(boolean z) {
        this.u.setRotation(z ? 0.0f : 180.0f);
    }

    private void Na() {
        List<ImageItem> list = this.y;
        boolean z = list == null || list.size() == 0;
        this.r.setTextColor(getResources().getColor(z ? R$color.watch_face_base_gray : R$color.watch_face_common_green));
        this.r.setEnabled(!z);
    }

    private void Oa() {
        if (this.x == null) {
            f2b.o("AlbumWatchFaceSelectActivity", "[showFileDirSelectWindow] Have no images");
            return;
        }
        Da();
        this.x = Ea(this.x);
        a3a.g().n(this.x);
        this.m.d(this.x);
        if (this.n.isShowing()) {
            this.n.dismiss();
            return;
        }
        Ka(false);
        this.n.showAtLocation(this.w, 0, 0, 0);
        int iC = this.m.c();
        if (iC != 0) {
            iC--;
        }
        this.n.j(iC);
    }

    private void Pa() {
        int size = this.y.size();
        Ma(size);
        La(size);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    /* renamed from: Fa, reason: merged with bridge method [inline-methods] */
    public f70 sa() {
        return new m70();
    }

    public final /* synthetic */ void Ga() {
        Ka(true);
    }

    public final /* synthetic */ void Ha(View view) {
        requestPermissions(rj8.a, 100);
    }

    public final /* synthetic */ void Ia() {
        ((f70) this.k).q();
    }

    public void La(int i) {
        this.v.setText(String.format(getString(R$string.watch_face_album_preview_photos_format), Integer.valueOf(i)));
    }

    public void Ma(int i) {
        this.p.setText(String.format(getString(R$string.watch_face_album_title_select_format), Integer.valueOf(i), Integer.valueOf(a3a.g().h())));
    }

    @Override // com.heytap.health.watch.watchface.business.album.business.select.AlbumWatchFaceSelectPhotoGridAdapter.b
    public void a(int i) {
        f2b.c("AlbumWatchFaceSelectActivity", "[onItemClick] position " + i);
        BaseAlbumPhotoPreviewActivity.Ca(this, AlbumWatchFacePhotoPreviewAllActivity.class, i, 1);
    }

    @Override // com.oplus.aiunit.vision.g70
    public void f(List<ImageItem> list) {
        this.l.w(list);
    }

    @Override // com.heytap.health.watch.watchface.business.album.business.select.AlbumWatchFaceSelectPhotoGridAdapter.b
    public void h0(int i, ImageItem imageItem, boolean z) {
        if (z) {
            imageItem.mIsGray = false;
            this.y.add(imageItem);
        } else {
            this.y.remove(imageItem);
        }
        Pa();
        Na();
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.g70
    public void i(List<ImageFolder> list) {
        this.x = list;
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public View oa() {
        return View.inflate(this, R$layout.watch_face_activity_album_select, null);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1 && i2 == -1) {
            int intExtra = intent.getIntExtra("request_type_tag", 1);
            if (intExtra == 1) {
                Intent intent2 = new Intent();
                intent2.putExtra("bundle_return_type", 0);
                setResult(-1, intent2);
                finish();
                return;
            }
            if (intExtra == 0) {
                this.y = a3a.g().j();
                Pa();
                Na();
                this.l.notifyDataSetChanged();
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
            intent.putExtra("bundle_return_type", 0);
            setResult(-1, intent);
            finish();
            return;
        }
        if (id == com.heytap.health.watch.watchface.R$id.btn_dir) {
            Oa();
        } else {
            if (id != com.heytap.health.watch.watchface.R$id.btn_preview || this.y.size() == 0) {
                return;
            }
            BaseAlbumPhotoPreviewActivity.Ca(this, AlbumWatchFacePhotoPreviewSelectedActivity.class, 0, 1);
            dxg.f("660406");
        }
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
            Ja();
            runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.z60
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.Ia();
                }
            });
        }
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public void ta(Bundle bundle) {
        this.q = (TextView) findViewById(com.heytap.health.watch.watchface.R$id.tv_cancle);
        this.r = (TextView) findViewById(com.heytap.health.watch.watchface.R$id.tv_add_photo);
        this.o = (RecyclerView) findViewById(com.heytap.health.watch.watchface.R$id.gv_photo_list);
        this.p = (TextView) findViewById(com.heytap.health.watch.watchface.R$id.tv_selected_title);
        this.s = findViewById(com.heytap.health.watch.watchface.R$id.btn_dir);
        this.t = (TextView) findViewById(com.heytap.health.watch.watchface.R$id.tv_album_name);
        this.u = (ImageView) findViewById(com.heytap.health.watch.watchface.R$id.iv_file_indicator);
        this.v = (Button) findViewById(com.heytap.health.watch.watchface.R$id.btn_preview);
        this.w = findViewById(com.heytap.health.watch.watchface.R$id.footer_bar);
        this.o.setLayoutManager(new GridLayoutManager(this, 4));
        AlbumWatchFaceSelectPhotoGridAdapter albumWatchFaceSelectPhotoGridAdapter = new AlbumWatchFaceSelectPhotoGridAdapter(this, null, 0);
        this.l = albumWatchFaceSelectPhotoGridAdapter;
        this.o.setAdapter(albumWatchFaceSelectPhotoGridAdapter);
        this.m = new c1a(this, null);
        this.q.setOnClickListener(this);
        this.r.setOnClickListener(this);
        this.s.setOnClickListener(this);
        this.v.setOnClickListener(this);
        this.l.setOnItemClickListener(this);
        this.r.setTextColor(getResources().getColor(R$color.watch_face_base_gray));
        this.r.setEnabled(false);
        this.y = a3a.g().j();
        a3a.g().o(10 - AlbumSPUtil.l(this).size());
        Pa();
        findViewById(R$id.lib_base_action).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.w60
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.Ha(view);
            }
        });
        ((TextView) findViewById(R$id.lib_base_info)).setText(com.heytap.health.base.R$string.lib_base_partial_media_content_photos);
        Ja();
    }
}
