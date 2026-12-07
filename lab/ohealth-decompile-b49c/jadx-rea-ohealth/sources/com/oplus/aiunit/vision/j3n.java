package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/j3n;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/s98;", "mode", "", "b", "(Lcom/oplus/aiunit/vision/s98;)Ljava/lang/String;", "name", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/s98;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateVideoArtifactResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVideoArtifactResolver.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplateVideoFusionModeCodec\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,197:1\n1#2:198\n*E\n"})
/* loaded from: classes2.dex */
public final class j3n {

    @NotNull
    public static final j3n a = new j3n();

    @Nullable
    public final s98 a(@Nullable String name) {
        Integer intOrNull;
        if (name == null) {
            return null;
        }
        if (StringsKt.isBlank(name)) {
            name = null;
        }
        if (name == null || (intOrNull = StringsKt.toIntOrNull(name)) == null) {
            return null;
        }
        return s98.INSTANCE.a(intOrNull.intValue());
    }

    @Nullable
    public final String b(@Nullable s98 mode) {
        if (mode != null) {
            return Integer.valueOf(mode.getValue()).toString();
        }
        return null;
    }
}
