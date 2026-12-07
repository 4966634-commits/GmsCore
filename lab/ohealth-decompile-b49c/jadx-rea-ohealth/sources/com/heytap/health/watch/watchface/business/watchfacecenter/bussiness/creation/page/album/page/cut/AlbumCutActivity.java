package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.cut;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.watch.watchface.R$color;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.base.BaseDeviceInfoActivity;
import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.cut.AlbumCutPhotoHorizontalAdapter;
import com.heytap.health.watch.watchface.business.watchfacecenter.view.ClipImageView;
import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.kc4;
import com.oplus.aiunit.vision.m00;
import com.oplus.aiunit.vision.m30;
import com.oplus.aiunit.vision.n00;
import com.oplus.aiunit.vision.onp;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.s00;
import com.oplus.aiunit.vision.ufl;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class AlbumCutActivity extends BaseDeviceInfoActivity<n00, m00> implements n00, AlbumCutPhotoHorizontalAdapter.a, View.OnClickListener {
    public ClipImageView m;
    public RecyclerView n;
    public ImageView o;
    public ImageView p;
    public List<ImageItem> q;
    public ufl r;
    public AlbumCutPhotoHorizontalAdapter s;
    public Map<Integer, kc4> t = new HashMap();
    public int u;

    public final void Aa(final String str, final float[] fArr) {
        this.m.post(new Runnable() { // from class: com.oplus.aiunit.vision.l00
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                this.i.za(str, fArr);
            }
        });
    }

    public final void Ba(int i, float[] fArr) {
        List<ImageItem> list = this.q;
        if (list == null || list.size() <= i) {
            return;
        }
        String str = this.q.get(i).mUriPath;
        hnp.a("AlbumCutActivity", "[showOneImage] path " + str + ",pos " + i);
        Aa(str, fArr);
    }

    public final void Ca(int i) {
        this.s.w(i);
        this.s.notifyDataSetChanged();
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.cut.AlbumCutPhotoHorizontalAdapter.a
    public void a(int i) {
        hnp.a("AlbumCutActivity", "[onItemClick] mLastPos " + this.u + ",position " + i);
        xa(this.u);
        Ca(i);
        kc4 kc4Var = this.t.containsKey(Integer.valueOf(i)) ? this.t.get(Integer.valueOf(i)) : null;
        Ba(i, kc4Var != null ? kc4Var.d() : null);
        this.u = i;
    }

    @Override // com.oplus.aiunit.vision.n00
    public void f0(List<ImageItem> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        this.q.addAll(list);
        this.s.notifyDataSetChanged();
        Ba(0, null);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseDeviceInfoActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public View oa() {
        return View.inflate(this, R$layout.watch_face_activity_album_cut, null);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R$id.iv_cut_cancel) {
            finish();
        } else if (id == R$id.iv_cut_determine) {
            xa(this.u);
            ((m00) this.k).t(this.t);
        }
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public void ta(Bundle bundle) {
        changeStatusBarStyle(getResources().getColor(R$color.watch_face_base_black));
        getWindow().getDecorView().setSystemUiVisibility(1280);
        this.m = (ClipImageView) findViewById(R$id.clip_image_view);
        this.o = (ImageView) findViewById(R$id.iv_cut_cancel);
        this.p = (ImageView) findViewById(R$id.iv_cut_determine);
        this.n = (RecyclerView) findViewById(R$id.crv_photo);
        this.q = new ArrayList();
        Proto.DeviceInfo deviceInfoH = onp.l().h();
        this.r = onp.l().g().n();
        this.m.h(deviceInfoH.getScreenWidth(), deviceInfoH.getScreenHeight());
        if (deviceInfoH.getScreenType() == Proto.ScreenType.SCREEN_TYPE_OVAL) {
            this.m.setRoundCorner(oth.e(this) - (oth.a(this, 44.0f) * 2));
        }
        this.m.setShowBorder(false);
        this.s = new AlbumCutPhotoHorizontalAdapter(this, this.q, this.r);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(0);
        this.n.setLayoutManager(linearLayoutManager);
        this.n.setAdapter(this.s);
        this.s.setOnItemClickListener(this);
        this.o.setOnClickListener(this);
        this.p.setOnClickListener(this);
    }

    public final void xa(int i) {
        if (this.m.e()) {
            float[] clipMatrixValues = this.m.getClipMatrixValues();
            Bitmap bitmapB = this.m.b();
            this.t.put(Integer.valueOf(i), new kc4(this.q.get(i).mUriPath, clipMatrixValues, bitmapB, this.m.getCropParams()));
            this.s.x(i, true);
        }
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    /* renamed from: ya, reason: merged with bridge method [inline-methods] */
    public m00 sa() {
        return new s00();
    }

    public final /* synthetic */ void za(String str, float[] fArr) throws IOException {
        ClipImageView clipImageView = this.m;
        if (clipImageView == null) {
            hnp.g("AlbumCutActivity", "[setImageAndClipParams] mClipView = null ,and return.");
        } else {
            this.m.i(m30.a(str, clipImageView.getClipBorder().width()), fArr);
        }
    }
}
