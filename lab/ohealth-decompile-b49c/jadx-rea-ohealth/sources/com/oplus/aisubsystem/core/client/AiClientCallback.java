package com.oplus.aisubsystem.core.client;

import androidx.core.app.NotificationCompat;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthIndicatorDetail;
import com.oplus.aisubsystem.sdk.common.utils.SDKLog;
import com.oplus.aiunit.core.IUnit;
import com.oplus.aiunit.core.callback.IUnitStatusListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H&J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003J\u0016\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bJ(\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0003J\u001a\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0003H&J\b\u0010\u0010\u001a\u00020\u0006H&J\u0016\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u0003J\b\u0010\u0013\u001a\u00020\u0006H&J\u000e\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/oplus/aisubsystem/core/client/AiClientCallback;", "Lcom/oplus/aiunit/core/callback/IUnitStatusListener$Stub;", "tag", "", "(Ljava/lang/String;)V", "onDestroy", "", "detectName", "unitName", "onFail", "errCode", "", "onFailSpec", NotificationCompat.CATEGORY_MESSAGE, "onFailure", NotificationCompat.CATEGORY_ERROR, "onStart", DBHealthIndicatorDetail.UNIT, "Lcom/oplus/aiunit/core/IUnit;", "onStop", "aiunit.sdk.aisubsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public abstract class AiClientCallback extends IUnitStatusListener.Stub {

    @NotNull
    private final String tag;

    public AiClientCallback(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.tag = tag;
    }

    public abstract void onDestroy();

    @Override // com.oplus.aiunit.core.callback.IUnitStatusListener
    public final void onDestroy(@NotNull String detectName, @NotNull String unitName) {
        Intrinsics.checkNotNullParameter(detectName, "detectName");
        Intrinsics.checkNotNullParameter(unitName, "unitName");
        SDKLog.b(this.tag, "onDestroy: detectName = " + detectName + ", unitName = " + unitName);
        onDestroy();
    }

    @Override // com.oplus.aiunit.core.callback.IUnitStatusListener
    public final void onFail(@NotNull String detectName, int errCode) {
        Intrinsics.checkNotNullParameter(detectName, "detectName");
        SDKLog.a(this.tag, "onFail: detectName = " + detectName + ", errCode = " + errCode);
        onFailure(errCode, detectName);
    }

    @Override // com.oplus.aiunit.core.callback.IUnitStatusListener
    public final void onFailSpec(@NotNull String detectName, @NotNull String unitName, int errCode, @Nullable String msg) {
        Intrinsics.checkNotNullParameter(detectName, "detectName");
        Intrinsics.checkNotNullParameter(unitName, "unitName");
        SDKLog.a(this.tag, "onFailSpec: detectName = " + detectName + ", unitName = " + unitName + ", errCode = " + errCode + ", msg = " + msg);
        onFailure(errCode, msg);
    }

    public abstract void onFailure(int err, @Nullable String msg);

    public abstract void onStart();

    @Override // com.oplus.aiunit.core.callback.IUnitStatusListener
    public final void onStart(@NotNull IUnit unit, @NotNull String detectName) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        Intrinsics.checkNotNullParameter(detectName, "detectName");
        SDKLog.b(this.tag, "onStart: detectName = " + detectName);
        onStart();
    }

    public abstract void onStop();

    @Override // com.oplus.aiunit.core.callback.IUnitStatusListener
    public final void onStop(@NotNull String detectName) {
        Intrinsics.checkNotNullParameter(detectName, "detectName");
        SDKLog.b(this.tag, "onStop: detectName = " + detectName);
        onStop();
    }
}
