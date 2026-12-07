package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.health.watch.watchface.business.album.bean.AlbumItem;
import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
import com.heytap.health.watch.watchface.business.album.bean.TimeStyleBitmaps;
import com.heytap.health.watch.watchface.business.album.business.memory.AlbumWatchFaceMemoryActivity;
import com.heytap.health.watch.watchface.business.album.business.transmit.AlbumWatchFaceTransmitActivity;
import com.heytap.health.watch.watchface.business.album.utils.AlbumSPUtil;
import com.heytap.health.watch.watchface.datamanager.common.ConfigHolder;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class l50 extends x40 {
    public boolean k;
    public boolean l = true;
    public boolean m = false;

    public class a implements eli<Boolean> {
        public final /* synthetic */ boolean i;

        public a(boolean z) {
            this.i = z;
        }

        @Override // com.oplus.aiunit.vision.eli
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Boolean bool) throws NumberFormatException {
            if (l50.this.j() != null) {
                l50.this.l = this.i;
                if (l50.this.j() != null) {
                    ((z40) l50.this.j()).g0(l50.this.l, l50.this.m);
                }
                if (l50.this.l) {
                    l50.this.v();
                    AlbumSPUtil.r(jf8.a(), ConfigHolder.CUSTOM_ALBUM);
                } else {
                    l50.this.w();
                    AlbumSPUtil.r(jf8.a(), "");
                }
            }
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onError(Throwable th) {
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            f2b.c("AlbumWatchFaceEditPresenter", "[onSubscribe] --> sendMessageReplace isCustomAlbum=" + this.i);
        }
    }

    public class b implements eli {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onError(Throwable th) {
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            f2b.c("AlbumWatchFaceEditPresenter", "[onSubscribe] --> clearMemoryAlbumToWatch");
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSuccess(Object obj) {
            Context contextI = l50.this.i();
            if (contextI != null) {
                ((z40) l50.this.j()).V(null);
                AlbumSPUtil.A(contextI, null);
                AlbumSPUtil.f(contextI);
                l50.this.j0();
            }
        }
    }

    public class c implements eli<Boolean> {
        public final /* synthetic */ boolean i;

        public c(boolean z) {
            this.i = z;
        }

        @Override // com.oplus.aiunit.vision.eli
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Boolean bool) {
            l50.this.k = this.i;
            Context contextI = l50.this.i();
            if (contextI != null) {
                ((z40) l50.this.j()).L(l50.this.k);
                l50 l50Var = l50.this;
                String strA0 = l50Var.a0(contextI, l50Var.l);
                l50 l50Var2 = l50.this;
                l50Var2.k0(l50Var2.k, strA0);
            }
            dxg.f("660401");
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onError(Throwable th) {
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            f2b.c("AlbumWatchFaceEditPresenter", "[onSubscribe] --> changeAlbumStyle isTimeUp=" + this.i);
        }
    }

    public class d extends c71<TimeStyleBitmaps> {
        public final /* synthetic */ boolean j;

        public d(boolean z) {
            this.j = z;
        }

        @Override // com.oplus.aiunit.vision.c71
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(TimeStyleBitmaps timeStyleBitmaps) {
            if (l50.this.j() != null) {
                f2b.c("AlbumWatchFaceEditPresenter", "[setWatchFaceImage] generate a new png ");
                ((z40) l50.this.j()).o0(timeStyleBitmaps.getBitmap(this.j), false);
            }
        }
    }

    public class e extends c71<TimeStyleBitmaps> {
        public e() {
        }

        @Override // com.oplus.aiunit.vision.c71
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(TimeStyleBitmaps timeStyleBitmaps) {
            if (l50.this.j() == null || timeStyleBitmaps == null) {
                return;
            }
            f2b.c("AlbumWatchFaceEditPresenter", "[setTimeStyleBackground] generate a new png  ");
            ((z40) l50.this.j()).q0(timeStyleBitmaps.getUpBitmap(), timeStyleBitmaps.getDownBitmap());
        }
    }

    public class f implements eli<Boolean> {
        public f() {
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
            f2b.c("AlbumWatchFaceEditPresenter", "[onSubscribe] --> onPhotoNumChanged  mIsTimeUp=" + l50.this.k);
        }
    }

    public final void W(boolean z) {
        d20.l().h(!z ? 1 : 0, new c(z), true);
    }

    @SuppressLint({"CheckResult"})
    public final void X() {
        ocd.q(new odd() { // from class: com.oplus.aiunit.vision.b50
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.b0(addVar);
            }
        }).D0(mqh.d()).h0(oc0.b()).b(new a04() { // from class: com.oplus.aiunit.vision.d50
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.c0((Boolean) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.f50
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.d0((Throwable) obj);
            }
        });
    }

    public final void Y() {
        Z(new b());
    }

    public final void Z(eli eliVar) {
        d20.l().k(eliVar);
    }

    public final String a0(Context context, boolean z) {
        if (!z) {
            AlbumItem albumItemP = AlbumSPUtil.p(context);
            if (albumItemP != null) {
                return albumItemP.getCoverUriPath();
            }
            return null;
        }
        List<ImageItem> listL = AlbumSPUtil.l(context);
        if (listL == null || listL.size() <= 0) {
            return null;
        }
        return listL.get(0).mUriPath;
    }

    public final /* synthetic */ void b0(add addVar) throws Throwable {
        Context contextI = i();
        if (contextI != null) {
            addVar.onNext(Boolean.valueOf(o30.h(contextI) != null));
        }
    }

    public final /* synthetic */ void c0(Boolean bool) throws Throwable {
        if (bool != null) {
            this.m = bool.booleanValue();
            j().G(this.m ? 0 : 8);
            z();
        }
    }

    public final /* synthetic */ void d0(Throwable th) throws Throwable {
        z();
    }

    public final /* synthetic */ void e0(add addVar) throws Throwable {
        List<ImageItem> listL = AlbumSPUtil.l(jf8.a());
        f2b.o("AlbumWatchFaceEditPresenter", "before allWatchFaceAlbum: " + listL);
        if (listL == null || listL.isEmpty()) {
            return;
        }
        ArrayList<String> arrayList = new ArrayList();
        String[] strArr = {"_id", "_display_name", "_data"};
        ArrayList<ImageItem> arrayList2 = new ArrayList();
        for (ImageItem imageItem : listL) {
            if (TextUtils.isEmpty(imageItem.mUriPath)) {
                arrayList.add(imageItem.mPath);
                arrayList2.add(imageItem);
            }
        }
        if (!arrayList2.isEmpty() && arrayList.size() > 0) {
            StringBuilder sb = new StringBuilder();
            for (String str : arrayList) {
                f2b.o("AlbumWatchFaceEditPresenter", "selection: " + str);
                if (!TextUtils.isEmpty(str)) {
                    if (sb.toString().length() > 0) {
                        sb.append(" or ");
                    }
                    sb.append("_data");
                    sb.append(zzfjs.zzaO);
                    sb.append(str);
                }
            }
            Cursor cursorQuery = i().getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, strArr, sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]), null);
            while (cursorQuery != null && cursorQuery.moveToNext()) {
                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_display_name"));
                String string2 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                long j = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("_id"));
                for (ImageItem imageItem2 : arrayList2) {
                    if (imageItem2.mPath.contains(string) || imageItem2.mPath.equals(string2)) {
                        imageItem2.mUriPath = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, j).toString();
                        f2b.o("AlbumWatchFaceEditPresenter", "mUriPath: " + imageItem2.mUriPath);
                    }
                }
            }
            if (cursorQuery != null && !cursorQuery.isClosed()) {
                cursorQuery.close();
            }
            f2b.o("AlbumWatchFaceEditPresenter", "after allWatchFaceAlbum: " + listL.toString());
            AlbumSPUtil.v(i(), listL);
        }
    }

    public final void f0() {
        ocd.q(new odd() { // from class: com.oplus.aiunit.vision.h50
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.e0(addVar);
            }
        }).D0(mqh.d()).c();
    }

    public final void g0(boolean z) {
        d20.l().q(z, new a(z));
    }

    public final void h0(Context context, String str) {
        hto htoVarK = hto.k();
        String strF = htoVarK.f(false, this.l, true);
        String strF2 = htoVarK.f(false, this.l, false);
        File file = new File(strF);
        File file2 = new File(strF2);
        if (!file.exists() || !file2.exists()) {
            f(l4a.l(context, this.l, str), new e());
            return;
        }
        if (j() != null) {
            f2b.c("AlbumWatchFaceEditPresenter", "[setTimeStyleBackground] set local png " + file.getAbsolutePath());
            j().q0(BitmapFactory.decodeFile(file.getAbsolutePath()), BitmapFactory.decodeFile(file2.getAbsolutePath()));
        }
    }

    public final void i0(Context context, String str, boolean z) {
        f(l4a.j(context, this.l, str), new d(z));
    }

    public final void j0() {
        u(AlbumSPUtil.e());
    }

    @Override // com.oplus.aiunit.vision.rg1
    public void k(Intent intent) {
    }

    public void k0(boolean z, String str) {
        Context contextI = i();
        if (contextI != null) {
            if (str == null) {
                l0(contextI, z);
            } else {
                i0(contextI, str, z);
                h0(contextI, str);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.rg1
    public void l(Bundle bundle) {
        this.l = AlbumSPUtil.d(jf8.a());
        X();
        f0();
    }

    public final void l0(Context context, boolean z) {
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), com.heytap.health.watch.watchface.R$drawable.watch_face_album_default_no_picture_up);
        Bitmap bitmapDecodeResource2 = BitmapFactory.decodeResource(context.getResources(), com.heytap.health.watch.watchface.R$drawable.watch_face_album_default_no_picture_down);
        j().o0(z ? bitmapDecodeResource : bitmapDecodeResource2, false);
        j().q0(in1.E(bitmapDecodeResource, 18.41f), in1.E(bitmapDecodeResource2, 18.41f));
    }

    @Override // com.oplus.aiunit.vision.x40
    public void q(boolean z) {
        g0(z);
        dxg.f(z ? "660413" : "660410");
    }

    @Override // com.oplus.aiunit.vision.x40
    public boolean r() {
        return this.l;
    }

    @Override // com.oplus.aiunit.vision.x40
    public void s() {
        d20.l().h(!this.k ? 1 : 0, new f(), false);
    }

    @Override // com.oplus.aiunit.vision.x40
    public void t(boolean z) {
        W(z);
    }

    @Override // com.oplus.aiunit.vision.x40
    public void u(boolean z) {
        this.k = z;
        Context contextI = i();
        if (contextI != null) {
            j().L(this.k);
            k0(this.k, a0(contextI, this.l));
        }
    }

    @Override // com.oplus.aiunit.vision.x40
    public void v() {
        Context contextI = i();
        if (contextI != null) {
            j().g0(true, this.m);
            List<ImageItem> listL = AlbumSPUtil.l(contextI);
            f2b.c("AlbumWatchFaceEditPresenter", "[showCustomItemInfo] newImageItems " + listL);
            j().D((listL == null || listL.size() == 0) ? 0 : listL.size());
            u(AlbumSPUtil.e());
        }
    }

    @Override // com.oplus.aiunit.vision.x40
    public void w() throws NumberFormatException {
        Context contextI = i();
        if (contextI != null) {
            j().g0(false, this.m);
            AlbumItem albumItemP = AlbumSPUtil.p(contextI);
            if (albumItemP == null) {
                j().V(null);
                j0();
                return;
            }
            List<AlbumItem> listH = o30.h(contextI);
            if (listH == null || !listH.contains(albumItemP)) {
                Y();
            } else {
                j().V(albumItemP.getName());
                j0();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.x40
    public void x() {
        Context contextI = i();
        if (contextI != null) {
            ((Activity) contextI).startActivityForResult(new Intent(contextI, (Class<?>) AlbumWatchFaceMemoryActivity.class), 1);
        }
        dxg.f("660411");
    }

    @Override // com.oplus.aiunit.vision.x40
    public void y() {
        Context contextI = i();
        if (contextI != null) {
            ((Activity) contextI).startActivityForResult(new Intent(contextI, (Class<?>) AlbumWatchFaceTransmitActivity.class), 1);
        }
        dxg.f("660402");
    }

    @Override // com.oplus.aiunit.vision.x40
    public void z() throws NumberFormatException {
        if (this.l) {
            v();
        } else {
            w();
        }
    }
}
