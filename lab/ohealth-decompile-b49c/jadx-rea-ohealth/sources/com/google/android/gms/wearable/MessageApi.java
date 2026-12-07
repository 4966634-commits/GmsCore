package com.google.android.gms.wearable;

import android.net.Uri;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.c;
import com.oplus.aiunit.vision.hbe;
import com.oplus.aiunit.vision.p2h;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Deprecated
/* loaded from: classes3.dex */
public interface MessageApi {

    @NonNull
    public static final String ACTION_MESSAGE_RECEIVED = "com.google.android.gms.wearable.MESSAGE_RECEIVED";
    public static final int FILTER_LITERAL = 0;
    public static final int FILTER_PREFIX = 1;
    public static final int UNKNOWN_REQUEST_ID = -1;

    @Retention(RetentionPolicy.SOURCE)
    public @interface FilterType {
    }

    @Deprecated
    public interface MessageListener {
        void onMessageReceived(@NonNull MessageEvent messageEvent);
    }

    @Deprecated
    public interface SendMessageResult extends p2h {
        int getRequestId();

        @Override // com.oplus.aiunit.vision.p2h
        @NonNull
        /* synthetic */ Status getStatus();
    }

    @NonNull
    hbe<Status> addListener(@NonNull c cVar, @NonNull MessageListener messageListener);

    @NonNull
    hbe<Status> addListener(@NonNull c cVar, @NonNull MessageListener messageListener, @NonNull Uri uri, int i);

    @NonNull
    hbe<Status> removeListener(@NonNull c cVar, @NonNull MessageListener messageListener);

    @NonNull
    hbe<SendMessageResult> sendMessage(@NonNull c cVar, @NonNull String str, @NonNull String str2, @NonNull byte[] bArr);
}
