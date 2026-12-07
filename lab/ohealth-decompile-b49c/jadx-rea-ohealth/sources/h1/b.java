package h1;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lh1/b;", "", "<init>", "()V", "", "env", "region", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(II)Ljava/lang/String;", "b", "Feedback_exportRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes9.dex */
public final class b {

    @NotNull
    public static final b a = new b();

    @NotNull
    public String a(int env, int region) {
        return "https://static-" + (region != 1 ? region != 2 ? "sg" : "vn" : "in") + "-feedback.heytapmobile.com";
    }

    @NotNull
    public String b(int env, int region) {
        return "https://rest-" + (region != 1 ? region != 2 ? "sg" : "vn" : "in") + "-feedback.heytapmobile.com";
    }
}
