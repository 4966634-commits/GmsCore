package com.heytap.health.watchface.business.creation.category.template.engine;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TemplateParseException;
import com.oplus.aiunit.vision.qnm;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/TemplateLoadResult;", "", "<init>", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "Failure", "Lcom/heytap/health/watchface/business/creation/category/template/engine/TemplateLoadResult$Failure;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/TemplateLoadResult$a;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/TemplateLoadResult$b;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public abstract class TemplateLoadResult {

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0019B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/TemplateLoadResult$Failure;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/TemplateLoadResult;", "", "cause", "Lcom/heytap/health/watchface/business/creation/category/template/engine/TemplateLoadResult$Failure$Phase;", TypedValues.CycleType.S_WAVE_PHASE, "<init>", "(Ljava/lang/Throwable;Lcom/heytap/health/watchface/business/creation/category/template/engine/TemplateLoadResult$Failure$Phase;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/Throwable;", "()Ljava/lang/Throwable;", "b", "Lcom/heytap/health/watchface/business/creation/category/template/engine/TemplateLoadResult$Failure$Phase;", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/TemplateLoadResult$Failure$Phase;", "Phase", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Failure extends TemplateLoadResult {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Throwable cause;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Phase phase;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/TemplateLoadResult$Failure$Phase;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "FETCH", "PARSE", "UNKNOWN", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Phase {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Phase[] $VALUES;

            /* renamed from: Companion, reason: from kotlin metadata */
            @NotNull
            public static final Companion INSTANCE;
            public static final Phase FETCH = new Phase("FETCH", 0);
            public static final Phase PARSE = new Phase("PARSE", 1);
            public static final Phase UNKNOWN = new Phase("UNKNOWN", 2);

            @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/TemplateLoadResult$Failure$Phase$a;", "", "<init>", "()V", "", "throwable", "Lcom/heytap/health/watchface/business/creation/category/template/engine/TemplateLoadResult$Failure$Phase;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/Throwable;)Lcom/heytap/health/watchface/business/creation/category/template/engine/TemplateLoadResult$Failure$Phase;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.heytap.health.watchface.business.creation.category.template.engine.TemplateLoadResult$Failure$Phase$a, reason: from kotlin metadata */
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @JvmStatic
                @NotNull
                public final Phase a(@NotNull Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    if (throwable instanceof TemplateParseException) {
                        return Phase.PARSE;
                    }
                    if (!(throwable instanceof IOException) && !(throwable instanceof IllegalStateException)) {
                        return Phase.UNKNOWN;
                    }
                    return Phase.FETCH;
                }

                public Companion() {
                }
            }

            private static final /* synthetic */ Phase[] $values() {
                return new Phase[]{FETCH, PARSE, UNKNOWN};
            }

            static {
                Phase[] phaseArr$values = $values();
                $VALUES = phaseArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(phaseArr$values);
                INSTANCE = new Companion(null);
            }

            private Phase(String str, int i) {
            }

            @JvmStatic
            @NotNull
            public static final Phase classify(@NotNull Throwable th) {
                return INSTANCE.a(th);
            }

            @NotNull
            public static EnumEntries<Phase> getEntries() {
                return $ENTRIES;
            }

            public static Phase valueOf(String str) {
                return (Phase) Enum.valueOf(Phase.class, str);
            }

            public static Phase[] values() {
                return (Phase[]) $VALUES.clone();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failure(@NotNull Throwable cause, @NotNull Phase phase) {
            super(null);
            Intrinsics.checkNotNullParameter(cause, "cause");
            Intrinsics.checkNotNullParameter(phase, "phase");
            this.cause = cause;
            this.phase = phase;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Throwable getCause() {
            return this.cause;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Phase getPhase() {
            return this.phase;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Failure)) {
                return false;
            }
            Failure failure = (Failure) other;
            return Intrinsics.areEqual(this.cause, failure.cause) && this.phase == failure.phase;
        }

        public int hashCode() {
            return (this.cause.hashCode() * 31) + this.phase.hashCode();
        }

        @NotNull
        public String toString() {
            return "Failure(cause=" + this.cause + ", phase=" + this.phase + ")";
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/TemplateLoadResult$a;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/TemplateLoadResult;", "<init>", "()V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends TemplateLoadResult {

        @NotNull
        public static final a a = new a();

        public a() {
            super(null);
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/TemplateLoadResult$b;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/TemplateLoadResult;", "Lcom/oplus/aiunit/vision/qnm;", "template", "<init>", "(Lcom/oplus/aiunit/vision/qnm;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/qnm;", "()Lcom/oplus/aiunit/vision/qnm;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.engine.TemplateLoadResult$b, reason: from toString */
    public static final /* data */ class Success extends TemplateLoadResult {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final qnm template;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(@NotNull qnm template) {
            super(null);
            Intrinsics.checkNotNullParameter(template, "template");
            this.template = template;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final qnm getTemplate() {
            return this.template;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Success) && Intrinsics.areEqual(this.template, ((Success) other).template);
        }

        public int hashCode() {
            return this.template.hashCode();
        }

        @NotNull
        public String toString() {
            return "Success(template=" + this.template + ")";
        }
    }

    public /* synthetic */ TemplateLoadResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public TemplateLoadResult() {
    }
}
