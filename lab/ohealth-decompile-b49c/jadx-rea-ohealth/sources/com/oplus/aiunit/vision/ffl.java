package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import com.heytap.health.base.download.resource.DownloadConfig;
import com.heytap.health.base.download.resource.ResourceBean;
import com.heytap.health.network.core.BaseResponse;
import com.heytap.health.watch.watchface.proto.Proto;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\n\u001a&\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bj\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001`\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u000eJ(\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/ffl;", "", "<init>", "()V", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "", "materialType", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "e", "(Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Ljava/lang/String;)Ljava/util/HashMap;", "Lcom/oplus/aiunit/vision/ocd;", "g", "(Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)Lcom/oplus/aiunit/vision/ocd;", "", "b", "targetDirPath", "zipFileName", "", "d", "(Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "()Ljava/lang/String;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStickerResDownloadUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StickerResDownloadUtil.kt\ncom/heytap/health/watchface/business/creation/category/template/download/StickerResDownloadUtil\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,208:1\n351#2,11:209\n*S KotlinDebug\n*F\n+ 1 StickerResDownloadUtil.kt\ncom/heytap/health/watchface/business/creation/category/template/download/StickerResDownloadUtil\n*L\n136#1:209,11\n*E\n"})
/* loaded from: classes2.dex */
public final class ffl {

    @NotNull
    public static final ffl a = new ffl();

    @Metadata(d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\f\u001a\u00020\u00042\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"com/oplus/aiunit/vision/ffl$a", "Lcom/oplus/aiunit/vision/bk6;", "", "progress", "", "k4", "(F)V", "", "Lcom/heytap/health/base/download/resource/ResourceBean;", "resourceBeanList", "", "isActionValid", "f5", "(Ljava/util/List;Z)V", "", "errorMessage", "onFail", "(Ljava/lang/String;)V", "resourceBean", "T4", "(Lcom/heytap/health/base/download/resource/ResourceBean;)Z", "Lcom/heytap/health/base/download/resource/DownloadConfig;", "K7", "()Lcom/heytap/health/base/download/resource/DownloadConfig;", "A7", "()V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements bk6 {
        public final /* synthetic */ add<Float> i;
        public final /* synthetic */ Ref.BooleanRef j;
        public final /* synthetic */ String k;
        public final /* synthetic */ Proto.DeviceInfo l;

        public a(add<Float> addVar, Ref.BooleanRef booleanRef, String str, Proto.DeviceInfo deviceInfo) {
            this.i = addVar;
            this.j = booleanRef;
            this.k = str;
            this.l = deviceInfo;
        }

        @Override // com.oplus.aiunit.vision.bk6
        public void A7() {
            hnp.g("StickerResDownloadUtil", "downloadResource onUseless.");
            if (this.i.isDisposed()) {
                return;
            }
            this.i.onNext(Float.valueOf(100.0f));
            this.i.onComplete();
        }

        @Override // com.oplus.aiunit.vision.bk6
        public DownloadConfig K7() {
            return new DownloadConfig(false, this.l.getDeviceMac() + "template_sticker_res", "");
        }

        @Override // com.oplus.aiunit.vision.bk6
        public boolean T4(ResourceBean resourceBean) {
            String resPackageMd5 = resourceBean != null ? resourceBean.getResPackageMd5() : null;
            String strA = gfl.a("template_sticker_res", "");
            boolean zEquals = TextUtils.equals(resPackageMd5, strA);
            boolean z = !zEquals;
            hnp.d("StickerResDownloadUtil", "shouldUpdate latestMd5=" + resPackageMd5 + ", storedMd5=" + strA + ", needUpdate=" + z);
            if (!zEquals && !this.j.element) {
                File file = new File(this.k);
                if (file.exists() && !FilesKt.deleteRecursively(file)) {
                    hnp.g("StickerResDownloadUtil", "delete sticker extracted dir failed: " + file.getAbsolutePath());
                }
                if (!file.exists()) {
                    file.mkdirs();
                }
                this.j.element = true;
            }
            return z;
        }

        @Override // com.oplus.aiunit.vision.ik6
        public void f5(List<? extends ResourceBean> resourceBeanList, boolean isActionValid) {
            ResourceBean resourceBean;
            String resPackageMd5 = (resourceBeanList == null || (resourceBean = (ResourceBean) CollectionsKt.firstOrNull((List) resourceBeanList)) == null) ? null : resourceBean.getResPackageMd5();
            if (resPackageMd5 == null) {
                resPackageMd5 = "";
            }
            if (!StringsKt.isBlank(resPackageMd5)) {
                gfl.b(resPackageMd5, "template_sticker_res");
            }
            if (this.i.isDisposed()) {
                return;
            }
            this.i.onNext(Float.valueOf(100.0f));
            this.i.onComplete();
        }

        @Override // com.oplus.aiunit.vision.ik6
        public void k4(float progress) {
            if (this.i.isDisposed()) {
                return;
            }
            this.i.onNext(Float.valueOf(progress));
        }

        @Override // com.oplus.aiunit.vision.ik6
        public void onFail(String errorMessage) {
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            if (this.i.isDisposed()) {
                return;
            }
            this.i.tryOnError(new Throwable(errorMessage));
        }
    }

    @Metadata(d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\f\u001a\u00020\u00042\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"com/oplus/aiunit/vision/ffl$b", "Lcom/oplus/aiunit/vision/bk6;", "", "progress", "", "k4", "(F)V", "", "Lcom/heytap/health/base/download/resource/ResourceBean;", "resourceBeanList", "", "isActionValid", "f5", "(Ljava/util/List;Z)V", "", "errorMessage", "onFail", "(Ljava/lang/String;)V", "resourceBean", "T4", "(Lcom/heytap/health/base/download/resource/ResourceBean;)Z", "Lcom/heytap/health/base/download/resource/DownloadConfig;", "K7", "()Lcom/heytap/health/base/download/resource/DownloadConfig;", "A7", "()V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements bk6 {
        public final /* synthetic */ CancellableContinuation<Boolean> i;
        public final /* synthetic */ Ref.BooleanRef j;
        public final /* synthetic */ String k;
        public final /* synthetic */ Proto.DeviceInfo l;

        /* JADX WARN: Multi-variable type inference failed */
        public b(CancellableContinuation<? super Boolean> cancellableContinuation, Ref.BooleanRef booleanRef, String str, Proto.DeviceInfo deviceInfo) {
            this.i = cancellableContinuation;
            this.j = booleanRef;
            this.k = str;
            this.l = deviceInfo;
        }

        @Override // com.oplus.aiunit.vision.bk6
        public void A7() {
            hnp.g("StickerResDownloadUtil", "downloadStickerZipOnly onUseless (duplicate request)");
            if (this.i.isActive()) {
                CancellableContinuation<Boolean> cancellableContinuation = this.i;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m4889constructorimpl(Boolean.FALSE));
            }
        }

        @Override // com.oplus.aiunit.vision.bk6
        public DownloadConfig K7() {
            return new DownloadConfig(false, this.l.getDeviceMac() + "template_sticker_res", "");
        }

        @Override // com.oplus.aiunit.vision.bk6
        public boolean T4(ResourceBean resourceBean) {
            String resPackageMd5 = resourceBean != null ? resourceBean.getResPackageMd5() : null;
            String strA = gfl.a("template_sticker_res", "");
            boolean zEquals = TextUtils.equals(resPackageMd5, strA);
            boolean z = !zEquals;
            hnp.d("StickerResDownloadUtil", "downloadStickerZipOnly shouldUpdate latest=" + resPackageMd5 + " stored=" + strA + " need=" + z);
            if (!zEquals && !this.j.element) {
                File file = new File(this.k);
                if (file.exists() && !FilesKt.deleteRecursively(file)) {
                    hnp.g("StickerResDownloadUtil", "delete sticker target dir failed: " + file.getAbsolutePath());
                }
                if (!file.exists()) {
                    file.mkdirs();
                }
                this.j.element = true;
            }
            return z;
        }

        @Override // com.oplus.aiunit.vision.ik6
        public void f5(List<? extends ResourceBean> resourceBeanList, boolean isActionValid) {
            ResourceBean resourceBean;
            String resPackageMd5 = (resourceBeanList == null || (resourceBean = (ResourceBean) CollectionsKt.firstOrNull((List) resourceBeanList)) == null) ? null : resourceBean.getResPackageMd5();
            if (resPackageMd5 == null) {
                resPackageMd5 = "";
            }
            if (!StringsKt.isBlank(resPackageMd5)) {
                gfl.b(resPackageMd5, "template_sticker_res");
            }
            hnp.d("StickerResDownloadUtil", "downloadStickerZipOnly success md5=" + resPackageMd5);
            if (this.i.isActive()) {
                CancellableContinuation<Boolean> cancellableContinuation = this.i;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m4889constructorimpl(Boolean.TRUE));
            }
        }

        @Override // com.oplus.aiunit.vision.ik6
        public void k4(float progress) {
            hnp.d("StickerResDownloadUtil", "downloadStickerZipOnly progress=" + progress);
        }

        @Override // com.oplus.aiunit.vision.ik6
        public void onFail(String errorMessage) {
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            hnp.g("StickerResDownloadUtil", "downloadStickerZipOnly fail: " + errorMessage);
            if (this.i.isActive()) {
                CancellableContinuation<Boolean> cancellableContinuation = this.i;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m4889constructorimpl(Boolean.FALSE));
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T, R> implements g98 {
        public static final c<T, R> i = new c<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String apply(BaseResponse<ResourceBean> response) {
            Intrinsics.checkNotNullParameter(response, "response");
            ResourceBean body = response.getBody();
            String resPackageMd5 = body != null ? body.getResPackageMd5() : null;
            return resPackageMd5 == null ? "" : resPackageMd5;
        }
    }

    public static final void c(Proto.DeviceInfo deviceInfo, add emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        ffl fflVar = a;
        HashMap<String, Object> mapE = fflVar.e(deviceInfo, "template_sticker_res");
        String strF = fflVar.f();
        gk6.g().f(new a(emitter, new Ref.BooleanRef(), strF, deviceInfo), new ak6(strF, "stickers_1.zip", true, mapE));
    }

    @NotNull
    public final ocd<Float> b(@NotNull final Proto.DeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        ocd<Float> ocdVarQ = ocd.q(new odd() { // from class: com.oplus.aiunit.vision.efl
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                ffl.c(deviceInfo, addVar);
            }
        });
        Intrinsics.checkNotNullExpressionValue(ocdVarQ, "create(...)");
        return ocdVarQ;
    }

    @Nullable
    public final Object d(@NotNull Proto.DeviceInfo deviceInfo, @NotNull String str, @NotNull String str2, @NotNull Continuation<? super Boolean> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        HashMap<String, Object> mapE = a.e(deviceInfo, "template_sticker_res");
        gk6.g().f(new b(cancellableContinuationImpl, new Ref.BooleanRef(), str, deviceInfo), new ak6(str, str2, false, mapE));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    @NotNull
    public final HashMap<String, Object> e(@NotNull Proto.DeviceInfo deviceInfo, @Nullable String materialType) {
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        HashMap<String, Object> map = new HashMap<>();
        String firmwareVersion = deviceInfo.getFirmwareVersion();
        String strA = ut7.a(firmwareVersion);
        map.put("skuCode", deviceInfo.getSku());
        map.put("firmwareId", strA);
        map.put("firmwareVersion", firmwareVersion);
        map.put("materialType", materialType);
        map.put("deviceType", 0);
        map.put("model", deviceInfo.getModel());
        return map;
    }

    public final String f() {
        File file = new File(new File(ufl.d, "StickerCache"), "extracted");
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, "stickers_1.zip");
        if (!file2.exists()) {
            file2.mkdirs();
        }
        String absolutePath = file2.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    @NotNull
    public final ocd<String> g(@NotNull Proto.DeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        ocd ocdVarE0 = ((f0h) k3h.b(f0h.class)).a(e(deviceInfo, "template_sticker_res")).e0(c.i);
        Intrinsics.checkNotNullExpressionValue(ocdVarE0, "map(...)");
        return ocdVarE0;
    }
}
