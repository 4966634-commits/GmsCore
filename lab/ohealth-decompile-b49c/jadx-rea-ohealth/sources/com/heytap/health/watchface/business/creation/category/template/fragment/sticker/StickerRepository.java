package com.heytap.health.watchface.business.creation.category.template.fragment.sticker;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watchface.business.creation.category.template.fragment.sticker.StickerRepository;
import com.oplus.aiunit.vision.StickerCategory;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.w0h;
import com.oplus.gallery.openapi.OpenApiConstants;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.TimeoutKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\b\u0010\tR\u001b\u0010\u000f\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0014\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/sticker/StickerRepository;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "Lcom/oplus/aiunit/vision/mel;", "f", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/sticker/PackageStickerDataSource;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/Lazy;", "g", "()Lcom/heytap/health/watchface/business/creation/category/template/fragment/sticker/PackageStickerDataSource;", "packageSource", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/sticker/AidlStickerDataSource;", "b", "e", "()Lcom/heytap/health/watchface/business/creation/category/template/fragment/sticker/AidlStickerDataSource;", "aidlSource", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class StickerRepository {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy packageSource = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.cfl
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return StickerRepository.h();
        }
    });

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy aidlSource = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.dfl
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return StickerRepository.d();
        }
    });

    public static final AidlStickerDataSource d() {
        return new AidlStickerDataSource();
    }

    public static final PackageStickerDataSource h() {
        return new PackageStickerDataSource();
    }

    public final AidlStickerDataSource e() {
        return (AidlStickerDataSource) this.aidlSource.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(@NotNull Context context, @NotNull Continuation<? super List<StickerCategory>> continuation) {
        StickerRepository$getCategories$1 stickerRepository$getCategories$1;
        List list;
        Object objM6362withTimeoutKLykuaI;
        Object objM4889constructorimpl;
        Throwable thM4892exceptionOrNullimpl;
        if (continuation instanceof StickerRepository$getCategories$1) {
            stickerRepository$getCategories$1 = (StickerRepository$getCategories$1) continuation;
            int i = stickerRepository$getCategories$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                stickerRepository$getCategories$1.label = i - Integer.MIN_VALUE;
            } else {
                stickerRepository$getCategories$1 = new StickerRepository$getCategories$1(this, continuation);
            }
        }
        Object objE = stickerRepository$getCategories$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = stickerRepository$getCategories$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objE);
            PackageStickerDataSource packageStickerDataSourceG = g();
            stickerRepository$getCategories$1.L$0 = context;
            stickerRepository$getCategories$1.label = 1;
            objE = packageStickerDataSourceG.e(context, stickerRepository$getCategories$1);
            if (objE != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) stickerRepository$getCategories$1.L$1;
            try {
                ResultKt.throwOnFailure(objE);
                objM4889constructorimpl = Result.m4889constructorimpl((List) objE);
            } catch (Throwable th) {
                th = th;
                Result.Companion companion = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                if (thM4892exceptionOrNullimpl != null) {
                }
                return CollectionsKt.plus((Collection) objM4889constructorimpl, (Iterable) list);
            }
            thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
                hnp.b("StickerRepository", "getCategories album error -> " + thM4892exceptionOrNullimpl.getMessage());
                objM4889constructorimpl = CollectionsKt.listOf(new StickerCategory(w0h.j(R$string.watch_face_sticker_album_custom), CollectionsKt.emptyList()));
            }
            return CollectionsKt.plus((Collection) objM4889constructorimpl, (Iterable) list);
        }
        context = (Context) stickerRepository$getCategories$1.L$0;
        ResultKt.throwOnFailure(objE);
        List list2 = (List) objE;
        int iF = ml0.f(context, OpenApiConstants.GALLERY_PACKAGE_NAME);
        int iF2 = ml0.f(context, OpenApiConstants.GALLERY_PACKAGE_NAME_ONEPLUS);
        if (iF < 17015000 && iF2 < 17015000) {
            hnp.b("StickerRepository", "gallery version not support -> " + iF + " or " + iF2);
            return list2;
        }
        try {
            Result.Companion companion2 = Result.INSTANCE;
            Duration.Companion companion3 = Duration.INSTANCE;
            long duration = DurationKt.toDuration(20, DurationUnit.SECONDS);
            StickerRepository$getCategories$albumCats$1$1 stickerRepository$getCategories$albumCats$1$1 = new StickerRepository$getCategories$albumCats$1$1(this, context, null);
            stickerRepository$getCategories$1.L$0 = SpillingKt.nullOutSpilledVariable(context);
            stickerRepository$getCategories$1.L$1 = list2;
            stickerRepository$getCategories$1.L$2 = SpillingKt.nullOutSpilledVariable(this);
            stickerRepository$getCategories$1.I$0 = iF;
            stickerRepository$getCategories$1.I$1 = iF2;
            stickerRepository$getCategories$1.I$2 = 0;
            stickerRepository$getCategories$1.label = 2;
            objM6362withTimeoutKLykuaI = TimeoutKt.m6362withTimeoutKLykuaI(duration, stickerRepository$getCategories$albumCats$1$1, stickerRepository$getCategories$1);
        } catch (Throwable th2) {
            th = th2;
            list = list2;
            Result.Companion companion4 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
            }
            return CollectionsKt.plus((Collection) objM4889constructorimpl, (Iterable) list);
        }
        if (objM6362withTimeoutKLykuaI != coroutine_suspended) {
            objE = objM6362withTimeoutKLykuaI;
            list = list2;
            objM4889constructorimpl = Result.m4889constructorimpl((List) objE);
            thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
            }
            return CollectionsKt.plus((Collection) objM4889constructorimpl, (Iterable) list);
        }
        return coroutine_suspended;
    }

    public final PackageStickerDataSource g() {
        return (PackageStickerDataSource) this.packageSource.getValue();
    }
}
