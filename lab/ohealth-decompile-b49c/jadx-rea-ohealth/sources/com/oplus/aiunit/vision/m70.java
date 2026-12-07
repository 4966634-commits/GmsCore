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
public class m70 extends f70 implements AlbumImageSource.b {
    public AlbumImageSource k;

    @Override // com.heytap.health.watch.watchface.business.album.photo.AlbumImageSource.b
    public void b(List<ImageFolder> list) {
        if (j() == null || list == null || list.size() <= 0) {
            return;
        }
        j().i(list);
        ArrayList<ImageItem> arrayList = list.get(0).mImages;
        Context contextI = i();
        if (contextI != null) {
            arrayList.removeAll(AlbumSPUtil.l(contextI));
            j().f(arrayList);
        }
    }

    @Override // com.oplus.aiunit.vision.rg1
    public void k(Intent intent) {
    }

    @Override // com.oplus.aiunit.vision.rg1
    public void l(Bundle bundle) {
        Context contextI = i();
        if (contextI != null) {
            this.k = new AlbumImageSource((FragmentActivity) contextI, this);
        }
    }

    @Override // com.oplus.aiunit.vision.f70
    @MainThread
    public void q() {
        AlbumImageSource albumImageSource = this.k;
        if (albumImageSource != null) {
            albumImageSource.g();
        }
    }
}
