package com.heytap.health.watchface.business.creation.category.template.fragment.sticker;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.IBinder;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.R$string;
import com.oplus.aiunit.vision.StickerCategory;
import com.oplus.aiunit.vision.StickerSnapshot;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.ln1;
import com.oplus.aiunit.vision.rj8;
import com.oplus.aiunit.vision.w0h;
import com.oplus.gallery.openapi.OpenApiConstants;
import com.oplus.gallery.openapi.sticker.ExtStickerApi;
import com.oplus.gallery.openapi.sticker.ExtStickerItem;
import com.oplus.gallery.openapi.sticker.ExtStickerListResult;
import com.oplus.gallery.openapi.sticker.ExtStickerQueryRequest;
import com.oplus.gallery.openapi.sticker.IExtGalleryStickerOpenService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0002\u0018\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\b\u0010\tJ.\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0082@¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0014\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\n\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u0017\u0010\t¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/sticker/AidlStickerDataSource;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "Lcom/oplus/aiunit/vision/mel;", "e", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "appContext", "Lcom/oplus/gallery/openapi/sticker/IExtGalleryStickerOpenService;", NotificationCompat.CATEGORY_SERVICE, "", "categoryId", "Lcom/oplus/aiunit/vision/hfl;", "f", "(Landroid/content/Context;Lcom/oplus/gallery/openapi/sticker/IExtGalleryStickerOpenService;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/gallery/openapi/sticker/ExtStickerItem;", "sticker", "d", "(Landroid/content/Context;Lcom/oplus/gallery/openapi/sticker/ExtStickerItem;)Lcom/oplus/aiunit/vision/hfl;", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/sticker/AidlStickerDataSource$a;", "c", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStickerRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StickerRepository.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/sticker/AidlStickerDataSource\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,399:1\n1869#2:400\n1870#2:402\n1#3:401\n351#4,11:403\n*S KotlinDebug\n*F\n+ 1 StickerRepository.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/sticker/AidlStickerDataSource\n*L\n267#1:400\n267#1:402\n301#1:403,11\n*E\n"})
/* loaded from: classes2.dex */
public final class AidlStickerDataSource {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\r\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/sticker/AidlStickerDataSource$a;", "", "Landroid/content/Context;", "context", "Landroid/content/ServiceConnection;", "connection", "Lcom/oplus/gallery/openapi/sticker/IExtGalleryStickerOpenService;", NotificationCompat.CATEGORY_SERVICE, "<init>", "(Landroid/content/Context;Landroid/content/ServiceConnection;Lcom/oplus/gallery/openapi/sticker/IExtGalleryStickerOpenService;)V", "", "b", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "Landroid/content/ServiceConnection;", "c", "Lcom/oplus/gallery/openapi/sticker/IExtGalleryStickerOpenService;", "()Lcom/oplus/gallery/openapi/sticker/IExtGalleryStickerOpenService;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nStickerRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StickerRepository.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/sticker/AidlStickerDataSource$BoundGalleryService\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,399:1\n1#2:400\n*E\n"})
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Context context;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final ServiceConnection connection;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final IExtGalleryStickerOpenService service;

        public a(@NotNull Context context, @NotNull ServiceConnection connection, @NotNull IExtGalleryStickerOpenService service) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(connection, "connection");
            Intrinsics.checkNotNullParameter(service, "service");
            this.context = context;
            this.connection = connection;
            this.service = service;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IExtGalleryStickerOpenService getService() {
            return this.service;
        }

