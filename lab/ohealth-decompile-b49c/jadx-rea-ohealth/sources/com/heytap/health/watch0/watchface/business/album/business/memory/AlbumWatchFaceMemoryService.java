package com.heytap.health.watch0.watchface.business.album.business.memory;

import android.content.Context;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.base.constant.WatchFaceManagerContract$IAlbumWatchFaceMemoryService;
import com.oplus.aiunit.vision.hnp;

@Route(path = "/watch_face_oplus/WatchFaceMemoryAlbumService")
/* loaded from: classes2.dex */
public class AlbumWatchFaceMemoryService implements WatchFaceManagerContract$IAlbumWatchFaceMemoryService {
    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        hnp.a("AlbumWatchFaceMemoryService", "[init] --> ");
    }
}
