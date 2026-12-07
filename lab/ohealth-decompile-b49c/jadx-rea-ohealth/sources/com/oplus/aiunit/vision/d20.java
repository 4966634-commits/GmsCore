package com.oplus.aiunit.vision;

import android.content.ComponentName;
import android.text.TextUtils;
import androidx.media3.datasource.cache.ContentMetadata;
import com.heytap.health.watch.colorconnect.client.file.bean.FileListTaskProcess;
import com.heytap.health.watch.watchface.business.main.bean.WatchFaceBean;
import com.heytap.health.watch.watchface.datamanager.common.ConfigHolder;
import com.heytap.health.watch.watchface.proto.Proto;
import java.io.File;
import java.util.List;

/* loaded from: classes2.dex */
public class d20 {

    public class a extends s6 {
        public final /* synthetic */ bed e;
        public final /* synthetic */ boolean f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Proto.WatchFaceMessage watchFaceMessage, bed bedVar, boolean z) {
            super(watchFaceMessage);
            this.e = bedVar;
            this.f = z;
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void a() {
            this.e.onNext("");
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void b(int i) {
            if (this.f) {
                grf.a(i);
            }
        }
    }

    public class b extends s6 {
        public final /* synthetic */ vki e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Proto.WatchFaceMessage watchFaceMessage, vki vkiVar) {
            super(watchFaceMessage);
            this.e = vkiVar;
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void a() {
            this.e.onSuccess(Boolean.TRUE);
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void b(int i) {
            this.e.onError(new Throwable("deleteMemoryAlbumFiles onError()"));
        }
    }

    public class c extends s6 {
        public final /* synthetic */ vki e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Proto.WatchFaceMessage watchFaceMessage, vki vkiVar) {
            super(watchFaceMessage);
            this.e = vkiVar;
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void a() {
            this.e.onSuccess(Boolean.TRUE);
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void b(int i) {
            grf.a(i);
            this.e.onError(new Throwable("replaceAlbumDir onSendFail()"));
        }
    }

    public class d extends s6 {
        public final /* synthetic */ ComponentName e;
        public final /* synthetic */ int f;
        public final /* synthetic */ vki g;
        public final /* synthetic */ boolean h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Proto.WatchFaceMessage watchFaceMessage, ComponentName componentName, int i, vki vkiVar, boolean z) {
            super(watchFaceMessage);
            this.e = componentName;
            this.f = i;
            this.g = vkiVar;
            this.h = z;
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void a() {
            d20.this.s(this.e, this.f);
            this.g.onSuccess(Boolean.TRUE);
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void b(int i) {
            if (this.h) {
                grf.a(i);
            }
            this.g.onError(new Throwable("changeAlbumStyle onSendFail()"));
        }
    }

    public static class e {
        public static final d20 a = new d20();
    }

    public static /* synthetic */ void d(bed bedVar, FileListTaskProcess fileListTaskProcess) {
        if (fileListTaskProcess.i() != FileListTaskProcess.FileStatus.ONE_ERROR) {
            bedVar.onNext(fileListTaskProcess.h());
            return;
        }
        if (TextUtils.equals(fileListTaskProcess.g(), "ERROR_FT_USER_LOCKED")) {
            bedVar.onError(new Throwable("ERROR_FT_USER_LOCKED"));
            return;
        }
        bedVar.onError(new Throwable("send album failed filePath " + fileListTaskProcess.h()));
    }

    public static d20 l() {
        return e.a;
    }

    public void h(final int i, eli<Boolean> eliVar, final boolean z) {
        final String strH = hto.k().h();
        lki.f(new gli() { // from class: com.oplus.aiunit.vision.a20
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) throws Throwable {
                this.a.m(strH, i, z, vkiVar);
            }
        }).y(mqh.d()).t(oc0.b()).a(eliVar);
    }

    public void i(boolean z) {
        File[] fileArrListFiles;
        File file = new File(hto.k().i());
        if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                String name = file2.getName();
                if ((z && name != null && name.startsWith(ContentMetadata.KEY_CUSTOM_PREFIX)) || (!z && name != null && name.startsWith("memory_"))) {
                    f2b.c("AlbumEventHelper", file2.getAbsolutePath() + " delete result = " + file2.delete());
                }
            }
        }
    }

    public void j(final List<String> list, final boolean z, final bed<String> bedVar, final boolean z2) {
        lki.f(new gli() { // from class: com.oplus.aiunit.vision.b20
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) throws Throwable {
                this.a.n(z, list, bedVar, z2, vkiVar);
            }
        }).y(mqh.d()).t(oc0.b()).v();
    }

