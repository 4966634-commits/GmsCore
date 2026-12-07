package com.heytap.health.devicelog.feedback;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.dataShare.StravaActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/heytap/health/devicelog/feedback/a;", "", "<init>", "()V", "f", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "d", "e", "c", "Lcom/heytap/health/devicelog/feedback/a$a;", "Lcom/heytap/health/devicelog/feedback/a$b;", "Lcom/heytap/health/devicelog/feedback/a$c;", "Lcom/heytap/health/devicelog/feedback/a$d;", "Lcom/heytap/health/devicelog/feedback/a$e;", "Lcom/heytap/health/devicelog/feedback/a$f;", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public abstract class a {

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/health/devicelog/feedback/a$a;", "Lcom/heytap/health/devicelog/feedback/a;", "<init>", "()V", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.devicelog.feedback.a$a, reason: collision with other inner class name */
    public static final class C0344a extends a {

        @NotNull
        public static final C0344a a = new C0344a();

        public C0344a() {
            super(null);
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/health/devicelog/feedback/a$b;", "Lcom/heytap/health/devicelog/feedback/a;", "<init>", "()V", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends a {

        @NotNull
        public static final b a = new b();

        public b() {
            super(null);
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u0006\u001a\u00060\u0004j\u0002`\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/devicelog/feedback/a$c;", "Lcom/heytap/health/devicelog/feedback/a;", "Lcom/heytap/health/devicelog/feedback/FeedbackOption;", "fbOption", "Ljava/lang/Exception;", "Lkotlin/Exception;", StravaActivity.ERROR, "<init>", "(Lcom/heytap/health/devicelog/feedback/FeedbackOption;Ljava/lang/Exception;)V", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/devicelog/feedback/FeedbackOption;", "b", "()Lcom/heytap/health/devicelog/feedback/FeedbackOption;", "Ljava/lang/Exception;", "()Ljava/lang/Exception;", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.devicelog.feedback.a$c, reason: from toString */
    public static final /* data */ class Error extends a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @Nullable
        public final FeedbackOption fbOption;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Exception error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(@Nullable FeedbackOption feedbackOption, @NotNull Exception error) {
            super(null);
            Intrinsics.checkNotNullParameter(error, "error");
            this.fbOption = feedbackOption;
            this.error = error;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Exception getError() {
            return this.error;
        }

        @Nullable
        /* renamed from: b, reason: from getter */
        public final FeedbackOption getFbOption() {
            return this.fbOption;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && Intrinsics.areEqual(this.error.getMessage(), ((Error) other).error.getMessage());
        }

        public int hashCode() {
            String message = this.error.getMessage();
            if (message != null) {
                return message.hashCode();
            }
            return 0;
        }

        @NotNull
        public String toString() {
            return "Error(fbOption=" + this.fbOption + ", error=" + this.error + ")";
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/health/devicelog/feedback/a$d;", "Lcom/heytap/health/devicelog/feedback/a;", "<init>", "()V", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d extends a {

        @NotNull
        public static final d a = new d();

        public d() {
            super(null);
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0011¨\u0006\u0017"}, d2 = {"Lcom/heytap/health/devicelog/feedback/a$e;", "Lcom/heytap/health/devicelog/feedback/a;", "Lcom/heytap/health/devicelog/feedback/FeedbackOption;", "fbOption", "", "fid", "<init>", "(Lcom/heytap/health/devicelog/feedback/FeedbackOption;Ljava/lang/String;)V", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/devicelog/feedback/FeedbackOption;", "()Lcom/heytap/health/devicelog/feedback/FeedbackOption;", "b", "Ljava/lang/String;", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.devicelog.feedback.a$e, reason: from toString */
    public static final /* data */ class LogkitOk extends a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @Nullable
        public final FeedbackOption fbOption;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String fid;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LogkitOk(@Nullable FeedbackOption feedbackOption, @NotNull String fid) {
            super(null);
            Intrinsics.checkNotNullParameter(fid, "fid");
            this.fbOption = feedbackOption;
            this.fid = fid;
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final FeedbackOption getFbOption() {
            return this.fbOption;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getFid() {
            return this.fid;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LogkitOk) && Intrinsics.areEqual(this.fid, ((LogkitOk) other).fid);
        }

        public int hashCode() {
            return this.fid.hashCode();
        }

        @NotNull
        public String toString() {
            return "LogkitOk(fbOption=" + this.fbOption + ", fid=" + this.fid + ")";
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/health/devicelog/feedback/a$f;", "Lcom/heytap/health/devicelog/feedback/a;", "<init>", "()V", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class f extends a {

        @NotNull
        public static final f a = new f();

        public f() {
            super(null);
        }
    }

    public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public a() {
    }
}
