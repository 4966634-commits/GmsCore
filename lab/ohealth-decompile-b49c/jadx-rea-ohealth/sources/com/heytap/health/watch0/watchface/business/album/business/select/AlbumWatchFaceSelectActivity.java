package com.heytap.health.watch0.watchface.business.album.business.select;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.base.R$id;
import com.heytap.health.watch0.watchface.R$color;
import com.heytap.health.watch0.watchface.R$layout;
import com.heytap.health.watch0.watchface.R$plurals;
import com.heytap.health.watch0.watchface.R$string;
import com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity;
import com.heytap.health.watch0.watchface.business.album.bean.ImageFolder;
import com.heytap.health.watch0.watchface.business.album.bean.ImageItem;
import com.heytap.health.watch0.watchface.business.album.business.preview.AlbumWatchFacePhotoPreviewAllActivity;
import com.heytap.health.watch0.watchface.business.album.business.preview.AlbumWatchFacePhotoPreviewSelectedActivity;
import com.heytap.health.watch0.watchface.business.album.business.preview.BaseAlbumPhotoPreviewActivity;
import com.heytap.health.watch0.watchface.business.album.business.select.AlbumWatchFaceSelectPhotoGridAdapter;
import com.heytap.health.watch0.watchface.business.album.business.select.a;
import com.heytap.health.watch0.watchface.business.album.utils.AlbumSPUtil;
import com.oplus.aiunit.vision.d1a;
import com.oplus.aiunit.vision.d3a;
import com.oplus.aiunit.vision.e70;
import com.oplus.aiunit.vision.h70;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.j00;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.n70;
import com.oplus.aiunit.vision.qh6;
import com.oplus.aiunit.vision.rj8;
import com.oplus.aiunit.vision.rnp;
import com.oplus.aiunit.vision.vfl;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class AlbumWatchFaceSelectActivity extends BaseWatchFaceActivity<h70, e70> implements h70, AlbumWatchFaceSelectPhotoGridAdapter.b, View.OnClickListener {
    public AlbumWatchFaceSelectPhotoGridAdapter k;
    public d1a l;
    public com.heytap.health.watch0.watchface.business.album.business.select.a m;
    public RecyclerView n;
    public TextView o;
    public TextView p;
    public TextView q;
    public View r;
    public TextView s;
    public ImageView t;
    public Button u;
    public View v;
    public List<ImageFolder> w;
    public List<ImageItem> x;
    public vfl y;

    public class a implements a.d {
        public a() {
        }

        @Override // com.heytap.health.watch0.watchface.business.album.business.select.a.d
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            AlbumWatchFaceSelectActivity.this.l.e(i);
            d3a.e().j(i);
            AlbumWatchFaceSelectActivity.this.m.dismiss();
            ImageFolder imageFolder = (ImageFolder) adapterView.getAdapter().getItem(i);
            if (imageFolder != null) {
                AlbumWatchFaceSelectActivity albumWatchFaceSelectActivity = AlbumWatchFaceSelectActivity.this;
                imageFolder.mImages.removeAll(AlbumSPUtil.h(albumWatchFaceSelectActivity, albumWatchFaceSelectActivity.y));
                AlbumWatchFaceSelectActivity.this.k.w(imageFolder.mImages);
                AlbumWatchFaceSelectActivity.this.s.setText(imageFolder.mName);
            }
        }
    }

    private void Aa() {
        com.heytap.health.watch0.watchface.business.album.business.select.a aVar = new com.heytap.health.watch0.watchface.business.album.business.select.a(this, this.l);
        this.m = aVar;
        aVar.setOnItemClickListener(new a());
        this.m.i(this.v.getHeight());
        this.m.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.oplus.aiunit.vision.a70
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                this.i.Da();
            }
        });
    }

    private List<ImageFolder> Ba(List<ImageFolder> list) {
        ArrayList<ImageItem> arrayList;
        ArrayList arrayList2 = new ArrayList();
        List<ImageItem> listH = AlbumSPUtil.h(this, this.y);
        for (ImageFolder imageFolder : list) {
            if (imageFolder != null && (arrayList = imageFolder.mImages) != null) {
                arrayList.removeAll(listH);
                if (imageFolder.mImages.size() != 0) {
                    arrayList2.add(imageFolder);
                }
            }
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ea(View view) {
        requestPermissions(rj8.a, 100);
    }

    private void Fa() {
        View viewFindViewById = findViewById(R$id.lib_base_partial_container);
        if (rj8.b("android.permission.READ_MEDIA_IMAGES") == 100) {
            viewFindViewById.setVisibility(0);
        } else {
            viewFindViewById.setVisibility(8);
        }
    }

    private void Ga(boolean z) {
        this.t.setRotation(z ? 0.0f : 180.0f);
    }

    private void Ja() {
        List<ImageItem> list = this.x;
        boolean z = list == null || list.size() == 0;
        this.q.setTextColor(getResources().getColor(z ? R$color.watch_face_common_gray : ml0.o(this) ? R$color.watch_face_base_white : R$color.watch_face_common_black));
        this.q.setEnabled(!z);
    }

    private void Ka() {
        if (this.w == null) {
            hnp.d("AlbumWatchFaceSelectActivity", "[showFileDirSelectWindow] Have no images");
            return;
        }
        Aa();
        List<ImageFolder> listBa = Ba(this.w);
        this.w = listBa;
        this.l.d(listBa);
        if (this.m.isShowing()) {
            this.m.dismiss();
            return;
        }
        Ga(false);
        this.m.showAtLocation(this.v, 0, 0, 0);
        int iC = this.l.c();
        if (iC != 0) {
            iC--;
        }
        this.m.j(iC);
    }

    private void La() {
        int size = this.x.size();
        Ia(size);
        Ha(size);
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity
    /* renamed from: Ca, reason: merged with bridge method [inline-methods] */
    public e70 ra() {
        vfl vflVarI = rnp.j().g(rnp.j().e()).i();
        this.y = vflVarI;
        return new n70(vflVarI);
    }

    public final /* synthetic */ void Da() {
        Ga(true);
    }

    public void Ha(int i) {
        this.u.setText(String.format(getString(R$string.watch_face_album_preview_photos_format), Integer.valueOf(i)));
    }

    public void Ia(int i) {
        this.o.setText(String.format(getString(R$string.watch_face_album_title_select_format), Integer.valueOf(i), Integer.valueOf(d3a.e().f())));
    }

    @Override // com.heytap.health.watch0.watchface.business.album.business.select.AlbumWatchFaceSelectPhotoGridAdapter.b
    public void S9(int i, ImageItem imageItem, boolean z) {
        if (z) {
            imageItem.mIsGray = false;
            this.x.add(imageItem);
        } else {
            this.x.remove(imageItem);
        }
        La();
        Ja();
    }

    @Override // com.heytap.health.watch0.watchface.business.album.business.select.AlbumWatchFaceSelectPhotoGridAdapter.b
    public void a(int i) {
        hnp.a("AlbumWatchFaceSelectActivity", "[onItemClick] position " + i);
        BaseAlbumPhotoPreviewActivity.za(this, AlbumWatchFacePhotoPreviewAllActivity.class, i, 1);
    }

    @Override // com.oplus.aiunit.vision.h70
    public void f(List<ImageItem> list) {
        this.k.w(list);
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.h70
    public void i(List<ImageFolder> list) {
        this.w = list;
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity
    public View oa() {
        return View.inflate(this, R$layout.watch_face_op_activity_album_select, null);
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
                this.x = d3a.e().h();
                La();
                Ja();
                this.k.notifyDataSetChanged();
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        qh6.e(view);
        int id = view.getId();
        if (id == com.heytap.health.watch0.watchface.R$id.tv_cancle) {
            finish();
            return;
        }
        if (id == com.heytap.health.watch0.watchface.R$id.tv_add_photo) {
            if (j00.c(this)) {
                Intent intent = new Intent();
                intent.putExtra("bundle_return_type", 0);
                setResult(-1, intent);
                finish();
                return;
            }
            return;
        }
        if (id == com.heytap.health.watch0.watchface.R$id.btn_dir) {
            Ka();
        } else {
            if (id != com.heytap.health.watch0.watchface.R$id.btn_preview || this.x.size() == 0) {
                return;
            }
            BaseAlbumPhotoPreviewActivity.za(this, AlbumWatchFacePhotoPreviewSelectedActivity.class, 0, 1);
        }
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        d3a.e().j(0);
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity
    public void sa(Bundle bundle) {
        this.p = (TextView) findViewById(com.heytap.health.watch0.watchface.R$id.tv_cancle);
        this.q = (TextView) findViewById(com.heytap.health.watch0.watchface.R$id.tv_add_photo);
        this.n = (RecyclerView) findViewById(com.heytap.health.watch0.watchface.R$id.gv_photo_list);
        this.o = (TextView) findViewById(com.heytap.health.watch0.watchface.R$id.tv_selected_title);
        this.r = findViewById(com.heytap.health.watch0.watchface.R$id.btn_dir);
        this.s = (TextView) findViewById(com.heytap.health.watch0.watchface.R$id.tv_album_name);
        this.t = (ImageView) findViewById(com.heytap.health.watch0.watchface.R$id.iv_file_indicator);
        this.u = (Button) findViewById(com.heytap.health.watch0.watchface.R$id.btn_preview);
        this.v = findViewById(com.heytap.health.watch0.watchface.R$id.footer_bar);
        int intExtra = getIntent().getIntExtra("albumMaxSelectToastId", R$plurals.watch_face_album_max_photos);
        this.n.setLayoutManager(new GridLayoutManager(this, 4));
        AlbumWatchFaceSelectPhotoGridAdapter albumWatchFaceSelectPhotoGridAdapter = new AlbumWatchFaceSelectPhotoGridAdapter(this, null, 0, intExtra, this.y);
        this.k = albumWatchFaceSelectPhotoGridAdapter;
        this.n.setAdapter(albumWatchFaceSelectPhotoGridAdapter);
        this.l = new d1a(this, null);
        this.p.setOnClickListener(this);
        this.q.setOnClickListener(this);
        this.r.setOnClickListener(this);
        this.u.setOnClickListener(this);
        this.k.setOnItemClickListener(this);
        this.q.setTextColor(getResources().getColor(R$color.watch_face_common_gray));
        this.q.setEnabled(false);
        this.x = d3a.e().h();
        d3a.e().l(10 - AlbumSPUtil.h(this, this.y).size());
        La();
        findViewById(R$id.lib_base_action).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.x60
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.Ea(view);
            }
        });
        ((TextView) findViewById(R$id.lib_base_info)).setText(com.heytap.health.base.R$string.lib_base_partial_media_content_photos);
        Fa();
    }
}
