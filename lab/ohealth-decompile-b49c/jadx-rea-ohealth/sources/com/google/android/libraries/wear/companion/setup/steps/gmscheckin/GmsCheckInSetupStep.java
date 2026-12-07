package com.google.android.libraries.wear.companion.setup.steps.gmscheckin;

import com.google.android.gms.internal.wear_companion.zzfgp;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.setup.SetupStep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\nH&R\u0018\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/gmscheckin/GmsCheckInSetupStep;", "Lcom/google/android/libraries/wear/companion/setup/SetupStep;", "<init>", "()V", "status", "Lcom/google/android/libraries/wear/common/stream/ValueStream;", "Lcom/google/android/libraries/wear/companion/setup/steps/gmscheckin/GmsCheckInSetupStep$Status;", "getStatus", "()Lcom/google/android/libraries/wear/common/stream/ValueStream;", "startGmsCheckIn", "", "finish", "Status", "java.com.google.android.libraries.wear.companion.setup.steps.gmscheckin_gmscheckin"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class GmsCheckInSetupStep implements SetupStep {

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/gmscheckin/GmsCheckInSetupStep$Status;", "", "<init>", "()V", "toString", "", "NotStarted", zzfgp.zzc, "Success", "Failed", "Lcom/google/android/libraries/wear/companion/setup/steps/gmscheckin/GmsCheckInSetupStep$Status$Failed;", "Lcom/google/android/libraries/wear/companion/setup/steps/gmscheckin/GmsCheckInSetupStep$Status$InProgress;", "Lcom/google/android/libraries/wear/companion/setup/steps/gmscheckin/GmsCheckInSetupStep$Status$NotStarted;", "Lcom/google/android/libraries/wear/companion/setup/steps/gmscheckin/GmsCheckInSetupStep$Status$Success;", "java.com.google.android.libraries.wear.companion.setup.steps.gmscheckin_gmscheckin"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static abstract class Status {

        @PublicApi
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/gmscheckin/GmsCheckInSetupStep$Status$Failed;", "Lcom/google/android/libraries/wear/companion/setup/steps/gmscheckin/GmsCheckInSetupStep$Status;", "<init>", "()V", "java.com.google.android.libraries.wear.companion.setup.steps.gmscheckin_gmscheckin"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Failed extends Status {
            public static final Failed INSTANCE = new Failed();

            private Failed() {
                super(null);
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/gmscheckin/GmsCheckInSetupStep$Status$InProgress;", "Lcom/google/android/libraries/wear/companion/setup/steps/gmscheckin/GmsCheckInSetupStep$Status;", "<init>", "()V", "java.com.google.android.libraries.wear.companion.setup.steps.gmscheckin_gmscheckin"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class InProgress extends Status {
            public static final InProgress INSTANCE = new InProgress();

            private InProgress() {
                super(null);
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/gmscheckin/GmsCheckInSetupStep$Status$NotStarted;", "Lcom/google/android/libraries/wear/companion/setup/steps/gmscheckin/GmsCheckInSetupStep$Status;", "<init>", "()V", "java.com.google.android.libraries.wear.companion.setup.steps.gmscheckin_gmscheckin"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class NotStarted extends Status {
            public static final NotStarted INSTANCE = new NotStarted();

            private NotStarted() {
                super(null);
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/gmscheckin/GmsCheckInSetupStep$Status$Success;", "Lcom/google/android/libraries/wear/companion/setup/steps/gmscheckin/GmsCheckInSetupStep$Status;", "<init>", "()V", "java.com.google.android.libraries.wear.companion.setup.steps.gmscheckin_gmscheckin"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Success extends Status {
            public static final Success INSTANCE = new Success();

            private Success() {
                super(null);
            }
        }

        private Status() {
            throw null;
        }

        public String toString() {
            String simpleName = getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            return simpleName;
        }

        public /* synthetic */ Status(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public abstract void finish();

    public abstract ValueStream<Status> getStatus();

    public abstract void startGmsCheckIn();
}
