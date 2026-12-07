package androidx.media3.exoplayer;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Looper;
import androidx.annotation.Nullable;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.audio.AudioManagerCompat;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.BackgroundThreadStateHandler;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.StreamVolumeManager;
import com.oplus.aiunit.vision.f98;

/* loaded from: classes5.dex */
final class StreamVolumeManager {
    private static final String TAG = "StreamVolumeManager";
    private static final String VOLUME_CHANGED_ACTION = "android.media.VOLUME_CHANGED_ACTION";
    private final Context applicationContext;
    private AudioManager audioManager;
    private final Listener listener;

    @Nullable
    private VolumeChangeReceiver receiver;
    private final BackgroundThreadStateHandler<StreamVolumeState> stateHandler;
    private int volumeBeforeMute;

    public interface Listener {
        void onStreamTypeChanged(int i);

        void onStreamVolumeChanged(int i, boolean z);
    }

    public static final class StreamVolumeState {
        public final int maxVolume;
        public final int minVolume;
        public final boolean muted;
        public final int streamType;
        public final int volume;

        public StreamVolumeState(int i, int i2, boolean z, int i3, int i4) {
            this.streamType = i;
            this.volume = i2;
            this.muted = z;
            this.minVolume = i3;
            this.maxVolume = i4;
        }
    }

    public final class VolumeChangeReceiver extends BroadcastReceiver {
        private VolumeChangeReceiver() {
        }

        public static /* synthetic */ void a(VolumeChangeReceiver volumeChangeReceiver) {
            if (StreamVolumeManager.this.receiver == null) {
                return;
            }
            StreamVolumeManager.this.stateHandler.setStateInBackground(StreamVolumeManager.this.generateState(((StreamVolumeState) StreamVolumeManager.this.stateHandler.get()).streamType));
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            StreamVolumeManager.this.stateHandler.runInBackground(new Runnable() { // from class: androidx.media3.exoplayer.i2
                @Override // java.lang.Runnable
                public final void run() {
                    StreamVolumeManager.VolumeChangeReceiver.a(this.i);
                }
            });
        }
    }

    public StreamVolumeManager(Context context, Listener listener, final int i, Looper looper, Looper looper2, Clock clock) {
        this.applicationContext = context.getApplicationContext();
        this.listener = listener;
        BackgroundThreadStateHandler<StreamVolumeState> backgroundThreadStateHandler = new BackgroundThreadStateHandler<>(new StreamVolumeState(i, 0, false, 0, 0), looper, looper2, clock, new BackgroundThreadStateHandler.StateChangeListener() { // from class: androidx.media3.exoplayer.u1
            @Override // androidx.media3.common.util.BackgroundThreadStateHandler.StateChangeListener
            public final void onStateChanged(Object obj, Object obj2) {
                this.a.onStreamVolumeStateChanged((StreamVolumeManager.StreamVolumeState) obj, (StreamVolumeManager.StreamVolumeState) obj2);
            }
        });
        this.stateHandler = backgroundThreadStateHandler;
        backgroundThreadStateHandler.runInBackground(new Runnable() { // from class: androidx.media3.exoplayer.z1
            @Override // java.lang.Runnable
            public final void run() {
                StreamVolumeManager.m(this.i, i);
            }
        });
    }

    public static /* synthetic */ StreamVolumeState a(StreamVolumeManager streamVolumeManager, boolean z, StreamVolumeState streamVolumeState) {
        streamVolumeManager.getClass();
        return new StreamVolumeState(streamVolumeState.streamType, streamVolumeState.muted == z ? streamVolumeState.volume : z ? 0 : streamVolumeManager.volumeBeforeMute, z, streamVolumeState.minVolume, streamVolumeState.maxVolume);
    }

    public static /* synthetic */ StreamVolumeState b(int i, StreamVolumeState streamVolumeState) {
        return new StreamVolumeState(i, streamVolumeState.volume, streamVolumeState.muted, streamVolumeState.minVolume, streamVolumeState.maxVolume);
    }

    public static /* synthetic */ StreamVolumeState c(StreamVolumeState streamVolumeState) {
        return streamVolumeState;
    }

    public static /* synthetic */ StreamVolumeState d(int i, StreamVolumeState streamVolumeState) {
        int i2 = streamVolumeState.streamType;
        int i3 = streamVolumeState.minVolume;
        return new StreamVolumeState(i2, (i < i3 || i > streamVolumeState.maxVolume) ? streamVolumeState.volume : i, i == 0, i3, streamVolumeState.maxVolume);
    }

    public static /* synthetic */ StreamVolumeState e(StreamVolumeState streamVolumeState) {
        int i = streamVolumeState.streamType;
        int i2 = streamVolumeState.volume;
        int i3 = streamVolumeState.minVolume;
        return new StreamVolumeState(i, i2 > i3 ? i2 - 1 : i3, i2 <= 1, i3, streamVolumeState.maxVolume);
    }

