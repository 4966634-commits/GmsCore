package com.google.android.gms.wearable;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.c;
import com.oplus.aiunit.vision.hbe;
import com.oplus.aiunit.vision.p2h;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Deprecated
/* loaded from: classes3.dex */
public interface ChannelApi {

    @NonNull
    public static final String ACTION_CHANNEL_EVENT = "com.google.android.gms.wearable.CHANNEL_EVENT";

    @Deprecated
    public interface ChannelListener {
        public static final int CLOSE_REASON_CONNECTION_TIMEOUT = 4;
        public static final int CLOSE_REASON_DISCONNECTED = 1;
        public static final int CLOSE_REASON_LOCAL_CLOSE = 3;
        public static final int CLOSE_REASON_NORMAL = 0;
        public static final int CLOSE_REASON_REMOTE_CLOSE = 2;

        void onChannelClosed(@NonNull Channel channel, int i, int i2);

        void onChannelOpened(@NonNull Channel channel);

        void onInputClosed(@NonNull Channel channel, int i, int i2);

        void onOutputClosed(@NonNull Channel channel, int i, int i2);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface CloseReason {
    }

    @Deprecated
    public interface OpenChannelResult extends p2h {
        @NonNull
        Channel getChannel();

        @Override // com.oplus.aiunit.vision.p2h
        @NonNull
        /* synthetic */ Status getStatus();
    }

    @NonNull
    hbe<Status> addListener(@NonNull c cVar, @NonNull ChannelListener channelListener);

    @NonNull
    hbe<OpenChannelResult> openChannel(@NonNull c cVar, @NonNull String str, @NonNull String str2);

    @NonNull
    hbe<Status> removeListener(@NonNull c cVar, @NonNull ChannelListener channelListener);
}
