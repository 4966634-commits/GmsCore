package com.heytap.health.band.watchface.online;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.heytap.health.band.R$id;
import com.heytap.health.band.R$layout;
import com.heytap.health.band.R$string;
import com.heytap.health.band.bean.DialOnlineBean;
import com.heytap.health.band.widget.dialog.BaseDialog;
import com.heytap.health.base.view.processbuttonview.ProgressView;
import com.oplus.aiunit.vision.b86;
import com.oplus.aiunit.vision.cto;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.e86;
import com.oplus.aiunit.vision.ed7;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.inp;
import com.oplus.aiunit.vision.m3a;
import com.oplus.aiunit.vision.n11;
import com.oplus.aiunit.vision.r11;
import com.oplus.aiunit.vision.u11;
import com.oplus.aiunit.vision.v11;
import java.io.File;
import java.util.List;
import java.util.Locale;

/* loaded from: classes8.dex */
public class DialDetailDialog extends BaseDialog implements View.OnClickListener {
    public ImageView i;
    public TextView j;
    public TextView k;
    public ProgressView l;
    public DialOnlineBean m;
    public String n;
    public f o;
    public cto p;
    public ImageView q;
    public r11 r;

    public class a extends n11 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.n11, com.oplus.aiunit.vision.r11
        public void b(String str, List<cto> list) {
            if (DialDetailDialog.this.isShowing()) {
                DialDetailDialog.this.l.f(ed7.c(R$string.band_dial_sync_finish), 100.0f);
                if (DialDetailDialog.this.o != null) {
                    DialDetailDialog.this.o.y();
                }
                DialDetailDialog.this.dismiss();
            }
        }

        @Override // com.oplus.aiunit.vision.n11, com.oplus.aiunit.vision.r11
        public void f(String str, int i, int i2) {
            if (i2 == 8) {
                inp.a(u11.m, "取消成功");
            } else if (DialDetailDialog.this.isShowing()) {
                dxg.h("1001311", DialDetailDialog.this.m.dialKey);
                iin.e(v11.e(i2));
                DialDetailDialog.this.l.setState(0);
                DialDetailDialog.this.l.f(ed7.c(R$string.band_face_sync_fail), 0.0f);
            }
        }

        @Override // com.oplus.aiunit.vision.n11, com.oplus.aiunit.vision.r11
        public void h(String str, int i, float f) {
            if (DialDetailDialog.this.isShowing()) {
                DialDetailDialog.this.l.setState(1);
                DialDetailDialog.this.l.f(ed7.c(R$string.band_dial_syncing), (f * 0.75f) + 25.0f);
            }
        }
    }

    public class b implements DialogInterface.OnKeyListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
            if (i != 4 || keyEvent.getAction() != 1) {
                return false;
            }
            DialDetailDialog.this.m();
            return false;
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DialDetailDialog.this.m();
        }
    }

    public class d implements b86 {
        public d() {
        }

        @Override // com.oplus.aiunit.vision.b86
        public void a(File file) {
            DialDetailDialog dialDetailDialog = DialDetailDialog.this;
            dialDetailDialog.p = cto.f(dialDetailDialog.m, file);
            DialDetailDialog.this.l.f(ed7.c(R$string.band_dial_syncing), 25.0f);
            u11.v(DialDetailDialog.this.n).g(DialDetailDialog.this.p, DialDetailDialog.this.r);
        }

        @Override // com.oplus.aiunit.vision.b86
        public void onError(Throwable th) {
            iin.e(ed7.c(R$string.band_device_network_disconnect));
            DialDetailDialog.this.l.setState(0);
            DialDetailDialog.this.l.f(ed7.c(R$string.band_face_sync_fail), 0.0f);
        }

        @Override // com.oplus.aiunit.vision.b86
        public void onProgress(float f) {
            DialDetailDialog.this.l.setState(1);
            DialDetailDialog.this.l.f(ed7.c(R$string.band_dial_downloading), f * 0.25f * 100.0f);
        }

        @Override // com.oplus.aiunit.vision.b86
        public void onStart() {
            DialDetailDialog.this.l.setState(0);
            DialDetailDialog.this.l.f(ed7.c(R$string.band_face_sync_fail), 0.0f);
        }
    }

    public class e implements v11.f {
        public e() {
        }

        @Override // com.oplus.aiunit.vision.v11.f
        public void a(String str) {
            v11.t(DialDetailDialog.this.getContext(), str, DialDetailDialog.this.q);
        }
    }

    public interface f {
        void y();
    }

    public interface g {
    }

    public DialDetailDialog(Context context) {
        super(context);
        this.r = new a();
        setCanceledOnTouchOutside(false);
    }

    @Override // com.heytap.health.band.widget.dialog.BaseDialog
    public int a() {
        return R$layout.band_dialog_dial_online;
    }

    @Override // com.heytap.health.band.widget.dialog.BaseDialog
    public void b() {
        this.q = (ImageView) findViewById(R$id.iv_band);
        this.i = (ImageView) findViewById(R$id.iv_dial);
        this.j = (TextView) findViewById(R$id.tv_name);
        this.k = (TextView) findViewById(R$id.tv_size);
        this.l = (ProgressView) findViewById(R$id.progress);
        setOnKeyListener(new b());
        findViewById(R$id.iv_close).setOnClickListener(new c());
    }

    public final void m() {
        inp.a("DialDetailDialog", "cancelSendFace() called");
        e86.a().c();
        u11.v(this.n).l();
        dismiss();
    }

    public void n(String str) {
        if (str == null) {
            inp.a(u11.m, "download url=" + ((Object) null));
            return;
        }
        this.l.setState(1);
        this.l.f(ed7.c(R$string.band_dial_downloading), 0.0f);
        inp.a(u11.m, "download url=" + str);
        e86.a().b(str, new d());
    }

    public final /* synthetic */ void o(DialOnlineBean dialOnlineBean, View view) {
        dxg.h("1001310", dialOnlineBean.dialKey);
        n(dialOnlineBean.resPackageUrl);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R$id.progress) {
            dismiss();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        p();
    }

    public final void p() {
        u11.v(this.n).H(this.r);
        m();
    }

    public void q(f fVar) {
        this.o = fVar;
    }

    public void r(final DialOnlineBean dialOnlineBean, String str, Drawable drawable) {
        this.n = str;
        if (dialOnlineBean == null) {
            return;
        }
        this.m = dialOnlineBean;
        this.j.setText(dialOnlineBean.getName());
        this.k.setText(String.format(Locale.getDefault(), "%dKB", Integer.valueOf(dialOnlineBean.resPackageSize >> 10)));
        if (drawable != null) {
            this.i.setImageDrawable(drawable);
        } else {
            m3a.e(getContext(), dialOnlineBean.getPreviewImg(), this.i);
        }
        v11.f((LifecycleOwner) getOwnerActivity(), this.n, new e());
        this.l.setState(0);
        this.l.f(ed7.c(R$string.band_face_sync), 0.0f);
        this.l.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.a86
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.o(dialOnlineBean, view);
            }
        });
        show();
    }

    public void setListener(g gVar) {
    }
}
