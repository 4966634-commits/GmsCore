package com.heytap.sporthealth.blib.weiget.player;

import android.media.MediaPlayer;
import android.net.Uri;
import android.view.ViewGroup;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0016\u001a\u00020\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u0014H&¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 À\u0006\u0003"}, d2 = {"Lcom/heytap/sporthealth/blib/weiget/player/IVideoPlayer;", "", "", TtmlNode.START, "()V", "pause", "release", "Landroid/net/Uri;", "uri", "setUri", "(Landroid/net/Uri;)V", "Landroid/media/MediaPlayer;", "getMedalPlayer", "()Landroid/media/MediaPlayer;", "Lcom/heytap/sporthealth/blib/weiget/player/IVideoListener;", "listener", "setVideoListener", "(Lcom/heytap/sporthealth/blib/weiget/player/IVideoListener;)V", "", DBHealthReviewPlan.TITLE, "Lkotlin/Function0;", "onNavigationBack", "b", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "Landroid/view/ViewGroup;", "parent", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/view/ViewGroup;)V", "", "progress", "setDownloadProgress", "(I)V", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface IVideoPlayer {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    void a(@NotNull ViewGroup parent);

    void b(@Nullable String title, @NotNull Function0<Unit> onNavigationBack);

    @Nullable
    MediaPlayer getMedalPlayer();

    void pause();

    void release();

    void setDownloadProgress(int progress);

    void setUri(@NotNull Uri uri);

    void setVideoListener(@NotNull IVideoListener listener);

    void start();
}
