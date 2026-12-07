package com.heytap.health.photo.business.select;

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
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.base.R$id;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.photo.R$color;
import com.heytap.health.photo.R$layout;
import com.heytap.health.photo.R$plurals;
import com.heytap.health.photo.R$string;
import com.heytap.health.photo.bean.ImageFolder;
import com.heytap.health.photo.bean.ImageItem;
import com.heytap.health.photo.business.preview.AlbumWatchFacePhotoPreviewAllActivity;
import com.heytap.health.photo.business.preview.AlbumWatchFacePhotoPreviewSelectedActivity;
import com.heytap.health.photo.business.preview.BaseAlbumPhotoPreviewActivity;
import com.heytap.health.photo.business.select.AlbumWatchFaceSelectPhotoGridAdapter;
import com.heytap.health.photo.business.select.a;
import com.oplus.aiunit.vision.b1a;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.i70;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.o70;
import com.oplus.aiunit.vision.oje;
import com.oplus.aiunit.vision.rh6;
import com.oplus.aiunit.vision.rj8;
import java.util.ArrayList;
import java.util.List;

@Route(path = "/photo/AlbumWatchFaceSelectActivity")
/* loaded from: classes10.dex */
public class AlbumWatchFaceSelectActivity extends BaseActivity implements i70, AlbumWatchFaceSelectPhotoGridAdapter.b, View.OnClickListener {
    public AlbumWatchFaceSelectPhotoGridAdapter i;
    public b1a j;
    public com.heytap.health.photo.business.select.a k;
    public RecyclerView l;
    public TextView m;
    public TextView n;
    public TextView o;
    public View p;
    public TextView q;
    public ImageView r;
    public Button s;
    public View t;
    public List<ImageFolder> u;
    public List<ImageItem> v;
    public o70 w;

    public class a implements a.d {
        public a() {
        }

