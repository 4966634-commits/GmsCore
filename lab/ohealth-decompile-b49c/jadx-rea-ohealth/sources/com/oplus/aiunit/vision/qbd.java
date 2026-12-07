package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u0000 \b2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/oplus/aiunit/vision/qbd;", "Lcom/oplus/aiunit/vision/f6;", "<init>", "()V", "", "c", "()[I", "Lcom/oplus/aiunit/vision/mq9;", "b", "()Lcom/oplus/aiunit/vision/mq9;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public class qbd extends f6 {
    public static final int c = 8;

    @NotNull
    public static final int[] d;

    @Metadata(d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0006¨\u0006\u0018"}, d2 = {"com/oplus/aiunit/vision/qbd$b", "Lcom/oplus/aiunit/vision/mq9;", "", "", "", "b", "()Ljava/util/Map;", "g", "()[I", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "d", "", CmcdData.STREAMING_FORMAT_HLS, "()Z", "f", "wfUnique", "e", "(Ljava/lang/String;)Z", "", "Lcom/oplus/aiunit/vision/w51;", "c", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements mq9 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.mq9
        public int a() {
            return 10;
        }

        @Override // com.oplus.aiunit.vision.mq9
        public Map<String, int[]> b() {
            return new HashMap();
        }

        @Override // com.oplus.aiunit.vision.mq9
        public Map<String, List<w51>> c() {
            return new HashMap();
        }

        @Override // com.oplus.aiunit.vision.mq9
        public int d() {
            return 24;
        }

        @Override // com.oplus.aiunit.vision.mq9
        public boolean e(String wfUnique) {
            return false;
        }

        @Override // com.oplus.aiunit.vision.mq9
        public boolean f() {
            return true;
        }

        @Override // com.oplus.aiunit.vision.mq9
        public int[] g() {
            return qbd.this.c();
        }

        @Override // com.oplus.aiunit.vision.mq9
        public boolean h() {
            return false;
        }

        @Override // com.oplus.aiunit.vision.mq9
        public int i() {
            return 8;
        }
    }

    static {
        int i = com.heytap.health.watch.watchface.R$drawable.watch_face_v4round_starriver_album_default_bg;
        d = new int[]{i, i, i};
    }

    @Override // com.oplus.aiunit.vision.f6
    @NotNull
    public mq9 b() {
        return new b();
    }

    @NotNull
    public final int[] c() {
        return d;
    }
}
