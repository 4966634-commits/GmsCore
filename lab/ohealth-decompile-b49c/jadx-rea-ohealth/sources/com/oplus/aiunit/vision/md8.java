package com.oplus.aiunit.vision;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import java.io.File;
import java.io.IOException;

/* loaded from: classes9.dex */
public class md8 implements o0h<GifDrawable> {
    @Override // com.oplus.aiunit.vision.o0h
    @NonNull
    public EncodeStrategy a(@NonNull npd npdVar) {
        return EncodeStrategy.SOURCE;
    }

    @Override // com.oplus.aiunit.vision.mw6
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean b(@NonNull d0h<GifDrawable> d0hVar, @NonNull File file, @NonNull npd npdVar) throws Throwable {
        try {
            m52.f(d0hVar.get().c(), file);
            return true;
        } catch (IOException e) {
            if (!Log.isLoggable("GifEncoder", 5)) {
                return false;
            }
            Log.w("GifEncoder", "Failed to encode GIF drawable data", e);
            return false;
        }
    }
}
