package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.OptIn;
import androidx.media3.common.Player;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.DefaultLoadControl;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0019\b\u0002\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/tyd;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lkotlin/Function1;", "Landroidx/media3/common/Player;", "", "Lkotlin/ExtensionFunctionType;", "configure", "Landroidx/media3/exoplayer/ExoPlayer;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)Landroidx/media3/exoplayer/ExoPlayer;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class tyd {

    @NotNull
    public static final tyd a = new tyd();

    @OptIn(markerClass = {UnstableApi.class})
    @NotNull
    public final ExoPlayer a(@NotNull Context context, @NotNull Function1<? super Player, Unit> configure) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configure, "configure");
        DefaultLoadControl defaultLoadControlBuild = new DefaultLoadControl.Builder().setBufferDurationsMs(500, 2000, 250, 500).build();
        Intrinsics.checkNotNullExpressionValue(defaultLoadControlBuild, "build(...)");
        ExoPlayer exoPlayerBuild = new ExoPlayer.Builder(context).setLoadControl(defaultLoadControlBuild).build();
        Intrinsics.checkNotNullExpressionValue(exoPlayerBuild, "build(...)");
        configure.invoke(exoPlayerBuild);
        return exoPlayerBuild;
    }
}
