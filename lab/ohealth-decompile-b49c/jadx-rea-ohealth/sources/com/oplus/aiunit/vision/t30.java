package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import com.heytap.health.watch.watchface.business.album.bean.AlbumItem;
import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
import com.heytap.health.watch.watchface.business.album.utils.AlbumSPUtil;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.db.CreationDatabase;
import com.heytap.health.watch.watchface.datamanager.common.ConfigHolder;
import com.heytap.health.watch.watchface.proto.Proto;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class t30 extends jg1 {
    public f41 a;
    public ufl b;
    public ConfigHolder c;
    public Proto.DeviceInfo d;

    public class a implements eli<Boolean> {
        public final /* synthetic */ Context i;

        public a(Context context) {
            this.i = context;
        }

        @Override // com.oplus.aiunit.vision.eli
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Boolean bool) {
            t30.this.k(this.i);
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onError(Throwable th) {
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            hnp.a("AlbumPhotoSyncFile2Model", "[onSubscribe] --> delWatchMemoryAlbum");
        }
    }

    public class b implements bed<String> {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(String str) {
            hnp.a("AlbumPhotoSyncFile2Model", " [delWatchPhotos] del watch files success");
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

    public t30(Proto.DeviceInfo deviceInfo) {
        this.d = deviceInfo;
        deviceInfo.getModel();
        this.a = new fod(deviceInfo);
        u51 u51VarJ = onp.l().j(deviceInfo);
        this.b = u51VarJ.n();
        this.c = u51VarJ.e();
    }

    private io.reactivex.rxjava3.disposables.a e(List<ImageItem> list, String str, bed<String> bedVar) {
        return this.a.f(o(list), str, bedVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(Context context) {
        AlbumSPUtil.B(context, null, this.b);
        AlbumSPUtil.g(context, this.b);
    }

    private void l(Context context, List<ImageItem> list, List<String> list2, Map<String, String> map) {
        hnp.a("AlbumPhotoSyncFile2Model", " [delPhonePhotos] imageList " + list2);
        for (String str : list2) {
            File file = new File(this.b.m() + "/" + str + ".jpg");
            if (file.exists()) {
                hnp.a("AlbumPhotoSyncFile2Model", " [delPhonePhotos] del " + file.delete());
            }
            String str2 = map.get(str);
            ImageItem imageItem = new ImageItem();
            imageItem.mUriPath = str2;
            list.remove(imageItem);
        }
        AlbumSPUtil.w(context, list, this.b);
    }

    private void m(Context context) {
        this.a.e(new a(context));
    }

    private List<String> o(List<ImageItem> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<ImageItem> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().mUriPath);
        }
        return arrayList;
    }

    public io.reactivex.rxjava3.disposables.a d(boolean z, List<ImageItem> list, bed<String> bedVar) {
        return e(list, z ? "WF://custom" : "WF://memory", bedVar);
    }

    public void f(Proto.WatchFaceMessage watchFaceMessage) {
        if (watchFaceMessage == null) {
            hnp.g("AlbumPhotoSyncFile2Model", "[compareAndSyncPhoto] --> message == null");
        } else if (watchFaceMessage.getHeader().getProtocolVersion() == 0) {
            g(watchFaceMessage);
        } else {
            h(watchFaceMessage);
        }
    }

    public final void g(final Proto.WatchFaceMessage watchFaceMessage) {
        lki.f(new gli() { // from class: com.oplus.aiunit.vision.r30
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) throws Throwable {
                this.a.p(watchFaceMessage, vkiVar);
            }
        }).y(mqh.d()).t(oc0.b()).v();
    }

    public final void h(final Proto.WatchFaceMessage watchFaceMessage) {
        lki.f(new gli() { // from class: com.oplus.aiunit.vision.s30
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) throws Throwable {
                this.a.q(watchFaceMessage, vkiVar);
            }
        }).y(mqh.d()).t(oc0.b()).v();
    }

    public final void i(Context context, List<ImageItem> list, List<String> list2) {
        int iB = bc4.b(this.c.getAlbumWfUnique());
        db4 db4VarF = CreationDatabase.g().f();
        List<dc4> listQ = db4VarF.q(iB, this.d.getDeviceMac());
        for (dc4 dc4Var : listQ) {
            String str = dc4Var.d;
            if (str != null && (str.contains("album_style_0.jpg") || dc4Var.d.contains("album_style_1.jpg") || dc4Var.d.contains("album_style_2.jpg"))) {
                list2.clear();
                AlbumSPUtil.w(context, null, this.b);
                db4VarF.j(listQ);
                return;
            }
        }
    }

    public void j(List<String> list, boolean z, bed<String> bedVar, boolean z2) {
        this.a.d(list, z, bedVar, z2);
    }

    public final void n(List<String> list, boolean z) {
        hnp.a("AlbumPhotoSyncFile2Model", " [delWatchPhotos] imageList " + list);
        j(list, z, new b(), false);
    }

    public final /* synthetic */ void p(Proto.WatchFaceMessage watchFaceMessage, vki vkiVar) throws Throwable {
        Proto.AlbumEvent albumEvent = watchFaceMessage.getBody().getAlbumEvent();
        r(albumEvent.getCurrentAlbum(), albumEvent.getImageNamesList(), albumEvent.getMemoryCount());
        vkiVar.onSuccess(Boolean.TRUE);
    }

    public final /* synthetic */ void q(Proto.WatchFaceMessage watchFaceMessage, vki vkiVar) throws Throwable {
        Proto.AlbumEventMessage albumEventMsg = watchFaceMessage.getEnhanceBody().getAlbumEventMsg();
        boolean isAutoPlayOn = albumEventMsg.getIsAutoPlayOn();
        String currentAlbum = albumEventMsg.getCurrentAlbum();
        int textColor = albumEventMsg.getTextColor();
        this.c.setAutoPlay(isAutoPlayOn);
        this.c.setCurrentAlbum(currentAlbum);
        this.c.setTimeStyleColor(textColor);
        r(currentAlbum, albumEventMsg.getImageNamesList(), albumEventMsg.getMemoryCount());
        vkiVar.onSuccess(Boolean.TRUE);
    }

    public final void r(String str, List<String> list, int i) throws NumberFormatException {
        Context contextA = jf8.a();
        if (contextA == null) {
            return;
        }
        AlbumSPUtil.s(contextA, str, this.b);
        s(contextA, list);
        t(contextA, i);
    }

    public final void s(Context context, List<String> list) {
        List<ImageItem> listM = AlbumSPUtil.m(context, this.b);
        hnp.a("AlbumPhotoSyncFile2Model", " [compareAndSyncPhoto] watchPhotoList " + list);
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        Iterator<ImageItem> it = listM.iterator();
        while (it.hasNext()) {
            String str = it.next().mUriPath;
            if (!TextUtils.isEmpty(str)) {
                String strB = p6b.b(str);
                arrayList.add(strB);
                map.put(strB, str);
            }
        }
        i(context, listM, arrayList);
        List<String> listB = wva.b(list, arrayList);
        if (listB != null && listB.size() > 0) {
            n(listB, false);
        }
        List<String> listC = wva.c(list, arrayList);
        if (listC == null || listC.size() <= 0) {
            return;
        }
        l(context, listM, listC, map);
    }

    public final void t(Context context, int i) throws NumberFormatException {
        hnp.a("AlbumPhotoSyncFile2Model", "[compareAndSyncPhoto] ...memoryCount " + i);
        if (i == 0) {
            k(context);
        }
        AlbumItem albumItemQ = AlbumSPUtil.q(context, this.b);
        hnp.a("AlbumPhotoSyncFile2Model", "[compareAndSyncPhoto] ...albumInfo " + albumItemQ);
        if (albumItemQ == null) {
            m(context);
            return;
        }
        List<AlbumItem> listH = o30.h(context);
        if (listH == null || !listH.contains(albumItemQ)) {
            m(context);
        }
    }
}
