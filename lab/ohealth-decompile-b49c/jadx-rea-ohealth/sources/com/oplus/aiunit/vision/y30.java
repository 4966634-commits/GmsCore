package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.health.watch.watchface.business.album.bean.AlbumItem;
import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
import com.heytap.health.watch.watchface.business.album.utils.AlbumSPUtil;
import com.heytap.health.watch.watchface.proto.Proto;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class y30 extends jg1 {
    public d20 a = d20.l();

    public class a implements eli {
        public final /* synthetic */ Context i;

        public a(Context context) {
            this.i = context;
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onError(Throwable th) {
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            f2b.c("AlbumPhotoSyncFileModel", "[onSubscribe] --> delWatchMemoryAlbum");
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSuccess(Object obj) {
            y30.this.h(this.i);
        }
    }

    public class b implements bed<String> {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(String str) {
            f2b.c("AlbumPhotoSyncFileModel", " [delWatchPhotos] del watch files success");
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

    public io.reactivex.rxjava3.disposables.a c(List<ImageItem> list, bed<String> bedVar) {
        return d(list, "WF://custom", bedVar);
    }

    public io.reactivex.rxjava3.disposables.a d(List<ImageItem> list, String str, bed<String> bedVar) {
        return this.a.r(l(list), str, bedVar);
    }

    public io.reactivex.rxjava3.disposables.a e(List<ImageItem> list, bed<String> bedVar) {
        return d(list, "WF://memory", bedVar);
    }

    public void f(final Proto.WatchFaceMessage watchFaceMessage) {
        lki.f(new gli() { // from class: com.oplus.aiunit.vision.v30
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) throws Throwable {
                this.a.m(watchFaceMessage, vkiVar);
            }
        }).y(mqh.d()).t(oc0.b()).v();
    }

    public void g(List<String> list, boolean z, bed<String> bedVar, boolean z2) {
        this.a.j(list, z, bedVar, z2);
    }

    public final void h(Context context) {
        AlbumSPUtil.A(context, null);
        AlbumSPUtil.f(context);
    }

    public final void i(Context context, List<ImageItem> list, List<String> list2, Map<String, String> map) {
        f2b.c("AlbumPhotoSyncFileModel", " [delPhonePhotos] imageList " + list2);
        for (String str : list2) {
            File file = new File(hto.k().j() + "/" + str + ".jpg");
            if (file.exists()) {
                f2b.c("AlbumPhotoSyncFileModel", " [delPhonePhotos] del " + file.delete());
            }
            String str2 = map.get(str);
            ImageItem imageItem = new ImageItem();
            imageItem.mUriPath = str2;
            list.remove(imageItem);
        }
        AlbumSPUtil.v(context, list);
    }

    public final void j(Context context) {
        this.a.k(new a(context));
    }

    public final void k(List<String> list, boolean z, Map<String, String> map) {
        f2b.c("AlbumPhotoSyncFileModel", " [delWatchPhotos] imageList " + list);
        g(list, z, new b(), false);
    }

    public final List<String> l(List<ImageItem> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<ImageItem> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().mUriPath);
        }
        return arrayList;
    }

    public final /* synthetic */ void m(Proto.WatchFaceMessage watchFaceMessage, vki vkiVar) throws Throwable {
        Context contextA = jf8.a();
        if (contextA == null) {
            vkiVar.onError(new Throwable("appContext  = null"));
            return;
        }
        Proto.AlbumEvent albumEvent = watchFaceMessage.getBody().getAlbumEvent();
        AlbumSPUtil.r(contextA, albumEvent.getCurrentAlbum());
        n(contextA, albumEvent);
        o(contextA, albumEvent);
        vkiVar.onSuccess(Boolean.TRUE);
    }

    public final void n(Context context, Proto.AlbumEvent albumEvent) {
        List<ImageItem> listL = AlbumSPUtil.l(context);
        List<String> imageNamesList = albumEvent.getImageNamesList();
        f2b.c("AlbumPhotoSyncFileModel", " [compareAndSyncPhoto] watchPhotoList " + imageNamesList);
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        Iterator<ImageItem> it = listL.iterator();
        while (it.hasNext()) {
            String str = it.next().mUriPath;
            String strB = p6b.b(str);
            arrayList.add(strB);
            map.put(strB, str);
        }
        List<String> listB = wva.b(imageNamesList, arrayList);
        if (listB != null && listB.size() > 0) {
            k(listB, false, map);
        }
        List<String> listC = wva.c(imageNamesList, arrayList);
        if (listC == null || listC.size() <= 0) {
            return;
        }
        i(context, listL, listC, map);
    }

    public final void o(Context context, Proto.AlbumEvent albumEvent) throws NumberFormatException {
        int memoryCount = albumEvent.getMemoryCount();
        f2b.c("AlbumPhotoSyncFileModel", "[compareAndSyncPhoto] ...memoryCount " + memoryCount);
        if (memoryCount == 0) {
            h(context);
        }
        AlbumItem albumItemP = AlbumSPUtil.p(context);
        f2b.c("AlbumPhotoSyncFileModel", "[compareAndSyncPhoto] ...albumInfo " + albumItemP);
        if (albumItemP == null) {
            j(context);
            return;
        }
        List<AlbumItem> listH = o30.h(context);
        if (listH == null || !listH.contains(albumItemP)) {
            j(context);
        }
    }
}
