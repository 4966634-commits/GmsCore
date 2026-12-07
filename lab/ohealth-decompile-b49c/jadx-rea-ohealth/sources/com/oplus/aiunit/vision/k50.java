package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Pair;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch0.watchface.business.album.bean.AlbumItem;
import com.heytap.health.watch0.watchface.business.album.bean.ImageItem;
import com.heytap.health.watch0.watchface.business.album.bean.TimeStyleBitmaps;
import com.heytap.health.watch0.watchface.business.album.business.memory.AlbumWatchFaceMemoryActivity;
import com.heytap.health.watch0.watchface.business.album.business.transmit.AlbumWatchFaceTransmitActivity;
import com.heytap.health.watch0.watchface.business.album.utils.AlbumSPUtil;
import com.heytap.health.watch0.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch0.watchface.datamanager.common.ConfigHolder;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class k50 extends w40 {
    public boolean c;
    public boolean d = true;
    public boolean e = false;
    public Proto.DeviceInfo f;
    public e41 g;
    public vfl h;
    public String i;
    public ConfigHolder j;

    public class a implements eli<Boolean> {
        public final /* synthetic */ boolean i;

        public a(boolean z) {
            this.i = z;
        }

        public final /* synthetic */ void c(boolean z, Boolean bool) throws Throwable {
            k50.this.i0(z);
        }

        @Override // com.oplus.aiunit.vision.eli
        @SuppressLint({"CheckResult"})
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Boolean bool) {
            lki lkiVarT = lki.f(new gli() { // from class: com.oplus.aiunit.vision.i50
                @Override // com.oplus.aiunit.vision.gli
                public final void a(vki vkiVar) {
                    vkiVar.onSuccess(Boolean.TRUE);
                }
            }).g(500L, TimeUnit.MILLISECONDS).y(mqh.d()).t(mqh.d());
            final boolean z = this.i;
            lkiVarT.w(new a04() { // from class: com.oplus.aiunit.vision.j50
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) throws Throwable {
                    this.i.c(z, (Boolean) obj);
                }
            });
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onError(Throwable th) {
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            hnp.a("AlbumWatchFaceEditPresenter", "[onSubscribe] --> changeAlbumType isCustomAlbum=" + this.i);
        }
    }

    public class b implements eli<Boolean> {
        public final /* synthetic */ boolean i;

        public b(boolean z) {
            this.i = z;
        }

        @Override // com.oplus.aiunit.vision.eli
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Boolean bool) throws IOException {
            if (k50.this.i() != null) {
                k50.this.d = this.i;
                if (k50.this.i() != null) {
                    ((y40) k50.this.i()).g0(k50.this.d, k50.this.e);
                }
                if (k50.this.d) {
                    k50.this.u();
                    AlbumSPUtil.k(jf8.a(), com.heytap.health.watch.watchface.datamanager.common.ConfigHolder.CUSTOM_ALBUM, k50.this.h);
                } else {
                    k50.this.v();
                    AlbumSPUtil.k(jf8.a(), "", k50.this.h);
                }
            }
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onError(Throwable th) {
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            hnp.a("AlbumWatchFaceEditPresenter", "[onSubscribe] --> sendMessageReplace isCustomAlbum=" + this.i);
        }
    }

    public class c implements eli<Boolean> {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.eli
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Boolean bool) throws IOException {
            Context contextH = k50.this.h();
            if (contextH != null) {
                ((y40) k50.this.i()).V(null);
                AlbumSPUtil.p(contextH, null, k50.this.h);
                AlbumSPUtil.e(contextH, k50.this.h);
                k50.this.l0();
            }
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onError(Throwable th) {
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            hnp.a("AlbumWatchFaceEditPresenter", "[onSubscribe] --> clearMemoryAlbumToWatch");
        }
    }

    public class d implements eli<Boolean> {
        public final /* synthetic */ boolean i;

        public d(boolean z) {
            this.i = z;
        }

        @Override // com.oplus.aiunit.vision.eli
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Boolean bool) throws IOException {
            k50.this.c = this.i;
            Context contextH = k50.this.h();
            if (contextH != null) {
                ((y40) k50.this.i()).L(k50.this.c);
                k50 k50Var = k50.this;
                Pair<String, String> pairB0 = k50Var.b0(contextH, k50Var.d);
                k50 k50Var2 = k50.this;
                k50Var2.m0(k50Var2.c, pairB0);
            }
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onError(Throwable th) {
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            hnp.a("AlbumWatchFaceEditPresenter", "[onSubscribe] --> changeAlbumStyle isTimeUp=" + this.i);
        }
    }

    public class e extends b71<TimeStyleBitmaps> {
        public final /* synthetic */ boolean j;

        public e(boolean z) {
            this.j = z;
        }

        @Override // com.oplus.aiunit.vision.b71
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(TimeStyleBitmaps timeStyleBitmaps) {
            if (k50.this.i() != null) {
                hnp.a("AlbumWatchFaceEditPresenter", "[getWatchFaceImageView] generate a new png ");
                ((y40) k50.this.i()).o0(timeStyleBitmaps.getBitmap(this.j), false);
            }
        }
    }

    public class f extends b71<TimeStyleBitmaps> {
        public f() {
        }

        @Override // com.oplus.aiunit.vision.b71
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(TimeStyleBitmaps timeStyleBitmaps) {
            if (k50.this.i() == null || timeStyleBitmaps == null) {
                return;
            }
            hnp.a("AlbumWatchFaceEditPresenter", "[setTimeStyleBackground] generate a new png  ");
            ((y40) k50.this.i()).q0(timeStyleBitmaps.getUpBitmap(), timeStyleBitmaps.getDownBitmap());
        }
    }

    public class g implements eli<Boolean> {
        public g() {
        }

        @Override // com.oplus.aiunit.vision.eli
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Boolean bool) {
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onError(Throwable th) {
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            hnp.a("AlbumWatchFaceEditPresenter", "[onSubscribe] --> onPhotoNumChanged  mIsTimeUp=" + k50.this.c);
        }
    }

    public k50(Proto.DeviceInfo deviceInfo) {
        this.f = deviceInfo;
    }

    public final void X(boolean z) {
        this.g.d(!z ? 1 : 0, new d(z), true);
    }

    @SuppressLint({"CheckResult"})
    public final void Y() {
        ocd.q(new odd() { // from class: com.oplus.aiunit.vision.c50
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.d0(addVar);
            }
        }).D0(mqh.d()).h0(oc0.b()).b(new a04() { // from class: com.oplus.aiunit.vision.e50
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.e0((Boolean) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.g50
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.f0((Throwable) obj);
            }
        });
    }

    public final void Z() {
        a0(new c());
    }

    public final void a0(eli<Boolean> eliVar) {
        this.g.g(eliVar);
    }

    public final Pair<String, String> b0(Context context, boolean z) {
        if (!z) {
            AlbumItem albumItemJ = AlbumSPUtil.j(context, this.h);
            if (albumItemJ != null) {
                return Pair.create("", albumItemJ.getCoverPath());
            }
            return null;
        }
        List<ImageItem> listH = AlbumSPUtil.h(context, this.h);
        if (listH == null || listH.size() <= 0) {
            return null;
        }
        ImageItem imageItem = listH.get(0);
        return Pair.create(imageItem.mPath, imageItem.mUriPath);
    }

    public final String c0(Pair<String, String> pair) throws IOException {
        String strP = this.d ? this.h.p() : this.h.r();
        String str = strP + "/" + q6b.a((String) pair.first) + ".jpg";
        if (!new File(str).exists()) {
            str = null;
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = jf8.a().getContentResolver().openFileDescriptor(Uri.parse((String) pair.second), "r");
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    try {
                        if (parcelFileDescriptorOpenFileDescriptor.getStatSize() > 0) {
                            String str2 = (String) pair.second;
                            parcelFileDescriptorOpenFileDescriptor.close();
                            return str2;
                        }
                    } finally {
                    }
                } else if (parcelFileDescriptorOpenFileDescriptor == null) {
                    return null;
                }
                parcelFileDescriptorOpenFileDescriptor.close();
                return null;
            } catch (IOException e2) {
                hnp.g("AlbumWatchFaceEditPresenter", "getWatchFaceImagePath: " + e2.getMessage());
            }
        }
        return str;
    }

    public final /* synthetic */ void d0(add addVar) throws Throwable {
        Context contextH = h();
        if (contextH != null) {
            if (bt3.c()) {
                addVar.onNext(Boolean.FALSE);
            } else {
                addVar.onNext(Boolean.valueOf(n30.f(contextH) != null));
            }
        }
    }

    public final /* synthetic */ void e0(Boolean bool) throws Throwable {
        if (bool != null) {
            this.e = bool.booleanValue();
            i().G(this.e ? 0 : 8);
            y();
        }
    }

    public final /* synthetic */ void f0(Throwable th) throws Throwable {
        y();
    }

    public final /* synthetic */ void g0(add addVar) throws Throwable {
        List<ImageItem> listH = AlbumSPUtil.h(jf8.a(), this.h);
        hnp.d("AlbumWatchFaceEditPresenter", "before allWatchFaceAlbum: " + listH);
        if (listH == null || listH.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr = {"_id", "_display_name", "_data"};
        ArrayList<ImageItem> arrayList2 = new ArrayList();
        for (ImageItem imageItem : listH) {
            if (TextUtils.isEmpty(imageItem.mUriPath)) {
                arrayList.add(imageItem.mPath);
                arrayList2.add(imageItem);
            }
        }
        if (arrayList2.isEmpty() || h() == null) {
            return;
        }
        Cursor cursorQuery = h().getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, strArr, "_data like?", (String[]) arrayList.toArray(new String[arrayList.size()]), null);
        while (cursorQuery != null && cursorQuery.moveToNext()) {
            String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_display_name"));
            String string2 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
            long j = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("_id"));
            for (ImageItem imageItem2 : arrayList2) {
                if (imageItem2.mPath.contains(string) || imageItem2.mPath.equals(string2)) {
                    imageItem2.mUriPath = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, j).toString();
                    hnp.d("AlbumWatchFaceEditPresenter", "mUriPath: " + imageItem2.mUriPath);
                }
            }
        }
        if (cursorQuery != null && !cursorQuery.isClosed()) {
            cursorQuery.close();
        }
        hnp.d("AlbumWatchFaceEditPresenter", "after allWatchFaceAlbum: " + listH.toString());
        AlbumSPUtil.m(h(), listH, this.h);
    }

    public final void h0() {
        ocd.q(new odd() { // from class: com.oplus.aiunit.vision.a50
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.g0(addVar);
            }
        }).D0(mqh.d()).c();
    }

    public final void i0(boolean z) {
        this.g.h(z, new b(z));
    }

    @Override // com.oplus.aiunit.vision.qg1
    public void j(Intent intent) {
        this.f = rnp.j().e();
        t51 t51VarG = rnp.j().g(this.f);
        this.j = t51VarG.c();
        this.h = t51VarG.i();
        this.i = this.j.getAlbumWfUnique();
        this.d = AlbumSPUtil.c(jf8.a(), this.h);
        if (bt3.c()) {
            this.g = new a8h(this.f);
        } else {
            this.g = new nnd(this.f);
        }
        h0();
    }

    public final void j0(Context context, Pair<String, String> pair) throws IOException {
        String strL = this.h.l(this.d, true);
        String strL2 = this.h.l(this.d, false);
        File file = new File(strL);
        File file2 = new File(strL2);
        if (!file.exists() || !file2.exists()) {
            e(m4a.d(context, this.d, c0(pair), this.f, this.h), new f());
        } else if (i() != null) {
            hnp.a("AlbumWatchFaceEditPresenter", "[setTimeStyleBackground] set local png " + file.getAbsolutePath());
            i().q0(BitmapFactory.decodeFile(file.getAbsolutePath()), BitmapFactory.decodeFile(file2.getAbsolutePath()));
        }
    }

    @Override // com.oplus.aiunit.vision.qg1
    public void k(Bundle bundle) {
        Y();
    }

    public final void k0(Context context, Pair<String, String> pair, boolean z) throws IOException {
        File file = new File(this.h.l(this.d, z));
        if (!file.exists()) {
            e(m4a.d(context, this.d, c0(pair), this.f, this.h), new e(z));
        } else if (i() != null) {
            hnp.a("AlbumWatchFaceEditPresenter", "[getWatchFaceImageView] set local png " + file.getAbsolutePath());
            i().o0(BitmapFactory.decodeFile(file.getAbsolutePath()), false);
        }
    }

    public final void l0() throws IOException {
        t(AlbumSPUtil.d(this.j));
    }

    public void m0(boolean z, Pair<String, String> pair) throws IOException {
        Context contextH = h();
        if (contextH != null) {
            if (pair == null) {
                n0(contextH, z);
            } else {
                k0(contextH, pair, z);
                j0(contextH, pair);
            }
        }
    }

    public final void n0(Context context, boolean z) {
        int i;
        int i2;
        Proto.ScreenType screenType = this.f.getScreenType();
        if (screenType == Proto.ScreenType.SCREEN_TYPE_OVAL || screenType == Proto.ScreenType.SCREEN_TYPE_SQUARE) {
            i = com.heytap.health.watch0.watchface.R$drawable.watch_face_op_album_rs_default_no_picture_up;
            i2 = com.heytap.health.watch0.watchface.R$drawable.watch_face_op_album_rs_default_no_picture_down;
        } else {
            i = 0;
            i2 = 0;
        }
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), i);
        Bitmap bitmapDecodeResource2 = BitmapFactory.decodeResource(context.getResources(), i2);
        i().o0(z ? bitmapDecodeResource : bitmapDecodeResource2, false);
        i().q0(bitmapDecodeResource, bitmapDecodeResource2);
    }

    @Override // com.oplus.aiunit.vision.w40
    public void p(boolean z) {
        List<BaseWatchFaceBean> listF = rnp.j().f();
        String albumWfUnique = rnp.j().g(this.f).c().getAlbumWfUnique();
        if (bvo.b(albumWfUnique) != null) {
            for (BaseWatchFaceBean baseWatchFaceBean : listF) {
                if (TextUtils.equals(albumWfUnique, baseWatchFaceBean.getWfUnique()) && baseWatchFaceBean.isCurrent()) {
                    i0(z);
                    return;
                }
            }
        }
        if (this.j.checkSelectCount(albumWfUnique)) {
            this.g.d(!this.c ? 1 : 0, new a(z), true);
        } else {
            i().q6(this.j.getMaxCount());
        }
    }

    @Override // com.oplus.aiunit.vision.w40
    public boolean q() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.w40
    public void r() {
        this.g.d(!this.c ? 1 : 0, new g(), false);
    }

    @Override // com.oplus.aiunit.vision.w40
    public void s(boolean z) {
        if (this.j.checkSelectCount(this.i)) {
            X(z);
        } else {
            i().q6(this.j.getMaxCount());
        }
    }

    @Override // com.oplus.aiunit.vision.w40
    public void t(boolean z) throws IOException {
        this.c = z;
        Context contextH = h();
        if (contextH != null) {
            i().L(this.c);
            m0(this.c, b0(contextH, this.d));
        }
    }

    @Override // com.oplus.aiunit.vision.w40
    public void u() throws IOException {
        Context contextH = h();
        if (contextH != null) {
            i().g0(true, this.e);
            List<ImageItem> listH = AlbumSPUtil.h(contextH, this.h);
            hnp.a("AlbumWatchFaceEditPresenter", "[showCustomItemInfo] newImageItems " + listH);
            i().D((listH == null || listH.size() == 0) ? 0 : listH.size());
            t(AlbumSPUtil.d(this.j));
        }
    }

    @Override // com.oplus.aiunit.vision.w40
    public void v() throws IOException {
        Context contextH = h();
        if (contextH != null) {
            i().g0(false, this.e);
            AlbumItem albumItemJ = AlbumSPUtil.j(contextH, this.h);
            if (albumItemJ == null) {
                i().V(null);
                l0();
                return;
            }
            List<AlbumItem> listF = n30.f(contextH);
            if (listF == null || !listF.contains(albumItemJ)) {
                Z();
            } else {
                i().V(albumItemJ.getName());
                l0();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.w40
    public void w() {
        if (!this.j.checkSelectCount(this.i)) {
            i().q6(this.j.getMaxCount());
            return;
        }
        Context contextH = h();
        if (contextH != null) {
            ((Activity) contextH).startActivityForResult(new Intent(contextH, (Class<?>) AlbumWatchFaceMemoryActivity.class), 1);
        }
    }

    @Override // com.oplus.aiunit.vision.w40
    public void x() {
        if (!this.j.checkSelectCount(this.i)) {
            i().q6(this.j.getMaxCount());
            return;
        }
        Context contextH = h();
        if (contextH != null) {
            ((Activity) contextH).startActivityForResult(new Intent(contextH, (Class<?>) AlbumWatchFaceTransmitActivity.class), 1);
        }
    }

    @Override // com.oplus.aiunit.vision.w40
    public void y() throws IOException {
        if (this.d) {
            u();
        } else {
            v();
        }
    }
}
