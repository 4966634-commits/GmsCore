package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.heytap.health.watch.watchface.datamanager.common.ConfigHolder;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch0.watchface.business.album.bean.AlbumItem;
import com.heytap.health.watch0.watchface.business.album.bean.ImageItem;
import com.heytap.health.watch0.watchface.business.album.utils.AlbumSPUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class x30 extends ig1 {
    public e41 a;
    public vfl b;

    public class a implements eli<Boolean> {
        public final /* synthetic */ Context i;

        public a(Context context) {
            this.i = context;
        }

        @Override // com.oplus.aiunit.vision.eli
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Boolean bool) {
            x30.this.k(this.i);
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onError(Throwable th) {
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            hnp.a("AlbumPhotoSyncFileModel", "[onSubscribe] --> delWatchMemoryAlbum");
        }
    }

    public class b implements bed<String> {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(String str) {
            hnp.a("AlbumPhotoSyncFileModel", " [delWatchPhotos] del watch files success");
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

    public x30(Proto.DeviceInfo deviceInfo) {
        if (bt3.c()) {
            this.a = new a8h(deviceInfo);
        } else {
            this.a = new nnd(deviceInfo);
        }
        this.b = rnp.j().g(deviceInfo).i();
    }

    public io.reactivex.rxjava3.disposables.a d(List<ImageItem> list, bed<Pair<String, String>> bedVar) {
        return e(list, "WF://custom", bedVar);
    }

    public final io.reactivex.rxjava3.disposables.a e(List<ImageItem> list, String str, bed<Pair<String, String>> bedVar) {
        return this.a.i(o(list), str, bedVar);
    }

    public io.reactivex.rxjava3.disposables.a f(List<ImageItem> list, bed<Pair<String, String>> bedVar) {
        return e(list, "WF://memory", bedVar);
    }

    public void g(Proto.WatchFaceMessage watchFaceMessage) {
        if (watchFaceMessage == null) {
            hnp.g("AlbumPhotoSyncFileModel", "[compareAndSyncPhoto] --> message == null");
        } else if (watchFaceMessage.getHeader().getProtocolVersion() == 1) {
            i(watchFaceMessage);
        } else {
            h(watchFaceMessage);
        }
    }

    public final void h(final Proto.WatchFaceMessage watchFaceMessage) {
        lki.f(new gli() { // from class: com.oplus.aiunit.vision.u30
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) throws Throwable {
                this.a.p(watchFaceMessage, vkiVar);
            }
        }).y(mqh.d()).t(oc0.b()).v();
    }

    public final void i(final Proto.WatchFaceMessage watchFaceMessage) {
        lki.f(new gli() { // from class: com.oplus.aiunit.vision.w30
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) throws Throwable {
                this.a.q(watchFaceMessage, vkiVar);
            }
        }).y(mqh.d()).t(oc0.b()).v();
    }

    public void j(List<String> list, boolean z, bed<String> bedVar, boolean z2) {
        this.a.f(list, z, bedVar, z2);
    }

    public final void k(Context context) {
        AlbumSPUtil.p(context, null, this.b);
        AlbumSPUtil.e(context, this.b);
    }

    public final void l(Context context, List<ImageItem> list, List<String> list2, Map<String, String> map) {
        hnp.a("AlbumPhotoSyncFileModel", " [delPhonePhotos] imageList " + list2);
        for (String str : list2) {
            File file = new File(this.b.p() + "/" + str + ".jpg");
            if (file.exists()) {
                hnp.a("AlbumPhotoSyncFileModel", " [delPhonePhotos] del " + file.delete());
            }
            String str2 = map.get(str);
            ImageItem imageItem = new ImageItem();
            imageItem.mPath = str2;
            list.remove(imageItem);
        }
        AlbumSPUtil.m(context, list, this.b);
    }

    public final void m(Context context) {
        this.a.g(new a(context));
    }

    public final void n(List<String> list, boolean z) {
        hnp.a("AlbumPhotoSyncFileModel", " [delWatchPhotos] imageList " + list);
        j(list, z, new b(), false);
    }

    public final List<Pair<String, String>> o(List<ImageItem> list) {
        ArrayList arrayList = new ArrayList();
        for (ImageItem imageItem : list) {
            arrayList.add(Pair.create(imageItem.mPath, imageItem.mUriPath));
        }
        return arrayList;
    }

    public final /* synthetic */ void p(Proto.WatchFaceMessage watchFaceMessage, vki vkiVar) throws Throwable {
        Context contextA = jf8.a();
        if (contextA == null) {
            vkiVar.onError(new Throwable("appContext  = null"));
            return;
        }
        Proto.AlbumEvent albumEvent = watchFaceMessage.getBody().getAlbumEvent();
        AlbumSPUtil.k(contextA, albumEvent.getCurrentAlbum(), this.b);
        r(contextA, albumEvent);
        s(contextA, albumEvent);
        vkiVar.onSuccess(Boolean.TRUE);
    }

    public final /* synthetic */ void q(Proto.WatchFaceMessage watchFaceMessage, vki vkiVar) throws Throwable {
        List<AlbumItem> listF;
        Context contextA = jf8.a();
        if (contextA == null) {
            vkiVar.onError(new Throwable("appContext  = null"));
            return;
        }
        Proto.AlbumEventMessage albumEventMsg = watchFaceMessage.getEnhanceBody().getAlbumEventMsg();
        String currentAlbum = albumEventMsg.getCurrentAlbum();
        AlbumSPUtil.k(contextA, currentAlbum, this.b);
        int memoryCount = albumEventMsg.getMemoryCount();
        hnp.a("AlbumPhotoSyncFileModel", "[compareAndSyncPhotoV1] ...memoryCount " + memoryCount);
        if (memoryCount == 0) {
            k(contextA);
        }
        if (TextUtils.equals(ConfigHolder.CUSTOM_ALBUM, currentAlbum)) {
            List<String> imageNamesList = albumEventMsg.getImageNamesList();
            hnp.a("AlbumPhotoSyncFileModel", " [compareAndSyncPhotoV1] watchPhotoList " + imageNamesList);
            List<ImageItem> listH = AlbumSPUtil.h(contextA, this.b);
            ArrayList arrayList = new ArrayList();
            HashMap map = new HashMap();
            Iterator<ImageItem> it = listH.iterator();
            while (it.hasNext()) {
                String str = it.next().mPath;
                String strA = q6b.a(str);
                arrayList.add(strA);
                map.put(strA, str);
            }
            List<String> listB = vva.b(imageNamesList, arrayList);
            if (listB != null && listB.size() > 0) {
                n(listB, false);
            }
            List<String> listC = vva.c(imageNamesList, arrayList);
            if (listC != null && listC.size() > 0) {
                l(contextA, listH, listC, map);
            }
        } else {
            AlbumItem albumItemJ = AlbumSPUtil.j(contextA, this.b);
            hnp.a("AlbumPhotoSyncFileModel", "[compareAndSyncPhotoV1] ...albumInfo " + albumItemJ);
            if (albumItemJ == null || (listF = n30.f(contextA)) == null || !listF.contains(albumItemJ)) {
                m(contextA);
            }
        }
        vkiVar.onSuccess(Boolean.TRUE);
    }

    public final void r(Context context, Proto.AlbumEvent albumEvent) {
        List<ImageItem> listH = AlbumSPUtil.h(context, this.b);
        List<String> imageNamesList = albumEvent.getImageNamesList();
        hnp.a("AlbumPhotoSyncFileModel", " [compareAndSyncPhoto] watchPhotoList " + imageNamesList);
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        Iterator<ImageItem> it = listH.iterator();
        while (it.hasNext()) {
            String str = it.next().mPath;
            String strA = q6b.a(str);
            arrayList.add(strA);
            map.put(strA, str);
        }
        List<String> listB = vva.b(imageNamesList, arrayList);
        if (listB != null && listB.size() > 0) {
            n(listB, false);
        }
        List<String> listC = vva.c(imageNamesList, arrayList);
        if (listC == null || listC.size() <= 0) {
            return;
        }
        l(context, listH, listC, map);
    }

    public final void s(Context context, Proto.AlbumEvent albumEvent) {
        int memoryCount = albumEvent.getMemoryCount();
        hnp.a("AlbumPhotoSyncFileModel", "[compareAndSyncPhoto] ...memoryCount " + memoryCount);
        if (memoryCount == 0) {
            k(context);
        }
        AlbumItem albumItemJ = AlbumSPUtil.j(context, this.b);
        hnp.a("AlbumPhotoSyncFileModel", "[compareAndSyncPhoto] ...albumInfo " + albumItemJ);
        if (albumItemJ == null) {
            m(context);
            return;
        }
        List<AlbumItem> listF = n30.f(context);
        if (listF == null || !listF.contains(albumItemJ)) {
            m(context);
        }
    }
}
