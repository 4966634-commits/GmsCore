package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.heytap.health.watch.watchface.business.album.bean.AlbumItem;
import com.heytap.health.watch.watchface.business.album.utils.AlbumSPUtil;
import com.heytap.health.watch.watchface.proto.Proto;
import java.util.List;

/* loaded from: classes2.dex */
public class s50 extends o50 {
    public t30 k;
    public AlbumItem l;
    public int m = -1;
    public f41 n;
    public ufl o;

    private void u(int i) {
        if (j() != null) {
            j().y(i != this.m);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(Context context, add addVar) throws Throwable {
        this.l = AlbumSPUtil.q(context, this.o);
        List<AlbumItem> listI = o30.i(context);
        hnp.a("AlbumWatchFaceMemory2Presenter", "initData " + listI);
        if (listI != null) {
            this.m = listI.indexOf(this.l);
        }
        addVar.onNext(listI);
        addVar.onComplete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(List list) throws Throwable {
        j().z(list, this.m);
    }

    @Override // com.oplus.aiunit.vision.rg1
    public void k(Intent intent) {
        Proto.DeviceInfo deviceInfoH = onp.l().h();
        this.o = onp.l().j(deviceInfoH).n();
        this.n = new fod(deviceInfoH);
        this.k = new t30(deviceInfoH);
    }

    @Override // com.oplus.aiunit.vision.rg1
    public void l(Bundle bundle) {
        final Context contextI = i();
        if (contextI != null) {
            ocd.q(new odd() { // from class: com.oplus.aiunit.vision.q50
                @Override // com.oplus.aiunit.vision.odd
                public final void a(add addVar) throws Throwable {
                    this.a.v(contextI, addVar);
                }
            }).D0(mqh.d()).h0(oc0.b()).d(new a04() { // from class: com.oplus.aiunit.vision.r50
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) throws Throwable {
                    this.i.w((List) obj);
                }
            });
        }
    }

    @Override // com.oplus.aiunit.vision.o50
    public void q() {
        hnp.a("AlbumWatchFaceMemory2Presenter", "[startTransmitImages]  ...album name " + this.l.getName());
        Context contextI = i();
        if (contextI == null) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("bundle_return_album_type", 1);
        intent.putExtra("bundle_return_album_cover", this.l);
        Activity activity = (Activity) contextI;
        activity.setResult(-1, intent);
        activity.finish();
    }

    @Override // com.oplus.aiunit.vision.o50
    public void r(int i, AlbumItem albumItem) {
        this.l = albumItem;
        hnp.a("AlbumWatchFaceMemory2Presenter", "[onSelectImages] albumItem " + albumItem);
        u(i);
    }
}
