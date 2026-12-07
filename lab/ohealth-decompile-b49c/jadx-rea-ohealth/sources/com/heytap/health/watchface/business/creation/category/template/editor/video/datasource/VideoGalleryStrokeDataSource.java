package com.heytap.health.watchface.business.creation.category.template.editor.video.datasource;

import android.content.Context;
import android.content.ServiceConnection;
import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.core.content.FileProvider;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.yr6;
import com.oplus.gallery.openapi.OpenApiConstants;
import com.oplus.gallery.openapi.stroke.ExtAnimatedStrokeRequest;
import com.oplus.gallery.openapi.stroke.ExtAnimatedStrokeResult;
import com.oplus.gallery.openapi.stroke.IExtGalleryStrokeOpenService;
import com.oplus.wearable.linkservice.common.parcel.DeviceInfo;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 &2\u00020\u0001:\u0003\u001d \u001aB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0082@¢\u0006\u0004\b\u0017\u0010\bJ\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0082@¢\u0006\u0004\b\u0019\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/video/datasource/VideoGalleryStrokeDataSource;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/datasource/VideoGalleryStrokeDataSource$c;", "j", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/gallery/openapi/stroke/ExtAnimatedStrokeRequest;", "request", "Lcom/oplus/gallery/openapi/stroke/ExtAnimatedStrokeResult;", CmcdData.STREAM_TYPE_LIVE, "(Lcom/oplus/gallery/openapi/stroke/ExtAnimatedStrokeRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/io/File;", "file", "Landroid/net/Uri;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/io/File;)Landroid/net/Uri;", "", "k", "()V", "Lcom/oplus/gallery/openapi/stroke/IExtGalleryStrokeOpenService;", CmcdData.STREAMING_FORMAT_HLS, "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/datasource/VideoGalleryStrokeDataSource$b;", "g", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "Lkotlinx/coroutines/sync/Mutex;", "b", "Lkotlinx/coroutines/sync/Mutex;", "bindMutex", "c", "Ljava/lang/Object;", "bindLock", "d", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/datasource/VideoGalleryStrokeDataSource$b;", "galleryConnection", "e", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVideoGalleryStrokeDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoGalleryStrokeDataSource.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/datasource/VideoGalleryStrokeDataSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,347:1\n1#2:348\n116#3,11:349\n*S KotlinDebug\n*F\n+ 1 VideoGalleryStrokeDataSource.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/datasource/VideoGalleryStrokeDataSource\n*L\n205#1:349,11\n*E\n"})
/* loaded from: classes2.dex */
public final class VideoGalleryStrokeDataSource {
    public static final int f = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Mutex bindMutex;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Object bindLock;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public volatile GalleryConnection galleryConnection;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/video/datasource/VideoGalleryStrokeDataSource$b;", "", "Landroid/content/ServiceConnection;", "connection", "Lcom/oplus/gallery/openapi/stroke/IExtGalleryStrokeOpenService;", NotificationCompat.CATEGORY_SERVICE, "<init>", "(Landroid/content/ServiceConnection;Lcom/oplus/gallery/openapi/stroke/IExtGalleryStrokeOpenService;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/ServiceConnection;", "()Landroid/content/ServiceConnection;", "b", "Lcom/oplus/gallery/openapi/stroke/IExtGalleryStrokeOpenService;", "()Lcom/oplus/gallery/openapi/stroke/IExtGalleryStrokeOpenService;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.video.datasource.VideoGalleryStrokeDataSource$b, reason: from toString */
    public static final /* data */ class GalleryConnection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ServiceConnection connection;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IExtGalleryStrokeOpenService service;

        public GalleryConnection(@NotNull ServiceConnection connection, @NotNull IExtGalleryStrokeOpenService service) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            Intrinsics.checkNotNullParameter(service, "service");
            this.connection = connection;
            this.service = service;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ServiceConnection getConnection() {
            return this.connection;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final IExtGalleryStrokeOpenService getService() {
            return this.service;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GalleryConnection)) {
                return false;
            }
            GalleryConnection galleryConnection = (GalleryConnection) other;
            return Intrinsics.areEqual(this.connection, galleryConnection.connection) && Intrinsics.areEqual(this.service, galleryConnection.service);
        }

        public int hashCode() {
            return (this.connection.hashCode() * 31) + this.service.hashCode();
        }

