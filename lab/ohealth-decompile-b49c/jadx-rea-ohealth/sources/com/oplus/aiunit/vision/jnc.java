package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import androidx.camera.video.AudioStats;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.base.BaseApplication;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.devicemanager.client.call.DMCallException;
import com.heytap.health.watch.music.transfer.db.MusicDatabase;
import com.heytap.wearable.music.proto.MusicProto;
import com.oplus.aiunit.vision.kq4;
import com.oplus.aiunit.vision.up4;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes2.dex */
public class jnc {
    public static final ContentResolver C = jf8.a().getContentResolver();
    public static final String[] D = {"_id", DBHealthReviewPlan.TITLE, "artist", "album", "_size", "_data"};
    public static final HashMap<String, jnc> E = new HashMap<>();

    @Nullable
    public volatile File B;
    public final ContentObserver a;
    public final up4.a b;
    public final BroadcastReceiver c;
    public LiveData<List<wmc>> e;
    public final String v;
    public final String w;
    public MutableLiveData<List<wmc>> d = new MutableLiveData<>(new ArrayList());
    public MutableLiveData<List<wmc>> f = new MutableLiveData<>();
    public MutableLiveData<Boolean> g = new MutableLiveData<>();
    public MediatorLiveData<List<wmc>> h = new MediatorLiveData<>();
    public MediatorLiveData<List<wmc>> i = new MediatorLiveData<>();
    public MutableLiveData<List<wmc>> j = new MutableLiveData<>();
    public MutableLiveData<Map<String, List<wmc>>> k = new MutableLiveData<>();
    public MutableLiveData<Integer> l = new MutableLiveData<>();
    public MutableLiveData<yn7> m = new MutableLiveData<>();
    public MutableLiveData<Boolean> n = new MutableLiveData<>();
    public volatile boolean o = true;
    public volatile boolean p = true;
    public volatile boolean q = false;
    public volatile boolean r = false;
    public volatile boolean s = true;
    public final AtomicInteger t = new AtomicInteger(-1);
    public final AtomicInteger u = new AtomicInteger(0);
    public final List<wmc> x = new ArrayList();
    public final Map<String, List<wmc>> y = new LinkedHashMap();
    public List<wmc> z = new ArrayList();
    public final List<wmc> A = new ArrayList();

    public class a extends ContentObserver {
        public a(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            super.onChange(z);
            f2b.c("MusicInfoRepository", "onMusicDataChanged");
            jnc.this.f0();
        }
    }

    public class b implements up4.a {
        public b() {
        }

        public final /* synthetic */ void b(Boolean bool) throws Throwable {
            f2b.o("MusicInfoRepository", "onConnect: try to push music files");
            jnc.this.B();
            jnc.this.e0();
        }

        @Override // com.oplus.aiunit.vision.up4.a
        public void onPeerConnected(@NotNull Node node) {
            if (TextUtils.equals(jnc.this.v, node.getNodeId())) {
                if (!jnc.this.s) {
                    ocd.d0(Boolean.TRUE).D0(pz8.a()).s(1000L, TimeUnit.MILLISECONDS).d(new a04() { // from class: com.oplus.aiunit.vision.knc
                        @Override // com.oplus.aiunit.vision.a04
                        public final void accept(Object obj) throws Throwable {
                            this.i.b((Boolean) obj);
                        }
                    });
                } else {
                    f2b.o("MusicInfoRepository", "onConnect: history fail first, return");
                    jnc.this.s = false;
                }
            }
        }

        @Override // com.oplus.aiunit.vision.up4.a
        public void onPeerDisconnected(@NonNull Node node) {
            if (TextUtils.equals(jnc.this.v, node.getNodeId())) {
                f2b.o("MusicInfoRepository", "disconnected: allFail");
                jnc.this.r();
            }
        }
    }

    public class c extends BroadcastReceiver {
        public c() {
        }

