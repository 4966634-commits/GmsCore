package com.google.android.gms.activeunlock.internal;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.a;
import com.oplus.aiunit.vision.kx3;
import com.oplus.aiunit.vision.m93;
import com.oplus.aiunit.vision.mfd;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J?\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"com/google/android/gms/activeunlock/internal/InternalEnrollmentClientKt$clientBuilder$1", "Lcom/google/android/gms/common/api/a$a;", "Lcom/google/android/gms/activeunlock/internal/EnrollmentClientImpl;", "Lcom/google/android/gms/common/api/a$d$c;", "Landroid/content/Context;", "context", "Landroid/os/Looper;", "looper", "Lcom/oplus/aiunit/vision/m93;", "clientSettings", "apiOptions", "Lcom/oplus/aiunit/vision/kx3;", "connectedListener", "Lcom/oplus/aiunit/vision/mfd;", "connectionFailedListener", "buildClient", "(Landroid/content/Context;Landroid/os/Looper;Lcom/oplus/aiunit/vision/m93;Lcom/google/android/gms/common/api/a$d$c;Lcom/oplus/aiunit/vision/kx3;Lcom/oplus/aiunit/vision/mfd;)Lcom/google/android/gms/activeunlock/internal/EnrollmentClientImpl;", "java.com.google.android.gmscore.integ.client.activeunlock_activeunlock_oem"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class zze extends a.AbstractC0197a {
    @Override // com.google.android.gms.common.api.a.AbstractC0197a
    public final /* bridge */ /* synthetic */ a.f buildClient(Context context, Looper looper, m93 clientSettings, Object obj, kx3 connectedListener, mfd connectionFailedListener) {
        a.d.c apiOptions = (a.d.c) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(looper, "looper");
        Intrinsics.checkNotNullParameter(clientSettings, "clientSettings");
        Intrinsics.checkNotNullParameter(apiOptions, "apiOptions");
        Intrinsics.checkNotNullParameter(connectedListener, "connectedListener");
        Intrinsics.checkNotNullParameter(connectionFailedListener, "connectionFailedListener");
        return new EnrollmentClientImpl(context, looper, clientSettings, connectedListener, connectionFailedListener);
    }
}
