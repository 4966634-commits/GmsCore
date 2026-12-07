package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.home;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.coui.appcompat.panel.COUIListBottomSheetDialog;
import com.heytap.health.base.R$style;
import com.heytap.health.watch.watchface.R$array;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.business.album.bean.AlbumItem;
import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
import com.heytap.health.watch.watchface.business.album.utils.AlbumSPUtil;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.custom.BaseWatchFaceCustomActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.custom.WatchFaceCustomSettingBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.custom.WatchFaceCustomSettingItemBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.edit.AlbumEditActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.home.AlbumCustomItemAdapter;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.home.AlbumTextColorItemAdapter;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.home.bean.WatchFaceAlbumBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.memory.AlbumWatchFaceMemory2Activity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.widget.HandPaintColorPickView;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.a3a;
import com.oplus.aiunit.vision.af2;
import com.oplus.aiunit.vision.bh0;
import com.oplus.aiunit.vision.geh;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.i30;
import com.oplus.aiunit.vision.if8;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.li5;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.oea;
import com.oplus.aiunit.vision.onp;
import com.oplus.aiunit.vision.pkp;
import com.oplus.aiunit.vision.rj8;
import com.oplus.aiunit.vision.rlp;
import com.oplus.aiunit.vision.tkp;
import com.oplus.aiunit.vision.u1o;
import com.oplus.aiunit.vision.u51;
import com.oplus.aiunit.vision.v20;
import com.oplus.aiunit.vision.vn8;
import com.oplus.aiunit.vision.xim;
import com.oplus.aiunit.vision.zde;
import com.oplus.gallery.openapi.OpenApiConstants;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

@Route(path = "/watch_face/main/AlbumHomeActivity")
/* loaded from: classes2.dex */
public class AlbumHomeActivity extends BaseWatchFaceCustomActivity<v20, i30> implements v20, AlbumCustomItemAdapter.a {
    public RecyclerView A;
    public COUIRoundImageView B;
    public View C;
    public TextView D;
    public AlertDialog E;
    public AlbumCustomItemAdapter F;
    public List<ImageItem> G;
    public AlbumTextColorItemAdapter H;
    public io.reactivex.rxjava3.disposables.a I;
    public boolean L;
    public View t;
    public TextView u;
    public TextView v;
    public View w;
    public View x;
    public View y;
    public View z;

