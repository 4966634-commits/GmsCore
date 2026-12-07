package com.google.android.libraries.wear.companion.assistant;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import kotlin.Metadata;
import kotlin.Unit;

@PublicApi
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\bJ$\u0010\u0002\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\b\u0012\u0004\u0012\u00020\u0006`\u00070\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/assistant/GoogleAssistantModel;", "", "startAssistantSetup", "Lcom/google/android/libraries/wear/common/stream/SingleValueStream;", "Lcom/google/android/libraries/wear/common/result/Result;", "", "Lcom/google/android/libraries/wear/companion/assistant/ErrorCode;", "Lcom/google/android/libraries/wear/common/result/SuccessOr;", "Factory", "java.com.google.android.libraries.wear.companion.assistant_assistant"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface GoogleAssistantModel {
    SingleValueStream<Result<Unit, ErrorCode>> startAssistantSetup();
}