        @Override // com.heytap.health.photo.business.select.a.d
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            AlbumWatchFaceSelectActivity.this.j.e(i);
            oje.d().i(i);
            AlbumWatchFaceSelectActivity.this.k.dismiss();
            ImageFolder imageFolder = (ImageFolder) adapterView.getAdapter().getItem(i);
            if (imageFolder != null) {
                AlbumWatchFaceSelectActivity.this.i.w(imageFolder.mImages);
                AlbumWatchFaceSelectActivity.this.q.setText(imageFolder.mName);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Aa() {
        this.w.O();
    }

    private void Ca() {
        View viewFindViewById = findViewById(R$id.lib_base_partial_container);
        if (rj8.b("android.permission.READ_MEDIA_IMAGES") == 100) {
            viewFindViewById.setVisibility(0);
        } else {
            viewFindViewById.setVisibility(8);
        }
    }

    private void Da(boolean z) {
        this.r.setRotation(z ? 0.0f : 180.0f);
    }

    private void Ga() {
        List<ImageItem> list = this.v;
        boolean z = list == null || list.size() == 0;
        this.o.setTextColor(getResources().getColor(z ? R$color.photo_common_gray : ml0.o(this) ? R$color.photo_base_white : R$color.photo_common_black));
        this.o.setEnabled(!z);
    }

    private void Ha() {
        if (this.u == null) {
            f2b.o("AlbumWatchFaceSelectActivity", "[showFileDirSelectWindow] Have no images");
            return;
        }
        va();
        List<ImageFolder> listWa = wa(this.u);
        this.u = listWa;
        this.j.d(listWa);
        if (this.k.isShowing()) {
            this.k.dismiss();
            return;
        }
        Da(false);
        this.k.showAtLocation(this.t, 0, 0, 0);
        int iC = this.j.c();
        if (iC != 0) {
            iC--;
        }
        this.k.j(iC);
    }

    private void Ia() {
        int size = this.v.size();
        Fa(size);
        Ea(size);
    }

    private void va() {
        com.heytap.health.photo.business.select.a aVar = new com.heytap.health.photo.business.select.a(this, this.j);
        this.k = aVar;
        aVar.setOnItemClickListener(new a());
        this.k.i(this.t.getHeight());
        this.k.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.oplus.aiunit.vision.y60
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                this.i.ya();
            }
        });
    }

    private List<ImageFolder> wa(List<ImageFolder> list) {
        ArrayList<ImageItem> arrayList;
        ArrayList arrayList2 = new ArrayList();
        for (ImageFolder imageFolder : list) {
            if (imageFolder != null && (arrayList = imageFolder.mImages) != null && arrayList.size() != 0) {
                arrayList2.add(imageFolder);
            }
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ya() {
        Da(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void za(View view) {
        requestPermissions(rj8.a, 100);
    }

    public final void Ba() {
        ArrayList<String> arrayList = new ArrayList<>();
        if (this.v != null) {
            for (int i = 0; i < this.v.size(); i++) {
                arrayList.add(this.v.get(i).mUriPath);
            }
        }
        oje.d().b();
        Intent intent = new Intent();
        intent.putStringArrayListExtra("photo_select_list", arrayList);
        setResult(-1, intent);
        finish();
    }

    public void Ea(int i) {
        this.s.setText(String.format(getString(R$string.photo_album_preview_photos_format), Integer.valueOf(i)));
    }

    public void Fa(int i) {
        this.m.setText(String.format(getString(R$string.photo_album_title_select_format), Integer.valueOf(i), Integer.valueOf(oje.d().e())));
    }

    @Override // com.heytap.health.photo.business.select.AlbumWatchFaceSelectPhotoGridAdapter.b
    public void Q7(int i, ImageItem imageItem, boolean z) {
        if (z) {
            imageItem.mIsGray = false;
            this.v.add(imageItem);
        } else {
            this.v.remove(imageItem);
        }
        Ia();
        Ga();
    }

    @Override // com.heytap.health.photo.business.select.AlbumWatchFaceSelectPhotoGridAdapter.b
    public void a(int i) {
        f2b.c("AlbumWatchFaceSelectActivity", "[onItemClick] position " + i);
        BaseAlbumPhotoPreviewActivity.va(this, AlbumWatchFacePhotoPreviewAllActivity.class, i, 1);
    }

    @Override // com.oplus.aiunit.vision.i70
    public void f(List<ImageItem> list) {
        this.i.w(list);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.i70
    public void i(List<ImageFolder> list) {
        this.u = list;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1 && i2 == -1) {
            int intExtra = intent.getIntExtra("request_type_tag", 1);
            if (intExtra == 1) {
                Ba();
            } else if (intExtra == 0) {
                this.v = oje.d().g();
                Ia();
                Ga();
                this.i.notifyDataSetChanged();
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        rh6.b(view);
        int id = view.getId();
        if (id == com.heytap.health.photo.R$id.tv_cancle) {
            finish();
            return;
        }
        if (id == com.heytap.health.photo.R$id.tv_add_photo) {
            Ba();
            return;
        }
        if (id == com.heytap.health.photo.R$id.btn_dir) {
            Ha();
        } else {
            if (id != com.heytap.health.photo.R$id.btn_preview || this.v.size() == 0) {
                return;
            }
            BaseAlbumPhotoPreviewActivity.va(this, AlbumWatchFacePhotoPreviewSelectedActivity.class, 0, 1);
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.photo_activity_album_select);
        xa();
        o70 o70Var = new o70(this);
        this.w = o70Var;
        o70Var.u();
        int intExtra = getIntent().getIntExtra("photo_max_size", 1);
        oje.d().l(intExtra);
        ArrayList parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("photo_select_list");
        getIntent().getParcelableArrayListExtra("photo_ignore_list");
        List<ImageItem> listG = oje.d().g();
        this.v = listG;
        if (parcelableArrayListExtra != null) {
            listG.addAll(parcelableArrayListExtra);
        }
        oje.d().k(intExtra - this.v.size());
        Ia();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        oje.d().i(0);
        oje.d().b();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 100) {
            Ca();
            runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.b70
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.Aa();
                }
            });
        }
    }

    public void xa() {
        this.n = (TextView) findViewById(com.heytap.health.photo.R$id.tv_cancle);
        this.o = (TextView) findViewById(com.heytap.health.photo.R$id.tv_add_photo);
        this.l = (RecyclerView) findViewById(com.heytap.health.photo.R$id.gv_photo_list);
        this.m = (TextView) findViewById(com.heytap.health.photo.R$id.tv_selected_title);
        this.p = findViewById(com.heytap.health.photo.R$id.btn_dir);
        this.q = (TextView) findViewById(com.heytap.health.photo.R$id.tv_album_name);
        this.r = (ImageView) findViewById(com.heytap.health.photo.R$id.iv_file_indicator);
        this.s = (Button) findViewById(com.heytap.health.photo.R$id.btn_preview);
        this.t = findViewById(com.heytap.health.photo.R$id.footer_bar);
        int intExtra = getIntent().getIntExtra("albumMaxSelectToastId", R$plurals.photo_album_max_photos);
        this.l.setLayoutManager(new GridLayoutManager(this, 4));
        AlbumWatchFaceSelectPhotoGridAdapter albumWatchFaceSelectPhotoGridAdapter = new AlbumWatchFaceSelectPhotoGridAdapter(this, null, 0, intExtra);
        this.i = albumWatchFaceSelectPhotoGridAdapter;
        this.l.setAdapter(albumWatchFaceSelectPhotoGridAdapter);
        this.j = new b1a(this, null);
        this.n.setOnClickListener(this);
        this.o.setOnClickListener(this);
        this.p.setOnClickListener(this);
        this.s.setOnClickListener(this);
        this.i.setOnItemClickListener(this);
        this.o.setTextColor(getResources().getColor(R$color.photo_common_gray));
        this.o.setEnabled(false);
        findViewById(R$id.lib_base_action).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.d70
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.za(view);
            }
        });
        ((TextView) findViewById(R$id.lib_base_info)).setText(com.heytap.health.base.R$string.lib_base_partial_media_content_photos);
        Ca();
    }
}
