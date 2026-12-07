package com.heytap.health.watch0.watchface.business.album.business.edit;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.drawable.DrawableCompat;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.view.RoundedImageView;
import com.heytap.health.base.view.dialog.AlertDismissDialog;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch0.watchface.R$dimen;
import com.heytap.health.watch0.watchface.R$id;
import com.heytap.health.watch0.watchface.R$layout;
import com.heytap.health.watch0.watchface.R$plurals;
import com.heytap.health.watch0.watchface.R$string;
import com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity;
import com.heytap.health.watch0.watchface.business.album.bean.TransmitProcessNotifyBean;
import com.heytap.health.watch0.watchface.business.album.view.ElasticScrollView;
import com.heytap.health.watch0.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch0.watchface.view.WatchFaceView;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.dq7;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.ieh;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.k1p;
import com.oplus.aiunit.vision.k50;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.qh6;
import com.oplus.aiunit.vision.rj8;
import com.oplus.aiunit.vision.rnp;
import com.oplus.aiunit.vision.t51;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.ulp;
import com.oplus.aiunit.vision.w40;
import com.oplus.aiunit.vision.y40;
import com.oplus.aiunit.vision.zde;
import com.oplus.aiunit.vision.zv4;
import java.util.Locale;

/* loaded from: classes2.dex */
public class AlbumWatchFaceEditActivity extends BaseWatchFaceActivity<y40, w40> implements y40, View.OnClickListener, ElasticScrollView.a, zv4 {
    public GradientDrawable A;
    public int B;
    public io.reactivex.rxjava3.disposables.a C;
    public Proto.DeviceInfo D;
    public WatchFaceView k;
    public ImageView l;
    public View m;
    public View n;
    public RoundedImageView o;
    public RoundedImageView p;
    public TextView q;
    public TextView r;
    public TextView s;
    public TextView t;
    public View u;
    public ImageView v;
    public View w;
    public View x;
    public ImageView y;
    public ElasticScrollView z;

