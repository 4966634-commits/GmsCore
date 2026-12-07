package com.heytap.health.menstrual_period.net;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.heytap.health.menstrual.data.CycleSetting;
import com.heytap.health.menstrual.inter.MenstrualAlarmService;
import com.heytap.health.menstrual.inter.MenstrualService;
import com.heytap.health.menstrual_period.data.SymptomType;
import com.heytap.health.menstrual_period.net.CycleNetRepository;
import com.heytap.health.menstrual_period.notify.MenstrualAlarmImpl;
import com.heytap.health.menstrual_period.sp.MenstrualSpConfig;
import com.heytap.health.network.core.BaseResponse;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fl4;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.jln;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.r0c;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.vtb;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 12\u00020\u0001:\u0003!23B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u000bH\u0086@¢\u0006\u0004\b\u000f\u0010\nJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0086@¢\u0006\u0004\b\u0011\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u0012\u0010\nJ\r\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u0016\u0010\u0017J \u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001d\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0082@¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001f\u0010\u0014R\u0017\u0010%\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001b\u0010+\u001a\u00020&8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001b\u00100\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010(\u001a\u0004\b.\u0010/¨\u00064"}, d2 = {"Lcom/heytap/health/menstrual_period/net/CycleNetRepository;", "", "<init>", "()V", "", "dataStr", "", "r", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.STREAM_TYPE_LIVE, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/menstrual/data/CycleSetting;", "cycleSetting", TtmlNode.TAG_P, "(Lcom/heytap/health/menstrual/data/CycleSetting;)V", "k", "Lcom/heytap/health/menstrual_period/net/CycleNetRepository$MarkSymptoms;", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lcom/heytap/health/menstrual_period/net/CycleNetRepository$MarkSymptoms;", "markSymptoms", "q", "(Lcom/heytap/health/menstrual_period/net/CycleNetRepository$MarkSymptoms;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/menstrual_period/net/CycleNetRepository$SyncDataType;", "syncDataType", "settingValue", CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/health/menstrual_period/net/CycleNetRepository$SyncDataType;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "n", "(Lcom/heytap/health/menstrual_period/net/CycleNetRepository$SyncDataType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "Lkotlinx/coroutines/CoroutineExceptionHandler;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlinx/coroutines/CoroutineExceptionHandler;", "getExceptionHandler", "()Lkotlinx/coroutines/CoroutineExceptionHandler;", "exceptionHandler", "Lcom/heytap/health/menstrual/inter/MenstrualService;", "b", "Lkotlin/Lazy;", "j", "()Lcom/heytap/health/menstrual/inter/MenstrualService;", NotificationCompat.CATEGORY_SERVICE, "Lcom/heytap/health/menstrual/inter/MenstrualAlarmService;", "c", "g", "()Lcom/heytap/health/menstrual/inter/MenstrualAlarmService;", "alarmService", "d", "MarkSymptoms", "SyncDataType", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCycleNetRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CycleNetRepository.kt\ncom/heytap/health/menstrual_period/net/CycleNetRepository\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,292:1\n46#2,4:293\n*S KotlinDebug\n*F\n+ 1 CycleNetRepository.kt\ncom/heytap/health/menstrual_period/net/CycleNetRepository\n*L\n41#1:293,4\n*E\n"})
/* loaded from: classes10.dex */
public final class CycleNetRepository {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int e = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final CoroutineExceptionHandler exceptionHandler = new b(CoroutineExceptionHandler.INSTANCE);

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy service = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ck4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CycleNetRepository.o();
        }
    });

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy alarmService = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.dk4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CycleNetRepository.e();
        }
    });

    @StabilityInferred(parameters = 0)
    @Keep
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u0004HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/heytap/health/menstrual_period/net/CycleNetRepository$MarkSymptoms;", "", "followSymptoms", "", "", "<init>", "(Ljava/util/List;)V", "getFollowSymptoms", "()Ljava/util/List;", "component1", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MarkSymptoms {
        public static final int $stable = 8;

        @Nullable
        private final List<Integer> followSymptoms;

        public MarkSymptoms(@Nullable List<Integer> list) {
            this.followSymptoms = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MarkSymptoms copy$default(MarkSymptoms markSymptoms, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = markSymptoms.followSymptoms;
            }
            return markSymptoms.copy(list);
        }

        @Nullable
        public final List<Integer> component1() {
            return this.followSymptoms;
        }

        @NotNull
        public final MarkSymptoms copy(@Nullable List<Integer> followSymptoms) {
            return new MarkSymptoms(followSymptoms);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MarkSymptoms) && Intrinsics.areEqual(this.followSymptoms, ((MarkSymptoms) other).followSymptoms);
        }

        @Nullable
        public final List<Integer> getFollowSymptoms() {
            return this.followSymptoms;
        }

        public int hashCode() {
            List<Integer> list = this.followSymptoms;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        @NotNull
        public String toString() {
            return "MarkSymptoms(followSymptoms=" + this.followSymptoms + ")";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/heytap/health/menstrual_period/net/CycleNetRepository$SyncDataType;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "SETTING", "QUESTIONNAIRE", "MARKED_SYMPTOMS", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SyncDataType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ SyncDataType[] $VALUES;

        @NotNull
        private final String key;
        public static final SyncDataType SETTING = new SyncDataType("SETTING", 0, "menstrual_cycle_setting_key");
        public static final SyncDataType QUESTIONNAIRE = new SyncDataType("QUESTIONNAIRE", 1, "questionnaire_key");
        public static final SyncDataType MARKED_SYMPTOMS = new SyncDataType("MARKED_SYMPTOMS", 2, "marked_symptom");

        private static final /* synthetic */ SyncDataType[] $values() {
            return new SyncDataType[]{SETTING, QUESTIONNAIRE, MARKED_SYMPTOMS};
        }

        static {
            SyncDataType[] syncDataTypeArr$values = $values();
            $VALUES = syncDataTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(syncDataTypeArr$values);
        }

        private SyncDataType(String str, int i, String str2) {
            this.key = str2;
        }

        @NotNull
        public static EnumEntries<SyncDataType> getEntries() {
            return $ENTRIES;
        }

        public static SyncDataType valueOf(String str) {
            return (SyncDataType) Enum.valueOf(SyncDataType.class, str);
        }

        public static SyncDataType[] values() {
            return (SyncDataType[]) $VALUES.clone();
        }

        @NotNull
        public final String getKey() {
            return this.key;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/heytap/health/menstrual_period/net/CycleNetRepository$a;", "", "<init>", "()V", "", "settingValue", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Z", "TAG", "Ljava/lang/String;", "MENSTRUAL_CYCLE_SETTING_KEY", "QUESTIONNAIRE_KEY", "MARKED_SYMPTOMS_KEY", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.menstrual_period.net.CycleNetRepository$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(@Nullable String settingValue) {
            return settingValue == null || StringsKt.isBlank(settingValue);
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 CycleNetRepository.kt\ncom/heytap/health/menstrual_period/net/CycleNetRepository\n*L\n1#1,48:1\n42#2,2:49\n*E\n"})
    public static final class b extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public b(CoroutineExceptionHandler.Companion companion) {
            super(companion);
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public void handleException(CoroutineContext context, Throwable exception) {
            f2b.g("CycleNetRepository", "net error:" + exception.getMessage());
        }
    }

    public static final MenstrualAlarmImpl e() {
        return new MenstrualAlarmImpl();
    }

    public static final MenstrualService o() {
        return (MenstrualService) u1.c().g(MenstrualService.class);
    }

    public final MarkSymptoms f() {
        return new MarkSymptoms(CollectionsKt.mutableListOf(Integer.valueOf(SymptomType.Type.PhysicalSymptom.getType()), Integer.valueOf(SymptomType.Type.Feelings.getType()), Integer.valueOf(SymptomType.Type.Skin.getType()), Integer.valueOf(SymptomType.Type.Sexual.getType()), Integer.valueOf(SymptomType.Type.SecretionForm.getType()), Integer.valueOf(SymptomType.Type.OvulationTest.getType())));
    }

    public final MenstrualAlarmService g() {
        return (MenstrualAlarmService) this.alarmService.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(@NotNull Continuation<? super MarkSymptoms> continuation) throws JsonSyntaxException {
        CycleNetRepository$getCurSelectedSymptom$1 cycleNetRepository$getCurSelectedSymptom$1;
        if (continuation instanceof CycleNetRepository$getCurSelectedSymptom$1) {
            cycleNetRepository$getCurSelectedSymptom$1 = (CycleNetRepository$getCurSelectedSymptom$1) continuation;
            int i = cycleNetRepository$getCurSelectedSymptom$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                cycleNetRepository$getCurSelectedSymptom$1.label = i - Integer.MIN_VALUE;
            } else {
                cycleNetRepository$getCurSelectedSymptom$1 = new CycleNetRepository$getCurSelectedSymptom$1(this, continuation);
            }
        }
        Object objM = cycleNetRepository$getCurSelectedSymptom$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cycleNetRepository$getCurSelectedSymptom$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objM);
            cycleNetRepository$getCurSelectedSymptom$1.label = 1;
            objM = m(cycleNetRepository$getCurSelectedSymptom$1);
            if (objM == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objM);
        }
        MarkSymptoms markSymptoms = (MarkSymptoms) objM;
        return markSymptoms == null ? i() : markSymptoms;
    }

    @NotNull
    public final MarkSymptoms i() throws JsonSyntaxException {
        String strW = r0c.w();
        if (strW == null || strW.length() == 0) {
            return f();
        }
        Object objFromJson = new Gson().fromJson(strW, (Class<Object>) MarkSymptoms.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return (MarkSymptoms) objFromJson;
    }

    @NotNull
    public final MenstrualService j() {
        Object value = this.service.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (MenstrualService) value;
    }

    @Nullable
    public final Object k(@NotNull Continuation<? super CycleSetting> continuation) {
        f2b.o("CycleNetRepository", "queryCycleSetting,caller:" + jln.a());
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(fw8.a.e()), this.exceptionHandler, null, new CycleNetRepository$queryCycleSetting$2$1(this, safeContinuation, null), 2, null);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(@NotNull Continuation<? super Unit> continuation) {
        CycleNetRepository$queryMenstrualCyclePredictiveData$1 cycleNetRepository$queryMenstrualCyclePredictiveData$1;
        if (continuation instanceof CycleNetRepository$queryMenstrualCyclePredictiveData$1) {
            cycleNetRepository$queryMenstrualCyclePredictiveData$1 = (CycleNetRepository$queryMenstrualCyclePredictiveData$1) continuation;
            int i = cycleNetRepository$queryMenstrualCyclePredictiveData$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                cycleNetRepository$queryMenstrualCyclePredictiveData$1.label = i - Integer.MIN_VALUE;
            } else {
                cycleNetRepository$queryMenstrualCyclePredictiveData$1 = new CycleNetRepository$queryMenstrualCyclePredictiveData$1(this, continuation);
            }
        }
        Object objA = cycleNetRepository$queryMenstrualCyclePredictiveData$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cycleNetRepository$queryMenstrualCyclePredictiveData$1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objA);
                HashMap map = new HashMap();
                map.put("settingKey", MenstrualSpConfig.MENSTRUAL_CYCLE_PREDICTIVE_DATA_KEY);
                vtb vtbVar = (vtb) k3h.b(vtb.class);
                cycleNetRepository$queryMenstrualCyclePredictiveData$1.L$0 = SpillingKt.nullOutSpilledVariable(map);
                cycleNetRepository$queryMenstrualCyclePredictiveData$1.label = 1;
                objA = vtbVar.a(map, cycleNetRepository$queryMenstrualCyclePredictiveData$1);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objA);
            }
            BaseResponse baseResponse = (BaseResponse) objA;
            if (!baseResponse.isSuccess()) {
                f2b.o("CycleNetRepository", "queryMenstrualCyclePredictiveData error:" + baseResponse.getErrorCode() + Consistents.SPLIT_DOS + baseResponse.getMessage());
            } else if (baseResponse.getBody() != null) {
                Object body = baseResponse.getBody();
                Intrinsics.checkNotNull(body, "null cannot be cast to non-null type com.heytap.health.menstrual_period.net.SwitchUserResult");
                SwitchUserResult switchUserResult = (SwitchUserResult) body;
                f2b.o("CycleNetRepository", "MenstrualCyclePredictiveData switchResult:" + switchUserResult);
                String settingValue = switchUserResult.getSettingValue();
                if (INSTANCE.a(settingValue)) {
                    r0c.m0("");
                } else {
                    r0c.m0(settingValue);
                }
            } else {
                f2b.o("CycleNetRepository", "net has no this MenstrualCyclePredictiveData value");
            }
        } catch (Exception e2) {
            f2b.g("CycleNetRepository", "queryMenstrualCyclePredictiveData error:" + e2.getMessage());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(@NotNull Continuation<? super MarkSymptoms> continuation) throws JsonSyntaxException {
        CycleNetRepository$queryNetMarkedSymptoms$1 cycleNetRepository$queryNetMarkedSymptoms$1;
        if (continuation instanceof CycleNetRepository$queryNetMarkedSymptoms$1) {
            cycleNetRepository$queryNetMarkedSymptoms$1 = (CycleNetRepository$queryNetMarkedSymptoms$1) continuation;
            int i = cycleNetRepository$queryNetMarkedSymptoms$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                cycleNetRepository$queryNetMarkedSymptoms$1.label = i - Integer.MIN_VALUE;
            } else {
                cycleNetRepository$queryNetMarkedSymptoms$1 = new CycleNetRepository$queryNetMarkedSymptoms$1(this, continuation);
            }
        }
        Object objN = cycleNetRepository$queryNetMarkedSymptoms$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cycleNetRepository$queryNetMarkedSymptoms$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objN);
            f2b.o("CycleNetRepository", "queryMarkedSymptoms,caller:" + jln.a());
            SyncDataType syncDataType = SyncDataType.MARKED_SYMPTOMS;
            cycleNetRepository$queryNetMarkedSymptoms$1.label = 1;
            objN = n(syncDataType, cycleNetRepository$queryNetMarkedSymptoms$1);
            if (objN == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objN);
        }
        String str = (String) objN;
        if (str == null || str.length() == 0) {
            f2b.o("CycleNetRepository", "queryNetMarkedSymptoms error, result is empty");
            return null;
        }
        Object objFromJson = new Gson().fromJson(str, (Class<Object>) MarkSymptoms.class);
        Intrinsics.checkNotNull(objFromJson, "null cannot be cast to non-null type com.heytap.health.menstrual_period.net.CycleNetRepository.MarkSymptoms");
        return (MarkSymptoms) objFromJson;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(SyncDataType syncDataType, Continuation<? super String> continuation) {
        CycleNetRepository$querySetting$1 cycleNetRepository$querySetting$1;
        if (continuation instanceof CycleNetRepository$querySetting$1) {
            cycleNetRepository$querySetting$1 = (CycleNetRepository$querySetting$1) continuation;
            int i = cycleNetRepository$querySetting$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                cycleNetRepository$querySetting$1.label = i - Integer.MIN_VALUE;
            } else {
                cycleNetRepository$querySetting$1 = new CycleNetRepository$querySetting$1(this, continuation);
            }
        }
        Object objA = cycleNetRepository$querySetting$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cycleNetRepository$querySetting$1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objA);
                f2b.o("CycleNetRepository", "querySetting:" + syncDataType + ",curThread:" + Thread.currentThread());
                HashMap map = new HashMap();
                map.put("settingKey", syncDataType.getKey());
                vtb vtbVar = (vtb) k3h.b(vtb.class);
                cycleNetRepository$querySetting$1.L$0 = syncDataType;
                cycleNetRepository$querySetting$1.L$1 = SpillingKt.nullOutSpilledVariable(map);
                cycleNetRepository$querySetting$1.label = 1;
                objA = vtbVar.a(map, cycleNetRepository$querySetting$1);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                syncDataType = (SyncDataType) cycleNetRepository$querySetting$1.L$0;
                ResultKt.throwOnFailure(objA);
            }
            BaseResponse baseResponse = (BaseResponse) objA;
            if (!baseResponse.isSuccess()) {
                f2b.o("CycleNetRepository", "querySetting dataType:" + syncDataType + ", error:" + baseResponse.getErrorCode() + Consistents.SPLIT_DOS + baseResponse.getMessage());
                return null;
            }
            if (baseResponse.getBody() == null) {
                f2b.o("CycleNetRepository", "net has no this cyclesetting value");
                return null;
            }
            Object body = baseResponse.getBody();
            Intrinsics.checkNotNull(body, "null cannot be cast to non-null type com.heytap.health.menstrual_period.net.SwitchUserResult");
            SwitchUserResult switchUserResult = (SwitchUserResult) body;
            f2b.o("CycleNetRepository", "queryUserConfig switchResult:" + switchUserResult);
            String settingValue = switchUserResult.getSettingValue();
            if (settingValue == null) {
                return null;
            }
            f2b.o("CycleNetRepository", "queryUserConfig settingValue:" + settingValue);
            if (INSTANCE.a(settingValue)) {
                return null;
            }
            return settingValue;
        } catch (Exception e2) {
            f2b.g("CycleNetRepository", "querySetting syncDataType:" + syncDataType + " error:" + e2.getMessage());
            return null;
        }
    }

    public final void p(@NotNull CycleSetting cycleSetting) {
        Intrinsics.checkNotNullParameter(cycleSetting, "cycleSetting");
        f2b.o("CycleNetRepository", "syncCycleSetting:" + cycleSetting);
        fl4.Companion companion = fl4.INSTANCE;
        if (companion.a(cycleSetting.getModifiedTime())) {
            companion.E(cycleSetting);
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(fw8.a.e()), this.exceptionHandler, null, new CycleNetRepository$syncCycleSetting$1(this, null), 2, null);
            g().T();
            return;
        }
        f2b.o("CycleNetRepository", "syncCycleSetting skip, modifiedTime=" + cycleSetting.getModifiedTime() + " <= clearDataTimestamp=" + j().r());
    }

    @Nullable
    public final Object q(@NotNull MarkSymptoms markSymptoms, @NotNull Continuation<? super Unit> continuation) {
        f2b.o("CycleNetRepository", "syncMarkedSymptoms,caller:" + jln.a());
        SyncDataType syncDataType = SyncDataType.MARKED_SYMPTOMS;
        String json = new Gson().toJson(markSymptoms);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        Object objS = s(syncDataType, json, continuation);
        return objS == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objS : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object r(@NotNull String str, @NotNull Continuation<? super Unit> continuation) {
        CycleNetRepository$syncMenstrualCyclePredictiveData$1 cycleNetRepository$syncMenstrualCyclePredictiveData$1;
        if (continuation instanceof CycleNetRepository$syncMenstrualCyclePredictiveData$1) {
            cycleNetRepository$syncMenstrualCyclePredictiveData$1 = (CycleNetRepository$syncMenstrualCyclePredictiveData$1) continuation;
            int i = cycleNetRepository$syncMenstrualCyclePredictiveData$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                cycleNetRepository$syncMenstrualCyclePredictiveData$1.label = i - Integer.MIN_VALUE;
            } else {
                cycleNetRepository$syncMenstrualCyclePredictiveData$1 = new CycleNetRepository$syncMenstrualCyclePredictiveData$1(this, continuation);
            }
        }
        Object objB = cycleNetRepository$syncMenstrualCyclePredictiveData$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cycleNetRepository$syncMenstrualCyclePredictiveData$1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objB);
                f2b.o("CycleNetRepository", "syncMenstrualCyclePredictiveData");
                HashMap map = new HashMap();
                map.put("settingKey", MenstrualSpConfig.MENSTRUAL_CYCLE_PREDICTIVE_DATA_KEY);
                map.put("settingValue", str);
                vtb vtbVar = (vtb) k3h.b(vtb.class);
                cycleNetRepository$syncMenstrualCyclePredictiveData$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                cycleNetRepository$syncMenstrualCyclePredictiveData$1.L$1 = SpillingKt.nullOutSpilledVariable(map);
                cycleNetRepository$syncMenstrualCyclePredictiveData$1.label = 1;
                objB = vtbVar.b(map, cycleNetRepository$syncMenstrualCyclePredictiveData$1);
                if (objB == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objB);
            }
            BaseResponse baseResponse = (BaseResponse) objB;
            f2b.o("CycleNetRepository", "syncMenstrualCyclePredictiveData code:" + baseResponse.getErrorCode() + ", msg:" + baseResponse.getMessage());
        } catch (Exception e2) {
            f2b.o("CycleNetRepository", "syncMenstrualCyclePredictiveData error:" + e2.getMessage());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(SyncDataType syncDataType, String str, Continuation<? super Unit> continuation) {
        CycleNetRepository$syncSetting$1 cycleNetRepository$syncSetting$1;
        if (continuation instanceof CycleNetRepository$syncSetting$1) {
            cycleNetRepository$syncSetting$1 = (CycleNetRepository$syncSetting$1) continuation;
            int i = cycleNetRepository$syncSetting$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                cycleNetRepository$syncSetting$1.label = i - Integer.MIN_VALUE;
            } else {
                cycleNetRepository$syncSetting$1 = new CycleNetRepository$syncSetting$1(this, continuation);
            }
        }
        Object objB = cycleNetRepository$syncSetting$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cycleNetRepository$syncSetting$1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objB);
                f2b.o("CycleNetRepository", "syncDataType:" + syncDataType + ",syncUserSetting:" + str + ",curThread:" + Thread.currentThread());
                HashMap map = new HashMap();
                map.put("settingKey", syncDataType.getKey());
                map.put("settingValue", str);
                vtb vtbVar = (vtb) k3h.b(vtb.class);
                cycleNetRepository$syncSetting$1.L$0 = syncDataType;
                cycleNetRepository$syncSetting$1.L$1 = SpillingKt.nullOutSpilledVariable(str);
                cycleNetRepository$syncSetting$1.L$2 = SpillingKt.nullOutSpilledVariable(map);
                cycleNetRepository$syncSetting$1.label = 1;
                objB = vtbVar.b(map, cycleNetRepository$syncSetting$1);
                if (objB == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                syncDataType = (SyncDataType) cycleNetRepository$syncSetting$1.L$0;
                ResultKt.throwOnFailure(objB);
            }
            BaseResponse baseResponse = (BaseResponse) objB;
            f2b.o("CycleNetRepository", "syncUserSetting code:" + baseResponse.getErrorCode() + ", msg:" + baseResponse.getMessage());
        } catch (Exception e2) {
            f2b.o("CycleNetRepository", "syncUserSetting :" + syncDataType + ", error:" + e2.getMessage());
        }
        return Unit.INSTANCE;
    }
}
