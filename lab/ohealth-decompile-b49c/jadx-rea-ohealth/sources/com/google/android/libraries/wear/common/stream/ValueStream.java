package com.google.android.libraries.wear.common.stream;

import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

@PublicApi
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\u00020\u0002J,\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00070\u0000\"\b\b\u0001\u0010\u0007*\u00020\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u0002H\u00070\tH&J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH&J\u001c\u0010\f\u001a\u00020\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000f0\tH&J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0016R\u0014\u0010\u0003\u001a\u0004\u0018\u00018\u0000X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0012À\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/common/stream/ValueStream;", ExifInterface.GPS_DIRECTION_TRUE, "", "currentValue", "getCurrentValue", "()Ljava/lang/Object;", "map", "U", "mapper", "Lkotlin/Function1;", "toLiveData", "Landroidx/lifecycle/LiveData;", "subscribe", "Lcom/google/android/libraries/wear/common/stream/StreamDisposable;", "subscriber", "", "toFlow", "Lkotlinx/coroutines/flow/Flow;", "java.com.google.android.libraries.wear.common.stream_stream"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface ValueStream<T> {
    T getCurrentValue();

    <U> ValueStream<U> map(Function1<? super T, ? extends U> mapper);

    StreamDisposable subscribe(Function1<? super T, Unit> subscriber);

    default Flow<T> toFlow() {
        return FlowKt.conflate(FlowKt.callbackFlow(new zzc(this, null)));
    }

    LiveData<T> toLiveData();
}
