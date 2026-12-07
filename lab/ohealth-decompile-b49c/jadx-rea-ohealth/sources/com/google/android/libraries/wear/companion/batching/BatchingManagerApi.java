package com.google.android.libraries.wear.companion.batching;

import com.google.android.gms.internal.wear_companion.zzdbl;
import com.google.android.gms.wearable.DataItemFilter;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;

@PublicApi
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J&\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH&J<\u0010\u000b\u001a.\u0012*\u0012(\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0004\u0012\u00020\r0\fj\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t`\u000e0\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/batching/BatchingManagerApi;", "Lcom/google/android/libraries/wear/companion/dumpable/internal/DumpableInternal;", "flush", "Lcom/google/android/libraries/wear/common/stream/SingleValueStream;", "Lcom/google/android/libraries/wear/common/result/SuccessOrFailure;", "nodeId", "", "setAutoflushFilters", "filters", "", "Lcom/google/android/gms/wearable/DataItemFilter;", "getAutoflushFilters", "Lcom/google/android/libraries/wear/common/result/Result;", "", "Lcom/google/android/libraries/wear/common/result/FailureOr;", "java.com.google.android.libraries.wear.companion.batching_batching"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface BatchingManagerApi extends zzdbl {
    SingleValueStream<SuccessOrFailure> flush(String nodeId);

    SingleValueStream<Result<List<DataItemFilter>, Unit>> getAutoflushFilters(String nodeId);

    SingleValueStream<SuccessOrFailure> setAutoflushFilters(String nodeId, List<? extends DataItemFilter> filters);
}
