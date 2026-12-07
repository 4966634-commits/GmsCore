package com.google.android.gms.activeunlock.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.activeunlock.internal.ISettingsService;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.b;
import com.oplus.aiunit.vision.kx3;
import com.oplus.aiunit.vision.m93;
import com.oplus.aiunit.vision.mfd;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001#B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J5\u0010\u001d\u001a(\u0012\f\u0012\n \u001c*\u0004\u0018\u00010\u001b0\u001b \u001c*\u0014\u0012\u000e\b\u0001\u0012\n \u001c*\u0004\u0018\u00010\u001b0\u001b\u0018\u00010\u001a0\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010!\u001a\u0004\u0018\u00010\u00022\u0006\u0010 \u001a\u00020\u001fH\u0014¢\u0006\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/google/android/gms/activeunlock/internal/SettingsClientImpl;", "Lcom/google/android/gms/common/internal/b;", "Lcom/google/android/gms/activeunlock/internal/ISettingsService;", "Landroid/content/Context;", "context", "Landroid/os/Looper;", "looper", "Lcom/oplus/aiunit/vision/m93;", "clientSettings", "Lcom/oplus/aiunit/vision/kx3;", "connectionCallbacks", "Lcom/oplus/aiunit/vision/mfd;", "connectionFailedListener", "<init>", "(Landroid/content/Context;Landroid/os/Looper;Lcom/oplus/aiunit/vision/m93;Lcom/oplus/aiunit/vision/kx3;Lcom/oplus/aiunit/vision/mfd;)V", "", "getMinApkVersion", "()I", "", "getServiceDescriptor", "()Ljava/lang/String;", "getStartServiceAction", "", "getUseDynamicLookup", "()Z", "usesClientTelemetry", "", "Lcom/google/android/gms/common/Feature;", "kotlin.jvm.PlatformType", "getApiFeatures", "()[Lcom/google/android/gms/common/Feature;", "Landroid/os/IBinder;", "iBinder", "createServiceInterface", "(Landroid/os/IBinder;)Lcom/google/android/gms/activeunlock/internal/ISettingsService;", "Companion", "java.com.google.android.gmscore.integ.client.activeunlock_activeunlock_oem"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* renamed from: com.google.android.gms.activeunlock.internal.zzl, reason: from Kotlin metadata and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1129zzl extends b {

    @NotNull
    public static final zzk zze = new zzk(null);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1129zzl(@NotNull Context context, @NotNull Looper looper, @NotNull m93 clientSettings, @NotNull kx3 connectionCallbacks, @NotNull mfd connectionFailedListener) {
        super(context, looper, 327, clientSettings, connectionCallbacks, connectionFailedListener);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(looper, "looper");
        Intrinsics.checkNotNullParameter(clientSettings, "clientSettings");
        Intrinsics.checkNotNullParameter(connectionCallbacks, "connectionCallbacks");
        Intrinsics.checkNotNullParameter(connectionFailedListener, "connectionFailedListener");
    }

    @Override // com.google.android.gms.common.internal.a
    public final /* bridge */ /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        Intrinsics.checkNotNullParameter(iBinder, "iBinder");
        return ISettingsService.Stub.asInterface(iBinder);
    }

    @Override // com.google.android.gms.common.internal.a
    public final Feature[] getApiFeatures() {
        return com.google.android.gms.activeunlock.zzb.zzc;
    }

    @Override // com.google.android.gms.common.internal.a, com.google.android.gms.common.api.a.f
    public final int getMinApkVersion() {
        return 224700000;
    }

    @Override // com.google.android.gms.common.internal.a
    @NotNull
    public final String getServiceDescriptor() {
        return "com.google.android.gms.activeunlock.internal.ISettingsService";
    }

    @Override // com.google.android.gms.common.internal.a
    @NotNull
    public final String getStartServiceAction() {
        return "com.google.android.gms.activeunlock.primary.service.settings.SettingsApiService.START";
    }

    @Override // com.google.android.gms.common.internal.a
    public final boolean getUseDynamicLookup() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.a
    public final boolean usesClientTelemetry() {
        return true;
    }
}
