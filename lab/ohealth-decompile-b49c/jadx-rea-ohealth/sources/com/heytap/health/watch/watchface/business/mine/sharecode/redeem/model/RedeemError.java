package com.heytap.health.watch.watchface.business.mine.sharecode.redeem.model;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0007\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0007\f\r\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "NotFound", "Expired", "Paused", "Offline", "Unavailable", "Incompatible", "Remote", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemError$Expired;", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemError$Incompatible;", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemError$NotFound;", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemError$Offline;", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemError$Paused;", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemError$Remote;", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemError$Unavailable;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public abstract class RedeemError extends Exception {
    public static final int $stable = 8;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemError$Expired;", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemError;", "<init>", "()V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Expired extends RedeemError {

        @NotNull
        public static final Expired INSTANCE = new Expired();
        public static final int $stable = 8;

        private Expired() {
            super(null);
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemError$Incompatible;", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemError;", "reason", "", "<init>", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "component1", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Incompatible extends RedeemError {
        public static final int $stable = 8;

        @NotNull
        private final String reason;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Incompatible(@NotNull String reason) {
            super(null);
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.reason = reason;
        }

        public static /* synthetic */ Incompatible copy$default(Incompatible incompatible, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = incompatible.reason;
            }
            return incompatible.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        @NotNull
        public final Incompatible copy(@NotNull String reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new Incompatible(reason);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Incompatible) && Intrinsics.areEqual(this.reason, ((Incompatible) other).reason);
        }

        @NotNull
        public final String getReason() {
            return this.reason;
        }

        public int hashCode() {
            return this.reason.hashCode();
        }

        @Override // java.lang.Throwable
        @NotNull
        public String toString() {
            return "Incompatible(reason=" + this.reason + ")";
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemError$NotFound;", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemError;", "<init>", "()V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NotFound extends RedeemError {

        @NotNull
        public static final NotFound INSTANCE = new NotFound();
        public static final int $stable = 8;

        private NotFound() {
            super(null);
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemError$Offline;", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemError;", "reason", "", "<init>", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "component1", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Offline extends RedeemError {
        public static final int $stable = 8;

        @Nullable
        private final String reason;

        public Offline(@Nullable String str) {
            super(null);
            this.reason = str;
        }

        public static /* synthetic */ Offline copy$default(Offline offline, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = offline.reason;
            }
            return offline.copy(str);
        }

        @Nullable
        /* renamed from: component1, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        @NotNull
        public final Offline copy(@Nullable String reason) {
            return new Offline(reason);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Offline) && Intrinsics.areEqual(this.reason, ((Offline) other).reason);
        }

        @Nullable
        public final String getReason() {
            return this.reason;
        }

        public int hashCode() {
            String str = this.reason;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @Override // java.lang.Throwable
        @NotNull
        public String toString() {
            return "Offline(reason=" + this.reason + ")";
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemError$Paused;", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemError;", "<init>", "()V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Paused extends RedeemError {

        @NotNull
        public static final Paused INSTANCE = new Paused();
        public static final int $stable = 8;

        private Paused() {
            super(null);
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemError$Remote;", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemError;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Remote extends RedeemError {
        public static final int $stable = 8;

        @Nullable
        private final String message;

        public Remote(@Nullable String str) {
            super(null);
            this.message = str;
        }

        public static /* synthetic */ Remote copy$default(Remote remote, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = remote.message;
            }
            return remote.copy(str);
        }

        @Nullable
        /* renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        public final Remote copy(@Nullable String message) {
            return new Remote(message);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Remote) && Intrinsics.areEqual(this.message, ((Remote) other).message);
        }

        @Override // java.lang.Throwable
        @Nullable
        public String getMessage() {
            return this.message;
        }

        public int hashCode() {
            String str = this.message;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @Override // java.lang.Throwable
        @NotNull
        public String toString() {
            return "Remote(message=" + this.message + ")";
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemError$Unavailable;", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemError;", "<init>", "()V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Unavailable extends RedeemError {

        @NotNull
        public static final Unavailable INSTANCE = new Unavailable();
        public static final int $stable = 8;

        private Unavailable() {
            super(null);
        }
    }

    public /* synthetic */ RedeemError(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private RedeemError() {
    }
}
