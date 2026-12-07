package com.heytap.health.hrv.viewmodel;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.base.livedata.OLiveData;
import com.heytap.health.device_settings.setting.IDeviceSettingService;
import com.heytap.health.hrv.model.AchievementRepository;
import com.heytap.health.hrv.viewmodel.AchievementSkipVM;
import com.heytap.health.protocol.fitness.FitnessProtoV2$SkipToday;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.mr;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.wv8;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 42\u00020\u0001:\u00015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\u0003J\u0015\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00040\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\"\u0010+\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102¨\u00066"}, d2 = {"Lcom/heytap/health/hrv/viewmodel/AchievementSkipVM;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "", "skipValue", "reasonValue", "curMonthSkippedCount", "", "C", "(III)V", "B", "Lcom/heytap/health/protocol/fitness/FitnessProtoV2$SkipToday;", "skipToday", "w", "(Lcom/heytap/health/protocol/fitness/FitnessProtoV2$SkipToday;)V", "", IDeviceEvent.FLAG_MAC, "v", "(Ljava/lang/String;I)V", "Lcom/heytap/health/hrv/model/AchievementRepository;", "j", "Lkotlin/Lazy;", "x", "()Lcom/heytap/health/hrv/model/AchievementRepository;", "achievementRepository", "Lcom/oplus/aiunit/vision/mr;", "k", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()Lcom/oplus/aiunit/vision/mr;", "transform", "Lcom/heytap/health/base/livedata/OLiveData;", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/base/livedata/OLiveData;", "z", "()Lcom/heytap/health/base/livedata/OLiveData;", "skipTodayLiveData", CmcdData.OBJECT_TYPE_MANIFEST, "I", "y", "()I", "setPendingSkipReason", "(I)V", "pendingSkipReason", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "n", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "handler", "Lkotlinx/coroutines/CoroutineScope;", "o", "Lkotlinx/coroutines/CoroutineScope;", "mScope", TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAchievementSkipVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AchievementSkipVM.kt\ncom/heytap/health/hrv/viewmodel/AchievementSkipVM\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,236:1\n46#2,4:237\n46#2,4:241\n*S KotlinDebug\n*F\n+ 1 AchievementSkipVM.kt\ncom/heytap/health/hrv/viewmodel/AchievementSkipVM\n*L\n176#1:237,4\n140#1:241,4\n*E\n"})
/* loaded from: classes10.dex */
public final class AchievementSkipVM extends BaseViewModel {
    public static final int q = 8;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy achievementRepository = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.kr
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AchievementSkipVM.u();
        }
    });

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy transform = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.lr
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AchievementSkipVM.D();
        }
    });

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final OLiveData<Integer> skipTodayLiveData = new OLiveData<>();

    /* renamed from: m, reason: from kotlin metadata */
    public volatile int pendingSkipReason;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final CoroutineExceptionHandler handler;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope mScope;

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 AchievementSkipVM.kt\ncom/heytap/health/hrv/viewmodel/AchievementSkipVM\n*L\n1#1,48:1\n141#2,2:49\n*E\n"})
    public static final class b extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public b(CoroutineExceptionHandler.Companion companion) {
            super(companion);
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public void handleException(CoroutineContext context, Throwable exception) {
            f2b.o("AchievementSkipVM", "obeFinish Network request error");
        }
    }

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 AchievementSkipVM.kt\ncom/heytap/health/hrv/viewmodel/AchievementSkipVM\n*L\n1#1,48:1\n177#2,6:49\n*E\n"})
    public static final class c extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public c(CoroutineExceptionHandler.Companion companion) {
            super(companion);
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public void handleException(CoroutineContext context, Throwable exception) {
            f2b.g("AchievementSkipVM", "devSkipToday handler exception:" + exception);
            Object objNavigation = u1.c().a("/settings/device/DeviceSettingServiceImpl").navigation();
            Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.device_settings.setting.IDeviceSettingService");
            ((IDeviceSettingService) objNavigation).j3(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE, 0);
        }
    }

    public AchievementSkipVM() {
        c cVar = new c(CoroutineExceptionHandler.INSTANCE);
        this.handler = cVar;
        this.mScope = CoroutineScopeKt.CoroutineScope(new CoroutineName("devSkipToday").plus(Dispatchers.getIO()).plus(cVar));
    }

    public static final mr D() {
        return new mr();
    }

    public static final AchievementRepository u() {
        return new AchievementRepository();
    }

    public final mr A() {
        return (mr) this.transform.getValue();
    }

    public final void B() {
        String ssoid = bm.a().getSsoid();
        long jCurrentTimeMillis = System.currentTimeMillis();
        wv8 wv8Var = wv8.a;
        long jL = wv8Var.l(jCurrentTimeMillis);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO().plus(new b(CoroutineExceptionHandler.INSTANCE)), null, new AchievementSkipVM$obeFinish$2(this, wv8Var.d(jL), wv8Var.d(jCurrentTimeMillis), ssoid, jL, jCurrentTimeMillis, null), 2, null);
    }

    public final void C(int skipValue, int reasonValue, int curMonthSkippedCount) {
        this.pendingSkipReason = reasonValue;
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new AchievementSkipVM$skipToday$1(skipValue, reasonValue, curMonthSkippedCount, this, null), 2, null);
    }

    public final void v(String mac, int reasonValue) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new AchievementSkipVM$completeData$1(reasonValue, mac, this, null), 2, null);
    }

    public final void w(@NotNull FitnessProtoV2$SkipToday skipToday) {
        Intrinsics.checkNotNullParameter(skipToday, "skipToday");
        BuildersKt__Builders_commonKt.launch$default(this.mScope, null, null, new AchievementSkipVM$devSkipToday$1(this, null), 3, null);
    }

    public final AchievementRepository x() {
        return (AchievementRepository) this.achievementRepository.getValue();
    }

    /* renamed from: y, reason: from getter */
    public final int getPendingSkipReason() {
        return this.pendingSkipReason;
    }

    @NotNull
    public final OLiveData<Integer> z() {
        return this.skipTodayLiveData;
    }
}
