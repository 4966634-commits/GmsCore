package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.libraries.wear.companion.watchfaces.FavoriteWatchFace;
import com.google.android.libraries.wear.companion.watchfaces.WatchFace;
import com.heytap.health.watch.watchface.business.album.bean.AlbumItem;
import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
import com.heytap.health.watch.watchface.business.album.photo.AlbumImageSource;
import com.heytap.health.watch.watchface.business.album.utils.AlbumSPUtil;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.custom.WatchFaceCustomSettingBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.home.bean.WatchFaceAlbumBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.memory.AlbumWatchFaceMemory2Activity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.select.AlbumSelectActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.bean.HandPaintClockStyleItemBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page.WatchFaceHomeActivity;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch.watchface.datamanager.common.ConfigHolder;
import com.heytap.health.watch.watchface.proto.Proto;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class i30 extends u20 {
    public Proto.DeviceInfo m;
    public ConfigHolder n;
    public ufl o;
    public t30 p;
    public b8h q;
    public List<ImageItem> r;
    public AlbumItem s;
    public int u;
    public int v;
    public int x;
    public BaseWatchFaceBean y;
    public f6 z;
    public boolean t = true;
    public int w = -1;
    public boolean A = true;

    public class a implements eli<Boolean> {
        public final /* synthetic */ boolean i;

        public a(boolean z) {
            this.i = z;
        }

        @Override // com.oplus.aiunit.vision.eli
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Boolean bool) {
            i30.this.t = this.i;
            i30.this.n.setCurrentAlbum(i30.this.t ? ConfigHolder.CUSTOM_ALBUM : "");
            i30.this.y0();
            i30 i30Var = i30.this;
            i30Var.B0(i30Var.T(i30Var.t));
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onError(Throwable th) {
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            hnp.a("AlbumHomePresenter", "[onSubscribe] --> sendMessageReplace isCustomAlbum=" + this.i);
        }
    }

    public class b implements bed<String> {
        public int i = 0;
        public int j = 0;
        public final /* synthetic */ boolean k;
        public final /* synthetic */ AlbumItem l;
        public final /* synthetic */ int m;

        public b(boolean z, AlbumItem albumItem, int i) {
            this.k = z;
            this.l = albumItem;
            this.m = i;
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(String str) throws Resources.NotFoundException {
            hnp.a("AlbumHomePresenter", "[addFiles] onNext ... albumType = " + this.k + " ,path = " + str);
            this.i = this.i + 1;
            this.j = this.j + 1;
            ImageItem imageItem = new ImageItem();
            imageItem.mUriPath = str;
            i30.this.q0(this.k, this.l, this.j, imageItem, this.m);
            i30.this.D0(str, this.k, this.j, this.l);
            i30 i30Var = i30.this;
            int i = this.j;
            int i2 = this.i;
            i30Var.p0(i, i2 == this.m, i2, com.heytap.health.watch.watchface.R$string.watch_face_album_sync_success, com.heytap.health.base.R$string.lib_base_device_disconnected_retry_later, com.heytap.health.watch.watchface.R$plurals.watch_face_album_sync_failed_format);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            hnp.a("AlbumHomePresenter", "[addFiles] onComplete ... ");
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) throws Resources.NotFoundException {
            this.i++;
            hnp.a("AlbumHomePresenter", "[addFiles] onError ... " + th.getMessage());
            if (TextUtils.equals(th.getMessage(), "ERROR_FT_USER_LOCKED")) {
                if (this.i == this.m) {
                    i30.this.R();
                    iin.e(jf8.a().getString(com.heytap.health.watch.watchface.R$string.watch_face_disconnect_error_fbe));
                    return;
                }
                return;
            }
            i30 i30Var = i30.this;
            int i = this.j;
            int i2 = this.i;
            i30Var.p0(i, i2 == this.m, i2, com.heytap.health.watch.watchface.R$string.watch_face_album_sync_success, com.heytap.health.base.R$string.lib_base_device_disconnected_retry_later, com.heytap.health.watch.watchface.R$plurals.watch_face_album_sync_failed_format);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R() {
        if (i() != null) {
            ((Activity) i()).runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.g30
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.Z();
                }
            });
        }
    }

    private void s0() {
        if (i() != null) {
            ((Activity) i()).runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.z20
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.e0();
                }
            });
        }
    }

    public void A0(int i) {
        this.v = i;
        boolean z = i != 2;
        v20 v20VarJ = j();
        if (v20VarJ != null) {
            v20VarJ.B1(z, z ? this.w : -1);
            z0(this.t, i);
        }
    }

    public final void B0(String str) {
        S(this.u, str).D0(mqh.d()).h0(mqh.d()).b(new a04() { // from class: com.oplus.aiunit.vision.b30
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.h0((c40) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.c30
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                hnp.b("AlbumHomePresenter", "[updateFavWfListPreview] throwable " + ((Throwable) obj).getMessage());
            }
        });
    }

    public final void C0() {
        BaseWatchFaceBean baseWatchFaceBeanB = nto.b(this.n.getAlbumWfUnique());
        boolean z = true;
        boolean z2 = baseWatchFaceBeanB == null || !baseWatchFaceBeanB.isCurrent();
        if (j() != null) {
            v20 v20VarJ = j();
            if (!z2 && this.u == this.v && this.w == this.x) {
                z = false;
            }
            v20VarJ.E5(z);
        }
    }

    public final void D0(String str, boolean z, int i, AlbumItem albumItem) {
        hnp.a("AlbumHomePresenter", "updateSendImageUI isCustom " + z);
        if (i() != null) {
            if (!z) {
                if (i == 1) {
                    j().h2(albumItem);
                    y0();
                    return;
                }
                return;
            }
            if (X(str)) {
                if (i == 1) {
                    F0();
                }
            } else {
                j().v6(str);
                if (i == 1) {
                    F0();
                }
            }
        }
    }

    public final void E0(boolean z, List<ImageItem> list, AlbumItem albumItem) {
        hnp.a("AlbumHomePresenter", "[updateWfContentView] isSelectedCustom " + z);
        if (z) {
            j().O5(list);
        } else {
            j().h2(albumItem);
        }
    }

    public void F0() {
        x0();
        E0(this.t, this.r, this.s);
        G0(this.u, T(this.t));
    }

    public final void G0(int i, String str) {
        hnp.a("AlbumHomePresenter", "[updateWfPreview] styleIndex " + i + " picturePath " + str);
        S(i, str).D0(mqh.d()).h0(oc0.b()).d(new a04() { // from class: com.oplus.aiunit.vision.f30
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.i0((c40) obj);
            }
        });
    }

    public final void H0(int i) {
    }

    public void P(boolean z, AlbumItem albumItem) {
        List<ImageItem> listC;
        if (z) {
            listC = a3a.g().j();
        } else {
            listC = o30.c(i(), AlbumSPUtil.o(i(), this.o), albumItem.getKey(), 8);
            hnp.a("AlbumHomePresenter", "[addAlbumImageFiles] " + albumItem);
            if (listC != null) {
                Iterator<ImageItem> it = listC.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (TextUtils.equals(it.next().mUriPath, albumItem.getCoverUriPath())) {
                        it.remove();
                        break;
                    }
                }
                ImageItem imageItem = new ImageItem();
                imageItem.mUriPath = albumItem.getCoverUriPath();
                if (listC.size() == 8) {
                    listC.set(0, imageItem);
                } else {
                    listC.add(0, imageItem);
                }
            }
        }
        v0(z, albumItem, listC);
    }

    public final void Q(boolean z) {
        List<ImageItem> listM = AlbumSPUtil.m(i(), this.o);
        String strV = V(listM);
        String strV2 = V(this.r);
        hnp.a("AlbumHomePresenter", "[compareCoverAndUpdate] newCustomCoverPath " + strV + " oldCustomCoverPath " + strV2);
        if (!TextUtils.equals(strV, strV2) || z) {
            this.r = listM;
            B0(strV);
        }
    }

    public final ocd<c40> S(final int i, final String str) {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.x20
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.a0(str, i, addVar);
            }
        });
    }

    public final String T(boolean z) {
        if (!z) {
            AlbumItem albumItem = this.s;
            if (albumItem != null) {
                return albumItem.getCoverUriPath();
            }
            return null;
        }
        List<ImageItem> list = this.r;
        if (list == null || list.size() <= 0) {
            return null;
        }
        return this.r.get(0).mUriPath;
    }

    public List<ImageItem> U() {
        return this.r;
    }

    public final String V(List<ImageItem> list) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        return list.get(0).mUriPath;
    }

    public final WatchFaceCustomSettingBean W() {
        WatchFaceCustomSettingBean watchFaceCustomSettingBean = new WatchFaceCustomSettingBean();
        watchFaceCustomSettingBean.setIndex("index_clock_style");
        watchFaceCustomSettingBean.setTitle(i().getString(com.heytap.health.watch.watchface.R$string.watch_face_clock_style));
        Proto.DeviceInfo deviceInfoH = onp.l().h();
        watchFaceCustomSettingBean.setType(deviceInfoH.getScreenType() == Proto.ScreenType.SCREEN_TYPE_OVAL ? "type_round_84_84" : "type_rectangle_device_adjust");
        watchFaceCustomSettingBean.setShowBottomLine(false);
        ArrayList arrayList = new ArrayList();
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(i().getResources(), com.heytap.health.watch.watchface.R$drawable.watch_face_album_default_no_picture_down);
        f6 f6VarF = onp.l().g().f();
        if (f6VarF == null) {
            hnp.g("AlbumHomePresenter", "creationWfConfig == null");
            return null;
        }
        int[] iArr = f6VarF.a().b().get("album");
        if (iArr == null || iArr.length < 3) {
            hnp.g("AlbumHomePresenter", "supportTimeStyle == null || supportTimeStyle.length < 3");
            return null;
        }
        Bitmap bitmapO = in1.o(bitmapDecodeResource, deviceInfoH.getScreenWidth(), deviceInfoH.getScreenHeight());
        HandPaintClockStyleItemBean handPaintClockStyleItemBean = new HandPaintClockStyleItemBean();
        handPaintClockStyleItemBean.setImageResource(iArr[0]);
        Context contextI = i();
        int i = com.heytap.health.watch.watchface.R$color.watch_face_base_black;
        handPaintClockStyleItemBean.setBackgroundColor(contextI.getColor(i));
        if (bitmapO != null) {
            Bitmap bitmapDecodeResource2 = BitmapFactory.decodeResource(i().getResources(), iArr[0]);
            Bitmap bitmapV = in1.v(bitmapO, bitmapDecodeResource2);
            if (bitmapV != null) {
                handPaintClockStyleItemBean.setBitmap(bitmapV);
            }
            in1.C(bitmapDecodeResource2);
        }
        handPaintClockStyleItemBean.setTimeType(0);
        handPaintClockStyleItemBean.setStyleType(1);
        handPaintClockStyleItemBean.setSelected(this.u == 0);
        handPaintClockStyleItemBean.setDeviceHeight(deviceInfoH.getScreenHeight());
        handPaintClockStyleItemBean.setDeviceWidth(deviceInfoH.getScreenWidth());
        handPaintClockStyleItemBean.setDeviceRadius(deviceInfoH.getScreenRadius());
        arrayList.add(handPaintClockStyleItemBean);
        HandPaintClockStyleItemBean handPaintClockStyleItemBean2 = new HandPaintClockStyleItemBean();
        handPaintClockStyleItemBean2.setImageResource(iArr[1]);
        handPaintClockStyleItemBean2.setBackgroundColor(i().getColor(i));
        if (bitmapO != null) {
            Bitmap bitmapDecodeResource3 = BitmapFactory.decodeResource(i().getResources(), iArr[1]);
            Bitmap bitmapV2 = in1.v(bitmapO, bitmapDecodeResource3);
            if (bitmapV2 != null) {
                handPaintClockStyleItemBean2.setBitmap(bitmapV2);
            }
            in1.C(bitmapDecodeResource3);
        }
        handPaintClockStyleItemBean2.setTimeType(0);
        handPaintClockStyleItemBean2.setStyleType(2);
        handPaintClockStyleItemBean2.setSelected(this.u == 1);
        handPaintClockStyleItemBean2.setDeviceHeight(deviceInfoH.getScreenHeight());
        handPaintClockStyleItemBean2.setDeviceWidth(deviceInfoH.getScreenWidth());
        handPaintClockStyleItemBean2.setDeviceRadius(deviceInfoH.getScreenRadius());
        arrayList.add(handPaintClockStyleItemBean2);
        HandPaintClockStyleItemBean handPaintClockStyleItemBean3 = new HandPaintClockStyleItemBean();
        handPaintClockStyleItemBean3.setImageResource(iArr[2]);
        handPaintClockStyleItemBean3.setBackgroundColor(i().getColor(i));
        if (bitmapO != null) {
            Bitmap bitmapDecodeResource4 = BitmapFactory.decodeResource(i().getResources(), iArr[2]);
            Bitmap bitmapV3 = in1.v(bitmapO, bitmapDecodeResource4);
            if (bitmapV3 != null) {
                handPaintClockStyleItemBean3.setBitmap(bitmapV3);
            }
            in1.C(bitmapDecodeResource4);
        }
        handPaintClockStyleItemBean3.setTimeType(1);
        handPaintClockStyleItemBean3.setStyleType(0);
        handPaintClockStyleItemBean3.setSelected(this.u == 2);
        handPaintClockStyleItemBean3.setDeviceHeight(deviceInfoH.getScreenHeight());
        handPaintClockStyleItemBean3.setDeviceWidth(deviceInfoH.getScreenWidth());
        handPaintClockStyleItemBean3.setDeviceRadius(deviceInfoH.getScreenRadius());
        arrayList.add(handPaintClockStyleItemBean3);
        watchFaceCustomSettingBean.setItemBeanList(arrayList);
        return watchFaceCustomSettingBean;
    }

    public final boolean X(String str) {
        ImageItem imageItem = new ImageItem();
        imageItem.mUriPath = str;
        return this.r.contains(imageItem);
    }

    public boolean Y() {
        return this.t;
    }

    public final /* synthetic */ void Z() {
        v20 v20VarJ = j();
        if (v20VarJ != null) {
            v20VarJ.h();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ void a0(String str, int i, add addVar) throws Throwable {
        Bitmap bitmapDecodeResource;
        Context contextI;
        Bitmap bitmapDecodeFileDescriptor;
        if (TextUtils.isEmpty(str)) {
            bitmapDecodeResource = null;
        } else {
            String strF = this.o.f(this.t, str);
            File file = new File(strF);
            hnp.a("AlbumHomePresenter", "[updateWfPreview] cacheImage " + strF + " , file is exist: " + file.exists());
            try {
            } catch (Exception e) {
                e = e;
                bitmapDecodeFileDescriptor = null;
            }
            if (file.exists()) {
                bitmapDecodeResource = BitmapFactory.decodeFile(strF);
            } else {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = jf8.a().getContentResolver().openFileDescriptor(Uri.parse(str), "r");
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                    try {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    } catch (Exception e2) {
                        e = e2;
                        hnp.g("AlbumHomePresenter", "[updateWfPreview] Bitmap decodeFile exception:" + e.getMessage());
                        bitmapDecodeResource = bitmapDecodeFileDescriptor;
                        contextI = i();
                        if (contextI != null) {
                        }
                    }
                    bitmapDecodeResource = bitmapDecodeFileDescriptor;
                }
                bitmapDecodeResource = null;
            }
        }
        contextI = i();
        if (contextI != null) {
            addVar.onNext(new c40(null, null));
            return;
        }
        if (bitmapDecodeResource == null) {
            hnp.g("AlbumHomePresenter", "[updateWfPreview] backBitmap==null");
            bitmapDecodeResource = BitmapFactory.decodeResource(contextI.getResources(), this.z.a().g()[i]);
        }
        Bitmap bitmapO = in1.o(bitmapDecodeResource, this.m.getScreenWidth(), this.m.getScreenHeight());
        int[] iArr = this.z.a().b().get("album");
        if (bitmapO == null || i >= iArr.length) {
            return;
        }
        int i2 = this.w;
        addVar.onNext(new c40(bitmapO, in1.v(bitmapO, in1.p((i2 == -1 || i == 2) ? contextI.getDrawable(iArr[i]) : in1.f(contextI, iArr[i], i2)))));
    }

    public final /* synthetic */ void b0(int i) {
        if (j() != null) {
            j().C8(i);
            j().j3(this.w);
        }
    }

    public final /* synthetic */ void c0(String str, Boolean bool) throws Throwable {
        hnp.a("AlbumHomePresenter", "[sendSetCurrentAndStyle] set success");
        this.u = this.v;
        int i = this.w;
        this.x = i;
        this.n.setTimeStyleColor(i);
        C0();
        cc4.c(str, this.u);
        B0(T(this.t));
        Context contextI = i();
        if (contextI != null) {
            if (this.A) {
                WatchFaceHomeActivity.Pa(contextI, true, this.m.getDeviceMac());
            }
            ((AppCompatActivity) contextI).finish();
        }
    }

    public final /* synthetic */ void d0(final String str, Boolean bool) throws Throwable {
        ((wdd) enp.i().q(str, this.v).h0(mqh.d()).D0(oc0.b()).P0(sv0.b(ac0.j((LifecycleOwner) i(), Lifecycle.Event.ON_DESTROY)))).d(new a04() { // from class: com.oplus.aiunit.vision.h30
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.c0(str, (Boolean) obj);
            }
        });
    }

    public final /* synthetic */ void e0() {
        v20 v20VarJ = j();
        if (v20VarJ != null) {
            v20VarJ.l();
        }
    }

    public final /* synthetic */ void f0(boolean z, int i, vki vkiVar) throws Throwable {
        String strT = T(z);
        hnp.a("AlbumHomePresenter", "[updateWfPreview] isSelectedCustom " + z + " ,styleIndex " + i + ",picturePath " + strT);
        v20 v20VarJ = j();
        if (v20VarJ == null) {
            vkiVar.onSuccess(Boolean.FALSE);
            return;
        }
        if (!TextUtils.isEmpty(strT) || z) {
            v20VarJ.l4(z, !TextUtils.isEmpty(strT));
            G0(i, strT);
            E0(z, this.r, this.s);
            H0(i);
            C0();
        } else {
            v20VarJ.l4(false, false);
            G0(i, null);
        }
        vkiVar.onSuccess(Boolean.TRUE);
    }

    public final /* synthetic */ void g0(Object obj) throws Throwable {
        k0();
    }

    public final /* synthetic */ void h0(c40 c40Var) throws Throwable {
        Bitmap bitmapB = c40Var.b();
        if (bitmapB != null) {
            g40.f(i(), this.o, bitmapB, this.w, new a04() { // from class: com.oplus.aiunit.vision.y20
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) throws Throwable {
                    this.i.g0(obj);
                }
            });
        }
    }

    public final /* synthetic */ void i0(c40 c40Var) throws Throwable {
        Bitmap bitmapA = c40Var.a();
        v20 v20VarJ = j();
        if (bitmapA == null || v20VarJ == null) {
            return;
        }
        v20VarJ.M(bitmapA);
    }

    public void j0(final int i) {
        this.u = i;
        this.v = i;
        this.w = this.x;
        Q(false);
        hnp.a("AlbumHomePresenter", "[notifySetDefaultStyle] styleIndex " + i);
        ((Activity) i()).runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.a30
            @Override // java.lang.Runnable
            public final void run() {
                this.i.b0(i);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.e61, com.oplus.aiunit.vision.rg1
    public void k(Intent intent) {
        super.k(intent);
        this.A = intent.getBooleanExtra("tag_need_jump", true);
        u51 u51VarG = onp.l().g();
        if (u51VarG == null) {
            hnp.g("AlbumHomePresenter", "initArguments currentDataManager == null .");
            r();
            return;
        }
        this.m = onp.l().h();
        this.o = u51VarG.n();
        this.n = u51VarG.e();
        this.p = new t30(this.m);
        this.q = new b8h(this.m);
        this.t = TextUtils.equals(this.n.getCurrentAlbum(), ConfigHolder.CUSTOM_ALBUM);
        BaseWatchFaceBean baseWatchFaceBeanB = nto.b(this.n.getAlbumWfUnique());
        this.y = baseWatchFaceBeanB;
        if (baseWatchFaceBeanB != null) {
            int currentStyleIndex = baseWatchFaceBeanB.getCurrentStyleIndex();
            this.u = currentStyleIndex;
            this.v = currentStyleIndex;
            hnp.a("AlbumHomePresenter", "[initArguments] current style index " + this.u);
        }
        int timeStyleColor = this.n.getTimeStyleColor();
        this.x = timeStyleColor;
        this.w = timeStyleColor;
        this.z = u51VarG.f();
        this.r = AlbumSPUtil.m(i(), this.o);
        if (this.z.a().f()) {
            this.s = AlbumSPUtil.q(i(), this.o);
        }
        a3a.g().q(this.z.a().i());
    }

    public final void k0() {
        Proto.DeviceInfo deviceInfo = this.m;
        if (deviceInfo == null || cc4.j(deviceInfo.getDeviceMac(), this.n.getAlbumWfUnique(), this.u) == null) {
            return;
        }
        h7l.a(-1, 4);
        cxe.e().h();
    }

    @Override // com.oplus.aiunit.vision.rg1
    public void l(Bundle bundle) {
    }

    public final void l0() {
        ConfigHolder configHolder = this.n;
        if (configHolder == null || !nto.i(configHolder.getAlbumWfUnique())) {
            return;
        }
        k0();
    }

    public final void m0() {
        final String albumWfUnique = this.n.getAlbumWfUnique();
        ((mli) iop.q(this.t, this.w).t(oc0.b()).y(mqh.d()).D(sv0.b(ac0.j((LifecycleOwner) i(), Lifecycle.Event.ON_DESTROY)))).b(new a04() { // from class: com.oplus.aiunit.vision.d30
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.d0(albumWfUnique, (Boolean) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.e30
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                hnp.g("AlbumHomePresenter", "accept" + ((Throwable) obj).getMessage());
            }
        });
    }

    public final void n0() {
        BaseWatchFaceBean next;
        u51 u51VarJ = onp.l().j(this.m);
        Iterator<BaseWatchFaceBean> it = u51VarJ.k().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (TextUtils.equals(next.getWfUnique(), this.n.getAlbumWfUnique())) {
                    break;
                }
            }
        }
        if (next == null) {
            hnp.g("AlbumHomePresenter", "[onSetCurrentByWearOs] not find album watch face and return.");
            return;
        }
        WatchFace companionWatchFace = next.getCompanionWatchFace();
        y4p y4pVar = (y4p) u51VarJ.j();
        if (next.isUniversal()) {
            y4pVar.l((FavoriteWatchFace) companionWatchFace);
        } else {
            y4pVar.a(companionWatchFace);
        }
        if (j() != null) {
            j().E5(false);
        }
    }

    public void o0() {
        if (this.m == null) {
            hnp.a("AlbumHomePresenter", "onSetCurrentWfClick mDeviceInfo = null and return. ");
            return;
        }
        pkp pkpVarA = tkp.a(lo4.managerApi.getCurrentConnectId());
        if (!pkpVarA.isConnected()) {
            hnp.g("AlbumHomePresenter", "sortWatchFaces is not Connected");
            iin.e(jf8.a().getString(pkpVarA.b2()));
        } else if (tkp.a(this.m.getDeviceMac()).l()) {
            n0();
        } else {
            m0();
        }
    }

    public final void p0(int i, boolean z, int i2, int i3, int i4, int i5) throws Resources.NotFoundException {
        String quantityString;
        if (z) {
            R();
            x0();
            a3a.g().b();
            boolean z2 = i2 == i;
            boolean z3 = i == 0;
            Context contextA = jf8.a();
            if (z2) {
                quantityString = contextA.getString(i3);
            } else if (z3) {
                quantityString = contextA.getString(i4);
            } else {
                int i6 = i2 - i;
                quantityString = contextA.getResources().getQuantityString(i5, i6, Integer.valueOf(i6));
            }
            il0.f(quantityString);
            l0();
        }
    }

    public final void q0(boolean z, AlbumItem albumItem, int i, ImageItem imageItem, int i2) {
        Context contextA = jf8.a();
        if (!z) {
            if (i == 1) {
                AlbumSPUtil.B(contextA, albumItem, this.o);
                this.s = albumItem;
                return;
            }
            return;
        }
        boolean zX = X(imageItem.mUriPath);
        if (!zX) {
            AlbumSPUtil.b(contextA, imageItem, this.o);
        }
        if (i == 1) {
            this.q.c(true);
            Q(zX);
        }
    }

    @Override // com.oplus.aiunit.vision.e61
    public void r() {
        Context contextI = i();
        if (contextI != null) {
            ((AppCompatActivity) contextI).finish();
        }
    }

    public void r0(int i) {
        this.w = i;
        z0(this.t, this.v);
    }

    @Override // com.oplus.aiunit.vision.eg1
    @NonNull
    public List<WatchFaceCustomSettingBean> t() {
        hnp.a("AlbumHomePresenter", "[getCustomSettingsDataBean] current style index " + this.u);
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        boolean z2 = o30.h(i()) != null;
        WatchFaceAlbumBean watchFaceAlbumBean = new WatchFaceAlbumBean();
        watchFaceAlbumBean.setIndex("index_album_from");
        watchFaceAlbumBean.setTitle(i().getString(com.heytap.health.watch.watchface.R$string.watch_face_album_from));
        watchFaceAlbumBean.setSupportTextColorChange(this.z.a().h());
        if (this.z.a().f() && z2) {
            z = true;
        }
        watchFaceAlbumBean.setSupportMemory(z);
        watchFaceAlbumBean.setSupportPhotoCount(this.z.a().i());
        watchFaceAlbumBean.setCustomAlbum(this.t);
        watchFaceAlbumBean.setShowBottomLine(true);
        watchFaceAlbumBean.setTimeStyleColor(this.x);
        watchFaceAlbumBean.setPicturePaths(this.r);
        arrayList.add(watchFaceAlbumBean);
        arrayList.add(W());
        return arrayList;
    }

    public void t0() {
        Context contextI = i();
        if (contextI != null) {
            if (!AlbumImageSource.d(contextI)) {
                iin.e(contextI.getString(com.heytap.health.watch.watchface.R$string.watch_face_album_no_photo_add));
                return;
            }
            a3a.g().d();
            Intent intent = new Intent(contextI, (Class<?>) AlbumSelectActivity.class);
            intent.putExtra("bundle_device_info", this.m.toByteArray());
            ((Activity) contextI).startActivityForResult(intent, 2);
        }
    }

    public void u0() {
        Context contextI = i();
        if (contextI != null) {
            a3a.g().d();
            ((Activity) contextI).startActivityForResult(new Intent(contextI, (Class<?>) AlbumWatchFaceMemory2Activity.class), 3);
        }
    }

    public void v0(boolean z, AlbumItem albumItem, List<ImageItem> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        hnp.a("AlbumHomePresenter", "[addAlbumFiles] isCustom = " + z + " ,coverPath = " + albumItem + " ,imageItems " + list);
        s0();
        this.p.d(z, list, new b(z, albumItem, list.size()));
    }

    public void w0(boolean z) {
        hnp.a("AlbumHomePresenter", "[switchAlbumType] isSelectedCustomAlbum " + z);
        this.q.m(z, new a(z));
    }

    public void x0() {
        this.r = AlbumSPUtil.m(i(), this.o);
        if (this.z.a().f()) {
            this.s = AlbumSPUtil.q(i(), this.o);
        }
    }

    public void y0() {
        z0(this.t, this.u);
    }

    public void z0(final boolean z, final int i) {
        lki.f(new gli() { // from class: com.oplus.aiunit.vision.w20
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) throws Throwable {
                this.a.f0(z, i, vkiVar);
            }
        }).y(mqh.d()).t(mqh.d()).v();
    }
}
