package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.utils.XmlReader;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\t\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/o5d;", "Lcom/oplus/aiunit/vision/s13;", "<init>", "()V", "", XmlReader.VALUE_ENABLE, "", "time", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZJ)V", "", "Ljava/lang/String;", "TAG", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class o5d implements s13 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "OS14CentralManager";

    @Override // com.oplus.aiunit.vision.s13
    public void a(boolean enable, long time) {
        gp4.b(this.TAG, "enableDiscoverability not support");
    }
}
