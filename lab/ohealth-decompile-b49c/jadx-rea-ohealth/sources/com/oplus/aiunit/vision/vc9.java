package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.common.LogLevel;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalAchievement;
import com.heytap.health.dataShare.StravaActivity;
import com.heytap.httpdns.env.ApiEnv;
import com.heytap.httpdns.webkit.extension.util.DnsEnv;
import com.heytap.httpdns.webkit.extension.util.DnsLogLevel;
import com.oplus.aiunit.vision.n2b;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/fs9;", "httpHandler", "Lcom/oplus/aiunit/vision/rv9;", "f", "(Lcom/oplus/aiunit/vision/fs9;)Lcom/oplus/aiunit/vision/rv9;", "Lcom/heytap/httpdns/webkit/extension/util/DnsLogLevel;", DBPhysicalMentalAchievement.LEVEL, "Lcom/heytap/common/LogLevel;", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/httpdns/webkit/extension/util/DnsLogLevel;)Lcom/heytap/common/LogLevel;", "Lcom/heytap/httpdns/webkit/extension/util/DnsEnv;", "env", "Lcom/heytap/httpdns/env/ApiEnv;", "e", "(Lcom/heytap/httpdns/webkit/extension/util/DnsEnv;)Lcom/heytap/httpdns/env/ApiEnv;", "Lcom/oplus/aiunit/vision/or9;", "logHook", "Lcom/oplus/aiunit/vision/n2b$b;", "g", "(Lcom/oplus/aiunit/vision/or9;)Lcom/oplus/aiunit/vision/n2b$b;", "httpdns_release"}, k = 2, mv = {1, 4, 0})
/* loaded from: classes2.dex */
public final class vc9 {

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/oplus/aiunit/vision/vc9$a", "Lcom/oplus/aiunit/vision/rv9;", "Lcom/oplus/aiunit/vision/qv9;", "request", "Lcom/oplus/aiunit/vision/sv9;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/qv9;)Lcom/oplus/aiunit/vision/sv9;", "httpdns_release"}, k = 1, mv = {1, 4, 0})
    public static final class a implements rv9 {
        public final /* synthetic */ fs9 a;

        public a(fs9 fs9Var) {
            this.a = fs9Var;
        }

        @Override // com.oplus.aiunit.vision.rv9
        @NotNull
        public sv9 a(@NotNull qv9 request) throws IOException {
            Intrinsics.checkNotNullParameter(request, "request");
            return this.a.a(new hn9(request)).getResponse();
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J=\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\"\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ=\u0010\r\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\"\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fJ=\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\"\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\fJ=\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\"\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\fJ=\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\"\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\f¨\u0006\u0011"}, d2 = {"com/oplus/aiunit/vision/vc9$b", "Lcom/oplus/aiunit/vision/n2b$b;", "", "tag", "format", "", StravaActivity.ERROR, "", "", "obj", "", "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;[Ljava/lang/Object;)Z", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "e", "d", "httpdns_release"}, k = 1, mv = {1, 4, 0})
    public static final class b implements n2b.b {
        public final /* synthetic */ or9 a;

        public b(or9 or9Var) {
            this.a = or9Var;
        }

        @Override // com.oplus.aiunit.vision.n2b.b
        public boolean a(@NotNull String tag, @NotNull String format, @Nullable Throwable error, @NotNull Object... obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(format, "format");
            Intrinsics.checkNotNullParameter(obj, "obj");
            return this.a.i(tag, format, error);
        }

        @Override // com.oplus.aiunit.vision.n2b.b
        public boolean b(@NotNull String tag, @NotNull String format, @Nullable Throwable error, @NotNull Object... obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(format, "format");
            Intrinsics.checkNotNullParameter(obj, "obj");
            return this.a.e(tag, format, error);
        }

        @Override // com.oplus.aiunit.vision.n2b.b
        public boolean c(@NotNull String tag, @NotNull String format, @Nullable Throwable error, @NotNull Object... obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(format, "format");
            Intrinsics.checkNotNullParameter(obj, "obj");
            return this.a.d(tag, format, error);
        }

        @Override // com.oplus.aiunit.vision.n2b.b
        public boolean d(@NotNull String tag, @NotNull String format, @Nullable Throwable error, @NotNull Object... obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(format, "format");
            Intrinsics.checkNotNullParameter(obj, "obj");
            return this.a.w(tag, format, error);
        }

        @Override // com.oplus.aiunit.vision.n2b.b
        public boolean e(@NotNull String tag, @NotNull String format, @Nullable Throwable error, @NotNull Object... obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(format, "format");
            Intrinsics.checkNotNullParameter(obj, "obj");
            return this.a.v(tag, format, error);
        }
    }

    public static final ApiEnv e(DnsEnv dnsEnv) {
        int i = uc9.$EnumSwitchMapping$1[dnsEnv.ordinal()];
        if (i == 1) {
            return ApiEnv.RELEASE;
        }
        if (i == 2) {
            return ApiEnv.TEST;
        }
        if (i == 3) {
            return ApiEnv.DEV;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final rv9 f(fs9 fs9Var) {
        return new a(fs9Var);
    }

    public static final n2b.b g(or9 or9Var) {
        return new b(or9Var);
    }

    public static final LogLevel h(DnsLogLevel dnsLogLevel) {
        switch (uc9.$EnumSwitchMapping$0[dnsLogLevel.ordinal()]) {
            case 1:
                return LogLevel.LEVEL_VERBOSE;
            case 2:
                return LogLevel.LEVEL_DEBUG;
            case 3:
                return LogLevel.LEVEL_INFO;
            case 4:
                return LogLevel.LEVEL_WARNING;
            case 5:
                return LogLevel.LEVEL_ERROR;
            case 6:
                return LogLevel.LEVEL_NONE;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
