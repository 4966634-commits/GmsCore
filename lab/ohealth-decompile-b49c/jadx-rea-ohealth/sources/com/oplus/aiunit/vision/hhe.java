package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0006R\u0016\u0010\u000f\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000eR\u0016\u0010\u0011\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0010R\u0016\u0010\u0012\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/hhe;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/ghe;", "d", "()Lcom/oplus/aiunit/vision/ghe;", "c", "command", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/ghe;)Z", "b", "", "J", "generation", "Z", "desiredVisible", "destroyed", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class hhe {

    /* renamed from: a, reason: from kotlin metadata */
    public long generation;

    /* renamed from: b, reason: from kotlin metadata */
    public boolean desiredVisible;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean destroyed;

    /* JADX WARN: Removed duplicated region for block: B:12:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized boolean a(@Nullable PhoneSportOverlayCommand command) {
        boolean z;
        if (command != null) {
            if (command.getGeneration() == this.generation) {
                z = command.getDesiredVisible() == this.desiredVisible;
            }
        }
        return z;
    }

    public final PhoneSportOverlayCommand b() {
        this.generation++;
        return new PhoneSportOverlayCommand(this.generation, this.desiredVisible);
    }

    @Nullable
    public final synchronized PhoneSportOverlayCommand c() {
        if (this.destroyed) {
            return null;
        }
        this.desiredVisible = false;
        return b();
    }

    @Nullable
    public final synchronized PhoneSportOverlayCommand d() {
        if (this.destroyed) {
            return null;
        }
        this.desiredVisible = true;
        return b();
    }
}
