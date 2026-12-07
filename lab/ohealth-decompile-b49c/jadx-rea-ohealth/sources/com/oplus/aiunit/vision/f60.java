package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Pair;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch0.watchface.business.album.bean.AlbumItem;
import com.heytap.health.watch0.watchface.business.album.bean.ImageItem;
import com.heytap.health.watch0.watchface.business.album.bean.TransmitProcessNotifyBean;
import com.heytap.health.watch0.watchface.business.album.utils.AlbumSPUtil;
import java.io.File;
import java.util.List;

/* loaded from: classes2.dex */
public class f60 extends x50 {
    public x30 c;
    public List<ImageItem> d;
    public AlbumItem e;
    public int f = -1;
    public e41 g;
    public vfl h;

    public class a implements bed<Pair<String, String>> {
        public int i;
        public int j = 0;
        public int k = 0;

        public a() {
            this.i = f60.this.d.size();
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(Pair<String, String> pair) {
            hnp.a("AlbumWatchFaceMemoryPresenter", "[startTransmitImages] onNext ... " + pair);
            this.j = this.j + 1;
            int i = this.k + 1;
            this.k = i;
            if (i == 1) {
                f60 f60Var = f60.this;
                f60Var.E(pair, f60Var.e);
            }
            ieh.a().b(new TransmitProcessNotifyBean(1, this.i, this.k, true));
            f60.this.D(pair);
            if (this.j == this.i) {
                f60.this.B(true);
                f60.this.C();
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
                f60.this.B(this.k != 0);
                f60.this.C();
            }
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        }
    }

    public final /* synthetic */ void A() {
        i().h();
    }

    public final void B(boolean z) {
        if (h() != null) {
            ((Activity) h()).runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.b60
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.A();
                }
            });
        }
        hl0.e(z ? com.heytap.health.watch0.watchface.R$string.watch_face_album_sync_success : com.heytap.health.watch0.watchface.R$string.watch_face_album_sync_all_failed);
    }

    public final void C() {
    }

    public final void D(Pair<String, String> pair) {
        ImageItem imageItem = new ImageItem();
        imageItem.mPath = (String) pair.first;
        imageItem.mUriPath = (String) pair.second;
        AlbumSPUtil.b(jf8.a(), imageItem, this.h);
    }

    public final void E(Pair<String, String> pair, AlbumItem albumItem) {
        z((String) pair.first);
        Context contextA = jf8.a();
        this.g.e(false);
        AlbumSPUtil.e(contextA, this.h);
        AlbumSPUtil.p(contextA, albumItem, this.h);
        AlbumSPUtil.o(contextA, System.currentTimeMillis(), this.h);
    }

    @Override // com.oplus.aiunit.vision.qg1
    public void j(Intent intent) {
        Proto.DeviceInfo deviceInfoE = rnp.j().e();
        this.h = rnp.j().g(deviceInfoE).i();
        if (bt3.c()) {
            this.g = new a8h(deviceInfoE);
        } else {
            this.g = new nnd(deviceInfoE);
        }
        this.c = new x30(deviceInfoE);
    }

    @Override // com.oplus.aiunit.vision.qg1
    public void k(Bundle bundle) {
        Context contextH = h();
        if (contextH != null) {
            this.e = AlbumSPUtil.j(contextH, this.h);
            List<AlbumItem> listF = n30.f(contextH);
            hnp.a("AlbumWatchFaceMemoryPresenter", "initData " + listF);
            if (listF != null) {
                this.f = listF.indexOf(this.e);
            }
            i().z(listF, this.f);
        }
    }

    @Override // com.oplus.aiunit.vision.x50
    public void p(int i, AlbumItem albumItem) {
        this.e = albumItem;
        hnp.a("AlbumWatchFaceMemoryPresenter", "[onSelectImages] albumItem " + albumItem);
        y(i);
        Context contextH = h();
        if (contextH != null) {
            this.d = n30.c(contextH, AlbumSPUtil.i(contextH, this.h), albumItem.getKey(), 10);
        }
    }

    @Override // com.oplus.aiunit.vision.x50
    public void q() {
        hnp.a("AlbumWatchFaceMemoryPresenter", "[startTransmitImages]  ...album name " + this.e.getName());
        List<ImageItem> list = this.d;
        if (list == null || list.size() == 0) {
            return;
        }
        if (i() != null) {
            i().l();
        }
        this.c.f(this.d, new a());
    }

    public final void y(int i) {
        if (i() != null) {
            i().y(i != this.f);
        }
    }

    public final void z(String str) {
        File[] fileArrListFiles;
        String strR = this.h.r();
        File file = new File(strR);
        if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                String strA = q6b.a(str);
                if (strA != null) {
                    if (!file2.getAbsolutePath().equals(strR + "/" + strA + ".jpg")) {
                        hnp.a("AlbumWatchFaceMemoryPresenter", str + " delete result = " + file2.delete());
                    }
                }
            }
        }
    }
}
