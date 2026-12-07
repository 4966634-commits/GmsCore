package androidx.media3.exoplayer.source;

import android.net.Uri;
import androidx.media3.common.util.UnstableApi;
import com.oplus.aiunit.vision.dwa;

@UnstableApi
/* loaded from: classes5.dex */
public interface ExternalLoader {

    public static final class LoadRequest {
        public final Uri uri;

        public LoadRequest(Uri uri) {
            this.uri = uri;
        }
    }

    dwa<?> load(LoadRequest loadRequest);
}
