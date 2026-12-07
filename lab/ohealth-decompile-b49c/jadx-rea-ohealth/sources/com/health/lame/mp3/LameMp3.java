package com.health.lame.mp3;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0086 ¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/health/lame/mp3/LameMp3;", "", "<init>", "()V", "", "inPath", "outPath", "", "pcm2Mp3WithPara", "(Ljava/lang/String;Ljava/lang/String;)V", "nativelib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class LameMp3 {

    @NotNull
    public static final LameMp3 a = new LameMp3();

    static {
        System.loadLibrary("lameMp3");
    }

    public final native void pcm2Mp3WithPara(@NotNull String inPath, @NotNull String outPath);
}
