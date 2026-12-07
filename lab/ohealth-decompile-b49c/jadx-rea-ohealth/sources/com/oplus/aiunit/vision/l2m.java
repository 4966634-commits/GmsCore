package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.protocol.fitness.FitnessProtoV2$SyncStatus;
import com.oplus.aiunit.vision.kjc;
import com.oplus.aiunit.vision.l2m;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/l2m;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class l2m {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/l2m$a;", "", "<init>", "()V", "", "b", "", "TAG", "Ljava/lang/String;", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.l2m$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final void c(kjc.a result) {
            Intrinsics.checkNotNullParameter(result, "result");
            f2b.o("SyncCloudStatusHelper", "syncStatus result :" + result.b());
        }

        @JvmStatic
        public final void b() {
            if (!jz0.n().t()) {
                f2b.o("SyncCloudStatusHelper", "sync cloud status to device fail bt no connect");
                return;
            }
            if (!apk.a(lo4.managerApi.getCurrActiveMac()).H5()) {
                f2b.o("SyncCloudStatusHelper", "sync cloud status to device fail device not Support");
                return;
            }
            boolean z = !xye.f();
            if (nl0.f()) {
                f2b.o("SyncCloudStatusHelper", "isNotHealthCloudVersion");
                z = false;
            }
            f2b.o("SyncCloudStatusHelper", "send cloud sync status to device = " + z);
            FitnessProtoV2$SyncStatus fitnessProtoV2$SyncStatusBuild = FitnessProtoV2$SyncStatus.newBuilder().setSyncStatus(z ? 1 : 2).build();
            Intrinsics.checkNotNullExpressionValue(fitnessProtoV2$SyncStatusBuild, "build(...)");
            jz0.n().A(new MessageEvent(5, 225, fitnessProtoV2$SyncStatusBuild.toByteArray()), 5000, new kjc() { // from class: com.oplus.aiunit.vision.k2m
                @Override // com.oplus.aiunit.vision.kjc
                public final void a(kjc.a aVar) {
                    l2m.Companion.c(aVar);
                }
            });
        }

        public Companion() {
        }
    }

    @JvmStatic
    public static final void a() {
        INSTANCE.b();
    }
}