    public class a implements zde.f {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            ((w40) AlbumWatchFaceEditActivity.this.j).w();
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
        }
    }

    public class b implements DialogInterface.OnClickListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
        }
    }

    public class c implements DialogInterface.OnClickListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            u1.c().a("/watch_face_oplus/main/edit/EditWatchPanelActivity").navigation(AlbumWatchFaceEditActivity.this, 2);
            dialogInterface.dismiss();
        }
    }

    public static void Aa(Activity activity) {
        Intent intent = new Intent(activity, (Class<?>) AlbumWatchFaceEditActivity.class);
        intent.setFlags(67108864);
        activity.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Da(Drawable drawable, int i) {
        this.l.setImageDrawable(drawable);
    }

    private void Ia(View view, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        marginLayoutParams.topMargin = i;
        view.setLayoutParams(marginLayoutParams);
    }

    private void Ja() {
        if (ulp.g().i()) {
            this.q.setText(getString(R$string.watch_face_album_photo_transmitting));
        } else if (ulp.g().j()) {
            this.s.setText(getString(R$string.watch_face_album_photo_transmitting));
        }
    }

    private void xa() {
        this.C = ieh.a().c(TransmitProcessNotifyBean.class, new a04() { // from class: com.oplus.aiunit.vision.r40
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.Ba((TransmitProcessNotifyBean) obj);
            }
        }, oc0.b());
    }

    private void ya() {
        new zde.d(this, 6).o(rj8.a).n(new a()).t();
    }

    public final /* synthetic */ void Ba(TransmitProcessNotifyBean transmitProcessNotifyBean) throws Throwable {
        hnp.a("AlbumWatchFaceEditActivity", " Receive BUS_TAG_NOTIFY_TRANSMIT_FILE " + transmitProcessNotifyBean + " Thread " + Thread.currentThread().getName());
        P p = this.j;
        if (p != 0 && ((w40) p).q() && transmitProcessNotifyBean.getType() == 0) {
            Ea(transmitProcessNotifyBean);
        } else {
            if (this.j == 0 || transmitProcessNotifyBean.getType() != 1) {
                return;
            }
            Fa(transmitProcessNotifyBean);
        }
    }

    public final /* synthetic */ void Ca(BaseWatchFaceBean baseWatchFaceBean) {
        ((w40) this.j).t(baseWatchFaceBean.getCurrentStyleIndex() == 0);
    }

    @Override // com.oplus.aiunit.vision.y40
    public void D(int i) {
        if (ulp.g().i()) {
            this.q.setText(getString(R$string.watch_face_album_photo_transmitting));
        } else {
            this.q.setText(i == 0 ? getString(R$string.watch_face_album_custom_no_add_tips) : getResources().getQuantityString(R$plurals.watch_face_album_photo_format, i, Integer.valueOf(i)));
        }
        this.r.setVisibility(i == 0 ? 0 : 8);
    }

    public final void Ea(TransmitProcessNotifyBean transmitProcessNotifyBean) {
        if (transmitProcessNotifyBean.getSuccessCount() == 1) {
            if (((w40) this.j).q()) {
                ((w40) this.j).u();
            }
            ((w40) this.j).r();
        }
        Ga(transmitProcessNotifyBean);
    }

    public final void Fa(TransmitProcessNotifyBean transmitProcessNotifyBean) {
        if (transmitProcessNotifyBean.getSuccessCount() == 1) {
            if (!((w40) this.j).q()) {
                ((w40) this.j).v();
            }
            if (transmitProcessNotifyBean.isNeedRefresh()) {
                ((w40) this.j).r();
            }
        }
        Ha(transmitProcessNotifyBean);
    }

    @Override // com.oplus.aiunit.vision.y40
    public void G(int i) {
        this.w.setVisibility(i);
        this.t.setVisibility(i);
    }

    public final void Ga(TransmitProcessNotifyBean transmitProcessNotifyBean) {
        if (ulp.g().k()) {
            this.q.setText(getString(R$string.watch_face_album_photo_transmitting));
        } else {
            int successCount = transmitProcessNotifyBean.getSuccessCount();
            this.q.setText(getResources().getQuantityString(R$plurals.watch_face_album_photo_format, successCount, Integer.valueOf(successCount)));
        }
    }

    public final void Ha(TransmitProcessNotifyBean transmitProcessNotifyBean) {
        if (ulp.g().k()) {
            this.s.setText(getString(R$string.watch_face_album_photo_transmitting));
        } else {
            ((w40) this.j).v();
        }
    }

    @Override // com.oplus.aiunit.vision.y40
    public void L(boolean z) {
        this.m.setBackground(z ? this.A : null);
        this.n.setBackground(z ? null : this.A);
    }

    @Override // com.oplus.aiunit.vision.y40
    public void V(String str) {
        if (ulp.g().j()) {
            this.s.setText(getString(R$string.watch_face_album_photo_transmitting));
        } else if (TextUtils.isEmpty(str)) {
            this.s.setText(R$string.watch_face_album_memory_no_add_tips);
        } else {
            this.s.setText(str);
        }
    }

    @Override // com.oplus.aiunit.vision.y40
    public void g0(boolean z, boolean z2) {
        int i = 8;
        this.u.setVisibility(z ? 0 : 8);
        this.x.setVisibility((z || !z2) ? 8 : 0);
        this.v.setVisibility((z && z2) ? 0 : 8);
        ImageView imageView = this.y;
        if (!z && z2) {
            i = 0;
        }
        imageView.setVisibility(i);
    }

    @Override // com.oplus.aiunit.vision.zv4
    public void g8(int i, int i2) {
        if (i2 == 4 && i == -1) {
            t51 t51VarG = rnp.j().g(this.D);
            String albumWfUnique = t51VarG.c().getAlbumWfUnique();
            for (final BaseWatchFaceBean baseWatchFaceBean : t51VarG.g()) {
                if (baseWatchFaceBean.isCurrent() && TextUtils.equals(albumWfUnique, baseWatchFaceBean.getWfUnique())) {
                    runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.v40
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.i.Ca(baseWatchFaceBean);
                        }
                    });
                    return;
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.zv4
    public String getDeviceMac() {
        return this.D.getDeviceMac();
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.v31
    public boolean isFullScreen() {
        return true;
    }

    @Override // com.heytap.health.watch0.watchface.business.album.view.ElasticScrollView.a
    public void l0(float f) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.k.getLayoutParams();
        marginLayoutParams.topMargin = (int) (this.B + f);
        this.k.setLayoutParams(marginLayoutParams);
    }

    @Override // com.oplus.aiunit.vision.y40
    public void o0(Bitmap bitmap, boolean z) {
        this.k.setWatchFaceImage(bitmap);
        dq7.e(this, bitmap, 0, new dq7.a() { // from class: com.oplus.aiunit.vision.t40
            @Override // com.oplus.aiunit.vision.dq7.a
            public final void a(Drawable drawable, int i) {
                this.a.Da(drawable, i);
            }
        });
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity
    public View oa() {
        return View.inflate(this, R$layout.watch_face_op_activity_album_edit, null);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        hnp.a("AlbumWatchFaceEditActivity", "[onActivityResult] requestCode " + i + " resultCode " + i2);
        if (i == 1 && i2 == -1) {
            ((w40) this.j).y();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        qh6.e(view);
        int id = view.getId();
        if (id == R$id.ll_photo_select_title) {
            ((w40) this.j).x();
            return;
        }
        if (id == R$id.ccv_card_up) {
            ((w40) this.j).s(true);
            return;
        }
        if (id == R$id.ccv_card_down) {
            ((w40) this.j).s(false);
            return;
        }
        if (id == R$id.ll_memory_photo_title) {
            ya();
            return;
        }
        if (id == R$id.ll_custom_item) {
            if (ulp.g().i()) {
                iin.e(getString(R$string.watch_face_album_operate_no_allow));
                return;
            } else {
                ((w40) this.j).p(true);
                return;
            }
        }
        if (id == R$id.ll_memory_item) {
            if (ulp.g().j()) {
                iin.e(getString(R$string.watch_face_album_operate_no_allow));
            } else {
                ((w40) this.j).p(false);
            }
        }
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        rnp.j().m(this);
        xa();
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.C != null) {
            ieh.a().e(this.C);
        }
        rnp.j().n(this);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        Ja();
    }

    @Override // com.oplus.aiunit.vision.y40
    public void q0(Bitmap bitmap, Bitmap bitmap2) {
        this.o.setImageBitmap(bitmap);
        this.p.setImageBitmap(bitmap2);
    }

    @Override // com.oplus.aiunit.vision.y40
    public void q6(int i) {
        new AlertDismissDialog.Builder(this).setTitle(getResources().getString(R$string.watch_face_watch_face_count_touch_max)).setMessage(String.format(Locale.getDefault(), getString(R$string.watch_face_watch_face_count_touch_max_tips), Integer.valueOf(i))).setPositiveButton(getString(R$string.watch_face_remove_form_my), new c()).setNegativeButton(getString(R$string.watch_face_cancel), new b()).create().show();
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity
    public void sa(Bundle bundle) {
        changeStatusBarStyle(0);
        fitStatusBar(false, this.mFullScreen);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle("");
        initToolbar(this.mToolbar, true);
        Drawable navigationIcon = this.mToolbar.getNavigationIcon();
        if (navigationIcon != null) {
            DrawableCompat.setTint(navigationIcon, -1);
        }
        View viewFindViewById = findViewById(R$id.fl_header_bg);
        this.l = (ImageView) findViewById(R$id.v_theme_watch_face);
        this.k = (WatchFaceView) findViewById(R$id.wfv_watch);
        this.v = (ImageView) findViewById(R$id.iv_self_switch);
        this.u = findViewById(R$id.ll_photo_select_title);
        ElasticScrollView elasticScrollView = (ElasticScrollView) findViewById(R$id.sv_content);
        this.z = elasticScrollView;
        elasticScrollView.setZoomView(this.l);
        this.z.setOnLayoutChangeListener(this);
        if (ml0.o(this)) {
            this.l.setAlpha(0.8f);
        }
        this.t = (TextView) findViewById(R$id.tv_album_type_title);
        this.m = findViewById(R$id.iv_select_bg_up);
        this.n = findViewById(R$id.iv_select_bg_down);
        this.o = (RoundedImageView) findViewById(R$id.ccv_card_up);
        this.p = (RoundedImageView) findViewById(R$id.ccv_card_down);
        this.q = (TextView) findViewById(R$id.tv_photo_num_title);
        this.r = (TextView) findViewById(R$id.tv_add_photo);
        this.w = findViewById(R$id.ll_memory_root);
        this.s = (TextView) findViewById(R$id.tv_memory_photo_title);
        this.x = findViewById(R$id.ll_memory_photo_title);
        this.y = (ImageView) findViewById(R$id.iv_memory_switch);
        this.B = getResources().getDimensionPixelOffset(R$dimen.watch_face_margin_90);
        Ia(viewFindViewById, oth.g());
        Proto.DeviceInfo deviceInfoE = rnp.j().e();
        this.k.setWatchFaceInfo(deviceInfoE);
        this.A = k1p.g(this.mContext, deviceInfoE, true);
        k1p.b(this, this.o, deviceInfoE, true);
        k1p.b(this, this.p, deviceInfoE, true);
        k1p.c(this, this.m, deviceInfoE, true);
        k1p.c(this, this.n, deviceInfoE, true);
        this.o.setOnClickListener(this);
        this.p.setOnClickListener(this);
        this.v.setOnClickListener(this);
        this.y.setOnClickListener(this);
        this.u.setOnClickListener(this);
        this.x.setOnClickListener(this);
    }

    @Override // com.heytap.health.watch0.watchface.base.BaseWatchFaceActivity
    /* renamed from: za, reason: merged with bridge method [inline-methods] */
    public w40 ra() {
        Proto.DeviceInfo deviceInfoE = rnp.j().e();
        this.D = deviceInfoE;
        return new k50(deviceInfoE);
    }
}
