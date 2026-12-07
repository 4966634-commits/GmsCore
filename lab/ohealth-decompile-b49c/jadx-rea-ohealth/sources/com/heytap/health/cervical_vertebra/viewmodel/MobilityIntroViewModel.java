package com.heytap.health.cervical_vertebra.viewmodel;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.cervical_vertebra.datamodel.DownloadBean;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.d43;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.lio;
import com.oplus.aiunit.vision.pm7;
import io.reactivex.rxjava3.disposables.a;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0007\u0018\u0000 .2\u00020\u0001:\u0002/0B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\u0003J\r\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\u0003J\r\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u0003J\u0015\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0003R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR$\u0010#\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0016\u0010%\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\u001bR\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000b0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u00061"}, d2 = {"Lcom/heytap/health/cervical_vertebra/viewmodel/MobilityIntroViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "", "u", "()Z", "", "x", "z", "t", "Lcom/heytap/health/cervical_vertebra/viewmodel/MobilityIntroViewModel$b;", "listener", CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/health/cervical_vertebra/viewmodel/MobilityIntroViewModel$b;)V", "v", "w", "Lcom/oplus/aiunit/vision/lio;", "j", "Lcom/oplus/aiunit/vision/lio;", "repository", "Ljava/util/concurrent/ConcurrentLinkedDeque;", "Lcom/heytap/health/cervical_vertebra/datamodel/DownloadBean;", "k", "Ljava/util/concurrent/ConcurrentLinkedDeque;", "waitToDownloadMedias", CmcdData.STREAM_TYPE_LIVE, "Z", "videosCached", "", "value", CmcdData.OBJECT_TYPE_MANIFEST, UserInfo.SEX_FEMALE, "y", "()F", "downloadSize", "n", "downloading", "Lio/reactivex/rxjava3/disposables/a;", "o", "Lio/reactivex/rxjava3/disposables/a;", "disposable", "", TtmlNode.TAG_P, "Ljava/util/List;", "downloadListeners", "q", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobilityIntroViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobilityIntroViewModel.kt\ncom/heytap/health/cervical_vertebra/viewmodel/MobilityIntroViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,215:1\n1878#2,3:216\n1869#2,2:219\n*S KotlinDebug\n*F\n+ 1 MobilityIntroViewModel.kt\ncom/heytap/health/cervical_vertebra/viewmodel/MobilityIntroViewModel\n*L\n116#1:216,3\n178#1:219,2\n*E\n"})
/* loaded from: classes8.dex */
public final class MobilityIntroViewModel extends BaseViewModel {

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String r = lio.INSTANCE.a();

    /* renamed from: l, reason: from kotlin metadata */
    public boolean videosCached;

    /* renamed from: m, reason: from kotlin metadata */
    public float downloadSize;

    /* renamed from: n, reason: from kotlin metadata */
    public volatile boolean downloading;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public a disposable;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final lio repository = new lio();

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final ConcurrentLinkedDeque<DownloadBean> waitToDownloadMedias = new ConcurrentLinkedDeque<>();

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final List<b> downloadListeners = new ArrayList();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/heytap/health/cervical_vertebra/viewmodel/MobilityIntroViewModel$a;", "", "<init>", "()V", "", "videoDir", "Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/lang/String;", "TAG", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.cervical_vertebra.viewmodel.MobilityIntroViewModel$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String a() {
            return MobilityIntroViewModel.r;
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/heytap/health/cervical_vertebra/viewmodel/MobilityIntroViewModel$b;", "", "", "onComplete", "()V", "", "fileName", "", "throwable", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/Throwable;)V", "", "progress", "onProgress", "(F)V", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void a(@NotNull String fileName, @NotNull Throwable throwable);

        void onComplete();

        void onProgress(float progress);
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T> implements a04 {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Float process) {
            Intrinsics.checkNotNullParameter(process, "process");
            f2b.c("MobilityIntroViewModel", "[preloadResource] process " + process);
            if (process.floatValue() < 100.0f) {
                Iterator it = MobilityIntroViewModel.this.downloadListeners.iterator();
                while (it.hasNext()) {
                    ((b) it.next()).onProgress(process.floatValue());
                }
            } else {
                MobilityIntroViewModel.this.videosCached = true;
                Iterator it2 = MobilityIntroViewModel.this.downloadListeners.iterator();
                while (it2.hasNext()) {
                    ((b) it2.next()).onComplete();
                }
                MobilityIntroViewModel.this.downloadListeners.clear();
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d<T> implements a04 {
        public d() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            f2b.h("MobilityIntroViewModel", "WfObbResourceUtil.downloadExtension error.", throwable);
            Iterator it = MobilityIntroViewModel.this.downloadListeners.iterator();
            while (it.hasNext()) {
                ((b) it.next()).a("obb", throwable);
            }
        }
    }

    public final void s(@NotNull b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.downloadListeners.add(listener);
    }

    public final void t() {
        for (DownloadBean downloadBean : this.waitToDownloadMedias) {
            pm7.k().g(downloadBean.getUrl());
            a aVar = this.disposable;
            if (aVar != null && !aVar.isDisposed()) {
                aVar.dispose();
            }
            File file = new File(downloadBean.getFilePath());
            if (file.exists()) {
                file.delete();
            }
        }
        this.downloadListeners.clear();
    }

    /* renamed from: u, reason: from getter */
    public final boolean getVideosCached() {
        return this.videosCached;
    }

    public final void v() {
        this.downloadListeners.clear();
    }

    public final void w() {
        f2b.c("MobilityIntroViewModel", "start download");
        this.downloading = true;
        t20.c.f(t20.c.a, d43.a.d(), new c(), new d());
    }

    public final void x() {
        if (new File(r).exists()) {
            this.videosCached = true;
        } else {
            z();
        }
    }

    /* renamed from: y, reason: from getter */
    public final float getDownloadSize() {
        return this.downloadSize;
    }

    public final void z() {
        if (this.downloading) {
            return;
        }
        w();
    }
}
