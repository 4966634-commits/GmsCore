package androidx.camera.video.internal;

import androidx.annotation.NonNull;
import androidx.camera.core.impl.Observable;
import com.oplus.aiunit.vision.dwa;

/* loaded from: classes.dex */
public interface BufferProvider<T> extends Observable<State> {

    public enum State {
        ACTIVE,
        INACTIVE
    }

    @NonNull
    dwa<T> acquireBuffer();
}
