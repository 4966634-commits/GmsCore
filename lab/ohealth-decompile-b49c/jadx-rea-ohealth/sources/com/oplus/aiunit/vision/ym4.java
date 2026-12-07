package com.oplus.aiunit.vision;

import android.app.Application;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\u0003J\u0019\u0010\u000b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/ym4;", "Lcom/oplus/aiunit/vision/y6a;", "<init>", "()V", "", "configProcess", "()I", "", "init", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "attachContext", "(Landroid/app/Application;)V", "", "getTag", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Health-5.1.14_87dd492_261127_overseasOPlusRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class ym4 extends y6a {
    @Override // com.oplus.aiunit.vision.y6a
    public void attachContext(@Nullable Application application) {
        super.attachContext(application);
        new qi5().a();
    }

    @Override // com.oplus.aiunit.vision.y6a
    public int configProcess() {
        return 4;
    }

    @Override // com.oplus.aiunit.vision.y6a
    @NotNull
    public String getTag() {
        return "DBProcessInitializer";
    }

    @Override // com.oplus.aiunit.vision.y6a
    public void init() {
    }
}
