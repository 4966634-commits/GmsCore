package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.MainThread;
import androidx.fragment.app.FragmentActivity;
import com.heytap.health.watch.watchface.business.album.bean.ImageFolder;
import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
import com.heytap.health.watch.watchface.business.album.photo.AlbumImageSource;
import com.heytap.health.watch.watchface.business.album.utils.AlbumSPUtil;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class o40 extends l40 implements AlbumImageSource.b {
    public ufl m;
    public t30 n;
    public b8h o;
    public AlbumImageSource p;

    @Override // com.heytap.health.watch.watchface.business.album.photo.AlbumImageSource.b
    public void b(List<ImageFolder> list) {
        ufl uflVar;
        if (j() == null || list == null || list.size() <= 0) {
            return;
        }
        j().i(list);
        ArrayList<ImageItem> arrayList = list.get(0).mImages;
        Context contextI = i();
        if (contextI == null || (uflVar = this.m) == null) {
            return;
        }
        arrayList.removeAll(AlbumSPUtil.m(contextI, uflVar));
        j().f(arrayList);
    }

    @Override // com.oplus.aiunit.vision.e61, com.oplus.aiunit.vision.rg1
    public void k(Intent intent) {
        super.k(intent);
        this.m = onp.l().j(this.l).n();
        this.n = new t30(this.l);
        this.o = new b8h(this.l);
    }

    @Override // com.oplus.aiunit.vision.rg1
    public void l(Bundle bundle) {
        Context contextI = i();
        if (contextI != null) {
            this.p = new AlbumImageSource((FragmentActivity) contextI, this);
        }
    }

    @Override // com.oplus.aiunit.vision.l40
    public ufl t() {
        return this.m;
    }

    @Override // com.oplus.aiunit.vision.l40
    @MainThread
    public void u() {
        AlbumImageSource albumImageSource = this.p;
        if (albumImageSource != null) {
            albumImageSource.g();
        }
    }
}
