package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.edit;

import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.GridLayoutManager;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.base.view.dialog.AlertDismissDialog;
import com.heytap.health.base.view.processbuttonview.ProgressView;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.base.BaseWatchFaceActivity;
import com.heytap.health.watch.watchface.business.main.util.GirdSpacesItemDecoration;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.edit.BaseEditAdapter;
import com.heytap.health.watch.watchface.view.WatchFaceView;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.ac0;
import com.oplus.aiunit.vision.dc4;
import com.oplus.aiunit.vision.ec4;
import com.oplus.aiunit.vision.fc4;
import com.oplus.aiunit.vision.geh;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.onp;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.rr6;
import com.oplus.aiunit.vision.sr6;
import com.oplus.aiunit.vision.sv0;
import com.oplus.aiunit.vision.wdd;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class BaseEditActivity extends BaseWatchFaceActivity<sr6, rr6> implements sr6, View.OnClickListener {
    public WatchFaceView l;
    public COUIButton m;
    public TextView n;
    public TextView o;
    public COUIRecyclerView p;
    public ProgressView q;
    public GridLayoutManager r;
    public BaseEditAdapter s;
    public int t;
    public String u;
    public boolean v = true;
    public boolean w = true;
    public io.reactivex.rxjava3.disposables.a x;

    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
        }
    }

    public static Bundle Ea(int i, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putInt("tag_type", i);
        bundle.putBoolean("tag_add_new", z);
        return bundle;
    }

    private void Fa() {
        Q4(0, getString(R$string.watch_face_set_it_as_cur_watch_face), 0.0f);
        this.q.setOnClickListener(this);
    }

    public final /* synthetic */ boolean Ga(int i, ec4 ec4Var) {
        if (!this.v) {
            hnp.a("BaseEditActivity", "[onItemClickListener] --> can not to click.");
            return false;
        }
        if (i == 0 && ec4Var.m == 1) {
            hnp.a("BaseEditActivity", "[onItemClickListener] --> add new record");
            Y1();
            return false;
        }
        if (((rr6) this.k).q()) {
            i--;
        }
        ab(i, ec4Var.b);
        Ya(ec4Var);
        return true;
    }

    public final /* synthetic */ void Ha(NearUIConfig.Status status) {
        int i = status == NearUIConfig.Status.FOLD ? 4 : 8;
        this.r.setSpanCount(i);
        BaseEditAdapter baseEditAdapter = this.s;
        if (baseEditAdapter != null) {
            baseEditAdapter.F(i);
            this.s.notifyDataSetChanged();
        }
    }

    public final /* synthetic */ void Ia(Bitmap bitmap) {
        this.l.setWatchFaceImage(bitmap);
    }

    public final /* synthetic */ void Ja(fc4 fc4Var) throws Throwable {
        ((rr6) this.k).x(fc4Var.a());
        Pa(true);
    }

    public final /* synthetic */ void La(DialogInterface dialogInterface, int i) {
        Oa();
        dialogInterface.dismiss();
    }

    public final /* synthetic */ void Ma(int i, String str, float f) {
        ProgressView progressView = this.q;
        if (progressView != null) {
            progressView.setState(i);
            this.q.f(str, f);
        }
    }

    public abstract void Na();

    public abstract void Oa();

    public void Pa(boolean z) {
        if (z) {
            ((rr6) this.k).w();
        }
    }

    public void Q4(final int i, final String str, final float f) {
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.h71
            @Override // java.lang.Runnable
            public final void run() {
                this.i.Ma(i, str, f);
            }
        });
    }

    /* renamed from: Qa, reason: merged with bridge method [inline-methods] */
    public void Ka(final Bitmap bitmap, dc4 dc4Var) {
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.l71
            @Override // java.lang.Runnable
            public final void run() {
                this.i.Ia(bitmap);
            }
        });
    }

    public abstract void Ra();

    public final void Sa() {
        this.x = geh.a().d(fc4.class, new a04() { // from class: com.oplus.aiunit.vision.g71
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.Ja((fc4) obj);
            }
        }, oc0.b());
    }

    public void Ta(String str) {
        TextView textView = this.n;
        if (str == null) {
            str = "";
        }
        textView.setText(str);
    }

    public void Ua(boolean z) {
        this.m.setVisibility(z ? 0 : 8);
    }

    public void Va(boolean z) {
        this.w = z;
    }

    public void Wa(String str) {
        TextView textView = this.o;
        if (str == null) {
            str = "";
        }
        textView.setText(str);
    }

    @Override // com.oplus.aiunit.vision.sr6
    public void X(List<ec4> list) {
        hnp.a("BaseEditActivity", "onGetRecords " + list);
        this.t = list.size();
        int i = 0;
        while (true) {
            if (i >= this.t) {
                break;
            }
            ec4 ec4Var = list.get(i);
            if (ec4Var.f) {
                Ya(ec4Var);
                break;
            }
            i++;
        }
        this.s.E(list);
        Za();
    }

    public void Xa(boolean z) {
        this.v = z;
    }

    public abstract void Y1();

    public void Ya(final dc4 dc4Var) {
        ((wdd) ocd.q(new odd() { // from class: com.oplus.aiunit.vision.j71
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                addVar.onNext(BitmapFactory.decodeFile(dc4Var.d));
            }
        }).D0(mqh.d()).h0(oc0.b()).P0(sv0.b(ac0.j(this, Lifecycle.Event.ON_DESTROY)))).d(new a04() { // from class: com.oplus.aiunit.vision.k71
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.Ka(dc4Var, (Bitmap) obj);
            }
        });
    }

    public final void Za() {
        ab(this.s.C(), this.s.D());
    }

    public final void ab(int i, String str) {
        boolean zV = ((rr6) this.k).v();
        hnp.a("BaseEditActivity", "isSelectStateByStyleUnique " + zV + " mPresenter.getCurrentStyleIndex() " + ((rr6) this.k).r() + " mPresenter.isCurrentWf() " + ((rr6) this.k).u() + " selectedStyleUnique " + str + " mPresenter.getCurrentStyleUnique() " + ((rr6) this.k).s());
        boolean z = ((rr6) this.k).u() && ((!zV && ((rr6) this.k).r() == i) || (zV && TextUtils.equals(((rr6) this.k).s(), str)));
        this.q.setState(0);
        this.q.f(getString(z ? R$string.watch_face_had_settinged : R$string.watch_face_set_it_as_cur_watch_face), 0.0f);
        this.q.setEnabled(!z);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public View oa() {
        return View.inflate(this, R$layout.watch_face_activity_base_edit, null);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R$id.function) {
            if (this.w) {
                Oa();
            }
        } else if (id == com.heytap.health.base.R$id.btn_progress) {
            Ra();
        } else if (id == R$id.custom) {
            Na();
        }
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Sa();
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        geh.a().f(this.x);
    }

    public void t0() {
        AlertDismissDialog.Builder builder = new AlertDismissDialog.Builder(this.mContext);
        int i = R$string.watch_face_delete_style;
        builder.setTitle(getString(i)).setMessage(getResources().getString(R$string.watch_face_delete_style_tips, Integer.valueOf(onp.l().g().f().a().a()))).setPositiveButton(getString(i), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.i71
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                this.i.La(dialogInterface, i2);
            }
        }).setNegativeButton(getString(R$string.watch_face_cancel), new a()).create().show();
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public void ta(Bundle bundle) {
        this.l = (WatchFaceView) findViewById(R$id.wf_view);
        this.l.setWatchFaceInfo(onp.l().h());
        this.m = (COUIButton) findViewById(R$id.custom);
        this.n = (TextView) findViewById(R$id.create_type);
        this.o = (TextView) findViewById(R$id.function);
        this.p = (COUIRecyclerView) findViewById(R$id.recyclerview);
        this.q = (ProgressView) findViewById(R$id.progress_view);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(com.heytap.health.base.R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle("");
        initToolbar(this.mToolbar, true);
        this.u = ((rr6) this.k).t();
        this.s = new BaseEditAdapter(this, ((rr6) this.k).q(), ((rr6) this.k).v(), this.u);
        this.p.setHasFixedSize(true);
        this.r = new GridLayoutManager(this, 4);
        this.p.addItemDecoration(new GirdSpacesItemDecoration(oth.a(this, 0.0f), oth.a(this, 5.0f)));
        this.p.setLayoutManager(this.r);
        this.p.setAdapter(this.s);
        this.s.setOnItemClickListener(new BaseEditAdapter.b() { // from class: com.oplus.aiunit.vision.e71
            @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.edit.BaseEditAdapter.b
            public final boolean a(int i, ec4 ec4Var) {
                return this.a.Ga(i, ec4Var);
            }
        });
        Fa();
        this.m.setOnClickListener(this);
        this.o.setOnClickListener(this);
        com.heytap.health.base.resposiveui.config.a.m(this).p().observe(this, new Observer() { // from class: com.oplus.aiunit.vision.f71
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.Ha((NearUIConfig.Status) obj);
            }
        });
    }
}
