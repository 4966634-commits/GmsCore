package com.heytap.sports.recommend.service;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.sports.recommend.bean.DisabledCountriesCache;
import com.heytap.sports.recommend.service.FeatureAvailabilityCoordinator;
import com.heytap.sports.recommend.util.FeatureAvailabilityPolicy;
import com.heytap.sportwatch.proto.RecommendProto;
import com.oplus.accountsdk.open.core.web.executor.AcOpenGetTokenExecutor;
import com.oplus.aiunit.vision.gj7;
import com.oplus.aiunit.vision.ha6;
import com.oplus.aiunit.vision.ia6;
import com.oplus.aiunit.vision.irg;
import com.oplus.aiunit.vision.s84;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001:\u00038N6BÊ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012M\b\u0002\u0010\u0017\u001aG\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00160\r\u0012\u0012\b\u0002\u0010\u0018\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\n\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u000b\u0012$\b\u0002\u0010\u001c\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u001f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b \u0010!J.\u0010%\u001a\u00020\u001f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\"\u001a\u00020\u00142\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#H\u0086@¢\u0006\u0004\b%\u0010&J6\u0010*\u001a\u00020)2\b\u0010'\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\"\u001a\u00020\u00142\b\b\u0002\u0010(\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b*\u0010+J6\u0010-\u001a\u00020,2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\"\u001a\u00020\u00142\u0006\u0010(\u001a\u00020\u00142\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#H\u0082@¢\u0006\u0004\b-\u0010.J!\u00102\u001a\u00020\u001f2\u0006\u0010/\u001a\u00020\u000e2\b\u00101\u001a\u0004\u0018\u000100H\u0002¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\u00142\u0006\u0010/\u001a\u00020\u000eH\u0002¢\u0006\u0004\b4\u00105R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010>RY\u0010\u0017\u001aG\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00160\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010?R\u001e\u0010\u0018\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010>R\u0014\u0010\u0019\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010@R0\u0010\u001c\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010E\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010DR \u0010I\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020G0F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010HR\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020\u000e0J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010L¨\u0006O"}, d2 = {"Lcom/heytap/sports/recommend/service/FeatureAvailabilityCoordinator;", "", "Lcom/oplus/aiunit/vision/ia6;", "source", "Lcom/oplus/aiunit/vision/ha6;", "cacheStore", "Lcom/oplus/aiunit/vision/gj7;", "sender", "Lcom/oplus/aiunit/vision/s84;", "countryCodesEqual", "Lkotlin/Function0;", "", "nowMillis", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "accountCountry", "Lcom/heytap/sportwatch/proto/RecommendProto$feature_availability_info;", "payload", "", "hasTarget", "", "onPayloadPrepared", "currentAccountCountry", "refreshTimeoutMillis", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "onConfigurationRefreshed", "<init>", "(Lcom/oplus/aiunit/vision/ia6;Lcom/oplus/aiunit/vision/ha6;Lcom/oplus/aiunit/vision/gj7;Lcom/oplus/aiunit/vision/s84;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;JLkotlin/jvm/functions/Function2;)V", "Lcom/heytap/sports/recommend/service/AiCoachRegionState;", "e", "(Ljava/lang/String;)Lcom/heytap/sports/recommend/service/AiCoachRegionState;", "allowNetwork", "Lcom/oplus/aiunit/vision/irg;", "refreshSession", "f", "(Ljava/lang/String;ZLcom/oplus/aiunit/vision/irg;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "targetMac", "forceRefresh", "Lcom/heytap/sports/recommend/service/FeatureAvailabilitySyncResult;", "k", "(Ljava/lang/String;Ljava/lang/String;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/sports/recommend/service/FeatureAvailabilityCoordinator$a;", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;ZZLcom/oplus/aiunit/vision/irg;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", AcOpenGetTokenExecutor.COUNTRY_KEY, "Lcom/heytap/sports/recommend/bean/DisabledCountriesCache;", "cache", "j", "(Ljava/lang/String;Lcom/heytap/sports/recommend/bean/DisabledCountriesCache;)Lcom/heytap/sports/recommend/service/AiCoachRegionState;", "g", "(Ljava/lang/String;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/ia6;", "b", "Lcom/oplus/aiunit/vision/ha6;", "c", "Lcom/oplus/aiunit/vision/gj7;", "d", "Lcom/oplus/aiunit/vision/s84;", "Lkotlin/jvm/functions/Function0;", "Lkotlin/jvm/functions/Function3;", "J", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/jvm/functions/Function2;", "Lkotlinx/coroutines/sync/Mutex;", "Lkotlinx/coroutines/sync/Mutex;", "mutex", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/heytap/sports/recommend/service/FeatureAvailabilityCoordinator$b;", "Ljava/util/concurrent/ConcurrentHashMap;", "completedRefreshes", "", CmcdData.STREAM_TYPE_LIVE, "Ljava/util/Set;", "forcedSyncCountries", "Origin", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class FeatureAvailabilityCoordinator {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ia6 source;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final ha6 cacheStore;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final gj7 sender;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final s84 countryCodesEqual;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function0<Long> nowMillis;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Function3<String, RecommendProto.feature_availability_info, Boolean, Unit> onPayloadPrepared;

    /* renamed from: g, reason: from kotlin metadata */
    @Nullable
    public final Function0<String> currentAccountCountry;

    /* renamed from: h, reason: from kotlin metadata */
    public final long refreshTimeoutMillis;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Function2<String, Continuation<? super Unit>, Object> onConfigurationRefreshed;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Mutex mutex;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final ConcurrentHashMap<String, b> completedRefreshes;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Set<String> forcedSyncCountries;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.recommend.service.FeatureAvailabilityCoordinator$1, reason: invalid class name */
    public static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.sports.recommend.service.FeatureAvailabilityCoordinator$3", f = "FeatureAvailabilityCoordinator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.sports.recommend.service.FeatureAvailabilityCoordinator$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(String str, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/sports/recommend/service/FeatureAvailabilityCoordinator$Origin;", "", "<init>", "(Ljava/lang/String;I)V", "CACHE", "NETWORK", "STALE", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Origin {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Origin[] $VALUES;
        public static final Origin CACHE = new Origin("CACHE", 0);
        public static final Origin NETWORK = new Origin("NETWORK", 1);
        public static final Origin STALE = new Origin("STALE", 2);

        private static final /* synthetic */ Origin[] $values() {
            return new Origin[]{CACHE, NETWORK, STALE};
        }

        static {
            Origin[] originArr$values = $values();
            $VALUES = originArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(originArr$values);
        }

        private Origin(String str, int i) {
        }

        @NotNull
        public static EnumEntries<Origin> getEntries() {
            return $ENTRIES;
        }

        public static Origin valueOf(String str) {
            return (Origin) Enum.valueOf(Origin.class, str);
        }

        public static Origin[] values() {
            return (Origin[]) $VALUES.clone();
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/sports/recommend/service/FeatureAvailabilityCoordinator$b;", "", "", "succeeded", "<init>", "(Z)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "()Z", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b {

        /* renamed from: a, reason: from kotlin metadata */
        public final boolean succeeded;

        public b(boolean z) {
            this.succeeded = z;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getSucceeded() {
            return this.succeeded;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Origin.values().length];
            try {
                iArr[Origin.CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Origin.NETWORK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Origin.STALE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FeatureAvailabilityCoordinator(@NotNull ia6 source, @NotNull ha6 cacheStore, @NotNull gj7 sender, @NotNull s84 countryCodesEqual, @NotNull Function0<Long> nowMillis, @NotNull Function3<? super String, ? super RecommendProto.feature_availability_info, ? super Boolean, Unit> onPayloadPrepared, @Nullable Function0<String> function0, long j, @NotNull Function2<? super String, ? super Continuation<? super Unit>, ? extends Object> onConfigurationRefreshed) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(cacheStore, "cacheStore");
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(countryCodesEqual, "countryCodesEqual");
        Intrinsics.checkNotNullParameter(nowMillis, "nowMillis");
        Intrinsics.checkNotNullParameter(onPayloadPrepared, "onPayloadPrepared");
        Intrinsics.checkNotNullParameter(onConfigurationRefreshed, "onConfigurationRefreshed");
        this.source = source;
        this.cacheStore = cacheStore;
        this.sender = sender;
        this.countryCodesEqual = countryCodesEqual;
        this.nowMillis = nowMillis;
        this.onPayloadPrepared = onPayloadPrepared;
        this.currentAccountCountry = function0;
        this.refreshTimeoutMillis = j;
        this.onConfigurationRefreshed = onConfigurationRefreshed;
        this.mutex = MutexKt.Mutex$default(false, 1, null);
        this.completedRefreshes = new ConcurrentHashMap<>();
        this.forcedSyncCountries = new LinkedHashSet();
    }

    public static final Unit b(String str, RecommendProto.feature_availability_info feature_availability_infoVar, boolean z) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(feature_availability_infoVar, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object i(FeatureAvailabilityCoordinator featureAvailabilityCoordinator, String str, boolean z, boolean z2, irg irgVar, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            irgVar = null;
        }
        return featureAvailabilityCoordinator.h(str, z, z2, irgVar, continuation);
    }

    public static /* synthetic */ Object l(FeatureAvailabilityCoordinator featureAvailabilityCoordinator, String str, String str2, boolean z, boolean z2, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            z2 = false;
        }
        return featureAvailabilityCoordinator.k(str, str2, z, z2, continuation);
    }

    @NotNull
    public final AiCoachRegionState e(@Nullable String accountCountry) {
        String strE = FeatureAvailabilityPolicy.a.e(accountCountry);
        return (strE.length() != 0 && g(strE)) ? j(strE, this.cacheStore.read(strE)) : AiCoachRegionState.UNKNOWN;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x009f, code lost:
    
        if (r12.invoke(r1, r6) == r0) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(@Nullable String str, boolean z, @Nullable irg irgVar, @NotNull Continuation<? super AiCoachRegionState> continuation) {
        FeatureAvailabilityCoordinator$check$1 featureAvailabilityCoordinator$check$1;
        FeatureAvailabilityCoordinator featureAvailabilityCoordinator;
        String str2;
        boolean z2;
        irg irgVar2;
        Decision decision;
        if (continuation instanceof FeatureAvailabilityCoordinator$check$1) {
            featureAvailabilityCoordinator$check$1 = (FeatureAvailabilityCoordinator$check$1) continuation;
            int i = featureAvailabilityCoordinator$check$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                featureAvailabilityCoordinator$check$1.label = i - Integer.MIN_VALUE;
            } else {
                featureAvailabilityCoordinator$check$1 = new FeatureAvailabilityCoordinator$check$1(this, continuation);
            }
        }
        FeatureAvailabilityCoordinator$check$1 featureAvailabilityCoordinator$check$12 = featureAvailabilityCoordinator$check$1;
        Object objH = featureAvailabilityCoordinator$check$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = featureAvailabilityCoordinator$check$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objH);
            featureAvailabilityCoordinator$check$12.L$0 = str;
            featureAvailabilityCoordinator$check$12.L$1 = SpillingKt.nullOutSpilledVariable(irgVar);
            featureAvailabilityCoordinator$check$12.Z$0 = z;
            featureAvailabilityCoordinator$check$12.label = 1;
            featureAvailabilityCoordinator = this;
            objH = featureAvailabilityCoordinator.h(str, z, false, irgVar, featureAvailabilityCoordinator$check$12);
            if (objH != coroutine_suspended) {
                str2 = str;
                z2 = z;
                irgVar2 = irgVar;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            decision = (Decision) featureAvailabilityCoordinator$check$12.L$2;
            ResultKt.throwOnFailure(objH);
            return decision.getState();
        }
        z2 = featureAvailabilityCoordinator$check$12.Z$0;
        irgVar2 = (irg) featureAvailabilityCoordinator$check$12.L$1;
        str2 = (String) featureAvailabilityCoordinator$check$12.L$0;
        ResultKt.throwOnFailure(objH);
        featureAvailabilityCoordinator = this;
        decision = (Decision) objH;
        if (decision.getRefreshed()) {
            JobKt.ensureActive(featureAvailabilityCoordinator$check$12.get$context());
            Function2<String, Continuation<? super Unit>, Object> function2 = featureAvailabilityCoordinator.onConfigurationRefreshed;
            String strE = FeatureAvailabilityPolicy.a.e(str2);
            featureAvailabilityCoordinator$check$12.L$0 = SpillingKt.nullOutSpilledVariable(str2);
            featureAvailabilityCoordinator$check$12.L$1 = SpillingKt.nullOutSpilledVariable(irgVar2);
            featureAvailabilityCoordinator$check$12.L$2 = decision;
            featureAvailabilityCoordinator$check$12.Z$0 = z2;
            featureAvailabilityCoordinator$check$12.label = 2;
        }
        return decision.getState();
    }

    public final boolean g(String country) {
        Function0<String> function0 = this.currentAccountCountry;
        if (function0 != null) {
            return Intrinsics.areEqual(FeatureAvailabilityPolicy.a.e(function0.invoke()), country);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0263 A[Catch: all -> 0x004e, TRY_LEAVE, TryCatch #3 {all -> 0x004e, blocks: (B:13:0x0049, B:88:0x0214, B:92:0x0219, B:97:0x0227, B:99:0x024c, B:100:0x0253, B:102:0x0263, B:105:0x0277, B:107:0x0285, B:109:0x028a, B:108:0x0288, B:112:0x0295, B:35:0x00ee, B:37:0x00fb, B:40:0x0110, B:42:0x011f, B:44:0x0125, B:47:0x013c, B:51:0x014a, B:54:0x0155, B:56:0x015b, B:57:0x0162, B:59:0x016a, B:61:0x0170, B:64:0x0177, B:63:0x0174, B:68:0x0185, B:73:0x0192, B:75:0x01a6, B:80:0x01c3, B:82:0x01c9, B:84:0x01db, B:113:0x0296), top: B:119:0x0029, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0277 A[Catch: all -> 0x004e, TRY_ENTER, TryCatch #3 {all -> 0x004e, blocks: (B:13:0x0049, B:88:0x0214, B:92:0x0219, B:97:0x0227, B:99:0x024c, B:100:0x0253, B:102:0x0263, B:105:0x0277, B:107:0x0285, B:109:0x028a, B:108:0x0288, B:112:0x0295, B:35:0x00ee, B:37:0x00fb, B:40:0x0110, B:42:0x011f, B:44:0x0125, B:47:0x013c, B:51:0x014a, B:54:0x0155, B:56:0x015b, B:57:0x0162, B:59:0x016a, B:61:0x0170, B:64:0x0177, B:63:0x0174, B:68:0x0185, B:73:0x0192, B:75:0x01a6, B:80:0x01c3, B:82:0x01c9, B:84:0x01db, B:113:0x0296), top: B:119:0x0029, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0227 A[Catch: all -> 0x004e, TryCatch #3 {all -> 0x004e, blocks: (B:13:0x0049, B:88:0x0214, B:92:0x0219, B:97:0x0227, B:99:0x024c, B:100:0x0253, B:102:0x0263, B:105:0x0277, B:107:0x0285, B:109:0x028a, B:108:0x0288, B:112:0x0295, B:35:0x00ee, B:37:0x00fb, B:40:0x0110, B:42:0x011f, B:44:0x0125, B:47:0x013c, B:51:0x014a, B:54:0x0155, B:56:0x015b, B:57:0x0162, B:59:0x016a, B:61:0x0170, B:64:0x0177, B:63:0x0174, B:68:0x0185, B:73:0x0192, B:75:0x01a6, B:80:0x01c3, B:82:0x01c9, B:84:0x01db, B:113:0x0296), top: B:119:0x0029, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(String str, boolean z, boolean z2, irg irgVar, Continuation<? super Decision> continuation) {
        FeatureAvailabilityCoordinator$resolve$1 featureAvailabilityCoordinator$resolve$1;
        b bVar;
        boolean z3;
        String str2;
        irg irgVar2;
        boolean z4;
        String str3;
        String str4;
        Decision decision;
        List<String> list;
        if (continuation instanceof FeatureAvailabilityCoordinator$resolve$1) {
            featureAvailabilityCoordinator$resolve$1 = (FeatureAvailabilityCoordinator$resolve$1) continuation;
            int i = featureAvailabilityCoordinator$resolve$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                featureAvailabilityCoordinator$resolve$1.label = i - Integer.MIN_VALUE;
            } else {
                featureAvailabilityCoordinator$resolve$1 = new FeatureAvailabilityCoordinator$resolve$1(this, continuation);
            }
        }
        Object objWithTimeoutOrNull = featureAvailabilityCoordinator$resolve$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = featureAvailabilityCoordinator$resolve$1.label;
        try {
            try {
                if (i2 == 0) {
                    ResultKt.throwOnFailure(objWithTimeoutOrNull);
                    String strE = FeatureAvailabilityPolicy.a.e(str);
                    if (strE.length() == 0) {
                        return new Decision(AiCoachRegionState.UNKNOWN, Origin.STALE, false, 4, null);
                    }
                    if (irgVar != null && !irgVar.a(strE)) {
                        return new Decision(AiCoachRegionState.UNKNOWN, Origin.STALE, false, 4, null);
                    }
                    bVar = this.completedRefreshes.get(strE);
                    Mutex mutex = this.mutex;
                    featureAvailabilityCoordinator$resolve$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    featureAvailabilityCoordinator$resolve$1.L$1 = irgVar;
                    featureAvailabilityCoordinator$resolve$1.L$2 = strE;
                    featureAvailabilityCoordinator$resolve$1.L$3 = bVar;
                    z3 = z;
                    featureAvailabilityCoordinator$resolve$1.Z$0 = z3;
                    featureAvailabilityCoordinator$resolve$1.Z$1 = z2;
                    featureAvailabilityCoordinator$resolve$1.label = 1;
                    if (Mutex.DefaultImpls.lock$default(mutex, null, featureAvailabilityCoordinator$resolve$1, 1, null) != coroutine_suspended) {
                        str2 = strE;
                        irgVar2 = irgVar;
                        z4 = z2;
                        str3 = str;
                    }
                    return coroutine_suspended;
                }
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z4 = featureAvailabilityCoordinator$resolve$1.Z$1;
                    str4 = (String) featureAvailabilityCoordinator$resolve$1.L$2;
                    try {
                        ResultKt.throwOnFailure(objWithTimeoutOrNull);
                        list = (List) objWithTimeoutOrNull;
                    } catch (Exception unused) {
                        list = null;
                        JobKt.ensureActive(featureAvailabilityCoordinator$resolve$1.get$context());
                        if (list == null) {
                        }
                        if (list != null) {
                        }
                        this.completedRefreshes.put(str4, new b(z));
                        if (g(str4)) {
                        }
                    }
                    JobKt.ensureActive(featureAvailabilityCoordinator$resolve$1.get$context());
                    boolean z5 = list == null;
                    if (list != null) {
                        DisabledCountriesCache disabledCountriesCache = new DisabledCountriesCache(this.nowMillis.invoke().longValue(), FeatureAvailabilityPolicy.a.f(list));
                        JobKt.ensureActive(featureAvailabilityCoordinator$resolve$1.get$context());
                        this.cacheStore.a(str4, disabledCountriesCache);
                        if (z4) {
                            this.forcedSyncCountries.add(str4);
                        }
                    }
                    this.completedRefreshes.put(str4, new b(z5));
                    if (g(str4)) {
                        return new Decision(AiCoachRegionState.UNKNOWN, Origin.STALE, false, 4, null);
                    }
                    return new Decision(j(str4, this.cacheStore.read(str4)), z5 ? Origin.NETWORK : Origin.STALE, z5);
                }
                z4 = featureAvailabilityCoordinator$resolve$1.Z$1;
                boolean z6 = featureAvailabilityCoordinator$resolve$1.Z$0;
                bVar = (b) featureAvailabilityCoordinator$resolve$1.L$3;
                str2 = (String) featureAvailabilityCoordinator$resolve$1.L$2;
                irg irgVar3 = (irg) featureAvailabilityCoordinator$resolve$1.L$1;
                str3 = (String) featureAvailabilityCoordinator$resolve$1.L$0;
                ResultKt.throwOnFailure(objWithTimeoutOrNull);
                irgVar2 = irgVar3;
                z3 = z6;
                JobKt.ensureActive(featureAvailabilityCoordinator$resolve$1.get$context());
                if (!g(str2)) {
                    Decision decision2 = new Decision(AiCoachRegionState.UNKNOWN, Origin.STALE, false, 4, null);
                    Mutex.DefaultImpls.unlock$default(this.mutex, null, 1, null);
                    return decision2;
                }
                DisabledCountriesCache disabledCountriesCache2 = this.cacheStore.read(str2);
                JobKt.ensureActive(featureAvailabilityCoordinator$resolve$1.get$context());
                if (irgVar2 != null && irgVar2.b()) {
                    Decision decision3 = new Decision(j(str2, disabledCountriesCache2), Origin.STALE, false, 4, null);
                    Mutex.DefaultImpls.unlock$default(this.mutex, null, 1, null);
                    return decision3;
                }
                b bVar2 = this.completedRefreshes.get(str2);
                if (bVar2 != bVar) {
                    if (z3 && irgVar2 != null) {
                        Boxing.boxBoolean(irgVar2.c());
                    }
                    if (z4 && bVar2 != null && bVar2.getSucceeded()) {
                        this.forcedSyncCountries.add(str2);
                    }
                    Decision decision4 = new Decision(j(str2, disabledCountriesCache2), (bVar2 == null || !bVar2.getSucceeded()) ? Origin.STALE : Origin.NETWORK, false, 4, null);
                    Mutex.DefaultImpls.unlock$default(this.mutex, null, 1, null);
                    return decision4;
                }
                int i3 = (!z4 || this.forcedSyncCountries.contains(str2)) ? 0 : 1;
                if (i3 == 0 && FeatureAvailabilityPolicy.a.d(disabledCountriesCache2, this.nowMillis.invoke().longValue())) {
                    decision = new Decision(j(str2, disabledCountriesCache2), Origin.CACHE, false, 4, null);
                } else {
                    if (!z3) {
                        return new Decision(j(str2, disabledCountriesCache2), Origin.STALE, false, 4, null);
                    }
                    if (irgVar2 == null || irgVar2.c()) {
                        try {
                            long j = this.refreshTimeoutMillis;
                            FeatureAvailabilityCoordinator$resolve$fetched$1 featureAvailabilityCoordinator$resolve$fetched$1 = new FeatureAvailabilityCoordinator$resolve$fetched$1(this, null);
                            featureAvailabilityCoordinator$resolve$1.L$0 = SpillingKt.nullOutSpilledVariable(str3);
                            featureAvailabilityCoordinator$resolve$1.L$1 = SpillingKt.nullOutSpilledVariable(irgVar2);
                            featureAvailabilityCoordinator$resolve$1.L$2 = str2;
                            featureAvailabilityCoordinator$resolve$1.L$3 = SpillingKt.nullOutSpilledVariable(bVar);
                            featureAvailabilityCoordinator$resolve$1.L$4 = SpillingKt.nullOutSpilledVariable(disabledCountriesCache2);
                            featureAvailabilityCoordinator$resolve$1.L$5 = SpillingKt.nullOutSpilledVariable(bVar2);
                            featureAvailabilityCoordinator$resolve$1.Z$0 = z3;
                            featureAvailabilityCoordinator$resolve$1.Z$1 = z4;
                            featureAvailabilityCoordinator$resolve$1.I$0 = i3;
                            featureAvailabilityCoordinator$resolve$1.label = 2;
                            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(j, featureAvailabilityCoordinator$resolve$fetched$1, featureAvailabilityCoordinator$resolve$1);
                        } catch (Exception unused2) {
                            str4 = str2;
                            list = null;
                            JobKt.ensureActive(featureAvailabilityCoordinator$resolve$1.get$context());
                            if (list == null) {
                            }
                            if (list != null) {
                            }
                            this.completedRefreshes.put(str4, new b(z5));
                            if (g(str4)) {
                            }
                        }
                        if (objWithTimeoutOrNull != coroutine_suspended) {
                            str4 = str2;
                            list = (List) objWithTimeoutOrNull;
                            JobKt.ensureActive(featureAvailabilityCoordinator$resolve$1.get$context());
                            if (list == null) {
                            }
                            if (list != null) {
                            }
                            this.completedRefreshes.put(str4, new b(z5));
                            if (g(str4)) {
                            }
                        }
                        return coroutine_suspended;
                    }
                    decision = new Decision(j(str2, disabledCountriesCache2), Origin.STALE, false, 4, null);
                }
                return decision;
            } catch (CancellationException e) {
                throw e;
            }
        } finally {
            Object obj = null;
            Mutex.DefaultImpls.unlock$default(this.mutex, obj, 1, obj);
        }
    }

    public final AiCoachRegionState j(String country, DisabledCountriesCache cache) {
        return (cache == null || cache.getLastSuccessAtMillis() <= 0) ? AiCoachRegionState.UNKNOWN : FeatureAvailabilityPolicy.a.b(country, cache.getCountries(), new FeatureAvailabilityCoordinator$stateFromCache$1(this.countryCodesEqual)) ? AiCoachRegionState.DISABLED : AiCoachRegionState.AVAILABLE;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(@Nullable String str, @Nullable String str2, boolean z, boolean z2, @NotNull Continuation<? super FeatureAvailabilitySyncResult> continuation) {
        FeatureAvailabilityCoordinator$sync$1 featureAvailabilityCoordinator$sync$1;
        FeatureAvailabilityCoordinator featureAvailabilityCoordinator;
        String str3;
        String str4;
        if (continuation instanceof FeatureAvailabilityCoordinator$sync$1) {
            featureAvailabilityCoordinator$sync$1 = (FeatureAvailabilityCoordinator$sync$1) continuation;
            int i = featureAvailabilityCoordinator$sync$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                featureAvailabilityCoordinator$sync$1.label = i - Integer.MIN_VALUE;
            } else {
                featureAvailabilityCoordinator$sync$1 = new FeatureAvailabilityCoordinator$sync$1(this, continuation);
            }
        }
        FeatureAvailabilityCoordinator$sync$1 featureAvailabilityCoordinator$sync$12 = featureAvailabilityCoordinator$sync$1;
        Object objI = featureAvailabilityCoordinator$sync$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = featureAvailabilityCoordinator$sync$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objI);
            String strE = FeatureAvailabilityPolicy.a.e(str2);
            if (strE.length() == 0) {
                return FeatureAvailabilitySyncResult.SKIPPED_NO_COUNTRY;
            }
            featureAvailabilityCoordinator$sync$12.L$0 = str;
            featureAvailabilityCoordinator$sync$12.L$1 = SpillingKt.nullOutSpilledVariable(str2);
            featureAvailabilityCoordinator$sync$12.L$2 = strE;
            featureAvailabilityCoordinator$sync$12.Z$0 = z;
            featureAvailabilityCoordinator$sync$12.Z$1 = z2;
            featureAvailabilityCoordinator$sync$12.label = 1;
            featureAvailabilityCoordinator = this;
            objI = i(featureAvailabilityCoordinator, strE, z, z2, null, featureAvailabilityCoordinator$sync$12, 8, null);
            if (objI == coroutine_suspended) {
                return coroutine_suspended;
            }
            str3 = str;
            str4 = strE;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str4 = (String) featureAvailabilityCoordinator$sync$12.L$2;
            str3 = (String) featureAvailabilityCoordinator$sync$12.L$0;
            ResultKt.throwOnFailure(objI);
            featureAvailabilityCoordinator = this;
        }
        Decision decision = (Decision) objI;
        if (!featureAvailabilityCoordinator.g(str4)) {
            return FeatureAvailabilitySyncResult.SKIPPED_NO_COUNTRY;
        }
        if (decision.getState() == AiCoachRegionState.UNKNOWN) {
            return FeatureAvailabilitySyncResult.SKIPPED_NO_DATA;
        }
        RecommendProto.feature_availability_info feature_availability_infoVarH = FeatureAvailabilityPolicy.a.h(decision.getState() == AiCoachRegionState.DISABLED);
        featureAvailabilityCoordinator.onPayloadPrepared.invoke(str4, feature_availability_infoVarH, Boxing.boxBoolean(str3 != null));
        JobKt.ensureActive(featureAvailabilityCoordinator$sync$12.get$context());
        if (str3 == null) {
            return decision.getOrigin() == Origin.NETWORK ? FeatureAvailabilitySyncResult.REFRESHED_FROM_NETWORK_NO_TARGET : FeatureAvailabilitySyncResult.SKIPPED_NO_TARGET;
        }
        JobKt.ensureActive(featureAvailabilityCoordinator$sync$12.get$context());
        featureAvailabilityCoordinator.sender.a(str3, feature_availability_infoVarH);
        int i3 = c.$EnumSwitchMapping$0[decision.getOrigin().ordinal()];
        if (i3 == 1) {
            return FeatureAvailabilitySyncResult.SENT_FROM_FRESH_CACHE;
        }
        if (i3 == 2) {
            return FeatureAvailabilitySyncResult.SENT_FROM_NETWORK;
        }
        if (i3 == 3) {
            return FeatureAvailabilitySyncResult.SENT_FROM_STALE_CACHE;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0082\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001a\u001a\u0004\b\u0017\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/heytap/sports/recommend/service/FeatureAvailabilityCoordinator$a;", "", "Lcom/heytap/sports/recommend/service/AiCoachRegionState;", "state", "Lcom/heytap/sports/recommend/service/FeatureAvailabilityCoordinator$Origin;", TtmlNode.ATTR_TTS_ORIGIN, "", "refreshed", "<init>", "(Lcom/heytap/sports/recommend/service/AiCoachRegionState;Lcom/heytap/sports/recommend/service/FeatureAvailabilityCoordinator$Origin;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/sports/recommend/service/AiCoachRegionState;", "c", "()Lcom/heytap/sports/recommend/service/AiCoachRegionState;", "b", "Lcom/heytap/sports/recommend/service/FeatureAvailabilityCoordinator$Origin;", "()Lcom/heytap/sports/recommend/service/FeatureAvailabilityCoordinator$Origin;", "Z", "()Z", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.recommend.service.FeatureAvailabilityCoordinator$a, reason: from toString */
    public static final /* data */ class Decision {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final AiCoachRegionState state;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Origin origin;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean refreshed;

        public Decision(@NotNull AiCoachRegionState state, @NotNull Origin origin, boolean z) {
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(origin, "origin");
            this.state = state;
            this.origin = origin;
            this.refreshed = z;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Origin getOrigin() {
            return this.origin;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getRefreshed() {
            return this.refreshed;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final AiCoachRegionState getState() {
            return this.state;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Decision)) {
                return false;
            }
            Decision decision = (Decision) other;
            return this.state == decision.state && this.origin == decision.origin && this.refreshed == decision.refreshed;
        }

        public int hashCode() {
            return (((this.state.hashCode() * 31) + this.origin.hashCode()) * 31) + Boolean.hashCode(this.refreshed);
        }

        @NotNull
        public String toString() {
            return "Decision(state=" + this.state + ", origin=" + this.origin + ", refreshed=" + this.refreshed + ")";
        }

        public /* synthetic */ Decision(AiCoachRegionState aiCoachRegionState, Origin origin, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(aiCoachRegionState, origin, (i & 4) != 0 ? false : z);
        }
    }

    public /* synthetic */ FeatureAvailabilityCoordinator(ia6 ia6Var, ha6 ha6Var, gj7 gj7Var, s84 s84Var, Function0 function0, Function3 function3, Function0 function02, long j, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(ia6Var, ha6Var, gj7Var, s84Var, (i & 16) != 0 ? AnonymousClass1.INSTANCE : function0, (i & 32) != 0 ? new Function3() { // from class: com.oplus.aiunit.vision.bj7
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return FeatureAvailabilityCoordinator.b((String) obj, (RecommendProto.feature_availability_info) obj2, ((Boolean) obj3).booleanValue());
            }
        } : function3, (i & 64) != 0 ? null : function02, (i & 128) != 0 ? 20000L : j, (i & 256) != 0 ? new AnonymousClass3(null) : function2);
    }
}
