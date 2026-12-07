package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/rkb;", "", "<init>", "()V", "Lkotlinx/serialization/json/JsonPrimitive;", "mode", "", "b", "(Lkotlinx/serialization/json/JsonPrimitive;)I", "alignValue", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)I", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMcuWidgetJsonMapping.kt\nKotlin\n*S Kotlin\n*F\n+ 1 McuWidgetJsonMapping.kt\ncom/heytap/facekit/mcuWidget/McuWidgetJsonMapping\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,40:1\n1#2:41\n*E\n"})
/* loaded from: classes8.dex */
public final class rkb {

    @NotNull
    public static final rkb a = new rkb();

    public final int a(int alignValue) {
        if (alignValue == 21) {
            return 65535;
        }
        return alignValue;
    }

    public final int b(@Nullable JsonPrimitive mode) {
        if (mode == null) {
            return 0;
        }
        Integer intOrNull = JsonElementKt.getIntOrNull(mode);
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        String string = StringsKt.trim((CharSequence) mode.getContent()).toString();
        int iHashCode = string.hashCode();
        if (iHashCode != 3394004) {
            if (iHashCode == 20893814) {
                string.equals("全模式");
            } else if (iHashCode == 859847775 && string.equals("混动模式")) {
                return 1;
            }
        } else if (string.equals("RX模式")) {
            return 2;
        }
        return 0;
    }
}
