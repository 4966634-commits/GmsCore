package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\tR\u001a\u0010\u0010\u001a\u00020\u000b8\u0006X\u0086D¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0013\u001a\n \u0011*\u0004\u0018\u00010\u000b0\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0012\u0010\rR\u0017\u0010\u0015\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\r\u001a\u0004\b\u0014\u0010\u000fR\u0016\u0010\u0018\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0017R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/d43;", "", "<init>", "()V", "", "f", "Lcom/oplus/aiunit/vision/d43$b;", "loadResourceListener", "g", "(Lcom/oplus/aiunit/vision/d43$b;)V", CmcdData.STREAMING_FORMAT_HLS, "", "b", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "OBB_TYPE", "kotlin.jvm.PlatformType", "c", "CERVICAL_VERTEBRAE_RESOURCE_PATH", "e", "RESOURCE_PATH", "", "Z", "isDownloading", "", "Ljava/util/List;", "mListeners", "Lcom/oplus/aiunit/vision/d43$b;", "mLoadListener", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class d43 {

    @NotNull
    public static final d43 a = new d43();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final String OBB_TYPE = "CervicalVertebrae";

    /* renamed from: c, reason: from kotlin metadata */
    public static final String CERVICAL_VERTEBRAE_RESOURCE_PATH;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final String RESOURCE_PATH;

    /* renamed from: e, reason: from kotlin metadata */
    public static boolean isDownloading;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<b> mListeners;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final b mLoadListener;

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/oplus/aiunit/vision/d43$a", "Lcom/oplus/aiunit/vision/d43$b;", "", "progress", "", "onProgress", "(F)V", "onComplete", "()V", "", "throwable", "onError", "(Ljava/lang/Throwable;)V", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCervicalVertebraeResourceRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CervicalVertebraeResourceRepository.kt\ncom/heytap/health/cervical_vertebra/repository/CervicalVertebraeResourceRepository$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,87:1\n1869#2,2:88\n1869#2,2:90\n1869#2,2:92\n*S KotlinDebug\n*F\n+ 1 CervicalVertebraeResourceRepository.kt\ncom/heytap/health/cervical_vertebra/repository/CervicalVertebraeResourceRepository$1\n*L\n22#1:88,2\n30#1:90,2\n38#1:92,2\n*E\n"})
    public static final class a implements b {
        @Override // com.oplus.aiunit.vision.d43.b
        public void onComplete() {
            synchronized (d43.mListeners) {
                try {
                    Iterator it = d43.mListeners.iterator();
                    while (it.hasNext()) {
                        ((b) it.next()).onComplete();
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.oplus.aiunit.vision.d43.b
        public void onError(Throwable throwable) {
            synchronized (d43.mListeners) {
                try {
                    Iterator it = d43.mListeners.iterator();
                    while (it.hasNext()) {
                        ((b) it.next()).onError(throwable);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.oplus.aiunit.vision.d43.b
        public void onProgress(float progress) {
            synchronized (d43.mListeners) {
                try {
                    Iterator it = d43.mListeners.iterator();
                    while (it.hasNext()) {
                        ((b) it.next()).onProgress(progress);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/d43$b;", "", "", "progress", "", "onProgress", "(F)V", "onComplete", "()V", "", "throwable", "onError", "(Ljava/lang/Throwable;)V", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void onComplete();

        void onError(@Nullable Throwable throwable);

        void onProgress(float progress);
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T> implements a04 {
        public static final c<T> i = new c<>();

        public final void a(float f) {
            l33.INSTANCE.b("[preloadResource] process " + f);
            d43.mLoadListener.onProgress(f);
            if (f == 100.0f) {
                d43.isDownloading = false;
                d43.mLoadListener.onComplete();
            }
        }

        @Override // com.oplus.aiunit.vision.a04
        public /* bridge */ /* synthetic */ void accept(Object obj) {
            a(((Number) obj).floatValue());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d<T> implements a04 {
        public static final d<T> i = new d<>();

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable th) {
            d43.isDownloading = false;
            d43.mLoadListener.onError(th);
        }
    }

    static {
        String str = t20.c.a;
        CERVICAL_VERTEBRAE_RESOURCE_PATH = str;
        RESOURCE_PATH = str + "/resource/CervicalVertebrae";
        mListeners = new ArrayList();
        mLoadListener = new a();
    }

    @NotNull
    public final String d() {
        return OBB_TYPE;
    }

    @NotNull
    public final String e() {
        return RESOURCE_PATH;
    }

    @SuppressLint({"CheckResult"})
    public final void f() {
        if (isDownloading) {
            return;
        }
        isDownloading = true;
        t20.c.f(CERVICAL_VERTEBRAE_RESOURCE_PATH, OBB_TYPE, c.i, d.i);
    }

    public final void g(@NotNull b loadResourceListener) {
        Intrinsics.checkNotNullParameter(loadResourceListener, "loadResourceListener");
        List<b> list = mListeners;
        synchronized (list) {
            list.add(loadResourceListener);
        }
    }

    public final void h(@NotNull b loadResourceListener) {
        Intrinsics.checkNotNullParameter(loadResourceListener, "loadResourceListener");
        List<b> list = mListeners;
        synchronized (list) {
            list.remove(loadResourceListener);
        }
    }
}
