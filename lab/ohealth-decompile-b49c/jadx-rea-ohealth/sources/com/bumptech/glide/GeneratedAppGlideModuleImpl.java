package com.bumptech.glide;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import com.heytap.health.base.image.GlideCache;
import com.oplus.aiunit.vision.vc8;
import java.util.Collections;
import java.util.Set;

/* loaded from: classes9.dex */
final class GeneratedAppGlideModuleImpl extends GeneratedAppGlideModule {
    public final GlideCache a = new GlideCache();

    public GeneratedAppGlideModuleImpl(Context context) {
        if (Log.isLoggable("Glide", 3)) {
            Log.d("Glide", "Discovered AppGlideModule from annotation: com.heytap.health.base.image.GlideCache");
        }
    }

    @Override // com.oplus.aiunit.vision.eta
    public void a(@NonNull Context context, @NonNull a aVar, @NonNull Registry registry) {
        this.a.a(context, aVar, registry);
    }

    @Override // com.oplus.aiunit.vision.ph0
    public void b(@NonNull Context context, @NonNull b bVar) {
        this.a.b(context, bVar);
    }

    @Override // com.oplus.aiunit.vision.ph0
    public boolean c() {
        return this.a.c();
    }

    @Override // com.bumptech.glide.GeneratedAppGlideModule
    @NonNull
    public Set<Class<?>> d() {
        return Collections.EMPTY_SET;
    }

    @Override // com.bumptech.glide.GeneratedAppGlideModule
    @NonNull
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public vc8 e() {
        return new vc8();
    }
}
