package com.google.android.libraries.wear.companion.setup;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.setup.datasync.DataSyncManager;
import com.google.android.libraries.wear.companion.setup.steps.factory.SetupState;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\bg\u0018\u0000 \u001c2\u00020\u0001:\u0005\u0018\u0019\u001a\u001b\u001cJ\b\u0010\u000b\u001a\u00020\fH&J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007H&J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0010H&J\n\u0010\u0011\u001a\u0004\u0018\u00010\u0012H&J\b\u0010\u0013\u001a\u00020\fH\u0017J\u0010\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0017J\u0018\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001dÀ\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/SetupEngine;", "", "dataSyncManager", "Lcom/google/android/libraries/wear/companion/setup/datasync/DataSyncManager;", "getDataSyncManager", "()Lcom/google/android/libraries/wear/companion/setup/datasync/DataSyncManager;", "engineLifecycleEvents", "Lcom/google/android/libraries/wear/common/stream/ValueStream;", "Lcom/google/android/libraries/wear/companion/setup/SetupEngine$LifecycleEvent;", "getEngineLifecycleEvents", "()Lcom/google/android/libraries/wear/common/stream/ValueStream;", TtmlNode.START, "", "getCurrentStep", "Lcom/google/android/libraries/wear/companion/setup/SetupEngine$SetupStepChange;", "getSetupState", "Lcom/google/android/libraries/wear/companion/setup/steps/factory/SetupState;", "getLastCriticalPhaseStep", "Lcom/google/android/libraries/wear/companion/setup/SetupStep;", "abort", "reason", "", "resetWatch", "", "TransitionHint", "Status", "SetupStepChange", "LifecycleEvent", "Companion", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface SetupEngine {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.zza;

    @PublicApi
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0007\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u00020\n8\u0006X\u0087D¢\u0006\u000e\n\u0000\u0012\u0004\b\u000b\u0010\u0003\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u00020\n8\u0006X\u0087D¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0003\u001a\u0004\b\u0010\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/SetupEngine$Companion;", "", "<init>", "()V", "LAST_CRITICAL_PHASE_STEP", "Lcom/google/android/libraries/wear/companion/setup/StepType;", "getLAST_CRITICAL_PHASE_STEP$annotations", "getLAST_CRITICAL_PHASE_STEP", "()Lcom/google/android/libraries/wear/companion/setup/StepType;", "DEFAULT_HEARTBEAT_TIMEOUT_MILLIS", "", "getDEFAULT_HEARTBEAT_TIMEOUT_MILLIS$annotations", "getDEFAULT_HEARTBEAT_TIMEOUT_MILLIS", "()J", "DEFAULT_HEARTBEAT_INTERVAL_MILLIS", "getDEFAULT_HEARTBEAT_INTERVAL_MILLIS$annotations", "getDEFAULT_HEARTBEAT_INTERVAL_MILLIS", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion zza = new Companion();
        private static final StepType zzb = StepType.RESTORE;
        private static final long zzc = 30000;
        private static final long zzd = 10000;

        private Companion() {
        }

        @JvmStatic
        public static /* synthetic */ void getDEFAULT_HEARTBEAT_INTERVAL_MILLIS$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getDEFAULT_HEARTBEAT_TIMEOUT_MILLIS$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getLAST_CRITICAL_PHASE_STEP$annotations() {
        }

        public final long getDEFAULT_HEARTBEAT_INTERVAL_MILLIS() {
            return zzd;
        }

        public final long getDEFAULT_HEARTBEAT_TIMEOUT_MILLIS() {
            return zzc;
        }

        public final StepType getLAST_CRITICAL_PHASE_STEP() {
            return zzb;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/SetupEngine$LifecycleEvent;", "", "timestamp", "", "getTimestamp", "()J", "Started", "Interrupted", "Aborted", "Finished", "Lcom/google/android/libraries/wear/companion/setup/SetupEngine$LifecycleEvent$Aborted;", "Lcom/google/android/libraries/wear/companion/setup/SetupEngine$LifecycleEvent$Finished;", "Lcom/google/android/libraries/wear/companion/setup/SetupEngine$LifecycleEvent$Interrupted;", "Lcom/google/android/libraries/wear/companion/setup/SetupEngine$LifecycleEvent$Started;", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public interface LifecycleEvent {

        @PublicApi
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/SetupEngine$LifecycleEvent$Aborted;", "Lcom/google/android/libraries/wear/companion/setup/SetupEngine$LifecycleEvent;", "timestamp", "", "<init>", "(J)V", "getTimestamp", "()J", "component1", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Aborted implements LifecycleEvent {

            /* renamed from: zza, reason: from toString */
            private final long timestamp;

            public Aborted(long j) {
                this.timestamp = j;
            }

            public static /* synthetic */ Aborted copy$default(Aborted aborted, long j, int i, Object obj) {
                if ((i & 1) != 0) {
                    j = aborted.timestamp;
                }
                return aborted.copy(j);
            }

            /* renamed from: component1, reason: from getter */
            public final long getTimestamp() {
                return this.timestamp;
            }

            public final Aborted copy(long timestamp) {
                return new Aborted(timestamp);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Aborted) && this.timestamp == ((Aborted) other).timestamp;
            }

            @Override // com.google.android.libraries.wear.companion.setup.SetupEngine.LifecycleEvent
            public long getTimestamp() {
                return this.timestamp;
            }

            public int hashCode() {
                return Long.hashCode(this.timestamp);
            }

            public String toString() {
                long j = this.timestamp;
                StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 19);
                sb.append("Aborted(timestamp=");
                sb.append(j);
                sb.append(")");
                return sb.toString();
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/SetupEngine$LifecycleEvent$Finished;", "Lcom/google/android/libraries/wear/companion/setup/SetupEngine$LifecycleEvent;", "timestamp", "", "<init>", "(J)V", "getTimestamp", "()J", "component1", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Finished implements LifecycleEvent {

            /* renamed from: zza, reason: from toString */
            private final long timestamp;

            public Finished(long j) {
                this.timestamp = j;
            }

            public static /* synthetic */ Finished copy$default(Finished finished, long j, int i, Object obj) {
                if ((i & 1) != 0) {
                    j = finished.timestamp;
                }
                return finished.copy(j);
            }

            /* renamed from: component1, reason: from getter */
            public final long getTimestamp() {
                return this.timestamp;
            }

            public final Finished copy(long timestamp) {
                return new Finished(timestamp);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Finished) && this.timestamp == ((Finished) other).timestamp;
            }

            @Override // com.google.android.libraries.wear.companion.setup.SetupEngine.LifecycleEvent
            public long getTimestamp() {
                return this.timestamp;
            }

            public int hashCode() {
                return Long.hashCode(this.timestamp);
            }

            public String toString() {
                long j = this.timestamp;
                StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 20);
                sb.append("Finished(timestamp=");
                sb.append(j);
                sb.append(")");
                return sb.toString();
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/SetupEngine$LifecycleEvent$Interrupted;", "Lcom/google/android/libraries/wear/companion/setup/SetupEngine$LifecycleEvent;", "timestamp", "", "requiresFactoryReset", "", "<init>", "(JZ)V", "getTimestamp", "()J", "getRequiresFactoryReset", "()Z", "component1", "component2", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Interrupted implements LifecycleEvent {

            /* renamed from: zza, reason: from toString */
            private final long timestamp;

            /* renamed from: zzb, reason: from toString */
            private final boolean requiresFactoryReset;

            public Interrupted(long j, boolean z) {
                this.timestamp = j;
                this.requiresFactoryReset = z;
            }

            public static /* synthetic */ Interrupted copy$default(Interrupted interrupted, long j, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    j = interrupted.timestamp;
                }
                if ((i & 2) != 0) {
                    z = interrupted.requiresFactoryReset;
                }
                return interrupted.copy(j, z);
            }

            /* renamed from: component1, reason: from getter */
            public final long getTimestamp() {
                return this.timestamp;
            }

            /* renamed from: component2, reason: from getter */
            public final boolean getRequiresFactoryReset() {
                return this.requiresFactoryReset;
            }

            public final Interrupted copy(long timestamp, boolean requiresFactoryReset) {
                return new Interrupted(timestamp, requiresFactoryReset);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Interrupted)) {
                    return false;
                }
                Interrupted interrupted = (Interrupted) other;
                return this.timestamp == interrupted.timestamp && this.requiresFactoryReset == interrupted.requiresFactoryReset;
            }

            public final boolean getRequiresFactoryReset() {
                return this.requiresFactoryReset;
            }

            @Override // com.google.android.libraries.wear.companion.setup.SetupEngine.LifecycleEvent
            public long getTimestamp() {
                return this.timestamp;
            }

            public int hashCode() {
                return (Long.hashCode(this.timestamp) * 31) + Boolean.hashCode(this.requiresFactoryReset);
            }

            public String toString() {
                long j = this.timestamp;
                int length = String.valueOf(j).length();
                boolean z = this.requiresFactoryReset;
                StringBuilder sb = new StringBuilder(length + 45 + String.valueOf(z).length() + 1);
                sb.append("Interrupted(timestamp=");
                sb.append(j);
                sb.append(", requiresFactoryReset=");
                sb.append(z);
                sb.append(")");
                return sb.toString();
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/SetupEngine$LifecycleEvent$Started;", "Lcom/google/android/libraries/wear/companion/setup/SetupEngine$LifecycleEvent;", "timestamp", "", "<init>", "(J)V", "getTimestamp", "()J", "component1", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Started implements LifecycleEvent {

            /* renamed from: zza, reason: from toString */
            private final long timestamp;

            public Started(long j) {
                this.timestamp = j;
            }

            public static /* synthetic */ Started copy$default(Started started, long j, int i, Object obj) {
                if ((i & 1) != 0) {
                    j = started.timestamp;
                }
                return started.copy(j);
            }

            /* renamed from: component1, reason: from getter */
            public final long getTimestamp() {
                return this.timestamp;
            }

            public final Started copy(long timestamp) {
                return new Started(timestamp);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Started) && this.timestamp == ((Started) other).timestamp;
            }

            @Override // com.google.android.libraries.wear.companion.setup.SetupEngine.LifecycleEvent
            public long getTimestamp() {
                return this.timestamp;
            }

            public int hashCode() {
                return Long.hashCode(this.timestamp);
            }

            public String toString() {
                long j = this.timestamp;
                StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 19);
                sb.append("Started(timestamp=");
                sb.append(j);
                sb.append(")");
                return sb.toString();
            }
        }

        long getTimestamp();
    }

    @PublicApi
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/SetupEngine$SetupStepChange;", "", "currentStep", "Lcom/google/android/libraries/wear/companion/setup/SetupStep;", "transitionHint", "Lcom/google/android/libraries/wear/companion/setup/SetupEngine$TransitionHint;", "status", "Lcom/google/android/libraries/wear/companion/setup/SetupEngine$Status;", "<init>", "(Lcom/google/android/libraries/wear/companion/setup/SetupStep;Lcom/google/android/libraries/wear/companion/setup/SetupEngine$TransitionHint;Lcom/google/android/libraries/wear/companion/setup/SetupEngine$Status;)V", "getCurrentStep", "()Lcom/google/android/libraries/wear/companion/setup/SetupStep;", "getTransitionHint", "()Lcom/google/android/libraries/wear/companion/setup/SetupEngine$TransitionHint;", "getStatus", "()Lcom/google/android/libraries/wear/companion/setup/SetupEngine$Status;", "component1", "component2", "component3", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SetupStepChange {

        /* renamed from: zza, reason: from toString */
        private final SetupStep currentStep;

        /* renamed from: zzb, reason: from toString */
        private final TransitionHint transitionHint;

        /* renamed from: zzc, reason: from toString */
        private final Status status;

        public SetupStepChange(SetupStep setupStep, TransitionHint transitionHint, Status status) {
            Intrinsics.checkNotNullParameter(transitionHint, "transitionHint");
            Intrinsics.checkNotNullParameter(status, "status");
            this.currentStep = setupStep;
            this.transitionHint = transitionHint;
            this.status = status;
        }

        public static /* synthetic */ SetupStepChange copy$default(SetupStepChange setupStepChange, SetupStep setupStep, TransitionHint transitionHint, Status status, int i, Object obj) {
            if ((i & 1) != 0) {
                setupStep = setupStepChange.currentStep;
            }
            if ((i & 2) != 0) {
                transitionHint = setupStepChange.transitionHint;
            }
            if ((i & 4) != 0) {
                status = setupStepChange.status;
            }
            return setupStepChange.copy(setupStep, transitionHint, status);
        }

        /* renamed from: component1, reason: from getter */
        public final SetupStep getCurrentStep() {
            return this.currentStep;
        }

        /* renamed from: component2, reason: from getter */
        public final TransitionHint getTransitionHint() {
            return this.transitionHint;
        }

        /* renamed from: component3, reason: from getter */
        public final Status getStatus() {
            return this.status;
        }

        public final SetupStepChange copy(SetupStep currentStep, TransitionHint transitionHint, Status status) {
            Intrinsics.checkNotNullParameter(transitionHint, "transitionHint");
            Intrinsics.checkNotNullParameter(status, "status");
            return new SetupStepChange(currentStep, transitionHint, status);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SetupStepChange)) {
                return false;
            }
            SetupStepChange setupStepChange = (SetupStepChange) other;
            return Intrinsics.areEqual(this.currentStep, setupStepChange.currentStep) && this.transitionHint == setupStepChange.transitionHint && this.status == setupStepChange.status;
        }

        public final SetupStep getCurrentStep() {
            return this.currentStep;
        }

        public final Status getStatus() {
            return this.status;
        }

        public final TransitionHint getTransitionHint() {
            return this.transitionHint;
        }

        public int hashCode() {
            SetupStep setupStep = this.currentStep;
            return ((((setupStep == null ? 0 : setupStep.hashCode()) * 31) + this.transitionHint.hashCode()) * 31) + this.status.hashCode();
        }

        public String toString() {
            SetupStep setupStep = this.currentStep;
            int length = String.valueOf(setupStep).length();
            TransitionHint transitionHint = this.transitionHint;
            int length2 = String.valueOf(transitionHint).length();
            Status status = this.status;
            StringBuilder sb = new StringBuilder(length + 45 + length2 + 9 + String.valueOf(status).length() + 1);
            sb.append("SetupStepChange(currentStep=");
            sb.append(setupStep);
            sb.append(", transitionHint=");
            sb.append(transitionHint);
            sb.append(", status=");
            sb.append(status);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/SetupEngine$Status;", "", "<init>", "(Ljava/lang/String;I)V", "NOT_STARTED", "IN_PROGRESS", "FINISHED", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static final class Status {
        public static final Status FINISHED;
        public static final Status IN_PROGRESS;
        public static final Status NOT_STARTED;
        private static final /* synthetic */ Status[] zza;
        private static final /* synthetic */ EnumEntries zzb;

        static {
            Status status = new Status("NOT_STARTED", 0);
            NOT_STARTED = status;
            Status status2 = new Status("IN_PROGRESS", 1);
            IN_PROGRESS = status2;
            Status status3 = new Status("FINISHED", 2);
            FINISHED = status3;
            Status[] statusArr = {status, status2, status3};
            zza = statusArr;
            zzb = EnumEntriesKt.enumEntries(statusArr);
        }

        private Status(String str, int i) {
        }

        public static EnumEntries<Status> getEntries() {
            return zzb;
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public static Status[] values() {
            return (Status[]) zza.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/SetupEngine$TransitionHint;", "", "<init>", "(Ljava/lang/String;I)V", "FORWARD", "BACKWARD", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static final class TransitionHint {
        public static final TransitionHint BACKWARD;
        public static final TransitionHint FORWARD;
        private static final /* synthetic */ TransitionHint[] zza;
        private static final /* synthetic */ EnumEntries zzb;

        static {
            TransitionHint transitionHint = new TransitionHint("FORWARD", 0);
            FORWARD = transitionHint;
            TransitionHint transitionHint2 = new TransitionHint("BACKWARD", 1);
            BACKWARD = transitionHint2;
            TransitionHint[] transitionHintArr = {transitionHint, transitionHint2};
            zza = transitionHintArr;
            zzb = EnumEntriesKt.enumEntries(transitionHintArr);
        }

        private TransitionHint(String str, int i) {
        }

        public static EnumEntries<TransitionHint> getEntries() {
            return zzb;
        }

        public static TransitionHint valueOf(String str) {
            return (TransitionHint) Enum.valueOf(TransitionHint.class, str);
        }

        public static TransitionHint[] values() {
            return (TransitionHint[]) zza.clone();
        }
    }

    static long getDEFAULT_HEARTBEAT_INTERVAL_MILLIS() {
        return INSTANCE.getDEFAULT_HEARTBEAT_INTERVAL_MILLIS();
    }

    static long getDEFAULT_HEARTBEAT_TIMEOUT_MILLIS() {
        return INSTANCE.getDEFAULT_HEARTBEAT_TIMEOUT_MILLIS();
    }

    static StepType getLAST_CRITICAL_PHASE_STEP() {
        return INSTANCE.getLAST_CRITICAL_PHASE_STEP();
    }

    @Deprecated(message = "Use the abort that takes a reason. Will be removed June 2025.", replaceWith = @ReplaceWith(expression = "abort(\"REASON\")", imports = {}))
    default void abort() {
        abort("", true);
    }

    void abort(String reason, boolean resetWatch);

    ValueStream<SetupStepChange> getCurrentStep();

    DataSyncManager getDataSyncManager();

    ValueStream<LifecycleEvent> getEngineLifecycleEvents();

    SetupStep getLastCriticalPhaseStep();

    SetupState getSetupState();

    void start();

    default void abort(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        abort(reason, true);
    }

    @Deprecated(message = "Use the abort that takes a reason. Will be removed June 2025.", replaceWith = @ReplaceWith(expression = "abort(\"REASON\", resetWatch)", imports = {}))
    default void abort(boolean resetWatch) {
        abort("", resetWatch);
    }
}
