package com.heytap.health.watch0.watchface.business.album.business.preview;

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
import com.heytap.health.watch0.watchface.R$color;
import com.heytap.health.watch0.watchface.R$id;
import com.heytap.health.watch0.watchface.R$layout;
import com.heytap.health.watch0.watchface.R$plurals;
import com.heytap.health.watch0.watchface.R$string;
import com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity;
import com.heytap.health.watch0.watchface.business.album.bean.ImageItem;
import com.heytap.health.watch0.watchface.business.album.business.preview.AlbumWatchFacePreviewPhotoHorizontalAdapter;
import com.oplus.aiunit.vision.d3a;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.hp9;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.j00;
import com.oplus.aiunit.vision.j60;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.m60;
import com.oplus.aiunit.vision.qh6;
import com.oplus.aiunit.vision.rnp;
import com.oplus.aiunit.vision.vfl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class BaseAlbumPhotoPreviewActivity extends BaseWatchFaceActivity<Object, j60> implements hp9, View.OnClickListener, ViewPager.OnPageChangeListener, AlbumWatchFacePreviewPhotoHorizontalAdapter.a, CompoundButton.OnCheckedChangeListener {
    public ViewPager k;
    public TextView l;
    public TextView m;
    public TextView n;
    public CheckBox o;
    public RecyclerView p;
    public AlbumWatchFacePreviewPhotoPageAdapter q;
    public AlbumWatchFacePreviewPhotoHorizontalAdapter r;
    public int s;
    public boolean t;
    public d3a u;
    public List<ImageItem> v;
    public List<ImageItem> w;
    public vfl x;

    public static void Aa(Context context, Class<? extends BaseAlbumPhotoPreviewActivity> cls, int i, boolean z, int i2) {
        Intent intent = new Intent(context, cls);
        intent.putExtra("extra_selected_image_position", i);
        intent.putExtra("extra_preview_mode", z);
        ((Activity) context).startActivityForResult(intent, i2);
    }

    private void wa(int i) {
        xa(this.u.h().size());
        if (i > this.v.size() - 1) {
            return;
        }
        ImageItem imageItem = this.v.get(i);
        this.o.setChecked(this.u.h().contains(imageItem));
        int iIndexOf = this.r.t().indexOf(imageItem);
        if (iIndexOf != -1) {
            this.p.scrollToPosition(iIndexOf);
            this.r.x(imageItem);
        } else {
            this.r.x(null);
        }
        this.r.notifyDataSetChanged();
    }

    private void ya() {
        List<ImageItem> list = this.w;
        boolean z = false;
        boolean z2 = list == null || list.size() == 0;
        if (!z2) {
            Iterator<ImageItem> it = this.w.iterator();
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
        this.m.setTextColor(getResources().getColor(z ? R$color.watch_face_common_dark_gray : R$color.watch_face_base_white));
        this.m.setEnabled(!z);
    }

    public static void za(Context context, Class<? extends BaseAlbumPhotoPreviewActivity> cls, int i, int i2) {
        Aa(context, cls, i, true, i2);
    }

    @Override // com.heytap.health.watch0.watchface.business.album.business.preview.AlbumWatchFacePreviewPhotoHorizontalAdapter.a
    public void a(int i) throws Resources.NotFoundException {
        this.s = i;
        ImageItem imageItem = this.w.get(i);
        hnp.a("BaseAlbumPhotoPreviewActivity", "[onItemClick] position =  " + i + " imageItem " + imageItem);
        int iIndexOf = this.v.indexOf(imageItem);
        if (iIndexOf != -1) {
            this.k.setCurrentItem(iIndexOf, false);
        }
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity
    public View oa() {
        return View.inflate(this, R$layout.watch_face_op_activity_album_photo_preview, null);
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
        int iF;
        if (compoundButton.isPressed() && this.s <= this.v.size() - 1) {
            ImageItem imageItem = this.v.get(this.s);
            if (z && this.u.g() >= (iF = this.u.f())) {
                hnp.a("BaseAlbumPhotoPreviewActivity", "[onClick] have max selectLimit =  " + iF);
                int i = this.u.i();
                iin.e(jf8.a().getResources().getQuantityString(R$plurals.watch_face_album_max_photos, i, Integer.valueOf(i)));
                this.o.setChecked(false);
                return;
            }
            this.u.a(this.s, imageItem, z);
            hnp.a("BaseAlbumPhotoPreviewActivity", "[onCheckedChanged] mCurrentPosition " + this.s + " imageItem " + imageItem + " isChecked " + z);
            va(z, imageItem);
            xa(this.u.h().size());
            ya();
            this.r.notifyDataSetChanged();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        qh6.e(view);
        int id = view.getId();
        if (id == R$id.tv_cancle) {
            Intent intent = new Intent();
            intent.putExtra("request_type_tag", 0);
            setResult(-1, intent);
            finish();
            return;
        }
        if (id == R$id.tv_add_photo && j00.c(this)) {
            Intent intent2 = new Intent();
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
        this.s = i;
        wa(i);
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity
    public void pa(Intent intent) {
        super.pa(intent);
        this.s = intent.getIntExtra("extra_selected_image_position", 0);
        this.t = intent.getBooleanExtra("extra_preview_mode", true);
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity
    public void qa(Bundle bundle) throws Resources.NotFoundException {
        super.qa(bundle);
        this.u = d3a.e();
        this.v = new ArrayList();
        this.w = new ArrayList();
        List<ImageItem> listTa = ta();
        if (listTa == null || listTa.size() == 0) {
            return;
        }
        this.v.addAll(listTa);
        this.w.addAll(this.u.h());
        AlbumWatchFacePreviewPhotoPageAdapter albumWatchFacePreviewPhotoPageAdapter = new AlbumWatchFacePreviewPhotoPageAdapter(this, this.v, this.x);
        this.q = albumWatchFacePreviewPhotoPageAdapter;
        this.k.setAdapter(albumWatchFacePreviewPhotoPageAdapter);
        this.k.setCurrentItem(this.s, false);
        this.k.setOnPageChangeListener(this);
        this.r = new AlbumWatchFacePreviewPhotoHorizontalAdapter(this, this.w, this.x);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.i);
        linearLayoutManager.setOrientation(0);
        this.p.setLayoutManager(linearLayoutManager);
        this.p.setAdapter(this.r);
        this.r.setOnItemClickListener(this);
        ya();
        wa(this.s);
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity
    public void sa(Bundle bundle) {
        changeStatusBarStyle(getResources().getColor(R$color.watch_face_base_black));
        getWindow().getDecorView().setSystemUiVisibility(1280);
        this.k = (ViewPager) findViewById(R$id.vp_pager);
        this.l = (TextView) findViewById(R$id.tv_cancle);
        this.m = (TextView) findViewById(R$id.tv_add_photo);
        this.n = (TextView) findViewById(R$id.tv_selected_title);
        this.p = (RecyclerView) findViewById(R$id.crv_photo);
        CheckBox checkBox = (CheckBox) findViewById(R$id.iv_select);
        this.o = checkBox;
        checkBox.setVisibility(this.t ? 0 : 8);
        this.m.setVisibility(this.t ? 0 : 4);
        this.l.setOnClickListener(this);
        this.m.setOnClickListener(this);
        this.o.setOnCheckedChangeListener(this);
    }

    public abstract List<ImageItem> ta();

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity
    /* renamed from: ua, reason: merged with bridge method [inline-methods] */
    public j60 ra() {
        this.x = rnp.j().d().i();
        return new m60();
    }

    public abstract void va(boolean z, ImageItem imageItem);

    public void xa(int i) {
        if (this.w != null) {
            this.n.setText(String.format(getString(R$string.watch_face_album_title_select_format), Integer.valueOf(i), Integer.valueOf(this.t ? d3a.e().f() : 10)));
        }
    }
}
