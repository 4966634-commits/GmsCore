package com.google.android.gms.wearable;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.b;
import com.google.android.gms.wearable.MessageApi;
import com.google.android.gms.wearable.Wearable;
import com.oplus.aiunit.vision.nkm;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes3.dex */
public abstract class MessageClient extends b<Wearable.WearableOptions> {

    @NonNull
    public static final String ACTION_MESSAGE_RECEIVED = "com.google.android.gms.wearable.MESSAGE_RECEIVED";

    @NonNull
    public static final String ACTION_REQUEST_RECEIVED = "com.google.android.gms.wearable.REQUEST_RECEIVED";
    public static final int FILTER_LITERAL = 0;
    public static final int FILTER_PREFIX = 1;

    @Retention(RetentionPolicy.SOURCE)
    public @interface FilterType {
    }

    public interface OnMessageReceivedListener extends MessageApi.MessageListener {
        @Override // com.google.android.gms.wearable.MessageApi.MessageListener
        void onMessageReceived(@NonNull MessageEvent messageEvent);
    }

    public interface RpcService {
        @Nullable
        nkm<byte[]> onRequest(@NonNull String str, @NonNull String str2, @NonNull byte[] bArr);
    }

    public MessageClient(@NonNull Activity activity, @NonNull b.a aVar) {
        super(activity, Wearable.API, Wearable.WearableOptions.zza, aVar);
    }

    @NonNull
    public abstract nkm<Void> addListener(@NonNull OnMessageReceivedListener onMessageReceivedListener);

    @NonNull
    public abstract nkm<Void> addListener(@NonNull OnMessageReceivedListener onMessageReceivedListener, @NonNull Uri uri, int i);

    @NonNull
    public abstract nkm<Void> addRpcService(@NonNull RpcService rpcService, @NonNull String str);

    @NonNull
    public abstract nkm<Void> addRpcService(@NonNull RpcService rpcService, @NonNull String str, @NonNull String str2);

    @NonNull
    public abstract nkm<Boolean> removeListener(@NonNull OnMessageReceivedListener onMessageReceivedListener);

    @NonNull
    public abstract nkm<Boolean> removeRpcService(@NonNull RpcService rpcService);

    @NonNull
    public abstract nkm<Integer> sendMessage(@NonNull String str, @NonNull String str2, @Nullable byte[] bArr);

    @NonNull
    @zzv
    public abstract nkm<Integer> sendMessage(@NonNull String str, @NonNull String str2, @Nullable byte[] bArr, @NonNull MessageOptions messageOptions);

    @NonNull
    public abstract nkm<byte[]> sendRequest(@NonNull String str, @NonNull String str2, @Nullable byte[] bArr);

    @NonNull
    @zzv
    public abstract nkm<byte[]> sendRequest(@NonNull String str, @NonNull String str2, @Nullable byte[] bArr, @NonNull MessageOptions messageOptions);

    public MessageClient(@NonNull Context context, @NonNull b.a aVar) {
        super(context, Wearable.API, Wearable.WearableOptions.zza, aVar);
    }
}