        public final void b() {
            try {
                Result.Companion companion = Result.INSTANCE;
                this.context.unbindService(this.connection);
                Result.m4889constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/sticker/AidlStickerDataSource$b;", "", "<init>", "()V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Z", "", "TAG", "Ljava/lang/String;", "", "QUERY_LIMIT", "I", "CUSTOM_CATEGORY_ID", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.fragment.sticker.AidlStickerDataSource$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a() {
            if (Build.VERSION.SDK_INT < 33) {
                return false;
            }
            return (rj8.b("android.permission.READ_MEDIA_IMAGES") >= 100) && (rj8.b("android.permission.READ_MEDIA_VIDEO") >= 100);
        }

        public Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nStickerRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StickerRepository.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/sticker/AidlStickerDataSource$bindGalleryOpenService$2$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,399:1\n1#2:400\n*E\n"})
    public static final class c implements Function1<Throwable, Unit> {
        public final /* synthetic */ Ref.BooleanRef i;
        public final /* synthetic */ AidlStickerDataSource j;
        public final /* synthetic */ Context k;
        public final /* synthetic */ d l;

        public c(Ref.BooleanRef booleanRef, AidlStickerDataSource aidlStickerDataSource, Context context, d dVar) {
            this.i = booleanRef;
            this.j = aidlStickerDataSource;
            this.k = context;
            this.l = dVar;
        }

        public final void a(Throwable th) {
            if (this.i.element) {
                Context context = this.k;
                d dVar = this.l;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    context.unbindService(dVar);
                    Result.m4889constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m4889constructorimpl(ResultKt.createFailure(th2));
                }
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            a(th);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/health/watchface/business/creation/category/template/fragment/sticker/AidlStickerDataSource$d", "Landroid/content/ServiceConnection;", "Landroid/content/ComponentName;", "name", "Landroid/os/IBinder;", NotificationCompat.CATEGORY_SERVICE, "", "onServiceConnected", "(Landroid/content/ComponentName;Landroid/os/IBinder;)V", "onServiceDisconnected", "(Landroid/content/ComponentName;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements ServiceConnection {
        public final /* synthetic */ CancellableContinuation<a> i;
        public final /* synthetic */ Context j;

        /* JADX WARN: Multi-variable type inference failed */
        public d(CancellableContinuation<? super a> cancellableContinuation, Context context) {
            this.i = cancellableContinuation;
            this.j = context;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder service) {
            if (this.i.isActive()) {
                IExtGalleryStickerOpenService iExtGalleryStickerOpenServiceAsInterface = IExtGalleryStickerOpenService.Stub.asInterface(service);
                CancellableContinuation<a> cancellableContinuation = this.i;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m4889constructorimpl(iExtGalleryStickerOpenServiceAsInterface == null ? null : new a(this.j, this, iExtGalleryStickerOpenServiceAsInterface)));
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
        }
    }

    public final Object c(Context context, Continuation<? super a> continuation) {
        Object objM4889constructorimpl;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        d dVar = new d(cancellableContinuationImpl, context);
        Intent intent = new Intent(ExtStickerApi.ACTION_EXTERNAL_OPEN_SERVICE_STICKER);
        intent.setPackage(OpenApiConstants.GALLERY_PACKAGE_NAME);
        intent.setComponent(new ComponentName(OpenApiConstants.GALLERY_PACKAGE_NAME, OpenApiConstants.EXTERNAL_OPEN_SERVICE_CLASS));
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(Boxing.boxBoolean(context.bindService(intent, dVar, 1)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            hnp.b("AidlStickerDS", "bindService failed: " + thM4892exceptionOrNullimpl.getMessage());
            objM4889constructorimpl = Boxing.boxBoolean(false);
        }
        boolean zBooleanValue = ((Boolean) objM4889constructorimpl).booleanValue();
        booleanRef.element = zBooleanValue;
        if (!zBooleanValue && cancellableContinuationImpl.isActive()) {
            cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(null));
        }
        cancellableContinuationImpl.invokeOnCancellation(new c(booleanRef, this, context, dVar));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final StickerSnapshot d(Context appContext, ExtStickerItem sticker) {
        for (String str : CollectionsKt.distinct(CollectionsKt.listOfNotNull((Object[]) new String[]{sticker.getFilePath(), sticker.getPreviewUri(), sticker.getStaticPreviewUri(), sticker.getThumbnailPath(), sticker.getThumbnailUrl()}))) {
            Bitmap bitmapB = ln1.b(str);
            if (bitmapB != null) {
                return new StickerSnapshot(sticker.getCategoryId() + "_" + sticker.getId(), str, bitmapB, 0.0f, 0.0f, 0.0f, 0.0f, 120, null);
            }
        }
        hnp.g("AidlStickerDS", "decode sticker preview failed, stickerId=" + sticker.getStickerId());
        return null;
    }

    @Nullable
    public final Object e(@NotNull Context context, @NotNull Continuation<? super List<StickerCategory>> continuation) {
        String strJ = w0h.j(R$string.watch_face_sticker_album_custom);
        return !INSTANCE.a() ? CollectionsKt.listOf(new StickerCategory(strJ, null)) : BuildersKt.withContext(Dispatchers.getIO(), new AidlStickerDataSource$loadCategories$2(context, this, strJ, null), continuation);
    }

    public final Object f(Context context, IExtGalleryStickerOpenService iExtGalleryStickerOpenService, String str, Continuation<? super List<StickerSnapshot>> continuation) {
        Object objM4889constructorimpl;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = Integer.MAX_VALUE;
        while (true) {
            if (i >= i2) {
                break;
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                objM4889constructorimpl = Result.m4889constructorimpl(iExtGalleryStickerOpenService.queryStickerList(new ExtStickerQueryRequest(string, str, i, 100)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            if (!Result.m4895isFailureimpl(objM4889constructorimpl)) {
                if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
                    objM4889constructorimpl = null;
                }
                ExtStickerListResult extStickerListResult = (ExtStickerListResult) objM4889constructorimpl;
                if (extStickerListResult == null) {
                    break;
                }
                if (extStickerListResult.getErrorCode() == 0) {
                    hnp.g("AidlStickerDS", "queryStickerList " + str + " -> totalCount=" + extStickerListResult.getTotalCount());
                    if (extStickerListResult.getStickers().isEmpty()) {
                        break;
                    }
                    int iCoerceAtLeast = RangesKt.coerceAtLeast(extStickerListResult.getTotalCount(), extStickerListResult.getStickers().size());
                    Iterator<T> it = extStickerListResult.getStickers().iterator();
                    while (it.hasNext()) {
                        StickerSnapshot stickerSnapshotD = d(context, (ExtStickerItem) it.next());
                        if (stickerSnapshotD != null) {
                            Boxing.boxBoolean(arrayList.add(stickerSnapshotD));
                        }
                    }
                    i += 100;
                    i2 = iCoerceAtLeast;
                } else {
                    hnp.g("AidlStickerDS", "queryStickerList errorCode=" + extStickerListResult.getErrorCode() + ", category=" + str + ", errorMsg=" + extStickerListResult.getErrorMsg());
                    break;
                }
            } else {
                Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                hnp.b("AidlStickerDS", "queryStickerList failed for category=" + str + ": " + (thM4892exceptionOrNullimpl != null ? thM4892exceptionOrNullimpl.getMessage() : null));
            }
        }
        return arrayList;
    }
}
