package com.google.android.gms.activeunlock;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.activeunlock.internal.InternalEnrollmentClient;
import com.google.android.gms.activeunlock.internal.InternalSettingsClient;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\u000b"}, d2 = {"Lcom/google/android/gms/activeunlock/ActiveUnlock;", "", "()V", "getEnrollmentClient", "Lcom/google/android/gms/activeunlock/internal/InternalEnrollmentClient;", "activity", "Landroid/app/Activity;", "context", "Landroid/content/Context;", "getSettingsClient", "Lcom/google/android/gms/activeunlock/internal/InternalSettingsClient;", "java.com.google.android.gmscore.integ.client.activeunlock_activeunlock_oem"}, k = 1, mv = {1, 8, 0}, xi = 48)
@ShowOemVariant
/* loaded from: classes3.dex */
public final class ActiveUnlock {

    @NotNull
    public static final ActiveUnlock zza = new ActiveUnlock();

    private ActiveUnlock() {
    }

    @JvmStatic
    @ShowOemVariant
    @NotNull
    public static final InternalEnrollmentClient getEnrollmentClient(@NonNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return new InternalEnrollmentClient(activity);
    }

    @JvmStatic
    @ShowOemVariant
    @NotNull
    public static final InternalSettingsClient getSettingsClient(@NonNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return new InternalSettingsClient(activity);
    }

    @JvmStatic
    @ShowOemVariant
    @NotNull
    public static final InternalEnrollmentClient getEnrollmentClient(@NonNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new InternalEnrollmentClient(context);
    }

    @JvmStatic
    @ShowOemVariant
    @NotNull
    public static final InternalSettingsClient getSettingsClient(@NonNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new InternalSettingsClient(context);
    }
}
