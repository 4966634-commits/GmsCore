package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.oplus.aiunit.vision.bcp;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/ecp;", "", "<init>", "()V", "", "model", "Lcom/oplus/aiunit/vision/bcp$c;", "b", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/bcp$c;", IDeviceEvent.FLAG_MAC, "Lcom/oplus/aiunit/vision/bcp$a;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/bcp$a;", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ecp {

    @NotNull
    public static final ecp a = new ecp();

    @JvmStatic
    @NotNull
    public static final bcp.a a(@Nullable String mac) {
        return new ccp(w56.b(mac));
    }

    @JvmStatic
    @NotNull
    public static final bcp.c b(@Nullable String model) {
        return new dcp(model);
    }
}
