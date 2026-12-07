package com.heytap.health.watch.watchface.business.album.business.edit;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.watch.colorconnect.event.ColorConnectAnnotation;
import com.heytap.health.watch.colorconnect.event.ColorConnectEventController;
import com.heytap.health.watch.colorconnect.event.ThreadMode;
import com.heytap.health.watch.watchface.R$dimen;
import com.heytap.health.watch.watchface.R$drawable;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$plurals;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.base.BaseWatchFaceActivity;
import com.heytap.health.watch.watchface.business.album.bean.TransmitProcessNotifyBean;
import com.heytap.health.watch.watchface.business.album.view.ElasticScrollView;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch.watchface.view.WatchFaceView;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.cq7;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.geh;
import com.oplus.aiunit.vision.hto;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.l50;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.ph6;
import com.oplus.aiunit.vision.rj8;
import com.oplus.aiunit.vision.rlp;
import com.oplus.aiunit.vision.x40;
import com.oplus.aiunit.vision.z40;
import com.oplus.aiunit.vision.zde;

/* loaded from: classes2.dex */
public class AlbumWatchFaceEditActivity extends BaseWatchFaceActivity<z40, x40> implements z40, View.OnClickListener, ElasticScrollView.a {
    public View A;
    public View B;
    public ImageView C;
    public ElasticScrollView D;
    public Drawable E;
    public int F;
    public io.reactivex.rxjava3.disposables.a G;
    public WatchFaceView l;
    public View m;
    public ImageView n;
    public View o;
    public View p;
    public ImageView q;
    public ImageView r;
    public TextView s;
    public TextView t;
    public TextView u;
    public TextView v;
    public View w;
    public View x;
    public ImageView y;
    public View z;

