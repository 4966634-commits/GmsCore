package com.google.android.libraries.wear.companion.setup.steps.watchorientation;

import androidx.health.connect.client.records.BodyTemperatureMeasurementLocation;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.gms.internal.wear_companion.zzfgp;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.setup.SetupStep;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.FontOption;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b'\u0018\u00002\u00020\u0001:\u0003\u0013\u0014\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\nH&J\b\u0010\u000f\u001a\u00020\u0010H&J\b\u0010\u0011\u001a\u00020\rH&J\b\u0010\u0012\u001a\u00020\rH&R\u0018\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/watchorientation/WatchOrientationSetupStep;", "Lcom/google/android/libraries/wear/companion/setup/SetupStep;", "<init>", "()V", "status", "Lcom/google/android/libraries/wear/common/stream/ValueStream;", "Lcom/google/android/libraries/wear/companion/setup/steps/watchorientation/WatchOrientationSetupStep$Status;", "getStatus", "()Lcom/google/android/libraries/wear/common/stream/ValueStream;", "currentSetting", "Lcom/google/android/libraries/wear/companion/setup/steps/watchorientation/WatchOrientationSetupStep$OrientationSetting;", "getCurrentSetting", "setOrientation", "", "setting", "navigateBack", "", "finish", "skip", "Status", "OrientationSetting", "Side", "java.com.google.android.libraries.wear.companion.setup.steps.watchorientation_watchorientation"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class WatchOrientationSetupStep implements SetupStep {

    @PublicApi
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/watchorientation/WatchOrientationSetupStep$OrientationSetting;", "", BodyTemperatureMeasurementLocation.WRIST, "Lcom/google/android/libraries/wear/companion/setup/steps/watchorientation/WatchOrientationSetupStep$Side;", "crown", "<init>", "(Lcom/google/android/libraries/wear/companion/setup/steps/watchorientation/WatchOrientationSetupStep$Side;Lcom/google/android/libraries/wear/companion/setup/steps/watchorientation/WatchOrientationSetupStep$Side;)V", "getWrist", "()Lcom/google/android/libraries/wear/companion/setup/steps/watchorientation/WatchOrientationSetupStep$Side;", "getCrown", "component1", "component2", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup.steps.watchorientation_watchorientation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class OrientationSetting {

        /* renamed from: zza, reason: from toString */
        private final Side wrist;

        /* renamed from: zzb, reason: from toString */
        private final Side crown;

        public OrientationSetting(Side wrist, Side crown) {
            Intrinsics.checkNotNullParameter(wrist, "wrist");
            Intrinsics.checkNotNullParameter(crown, "crown");
            this.wrist = wrist;
            this.crown = crown;
        }

        public static /* synthetic */ OrientationSetting copy$default(OrientationSetting orientationSetting, Side side, Side side2, int i, Object obj) {
            if ((i & 1) != 0) {
                side = orientationSetting.wrist;
            }
            if ((i & 2) != 0) {
                side2 = orientationSetting.crown;
            }
            return orientationSetting.copy(side, side2);
        }

        /* renamed from: component1, reason: from getter */
        public final Side getWrist() {
            return this.wrist;
        }

        /* renamed from: component2, reason: from getter */
        public final Side getCrown() {
            return this.crown;
        }

        public final OrientationSetting copy(Side wrist, Side crown) {
            Intrinsics.checkNotNullParameter(wrist, "wrist");
            Intrinsics.checkNotNullParameter(crown, "crown");
            return new OrientationSetting(wrist, crown);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrientationSetting)) {
                return false;
            }
            OrientationSetting orientationSetting = (OrientationSetting) other;
            return this.wrist == orientationSetting.wrist && this.crown == orientationSetting.crown;
        }

        public final Side getCrown() {
            return this.crown;
        }

        public final Side getWrist() {
            return this.wrist;
        }

        public int hashCode() {
            return (this.wrist.hashCode() * 31) + this.crown.hashCode();
        }

        public String toString() {
            Side side = this.wrist;
            int length = String.valueOf(side).length();
            Side side2 = this.crown;
            StringBuilder sb = new StringBuilder(length + 33 + String.valueOf(side2).length() + 1);
            sb.append("OrientationSetting(wrist=");
            sb.append(side);
            sb.append(", crown=");
            sb.append(side2);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/watchorientation/WatchOrientationSetupStep$Side;", "", "<init>", "(Ljava/lang/String;I)V", FontOption.ALIGN_LEFT, FontOption.ALIGN_RIGHT, "java.com.google.android.libraries.wear.companion.setup.steps.watchorientation_watchorientation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static final class Side {
        public static final Side LEFT;
        public static final Side RIGHT;
        private static final /* synthetic */ Side[] zza;
        private static final /* synthetic */ EnumEntries zzb;

        static {
            Side side = new Side(FontOption.ALIGN_LEFT, 0);
            LEFT = side;
            Side side2 = new Side(FontOption.ALIGN_RIGHT, 1);
            RIGHT = side2;
            Side[] sideArr = {side, side2};
            zza = sideArr;
            zzb = EnumEntriesKt.enumEntries(sideArr);
        }

        private Side(String str, int i) {
        }

        public static EnumEntries<Side> getEntries() {
            return zzb;
        }

        public static Side valueOf(String str) {
            return (Side) Enum.valueOf(Side.class, str);
        }

        public static Side[] values() {
            return (Side[]) zza.clone();
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/watchorientation/WatchOrientationSetupStep$Status;", "", "<init>", "()V", "toString", "", "NotStarted", zzfgp.zzc, "Success", "Failed", "Lcom/google/android/libraries/wear/companion/setup/steps/watchorientation/WatchOrientationSetupStep$Status$Failed;", "Lcom/google/android/libraries/wear/companion/setup/steps/watchorientation/WatchOrientationSetupStep$Status$InProgress;", "Lcom/google/android/libraries/wear/companion/setup/steps/watchorientation/WatchOrientationSetupStep$Status$NotStarted;", "Lcom/google/android/libraries/wear/companion/setup/steps/watchorientation/WatchOrientationSetupStep$Status$Success;", "java.com.google.android.libraries.wear.companion.setup.steps.watchorientation_watchorientation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static abstract class Status {

        @PublicApi
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/watchorientation/WatchOrientationSetupStep$Status$Failed;", "Lcom/google/android/libraries/wear/companion/setup/steps/watchorientation/WatchOrientationSetupStep$Status;", "<init>", "()V", "java.com.google.android.libraries.wear.companion.setup.steps.watchorientation_watchorientation"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Failed extends Status {
            public static final Failed INSTANCE = new Failed();

            private Failed() {
                super(null);
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/watchorientation/WatchOrientationSetupStep$Status$InProgress;", "Lcom/google/android/libraries/wear/companion/setup/steps/watchorientation/WatchOrientationSetupStep$Status;", "<init>", "()V", "java.com.google.android.libraries.wear.companion.setup.steps.watchorientation_watchorientation"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class InProgress extends Status {
            public static final InProgress INSTANCE = new InProgress();

            private InProgress() {
                super(null);
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/watchorientation/WatchOrientationSetupStep$Status$NotStarted;", "Lcom/google/android/libraries/wear/companion/setup/steps/watchorientation/WatchOrientationSetupStep$Status;", "<init>", "()V", "java.com.google.android.libraries.wear.companion.setup.steps.watchorientation_watchorientation"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class NotStarted extends Status {
            public static final NotStarted INSTANCE = new NotStarted();

            private NotStarted() {
                super(null);
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/watchorientation/WatchOrientationSetupStep$Status$Success;", "Lcom/google/android/libraries/wear/companion/setup/steps/watchorientation/WatchOrientationSetupStep$Status;", "<init>", "()V", "java.com.google.android.libraries.wear.companion.setup.steps.watchorientation_watchorientation"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

    public abstract ValueStream<OrientationSetting> getCurrentSetting();

    public abstract ValueStream<Status> getStatus();

    public abstract boolean navigateBack();

    public abstract void setOrientation(OrientationSetting setting);

    public abstract void skip();
}
