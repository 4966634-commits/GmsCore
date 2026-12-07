package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
import com.heytap.health.watch.watchface.business.album.utils.AlbumSPUtil;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.WidgetsEditActivity;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch.watchface.datamanager.common.ConfigHolder;
import com.heytap.health.watch.watchface.proto.Proto;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class c10 extends x00 {
    public t30 m;
    public f41 n;
    public ufl o;
    public ConfigHolder p;
    public int q;
    public ImageItem r;

    public class a implements bed<String> {
        public final /* synthetic */ List i;
        public final /* synthetic */ boolean j;
        public final /* synthetic */ List k;

        public a(List list, boolean z, List list2) {
            this.i = list;
            this.j = z;
            this.k = list2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(List list) {
            if (c10.this.j() != null) {
                ((y00) c10.this.j()).t(list);
                ((y00) c10.this.j()).onBackPressed();
            }
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onNext(String str) {
            c10.this.I(this.i, this.j);
            c10.this.n.c(true);
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                String strF = c10.this.o.f(true, ((String) it.next()) + ".jpg");
                lp7.j(strF);
                hnp.a("AlbumEditPresenter", "[delFiles] delete img path " + strF);
            }
            AlbumSPUtil.i(jf8.a(), this.i, c10.this.o);
            c10.this.H(this.i.contains(c10.this.r) | this.j);
            if (bt.j().b(WidgetsEditActivity.class)) {
                b40.a.e(this.i);
            }
            if (c10.this.j() != null) {
                ((y00) c10.this.j()).k(true);
                ((y00) c10.this.j()).N4();
                Activity activity = (Activity) c10.this.i();
                final List list = this.i;
                activity.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.b10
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

    public final void H(boolean z) {
        ConfigHolder configHolder;
        BaseWatchFaceBean baseWatchFaceBeanB;
        if (!z || (configHolder = this.p) == null || (baseWatchFaceBeanB = nto.b(configHolder.getAlbumWfUnique())) == null) {
            return;
        }
        geh.a().b(new li5(baseWatchFaceBeanB.getCurrentStyleIndex()));
    }

    public final void I(List<ImageItem> list, boolean z) {
        File[] fileArrListFiles;
        String strM = this.o.m();
        if (!z) {
            Iterator<ImageItem> it = list.iterator();
            while (it.hasNext()) {
                File file = new File(strM + "/" + p6b.b(it.next().mUriPath) + ".jpg");
                if (file.exists()) {
                    file.delete();
                }
            }
            return;
        }
        File file2 = new File(strM);
        if (file2.exists() && file2.isDirectory() && (fileArrListFiles = file2.listFiles()) != null) {
            for (File file3 : fileArrListFiles) {
                hnp.a("AlbumEditPresenter", file3.getAbsolutePath() + " delete result = " + file3.delete());
            }
        }
    }

    public final List<String> J(List<ImageItem> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<ImageItem> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(p6b.b(it.next().mUriPath));
        }
        return arrayList;
    }

    public final /* synthetic */ void K(List list) {
        if (j() != null) {
            j().t(list);
        }
    }

    @Override // com.oplus.aiunit.vision.e61, com.oplus.aiunit.vision.rg1
    public void k(Intent intent) {
        super.k(intent);
        this.q = oea.e(intent, "bundle_skip_type", 0);
        Proto.DeviceInfo deviceInfoH = onp.l().h();
        u51 u51VarJ = onp.l().j(deviceInfoH);
        this.o = u51VarJ.n();
        this.p = u51VarJ.e();
        this.m = new t30(deviceInfoH);
        this.n = new b8h(deviceInfoH);
    }

    @Override // com.oplus.aiunit.vision.rg1
    public void l(Bundle bundle) {
        List<ImageItem> listE = a3a.g().e();
        if (listE != null && listE.size() > 0) {
            this.r = listE.get(0);
        }
        j().f0(listE);
    }

    @Override // com.oplus.aiunit.vision.x00
    public void t(final List<ImageItem> list, boolean z) {
        if (list == null) {
            return;
        }
        if (this.q != 2) {
            List<String> listJ = J(list);
            this.m.j(listJ, z, new a(list, z, listJ), true);
            return;
        }
        a3a.g().e().removeAll(list);
        if (j() != null) {
            j().k(true);
            j().N4();
            ((Activity) i()).runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.a10
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.K(list);
                }
            });
        }
    }
}
