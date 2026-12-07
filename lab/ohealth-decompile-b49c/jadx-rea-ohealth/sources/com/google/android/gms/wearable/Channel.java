package com.google.android.gms.wearable;

import android.net.Uri;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.c;
import com.google.android.gms.wearable.ChannelApi;
import com.oplus.aiunit.vision.hbe;
import com.oplus.aiunit.vision.p2h;
import com.oplus.aiunit.vision.sug;
import java.io.InputStream;
import java.io.OutputStream;

@Deprecated
/* loaded from: classes3.dex */
public interface Channel extends Parcelable {

    @Deprecated
    public interface GetInputStreamResult extends sug, p2h {
        @NonNull
        InputStream getInputStream();

        @Override // com.oplus.aiunit.vision.p2h
        @NonNull
        /* synthetic */ Status getStatus();

        @Override // com.oplus.aiunit.vision.sug
        /* synthetic */ void release();
    }

    @Deprecated
    public interface GetOutputStreamResult extends sug, p2h {
        @NonNull
        OutputStream getOutputStream();

        @Override // com.oplus.aiunit.vision.p2h
        @NonNull
        /* synthetic */ Status getStatus();

        @Override // com.oplus.aiunit.vision.sug
        /* synthetic */ void release();
    }

    @NonNull
    hbe<Status> addListener(@NonNull c cVar, @NonNull ChannelApi.ChannelListener channelListener);

    @NonNull
    hbe<Status> close(@NonNull c cVar);

    @NonNull
    hbe<Status> close(@NonNull c cVar, int i);

    @NonNull
    hbe<GetInputStreamResult> getInputStream(@NonNull c cVar);

    @NonNull
    String getNodeId();

    @NonNull
    hbe<GetOutputStreamResult> getOutputStream(@NonNull c cVar);

    @NonNull
    String getPath();

    @NonNull
    hbe<Status> receiveFile(@NonNull c cVar, @NonNull Uri uri, boolean z);

    @NonNull
    hbe<Status> removeListener(@NonNull c cVar, @NonNull ChannelApi.ChannelListener channelListener);

    @NonNull
    hbe<Status> sendFile(@NonNull c cVar, @NonNull Uri uri);

    @NonNull
    hbe<Status> sendFile(@NonNull c cVar, @NonNull Uri uri, long j, long j2);
}