        @NotNull
        public String toString() {
            return "GalleryConnection(connection=" + this.connection + ", service=" + this.service + ")";
        }
    }

    public VideoGalleryStrokeDataSource(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.bindMutex = MutexKt.Mutex$default(false, 1, null);
        this.bindLock = new Object();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(Continuation<? super GalleryConnection> continuation) {
        VideoGalleryStrokeDataSource$connectGalleryService$1 videoGalleryStrokeDataSource$connectGalleryService$1;
        long j;
        Object objM4889constructorimpl;
        Throwable thM4892exceptionOrNullimpl;
        if (continuation instanceof VideoGalleryStrokeDataSource$connectGalleryService$1) {
            videoGalleryStrokeDataSource$connectGalleryService$1 = (VideoGalleryStrokeDataSource$connectGalleryService$1) continuation;
            int i = videoGalleryStrokeDataSource$connectGalleryService$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                videoGalleryStrokeDataSource$connectGalleryService$1.label = i - Integer.MIN_VALUE;
            } else {
                videoGalleryStrokeDataSource$connectGalleryService$1 = new VideoGalleryStrokeDataSource$connectGalleryService$1(this, continuation);
            }
        }
        Object objM6362withTimeoutKLykuaI = videoGalleryStrokeDataSource$connectGalleryService$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = videoGalleryStrokeDataSource$connectGalleryService$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objM6362withTimeoutKLykuaI);
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                Result.Companion companion = Result.INSTANCE;
                Duration.Companion companion2 = Duration.INSTANCE;
                long duration = DurationKt.toDuration(DeviceInfo.GATT_CONNECT_SHORT_TIMEOUT, DurationUnit.MILLISECONDS);
                VideoGalleryStrokeDataSource$connectGalleryService$2$1 videoGalleryStrokeDataSource$connectGalleryService$2$1 = new VideoGalleryStrokeDataSource$connectGalleryService$2$1(jCurrentTimeMillis, this, null);
                videoGalleryStrokeDataSource$connectGalleryService$1.L$0 = SpillingKt.nullOutSpilledVariable(this);
                videoGalleryStrokeDataSource$connectGalleryService$1.J$0 = jCurrentTimeMillis;
                videoGalleryStrokeDataSource$connectGalleryService$1.I$0 = 0;
                videoGalleryStrokeDataSource$connectGalleryService$1.label = 1;
                objM6362withTimeoutKLykuaI = TimeoutKt.m6362withTimeoutKLykuaI(duration, videoGalleryStrokeDataSource$connectGalleryService$2$1, videoGalleryStrokeDataSource$connectGalleryService$1);
                if (objM6362withTimeoutKLykuaI == coroutine_suspended) {
                    return coroutine_suspended;
                }
                j = jCurrentTimeMillis;
            } catch (Throwable th) {
                th = th;
                j = jCurrentTimeMillis;
                Result.Companion companion3 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                if (thM4892exceptionOrNullimpl == null) {
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = videoGalleryStrokeDataSource$connectGalleryService$1.J$0;
            try {
                ResultKt.throwOnFailure(objM6362withTimeoutKLykuaI);
            } catch (Throwable th2) {
                th = th2;
                Result.Companion companion32 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                if (thM4892exceptionOrNullimpl == null) {
                }
            }
        }
        objM4889constructorimpl = Result.m4889constructorimpl((GalleryConnection) objM6362withTimeoutKLykuaI);
        thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl == null) {
            return objM4889constructorimpl;
        }
        if (thM4892exceptionOrNullimpl instanceof TimeoutCancellationException) {
            yr6.a.c("VideoGalleryStrokeDS", "bindService timeout 8000ms elapsed=" + (System.currentTimeMillis() - j) + "ms");
            return null;
        }
        yr6.a.c("VideoGalleryStrokeDS", "bindService failed: " + thM4892exceptionOrNullimpl.getMessage() + " elapsed=" + (System.currentTimeMillis() - j) + "ms");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00b5 A[Catch: all -> 0x0033, TryCatch #2 {all -> 0x0033, blocks: (B:13:0x002e, B:54:0x00b1, B:56:0x00b5, B:57:0x00c1, B:58:0x00c3, B:60:0x00c8, B:61:0x00c9, B:66:0x00dc, B:67:0x00dd, B:59:0x00c4), top: B:77:0x002e, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c1 A[Catch: all -> 0x0033, TryCatch #2 {all -> 0x0033, blocks: (B:13:0x002e, B:54:0x00b1, B:56:0x00b5, B:57:0x00c1, B:58:0x00c3, B:60:0x00c8, B:61:0x00c9, B:66:0x00dc, B:67:0x00dd, B:59:0x00c4), top: B:77:0x002e, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(Continuation<? super IExtGalleryStrokeOpenService> continuation) throws Throwable {
        VideoGalleryStrokeDataSource$ensureGalleryService$1 videoGalleryStrokeDataSource$ensureGalleryService$1;
        Mutex mutex;
        int i;
        IExtGalleryStrokeOpenService service;
        Mutex mutex2;
        IExtGalleryStrokeOpenService service2;
        GalleryConnection galleryConnection;
        if (continuation instanceof VideoGalleryStrokeDataSource$ensureGalleryService$1) {
            videoGalleryStrokeDataSource$ensureGalleryService$1 = (VideoGalleryStrokeDataSource$ensureGalleryService$1) continuation;
            int i2 = videoGalleryStrokeDataSource$ensureGalleryService$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                videoGalleryStrokeDataSource$ensureGalleryService$1.label = i2 - Integer.MIN_VALUE;
            } else {
                videoGalleryStrokeDataSource$ensureGalleryService$1 = new VideoGalleryStrokeDataSource$ensureGalleryService$1(this, continuation);
            }
        }
        Object obj = videoGalleryStrokeDataSource$ensureGalleryService$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = videoGalleryStrokeDataSource$ensureGalleryService$1.label;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj);
                synchronized (this.bindLock) {
                    GalleryConnection galleryConnection2 = this.galleryConnection;
                    if (galleryConnection2 != null && (service = galleryConnection2.getService()) != null) {
                        yr6.a.b("VideoGalleryStrokeDS", "ensureGalleryService reuse cached service");
                        return service;
                    }
                    mutex = this.bindMutex;
                    videoGalleryStrokeDataSource$ensureGalleryService$1.L$0 = mutex;
                    videoGalleryStrokeDataSource$ensureGalleryService$1.I$0 = 0;
                    videoGalleryStrokeDataSource$ensureGalleryService$1.label = 1;
                    if (mutex.lock(null, videoGalleryStrokeDataSource$ensureGalleryService$1) != coroutine_suspended) {
                        i = 0;
                    }
                    return coroutine_suspended;
                }
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex2 = (Mutex) videoGalleryStrokeDataSource$ensureGalleryService$1.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    galleryConnection = (GalleryConnection) obj;
                    if (galleryConnection != null) {
                        yr6.a.f("VideoGalleryStrokeDS", "ensureGalleryService bind failed");
                        mutex = mutex2;
                        service2 = null;
                    } else {
                        synchronized (this.bindLock) {
                            this.galleryConnection = galleryConnection;
                            Unit unit = Unit.INSTANCE;
                        }
                        yr6.a.d("VideoGalleryStrokeDS", "ensureGalleryService bind ok");
                        service2 = galleryConnection.getService();
                        mutex = mutex2;
                    }
                    mutex.unlock(null);
                    return service2;
                } catch (Throwable th) {
                    th = th;
                    mutex2.unlock(null);
                    throw th;
                }
            }
            i = videoGalleryStrokeDataSource$ensureGalleryService$1.I$0;
            Mutex mutex3 = (Mutex) videoGalleryStrokeDataSource$ensureGalleryService$1.L$0;
            ResultKt.throwOnFailure(obj);
            mutex = mutex3;
            synchronized (this.bindLock) {
                try {
                    GalleryConnection galleryConnection3 = this.galleryConnection;
                    if (galleryConnection3 == null || (service2 = galleryConnection3.getService()) == null) {
                        yr6.a.d("VideoGalleryStrokeDS", "ensureGalleryService bind begin");
                        videoGalleryStrokeDataSource$ensureGalleryService$1.L$0 = mutex;
                        videoGalleryStrokeDataSource$ensureGalleryService$1.I$0 = i;
                        videoGalleryStrokeDataSource$ensureGalleryService$1.I$1 = 0;
                        videoGalleryStrokeDataSource$ensureGalleryService$1.label = 2;
                        Object objG = g(videoGalleryStrokeDataSource$ensureGalleryService$1);
                        if (objG != coroutine_suspended) {
                            mutex2 = mutex;
                            obj = objG;
                            galleryConnection = (GalleryConnection) obj;
                            if (galleryConnection != null) {
                            }
                        }
                        return coroutine_suspended;
                    }
                    yr6.a.b("VideoGalleryStrokeDS", "ensureGalleryService reuse cached service after lock");
                } finally {
                }
            }
            mutex.unlock(null);
            return service2;
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
            mutex2.unlock(null);
            throw th;
        }
    }

    @NotNull
    public final Uri i(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        Uri uriForFile = FileProvider.getUriForFile(this.context, "com.heytap.health.international.watchfacefileprovider", file);
        this.context.grantUriPermission(OpenApiConstants.GALLERY_PACKAGE_NAME, uriForFile, 1);
        yr6.a.d("VideoGalleryStrokeDS", "grantReadUri file=" + file.getAbsolutePath() + " uri=" + uriForFile);
        Intrinsics.checkNotNull(uriForFile);
        return uriForFile;
    }

    @Nullable
    public final Object j(@NotNull Continuation<? super VideoStrokeCapability> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new VideoGalleryStrokeDataSource$queryCapability$2(this, null), continuation);
    }

    public final void k() {
        GalleryConnection galleryConnection;
        Object objM4889constructorimpl;
        synchronized (this.bindLock) {
            galleryConnection = this.galleryConnection;
            if (galleryConnection != null) {
                this.galleryConnection = null;
            } else {
                galleryConnection = null;
            }
        }
        if (galleryConnection == null) {
            yr6.a.d("VideoGalleryStrokeDS", "release skip not bound");
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            this.context.unbindService(galleryConnection.getConnection());
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            yr6.a.f("VideoGalleryStrokeDS", "release unbind failed: " + thM4892exceptionOrNullimpl.getMessage());
        }
        yr6.a.d("VideoGalleryStrokeDS", "release unbound");
    }

    @Nullable
    public final Object l(@NotNull ExtAnimatedStrokeRequest extAnimatedStrokeRequest, @NotNull Continuation<? super ExtAnimatedStrokeResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new VideoGalleryStrokeDataSource$renderAnimatedStroke$2(extAnimatedStrokeRequest, this, null), continuation);
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0017\u001a\u0004\b\u0012\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/video/datasource/VideoGalleryStrokeDataSource$c;", "", "", "supported", "supportDynamic", "", "", "styles", "<init>", "(ZZLjava/util/List;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "c", "()Z", "b", "Ljava/util/List;", "()Ljava/util/List;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.video.datasource.VideoGalleryStrokeDataSource$c, reason: from toString */
    public static final /* data */ class VideoStrokeCapability {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean supported;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean supportDynamic;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Integer> styles;

        public VideoStrokeCapability(boolean z, boolean z2, @NotNull List<Integer> styles) {
            Intrinsics.checkNotNullParameter(styles, "styles");
            this.supported = z;
            this.supportDynamic = z2;
            this.styles = styles;
        }

        @NotNull
        public final List<Integer> a() {
            return this.styles;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getSupportDynamic() {
            return this.supportDynamic;
        }

        /* renamed from: c, reason: from getter */
        public final boolean getSupported() {
            return this.supported;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VideoStrokeCapability)) {
                return false;
            }
            VideoStrokeCapability videoStrokeCapability = (VideoStrokeCapability) other;
            return this.supported == videoStrokeCapability.supported && this.supportDynamic == videoStrokeCapability.supportDynamic && Intrinsics.areEqual(this.styles, videoStrokeCapability.styles);
        }

        public int hashCode() {
            return (((Boolean.hashCode(this.supported) * 31) + Boolean.hashCode(this.supportDynamic)) * 31) + this.styles.hashCode();
        }

        @NotNull
        public String toString() {
            return "VideoStrokeCapability(supported=" + this.supported + ", supportDynamic=" + this.supportDynamic + ", styles=" + this.styles + ")";
        }

        public /* synthetic */ VideoStrokeCapability(boolean z, boolean z2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, (i & 2) != 0 ? false : z2, list);
        }
    }
}
