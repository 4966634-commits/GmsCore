package com.heytap.health.watchface.business.creation.category.template.editor.image.datasource;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import androidx.core.app.NotificationCompat;
import com.heytap.health.watchface.business.creation.category.template.editor.image.datasource.GalleryStrokeDataSource;
import com.oplus.aiunit.vision.yr6;
import com.oplus.gallery.openapi.OpenApiConstants;
import com.oplus.gallery.openapi.stroke.ExtStrokeApi;
import com.oplus.gallery.openapi.stroke.IExtGalleryStrokeOpenService;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/datasource/GalleryStrokeDataSource$b;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/heytap/health/watchface/business/creation/category/template/editor/image/datasource/GalleryStrokeDataSource$b;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.image.datasource.GalleryStrokeDataSource$connectGalleryService$2$1", f = "GalleryStrokeDataSource.kt", i = {0, 0}, l = {331}, m = "invokeSuspend", n = {"$this$withTimeout", "$i$f$suspendCancellableCoroutine"}, s = {"L$0", "I$0"})
@SourceDebugExtension({"SMAP\nGalleryStrokeDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GalleryStrokeDataSource.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/datasource/GalleryStrokeDataSource$connectGalleryService$2$1\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,330:1\n351#2,11:331\n*S KotlinDebug\n*F\n+ 1 GalleryStrokeDataSource.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/datasource/GalleryStrokeDataSource$connectGalleryService$2$1\n*L\n218#1:331,11\n*E\n"})
/* loaded from: classes2.dex */
public final class GalleryStrokeDataSource$connectGalleryService$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GalleryStrokeDataSource.GalleryConnection>, Object> {
    final /* synthetic */ long $startMs;
    final /* synthetic */ GalleryStrokeDataSource $this_runCatching;
    int I$0;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nGalleryStrokeDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GalleryStrokeDataSource.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/datasource/GalleryStrokeDataSource$connectGalleryService$2$1$1$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,330:1\n1#2:331\n*E\n"})
    public static final class a implements Function1<Throwable, Unit> {
        public final /* synthetic */ Ref.BooleanRef i;
        public final /* synthetic */ GalleryStrokeDataSource j;
        public final /* synthetic */ b k;
        public final /* synthetic */ CoroutineScope l;

        public a(Ref.BooleanRef booleanRef, GalleryStrokeDataSource galleryStrokeDataSource, b bVar, CoroutineScope coroutineScope) {
            this.i = booleanRef;
            this.j = galleryStrokeDataSource;
            this.k = bVar;
            this.l = coroutineScope;
        }

