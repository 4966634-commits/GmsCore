package com.oplus.aiunit.vision;

import androidx.collection.ScatterMapKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.nearx.track.internal.utils.HashCode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.simpleframework.xml.strategy.Name;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000b2\u00020\u0001:\u0001\bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\n¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/qlc;", "", "", "seed", "<init>", "(I)V", "input", "Lcom/oplus/nearx/track/internal/utils/HashCode;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)Lcom/oplus/nearx/track/internal/utils/HashCode;", "I", "b", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class qlc {

    /* renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    public final int seed;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/qlc$a;", "", "<init>", "()V", "", "h1", Name.LENGTH, "Lcom/oplus/nearx/track/internal/utils/HashCode;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(II)Lcom/oplus/nearx/track/internal/utils/HashCode;", "k1", "c", "(I)I", "b", "(II)I", "C1", "I", "C2", "", "serialVersionUID", "J", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
    /* renamed from: com.oplus.aiunit.vision.qlc$a, reason: from kotlin metadata */
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final HashCode a(int h12, int length) {
            int i = h12 ^ length;
            int i2 = (i ^ (i >>> 16)) * (-2048144789);
            int i3 = (i2 ^ (i2 >>> 13)) * (-1028477387);
            return HashCode.INSTANCE.a(i3 ^ (i3 >>> 16));
        }

        public final int b(int h12, int k1) {
            return (Integer.rotateLeft(h12 ^ k1, 13) * 5) - 430675100;
        }

        public final int c(int k1) {
            return Integer.rotateLeft(k1 * ScatterMapKt.MurmurHashC1, 15) * 461845907;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public qlc(int i) {
        this.seed = i;
    }

    @NotNull
    public final HashCode a(int input) {
        Companion companion = INSTANCE;
        return companion.a(companion.b(this.seed, companion.c(input)), 4);
    }
}
