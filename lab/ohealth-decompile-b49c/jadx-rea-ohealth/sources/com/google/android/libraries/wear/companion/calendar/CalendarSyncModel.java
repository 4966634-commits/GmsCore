package com.google.android.libraries.wear.companion.calendar;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.heytap.accessory.utils.XmlReader;
import java.util.List;
import kotlin.Metadata;

@PublicApi
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00032\u0006\u0010\f\u001a\u00020\rH&J\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00032\u0006\u0010\f\u001a\u00020\rH&R*\u0010\u0002\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00070\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/calendar/CalendarSyncModel;", "", "calendars", "Lcom/google/android/libraries/wear/common/stream/SingleValueStream;", "Lcom/google/android/libraries/wear/common/result/Result;", "", "Lcom/google/android/libraries/wear/companion/calendar/AccountCalendars;", "Lcom/google/android/libraries/wear/companion/calendar/CalendarFetchError;", "getCalendars", "()Lcom/google/android/libraries/wear/common/stream/SingleValueStream;", XmlReader.VALUE_ENABLE, "Lcom/google/android/libraries/wear/common/result/SuccessOrFailure;", "calendar", "Lcom/google/android/libraries/wear/companion/calendar/Calendar;", XmlReader.VALUE_DISABLE, "java.com.google.android.libraries.wear.companion.calendar_calendar"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface CalendarSyncModel {
    SingleValueStream<SuccessOrFailure> disable(Calendar calendar);

    SingleValueStream<SuccessOrFailure> enable(Calendar calendar);

    SingleValueStream<Result<List<AccountCalendars>, CalendarFetchError>> getCalendars();
}
