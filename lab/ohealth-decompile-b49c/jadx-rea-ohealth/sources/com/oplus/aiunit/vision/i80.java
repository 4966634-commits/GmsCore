package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.heytap.databaseengine.apiv3.data.Element;
import com.heytap.health.watch.watchface.business.album.bean.ImageFolder;
import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
import com.heytap.health.watch.watchface.business.album.bean.TransmitProcessNotifyBean;
import com.heytap.health.watch.watchface.business.album.business.select.AlbumWatchFaceSelectActivity;
import com.heytap.health.watch.watchface.business.album.photo.AlbumImageSource;
import com.heytap.health.watch.watchface.business.album.utils.AlbumSPUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class i80 extends u70 implements AlbumImageSource.b {
    public y30 k;
    public io.reactivex.rxjava3.disposables.a l;

    public class a implements bed<String> {
        public int i = 0;
        public int j = 0;
        public final /* synthetic */ int k;

        public a(int i) {
            this.k = i;
        }

        public final /* synthetic */ void b(int i, String str) {
            ((w70) i80.this.j()).k(true);
            ((w70) i80.this.j()).I(this.j, i);
            ((w70) i80.this.j()).d4(str);
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onNext(final String str) throws Resources.NotFoundException {
            f2b.c("AlbumWatchFaceTransmitPresenter", "[addFiles] onNext ... " + str);
            this.i = this.i + 1;
            int i = this.j + 1;
            this.j = i;
            i80.this.P(i, str, this.k);
            if (i80.this.i() != null) {
                Activity activity = (Activity) i80.this.i();
                final int i2 = this.k;
                activity.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.g80
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.i.b(i2, str);
                    }
                });
            }
            i80 i80Var = i80.this;
            int i3 = this.j;
            int i4 = this.i;
            i80Var.N(i3, i4 == this.k, i4, com.heytap.health.watch.watchface.R$string.watch_face_album_sync_success, com.heytap.health.watch.watchface.R$string.watch_face_album_sync_all_failed, com.heytap.health.watch.watchface.R$plurals.watch_face_album_sync_failed_format);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            f2b.c("AlbumWatchFaceTransmitPresenter", "[addFiles] onComplete ... ");
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) throws Resources.NotFoundException {
            this.i++;
            f2b.c("AlbumWatchFaceTransmitPresenter", "[addFiles] onError ... " + th.getMessage());
            i80 i80Var = i80.this;
            int i = this.j;
            int i2 = this.i;
            i80Var.N(i, i2 == this.k, i2, com.heytap.health.watch.watchface.R$string.watch_face_album_sync_success, com.heytap.health.watch.watchface.R$string.watch_face_album_sync_all_failed, com.heytap.health.watch.watchface.R$plurals.watch_face_album_sync_failed_format);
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

        public final /* synthetic */ void b(List list) {
            if (i80.this.j() != null) {
                ((w70) i80.this.j()).t(list);
            }
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onNext(String str) {
            i80.this.J(this.i, this.j);
            d20.l().i(true);
            AlbumSPUtil.h(jf8.a(), this.i);
            if (i80.this.j() != null) {
                ((w70) i80.this.j()).k(true);
            }
            geh.a().b(new TransmitProcessNotifyBean(0, 1, 1));
            if (i80.this.i() != null) {
                Activity activity = (Activity) i80.this.i();
                final List list = this.i;
                activity.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.k80
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.i.b(list);
                    }
                });
            }
            HashMap map = new HashMap();
            map.put(Element.ELEMENT_NAME_TOTAL, String.valueOf(this.i.size()));
            dxg.g("660409", map);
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

    /* JADX INFO: Access modifiers changed from: private */
    public void J(List<ImageItem> list, boolean z) {
        File[] fileArrListFiles;
        String strJ = hto.k().j();
        if (!z) {
            Iterator<ImageItem> it = list.iterator();
            while (it.hasNext()) {
                File file = new File(strJ + "/" + p6b.b(it.next().mUriPath) + ".jpg");
                if (file.exists()) {
                    file.delete();
                }
            }
            return;
        }
        File file2 = new File(strJ);
        if (file2.exists() && file2.isDirectory() && (fileArrListFiles = file2.listFiles()) != null) {
            for (File file3 : fileArrListFiles) {
                f2b.c("AlbumWatchFaceTransmitPresenter", file3.getAbsolutePath() + " delete result = " + file3.delete());
            }
        }
    }

    private List<String> K(List<ImageItem> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<ImageItem> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(p6b.b(it.next().mUriPath));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N(int i, boolean z, int i2, int i3, int i4, int i5) throws Resources.NotFoundException {
        String quantityString;
        if (z) {
            if (i() != null) {
                ((Activity) i()).runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.e80
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.i.M();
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
            il0.f(quantityString);
            O(i, i2);
        }
    }

    private void O(int i, int i2) {
        HashMap map = new HashMap();
        map.put(Element.ELEMENT_NAME_TOTAL, String.valueOf(i));
        map.put("successNum", String.valueOf(i2));
        dxg.g("660405", map);
    }

    private void Q() {
        w70 w70VarJ = j();
        if (w70VarJ != null) {
            w70VarJ.l();
        }
    }

    public final /* synthetic */ void L(int i) {
        j().I(0, i);
    }

    public final /* synthetic */ void M() {
        j().h();
    }

    public final void P(int i, String str, int i2) {
        Context contextA = jf8.a();
        ImageItem imageItem = new ImageItem();
        imageItem.mUriPath = str;
        int iA = AlbumSPUtil.a(contextA, imageItem);
        if (i == 1) {
            d20.l().i(true);
        }
        geh.a().b(new TransmitProcessNotifyBean(0, i2, iA));
    }

    @Override // com.heytap.health.watch.watchface.business.album.photo.AlbumImageSource.b
    public void b(List<ImageFolder> list) {
        Context contextI = i();
        if (contextI != null) {
            if (list == null || list.size() <= 0) {
                iin.e(contextI.getString(com.heytap.health.watch.watchface.R$string.watch_face_album_no_photo_add));
                return;
            }
            a3a.g().d();
            ((Activity) contextI).startActivityForResult(new Intent(contextI, (Class<?>) AlbumWatchFaceSelectActivity.class), 1);
        }
    }

    @Override // com.oplus.aiunit.vision.rg1
    public void k(Intent intent) {
    }

    @Override // com.oplus.aiunit.vision.rg1
    public void l(Bundle bundle) {
        this.k = new y30();
    }

    @Override // com.oplus.aiunit.vision.u70
    public void q(List<ImageItem> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        final int size = list.size();
        Q();
        if (i() != null) {
            ((Activity) i()).runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.c80
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.L(size);
                }
            });
        }
        this.l = this.k.c(list, new a(size));
    }

    @Override // com.oplus.aiunit.vision.u70
    public void r(List<ImageItem> list, boolean z) {
        this.k.g(K(list), z, new b(list, z), true);
    }

    @Override // com.oplus.aiunit.vision.u70
    public void s() {
        Context contextI = i();
        if (contextI != null) {
            new AlbumImageSource((FragmentActivity) contextI, this);
        }
    }
}