        public final void a(Throwable th) {
            Object objM4889constructorimpl;
            if (this.i.element) {
                yr6.a.d("GalleryStrokeDataSource", "bindService cancelled before connected");
                Object obj = this.j.bindLock;
                GalleryStrokeDataSource galleryStrokeDataSource = this.j;
                b bVar = this.k;
                synchronized (obj) {
                    GalleryStrokeDataSource.GalleryConnection galleryConnection = galleryStrokeDataSource.galleryConnection;
                    if ((galleryConnection != null ? galleryConnection.getConnection() : null) != bVar) {
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            galleryStrokeDataSource.context.unbindService(bVar);
                            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th2) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th2));
                        }
                        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                        if (thM4892exceptionOrNullimpl != null) {
                            yr6.a.f("GalleryStrokeDataSource", "unbind on cancel failed: " + thM4892exceptionOrNullimpl.getMessage());
                        }
                        Unit unit = Unit.INSTANCE;
                    } else {
                        Unit unit2 = Unit.INSTANCE;
                    }
                }
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            a(th);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/health/watchface/business/creation/category/template/editor/image/datasource/GalleryStrokeDataSource$connectGalleryService$2$1$b", "Landroid/content/ServiceConnection;", "Landroid/content/ComponentName;", "name", "Landroid/os/IBinder;", NotificationCompat.CATEGORY_SERVICE, "", "onServiceConnected", "(Landroid/content/ComponentName;Landroid/os/IBinder;)V", "onServiceDisconnected", "(Landroid/content/ComponentName;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nGalleryStrokeDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GalleryStrokeDataSource.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/datasource/GalleryStrokeDataSource$connectGalleryService$2$1$1$connection$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,330:1\n1#2:331\n*E\n"})
    public static final class b implements ServiceConnection {
        public final /* synthetic */ long i;
        public final /* synthetic */ CancellableContinuation<GalleryStrokeDataSource.GalleryConnection> j;
        public final /* synthetic */ GalleryStrokeDataSource k;

        /* JADX WARN: Multi-variable type inference failed */
        public b(long j, CancellableContinuation<? super GalleryStrokeDataSource.GalleryConnection> cancellableContinuation, GalleryStrokeDataSource galleryStrokeDataSource) {
            this.i = j;
            this.j = cancellableContinuation;
            this.k = galleryStrokeDataSource;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder service) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.i;
            if (!this.j.isActive()) {
                yr6.a.f("GalleryStrokeDataSource", "onServiceConnected ignored inactive name=" + name + " elapsed=" + jCurrentTimeMillis + "ms");
                return;
            }
            if (service == null) {
                yr6.a.c("GalleryStrokeDataSource", "onServiceConnected binder null name=" + name + " elapsed=" + jCurrentTimeMillis + "ms");
                this.j.resumeWith(Result.m4889constructorimpl(null));
                return;
            }
            IExtGalleryStrokeOpenService iExtGalleryStrokeOpenServiceAsInterface = IExtGalleryStrokeOpenService.Stub.asInterface(service);
            if (iExtGalleryStrokeOpenServiceAsInterface == null) {
                yr6.a.c("GalleryStrokeDataSource", "onServiceConnected aidl null name=" + name + " elapsed=" + jCurrentTimeMillis + "ms");
                this.j.resumeWith(Result.m4889constructorimpl(null));
                return;
            }
            yr6.a.d("GalleryStrokeDataSource", "onServiceConnected ok name=" + name + " elapsed=" + jCurrentTimeMillis + "ms");
            CancellableContinuation<GalleryStrokeDataSource.GalleryConnection> cancellableContinuation = this.j;
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m4889constructorimpl(new GalleryStrokeDataSource.GalleryConnection(this, iExtGalleryStrokeOpenServiceAsInterface)));
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
            yr6.a.f("GalleryStrokeDataSource", "onServiceDisconnected name=" + name);
            Object obj = this.k.bindLock;
            GalleryStrokeDataSource galleryStrokeDataSource = this.k;
            synchronized (obj) {
                GalleryStrokeDataSource.GalleryConnection galleryConnection = galleryStrokeDataSource.galleryConnection;
                if (galleryConnection != null) {
                    if (galleryConnection.getConnection() != this) {
                        galleryConnection = null;
                    }
                    if (galleryConnection != null) {
                        galleryStrokeDataSource.galleryConnection = null;
                        Unit unit = Unit.INSTANCE;
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GalleryStrokeDataSource$connectGalleryService$2$1(long j, GalleryStrokeDataSource galleryStrokeDataSource, Continuation<? super GalleryStrokeDataSource$connectGalleryService$2$1> continuation) {
        super(2, continuation);
        this.$startMs = j;
        this.$this_runCatching = galleryStrokeDataSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        GalleryStrokeDataSource$connectGalleryService$2$1 galleryStrokeDataSource$connectGalleryService$2$1 = new GalleryStrokeDataSource$connectGalleryService$2$1(this.$startMs, this.$this_runCatching, continuation);
        galleryStrokeDataSource$connectGalleryService$2$1.L$0 = obj;
        return galleryStrokeDataSource$connectGalleryService$2$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM4889constructorimpl;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        long j = this.$startMs;
        GalleryStrokeDataSource galleryStrokeDataSource = this.$this_runCatching;
        this.L$0 = coroutineScope;
        this.L$1 = galleryStrokeDataSource;
        this.J$0 = j;
        this.I$0 = 0;
        this.label = 1;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(this), 1);
        cancellableContinuationImpl.initCancellability();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        b bVar = new b(j, cancellableContinuationImpl, galleryStrokeDataSource);
        Intent intent = new Intent(ExtStrokeApi.ACTION_EXTERNAL_OPEN_SERVICE_STROKE);
        intent.setPackage(OpenApiConstants.GALLERY_PACKAGE_NAME);
        intent.setComponent(new ComponentName(OpenApiConstants.GALLERY_PACKAGE_NAME, OpenApiConstants.EXTERNAL_OPEN_SERVICE_CLASS));
        yr6.a.d("GalleryStrokeDataSource", "bindService begin package=com.coloros.gallery3d class=com.oplus.gallery.openabilitypage.GalleryExternalOpenService");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(Boxing.boxBoolean(galleryStrokeDataSource.context.bindService(intent, bVar, 1)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            yr6.a.c("GalleryStrokeDataSource", "bindService exception: " + thM4892exceptionOrNullimpl.getMessage());
            objM4889constructorimpl = Boxing.boxBoolean(false);
        }
        boolean zBooleanValue = ((Boolean) objM4889constructorimpl).booleanValue();
        booleanRef.element = zBooleanValue;
        if (!zBooleanValue) {
            yr6.a.c("GalleryStrokeDataSource", "bindService returned false package=com.coloros.gallery3d");
        }
        if (!booleanRef.element && cancellableContinuationImpl.isActive()) {
            cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(null));
        }
        cancellableContinuationImpl.invokeOnCancellation(new a(booleanRef, galleryStrokeDataSource, bVar, coroutineScope));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(this);
        }
        return result == coroutine_suspended ? coroutine_suspended : result;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super GalleryStrokeDataSource.GalleryConnection> continuation) {
        return ((GalleryStrokeDataSource$connectGalleryService$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
