package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.heytap.health.watch0.watchface.business.album.bean.ImageFolder;
import com.heytap.health.watch0.watchface.business.album.bean.ImageItem;
import com.heytap.health.watch0.watchface.business.album.photo.AlbumImageSource;
import com.heytap.health.watch0.watchface.business.album.utils.AlbumSPUtil;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class n70 extends e70 implements AlbumImageSource.b {
    public vfl c;

    public n70(vfl vflVar) {
        this.c = vflVar;
    }

    @Override // com.heytap.health.watch0.watchface.business.album.photo.AlbumImageSource.b
    public void b(List<ImageFolder> list) {
        if (i() == null || list == null || list.size() <= 0) {
            return;
        }
        i().i(list);
        ArrayList<ImageItem> arrayList = list.get(0).mImages;
        Context contextH = h();
        if (contextH != null) {
            arrayList.removeAll(AlbumSPUtil.h(contextH, this.c));
            i().f(arrayList);
        }
    }

    @Override // com.oplus.aiunit.vision.qg1
    public void j(Intent intent) {
    }

    @Override // com.oplus.aiunit.vision.qg1
    public void k(Bundle bundle) {
        Context contextH = h();
        if (contextH != null) {
            new AlbumImageSource((FragmentActivity) contextH, this);
        }
    }
}
