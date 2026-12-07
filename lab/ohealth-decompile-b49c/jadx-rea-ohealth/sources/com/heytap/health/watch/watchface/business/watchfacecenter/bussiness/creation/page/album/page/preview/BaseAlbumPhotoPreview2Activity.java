package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.preview;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.heytap.health.watch.watchface.R$color;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$plurals;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.base.BaseWatchFaceActivity;
import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.edit.AlbumEditActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.preview.AlbumWatchFacePreviewPhotoHorizontal2Adapter;
import com.oplus.aiunit.vision.a3a;
import com.oplus.aiunit.vision.h60;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.i60;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.ip9;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.onp;
import com.oplus.aiunit.vision.ph6;
import com.oplus.aiunit.vision.ufl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class BaseAlbumPhotoPreview2Activity extends BaseWatchFaceActivity<Object, h60> implements ip9, View.OnClickListener, ViewPager.OnPageChangeListener, AlbumWatchFacePreviewPhotoHorizontal2Adapter.a, CompoundButton.OnCheckedChangeListener {
    public ViewPager l;
    public TextView m;
    public TextView n;
    public TextView o;
    public CheckBox p;
    public RecyclerView q;
    public AlbumWatchFacePreviewPhotoPage2Adapter r;
    public AlbumWatchFacePreviewPhotoHorizontal2Adapter s;
    public int t;
    public boolean u;
    public a3a v;
    public List<ImageItem> w;
    public List<ImageItem> x;
    public ufl y;

    private void Ba() {
        List<ImageItem> list = this.x;
        boolean z = false;
        boolean z2 = list == null || list.size() == 0;
        if (!z2) {
            Iterator<ImageItem> it = this.x.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = true;
                    break;
                } else if (!it.next().mIsGray) {
                    break;
                }
            }
        } else {
            z = z2;
        }
        this.n.setTextColor(getResources().getColor(z ? R$color.watch_face_common_dark_gray : R$color.watch_face_base_white));
        this.n.setEnabled(!z);
    }

    public static void Ca(Context context, Class<? extends BaseAlbumPhotoPreview2Activity> cls, int i, int i2) {
        Da(context, cls, i, true, i2);
    }

    public static void Da(Context context, Class<? extends BaseAlbumPhotoPreview2Activity> cls, int i, boolean z, int i2) {
        Intent intent = new Intent(context, cls);
        intent.putExtra("extra_selected_image_position", i);
        intent.putExtra("extra_preview_mode", z);
        ((Activity) context).startActivityForResult(intent, i2);
    }

    private void za(int i) {
        Aa(this.v.j().size());
        if (i > this.w.size() - 1) {
            return;
        }
        ImageItem imageItem = this.w.get(i);
        this.p.setChecked(this.v.j().contains(imageItem));
        int iIndexOf = this.s.t().indexOf(imageItem);
        if (iIndexOf != -1) {
            this.q.scrollToPosition(iIndexOf);
            this.s.x(imageItem);
        } else {
            this.s.x(null);
        }
        this.s.notifyDataSetChanged();
    }

    public void Aa(int i) {
        if (this.x != null) {
            this.o.setText(String.format(getString(R$string.watch_face_album_title_select_format), Integer.valueOf(i), Integer.valueOf(this.u ? a3a.g().h() : a3a.g().k())));
        }
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.preview.AlbumWatchFacePreviewPhotoHorizontal2Adapter.a
    public void a(int i) throws Resources.NotFoundException {
        this.t = i;
        ImageItem imageItem = this.x.get(i);
        hnp.a("BaseAlbumPhotoPreview2Activity", "[onItemClick] position =  " + i + " imageItem " + imageItem);
        int iIndexOf = this.w.indexOf(imageItem);
        if (iIndexOf != -1) {
            this.l.setCurrentItem(iIndexOf, false);
        }
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public View oa() {
        return View.inflate(this, R$layout.watch_face_activity_album_photo_preview, null);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Intent intent = new Intent();
        intent.putExtra("request_type_tag", 0);
        setResult(-1, intent);
        finish();
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        int iH;
        if (compoundButton.isPressed() && this.t <= this.w.size() - 1) {
            ImageItem imageItem = this.w.get(this.t);
            if (z && this.v.i() >= (iH = this.v.h())) {
                hnp.a("BaseAlbumPhotoPreview2Activity", "[onClick] have max selectLimit =  " + iH);
                int iK = this.v.k();
                iin.e(jf8.a().getResources().getQuantityString(R$plurals.watch_face_album_max_photos, iK, Integer.valueOf(iK)));
                this.p.setChecked(false);
                return;
            }
            this.v.a(this.t, imageItem, z);
            hnp.a("BaseAlbumPhotoPreview2Activity", "[onCheckedChanged] mCurrentPosition " + this.t + " imageItem " + imageItem + " isChecked " + z);
            ya(z, imageItem);
            Aa(this.v.j().size());
            Ba();
            this.s.notifyDataSetChanged();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ph6.d(view);
        int id = view.getId();
        if (id == R$id.tv_cancle) {
            Intent intent = new Intent();
            intent.putExtra("request_type_tag", 0);
            setResult(-1, intent);
            finish();
            return;
        }
        if (id == R$id.tv_add_photo) {
            Intent intent2 = new Intent(this, (Class<?>) AlbumEditActivity.class);
            intent2.putExtra("request_type_tag", 1);
            setResult(-1, intent2);
            finish();
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i, float f, int i2) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i) {
        this.t = i;
        za(i);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public void qa(Intent intent) {
        super.qa(intent);
        this.t = intent.getIntExtra("extra_selected_image_position", 0);
        this.u = intent.getBooleanExtra("extra_preview_mode", true);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public void ra(Bundle bundle) throws Resources.NotFoundException {
        super.ra(bundle);
        this.v = a3a.g();
        this.w = new ArrayList();
        this.x = new ArrayList();
        List<ImageItem> listWa = wa();
        if (listWa == null || listWa.size() == 0) {
            return;
        }
        this.w.addAll(listWa);
        this.x.addAll(this.v.j());
        AlbumWatchFacePreviewPhotoPage2Adapter albumWatchFacePreviewPhotoPage2Adapter = new AlbumWatchFacePreviewPhotoPage2Adapter(this, this.w, this.y);
        this.r = albumWatchFacePreviewPhotoPage2Adapter;
        this.l.setAdapter(albumWatchFacePreviewPhotoPage2Adapter);
        this.l.setCurrentItem(this.t, false);
        this.l.setOnPageChangeListener(this);
        this.s = new AlbumWatchFacePreviewPhotoHorizontal2Adapter(this, this.x, this.y);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.j);
        linearLayoutManager.setOrientation(0);
        this.q.setLayoutManager(linearLayoutManager);
        this.q.setAdapter(this.s);
        this.s.setOnItemClickListener(this);
        Ba();
        za(this.t);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public void ta(Bundle bundle) {
        changeStatusBarStyle(getResources().getColor(R$color.watch_face_base_black));
        getWindow().getDecorView().setSystemUiVisibility(1280);
        this.l = (ViewPager) findViewById(R$id.vp_pager);
        this.m = (TextView) findViewById(R$id.tv_cancle);
        this.n = (TextView) findViewById(R$id.tv_add_photo);
        this.o = (TextView) findViewById(R$id.tv_selected_title);
        this.q = (RecyclerView) findViewById(R$id.crv_photo);
        CheckBox checkBox = (CheckBox) findViewById(R$id.iv_select);
        this.p = checkBox;
        checkBox.setVisibility(this.u ? 0 : 8);
        this.n.setVisibility(this.u ? 0 : 4);
        this.m.setOnClickListener(this);
        this.n.setOnClickListener(this);
        this.p.setOnCheckedChangeListener(this);
    }

    public abstract List<ImageItem> wa();

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    /* renamed from: xa, reason: merged with bridge method [inline-methods] */
    public h60 sa() {
        this.y = onp.l().g().n();
        return new i60();
    }

    public abstract void ya(boolean z, ImageItem imageItem);
}
