package com.google.android.gms.wearable;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.b;
import com.google.android.gms.wearable.Wearable;
import com.oplus.aiunit.vision.nkm;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes3.dex */
public abstract class ChannelClient extends b<Wearable.WearableOptions> {

    @NonNull
    public static final String ACTION_CHANNEL_EVENT = "com.google.android.gms.wearable.CHANNEL_EVENT";

    public interface Channel extends Parcelable {
        @NonNull
        String getNodeId();

        @NonNull
        String getPath();
    }

    public static abstract class ChannelCallback {
        public static final int CLOSE_REASON_CONNECTION_TIMEOUT = 4;
        public static final int CLOSE_REASON_DISCONNECTED = 1;
        public static final int CLOSE_REASON_LOCAL_CLOSE = 3;
        public static final int CLOSE_REASON_NORMAL = 0;
        public static final int CLOSE_REASON_REMOTE_CLOSE = 2;

        public void onChannelClosed(@NonNull Channel channel, int i, int i2) {
        }

        public void onChannelOpened(@NonNull Channel channel) {
        }

        public void onInputClosed(@NonNull Channel channel, int i, int i2) {
        }

        public void onOutputClosed(@NonNull Channel channel, int i, int i2) {
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface CloseReason {
    }

    public ChannelClient(@NonNull Activity activity, @NonNull b.a aVar) {
        super(activity, Wearable.API, Wearable.WearableOptions.zza, aVar);
    }

    @NonNull
    public abstract nkm<Void> close(@NonNull Channel channel);

    @NonNull
    public abstract nkm<Void> close(@NonNull Channel channel, int i);

    @NonNull
    public abstract nkm<InputStream> getInputStream(@NonNull Channel channel);

    @NonNull
    public abstract nkm<OutputStream> getOutputStream(@NonNull Channel channel);

    @NonNull
    public abstract nkm<Channel> openChannel(@NonNull String str, @NonNull String str2);

    @NonNull
    public abstract nkm<Void> receiveFile(@NonNull Channel channel, @NonNull Uri uri, boolean z);

    @NonNull
    public abstract nkm<Void> registerChannelCallback(@NonNull Channel channel, @NonNull ChannelCallback channelCallback);

    @NonNull
    public abstract nkm<Void> registerChannelCallback(@NonNull ChannelCallback channelCallback);

    @NonNull
    public abstract nkm<Void> sendFile(@NonNull Channel channel, @NonNull Uri uri);

    @NonNull
    public abstract nkm<Void> sendFile(@NonNull Channel channel, @NonNull Uri uri, long j, long j2);

    @NonNull
    public abstract nkm<Boolean> unregisterChannelCallback(@NonNull Channel channel, @NonNull ChannelCallback channelCallback);

    @NonNull
    public abstract nkm<Boolean> unregisterChannelCallback(@NonNull ChannelCallback channelCallback);

    public ChannelClient(@NonNull Context context, @NonNull b.a aVar) {
        super(context, Wearable.API, Wearable.WearableOptions.zza, aVar);
    }
}
