package com.heytap.health.watch.watchface.business.flexible;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$id;
import com.heytap.health.base.R$string;
import com.heytap.health.watch.watchface.R$dimen;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$menu;
import com.heytap.health.watch.watchface.R$plurals;
import com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity;
import com.heytap.health.watch.watchface.business.flexible.FlexibleManagerActivity;
import com.heytap.health.watch.watchface.business.flexible.FlexibleManagerAdapter;
import com.heytap.health.watch.watchface.business.flexible.util.FlexibleLaunchGuider;
import com.heytap.health.watch.watchface.business.main.util.GirdItemDecoration;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.oplus.aiunit.vision.ec4;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.hy7;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.onp;
import com.oplus.aiunit.vision.ph6;
import com.oplus.aiunit.vision.u51;
import com.oplus.aiunit.vision.vd8;
import com.oplus.aiunit.vision.xx7;
import com.oplus.aiunit.vision.yx7;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;

/* loaded from: classes2.dex */
public class FlexibleManagerActivity extends BaseWatchFaceSyncActivity<yx7, xx7> implements yx7, View.OnClickListener, FlexibleManagerAdapter.b {
    public COUIButton o;
    public FlexibleManagerAdapter p;
    public View q;
    public TextView r;
    public TextView s;
    public TextView t;
    public TextView u;
    public View v;
    public RecyclerView w;
    public boolean x = false;
    public boolean y = false;

    public static /* synthetic */ void Ca(DialogInterface dialogInterface, int i) {
    }

    public static /* synthetic */ void Ea(ec4 ec4Var) {
        if (ec4Var.n) {
            ec4Var.n = false;
        }
    }

    public static /* synthetic */ void Ga(List list, List list2, ec4 ec4Var) {
        if (!ec4Var.n) {
            list = list2;
        }
        list.add(ec4Var);
    }

    public static /* synthetic */ void Ha(int i, Rect rect, int i2, int i3) {
        if (i2 / i3 == 0) {
            rect.top = i;
        }
    }

    public static Intent Ja(Context context, int i, String str, int i2) {
        Intent intent = new Intent(context, (Class<?>) FlexibleManagerActivity.class);
        intent.putExtra("tag_type", i);
        intent.putExtra("tag_name", str);
        intent.putExtra("tag_max_count", i2);
        intent.addFlags(67108864);
        intent.addFlags(268435456);
        return intent;
    }

    @Override // com.oplus.aiunit.vision.yx7
    @SuppressLint({"AutoDispose"})
    public void A() {
        hnp.a(this.m, "onDeleteSuccess with creationType: " + ((xx7) this.k).Q());
        P p = this.k;
        ((xx7) p).S(((xx7) p).Q());
    }

    @Override // com.oplus.aiunit.vision.yx7
    public void E9(int i, String str) {
        this.u.setText(getResources().getQuantityString(R$plurals.watch_face_flex_max_limit_album, i, Integer.valueOf(i)));
    }

    public final void Ia(boolean z) {
        this.x = z;
        this.mToolbar.setVisibility(z ? 4 : 0);
        this.q.setVisibility(z ? 0 : 8);
        this.o.setVisibility(z ? 8 : 0);
        this.u.setVisibility(z ? 8 : 0);
        this.p.B(z);
        Sa();
    }

    public final void Ka() {
        if (lo4.managerApi.isCurrentConnected()) {
            ((xx7) this.k).P((List) La().first);
        } else {
            iin.e(getString(R$string.lib_base_device_disconnected_retry_later));
            hnp.g(this.m, "Device disconnected,and operate failed.");
        }
    }

    @NonNull
    public final Pair<List<ec4>, List<ec4>> La() {
        final ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        this.p.y().forEach(new Consumer() { // from class: com.oplus.aiunit.vision.ox7
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                FlexibleManagerActivity.Ga(arrayList, arrayList2, (ec4) obj);
            }
        });
        return new Pair<>(arrayList, arrayList2);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    /* renamed from: Ma, reason: merged with bridge method [inline-methods] */
    public xx7 sa() {
        return new hy7();
    }

