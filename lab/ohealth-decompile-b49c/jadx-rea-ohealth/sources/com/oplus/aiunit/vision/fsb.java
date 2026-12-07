package com.oplus.aiunit.vision;

import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.PlaybackState;
import android.text.TextUtils;
import androidx.annotation.Nullable;

/* loaded from: classes2.dex */
public class fsb {
    public boc a;
    public MediaController b;
    public a c;
    public PlaybackState d;
    public MediaMetadata e;
    public qrb f;

    public static final class a extends MediaController.Callback {
        public fsb a;

        public a(fsb fsbVar) {
            this.a = fsbVar;
        }

        @Override // android.media.session.MediaController.Callback
        public void onAudioInfoChanged(MediaController.PlaybackInfo playbackInfo) {
            super.onAudioInfoChanged(playbackInfo);
            if (this.a != null) {
                f2b.c("music_control", "MediaPlayerWrapper onAudioInfoChanged: " + playbackInfo);
                this.a.m(playbackInfo);
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onMetadataChanged(@Nullable MediaMetadata mediaMetadata) {
            super.onMetadataChanged(mediaMetadata);
            if (this.a == null || mediaMetadata == null) {
                return;
            }
            f2b.c("music_control", "MediaPlayerWrapper onMetadataChanged: " + mediaMetadata.getDescription());
            this.a.n(mediaMetadata);
        }

        @Override // android.media.session.MediaController.Callback
        public void onPlaybackStateChanged(@Nullable PlaybackState playbackState) {
            super.onPlaybackStateChanged(playbackState);
            if (this.a == null || playbackState == null) {
                return;
            }
            f2b.c("music_control", "MediaPlayerWrapper onPlaybackStateChanged: " + playbackState);
            this.a.o(playbackState);
        }

        @Override // android.media.session.MediaController.Callback
        public void onSessionDestroyed() {
            super.onSessionDestroyed();
            if (this.a != null) {
                f2b.o("music_control", "MediaPlayerWrapper onSessionDestroyed");
                this.a.e();
            }
        }
    }

    public fsb(boc bocVar, MediaController mediaController) {
        this.a = bocVar;
        this.b = mediaController;
        a aVar = new a(this);
        this.c = aVar;
        this.b.registerCallback(aVar);
        qrb qrbVar = new qrb(this.b.getPackageName());
        this.f = qrbVar;
        this.e = qrbVar.b(this.b.getMetadata());
    }

    public final void e() {
        MediaController mediaController = this.b;
        if (mediaController != null) {
            mediaController.unregisterCallback(this.c);
            this.a.q(this, this.b);
            this.b = null;
            this.d = null;
            this.e = null;
            this.f.d();
        }
    }

    public MediaController f() {
        return this.b;
    }

    public MediaMetadata g() {
        return this.e;
    }

    public String h() {
        MediaController mediaController = this.b;
        return mediaController == null ? "" : mediaController.getPackageName();
    }

    public PlaybackState i() {
        MediaController mediaController = this.b;
        if (mediaController == null) {
            return null;
        }
        return mediaController.getPlaybackState();
    }

    public final boolean j(MediaMetadata mediaMetadata) {
        if (mediaMetadata == null) {
            return true;
        }
        return TextUtils.isEmpty(mediaMetadata.getString("android.media.metadata.TITLE")) && TextUtils.isEmpty(mediaMetadata.getString("android.media.metadata.ARTIST")) && TextUtils.isEmpty(mediaMetadata.getString("android.media.metadata.ALBUM"));
    }

    public final boolean k(MediaMetadata mediaMetadata, MediaMetadata mediaMetadata2) {
        return (mediaMetadata == null || mediaMetadata2 == null) ? mediaMetadata == null && mediaMetadata2 == null : TextUtils.equals(mediaMetadata.getString("android.media.metadata.TITLE"), mediaMetadata2.getString("android.media.metadata.TITLE")) && TextUtils.equals(mediaMetadata.getString("android.media.metadata.ARTIST"), mediaMetadata2.getString("android.media.metadata.ARTIST")) && TextUtils.equals(mediaMetadata.getString("android.media.metadata.ALBUM"), mediaMetadata2.getString("android.media.metadata.ALBUM"));
    }

    public final boolean l(PlaybackState playbackState, PlaybackState playbackState2) {
        return (playbackState == null || playbackState2 == null) ? playbackState == null && playbackState2 == null : playbackState.getState() == playbackState2.getState() && playbackState.getActions() == playbackState2.getActions();
    }

    public final void m(MediaController.PlaybackInfo playbackInfo) {
        boc bocVar = this.a;
        if (bocVar != null) {
            bocVar.H(this, playbackInfo);
        }
    }

    public final void n(MediaMetadata mediaMetadata) {
        if (j(mediaMetadata)) {
            f2b.v("music_control", "MediaPlayerWrapper onMetadataChanged empty metadata");
            return;
        }
        if (k(this.e, mediaMetadata)) {
            f2b.v("music_control", "MediaPlayerWrapper onMetadataChanged same state.");
            return;
        }
        MediaMetadata mediaMetadataB = this.f.b(mediaMetadata);
        if (k(this.e, mediaMetadataB)) {
            f2b.v("music_control", "MediaPlayerWrapper onMetadataChanged same state two.");
            return;
        }
        this.e = mediaMetadataB;
        boc bocVar = this.a;
        if (bocVar != null) {
            bocVar.J(this, mediaMetadataB);
        }
    }

    public final void o(PlaybackState playbackState) {
        PlaybackState playbackStateC = this.f.c(playbackState);
        if (l(this.d, playbackStateC)) {
            f2b.v("music_control", "MediaPlayerWrapper onPlaybackStateChanged same state.");
            return;
        }
        this.d = playbackStateC;
        boc bocVar = this.a;
        if (bocVar != null) {
            bocVar.K(this, playbackStateC);
        }
    }

    public void p() {
        if (this.b != null) {
            f2b.o("music_control", "MediaPlayerWrapper unregisterCallback: " + this.b);
            this.b.unregisterCallback(this.c);
            this.b = null;
        }
    }
}
