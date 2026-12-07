package com.oplus.aiunit.vision;

import android.content.Intent;
import android.os.Bundle;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.devicepair.ui.wearospair.PairGuideActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u0003R\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/of7;", "", "<init>", "()V", "Landroid/content/Intent;", "intent", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Intent;)V", "b", "", "Ljava/lang/String;", "TAG", "Landroid/os/Bundle;", "c", "Landroid/os/Bundle;", "fastPairBundle", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class of7 {

    @NotNull
    public static final of7 a = new of7();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final String TAG = "FpDevicesManager";

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public static Bundle fastPairBundle;

    public final void a(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (intent.getExtras() == null) {
            f2b.o(TAG, "Ignoring intent.extras is null");
            return;
        }
        Bundle extras = intent.getExtras();
        Intrinsics.checkNotNull(extras);
        if (!extras.containsKey("android.bluetooth.device.extra.DEVICE")) {
            f2b.o(TAG, "FastPair intent does not contain device extra.");
            return;
        }
        if (!extras.containsKey("com.google.android.gms.nearby.discovery.fastpair.MODEL_ID")) {
            f2b.o(TAG, "FastPair intent does not contain model ID extra.");
            return;
        }
        fastPairBundle = extras;
        if (bt.j().m().size() > 1) {
            f2b.o(TAG, "FastPair already entered health:" + bt.j().m().size());
            b();
        }
    }

    public final void b() {
        Bundle bundle = fastPairBundle;
        if (bundle != null) {
            f2b.o(TAG, "Starting FastPair setup for " + bundle + " .");
            Intent intent = new Intent(jf8.a(), (Class<?>) PairGuideActivity.class);
            intent.setFlags(335544320);
            intent.putExtra("device_wearos_fast_pair", bundle);
            jf8.a().startActivity(intent);
        }
        fastPairBundle = null;
    }
}
