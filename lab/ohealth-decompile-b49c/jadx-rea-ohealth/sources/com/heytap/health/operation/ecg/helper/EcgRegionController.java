package com.heytap.health.operation.ecg.helper;

import android.telephony.TelephonyManager;
import androidx.autofill.HintConstants;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.device_settings.setting.EcgActiveStateBean;
import com.heytap.health.operation.ecg.datasource.RegionRepository;
import com.heytap.health.operation.ecg.datasource.WhiteRegion;
import com.heytap.health.operation.ecg.helper.EcgRegionController;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.tg0;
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

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \"2\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\nJ\r\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lcom/heytap/health/operation/ecg/helper/EcgRegionController;", "", "<init>", "()V", "", "n", "", "countryCode", "", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;)Z", "Lcom/heytap/health/device_settings/setting/EcgActiveStateBean;", "ecgActivateBean", "g", "(Lcom/heytap/health/device_settings/setting/EcgActiveStateBean;)Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "j", "()Z", "k", "Lkotlinx/coroutines/CoroutineExceptionHandler;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlinx/coroutines/CoroutineExceptionHandler;", "exceptionHandler", "Lcom/heytap/health/operation/ecg/datasource/RegionRepository;", "b", "Lkotlin/Lazy;", "f", "()Lcom/heytap/health/operation/ecg/datasource/RegionRepository;", "regionRepository", "Lcom/heytap/health/operation/ecg/helper/EcgNoActivateHelper;", "c", "e", "()Lcom/heytap/health/operation/ecg/helper/EcgNoActivateHelper;", "noActivateHelper", "d", "operation_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEcgRegionController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EcgRegionController.kt\ncom/heytap/health/operation/ecg/helper/EcgRegionController\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,88:1\n46#2,4:89\n*S KotlinDebug\n*F\n+ 1 EcgRegionController.kt\ncom/heytap/health/operation/ecg/helper/EcgRegionController\n*L\n21#1:89,4\n*E\n"})
/* loaded from: classes10.dex */
public final class EcgRegionController {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final CoroutineExceptionHandler exceptionHandler = new b(CoroutineExceptionHandler.INSTANCE);

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy regionRepository = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.cr6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return EcgRegionController.m();
        }
    });

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy noActivateHelper = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.dr6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return EcgRegionController.l();
        }
    });

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 EcgRegionController.kt\ncom/heytap/health/operation/ecg/helper/EcgRegionController\n*L\n1#1,48:1\n22#2,2:49\n*E\n"})
    public static final class b extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public b(CoroutineExceptionHandler.Companion companion) {
            super(companion);
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public void handleException(CoroutineContext context, Throwable exception) {
            f2b.g("EcgRegionController", "EcgRegionController error:" + exception.getMessage());
        }
    }

    public static final EcgNoActivateHelper l() {
        return new EcgNoActivateHelper();
    }

    public static final RegionRepository m() {
        return new RegionRepository();
    }

    public final EcgNoActivateHelper e() {
        return (EcgNoActivateHelper) this.noActivateHelper.getValue();
    }

    public final RegionRepository f() {
        return (RegionRepository) this.regionRepository.getValue();
    }

    public final boolean g(@NotNull EcgActiveStateBean ecgActivateBean) {
        Intrinsics.checkNotNullParameter(ecgActivateBean, "ecgActivateBean");
        return ecgActivateBean.registerAreaSate == 2;
    }

    public final boolean h(@NotNull String countryCode) {
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        return e().d(countryCode);
    }

    public final boolean i(@NotNull String countryCode) {
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        f2b.o("EcgRegionController", "isCountryInWhiteList countryCode:" + countryCode);
        if (Intrinsics.areEqual(tg0.c, "google")) {
            f2b.o("EcgRegionController", "isCountryInWhiteList google version return true");
            return true;
        }
        try {
            WhiteRegion whiteRegionC = f().c(RegionRepository.RegionType.WHITE_LIST);
            if (whiteRegionC == null) {
                n();
                f2b.o("EcgRegionController", "isCountryInWhiteList region is null, return false");
                return false;
            }
            String[] regionList = whiteRegionC.getRegionList();
            String upperCase = countryCode.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            boolean zContains = ArraysKt.contains(regionList, upperCase);
            f2b.o("EcgRegionController", "isCountryInWhiteList net " + countryCode + " backResult:" + zContains);
            return zContains;
        } catch (Exception e) {
            f2b.g("EcgRegionController", "isCountryInWhiteList error:" + e.getMessage());
            return false;
        }
    }

    public final boolean j() {
        return f().c(RegionRepository.RegionType.WHITE_LIST) == null;
    }

    public final boolean k() {
        TelephonyManager telephonyManager = (TelephonyManager) jf8.a().getSystemService(HintConstants.AUTOFILL_HINT_PHONE);
        return telephonyManager != null && telephonyManager.getSimState() == 5;
    }

    public final void n() {
        f2b.o("EcgRegionController", "updateAllRegionInterface");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), this.exceptionHandler, null, new EcgRegionController$updateAllRegionInterface$1(this, null), 2, null);
    }
}
