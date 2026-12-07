package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import android.util.Size;
import androidx.annotation.Nullable;
import androidx.camera.core.impl.Quirk;
import com.google.android.gms.internal.wear_companion.zzfjm;
import com.oplus.aiunit.vision.slot.picture.DupInputSlot;

/* loaded from: classes.dex */
public class StretchedVideoResolutionQuirk implements Quirk {
    private static boolean isMotoE5Play() {
        return "motorola".equalsIgnoreCase(Build.BRAND) && "moto e5 play".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean load() {
        return isMotoE5Play();
    }

    @Nullable
    public Size getAlternativeResolution(int i) {
        if (i == 4) {
            return new Size(DupInputSlot.DupOptions.DEFAULT_COMPRESS_TARGET_HEIGHT, DupInputSlot.DupOptions.DEFAULT_COMPRESS_TARGET_WIDTH);
        }
        if (i == 5) {
            return new Size(960, 720);
        }
        if (i != 6) {
            return null;
        }
        return new Size(1440, zzfjm.zzF);
    }
}