    public static /* synthetic */ StreamVolumeState f(StreamVolumeManager streamVolumeManager, int i, StreamVolumeState streamVolumeState) {
        streamVolumeManager.getClass();
        if (streamVolumeState.volume <= streamVolumeState.minVolume) {
            return streamVolumeState;
        }
        ((AudioManager) Assertions.checkNotNull(streamVolumeManager.audioManager)).adjustStreamVolume(streamVolumeState.streamType, -1, i);
        return streamVolumeManager.generateState(streamVolumeState.streamType);
    }

    public static /* synthetic */ StreamVolumeState g(StreamVolumeManager streamVolumeManager, int i, int i2, StreamVolumeState streamVolumeState) {
        streamVolumeManager.getClass();
        if (i == streamVolumeState.volume || i < streamVolumeState.minVolume || i > streamVolumeState.maxVolume) {
            return streamVolumeState;
        }
        ((AudioManager) Assertions.checkNotNull(streamVolumeManager.audioManager)).setStreamVolume(streamVolumeState.streamType, i, i2);
        return streamVolumeManager.generateState(streamVolumeState.streamType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public StreamVolumeState generateState(int i) {
        Assertions.checkNotNull(this.audioManager);
        return new StreamVolumeState(i, AudioManagerCompat.getStreamVolume(this.audioManager, i), AudioManagerCompat.isStreamMute(this.audioManager, i), AudioManagerCompat.getStreamMinVolume(this.audioManager, i), AudioManagerCompat.getStreamMaxVolume(this.audioManager, i));
    }

    public static /* synthetic */ StreamVolumeState h(StreamVolumeManager streamVolumeManager, int i, StreamVolumeState streamVolumeState) {
        streamVolumeManager.getClass();
        return streamVolumeState.streamType == i ? streamVolumeState : streamVolumeManager.generateState(i);
    }

    public static /* synthetic */ StreamVolumeState i(StreamVolumeManager streamVolumeManager, StreamVolumeState streamVolumeState) {
        VolumeChangeReceiver volumeChangeReceiver = streamVolumeManager.receiver;
        if (volumeChangeReceiver != null) {
            try {
                streamVolumeManager.applicationContext.unregisterReceiver(volumeChangeReceiver);
            } catch (RuntimeException e) {
                Log.w(TAG, "Error unregistering stream volume receiver", e);
            }
            streamVolumeManager.receiver = null;
        }
        return streamVolumeState;
    }

    public static /* synthetic */ StreamVolumeState j(StreamVolumeManager streamVolumeManager, boolean z, int i, StreamVolumeState streamVolumeState) {
        streamVolumeManager.getClass();
        if (streamVolumeState.muted == z) {
            return streamVolumeState;
        }
        Assertions.checkNotNull(streamVolumeManager.audioManager);
        if (Util.SDK_INT >= 23) {
            streamVolumeManager.audioManager.adjustStreamVolume(streamVolumeState.streamType, z ? -100 : 100, i);
        } else {
            streamVolumeManager.audioManager.setStreamMute(streamVolumeState.streamType, z);
        }
        return streamVolumeManager.generateState(streamVolumeState.streamType);
    }

    public static /* synthetic */ StreamVolumeState k(StreamVolumeManager streamVolumeManager, int i, StreamVolumeState streamVolumeState) {
        streamVolumeManager.getClass();
        if (streamVolumeState.volume >= streamVolumeState.maxVolume) {
            return streamVolumeState;
        }
        ((AudioManager) Assertions.checkNotNull(streamVolumeManager.audioManager)).adjustStreamVolume(streamVolumeState.streamType, 1, i);
        return streamVolumeManager.generateState(streamVolumeState.streamType);
    }

    public static /* synthetic */ void m(StreamVolumeManager streamVolumeManager, int i) {
        streamVolumeManager.audioManager = (AudioManager) Assertions.checkStateNotNull((AudioManager) streamVolumeManager.applicationContext.getSystemService(MimeTypes.BASE_TYPE_AUDIO));
        VolumeChangeReceiver volumeChangeReceiver = new VolumeChangeReceiver();
        try {
            streamVolumeManager.applicationContext.registerReceiver(volumeChangeReceiver, new IntentFilter(VOLUME_CHANGED_ACTION));
            streamVolumeManager.receiver = volumeChangeReceiver;
        } catch (RuntimeException e) {
            Log.w(TAG, "Error registering stream volume receiver", e);
        }
        streamVolumeManager.stateHandler.setStateInBackground(streamVolumeManager.generateState(i));
    }

    public static /* synthetic */ StreamVolumeState n(StreamVolumeState streamVolumeState) {
        int i = streamVolumeState.streamType;
        int i2 = streamVolumeState.volume;
        int i3 = streamVolumeState.maxVolume;
        return new StreamVolumeState(i, i2 < i3 ? i2 + 1 : i3, false, streamVolumeState.minVolume, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onStreamVolumeStateChanged(StreamVolumeState streamVolumeState, StreamVolumeState streamVolumeState2) {
        boolean z = streamVolumeState.muted;
        if (!z && streamVolumeState2.muted) {
            this.volumeBeforeMute = streamVolumeState.volume;
        }
        int i = streamVolumeState.volume;
        int i2 = streamVolumeState2.volume;
        if (i != i2 || z != streamVolumeState2.muted) {
            this.listener.onStreamVolumeChanged(i2, streamVolumeState2.muted);
        }
        int i3 = streamVolumeState.streamType;
        int i4 = streamVolumeState2.streamType;
        if (i3 == i4 && streamVolumeState.minVolume == streamVolumeState2.minVolume && streamVolumeState.maxVolume == streamVolumeState2.maxVolume) {
            return;
        }
        this.listener.onStreamTypeChanged(i4);
    }

    @SuppressLint({"WrongConstant"})
    public void decreaseVolume(final int i) {
        this.stateHandler.updateStateAsync(new f98() { // from class: androidx.media3.exoplayer.a2
            @Override // com.oplus.aiunit.vision.f98
            public final Object apply(Object obj) {
                return StreamVolumeManager.e((StreamVolumeManager.StreamVolumeState) obj);
            }
        }, new f98() { // from class: androidx.media3.exoplayer.b2
            @Override // com.oplus.aiunit.vision.f98
            public final Object apply(Object obj) {
                return StreamVolumeManager.f(this.i, i, (StreamVolumeManager.StreamVolumeState) obj);
            }
        });
    }

    public int getMaxVolume() {
        return this.stateHandler.get().maxVolume;
    }

    public int getMinVolume() {
        return this.stateHandler.get().minVolume;
    }

    public int getVolume() {
        return this.stateHandler.get().volume;
    }

    @SuppressLint({"WrongConstant"})
    public void increaseVolume(final int i) {
        this.stateHandler.updateStateAsync(new f98() { // from class: androidx.media3.exoplayer.x1
            @Override // com.oplus.aiunit.vision.f98
            public final Object apply(Object obj) {
                return StreamVolumeManager.n((StreamVolumeManager.StreamVolumeState) obj);
            }
        }, new f98() { // from class: androidx.media3.exoplayer.y1
            @Override // com.oplus.aiunit.vision.f98
            public final Object apply(Object obj) {
                return StreamVolumeManager.k(this.i, i, (StreamVolumeManager.StreamVolumeState) obj);
            }
        });
    }

    public boolean isMuted() {
        return this.stateHandler.get().muted;
    }

    public void release() {
        this.stateHandler.updateStateAsync(new f98() { // from class: androidx.media3.exoplayer.v1
            @Override // com.oplus.aiunit.vision.f98
            public final Object apply(Object obj) {
                return StreamVolumeManager.c((StreamVolumeManager.StreamVolumeState) obj);
            }
        }, new f98() { // from class: androidx.media3.exoplayer.w1
            @Override // com.oplus.aiunit.vision.f98
            public final Object apply(Object obj) {
                return StreamVolumeManager.i(this.i, (StreamVolumeManager.StreamVolumeState) obj);
            }
        });
    }

    @SuppressLint({"WrongConstant"})
    public void setMuted(final boolean z, final int i) {
        this.stateHandler.updateStateAsync(new f98() { // from class: androidx.media3.exoplayer.g2
            @Override // com.oplus.aiunit.vision.f98
            public final Object apply(Object obj) {
                return StreamVolumeManager.a(this.i, z, (StreamVolumeManager.StreamVolumeState) obj);
            }
        }, new f98() { // from class: androidx.media3.exoplayer.h2
            @Override // com.oplus.aiunit.vision.f98
            public final Object apply(Object obj) {
                return StreamVolumeManager.j(this.i, z, i, (StreamVolumeManager.StreamVolumeState) obj);
            }
        });
    }

    public void setStreamType(final int i) {
        this.stateHandler.updateStateAsync(new f98() { // from class: androidx.media3.exoplayer.e2
            @Override // com.oplus.aiunit.vision.f98
            public final Object apply(Object obj) {
                return StreamVolumeManager.b(i, (StreamVolumeManager.StreamVolumeState) obj);
            }
        }, new f98() { // from class: androidx.media3.exoplayer.f2
            @Override // com.oplus.aiunit.vision.f98
            public final Object apply(Object obj) {
                return StreamVolumeManager.h(this.i, i, (StreamVolumeManager.StreamVolumeState) obj);
            }
        });
    }

    @SuppressLint({"WrongConstant"})
    public void setVolume(final int i, final int i2) {
        this.stateHandler.updateStateAsync(new f98() { // from class: androidx.media3.exoplayer.c2
            @Override // com.oplus.aiunit.vision.f98
            public final Object apply(Object obj) {
                return StreamVolumeManager.d(i, (StreamVolumeManager.StreamVolumeState) obj);
            }
        }, new f98() { // from class: androidx.media3.exoplayer.d2
            @Override // com.oplus.aiunit.vision.f98
            public final Object apply(Object obj) {
                return StreamVolumeManager.g(this.i, i, i2, (StreamVolumeManager.StreamVolumeState) obj);
            }
        });
    }
}
