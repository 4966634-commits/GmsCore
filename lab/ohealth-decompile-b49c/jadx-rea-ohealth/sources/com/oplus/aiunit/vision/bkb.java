package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0000\u0018\u0000 \u001d2\u00020\u0001:\u0001\u000bB/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/bkb;", "", "", Constants.EXTRA_UUID, "", "num", "version", "", "configData", "<init>", "(Ljava/lang/String;II[B)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()[B", "Lcom/oplus/aiunit/vision/alb;", "writer", "", "b", "(Lcom/oplus/aiunit/vision/alb;)V", "Ljava/lang/String;", "getUuid", "()Ljava/lang/String;", "I", "getNum", "()I", "c", "getVersion", "d", "[B", "getConfigData", "e", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class bkb {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String uuid;

    /* renamed from: b, reason: from kotlin metadata */
    public final int num;

    /* renamed from: c, reason: from kotlin metadata */
    public final int version;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final byte[] configData;

    public bkb(@NotNull String uuid, int i, int i2, @NotNull byte[] configData) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(configData, "configData");
        this.uuid = uuid;
        this.num = i;
        this.version = i2;
        this.configData = configData;
    }

    @NotNull
    public final byte[] a() {
        alb albVar = new alb(null, 1, null);
        b(albVar);
        return albVar.b();
    }

    public final void b(@NotNull alb writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        byte[] bArrEncodeToByteArray = StringsKt.encodeToByteArray(this.uuid);
        int iMin = Math.min(bArrEncodeToByteArray.length, 32);
        writer.e(bArrEncodeToByteArray, 0, iMin);
        writer.g(32 - iMin);
        writer.h(this.num);
        writer.h(this.version);
        writer.g(4);
        writer.d(this.configData);
    }
}
