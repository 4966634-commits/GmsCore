package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.heytap.databaseengine.apiv3.data.Element;
import com.heytap.health.watch.watchface.business.album.bean.AlbumItem;
import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
import com.heytap.health.watch.watchface.business.album.bean.TransmitProcessNotifyBean;
import com.heytap.health.watch.watchface.business.album.utils.AlbumSPUtil;
import java.io.File;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes2.dex */
public class g60 extends y50 {
    public y30 k;
    public List<ImageItem> l;
    public AlbumItem m;
    public int n = -1;

    public class a implements bed<String> {
        public int i;
        public int j = 0;
        public int k = 0;

        public a() {
            this.i = g60.this.l.size();
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(String str) {
            hnp.a("AlbumWatchFaceMemoryPresenter", "[startTransmitImages] onNext ... " + str);
            this.j = this.j + 1;
            int i = this.k + 1;
            this.k = i;
            if (i == 1) {
                g60 g60Var = g60.this;
                g60Var.J(str, g60Var.m);
            }
            geh.a().b(new TransmitProcessNotifyBean(1, this.i, this.k, true));
            g60.this.I(str);
            if (this.j == this.i) {
                g60.this.G(true);
                g60.this.H(this.i, this.k);
            }
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            this.j++;
            hnp.a("AlbumWatchFaceMemoryPresenter", "[addFiles] onError ... " + th.getMessage());
            if (this.j == this.i) {
                g60.this.G(this.k != 0);
                g60.this.H(this.i, this.k);
            }
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        }
    }

    public final void B(int i) {
        if (j() != null) {
            j().y(i != this.n);
        }
    }

    public final void C(String str) {
        File[] fileArrListFiles;
        String strL = hto.k().l();
        File file = new File(strL);
        if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                String strB = p6b.b(str);
                if (strB != null) {
                    if (!file2.getAbsolutePath().equals(strL + "/" + strB + ".jpg")) {
                        hnp.a("AlbumWatchFaceMemoryPresenter", str + " delete result = " + file2.delete());
                    }
                }
            }
        }
    }

    public final /* synthetic */ void D(Context context, add addVar) throws Throwable {
        this.m = AlbumSPUtil.p(context);
        List<AlbumItem> listI = o30.i(context);
        hnp.a("AlbumWatchFaceMemoryPresenter", "initData " + listI);
        if (listI != null) {
            this.n = listI.indexOf(this.m);
        }
        addVar.onNext(listI);
        addVar.onComplete();
    }

    public final /* synthetic */ void E(List list) throws Throwable {
        j().z(list, this.n);
    }

    public final /* synthetic */ void F() {
        j().h();
    }

    public final void G(boolean z) {
        if (i() != null) {
            ((Activity) i()).runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.e60
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.F();
                }
            });
        }
        il0.e(z ? com.heytap.health.watch.watchface.R$string.watch_face_album_sync_success : com.heytap.health.watch.watchface.R$string.watch_face_album_sync_all_failed);
    }

    public final void H(int i, int i2) {
        HashMap map = new HashMap();
        map.put(Element.ELEMENT_NAME_TOTAL, String.valueOf(i));
        map.put("successNum", String.valueOf(i2));
        dxg.g("660412", map);
    }

    public final void I(String str) {
        ImageItem imageItem = new ImageItem();
        imageItem.mUriPath = str;
        AlbumSPUtil.c(jf8.a(), imageItem);
    }

    public final void J(String str, AlbumItem albumItem) {
        C(str);
        Context contextA = jf8.a();
        d20.l().i(false);
        AlbumSPUtil.f(contextA);
        AlbumSPUtil.A(contextA, albumItem);
        AlbumSPUtil.z(contextA, System.currentTimeMillis());
    }

    @Override // com.oplus.aiunit.vision.rg1
    public void k(Intent intent) {
    }

    @Override // com.oplus.aiunit.vision.rg1
    public void l(Bundle bundle) {
        this.k = new y30();
        final Context contextI = i();
        if (contextI != null) {
            ocd.q(new odd() { // from class: com.oplus.aiunit.vision.c60
                @Override // com.oplus.aiunit.vision.odd
                public final void a(add addVar) throws Throwable {
                    this.a.D(contextI, addVar);
                }
            }).D0(mqh.d()).h0(oc0.b()).d(new a04() { // from class: com.oplus.aiunit.vision.d60
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) throws Throwable {
                    this.i.E((List) obj);
                }
            });
        }
    }

    @Override // com.oplus.aiunit.vision.y50
    public void q(int i, AlbumItem albumItem) {
        this.m = albumItem;
        hnp.a("AlbumWatchFaceMemoryPresenter", "[onSelectImages] albumItem " + albumItem);
        B(i);
        Context contextI = i();
        if (contextI != null) {
            this.l = o30.c(contextI, AlbumSPUtil.n(contextI), albumItem.getKey(), 10);
        }
    }

    @Override // com.oplus.aiunit.vision.y50
    public void r() {
        hnp.a("AlbumWatchFaceMemoryPresenter", "[startTransmitImages]  ...album name " + this.m.getName());
        List<ImageItem> list = this.l;
        if (list == null || list.size() == 0) {
            return;
        }
        if (j() != null) {
            j().l();
        }
        this.k.e(this.l, new a());
    }
}
