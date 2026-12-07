package com.google.android.libraries.wear.common.stream;

import androidx.exifinterface.media.ExifInterface;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

@PublicApi
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\bg\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003J,\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0000\"\b\b\u0001\u0010\u0005*\u00020\u00022\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u0002H\u00050\u0007H&J\u000e\u0010\b\u001a\u00028\u0000H¦@¢\u0006\u0002\u0010\tJ\r\u0010\n\u001a\u00028\u0000H'¢\u0006\u0002\u0010\u000bJ\u001c\u0010\f\u001a\u00020\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000f0\u0007H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/common/stream/SingleValueStream;", ExifInterface.GPS_DIRECTION_TRUE, "", "Lcom/google/android/libraries/wear/common/stream/ValueStream;", "map", "U", "mapper", "Lkotlin/Function1;", "await", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitBlocking", "()Ljava/lang/Object;", "subscribe", "Lcom/google/android/libraries/wear/common/stream/StreamDisposable;", "subscriber", "", "java.com.google.android.libraries.wear.common.stream_stream"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface SingleValueStream<T> extends ValueStream<T> {
    Object await(Continuation<? super T> continuation);

    @Deprecated(message = "This function is not supported and will cause UI to hang if called from main thread.  Use subscribe instead.")
    T awaitBlocking();

    @Override // com.google.android.libraries.wear.common.stream.ValueStream
    <U> SingleValueStream<U> map(Function1<? super T, ? extends U> mapper);

    @Override // com.google.android.libraries.wear.common.stream.ValueStream
    StreamDisposable subscribe(Function1<? super T, Unit> subscriber);
}
