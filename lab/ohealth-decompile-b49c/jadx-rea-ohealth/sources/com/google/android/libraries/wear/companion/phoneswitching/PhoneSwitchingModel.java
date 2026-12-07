package com.google.android.libraries.wear.companion.phoneswitching;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.heytap.accessory.utils.XmlReader;
import kotlin.Metadata;
import kotlin.Unit;

@PublicApi
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bg\u0018\u00002\u00020\u0001J$\u0010\n\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fj\b\u0012\u0004\u0012\u00020\u000e`\u000f0\u000bH&J,\u0010\u0010\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00110\fj\b\u0012\u0004\u0012\u00020\u0011`\u000f0\u000b2\u0006\u0010\u0012\u001a\u00020\u0013H&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0014À\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/phoneswitching/PhoneSwitchingModel;", "", "phoneSwitchingAvailability", "Lcom/google/android/libraries/wear/common/stream/ValueStream;", "Lcom/google/android/libraries/wear/companion/phoneswitching/PhoneSwitchingAvailability;", "getPhoneSwitchingAvailability", "()Lcom/google/android/libraries/wear/common/stream/ValueStream;", "phoneSwitchingStatus", "Lcom/google/android/libraries/wear/companion/phoneswitching/PhoneSwitchingStatus;", "getPhoneSwitchingStatus", XmlReader.VALUE_ENABLE, "Lcom/google/android/libraries/wear/common/stream/SingleValueStream;", "Lcom/google/android/libraries/wear/common/result/Result;", "", "Lcom/google/android/libraries/wear/companion/phoneswitching/EnablePhoneSwitchingError;", "Lcom/google/android/libraries/wear/common/result/SuccessOr;", "awaitDataSyncComplete", "Lcom/google/android/libraries/wear/companion/phoneswitching/PhoneSwitchingDataSyncError;", "nodeId", "", "java.com.google.android.libraries.wear.companion.phoneswitching_phoneswitching"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface PhoneSwitchingModel {
    SingleValueStream<Result<Unit, PhoneSwitchingDataSyncError>> awaitDataSyncComplete(String nodeId);

    SingleValueStream<Result<Unit, EnablePhoneSwitchingError>> enable();

    ValueStream<PhoneSwitchingAvailability> getPhoneSwitchingAvailability();

    ValueStream<PhoneSwitchingStatus> getPhoneSwitchingStatus();
}
