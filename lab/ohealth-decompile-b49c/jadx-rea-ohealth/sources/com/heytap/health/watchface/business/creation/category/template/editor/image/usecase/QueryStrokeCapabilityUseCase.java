package com.heytap.health.watchface.business.creation.category.template.editor.image.usecase;

import android.app.Application;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.editor.image.datasource.GalleryStrokeDataSource;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.yr6;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0002\u0007\nB\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\tR\u0018\u0010\f\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/QueryStrokeCapabilityUseCase;", "", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/datasource/GalleryStrokeDataSource;", "dataSource", "<init>", "(Lcom/heytap/health/watchface/business/creation/category/template/editor/image/datasource/GalleryStrokeDataSource;)V", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/QueryStrokeCapabilityUseCase$a;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/datasource/GalleryStrokeDataSource;", "b", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/QueryStrokeCapabilityUseCase$a;", "cachedCapability", "Lkotlinx/coroutines/sync/Mutex;", "c", "Lkotlinx/coroutines/sync/Mutex;", "cacheMutex", "d", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQueryStrokeCapabilityUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QueryStrokeCapabilityUseCase.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/QueryStrokeCapabilityUseCase\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,47:1\n116#2,8:48\n125#2,2:57\n1#3:56\n*S KotlinDebug\n*F\n+ 1 QueryStrokeCapabilityUseCase.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/QueryStrokeCapabilityUseCase\n*L\n33#1:48,8\n33#1:57,2\n*E\n"})
/* loaded from: classes2.dex */
public final class QueryStrokeCapabilityUseCase {
    public static final int e = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final GalleryStrokeDataSource dataSource;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public volatile Capability cachedCapability;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Mutex cacheMutex;

    /* JADX WARN: Multi-variable type inference failed */
    public QueryStrokeCapabilityUseCase() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(@NotNull Continuation<? super Capability> continuation) throws Throwable {
        QueryStrokeCapabilityUseCase$invoke$1 queryStrokeCapabilityUseCase$invoke$1;
        Mutex mutex;
        int i;
        Mutex mutex2;
        Capability capability;
        if (continuation instanceof QueryStrokeCapabilityUseCase$invoke$1) {
            queryStrokeCapabilityUseCase$invoke$1 = (QueryStrokeCapabilityUseCase$invoke$1) continuation;
            int i2 = queryStrokeCapabilityUseCase$invoke$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                queryStrokeCapabilityUseCase$invoke$1.label = i2 - Integer.MIN_VALUE;
            } else {
                queryStrokeCapabilityUseCase$invoke$1 = new QueryStrokeCapabilityUseCase$invoke$1(this, continuation);
            }
        }
        Object obj = queryStrokeCapabilityUseCase$invoke$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = queryStrokeCapabilityUseCase$invoke$1.label;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj);
                Capability capability2 = this.cachedCapability;
                if (capability2 != null) {
                    yr6.a.b("QueryStrokeCapabilityUC", "invoke cache hit supported=" + capability2.getSupported());
                    return capability2;
                }
                mutex = this.cacheMutex;
                queryStrokeCapabilityUseCase$invoke$1.L$0 = mutex;
                queryStrokeCapabilityUseCase$invoke$1.I$0 = 0;
                queryStrokeCapabilityUseCase$invoke$1.label = 1;
                if (mutex.lock(null, queryStrokeCapabilityUseCase$invoke$1) != coroutine_suspended) {
                    i = 0;
                }
                return coroutine_suspended;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex2 = (Mutex) queryStrokeCapabilityUseCase$invoke$1.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    this.cachedCapability = (Capability) obj;
                    capability = (Capability) obj;
                    mutex = mutex2;
                    mutex.unlock(null);
                    return capability;
                } catch (Throwable th) {
                    th = th;
                    mutex2.unlock(null);
                    throw th;
                }
            }
            i = queryStrokeCapabilityUseCase$invoke$1.I$0;
            Mutex mutex3 = (Mutex) queryStrokeCapabilityUseCase$invoke$1.L$0;
            ResultKt.throwOnFailure(obj);
            mutex = mutex3;
            capability = this.cachedCapability;
            if (capability == null) {
                GalleryStrokeDataSource galleryStrokeDataSource = this.dataSource;
                queryStrokeCapabilityUseCase$invoke$1.L$0 = mutex;
                queryStrokeCapabilityUseCase$invoke$1.I$0 = i;
                queryStrokeCapabilityUseCase$invoke$1.I$1 = 0;
                queryStrokeCapabilityUseCase$invoke$1.label = 2;
                Object objJ = galleryStrokeDataSource.j(queryStrokeCapabilityUseCase$invoke$1);
                if (objJ != coroutine_suspended) {
                    mutex2 = mutex;
                    obj = objJ;
                    this.cachedCapability = (Capability) obj;
                    capability = (Capability) obj;
                    mutex = mutex2;
                }
                return coroutine_suspended;
            }
            mutex.unlock(null);
            return capability;
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
            mutex2.unlock(null);
            throw th;
        }
    }

    public QueryStrokeCapabilityUseCase(@NotNull GalleryStrokeDataSource dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        this.dataSource = dataSource;
        this.cacheMutex = MutexKt.Mutex$default(false, 1, null);
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0017\u001a\u0004\b\u0012\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/QueryStrokeCapabilityUseCase$a;", "", "", "supported", "supportDynamic", "", "", "styles", "<init>", "(ZZLjava/util/List;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "c", "()Z", "b", "Ljava/util/List;", "()Ljava/util/List;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.QueryStrokeCapabilityUseCase$a, reason: from toString */
    public static final /* data */ class Capability {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean supported;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean supportDynamic;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Integer> styles;

        public Capability(boolean z, boolean z2, @NotNull List<Integer> styles) {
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
            if (!(other instanceof Capability)) {
                return false;
            }
            Capability capability = (Capability) other;
            return this.supported == capability.supported && this.supportDynamic == capability.supportDynamic && Intrinsics.areEqual(this.styles, capability.styles);
        }

        public int hashCode() {
            return (((Boolean.hashCode(this.supported) * 31) + Boolean.hashCode(this.supportDynamic)) * 31) + this.styles.hashCode();
        }

        @NotNull
        public String toString() {
            return "Capability(supported=" + this.supported + ", supportDynamic=" + this.supportDynamic + ", styles=" + this.styles + ")";
        }

        public /* synthetic */ Capability(boolean z, boolean z2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, (i & 2) != 0 ? false : z2, list);
        }
    }

    public /* synthetic */ QueryStrokeCapabilityUseCase(GalleryStrokeDataSource galleryStrokeDataSource, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            Application applicationB = jf8.b();
            Intrinsics.checkNotNullExpressionValue(applicationB, "getApplication(...)");
            galleryStrokeDataSource = new GalleryStrokeDataSource(applicationB);
        }
        this(galleryStrokeDataSource);
    }
}
