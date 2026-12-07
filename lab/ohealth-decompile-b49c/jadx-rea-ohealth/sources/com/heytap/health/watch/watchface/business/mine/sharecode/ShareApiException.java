package com.heytap.health.watch.watchface.business.mine.sharecode;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B%\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/heytap/health/watch/watchface/business/mine/sharecode/ShareApiException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "errorCode", "", "serverMessage", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getErrorCode", "()I", "getServerMessage", "()Ljava/lang/String;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class ShareApiException extends Exception {
    public static final int $stable = 8;
    private final int errorCode;

    @Nullable
    private final String serverMessage;

    public /* synthetic */ ShareApiException(String str, int i, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? null : str2);
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    @Nullable
    public final String getServerMessage() {
        return this.serverMessage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareApiException(@NotNull String message, int i, @Nullable String str) {
        super(message);
        Intrinsics.checkNotNullParameter(message, "message");
        this.errorCode = i;
        this.serverMessage = str;
    }
}