    public final /* synthetic */ void Na(View view) {
        Ia(false);
        FlexibleManagerAdapter flexibleManagerAdapter = this.p;
        if (flexibleManagerAdapter != null) {
            flexibleManagerAdapter.y().forEach(new Consumer() { // from class: com.oplus.aiunit.vision.sx7
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    FlexibleManagerActivity.Ea((ec4) obj);
                }
            });
            this.p.x();
            this.s.setText(String.format(getString(com.heytap.health.watch.watchface.R$string.watch_face_flex_select_title), 0));
        }
    }

    public final /* synthetic */ void Oa(View view) {
        if (((int) this.p.y().stream().filter(new Predicate() { // from class: com.oplus.aiunit.vision.tx7
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((ec4) obj).n;
            }
        }).count()) == 0) {
            hnp.a(this.m, "Not select items");
        } else {
            Ra();
        }
    }

    @Override // com.oplus.aiunit.vision.yx7
    public void P(String str) {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        if (str == null) {
            str = "";
        }
        cOUIToolbar.setTitle(str);
        initToolbar(this.mToolbar, true);
    }

    public final /* synthetic */ void Pa(DialogInterface dialogInterface, int i) {
        Ka();
        Ia(false);
    }

    public final void Qa(boolean z) {
        this.w.setVisibility(z ? 0 : 8);
        this.v.setVisibility(z ? 8 : 0);
    }

    public void Ra() {
        new COUIAlertDialogBuilder(this).setTitle(com.heytap.health.watch.watchface.R$string.watch_face_flex_del_face).setPositiveButton(com.heytap.health.watch.watchface.R$string.watch_face_flex_del_done, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.ux7
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.i.Pa(dialogInterface, i);
            }
        }).setNegativeButton(com.heytap.health.watch.watchface.R$string.watch_face_album_delete_cancle, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.vx7
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                FlexibleManagerActivity.Ca(dialogInterface, i);
            }
        }).create().show();
    }

    public final void Sa() {
        if (this.x) {
            Pair<List<ec4>, List<ec4>> pairLa = La();
            if (((List) pairLa.first).size() == 0) {
                this.t.setEnabled(false);
                return;
            }
            if (((List) pairLa.second).size() != 1) {
                this.t.setEnabled(true);
                return;
            }
            u51 u51VarK = onp.l().k(((xx7) this.k).s().getDeviceMac());
            if (u51VarK != null) {
                List<BaseWatchFaceBean> listK = u51VarK.k();
                if (listK.size() == 1 && TextUtils.equals(listK.get(0).getWfUnique(), ((ec4) ((List) pairLa.second).get(0)).c().b)) {
                    this.t.setEnabled(false);
                } else {
                    this.t.setEnabled(true);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.yx7
    public void a6(List<ec4> list, boolean z) {
        hnp.a(this.m, "[onGetRecords] recordWraps " + list);
        Qa(list.isEmpty() ^ true);
        this.p.C(list);
        this.o.setEnabled(z);
        this.y = false;
    }

    @Override // com.heytap.health.watch.watchface.business.flexible.FlexibleManagerAdapter.b
    public boolean a8(int i) {
        this.s.setText(String.format(getString(com.heytap.health.watch.watchface.R$string.watch_face_flex_select_title), Integer.valueOf(i)));
        Sa();
        return false;
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity, com.heytap.health.watch.watchface.base.BaseDeviceInfoActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.yx7
    public boolean j1() {
        return this.y;
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public View oa() {
        return View.inflate(this, R$layout.watch_face_activity_base_device_sync_no_toolbar, null);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == com.heytap.health.watch.watchface.R$id.btn_create) {
            this.y = true;
            FlexibleLaunchGuider.a.v("/watch_face/main/FlexibleHomeActivity", ((xx7) this.k).s()).navigation();
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R$menu.watch_face_editv2_menu_delete, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            onBackPressed();
            return true;
        }
        if (menuItem.getItemId() == com.heytap.health.watch.watchface.R$id.menu_del) {
            if (ph6.c()) {
                return true;
            }
            Ia(true);
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ((xx7) this.k).R();
    }

    @Override // com.heytap.health.watch.watchface.business.flexible.FlexibleManagerAdapter.b
    public boolean q1(int i, ec4 ec4Var) {
        return true;
    }

    @Override // com.heytap.health.watch.watchface.business.flexible.FlexibleManagerAdapter.b
    public boolean s5(int i, ec4 ec4Var) {
        FlexibleLaunchGuider.a.w(((xx7) this.k).s(), ec4Var.c());
        return false;
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity
    public View wa() {
        return View.inflate(this, R$layout.watch_face_activity_flexible_manager, null);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity
    public boolean ya() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.gp9
    @SuppressLint({"NotifyDataSetChanged"})
    public void z6(Bundle bundle) throws Resources.NotFoundException {
        this.w = (RecyclerView) findViewById(com.heytap.health.watch.watchface.R$id.recyclerview);
        COUIButton cOUIButton = (COUIButton) findViewById(com.heytap.health.watch.watchface.R$id.btn_create);
        this.o = cOUIButton;
        cOUIButton.setOnClickListener(this);
        this.o.setText(com.heytap.health.watch.watchface.R$string.watch_face_flex_new_face);
        this.q = findViewById(com.heytap.health.watch.watchface.R$id.ll_del_bar);
        this.r = (TextView) findViewById(com.heytap.health.watch.watchface.R$id.tv_cancle);
        TextView textView = (TextView) findViewById(com.heytap.health.watch.watchface.R$id.tv_selected_title);
        this.s = textView;
        textView.setText(String.format(getString(com.heytap.health.watch.watchface.R$string.watch_face_flex_select_title), 0));
        this.t = (TextView) findViewById(com.heytap.health.watch.watchface.R$id.tv_del_wf);
        this.u = (TextView) findViewById(com.heytap.health.watch.watchface.R$id.tv_count_tips);
        this.v = findViewById(com.heytap.health.watch.watchface.R$id.layout_exception);
        FlexibleManagerAdapter flexibleManagerAdapter = new FlexibleManagerAdapter(this, ((xx7) this.k).s());
        this.p = flexibleManagerAdapter;
        flexibleManagerAdapter.setListener(this);
        this.w.setHasFixedSize(true);
        this.w.setItemAnimator(null);
        this.w.setAdapter(this.p);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 3);
        this.w.setLayoutManager(gridLayoutManager);
        this.w.setItemAnimator(null);
        final int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.watch_face_margin_16);
        vd8.c(this, gridLayoutManager, this.p, this.w).b(new GirdItemDecoration.b() { // from class: com.oplus.aiunit.vision.px7
            @Override // com.heytap.health.watch.watchface.business.main.util.GirdItemDecoration.b
            public final void a(Rect rect, int i, int i2) {
                FlexibleManagerActivity.Ha(dimensionPixelSize, rect, i, i2);
            }
        });
        this.r.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.qx7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.Na(view);
            }
        });
        this.t.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.rx7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.Oa(view);
            }
        });
    }
}
