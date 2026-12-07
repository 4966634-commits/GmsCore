package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.Pair;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch0.watchface.business.album.bean.ImageItem;
import com.heytap.health.watch0.watchface.business.album.bean.TransmitProcessNotifyBean;
import com.heytap.health.watch0.watchface.business.album.business.select.AlbumWatchFaceSelectActivity;
import com.heytap.health.watch0.watchface.business.album.photo.AlbumImageSource;
import com.heytap.health.watch0.watchface.business.album.utils.AlbumSPUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class h80 extends t70 {
    public io.reactivex.rxjava3.disposables.a c;
    public x30 d;
    public e41 e;
    public vfl f;

    public class a implements bed<Pair<String, String>> {
        public int i = 0;
        public int j = 0;
        public final /* synthetic */ int k;

        public a(int i) {
            this.k = i;
        }

        public final /* synthetic */ void b(int i, Pair pair) {
            ((v70) h80.this.i()).k(true);
            ((v70) h80.this.i()).I(this.j, i);
            ((v70) h80.this.i()).C6(pair);
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onNext(final Pair<String, String> pair) throws Resources.NotFoundException {
            hnp.a("AlbumWatchFaceTransmitPresenter", "[addFiles] onNext ... " + pair);
            this.i = this.i + 1;
            int i = this.j + 1;
            this.j = i;
            h80.this.Q(i, pair, this.k);
            if (h80.this.h() != null) {
                Activity activity = (Activity) h80.this.h();
                final int i2 = this.k;
                activity.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.f80
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.i.b(i2, pair);
                    }
                });
            }
            h80 h80Var = h80.this;
            int i3 = this.j;
            int i4 = this.i;
            h80Var.O(i3, i4 == this.k, i4, com.heytap.health.watch0.watchface.R$string.watch_face_album_sync_success, com.heytap.health.watch0.watchface.R$string.watch_face_album_sync_all_failed, com.heytap.health.watch0.watchface.R$plurals.watch_face_album_sync_failed_format);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            hnp.a("AlbumWatchFaceTransmitPresenter", "[addFiles] onComplete ... ");
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) throws Resources.NotFoundException {
            this.i++;
            hnp.a("AlbumWatchFaceTransmitPresenter", "[addFiles] onError ... " + th.getMessage());
            h80 h80Var = h80.this;
            int i = this.j;
            int i2 = this.i;
            h80Var.O(i, i2 == this.k, i2, com.heytap.health.watch0.watchface.R$string.watch_face_album_sync_success, com.heytap.health.watch0.watchface.R$string.watch_face_album_sync_all_failed, com.heytap.health.watch0.watchface.R$plurals.watch_face_album_sync_failed_format);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        }
    }

    public class b implements bed<String> {
        public final /* synthetic */ List i;
        public final /* synthetic */ boolean j;

        public b(List list, boolean z) {
            this.i = list;
            this.j = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(List list) {
            if (h80.this.i() != null) {
                ((v70) h80.this.i()).t(list);
            }
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onNext(String str) {
            h80.this.K(this.i, this.j);
            h80.this.e.e(true);
            AlbumSPUtil.f(jf8.a(), this.i, h80.this.f);
            if (h80.this.i() != null) {
                ((v70) h80.this.i()).k(true);
            }
            ieh.a().b(new TransmitProcessNotifyBean(0, 1, 1));
            if (h80.this.h() != null) {
                Activity activity = (Activity) h80.this.h();
                final List list = this.i;
                activity.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.j80
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.i.b(list);
                    }
                });
            }
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        }
    }

    private void P() {
    }

    public final void K(List<ImageItem> list, boolean z) {
        File[] fileArrListFiles;
        String strP = this.f.p();
        if (!z) {
            Iterator<ImageItem> it = list.iterator();
            while (it.hasNext()) {
                File file = new File(strP + "/" + q6b.a(it.next().mPath) + ".jpg");
                if (file.exists()) {
                    file.delete();
                }
            }
            return;
        }
        File file2 = new File(strP);
        if (file2.exists() && file2.isDirectory() && (fileArrListFiles = file2.listFiles()) != null) {
            for (File file3 : fileArrListFiles) {
                hnp.a("AlbumWatchFaceTransmitPresenter", file3.getAbsolutePath() + " delete result = " + file3.delete());
            }
        }
    }

    public final List<String> L(List<ImageItem> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<ImageItem> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(q6b.a(it.next().mPath));
        }
        return arrayList;
    }

    public final /* synthetic */ void M(int i) {
        i().I(0, i);
    }

    public final /* synthetic */ void N() {
        i().h();
    }

    public final void O(int i, boolean z, int i2, int i3, int i4, int i5) throws Resources.NotFoundException {
        String quantityString;
        if (z) {
            d3a.e().b();
            if (h() != null) {
                ((Activity) h()).runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.d80
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.i.N();
                    }
                });
            }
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
            hl0.f(quantityString);
            P();
        }
    }

    public final void Q(int i, Pair<String, String> pair, int i2) {
        Context contextA = jf8.a();
        ImageItem imageItem = new ImageItem();
        imageItem.mPath = (String) pair.first;
        imageItem.mUriPath = (String) pair.second;
        int iA = AlbumSPUtil.a(contextA, imageItem, this.f);
        if (i == 1) {
            this.e.e(true);
        }
        ieh.a().b(new TransmitProcessNotifyBean(0, i2, iA));
    }

    public final void R() {
        v70 v70VarI = i();
        if (v70VarI != null) {
            v70VarI.l();
        }
    }

    @Override // com.oplus.aiunit.vision.qg1
    public void j(Intent intent) {
        Proto.DeviceInfo deviceInfoE = rnp.j().e();
        this.f = rnp.j().g(deviceInfoE).i();
        this.d = new x30(deviceInfoE);
        if (bt3.c()) {
            this.e = new a8h(deviceInfoE);
        } else {
            this.e = new nnd(deviceInfoE);
        }
    }

    @Override // com.oplus.aiunit.vision.qg1
    public void k(Bundle bundle) {
    }

    @Override // com.oplus.aiunit.vision.t70
    public void p(List<ImageItem> list) {
        if (list == null || list.size() == 0) {
            d3a.e().b();
            return;
        }
        final int size = list.size();
        R();
        if (h() != null) {
            ((Activity) h()).runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.b80
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.M(size);
                }
            });
        }
        this.c = this.d.d(list, new a(size));
    }

    @Override // com.oplus.aiunit.vision.t70
    public void q(List<ImageItem> list, boolean z) {
        this.d.j(L(list), z, new b(list, z), true);
    }

    @Override // com.oplus.aiunit.vision.t70
    public void r() {
        Context contextH = h();
        if (contextH != null) {
            if (!AlbumImageSource.e(contextH)) {
                iin.e(contextH.getString(com.heytap.health.watch0.watchface.R$string.watch_face_album_no_photo_add));
                return;
            }
            d3a.e().c();
            ((Activity) contextH).startActivityForResult(new Intent(contextH, (Class<?>) AlbumWatchFaceSelectActivity.class), 1);
        }
    }
}