        public final /* synthetic */ void b(Boolean bool) throws Throwable {
            MusicDatabase.f().g().e(jnc.this.v);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null && TextUtils.equals("com.op.smartwear.native.unbind.UNBIND_DEVICE", intent.getAction())) {
                if (TextUtils.equals(jnc.this.v, oea.h(intent, "msg_bt_address"))) {
                    ocd.d0(Boolean.TRUE).D0(pz8.a()).d(new a04() { // from class: com.oplus.aiunit.vision.lnc
                        @Override // com.oplus.aiunit.vision.a04
                        public final void accept(Object obj) throws Throwable {
                            this.i.b((Boolean) obj);
                        }
                    });
                    jnc.this.A();
                    f2b.o("MusicInfoRepository", "unbind: force clear");
                    LocalBroadcastManager.getInstance(jf8.a()).unregisterReceiver(jnc.this.c);
                }
            }
        }
    }

    public jnc(String str) {
        this.v = str;
        this.w = ulc.a(str).P2("is_music <> 0  and _size >= 100000  and _data like '%.mp3'", "is_music <> 0  and _size >= 100000  and (_data like '%.mp3'  or _data like '%.aac')", "is_music <> 0  and _size >= 100000  and (_data like '%.mp3'  or _data like '%.aac'  or _data like '%.amr'  or _data like '%.ogg'  or _data like '%.opus'  or _data like '%.wav' )");
        a aVar = new a(null);
        this.a = aVar;
        C.registerContentObserver(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, true, aVar);
        Y();
        this.b = new b();
        c cVar = new c();
        this.c = cVar;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.op.smartwear.native.unbind.UNBIND_DEVICE");
        LocalBroadcastManager.getInstance(jf8.a()).registerReceiver(cVar, intentFilter);
        this.e = MusicDatabase.f().g().b(str);
        ocd.d0(Boolean.TRUE).D0(pz8.a()).d(new a04() { // from class: com.oplus.aiunit.vision.bnc
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.K((Boolean) obj);
            }
        });
    }

    public static synchronized jnc G(String str) {
        HashMap<String, jnc> map = E;
        if (map.containsKey(str)) {
            return map.get(str);
        }
        jnc jncVar = new jnc(str);
        map.put(str, jncVar);
        return jncVar;
    }

    public final void A() {
        synchronized (jnc.class) {
            C.unregisterContentObserver(this.a);
            lo4.devicePrimary.nodeApi.e(this.b);
            LocalBroadcastManager.getInstance(jf8.a()).unregisterReceiver(this.c);
            E.remove(this.v);
            f2b.c("MusicInfoRepository", "all cleared");
        }
    }

    public void B() {
        this.A.clear();
        this.g.postValue(Boolean.FALSE);
        this.f.postValue(this.A);
    }

    public void C() {
        if (this.h.getValue() == null || this.h.getValue().isEmpty()) {
            return;
        }
        this.h.getValue().clear();
    }

    public void D(List<String> list) {
        Map<String, List<wmc>> linkedHashMap = this.k.getValue() == null ? new LinkedHashMap<>() : this.k.getValue();
        if (linkedHashMap.isEmpty()) {
            return;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            linkedHashMap.remove(it.next());
        }
        voc.i(linkedHashMap);
        this.k.postValue(linkedHashMap);
    }

    @Nullable
    public final wmc E() {
        if (this.z.isEmpty()) {
            return null;
        }
        if (this.A.isEmpty()) {
            f2b.c("MusicInfoRepository", "start push first music file");
            return this.z.get(0);
        }
        int size = this.z.size();
        for (int i = 0; i < size; i++) {
            wmc wmcVar = this.z.get(i);
            if (!this.A.contains(wmcVar)) {
                f2b.c("MusicInfoRepository", "start push " + i + " music file");
                return wmcVar;
            }
        }
        return null;
    }

    public final int F() {
        if (TextUtils.isEmpty(this.v)) {
            f2b.v("MusicInfoRepository", "getDeviceBattery with empty mac");
            return -1;
        }
        ln4 ln4Var = lo4.businessApi;
        ln4Var.requestDeviceBattery(this.v);
        int iA = ln4Var.a(this.v);
        f2b.c("MusicInfoRepository", "getDeviceBattery: " + iA);
        return iA;
    }

    public int H() {
        return this.u.get();
    }

    public int I() {
        Map<String, List<wmc>> value = this.k.getValue();
        if (value == null || value.isEmpty()) {
            return 0;
        }
        return value.size();
    }

    public final /* synthetic */ void J(Boolean bool) throws Throwable {
        MusicDatabase.f().g().e(this.v);
    }

    public final /* synthetic */ void K(Boolean bool) throws Throwable {
        this.s = true;
        List<wmc> listQuery = MusicDatabase.f().g().query(this.v);
        this.z = listQuery;
        if (!listQuery.isEmpty()) {
            f2b.o("MusicInfoRepository", "database history list is not empty, all fail");
            r();
        }
        lo4.devicePrimary.nodeApi.h(this.b);
    }

    public final /* synthetic */ void L(List list) {
        MediatorLiveData<List<wmc>> mediatorLiveData = this.h;
        mediatorLiveData.postValue(szh.a(list, mediatorLiveData.getValue()));
    }

    public final /* synthetic */ void M(List list) {
        MediatorLiveData<List<wmc>> mediatorLiveData = this.i;
        mediatorLiveData.postValue(szh.a(list, mediatorLiveData.getValue()));
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x016e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ void N() throws IOException {
        Uri uri;
        InputStream inputStreamOpenInputStream;
        if (!lo4.managerApi.isConnected(this.v)) {
            f2b.v("MusicInfoRepository", "startPushMusicFile: disconnected");
            return;
        }
        if (this.z.isEmpty()) {
            f2b.v("MusicInfoRepository", "start push music files with null");
            return;
        }
        slc slcVarA = ulc.a(this.v);
        if (!slcVarA.M5()) {
            f2b.v("MusicInfoRepository", "startPushMusicFile: music controller on watch not installed");
            r();
            return;
        }
        if (slcVarA.q3()) {
            try {
                MessageEvent messageEventA = lo4.devicePrimary.callApi.a(this.v, new MessageEvent(8, 18, null), kq4.c.a, 5000L, 0);
                if (messageEventA == null) {
                    f2b.v("MusicInfoRepository", "startPushMusicFile: check permission no response");
                    r();
                    return;
                } else if (!MusicProto.RspPermissionStatus.parseFrom(messageEventA.getData()).getHasStoragePer()) {
                    f2b.v("MusicInfoRepository", "startPushMusicFile: check permission no permission");
                    r();
                    return;
                }
            } catch (InvalidProtocolBufferException | DMCallException e) {
                f2b.v("MusicInfoRepository", "startPushMusicFile: check permission fail: " + e.getMessage());
                r();
                return;
            }
        }
        int iF = F();
        if (iF == -1) {
            f2b.o("MusicInfoRepository", "startPushMusicFile with null device battery, all fail, return");
            r();
            return;
        }
        if (iF < 30) {
            iin.e(BaseApplication.a().getString(com.heytap.health.watch.music.R$string.watch_music_charge_low_toast));
            f2b.o("MusicInfoRepository", "startPushMusicFile with device charge is low: " + iF);
        }
        wmc wmcVarE = E();
        if (wmcVarE == null) {
            f2b.o("MusicInfoRepository", "startPushMusicFile musicInfoBean is null");
            return;
        }
        Uri uriWithAppendedId = ContentUris.withAppendedId(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, wmcVarE.h());
        z();
        woc.a(woc.d(jf8.a().getCacheDir()));
        String strL = wmcVarE.l();
        String strD = znc.d(wmcVarE.e(), wmcVarE.i());
        if (znc.c(wmcVarE.e())) {
            File fileD = woc.d(jf8.a().getCacheDir());
            try {
                inputStreamOpenInputStream = C.openInputStream(uriWithAppendedId);
                if (inputStreamOpenInputStream == null) {
                    try {
                        if (!TextUtils.isEmpty(wmcVarE.l())) {
                            inputStreamOpenInputStream = new FileInputStream(wmcVarE.l());
                        }
                    } catch (Exception e2) {
                        e = e2;
                        f2b.v("MusicInfoRepository", "open source for temp copy fail: " + e.getMessage());
                        if (inputStreamOpenInputStream != null) {
                            try {
                                inputStreamOpenInputStream.close();
                            } catch (IOException unused) {
                            }
                            inputStreamOpenInputStream = null;
                        }
                        if (inputStreamOpenInputStream != null) {
                        }
                    }
                }
            } catch (Exception e3) {
                e = e3;
                inputStreamOpenInputStream = null;
            }
            if (inputStreamOpenInputStream != null) {
                f2b.v("MusicInfoRepository", "temp copy source unavailable");
                yn7 yn7Var = new yn7();
                yn7Var.l(strD);
                yn7Var.k(404);
                U(yn7Var);
                return;
            }
            File fileB = woc.b(inputStreamOpenInputStream, fileD, wmcVarE.i());
            if (fileB == null) {
                f2b.v("MusicInfoRepository", "temp copy failed");
                yn7 yn7Var2 = new yn7();
                yn7Var2.l(strD);
                yn7Var2.k(404);
                U(yn7Var2);
                return;
            }
            this.B = fileB;
            strL = fileB.getAbsolutePath();
            strD = wmcVarE.i();
            uri = null;
        } else {
            uri = uriWithAppendedId;
        }
        if (TextUtils.isEmpty(lo4.devicePrimary.fileApi.b(this.v, "media", 8, strL, uri))) {
            f2b.v("MusicInfoRepository", "send music file with empty task id");
            yn7 yn7Var3 = new yn7();
            yn7Var3.l(strD);
            yn7Var3.k(404);
            U(yn7Var3);
        }
    }

    public final /* synthetic */ void O(Integer num) throws Throwable {
        Cursor cursorQuery = C.query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, D, this.w, null, "title_key");
        if (cursorQuery == null) {
            if (cursorQuery != null) {
                cursorQuery.close();
                return;
            }
            return;
        }
        try {
            ArrayList arrayList = new ArrayList();
            while (cursorQuery.moveToNext()) {
                wmc wmcVar = new wmc();
                wmcVar.v(this.v);
                wmcVar.t(cursorQuery.getLong(0));
                wmcVar.y(cursorQuery.getString(1));
                wmcVar.q(cursorQuery.getString(2));
                wmcVar.p(cursorQuery.getString(3));
                wmcVar.x(cursorQuery.getInt(4));
                wmcVar.w(cursorQuery.getString(5));
                File file = new File(wmcVar.l());
                if (file.exists()) {
                    wmcVar.r(file.getName());
                    wmcVar.s(file.getParentFile().getAbsolutePath());
                    arrayList.add(wmcVar);
                } else {
                    f2b.v("MusicInfoRepository", "music file doesn't exists: " + wmcVar.l());
                }
            }
            Collections.sort(arrayList, new xmc());
            this.d.postValue(arrayList);
            cursorQuery.close();
        } finally {
        }
    }

    public void P(int i) {
        List<wmc> value = this.j.getValue();
        if (value != null) {
            this.t.set(value.size() - i);
        }
    }

    public void Q() {
        this.p = true;
    }

    public void R(String str, List<wmc> list) {
        Map<String, List<wmc>> linkedHashMap = this.k.getValue() == null ? new LinkedHashMap<>() : this.k.getValue();
        if (list == null) {
            list = new ArrayList<>();
        }
        linkedHashMap.put(str, new ArrayList(list));
        voc.i(linkedHashMap);
        this.k.postValue(linkedHashMap);
    }

    public void S(yn7 yn7Var) {
        if (this.z.isEmpty()) {
            f2b.o("MusicInfoRepository", "onProcessChanged with empty transfer list, cancel");
            lo4.devicePrimary.fileApi.cancelFile(yn7Var.h());
            return;
        }
        Boolean value = this.g.getValue();
        if (value == null || !value.booleanValue()) {
            this.m.postValue(yn7Var);
        } else {
            f2b.o("MusicInfoRepository", "onProcessChanged with allFail, return");
        }
    }

    public void T(wmc wmcVar, boolean z) {
        LinkedHashSet linkedHashSet = this.h.getValue() == null ? new LinkedHashSet() : new LinkedHashSet(this.h.getValue());
        if (z) {
            linkedHashSet.add(wmcVar);
        } else {
            linkedHashSet.remove(wmcVar);
        }
        this.h.postValue(new ArrayList(linkedHashSet));
    }

    @WorkerThread
    public void U(yn7 yn7Var) {
        z();
        this.m.postValue(null);
        Iterator<wmc> it = this.z.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            final wmc next = it.next();
            if (TextUtils.equals(znc.d(next.e(), next.i()), yn7Var.b())) {
                if (yn7Var.a() == 0) {
                    List<wmc> arrayList = this.j.getValue() == null ? new ArrayList<>() : this.j.getValue();
                    arrayList.add(next);
                    this.j.postValue(arrayList);
                    voc.h(arrayList);
                    Z(next);
                    this.u.incrementAndGet();
                    ocd.d0(Boolean.TRUE).D0(pz8.a()).d(new a04() { // from class: com.oplus.aiunit.vision.inc
                        @Override // com.oplus.aiunit.vision.a04
                        public final void accept(Object obj) {
                            MusicDatabase.f().g().c(next);
                        }
                    });
                    it.remove();
                    ofl.a();
                } else if (yn7Var.a() != 509 && !this.A.contains(next)) {
                    this.A.add(next);
                }
            }
        }
        this.f.postValue(this.A);
        if (this.z.isEmpty()) {
            s(true);
        } else if (this.z.size() <= this.A.size()) {
            s(false);
        } else {
            e0();
        }
    }

    @MainThread
    public void V() {
        final List<wmc> value = this.h.getValue();
        if (value == null || value.isEmpty()) {
            f2b.v("MusicInfoRepository", "postSelectedMusicInfo with selected music list is empty");
            return;
        }
        int size = value.size();
        for (int i = 0; i < size; i++) {
            value.get(i).u(i);
        }
        this.z.clear();
        this.z.addAll(value);
        ocd.d0(Boolean.TRUE).D0(pz8.a()).d(new a04() { // from class: com.oplus.aiunit.vision.gnc
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                MusicDatabase.f().g().a(value);
            }
        });
        voc.e(value.size());
        this.u.set(0);
    }

    public void W(MusicProto.RspMusicFiles rspMusicFiles) {
        if (rspMusicFiles.getDataIndex() == 1) {
            this.x.clear();
            if (this.p) {
                this.q = true;
                this.n.postValue(Boolean.TRUE);
            }
        }
        int musicFilesCount = rspMusicFiles.getMusicFilesCount();
        for (int i = 0; i < musicFilesCount; i++) {
            MusicProto.MusicFileInfo musicFiles = rspMusicFiles.getMusicFiles(i);
            wmc wmcVar = new wmc();
            wmcVar.v(this.v);
            wmcVar.t(0L);
            wmcVar.y(musicFiles.getMusicTitle());
            wmcVar.q(musicFiles.getMusicArtist());
            wmcVar.p(musicFiles.getMusicAlbum());
            wmcVar.x(0);
            wmcVar.w("");
            wmcVar.r(musicFiles.getMusicName());
            if (!this.x.contains(wmcVar)) {
                this.x.add(wmcVar);
            }
        }
        if (rspMusicFiles.getDataIndex() == rspMusicFiles.getPackTotal()) {
            this.j.postValue(new ArrayList(this.x));
            f2b.c("MusicInfoRepository", "loading music finish with size: " + rspMusicFiles.getDataIndex());
            if (this.p) {
                this.q = false;
                if (!this.r) {
                    this.n.postValue(Boolean.FALSE);
                    this.p = false;
                }
                x();
            }
            f2b.c("MusicInfoRepository", "loading music finish remainSize: " + this.t.get() + ", totalSize: " + this.x.size());
            if (this.t.get() == -1 || this.t.get() >= this.x.size()) {
                return;
            }
            if (ulc.a(this.v).b5()) {
                int size = this.x.size() - this.t.get();
                iin.e(BaseApplication.a().getResources().getQuantityString(com.heytap.health.watch.music.R$plurals.watch_music_delete_fail_toast, size, Integer.valueOf(size)));
            }
            this.t.set(-1);
        }
    }

    public void X(MusicProto.RspSyncMusicBook rspSyncMusicBook) {
        List<wmc> arrayList;
        if (rspSyncMusicBook.getDataIndex() == 1) {
            this.y.clear();
            if (this.p) {
                this.r = true;
                this.n.postValue(Boolean.TRUE);
            }
        }
        int musicBookCount = rspSyncMusicBook.getMusicBookCount();
        for (int i = 0; i < musicBookCount; i++) {
            MusicProto.MusicBookInfo musicBook = rspSyncMusicBook.getMusicBook(i);
            if (this.y.containsKey(musicBook.getMusicBookName())) {
                arrayList = this.y.get(musicBook.getMusicBookName());
            } else {
                arrayList = new ArrayList<>();
                this.y.put(musicBook.getMusicBookName(), arrayList);
            }
            int bookFileCount = musicBook.getBookFileCount();
            for (int i2 = 0; i2 < bookFileCount; i2++) {
                MusicProto.BookFileInfo bookFile = musicBook.getBookFile(i2);
                wmc wmcVar = new wmc();
                wmcVar.v(this.v);
                wmcVar.t(0L);
                wmcVar.y(bookFile.getMusicTitle());
                wmcVar.q(bookFile.getMusicArtist());
                wmcVar.p("");
                wmcVar.x(0);
                wmcVar.w("");
                wmcVar.r(bookFile.getMusicName());
                if (!arrayList.contains(wmcVar)) {
                    arrayList.add(wmcVar);
                }
            }
        }
        if (rspSyncMusicBook.getDataIndex() == rspSyncMusicBook.getPackTotal()) {
            this.k.postValue(new LinkedHashMap(this.y));
            f2b.c("MusicInfoRepository", "loading playlist finish with size: " + rspSyncMusicBook.getDataIndex());
            if (this.p) {
                this.r = false;
                if (this.q) {
                    return;
                }
                this.n.postValue(Boolean.FALSE);
                this.p = false;
            }
        }
    }

    public final void Y() {
        this.h.addSource(this.d, new Observer() { // from class: com.oplus.aiunit.vision.enc
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.L((List) obj);
            }
        });
        this.i.addSource(this.j, new Observer() { // from class: com.oplus.aiunit.vision.fnc
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.M((List) obj);
            }
        });
    }

    public void Z(wmc wmcVar) {
        this.A.remove(wmcVar);
        if (this.A.isEmpty()) {
            this.g.postValue(Boolean.FALSE);
        }
        this.f.postValue(this.A);
    }

    public void a0(String str, wmc wmcVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(wmcVar);
        b0(str, arrayList);
    }

    public void b0(String str, List<wmc> list) {
        Map<String, List<wmc>> linkedHashMap = this.k.getValue() == null ? new LinkedHashMap<>() : this.k.getValue();
        if (linkedHashMap.containsKey(str)) {
            List<wmc> arrayList = linkedHashMap.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            arrayList.removeAll(list);
            linkedHashMap.put(str, arrayList);
            voc.i(linkedHashMap);
            this.k.postValue(linkedHashMap);
        }
    }

    public void c0(String str, String str2) {
        Map<String, List<wmc>> linkedHashMap = this.k.getValue() == null ? new LinkedHashMap<>() : this.k.getValue();
        if (linkedHashMap.containsKey(str)) {
            linkedHashMap.put(str2, linkedHashMap.get(str));
            linkedHashMap.remove(str);
            voc.i(linkedHashMap);
            this.k.postValue(linkedHashMap);
        }
    }

    public void d0(boolean z) {
        this.o = z;
    }

    public void e0() {
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.cnc
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                this.i.N();
            }
        });
    }

    @SuppressLint({"CheckResult"})
    public void f0() {
        if (zde.j(14, rj8.c)) {
            ocd.d0(1).D0(pz8.c()).b(new a04() { // from class: com.oplus.aiunit.vision.ymc
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) throws Throwable {
                    this.i.O((Integer) obj);
                }
            }, new a04() { // from class: com.oplus.aiunit.vision.anc
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) {
                    f2b.g("MusicInfoRepository", ((Throwable) obj).getMessage());
                }
            });
        } else {
            f2b.o("MusicInfoRepository", "[startScanLocalMusicInfo] --> no storage permission, return");
        }
    }

    public void g0() {
        if (this.o) {
            if (this.z.isEmpty()) {
                A();
            } else {
                f2b.c("MusicInfoRepository", "has music in transferring list");
            }
        }
    }

    public void q(String str, List<wmc> list) {
        Map<String, List<wmc>> linkedHashMap = this.k.getValue() == null ? new LinkedHashMap<>() : this.k.getValue();
        if (linkedHashMap.containsKey(str)) {
            List<wmc> list2 = linkedHashMap.get(str);
            LinkedHashSet linkedHashSet = list2 == null ? new LinkedHashSet() : new LinkedHashSet(list2);
            linkedHashSet.addAll(list);
            linkedHashMap.put(str, new ArrayList(linkedHashSet));
            voc.i(linkedHashMap);
            this.k.postValue(linkedHashMap);
        }
    }

    public void r() {
        this.m.postValue(null);
        if (!this.z.isEmpty()) {
            for (wmc wmcVar : this.z) {
                if (!this.A.contains(wmcVar)) {
                    this.A.add(wmcVar);
                }
            }
            this.f.postValue(this.A);
            this.g.postValue(Boolean.TRUE);
        }
        f2b.c("MusicInfoRepository", "all fail");
    }

    public final void s(boolean z) {
        if (z) {
            g0();
        } else {
            this.g.postValue(Boolean.TRUE);
        }
    }

    @MainThread
    public void t() {
        this.z.clear();
        ocd.d0(Boolean.TRUE).D0(pz8.a()).d(new a04() { // from class: com.oplus.aiunit.vision.dnc
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.J((Boolean) obj);
            }
        });
        yn7 value = this.m.getValue();
        if (value != null) {
            lo4.devicePrimary.fileApi.cancelFile(value.h());
        }
        z();
        B();
    }

    public void u(final wmc wmcVar) {
        if (this.z.isEmpty()) {
            f2b.v("MusicInfoRepository", "cancel single music file with empty");
            return;
        }
        yn7 value = this.m.getValue();
        if (value != null) {
            if (value.b().equalsIgnoreCase(znc.d(wmcVar.e(), wmcVar.i()))) {
                lo4.devicePrimary.fileApi.cancelFile(value.h());
                z();
            }
        }
        this.z.remove(wmcVar);
        ocd.d0(Boolean.TRUE).D0(pz8.a()).d(new a04() { // from class: com.oplus.aiunit.vision.hnc
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                MusicDatabase.f().g().c(wmcVar);
            }
        });
        Z(wmcVar);
    }

    public boolean v() {
        int iF = F();
        if (iF == -1) {
            f2b.o("MusicInfoRepository", "[checkBattery] with null device battery");
            return false;
        }
        if (iF >= 30) {
            return true;
        }
        iin.e(jf8.a().getResources().getString(com.heytap.health.watch.music.R$string.watch_music_charge_low_fail_toast));
        return false;
    }

    public boolean w() {
        Integer value = this.l.getValue();
        if (value == null) {
            f2b.v("MusicInfoRepository", "checkStorage with empty storageSize");
            return false;
        }
        List<wmc> value2 = this.h.getValue();
        if (value2 == null || value2.isEmpty()) {
            return true;
        }
        Iterator<wmc> it = value2.iterator();
        double dK = AudioStats.AUDIO_AMPLITUDE_NONE;
        while (it.hasNext()) {
            dK += it.next().k();
        }
        f2b.c("MusicInfoRepository", "storage is " + value + "; size is " + dK);
        return ((double) value.intValue()) > dK;
    }

    public final void x() {
        if (this.z.isEmpty()) {
            f2b.o("MusicInfoRepository", "checkTransferringList with empty db records");
            return;
        }
        Iterator<wmc> it = this.z.iterator();
        while (it.hasNext()) {
            final wmc next = it.next();
            if (this.x.contains(next)) {
                f2b.c("MusicInfoRepository", "checkTransferringList with duplicate music: " + next);
                it.remove();
                ocd.d0(Boolean.TRUE).D0(pz8.a()).d(new a04() { // from class: com.oplus.aiunit.vision.zmc
                    @Override // com.oplus.aiunit.vision.a04
                    public final void accept(Object obj) {
                        MusicDatabase.f().g().c(next);
                    }
                });
                Z(next);
            }
        }
    }

    public void y(List<wmc> list, boolean z) {
        LinkedHashSet linkedHashSet = this.h.getValue() == null ? new LinkedHashSet() : new LinkedHashSet(this.h.getValue());
        if (z) {
            List<wmc> value = this.j.getValue();
            if (value == null || value.isEmpty()) {
                linkedHashSet.addAll(list);
            } else {
                for (wmc wmcVar : list) {
                    if (!value.contains(wmcVar)) {
                        linkedHashSet.add(wmcVar);
                    }
                }
            }
        } else {
            linkedHashSet.removeAll(list);
        }
        this.h.postValue(new ArrayList(linkedHashSet));
    }

    public final void z() {
        woc.c(this.B);
        this.B = null;
    }
}
