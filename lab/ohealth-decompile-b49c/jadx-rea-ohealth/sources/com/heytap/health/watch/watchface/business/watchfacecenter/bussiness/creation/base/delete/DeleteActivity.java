package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.delete;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.GridLayoutManager;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$id;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.base.resposiveui.config.a;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.base.BaseWatchFaceActivity;
import com.heytap.health.watch.watchface.business.main.util.GirdSpacesItemDecoration;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.delete.DeleteAdapter;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.oplus.aiunit.vision.bc4;
import com.oplus.aiunit.vision.cc4;
import com.oplus.aiunit.vision.csd;
import com.oplus.aiunit.vision.ec4;
import com.oplus.aiunit.vision.fc4;
import com.oplus.aiunit.vision.geh;
import com.oplus.aiunit.vision.hj5;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.ij5;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nto;
import com.oplus.aiunit.vision.onp;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.q5e;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class DeleteActivity extends BaseWatchFaceActivity<ij5, hj5> implements ij5, View.OnClickListener, DeleteAdapter.b {
    public COUIButton l;
    public DeleteAdapter m;
    public boolean n;
    public int o;
    public boolean p;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ba(GridLayoutManager gridLayoutManager, NearUIConfig.Status status) {
        int i = status == NearUIConfig.Status.FOLD ? 4 : 8;
        gridLayoutManager.setSpanCount(i);
        DeleteAdapter deleteAdapter = this.m;
        if (deleteAdapter != null) {
            deleteAdapter.G(i);
            this.m.notifyDataSetChanged();
        }
    }

    public static Intent xa(Activity activity, int i, int i2, String str) {
        Intent intent = new Intent(activity, (Class<?>) DeleteActivity.class);
        intent.putExtra("tag_type", i);
        intent.putExtra("tag_style_index", i2);
        intent.putExtra("tag_name", str);
        return intent;
    }

    public static Intent ya(Activity activity, int i, int i2, String str, String str2) {
        Intent intent = new Intent(activity, (Class<?>) DeleteActivity.class);
        intent.putExtra("tag_type", i);
        intent.putExtra("tag_style_index", i2);
        intent.putExtra("tag_style_unique", str);
        intent.putExtra("tag_name", str2);
        return intent;
    }

    @Override // com.oplus.aiunit.vision.ij5
    @SuppressLint({"AutoDispose"})
    public void A() {
        hnp.a(this.i, "onDeleteSuccess with creationType: " + ((hj5) this.k).r());
        this.n = true;
        ((hj5) this.k).v(this.o);
        P p = this.k;
        ((hj5) p).u(((hj5) p).r());
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    /* renamed from: Aa, reason: merged with bridge method [inline-methods] */
    public hj5 sa() {
        Intent intent = getIntent();
        int intExtra = intent != null ? intent.getIntExtra("tag_type", 0) : 0;
        if (intExtra == 0) {
            hnp.b(this.i, "[initPresenter] --> error=type is error");
            return null;
        }
        if (intExtra == 1) {
            return new csd();
        }
        if (intExtra == 2) {
            return new q5e();
        }
        hnp.b(this.i, "[initPresenter] --> unimplemented type");
        return null;
    }

    @Override // com.oplus.aiunit.vision.ij5
    public void P(String str) {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        if (str == null) {
            str = "";
        }
        cOUIToolbar.setTitle(str);
        initToolbar(this.mToolbar, true);
    }

    @Override // com.oplus.aiunit.vision.ij5
    public void X(List<ec4> list) {
        hnp.a(this.i, "[onGetRecords] recordWraps " + list);
        if (this.n) {
            za(list);
            cc4.a();
        }
        this.m.F(list);
        this.l.setEnabled(false);
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.delete.DeleteAdapter.b
    public boolean Z7(int i, ec4 ec4Var) {
        if (this.p && TextUtils.equals(ec4Var.b, ((hj5) this.k).t())) {
            iin.e(getString(R$string.watch_face_creation_edit_not_delete));
            return false;
        }
        this.l.setEnabled(i > 0);
        return true;
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, android.app.Activity
    public void finish() {
        if (this.n) {
            geh.a().b(new fc4(this.o));
        }
        super.finish();
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public View oa() {
        return View.inflate(this, R$layout.watch_face_activity_delete, null);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == com.heytap.health.watch.watchface.R$id.delete) {
            if (!lo4.managerApi.isCurrentConnected()) {
                iin.e(getString(com.heytap.health.base.R$string.lib_base_device_disconnected_retry_later));
                hnp.g(this.i, "Device disconnected,and operate failed.");
                return;
            }
            ArrayList arrayList = new ArrayList();
            List<ec4> listC = this.m.C();
            int size = listC.size();
            this.o = ((hj5) this.k).s();
            int i = size;
            for (int i2 = 0; i2 < size; i2++) {
                if (listC.get(i2).n) {
                    arrayList.add(listC.get(i2));
                    int i3 = this.o;
                    if (i3 == i - 1) {
                        this.o = i3 - 1;
                    } else if (i3 != 0 && i2 < i3) {
                        this.o = i3 - 1;
                    }
                    i--;
                }
            }
            if (arrayList.size() == size) {
                iin.e(getString(R$string.watch_face_creation_edit_not_delete_all));
            } else {
                ((hj5) this.k).q(arrayList);
            }
        }
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public void ra(Bundle bundle) {
        super.ra(bundle);
        this.p = onp.l().g().e().isNewCreationInteractive();
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public void ta(Bundle bundle) {
        COUIRecyclerView cOUIRecyclerView = (COUIRecyclerView) findViewById(com.heytap.health.watch.watchface.R$id.recyclerview);
        COUIButton cOUIButton = (COUIButton) findViewById(com.heytap.health.watch.watchface.R$id.delete);
        this.l = cOUIButton;
        cOUIButton.setOnClickListener(this);
        DeleteAdapter deleteAdapter = new DeleteAdapter(this);
        this.m = deleteAdapter;
        deleteAdapter.setListener(this);
        cOUIRecyclerView.setHasFixedSize(true);
        cOUIRecyclerView.setItemAnimator(null);
        final GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 4);
        cOUIRecyclerView.addItemDecoration(new GirdSpacesItemDecoration(oth.a(this, 4.0f), oth.a(this, 5.0f)));
        cOUIRecyclerView.setLayoutManager(gridLayoutManager);
        cOUIRecyclerView.setAdapter(this.m);
        a.m(this).p().observe(this, new Observer() { // from class: com.oplus.aiunit.vision.fj5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.Ba(gridLayoutManager, (NearUIConfig.Status) obj);
            }
        });
    }

    public final void za(List<ec4> list) {
        hnp.a(this.i, "[extracted] recordWraps" + list);
        BaseWatchFaceBean baseWatchFaceBeanB = nto.b(bc4.d(((hj5) this.k).r()));
        baseWatchFaceBeanB.setCurrentStyleIndex(this.p ? 0 : this.o);
        ArrayList arrayList = new ArrayList();
        for (ec4 ec4Var : list) {
            if (!this.p) {
                arrayList.add(ec4Var.d);
            } else if (TextUtils.equals(ec4Var.b, ((hj5) this.k).t())) {
                arrayList.add(ec4Var.d);
            }
        }
        baseWatchFaceBeanB.setPreviewUrls(arrayList);
    }
}
