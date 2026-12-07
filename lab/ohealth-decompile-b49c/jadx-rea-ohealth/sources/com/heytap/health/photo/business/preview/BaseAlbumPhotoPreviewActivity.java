package com.heytap.health.photo.business.preview;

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
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.photo.R$color;
import com.heytap.health.photo.R$id;
import com.heytap.health.photo.R$layout;
import com.heytap.health.photo.R$plurals;
import com.heytap.health.photo.R$string;
import com.heytap.health.photo.bean.ImageItem;
import com.heytap.health.photo.business.preview.AlbumWatchFacePreviewPhotoHorizontalAdapter;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.n60;
import com.oplus.aiunit.vision.oje;
import com.oplus.aiunit.vision.pf1;
import com.oplus.aiunit.vision.rh6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public abstract class BaseAlbumPhotoPreviewActivity extends BaseActivity implements pf1, View.OnClickListener, ViewPager.OnPageChangeListener, AlbumWatchFacePreviewPhotoHorizontalAdapter.a, CompoundButton.OnCheckedChangeListener {
    public ViewPager i;
    public TextView j;
    public TextView k;
    public TextView l;
    public CheckBox m;
    public RecyclerView n;
    public AlbumWatchFacePreviewPhotoPageAdapter o;
    public AlbumWatchFacePreviewPhotoHorizontalAdapter p;
    public int q;
    public boolean r;
    public oje s;
    public List<ImageItem> t;
    public List<ImageItem> u;
    public n60 v;

    private void sa(int i) {
        ta(this.s.g().size());
        if (i > this.t.size() - 1) {
            return;
        }
        ImageItem imageItem = this.t.get(i);
        this.m.setChecked(this.s.g().contains(imageItem));
        int iIndexOf = this.p.t().indexOf(imageItem);
        if (iIndexOf != -1) {
            this.n.scrollToPosition(iIndexOf);
            this.p.x(imageItem);
        } else {
            this.p.x(null);
        }
        this.p.notifyDataSetChanged();
    }

    private void ua() {
        List<ImageItem> list = this.u;
        boolean z = false;
        boolean z2 = list == null || list.size() == 0;
        if (!z2) {
            Iterator<ImageItem> it = this.u.iterator();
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
        this.k.setTextColor(getResources().getColor(z ? R$color.photo_common_dark_gray : R$color.photo_base_white));
        this.k.setEnabled(!z);
    }

    public static void va(Context context, Class<? extends BaseAlbumPhotoPreviewActivity> cls, int i, int i2) {
        wa(context, cls, i, true, i2);
    }

    public static void wa(Context context, Class<? extends BaseAlbumPhotoPreviewActivity> cls, int i, boolean z, int i2) {
        Intent intent = new Intent(context, cls);
        intent.putExtra("extra_selected_image_position", i);
        intent.putExtra("extra_preview_mode", z);
        ((Activity) context).startActivityForResult(intent, i2);
    }

    @Override // com.heytap.health.photo.business.preview.AlbumWatchFacePreviewPhotoHorizontalAdapter.a
    public void a(int i) throws Resources.NotFoundException {
        this.q = i;
        ImageItem imageItem = this.u.get(i);
        f2b.c("BaseAlbumPhotoPreviewActivity", "[onItemClick] position =  " + i + " imageItem " + imageItem);
        int iIndexOf = this.t.indexOf(imageItem);
        if (iIndexOf != -1) {
            this.i.setCurrentItem(iIndexOf, false);
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public abstract List<ImageItem> oa();

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Intent intent = new Intent();
        intent.putExtra("request_type_tag", 0);
        setResult(-1, intent);
        finish();
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        int iE;
        if (compoundButton.isPressed() && this.q <= this.t.size() - 1) {
            ImageItem imageItem = this.t.get(this.q);
            if (z && this.s.f() >= (iE = this.s.e())) {
                f2b.c("BaseAlbumPhotoPreviewActivity", "[onClick] have max selectLimit =  " + iE);
                int iH = this.s.h();
                iin.e(jf8.a().getResources().getQuantityString(R$plurals.photo_album_max_photos, iH, Integer.valueOf(iH)));
                this.m.setChecked(false);
                return;
            }
            this.s.a(this.q, imageItem, z);
            f2b.c("BaseAlbumPhotoPreviewActivity", "[onCheckedChanged] mCurrentPosition " + this.q + " imageItem " + imageItem + " isChecked " + z);
            ra(z, imageItem);
            ta(this.s.g().size());
            ua();
            this.p.notifyDataSetChanged();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        rh6.b(view);
        int id = view.getId();
        if (id == R$id.tv_cancle) {
            Intent intent = new Intent();
            intent.putExtra("request_type_tag", 0);
            setResult(-1, intent);
            finish();
            return;
        }
        if (id == R$id.tv_add_photo) {
            Intent intent2 = new Intent();
            intent2.putExtra("request_type_tag", 1);
            setResult(-1, intent2);
            finish();
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        setContentView(R$layout.photo_activity_album_photo_preview);
        this.q = getIntent().getIntExtra("extra_selected_image_position", 0);
        this.r = getIntent().getBooleanExtra("extra_preview_mode", true);
        qa();
        this.v = new n60();
        pa();
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i, float f, int i2) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i) {
        this.q = i;
        sa(i);
    }

    public void pa() throws Resources.NotFoundException {
        this.s = oje.d();
        this.t = new ArrayList();
        this.u = new ArrayList();
        List<ImageItem> listOa = oa();
        if (listOa == null || listOa.size() == 0) {
            return;
        }
        this.t.addAll(listOa);
        this.u.addAll(this.s.g());
        AlbumWatchFacePreviewPhotoPageAdapter albumWatchFacePreviewPhotoPageAdapter = new AlbumWatchFacePreviewPhotoPageAdapter(this, this.t);
        this.o = albumWatchFacePreviewPhotoPageAdapter;
        this.i.setAdapter(albumWatchFacePreviewPhotoPageAdapter);
        this.i.setCurrentItem(this.q, false);
        this.i.setOnPageChangeListener(this);
        this.p = new AlbumWatchFacePreviewPhotoHorizontalAdapter(this, this.u);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(0);
        this.n.setLayoutManager(linearLayoutManager);
        this.n.setAdapter(this.p);
        this.p.setOnItemClickListener(this);
        ua();
        sa(this.q);
    }

    public void qa() {
        changeStatusBarStyle(getResources().getColor(R$color.photo_base_black));
        getWindow().getDecorView().setSystemUiVisibility(1280);
        this.i = (ViewPager) findViewById(R$id.vp_pager);
        this.j = (TextView) findViewById(R$id.tv_cancle);
        this.k = (TextView) findViewById(R$id.tv_add_photo);
        this.l = (TextView) findViewById(R$id.tv_selected_title);
        this.n = (RecyclerView) findViewById(R$id.crv_photo);
        CheckBox checkBox = (CheckBox) findViewById(R$id.iv_select);
        this.m = checkBox;
        checkBox.setVisibility(this.r ? 0 : 8);
        this.k.setVisibility(this.r ? 0 : 4);
        this.j.setOnClickListener(this);
        this.k.setOnClickListener(this);
        this.m.setOnCheckedChangeListener(this);
    }

    public abstract void ra(boolean z, ImageItem imageItem);

    public void ta(int i) {
        if (this.u != null) {
            this.l.setText(String.format(getString(R$string.photo_album_title_select_format), Integer.valueOf(i), Integer.valueOf(this.r ? oje.d().e() : oje.d().h())));
        }
    }
}
