package com.heytap.health.band.watchface.album;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.band.R$drawable;
import com.heytap.health.band.R$id;
import com.heytap.health.band.R$layout;
import com.heytap.health.band.R$string;
import com.heytap.health.band.utils.photo.Photoer;
import com.heytap.health.band.watchface.album.DialAlbumActivity;
import com.heytap.health.band.watchface.edit.EditWatchFacesActivity;
import com.heytap.health.band.watchface.online.BandBottomDialog;
import com.heytap.health.base.R$color;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.view.dialog.AlertDismissDialog;
import com.heytap.health.base.view.processbuttonview.ProgressView;
import com.oplus.aiunit.vision.cto;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.ed7;
import com.oplus.aiunit.vision.hp7;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.inp;
import com.oplus.aiunit.vision.n11;
import com.oplus.aiunit.vision.r11;
import com.oplus.aiunit.vision.rj8;
import com.oplus.aiunit.vision.tie;
import com.oplus.aiunit.vision.u11;
import com.oplus.aiunit.vision.v11;
import com.oplus.aiunit.vision.zde;
import java.io.File;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes8.dex */
public class DialAlbumActivity extends BaseActivity implements View.OnClickListener {
    public ImageView i;
    public ImageView j;
    public BandAlbumDialView k;
    public BandAlbumDialView l;
    public BandAlbumDialView m;
    public View n;
    public TextView o;
    public ProgressView p;
    public Photoer q;
    public int r;
    public int s;
    public String t;
    public cto u;
    public ImageView v;
    public r11 w = new b();
    public BandBottomDialog x;

    public class a implements Photoer.d {
        public a() {
        }

        @Override // com.heytap.health.band.utils.photo.Photoer.d
        public void a(int i, int i2, Object obj) {
            if (i == 1 && i2 == 3) {
                Photoer.Bmp bmp = (Photoer.Bmp) obj;
                try {
                    DialAlbumActivity.this.i.setImageBitmap(bmp.bitmap);
                    DialAlbumActivity.this.i.setTag(bmp);
                    DialAlbumActivity.this.l.setAlbumBg(bmp.bitmap);
                    DialAlbumActivity.this.m.setAlbumBg(bmp.bitmap);
                    DialAlbumActivity.this.k.setAlbumBg(bmp.bitmap);
                    DialAlbumActivity.this.p.setState(0);
                    DialAlbumActivity dialAlbumActivity = DialAlbumActivity.this;
                    dialAlbumActivity.Ua(dialAlbumActivity.p.getState());
                    DialAlbumActivity.this.p.f(ed7.c(R$string.band_face_sync), 0.0f);
                } catch (Exception unused) {
                }
            }
        }
    }

    public class b extends n11 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.n11, com.oplus.aiunit.vision.r11
        public void b(String str, List<cto> list) {
            DialAlbumActivity dialAlbumActivity = DialAlbumActivity.this;
            dialAlbumActivity.Ua(dialAlbumActivity.p.getState());
            DialAlbumActivity.this.p.f(ed7.c(R$string.band_dial_sync_finish), 100.0f);
            DialAlbumActivity.this.finish();
        }

        @Override // com.oplus.aiunit.vision.n11, com.oplus.aiunit.vision.r11
        public void f(String str, int i, int i2) {
            iin.e(v11.e(i2));
            DialAlbumActivity.this.p.setState(0);
            DialAlbumActivity.this.p.f(ed7.c(R$string.band_face_sync_fail), 0.0f);
            DialAlbumActivity dialAlbumActivity = DialAlbumActivity.this;
            dialAlbumActivity.Ua(dialAlbumActivity.p.getState());
        }

