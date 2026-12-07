package androidx.work;

import android.content.Context;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.dwa;
import java.util.UUID;

/* loaded from: classes9.dex */
public interface ProgressUpdater {
    @NonNull
    dwa<Void> updateProgress(@NonNull Context context, @NonNull UUID uuid, @NonNull Data data);
}