    public class a implements zde.f {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            ((i30) AlbumHomeActivity.this.k).t0();
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
        }
    }

    private void Hb() {
        new COUIListBottomSheetDialog.Builder(this, R$style.lib_base_AppTheme).setTitle(R$string.watch_face_album_from).setSingleChoiceItems(R$array.watch_face_album_select_titles, !((i30) this.k).Y() ? 1 : 0, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.k20
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.i.zb(dialogInterface, i);
            }
        }).createDialog().show();
    }

    public static void Kb(Context context) {
        Lb(context, -1, false, true);
    }

    public static void Lb(Context context, int i, boolean z, boolean z2) {
        Intent intent = new Intent(context, (Class<?>) AlbumHomeActivity.class);
        intent.putExtra("bundle_return_album_type", i);
        intent.putExtra("bundle_return_album_is_modify", z);
        intent.putExtra("tag_need_jump", z2);
        u51 u51VarG = onp.l().g();
        if (u51VarG != null) {
            intent.putExtra("bundle_device_info", u51VarG.h().toByteArray());
        }
        intent.setFlags(603979776);
        context.startActivity(intent);
    }

    private void nb() {
        if (bh0.b(xim.C() ? OpenApiConstants.GALLERY_PACKAGE_NAME_ONEPLUS : OpenApiConstants.GALLERY_PACKAGE_NAME, getString(R$string.watch_face_album_memory_album))) {
            ((i30) this.k).u0();
        }
    }

    private void ob(boolean z) {
        if (z) {
            Mb();
        } else {
            startActivityForResult(new Intent(this, (Class<?>) AlbumWatchFaceMemory2Activity.class), 3);
        }
    }

    public final /* synthetic */ void Ab(boolean z, boolean z2, boolean z3) {
        View view;
        this.D.setText(z ? R$string.watch_face_album_custom_change_tips : R$string.watch_face_album_memory_change_tips);
        this.u.setText(getResources().getStringArray(R$array.watch_face_album_select_titles)[!z ? 1 : 0]);
        this.r.setEnabled(z2);
        if (z3) {
            this.z.setVisibility(8);
            this.y.setVisibility(0);
            View view2 = this.x;
            if (view2 != null) {
                view2.setVisibility(8);
            }
        } else {
            this.z.setVisibility(0);
            View view3 = this.x;
            if (view3 != null) {
                view3.setVisibility(0);
            }
            this.y.setVisibility(8);
            this.A.setVisibility(z ? 0 : 8);
            this.B.setVisibility(z ? 8 : 0);
            this.C.setVisibility(z ? 8 : 0);
        }
        if (!this.L || (view = this.x) == null) {
            return;
        }
        view.setVisibility(8);
    }

    @Override // com.oplus.aiunit.vision.v20
    public void B1(boolean z, int i) {
        AlbumTextColorItemAdapter albumTextColorItemAdapter = this.H;
        if (albumTextColorItemAdapter != null) {
            albumTextColorItemAdapter.x(z);
            this.H.y(i);
        }
    }

    public final /* synthetic */ void Bb(boolean z) {
        this.r.setEnabled(z);
        this.r.f(getString(z ? R$string.watch_face_set_it_as_cur_watch_face : R$string.watch_face_had_settinged), 0.0f);
    }

    @Override // com.oplus.aiunit.vision.v20
    public void C8(int i) {
        super.Sa(i);
    }

    public final /* synthetic */ void Cb(DialogInterface dialogInterface, int i) {
        Mb();
        dialogInterface.dismiss();
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.custom.BaseWatchFaceCustomActivity
    @NonNull
    public View Da(WatchFaceCustomSettingBean watchFaceCustomSettingBean) {
        if (TextUtils.equals(watchFaceCustomSettingBean.getIndex(), "index_album_from")) {
            return mb((WatchFaceAlbumBean) watchFaceCustomSettingBean);
        }
        this.x = super.Da(watchFaceCustomSettingBean);
        this.r.setEnabled(false);
        return this.x;
    }

    public final /* synthetic */ void Db(Bitmap bitmap) {
        this.q.setWatchFaceImage(bitmap);
        Qa(bitmap);
    }

    @Override // com.oplus.aiunit.vision.v20
    public void E5(final boolean z) {
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.p20
            @Override // java.lang.Runnable
            public final void run() {
                this.i.Bb(z);
            }
        });
    }

    public final void Eb(Intent intent) {
        int intExtra = intent.getIntExtra("bundle_return_album_type", -1);
        hnp.a("AlbumHomeActivity", "[onNewIntent] type =" + intExtra);
        if (intExtra == 0) {
            kb(intent);
            ((i30) this.k).P(true, null);
        }
    }

    public final void Fb(final boolean z) {
        this.t.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.q20
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.ub(z, view);
            }
        });
        this.w.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.r20
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.vb(view);
            }
        });
        this.y.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.s20
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.wb(view);
            }
        });
    }

    public final void Gb(WatchFaceAlbumBean watchFaceAlbumBean, View view) {
        TextView textView = (TextView) view.findViewById(R$id.tv_album_color);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R$id.rv_color_list);
        textView.setVisibility(0);
        recyclerView.setVisibility(0);
        this.H = new AlbumTextColorItemAdapter(this, watchFaceAlbumBean.getTimeStyleColor());
        recyclerView.setLayoutManager(new GridLayoutManager(this.mContext, 5));
        recyclerView.setItemAnimator(null);
        recyclerView.setAdapter(this.H);
        this.H.setOnItemClickListener(new AlbumTextColorItemAdapter.a() { // from class: com.oplus.aiunit.vision.l20
            @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.home.AlbumTextColorItemAdapter.a
            public final void a(boolean z, int i) {
                this.a.yb(z, i);
            }
        });
    }

    public final void Ib(View view, boolean z) {
        view.findViewById(R$id.tv_title).setVisibility(z ? 0 : 8);
        view.findViewById(R$id.ll_album).setVisibility(z ? 0 : 8);
        view.findViewById(R$id.view_bottom_line1).setVisibility(z ? 0 : 8);
    }

    public final void Jb(int i) {
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(this);
        int i2 = R$string.watch_face_delete_photoes;
        cOUIAlertDialogBuilder.setTitle(getString(i2)).setMessage(String.format(getString(R$string.watch_face_delete_photoes_tips), Integer.valueOf(i))).setPositiveButton(getString(i2), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.n20
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                this.i.Cb(dialogInterface, i3);
            }
        }).setNegativeButton(getString(R$string.watch_face_cancel), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.o20
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                dialogInterface.dismiss();
            }
        }).create().show();
    }

    @Override // com.oplus.aiunit.vision.v20
    public void M(final Bitmap bitmap) {
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.i20
            @Override // java.lang.Runnable
            public final void run() {
                this.i.Db(bitmap);
            }
        });
    }

    public final void Mb() {
        a3a.g().d();
        u51 u51VarG = onp.l().g();
        if (u51VarG != null) {
            a3a.g().l(AlbumSPUtil.m(this, u51VarG.n()));
            Intent intent = new Intent(this, (Class<?>) AlbumEditActivity.class);
            intent.putExtra("bundle_device_info", u51VarG.h().toByteArray());
            startActivityForResult(intent, 4);
        }
    }

    @Override // com.oplus.aiunit.vision.v20
    public void O5(List<ImageItem> list) {
        hnp.a("AlbumHomeActivity", "[refreshCustomAlbumList] imageItems " + list);
        this.G.clear();
        if (list != null && list.size() > 0) {
            this.G.addAll(list);
        }
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.t20
            @Override // java.lang.Runnable
            public final void run() {
                this.i.sb();
            }
        });
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.custom.BaseWatchFaceCustomActivity
    public void Ra() {
        ((i30) this.k).o0();
        u1o.a(3);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.oplus.aiunit.vision.ip9
    public void h() {
        AlertDialog alertDialog = this.E;
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        this.E.dismiss();
    }

    @Override // com.oplus.aiunit.vision.v20
    public void h2(final AlbumItem albumItem) {
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.h20
            @Override // java.lang.Runnable
            public final void run() {
                this.i.tb(albumItem);
            }
        });
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.custom.BaseWatchFaceCustomActivity, com.heytap.health.watch.watchface.base.BaseDeviceInfoActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.v20
    public void j3(int i) {
        AlbumTextColorItemAdapter albumTextColorItemAdapter = this.H;
        if (albumTextColorItemAdapter != null) {
            albumTextColorItemAdapter.y(i);
        }
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.home.AlbumCustomItemAdapter.a
    public void k0(int i) {
        if (rlp.l().q()) {
            iin.e(getString(R$string.watch_face_album_operate_no_allow));
            return;
        }
        if (i == 0) {
            pkp pkpVarA = tkp.a(lo4.managerApi.getCurrentConnectId());
            if (!pkpVarA.isConnected()) {
                iin.e(this.mContext.getString(pkpVarA.b2()));
                return;
            }
            List<ImageItem> listU = ((i30) this.k).U();
            int i2 = onp.l().g().f().a().i();
            if (listU == null || listU.size() != i2) {
                lb();
            } else {
                Jb(i2);
            }
        }
    }

    public final void kb(@Nullable Intent intent) {
        if (oea.b(intent, "bundle_return_album_is_modify", false)) {
            ((i30) this.k).x0();
            ((i30) this.k).y0();
        }
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.oplus.aiunit.vision.ip9
    public void l() {
        AlertDialog alertDialog = this.E;
        if (alertDialog == null) {
            this.E = af2.a.b(this, R$string.watch_face_album_sync_tips);
        } else {
            af2.a.e(alertDialog);
        }
    }

    @Override // com.oplus.aiunit.vision.v20
    public void l4(final boolean z, final boolean z2) {
        hnp.a("AlbumHomeActivity", "[showAlbumType] isSelectedCustomAlbum " + z + " isHasImages " + z2);
        final boolean z3 = (z || z2) ? false : true;
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.g20
            @Override // java.lang.Runnable
            public final void run() {
                this.i.Ab(z, z2, z3);
            }
        });
    }

    public final void lb() {
        new zde.d(this, 6).o(rj8.a).n(new a()).t();
    }

    @NotNull
    public final View mb(WatchFaceAlbumBean watchFaceAlbumBean) {
        View viewInflate = LayoutInflater.from(this).inflate(R$layout.watch_face_custom_album_type_layout, (ViewGroup) this.m, false);
        this.t = viewInflate.findViewById(R$id.ll_album);
        this.u = (TextView) viewInflate.findViewById(R$id.tv_album_name);
        this.v = (TextView) viewInflate.findViewById(R$id.tv_album_title);
        this.w = viewInflate.findViewById(R$id.tv_album_edit);
        this.A = (RecyclerView) viewInflate.findViewById(R$id.rv_custom_album_content);
        this.B = (COUIRoundImageView) viewInflate.findViewById(R$id.iv_memory_album_cover);
        this.C = viewInflate.findViewById(R$id.view_mask);
        viewInflate.findViewById(R$id.iv_do_next);
        boolean zIsSupportMemory = watchFaceAlbumBean.isSupportMemory();
        Ib(viewInflate, zIsSupportMemory);
        this.y = viewInflate.findViewById(R$id.tv_add_memory);
        this.z = viewInflate.findViewById(R$id.cl_album_content);
        if (watchFaceAlbumBean.isSupportTextColorChange()) {
            Gb(watchFaceAlbumBean, viewInflate);
        }
        this.D = (TextView) viewInflate.findViewById(R$id.tv_album_tip);
        boolean zIsCustomAlbum = watchFaceAlbumBean.isCustomAlbum();
        this.D.setText(zIsCustomAlbum ? R$string.watch_face_album_custom_change_tips : R$string.watch_face_album_memory_change_tips);
        this.D.setVisibility(watchFaceAlbumBean.getSupportPhotoCount() > 1 ? 0 : 8);
        this.u.setText(this.mContext.getResources().getStringArray(R$array.watch_face_album_select_titles)[!zIsCustomAlbum ? 1 : 0]);
        if (this.G == null) {
            this.G = new ArrayList();
        }
        this.G.addAll(watchFaceAlbumBean.getPicturePaths());
        AlbumCustomItemAdapter albumCustomItemAdapter = new AlbumCustomItemAdapter(this, this.G);
        this.F = albumCustomItemAdapter;
        albumCustomItemAdapter.setOnItemClickListener(this);
        this.A.setItemAnimator(null);
        this.A.setAdapter(this.F);
        Fb(zIsSupportMemory);
        if (this.L) {
            ((i30) this.k).A0(0);
        }
        return viewInflate;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1) {
            if (i == 2 || i == 3) {
                int iE = oea.e(intent, "bundle_return_album_type", 0);
                ((i30) this.k).P(iE == 0, (AlbumItem) oea.g(intent, "bundle_return_album_cover"));
            } else if (i == 4) {
                kb(intent);
            }
        }
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.I = geh.a().c(li5.class, new a04() { // from class: com.oplus.aiunit.vision.f20
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.rb((li5) obj);
            }
        });
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        io.reactivex.rxjava3.disposables.a aVar = this.I;
        if (aVar == null || aVar.isDisposed()) {
            return;
        }
        this.I.dispose();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Eb(intent);
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.custom.BaseWatchFaceCustomActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    /* renamed from: pb, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public i30 sa() {
        this.L = tkp.a(lo4.managerApi.getCurrentConnectId()).l();
        return new i30();
    }

    public final /* synthetic */ void qb() {
        this.F.notifyDataSetChanged();
    }

    public final /* synthetic */ void rb(li5 li5Var) throws Throwable {
        P p = this.k;
        if (p != 0) {
            ((i30) p).j0(li5Var.a());
        }
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.custom.BaseWatchFaceCustomSettingAdapter.a
    public void s9(String str, int i, WatchFaceCustomSettingItemBean watchFaceCustomSettingItemBean) {
        hnp.a("AlbumHomeActivity", "[onItemSelected] index " + str + " position " + i);
        ((i30) this.k).A0(i);
    }

    public final /* synthetic */ void sb() {
        this.F.notifyDataSetChanged();
    }

    public final /* synthetic */ void tb(AlbumItem albumItem) {
        try {
            if8.c(this, albumItem.getCoverUriPath(), this.B);
        } catch (Exception e) {
            hnp.g("AlbumHomeActivity", "[refreshMemoryAlbumCover] imageItems " + e);
        }
    }

    public final /* synthetic */ void ub(boolean z, View view) {
        if (z) {
            if (rlp.l().q()) {
                iin.e(getString(R$string.watch_face_album_operate_no_allow));
            } else {
                Hb();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.v20
    public void v6(String str) {
        hnp.a("AlbumHomeActivity", "[addOneCustomItemToAdapter] path " + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ImageItem imageItem = new ImageItem();
        imageItem.mUriPath = str;
        this.G.add(imageItem);
        if (this.F != null) {
            runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.m20
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.qb();
                }
            });
        }
    }

    public final /* synthetic */ void vb(View view) {
        if (rlp.l().q()) {
            iin.e(getString(R$string.watch_face_album_operate_no_allow));
        } else {
            ob(((i30) this.k).Y());
        }
    }

    public final /* synthetic */ void wb(View view) {
        nb();
    }

    public final /* synthetic */ void xb(int i) {
        hnp.a("AlbumHomeActivity", "[startColorPick] selectedColor2 " + i);
        ((i30) this.k).r0(i);
        this.H.y(i);
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.custom.BaseWatchFaceCustomSettingAdapter.a
    public boolean y8(String str, int i, WatchFaceCustomSettingItemBean watchFaceCustomSettingItemBean) {
        hnp.a("AlbumHomeActivity", "[onItemClickListener] index " + str + " position " + i);
        if (rlp.l().q()) {
            iin.e(getString(R$string.watch_face_album_operate_no_allow));
            return false;
        }
        ((i30) this.k).A0(i);
        u1o.c(1, i + "");
        return true;
    }

    public final /* synthetic */ void yb(boolean z, int i) {
        if (z) {
            vn8.d().g(this.mContext, Color.parseColor("#FF00FFF5"), new HandPaintColorPickView.a() { // from class: com.oplus.aiunit.vision.j20
                @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.widget.HandPaintColorPickView.a
                public final void a(int i2) {
                    this.a.xb(i2);
                }
            });
            return;
        }
        hnp.a("AlbumHomeActivity", "[startColorPick] selectedColor1 " + i);
        ((i30) this.k).r0(i);
        this.H.y(i);
    }

    public final /* synthetic */ void zb(DialogInterface dialogInterface, int i) {
        ((i30) this.k).w0(i == 0);
        u1o.c(2, i + "");
        dialogInterface.dismiss();
    }
}