    public class a implements zde.f {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            ((x40) AlbumWatchFaceEditActivity.this.k).x();
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
        }
    }

    public static void Ca(Activity activity) {
        Intent intent = new Intent(activity, (Class<?>) AlbumWatchFaceEditActivity.class);
        intent.setFlags(67108864);
        activity.startActivity(intent);
    }

    public final void Aa() {
        new zde.d(this, 6).o(rj8.a).n(new a()).t();
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    /* renamed from: Ba, reason: merged with bridge method [inline-methods] */
    public x40 sa() {
        return new l50();
    }

    @Override // com.oplus.aiunit.vision.z40
    public void D(int i) {
        if (rlp.l().o()) {
            this.s.setText(getString(R$string.watch_face_album_photo_transmitting));
        } else {
            this.s.setText(i == 0 ? getString(R$string.watch_face_album_custom_no_add_tips) : getResources().getQuantityString(R$plurals.watch_face_album_photo_format, i, Integer.valueOf(i)));
        }
        this.t.setVisibility(i == 0 ? 0 : 8);
    }

    public final /* synthetic */ void Da(TransmitProcessNotifyBean transmitProcessNotifyBean) throws Throwable {
        f2b.c("AlbumWatchFaceEditActivity", " Receive BUS_TAG_NOTIFY_TRANSMIT_FILE " + transmitProcessNotifyBean + " Thread " + Thread.currentThread().getName());
        P p = this.k;
        if (p != 0 && ((x40) p).r() && transmitProcessNotifyBean.getType() == 0) {
            Fa(transmitProcessNotifyBean);
        } else {
            if (this.k == 0 || transmitProcessNotifyBean.getType() != 1) {
                return;
            }
            Ga(transmitProcessNotifyBean);
        }
    }

    public final /* synthetic */ void Ea(Drawable drawable, int i) {
        this.n.setImageDrawable(drawable);
    }

    public final void Fa(TransmitProcessNotifyBean transmitProcessNotifyBean) {
        if (transmitProcessNotifyBean.getSuccessCount() == 1) {
            if (((x40) this.k).r()) {
                ((x40) this.k).v();
            }
            ((x40) this.k).s();
        }
        Ha(transmitProcessNotifyBean);
    }

    @Override // com.oplus.aiunit.vision.z40
    public void G(int i) {
        this.z.setVisibility(i);
        this.v.setVisibility(i);
    }

    public final void Ga(TransmitProcessNotifyBean transmitProcessNotifyBean) {
        if (transmitProcessNotifyBean.getSuccessCount() == 1) {
            if (!((x40) this.k).r()) {
                ((x40) this.k).w();
            }
            if (transmitProcessNotifyBean.isNeedRefresh()) {
                ((x40) this.k).s();
            }
        }
        Ia(transmitProcessNotifyBean);
    }

    public final void Ha(TransmitProcessNotifyBean transmitProcessNotifyBean) {
        if (rlp.l().q()) {
            this.s.setText(getString(R$string.watch_face_album_photo_transmitting));
        } else {
            int successCount = transmitProcessNotifyBean.getSuccessCount();
            this.s.setText(getResources().getQuantityString(R$plurals.watch_face_album_photo_format, successCount, Integer.valueOf(successCount)));
        }
    }

    public final void Ia(TransmitProcessNotifyBean transmitProcessNotifyBean) {
        if (rlp.l().q()) {
            this.u.setText(getString(R$string.watch_face_album_photo_transmitting));
        } else {
            ((x40) this.k).w();
        }
    }

    public final void Ja(View view, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        marginLayoutParams.topMargin = i;
        view.setLayoutParams(marginLayoutParams);
    }

    public final void Ka() {
        if (rlp.l().o()) {
            this.s.setText(getString(R$string.watch_face_album_photo_transmitting));
        } else if (rlp.l().p()) {
            this.u.setText(getString(R$string.watch_face_album_photo_transmitting));
        }
    }

    @Override // com.oplus.aiunit.vision.z40
    public void L(boolean z) {
        this.o.setBackground(z ? this.E : null);
        this.p.setBackground(z ? null : this.E);
    }

    @Override // com.oplus.aiunit.vision.z40
    public void V(String str) {
        if (rlp.l().p()) {
            this.u.setText(getString(R$string.watch_face_album_photo_transmitting));
        } else if (TextUtils.isEmpty(str)) {
            this.u.setText(R$string.watch_face_album_memory_no_add_tips);
        } else {
            this.u.setText(str);
        }
    }

    @Override // com.oplus.aiunit.vision.z40
    public void g0(boolean z, boolean z2) {
        int i = 8;
        this.w.setVisibility(z ? 0 : 8);
        this.A.setVisibility((z || !z2) ? 8 : 0);
        this.y.setVisibility((z && z2) ? 0 : 8);
        ImageView imageView = this.C;
        if (!z && z2) {
            i = 0;
        }
        imageView.setVisibility(i);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.v31
    public boolean isFullScreen() {
        return true;
    }

    @Override // com.heytap.health.watch.watchface.business.album.view.ElasticScrollView.a
    public void l0(float f) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.l.getLayoutParams();
        marginLayoutParams.topMargin = (int) (this.F + f);
        this.l.setLayoutParams(marginLayoutParams);
    }

    @Override // com.oplus.aiunit.vision.z40
    public void o0(Bitmap bitmap, boolean z) {
        this.l.setWatchFaceImage(bitmap);
        cq7.e(this, bitmap, 0, new cq7.a() { // from class: com.oplus.aiunit.vision.u40
            @Override // com.oplus.aiunit.vision.cq7.a
            public final void a(Drawable drawable, int i) {
                this.a.Ea(drawable, i);
            }
        });
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public View oa() {
        return View.inflate(this, R$layout.watch_face_activity_album_edit, null);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        f2b.c("AlbumWatchFaceEditActivity", "[onActivityResult] requestCode " + i + " resultCode " + i2);
        if (i == 1 && i2 == -1) {
            ((x40) this.k).z();
            if (intent.getBooleanExtra("tag_is_modify", false)) {
                ((x40) this.k).s();
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ph6.d(view);
        int id = view.getId();
        if (id == R$id.ll_photo_select_title) {
            ((x40) this.k).y();
            return;
        }
        if (id == R$id.ccv_card_up) {
            ((x40) this.k).t(true);
            return;
        }
        if (id == R$id.ccv_card_down) {
            ((x40) this.k).t(false);
            return;
        }
        if (id == R$id.ll_memory_photo_title) {
            Aa();
            return;
        }
        if (id == R$id.ll_custom_item) {
            if (rlp.l().q()) {
                iin.e(getString(R$string.watch_face_album_operate_no_allow));
                return;
            } else {
                ((x40) this.k).q(true);
                return;
            }
        }
        if (id == R$id.ll_memory_item) {
            if (rlp.l().q()) {
                iin.e(getString(R$string.watch_face_album_operate_no_allow));
            } else {
                ((x40) this.k).q(false);
            }
        }
    }

    @ColorConnectAnnotation(thread = ThreadMode.MAIN_THREAD)
    public void onColorConnectEvent(Proto.WatchFaceMessage watchFaceMessage) {
        Proto.WatchFace watchFace;
        if (watchFaceMessage != null) {
            Proto.WatchFacesActionEvent actionEvent = watchFaceMessage.getBody().getActionEvent();
            f2b.c("AlbumWatchFaceEditActivity", "  actionEvent -->" + actionEvent);
            if (actionEvent == null || (watchFace = actionEvent.getWatchFace()) == null) {
                return;
            }
            String strH = hto.k().h();
            f2b.c("AlbumWatchFaceEditActivity", " albumWatchFaceKey " + strH + " watchface -->" + watchFace.getWatchFaceKey());
            if (!TextUtils.equals(strH, watchFace.getWatchFaceKey()) || watchFace.getPositionIndex() == -1) {
                return;
            }
            ((x40) this.k).u(watchFace.getStyleIndex() == 0);
        }
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ColorConnectEventController.getInstance().register(this);
        za();
        dxg.f("660404");
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.G != null) {
            geh.a().f(this.G);
        }
        ColorConnectEventController.getInstance().unregister(this);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        Ka();
    }

    @Override // com.oplus.aiunit.vision.z40
    public void q0(Bitmap bitmap, Bitmap bitmap2) {
        this.q.setImageBitmap(bitmap);
        this.r.setImageBitmap(bitmap2);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public void ta(Bundle bundle) {
        changeStatusBarStyle(0);
        fitStatusBar(false, this.mFullScreen);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle("");
        initToolbar(this.mToolbar, true);
        this.m = findViewById(R$id.fl_header_bg);
        this.n = (ImageView) findViewById(R$id.v_theme_watch_face);
        this.l = (WatchFaceView) findViewById(R$id.wfv_watch);
        this.y = (ImageView) findViewById(R$id.iv_self_switch);
        this.w = findViewById(R$id.ll_photo_select_title);
        this.x = findViewById(R$id.ll_custom_item);
        ElasticScrollView elasticScrollView = (ElasticScrollView) findViewById(R$id.sv_content);
        this.D = elasticScrollView;
        elasticScrollView.setZoomView(this.n);
        this.D.setOnLayoutChangeListener(this);
        if (ml0.o(this)) {
            this.n.setAlpha(0.8f);
        }
        this.v = (TextView) findViewById(R$id.tv_album_type_title);
        this.o = findViewById(R$id.iv_select_bg_up);
        this.p = findViewById(R$id.iv_select_bg_down);
        this.q = (ImageView) findViewById(R$id.ccv_card_up);
        this.r = (ImageView) findViewById(R$id.ccv_card_down);
        this.s = (TextView) findViewById(R$id.tv_photo_num_title);
        this.t = (TextView) findViewById(R$id.tv_add_photo);
        this.z = findViewById(R$id.ll_memory_root);
        this.u = (TextView) findViewById(R$id.tv_memory_photo_title);
        this.A = findViewById(R$id.ll_memory_photo_title);
        this.B = findViewById(R$id.ll_memory_item);
        this.C = (ImageView) findViewById(R$id.iv_memory_switch);
        this.E = getDrawable(R$drawable.watch_face_album_item_select_bg);
        this.F = getResources().getDimensionPixelOffset(R$dimen.watch_face_margin_90);
        Ja(this.m, oth.g());
        this.l.o();
        this.q.setOnClickListener(this);
        this.r.setOnClickListener(this);
        this.y.setOnClickListener(this);
        this.C.setOnClickListener(this);
        this.w.setOnClickListener(this);
        this.A.setOnClickListener(this);
        this.x.setOnClickListener(this);
        this.B.setOnClickListener(this);
    }

    public final void za() {
        this.G = geh.a().d(TransmitProcessNotifyBean.class, new a04() { // from class: com.oplus.aiunit.vision.s40
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.Da((TransmitProcessNotifyBean) obj);
            }
        }, oc0.b());
    }
}
