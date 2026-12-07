package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.BaseOobeActivity;
import com.heytap.health.watchpair.clause.ExperienceActivity;
import com.heytap.health.wearos.SetupNavigator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/z87;", "Lcom/oplus/aiunit/vision/yd1;", "", "deviceMac", "deviceModel", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "c", "()Ljava/lang/String;", "", "j", "()V", "Ljava/lang/Class;", "Lcom/heytap/health/base/BaseOobeActivity;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/lang/Class;", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class z87 extends yd1 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z87(@NotNull String deviceMac, @NotNull String deviceModel) {
        super(deviceMac, deviceModel);
        Intrinsics.checkNotNullParameter(deviceMac, "deviceMac");
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
    }

    @Override // com.oplus.aiunit.vision.yd1
    @NotNull
    public Class<? extends BaseOobeActivity> a() {
        return ExperienceActivity.class;
    }

    @Override // com.oplus.aiunit.vision.yd1
    @NotNull
    public String c() {
        return "ExperienceSetup";
    }

    @Override // com.oplus.aiunit.vision.yd1
    public void j() {
        if (gjd.b(getDeviceMac()).I5()) {
            super.j();
            return;
        }
        SetupNavigator.Companion companion = SetupNavigator.INSTANCE;
        Context contextA = jf8.a();
        Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
        if (companion.a(contextA).getPreSetup() instanceof lo8) {
            h();
        } else {
            finish();
        }
    }
}
