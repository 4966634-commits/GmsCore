package com.heytap.health.operation.ecg.helper;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.operation.ecg.datasource.RegionRepository;
import com.heytap.health.operation.ecg.datasource.WhiteRegion;
import com.heytap.health.operation.ecg.helper.EcgNoActivateHelper;
import com.oplus.aiunit.vision.f2b;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000e2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/operation/ecg/helper/EcgNoActivateHelper;", "", "<init>", "()V", "", "f", "", "countryCode", "", "d", "(Ljava/lang/String;)Z", "Lcom/heytap/health/operation/ecg/datasource/RegionRepository;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/Lazy;", "c", "()Lcom/heytap/health/operation/ecg/datasource/RegionRepository;", "regionRepository", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "b", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "exceptionHandler", "operation_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEcgNoActivateHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EcgNoActivateHelper.kt\ncom/heytap/health/operation/ecg/helper/EcgNoActivateHelper\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,42:1\n46#2,4:43\n*S KotlinDebug\n*F\n+ 1 EcgNoActivateHelper.kt\ncom/heytap/health/operation/ecg/helper/EcgNoActivateHelper\n*L\n18#1:43,4\n*E\n"})
/* loaded from: classes10.dex */
public final class EcgNoActivateHelper {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy regionRepository = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.br6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return EcgNoActivateHelper.e();
        }
    });

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final CoroutineExceptionHandler exceptionHandler = new b(CoroutineExceptionHandler.INSTANCE);

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 EcgNoActivateHelper.kt\ncom/heytap/health/operation/ecg/helper/EcgNoActivateHelper\n*L\n1#1,48:1\n19#2,2:49\n*E\n"})
    public static final class b extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public b(CoroutineExceptionHandler.Companion companion) {
            super(companion);
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public void handleException(CoroutineContext context, Throwable exception) {
            f2b.g("EcgNoActivateHelper", "EcgRegionController error:" + exception.getMessage());
        }
    }

    public static final RegionRepository e() {
        return new RegionRepository();
    }

    public final RegionRepository c() {
        return (RegionRepository) this.regionRepository.getValue();
    }

    public final boolean d(@NotNull String countryCode) {
        boolean zContains;
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        WhiteRegion whiteRegionC = c().c(RegionRepository.RegionType.NO_ACTIVATE_LIST);
        if (whiteRegionC == null) {
            f2b.o("EcgNoActivateHelper", "isInNoActivateList sp has no regionList");
            f();
            zContains = false;
        } else {
            String[] regionList = whiteRegionC.getRegionList();
            String upperCase = countryCode.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            zContains = ArraysKt.contains(regionList, upperCase);
        }
        f2b.o("EcgNoActivateHelper", "isInNoActivateList countryCode: " + countryCode + " backResult:" + zContains);
        return zContains;
    }

    public final void f() {
        f2b.o("EcgNoActivateHelper", "updateNoActivateList");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), this.exceptionHandler, null, new EcgNoActivateHelper$updateNoActivateList$1(this, null), 2, null);
    }
}
