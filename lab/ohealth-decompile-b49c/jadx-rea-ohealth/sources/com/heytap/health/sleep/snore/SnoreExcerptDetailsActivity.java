package com.heytap.health.sleep.snore;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.databaseengine.model.snore.OsaResultBean;
import com.heytap.databaseengine.model.snore.TypicalFragmentBean;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.livedata.OLiveData;
import com.heytap.health.base.view.dialog.AlertDismissDialog;
import com.heytap.health.sleep.R$id;
import com.heytap.health.sleep.R$layout;
import com.heytap.health.sleep.R$string;
import com.heytap.health.sleep.snore.adapter.SnoreFrgAdapter;
import com.heytap.health.sleep.snore.day.viewmodel.SnoreDayViewModel;
import com.heytap.health.sleep.snore.viewmodel.SnoreExcerptViewModel;
import com.oplus.aiunit.vision.bmj;
import com.oplus.aiunit.vision.bpe;
import com.oplus.aiunit.vision.bwa;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.ir0;
import com.oplus.aiunit.vision.uw9;
import com.oplus.aiunit.vision.ykj;
import com.oplus.aiunit.vision.znj;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public class SnoreExcerptDetailsActivity extends BaseActivity {
    public LinearLayout j;
    public long l;
    public long m;
    public long n;
    public SnoreExcerptViewModel o;
    public SnoreDayViewModel p;
    public SnoreFrgAdapter q;
    public znj r;
    public final String i = "SnoreExcerptDetailsAct";
    public List<TypicalFragmentBean> k = new ArrayList();
    public final Observer<List<ykj>> s = new d();
    public final Observer<bmj> t = new Observer() { // from class: com.oplus.aiunit.vision.zkj
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            this.i.Ea((bmj) obj);
        }
    };
    public final Observer<Boolean> u = new Observer() { // from class: com.oplus.aiunit.vision.alj
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            this.i.Fa((Boolean) obj);
        }
    };

    public class a implements uw9 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.uw9
        public void a(ir0 ir0Var) throws IllegalStateException {
            SnoreExcerptDetailsActivity.this.r.m();
            SnoreExcerptDetailsActivity.this.Ha(ir0Var, false);
        }

        @Override // com.oplus.aiunit.vision.uw9
        public void b(ir0 ir0Var) throws Resources.NotFoundException {
            SnoreExcerptDetailsActivity.this.Ia(ir0Var);
        }

        @Override // com.oplus.aiunit.vision.uw9
        public void c(int i, ir0 ir0Var) {
            if (SnoreExcerptDetailsActivity.this.r.r(ir0Var)) {
                SnoreExcerptDetailsActivity.this.Ha(ir0Var, true);
            } else {
                iin.d(SnoreExcerptDetailsActivity.this.j.getContext().getString(R$string.health_sleep_start_player_error_tip));
            }
        }

        @Override // com.oplus.aiunit.vision.uw9
        public void d(ykj ykjVar) {
        }
    }

    public class b extends LinearLayoutManager {
        public b(Context context, int i, boolean z) {
            super(context, i, z);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public boolean canScrollVertically() {
            return true;
        }
    }

    public class c implements bpe {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.bpe
        public void a(ir0 ir0Var) {
            SnoreExcerptDetailsActivity.this.Ha(ir0Var, false);
        }

        @Override // com.oplus.aiunit.vision.bpe
        public void b(ir0 ir0Var) {
            SnoreExcerptDetailsActivity.this.Ha(ir0Var, false);
        }

        @Override // com.oplus.aiunit.vision.bpe
        public void c(final ir0 ir0Var, final int i) {
            SnoreExcerptDetailsActivity.this.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.dlj
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.e(ir0Var, i);
                }
            });
        }

        public final /* synthetic */ void e(ir0 ir0Var, int i) {
            List<ykj> listU = SnoreExcerptDetailsActivity.this.q.u();
            for (int i2 = 0; i2 < listU.size(); i2++) {
                ykj ykjVar = listU.get(i2);
                if (ykjVar.a() != null && TextUtils.equals(ir0Var.j(), ykjVar.a().j())) {
                    ykjVar.a().s(i);
                    SnoreExcerptDetailsActivity.this.q.notifyItemChanged(i2, "progress");
                }
            }
        }
    }

    public class d implements Observer<List<ykj>> {
        public d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<ykj> list) {
            OLiveData<bmj> oLiveDataB = SnoreExcerptDetailsActivity.this.p.B(list);
            SnoreExcerptDetailsActivity snoreExcerptDetailsActivity = SnoreExcerptDetailsActivity.this;
            oLiveDataB.observe(snoreExcerptDetailsActivity, snoreExcerptDetailsActivity.t);
        }
    }

    public static void Ba(Context context, OsaResultBean osaResultBean, long j, long j2) {
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(osaResultBean.getTypicalFragmentBeanList());
        Intent intent = new Intent(context, (Class<?>) SnoreExcerptDetailsActivity.class);
        intent.putParcelableArrayListExtra("data", arrayList);
        intent.putExtra("startTime", j);
        intent.putExtra("endTime", j2);
        intent.putExtra("firstSpo2Time", osaResultBean.getFirstSpo2Time());
        context.startActivity(intent);
    }

    private void Ca() {
        Intent intent = getIntent();
        this.l = intent.getLongExtra("startTime", 0L);
        this.m = intent.getLongExtra("endTime", 0L);
        this.n = intent.getLongExtra("firstSpo2Time", 0L);
        if (this.l == 0 || this.m == 0) {
            f2b.g("SnoreExcerptDetailsAct", "parameter error!");
            finish();
            return;
        }
        try {
            this.k = intent.getParcelableArrayListExtra("data");
        } catch (Exception e) {
            f2b.h("SnoreExcerptDetailsAct", "exception: ", e);
        }
        if (this.k == null) {
            this.k = new ArrayList();
        }
        for (TypicalFragmentBean typicalFragmentBean : this.k) {
            f2b.o("SnoreExcerptDetailsAct", "date：" + typicalFragmentBean.getDate() + "/snoreBeginUnix:" + ((Object) DateFormat.format("yyyy/MM/dd HH:mm:ss", typicalFragmentBean.getSnoreBeginUnix())) + "/snoreEndUnix:" + ((Object) DateFormat.format("yyyy/MM/dd HH:mm:ss", typicalFragmentBean.getSnoreEndUnix())) + "/spo2BeginTime:" + typicalFragmentBean.getSpo2BeginTime() + "/spo2EndTime:" + typicalFragmentBean.getSpo2EndTime() + "/mode:" + typicalFragmentBean.getMode() + "/snoreMinDb:" + typicalFragmentBean.getSnoreMinDb() + "/snoreMaxDb:" + typicalFragmentBean.getSnoreMaxDb() + "/snoreNum:" + typicalFragmentBean.getSnoreNum());
        }
        if (!bwa.a(this.k)) {
            Aa();
        }
        znj znjVar = new znj();
        this.r = znjVar;
        znjVar.p(new c());
    }

    private void Da() {
        this.o = (SnoreExcerptViewModel) new ViewModelProvider(this).get(SnoreExcerptViewModel.class);
        this.p = (SnoreDayViewModel) new ViewModelProvider(this).get(SnoreDayViewModel.class);
    }

    private void initView() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.health_snore_part_toolbar);
        cOUIToolbar.setTitle(R$string.health_sleep_snore_breath_part_title);
        initToolbar(this, cOUIToolbar, true);
        this.j = (LinearLayout) findViewById(R$id.rank_loading_layout);
        RecyclerView recyclerView = (RecyclerView) findViewById(R$id.recyclerView);
        this.q = new SnoreFrgAdapter(new ArrayList(), new a());
        recyclerView.setLayoutManager(new b(this, 1, false));
        recyclerView.setAdapter(this.q);
    }

    public final void Aa() {
        if (this.j.getVisibility() == 8) {
            this.j.setVisibility(0);
        }
        this.o.r(this.l, this.m - 1, this.n, this.k).observe(this, this.s);
    }

    public final /* synthetic */ void Ea(bmj bmjVar) {
        this.j.setVisibility(8);
        int iA = bmjVar.a();
        List<ykj> listB = bmjVar.b();
        f2b.c("SnoreExcerptDetailsAct", "queryResult code:" + iA);
        if (iA == -8) {
            iin.e(getString(com.heytap.health.base.R$string.lib_base_network_error_and_tips));
        }
        Iterator<ykj> it = listB.iterator();
        while (it.hasNext()) {
            f2b.c("SnoreExcerptDetailsAct", "item:" + it.next().toString());
        }
        this.q.x(listB);
    }

    public final /* synthetic */ void Fa(Boolean bool) {
        f2b.o("SnoreExcerptDetailsAct", "deleteResult:" + bool);
        if (bool.booleanValue()) {
            Aa();
        } else {
            this.j.setVisibility(8);
        }
    }

    public final /* synthetic */ void Ga(ir0 ir0Var, DialogInterface dialogInterface, int i) throws IllegalStateException {
        dialogInterface.dismiss();
        za(ir0Var);
    }

    public final void Ha(ir0 ir0Var, boolean z) {
        List<ykj> listU = this.q.u();
        for (int i = 0; i < listU.size(); i++) {
            ykj ykjVar = listU.get(i);
            if (ykjVar.a() != null) {
                ykjVar.a().r(false);
                if (TextUtils.equals(ir0Var.j(), ykjVar.a().j())) {
                    ykjVar.a().r(z);
                }
            }
        }
        this.q.notifyDataSetChanged();
    }

    public final void Ia(final ir0 ir0Var) throws Resources.NotFoundException {
        new AlertDismissDialog.Builder(this).setTitle(getResources().getString(R$string.health_sleep_snore_dialog_audio_delete_title)).setPositiveButton(getResources().getString(R$string.health_sleep_snore_dialog_audio_delete_btn), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.blj
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) throws IllegalStateException {
                this.i.Ga(ir0Var, dialogInterface, i);
            }
        }).setNegativeButton(getResources().getString(R$string.health_sleep_snore_dialog_audio_cancel_btn), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.clj
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).show();
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.health_sleep_activity_snore_part_details);
        initView();
        Da();
        Ca();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() throws IllegalStateException {
        super.onDestroy();
        znj znjVar = this.r;
        if (znjVar != null) {
            znjVar.o();
            this.r = null;
        }
    }

    public final void za(ir0 ir0Var) throws IllegalStateException {
        this.r.m();
        this.j.setVisibility(0);
        this.o.p(ir0Var.d()).observe(this, this.u);
    }
}