    public void k(eli eliVar) {
        lki.f(new gli() { // from class: com.oplus.aiunit.vision.x10
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) throws Throwable {
                this.a.o(vkiVar);
            }
        }).y(mqh.d()).t(oc0.b()).a(eliVar);
    }

    public final /* synthetic */ void m(String str, int i, boolean z, vki vkiVar) throws Throwable {
        ComponentName componentNameB = cvo.b(str);
        if (componentNameB == null) {
            vkiVar.onError(new Throwable("changeAlbumStyle componentName==null onSendFail()"));
            return;
        }
        Proto.WatchFacesActionEvent.Builder builderNewBuilder = Proto.WatchFacesActionEvent.newBuilder();
        Proto.WatchFace.Builder builderNewBuilder2 = Proto.WatchFace.newBuilder();
        builderNewBuilder2.setWatchFaceKey(str);
        builderNewBuilder2.setStyleIndex(i);
        builderNewBuilder.setPresent(str);
        builderNewBuilder.setWatchFace(builderNewBuilder2.build());
        Proto.WatchFaceMessage watchFaceMessageC = rvo.c(4, Proto.MessageBody.newBuilder().setActionEvent(builderNewBuilder.build()).build());
        e6c.b().i(watchFaceMessageC, new d(watchFaceMessageC, componentNameB, i, vkiVar, z));
    }

    public final /* synthetic */ void n(boolean z, List list, bed bedVar, boolean z2, vki vkiVar) throws Throwable {
        Proto.AlbumEvent.Builder builderNewBuilder = Proto.AlbumEvent.newBuilder();
        builderNewBuilder.setEventType(1);
        builderNewBuilder.setCurrentAlbum(ConfigHolder.CUSTOM_ALBUM);
        builderNewBuilder.setIsSelectAll(z);
        if (list != null) {
            builderNewBuilder.addAllImageNames(list);
        }
        Proto.WatchFaceMessage watchFaceMessageC = rvo.c(5, Proto.MessageBody.newBuilder().setAlbumEvent(builderNewBuilder.build()).build());
        e6c.b().i(watchFaceMessageC, new a(watchFaceMessageC, bedVar, z2));
        vkiVar.onSuccess(Boolean.TRUE);
    }

    public final /* synthetic */ void o(vki vkiVar) throws Throwable {
        Proto.AlbumEvent.Builder builderNewBuilder = Proto.AlbumEvent.newBuilder();
        builderNewBuilder.setEventType(1);
        builderNewBuilder.setCurrentAlbum(ConfigHolder.MEMORY_ALBUM);
        Proto.WatchFaceMessage watchFaceMessageC = rvo.c(5, Proto.MessageBody.newBuilder().setAlbumEvent(builderNewBuilder.build()).build());
        e6c.b().i(watchFaceMessageC, new b(watchFaceMessageC, vkiVar));
    }

    public final /* synthetic */ void p(boolean z, vki vkiVar) throws Throwable {
        Proto.AlbumEvent.Builder builderNewBuilder = Proto.AlbumEvent.newBuilder();
        builderNewBuilder.setEventType(3);
        builderNewBuilder.setCurrentAlbum(z ? ConfigHolder.CUSTOM_ALBUM : ConfigHolder.MEMORY_ALBUM);
        builderNewBuilder.setWatchfaceKey(hto.k().h());
        Proto.WatchFaceMessage watchFaceMessageC = rvo.c(5, Proto.MessageBody.newBuilder().setAlbumEvent(builderNewBuilder.build()).build());
        e6c.b().i(watchFaceMessageC, new c(watchFaceMessageC, vkiVar));
    }

    public void q(final boolean z, eli<Boolean> eliVar) {
        lki.f(new gli() { // from class: com.oplus.aiunit.vision.c20
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) throws Throwable {
                this.a.p(z, vkiVar);
            }
        }).y(mqh.d()).t(oc0.b()).a(eliVar);
    }

    public io.reactivex.rxjava3.disposables.a r(List<String> list, String str, final bed<String> bedVar) {
        io.reactivex.rxjava3.disposables.a aVarT = rlp.l().B(list, str).y(mqh.d()).n(mqh.d()).t(new a04() { // from class: com.oplus.aiunit.vision.y10
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                d20.d(bedVar, (FileListTaskProcess) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.z10
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                bedVar.onError((Throwable) obj);
            }
        });
        if (aVarT == null) {
            bedVar.onError(new Throwable("disposable == null"));
        }
        return aVarT;
    }

    public final void s(ComponentName componentName, int i) {
        for (WatchFaceBean watchFaceBean : hto.k().p()) {
            if (TextUtils.equals(componentName.getPackageName(), watchFaceBean.getPackageName()) && TextUtils.equals(componentName.getClassName(), watchFaceBean.getServiceName())) {
                watchFaceBean.setCurrentStyleIndex(i);
                watchFaceBean.setCurrent(true);
            } else {
                watchFaceBean.setCurrent(false);
            }
        }
    }

    public d20() {
    }
}