        @Override // com.oplus.aiunit.vision.n11, com.oplus.aiunit.vision.r11
        public void h(String str, int i, float f) {
            DialAlbumActivity.this.p.setState(1);
            DialAlbumActivity.this.p.f(ed7.c(R$string.band_dial_syncing), f);
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            dxg.f("1001318");
            if (DialAlbumActivity.this.p.getState() != 0) {
                return;
            }
            int iIntValue = ((Integer) DialAlbumActivity.this.j.getTag()).intValue();
            Photoer.Bmp bmp = (Photoer.Bmp) DialAlbumActivity.this.i.getTag();
            String strN = v11.n();
            DialAlbumActivity.this.u = cto.a(iIntValue, new File(bmp.bmpFileUri.getPath()), new File(bmp.showUri.getPath()), strN);
            DialAlbumActivity.this.p.setState(1);
            DialAlbumActivity dialAlbumActivity = DialAlbumActivity.this;
            dialAlbumActivity.Ua(dialAlbumActivity.p.getState());
            u11.v(DialAlbumActivity.this.t).g(DialAlbumActivity.this.u, DialAlbumActivity.this.w);
        }
    }

    public class d implements Runnable {

        public class a implements v11.f {
            public a() {
            }

            @Override // com.oplus.aiunit.vision.v11.f
            public void a(String str) {
                DialAlbumActivity dialAlbumActivity = DialAlbumActivity.this;
                v11.t(dialAlbumActivity, str, dialAlbumActivity.v);
            }
        }

        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DialAlbumActivity dialAlbumActivity = DialAlbumActivity.this;
            v11.f(dialAlbumActivity, dialAlbumActivity.t, new a());
        }
    }

    public class e implements DialogInterface.OnClickListener {
        public e() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
        }
    }

    public class f implements DialogInterface.OnClickListener {
        public f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
            DialAlbumActivity dialAlbumActivity = DialAlbumActivity.this;
            dialAlbumActivity.startActivity(EditWatchFacesActivity.ya(((BaseActivity) dialAlbumActivity).mContext, DialAlbumActivity.this.t));
        }
    }

    public class g implements zde.f {
        public g() {
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            final DialAlbumActivity dialAlbumActivity = DialAlbumActivity.this;
            dialAlbumActivity.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.z76
                @Override // java.lang.Runnable
                public final void run() {
                    dialAlbumActivity.Ta();
                }
            });
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
        }
    }

    public class h implements zde.f {
        public h() {
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            inp.a("DialAlbumActivity", "hasPermissions reqCode");
            DialAlbumActivity.this.ab();
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
            Toast.makeText(DialAlbumActivity.this, R$string.band_request_camera_failed, 1).show();
        }
    }

    public static Intent La(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) DialAlbumActivity.class);
        intent.putExtra(IDeviceEvent.FLAG_MAC, str);
        return intent;
    }

    private void Ma() {
        String stringExtra = getIntent().getStringExtra(IDeviceEvent.FLAG_MAC);
        this.t = stringExtra;
        Rect rectT = u11.v(stringExtra).t();
        this.r = rectT.height();
        this.s = rectT.width();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ua(int i) {
        if (i != 0) {
            if (i == 1) {
                this.k.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.v76
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        DialAlbumActivity.ra(view);
                    }
                });
                this.l.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.w76
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        DialAlbumActivity.oa(view);
                    }
                });
                this.m.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.x76
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        DialAlbumActivity.pa(view);
                    }
                });
                this.n.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.y76
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        DialAlbumActivity.qa(view);
                    }
                });
                return;
            }
            if (i != 3) {
                return;
            }
        }
        this.k.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.r76
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.Na(view);
            }
        });
        this.l.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.s76
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.Oa(view);
            }
        });
        this.m.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.t76
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.Pa(view);
            }
        });
        this.n.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.u76
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.Qa(view);
            }
        });
    }

    private void initView() {
        View viewFindViewById = findViewById(R$id.ll_select);
        this.n = viewFindViewById;
        viewFindViewById.setOnClickListener(this);
        ((TextView) this.n.findViewById(R$id.tv_title)).setText(R$string.band_face_change_bg);
        this.v = (ImageView) findViewById(R$id.iv_band);
        this.i = (ImageView) findViewById(R$id.iv_album_background);
        this.j = (ImageView) findViewById(R$id.iv_album_style);
        BandAlbumDialView bandAlbumDialView = (BandAlbumDialView) findViewById(R$id.dial_style0);
        this.k = bandAlbumDialView;
        bandAlbumDialView.setAlbumBg(R$drawable.band_album0);
        this.k.setStyleImage(R$drawable.band_album_style0);
        BandAlbumDialView bandAlbumDialView2 = (BandAlbumDialView) findViewById(R$id.dial_style1);
        this.l = bandAlbumDialView2;
        bandAlbumDialView2.setAlbumBg(R$drawable.band_album1);
        this.l.setStyleImage(R$drawable.band_album_style1);
        BandAlbumDialView bandAlbumDialView3 = (BandAlbumDialView) findViewById(R$id.dial_style2);
        this.m = bandAlbumDialView3;
        bandAlbumDialView3.setAlbumBg(R$drawable.band_album2);
        this.m.setStyleImage(R$drawable.band_album_style2);
        Wa(0);
        this.o = (TextView) findViewById(R$id.tv_sync_status);
        ProgressView progressView = (ProgressView) findViewById(R$id.progress);
        this.p = progressView;
        progressView.setState(3);
        Ua(this.p.getState());
        this.p.f(ed7.c(R$string.band_face_btn_change_bg), 0.0f);
        this.p.setOnClickListener(new c());
        this.p.post(new d());
    }

    public static /* synthetic */ void oa(View view) {
    }

    public static /* synthetic */ void pa(View view) {
    }

    public static /* synthetic */ void qa(View view) {
    }

    public static /* synthetic */ void ra(View view) {
    }

    public final void Ka() {
        if (1 != this.p.getState()) {
            finish();
        } else {
            u11.v(this.t).l();
            finish();
        }
    }

    public final /* synthetic */ void Na(View view) {
        Wa(0);
    }

    public final /* synthetic */ void Oa(View view) {
        Wa(1);
    }

    public final /* synthetic */ void Pa(View view) {
        Wa(2);
    }

    public final /* synthetic */ void Qa(View view) {
        dxg.f("1001315");
        Xa();
    }

    public final /* synthetic */ void Ra(int i) {
        if (i == 0) {
            dxg.f("1001316");
            new zde.d(this, 6).o(rj8.a).n(new g()).t();
        } else {
            if (i != 1) {
                return;
            }
            dxg.f("1001317");
            new zde.d(this, 6).o(new String[]{"android.permission.CAMERA"}).n(new h()).t();
        }
    }

    public Photoer Sa() {
        if (this.q == null) {
            this.q = new Photoer().k(3).h(hp7.f).i(new a());
        }
        return this.q;
    }

    public void Ta() {
        tie tieVar = new tie(this.s, this.r);
        tieVar.d(true);
        Sa().l(0);
        Sa().j(tieVar);
        this.q.g(this);
    }

    public final void Va(int i) {
        dxg.h("1001314", String.valueOf(i));
    }

    public final void Wa(int i) {
        this.k.setSelected(false);
        this.l.setSelected(false);
        this.m.setSelected(false);
        this.j.setTag(Integer.valueOf(i));
        Va(i);
        if (i == 0) {
            this.k.setSelected(true);
            if (this.i.getTag() == null) {
                this.i.setImageResource(R$drawable.band_album0);
            }
            this.j.setImageResource(R$drawable.band_album_style0);
            return;
        }
        if (i == 1) {
            this.l.setSelected(true);
            if (this.i.getTag() == null) {
                this.i.setImageResource(R$drawable.band_album1);
            }
            this.j.setImageResource(R$drawable.band_album_style1);
            return;
        }
        if (i != 2) {
            return;
        }
        this.m.setSelected(true);
        if (this.i.getTag() == null) {
            this.i.setImageResource(R$drawable.band_album2);
        }
        this.j.setImageResource(R$drawable.band_album_style2);
    }

    public final void Xa() {
        if (!u11.v(this.t).E()) {
            Ya();
        } else {
            dxg.f("1001312");
            Za();
        }
    }

    public final void Ya() {
        if (this.x == null) {
            this.x = BandBottomDialog.h0(3);
        }
        this.x.setOnConfirmListener(new BandBottomDialog.b() { // from class: com.oplus.aiunit.vision.q76
            @Override // com.heytap.health.band.watchface.online.BandBottomDialog.b
            public final void a(int i) {
                this.a.Ra(i);
            }
        });
        if (this.x.isVisible() || this.x.isAdded()) {
            return;
        }
        getSupportFragmentManager().beginTransaction().add(this.x, "mDialog").commitAllowingStateLoss();
    }

    public final void Za() {
        new AlertDismissDialog.Builder(this).setTitle(getString(R$string.band_face_maxcount_title)).setMessage(getString(R$string.band_face_max_message)).setPositiveButton(getString(R$string.band_face_sure_edit), new f()).setNegativeButton(getString(R$string.band_oobe_phone_wear_cancle), new e()).create().show();
    }

    public void ab() {
        tie tieVar = new tie(this.s, this.r);
        tieVar.d(true);
        Sa().l(1);
        Sa().j(tieVar);
        this.q.g(this);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Photoer photoer = this.q;
        if (photoer != null) {
            photoer.e(this, i, i2, intent);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Ka();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R$id.ll_select) {
            dxg.f("1001315");
            Xa();
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        getWindow().getDecorView().setBackgroundColor(getColor(R$color.lib_base_white));
        setContentView(R$layout.band_face_album);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getResources().getString(R$string.band_face_album));
        Ma();
        initToolbar(this.mToolbar, true);
        initView();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        u11.v(this.t).H(this.w);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        Ka();
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        inp.a("DialAlbumActivity", "onRequestPermissionsResult() called with: permissions = [" + Arrays.toString(strArr) + "], grantResults = [" + Arrays.toString(iArr) + "]");
        super.onRequestPermissionsResult(i, strArr, iArr);
    }
}
